package com.openlingo.app

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.openlingo.app.data.local.OpenLingoDatabase
import com.openlingo.app.data.repository.LocalProgressRepository
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class BackupManagerTest {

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
    fun `import rejects extreme finite stability values`() = runTest {
        val json = """
            {
              "version": 2,
              "userProgress": {
                "lastActiveDate": "2026-10-01"
              },
              "vocabSchedule": [
                {
                  "id": "es:hola",
                  "language": "es",
                  "foreign": "hola",
                  "translation": "hello",
                  "category": "Basics",
                  "difficulty": 5.0,
                  "stability": 1e308,
                  "reps": 1,
                  "lapses": 0,
                  "state": 2,
                  "lastReview": 0,
                  "due": 0
                }
              ]
            }
        """.trimIndent()

        val result = repository.importBackupJson(json)
        assertTrue("stability=1e308 must be rejected", result.isFailure)
    }

    @Test
    fun `import rejects invalid dailyActivity date`() = runTest {
        val json = """
            {
              "version": 2,
              "userProgress": {
                "lastActiveDate": "2026-10-01"
              },
              "dailyActivity": [
                { "date": "not-a-date", "xp": 30 }
              ]
            }
        """.trimIndent()

        val result = repository.importBackupJson(json)
        assertTrue("invalid dailyActivity.date must be rejected", result.isFailure)
    }

    @Test
    fun `import defaults omitted streak to zero`() = runTest {
        val json = """
            {
              "version": 2,
              "userProgress": {
                "points": 50,
                "lastActiveDate": "2026-10-01"
              }
            }
        """.trimIndent()

        val result = repository.importBackupJson(json)
        assertTrue("valid backup with omitted streak should import: ${result.exceptionOrNull()}", result.isSuccess)
        assertEquals(0, repository.getUserProgressDirect()?.streak)
    }

    @Test
    fun `import rejects unknown themeAccent and themeMode`() = runTest {
        val badAccent = """
            {
              "version": 2,
              "userProgress": {
                "lastActiveDate": "2026-10-01",
                "themeAccent": "NEON"
              }
            }
        """.trimIndent()
        val badMode = """
            {
              "version": 2,
              "userProgress": {
                "lastActiveDate": "2026-10-01",
                "themeMode": "SEPIA"
              }
            }
        """.trimIndent()

        assertTrue("unknown themeAccent must be rejected", repository.importBackupJson(badAccent).isFailure)
        assertTrue("unknown themeMode must be rejected", repository.importBackupJson(badMode).isFailure)
    }

    @Test
    fun `import accepts es_mx vocab schedule language`() = runTest {
        val json = """
            {
              "version": 2,
              "userProgress": {
                "lastActiveDate": "2026-10-01",
                "activeCourseId": 3
              },
              "vocabSchedule": [
                {
                  "id": "es_mx:carro",
                  "language": "es_mx",
                  "foreign": "carro",
                  "translation": "car",
                  "category": "Travel",
                  "difficulty": 5.0,
                  "stability": 2.0,
                  "reps": 0,
                  "lapses": 0,
                  "state": 0,
                  "lastReview": 0,
                  "due": 0
                }
              ]
            }
        """.trimIndent()

        val result = repository.importBackupJson(json)
        assertTrue("es_mx language must be accepted: ${result.exceptionOrNull()}", result.isSuccess)
        assertEquals("es_mx", db.vocabScheduleDao().getAllVocabDirect().single().language)
    }
}
