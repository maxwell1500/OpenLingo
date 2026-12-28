package com.openlingo.app.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.grammar.GrammarFocus
import com.openlingo.app.ui.theme.isDark

private const val TRIM_PUNCTUATION = "¿¡!?.,;:\"'。、？！「」"

private fun normalizeVocabMatchKey(text: String): String =
    text.trim().trim { it in TRIM_PUNCTUATION }.lowercase()


@Composable
fun PracticeTabScreen(
    onPlayVoice: (String, String?) -> Unit,
    onStartPractice: () -> Unit,
    mistakes: List<com.openlingo.app.data.local.entities.MistakeEntry> = emptyList(),
    onClearAllMistakes: () -> Unit = {},
    courseComplete: Boolean = false,
    vocabList: List<com.openlingo.app.data.local.entities.VocabScheduleEntity> = emptyList(),
    allVocabList: List<com.openlingo.app.data.local.entities.VocabScheduleEntity> = vocabList,
    dueVocabCount: Int = 0,
    onReviewVocab: (com.openlingo.app.data.local.entities.VocabScheduleEntity, Int) -> Unit = { _, _ -> },
    unlockedWords: List<com.openlingo.app.ui.UnitWord> = emptyList(),
    dictionary: com.openlingo.app.dictionary.Dictionary = com.openlingo.app.dictionary.Dictionary.EMPTY,
    onStartSpeakingPractice: () -> Unit = {},
    onStartWritingPractice: () -> Unit = {},
    onStartListeningPractice: () -> Unit = {},
    onStartDialoguePractice: () -> Unit = {},
    onStartSkillCheck: () -> Unit = {},
    skillCheckScore: com.openlingo.app.data.local.entities.CheckpointScoreEntity? = null,
    checkpointStars: Map<String, Int> = emptyMap(),
    skillBandScores: Map<String, com.openlingo.app.data.local.entities.CheckpointScoreEntity> = emptyMap(),
    courseId: Int = 1,
    onStartLevelSkillCheck: () -> Unit = {},
    showRomaji: Boolean = true,
    onToggleRomaji: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val accentBlueBright = if (isDark) Color(0xFF8CD0FF) else Color(0xFF1899D6)
    val accentGreen = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
    val accentOrange = if (isDark) Color(0xFFF6B26B) else Color(0xFFE67E22)
    var showFlashcards by rememberSaveable { mutableStateOf(false) }
    var studyAllFlashcards by rememberSaveable { mutableStateOf(false) }
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // Course complete celebration — shown when all lessons done and no mistakes.
        if (courseComplete && mistakes.isEmpty()) {
            item(key = "course_complete") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF2E9E6B)),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .background(Color(0xFF2E9E6B), CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(text = "🎉", fontSize = 28.sp)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Course mastered!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = accentGreen,
                            )
                            Text(
                                text = "All lessons complete and no pending mistakes. Keep reviewing with flashcards to stay sharp.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }
            }
        }
        // Primary action: practice weaknesses (missed challenges) or general review.
        if (mistakes.isNotEmpty()) {
            item(key = "practice_weaknesses") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onStartPractice() },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFE67E22)),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .background(Color(0xFFE67E22), CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(text = "🎯", fontSize = 28.sp)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Practice your ${mistakes.size} weakness${if (mistakes.size == 1) "" else "es"}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = accentOrange,
                            )
                            Text(
                                text = "Review your mistakes — each one leaves the list once you answer it correctly",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Color(0xFF2E9E6B), RoundedCornerShape(12.dp))
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "GO",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                            )
                        }
                    }
                }
            }
        }

        item(key = "speaking_practice") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onStartSpeakingPractice() },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF2E9E6B)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .background(Color(0xFF2E9E6B), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "🎙", fontSize = 26.sp)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Speaking practice",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "Listen, shadow a sentence, record yourself and compare.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        item(key = "writing_practice") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onStartWritingPractice() },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF3D7EA6)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .background(Color(0xFF3D7EA6), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "✍", fontSize = 26.sp)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Writing practice",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "Type the target word from its English meaning.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        item(key = "listening_practice") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onStartListeningPractice() },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF8C6B1F)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .background(Color(0xFF8C6B1F), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "👂", fontSize = 26.sp)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Listening practice",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "Listen to a clip and type the sentence you hear.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        item(key = "dialogue_practice") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onStartDialoguePractice() },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF8C6B1F)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .background(Color(0xFF8C6B1F), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "💬", fontSize = 26.sp)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Dialogue practice",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "Listen to short conversations and answer comprehension questions.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        item(key = "skill_check") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onStartSkillCheck() },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF6C5CE7)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .background(Color(0xFF6C5CE7), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "📊", fontSize = 26.sp)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Quick skills check",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = skillCheckScore?.let {
                                "Latest saved: ${it.correct}/${it.total} • mixed writing + listening"
                            } ?: "A short mixed check of writing and listening.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        item(key = "level_skill_check") {
            val band = com.openlingo.app.ui.LevelSkillCheck.currentBand(courseId, checkpointStars)
            val sectionLabels = mapOf(
                "READING" to "Reading",
                "LISTENING" to "Listening",
                "WRITING" to "Writing",
                "SPEAKING" to "Speaking",
                "MOCK" to "Mock",
                "EXAM_READING" to "Exam reading",
                "EXAM_LISTENING" to "Exam listening",
                "EXAM_WRITING" to "Exam writing",
                "EXAM" to "Exam",
            )
            val latest = listOf(
                "READING", "LISTENING", "WRITING", "SPEAKING", "MOCK",
                "EXAM_READING", "EXAM_LISTENING", "EXAM_WRITING", "EXAM",
            )
                .mapNotNull { section ->
                    skillBandScores["$band:$section"]?.let {
                        "${sectionLabels[section] ?: section} ${it.correct}/${it.total}"
                    }
                }
                .joinToString(" • ")
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onStartLevelSkillCheck() },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF6C5CE7)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .background(Color(0xFF6C5CE7), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "🏆", fontSize = 26.sp)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Level $band exam",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = latest.ifBlank { "Reading • listening • writing • speaking + timed mock + optional practice exam" },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        // Flashcards / vocab review banner (always available).
        item(key = "fsrs_banner") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        studyAllFlashcards = false
                        showFlashcards = true
                    },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF3D7EA6)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .background(Color(0xFF3D7EA6), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(text = "🃏", fontSize = 28.sp)
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            // `fill = false` and `weight` is the whole fix for the badge.
                            // A Row measures its *unweighted* children first, so the badge
                            // below is measured against this Row's full max width and takes
                            // the width its text needs; only what is left over reaches this
                            // title, which then wraps. With the title unweighted it claimed
                            // the whole row first, the badge was measured with a max width of
                            // zero, and its text laid out one character per line down a
                            // zero-width pill: a count nobody could read.
                            Text(
                                text = "FSRS Spaced Repetition",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = accentBlueBright,
                                modifier = Modifier.weight(1f, fill = false),
                            )
                            if (dueVocabCount > 0) {
                                DueBadge(dueVocabCount)
                            }
                        }
                        Text(
                            text = fsrsBannerSummary(allVocabList.size, dueVocabCount),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        if (dueVocabCount > 0 && allVocabList.size > dueVocabCount) {
                            TextButton(
                                onClick = {
                                    studyAllFlashcards = true
                                    showFlashcards = true
                                },
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                            ) {
                                Text(
                                    text = "Practice all ${allVocabList.size} cards",
                                    fontSize = 12.sp,
                                    color = accentBlue,
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Tap to review",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentBlue,
                    )
                }
            }
        }
        // Section: Mistakes to review (SRS dumbbell) — retry clears the entry.
        if (mistakes.isNotEmpty()) {
            item(key = "mistakes_review") {
                MistakesReviewCard(
                    mistakes = mistakes,
                    onClearAllMistakes = onClearAllMistakes,
                )
            }
        }

        // Section: what this learner has actually met, and nothing else.
        item(key = "vocab_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Vocabulary Bank",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "${unlockedWords.size} ${if (unlockedWords.size == 1) "word" else "words"} unlocked",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = accentGreen,
                    )
                    if (courseId == 2) {
                        RomajiToggle(
                            showRomaji = showRomaji,
                            onToggle = onToggleRomaji,
                        )
                    }
                }
            }
        }

        // The count above and the list below are the same derivation, so they cannot
        // disagree: [com.openlingo.app.ui.LearnerVocabulary.wordsMet] over completed challenges.
        // A fresh install has completed nothing, so both are empty and the section says so
        // rather than claiming words the learner has not met.
        if (unlockedWords.isEmpty()) {
            item(key = "vocab_empty") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = "No words unlocked yet",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "Every word you answer correctly in a lesson lands here, so " +
                                "this list starts empty and fills up as you learn.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        } else {
            itemsIndexed(
                items = unlockedWords,
                key = { index, word -> "${word.lessonTitle}_${word.term}_$index" },
            ) { _, word ->
                UnlockedWordCard(
                    word = word,
                    dictionary = dictionary,
                    onPlayVoice = onPlayVoice,
                    showRomaji = showRomaji,
                )
            }
        }
    }
    if (showFlashcards) {
        VocabFlashcardsDialog(
            vocabList = if (studyAllFlashcards) allVocabList else vocabList,
            unlockedWords = unlockedWords,
            onPlayVoice = onPlayVoice,
            onReviewVocab = onReviewVocab,
            onDismiss = {
                showFlashcards = false
                studyAllFlashcards = false
            },
            showRomaji = showRomaji,
            showRomajiToggle = courseId == 2,
            onToggleRomaji = onToggleRomaji,
        )
    }
}

