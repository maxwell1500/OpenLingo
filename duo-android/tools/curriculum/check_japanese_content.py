#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Automated content QA for the Japanese N5/N4/N3 vocabulary and reading sets.

Checks:
  - scope TSV well-formed, unique, cumulative, at/above target counts;
  - every N5 surface uses only N5-kanji; every N4 surface only N4-kanji;
  - every lemma has a kana reading via UniDic/fugashi;
  - attributed example sentences and their audio plan stay synchronized;
  - passage JSON sets have the target counts, length bands, 3 questions and
    3 options per question, unique IDs, and units in the right level band.

Run from duo-android:
    python tools/curriculum/check_japanese_content.py
"""
from __future__ import annotations

import csv
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
REPO = ROOT.parent
SCOPE = REPO / "docs/curriculum-scope"
AUDIO_TOOLS = ROOT / "tools/curriculum"

ALLOWED_POS = {"noun", "verb", "adj", "adv", "pron", "prep", "conj", "det", "interj", "num", "phrase"}
KANA_RE = re.compile(r"^[\u3040-\u309f\u30fc]+$")
JP_RE = re.compile(r"[\u3040-\u30ff\u4e00-\u9fff]")
HIRA_CHOUONPU_RE = re.compile(r"[\u3040-\u309f]ー")
KATAKANA_RE = re.compile(r"[\u30a1-\u30fa\u30fd-\u30fe]")
COLLOQUIAL_CHOUONPU = {
    "あー、何か今日は何もしたくない気分だよ。",
    "ふーん、そうか。まあ適当に頑張ってくれ。",
}


def read_scope(name: str) -> list[tuple[str, str, str]]:
    lines = [l for l in (SCOPE / name).read_text(encoding="utf-8").splitlines() if l.strip()]
    if lines[0] != "lemma\tgloss\tpart_of_speech":
        raise SystemExit(f"{name}: bad header")
    rows = []
    for line in lines[1:]:
        parts = line.split("\t")
        if len(parts) != 3:
            raise SystemExit(f"{name}: bad row {line!r}")
        rows.append((parts[0], parts[1], parts[2]))
    return rows


def read_kanji(name: str) -> set[str]:
    return set("".join((SCOPE / name).read_text(encoding="utf-8").split()))


def check_scope() -> list[str]:
    failures: list[str] = []
    from fugashi import Tagger

    tagger = Tagger()

    def reading(word: str) -> str:
        out = []
        for tok in tagger(word):
            f = tok.feature
            p = getattr(f, "kana", None) or getattr(f, "kanaBase", None) or tok.surface
            out.append("".join(chr(ord(c) - 0x60) if "ァ" <= c <= "ヶ" else c for c in p))
        return "".join(out)

    n5_kanji = read_kanji("ja-n5-kanji.txt")
    n4_kanji = read_kanji("ja-n4-kanji.txt")
    n3_kanji = read_kanji("ja-n3-kanji.txt")
    n2_kanji = read_kanji("ja-n2-kanji.txt")
    for name, rows, target, kanji, kanji_name in [
        ("ja-n5.tsv", read_scope("ja-n5.tsv"), 800, n5_kanji, "N5"),
        ("ja-n4.tsv", read_scope("ja-n4.tsv"), 1600, n4_kanji, "N4"),
        ("ja-n3.tsv", read_scope("ja-n3.tsv"), 3198, n3_kanji, "N3"),
        ("ja-n2.tsv", read_scope("ja-n2.tsv"), 3298, n2_kanji, "N2"),
    ]:
        lemmas = [r[0] for r in rows]
        if len(rows) < target:
            failures.append(f"{name}: {len(rows)} entries < target {target}")
        if len(lemmas) != len(set(lemmas)):
            failures.append(f"{name}: duplicate surfaces")
        for lemma, gloss, pos in rows:
            if not lemma.strip() or not gloss.strip():
                failures.append(f"{name}: blank lemma/gloss {lemma!r}")
            if pos not in ALLOWED_POS:
                failures.append(f"{name}: bad pos {pos!r} for {lemma}")
            if not JP_RE.search(lemma):
                failures.append(f"{name}: non-Japanese lemma {lemma!r}")
            outside = sorted({c for c in lemma if "\u4e00" <= c <= "\u9fff" and c not in kanji})
            if outside:
                failures.append(f"{name}: {lemma} uses {kanji_name} out-of-scope kanji {''.join(outside)}")
            if KANA_RE.match(lemma):
                # Pure-kana lemma: validate the lemma itself instead of
                # re-tokenizing through UniDic, whose kana output can inject
                # a chōonpu that the source lemma does not contain.
                got = lemma
            elif lemma == "Tシャツ":
                got = "てぃーしゃつ"
            else:
                got = reading(lemma)
            if not got or "*" in got or not re.match(r"^[\u3040-\u309f\u30fc]+$", got):
                failures.append(f"{name}: no kana reading for {lemma!r} (got {got!r})")
            if not KATAKANA_RE.search(lemma) and (HIRA_CHOUONPU_RE.search(got) or HIRA_CHOUONPU_RE.search(lemma)):
                failures.append(f"{name}: native lemma has hiragana chōonpu in reading {got!r} for {lemma!r}")
    n5 = {r[0] for r in read_scope("ja-n5.tsv")}
    n4 = {r[0] for r in read_scope("ja-n4.tsv")}
    n3 = {r[0] for r in read_scope("ja-n3.tsv")}
    n2 = {r[0] for r in read_scope("ja-n2.tsv")}
    if not n5 <= n4:
        failures.append("ja-n4.tsv is not cumulative over ja-n5.tsv")
    if not n4 <= n3:
        failures.append("ja-n3.tsv is not cumulative over ja-n4.tsv")
    if not n3 <= n2:
        failures.append("ja-n2.tsv is not cumulative over ja-n3.tsv")
    return failures


def check_vocabulary() -> list[str]:
    """Validate kana readings across all 6 Japanese*VocabData.kt files and reject
    native hiragana chōonpu in the learner-facing N5/N4 WORDS tables."""
    failures: list[str] = []
    curriculum = ROOT / "app/src/main/java/com/openlingo/app/data/local/curriculum"
    vocab_files = (
        "JapaneseN5VocabData.kt",
        "JapaneseN4VocabData.kt",
        "JapaneseN3VocabData.kt",
        "JapaneseN3ExtensionVocabData.kt",
        "JapaneseN3GrowthVocabData.kt",
        "JapaneseN2VocabData.kt",
    )
    for name in vocab_files:
        text = (curriculum / name).read_text(encoding="utf-8")
        if name == "JapaneseN3VocabData.kt":
            for line_number, line in enumerate(text.splitlines(), 1):
                match = re.search(r'option\(id = \d+, text = "([^"]+)", romaji = "([^"]+)"', line)
                if not match:
                    continue
                lemma, reading = match.group(1), match.group(2)
                if not KANA_RE.match(reading):
                    failures.append(f"{name}:{line_number}: non-kana reading {reading!r} for {lemma!r}")
            continue
        active = False
        for line_number, line in enumerate(text.splitlines(), 1):
            if "private val WORDS" in line:
                active = True
                continue
            if active and "trimIndent()" in line:
                break
            if not active or "|" not in line:
                continue
            parts = line.split("|")
            if len(parts) < 2 or parts[0] == "lemma":
                continue
            lemma, reading = parts[:2]
            if not KANA_RE.match(reading):
                failures.append(f"{name}:{line_number}: non-kana reading {reading!r} for {lemma!r}")
            if name in ("JapaneseN5VocabData.kt", "JapaneseN4VocabData.kt") and len(parts) == 5:
                if not KATAKANA_RE.search(lemma) and (
                    HIRA_CHOUONPU_RE.search(lemma) or HIRA_CHOUONPU_RE.search(reading)
                ):
                    failures.append(f"{name}:{line_number}: native hiragana chōonpu in {lemma!r}/{reading!r}")
    return failures


def check_word_banks() -> list[str]:
    """Ensure every Japanese WORD_BANK challenge requires at least 2 correct tiles."""
    failures: list[str] = []
    curriculum = ROOT / "app/src/main/java/com/openlingo/app/data/local/curriculum"
    for path in sorted(curriculum.glob("Japanese*.kt")):
        text = path.read_text(encoding="utf-8")
        for match in re.finditer(
            r"challenge\(id = (\d+)[^)]*type = ChallengeType\.WORD_BANK[^)]*\)\s*\{([^}]*)\}",
            text,
            re.S,
        ):
            challenge_id, body = match.group(1), match.group(2)
            correct_count = len(re.findall(r"correct = true", body))
            if correct_count < 2:
                failures.append(
                    f"{path.name}: WORD_BANK challenge {challenge_id} has only {correct_count} correct tile(s) (minimum 2)"
                )
    return failures


def check_passages(name: str, expected: int, min_len: int, max_len: int, units: set[int]) -> list[str]:
    failures: list[str] = []
    specs = json.loads((AUDIO_TOOLS / name).read_text(encoding="utf-8"))
    if len(specs) != expected:
        failures.append(f"{name}: {len(specs)} passages, expected {expected}")
    ids = set()
    for s in specs:
        sid = s.get("id")
        if sid in ids:
            failures.append(f"{name}: duplicate passage id {sid}")
        ids.add(sid)
        if s.get("unitId") not in units:
            failures.append(f"{name}: passage {sid} has unit {s.get('unitId')}")
        body = s.get("body", "").strip()
        n = len(body)
        if not (min_len <= n <= max_len):
            failures.append(f"{name}: passage {sid} length {n} outside {min_len}..{max_len}")
        if not JP_RE.search(body):
            failures.append(f"{name}: passage {sid} is not Japanese")
        qs = s.get("questions", [])
        if len(qs) != 3:
            failures.append(f"{name}: passage {sid} has {len(qs)} questions, expected 3")
        for qi, q in enumerate(qs):
            if len(q) == 4 and all(isinstance(x, str) and x.strip() for x in q):
                continue
            if len(q) == 3 and isinstance(q[1], list) and len(q[1]) >= 2 and all(str(x).strip() for x in q[1]) and q[2] in range(len(q[1])):
                continue
            failures.append(f"{name}: passage {sid} q{qi + 1} has bad shape")
    return failures


def check_examples() -> list[str]:
    failures: list[str] = []
    source = SCOPE / "japanese-examples.tsv"
    plan_path = ROOT / "tools/audio/japanese_examples.tsv"
    asset = ROOT / "app/src/main/assets/curriculum/japanese-examples.tsv"
    if not source.is_file() or not plan_path.is_file() or not asset.is_file():
        return ["Japanese examples: scope TSV, audio plan or bundled runtime asset is missing"]
    if source.read_bytes() != asset.read_bytes():
        failures.append("Japanese examples: runtime asset differs from the attributed scope TSV")
    with source.open(encoding="utf-8", newline="") as stream:
        rows = list(csv.DictReader(stream, delimiter="\t"))
    with plan_path.open(encoding="utf-8", newline="") as stream:
        plan = list(csv.DictReader(stream, delimiter="\t"))
    if len(plan) != len({row.get("audio_file", "") for row in rows}):
        failures.append(f"Japanese examples: plan has {len(plan)} clips for {len({row.get('audio_file', '') for row in rows})} distinct example clips")
    plan_by_file = {clip.get("file", ""): clip for clip in plan}
    scopes = {"N5": set(r[0] for r in read_scope("ja-n5.tsv")),
              "N4": set(r[0] for r in read_scope("ja-n4.tsv")),
              "N3": set(r[0] for r in read_scope("ja-n3.tsv")),
              "N2": set(r[0] for r in read_scope("ja-n2.tsv"))}
    counts = {"N5": 0, "N4": 0, "N3": 0, "N2": 0}
    seen_lemmas: set[str] = set()
    seen_files: dict[str, str] = {}
    end_punct = set("。？！？」』）.!?")
    kanji_re = re.compile(r"[\u4e00-\u9fff]")
    kanji_overlap_warnings: list[str] = []
    for i, row in enumerate(rows):
        level, lemma = row.get("level", ""), row.get("lemma", "")
        sentence, sid, contributor, filename = (row.get(k, "") for k in ("sentence", "sentence_id", "contributor", "audio_file"))
        if level not in scopes or lemma not in scopes.get(level, set()):
            failures.append(f"Japanese example {lemma!r}: not in its {level} scope")
        counts[level] = counts.get(level, 0) + 1
        if lemma in seen_lemmas:
            failures.append(f"Japanese examples: duplicate lemma {lemma}")
        seen_lemmas.add(lemma)
        is_tatoeba = sid.isdigit() and contributor and contributor != r"\N"
        is_original = sid == "original" and contributor == "OpenLingo"
        if not (is_tatoeba or is_original):
            failures.append(f"Japanese example {lemma}: missing Tatoeba or OpenLingo attribution")
        if not 8 <= len(sentence) <= 48 or not JP_RE.search(sentence) or "\t" in sentence:
            failures.append(f"Japanese example {lemma}: invalid Japanese sentence shape")
        if not sentence or sentence[-1] not in end_punct:
            failures.append(f"Japanese example {lemma}: missing Japanese end punctuation in {sentence!r}")
        lemma_kanji = set(kanji_re.findall(lemma))
        if lemma_kanji and not (lemma_kanji & set(sentence)):
            kanji_overlap_warnings.append(f"{level} {lemma}: {sentence}")
        if HIRA_CHOUONPU_RE.search(sentence) and sentence not in COLLOQUIAL_CHOUONPU:
            failures.append(f"Japanese example {lemma}: unapproved native hiragana chōonpu in sentence")
        if not re.fullmatch(r"ja_example_\d+\.ogg", filename):
            failures.append(f"Japanese example {lemma}: invalid audio file {filename!r}")
        prior_sentence = seen_files.get(filename)
        if prior_sentence is not None and prior_sentence != sentence:
            failures.append(f"Japanese example {lemma}: audio file {filename} is shared by different sentences")
        seen_files[filename] = sentence
        clip = plan_by_file.get(filename)
        if clip is None or (clip.get("lang"), clip.get("voice"), clip.get("text"), clip.get("file")) != ("ja", "jf_alpha", sentence, filename):
            failures.append(f"Japanese example {lemma}: audio plan row does not match the attributed source")
    if set(plan_by_file) != set(seen_files):
        failures.append(f"Japanese examples: audio plan files do not match referenced clips ({len(plan_by_file)} vs {len(seen_files)})")
    for level, floor in (("N5", 700), ("N4", 900), ("N3", 600), ("N2", 100)):
        if counts[level] < floor:
            failures.append(f"Japanese examples: {level} has {counts[level]} examples, below coverage floor {floor}")
    if kanji_overlap_warnings:
        print(f"WARN: {len(kanji_overlap_warnings)} Japanese example(s) have no kanji overlap with lemma (triage; may include kana/variant spellings or homophones):")
        for w in kanji_overlap_warnings[:25]:
            print(" !", w)
        if len(kanji_overlap_warnings) > 25:
            print(f" ! ... and {len(kanji_overlap_warnings) - 25} more")
    return failures


def main() -> int:
    if hasattr(sys.stdout, "reconfigure"):
        sys.stdout.reconfigure(encoding="utf-8", errors="replace")
    failures = check_scope()
    failures += check_vocabulary()
    failures += check_word_banks()
    failures += check_examples()
    failures += check_passages("ja_n5_passages.json", 20, 40, 120, set(range(20, 28)))
    failures += check_passages(
        "ja_n4_passages.json", 25, 120, 300,
        {28, 29, 40, 41, 42, 43, 44, 45, 46, 47},
    )
    failures += check_passages("ja_n3_passages.json", 16, 150, 250, {48, 49, 52, 53, 56, 57})
    failures += check_passages("ja_n2_passages.json", 2, 250, 450, {58})
    if failures:
        print(f"FAILED: {len(failures)} issue(s)")
        for f in failures:
            print(" -", f)
        return 1
    print("Japanese QA passed: N5/N4/N3/N2 scope, readings, kanji, examples and passages clean.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
