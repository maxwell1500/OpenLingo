package com.openlingo.app

import com.openlingo.app.data.local.entities.VocabScheduleEntity
import com.openlingo.app.ui.UnitWord
import com.openlingo.app.ui.VocabReviewContexts
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class VocabReviewContextTest {

    private fun card(foreign: String, audio: String? = null) = VocabScheduleEntity(
        id = "es:$foreign",
        language = "es",
        foreign = foreign,
        translation = "meaning",
        audioSrc = audio,
        category = "Basics",
    )

    @Test
    fun `context matches an FSRS card to the unlocked word example sentence and audio`() {
        val words = listOf(
            UnitWord(
                term = "casa",
                audioSrc = "asset:///audio/es/vocab_casa.ogg",
                exampleSentence = "Mi casa es pequeña.",
                exampleAudioSrc = "asset:///audio/es/example_casa.ogg",
                lessonTitle = "L1",
            ),
        )
        val context = VocabReviewContexts.contextFor(card("Casa!"), words)
        assertEquals("Mi casa es pequeña.", context.exampleSentence)
        assertEquals("asset:///audio/es/example_casa.ogg", context.audioSrc)
        assertEquals("Mi _____ es pequeña.", context.clozeSentence)
    }

    @Test
    fun `context falls back to word audio then card audio and handles no match`() {
        val word = UnitWord(
            term = "gato",
            audioSrc = "asset:///audio/es/vocab_gato.ogg",
            lessonTitle = "L1",
        )
        assertEquals(
            "asset:///audio/es/vocab_gato.ogg",
            VocabReviewContexts.contextFor(card("gato", "asset:///card.ogg"), listOf(word)).audioSrc,
        )
        assertEquals(
            "asset:///card.ogg",
            VocabReviewContexts.contextFor(card("perro", "asset:///card.ogg"), listOf(word)).audioSrc,
        )
        assertNull(VocabReviewContexts.contextFor(card("perro"), listOf(word)).exampleSentence)
        assertNull(VocabReviewContexts.contextFor(card("perro"), listOf(word)).clozeSentence)
    }

    @Test
    fun `cloze masks only an exact word occurrence and tolerates case`() {
        assertEquals("El _____ duerme.", VocabReviewContexts.cloze("El Gato duerme.", "gato"))
        assertEquals("Mi _____ es pequeña.", VocabReviewContexts.cloze("Mi casa es pequeña.", "casa"))
        assertNull(VocabReviewContexts.cloze("El gato duerme.", "perro"))
        assertNull(VocabReviewContexts.cloze("El gato duerme.", " "))
        assertNull(VocabReviewContexts.cloze(null, "casa"))
    }
}
