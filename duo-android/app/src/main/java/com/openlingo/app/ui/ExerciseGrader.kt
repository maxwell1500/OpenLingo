package com.openlingo.app.ui

import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.grammar.AnswerGrader
import com.openlingo.app.grammar.ErrorHint

/** One graded attempt at the active exercise, or null when there is nothing to grade yet. */
internal data class GradedAttempt(
    val isCorrect: Boolean,
    val correctSolution: String,
    val hint: String?,
)

/** Pure answer grading split out of MainViewModel so the rules can be tested without a screen. */
internal object ExerciseGrader {
    fun grade(current: ActiveScreen.Exercise): GradedAttempt? {
        val challenge = current.currentChallenge.challenge
        val isCorrect: Boolean
        val correctSolution: String
        val chosenOptions: List<com.openlingo.app.data.local.entities.ChallengeOptionEntity>
        when (challenge.type) {
            ChallengeType.WORD_BANK -> {
                if (current.selectedWordTileIds.isEmpty()) return null
                val correctOptions = current.currentChallenge.options
                    .filter { it.correct }
                    .sortedBy { it.id }
                correctSolution = correctOptions.joinToString(" ") { it.text }
                val chosenSentence = current.selectedWordTileIds.mapNotNull { id ->
                    current.currentChallenge.options.find { it.id == id }?.text
                }.joinToString(" ")
                isCorrect = chosenSentence.trim().equals(correctSolution.trim(), ignoreCase = true)
                chosenOptions = current.selectedWordTileIds.mapNotNull { id ->
                    current.currentChallenge.options.find { it.id == id }
                }
            }
            ChallengeType.FILL_BLANK -> {
                if (current.typedAnswer.isBlank()) return null
                val primary = current.currentChallenge.options.firstOrNull { it.correct }?.text
                val accepted = listOfNotNull(primary) + AnswerGrader.acceptedVariants(challenge.acceptedAnswers)
                correctSolution = primary.orEmpty()
                isCorrect = AnswerGrader.matches(current.typedAnswer, accepted)
                chosenOptions = emptyList()
            }
            else -> {
                val selectedId = current.selectedOptionId ?: return null
                val chosenOption = current.currentChallenge.options.find { it.id == selectedId } ?: return null
                isCorrect = chosenOption.correct
                correctSolution = current.currentChallenge.options.find { it.correct }?.text ?: ""
                chosenOptions = listOf(chosenOption)
            }
        }
        val hint = if (isCorrect) null else errorHint(challenge, correctSolution, chosenOptions, current.typedAnswer)
        return GradedAttempt(isCorrect, correctSolution, hint)
    }

    private fun errorHint(
        challenge: com.openlingo.app.data.local.entities.ChallengeEntity,
        correctSolution: String,
        chosenOptions: List<com.openlingo.app.data.local.entities.ChallengeOptionEntity>,
        typedAnswer: String,
    ): String? {
        if (chosenOptions.isEmpty()) {
            return ErrorHint.forTypedAnswer(typedAnswer, correctSolution, challenge.grammaticalFocus)
        }
        val tagSource = chosenOptions.firstOrNull { !it.errorTag.isNullOrBlank() && it.errorTag != "UNRELATED" }
            ?: chosenOptions.firstOrNull { !it.errorTag.isNullOrBlank() }
        val chosen = tagSource?.text ?: chosenOptions.first().text
        return ErrorHint.forChoice(chosen, correctSolution, tagSource?.errorTag, challenge.grammaticalFocus)
    }
}
