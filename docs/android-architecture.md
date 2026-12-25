# OpenLingo — Android Architecture

## 1. Overview

OpenLingo is a single-Activity, Jetpack Compose Android app that runs 100% offline. It has no network stack and does not request the `INTERNET` permission: all content (curriculum, audio, icons) ships inside the APK, and every mutable state lives in a local Room database.

State flows in one direction:

```
┌─────────────────────────────────────────────────────────────┐
│  Compose UI (MainActivity + screens + components)          │
│           ▲ collect                                         │
│           │ StateFlow                                       │
│  MainViewModel ──── reads ──── LocalProgressRepository     │
│                                  │  (suspend / Flow ops)    │
│                                  ▼                          │
│                      OpenLingoDatabase (Room v19)          │
│     courses · units · lessons · challenges ·               │
│     challenge_options · reading_passages ·                 │
│     user_progress · challenge_progress ·                   │
│     character_mastery · mistakes · daily_activity ·        │
│     checkpoint_scores · vocab_schedule ·                   │
│     exercise_type_stats                                    │
└─────────────────────────────────────────────────────────────┘
```

`OpenLingoApplication.onCreate` initializes the repository (seed + day rollover), arms the `AlarmManager` midnight reset and the 7 PM reminder, and refreshes the widget on resume. `MainViewModel` (1,049 lines as of v1.15.6) delegates to split helpers in `ui/`: `MainUiModels`, `LearnerContentState`, `ExerciseSession`, and `ExerciseGrader`.

## 2. Persistence (Room v19)

`OpenLingoDatabase` (`openlingo_local.db`) exposes fourteen tables:

| Table | Entity | Purpose |
|-------|--------|---------|
| `courses` | `CourseEntity` | The three courses (id 1 = Castilian Spanish [Spain], id 2 = Japanese, id 3 = Latin American Spanish) |
| `units` | `UnitEntity` | 81 units (28 Castilian Spanish, 28 mirrored Latin American Spanish, 25 Japanese), each with a theme and `orderIndex` |
| `lessons` | `LessonEntity` | 1,844 lessons (base curriculum + vocabulary, reading and grammar expansion), ordered within a unit |
| `challenges` | `ChallengeEntity` | 26,890 seeded challenges (26,790 on lesson paths; `SELECT`, `ASSIST`, `WORD_BANK`, `LISTEN`, `MATCH_PAIRS`, `STORY`, `CONJUGATE`, `FILL_BLANK`, `INTRO`), each with an optional `audioSrc`, optional grammar columns (`grammaticalFocus`, `ruleText`, `acceptedAnswers`), a `heldOut` flag that keeps an item off the lesson path so only a checkpoint can reach it, and optional `passageId` linking a `STORY` item to a graded reading passage |
| `challenge_options` | `ChallengeOptionEntity` | Choices/word-bank fragments with `correct` flags, optional romaji and audio |
| `reading_passages` | `ReadingPassageEntity` | 267 first-class graded reading passages (`title`, `body`, optional `audioSrc`), seeded from curriculum payloads; linked from a `STORY` challenge via `challenges.passageId` |
| `user_progress` | `UserProgressEntity` | Single local guest profile (`guest_local`): points, streak, `brokenStreak`, `activeCourseId`, sound/haptics/romaji settings, `themeAccent`, `themeMode`, `dailyQuestGoal` |
| `challenge_progress` | `ChallengeProgressEntity` | Per-challenge completion for the guest user |
| `character_mastery` | `CharacterMasteryEntity` | Kana tracing progress: attempts + `masteredAt` per character and script |
| `mistakes` | `MistakeEntity` | Wrong answers awaiting review, one row per challenge |
| `daily_activity` | `DailyActivityEntity` | XP per calendar date (`yyyy-MM-dd`), backs the daily quest |
| `checkpoint_scores` | `CheckpointScoreEntity` | Per-level checkpoint and practice results (`A1`/`A2`/`B1`/`B2`/`N5`/`N4`/`N3`/`N2`, section keys such as `B1:READING`, and `SKILLS`/`MOCK`) as `correct`/`total` pairs |
| `vocab_schedule` | `VocabScheduleEntity` | FSRS state per taught form. It starts as a hand-written 14-row seed (6 `es`, 8 `ja`) and gains one card per distinct form per language when a `SELECT`/`CONJUGATE` answer is correct. Ids are `language:form`, so a word taught in two lessons has one card; due state re-checks a live clock every 30s; typed blanks create no card. Import replaces this table with the backed-up deck — see §2.1 |
| `exercise_type_stats` | `ExerciseTypeStatsEntity` | Aggregate attempts/correct per exercise type, used to prioritise weak areas |

