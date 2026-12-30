package com.openlingo.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.data.local.character.JapaneseCharacter
import com.openlingo.app.data.local.character.KanaRepository
import com.openlingo.app.data.local.character.ScriptType
import com.openlingo.app.ui.components.StrokeDrawingCanvas
import com.openlingo.app.ui.components.rememberLifecycleCountdown
import com.openlingo.app.ui.theme.isDark

@Composable
fun CharactersTabScreen(
    onSelectCharacter: (JapaneseCharacter) -> Unit,
    onStartMemoryRun: (ScriptType) -> Unit = {},
    mastered: Set<String> = emptySet(),
    traceCounts: Map<String, Int> = emptyMap(),
    masteryMap: Map<String, com.openlingo.app.data.local.entities.CharacterMasteryEntity> = emptyMap(),
    modifier: Modifier = Modifier,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val blitzTitleColor = if (isDark) Color(0xFFFBBF24) else Color(0xFFB45309)
    val blitzSubtitleColor = if (isDark) Color(0xFFFDE68A) else Color(0xFF78350F)
    val blitzStartColor = if (isDark) Color(0xFFF59E0B) else Color(0xFFD97706)
    val masteredColor = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)

    var selectedScript by rememberSaveable { mutableStateOf(ScriptType.HIRAGANA) }
    var showBlitz by rememberSaveable { mutableStateOf(false) }
    val characterList = remember(selectedScript) {
        if (selectedScript == ScriptType.HIRAGANA) KanaRepository.hiraganaList else KanaRepository.katakanaList
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp, vertical = 14.dp),
    ) {
        // Script Selector Tabs: [ Hiragana ] [ Katakana ]
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
        ) {
            Row(
                modifier = Modifier.padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                // Hiragana Pill
                val isHiragana = selectedScript == ScriptType.HIRAGANA
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .background(
                            color = if (isHiragana) MaterialTheme.colorScheme.surface else Color.Transparent,
                            shape = RoundedCornerShape(12.dp),
                        )
                        .clickable(role = Role.Tab) { selectedScript = ScriptType.HIRAGANA }
                        .semantics { selected = isHiragana }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Hiragana (ひらがな)",
                        fontSize = 13.sp,
                        fontWeight = if (isHiragana) FontWeight.Bold else FontWeight.Medium,
                        color = if (isHiragana) accentBlue else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                // Katakana Pill
                val isKatakana = selectedScript == ScriptType.KATAKANA
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .background(
                            color = if (isKatakana) MaterialTheme.colorScheme.surface else Color.Transparent,
                            shape = RoundedCornerShape(12.dp),
                        )
                        .clickable(role = Role.Tab) { selectedScript = ScriptType.KATAKANA }
                        .semantics { selected = isKatakana }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Katakana (カタカナ)",
                        fontSize = 13.sp,
                        fontWeight = if (isKatakana) FontWeight.Bold else FontWeight.Medium,
                        color = if (isKatakana) accentBlue else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Kana Blitz Speed Quiz Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(role = Role.Button) { showBlitz = true },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFE8A93C)),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(text = "⚡", fontSize = 24.sp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Kana Blitz (60s Speed Quiz)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = blitzTitleColor,
                    )
                    Text(
                        text = "Test your rapid recall speed against the clock",
                        style = MaterialTheme.typography.bodySmall,
                        color = blitzSubtitleColor,
                    )
                }
                Text(text = "START →", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = blitzStartColor)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Memory Run Banner (multi-character from-memory recall drill)
        val dueCount = remember(characterList, masteryMap) {
            characterList.count {
                com.openlingo.app.ui.CharacterMasteryLogic.statusFor(masteryMap[it.character]) ==
                    com.openlingo.app.ui.CharacterStatus.DUE
            }
        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(role = Role.Button) { onStartMemoryRun(selectedScript) },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            border = androidx.compose.foundation.BorderStroke(
                1.5.dp,
                if (dueCount > 0) Color(0xFFE8A93C) else accentBlue,
            ),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(text = "🧠", fontSize = 24.sp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Memory Run (Draw from memory)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = if (dueCount > 0) blitzTitleColor else accentBlue,
                    )
                    Text(
                        text = if (dueCount > 0) {
                            "$dueCount due for review • 5-kana blank-grid drill"
                        } else {
                            "Draw 5 kana in a row with no guide"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = if (dueCount > 0) blitzSubtitleColor else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Text(
                    text = "START →",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = if (dueCount > 0) blitzStartColor else accentBlue,
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Syllabary Progress & Title
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = if (selectedScript == ScriptType.HIRAGANA) "All 46 Hiragana" else "All 46 Katakana",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "${characterList.count { it.character in mastered }}⭐ / ${characterList.size}",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = masteredColor,
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Character Grid (4 columns)
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            items(characterList, key = { it.character }) { char ->
                val status = com.openlingo.app.ui.CharacterMasteryLogic.statusFor(masteryMap[char.character])
                CharacterPracticeCard(
                    character = char,
                    mastered = char.character in mastered || status == com.openlingo.app.ui.CharacterStatus.MASTERED,
                    traceCount = traceCounts[char.character] ?: 0,
                    status = status,
                    onClick = { onSelectCharacter(char) },
                )
            }
        }
        if (showBlitz) {
            KanaBlitzDialog(
                characterList = characterList,
                onDismiss = { showBlitz = false },
            )
        }
    }
}

@Composable
private fun KanaBlitzDialog(
    characterList: List<JapaneseCharacter>,
    onDismiss: () -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val timerNormalColor = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val timerUrgentColor = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
    val scoreColor = if (isDark) Color(0xFFF6B26B) else Color(0xFFE67E22)

    var score by remember { mutableIntStateOf(0) }
    var round by remember { mutableIntStateOf(0) }
    val rng = remember(round) { kotlin.random.Random(System.nanoTime()) }
    var currentTarget by remember(round, characterList) {
        mutableStateOf(characterList.random(rng))
    }
    val timeLeft = rememberLifecycleCountdown(
        limitSeconds = 60,
        resetKey = round,
        active = true,
        onTimeout = {},
    )

    val currentOptions = remember(round, currentTarget, characterList) {
        val distractors = characterList
            .filter { it.character != currentTarget.character }
            .shuffled(rng)
            .take(3)
            .map { it.romaji }
        (distractors + currentTarget.romaji).shuffled(rng)
    }

    fun advanceTarget() {
        val pool = characterList.filter { it.character != currentTarget.character }
        currentTarget = if (pool.isNotEmpty()) pool.random(rng) else characterList.random(rng)
    }

    androidx.compose.ui.window.Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth().padding(8.dp),
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                if (timeLeft > 0) {
                    // Blitz Header (Timer & Score)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "⏱️ ${timeLeft}s",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 18.sp,
                            color = if (timeLeft <= 10) timerUrgentColor else timerNormalColor,
                        )
                        Text(
                            text = "⚡ $score pts",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 18.sp,
                            color = scoreColor,
                        )
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clickable(role = Role.Button, onClick = onDismiss)
                                .semantics { contentDescription = "Close Kana Blitz" },
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "✕",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }

                    // Character Display
                    Box(
                        modifier = Modifier
                            .size(130.dp)
                            .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                            .border(3.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = currentTarget.character,
                            fontSize = 68.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }

                    Text(
                        text = "Pick the matching romaji:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )

                    // 2x2 Option Buttons
                    currentOptions.chunked(2).forEach { row ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            row.forEach { romajiOption ->
                                Button(
                                    onClick = {
                                        if (romajiOption == currentTarget.romaji) {
                                            score++
                                        }
                                        advanceTarget()
                                    },
                                    modifier = Modifier.weight(1f).height(52.dp),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3D7EA6)),
                                ) {
                                    Text(
                                        text = romajiOption,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                    )
                                }
                            }
                        }
                    }
                } else {
                    // Time's Up Results View
                    Text(text = "⏱️", fontSize = 56.sp)
                    Text(
                        text = "Time's Up!",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "You scored $score correct answers in 60s!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = when {
                            score >= 25 -> "⚡ Lightning Fast! Capybara God Mode"
                            score >= 15 -> "🏆 Fluent Recall! Super Sharp"
                            else -> "🦫 Great Practice! Keep it chill"
                        },
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B),
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Button(
                            onClick = {
                                score = 0
                                round++
                            },
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                        ) {
                            Text(text = "PLAY AGAIN", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                        Button(
                            onClick = onDismiss,
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            ),
                        ) {
                            Text(
                                text = "DONE",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CharacterPracticeCard(
    character: JapaneseCharacter,
    mastered: Boolean,
    traceCount: Int = 0,
    status: com.openlingo.app.ui.CharacterStatus = if (mastered) {
        com.openlingo.app.ui.CharacterStatus.MASTERED
    } else {
        com.openlingo.app.ui.CharacterStatus.NEW
    },
    onClick: () -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val requiredReps = com.openlingo.app.ui.REQUIRED_CHARACTER_TRACES
    val inProgress = status == com.openlingo.app.ui.CharacterStatus.LEARNING
    val isDue = status == com.openlingo.app.ui.CharacterStatus.DUE
    val isSeen = status == com.openlingo.app.ui.CharacterStatus.SEEN
    val showGold = status == com.openlingo.app.ui.CharacterStatus.MASTERED || (mastered && !isDue)
    val unmasteredBg = when {
        isDue -> if (isDark) Color(0xFF4A3512) else Color(0xFFFFF4DC)
        isSeen -> if (isDark) Color(0xFF1A3A2E) else Color(0xFFE7F7EF)
        isDark -> Color(0xFF1B3A50)
        else -> Color(0xFFE5F5FF)
    }
    val charTextColor = when {
        showGold -> Color(0xFF1B3A50)
        isDue -> if (isDark) Color(0xFFF5C469) else Color(0xFFB36B00)
        isSeen -> if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
        isDark -> Color(0xFF8CD0FF)
        else -> Color(0xFF1899D6)
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(
            1.5.dp,
            if (isDue) Color(0xFFE8A93C) else MaterialTheme.colorScheme.outlineVariant,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(
                        if (showGold) Color(0xFFFFD900) else unmasteredBg,
                        CircleShape,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = character.character,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = charTextColor,
                )
                if (showGold) {
                    Text(
                        text = "⭐",
                        fontSize = 12.sp,
                        modifier = Modifier.align(Alignment.TopEnd),
                    )
                }
            }

            Text(
                text = character.romaji,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )

            Text(
                text = when {
                    isDue -> "Due"
                    inProgress -> "$traceCount/$requiredReps traced"
                    isSeen -> "Seen"
                    else -> "${character.strokes.size} st."
                },
                style = MaterialTheme.typography.labelSmall,
                fontSize = 10.sp,
                fontWeight = if (isDue || inProgress || isSeen) FontWeight.Bold else FontWeight.Normal,
                color = when {
                    isDue -> if (isDark) Color(0xFFF5C469) else Color(0xFFB36B00)
                    inProgress -> if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
                    isSeen -> if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                },
            )
        }
    }
}

@Composable
fun CharacterDrawingScreen(
    character: JapaneseCharacter,
    completedStrokes: Int,
    isCompleted: Boolean,
    completedReps: Int = 0,
    requiredReps: Int = com.openlingo.app.ui.REQUIRED_CHARACTER_TRACES,
    forceMemoryMode: Boolean = false,
    peekGuide: Boolean = false,
    queueIndex: Int = 0,
    queueTotal: Int = 0,
    onStrokeCompleted: (Int) -> Unit,
    onPlayVoice: (String) -> Unit = {},
    onPeekGuide: () -> Unit = {},
    onTraceAgain: () -> Unit = {},
    onNextCharacter: () -> Unit = {},
    onReset: () -> Unit = {},
    onExit: () -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val totalStrokes = character.strokes.size
    val progress = (completedStrokes.toFloat() / totalStrokes.toFloat()).coerceIn(0f, 1f)
    val isInRun = queueTotal > 0
    val hasMoreInRun = isInRun && (queueIndex + 1) < queueTotal
    val isMastered = isCompleted && completedReps >= requiredReps
    val guideMode = com.openlingo.app.ui.CharacterMasteryLogic.guideModeForRep(
        completedReps = if (isCompleted) (completedReps - 1).coerceAtLeast(0) else completedReps,
        forceMemoryMode = forceMemoryMode,
    )
    val hideGlyph = guideMode == com.openlingo.app.ui.TraceGuideMode.MEMORY && !isCompleted && !peekGuide

    Scaffold(
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clickable(role = Role.Button, onClick = onExit)
                            .semantics { contentDescription = "Exit drawing" },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "✕",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .weight(1f)
                            .height(12.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = Color(0xFF2E9E6B),
                        trackColor = MaterialTheme.colorScheme.outlineVariant,
                    )

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clickable(role = Role.Button, onClick = onReset)
                            .semantics { contentDescription = "Reset strokes" },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "🔄", fontSize = 18.sp)
                    }
                }
            }
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 8.dp,
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp),
                ) {
                    if (isCompleted) {
                        Button(
                            onClick = when {
                                isInRun -> onNextCharacter
                                isMastered -> onExit
                                else -> onTraceAgain
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isMastered || isInRun) Color(0xFF2E9E6B) else accentBlue,
                            ),
                        ) {
                            Text(
                                text = when {
                                    hasMoreInRun -> "NEXT CHARACTER (${queueIndex + 1}/$queueTotal)"
                                    isInRun -> "FINISH MEMORY RUN"
                                    isMastered -> "EXCELLENT! CONTINUE"
                                    else -> "TRACE AGAIN ($completedReps/$requiredReps)"
                                },
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                            )
                        }
                    } else {
                        Text(
                            text = "Follow stroke ${completedStrokes + 1} of $totalStrokes",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.align(Alignment.Center),
                        )
                    }
                }
            }
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Character Title and Pronunciation
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = if (hideGlyph) "Draw from memory: ?" else "Draw: ${character.character}",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clickable(role = Role.Button) { onPlayVoice(character.character) }
                        .semantics { contentDescription = "Play audio for ${character.character}" },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(text = "🔊", fontSize = 24.sp)
                }
            }
            Text(
                text = "${character.scriptType.name.lowercase().replaceFirstChar { it.uppercase() }} • '${character.romaji}' (${character.group})",
                style = MaterialTheme.typography.titleMedium,
                color = accentBlue,
                fontWeight = FontWeight.SemiBold,
            )

            // Mode badge + mastery rep progress dots
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (isInRun) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                    ) {
                        Text(
                            text = "Memory Run ${queueIndex + 1}/$queueTotal",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                        )
                    }
                } else {
                    repeat(requiredReps) { idx ->
                        val filled = idx < completedReps
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(
                                    color = if (filled) {
                                        if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
                                    } else {
                                        MaterialTheme.colorScheme.outlineVariant
                                    },
                                    shape = CircleShape,
                                ),
                        )
                    }
                }
                Text(
                    text = when {
                        peekGuide && !isCompleted -> "Guide shown"
                        guideMode == com.openlingo.app.ui.TraceGuideMode.MEMORY && !isCompleted -> "From memory"
                        guideMode == com.openlingo.app.ui.TraceGuideMode.FAINT && !isCompleted -> "Faint guide"
                        isInRun -> "Recalled!"
                        completedReps >= requiredReps -> "$completedReps/$requiredReps mastered"
                        else -> "Guided • Trace ${completedReps + 1} of $requiredReps"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.SemiBold,
                )
            }

            if (guideMode == com.openlingo.app.ui.TraceGuideMode.MEMORY && !isCompleted && !peekGuide) {
                Surface(
                    modifier = Modifier
                        .defaultMinSize(minHeight = 40.dp)
                        .clickable(role = Role.Button, onClick = onPeekGuide),
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    ) {
                        Text(
                            text = "👁 Peek guide",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                        )
                    }
                }
            }

            // Interactive Tracing Canvas
            StrokeDrawingCanvas(
                character = character,
                completedStrokes = completedStrokes,
                onStrokeCompleted = onStrokeCompleted,
                guideMode = guideMode,
                peekGuide = peekGuide,
                modifier = Modifier.fillMaxWidth(0.9f),
            )

            if (isCompleted) {
                val visibleState = remember(character.character, completedReps) {
                    MutableTransitionState(false).apply { targetState = true }
                }
                val remaining = (requiredReps - completedReps).coerceAtLeast(0)
                AnimatedVisibility(
                    visibleState = visibleState,
                    enter = scaleIn(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                        ),
                    ) + fadeIn(),
                ) {
                    Text(
                        text = when {
                            isInRun -> "✓ '${character.character}' recalled!"
                            isMastered -> "🎉 Character mastered!"
                            else -> "✓ Nice trace! $remaining more to master"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isMastered || isInRun) {
                            if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
                        } else {
                            accentBlue
                        },
                    )
                }
            }
        }
    }
}
