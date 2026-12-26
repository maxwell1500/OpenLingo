package com.openlingo.app

import com.openlingo.app.ui.DialogueCatalog
import com.openlingo.app.ui.DialogueQuestion
import com.openlingo.app.ui.shuffledOptions
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DialoguePracticeTest {

    @Test
    fun `dialogue catalog covers all three courses with unique ids`() {
        assertEquals(35, DialogueCatalog.all.size)
        assertEquals(35, DialogueCatalog.all.map { it.id }.toSet().size)
        assertEquals(12, DialogueCatalog.forCourse(1).size)
        assertEquals(12, DialogueCatalog.forCourse(3).size)
        assertEquals(11, DialogueCatalog.forCourse(2).size)
        assertTrue("unknown course should have no dialogues", DialogueCatalog.forCourse(99).isEmpty())
    }

    @Test
    fun `every band has at least two six-question reading forms`() {
        val bands = mapOf(
            1 to listOf("A1", "A2", "B1", "B2"),
            2 to listOf("N5", "N4", "N3", "N2"),
            3 to listOf("A1", "A2", "B1", "B2"),
        )
        bands.forEach { (courseId, levels) ->
            levels.forEach { band ->
                val count = DialogueCatalog.forCourseAndLevel(courseId, band).sumOf { it.questions.size }
                assertTrue("$courseId/$band has only $count reading questions", count >= 12)
            }
        }
    }

    @Test
    fun `shuffling choices preserves the answer and can move it off first`() {
        val question = DialogueQuestion(
            "Which is correct?",
            listOf("Right", "Wrong one", "Wrong two"),
            correctIndex = 0,
        )
        var moved = false
        repeat(20) { seed ->
            val shuffled = question.shuffledOptions(Random(seed))
            assertEquals("Right", shuffled.options[shuffled.correctIndex])
            assertEquals(question.options.toSet(), shuffled.options.toSet())
            if (shuffled.correctIndex != 0) moved = true
        }
        assertTrue("shuffling must not always leave the correct answer first", moved)
    }

    @Test
    fun `every dialogue has lines audio translations and valid comprehension questions`() {
        DialogueCatalog.all.forEach { dialogue ->
            assertTrue("${dialogue.title} has no lines", dialogue.lines.size >= 3)
            assertTrue("${dialogue.title} has no questions", dialogue.questions.size >= 2)
            dialogue.lines.forEach { line ->
                assertTrue(line.speaker.isNotBlank())
                assertTrue(line.text.isNotBlank())
                assertTrue(line.translation.isNotBlank())
                assertTrue(line.audioSrc.startsWith("asset:///audio/${dialogue.lang}/dialogue_${dialogue.id}_"))
                assertTrue(line.audioSrc.endsWith(".ogg"))
            }
            dialogue.questions.forEach { question ->
                assertTrue(question.prompt.isNotBlank())
                assertTrue(question.options.size >= 2)
                assertEquals("duplicate choices in '${question.prompt}'", question.options.size, question.options.toSet().size)
                assertTrue(question.correctIndex in question.options.indices)
            }
        }
    }
}
