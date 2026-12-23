package com.openlingo.app

import com.openlingo.app.ui.screens.shouldShowRomaji
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RomajiVisibilityTest {

    @Test
    fun `romaji is shown only when enabled and present`() {
        assertTrue(shouldShowRomaji(showRomaji = true, romaji = "neko"))
        assertFalse(shouldShowRomaji(showRomaji = false, romaji = "neko"))
        assertFalse(shouldShowRomaji(showRomaji = true, romaji = null))
        assertFalse(shouldShowRomaji(showRomaji = true, romaji = "  "))
    }
}
