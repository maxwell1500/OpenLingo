package com.openlingo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.ui.WritingGrade
import com.openlingo.app.ui.WritingPractice
import com.openlingo.app.ui.WritingPrompt

/**
 * Offline typed production practice: see the English gloss and type the target
 * word. Grading tolerates case, punctuation, accents and a leading Spanish
 * article, and accepts a Japanese reading as well as the written form.
 */
@Composable
fun WritingPracticeScreen(
    prompts: List<WritingPrompt>,
    onPlayVoice: (String, String?) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var index by remember { mutableIntStateOf(0) }
    var input by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf<WritingGrade?>(null) }
    var revealed by remember { mutableStateOf(false) }
    val current = prompts.getOrNull(index.coerceIn(0, (prompts.size - 1).coerceAtLeast(0)))

    fun next() {
        if (index < prompts.size - 1) index++
        input = ""
        grade = null
        revealed = false
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "← Practice",
                modifier = Modifier
                    .clickable { onBack() }
                    .padding(vertical = 6.dp),
                color = Color(0xFF3D7EA6),
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
            )
            Text(
                text = "Writing practice",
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
                    Text("No words unlocked yet", fontWeight = FontWeight.Bold)
                    Text(
                        "Finish a lesson to unlock words for typed production practice.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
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
                        text = "WRITE THIS IN THE TARGET LANGUAGE",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF3D7EA6),
                    )
                    Text(
                        text = current.gloss,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = { onPlayVoice(current.audioSrc ?: "", current.term) },
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text("🔊 Hear the word")
                }
            }

            OutlinedTextField(
                value = input,
                onValueChange = {
                    input = it
                    if (grade != null) grade = null
                },
                label = { Text("Type your answer") },
                singleLine = true,
                enabled = grade != WritingGrade.CORRECT,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(
                    onDone = {
                        grade = WritingPractice.grade(current, input)
                    },
                ),
                modifier = Modifier.fillMaxWidth(),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = { grade = WritingPractice.grade(current, input) },
                    enabled = grade != WritingGrade.CORRECT,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text("Check")
                }
                Button(
                    onClick = { revealed = true; grade = WritingGrade.WRONG },
                    enabled = grade != WritingGrade.CORRECT,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                ) {
                    Text("Show answer")
                }
            }

            when (grade) {
                WritingGrade.CORRECT -> Text(
                    text = "✓ Correct!",
                    color = Color(0xFF2E9E6B),
                    fontWeight = FontWeight.Bold,
                )
                WritingGrade.EMPTY -> Text(
                    text = "Type an answer first.",
                    color = Color(0xFF8C6B1F),
                    fontSize = 13.sp,
                )
                WritingGrade.WRONG -> Text(
                    text = if (revealed) {
                        "Answer: ${current.term}"
                    } else {
                        "Not quite — check spelling and accents, then try again."
                    },
                    color = Color(0xFFC0392B),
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
                    Text("Next")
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
                    text = "Active production • graded locally",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp,
                )
            }
        }
    }
}
