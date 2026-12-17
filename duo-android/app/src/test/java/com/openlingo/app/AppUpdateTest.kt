package com.openlingo.app

import com.openlingo.app.ui.AppUpdate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AppUpdateTest {
    @Test
    fun `update link points at the public latest release page`() {
        assertEquals(
            "https://github.com/maxwell1500/OpenLingo/releases/latest",
            AppUpdate.RELEASES_LATEST_URL,
        )
        assertTrue(AppUpdate.RELEASES_LATEST_URL.startsWith("https://"))
    }

    @Test
    fun `installed version label names the build`() {
        assertEquals("Installed version 1.11.1", AppUpdate.installedVersionLabel("1.11.1"))
    }
}
