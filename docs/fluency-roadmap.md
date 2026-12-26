# Fluency roadmap — what OpenLingo still needs

Status snapshot: **v1.17.0 (versionCode 42)**, 395 tests / 53 XML suites passing, `:app:lintDebug` 0 errors; Phases 1–5, all 9 follow-up audit findings, all 7 UX audit findings, the KanjiVG kana-stroke refresh, the 8-phase audit follow-up, Spanish passage 910049 QA/audio fix, v1.16.0 deep-audit remediation, and v1.17.0 Batch 3 expansion (B1/B2/N4/N3/N2 held-out pools, 97 B2 cognate clues, 12 Mexican Spanish dialogues with `es_mx` audio, and non-DSL reading rebalancing) done (F-Droid resubmission deferred by date/request).

This document is the working backlog for turning OpenLingo from a solid recognition and
grammar trainer into an app that can actually help someone reach conversational fluency.
It covers the gaps, the words/audio question, concrete tickets, acceptance criteria and
risks.

---

## 1. Where the app stands today

### 1.1 Courses and content

| Course | Level claim | Taught lemmas | Graded passages | Notes |
|---|---|---:|---:|---|
| Castilian Spanish (Spain) | A1–B2 foundation | 4,503 cumulative by B2 | 102 (84 A1–B1 + 18 B2) | Meets the scope contract in `docs/curriculum-scope/targets.tsv` (4,500 lemmas / 18 B2 passages). Grammar gaps closed through imperfect subjunctive, reporting verbs and reported commands. |
| Latin American Spanish (Mexico) | A1–B2 foundation | Mirrors course 1 | 102 mirrored | Derived 1:1 from Castilian with offset IDs, regional lexicon and `ustedes` grammar tweaks. Separate progress/checkpoints. |
| Japanese | N5–N2 foundation | N5: 825; N4: 1,970; N3: 3,198; N2: 3,298 cumulative | N5: 20; N4: 25; N3: 16; N2: 2 | Scope lists and passages in place (N3 3,198 / N2 3,298 targets); 0 out-of-scope kanji; Japanese QA passes. |

Corpus totals: **81 units / 1,844 lessons / 26,890 seeded challenges** (26,790 on lesson paths,
100 held-out) and **267 graded passages**. Spanish scope lists hold A1 803 / A2 2,353 cumulative /
B1 2,974 cumulative / B2 4,504 cumulative lemmas. Japanese scope lists hold N5 825 / N4 1,970 /
N3 3,198 / N2 3,298 cumulative lemmas and 125 / 360 / 1,047 / 1,047 cumulative kanji.

### 1.2 What the learner can practise today

- Multiple choice (`SELECT`, `ASSIST`, `MATCH_PAIRS`, `CONJUGATE`, `STORY`, `LISTEN`).
- Constrained production (`WORD_BANK`, `FILL_BLANK`).
- Ungraded `INTRO` cards.
- Reading passages are first-class content for all three courses (title → body → comprehension questions).
- Spanish vocabulary has example sentences across all 4,483 taught forms; Japanese has 3,298 examples (3,213 Tatoeba + 85 original) with bundled audio on 2,607 shared clips.
- FSRS review includes typed recall, sentence cloze, context and audio reveal.
- Practice provides shadowing/recording with a self-check rubric, level/unit-filtered typed writing with hints, dictation, dialogues, skills checks, timed per-band mock sections and optional practice-exam papers for every band (reading/listening/writing with section timers and score breakdown, practice only); speaking scoring remains self-assessed by decision.

### 1.3 Remaining gaps

