#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Select deterministic Tatoeba Japanese context sentences for the curriculum.

Input is Tatoeba's per-language `jpn_sentences_detailed.tsv` export. The
selected sentence must contain a UniDic token matching the scope lemma or its
reading; this is a lexical match, not a naturalness review.

Run from duo-android:
    python tools/curriculum/gen_japanese_examples.py --input /path/jpn_sentences_detailed.tsv
"""
from __future__ import annotations

import argparse
import csv
import re
import sys
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
REPO = ROOT.parent
SCOPE = REPO / "docs/curriculum-scope"
SCOPE_FILES = (("N5", "ja-n5.tsv"), ("N4", "ja-n4.tsv"), ("N3", "ja-n3.tsv"), ("N2", "ja-n2.tsv"))
ALIASES = SCOPE / "ja-kanji-aliases.tsv"
ORIGINAL = SCOPE / "japanese-original-examples.tsv"
CURRICULUM = ROOT / "app/src/main/java/com/openlingo/app/data/local/curriculum"
HEADER = ["level", "lemma", "sentence_id", "contributor", "sentence", "audio_file"]
PLAN_HEADER = ["lang", "voice", "text", "file"]
JP_RE = re.compile(r"[\u3040-\u30ff\u4e00-\u9fff]")


def hira(text: str) -> str:
    return "".join(chr(ord(c) - 0x60) if "ァ" <= c <= "ヶ" else c for c in text)


def long_vowels(text: str) -> str:
    vowel = {
        **dict.fromkeys("あかさたなはまやらわがざだばぱぁゃ", "あ"),
        **dict.fromkeys("いきしちにひみりぎじぢびぴぃ", "い"),
        **dict.fromkeys("うくすつぬふむゆるぐずづぶぷぅゅ", "う"),
        **dict.fromkeys("えけせてねへめれげぜでべぺぇ", "え"),
        **dict.fromkeys("おこそとのほもよろごぞどぼぽぉょ", "お"),
    }
    out: list[str] = []
    for char in text:
        if char == "ー" and out:
            ending = vowel.get(out[-1], "う")
            out.append({"あ": "あ", "い": "い", "う": "う", "え": "い", "お": "う"}.get(ending, "う"))
        else:
            out.append(char)
    text = "".join(out)
    o_vowels = "おこそとのほもよろごぞどぼぽぉょ"
    e_vowels = "えけせてねへめれげぜでべぺぇ"
    text = re.sub(f"([{o_vowels}])(?:う|お)", r"\1", text)
    return re.sub(f"([{e_vowels}])(?:い|え)", r"\1", text)


def norm(text: str) -> str:
    return long_vowels(hira(text))


def read_scope() -> list[tuple[str, str]]:
    rows: dict[str, str] = {}
    for level, name in SCOPE_FILES:
        with (SCOPE / name).open(encoding="utf-8", newline="") as stream:
            reader = csv.DictReader(stream, delimiter="\t")
            if reader.fieldnames != ["lemma", "gloss", "part_of_speech"]:
                raise SystemExit(f"bad scope header: {name}")
            for row in reader:
                lemma = row["lemma"].strip()
                if lemma:
                    rows.setdefault(lemma, level)
    return list(rows.items())


def read_aliases() -> dict[str, list[str]]:
    """Original kanji surfaces for kana-converted scope lemmas, when unambiguous."""
    aliases: dict[str, list[str]] = defaultdict(list)
    if not ALIASES.is_file():
        return aliases
    with ALIASES.open(encoding="utf-8", newline="") as stream:
        reader = csv.DictReader(stream, delimiter="\t")
        if reader.fieldnames != ["kana", "kanji"]:
            raise SystemExit(f"bad alias header: {ALIASES}")
        for row in reader:
            kana, kanji = row["kana"].strip(), row["kanji"].strip()
            if kana and kanji:
                aliases[kana].append(kanji)
    return aliases


def read_original_examples() -> dict[str, str]:
    """Authored OpenLingo examples for lemmas with no attributable Tatoeba sentence."""
    originals: dict[str, str] = {}
    if not ORIGINAL.is_file():
        return originals
    with ORIGINAL.open(encoding="utf-8", newline="") as stream:
        reader = csv.DictReader(stream, delimiter="\t")
        if reader.fieldnames != ["lemma", "sentence"]:
            raise SystemExit(f"bad original-example header: {ORIGINAL}")
        for row in reader:
            lemma, sentence = row["lemma"].strip(), row["sentence"].strip()
            if lemma and sentence:
                originals[lemma] = sentence
    return originals


def read_authored_readings() -> dict[str, str]:
    readings: dict[str, str] = {}
    for filename in ("JapaneseN5VocabData.kt", "JapaneseN4VocabData.kt", "JapaneseN3ExtensionVocabData.kt"):
        text = (CURRICULUM / filename).read_text(encoding="utf-8")
        match = re.search(r'private val WORDS: List<ScopeWord> = """\n(.*?)\n\s*"""', text, re.S)
        if not match:
            raise SystemExit(f"cannot find WORDS table in {filename}")
        for line in match.group(1).splitlines():
            parts = line.split("|")
            if len(parts) >= 2 and parts[0] != "lemma":
                readings[parts[0]] = parts[1]
    text = (CURRICULUM / "JapaneseN3VocabData.kt").read_text(encoding="utf-8")
    readings.update(dict(re.findall(r'option\(id = \d+, text = "([^"]+)", romaji = "([^"]+)"', text)))
    return readings


def select_examples(input_path: Path) -> tuple[list[dict[str, str]], list[str]]:
    try:
        from fugashi import Tagger
    except ImportError as exc:
        raise SystemExit("Install fugashi and UniDic before generating examples") from exc

    tagger = Tagger()
    words = read_scope()
    readings = read_authored_readings()
    by_alias: dict[str, set[str]] = defaultdict(set)
    by_kana_alias: dict[str, set[str]] = defaultdict(set)
    by_phrase: dict[int, dict[tuple[str, ...], set[str]]] = defaultdict(lambda: defaultdict(set))
    for lemma, _ in words:
        kana_only = all("ぁ" <= c <= "ゖ" or "ァ" <= c <= "ヶ" or c == "ー" for c in lemma)
        if kana_only and len(norm(lemma)) < 2:
            continue  # Single kana matches particles far more often than headwords.
        # Prefer written-form/UniDic lemma matches. Reading-only matching is
        # safe enough for kana-authored headwords, but creates homophone false
        # positives for kanji (e.g. 木 "tree" matching 気 "mood").
        by_alias[norm(lemma)].add(lemma)
        if kana_only:
            by_kana_alias[norm(lemma)].add(lemma)
        tokens = list(tagger(lemma))
        if len(tokens) == 1:
            feature = tokens[0].feature
            for value in (tokens[0].surface, getattr(feature, "lemma", None)):
                if value and value != "*":
                    key = norm(value.split("-")[0])
                    by_alias[key].add(lemma)
                    if kana_only:
                        by_kana_alias[key].add(lemma)
        if kana_only and readings.get(lemma):
            key = norm(readings[lemma])
            by_alias[key].add(lemma)
            by_kana_alias[key].add(lemma)
        if 1 < len(tokens) <= 6:
            for values in (
                tuple(norm(token.surface) for token in tokens),
                tuple(norm((getattr(token.feature, "lemma", None) or token.surface).split("-")[0]) for token in tokens),
            ):
                by_phrase[len(values)][values].add(lemma)

    best: dict[str, list[tuple[int, int, str, str, str]]] = defaultdict(list)
    with input_path.open(encoding="utf-8", newline="") as source:
        for line_no, line in enumerate(source, 1):
            fields = line.rstrip("\n").split("\t")
            if len(fields) < 4:
                continue
            sentence_id, language, sentence, contributor = fields[:4]
            sentence = sentence.strip()
            if language != "jpn" or contributor in ("", r"\N") or not 8 <= len(sentence) <= 48:
                continue
            if "\t" in sentence or "|" in sentence or not JP_RE.search(sentence) or "\ufffd" in sentence:
                continue
            matched: set[str] = set()
            tokens = list(tagger(sentence))
            surfaces: list[str] = []
            lemmas: list[str] = []
            for token in tokens:
                feature = token.feature
                surfaces.append(norm(token.surface))
                lemmas.append(norm((getattr(feature, "lemma", None) or token.surface).split("-")[0]))
                for value in (token.surface, getattr(feature, "lemma", None)):
                    if value and value != "*":
                        matched.update(by_alias.get(norm(value.split("-")[0]), ()))
                # Only kana-authored lemmas may match reading-only fields; kanji
                # headwords must match written surface/lemma to avoid homophones.
                for value in (getattr(feature, "kana", None), getattr(feature, "pron", None)):
                    if value and value != "*":
                        matched.update(by_kana_alias.get(norm(value.split("-")[0]), ()))
            for size, phrases in by_phrase.items():
                for start in range(len(tokens) - size + 1):
                    matched.update(phrases.get(tuple(surfaces[start:start + size]), ()))
                    matched.update(phrases.get(tuple(lemmas[start:start + size]), ()))
            score = abs(len(sentence) - 20) + (5 if re.search(r"[A-Za-z]", sentence) else 0)
            for lemma in matched:
                choices = best[lemma]
                choice = (score, len(sentence), sentence, sentence_id, contributor)
                if choice in choices:
                    continue
                choices.append(choice)
                choices.sort()
                del choices[3:]
            if line_no % 50000 == 0:
                print(f"Scanned {line_no:,} rows; matched {len(best):,}/{len(words):,}")

    selected: list[dict[str, str]] = []
    missing: list[str] = []
    for index, (lemma, level) in enumerate(words):
        choices = best.get(lemma)
        if not choices:
            missing.append(lemma)
            continue
        _, _, sentence, sentence_id, contributor = choices[0]
        selected.append({
            "level": level,
            "lemma": lemma,
            "sentence_id": sentence_id,
            "contributor": contributor,
            "sentence": sentence,
            "audio_file": f"ja_example_{index}.ogg",
        })
    return selected, missing


def fill_missing(input_path: Path, missing: list[str]) -> dict[str, list[tuple[int, int, str, str, str]]]:
    """Second pass for lemmas the lexical match missed: use the recovered kanji surface."""
    if not missing:
        return {}
    try:
        from fugashi import Tagger
    except ImportError as exc:
        raise SystemExit("Install fugashi and UniDic before generating examples") from exc

    tagger = Tagger()
    aliases = read_aliases()
    targets = set(missing)
    by_alias: dict[str, set[str]] = defaultdict(set)
    by_kana_alias: dict[str, set[str]] = defaultdict(set)
    exact_surface: dict[str, set[str]] = defaultdict(set)
    by_phrase: dict[int, dict[tuple[str, ...], set[str]]] = defaultdict(lambda: defaultdict(set))
    for lemma in missing:
        for term in [lemma] + [value for value in aliases.get(lemma, []) if value and value != lemma]:
            kana_only = all("ぁ" <= c <= "ゖ" or "ァ" <= c <= "ヶ" or c == "ー" for c in term)
            if kana_only and len(norm(term)) < 2:
                # Short kana headwords like どう/もう collapse under long-vowel
                # folding; match their exact written surface instead.
                if term == lemma and len(term) >= 2:
                    exact_surface[term].add(lemma)
                continue
            by_alias[norm(term)].add(lemma)
            if kana_only:
                by_kana_alias[norm(term)].add(lemma)
            tokens = list(tagger(term))
            if len(tokens) == 1:
                feature = tokens[0].feature
                for value in (tokens[0].surface, getattr(feature, "lemma", None)):
                    if value and value != "*":
                        key = norm(value.split("-")[0])
                        by_alias[key].add(lemma)
                        if kana_only:
                            by_kana_alias[key].add(lemma)
            if 1 < len(tokens) <= 6:
                for values in (
                    tuple(norm(token.surface) for token in tokens),
                    tuple(norm((getattr(token.feature, "lemma", None) or token.surface).split("-")[0]) for token in tokens),
                ):
                    by_phrase[len(values)][values].add(lemma)

    best: dict[str, list[tuple[int, int, str, str, str]]] = defaultdict(list)
    with input_path.open(encoding="utf-8", newline="") as source:
        for line in source:
            fields = line.rstrip("\n").split("\t")
            if len(fields) < 4:
                continue
            sentence_id, language, sentence, contributor = fields[:4]
            sentence = sentence.strip()
            if language != "jpn" or contributor in ("", r"\N") or not 8 <= len(sentence) <= 48:
                continue
            if "\t" in sentence or "|" in sentence or not JP_RE.search(sentence) or "\ufffd" in sentence:
                continue
            tokens = list(tagger(sentence))
            surfaces: list[str] = []
            lemmas: list[str] = []
            matched: set[str] = set()
            for token in tokens:
                feature = token.feature
                surfaces.append(norm(token.surface))
                lemmas.append(norm((getattr(feature, "lemma", None) or token.surface).split("-")[0]))
                matched.update(exact_surface.get(token.surface, ()))
                for value in (token.surface, getattr(feature, "lemma", None)):
                    if value and value != "*":
                        matched.update(by_alias.get(norm(value.split("-")[0]), ()))
                for value in (getattr(feature, "kana", None), getattr(feature, "pron", None)):
                    if value and value != "*":
                        matched.update(by_kana_alias.get(norm(value.split("-")[0]), ()))
            for size, phrases in by_phrase.items():
                for start in range(len(tokens) - size + 1):
                    matched.update(phrases.get(tuple(surfaces[start:start + size]), ()))
                    matched.update(phrases.get(tuple(lemmas[start:start + size]), ()))
            matched &= targets
            if not matched:
                continue
            score = abs(len(sentence) - 20) + (5 if re.search(r"[A-Za-z]", sentence) else 0)
            for lemma in matched:
                choices = best[lemma]
                choice = (score, len(sentence), sentence, sentence_id, contributor)
                if choice in choices:
                    continue
                choices.append(choice)
                choices.sort()
                del choices[3:]
    return dict(best)


def write_tsv(path: Path, header: list[str], rows: list[list[str]], force: bool) -> None:
    if path.exists() and not force:
        raise SystemExit(f"refusing to overwrite {path}; pass --force")
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", encoding="utf-8", newline="") as stream:
        writer = csv.writer(stream, delimiter="\t", lineterminator="\n")
        writer.writerow(header)
        writer.writerows(rows)


def main() -> int:
    if hasattr(sys.stdout, "reconfigure"):
        sys.stdout.reconfigure(encoding="utf-8", errors="replace")
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--input", type=Path, required=True)
    parser.add_argument("--output", type=Path, default=SCOPE / "japanese-examples.tsv")
    parser.add_argument("--plan", type=Path, default=ROOT / "tools/audio/japanese_examples.tsv")
    parser.add_argument("--force", action="store_true")
    args = parser.parse_args()
    words = read_scope()
    scope_index = {lemma: index for index, (lemma, _) in enumerate(words)}
    level_by_lemma = dict(words)
    selected, missing = select_examples(args.input)
    filled = fill_missing(args.input, missing)
    for lemma, choices in filled.items():
        _, _, sentence, sentence_id, contributor = choices[0]
        selected.append({
            "level": level_by_lemma[lemma],
            "lemma": lemma,
            "sentence_id": sentence_id,
            "contributor": contributor,
            "sentence": sentence,
            "audio_file": f"ja_example_{scope_index[lemma]}.ogg",
        })
    remaining = [lemma for lemma in missing if lemma not in filled]
    originals = read_original_examples()
    authored = 0
    for lemma in remaining:
        sentence = originals.get(lemma)
        if not sentence:
            continue
        selected.append({
            "level": level_by_lemma[lemma],
            "lemma": lemma,
            "sentence_id": "original",
            "contributor": "OpenLingo",
            "sentence": sentence,
            "audio_file": f"ja_example_{scope_index[lemma]}.ogg",
        })
        authored += 1
    remaining = [lemma for lemma in remaining if lemma not in originals]
    selected.sort(key=lambda row: scope_index[row["lemma"]])
    # Identical sentences share one bundled clip so APK size does not grow with repeated audio.
    canonical_by_sentence: dict[str, str] = {}
    for row in selected:
        first = canonical_by_sentence.get(row["sentence"])
        if first is None:
            canonical_by_sentence[row["sentence"]] = row["audio_file"]
        else:
            row["audio_file"] = first
    plan_rows = []
    seen_files: set[str] = set()
    for row in selected:
        if row["audio_file"] in seen_files:
            continue
        seen_files.add(row["audio_file"])
        plan_rows.append(["ja", "jf_alpha", row["sentence"], row["audio_file"]])
    write_tsv(args.output, HEADER, [[row[key] for key in HEADER] for row in selected], args.force)
    write_tsv(args.plan, PLAN_HEADER, plan_rows, args.force)
    print(f"Selected {len(selected):,}/{len(words):,} examples ({len(remaining):,} unmatched; {len(filled):,} alias-matched; {authored:,} original)")
    print(f"Scope file: {args.output}\nAudio plan: {args.plan}")
    if remaining:
        print("Unmatched lemmas:", " | ".join(remaining))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
