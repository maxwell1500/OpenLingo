package com.openlingo.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.WindowInsets
import androidx.core.view.WindowCompat
import com.openlingo.app.ui.theme.OpenLingoTheme
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.openlingo.app.ui.DictionarySheet
import com.openlingo.app.ui.StructureDrillScreen
import com.openlingo.app.ui.ActiveScreen
import com.openlingo.app.ui.MainTab
import com.openlingo.app.ui.MainViewModel
import com.openlingo.app.ui.screens.LessonMapScreen
import com.openlingo.app.ui.screens.UnitVocabularyScreen
import com.openlingo.app.ui.screens.ExerciseScreen
import com.openlingo.app.ui.screens.LessonCompleteScreen
import com.openlingo.app.ui.screens.CheckpointScreen
import com.openlingo.app.ui.screens.SettingsScreen
import com.openlingo.app.ui.screens.SpeakingPracticeScreen
import com.openlingo.app.ui.screens.WritingPracticeScreen
import com.openlingo.app.ui.screens.ListeningPracticeScreen
import com.openlingo.app.ui.screens.DialoguePracticeScreen
import com.openlingo.app.ui.screens.SkillCheckScreen
import com.openlingo.app.ui.screens.LevelSkillCheckScreen
import com.openlingo.app.ui.screens.OnboardingPager
import com.openlingo.app.ui.screens.OpenLingoBottomNavigationBar
import com.openlingo.app.ui.screens.OpenLingoTopAppBar
import com.openlingo.app.widget.OpenLingoWidgetProvider

/**
 * True when [action] came from a tap on the home-screen widget. Lives at file level
 * (not inside the activity) so a plain JVM test can pin the routing contract without
 * standing up an Activity.
 */
fun isPracticeLaunch(action: String?): Boolean =
    action == OpenLingoWidgetProvider.ACTION_OPEN_PRACTICE

