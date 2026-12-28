package com.openlingo.app

import androidx.lifecycle.viewModelScope
import androidx.test.core.app.ApplicationProvider
import com.openlingo.app.data.local.OpenLingoDatabase
import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.curriculum.JapaneseN2VocabData
import com.openlingo.app.data.local.curriculum.JapaneseN3ExtensionVocabData
import com.openlingo.app.data.local.curriculum.JapaneseN3GrowthVocabData
import com.openlingo.app.data.local.curriculum.JapaneseN3VocabData
import com.openlingo.app.data.local.curriculum.SpanishB2ExtensionVocabData
import com.openlingo.app.data.local.curriculum.SpanishB2StretchVocabData
import com.openlingo.app.data.local.curriculum.SpanishB2VocabData
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.data.repository.AnswerResult
import com.openlingo.app.data.repository.ChallengeWithOptions
import com.openlingo.app.data.repository.LocalProgressRepository
import com.openlingo.app.ui.ActiveScreen
import com.openlingo.app.ui.MainViewModel
import com.openlingo.app.ui.MatchPairs
import com.openlingo.app.ui.SessionLogic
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
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * The app without its `onCreate` seeding and without its alarms: every test here
 * owns the corpus it runs against, and a background seed would race the one the
 * test writes.
 */
class PlacementTestApplication : OpenLingoApplication() {
    override fun onCreate() {
        // Deliberately nothing.
    }
}

/**
 * The placement run's own invariants, driven through the real ViewModel over the
 * real Room database.
 *
 * Four defects lived in this flow, all of them invisible to the answer checks:
 *
 * 1. The score fast-forward was course-blind, so a Japanese run wrote Spanish
 *    unit ids — unlocking nothing for the learner and completing 49 Spanish
 *    challenges.
 * 2. A match-pairs board grades itself when its last pair clears, and it
 *    submitted that answer without running the checkpoint tally, so every board
 *    in a placement run scored zero.
 * 3. `exitExercise` left the checkpoint flag set, so the next ordinary lesson
 *    ended in the checkpoint branch and its CONTINUE granted a placement unlock
 *    for a test that was never finished.
 * 4. That same board submitted its answer outside practice, so placement paid it
 *    10 XP, advanced the daily quest and completed the challenge — for one
 *    exercise type only.
 */
@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = PlacementTestApplication::class)
class PlacementFlowTest {

    private lateinit var app: OpenLingoApplication
    private lateinit var db: OpenLingoDatabase
    private lateinit var repository: LocalProgressRepository
    private lateinit var viewModel: MainViewModel
    private val extraViewModels = mutableListOf<MainViewModel>()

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
        extraViewModels.forEach { it.viewModelScope.cancel() }
        extraViewModels.clear()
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


    // ------------------------------------------------------------------ finding 1

