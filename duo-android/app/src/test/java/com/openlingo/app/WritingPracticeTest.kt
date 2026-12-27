package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.dictionary.DictionaryIndex
import com.openlingo.app.ui.UnitWord
import com.openlingo.app.ui.WritingGrade
import com.openlingo.app.ui.WritingPractice
import com.openlingo.app.ui.WritingPrompt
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

    @Test
    fun `prompts carry their level and unit and can be filtered`() {
        val prompts = WritingPractice.prompts(
            listOf(
                UnitWord(
                    term = "el sol",
                    level = "A1",
                    unitId = 10,
                    unitTitle = "Unit 1: Basics",
                    lessonTitle = "Lesson 1: Greetings",
                ),
                UnitWord(
                    term = "las gafas",
                    level = "B1",
                    unitId = 30,
                    unitTitle = "Unit 2: Stories",
                    lessonTitle = "Lesson 2: Glasses",
                ),
            ),
            dictionary,
        )
        assertEquals(2, prompts.size)
        assertEquals("A1", prompts[0].level)
        assertEquals("Unit 1: Basics", prompts[0].unitTitle)
        assertEquals("Lesson 1: Greetings", prompts[0].lessonTitle)
        assertEquals(listOf("el sol"), WritingPractice.filterPrompts(prompts, "A1", null).map { it.term })
        assertEquals(listOf("las gafas"), WritingPractice.filterPrompts(prompts, "B1", "Unit 2: Stories").map { it.term })
        assertTrue(WritingPractice.filterPrompts(prompts, null, "Unit missing").isEmpty())
    }

    @Test
    fun `leading article on the input is tolerated only when gender and number agree`() {
        val prompt = WritingPractice.prompts(
            listOf(UnitWord(term = "el sol", lessonTitle = "L1")),
            dictionary,
        ).single()
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(prompt, "sol"))
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(prompt, "el sol"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(prompt, "un sol"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(prompt, "la sol"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(prompt, "una sol"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(prompt, "los sol"))
    }

    @Test
    fun `wrong gender or number spanish articles are graded wrong while bare and exact pass`() {
        val libro = WritingPrompt(
            term = "el libro",
            gloss = "book",
            audioSrc = null,
            accepted = WritingPractice.acceptedForms("el libro"),
        )
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(libro, "libro"))
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(libro, "el libro"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(libro, "la libro"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(libro, "una libro"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(libro, "los libro"))

        val casa = WritingPrompt(
            term = "la casa",
            gloss = "house",
            audioSrc = null,
            accepted = WritingPractice.acceptedForms("la casa"),
        )
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(casa, "casa"))
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(casa, "la casa"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(casa, "el casa"))
    }

    @Test
    fun `wrong answers get a specific hint`() {
        val sun = WritingPractice.prompts(
            listOf(UnitWord(term = "el sol", lessonTitle = "L1")),
            dictionary,
        ).single()
        val english = WritingPractice.evaluate(sun, "sun")
        assertEquals(WritingGrade.WRONG, english.grade)
        assertTrue(english.hint.orEmpty().contains("English meaning"))
        val ending = WritingPractice.evaluate(sun, "so")
        assertTrue(ending.hint.orEmpty().contains("Almost"))
        val close = WritingPractice.evaluate(sun, "sox")
        assertTrue(close.hint.orEmpty().contains("Very close"))

        val japanese = WritingPrompt(
            term = "学校",
            gloss = "school",
            audioSrc = null,
            accepted = WritingPractice.acceptedForms("学校", "がっこう"),
        )
        val dakuten = WritingPractice.evaluate(japanese, "かっこう")
        assertEquals(WritingGrade.WRONG, dakuten.grade)
        assertTrue(dakuten.hint.orEmpty().contains("dakuten"))
        val kanaHint = WritingPractice.evaluate(japanese, "がっこ")
        assertTrue(kanaHint.hint.orEmpty().contains("Almost"))
        val latinHint = WritingPractice.evaluate(japanese, "gakkou")
        assertTrue(latinHint.hint.orEmpty().contains("English meaning") || latinHint.hint.orEmpty().contains("Japanese"))
    }

    @Test
    fun `japanese punctuation and full-width spaces normalize while choonpu stays distinct`() {
        val sentence = WritingPrompt(
            term = "「これは、ペンですか？」",
            gloss = "Is this a pen?",
            audioSrc = null,
            accepted = WritingPractice.acceptedForms("「これは、ペンですか？」"),
        )
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(sentence, "これは、ペンですか?"))
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(sentence, "これはペンですか"))

        val spaced = WritingPrompt(
            term = "これは ペンです",
            gloss = "This is a pen",
            audioSrc = null,
            accepted = WritingPractice.acceptedForms("これは ペンです"),
        )
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(spaced, "これは\u3000ペンです。"))

        val coffee = WritingPrompt(
            term = "コーヒー",
            gloss = "coffee",
            audioSrc = null,
            accepted = WritingPractice.acceptedForms("コーヒー"),
        )
        assertEquals(WritingGrade.CORRECT, WritingPractice.grade(coffee, "コーヒー。"))
        assertEquals(WritingGrade.WRONG, WritingPractice.grade(coffee, "コヒ"))
    }
}
