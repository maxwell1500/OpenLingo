package com.openlingo.app.domain

/**
 * Pure mastery-star logic for checkpoint gating. No Android or repository
 * dependencies — every input is a parameter, so it is unit-testable.
 *
 * A checkpoint attempt's accuracy maps to 0–3 stars (1★ sits on the existing
 * 70% pass bar, so "earned a star" and "passed" stay the same threshold). A
 * band's standing is the BEST stars ever earned there: replaying and scoring
 * worse never lowers it. The only way down is an explicit per-band reset. A
 * band's checkpoint opens once the band before it holds at least one star;
 * the first band is always open.
 */
internal object LevelStars {

    /** 3★ ≥95, 2★ ≥85, 1★ ≥70 (the checkpoint pass bar), else 0★. */
    fun starsForPercent(percent: Int): Int = when {
        percent >= 95 -> 3
        percent >= 85 -> 2
        percent >= 70 -> 1
        else -> 0
    }

    fun starsForAttempt(correct: Int, total: Int): Int =
        starsForPercent(if (total > 0) (correct * 100) / total else 0)

    /** Best-ever stars across every attempt at a band. No attempts → 0. */
    fun bestStars(attempts: List<Pair<Int, Int>>): Int =
        attempts.maxOfOrNull { (correct, total) -> starsForAttempt(correct, total) } ?: 0

    /**
     * A band's checkpoint is open when it is the first band, or when the band
     * immediately before it holds at least one star.
     * The first band (A1/N5) is intentionally open with zero lessons completed
     * so learners can test out immediately.
     */
    fun isBandUnlocked(band: String, orderedBands: List<String>, stars: Map<String, Int>): Boolean {
        val index = orderedBands.indexOf(band)
        if (index < 0) return false
        if (index == 0) return true
        return (stars[orderedBands[index - 1]] ?: 0) >= 1
    }

    /** Ordered checkpoint bands per course, matching each course's level structure. */
    fun levelsForCourse(courseId: Int): List<String> =
        if (courseId == 2) listOf("N5", "N4", "N3", "N2") else listOf("A1", "A2", "B1", "B2")
}