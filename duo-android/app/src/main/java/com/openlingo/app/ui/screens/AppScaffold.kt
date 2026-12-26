package com.openlingo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.UserProgressEntity
import com.openlingo.app.ui.MainTab

@Composable
internal fun OpenLingoBottomNavigationBar(
    currentTab: MainTab,
    isJapanese: Boolean,
    onSelectTab: (MainTab) -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 8.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().navigationBarsPadding().selectableGroup().padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val tabs = buildList<Triple<MainTab, String, String>> {
                add(Triple(MainTab.Learn, "🏠", "Learn"))
                if (isJapanese) add(Triple(MainTab.Characters, "あ", "Characters"))
                add(Triple(MainTab.Practice, "🏋️", "Practice"))
                add(Triple(MainTab.Profile, "👤", "Profile"))
            }
            tabs.forEach { (tab, icon, label) ->
                val selected = currentTab == tab
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .selectable(selected = selected, role = Role.Tab, onClick = { onSelectTab(tab) })
                        .padding(horizontal = 2.dp, vertical = 4.dp),
                ) {
                    Text(icon, fontSize = 22.sp, modifier = Modifier.clearAndSetSemantics { })
                    Text(
                        text = label,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        color = if (selected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

// -------------------------------------------------------------------------
// Top App Bar: course switcher, streak & XP stats
// -------------------------------------------------------------------------
@Composable
internal fun OpenLingoTopAppBar(
    courses: List<CourseEntity>,
    userProgress: UserProgressEntity?,
    onSelectCourse: (Int) -> Unit,
    onStartMistakePractice: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val activeCourseId = userProgress?.activeCourseId ?: 1
    val points = userProgress?.points ?: 0
    val streak = userProgress?.streak ?: 0
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.weight(1f).horizontalScroll(rememberScrollState()).selectableGroup(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                courses.forEach { course ->
                    val isSelected = course.id == activeCourseId
                    Box(
                        modifier = Modifier
                            .background(
                                color = if (isSelected) colors.primaryContainer else colors.surfaceVariant,
                                shape = RoundedCornerShape(12.dp),
                            )
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) colors.onPrimaryContainer else colors.outlineVariant,
                                shape = RoundedCornerShape(12.dp),
                            )
                            .selectable(selected = isSelected, role = Role.Tab, onClick = { onSelectCourse(course.id) })
                            .heightIn(min = 48.dp)
                            .padding(horizontal = 8.dp, vertical = 5.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "${course.imageSrc} ${course.title}",
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) colors.onPrimaryContainer else colors.onSurfaceVariant,
                        )
                    }
                }
            }

            // Stats stay pinned to the right; the course chips scroll instead of
            // pushing the settings gear off-screen on narrow phones.
            Row(
                modifier = Modifier.padding(start = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // Streak Flame Badge
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🔥", fontSize = 16.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "$streak",
                        fontWeight = FontWeight.Bold,
                        color = colors.onSurface,
                        fontSize = 15.sp,
                    )
                }

                // XP
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "⚡", fontSize = 16.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "$points",
                        fontWeight = FontWeight.Bold,
                        color = colors.onSurface,
                        fontSize = 15.sp,
                    )
                }

                IconButton(onClick = onOpenSettings) {
                    Text("⚙️", fontSize = 18.sp, modifier = Modifier.clearAndSetSemantics {
                        contentDescription = "Settings"
                    })
                }
            }
        }
    }
}
