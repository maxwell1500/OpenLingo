package com.openlingo.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

val ColorScheme.isDark: Boolean
    get() = background.luminance() < 0.5f

val OpenLingoGreen = Color(0xFF2E9E6B)
val OpenLingoBlue = Color(0xFF3D7EA6)
val OpenLingoYellow = Color(0xFFE8A93C)
val OpenLingoRed = Color(0xFFC0392B)
val OpenLingoOrange = Color(0xFFE67E22)

enum class ThemeAccent(
    val label: String,
    val primaryColor: Color,
    val secondaryColor: Color,
    val swatchColor: Color,
) {
    TEAL("Onsen Teal (🦫)", Color(0xFF0D9488), Color(0xFF14B8A6), Color(0xFF0D9488)),
    MATCHA("Matcha Green", Color(0xFF2E9E6B), Color(0xFF3D7EA6), Color(0xFF2E9E6B)),
    SAKURA("Sakura Pink", Color(0xFFDB2777), Color(0xFFF472B6), Color(0xFFDB2777)),
    YUZU("Yuzu Citrus", Color(0xFFB45309), Color(0xFFEAB308), Color(0xFFB45309));

    companion object {
        fun fromName(name: String?): ThemeAccent {
            return entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: TEAL
        }
    }
}
enum class ThemeMode {
    SYSTEM, LIGHT, DARK;

    companion object {
        fun fromName(name: String?): ThemeMode {
            return entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: SYSTEM
        }
    }
}

@Composable
fun OpenLingoTheme(
    accent: ThemeAccent = ThemeAccent.TEAL,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val light = remember(accent) {
        lightColorScheme(
            primary = accent.primaryColor,
            onPrimary = Color.White,
            secondary = accent.secondaryColor,
            onSecondary = Color.White,
            tertiary = OpenLingoYellow,
            background = Color.White,
            surface = Color.White,
            surfaceVariant = Color(0xFFF7F7F7),
            onSurfaceVariant = Color(0xFF777777),
            onSurface = Color(0xFF4B4B4B),
            onBackground = Color(0xFF4B4B4B),
        )
    }
    val dark = remember(accent) {
        darkColorScheme(
            primary = accent.primaryColor,
            onPrimary = Color.White,
            secondary = accent.secondaryColor,
            onSecondary = Color.White,
            tertiary = OpenLingoYellow,
            background = Color(0xFF131F24),
            surface = Color(0xFF1A2A30),
            surfaceVariant = Color(0xFF243640),
            onSurfaceVariant = Color(0xFFAAB4C0),
            onSurface = Color(0xFFE5E5E5),
            onBackground = Color(0xFFE5E5E5),
        )
    }
    MaterialTheme(
        colorScheme = if (darkTheme) dark else light,
        content = content,
    )
}
