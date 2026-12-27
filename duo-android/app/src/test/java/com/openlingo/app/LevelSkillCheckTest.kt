package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.dictionary.DictionaryIndex
import com.openlingo.app.ui.DialogueCatalog
import com.openlingo.app.ui.ExamPractice
import com.openlingo.app.ui.LevelSkillCheck
import com.openlingo.app.ui.UnitWord
import com.openlingo.app.ui.WritingGrade
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LevelSkillCheckTest {

    private val dictionary = DictionaryIndex.build(
        listOf(
            ChallengeEntity(1, 10, ChallengeType.INTRO, "house", orderIndex = 0),
            ChallengeEntity(2, 10, ChallengeType.INTRO, "cat", orderIndex = 1),
            ChallengeEntity(3, 10, ChallengeType.INTRO, "sun", orderIndex = 2),
            ChallengeEntity(4, 10, ChallengeType.INTRO, "bread", orderIndex = 3),
        ),
        listOf(
            ChallengeOptionEntity(11, 1, "casa", correct = true),
            ChallengeOptionEntity(12, 2, "gato", correct = true),
            ChallengeOptionEntity(13, 3, "el sol", correct = true),
            ChallengeOptionEntity(14, 4, "pan", correct = true),
        ),
        emptyList(),
    )

    private val words = listOf(
        UnitWord(term = "casa", exampleSentence = "Mi casa es pequeña.", exampleAudioSrc = "asset:///audio/es/example_casa.ogg", lessonTitle = "L1"),
        UnitWord(term = "gato", exampleSentence = "El gato duerme.", exampleAudioSrc = "asset:///audio/es/example_gato.ogg", lessonTitle = "L1"),
        UnitWord(term = "el sol", exampleSentence = "El sol brilla.", exampleAudioSrc = "asset:///audio/es/example_sol.ogg", lessonTitle = "L1"),
        UnitWord(term = "pan", lessonTitle = "L1"),
    )

    @Test
    fun `builder samples reading listening writing and speaking for the band`() {
        val check = LevelSkillCheck.build(words, dictionary, courseId = 1, band = "A1")
        assertEquals("A1", check.band)
        assertTrue(check.reading.isNotEmpty())
        assertTrue(check.listening.isNotEmpty())
        assertTrue(check.writing.isNotEmpty())
        assertTrue(check.speaking.isNotEmpty())
        assertTrue(check.writing.map { it.term }.toSet().size == check.writing.size)
        assertTrue(check.listening.all { it.sentence != it.term })
        assertTrue(check.speaking.all { it.sentence.isNotBlank() })
    }

    @Test
    fun `a brand-new learner has reading questions but empty typed and speaking sections`() {
        val check = LevelSkillCheck.build(emptyList(), dictionary, courseId = 1, band = "A1")
        assertTrue("dialogue reading questions exist without unlocked words", check.reading.isNotEmpty())
        assertTrue("no unlocked words means no dictation", check.listening.isEmpty())
        assertTrue("no unlocked words means no writing prompts", check.writing.isEmpty())
        assertTrue("no unlocked words means no speaking prompts", check.speaking.isEmpty())
    }

    @Test
    fun `band check does not leak words from a higher band`() {
        val banded = words.map { word ->
            word.copy(level = if (word.term == "casa") "B2" else "A1")
        }
        val check = LevelSkillCheck.build(banded, dictionary, courseId = 1, band = "A1")
        val sampledTerms = check.listening.map { it.term } + check.writing.map { it.term } + check.speaking.map { it.term }
        assertTrue("higher-band word leaked into A1 check: $sampledTerms", "casa" !in sampledTerms)
    }

    @Test
    fun `grading tolerates accents and punctuation for typed sections`() {
        val check = LevelSkillCheck.build(words, dictionary, courseId = 1, band = "A1")
        val listening = check.listening.first()
        assertEquals(WritingGrade.CORRECT, LevelSkillCheck.gradeListening(listening, listening.sentence.replace("á", "a").replace("é", "e").replace("í", "i").replace("ó", "o").replace("ú", "u").replace("ñ", "n")))
        assertEquals(WritingGrade.EMPTY, LevelSkillCheck.gradeListening(listening, " "))
        assertEquals(WritingGrade.WRONG, LevelSkillCheck.gradeTyped(setOf("casa"), "perro"))
    }

    @Test
    fun `current band follows unlocked checkpoint stars`() {
        assertEquals("A1", LevelSkillCheck.currentBand(1, emptyMap()))
        assertEquals("A2", LevelSkillCheck.currentBand(1, mapOf("A1" to 1)))
        assertEquals("B1", LevelSkillCheck.currentBand(1, mapOf("A1" to 3, "A2" to 2)))
        assertEquals("N4", LevelSkillCheck.currentBand(2, mapOf("N5" to 1)))
    }

    @Test
    fun `mock time limits are positive and increase by band`() {
        val a1 = LevelSkillCheck.mockTimeLimitSeconds("A1")
        val a2 = LevelSkillCheck.mockTimeLimitSeconds("A2")
        val b1 = LevelSkillCheck.mockTimeLimitSeconds("B1")
        val b2 = LevelSkillCheck.mockTimeLimitSeconds("B2")
        assertTrue(a1 > 0 && a1 < a2 && a2 < b1 && b1 < b2)
        assertTrue(LevelSkillCheck.mockTimeLimitSeconds("N5") > 0)
        assertTrue(LevelSkillCheck.mockTimeLimitSeconds("unknown") > 0)
    }

    @Test
    fun `reading choices are shuffled without changing the correct answer`() {
        val sourceAnswers = DialogueCatalog.forCourse(1)
            .flatMap { it.questions }
            .associate { it.prompt to it.options[it.correctIndex] }
        val check = LevelSkillCheck.build(words, dictionary, courseId = 1, band = "A1", random = Random(0))
        assertTrue(check.reading.isNotEmpty())
        check.reading.forEach { question ->
            assertEquals(
                "shuffled options changed the answer for '${question.prompt}'",
                sourceAnswers[question.prompt],
                question.options[question.correctIndex],
            )
        }
        assertTrue("some reading answer should not stay first", check.reading.any { it.correctIndex != 0 })
    }

    @Test
    fun `mock paper fixes three questions per section and refuses an incomplete bank`() {
        val fresh = LevelSkillCheck.build(emptyList(), dictionary, courseId = 1, band = "A1", random = Random(0))
        assertFalse("fresh learner has no listening or writing prompts", LevelSkillCheck.mockReadiness(fresh).canStart)
        assertFalse("fresh learner cannot start a full practice exam", ExamPractice.readiness(fresh).canStart)
        assertEquals(0, fresh.listening.size)
        assertEquals(0, fresh.writing.size)

        val base = LevelSkillCheck.build(words, dictionary, courseId = 1, band = "A1", random = Random(1))
        assertFalse("four words leave writing short of three prompts", LevelSkillCheck.mockReadiness(base).canStart)
        val ready = base.copy(
            listening = (0 until LevelSkillCheck.MOCK_SECTION_SIZE).map {
                base.listening[it % base.listening.size]
            },
            writing = (0 until LevelSkillCheck.MOCK_SECTION_SIZE).map {
                base.writing[it % base.writing.size]
            },
        )
        assertTrue(LevelSkillCheck.mockReadiness(ready).canStart)
        val paper = LevelSkillCheck.mockPaper(ready, Random(2))
        assertEquals(LevelSkillCheck.MOCK_SECTION_SIZE, paper.reading.size)
        assertEquals(LevelSkillCheck.MOCK_SECTION_SIZE, paper.listening.size)
        assertEquals(LevelSkillCheck.MOCK_SECTION_SIZE, paper.writing.size)
        assertTrue(paper.speaking.isEmpty())
    }

    @Test
    fun `can-do statements are level specific`() {
        assertTrue(LevelSkillCheck.canDo("A1", 80).contains("greetings"))
        assertTrue(LevelSkillCheck.canDo("B2", 80).contains("argue"))
        assertTrue(LevelSkillCheck.canDo("N3", 50).contains("Keep practising"))
    }

    @Test
    fun `listening rejects spurious leading article while writing allows bare noun`() {
        val listening = com.openlingo.app.ui.LevelListeningQuestion("hola", "hola amigos", null)
        assertEquals(
            com.openlingo.app.ui.WritingGrade.WRONG,
            LevelSkillCheck.gradeListening(listening, "los hola amigos"),
        )
        assertEquals(
            com.openlingo.app.ui.WritingGrade.WRONG,
            LevelSkillCheck.gradeTyped(setOf("hola amigos"), "el hola amigos", allowArticleStrip = false),
        )
        assertEquals(
            com.openlingo.app.ui.WritingGrade.WRONG,
            LevelSkillCheck.gradeTyped(setOf("sol"), "el sol", allowArticleStrip = true),
        )
        assertEquals(
            com.openlingo.app.ui.WritingGrade.CORRECT,
            LevelSkillCheck.gradeTyped(setOf("el sol"), "sol", allowArticleStrip = true),
        )
        assertEquals(
            com.openlingo.app.ui.WritingGrade.WRONG,
            LevelSkillCheck.gradeTyped(setOf("el sol"), "la sol", allowArticleStrip = true),
        )
    }
}
