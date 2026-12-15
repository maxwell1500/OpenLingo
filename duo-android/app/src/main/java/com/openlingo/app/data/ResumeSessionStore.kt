package com.openlingo.app.data

import android.content.Context

/**
 * Remembers the lesson or checkpoint band a learner was mid-way through, so an
 * Android-killed process can reopen it on the next launch. The ticket is one-shot:
 * whoever [read]s it calls [clear] right away, so a resumed session is never
 * resurrected twice and abandoned tickets cannot pile up.
 */
class ResumeSessionStore(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun save(kind: String, id: String) {
        prefs.edit()
            .putString(KEY_KIND, kind)
            .putString(KEY_ID, id)
            .apply()
    }

    /** Returns the pending (kind, id) pair, or null when no session is owed a resume. */
    fun read(): Pair<String, String>? {
        val kind = prefs.getString(KEY_KIND, null) ?: return null
        val id = prefs.getString(KEY_ID, null) ?: return null
        return kind to id
    }

    fun clear() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREFS_NAME = "resume_session"
        private const val KEY_KIND = "kind"
        private const val KEY_ID = "id"

        const val KIND_LESSON = "lesson"
        const val KIND_CHECKPOINT = "checkpoint"
    }
}