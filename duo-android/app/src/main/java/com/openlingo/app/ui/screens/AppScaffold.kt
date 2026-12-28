package com.openlingo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.UserProgressEntity
import com.openlingo.app.ui.MainTab
import com.openlingo.app.ui.theme.isDark

@Composable
internal fun OpenLingoBottomNavigationBar(
    currentTab: MainTab,
    isJapanese: Boolean,
    onSelectTab: (MainTab) -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val learnActiveColor = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
    val tabActiveColor = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 8.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // 1. Learn Tab
            val isLearn = currentTab is MainTab.Learn
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                    .clickable(role = Role.Tab) { onSelectTab(MainTab.Learn) }
                    .semantics {
                        selected = isLearn
                        contentDescription = "Learn tab"
                    }
                    .padding(horizontal = 16.dp, vertical = 4.dp),
            ) {
                Text(text = "🏠", fontSize = 22.sp)
                Text(
                    text = "Learn",
                    fontSize = 12.sp,
                    fontWeight = if (isLearn) FontWeight.Bold else FontWeight.Medium,
                    color = if (isLearn) learnActiveColor else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            // 2. Characters Tab (Japanese only)
            if (isJapanese) {
                val isChars = currentTab is MainTab.Characters
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                        .clickable(role = Role.Tab) { onSelectTab(MainTab.Characters) }
                        .semantics {
                            selected = isChars
                            contentDescription = "Characters tab"
                        }
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                ) {
                    Text(
                        text = "あ",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isChars) tabActiveColor else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = "Characters",
                        fontSize = 12.sp,
                        fontWeight = if (isChars) FontWeight.Bold else FontWeight.Medium,
                        color = if (isChars) tabActiveColor else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            // 3. Practice / Dumbbell Tab
            val isPractice = currentTab is MainTab.Practice
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                    .clickable(role = Role.Tab) { onSelectTab(MainTab.Practice) }
                    .semantics {
                        selected = isPractice
                        contentDescription = "Practice tab"
                    }
                    .padding(horizontal = 16.dp, vertical = 4.dp),
            ) {
                Text(text = "🏋️", fontSize = 22.sp)
                Text(
                    text = "Practice",
                    fontSize = 12.sp,
                    fontWeight = if (isPractice) FontWeight.Bold else FontWeight.Medium,
                    color = if (isPractice) tabActiveColor else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            // 4. Profile Tab
            val isProfile = currentTab is MainTab.Profile
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                    .clickable(role = Role.Tab) { onSelectTab(MainTab.Profile) }
                    .semantics {
                        selected = isProfile
                        contentDescription = "Profile tab"
                    }
                    .padding(horizontal = 16.dp, vertical = 4.dp),
            ) {
                Text(text = "👤", fontSize = 22.sp)
                Text(
                    text = "Profile",
                    fontSize = 12.sp,
                    fontWeight = if (isProfile) FontWeight.Bold else FontWeight.Medium,
                    color = if (isProfile) tabActiveColor else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

// -------------------------------------------------------------------------
// Top App Bar: course switcher, streak & XP stats
// -------------------------------------------------------------------------
@Suppress("UNUSED_PARAMETER")
@Composable
internal fun OpenLingoTopAppBar(
    courses: List<CourseEntity>,
    userProgress: UserProgressEntity?,
    onSelectCourse: (Int) -> Unit,
    onStartMistakePractice: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val activeCourseId = userProgress?.activeCourseId ?: 1
    val points = userProgress?.points ?: 0
    val streak = userProgress?.streak ?: 0
    val selectedCourseBg = if (isDark) Color(0xFF1B3A50) else Color(0xFFE5F5FF)
    val selectedCourseBorder = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val selectedCourseText = if (isDark) Color(0xFF8CD0FF) else Color(0xFF1899D6)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.weight(1f).horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                courses.forEach { course ->
                    val isSelected = course.id == activeCourseId
                    Box(
                        modifier = Modifier
                            .defaultMinSize(minHeight = 40.dp)
                            .background(
                                color = if (isSelected) selectedCourseBg else MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(12.dp),
                            )
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) selectedCourseBorder else MaterialTheme.colorScheme.outlineVariant,
                                shape = RoundedCornerShape(12.dp),
                            )
                            .clickable(role = Role.Tab) { onSelectCourse(course.id) }
                            .semantics { selected = isSelected }
                            .padding(horizontal = 8.dp, vertical = 5.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        val shortTitle = when (course.id) {
                            1 -> "Spanish (ES)"
                            3 -> "Spanish (LatAm)"
                            else -> course.title
                        }
                        Text(
                            text = "${course.imageSrc} $shortTitle",
                            fontSize = 12.sp,
                            maxLines = 1,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) selectedCourseText else MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
            }

            // Stats stay pinned to the right; the course chips scroll instead of
            // pushing the settings gear off-screen on narrow phones.
            Row(
                modifier = Modifier.padding(start = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                // Streak Flame Badge
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clearAndSetSemantics {
                        contentDescription = "$streak day streak"
                    },
                ) {
                    Text(text = "🔥", fontSize = 16.sp)
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = "$streak",
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color(0xFFF6B26B) else Color(0xFFE67E22),
                        fontSize = 15.sp,
                    )
                }

                // XP
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clearAndSetSemantics {
                        contentDescription = "$points XP"
                    },
                ) {
                    Text(text = "⚡", fontSize = 16.sp)
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = "$points",
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color(0xFFF5C96A) else Color(0xFFE8A93C),
                        fontSize = 15.sp,
                    )
                }

                // Settings gear
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clickable(role = Role.Button, onClick = onOpenSettings)
                        .semantics { contentDescription = "Settings" },
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                    ) {
                        Text(text = "⚙️", fontSize = 15.sp)
                    }
                }
            }
        }
    }
}
