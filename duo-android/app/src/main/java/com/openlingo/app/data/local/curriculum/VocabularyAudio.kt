package com.openlingo.app.data.local.curriculum

import java.util.Locale

/**
 * File-name mapping for bundled vocabulary word clips. Accented vowels are
 * doubled and ñ becomes nn so `que`/`qué` and `sonar`/`soñar` never collide.
 * Keep this in sync with `duo-android/tools/audio/generate_audio.py` plans.
 */
internal fun vocabularyAudioSrc(lemma: String): String {
    val computed = "asset:///audio/es/${vocabularyAudioSlug(lemma)}.ogg"
    return VOCAB_AUDIO_ALIASES.getOrElse(computed) { computed }
}

/** Un-aliased slug path, used by the Mexican mirror to keep its own bundled clips. */
internal fun vocabularyAudioSrcOriginal(lemma: String): String =
    "asset:///audio/es/${vocabularyAudioSlug(lemma)}.ogg"

private val VOCAB_AUDIO_ALIASES: Map<String, String> = mapOf(
    "asset:///audio/es/vocab_vivo.ogg" to "asset:///audio/es/legacy_95700_vivo.ogg",
    "asset:///audio/es/vocab_suelo.ogg" to "asset:///audio/es/manual_vocab_1007200.ogg",
    "asset:///audio/es/vocab_enviar.ogg" to "asset:///audio/es/manual_vocab_1009200.ogg",
    "asset:///audio/es/vocab_enfermo.ogg" to "asset:///audio/es/manual_vocab_908000.ogg",
    "asset:///audio/es/vocab_tobillo.ogg" to "asset:///audio/es/manual_vocab_908400.ogg",
    "asset:///audio/es/vocab_cerca.ogg" to "asset:///audio/es/manual_vocab_909200.ogg",
    "asset:///audio/es/vocab_nevera.ogg" to "asset:///audio/es/manual_vocab_928000.ogg",
    "asset:///audio/es/vocab_pedir.ogg" to "asset:///audio/es/manual_vocab_945600.ogg",
    "asset:///audio/es/vocab_probar.ogg" to "asset:///audio/es/manual_vocab_946000.ogg",
    "asset:///audio/es/vocab_recoger.ogg" to "asset:///audio/es/manual_vocab_949200.ogg",
)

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
