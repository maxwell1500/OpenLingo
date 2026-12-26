# OpenLingo 🦫

**Free, Offline, Open-Source Castilian & Latin American Spanish + Japanese Learning App for Android**

OpenLingo is a 100% free, open-source, native Android app for learning Castilian Spanish (Spain; CEFR A1–B2 foundation), Latin American Spanish (Mexico; CEFR A1–B2 foundation) and Japanese (standard Tokyo; JLPT N5–N2 foundation) — an offline-first, privacy-respecting Duolingo alternative with FSRS-4.5 spaced repetition and bundled Kokoro-82M speech audio. There is no account, no ads, no billing, no tracking, and no `INTERNET` permission at all. Your progress lives entirely on your device — and a chill capybara keeps you company along the way.

**Website:** [maxwell1500.github.io/OpenLingo](https://maxwell1500.github.io/OpenLingo/) · **Download APK:** [Latest GitHub Release](https://github.com/maxwell1500/OpenLingo/releases/latest) · **Current release:** `v1.16.0` (`versionName 1.16.0`, `versionCode 41`) — [GitHub release](https://github.com/maxwell1500/OpenLingo/releases/tag/v1.16.0), signed APK 145,354,683 bytes (~138.6 MiB), SHA-256 `daa96f77067536d08018892b80b9fa09399f26449d51ea31ee9c65d42a1de5bc`. Latest full suite: **395 tests / 53 XML suites / 0 failures**, `:app:lintDebug` **0 errors**.

<p align="center">
  <img src="duo-android/fastlane/metadata/android/en-US/images/phoneScreenshots/1_map.png" width="22%" alt="Lesson map" />
  <img src="duo-android/fastlane/metadata/android/en-US/images/phoneScreenshots/2_exercise.png" width="22%" alt="Grammar exercise with rule card" />
  <img src="duo-android/fastlane/metadata/android/en-US/images/phoneScreenshots/6_flashcards.png" width="22%" alt="FSRS flashcards" />
  <img src="duo-android/fastlane/metadata/android/en-US/images/phoneScreenshots/7_characters.png" width="22%" alt="Kana tracing" />
</p>

## Origin & Attribution

OpenLingo's Android application (`duo-android/`) is **original work** — a native Kotlin and Jetpack Compose app written from scratch for this project in September 2026, with its own curricula, bundled audio, and on-device progress store.

This repository has its origins in [**duolingo-clone**](https://github.com/sanidhyy/duolingo-clone), a Next.js web application created by **Sanidhya Kumar Verma** — the MIT-licensed project this one grew out of, and the reason this repository exists at all. The original web application has since been replaced by the native Android app, and **no upstream application source code remains in the current source tree** — it remains retrievable from this repository's git history, where it is covered by the same MIT licence. His original MIT licence and copyright are retained in full and unchanged in [LICENSE](LICENSE), and the full account is in [NOTICE](NOTICE).

Thanks to Sanidhya for building the project this started from, and for licensing it openly.

## Features

- Offline curricula: **three courses** — Castilian Spanish (Spain), Latin American Spanish (Mexico), and Japanese — with 81 units (28 Castilian + 28 mirrored Latin American + 25 Japanese), 1,844 lessons and 26,890 seeded challenges (26,790 on lesson paths) including 267 graded reading passages. Each Spanish course meets the A1–B2 scope contract in `docs/curriculum-scope/`: 4,503 taught lemmas by B2 (4,500 target) and 18 B2 passages (102 passages per course). Japanese meets N5–N2 targets with bundled audio and 0 out-of-scope kanji: N5 825/800 lemmas, N4 1,970/1,600, N3 3,198/3,198, N2 3,298/3,298, with 20/25/16/2 passages. The Latin American Spanish course is a complete mirror of Castilian Spanish with separate progress and regional vocabulary/grammar tweaks. The 41 legacy Spanish A1/A2 INTRO forms are in the cumulative scope lists (`introOutOfScope=0`).
- **Spanish and Japanese example sentences**: every generated Spanish vocabulary INTRO card carries an example sentence and bundled read-aloud clip (4,483 sentences: 4,475 from Tatoeba CC BY 2.0 FR + 8 original; attribution in `NOTICE` and `docs/curriculum-scope/spanish-examples.tsv`). Japanese adds 3,298 example sentences with bundled `ja_example_*.ogg` audio (N5 825, N4 1,145, N3 1,228, N2 100; 3,213 Tatoeba CC BY 2.0 FR + 85 original OpenLingo-authored) covering every scope word; identical sentences share one clip (2,607 distinct clips); used by the INTRO card, speaking/listening/writing practice and FSRS context.
- **Speaking practice (optional):** Practice tab → Speaking practice lets you listen to a sentence, record yourself with the microphone, and play the recording back for shadowing, with a three-point self-check rubric (words understood, rhythm and endings, meaning kept). Recordings stay in the app cache and no speech-recognition model or network permission is bundled.
- **Writing practice:** Practice tab → Writing practice prompts the English meaning, linked to the lesson map with level and unit filters, and grades a typed target-language answer locally, tolerating case, punctuation, accents, a leading Spanish article, and Japanese readings. Near misses get specific hints (missing dakuten, English meaning typed, check the ending/spelling).
- **Listening practice:** Practice tab → Listening practice plays a bundled sentence clip and grades typed dictation locally with accent/punctuation tolerance.
- **Dialogue practice:** Practice tab → Dialogue practice offers 23 short conversational dialogues (12 Spanish A1–B2 and 11 Japanese N5–N2) with 125 per-line audio clips, English translations and comprehension questions.
- **Skills check:** Practice tab → Skills check runs a short mixed quiz of typed production and listening dictation with a local score summary; the latest score is saved locally under the `SKILLS` key (backed up with checkpoint scores) and shown on the Practice tab, while level checkpoint scores stay unaffected.
- **Level skills check + mock + practice exam:** Practice tab → Level skills check samples reading, listening, writing and self-shadowed speaking for the current band, shows can-do feedback, and persists each section (`<BAND>:READING` etc.); the timed mock mixes reading/dictation/writing and saves `<BAND>:MOCK`. An optional practice-exam mode lets you choose any band of the active course, sit Reading, Listening and Writing sections with per-section timers, and see a score breakdown saved as `<BAND>:EXAM_*` / `<BAND>:EXAM` — clearly labelled practice only, never an official DELE/JLPT exam, score or certificate, and never required to progress.
- **Contextual FSRS review:** flashcards require typed target-word production recall (accent/article/Japanese-reading tolerant), show a sentence cloze when the example contains the target word, then reveal the target word, reading, full example sentence and audio; the learner still chooses Again/Hard/Good/Easy to schedule the card.
- **How vocabulary is measured**: `docs/curriculum-scope/` defines per-level lemma targets, graded-passage targets and kanji scope lists; `CurriculumCensusTest` reports taught lemmas, passage sizes and grammar coverage against them. The old distinct-correct-string count (`target_strings` in the census) is only an upper-bound proxy, not a level claim. The FSRS `vocab_schedule` table still starts as a 14-card seed (6 Spanish, 8 Japanese) and gains one card per distinct taught form per language as the learner answers.
- **Production-first exercises**: word bank assembly, verb conjugation, and typed fill-in-the-blank make the learner produce a target-language form instead of only recognising one from the options
- **Grammar rule cards**: each grammar challenge can carry a short rule that is shown alongside the challenge and repeated in the wrong-answer feedback, so the reason an answer is right arrives at the moment the learner gets it wrong
- **Verb conjugation** (`CONJUGATE`): the options are inflected forms of a single word rather than translations, so the learner picks the right entry in the paradigm, not the right meaning
- **Typed fill-in-the-blank** (`FILL_BLANK`): the learner types the missing form into a sentence scaffold. Grading forgives a missing Spanish accent and folds the full-width characters a Japanese IME emits, while still rejecting wrong word order and wrong inflected forms
- **Listening in the target language**: all 102 listening challenges are answered in the language being learned, not with English glosses
- Bundled Kokoro-82M TTS audio (Ogg) — every word and phrase is pronounceable, no network needed
- **Checkpoint tests**: CEFR A1/A2/B1/B2 and JLPT N5/N4/N3/N2 level mastery tests with celebratory pass badges and auto-queueing of missed questions. A session leads with a held-out pool of unseen sentences in the same grammar structures, which never appear on a lesson path, and tops that up with taught items.
- **FSRS-4.5 spaced repetition**: Modern Free Spaced Repetition Scheduler algorithm for vocabulary review with 4-grade rating (Again, Hard, Good, Easy) and due-count badges
- **Per-unit vocabulary list**: every word a unit teaches as one browsable, listenable list, grouped by the lesson that teaches it, reachable from the unit header on the lesson map. The list is derived from the corpus rather than from the FSRS review schedule, so a unit is never capped by how many review cards happen to be seeded: a Spanish unit that teaches 30 words lists 30
- **Offline tap-to-lookup dictionary**: tap any word in a question, story line or option — or hold an answer — to get its definition, its audio, and the sentence it came from, with no network and no bundled dictionary asset. The headwords and glosses are the target-language answers the curriculum already teaches and the English the same challenge already pairs them with. A distractor is deliberately not a headword, so a word the unit is teaching the learner to reject never gets an authoritative definition
- **Generated structure drills**: each unit's conjugation tables are derived from the lessons it already has — no drill code, no separately authored content. A paradigm groups every form the unit teaches under one grammar point, rows carry a speaker, and `PRACTISE` quizzes one form at a time using the same comparison a lesson uses, so a missing Spanish accent is forgiven in both and a Japanese dakuten is in neither. Nothing in a drill touches your progress: it is a study surface, not an attempt
- **Error-specific in-context hints**: a wrong answer explains itself. The app knows which grammar error the option the learner picked encodes, and says so — "hablaron is the right tense but the wrong person or number" — then states the rule and the form that fills the slot, instead of "try again"
- **Mistake reviews that teach**: the mistakes you have made come back with the rule attached, shown *before* you re-attempt them, so a repeat mistake is a chance to learn the rule rather than a second guess
- **Your own daily goal**: set your daily XP quest to 10, 20, 30, 50 or 100 in Settings. It is a real per-user setting, it survives a backup and restore, and an app upgrade leaves every existing learner on exactly the quest they had
- **Adaptive difficulty**: Real-time accuracy tracking across every exercise type (`SELECT`, `ASSIST`, `WORD_BANK`, `LISTEN`, `MATCH_PAIRS`, `STORY`, `CONJUGATE`, `FILL_BLANK`) with weakest-area prioritization in practice and profile breakdown
- **Story mode**: Interactive narrative reading comprehension challenges with character dialogue, offline audio, and question prompts
- **Placement test**: Quick cross-curriculum assessment on first launch allowing experienced learners to test out of earlier levels
- Winding S-curve lesson map with golden crowns per completed unit
- Daily quests and streaks with streak repair after a missed day
- Spaced-repetition mistakes review (Practice tab)
- Kana tracing for all 46 hiragana + 46 katakana with smooth stroke paths derived from KanjiVG (CC BY-SA 3.0; see `NOTICE`), plus 60-second Kana Blitz
- Dark mode (System / Light / Dark) and 4 theme accents: Onsen Teal, Matcha Green, Sakura Pink, Yuzu Citrus
- Home-screen widget showing your streak and daily quest progress
- Optional 7 PM offline streak reminder
- JSON backup export/import (v2 with checkpoints and FSRS schedules) for moving progress between devices — no cloud required
- Offline by default: no `INTERNET` permission, no telemetry, and no in-app network requests. If you tap **Report a content issue**, OpenLingo opens your browser on a prefilled GitHub URL containing the course and exercise text; **Check for updates on GitHub** in Settings opens the public releases page the same way; the browser sends the request to GitHub, and you decide what to do there. Progress leaves through a JSON export only if you choose to share it. Android's own system backup may also include the app database and preferences (see [PRIVACY.md](PRIVACY.md#5-your-backups-are-yours)).

## Language standard, dialect and QA

- **Two Spanish courses.** **Castilian Spanish (Spain)** uses Peninsular forms (`vosotros`, `coche`, `ordenador`, `billete`, `móvil`, `zumo`) and the bundled `es-ES` audio. **Latin American Spanish** is a mirrored course tweaked for Mexico (`carro`, `computadora`, `celular`, `boleto`, `jugo`, `papas`, `ustedes` replacing `vosotros`, and so on) with separate units, lessons, progress and checkpoints (unit/lesson/challenge IDs offset; course id 3).
- **Mexican audio:** changed Mexican items use separately generated `es_mx` clips where present (`em_alex`, seseo/yeísmo G2P) and fall back to device `es-MX` TTS for the longest changed examples; unchanged items reuse the Castilian clips. Bundle size and the offline-audio decision are documented in `docs/audio-budget.md`.
- **Japanese is standard Tokyo Japanese.**
- **Mirrored-course contract:** `LatinAmericanSpanishMirrorTest` checks the mirror 1:1 (unit/lesson/challenge/passage/option counts and IDs), asserts no Castilian-only markers survive, checks regional words are present and that no challenge repeats an option text.
- **No native-speaker audit by design.** Content is validated by structural tests, LanguageTool (`es`) grammar/spelling, scope-vocabulary coverage, comprehension-question triage, Japanese UniDic/scope QA and pronunciation checks; reported content issues are corrected through normal user-review updates. Wrong-answer feedback and Settings include **Report a content issue**, which opens a prefilled public GitHub issue form (course, challenge ID, prompt, answers); the app itself still sends nothing and has no `INTERNET` permission. Release copy does not claim a native review. See `docs/language-quality-plan.md`.

## Curriculum

Each course is organized into sequential units that unlock in sequence along the S-curve map:

- **Spanish** — CEFR A1 → A2 → B1 → B2 (Castilian Spain + 1:1 mirrored Latin American Mexico): greetings and everyday phrases, food and routines, city and travel, shopping and money, health, past tenses and narrative, the irregular and stem-changing preterite, the past perfect, the conditional with its connectives, the subjunctive, the imperative, direct and indirect object pronouns, `gustar`, reflexive verbs including impersonal `se`, the subjunctive perfect and the unreal past, reported speech with and without backshift, `por` against `para`, everyday vocabulary, and B2 extension/stretch units (units 50–51, 54–55, 60–65)
- **Japanese** — JLPT N5 → N4 → N3 → N2: kana, greetings, loanwords and katakana, daily verbs, counters and kanji basics, te-forms, potential/ability, politeness, the past tense, plain vs polite register, い/な adjectives, ability, opinion, the giving/receiving trio, the passive (受身), the causative (使役), relative clauses (修飾節), the three conditionals (〜たら / 〜なら / 〜ば), the polite volitional (〜ましょう), 尊敬語 and 謙譲語, the three readings of られる, necessity (〜なければなりません), permission (〜てもいい) and experience (〜たことがあります), plus N3/N2 vocabulary and reading units (units 48–49, 52–53, 56–58)

**Level status.** Spanish **A1, A2, B1 and B2 meet their scope contract** in both Castilian Spanish (Spain) and Latin American Spanish (Mexico): 771 A1, 1,221 cumulative A2, 2,521 cumulative B1 and 4,503 cumulative B2 taught lemmas (scope lists 803 A1 / 2,353 cumulative A2 / 2,974 cumulative B1 / 4,504 cumulative B2 after clearing the legacy 41 A1/A2 INTRO forms); 25 A1, 25 A2, 30 visible B1 + 4 held-out B1 and 18 B2 graded reading passages (180–350 words at B1/B2) per Spanish course — 102 passages per course. B2 now includes 1,130 stretch lemmas across units 60–65 and 8 passages on top of the 400-lemma extension in units 54–55, all mirrored 1:1 into Latin American Spanish. Japanese **N5, N4, N3 and N2 meet their lemma, passage and kanji scope targets**: N5 825/800 lemmas, 20/20 passages, 124 taught kanji; N4 1,970/1,600 cumulative lemmas, 25/25 passages, 320 kanji; N3 3,198/3,198 cumulative lemmas, 16/16 passages, 935 kanji; N2 3,298/3,298 cumulative lemmas, 2/2 passages, 136 kanji; 0 out-of-scope kanji at every level. `tools/curriculum/check_japanese_content.py` validates N5/N4/N3/N2 scope, readings, kanji, example sentences and passages (and runs in CI). Spanish example sentences cover all 4,483 taught lemmas (4,475 Tatoeba + 8 original); Japanese example sentences cover all 3,298 words (3,213 Tatoeba + 85 original) with bundled audio on 2,607 shared clips. See `docs/fluency-roadmap.md` for the gap analysis and `docs/language-quality-plan.md` for release status.

Every lesson mixes exercise types: multiple choice, verb conjugation, word bank assembly, typed fill-in-the-blank, match pairs, listening, and dialogue comprehension. Four `ASSIST` cloze challenges exist in the corpus and each carries the `___` blank their renderer looks for.

## Tech stack

- Kotlin + Jetpack Compose (Material 3)
- Room (v19, with data-preserving migrations MIGRATION_4_5 through MIGRATION_18_19)
- Media3 ExoPlayer for audio playback
- KotlinX Serialization for progress backups
- AlarmManager for the midnight reset and 7 PM reminder
- Pure-JVM test suite (Robolectric, in-memory Room, plus real on-disk migration upgrades: 12 → 19 through the whole chain, 14 → 19, 17 → 18 alone, 16 → 17 alone, 15 → 16 alone, and 12 → 13 alone)

There is no network stack at all — the app does not request the `INTERNET` permission.

## Repository layout

| Path | What it is |
|------|------------|
| `HANDOFF.md` | Single zero-context handoff guide for resuming work on the repo |
| `duo-android/` | The Android app (Gradle project `:app`) |
| `duo-android/tools/` | Audio generation, Japanese/Spanish content QA scripts, and pronunciation review UI |
| `docs/` | Architecture, curriculum scope contract, audit logs, roadmaps, and GitHub Pages site |
| `docs/curriculum-scope/` | Level targets (`targets.tsv`), baseline ratchet, kanji/word scope lists, and example TSVs |
| `licenses/` | Third-party licences (KanjiVG `CC-BY-SA-3.0.txt`) |
| `duo-android/docs/CURRICULUM_B1_N4_ROADMAP.md` | Roadmap toward full CEFR B1 / JLPT N4 coverage |
| `duo-android/docs/GRAMMAR_TEACHING_SPEC.md` | Spec for the grammar-teaching workstream: rule cards, `CONJUGATE`/`FILL_BLANK`, the held-out checkpoint pool, and per-item status |
| `duo-android/docs/AUDIT_grammar_gap.md` | Audit of what the app never taught grammatically, and what the spec grew out of |
| `duo-android/docs/AUDIT_pronunciation.md` | Audit of the Japanese kana/romaji and TTS pronunciation surface |
| `duo-android/docs/AUDIT_feature_comparison.md` | Feature-by-feature comparison against Duolingo, marking what is matched, exceeded, or absent |
| `NOTICE` | Origin and attribution — the project this repository grew out of |
| `duo-android/fastlane/` | Google Play store metadata |
| `duo-android/dist/fdroid/` | F-Droid build recipe — copied into a fork of fdroiddata and merged, not read by Gradle |

## Getting started

Prerequisites: **JDK 17** and **Android SDK 36**. Nothing else — the Gradle wrapper is committed and pinned to **Gradle 9.6.0**, so the build no longer depends on whatever Gradle happens to be ambient on the machine (previously it tracked whatever `ubuntu-latest` shipped, underneath AGP 9.4.0).

1. Open `duo-android/` in Android Studio, or use the committed wrapper from `duo-android/`:
2. Build: `./gradlew :app:assembleDebug`
3. Run the tests: `./gradlew :app:test --rerun-tasks`
4. Install `duo-android/app/build/outputs/apk/debug/app-debug.apk` on a device or emulator.

`--rerun-tasks` matters: with a warm build cache Gradle reports the test task `UP-TO-DATE`, executes **zero** tests and still prints `BUILD SUCCESSFUL`, so an incremental run reads as a green run that tested nothing. For real totals, read the JUnit XML in `app/build/test-results/testDebugUnitTest/`, never the console summary. One caveat: that directory keeps a result file for every test class that existed at the last run, so a class deleted or merged since then lingers in it — cross-check the class count against `app/src/test/` rather than trusting the number of XML files.
On first launch the APK seeds the full curriculum locally — there is nothing to download.

## Building a release APK

```bash
cd duo-android
./gradlew :app:assembleRelease
```

Release signing reads `duo-android/keystore.properties`, which is gitignored and must **never** be committed. It holds `storeFile`, `storePassword`, `keyAlias`, and `keyPassword`; see [CONTRIBUTING.md](CONTRIBUTING.md#creating-a-release-keystore-local-only) for the `keytool` command and the exact file contents.

If that file is missing or incomplete, the build **fails loudly** instead of producing an artifact. This is deliberate: a debug-signed release keeps the same filename (`app-release.apk`) and the same output path as a real one, so a green build would hide a wrong signature until somebody tried to install it.

For a throwaway local build only, ask for the debug signature explicitly:

```bash
./gradlew :app:assembleRelease -PallowDebugSigning
```

That prints a loud warning, and the APK is signed with your machine's local debug key. It cannot be uploaded to Google Play and must not be shared or installed by anyone else — debug keys are per-machine, so updates over it will fail. `:app:assembleDebug` and `:app:test` need no keystore at all and are unaffected.

The signed release APK lands in `duo-android/app/build/outputs/apk/release/`.

## F-Droid packaging

`duo-android/dist/fdroid/com.openlingo.app.yml` is the build recipe F-Droid builds this app from. Nothing in the Gradle build reads it: it is a standalone file you copy into a fork of [fdroiddata](https://gitlab.com/fdroid/fdroiddata) (the recipes repository, formerly `fdroid/recipes`) and open a merge request against. The file is named after the application ID because fdroiddata requires `metadata/<applicationId>.yml`.

Store metadata — name, summary, description, icon, feature graphic, screenshots, privacy policy and the per-version changelog — is deliberately **not** duplicated in the recipe. Its canonical copy is `duo-android/fastlane/metadata/android/en-US/`; a repository-root `fastlane` symlink exposes the same files at the path F-Droid's metadata importer scans. This lets F-Droid copy upstream descriptions and images without a second copy drifting out of sync.

To submit:

```bash
git clone https://gitlab.com/<your-handle>/fdroiddata.git
cd fdroiddata
git checkout -b com.openlingo.app
mkdir -p metadata
cp /path/to/OpenLingo/duo-android/dist/fdroid/com.openlingo.app.yml metadata/com.openlingo.app.yml
fdroid readmeta                          # fails loudly on any syntax error
fdroid rewritemeta com.openlingo.app           # normalise the file
fdroid lint com.openlingo.app                  # must come back clean
git add metadata/com.openlingo.app.yml
git commit -m "New app: OpenLingo"
git push origin com.openlingo.app
```

`fdroid readmeta` and friends come from fdroidserver (`pip install git+https://gitlab.com/fdroid/fdroidserver.git`). Then open a merge request at <https://gitlab.com/fdroid/fdroiddata/-/merge_requests/new>, titled `New app: OpenLingo`, and fill in the "App inclusion" checklist. Its CI pipeline builds the APK the way the real buildserver does, so a green run is the closest thing to a rehearsal of the submission.

The recipe uses F-Droid's standard Gradle build method (`gradle: yes`) and passes `allowDebugSigning` via `gradleprops`. F-Droid's source scan removes project `gradlew` scripts; its buildserver provides `gradlew-fdroid`, which verifies and selects the Gradle 9.6.0 required by AGP 9.4.0. Do not call `./gradlew` from a custom `build` command. The throwaway debug signature is re-signed by F-Droid before publication; no signing secret is needed. The recipe omits `AuthorEmail` (optional); `IssueTracker` points to public GitHub issues.

The recipe passed `fdroid readmeta`, `fdroid rewritemeta` and `fdroid lint` in a current fdroiddata checkout, and every changelog stays under F-Droid's 500-character limit. Merge request [!62695](https://gitlab.com/fdroid/fdroiddata/-/merge_requests/62695) was submitted on 2026-12-17 and closed the same day by a maintainer because the app has not yet been maintained in public for six months (policy requirement; source first appeared publicly on 2026-09-15). The policy still lists exceptions — proven to have some users, the author maintains other F-Droid apps, or an event app — and offers an appeal to `team@f-droid.org`. Otherwise resubmit after **2027-03-15** by reopening the MR or pushing the same `com.openlingo.app` branch from the fork; keep the fork and branch.

For each new release: tag it, add a `Builds` entry with the full 40-character source commit hash, update `CurrentVersion` / `CurrentVersionCode`, and add `duo-android/fastlane/metadata/android/en-US/changelogs/<versionCode>.txt` (`fdroid checkupdates` reads the tags).

## Progress backup & restore

There is no cloud account and no device sync service. Instead, Settings offers:

- **Export** — shares a pretty-printed JSON document of your full progress (as text through Android's share sheet): points, streak, preferences, your daily goal, completed challenges, kana mastery, mistakes, daily activity, checkpoint scores, and the whole FSRS review schedule
- **Import** — choose the saved JSON file or paste its contents to restore your progress. Restoring replaces the progress on the current device.

This is the portability mechanism that replaces any server-side sync.

## Documentation map (for handoff)

| Document | Role | Status |
|---|---|---|
| `HANDOFF.md` | Zero-context handoff guide (architecture, commands, invariants, open work) | **Current** (start here) |
| `README.md` | Product facts, build/release commands, current corpus census | **Current** |
| `CONTRIBUTING.md` | Build, test, curriculum-authoring, and keystore guide | **Current** |
| `docs/android-architecture.md` | Tables, state flow, seeding, audio, tests, build and signing | **Current** |
| `PRIVACY.md` | Permissions, local storage, system-backup disclosure | **Current** |
| `../ROADMAP.md` (workspace root) | Earlier overhaul and audit ledger (last updated 2026-12-11) | **Historical** — superseded by `HANDOFF.md` and `docs/audit-*.md` |
| `../AUDIT_FOLLOWUP_PLAN.md` (workspace root) | Earlier 12-finding audit plan (last updated 2026-12-11) | **Historical** — superseded by `HANDOFF.md` and `docs/audit-*.md` |
| `duo-android/fastlane/metadata/android/en-US/` | Store copy, screenshots and changelogs (versionCodes 1, 2, 6–41) | **Current** at v1.16.0 |
| `duo-android/dist/fdroid/com.openlingo.app.yml` | F-Droid build recipe | **Current** at 1.16.0 / code 41; `fdroid lint` clean; MR !62695 closed on the six-month policy, resubmit after 2027-03-15 (not resubmitted in Phase 5) |
| `duo-android/docs/GRAMMAR_TEACHING_SPEC.md`, `duo-android/docs/AUDIT_*.md`, `duo-android/docs/CURRICULUM_B1_N4_ROADMAP.md` | Historical workstream and audit snapshots | **Historical** — numbers frozen at their dates |
| `../OverHaul.md`, `../.scratch/audit_*.md` | Pre-overhaul source audits | **Historical** |
| `docs/content-sourcing.md`, `docs/kokoro-tts.md` | Attribution record and TTS evaluation | **Historical by design** |
| `docs/curriculum-scope/` | Level targets (lemmas, kanji, passages), kanji scope lists and the census baseline contract | **Active build contract** (Phase 3 complete) |
| `docs/audit-final-2026-12-18.md` | Final whole-repo audit and hardening review report | **Current** (Phase 5) |
| `docs/remediation-2026-12-18.md` | Follow-up 9-finding audit remediation ledger | **Current** (v1.15.2) |
| `docs/ux-remediation-2026-12-18.md` | User-experience audit (7 findings) remediation ledger | **Current** (v1.15.3) |
| `licenses/CC-BY-SA-3.0.txt` | Licence for KanjiVG-derived kana stroke geometry | **Current** (v1.15.4) |
| `docs/audit-followup-2026-12-19.md` | Follow-up 8-phase audit remediation ledger | **Current** (v1.15.5) |
| `docs/fluency-roadmap.md` | Gap analysis toward fluency, words/audio plan, tickets and release gates | **Active roadmap** |
| `docs/three-month-plan.md` | Dec 2026 – Mar 2027 multiphase plan with code-review and audit checkpoints | **Phases 1–5 done** (F-Droid resubmission deferred by date/request) |
| `docs/audit-2026-12-17.md` | Baseline whole-repo audit, findings `F1`–`F16` and ticket map | **Baseline audit** |

### Handoff checklist

Start with [HANDOFF.md](HANDOFF.md) for the full zero-context summary. Key facts:

- Release tag `v1.16.0`, versionCode 41; signed APK asset `OpenLingo-1.16.0.apk` (145,354,683 bytes, SHA-256 `daa96f77067536d08018892b80b9fa09399f26449d51ea31ee9c65d42a1de5bc`), cert `CN=OpenLingo, O=OpenLingo FOSS`. Documentation may have later doc-only commits.
- From `duo-android/`, run `cmd.exe /c gradlew.bat :app:testDebugUnitTest --rerun-tasks`; expect 395 tests, 53 XML suites (52 source test files), 0 failures/errors/skipped. Read totals from `app/build/test-results/testDebugUnitTest/`, not the console. CI runs `:app:lintDebug` (0 errors), Japanese content QA and Spanish content QA; the Kokoro G2P test stays a local check.
- From `duo-android/`, `cmd.exe /c gradlew.bat :app:assembleRelease` requires the gitignored `keystore.properties`; a debug-signed release is only possible with explicit `-PallowDebugSigning`.
- Corpus contract: 81 units / 1,844 lessons / 26,890 challenges / 267 passages; Spanish A1–B2 through 4,503 taught lemmas / 18 B2 passages, and Japanese N5–N2 through 3,298 cumulative lemmas / 2 N2 passages (N3 16 passages; N2 2 passages), with 395 tests / 53 XML suites.
- Still open / deferred: F-Droid resubmission after 2027-03-15 (not sent in this pass), physical-device smoke and spoken TalkBack walkthrough, Kokoro G2P in CI, and larger Batch 3 curriculum expansion (B2/N3/N2 `heldOut` pools, thematic/grammar rework of alphabetical vocab dumps, 77 identical-cognate B2 prompts, Mexican-specific `DialogueCatalog` / full `es_mx` clip coverage). All 29 B1/B2 embedding-flag questions were manually triaged as passage-supported with no answer-key changes; the heuristic remains non-gating. See `docs/audit-final-2026-12-18.md`, `docs/remediation-2026-12-18.md`, `docs/ux-remediation-2026-12-18.md` and `docs/fluency-roadmap.md`.

## Privacy

There is no account, no analytics, and no tracking of any kind. The app requests no `INTERNET` permission and makes no in-app network requests. If you tap a content-report link or Check for updates on GitHub, your browser loads the GitHub URL; you choose whether to submit anything. Progress leaves through an export only if you share it. Android's own system backup may include the app database and preferences — see [PRIVACY.md](PRIVACY.md#5-your-backups-are-yours).

The full policy, including exactly which permissions are declared and why, what is stored on your device, and how to delete it, is in [PRIVACY.md](PRIVACY.md).

## License

MIT — see [LICENSE](LICENSE).

This repository descends from an earlier MIT-licensed project by Sanidhya Kumar Verma; [NOTICE](NOTICE) records what was inherited and what is new.
