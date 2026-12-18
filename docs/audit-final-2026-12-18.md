> **UX follow-up (v1.15.3):** the UX audit's 7 findings were fixed; see `docs/ux-remediation-2026-12-18.md`.

> **Follow-up:** the next full-repo audit produced 9 more findings; all were fixed in v1.15.2. See `docs/remediation-2026-12-18.md`.

# Final audit & code review — OpenLingo v1.15.1 (2026-12-18)

## What this repo does

OpenLingo is an offline-first, single-user Android language-learning app (`duo-android/`, package `com.openlingo.app`) for Castilian Spanish (A1–B2), mirrored Latin American Spanish and Japanese (N5–N2). Progress lives only in a local Room database and JSON exports; the app has no `INTERNET` permission, no account and no backend.

**Load assumed:** one learner on one Android phone, offline, working through lessons, FSRS review, practice screens and optional skills/practice-exam surfaces. There is no multi-user/server concurrency to judge. I reviewed the app code, manifest/privacy copy, build/CI, scripts and current docs; generated curriculum payloads (thousands of generated Kotlin rows) and audio binaries were checked through their tests/manifest rather than read line by line.

## Findings

### Must fix

1. **Privacy copy did not match the merged APK permissions** (`PRIVACY.md:L4-60`, `duo-android/app/src/main/AndroidManifest.xml:L11-16`)
   - **What this is:** `PRIVACY.md` said the merged manifest declared exactly five permissions, and its version/Japanese level labels were stale.
   - **Problem:** the release APK actually carried a sixth platform permission, `WAKE_LOCK` (injected by Media3 ExoPlayer), plus an app-local signature permission added by AndroidX Core (`DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`). The privacy policy therefore under-reported the manifest.
   - **Fix (done in v1.15.1):** stripped `WAKE_LOCK` with `tools:node="remove"` (the app only plays short foreground clips and never enables wake mode), and rewrote the privacy section to name the five app permissions plus the app-local signature permission. Updated the policy date, version (`1.15.1 and later`), Japanese range (N5–N2) and local practice-exam/skills scores. Verified with `aapt2 dump permissions` on the signed APK.
   - **If we skip it:** the published privacy document is factually wrong and over-reports one unused permission; trust in the no-unnecessary-permissions claim is weakened.

2. **Reset confirmation said lessons would stay, but reset wipes lesson completions** (`duo-android/app/src/main/java/com/openlingo/app/ui/screens/SettingsScreen.kt:L397-404`)
   - **What this is:** the confirmation dialog for “Reset all progress” listed what would be reset.
   - **Problem:** the dialog said “Lessons, your course, and settings stay as they are”, while `resetAllProgress()` clears challenge progress (lesson completions), review schedule, checkpoint/practice scores and kana mastery. A learner could erase completed lessons believing they were safe.
   - **Fix (done in v1.15.1):** dialog now names XP, streak, mistakes, lesson completions, review schedule, practice scores and kana stars as reset, and names the preserved settings. Matches `PRIVACY.md` §6.
   - **If we skip it:** irreversible data loss happens against an explicit promise in the UI.

### Should fix

3. **Microphone stayed active when moving prompts while recording** (`duo-android/app/src/main/java/com/openlingo/app/ui/screens/SpeakingPracticeScreen.kt:L326-346`)
   - **What this is:** Previous/Next buttons in Speaking practice moved between prompts and cleared the last recording.
   - **Problem:** if tapped while recording, the recorder kept running in the background until the screen was disposed. The learner moved on while the microphone was still capturing.
   - **Fix (done in v1.15.1):** both navigation handlers now call `stopRecording()` first when `isRecording` is true.
   - **If we skip it:** unexpected microphone capture and a leaked recorder; privacy and battery risk.

4. **Level speaking section did not show the promised rubric** (`duo-android/app/src/main/java/com/openlingo/app/ui/screens/LevelSkillCheckScreen.kt:L327-343`, `docs/language-quality-plan.md`)
   - **What this is:** the Phase 4 speaking decision said the three-point offline rubric ships in Speaking practice and in the level speaking section.
   - **Problem:** only Speaking practice rendered the rubric; the level speaking step showed one generic self-check sentence. Docs and UI disagreed.
   - **Fix (done in v1.15.1):** the level speaking step now renders the same `SpeakingPractice.rubric` criteria.
   - **If we skip it:** the documented rubric is missing from one of its two promised surfaces.

