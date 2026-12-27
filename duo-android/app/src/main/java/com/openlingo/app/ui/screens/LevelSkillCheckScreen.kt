package com.openlingo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.ui.ExamPaper
import com.openlingo.app.ui.ExamPractice
import com.openlingo.app.ui.ExamResult
import com.openlingo.app.ui.ExamSection
import com.openlingo.app.ui.ExamSectionResult
import com.openlingo.app.ui.LevelListeningQuestion
import com.openlingo.app.ui.LevelReadingQuestion
import com.openlingo.app.ui.LevelSkillCheck
import com.openlingo.app.ui.LevelSkillCheckData
import com.openlingo.app.ui.LevelSpeakingQuestion
import com.openlingo.app.ui.TestExitAction
import com.openlingo.app.ui.components.rememberLifecycleCountdown
import com.openlingo.app.ui.testExitAction
import com.openlingo.app.ui.typedFeedbackText
import com.openlingo.app.ui.SpeakingPractice
import com.openlingo.app.ui.WritingGrade
import com.openlingo.app.ui.WritingPractice
import com.openlingo.app.ui.theme.isDark
import kotlinx.coroutines.delay

/**
 * Formal per-band skills check: reading (dialogue questions), listening
 * dictation, writing production, and self-shadowed speaking. Each section is
 * persisted under "<BAND>:SECTION" in checkpoint_scores. The timed mock mixes
 * reading, dictation and writing and persists "<BAND>:MOCK".
 */
