package com.openlingo.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.openlingo.app.ui.SpeakingPractice
import com.openlingo.app.ui.SpeakingPrompt
import com.openlingo.app.ui.theme.isDark
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/**
 * Offline shadowing practice: play the native/model sentence, record yourself
 * with the microphone, then play the recording back and compare. Recordings stay
 * in the app cache and are never uploaded (the app has no INTERNET permission).
 */
@Composable
fun SpeakingPracticeScreen(
    prompts: List<SpeakingPrompt>,
    onPlayVoice: (String, String?) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    onStopVoice: () -> Unit = {},
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val accentGreen = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E7D4F)
    val errorColor = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)

    var index by remember { mutableIntStateOf(0) }
    var isRecording by remember { mutableStateOf(false) }
    var recorder by remember { mutableStateOf<MediaRecorder?>(null) }
    var player by remember { mutableStateOf<MediaPlayer?>(null) }
    var recordedFile by remember { mutableStateOf<File?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val current = prompts.getOrNull(index.coerceIn(0, (prompts.size - 1).coerceAtLeast(0)))
    val recordFile = remember { File(context.cacheDir, "speaking_practice.m4a") }

    fun stopPlayer() {
        val active = player
        player = null
        runCatching { active?.stop() }
        runCatching { active?.release() }
    }

    fun stopRecording(saveIfValid: Boolean = true) {
        val active = recorder
        recorder = null
        isRecording = false
        if (active != null) {
            val stopSucceeded = runCatching { active.stop() }.isSuccess
            runCatching { active.release() }
            if (saveIfValid) {
                if (stopSucceeded && recordFile.exists() && recordFile.length() > 0) {
                    recordedFile = recordFile
                } else {
                    recordedFile = null
                    errorMessage = "Recording was too short."
                }
            }
        }
    }

    fun startRecording() {
        stopPlayer()
        stopRecording(saveIfValid = false)
        errorMessage = null
        recordedFile = null
        scope.launch {
            val created = withContext(Dispatchers.IO) {
                runCatching {
                    if (recordFile.exists()) recordFile.delete()
                    val rec = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        MediaRecorder(context)
                    } else {
                        @Suppress("DEPRECATION")
                        MediaRecorder()
                    }
                    rec.setAudioSource(MediaRecorder.AudioSource.MIC)
                    rec.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                    rec.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                    rec.setOutputFile(recordFile.absolutePath)
                    rec.prepare()
                    rec
                }
            }
            created.onSuccess { rec ->
                runCatching {
                    rec.start()
                    recorder = rec
                    isRecording = true
                }.onFailure {
                    runCatching { rec.release() }
                    errorMessage = "Could not start recording on this device."
                    recorder = null
                    isRecording = false
                }
            }.onFailure {
                errorMessage = "Could not start recording on this device."
                recorder = null
                isRecording = false
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) {
            startRecording()
        } else {
            errorMessage = "Microphone permission is needed to record your voice."
        }
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP) {
                stopRecording(saveIfValid = false)
                stopPlayer()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            stopRecording(saveIfValid = false)
            stopPlayer()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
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
                text = "Speaking practice",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        }

        if (current == null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("No words unlocked yet", fontWeight = FontWeight.Bold)
                    Text(
                        "Finish a lesson to unlock words and example sentences for speaking practice.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = "SAY THIS",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentGreen,
                    )
                    Text(
                        text = current.sentence,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 30.sp,
                    )
                    if (!current.translation.isNullOrBlank() && current.sentence != current.term) {
                        Text(
                            text = current.translation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Text(
                        text = "Tip: listen once, repeat out loud, record yourself, then compare.",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = {
                        if (isRecording) stopRecording()
                        stopPlayer()
                        onPlayVoice(current.audioSrc ?: "", current.sentence)
                    },
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text("🔊 Listen")
                }
                Button(
                    onClick = {
                        if (isRecording) {
                            stopRecording()
                        } else if (ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.RECORD_AUDIO,
                            ) == PackageManager.PERMISSION_GRANTED
                        ) {
                            startRecording()
                        } else {
                            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    },
                    modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isRecording) Color(0xFFC0392B) else Color(0xFF2E9E6B),
                    ),
                ) {
                    Text(if (isRecording) "⏹ Stop" else "🎙 Record", color = Color.White)
                }
            }

            Button(
                onClick = {
                    val file = recordedFile
                    if (file != null && file.exists()) {
                        onStopVoice()
                        stopPlayer()
                        errorMessage = null
                        scope.launch {
                            val prepared = withContext(Dispatchers.IO) {
                                runCatching {
                                    val mp = MediaPlayer()
                                    mp.setDataSource(file.absolutePath)
                                    mp.prepare()
                                    mp
                                }
                            }
                            prepared.onSuccess { mp ->
                                mp.setOnCompletionListener { completed ->
                                    runCatching { completed.release() }
                                    if (player === completed) player = null
                                }
                                mp.setOnErrorListener { errored, _, _ ->
                                    runCatching { errored.release() }
                                    if (player === errored) player = null
                                    errorMessage = "Could not play the recording."
                                    true
                                }
                                runCatching {
                                    mp.start()
                                    player = mp
                                }.onFailure {
                                    runCatching { mp.release() }
                                    errorMessage = "Could not play the recording."
                                }
                            }.onFailure {
                                errorMessage = "Could not play the recording."
                            }
                        }
                    }
                },
                enabled = recordedFile != null && !isRecording,
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3D7EA6)),
            ) {
                Text("▶ Play my recording", color = Color.White)
            }

            if (!errorMessage.isNullOrBlank()) {
                Text(
                    text = errorMessage!!,
                    color = errorColor,
                    fontSize = 13.sp,
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Self-check rubric (offline)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                    )
                    SpeakingPractice.rubric.forEach { criterion ->
                        Text(
                            text = "• ${criterion.title}: ${criterion.detail}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Text(
                        text = "No speech-recognition scoring is bundled — compare your recording with the model.",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "${index + 1} / ${prompts.size}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    val hasPrev = index > 0
                    Surface(
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .alpha(if (hasPrev) 1f else 0.45f)
                            .clickable(enabled = hasPrev, role = Role.Button) {
                                if (isRecording) stopRecording(saveIfValid = false)
                                index--
                                recordedFile = null
                                errorMessage = null
                                stopPlayer()
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
                            Text("Previous")
                        }
                    }
                    val hasNext = index < prompts.size - 1
                    Surface(
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .alpha(if (hasNext) 1f else 0.45f)
                            .clickable(enabled = hasNext, role = Role.Button) {
                                if (isRecording) stopRecording(saveIfValid = false)
                                index++
                                recordedFile = null
                                errorMessage = null
                                stopPlayer()
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
                            Text("Next")
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
    }
}
