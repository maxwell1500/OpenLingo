#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Generate bundled Kokoro clips from a TSV plan and maintain the audio manifest.

The plan columns are `lang`, `voice`, `text`, `file` (tab separated). Audio is
synthesised through `tools/g2p_fixes.make_pipeline()` so the project's Japanese
and Spanish G2P fixes are applied, then encoded to mono Ogg Opus.

Run from `duo-android/`:
    python tools/audio/generate_audio.py \
        --input tools/audio/pilot_unit13.tsv \
        --bitrate 24k

The manifest (`tools/audio/audio_manifest.tsv`) records lang, voice, text,
file and SHA-256 for every clip produced by this script. Existing rows for
other files are preserved so batches can be added incrementally.
"""
from __future__ import annotations

import argparse
from concurrent.futures import FIRST_COMPLETED, ThreadPoolExecutor, wait
import hashlib
import re
import subprocess
import sys
import tempfile
from pathlib import Path

import numpy as np
import soundfile as sf

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools"))

import g2p_fixes  # noqa: E402

LANG_CODES = {"es": "e", "es_mx": "e", "ja": "j"}
DIALECTS = {"es_mx": "mx"}
FILE_RE = re.compile(r"^[a-z0-9_]+\.ogg$")
MANIFEST_HEADER = "lang\tvoice\ttext\tfile\tsha256\n"


def sha256(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def read_plan(path: Path) -> list[dict[str, str]]:
    lines = [ln.rstrip("\n") for ln in path.read_text(encoding="utf-8").splitlines()]
    if not lines:
        raise SystemExit(f"empty plan: {path}")
    header = lines[0].split("\t")
    if header != ["lang", "voice", "text", "file"]:
        raise SystemExit(f"bad plan header in {path}: {header}")
    rows = []
    seen_files = {}
    for line_no, line in enumerate(lines[1:], start=2):
        if not line.strip() or line.startswith("#"):
            continue
        parts = line.split("\t")
        if len(parts) != 4:
            raise SystemExit(f"{path}:{line_no}: expected 4 columns")
        lang, voice, text, file = parts
        if lang not in LANG_CODES:
            raise SystemExit(f"{path}:{line_no}: unsupported lang {lang!r}")
        if not text.strip():
            raise SystemExit(f"{path}:{line_no}: empty text")
        if not FILE_RE.match(file):
            raise SystemExit(f"{path}:{line_no}: invalid file name {file!r}")
        if file in seen_files:
            raise SystemExit(f"{path}:{line_no}: duplicate file {file!r}")
        seen_files[file] = text
        rows.append({"lang": lang, "voice": voice, "text": text, "file": file})
    if not rows:
        raise SystemExit(f"plan has no entries: {path}")
    return rows


def read_manifest(path: Path) -> dict[tuple[str, str], dict[str, str]]:
    rows: dict[tuple[str, str], dict[str, str]] = {}
    if not path.exists():
        return rows
    text = path.read_text(encoding="utf-8")
    lines = text.splitlines()
    if not lines:
        return rows
    if lines[0].split("\t") != ["lang", "voice", "text", "file", "sha256"]:
        raise SystemExit(f"bad manifest header in {path}")
    for line_no, line in enumerate(lines[1:], start=2):
        if not line.strip() or line.startswith("#"):
            continue
        parts = line.split("\t")
        if len(parts) != 5:
            raise SystemExit(f"{path}:{line_no}: expected 5 columns")
        lang, voice, text, file, digest = parts
        rows[(lang, file)] = {
            "lang": lang, "voice": voice, "text": text, "file": file, "sha256": digest,
        }
    return rows


def write_manifest(path: Path, rows: dict[tuple[str, str], dict[str, str]]) -> None:
    ordered = sorted(rows.values(), key=lambda r: (r["lang"], r["file"]))
    body = "".join(
        f"{r['lang']}\t{r['voice']}\t{r['text']}\t{r['file']}\t{r['sha256']}\n"
        for r in ordered
    )
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(MANIFEST_HEADER + body, encoding="utf-8", newline="\n")


def synthesise(pipe, text: str, voice: str, sample_rate: int = 24000) -> np.ndarray:
    chunks: list[np.ndarray] = []
    for result in pipe(text, voice=voice, speed=1.0, split_pattern=None):
        audio = result.audio
        if audio is None:
            continue
        if hasattr(audio, "detach"):
            audio = audio.detach().cpu().numpy()
        chunks.append(np.asarray(audio, dtype=np.float32).reshape(-1))
    if not chunks:
        raise RuntimeError(f"Kokoro produced no audio for {text!r} ({voice})")
    silence = np.zeros(int(0.12 * sample_rate), dtype=np.float32)
    merged: list[np.ndarray] = []
    for i, chunk in enumerate(chunks):
        if i:
            merged.append(silence)
        merged.append(chunk)
    out = np.concatenate(merged)
    if out.size == 0 or float(np.abs(out).max()) < 0.005:
        raise RuntimeError(f"Kokoro produced silent audio for {text!r} ({voice})")
    return out


def encode_opus(wav_path: Path, out_path: Path, bitrate: str) -> None:
    out_path.parent.mkdir(parents=True, exist_ok=True)
    subprocess.run(
        [
            "ffmpeg", "-y", "-loglevel", "error", "-i", str(wav_path),
            "-ac", "1", "-ar", "24000", "-c:a", "libopus",
            "-b:a", bitrate, "-vbr", "on", str(out_path),
        ],
        check=True,
    )
    if not out_path.is_file() or out_path.stat().st_size == 0:
        raise RuntimeError(f"ffmpeg produced no output for {out_path}")


def encode_and_hash(
    audio: np.ndarray,
    out_path: Path,
    bitrate: str,
    lang: str,
    voice: str,
    text: str,
    file: str,
) -> tuple[tuple[str, str], dict[str, str], int]:
    out_path.parent.mkdir(parents=True, exist_ok=True)
    try:
        with tempfile.TemporaryDirectory() as tmp:
            wav_path = Path(tmp) / "clip.wav"
            sf.write(str(wav_path), np.clip(audio, -1.0, 1.0), 24000, subtype="PCM_16")
            encode_opus(wav_path, out_path, bitrate)
    except BaseException:
        out_path.unlink(missing_ok=True)
        raise

    digest = sha256(out_path)
    entry = {"lang": lang, "voice": voice, "text": text, "file": file, "sha256": digest}
    return (lang, file), entry, out_path.stat().st_size


def main() -> int:
    if hasattr(sys.stdout, "reconfigure"):
        sys.stdout.reconfigure(encoding="utf-8", errors="replace")
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--input", required=True, help="TSV plan: lang, voice, text, file")
    ap.add_argument("--assets-dir", default=str(ROOT / "app/src/main/assets/audio"))
    ap.add_argument("--manifest", default=str(Path(__file__).parent / "audio_manifest.tsv"))
    ap.add_argument("--bitrate", default="24k", help="Opus bitrate; 24k is the project default for speech clips")
    ap.add_argument("--device", default="auto", choices=["auto", "cuda", "cpu"])
    ap.add_argument("--encode-workers", type=int, default=1, help="parallel Opus encoder threads (synthesis remains sequential)")
    ap.add_argument("--checkpoint-every", type=int, default=250, help="write manifest checkpoint every N generated clips (0 to disable)")
    ap.add_argument("--force", action="store_true", help="overwrite existing clips")
    ap.add_argument("--limit", type=int, default=0, help="smoke-test only: stop after N rows")
    args = ap.parse_args()
    if args.encode_workers < 1:
        raise SystemExit("--encode-workers must be >= 1")
    if args.checkpoint_every < 0:
        raise SystemExit("--checkpoint-every must be >= 0")

    import torch

    device = args.device
    if device == "auto":
        device = "cuda" if torch.cuda.is_available() else "cpu"
    print(f"Device: {device} (CUDA available: {torch.cuda.is_available()})")
    if device == "cuda" and not torch.cuda.is_available():
        raise SystemExit("CUDA was requested but is not available")
    if device == "cuda":
        print(f"GPU: {torch.cuda.get_device_name(0)}")

    plan_path = Path(args.input)
    rows = read_plan(plan_path)
    if args.limit and args.limit > 0:
        rows = rows[: args.limit]
    assets_dir = Path(args.assets_dir)
    manifest_path = Path(args.manifest)
    manifest = read_manifest(manifest_path)

    pipelines: dict[str, object] = {}
    generated = skipped = 0
    new_rows: dict[tuple[str, str], dict[str, str]] = {}
    total_bytes = 0
    last_checkpoint = 0

    def record_completed(key: tuple[str, str], entry: dict[str, str], size: int, idx: int) -> None:
        nonlocal generated, total_bytes, last_checkpoint
        new_rows[key] = entry
        generated += 1
        total_bytes += size
        if args.checkpoint_every > 0 and (generated - last_checkpoint) >= args.checkpoint_every:
            for k, v in new_rows.items():
                manifest[k] = v
            write_manifest(manifest_path, manifest)
            last_checkpoint = generated
            print(f"[checkpoint] wrote manifest ({len(manifest)} rows) after {generated} generated")
        print(f"[{idx}/{len(rows)}] {entry['lang']}/{entry['file']} {size} bytes  {entry['text']}", flush=True)

    pending: dict = {}
    executor = ThreadPoolExecutor(max_workers=args.encode_workers) if args.encode_workers > 1 else None
    max_pending = args.encode_workers * 2

    def drain_pending(block_all: bool = False) -> None:
        while pending and (block_all or len(pending) >= max_pending):
            done, _ = wait(
                pending.keys(),
                return_when=FIRST_COMPLETED if not block_all else "ALL_COMPLETED",
            )
            for fut in done:
                idx = pending.pop(fut)
                key, entry, size = fut.result()
                record_completed(key, entry, size, idx)

    try:
      for idx, row in enumerate(rows, start=1):
        lang, voice, text, file = row["lang"], row["voice"], row["text"], row["file"]
        out_path = assets_dir / lang / file
        key = (lang, file)
        prior = manifest.get(key)
        if out_path.exists() and not args.force:
            if prior and prior["text"] == text and prior["voice"] == voice:
                digest = sha256(out_path)
                if digest == prior["sha256"]:
                    new_rows[key] = prior
                    skipped += 1
                    total_bytes += out_path.stat().st_size
                    print(f"[{idx}/{len(rows)}] skip unchanged {lang}/{file}")
                    continue
            raise SystemExit(
                f"{out_path} exists but is not the same text/voice in the manifest; "
                "use --force to overwrite"
            )

        lang_code = LANG_CODES[lang]
        dialect = DIALECTS.get(lang)
        pipe_key = (lang_code, dialect)
        if pipe_key not in pipelines:
            pipelines[pipe_key] = g2p_fixes.make_pipeline(lang_code, device=device, dialect=dialect)
        pipe = pipelines[pipe_key]

        audio = synthesise(pipe, text, voice)
        if executor is not None:
            fut = executor.submit(encode_and_hash, audio, out_path, args.bitrate, lang, voice, text, file)
            pending[fut] = idx
            drain_pending(block_all=False)
        else:
            key_out, entry, size = encode_and_hash(audio, out_path, args.bitrate, lang, voice, text, file)
            record_completed(key_out, entry, size, idx)
      if executor is not None:
          drain_pending(block_all=True)
    except BaseException:
        if executor is not None:
            for fut in list(pending.keys()):
                if fut.done() and not fut.cancelled():
                    try:
                        idx = pending.pop(fut)
                        key_out, entry, size = fut.result()
                        new_rows[key_out] = entry
                    except BaseException:
                        pass
            executor.shutdown(wait=True, cancel_futures=True)
        # Persist completed clips so a transient synthesis/encoder failure never orphans work.
        for key, entry in new_rows.items():
            manifest[key] = entry
        write_manifest(manifest_path, manifest)
        raise
    else:
        if executor is not None:
            executor.shutdown(wait=True)

    # Merge rows produced by this plan into the manifest, preserving other batches.
    for key, entry in new_rows.items():
        manifest[key] = entry
    write_manifest(manifest_path, manifest)
    print(
        f"Done: {generated} generated, {skipped} skipped, "
        f"{total_bytes} bytes total, manifest rows: {len(manifest)} -> {manifest_path}"
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
