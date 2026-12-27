package com.openlingo.app.data.fsrs

import com.openlingo.app.data.local.entities.VocabScheduleEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FsrsSchedulerTest {

    private val baseItem = VocabScheduleEntity(
        id = "es:hola",
        language = "es",
        foreign = "Hola",
        translation = "Hello",
        category = "Spanish Essentials",
        difficulty = 5.0,
        stability = 2.0,
        reps = 0,
        lapses = 0,
        state = 0,
        lastReview = 0L,
        due = 0L,
    )

    @Test
    fun `first review with Good transitions from New to Review with increased stability`() {
        val now = 1_000_000_000L
        val scheduled = FsrsScheduler.schedule(baseItem, FsrsScheduler.RATING_GOOD, now)

        assertEquals(1, scheduled.reps)
        assertEquals(0, scheduled.lapses)
        assertEquals(2, scheduled.state) // Review state
        assertEquals(now, scheduled.lastReview)
        assertTrue(scheduled.due > now)
        assertTrue("Stability should be > 0.5", scheduled.stability > 0.5)
    }

    @Test
    fun `rating Again on learned item triggers Relearning state and increases lapses`() {
        val now = 1_000_000_000L
        val learned = baseItem.copy(reps = 3, state = 2, stability = 10.0, difficulty = 4.0, lastReview = now - 86400000L)
        val scheduled = FsrsScheduler.schedule(learned, FsrsScheduler.RATING_AGAIN, now)

        assertEquals(4, scheduled.reps)
        assertEquals(1, scheduled.lapses)
        assertEquals(3, scheduled.state) // Relearning state
        assertTrue("Stability should decrease on forget", scheduled.stability < learned.stability)
        assertEquals("Again must schedule short relearning step", now + FsrsScheduler.AGAIN_INTERVAL_MS, scheduled.due)
    }

    @Test
    fun `rating Easy produces larger stability than rating Good`() {
        val now = 1_000_000_000L
        val good = FsrsScheduler.schedule(baseItem, FsrsScheduler.RATING_GOOD, now)
        val easy = FsrsScheduler.schedule(baseItem, FsrsScheduler.RATING_EASY, now)

        assertTrue(easy.stability > good.stability)
        assertTrue(easy.due >= good.due)
    }

    @Test
    fun `a learned card rated Hard or Easy schedules without crashing`() {
        val now = 1_000_000_000L
        val learned = baseItem.copy(
            reps = 3,
            state = 2,
            stability = 10.0,
            difficulty = 4.0,
            lastReview = now - 86_400_000L,
        )

        listOf(FsrsScheduler.RATING_HARD, FsrsScheduler.RATING_EASY).forEach { rating ->
            val scheduled = FsrsScheduler.schedule(learned, rating, now)
            assertEquals(4, scheduled.reps)
            assertEquals(2, scheduled.state)
            assertTrue(scheduled.stability > 0.0)
            assertTrue(scheduled.due > now)
        }
    }

    @Test
    fun `a learned Easy review keeps more stability than Good`() {
        val now = 1_000_000_000L
        val learned = baseItem.copy(
            reps = 3,
            state = 2,
            stability = 10.0,
            difficulty = 4.0,
            lastReview = now - 86_400_000L,
        )

        val good = FsrsScheduler.schedule(learned, FsrsScheduler.RATING_GOOD, now)
        val easy = FsrsScheduler.schedule(learned, FsrsScheduler.RATING_EASY, now)
        assertTrue("Easy must keep more stability than Good", easy.stability > good.stability)
        assertTrue("Easy must schedule further out than Good", easy.due > good.due)
    }

    @Test
    fun `a new Easy card schedules well beyond one day`() {
        val now = 1_000_000_000L
        val scheduled = FsrsScheduler.schedule(baseItem, FsrsScheduler.RATING_EASY, now)
        // S=15.47d at 90% retention -> interval = 9S(1/0.9 - 1) ~= 15.5 days.
        // The old divide-by-9 bug clamped this to the 1-day floor.
        assertTrue(scheduled.due >= now + 14L * 86_400_000L)
    }

    @Test
    fun `difficulty at maximum still moves after an Easy review`() {
        val now = 1_000_000_000L
        val maxed = baseItem.copy(
            reps = 3,
            state = 2,
            stability = 10.0,
            difficulty = 10.0,
            lastReview = now - 86_400_000L,
        )
        val scheduled = FsrsScheduler.schedule(maxed, FsrsScheduler.RATING_EASY, now)
        // Mean reversion (w[7]) pulls D off the 10.0 ceiling; without it the
        // (10 - d) factor is zero there and difficulty sticks forever.
        assertTrue(scheduled.difficulty < 10.0)
    }

    @Test
    fun `repeated Easy reviews never overflow due and cap interval at 36500 days`() {
        val oneDayMs = 86_400_000L
        val maxIntervalMs = 36_500L * oneDayMs
        var now = 1_700_000_000_000L
        var card = baseItem

        repeat(50) { step ->
            val scheduled = FsrsScheduler.schedule(card, FsrsScheduler.RATING_EASY, now)
            assertTrue("due overflowed negative on step $step: ${scheduled.due}", scheduled.due > 0L)
            assertTrue("due moved backward on step $step: ${scheduled.due} < $now", scheduled.due >= now)
            assertTrue(
                "interval exceeded 36500 days on step $step: ${(scheduled.due - now) / oneDayMs} days",
                scheduled.due - now <= maxIntervalMs,
            )
            assertTrue("stability non-finite on step $step: ${scheduled.stability}", scheduled.stability.isFinite() && scheduled.stability > 0.0)
            assertTrue("difficulty out of bounds on step $step: ${scheduled.difficulty}", scheduled.difficulty.isFinite() && scheduled.difficulty in 1.0..10.0)
            card = scheduled
            now = scheduled.due
        }
    }
}
