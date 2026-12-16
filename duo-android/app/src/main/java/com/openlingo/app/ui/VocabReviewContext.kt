package com.openlingo.app.ui

import com.openlingo.app.data.local.entities.VocabScheduleEntity

/** Context attached to an FSRS flashcard from the curriculum's unit vocabulary. */
data class ReviewContext(
    val exampleSentence: String?,
    val audioSrc: String?,
    val clozeSentence: String? = null,
)

object VocabReviewContexts {
    fun contextFor(card: VocabScheduleEntity, words: List<UnitWord>): ReviewContext {
        val key = UnitVocabularyIndex.key(card.foreign)
        val word = words.firstOrNull { UnitVocabularyIndex.key(it.term) == key }
        return ReviewContext(
            exampleSentence = word?.exampleSentence,
            audioSrc = word?.exampleAudioSrc ?: word?.audioSrc ?: card.audioSrc,
            clozeSentence = cloze(word?.exampleSentence, card.foreign),
        )
    }

    /** Replaces the target word in its example sentence with a typed-recall blank. */
    fun cloze(sentence: String?, term: String): String? {
        val source = sentence?.takeIf { it.isNotBlank() } ?: return null
        val trimmed = term.trim().takeIf { it.isNotEmpty() } ?: return null
        val candidates = listOf(trimmed, trimmed.trim { !it.isLetter() }).filter { it.isNotEmpty() }.distinct()
        for (target in candidates) {
            val start = source.indexOf(target, ignoreCase = true)
            if (start >= 0) return source.replaceRange(start, start + target.length, "_____")
        }
        return null
    }
}
