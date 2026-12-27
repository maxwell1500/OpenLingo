package com.openlingo.app.ui

import com.openlingo.app.dictionary.Dictionary
import java.util.Locale

/** One dictation prompt on the listening-practice screen. */
data class ListeningPrompt(
    val term: String,
    val sentence: String,
    val audioSrc: String?,
    val translation: String?,
)

object ListeningPractice {
    fun prompts(words: List<UnitWord>, dictionary: Dictionary): List<ListeningPrompt> =
        words.mapNotNull { word ->
            val hasExample = !word.exampleSentence.isNullOrBlank()
            val sentence = if (hasExample) word.exampleSentence else word.term.takeIf { it.isNotBlank() }
                ?: return@mapNotNull null
            val audio = if (hasExample) word.exampleAudioSrc else word.audioSrc
            ListeningPrompt(
                term = word.term,
                sentence = sentence,
                audioSrc = audio,
                translation = dictionary.lookup(word.term)?.gloss,
            )
        }.distinctBy { it.sentence.trim().lowercase(Locale.ROOT) }

    fun grade(prompt: ListeningPrompt, input: String): WritingGrade {
        val normalized = WritingPractice.normalize(input)
        if (normalized.isEmpty()) return WritingGrade.EMPTY
        return if (normalized == WritingPractice.normalize(prompt.sentence)) {
            WritingGrade.CORRECT
        } else {
            WritingGrade.WRONG
        }
    }
}
