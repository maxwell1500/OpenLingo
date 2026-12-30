package com.openlingo.app.ui

import com.openlingo.app.data.local.character.JapaneseCharacter
import com.openlingo.app.data.local.entities.CharacterMasteryEntity

/** Number of completed tracings required before a character is marked mastered. */
const val REQUIRED_CHARACTER_TRACES = 3

/** Default number of characters in a multi-character Memory Run session. */
const val MEMORY_RUN_SIZE = 5

/** Visual scaffolding level for the stroke canvas. */
enum class TraceGuideMode {
    /** Full glowing guide, start node, end target, and faint future strokes. */
    GUIDED,
    /** Dim outline only; no glowing track or stroke-order start/end dots. */
    FAINT,
    /** Blank grid with only the romaji + audio prompt (peek available on demand). */
    MEMORY,
}

/** Learner state for one character in the Characters tab. */
enum class CharacterStatus {
    /** Never traced and not yet introduced in a lesson. */
    NEW,
    /** Seen in a lesson (`attempts == 0`), but never traced yet. */
    SEEN,
    /** Traced 1–2 times toward mastery. */
    LEARNING,
    /** Previously mastered (`attempts >= 3`), now due for spaced recall. */
    DUE,
    /** Mastered and not yet due for review. */
    MASTERED,
}

object CharacterMasteryLogic {
    private const val DAY_MS = 24L * 60L * 60L * 1000L

    /** Expanding review interval in milliseconds after mastery (`attempts >= 3`). */
    fun reviewIntervalMs(attempts: Int): Long = when {
        attempts <= 3 -> 1L * DAY_MS
        attempts == 4 -> 3L * DAY_MS
        attempts == 5 -> 7L * DAY_MS
        else -> 14L * DAY_MS
    }

    /** Computes the display/review status for one character row. */
    fun statusFor(
        entity: CharacterMasteryEntity?,
        nowMillis: Long = System.currentTimeMillis(),
    ): CharacterStatus = when {
        entity == null -> CharacterStatus.NEW
        entity.attempts <= 0 -> CharacterStatus.SEEN
        entity.attempts < REQUIRED_CHARACTER_TRACES -> CharacterStatus.LEARNING
        nowMillis >= entity.masteredAt + reviewIntervalMs(entity.attempts) -> CharacterStatus.DUE
        else -> CharacterStatus.MASTERED
    }

    /** Fades visual scaffolding across the 3 tracing reps: guided -> faint -> memory. */
    fun guideModeForRep(completedReps: Int, forceMemoryMode: Boolean = false): TraceGuideMode = when {
        forceMemoryMode -> TraceGuideMode.MEMORY
        completedReps <= 0 -> TraceGuideMode.GUIDED
        completedReps == 1 -> TraceGuideMode.FAINT
        else -> TraceGuideMode.MEMORY
    }

    /**
     * Picks up to [limit] characters for a Memory Run, prioritizing DUE ->
     * LEARNING -> MASTERED -> SEEN -> NEW (so a beginner still gets a valid run).
     */
    fun buildMemoryRunQueue(
        characters: List<JapaneseCharacter>,
        masteryByChar: Map<String, CharacterMasteryEntity>,
        nowMillis: Long = System.currentTimeMillis(),
        limit: Int = MEMORY_RUN_SIZE,
    ): List<JapaneseCharacter> {
        if (characters.isEmpty() || limit <= 0) return emptyList()
        val withStatus = characters.map { it to statusFor(masteryByChar[it.character], nowMillis) }
        val priority = listOf(
            CharacterStatus.DUE,
            CharacterStatus.LEARNING,
            CharacterStatus.MASTERED,
            CharacterStatus.SEEN,
            CharacterStatus.NEW,
        )
        val result = mutableListOf<JapaneseCharacter>()
        for (bucket in priority) {
            val candidates = withStatus
                .filter { it.second == bucket }
                .map { it.first }
                .let { list ->
                    if (bucket == CharacterStatus.DUE || bucket == CharacterStatus.MASTERED) {
                        list.sortedBy { masteryByChar[it.character]?.masteredAt ?: 0L }
                    } else {
                        list
                    }
                }
            for (c in candidates) {
                if (result.size >= limit) return result
                result += c
            }
        }
        return result
    }
}
