package com.openlingo.app.ui

import com.openlingo.app.data.local.entities.ExerciseTypeStatsEntity

/**
 * Overall answer accuracy across every exercise type, from the same attempt
 * counters the Profile tab's per-type breakdown reads. With no attempts yet it
 * reports null so the UI can show that there is no accuracy to display.
 */
fun overallAccuracyPercent(stats: List<ExerciseTypeStatsEntity>): Int? {
    val attempts = stats.sumOf { it.attempts }
    val correct = stats.sumOf { it.correct }
    return if (attempts > 0) (correct * 100) / attempts else null
}
