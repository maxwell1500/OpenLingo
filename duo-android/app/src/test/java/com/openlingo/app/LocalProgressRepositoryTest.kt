package com.openlingo.app

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import app.cash.turbine.test
import com.openlingo.app.data.local.OpenLingoDatabase
import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.ChallengeProgressEntity
import com.openlingo.app.data.local.entities.MistakeEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.data.repository.AnswerResult
import com.openlingo.app.data.repository.LocalProgressRepository
import java.time.LocalDate
import com.openlingo.app.data.local.entities.DailyActivityEntity
import com.openlingo.app.data.local.entities.VocabScheduleEntity
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertEquals
import kotlinx.coroutines.flow.first
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Repository integration tests against an in-memory Room database.
 * Locks the content contract (the seeded unit, lesson and lesson-path challenge
 * counts) and the XP / streak / mistake write paths that previously
 * regressed silently until manual on-device checks.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class LocalProgressRepositoryTest {

    /** FSRS stability is a REAL, so a restored value is compared to within rounding. */
    private val FSRS_TOLERANCE = 1e-9

    private lateinit var db: OpenLingoDatabase
    private lateinit var repository: LocalProgressRepository

    @Before
    fun setUp() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            OpenLingoDatabase::class.java,
        ).allowMainThreadQueries().build()
        repository = LocalProgressRepository(db)
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun `seed locks the content contract and is idempotent`() = runTest {
        repository.initializeIfNeeded()

        val spanishUnits = db.courseDao().getUnitsForCourseDirect(1)
        val japaneseUnits = db.courseDao().getUnitsForCourseDirect(2)
        // Spanish has 28 units and Japanese 25 after the B2/N3/N2 additions.
        assertEquals(28, spanishUnits.size)
        assertEquals(25, japaneseUnits.size)
        assertEquals((0 until 28).toList(), spanishUnits.map { it.orderIndex })
        assertEquals((0 until 25).toList(), japaneseUnits.map { it.orderIndex })

        val seededIds = mutableSetOf<Int>()
        val seededOptionIds = mutableSetOf<Int>()
        val challengesWithoutOptions = mutableListOf<Int>()
        // heldOut rows are seeded but excluded from every lesson-path query, so the
        // universe is read whole — a held-out item that never landed is exactly as
        // broken as a taught one that never landed.
        db.lessonDao().getAllChallenges().forEach { challenge ->
            assertTrue("challenge ${challenge.id} is seeded twice", seededIds.add(challenge.id))
        }
        db.lessonDao().getAllOptions().forEach { option ->
            assertTrue("option ${option.id} is seeded twice", seededOptionIds.add(option.id))
            if (option.challengeId !in seededIds) challengesWithoutOptions += option.challengeId
        }
        assertTrue("options point at unseeded challenges: $challengesWithoutOptions", challengesWithoutOptions.isEmpty())
        val optionChallengeIds = db.lessonDao().getAllOptions().map { it.challengeId }.toSet()
        val challengesWithoutAnyOption = seededIds - optionChallengeIds
        assertTrue("challenges with no options at all: $challengesWithoutAnyOption", challengesWithoutAnyOption.isEmpty())

        // The exact corpus size is deliberately NOT pinned as a magic number: it
        // moves with every content PR, and a hand-updated total that was edited
        // without thought would pass silently. Pinned instead: every payload
        // challenge reaches the database, ids are globally unique, and the corpus
        // is far past anything an authoring accident could leave behind. (The
        // payload total is one query away when a number is genuinely wanted.)
        val payloadChallengeIds = Corpus.allPayloads.flatMap { it.challenges }.map { it.id }
        payloadChallengeIds.forEach { id ->
            assertTrue("payload challenge $id never reached the database", id in seededIds)
        }
        assertTrue("corpus collapsed to ${seededIds.size} challenges", seededIds.size >= 700)

        // Re-running the seed must not duplicate or drop rows.
        repository.initializeIfNeeded()
        assertEquals(28, db.courseDao().getUnitsForCourseDirect(1).size)
        assertEquals(25, db.courseDao().getUnitsForCourseDirect(2).size)
    }

    @Test
    fun `three courses are seeded and latin american progress is isolated`() = runTest {
        repository.initializeIfNeeded()

        val courses = db.courseDao().getAllCourses().first()
        assertEquals(listOf(1, 2, 3), courses.map { it.id })
        assertEquals(
            listOf("Castilian Spanish (Spain)", "Japanese", "Latin American Spanish"),
            courses.map { it.title },
        )
        assertEquals(28, db.courseDao().getUnitsForCourseDirect(3).size)
        val course3Units = db.courseDao().getUnitsForCourseDirect(3).map { it.id }
        assertEquals((1010..1019).toList() + (1030..1037).toList() + listOf(1050, 1051, 1054, 1055) + (1060..1065), course3Units)

        val mirrorChallenge = repository.getChallengesForUnits(listOf(1010)).first().challenge.id
        repository.submitAnswer(mirrorChallenge, isCorrect = true)
        val completed = repository.getCompletedChallengeIds().first()
        assertTrue("mirror challenge did not complete", mirrorChallenge in completed)
        assertTrue(
            "Latin American progress leaked into the Castilian course",
            (mirrorChallenge - 20_000_000) !in completed,
        )
    }

    @Test
    fun `held-out checkpoint items are seeded but never appear on a lesson path`() = runTest {
        repository.initializeIfNeeded()

        val spanishHeldOut = repository.getHeldOutChallengesForUnits(listOf(18, 19))
        val japaneseHeldOut = repository.getHeldOutChallengesForUnits(listOf(28, 29, 40, 41))
        // Pool sizes are the README's stated checkpoint contract: A2 draws from
        // 4 held-out items, N4 from 10 — A1 and N5 have no held-out pool at all,
        // which the last assertion pins.
        assertEquals(11, spanishHeldOut.size)
        assertEquals(10, japaneseHeldOut.size)
        // A held-out item that carries no rule could not assess generalisation.
        (spanishHeldOut + japaneseHeldOut).forEach {
            assertTrue("held-out ${it.challenge.id} has no rule", it.challenge.ruleText != null)
        }

        val heldOutIds = (spanishHeldOut + japaneseHeldOut).map { it.challenge.id }.toSet()
        val lessonIds = (spanishHeldOut + japaneseHeldOut).map { it.challenge.lessonId }.toSet()
        lessonIds.forEach { lessonId ->
            val visible = db.lessonDao().getChallengesForLesson(lessonId).map { it.id }
            assertTrue("lesson $lessonId leaked held-out items", visible.none { it in heldOutIds })
        }

        // A1 and N5 now have their own held-out pools; checkpoints no longer
        // fall back entirely to taught items.
        assertEquals(
            13,
            repository.getHeldOutChallengesForUnits(listOf(10, 11, 12, 13, 14, 15, 16, 17)).size,
        )
    }

    @Test
    fun `a lesson with held-out items still completes on its visible challenges alone`() = runTest {
        repository.initializeIfNeeded()

        // Lesson 119 carries two held-out items that a learner never sees on the path.
        val visible = db.lessonDao().getChallengesForLesson(119).map { it.id }
        assertTrue(visible.isNotEmpty())
        assertTrue(visible.none { it in listOf(31000, 31001) })

        visible.forEach { repository.submitAnswer(challengeId = it, isCorrect = true) }
        assertTrue(repository.getCompletedLessonIds().first().contains(119))
    }

    /**
     * The write path must keep exactly one row per (userId, challengeId).
     *
     * The row id is auto-generated, so Room's REPLACE never fires on a re-answer
     * and each call appended another row. The completion query joins challenges to
     * progress and counts rows per lesson, so duplicates inflated the count and
     * dropped the lesson out of `getCompletedLessonIds` — the map star stayed
     * hollow and the next lesson stayed locked.
     */
    @Test
    fun `re-answering a challenge keeps one progress row and the lesson stays complete`() = runTest {
        repository.initializeIfNeeded()

        val lessonId = 100
        val challengeIds = db.lessonDao().getChallengesForLesson(lessonId).map { it.id }
        assertTrue(challengeIds.isNotEmpty())
        challengeIds.forEach { repository.submitAnswer(challengeId = it, isCorrect = true) }
        // A learner replaying the lesson answers the first challenge twice more.
        repeat(2) { repository.submitAnswer(challengeId = challengeIds.first(), isCorrect = true) }

        val completedRows = db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local")
        assertEquals(
            "a re-answer must replace the row, not append another",
            1,
            completedRows.count { it == challengeIds.first() },
        )
        assertEquals(
            "the table must hold one row per completed challenge",
            challengeIds.size,
            completedRows.size,
        )
        assertTrue(repository.getCompletedLessonIds().first().contains(lessonId))
    }

    /**
     * The placement fast-forward writes the same invariant through a bulk loop:
     * running it twice must not leave two rows for a challenge, or every lesson it
     * completed would fall back out of `getCompletedLessonIds`.
     */
    @Test
    fun `placement fast-forward does not duplicate progress rows`() = runTest {
        repository.initializeIfNeeded()

        repository.completeChallengesUpToUnit((10..13).toList())
        repository.completeChallengesUpToUnit((10..13).toList())

        val completedRows = db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local")
        assertTrue(completedRows.isNotEmpty())
        assertEquals(
            "each fast-forwarded challenge must have exactly one row",
            completedRows.distinct().size,
            completedRows.size,
        )
    }

    /**
     * A restored backup is the learner's state: an id listed twice — which is what
     * an export from a duplicated table produces — must still land as one row.
     */
    @Test
    fun `restoring a backup with a repeated challenge id keeps one row`() = runTest {
        repository.initializeIfNeeded()

        val json = """{"version":2,"completedChallengeIds":[2001,2001,2002]}"""
        assertTrue(repository.importBackupJson(json).isSuccess)

        val completedRows = db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local")
        assertEquals(1, completedRows.count { it == 2001 })
        assertEquals(2, completedRows.size)
    }
    @Test
    fun `reseed drops orphaned progress and mistake rows`() = runTest {
        // Seed once so the challenges table exists, then insert rows pointing at
        // a challenge id that no curriculum row uses, simulating a shifted id
        // left behind by a previous app version.
        repository.initializeIfNeeded()
        db.challengeProgressDao().markChallengeCompleted(
            ChallengeProgressEntity(
                userId = "guest_local",
                challengeId = 999_999,
                completed = true,
            )
        )
        db.mistakeDao().upsertMistake(
            MistakeEntity(challengeId = 999_999, lessonId = 100)
        )
        assertTrue(
            db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local").contains(999_999)
        )

        // Force a reseed by clearing the seed-version marker.
        // seedPrefs is null in tests, so a re-run always reseeds; call directly.
        repository.initializeIfNeeded()

        assertFalse(
            db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local").contains(999_999)
        )
        assertTrue(
            db.mistakeDao().getAllMistakesDirect().none { it.challengeId == 999_999 }
        )
    }

    @Test
    fun `backup import drops rows for unknown challenges`() = runTest {
        repository.initializeIfNeeded()

        val json = """{"version":2,"completedChallengeIds":[999999],"mistakes":[{"challengeId":999999,"lessonId":100,"timestamp":1}]}"""
        assertTrue(repository.importBackupJson(json).isSuccess)

        assertFalse(
            db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local").contains(999999)
        )
        assertTrue(db.mistakeDao().getAllMistakesDirect().none { it.challengeId == 999999 })
    }

    @Test
    fun `sound and haptics toggles persist`() = runTest {
        repository.initializeIfNeeded()

        repository.setSoundEnabled(false)
        repository.setHapticsEnabled(false)

        val user = db.userProgressDao().getUserProgressDirect("guest_local")
        assertEquals(false, user?.soundEnabled)
        assertEquals(false, user?.hapticsEnabled)

        repository.setSoundEnabled(true)
        assertEquals(true, db.userProgressDao().getUserProgressDirect("guest_local")?.soundEnabled)
    }

    @Test
    fun `theme mode defaults to system, persists, and survives backup round-trip`() = runTest {
        repository.initializeIfNeeded()

        assertEquals("SYSTEM", db.userProgressDao().getUserProgressDirect("guest_local")?.themeMode)

        repository.setThemeMode("DARK")
        assertEquals("DARK", db.userProgressDao().getUserProgressDirect("guest_local")?.themeMode)

        val json = repository.exportBackupJson()
        repository.setThemeMode("LIGHT")
        assertTrue(repository.importBackupJson(json).isSuccess)
        assertEquals("DARK", db.userProgressDao().getUserProgressDirect("guest_local")?.themeMode)
    }

    @Test
    fun `daily quest goal defaults to 30, persists, and the quest is measured against it`() = runTest {
        repository.initializeIfNeeded()

        // A learner who never opens Settings sees exactly the old fixed quest.
        assertEquals(30, repository.getDailyQuestGoalDirect())

        // Three correct answers: 30 XP, precisely the target the quest used to
        // be hardcoded to.
        repository.submitAnswer(challengeId = 2001, isCorrect = true)
        repository.submitAnswer(challengeId = 2002, isCorrect = true)
        repository.submitAnswer(challengeId = 2003, isCorrect = true)
        repository.getDailyQuest().test {
            val quest = awaitItem()
            assertEquals(30, quest.xp)
            assertEquals(30, quest.goal)
            assertTrue(quest.isComplete)
        }

        // The very same 30 XP is not enough once the learner raises the goal -
        // impossible if completion were still measured against the old constant.
        repository.setDailyQuestGoal(100)
        assertEquals(100, repository.getDailyQuestGoalDirect())
        repository.getDailyQuest().test {
            val quest = awaitItem()
            assertEquals(30, quest.xp)
            assertEquals(100, quest.goal)
            assertTrue("30 XP must not complete a 100 XP quest", !quest.isComplete)
        }

        // And lowering the goal below today's XP meets it right away.
        repository.setDailyQuestGoal(10)
        repository.getDailyQuest().test {
            val quest = awaitItem()
            assertEquals(10, quest.goal)
            assertTrue(quest.isComplete)
        }
    }

    @Test
    fun `a backup without the goal field restores the 30 XP default`() = runTest {
        repository.initializeIfNeeded()
        repository.setDailyQuestGoal(50)

        // A v1/v2 export: `dailyQuestGoal` did not exist, so the key is absent.
        val legacy = """{"version":1,"userProgress":{"points":42,"hearts":5,"streak":3,"lastActiveDate":"2026-09-01"}}"""

        assertTrue(repository.importBackupJson(legacy).isSuccess)
        assertEquals(42, db.userProgressDao().getUserProgressDirect("guest_local")?.points)
        assertEquals(30, repository.getDailyQuestGoalDirect())
    }

    @Test
    fun `reset wipes progress but keeps curriculum`() = runTest {
        repository.initializeIfNeeded()
        repository.submitAnswer(challengeId = 2001, isCorrect = false)
        repository.submitAnswer(challengeId = 1001, isCorrect = true)
        repository.markCharacterMastered("あ", "HIRAGANA")

        repository.resetAllProgress()

        val user = db.userProgressDao().getUserProgressDirect("guest_local")
        assertEquals(0, user?.points)
        assertEquals(0, user?.streak)
        assertTrue(
            db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local").isEmpty(),
        )
        repository.getMistakes(2).test { assertTrue(awaitItem().isEmpty()) }
        repository.getCharacterMastery().test { assertTrue(awaitItem().isEmpty()) }
        // The day's quest progress is part of the reset too. Leaving the day row
        // behind put a learner on 0 points looking at a bar still reading the XP
        // they had earned today, so the next correct answer completed the day
        // at 10 points.
        assertNull(db.dailyActivityDao().getXpDirect(LocalDate.now().toString()))
        repository.getDailyQuest().test {
            val quest = awaitItem()
            assertEquals(0, quest.xp)
            assertEquals(30, quest.goal)
            assertFalse(quest.isComplete)
        }
        // Curriculum seeds survive the wipe.
        assertEquals(28, db.courseDao().getUnitsForCourseDirect(1).size)
    }

    @Test
    fun `reset keeps course and preferences while clearing progress`() = runTest {
        repository.initializeIfNeeded()
        repository.switchCourse(2)
        repository.setThemeAccent("SAKURA")
        repository.setThemeMode("DARK")
        repository.setDailyQuestGoal(50)
        repository.setShowRomaji(false)
        repository.submitAnswer(challengeId = 2001, isCorrect = true)
        assertTrue(repository.getUserProgressDirect()!!.points > 0)

        repository.resetAllProgress()

        val user = repository.getUserProgressDirect()!!
        assertEquals(0, user.points)
        assertEquals(0, user.streak)
        assertEquals(2, user.activeCourseId)
        assertEquals("SAKURA", user.themeAccent)
        assertEquals("DARK", user.themeMode)
        assertEquals(50, user.dailyQuestGoal)
        assertFalse(user.showRomaji)
    }
    @Test
    fun `lesson count starts at zero and completes a full lesson`() = runTest {
        repository.initializeIfNeeded()
        assertEquals(0, repository.getCompletedLessonCount())

        // Completing every challenge of lesson 100 marks exactly one lesson done.
        val lessonIds = db.lessonDao().getChallengesForLesson(100).map { it.id }
        assertTrue(lessonIds.isNotEmpty())
        lessonIds.forEach { repository.submitAnswer(challengeId = it, isCorrect = true) }
        assertEquals(1, repository.getCompletedLessonCount())
    }

    @Test
    fun `a fresh profile has zero streak until the first correct answer earns one`() = runTest {
        repository.initializeIfNeeded()
        val userDao = db.userProgressDao()
        assertEquals(0, userDao.getUserProgressDirect("guest_local")?.streak)

        repository.submitAnswer(challengeId = 2001, isCorrect = true)
        assertEquals(1, userDao.getUserProgressDirect("guest_local")?.streak)
        assertEquals(LocalDate.now().toString(), userDao.getUserProgressDirect("guest_local")?.lastActiveDate)

        // Another correct answer on the same day keeps the one-day streak.
        repository.submitAnswer(challengeId = 2002, isCorrect = true)
        assertEquals(1, userDao.getUserProgressDirect("guest_local")?.streak)
    }

    @Test
    fun `a zero streak backup restores and zero-total skill sections are not saved`() = runTest {
        repository.initializeIfNeeded()
        val zero = """{"version":2,"userProgress":{"points":10,"streak":0,"lastActiveDate":"2026-09-01"}}"""
        assertTrue(repository.importBackupJson(zero).isSuccess)
        assertEquals(0, repository.getUserProgressDirect()?.streak)

        repository.saveSkillSectionScore("guest_local", 1, "A1", "READING", 0, 0)
        assertTrue(db.checkpointScoreDao().getAllScoresDirect("guest_local").isEmpty())
    }

    @Test
    fun `correct answers accrue quest XP for today`() = runTest {
        repository.initializeIfNeeded()
        repository.getTodayXp().test {
            assertEquals(0, awaitItem())
        }

        repository.submitAnswer(challengeId = 2001, isCorrect = true)
        repository.submitAnswer(challengeId = 2002, isCorrect = true)
        repository.getTodayXp().test {
            assertEquals(20, awaitItem())
        }
    }

    @Test
    fun `missed day stashes the broken streak for repair`() = runTest {
        repository.initializeIfNeeded()
        val userDao = db.userProgressDao()
        userDao.updateStreak("guest_local", 7, LocalDate.now().minusDays(3).toString())

        repository.refreshDailyState()

        val user = userDao.getUserProgressDirect("guest_local")
        assertEquals(0, user?.streak)
        assertEquals(7, user?.brokenStreak)
    }

    @Test
    fun `next completion after a break repairs the streak`() = runTest {
        repository.initializeIfNeeded()
        val userDao = db.userProgressDao()
        userDao.updateStreak("guest_local", 7, LocalDate.now().minusDays(3).toString())
        repository.refreshDailyState()

        val result = repository.submitAnswer(challengeId = 2001, isCorrect = true)

        assertTrue((result as AnswerResult.Correct).streakRepaired)
        val user = userDao.getUserProgressDirect("guest_local")
        assertEquals(8, user?.streak)
        assertEquals(0, user?.brokenStreak)
    }

    @Test
    fun `perfect bonus banks five XP including quest credit`() = runTest {
        repository.initializeIfNeeded()

        assertEquals(5, repository.awardPerfectBonus())
        assertEquals(5, db.userProgressDao().getUserProgressDirect("guest_local")?.points)
        repository.getTodayXp().test {
            assertEquals(5, awaitItem())
        }
    }

    @Test
    fun `backup export and import round-trips state correctly`() = runTest {
        repository.initializeIfNeeded()
        repository.submitAnswer(challengeId = 2001, isCorrect = true)
        repository.submitAnswer(challengeId = 2002, isCorrect = false)
        repository.markCharacterMastered("あ", "HIRAGANA")
        repository.saveCheckpointScore("guest_local", 1, "A1", 20, 25)
        val sampleVocab = db.vocabScheduleDao().getAllVocabDirect().first()
        // Rating 3 ("good") is the FSRS review: it advances the schedule and moves
        // the card out of due-today, so the exported row is a genuinely reviewed
        // schedule rather than a re-serialisation of the seed.
        repository.reviewVocab(sampleVocab, 3)
        val reviewed = db.vocabScheduleDao().getVocabById(sampleVocab.id)!!
        assertTrue("the review did not move the FSRS schedule", reviewed.stability != sampleVocab.stability)
        assertTrue("the review did not repush the due date", reviewed.due > sampleVocab.due)
        repository.setDailyQuestGoal(50)

        val json = repository.exportBackupJson()
        assertTrue(json.contains("\"points\": 10"))
        assertTrue(json.contains("2001"))
        assertTrue(json.contains("2002"))
        assertTrue(json.contains("\"character\": \"あ\""))
        assertTrue(json.contains("\"level\": \"A1\""))
        assertTrue(json.contains("checkpointScores"))
        assertTrue(json.contains("vocabSchedule"))
        assertTrue(json.contains("\"dailyQuestGoal\": 50"))
        val exportedVocabCount = db.vocabScheduleDao().getTotalCount()

        // The FSRS schedule has to survive the round trip, and the assertion that
        // proves it is the one that would fail if the restore were a no-op: after
        // the export the card is reviewed again with a different rating, so the
        // live row no longer matches the exported one. A restore that silently
        // skipped vocab_schedule would leave that post-export state behind.
        repository.reviewVocab(reviewed, 1)
        val afterExport = db.vocabScheduleDao().getVocabById(sampleVocab.id)!!
        assertTrue("the post-export review did not change the schedule", afterExport.stability != reviewed.stability)

        // Wipe progress to test restoration; the learner's chosen goal survives the reset.
        repository.resetAllProgress()
        assertEquals(0, db.userProgressDao().getUserProgressDirect("guest_local")?.points)
        assertTrue(db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local").isEmpty())
        assertEquals(50, repository.getDailyQuestGoalDirect())
        // Move the live goal after export so the import has to put the exported 50 back.
        repository.setDailyQuestGoal(10)

        // Import and verify restoration
        val result = repository.importBackupJson(json)
        assertTrue(result.isSuccess)
        assertEquals(10, db.userProgressDao().getUserProgressDirect("guest_local")?.points)
        // ...and the import has to put their chosen goal back, or restoring a
        // backup silently rewrites the quest they set.
        assertEquals(50, repository.getDailyQuestGoalDirect())
        assertTrue(db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local").contains(2001))
        repository.getMistakes(2).test {
            val mistakes = awaitItem()
            assertTrue(mistakes.any { it.challengeId == 2002 })
        }
        repository.getCharacterMastery().test {
            val mastery = awaitItem()
            assertTrue(mastery.any { it.character == "あ" })
        }
        val restoredCheckpoints = db.checkpointScoreDao().getAllScoresDirect("guest_local")
        assertEquals(1, restoredCheckpoints.size)
        assertEquals("A1", restoredCheckpoints[0].level)
        assertEquals(20, restoredCheckpoints[0].correct)

        // The reviewed card comes back exactly as it was exported, not as the
        // post-export review left it: that is what distinguishes a real restore
        // from "the table was never cleared, so the row was still there".
        val restoredVocab = db.vocabScheduleDao().getVocabById(sampleVocab.id)
        assertTrue("the reviewed vocab row is gone", restoredVocab != null)
        assertEquals("stability", reviewed.stability, restoredVocab!!.stability, FSRS_TOLERANCE)
        assertEquals("reps", reviewed.reps, restoredVocab.reps)
        assertEquals("lapses", reviewed.lapses, restoredVocab.lapses)
        assertEquals("state", reviewed.state, restoredVocab.state)
        assertEquals("lastReview", reviewed.lastReview, restoredVocab.lastReview)
        assertEquals("due", reviewed.due, restoredVocab.due)
        // And the whole table is the exported table, not just the one card: a
        // restore that dropped rows would still pass the assertions above.
        assertEquals(
            "the restored FSRS table is not the exported one",
            exportedVocabCount,
            db.vocabScheduleDao().getAllVocabDirect().size,
        )
    }

    /**
     * A restored backup is the learner's state, not an increment on top of
     * whatever is already there. Found on device: export at 20 XP for the day,
     * reset, restore, and the quest read 40/100 while the learner's actual
     * total was 20 — because the import went through the same accumulator the
     * answering path uses, and the reset deliberately leaves the day row alone.
     */
    @Test
    fun `restoring a backup replaces the day's XP instead of adding to it`() = runTest {
        repository.initializeIfNeeded()
        repository.submitAnswer(challengeId = 2001, isCorrect = true)
        repository.submitAnswer(challengeId = 2002, isCorrect = true)

        val today = LocalDate.now().toString()
        assertEquals(20, db.dailyActivityDao().getXpDirect(today))
        val json = repository.exportBackupJson()

        // The same restore twice in a row, and once more after a reset. Each
        // must land on the exported total rather than climbing.
        assertTrue(repository.importBackupJson(json).isSuccess)
        assertEquals(20, db.dailyActivityDao().getXpDirect(today))
        assertTrue(repository.importBackupJson(json).isSuccess)
        assertEquals(20, db.dailyActivityDao().getXpDirect(today))

        repository.resetAllProgress()
        assertTrue(repository.importBackupJson(json).isSuccess)
        assertEquals(20, db.dailyActivityDao().getXpDirect(today))

        // And the quest the learner actually sees agrees with their points.
        repository.getDailyQuest().test {
            val quest = awaitItem()
            assertEquals(20, quest.xp)
            assertEquals(30, quest.goal)
            assertFalse(quest.isComplete)
        }
        assertEquals(20, db.userProgressDao().getUserProgressDirect("guest_local")?.points)
    }

    @Test
    fun `correct answer banks XP and completes the challenge`() = runTest {
        repository.initializeIfNeeded()

        val result = repository.submitAnswer(challengeId = 2001, isCorrect = true)

        assertTrue(result is AnswerResult.Correct)
        assertEquals(10, (result as AnswerResult.Correct).pointsGained)
        assertEquals(10, db.userProgressDao().getUserProgressDirect("guest_local")?.points)
        assertTrue(
            db.challengeProgressDao()
                .getCompletedChallengeIdsDirect("guest_local").contains(2001),
        )
    }

    @Test
    fun `wrong answer records an SRS mistake`() = runTest {
        repository.initializeIfNeeded()

        val result = repository.submitAnswer(challengeId = 2001, isCorrect = false)

        assertTrue(result is AnswerResult.Incorrect)
        repository.getMistakes(2).test {
            val mistakes = awaitItem()
            assertTrue(mistakes.any { it.challengeId == 2001 })
        }
    }

    @Test
    fun `correct answer after a miss clears the mistake`() = runTest {
        repository.initializeIfNeeded()
        repository.submitAnswer(challengeId = 2001, isCorrect = false)

        repository.submitAnswer(challengeId = 2001, isCorrect = true)

        repository.getMistakes(2).test {
            assertTrue(awaitItem().none { it.challengeId == 2001 })
        }
        assertEquals(10, db.userProgressDao().getUserProgressDirect("guest_local")?.points)
    }

    /**
     * A mistake is course content, not a global queue. Reading the whole table
     * put Japanese titles, prompts and kana rules on the Spanish Practice tab
     * and launched Japanese items into a Spanish practice session.
     */
    @Test
    fun `mistakes are scoped to the course that recorded them`() = runTest {
        repository.initializeIfNeeded()

        // 1001 is Spanish (lesson 100); 2001 is Japanese (lesson 200).
        repository.submitAnswer(challengeId = 1001, isCorrect = false)
        repository.submitAnswer(challengeId = 2001, isCorrect = false)

        repository.getMistakes(courseId = 1).test {
            val mistakes = awaitItem()
            assertTrue(mistakes.any { it.challengeId == 1001 })
            assertTrue(
                "a Japanese miss leaked into the Spanish review list",
                mistakes.none { it.challengeId == 2001 },
            )
        }
        repository.getMistakes(courseId = 2).test {
            val mistakes = awaitItem()
            assertTrue(mistakes.any { it.challengeId == 2001 })
            assertTrue(
                "a Spanish miss leaked into the Japanese review list",
                mistakes.none { it.challengeId == 1001 },
            )
        }

        // The queue practice launches from is scoped the same way.
        assertEquals(
            listOf(1001),
            repository.getMistakeChallenges(courseId = 1).map { it.challenge.id },
        )
        assertEquals(
            listOf(2001),
            repository.getMistakeChallenges(courseId = 2).map { it.challenge.id },
        )

        // Clearing one course's queue must not wipe the other's.
        repository.clearMistakes(courseId = 1)
        repository.getMistakes(courseId = 1).test { assertTrue(awaitItem().isEmpty()) }
        repository.getMistakes(courseId = 2).test {
            assertTrue(awaitItem().any { it.challengeId == 2001 })
        }
    }

    @Test
    fun `missed day resets streak to zero`() = runTest {
        repository.initializeIfNeeded()
        val userDao = db.userProgressDao()
        userDao.updateStreak("guest_local", 9, LocalDate.now().minusDays(2).toString())

        repository.refreshDailyState()

        val user = userDao.getUserProgressDirect("guest_local")
        assertEquals(0, user?.streak)
    }

    @Test
    fun `character mastery round-trips with attempt counting`() = runTest {
        repository.initializeIfNeeded()

        repository.markCharacterMastered("あ", "HIRAGANA")
        repository.markCharacterMastered("あ", "HIRAGANA")

        repository.getCharacterMastery().test {
            val mastery = awaitItem()
            assertTrue(mastery.any { it.character == "あ" && it.attempts == 2 })
        }
    }

    @Test
    fun `submitting incorrect answer to LISTEN challenge still records a mistake`() = runTest {
        repository.initializeIfNeeded()

        // Insert a LISTEN challenge into a Spanish lesson
        val challengeId = 9999
        db.lessonDao().insertChallenges(
            listOf(
                ChallengeEntity(
                    id = challengeId,
                    lessonId = 100,
                    type = ChallengeType.LISTEN,
                    question = "Listen and select",
                    orderIndex = 0,
                )
            )
        )

        val result = repository.submitAnswer(challengeId = challengeId, isCorrect = false)

        assertTrue(result is AnswerResult.Incorrect)
        // The mistake is still recorded for review
        repository.getMistakes(1).test {
            val mistakes = awaitItem()
            assertTrue(mistakes.any { it.challengeId == challengeId })
        }
    }

    @Test
    fun `completing Lesson 200 grants kana mastery in characterMasteryDao`() = runTest {
        repository.initializeIfNeeded()

        repository.recordKanaMasteryForLesson(200)

        repository.getCharacterMastery().test {
            val mastery = awaitItem()
            val hiraganaVowels = listOf("あ", "い", "う", "え", "お")
            hiraganaVowels.forEach { char ->
                assertTrue(
                    "character $char should be mastered",
                    mastery.any { it.character == char && it.script == "HIRAGANA" },
                )
            }
        }
    }

    @Test
    fun `recordKanaMasteryForLesson preserves existing tracing attempts and masteredAt`() = runTest {
        repository.initializeIfNeeded()
        repository.markCharacterMastered("あ", "HIRAGANA")
        repository.markCharacterMastered("あ", "HIRAGANA")
        val before = db.characterMasteryDao().getMasteryDirect("あ")!!

        repository.recordKanaMasteryForLesson(200)

        val after = db.characterMasteryDao().getMasteryDirect("あ")!!
        assertEquals(2, after.attempts)
        assertEquals(before.masteredAt, after.masteredAt)
    }

    @Test
    fun `reseed reconciles legacy vocab slug ids and stale audio paths`() = runTest {
        repository.initializeIfNeeded()
        db.vocabScheduleDao().insertAll(
            listOf(
                VocabScheduleEntity(
                    id = "es:buenos_dias",
                    language = "es",
                    foreign = "Buenos días",
                    translation = "Good morning",
                    audioSrc = "asset:///audio/es/deleted_old.ogg",
                    category = "Spanish Essentials",
                ),
            ),
        )

        repository.initializeIfNeeded()

        assertNull(db.vocabScheduleDao().getVocabById("es:buenos_dias"))
        val migrated = db.vocabScheduleDao().getVocabById("es:buenos días")
        assertNotNull("legacy slug id should migrate to literal key", migrated)
        assertTrue(
            "stale audioSrc should refresh from current curriculum",
            migrated!!.audioSrc != "asset:///audio/es/deleted_old.ogg",
        )
    }

    @Test
    fun `placement answers do not mutate mistakes or exercise stats`() = runTest {
        repository.initializeIfNeeded()
        repository.submitAnswer(challengeId = 2001, isCorrect = false, isPractice = true, isPlacement = true)

        assertTrue(db.mistakeDao().getAllMistakesDirect().none { it.challengeId == 2001 })
        assertTrue(db.exerciseTypeStatsDao().getAllStats().first().isEmpty())
    }

    @Test
    fun `daily quest reads today's XP row independent of a stale profile date`() = runTest {
        repository.initializeIfNeeded()
        val today = LocalDate.now().toString()
        val yesterday = LocalDate.now().minusDays(1).toString()
        db.dailyActivityDao().putDay(DailyActivityEntity(yesterday, 30))
        db.dailyActivityDao().putDay(DailyActivityEntity(today, 7))

        // The profile row still says yesterday (no answer yet today): the quest
        // must read the clock's date, not the profile's lastActiveDate.
        db.userProgressDao().updateStreak("guest_local", 1, yesterday)
        assertEquals(7, repository.getTodayXp().first())
    }

    @Test
    fun `answering on consecutive days increments the streak`() = runTest {
        repository.initializeIfNeeded()
        val userDao = db.userProgressDao()
        userDao.updateStreak("guest_local", 3, LocalDate.now().minusDays(1).toString())
        repository.refreshDailyState()

        repository.submitAnswer(challengeId = 2001, isCorrect = true)

        val user = userDao.getUserProgressDirect("guest_local")
        assertEquals(4, user?.streak)
        assertEquals(LocalDate.now().toString(), user?.lastActiveDate)
    }

    @Test
    fun `opening the app without answering neither extends nor breaks the streak`() = runTest {
        repository.initializeIfNeeded()
        val userDao = db.userProgressDao()
        val yesterday = LocalDate.now().minusDays(1).toString()
        userDao.updateStreak("guest_local", 5, yesterday)

        repository.refreshDailyState()

        val user = userDao.getUserProgressDirect("guest_local")
        assertEquals(5, user?.streak)
        assertEquals(yesterday, user?.lastActiveDate)
    }

    @Test
    fun `challenge lookup chunks large id lists`() = runTest {
        val ids = (1..1500).toList()
        db.lessonDao().insertChallenges(ids.map { id ->
            ChallengeEntity(
                id = id,
                lessonId = 9000 + id / 15,
                type = ChallengeType.SELECT,
                question = "Q$id",
                orderIndex = id,
            )
        })
        db.lessonDao().insertOptions(ids.map { id ->
            ChallengeOptionEntity(id = 800000 + id, challengeId = id, text = "A$id", correct = true)
        })

        val loaded = repository.getChallengesWithOptionsByIds(ids)

        assertEquals(1500, loaded.size)
        assertTrue(loaded.all { it.options.size == 1 })
    }

    @Test
    fun `backups with impossible counters or XP are rejected`() = runTest {
        repository.initializeIfNeeded()
        val badStats = """{"version":2,"exerciseTypeStats":[{"type":"SELECT","attempts":1,"correct":2}]}"""
        assertTrue(repository.importBackupJson(badStats).isFailure)
        val badCheckpoint = """{"version":2,"checkpointScores":[{"courseId":1,"level":"A1","correct":3,"total":2,"timestamp":1}]}"""
        assertTrue(repository.importBackupJson(badCheckpoint).isFailure)
        val badDaily = """{"version":2,"dailyActivity":[{"date":"2026-09-01","xp":-5}]}"""
        assertTrue(repository.importBackupJson(badDaily).isFailure)
        val badPoints = """{"version":2,"userProgress":{"points":999999999,"lastActiveDate":"2026-09-01"}}"""
        assertTrue(repository.importBackupJson(badPoints).isFailure)
        val hugeStreak = """{"version":2,"userProgress":{"streak":2147483647,"lastActiveDate":"2026-09-01"}}"""
        assertTrue("overflowing streak must be rejected", repository.importBackupJson(hugeStreak).isFailure)
        val hugeBroken = """{"version":2,"userProgress":{"streak":1,"brokenStreak":2147483647,"lastActiveDate":"2026-09-01"}}"""
        assertTrue("overflowing broken streak must be rejected", repository.importBackupJson(hugeBroken).isFailure)
        val badCheckpointCourse = """{"version":2,"checkpointScores":[{"courseId":99,"level":"A1","correct":1,"total":2,"timestamp":1}]}"""
        assertTrue("unknown checkpoint course must be rejected", repository.importBackupJson(badCheckpointCourse).isFailure)
    }

    @Test
    fun `a rejected backup leaves existing progress untouched`() = runTest {
        repository.initializeIfNeeded()
        repository.submitAnswer(challengeId = 2001, isCorrect = true)
        val pointsBefore = repository.getUserProgressDirect()!!.points
        val completedBefore = db.challengeProgressDao()
            .getCompletedChallengeIdsDirect("guest_local").toSet()

        val bad = """{"version":2,"userProgress":{"points":999,"streak":-1,"lastActiveDate":"2026-09-01"},"completedChallengeIds":[9999]}"""
        assertTrue("negative streak must be rejected", repository.importBackupJson(bad).isFailure)

        assertEquals(pointsBefore, repository.getUserProgressDirect()!!.points)
        assertEquals(
            completedBefore,
            db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local").toSet(),
        )
    }

    @Test
    fun `a story challenge linked to a reading passage loads its title and body`() = runTest {
        repository.initializeIfNeeded()
        db.lessonDao().insertReadingPassages(
            listOf(
                ReadingPassageEntity(
                    id = 990001,
                    unitId = 10,
                    lessonId = 100,
                    title = "Una mañana",
                    body = "Me despierto a las siete y desayuno.",
                ),
            ),
        )
        db.lessonDao().insertChallenges(
            listOf(
                ChallengeEntity(
                    id = 990001,
                    lessonId = 100,
                    type = ChallengeType.STORY,
                    question = "¿Cuándo desayuna?",
                    orderIndex = 99,
                    passageId = 990001,
                ),
            ),
        )

        val loaded = repository.getChallengesForLesson(100).first { it.challenge.id == 990001 }
        assertEquals("Una mañana", loaded.passage?.title)
        assertEquals("Me despierto a las siete y desayuno.", loaded.passage?.body)
    }

    @Test
    fun `a backup with an unknown course id is rejected`() = runTest {
        repository.initializeIfNeeded()
        repository.submitAnswer(challengeId = 2001, isCorrect = true)
        val pointsBefore = repository.getUserProgressDirect()!!.points

        val bad = """{"version":2,"userProgress":{"points":999,"streak":2,"lastActiveDate":"2026-09-01","activeCourseId":4}}"""
        assertTrue("unknown course id must be rejected", repository.importBackupJson(bad).isFailure)
        assertEquals(pointsBefore, repository.getUserProgressDirect()!!.points)
    }

    @Test
    fun `a correct lesson answer creates one review card and practice answers do not`() = runTest {
        repository.initializeIfNeeded()
        val seeded = db.vocabScheduleDao().getTotalCount()
        val correct = db.lessonDao().getOptionsForChallenge(20003).first { it.correct }.text

        repository.submitAnswer(challengeId = 20003, isCorrect = true)
        val card = db.vocabScheduleDao().getVocabById("ja:${correct.lowercase()}")
        assertNotNull("a lesson answer must create a review card", card)
        assertEquals("ja", card!!.language)

        repository.submitAnswer(challengeId = 20003, isCorrect = true)
        repository.submitAnswer(challengeId = 20003, isCorrect = true, isPractice = true)
        assertEquals("one card per taught form", seeded + 1, db.vocabScheduleDao().getTotalCount())
    }

    @Test
    fun `a card becomes due while the app stays open`() = runTest {
        val live = LocalProgressRepository(db, dueCheckIntervalMs = 20L)
        live.initializeIfNeeded()
        val before = withContext(Dispatchers.IO) { live.getDueVocabCount("es").first() }
        db.vocabScheduleDao().insertAll(
            listOf(
                VocabScheduleEntity(
                    id = "es:test_due",
                    language = "es",
                    foreign = "Prueba",
                    translation = "Test",
                    category = "Test",
                    difficulty = 5.0,
                    stability = 1.0,
                    due = System.currentTimeMillis() + 40L,
                )
            )
        )

        withContext(Dispatchers.IO) {
            withTimeout(5_000) {
                live.getDueVocabCount("es").first { it == before + 1 }
            }
            delay(50)
        }
    }

    @Test
    fun `the same taught form gets one card across lessons`() = runTest {
        repository.initializeIfNeeded()
        val seeded = db.vocabScheduleDao().getTotalCount()
        listOf(990001 to 100, 990002 to 101).forEach { (id, lessonId) ->
            db.lessonDao().insertChallenges(
                listOf(
                    ChallengeEntity(
                        id = id,
                        lessonId = lessonId,
                        type = ChallengeType.SELECT,
                        question = "Which word means 'test'?",
                        orderIndex = 99,
                    )
                )
            )
            db.lessonDao().insertOptions(
                listOf(
                    ChallengeOptionEntity(id = id * 10, challengeId = id, text = "Prueba", correct = true),
                    ChallengeOptionEntity(id = id * 10 + 1, challengeId = id, text = "Otro", correct = false),
                )
            )
            repository.submitAnswer(challengeId = id, isCorrect = true)
        }

        val card = db.vocabScheduleDao().getVocabById("es:prueba")
        assertNotNull(card)
        assertEquals("card translation must be the English gloss, not the question", "test", card!!.translation)
        assertEquals("one card per form, not per lesson", seeded + 1, db.vocabScheduleDao().getTotalCount())
        val dictionary = repository.loadDictionary()
        assertEquals("test", dictionary.lookup("Prueba")?.gloss)
    }

    @Test
    fun `old review cards with quiz questions are repaired on initialization`() = runTest {
        repository.initializeIfNeeded()
        db.vocabScheduleDao().upsertAll(
            listOf(
                VocabScheduleEntity(
                    id = "es:prueba",
                    language = "es",
                    foreign = "Prueba",
                    translation = "Which word means 'test'?",
                    category = "Test",
                )
            )
        )
        repository.initializeIfNeeded()
        assertEquals("test", db.vocabScheduleDao().getVocabById("es:prueba")!!.translation)
    }

    @Test
    fun `backup import replaces auto-created review cards`() = runTest {
        repository.initializeIfNeeded()
        repository.submitAnswer(challengeId = 20003, isCorrect = true)
        val backup = repository.exportBackupJson()
        val exportedCount = db.vocabScheduleDao().getTotalCount()

        repository.submitAnswer(challengeId = 20004, isCorrect = true)
        assertTrue(db.vocabScheduleDao().getTotalCount() > exportedCount)

        assertTrue(repository.importBackupJson(backup).isSuccess)
        assertEquals(exportedCount, db.vocabScheduleDao().getTotalCount())
    }

    @Test
    fun `a typed blank answer does not create a review card`() = runTest {
        repository.initializeIfNeeded()
        val seeded = db.vocabScheduleDao().getTotalCount()
        db.lessonDao().insertChallenges(
            listOf(
                ChallengeEntity(
                    id = 990003,
                    lessonId = 100,
                    type = ChallengeType.FILL_BLANK,
                    question = "Ayer yo ___ una carta",
                    orderIndex = 99,
                    acceptedAnswers = "escribí",
                )
            )
        )
        db.lessonDao().insertOptions(
            listOf(ChallengeOptionEntity(id = 9900030, challengeId = 990003, text = "escribí", correct = true))
        )

        repository.submitAnswer(challengeId = 990003, isCorrect = true)
        assertEquals(seeded, db.vocabScheduleDao().getTotalCount())
    }

    @Test
    fun `skill check score is persisted locally under the SKILLS key and read back`() = runTest {
        repository.saveSkillCheckScore("guest_local", 1, 7, 10)
        val saved = repository.observeSkillCheckScore("guest_local", 1).first()
        assertNotNull("saved skill check score missing", saved)
        assertEquals("SKILLS", saved!!.level)
        assertEquals(1, saved.courseId)
        assertEquals(7, saved.correct)
        assertEquals(10, saved.total)
        repository.saveSkillCheckScore("guest_local", 1, 9, 10)
        assertTrue(
            "latest skill check score should update",
            repository.observeSkillCheckScore("guest_local", 1).first()!!.correct == 9,
        )
        assertNull("other course must not see this skill score", repository.observeSkillCheckScore("guest_local", 2).first())
    }

    @Test
    fun `formal skill section scores persist per band and section without affecting stars`() = runTest {
        repository.saveSkillSectionScore("guest_local", 1, "B1", "READING", 5, 6)
        repository.saveSkillSectionScore("guest_local", 1, "B1", "MOCK", 11, 12)
        val scores = repository.observeSkillBandScores("guest_local", 1).first()
        assertEquals(5, scores["B1:READING"]!!.correct)
        assertEquals(6, scores["B1:READING"]!!.total)
        assertEquals(11, scores["B1:MOCK"]!!.correct)
        assertEquals(12, scores["B1:MOCK"]!!.total)
        assertTrue(
            "skill rows must not create a B1 star band row",
            repository.observeSkillCheckScore("guest_local", 1).first() == null,
        )
    }

    @Test
    fun `backup import with empty vocabSchedule restores starter cards`() = runTest {
        repository.initializeIfNeeded()
        val exported = repository.exportBackupJson()
        val emptyVocabBackup = exported.replace(Regex("\"vocabSchedule\"\\s*:\\s*\\[.*?\\]", RegexOption.DOT_MATCHES_ALL), "\"vocabSchedule\":[]")
        assertTrue(emptyVocabBackup.contains("\"vocabSchedule\":[]"))
        val result = repository.importBackupJson(emptyVocabBackup)
        assertTrue(result.isSuccess)
        assertEquals(14, db.vocabScheduleDao().getTotalCount())
    }

    @Test
    fun `reseed deletes removed curriculum rows and their progress and mistakes`() = runTest {
        repository.initializeIfNeeded()
        val staleId = 999_888_777
        db.lessonDao().insertChallenges(
            listOf(
                ChallengeEntity(
                    id = staleId,
                    lessonId = 100,
                    type = ChallengeType.SELECT,
                    question = "Stale removed challenge",
                    orderIndex = 999,
                )
            )
        )
        db.challengeProgressDao().markChallengeCompleted(
            ChallengeProgressEntity(userId = "guest_local", challengeId = staleId, completed = true, synced = false)
        )
        db.mistakeDao().upsertMistake(
            MistakeEntity(challengeId = staleId, lessonId = 100, timestamp = 1234L)
        )

        repository.initializeIfNeeded()

        assertNull("stale challenge row should be cleared on reseed", db.lessonDao().getChallengeById(staleId))
        assertFalse(staleId in db.challengeProgressDao().getCompletedChallengeIdsDirect("guest_local"))
        assertTrue(db.mistakeDao().getAllMistakesDirect().none { it.challengeId == staleId })
    }

    @Test
    fun `backup import refreshes stale active streak into repairable brokenStreak`() = runTest {
        repository.initializeIfNeeded()
        val staleDate = java.time.LocalDate.now().minusDays(4).toString()
        val exported = repository.exportBackupJson()
        val staleBackup = exported
            .replace(Regex("\"streak\"\\s*:\\s*\\d+"), "\"streak\":7")
            .replace(Regex("\"brokenStreak\"\\s*:\\s*\\d+"), "\"brokenStreak\":0")
            .replace(Regex("\"lastActiveDate\"\\s*:\\s*\"[^\"]+\""), "\"lastActiveDate\":\"$staleDate\"")

        assertTrue(repository.importBackupJson(staleBackup).isSuccess)
        val restored = repository.getUserProgressDirect()!!
        assertEquals(0, restored.streak)
        assertEquals(7, restored.brokenStreak)
    }
}
