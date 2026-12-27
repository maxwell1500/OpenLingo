package com.openlingo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.ui.SkillCheck
import com.openlingo.app.ui.SkillCheckKind
import com.openlingo.app.ui.SkillCheckQuestion
import com.openlingo.app.ui.WritingGrade
import com.openlingo.app.ui.theme.isDark

/**
 * Short local skills check mixing typed production and listening dictation.
 * Nothing is persisted: the result is a study snapshot, not a checkpoint score.
 */
@Composable
fun SkillCheckScreen(
    questions: List<SkillCheckQuestion>,
    onPlayVoice: (String, String?) -> Unit,
    onBack: () -> Unit,
    lastScore: com.openlingo.app.data.local.entities.CheckpointScoreEntity? = null,
    onFinish: (Int, Int) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val accentGreen = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
    val accentRed = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
    val accentAmber = if (isDark) Color(0xFFE9C46A) else Color(0xFF8C6B1F)
    var index by remember { mutableIntStateOf(0) }
    var input by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf<WritingGrade?>(null) }
    var emptyWarning by remember { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }
    var answered by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    val current = questions.getOrNull(index)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(
                modifier = Modifier
                    .defaultMinSize(minHeight = 48.dp)
                    .clickable(role = Role.Button, onClick = onBack),
                contentAlignment = Alignment.CenterStart,
            ) {
                Text(
                    text = "← Practice",
                    color = accentBlue,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                )
            }
            Text("Skills check", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        if (questions.isEmpty()) {
            EmptyState("Not enough unlocked words yet", "Finish a lesson to unlock words for a skills check.")
        } else if (finished || current == null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text("📊", fontSize = 40.sp)
                    Text("Skills check complete", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(
                        text = "$correctCount / ${questions.size} correct",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = accentGreen,
                    )
                    Text(
                        text = "This is a study snapshot; your checkpoint scores are unaffected.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    lastScore?.let { saved ->
                        Text(
                            text = "Saved locally: ${saved.correct}/${saved.total}",
                            style = MaterialTheme.typography.bodySmall,
                            color = accentBlue,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                    Button(
                        onClick = { onBack() },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                    ) {
                        Text("Back to Practice")
                    }
                }
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = when (current.kind) {
                            SkillCheckKind.WRITING -> "WRITE THE WORD"
                            SkillCheckKind.DICTATION -> "LISTEN AND TYPE WHAT YOU HEAR"
                        },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentBlue,
                    )
                    Text(
                        text = current.prompt,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                    )
                    if (current.kind == SkillCheckKind.DICTATION) {
                        Button(
                            onClick = { onPlayVoice(current.audioSrc ?: "", current.sentence) },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                        ) {
                            Text("🔊 Play audio")
                        }
                    }
                }
            }

            OutlinedTextField(
                value = input,
                onValueChange = {
                    input = it
                    if (!answered) {
                        grade = null
                        emptyWarning = false
                    }
                },
                label = { Text(if (current.kind == SkillCheckKind.WRITING) "Type the target word" else "Type what you heard") },
                enabled = !answered,
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(
                    onDone = {
                        if (!answered) {
                            val g = SkillCheck.grade(current, input)
                            if (g == WritingGrade.EMPTY) {
                                emptyWarning = true
                            } else {
                                emptyWarning = false
                                grade = g
                                answered = true
                                if (g == WritingGrade.CORRECT) correctCount++
                            }
                        }
                    },
                ),
                modifier = Modifier.fillMaxWidth(),
            )

            if (!answered) {
                if (emptyWarning) {
                    Text(
                        text = "Type an answer first.",
                        color = accentAmber,
                        fontSize = 13.sp,
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = {
                            val g = SkillCheck.grade(current, input)
                            if (g == WritingGrade.EMPTY) {
                                emptyWarning = true
                            } else {
                                emptyWarning = false
                                grade = g
                                answered = true
                                if (g == WritingGrade.CORRECT) correctCount++
                            }
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                    ) {
                        Text("Check")
                    }
                    Button(
                        onClick = {
                            emptyWarning = false
                            grade = WritingGrade.WRONG
                            answered = true
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                    ) {
                        Text("Skip")
                    }
                }
            }

            if (answered) {
                Text(
                    text = if (grade == WritingGrade.CORRECT) "✓ Correct!" else "Answer: ${if (current.kind == SkillCheckKind.WRITING) current.term else current.sentence}",
                    color = if (grade == WritingGrade.CORRECT) accentGreen else accentRed,
                    fontWeight = FontWeight.SemiBold,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (current.kind == SkillCheckKind.DICTATION) {
                        Button(
                            onClick = { onPlayVoice(current.audioSrc ?: "", current.sentence) },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                        ) {
                            Text("Replay")
                        }
                    }
                    Button(
                        onClick = {
                            if (index + 1 < questions.size) {
                                index++
                                input = ""
                                grade = null
                                emptyWarning = false
                                answered = false
                            } else {
                                onFinish(correctCount, questions.size)
                                finished = true
                            }
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                    ) {
                        Text(if (index + 1 < questions.size) "Next" else "See result")
                    }
                }
            }

            Text(
                text = "Question ${index + 1} / ${questions.size}",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 13.sp,
            )
        }
    }
}

@Composable
private fun EmptyState(title: String, detail: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(detail, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
