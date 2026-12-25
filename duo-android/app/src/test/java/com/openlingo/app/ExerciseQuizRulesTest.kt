package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.dictionary.DictionaryIndex
import com.openlingo.app.ui.DialogueLine
import com.openlingo.app.ui.ExerciseQuizRules
import com.openlingo.app.ui.LevelReadingQuestion
import com.openlingo.app.ui.shuffledOptions
import java.io.File
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExerciseQuizRulesTest {

    private fun challenge(
        id: Int = 1,
        type: ChallengeType = ChallengeType.SELECT,
        question: String = "Select the meaning",
        heldOut: Boolean = false,
    ) = ChallengeEntity(
        id = id,
        lessonId = 100,
        type = type,
        question = question,
        orderIndex = 0,
        heldOut = heldOut,
    )

    private fun option(
        id: Int,
        text: String,
        correct: Boolean = false,
        audioSrc: String? = null,
    ) = ChallengeOptionEntity(
        id = id,
        challengeId = 1,
        text = text,
        correct = correct,
        audioSrc = audioSrc,
    )

    @Test
    fun `shuffleOptions keeps ids intact and avoids solved WORD_BANK order`() {
        val wb = challenge(type = ChallengeType.WORD_BANK)
        val tiles = listOf(
            option(10, "Yo", correct = true),
            option(11, "hablo", correct = true),
            option(12, "español", correct = true),
            option(13, "comen", correct = false),
        )
        val shuffled = ExerciseQuizRules.shuffleOptions(wb, tiles, Random(0))
        assertEquals(tiles.map { it.id }.toSet(), shuffled.map { it.id }.toSet())
        assertTrue(
            "WORD_BANK must not display correct tiles in solved prefix order",
            shuffled.take(3).map { it.id } != listOf(10, 11, 12),
        )
    }

    @Test
    fun `shuffleOptions leaves INTRO and MATCH_PAIRS untouched`() {
        val opts = listOf(option(1, "a", true), option(2, "b", false))
        assertEquals(opts, ExerciseQuizRules.shuffleOptions(challenge(type = ChallengeType.INTRO), opts, Random(1)))
        assertEquals(opts, ExerciseQuizRules.shuffleOptions(challenge(type = ChallengeType.MATCH_PAIRS), opts, Random(1)))
    }

    @Test
    fun `option speaker icon hides asymmetric audio before check and always hides on LISTEN before check`() {
        val select = challenge(type = ChallengeType.SELECT)
        val asym = listOf(
            option(1, "Hola", correct = true, audioSrc = "asset:///audio/es/hola.ogg"),
            option(2, "Adiós", correct = false, audioSrc = null),
        )
        assertFalse(ExerciseQuizRules.shouldShowOptionAudioButton(select, asym, asym[0], isChecked = false))
        assertTrue(ExerciseQuizRules.shouldShowOptionAudioButton(select, asym, asym[0], isChecked = true))
        assertFalse(ExerciseQuizRules.shouldShowOptionAudioButton(select, asym, asym[1], isChecked = true))

        val allAudio = listOf(
            option(1, "Hola", correct = true, audioSrc = "asset:///audio/es/hola.ogg"),
            option(2, "Adiós", correct = false, audioSrc = "asset:///audio/es/adios.ogg"),
        )
        assertTrue(ExerciseQuizRules.shouldShowOptionAudioButton(select, allAudio, allAudio[0], isChecked = false))

        val listen = challenge(type = ChallengeType.LISTEN)
        assertFalse(ExerciseQuizRules.shouldShowOptionAudioButton(listen, allAudio, allAudio[0], isChecked = false))
        assertTrue(ExerciseQuizRules.shouldShowOptionAudioButton(listen, allAudio, allAudio[0], isChecked = true))
    }

    @Test
    fun `tap audio is suppressed on LISTEN before check and on Spanish English-choice types`() {
        val listen = challenge(type = ChallengeType.LISTEN)
        val withAudio = option(1, "Hola", true, audioSrc = "asset:///audio/es/hola.ogg")
        assertFalse(ExerciseQuizRules.shouldPronounceOptionOnTap(listen, withAudio, isJapanese = false, isChecked = false))
        assertTrue(ExerciseQuizRules.shouldPronounceOptionOnTap(listen, withAudio, isJapanese = false, isChecked = true))

        val story = challenge(type = ChallengeType.STORY)
        val englishOpt = option(2, "The train station", true, audioSrc = null)
        assertFalse(ExerciseQuizRules.shouldPronounceOptionOnTap(story, englishOpt, isJapanese = false, isChecked = false))
        assertFalse(ExerciseQuizRules.shouldPronounceOptionOnTap(challenge(type = ChallengeType.MATCH_PAIRS), englishOpt, isJapanese = false, isChecked = false))

        val conjugate = challenge(type = ChallengeType.CONJUGATE)
        assertTrue(ExerciseQuizRules.shouldPronounceOptionOnTap(conjugate, option(3, "hablo", true), isJapanese = false, isChecked = false))
    }

    @Test
    fun `rule peek and dictionary lookup are blocked during assessments and pre-check`() {
        val select = challenge(type = ChallengeType.SELECT)
        val listen = challenge(type = ChallengeType.LISTEN)
        val intro = challenge(type = ChallengeType.INTRO)
        val heldOut = challenge(type = ChallengeType.CONJUGATE, heldOut = true)

        assertTrue(ExerciseQuizRules.canPeekRuleBeforeCheck(intro, isAssessment = false))
        assertTrue(ExerciseQuizRules.canPeekRuleBeforeCheck(select, isAssessment = false))
        assertFalse(ExerciseQuizRules.canPeekRuleBeforeCheck(listen, isAssessment = false))
        assertFalse(ExerciseQuizRules.canPeekRuleBeforeCheck(select, isAssessment = true))
        assertFalse(ExerciseQuizRules.canPeekRuleBeforeCheck(heldOut, isAssessment = false))

        assertFalse(ExerciseQuizRules.canLookupOption(isChecked = false, isAssessment = false))
        assertTrue(ExerciseQuizRules.canLookupOption(isChecked = true, isAssessment = false))
        assertFalse(ExerciseQuizRules.canLookupOption(isChecked = true, isAssessment = true))
        assertFalse(ExerciseQuizRules.canLookupPrompt(isChecked = false, isAssessment = true))
        assertTrue(ExerciseQuizRules.canLookupPrompt(isChecked = true, isAssessment = true))
    }

    @Test
    fun `DictionaryIndex excludes held-out checkpoint items`() {
        val dict = DictionaryIndex.build(
            challenges = listOf(
                challenge(id = 1, question = "Which word means 'secret'?", heldOut = true),
                challenge(id = 2, question = "Which word means 'water'?", heldOut = false),
            ),
            options = listOf(
                option(10, "secreto", correct = true).copy(challengeId = 1),
                option(20, "agua", correct = true).copy(challengeId = 2),
            ),
            vocab = emptyList(),
        )
        assertNull(dict.lookup("secreto"))
        assertEquals("water", dict.lookup("agua")?.gloss)
    }

    @Test
    fun `LevelReadingQuestion keeps dialogue lines when shuffled`() {
        val lines = listOf(
            DialogueLine("Ana", "Buenos días", "Good morning", "asset:///audio/es/dialogue_1_0.ogg"),
        )
        val q = LevelReadingQuestion(1, "What does Ana say?", listOf("Good morning", "Goodbye", "Thanks"), 0, lines)
        val shuffled = q.shuffledOptions(Random(42))
        assertEquals(lines, shuffled.dialogueLines)
        assertEquals("Good morning", shuffled.options[shuffled.correctIndex])
    }

    @Test
    fun `RomajiToggle keeps valid hiragana label with no mojibake`() {
        val src = File("src/main/java/com/openlingo/app/ui/screens/RomajiToggle.kt").readText(Charsets.UTF_8)
        assertTrue("RomajiToggle must contain あ/a", src.contains("\"あ/a\""))
        assertFalse("RomajiToggle must not contain corrupted ???", src.contains("???"))
    }
}
