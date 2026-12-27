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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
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
import org.junit.Assert.assertNull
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
    private val createdViewModels = mutableListOf<MainViewModel>()

    private fun newViewModel(): MainViewModel = MainViewModel(app).also { createdViewModels.add(it) }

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
        ResumeSessionStore(app).clear()
    }

    @After
    fun tearDown() {
        createdViewModels.forEach { it.viewModelScope.cancel() }
        createdViewModels.clear()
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

    /** Suspend-style wait with a real-clock deadline, per the passing-suite idiom. */
    private suspend fun <T> awaitReal(block: suspend () -> T): T =
        withContext(Dispatchers.IO) { withTimeout(10_000) { block() } }

    @Test
    fun `starting a session over nothing reports an error instead of staying silent`() = runTest {
        seedEmptyLesson(202)
        val vm = newViewModel()
        vm.userProgress.first { it != null }
        vm.startLesson(202)
        val message = awaitReal { vm.placementError.first { it != null } }
        assertEquals("This lesson has no challenges yet", message)
        assertTrue("an empty start must not leave the map", vm.activeScreen.value is ActiveScreen.LessonMap)
    }

    @Test
    fun `an in-flight lesson resumes after a process death and only once`() = runTest {
        seedRealLesson(303)
        val first = newViewModel()
        first.userProgress.first { it?.soundEnabled == false }
        first.startLesson(303)
        val started = awaitReal { first.activeScreen.first { it is ActiveScreen.Exercise } } as ActiveScreen.Exercise
        assertEquals(303, started.lessonId)

        // Simulate Android killing the process: a brand-new ViewModel over the same
        // database and preferences gets shown the pending ticket on next launch.
        val second = newViewModel()
        second.resumePendingSession()
        val resumed = awaitReal { second.activeScreen.first { it is ActiveScreen.Exercise } } as ActiveScreen.Exercise
        assertEquals("resume reopens the same lesson", 303, resumed.lessonId)
        assertEquals("resume restarts the lesson at index zero", 0, resumed.challengeIndex)

        // Leaving clears any pending ticket; the next launch starts clean on the map.
        second.exitExercise()
        val third = newViewModel()
        assertTrue("a consumed ticket must not resurrect anything", third.activeScreen.value is ActiveScreen.LessonMap)
    }

    @Test
    fun `a finished checkpoint clears its resume ticket and never reopens`() = runTest {
        seedRealLesson(304)
        val first = newViewModel()
        first.userProgress.first { it?.soundEnabled == false }
        first.startCheckpoint("A1")
        val started = awaitReal {
            first.activeScreen.first { it is ActiveScreen.Exercise }
        } as ActiveScreen.Exercise
        assertEquals(2, started.totalChallenges)

        repeat(started.totalChallenges) {
            val screen = awaitReal {
                first.activeScreen.first { it is ActiveScreen.Exercise }
            } as ActiveScreen.Exercise
            val correct = screen.currentChallenge.options.first { it.correct }
            first.selectOption(correct.id)
            first.checkAnswer()
            awaitReal {
                first.activeScreen.first { (it as? ActiveScreen.Exercise)?.feedback != null }
            }
            first.nextChallengeOrFinish()
        }

        val result = first.activeScreen.value
        assertTrue("checkpoint should end on its result screen: $result", result is ActiveScreen.CheckpointResult)
        assertEquals(2, (result as ActiveScreen.CheckpointResult).correct)
        assertNull("a finished checkpoint must clear its resume ticket", ResumeSessionStore(app).read())

        val nextLaunch = newViewModel()
        nextLaunch.resumePendingSession()
        assertTrue(
            "a finished checkpoint must not reopen on the next launch",
            nextLaunch.activeScreen.value is ActiveScreen.LessonMap,
        )
    }

    @Test
    fun `a later-band checkpoint resumes after cold-start data loads`() = runTest {
        seedRealLesson(305, unitId = 18, unitTitle = "Unit 2: A2")
        repository.saveCheckpointScore("guest_local", 1, "A1", 9, 10)
        ResumeSessionStore(app).save(ResumeSessionStore.KIND_CHECKPOINT, "A2")

        // Fresh ViewModel with nothing loaded yet: the resume must wait for the
        // profile and the star row instead of checking before they arrive.
        val resumed = newViewModel()
        resumed.resumePendingSession()

        val screen = awaitReal {
            resumed.activeScreen.first { it is ActiveScreen.Exercise }
        } as ActiveScreen.Exercise
        assertEquals(-1, screen.lessonId)
        assertEquals(2, screen.totalChallenges)
    }

    @Test
    fun `a checkpoint ticket for an unknown band is refused and stays on the map`() = runTest {
        seedRealLesson(306)
        ResumeSessionStore(app).save(ResumeSessionStore.KIND_CHECKPOINT, "N5")
        val vm = newViewModel()
        vm.resumePendingSession()

        awaitReal {
            while (ResumeSessionStore(app).read() != null) delay(10)
        }
        assertTrue(
            "an N5 ticket on the Spanish course must be refused",
            vm.activeScreen.value is ActiveScreen.LessonMap,
        )
    }

    @Test
    fun `a repeated resume call on the same ViewModel does not restart a live lesson`() = runTest {
        seedRealLesson(307)
        val vm = newViewModel()
        vm.userProgress.first { it?.soundEnabled == false }
        vm.startLesson(307)
        val started = awaitReal {
            vm.activeScreen.first { it is ActiveScreen.Exercise }
        } as ActiveScreen.Exercise
        val option = started.currentChallenge.options.first { it.correct }
        vm.selectOption(option.id)
        vm.checkAnswer()
        awaitReal {
            vm.activeScreen.first { (it as? ActiveScreen.Exercise)?.feedback != null }
        }
        vm.nextChallengeOrFinish()
        val atSecond = vm.activeScreen.value as ActiveScreen.Exercise
        assertEquals(1, atSecond.challengeIndex)

        // A recreated composition calls resumePendingSession again on the same ViewModel.
        vm.resumePendingSession()
        awaitReal { delay(150) }

        val after = vm.activeScreen.value as? ActiveScreen.Exercise
        assertTrue("the live lesson must still be on screen: ${vm.activeScreen.value}", after != null)
        assertEquals(1, after!!.challengeIndex)
        assertEquals(atSecond.currentChallenge.challenge.id, after.currentChallenge.challenge.id)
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

    private suspend fun seedRealLesson(
        id: Int,
        unitId: Int = 10,
        unitTitle: String = "Unit 1: A1",
    ) {
        db.seedOneLessonCorpus(
            course = CourseEntity(id = 1, title = "Spanish", imageSrc = "ES"),
            unit = UnitEntity(id = unitId, courseId = 1, title = unitTitle, description = "", orderIndex = 0),
            lesson = LessonEntity(id = id, unitId = unitId, title = "Resumable lesson", orderIndex = 0),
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
