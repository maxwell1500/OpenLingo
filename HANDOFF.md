# OpenLingo — Zero-Context Handoff

> **Start here.** This document gives a fresh agent or contributor everything needed to resume work on OpenLingo with no prior conversation context.
> Verified at release **`v1.20.0`** (`versionCode 45`, branch `main`) on **2026-12-26**.

## 1. Project snapshot

- **What it is:** 100% free, offline-first, open-source (MIT) native Android app (Kotlin + Jetpack Compose + Material 3) for learning:
  1. **Castilian Spanish (Spain)** — `courseId = 1`, CEFR A1–B2 foundation (28 units, 102 graded passages)
  2. **Japanese (standard Tokyo)** — `courseId = 2`, JLPT N5–N2 foundation (25 units, 63 graded passages)
  3. **Latin American Spanish (Mexico)** — `courseId = 3`, 1:1 mirror of Castilian with regional tweaks & `es_mx` audio (28 units, 102 graded passages)
- **Privacy / offline contract:** No account, no backend, no analytics, no `INTERNET` permission, no `WAKE_LOCK`, no `ACCESS_NETWORK_STATE`. Explicit browser hand-offs only (content-issue report & GitHub releases link). See [PRIVACY.md](PRIVACY.md).
- **Repository:** `https://github.com/maxwell1500/OpenLingo.git` (local path `H:\Projects\DuoLingo\duolingo-clone`, branch `main`).
- **Website (GitHub Pages from `/docs`):** `https://maxwell1500.github.io/OpenLingo/`
- **Latest release:** `v1.20.0` (`versionName = "1.20.0"`, `versionCode = 45`).
  - Signed APK (local build output, gitignored): `duo-android/build/OpenLingo-1.20.0.apk`
  - Size: `189,214,257` bytes (~180.4 MiB)
  - SHA-256: `83bad1e79122dc28421a38fe0186c572648b47e0459fe89f9878226d0e392690`
  - F-Droid recipe: `duo-android/dist/fdroid/com.openlingo.app.yml` (still at `1.19.0` / `44` until `v1.20.0` is committed and tagged).

## 2. Corpus & test totals (at `v1.20.0`)

| Metric | Value |
|---|---|
| Units | **81** (28 Castilian + 28 Latin American mirror + 25 Japanese) |
| Lessons | **1,843** |
| Seeded challenges | **27,018** (26,826 on lesson paths + 192 held-out checkpoint items) |
| Graded reading passages | **267** (`reading_passages` table) |
| Bundled audio clips | **24,916** (`9,450` `es`, `9,225` `es_mx`, `6,241` `ja`; `182,072,667` bytes / `173.64 MiB`) |
| Audio manifest rows | **24,524** (`duo-android/tools/audio/audio_manifest.tsv`) |
| Room DB version | **v20** (`openlingo_local.db`, 14 tables, secondary indices on 7 tables, `exportSchema = true`, migrations `4→5` through `19→20`) |
| Pure-JVM test suite | **414 tests / 54 XML suites (54 source files) / 0 failures** (`testDebugUnitTest --rerun-tasks`, XML verified) |
| Android Lint | `:app:lintDebug` **0 errors** (41 advisory warnings) |

## 3. Repository layout

