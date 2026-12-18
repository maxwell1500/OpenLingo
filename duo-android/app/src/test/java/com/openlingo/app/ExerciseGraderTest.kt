package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.data.repository.ChallengeWithOptions
import com.openlingo.app.ui.ActiveScreen
import com.openlingo.app.ui.ExerciseGrader
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExerciseGraderTest {

    private fun active(
        challenge: ChallengeEntity,
        options: List<ChallengeOptionEntity>,
        selectedOptionId: Int? = null,
        typedAnswer: String = "",
        selectedWordTileIds: List<Int> = emptyList(),
    ) = ActiveScreen.Exercise(
        lessonId = 10,
        challengeIndex = 0,
        totalChallenges = 1,
        currentChallenge = ChallengeWithOptions(challenge, options, isCompleted = false),
        selectedOptionId = selectedOptionId,
        typedAnswer = typedAnswer,
        selectedWordTileIds = selectedWordTileIds,
    )

    private fun select(correctAnswer: String = "casa") = ChallengeEntity(
        id = 10,
        lessonId = 10,
        type = ChallengeType.SELECT,
        question = "Which word means 'house'?",
        orderIndex = 0,
    )

    @Test
    fun `select grades the chosen option and returns the correct answer`() {
        val options = listOf(
            ChallengeOptionEntity(1, 10, "casa", correct = true),
            ChallengeOptionEntity(2, 10, "perro", correct = false),
        )
        val right = ExerciseGrader.grade(active(select(), options, selectedOptionId = 1))
        assertNotNull(right)
        assertTrue(right!!.isCorrect)
        assertEquals("casa", right.correctSolution)
        assertNull(right.hint)

        val wrong = ExerciseGrader.grade(active(select(), options, selectedOptionId = 2))
        assertNotNull(wrong)
        assertFalse(wrong!!.isCorrect)
        assertEquals("casa", wrong.correctSolution)
        assertNull("no selection yet has nothing to grade", ExerciseGrader.grade(active(select(), options)))
    }

    @Test
    fun `fill blank forgives a missing accent and rejects a wrong form`() {
        val challenge = ChallengeEntity(
            id = 11,
            lessonId = 10,
            type = ChallengeType.FILL_BLANK,
            question = "La casa ___ pequeña.",
            acceptedAnswers = "está|esta",
            orderIndex = 0,
        )
        val options = listOf(ChallengeOptionEntity(3, 11, "está", correct = true))
        val ok = ExerciseGrader.grade(active(challenge, options, typedAnswer = "esta"))
        assertTrue(ok!!.isCorrect)
        val wrong = ExerciseGrader.grade(active(challenge, options, typedAnswer = "están"))
        assertFalse(wrong!!.isCorrect)
        assertNull("blank input returns no attempt", ExerciseGrader.grade(active(challenge, options, typedAnswer = "  ")))
    }

    @Test
    fun `word bank joins selected tiles in order and rejects an incomplete sentence`() {
        val challenge = ChallengeEntity(
            id = 12,
            lessonId = 10,
            type = ChallengeType.WORD_BANK,
            question = "Assemble: 'The cat sleeps'",
            orderIndex = 0,
        )
        val options = listOf(
            ChallengeOptionEntity(4, 12, "El", correct = true),
            ChallengeOptionEntity(5, 12, "gato", correct = true),
            ChallengeOptionEntity(6, 12, "duerme", correct = true),
            ChallengeOptionEntity(7, 12, "casa", correct = false),
        )
        assertNull("no tiles returns no attempt", ExerciseGrader.grade(active(challenge, options)))
        val ok = ExerciseGrader.grade(active(challenge, options, selectedWordTileIds = listOf(4, 5, 6)))
        assertTrue(ok!!.isCorrect)
        assertEquals("El gato duerme", ok.correctSolution)
        val wrong = ExerciseGrader.grade(active(challenge, options, selectedWordTileIds = listOf(4, 5)))
        assertFalse(wrong!!.isCorrect)
        assertEquals("El gato duerme", wrong.correctSolution)
    }
}
