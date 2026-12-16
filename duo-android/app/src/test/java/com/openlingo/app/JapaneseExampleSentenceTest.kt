package com.openlingo.app

import com.openlingo.app.data.local.curriculum.JapaneseExampleSentences
import com.openlingo.app.data.local.models.ChallengeType
import java.io.File
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class JapaneseExampleSentenceTest {

    @Test
    fun `attributed Japanese examples are bundled byte-for-byte and attached to matching intro cards`() {
        val source = File("../../docs/curriculum-scope/japanese-examples.tsv").readBytes()
        val asset = File("src/main/assets/curriculum/japanese-examples.tsv").readBytes()
        assertArrayEquals("runtime examples must match the attributed source file", source, asset)
        val examples = JapaneseExampleSentences.read(asset.inputStream().reader(Charsets.UTF_8))
        assertEquals(2520, examples.size)

        val japanese = Corpus.allPayloads.filter { it.unit.courseId == 2 }
        val optionsByChallenge = japanese.flatMap { it.options }.groupBy { it.challengeId }
        val attached = japanese.flatMap { it.challenges }
            .filter { it.type == ChallengeType.INTRO && it.exampleSentence != null }
        assertEquals("each sourced example attaches once to its taught Japanese word", examples.size, attached.size)
        assertTrue(attached.all { !it.exampleAudioSrc.isNullOrBlank() })
        attached.forEach { challenge ->
            val lemma = optionsByChallenge.getValue(challenge.id).single { it.correct }.text
            assertEquals("example mismatch for $lemma", examples.getValue(lemma).sentence, challenge.exampleSentence)
        }
    }
}
