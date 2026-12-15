package com.openlingo.app

import com.openlingo.app.domain.LevelStars
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LevelStarsTest {

    @Test
    fun percentBandsMapToTheRightStarCount() {
        assertEquals(3, LevelStars.starsForPercent(100))
        assertEquals(3, LevelStars.starsForPercent(95))
        assertEquals(2, LevelStars.starsForPercent(94))
        assertEquals(2, LevelStars.starsForPercent(85))
        assertEquals(1, LevelStars.starsForPercent(84))
        assertEquals(1, LevelStars.starsForPercent(70))
        assertEquals(0, LevelStars.starsForPercent(69))
        assertEquals(0, LevelStars.starsForPercent(0))
    }

    @Test
    fun oneStarLandsOnTheExistingPassBar() {
        // 70% is CHECKPOINT_PASS_PERCENT: earning a star == passing.
        assertEquals(1, LevelStars.starsForAttempt(7, 10))
        assertEquals(0, LevelStars.starsForAttempt(6, 10))
    }

    @Test
    fun bestEverNeverDropsWhenALaterAttemptIsWorse() {
        val attempts = listOf(95 to 100, 70 to 100, 88 to 100)
        assertEquals(3, LevelStars.bestStars(attempts))
    }

    @Test
    fun noAttemptsMeansNoStars() {
        assertEquals(0, LevelStars.bestStars(emptyList()))
    }

    @Test
    fun firstBandIsAlwaysOpenLaterBandsNeedThePreviousStar() {
        val bands = listOf("A1", "A2", "B1")
        assertTrue(LevelStars.isBandUnlocked("A1", bands, emptyMap()))
        assertFalse(LevelStars.isBandUnlocked("A2", bands, emptyMap()))
        assertTrue(LevelStars.isBandUnlocked("A2", bands, mapOf("A1" to 1)))
        assertFalse(LevelStars.isBandUnlocked("B1", bands, mapOf("A1" to 3, "A2" to 0)))
        assertTrue(LevelStars.isBandUnlocked("B1", bands, mapOf("A1" to 3, "A2" to 2)))
    }

    @Test
    fun unknownBandIsLocked() {
        val bands = listOf("A1", "A2", "B1")
        assertFalse(LevelStars.isBandUnlocked("N5", bands, mapOf("A1" to 3)))
        assertFalse(LevelStars.isBandUnlocked("BOGUS", bands, emptyMap()))
    }
}