package com.openlingo.app.ui.screens
import com.openlingo.app.R
import androidx.compose.ui.res.stringResource
import com.openlingo.app.domain.LevelStars


import android.provider.Settings
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.UnitWithLessons
import com.openlingo.app.data.repository.DailyQuest
import com.openlingo.app.ui.theme.isDark

// -------------------------------------------------------------------------
// Screen 1: Lesson Map (Units, Lesson Nodes, Offline Info Banner)
// -------------------------------------------------------------------------

internal enum class LessonState {
    COMPLETED,
    ACTIVE,
    LOCKED,
}

/** Supplemental generated lessons sit outside the main winding path. */
internal fun isSupplementalLesson(title: String): Boolean =
    title.startsWith("Vocabulary:") ||
        title.startsWith("Reading:") ||
        title.startsWith("Grammar:")

/**
 * Single O(N) source of truth for lesson unlock states across the map UI and tests.
 * A core lesson unlocks when the previous *core* lesson is complete; a supplemental
 * lesson unlocks when the most recent core lesson before it is complete.
 */
internal fun computeLessonStates(
    allLessons: List<LessonEntity>,
    completedLessonIds: Set<Int>,
): Map<Int, LessonState> {
    val map = HashMap<Int, LessonState>(allLessons.size)
    var lastCoreId: Int? = null
    allLessons.forEachIndexed { index, lesson ->
        val state = when {
            completedLessonIds.contains(lesson.id) -> LessonState.COMPLETED
            index == 0 -> LessonState.ACTIVE
            lastCoreId == null || completedLessonIds.contains(lastCoreId) -> LessonState.ACTIVE
            else -> LessonState.LOCKED
        }
        map[lesson.id] = state
        if (!isSupplementalLesson(lesson.title)) {
            lastCoreId = lesson.id
        }
    }
    return map
}

internal fun lessonStateFor(
    lesson: LessonEntity,
    allLessons: List<LessonEntity>,
    completedLessonIds: Set<Int>,
): LessonState = computeLessonStates(allLessons, completedLessonIds)[lesson.id] ?: LessonState.LOCKED

/** The first core lesson still to complete, or null once the core path is finished. */
internal fun nextIncompleteLessonId(
    allLessons: List<LessonEntity>,
    completedLessonIds: Set<Int>,
): Int? =
    allLessons.firstOrNull {
        !isSupplementalLesson(it.title) && it.id !in completedLessonIds
    }?.id

/** Pure guard for the cold-start scroll LaunchedEffect: scroll only once, only after saved progress has loaded. */
internal fun shouldColdStartScroll(initialScrollDone: Boolean, progressLoaded: Boolean, unitsEmpty: Boolean): Boolean =
    !initialScrollDone && progressLoaded && !unitsEmpty

/** LazyColumn item offset to scroll to for the next incomplete lesson, or null when already at top. */
internal fun nextLessonScrollOffset(
    unitsWithLessons: List<UnitWithLessons>,
    completedLessonIds: Set<Int>,
    brokenStreak: Int,
): Int? {
    val sortedUnits = unitsWithLessons.sortedBy { it.unit.orderIndex }
    val allLessons = sortedUnits.flatMap { it.lessons.sortedBy { l -> l.orderIndex } }
    val nextLessonId = nextIncompleteLessonId(allLessons, completedLessonIds) ?: return null
    val unitIdx = sortedUnits.indexOfFirst { uwl -> uwl.lessons.any { it.id == nextLessonId } }
    return if (unitIdx > 0) 1 + (if (brokenStreak > 0) 1 else 0) + unitIdx else null
}

