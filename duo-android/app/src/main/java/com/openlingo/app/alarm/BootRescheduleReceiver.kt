package com.openlingo.app.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** After a reboot, app update, or clock/timezone change, re-arm the alarms. */
class BootRescheduleReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_MY_PACKAGE_REPLACED,
            Intent.ACTION_TIMEZONE_CHANGED,
            "android.intent.action.TIME_SET",
            -> {
                DailyResetScheduler.schedule(context)
                StreakReminderScheduler.scheduleIfEnabled(context)
            }
        }
    }
}
