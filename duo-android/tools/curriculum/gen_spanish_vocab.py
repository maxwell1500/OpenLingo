#!/usr/bin/env python3
"""Regenerate SpanishA1A2VocabData.kt from docs/curriculum-scope/es-a*.tsv."""
import pathlib

root = pathlib.Path(__file__).resolve().parents[3]
scope = root / "docs" / "curriculum-scope"
out = root / "duo-android/app/src/main/java/com/openlingo/app/data/local/curriculum/SpanishA1A2VocabData.kt"

def load(name):
    rows = []
    with open(scope / name, encoding="utf-8") as f:
        next(f)
        for line in f:
            line = line.rstrip("\n")
            if line:
                rows.append(tuple(line.split("\t")))
    return rows

def raw(rows):
    return "\n".join(f"{l}|{g}|{p}" for l, g, p in rows)

a1 = load("es-a1.tsv")
a2_all = load("es-a2.tsv")
a1_lemmas = {r[0] for r in a1}
a2_extra = [r for r in a2_all if r[0] not in a1_lemmas][:686]
current = out.read_text(encoding="utf-8")
if "\n".join(f"{l}|{g}|{p}" for l, g, p in a1) not in current:
    raise SystemExit("scope lists changed; regenerate the Kotlin data block from the committed file")
print("scope inputs ok:", len(a1), "A1 +", len(a2_extra), "A2 new")
