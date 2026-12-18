# Language quality plan and release status (no native-speaker audit)

## Decision

We will **never require a native-speaker audit**. Language quality is validated by automated gates plus periodic review of real user feedback, and content is corrected when reports or reviews show an error. Native review may happen organically through user reviews, but it is not a release gate and no release claim will say content was native-reviewed.

## Gates that replace a native audit

1. `CurriculumCensusTest` — scope, passages, kanji and level targets.
2. `CurriculumStructureTest`, `CurriculumGrammarTest`, `CurriculumAudioTest`, `DictionaryIndexTest` — IDs, grammar constraints, manifest hashes, audio coverage, lookup.
3. `check_spanish_content.py` — LanguageTool, spaCy scope coverage, embedding triage over passages/grammar.
4. `check_japanese_content.py` — scope, readings, kanji, example/audio-plan sync and passage shapes.
5. `test_g2p_fixes.py` — Spanish/Japanese pronunciation rules.
6. Real-user feedback queue — reports are prefilled with course, challenge ID, prompt and answers from the app; the learner submits them through the public GitHub issue form in their browser, and the fix ships in a patch. The app still has no `INTERNET` permission and sends nothing itself.

## Residual work status (planned for the next release)

| # | Item | Status | Notes |
|---|---|---|---|
| 1 | Store copy accuracy | Done | Corrected stale dictionary, exercise-type, heart and audio claims; states automated validation plus user reports, never a native audit. |
| 2 | Device/emulator verification | Partial | Android 16 emulator (`emulator-5556`) verified: v1.15.0 exam flow (Practice exam card, disclaimer, A1 5:00/4:00/4:00 total 13:00, Start → Section 1/3 Reading timer); v1.15.1 installed over v1.15.0 and launched; signed APK manifest verified (five app permissions + AndroidX app-local signature permission; no INTERNET/ACCESS_NETWORK_STATE/WAKE_LOCK). TalkBack was enabled on the emulator and the app exposed its text/content semantics tree without crashing; spoken feedback was not captured. A physical-device smoke and full real TalkBack walkthrough remain manual and stay listed here. |
| 3 | Correct-answer feedback | Done | Answer is shown in a high-contrast green pill; correct option green, chosen wrong option red; typed/word-bank fallbacks covered by `CorrectAnswerDisplayTest` and the emulator. |
| 4 | Content depth | Done for current targets (Phase 3) | **Spanish B2:** 4,503 / 4,500 cumulative taught lemmas and 18 / 18 passages (102 passages per Spanish course, including the 28-unit Mexican mirror); Phase 3 added 1,130 lemmas in units 60–65, 8 passages and a 400-lemma extension in units 54–55. Scope lists: A1 803 / A2 2,353 / B1 2,974 / B2 4,504. **Japanese:** N5 826/800 and N4 1,972/1,600 cumulative lemmas; **N3 3,200 / 3,200** cumulative lemmas, 16 / 16 passages, 935 taught kanji (scope 1,047); **N2 3,300 / 3,300** cumulative lemmas, 2 / 2 passages, 136 taught kanji (scope 1,047). **Examples:** 4,483 Spanish (4,475 Tatoeba CC BY 2.0 FR + 8 original); 3,300 Japanese (N5 826 / N4 1,146 / N3 1,228 / N2 100; 3,215 Tatoeba + 85 original OpenLingo-authored) with 2,607 clips because identical sentences share a clip; every scope word has an example and bundled audio. **Dialogues:** 23 (12 Spanish A1–B2, 11 Japanese N5–N2) with 125 line clips. `check_spanish_content.py` reports 0 LanguageTool/dialect issues on 102 passages (96.6% scope coverage) and `check_japanese_content.py` passes. Further C1/N1 breadth remains roadmap, not a current claim. |
| 5 | Listening/speaking assessment | Practice exam + speaking decision (Phase 4) | Optional practice-exam mode ships for every band of the active course: choose any CEFR/JLPT level, sit Reading, Listening and Writing sections with per-section countdown timers, and see a section-by-section score breakdown; results persist as `<BAND>:EXAM_READING` etc. and `<BAND>:EXAM`, and the screen/copy labels it practice only, never an official DELE/JLPT exam, score or certificate. It never gates lessons, streaks or checkpoints. Speaking remains offline self-shadowed/self-assessed, now with a three-point rubric (words understood, rhythm and endings, meaning kept). No speech-recognition model or new permission is bundled (see the decision below). |
| 6 | FSRS productivity | Done | Reviews now require typed target recall (accent/article/Japanese-reading tolerant), show a sentence cloze when the example contains the word, reveal context/audio, and let the learner choose the FSRS rating. |
| 7 | Content debt | Done | The 41 legacy Spanish A1/A2 INTRO forms are in the cumulative scope lists (A1 803 / A2 2,353 / B1 2,974 / B2 4,504 entries), so `introOutOfScope` is 0. Japanese QA validates N5/N4/N3/N2 scope, readings, kanji, examples and passages. Two dialect-leak words in the B2 set were replaced (`computador` → `tesis`, `frutilla` → `campeonato`) with fresh Tatoeba examples/audio. Japanese readings/transcriptions remain automated, not human-reviewed. |
| 8 | Audio/distribution | Decided | Keep the app fully offline and bundled at 24 kbps mono Opus. Audio assets remain **20,420 clips / 140,341,292 bytes (~133.8 MiB)**, manifest **20,025 rows**, including 2,607 shared Japanese example clips for 3,300 examples; Phase 4 adds no audio. At v1.15.2 the signed APK is **146,817,115 bytes (~140.0 MiB)**, under the 145 MiB gate and ~150 MB soft cap, recorded in `docs/audio-budget.md`. |
| 9 | F-Droid | Submitted, closed on policy; appeal or resubmit after 2027-03-15 | Fixed the recipe to use `gradle: yes`/`gradleprops` because fdroidserver removes project `gradlew` scripts; `fdroid readmeta`, `fdroid rewritemeta` and `fdroid lint` pass against current F-Droid category config. MR [!62695](https://gitlab.com/fdroid/fdroiddata/-/merge_requests/62695) was opened 2026-12-17 and closed the same day by maintainer linsui: the app does not yet meet the six-month public-maintenance policy (source first appeared 2026-09-15, threshold 2027-03-15). The live Inclusion Policy still lists exceptions: proven to have some users, author maintains other F-Droid apps, or event-only app. Current evidence for the users exception: 17 tagged releases, 187 APK downloads, 5 GitHub stars, 172 commits since 2026-09-15; no issue reports or forks yet. The policy offers an appeal to team@f-droid.org; otherwise reopen the MR or resubmit the same `com.openlingo.app` branch after 2027-03-15 (keep the fork and branch). |
| 10 | User-review loop | Done | Wrong-answer panel gains “Report a content issue”; Settings has a general report button; both open a prefilled GitHub issue URL (no network call from the app) with course, challenge ID, prompt, learner answer, shown answer and example. Added `.github/ISSUE_TEMPLATE/content_issue.md` and `ContentIssueReporterTest`. A report is reproduced against its ID, fixed with automated gates, and recorded in the changelog. |

## F-Droid readiness check (16 December 2026)

- Source repository: public; MIT application license, a version tag for every published release, and fastlane metadata are present. Third-party curriculum data/audio attribution is recorded in `NOTICE`.
- Build recipe: standard F-Droid Gradle method (the F-Droid scanner removes project `gradlew` scripts); `gradle: yes`, `gradleprops: allowDebugSigning`, output path and source commit are specified. The updated 1.10.1 recipe passed `fdroid readmeta` and `fdroid lint` against the current F-Droid category configuration. The actual isolated build still must pass F-Droid CI after submission; it was not simulated locally.
- Metadata: title, short/full description, privacy URL, icon, feature graphic, screenshots and current changelog exist; short description is under 80 characters and changelogs are being kept under 500.
- Policy risk: Android source first appeared publicly on 2026-09-15, less than six months ago. F-Droid's inclusion policy asks for six months of public development unless the app has demonstrable users or maintainers grant an exception. Current GitHub download counts are not unique-user proof.
- At the time of that audit no F-Droid merge request had been submitted. MR [!62695](https://gitlab.com/fdroid/fdroiddata/-/merge_requests/62695) was later opened and closed the same day under the six-month public-maintenance policy (see row 9); resubmit on/after 2027-03-15. Phase 5 intentionally stopped short of resubmission; recipe is at 1.15.1 / code 31 and `fdroid readmeta`/`lint` return 0.

## Release gate update

Release when automated gates pass, the APK is signed and installs over the previous version, and any user-reported language issues are either fixed or listed in known issues. Store copy must state that content is original/AI-generated or appropriately Tatoeba/Kaikki/JMdict-attributed and has not been native-speaker audited.

## Speaking scoring decision (Phase 4, 2026-12-17)

**Decision: do not build speech-recognition scoring; ship the shared self-assessment rubric.**
The rubric is `SpeakingPractice.rubric` (words understood, rhythm and endings, meaning kept), shown in Speaking practice and in the level speaking section.

Spike findings:

- **Android `SpeechRecognizer`** is a device-provided service, not a bundled engine. On the verification emulator (`emulator-5556`, Android 16) `cmd package query-services -a android.speech.RecognitionService` reports only Android System Intelligence's `AiAiSpeechRecognitionService`; offline availability, language support and accuracy vary by OEM/device and cannot be relied on offline. The app has **no `INTERNET` permission**, so any recognizer path that calls a cloud service fails by design. Adding a recognizer would also require an explicit permission/privacy review without a guaranteed offline result.
- **Bundled model** (for example Vosk/Whisper): Spanish and Japanese acoustic models plus native runtime libraries add tens of megabytes. The v1.15.2 APK is 146,817,115 bytes (~140.0 MiB), only **~5.0 MiB** below the 145 MiB gate and close to the ~150 MB soft cap; a bundled model would breach the budget. There is no `INTERNET` download path to fetch one later.
- **What ships instead:** the existing offline Listen → Record → Stop → Play my recording shadowing flow, plus the visible three-point self-check rubric. Copy says speaking is self-assessed and never claims automatic pronunciation scoring. No permissions, manifest entries or `PRIVACY.md` claims changed.

Revisit only if the size budget changes substantially or a genuinely offline, device-independent recognizer can be shipped without violating the no-`INTERNET` privacy contract.


## Final hardening & known issues (2026-12-18)

Phase 5 audit/review report: `docs/audit-final-2026-12-18.md`; follow-up 9-finding remediation in `docs/remediation-2026-12-18.md`. Fixed in v1.15.1: manifest/privacy permission mismatch (stripped Media3 `WAKE_LOCK`; documented the five app permissions plus AndroidX's app-local signature permission), reset-dialog copy, microphone teardown on speaking-prompt navigation, rubric shown in the level speaking step, Spanish QA made a failing CI gate, and the flaky N+1 test helper batched. Fixed in v1.15.2: review-card/dictionary glossary, backup bounds, placement INTRO XP, empty-section rendering writes, widget refresh, reminder-permission tests, F16 `MainViewModel` split, shared mock/exam section components, and website N5–N2 copy. Remaining known: ~1.4 MiB Spanish duplicate example clips, 29 embedding-triage question flags for manual review, Kokoro G2P test local-only, physical-device + full spoken TalkBack pass, and F-Droid resubmission after 2027-03-15.
