package com.openlingo.app.data.local
import android.content.Context
import androidx.annotation.VisibleForTesting
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.openlingo.app.data.local.dao.CheckpointScoreDao
import com.openlingo.app.data.local.dao.CharacterMasteryDao
import com.openlingo.app.data.local.dao.ChallengeProgressDao
import com.openlingo.app.data.local.dao.DailyActivityDao
import com.openlingo.app.data.local.dao.CourseDao
import com.openlingo.app.data.local.dao.LessonDao
import com.openlingo.app.data.local.dao.MistakeDao
import com.openlingo.app.data.local.dao.UserProgressDao
import com.openlingo.app.data.local.dao.VocabScheduleDao
import com.openlingo.app.data.local.dao.ExerciseTypeStatsDao
import com.openlingo.app.data.local.entities.CheckpointScoreEntity
import com.openlingo.app.data.local.entities.CharacterMasteryEntity
import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.ChallengeProgressEntity
import com.openlingo.app.data.local.entities.DailyActivityEntity
import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.MistakeEntity
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.data.local.entities.UserProgressEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.entities.VocabScheduleEntity
import com.openlingo.app.data.local.entities.ExerciseTypeStatsEntity
import com.openlingo.app.data.local.models.ChallengeType
@Database(
    entities = [
        CourseEntity::class,
        UnitEntity::class,
        LessonEntity::class,
        ChallengeEntity::class,
        ChallengeOptionEntity::class,
        UserProgressEntity::class,
        ChallengeProgressEntity::class,
        DailyActivityEntity::class,
        CharacterMasteryEntity::class,
        MistakeEntity::class,
        CheckpointScoreEntity::class,
        VocabScheduleEntity::class,
        ExerciseTypeStatsEntity::class,
        ReadingPassageEntity::class,
    ],
    version = 20,
    exportSchema = true,
)
abstract class OpenLingoDatabase : RoomDatabase() {

    abstract fun courseDao(): CourseDao
    abstract fun lessonDao(): LessonDao
    abstract fun userProgressDao(): UserProgressDao
    abstract fun challengeProgressDao(): ChallengeProgressDao
    abstract fun characterMasteryDao(): CharacterMasteryDao
    abstract fun mistakeDao(): MistakeDao
    abstract fun dailyActivityDao(): DailyActivityDao
    abstract fun checkpointScoreDao(): CheckpointScoreDao
    abstract fun vocabScheduleDao(): VocabScheduleDao
    abstract fun exerciseTypeStatsDao(): ExerciseTypeStatsDao

    companion object {
        @Volatile
        private var INSTANCE: OpenLingoDatabase? = null

        val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `character_mastery` (" +
                        "`character` TEXT NOT NULL, `script` TEXT NOT NULL, " +
                        "`attempts` INTEGER NOT NULL, `masteredAt` INTEGER NOT NULL, " +
                        "PRIMARY KEY(`character`))"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `mistakes` (" +
                        "`challengeId` INTEGER NOT NULL, `lessonId` INTEGER NOT NULL, " +
                        "`timestamp` INTEGER NOT NULL, PRIMARY KEY(`challengeId`))"
                )
            }
        }

