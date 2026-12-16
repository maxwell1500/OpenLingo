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
| 2 | Device/emulator verification | Partial | Android 16 emulator smoke on the 1.9.0 APK verified Extra Practice grouping, dialogue lines, wrong-answer green answer + Report button opening Chrome, microphone permission, and Record→Stop→Play my recording; the Settings Report button uses the same `ContentIssueReporter` URL builder (unit-tested), and skills-check scoring is covered by unit tests. A physical device and real TalkBack pass still need a manual pass and stay listed here. |
| 3 | Correct-answer feedback | Done | Answer is shown in a high-contrast green pill; correct option green, chosen wrong option red; typed/word-bank fallbacks covered by `CorrectAnswerDisplayTest` and the emulator. |
| 4 | Content depth | Partial | Added **2,022 attributed Japanese example sentences with bundled audio** (N5 748, N4 934, N3 340), attached to Japanese INTRO cards and used by speaking/listening/writing/FSRS context. Spanish B2 and Japanese N3 remain foundation bands: full ~4–5k B2 Spanish / ~3k N3 Japanese lemma expansion and more passages are still open. |
| 5 | Listening/speaking assessment | Partial | Level checks now sample up to 6 listening/writing prompts and 9 reading prompts, the timed mock has per-band countdown limits, and speaking is still offline self-shadowed/self-assessed. Speech-recognition scoring and full official-style papers are not claimed. |
| 6 | FSRS productivity | Done | Reviews now require typed target recall (accent/article/Japanese-reading tolerant), show a sentence cloze when the example contains the word, reveal context/audio, and let the learner choose the FSRS rating. |
| 7 | Content debt | Done | The 41 legacy Spanish A1/A2 INTRO forms were added to the cumulative scope lists (A1 803 / A2 2,353 / B1 2,974 entries), so `introOutOfScope` is 0; Japanese QA validates N5/N4/N3 scope, readings, kanji and passages. Japanese readings/transcriptions remain automated, not human-reviewed. |
| 8 | Audio/distribution | Decided | Keep the app fully offline and bundled. Audio assets are **120,304,651 bytes (~114.7 MiB)**, 14,618 clips, manifest 14,223 rows; Japanese examples add 2,022 clips at 24 kbps Opus. The signed 1.9.0 APK is **125,366,021 bytes (~119.6 MiB)**. Revisit bitrate/tiering if the APK exceeds ~150 MB; see `docs/audio-budget.md`. |
| 9 | F-Droid | Blocked | Recipe is updated to the current version/commit and copies fastlane metadata. Submitting the upstream merge request needs a GitLab account/fork credential that this environment does not have; no MR has been submitted. |
| 10 | User-review loop | Done | Wrong-answer panel gains “Report a content issue”; Settings has a general report button; both open a prefilled GitHub issue URL (no network call from the app) with course, challenge ID, prompt, learner answer, shown answer and example. Added `.github/ISSUE_TEMPLATE/content_issue.md` and `ContentIssueReporterTest`. A report is reproduced against its ID, fixed with automated gates, and recorded in the changelog. |

## Release gate update

Release when automated gates pass, the APK is signed and installs over the previous version, and any user-reported language issues are either fixed or listed in known issues. Store copy must state that content is original/AI-generated or Tatoeba/JMdict-attributed as applicable and has not been native-speaker audited.