    @Test
    fun `a japanese placement run unlocks japanese units and no spanish ones`() = runTest {
        switchTo(courseId = 2)
        val spanishChallenges = challengeIdsOf(courseId = 1)

        startPlacement()
        viewModel.applyPlacementScore(correct = 20, total = 25) // 80%: the N4 tier
        viewModel.activeScreen.first { it is ActiveScreen.LessonMap }

        val coreN5Lessons = (20..27)
            .flatMap { repository.getLessonsForUnit(it).first() }
            .filterNot {
                it.title.startsWith("Vocabulary:") ||
                    it.title.startsWith("Reading:") ||
                    it.title.startsWith("Grammar:")
            }
            .map { it.id }
            .toSet()
        val n5Challenges = repository.getChallengesForUnits((20..27).toList())
            .filter { it.challenge.lessonId in coreN5Lessons }
            .map { it.challenge.id }
            .toSet()
        awaitCompleted(n5Challenges)
        val completed = repository.getCompletedChallengeIds().first().toSet()
        assertEquals("the N4 tier must complete all core N5 challenges", n5Challenges, completed)
        assertTrue(
            "a japanese run completed spanish challenges: ${completed intersect spanishChallenges}",
            (completed intersect spanishChallenges).isEmpty(),
        )

        // The partial tier is course-correct too: mid-N5 completes 20-23 only.
        repository.resetAllProgress()
        repository.setSoundEnabled(false)
        repository.setHapticsEnabled(false)
        switchTo(courseId = 2)

        startPlacement()
        viewModel.applyPlacementScore(correct = 13, total = 25) // 52%: mid-N5
        viewModel.activeScreen.first { it is ActiveScreen.LessonMap }

        val coreMidN5Lessons = (20..23)
            .flatMap { repository.getLessonsForUnit(it).first() }
            .filterNot {
                it.title.startsWith("Vocabulary:") ||
                    it.title.startsWith("Reading:") ||
                    it.title.startsWith("Grammar:")
            }
            .map { it.id }
            .toSet()
        val midN5Challenges = repository.getChallengesForUnits((20..23).toList())
            .filter { it.challenge.lessonId in coreMidN5Lessons }
            .map { it.challenge.id }
            .toSet()
        awaitCompleted(midN5Challenges)
        assertEquals(
            "the mid-N5 tier must complete core units 20-23",
            midN5Challenges,
            repository.getCompletedChallengeIds().first().toSet(),
        )

        // A fast-forward whose units match nothing must fail loudly: a silent no-op
        // would look like a successful unlock and leave the learner where they were.
        val staleUnit = runCatching { repository.completeChallengesUpToUnit(listOf(9999)) }.exceptionOrNull()
        assertTrue("a fast-forward over a stale unit must throw, was $staleUnit", staleUnit is IllegalStateException)
        val noUnits = runCatching { repository.completeChallengesUpToUnit(emptyList()) }.exceptionOrNull()
        assertTrue("a fast-forward with no units must throw, was $noUnits", noUnits is IllegalStateException)
    }

    // ------------------------------------------------------------------ finding 2

    @Test
    fun `a completed match-pairs board scores in a placement run`() = runTest {
        seedOneMatchPairsBoard()
        switchTo(courseId = 2)

        val exercise = startPlacement()
        assertEquals(ChallengeType.MATCH_PAIRS, exercise.currentChallenge.challenge.type)
        clearBoard(exercise)
        awaitAnswerLanded()

        viewModel.nextChallengeOrFinish()
        val result = viewModel.activeScreen.first { it is ActiveScreen.CheckpointResult }
            as ActiveScreen.CheckpointResult

        assertEquals("the board's answer did not count", 1, result.correct)
        assertEquals(1, result.total)
    }

    // ------------------------------------------------------------------ finding 3

    @Test
    fun `an abandoned placement run cannot turn the next lesson into a checkpoint`() = runTest {
        switchTo(courseId = 2)

        // (1) Leave a checkpoint with the X, then take an ordinary lesson.
        viewModel.startCheckpoint("N5")
        viewModel.activeScreen.first { it is ActiveScreen.Exercise }
        viewModel.exitExercise()
        viewModel.startLesson(lessonId = 401)
        viewModel.activeScreen.first { (it as? ActiveScreen.Exercise)?.lessonId == 401 }
        driveToTheEnd()
        val afterAbandon = viewModel.activeScreen.first { it !is ActiveScreen.Exercise }
        assertTrue(
            "a lesson after an abandoned checkpoint ended as $afterAbandon",
            afterAbandon is ActiveScreen.LessonComplete,
        )

        // (2) Starting a lesson directly clears the checkpoint state too.
        viewModel.startCheckpoint("N5")
        viewModel.activeScreen.first { it is ActiveScreen.Exercise }
        viewModel.startLesson(lessonId = 402)
        // The checkpoint screen may already be showing; wait for the lesson's own.
        viewModel.activeScreen.first { (it as? ActiveScreen.Exercise)?.lessonId == 402 }
        driveToTheEnd()
        val afterDirectStart = viewModel.activeScreen.first { it !is ActiveScreen.Exercise }
        assertTrue(
            "a lesson started inside a checkpoint ended as $afterDirectStart",
            afterDirectStart is ActiveScreen.LessonComplete,
        )

        // (3) A practice session started after a checkpoint is not scored as one.
        repository.queueMistakes(listOf(62029))
        viewModel.startCheckpoint("N5")
        viewModel.activeScreen.first { it is ActiveScreen.Exercise }
        viewModel.startMistakePractice()
        // As above: the practice launch lands after the checkpoint screen.
        viewModel.activeScreen.first { (it as? ActiveScreen.Exercise)?.currentChallenge?.challenge?.id == 62029 }
        driveToTheEnd()
        val afterPractice = viewModel.activeScreen.first { it !is ActiveScreen.Exercise }
        assertEquals(
            "a practice session ended as a checkpoint",
            ActiveScreen.LessonMap,
            afterPractice,
        )
    }

