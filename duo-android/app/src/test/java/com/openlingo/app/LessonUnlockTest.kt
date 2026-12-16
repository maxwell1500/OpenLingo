package com.openlingo.app

import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.ui.screens.LessonState
import com.openlingo.app.ui.screens.lessonStateFor
import org.junit.Assert.assertEquals
import org.junit.Test

class LessonUnlockTest {

    // Mirrors the shipped Spanish order: core 100 -> core 101 -> reading 500 ->
    // vocabulary 1000 -> core 102 (Lesson 3 in the next unit).
    private val lessons = listOf(
        LessonEntity(id = 100, unitId = 10, title = "Lesson 1: Greetings & Essentials", orderIndex = 0),
        LessonEntity(id = 101, unitId = 10, title = "Lesson 2: Common & Polite Phrases", orderIndex = 1),
        LessonEntity(id = 500, unitId = 10, title = "Reading: Primeros saludos", orderIndex = 2),
        LessonEntity(id = 1000, unitId = 10, title = "Vocabulary: cabeza - pelo", orderIndex = 3),
        LessonEntity(id = 102, unitId = 11, title = "Lesson 3: People & Family", orderIndex = 0),
    )

    private fun state(id: Int, completed: Set<Int>): LessonState =
        lessonStateFor(lessons.first { it.id == id }, lessons, completed)

    @Test
    fun `completing lesson 2 unlocks lesson 3 despite supplemental lessons between them`() {
        val completed = setOf(100, 101)
        assertEquals(LessonState.COMPLETED, state(101, completed))
        assertEquals(LessonState.ACTIVE, state(102, completed))
    }

    @Test
    fun `supplemental lessons keep their flattened chain`() {
        assertEquals(LessonState.LOCKED, state(500, setOf(100)))
        assertEquals(LessonState.ACTIVE, state(500, setOf(100, 101)))
        assertEquals(LessonState.LOCKED, state(1000, setOf(100, 101)))
        assertEquals(LessonState.ACTIVE, state(1000, setOf(100, 101, 500)))
    }

    @Test
    fun `core lessons stay locked until the previous core lesson completes`() {
        assertEquals(LessonState.ACTIVE, state(100, emptySet()))
        assertEquals(LessonState.LOCKED, state(101, emptySet()))
        assertEquals(LessonState.LOCKED, state(102, setOf(100)))
        assertEquals(LessonState.LOCKED, state(102, setOf(100, 500, 1000)))
    }
}
