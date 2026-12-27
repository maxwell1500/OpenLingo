package com.openlingo.app.audio

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import androidx.annotation.OptIn
import androidx.media3.common.AudioAttributes as Media3AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import java.util.Collections
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.sin

class AudioPlayer(private val context: Context) {

    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    /** Guard checked before asynchronous TTS fallbacks (onPlayerError, cold-start flush). */
    @Volatile var soundOn: () -> Boolean = { true }

    private var exoPlayerInstance: ExoPlayer? = null
    private val noisyReceiverRegistered = AtomicBoolean(false)
    private val noisyReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == AudioManager.ACTION_AUDIO_BECOMING_NOISY) {
                runOnMain { stopVoice() }
            }
        }
    }

    private val assetExistsCache = ConcurrentHashMap<String, Boolean>()
    private val playGeneration = AtomicInteger(0)
    private val ttsGeneration = AtomicInteger(0)

    private class ActiveTrack(
        val track: AudioTrack,
        val released: AtomicBoolean = AtomicBoolean(false),
    )

    private val activeTracks: MutableSet<ActiveTrack> =
        Collections.synchronizedSet(mutableSetOf())

    private var tts: TextToSpeech? = null
    @Volatile private var ttsReady = false
    /** Last text requested before TTS finished initialising (cold start). */
    @Volatile private var pendingSpeech: Triple<String, String, Float>? = null
    /** TTS fallback metadata for the clip currently loaded into ExoPlayer. */
    @Volatile private var currentClipFallback: Triple<String, String, Float>? = null

    init {
        initTts()
    }

    private inline fun runOnMain(crossinline block: () -> Unit) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            block()
        } else {
            mainHandler.post { block() }
        }
    }

    private fun initTts() {
        if (tts != null) return
        val gen = ttsGeneration.incrementAndGet()
        val initFailed = AtomicBoolean(false)
        try {
            val created = TextToSpeech(appContext) { status ->
                if (ttsGeneration.get() != gen) return@TextToSpeech
                if (status == TextToSpeech.SUCCESS) {
                    ttsReady = true
                    val pending = pendingSpeech
                    pendingSpeech = null
                    if (pending != null && soundOn()) {
                        runOnMain {
                            if (soundOn()) {
                                speakText(pending.first, pending.second, pending.third)
                            }
                        }
                    }
                } else {
                    initFailed.set(true)
                    val engine = tts
                    tts = null
                    ttsReady = false
                    pendingSpeech = null
                    runCatching { engine?.shutdown() }
                }
            }
            if (initFailed.get() || ttsGeneration.get() != gen) {
                runCatching { created.shutdown() }
            } else {
                tts = created
            }
        } catch (_: Exception) {
            tts = null
            ttsReady = false
        }
    }

    private fun registerNoisyReceiverIfNeeded() {
        if (!noisyReceiverRegistered.compareAndSet(false, true)) return
        val filter = IntentFilter(AudioManager.ACTION_AUDIO_BECOMING_NOISY)
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                appContext.registerReceiver(noisyReceiver, filter, Context.RECEIVER_NOT_EXPORTED)
            } else {
                @Suppress("UnspecifiedRegisterReceiverFlag")
                appContext.registerReceiver(noisyReceiver, filter)
            }
        }.onFailure {
            noisyReceiverRegistered.set(false)
        }
    }

    private fun unregisterNoisyReceiverIfNeeded() {
        if (!noisyReceiverRegistered.compareAndSet(true, false)) return
        runCatching { appContext.unregisterReceiver(noisyReceiver) }
    }

    private fun getOrCreateExoPlayer(): ExoPlayer {
        exoPlayerInstance?.let { return it }
        val audioAttributes = Media3AudioAttributes.Builder()
            .setUsage(C.USAGE_MEDIA)
            .setContentType(C.AUDIO_CONTENT_TYPE_SPEECH)
            .build()
        return ExoPlayer.Builder(appContext)
            .setAudioAttributes(audioAttributes, /* handleAudioFocus = */ true)
            .build()
            .apply {
                addListener(object : Player.Listener {
                    override fun onPlayerError(error: PlaybackException) {
                        val fallback = currentClipFallback ?: return
                        currentClipFallback = null
                        if (!soundOn()) return
                        runOnMain {
                            if (soundOn()) {
                                speakText(fallback.first, fallback.second, fallback.third)
                            }
                        }
                    }

                    override fun onPlaybackStateChanged(playbackState: Int) {
                        if (playbackState == Player.STATE_ENDED) {
                            currentClipFallback = null
                        }
                    }
                })
            }.also {
                exoPlayerInstance = it
                registerNoisyReceiverIfNeeded()
            }
    }

    /**
     * Plays a speech/voice audio clip from a URL, local file path, or asset URI.
     */
    @OptIn(UnstableApi::class)
    fun playVoice(
        audioSource: String,
        speed: Float = 1.0f,
        fallbackText: String? = null,
        languageCode: String,
    ) {
        val clampedSpeed = speed.coerceIn(0.25f, 2.0f)
        val gen = playGeneration.incrementAndGet()
        if (audioSource.isBlank()) {
            if (!fallbackText.isNullOrBlank()) {
                speakText(fallbackText, languageCode, clampedSpeed)
            }
            return
        }
        // Fail fast on missing bundled assets: ExoPlayer reports these
        // asynchronously, so pre-check off the main thread (cached) and fall back to TTS.
        if (audioSource.startsWith("asset:///")) {
            val assetPath = audioSource.removePrefix("asset:///")
            val cached = assetExistsCache[assetPath]
            if (cached == null) {
                scope.launch(Dispatchers.IO) {
                    val exists = runCatching {
                        appContext.assets.open(assetPath).close()
                        true
                    }.getOrDefault(false)
                    assetExistsCache[assetPath] = exists
                    if (playGeneration.get() != gen) return@launch
                    runOnMain {
                        if (playGeneration.get() != gen || !soundOn()) return@runOnMain
                        if (exists) {
                            startExoPlayback(audioSource, clampedSpeed, fallbackText, languageCode)
                        } else if (!fallbackText.isNullOrBlank()) {
                            speakText(fallbackText, languageCode, clampedSpeed)
                        }
                    }
                }
                return
            }
            if (!cached) {
                if (!fallbackText.isNullOrBlank()) {
                    speakText(fallbackText, languageCode, clampedSpeed)
                }
                return
            }
        }
        runOnMain {
            if (playGeneration.get() != gen) return@runOnMain
            startExoPlayback(audioSource, clampedSpeed, fallbackText, languageCode)
        }
    }

    private fun startExoPlayback(
        audioSource: String,
        clampedSpeed: Float,
        fallbackText: String?,
        languageCode: String,
    ) {
        try {
            // A clip replacing a spoken word must silence it first.
            pendingSpeech = null
            currentClipFallback = if (!fallbackText.isNullOrBlank()) {
                Triple(fallbackText, languageCode, clampedSpeed)
            } else {
                null
            }
            runCatching { tts?.stop() }
            val uri = when {
                audioSource.startsWith("http://") ||
                    audioSource.startsWith("https://") ||
                    audioSource.startsWith("content://") ||
                    audioSource.startsWith("file://") ||
                    audioSource.startsWith("asset:///") -> android.net.Uri.parse(audioSource)
                else -> android.net.Uri.parse("file://$audioSource")
            }

            val player = getOrCreateExoPlayer()
            val mediaItem = MediaItem.fromUri(uri)
            player.setPlaybackParameters(PlaybackParameters(clampedSpeed))
            player.setMediaItem(mediaItem)
            player.prepare()
            player.play()
        } catch (e: Exception) {
            e.printStackTrace()
            if (!fallbackText.isNullOrBlank() && soundOn()) {
                speakText(fallbackText, languageCode, clampedSpeed)
            }
        }
    }

    /**
     * Native offline TextToSpeech fallback. Ensures 100% audio coverage
     * even when a specific sentence audio file is not bundled in assets.
     */
    fun speakText(text: String, languageCode: String, speed: Float = 1.0f) {
        if (text.isBlank()) return
        val clampedSpeed = speed.coerceIn(0.25f, 2.0f)
        if (tts == null) {
            pendingSpeech = Triple(text, languageCode, clampedSpeed)
            initTts()
            return
        }
        if (!ttsReady) {
            pendingSpeech = Triple(text, languageCode, clampedSpeed)
            return
        }
        try {
            // Speech replacing a clip must silence the clip first.
            currentClipFallback = null
            runOnMain { runCatching { exoPlayerInstance?.stop() } }
            val localeCandidates = when (languageCode.lowercase(Locale.ROOT)) {
                "es-mx", "es_mx" -> listOf("es-MX", "es-US", "es-ES", "es")
                "es", "es-es", "es_es", "spanish" -> listOf("es-ES", "es-MX", "es")
                "ja", "ja-jp", "ja_jp", "japanese" -> listOf("ja-JP", "ja")
                else -> listOf(Locale.getDefault().toLanguageTag())
            }
            val engine = tts ?: return
            var matchedLocale = false
            for (tag in localeCandidates) {
                val status = engine.setLanguage(Locale.forLanguageTag(tag))
                if (status != TextToSpeech.LANG_MISSING_DATA && status != TextToSpeech.LANG_NOT_SUPPORTED) {
                    matchedLocale = true
                    break
                }
            }
            if (!matchedLocale) return
            engine.setSpeechRate(clampedSpeed)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "openlingo_tts_${System.currentTimeMillis()}")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun stopVoice() {
        playGeneration.incrementAndGet()
        pendingSpeech = null
        currentClipFallback = null
        runOnMain {
            runCatching { exoPlayerInstance?.stop() }
        }
        runCatching { tts?.stop() }
    }

    /**
     * Plays an upbeat, 3-note chime (C5 -> E5 -> G5) using zero-latency AudioTrack.
     */
    fun playCorrectSound() {
        scope.launch {
            try {
                val sampleRate = 44100
                val note1 = generateTone(523.25, 0.08, sampleRate, volume = 0.6)
                val note2 = generateTone(659.25, 0.08, sampleRate, volume = 0.65)
                val note3 = generateTone(783.99, 0.22, sampleRate, volume = 0.7)
                val combined = note1 + note2 + note3
                playPcm(combined, sampleRate)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    /**
     * Plays a low, 2-note incorrect buzz/thud (220 Hz -> 174 Hz) using zero-latency AudioTrack.
     */
    fun playIncorrectSound() {
        scope.launch {
            try {
                val sampleRate = 44100
                val tone1 = generateTone(220.0, 0.12, sampleRate, volume = 0.5)
                val tone2 = generateTone(174.6, 0.22, sampleRate, volume = 0.45)
                val combined = tone1 + tone2
                playPcm(combined, sampleRate)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    /**
     * Lesson-complete fanfare: triumphant C5 -> E5 -> G5 -> C6 (longer final note).
     */
    fun playFanfare() {
        scope.launch {
            try {
                val sampleRate = 44100
                val c5 = generateTone(523.25, 0.10, sampleRate, volume = 0.6)
                val e5 = generateTone(659.25, 0.10, sampleRate, volume = 0.65)
                val g5 = generateTone(783.99, 0.10, sampleRate, volume = 0.7)
                val c6 = generateTone(1046.50, 0.45, sampleRate, volume = 0.75)
                playPcm(c5 + e5 + g5 + c6, sampleRate)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    /**
     * Character-mastery sparkle: 5 quick ascending chimes.
     */
    fun playSparkle() {
        scope.launch {
            try {
                val sampleRate = 44100
                val notes = listOf(880.0, 987.77, 1174.66, 1318.51, 1567.98)
                    .map { generateTone(it, 0.07, sampleRate, volume = 0.55) }
                playPcm(notes.reduce { acc, tone -> acc + tone }, sampleRate)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun generateTone(freq: Double, durationSec: Double, sampleRate: Int, volume: Double = 0.6): ShortArray {
        val numSamples = (durationSec * sampleRate).toInt()
        val buffer = ShortArray(numSamples)
        for (i in 0 until numSamples) {
            // Apply linear envelope (fade in and fade out) to prevent audio clicks
            val envelope = when {
                i < 200 -> i.toDouble() / 200.0
                i > numSamples - 400 -> (numSamples - i).toDouble() / 400.0
                else -> 1.0
            }
            val sample = sin(2.0 * Math.PI * i * freq / sampleRate) * Short.MAX_VALUE * volume * envelope
            buffer[i] = sample.toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return buffer
    }

    private fun releaseTrackOnce(entry: ActiveTrack) {
        if (entry.released.compareAndSet(false, true)) {
            activeTracks.remove(entry)
            runCatching { entry.track.release() }
        }
    }

    private fun playPcm(buffer: ShortArray, sampleRate: Int) {
        // AudioTrack construction/playback throws on devices with no audio
        // output (some emulators, broken HALs) — chimes must never crash.
        var activeTrack: ActiveTrack? = null
        try {
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(buffer.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()
            val entry = ActiveTrack(track)
            activeTrack = entry
            activeTracks.add(entry)
            track.setPlaybackPositionUpdateListener(
                object : AudioTrack.OnPlaybackPositionUpdateListener {
                    override fun onMarkerReached(t: AudioTrack) {
                        releaseTrackOnce(entry)
                    }

                    override fun onPeriodicNotification(track: AudioTrack) = Unit
                }
            )
            track.notificationMarkerPosition = buffer.size
            track.write(buffer, 0, buffer.size)
            track.play()
            // The marker callback rides a Looper this background thread may
            // not have, so also release on a timer sized to the clip.
            scope.launch {
                delay((buffer.size * 1000L / sampleRate) + 150L)
                releaseTrackOnce(entry)
            }
        } catch (_: Exception) {
            // Chimes are garnish — never crash for a beep.
            activeTrack?.let(::releaseTrackOnce)
        }
    }

    /** Releases the native players; call when the owner is destroyed. */
    fun release() {
        playGeneration.incrementAndGet()
        ttsGeneration.incrementAndGet()
        pendingSpeech = null
        currentClipFallback = null
        scope.coroutineContext.cancelChildren()
        val tracksToRelease = synchronized(activeTracks) { activeTracks.toList() }
        tracksToRelease.forEach(::releaseTrackOnce)
        unregisterNoisyReceiverIfNeeded()
        val player = exoPlayerInstance
        exoPlayerInstance = null
        if (player != null) {
            runOnMain { runCatching { player.release() } }
        }
        val engine = tts
        tts = null
        ttsReady = false
        runCatching { engine?.shutdown() }
    }
}