```text
duolingo-clone/
├── HANDOFF.md                          ← You are here
├── README.md                           ← Product overview, release & F-Droid guide
├── CONTRIBUTING.md                     ← Build, keystore, PR conventions
├── PRIVACY.md                          ← Permissions & local-storage policy
├── NOTICE                              ← Origin & third-party attributions (Tatoeba, KanjiVG, Kokoro)
├── licenses/CC-BY-SA-3.0.txt           ← KanjiVG kana stroke licence
├── .github/workflows/android.yml       ← CI: build/test/lint + content-qa (ja) + spanish-qa (es)
├── docs/
│   ├── android-architecture.md         ← Tables, seeding, migrations, audio, alarms, tests
│   ├── curriculum-scope/               ← Active contract: targets.tsv, baseline.tsv, scope lists
│   ├── audit-final-2026-12-18.md       ← Final v1.15.1 audit & review
│   ├── remediation-2026-12-18.md       ← 9 audit fixes (v1.15.2) + MainViewModel split
│   ├── ux-remediation-2026-12-18.md    ← 7 UX audit fixes (v1.15.3)
│   ├── audit-followup-2026-12-19.md    ← 8-phase follow-up fixes (v1.15.5)
│   ├── fluency-roadmap.md              ← Active backlog & gap analysis
│   ├── language-quality-plan.md        ← Release gates & QA policy (no native-speaker audit)
│   ├── three-month-plan.md             ← Phases 1–5 plan (done; F-Droid deferred by date)
│   ├── audio-budget.md                 ← APK size / offline audio budget
│   └── index.html / sitemap.xml / robots.txt ← GitHub Pages site
└── duo-android/
    ├── app/src/main/java/com/openlingo/app/
    │   ├── alarm/                      ← DailyResetReceiver, StreakReminderReceiver, BootRescheduleReceiver
    │   ├── audio/                      ← AudioPlayer (Media3 ExoPlayer + offline TTS fallback)
    │   ├── data/local/                 ← OpenLingoDatabase (v19), DAOs, entities, migrations
    │   │   └── curriculum/             ← 35 compiled Kotlin curriculum/audio/example payload files
    │   ├── data/repository/            ← LocalProgressRepository.kt (seeding, streaks, backups, FSRS)
    │   ├── ui/                         ← MainViewModel (1,049 lines) + split helpers: MainUiModels,
    │   │                                  LearnerContentState, ExerciseSession, ExerciseGrader
    │   └── widget/                     ← OpenLingoWidgetProvider
    ├── app/src/main/assets/audio/      ← es/, es_mx/, ja/ (24 kbps mono Opus)
    ├── app/src/test/                   ← 54 pure-JVM Robolectric test classes
    ├── dist/fdroid/com.openlingo.app.yml ← F-Droid recipe (copied into fdroiddata)
    ├── fastlane/metadata/android/en-US/  ← Play/F-Droid copy, screenshots, changelogs/
    └── tools/                          ← Audio gen, Japanese/Spanish QA scripts, review UI
```

