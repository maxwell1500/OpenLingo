package com.openlingo.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.openlingo.app.data.local.entities.ChallengeProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChallengeProgressDao {

    @Query("SELECT challengeId FROM challenge_progress WHERE userId = :userId AND completed = 1")
    fun getCompletedChallengeIds(userId: String): Flow<List<Int>>
    @Query("SELECT challengeId FROM challenge_progress WHERE userId = :userId AND completed = 1")
    suspend fun getCompletedChallengeIdsDirect(userId: String): List<Int>

    @Query("""
        SELECT cp.challengeId FROM challenge_progress cp
        INNER JOIN challenges c ON c.id = cp.challengeId
        INNER JOIN lessons l ON l.id = c.lessonId
        INNER JOIN units u ON u.id = l.unitId
        WHERE cp.userId = :userId AND cp.completed = 1 AND u.courseId = :courseId
    """)
    fun getCompletedChallengeIdsForCourse(userId: String, courseId: Int): Flow<List<Int>>

    @Query("""
        SELECT cp.challengeId FROM challenge_progress cp
        INNER JOIN challenges c ON c.id = cp.challengeId
        INNER JOIN lessons l ON l.id = c.lessonId
        INNER JOIN units u ON u.id = l.unitId
        WHERE cp.userId = :userId AND cp.completed = 1 AND u.courseId = :courseId
    """)
    suspend fun getCompletedChallengeIdsForCourseDirect(userId: String, courseId: Int): List<Int>
    /**
     * The lessons the learner has finished.
     *
     * An INTRO card presents a word; it is never graded and writes no progress
     * row (see `MainViewModel.checkAnswer`), so it is excluded from both sides of
     * the comparison below. Counting it left every lesson that introduces a word
     * permanently un-completable — the crown never appeared and the next lesson
     * stayed locked — which is what the Unit 1 kana ramp would have hit.
     */
    @Query("""
        SELECT c.lessonId FROM challenges c
        INNER JOIN challenge_progress cp ON c.id = cp.challengeId AND cp.userId = :userId AND cp.completed = 1
        WHERE c.heldOut = 0 AND c.type != 'INTRO'
        GROUP BY c.lessonId
        HAVING COUNT(c.id) = (SELECT COUNT(c2.id) FROM challenges c2 WHERE c2.lessonId = c.lessonId AND c2.heldOut = 0 AND c2.type != 'INTRO')
    """)
    fun getCompletedLessonIds(userId: String): Flow<List<Int>>

    @Query("""
        SELECT c.lessonId FROM challenges c
        INNER JOIN challenge_progress cp ON c.id = cp.challengeId AND cp.userId = :userId AND cp.completed = 1
        WHERE c.heldOut = 0 AND c.type != 'INTRO'
        GROUP BY c.lessonId
        HAVING COUNT(c.id) = (SELECT COUNT(c2.id) FROM challenges c2 WHERE c2.lessonId = c.lessonId AND c2.heldOut = 0 AND c2.type != 'INTRO')
    """)
    suspend fun getCompletedLessonIdsDirect(userId: String): List<Int>

    @Query("""
        SELECT c.lessonId FROM challenges c
        INNER JOIN lessons l ON l.id = c.lessonId
        INNER JOIN units u ON u.id = l.unitId
        INNER JOIN challenge_progress cp ON c.id = cp.challengeId AND cp.userId = :userId AND cp.completed = 1
        WHERE u.courseId = :courseId AND c.heldOut = 0 AND c.type != 'INTRO'
        GROUP BY c.lessonId
        HAVING COUNT(c.id) = (SELECT COUNT(c2.id) FROM challenges c2 WHERE c2.lessonId = c.lessonId AND c2.heldOut = 0 AND c2.type != 'INTRO')
    """)
    fun getCompletedLessonIdsForCourse(userId: String, courseId: Int): Flow<List<Int>>

    @Query("""
        SELECT c.lessonId FROM challenges c
        INNER JOIN lessons l ON l.id = c.lessonId
        INNER JOIN units u ON u.id = l.unitId
        INNER JOIN challenge_progress cp ON c.id = cp.challengeId AND cp.userId = :userId AND cp.completed = 1
        WHERE u.courseId = :courseId AND c.heldOut = 0 AND c.type != 'INTRO'
        GROUP BY c.lessonId
        HAVING COUNT(c.id) = (SELECT COUNT(c2.id) FROM challenges c2 WHERE c2.lessonId = c.lessonId AND c2.heldOut = 0 AND c2.type != 'INTRO')
    """)
    suspend fun getCompletedLessonIdsForCourseDirect(userId: String, courseId: Int): List<Int>


    @Query("SELECT EXISTS(SELECT 1 FROM challenge_progress WHERE userId = :userId AND challengeId = :challengeId AND completed = 1)")
    suspend fun isChallengeCompleted(userId: String, challengeId: Int): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markChallengeCompleted(progress: ChallengeProgressEntity)

    /** Returns the new row id, or -1 when the (userId, challengeId) row already exists. */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertProgressOnce(progress: ChallengeProgressEntity): Long

    @Query("DELETE FROM challenge_progress WHERE userId = :userId")
    suspend fun clearProgressForUser(userId: String)

    /** Remove progress rows pointing at challenges that no longer exist after a reseed. */
    @Query("DELETE FROM challenge_progress WHERE challengeId NOT IN (SELECT id FROM challenges)")
    suspend fun deleteOrphanedProgress()
}
