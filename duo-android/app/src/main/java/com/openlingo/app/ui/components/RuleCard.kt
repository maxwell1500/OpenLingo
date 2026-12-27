package com.openlingo.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.grammar.GrammarFocus
import com.openlingo.app.ui.theme.isDark

/**
 * The rule a `ChallengeEntity` teaches, shown above the answer options.
 *
 * Deliberately *not* an option card: it uses the app's note/insight palette
 * (blue left rule + pale blue fill) rather than the option-card white/selection
 * blue, carries a "RULE" label, and only its [onDismiss] button is clickable —
 * tapping the body does nothing, so it can never be mistaken for a choice.
 */
@Composable
fun RuleCard(
    ruleText: String,
    grammaticalFocus: String? = null,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val containerColor = if (isDark) Color(0xFF162B3D) else Color(0xFFF0F7FF)
    val borderColor = if (isDark) Color(0xFF2E5C85) else Color(0xFFB8DCFF)
    val labelColor = if (isDark) Color(0xFF7CC0FA) else Color(0xFF1B6FB8)
    val buttonColor = if (isDark) Color(0xFF8CD0FF) else Color(0xFF3D7EA6)
    val bodyColor = if (isDark) Color(0xFFE1EEF9) else Color(0xFF1F3A52)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.5.dp, borderColor),
    ) {
        Column(
            modifier = Modifier.padding(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = GrammarFocus.label(grammaticalFocus)?.let { "RULE • $it" } ?: "RULE",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = labelColor,
                )
                TextButton(onClick = onDismiss) {
                    Text(
                        text = "GOT IT",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = buttonColor,
                    )
                }
            }
            Text(
                text = ruleText,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 20.sp,
                color = bodyColor,
            )
        }
    }
}