5. **Spanish content QA was not a CI gate and could not fail** (`duo-android/tools/curriculum/check_spanish_content.py:L439-449`, `.github/workflows/android.yml`)
   - **What this is:** the Spanish QA script runs LanguageTool, dialect lint, scope coverage and embedding triage over 102 passages.
   - **Problem:** CI only ran Japanese QA, and the Spanish script always exited 0 even if LanguageTool or dialect defects were found, so regressions could ship green.
   - **Fix (done in v1.15.1):** the script returns failure when hard LanguageTool/dialect issues exist (triage and coverage stay printed signals) and a separate `spanish-qa` CI job runs it. Local run after the change: 0 passage/grammar LanguageTool issues, 0 dialect issues; 13/102 passages below 95% coverage triage; 29/152 embedding-question flags remain a manual-triage queue. Kokoro G2P remains a local test because it needs the heavy TTS/ML stack.
   - **If we skip it:** Spanish content errors have no automated merge gate.

6. **A test helper did N+1 queries and timed out under load** (`duo-android/app/src/test/java/com/openlingo/app/UnitVocabularyIndexTest.kt:L61-68`)
   - **What this is:** `challengesOf(unit)` loaded challenges for a unit, then queried options once per challenge.
   - **Problem:** across all units this ran thousands of individual SQLite queries. Under load, five tests hit `runTest`'s 60-second wall limit and failed with `UncompletedCoroutinesError`, making the suite flaky/slow (class took ~376s).
   - **Fix (done in v1.15.1):** load all options in one `getOptionsForChallenges(...)` query grouped by challenge. Class dropped to ~47s and passes.
   - **If we skip it:** local/CI test runs fail spuriously and consume minutes.

### Nice to have (documented deferrals)

7. **`MainViewModel` is still a 1,496-line multi-job class** (`duo-android/app/src/main/java/com/openlingo/app/ui/MainViewModel.kt`)
   - **What this is:** the ViewModel still mixes lesson/session state, placement, checkpoint gating, practice screens, settings and backup calls. Baseline audit F16 deferred the split.
   - **Problem:** harder to read and test safely; changes can accidentally couple unrelated flows.
   - **Fix (deferred):** split session/grading state into a coordinator like the already-extracted `SessionLogic`/`LevelStars`/`Ffrs` helpers. Not done in this hardening pass because it is behavior-neutral churn with regression risk on an already-tested release.
   - **If we skip it:** maintenance cost only; tests pin behavior. Recorded as known debt in `docs/fluency-roadmap.md`.

8. **Remaining optional quality/size debt**
   - Spanish example clips still include ~142 duplicate text/voice files (~1.4 MiB); APK is 140.0 MiB and has 5.2 MiB headroom under the 145 MiB gate, so dedupe was left deferred (same sentence-aliasing pattern as Japanese, but requires per-lemma audio alias plumbing).
   - 29 of 152 B1/B2 comprehension questions are flagged by the noisy multilingual-embedding heuristic for manual review; no native-speaker review is performed by policy.
   - The Kokoro G2P regression test stays a local pre-release check because it needs the heavy TTS/ML environment.
   - Physical-device smoke and a full spoken TalkBack walkthrough remain open. The signed v1.15.1 APK installed over v1.15.0 and launched on `emulator-5556`; TalkBack was enabled on the emulator and the app exposed its text/content semantics tree without crashing, but audio/TalkBack speech was not captured on hardware.
   - F-Droid resubmission was intentionally not performed in this pass; recipe is at 1.15.1/code 31 and resubmission is due on/after 2027-03-15.

## Verdict

**Ship v1.15.1.** All Must-fix and Should-fix findings were fixed in the hardening release; Nice-to-have items are documented deferrals.

**Lean:** ~150+ lines could move out of `MainViewModel` if F16 is split (deferred).

**Not checked:** physical Android device, real spoken TalkBack feedback, F-Droid CI/MR resubmission (deferred by date/request), native-speaker review (excluded by policy), and binary audio/curriculum rows beyond manifest/tests.
