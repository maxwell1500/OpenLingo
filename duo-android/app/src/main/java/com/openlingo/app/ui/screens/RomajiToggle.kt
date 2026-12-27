package com.openlingo.app.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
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
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = modifier
            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
            .toggleable(
                value = showRomaji,
                role = Role.Switch,
                onValueChange = { onToggle() },
            )
            .semantics {
                contentDescription = "Toggle pronunciation hints"
                stateDescription = if (showRomaji) "Romaji shown" else "Romaji hidden"
            },
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = if (showRomaji) colors.primaryContainer else colors.surfaceVariant,
            border = androidx.compose.foundation.BorderStroke(
                width = 1.dp,
                color = if (showRomaji) colors.primary else colors.outline,
            ),
        ) {
            Text(
                text = if (showRomaji) "あ/a" else "あ",
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (showRomaji) colors.onPrimaryContainer else colors.onSurfaceVariant,
            )
        }
    }
}