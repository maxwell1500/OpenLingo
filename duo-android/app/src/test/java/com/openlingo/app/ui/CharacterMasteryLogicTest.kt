package com.openlingo.app.ui

import com.openlingo.app.data.local.character.KanaRepository
import com.openlingo.app.data.local.entities.CharacterMasteryEntity
import org.junit.Assert.assertEquals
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
}
