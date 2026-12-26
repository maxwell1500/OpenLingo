package com.openlingo.app

import android.Manifest
import android.app.AlarmManager
import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.openlingo.app.alarm.StreakReminderScheduler
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = PlacementTestApplication::class)
class StreakReminderSchedulerTest {

    private lateinit var app: Application
    private lateinit var prefs: android.content.SharedPreferences

    @Before
    fun setUp() {
        app = ApplicationProvider.getApplicationContext()
        prefs = app.getSharedPreferences("openlingo_settings", Context.MODE_PRIVATE)
        prefs.edit().clear().commit()
    }

    private fun scheduledAlarmCount(): Int {
        val manager = app.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        return shadowOf(manager).scheduledAlarms.size
    }

    @Test
    fun `a disabled reminder schedules no alarm`() {
        prefs.edit().putBoolean("reminders_enabled", false).commit()
        StreakReminderScheduler.scheduleIfEnabled(app)
        assertEquals(0, scheduledAlarmCount())
    }

    @Test
    fun `an enabled reminder with notification permission schedules one alarm`() {
        shadowOf(app).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        prefs.edit().putBoolean("reminders_enabled", true).commit()
        StreakReminderScheduler.scheduleIfEnabled(app)
        assertEquals(1, scheduledAlarmCount())
    }

    @Test
    fun `an enabled reminder without notification permission schedules nothing`() {
        prefs.edit().putBoolean("reminders_enabled", true).commit()
        StreakReminderScheduler.scheduleIfEnabled(app)
        assertEquals(0, scheduledAlarmCount())
    }

    @Test
    fun `scheduled reminder stays more than 60 seconds in the future`() {
        val before = System.currentTimeMillis()
        StreakReminderScheduler.schedule(app)
        val manager = app.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val triggerAt = shadowOf(manager).scheduledAlarms.single().triggerAtMs
        assert(triggerAt > before + 60_000L) {
            "expected alarm strictly beyond 60s window; triggerAt=$triggerAt before=$before"
        }
    }
}
