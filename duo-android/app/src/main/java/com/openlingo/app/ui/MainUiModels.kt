package com.openlingo.app.ui

import com.openlingo.app.data.repository.ChallengeWithOptions

sealed interface MainTab {
    data object Learn : MainTab
    data object Characters : MainTab
    data object Practice : MainTab
    data object Profile : MainTab
}

sealed interface ActiveScreen {
    data object LessonMap : ActiveScreen
    data class Exercise(
        val lessonId: Int,
        val challengeIndex: Int,
        val totalChallenges: Int,
        val currentChallenge: ChallengeWithOptions,
        val selectedOptionId: Int? = null,
        val selectedWordTileIds: List<Int> = emptyList(),
        val selectedPairFirstId: Int? = null,
        val matchedPairIds: Set<Int> = emptySet(),
        /** Number of wrong pairs tapped on the current MATCH_PAIRS board. */
        val pairMissCount: Int = 0,
        /** One wrong pair is enough to book the miss; later fumbles only clear the selection. */
        val pairMissCharged: Boolean = false,
        val pairMissHint: String? = null,
        val feedback: FeedbackState? = null,
        /** Free text typed by the learner on a FILL_BLANK challenge. */
        val typedAnswer: String = "",
        /** True during checkpoint or placement runs (disables pre-check hints/lookup). */
        val isAssessment: Boolean = false,
        /** True during the end-of-lesson retry pass over missed questions. */
        val isReviewingMistakes: Boolean = false,
    ) : ActiveScreen
    data class CharacterDrawing(
        val character: com.openlingo.app.data.local.character.JapaneseCharacter,
        val completedStrokes: Int = 0,
        val isCompleted: Boolean = false,
        /** Completed full tracings toward mastery (persisted via CharacterMasteryEntity.attempts). */
        val completedReps: Int = 0,
        val requiredReps: Int = REQUIRED_CHARACTER_TRACES,
        /** True when practicing from memory without guide (e.g., Memory Run). */
        val forceMemoryMode: Boolean = false,
        /** Temporarily reveals the guide on the current character when stuck in MEMORY mode. */
        val peekGuide: Boolean = false,
        /** Remaining characters in a multi-character Memory Run queue. */
        val queue: List<com.openlingo.app.data.local.character.JapaneseCharacter> = emptyList(),
        val queueIndex: Int = 0,
        val queueTotal: Int = 0,
    ) : ActiveScreen
    data class LessonComplete(val lessonId: Int, val pointsGained: Int, val perfectBonus: Int = 0) : ActiveScreen
    /** WI-12: the browse-and-listen vocabulary list for one unit. */
    data class UnitVocabulary(val unitId: Int) : ActiveScreen
    /**
     * The generated conjugation drill for one unit. A study surface, not a lesson: it
     * is opened from the unit header beside the vocabulary list and closed back to the
     * lesson map the same way.
     */
    data class GrammarDrills(val unitId: Int) : ActiveScreen
    data object SpeakingPractice : ActiveScreen
    data object WritingPractice : ActiveScreen
    data object ListeningPractice : ActiveScreen
    data object DialoguePractice : ActiveScreen
    data object SkillCheck : ActiveScreen
    data object LevelSkillCheck : ActiveScreen
    data class CheckpointResult(
        val level: String,
        val correct: Int,
        val total: Int,
        /**
         * Whether the run cleared the bar the unlock uses: 80/50 for a placement
         * ([placementOutcome]), 70% for a level checkpoint. The screen reads this
         * instead of re-deriving a threshold, so it cannot disagree with the unlock.
         */
        val passed: Boolean,
        /**
         * The tier a placement run earned, named the way the unlock grants it
         * ("A2", "mid-A1", "A1", "N4", "mid-N5", "N5"). Null for a level
         * checkpoint, which grants no tier.
         */
        val tierLabel: String? = null,
    ) : ActiveScreen
    data object Settings : ActiveScreen
}

/** A placement run's earned tier: the label the result screen shows and the units the unlock completes. */
internal data class PlacementOutcome(val label: String, val units: List<Int>) {
    /** True when the score earned a tier at all (50% or better). */
    val passed: Boolean get() = units.isNotEmpty()
}

sealed interface FeedbackState {
    data class Correct(val pointsGained: Int, val combo: Int = 0, val streakRepaired: Boolean = false) : FeedbackState
    /**
     * [ruleText] is carried for challenges that teach a rule (FILL_BLANK above
     * all): the learner sees *why* the answer was wrong at the moment they got
     * it wrong, not after a re-read of the unit.
     *
     * [hint] (WI-09) is the error-specific half of that, derived from the
     * option the learner actually picked: which rule *their* answer broke, not
     * just which rule the challenge teaches. Null when the picked option
     * carries no errorTag, in which case [ruleText] alone explains the miss.
     */
    data class Incorrect(
        val correctAnswer: String,
        val ruleText: String? = null,
        val hint: String? = null,
    ) : FeedbackState
    /** An ungraded INTRO card: CONTINUE with no success banner or XP count. */
    data object Intro : FeedbackState
}