- Beyond-contract breadth (Spanish C1 / Japanese N1) is not planned or claimed; A1–B2 and N5–N2 contracts are met as of Phase 3.
- Optional practice-exam papers are practice only (not official DELE/JLPT papers, scores or certificates); timed mocks are local practice, not certified scores.
- Pronunciation scoring is not available: Phase 4 decided against bundling a speech-recognition model and ships a self-check rubric instead (`docs/language-quality-plan.md`).
- Native-speaker review is not a release gate by design; automated QA plus user reports are the quality loop.
- A physical-device and full spoken TalkBack pass remain release-quality work (emulator TalkBack smoke done on v1.15.1).
- F16 `MainViewModel` split is done in v1.15.2 (`MainUiModels`, `LearnerContentState`, `ExerciseSession`, `ExerciseGrader`); remaining documented deferrals are ~1.4 MiB Spanish duplicate example-clip dedupe and Kokoro G2P as a local pre-release check (not CI). All 29 multilingual-embedding question flags were manually triaged as passage-supported with no answer-key changes; the heuristic remains non-gating. See `docs/audit-final-2026-12-18.md`, `docs/remediation-2026-12-18.md` and `docs/ux-remediation-2026-12-18.md`.
- F-Droid resubmission is deferred until on/after 2027-03-15 (MR !62695 was closed on the six-month policy); recipe is at 1.15.1 / code 31.
- No in-app auto-update: the app stays fully offline (no `INTERNET` permission). Settings shows the installed version and a browser hand-off "Check for updates on GitHub" link; users install new APKs via GitHub Releases (or Obtainium).

### 1.4 Vocabulary/audio numbers checked for this roadmap

| Metric | Current value |
|---|---:|
| Bundled audio clips | 20,418 (9,608 `es`, 4,582 `es_mx`, 6,228 `ja`) |
| Audio bundle size | 140,334,010 bytes (`~133.8 MiB`) |
| Audio manifest | 20,023 clips (Spanish/Mexican/Japanese words + passages + legacy INTRO + 4,483 Spanish example sentences + 3,298 Japanese examples on 2,607 shared clips + 125 dialogue lines) |
| `audioSrc` declarations in curriculum source | Auto-generated across 81 units (vocabulary options, passages, examples, dialogues) |
| `LISTEN` challenge definitions in curriculum source | 102 |
| Seeded challenges | 26,890 |
| Reading passages | 267 (102 per Spanish course; 20 Japanese N5; 25 N4; 16 N3; 2 N2) |
| Spanish legacy INTRO surface forms outside scope | 0 (cleared in v1.9.0) |

The `LISTEN` count is source-level before the derived Mexican course is applied;
the mirror keeps clips only where text is unchanged and clears clips where text
changed, falling back to device `es-MX` TTS.

**Spanish + Mexican vocabulary and passage audio shipped:** all taught Spanish vocabulary has
bundled word clips in Castilian Spanish and a separate Mexican Spanish set; all **102 graded reading
passages per course** have read-along clips (including Mexican replacements where text changed).
All audio was generated on CUDA through `tools/g2p_fixes.make_pipeline()` and encoded at 24 kbps
mono Opus by `duo-android/tools/audio/generate_audio.py`. Mexican audio uses `em_alex` with a
seseo + yeísmo G2P path (`mx_g2p`, covered by `tools/test_g2p_fixes.py`). Current bundle: 20,418
clips / 133.8 MiB; manifest `audio_manifest.tsv` has 20,023 rows. Japanese example sentences add
3,298 rows (3,213 Tatoeba + 85 original) mapped to 2,607 shared `ja_example_*.ogg` clips (N5 825,
N4 1,145, N3 1,228, N2 100). `CurriculumAudioTest` validates manifest existence, SHA-256, declared
text, generated vocabulary and passage coverage; `LatinAmericanSpanishMirrorTest` asserts mirrored
vocabulary/passages use `es_mx`. The 24 legacy/manual INTRO cards missing audio were
also covered (`spanish_legacy_intro.tsv`, `legacy_<id>_<slug>.ogg`, attached via `LegacyIntroAudio.kt`).
**Japanese N5 vocabulary + reading shipped:** 838 N5 lemmas (`ja-n5.tsv`) taught across units 20–27 as
INTRO/SELECT cards with 838 bundled `ja` clips, plus 20 graded N5 passages (50–65 chars, three
comprehension questions each) with 20 read-along clips (`japanese_n5_vocab.tsv`,
`japanese_n5_passages.tsv`). `CurriculumCensusTest` now gates N5 lemmas ≥800, passages ≥20 and
kanji ≥100; the N5 kanji count is 519 with 394 outside the N5 list, so scope tightening is pending.
**Japanese N4 vocabulary + reading shipped:** 1,165 additional N4 lemmas (cumulative 2,003;
`ja-n4.tsv`) with 1,165 bundled `ja` clips across units 28–29 and 40–47, plus 25 graded N4 passages
(120–151 chars) with 25 read-along clips. `CurriculumCensusTest` gates N4 lemmas ≥1,600, passages
≥25 and kanji ≥300; both N5 and N4 overshoot kanji scope (N5: 519 taught/394 outside, N4: 873
taught/544 outside) were later converted to kana surfaces, bringing both levels to 0 out-of-scope
taught kanji; `tools/curriculum/check_japanese_content.py` now validates scope, readings, kanji and
passages and passes. **Spanish example sentences shipped:** all 2,500 taught Spanish scope lemmas now have an example
sentence and bundled read-aloud clip on their INTRO card (2,945 from Tatoeba CC BY 2.0 FR + 8
original; IDs/contributors in `docs/curriculum-scope/spanish-examples.tsv`; audio plan
`spanish_examples.tsv`; schema v19 adds `exampleSentence`/`exampleAudioSrc`). The INTRO card shows the
sentence and a speaker button (mirror course transforms the sentence and falls back to TTS). **Manual/legacy vocabulary audio shipped:** 256 clips attached to the correct target-language options
in manual units 36–37 (`spanish_manual_vocab.tsv`, `ManualVocabularyAudio.kt`).

