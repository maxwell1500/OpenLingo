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
| Spanish B2 | 4,500 | — | 18 | 180–350 words |
| Japanese N5 | 800 | 100 | 20 | 40–120 chars |
| Japanese N4 | 1,600 | 300 | 25 | 120–300 chars |
| Japanese N3 | 3,198 | 500 | 16 | 150–250 chars |
| Japanese N2 | 3,298 | 100 | 2 | 250–450 chars |

These are planning targets based on commonly used CEFR/JLPT study expectations.
JLPT publishes no official word or kanji list, so the scope lists in this
directory are ours and are reviewed like all other content.

## Files

- `targets.tsv` — the level contract above.
- `baseline.tsv` — the shipped corpus as of the start of the build. The census
  test fails if any metric falls below this line, and prints the gap to the
  targets.
- `ja-n5-kanji.txt` / `ja-n4-kanji.txt` / `ja-n3-kanji.txt` / `ja-n2-kanji.txt`
  — cumulative kanji scope lists (each level includes all earlier levels; N3
  and N2 hold 1,047 characters). One character per line; no duplicates.
- Word scope lists (`es-a1.tsv`, `es-a2.tsv`, `es-b1.tsv`, `es-b2.tsv`,
  `ja-n5.tsv`, `ja-n4.tsv`, `ja-n3.tsv`, `ja-n2.tsv`) are added level by level
  as content is authored. Format: one entry per line,
  `lemma<TAB>gloss<TAB>part-of-speech`, cumulative by level, no duplicate lemmas
  within a file. A scope list is the allowed vocabulary and may be larger than
  `target_lemmas`, which is the minimum number that must actually be taught by
  the end of the level.
- Castilian Spanish word scope lists are in place (803 A1; 2,353 cumulative A2;
  2,974 cumulative B1; 4,504 cumulative B2); Latin American Spanish inherits them
  via the mirror. Japanese word scope lists are in place: N5 825 entries
  (out-of-scope kanji surfaces converted to kana), cumulative N4 1,970, cumulative
  N3 3,198, cumulative N2 3,298; kanji scopes 125 N5 / 360 N4 / 1,047 N3 / 1,047 N2.
- Japanese example sentences live in `japanese-examples.tsv` (3,298 rows: 3,213
  attributed Tatoeba rows + 85 original OpenLingo rows; runtime asset copied
  byte-for-byte into the app and checked by `check_japanese_content.py` and
  `JapaneseExampleSentenceTest`). Identical sentences share one clip, so the
  3,298 examples map to 2,607 `ja_example_*.ogg` clips. `ja-kanji-aliases.tsv`
  records the original kanji surface for kana-converted scope lemmas so the
  generator can match Tatoeba sentences lexically;
  `japanese-original-examples.tsv` holds the authored fallback rows.

## Running the census

```bash
cd duo-android
cmd.exe //c "gradlew.bat :app:testDebugUnitTest --tests com.openlingo.app.CurriculumCensusTest --rerun-tasks"
```

The test prints a `CENSUS|...` line per level with current counts, target counts
and gaps. Until the vocabulary scope lists ship, the `target_strings` column of
the census is an upper-bound proxy (distinct correct target-language answer
strings including inflected forms and phrases) — it is not a lemma count.

## Dialect and review policy

- Standards: **Castilian Spanish (Spain)** (`vosotros`, `coche`, `ordenador`, `billete`, `móvil`, `zumo`) with the bundled `es-ES` audio, and a mirrored **Latin American Spanish (Mexico)** course (`carro`, `computadora`, `celular`, `boleto`, `jugo`, `papas`, `ustedes`, `es-MX` TTS fallback for changed clips). The Castilian lists are the source of truth; the Mexico course is derived 1:1 with offset IDs and is checked by `LatinAmericanSpanishMirrorTest` plus the dialect lint (no `vosotros` family or Peninsular-only markers).
- Japanese standard: Tokyo Japanese.
- **No native-speaker audit by design.** The QA scripts/tests are the validation gate and user-reported issues are fixed in updates; see `docs/language-quality-plan.md`.

## Current status — Phase 3 complete for Spanish A1–B2 and Japanese N5–N2

- Target contract and baseline ratchet: in place (`CurriculumCensusTest`), eight
  levels checked (Spanish A1–B2, Japanese N5–N2).
