package com.openlingo.app.ui

import com.openlingo.app.dictionary.Dictionary
import java.util.Locale

enum class SkillCheckKind { WRITING, DICTATION }

data class SkillCheckQuestion(
    val kind: SkillCheckKind,
    val term: String,
    val prompt: String,
    val sentence: String,
    val audioSrc: String?,
    val accepted: Set<String>,
)

/** Builds a short local skills check mixing typed production and listening dictation. */
object SkillCheck {
    fun build(words: List<UnitWord>, dictionary: Dictionary, max: Int = 10): List<SkillCheckQuestion> {
        val writing = WritingPractice.prompts(words, dictionary).map { prompt ->
            SkillCheckQuestion(
                kind = SkillCheckKind.WRITING,
                term = prompt.term,
                prompt = prompt.gloss,
                sentence = prompt.term,
                audioSrc = prompt.audioSrc,
                accepted = prompt.accepted,
            )
        }
        val listening = ListeningPractice.prompts(words, dictionary)
            .filter { it.sentence != it.term } // dictation needs a real example sentence
            .map { prompt ->
                SkillCheckQuestion(
                    kind = SkillCheckKind.DICTATION,
                    term = prompt.term,
                    prompt = "Listen and type what you hear",
                    sentence = prompt.sentence,
                    audioSrc = prompt.audioSrc,
                    accepted = setOf(WritingPractice.normalize(prompt.sentence)),
                )
            }
        val result = mutableListOf<SkillCheckQuestion>()
        val used = mutableSetOf<String>()
        val half = (max + 1) / 2
        fun take(items: List<SkillCheckQuestion>, limit: Int) {
            var added = 0
            for (item in items) {
                if (result.size >= max || added >= limit) break
                val key = item.term.trim().lowercase(Locale.ROOT)
                if (used.add(key)) {
                    result += item
                    added++
                }
            }
        }
        // Interleave writing and listening so the check does not repeat one mode.
        take(writing, half)
        take(listening, max - result.size)
        if (result.size < max) {
            val remaining = (writing + listening).filter { it.term.trim().lowercase(Locale.ROOT) !in used }
            for (item in remaining) {
                if (result.size >= max) break
                if (used.add(item.term.trim().lowercase(Locale.ROOT))) result += item
            }
        }
        return result.take(max)
    }

    fun grade(question: SkillCheckQuestion, input: String): WritingGrade {
        val normalized = WritingPractice.normalize(input)
        if (normalized.isEmpty()) return WritingGrade.EMPTY
        if (normalized in question.accepted) return WritingGrade.CORRECT
        if (question.kind == SkillCheckKind.WRITING && !WritingPractice.hasLeadingArticle(normalized)) {
            if (question.accepted.any { WritingPractice.stripArticle(it) == normalized }) {
                return WritingGrade.CORRECT
            }
        }
        return WritingGrade.WRONG
    }
}