    // ------------------------------------------------------------------ finding 4

    @Test
    fun `a placement answer is practice and pays nothing`() = runTest {
        seedOneMatchPairsBoard()
        switchTo(courseId = 2)

        val exercise = startPlacement()
        val boardId = exercise.currentChallenge.challenge.id
        clearBoard(exercise)
        awaitAnswerLanded()

        assertEquals("placement paid xp", 0, repository.getUserProgressDirect()!!.points)
        assertEquals("placement advanced the daily quest", 0, repository.getTodayXp().first())
        assertTrue(
            "placement completed the challenge",
            repository.getCompletedChallengeIds().first().isEmpty(),
        )

        // Control: the same answer outside a placement run does write all three, so
        // the reads above are looking at a path that really does record answers.
        val earned = repository.submitAnswer(boardId, isCorrect = true, isPractice = false)
        assertTrue("the control answer was not graded correct", earned is AnswerResult.Correct)
        assertEquals(
            LocalProgressRepository.POINTS_PER_CHALLENGE,
            repository.getUserProgressDirect()!!.points,
        )
    }

    // -------------------------------------------------------------------- the ramp

    @Test
    fun `the spanish placement run ramps from A1 to B1`() = runTest {
        startPlacement()
        val bands = driveRecordingBands(bandOfChallenge(courseId = 1))
        assertEquals(
            "the Spanish run must ramp 12 A1 + 8 A2 + 5 B1, was $bands",
            List(12) { "A1" } + List(8) { "A2" } + List(5) { "B1" },
            bands,
        )
    }

    @Test
    fun `the japanese placement run ramps from N5 to N4`() = runTest {
        switchTo(courseId = 2)
        startPlacement()
        val bands = driveRecordingBands(bandOfChallenge(courseId = 2))
        assertEquals(
            "the Japanese run must ramp 14 N5 + 11 N4, was $bands",
            List(14) { "N5" } + List(11) { "N4" },
            bands,
        )
    }

    @Test
    fun `a learner correct only on the beginner band starts from zero`() = runTest {
        // The ramp puts 12 A1 challenges in the 25-challenge run; a learner who
        // answers only those scores 12/25 = 48%, under the 50% partial tier.
        startPlacement()
        viewModel.applyPlacementScore(correct = 12, total = 25)
        viewModel.activeScreen.first { it is ActiveScreen.LessonMap }
        val completed = repository.getCompletedChallengeIds().first()
        assertTrue("a 48% placement run must fast-forward nothing, completed $completed", completed.isEmpty())
    }