        val MIGRATION_5_6 = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `user_progress` ADD COLUMN `soundEnabled` INTEGER NOT NULL DEFAULT 1")
                db.execSQL("ALTER TABLE `user_progress` ADD COLUMN `hapticsEnabled` INTEGER NOT NULL DEFAULT 1")
                db.execSQL("ALTER TABLE `user_progress` ADD COLUMN `onboardingSeen` INTEGER NOT NULL DEFAULT 0")
            }
        }
        val MIGRATION_6_7 = object : Migration(6, 7) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `user_progress` ADD COLUMN `brokenStreak` INTEGER NOT NULL DEFAULT 0")
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `daily_activity` (" +
                        "`date` TEXT NOT NULL, `xp` INTEGER NOT NULL, PRIMARY KEY(`date`))"
                )
            }
        }

        val MIGRATION_7_8 = object : Migration(7, 8) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `user_progress` ADD COLUMN `themeAccent` TEXT NOT NULL DEFAULT 'TEAL'")
            }
        }

        val MIGRATION_8_9 = object : Migration(8, 9) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `user_progress` ADD COLUMN `themeMode` TEXT NOT NULL DEFAULT 'SYSTEM'")
            }
        }

        val MIGRATION_9_10 = object : Migration(9, 10) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `checkpoint_scores` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`userId` TEXT NOT NULL, `courseId` INTEGER NOT NULL, " +
                        "`level` TEXT NOT NULL, `correct` INTEGER NOT NULL, " +
                        "`total` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL)"
                )
            }
        }

        val MIGRATION_10_11 = object : Migration(10, 11) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `vocab_schedule` (" +
                        "`id` TEXT NOT NULL, `language` TEXT NOT NULL, " +
                        "`foreign` TEXT NOT NULL, `romaji` TEXT, " +
                        "`translation` TEXT NOT NULL, `audioSrc` TEXT, " +
                        "`category` TEXT NOT NULL, `difficulty` REAL NOT NULL, " +
                        "`stability` REAL NOT NULL, `reps` INTEGER NOT NULL, " +
                        "`lapses` INTEGER NOT NULL, `state` INTEGER NOT NULL, " +
                        "`lastReview` INTEGER NOT NULL, `due` INTEGER NOT NULL, " +
                        "PRIMARY KEY(`id`))"
                )
            }
        }

        val MIGRATION_11_12 = object : Migration(11, 12) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `exercise_type_stats` (" +
                        "`type` TEXT NOT NULL, `attempts` INTEGER NOT NULL, " +
                        "`correct` INTEGER NOT NULL, PRIMARY KEY(`type`))"
                )
            }
        }

        val MIGRATION_12_13 = object : Migration(12, 13) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `challenges` ADD COLUMN `grammaticalFocus` TEXT")
                db.execSQL("ALTER TABLE `challenges` ADD COLUMN `ruleText` TEXT")
                db.execSQL("ALTER TABLE `challenges` ADD COLUMN `acceptedAnswers` TEXT")
                db.execSQL("ALTER TABLE `challenge_options` ADD COLUMN `errorTag` TEXT")
            }
        }

        /**
         * WI-08: marks a challenge as a held-out checkpoint item. Existing rows default to 0
         * (on the lesson path), so an upgrade never silently moves taught content out of a
         * lesson and into the checkpoint pool.
         */
        val MIGRATION_13_14 = object : Migration(13, 14) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `challenges` ADD COLUMN `heldOut` INTEGER NOT NULL DEFAULT 0")
            }
        }

        /**
         * WI-13: turns the daily quest XP target into a user setting. Existing
         * rows land on 30, the value that was previously a compile-time
         * constant, so an upgrade leaves every learner's quest exactly as it
         * was until they pick a goal themselves.
         */
        val MIGRATION_14_15 = object : Migration(14, 15) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `user_progress` ADD COLUMN `dailyQuestGoal` INTEGER NOT NULL DEFAULT 30")
            }
        }

        /**
         * Adds the unique (userId, challengeId) index on challenge_progress.
         * Existing duplicates are collapsed first (keeping the lowest row id),
         * because the old delete-then-insert path could leave more than one
         * row per user + challenge and the index cannot be created over them.
         */
        val MIGRATION_15_16 = object : Migration(15, 16) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "DELETE FROM `challenge_progress` WHERE `id` NOT IN " +
                        "(SELECT MIN(`id`) FROM `challenge_progress` GROUP BY `userId`, `challengeId`)"
                )
                db.execSQL(
                    "CREATE UNIQUE INDEX IF NOT EXISTS `index_challenge_progress_userId_challengeId` " +
                        "ON `challenge_progress` (`userId`, `challengeId`)"
                )
            }
        }

        /**
         * Drops the retired hearts column. SQLite on minSdk 26 predates
         * ALTER TABLE ... DROP COLUMN, so the table is recreated and the
         * existing row copied across without it.
         */
        val MIGRATION_16_17 = object : Migration(16, 17) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `user_progress_new` (" +
                        "`userId` TEXT NOT NULL, `userName` TEXT NOT NULL, " +
                        "`userImageSrc` TEXT NOT NULL, `activeCourseId` INTEGER NOT NULL, " +
                        "`points` INTEGER NOT NULL, `streak` INTEGER NOT NULL, " +
                        "`lastActiveDate` TEXT NOT NULL, `showRomaji` INTEGER NOT NULL, " +
                        "`soundEnabled` INTEGER NOT NULL, `hapticsEnabled` INTEGER NOT NULL, " +
                        "`onboardingSeen` INTEGER NOT NULL, `brokenStreak` INTEGER NOT NULL, " +
                        "`themeAccent` TEXT NOT NULL, `themeMode` TEXT NOT NULL, " +
                        "`dailyQuestGoal` INTEGER NOT NULL, `lastSynced` INTEGER NOT NULL, " +
                        "PRIMARY KEY(`userId`))"
                )
                db.execSQL(
                    "INSERT INTO `user_progress_new` (" +
                        "`userId`, `userName`, `userImageSrc`, `activeCourseId`, " +
                        "`points`, `streak`, `lastActiveDate`, `showRomaji`, " +
                        "`soundEnabled`, `hapticsEnabled`, `onboardingSeen`, " +
                        "`brokenStreak`, `themeAccent`, `themeMode`, " +
                        "`dailyQuestGoal`, `lastSynced`) " +
                        "SELECT `userId`, `userName`, `userImageSrc`, `activeCourseId`, " +
                        "`points`, `streak`, `lastActiveDate`, `showRomaji`, " +
                        "`soundEnabled`, `hapticsEnabled`, `onboardingSeen`, " +
                        "`brokenStreak`, `themeAccent`, `themeMode`, " +
                        "`dailyQuestGoal`, `lastSynced` FROM `user_progress`"
                )
                db.execSQL("DROP TABLE `user_progress`")
                db.execSQL("ALTER TABLE `user_progress_new` RENAME TO `user_progress`")
            }
        }

        /**
         * Adds first-class graded reading passages and the optional link from a
         * STORY challenge to one. Existing STORY rows keep `passageId = null`
         * and continue to render their embedded text.
         */
        val MIGRATION_17_18 = object : Migration(17, 18) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `reading_passages` (" +
                        "`id` INTEGER NOT NULL, `unitId` INTEGER NOT NULL, " +
                        "`lessonId` INTEGER, `title` TEXT NOT NULL, `body` TEXT NOT NULL, " +
                        "`audioSrc` TEXT, `orderIndex` INTEGER NOT NULL, " +
                        "`lastSynced` INTEGER NOT NULL, PRIMARY KEY(`id`))"
                )
                db.execSQL("ALTER TABLE `challenges` ADD COLUMN `passageId` INTEGER")
            }
        }

        /**
         * Adds example sentence + audio columns for vocabulary INTRO cards.
         */
        val MIGRATION_18_19 = object : Migration(18, 19) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `challenges` ADD COLUMN `exampleSentence` TEXT")
                db.execSQL("ALTER TABLE `challenges` ADD COLUMN `exampleAudioSrc` TEXT")
            }
        }

        /**
         * Adds secondary indices for lesson/unit/course lookups, mistake review,
         * checkpoint score lookups, and due vocabulary queries.
         */
        val MIGRATION_19_20 = object : Migration(19, 20) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_challenges_lessonId_heldOut_type` " +
                        "ON `challenges` (`lessonId`, `heldOut`, `type`)"
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_challenge_options_challengeId` " +
                        "ON `challenge_options` (`challengeId`)"
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_lessons_unitId` " +
                        "ON `lessons` (`unitId`)"
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_units_courseId` " +
                        "ON `units` (`courseId`)"
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_mistakes_lessonId` " +
                        "ON `mistakes` (`lessonId`)"
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_checkpoint_scores_userId_courseId_level` " +
                        "ON `checkpoint_scores` (`userId`, `courseId`, `level`)"
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_vocab_schedule_language_due` " +
                        "ON `vocab_schedule` (`language`, `due`)"
                )
            }
        }

        @TypeConverter
        @JvmStatic
        fun fromChallengeType(type: ChallengeType): String = type.rawValue

        @TypeConverter
        @JvmStatic
        fun toChallengeType(raw: String): ChallengeType = ChallengeType.fromRaw(raw)

        @VisibleForTesting
        internal fun resetInstanceForTests() {
            synchronized(this) {
                INSTANCE?.close()
                INSTANCE = null
            }
        }

        fun getInstance(context: Context): OpenLingoDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    OpenLingoDatabase::class.java,
                    "openlingo_local.db",
                )
                    .addMigrations(MIGRATION_4_5, MIGRATION_5_6, MIGRATION_6_7, MIGRATION_7_8, MIGRATION_8_9, MIGRATION_9_10, MIGRATION_10_11, MIGRATION_11_12, MIGRATION_12_13, MIGRATION_13_14, MIGRATION_14_15, MIGRATION_15_16, MIGRATION_16_17, MIGRATION_17_18, MIGRATION_18_19, MIGRATION_19_20)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
