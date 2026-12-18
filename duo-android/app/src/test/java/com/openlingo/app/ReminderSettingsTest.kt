package com.openlingo.app

import android.Manifest
import android.app.AlarmManager
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.openlingo.app.alarm.ReminderSettings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = PlacementTestApplication::class)
class ReminderSettingsTest {

    private lateinit var app: android.app.Application

    @Before
    fun setUp() {
        app = ApplicationProvider.getApplicationContext()
        app.getSharedPreferences(ReminderSettings.PREFS_NAME, Context.MODE_PRIVATE).edit().clear().commit()
    }

    private fun scheduledAlarms(): Int =
        shadowOf(app.getSystemService(Context.ALARM_SERVICE) as AlarmManager).scheduledAlarms.size

    @Test
    fun `granting notification permission persists on and schedules one alarm`() {
        shadowOf(app).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        ReminderSettings.applyPermissionResult(app, granted = true)
        assertTrue(ReminderSettings.preferenceEnabled(app))
        assertEquals(1, scheduledAlarms())
    }

    @Test
    fun `denying notification permission persists off and cancels the alarm`() {
        shadowOf(app).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        ReminderSettings.applyPermissionResult(app, granted = true)
        ReminderSettings.applyPermissionResult(app, granted = false)
        assertFalse(ReminderSettings.preferenceEnabled(app))
        assertEquals(0, scheduledAlarms())
    }

    @Test
    @Config(sdk = [32])
    fun `pre-api-33 defaults reminder preference on and stores user choice`() {
        assertTrue(ReminderSettings.preferenceEnabled(app))
        ReminderSettings.setPreference(app, false)
        assertFalse(ReminderSettings.preferenceEnabled(app))
        ReminderSettings.setPreference(app, true)
        assertTrue(ReminderSettings.preferenceEnabled(app))
    }

}
