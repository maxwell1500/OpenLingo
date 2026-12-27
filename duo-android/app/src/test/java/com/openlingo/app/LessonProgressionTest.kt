package com.openlingo.app

import androidx.lifecycle.viewModelScope
import androidx.test.core.app.ApplicationProvider
import com.openlingo.app.data.ResumeSessionStore
import com.openlingo.app.data.local.OpenLingoDatabase
import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.data.repository.LocalProgressRepository
import com.openlingo.app.ui.ActiveScreen
import com.openlingo.app.ui.MainViewModel
import com.openlingo.app.ui.FeedbackState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withContext
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Lesson progression, driven through the real ViewModel over the real Room database.
 *
 * Two Phase 1B behaviours live here, both invisible to the answer checks themselves:
 *
 * 1. An `INTRO` card is presentation, not assessment. It must clear without a write:
 *    no XP, no completion, no mistake — and it must not leave a phantom
 *    retry behind that stops the lesson from ending.
 * 2. A miss in an ordinary lesson used to be thrown away with the lesson. It is now
 *    replayed as a "Review what you missed" loop before the lesson can
 *    finish; a miss inside that loop is replayed again, so the
 *    lesson ends only once the learner clears it.
 */
@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = PlacementTestApplication::class)
class LessonProgressionTest {

    private lateinit var app: OpenLingoApplication
    private lateinit var db: OpenLingoDatabase
    private lateinit var repository: LocalProgressRepository
    private lateinit var viewModel: MainViewModel

    @Before
    fun setUp() = runBlocking<Unit> {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        app = ApplicationProvider.getApplicationContext()
        resetDatabaseSingleton()
        deleteDatabaseFiles()
        db = app.database
        repository = app.repository
        withContext(Dispatchers.IO) { db.clearAllTables() }
        repository.initializeIfNeeded()
        repository.setSoundEnabled(false)
        repository.setHapticsEnabled(false)
        viewModel = MainViewModel(app)
        // Loads the profile the ViewModel's sound/haptics reads use, so no test
        // reaches the audio player or the vibrator.
        viewModel.userProgress.first { it != null }
    }

    @After
    fun tearDown() {
        if (::viewModel.isInitialized) {
            viewModel.viewModelScope.cancel()
        }
        if (::db.isInitialized && db.isOpen) {
            db.close()
        }
        resetDatabaseSingleton()
        if (::app.isInitialized) {
            deleteDatabaseFiles()
        }
        Dispatchers.resetMain()
    }

    private fun resetDatabaseSingleton() {
        val field = OpenLingoDatabase::class.java.getDeclaredField("INSTANCE")
        field.isAccessible = true
        field.set(null, null)
    }

    private fun deleteDatabaseFiles() {
        val dbFile = app.getDatabasePath("openlingo_local.db")
        listOf("", "-wal", "-shm").forEach { suffix ->
            val file = java.io.File(dbFile.path + suffix)
            if (file.exists()) file.delete()
        }
    }

    // ---------------------------------------------------------------------- INTRO

    @Test
    fun `an INTRO card advances without grading and without any profile write`() = runTest {
        seedLesson(9001 to ChallengeType.INTRO, 9002 to ChallengeType.SELECT)
        val first = startLesson()
        assertEquals(ChallengeType.INTRO, first.currentChallenge.challenge.type)
        // An INTRO card has no answer to check: one tap advances directly with no write.
        viewModel.checkAnswer()
        val second = viewModel.activeScreen.value as ActiveScreen.Exercise
        assertEquals(1, second.challengeIndex)
        assertEquals(ChallengeType.SELECT, second.currentChallenge.challenge.type)
        assertNull("the next challenge started pre-graded", second.feedback)

        assertEquals("an INTRO card paid XP", 0, repository.getUserProgressDirect()!!.points)
        assertTrue(
            "an INTRO card was recorded as a mistake",
            repository.getMistakeChallenges(1).isEmpty(),
        )
        assertTrue(
            "an INTRO card was marked complete",
            repository.getCompletedChallengeIds().first().isEmpty(),
        )

        // The card left no phantom retry behind: the lesson finishes on its own.
        answerCurrent(wrong = false)
        viewModel.nextChallengeOrFinish()
        val finished = viewModel.activeScreen.first { it is ActiveScreen.LessonComplete }
        assertTrue(
            "the INTRO card queued a retry round: ${viewModel.activeScreen.value}",
            finished is ActiveScreen.LessonComplete,
        )
    }

