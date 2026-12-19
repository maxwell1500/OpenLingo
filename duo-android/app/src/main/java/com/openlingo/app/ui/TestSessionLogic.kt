package com.openlingo.app.ui

/** Pure state rules for the timed-test UI, kept out of Compose so JVM tests can pin them. */
internal enum class TestExitAction {
    SHOW_CONFIRM,
    DISMISS_CONFIRM,
    EXIT,
}

internal fun countdownStep(remaining: Int, active: Boolean): Int =
    if (active) (remaining - 1).coerceAtLeast(0) else remaining

internal fun testExitAction(showConfirm: Boolean, running: Boolean): TestExitAction = when {
    showConfirm -> TestExitAction.DISMISS_CONFIRM
    running -> TestExitAction.SHOW_CONFIRM
    else -> TestExitAction.EXIT
}

/** Feedback text under a typed answer; timed tests never reveal the answer or correctness. */
internal fun typedFeedbackText(grade: WritingGrade, answer: String, revealAnswer: Boolean): String = when (grade) {
    WritingGrade.EMPTY -> "Type an answer first."
    WritingGrade.CORRECT -> if (revealAnswer) "✓ Correct!" else "Answer saved."
    WritingGrade.WRONG -> if (revealAnswer) "Answer: $answer" else "Answer saved."
}
