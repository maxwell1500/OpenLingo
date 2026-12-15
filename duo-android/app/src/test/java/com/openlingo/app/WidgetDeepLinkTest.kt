package com.openlingo.app

import android.content.Intent
import androidx.lifecycle.ViewModelProvider
import com.openlingo.app.data.ResumeSessionStore
import com.openlingo.app.ui.MainTab
import com.openlingo.app.ui.MainViewModel
import com.openlingo.app.widget.OpenLingoWidgetProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Pins the widget deep-link contract: only the widget's practice action routes. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = PlacementTestApplication::class)
class WidgetDeepLinkTest {

    @Test
    fun `only the widget practice action opens practice`() {
        assertTrue(isPracticeLaunch(OpenLingoWidgetProvider.ACTION_OPEN_PRACTICE))
        assertFalse(isPracticeLaunch(null))
        assertFalse(isPracticeLaunch("android.intent.action.MAIN"))
    }

    @Test
    fun `a warm widget tap routes the running activity to the practice tab`() {
        val app = androidx.test.core.app.ApplicationProvider.getApplicationContext<OpenLingoApplication>()
        ResumeSessionStore(app).clear()
        val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        try {
            val activity = controller.get()
            val viewModel = ViewModelProvider(activity)[MainViewModel::class.java]
            assertEquals(MainTab.Learn, viewModel.currentTab.value)

            val warmIntent = Intent(activity, MainActivity::class.java).apply {
                action = OpenLingoWidgetProvider.ACTION_OPEN_PRACTICE
            }
            controller.newIntent(warmIntent)

            assertEquals(MainTab.Practice, viewModel.currentTab.value)
            assertNull("the widget action must be consumed once", warmIntent.action)
        } finally {
            controller.pause().stop().destroy()
        }
    }
}
