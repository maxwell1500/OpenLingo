package com.openlingo.app

import androidx.compose.ui.geometry.Offset
import com.openlingo.app.data.local.character.KanaRepository
import com.openlingo.app.ui.components.isStrokeTraceValid
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StrokeValidationTest {

    private val width = 500f
    private val height = 500f
    private val curvedGuide = KanaRepository.hiraganaList.first { it.character == "あ" }.strokes[2].points

    private fun guideOffsets() = curvedGuide.map { Offset(it.x * width, it.y * height) }

    @Test
    fun `a trace that follows the guide path is accepted`() {
        val points = guideOffsets()
        assertTrue(isStrokeTraceValid(points, curvedGuide, width, height))
        val jittered = points.mapIndexed { index, point ->
            val wobble = if (index % 2 == 0) 3f else -3f
            Offset(point.x + wobble, point.y + wobble)
        }
        assertTrue(isStrokeTraceValid(jittered, curvedGuide, width, height))
    }

    @Test
    fun `a straight shortcut between the endpoints is rejected`() {
        val guide = guideOffsets()
        val points = (0..9).map { step ->
            val t = step / 9f
            Offset(
                guide.first().x + (guide.last().x - guide.first().x) * t,
                guide.first().y + (guide.last().y - guide.first().y) * t,
            )
        }
        assertFalse(isStrokeTraceValid(points, curvedGuide, width, height))
    }

    @Test
    fun `missing samples or wrong endpoints are rejected`() {
        val guide = guideOffsets()
        assertFalse(isStrokeTraceValid(guide.take(3), curvedGuide, width, height))
        assertFalse(isStrokeTraceValid(guide.drop(guide.size / 2), curvedGuide, width, height))
        assertFalse(
            isStrokeTraceValid(guide.map { Offset(it.x + 100f, it.y) }, curvedGuide, width, height),
        )
    }
}
