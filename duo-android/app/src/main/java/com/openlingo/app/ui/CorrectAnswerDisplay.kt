package com.openlingo.app.ui

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType

/** Resolves a non-empty answer label for incorrect feedback, including typed and tile answers. */
internal fun correctAnswerForDisplay(
    feedbackAnswer: String,
    challenge: ChallengeEntity,
    options: List<ChallengeOptionEntity>,
): String {
    if (feedbackAnswer.isNotBlank()) return feedbackAnswer
    val correct = options.filter { it.correct }.sortedBy { it.id }
    return when (challenge.type) {
        ChallengeType.WORD_BANK -> correct.joinToString(" ") { it.text.trim() }
        ChallengeType.FILL_BLANK -> correct.firstOrNull()?.text?.takeIf { it.isNotBlank() }
            ?: challenge.acceptedAnswers?.split('|')?.firstOrNull().orEmpty()
        else -> correct.map { it.text.trim() }.filter { it.isNotBlank() }.distinct().joinToString(" / ")
    }.ifBlank { "Answer unavailable — please report this question." }
}
