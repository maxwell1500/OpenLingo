package com.openlingo.app.data.repository

import androidx.room.withTransaction
import com.openlingo.app.data.fsrs.FsrsScheduler
import com.openlingo.app.data.local.OpenLingoDatabase
import com.openlingo.app.data.local.entities.CharacterMasteryEntity
import com.openlingo.app.data.local.entities.ExerciseTypeStatsEntity
import com.openlingo.app.data.local.entities.MistakeEntity
import com.openlingo.app.data.local.entities.UserProgressEntity
import com.openlingo.app.data.local.entities.VocabScheduleEntity
import com.openlingo.app.data.local.models.BackupJson
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.data.local.models.CharacterMasteryBackup
import com.openlingo.app.data.local.models.CheckpointScoreBackup
import com.openlingo.app.data.local.models.DailyActivityBackup
import com.openlingo.app.data.local.models.MistakeBackup
import com.openlingo.app.data.local.models.OpenLingoBackup
import com.openlingo.app.data.local.models.UserProgressBackup
import com.openlingo.app.data.local.models.VocabScheduleBackup
import com.openlingo.app.ui.theme.ThemeAccent
import com.openlingo.app.ui.theme.ThemeMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Backup export/import, split out of [LocalProgressRepository] (god-file
 * split): the JSON round-trip over every progress table, transactional on
 * import. The repository keeps the public API and delegates here.
 */