**Speaking practice (SPEAK-1 core) shipped:** Practice tab → Speaking practice plays the word/sentence
model audio, records the learner with `RECORD_AUDIO` (runtime prompt, cache-only, never uploaded), and
plays the recording back for shadowing. **Writing practice (WRITE-1 core) shipped:** Practice tab →
Writing practice prompts the English gloss and grades typed target-language answers locally with
tolerance for case, punctuation, accents, leading Spanish articles and Japanese readings. Optional
on-device pronunciation scoring and longer free-writing tasks are still open.
**Listening dictation (LISTEN-1 core) shipped:** Practice tab → Listening practice plays a sentence clip
(or TTS fallback) and grades typed dictation locally with accent/punctuation tolerance.
**Dialogue practice shipped:** Practice tab → Dialogue practice offers 23 dialogues (12 Spanish
A1–B2, 11 Japanese N5–N2) with 125 per-line audio clips, English translations and comprehension questions.
**Skills check (study surface) shipped:** Practice tab → Skills check builds a short mixed writing +
listening-dictation quiz from unlocked words, grades locally and shows a score summary. The latest
score is persisted in `checkpoint_scores` under level `"SKILLS"` (course-scoped, included in backups,
shown on the Practice tab) without affecting checkpoint star standing. Formal per-band section checkpoints and a timed mixed mock are shipped (see below); full JLPT/CEFR
exam simulations with official timing/paper sections remain open.
**Contextual FSRS production review shipped:** flashcards show the English meaning first for recall,
then reveal the target word, reading, example sentence and bundled audio on the back. Remaining: more/
longer dialogue and listening-comprehension units, persisted skill checkpoints/mock tests, native review
of all content (Tatoeba sentence curation, Mexican voice provenance/accents, Japanese readings), and the
broader B2/N3 roadmap.

### 1.5 What "fluency" requires beyond the current claims

B1 Spanish and N4 Japanese are useful milestones, not fluency. A realistic planning target
for comfortable everyday conversation is roughly **CEFR B2 Spanish** and **JLPT N3** (with
N2 for comfortable reading), plus a large amount of listening, speaking and free production.
The exact vocabulary counts vary by source; treat B2/N3 as directional targets, not official
lists.

Fluency needs four skills trained together:

1. **Vocabulary breadth and depth** — recall words in context, not just recognise them.
2. **Listening** — connected speech at natural speed across accents.
3. **Speaking** — production, rhythm and pronunciation feedback.
4. **Writing** — free production with tolerant feedback.
5. **Grammar automaticity** — plenty of spaced, varied practice and review.
6. **Assessment** — checkpoints that test skills, not only grammar recall.

---

## 2. Gap analysis (ranked)

> **Historical (2026-12-17):** this section records the gap analysis that drove
> the 1.7–1.10 work and is kept for context. Current status and remaining gaps
> are in §1.3, `docs/language-quality-plan.md` and `docs/three-month-plan.md`.

