package com.openlingo.app.data.repository
import com.openlingo.app.domain.LevelStars

import com.openlingo.app.data.local.OpenLingoDatabase
import android.content.Context
import android.content.SharedPreferences
import com.openlingo.app.BuildConfig
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import androidx.room.withTransaction
import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.ChallengeProgressEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.data.local.entities.UserProgressEntity
import com.openlingo.app.data.local.entities.UnitWithLessons
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.data.local.curriculum.AdvancedCurriculumData
import com.openlingo.app.data.local.curriculum.B1CurriculumData
import com.openlingo.app.data.local.curriculum.BaseCurriculumData
import com.openlingo.app.data.local.curriculum.ExpandedCurriculumData
import com.openlingo.app.data.local.curriculum.JapaneseExampleSentences
import com.openlingo.app.data.local.curriculum.JapaneseN2VocabData
import com.openlingo.app.data.local.curriculum.JapaneseN3ExtensionVocabData
import com.openlingo.app.data.local.curriculum.JapaneseN3GrowthVocabData
import com.openlingo.app.data.local.curriculum.JapaneseN3VocabData
import com.openlingo.app.data.local.curriculum.JapaneseN4CurriculumData
import com.openlingo.app.data.local.curriculum.JapaneseN4ReadingData
import com.openlingo.app.data.local.curriculum.JapaneseN4VocabData
import com.openlingo.app.data.local.curriculum.JapaneseN5ReadingData
import com.openlingo.app.data.local.curriculum.JapaneseN5VocabData
import com.openlingo.app.data.local.curriculum.LatinAmericanSpanishData
import com.openlingo.app.data.local.curriculum.ReadingUnitPayload
import com.openlingo.app.data.local.curriculum.SpanishA1A2VocabData
import com.openlingo.app.data.local.curriculum.SpanishA2GrammarData
import com.openlingo.app.data.local.curriculum.SpanishB1GrammarData
import com.openlingo.app.data.local.curriculum.SpanishB1ReadingData
import com.openlingo.app.data.local.curriculum.SpanishB1VocabData
import com.openlingo.app.data.local.curriculum.SpanishB2ExtensionVocabData
import com.openlingo.app.data.local.curriculum.SpanishB2StretchVocabData
import com.openlingo.app.data.local.curriculum.SpanishB2VocabData
import com.openlingo.app.data.local.curriculum.SpanishReadingA1A2Data
import com.openlingo.app.data.local.curriculum.SpanishReadingA1A2MoreData
import com.openlingo.app.data.local.curriculum.UnitPayload
import com.openlingo.app.data.local.entities.CharacterMasteryEntity
import com.openlingo.app.data.local.entities.MistakeEntity
import com.openlingo.app.data.local.entities.CheckpointScoreEntity
import com.openlingo.app.data.local.entities.VocabScheduleEntity
import com.openlingo.app.data.local.entities.ExerciseTypeStatsEntity
import com.openlingo.app.grammar.AnswerGrader
import com.openlingo.app.data.fsrs.FsrsScheduler
import com.openlingo.app.dictionary.Dictionary
import com.openlingo.app.dictionary.DictionaryIndex

data class ChallengeWithOptions(
    val challenge: ChallengeEntity,
    val options: List<ChallengeOptionEntity>,
    val isCompleted: Boolean,
    /** The graded passage a STORY challenge renders above its question, if linked. */
    val passage: ReadingPassageEntity? = null,
)

/**
 * WI-13: the daily quest, measured against the learner's own goal rather than
 * a fixed constant. [isComplete] is the single definition of "quest met", used
 * by the lesson-map card, the home-screen widget, and the tests alike.
 */
data class DailyQuest(
    val xp: Int,
    val goal: Int,
) {
    val isComplete: Boolean get() = xp >= goal
}

sealed interface AnswerResult {
    data class Correct(val pointsGained: Int, val totalPoints: Int, val streakRepaired: Boolean = false) : AnswerResult
    data object Incorrect : AnswerResult
}

