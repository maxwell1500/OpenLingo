package com.openlingo.app.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.openlingo.app.OpenLingoApplication
import com.openlingo.app.MainActivity
import com.openlingo.app.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Android Home Screen Widget for OpenLingo.
 *
 * Displays live streak count, daily quest XP progress, and provides
 * a 1-tap shortcut straight into lessons. Battery-friendly, 100% offline.
 */
class OpenLingoWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        // goAsync keeps the process alive until the IO update finishes;
        // without it Android may kill us mid-write and drop the update.
        val pending = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                updateWidgets(context)
            } finally {
                pending.finish()
            }
        }
    }

    companion object {
        /** Tap action carried by the widget's PendingIntent; [MainActivity] routes it once. */
        const val ACTION_OPEN_PRACTICE = "com.openlingo.app.action.OPEN_PRACTICE"

        fun updateAll(context: Context) {
            CoroutineScope(Dispatchers.IO).launch {
                runCatching { updateWidgets(context) }
            }
        }

        suspend fun updateAllSuspend(context: Context) {
            runCatching { updateWidgets(context) }
        }

        private suspend fun updateWidgets(context: Context) {
            val app = context.applicationContext as? OpenLingoApplication ?: return
            val widgetManager = AppWidgetManager.getInstance(context)
            val component = ComponentName(context, OpenLingoWidgetProvider::class.java)
            val ids = widgetManager.getAppWidgetIds(component)
            if (ids.isEmpty()) return

            app.repository.refreshDailyState()
            val user = app.repository.getUserProgressDirect()
            val streak = user?.streak ?: 0
            val quest = app.repository.getDailyQuestDirect()

            val launchIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                action = ACTION_OPEN_PRACTICE
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                0,
                launchIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )

            val views = RemoteViews(context.packageName, R.layout.widget_openlingo).apply {
                setTextViewText(R.id.widget_streak, "🔥 $streak")
                setTextViewText(R.id.widget_quest_xp, "${quest.xp}/${quest.goal} XP")
                setProgressBar(R.id.widget_progress, quest.goal, quest.xp, false)
                setOnClickPendingIntent(R.id.widget_root, pendingIntent)

                if (quest.isComplete) {
                    setTextViewText(R.id.widget_quest_title, "✅ Quest Complete!")
                    setTextViewText(R.id.widget_subtitle, "Great job today! Stay chill ☕")
                } else {
                    setTextViewText(R.id.widget_quest_title, "🎯 Daily Quest")
                    setTextViewText(
                        R.id.widget_subtitle,
                        if (streak > 0) "Tap to practice • Keep the streak! 🦫" else "Tap to practice • Start your streak! 🦫",
                    )
                }
            }

            ids.forEach { id ->
                widgetManager.updateAppWidget(id, views)
            }
        }
    }
}
