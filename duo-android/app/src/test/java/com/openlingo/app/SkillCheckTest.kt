package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.dictionary.DictionaryIndex
import com.openlingo.app.ui.SkillCheck
import com.openlingo.app.ui.SkillCheckKind
import com.openlingo.app.ui.UnitWord
import com.openlingo.app.ui.WritingGrade
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SkillCheckTest {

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
    fun `skills check mixes writing and dictation without duplicate terms`() {
        val questions = SkillCheck.build(words, dictionary, max = 4)
        assertEquals(4, questions.size)
        assertEquals(4, questions.map { it.term }.toSet().size)
        assertTrue(questions.any { it.kind == SkillCheckKind.WRITING })
        assertTrue(questions.any { it.kind == SkillCheckKind.DICTATION })
        assertTrue(questions.all { it.prompt.isNotBlank() && it.sentence.isNotBlank() })
    }

    @Test
    fun `skills check grades writing and dictation locally`() {
        val questions = SkillCheck.build(words, dictionary, max = 4)
        val writing = questions.first { it.kind == SkillCheckKind.WRITING }
        assertEquals(WritingGrade.CORRECT, SkillCheck.grade(writing, writing.term.uppercase()))
        assertEquals(WritingGrade.WRONG, SkillCheck.grade(writing, "zzz"))
        assertEquals(WritingGrade.EMPTY, SkillCheck.grade(writing, " "))

        val dictation = questions.first { it.kind == SkillCheckKind.DICTATION }
        assertEquals(WritingGrade.CORRECT, SkillCheck.grade(dictation, dictation.sentence.replace("á", "a").replace("é", "e").replace("ñ", "n").replace("í", "i")))
        assertEquals(WritingGrade.WRONG, SkillCheck.grade(dictation, "otra frase"))
    }

    @Test
    fun `dictation is skipped when no example sentence is available`() {
        val questions = SkillCheck.build(
            listOf(UnitWord(term = "casa", lessonTitle = "L1"), UnitWord(term = "gato", lessonTitle = "L1")),
            dictionary,
            max = 4,
        )
        assertEquals(2, questions.size)
        assertTrue(questions.all { it.kind == SkillCheckKind.WRITING })
    }
}
