package com.openlingo.app.ui.screens

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RomajiSuppressionTest {
    private fun challenge(
        type: ChallengeType = ChallengeType.SELECT,
        question: String = "Which word means 'I'?",
    ) = ChallengeEntity(id = 1, lessonId = 1, type = type, question = question, orderIndex = 0)

    private fun opt(id: Int, text: String, romaji: String?, correct: Boolean = false) =
        ChallengeOptionEntity(id = id, challengeId = 1, text = text, romaji = romaji, correct = correct)

    @Test
    fun `suppresses romaji on mixed kanji and pure-kana options before check`() {
        val opts = listOf(
            opt(1, "私", "watashi", correct = true),
            opt(2, "あなた", "anata"),
            opt(3, "かれ", "kare"),
        )
        assertTrue(shouldSuppressOptionRomaji(challenge(), opts, isChecked = false))
    }

    @Test
    fun `suppresses romaji on kanji identification questions`() {
        val opts = listOf(
            opt(1, "一", "ichi", correct = true),
            opt(2, "二", "ni"),
            opt(3, "三", "san"),
        )
        assertTrue(
            shouldSuppressOptionRomaji(
                challenge(question = "Which kanji is 'One (1)'?"),
                opts,
                isChecked = false,
            ),
        )
    }

    @Test
    fun `shows romaji after answer is checked or on INTRO cards`() {
        val opts = listOf(opt(1, "あ", "a", correct = true))
        assertFalse(shouldSuppressOptionRomaji(challenge(question = "Which kana is 'a'?"), opts, isChecked = true))
        assertFalse(shouldSuppressOptionRomaji(challenge(type = ChallengeType.INTRO, question = "a"), opts, isChecked = false))
    }

    @Test
    fun `suppresses romaji on LISTEN and MATCH_PAIRS`() {
        val opts = listOf(opt(1, "本", "hon", correct = true))
        assertTrue(shouldSuppressOptionRomaji(challenge(type = ChallengeType.LISTEN, question = "Tap what you hear"), opts, isChecked = false))
        assertTrue(shouldSuppressOptionRomaji(challenge(type = ChallengeType.MATCH_PAIRS, question = "Match"), opts, isChecked = false))
    }
}