- Kanji scope lists: in place (125 N5 / 360 cumulative N4 / 1,047 cumulative N3
  and N2).
- First-class reading passages: schema v18; reading card renders title/body/question
  from `reading_passages`; 267 passages ship across the three courses.
- Spanish A1: 771/500 lemmas taught, 25/25 passages (25–60 words).
- Spanish A2: 1,221/1,200 cumulative lemmas, 25/25 passages (80–150 words),
  present perfect, future, object pronouns, por/para.
- Spanish B1: 2,521/2,500 cumulative lemmas, 34 passages (30 visible of 180–350
  words + 4 held-out checkpoint passages), imperfect subjunctive, more reporting
  verbs and reported commands.
- Spanish B2: **4,503/4,500 cumulative lemmas**, **18/18 passages** (180–350
  words) across units 50, 51, 54, 55 and the new stretch units 60–65 (1,130 new
  lemmas; 400-word extension in units 54–55 remains). The mirrored Latin American
  course has the same 28 units / 102 passages.
- Japanese N5: 825/800 cumulative lemmas, 20/20 passages, 124 taught kanji (0
  out-of-scope). Japanese N4: 1,970/1,600 cumulative lemmas, 25/25 passages, 320
  taught kanji (0 out-of-scope). Japanese N3: **3,198/3,198 cumulative lemmas**,
  **16/16 passages**, 935 taught kanji (scope 1,047; units 48, 49, 52, 53, 56, 57).
  Japanese N2: **3,298/3,298 cumulative lemmas**, **2/2 passages**, 136 taught
  kanji (scope 1,047; unit 58).
- Corpus census: 81 units (including the 28-unit Mexican mirror), 1,844 lessons,
  26,890 challenges (26,790 on lesson paths), 267 graded passages.
- Automated QA tool: `duo-android/tools/curriculum/check_spanish_content.py` runs
  LanguageTool (`es`), spaCy (`es_core_news_md`) scope-coverage and multilingual
  sentence-embedding QA triage over all **102 Spanish passages** and the B1
  grammar items. Latest run (2026-12-17, Phase 3):
  - LanguageTool: 0 errors on passage bodies (7 flags reviewed as false
    positives/style: `LAS_NUMBER_MALE`, `MONOSILABOS`, `PORQUE`,
    `AGREEMENT_POSTPONED_ADJ`, `CAPITALIZATION_AFTER_QUESTION_MARK`,
    `COMMA_MARCADOR_DISCURSIVO`), 0 errors on correct-form-filled B1 grammar
    sentences; dialect lint: 0 issues.
  - Content-word scope coverage: **96.6% overall**, 13/102 passages below 95%
    (all B2 prose using above-scope words; scope-coverage is a triage signal, not
    a fail gate).
  - Comprehension grounding: 152 B1/B2 questions checked; all 29 flags from the
    noisy multilingual-embedding heuristic were manually triaged as passage-supported.
    No answer-key changes are needed, and the heuristic remains a non-gating triage signal.
- Japanese QA: `tools/curriculum/check_japanese_content.py` passes — N5/N4/N3/N2
  scope, cumulative checks, readings, kanji, example/plan sync and passage shapes.
  It runs in CI (`content-qa` job).
- Legacy Spanish INTRO debt is closed: the former 21 A1 / 20 A2 out-of-scope
  surface forms are in the cumulative scope lists and the census reports
  `introOutOfScope=0`.
- Spanish example sentences: `spanish-examples.tsv` (4,483 rows covering all
  taught lemmas: 4,475 Tatoeba CC BY 2.0 FR with IDs/contributors + 8 original;
  see `NOTICE`). Japanese example sentences: `japanese-examples.tsv` (3,298 rows:
  N5 825 / N4 1,145 / N3 1,228 / N2 100; 3,213 Tatoeba + 85 original) with 2,607
  bundled `ja_example_*.ogg` clips because identical sentences share a clip.
- Dialogue practice: 23 graded dialogues (12 Spanish A1–B2, 11 Japanese N5–N2)
  with 125 per-line audio clips, English translations and comprehension questions.
- Out-of-scope path kanji: 0 at every shipped level.
- The broader backlog is in `docs/fluency-roadmap.md`; release gate status is in
  `docs/language-quality-plan.md` and the phase plan in `docs/three-month-plan.md`.
