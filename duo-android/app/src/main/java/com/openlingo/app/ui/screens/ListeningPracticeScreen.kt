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
import com.openlingo.app.ui.ListeningPractice
import com.openlingo.app.ui.ListeningPrompt
import com.openlingo.app.ui.WritingGrade
import com.openlingo.app.ui.theme.isDark

/**
 * Offline listening dictation: play a bundled sentence clip (or TTS fallback),
 * type what you hear, and grade locally with accent/punctuation tolerance.
 */
@Composable
fun ListeningPracticeScreen(
    prompts: List<ListeningPrompt>,
    onPlayVoice: (String, String?) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val accentAmber = if (isDark) Color(0xFFE9C46A) else Color(0xFF8C6B1F)
    val accentGreen = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
    val accentRed = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
    var index by remember { mutableIntStateOf(0) }
    var input by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf<WritingGrade?>(null) }
    var revealed by remember { mutableStateOf(false) }
    var completed by remember { mutableStateOf(false) }
    val current = prompts.getOrNull(index.coerceIn(0, (prompts.size - 1).coerceAtLeast(0)))

    fun resetProgress() {
        index = 0
        input = ""
        grade = null
        revealed = false
        completed = false
    }

    fun next() {
        if (index < prompts.size - 1) {
            index++
            input = ""
            grade = null
            revealed = false
        } else {
            completed = true
        }
    }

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
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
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
            Text(
                text = "Listening practice",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        }

        if (current == null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("No clips unlocked yet", fontWeight = FontWeight.Bold)
                    Text(
                        "Finish a lesson to unlock audio for listening dictation.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        } else if (completed) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Session complete!",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E9E6B),
                    )
                    Text(
                        text = "You finished all ${prompts.size} clip${if (prompts.size == 1) "" else "s"}.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Button(
                        onClick = { resetProgress() },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                    ) {
                        Text("Practice again")
                    }
                    Button(
                        onClick = { onBack() },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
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
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = "LISTEN AND TYPE WHAT YOU HEAR",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentAmber,
                    )
                    Text(
                        text = "Play the clip, then write the sentence you hear.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Button(
                        onClick = { onPlayVoice(current.audioSrc ?: "", current.sentence) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                    ) {
                        Text("🔊 Play audio")
                    }
                }
            }

            OutlinedTextField(
                value = input,
                onValueChange = {
                    input = it
                    if (grade != null) grade = null
                },
                label = { Text("Type what you heard") },
                singleLine = true,
                enabled = grade != WritingGrade.CORRECT && !revealed,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(
                    onDone = {
                        if (grade != WritingGrade.CORRECT && !revealed) {
                            grade = ListeningPractice.grade(current, input)
                        }
                    },
                ),
                modifier = Modifier.fillMaxWidth(),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = { grade = ListeningPractice.grade(current, input) },
                    enabled = grade != WritingGrade.CORRECT && !revealed,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text("Check")
                }
                Button(
                    onClick = { revealed = true; grade = WritingGrade.WRONG },
                    enabled = grade != WritingGrade.CORRECT && !revealed,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                ) {
                    Text("Show answer", color = Color.White)
                }
            }

            when (grade) {
                WritingGrade.CORRECT -> Text(
                    text = "✓ Correct!",
                    color = accentGreen,
                    fontWeight = FontWeight.Bold,
                )
                WritingGrade.EMPTY -> Text(
                    text = "Type what you heard first.",
                    color = accentAmber,
                    fontSize = 13.sp,
                )
                WritingGrade.WRONG -> Text(
                    text = if (revealed) {
                        "Answer: ${current.sentence}"
                    } else {
                        "Not quite — play it again and check the words you missed."
                    },
                    color = accentRed,
                    fontSize = 14.sp,
                )
                null -> Unit
            }

            if (grade == WritingGrade.CORRECT || revealed) {
                Button(
                    onClick = { next() },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                ) {
                    Text(if (index >= prompts.size - 1) "Finish" else "Next")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "${index + 1} / ${prompts.size}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp,
                )
                Text(
                    text = "Dictation • graded locally",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp,
                )
            }
        }
    }
}
