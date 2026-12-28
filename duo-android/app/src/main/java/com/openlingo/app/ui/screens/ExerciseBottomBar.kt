package com.openlingo.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.ui.FeedbackState
import com.openlingo.app.ui.theme.isDark

// ExerciseBottomBar lives here (extracted from ExerciseScreen, god-file split).
@Composable
internal fun ExerciseBottomBar(
    feedback: FeedbackState?,
    correctAnswerFallback: String? = null,
    hasSelection: Boolean,
    isIntro: Boolean = false,
    isMatchPairs: Boolean = false,
    onCheck: () -> Unit,
    onContinue: () -> Unit,
    onReportIssue: (() -> Unit)? = null,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val correctBarBg = if (isDark) Color(0xFF14351F) else Color(0xFFD7FFB8)
    val correctAccent = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
    val correctSubAccent = if (isDark) Color(0xFF8BE28F) else Color(0xFF46A302)
    val bonusColor = if (isDark) Color(0xFFF6B26B) else Color(0xFFE67E22)

    val incorrectBarBg = if (isDark) Color(0xFF3E181B) else Color(0xFFFFDFE0)
    val incorrectAccent = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
    val answerChipBg = if (isDark) Color(0xFF1B3A26) else Color(0xFFDDF4DD)
    val answerChipText = if (isDark) Color(0xFFC8F7CE) else Color(0xFF1B5E20)
    val hintText = if (isDark) Color(0xFFFFC1C1) else Color(0xFF8A3A3A)
    val ruleTextColor = if (isDark) Color(0xFFE5BABA) else Color(0xFF7A5C5C)
    val linkColor = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = when (feedback) {
            is FeedbackState.Correct -> correctBarBg
            is FeedbackState.Incorrect -> incorrectBarBg
            null -> MaterialTheme.colorScheme.surface
            is FeedbackState.Intro -> MaterialTheme.colorScheme.surface
        },
        shadowElevation = 8.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            when (feedback) {
                is FeedbackState.Correct -> {
                    val visibleState = remember(feedback) {
                        MutableTransitionState(false).apply { targetState = true }
                    }
                    AnimatedVisibility(
                        visibleState = visibleState,
                        enter = scaleIn(animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)) + fadeIn(),
                    ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(text = "✓", fontSize = 24.sp, color = correctAccent, fontWeight = FontWeight.Bold)
                        Column {
                            Text(
                                text = "Nicely done!",
                                fontWeight = FontWeight.Bold,
                                color = correctAccent,
                                fontSize = 18.sp,
                            )
                            Text(
                                text = "+${feedback.pointsGained} XP",
                                fontSize = 13.sp,
                                color = correctSubAccent,
                            )
                            if (feedback.combo >= 3) {
                                Text(
                                    text = when {
                                        feedback.combo >= 7 -> "Legendary! 🏆"
                                        feedback.combo >= 5 -> "Unstoppable! ⚡"
                                        else -> "On fire! 🔥"
                                    },
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = bonusColor,
                                )
                            }
                            if (feedback.streakRepaired) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "🔥 Streak Repaired!",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = bonusColor,
                                )
                            }
                        }
                    }
                    }
                    Button(
                        onClick = onContinue,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                    ) {
                        Text(text = "CONTINUE", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
                is FeedbackState.Incorrect -> {
                    val visibleAnswer = feedback.correctAnswer.takeIf { it.isNotBlank() }
                        ?: correctAnswerFallback?.takeIf { it.isNotBlank() }
                        ?: "Answer unavailable — please report this question."
                    val visibleState = remember(feedback) {
                        MutableTransitionState(false).apply { targetState = true }
                    }
                    AnimatedVisibility(
                        visibleState = visibleState,
                        enter = scaleIn(animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)) + fadeIn(),
                    ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(text = "✕", fontSize = 24.sp, color = incorrectAccent, fontWeight = FontWeight.Bold)
                        // weight(1f): the hint is a full sentence, so the
                        // column has to wrap rather than push the ✕ off-screen.
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Correct answer",
                                fontWeight = FontWeight.Bold,
                                color = incorrectAccent,
                                fontSize = 16.sp,
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = answerChipBg,
                                border = androidx.compose.foundation.BorderStroke(1.dp, correctAccent),
                            ) {
                                Text(
                                    text = visibleAnswer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = answerChipText,
                                )
                            }
                            // WI-09: the error-specific sentence first — the
                            // rule the *picked* answer broke, derived from that
                            // option's errorTag and the challenge's focus. It
                            // answers the learner's actual mistake, which
                            // "Correct answer: X" on its own does not.
                            feedback.hint?.let { hint ->
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = hint,
                                    fontSize = 12.sp,
                                    lineHeight = 16.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = hintText,
                                )
                            }
                            // WI-04c: on a rule-bearing challenge the rule is
                            // restated here, so a typed answer that broke it is
                            // explained at the moment it was broken. The hint
                            // above and the rule below are the two halves:
                            // what you did wrong, and what the rule is.
                            feedback.ruleText?.let { rule ->
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = rule,
                                    fontSize = 12.sp,
                                    lineHeight = 16.sp,
                                    color = ruleTextColor,
                                )
                            }
                            onReportIssue?.let { report ->
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Report a content issue",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = linkColor,
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .clickable(role = Role.Button, onClick = report)
                                        .padding(vertical = 12.dp),
                                )
                            }
                        }
                    }
                    }
                    Button(
                        onClick = onContinue,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC0392B)),
                    ) {
                        Text(text = "CONTINUE", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
                null -> {
                    Button(
                        onClick = onCheck,
                        enabled = if (isIntro) true else hasSelection,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF2E9E6B),
                            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        ),
                    ) {
                        Text(
                            text = when {
                                isIntro -> "CONTINUE"
                                isMatchPairs && !hasSelection -> "MATCH ALL PAIRS"
                                else -> "CHECK"
                            },
                            fontWeight = FontWeight.Bold,
                            color = if (isIntro || hasSelection) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                is FeedbackState.Intro -> {
                    Button(
                        onClick = onContinue,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                    ) {
                        Text(text = "CONTINUE", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}
