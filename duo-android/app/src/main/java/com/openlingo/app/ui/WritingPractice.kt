package com.openlingo.app.ui

import com.openlingo.app.dictionary.Dictionary
import java.text.Normalizer
import java.util.Locale

/** One typed-production prompt on the writing-practice screen. */
data class WritingPrompt(
    val term: String,
    val gloss: String,
    val audioSrc: String?,
    val accepted: Set<String>,
)

enum class WritingGrade { CORRECT, EMPTY, WRONG }

/**
 * Typed production practice from the words the learner has already met.
 * Grading is intentionally tolerant about case, punctuation, accents and a
 * leading Spanish article, but never guesses at a different word.
 */
object WritingPractice {

    private val leadingArticles = listOf("el ", "la ", "los ", "las ", "un ", "una ")

    fun normalize(text: String): String {
        val decomposed = Normalizer.normalize(text.lowercase(Locale.ROOT), Normalizer.Form.NFD)
        val stripped = buildString {
            for ((index, ch) in decomposed.withIndex()) {
                if (Character.getType(ch) == Character.NON_SPACING_MARK.toInt()) {
                    // Drop marks on Latin letters (Spanish accents) but keep Japanese
                    // dakuten/handakuten: が is か + U+3099 and must stay distinct from か.
                    val base = decomposed.take(index).lastOrNull {
                        !it.isWhitespace() && Character.getType(it) != Character.NON_SPACING_MARK.toInt()
                    }
                    if (base != null && Character.UnicodeScript.of(base.code) == Character.UnicodeScript.LATIN) {
                        continue
                    }
                }
                append(ch)
            }
        }
        return stripped
            .replace(Regex("[¿¡!?.,;:\"'()\\[\\]]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    fun acceptedForms(term: String, romaji: String? = null): Set<String> {
        val forms = linkedSetOf<String>()
        val normTerm = normalize(term)
        if (normTerm.isNotEmpty()) {
            forms += normTerm
            leadingArticles.forEach { article ->
                if (normTerm.startsWith(article) && normTerm.length > article.length) {
                    forms += normTerm.removePrefix(article)
                }
            }
        }
        romaji?.let { reading ->
            val normReading = normalize(reading)
            if (normReading.isNotEmpty()) forms += normReading
        }
        return forms
    }

    fun prompts(words: List<UnitWord>, dictionary: Dictionary): List<WritingPrompt> =
        words.mapNotNull { word ->
            val gloss = dictionary.lookup(word.term)?.gloss?.takeIf { it.isNotBlank() }
                ?: return@mapNotNull null
            WritingPrompt(
                term = word.term,
                gloss = gloss,
                audioSrc = word.audioSrc ?: word.exampleAudioSrc,
                accepted = acceptedForms(word.term, word.romaji),
            )
        }.distinctBy { it.term.trim().lowercase(Locale.ROOT) }

    fun grade(prompt: WritingPrompt, input: String): WritingGrade {
        val normalized = normalize(input)
        if (normalized.isEmpty()) return WritingGrade.EMPTY
        return if (normalized in prompt.accepted) WritingGrade.CORRECT else WritingGrade.WRONG
    }
}
