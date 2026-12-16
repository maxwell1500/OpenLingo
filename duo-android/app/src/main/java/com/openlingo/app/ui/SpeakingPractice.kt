package com.openlingo.app.ui

import com.openlingo.app.dictionary.Dictionary

/** One shadowing prompt on the speaking-practice screen. */
data class SpeakingPrompt(
    val term: String,
    val sentence: String,
    val audioSrc: String?,
    val translation: String?,
)

object SpeakingPractice {
    /**
     * Turns met vocabulary into speaking prompts. Spanish words carry a real
     * example sentence; Japanese/missing ones fall back to the headword itself.
     * Duplicate sentences are collapsed so repeated words do not repeat practice.
     */
    fun prompts(words: List<UnitWord>, dictionary: Dictionary): List<SpeakingPrompt> =
        words.mapNotNull { word ->
            val sentence = word.exampleSentence?.takeIf { it.isNotBlank() }
                ?: word.term.takeIf { it.isNotBlank() }
                ?: return@mapNotNull null
            val audio = if (word.exampleSentence == sentence) {
                word.exampleAudioSrc ?: word.audioSrc
            } else {
                word.audioSrc
            }
            SpeakingPrompt(
                term = word.term,
                sentence = sentence,
                audioSrc = audio,
                translation = dictionary.lookup(word.term)?.gloss,
            )
        }.distinctBy { it.sentence.trim().lowercase() }
}
