package com.openlingo.app.ui

import com.openlingo.app.dictionary.Dictionary
import com.openlingo.app.domain.LevelStars

/** Auto-graded sections of an optional practice exam paper. */
enum class ExamSection(val key: String, val title: String) {
    READING("READING", "Reading"),
    LISTENING("LISTENING", "Listening"),
    WRITING("WRITING", "Writing"),
}

data class ExamPaper(
    val band: String,
    val reading: List<LevelReadingQuestion>,
    val listening: List<LevelListeningQuestion>,
    val writing: List<LevelWritingQuestion>,
) {
    val totalQuestions: Int get() = reading.size + listening.size + writing.size
}

data class ExamSectionResult(
    val section: ExamSection,
    val correct: Int,
    val total: Int,
) {
    val percent: Int get() = LevelSkillCheck.percent(correct, total)
}

data class ExamResult(
    val band: String,
    val sections: List<ExamSectionResult>,
) {
    val correct: Int get() = sections.sumOf { it.correct }
    val total: Int get() = sections.sumOf { it.total }
    val percent: Int get() = LevelSkillCheck.percent(correct, total)
    val passedPractice: Boolean get() = total > 0 && percent >= ExamPractice.PRACTICE_PASS_PERCENT
}

/**
 * Optional offline DELE/JLPT-style practice papers.
 *
 * This is practice only: the papers are built from the learner's unlocked words and
 * authored dialogues, timers are practice timers, and the score is not an official
 * DELE or JLPT result or certificate.
 */
object ExamPractice {
    const val PRACTICE_PASS_PERCENT = 60
    const val DISCLAIMER = "Practice only — not an official DELE or JLPT exam, score or certificate."

    fun storageKey(section: ExamSection): String = "EXAM_${section.key}"

    fun sectionTimeLimitSeconds(band: String, section: ExamSection): Int {
        val minutes = when (section) {
            ExamSection.READING -> when (band) {
                "A1", "N5" -> 5
                "A2", "N4" -> 7
                "B1", "N3" -> 10
                "B2", "N2" -> 14
                else -> 7
            }
            ExamSection.LISTENING -> when (band) {
                "A1", "N5" -> 4
                "A2", "N4" -> 6
                "B1", "N3" -> 8
                "B2", "N2" -> 11
                else -> 6
            }
            ExamSection.WRITING -> when (band) {
                "A1", "N5" -> 4
                "A2", "N4" -> 5
                "B1", "N3" -> 7
                "B2", "N2" -> 10
                else -> 5
            }
        }
        return minutes * 60
    }

    fun totalTimeLimitSeconds(band: String): Int =
        ExamSection.entries.sumOf { sectionTimeLimitSeconds(band, it) }

    fun formatClock(totalSeconds: Int): String {
        val safe = totalSeconds.coerceAtLeast(0)
        return "${safe / 60}:${(safe % 60).toString().padStart(2, '0')}"
    }

    /** Builds one paper for [band] using only words the learner has unlocked. */
    fun paper(words: List<UnitWord>, dictionary: Dictionary, courseId: Int, band: String): ExamPaper {
        val check = LevelSkillCheck.build(words, dictionary, courseId, band)
        return ExamPaper(
            band = band,
            reading = check.reading,
            listening = check.listening,
            writing = check.writing,
        )
    }

    /** Every band for [courseId], in course order; optional papers are never required to progress. */
    fun papers(words: List<UnitWord>, dictionary: Dictionary, courseId: Int): List<ExamPaper> =
        LevelStars.levelsForCourse(courseId).map { band -> paper(words, dictionary, courseId, band) }

    fun result(band: String, sectionResults: List<ExamSectionResult>): ExamResult =
        ExamResult(band = band, sections = sectionResults)
}
