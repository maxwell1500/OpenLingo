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
| 2 | Device/emulator verification | Partial | Android 16 emulator smoke on the 1.9.0 APK verified Extra Practice grouping, dialogue lines, wrong-answer green answer + Report button opening Chrome, microphone permission, and Record→Stop→Play my recording; the Settings Report button uses the same `ContentIssueReporter` URL builder (unit-tested), and skills-check scoring is covered by unit tests. The 1.10.0 APK installed and launched on the same emulator. A physical device and real TalkBack pass still need a manual pass and stay listed here. |
| 3 | Correct-answer feedback | Done | Answer is shown in a high-contrast green pill; correct option green, chosen wrong option red; typed/word-bank fallbacks covered by `CorrectAnswerDisplayTest` and the emulator. |
| 4 | Content depth | Done for current targets | **Spanish B2 extension:** +400 lemmas and 4 passages → 3,373 / 3,350 taught lemmas and 10 / 10 B2 passages (94 passages per Spanish course). **Japanese N3 extension:** +500 lemmas and 4 passages → 2,812 / 2,800 cumulative lemmas and 12 / 12 passages (N3 kanji scope 723). **Japanese examples:** 2,812 sentences with bundled audio (N5 826 / N4 1,146 / N3 840): 2,733 Tatoeba CC BY 2.0 FR + 79 original OpenLingo-authored; every scope word now has an example and clip. All new word/example/passage clips are in the manifest; the `es_mx` mirror now reuses Castilian clips for unchanged example text and its unreferenced Mexican example clips were pruned. A further stretch to ~4–5k B2 Spanish / N2-level Japanese remains future roadmap, not a current claim. |
| 5 | Listening/speaking assessment | Partial | Level checks now sample up to 6 listening/writing prompts and 9 reading prompts, the timed mock has per-band countdown limits, and speaking is still offline self-shadowed/self-assessed. Speech-recognition scoring and full official-style papers are not claimed. |
| 6 | FSRS productivity | Done | Reviews now require typed target recall (accent/article/Japanese-reading tolerant), show a sentence cloze when the example contains the word, reveal context/audio, and let the learner choose the FSRS rating. |
| 7 | Content debt | Done | The 41 legacy Spanish A1/A2 INTRO forms were added to the cumulative scope lists (A1 803 / A2 2,353 / B1 2,974 entries), so `introOutOfScope` is 0; Japanese QA validates N5/N4/N3 scope, readings, kanji and passages. Japanese readings/transcriptions remain automated, not human-reviewed. |
| 8 | Audio/distribution | Decided | Keep the app fully offline and bundled. Audio assets are **118,061,544 bytes (~112.6 MiB)**, 16,678 clips, manifest 16,283 rows, after the 24 kbps re-encode (v1.11.1); signed APK 123,666,074 bytes (~117.9 MiB), recorded in `docs/audio-budget.md`. The current bundle remains well under the ~150 MB budget. |
| 9 | F-Droid | Submitted, closed on policy; appeal or resubmit after 2027-03-15 | Fixed the recipe to use `gradle: yes`/`gradleprops` because fdroidserver removes project `gradlew` scripts; `fdroid readmeta`, `fdroid rewritemeta` and `fdroid lint` pass against current F-Droid category config. MR [!62695](https://gitlab.com/fdroid/fdroiddata/-/merge_requests/62695) was opened 2026-12-17 and closed the same day by maintainer linsui: the app does not yet meet the six-month public-maintenance policy (source first appeared 2026-09-15, threshold 2027-03-15). The live Inclusion Policy still lists exceptions: proven to have some users, author maintains other F-Droid apps, or event-only app. Current evidence for the users exception: 17 tagged releases, 187 APK downloads, 5 GitHub stars, 172 commits since 2026-09-15; no issue reports or forks yet. The policy offers an appeal to team@f-droid.org; otherwise reopen the MR or resubmit the same `com.openlingo.app` branch after 2027-03-15 (keep the fork and branch). |
| 10 | User-review loop | Done | Wrong-answer panel gains “Report a content issue”; Settings has a general report button; both open a prefilled GitHub issue URL (no network call from the app) with course, challenge ID, prompt, learner answer, shown answer and example. Added `.github/ISSUE_TEMPLATE/content_issue.md` and `ContentIssueReporterTest`. A report is reproduced against its ID, fixed with automated gates, and recorded in the changelog. |

## F-Droid readiness check (16 December 2026)

- Source repository: public; MIT application license, a version tag for every published release, and fastlane metadata are present. Third-party curriculum data/audio attribution is recorded in `NOTICE`.
- Build recipe: standard F-Droid Gradle method (the F-Droid scanner removes project `gradlew` scripts); `gradle: yes`, `gradleprops: allowDebugSigning`, output path and source commit are specified. The updated 1.10.1 recipe passed `fdroid readmeta` and `fdroid lint` against the current F-Droid category configuration. The actual isolated build still must pass F-Droid CI after submission; it was not simulated locally.
- Metadata: title, short/full description, privacy URL, icon, feature graphic, screenshots and current changelog exist; short description is under 80 characters and changelogs are being kept under 500.
- Policy risk: Android source first appeared publicly on 2026-09-15, less than six months ago. F-Droid's inclusion policy asks for six months of public development unless the app has demonstrable users or maintainers grant an exception. Current GitHub download counts are not unique-user proof.
- No F-Droid merge request has been submitted. Public GitHub release assets show 175 downloads across releases as of this audit, but counters are not unique-user evidence. Submission is a human decision; wait until 2027-03-15 or ask F-Droid maintainers whether that evidence qualifies for an exception.

## Release gate update

Release when automated gates pass, the APK is signed and installs over the previous version, and any user-reported language issues are either fixed or listed in known issues. Store copy must state that content is original/AI-generated or appropriately Tatoeba/Kaikki/JMdict-attributed and has not been native-speaker audited.