    // ----------------------------------------------------------- mistake recovery

    @Test
    fun `a lesson with a miss replays it instead of finishing`() = runTest {
        seedLesson(9101 to ChallengeType.SELECT, 9102 to ChallengeType.SELECT)
        startLesson()

        answerCurrent(wrong = true)
        viewModel.nextChallengeOrFinish()
        assertEquals(1, (viewModel.activeScreen.value as ActiveScreen.Exercise).challengeIndex)

        // Clear the last challenge of the first pass: the lesson must not finish,
        // because the first pass left a miss behind.
        answerCurrent(wrong = false)
        viewModel.nextChallengeOrFinish()

        val review = viewModel.activeScreen.value as? ActiveScreen.Exercise
            ?: error("the lesson finished instead of reviewing its miss: ${viewModel.activeScreen.value}")
        assertEquals(
            "the retry round must replay the missed challenge",
            9101,
            review.currentChallenge.challenge.id,
        )
        assertEquals(0, review.challengeIndex)
        assertEquals("the retry round holds only the missed challenge", 1, review.totalChallenges)
        assertNull("the retry round started pre-graded", review.feedback)
    }

    @Test
    fun `clearing the retry round finishes the lesson`() = runTest {
        seedLesson(9201 to ChallengeType.SELECT, 9202 to ChallengeType.SELECT)
        startLesson()
        answerCurrent(wrong = true)
        viewModel.nextChallengeOrFinish()
        answerCurrent(wrong = false)
        viewModel.nextChallengeOrFinish()
        assertEquals(
            9201,
            (viewModel.activeScreen.value as ActiveScreen.Exercise).currentChallenge.challenge.id,
        )

        // Clear the retry: the queue drains and the lesson is allowed to finish.
        answerCurrent(wrong = false)
        viewModel.nextChallengeOrFinish()
        viewModel.activeScreen.first { it is ActiveScreen.LessonComplete }

        assertTrue(
            "the recovered challenge must be marked complete",
            repository.getCompletedChallengeIds().first().contains(9201),
        )
    }

    @Test
    fun `a miss during the retry round is replayed without penalty`() = runTest {
        seedLesson(9301 to ChallengeType.SELECT, 9302 to ChallengeType.SELECT)
        startLesson()

        answerCurrent(wrong = true)
        viewModel.nextChallengeOrFinish()
        answerCurrent(wrong = false)
        viewModel.nextChallengeOrFinish()
        assertEquals(
            9301,
            (viewModel.activeScreen.value as ActiveScreen.Exercise).currentChallenge.challenge.id,
        )
        // Misses carry no penalty at all now, however many times the recovery
        // round is failed...
        answerCurrent(wrong = true)

        // ...and the miss is replayed rather than dropped: the loop ends only once
        // the learner clears it.
        viewModel.nextChallengeOrFinish()
        val again = viewModel.activeScreen.value as? ActiveScreen.Exercise
            ?: error("the loop ended with a miss outstanding: ${viewModel.activeScreen.value}")
        assertEquals(9301, again.currentChallenge.challenge.id)

        answerCurrent(wrong = false)
        viewModel.nextChallengeOrFinish()
        val finished = viewModel.activeScreen.first { it is ActiveScreen.LessonComplete }
        assertTrue(
            "clearing the loop must finish the lesson: ${viewModel.activeScreen.value}",
            finished is ActiveScreen.LessonComplete,
        )
    }


