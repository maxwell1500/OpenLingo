package com.openlingo.app.ui

import com.openlingo.app.data.local.curriculum.LatinAmericanSpanishData

/**
 * Pure session-planning logic extracted from MainViewModel (god-file split):
 * which units a level draws on, placement bands, and placement outcomes.
 * No Android or repository dependencies - every input is a parameter.
 */
internal object SessionLogic {

    const val PLACEMENT_B1_PERCENT = 90
    const val PLACEMENT_ADVANCED_PERCENT = 80
    const val PLACEMENT_PARTIAL_PERCENT = 50
    /**
     * Maps a CEFR/JLPT level name to the unit IDs that belong to it.
     *
     * Spanish units are 10-19 and 30-37, Japanese units are 20-29 and 40-47, and
     * the courses never share a unit id, so the level->unit map has to branch on
     * the course. B1 is everything from the irregular preterite onward (units
     * 30-37): the past perfect, the conditional and its connectives in 30-31,
     * then the subjunctive, the imperative, the object and reflexive pronouns
     * and gustar in 32-33, the subjunctive perfect, reported speech and por/para
     * in 34-35, and the themed vocabulary of 36-37 (the body, the home, food and
     * shopping in 36; travel, the city and the workplace in 37). A2 stays where
     * it was, on the regular preterite and imperfecto of units 18-19. N4 is
     * likewise the whole intermediate block: te-form, requests and potential in
     * 28-29, the past, the plain-vs-polite register, the adjective classes,
     * ability, opinion and the giving trio in 40-41, the passive, the causative
     * and the relative clause in 42-43, the three conditionals, the polite
     * volitional, keigo and the readings of られる in 44-45, and the themed
     * vocabulary of 46-47 (the shop, prices and the home in 46; the train, work,
     * the week and the weather in 47) alongside 〜なければなりません, 〜てもいい
     * and 〜たことがあります.
     *
     * Units 36-37 and 46-47 add no held-out items, so the checkpoint pools stay
     * at A2 4, B1 8 and N4 10 and are still drawn from units 30-31 and 28-29/40-41.
     */
    fun getUnitIdsForLevel(courseId: Int, level: String): List<Int> {
        val offset = if (courseId == 3) 1000 else 0
        val spanish = courseId == 1 || courseId == 3
        return when (level) {
            "A1" -> if (spanish) listOf(10, 11, 12, 13, 14, 15, 16, 17).map { it + offset } else emptyList()
            "A2" -> if (spanish) listOf(18, 19).map { it + offset } else emptyList()
            "B1" -> if (spanish) listOf(30, 31, 32, 33, 34, 35, 36, 37).map { it + offset } else emptyList()
            "B2" -> if (spanish) listOf(50, 51, 54, 55, 60, 61, 62, 63, 64, 65).map { it + offset } else emptyList()
            "N5" -> if (courseId == 2) listOf(20, 21, 22, 23, 24, 25, 26, 27) else emptyList()
            "N4" -> if (courseId == 2) listOf(28, 29, 40, 41, 42, 43, 44, 45, 46, 47) else emptyList()
            "N3" -> if (courseId == 2) listOf(48, 49, 52, 53, 56, 57) else emptyList()
            "N2" -> if (courseId == 2) listOf(58) else emptyList()
            else -> emptyList()
        }
    }

    /**
     * The bands a placement run draws from, and each band's quota, per course.
     * A course the app does not know has no bands: the caller turns that into a
     * visible "unavailable" instead of silently drawing the Japanese pool.
     */
    fun placementBands(courseId: Int): List<Pair<String, Int>> = when (courseId) {
        1, 3 -> listOf("A1" to 12, "A2" to 8, "B1" to 5)
        2 -> listOf("N5" to 14, "N4" to 11)
        else -> error("placement has no band map for course $courseId")
    }

    /**
     * The tier a placement score earns, and the units the unlock completes.
     *
     * One source of truth: [applyPlacementScore] fast-forwards [PlacementOutcome.units]
     * and the result screen shows [PlacementOutcome.label], so a 70-79% run can no
     * longer be shown as a pass into a tier it did not reach. An unknown course
     * fails closed rather than borrowing another course's levels.
     */
    internal fun placementOutcome(courseId: Int, correct: Int, total: Int): PlacementOutcome {
        val percent = if (total > 0) (correct * 100) / total else 0
        val level = when (courseId) {
            1, 3 -> "A1"
            2 -> "N5"
            else -> error("placement has no fast-forward level for course $courseId")
        }
        val units = getUnitIdsForLevel(courseId, level)
        return when {
            (courseId == 1 || courseId == 3) && percent >= PLACEMENT_B1_PERCENT -> PlacementOutcome(
                label = "B1",
                units = units + getUnitIdsForLevel(courseId, "A2"),
            )
            percent >= PLACEMENT_ADVANCED_PERCENT -> PlacementOutcome(
                label = if (courseId == 2) "N4" else "A2",
                units = units,
            )
            percent >= PLACEMENT_PARTIAL_PERCENT -> PlacementOutcome(
                label = if (courseId == 2) "mid-N5" else "mid-A1",
                units = units.take(units.size / 2),
            )
            else -> PlacementOutcome(label = level, units = emptyList())
        }
    }

}
