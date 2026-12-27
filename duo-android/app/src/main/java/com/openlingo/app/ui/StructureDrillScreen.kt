package com.openlingo.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.feedback.Haptics
import com.openlingo.app.grammar.AnswerGrader
import com.openlingo.app.grammar.ErrorHint
import com.openlingo.app.grammar.drills.Paradigm
import com.openlingo.app.grammar.drills.ParadigmEntry
import com.openlingo.app.ui.theme.isDark

/**
 * The generated conjugation drill: browse a paradigm, hear its forms, quiz on them.
 *
 * Nothing here is authored content and nothing here is graded by the progress tables.
 * The screen renders what [com.openlingo.app.grammar.drills.StructureDrill] extracted from the
 * lessons the learner already has, and [ParadigmEntry.accepts] is the same comparison the
 * lesson uses, so a form that a lesson would have accepted is a form the drill accepts.
 * It is a study surface: no answer submitted here reaches `challenge_progress`,
 * `mistakes` or `exercise_type_stats`, so it cannot pollute adaptive difficulty.
 *
 * [paradigms] is the generated list for the unit, so a newly authored paradigm appears
 * here the next time this composable recomposes — there is no per-focus code in this file
 * and no per-focus branch anywhere below.
 */
@Composable
fun StructureDrillScreen(
    unitTitle: String,
    paradigms: List<Paradigm>,
    onPlayVoice: (audioSrc: String, fallbackText: String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    hapticsEnabled: Boolean = true,
) {
    // Null means "browsing the tables"; a non-null index means "quizzing that paradigm".
    var quizFocus by remember { mutableStateOf<String?>(null) }
    var selectedFocus by remember { mutableIntStateOf(0) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .widthIn(max = 640.dp)
                .fillMaxWidth()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
        DrillHeader(title = "Conjugation Drills", subtitle = unitTitle, onBack = onBack)

        val quiz = paradigms.firstOrNull { it.focus == quizFocus }
        if (quiz != null && !quiz.isEmpty) {
            ParadigmQuiz(
                paradigm = quiz,
                onPlayVoice = onPlayVoice,
                onExit = { quizFocus = null },
                hapticsEnabled = hapticsEnabled,
            )
            Spacer(modifier = Modifier.height(16.dp))
            return@Column
        }

        val totalForms = paradigms.sumOf { it.entries.size }
        Text(
            text = if (totalForms == 0) {
                "Generated from the grammar this unit teaches"
            } else {
                "$totalForms forms across ${paradigms.size} patterns · generated from this unit's " +
                    "lessons · tap 🔊 to hear one"
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        if (paradigms.isEmpty()) {
            ParadigmEmptyState()
        } else {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(paradigms, key = { it.focus }) { paradigm ->
                    DrillChip(
                        text = paradigm.heading,
                        isSelected = paradigm.focus == paradigms[selectedFocus.coerceIn(paradigms.indices)].focus,
                        onClick = { selectedFocus = paradigms.indexOf(paradigm) },
                    )
                }
            }

            val selected = paradigms[selectedFocus.coerceIn(paradigms.indices)]
            if (selected.isEmpty) {
                ParadigmEmptyState()
            } else {
                ParadigmTable(
                    paradigm = selected,
                    onPlayVoice = onPlayVoice,
                    onPractise = { quizFocus = selected.focus },
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

/** The drill's chrome: a back arrow and what is being drilled, as on the vocabulary list. */
@Composable
private fun DrillHeader(title: String, subtitle: String, onBack: () -> Unit) {
    val accentBlue = if (MaterialTheme.colorScheme.isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clickable(role = Role.Button, onClick = onBack)
                .semantics { contentDescription = "Back" },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "←",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = accentBlue,
            )
        }
        Spacer(modifier = Modifier.width(4.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/**
 * One paradigm as a table: the person or sentence on the left, the form it takes on the
 * right, a speaker to hear it. Rows whose prompt named a lemma are grouped under that
 * lemma, so a verb's forms sit together instead of being scattered by lesson order.
 */
@Composable
private fun ParadigmTable(
    paradigm: Paradigm,
    onPlayVoice: (String, String) -> Unit,
    onPractise: () -> Unit,
) {
    val accentBlue = if (MaterialTheme.colorScheme.isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = paradigm.heading,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "${paradigm.entries.size} " +
                            (if (paradigm.entries.size == 1) "form" else "forms"),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Button(
                    onClick = onPractise,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                ) {
                    Text(
                        text = "PRACTISE",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                    )
                }
            }

            val groups = paradigm.lemmas.map { it to paradigm.entriesFor(it) } +
                listOf<Pair<String?, List<ParadigmEntry>>>(null to paradigm.entriesFor(null))
            groups.filter { it.second.isNotEmpty() }.forEach { (lemma, entries) ->
                if (lemma != null) {
                    Text(
                        text = lemma,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentBlue,
                    )
                }
                entries.forEach { entry -> ParadigmRow(entry = entry, onPlayVoice = onPlayVoice) }
            }
        }
    }
}

/** One row of the table: the slot it fills, the form that fills it, and a way to hear it. */
@Composable
private fun ParadigmRow(entry: ParadigmEntry, onPlayVoice: (String, String) -> Unit) {
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val audioBg = if (isDark) Color(0xFF1E3A50) else Color(0xFFE5F5FF)
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = entry.cue,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (!entry.romaji.isNullOrBlank()) {
                Text(text = entry.romaji, fontSize = 12.sp, color = accentBlue)
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = entry.form,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(modifier = Modifier.width(8.dp))
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(audioBg, CircleShape)
                .clickable(role = Role.Button) { onPlayVoice(entry.audioSrc.orEmpty(), entry.form) }
                .semantics { contentDescription = "Play audio for ${entry.form}" },
            contentAlignment = Alignment.Center,
        ) {
            Text(text = "🔊", fontSize = 18.sp)
        }
    }
}

/**
 * The quiz. One form at a time, typed by the learner and graded by
 * [ParadigmEntry.accepts] — the same [AnswerGrader] comparison `FILL_BLANK` uses, so a
 * missing accent and a full-width IME are forgiven and a Japanese dakuten is not.
 *
 * The near-misses the curriculum tagged are shown with the reason it gives, which is why
 * a wrong answer can say "Right tense, wrong person" instead of only "incorrect".
 */
@Composable
private fun ParadigmQuiz(
    paradigm: Paradigm,
    onPlayVoice: (String, String) -> Unit,
    onExit: () -> Unit,
    hapticsEnabled: Boolean = true,
) {
    val context = LocalContext.current
    BackHandler { onExit() }
    val entries = paradigm.entries
    var index by remember { mutableIntStateOf(0) }
    var typed by remember { mutableStateOf("") }
    var graded by remember { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }

    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val entry = entries[index.coerceIn(entries.indices)]
    val isCorrect = graded && entry.accepts(typed)
    val missed = graded && !isCorrect
    val typedDistractor = if (missed) {
        entry.distractors.firstOrNull { AnswerGrader.normalize(it.form) == AnswerGrader.normalize(typed) }
    } else {
        null
    }
    val submitAnswer: () -> Unit = {
        if (!graded && typed.isNotBlank()) {
            graded = true
            val correct = entry.accepts(typed)
            if (correct) {
                correctCount += 1
                if (hapticsEnabled) Haptics.correct(context)
            } else {
                if (hapticsEnabled) Haptics.incorrect(context)
            }
        }
    }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clickable(role = Role.Button, onClick = onExit)
                .semantics { contentDescription = "Back to patterns" },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "←",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = accentBlue,
            )
        }
        Spacer(modifier = Modifier.width(4.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = paradigm.heading,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "Form ${index + 1} of ${entries.size} · nothing is saved",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            entry.lemma?.let {
                Text(text = it, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = accentBlue)
            }
            Text(
                text = promptWithBlank(entry.prompt, accentBlue),
                style = MaterialTheme.typography.titleMedium,
                lineHeight = 26.sp,
                color = MaterialTheme.colorScheme.onSurface,
            )
            OutlinedTextField(
                value = typed,
                onValueChange = { if (!graded) typed = it },
                enabled = !graded,
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { submitAnswer() }),
                placeholder = { Text("Type the form") },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }

    if (graded) {
        val feedbackBg = when {
            isCorrect && isDark -> Color(0xFF14351F)
            isCorrect -> Color(0xFFD7FFB8)
            isDark -> Color(0xFF3E181B)
            else -> Color(0xFFFFDFE0)
        }
        val feedbackText = if (isDark) {
            if (isCorrect) Color(0xFFC8F7CE) else Color(0xFFFFD0D0)
        } else {
            Color(0xFF1F2937)
        }
        val secondaryFeedbackText = if (isDark) Color(0xFFE5BABA) else Color(0xFF6B4B4B)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = feedbackBg,
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isCorrect) "✓ Correct!" else "✗ Correct answer: ${entry.form}",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = feedbackText,
                        modifier = Modifier.weight(1f),
                    )
                    // Hearing the right form immediately is the point of a conjugation
                    // drill: the near-miss and the answer differ by one suffix.
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(if (isDark) MaterialTheme.colorScheme.surface else Color.White, CircleShape)
                            .clickable(role = Role.Button) { onPlayVoice(entry.audioSrc.orEmpty(), entry.form) }
                            .semantics { contentDescription = "Play audio for ${entry.form}" },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "🔊", fontSize = 16.sp)
                    }
                }
                if (missed) {
                    // The diagnosis is derived, not authored: ErrorHint says the same
                    // thing here as it does when the learner picks this tile in a
                    // lesson, from the same tag and the same focus.
                    val typedWhy = typedDistractor?.let {
                        ErrorHint.forChoice(it.form, entry.form, it.errorTag, entry.focus)
                    }
                    Text(
                        text = typedWhy ?: ErrorHint.forTypedAnswer(typed, entry.form, entry.focus).orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 18.sp,
                        color = feedbackText,
                    )
                    entry.distractors.filter { it !== typedDistractor }.forEach { distractor ->
                        val why = ErrorHint.forChoice(
                            chosenText = distractor.form,
                            correctText = entry.form,
                            errorTag = distractor.errorTag,
                            focus = entry.focus,
                        )
                        if (why != null) {
                            Text(
                                text = "✗ $why",
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                                color = secondaryFeedbackText,
                            )
                        }
                    }
                }
            }
        }
    }

    Button(
        onClick = {
            if (graded) {
                if (index + 1 < entries.size) {
                    index += 1
                    typed = ""
                    graded = false
                } else {
                    onExit()
                }
            } else {
                submitAnswer()
            }
        },
        enabled = graded || typed.isNotBlank(),
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2E9E6B),
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
    ) {
        Text(
            text = when {
                !graded -> "CHECK"
                index + 1 < entries.size -> "NEXT FORM"
                else -> "FINISH · $correctCount/${entries.size}"
            },
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
        )
    }
}

