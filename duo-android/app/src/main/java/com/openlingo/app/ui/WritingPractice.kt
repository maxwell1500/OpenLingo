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
    val level: String? = null,
    val unitId: Int? = null,
    val unitTitle: String? = null,
    val lessonTitle: String? = null,
)

enum class WritingGrade { CORRECT, EMPTY, WRONG }

/** Grade plus one plain-English hint for a wrong answer (null when there is nothing to add). */
data class WritingFeedback(val grade: WritingGrade, val hint: String?)

/**
 * Typed production practice from the words the learner has already met.
 * Grading is intentionally tolerant about case, punctuation, accents and a
 * leading Spanish article, but never guesses at a different word.
 */
object WritingPractice {

    private val leadingArticles = listOf("el ", "la ", "los ", "las ", "un ", "una ", "unos ", "unas ")
    private val leadingArticleRegex = Regex("^(el|la|los|las|un|una|unos|unas)\\s+")
    private val dakutenFold = mapOf(
        'が' to 'か', 'ぎ' to 'き', 'ぐ' to 'く', 'げ' to 'け', 'ご' to 'こ',
        'ざ' to 'さ', 'じ' to 'し', 'ず' to 'す', 'ぜ' to 'せ', 'ぞ' to 'そ',
        'だ' to 'た', 'ぢ' to 'ち', 'づ' to 'つ', 'で' to 'て', 'ど' to 'と',
        'ば' to 'は', 'び' to 'ひ', 'ぶ' to 'ふ', 'べ' to 'へ', 'ぼ' to 'ほ',
        'ぱ' to 'は', 'ぴ' to 'ひ', 'ぷ' to 'ふ', 'ぺ' to 'へ', 'ぽ' to 'ほ',
        'ガ' to 'カ', 'ギ' to 'キ', 'グ' to 'ク', 'ゲ' to 'ケ', 'ゴ' to 'コ',
        'ザ' to 'サ', 'ジ' to 'シ', 'ズ' to 'ス', 'ゼ' to 'セ', 'ゾ' to 'ソ',
        'ダ' to 'タ', 'ヂ' to 'チ', 'ヅ' to 'ツ', 'デ' to 'テ', 'ド' to 'ト',
        'バ' to 'ハ', 'ビ' to 'ヒ', 'ブ' to 'フ', 'ベ' to 'ヘ', 'ボ' to 'ホ',
        'パ' to 'ハ', 'ピ' to 'ヒ', 'プ' to 'フ', 'ペ' to 'ヘ', 'ポ' to 'ホ',
    )

    fun normalize(text: String): String {
        val folded = Normalizer.normalize(text, Normalizer.Form.NFKC)
        val decomposed = Normalizer.normalize(folded.lowercase(Locale.ROOT), Normalizer.Form.NFD)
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
            .replace(Regex("[。、？！「」『』・…〜]"), "")
            .replace(Regex("[¿¡!?.,;:\"'()\\[\\]]"), " ")
            .replace(Regex("[\\s\\u3000]+"), " ")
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
                level = word.level,
                unitId = word.unitId,
                unitTitle = word.unitTitle,
                lessonTitle = word.lessonTitle,
            )
        }.distinctBy { it.term.trim().lowercase(Locale.ROOT) }

    /** Keeps prompts for one level and/or one unit, so practice can follow the lesson map. */
    fun filterPrompts(prompts: List<WritingPrompt>, level: String?, unit: String?): List<WritingPrompt> =
        prompts.filter { prompt ->
            (level == null || prompt.level == level) &&
                (unit == null || (prompt.unitTitle ?: prompt.lessonTitle) == unit)
        }

    internal fun stripArticle(text: String): String = text.replace(leadingArticleRegex, "")

    internal fun hasLeadingArticle(text: String): Boolean = leadingArticleRegex.containsMatchIn(text)

    private fun stripDakuten(text: String): String =
        buildString {
            text.forEach { ch ->
                when (ch) {
                    '\u3099', '\u309A' -> Unit // combining dakuten/handakuten after NFD normalisation
                    else -> append(dakutenFold[ch] ?: ch)
                }
            }
        }

    private fun sharedPrefixLength(a: String, b: String): Int {
        var i = 0
        while (i < a.length && i < b.length && a[i] == b[i]) i++
        return i
    }

    fun evaluate(prompt: WritingPrompt, input: String): WritingFeedback {
        val normalized = normalize(input)
        if (normalized.isEmpty()) return WritingFeedback(WritingGrade.EMPTY, "Type an answer first.")
        // Only accept exact match (including the taught article) or bare noun when
        // acceptedForms added the stripped form. Never strip an arbitrary wrong-gender
        // article from user input to match the bare noun.
        if (normalized in prompt.accepted) {
            return WritingFeedback(WritingGrade.CORRECT, null)
        }
        val stripped = stripArticle(normalized)
        if (hasLeadingArticle(normalized) && stripped in prompt.accepted) {
            return WritingFeedback(
                WritingGrade.WRONG,
                "Check the article and gender (el/la/los/las/un/una/unos/unas).",
            )
        }
        // English meaning typed instead of the target-language word.
        val gloss = normalize(prompt.gloss)
        if (normalized == gloss || stripped == gloss) {
            return WritingFeedback(WritingGrade.WRONG, "That is the English meaning — type the answer in the target language.")
        }
        // A missing dakuten/handakuten changes the Japanese word rather than being an accent.
        val folded = stripDakuten(stripped)
        if (prompt.accepted.any { value ->
                val accepted = stripArticle(value)
                stripDakuten(accepted) == folded && stripDakuten(accepted) != accepted
            }
        ) {
            return WritingFeedback(
                WritingGrade.WRONG,
                "Check the dakuten: が/か, ざ/さ, だ/た, ば/は and ぱ/は are different words.",
            )
        }
        val accepted = prompt.accepted.map { stripArticle(it) }.filter { it.isNotEmpty() }
        if (accepted.any { target ->
                stripped.length >= 2 &&
                    (target.startsWith(stripped) || stripped.startsWith(target)) &&
                    kotlin.math.abs(target.length - stripped.length) <= 2
            }
        ) {
            return WritingFeedback(WritingGrade.WRONG, "Almost — check the ending of the word.")
        }
        if (accepted.any { sharedPrefixLength(it, stripped) >= minOf(2, it.length) }) {
            return WritingFeedback(WritingGrade.WRONG, "Very close — check the spelling.")
        }
        if (normalized.all { it.code < 0x80 } && accepted.any { value -> value.any { it.code > 0x3040 } }) {
            return WritingFeedback(WritingGrade.WRONG, "Type the answer in Japanese using kana or kanji.")
        }
        return WritingFeedback(WritingGrade.WRONG, "Not quite — check the spelling and try again.")
    }

    fun grade(prompt: WritingPrompt, input: String): WritingGrade = evaluate(prompt, input).grade

    fun hint(prompt: WritingPrompt, input: String): String? = evaluate(prompt, input).hint
}
