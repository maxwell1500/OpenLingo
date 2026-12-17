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
| Spanish B2 | 3,350 | — | 10 | 180–350 words |
| Japanese N5 | 800 | 100 | 20 | 40–120 chars |
| Japanese N4 | 1,600 | 300 | 25 | 120–300 chars |
| Japanese N3 | 2,800 | 250 | 12 | 150–250 chars |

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
- Castilian Spanish word scope lists are in place (803 A1; 2,353 cumulative A2;
  2,974 cumulative B1; 3,374 cumulative B2). Latin American Spanish inherits them via the mirror.
  Japanese N5 word scope list is in place (826 entries after converting out-of-scope kanji surfaces to kana), the cumulative N4 list is in place (1,972 entries), and the cumulative N3 list is in place (2,812 entries; 723 cumulative kanji).
- Japanese example sentences live in `japanese-examples.tsv` (2,812 rows: 2,733 attributed Tatoeba rows + 79 original OpenLingo rows; runtime asset copied byte-for-byte into the app and checked by `check_japanese_content.py` and `JapaneseExampleSentenceTest`). `ja-kanji-aliases.tsv` records the original kanji surface for kana-converted scope lemmas so the generator can match Tatoeba sentences lexically; `japanese-original-examples.tsv` holds the authored fallback rows.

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

## Current status — Phase 3 complete for Spanish A1-B1

- Target contract and baseline ratchet: in place (`CurriculumCensusTest`).
- Kanji scope lists: in place (125 N5, 360 cumulative N4).
- First-class reading passages: schema v18; reading card renders title/body/question from `reading_passages`.
- Word scope lists: Castilian Spanish A1 (782), A2 (2,333 cumulative), B1 (2,954 cumulative) — curated from authored content plus an automated missing-word audit; Latin American Spanish inherits them via the dialect transform; Japanese lists ship with Phases 4–5.
- Spanish A1: 771/500 lemmas taught, 25/25 passages (25–60 words).
- Spanish A2: 1,221/1,200 cumulative lemmas, 25/25 passages (80–150 words), present perfect, future, object pronouns, por/para.
- Spanish B1: **2,521/2,500 cumulative lemmas**, **34 passages** (30 visible of 180–350 words + 4 held-out checkpoint passages), imperfect subjunctive, more reporting verbs and reported commands.
- Spanish B2: **3,373/3,350 cumulative lemmas**, **10 passages** (180–350 words), 400-word extension across units 54–55 mirrored to Latin American units 1054–1055.
- Japanese N3: **2,812/2,800 cumulative lemmas**, **12 passages**, 723 cumulative kanji; 500-word extension across units 52–53.
- Automated QA tool: `duo-android/tools/curriculum/check_spanish_content.py` runs LanguageTool (`es`), spaCy (`es_core_news_md`) scope-coverage and multilingual sentence-embedding QA triage over all 84 Spanish passages and the B1 grammar items. Latest run:
  - LanguageTool: 0 errors on passage bodies (5 flags reviewed as false positives/style), 0 errors on correct-form-filled B1 grammar sentences.
  - Content-word scope coverage: **98.5% overall**, 0/84 passages below 95% (last full run before the B2/scope extensions).
  - QA grounding: 20/98 B1 questions flagged for manual triage; all reviewed manually and confirmed correct (cross-lingual embedding heuristic is noisy; treat as a review queue, not an error gate).
- Legacy Spanish INTRO debt is closed: the former 21 A1 / 20 A2 out-of-scope surface forms are now in the cumulative scope lists and the census reports `introOutOfScope=0`. The ≥95% scope-vocabulary readability check remains in the Python QA script.
- Spanish example sentences: `spanish-examples.tsv` (3,353 taught lemmas covered; 3,345 Tatoeba CC BY 2.0 FR with IDs/contributors + 8 original; see `NOTICE`). Japanese example sentences: `japanese-examples.tsv` (2,812 rows: 2,733 Tatoeba + 79 original; N5 826 / N4 1,146 / N3 840; attribution and audio plan enforced by `check_japanese_content.py`, `JapaneseExampleSentenceTest` and `CurriculumAudioTest`), with 2,812 bundled `ja_example_*.ogg` clips. Japanese N5/N4/N3 vocabulary and reading content ships with 0 out-of-scope kanji. The broader fluency backlog is in `docs/fluency-roadmap.md` and the current release gate status is in `docs/language-quality-plan.md`.