/**
 * A focus that teaches no drillable form. Said plainly, because a table with no rows and
 * no explanation reads as a bug the learner cannot report usefully.
 */
@Composable
private fun ParadigmEmptyState() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "📖 No conjugation drill here yet",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = "A drill is generated from the lessons themselves, so this pattern only " +
                    "appears once a lesson in this unit asks for one of its forms. Nothing is " +
                    "missing — there is just no form to table yet.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** The app's lesson-node chip: green when selected, flat grey when not. */
@Composable
private fun DrillChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .defaultMinSize(minHeight = 48.dp)
            .background(
                if (isSelected) Color(0xFF2E9E6B) else MaterialTheme.colorScheme.surfaceVariant,
                RoundedCornerShape(10.dp),
            )
            .clickable(role = Role.Tab, onClick = onClick)
            .semantics {
                selected = isSelected
                role = Role.Tab
            }
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/** Renders the authored `___` run in the accent colour, as the lesson prompt does. */
private fun promptWithBlank(prompt: String, blankColor: Color = Color(0xFF3D7EA6)) = buildAnnotatedString {
    val run = Regex("_{3,}").find(prompt)
    if (run == null) {
        append(prompt)
        return@buildAnnotatedString
    }
    append(prompt.substring(0, run.range.first))
    withStyle(SpanStyle(color = blankColor, fontWeight = FontWeight.Bold)) {
        append(BLANK_PLACEHOLDER)
    }
    append(prompt.substring(run.range.last + 1))
}

private const val BLANK_PLACEHOLDER = "______"
