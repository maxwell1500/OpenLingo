package com.openlingo.app

import com.openlingo.app.data.local.entities.ExerciseTypeStatsEntity
import com.openlingo.app.ui.overallAccuracyPercent
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ProfileMetricsTest {

    @Test
    fun `no attempts has no accuracy to show`() {
        assertNull(overallAccuracyPercent(emptyList()))
        assertNull(overallAccuracyPercent(listOf(ExerciseTypeStatsEntity("SELECT", attempts = 0, correct = 0))))
    }

    @Test
    fun `accuracy aggregates correct over attempts across exercise types`() {
        val stats = listOf(
            ExerciseTypeStatsEntity("SELECT", attempts = 4, correct = 3),
            ExerciseTypeStatsEntity("WORD_BANK", attempts = 6, correct = 2),
        )
        assertEquals(50, overallAccuracyPercent(stats))
    }
}