@Composable
fun LevelSkillCheckScreen(
    check: LevelSkillCheckData,
    checksByBand: List<LevelSkillCheckData> = emptyList(),
    onPlayVoice: (String, String?) -> Unit,
    onBack: () -> Unit,
    onSaveSection: (band: String, section: String, correct: Int, total: Int) -> Unit,
    onSaveMock: (band: String, correct: Int, total: Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    var mode by rememberSaveable { mutableStateOf<String?>(null) }
    val allChecks = checksByBand.ifEmpty { listOf(check) }
    val mockReadiness = remember(check) { LevelSkillCheck.mockReadiness(check) }
    val examReady = remember(allChecks) { allChecks.any { ExamPractice.readiness(it).canStart } }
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
        when (mode) {
            null -> {
                LevelSkillHeader(check.band, onBack)
                SkillModeCard(
                    title = "Section skills check",
                    detail = "Reading, listening, writing and speaking sections for ${check.band}.",
                ) { mode = "band" }
                SkillModeCard(
                    title = "Timed mock test",
                    detail = if (mockReadiness.canStart) {
                        "Mixed reading, dictation and writing questions against the clock (${LevelSkillCheck.MOCK_SECTION_SIZE} per section)."
                    } else {
                        "Needs ${LevelSkillCheck.MOCK_SECTION_SIZE} questions in every section: ${LevelSkillCheck.countsLine(check.reading.size, check.listening.size, check.writing.size, LevelSkillCheck.MOCK_SECTION_SIZE)}. Unlock more words by finishing lessons."
                    },
                    enabled = mockReadiness.canStart,
                ) { mode = "mock" }
                SkillModeCard(
                    title = "Practice exam",
                    detail = if (examReady) {
                        "Optional DELE/JLPT-style paper for any level: reading, listening and writing sections with timers and a score breakdown (${ExamPractice.EXAM_SECTION_SIZE} per section). Practice only, not an official score."
                    } else {
                        "Unlock more words first: a full paper needs ${ExamPractice.EXAM_SECTION_SIZE} reading, listening and writing questions."
                    },
                    enabled = examReady,
                ) { mode = "exam" }
                if (check.totalQuestions == 0) {
                    Text(
                        text = "Unlock some words first — finish a lesson, then come back.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            "band" -> {
                BackHandler { mode = null }
                LevelSkillHeader(check.band) { mode = null }
                BandCheck(
                    check = check,
                    onPlayVoice = onPlayVoice,
                    onSaveSection = onSaveSection,
                    onDone = onBack,
                )
            }
            "mock" -> MockCheck(
                check = check,
                onPlayVoice = onPlayVoice,
                onSaveMock = onSaveMock,
                onDone = onBack,
            )
            "exam" -> ExamCheck(
                papers = allChecks,
                initialBand = check.band,
                onPlayVoice = onPlayVoice,
                onSaveSection = onSaveSection,
                onDone = onBack,
            )
        }
    }
}

@Composable
private fun LevelSkillHeader(band: String, onBack: () -> Unit) {
    val accentBlue = if (MaterialTheme.colorScheme.isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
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
        Text(
            text = "Level $band skills check",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
private fun SkillModeCard(title: String, detail: String, enabled: Boolean = true, onClick: () -> Unit) {
    Card(
        modifier = if (enabled) Modifier.fillMaxWidth().clickable(role = Role.Button, onClick = onClick) else Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(
            1.5.dp,
            if (enabled) Color(0xFF6C5CE7) else MaterialTheme.colorScheme.outlineVariant,
        ),
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (enabled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun SectionResult(band: String, section: String, correct: Int, total: Int) {
    val pct = LevelSkillCheck.percent(correct, total)
    Text(
        text = "${correct}/${total} (${pct}%) — ${LevelSkillCheck.canDo(band, pct)}",
        color = if (pct >= 70) Color(0xFF2E9E6B) else Color(0xFF8C6B1F),
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
    )
}

@Composable
private fun SectionScore(band: String, section: String, correct: Int, total: Int) {
    if (total > 0) {
        SectionResult(band, section, correct, total)
    } else {
        Text(
            text = "$section: not available yet — unlock more words or dialogues.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

/** One typed-answer item used by band, mock and practice-exam sections. */
private data class TypedSectionItem(
    val prompt: String,
    val audioSrc: String?,
    val answer: String,
    val accepted: Set<String>,
    val allowArticleStrip: Boolean,
)

private fun listeningItem(q: LevelListeningQuestion): TypedSectionItem = TypedSectionItem(
    prompt = "Listen and type the sentence.",
    audioSrc = q.audioSrc,
    answer = q.sentence,
    accepted = setOf(WritingPractice.normalize(q.sentence)),
    allowArticleStrip = false,
)

private fun writingItem(q: com.openlingo.app.ui.LevelWritingQuestion): TypedSectionItem = TypedSectionItem(
    prompt = q.gloss,
    audioSrc = q.audioSrc,
    answer = q.term,
    accepted = q.accepted,
    allowArticleStrip = true,
)

/** One reusable multiple-choice reading section; empty sections finish via an effect. */
@Composable
private fun ReadingSection(
    questions: List<LevelReadingQuestion>,
    showDialogueId: Boolean = false,
    finishButtonLabel: String = "Finish reading",
    revealOnSubmit: Boolean = true,
    onPlayVoice: (String, String?) -> Unit = { _, _ -> },
    onFinished: (Int) -> Unit,
    onScoreChanged: (Int) -> Unit = {},
) {
    var index by remember(questions) { mutableIntStateOf(0) }
    var selected by remember(questions) { mutableStateOf<Int?>(null) }
    var submitted by remember(questions) { mutableStateOf(false) }
    var showTranslation by remember(questions, index) { mutableStateOf(false) }
    var correct by remember(questions) { mutableIntStateOf(0) }
    var finished by remember(questions) { mutableStateOf(false) }
    fun finish(count: Int) {
        if (!finished) {
            finished = true
            onFinished(count)
        }
    }
    if (questions.isEmpty()) {
        LaunchedEffect(questions) { finish(0) }
        return
    }
    val question = questions.getOrNull(index)
    if (question == null) {
        LaunchedEffect(questions) { finish(correct) }
        return
    }
    val showResult = revealOnSubmit && submitted
    val isLast = index + 1 >= questions.size
    Text(
        text = if (showDialogueId) {
            "Reading ${index + 1}/${questions.size} — Dialogue ${question.dialogueId}"
        } else {
            "Reading ${index + 1}/${questions.size}"
        },
        fontWeight = FontWeight.Bold,
    )
    if (question.dialogueLines.isNotEmpty()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "DIALOGUE",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Box(
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .clickable(role = Role.Button) { showTranslation = !showTranslation }
                            .padding(horizontal = 4.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = if (showTranslation) "Hide English" else "Show English",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
                question.dialogueLines.forEach { line ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${line.speaker}: ${line.text}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            if (showTranslation) {
                                Text(
                                    text = line.translation,
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clickable(role = Role.Button) { onPlayVoice(line.audioSrc, line.text) }
                                .semantics { contentDescription = "Play audio for ${line.text}" },
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(text = "🔊", fontSize = 16.sp)
                        }
                    }
                }
            }
        }
    }
    val isDark = MaterialTheme.colorScheme.isDark
    val correctBg = if (isDark) Color(0xFF1B3A26) else Color(0xFFDDF4DD)
    val correctText = if (isDark) Color(0xFFC8F7CE) else Color(0xFF1B5E20)
    val wrongBg = if (isDark) Color(0xFF421C20) else Color(0xFFFBE0E0)
    val wrongText = if (isDark) Color(0xFFFFD0D0) else Color(0xFF7A1C1C)
    val selectedBg = if (isDark) Color(0xFF1B3A50) else Color(0xFFDDF4FF)
    val selectedText = if (isDark) Color(0xFFCDE9FF) else Color(0xFF163A59)

    Text(question.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
    question.options.forEachIndexed { i, option ->
        val isSelected = selected == i
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 48.dp)
                .clickable(enabled = !showResult, role = Role.Button) { selected = i }
                .semantics { this.selected = isSelected },
            shape = RoundedCornerShape(12.dp),
            color = when {
                showResult && i == question.correctIndex -> correctBg
                showResult && isSelected -> wrongBg
                isSelected -> selectedBg
                else -> MaterialTheme.colorScheme.surface
            },
        ) {
            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            ) {
                Text(
                    option,
                    color = when {
                        showResult && i == question.correctIndex -> correctText
                        showResult && isSelected -> wrongText
                        isSelected -> selectedText
                        else -> MaterialTheme.colorScheme.onSurface
                    },
                )
            }
        }
    }
    if (showResult) {
        Text(
            text = if (selected == question.correctIndex) "✓ Correct" else "Correct answer: ${question.options[question.correctIndex]}",
            color = if (selected == question.correctIndex) {
                if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
            } else {
                if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
            },
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
        )
    }
    Button(
        onClick = {
            when {
                revealOnSubmit && !submitted -> {
                    val nextCorrect = correct + if (selected == question.correctIndex) 1 else 0
                    correct = nextCorrect
                    onScoreChanged(nextCorrect)
                    submitted = true
                }
                else -> {
                    val nextCorrect = if (revealOnSubmit) {
                        correct
                    } else {
                        val updated = correct + if (selected == question.correctIndex) 1 else 0
                        correct = updated
                        onScoreChanged(updated)
                        updated
                    }
                    selected = null
                    submitted = false
                    if (!isLast) index++ else finish(nextCorrect)
                }
            }
        },
        enabled = if (revealOnSubmit && !submitted) selected != null else selected != null || submitted,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            when {
                revealOnSubmit && !submitted -> "Check"
                !isLast -> "Next"
                else -> finishButtonLabel
            }
        )
    }
}

/** One reusable typed section; empty sections finish via an effect instead of mid-composition writes. */
@Composable
private fun TypedSection(
    titlePrefix: String,
    items: List<TypedSectionItem>,
    onPlayVoice: (String, String?) -> Unit,
    onFinished: (Int) -> Unit,
    onScoreChanged: (Int) -> Unit = {},
    revealAnswer: Boolean = true,
    showPlayAudio: Boolean = true,
) {
    var index by remember(items) { mutableIntStateOf(0) }
    var input by remember(items) { mutableStateOf("") }
    var grade by remember(items) { mutableStateOf<WritingGrade?>(null) }
    var emptyWarning by remember(items) { mutableStateOf(false) }
    var correct by remember(items) { mutableIntStateOf(0) }
    var finished by remember(items) { mutableStateOf(false) }
    fun finish(count: Int) {
        if (!finished) {
            finished = true
            onFinished(count)
        }
    }
    if (items.isEmpty()) {
        LaunchedEffect(items) { finish(0) }
        return
    }
    val item = items.getOrNull(index)
    if (item == null) {
        LaunchedEffect(items) { finish(correct) }
        return
    }
    TypedStep(
        title = "$titlePrefix ${index + 1}/${items.size}",
        prompt = item.prompt,
        input = input,
        grade = grade,
        emptyWarning = emptyWarning,
        revealAnswer = revealAnswer,
        showPlayAudio = showPlayAudio,
        onInput = { input = it; grade = null; emptyWarning = false },
        onCheck = {
            val result = LevelSkillCheck.gradeTyped(
                accepted = item.accepted,
                input = input,
                allowArticleStrip = item.allowArticleStrip,
            )
            if (result == WritingGrade.EMPTY) {
                emptyWarning = true
            } else {
                emptyWarning = false
                grade = result
                if (result == WritingGrade.CORRECT) {
                    val nextCorrect = correct + 1
                    correct = nextCorrect
                    onScoreChanged(nextCorrect)
                }
            }
        },
        onSkip = { emptyWarning = false; grade = WritingGrade.WRONG },
        onPlay = { onPlayVoice(item.audioSrc ?: "", item.answer) },
        answer = item.answer,
        onNext = {
            val next = index + 1
            val finalCorrect = correct
            input = ""
            grade = null
            emptyWarning = false
            if (next < items.size) index = next else finish(finalCorrect)
        },
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BandCheck(
    check: LevelSkillCheckData,
    onPlayVoice: (String, String?) -> Unit,
    onSaveSection: (band: String, section: String, correct: Int, total: Int) -> Unit,
    onDone: () -> Unit,
) {
    var step by rememberSaveable { mutableIntStateOf(0) }
    var readingCorrect by rememberSaveable { mutableIntStateOf(0) }
    var listenCorrect by rememberSaveable { mutableIntStateOf(0) }
    var writeCorrect by rememberSaveable { mutableIntStateOf(0) }
    var speakIndex by rememberSaveable { mutableIntStateOf(0) }
    var speakCorrect by rememberSaveable { mutableIntStateOf(0) }
    var savedSections by remember { mutableStateOf(setOf<String>()) }
    val listeningItems = remember(check) { check.listening.map(::listeningItem) }
    val writingItems = remember(check) { check.writing.map(::writingItem) }

    if (check.totalQuestions == 0) {
        Text("No questions are available yet for this band.")
        return
    }

    if (step == 4) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("📊 ${check.band} skills check complete", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            SectionScore(check.band, "READING", readingCorrect, check.reading.size)
            SectionScore(check.band, "LISTENING", listenCorrect, check.listening.size)
            SectionScore(check.band, "WRITING", writeCorrect, check.writing.size)
            SectionScore(check.band, "SPEAKING", speakCorrect, check.speaking.size)
            Text(
                text = "Available section scores are saved locally per section.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Button(
                onClick = { onDone() },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Back to Practice") }
        }
        return
    }

    fun finishSection(section: String, correct: Int, total: Int) {
        if (total <= 0) return
        if (section !in savedSections) {
            savedSections = savedSections + section
            onSaveSection(check.band, section, correct, total)
        }
    }

    when (step) {
        0 -> ReadingSection(
            questions = check.reading,
            showDialogueId = true,
            onPlayVoice = onPlayVoice,
            onFinished = { count ->
                readingCorrect = count
                finishSection("READING", count, check.reading.size)
                step = 1
            },
        )
        1 -> TypedSection(
            titlePrefix = "Listening",
            items = listeningItems,
            onPlayVoice = onPlayVoice,
            onFinished = { count ->
                listenCorrect = count
                finishSection("LISTENING", count, check.listening.size)
                step = 2
            },
        )
        2 -> TypedSection(
            titlePrefix = "Writing",
            items = writingItems,
            onPlayVoice = onPlayVoice,
            onFinished = { count ->
                writeCorrect = count
                finishSection("WRITING", count, check.writing.size)
                step = 3
            },
            showPlayAudio = false,
        )
        else -> {
            val q = check.speaking.getOrNull(speakIndex)
            if (q == null) {
                LaunchedEffect(step) {
                    finishSection("SPEAKING", speakCorrect, check.speaking.size)
                    step = 4
                }
            } else {
                Text("Speaking ${speakIndex + 1}/${check.speaking.size}", fontWeight = FontWeight.Bold)
                Text(q.sentence, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(
                    text = "Play the model, shadow it aloud, then continue. This section is self-checked with the offline rubric:",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp,
                )
                SpeakingPractice.rubric.forEach { criterion ->
                    Text(
                        text = "• ${criterion.title}: ${criterion.detail}",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 12.sp,
                    )
                }
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Button(
                        onClick = { onPlayVoice(q.audioSrc ?: "", q.sentence) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp),
                    ) { Text("🔊 Play model", color = Color.White) }
                    Button(
                        onClick = {
                            val next = speakIndex + 1
                            if (next < check.speaking.size) {
                                speakIndex = next
                            } else {
                                finishSection("SPEAKING", speakCorrect, check.speaking.size)
                                step = 4
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp),
                    ) { Text("Need practice", color = Color.White) }
                    Button(
                        onClick = {
                            val nextCorrect = speakCorrect + 1
                            speakCorrect = nextCorrect
                            val next = speakIndex + 1
                            if (next < check.speaking.size) {
                                speakIndex = next
                            } else {
                                finishSection("SPEAKING", nextCorrect, check.speaking.size)
                                step = 4
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp),
                    ) { Text("I shadowed it ✓", color = Color.White) }
                }
            }
        }
    }
}

@Composable
private fun TypedStep(
    title: String,
    prompt: String,
    input: String,
    grade: WritingGrade?,
    emptyWarning: Boolean,
    revealAnswer: Boolean,
    showPlayAudio: Boolean = true,
    onInput: (String) -> Unit,
    onCheck: () -> Unit,
    onSkip: () -> Unit,
    onPlay: () -> Unit,
    answer: String,
    onNext: () -> Unit,
) {
    Text(title, fontWeight = FontWeight.Bold)
    Text(prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
    if (showPlayAudio) {
        Button(
            onClick = onPlay,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
        ) { Text("🔊 Play audio") }
    }
    OutlinedTextField(
        value = input,
        onValueChange = onInput,
        label = { Text("Type your answer") },
        singleLine = true,
        enabled = grade == null,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = { if (grade == null) onCheck() }),
        modifier = Modifier.fillMaxWidth(),
    )
    if (grade == null && emptyWarning) {
        Text(
            text = "Type an answer first.",
            color = Color(0xFF8C6B1F),
            fontSize = 13.sp,
        )
    }
    if (grade == null) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = onCheck, modifier = Modifier.weight(1f), shape = RoundedCornerShape(14.dp)) { Text("Check") }
            Button(
                onClick = onSkip,
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
            ) { Text("Skip") }
        }
    } else {
        Text(
            text = typedFeedbackText(grade, answer, revealAnswer),
            color = when {
                !revealAnswer -> MaterialTheme.colorScheme.onSurfaceVariant
                grade == WritingGrade.CORRECT -> Color(0xFF2E9E6B)
                else -> Color(0xFFC0392B)
            },
            fontWeight = FontWeight.SemiBold,
        )
        Button(
            onClick = onNext,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
            modifier = Modifier.fillMaxWidth(),
        ) { Text("Next") }
    }
}

@Composable
private fun MockCheck(
    check: LevelSkillCheckData,
    onPlayVoice: (String, String?) -> Unit,
    onSaveMock: (band: String, correct: Int, total: Int) -> Unit,
    onDone: () -> Unit,
) {
    val readiness = remember(check) { LevelSkillCheck.mockReadiness(check) }
    val paper = remember(check) { LevelSkillCheck.mockPaper(check) }
    val listeningItems = remember(paper) { paper.listening.map(::listeningItem) }
    val writingItems = remember(paper) { paper.writing.map(::writingItem) }
    val limitSeconds = LevelSkillCheck.mockTimeLimitSeconds(paper.band)
    val totalExpected = paper.reading.size + paper.listening.size + paper.writing.size
    var finished by rememberSaveable { mutableStateOf(false) }
    var saved by rememberSaveable { mutableStateOf(false) }
    var completedCorrect by rememberSaveable { mutableIntStateOf(0) }
    var sectionCorrect by rememberSaveable { mutableIntStateOf(0) }
    var finishedCorrect by rememberSaveable { mutableIntStateOf(0) }
    var stage by rememberSaveable { mutableIntStateOf(0) }
    var showExitConfirm by remember { mutableStateOf(false) }

    fun requestExit() {
        when (testExitAction(showExitConfirm, running = readiness.canStart && !finished)) {
            TestExitAction.SHOW_CONFIRM -> showExitConfirm = true
            TestExitAction.DISMISS_CONFIRM -> showExitConfirm = false
            TestExitAction.EXIT -> onDone()
        }
    }

    fun finish(correctCount: Int) {
        val safeCorrect = correctCount.coerceIn(0, totalExpected)
        if (!saved) {
            saved = true
            onSaveMock(paper.band, safeCorrect, totalExpected)
        }
        finishedCorrect = safeCorrect
        finished = true
    }

    BackHandler { requestExit() }
    val remaining = rememberLifecycleCountdown(
        limitSeconds = limitSeconds,
        resetKey = check.band,
        active = readiness.canStart && !finished && !showExitConfirm,
        onTimeout = { finish(completedCorrect + sectionCorrect) },
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LevelSkillHeader(check.band, ::requestExit)
        if (!readiness.canStart) {
            Text(
                text = "This timed mock needs ${LevelSkillCheck.MOCK_SECTION_SIZE} questions in every section: ${LevelSkillCheck.countsLine(check.reading.size, check.listening.size, check.writing.size, LevelSkillCheck.MOCK_SECTION_SIZE)}. Unlock more words by finishing lessons.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Button(
                onClick = onDone,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Back to Practice") }
        } else if (finished) {
            val elapsed = (limitSeconds - remaining).coerceAtLeast(0)
            val timedOut = remaining <= 0
            val pct = LevelSkillCheck.percent(finishedCorrect, totalExpected)
            Text(
                "⏱ ${if (timedOut) "Time up" else "Mock complete"} in ${elapsed / 60}:${(elapsed % 60).toString().padStart(2, '0')}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text("$finishedCorrect/$totalExpected (${pct}%) — ${LevelSkillCheck.canDo(paper.band, pct)}", fontWeight = FontWeight.SemiBold)
            Button(
                onClick = onDone,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Back to Practice") }
        } else {
            Text(
                text = "⏱ ${remaining / 60}:${(remaining % 60).toString().padStart(2, '0')} remaining (limit ${limitSeconds / 60} min)",
                fontWeight = FontWeight.Bold,
                color = if (remaining <= 60) Color(0xFFC0392B) else Color(0xFF3D7EA6),
            )
            when (stage) {
                0 -> ReadingSection(
                    questions = paper.reading,
                    finishButtonLabel = "Next",
                    revealOnSubmit = false,
                    onPlayVoice = onPlayVoice,
                    onScoreChanged = { sectionCorrect = it },
                    onFinished = { count ->
                        completedCorrect += count
                        sectionCorrect = 0
                        stage = 1
                    },
                )
                1 -> TypedSection(
                    titlePrefix = "Dictation",
                    items = listeningItems,
                    onPlayVoice = onPlayVoice,
                    onScoreChanged = { sectionCorrect = it },
                    onFinished = { count ->
                        completedCorrect += count
                        sectionCorrect = 0
                        stage = 2
                    },
                    revealAnswer = false,
                )
                else -> TypedSection(
                    titlePrefix = "Writing",
                    items = writingItems,
                    onPlayVoice = onPlayVoice,
                    onScoreChanged = { sectionCorrect = it },
                    onFinished = { count ->
                        finish(completedCorrect + count)
                    },
                    revealAnswer = false,
                    showPlayAudio = false,
                )
            }
        }
    }
    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            title = { Text("End mock test?") },
            text = { Text("Your unfinished attempt won't be saved.") },
            confirmButton = {
                TextButton(onClick = {
                    showExitConfirm = false
                    onDone()
                }) { Text("End test", color = Color(0xFFC0392B)) }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) { Text("Keep testing") }
            },
        )
    }
}

@Composable
private fun ExamBandChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .defaultMinSize(minHeight = 48.dp)
            .clickable(role = Role.Tab, onClick = onClick)
            .semantics { this.selected = selected },
        shape = RoundedCornerShape(12.dp),
        color = if (selected) Color(0xFF6C5CE7) else MaterialTheme.colorScheme.surface,
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
            Text(
                text = label,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            )
        }
    }
}

/**
 * Optional practice exam: pick any band, sit Reading / Listening / Writing with a
 * countdown per section, then see a score breakdown. Nothing here gates lessons,
 * streaks or checkpoints, and the score is never presented as an official result.
 */
@Composable
private fun ExamCheck(
    papers: List<LevelSkillCheckData>,
    initialBand: String,
    onPlayVoice: (String, String?) -> Unit,
    onSaveSection: (band: String, section: String, correct: Int, total: Int) -> Unit,
    onDone: () -> Unit,
) {
    var selectedBand by rememberSaveable(papers) { mutableStateOf(initialBand) }
    var runningPaper by remember { mutableStateOf<ExamPaper?>(null) }
    var result by remember { mutableStateOf<ExamResult?>(null) }
    var showExitConfirm by remember { mutableStateOf(false) }
    val selected = papers.firstOrNull { it.band == selectedBand } ?: papers.firstOrNull()
    val paper = remember(selected) { selected?.let { ExamPractice.paperFrom(it) } }
    val readiness = paper?.let { ExamPractice.readiness(it) }

    fun requestExit() {
        when (testExitAction(showExitConfirm, running = runningPaper != null && result == null)) {
            TestExitAction.SHOW_CONFIRM -> showExitConfirm = true
            TestExitAction.DISMISS_CONFIRM -> showExitConfirm = false
            TestExitAction.EXIT -> onDone()
        }
    }

    BackHandler { requestExit() }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LevelSkillHeader(selected?.band ?: initialBand, ::requestExit)
        when {
            result != null -> ExamResultView(result!!, onDone)
            runningPaper != null -> ExamRun(
                paper = runningPaper!!,
                paused = showExitConfirm,
                onPlayVoice = onPlayVoice,
                onSaveSection = onSaveSection,
                onFinished = { final ->
                    result = final
                    runningPaper = null
                },
            )
            else -> Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Practice exam", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(
                    ExamPractice.DISCLAIMER,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp,
                )
                Text(
                    "Choose a level and sit a timed paper made from the words and dialogues you have unlocked. Optional — nothing here affects lessons, streaks or checkpoints.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp,
                )
                if (papers.isNotEmpty()) {
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        papers.forEach { candidate ->
                            ExamBandChip(candidate.band, candidate.band == selected?.band) {
                                selectedBand = candidate.band
                            }
                        }
                    }
                }
                if (selected == null) {
                    Text("Unlock some words first — finish a lesson, then come back.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                } else if (paper == null || paper.totalQuestions == 0) {
                    Text("No exam questions are available yet for ${selected.band}.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                } else {
                    val currentPaper = paper
                    val currentReadiness = readiness ?: ExamPractice.readiness(currentPaper)
                    Text("${currentPaper.band} paper", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(ExamPractice.countsLine(currentPaper))
                    ExamSection.entries.forEach { section ->
                        Text(
                            "• ${section.title}: ${ExamPractice.formatClock(ExamPractice.sectionTimeLimitSeconds(currentPaper.band, section))}",
                            fontSize = 13.sp,
                        )
                    }
                    Text(
                        "Total time: ${ExamPractice.formatClock(ExamPractice.totalTimeLimitSeconds(currentPaper.band))}",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                    )
                    Button(
                        onClick = { runningPaper = currentPaper },
                        enabled = currentReadiness.canStart,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6C5CE7)),
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Start ${currentPaper.band} practice exam") }
                    if (!currentReadiness.canStart) {
                        Text(
                            text = "Unlock more words by finishing lessons to enable a full paper — every section needs ${ExamPractice.EXAM_SECTION_SIZE} questions.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 13.sp,
                        )
                    }
                }
            }
        }
    }
    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            title = { Text("End practice exam?") },
            text = { Text("Completed sections are saved, but this attempt won't count as a complete exam.") },
            confirmButton = {
                TextButton(onClick = {
                    showExitConfirm = false
                    onDone()
                }) { Text("End test", color = Color(0xFFC0392B)) }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) { Text("Keep testing") }
            },
        )
    }
}

@Composable
private fun ExamRun(
    paper: ExamPaper,
    paused: Boolean,
    onPlayVoice: (String, String?) -> Unit,
    onSaveSection: (band: String, section: String, correct: Int, total: Int) -> Unit,
    onFinished: (ExamResult) -> Unit,
) {
    val sections = ExamSection.entries
    var sectionIndex by rememberSaveable { mutableIntStateOf(0) }
    val currentSection = sections[sectionIndex.coerceIn(0, sections.lastIndex)]
    var elapsed by rememberSaveable { mutableIntStateOf(0) }
    var savedSections by remember { mutableStateOf(setOf<ExamSection>()) }
    var results by remember { mutableStateOf(listOf<ExamSectionResult>()) }
    val listeningItems = remember(paper) { paper.listening.map(::listeningItem) }
    val writingItems = remember(paper) { paper.writing.map(::writingItem) }

    var readingCorrect by remember { mutableIntStateOf(0) }
    var listenCorrect by remember { mutableIntStateOf(0) }
    var writeCorrect by remember { mutableIntStateOf(0) }

    fun totalFor(section: ExamSection): Int = when (section) {
        ExamSection.READING -> paper.reading.size
        ExamSection.LISTENING -> paper.listening.size
        ExamSection.WRITING -> paper.writing.size
    }

    fun correctFor(section: ExamSection): Int = when (section) {
        ExamSection.READING -> readingCorrect
        ExamSection.LISTENING -> listenCorrect
        ExamSection.WRITING -> writeCorrect
    }

    fun finishSection(section: ExamSection, correct: Int) {
        if (section in savedSections) return
        val total = totalFor(section)
        if (total <= 0) return
        val safeCorrect = correct.coerceIn(0, total)
        savedSections = savedSections + section
        val updated = results + ExamSectionResult(section, safeCorrect, total)
        results = updated
        onSaveSection(paper.band, ExamPractice.storageKey(section), safeCorrect, total)
        val next = sectionIndex + 1
        if (next <= sections.lastIndex) {
            sectionIndex = next
        } else {
            val finalResult = ExamPractice.result(paper.band, updated)
            if (finalResult.complete) {
                onSaveSection(paper.band, "EXAM", finalResult.correct, finalResult.total)
            }
            onFinished(finalResult)
        }
    }

    val remaining = rememberLifecycleCountdown(
        limitSeconds = ExamPractice.sectionTimeLimitSeconds(paper.band, currentSection),
        resetKey = sectionIndex,
        active = sectionIndex <= sections.lastIndex && !paused,
        onTick = { elapsed++ },
        onTimeout = { finishSection(currentSection, correctFor(currentSection)) },
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            "Practice exam • ${paper.band}",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
        )
        Text(
            ExamPractice.DISCLAIMER,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 11.sp,
        )
        Text(
            "Section ${sectionIndex + 1}/${sections.size}: ${currentSection.title}",
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "⏱ ${ExamPractice.formatClock(remaining)} remaining in this section • total elapsed ${ExamPractice.formatClock(elapsed)}",
            fontWeight = FontWeight.Bold,
            color = if (remaining <= 60) Color(0xFFC0392B) else Color(0xFF3D7EA6),
            fontSize = 13.sp,
        )
        when (currentSection) {
            ExamSection.READING -> ReadingSection(
                questions = paper.reading,
                revealOnSubmit = false,
                onPlayVoice = onPlayVoice,
                onScoreChanged = { readingCorrect = it },
                onFinished = { count ->
                    readingCorrect = count
                    finishSection(ExamSection.READING, count)
                },
            )
            ExamSection.LISTENING -> TypedSection(
                titlePrefix = "Listening",
                items = listeningItems,
                onPlayVoice = onPlayVoice,
                onScoreChanged = { listenCorrect = it },
                onFinished = { count ->
                    listenCorrect = count
                    finishSection(ExamSection.LISTENING, count)
                },
                revealAnswer = false,
            )
            ExamSection.WRITING -> TypedSection(
                titlePrefix = "Writing",
                items = writingItems,
                onPlayVoice = onPlayVoice,
                onScoreChanged = { writeCorrect = it },
                onFinished = { count ->
                    writeCorrect = count
                    finishSection(ExamSection.WRITING, count)
                },
                revealAnswer = false,
                showPlayAudio = false,
            )
        }
    }
}

