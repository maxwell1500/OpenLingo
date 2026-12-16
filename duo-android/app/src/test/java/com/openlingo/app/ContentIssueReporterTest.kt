package com.openlingo.app

import com.openlingo.app.ui.ContentIssueReporter
import com.openlingo.app.ui.ContentIssueTarget
import java.net.URLDecoder
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ContentIssueReporterTest {

    private fun decodeBody(url: String): String =
        URLDecoder.decode(url.substringAfter("body=").replace("%20", " "), "UTF-8")

    @Test
    fun `report url carries the exact challenge context and course name`() {
        val url = ContentIssueReporter.buildUrl(
            ContentIssueTarget(
                courseId = 3,
                screen = "Exercise (SELECT) — challenge 70015",
                challengeId = 70015,
                prompt = "Which one means 'Hello'?",
                selectedAnswer = "Adiós",
                correctAnswer = "¡Hola!",
                exampleSentence = "Hola, ¿cómo estás?",
            ),
            appVersion = "test-version",
        )
        assertTrue(url.startsWith(ContentIssueReporter.ISSUE_BASE + "?"))
        val body = decodeBody(url)
        assertTrue(body.contains("Course:** Latin American Spanish (Mexico)"))
        assertTrue(body.contains("Challenge ID:** 70015"))
        assertTrue(body.contains("Adiós"))
        assertTrue(body.contains("¡Hola!"))
        assertTrue(body.contains("Hola, ¿cómo estás?"))
        assertTrue(body.contains("test-version"))
        assertFalse("URL must not contain raw whitespace", url.any { it.isWhitespace() })
    }

    @Test
    fun `settings report works without a challenge id and truncates huge prompts`() {
        val url = ContentIssueReporter.buildUrl(
            ContentIssueTarget(courseId = 2, screen = "Settings", prompt = "x".repeat(1000)),
            appVersion = "v",
        )
        assertTrue(url.contains("Content%20issue"))
        assertTrue(url.length < 3000)
        assertFalse("challenge-less reports should omit challenge id", decodeBody(url).contains("Challenge ID"))
    }
}
