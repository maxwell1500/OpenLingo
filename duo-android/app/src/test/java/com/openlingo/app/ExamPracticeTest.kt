package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.dictionary.DictionaryIndex
import com.openlingo.app.ui.ExamPractice
import com.openlingo.app.ui.ExamSection
import com.openlingo.app.ui.ExamSectionResult
import com.openlingo.app.ui.LevelSkillCheck
import com.openlingo.app.ui.UnitWord
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExamPracticeTest {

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
        UnitWord("casa", exampleSentence = "Mi casa es pequeña.", exampleAudioSrc = "asset:///audio/es/example_casa.ogg", lessonTitle = "L1"),
        UnitWord("gato", exampleSentence = "El gato duerme.", exampleAudioSrc = "asset:///audio/es/example_gato.ogg", lessonTitle = "L1"),
        UnitWord("el sol", exampleSentence = "El sol brilla.", exampleAudioSrc = "asset:///audio/es/example_sol.ogg", lessonTitle = "L1"),
        UnitWord("pan", lessonTitle = "L1"),
    )

    @Test
    fun `papers cover every band of both courses in order`() {
        val spanish = ExamPractice.papers(words, dictionary, courseId = 1)
        assertEquals(listOf("A1", "A2", "B1", "B2"), spanish.map { it.band })
        assertTrue(spanish.all { it.totalQuestions > 0 })
        val japanese = ExamPractice.papers(words, dictionary, courseId = 2)
        assertEquals(listOf("N5", "N4", "N3", "N2"), japanese.map { it.band })
        assertTrue(japanese.all { it.totalQuestions > 0 })
        assertTrue(spanish.all { it.reading.isNotEmpty() && it.listening.isNotEmpty() && it.writing.isNotEmpty() })
    }

    @Test
    fun `section timers are positive increase by band and sum to the total`() {
        val bands = listOf("A1", "A2", "B1", "B2", "N5", "N4", "N3", "N2")
        ExamSection.entries.forEach { section ->
            val limits = bands.map { ExamPractice.sectionTimeLimitSeconds(it, section) }
            assertTrue(limits.all { it > 0 })
            assertTrue(ExamPractice.sectionTimeLimitSeconds("A1", section) < ExamPractice.sectionTimeLimitSeconds("A2", section))
            assertTrue(ExamPractice.sectionTimeLimitSeconds("A2", section) < ExamPractice.sectionTimeLimitSeconds("B1", section))
            assertTrue(ExamPractice.sectionTimeLimitSeconds("B1", section) < ExamPractice.sectionTimeLimitSeconds("B2", section))
            assertTrue(ExamPractice.sectionTimeLimitSeconds("N5", section) < ExamPractice.sectionTimeLimitSeconds("N4", section))
            assertTrue(ExamPractice.sectionTimeLimitSeconds("N4", section) < ExamPractice.sectionTimeLimitSeconds("N3", section))
            assertTrue(ExamPractice.sectionTimeLimitSeconds("N3", section) < ExamPractice.sectionTimeLimitSeconds("N2", section))
        }
        bands.forEach { band ->
            val sum = ExamSection.entries.sumOf { ExamPractice.sectionTimeLimitSeconds(band, it) }
            assertEquals("total timer for $band", sum, ExamPractice.totalTimeLimitSeconds(band))
        }
        assertEquals("1:05", ExamPractice.formatClock(65))
        assertEquals("0:00", ExamPractice.formatClock(-5))
    }

    @Test
    fun `score breakdown aggregates sections and applies only the practice threshold`() {
        val below = ExamPractice.result(
            "B1",
            listOf(
                ExamSectionResult(ExamSection.READING, 6, 10),
                ExamSectionResult(ExamSection.LISTENING, 4, 6),
                ExamSectionResult(ExamSection.WRITING, 3, 6),
            ),
        )
        assertEquals(13, below.correct)
        assertEquals(22, below.total)
        assertEquals(59, below.percent)
        assertFalse(below.passedPractice)

        val above = ExamPractice.result(
            "B1",
            listOf(
                ExamSectionResult(ExamSection.READING, 6, 10),
                ExamSectionResult(ExamSection.LISTENING, 5, 6),
                ExamSectionResult(ExamSection.WRITING, 4, 6),
            ),
        )
        assertEquals(68, above.percent)
        assertTrue(above.passedPractice)
        assertEquals(60, above.sections.first().percent)
    }

    @Test
    fun `full exam needs six questions in every section and an incomplete result never passes`() {
        val check = LevelSkillCheck.build(words, dictionary, courseId = 1, band = "A1", random = Random(0))
        val partialPaper = ExamPractice.paperFrom(check, Random(1))
        assertEquals(ExamPractice.EXAM_SECTION_SIZE, partialPaper.reading.size)
        assertFalse("four unlocked words are not enough for all sections", ExamPractice.readiness(partialPaper).canStart)
        assertFalse(ExamPractice.readiness(partialPaper).missing.isEmpty())
        assertEquals(
            "Reading 6/6 · Listening ${partialPaper.listening.size}/6 · Writing ${partialPaper.writing.size}/6",
            ExamPractice.countsLine(partialPaper),
        )

        val completeCheck = check.copy(
            listening = (0 until 6).map { check.listening[it % check.listening.size] },
            writing = (0 until 6).map { check.writing[it % check.writing.size] },
        )
        val fullPaper = ExamPractice.paperFrom(completeCheck, Random(2))
        assertTrue(ExamPractice.readiness(fullPaper).canStart)
        assertEquals(6, fullPaper.reading.size)
        assertEquals(6, fullPaper.listening.size)
        assertEquals(6, fullPaper.writing.size)

        val partialResult = ExamPractice.result(
            "A1",
            listOf(ExamSectionResult(ExamSection.READING, 6, 6)),
        )
        assertFalse(partialResult.complete)
        assertFalse("one perfect section cannot pass a full exam", partialResult.passedPractice)

        val fullResult = ExamPractice.result(
            "A1",
            listOf(
                ExamSectionResult(ExamSection.READING, 6, 6),
                ExamSectionResult(ExamSection.LISTENING, 6, 6),
                ExamSectionResult(ExamSection.WRITING, 6, 6),
            ),
        )
        assertTrue(fullResult.complete)
        assertTrue(fullResult.passedPractice)
    }

    @Test
    fun `exam copy is clearly labelled practice and storage keys are distinct`() {
        assertTrue(ExamPractice.DISCLAIMER.contains("Practice only"))
        assertTrue(ExamPractice.DISCLAIMER.contains("not an official", ignoreCase = true))
        val keys = ExamSection.entries.map { ExamPractice.storageKey(it) }
        assertEquals(keys.size, keys.toSet().size)
        assertTrue("EXAM" !in keys)
    }
}