/**
 * The due count as a badge: a pill with the number and the word DUE on one line.
 *
 * `wrapContentWidth(unbounded = true)` is the second half of the fix, and it
 * holds whatever the row around it does: the badge is measured against an
 * unbounded width, so its `Text` is laid out on a single line at its intrinsic
 * width instead of wrapping to one character per line. A badge is the one thing
 * in this card that must never be the thing that gives way, so it takes its own
 * width and the title wraps around it rather than the other way round.
 */
@Composable
private fun DueBadge(dueVocabCount: Int) {
    Box(
        modifier = Modifier
            .wrapContentWidth(unbounded = true)
            .background(Color(0xFFE67E22), RoundedCornerShape(8.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp),
    ) {
        Text(
            text = dueBadgeLabel(dueVocabCount),
            color = Color.White,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
        )
    }
}

/**
 * The line under the FSRS banner's title.
 *
 * Three states, and the empty one is the one the screen used to get wrong: with
 * no words met there are no cards, which is not the same as cards that are all
 * caught up, and the learner is told which one they are looking at. The counts
 * arrive as arguments, so the sentence and the badge beside it cannot come from
 * two different places.
 */
internal fun fsrsBannerSummary(vocabCount: Int, dueCount: Int): String = when {
    vocabCount == 0 -> "No cards yet — every word you meet in a lesson becomes one."
    dueCount == 1 -> "1 card due for optimal memory retention"
    dueCount > 1 -> "$dueCount cards due for optimal memory retention"
    else -> "All cards caught up! Practice ahead anytime."
}

/**
 * The badge's own text. Kept beside [fsrsBannerSummary] for the same reason: one
 * count, one place that turns it into words, so the pill and the sentence can
 * never print different numbers.
 */
internal fun dueBadgeLabel(dueCount: Int): String = "$dueCount DUE"

@Composable
private fun VocabFlashcardsDialog(
    vocabList: List<com.openlingo.app.data.local.entities.VocabScheduleEntity>,
    unlockedWords: List<com.openlingo.app.ui.UnitWord>,
    onPlayVoice: (String, String?) -> Unit,
    onReviewVocab: (com.openlingo.app.data.local.entities.VocabScheduleEntity, Int) -> Unit,
    onDismiss: () -> Unit,
    showRomaji: Boolean = true,
    showRomajiToggle: Boolean = false,
    onToggleRomaji: () -> Unit = {},
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val frontCardBg = if (isDark) Color(0xFF162B3D) else Color(0xFFF0F9FF)
    val frontCardText = if (isDark) Color(0xFFE8F3FC) else Color(0xFF1E293B)
    val frontCardSubText = if (isDark) Color(0xFFB7D3EA) else Color(0xFF475569)
    val frontCardHint = if (isDark) Color(0xFF90B2CE) else Color(0xFF94A3B8)
    val backCardBg = if (isDark) Color(0xFF332613) else Color(0xFFFFFBEB)
    val backCardTitle = if (isDark) Color(0xFFFCD34D) else Color(0xFFB45309)
    val backCardRomaji = if (isDark) Color(0xFFFBBF24) else Color(0xFFD97706)
    val backCardBody = if (isDark) Color(0xFFFDE68A) else Color(0xFF78350F)
    val accentGreen = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
    val accentRed = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
    val accentAmber = if (isDark) Color(0xFFE9C46A) else Color(0xFF8C6B1F)

    var currentIndex by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    val cards = remember {
        androidx.compose.runtime.mutableStateListOf<com.openlingo.app.data.local.entities.VocabScheduleEntity>().apply {
            addAll(vocabList.shuffled())
        }
    }
    val againCounts = remember { androidx.compose.runtime.mutableStateMapOf<String, Int>() }

    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(400),
        label = "cardFlip",
    )

    androidx.compose.ui.window.Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .padding(8.dp),
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (cards.isEmpty()) {
                            "🃏 Flashcards"
                        } else {
                            "🃏 Flashcards (${currentIndex + 1}/${cards.size})"
                        },
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    if (showRomajiToggle) {
                        RomajiToggle(
                            showRomaji = showRomaji,
                            onToggle = onToggleRomaji,
                            modifier = Modifier.padding(end = 4.dp),
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clickable(role = Role.Button, onClick = onDismiss)
                            .semantics { contentDescription = "Close flashcards" },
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

                if (currentIndex < cards.size) {
                    val currentWord = cards[currentIndex]
                    var recallInput by remember(currentIndex, currentWord.id) { mutableStateOf("") }
                    var recallGrade by remember(currentIndex, currentWord.id) { mutableStateOf<com.openlingo.app.ui.WritingGrade?>(null) }
                    val recallIsGraded = recallGrade == com.openlingo.app.ui.WritingGrade.CORRECT ||
                        recallGrade == com.openlingo.app.ui.WritingGrade.WRONG
                    val reviewContext = remember(currentWord, unlockedWords) {
                        com.openlingo.app.ui.VocabReviewContexts.contextFor(currentWord, unlockedWords)
                    }

                    // 3D Flip Card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 200.dp)
                            .graphicsLayer {
                                rotationY = rotation
                                cameraDistance = 12f * density
                            }
                            .clickable(enabled = recallIsGraded) { isFlipped = !isFlipped },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (rotation <= 90f) frontCardBg else backCardBg,
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            2.dp,
                            if (rotation <= 90f) Color(0xFF3D7EA6) else Color(0xFFF59E0B),
                        ),
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 200.dp).padding(16.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (rotation <= 90f) {
                                // Production prompt: English meaning first; recall the target word.
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    val cloze = reviewContext.clozeSentence
                                    Text(
                                        text = cloze ?: currentWord.translation,
                                        style = if (cloze != null) MaterialTheme.typography.titleLarge else MaterialTheme.typography.headlineMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = frontCardText,
                                    )
                                    if (!recallIsGraded) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = "Type or check your answer below to flip",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = frontCardSubText,
                                        )
                                    }
                                    if (cloze != null) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = currentWord.translation,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = frontCardSubText,
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "Type the target word, then tap to see context 🔄",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = frontCardHint,
                                    )
                                }
                            } else {
                                // Back of card (mirrored for natural readability)
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier.graphicsLayer { rotationY = 180f },
                                ) {
                                    Text(
                                        text = currentWord.foreign,
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = backCardTitle,
                                    )
                                    if (shouldShowRomaji(showRomaji, currentWord.romaji)) {
                                        Text(
                                            text = currentWord.romaji.orEmpty(),
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = backCardRomaji,
                                            fontWeight = FontWeight.SemiBold,
                                        )
                                    }
                                    if (!reviewContext.exampleSentence.isNullOrBlank()) {
                                        Text(
                                            text = reviewContext.exampleSentence,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = backCardBody,
                                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                        )
                                    }
                                    val targetKey = remember(currentWord.foreign) {
                                        normalizeVocabMatchKey(currentWord.foreign)
                                    }
                                    val activeWordAudio = remember(targetKey, unlockedWords) {
                                        unlockedWords.firstOrNull {
                                            normalizeVocabMatchKey(it.term) == targetKey
                                        }?.audioSrc
                                    }
                                    val cardAudio = activeWordAudio ?: reviewContext.audioSrc ?: currentWord.audioSrc
                                    if (cardAudio != null) {
                                        Button(
                                            onClick = { onPlayVoice(cardAudio, currentWord.foreign) },
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3D7EA6)),
                                            shape = CircleShape,
                                            contentPadding = androidx.compose.foundation.layout.PaddingValues(6.dp),
                                            modifier = Modifier
                                                .size(48.dp)
                                                .semantics { contentDescription = "Play audio for ${currentWord.foreign}" },
                                        ) {
                                            Text(text = "🔊", fontSize = 16.sp)
                                        }
                                    }
                                    Text(
                                        text = "Category: ${currentWord.category}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = backCardBody,
                                    )
                                }
                            }
                        }
                    }
                    if (!isFlipped) {
                        OutlinedTextField(
                            value = recallInput,
                            onValueChange = { recallInput = it; recallGrade = null },
                            label = { Text("Type the target word") },
                            singleLine = true,
                            enabled = !recallIsGraded,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                            keyboardActions = KeyboardActions(
                                onDone = {
                                    if (!recallIsGraded) {
                                        recallGrade = com.openlingo.app.ui.VocabRecallPractice.grade(currentWord, recallInput)
                                    }
                                },
                            ),
                            modifier = Modifier.fillMaxWidth(),
                        )
                        if (!recallIsGraded) {
                            Button(
                                onClick = {
                                    recallGrade = com.openlingo.app.ui.VocabRecallPractice.grade(currentWord, recallInput)
                                },
                                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp),
                                shape = RoundedCornerShape(12.dp),
                            ) { Text("Check recall") }
                        }
                        when (recallGrade) {
                            com.openlingo.app.ui.WritingGrade.CORRECT -> Text("✓ Correct — tap the card to see its example.", color = accentGreen, fontWeight = FontWeight.SemiBold)
                            com.openlingo.app.ui.WritingGrade.WRONG -> Text("Target: ${currentWord.foreign} — tap the card to see its example.", color = accentRed, fontWeight = FontWeight.SemiBold)
                            com.openlingo.app.ui.WritingGrade.EMPTY -> Text("Type the target word first.", color = accentAmber)
                            null -> Unit
                        }
                    }
                    if (recallIsGraded && isFlipped) {
                        Text("Rate how well you recalled it", fontWeight = FontWeight.SemiBold)
                        // FSRS 4-button Answer Actions (Again, Hard, Good, Easy)
                        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Button(
                                onClick = {
                                    val updated = com.openlingo.app.data.fsrs.FsrsScheduler.schedule(
                                        currentWord,
                                        com.openlingo.app.data.fsrs.FsrsScheduler.RATING_AGAIN,
                                    )
                                    onReviewVocab(currentWord, com.openlingo.app.data.fsrs.FsrsScheduler.RATING_AGAIN)
                                    val requeues = againCounts[currentWord.id] ?: 0
                                    if (requeues < 2) {
                                        againCounts[currentWord.id] = requeues + 1
                                        cards.add(updated)
                                    }
                                    isFlipped = false
                                    if (currentIndex + 1 < cards.size) currentIndex++ else onDismiss()
                                },
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isDark) Color(0xFF421C20) else Color(0xFFFFDFE0),
                                ),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(4.dp),
                            ) {
                                Text(text = "Again ✕", color = accentRed, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                            Button(
                                onClick = {
                                    onReviewVocab(currentWord, com.openlingo.app.data.fsrs.FsrsScheduler.RATING_HARD)
                                    isFlipped = false
                                    if (currentIndex + 1 < cards.size) currentIndex++ else onDismiss()
                                },
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isDark) Color(0xFF3E3012) else Color(0xFFFFF3C4),
                                ),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(4.dp),
                            ) {
                                Text(text = "Hard", color = if (isDark) Color(0xFFFBBF24) else Color(0xFFD97706), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Button(
                                onClick = {
                                    onReviewVocab(currentWord, com.openlingo.app.data.fsrs.FsrsScheduler.RATING_GOOD)
                                    isFlipped = false
                                    if (currentIndex + 1 < cards.size) currentIndex++ else onDismiss()
                                },
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isDark) Color(0xFF1B3A26) else Color(0xFFE8F5E9),
                                ),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(4.dp),
                            ) {
                                Text(text = "Good ✓", color = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E7D32), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                            Button(
                                onClick = {
                                    onReviewVocab(currentWord, com.openlingo.app.data.fsrs.FsrsScheduler.RATING_EASY)
                                    isFlipped = false
                                    if (currentIndex + 1 < cards.size) currentIndex++ else onDismiss()
                                },
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isDark) Color(0xFF163348) else Color(0xFFE0F2FE),
                                ),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(4.dp),
                            ) {
                                Text(text = "Easy ✨", color = if (isDark) Color(0xFF7DD3FC) else Color(0xFF0284C7), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }
                        }
                    }
                    }
                } else {
                    // No cards yet. A learner who has met no words gets this, not
                    // "1/0" over an empty panel: the deck is empty because there
                    // is nothing in it for them yet, and that is the honest
                    // reason to print here.
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "No cards yet",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "Every word you answer correctly in a lesson becomes a " +
                                "review card, so this fills up as you learn.",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}

