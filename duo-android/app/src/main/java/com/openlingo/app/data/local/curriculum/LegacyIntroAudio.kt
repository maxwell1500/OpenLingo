package com.openlingo.app.data.local.curriculum

/**
 * Bundled clips for the legacy and manual INTRO cards that predate the
 * 2,500-lemma generated vocabulary. Attached centrally so the authored DSL
 * blocks stay unchanged.
 */
private val LEGACY_INTRO_AUDIO: Map<Int, String> = mapOf(
    100012 to "legacy_100012_el_hombre.ogg",
    100013 to "legacy_100013_la_mujer.ogg",
    100024 to "legacy_100024_yo_soy.ogg",
    100025 to "legacy_100025_un_ninno.ogg",
    100026 to "legacy_100026_una_ninna.ogg",
    1003 to "legacy_1003_adioos.ogg",
    1012 to "legacy_1012_sii.ogg",
    10260 to "legacy_10260_estudiamos.ogg",
    10261 to "legacy_10261_el_espannol.ogg",
    10262 to "legacy_10262_eel_come.ogg",
    10263 to "legacy_10263_el_pan.ogg",
    10270 to "legacy_10270_hablo.ogg",
    10271 to "legacy_10271_como.ogg",
    10272 to "legacy_10272_vivo.ogg",
    10273 to "legacy_10273_madrid.ogg",
    10280 to "legacy_10280_a_la_derecha.ogg",
    10281 to "legacy_10281_a_la_izquierda.ogg",
    10282 to "legacy_10282_todo_recto.ogg",
    95600 to "legacy_95600_el_barrio.ogg",
    95620 to "legacy_95620_la_esquina.ogg",
    95640 to "legacy_95640_el_semaaforo.ogg",
    95660 to "legacy_95660_la_acera.ogg",
    95680 to "legacy_95680_el_atardecer.ogg",
    95700 to "legacy_95700_vivo.ogg",
)

internal fun List<UnitPayload>.withLegacyIntroAudio(): List<UnitPayload> {
    if (none { payload -> payload.challenges.any { it.id in LEGACY_INTRO_AUDIO } }) return this
    return map { payload ->
        val updatedIds = payload.challenges.filter { it.id in LEGACY_INTRO_AUDIO }.map { it.id }.toSet()
        payload.copy(
            challenges = payload.challenges.map { challenge ->
                val file = LEGACY_INTRO_AUDIO[challenge.id] ?: return@map challenge
                challenge.copy(audioSrc = "asset:///audio/es/$file")
            },
            options = payload.options.map { option ->
                val file = if (option.challengeId in updatedIds) LEGACY_INTRO_AUDIO[option.challengeId] else null
                if (file == null) option else option.copy(audioSrc = "asset:///audio/es/$file")
            },
        )
    }
}
