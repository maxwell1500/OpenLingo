package com.openlingo.app

import androidx.test.core.app.ApplicationProvider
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Process-death resume and dead-START feedback, driven through the real ViewModel
 * over the real Room database.
 *
 * A lesson tapped mid-flight must survive an Android kill: the resume ticket is
 * written when a session actually starts and consumed once on the next launch.
 * Tapping START on something with no questions must say so instead of doing
 * nothing silently. Waits follow the house idiom (see PlacementFlowTest): suspend
 * inside withContext(Dispatchers.IO) with a real-time timeout so Room completions
 * are pumped rather than racing virtual time.
 */
@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = PlacementTestApplication::class)
class ResumeSessionTest {

    private lateinit var app: OpenLingoApplication
    private lateinit var db: OpenLingoDatabase
    private lateinit var repository: LocalProgressRepository

    @Before
    fun setUp() = runBlocking<Unit> {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        app = ApplicationProvider.getApplicationContext()
        db = app.database
        repository = app.repository
        withContext(Dispatchers.IO) { db.clearAllTables() }
        repository.initializeIfNeeded()
        repository.setSoundEnabled(false)
        repository.setHapticsEnabled(false)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    /** Suspend-style wait with a real-clock deadline, per the passing-suite idiom. */
    private suspend fun <T> awaitReal(block: suspend () -> T): T =
        withContext(Dispatchers.IO) { withTimeout(10_000) { block() } }

    @Test
    fun `starting a session over nothing reports an error instead of staying silent`() = runTest {
        seedEmptyLesson(202)
        val vm = MainViewModel(app)
        vm.userProgress.first { it != null }
        vm.startLesson(202)
        val message = awaitReal { vm.placementError.first { it != null } }
        assertEquals("This lesson has no challenges yet", message)
        assertTrue("an empty start must not leave the map", vm.activeScreen.value is ActiveScreen.LessonMap)
    }

    @Test
    fun `an in-flight lesson resumes after a process death and only once`() = runTest {
        seedRealLesson(303)
        val first = MainViewModel(app)
        first.userProgress.first { it?.soundEnabled == false }
        first.startLesson(303)
        val started = awaitReal { first.activeScreen.first { it is ActiveScreen.Exercise } } as ActiveScreen.Exercise
        assertEquals(303, started.lessonId)

        // Simulate Android killing the process: a brand-new ViewModel over the same
        // database and preferences gets shown the pending ticket on next launch.
        val second = MainViewModel(app)
        second.resumePendingSession()
        val resumed = awaitReal { second.activeScreen.first { it is ActiveScreen.Exercise } } as ActiveScreen.Exercise
        assertEquals("resume reopens the same lesson", 303, resumed.lessonId)
        assertEquals("resume restarts the lesson at index zero", 0, resumed.challengeIndex)

        // Leaving clears any pending ticket; the next launch starts clean on the map.
        second.exitExercise()
        val third = MainViewModel(app)
        assertTrue("a consumed ticket must not resurrect anything", third.activeScreen.value is ActiveScreen.LessonMap)
    }

    private suspend fun seedEmptyLesson(id: Int) {
        db.seedOneLessonCorpus(
            course = CourseEntity(id = 1, title = "Spanish", imageSrc = "ES"),
            unit = UnitEntity(id = 10, courseId = 1, title = "Unit 1: A1", description = "", orderIndex = 0),
            lesson = LessonEntity(id = id, unitId = 10, title = "Empty lesson", orderIndex = 0),
            challenges = emptyList(),
            options = emptyList(),
            repository = repository,
        )
    }

    private suspend fun seedRealLesson(id: Int) {
        db.seedOneLessonCorpus(
            course = CourseEntity(id = 1, title = "Spanish", imageSrc = "ES"),
            unit = UnitEntity(id = 10, courseId = 1, title = "Unit 1: A1", description = "", orderIndex = 0),
            lesson = LessonEntity(id = id, unitId = 10, title = "Resumable lesson", orderIndex = 0),
            challenges = listOf(
                ChallengeEntity(id = 9100 + id, lessonId = id, type = ChallengeType.SELECT, question = "Q${id}a", orderIndex = 0),
                ChallengeEntity(id = 9200 + id, lessonId = id, type = ChallengeType.SELECT, question = "Q${id}b", orderIndex = 1),
            ),
            options = listOf(
                ChallengeOptionEntity(id = 91000 + id, challengeId = 9100 + id, text = "right", correct = true),
                ChallengeOptionEntity(id = 91001 + id, challengeId = 9100 + id, text = "wrong", correct = false),
                ChallengeOptionEntity(id = 92000 + id, challengeId = 9200 + id, text = "right", correct = true),
                ChallengeOptionEntity(id = 92001 + id, challengeId = 9200 + id, text = "wrong", correct = false),
            ),
            repository = repository,
        )
    }
}
