package com.openlingo.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.ui.Dialogue
import com.openlingo.app.ui.shuffledOptions
import com.openlingo.app.ui.theme.isDark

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
    var selectedId by rememberSaveable { mutableStateOf<Int?>(null) }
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
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)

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
                items(dialogues, key = { it.id }) { dialogue ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.Button) { onSelect(dialogue) },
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
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val correctBg = if (isDark) Color(0xFF1B3A26) else Color(0xFFDDF4DD)
    val correctText = if (isDark) Color(0xFFC8F7CE) else Color(0xFF1B5E20)
    val wrongBg = if (isDark) Color(0xFF421C20) else Color(0xFFFBE0E0)
    val wrongText = if (isDark) Color(0xFFFFD0D0) else Color(0xFF7A1C1C)
    val selectedBg = if (isDark) Color(0xFF1B3A50) else Color(0xFFDDF4FF)
    val selectedText = if (isDark) Color(0xFFCDE9FF) else Color(0xFF163A59)

    val answers = remember(dialogue.id) { mutableStateMapOf<Int, Int>() }
    val questions = remember(dialogue.id) { dialogue.questions.map { it.shuffledOptions() } }
    var showTranslations by rememberSaveable(dialogue.id) { mutableStateOf(false) }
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
        item(key = "header") {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .clickable(role = Role.Button, onClick = onBack),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    Text(
                        text = "← Dialogues",
                        color = accentBlue,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp,
                    )
                }
                Text(dialogue.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .clickable(role = Role.Button) { showTranslations = !showTranslations }
                        .padding(horizontal = 6.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = if (showTranslations) "Hide EN" else "Show EN",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }
        itemsIndexed(
            items = dialogue.lines,
            key = { index, line -> "line_${index}_${line.audioSrc}" },
        ) { _, line ->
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
                            color = accentBlue,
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
                        modifier = Modifier
                            .size(48.dp)
                            .semantics { contentDescription = "Play audio for ${line.text}" },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                    ) {
                        Text("🔊", fontSize = 16.sp)
                    }
                }
            }
        }
        item(key = "questions_header") {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Comprehension questions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
        }
        itemsIndexed(
            items = questions,
            key = { qIndex, question -> "q_${qIndex}_${question.prompt}" },
        ) { qIndex, question ->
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
                                .defaultMinSize(minHeight = 48.dp)
                                .clickable(enabled = !isAnswered, role = Role.Button) {
                                    answers[qIndex] = optionIndex
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                correct -> correctBg
                                wrong -> wrongBg
                                selected -> selectedBg
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                        ) {
                            Box(
                                contentAlignment = Alignment.CenterStart,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            ) {
                                Text(
                                    text = option,
                                    color = when {
                                        correct -> correctText
                                        wrong -> wrongText
                                        selected -> selectedText
                                        else -> MaterialTheme.colorScheme.onSurface
                                    },
                                )
                            }
                        }
                    }
                    if (isAnswered) {
                        Text(
                            text = if (picked == question.correctIndex) "✓ Correct" else "Try reviewing the dialogue above.",
                            color = if (picked == question.correctIndex) {
                                if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
                            } else {
                                if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
                            },
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
        }
    }
}
