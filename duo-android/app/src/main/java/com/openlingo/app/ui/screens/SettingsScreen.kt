package com.openlingo.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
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
    onImportBackup: (String, (Boolean) -> Unit) -> Unit,
    onBack: () -> Unit,
) {
    var showResetConfirm by remember { androidx.compose.runtime.mutableStateOf(false) }
    var showImportDialog by rememberSaveable { androidx.compose.runtime.mutableStateOf(false) }
    var importJsonText by remember { androidx.compose.runtime.mutableStateOf("") }
    var importing by remember { mutableStateOf(false) }
    var importError by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val scope = rememberCoroutineScope()
    val finishImport: (Boolean) -> Unit = { success ->
        importing = false
        if (success) {
            android.widget.Toast.makeText(context, "Progress restored", android.widget.Toast.LENGTH_SHORT).show()
            showImportDialog = false
            importJsonText = ""
        } else {
            importError = "Couldn't restore this backup. Check that it was exported from OpenLingo."
        }
    }
    val chooseBackup = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            importing = true
            importError = null
            scope.launch {
                try {
                    val json = withContext(Dispatchers.IO) {
                        context.contentResolver.openInputStream(uri)?.use { it.readBackupText() }
                            ?: throw IOException("Document stream unavailable")
                    }
                    onImportBackup(json, finishImport)
                } catch (_: BackupFileTooLargeException) {
                    importing = false
                    importError = "This backup file is too large."
                } catch (_: IOException) {
                    importing = false
                    importError = "Couldn't read this file. Choose an OpenLingo JSON backup."
                } catch (_: SecurityException) {
                    importing = false
                    importError = "Couldn't access this file. Choose it again or paste the backup text."
                }
            }
        }
    }
    val notificationsAllowed = remember { StreakReminderScheduler.notificationsAllowed(context) }
    var remindersEnabled by remember {
        androidx.compose.runtime.mutableStateOf(
            notificationsAllowed && ReminderSettings.preferenceEnabled(context)
        )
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
            Text(
                text = "←",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3D7EA6),
                modifier = Modifier.clickable(onClick = onBack).padding(8.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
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
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) Color(0xFF2E9E6B).copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant)
                        .border(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) Color(0xFF2E9E6B) else Color(0xFFE5E5E5),
                            shape = RoundedCornerShape(12.dp),
                        )
                        .clickable { onSelectDailyQuestGoal(goal) }
                        .padding(vertical = 10.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "$goal",
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color(0xFF2E9E6B) else MaterialTheme.colorScheme.onSurfaceVariant,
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
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) accent.swatchColor.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant)
                        .border(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) accent.swatchColor else Color(0xFFE5E5E5),
                            shape = RoundedCornerShape(12.dp),
                        )
                        .clickable { onSelectThemeAccent(accent.name) }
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
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) Color(0xFF3D7EA6).copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant)
                        .border(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) Color(0xFF3D7EA6) else Color(0xFFE5E5E5),
                            shape = RoundedCornerShape(12.dp),
                        )
                        .clickable { onSelectThemeMode(mode.name) }
                        .padding(vertical = 10.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = label,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color(0xFF3D7EA6) else MaterialTheme.colorScheme.onSurfaceVariant,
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
                        val backupDir = java.io.File(context.cacheDir, "backups").apply { mkdirs() }
                        val backupFile = java.io.File(backupDir, "openlingo_backup.json")
                        backupFile.writeText(json, Charsets.UTF_8)
                        val uri = androidx.core.content.FileProvider.getUriForFile(
                            context,
                            "${context.packageName}.fileprovider",
                            backupFile,
                        )
                        val shareIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                            type = "application/json"
                            putExtra(android.content.Intent.EXTRA_SUBJECT, "OpenLingo Backup")
                            putExtra(android.content.Intent.EXTRA_STREAM, uri)
                            addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION)
                        }
                        context.startActivity(android.content.Intent.createChooser(shareIntent, "Share OpenLingo Backup"))
                    }
                },
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(text = "📤 Export", fontWeight = FontWeight.Bold)
            }
            OutlinedButton(
                onClick = {
                    importError = null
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
            Text(text = "🗑 Reset all progress", color = Color(0xFFC0392B), fontWeight = FontWeight.Bold)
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
            Text(text = "✍ Report a content issue", color = Color(0xFF3D7EA6), fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
            onClick = { runCatching { uriHandler.openUri(AppUpdate.RELEASES_LATEST_URL) } },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(14.dp),
        ) {
            Text(text = "⬆ Check for updates on GitHub", color = Color(0xFF3D7EA6), fontWeight = FontWeight.Bold)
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
            onDismissRequest = { if (!importing) showImportDialog = false },
            title = { Text(text = "Import Backup") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Choose a backup file or paste your backup JSON. Restoring replaces the progress on this device.",
                        style = MaterialTheme.typography.bodySmall,
                    )
                    OutlinedButton(
                        onClick = {
                            try {
                                chooseBackup.launch(arrayOf("application/json", "text/plain", "application/octet-stream"))
                            } catch (_: android.content.ActivityNotFoundException) {
                                importError = "No file picker is available. You can still paste your backup JSON."
                            }
                        },
                        enabled = !importing,
                    ) {
                        Text("Choose file and restore")
                    }
                    androidx.compose.material3.OutlinedTextField(
                        value = importJsonText,
                        onValueChange = { importJsonText = it; importError = null },
                        label = { Text("Backup JSON") },
                        enabled = !importing,
                        modifier = Modifier.fillMaxWidth().height(112.dp),
                    )
                    val error = importError
                    if (error != null) Text(error, color = MaterialTheme.colorScheme.error)
                    if (importing) Text("Restoring backup…")
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        importing = true
                        importError = null
                        onImportBackup(importJsonText, finishImport)
                    },
                    enabled = !importing && importJsonText.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E9E6B)),
                ) {
                    Text(text = "Restore pasted text", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showImportDialog = false }, enabled = !importing) { Text(text = "Cancel") }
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
