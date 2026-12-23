package com.openlingo.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** One visibility rule for every pronunciation scaffold in vocabulary surfaces. */
internal fun shouldShowRomaji(showRomaji: Boolean, romaji: String?): Boolean =
    showRomaji && !romaji.isNullOrBlank()

@Composable
internal fun RomajiToggle(
    showRomaji: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .clickable(onClick = onToggle)
            .semantics { contentDescription = "Toggle pronunciation hints" },
        shape = RoundedCornerShape(8.dp),
        color = if (showRomaji) Color(0xFFE5F5FF) else Color(0xFFF5F5F5),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = if (showRomaji) Color(0xFF3D7EA6) else Color(0xFFD5D5D5),
        ),
    ) {
        Text(
            text = if (showRomaji) "あ/a" else "あ",
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (showRomaji) Color(0xFF1899D6) else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