### Gap 1 — Japanese N5/N4 is unfinished

**Current:** N5/N4 scope lists, taught vocabulary, kanji surfaces (out-of-scope converted to kana), graded passages and the Japanese QA script all ship and pass (`check_japanese_content.py`).

**Why it matters:** It is the single biggest mismatch between the app's claims and its
content. A learner choosing Japanese currently gets a much thinner course than Spanish.

**What to build:**
- `ja-n5.tsv` and `ja-n4.tsv` word scope lists.
- N5: 800 cumulative lemmas / 100 kanji / 20 passages (40–120 chars, furigana).
- N4: 1,600 cumulative lemmas / 300 kanji / 25 passages (120–300 chars).
- Kana → N5 → N4 path with no dead ends.
- Automated Japanese QA: MeCab/UniDic lemmatisation, kanji/furigana coverage, kana-only
  readings, grammar checks where possible.

**Done when:** `CurriculumCensusTest` passes its N5/N4 gates (lemmas, kanji, passage counts
and sizes, grammar focuses, held-out reading) and Japanese QA runs in CI with 0 errors.

### Gap 2 — Vocabulary is recognition-only

**Current:** every taught Spanish word has an example sentence + audio (4,483), all 3,298 Japanese words have examples with audio (3,213 Tatoeba + 85 original; 2,607 shared clips), and typed production paths exist (Writing practice, skills check, contextual FSRS with typed recall + sentence cloze). The 41 legacy A1/A2 INTRO surface forms were moved into the scope lists (`introOutOfScope=0`).

**Why it matters:** Recognising *la manzana* among four options does not let a learner
produce *Quiero una manzana* in conversation. Word count alone does not fix this.

**What to build:**
- One short natural example sentence per taught lemma (per Spanish course; Japanese too
  once the word list exists).
- Production exercises: cloze with context, target-language typing, English → target
  translation prompts with hints.
- FSRS vocabulary reviews that test the word in context (sentence cloze / production),
  not only bare-card recognition.
- Only after that, extend Spanish toward B2 (planning heuristic ~4,000–5,000 lemmas).

**Done when:** every taught lemma has an example sentence and at least one production
exercise; a census/QA check verifies sentence coverage; no legacy out-of-scope INTRO items.

### Gap 3 — Audio coverage is tiny and sentence-poor

**Current:** 20,418 clips / 133.8 MiB across 26,890 challenges (Spanish/Mexican/Japanese
words, 267 passages, legacy/manual vocabulary, 4,483 Spanish examples, 3,298 Japanese
examples on 2,607 shared clips, 125 dialogue lines and B2/N3/N2 content all carry audio);
102 `LISTEN` definitions in the source curriculum. Most audio depends on device TTS only as
a fallback; the Mexican course uses device `es-MX` TTS wherever changed text lacks a clip.

**Why it matters:** Listening is the skill most often missing in reading-heavy apps. Device
TTS voices vary, may be absent offline, and the Mexican voice may not exist on a given
device. A learner cannot learn natural rhythm from isolated word clips alone.

**What to build:** see section 3.2 (audio plan). Priority order:
1. Every taught word + its example sentence.
2. Every `LISTEN` exercise.
3. Every A1/A2 reading passage read-along; then B1.
4. Japanese N5/N4 vocab, readings and listening once content exists.
5. Full Mexican-Spanish audio set (do not keep Castilian clips where text differs).

**Done when:** a checked-in audio manifest covers the agreed tier with no missing files, a
Gradle test enforces coverage and stale-clip invalidation, and the APK-size budget is met.

### Gap 4 — No speaking or pronunciation practice

**Current:** offline shadowing practice ships (record + playback); on-device speech recognition scoring is not implemented.

**Why it matters:** You cannot learn to speak by only tapping options. Learners need to
repeat, compare their output and get feedback.

**What to build:**
- Repeat-after-audio exercises: play the native clip, record the learner, play both back
  at 0.5×/0.75×/1.0× (player already supports speed control).
- Shadowing mode in lessons and reading passages.
- Optional on-device speech recognition for pronunciation/keyword scoring; keep the app
  fully offline and add `RECORD_AUDIO` as a runtime permission with an honest privacy note.
- If on-device recognition is unavailable, still ship record-and-compare rather than nothing.

