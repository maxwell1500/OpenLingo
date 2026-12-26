package com.openlingo.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.ui.Dialogue
import com.openlingo.app.ui.shuffledOptions

/**
 * Offline dialogue listening practice: choose an authored dialogue, play each
 * line, read its English translation, and answer comprehension questions.
 */
@Composable
fun DialoguePracticeScreen(
    dialogues: List<Dialogue>,
    onPlayVoice: (String, String?) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedId by remember { mutableStateOf<Int?>(null) }
    val selected = dialogues.firstOrNull { it.id == selectedId }

    if (selected == null) {
        DialogueList(dialogues, onBack, onSelect = { selectedId = it.id }, modifier = modifier)
    } else {
        DialogueDetail(
            dialogue = selected,
            onPlayVoice = onPlayVoice,
            onBack = { selectedId = null },
            modifier = modifier,
        )
    }
}

@Composable
private fun DialogueList(
    dialogues: List<Dialogue>,
    onBack: () -> Unit,
    onSelect: (Dialogue) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "← Practice",
                modifier = Modifier
                    .clickable { onBack() }
                    .padding(vertical = 6.dp),
                color = Color(0xFF3D7EA6),
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
            )
            Text("Dialogue practice", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        if (dialogues.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("No dialogues for this course yet", fontWeight = FontWeight.Bold)
                    Text("Choose a Spanish or Japanese course to practise a dialogue.")
                }
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(dialogues.size) { i ->
                    val dialogue = dialogues[i]
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelect(dialogue) },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF8C6B1F)),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Text("💬", fontSize = 26.sp)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = dialogue.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = "${dialogue.level} • ${dialogue.lines.size} lines • ${dialogue.questions.size} questions",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogueDetail(
    dialogue: Dialogue,
    onPlayVoice: (String, String?) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val answers = remember(dialogue.id) { mutableStateMapOf<Int, Int>() }
    val questions = remember(dialogue.id) { dialogue.questions.map { it.shuffledOptions() } }
    var showTranslations by remember(dialogue.id) { mutableStateOf(false) }
    BackHandler { onBack() }
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "← Dialogues",
                    modifier = Modifier
                        .clickable { onBack() }
                        .padding(vertical = 6.dp),
                    color = Color(0xFF3D7EA6),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                )
                Text(dialogue.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text(
                    text = if (showTranslations) "Hide EN" else "Show EN",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable { showTranslations = !showTranslations }.padding(6.dp),
                )
            }
        }
        itemsIndexed(dialogue.lines) { _, line ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = line.speaker,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF3D7EA6),
                        )
                        Text(
                            text = line.text,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        if (showTranslations) {
                            Text(
                                text = line.translation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                    Button(
                        onClick = { onPlayVoice(line.audioSrc, line.text) },
                        shape = CircleShape,
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(8.dp),
                        modifier = Modifier.size(40.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                    ) {
                        Text("🔊", fontSize = 14.sp)
                    }
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Comprehension questions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
        }
        itemsIndexed(questions) { qIndex, question ->
            val picked = answers[qIndex]
            val isAnswered = picked != null
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(question.prompt, fontWeight = FontWeight.SemiBold)
                    question.options.forEachIndexed { optionIndex, option ->
                        val selected = picked == optionIndex
                        val correct = isAnswered && optionIndex == question.correctIndex
                        val wrong = isAnswered && selected && optionIndex != question.correctIndex
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !isAnswered) {
                                    answers[qIndex] = optionIndex
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                correct -> Color(0xFFDDF4DD)
                                wrong -> Color(0xFFFBE0E0)
                                selected -> Color(0xFFDDF4FF)
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                        ) {
                            Text(
                                text = option,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                    if (isAnswered) {
                        Text(
                            text = if (picked == question.correctIndex) "✓ Correct" else "Try reviewing the dialogue above.",
                            color = if (picked == question.correctIndex) Color(0xFF2E9E6B) else Color(0xFFC0392B),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
        }
    }
}