class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = true
            isAppearanceLightNavigationBars = true
        }
        // A tap on the widget carries ACTION_OPEN_PRACTICE; consume it once here and again
        // in onNewIntent below, so config changes or repeated warm taps don't re-fire.
        val openPracticeFromWidget = isPracticeLaunch(intent?.action)
        intent?.setAction(null)
        setContent {
            val viewModel: MainViewModel = viewModel()
            androidx.compose.runtime.LaunchedEffect(viewModel) {
                // One-shot resume after a process kill; safe on recreation (ticket self-clears).
                viewModel.resumePendingSession()
            }
            val userProgress by viewModel.userProgress.collectAsStateWithLifecycle()
            val courses by viewModel.courses.collectAsStateWithLifecycle()
            val unitsWithLessons by viewModel.unitsWithLessons.collectAsStateWithLifecycle()
            val unitRuleTexts by viewModel.unitRuleTexts.collectAsStateWithLifecycle()
            val activeScreen by viewModel.activeScreen.collectAsStateWithLifecycle()
            val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
            val masteredCharacters by viewModel.masteredCharacters.collectAsStateWithLifecycle()
            val characterTraceCounts by viewModel.characterTraceCounts.collectAsStateWithLifecycle()
            val characterMasteryMap by viewModel.characterMasteryMap.collectAsStateWithLifecycle()
            val mistakes by viewModel.mistakes.collectAsStateWithLifecycle()
            val completedLessonCount by viewModel.completedLessonCount.collectAsStateWithLifecycle()
            val courseCompletedChallengeCount by viewModel.courseCompletedChallengeCount.collectAsStateWithLifecycle()
            val dailyQuest by viewModel.dailyQuest.collectAsStateWithLifecycle()
            val completedLessonIds by viewModel.completedLessonIds.collectAsStateWithLifecycle()
            val courseComplete by viewModel.courseComplete.collectAsStateWithLifecycle()
            val allVocab by viewModel.allVocab.collectAsStateWithLifecycle()
            val dueVocabCount by viewModel.dueVocabCount.collectAsStateWithLifecycle()
            val dueVocab by viewModel.dueVocab.collectAsStateWithLifecycle()
            val unitVocabulary by viewModel.unitVocabulary.collectAsStateWithLifecycle()
            val unlockedWords by viewModel.unlockedWords.collectAsStateWithLifecycle()
            val unitVocabCounts by viewModel.unitVocabCounts.collectAsStateWithLifecycle()
            val grammarDrills by viewModel.grammarDrills.collectAsStateWithLifecycle()
            val unitDrillCounts by viewModel.unitDrillCounts.collectAsStateWithLifecycle()
            val typeStats by viewModel.exerciseTypeStats.collectAsStateWithLifecycle()
            val dictionary by viewModel.dictionary.collectAsStateWithLifecycle()
            val placementError by viewModel.placementError.collectAsStateWithLifecycle()
            val checkpointStars by viewModel.checkpointStars.collectAsStateWithLifecycle()
            val skillCheckScore by viewModel.skillCheckScore.collectAsStateWithLifecycle()
            val skillBandScores by viewModel.skillBandScores.collectAsStateWithLifecycle()
            LaunchedEffect(openPracticeFromWidget) {
                if (openPracticeFromWidget) viewModel.selectTab(MainTab.Practice)
            }
            // WI-11: which definition sheet is open, if any. Held here rather
            // than in ActiveScreen because a lookup is an overlay on whatever
            // the learner is already doing, not a place they navigated to.
            var lookupEntry by remember { mutableStateOf<com.openlingo.app.dictionary.DictionaryEntry?>(null) }
            var showExitConfirm by remember { mutableStateOf(false) }
            LaunchedEffect(activeScreen) {
                if (activeScreen !is ActiveScreen.Exercise) showExitConfirm = false
            }
            val showRomaji = userProgress?.showRomaji ?: true
            val isJapanese = (userProgress?.activeCourseId ?: 1) == 2

            val themeAccent = remember(userProgress?.themeAccent) {
                com.openlingo.app.ui.theme.ThemeAccent.fromName(userProgress?.themeAccent)
            }
            val useDarkTheme = when (com.openlingo.app.ui.theme.ThemeMode.fromName(userProgress?.themeMode)) {
                com.openlingo.app.ui.theme.ThemeMode.LIGHT -> false
                com.openlingo.app.ui.theme.ThemeMode.DARK -> true
                else -> isSystemInDarkTheme()
            }
            OpenLingoTheme(accent = themeAccent, darkTheme = useDarkTheme) {
                SideEffect {
                    WindowCompat.getInsetsController(window, window.decorView).apply {
                        isAppearanceLightStatusBars = !useDarkTheme
                        isAppearanceLightNavigationBars = !useDarkTheme
                    }
                }
                val context = LocalContext.current
                LaunchedEffect(placementError) {
                    placementError?.let { message ->
                        android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_SHORT).show()
                        viewModel.clearPlacementError()
                    }
                }
                // The visible ← buttons cover taps; this covers the hardware
                // gesture and the system navigation bar. Secondary tabs return
                // to Learn before letting Back exit the app, and in-progress
                // lessons/checkpoints/placement runs prompt before discarding.
                BackHandler(enabled = activeScreen !is ActiveScreen.LessonMap || currentTab !is MainTab.Learn) {
                    when (activeScreen) {
                        is ActiveScreen.LessonMap -> {
                            if (currentTab !is MainTab.Learn) viewModel.selectTab(MainTab.Learn)
                        }
                        is ActiveScreen.Exercise -> showExitConfirm = true
                        is ActiveScreen.CharacterDrawing -> viewModel.exitCharacterDrawing()
                        is ActiveScreen.LessonComplete -> viewModel.exitExercise()
                        is ActiveScreen.CheckpointResult -> viewModel.closeCheckpointResult()
                        is ActiveScreen.UnitVocabulary -> viewModel.closeUnitVocabulary()
                        is ActiveScreen.GrammarDrills -> viewModel.closeGrammarDrills()
                        is ActiveScreen.Settings -> viewModel.closeSettings()
                        is ActiveScreen.SpeakingPractice -> viewModel.closeSpeakingPractice()
                        is ActiveScreen.WritingPractice -> viewModel.closeWritingPractice()
                        is ActiveScreen.ListeningPractice -> viewModel.closeListeningPractice()
                        is ActiveScreen.DialoguePractice -> viewModel.closeDialoguePractice()
                        is ActiveScreen.SkillCheck -> viewModel.closeSkillCheck()
                        is ActiveScreen.LevelSkillCheck -> viewModel.closeLevelSkillCheck()
                    }
                }
                if (showExitConfirm && activeScreen is ActiveScreen.Exercise) {
                    val isAssessment = (activeScreen as ActiveScreen.Exercise).isAssessment
                    AlertDialog(
                        onDismissRequest = { showExitConfirm = false },
                        title = { Text("Exit session?") },
                        text = {
                            Text(
                                if (isAssessment) {
                                    "Your progress in this assessment will be discarded."
                                } else {
                                    "Your progress in this lesson will be discarded."
                                },
                            )
                        },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    showExitConfirm = false
                                    viewModel.exitExercise()
                                },
                            ) {
                                Text("Exit")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showExitConfirm = false }) {
                                Text("Keep going")
                            }
                        },
                    )
                }
                val isLoadingProfile = activeScreen is ActiveScreen.LessonMap && userProgress == null
                val showOnboarding = activeScreen is ActiveScreen.LessonMap && userProgress?.onboardingSeen == false
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    topBar = {
                        if (activeScreen is ActiveScreen.LessonMap && !showOnboarding && !isLoadingProfile) {
                            OpenLingoTopAppBar(
                                courses = courses,
                                userProgress = userProgress,
                                onSelectCourse = viewModel::switchCourse,
                                onStartMistakePractice = viewModel::startMistakePractice,
                                onOpenSettings = viewModel::openSettings,
                            )
                        }
                    },
                    bottomBar = {
                        if (activeScreen is ActiveScreen.LessonMap && !showOnboarding && !isLoadingProfile) {
                            OpenLingoBottomNavigationBar(
                                currentTab = currentTab,
                                isJapanese = isJapanese,
                                onSelectTab = viewModel::selectTab,
                            )
                        }
                    },
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    ) {
                        when (val screen = activeScreen) {
                            is ActiveScreen.LessonMap -> {
                                if (userProgress == null) {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = androidx.compose.ui.Alignment.Center,
                                    ) {
                                        androidx.compose.material3.CircularProgressIndicator()
                                    }
                                } else if (showOnboarding) {
                                    OnboardingPager(
                                        activeCourseId = userProgress?.activeCourseId ?: 1,
                                        onSelectCourse = viewModel::switchCourse,
                                        onDone = viewModel::completeOnboarding,
                                        onTakePlacement = viewModel::startPlacementTest,
                                    )
                                } else {
                                when (currentTab) {
                                    is MainTab.Learn -> {
                                        Crossfade(
                                            targetState = userProgress?.activeCourseId ?: 1,
                                            label = "CourseCrossfade",
                                        ) { activeCourseId ->
                                            val matchesCourse = unitsWithLessons.isEmpty() ||
                                                unitsWithLessons.firstOrNull()?.unit?.courseId == activeCourseId
                                            if (matchesCourse) {
                                                LessonMapScreen(
                                                    unitVocabCounts = unitVocabCounts,
                                                    onOpenUnitVocabulary = viewModel::openUnitVocabulary,
                                                    unitDrillCounts = unitDrillCounts,
                                                    onOpenDrills = viewModel::openGrammarDrills,
                                                    unitRuleTexts = unitRuleTexts,
                                                    unitsWithLessons = unitsWithLessons,
                                                    completedLessonIds = completedLessonIds.orEmpty(),
                                                    progressLoaded = completedLessonIds != null,
                                                    onStartLesson = viewModel::startLesson,
                                                    quest = dailyQuest,
                                                    brokenStreak = userProgress?.brokenStreak ?: 0,
                                                    courseId = activeCourseId,
                                                    onStartCheckpoint = viewModel::startCheckpoint,
                                                    checkpointStars = checkpointStars,
                                                    onResetCheckpointStar = viewModel::resetCheckpointScore,
                                                )
                                            } else {
                                                Box(modifier = Modifier.fillMaxSize())
                                            }
                                        }
                                    }
                                    is MainTab.Characters -> {
                                        com.openlingo.app.ui.screens.CharactersTabScreen(
                                            onSelectCharacter = viewModel::startCharacterDrawing,
                                            onStartMemoryRun = viewModel::startMemoryRun,
                                            mastered = masteredCharacters,
                                            traceCounts = characterTraceCounts,
                                            masteryMap = characterMasteryMap,
                                        )
                                    }
                                    is MainTab.Practice -> {
                                        com.openlingo.app.ui.screens.PracticeTabScreen(
                                            onPlayVoice = { src, fallback ->
                                                viewModel.playVoice(src, fallbackText = fallback)
                                            },
                                            onStartPractice = {
                                                if (mistakes.isNotEmpty()) {
                                                    viewModel.startMistakePractice()
                                                } else {
                                                    val cid = userProgress?.activeCourseId ?: 1
                                                    val firstLesson = when (cid) {
                                                        2 -> 200
                                                        3 -> 1_000_100
                                                        else -> 100
                                                    }
                                                    viewModel.startLesson(firstLesson)
                                                }
                                            },
                                            mistakes = mistakes,
                                            onClearAllMistakes = viewModel::clearAllMistakes,
                                            courseComplete = courseComplete,
                                            vocabList = dueVocab.ifEmpty { allVocab },
                                            allVocabList = allVocab,
                                            dueVocabCount = dueVocabCount,
                                            onReviewVocab = viewModel::reviewVocab,
                                            unlockedWords = unlockedWords,
                                            dictionary = dictionary,
                                            onStartSpeakingPractice = viewModel::openSpeakingPractice,
                                            onStartWritingPractice = viewModel::openWritingPractice,
                                            onStartListeningPractice = viewModel::openListeningPractice,
                                            onStartDialoguePractice = viewModel::openDialoguePractice,
                                            onStartSkillCheck = viewModel::openSkillCheck,
                                            skillCheckScore = skillCheckScore,
                                            checkpointStars = checkpointStars,
                                            skillBandScores = skillBandScores,
                                            courseId = userProgress?.activeCourseId ?: 1,
                                            onStartLevelSkillCheck = viewModel::openLevelSkillCheck,
                                            showRomaji = showRomaji,
                                            onToggleRomaji = viewModel::toggleRomaji,
                                        )
                                    }
                                    is MainTab.Profile -> {
                                        val accuracy = com.openlingo.app.ui.overallAccuracyPercent(typeStats)
                                        val courseName = courses.firstOrNull {
                                            it.id == (userProgress?.activeCourseId ?: 1)
                                        }?.title ?: "Castilian Spanish (Spain)"
                                        com.openlingo.app.ui.screens.ProfileTabScreen(
                                            userName = userProgress?.userName ?: "Guest",
                                            courseName = courseName,
                                            points = userProgress?.points ?: 0,
                                            streak = userProgress?.streak ?: 0,
                                            completedLessons = completedLessonCount,
                                            isJapanese = isJapanese,
                                            kanaCount = masteredCharacters.size,
                                            accuracyPercent = accuracy,
                                            achievements = com.openlingo.app.ui.evaluateAchievements(
                                                points = userProgress?.points ?: 0,
                                                streak = userProgress?.streak ?: 0,
                                                kanaCount = masteredCharacters.size,
                                                completedChallenges = courseCompletedChallengeCount,
                                                completedLessons = completedLessonCount,
                                                isJapanese = isJapanese,
                                            ),
                                            typeStats = typeStats,
                                        )
                                    }
                                }
                                }
                            }
                            is ActiveScreen.CharacterDrawing -> {
                                com.openlingo.app.ui.screens.CharacterDrawingScreen(
                                    character = screen.character,
                                    completedStrokes = screen.completedStrokes,
                                    isCompleted = screen.isCompleted,
                                    completedReps = screen.completedReps,
                                    requiredReps = screen.requiredReps,
                                    forceMemoryMode = screen.forceMemoryMode,
                                    peekGuide = screen.peekGuide,
                                    queueIndex = screen.queueIndex,
                                    queueTotal = screen.queueTotal,
                                    onStrokeCompleted = viewModel::onStrokeCompleted,
                                    onPlayVoice = viewModel::playCharacterVoice,
                                    onPeekGuide = viewModel::peekCharacterGuide,
                                    onTraceAgain = viewModel::traceCharacterAgain,
                                    onNextCharacter = viewModel::advanceCharacterOrFinish,
                                    onReset = viewModel::resetCharacterDrawing,
                                    onExit = viewModel::exitCharacterDrawing,
                                )
                            }
                            is ActiveScreen.Exercise -> {
                                ExerciseScreen(
                                    exercise = screen,
                                    dictionary = dictionary,
                                    onLookup = { entry -> lookupEntry = entry },
                                    showRomaji = showRomaji,
                                    onToggleRomaji = viewModel::toggleRomaji,
                                    isJapanese = isJapanese,
                                    onSelectOption = viewModel::selectOption,
                                    onSelectWordTile = viewModel::selectWordTile,
                                    onRemoveWordTile = viewModel::removeWordTile,
                                    onPlayVoice = { src, speed, fallback -> viewModel.playVoice(src, speed, fallback) },
                                    onSkipListening = viewModel::skipListeningChallenge,
                                    onTypedAnswerChange = viewModel::updateTypedAnswer,
                                    onSelectPairTile = viewModel::selectPairTile,
                                    onCheckAnswer = viewModel::checkAnswer,
                                    onNextChallenge = viewModel::nextChallengeOrFinish,
                                    onExit = { showExitConfirm = true },
                                    courseId = userProgress?.activeCourseId ?: 1,
                                )
                            }
                            is ActiveScreen.LessonComplete -> {
                                val allLessons = unitsWithLessons
                                    .sortedBy { it.unit.orderIndex }
                                    .flatMap { it.lessons.sortedBy { l -> l.orderIndex } }
                                val nextLessonId = com.openlingo.app.ui.screens.nextIncompleteLessonId(
                                    allLessons,
                                    completedLessonIds.orEmpty() + screen.lessonId,
                                )
                                LessonCompleteScreen(
                                    pointsGained = screen.pointsGained,
                                    perfectBonus = screen.perfectBonus,
                                    onContinue = viewModel::exitExercise,
                                    onNextLesson = nextLessonId?.let { id -> { viewModel.startLesson(id) } },
                                )
                            }
                            is ActiveScreen.CheckpointResult -> {
                                CheckpointScreen(
                                    level = screen.level,
                                    correct = screen.correct,
                                    total = screen.total,
                                    passed = screen.passed,
                                    tierLabel = screen.tierLabel,
                                    onDone = viewModel::closeCheckpointResult,
                                )
                            }
                            is ActiveScreen.UnitVocabulary -> {
                                UnitVocabularyScreen(
                                    unit = unitsWithLessons.firstOrNull { it.unit.id == screen.unitId }?.unit,
                                    words = unitVocabulary,
                                    dictionary = dictionary,
                                    onLookup = { entry -> lookupEntry = entry },
                                    onPlayVoice = { src, fallback ->
                                        viewModel.playVoice(src, fallbackText = fallback)
                                    },
                                    onBack = viewModel::closeUnitVocabulary,
                                    showRomaji = showRomaji,
                                    onToggleRomaji = viewModel::toggleRomaji,
                                    isJapanese = isJapanese,
                                )
                            }
                            is ActiveScreen.GrammarDrills -> {
                                StructureDrillScreen(
                                    unitTitle = unitsWithLessons
                                        .firstOrNull { it.unit.id == screen.unitId }?.unit?.title
                                        ?: "Conjugation Drills",
                                    paradigms = grammarDrills,
                                    onPlayVoice = { src, fallback ->
                                        viewModel.playVoice(src, fallbackText = fallback)
                                    },
                                    onBack = viewModel::closeGrammarDrills,
                                    hapticsEnabled = userProgress?.hapticsEnabled != false,
                                )
                            }
                            is ActiveScreen.SpeakingPractice -> {
                                val speakingPrompts = remember(unlockedWords, dictionary) {
                                    com.openlingo.app.ui.SpeakingPractice.prompts(
                                        unlockedWords,
                                        dictionary,
                                    )
                                }
                                SpeakingPracticeScreen(
                                    prompts = speakingPrompts,
                                    onPlayVoice = { src, fallback ->
                                        viewModel.playVoice(src, fallbackText = fallback)
                                    },
                                    onStopVoice = viewModel::stopVoice,
                                    onBack = viewModel::closeSpeakingPractice,
                                )
                            }
                            is ActiveScreen.LevelSkillCheck -> {
                                val activeCourseId = userProgress?.activeCourseId ?: 1
                                val currentBand = com.openlingo.app.ui.LevelSkillCheck.currentBand(
                                    activeCourseId,
                                    checkpointStars,
                                )
                                val checksByBand = remember(activeCourseId, unlockedWords, dictionary) {
                                    com.openlingo.app.domain.LevelStars.levelsForCourse(activeCourseId).map { band ->
                                        com.openlingo.app.ui.LevelSkillCheck.build(
                                            unlockedWords,
                                            dictionary,
                                            activeCourseId,
                                            band,
                                        )
                                    }
                                }
                                LevelSkillCheckScreen(
                                    check = checksByBand.firstOrNull { it.band == currentBand }
                                        ?: checksByBand.first(),
                                    checksByBand = checksByBand,
                                    onPlayVoice = { src, fallback ->
                                        viewModel.playVoice(src, fallbackText = fallback)
                                    },
                                    onBack = viewModel::closeLevelSkillCheck,
                                    onSaveSection = viewModel::saveSkillSection,
                                    onSaveMock = viewModel::saveMockScore,
                                )
                            }
                            is ActiveScreen.SkillCheck -> {
                                val skillCheckQuestions = remember(unlockedWords, dictionary) {
                                    com.openlingo.app.ui.SkillCheck.build(
                                        unlockedWords,
                                        dictionary,
                                    )
                                }
                                SkillCheckScreen(
                                    questions = skillCheckQuestions,
                                    onPlayVoice = { src, fallback ->
                                        viewModel.playVoice(src, fallbackText = fallback)
                                    },
                                    onBack = viewModel::closeSkillCheck,
                                    lastScore = skillCheckScore,
                                    onFinish = viewModel::saveSkillCheckResult,
                                )
                            }
                            is ActiveScreen.DialoguePractice -> {
                                val activeCourseId = userProgress?.activeCourseId ?: 1
                                val dialogues = remember(activeCourseId) {
                                    com.openlingo.app.ui.DialogueCatalog.forCourse(activeCourseId)
                                }
                                DialoguePracticeScreen(
                                    dialogues = dialogues,
                                    onPlayVoice = { src, fallback ->
                                        viewModel.playVoice(src, fallbackText = fallback)
                                    },
                                    onBack = viewModel::closeDialoguePractice,
                                )
                            }
                            is ActiveScreen.ListeningPractice -> {
                                val listeningPrompts = remember(unlockedWords, dictionary) {
                                    com.openlingo.app.ui.ListeningPractice.prompts(
                                        unlockedWords,
                                        dictionary,
                                    )
                                }
                                ListeningPracticeScreen(
                                    prompts = listeningPrompts,
                                    onPlayVoice = { src, fallback ->
                                        viewModel.playVoice(src, fallbackText = fallback)
                                    },
                                    onBack = viewModel::closeListeningPractice,
                                )
                            }
                            is ActiveScreen.WritingPractice -> {
                                val writingPrompts = remember(unlockedWords, dictionary) {
                                    com.openlingo.app.ui.WritingPractice.prompts(
                                        unlockedWords,
                                        dictionary,
                                    )
                                }
                                WritingPracticeScreen(
                                    prompts = writingPrompts,
                                    onPlayVoice = { src, fallback ->
                                        viewModel.playVoice(src, fallbackText = fallback)
                                    },
                                    onBack = viewModel::closeWritingPractice,
                                )
                            }
                            is ActiveScreen.Settings -> {
                                SettingsScreen(
                                    userProgress = userProgress,
                                    onToggleSound = viewModel::setSoundEnabled,
                                    onToggleHaptics = viewModel::setHapticsEnabled,
                                    onToggleRomaji = { viewModel.toggleRomaji() },
                                    onSelectThemeAccent = viewModel::setThemeAccent,
                                    onSelectThemeMode = viewModel::setThemeMode,
                                    onSelectDailyQuestGoal = viewModel::setDailyQuestGoal,
                                    onResetProgress = viewModel::resetAllProgress,
                                    onExportBackup = viewModel::exportBackup,
                                    onImportBackup = viewModel::importBackup,
                                    onBack = viewModel::closeSettings,
                                )
                            }
                        }

                        // WI-11: one definition sheet, reachable from every
                        // surface, and a study surface only — opening it writes
                        // nothing.
                        lookupEntry?.let { entry ->
                            DictionarySheet(
                                entry = entry,
                                onPlayVoice = { src -> viewModel.playVoice(src, fallbackText = entry.term) },
                                onDismiss = { lookupEntry = null },
                            )
                        }
                    }
                }
            }
        }
    }
    /**
     * With standard launch mode, a tap on the widget while the app is backgrounded is
     * delivered here rather than through [onCreate]. Without forwarding it, every tap
     * after the first would be silently dropped.
     */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent) // keep getIntent() fresh for later recreation paths
        if (isPracticeLaunch(intent.action)) {
            intent.action = null // consume once, same as onCreate does
            mainViewModel.selectTab(MainTab.Practice)
        }
    }

    override fun onResume() {
        super.onResume()
        com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(this)
    }

    override fun onStop() {
        super.onStop()
        mainViewModel.stopVoice()
    }
}
