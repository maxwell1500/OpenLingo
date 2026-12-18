package com.openlingo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.ui.ExamPractice
import com.openlingo.app.ui.ExamResult
import com.openlingo.app.ui.ExamSection
import com.openlingo.app.ui.ExamSectionResult
import com.openlingo.app.ui.LevelListeningQuestion
import com.openlingo.app.ui.LevelReadingQuestion
import com.openlingo.app.ui.LevelSkillCheck
import com.openlingo.app.ui.LevelSkillCheckData
import com.openlingo.app.ui.LevelSpeakingQuestion
import com.openlingo.app.ui.SpeakingPractice
import com.openlingo.app.ui.WritingGrade
import com.openlingo.app.ui.WritingPractice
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
    var mode by remember { mutableStateOf<String?>(null) }
    val allChecks = checksByBand.ifEmpty { listOf(check) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "← Practice",
                modifier = Modifier.clickable { onBack() }.padding(vertical = 6.dp),
                color = Color(0xFF3D7EA6),
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
            )
            Text(
                text = "Level ${check.band} skills check",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        }
        when (mode) {
            null -> {
                SkillModeCard(
                    title = "Section skills check",
                    detail = "Reading, listening, writing and speaking sections for ${check.band}.",
                ) { mode = "band" }
                SkillModeCard(
                    title = "Timed mock test",
                    detail = "Mixed reading, dictation and writing questions against the clock.",
                ) { mode = "mock" }
                SkillModeCard(
                    title = "Practice exam",
                    detail = "Optional DELE/JLPT-style paper for any level: reading, listening and writing sections with timers and a score breakdown. Practice only, not an official score.",
                ) { mode = "exam" }
                if (check.totalQuestions == 0) {
                    Text(
                        text = "Unlock some words first — finish a lesson, then come back.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            "band" -> BandCheck(
                check = check,
                onPlayVoice = onPlayVoice,
                onSaveSection = onSaveSection,
                onDone = onBack,
            )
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
private fun SkillModeCard(title: String, detail: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF6C5CE7)),
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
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

/** One typed-answer item used by band, mock and practice-exam sections. */
private data class TypedSectionItem(
    val prompt: String,
    val audioSrc: String?,
    val answer: String,
    val accepted: Set<String>,
)

private fun listeningItem(q: LevelListeningQuestion): TypedSectionItem = TypedSectionItem(
    prompt = "Listen and type the sentence.",
    audioSrc = q.audioSrc,
    answer = q.sentence,
    accepted = setOf(WritingPractice.normalize(q.sentence)),
)

private fun writingItem(q: com.openlingo.app.ui.LevelWritingQuestion): TypedSectionItem = TypedSectionItem(
    prompt = q.gloss,
    audioSrc = q.audioSrc,
    answer = q.term,
    accepted = q.accepted,
)

/**
 * One countdown loop shared by the timed mock and practice exam. State changes and
 * auto-finish callbacks run in [LaunchedEffect], never in the composition pass, and
 * [active] stops the timer as soon as a section ends early.
 */
@Composable
private fun rememberCountdown(
    limitSeconds: Int,
    resetKey: Any?,
    active: Boolean,
    onTimeout: () -> Unit,
    onTick: () -> Unit = {},
): Int {
    var remaining by remember(resetKey, limitSeconds) { mutableIntStateOf(limitSeconds) }
    val timeout by rememberUpdatedState(onTimeout)
    val tick by rememberUpdatedState(onTick)
    LaunchedEffect(resetKey, limitSeconds, active) {
        if (!active) return@LaunchedEffect
        remaining = limitSeconds
        while (remaining > 0) {
            delay(1000)
            remaining--
            tick()
        }
        timeout()
    }
    return remaining
}

/** One reusable multiple-choice reading section; empty sections finish via an effect. */
@Composable
private fun ReadingSection(
    questions: List<LevelReadingQuestion>,
    showDialogueId: Boolean = false,
    finishButtonLabel: String = "Finish reading",
    onFinished: (Int) -> Unit,
    onScoreChanged: (Int) -> Unit = {},
) {
    var index by remember(questions) { mutableIntStateOf(0) }
    var pick by remember(questions) { mutableStateOf<Int?>(null) }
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
    Text(
        text = if (showDialogueId) {
            "Reading ${index + 1}/${questions.size} — Dialogue ${question.dialogueId}"
        } else {
            "Reading ${index + 1}/${questions.size}"
        },
        fontWeight = FontWeight.Bold,
    )
    Text(question.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
    question.options.forEachIndexed { i, option ->
        val picked = pick == i
        Surface(
            modifier = Modifier.fillMaxWidth().clickable(enabled = pick == null) { pick = i },
            shape = RoundedCornerShape(12.dp),
            color = when {
                pick != null && i == question.correctIndex -> Color(0xFFDDF4DD)
                picked && i != question.correctIndex -> Color(0xFFFBE0E0)
                picked -> Color(0xFFDDF4FF)
                else -> MaterialTheme.colorScheme.surface
            },
        ) {
            Text(option, modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp))
        }
    }
    Button(
        onClick = {
            val finalCorrect = correct + if (pick == question.correctIndex) 1 else 0
            correct = finalCorrect
            onScoreChanged(finalCorrect)
            val next = index + 1
            pick = null
            if (next < questions.size) index = next else finish(finalCorrect)
        },
        enabled = pick != null,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
    ) { Text(if (index + 1 < questions.size) "Next" else finishButtonLabel) }
}

/** One reusable typed section; empty sections finish via an effect instead of mid-composition writes. */
@Composable
private fun TypedSection(
    titlePrefix: String,
    items: List<TypedSectionItem>,
    onPlayVoice: (String, String?) -> Unit,
    onFinished: (Int) -> Unit,
    onScoreChanged: (Int) -> Unit = {},
) {
    var index by remember(items) { mutableIntStateOf(0) }
    var input by remember(items) { mutableStateOf("") }
    var grade by remember(items) { mutableStateOf<WritingGrade?>(null) }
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
        onInput = { input = it; grade = null },
        onCheck = {
            val result = LevelSkillCheck.gradeTyped(item.accepted, input)
            grade = result
            if (result == WritingGrade.CORRECT) {
                val nextCorrect = correct + 1
                correct = nextCorrect
                onScoreChanged(nextCorrect)
            }
        },
        onSkip = { grade = WritingGrade.WRONG },
        onPlay = { onPlayVoice(item.audioSrc ?: "", item.answer) },
        answer = item.answer,
        onNext = {
            val next = index + 1
            val finalCorrect = correct
            input = ""
            grade = null
            if (next < items.size) index = next else finish(finalCorrect)
        },
    )
}

@Composable
private fun BandCheck(
    check: LevelSkillCheckData,
    onPlayVoice: (String, String?) -> Unit,
    onSaveSection: (band: String, section: String, correct: Int, total: Int) -> Unit,
    onDone: () -> Unit,
) {
    var step by remember { mutableIntStateOf(0) }
    var readingCorrect by remember { mutableIntStateOf(0) }
    var listenCorrect by remember { mutableIntStateOf(0) }
    var writeCorrect by remember { mutableIntStateOf(0) }
    var speakIndex by remember { mutableIntStateOf(0) }
    var speakCorrect by remember { mutableIntStateOf(0) }
    var savedSections by remember { mutableStateOf(setOf<String>()) }

    if (check.totalQuestions == 0) {
        Text("No questions are available yet for this band.")
        return
    }

    if (step == 4) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("📊 ${check.band} skills check complete", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            SectionResult(check.band, "READING", readingCorrect, check.reading.size)
            SectionResult(check.band, "LISTENING", listenCorrect, check.listening.size)
            SectionResult(check.band, "WRITING", writeCorrect, check.writing.size)
            SectionResult(check.band, "SPEAKING", speakCorrect, check.speaking.size)
            Text(
                text = "Scores are saved locally per section.",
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
        if (section !in savedSections) {
            savedSections = savedSections + section
            onSaveSection(check.band, section, correct, total)
        }
    }

    when (step) {
        0 -> ReadingSection(
            questions = check.reading,
            showDialogueId = true,
            onFinished = { count ->
                readingCorrect = count
                finishSection("READING", count, check.reading.size)
                step = 1
            },
        )
        1 -> TypedSection(
            titlePrefix = "Listening",
            items = check.listening.map(::listeningItem),
            onPlayVoice = onPlayVoice,
            onFinished = { count ->
                listenCorrect = count
                finishSection("LISTENING", count, check.listening.size)
                step = 2
            },
        )
        2 -> TypedSection(
            titlePrefix = "Writing",
            items = check.writing.map(::writingItem),
            onPlayVoice = onPlayVoice,
            onFinished = { count ->
                writeCorrect = count
                finishSection("WRITING", count, check.writing.size)
                step = 3
            },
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
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onPlayVoice(q.audioSrc ?: "", q.sentence) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
                        modifier = Modifier.weight(1f),
                    ) { Text("🔊 Play model") }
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
                        modifier = Modifier.weight(1f),
                    ) { Text("I shadowed it ✓") }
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
    onInput: (String) -> Unit,
    onCheck: () -> Unit,
    onSkip: () -> Unit,
    onPlay: () -> Unit,
    answer: String,
    onNext: () -> Unit,
) {
    Text(title, fontWeight = FontWeight.Bold)
    Text(prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
    Button(
        onClick = onPlay,
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C6B1F)),
    ) { Text("🔊 Play audio") }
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
            text = if (grade == WritingGrade.CORRECT) "✓ Correct!" else "Answer: $answer",
            color = if (grade == WritingGrade.CORRECT) Color(0xFF2E9E6B) else Color(0xFFC0392B),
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
    val limitSeconds = LevelSkillCheck.mockTimeLimitSeconds(check.band)
    val totalExpected = check.reading.size + check.listening.size + check.writing.size
    var finished by remember { mutableStateOf(false) }
    var saved by remember { mutableStateOf(false) }
    var completedCorrect by remember { mutableIntStateOf(0) }
    var sectionCorrect by remember { mutableIntStateOf(0) }
    var finishedCorrect by remember { mutableIntStateOf(0) }
    var stage by remember { mutableIntStateOf(0) }

    fun finish(correctCount: Int) {
        val safeCorrect = correctCount.coerceIn(0, totalExpected)
        if (!saved) {
            saved = true
            onSaveMock(check.band, safeCorrect, totalExpected)
        }
        finishedCorrect = safeCorrect
        finished = true
    }

    val remaining = rememberCountdown(
        limitSeconds = limitSeconds,
        resetKey = check.band,
        active = !finished,
        onTimeout = { finish(completedCorrect + sectionCorrect) },
    )
    if (finished) {
        val elapsed = (limitSeconds - remaining).coerceAtLeast(0)
        val timedOut = remaining <= 0
        val pct = LevelSkillCheck.percent(finishedCorrect, totalExpected)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                "⏱ ${if (timedOut) "Time up" else "Mock complete"} in ${elapsed / 60}:${(elapsed % 60).toString().padStart(2, '0')}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text("$finishedCorrect/$totalExpected (${pct}%) — ${LevelSkillCheck.canDo(check.band, pct)}", fontWeight = FontWeight.SemiBold)
            Button(
                onClick = onDone,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Back to Practice") }
        }
        return
    }
    Text(
        text = "⏱ ${remaining / 60}:${(remaining % 60).toString().padStart(2, '0')} remaining (limit ${limitSeconds / 60} min)",
        fontWeight = FontWeight.Bold,
        color = if (remaining <= 60) Color(0xFFC0392B) else Color(0xFF3D7EA6),
    )
    when (stage) {
        0 -> ReadingSection(
            questions = check.reading,
            finishButtonLabel = "Next",
            onScoreChanged = { sectionCorrect = it },
            onFinished = { count ->
                completedCorrect += count
                sectionCorrect = 0
                stage = 1
            },
        )
        1 -> TypedSection(
            titlePrefix = "Dictation",
            items = check.listening.map(::listeningItem),
            onPlayVoice = onPlayVoice,
            onScoreChanged = { sectionCorrect = it },
            onFinished = { count ->
                completedCorrect += count
                sectionCorrect = 0
                stage = 2
            },
        )
        else -> TypedSection(
            titlePrefix = "Writing",
            items = check.writing.map(::writingItem),
            onPlayVoice = onPlayVoice,
            onScoreChanged = { sectionCorrect = it },
            onFinished = { count ->
                finish(completedCorrect + count)
            },
        )
    }
}

@Composable
private fun ExamBandChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        color = if (selected) Color(0xFF6C5CE7) else MaterialTheme.colorScheme.surface,
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
        )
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
    var selectedBand by remember(papers) { mutableStateOf(initialBand) }
    var runningPaper by remember { mutableStateOf<LevelSkillCheckData?>(null) }
    var result by remember { mutableStateOf<ExamResult?>(null) }
    val selected = papers.firstOrNull { it.band == selectedBand } ?: papers.firstOrNull()
    when {
        result != null -> ExamResultView(result!!, onDone)
        runningPaper != null -> ExamRun(
            paper = runningPaper!!,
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
                    papers.forEach { paper ->
                        ExamBandChip(paper.band, paper.band == selected?.band) {
                            selectedBand = paper.band
                        }
                    }
                }
            }
            if (selected == null) {
                Text("Unlock some words first — finish a lesson, then come back.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                val readingCount = selected.reading.size
                val listeningCount = selected.listening.size
                val writingCount = selected.writing.size
                if (readingCount + listeningCount + writingCount == 0) {
                    Text("No exam questions are available yet for ${selected.band}.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                } else {
                    Text("${selected.band} paper", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("$readingCount reading · $listeningCount listening · $writingCount writing questions")
                    ExamSection.entries.forEach { section ->
                        Text(
                            "• ${section.title}: ${ExamPractice.formatClock(ExamPractice.sectionTimeLimitSeconds(selected.band, section))}",
                            fontSize = 13.sp,
                        )
                    }
                    Text(
                        "Total time: ${ExamPractice.formatClock(ExamPractice.totalTimeLimitSeconds(selected.band))}",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                    )
                    Button(
                        onClick = { runningPaper = selected },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6C5CE7)),
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Start ${selected.band} practice exam") }
                }
            }
        }
    }
}