@Composable
internal fun LessonMapScreen(
    unitsWithLessons: List<UnitWithLessons>,
    unitRuleTexts: Map<Int, List<String>>,
    unitVocabCounts: Map<Int, Int>,
    onOpenUnitVocabulary: (Int) -> Unit,
    unitDrillCounts: Map<Int, Int>,
    onOpenDrills: (Int) -> Unit,
    completedLessonIds: Set<Int>,
    onStartLesson: (Int) -> Unit,
    quest: DailyQuest,
    brokenStreak: Int,
    courseId: Int,
    onStartCheckpoint: (String) -> Unit,
    checkpointStars: Map<String, Int>,
    onResetCheckpointStar: (String) -> Unit,
    progressLoaded: Boolean = true,
) {
    val listState = rememberLazyListState()
    var initialScrollDone by remember(courseId) { mutableStateOf(false) }
    // Reset flow for checkpoint stars: the picker only lists bands that actually
    // hold a star, and erasing one band asks for confirmation first.
    var resetPickerOpen by remember { mutableStateOf(false) }
    var resetConfirmLevel by remember { mutableStateOf<String?>(null) }
    val levels = LevelStars.levelsForCourse(courseId)
    val resettableLevels = levels.filter { (checkpointStars[it] ?: 0) > 0 }
    val sortedUnits = remember(unitsWithLessons) {
        unitsWithLessons.sortedBy { it.unit.orderIndex }
    }
    val allLessons = remember(sortedUnits) {
        sortedUnits.flatMap { it.lessons.sortedBy { l -> l.orderIndex } }
    }
    // Precompute core path indices and lesson states in O(N) instead of O(N^2) per unit.
    val coreCourseIndices = remember(allLessons) {
        val map = HashMap<Int, Int>(allLessons.size)
        var coreIdx = 0
        for (lesson in allLessons) {
            if (!isSupplementalLesson(lesson.title)) {
                map[lesson.id] = coreIdx++
            }
        }
        map
    }
    val lessonStates = remember(allLessons, completedLessonIds) {
        computeLessonStates(allLessons, completedLessonIds)
    }
    // Scroll once to the unit containing the next uncompleted lesson when entering the map,
    // waiting for the saved completion history so a cold start does not land on the first unit.
    val unitsMatchCourse = sortedUnits.isNotEmpty() && sortedUnits.first().unit.courseId == courseId
    androidx.compose.runtime.LaunchedEffect(courseId, sortedUnits, completedLessonIds, brokenStreak, progressLoaded) {
        if (!unitsMatchCourse) return@LaunchedEffect
        if (!shouldColdStartScroll(initialScrollDone, progressLoaded, sortedUnits.isEmpty())) return@LaunchedEffect
        initialScrollDone = true
        // Keep the map focused on the main course path; supplemental reading/
        // vocabulary stays available in each unit's separate optional section.
        val itemOffset = nextLessonScrollOffset(sortedUnits, completedLessonIds, brokenStreak)
        if (itemOffset != null) {
            listState.scrollToItem(itemOffset)
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxHeight()
            .widthIn(max = 640.dp)
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        // Daily quest card
        val questDone = quest.isComplete
        item {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
            ),
            border = if (questDone) androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF2E9E6B)) else null,
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (questDone) "✅ Daily quest complete!" else "🎯 Daily quest",
                        fontWeight = FontWeight.Bold,
                        color = if (questDone) Color(0xFF2E9E6B) else MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "${quest.xp}/${quest.goal} XP",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E9E6B),
                    )
                }
                LinearProgressIndicator(
                    progress = { (quest.xp.toFloat() / quest.goal).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(6.dp)),
                    color = Color(0xFF2E9E6B),
                    trackColor = MaterialTheme.colorScheme.outlineVariant,
                )
            }
        }
        }

        // Streak repair card: earn the broken streak back with a replay.
        if (brokenStreak > 0) {
            val repairLessonId = nextIncompleteLessonId(allLessons, completedLessonIds)
                ?: sortedUnits.firstOrNull()?.lessons?.minByOrNull { it.orderIndex }?.id
            item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "💔 Repair your $brokenStreak-day streak",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                    )
                    Text(
                        text = "Get any lesson question right to earn it back — no tap-to-fix.",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                    )
                    if (repairLessonId != null) {
                        Button(
                            onClick = { onStartLesson(repairLessonId) },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC0392B)),
                        ) {
                            Text(text = "START REPAIR LESSON", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
            }
        }
        items(sortedUnits, key = { it.unit.id }) { unitWithLessons ->
            UnitSection(
                unitWithLessons = unitWithLessons,
                ruleTexts = unitRuleTexts[unitWithLessons.unit.id].orEmpty(),
                vocabCount = unitVocabCounts[unitWithLessons.unit.id] ?: 0,
                onOpenVocabulary = { onOpenUnitVocabulary(unitWithLessons.unit.id) },
                drillCount = unitDrillCounts[unitWithLessons.unit.id] ?: 0,
                onOpenDrills = { onOpenDrills(unitWithLessons.unit.id) },
                coreCourseIndices = coreCourseIndices,
                lessonStates = lessonStates,
                onStartLesson = onStartLesson,
            )
        }

        // Checkpoint tests section
        item {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
            ),
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "📝 Checkpoint Tests",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = "Test your mastery of each level. Missed questions are added to your practice list.",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    levels.forEachIndexed { index, level ->
                        val unlocked = LevelStars.isBandUnlocked(level, levels, checkpointStars)
                        val stars = checkpointStars[level] ?: 0
                        Button(
                            onClick = { if (unlocked) onStartCheckpoint(level) },
                            enabled = unlocked,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                        ) {
                            Text(
                                text = if (unlocked)
                                    "$level Test ${"★".repeat(stars)}${"☆".repeat(3 - stars)}"
                                else
                                    "🔒 " + stringResource(R.string.checkpoint_band_locked, levels[index - 1], level),
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            )
                        }
                    }
                }
            }
        }
        }


        if (resettableLevels.isNotEmpty()) {
            item {
                TextButton(onClick = { resetPickerOpen = true }) {
                    Text("Reset star progress…", fontSize = 12.sp, color = MaterialTheme.colorScheme.error)
                }
            }
        }

        // Offline data banner
        item {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(text = "💾", fontSize = 24.sp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "100% Offline",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "All XP, mistakes, and lessons save automatically to your phone. Export a backup in Settings to move them to another device.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
    }
    if (resetPickerOpen) {
        AlertDialog(
            onDismissRequest = { resetPickerOpen = false },
            confirmButton = { TextButton(onClick = { resetPickerOpen = false }) { Text("Done") } },
            title = { Text("Reset star progress") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    resettableLevels.forEach { level ->
                        val stars = checkpointStars[level] ?: 0
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("$level Test  ${"★".repeat(stars)}${"☆".repeat(3 - stars)}")
                            TextButton(onClick = {
                                resetPickerOpen = false
                                resetConfirmLevel = level
                            }) { Text("Reset", color = MaterialTheme.colorScheme.error) }
                        }
                    }
                }
            },
        )
    }
    resetConfirmLevel?.let { level ->
        AlertDialog(
            onDismissRequest = { resetConfirmLevel = null },
            confirmButton = {
                TextButton(onClick = {
                    onResetCheckpointStar(level)
                    resetConfirmLevel = null
                }) { Text("Erase", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { resetConfirmLevel = null }) { Text("Cancel") } },
            title = { Text("Erase $level stars?") },
            text = { Text("This deletes every stored attempt at the $level test and restarts its ★ rating from zero.") },
        )
    }
}