Migrations preserve user data (all additive — `ADD COLUMN` / `CREATE TABLE IF NOT EXISTS`):

- `4 → 5` creates `character_mastery` and `mistakes`
- `5 → 6` adds `soundEnabled`, `hapticsEnabled`, `onboardingSeen` to `user_progress`
- `6 → 7` adds `brokenStreak` and creates `daily_activity`
- `7 → 8` adds `themeAccent` (default `TEAL`)
- `8 → 9` adds `themeMode` (default `SYSTEM`)
- `9 → 10` creates `checkpoint_scores`
- `10 → 11` creates `vocab_schedule`
- `11 → 12` creates `exercise_type_stats`
- `12 → 13` adds `grammaticalFocus`, `ruleText`, `acceptedAnswers` to `challenges` and `errorTag` to `challenge_options`
- `13 → 14` adds `heldOut` to `challenges` (default `0`)
- `14 → 15` adds `dailyQuestGoal` to `user_progress` (default `30`)
- `15 → 16` adds the unique `(userId, challengeId)` index on `challenge_progress`, collapsing duplicate rows first
- `16 → 17` recreates `user_progress` without the retired `hearts` column
- `17 → 18` creates `reading_passages` and adds `challenges.passageId`
- `18 → 19` adds `exampleSentence` and `exampleAudioSrc` to `challenges` — current version. Schema is exported (`exportSchema = true`, schemas under `app/schemas/`)

### 2.1 Which vocabulary count is which

The app has no single hand-written vocabulary list, so "how many words does it teach?" has three defensible answers. They are:

| Surface | What it counts | Count |
|---|---|---|
| Corpus headwords (`challenge_options` where `correct = 1`, keyed `text.trim().lowercase()`) | Every distinct target-language string at least one lesson-path challenge marks as the correct answer. This is what `DictionaryIndex.build` indexes and what `UnitVocabularyIndex.key` compares against | Counts follow the current corpus; see `README.md` and `CurriculumCensusTest` |
| Offline dictionary at runtime (`LocalProgressRepository.loadDictionary`) | Corpus headwords plus seeded `vocab_schedule` `foreign` terms that no lesson-path challenge marks correct | Counts follow the current corpus; see `CurriculumCensusTest` |
| Per-unit vocabulary list (`UnitVocabularyIndex.wordsByUnit`) | Distinct target-language strings a unit's own lesson-path correct options teach, grouped by lesson. Deliberately not gated on `vocab_schedule`, which is a review table rather than a teaching list | Counts follow the current 81 units; see `CurriculumCensusTest` |

The published figure in `README.md` is the first row. The distinction is load-bearing rather than pedantic: only a `correct` option becomes a headword, because the Spanish seed offers `gracias` as the wrong answer to "Sí por favor" and indexing every option would define, authoritatively, a word the unit is teaching the learner to reject.

## 3. Curriculum seeding

All curriculum is compiled into the app as Kotlin data — there are no bundled JSON/SQL fixtures.

