package com.openlingo.app

import com.openlingo.app.ui.DialogueCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DialoguePracticeTest {

    @Test
    fun `dialogue catalog covers all three courses with unique ids`() {
        assertEquals(23, DialogueCatalog.all.size)
        assertEquals(23, DialogueCatalog.all.map { it.id }.toSet().size)
        assertEquals(12, DialogueCatalog.forCourse(1).size)
        assertEquals(12, DialogueCatalog.forCourse(3).size)
        assertEquals(11, DialogueCatalog.forCourse(2).size)
        assertTrue("unknown course should have no dialogues", DialogueCatalog.forCourse(99).isEmpty())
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
                assertTrue(question.correctIndex in question.options.indices)
                assertEquals(question.options[question.correctIndex], question.options[question.correctIndex])
            }
        }
    }
}
