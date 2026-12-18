package com.openlingo.app

import com.openlingo.app.ui.ExerciseSession
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class ExerciseSessionTest {

    @Test
    fun `checkpoint answer tallies correct items and books a miss only once`() {
        val session = ExerciseSession()
        session.isInCheckpoint = true
        session.checkpointMissedIds = emptyList()
        session.checkpointCorrect = 0

        session.recordCheckpointAnswer(challengeId = 5, isCorrect = true)
        assertEquals(1, session.checkpointCorrect)
        session.recordCheckpointAnswer(challengeId = 6, isCorrect = false)
        session.recordCheckpointAnswer(challengeId = 6, isCorrect = true)
        assertEquals(1, session.checkpointCorrect)
        assertEquals(listOf(6), session.checkpointMissedIds)
    }

    @Test
    fun `checkpoint tally ignores answers outside a checkpoint`() {
        val session = ExerciseSession()
        session.recordCheckpointAnswer(challengeId = 5, isCorrect = true)
        assertEquals(0, session.checkpointCorrect)
        assertFalse(session.isInCheckpoint)
    }
}