- `LocalProgressRepository.initializeIfNeeded()` ensures the `guest_local` user exists and runs `seedAllCurricula()` + `seedInitialVocabSchedule()` on a fresh install or whenever `BuildConfig.VERSION_CODE` changes (tracked via `KEY_SEED_VERSION` in SharedPreferences so ordinary cold starts skip the REPLACE sweep).
- All 35 Kotlin files under `data/local/curriculum/` compile into the app. `seedAllCurricula()` inserts three courses (`Castilian Spanish (Spain)`, `Japanese`, and `LatinAmericanSpanishData.course`) from:
  - **Unit payloads:** `BaseCurriculumData`, `ExpandedCurriculumData`, `AdvancedCurriculumData`, `B1CurriculumData` (`spanishA2Units`, `spanishB1Units`, `japaneseN4Units`), `JapaneseN4CurriculumData`, `SpanishB2VocabData`, `SpanishB2ExtensionVocabData`, `SpanishB2StretchVocabData`, `LatinAmericanSpanishData` (1:1 mirror of Castilian), plus `JapaneseN3VocabData`, `JapaneseN3ExtensionVocabData`, `JapaneseN3GrowthVocabData`, and `JapaneseN2VocabData` (attached with `JapaneseExampleSentences`).
  - **Lesson/reading supplemental payloads:** `JapaneseN5VocabData`, `JapaneseN5ReadingData`, `JapaneseN4VocabData`, `JapaneseN4ReadingData`, `SpanishReadingA1A2Data`, `SpanishA1A2VocabData`, `SpanishReadingA1A2MoreData`, `SpanishA2GrammarData`, `SpanishB1VocabData`, `SpanishB1ReadingData`, and `SpanishB1GrammarData`.
  - **Support/audio helpers:** `CurriculumDsl`, `LegacyIntroAudio`, `ManualVocabularyAudio`, `ReadingAudio`, `VocabularyAudio`, `SpanishExampleSentences`, `SpanishB2ExtensionExampleSentences`, `SpanishB2StretchExampleSentences`, `SpanishVocabularyCurriculumData` (split out of `B1CurriculumData` to stay under the JVM 64 KB `<clinit>` limit), and `JapaneseExampleSentences`.
  - Audio is now present in these units (current bundle: 20,418 clips / 140,334,010 bytes, all 24 kbps mono Opus; older per-batch clip sizes below are historical). Spanish units 11–16 carry 148 Kokoro clips, units 17–18 add 18 more, and Japanese units 11–16 carry 132 with units 17–18 adding 33. The whole bundle is 20,418 — 9,608 `es`, 4,582 `es_mx` and 6,228 `ja` — every one referenced from a `*.kt` source and every reference resolving to a file on disk. A full vocabulary batch adds 2,500 Spanish word clips (32 kbps Opus, 8,539,040 bytes), all 102 Castilian graded reading passages have read-along clips (11,950,170 bytes), and the Latin American Spanish course has a separate 2,582-clip Mexican audio set (21,008,491 bytes) built with seseo + yeísmo G2P (`pieces` rewritten through `mx_g2p`, voice `em_alex`). All new clips are generated through `tools/audio/generate_audio.py` and tracked with SHA-256 in `tools/audio/audio_manifest.tsv` (20,023 rows), including 24 legacy/manual INTRO clips attached centrally via `LegacyIntroAudio.kt`, plus Japanese N5–N2 vocabulary and passage clips, 4,483 Spanish example-sentence clips and 3,298 Japanese example sentences on 2,607 shared clips (`spanish_examples.tsv`, 21,685,798 bytes, 24 kbps) shown on INTRO cards; `challenges.exampleSentence`/`exampleAudioSrc` are schema v19 (migration 18→19), plus 256 manual/legacy vocabulary clips (`spanish_manual_vocab.tsv`). Japanese N5/N4 vocabulary surfaces were converted to kana where they used out-of-scope kanji, and `tools/curriculum/check_japanese_content.py` validates N5/N4/N3/N2 scope, readings, kanji, examples and passages. Tatoeba CC BY 2.0 FR attribution is in `NOTICE`. The STORY passage card has a speaker button that plays the passage clip (or falls back to TTS on its body). A `SELECT` challenge and its correct option share a clip, and the one `FILL_BLANK` whose scaffold names the whole target sentence (60025, 車を運転することができます) carries that sentence's clip. The rules are in the two corpus files' headers. `CurriculumAudioTest` fails any item whose clip is not on disk — which is what keeps a typo'd `audioSrc` from shipping — and also checks that every `LISTEN` challenge carries an existing clip and that a challenge with multiple correct options carries no challenge-level audio.
- Each `UnitPayload` bundles a `UnitEntity` with its `lessons`, `challenges`, and `options`.
- Totals: **81 units / 1,844 lessons / 26,890 challenges** (26,790 on the lesson path; the remaining 100 are held-out checkpoint items). `INTRO` is an ungraded teaching card and is excluded from lesson-completion counting. Audio: 20,418 bundled clips, 9,608 `es`, 4,582 `es_mx` and 6,228 `ja`, every one referenced and every reference resolving to a file. The audio manifest covers all Castilian/Mexican vocabulary word clips and reading passage clips, and `AudioAssets` checks the full relative `lang/file` path (not just basename) so missing Mexican clips cannot hide behind a Castilian file with the same name; `CurriculumAudioTest` verifies manifest hashes, declared text, generated vocabulary coverage and passage coverage, and `LatinAmericanSpanishMirrorTest` verifies every mirrored vocabulary/passage points at `es_mx`. Current per-level vocabulary/passage/grammar counts and targets are printed by `CurriculumCensusTest` and specified in `docs/curriculum-scope/`.

