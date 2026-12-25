package com.openlingo.app.ui

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.data.repository.ChallengeWithOptions
import com.openlingo.app.ui.components.FuriganaParser
import kotlin.random.Random

/**
 * Pure presentation and anti-giveaway rules shared between MainViewModel and
 * ExerciseScreen so options stay shuffled, audio/dictionary cannot leak the
 * right answer before submission, and Spanish courses do not read English text
 * in a Spanish TTS voice.
 */
internal object ExerciseQuizRules {

    /**
     * Returns [options] shuffled for display when the challenge type benefits
     * from option randomization. Preserves entity IDs so grading (including
     * WORD_BANK's ascending-id sentence order) is unaffected.
     */
    fun shuffleOptions(
        challenge: ChallengeEntity,
        options: List<ChallengeOptionEntity>,
        random: Random = Random.Default,
    ): List<ChallengeOptionEntity> {
        if (options.size < 2) return options
        return when (challenge.type) {
            ChallengeType.INTRO, ChallengeType.FILL_BLANK, ChallengeType.MATCH_PAIRS -> options
            ChallengeType.WORD_BANK -> {
                val solvedIds = options.filter { it.correct }.sortedBy { it.id }.map { it.id }
                val shuffled = options.shuffled(random)
                // Avoid handing back the exact solved prefix on the first try when we have choices.
                if (shuffled.take(solvedIds.size).map { it.id } == solvedIds) {
                    shuffled.reversed()
                } else {
                    shuffled
                }
            }
            else -> options.shuffled(random)
        }
    }

    /** Convenience wrapper for shuffling a [ChallengeWithOptions] upon entering a challenge. */
    fun withShuffledOptions(
        item: ChallengeWithOptions,
        random: Random = Random.Default,
    ): ChallengeWithOptions = item.copy(
        options = shuffleOptions(item.challenge, item.options, random),
    )

    /**
     * Per-option speaker icon visibility. Before submission:
     * - never shown on LISTEN (prevents auditioning answers before committing);
     * - only shown when *every* option carries a clip, so a lone speaker icon
     *   cannot flag the correct answer.
     * After submission, any option with a clip can be replayed freely.
     */
    fun shouldShowOptionAudioButton(
        challenge: ChallengeEntity,
        options: List<ChallengeOptionEntity>,
        option: ChallengeOptionEntity,
        isChecked: Boolean,
    ): Boolean {
        if (option.audioSrc.isNullOrBlank()) return false
        if (isChecked) return true
        if (challenge.type == ChallengeType.LISTEN) return false
        return options.isNotEmpty() && options.all { !it.audioSrc.isNullOrBlank() }
    }

    /**
     * Controls whether tapping an option/tile should pronounce it via clip or TTS.
     * Suppresses pre-check audio on LISTEN and avoids reading English choices aloud
     * with a Spanish TTS voice.
     */
    fun shouldPronounceOptionOnTap(
        challenge: ChallengeEntity,
        option: ChallengeOptionEntity,
        isJapanese: Boolean,
        isChecked: Boolean,
    ): Boolean {
        if (!isChecked && challenge.type == ChallengeType.LISTEN) return false
        if (!option.audioSrc.isNullOrBlank()) return true
        if (isJapanese) return FuriganaParser.containsJapanese(option.text)
        // On Spanish courses, only target-language production/conjugation tiles are safely
        // Spanish when no audio clip is attached; STORY and MATCH_PAIRS include English text.
        return challenge.type == ChallengeType.CONJUGATE || challenge.type == ChallengeType.WORD_BANK
    }

    /**
     * Whether a challenge's rule card can be opened voluntarily before checking.
     * Never allowed on LISTEN or assessment runs (checkpoints / placement / held-out items).
     */
    fun canPeekRuleBeforeCheck(
        challenge: ChallengeEntity,
        isAssessment: Boolean,
    ): Boolean {
        if (challenge.type == ChallengeType.INTRO) return true
        if (isAssessment || challenge.heldOut) return false
        return challenge.type != ChallengeType.LISTEN
    }

    /** Long-press option lookup is disabled until after submission (and disabled in assessments). */
    fun canLookupOption(isChecked: Boolean, isAssessment: Boolean): Boolean =
        isChecked && !isAssessment

    /** Prompt tap-to-lookup is disabled before submission during checkpoints and placement tests. */
    fun canLookupPrompt(isChecked: Boolean, isAssessment: Boolean): Boolean =
        !isAssessment || isChecked
}
