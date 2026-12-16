package com.openlingo.app

import com.openlingo.app.data.local.curriculum.SpanishA1A2VocabData
import com.openlingo.app.data.local.curriculum.SpanishB1VocabData
import com.openlingo.app.data.local.curriculum.SpanishExampleSentences
import com.openlingo.app.data.local.models.ChallengeType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Every generated Spanish vocabulary word carries a real example sentence and clip. */
class SpanishExampleSentenceTest {

    private val payloads = SpanishA1A2VocabData.payloads + SpanishB1VocabData.payloads

    @Test
    fun `every taught spanish word has an example sentence and bundled audio`() {
        val options = payloads.flatMap { it.options }.associateBy { it.challengeId }
        val intros = payloads.flatMap { it.challenges }.filter { it.type == ChallengeType.INTRO }
        val words = intros.map { options.getValue(it.id).text }
        val dupes = words.groupingBy { it }.eachCount().filter { it.value > 1 }
        val missing = words.filter { SpanishExampleSentences.forLemma(it) == null }
        assertEquals("intros=${intros.size} dupes=$dupes missing=$missing", 2500, intros.size)
        assertEquals(2953, SpanishExampleSentences.size)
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