    @Test
    fun `a perfect spanish placement run fast-forwards the B1 unlock`() = runTest {
        val coreA1A2Lessons = listOf(10, 11, 12, 13, 14, 15, 16, 17, 18, 19)
            .flatMap { repository.getLessonsForUnit(it).first() }
            .filterNot {
                it.title.startsWith("Vocabulary:") ||
                    it.title.startsWith("Reading:") ||
                    it.title.startsWith("Grammar:")
            }
            .map { it.id }
            .toSet()
        val expectedChallenges = repository.getChallengesForUnits((10..19).toList())
            .filter { it.challenge.lessonId in coreA1A2Lessons }
            .map { it.challenge.id }.toSet()
        startPlacement()
        viewModel.applyPlacementScore(correct = 25, total = 25)
        viewModel.activeScreen.first { it is ActiveScreen.LessonMap }
        awaitCompleted(expectedChallenges)
        val completed = repository.getCompletedChallengeIds().first().toSet()
        assertEquals("a perfect run must complete all core A1+A2 challenges", expectedChallenges, completed intersect expectedChallenges)
    }

    // --------------------------------------------- findings 7, 8, 13 (tiers/guard)

    @Test
    fun `a placement tier is the one the unlock grants, not a flat pass mark`() {
        // 79% is the partial tier, not the advanced tier the old >=70 screen implied.
        assertEquals("mid-A1", viewModel.placementOutcome(1, 79, 100).label)
        assertEquals("A2", viewModel.placementOutcome(1, 80, 100).label)
        assertEquals("A2", viewModel.placementOutcome(1, 89, 100).label)
        assertEquals("B1", viewModel.placementOutcome(1, 90, 100).label)
        assertEquals("mid-A1", viewModel.placementOutcome(1, 50, 100).label)
        assertEquals("A1", viewModel.placementOutcome(1, 49, 100).label)
        assertTrue(viewModel.placementOutcome(1, 50, 100).passed)
        assertFalse(viewModel.placementOutcome(1, 49, 100).passed)
        assertEquals("mid-N5", viewModel.placementOutcome(2, 79, 100).label)
        assertEquals("N4", viewModel.placementOutcome(2, 80, 100).label)
        assertEquals("N5", viewModel.placementOutcome(2, 49, 100).label)
        // The units are the ones the unlock fast-forwards: B1 completes A1+A2
        // (10-19), A2 completes A1 (10-17), the partial tier half of A1, a miss nothing.
        assertEquals((10..19).toList(), viewModel.placementOutcome(1, 90, 100).units)
        assertEquals((10..17).toList(), viewModel.placementOutcome(1, 80, 100).units)
        assertEquals(listOf(10, 11, 12, 13), viewModel.placementOutcome(1, 50, 100).units)
        assertTrue(viewModel.placementOutcome(1, 49, 100).units.isEmpty())
        // Latin American Spanish mirrors the same tiers with its own unit ids.
        assertEquals("B1", viewModel.placementOutcome(3, 90, 100).label)
        assertEquals((1010..1019).toList(), viewModel.placementOutcome(3, 90, 100).units)
        assertEquals("A2", viewModel.placementOutcome(3, 80, 100).label)
        assertEquals((1010..1017).toList(), viewModel.placementOutcome(3, 80, 100).units)
        assertEquals(listOf(1010, 1011, 1012, 1013), viewModel.placementOutcome(3, 50, 100).units)
        assertEquals("A1", viewModel.placementOutcome(3, 49, 100).label)
        // An unknown course fails closed instead of borrowing Spanish levels.
        val unknown = runCatching { viewModel.placementOutcome(4, 80, 100) }.exceptionOrNull()
        assertTrue("an unknown course must fail closed, was $unknown", unknown is IllegalStateException)
    }

    @Test
    fun `the placement result screen names the tier the unlock grants`() = runTest {
        seedSelectChallenges(4)
        switchTo(courseId = 2)
        startPlacement()
        // 3 of 4 correct = 75%: the partial tier, not the N4 tier the old >=70
        // pass mark would have implied.
        answerRun(correct = 3, wrong = 1)
        val result = viewModel.activeScreen.first { it is ActiveScreen.CheckpointResult }
            as ActiveScreen.CheckpointResult
        assertEquals(3, result.correct)
        assertEquals(4, result.total)
        assertTrue("a 75% placement must be a pass into the partial tier", result.passed)
        assertEquals("mid-N5", result.tierLabel)

        // The tier the screen named is the one the unlock lands: mid-N5 is 20-23.
        viewModel.closeCheckpointResult()
        viewModel.activeScreen.first { it is ActiveScreen.LessonMap }
        val expected = repository.getChallengesForUnits((20..23).toList()).map { it.challenge.id }.toSet()
        awaitCompleted(expected)
        assertEquals(
            expected,
            repository.getCompletedChallengeIds().first().toSet(),
        )
    }

