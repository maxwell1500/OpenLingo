package com.openlingo.app

import com.openlingo.app.data.local.curriculum.SpanishA1A2VocabData
import com.openlingo.app.data.local.curriculum.SpanishB1VocabData
import com.openlingo.app.data.local.curriculum.SpanishB2ExtensionVocabData
import com.openlingo.app.data.local.curriculum.SpanishB2StretchVocabData
import com.openlingo.app.data.local.curriculum.SpanishB2VocabData
import com.openlingo.app.data.local.curriculum.SpanishExampleSentences
import com.openlingo.app.data.local.models.ChallengeType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Every generated Spanish vocabulary word carries a real example sentence and clip. */
class SpanishExampleSentenceTest {

    private val allOptions = SpanishA1A2VocabData.payloads.flatMap { it.options } +
        SpanishB1VocabData.payloads.flatMap { it.options } +
        SpanishB2VocabData.spanishB2Units.flatMap { it.options } +
        SpanishB2ExtensionVocabData.spanishB2ExtensionUnits.flatMap { it.options } +
        SpanishB2StretchVocabData.spanishB2StretchUnits.flatMap { it.options }
    private val allChallenges = SpanishA1A2VocabData.payloads.flatMap { it.challenges } +
        SpanishB1VocabData.payloads.flatMap { it.challenges } +
        SpanishB2VocabData.spanishB2Units.flatMap { it.challenges } +
        SpanishB2ExtensionVocabData.spanishB2ExtensionUnits.flatMap { it.challenges } +
        SpanishB2StretchVocabData.spanishB2StretchUnits.flatMap { it.challenges }

    @Test
    fun `every taught spanish word has an example sentence and bundled audio`() {
        val options = allOptions.associateBy { it.challengeId }
        val intros = allChallenges.filter { it.type == ChallengeType.INTRO }
        val words = intros.map { options.getValue(it.id).text }
        val dupes = words.groupingBy { it }.eachCount().filter { it.value > 1 }
        val missing = words.filter { SpanishExampleSentences.forLemma(it) == null }
        assertEquals("intros=${intros.size} dupes=$dupes missing=$missing", 4483, intros.size)
        assertEquals(4483, SpanishExampleSentences.size)
        intros.forEach { challenge ->
            val word = options.getValue(challenge.id).text
            val sentence = challenge.exampleSentence
            assertNotNull("missing example sentence for $word", sentence)
            assertTrue("example sentence for $word is blank", !sentence.isNullOrBlank())
            assertEquals("wrong example for $word", SpanishExampleSentences.forLemma(word), sentence)
            val words = sentence!!.trim().split(Regex("\\s+")).size
            assertTrue("example sentence for $word has $words words", words in 3..20)
            assertTrue("example sentence for $word contains a pipe or tab", '|' !in sentence && '\t' !in sentence)
            val src = challenge.exampleAudioSrc
            assertTrue(
                "example audio missing for $word: $src",
                src != null && src.startsWith("asset:///audio/es/example_") && src.endsWith(".ogg"),
            )
        }
    }
}
