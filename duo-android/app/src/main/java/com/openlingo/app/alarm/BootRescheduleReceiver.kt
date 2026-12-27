package com.openlingo.app.alarm

import android.app.AlarmManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import com.openlingo.app.OpenLingoApplication
import com.openlingo.app.widget.OpenLingoWidgetProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/** After a reboot, app update, clock/timezone change, or exact-alarm grant, re-arm alarms and refresh state. */
class BootRescheduleReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action ?: return
        val isExactAlarmChange = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
            action == AlarmManager.ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED
        when {
            isExactAlarmChange -> {
                DailyResetScheduler.schedule(context)
                StreakReminderScheduler.scheduleIfEnabled(context)
            }
            action == Intent.ACTION_BOOT_COMPLETED ||
                action == Intent.ACTION_MY_PACKAGE_REPLACED ||
                action == Intent.ACTION_TIMEZONE_CHANGED ||
                action == Intent.ACTION_TIME_CHANGED -> {
                DailyResetScheduler.schedule(context)
                StreakReminderScheduler.scheduleIfEnabled(context)
                val pendingResult = goAsync()
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        val app = context.applicationContext as? OpenLingoApplication
                        app?.repository?.refreshDailyState()
                        OpenLingoWidgetProvider.updateAllSuspend(context)
                    } catch (e: Exception) {
                        android.util.Log.e("BootReschedule", "refresh failed: ${e.message}")
                    } finally {
                        pendingResult.finish()
                    }
                }
            }
        }
    }
}