    @Test
    fun `a placement run with an empty pool says so and stays off the exercise screen`() = runTest {
        // A course with units but no challenges: the sampler has nothing to draw.
        seedSelectChallenges(0)
        switchTo(courseId = 2)
        viewModel.startPlacementTest()
        // The failure surfaces as a message, not a crash and not a dead button.
        val message = withContext(Dispatchers.IO) {
            withTimeout(5_000) { viewModel.placementError.first { it != null } }
        }
        assertTrue("no message was shown for an empty placement pool", message.orEmpty().isNotEmpty())
        assertTrue(
            "an empty pool must not open the exercise screen: ${viewModel.activeScreen.value}",
            viewModel.activeScreen.value is ActiveScreen.LessonMap,
        )
    }

    @Test
    fun `a placement start with no profile fails closed`() = runTest {
        // A fresh ViewModel has not collected userProgress yet, so the active
        // course is unknown. The old `?: 1` would have drawn the Spanish pool.
        val fresh = MainViewModel(app).also { extraViewModels.add(it) }
        assertNull(fresh.userProgress.value)
        fresh.startPlacementTest()
        assertTrue(
            "an unknown course must report why it did not start",
            fresh.placementError.value != null,
        )
        assertTrue(
            "an unknown course must not open an exercise: ${fresh.activeScreen.value}",
            fresh.activeScreen.value is ActiveScreen.LessonMap,
        )
    }

    // -------------------------------------------------- finding 10 (wrong pair)

    @Test
    fun `a wrong match-pairs pair is scored as a miss`() = runTest {
        seedOneMatchPairsBoard()
        switchTo(courseId = 2)
        val exercise = startPlacement()
        val boardId = exercise.currentChallenge.challenge.id
        val pairs = MatchPairs.pairings(exercise.currentChallenge.options)
        // Two tiles from different pairs.
        viewModel.selectPairTile(pairs[0].first)
        viewModel.selectPairTile(pairs[1].first)
        awaitAnswerLanded()

        // Clearing the board afterwards does not un-miss it, and placement writes
        // neither exercise_type_stats nor mistakes.
        val stats = repository.getExerciseTypeStats().first()
        assertTrue("placement must not pollute exercise_type_stats, got $stats", stats.isEmpty())

        clearBoard(exercise)
        awaitAnswerLanded()
        viewModel.nextChallengeOrFinish()
        val result = viewModel.activeScreen.first { it is ActiveScreen.CheckpointResult }
            as ActiveScreen.CheckpointResult
        assertEquals(0, result.correct)
        assertEquals(1, result.total)
        delay(100)
        assertTrue(
            "placement must not queue higher-band misses into mistakes",
            repository.getMistakeChallenges(2).none { it.challenge.id == boardId },
        )
    }

    // ----------------------------------------- finding 14 (orphan checkpoint row)

    @Test
    fun `a placement run writes no checkpoint row`() = runTest {
        switchTo(courseId = 2)
        startPlacement()
        driveToTheEnd()
        viewModel.activeScreen.first { it is ActiveScreen.CheckpointResult }
        assertTrue(
            "a placement run persisted a 'Placement' checkpoint row",
            checkpointRows().none { it.level == "Placement" },
        )

        // Control: a real level checkpoint still persists its score.
        viewModel.startCheckpoint("N5")
        viewModel.activeScreen.first { it is ActiveScreen.Exercise }
        driveToTheEnd()
        viewModel.activeScreen.first { it is ActiveScreen.CheckpointResult }
        val persisted = withContext(Dispatchers.IO) {
            withTimeout(5_000) {
                while (checkpointRows().size < 2) delay(10)
                checkpointRows().map { it.level }
            }
        }
        assertEquals(listOf("N5", "N5"), persisted)
    }

