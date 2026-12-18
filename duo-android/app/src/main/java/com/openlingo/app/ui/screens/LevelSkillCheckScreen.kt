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
import com.openlingo.app.ui.LevelSkillCheck
import com.openlingo.app.ui.LevelSkillCheckData
import com.openlingo.app.ui.LevelSpeakingQuestion
import com.openlingo.app.ui.SpeakingPractice
import com.openlingo.app.ui.WritingGrade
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

@Composable
private fun BandCheck(
    check: LevelSkillCheckData,
    onPlayVoice: (String, String?) -> Unit,
    onSaveSection: (band: String, section: String, correct: Int, total: Int) -> Unit,
    onDone: () -> Unit,
) {
    var step by remember { mutableIntStateOf(0) }
    var readingIndex by remember { mutableIntStateOf(0) }
    var readingPick by remember { mutableStateOf<Int?>(null) }
    var readingCorrect by remember { mutableIntStateOf(0) }
    var listenIndex by remember { mutableIntStateOf(0) }
    var listenInput by remember { mutableStateOf("") }
    var listenGrade by remember { mutableStateOf<WritingGrade?>(null) }
    var listenCorrect by remember { mutableIntStateOf(0) }
    var writeIndex by remember { mutableIntStateOf(0) }
    var writeInput by remember { mutableStateOf("") }
    var writeGrade by remember { mutableStateOf<WritingGrade?>(null) }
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
        0 -> {
            val q = check.reading.getOrNull(readingIndex)
            if (q == null) {
                finishSection("READING", readingCorrect, check.reading.size)
                step = 1
                return
            }
            Text("Reading ${readingIndex + 1}/${check.reading.size} — Dialogue ${q.dialogueId}", fontWeight = FontWeight.Bold)
            Text(q.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            q.options.forEachIndexed { i, option ->
                val picked = readingPick == i
                Surface(
                    modifier = Modifier.fillMaxWidth().clickable(enabled = readingPick == null) { readingPick = i },
                    shape = RoundedCornerShape(12.dp),
                    color = when {
                        readingPick != null && i == q.correctIndex -> Color(0xFFDDF4DD)
                        picked && i != q.correctIndex -> Color(0xFFFBE0E0)
                        picked -> Color(0xFFDDF4FF)
                        else -> MaterialTheme.colorScheme.surface
                    },
                ) {
                    Text(option, modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp))
                }
            }
            Button(
                onClick = {
                    val finalCorrect = readingCorrect + if (readingPick == q.correctIndex) 1 else 0
                    readingCorrect = finalCorrect
                    val next = readingIndex + 1
                    readingPick = null
                    if (next < check.reading.size) {
                        readingIndex = next
                    } else {
                        finishSection("READING", finalCorrect, check.reading.size)
                        step = 1
                    }
                },
                enabled = readingPick != null,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth(),
            ) { Text(if (readingIndex + 1 < check.reading.size) "Next" else "Finish reading") }
        }
        1 -> {
            val q = check.listening.getOrNull(listenIndex)
            if (q == null) {
                finishSection("LISTENING", listenCorrect, check.listening.size)
                step = 2
                return
            }
            TypedStep(
                title = "Listening ${listenIndex + 1}/${check.listening.size}",
                prompt = "Listen and type the sentence.",
                input = listenInput,
                grade = listenGrade,
                onInput = { listenInput = it; listenGrade = null },
                onCheck = {
                    val g = LevelSkillCheck.gradeListening(q, listenInput)
                    listenGrade = g
                    if (g == WritingGrade.CORRECT) listenCorrect++
                },
                onSkip = { listenGrade = WritingGrade.WRONG },
                onPlay = { onPlayVoice(q.audioSrc ?: "", q.sentence) },
                answer = q.sentence,
                onNext = {
                    val next = listenIndex + 1
                    listenInput = ""
                    listenGrade = null
                    if (next < check.listening.size) listenIndex = next else {
                        finishSection("LISTENING", listenCorrect, check.listening.size)
                        step = 2
                    }
                },
            )
        }
        2 -> {
            val q = check.writing.getOrNull(writeIndex)
            if (q == null) {
                finishSection("WRITING", writeCorrect, check.writing.size)
                step = 3
                return
            }
            TypedStep(
                title = "Writing ${writeIndex + 1}/${check.writing.size}",
                prompt = q.gloss,
                input = writeInput,
                grade = writeGrade,
                onInput = { writeInput = it; writeGrade = null },
                onCheck = {
                    val g = LevelSkillCheck.gradeTyped(q.accepted, writeInput)
                    writeGrade = g
                    if (g == WritingGrade.CORRECT) writeCorrect++
                },
                onSkip = { writeGrade = WritingGrade.WRONG },
                onPlay = { onPlayVoice(q.audioSrc ?: "", q.term) },
                answer = q.term,
                onNext = {
                    val next = writeIndex + 1
                    writeInput = ""
                    writeGrade = null
                    if (next < check.writing.size) writeIndex = next else {
                        finishSection("WRITING", writeCorrect, check.writing.size)
                        step = 3
                    }
                },
            )
        }
        else -> {
            val q = check.speaking.getOrNull(speakIndex)
            if (q == null) {
                finishSection("SPEAKING", speakCorrect, check.speaking.size)
                step = 4
                return
            }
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
                        speakCorrect++
                        val next = speakIndex + 1
                        if (next < check.speaking.size) {
                            speakIndex = next
                        } else {
                            finishSection("SPEAKING", speakCorrect, check.speaking.size)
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
    // Mixed mock: reading MCQ first, then dictation, then writing, bounded by a band time limit.
    val limitSeconds = LevelSkillCheck.mockTimeLimitSeconds(check.band)
    val totalExpected = check.reading.size + check.listening.size + check.writing.size
    var seconds by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }
    var saved by remember { mutableStateOf(false) }
    var correct by remember { mutableIntStateOf(0) }
    fun finish(correctCount: Int) {
        if (!saved) {
            saved = true
            onSaveMock(check.band, correctCount, totalExpected)
        }
        finished = true
    }
    LaunchedEffect(finished) {
        while (!finished) {
            delay(1000)
            seconds++
            if (seconds >= limitSeconds && !finished) finish(correct)
        }
    }
    if (finished) {
        val pct = LevelSkillCheck.percent(correct, totalExpected)
        val timedOut = seconds >= limitSeconds
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                "⏱ ${if (timedOut) "Time up" else "Mock complete"} in ${seconds / 60}:${(seconds % 60).toString().padStart(2, '0')}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text("$correct/$totalExpected (${pct}%) — ${LevelSkillCheck.canDo(check.band, pct)}", fontWeight = FontWeight.SemiBold)
            Button(
                onClick = onDone,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                modifier = Modifier.fillMaxWidth(),
            ) { Text("Back to Practice") }
        }
        return
    }
    val remaining = (limitSeconds - seconds).coerceAtLeast(0)
    Text(
        text = "⏱ ${remaining / 60}:${(remaining % 60).toString().padStart(2, '0')} remaining (limit ${limitSeconds / 60} min)",
        fontWeight = FontWeight.Bold,
        color = if (remaining <= 60) Color(0xFFC0392B) else Color(0xFF3D7EA6),
    )
    // Stage 0 reading, 1 listening, 2 writing, 3 done — reuse BandCheck counters via local stages.
    var stage by remember { mutableIntStateOf(0) }
    when (stage) {
        0 -> MockReading(check, onAnswer = { c, _ ->
            correct += c; stage = 1
        })
        1 -> MockTyped(
            title = "Dictation",
            items = check.listening.map { it.sentence to it.audioSrc },
            onPlayVoice = onPlayVoice,
            onDone = { c, _ -> correct += c; stage = 2 },
        )
        else -> MockTyped(
            title = "Writing",
            items = check.writing.map { it.term to it.audioSrc },
            prompts = check.writing.map { it.gloss },
            acceptedList = check.writing.map { it.accepted },
            onPlayVoice = onPlayVoice,
            onDone = { c, _ ->
                correct += c
                finish(correct)
            },
        )
    }
}