**Done when:** speaking exercises exist in A1/A2/B1 and Japanese; recording works offline;
microphone permission is optional and clearly explained; behaviour is verified on an
emulator/device.

### Gap 5 — Listening and reading comprehension are narrow

**Current:** Spanish and Japanese graded passages ship with read-along audio; dictation and 23 dialogues with comprehension questions ship. Longer dialogue/listening units remain a scale gap.

**What to build:**
- Graded dialogues (transactional and social) with audio and comprehension questions.
- Dictation exercises (short audio → type what you hear).
- Read-along: passage audio plus sentence highlighting.
- Japanese N5/N4 graded passages with furigana and questions.
- B1/B2-length reading and listening variety, not just standalone sentences.

**Done when:** each level has reading + listening comprehension items with audio and
exercises; Japanese reaches its passage targets.

### Gap 6 — Writing / free production is scaffolded only

**Current:** typed production ships (Writing practice, skills check, FILL_BLANK grading); longer free-writing tasks with model answers/rubrics remain open.

**What to build:**
- Typed translation/production prompts with tolerant grading (accent tolerance, punctuation
  and whitespace normalisation, accepted alternatives).
- Useful error hints rather than only right/wrong.
- Short guided writing tasks (e.g. describe your day) with model answers and rubric.

**Done when:** free-production exercise type exists and is used across A1–B1 and Japanese;
grading tests cover accents, alternatives and common mistakes.

### Gap 7 — Checkpoints test grammar, not all four skills

**Current:** held-out grammar/reading checkpoints plus persisted per-band skill sections (reading/listening/writing/speaking) and a timed mock ship; full official-style exam papers remain open.

**What to build:**
- Skill checkpoints: listening, reading, writing and speaking, in addition to grammar.
- End-of-level can-do statements aligned to CEFR/JLPT.
- Optional timed mock sections in DELE/JLPT style.
- Placement updated for the new skill dimensions where appropriate.

**Done when:** a level checkpoint samples all four skills and a learner's pass/fail is based
on those skills, not only held-out grammar.

### Gap 8 — No native-speaker audit (automated validation + user reviews)

**Current:** automated gates (LanguageTool, spaCy coverage, embeddings triage, mirror tests)
are in place, but no native speaker has reviewed Spanish, Mexican Spanish or Japanese, and
store copy must not claim otherwise.

**What to build:**
- Review batches using `duo-android/tools/review/` or an external review workflow.
- Native review of Mexican dialect transformations, example sentences, audio pronunciations
  and Japanese N5/N4.
- Fix findings and record who reviewed what and when.

**Done when:** each course has a documented review pass and remaining known issues are
listed honestly.

### Gap 9 — Beyond B1/N4

**Current (historical; Phase 3 completed these targets):** Spanish B2 now has 4,503 / 4,500 lemmas and 18 passages; Japanese N3 3,200 / 3,200 lemmas and 16 passages, plus N2 3,300 / 3,300 lemmas and 2 passages (units 60–65, 56–57 and 58). Further C1/N1 breadth is optional roadmap.

**What to build (after the above):**
- B2 Spanish (~4,000–5,000 lemmas) and N3/N2 Japanese scope targets, new passages, complex
  grammar, natural-speed audio, debate/opinion/negotiation tasks.
- Extended reading/listening (podcasts, articles, short fiction) with comprehension tasks.

**Done when:** `targets.tsv` and the content build reach B2/N3 levels with the same
contract and QA gates.

---

## 3. Words and sounds: detailed plan

### 3.1 Words — do we need more?

**Spanish:** not primarily. The two Spanish courses already teach 2,500 cumulative lemmas
against a 2,954-lemma vetted scope list. The urgent work is depth: example sentences,
contextual audio, production drills and fixing the 41 out-of-scope legacy INTRO forms.
Add words only when extending to B2.

**Japanese:** yes, a lot. N5 needs 800 lemmas (and 100 kanji / 20 passages); N4 needs 1,600
cumulative lemmas (and 300 kanji / 25 passages). Word scope lists and taught content are the
main missing pieces.

