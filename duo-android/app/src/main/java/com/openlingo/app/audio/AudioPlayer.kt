package com.openlingo.app.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.speech.tts.TextToSpeech
import androidx.annotation.OptIn
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import java.util.Locale
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlin.math.sin
class AudioPlayer(private val context: Context) {

    private val scope = CoroutineScope(Dispatchers.Default)

    private val exoPlayer: ExoPlayer by lazy {
        ExoPlayer.Builder(context).build().apply {
            addListener(object : Player.Listener {
                override fun onPlayerError(error: PlaybackException) {
                    val fallback = currentClipFallback ?: return
                    currentClipFallback = null
                    android.os.Handler(android.os.Looper.getMainLooper()).post {
                        speakText(fallback.first, fallback.second, fallback.third)
                    }
                }

                override fun onPlaybackStateChanged(playbackState: Int) {
                    if (playbackState == Player.STATE_ENDED) {
                        currentClipFallback = null
                    }
                }
            })
        }
    }

    private var tts: TextToSpeech? = null
    @Volatile private var ttsReady = false
    /** Last text requested before TTS finished initialising (cold start). */
    @Volatile private var pendingSpeech: Triple<String, String, Float>? = null
    /** TTS fallback metadata for the clip currently loaded into ExoPlayer. */
    @Volatile private var currentClipFallback: Triple<String, String, Float>? = null

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    ttsReady = true
                    pendingSpeech?.let { pending ->
                        pendingSpeech = null
                        android.os.Handler(android.os.Looper.getMainLooper()).post {
                            speakText(pending.first, pending.second, pending.third)
                        }
                    }
                }
            }
        } catch (_: Exception) {}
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
        if (audioSource.isBlank()) {
            if (!fallbackText.isNullOrBlank()) {
                speakText(fallbackText, languageCode, speed)
            }
            return
        }
        // Fail fast on missing bundled assets: ExoPlayer reports these
        // asynchronously, so pre-check and fall back to TextToSpeech if needed.
        if (audioSource.startsWith("asset:///")) {
            val assetPath = audioSource.removePrefix("asset:///")
            val exists = runCatching {
                context.assets.open(assetPath).close()
                true
            }.getOrDefault(false)
            if (!exists) {
                if (!fallbackText.isNullOrBlank()) {
                    speakText(fallbackText, languageCode, speed)
                }
                return
            }
        }
        try {
            // A clip replacing a spoken word must silence it first.
            pendingSpeech = null
            currentClipFallback = if (!fallbackText.isNullOrBlank()) {
                Triple(fallbackText, languageCode, speed)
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

            val mediaItem = MediaItem.fromUri(uri)
            exoPlayer.setPlaybackParameters(androidx.media3.common.PlaybackParameters(speed))
            exoPlayer.setMediaItem(mediaItem)
            exoPlayer.prepare()
            exoPlayer.play()
        } catch (e: Exception) {
            e.printStackTrace()
            if (!fallbackText.isNullOrBlank()) {
                speakText(fallbackText, languageCode, speed)
            }
        }
    }

    /**
     * Native offline TextToSpeech fallback. Ensures 100% audio coverage
     * even when a specific sentence audio file is not bundled in assets.
     */
    fun speakText(text: String, languageCode: String, speed: Float = 1.0f) {
        if (text.isBlank() || tts == null) return
        if (!ttsReady) {
            pendingSpeech = Triple(text, languageCode, speed)
            return
        }
        try {
            // Speech replacing a clip must silence the clip first.
            currentClipFallback = null
            runCatching { exoPlayer.stop() }
            val localeCandidates = when (languageCode.lowercase(Locale.ROOT)) {
                "es-mx", "es_mx" -> listOf("es-MX", "es-US", "es-ES", "es")
                "es", "es-es", "es_es", "spanish" -> listOf("es-ES", "es-MX", "es")
                "ja", "ja-jp", "ja_jp", "japanese" -> listOf("ja-JP", "ja")
                else -> listOf(Locale.getDefault().toLanguageTag())
            }
            val engine = tts ?: return
            for (tag in localeCandidates) {
                val status = engine.setLanguage(Locale.forLanguageTag(tag))
                if (status != TextToSpeech.LANG_MISSING_DATA && status != TextToSpeech.LANG_NOT_SUPPORTED) {
                    break
                }
            }
            engine.setSpeechRate(speed)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "openlingo_tts_${System.currentTimeMillis()}")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun stopVoice() {
        pendingSpeech = null
        currentClipFallback = null
        try {
            exoPlayer.stop()
        } catch (_: Exception) {}
        try {
            tts?.stop()
        } catch (_: Exception) {}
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

    private fun playPcm(buffer: ShortArray, sampleRate: Int) {
        // AudioTrack construction/playback throws on devices with no audio
        // output (some emulators, broken HALs) — chimes must never crash.
        // Callback-driven release: sleeping here held a background thread for the
        // whole chime and could stack several sleepers on rapid answers.
        var audioTrack: AudioTrack? = null
        try {
            audioTrack = AudioTrack.Builder()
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
            val track = audioTrack
            track.setPlaybackPositionUpdateListener(
                object : AudioTrack.OnPlaybackPositionUpdateListener {
                    override fun onMarkerReached(t: AudioTrack) {
                        t.release()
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
                runCatching { track.release() }
            }
        } catch (_: Exception) {
            // Chimes are garnish — never crash for a beep.
            runCatching { audioTrack?.release() }
        }
    }

    /** Releases the native players; call when the owner is destroyed. */
    fun release() {
        scope.cancel()
        runCatching { exoPlayer.release() }
        tts?.shutdown()
        tts = null
        pendingSpeech = null
        ttsReady = false
    }

}