@Composable
private fun MockReading(check: LevelSkillCheckData, onAnswer: (Int, Int) -> Unit) {
    var idx by remember { mutableIntStateOf(0) }
    var pick by remember { mutableStateOf<Int?>(null) }
    var correct by remember { mutableIntStateOf(0) }
    val q = check.reading.getOrNull(idx)
    if (q == null) {
        onAnswer(correct, check.reading.size)
        return
    }
    Text("Reading ${idx + 1}/${check.reading.size}", fontWeight = FontWeight.Bold)
    Text(q.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
    q.options.forEachIndexed { i, option ->
        val picked = pick == i
        Surface(
            modifier = Modifier.fillMaxWidth().clickable(enabled = pick == null) { pick = i },
            shape = RoundedCornerShape(12.dp),
            color = when {
                pick != null && i == q.correctIndex -> Color(0xFFDDF4DD)
                picked && i != q.correctIndex -> Color(0xFFFBE0E0)
                picked -> Color(0xFFDDF4FF)
                else -> MaterialTheme.colorScheme.surface
            },
        ) {
            Text(option, modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp))
        }
    }
    Button(
        onClick = {
            if (pick == q.correctIndex) correct++
            val next = idx + 1
            pick = null
            if (next < check.reading.size) idx = next else onAnswer(correct, check.reading.size)
        },
        enabled = pick != null,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
    ) { Text("Next") }
}