@Composable
private fun ExamResultView(result: ExamResult, onDone: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            "📝 ${result.band} practice exam complete",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
        )
        Text(
            ExamPractice.DISCLAIMER,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 12.sp,
        )
        result.sections.forEach { section ->
            val pct = section.percent
            Text(
                text = "${section.section.title}: ${section.correct}/${section.total} (${pct}%)",
                color = if (pct >= ExamPractice.PRACTICE_PASS_PERCENT) Color(0xFF2E9E6B) else Color(0xFF8C6B1F),
                fontWeight = FontWeight.SemiBold,
            )
        }
        Text(
            text = "Overall: ${result.correct}/${result.total} (${result.percent}%) — ${LevelSkillCheck.canDo(result.band, result.percent)}",
            fontWeight = FontWeight.SemiBold,
        )
        Text(
            text = when {
                !result.complete -> "This paper was incomplete, so it does not count as a full practice exam."
                result.passedPractice -> "Practice threshold met (${ExamPractice.PRACTICE_PASS_PERCENT}%). This is still not an official result."
                else -> "Below the ${ExamPractice.PRACTICE_PASS_PERCENT}% practice threshold — review and try again."
            },
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 13.sp,
        )
        Text(
            text = "Section scores are saved locally.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 12.sp,
        )
        Button(
            onClick = onDone,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
            modifier = Modifier.fillMaxWidth(),
        ) { Text("Back to Practice") }
    }
}
