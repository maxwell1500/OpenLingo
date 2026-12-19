# Audit follow-up — 8 phases completed in v1.15.5

1. **Kana XP copy:** removed the false “+10 XP” claim from the mastery banner (`CharactersTabScreen.kt`).
2. **Typed checks:** blank Check now shows “Type an answer first.” without locking/revealing; timed mock/exam typed sections suppress correctness and answers via `revealAnswer = false` and `typedFeedbackText`; `SkillCheckScreen` matches.
3. **Kana Blitz timer:** moved countdown logic to shared `ui/components/Countdown.kt`; Kana Blitz and timed tests both pause when inactive/backgrounded and preserve remaining time.
4. **Tracing validation:** `StrokeDrawingCanvas` now checks start/end plus corridor and guide coverage (`isStrokeTraceValid`); straight shortcuts reject; `StrokeValidationTest` covers accept/reject cases.
5. **Documentation sync:** README and `docs/android-architecture.md` updated to Room v19, MIGRATION_18_19, 81 units / 1,846 lessons / 26,894 challenges / 267 passages, v12/v14→v19 migration tests; stale vocabulary totals removed.
6. **Tests:** added `TestSessionLogicTest` (pause/resume countdown, exit-confirm decisions, typed feedback) and `StrokeValidationTest`; suite now **378 tests / 51 classes / 0 failures**.
7. **Accuracy honesty:** fresh profiles now show “—” instead of 100% accuracy (`overallAccuracyPercent` returns null with no attempts; `ProfileMetricsTest` updated).
8. **Katakana copy:** heading now reads “All 46 Katakana”.

Verification: `:app:lintDebug` 0 errors; signed APK **146,866,267 bytes (~140.0 MiB)**, SHA-256 `7d4591c606d310f2cd98b9157518ccd34c9bbc9635081c69eb05dd094010ee43`. No audio, permission or `INTERNET` changes.
