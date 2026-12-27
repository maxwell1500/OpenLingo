package com.openlingo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.material3.Surface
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
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.ui.WritingGrade
import com.openlingo.app.ui.WritingPractice
import com.openlingo.app.ui.WritingPrompt
import com.openlingo.app.ui.theme.isDark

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
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val accentGreen = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
    val accentAmber = if (isDark) Color(0xFFE9C46A) else Color(0xFF8C6B1F)
    val accentRed = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
    var index by remember { mutableIntStateOf(0) }
    var input by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf<WritingGrade?>(null) }
    var hint by remember { mutableStateOf<String?>(null) }
    var revealed by remember { mutableStateOf(false) }
    var completed by remember { mutableStateOf(false) }
    var selectedLevel by remember { mutableStateOf<String?>(null) }
    var selectedUnit by remember { mutableStateOf<String?>(null) }
    val levels = remember(prompts) { prompts.mapNotNull { it.level }.distinct() }
    val units = remember(prompts, selectedLevel) {
        prompts
            .filter { selectedLevel == null || it.level == selectedLevel }
            .mapNotNull { it.unitTitle ?: it.lessonTitle }
            .filter { it.isNotBlank() }
            .distinct()
    }
    val visiblePrompts = remember(prompts, selectedLevel, selectedUnit) {
        WritingPractice.filterPrompts(prompts, selectedLevel, selectedUnit)
    }
    val current = visiblePrompts.getOrNull(index.coerceIn(0, (visiblePrompts.size - 1).coerceAtLeast(0)))

    fun resetProgress() {
        index = 0
        input = ""
        grade = null
        hint = null
        revealed = false
        completed = false
    }

    fun next() {
        if (index < visiblePrompts.size - 1) {
            index++
            input = ""
            grade = null
            hint = null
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
                text = "Writing practice",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        }

        if (prompts.isNotEmpty()) {
            if (levels.isNotEmpty()) {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    WritingFilterChip("All levels", selectedLevel == null) {
                        selectedLevel = null
                        selectedUnit = null
                        resetProgress()
                    }
                    levels.forEach { level ->
                        WritingFilterChip(level, selectedLevel == level) {
                            selectedLevel = level
                            selectedUnit = null
                            resetProgress()
                        }
                    }
                }
            }
            if (units.size > 1) {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    WritingFilterChip("All units", selectedUnit == null) {
                        selectedUnit = null
                        resetProgress()
                    }
                    units.forEach { unit ->
                        WritingFilterChip(unit, selectedUnit == unit) {
                            selectedUnit = unit
                            resetProgress()
                        }
                    }
                }
            }
        }

        if (current == null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(if (prompts.isEmpty()) "No words unlocked yet" else "No matching prompts", fontWeight = FontWeight.Bold)
                    Text(
                        if (prompts.isEmpty()) {
                            "Finish a lesson to unlock words for typed production practice."
                        } else {
                            "Choose another level or unit."
                        },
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
                        text = "You finished all ${visiblePrompts.size} prompt${if (visiblePrompts.size == 1) "" else "s"}.",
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
                        text = "WRITE THIS IN THE TARGET LANGUAGE",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentBlue,
                    )
                    val link = listOfNotNull(
                        current.level,
                        current.unitTitle ?: current.lessonTitle,
                    ).joinToString(" • ")
                    if (link.isNotBlank()) {
                        Text(
                            text = link,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Text(
                        text = current.gloss,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }

            if (grade != null) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onPlayVoice(current.audioSrc ?: "", current.term) },
                        shape = RoundedCornerShape(14.dp),
                    ) {
                        Text("🔊 Hear the word")
                    }
                }
            }

            OutlinedTextField(
                value = input,
                onValueChange = {
                    input = it
                    if (grade != null) grade = null
                    hint = null
                },
                label = { Text("Type your answer") },
                singleLine = true,
                enabled = grade != WritingGrade.CORRECT && !revealed,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(
                    onDone = {
                        if (grade != WritingGrade.CORRECT && !revealed) {
                            val feedback = WritingPractice.evaluate(current, input)
                            grade = feedback.grade
                            hint = feedback.hint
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
                    onClick = {
                        val feedback = WritingPractice.evaluate(current, input)
                        grade = feedback.grade
                        hint = feedback.hint
                    },
                    enabled = grade != WritingGrade.CORRECT && !revealed,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text("Check")
                }
                Button(
                    onClick = { revealed = true; grade = WritingGrade.WRONG; hint = null },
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
                    text = "Type an answer first.",
                    color = accentAmber,
                    fontSize = 13.sp,
                )
                WritingGrade.WRONG -> Text(
                    text = if (revealed) {
                        "Answer: ${current.term}"
                    } else {
                        hint ?: "Not quite — check spelling and accents, then try again."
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
                    Text(if (index >= visiblePrompts.size - 1) "Finish" else "Next")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "${index + 1} / ${visiblePrompts.size}",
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


@Composable
private fun WritingFilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .defaultMinSize(minHeight = 48.dp)
            .clickable(role = Role.Tab, onClick = onClick)
            .semantics { this.selected = selected },
        shape = RoundedCornerShape(12.dp),
        color = if (selected) Color(0xFF3D7EA6) else MaterialTheme.colorScheme.surface,
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(
                text = label,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                fontSize = 13.sp,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            )
        }
    }
}
