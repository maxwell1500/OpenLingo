package com.openlingo.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

import com.openlingo.app.BuildConfig
import com.openlingo.app.alarm.ReminderSettings
import com.openlingo.app.alarm.StreakReminderScheduler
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.openlingo.app.data.local.entities.UserProgressEntity
import com.openlingo.app.data.repository.LocalProgressRepository
import com.openlingo.app.ui.AppUpdate
import com.openlingo.app.ui.ContentIssueReporter
import com.openlingo.app.ui.ContentIssueTarget
import com.openlingo.app.ui.theme.isDark
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// -------------------------------------------------------------------------
// Screen: Settings (sound, haptics, romaji, reset, about)
// -------------------------------------------------------------------------

@Composable
internal fun SettingsScreen(
    userProgress: UserProgressEntity?,
    onToggleSound: (Boolean) -> Unit,
    onToggleHaptics: (Boolean) -> Unit,
    onToggleRomaji: () -> Unit,
    onSelectThemeAccent: (String) -> Unit,
    onSelectThemeMode: (String) -> Unit,
    onSelectDailyQuestGoal: (Int) -> Unit,
    onResetProgress: () -> Unit,
    onExportBackup: ((String) -> Unit) -> Unit,
    onImportBackup: (String, (Boolean, String?) -> Unit) -> Unit,
    onBack: () -> Unit,
) {
    var showResetConfirm by remember { mutableStateOf(false) }
    var showImportDialog by remember { mutableStateOf(false) }
    var importJsonText by remember { mutableStateOf("") }
    var importErrorMessage by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val accentGreen = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B)
    val accentRed = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
    val openBackupDocument = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        importErrorMessage = null
        scope.launch {
            val readResult = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.use { stream ->
                        stream.bufferedReader(Charsets.UTF_8).readText()
                    } ?: error("Could not open selected backup file.")
                }
            }
            readResult.onSuccess { json ->
                importJsonText = json
                onImportBackup(json) { success, errorDetail ->
                    if (success) {
                        android.widget.Toast.makeText(context, "Progress restored! 🎉", android.widget.Toast.LENGTH_SHORT).show()
                        showImportDialog = false
                        importJsonText = ""
                        importErrorMessage = null
                    } else {
                        val detail = errorDetail?.takeIf { it.isNotBlank() } ?: "Backup file was rejected as invalid JSON."
                        importErrorMessage = detail
                        android.widget.Toast.makeText(context, detail, android.widget.Toast.LENGTH_LONG).show()
                    }
                }
            }.onFailure { err ->
                val detail = err.message?.takeIf { it.isNotBlank() } ?: "Could not read backup file."
                importErrorMessage = detail
                android.widget.Toast.makeText(context, detail, android.widget.Toast.LENGTH_LONG).show()
            }
        }
    }
    var notificationsAllowed by remember {
        mutableStateOf(StreakReminderScheduler.notificationsAllowed(context))
    }
    var remindersEnabled by remember {
        mutableStateOf(
            notificationsAllowed && ReminderSettings.preferenceEnabled(context)
        )
    }
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val allowed = StreakReminderScheduler.notificationsAllowed(context)
                notificationsAllowed = allowed
                remindersEnabled = allowed && ReminderSettings.preferenceEnabled(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    val requestReminderPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        remindersEnabled = granted
        ReminderSettings.applyPermissionResult(context, granted)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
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
            Text(
                text = "Settings",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
        }

        SettingRow(
            emoji = "🔊",
            title = "Sound effects",
            subtitle = "Kokoro voice, chimes, fanfare",
            checked = userProgress?.soundEnabled ?: true,
            onCheckedChange = onToggleSound,
        )
        SettingRow(
            emoji = "📳",
            title = "Vibration",
            subtitle = "Haptic feedback on answers",
            checked = userProgress?.hapticsEnabled ?: true,
            onCheckedChange = onToggleHaptics,
        )
        SettingRow(
            emoji = "🈁",
            title = "Show romaji",
            subtitle = "Pronunciation hints under Japanese (Japanese course only)",
            checked = userProgress?.showRomaji ?: true,
            onCheckedChange = { onToggleRomaji() },
        )
        SettingRow(
            emoji = "🔔",
            title = "Daily reminder",
            subtitle = "7 PM nudge if you haven't practiced yet",
            checked = remindersEnabled,
            onCheckedChange = { enabled ->
                remindersEnabled = enabled
                ReminderSettings.setPreference(context, enabled)
                if (!enabled) {
                    StreakReminderScheduler.cancel(context)
                } else if (android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.TIRAMISU) {
                    // POST_NOTIFICATIONS does not exist before API 33; asking
                    // for it there can never grant, so just schedule.
                    StreakReminderScheduler.schedule(context)
                } else {
                    val granted = context.checkSelfPermission(
                        Manifest.permission.POST_NOTIFICATIONS,
                    ) == PackageManager.PERMISSION_GRANTED
                    if (granted) {
                        StreakReminderScheduler.schedule(context)
                    } else {
                        requestReminderPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                }
            },
        )
        Spacer(modifier = Modifier.height(8.dp))

        // Daily goal (WI-13): the XP the learner has chosen to chase each day.
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = "🎯", fontSize = 24.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Daily goal", fontWeight = FontWeight.Bold)
                Text(
                    text = "XP per day to finish your quest",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            LocalProgressRepository.DAILY_QUEST_XP_OPTIONS.forEach { goal ->
                val isSelected = (userProgress?.dailyQuestGoal ?: LocalProgressRepository.DAILY_QUEST_XP) == goal
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) Color(0xFF2E9E6B).copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant)
                        .border(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) accentGreen else MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(12.dp),
                        )
                        .clickable(role = Role.Tab) { onSelectDailyQuestGoal(goal) }
                        .semantics { selected = isSelected }
                        .padding(vertical = 10.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "$goal",
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) accentGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }



        // Theme Accent Selector
        Text(
            text = "Theme Accent",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            com.openlingo.app.ui.theme.ThemeAccent.entries.forEach { accent ->
                val isSelected = userProgress?.themeAccent?.equals(accent.name, ignoreCase = true) == true ||
                    (userProgress?.themeAccent == null && accent == com.openlingo.app.ui.theme.ThemeAccent.TEAL)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) accent.swatchColor.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant)
                        .border(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) accent.swatchColor else MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(12.dp),
                        )
                        .clickable(role = Role.Tab) { onSelectThemeAccent(accent.name) }
                        .semantics { selected = isSelected }
                        .padding(vertical = 10.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(accent.swatchColor, CircleShape)
                        )
                        Text(
                            text = accent.name.lowercase().replaceFirstChar { it.uppercase() },
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) accent.swatchColor else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Appearance (System / Light / Dark)
        Text(
            text = "Appearance",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf(
                com.openlingo.app.ui.theme.ThemeMode.SYSTEM to "📱 System",
                com.openlingo.app.ui.theme.ThemeMode.LIGHT to "🌞 Light",
                com.openlingo.app.ui.theme.ThemeMode.DARK to "🌙 Dark",
            ).forEach { (mode, label) ->
                val isSelected = com.openlingo.app.ui.theme.ThemeMode.fromName(userProgress?.themeMode) == mode
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) Color(0xFF3D7EA6).copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant)
                        .border(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) accentBlue else MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(12.dp),
                        )
                        .clickable(role = Role.Tab) { onSelectThemeMode(mode.name) }
                        .semantics { selected = isSelected }
                        .padding(vertical = 10.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = label,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) accentBlue else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Backup and Restore
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OutlinedButton(
                onClick = {
                    onExportBackup { json ->
                        // Share via FileProvider cache file instead of EXTRA_TEXT to avoid
                        // Android's ~1 MB Binder TransactionTooLargeException on large backups.
                        scope.launch {
                            val exportResult = withContext(Dispatchers.IO) {
                                runCatching {
                                    val backupDir = java.io.File(context.cacheDir, "backups").apply { mkdirs() }
                                    val backupFile = java.io.File(backupDir, "openlingo_backup.json")
                                    backupFile.writeText(json, Charsets.UTF_8)
                                    androidx.core.content.FileProvider.getUriForFile(
                                        context,
                                        "${context.packageName}.fileprovider",
                                        backupFile,
                                    )
                                }
                            }
                            exportResult.onSuccess { uri ->
                                runCatching {
                                    val shareIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                        type = "application/json"
                                        putExtra(android.content.Intent.EXTRA_SUBJECT, "OpenLingo Backup")
                                        putExtra(android.content.Intent.EXTRA_STREAM, uri)
                                        addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                    }
                                    context.startActivity(android.content.Intent.createChooser(shareIntent, "Share OpenLingo Backup"))
                                }.onFailure { err ->
                                    val detail = err.message?.takeIf { it.isNotBlank() } ?: "Could not open share sheet."
                                    android.widget.Toast.makeText(context, "Export failed: $detail", android.widget.Toast.LENGTH_LONG).show()
                                }
                            }.onFailure { err ->
                                val detail = err.message?.takeIf { it.isNotBlank() } ?: "Could not write backup file."
                                android.widget.Toast.makeText(context, "Export failed: $detail", android.widget.Toast.LENGTH_LONG).show()
                            }
                        }
                    }
                },
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(text = "📤 Export", fontWeight = FontWeight.Bold)
            }
            OutlinedButton(
                onClick = {
                    importErrorMessage = null
                    showImportDialog = true
                },
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(text = "📥 Import", fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        OutlinedButton(
            onClick = { showResetConfirm = true },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(14.dp),
        ) {
            Text(text = "🗑 Reset all progress", color = accentRed, fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
            onClick = {
                runCatching {
                    uriHandler.openUri(
                        ContentIssueReporter.buildUrl(
                            ContentIssueTarget(
                                courseId = userProgress?.activeCourseId ?: 1,
                                screen = "Settings",
                            ),
                        ),
                    )
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(14.dp),
        ) {
            Text(text = "✍ Report a content issue", color = accentBlue, fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
            onClick = { runCatching { uriHandler.openUri(AppUpdate.RELEASES_LATEST_URL) } },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(14.dp),
        ) {
            Text(text = "⬆ Check for updates on GitHub", color = accentBlue, fontWeight = FontWeight.Bold)
        }
        Text(
            text = AppUpdate.installedVersionLabel(BuildConfig.VERSION_NAME),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(text = "Learn offline. Own your progress.", fontWeight = FontWeight.Bold, color = Color(0xFF2E9E6B))
                Text(
                    text = "No ads, no payments, no account needed. Your progress lives only on this device — export a backup in Settings to move it to another phone.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }

    if (showResetConfirm) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text(text = "Reset everything?") },
            text = { Text(text = "XP, streak, mistakes, lesson completions, review schedule, practice scores and kana stars go back to zero. Your course, daily goal, theme and sound/haptics/romaji settings stay as they are.") },
            confirmButton = {
                TextButton(onClick = { showResetConfirm = false; onResetProgress() }) {
                    Text(text = "RESET", color = Color(0xFFC0392B), fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) { Text(text = "KEEP MY PROGRESS") }
            },
        )
    }

    if (showImportDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = {
                showImportDialog = false
                importErrorMessage = null
            },
            title = { Text(text = "Import Backup") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Choose a backup .json file or paste your OpenLingo backup JSON below to restore your XP, streak, and completed lessons.",
                        style = MaterialTheme.typography.bodySmall,
                    )
                    OutlinedButton(
                        onClick = {
                            openBackupDocument.launch(arrayOf("application/json", "text/plain", "*/*"))
                        },
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Text(text = "📁 Choose .json backup file", fontWeight = FontWeight.Bold)
                    }
                    androidx.compose.material3.OutlinedTextField(
                        value = importJsonText,
                        onValueChange = {
                            importJsonText = it
                            importErrorMessage = null
                        },
                        placeholder = { Text("{ \"version\": 2, ... }") },
                        modifier = Modifier.fillMaxWidth().height(140.dp),
                    )
                    importErrorMessage?.let { msg ->
                        Text(
                            text = msg,
                            color = accentRed,
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onImportBackup(importJsonText) { success, errorDetail ->
                            if (success) {
                                android.widget.Toast.makeText(context, "Progress restored! 🎉", android.widget.Toast.LENGTH_SHORT).show()
                                showImportDialog = false
                                importJsonText = ""
                                importErrorMessage = null
                            } else {
                                val detail = errorDetail?.takeIf { it.isNotBlank() } ?: "Invalid backup JSON."
                                importErrorMessage = detail
                                android.widget.Toast.makeText(context, detail, android.widget.Toast.LENGTH_LONG).show()
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                ) {
                    Text(text = "RESTORE", fontWeight = FontWeight.Bold, color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showImportDialog = false
                    importErrorMessage = null
                }) { Text(text = "CANCEL") }
            },
        )
    }
}

@Composable
private fun SettingRow(
    emoji: String,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Text(text = emoji, fontSize = 24.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.Bold)
                Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        androidx.compose.material3.Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
