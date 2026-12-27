package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.dictionary.DictionaryIndex
import com.openlingo.app.ui.ListeningPractice
import com.openlingo.app.ui.UnitWord
import com.openlingo.app.ui.WritingGrade
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ListeningPracticeTest {

    private val dictionary = DictionaryIndex.build(
        listOf(
            ChallengeEntity(1, 10, ChallengeType.INTRO, "house", orderIndex = 0),
            ChallengeEntity(2, 10, ChallengeType.INTRO, "cat", orderIndex = 1),
        ),
        listOf(
            ChallengeOptionEntity(11, 1, "casa", correct = true),
            ChallengeOptionEntity(12, 2, "gato", correct = true),
        ),
        emptyList(),
    )

    @Test
    fun `dictation prefers the example sentence and its clip`() {
        val prompts = ListeningPractice.prompts(
            listOf(
                UnitWord(
                    term = "casa",
                    audioSrc = "asset:///audio/es/vocab_casa.ogg",
                    exampleSentence = "Mi casa es pequeña.",
                    exampleAudioSrc = "asset:///audio/es/example_casa.ogg",
                    lessonTitle = "L1",
                ),
            ),
            dictionary,
        )
        assertEquals(1, prompts.size)
        assertEquals("Mi casa es pequeña.", prompts.single().sentence)
        assertEquals("asset:///audio/es/example_casa.ogg", prompts.single().audioSrc)
        assertEquals("house", prompts.single().translation)
    }

    @Test
    fun `dictation falls back to the headword and its word clip`() {
        val prompts = ListeningPractice.prompts(
            listOf(UnitWord(term = "gato", audioSrc = "asset:///audio/es/vocab_gato.ogg", lessonTitle = "L1")),
            dictionary,
        )
        assertEquals(1, prompts.size)
        assertEquals("gato", prompts.single().sentence)
        assertEquals("asset:///audio/es/vocab_gato.ogg", prompts.single().audioSrc)
    }

    @Test
    fun `dictation tolerates case punctuation and accents but rejects wrong words`() {
        val prompt = ListeningPractice.prompts(
            listOf(
                UnitWord(
                    term = "casa",
                    exampleSentence = "Mi casa es pequeña.",
                    lessonTitle = "L1",
                ),
            ),
            dictionary,
        ).single()
        assertEquals(WritingGrade.CORRECT, ListeningPractice.grade(prompt, "mi casa es pequena"))
        assertEquals(WritingGrade.CORRECT, ListeningPractice.grade(prompt, "MI CASA ES PEQUEÑA!"))
        assertEquals(WritingGrade.WRONG, ListeningPractice.grade(prompt, "mi casa es grande"))
        assertEquals(WritingGrade.EMPTY, ListeningPractice.grade(prompt, "   "))
    }

    @Test
    fun `dictation with example sentence and no example audio does not fall back to word clip`() {
        val prompt = ListeningPractice.prompts(
            listOf(
                UnitWord(
                    term = "casa",
                    audioSrc = "asset:///audio/es/vocab_casa.ogg",
                    exampleSentence = "Mi casa es pequeña.",
                    exampleAudioSrc = null,
                    lessonTitle = "L1",
                ),
            ),
            dictionary,
        ).single()
        assertEquals("Mi casa es pequeña.", prompt.sentence)
        assertNull(
            "missing exampleAudioSrc must stay null instead of playing the single-word clip",
            prompt.audioSrc,
        )
    }
}
