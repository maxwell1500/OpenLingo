package com.openlingo.app.ui.screens


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.layout.ime
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.rememberScrollState
import com.openlingo.app.ui.MatchPairs
import com.openlingo.app.ui.components.FuriganaParser
import com.openlingo.app.ui.components.FuriganaText
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.grammar.BlankPlaceholder
import com.openlingo.app.ui.LookupText
import com.openlingo.app.grammar.GrammarFocus
import com.openlingo.app.ui.ActiveScreen
import com.openlingo.app.ui.ContentIssueReporter
import com.openlingo.app.ui.ContentIssueTarget
import com.openlingo.app.ui.FeedbackState
import com.openlingo.app.ui.components.RuleCard
import com.openlingo.app.ui.theme.isDark

// -------------------------------------------------------------------------
// Screen 2: Interactive Exercise Screen (Question, Options, Check, Feedback)
// -------------------------------------------------------------------------

/** WI-14: discrete playback speeds. 1.0x is the default; 0.5x/0.75x cover
 *  phonemes too fast to catch, which is what the old hardcoded turtle served. */
private val AUDIO_SPEEDS = listOf(0.5f, 0.75f, 1.0f)

/** Rendered in place of an authored `___` run inside a prompt. */
private const val BLANK_PLACEHOLDER = "______"

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ExerciseScreen(
    exercise: ActiveScreen.Exercise,
    dictionary: com.openlingo.app.dictionary.Dictionary,
    onLookup: (com.openlingo.app.dictionary.DictionaryEntry) -> Unit,
    showRomaji: Boolean,
    isJapanese: Boolean,
    onToggleRomaji: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onSelectWordTile: (Int) -> Unit,
    onSelectPairTile: (Int) -> Unit = {},
    onRemoveWordTile: (Int) -> Unit,
    onPlayVoice: (String, Float, String?) -> Unit = { _, _, _ -> },
    onSkipListening: (Int) -> Unit = {},
    onTypedAnswerChange: (String) -> Unit = {},
    onCheckAnswer: () -> Unit,
    onNextChallenge: () -> Unit,
    onExit: () -> Unit,
    courseId: Int = 1,
) {
    val challenge = exercise.currentChallenge.challenge
    val options = exercise.currentChallenge.options
    val uriHandler = LocalUriHandler.current
    val progressFraction = (exercise.challengeIndex + 1).toFloat() / exercise.totalChallenges.toFloat()
    val isWordBank = challenge.type == ChallengeType.WORD_BANK
    val isListen = challenge.type == ChallengeType.LISTEN
    val isMatchPairs = challenge.type == ChallengeType.MATCH_PAIRS
    val isConjugate = challenge.type == ChallengeType.CONJUGATE
    val isFillBlank = challenge.type == ChallengeType.FILL_BLANK
    val isAssist = challenge.type == ChallengeType.ASSIST
    // An INTRO card has no options, so `selectedOptionId` is always null and the
    // `else` branch below would keep CHECK disabled forever — a card with
    // nothing to choose is always already "answered". `checkAnswer()` clears it
    // as FeedbackState.Intro and writes nothing, which turns the button into
    // CONTINUE without a success banner for an ungraded card.
    val hasSelection = when {
        challenge.type == ChallengeType.INTRO -> true
        isMatchPairs -> MatchPairs.isComplete(options, exercise.matchedPairIds)
        isWordBank -> exercise.selectedWordTileIds.isNotEmpty()
        isFillBlank -> exercise.typedAnswer.isNotBlank()
        else -> exercise.selectedOptionId != null
    }
    // Transcript fallback for LISTEN: resets with each new challenge.
    val listenAnswer = options.firstOrNull { it.correct }
    val isChecked = exercise.feedback != null
    val isAssessment = exercise.isAssessment
    val allowPromptLookup = com.openlingo.app.ui.ExerciseQuizRules.canLookupPrompt(isChecked, isAssessment)
    val allowOptionLookup = com.openlingo.app.ui.ExerciseQuizRules.canLookupOption(isChecked, isAssessment)
    val promptDictionary = if (allowPromptLookup) dictionary else com.openlingo.app.dictionary.Dictionary.EMPTY
    val canPeekRule = com.openlingo.app.ui.ExerciseQuizRules.canPeekRuleBeforeCheck(challenge, isAssessment)
    // Collapsed by default on graded challenges so grammar rules never spoil the answer before trying.
    var ruleExpanded by remember(challenge.id) { mutableStateOf(false) }
    var audioSpeed by remember { mutableStateOf(1.0f) }
    val playAtChosenSpeed: (String) -> Unit = { src -> onPlayVoice(src, audioSpeed, null) }
    val ruleText = challenge.ruleText
    val showRuleToggle = ruleText != null && !isChecked && canPeekRule && !ruleExpanded
    val showRuleCard = ruleText != null && !isChecked && canPeekRule && ruleExpanded
    val isIntro = challenge.type == ChallengeType.INTRO
    val introOption = options.firstOrNull()
    // The curriculum puts the target in the option when it seeded one (option.text,
    // with the reading in option.romaji); a card seeded with no option carries it
    // in the question instead.
    val introGlyph = introOption?.text?.takeIf { it.isNotBlank() } ?: challenge.question
    // The question is the English meaning only when it is not the glyph itself.
    val introMeaning = if (!introOption?.text.isNullOrBlank()) challenge.question else null
    val introAudioSrc = if (isIntro) challenge.audioSrc ?: introOption?.audioSrc else null
    // An INTRO card is a discovery, not a question: the learner is shown the new
    // word/kana and is expected to hear it before moving on, so the clip plays
    // once as the card appears. Keyed on challenge.id, so it fires on entering
    // the card and never again on recomposition, and the session-scoped
    // `audioSpeed` is read as-is. The glyph is the TTS fallback: a card with no
    // bundled audio is still pronounceable, so it is never silent.
    LaunchedEffect(challenge.id, introAudioSrc) {
        if (isIntro) onPlayVoice(introAudioSrc ?: "", audioSpeed, introGlyph)
    }
    // A LISTEN card is "tap what you hear": with no clip on the challenge the
    // only thing left to pronounce is the correct answer, so the speaker falls
    // back to it through TTS instead of going silent on a blank src.
    val listenAudioSrc = challenge.audioSrc ?: listenAnswer?.audioSrc ?: ""
    val isDark = MaterialTheme.colorScheme.isDark
    val accentBlue = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val reportIssueUrl = (exercise.feedback as? FeedbackState.Incorrect)?.let { feedback ->
        val selectedAnswer = when {
            isWordBank -> exercise.selectedWordTileIds
                .mapNotNull { id -> options.find { it.id == id }?.text }
                .joinToString(" ")
            isFillBlank -> exercise.typedAnswer
            else -> options.firstOrNull { it.id == exercise.selectedOptionId }?.text.orEmpty()
        }
        ContentIssueReporter.buildUrl(
            ContentIssueTarget(
                courseId = courseId,
                screen = "Exercise (${challenge.type.name}) — challenge ${challenge.id}",
                challengeId = challenge.id,
                prompt = challenge.question,
                selectedAnswer = selectedAnswer,
                correctAnswer = com.openlingo.app.ui.correctAnswerForDisplay(feedback.correctAnswer, challenge, options),
                exampleSentence = challenge.exampleSentence,
            ),
        )
    }
    val exerciseScrollState = remember(challenge.id) { androidx.compose.foundation.ScrollState(0) }
    // Opt-in per-question reading hint: romaji next to kana would otherwise give the
    // answer away, so graded kana options hide it until the learner asks.
    var readingHintShown by remember(challenge.id) { mutableStateOf(false) }
    val romajiSuppressed = shouldSuppressOptionRomaji(
        challenge = challenge,
        options = options,
        isChecked = isChecked,
    )
    val canOfferReadingHint = isJapanese && romajiSuppressed && !isChecked &&
        challenge.type != ChallengeType.MATCH_PAIRS && challenge.type != ChallengeType.LISTEN &&
        options.any { !it.romaji.isNullOrBlank() }
    val showOptionRomaji = isJapanese &&
        ((showRomaji && !romajiSuppressed) || (readingHintShown && canOfferReadingHint))

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clickable(role = Role.Button, onClick = onExit)
                            .semantics { contentDescription = "Exit lesson" },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "✕",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .weight(1f)
                            .height(12.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = Color(0xFF2E9E6B),
                        trackColor = MaterialTheme.colorScheme.outlineVariant,
                    )

                    // Japanese-course chrome only: a Spanish lesson has no romaji
                    // to switch, so the toggle must not render there.
                    if (isJapanese) {
                        RomajiToggle(
                            showRomaji = showRomaji,
                            onToggle = onToggleRomaji,
                        )
                    }
                }
            }
        },
        bottomBar = {
            ExerciseBottomBar(
                feedback = exercise.feedback,
                correctAnswerFallback = (exercise.feedback as? FeedbackState.Incorrect)?.let {
                    com.openlingo.app.ui.correctAnswerForDisplay(
                        it.correctAnswer,
                        challenge,
                        options,
                    )
                },
                hasSelection = hasSelection,
                isIntro = isIntro,
                isMatchPairs = isMatchPairs,
                onCheck = onCheckAnswer,
                onContinue = onNextChallenge,
                onReportIssue = reportIssueUrl?.let { url -> { runCatching { uriHandler.openUri(url) } } },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
                // A kana match board is eight rows of tiles plus the prompt, the
                // question and the rule card; without scroll the last rows sit
                // under the bottom bar, where no tap can reach them.
                .verticalScroll(exerciseScrollState),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            // An INTRO card replaces the whole body: a prompt line above an empty
            // option list reads as a broken question, so it gets its own card
            // instead, and the generic body below is not composed at all.
            if (exercise.isReviewingMistakes) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = if (isDark) Color(0xFF3A2B12) else Color(0xFFFFF4DC),
                ) {
                    Text(
                        text = "↺ Reviewing missed questions",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color(0xFFF5C469) else Color(0xFFB36B00),
                    )
                }
            }
            if (isIntro) {
                IntroChallengeCard(
                    glyph = introGlyph,
                    reading = introOption?.romaji,
                    showReading = isJapanese && showRomaji,
                    meaning = introMeaning,
                    exampleSentence = challenge.exampleSentence,
                    ruleText = ruleText,
                    onPlayAudio = { onPlayVoice(introAudioSrc ?: "", audioSpeed, introGlyph) },
                    onPlayExample = {
                        challenge.exampleSentence?.let {
                            onPlayVoice(challenge.exampleAudioSrc ?: "", audioSpeed, it)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            } else {
            // Prompt
            Text(
                text = when (challenge.type) {
                    ChallengeType.SELECT -> {
                        val q = challenge.question.trim()
                        if (q.startsWith("Which ", true) || q.startsWith("What ", true) || q.startsWith("How ", true)) {
                            "Choose the best answer"
                        } else {
                            "Select the correct meaning"
                        }
                    }
                    ChallengeType.ASSIST -> "Finish the translation"
                    ChallengeType.WORD_BANK -> "Tap the matching tiles"
                    ChallengeType.LISTEN -> "Tap what you hear"
                    ChallengeType.MATCH_PAIRS -> "Tap the matching pairs"
                    ChallengeType.STORY -> "Read the story and answer the question"
                    ChallengeType.CONJUGATE -> "Pick the correct form"
                    ChallengeType.FILL_BLANK -> "Fill in the blank"
                    ChallengeType.INTRO -> "New word"
                },
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
            )

            // Question Header with Audio Button
            if (isListen) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        AudioSpeakerButton(
                            size = 72.dp,
                            onClick = { onPlayVoice(listenAudioSrc, audioSpeed, listenAnswer?.text) },
                        )
                        // WI-14: the turtle's fixed 0.6x becomes a real speed
                        // stepper, so the same control also reaches SELECT,
                        // STORY and every other challenge that has audio.
                        AudioSpeedSelector(
                            selected = audioSpeed,
                            onSelect = { audioSpeed = it },
                            onPlayAt = { speed -> onPlayVoice(listenAudioSrc, speed, listenAnswer?.text) },
                        )
                    }
                    Text(
                        text = "Tap to listen • pick a speed to replay",
                        style = MaterialTheme.typography.bodyMedium,
                        color = accentBlue,
                        fontWeight = FontWeight.SemiBold,
                    )
                    if (exercise.feedback == null) {
                        Box(
                            modifier = Modifier
                                .defaultMinSize(minHeight = 48.dp)
                                .clickable(role = Role.Button) { onSkipListening(challenge.id) }
                                .padding(horizontal = 8.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "🔇 Can't listen right now? Skip",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Medium,
                            )
                        }
                    }
                }
            } else if (challenge.type == ChallengeType.STORY) {
                val passage = exercise.currentChallenge.passage
                val storyAudioSrc = passage?.audioSrc ?: challenge.audioSrc
                val storyFallback = passage?.body ?: challenge.question
                val storyBg = if (isDark) Color(0xFF2C2618) else Color(0xFFFBF8EE)
                val storyBorder = if (isDark) Color(0xFF6B5A32) else Color(0xFFE5D8B8)
                val storyLabel = if (isDark) Color(0xFFF0C674) else Color(0xFF8C6B1F)
                val storyBody = if (isDark) Color(0xFFF4EFE4) else Color(0xFF2C2C2C)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = storyBg),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, storyBorder),
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(text = "STORY MODE", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = storyLabel)
                            if (storyAudioSrc != null || passage != null) {
                                AudioSpeakerButton(
                                    size = 36.dp,
                                    contentDescription = "Play story audio",
                                    onClick = { onPlayVoice(storyAudioSrc ?: "", audioSpeed, storyFallback) },
                                )
                            }
                        }
                        if (passage != null) {
                            if (passage.title.isNotBlank()) {
                                Text(
                                    text = passage.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = storyLabel,
                                )
                            }
                            LookupText(
                                text = passage.body,
                                dictionary = promptDictionary,
                                onLookup = onLookup,
                                style = MaterialTheme.typography.bodyMedium,
                                color = storyBody,
                                lineHeight = 22.sp,
                            )
                            HorizontalDivider(color = storyBorder)
                        }
                        LookupText(
                            text = challenge.question,
                            dictionary = promptDictionary,
                            onLookup = onLookup,
                            style = MaterialTheme.typography.bodyMedium,
                            color = storyBody,
                            lineHeight = 22.sp,
                        )
                    }
                }
            } else if (isFillBlank || isAssist) {
                // WI-04 / WI-15: both carry their scaffold inside `question` as a
                // `___` run. FILL_BLANK then asks the learner to *type* the missing
                // form; ASSIST offers it as options. The sentence and its blank are
                // rendered identically so the two mechanics differ only in how the
                // answer is produced.
                val scaffold = BlankPlaceholder.parse(challenge.question)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    if (challenge.audioSrc != null) {
                        AudioSpeakerButton(
                            size = 44.dp,
                            onClick = { challenge.audioSrc.let(playAtChosenSpeed) },
                        )
                    }
                    LookupText(
                        text = if (scaffold != null) {
                            scaffold.before.trimEnd() + " " + BLANK_PLACEHOLDER + scaffold.after
                        } else {
                            challenge.question
                        },
                        dictionary = promptDictionary,
                        onLookup = onLookup,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 30.sp,
                        modifier = Modifier.weight(1f),
                    )
                }
            } else if (isConjugate) {
                // WI-03: the prompt already names the required form ("the preterite
                // of hablar — yo"); what makes this readable is the lemma at headline
                // scale plus the machine focus tag, humanised, so the learner sees
                // which paradigm they are working in.
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    if (challenge.audioSrc != null) {
                        AudioSpeakerButton(
                            size = 44.dp,
                            onClick = { challenge.audioSrc.let(playAtChosenSpeed) },
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        LookupText(
                            text = challenge.question,
                            dictionary = promptDictionary,
                            onLookup = onLookup,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 30.sp,
                        )
                        GrammarFocus.label(challenge.grammaticalFocus)?.let { focus ->
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isDark) Color(0xFF162B3D) else Color(0xFFF0F7FF),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isDark) Color(0xFF2E5C85) else Color(0xFFB8DCFF),
                                ),
                            ) {
                                Text(
                                    text = focus,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDark) Color(0xFF7CC0FA) else Color(0xFF1B6FB8),
                                )
                            }
                        }
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    if (challenge.audioSrc != null) {
                        AudioSpeakerButton(
                            size = 44.dp,
                            onClick = { challenge.audioSrc.let(playAtChosenSpeed) },
                        )
                    }
                    LookupText(
                        text = challenge.question,
                        dictionary = promptDictionary,
                        onLookup = onLookup,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // WI-14: LISTEN carries the speed stepper inline with its large
            // speaker; every other challenge that has audio gets it here, so
            // the control is not a LISTEN-only privilege.
            val speedAudioSrc = when {
                isListen -> null
                challenge.type == ChallengeType.STORY ->
                    exercise.currentChallenge.passage?.audioSrc ?: challenge.audioSrc
                else -> challenge.audioSrc
            }
            speedAudioSrc?.let { src ->
                AudioSpeedSelector(
                    selected = audioSpeed,
                    onSelect = { audioSpeed = it },
                    onPlayAt = { speed -> onPlayVoice(src, speed, null) },
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            if (allowPromptLookup || allowOptionLookup) {
                Text(
                    text = if (allowOptionLookup) {
                        "Tap a word above to look it up · hold an answer for its definition"
                    } else {
                        "Tap a word above to look it up"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            if (canOfferReadingHint && !readingHintShown) {
                Surface(
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .clickable(role = Role.Button) { readingHintShown = true },
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                        Text(
                            text = "💡 Show reading hint",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                        )
                    }
                }
            }
            if (showRuleToggle) {
                Surface(
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .clickable(role = Role.Button) { ruleExpanded = true },
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                        Text(
                            text = "💡 Show grammar rule",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                        )
                    }
                }
            }
            if (showRuleCard) {
                RuleCard(
                    ruleText = ruleText,
                    grammaticalFocus = challenge.grammaticalFocus,
                    onDismiss = { ruleExpanded = false },
                )
            }

            // Exercise Body: WORD_BANK vs Options List
            if (isMatchPairs) {
                MatchPairsContent(
                    options = options,
                    selectedFirstId = exercise.selectedPairFirstId,
                    matchedIds = exercise.matchedPairIds,
                    hint = exercise.pairMissHint,
                    showRomaji = showOptionRomaji,
                    allowLookup = allowOptionLookup,
                    dictionary = dictionary,
                    onLookup = onLookup,
                    onSelect = onSelectPairTile,
                )
            } else if (isWordBank) {
                WordBankContent(
                    options = options,
                    selectedOptionIds = exercise.selectedWordTileIds,
                    showRomaji = showOptionRomaji,
                    isChecked = isChecked,
                    allowLookup = allowOptionLookup,
                    dictionary = dictionary,
                    onLookup = onLookup,
                    onSelectTile = onSelectWordTile,
                    onRemoveTile = onRemoveWordTile,
                )
            } else if (isFillBlank) {
                // WI-04: typed production. The field follows the styling of the
                // backup-import field and is disabled once feedback exists, so
                // the typed answer cannot be edited after it is graded.
                // Bring the field + accent bar into view whenever focused or when the IME opens.
                val bringIntoViewRequester = remember { BringIntoViewRequester() }
                val coroutineScope = rememberCoroutineScope()
                val density = LocalDensity.current
                val imeVisible = WindowInsets.ime.getBottom(density) > 0
                var fieldFocused by remember(challenge.id) { mutableStateOf(false) }
                LaunchedEffect(imeVisible, fieldFocused) {
                    if (imeVisible && fieldFocused) {
                        bringIntoViewRequester.bringIntoView()
                    }
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .bringIntoViewRequester(bringIntoViewRequester),
                ) {
                    androidx.compose.material3.OutlinedTextField(
                        value = exercise.typedAnswer,
                        onValueChange = onTypedAnswerChange,
                        enabled = exercise.feedback == null,
                        singleLine = true,
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                            imeAction = androidx.compose.ui.text.input.ImeAction.Done,
                        ),
                        keyboardActions = androidx.compose.foundation.text.KeyboardActions(
                            onDone = { if (hasSelection) onCheckAnswer() },
                        ),
                        placeholder = { Text("Type the missing word") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .onFocusEvent { state ->
                                fieldFocused = state.isFocused
                                if (state.isFocused) {
                                    coroutineScope.launch { bringIntoViewRequester.bringIntoView() }
                                }
                            },
                    )
                    if (!isJapanese && exercise.feedback == null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            listOf("á", "é", "í", "ó", "ú", "ñ", "ü", "¿", "¡").forEach { accent ->
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        MaterialTheme.colorScheme.outlineVariant,
                                    ),
                                    modifier = Modifier
                                        .defaultMinSize(minWidth = 36.dp, minHeight = 36.dp)
                                        .clickable(role = Role.Button) {
                                            onTypedAnswerChange(exercise.typedAnswer + accent)
                                        },
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    ) {
                                        Text(
                                            text = accent,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    options.forEach { option ->
                        val isSelected = exercise.selectedOptionId == option.id
                        val showAudio = com.openlingo.app.ui.ExerciseQuizRules.shouldShowOptionAudioButton(
                            challenge = challenge,
                            options = options,
                            option = option,
                            isChecked = isChecked,
                        )

                        OptionCard(
                            text = option.text,
                            romaji = option.romaji,
                            showRomaji = showOptionRomaji,
                            isSelected = isSelected,
                            isChecked = isChecked,
                            isCorrectAnswer = isChecked && option.correct,
                            hasAudio = showAudio,
                            allowLookup = allowOptionLookup,
                            dictionary = dictionary,
                            onLookup = onLookup,
                            onClick = { onSelectOption(option.id) },
                            onAudioClick = {
                                option.audioSrc?.let { src -> onPlayVoice(src, audioSpeed, option.text) }
                            },
                        )
                    }
                }
            }
            }
        }
    }
}

/**
 * Phase 1's ungraded discovery card, given a face of its own.
 *
 * An INTRO challenge has nothing to answer, so the generic exercise body would
 * render a prompt line ("New word") above an empty option list - a screen that
 * reads as broken rather than calm. This card instead states the badge, the
 * glyph at display scale, its reading, its meaning, and the tip, with the audio
 * button as the single interaction. Nothing here is gradeable, so nothing
 * advertises a check: the bottom bar shows CONTINUE.
 */
@Composable
private fun IntroChallengeCard(
    glyph: String,
    reading: String?,
    showReading: Boolean = true,
    meaning: String?,
    exampleSentence: String?,
    ruleText: String?,
    onPlayAudio: () -> Unit,
    onPlayExample: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // A kana card is short and is announced as a sound; anything longer is a
    // word. The same threshold sets the glyph size, so a two-kana digraph still
    // gets the large display treatment rather than being shrunk as a "word".
    val isDark = MaterialTheme.colorScheme.isDark
    val trimmedGlyph = glyph.trim()
    val isKana = (trimmedGlyph.length in 1..2 && trimmedGlyph.all {
        it in '\u3040'..'\u309F' || it in '\u30A0'..'\u30FF' || it == 'ー'
    }) || meaning?.startsWith("Sound:") == true
    val displayMeaning = meaning?.takeIf { it.isNotBlank() && it.trim() != trimmedGlyph }
    // The screen's body column scrolls, so this card needs no scroll of its own;
    // a nested same-axis scroller would eat the gesture the parent should get.
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Surface(
            shape = RoundedCornerShape(999.dp),
            color = if (isDark) Color(0xFF14351F) else Color(0xFFEAF7EF),
        ) {
            Text(
                text = if (isKana) "NEW SOUND" else "NEW WORD",
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E9E6B),
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                val readingVisible = shouldShowRomaji(showReading, reading)
                if (FuriganaParser.containsKanji(glyph) && readingVisible) {
                    FuriganaText(
                        text = glyph,
                        reading = reading.orEmpty(),
                        showRuby = true,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = if (isKana) 48.sp else 32.sp,
                            lineHeight = if (isKana) 60.sp else 40.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                        baseColor = MaterialTheme.colorScheme.onSurface,
                    )
                } else {
                    Text(
                        text = glyph,
                        fontSize = if (isKana) 48.sp else 32.sp,
                        lineHeight = if (isKana) 60.sp else 40.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                    )
                    if (readingVisible) {
                        Text(
                            text = reading.orEmpty(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
                if (!displayMeaning.isNullOrBlank()) {
                    Text(
                        text = displayMeaning,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }

        // Always present: the glyph is always pronounceable, so a card whose
        // audio asset is missing still has something to say through TTS. Gating
        // this on a non-null clip would leave those cards with no way to hear
        // the new sound at all.
        AudioSpeakerButton(
            size = 56.dp,
            onClick = onPlayAudio,
        )

        if (!exampleSentence.isNullOrBlank()) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = if (isDark) Color(0xFF172D20) else Color(0xFFF7FBF7),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    if (isDark) Color(0xFF2E6142) else Color(0xFFCDE7D4),
                ),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "EXAMPLE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color(0xFF5FE09B) else Color(0xFF2E7D4F),
                        )
                        Text(
                            text = exampleSentence,
                            fontSize = 15.sp,
                            color = if (isDark) Color(0xFFDDF5E6) else Color(0xFF24422F),
                            lineHeight = 21.sp,
                        )
                    }
                    AudioSpeakerButton(
                        size = 36.dp,
                        contentDescription = "Play example sentence audio",
                        onClick = onPlayExample,
                    )
                }
            }
        }

        if (!ruleText.isNullOrBlank()) {
            // The tip is what the card exists to deliver, so it is part of the
            // card rather than the dismissible RuleCard the graded challenges
            // use: there is nothing here to grade, and a learner who dismisses
            // the only content loses it.
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = if (isDark) Color(0xFF162B3D) else Color(0xFFF2F8FD),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    if (isDark) Color(0xFF2E5C85) else Color(0xFFB8DCFF),
                ),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(text = "💡", fontSize = 16.sp)
                    Text(
                        text = ruleText,
                        fontSize = 14.sp,
                        color = if (isDark) Color(0xFFE1EEF9) else Color(0xFF1B4B6B),
                        lineHeight = 20.sp,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBankContent(
    options: List<ChallengeOptionEntity>,
    selectedOptionIds: List<Int>,
    showRomaji: Boolean,
    allowLookup: Boolean = false,
    dictionary: com.openlingo.app.dictionary.Dictionary,
    onLookup: (com.openlingo.app.dictionary.DictionaryEntry) -> Unit,
    isChecked: Boolean,
    onSelectTile: (Int) -> Unit,
    onRemoveTile: (Int) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        // Assembled Sentence Slot
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 84.dp),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            border = androidx.compose.foundation.BorderStroke(1.5.dp, MaterialTheme.colorScheme.outlineVariant),
        ) {
            FlowRow(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (selectedOptionIds.isEmpty()) {
                    Text(
                        text = "Tap tiles below to build the sentence",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(8.dp),
                    )
                } else {
                    selectedOptionIds.forEach { optionId ->
                        val option = options.find { it.id == optionId }
                        if (option != null) {
                            AssembledWordTileChip(
                                text = option.text,
                                romaji = option.romaji,
                                showRomaji = showRomaji,
                                allowLookup = allowLookup,
                                dictionary = dictionary,
                                onLookup = onLookup,
                                onClick = { if (!isChecked) onRemoveTile(optionId) },
                            )
                        }
                    }
                }
            }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, thickness = 1.dp)

        // Available Word Bank Tiles
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            options.forEach { option ->
                val isPlaced = option.id in selectedOptionIds
                WordTileChip(
                    text = option.text,
                    romaji = option.romaji,
                    showRomaji = showRomaji,
                    isPlaced = isPlaced,
                    allowLookup = allowLookup,
                    dictionary = dictionary,
                    onLookup = onLookup,
                    onClick = { if (!isChecked) onSelectTile(option.id) },
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun WordTileChip(
    text: String,
    romaji: String? = null,
    showRomaji: Boolean = true,
    isPlaced: Boolean = false,
    allowLookup: Boolean = false,
    dictionary: com.openlingo.app.dictionary.Dictionary,
    onLookup: (com.openlingo.app.dictionary.DictionaryEntry) -> Unit,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .defaultMinSize(minHeight = 48.dp)
            .combinedClickable(
                enabled = !isPlaced,
                onClick = onClick,
                onLongClick = if (allowLookup && !isPlaced) ({ dictionary.lookup(text)?.let(onLookup) }) else null,
            )
            .let { mod ->
                if (isPlaced) {
                    mod.clearAndSetSemantics {}
                } else {
                    mod.semantics {
                        contentDescription = if (allowLookup) {
                            "Word tile $text; long press for a definition"
                        } else {
                            "Word tile $text"
                        }
                    }
                }
            },
        shape = RoundedCornerShape(12.dp),
        color = if (isPlaced) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface,
        shadowElevation = if (isPlaced) 0.dp else 2.dp,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.5.dp,
            color = if (isPlaced) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.outlineVariant,
        ),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = if (isPlaced) Color.Transparent else MaterialTheme.colorScheme.onSurface,
            )
            if (showRomaji && !romaji.isNullOrBlank()) {
                Text(
                    text = romaji,
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 11.sp,
                    color = if (isPlaced) Color.Transparent else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun AssembledWordTileChip(
    text: String,
    romaji: String? = null,
    showRomaji: Boolean = true,
    allowLookup: Boolean = false,
    dictionary: com.openlingo.app.dictionary.Dictionary,
    onLookup: (com.openlingo.app.dictionary.DictionaryEntry) -> Unit,
    onClick: () -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val tileBg = if (isDark) Color(0xFF1B3A50) else Color(0xFFE5F5FF)
    val tileBorder = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val tileText = if (isDark) Color(0xFF8CD0FF) else Color(0xFF1899D6)
    val tileRomaji = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    Surface(
        modifier = Modifier
            .defaultMinSize(minHeight = 48.dp)
            .combinedClickable(
                onClick = onClick,
                onLongClick = if (allowLookup) ({ dictionary.lookup(text)?.let(onLookup) }) else null,
            )
            .semantics { contentDescription = "Placed tile $text; tap to remove" },
        shape = RoundedCornerShape(12.dp),
        color = tileBg,
        shadowElevation = 2.dp,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.5.dp,
            color = tileBorder,
        ),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = tileText,
            )

            if (showRomaji && !romaji.isNullOrBlank()) {
                Text(
                    text = romaji,
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 11.sp,
                    color = tileRomaji,
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun MatchPairsContent(
    options: List<ChallengeOptionEntity>,
    selectedFirstId: Int?,
    matchedIds: Set<Int>,
    hint: String?,
    showRomaji: Boolean,
    allowLookup: Boolean = false,
    dictionary: com.openlingo.app.dictionary.Dictionary,
    onLookup: (com.openlingo.app.dictionary.DictionaryEntry) -> Unit,
    onSelect: (Int) -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val selectedBg = if (isDark) Color(0xFF1B3A50) else Color(0xFFDDF4FF)
    val selectedBorder = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    Text(
        text = "Tap matching pairs to clear the board",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    if (hint != null) {
        Text(
            text = hint,
            style = MaterialTheme.typography.bodySmall,
            color = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B),
        )
        Spacer(modifier = Modifier.height(6.dp))
    }
    Spacer(modifier = Modifier.height(12.dp))
    val shuffled = remember(options) { MatchPairs.shuffledBoard(options) }
    shuffled.chunked(2).forEach { row ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            row.forEach { opt ->
                val isMatched = matchedIds.contains(opt.id)
                val isSelected = opt.id == selectedFirstId
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(72.dp)
                        .alpha(if (isMatched) 0.35f else 1f)
                        .combinedClickable(
                            enabled = !isMatched,
                            onClick = { onSelect(opt.id) },
                            onLongClick = if (allowLookup && !isMatched) ({ dictionary.lookup(opt.text)?.let(onLookup) }) else null,
                        )
                        .semantics {
                            selected = isSelected
                            if (isMatched) {
                                stateDescription = "Matched"
                            }
                            contentDescription = when {
                                isMatched -> "Match tile ${opt.text}, matched"
                                allowLookup -> "Match tile ${opt.text}; long press for a definition"
                                else -> "Match tile ${opt.text}"
                            }
                        },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = when {
                            isMatched -> MaterialTheme.colorScheme.surfaceVariant
                            isSelected -> selectedBg
                            else -> MaterialTheme.colorScheme.surface
                        },
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        width = 2.dp,
                        color = when {
                            isMatched -> MaterialTheme.colorScheme.outlineVariant
                            isSelected -> selectedBorder
                            else -> MaterialTheme.colorScheme.outlineVariant
                        },
                    ),
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = if (isMatched) "✓ ${opt.text}" else opt.text,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = if (isMatched) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                            )
                            if (showRomaji && opt.romaji != null && !isMatched) {
                                Text(
                                    text = opt.romaji,
                                    fontSize = 11.sp,
                                    color = selectedBorder,
                                )
                            }
                        }
                    }
                }
            }
            if (row.size == 1) Spacer(modifier = Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun AudioSpeakerButton(
    size: androidx.compose.ui.unit.Dp = 56.dp,
    contentDescription: String = "Play audio",
    onClick: () -> Unit,
) {
    val touchSize = if (size < 48.dp) 48.dp else size
    Box(
        modifier = Modifier
            .size(touchSize)
            .clickable(role = Role.Button, onClick = onClick)
            .semantics { this.contentDescription = contentDescription },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .background(Color(0xFF3D7EA6), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = "🔊", fontSize = (size.value * 0.45).sp)
        }
    }
}

/**
 * WI-14: discrete playback speeds, replacing the fixed 0.6f turtle button.
 *
 * Tapping a step both selects it (so the main speaker button replays at that
 * speed) and plays the clip once at it, so the learner hears the difference
 * immediately rather than having to select then press play. One control, no
 * competing slow affordance.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AudioSpeedSelector(
    selected: Float,
    onSelect: (Float) -> Unit,
    onPlayAt: (Float) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val labelColor = if (isDark) Color(0xFFFBBF24) else Color(0xFF8C6B1F)
    val selectedBg = if (isDark) Color(0xFF5A4010) else Color(0xFFE8A93C)
    val selectedText = if (isDark) Color(0xFFFDE68A) else Color(0xFF4A3206)
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "SPEED",
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = labelColor,
        )
        // FlowRow, not Row: the three labels are fixed-width text, so at a large
        // font scale a plain Row would overflow its parent and clip. FlowRow
        // wraps onto a second line instead, so the selector cannot clip at any
        // font scale regardless of how the surrounding row is constrained.
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            AUDIO_SPEEDS.forEach { speed ->
                val isSelected = speed == selected
                Surface(
                    modifier = Modifier
                        .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                        .clickable(role = Role.Tab) {
                            onSelect(speed)
                            onPlayAt(speed)
                        }
                        .semantics {
                            this.selected = isSelected
                            contentDescription = "Playback speed ${speed}x"
                        },
                    shape = RoundedCornerShape(8.dp),
                    color = if (isSelected) selectedBg else MaterialTheme.colorScheme.surfaceVariant,
                    border = androidx.compose.foundation.BorderStroke(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) Color(0xFFB8860B) else Color(0xFFE8A93C),
                    ),
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
                        Text(
                            text = "${speed}x",
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) selectedText else labelColor,
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun OptionCard(
    text: String,
    romaji: String? = null,
    showRomaji: Boolean = true,
    isSelected: Boolean,
    isChecked: Boolean,
    isCorrectAnswer: Boolean = false,
    hasAudio: Boolean,
    allowLookup: Boolean = false,
    dictionary: com.openlingo.app.dictionary.Dictionary,
    onLookup: (com.openlingo.app.dictionary.DictionaryEntry) -> Unit,
    onClick: () -> Unit,
    onAudioClick: () -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.isDark
    val correctBg = if (isDark) Color(0xFF1B3A26) else Color(0xFFDDF4DD)
    val correctText = if (isDark) Color(0xFFC8F7CE) else Color(0xFF2E7D32)
    val wrongBg = if (isDark) Color(0xFF421C20) else Color(0xFFFBE0E0)
    val wrongText = if (isDark) Color(0xFFFF8A8A) else Color(0xFFC0392B)
    val selectedBg = if (isDark) Color(0xFF1B3A50) else Color(0xFFDDF4FF)
    val selectedText = if (isDark) Color(0xFF8CD0FF) else Color(0xFF1899D6)
    val selectedSub = if (isDark) Color(0xFF7CC0FA) else Color(0xFF3D7EA6)
    val audioBg = if (isDark) Color(0xFF1E3A50) else Color(0xFFE5F5FF)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                enabled = !isChecked || allowLookup,
                onClick = { if (!isChecked) onClick() },
                onLongClick = if (allowLookup) ({ dictionary.lookup(text)?.let(onLookup) }) else null,
            )
            .semantics {
                selected = isSelected
                val answerState = when {
                    isCorrectAnswer -> "; correct answer"
                    isSelected && isChecked -> "; your incorrect answer"
                    else -> ""
                }
                val lookupHint = if (allowLookup) "; long press for a definition" else ""
                contentDescription = "Answer option $text$answerState$lookupHint"
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                isCorrectAnswer -> correctBg
                isSelected && isChecked -> wrongBg
                isSelected -> selectedBg
                else -> MaterialTheme.colorScheme.surface
            },
        ),
        border = androidx.compose.foundation.BorderStroke(
            width = if (isSelected) 2.dp else 1.5.dp,
            color = when {
                isCorrectAnswer -> Color(0xFF2E9E6B)
                isSelected && isChecked -> Color(0xFFC0392B)
                isSelected -> selectedSub
                else -> MaterialTheme.colorScheme.outlineVariant
            },
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            if (showRomaji && !romaji.isNullOrBlank() && FuriganaParser.containsJapanese(text) && romaji.any { FuriganaParser.isKana(it) }) {
                FuriganaText(
                    text = text,
                    reading = romaji,
                    showRuby = true,
                    modifier = Modifier.weight(1f),
                    rubyColor = selectedSub,
                    isSelected = isSelected,
                )
            } else {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = when {
                            isCorrectAnswer -> correctText
                            isSelected && isChecked -> wrongText
                            isSelected -> selectedText
                            else -> MaterialTheme.colorScheme.onSurface
                        },
                    )
                    if (showRomaji && !romaji.isNullOrBlank()) {
                        Text(
                            text = romaji,
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 13.sp,
                            color = when {
                                isCorrectAnswer -> correctText
                                isSelected && isChecked -> wrongText
                                isSelected -> selectedSub
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            },
                        )
                    }
                }
            }
            if (hasAudio) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(audioBg, CircleShape)
                        .clickable(role = Role.Button, onClick = onAudioClick)
                        .semantics { contentDescription = "Play audio for $text" },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(text = "🔊", fontSize = 16.sp)
                }
            }
        }
    }
}

/**
 * Suppresses romaji pronunciation hints on graded options whenever showing them
 * would give away the answer before the learner submits (e.g. "Which kana is 'a'?",
 * "What is 'Hotel' in Katakana?", or MATCH_PAIRS boards).
 */
internal fun shouldSuppressOptionRomaji(
    challenge: com.openlingo.app.data.local.entities.ChallengeEntity,
    options: List<com.openlingo.app.data.local.entities.ChallengeOptionEntity>,
    isChecked: Boolean,
): Boolean {
    if (isChecked || challenge.type == ChallengeType.INTRO) return false
    if (challenge.type == ChallengeType.MATCH_PAIRS || challenge.type == ChallengeType.LISTEN) return true
    val q = challenge.question.lowercase()
    if ("which kana" in q || "which kanji" in q || "in katakana" in q || "in hiragana" in q || "match each kana" in q) {
        return true
    }
    // Pure kana multiple-choice (no kanji) should show just kana, not romaji underneath.
    // Romaji beside kana answers the question, so graded kana options hide it unless the
    // learner opts in with the per-question reading hint.
    val anyPureKana = options.any { opt ->
        com.openlingo.app.ui.components.FuriganaParser.containsJapanese(opt.text) &&
            !com.openlingo.app.ui.components.FuriganaParser.containsKanji(opt.text)
    }
    if (anyPureKana) return true
    return options.any { opt ->
        val r = opt.romaji?.trim()?.lowercase().orEmpty()
        r.isNotEmpty() && (
            "'$r'" in q ||
                "\"$r\"" in q ||
                Regex("\\b${Regex.escape(r)}\\b").containsMatchIn(q)
            )
    }
}


