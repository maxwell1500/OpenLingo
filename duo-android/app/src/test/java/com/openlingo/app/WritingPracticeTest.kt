package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.dictionary.DictionaryIndex
import com.openlingo.app.ui.UnitWord
import com.openlingo.app.ui.WritingGrade
import com.openlingo.app.ui.WritingPractice
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WritingPracticeTest {

    private val dictionary = DictionaryIndex.build(
        listOf(
            ChallengeEntity(1, 10, ChallengeType.INTRO, "sun", orderIndex = 0),
            ChallengeEntity(2, 10, ChallengeType.INTRO, "eyeglasses", orderIndex = 1),
            ChallengeEntity(3, 10, ChallengeType.INTRO, "school", orderIndex = 2),
        ),
        listOf(
            ChallengeOptionEntity(11, 1, "el sol", correct = true),
            ChallengeOptionEntity(12, 2, "las gafas", correct = true),
            ChallengeOptionEntity(13, 3, "学校", romaji = "がっこう", correct = true),
        ),
        emptyList(),
    )

    @Test
    fun `accepted forms tolerate articles accents case and punctuation`() {
        val forms = WritingPractice.acceptedForms("el sol")
        assertTrue("sol" in forms)
        assertTrue("el sol" in forms)
        val prompt = WritingPractice.prompts(
            listOf(UnitWord(term = "el sol", lessonTitle = "L1")),
            dictionary,
        ).single()
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(prompt, "SOL!"))
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(prompt, " el  sol "))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(prompt, "luna"))
        assertEquals(WritingGrade.EMPTY, WritingPractice.grade(prompt, "   "))
    }

    @Test
    fun `japanese terms accept the reading as an alternative`() {
        val prompt = WritingPractice.prompts(
            listOf(UnitWord(term = "学校", romaji = "がっこう", lessonTitle = "L1")),
            dictionary,
        ).single()
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(prompt, "学校"))
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(prompt, "がっこう"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(prompt, "がっこ"))
        // Japanese dakuten is part of the word, not an accent to forgive.
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(prompt, "かっこう"))
    }

    @Test
    fun `prompts carry gloss and audio and skip words without a gloss`() {
        val prompts = WritingPractice.prompts(
            listOf(
                UnitWord(
                    term = "el sol",
                    audioSrc = "asset:///audio/es/vocab_sol.ogg",
                    lessonTitle = "L1",
                ),
                UnitWord(term = "desconocido", lessonTitle = "L1"),
            ),
            dictionary,
        )
        assertEquals(1, prompts.size)
        assertEquals("sun", prompts.single().gloss)
        assertEquals("asset:///audio/es/vocab_sol.ogg", prompts.single().audioSrc)
    }
}