References to `CurriculumIntegrityTest` in the file notes above are historical; that kitchen-sink class was split into the five curriculum test classes listed in §10.
- Inserts use REPLACE-on-conflict, so newly added lessons/challenges roll out to existing installs without a wipe — no migration needed for content growth.

## 4. Audio

`AudioPlayer` (`audio/AudioPlayer.kt`) plays Kokoro-82M generated Ogg files bundled in `app/src/main/assets/audio/{es,es_mx,ja}/` through Media3 ExoPlayer (`MediaItem.fromUri("asset:///…")`), with selectable playback speed: the `AudioSpeedSelector` composable offers 0.5x / 0.75x / 1.0x (`AUDIO_SPEEDS`), replacing the deleted turtle slow button. If a referenced asset is missing, it falls back to the platform `TextToSpeech` engine (including `es-MX` for `es-mx`/`es_mx`), guaranteeing 100% audio coverage offline. In `ExerciseScreen`, `LISTEN` exercises include a "Can't listen right now? Skip" option (`onSkipListening`), and romaji hints are suppressed when they would give away the answer (`shouldSuppressOptionRomaji`).

## 5. Progress model

- **Points**: 10 XP per correct challenge (`POINTS_PER_CHALLENGE`), +5 perfect-lesson bonus (`PERFECT_BONUS`).
- **Hearts removed**: a wrong answer only queues the challenge in the mistake review list. `MIGRATION_16_17` recreated `user_progress` without the `hearts` column (table copy, since SQLite on minSdk 26 predates `DROP COLUMN`), and the backup model no longer carries the field — old backups with a `hearts` key still import because `BackupJson` ignores unknown keys.
- **Streaks**: maintained per calendar day from `lastActiveDate`. Fresh and reset profiles start at `streak = 0`; the first correct lesson answer earns day 1. Missing a full day stashes the old streak in `brokenStreak` and resets active `streak` to `0`; completing a lesson while `brokenStreak > 0` repairs it (streak repair).
- **Daily activity**: XP is recorded per day in `daily_activity`; the daily quest is a per-learner goal read straight from that table. The target is `user_progress.dailyQuestGoal` (default 30) and is set in Settings from `DAILY_QUEST_XP_OPTIONS` — 10 / 20 / 30 / 50 / 100 XP; `DAILY_QUEST_XP` survives only as the default for a row that has never set one.

## 6. Portability (no cloud)

There is no account system and no sync service. Progress moves between devices via a JSON backup:

- `OpenLingoBackup` (`data/local/models/OpenLingoBackup.kt`, KotlinX Serialization) with exactly these fields:
  - `version: Int` (currently 2)
  - `exportedAt: Long`
  - `userProgress: UserProgressBackup?` — `points`, `streak`, `lastActiveDate`, `showRomaji`, `soundEnabled`, `hapticsEnabled`, `themeAccent`, `themeMode`, `dailyQuestGoal`
  - `completedChallengeIds: List<Int>`
  - `characterMastery: List<CharacterMasteryBackup>` — `character`, `script`, `attempts`, `masteredAt`
  - `mistakes: List<MistakeBackup>` — `challengeId`, `lessonId`, `timestamp`
  - `dailyActivity: List<DailyActivityBackup>` — `date`, `xp`
  - `checkpointScores: List<CheckpointScoreBackup>` — `courseId`, `level`, `correct`, `total`, `timestamp`
  - `vocabSchedule: List<VocabScheduleBackup>` — `id`, `language`, `foreign`, `romaji`, `translation`, `audioSrc`, `category`, `difficulty`, `stability`, `reps`, `lapses`, `state`, `lastReview`, `due`
- **Export** serializes with `BackupJson` (pretty-printed, unknown keys tolerated, defaults encoded) and hands the JSON to the system share intent. **Import** accepts pasted JSON and replaces all progress tables, including `vocab_schedule`, inside one Room transaction; validation rejects bad values before the first write.
- This file-based round-trip replaces the removed Clerk/Next.js web sync.

## 7. Background work

All alarms are local `AlarmManager` `RTC_WAKEUP` intents — no FCM, no network:

- `DailyResetReceiver` — fires at midnight, runs `refreshDailyState` (streak roll), and re-arms itself for the next midnight.
- `StreakReminderReceiver` — fires at 7 PM as an offline streak nudge.
- `BootRescheduleReceiver` — listens for `BOOT_COMPLETED`, `MY_PACKAGE_REPLACED`, `TIMEZONE_CHANGED`, and `TIME_SET`, and re-arms both alarms.

## 8. Widget

`OpenLingoWidgetProvider` (`widget/`) renders the home-screen widget: current streak and daily quest XP progress, refreshed directly from Room.

## 9. Theming

`ThemeAccent` (`ui/theme/Theme.kt`) defines four Material 3 accents — `TEAL` (default, "Onsen Teal 🦫"), `MATCHA`, `SAKURA`, `YUZU` — each with primary/secondary colors. The selection is persisted in `user_progress.themeAccent` and applied app-wide through the `OpenLingoTheme` composable. A separate `ThemeMode` (`SYSTEM` / `LIGHT` / `DARK`, default `SYSTEM`) is persisted in `user_progress.themeMode`.

## 10. Tests

The test suite is pure JVM — Robolectric, so no emulator — across 53 XML suites (52 source test files) and 395 tests (0 failures). Android Lint (`:app:lintDebug`, 0 errors) runs in CI alongside the tests. Most classes use `Room.inMemoryDatabaseBuilder`, which builds the current schema directly and never runs a migration; `MigrationTest` instead writes real on-disk v12 and v14 database files and opens them through Room, so the migrations are exercised against a real upgrade:

- `CurriculumStructureTest`, `CurriculumIntroTest`, `CurriculumGrammarTest`, `CurriculumAudioTest`, `CurriculumHeldOutTest` — the split successors of the old kitchen-sink integrity test: global ID uniqueness, foreign keys, contiguous order indexes, answerability, INTRO-before-grading, grammar tags, audio existence, and per-level held-out pools.
- `LocalProgressRepositoryTest` — seeding, day rollover, streaks/repair, backup export/import, transactional restore, FSRS card creation/dedupe/live due state.
- `AchievementsTest` — achievement unlock logic.
- `MigrationTest` — real on-disk upgrades: v12 → v19 and v14 → v19 through the whole chain, `MIGRATION_12_13` alone from v12, `MIGRATION_15_16` alone from v15 (duplicate collapse + unique index), `MIGRATION_16_17` alone from v16 (hearts column dropped, row preserved), and `MIGRATION_17_18` alone from v17 (passage table + `passageId`).
- `CurriculumCensusTest` — level contract against `docs/curriculum-scope/`: targets parse, kanji scope lists are cumulative and well-formed, and no level metric falls below `baseline.tsv`; prints current counts and the gap to the real B1/N4 targets.
- `DictionaryIndexTest`, `DictionaryRepositoryTest` — the offline dictionary's index and its database-backed lookups.
- `UnitVocabularyIndexTest` — the per-unit vocabulary list joined to `vocab_schedule`.
- `FsrsSchedulerTest`, `LessonProgressionTest`, `PlacementFlowTest` — scheduling weights, lesson/retry flow, and placement/checkpoint isolation.
- `AnswerGraderTest`, `ErrorHintTest`, `BlankScaffoldTest`, `StructureDrillTest`, `MatchPairsTest`, `FuriganaTest`, `PracticeTabScreenTest` — grading, hints, drills, pairing, furigana and practice UI.
- `LevelStarsTest`, `ResumeSessionTest`, `WidgetDeepLinkTest`, `ProfileMetricsTest` — star gating, process-death session resume, widget deep-link routing (predicate plus warm-start Activity delivery), and overall accuracy aggregation.
- `LatinAmericanSpanishMirrorTest` — the third course mirrors Castilian Spanish 1:1 with offset IDs, replaces Peninsular markers with Mexican forms, and keeps options unique.

## 11. Build & signing

- Gradle 9.6.0 (pinned by the committed wrapper), JDK 17, `compileSdk 36`, `minSdk 26`.
- Debug builds sign with the standard debug key and need no keystore.
- Release builds read `duo-android/keystore.properties` (gitignored; `storeFile`, `storePassword`, `keyAlias`, `keyPassword`). Without it the release packaging tasks **fail** — a debug-signed `app-release.apk` is indistinguishable by name and path from a real one, so it is only ever produced by the explicit `./gradlew :app:assembleRelease -PallowDebugSigning` opt-in, which logs a warning and is not distributable.
- `duo-android/fastlane/` holds the Google Play store metadata.
