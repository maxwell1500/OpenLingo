package com.openlingo.app.data.local.curriculum

import java.util.Locale

/**
 * File-name mapping for bundled vocabulary word clips. Accented vowels are
 * doubled and ñ becomes nn so `que`/`qué` and `sonar`/`soñar` never collide.
 * Keep this in sync with `duo-android/tools/audio/generate_audio.py` plans.
 */
internal fun vocabularyAudioSrc(lemma: String): String =
    "asset:///audio/es/${vocabularyAudioSlug(lemma)}.ogg"

internal fun vocabularyAudioSlug(lemma: String): String {
    val expanded = buildString {
        lemma.lowercase(Locale.ROOT).forEach { c ->
            when (c) {
                'á' -> append("aa")
                'é' -> append("ee")
                'í' -> append("ii")
                'ó' -> append("oo")
                'ú' -> append("uu")
                'ü' -> append("uu")
                'ñ' -> append("nn")
                else -> append(c)
            }
        }
    }
    val base = expanded.replace(Regex("[^a-z0-9]+"), "_").trim('_')
    return "vocab_$base"
}
