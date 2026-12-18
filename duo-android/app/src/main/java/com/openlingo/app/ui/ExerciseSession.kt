package com.openlingo.app.ui

import com.openlingo.app.data.repository.ChallengeWithOptions
import kotlinx.coroutines.Job

/** Mutable state for one lesson, checkpoint, placement or practice run, split out of MainViewModel (F16). */
internal class ExerciseSession {
    /** In-flight session start; cancel when another start or exit runs. */
    var sessionStartJob: Job? = null
    var isInPracticeSession = false
    var isInCheckpoint = false
    var checkpointLevel = ""
    var checkpointCourseId = 0
    var checkpointCorrect = 0
    var checkpointMissedIds: List<Int> = emptyList()

    var challenges: List<ChallengeWithOptions> = emptyList()
    var pointsAccumulated = 0
    var mistakes = 0
    var combo = 0
    val retryQueue = mutableListOf<ChallengeWithOptions>()
    var isReviewingMistakes = false

    var gradingChallengeId = -1
    var gradingJob: Job? = null

    fun recordCheckpointAnswer(challengeId: Int, isCorrect: Boolean) {
        if (!isInCheckpoint) return
        when {
            challengeId in checkpointMissedIds -> Unit
            isCorrect -> checkpointCorrect += 1
            else -> checkpointMissedIds = checkpointMissedIds + challengeId
        }
    }
}
