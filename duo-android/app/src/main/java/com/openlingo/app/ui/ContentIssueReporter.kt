package com.openlingo.app.ui

import com.openlingo.app.BuildConfig
import java.net.URLEncoder

/** Context attached to a content report so a reviewer can find the exact exercise. */
data class ContentIssueTarget(
    val courseId: Int,
    val screen: String,
    val challengeId: Int? = null,
    val prompt: String? = null,
    val selectedAnswer: String? = null,
    val correctAnswer: String? = null,
    val exampleSentence: String? = null,
)

/**
 * Builds a prefilled public GitHub issue URL. Nothing is sent by the app: the
 * learner chooses whether to submit the form in their browser, preserving the
 * no-INTERNET guarantee.
 */
object ContentIssueReporter {
    const val ISSUE_BASE = "https://github.com/maxwell1500/OpenLingo/issues/new"
    private const val FIELD_LIMIT = 500

    fun buildUrl(target: ContentIssueTarget, appVersion: String = BuildConfig.VERSION_NAME): String {
        val title = "Content issue: " + clean(target.prompt ?: target.screen).take(70)
        val course = when (target.courseId) {
            1 -> "Castilian Spanish (Spain)"
            2 -> "Japanese"
            3 -> "Latin American Spanish (Mexico)"
            else -> "course ${target.courseId}"
        }
        val body = buildString {
            appendLine("**Where:** ${clean(target.screen)}")
            appendLine("**Course:** $course (id ${target.courseId})")
            target.challengeId?.let { appendLine("**Challenge ID:** $it") }
            target.prompt?.let { appendLine("**Prompt:** ${clean(it)}") }
            target.selectedAnswer?.takeIf { it.isNotBlank() }?.let { appendLine("**My answer:** ${clean(it)}") }
            target.correctAnswer?.takeIf { it.isNotBlank() }?.let { appendLine("**App's correct answer:** ${clean(it)}") }
            target.exampleSentence?.takeIf { it.isNotBlank() }?.let { appendLine("**Example sentence:** ${clean(it)}") }
            appendLine("**App version:** ${clean(appVersion)}")
            appendLine()
            appendLine("What seems wrong (grammar, translation, audio, dialect, naturalness)?")
            appendLine()
            appendLine("_Please describe the issue; a screenshot can be attached before submitting._")
        }
        return "$ISSUE_BASE?title=${encode(title)}&body=${encode(body)}"
    }

    private fun clean(value: String): String =
        value.replace(Regex("\\s+"), " ").trim().take(FIELD_LIMIT)

    private fun encode(value: String): String =
        URLEncoder.encode(value, Charsets.UTF_8.name()).replace("+", "%20")
}