@Composable
private fun ExamRun(
    paper: LevelSkillCheckData,
    onPlayVoice: (String, String?) -> Unit,
    onSaveSection: (band: String, section: String, correct: Int, total: Int) -> Unit,
    onFinished: (ExamResult) -> Unit,
) {
    val sections = ExamSection.entries
    var sectionIndex by remember { mutableIntStateOf(0) }
    val currentSection = sections[sectionIndex.coerceIn(0, sections.lastIndex)]
    var elapsed by remember { mutableIntStateOf(0) }
    var savedSections by remember { mutableStateOf(setOf<ExamSection>()) }
    var results by remember { mutableStateOf(listOf<ExamSectionResult>()) }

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
            onSaveSection(paper.band, "EXAM", finalResult.correct, finalResult.total)
            onFinished(finalResult)
        }
    }

    val remaining = rememberCountdown(
        limitSeconds = ExamPractice.sectionTimeLimitSeconds(paper.band, currentSection),
        resetKey = sectionIndex,
        active = sectionIndex <= sections.lastIndex,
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
                onScoreChanged = { readingCorrect = it },
                onFinished = { count ->
                    readingCorrect = count
                    finishSection(ExamSection.READING, count)
                },
            )
            ExamSection.LISTENING -> TypedSection(
                titlePrefix = "Listening",
                items = paper.listening.map(::listeningItem),
                onPlayVoice = onPlayVoice,
                onScoreChanged = { listenCorrect = it },
                onFinished = { count ->
                    listenCorrect = count
                    finishSection(ExamSection.LISTENING, count)
                },
            )
            ExamSection.WRITING -> TypedSection(
                titlePrefix = "Writing",
                items = paper.writing.map(::writingItem),
                onPlayVoice = onPlayVoice,
                onScoreChanged = { writeCorrect = it },
                onFinished = { count ->
                    writeCorrect = count
                    finishSection(ExamSection.WRITING, count)
                },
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
            text = if (result.passedPractice) {
                "Practice threshold met (${ExamPractice.PRACTICE_PASS_PERCENT}%). This is still not an official result."
            } else {
                "Below the ${ExamPractice.PRACTICE_PASS_PERCENT}% practice threshold — review and try again."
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