/**
 * One word the learner has met, with the gloss and the clip the offline dictionary
 * supplies. The dictionary is the only place the app states a meaning outright, so a
 * word it cannot gloss renders without one rather than with a guess.
 */
@Composable
private fun UnlockedWordCard(
    word: com.openlingo.app.ui.UnitWord,
    dictionary: com.openlingo.app.dictionary.Dictionary,
    onPlayVoice: (String, String?) -> Unit,
    showRomaji: Boolean = true,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val audioBg = if (isDark) Color(0xFF1E3A50) else Color(0xFFE5F5FF)
    val entry = remember(word, dictionary) { dictionary.lookup(word.term) }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = word.term,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                val romaji = word.romaji ?: entry?.romaji
                if (shouldShowRomaji(showRomaji, romaji)) {
                    Text(
                        text = romaji.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 12.sp,
                        color = accentBlue,
                    )
                }
                val gloss = entry?.gloss
                if (!gloss.isNullOrBlank()) {
                    Text(
                        text = gloss,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Text(
                    text = word.lessonTitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            val audioSrc = word.audioSrc ?: entry?.audioSrc
            if (audioSrc != null) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(audioBg, CircleShape)
                        .clickable(role = Role.Button) { onPlayVoice(audioSrc, word.term) }
                        .semantics { contentDescription = "Play audio for ${word.term}" },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(text = "🔊", fontSize = 18.sp)
                }
            }
        }
    }
}

