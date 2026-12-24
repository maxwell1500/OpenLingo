package com.openlingo.app

import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.data.local.entities.UnitWithLessons
import com.openlingo.app.ui.screens.nextIncompleteLessonId
import com.openlingo.app.ui.screens.nextLessonScrollOffset
import com.openlingo.app.ui.screens.shouldColdStartScroll
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LessonMapScrollTest {

    private fun unit(idx: Int, lessons: List<Int>): UnitWithLessons =
        UnitWithLessons(
            unit = UnitEntity(id = idx, courseId = 2, title = "U$idx", description = "", orderIndex = idx),
            lessons = lessons.map { lid ->
                LessonEntity(id = lid, unitId = idx, title = "L$lid", orderIndex = lid)
            },
        )

    @Test
    fun `the next incomplete target prefers the next core lesson`() {
        val lessons = listOf(
            LessonEntity(id = 100, unitId = 10, title = "Lesson 1", orderIndex = 0),
            LessonEntity(id = 101, unitId = 10, title = "Lesson 2", orderIndex = 1),
            LessonEntity(id = 500, unitId = 10, title = "Reading: Extra", orderIndex = 2),
            LessonEntity(id = 102, unitId = 11, title = "Lesson 3", orderIndex = 0),
        )
        assertEquals(100, nextIncompleteLessonId(lessons, emptySet()))
        assertEquals(101, nextIncompleteLessonId(lessons, setOf(100)))
        assertEquals(101, nextIncompleteLessonId(lessons, setOf(100, 500)))
        assertEquals(102, nextIncompleteLessonId(lessons, setOf(100, 101)))
        assertNull(nextIncompleteLessonId(lessons, setOf(100, 101, 102, 500)))
    }

    @Test
    fun `cold-start guard waits for progress and scrolls only once`() {
        assertTrue(shouldColdStartScroll(initialScrollDone = false, progressLoaded = true, unitsEmpty = false))
        assertTrue(!shouldColdStartScroll(initialScrollDone = true, progressLoaded = true, unitsEmpty = false))
        assertTrue(!shouldColdStartScroll(initialScrollDone = false, progressLoaded = false, unitsEmpty = false))
        assertTrue(!shouldColdStartScroll(initialScrollDone = false, progressLoaded = true, unitsEmpty = true))
    }

    @Test
    fun `scroll offset lands on the unit of the first incomplete lesson`() {
        val units = listOf(unit(0, listOf(10, 11)), unit(1, listOf(20, 21)), unit(2, listOf(30)))
        // Nothing completed: first incomplete lesson is in unit 0 -> no scroll.
        assertNull(nextLessonScrollOffset(units, emptySet(), brokenStreak = 0))
        // Unit 0 complete: next incomplete in unit 1 -> offset 2 (quest card + 1 unit).
        assertEquals(2, nextLessonScrollOffset(units, setOf(10, 11), brokenStreak = 0))
        // Broken streak adds a repair card before the units.
        assertEquals(3, nextLessonScrollOffset(units, setOf(10, 11), brokenStreak = 2))
    }

    @Test
    fun `all complete returns null so the map stays at top`() {
        val units = listOf(unit(0, listOf(10)), unit(1, listOf(20)))
        assertNull(nextLessonScrollOffset(units, setOf(10, 20), brokenStreak = 0))
    }
}