    @Test
    fun `checkpoint band unit map covers extension units`() {
        val b2 = (SpanishB2VocabData.spanishB2Units + SpanishB2ExtensionVocabData.spanishB2ExtensionUnits + SpanishB2StretchVocabData.spanishB2StretchUnits)
            .map { it.unit.id }.toSet()
        assertEquals(b2, SessionLogic.getUnitIdsForLevel(1, "B2").toSet())
        assertEquals(b2.map { it + 1000 }.toSet(), SessionLogic.getUnitIdsForLevel(3, "B2").toSet())
        val n3 = (JapaneseN3VocabData.japaneseN3Units + JapaneseN3ExtensionVocabData.japaneseN3ExtensionUnits + JapaneseN3GrowthVocabData.japaneseN3GrowthUnits)
            .map { it.unit.id }.toSet()
        assertEquals(n3, SessionLogic.getUnitIdsForLevel(2, "N3").toSet())
        assertEquals(JapaneseN2VocabData.japaneseN2Units.map { it.unit.id }.toSet(), SessionLogic.getUnitIdsForLevel(2, "N2").toSet())
    }

    @Test
    fun `applying the same placement score twice awards zero skip-ahead XP`() = runTest {
        startPlacement()
        val beforePoints = repository.getUserProgressDirect()?.points ?: 0

        viewModel.applyPlacementScore(correct = 25, total = 25)
        viewModel.applyPlacementScore(correct = 25, total = 25)

        viewModel.activeScreen.first { it is ActiveScreen.LessonMap }
        withContext(Dispatchers.IO) { delay(200) }
        assertEquals(beforePoints, repository.getUserProgressDirect()?.points)
    }

    // --------------------------------------------------------------------- helpers

    /** Placement writes asynchronously now that the screen leaves synchronously. */
    private suspend fun awaitCompleted(expected: Set<Int>) = withContext(Dispatchers.IO) {
        withTimeout(5_000) {
            while (!repository.getCompletedChallengeIds().first().containsAll(expected)) delay(10)
        }
    }

    private suspend fun switchTo(courseId: Int) {
        repository.switchCourse(courseId)
        viewModel.userProgress.first { it?.activeCourseId == courseId }
    }

    private suspend fun challengeIdsOf(courseId: Int): Set<Int> {
        val unitIds = repository.getUnitsWithLessonsForCourse(courseId).first().map { it.unit.id }
        return repository.getChallengesForUnits(unitIds).map { it.challenge.id }.toSet()
    }

    private suspend fun startPlacement(): ActiveScreen.Exercise {
        viewModel.startPlacementTest()
        return viewModel.activeScreen.first { it is ActiveScreen.Exercise } as ActiveScreen.Exercise
    }

    /** Taps every pair of the board the exercise is showing. */
    private fun clearBoard(exercise: ActiveScreen.Exercise) {
        MatchPairs.pairings(exercise.currentChallenge.options).forEach { (first, second) ->
            viewModel.selectPairTile(first)
            viewModel.selectPairTile(second)
        }
    }

