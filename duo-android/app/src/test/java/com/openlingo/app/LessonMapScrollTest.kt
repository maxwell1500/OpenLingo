package com.openlingo.app

import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.data.local.entities.UnitWithLessons
import com.openlingo.app.ui.screens.nextIncompleteLessonId
import com.openlingo.app.ui.screens.nextLessonScrollOffset
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LessonMapScrollTest {

    private fun unit(id: Int, order: Int, lessons: List<LessonEntity>) = UnitWithLessons(
        unit = UnitEntity(id, 1, "Unit $id", "", order),
        lessons = lessons,
    )

    private val lessons = listOf(
        LessonEntity(id = 100, unitId = 10, title = "Lesson 1", orderIndex = 0),
        LessonEntity(id = 101, unitId = 10, title = "Lesson 2", orderIndex = 1),
        LessonEntity(id = 500, unitId = 10, title = "Reading: Extra", orderIndex = 2),
        LessonEntity(id = 102, unitId = 11, title = "Lesson 3", orderIndex = 0),
    )

    @Test
    fun `the next incomplete target prefers the next core lesson`() {
        assertEquals(100, nextIncompleteLessonId(lessons, emptySet()))
        assertEquals(101, nextIncompleteLessonId(lessons, setOf(100)))
        assertEquals(101, nextIncompleteLessonId(lessons, setOf(100, 500)))
        assertEquals(102, nextIncompleteLessonId(lessons, setOf(100, 101)))
        assertNull(nextIncompleteLessonId(lessons, setOf(100, 101, 102, 500)))
    }

    @Test
    fun `scroll offset uses completed history and waits for the next unit`() {
        val units = listOf(
            unit(10, 0, lessons.filter { it.unitId == 10 }),
            unit(11, 1, lessons.filter { it.unitId == 11 }),
        )
        // Nothing completed: unit 0 is at the top, so no scroll is needed.
        assertNull(nextLessonScrollOffset(units, emptySet(), brokenStreak = 0))
        // Both unit-10 lessons done: the next core lesson is in the second unit;
        // the daily-quest item sits above the units.
        assertEquals(2, nextLessonScrollOffset(units, setOf(100, 101), brokenStreak = 0))
        // A streak-repair card adds one more item above the unit list.
        assertEquals(3, nextLessonScrollOffset(units, setOf(100, 101), brokenStreak = 5))
    }
}
