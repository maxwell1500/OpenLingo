package com.openlingo.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.openlingo.app.data.local.character.JapaneseCharacter
import com.openlingo.app.data.local.character.StrokePoint
import kotlin.math.hypot

private fun strokePath(points: List<StrokePoint>, w: Float, h: Float): Path =
    Path().apply {
        if (points.isNotEmpty()) {
            moveTo(points[0].x * w, points[0].y * h)
            for (i in 1 until points.size) {
                lineTo(points[i].x * w, points[i].y * h)
            }
        }
    }

private fun distanceToSegment(p: Offset, a: Offset, b: Offset): Float {
    val dx = b.x - a.x
    val dy = b.y - a.y
    val lengthSquared = dx * dx + dy * dy
    if (lengthSquared == 0f) return hypot(p.x - a.x, p.y - a.y)
    val t = (((p.x - a.x) * dx + (p.y - a.y) * dy) / lengthSquared).coerceIn(0f, 1f)
    return hypot(p.x - (a.x + t * dx), p.y - (a.y + t * dy))
}

private fun distanceToPolyline(p: Offset, points: List<Offset>): Float {
    if (points.size == 1) return hypot(p.x - points[0].x, p.y - points[0].y)
    var best = Float.MAX_VALUE
    for (i in 0 until points.size - 1) {
        best = minOf(best, distanceToSegment(p, points[i], points[i + 1]))
    }
    return best
}

/**
 * A stroke is valid only when it starts/ends at the guide ends, stays near the
 * guide along its length, and covers most of the guide. Endpoint-only checks let
 * a straight scribble complete a curved stroke.
 */
internal fun isStrokeTraceValid(
    userPoints: List<Offset>,
    guidePoints: List<StrokePoint>,
    width: Float,
    height: Float,
): Boolean {
    if (userPoints.size < 2 || guidePoints.size < 2) return false
    val guide = guidePoints.map { Offset(it.x * width, it.y * height) }
    val unit = minOf(width, height)
    val endTolerance = 0.15f * unit
    if (hypot(userPoints.first().x - guide.first().x, userPoints.first().y - guide.first().y) >= endTolerance) return false
    if (hypot(userPoints.last().x - guide.last().x, userPoints.last().y - guide.last().y) >= endTolerance) return false

    val corridor = 0.18f * unit
    if (userPoints.any { distanceToPolyline(it, guide) > corridor }) return false
    val covered = guide.count { guidePoint -> distanceToPolyline(guidePoint, userPoints) <= corridor }
    return covered.toFloat() / guide.size >= 0.75f
}

