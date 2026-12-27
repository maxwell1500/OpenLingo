package com.openlingo.app.alarm

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.openlingo.app.OpenLingoApplication
import com.openlingo.app.MainActivity
import com.openlingo.app.R
import java.time.LocalDate
import java.util.Calendar
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Local daily reminder at 19:00 (7 PM).
 *
 * If the user hasn't earned any XP today, posts a gentle notification
 * reminding them to keep their streak alive. 100% offline, zero network.
 */
class StreakReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != StreakReminderScheduler.ACTION_STREAK_REMINDER) return
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                if (!StreakReminderScheduler.isEnabled(context) ||
                    !StreakReminderScheduler.notificationsAllowed(context)
                ) {
                    return@launch
                }
                val app = context.applicationContext as? OpenLingoApplication ?: return@launch
                app.repository.refreshDailyState()
                val today = LocalDate.now().toString()
                val todayXp = app.database.dailyActivityDao().getXpDirect(today) ?: 0
                val user = app.repository.getUserProgressDirect()
                val streak = user?.streak ?: 0

                if (todayXp == 0 && streak > 0) {
                    showNotification(context, streak)
                }
            } catch (e: Exception) {
                android.util.Log.e("StreakReminder", "reminder check failed: ${e.message}")
            } finally {
                // Disabled reminders must stay off; scheduleIfEnabled checks the pref and permission.
                StreakReminderScheduler.scheduleIfEnabled(context)
                pendingResult.finish()
            }
        }
    }

    private fun showNotification(context: Context, streak: Int) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Streak Reminders",
                NotificationManager.IMPORTANCE_DEFAULT,
            ).apply {
                description = "Gentle daily nudges to protect your learning streak"
            }
            manager.createNotificationChannel(channel)
        }

        val launchIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            launchIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

        // No monochrome app vector exists yet; keep system alarm icon until one is added.
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("Keep your 🔥 $streak-day streak alive!")
            .setContentText("Take 2 minutes to practice and stay chill with your capybara 🦫")
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        manager.notify(NOTIFICATION_ID, notification)
    }

    companion object {
        const val CHANNEL_ID = "streak_reminders"
        const val NOTIFICATION_ID = 2026
    }
}

object StreakReminderScheduler {
    const val REQUEST_CODE = 1702
    const val ACTION_STREAK_REMINDER = "com.openlingo.app.action.STREAK_REMINDER"
    private const val PREFS_NAME = "openlingo_settings"
    private const val KEY_REMINDERS_ENABLED = "reminders_enabled"

    fun notificationsAllowed(context: Context): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
            PackageManager.PERMISSION_GRANTED

    /** True when the learner switched reminders on; defaults on only when notifications are allowed. */
    fun isEnabled(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_REMINDERS_ENABLED, notificationsAllowed(context))
    }

    /** Schedules the 19:00 alarm only when reminders are on and notifications are permitted. */
    fun scheduleIfEnabled(context: Context) {
        if (isEnabled(context) && notificationsAllowed(context)) schedule(context)
    }

    fun schedule(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return

        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 19)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (timeInMillis <= now.timeInMillis + 60_000L) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }

        val intent = Intent(context, StreakReminderReceiver::class.java).apply {
            action = ACTION_STREAK_REMINDER
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                if (alarmManager.canScheduleExactAlarms()) {
                    alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        target.timeInMillis,
                        pendingIntent,
                    )
                } else {
                    alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        target.timeInMillis,
                        pendingIntent,
                    )
                }
            } else {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    target.timeInMillis,
                    pendingIntent,
                )
            }
        } catch (_: SecurityException) {
            alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                target.timeInMillis,
                pendingIntent,
            )
        }
    }

    fun cancel(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, StreakReminderReceiver::class.java).apply {
            action = ACTION_STREAK_REMINDER
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        alarmManager.cancel(pendingIntent)
    }
}
