package com.openlingo.app

import com.openlingo.app.widget.OpenLingoWidgetProvider
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Pins the widget deep-link contract: only the widget's practice action routes. */
class WidgetDeepLinkTest {

    @Test
    fun `only the widget practice action opens practice`() {
        assertTrue(isPracticeLaunch(OpenLingoWidgetProvider.ACTION_OPEN_PRACTICE))
        assertFalse(isPracticeLaunch(null))
        assertFalse(isPracticeLaunch("android.intent.action.MAIN"))
    }
}
