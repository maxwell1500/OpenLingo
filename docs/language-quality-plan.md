# Language quality and release plan (no native-speaker audit)

## Decision

We will **never require a native-speaker audit**. Language quality is validated by automated gates plus periodic review of real user feedback, and content is corrected when reports or reviews show an error. Native review may happen organically through user reviews, but it is not a release gate and no release claim will say content was native-reviewed.

## Gates that replace a native audit

1. `CurriculumCensusTest` — scope, passages, kanji and level targets.
2. `CurriculumStructureTest`, `CurriculumGrammarTest`, `CurriculumAudioTest`, `DictionaryIndexTest` — IDs, grammar constraints, manifest hashes, audio coverage, lookup.
3. `check_spanish_content.py` — LanguageTool, spaCy scope coverage, embedding triage over passages/grammar.
4. `check_japanese_content.py` — scope, readings, kanji scope and passage shapes.
5. `test_g2p_fixes.py` — Spanish/Japanese pronunciation rules.
6. Real-user feedback queue — every report filed against a content ID; correction verified by the relevant automated checks and released in the next patch.

## Residual work, in order

1. **Store copy accuracy** — correct stale dictionary counts, exercise-type count, heart/heart-refill claims, and add the no-native-audit/automated-validation statement. Keep "foundation" labels for B2/N3.
2. **Device/emulator verification** — smoke the new flows on an emulated/real device: microphone permission/record/playback, dialogue playback, skills-check scoring, and the Lesson Map supplementary section.
3. **Correct-answer feedback** — show the actual correct answer clearly on a wrong response, including typed and word-bank answers. (Implemented with fallbacks; verify on device.)
4. **Content depth** — expand Spanish B2 and Japanese N3 from foundation bands toward full target corpora; add Japanese example sentences.
5. **Listening/speaking assessment** — longer listening sets, official-style timed exam simulations, and optional on-device pronunciation feedback (self-assessment remains available offline).
6. **FSRS productivity** — schedule contextual/sentence cloze and typed production reviews, not only meaning-first recall.
7. **Content debt** — clean up the 41 legacy Spanish INTRO forms; review automated Japanese readings/kanji conversions with the Japanese QA script.
8. **Audio/distribution** — decide on the ~104 MB offline APK: accept, reduce bitrate/coverage, or document the size trade-off.
9. **F-Droid** — recipe is at the current version; submit the update MR and verify the build.
10. **User-review loop** — collect language/audio/content reports, reproduce against the item's ID, fix, and record the change in the changelog; no native-review milestone.

## Release gate update

Release when automated gates pass, the APK is signed and installs over the previous version, and any user-reported language issues are either fixed or listed in known issues. Store copy must state that content is original/AI-generated or Tatoeba/JMdict-attributed as applicable and has not been native-speaker audited.