class LocalProgressRepository(
    private val database: OpenLingoDatabase,
    /** How often a long-running session re-checks which cards have become due. */
    private val dueCheckIntervalMs: Long = 30_000L,
    /**
     * Where the curriculum seed version is remembered, so the ~800-challenge
     * REPLACE seeding runs once per app version instead of on every cold
     * start (including 30-minute widget wakes). Null in tests, which want a
     * freshly seeded in-memory database every time.
     */
    private val seedPrefs: SharedPreferences? = null,
    private val applicationContext: Context? = null,
) {

    companion object {
        const val GUEST_USER_ID = "guest_local"
        const val POINTS_PER_CHALLENGE = 10
        /**
         * The daily XP target a learner gets before choosing one: the value the
         * quest was hardcoded to before WI-13. Falls back to this only when no
         * profile row exists yet.
         */
        const val DAILY_QUEST_XP = 30
        /** The steps a learner may pick their daily XP goal from. */
        val DAILY_QUEST_XP_OPTIONS = listOf(10, 20, 30, 50, 100)
        const val PERFECT_BONUS = 5
        const val KEY_SEED_VERSION = "curriculum_seed_version_code"
        /** `checkpoint_scores.level` key used only for persisted skills-check snapshots. */
        const val SKILL_CHECK_LEVEL = "SKILLS"
        /** SQLite before 3.32 allows 999 bind variables per query; stay well under it. */
        private const val SQL_IN_CHUNK = 500
        /** Keyset page sizes kept well under Android's 2 MB CursorWindow limit. */
        private const val CHALLENGE_PAGE_SIZE = 500
        private const val OPTION_PAGE_SIZE = 2000

        /** Maps a course ID to its `vocab_schedule.language` key. */
        fun languageForCourse(courseId: Int): String = when (courseId) {
            2 -> "ja"
            3 -> "es_mx"
            else -> "es"
        }

        private fun courseIdForLanguage(language: String): Int? = when (language) {
            "es" -> 1
            "ja" -> 2
            "es_mx" -> 3
            else -> null
        }
    }

    private val courseDao = database.courseDao()
    private val lessonDao = database.lessonDao()
    private val userProgressDao = database.userProgressDao()
    private val challengeProgressDao = database.challengeProgressDao()
    private val characterMasteryDao = database.characterMasteryDao()
    private val mistakeDao = database.mistakeDao()
    private val dailyActivityDao = database.dailyActivityDao()
    private val checkpointScoreDao = database.checkpointScoreDao()
    private val exerciseTypeStatsDao = database.exerciseTypeStatsDao()
    private val vocabScheduleDao = database.vocabScheduleDao()
    private val backupManager = BackupManager(database, ::markChallengeCompletedOnce)
    private val seedMutex = Mutex()
    private val japaneseExamples by lazy {
        applicationContext?.assets?.open("curriculum/japanese-examples.tsv")?.bufferedReader(Charsets.UTF_8)?.use(JapaneseExampleSentences::read)
            ?: emptyMap()
    }

    private val clockFlow: Flow<Long> = flow {
        while (true) {
            emit(System.currentTimeMillis())
            delay(dueCheckIntervalMs)
        }
    }
    /**
     * Initializes the local database: seeds courses and ensures a guest user profile exists.
     */
    suspend fun initializeIfNeeded() = withContext(Dispatchers.IO) {
        seedMutex.withLock {
            // 1. Ensure Guest user exists in user_progress
            val existingUser = userProgressDao.getUserProgressDirect(GUEST_USER_ID)
            if (existingUser == null) {
                userProgressDao.upsertUserProgress(
                    UserProgressEntity(
                        userId = GUEST_USER_ID,
                        userName = "Guest Learner",
                        userImageSrc = "/mascot.svg",
                        activeCourseId = 1, // Default to Spanish
                        points = 0,
                        streak = 0,
                        lastActiveDate = java.time.LocalDate.now().toString(),
                    )
                )
            } else {
                // Old no-activity profiles stored a placeholder streak of 1. No earned XP
                // means no earned streak, so normalize them once on upgrade/start.
                if (existingUser.points == 0 && existingUser.streak <= 1 && existingUser.brokenStreak <= 1) {
                    if (existingUser.streak != 0 || existingUser.brokenStreak != 0) {
                        userProgressDao.upsertUserProgress(
                            existingUser.copy(streak = 0, brokenStreak = 0)
                        )
                    }
                }
                refreshDailyState(existingUser.userId)
            }

            // 2. Seed all courses on fresh install or whenever BuildConfig.VERSION_CODE bumps.
            val sampleUnit = courseDao.getUnitsForCourseDirect(1)
            val seededVersion = seedPrefs?.getInt(KEY_SEED_VERSION, -1) ?: -1
            if (sampleUnit.size < 8 || seedPrefs == null || seededVersion != BuildConfig.VERSION_CODE) {
                seedAllCurricula()
                seedInitialVocabSchedule()
                reconcileVocabScheduleOnUpgrade()
                // Drop progress/mistake rows whose challengeId no longer exists after a reseed.
                challengeProgressDao.deleteOrphanedProgress()
                mistakeDao.deleteOrphanedMistakes()
                seedPrefs?.edit()?.putInt(KEY_SEED_VERSION, BuildConfig.VERSION_CODE)?.apply()
            }
            repairStoredVocabTranslations()
        }
    }
    /**
     * Day rollover: reset streak when a full day was missed. Safe to call from app
     * start and from the midnight alarm.
     */
    suspend fun refreshDailyState(userId: String = GUEST_USER_ID) = withContext(Dispatchers.IO) {
        val existingUser = userProgressDao.getUserProgressDirect(userId) ?: return@withContext
        // Maintain streak based on date. lastActiveDate advances only inside
        // submitAnswer when a challenge is actually answered; a day with no answer
        // has no active streak to count until the next correct lesson answer.
        val today = java.time.LocalDate.now()
        val lastActive = runCatching { java.time.LocalDate.parse(existingUser.lastActiveDate) }.getOrNull()
        if (lastActive != null) {
            val daysBetween = java.time.temporal.ChronoUnit.DAYS.between(lastActive, today)
            if (daysBetween > 1) {
                // Missed a full day: stash the broken streak for repair, then clear
                // the active streak instead of showing an unearned 1-day streak.
                // Keep an unrepaired earlier break (streak is already zero in that state).
                if (existingUser.streak > 0 && existingUser.brokenStreak == 0) {
                    userProgressDao.setBrokenStreak(existingUser.userId, existingUser.streak)
                }
                userProgressDao.updateStreak(existingUser.userId, 0, today.toString())
            }
        }
    }

    fun getUserProgress(): Flow<UserProgressEntity?> =
        userProgressDao.getUserProgress(GUEST_USER_ID).flowOn(Dispatchers.IO)

    fun getAllCourses(): Flow<List<CourseEntity>> =
        courseDao.getAllCourses().flowOn(Dispatchers.IO)

    suspend fun getUserProgressDirect(): UserProgressEntity? = withContext(Dispatchers.IO) {
        userProgressDao.getUserProgressDirect(GUEST_USER_ID)
    }

    fun getUnitsForCourse(courseId: Int): Flow<List<UnitEntity>> =
        courseDao.getUnitsForCourse(courseId).flowOn(Dispatchers.IO)

    /**
     * Lessons where every challenge is completed by the guest user.
     * One-shot aggregation for the Profile tab; cheap on local SQLite.
     */
    suspend fun getCompletedLessonCount(): Int = withContext(Dispatchers.IO) {
        challengeProgressDao.getCompletedLessonIdsDirect(GUEST_USER_ID).size
    }

    suspend fun getCompletedLessonCountForCourse(courseId: Int): Int = withContext(Dispatchers.IO) {
        challengeProgressDao.getCompletedLessonIdsForCourseDirect(GUEST_USER_ID, courseId).size
    }

    fun getCompletedLessonIds(): Flow<List<Int>> =
        challengeProgressDao.getCompletedLessonIds(GUEST_USER_ID).flowOn(Dispatchers.IO)

    fun getCompletedLessonIdsForCourse(courseId: Int): Flow<List<Int>> =
        challengeProgressDao.getCompletedLessonIdsForCourse(GUEST_USER_ID, courseId).flowOn(Dispatchers.IO)

    fun getUnitsWithLessonsForCourse(courseId: Int): Flow<List<UnitWithLessons>> =
        courseDao.getUnitsWithLessonsForCourse(courseId).flowOn(Dispatchers.IO)

    fun getLessonsForUnit(unitId: Int): Flow<List<LessonEntity>> =
        courseDao.getLessonsForUnit(unitId).flowOn(Dispatchers.IO)

    fun getCompletedChallengeIds(): Flow<List<Int>> =
        challengeProgressDao.getCompletedChallengeIds(GUEST_USER_ID).flowOn(Dispatchers.IO)

    fun getCompletedChallengeIdsForCourse(courseId: Int): Flow<List<Int>> =
        challengeProgressDao.getCompletedChallengeIdsForCourse(GUEST_USER_ID, courseId).flowOn(Dispatchers.IO)

    suspend fun getChallengesForLesson(lessonId: Int): List<ChallengeWithOptions> =
        withContext(Dispatchers.IO) {
            val challenges = lessonDao.getChallengesForLesson(lessonId)
            val optionsByChallenge = loadOptionsByChallenge(challenges)
            val passagesByChallenge = loadPassagesByChallenge(challenges)
            challenges.map { challenge ->
                ChallengeWithOptions(
                    challenge = challenge,
                    options = optionsByChallenge[challenge.id].orEmpty(),
                    isCompleted = challengeProgressDao.isChallengeCompleted(GUEST_USER_ID, challenge.id),
                    passage = passagesByChallenge[challenge.id],
                )
            }
        }

    /**
     * The challenges to re-ask in practice, limited to [courseId]'s mistakes.
     *
     * Reading the whole table here launched Japanese prompts into a Spanish
     * practice session (and the reverse); the course is resolved through the
     * mistake's lesson → unit, exactly as the review list does.
     */
    suspend fun getMistakeChallenges(courseId: Int): List<ChallengeWithOptions> =
        withContext(Dispatchers.IO) {
            val mistakes = mistakeDao.getMistakesForCourseDirect(courseId)
            val challengeIds = mistakes.map { it.challengeId }.distinct()
            if (challengeIds.isEmpty()) return@withContext emptyList()
            val challenges = loadChallengesByIds(challengeIds)
            val statsMap = exerciseTypeStatsDao.getAllStatsDirect().associateBy { it.type }
            // Sort weakest type first (lowest accuracy percent), then by challenge order
            val sortedChallenges = challenges.sortedBy { challenge ->
                statsMap[challenge.type.rawValue]?.accuracyPercent ?: 100
            }
            val optionsByChallenge = loadOptionsByChallenge(sortedChallenges)
            val passagesByChallenge = loadPassagesByChallenge(sortedChallenges)
            sortedChallenges.map { challenge ->
                ChallengeWithOptions(
                    challenge = challenge,
                    options = optionsByChallenge[challenge.id].orEmpty(),
                    isCompleted = challengeProgressDao.isChallengeCompleted(GUEST_USER_ID, challenge.id),
                    passage = passagesByChallenge[challenge.id],
                )
            }
        }

    /** Clears the active course's review queue, not every course's. */
    suspend fun clearMistakes(courseId: Int) = withContext(Dispatchers.IO) {
        mistakeDao.clearMistakesForCourse(courseId)
    }

    suspend fun switchCourse(courseId: Int) = withContext(Dispatchers.IO) {
        userProgressDao.setActiveCourse(GUEST_USER_ID, courseId)
    }

    suspend fun setShowRomaji(showRomaji: Boolean) = withContext(Dispatchers.IO) {
        val current = userProgressDao.getUserProgressDirect(GUEST_USER_ID)
        val userId = current?.userId ?: GUEST_USER_ID
        userProgressDao.setShowRomaji(userId, showRomaji)
    }

    /**
     * Writes the learner's single completion row for one challenge.
     *
     * The unique (userId, challengeId) index turns the insert into an idempotent
     * `INSERT OR IGNORE`, so a re-answer keeps exactly one progress row per
     * challenge.
     */
    private suspend fun markChallengeCompletedOnce(challengeId: Int) {
        challengeProgressDao.insertProgressOnce(
            ChallengeProgressEntity(
                userId = GUEST_USER_ID,
                challengeId = challengeId,
                completed = true,
                synced = false,
            )
        )
    }

    /** Marks a skipped listening challenge complete without awarding XP or affecting streaks. */
    suspend fun skipChallenge(challengeId: Int) = withContext(Dispatchers.IO) {
        markChallengeCompletedOnce(challengeId)
    }

    suspend fun submitAnswer(
        challengeId: Int,
        isCorrect: Boolean,
        isPractice: Boolean = false,
        isPlacement: Boolean = false,
    ): AnswerResult =
        withContext(Dispatchers.IO) {
            database.withTransaction {
                val user = userProgressDao.getUserProgressDirect(GUEST_USER_ID)
                    ?: UserProgressEntity(userId = GUEST_USER_ID, activeCourseId = 1, points = 0)

                val challenge = lessonDao.getChallengeById(challengeId)
                if (!isPlacement) {
                    challenge?.let { c ->
                        val typeName = c.type.rawValue
                        val updated = exerciseTypeStatsDao.recordAttempt(typeName, if (isCorrect) 1 else 0)
                        if (updated == 0) {
                            exerciseTypeStatsDao.upsertStats(
                                ExerciseTypeStatsEntity(
                                    type = typeName,
                                    attempts = 1,
                                    correct = if (isCorrect) 1 else 0,
                                )
                            )
                        }
                    }
                }

                if (isCorrect) {
                    if (!isPractice) {
                        markChallengeCompletedOnce(challengeId)
                        challenge?.let { queueVocabCard(it) }
                    }
                    // Answered right: clear any pending mistake for this challenge.
                    mistakeDao.clearMistake(challengeId)
                    val todayDate = java.time.LocalDate.now()
                    val today = todayDate.toString()
                    var streakRepaired = false
                    if (!isPractice) {
                        userProgressDao.addPoints(GUEST_USER_ID, POINTS_PER_CHALLENGE)
                        dailyActivityDao.addXp(today, POINTS_PER_CHALLENGE)
                        val newPoints = user.points + POINTS_PER_CHALLENGE
                        if (user.brokenStreak > 0) {
                            userProgressDao.updateStreak(GUEST_USER_ID, user.brokenStreak + 1, today)
                            userProgressDao.setBrokenStreak(GUEST_USER_ID, 0)
                            streakRepaired = true
                        } else {
                            val lastActive = runCatching { java.time.LocalDate.parse(user.lastActiveDate) }.getOrNull()
                            val isFutureDate = lastActive != null && lastActive.isAfter(todayDate)
                            if (isFutureDate) {
                                // Westbound timezone / clock rollback: preserve existing streak as same-day.
                                if (user.streak == 0) {
                                    userProgressDao.updateStreak(GUEST_USER_ID, 1, user.lastActiveDate)
                                }
                            } else if (user.lastActiveDate != today || user.streak == 0) {
                                val consecutive = lastActive?.plusDays(1) == todayDate
                                val nextStreak = when {
                                    user.streak == 0 -> 1
                                    user.lastActiveDate == today -> user.streak
                                    consecutive -> user.streak + 1
                                    else -> 1
                                }
                                userProgressDao.updateStreak(GUEST_USER_ID, nextStreak, today)
                            }
                        }
                        AnswerResult.Correct(
                            pointsGained = POINTS_PER_CHALLENGE,
                            totalPoints = newPoints,
                            streakRepaired = streakRepaired,
                        )
                    } else {
                        AnswerResult.Correct(
                            pointsGained = 0,
                            totalPoints = user.points,
                            streakRepaired = false,
                        )
                    }
                } else {
                    // Record the miss for review — skip during placement tests so an
                    // unplaced learner isn't buried in mistakes from higher bands.
                    if (!isPlacement && (challenge != null || !isPractice)) {
                        mistakeDao.upsertMistake(
                            MistakeEntity(
                                challengeId = challengeId,
                                lessonId = challenge?.lessonId ?: 0,
                            )
                        )
                    }
                    AnswerResult.Incorrect
                }
            }
        }

    /** The learner's own daily XP goal; [DAILY_QUEST_XP] until they pick one. */
    fun getDailyQuestGoal(): Flow<Int> =
        getUserProgress()
            .map { it?.dailyQuestGoal ?: DAILY_QUEST_XP }
            .flowOn(Dispatchers.IO)

    /** The learner's own daily XP goal, read once. */
    suspend fun getDailyQuestGoalDirect(): Int = withContext(Dispatchers.IO) {
        userProgressDao.getUserProgressDirect(GUEST_USER_ID)?.dailyQuestGoal ?: DAILY_QUEST_XP
    }

    /** Today's XP against the learner's own goal. */
    fun getDailyQuest(): Flow<DailyQuest> =
        combine(getTodayXp(), getDailyQuestGoal()) { xp, goal ->
            DailyQuest(xp = xp, goal = goal)
        }

    /** Today's quest, read once; backs the home-screen widget. */
    suspend fun getDailyQuestDirect(): DailyQuest = withContext(Dispatchers.IO) {
        DailyQuest(
            xp = dailyActivityDao.getXpDirect(java.time.LocalDate.now().toString()) ?: 0,
            goal = getDailyQuestGoalDirect(),
        )
    }

    suspend fun setDailyQuestGoal(goal: Int) = withContext(Dispatchers.IO) {
        require(goal in DAILY_QUEST_XP_OPTIONS) { "daily goal must be one of $DAILY_QUEST_XP_OPTIONS, was $goal" }
        userProgressDao.setDailyQuestGoal(GUEST_USER_ID, goal)
    }

    /** XP earned today (local date); backs the daily quest card. */
    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    fun getTodayXp(): Flow<Int> =
        clockFlow
            // The date comes from the clock rather than the profile row: the row
            // only advances when a challenge is answered (which the streak needs),
            // so keying the quest on it would show yesterday's XP after midnight.
            .map { java.time.LocalDate.now().toString() }
            .distinctUntilChanged()
            .flatMapLatest { date -> dailyActivityDao.getXp(date) }
            .map { it ?: 0 }
            .flowOn(Dispatchers.IO)

    /** Flawless-lesson bonus; call once when a lesson finishes with zero misses. */
    suspend fun awardPerfectBonus(): Int = withContext(Dispatchers.IO) {
        userProgressDao.addPoints(GUEST_USER_ID, PERFECT_BONUS)
        dailyActivityDao.addXp(java.time.LocalDate.now().toString(), PERFECT_BONUS)
        PERFECT_BONUS
    }

    suspend fun setSoundEnabled(enabled: Boolean) = withContext(Dispatchers.IO) {
        userProgressDao.setSoundEnabled(GUEST_USER_ID, enabled)
    }

    suspend fun setHapticsEnabled(enabled: Boolean) = withContext(Dispatchers.IO) {
        userProgressDao.setHapticsEnabled(GUEST_USER_ID, enabled)
    }

    suspend fun setThemeAccent(accent: String) = withContext(Dispatchers.IO) {
        userProgressDao.setThemeAccent(GUEST_USER_ID, accent)
    }

    suspend fun setThemeMode(mode: String) = withContext(Dispatchers.IO) {
        userProgressDao.setThemeMode(GUEST_USER_ID, mode)
    }

    suspend fun setOnboardingSeen() = withContext(Dispatchers.IO) {
        userProgressDao.setOnboardingSeen(GUEST_USER_ID, true)
    }

    /**
     * Fast-tracks the learner by marking every challenge of [unitIds] complete.
     * Used by the placement test, which derives those units from the course's own
     * levels — Spanish A1 is 10-17, Japanese N5 is 20-27.
     *
     * Taking the units rather than a tier id is what the old shape got wrong: it
     * hardcoded the Spanish lists for both courses, so a Japanese run unlocked
     * nothing for the learner and marked 49 Spanish challenges complete instead,
     * and it also named units 1 and 2, which no course has.
     *
     * Throws rather than writing nothing when the units match no challenge: a
     * silent no-op, or a write against the wrong course, is a corrupted save that
     * nothing downstream can see.
     */
    suspend fun completeChallengesUpToUnit(unitIds: List<Int>) = withContext(Dispatchers.IO) {
        check(unitIds.isNotEmpty()) { "placement fast-forward has no units" }
        val coreLessonIds = courseDao.getLessonsForUnits(unitIds)
            .filterNot {
                it.title.startsWith("Vocabulary:") ||
                    it.title.startsWith("Reading:") ||
                    it.title.startsWith("Grammar:")
            }
            .map { it.id }
            .toSet()
        val challenges = lessonDao.getChallengesForUnits(unitIds)
            .filter { it.lessonId in coreLessonIds }
        check(challenges.isNotEmpty()) { "placement fast-forward matched no unit (units $unitIds)" }
        // Placement skip-ahead unlocks content without awarding unearned XP or
        // skewing total points against the daily quest counter.
        database.withTransaction {
            for (c in challenges) {
                challengeProgressDao.insertProgressOnce(
                    ChallengeProgressEntity(
                        userId = GUEST_USER_ID,
                        challengeId = c.id,
                        completed = true,
                        synced = false,
                    )
                )
            }
        }
    }

    /** One-time repair for cards written before review-card translations stripped quiz prompts. */
    private suspend fun repairStoredVocabTranslations() {
        for (card in vocabScheduleDao.getAllVocabDirect()) {
            val repaired = DictionaryIndex.cardTranslation(card.translation)
            if (repaired != card.translation) {
                vocabScheduleDao.update(card.copy(translation = repaired))
            }
        }
    }

    /**
     * Reconciles stored review cards on a curriculum reseed, scoped per language
     * so Course 1 never overwrites Course 3's `audio/es_mx/` clips (or vice versa):
     * 1. Merges/re-keys legacy slug IDs (e.g. "es:buenos_dias") into canonical
     *    literal IDs ("es:buenos días"), keeping the row with higher `reps`
     *    (tie-breaking on later `lastReview`).
     * 2. Refreshes stale/deleted audioSrc pointers from the freshly seeded
     *    course-scoped dictionary.
     */
    private suspend fun reconcileVocabScheduleOnUpgrade() {
        val existingByLanguage = vocabScheduleDao.getAllVocabDirect().groupBy { it.language }
        if (existingByLanguage.isEmpty()) return

        for ((language, cards) in existingByLanguage) {
            val courseId = courseIdForLanguage(language)
            val dict = if (courseId != null) {
                DictionaryIndex.build(
                    challenges = loadAllChallengesPaged(courseId),
                    options = loadAllOptionsPaged(courseId),
                    vocab = emptyList(),
                    language = language,
                )
            } else {
                Dictionary.EMPTY
            }

            val grouped = cards.groupBy { vocabCardId(it.language, it.foreign) }
            for ((canonicalId, group) in grouped) {
                val winner = group.maxWith(
                    compareBy<VocabScheduleEntity>(
                        { it.reps },
                        { it.lastReview },
                        { if (it.id == canonicalId) 1 else 0 },
                    )
                )
                val refreshedAudio = dict.lookup(winner.foreign)?.audioSrc ?: winner.audioSrc

                val toDelete = group.filter { it.id != canonicalId }
                for (stale in toDelete) {
                    vocabScheduleDao.deleteById(stale.id)
                }

                val hasCanonical = group.any { it.id == canonicalId }
                if (!hasCanonical || winner.id != canonicalId) {
                    vocabScheduleDao.upsertAll(
                        listOf(winner.copy(id = canonicalId, audioSrc = refreshedAudio))
                    )
                } else if (refreshedAudio != winner.audioSrc) {
                    vocabScheduleDao.update(winner.copy(audioSrc = refreshedAudio))
                }
            }
        }
    }

    /**
     * Full local reset: wipes completions, mistakes, kana mastery, the day's quest
     * progress and the profile's learning totals (points, streak, broken streak).
     * The learner's course, theme, daily goal and other preferences are preserved,
     * because the reset dialog only promises learning progress goes back to zero.
     * Curriculum seeds are preserved.
     *
     * The daily-activity wipe is part of the reset, not an oversight: the reset
     * dialog promises that XP goes back to zero, and leaving the day row behind
     * put a learner on 0 points looking at a quest reading 20/30 — so one
     * correct answer later the bar claimed the day was complete at 10 points.
     */
    suspend fun resetAllProgress() = withContext(Dispatchers.IO) {
        database.withTransaction {
            challengeProgressDao.clearProgressForUser(GUEST_USER_ID)
            mistakeDao.clearAllMistakes()
            characterMasteryDao.clearAllMastery()
            dailyActivityDao.clearAllActivity()
            checkpointScoreDao.clearAllScoresForUser(GUEST_USER_ID)
            exerciseTypeStatsDao.clearAllStats()
            vocabScheduleDao.clearAll()
            val current = userProgressDao.getUserProgressDirect(GUEST_USER_ID)
                ?: UserProgressEntity(userId = GUEST_USER_ID)
            userProgressDao.upsertUserProgress(
                current.copy(
                    points = 0,
                    streak = 0,
                    lastActiveDate = java.time.LocalDate.now().toString(),
                    brokenStreak = 0,
                )
            )
            // Restore the 14-card seed deck the schedule started with; clearing
            // vocab_schedule without this left review permanently empty.
            seedInitialVocabSchedule()
        }
    }
    suspend fun exportBackupJson(): String = backupManager.exportBackupJson()

    suspend fun importBackupJson(jsonString: String): Result<Unit> =
        backupManager.importBackupJson(jsonString).onSuccess {
            withContext(Dispatchers.IO) {
                seedInitialVocabSchedule()
                reconcileVocabScheduleOnUpgrade()
                refreshDailyState()
            }
        }

    /**
     * Turns a first correct answer into a review card, so the FSRS schedule grows
     * from what the learner actually answered rather than staying at the hand-written
     * seed of fourteen cards. Recognition and conjugation name one target form;
     * typed blanks would carry the question with its ___ as a meaning, so they,
     * board/story/listen items are skipped.
     */
    private fun vocabCardId(language: String, foreign: String): String =
        "$language:${foreign.trim().lowercase(java.util.Locale.ROOT)}"

    private suspend fun queueVocabCard(challenge: ChallengeEntity) {
        if (challenge.type !in setOf(ChallengeType.SELECT, ChallengeType.CONJUGATE)) return
        val correctOption = lessonDao.getOptionsForChallenge(challenge.id).firstOrNull { it.correct }
        val foreign = correctOption?.text?.takeIf { it.isNotBlank() }
            ?: AnswerGrader.acceptedVariants(challenge.acceptedAnswers).firstOrNull()
            ?: return
        val courseId = lessonDao.getCourseIdForLesson(challenge.lessonId) ?: return
        val language = languageForCourse(courseId)
        val id = vocabCardId(language, foreign)
        if (vocabScheduleDao.getVocabById(id) != null) return
        vocabScheduleDao.insertAll(
            listOf(
                VocabScheduleEntity(
                    id = id,
                    language = language,
                    foreign = foreign.trim(),
                    romaji = correctOption?.romaji,
                    translation = DictionaryIndex.cardTranslation(challenge.question),
                    audioSrc = correctOption?.audioSrc,
                    category = challenge.grammaticalFocus ?: "Lesson vocabulary",
                    difficulty = 5.0,
                    stability = 1.0,
                    state = 0,
                    reps = 0,
                    lapses = 0,
                    lastReview = 0L,
                    due = System.currentTimeMillis(),
                )
            )
        )
    }

    fun getCharacterMastery(): Flow<List<com.openlingo.app.data.local.entities.CharacterMasteryEntity>> =
        characterMasteryDao.getAllMastery().flowOn(Dispatchers.IO)

    suspend fun markCharacterMastered(
        character: String,
        script: String,
    ) = withContext(Dispatchers.IO) {
        val existing = characterMasteryDao.getMasteryDirect(character)
        characterMasteryDao.upsertMastery(
            com.openlingo.app.data.local.entities.CharacterMasteryEntity(
                character = character,
                script = script,
                attempts = (existing?.attempts ?: 0) + 1,
                masteredAt = System.currentTimeMillis(),
            )
        )
    }

    /**
     * Awards character mastery for the kana taught in a lesson.
     * Lesson 200 covers the first five hiragana vowels; lesson 201 covers
     * the か and さ rows.
     */
    suspend fun recordKanaMasteryForLesson(lessonId: Int) = withContext(Dispatchers.IO) {
        when (lessonId) {
            200 -> listOf("あ", "い", "う", "え", "お")
            201 -> listOf("か", "き", "く", "け", "こ", "さ", "し", "す", "せ", "そ")
            else -> return@withContext
        }.forEach { char ->
            if (characterMasteryDao.getMasteryDirect(char) == null) {
                characterMasteryDao.upsertMastery(
                    CharacterMasteryEntity(character = char, script = "HIRAGANA")
                )
            }
        }
    }

    fun getMistakes(courseId: Int): Flow<List<com.openlingo.app.data.local.entities.MistakeEntry>> =
        mistakeDao.getMistakeEntries(courseId).flowOn(Dispatchers.IO)

    fun getExerciseTypeStats(): Flow<List<ExerciseTypeStatsEntity>> =
        exerciseTypeStatsDao.getAllStats().flowOn(Dispatchers.IO)

    fun getMistakeCount(courseId: Int): Flow<Int> =
        mistakeDao.getMistakeCount(courseId).flowOn(Dispatchers.IO)

    private suspend fun seedAllCurricula() {
        // Materialize all lazy payloads and asset-backed example maps BEFORE
        // opening any SQLite writes, so seeding never holds a DB lock during
        // asset I/O or Kotlin object initialization.
        val unitPayloads = BaseCurriculumData.spanishBaseUnits +
            BaseCurriculumData.japaneseBaseUnits +
            ExpandedCurriculumData.spanishExpandedUnits +
            ExpandedCurriculumData.japaneseExpandedUnits +
            AdvancedCurriculumData.spanishAdvancedUnits +
            AdvancedCurriculumData.japaneseAdvancedUnits +
            B1CurriculumData.spanishA2Units +
            B1CurriculumData.spanishB1Units +
            B1CurriculumData.japaneseN4Units +
            JapaneseN4CurriculumData.japaneseN4ExtensionUnits +
            SpanishB2VocabData.spanishB2Units +
            SpanishB2ExtensionVocabData.spanishB2ExtensionUnits +
            SpanishB2StretchVocabData.spanishB2StretchUnits +
            LatinAmericanSpanishData.payloads
        val jaUnitPayloads = (
            JapaneseN3VocabData.japaneseN3Units +
                JapaneseN3ExtensionVocabData.japaneseN3ExtensionUnits +
                JapaneseN3GrowthVocabData.japaneseN3GrowthUnits +
                JapaneseN2VocabData.japaneseN2Units
            ).map { JapaneseExampleSentences.attach(it, japaneseExamples) }
        val jaLessonPayloads = (
            JapaneseN5VocabData.payloads +
                JapaneseN5ReadingData.payloads +
                JapaneseN4VocabData.payloads +
                JapaneseN4ReadingData.payloads
            ).map { JapaneseExampleSentences.attach(it, japaneseExamples) }
        val supplemental: List<ReadingUnitPayload> = SpanishReadingA1A2Data.payloads +
            SpanishA1A2VocabData.payloads + SpanishReadingA1A2MoreData.payloads +
            SpanishA2GrammarData.payloads + SpanishB1VocabData.payloads +
            SpanishB1ReadingData.payloads + SpanishB1GrammarData.payloads

        // Write without holding one giant Room withTransaction across 120k+ rows:
        // on Android SQLite/Room 2.8.5, wrapping bulk suspend inserts + clears in
        // a single withTransaction deadlocked SQLiteConnectionPool and starved UI
        // Flow reads indefinitely. Replace-on-conflict keeps data readable throughout,
        // and stale IDs are pruned immediately afterwards.
        val allUnitPayloads = unitPayloads + jaUnitPayloads
        val allLessonPayloads = jaLessonPayloads + supplemental
        courseDao.insertCourses(
            listOf(
                CourseEntity(id = 1, title = "Castilian Spanish (Spain)", imageSrc = "🇪🇸"),
                CourseEntity(id = 2, title = "Japanese", imageSrc = "🇯🇵"),
                LatinAmericanSpanishData.course,
            )
        )
        for (payload in allUnitPayloads) {
            insertUnitPayload(payload)
        }
        for (payload in allLessonPayloads) {
            insertLessonPayload(payload)
        }

        // Prune removed curriculum rows from older app versions so orphan cleanup
        // for challenge_progress/mistakes works accurately.
        val validUnitIds = allUnitPayloads.map { it.unit.id }.toSet()
        val validLessonIds = buildSet {
            allUnitPayloads.forEach { p -> p.lessons.forEach { add(it.id) } }
            allLessonPayloads.forEach { p -> p.lessons.forEach { add(it.id) } }
        }
        val validChallengeIds = buildSet {
            allUnitPayloads.forEach { p -> p.challenges.forEach { add(it.id) } }
            allLessonPayloads.forEach { p -> p.challenges.forEach { add(it.id) } }
        }
        val existingChallengeIds = loadAllChallengesPaged().map { it.id }
        val staleChallengeIds = existingChallengeIds.filter { it !in validChallengeIds }
        if (staleChallengeIds.isNotEmpty()) {
            staleChallengeIds.chunked(SQL_IN_CHUNK).forEach { chunk ->
                lessonDao.deleteOptionsForChallenges(chunk)
                lessonDao.deleteChallengesByIds(chunk)
            }
        }
        val existingLessonIds = validUnitIds.chunked(SQL_IN_CHUNK).flatMap { chunk ->
            courseDao.getLessonIdsForUnits(chunk)
        }
        val staleLessonIds = existingLessonIds.filter { it !in validLessonIds }
        if (staleLessonIds.isNotEmpty()) {
            staleLessonIds.chunked(SQL_IN_CHUNK).forEach { chunk ->
                courseDao.deleteLessonsByIds(chunk)
            }
        }
    }

    private suspend fun insertUnitPayload(payload: UnitPayload) {
        courseDao.insertUnits(listOf(payload.unit))
        insertLessonPayload(payload.lessons, payload.passages, payload.challenges, payload.options)
    }

    private suspend fun insertLessonPayload(payload: ReadingUnitPayload) {
        insertLessonPayload(payload.lessons, payload.passages, payload.challenges, payload.options)
    }

    private suspend fun insertLessonPayload(
        lessons: List<LessonEntity>,
        passages: List<ReadingPassageEntity>,
        challenges: List<ChallengeEntity>,
        options: List<ChallengeOptionEntity>,
    ) {
        courseDao.insertLessons(lessons)
        lessonDao.insertReadingPassages(passages)
        lessonDao.insertChallenges(challenges)
        lessonDao.insertOptions(options)
    }

    /**
     * Retrieves all challenges for the given unit IDs, with options loaded.
     */
    suspend fun getChallengesForUnits(unitIds: List<Int>): List<ChallengeWithOptions> =
        withContext(Dispatchers.IO) {
            val challenges = lessonDao.getChallengesForUnits(unitIds)
            val optionsByChallenge = loadOptionsByChallenge(challenges)
            val passagesByChallenge = loadPassagesByChallenge(challenges)
            challenges.map { challenge ->
                ChallengeWithOptions(
                    challenge = challenge,
                    options = optionsByChallenge[challenge.id].orEmpty(),
                    isCompleted = false,
                    passage = passagesByChallenge[challenge.id],
                )
            }
        }

    /**
     * Challenges by ID, with options loaded. Used by the words-met derivation,
     * which reacts to every newly completed challenge and must not reload
     * every unit's challenges to do it.
     */
    suspend fun getChallengesWithOptionsByIds(ids: Collection<Int>): List<ChallengeWithOptions> =
        withContext(Dispatchers.IO) {
            if (ids.isEmpty()) return@withContext emptyList()
            val challenges = loadChallengesByIds(ids)
            val optionsByChallenge = loadOptionsByChallenge(challenges)
            val passagesByChallenge = loadPassagesByChallenge(challenges)
            challenges.map { challenge ->
                ChallengeWithOptions(
                    challenge = challenge,
                    options = optionsByChallenge[challenge.id].orEmpty(),
                    isCompleted = false,
                    passage = passagesByChallenge[challenge.id],
                )
            }
        }

    /**
     * Retrieves the held-out challenges for the given unit IDs, with options loaded.
     *
     * These rows are seeded with the rest of the curriculum but are excluded from
     * [getChallengesForLesson] and [getChallengesForUnits], so a checkpoint can
     * assess a grammar structure the learner was taught without re-testing the exact
     * sentences they memorised.
     */
    suspend fun getHeldOutChallengesForUnits(unitIds: List<Int>): List<ChallengeWithOptions> =
        withContext(Dispatchers.IO) {
            val challenges = lessonDao.getHeldOutChallengesForUnits(unitIds)
            val optionsByChallenge = loadOptionsByChallenge(challenges)
            val passagesByChallenge = loadPassagesByChallenge(challenges)
            challenges.map { challenge ->
                ChallengeWithOptions(
                    challenge = challenge,
                    options = optionsByChallenge[challenge.id].orEmpty(),
                    isCompleted = false,
                    passage = passagesByChallenge[challenge.id],
                )
            }
        }

    /** IDs are chunked so no query exceeds SQLite's bind-variable limit on older Android. */
    private suspend fun loadChallengesByIds(ids: Collection<Int>): List<ChallengeEntity> =
        ids.distinct().chunked(SQL_IN_CHUNK)
            .flatMap { lessonDao.getChallengesByIds(it) }
            .sortedWith(compareBy({ it.lessonId }, { it.orderIndex }))

    /** Options for [challenges], chunked to stay under SQLite's bind-variable limit. */
    private suspend fun loadOptionsByChallenge(
        challenges: List<ChallengeEntity>,
    ): Map<Int, List<ChallengeOptionEntity>> {
        if (challenges.isEmpty()) return emptyMap()
        return challenges.map { it.id }.chunked(SQL_IN_CHUNK)
            .flatMap { lessonDao.getOptionsForChallenges(it) }
            .groupBy { it.challengeId }
    }

    /** One query for the reading passages linked to [challenges], keyed by challenge id. */
    private suspend fun loadPassagesByChallenge(
        challenges: List<ChallengeEntity>,
    ): Map<Int, ReadingPassageEntity> {
        val passageIds = challenges.mapNotNull { it.passageId }.distinct()
        if (passageIds.isEmpty()) return emptyMap()
        val byId = passageIds.chunked(SQL_IN_CHUNK)
            .flatMap { lessonDao.getReadingPassagesByIds(it) }
            .associateBy { it.id }
        return challenges.mapNotNull { challenge ->
            byId[challenge.passageId]?.let { challenge.id to it }
        }.toMap()
    }

    /**
     * Saves a checkpoint assessment score.
     */
    suspend fun saveCheckpointScore(
        userId: String,
        courseId: Int,
        level: String,
        correct: Int,
        total: Int,
    ) = withContext(Dispatchers.IO) {
        checkpointScoreDao.insert(
            CheckpointScoreEntity(
                userId = userId,
                courseId = courseId,
                level = level,
                correct = correct,
                total = total,
            )
        )
    }

    /** Persists a local skills-check snapshot (level key "SKILLS") alongside checkpoint scores. */
    suspend fun saveSkillCheckScore(
        userId: String,
        courseId: Int,
        correct: Int,
        total: Int,
    ) = saveCheckpointScore(userId, courseId, SKILL_CHECK_LEVEL, correct, total)

    fun observeSkillCheckScore(userId: String, courseId: Int) =
        checkpointScoreDao.getLatestScore(userId, courseId, SKILL_CHECK_LEVEL)

    /** Persists one formal skills-check section score, e.g. level "B1:READING". */
    suspend fun saveSkillSectionScore(
        userId: String,
        courseId: Int,
        band: String,
        section: String,
        correct: Int,
        total: Int,
    ) {
        if (total <= 0) return
        saveCheckpointScore(userId, courseId, "$band:$section", correct, total)
    }

    /** Latest formal skills/mock score for one level key such as "B1:MOCK". */
    fun observeSkillBandScore(userId: String, courseId: Int, levelKey: String) =
        checkpointScoreDao.getLatestScore(userId, courseId, levelKey)

    /** Latest score per formal-skill level key (e.g. "A1:READING") for one course. */
    fun observeSkillBandScores(userId: String, courseId: Int): Flow<Map<String, CheckpointScoreEntity>> =
        checkpointScoreDao.getAllScores(userId, courseId).map { rows ->
            rows.filter { ':' in it.level }
                .groupBy { it.level }
                .mapValues { (_, attempts) -> attempts.maxWithOrNull(compareBy({ it.timestamp }, { it.id }))!! }
        }

    /** Best-ever stars per band for [courseId], derived from every stored attempt. */
    fun observeLevelScores(userId: String, courseId: Int): Flow<Map<String, Int>> =
        checkpointScoreDao.getAllScores(userId, courseId)
            .map { rows ->
                rows.groupBy { it.level }
                    .mapValues { (_, attempts) -> LevelStars.bestStars(attempts.map { it.correct to it.total }) }
            }

    /** Wipes every stored attempt at one band so its star standing restarts from zero. */
    suspend fun resetLevelScores(userId: String, courseId: Int, level: String) =
        withContext(Dispatchers.IO) { checkpointScoreDao.deleteScoresForLevel(userId, courseId, level) }

    /**
     * Queues missed challenge IDs into the mistakes table for focused practice.
     */
    suspend fun queueMistakes(missedChallengeIds: List<Int>) =
        withContext(Dispatchers.IO) {
            for (challengeId in missedChallengeIds) {
                val lessonId = lessonDao.getChallengeById(challengeId)?.lessonId ?: -1
                mistakeDao.upsertMistake(
                    MistakeEntity(
                        challengeId = challengeId,
                        lessonId = lessonId,
                        timestamp = System.currentTimeMillis(),
                    )
                )
            }
        }

    private suspend fun seedInitialVocabSchedule() {
        if (vocabScheduleDao.getTotalCount() > 0) return
        val initialItems = listOf(
            VocabScheduleEntity(vocabCardId("es", "Hola"), "es", "Hola", null, "Hello", "asset:///audio/es/hola.ogg", "Spanish Essentials"),
            VocabScheduleEntity(vocabCardId("es", "Buenos días"), "es", "Buenos días", null, "Good morning", "asset:///audio/es/buenos_dias.ogg", "Spanish Essentials"),
            VocabScheduleEntity(vocabCardId("es", "Gracias"), "es", "Gracias", null, "Thank you", "asset:///audio/es/gracias.ogg", "Spanish Essentials"),
            VocabScheduleEntity(vocabCardId("es", "Un café, por favor"), "es", "Un café, por favor", null, "A coffee, please", "asset:///audio/es/un_cafe_por_favor.ogg", "Food & Dining"),
            VocabScheduleEntity(vocabCardId("es", "La cuenta, por favor"), "es", "La cuenta, por favor", null, "The bill, please", "asset:///audio/es/la_cuenta.ogg", "Food & Dining"),
            VocabScheduleEntity(vocabCardId("es", "Yo hablo español"), "es", "Yo hablo español", null, "I speak Spanish", "asset:///audio/es/yo_hablo_espanol.ogg", "Action Verbs"),
            VocabScheduleEntity(vocabCardId("es_mx", "Hola"), "es_mx", "Hola", null, "Hello", "asset:///audio/es_mx/vocab_hola.ogg", "Spanish Essentials"),
            VocabScheduleEntity(vocabCardId("es_mx", "Buenos días"), "es_mx", "Buenos días", null, "Good morning", "asset:///audio/es_mx/vocab_buenos_diias.ogg", "Spanish Essentials"),
            VocabScheduleEntity(vocabCardId("es_mx", "Gracias"), "es_mx", "Gracias", null, "Thank you", "asset:///audio/es_mx/vocab_gracias.ogg", "Spanish Essentials"),
            VocabScheduleEntity(vocabCardId("es_mx", "Por favor"), "es_mx", "Por favor", null, "Please", "asset:///audio/es_mx/vocab_por_favor.ogg", "Spanish Essentials"),
            VocabScheduleEntity(vocabCardId("es_mx", "Café"), "es_mx", "Café", null, "Coffee", "asset:///audio/es_mx/vocab_cafee.ogg", "Food & Dining"),
            VocabScheduleEntity(vocabCardId("es_mx", "Agua"), "es_mx", "Agua", null, "Water", "asset:///audio/es_mx/vocab_agua.ogg", "Food & Dining"),
            VocabScheduleEntity(vocabCardId("ja", "こんにちは"), "ja", "こんにちは", "Konnichiwa", "Hello / Good day", "asset:///audio/ja/konnichiwa.ogg", "Japanese Greetings"),
            VocabScheduleEntity(vocabCardId("ja", "おはようございます"), "ja", "おはようございます", "Ohayou gozaimasu", "Good morning", "asset:///audio/ja/ohayou.ogg", "Japanese Greetings"),
            VocabScheduleEntity(vocabCardId("ja", "お水"), "ja", "お水", "Mizu", "Water", "asset:///audio/ja/mizu.ogg", "Food & Refreshments"),
            VocabScheduleEntity(vocabCardId("ja", "コーヒー"), "ja", "コーヒー", "Koohii", "Coffee", "asset:///audio/ja/koohii.ogg", "Katakana Loanwords"),
            VocabScheduleEntity(vocabCardId("ja", "パン"), "ja", "パン", "Pan", "Bread", "asset:///audio/ja/pan.ogg", "Katakana Loanwords"),
            VocabScheduleEntity(vocabCardId("ja", "たべます"), "ja", "たべます", "Tabemasu", "To eat", "asset:///audio/ja/tabemasu.ogg", "Daily Verbs"),
            VocabScheduleEntity(vocabCardId("ja", "のみます"), "ja", "のみます", "Nomimasu", "To drink", "asset:///audio/ja/nomimasu.ogg", "Daily Verbs"),
            VocabScheduleEntity(vocabCardId("ja", "すみません"), "ja", "すみません", "Sumimasen", "Excuse me / Sorry", "asset:///audio/ja/sumimasen.ogg", "Polite Expressions"),
        )
        vocabScheduleDao.insertAll(initialItems)
    }

    fun getDueVocab(language: String): Flow<List<VocabScheduleEntity>> =
        combine(clockFlow, vocabScheduleDao.getVocabForLanguage(language)) { now, cards ->
            cards.filter { it.due <= now }
        }.flowOn(Dispatchers.IO)

    fun getDueVocabCount(language: String): Flow<Int> =
        combine(clockFlow, vocabScheduleDao.getVocabForLanguage(language)) { now, cards ->
            cards.count { it.due <= now }
        }.flowOn(Dispatchers.IO)

    fun getAllVocab(language: String): Flow<List<VocabScheduleEntity>> {
        return vocabScheduleDao.getVocabForLanguage(language)
    }

    /**
     * WI-11: builds the offline dictionary from the tables that are already
     * here — seeded challenges with their options, plus the FSRS vocabulary
     * the Practice tab reviews.
     *
     * When [courseId] is provided, only that course's challenges, options, and
     * matching `vocab_schedule` language are indexed so Course 1 and Course 3
     * never overwrite each other's regional audio.
     */
    suspend fun loadDictionary(courseId: Int? = null): Dictionary = withContext(Dispatchers.IO) {
        val language = courseId?.let(::languageForCourse)
        val vocab = if (language != null) {
            vocabScheduleDao.getVocabForLanguageDirect(language)
        } else {
            vocabScheduleDao.getAllVocabDirect()
        }
        DictionaryIndex.build(
            challenges = loadAllChallengesPaged(courseId),
            options = loadAllOptionsPaged(courseId),
            vocab = vocab,
            language = language,
        )
    }

    private suspend fun loadAllChallengesPaged(courseId: Int? = null): List<ChallengeEntity> {
        val all = ArrayList<ChallengeEntity>()
        var afterId = Int.MIN_VALUE
        while (true) {
            val page = if (courseId != null) {
                lessonDao.getChallengesForCoursePage(courseId, afterId, CHALLENGE_PAGE_SIZE)
            } else {
                lessonDao.getChallengesPage(afterId, CHALLENGE_PAGE_SIZE)
            }
            if (page.isEmpty()) break
            all.addAll(page)
            if (page.size < CHALLENGE_PAGE_SIZE) break
            afterId = page.last().id
        }
        return all
    }

    private suspend fun loadAllOptionsPaged(courseId: Int? = null): List<ChallengeOptionEntity> {
        val all = ArrayList<ChallengeOptionEntity>()
        var afterId = Int.MIN_VALUE
        while (true) {
            val page = if (courseId != null) {
                lessonDao.getOptionsForCoursePage(courseId, afterId, OPTION_PAGE_SIZE)
            } else {
                lessonDao.getOptionsPage(afterId, OPTION_PAGE_SIZE)
            }
            if (page.isEmpty()) break
            all.addAll(page)
            if (page.size < OPTION_PAGE_SIZE) break
            afterId = page.last().id
        }
        return all
    }

    suspend fun reviewVocab(item: VocabScheduleEntity, rating: Int) = withContext(Dispatchers.IO) {
        val updated = FsrsScheduler.schedule(item, rating)
        vocabScheduleDao.update(updated)
    }
}
