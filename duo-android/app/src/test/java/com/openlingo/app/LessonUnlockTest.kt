package com.openlingo.app

import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.ui.screens.LessonState
import com.openlingo.app.ui.screens.lessonStateFor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LessonUnlockTest {

    // Mirrors the shipped Spanish order: core 100 -> core 101 -> reading 500 ->
    // vocabulary 1000 -> core 102 (Lesson 3) -> core 103 -> reading 501 -> vocab 1012.
    private val lessons = listOf(
        LessonEntity(id = 100, unitId = 10, title = "Lesson 1: Greetings & Essentials", orderIndex = 0),
        LessonEntity(id = 101, unitId = 10, title = "Lesson 2: Common & Polite Phrases", orderIndex = 1),
        LessonEntity(id = 500, unitId = 10, title = "Reading: Primeros saludos", orderIndex = 2),
        LessonEntity(id = 1000, unitId = 10, title = "Vocabulary: cabeza - pelo", orderIndex = 3),
        LessonEntity(id = 102, unitId = 11, title = "Lesson 3: People & Family", orderIndex = 0),
        LessonEntity(id = 103, unitId = 11, title = "Lesson 4: Introductions & Identity", orderIndex = 1),
        LessonEntity(id = 501, unitId = 11, title = "Reading: Mi familia", orderIndex = 2),
        LessonEntity(id = 1012, unitId = 11, title = "Vocabulary: preguntar - vivir", orderIndex = 3),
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
    fun `supplemental lessons unlock together after their gating core lesson`() {
        assertEquals(LessonState.LOCKED, state(500, setOf(100)))
        assertEquals(LessonState.LOCKED, state(1000, setOf(100)))
        assertEquals(LessonState.ACTIVE, state(500, setOf(100, 101)))
        assertEquals(LessonState.ACTIVE, state(1000, setOf(100, 101)))
        // Unit 11 supplemental material gates on Lesson 4 (103), not Lesson 3 (102).
        assertEquals(LessonState.LOCKED, state(501, setOf(100, 101, 102)))
        assertEquals(LessonState.LOCKED, state(1012, setOf(100, 101, 102)))
        assertEquals(LessonState.ACTIVE, state(501, setOf(100, 101, 102, 103)))
        assertEquals(LessonState.ACTIVE, state(1012, setOf(100, 101, 102, 103)))
    }

    @Test
    fun `core lessons stay locked until the previous core lesson completes`() {
        assertEquals(LessonState.ACTIVE, state(100, emptySet()))
        assertEquals(LessonState.LOCKED, state(101, emptySet()))
        assertEquals(LessonState.LOCKED, state(102, setOf(100)))
        assertEquals(LessonState.LOCKED, state(102, setOf(100, 500, 1000)))
    }

    @Test
    fun `every shipped Spanish supplemental lesson opens with its core lesson`() {
        val all = Corpus.allPayloads
            .filter { it.unit.courseId == 1 }
            .sortedBy { it.unit.orderIndex }
            .flatMap { payload -> payload.lessons.sortedBy { it.orderIndex } }
        val core = all.filterNot { com.openlingo.app.ui.screens.isSupplementalLesson(it.title) }
        val supplemental = all.filter { com.openlingo.app.ui.screens.isSupplementalLesson(it.title) }
        assertTrue("Spanish course supplemental lessons missing", supplemental.isNotEmpty())

        supplemental.forEach { lesson ->
            val index = all.indexOfFirst { it.id == lesson.id }
            val gate = all.subList(0, index)
                .lastOrNull { !com.openlingo.app.ui.screens.isSupplementalLesson(it.title) }
            val completed = core.filter { coreLesson ->
                gate != null && all.indexOfFirst { it.id == coreLesson.id } <= all.indexOfFirst { it.id == gate.id }
            }.map { it.id }.toSet()
            assertEquals(
                "supplemental lesson ${lesson.id} '${lesson.title}' should unlock after its preceding core lesson",
                LessonState.ACTIVE,
                lessonStateFor(lesson, all, completed),
            )
            if (gate != null) {
                assertEquals(
                    "supplemental lesson ${lesson.id} should stay locked before ${gate.id}",
                    LessonState.LOCKED,
                    lessonStateFor(lesson, all, completed - gate.id),
                )
            }
        }
    }
}
