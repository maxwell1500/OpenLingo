package com.openlingo.app.ui

import com.openlingo.app.data.local.entities.VocabScheduleEntity

/** Context attached to an FSRS flashcard from the curriculum's unit vocabulary. */
data class ReviewContext(
    val exampleSentence: String?,
    val audioSrc: String?,
)

object VocabReviewContexts {
    fun contextFor(card: VocabScheduleEntity, words: List<UnitWord>): ReviewContext {
        val key = UnitVocabularyIndex.key(card.foreign)
        val word = words.firstOrNull { UnitVocabularyIndex.key(it.term) == key }
        return ReviewContext(
            exampleSentence = word?.exampleSentence,
            audioSrc = word?.exampleAudioSrc ?: word?.audioSrc ?: card.audioSrc,
        )
    }
}
