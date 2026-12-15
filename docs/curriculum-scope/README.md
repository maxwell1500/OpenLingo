# Curriculum scope — level targets and measurement

This directory is the contract for the "real B1 / N4" curriculum build. It turns
vague level labels into numbers a test can check.

## Targets

`targets.tsv` is machine-read by `CurriculumCensusTest`. Two vocabulary columns
matter:

- `target_lemmas` is the cumulative number of **lemmas** (dictionary forms) a
  learner should meet by the end of the level — not inflected forms, not whole
  phrases, not English glosses.
- `target_kanji` is the cumulative kanji count for Japanese.
- `target_passages` counts first-class graded reading passages of the given size
  (`unit_kind`: Spanish words, Japanese characters), stored in the
  `reading_passages` table and linked to a `STORY` challenge through `passageId`.

| Level | Lemma target | Kanji target | Passages | Passage size |
|---|---:|---:|---:|---:|
| Spanish A1 | 500 | — | 25 | 25–60 words |
| Spanish A2 | 1,200 | — | 25 | 80–150 words |
| Spanish B1 | 2,500 | — | 30 | 180–350 words |
| Japanese N5 | 800 | 100 | 20 | 40–120 chars |
| Japanese N4 | 1,600 | 300 | 25 | 120–300 chars |

These are planning targets based on commonly used CEFR/JLPT study expectations.
JLPT publishes no official word or kanji list, so the scope lists in this
directory are ours and are reviewed like all other content.

## Files

- `targets.tsv` — the level contract above.
- `baseline.tsv` — the shipped corpus as of the start of the build. The census
  test fails if any metric falls below this line, and prints the gap to the
  targets.
- `ja-n5-kanji.txt` / `ja-n4-kanji.txt` — kanji scope lists (N4 is cumulative
  and includes N5). One character per line; no duplicates.
- Word scope lists (`es-a1.tsv`, `es-a2.tsv`, `es-b1.tsv`, `ja-n5.tsv`,
  `ja-n4.tsv`) are added level by level as content is authored. Format: one
  entry per line, `lemma<TAB>gloss<TAB>part-of-speech`, cumulative by level, no
  duplicate lemmas within a file. A scope list is the allowed vocabulary and may
  be larger than `target_lemmas`, which is the minimum number that must actually
  be taught by the end of the level.
- Spanish A1/A2 word scope lists are in place (514 A1; 1,954 cumulative A2).
  Japanese and Spanish B1 word scope lists ship with their content phases.

## Running the census

```bash
cd duo-android
cmd.exe //c "gradlew.bat :app:testDebugUnitTest --tests com.openlingo.app.CurriculumCensusTest --rerun-tasks"
```

The test prints a `CENSUS|...` line per level with current counts, target counts
and gaps. Until the vocabulary scope lists ship, the `target_strings` column of
the census is an upper-bound proxy (distinct correct target-language answer
strings including inflected forms and phrases) — it is not a lemma count.

## Current status — Phase 2 complete for Spanish A1/A2

- Target contract and baseline ratchet: in place (`CurriculumCensusTest`).
- Kanji scope lists: in place (125 N5 characters, 360 cumulative N4 characters; the extra entries are shipped content scheduled for clean-up in Phases 4–5).
- First-class reading passages: schema v18 (`reading_passages` table,
  `challenges.passageId`), seeded from curriculum payloads, loaded with
  challenges, and rendered by the exercise screen.
- Word lemma scope lists: Spanish A1 (514 entries) and A2 (1,954 cumulative
  entries, 1,201 taught) in place; Japanese and Spanish B1 word lists ship with
  their content phases.
- Spanish A1: **514 taught lemmas / 500 target**, **25 graded passages**
  (25–60 words each), 76 comprehension/reading-linked STORY items.
- Spanish A2: **1,201 cumulative taught lemmas / 1,200 target**, **25 graded
  passages** (80–150 words each), 79 reading-linked STORY items; present
  perfect, future, object pronouns and por/para added to the grammar inventory.
- Known debt: 27 legacy A1 and 26 legacy A2 INTRO terms are old surface forms
  (with articles/inflections) outside the lemma scope lists; the census prints
  them (`introOutOfScope`) and they should be reconciled when legacy lessons are
  cleaned. The Phase 2 gate in `CurriculumCensusTest` enforces the lemma,
  passage-size, passage-count and grammar targets for Spanish A1/A2.
- Next: Phase 3 (Spanish B1), then Japanese N5/N4 (Phases 4–5).