internal class BackupManager(
    private val database: OpenLingoDatabase,
    private val markChallengeCompletedOnce: suspend (Int) -> Unit,
) {
    private val userProgressDao = database.userProgressDao()
    private val challengeProgressDao = database.challengeProgressDao()
    private val characterMasteryDao = database.characterMasteryDao()
    private val mistakeDao = database.mistakeDao()
    private val dailyActivityDao = database.dailyActivityDao()
    private val checkpointScoreDao = database.checkpointScoreDao()
    private val vocabScheduleDao = database.vocabScheduleDao()
    private val exerciseTypeStatsDao = database.exerciseTypeStatsDao()

    private companion object {
        const val GUEST_USER_ID = LocalProgressRepository.GUEST_USER_ID
        val VALID_LANGUAGES = setOf("es", "es_mx", "ja")
        val VALID_THEME_ACCENTS = ThemeAccent.entries.map { it.name }.toSet()
        val VALID_THEME_MODES = ThemeMode.entries.map { it.name }.toSet()
        val VALID_CHALLENGE_TYPES = ChallengeType.entries.map { it.rawValue }.toSet()
        const val MAX_USER_NAME_LENGTH = 100
        const val MAX_DAILY_XP = 1_000_000
    }
    /**
     * Exports complete offline user progress to a structured JSON string.
     */
    suspend fun exportBackupJson(): String = withContext(Dispatchers.IO) {
        val user = userProgressDao.getUserProgressDirect(GUEST_USER_ID)
        val userBackup = user?.let {
            UserProgressBackup(
                points = it.points,
                streak = it.streak,
                lastActiveDate = it.lastActiveDate,
                showRomaji = it.showRomaji,
                soundEnabled = it.soundEnabled,
                hapticsEnabled = it.hapticsEnabled,
                themeAccent = it.themeAccent,
                themeMode = it.themeMode,
                dailyQuestGoal = it.dailyQuestGoal,
                activeCourseId = it.activeCourseId,
                brokenStreak = it.brokenStreak,
                onboardingSeen = it.onboardingSeen,
                userName = it.userName,
            )
        }
        val completed = challengeProgressDao.getCompletedChallengeIdsDirect(GUEST_USER_ID)
        val mastery = characterMasteryDao.getAllMasteryDirect().map {
            CharacterMasteryBackup(it.character, it.script, it.attempts, it.masteredAt)
        }
        val mistakes = mistakeDao.getAllMistakesDirect().map {
            MistakeBackup(it.challengeId, it.lessonId, it.timestamp)
        }
        val daily = dailyActivityDao.getAllDailyActivityDirect().map {
            DailyActivityBackup(it.date, it.xp)
        }
        val checkpoints = checkpointScoreDao.getAllScoresDirect(GUEST_USER_ID).map {
            CheckpointScoreBackup(it.courseId, it.level, it.correct, it.total, it.timestamp)
        }
        val vocab = vocabScheduleDao.getAllVocabDirect().map {
            VocabScheduleBackup(
                id = it.id,
                language = it.language,
                foreign = it.foreign,
                romaji = it.romaji,
                translation = it.translation,
                audioSrc = it.audioSrc,
                category = it.category,
                difficulty = it.difficulty,
                stability = it.stability,
                reps = it.reps,
                lapses = it.lapses,
                state = it.state,
                lastReview = it.lastReview,
                due = it.due,
            )
        }
        val stats = exerciseTypeStatsDao.getAllStatsDirect().map {
            com.openlingo.app.data.local.models.ExerciseTypeStatsBackup(it.type, it.attempts, it.correct)
        }
        val backup = OpenLingoBackup(
            userProgress = userBackup,
            completedChallengeIds = completed,
            characterMastery = mastery,
            mistakes = mistakes,
            dailyActivity = daily,
            checkpointScores = checkpoints,
            vocabSchedule = vocab,
            exerciseTypeStats = stats,
        )
        BackupJson.format.encodeToString(OpenLingoBackup.serializer(), backup)
    }

    /**
     * Restores offline progress from a valid OpenLingo backup JSON string.
     */
    suspend fun importBackupJson(jsonString: String): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            require(jsonString.length <= 5_000_000) { "backup too large" }
            val backup = BackupJson.format.decodeFromString(OpenLingoBackup.serializer(), jsonString)
            val progress = backup.userProgress
            require((progress?.points ?: 0) in 0..10_000_000) { "backup points out of range" }
            require(progress == null || progress.streak in 0..1_000_000) {
                "backup streak must be in 0..1000000"
            }
            require(progress == null || progress.brokenStreak in 0..1_000_000) {
                "backup brokenStreak must be in 0..1000000"
            }
            require(progress == null || progress.activeCourseId in 1..3) {
                "backup activeCourseId must be 1, 2 or 3"
            }
            require(progress == null || progress.dailyQuestGoal in LocalProgressRepository.DAILY_QUEST_XP_OPTIONS) {
                "backup daily goal must be one of ${LocalProgressRepository.DAILY_QUEST_XP_OPTIONS}"
            }
            require(backup.version in 1..2) { "unsupported backup version ${backup.version}" }
            require(progress == null || runCatching { java.time.LocalDate.parse(progress.lastActiveDate) }.isSuccess) {
                "backup lastActiveDate is not a valid date"
            }
            require(progress == null || progress.userName == null || progress.userName.length <= MAX_USER_NAME_LENGTH) {
                "backup userName exceeds $MAX_USER_NAME_LENGTH characters"
            }
            require(progress == null || progress.themeAccent in VALID_THEME_ACCENTS) {
                "backup contains unknown themeAccent"
            }
            require(progress == null || progress.themeMode in VALID_THEME_MODES) {
                "backup contains unknown themeMode"
            }
            val seenVocabIds = HashSet<String>(backup.vocabSchedule.size)
            require(backup.vocabSchedule.all {
                it.id.isNotBlank() &&
                    it.foreign.isNotBlank() &&
                    it.translation.isNotBlank() &&
                    it.language in VALID_LANGUAGES &&
                    seenVocabIds.add(it.id) &&
                    it.difficulty.isFinite() && it.stability.isFinite() &&
                    it.difficulty in 1.0..10.0 && it.stability > 0.0 &&
                    it.stability <= FsrsScheduler.MAX_INTERVAL_DAYS &&
                    it.reps >= 0 && it.lapses >= 0 && it.state in 0..3
            }) {
                "backup contains invalid FSRS values"
            }
            require(backup.exerciseTypeStats.all {
                it.type in VALID_CHALLENGE_TYPES && it.attempts >= 0 && it.correct in 0..it.attempts
            }) {
                "backup exercise stats are invalid"
            }
            require(backup.checkpointScores.all {
                it.courseId in 1..3 && it.level.isNotBlank() && it.total >= 0 && it.correct in 0..it.total
            }) {
                "backup checkpoint scores are invalid"
            }
            val seenActivityDates = HashSet<String>(backup.dailyActivity.size)
            require(backup.dailyActivity.all {
                it.xp in 0..MAX_DAILY_XP &&
                    runCatching { java.time.LocalDate.parse(it.date) }.isSuccess &&
                    seenActivityDates.add(it.date)
            }) { "backup daily activity is invalid" }
            require(backup.characterMastery.all { it.attempts >= 0 }) {
                "backup character mastery attempts cannot be negative"
            }
            // One transaction: a failed or interrupted restore must leave the
            // previous progress intact, not half-cleared.
            database.withTransaction {

            backup.userProgress?.let { u ->
                val current = userProgressDao.getUserProgressDirect(GUEST_USER_ID)
                userProgressDao.upsertUserProgress(
                    UserProgressEntity(
                        userId = GUEST_USER_ID,
                        userName = u.userName ?: current?.userName ?: "Guest Learner",
                        activeCourseId = u.activeCourseId,
                        points = u.points,
                        streak = u.streak,
                        lastActiveDate = u.lastActiveDate,
                        showRomaji = u.showRomaji,
                        soundEnabled = u.soundEnabled,
                        hapticsEnabled = u.hapticsEnabled,
                        themeAccent = u.themeAccent,
                        themeMode = u.themeMode,
                        dailyQuestGoal = u.dailyQuestGoal,
                        brokenStreak = u.brokenStreak,
                        onboardingSeen = u.onboardingSeen,
                    )
                )
            }

            challengeProgressDao.clearProgressForUser(GUEST_USER_ID)
            backup.completedChallengeIds.forEach { id ->
                markChallengeCompletedOnce(id)
            }

            characterMasteryDao.clearAllMastery()
            backup.characterMastery.forEach { m ->
                characterMasteryDao.upsertMastery(
                    CharacterMasteryEntity(
                        character = m.character,
                        script = m.script,
                        attempts = m.attempts,
                        masteredAt = m.masteredAt,
                    )
                )
            }

            mistakeDao.clearAllMistakes()
            backup.mistakes.forEach { mist ->
                mistakeDao.upsertMistake(
                    MistakeEntity(
                        challengeId = mist.challengeId,
                        lessonId = mist.lessonId,
                        timestamp = mist.timestamp,
                    )
                )
            }

            // An import restores an absolute total, not a delta. `addXp` is the
            // answering path's accumulator, so restoring through it added the
            // exported XP on top of the row that was already there: a learner
            // who reset and then restored ended up with double the day's XP and
            // a quest reading higher than the points they actually have. The
            // table is replaced wholesale, like mistakes, mastery and
            // checkpoints above it.
            dailyActivityDao.clearAllActivity()
            backup.dailyActivity.forEach { d ->
                dailyActivityDao.putDay(
                    com.openlingo.app.data.local.entities.DailyActivityEntity(d.date, d.xp),
                )
            }

            checkpointScoreDao.clearAllScoresForUser(GUEST_USER_ID)
            backup.checkpointScores.forEach { cp ->
                checkpointScoreDao.insert(
                    com.openlingo.app.data.local.entities.CheckpointScoreEntity(
                        userId = GUEST_USER_ID,
                        courseId = cp.courseId,
                        level = cp.level,
                        correct = cp.correct,
                        total = cp.total,
                        timestamp = cp.timestamp,
                    )
                )
            }

            // The deck is replaced, not merged: auto-created cards from later
            // lessons must not survive a restore of an older backup.
            vocabScheduleDao.clearAll()
            backup.vocabSchedule.map { vs ->
                VocabScheduleEntity(
                    id = vs.id,
                    language = vs.language,
                    foreign = vs.foreign,
                    romaji = vs.romaji,
                    translation = com.openlingo.app.dictionary.DictionaryIndex.cardTranslation(vs.translation),
                    audioSrc = vs.audioSrc,
                    category = vs.category,
                    difficulty = vs.difficulty,
                    stability = vs.stability,
                    reps = vs.reps,
                    lapses = vs.lapses,
                    state = vs.state,
                    lastReview = vs.lastReview,
                    due = vs.due,
                )
            }.let { cards -> if (cards.isNotEmpty()) vocabScheduleDao.upsertAll(cards) }

            exerciseTypeStatsDao.clearAllStats()
            backup.exerciseTypeStats.forEach { s ->
                exerciseTypeStatsDao.upsertStats(
                    ExerciseTypeStatsEntity(type = s.type, attempts = s.attempts, correct = s.correct),
                )
            }
            // Drop restored rows whose challengeId no longer exists in the seeded curriculum.
            challengeProgressDao.deleteOrphanedProgress()
            mistakeDao.deleteOrphanedMistakes()
            }
        }
    }

}