    /**
     * Answers every challenge of the running session correctly, waiting for each
     * answer before advancing, and stops when the session ends.
     *
     * [onChallengeShown] runs once per challenge as it appears — the band recorder
     * uses it, so both drivers are one loop rather than two copies that must agree.
     *
     * The session's last answer ends it asynchronously (lesson complete,
     * checkpoint result or the practice tab), so the loop waits for that screen
     * rather than spinning on the challenge it just answered.
     */
    private suspend fun driveToTheEnd(onChallengeShown: suspend (ActiveScreen.Exercise) -> Unit = {}) {
        var answered = 0
        while (true) {
            val screen = viewModel.activeScreen.value as? ActiveScreen.Exercise ?: return
            onChallengeShown(screen)
            answerCurrentCorrectly()
            viewModel.nextChallengeOrFinish()
            check(++answered < 200) { "the session did not end after $answered answers" }
            val next = viewModel.activeScreen.value
            if (next is ActiveScreen.Exercise && next.challengeIndex == screen.challengeIndex) {
                viewModel.activeScreen.first { it !is ActiveScreen.Exercise }
                return
            }
        }
    }

    private suspend fun answerCurrentCorrectly() {
        val exercise = viewModel.activeScreen.value as ActiveScreen.Exercise
        val challenge = exercise.currentChallenge.challenge
        val options = exercise.currentChallenge.options
        when (challenge.type) {
            ChallengeType.WORD_BANK -> options.filter { it.correct }.sortedBy { it.id }
                .forEach { viewModel.selectWordTile(it.id) }
            ChallengeType.FILL_BLANK -> viewModel.updateTypedAnswer(options.first { it.correct }.text)
            ChallengeType.MATCH_PAIRS -> {
                clearBoard(exercise)
                // The board submits its own answer in the ViewModel's scope; wait for
                // that write so no test ends, or advances, with it still in flight.
                awaitAnswerLanded()
            }
            else -> viewModel.selectOption(options.first { it.correct }.id)
        }
        if (challenge.type != ChallengeType.MATCH_PAIRS) {
            viewModel.checkAnswer()
            // The graded screen is what enables CONTINUE, so the drive waits for it
            // exactly as a learner would.
            viewModel.activeScreen.first { (it as? ActiveScreen.Exercise)?.feedback != null }
        }
    }

    /**
     * Waits for the answer's write path to land. `submitAnswer` records the
     * per-type stats row before any completion or XP write, so observing that row
     * and then giving the IO pool a moment is what lets the assertions above mean
     * something: the writes placement must not make would follow it.
     *
     * Runs on IO so the timeout and the grace are real time, not the test's
     * virtual clock — the writes being awaited are on the IO pool either way.
     */
    private suspend fun awaitAnswerLanded() = withContext(Dispatchers.IO) {
        withTimeout(5_000) {
            viewModel.activeScreen.first { screen ->
                val ex = screen as? ActiveScreen.Exercise
                ex != null && (ex.feedback != null || ex.pairMissCharged)
            }
        }
        delay(150)
    }

    /**
     * A corpus of exactly one match-pairs board on the Japanese course. The
     * placement sampler takes 25 of the course's challenges, so a corpus of one
     * challenge is what makes a placement session deterministic.
     */
    private suspend fun seedOneMatchPairsBoard() =
        db.seedOneLessonCorpus(
            course = CourseEntity(id = 2, title = "Japanese", imageSrc = "🇯🇵"),
            unit = UnitEntity(id = 20, courseId = 2, title = "Unit 1: N5", description = "", orderIndex = 0),
            lesson = LessonEntity(id = 401, unitId = 20, title = "Lesson: passive and causative", orderIndex = 0),
            challenges = listOf(
                ChallengeEntity(
                    id = 62029,
                    lessonId = 401,
                    type = ChallengeType.MATCH_PAIRS,
                    question = "Match the passive with the causative of the same verb",
                    orderIndex = 0,
                ),
            ),
            options = listOf(
                "休まれる" to 6300581,
                "休ませる" to 6300582,
                "待たれる" to 6300583,
                "待たせる" to 6300584,
                "飲まれる" to 6300585,
                "飲ませる" to 6300586,
                "書かれる" to 6300587,
                "書かせる" to 6300588,
            ).map { (text, id) ->
                ChallengeOptionEntity(id = id, challengeId = 62029, text = text, correct = true)
            },
            repository = repository,
        )

