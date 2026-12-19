package com.openlingo.app.data.local.character

data class StrokePoint(
    val x: Float, // Normalized 0.0f .. 1.0f
    val y: Float, // Normalized 0.0f .. 1.0f
)

data class CharacterStroke(
    val strokeNumber: Int,
    val points: List<StrokePoint>,
)

enum class ScriptType {
    HIRAGANA,
    KATAKANA
}

data class JapaneseCharacter(
    val character: String,
    val romaji: String,
    val group: String, // "Vowels", "K-Row", "S-Row", "T-Row", "N-Row", "H-Row", "M-Row", "Y-Row", "R-Row", "W/N-Row"
    val scriptType: ScriptType = ScriptType.HIRAGANA,
    val strokes: List<CharacterStroke>,
)

/** Parses compact "x,y x,y" normalized points generated from KanjiVG path data. */
internal fun kanaStroke(strokeNumber: Int, encoded: String): CharacterStroke {
    val points = encoded.trim().split(' ').map { token ->
        val comma = token.indexOf(',')
        StrokePoint(token.substring(0, comma).toFloat(), token.substring(comma + 1).toFloat())
    }
    return CharacterStroke(strokeNumber, points)
}

object KanaRepository {

    // Stroke geometry is sourced from KanjiVG (CC BY-SA 3.0); see KanaStrokeData.kt and NOTICE.
    val hiraganaList: List<JapaneseCharacter> get() = KanaStrokeData.hiragana
    val katakanaList: List<JapaneseCharacter> get() = KanaStrokeData.katakana
}