@Composable
private fun MockTyped(
    title: String,
    items: List<Pair<String, String?>>,
    prompts: List<String>? = null,
    acceptedList: List<Set<String>>? = null,
    onPlayVoice: (String, String?) -> Unit,
    onDone: (Int, Int) -> Unit,
) {
    var idx by remember { mutableIntStateOf(0) }
    var input by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf<WritingGrade?>(null) }
    var correct by remember { mutableIntStateOf(0) }
    val item = items.getOrNull(idx)
    if (item == null) {
        onDone(correct, items.size)
        return
    }
    val promptText = prompts?.getOrNull(idx) ?: "Listen and type the sentence."
    val accepted = acceptedList?.getOrNull(idx) ?: setOf(com.openlingo.app.ui.WritingPractice.normalize(item.first))
    TypedStep(
        title = "$title ${idx + 1}/${items.size}",
        prompt = promptText,
        input = input,
        grade = grade,
        onInput = { input = it; grade = null },
        onCheck = {
            val g = LevelSkillCheck.gradeTyped(accepted, input)
            grade = g
            if (g == WritingGrade.CORRECT) correct++
        },
        onSkip = { grade = WritingGrade.WRONG },
        onPlay = { onPlayVoice(item.second ?: "", item.first) },
        answer = item.first,
        onNext = {
            val next = idx + 1
            input = ""
            grade = null
            if (next < items.size) idx = next else onDone(correct, items.size)
        },
    )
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
    var remaining by remember(paper.band, sectionIndex) {
        mutableIntStateOf(ExamPractice.sectionTimeLimitSeconds(paper.band, currentSection))
    }
    var elapsed by remember { mutableIntStateOf(0) }
    var savedSections by remember { mutableStateOf(setOf<ExamSection>()) }
    var results by remember { mutableStateOf(listOf<ExamSectionResult>()) }

    var readingIndex by remember { mutableIntStateOf(0) }
    var readingPick by remember { mutableStateOf<Int?>(null) }
    var readingCorrect by remember { mutableIntStateOf(0) }
    var listenIndex by remember { mutableIntStateOf(0) }
    var listenInput by remember { mutableStateOf("") }
    var listenGrade by remember { mutableStateOf<WritingGrade?>(null) }
    var listenCorrect by remember { mutableIntStateOf(0) }
    var writeIndex by remember { mutableIntStateOf(0) }
    var writeInput by remember { mutableStateOf("") }
    var writeGrade by remember { mutableStateOf<WritingGrade?>(null) }
    var writeCorrect by remember { mutableIntStateOf(0) }

    fun totalFor(section: ExamSection): Int = when (section) {
        ExamSection.READING -> paper.reading.size
        ExamSection.LISTENING -> paper.listening.size
        ExamSection.WRITING -> paper.writing.size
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

    LaunchedEffect(paper.band, sectionIndex) {
        if (sectionIndex > sections.lastIndex) return@LaunchedEffect
        val section = sections[sectionIndex]
        remaining = ExamPractice.sectionTimeLimitSeconds(paper.band, section)
        while (remaining > 0) {
            delay(1000)
            remaining--
            elapsed++
        }
        if (section !in savedSections) {
            val correct = when (section) {
                ExamSection.READING -> readingCorrect
                ExamSection.LISTENING -> listenCorrect
                ExamSection.WRITING -> writeCorrect
            }
            finishSection(section, correct)
        }
    }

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
            ExamSection.READING -> {
                val q = paper.reading.getOrNull(readingIndex)
                if (q == null) {
                    Text("No reading questions available.")
                    LaunchedEffect(paper.band, sectionIndex) { finishSection(ExamSection.READING, 0) }
                } else {
                    Text("Reading ${readingIndex + 1}/${paper.reading.size}", fontWeight = FontWeight.Bold)
                    Text(q.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    q.options.forEachIndexed { i, option ->
                        val picked = readingPick == i
                        Surface(
                            modifier = Modifier.fillMaxWidth().clickable(enabled = readingPick == null) { readingPick = i },
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                readingPick != null && i == q.correctIndex -> Color(0xFFDDF4DD)
                                picked && i != q.correctIndex -> Color(0xFFFBE0E0)
                                picked -> Color(0xFFDDF4FF)
                                else -> MaterialTheme.colorScheme.surface
                            },
                        ) {
                            Text(option, modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp))
                        }
                    }
                    Button(
                        onClick = {
                            val finalCorrect = readingCorrect + if (readingPick == q.correctIndex) 1 else 0
                            readingCorrect = finalCorrect
                            val next = readingIndex + 1
                            readingPick = null
                            if (next < paper.reading.size) readingIndex = next else finishSection(ExamSection.READING, finalCorrect)
                        },
                        enabled = readingPick != null,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text(if (readingIndex + 1 < paper.reading.size) "Next" else "Finish reading") }
                }
            }
            ExamSection.LISTENING -> {
                val q = paper.listening.getOrNull(listenIndex)
                if (q == null) {
                    Text("No listening questions available.")
                    LaunchedEffect(paper.band, sectionIndex) { finishSection(ExamSection.LISTENING, 0) }
                } else {
                    TypedStep(
                        title = "Listening ${listenIndex + 1}/${paper.listening.size}",
                        prompt = "Listen and type the sentence.",
                        input = listenInput,
                        grade = listenGrade,
                        onInput = { listenInput = it; listenGrade = null },
                        onCheck = {
                            val g = LevelSkillCheck.gradeListening(q, listenInput)
                            listenGrade = g
                            if (g == WritingGrade.CORRECT) listenCorrect++
                        },
                        onSkip = { listenGrade = WritingGrade.WRONG },
                        onPlay = { onPlayVoice(q.audioSrc ?: "", q.sentence) },
                        answer = q.sentence,
                        onNext = {
                            val next = listenIndex + 1
                            listenInput = ""
                            listenGrade = null
                            if (next < paper.listening.size) listenIndex = next else finishSection(ExamSection.LISTENING, listenCorrect)
                        },
                    )
                }
            }
            ExamSection.WRITING -> {
                val q = paper.writing.getOrNull(writeIndex)
                if (q == null) {
                    Text("No writing questions available.")
                    LaunchedEffect(paper.band, sectionIndex) { finishSection(ExamSection.WRITING, 0) }
                } else {
                    TypedStep(
                        title = "Writing ${writeIndex + 1}/${paper.writing.size}",
                        prompt = q.gloss,
                        input = writeInput,
                        grade = writeGrade,
                        onInput = { writeInput = it; writeGrade = null },
                        onCheck = {
                            val g = LevelSkillCheck.gradeTyped(q.accepted, writeInput)
                            writeGrade = g
                            if (g == WritingGrade.CORRECT) writeCorrect++
                        },
                        onSkip = { writeGrade = WritingGrade.WRONG },
                        onPlay = { onPlayVoice(q.audioSrc ?: "", q.term) },
                        answer = q.term,
                        onNext = {
                            val next = writeIndex + 1
                            writeInput = ""
                            writeGrade = null
                            if (next < paper.writing.size) writeIndex = next else finishSection(ExamSection.WRITING, writeCorrect)
                        },
                    )
                }
            }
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