    /**
     * Maps a challenge to the band its unit belongs to, using the same level→unit
     * map the placement sampler draws from.
     */
    private suspend fun bandOfChallenge(courseId: Int): (ChallengeWithOptions) -> String {
        val units = repository.getUnitsWithLessonsForCourse(courseId).first()
        val lessonToBand = units.flatMap { u ->
            u.lessons.map { it.id to bandForUnit(courseId, u.unit.id) }
        }.toMap()
        return { challenge -> lessonToBand[challenge.challenge.lessonId] ?: "?" }
    }

    private fun bandForUnit(courseId: Int, unitId: Int): String = when {
        courseId == 1 && unitId in 10..17 -> "A1"
        courseId == 1 && unitId in 18..19 -> "A2"
        courseId == 1 && unitId in 30..37 -> "B1"
        courseId == 2 && unitId in 20..27 -> "N5"
        courseId == 2 -> "N4"
        else -> "?"
    }

    /**
     * Answers every challenge of the running session correctly, recording the band
     * of each challenge as it is shown, and stops when the session ends.
     */
    private suspend fun driveRecordingBands(bandOf: (ChallengeWithOptions) -> String): List<String> {
        val bands = mutableListOf<String>()
        driveToTheEnd { screen -> bands.add(bandOf(screen.currentChallenge)) }
        return bands
    }

    /** A Japanese corpus of [count] SELECT challenges, one correct option each. */
    private suspend fun seedSelectChallenges(count: Int) {
        val challenges = (0 until count).map { i ->
            ChallengeEntity(
                id = 70000 + i,
                lessonId = 401,
                type = ChallengeType.SELECT,
                question = "Pick $i",
                orderIndex = i,
            )
        }
        db.seedOneLessonCorpus(
            course = CourseEntity(id = 2, title = "Japanese", imageSrc = "🇯🇵"),
            unit = UnitEntity(id = 20, courseId = 2, title = "Unit 1: N5", description = "", orderIndex = 0),
            lesson = LessonEntity(id = 401, unitId = 20, title = "Lesson: particles", orderIndex = 0),
            challenges = challenges,
            options = challenges.flatMap { challenge ->
                listOf(
                    ChallengeOptionEntity(
                        id = challenge.id * 10 + 1,
                        challengeId = challenge.id,
                        text = "right",
                        correct = true,
                    ),
                    ChallengeOptionEntity(
                        id = challenge.id * 10 + 2,
                        challengeId = challenge.id,
                        text = "wrong",
                        correct = false,
                    ),
                )
            },
            repository = repository,
        )
    }

    /**
     * Answers a running session: [correct] screens right, then [wrong] screens
     * wrong, advancing after each. Used where the score itself is the point.
     */
    private suspend fun answerRun(correct: Int, wrong: Int) {
        repeat(correct + wrong) { i ->
            val exercise = viewModel.activeScreen.value as? ActiveScreen.Exercise
                ?: error("the session ended early at answer $i")
            val options = exercise.currentChallenge.options
            viewModel.selectOption(
                if (i < correct) options.first { it.correct }.id else options.first { !it.correct }.id,
            )
            viewModel.checkAnswer()
            viewModel.activeScreen.first { (it as? ActiveScreen.Exercise)?.feedback != null }
            viewModel.nextChallengeOrFinish()
        }
    }

    /** Waits until the running board has recorded [correct] correct attempts. */
    private suspend fun awaitMatchPairsCorrect(correct: Int) = withContext(Dispatchers.IO) {
        withTimeout(5_000) {
            repository.getExerciseTypeStats().first { stats ->
                stats.any { it.type == ChallengeType.MATCH_PAIRS.rawValue && it.correct == correct }
            }
        }
        delay(100)
    }

    /** The checkpoint rows the guest has persisted. */
    private suspend fun checkpointRows() = withContext(Dispatchers.IO) {
        db.checkpointScoreDao().getAllScoresDirect(LocalProgressRepository.GUEST_USER_ID)
    }
}
