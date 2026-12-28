package com.openlingo.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity

@Dao
interface LessonDao {

    @Query("SELECT * FROM challenges WHERE lessonId = :lessonId AND heldOut = 0 ORDER BY orderIndex ASC")
    suspend fun getChallengesForLesson(lessonId: Int): List<ChallengeEntity>

    @Query("SELECT * FROM challenges WHERE id = :challengeId LIMIT 1")
    suspend fun getChallengeById(challengeId: Int): ChallengeEntity?

    @Query("SELECT * FROM challenges WHERE id IN (:challengeIds) ORDER BY lessonId ASC, orderIndex ASC")
    suspend fun getChallengesByIds(challengeIds: List<Int>): List<ChallengeEntity>

    @Query("SELECT c.* FROM challenges c INNER JOIN lessons l ON l.id = c.lessonId INNER JOIN units u ON u.id = l.unitId WHERE u.id IN (:unitIds) AND c.heldOut = 0 ORDER BY u.orderIndex ASC, l.orderIndex ASC, c.orderIndex ASC")
    suspend fun getChallengesForUnits(unitIds: List<Int>): List<ChallengeEntity>

    /**
     * WI-08: the held-out half of the same join. These rows are seeded alongside the taught
     * challenges but are excluded from every lesson-path query above, so a checkpoint can
     * assess a structure the learner was taught on sentences they never saw.
     */
    @Query("SELECT c.* FROM challenges c INNER JOIN lessons l ON l.id = c.lessonId INNER JOIN units u ON u.id = l.unitId WHERE u.id IN (:unitIds) AND c.heldOut = 1 ORDER BY u.orderIndex ASC, l.orderIndex ASC, c.orderIndex ASC")
    suspend fun getHeldOutChallengesForUnits(unitIds: List<Int>): List<ChallengeEntity>

    /** The course that owns a lesson, for turning a correct answer into a review card. */
    @Query("SELECT u.courseId FROM lessons l INNER JOIN units u ON l.unitId = u.id WHERE l.id = :lessonId LIMIT 1")
    suspend fun getCourseIdForLesson(lessonId: Int): Int?



    /**
     * WI-11: every seeded challenge, lesson path or not.
     *
     * The dictionary reads the whole corpus rather than the learner's current
     * unit, because a lookup is "what does this word mean" and not "what am I
     * being tested on right now" — and because the seed that covers Spanish
     * and Japanese Units 1-2 lives in the repository's own seeding code rather
     * than in a curriculum payload, so reading the tables is the only way to
     * see it. Two flat reads and a group in Kotlin beat a join here: the
     * dictionary is built once, not per question.
     */
    @Query("SELECT * FROM challenges ORDER BY id ASC")
    suspend fun getAllChallenges(): List<ChallengeEntity>

    @Query("SELECT * FROM challenges WHERE id > :afterId ORDER BY id ASC LIMIT :limit")
    suspend fun getChallengesPage(afterId: Int, limit: Int): List<ChallengeEntity>

    @Query("""
        SELECT c.* FROM challenges c
        INNER JOIN lessons l ON l.id = c.lessonId
        INNER JOIN units u ON u.id = l.unitId
        WHERE u.courseId = :courseId AND c.id > :afterId
        ORDER BY c.id ASC LIMIT :limit
    """)
    suspend fun getChallengesForCoursePage(courseId: Int, afterId: Int, limit: Int): List<ChallengeEntity>

    @Query("SELECT * FROM challenge_options ORDER BY challengeId ASC, id ASC")
    suspend fun getAllOptions(): List<ChallengeOptionEntity>

    @Query("SELECT * FROM challenge_options WHERE id > :afterId ORDER BY id ASC LIMIT :limit")
    suspend fun getOptionsPage(afterId: Int, limit: Int): List<ChallengeOptionEntity>

    @Query("""
        SELECT o.* FROM challenge_options o
        INNER JOIN challenges c ON c.id = o.challengeId
        INNER JOIN lessons l ON l.id = c.lessonId
        INNER JOIN units u ON u.id = l.unitId
        WHERE u.courseId = :courseId AND o.id > :afterId
        ORDER BY o.id ASC LIMIT :limit
    """)
    suspend fun getOptionsForCoursePage(courseId: Int, afterId: Int, limit: Int): List<ChallengeOptionEntity>

    @Query("SELECT * FROM challenge_options WHERE challengeId = :challengeId")
    suspend fun getOptionsForChallenge(challengeId: Int): List<ChallengeOptionEntity>

    @Query("SELECT * FROM challenge_options WHERE challengeId IN (:challengeIds)")
    suspend fun getOptionsForChallenges(challengeIds: List<Int>): List<ChallengeOptionEntity>

    @Query("SELECT * FROM reading_passages WHERE id IN (:passageIds)")
    suspend fun getReadingPassagesByIds(passageIds: List<Int>): List<ReadingPassageEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReadingPassages(passages: List<ReadingPassageEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenges(challenges: List<ChallengeEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOptions(options: List<ChallengeOptionEntity>)

    @Query("DELETE FROM challenge_options WHERE challengeId IN (:challengeIds)")
    suspend fun deleteOptionsForChallenges(challengeIds: List<Int>)

    @Query("DELETE FROM challenges WHERE id IN (:challengeIds)")
    suspend fun deleteChallengesByIds(challengeIds: List<Int>)

    @Query("DELETE FROM challenge_options")
    suspend fun clearOptions()

    @Query("DELETE FROM challenges")
    suspend fun clearChallenges()

    @Query("DELETE FROM reading_passages")
    suspend fun clearReadingPassages()
}