@Composable
private fun MistakesReviewCard(
    mistakes: List<com.openlingo.app.data.local.entities.MistakeEntry>,
    onClearAllMistakes: () -> Unit = {},
) {
    var confirmClear by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFE67E22)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(text = "📋", fontSize = 24.sp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Your missed challenges (${mistakes.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "Each one shows its rule first — read it, then retry",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            mistakes.take(5).forEach { mistake ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = "•",
                        fontSize = 14.sp,
                        color = Color(0xFFE67E22),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = mistake.question,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                        )
                        // WI-16: the review entry names the lesson and the grammar
                        // point, then shows the rule itself. A re-ask with no
                        // explanation is the memorization loop this card exists
                        // to break, so the rule is readable *before* the retry,
                        // while the learner is still deciding what to answer.
                        MistakeProvenance(mistake)
                        // A mistake on a challenge written before the grammar
                        // overhaul has no ruleText. It still clears, and the
                        // provenance line above is all it claims — an empty
                        // rule card would be worse than none.
                        mistake.ruleText?.takeIf { it.isNotBlank() }?.let { rule ->
                            Text(
                                text = rule,
                                style = MaterialTheme.typography.bodySmall,
                                lineHeight = 16.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 2.dp),
                                maxLines = 4,
                            )
                        }
                    }
                }
            }
            if (mistakes.size > 5) {
                Text(
                    text = "+${mistakes.size - 5} more…",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                Box(
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .clickable(role = Role.Button) { confirmClear = true }
                        .padding(horizontal = 8.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Clear all",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("Clear all mistakes?") },
            text = {
                Text("This removes all ${mistakes.size} missed challenge${if (mistakes.size == 1) "" else "s"} from your review list.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        confirmClear = false
                        onClearAllMistakes()
                    },
                ) {
                    Text("CLEAR ALL", color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmClear = false }) {
                    Text("CANCEL")
                }
            },
        )
    }
}

/** Lesson and grammar point a mistake came from, or nothing at all if unknown. */
@Composable
private fun MistakeProvenance(mistake: com.openlingo.app.data.local.entities.MistakeEntry) {
    val focus = GrammarFocus.label(mistake.grammaticalFocus)
    val lesson = mistake.lessonName.takeIf { it.isNotBlank() }
    val line = when {
        lesson != null && focus != null -> "$lesson • $focus"
        lesson != null -> lesson
        focus != null -> focus
        else -> return
    }
    Text(
        text = line,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
    )
}
