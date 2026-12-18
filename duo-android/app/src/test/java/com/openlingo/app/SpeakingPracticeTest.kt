package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.dictionary.DictionaryIndex
import com.openlingo.app.ui.SpeakingPractice
import com.openlingo.app.ui.UnitWord
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SpeakingPracticeTest {

    private val dictionary = DictionaryIndex.build(
        listOf(
            ChallengeEntity(
                id = 1,
                lessonId = 10,
                type = ChallengeType.INTRO,
                question = "house",
                orderIndex = 0,
            ),
            ChallengeEntity(
                id = 2,
                lessonId = 10,
                type = ChallengeType.INTRO,
                question = "cat",
                orderIndex = 1,
            ),
        ),
        listOf(
            ChallengeOptionEntity(id = 11, challengeId = 1, text = "casa", correct = true),
            ChallengeOptionEntity(id = 12, challengeId = 2, text = "gato", correct = true),
        ),
        emptyList(),
    )

    @Test
    fun `speaking prompts use example sentences with audio and gloss`() {
        val prompts = SpeakingPractice.prompts(
            listOf(
                UnitWord(
                    term = "casa",
                    audioSrc = "asset:///audio/es/vocab_casa.ogg",
                    exampleSentence = "Mi casa es pequeña.",
                    exampleAudioSrc = "asset:///audio/es/example_casa.ogg",
                    lessonTitle = "Lesson 1",
                ),
                UnitWord(
                    term = "gato",
                    audioSrc = "asset:///audio/es/vocab_gato.ogg",
                    lessonTitle = "Lesson 1",
                ),
            ),
            dictionary,
        )
        assertEquals(2, prompts.size)
        assertEquals("Mi casa es pequeña.", prompts[0].sentence)
        assertEquals("asset:///audio/es/example_casa.ogg", prompts[0].audioSrc)
        assertEquals("house", prompts[0].translation)
        assertEquals("gato", prompts[1].sentence)
        assertEquals("asset:///audio/es/vocab_gato.ogg", prompts[1].audioSrc)
        assertEquals("cat", prompts[1].translation)
    }

    @Test
    fun `speaking prompts collapse duplicate sentences and skip blanks`() {
        val prompts = SpeakingPractice.prompts(
            listOf(
                UnitWord(term = "casa", exampleSentence = "Mi casa es pequeña.", lessonTitle = "L1"),
                UnitWord(term = "hogar", exampleSentence = "Mi casa es pequeña.", lessonTitle = "L1"),
                UnitWord(term = "", lessonTitle = "L1"),
            ),
            dictionary,
        )
        assertEquals(1, prompts.size)
        assertEquals("Mi casa es pequeña.", prompts[0].sentence)
        assertTrue(prompts[0].term == "casa")
    }

    @Test
    fun `empty unlocked words produce no speaking prompts`() {
        assertTrue(SpeakingPractice.prompts(emptyList(), dictionary).isEmpty())
        assertNull(dictionary.lookup("casa")?.example)
    }

    @Test
    fun `speaking practice ships an offline self-check rubric`() {
        val rubric = SpeakingPractice.rubric
        assertTrue(rubric.size >= 3)
        assertTrue(rubric.all { it.title.isNotBlank() && it.detail.isNotBlank() })
        assertTrue(rubric.any { it.title.contains("dakuten", ignoreCase = true) || it.detail.contains("particles", ignoreCase = true) })
    }
}
