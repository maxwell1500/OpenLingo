package com.openlingo.app

import com.openlingo.app.ui.TestExitAction
import com.openlingo.app.ui.WritingGrade
import com.openlingo.app.ui.countdownStep
import com.openlingo.app.ui.testExitAction
import com.openlingo.app.ui.typedFeedbackText
import org.junit.Assert.assertEquals
import org.junit.Test

class TestSessionLogicTest {

    @Test
    fun `countdown pauses while inactive and resumes from the remaining time`() {
        var remaining = 5
        remaining = countdownStep(remaining, active = false)
        assertEquals("paused countdown must not lose time", 5, remaining)
        remaining = countdownStep(remaining, active = true)
        assertEquals("resumed countdown continues from the pause point", 4, remaining)
        repeat(4) { remaining = countdownStep(remaining, active = true) }
        assertEquals(0, remaining)
        assertEquals("zero stays at zero", 0, countdownStep(remaining, active = true))
    }

    @Test
    fun `exit request shows confirm while running dismisses confirm when open and exits otherwise`() {
        assertEquals(TestExitAction.SHOW_CONFIRM, testExitAction(showConfirm = false, running = true))
        assertEquals(TestExitAction.DISMISS_CONFIRM, testExitAction(showConfirm = true, running = true))
        assertEquals(TestExitAction.EXIT, testExitAction(showConfirm = false, running = false))
        assertEquals(TestExitAction.DISMISS_CONFIRM, testExitAction(showConfirm = true, running = false))
    }

    @Test
    fun `typed feedback never reveals correctness in timed mode and handles empty input`() {
        assertEquals("Type an answer first.", typedFeedbackText(WritingGrade.EMPTY, "casa", revealAnswer = false))
        assertEquals("Type an answer first.", typedFeedbackText(WritingGrade.EMPTY, "casa", revealAnswer = true))
        assertEquals("Answer saved.", typedFeedbackText(WritingGrade.CORRECT, "casa", revealAnswer = false))
        assertEquals("Answer saved.", typedFeedbackText(WritingGrade.WRONG, "casa", revealAnswer = false))
        assertEquals("✓ Correct!", typedFeedbackText(WritingGrade.CORRECT, "casa", revealAnswer = true))
        assertEquals("Answer: casa", typedFeedbackText(WritingGrade.WRONG, "casa", revealAnswer = true))
    }
}
