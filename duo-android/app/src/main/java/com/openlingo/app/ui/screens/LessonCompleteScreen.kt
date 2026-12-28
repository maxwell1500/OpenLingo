package com.openlingo.app.ui.screens

import android.provider.Settings
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun rememberReduceMotion(): Boolean {
    val context = LocalContext.current
    return remember(context) {
        try {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f,
            ) == 0f
        } catch (_: Exception) {
            false
        }
    }
}

// -------------------------------------------------------------------------
// Screen 3: Lesson Complete (Celebration, XP Earned, Saved Locally)
// -------------------------------------------------------------------------

@Composable
internal fun LessonCompleteScreen(
    pointsGained: Int,
    perfectBonus: Int,
    onContinue: () -> Unit,
    onNextLesson: (() -> Unit)? = null,
) {
    val reduceMotion = rememberReduceMotion()
    // XP count-up dopamine: 0 -> pointsGained over ~1s (instant when Reduce Motion is enabled).
    var shownXp by remember(pointsGained, reduceMotion) {
        mutableIntStateOf(if (reduceMotion) pointsGained else 0)
    }
    LaunchedEffect(pointsGained, reduceMotion) {
        if (reduceMotion) {
            shownXp = pointsGained
            return@LaunchedEffect
        }
        val durationNanos = 1_000_000_000L
        val startNanos = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            val fraction = ((now - startNanos).toFloat() / durationNanos).coerceIn(0f, 1f)
            shownXp = (pointsGained * fraction).toInt()
            if (fraction >= 1f) break
        }
    }
    // Trophy pop-in with a bouncy spring.
    var trophyArrived by remember { mutableStateOf(reduceMotion) }
    LaunchedEffect(Unit) { trophyArrived = true }
    val trophyScale by animateFloatAsState(
        targetValue = if (trophyArrived || reduceMotion) 1f else 0.3f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "trophy",
    )
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .scale(trophyScale)
                    .background(Color(0xFFE8A93C), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = "🏆", fontSize = 60.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Lesson Complete!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E9E6B),
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "+$shownXp XP earned",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFE8A93C),
                textAlign = TextAlign.Center,
            )
            if (perfectBonus > 0) {
                Text(
                    text = "✨ FLAWLESS! +$perfectBonus bonus XP",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE67E22),
                    textAlign = TextAlign.Center,
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            if (onNextLesson != null) {
                Button(
                    onClick = onNextLesson,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                ) {
                    Text(text = "NEXT LESSON", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White)
                }
                Spacer(modifier = Modifier.height(8.dp))
                androidx.compose.material3.TextButton(
                    onClick = onContinue,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                ) {
                    Text(text = "BACK TO MAP", fontWeight = FontWeight.SemiBold)
                }
            } else {
                Button(
                    onClick = onContinue,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                ) {
                    Text(text = "CONTINUE LEARNING", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White)
                }
            }
        }
        // Confetti rain overlay (pure Canvas, ~2.5s, zero dependencies).
        CelebrationConfetti(modifier = Modifier.fillMaxSize())
    }
}

private data class ConfettiParticle(
    val x: Float,
    val y0: Float,
    val speed: Float,
    val size: Float,
    val color: Color,
    val drift: Float,
)

@Composable
internal fun CelebrationConfetti(modifier: Modifier = Modifier) {
    if (rememberReduceMotion()) return
    var progress by remember { mutableFloatStateOf(0f) }
    val particles = remember {
        val rng = kotlin.random.Random(System.currentTimeMillis())
        val palette = listOf(
            Color(0xFF2E9E6B), Color(0xFF3D7EA6), Color(0xFFE8A93C),
            Color(0xFFC0392B), Color(0xFFCE82FF), Color(0xFFE67E22),
        )
        List(90) {
            ConfettiParticle(
                x = rng.nextFloat(),
                y0 = -rng.nextFloat() * 0.25f,
                speed = 0.35f + rng.nextFloat() * 0.45f,
                size = 8f + rng.nextFloat() * 14f,
                color = palette[rng.nextInt(palette.size)],
                drift = (rng.nextFloat() - 0.5f) * 0.2f,
            )
        }
    }
    LaunchedEffect(Unit) {
        val durationNanos = 2_500_000_000L
        val startNanos = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            val next = ((now - startNanos).toFloat() / durationNanos).coerceIn(0f, 1f)
            progress = next
            if (next >= 1f) break
        }
    }
    if (progress < 1f) {
        Canvas(modifier = modifier) {
            val t = progress
            particles.forEach { p ->
                val y = (p.y0 + t * p.speed) % 1.2f
                drawCircle(
                    color = p.color,
                    radius = p.size,
                    center = androidx.compose.ui.geometry.Offset(
                        x = (p.x + t * p.drift + 1f) % 1f * size.width,
                        y = y * size.height,
                    ),
                    alpha = 1f - t * t,
                )
            }
        }
    }
}