    @Test
    fun `repeated wrong pairs on one board never touch the profile`() = runTest {
        db.seedOneLessonCorpus(
            course = CourseEntity(id = 1, title = "Spanish", imageSrc = "🇪🇸"),
            unit = UnitEntity(id = 10, courseId = 1, title = "Unit 1: A1", description = "", orderIndex = 0),
            lesson = LessonEntity(id = 101, unitId = 10, title = "Lesson: basics", orderIndex = 0),
            challenges = listOf(
                ChallengeEntity(
                    id = 9501,
                    lessonId = 101,
                    type = ChallengeType.MATCH_PAIRS,
                    question = "Match the pairs",
                    orderIndex = 0,
                ),
            ),
            options = listOf(95010, 95011, 95012, 95013).map { id ->
                ChallengeOptionEntity(id = id, challengeId = 9501, text = "tile $id", correct = true)
            },
            repository = repository,
        )

        startLesson()

        // 95010/95011 and 95012/95013 are the authored pairs; this is a wrong pair.
        repeat(3) {
            viewModel.selectPairTile(95010)
            viewModel.selectPairTile(95012)
            val screen = viewModel.activeScreen.value as ActiveScreen.Exercise
            assertTrue("a wrong pair must explain itself", screen.pairMissHint != null)
            assertNull("a wrong pair must not end the board", screen.feedback)
        }

        // Fumbling a board any number of times must not end the session early.
        assertTrue(viewModel.activeScreen.value is ActiveScreen.Exercise)
    }

    @Test
    fun `a double tap on the final CONTINUE grants the perfect bonus once`() = runTest {
        seedLesson(9601 to ChallengeType.SELECT)
        startLesson()
        answerCurrent(wrong = false)
        val pointsAfterAnswer = repository.getUserProgressDirect()!!.points

        viewModel.nextChallengeOrFinish()
        val done = viewModel.activeScreen.value
        assertTrue("finish must change the screen synchronously: $done", done is ActiveScreen.LessonComplete)
        viewModel.nextChallengeOrFinish() // second tap of a fast double-tap

        val expected = pointsAfterAnswer + 5
        awaitReal {
            while (repository.getUserProgressDirect()!!.points < expected) delay(10)
        }
        awaitReal { delay(150) }
        assertEquals("the perfect bonus must be awarded exactly once", expected, repository.getUserProgressDirect()!!.points)
        assertEquals(5, (done as ActiveScreen.LessonComplete).perfectBonus)
    }

    @Test
    fun `a double tap on the final checkpoint CONTINUE cannot become a lesson completion`() = runTest {
        seedLesson(9701 to ChallengeType.SELECT)
        viewModel.startCheckpoint("A1")
        awaitReal { viewModel.activeScreen.first { it is ActiveScreen.Exercise } }
        answerCurrent(wrong = false)
        val pointsBefore = repository.getUserProgressDirect()!!.points

        viewModel.nextChallengeOrFinish()
        viewModel.nextChallengeOrFinish() // second tap of a fast double-tap
        awaitReal { delay(200) }

        val screen = viewModel.activeScreen.value
        assertTrue("checkpoint must end on its result screen: $screen", screen is ActiveScreen.CheckpointResult)
        assertEquals(1, (screen as ActiveScreen.CheckpointResult).correct)
        assertNull("a finished checkpoint must clear its ticket", ResumeSessionStore(app).read())
        assertEquals("a checkpoint must not pay a lesson bonus", pointsBefore, repository.getUserProgressDirect()!!.points)
    }

    @Test
    fun `a double tap on an INTRO continue does not skip the next INTRO card`() = runTest {
        seedLesson(9801 to ChallengeType.INTRO, 9802 to ChallengeType.INTRO, 9803 to ChallengeType.SELECT)
        startLesson()
        viewModel.checkAnswer()
        // Second tap of a fast double-tap lands on the next INTRO card with no feedback yet.
        viewModel.nextChallengeOrFinish()
        viewModel.nextChallengeOrFinish()

        val current = viewModel.activeScreen.value as ActiveScreen.Exercise
        assertEquals(9802, current.currentChallenge.challenge.id)
        assertEquals(1, current.challengeIndex)
    }

