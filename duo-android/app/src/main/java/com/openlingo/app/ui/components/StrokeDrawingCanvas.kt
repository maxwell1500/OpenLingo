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

@Composable
fun StrokeDrawingCanvas(
    character: JapaneseCharacter,
    completedStrokes: Int,
    onStrokeCompleted: (strokeIndex: Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val currentStrokeIndex = completedStrokes
    val currentStroke = character.strokes.getOrNull(currentStrokeIndex)

    // Current finger drawing path
    val userPoints = remember(character.character, currentStrokeIndex) { mutableStateListOf<Offset>() }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1f)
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

            // 2. Draw future stroke outlines in faint light gray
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

            // 3. Draw active stroke guide (cyan/blue glowing path with directional numbered circle)
            if (currentStroke != null && currentStroke.points.size >= 2) {
                val guidePath = strokePath(currentStroke.points, w, h)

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

                                val startGuide = Offset(
                                    currentStroke.points.first().x * w,
                                    currentStroke.points.first().y * h
                                )
                                val endGuide = Offset(
                                    currentStroke.points.last().x * w,
                                    currentStroke.points.last().y * h
                                )

                                val userStart = userPoints.first()
                                val userEnd = userPoints.last()

                                val startDist = hypot(userStart.x - startGuide.x, userStart.y - startGuide.y)
                                val endDist = hypot(userEnd.x - endGuide.x, userEnd.y - endGuide.y)

                                val tolerance = 0.15f * minOf(size.width, size.height)
                                val isStartClose = startDist < tolerance
                                val isEndClose = endDist < tolerance

                                if (isStartClose && isEndClose && userPoints.size >= 4) {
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
