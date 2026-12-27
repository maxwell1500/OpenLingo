package com.openlingo.app.data.fsrs

import com.openlingo.app.data.local.entities.VocabScheduleEntity
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

/**
 * Free Spaced Repetition Scheduler (FSRS-4.5) implementation.
 *
 * Ratings:
 * 1 = Again (forgot)
 * 2 = Hard (recalled with serious difficulty)
 * 3 = Good (recalled with normal effort)
 * 4 = Easy (recalled immediately / effortlessly)
 *
 * States:
 * 0 = New
 * 1 = Learning
 * 2 = Review
 * 3 = Relearning
 */
object FsrsScheduler {

    const val RATING_AGAIN = 1
    const val RATING_HARD = 2
    const val RATING_GOOD = 3
    const val RATING_EASY = 4

    const val AGAIN_INTERVAL_MS = 10L * 60_000L // 10-minute relearning step
    const val MAX_INTERVAL_DAYS = 36_500.0

    private const val REQUEST_RETENTION = 0.90
    private const val ONE_DAY_MS = 24 * 60 * 60 * 1000L

    // Default FSRS-4.5 parameter weights
    // The last two values are the hard/easy bonuses from the official ts-fsrs
    // FSRS-4.5 default table (0.2272 / 2.8755); the first fifteen stay as shipped.
    private val w = doubleArrayOf(
        0.4072, 1.1827, 3.1262, 15.4722, // initial stability for Again, Hard, Good, Easy
        7.2102, 0.5316, 1.0651, 0.0234,  // difficulty updates
        1.616, 0.1544, 1.0824,           // stability updates
        1.9813, 0.0953, 0.2975, 0.472,  // recall / retrievability
        0.2272, 2.8755                  // hard penalty / easy bonus
    )

    fun schedule(
        entity: VocabScheduleEntity,
        rating: Int,
        now: Long = System.currentTimeMillis(),
    ): VocabScheduleEntity {
        val clampedRating = rating.coerceIn(1, 4)
        val isNew = entity.state == 0 || entity.reps == 0

        val newDifficulty: Double
        val newStability: Double
        val newState: Int
        val newLapses = if (clampedRating == RATING_AGAIN && !isNew) entity.lapses + 1 else entity.lapses

        if (isNew) {
            newDifficulty = initDifficulty(clampedRating)
            newStability = initStability(clampedRating)
            newState = if (clampedRating == RATING_AGAIN) 1 else 2
        } else {
            val elapsedDays = if (entity.lastReview > 0L) {
                max(0.0, (now - entity.lastReview).toDouble() / ONE_DAY_MS)
            } else 0.0

            newDifficulty = nextDifficulty(entity.difficulty, clampedRating)

            if (clampedRating == RATING_AGAIN) {
                newStability = nextForgetStability(entity.difficulty, entity.stability, retrievability(entity.stability, elapsedDays))
                newState = 3 // Relearning
            } else {
                newStability = nextRecallStability(entity.difficulty, entity.stability, retrievability(entity.stability, elapsedDays), clampedRating)
                newState = 2 // Review
            }
        }
        val safeStability = if (newStability.isFinite() && newStability > 0.0) {
            min(MAX_INTERVAL_DAYS, newStability)
        } else {
            entity.stability.takeIf { it.isFinite() && it > 0.0 }?.coerceAtMost(MAX_INTERVAL_DAYS) ?: 0.1
        }

        val intervalDays = nextInterval(safeStability).coerceIn(1.0, MAX_INTERVAL_DAYS)
        val intervalMs = (intervalDays * ONE_DAY_MS).coerceAtMost(Long.MAX_VALUE.toDouble()).toLong()
        val deltaMs = if (clampedRating == RATING_AGAIN) {
            AGAIN_INTERVAL_MS
        } else {
            max(60_000L, intervalMs)
        }
        val dueTime = if (now > Long.MAX_VALUE - deltaMs) Long.MAX_VALUE else now + deltaMs
        val roundedDifficulty = (newDifficulty * 100.0).coerceIn(100.0, 1000.0).toLong() / 100.0
        val roundedStability = (safeStability * 100.0).coerceIn(0.0, MAX_INTERVAL_DAYS * 100.0).toLong() / 100.0

        return entity.copy(
            difficulty = roundedDifficulty,
            stability = roundedStability,
            reps = entity.reps + 1,
            lapses = newLapses,
            state = newState,
            lastReview = now,
            due = dueTime,
        )
    }

    private fun initDifficulty(rating: Int): Double {
        val d = w[4] - exp(w[5] * (rating - 1).toDouble()) + 1.0
        return min(10.0, max(1.0, d))
    }

    private fun initStability(rating: Int): Double {
        return max(0.1, w[rating - 1])
    }

    private fun nextDifficulty(d: Double, rating: Int): Double {
        val delta = -w[6] * (rating - 3).toDouble()
        val nextD = d + delta * ((10.0 - d) / 9.0)
        // FSRS mean reversion toward the initial Good difficulty: without it a
        // card at D=10 can never move again, because (10 - d) is zero there.
        val reverted = w[7] * initDifficulty(RATING_GOOD) + (1.0 - w[7]) * nextD
        return min(10.0, max(1.0, reverted)).let { if (it.isFinite()) it else d.coerceIn(1.0, 10.0) }
    }

    private fun retrievability(stability: Double, elapsedDays: Double): Double {
        if (stability <= 0.0) return 0.0
        return (1.0 + elapsedDays / (9.0 * stability)).pow(-1.0)
    }

    private fun nextRecallStability(d: Double, s: Double, r: Double, rating: Int): Double {
        val hardPenalty = if (rating == RATING_HARD) w[15] else 1.0
        val easyBonus = if (rating == RATING_EASY) w[16] else 1.0
        val sPrime = s * (1.0 + exp(w[8]) *
                (11.0 - d) *
                s.pow(-w[9]) *
                (exp((1.0 - r) * w[10]) - 1.0) *
                hardPenalty *
                easyBonus)
        return max(0.1, sPrime)
    }

    private fun nextForgetStability(d: Double, s: Double, r: Double): Double {
        val sPrime = w[11] * d.pow(-w[12]) * ((s + 1.0).pow(w[13]) - 1.0) * exp((1.0 - r) * w[14])
        return min(s, max(0.1, sPrime))
    }

    private fun nextInterval(stability: Double): Double {
        // Inverse of R = (1 + t / (9S))^-1 is t = 9S(1/R - 1). Dividing by 9
        // instead (the old code) made every interval 81x too short.
        val s = if (stability.isFinite()) max(0.1, min(MAX_INTERVAL_DAYS, stability)) else 0.1
        return min(MAX_INTERVAL_DAYS, max(1.0, 9.0 * s * ((1.0 / REQUEST_RETENTION) - 1.0)))
    }
}
