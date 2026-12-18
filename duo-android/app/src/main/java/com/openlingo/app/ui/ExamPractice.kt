package com.openlingo.app.ui

import com.openlingo.app.dictionary.Dictionary
import com.openlingo.app.domain.LevelStars
import kotlin.random.Random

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
    val complete: Boolean get() = sections.size == ExamSection.entries.size && sections.all { it.total > 0 }
    val passedPractice: Boolean get() = complete && total > 0 && percent >= ExamPractice.PRACTICE_PASS_PERCENT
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
    const val EXAM_SECTION_SIZE = LevelSkillCheck.EXAM_SECTION_SIZE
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

    fun readiness(check: LevelSkillCheckData): SectionReadiness =
        LevelSkillCheck.readinessOf(check.reading.size, check.listening.size, check.writing.size, EXAM_SECTION_SIZE)

    fun readiness(paper: ExamPaper): SectionReadiness =
        LevelSkillCheck.readinessOf(paper.reading.size, paper.listening.size, paper.writing.size, EXAM_SECTION_SIZE)

    fun countsLine(paper: ExamPaper): String =
        LevelSkillCheck.countsLine(paper.reading.size, paper.listening.size, paper.writing.size, EXAM_SECTION_SIZE)

    /** Builds a fixed-size paper from the available band questions, shuffled for this attempt. */
    fun paperFrom(check: LevelSkillCheckData, random: Random = Random.Default): ExamPaper {
        val reading = LevelSkillCheck.sampleForPaper(check.reading, EXAM_SECTION_SIZE, random)
            .map { it.shuffledOptions(random) }
        return ExamPaper(
            band = check.band,
            reading = reading,
            listening = LevelSkillCheck.sampleForPaper(check.listening, EXAM_SECTION_SIZE, random),
            writing = LevelSkillCheck.sampleForPaper(check.writing, EXAM_SECTION_SIZE, random),
        )
    }

    /** Builds one paper for [band] using only words the learner has unlocked. */
    fun paper(
        words: List<UnitWord>,
        dictionary: Dictionary,
        courseId: Int,
        band: String,
        random: Random = Random.Default,
    ): ExamPaper = paperFrom(LevelSkillCheck.build(words, dictionary, courseId, band, random), random)

    /** Every band for [courseId], in course order; optional papers are never required to progress. */
    fun papers(
        words: List<UnitWord>,
        dictionary: Dictionary,
        courseId: Int,
        random: Random = Random.Default,
    ): List<ExamPaper> = LevelStars.levelsForCourse(courseId).map { band ->
        paper(words, dictionary, courseId, band, random)
    }

    fun result(band: String, sectionResults: List<ExamSectionResult>): ExamResult =
        ExamResult(band = band, sections = sectionResults)
}
