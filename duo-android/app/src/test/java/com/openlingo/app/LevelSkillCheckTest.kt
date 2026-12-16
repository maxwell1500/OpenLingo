package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.dictionary.DictionaryIndex
import com.openlingo.app.ui.LevelSkillCheck
import com.openlingo.app.ui.UnitWord
import com.openlingo.app.ui.WritingGrade
import org.junit.Assert.assertEquals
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
    fun `can-do statements are level specific`() {
        assertTrue(LevelSkillCheck.canDo("A1", 80).contains("greetings"))
        assertTrue(LevelSkillCheck.canDo("B2", 80).contains("argue"))
        assertTrue(LevelSkillCheck.canDo("N3", 50).contains("Keep practising"))
    }
}