**Mexican Spanish:** same lemma count as Castilian, but regional vocabulary must actually be
taught, not only swapped in text. The mirror covers `carro`, `computadora`, `celular`,
`boleto`, `jugo`, `papas`, `mesero` and `ustedes`; continue auditing for regional gaps and
avoid teaching words that are only Castilian unless explicitly contrastive.

### 3.2 Sounds — do we need more?

**Yes — thousands of clips, and sentence audio matters more than isolated word clips.**
At ~14 KB/clip currently, audio size must be planned before generation because the app has
**no INTERNET permission**, so clips must ship in the APK.

#### Audio tiers

| Tier | Content | Why first |
|---|---|---|
| T1 | Every taught word + one example sentence for both Spanish courses and Japanese | Core vocabulary and listening foundation; unlocks production and listening |
| T1 | Every `LISTEN` challenge | Existing listening exercises must never depend on device TTS |
| T1 | A1/A2 reading passage read-along | Early listening comprehension; high learner value |
| T2 | B1 passages, dialogues and dictation | Longer connected speech, natural speed |
| T2 | Japanese N5/N4 vocab, passages and listening | Needed when Japanese content ships |
| T3 | Extra recordings, slow/fast versions, full dialogue variants | Polish and accessibility |

#### Rough size estimates

- 2,500 lemmas × 2 Spanish courses = 5,000 sentence clips; Japanese N4 target 1,600 =
  6,600 sentence clips. At current ~14 KB/clip: **~90 MB**; at a reduced mono Opus bitrate
  (~4–8 KB/clip): **~25–55 MB**.
- Isolated word clips double that count if bundled too (another ~90 MB at current rate).
  Recommendation: bundle sentences first; use word clips only where needed for `INTRO`, or
  trim bitrate to fit.
- Passages/dialogues add tens of MB depending on bitrate and completeness; compute after a
  test encode before generating the full set.

#### Audio pipeline requirements

- Generate via the Kokoro-82M workflow documented in `docs/kokoro-tts.md` or an equivalent
  offline-capable TTS; automate with a checked-in script and a manifest
  (`challengeId/text hash/voice/lang/file/sha256`).
- Invalidate clips whenever source text changes; never ship a clip whose text differs from
  the current challenge. The mirror already does this per item; the manifest should enforce
  it globally.
- Confirm the Spanish voice actually matches the intended accent. Kokoro's Spanish voices
  may not provide an authentic Mexican voice; if not, use a separate licensed `es-MX` voice
  or recordings rather than mislabelling Castilian output as Mexican.
- Keep device TTS as an emergency fallback only, not the acceptance target; test on a
  device with no TTS voices installed.
- Deduplicate identical text/voice pairs and choose mono Opus/bitrate deliberately; measure
  APK size in CI or a release checklist.
- Add a Gradle test that every T1 item has a manifest entry, the file exists on disk and
  hashes match; extend `CurriculumAudioTest` rather than replacing it.

### 3.3 Speech tools

- Audio playback already has speed control (`0.5×/0.75×/1.0×`) and ExoPlayer/TTS fallback.
- Speaking work adds optional `RECORD_AUDIO`; if on-device `SpeechRecognizer` is used,
  verify offline availability per device. Keep the no-INTERNET promise and update privacy
  text before release.

---

## 4. Ticket breakdown

Ordering note: finalise the text for vocabulary example sentences **before** batch audio
generation so clips are not generated twice.

