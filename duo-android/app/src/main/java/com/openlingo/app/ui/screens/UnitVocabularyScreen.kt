package com.openlingo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.ui.LookupText
import com.openlingo.app.ui.theme.isDark

/**
 * The words one unit teaches, grouped by the lesson that teaches them.
 *
 * A study surface, like the grammar drills beside it: opening it reads the corpus and
 * writes nothing. `dictionary` supplies the gloss and the clip, because the offline
 * dictionary is the one place the app states a meaning outright — the unit list itself
 * claims no translation for a word the corpus never glosses.
 */
@Composable
internal fun UnitVocabularyScreen(
    unit: UnitEntity?,
    words: List<com.openlingo.app.ui.UnitWord>,
    dictionary: com.openlingo.app.dictionary.Dictionary,
    onLookup: (com.openlingo.app.dictionary.DictionaryEntry) -> Unit,
    onPlayVoice: (String, String?) -> Unit,
    onBack: () -> Unit,
    showRomaji: Boolean = true,
    onToggleRomaji: () -> Unit = {},
    isJapanese: Boolean = false,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val grouped = remember(words) { words.groupBy { it.lessonTitle } }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxHeight()
                .widthIn(max = 640.dp)
                .fillMaxWidth()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(key = "header") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clickable(role = Role.Button, onClick = onBack)
                            .semantics { contentDescription = "Back" },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "←",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = accentBlue,
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = unit?.title ?: "Vocabulary",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f),
                    )
                    if (isJapanese) {
                        RomajiToggle(
                            showRomaji = showRomaji,
                            onToggle = onToggleRomaji,
                        )
                    }
                }
            }

            if (words.isEmpty()) {
                item(key = "empty") {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    ) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "📖 No vocabulary here",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = "None of this unit's lessons give a correct answer in the language " +
                                    "you are learning, so there is nothing to list. This is what the unit " +
                                    "actually teaches — not a list still waiting to be filled in.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            } else {
                item(key = "summary") {
                    Text(
                        text = "${words.size} ${if (words.size == 1) "word" else "words"} this unit teaches · tap a word for its definition, 🔊 to hear it",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                grouped.forEach { (lessonTitle, lessonWords) ->
                    item(key = "lesson_header_$lessonTitle") {
                        Text(
                            text = lessonTitle.uppercase(),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    itemsIndexed(
                        items = lessonWords,
                        key = { index, word -> "word_${lessonTitle}_${word.term}_$index" },
                    ) { _, word ->
                        UnitVocabularyRow(
                            word = word,
                            dictionary = dictionary,
                            onLookup = onLookup,
                            onPlayVoice = onPlayVoice,
                            showRomaji = showRomaji,
                        )
                    }
                }
            }
            item(key = "bottom_spacer") {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun UnitVocabularyRow(
    word: com.openlingo.app.ui.UnitWord,
    dictionary: com.openlingo.app.dictionary.Dictionary,
    onLookup: (com.openlingo.app.dictionary.DictionaryEntry) -> Unit,
    onPlayVoice: (String, String?) -> Unit,
    showRomaji: Boolean = true,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val audioBg = if (isDark) Color(0xFF1E3A50) else Color(0xFFE5F5FF)
    val entry = remember(word, dictionary) { dictionary.lookup(word.term) }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                LookupText(
                    text = word.term,
                    dictionary = dictionary,
                    onLookup = onLookup,
                    preferWholeTerm = true,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                val romaji = word.romaji ?: entry?.romaji
                if (shouldShowRomaji(showRomaji, romaji)) {
                    Text(
                        text = romaji.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 12.sp,
                        color = accentBlue,
                    )
                }
                val gloss = entry?.gloss
                if (!gloss.isNullOrBlank()) {
                    Text(
                        text = gloss,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            // The clip the teaching option carried, or the one the dictionary found. Never
            // a generated path and never a URL: audio is a bundled asset or it is nothing.
            val audioSrc = word.audioSrc ?: entry?.audioSrc
            if (audioSrc != null) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(audioBg, CircleShape)
                        .clickable(role = Role.Button) { onPlayVoice(audioSrc, word.term) }
                        .semantics { contentDescription = "Play audio for ${word.term}" },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(text = "🔊", fontSize = 18.sp)
                }
            }
        }
    }
}
