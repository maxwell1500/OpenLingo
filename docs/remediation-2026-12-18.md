# Audit remediation — 9 findings fixed in v1.15.2

Follow-up to `docs/audit-final-2026-12-18.md`; the next full-repo audit produced these nine findings and all are fixed in **v1.15.2** (`versionCode 32`). No audio, permissions, `PRIVACY.md` or store copy needed changes.

| # | Finding | Fix | Locked by |
|---:|---|---|---|
| 1 | Review cards stored quiz prompts as translations and the FSRS table overwrote correct dictionary glosses; old stored cards kept the bad text | `DictionaryIndex.questionGloss/cardTranslation/isQuestionText`; `queueVocabCard` uses the quoted gloss; dictionary ignores question-shaped glosses; initialization repairs stored cards; backup import sanitizes restored cards | `LocalProgressRepositoryTest` checks card translation, dictionary gloss and stored-card repair |
| 2 | Backup import accepted unbounded `streak`/`brokenStreak`, letting `+1` wrap to a negative streak; checkpoint rows accepted unknown courses | Bounded ranges `1..1_000_000` / `0..1_000_000` and checkpoint `courseId in 1..3` / non-blank level | `LocalProgressRepositoryTest` rejection cases |
| 3 | Placement fast-forward awarded 10 XP for ungraded INTRO cards while normal lessons award 0 | `completeChallengesUpToUnit` pays only newly completed non-INTRO challenges | `PlacementFlowTest` expected-points case asserts INTRO presence |
| 4 | Empty mock/band sections called completion callbacks during composition, writing state/DB scores from the render pass | Reusable `ReadingSection` / `TypedSection` finish empty lists from `LaunchedEffect`; timed mock/exam use `rememberCountdown` | `LevelSkillCheckTest` pins the fresh-learner reading-only shape; emulator mock smoke |
| 5 | Home-screen widget stayed stale after changing the daily goal or Reset all progress | `setDailyQuestGoal` and `resetAllProgress` refresh the widget after the DB write | code review / existing repository tests |
| 6 | Reminder notification permission toggle had no test | Extracted `ReminderSettings` (`preferenceEnabled`, `setPreference`, `applyPermissionResult`) used by `SettingsScreen` | `ReminderSettingsTest`: grant, deny+cancel, pre-API-33 default/choice |
| 7 | `MainViewModel` was a 1,496-line multi-job class (F16) | Split `MainUiModels` (screen/state types), `LearnerContentState` (repository flows), `ExerciseSession` (session/checkpoint state), `ExerciseGrader` (pure answer grading); MainViewModel now 1,062 lines delegates to them | `ExerciseGraderTest`, `ExerciseSessionTest`, full existing suite |
| 8 | `LevelSkillCheckScreen` duplicated timer/reading/typed logic three times (and had already drifted: only exam handled empty sections safely) | Shared `ReadingSection`, `TypedSection`, `TypedSectionItem`, `rememberCountdown`; removed `MockReading`/`MockTyped` loops; `onScoreChanged` keeps partial section scores when a timer expires | full suite + emulator timed-mock smoke |
| 9 | Website metadata still advertised Japanese as N5–N3 while the app ships N5–N2 | Updated `docs/index.html` description, social card and body copy to N5–N2 | source grep |

Known remaining items (not part of these nine): F-Droid resubmission on/after 2027-03-15; physical-device and full spoken TalkBack pass; ~1.4 MiB optional Spanish duplicate-clip dedupe; 29 embedding-triage question flags; Kokoro G2P regression local-only in CI.