@Composable
private fun UnitSection(
    unitWithLessons: UnitWithLessons,
    ruleTexts: List<String>,
    vocabCount: Int,
    onOpenVocabulary: () -> Unit,
    drillCount: Int,
    onOpenDrills: () -> Unit,
    coreCourseIndices: Map<Int, Int>,
    lessonStates: Map<Int, LessonState>,
    onStartLesson: (Int) -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val unit = unitWithLessons.unit
    val lessons = remember(unitWithLessons.lessons) {
        unitWithLessons.lessons.sortedBy { it.orderIndex }
    }
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Unit Header Banner
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF2E9E6B)),
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = unit.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
                Spacer(modifier = Modifier.height(4.dp))
                // WI-01b: once a unit's challenges carry rule text, the header explains the
                // grammar up front instead of only naming the unit. Units with no authored
                // rule yet render the one-line description exactly as before.
                if (ruleTexts.isEmpty()) {
                    Text(
                        text = unit.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFD7FFB8),
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "GRAMMAR",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE8FFD0),
                        )
                        ruleTexts.forEach { rule ->
                            Text(
                                text = rule,
                                style = MaterialTheme.typography.bodySmall,
                                lineHeight = 17.sp,
                                color = Color(0xFFFFFFFF),
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                // WI-12: the unit's vocabulary was previously only reachable as implicit
                // challenge options and FSRS rows. A unit with nothing scheduled for it
                // says so here rather than offering a tap that opens an empty screen.
                // FlowRow, not Row: this header now carries two chips under a rule
                // block that can be several lines long, so at a large font scale a
                // plain Row would overflow the card and clip. FlowRow wraps the second
                // chip onto its own line instead, at any font scale and any card width.
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFF4CAF00))
                            .clickable(role = Role.Button, onClick = onOpenVocabulary)
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                    ) {
                        Text(
                            text = "📖",
                            fontSize = 13.sp,
                        )
                        Text(
                            text = if (vocabCount > 0) {
                                "VOCABULARY · $vocabCount ${if (vocabCount == 1) "word" else "words"}"
                            } else {
                                "VOCABULARY · NOT YET ADDED"
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                        )
                    }
                    // The generated conjugation drill, beside the vocabulary list because
                    // both are study surfaces this unit's own challenges make possible.
                    // A unit that teaches no drillable form says so here rather than
                    // offering a tap that opens an empty table.
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFF4CAF00))
                            .clickable(role = Role.Button, onClick = onOpenDrills)
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                    ) {
                        Text(
                            text = "🔤",
                            fontSize = 13.sp,
                        )
                        Text(
                            text = if (drillCount > 0) {
                                "DRILLS · $drillCount ${if (drillCount == 1) "form" else "forms"}"
                            } else {
                                "DRILLS · NONE YET"
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                        )
                    }
                }
            }
        }

        // The core course is the main winding path. Supplemental reading and
        // generated vocabulary have their own labeled section below the path so
        // they no longer look like random required lessons between core nodes.
        val coreLessons = remember(lessons) { lessons.filterNot { isSupplementalLesson(it.title) } }
        val supplementalLessons = remember(lessons) { lessons.filter { isSupplementalLesson(it.title) } }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            val xOffsets = listOf(0.dp, (-46).dp, 0.dp, 46.dp)
            coreLessons.forEach { lesson ->
                val lessonIndex = coreCourseIndices[lesson.id] ?: 0
                val horizontalOffset = xOffsets[lessonIndex % xOffsets.size]
                val state = lessonStates[lesson.id] ?: LessonState.LOCKED
                LessonNode(
                    lesson = lesson,
                    state = state,
                    horizontalOffset = horizontalOffset,
                    onStart = { onStartLesson(lesson.id) },
                )
            }
        }
        if (supplementalLessons.isNotEmpty()) {
            var extraPracticeExpanded by rememberSaveable(unit.id) { mutableStateOf(false) }
            val extraDoneCount = supplementalLessons.count {
                lessonStates[it.id] == LessonState.COMPLETED
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 48.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(
                                role = Role.Button,
                                onClickLabel = if (extraPracticeExpanded) "Collapse extra practice" else "Expand extra practice",
                            ) { extraPracticeExpanded = !extraPracticeExpanded }
                            .padding(horizontal = 2.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = buildString {
                                append("EXTRA PRACTICE · ${supplementalLessons.size}")
                                if (extraDoneCount > 0) append(" ($extraDoneCount done)")
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E7D4F),
                        )
                        Text(
                            text = if (extraPracticeExpanded) "▾" else "▸",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    AnimatedVisibility(visible = extraPracticeExpanded) {
                        Column(
                            modifier = Modifier.padding(bottom = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = "Optional reading and vocabulary lessons. These do not block the main course path.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            supplementalLessons.forEach { lesson ->
                                SupplementalLessonRow(
                                    lesson = lesson,
                                    state = lessonStates[lesson.id] ?: LessonState.LOCKED,
                                    onStart = { onStartLesson(lesson.id) },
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
private fun SupplementalLessonRow(
    lesson: LessonEntity,
    state: LessonState,
    onStart: () -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val locked = state == LessonState.LOCKED
    val completed = state == LessonState.COMPLETED
    val icon = if (lesson.title.startsWith("Vocabulary:")) "📚" else "📖"
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (locked) {
                    MaterialTheme.colorScheme.surfaceVariant
                } else {
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                },
            )
            .clickable(enabled = !locked, role = Role.Button, onClick = onStart)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(icon, fontSize = 18.sp)
        Text(
            text = lesson.title.removePrefix("Reading: ").removePrefix("Vocabulary: "),
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = if (locked) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = when {
                completed -> "DONE ✓"
                locked -> "🔒"
                else -> "START"
            },
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = when {
                completed -> if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
                locked -> MaterialTheme.colorScheme.onSurfaceVariant
                else -> if (isDark) Color(0xFF5FE09B) else Color(0xFF2E7D4F)
            },
        )
    }
}

@Composable
private fun LessonNode(
    lesson: LessonEntity,
    state: LessonState,
    horizontalOffset: androidx.compose.ui.unit.Dp,
    onStart: () -> Unit,
) {
    val context = LocalContext.current
    val isDark = MaterialTheme.colorScheme.isDark
    val scale = if (state == LessonState.ACTIVE) activePulseScale() else 1f
    val stateLabel = when (state) {
        LessonState.COMPLETED -> "Completed"
        LessonState.ACTIVE -> "Available"
        LessonState.LOCKED -> "Locked"
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .offset(x = horizontalOffset)
            .padding(vertical = 4.dp),
    ) {
        // Floating "START" chip for active lesson
        if (state == LessonState.ACTIVE) {
            Box(
                modifier = Modifier
                    .background(Color(0xFF2E9E6B), RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 2.dp),
            ) {
                Text(
                    text = "START",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp,
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
        }

        Box(
            modifier = Modifier
                .size(74.dp)
                .scale(scale)
                .background(
                    color = when (state) {
                        LessonState.COMPLETED -> Color(0xFFE8A93C)
                        LessonState.ACTIVE -> Color(0xFF2E9E6B)
                        LessonState.LOCKED -> MaterialTheme.colorScheme.surfaceVariant
                    },
                    shape = CircleShape,
                )
                .border(
                    width = 4.dp,
                    color = when (state) {
                        LessonState.COMPLETED -> Color(0xFFE5A800)
                        LessonState.ACTIVE -> Color(0xFF46A302)
                        LessonState.LOCKED -> MaterialTheme.colorScheme.outlineVariant
                    },
                    shape = CircleShape,
                )
                .semantics {
                    contentDescription = "${lesson.title}, $stateLabel"
                }
                .clickable(role = Role.Button) {
                    when (state) {
                        LessonState.COMPLETED, LessonState.ACTIVE -> onStart()
                        LessonState.LOCKED -> {
                            android.widget.Toast.makeText(
                                context,
                                "Complete previous lesson to unlock 🔒",
                                android.widget.Toast.LENGTH_SHORT,
                            ).show()
                        }
                    }
                },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = when (state) {
                    LessonState.COMPLETED -> "👑"
                    LessonState.ACTIVE -> "⭐"
                    LessonState.LOCKED -> "🔒"
                },
                fontSize = 32.sp,
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = lesson.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (state == LessonState.ACTIVE) FontWeight.ExtraBold else FontWeight.Bold,
            color = when (state) {
                LessonState.LOCKED -> MaterialTheme.colorScheme.onSurfaceVariant
                LessonState.COMPLETED -> MaterialTheme.colorScheme.onSurface
                LessonState.ACTIVE -> if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
            },
        )
        if (state == LessonState.COMPLETED) {
            Text(
                text = "Completed ✓",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B),
            )
        }
    }
}

@Composable
private fun activePulseScale(): Float {
    val context = LocalContext.current
    val reduceMotion = remember(context) {
        try {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f,
            ) == 0f
        } catch (_: Exception) {
            false
        }
    }
    if (reduceMotion) return 1f
    val pulse = rememberInfiniteTransition(label = "activePulse")
    val scale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = androidx.compose.animation.core.RepeatMode.Reverse,
        ),
        label = "lessonScale",
    )
    return scale
}
