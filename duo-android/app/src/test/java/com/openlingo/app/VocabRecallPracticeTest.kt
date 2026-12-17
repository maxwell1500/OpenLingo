package com.openlingo.app

import com.openlingo.app.data.local.entities.VocabScheduleEntity
import com.openlingo.app.ui.VocabRecallPractice
import com.openlingo.app.ui.WritingGrade
import org.junit.Assert.assertEquals
import org.junit.Test

class VocabRecallPracticeTest {
    private fun card(foreign: String, romaji: String? = null) = VocabScheduleEntity(
        id = "test:$foreign",
        language = "test",
        foreign = foreign,
        romaji = romaji,
        translation = "meaning",
        category = "test",
    )

    @Test
    fun `typed review accepts accent and punctuation tolerance`() {
        assertEquals(WritingGrade.CORRECT, VocabRecallPractice.grade(card("café"), "CAFE!"))
        assertEquals(WritingGrade.WRONG, VocabRecallPractice.grade(card("café"), "té"))
        assertEquals(WritingGrade.EMPTY, VocabRecallPractice.grade(card("café"), "  "))
    }

    @Test
    fun `typed Japanese review accepts the authored reading`() {
        assertEquals(WritingGrade.CORRECT, VocabRecallPractice.grade(card("学校", "がっこう"), "がっこう"))
        assertEquals(WritingGrade.CORRECT, VocabRecallPractice.grade(card("学校", "がっこう"), "学校"))
        assertEquals(WritingGrade.WRONG, VocabRecallPractice.grade(card("学校", "がっこう"), "こうこう"))
        assertEquals(WritingGrade.WRONG, VocabRecallPractice.grade(card("学校", "がっこう"), "かっこう"))
    }
}