Outside git in the parent workspace (`H:\Projects\DuoLingo\`): `ROADMAP.md`, `AUDIT_FOLLOWUP_PLAN.md`, and `OverHaul.md` are **historical** snapshots from 2026-12-11 (pre-`v1.15.x`). Do not treat them as current state.

## 4. Architecture highlights

- **Single-Activity Jetpack Compose app** (`MainActivity`), `minSdk 26`, `compileSdk 36`, `targetSdk 36`, Gradle **9.6.0**, JDK **17**.
- **State flow:** Compose UI collects `StateFlow` from `MainViewModel` (delegates to `MainUiModels`, `LearnerContentState`, `ExerciseSession`, `ExerciseGrader`), backed by `LocalProgressRepository` and Room v19.
- **No hearts:** Removed in `MIGRATION_16_17`. Wrong answers queue in `mistakes`.
- **Streaks (`v1.15.3`):** Fresh/reset profiles start at `streak = 0`. First correct lesson answer earns day 1; a missed full day stashes `brokenStreak` and resets active `streak` to 0.
- **Seeding:** `LocalProgressRepository.initializeIfNeeded()` runs `seedAllCurricula()` and `seedInitialVocabSchedule()` on fresh install **or whenever `BuildConfig.VERSION_CODE` changes** (`KEY_SEED_VERSION` in SharedPreferences). Inserts use REPLACE-on-conflict — content updates do not need a DB migration, **just a `versionCode` bump**.
- **Audio:** `AudioPlayer` plays `asset:///audio/{es,es_mx,ja}/...` via Media3 ExoPlayer (0.5x / 0.75x / 1.0x speed selector) with platform `TextToSpeech` fallback (including `es-MX`). `ExerciseScreen` provides "Can't listen right now? Skip" for `LISTEN` and suppresses romaji hints when appropriate (`shouldSuppressOptionRomaji`).
- **Backups:** JSON export/import v2 (`OpenLingoBackup`) with transactional restore and range validation. No cloud sync.
- **Alarms:** `DailyResetReceiver` (midnight), `StreakReminderReceiver` (7 PM optional), `BootRescheduleReceiver` (`BOOT_COMPLETED`, `MY_PACKAGE_REPLACED`, `TIMEZONE_CHANGED`, `TIME_SET`).

## 5. Essential commands

Run Gradle commands from `duo-android/`.

**Windows PowerShell 5.1** (note: no `&&`/`||`, no POSIX `head`/`tail`/`grep`):

```powershell
# Unit tests (ALWAYS use --rerun-tasks; see gotchas below)
cmd.exe /c "gradlew.bat :app:testDebugUnitTest --rerun-tasks"

# Android Lint
cmd.exe /c "gradlew.bat :app:lintDebug"

# Signed release APK (requires gitignored duo-android/keystore.properties)
cmd.exe /c "gradlew.bat :app:assembleRelease"

# Throwaway local debug-signed release (NEVER distribute)
cmd.exe /c "gradlew.bat :app:assembleRelease -PallowDebugSigning"

# Single test class (example: curriculum census)
cmd.exe /c "gradlew.bat :app:testDebugUnitTest --tests com.openlingo.app.CurriculumCensusTest --rerun-tasks"
```

**Content QA (also runs in GitHub Actions):**

```powershell
# Japanese QA (requires: fugashi, unidic-lite)
python tools/curriculum/check_japanese_content.py

# Spanish QA (requires: JDK 17, language-tool-python, spacy, es_core_news_md, sentence-transformers)
python tools/curriculum/check_spanish_content.py
```

## 6. Critical invariants & gotchas

1. **Always pass `--rerun-tasks` to Gradle tests.** A warm build cache makes Gradle report `UP-TO-DATE`, run **zero** tests, and print `BUILD SUCCESSFUL`. Always verify real totals from `duo-android/app/build/test-results/testDebugUnitTest/` (cross-checking the class count against `duo-android/app/src/test/` because stale XML files linger).
2. **Never commit secrets or local build outputs.** Keep `duo-android/keystore.properties`, `duo-android/keystore/*.jks`, `duo-android/*.log`, and built APKs out of git.
3. **Bump `versionCode` for any curriculum change.** `LocalProgressRepository` skips `seedAllCurricula()` unless `BuildConfig.VERSION_CODE` changed.
4. **JVM 64 KB `<clinit>` limit.** Large curriculum objects must be split into separate Kotlin files (e.g., `SpanishVocabularyCurriculumData.kt` was split out of `B1CurriculumData.kt` for this reason).
5. **1:1 mirror contract.** `LatinAmericanSpanishMirrorTest` enforces exact parity between Castilian Spanish (`courseId = 1`) and Latin American Spanish (`courseId = 3`), offset IDs, no surviving Castilian-only markers, and unique options.
6. **F-Droid build contract.** `duo-android/dist/fdroid/com.openlingo.app.yml` uses `gradle: yes` and `gradleprops: [allowDebugSigning]` — do not call `./gradlew` in a custom `build:` block. Every release needs a `changelogs/<versionCode>.txt` (< 500 chars), updated `CurrentVersion`/`CurrentVersionCode`, and the full 40-char commit SHA.
7. **Keep the app 100% offline.** Do not add `INTERNET`, `ACCESS_NETWORK_STATE`, `WAKE_LOCK`, analytics, or crash SDKs. Update `PRIVACY.md` if manifest permissions ever change.
8. **CI parity.** `.github/workflows/android.yml` runs three jobs: `build` (`:app:test`, `:app:lintDebug`, `:app:assembleRelease -PallowDebugSigning`, `:app:assembleDebug`), `content-qa` (Japanese), and `spanish-qa` (Spanish). Kokoro G2P tests (`duo-android/tools/test_g2p_fixes.py`) stay local-only because they need the heavy TTS/ML stack.

## 7. Open / deferred work (pick up here)

From [docs/audit-final-2026-12-18.md](docs/audit-final-2026-12-18.md), [docs/remediation-2026-12-18.md](docs/remediation-2026-12-18.md), [docs/ux-remediation-2026-12-18.md](docs/ux-remediation-2026-12-18.md), and [docs/audit-followup-2026-12-19.md](docs/audit-followup-2026-12-19.md):

1. **F-Droid MR !62695 resubmission (after 2027-03-15).** Closed on 2026-12-17 under the 6-month public-maintenance rule (first public commit 2026-09-15). Keep the fork/branch and resubmit on or after 2027-03-15 at the latest release tag.
2. **Physical-device smoke & full spoken TalkBack walkthrough.** Most recent verification used `emulator-5556`; hardware audio output and spoken TalkBack UX remain unverified.
3. **Kokoro G2P test in CI (optional).** Currently a local pre-release check due to heavy TTS/ML dependencies.
4. **Future UX/curriculum growth.** See [docs/fluency-roadmap.md](docs/fluency-roadmap.md) and [docs/curriculum-scope/README.md](docs/curriculum-scope/README.md).
5. **Emulator/UI test gap noted in `v1.15.3`.** The timed mock/exam exit-confirmation dialog ("End test?") and cold-start lesson-map scroll with saved progress have unit tests but no Compose UI test (project has no UI-test dependency).

The 29 B1/B2 embedding flags from `check_spanish_content.py` were manually triaged on 2026-12-23: every correct answer is supported by its passage, no answer-key changes are needed, and the heuristic remains a non-gating triage signal.

## 8. Recent release history (`v1.15.1` → `v1.20.0`)

- **`v1.20.0` (`versionCode 45`)** — Full post-`v1.19.0` audit remediation (Waves A, B & C): Room **v19→v20** secondary indices on 7 tables + isolated Course 3 `vocab_schedule` (`language = "es_mx"`, 20 starter cards) + keyset-paged dictionary loading, `FsrsScheduler.MAX_INTERVAL_DAYS = 36_500.0` overflow cap, westbound clock/timezone streak preservation, hardened `BackupManager` validation (`streak = 0` default, `"es_mx"`, bounds/allowlists) + `OpenDocument` file-picker import + async export, `AudioPlayer` AudioFocus/`ACTION_AUDIO_BECOMING_NOISY`/TTS retry/no-wrong-lang/`AudioTrack` single-release/lazy `ExoPlayer`, `StreakReminderReceiver` & `OpenLingoWidgetProvider` `refreshDailyState()` + `ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED`, dark-mode splash + contrast fixes across 6+ screens (incl. `KanaBlitzDialog`), TalkBack `contentDescription`s & 48dp targets across `ui/`, back-exit confirmation dialog, `VocabFlashcardsDialog` stale re-queue & IME/scroll fix, wrong-gender Spanish article rejection (`WritingPractice`/`SkillCheck`/`LevelSkillCheck`), `StructureDrill` diacritic preservation, `Listening`/`Speaking` sentence TTS fallback, `UnitVocabularyScreen` `LazyColumn`, `SpeakingPracticeScreen` `ON_STOP` lifecycle, test DB isolation (eliminating `SQLiteConnection` races), Japanese days-of-week/birthday dakuten + kanji readings + 77 N5 romaji leaks + `64003` + 23 replaced homophone/typo examples, Spanish/`es_mx` `91400`/`94400`/`80042`/`vosotros`/`os`/`coger`/`microonda` + 241 `es_mx/manual_vocab_*` clips (321 clips regenerated; `vocab_deberes`/`vocab_piscina` pruned; `24,916` clips / `24,524` manifest rows), narrowed `proguard-rules.pro`, hardened QA scripts + CI failure artifact upload (`414` tests / `54` source files, `:app:lintDebug` `0` errors / `41` warnings).
- **`v1.19.0` (`versionCode 44`)** — Bundled dedicated Mexican Spanish (`es_mx`, Kokoro `em_alex`, 24 kbps Opus) clips for all **4,341** distinct Spanish example sentences (`4,483` Course 3 example attachments; `24,663` total clips / `181,134,259` bytes / `24,271` manifest rows), fixed `es_mx` gender/agreement defects in passages and examples (`la computadora` / `la suya` / `Ella la abrió`, `la pluma`, `el pan tostado`, `lentes rojos`, `esos departamentos`, `segundo piso`, `escupir al piso`, `Contesten cuando se les llame`) and regenerated the 3 affected passage clips, synced `spanish_mx_changed.tsv` (including `passage_20920025.ogg`), added `--encode-workers` and `--checkpoint-every` to `generate_audio.py`, and updated `CurriculumAudioTest` + `LatinAmericanSpanishMirrorTest` (`403` tests / `53` XML suites).
- **`v1.18.0` (`versionCode 43`)** — Deep user-story & correctness remediation (Wave 1 + Wave 2): fixed Japanese punctuation (`。`/`、`/`？`/`！`/`「」`) and NFKC/full-width normalization in `WritingPractice` and `AnswerGrader` (preserving katakana `ー`), enforced `allowArticleStrip = false` on Listening dictation in `LevelSkillCheckScreen`, filtered `ChallengeType.INTRO` out of `startCheckpoint()` and `samplePlacementChallenges()`, fixed placement mistake/stats leakage + `applyPlacementScore` race + `mid-N5` kana mastery, single-tap `INTRO` `"CONTINUE"`, hid top/bottom chrome during `OnboardingPager`, fixed `MATCH_PAIRS` XP/combo/streak-repair/completion sync, course-switch `LessonMapScreen` auto-scroll race, re-queued `"Again"` flashcard lock + Course 3/1 audio preference, Writing/Listening completion state, edge-to-edge/IME/scroll insets on 5 Practice screens, Speaking audio overlap, `AudioPlayer` lifecycle/`stopVoice`/`@Volatile pendingSpeech`/locale fallback/ExoPlayer error fallback, `resetAllProgress()` Profile refresh, backup `refreshDailyState()` + Characters tab reset, cold-start dictionary wait, transactional stale-row cleanup in `seedAllCurricula()`, `StreakReminderReceiver` early-fire guard, `DailyResetReceiver` await widget refresh, `SettingsScreen` `ON_RESUME` permission refresh, beginner `INTRO` cards in Spanish Unit 3 & Japanese Units 2–4, strictly sequential `Lesson 1..49` numbering across both Spanish and Japanese, and 25+ curriculum/grammar/WORD_BANK/held-out fixes (`27,018` challenges, `401` tests / `53` XML suites).
- **`v1.17.0` (`versionCode 42`)** — Batch 3 curriculum expansion & polish: added 60 new `heldOut = true` checkpoint items across B1 (32–37), B2 (50–51, 54–55, 60–65), N4 (42–47), N3 (48–49, 52–53, 56–57), and N2 (58) (`+92` mirrored rows, `CurriculumHeldOutTest` updated), rewrote 97 Spanish B2 cognate `SELECT` prompts to meaning clues, added 12 Mexican Spanish dialogues (`id = 101..112`, `lang = "es_mx"`) with 64 Kokoro `em_alex` clips + regional LatAm word/audio fixes (74 clips generated, 11 superseded `es_mx` clips pruned; `20,322` clips / `19,930` manifest rows), fixed `frigorífico`/`boli` content bugs, rebalanced all 5 non-DSL reading files to `33.3–35.7%` strictly-longest, added study-ahead flashcards, article-stripping symmetry in `SkillCheck`/`LevelSkillCheck`, accurate `brokenStreak` copy, and working trophy spring animations.
- **`v1.16.0` (`versionCode 41`)** — Full deep-audit remediation across quiz fairness, flow, content, audio, FSRS, upgrade safety, and dark mode: runtime option & `WORD_BANK` shuffling (`ExerciseQuizRules`), hide pre-check audio/rule/dictionary/IPA quiz leaks, restore `RomajiToggle` UTF-8 `"あ/a"`, add `N2` checkpoint and vertical checkpoint layout on `LessonMapScreen`, attach dialogues & hide `WRITING` audio in `LevelSkillCheckScreen`, fix Japanese readings/yotsugana/family terms/3 audited keigo+currency clips (7 Kokoro clips regenerated; `19,868` manifest rows), rebalance `STORY` distractors to 33.3% strictly-longest across all 7 vocab files, filter same-gloss distractors, fix Japanese unit numbering and Unit 15 title, add FSRS 10-min `Again` step + flashcard re-queue, unify & reconcile `vocab_schedule` IDs/audio on upgrade and empty-vocab backup import, add onboarding course picker, fix placement checkpoint/kana mastery, switch backup export to `FileProvider`, fix dark-mode contrast in `IntroChallengeCard`/`WordTileChip`/`StructureDrillScreen`, add `BackHandler` on sub-screens, hide `WritingPractice` pre-check audio, gate `courseComplete` on core lessons, display `EXAM_*` scores, fix `KanaBlitzDialog` keys and `resumePendingSession` race, and bump `setup-java@v5`.
- **`v1.15.10` (`versionCode 40`)** — Dedupe 158 redundant Spanish example audio clips (155 exact text/voice groups, saving ~1.43 MiB in the signed APK), add `shouldColdStartScroll` guard + tests in `LessonMapScrollTest` while keeping `nextIncompleteLessonId` covered, remove unnecessary `!!` warning in `ListeningPractice.kt`, and add a single CI retry for transient unit-test failures.
- **`v1.15.9` (`versionCode 39`)** — `RomajiToggle` Material 3 dark-mode contrast + header/dialog spacing fix (dropped redundant `Spacer(weight(1f))`), orphan cleanup for removed challenge IDs on reseed and backup import (+2 tests), `check_japanese_content.py` pure-kana direct check, and CI `unidic-lite==1.0.8` pin.
- **`v1.15.8` (`versionCode 38`)** — Fix systemic Japanese N5/N4 hiragana chōonpu orthography (540 Kotlin rows converted via UniDic `feature.kana`, 59 loanwords + 2 colloquial sentences preserved), dedupe `ほしー`/`よーするに` and retire their 2 OGG clips, update scope counts (N5 825 / N4 1,970 / N3 3,198 / N2 3,298), polish 2 Spanish comprehension answers, document all 29 Spanish embedding flags as manually triaged, and add QA regression guard in `check_japanese_content.py`.
- **`v1.15.7` (`versionCode 37`)** — Reusable button-based `RomajiToggle` (`あ/a`) across Japanese exercise, unit vocabulary, unlocked words, and flashcard screens; intro cards and vocabulary readings follow `showRomaji`; added `RomajiVisibilityTest`.
- **`v1.15.6` (`versionCode 36`)** — Fix comma in Spanish A2 passage 910049 and refresh clips; update F-Droid recipe (`c28d80a8d`).
- **`v1.15.5` (`versionCode 35`)** — 8-phase audit follow-up: kana XP copy, typed check feedback, shared `Countdown.kt` pause/resume, KanjiVG corridor tracing validation, doc sync, `TestSessionLogicTest`/`StrokeValidationTest`, honest "—" accuracy, "All 46 Katakana" copy.
- **`v1.15.4` (`versionCode 34`)** — Replace kana stroke guides with KanjiVG-derived curved paths (CC BY-SA 3.0).
- **`v1.15.3` (`versionCode 33`)** — 7 UX audit fixes: shuffled reading options + 33 dialogue questions, mock/exam readiness gating, explicit Check/Next, fixed mock/exam sizes, `streak = 0` fresh profiles, exit-confirm dialog, reliable map auto-scroll.
- **`v1.15.2` (`versionCode 32`)** — 9 audit fixes + `MainViewModel` split (`MainUiModels`, `LearnerContentState`, `ExerciseSession`, `ExerciseGrader`).
- **`v1.15.1` (`versionCode 31`)** — Phase 5 hardening: removed `WAKE_LOCK`, fixed reset dialog copy, stop mic on prompt change, speaking rubric in level check, Spanish QA CI gate, fixed N+1 in `UnitVocabularyIndexTest`.