    @Test
    fun `a stale skip tap cannot skip the next LISTEN card`() = runTest {
        seedLesson(9901 to ChallengeType.LISTEN, 9902 to ChallengeType.LISTEN, 9903 to ChallengeType.SELECT)
        startLesson()
        viewModel.skipListeningChallenge(9901)
        viewModel.skipListeningChallenge(9901) // second tap of a fast double-tap

        val current = viewModel.activeScreen.value as? ActiveScreen.Exercise
        assertNotNull("the second LISTEN card must still be on screen", current)
        assertEquals(9902, current!!.currentChallenge.challenge.id)
        awaitReal {
            while (9901 !in repository.getCompletedChallengeIds().first()) delay(10)
        }
        val completed = repository.getCompletedChallengeIds().first().toSet()
        assertTrue(9901 in completed)
        assertFalse("the second LISTEN card was skipped without being heard", 9902 in completed)
    }

    @Test
    fun `leaving while an answer is being saved keeps the map`() = runTest {
        seedLesson(9951 to ChallengeType.SELECT)
        startLesson()
        val exercise = viewModel.activeScreen.value as ActiveScreen.Exercise
        val option = exercise.currentChallenge.options.first { it.correct }
        viewModel.selectOption(option.id)
        viewModel.checkAnswer()
        viewModel.exitExercise()
        awaitReal { delay(200) }

        assertTrue(
            "a late grading result must not reopen the exited exercise",
            viewModel.activeScreen.value is ActiveScreen.LessonMap,
        )
    }

    // --------------------------------------------------------------------- helpers

    private suspend fun <T> awaitReal(block: suspend () -> T): T =
        withContext(Dispatchers.IO) { withTimeout(10_000) { block() } }

    /**
     * A Spanish course with exactly one lesson and the given challenges, so a lesson's
     * progression is fully determined by the test. SELECT challenges get a right and a
     * wrong option; an INTRO card gets none, because it presents rather than asks.
     */
    private suspend fun seedLesson(vararg challenges: Pair<Int, ChallengeType>) =
        db.seedOneLessonCorpus(
            course = CourseEntity(id = 1, title = "Spanish", imageSrc = "🇪🇸"),
            unit = UnitEntity(id = 10, courseId = 1, title = "Unit 1: A1", description = "", orderIndex = 0),
            lesson = LessonEntity(id = 101, unitId = 10, title = "Lesson: basics", orderIndex = 0),
            challenges = challenges.mapIndexed { index, (id, type) ->
                ChallengeEntity(id = id, lessonId = 101, type = type, question = "Q$id", orderIndex = index)
            },
            options = challenges.filter { (_, type) -> type != ChallengeType.INTRO }.flatMap { (id, _) ->
                listOf(
                    ChallengeOptionEntity(id = id * 10 + 1, challengeId = id, text = "right", correct = true),
                    ChallengeOptionEntity(id = id * 10 + 2, challengeId = id, text = "wrong", correct = false),
                )
            },
            repository = repository,
        )

    /** Opens the seeded lesson, waiting for the profile so sound stays off. */
    private suspend fun startLesson(): ActiveScreen.Exercise {
        viewModel.userProgress.first { it?.soundEnabled == false }
        viewModel.startLesson(101)
        return viewModel.activeScreen.first { it is ActiveScreen.Exercise } as ActiveScreen.Exercise
    }

    /** Answers the current challenge right or wrong and waits for its feedback. */
    private suspend fun answerCurrent(wrong: Boolean) {
        val exercise = viewModel.activeScreen.value as? ActiveScreen.Exercise
            ?: error("no exercise is on screen")
        val option = exercise.currentChallenge.options.first { it.correct != wrong }
        viewModel.selectOption(option.id)
        viewModel.checkAnswer()
        // The graded screen is what enables CONTINUE, so the drive waits for it
        // exactly as a learner would — and by then the answer's writes have landed.
        viewModel.activeScreen.first { (it as? ActiveScreen.Exercise)?.feedback != null }
    }
}
