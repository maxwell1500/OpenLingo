package com.openlingo.app

import com.openlingo.app.data.local.character.KanaRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class KanaStrokeDataTest {

    @Test
    fun `all kana have smooth normalized stroke paths`() {
        val all = KanaRepository.hiraganaList + KanaRepository.katakanaList
        assertEquals(92, all.size)
        all.forEach { character ->
            assertTrue("no strokes for ${character.character}", character.strokes.isNotEmpty())
            character.strokes.forEachIndexed { index, stroke ->
                assertEquals(index + 1, stroke.strokeNumber)
                assertTrue(
                    "${character.character} stroke ${stroke.strokeNumber} needs at least two points",
                    stroke.points.size >= 2,
                )
                stroke.points.forEach { point ->
                    assertTrue(point.x in 0f..1f && point.y in 0f..1f)
                    assertTrue(point.x.isFinite() && point.y.isFinite())
                }
            }
        }
    }

    @Test
    fun `curved strokes carry dense curves instead of a few straight segments`() {
        val a = KanaRepository.hiraganaList.first { it.character == "あ" }
        assertEquals(3, a.strokes.size)
        assertTrue(
            "あ's curved stroke should be sampled into many points",
            a.strokes.any { it.points.size > 10 },
        )
        val totalPoints = (KanaRepository.hiraganaList + KanaRepository.katakanaList)
            .sumOf { character -> character.strokes.sumOf { it.points.size } }
        assertTrue("expected dense stroke geometry, got $totalPoints points", totalPoints > 5000)
    }
}