@Composable
fun StrokeDrawingCanvas(
    character: JapaneseCharacter,
    completedStrokes: Int,
    onStrokeCompleted: (strokeIndex: Int) -> Unit,
    guideMode: com.openlingo.app.ui.TraceGuideMode = com.openlingo.app.ui.TraceGuideMode.GUIDED,
    peekGuide: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val currentStrokeIndex = completedStrokes
    val currentStroke = character.strokes.getOrNull(currentStrokeIndex)
    val effectiveMode = if (peekGuide) com.openlingo.app.ui.TraceGuideMode.GUIDED else guideMode

    // Current finger drawing path
    val userPoints = remember(character.character, currentStrokeIndex) { mutableStateListOf<Offset>() }

    val strokeDescription = when {
        currentStroke == null -> "Stroke drawing canvas for ${character.character}. All strokes completed."
        effectiveMode == com.openlingo.app.ui.TraceGuideMode.MEMORY ->
            "Draw '${character.romaji}' from memory. Stroke ${currentStrokeIndex + 1} of ${character.strokes.size}."
        else -> "Stroke drawing canvas for ${character.character}. Stroke ${currentStrokeIndex + 1} of ${character.strokes.size}."
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .semantics { contentDescription = strokeDescription }
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFFCFCFC))
            .border(2.dp, Color(0xFFE5E5E5), RoundedCornerShape(24.dp)),
        contentAlignment = Alignment.Center,
    ) {
        // Japanese 4-Quadrant practice grid (faint dashed lines)
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val unit = minOf(w, h)
            val completedWidth = unit * 0.058f
            val futureWidth = unit * 0.048f
            val guideWidth = unit * 0.062f
            val userWidth = unit * 0.058f

            // Cross dashed lines
            val dashEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
            drawLine(
                color = Color(0xFFE6E6E6),
                start = Offset(w / 2f, 0f),
                end = Offset(w / 2f, h),
                strokeWidth = 2f,
                pathEffect = dashEffect,
            )
            drawLine(
                color = Color(0xFFE6E6E6),
                start = Offset(0f, h / 2f),
                end = Offset(w, h / 2f),
                strokeWidth = 2f,
                pathEffect = dashEffect,
            )

            // 1. Draw all completed strokes in permanent dark Japanese ink
            for (i in 0 until minOf(completedStrokes, character.strokes.size)) {
                val stroke = character.strokes[i]
                if (stroke.points.size >= 2) {
                    drawPath(
                        path = strokePath(stroke.points, w, h),
                        color = Color(0xFF2B2B2B),
                        style = Stroke(
                            width = completedWidth,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round,
                        ),
                    )
                }
            }

            // 2. Draw future stroke outlines in faint light gray (hidden in MEMORY mode)
            if (effectiveMode != com.openlingo.app.ui.TraceGuideMode.MEMORY) {
                for (i in (completedStrokes + 1) until character.strokes.size) {
                    val stroke = character.strokes[i]
                    if (stroke.points.size >= 2) {
                        drawPath(
                            path = strokePath(stroke.points, w, h),
                            color = Color(0xFFDCDCDC),
                            style = Stroke(
                                width = futureWidth,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round,
                            ),
                        )
                    }
                }
            }

            // 3. Draw active stroke guide: full glowing path + start/end dots in GUIDED mode,
            //    dim outline only in FAINT mode, blank in MEMORY mode.
            if (currentStroke != null && currentStroke.points.size >= 2 &&
                effectiveMode != com.openlingo.app.ui.TraceGuideMode.MEMORY
            ) {
                val guidePath = strokePath(currentStroke.points, w, h)
                if (effectiveMode == com.openlingo.app.ui.TraceGuideMode.FAINT) {
                    drawPath(
                        path = guidePath,
                        color = Color(0xFFD2D2D2),
                        style = Stroke(
                            width = futureWidth,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round,
                        ),
                    )
                } else {
                    // Guide faint track
                    drawPath(
                        path = guidePath,
                        color = Color(0xFFCBE9FF),
                        style = Stroke(
                            width = guideWidth,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round,
                        ),
                    )

                    // Start node indicator circle (accent blue)
                    val startPos = Offset(currentStroke.points[0].x * w, currentStroke.points[0].y * h)
                    drawCircle(
                        color = Color(0xFF3D7EA6),
                        radius = unit * 0.045f,
                        center = startPos,
                    )
                    drawCircle(
                        color = Color.White,
                        radius = unit * 0.018f,
                        center = startPos,
                    )

                    // End target circle
                    val endPoint = currentStroke.points.last()
                    val endPos = Offset(endPoint.x * w, endPoint.y * h)
                    drawCircle(
                        color = Color(0xFF3D7EA6),
                        radius = unit * 0.028f,
                        center = endPos,
                        style = Stroke(width = unit * 0.009f),
                    )
                }
            }

            // 4. Draw active user dragging line (lively green ink)
            if (userPoints.size >= 2) {
                val userPath = Path().apply {
                    moveTo(userPoints[0].x, userPoints[0].y)
                    for (i in 1 until userPoints.size) {
                        lineTo(userPoints[i].x, userPoints[i].y)
                    }
                }
                drawPath(
                    path = userPath,
                    color = Color(0xFF2E9E6B),
                    style = Stroke(
                        width = userWidth,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round,
                    ),
                )
            }
        }

        // Pointer input handler for gesture tracking and stroke verification
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(character.character, currentStrokeIndex) {
                    if (currentStroke == null) return@pointerInput

                    detectDragGestures(
                        onDragStart = { offset ->
                            userPoints.clear()
                            userPoints.add(offset)
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            userPoints.add(change.position)
                        },
                        onDragEnd = {
                            if (userPoints.isNotEmpty()) {
                                val w = size.width.toFloat()
                                val h = size.height.toFloat()
                                if (isStrokeTraceValid(userPoints.toList(), currentStroke.points, w, h)) {
                                    onStrokeCompleted(currentStrokeIndex)
                                }
                            }
                            userPoints.clear()
                        },
                        onDragCancel = {
                            userPoints.clear()
                        }
                    )
                }
        )
    }
}