| Ticket | Scope | Depends on | Exit criteria |
|---|---|---|---|
| **CUR-4** | Japanese N5 content: word scope list, 800 lemmas, kanji, 20 passages, kana→N5 path | — | N5 census gates pass; Japanese QA script exists and passes |
| **CUR-5** | Japanese N4 content: 1,600 cumulative lemmas, 300 kanji, 25 passages, grammar gaps | CUR-4 | N4 census gates pass; held-out reading checks pass; QA passes |
| **VOC-1** | Example sentence per taught lemma + sentence QA | Current Spanish content; best after CUR-4/5 for shared tooling | Coverage test reports 100% of taught lemmas have a sentence; QA clean |
| **VOC-2** | Production exercises for vocabulary (cloze, typing, translation prompts) | VOC-1 | Production item type(s) in use; accent-tolerant grading tests |
| **VOC-3** | FSRS reviews use contextual/production cards | VOC-2 | Review queue includes sentence/production forms; unit tests |
| **VOC-4** | Clean up 41 legacy A1/A2 INTRO surface forms | Done | 0 `introOutOfScope` entries; scope lists extended and census green |
| **AUD-1** | Audio manifest + generation tooling + bitrate/size decision | — | Script produces manifest and files; hash check test; budget documented |
| **AUD-2** | T1 audio: vocab words/sentences, all LISTEN, A1/A2 passages | VOC-1 for sentences; CUR-4/5 for Japanese | Manifest 100% T1 coverage; offline device test passes; APK within size budget |
| **AUD-3** | Mexican Spanish voice/accent verification and T1/T2 regen | AUD-1; voice decision | Chosen `es-MX` voice verified/reviewed; no changed-text Castilian clip reuse |
| **AUD-4** | T2 audio: B1 passages, dialogues, Japanese passages; T3 optional | AUD-2; LISTEN-1 | Manifest coverage; size check |
| **LISTEN-1** | Graded dialogues + listening comprehension + dictation + read-along UI | AUD-1 | New exercise content and screens tested; device playback check |
| **SPEAK-1** | Recording + playback/shadowing + optional on-device speech scoring | — | Runtime permission flow; offline recording works; emulator/device verified |
| **WRITE-1** | Free typed translation/production with tolerant grading and error hints | — | New exercise type + grading tests for accents/alternatives |
| **ASSESS-1** | Skill-based checkpoints and CEFR/JLPT can-do statements | LISTEN-1, SPEAK-1, WRITE-1 | Checkpoint samples all skills; tests; migration if schema changes |
| **REVIEW-1** | Native review of Spanish, Mexican Spanish and Japanese content/audio | CUR-4/5, VOC-1, AUD-3 | Review notes recorded; findings fixed or listed |
| **BEYOND-1** | B2 Spanish / N3 Japanese scope targets and content phases | All above | New `targets.tsv` rows and content build meet gates |

---

## 5. Release gates and measurement

A release can claim a level/skill only when:

1. `CurriculumCensusTest` gates pass for that course/level.
2. Structural/grammar/audio/dictionary tests pass, including the mirror contract.
3. Automated content QA passes (Spanish: LanguageTool + scope coverage; Japanese: the new
   Japanese QA; mirror: `LatinAmericanSpanishMirrorTest`).
4. Audio manifest coverage for the agreed tier is 100% and hashes match.
5. The APK stays within an explicit size budget and works offline with no TTS voice
   installed (fallback paths tested).
6. Store/README claims match tested content and state that validation is automated plus user reviews, not a native audit.

Metrics to track over time: taught lemmas vs target, passage count/size, percentage of
taught lemmas with example sentences, audio manifest coverage, APK size, listening/speaking/
writing exercise count, skill-checkpoint coverage, and native-review status per course.

---

## 6. Risks and open decisions

- **APK size vs audio completeness.** Full sentence/passage audio can add 100+ MB. Decide
  bitrate, tiering (sentences before isolated words), and whether any optional on-demand
  audio is possible (currently impossible without INTERNET; local import could be explored).
- **Mexican voice availability.** Confirm whether the chosen TTS provides authentic Mexican
  Spanish; otherwise budget for another voice or recordings.
- **Device TTS inconsistency.** Not a substitute for core audio; test devices with no
  offline TTS voices.
- **No native-speaker audit by design.** We will not require a native-speaker audit; automated gates (census, structure, grammar, audio manifest, Spanish/Japanese QA, G2P tests) validate release content, and reported issues are corrected through normal user-review cadence. Label claims accordingly. See `docs/language-quality-plan.md`.
- **Rule-based mirroring.** The Mexican course is derived from Castilian text; even with
  tests and overrides, some phrases may sound stiff. Native review is needed.
- **Privacy promise.** Adding microphone/speech recognition requires careful permission
  handling and updated copy while keeping the no-INTERNET guarantee.
- **Japanese QA gap.** LanguageTool has no Japanese support; without MeCab/UniDic + review,
  N5/N4 quality is unproven.
- **Scope creep.** B1/N4 is not fluency; finish depth and skills before extending to B2/N3,
  unless the product goal explicitly requires B2/N3 next.
