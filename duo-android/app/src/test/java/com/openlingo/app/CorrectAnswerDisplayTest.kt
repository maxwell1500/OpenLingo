package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.ui.correctAnswerForDisplay
import org.junit.Assert.assertEquals
import org.junit.Test

class CorrectAnswerDisplayTest {

    private fun challenge(type: ChallengeType, accepted: String? = null) = ChallengeEntity(
        id = 1,
        lessonId = 1,
        type = type,
        question = "Prompt",
        orderIndex = 0,
        acceptedAnswers = accepted,
    )

    @Test
    fun `uses graded answer when present and falls back to correct choices`() {
        val options = listOf(
            ChallengeOptionEntity(1, 1, "right", correct = true),
            ChallengeOptionEntity(2, 1, "wrong", correct = false),
        )
        assertEquals("right", correctAnswerForDisplay("right", challenge(ChallengeType.SELECT), options))
        assertEquals("right", correctAnswerForDisplay("", challenge(ChallengeType.SELECT), options))
    }

    @Test
    fun `word bank fallback assembles all correct tiles in option order`() {
        val options = listOf(
            ChallengeOptionEntity(4, 1, "casa", correct = true),
            ChallengeOptionEntity(2, 1, "Mi", correct = true),
            ChallengeOptionEntity(3, 1, "es", correct = true),
            ChallengeOptionEntity(5, 1, "perro", correct = false),
        )
        assertEquals("Mi es casa", correctAnswerForDisplay("", challenge(ChallengeType.WORD_BANK), options))
    }

    @Test
    fun `fill blank fallback uses accepted primary form when option text is absent`() {
        assertEquals(
            "comió",
            correctAnswerForDisplay("", challenge(ChallengeType.FILL_BLANK, "comió|comio"), emptyList()),
        )
    }

    @Test
    fun `empty corrupted answer gets explicit reportable fallback`() {
        assertEquals(
            "Answer unavailable — please report this question.",
            correctAnswerForDisplay("", challenge(ChallengeType.SELECT), emptyList()),
        )
    }
}
