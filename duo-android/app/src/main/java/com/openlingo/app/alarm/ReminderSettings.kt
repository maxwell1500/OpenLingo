package com.openlingo.app.alarm

import android.content.Context

/** Persists the reminder switch and applies permission results in one testable place. */
object ReminderSettings {
    const val PREFS_NAME = "openlingo_settings"
    const val KEY_ENABLED = "reminders_enabled"

    fun preferenceEnabled(context: Context): Boolean =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(KEY_ENABLED, StreakReminderScheduler.notificationsAllowed(context))

    fun setPreference(context: Context, enabled: Boolean) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_ENABLED, enabled)
            .apply()
    }

    /** Callback for the POST_NOTIFICATIONS prompt: denial must persist off and leave no alarm. */
    fun applyPermissionResult(context: Context, granted: Boolean) {
        setPreference(context, granted)
        if (granted) StreakReminderScheduler.schedule(context) else StreakReminderScheduler.cancel(context)
    }
}
