package com.openlingo.app.ui

import com.openlingo.app.data.local.entities.VocabScheduleEntity

/** Typed target-language recall for FSRS cards; the learner still chooses the rating. */
object VocabRecallPractice {
    fun grade(card: VocabScheduleEntity, input: String): WritingGrade =
        WritingPractice.grade(
            WritingPrompt(
                term = card.foreign,
                gloss = card.translation,
                audioSrc = card.audioSrc,
                accepted = WritingPractice.acceptedForms(card.foreign, card.romaji),
            ),
            input,
        )
}
