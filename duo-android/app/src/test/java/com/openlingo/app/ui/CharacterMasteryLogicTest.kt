package com.openlingo.app.ui

import androidx.compose.ui.geometry.Offset
import com.openlingo.app.data.local.character.KanaRepository
import com.openlingo.app.data.local.character.StrokePoint
import com.openlingo.app.data.local.entities.CharacterMasteryEntity
import com.openlingo.app.ui.components.isMemoryStrokeValid
import com.openlingo.app.ui.components.isStrokeTraceValid
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CharacterMasteryLogicTest {
    private val dayMs = 24L * 60L * 60L * 1000L

    @Test
    fun `statusFor distinguishes NEW, SEEN, LEARNING, DUE, and MASTERED`() {
        val now = 100L * dayMs
        assertEquals(CharacterStatus.NEW, CharacterMasteryLogic.statusFor(null, now))
        assertEquals(
            CharacterStatus.SEEN,
            CharacterMasteryLogic.statusFor(CharacterMasteryEntity("あ", "HIRAGANA", attempts = 0, masteredAt = now), now),
        )
        assertEquals(
            CharacterStatus.LEARNING,
            CharacterMasteryLogic.statusFor(CharacterMasteryEntity("あ", "HIRAGANA", attempts = 2, masteredAt = now), now),
        )
        assertEquals(
            CharacterStatus.MASTERED,
            CharacterMasteryLogic.statusFor(CharacterMasteryEntity("あ", "HIRAGANA", attempts = 3, masteredAt = now - dayMs / 2), now),
        )
        assertEquals(
            CharacterStatus.DUE,
            CharacterMasteryLogic.statusFor(CharacterMasteryEntity("あ", "HIRAGANA", attempts = 3, masteredAt = now - dayMs), now),
        )
        assertEquals(
            CharacterStatus.MASTERED,
            CharacterMasteryLogic.statusFor(CharacterMasteryEntity("あ", "HIRAGANA", attempts = 4, masteredAt = now - 2L * dayMs), now),
        )
        assertEquals(
            CharacterStatus.DUE,
            CharacterMasteryLogic.statusFor(CharacterMasteryEntity("あ", "HIRAGANA", attempts = 4, masteredAt = now - 3L * dayMs), now),
        )
    }

    @Test
    fun `guideModeForRep fades from GUIDED to FAINT to MEMORY and honors forceMemoryMode`() {
        assertEquals(TraceGuideMode.GUIDED, CharacterMasteryLogic.guideModeForRep(0))
        assertEquals(TraceGuideMode.FAINT, CharacterMasteryLogic.guideModeForRep(1))
        assertEquals(TraceGuideMode.MEMORY, CharacterMasteryLogic.guideModeForRep(2))
        assertEquals(TraceGuideMode.MEMORY, CharacterMasteryLogic.guideModeForRep(0, forceMemoryMode = true))
    }

    @Test
    fun `buildMemoryRunQueue prioritizes DUE over LEARNING over MASTERED over SEEN over NEW`() {
        val now = 100L * dayMs
        val chars = KanaRepository.hiraganaList.take(8)
        val mastery = mapOf(
            chars[0].character to CharacterMasteryEntity(chars[0].character, "HIRAGANA", attempts = 0, masteredAt = now), // SEEN
            chars[1].character to CharacterMasteryEntity(chars[1].character, "HIRAGANA", attempts = 3, masteredAt = now), // MASTERED
            chars[2].character to CharacterMasteryEntity(chars[2].character, "HIRAGANA", attempts = 1, masteredAt = now), // LEARNING
            chars[3].character to CharacterMasteryEntity(chars[3].character, "HIRAGANA", attempts = 3, masteredAt = now - 2L * dayMs), // DUE
        )
        val queue = CharacterMasteryLogic.buildMemoryRunQueue(chars, mastery, now, limit = 5)
        assertEquals(
            listOf(chars[3].character, chars[2].character, chars[1].character, chars[0].character, chars[4].character),
            queue.map { it.character },
        )
    }

    @Test
    fun `isMemoryStrokeValid accepts shifted and scaled correct stroke but rejects wrong direction or shape`() {
        val w = 300f
        val h = 300f
        val guide = listOf(StrokePoint(0.2f, 0.3f), StrokePoint(0.5f, 0.3f), StrokePoint(0.8f, 0.3f))

        // Drawn way lower and smaller than the hidden guide: fails strict trace, passes memory recall!
        val shiftedSmaller = listOf(Offset(20f, 220f), Offset(80f, 220f), Offset(140f, 220f))
        assertFalse(isStrokeTraceValid(shiftedSmaller, guide, w, h))
        assertTrue(isMemoryStrokeValid(shiftedSmaller, guide, w, h))

        // Backwards (right-to-left) must be rejected.
        val backwards = listOf(Offset(240f, 90f), Offset(150f, 90f), Offset(60f, 90f))
        assertFalse(isMemoryStrokeValid(backwards, guide, w, h))

        // Vertical instead of horizontal must be rejected.
        val vertical = listOf(Offset(150f, 60f), Offset(150f, 150f), Offset(150f, 240f))
        assertFalse(isMemoryStrokeValid(vertical, guide, w, h))

        // Tiny accidental tap must be rejected.
        val tiny = listOf(Offset(150f, 90f), Offset(160f, 90f))
        assertFalse(isMemoryStrokeValid(tiny, guide, w, h))
    }
}
