package com.openlingo.app.ui

/**
 * Manual update path while F-Droid is unavailable: the button opens the public
 * GitHub Releases page in the browser. The app itself has no network permission.
 */
object AppUpdate {
    const val RELEASES_LATEST_URL = "https://github.com/maxwell1500/OpenLingo/releases/latest"

    fun installedVersionLabel(version: String): String = "Installed version $version"
}
