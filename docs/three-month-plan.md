# OpenLingo three-month plan (December 2026 – March 2027)

Working plan for the window before OpenLingo becomes eligible for F-Droid
inclusion on **2027-03-15**. It covers every open workstream from
`docs/fluency-roadmap.md` and `docs/language-quality-plan.md`, sequenced so
that each phase leaves the repository releasable and every phase ends with a
code review and an audit.

## 1. Starting point

| Item | Value after Phase 5 (2026-12-18) |
|---|---|
| Latest release (after Spanish QA/audio fix) | `v1.15.6` (versionCode 36), signed APK 146,865,783 bytes (~140.0 MiB), SHA-256 `2684ed72c6abce8af5b559e657dcc1d58d993c6d753a2e2f77b178a6fbc30e1f` |
| Tests / lint | 378 tests / 51 classes / 0 failures; `:app:lintDebug` 0 errors |
| Corpus | 81 units (including the 28-unit Mexican mirror) / 1,846 lessons / 26,894 challenges (26,794 on lesson paths) / 267 passages |
| Spanish | A1–B2 contract met; B2 4,503 / 4,500 lemmas, 18 / 18 passages; scope lists A1 803 / A2 2,353 / B1 2,974 / B2 4,504; 4,483 example sentences (4,475 Tatoeba + 8 original) |
| Japanese | N5–N2 contract met; N3 3,200 / 3,200 cumulative lemmas, 16 / 16 passages, 935 taught kanji (scope 1,047); N2 3,300 / 3,300 lemmas, 2 / 2 passages, 136 taught kanji (scope 1,047); scope lists N5 826 / N4 1,972 / N3 3,200 / N2 3,300; 3,300 example sentences (3,215 Tatoeba + 85 original) on 2,607 shared clips |
| Audio | 20,420 clips, 140,340,811 bytes (~133.8 MiB), manifest 20,025 rows; soft APK cap ~150 MB |
| Permissions | `RECEIVE_BOOT_COMPLETED`, `SCHEDULE_EXACT_ALARM`, `POST_NOTIFICATIONS`, `VIBRATE`, `RECORD_AUDIO`; **no `INTERNET`** |
| F-Droid | Recipe lint-clean; MR [!62695](https://gitlab.com/fdroid/fdroiddata/-/merge_requests/62695) opened 2026-12-17, closed same day on the six-month public-maintenance policy (source public since 2026-09-15). Fork `maxwell1500-group/open-lingo`, branch `com.openlingo.app` kept. Appeal draft at `../fdroiddata/APPEAL.md`; policy lists a "proven to have some users" exception. |
| User evidence | 17 tagged releases, 187 APK downloads, 5 stars, 0 issues/forks, 172 commits since 2026-09-15 |
| Open maintenance debt | 5 Android Dependabot PRs (Compose BOM, Media3 ×2, coroutines ×2); 5 stale npm Dependabot PRs from the removed web app |
| Baseline audit (2026-12-17) | 16 findings in `docs/audit-2026-12-17.md`: 6 must fix, 7 should fix, 3 nice to have; all scheduled in Phase 1 as `M1-A1`–`M1-A16` |

### Non-negotiable constraints

- **No native-speaker audit** (`docs/language-quality-plan.md`): automated gates
  plus user-reported corrections; store copy must never claim native review.
- **Offline guarantee**: no `INTERNET` permission, no in-app network calls.
  Content-report links remain browser hand-offs.
- **APK budget**: audio is ~110 MiB of a ~150 MB soft cap. Content expansion
  must start with an audio budget pass, not with new clips.
- **One Gradle process at a time**, run from `duo-android/`;
  `--rerun-tasks` is mandatory for test runs; read totals from
  `app/build/test-results/testDebugUnitTest/*.xml`.
- **Content sourcing stays attributed**: Tatoeba (CC BY 2.0 FR),
  JMdict/EDRDG, Kaikki/Wiktionary-derived glosses, Open Anki JLPT Decks (MIT +
  upstream credits), Kokoro audio. Update `NOTICE`/`LICENSE` before shipping
  any new data source.
- **F-Droid metadata**: changelogs under 500 characters; recipe `commit` is the
  full 40-character hash of the tagged release; `fastlane` metadata lives at
  the repo root (symlink to `duo-android/fastlane`).
- **Update path before F-Droid**: while F-Droid inclusion is blocked by the
  six-month policy, updates ship through GitHub Releases. Any in-app update
  check must remain a browser hand-off to GitHub Releases (no `INTERNET`
  permission) and show the installed version.

## 2. Workstreams (ranked)

1. **W1 — Accessibility & device readiness**: physical-device smoke, real
   TalkBack pass, font scaling, touch targets, content descriptions.
2. **W2 — Maintenance & CI hygiene**: merge Android dependency PRs, close stale
   npm PRs, run content QA scripts in CI, refresh stale roadmap sections.
3. **W3 — Audio budget + content depth**: bitrate/dedupe pass, then Spanish B2
   stretch, Japanese N3 completion and N2 foundation scope, full Japanese
   example coverage, more passages and dialogues.
4. **W4 — Assessment & skills**: official-style exam mode (DELE/JLPT), speaking
   scoring spike (offline-only), richer writing prompts.
5. **W5 — F-Droid & distribution**: appeal/exception decision, release cadence,
   resubmission on 2027-03-15, optional self-hosted F-Droid repo.

### 2.1 Baseline audit findings (2026-12-17)

The whole-repo audit (`docs/audit-2026-12-17.md`) produced 16 findings. Every
one is scheduled in Phase 1; a finding is done only when its regression test
exists and the Phase 1 close-out audit confirms it.

| # | Severity | Finding | Ticket |
|---|---|---|---|
| F1 | Must fix | `unlockedWords` passes every completed challenge ID into one SQL `IN` query → `SQLiteException` after ~1,000 completions on Android 8–11 | M1-A1 |
| F2 | Must fix | Streak counter never rises on consecutive days (and survives skipping practice if the app is opened) because `refreshDailyState` advances `lastActiveDate` | M1-A2 |
| F3 | Must fix | Japanese typed answers ignore dakuten: `WritingPractice.normalize` strips `が` → `か` (review, dictation, writing practice, level checks) | M1-A3 |
| F4 | Must fix | B2/N3 checkpoints omit extension units (54–55 / 52–53), so half the level is never sampled | M1-A4 |
| F5 | Must fix | Placement fast-forward can run twice on double-tap, awarding points twice | M1-A5 |
| F6 | Must fix | Back while an answer saves lets the stale grading coroutine reopen the abandoned exercise | M1-A6 |
| F7 | Should fix | Daily reminder defaults ON without `POST_NOTIFICATIONS` and is re-scheduled on boot/launch even when off | M1-A7 |
| F8 | Should fix | Backup import accepts impossible counters/XP (`correct > attempts`, non-positive totals, negative XP) | M1-A8 |
| F9 | Should fix | Double-tap skips consecutive INTRO cards and LISTEN cards; the INTRO `FeedbackState.Intro` path is unused by the UI | M1-A9 |
| F10 | Should fix | Resume ticket restarts a live lesson when the Activity is recreated (uiMode/fontScale/locale change) | M1-A10 |
| F11 | Should fix | `PRIVACY.md` still describes hearts and a reset that wipes preferences; export is described as a file but shares text | M1-A11 |
| F12 | Should fix | Course challenges loaded three times at startup; all met words reloaded on every answer | M1-A12 |
| F13 | Should fix | TTS readiness not awaited (`ttsReady` unused); `playVoice`/`speakText` default language `"ja"` | M1-A13 |
| F14 | Nice to have | Nine seed functions repeat the same insert loop | M1-A14 |
| F15 | Nice to have | Dead/duplicated constants and branches (`MainViewModel` thresholds, `currentBand`, duplicate early return, stale comment) | M1-A15 |
| F16 | Nice to have | `MainViewModel` (1,476 lines) mixes navigation, grading, audio, settings, backups and widget jobs | M1-A16 |

## 3. Multiphase plan

Total: 13 weeks (2026-12-21 → 2027-03-21). Releases every 1–2 weeks; each
release bumps `versionCode`/`versionName`, adds a changelog under 500 chars,
updates the F-Droid recipe commit, and syncs docs.

- Phase 1: weeks 1–3 — audit remediation + quick wins
- Phase 2: weeks 4–5 — audio budget pass
- Phase 3: weeks 6–9 — content depth
- Phase 4: weeks 10–12 — assessment & skills
- Phase 5: week 13 — release hardening + F-Droid resubmission

### Phase 0 — Baseline (half day)

- Confirm clean tree, run full suite + lint, record baseline numbers.
- Open tracking issue(s) per workstream on GitHub (labels `a11y`, `deps`,
  `content`, `assessment`, `fdroid`) plus one issue per must-fix audit finding
  (`F1`–`F6`, label `audit`).
- Read `docs/audit-2026-12-17.md` and confirm the ticket map (Section 2.1).
- Decide whether to send the F-Droid appeal now (`../fdroiddata/APPEAL.md`).

Exit gate: baseline test/lint/corpus numbers recorded; no unrelated changes.

### Phase 1 — Audit remediation + quick wins (weeks 1–3)

Audit tickets run first: must-fix bugs in week 1, should-fix in week 2, and the
refactor/lean tickets plus quick wins by week 3. Each fix ships with the
regression test named in `docs/audit-2026-12-17.md`.

| ID | Audit # | Task | Exit criteria |
|---|---|---|---|
| M1-A1 | F1 | Chunk/join the completed-challenge query (≤500 IDs per query or join `challenge_progress`) in `getChallengesWithOptionsByIds` and `loadOptionsByChallenge` | Test with 1,500 completed IDs passes; Practice tab loads |
| M1-A2 | F2 | Stop `refreshDailyState` advancing `lastActiveDate`; key `getTodayXp` on the clock; make streak increment/break work | Tests: two consecutive answering days → 2; opening without answering changes nothing |
| M1-A3 | F3 | Restrict combining-mark stripping in `WritingPractice.normalize` to Latin bases (match `AnswerGrader`) | Test: `がっこう` rejects `かっこう`; `café` still accepts `cafe` |
| M1-A4 | F4 | Add units 54–55 to B2 and 52–53 to N3 in `SessionLogic.getUnitIdsForLevel` | Test: every unit at a band is covered by the band's unit list (incl. 1000 offset) |
| M1-A5 | F5 | Switch placement result screen synchronously and guard `applyPlacementScore`; make `completeChallengesUpToUnit` transactional and award only new completions | Double-invoke test awards points once |
| M1-A6 | F6 | Guard `checkAnswer` screen write by current screen/ID and cancel grading job in `exitExercise` | Test: exit during delayed answer stays on map |
| M1-A7 | F7 | Reminder default/permission-aware; check pref+permission before scheduling in Application, boot receiver and receiver reschedule | Disabled reminder leaves no alarm; enabling requests permission |
| M1-A8 | F8 | Per-row backup validation (counters, totals, XP, points cap) | Rejection tests for impossible stats/checkpoints/XP |
| M1-A9 | F9 | Route INTRO button through `checkAnswer`; pass current challenge ID to continue/skip and ignore stale IDs | Double-tap tests skip zero cards |
| M1-A10 | F10 | Resume once per ViewModel (`init` or map-only guard); test Activity-composition re-entry | Recreated composition does not restart a live lesson |
| M1-A11 | F11 | Correct `PRIVACY.md` (hearts, reset semantics, export wording) and README/store copy to match `ACTION_SEND` text export; add `CreateDocument` only if copy stays "file" | Docs/code match; no hearts or reset-preference claims |
| M1-A12 | F12 | Share one course `StateFlow` for rule texts, drill counts and unit vocabulary; incremental unlocked-word update | One full-course query per map load; per-answer work bounded |
| M1-A13 | F13 | Use `ttsReady` with a queued first utterance; make language required or device default | Unit/behaviour check; no silent first fallback |
| M1-A14 | F14 | Fold the nine seed functions into one unit-payload helper and one lesson-payload helper | Line count drops; seed order unchanged; census tests pass |
| M1-A15 | F15 | Delete unused constants, dead branch, duplicate early return; fix stale comment | Tests + lint green |
| M1-A16 | F16 | Split exercise session/grading state out of `MainViewModel` (like `SessionLogic`) | Session tests green; ViewModel delegates; no behaviour change |
| M1-A11Y | — | Physical-device smoke + TalkBack walkthrough of map, lesson, practice, settings, checkpoint, dialogue, FSRS | Findings logged and fixed; TalkBack can complete one full lesson; screenshots/notes in `docs/` |
| M1-A11Y-2 | — | Content descriptions, touch targets, font-scale check (large text), contrast check | Lint clean; TalkBack labels non-empty; no clipped text at 200% font |
| M1-DEPS | — | Merge open Android Dependabot PRs (Compose BOM, Media3 common/ExoPlayer, coroutines/test) | Tests + lint green; APK builds; no API breaks |
| M1-DEPS-2 | — | Close stale npm Dependabot PRs (web app removed) | 0 open npm PRs; `dependabot.yml` still gradle-only |
| M1-CI | — | Run `check_spanish_content.py`, `check_japanese_content.py`, `test_g2p_fixes.py` in GitHub Actions | CI job green; failures fail the PR |
| M1-DOCS | — | Refresh stale sections 2–4 of `docs/fluency-roadmap.md` to match current state | No pre-B2/N3 claims left; links to this plan |
| M1-FDROID | — | Optionally send the appeal email; keep fork/branch | Appeal sent or explicitly deferred |
| M1-GH-UPDATES | — | GitHub update path while F-Droid is unavailable: Settings shows the installed version and a "Check for updates on GitHub" button opening `https://github.com/maxwell1500/OpenLingo/releases/latest` in the browser (no `INTERNET` permission, same hand-off as content reports); document it in README/PRIVACY | Link opens releases/latest; version shown; unit test for the URL builder; copy updated |

**Phase 1 progress (2026-12-17):** `M1-A1`–`M1-A15` implemented and verified
(343 tests / 43 classes / 0 failures; `:app:lintDebug` 0 errors). `M1-DEPS`:
Media3 1.11.1 and coroutines 1.11.0 merged in 3abd4244a; Compose BOM 2026.09.00
closed (needs compileSdk 37, not targeted); stale npm PRs closed. `M1-CI`:
Japanese content QA job added; Spanish QA and G2P test stay local (heavy ML/TTS
stack). `M1-DOCS`: historical banner on roadmap §2–4. `v1.11.0` (code 23), `v1.11.1` (code 24, 24 kbps audio re-encode), `v1.12.0`
(code 25, GitHub update link + version label), `v1.12.1` (code 26, top-bar
settings gear fix), `v1.13.0` (code 27, +213 Japanese example sentences) and
`v1.13.1` (code 28, last 79 original examples → 2,812 / 2,812) released. Remaining Phase 1:
`M1-A16` (deferred nice-to-have), `M1-A11Y` device/TalkBack pass, full Spanish
QA in CI, F-Droid appeal. `M1-GH-UPDATES`: implemented — Settings shows the
installed version and opens the GitHub Releases latest page in the browser (no
`INTERNET` permission).

**Release:** `v1.11.0` at the end of week 1 (must-fix audit tickets);
`v1.11.1` at the end of week 3 (should-fix + lean + quick wins).
**Exit gates**: 327+ tests / 0 failures (plus new regression tests), lint 0
errors, QA scripts green in CI, release installed over previous version on
emulator, all 16 audit findings fixed or explicitly deferred.
**Review**: `/ponytail-review` on the phase diff and per audit ticket.
**Audit**: `/ponytail-audit` (scoped to app code + CI) at phase end; confirm
F1–F16 closed or listed with reasons before Phase 2.

### Phase 2 — Audio budget pass (weeks 4–5)

| ID | Task | Exit criteria |
|---|---|---|
| M2-AUDIO-AUDIT | Inventory manifest by bitrate/text/voice; measure size savings of 32→24 kbps vocab/passages, dropping duplicate text/voice rows, dropping word clips where an example clip exists | Report in `docs/audio-budget.md` with projected savings |
| M2-AUDIO-REENCODE | Update `tools/audio/generate_audio.py` + plans; regenerate affected clips; update manifest hashes | `CurriculumAudioTest` green; manifest rows consistent; APK size measured |
| M2-AUDIO-DOC | Update `docs/audio-budget.md` and README numbers | Numbers match a fresh `assembleRelease` APK |

**Phase 2 progress (2026-12-17):** `M2-AUDIO-AUDIT`, `M2-AUDIO-REENCODE` and
`M2-AUDIO-DOC` done — see `docs/audio-budget.md`. 10,118 non-example clips were
re-encoded 32→24 kbps (manifest hashes refreshed); assets fell 132,036,283 →
115,083,451 bytes (−16.2 MiB) and the v1.11.1 APK is 115.0 MiB (120,634,568
bytes). Duplicate-text dedupe (472 groups, ~5.9 MiB) remains optional.

Gate: APK ≤ 140 MiB (leaves ≥10 MB headroom under the cap) **before** adding any
new content. If savings are insufficient, stop and re-decide bitrate/tiering
before Phase 3.
**Review**: `/ponytail-review` (generator + manifest). **Audit**: targeted audit
of audio pipeline and storage.

### Phase 3 — Content depth (weeks 6–9)

| ID | Task | Exit criteria |
|---|---|---|
| M3-ES-B2 | Spanish B2 stretch: scope lists to ~4,500–5,000 cumulative lemmas; new units/passages; `targets.tsv` update | Census gates pass; `check_spanish_content.py` clean; examples + audio generated; docs updated |
| M3-JA-EX | Fill the 292 Japanese words without example sentences (to 100% coverage) with Tatoeba attribution + audio | `JapaneseExampleSentenceTest` green; audio manifest covers new clips |
| M3-JA-N3 | Grow N3 toward ~3,200–3,500 lemmas with passages and kanji-scope audit | `check_japanese_content.py` clean; 0 out-of-scope kanji; passages count met |
| M3-JA-N2 | Scope N2 foundation: new `targets.tsv` row, baseline list, first passages/units | Contract documented and enforced by census (targets may be staged) |
| M3-DIALOG | More graded dialogues and listening items at B1/B2 and N4/N3 | Playback tests; dialogues covered by existing screens; QA clean |

**Phase 3 progress (2026-12-17) — all five items complete:**

- **M3-JA-EX:** 2,812 / 2,812 examples (2,733 Tatoeba + 79 original); then
  Phase 3 growth took examples to **3,300 / 3,300** (3,215 Tatoeba + 85 original;
  N5 826 / N4 1,146 / N3 1,228 / N2 100).
- **M3-ES-B2:** +1,130 lemmas in units 60–65 (6 units) and 8 passages; B2 now
  **4,503 / 4,500** cumulative taught lemmas and **18 / 18** passages
  (scope 4,504; 102 passages per Spanish course, mirrored 1:1 in course 3).
- **M3-JA-N3:** +388 lemmas (units 56–57) and 4 passages; N3 now
  **3,200 / 3,200** cumulative lemmas, **16 / 16** passages, 935 taught kanji
  (scope 1,047; 0 out-of-scope).
- **M3-JA-N2:** new `targets.tsv`/`baseline.tsv` row, `ja-n2.tsv` (3,300
  cumulative) and `ja-n2-kanji.txt` (1,047); unit 58 adds 100 lemmas, 2 passages
  and 136 taught kanji; census enforces the row; `check_japanese_content.py`
  covers N5/N4/N3/N2 cumulative scope.
- **M3-DIALOG:** 8 new dialogues (Spanish B1 + 3×B2, Japanese N4 + 2×N3 + N2)
  with audio/translations/questions; catalogue now 23 dialogues (12 Spanish,
  11 Japanese; 125 line clips).
- **Audio/dedupe:** all new clips generated at 24 kbps mono Opus (4,435 new
  clips; Japanese example duplicate sentences share one clip, removing 693
  duplicates/~6.8 MiB). Two Castilian dialect leaks were replaced
  (`computador` → `tesis`, `frutilla` → `campeonato`).
- **Gates:** 343 tests / 43 classes / 0 failures; `:app:lintDebug` 0 errors;
  `check_japanese_content.py` clean; `check_spanish_content.py` 0 LanguageTool
  and 0 dialect issues on 102 passages (96.6% scope coverage; 29/152 B1/B2
  embedding-triage flags for manual review); APK **146,800,759 bytes
  (~140.0 MiB)**, under the 145 MiB gate and ~150 MB cap.

Gate: every gate from `docs/fluency-roadmap.md` §5; APK remains ≤ 145 MiB.
**Review**: `/ponytail-review` per content PR. **Audit**: full `/ponytail-audit`
at phase end (midpoint of the window) covering the whole repo; ranked findings
triaged and scheduled.

### Phase 4 — Assessment & skills (weeks 10–12)

| ID | Task | Exit criteria |
|---|---|---|
| M4-EXAM | Official-style exam mode: DELE A1–B2 / JLPT N5–N2-style practice papers with sections, timers, score breakdown, clearly labelled as practice and optional for the learner | Unit tests for scoring/timing; screen on emulator; no certification claims in copy |
| M4-SPEAK | Speaking scoring spike: evaluate offline `SpeechRecognizer` or a small bundled model; decide build vs improve self-assessment | Decision recorded in `docs/language-quality-plan.md`; if built, offline-only, no new permissions without privacy update; if not, rubric ships |
| M4-WRITE | Writing prompts per unit/level with tolerant grading and error hints | Tests for accent/alternative tolerance; prompts linked to units |

**Phase 4 progress (2026-12-17):**

- **M4-EXAM done:** optional practice-exam mode in the Level skills check menu. Pick any band of the active course (Spanish A1–B2 / Japanese N5–N2), sit Reading, Listening and Writing sections with per-section countdowns, and get a section-by-section score breakdown plus a clearly-worded "Practice only — not an official DELE or JLPT exam, score or certificate" disclaimer. No gates on lessons, XP, streaks or checkpoints. Section scores persist as `<BAND>:EXAM_*` and overall as `<BAND>:EXAM`; pure `ExamPractice` tests cover band papers, monotonic timers, clock formatting, score aggregation and copy/storage keys; screen verified on emulator.
- **M4-SPEAK done — decision recorded** in `docs/language-quality-plan.md`: the offline `SpeechRecognizer`/bundled-model spike found device-dependent recognizer services, no `INTERNET` permission and only 5.2 MB APK headroom under the 145 MiB gate; decision is **no speech-recognition scoring**, and the three-point self-check rubric ships in Speaking practice. No new permissions or privacy changes.
- **M4-WRITE done:** writing prompts now carry level, unit and lesson links from `UnitWord`, the screen offers level/unit filters, leading-article input tolerance is broader, and wrong answers receive specific hints (English meaning typed, missing dakuten, check ending/spelling, type Japanese in kana/kanji). Tests cover unit/level links, filtering, article tolerance and each hint class.

**Review**: `/ponytail-review` per feature. **Audit**: targeted audit of scoring,
permissions, privacy copy.

### Phase 5 — Release hardening & F-Droid resubmission (week 13)

| ID | Task | Exit criteria |
|---|---|---|
| M5-RELEASE | Final release (`v1.15.6` or latest): full suite, lint, QA scripts, signed APK, emulator install-over check | 378+ tests / 0 failures; APK size recorded; SHA-256 recorded |
| M5-FDROID | Resubmit/open MR after 2027-03-15 (or earlier if the appeal succeeds): update recipe `commit`, `CurrentVersion`, `CurrentVersionCode`, changelog `<versionCode>.txt`, run `fdroid readmeta`/`rewritemeta`/`lint` | MR open against `fdroid/fdroiddata`; CI request in description |
| M5-DOCS | Sync README, `docs/language-quality-plan.md`, `docs/fluency-roadmap.md`, store copy | Claims match shipped content; no native-review claim |
| M5-FINAL | Final `/ponytail-audit` + `/ponytail-review` of the full 3-month diff; remediation or documented deferrals | Audit report filed; deferred items listed as known issues |

**Phase 5 progress (2026-12-18):**

- **M5-RELEASE done:** `v1.15.1` (code 31) — 351 tests / 44 classes / 0 failures, `:app:lintDebug` 0 errors, Japanese and Spanish content QA green (0 LanguageTool/dialect issues; triage flags documented), signed APK **146,817,115 bytes (~140.0 MiB)**, SHA-256 `1a43e66789f4f5efbd39133073ae622821c06cac0d2db1400196f6230409e7cb`; installed over v1.15.0 on `emulator-5556` and launched. Signed APK permissions verified: five app permissions + app-local AndroidX signature permission; no `INTERNET`, `ACCESS_NETWORK_STATE` or `WAKE_LOCK`.
- **M5-DOCS done:** README, `PRIVACY.md`, `docs/language-quality-plan.md`, `docs/fluency-roadmap.md`, `docs/audio-budget.md`, `docs/android-architecture.md`, `docs/index.html` and store copy synced with v1.15.1; privacy copy now distinguishes the five app permissions from AndroidX's app-local signature permission, and the reset dialog matches actual wipe behaviour.
- **M5-FINAL done:** final audit and code review filed in `docs/audit-final-2026-12-18.md`. Must-fix/should-fix findings were fixed in v1.15.1 (manifest/privacy mismatch, reset copy, microphone on prompt change, speaking rubric surface, Spanish QA CI gate, test N+1 timeout); deferred items are listed in `docs/fluency-roadmap.md`.
- **M5-FDROID deferred by request/date:** no MR resubmission, no appeal sent. Recipe is updated to 1.15.1 / code 31 and stays lint-clean; resubmit on/after 2027-03-15.
- **Post-audit remediation (`v1.15.2`, code 32):** all 9 findings from the follow-up audit fixed — review-card/dictionary gloss, backup streak bounds, placement INTRO XP, empty mock/exam sections, widget refresh after goal/reset, reminder-permission helper + tests, F16 split (`MainUiModels`, `LearnerContentState`, `ExerciseSession`, `ExerciseGrader`), shared mock/exam reading/typed/countdown components, website N5–N2 copy. Tests **361 / 47 classes / 0 failures**; signed APK **146,817,115 bytes (~140.0 MiB)**, SHA-256 `4c26106c3f7cc3d83bdc7aae0b4c678dd161ded9e58988a2912be21e71b3ec55`; installed over v1.15.1 on `emulator-5556`, timed-mock screen smoke-tested. No audio, permissions or `PRIVACY.md` change. Ledger: `docs/remediation-2026-12-18.md`.
- **UX audit remediation (`v1.15.3`, code 33):** all 7 user-experience findings fixed — shuffled reading/mock/exam choices with 12-question banks per band (+33 original dialogue questions), full-section readiness gating (mock 3/section, exam 6/section; incomplete papers cannot pass), explicit Check vs timed Next with no early reveal, fixed paper sizes and pause-safe timers, truthful zero-streak fresh/reset/reminder/widget state, exit confirmation and timer pause for mock/exam, lesson-map scroll waiting for loaded completion history. Tests **370 / 48 classes / 0 failures**; signed APK **146,833,499 bytes (~140.0 MiB)**, SHA-256 `86de87393383c8993e837049a72f69c418b943827cb3b5e4ab6aec38bfd68da9`; installed over v1.15.2 on `emulator-5556` (menu readiness, 12-question shuffled A1 reading, explicit Check). No audio, permissions or `PRIVACY.md` change. Ledger: `docs/ux-remediation-2026-12-18.md`.
- **Kana stroke rendering (`v1.15.4`, code 34):** replaced the hand-guessed polyline kana guides with curved stroke geometry derived from KanjiVG (CC BY-SA 3.0; attribution in `NOTICE` and `licenses/CC-BY-SA-3.0.txt`); 212 strokes / 9,690 normalized points for all 46 hiragana + 46 katakana; guide/completed/user widths and start/end nodes now scale with canvas size. Tests **372 / 49 classes / 0 failures**; `:app:lintDebug` 0 errors; signed APK **146,866,267 bytes (~140.0 MiB)**, SHA-256 `3acc9375eb7d1bc27e09ee810560cc5a41930993a9b3d02b58eef26140164d70`; installed on `emulator-5554` and the あ tracing screen visually checked. No audio, permissions or `PRIVACY.md` change.

- **8-phase audit follow-up (`v1.15.5`, code 35):** kana XP copy, typed blank/timed feedback, shared lifecycle countdown for Kana Blitz, whole-path stroke validation, stale Room v19/corpus docs, test coverage for timers/exit/typed/stroke logic, honest fresh-profile accuracy, and Katakana heading. Tests **378 / 51 classes / 0 failures**; signed APK **146,866,267 bytes (~140.0 MiB)**, SHA-256 `7d4591c606d310f2cd98b9157518ccd34c9bbc9635081c69eb05dd094010ee43`. Ledger: `docs/audit-followup-2026-12-19.md`.
- **Spanish passage 910049 QA fix (`v1.15.6`, code 36):** added missing comma after sentence-initial `Normalmente` in A2 passage 910049 (“Un día diferente”) and re-recorded both `es` and `es_mx` clips plus manifest hashes; Spanish QA returns 0 passage LanguageTool matches / 0 grammar / 0 dialect issues, Japanese QA clean. Tests **378 / 51 classes / 0 failures**; `:app:lintDebug` 0 errors; signed APK **146,865,783 bytes (~140.0 MiB)**, SHA-256 `2684ed72c6abce8af5b559e657dcc1d58d993c6d753a2e2f77b178a6fbc30e1f`.

## 4. Code review and audit cadence

- **Every change**: run `:app:testDebugUnitTest --rerun-tasks` (read XML
  totals), `:app:lintDebug`, and the content QA scripts when content/audio
  changes. Never let a script rewrite a source file; verify with
  `git status --porcelain`.
- **Every PR**: `/ponytail-review` on the diff (logic, safety, load, tests,
  speed, bloat). Fix findings or record why deferred.
- **Phase boundaries**: audit checkpoint:
  - Phase 1 end: scoped `/ponytail-audit` (app + CI) verifying `F1`–`F16`
    from `docs/audit-2026-12-17.md` are fixed with tests or deferred.
  - Phase 3 end: full-repo `/ponytail-audit` (midpoint).
  - Phase 5 end: final `/ponytail-audit` + `/ponytail-review` of the whole
    window.
- **Audit outputs** are ranked, plain-English findings; each is either fixed in
  a later phase or added to `docs/fluency-roadmap.md` as a known gap.
- **Release gate** (from `docs/language-quality-plan.md`): automated gates
  pass, signed APK installs over the previous version, copy accurate, audio
  budget within cap.

## 5. Release schedule

| Week | Target | Notes |
|---|---|---|
| 1 | Phase 0 + audit must-fix (`F1`–`F6`) | baseline, crash/streak/grading fixes; `v1.11.0` |
| 2 | Phase 1 should-fix (`F7`–`F13`) | reminders, backup, double-tap, resume, docs, perf, TTS |
| 3 | Phase 1 lean/refactor (`F14`–`F16`) + quick wins; `v1.11.1` | a11y, deps, CI; Phase 1 close-out audit |
| 4–5 | Phase 2 + `v1.11.2` | audio budget result |
| 6–9 | Phase 3 content releases (2–3 tags) | B2/N3/N2 + examples |
| 10–12 | Phase 4 + `v1.15.0` | exam mode, speaking decision, writing |
| 13 | Phase 5 + `v1.15.1` + `v1.15.2` + UX `v1.15.3` + kana `v1.15.4` (F-Droid MR deferred) | hardening; resubmission on/after 2027-03-15 |

Each tag: bump `versionCode`/`versionName`, changelog `<500` chars, signed APK,
GitHub release, update `duo-android/dist/fdroid/com.openlingo.app.yml` commit
and versions, sync README/audio-budget numbers.

## 6. Risks and mitigations

| Risk | Mitigation |
|---|---|
| Audio regen breaks manifest/tests or APK grows | Gate at end of Phase 2; do not start Phase 3 until APK ≤ 140 MiB |
| Content expansion slips its gates | Reuse the B2/N3 extension pipeline and scripts; stage N2 as scope contract before content |
| Speech scoring adds size/permissions/privacy risk | Spike first; strict no-`INTERNET`; update `PRIVACY.md`/store copy if a permission changes |
| F-Droid appeal rejected or policy changes | Fallback is resubmission on/after 2027-03-15; fork/branch kept |
| No native-speaker review | Automated gates + report loop; copy never claims native review |
| Stale roadmap misleads work | M1-DOCS refreshes sections 2–4 before Phase 2 |
| Audit remediation expands past Phase 1 | Must-fix tickets (`F1`–`F6`) are mandatory in week 1; should-fix stops at week 2 and any remaining nice-to-have moves to the roadmap with a note |

## 7. Definition of done (2027-03-21)

- All Phase 1–5 exit criteria met or deferred with an entry in
  `docs/fluency-roadmap.md`.
- All 16 baseline audit findings (`docs/audit-2026-12-17.md`) fixed with their
  regression tests or explicitly deferred with a reason.
- Latest release (`v1.15.6`, code 36) signed; signed APK,
  SHA-256 and size recorded (146,865,783 bytes, ~140.0 MiB); APK ≤ 145 MiB.
- Full test suite (378 tests / 51 classes), lint (0 errors), Japanese and Spanish content QA green in CI;
  Kokoro G2P stays a local pre-release check (documented deferral).
- F-Droid MR open (or merged) once the six-month requirement is met; **deferred in Phase 5 by request/date** — recipe at 1.15.1 / code 31 and changelogs valid.
- Final audit and review reports filed (`docs/audit-final-2026-12-18.md`, follow-up remediation in `docs/remediation-2026-12-18.md`, UX remediation in `docs/ux-remediation-2026-12-18.md`); README, store copy and docs consistent
  with shipped content. All nine follow-up findings (including the F16 `MainViewModel` split) and all seven UX findings are fixed.
