package com.openlingo.app.ui
import com.openlingo.app.domain.LevelStars

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.openlingo.app.data.ResumeSessionStore
import com.openlingo.app.OpenLingoApplication
import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.data.local.entities.UserProgressEntity
import com.openlingo.app.data.local.entities.UnitWithLessons
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.data.repository.AnswerResult
import com.openlingo.app.data.repository.ChallengeWithOptions
import com.openlingo.app.data.repository.DailyQuest
import com.openlingo.app.data.repository.LocalProgressRepository
import com.openlingo.app.grammar.AnswerGrader
import com.openlingo.app.grammar.ErrorHint
import com.openlingo.app.grammar.drills.StructureDrill
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface MainTab {
    data object Learn : MainTab
    data object Characters : MainTab
    data object Practice : MainTab
    data object Profile : MainTab
}

sealed interface ActiveScreen {
    data object LessonMap : ActiveScreen
    data class Exercise(
        val lessonId: Int,
        val challengeIndex: Int,
        val totalChallenges: Int,
        val currentChallenge: ChallengeWithOptions,
        val selectedOptionId: Int? = null,
        val selectedWordTileIds: List<Int> = emptyList(),
        val selectedPairFirstId: Int? = null,
        val matchedPairIds: Set<Int> = emptySet(),
        /** One wrong pair is enough to book the miss; later fumbles only clear the selection. */
        val pairMissCharged: Boolean = false,
        val pairMissHint: String? = null,
        val feedback: FeedbackState? = null,
        /** Free text typed by the learner on a FILL_BLANK challenge. */
        val typedAnswer: String = "",
    ) : ActiveScreen
    data class CharacterDrawing(
        val character: com.openlingo.app.data.local.character.JapaneseCharacter,
        val completedStrokes: Int = 0,
        val isCompleted: Boolean = false,
    ) : ActiveScreen
    data class LessonComplete(val lessonId: Int, val pointsGained: Int, val perfectBonus: Int = 0) : ActiveScreen
    /** WI-12: the browse-and-listen vocabulary list for one unit. */
    data class UnitVocabulary(val unitId: Int) : ActiveScreen
    /**
     * The generated conjugation drill for one unit. A study surface, not a lesson: it
     * is opened from the unit header beside the vocabulary list and closed back to the
     * lesson map the same way.
     */
    data class GrammarDrills(val unitId: Int) : ActiveScreen
    data object SpeakingPractice : ActiveScreen
    data object WritingPractice : ActiveScreen
    data object ListeningPractice : ActiveScreen
    data object DialoguePractice : ActiveScreen
    data object SkillCheck : ActiveScreen
    data object LevelSkillCheck : ActiveScreen
    data class CheckpointResult(
        val level: String,
        val correct: Int,
        val total: Int,
        /**
         * Whether the run cleared the bar the unlock uses: 80/50 for a placement
         * ([placementOutcome]), 70% for a level checkpoint. The screen reads this
         * instead of re-deriving a threshold, so it cannot disagree with the unlock.
         */
        val passed: Boolean,
        /**
         * The tier a placement run earned, named the way the unlock grants it
         * ("A2", "mid-A1", "A1", "N4", "mid-N5", "N5"). Null for a level
         * checkpoint, which grants no tier.
         */
        val tierLabel: String? = null,
    ) : ActiveScreen
    data object Settings : ActiveScreen
}

/** A placement run's earned tier: the label the result screen shows and the units the unlock completes. */
internal data class PlacementOutcome(val label: String, val units: List<Int>) {
    /** True when the score earned a tier at all (50% or better). */
    val passed: Boolean get() = units.isNotEmpty()
}

sealed interface FeedbackState {
    data class Correct(val pointsGained: Int, val combo: Int = 0, val streakRepaired: Boolean = false) : FeedbackState
    /**
     * [ruleText] is carried for challenges that teach a rule (FILL_BLANK above
     * all): the learner sees *why* the answer was wrong at the moment they got
     * it wrong, not after a re-read of the unit.
     *
     * [hint] (WI-09) is the error-specific half of that, derived from the
     * option the learner actually picked: which rule *their* answer broke, not
     * just which rule the challenge teaches. Null when the picked option
     * carries no errorTag, in which case [ruleText] alone explains the miss.
     */
    data class Incorrect(
        val correctAnswer: String,
        val ruleText: String? = null,
        val hint: String? = null,
    ) : FeedbackState
    /** An ungraded INTRO card: CONTINUE with no success banner or XP count. */
    data object Intro : FeedbackState
}


@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModel(application: Application) : AndroidViewModel(application) {

    private companion object {
        const val MAX_CHECKPOINT_CHALLENGES = 30
        /** A level checkpoint's own pass mark; it grants no tier. */
        const val CHECKPOINT_PASS_PERCENT = 70
    }

    private val repository = (application as OpenLingoApplication).repository
    private val audioPlayer = (application as OpenLingoApplication).audioPlayer

    /** One-shot ticket letting a killed process reopen the lesson/checkpoint it died in. */
    private val resumeStore = ResumeSessionStore(application)
    private var resumeChecked = false


    val userProgress: StateFlow<UserProgressEntity?> = repository.getUserProgress()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val courses: StateFlow<List<CourseEntity>> = repository.getAllCourses()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val unitsWithLessons: StateFlow<List<UnitWithLessons>> = userProgress
        .flatMapLatest { progress ->
            val courseId = progress?.activeCourseId ?: 1
            repository.getUnitsWithLessonsForCourse(courseId)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /**
     * The active course's lesson-path challenges, loaded once and shared by every
     * derivation below (rule texts, drill counts, unit vocabulary, unlocked words).
     */
    private val courseChallenges: StateFlow<List<ChallengeWithOptions>> = unitsWithLessons
        .flatMapLatest { units ->
            flow {
                emit(
                    if (units.isEmpty()) emptyList()
                    else repository.getChallengesForUnits(units.map { it.unit.id })
                )
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /**
     * Rule text per unit id, derived from the unit's challenges (WI-01b) rather
     * than stored on `units`, so a header and its lessons can never disagree
     * about what they teach. Reuses the lesson-path challenge query, which
     * already excludes held-out checkpoint items — a rule the learner has not
     * been taught must not advertise itself on the unit header.
     */
    val unitRuleTexts: StateFlow<Map<Int, List<String>>> =
        combine(unitsWithLessons, courseChallenges) { units, challenges ->
            val unitIdByLesson = units.flatMap { u -> u.lessons.map { it.id to u.unit.id } }.toMap()
            val rules = LinkedHashMap<Int, MutableList<String>>()
            challenges.forEach { withOptions ->
                val unitId = unitIdByLesson[withOptions.challenge.lessonId] ?: return@forEach
                val rule = withOptions.challenge.ruleText?.trim().orEmpty()
                if (rule.isNotEmpty()) {
                    rules.getOrPut(unitId) { mutableListOf() }.let { if (rule !in it) it.add(rule) }
                }
            }
            rules.mapValues { (_, value) -> value.toList() }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())
    val completedChallengeIds: StateFlow<List<Int>> = repository.getCompletedChallengeIds()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val completedLessonIds: StateFlow<Set<Int>> = repository.getCompletedLessonIds()
        .map { it.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val courseComplete: StateFlow<Boolean> = combine(
        unitsWithLessons,
        completedLessonIds,
    ) { units, completed ->
        val allLessonIds = units.flatMap { it.lessons.map { l -> l.id } }
        allLessonIds.isNotEmpty() && allLessonIds.all { completed.contains(it) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)


    private val _activeScreen = MutableStateFlow<ActiveScreen>(ActiveScreen.LessonMap)
    val activeScreen: StateFlow<ActiveScreen> = _activeScreen.asStateFlow()

    /**
     * The in-flight session start, if any. Starting a session (or leaving one)
     * cancels the previous start: the launches load on IO and finish in arbitrary
     * order, so without this a slow checkpoint load overwrote the lesson the
     * learner had already opened — screen, challenge list and session flags.
     */
    private var sessionStartJob: Job? = null

    private val _currentTab = MutableStateFlow<MainTab>(MainTab.Learn)
    val currentTab: StateFlow<MainTab> = _currentTab.asStateFlow()
    private val _completedLessonCount = MutableStateFlow(0)
    val completedLessonCount: StateFlow<Int> = _completedLessonCount.asStateFlow()

    /**
     * Set when a placement run cannot start (no profile yet, or no challenges to
     * draw). The UI shows it and calls [clearPlacementError]; the session flags are
     * never flipped for a start that failed.
     */
    private val _placementError = MutableStateFlow<String?>(null)
    val placementError: StateFlow<String?> = _placementError.asStateFlow()

    fun clearPlacementError() {
        _placementError.value = null
    }

    /** Refreshes Profile aggregates (lesson completions) from local tables. */
    fun refreshProfileStats() {
        viewModelScope.launch {
            _completedLessonCount.value = repository.getCompletedLessonCount()
        }
    }

    val masteredCharacters: StateFlow<Set<String>> = repository.getCharacterMastery()
        .map { list -> list.map { it.character }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    /**
     * The active course's review queue, scoped the same way the lesson path is
     * (see [unitsWithLessons]): switching course switches which misses show.
     */
    val mistakes: StateFlow<List<com.openlingo.app.data.local.entities.MistakeEntry>> = userProgress
        .flatMapLatest { progress ->
            repository.getMistakes(progress?.activeCourseId ?: 1)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val exerciseTypeStats: StateFlow<List<com.openlingo.app.data.local.entities.ExerciseTypeStatsEntity>> =
        repository.getExerciseTypeStats()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val courseLanguage: StateFlow<String> = userProgress
        .map { progress -> if (progress?.activeCourseId == 2) "ja" else "es" }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "es")

    private val dueCards: StateFlow<List<com.openlingo.app.data.local.entities.VocabScheduleEntity>> =
        courseLanguage
            .flatMapLatest { language -> repository.getDueVocab(language) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val allCards: StateFlow<List<com.openlingo.app.data.local.entities.VocabScheduleEntity>> =
        courseLanguage
            .flatMapLatest { language -> repository.getAllVocab(language) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())


    /**
     * WI-11: the offline dictionary, built once from the tables already on the
     * device. Empty until it loads, and an empty dictionary declines every
     * lookup, so a sheet can never open on a half-built index.
     */
    val dictionary: StateFlow<com.openlingo.app.dictionary.Dictionary> = flow {
        emit(repository.loadDictionary())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), com.openlingo.app.dictionary.Dictionary.EMPTY)

    /** The headwords each unit teaches, keyed by unit id. */
    private val wordsByUnit: StateFlow<Map<Int, List<UnitWord>>> =
        combine(unitsWithLessons, courseChallenges) { units, challenges ->
            UnitVocabularyIndex.wordsByUnit(challenges, units)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    private val openUnitId: StateFlow<Int?> = _activeScreen
        .map { (it as? ActiveScreen.UnitVocabulary)?.unitId }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    private val openDrillUnitId: StateFlow<Int?> = _activeScreen
        .map { (it as? ActiveScreen.GrammarDrills)?.unitId }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    /**
     * The conjugation paradigms the open unit's lessons generate.
     *
     * Read from the lesson-path query, so held-out checkpoint items are excluded twice
     * over: the query filters them and [StructureDrill] refuses them again. Nothing here
     * is written back — a drill is study, not a lesson, so it records no progress, no
     * mistake and no exercise-type statistic.
     */
    val grammarDrills: StateFlow<List<com.openlingo.app.grammar.drills.Paradigm>> =
        combine(openDrillUnitId, unitsWithLessons, courseChallenges) { unitId, units, challenges ->
            if (unitId == null) {
                emptyList()
            } else {
                val lessonIds = units.firstOrNull { it.unit.id == unitId }
                    ?.lessons?.map { it.id }?.toSet().orEmpty()
                StructureDrill.paradigms(challenges.filter { it.challenge.lessonId in lessonIds })
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /**
     * Words the open unit teaches. See [UnitVocabularyIndex] for why the unit grouping
     * is derived from the corpus rather than stored, and why the FSRS review schedule
     * does not gate it; a unit that teaches no indexable term shows the empty state.
     */
    val unitVocabulary: StateFlow<List<UnitWord>> =
        combine(openUnitId, wordsByUnit) { unitId, words ->
            if (unitId == null) emptyList() else words[unitId].orEmpty()
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** Word count per unit, for the unit header affordance. */
    val unitVocabCounts: StateFlow<Map<Int, Int>> =
        wordsByUnit
            .map { UnitVocabularyIndex.countsByUnit(it) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    /**
     * Words this learner has actually met, across the whole course.
     *
     * Drives the Practice tab's "words unlocked" count, which used to be a hardcoded
     * 14-row list rendered before the learner had done anything. A fresh install has
     * completed no challenge, so this is empty and the count is zero — the honest answer
     * — and it grows one distinct headword at a time as challenges are completed. See
     * [LearnerVocabulary]; reading progress to describe it writes nothing.
     */
    val unlockedWords: StateFlow<List<UnitWord>> =
        combine(unitsWithLessons, courseChallenges, completedChallengeIds) { units, challenges, completed ->
            LearnerVocabulary.wordsMet(units, challenges, completed.toSet())
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /**
     * The FSRS cards this learner has met, and the ones among them that are due.
     *
     * The schedule table ships fourteen authored cards with the app, so an
     * untouched install had six Spanish rows sitting due. Counting them made the
     * Practice tab read "6 cards due" directly above "0 words unlocked", and both
     * were being computed for the same learner. Narrowing the deck to the words
     * [unlockedWords] says the learner has met is what makes the two agree by
     * construction: the due count is a subset of the unlocked words, so a
     * learner who has answered nothing is owed nothing.
     *
     * The scheduler itself is untouched — the rows still carry their stability,
     * reps, lapses and due dates, and a met card is still scheduled exactly as
     * before. Nor does this touch what a unit lists: that is
     * [UnitVocabularyIndex], derived from the corpus and reading none of this.
     */
    val dueVocab: StateFlow<List<com.openlingo.app.data.local.entities.VocabScheduleEntity>> =
        combine(dueCards, unlockedWords) { cards, met -> LearnerReview.cardsMet(cards, met) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val dueVocabCount: StateFlow<Int> = dueVocab
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    /** The whole review deck for this learner, not the whole schedule table. */
    val allVocab: StateFlow<List<com.openlingo.app.data.local.entities.VocabScheduleEntity>> =
        combine(allCards, unlockedWords) { cards, met -> LearnerReview.cardsMet(cards, met) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /**
     * Drillable forms per unit, for the unit header chip. Derived the same way the drill
     * itself is — from the lesson-path challenges — so the number on the chip and the
     * table behind it cannot disagree. Units with nothing drillable are left out, so
     * a caller can tell "no drill" from "not loaded yet".
     *
     * Grouping happens **per unit, before** paradigms are built, because that is the
     * only order the two can agree in. `StructureDrill.paradigms` folds two rows for
     * the same form of the same focus into one, and that fold is correct for a table
     * — a form taught twice is one conjugation, not two. Run across every unit at
     * once, though, the fold also collapses a form that unit 9 and unit 10 each teach
     * under the same slug, and the survivor is attributed to whichever unit won, so
     * the other unit silently lost a row. The chip then read "5 forms" above a table
     * with six. Slicing per unit first makes this the same computation the screen
     * performs, and the counts agree by construction rather than by coincidence.
     */
    val unitDrillCounts: StateFlow<Map<Int, Int>> =
        combine(unitsWithLessons, courseChallenges) { units, challenges ->
            val unitIdByLesson = units.flatMap { u -> u.lessons.map { it.id to u.unit.id } }.toMap()
            challenges
                .filter { it.challenge.lessonId in unitIdByLesson }
                .groupBy { unitIdByLesson.getValue(it.challenge.lessonId) }
                .mapValues { (_, unitChallenges) ->
                    StructureDrill.paradigms(unitChallenges).sumOf { it.entries.size }
                }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    fun openUnitVocabulary(unitId: Int) {
        _activeScreen.value = ActiveScreen.UnitVocabulary(unitId)
    }

    fun closeUnitVocabulary() {
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openGrammarDrills(unitId: Int) {
        _activeScreen.value = ActiveScreen.GrammarDrills(unitId)
    }

    fun closeGrammarDrills() {
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openSpeakingPractice() {
        _activeScreen.value = ActiveScreen.SpeakingPractice
    }

    fun closeSpeakingPractice() {
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openWritingPractice() {
        _activeScreen.value = ActiveScreen.WritingPractice
    }

    fun closeWritingPractice() {
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openListeningPractice() {
        _activeScreen.value = ActiveScreen.ListeningPractice
    }

    fun closeListeningPractice() {
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openDialoguePractice() {
        _activeScreen.value = ActiveScreen.DialoguePractice
    }

    fun closeDialoguePractice() {
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openSkillCheck() {
        _activeScreen.value = ActiveScreen.SkillCheck
    }

    fun closeSkillCheck() {
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openLevelSkillCheck() {
        _activeScreen.value = ActiveScreen.LevelSkillCheck
    }

    fun closeLevelSkillCheck() {
        _activeScreen.value = ActiveScreen.LessonMap
    }

    /** Latest formal skills/mock scores for the active course, keyed like "B1:READING". */
    val skillBandScores: StateFlow<Map<String, com.openlingo.app.data.local.entities.CheckpointScoreEntity>> = userProgress
        .flatMapLatest { p -> repository.observeSkillBandScores(p?.userId ?: "guest_local", p?.activeCourseId ?: 1) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    fun saveSkillSection(band: String, section: String, correct: Int, total: Int) {
        val p = userProgress.value
        viewModelScope.launch {
            repository.saveSkillSectionScore(p?.userId ?: "guest_local", p?.activeCourseId ?: 1, band, section, correct, total)
        }
    }

    fun saveMockScore(band: String, correct: Int, total: Int) {
        val p = userProgress.value
        viewModelScope.launch {
            repository.saveSkillSectionScore(p?.userId ?: "guest_local", p?.activeCourseId ?: 1, band, "MOCK", correct, total)
        }
    }

    fun reviewVocab(item: com.openlingo.app.data.local.entities.VocabScheduleEntity, rating: Int) {
        viewModelScope.launch {
            repository.reviewVocab(item, rating)
        }
    }
    // Sound/haptics gates: user settings, defaulting to on for fresh installs.
    private fun soundOn(): Boolean = userProgress.value?.soundEnabled != false
    private fun hapticsOn(): Boolean = userProgress.value?.hapticsEnabled != false

    private fun ttsLanguage(): String = when (userProgress.value?.activeCourseId) {
        2 -> "ja"
        3 -> "es-mx"
        else -> "es"
    }

    private fun playVoiceIfEnabled(audioSrc: String, speed: Float = 1.0f, fallbackText: String? = null) {
        val lang = ttsLanguage()
        if (soundOn()) audioPlayer.playVoice(audioSrc, speed, fallbackText, lang)
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setSoundEnabled(enabled) }
    }

    fun setHapticsEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setHapticsEnabled(enabled) }
    }

    fun setThemeAccent(accent: String) {
        viewModelScope.launch { repository.setThemeAccent(accent) }
    }

    fun setThemeMode(mode: String) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setDailyQuestGoal(goal: Int) {
        viewModelScope.launch { repository.setDailyQuestGoal(goal) }
    }

    fun completeOnboarding() {
        viewModelScope.launch { repository.setOnboardingSeen() }
    }

    fun clearAllMistakes() {
        viewModelScope.launch {
            repository.clearMistakes(userProgress.value?.activeCourseId ?: 1)
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
            _activeScreen.value = ActiveScreen.LessonMap
        }
    }

    fun openSettings() {
        _activeScreen.value = ActiveScreen.Settings
    }

    fun closeSettings() {
        _activeScreen.value = ActiveScreen.LessonMap
    }
    fun exportBackup(onResult: (String) -> Unit) {
        viewModelScope.launch {
            val json = repository.exportBackupJson()
            onResult(json)
        }
    }

    fun importBackup(jsonString: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val result = repository.importBackupJson(jsonString)
            if (result.isSuccess) {
                refreshProfileStats()
                com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
            }
            onResult(result.isSuccess)
        }
    }

    // Exercise state
    private var currentLessonChallenges: List<ChallengeWithOptions> = emptyList()
    private var lessonPointsAccumulated: Int = 0
    private var lessonMistakes: Int = 0
    private var lessonCombo: Int = 0

    /**
     * Challenges missed during the current pass of the lesson, in the order they were
     * missed. When the pass ends this is replayed as a "Review what you
     * missed" round rather than finishing the lesson; a challenge is queued at most
     * once however many times it is missed.
     */
    private val lessonRetryQueue = mutableListOf<ChallengeWithOptions>()

    /**
     * True while [lessonRetryQueue] is being replayed. A miss in this round is still
     * recorded for the persistent review list and nothing else is charged for it, so recovery can
     * never leave the learner worse off than the lesson already did.
     */
    private var isReviewingMistakes = false
    val dailyQuest: StateFlow<DailyQuest> = repository.getDailyQuest()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DailyQuest(0, 30))
    private var gradingChallengeId = -1
    private var gradingJob: Job? = null


    fun switchCourse(courseId: Int) {
        viewModelScope.launch {
            repository.switchCourse(courseId)
            _currentTab.value = MainTab.Learn
            _activeScreen.value = ActiveScreen.LessonMap
        }
    }

    fun selectTab(tab: MainTab) {
        _currentTab.value = tab
        if (tab is MainTab.Profile) refreshProfileStats()
        if (_activeScreen.value !is ActiveScreen.Exercise && _activeScreen.value !is ActiveScreen.CharacterDrawing) {
            _activeScreen.value = ActiveScreen.LessonMap
        }
    }

    fun startCharacterDrawing(character: com.openlingo.app.data.local.character.JapaneseCharacter) {
        _activeScreen.value = ActiveScreen.CharacterDrawing(
            character = character,
            completedStrokes = 0,
            isCompleted = false,
        )
        if (soundOn()) audioPlayer.speakText(character.character, "ja")
    }
    fun onStrokeCompleted(strokeIndex: Int) {
        val current = _activeScreen.value as? ActiveScreen.CharacterDrawing ?: return
        val character = current.character
        val nextStrokes = current.completedStrokes + 1
        val isFinished = nextStrokes >= character.strokes.size
        if (isFinished) {
            if (soundOn()) audioPlayer.playSparkle()
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.celebrate(getApplication())
            viewModelScope.launch {
                repository.markCharacterMastered(character.character, character.scriptType.name)
            }
            _activeScreen.value = current.copy(
                completedStrokes = nextStrokes,
                isCompleted = true,
            )
        } else {
            if (soundOn()) audioPlayer.playCorrectSound()
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.tick(getApplication())
            _activeScreen.value = current.copy(
                completedStrokes = nextStrokes,
            )
        }
    }
    fun exitCharacterDrawing() {
        _activeScreen.value = ActiveScreen.LessonMap
    }
    fun resetCharacterDrawing() {
        val current = _activeScreen.value as? ActiveScreen.CharacterDrawing ?: return
        _activeScreen.value = current.copy(
            completedStrokes = 0,
            isCompleted = false,
        )
    }


    fun toggleRomaji() {
        viewModelScope.launch {
            val currentProgress = userProgress.value ?: return@launch
            repository.setShowRomaji(!currentProgress.showRomaji)
        }
    }

    private var isInPracticeSession = false


    private var isInCheckpoint = false
    private var checkpointLevel: String = ""
    private var checkpointCourseId: Int = 0
    private var checkpointCorrect: Int = 0
    private var checkpointMissedIds: List<Int> = emptyList()

    /** Best-ever mastery stars per band of the active course, derived from stored attempts. */
    val checkpointStars: StateFlow<Map<String, Int>> = userProgress
        .flatMapLatest { p -> repository.observeLevelScores(p?.userId ?: "guest_local", p?.activeCourseId ?: 1) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    /** Latest persisted local skills-check snapshot for the active course. */
    val skillCheckScore: StateFlow<com.openlingo.app.data.local.entities.CheckpointScoreEntity?> = userProgress
        .flatMapLatest { p ->
            repository.observeSkillCheckScore(p?.userId ?: "guest_local", p?.activeCourseId ?: 1)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun saveSkillCheckResult(correct: Int, total: Int) {
        val p = userProgress.value
        viewModelScope.launch {
            repository.saveSkillCheckScore(
                p?.userId ?: "guest_local",
                p?.activeCourseId ?: 1,
                correct,
                total,
            )
        }
    }

    /** True when [band] is the first band, or the band before it holds at least one star. */
    fun isBandUnlocked(band: String, courseId: Int = userProgress.value?.activeCourseId ?: 1): Boolean =
        LevelStars.isBandUnlocked(band, LevelStars.levelsForCourse(courseId), checkpointStars.value)

    /** Clears a band's stored attempts so its star standing restarts from zero. */
    fun resetCheckpointScore(level: String) {
        val userId = userProgress.value?.userId ?: "guest_local"
        val courseId = userProgress.value?.activeCourseId ?: 1
        viewModelScope.launch { repository.resetLevelScores(userId, courseId, level) }
    }

    /**
     * Starts a checkpoint assessment for a given level.
     *
     * WI-08: the session draws the level's **held-out** pool first — sentences in the
     * same grammar structures the lessons taught, which never appear on a lesson path —
     * and tops it up with taught items up to `MAX_CHECKPOINT_CHALLENGES`. Every level
     * now has a held-out pool (A1 8, A2 4, B1 8, N5 8, N4 10), so a checkpoint leads
     * with generalisation before it falls back to taught recall.
     */
    fun startCheckpoint(
        level: String,
        courseId: Int? = null,
        stars: Map<String, Int>? = null,
    ) {
        val resolvedCourseId = courseId ?: userProgress.value?.activeCourseId ?: 1
        val starMap = stars ?: checkpointStars.value
        if (!LevelStars.isBandUnlocked(level, LevelStars.levelsForCourse(resolvedCourseId), starMap)) return
        isInCheckpoint = true
        checkpointLevel = level
        checkpointCourseId = resolvedCourseId
        checkpointCorrect = 0
        checkpointMissedIds = emptyList()
        sessionStartJob?.cancel()
        sessionStartJob = viewModelScope.launch {
            // Determine unit IDs for this level
            val unitIds = getUnitIdsForLevel(resolvedCourseId, level)
            if (unitIds.isEmpty()) {
                isInCheckpoint = false
                _placementError.value = "No questions are available for this level right now"
                return@launch
            }
            val heldOut = repository.getHeldOutChallengesForUnits(unitIds).shuffled()
            val heldOutIds = heldOut.map { it.challenge.id }.toSet()
            val taught = repository.getChallengesForUnits(unitIds)
                .filterNot { it.challenge.id in heldOutIds }
                .shuffled()
            if (heldOut.isEmpty() && taught.isEmpty()) {
                isInCheckpoint = false
                _placementError.value = "No questions are available for this level right now"
                return@launch
            }
            // Every held-out item is included; taught items top the session up to the cap.
            val sample = (heldOut + taught.take((MAX_CHECKPOINT_CHALLENGES - heldOut.size).coerceAtLeast(0)))
                .shuffled()
            isInPracticeSession = true
            currentLessonChallenges = sample
            lessonPointsAccumulated = 0
            lessonMistakes = 0
            lessonCombo = 0
            val firstChallenge = sample[0]
            firstChallenge.challenge.audioSrc?.let { playVoiceIfEnabled(it) }
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = -1,
                challengeIndex = 0,
                totalChallenges = sample.size,
                currentChallenge = firstChallenge,
            )
            resumeStore.save(ResumeSessionStore.KIND_CHECKPOINT, level)
        }
    }

    private fun getUnitIdsForLevel(courseId: Int, level: String): List<Int> =
        SessionLogic.getUnitIdsForLevel(courseId, level)

    private fun placementBands(courseId: Int): List<Pair<String, Int>> =
        SessionLogic.placementBands(courseId)

    internal fun placementOutcome(courseId: Int, correct: Int, total: Int): PlacementOutcome =
        SessionLogic.placementOutcome(courseId, correct, total)


    fun startPlacementTest() {
        val courseId = userProgress.value?.activeCourseId
        if (courseId == null) {
            // Fail closed: with no profile there is no course to draw from, and
            // defaulting to Spanish would test the wrong language behind the
            // learner's back.
            _placementError.value = "Placement test is unavailable right now — try again in a moment"
            return
        }
        checkpointCourseId = courseId
        checkpointLevel = "Placement"
        checkpointCorrect = 0
        checkpointMissedIds = emptyList()

        sessionStartJob?.cancel()
        sessionStartJob = viewModelScope.launch {
            val sample = runCatching { samplePlacementChallenges(courseId) }.getOrElse {
                // An unknown course — or a curriculum whose units no longer match
                // the band map — has no pool. Say so instead of leaving the button
                // inert with the session flags already flipped.
                _placementError.value = "Placement test is unavailable for this course"
                return@launch
            }
            if (sample.isEmpty()) {
                _placementError.value = "Placement test is unavailable for this course"
                return@launch
            }
            // Only a real run flips the session flags, so a start that fails
            // cannot corrupt the next lesson's scoring.
            isInPracticeSession = true
            isInCheckpoint = true
            currentLessonChallenges = sample
            lessonPointsAccumulated = 0
            lessonMistakes = 0
            lessonCombo = 0
            val first = sample[0]
            first.challenge.audioSrc?.let { playVoiceIfEnabled(it) }
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = -1,
                challengeIndex = 0,
                totalChallenges = sample.size,
                currentChallenge = first,
            )
        }
    }

    /**
     * Draws the placement run's challenges as a difficulty ramp: a fixed quota per
     * band, shuffled within the band, concatenated easiest-first so the run starts
     * with words and short sentences and saves the advanced grammar for last.
     *
     * The bands come from [getUnitIdsForLevel] — the same map the checkpoints draw
     * from — because the two courses number their units independently. Spanish runs
     * take 12 A1 + 8 A2 + 5 B1; Japanese runs take 14 N5 + 11 N4. A band short of
     * its quota is backfilled from the next band(s) only, never from an easier one,
     * so the run stays at 25 (or at every challenge the course has, if fewer).
     */
    private suspend fun samplePlacementChallenges(courseId: Int): List<ChallengeWithOptions> {
        val bands = placementBands(courseId)
        // Each band's full pool, shuffled once so the within-band order is random.
        val pools = bands.map { (level, _) ->
            repository.getChallengesForUnits(getUnitIdsForLevel(courseId, level)).shuffled()
        }
        // Allocation per band: start at the quota, then push any deficit to the
        // harder bands' surplus so the run never backfills from an easier band.
        val alloc = bands.map { (_, quota) -> quota }.toMutableList()
        for (i in bands.indices) {
            if (alloc[i] > pools[i].size) {
                val deficit = alloc[i] - pools[i].size
                alloc[i] = pools[i].size
                var need = deficit
                for (j in (i + 1) until bands.size) {
                    if (need <= 0) break
                    val surplus = pools[j].size - alloc[j]
                    val move = minOf(need, surplus)
                    alloc[j] += move
                    need -= move
                }
            }
        }
        return bands.indices.flatMap { i -> pools[i].take(alloc[i]) }
    }

    /**
     * Scores a finished placement run and fast-forwards the learner's course.
     *
     * The tier — and therefore the units — comes from [placementOutcome], the
     * same call the result screen reads its pass/fail and label from, so the
     * unlock and the screen can never disagree about what the score earned.
     */
    fun applyPlacementScore(correct: Int, total: Int) {
        val courseId = checkpointCourseId
        // Leave the result screen before writing, so a second Done tap cannot apply twice.
        _activeScreen.value = ActiveScreen.LessonMap
        viewModelScope.launch {
            val units = placementOutcome(courseId, correct, total).units
            if (units.isNotEmpty()) {
                repository.completeChallengesUpToUnit(units)
            }
            repository.setOnboardingSeen()
            refreshProfileStats()
        }
    }

    /**
     * Consumes a saved resume ticket, if one exists: one-shot recovery for a process
     * killed mid-lesson. A checkpoint ticket waits for the real profile and star rows
     * before deciding whether the band is unlocked, because on cold start those flows
     * have not emitted yet and the wrong course / an empty star map would silently
     * drop the resume. The ticket is cleared once it has been consumed or refused.
     */
    fun resumePendingSession() {
        if (resumeChecked) return
        // A recreated composition while a live session is on screen must not resume
        // the still-pending start ticket and restart that session from challenge 0.
        if (_activeScreen.value !is ActiveScreen.LessonMap) return
        resumeChecked = true
        val saved = resumeStore.read() ?: return
        when (saved.first) {
            ResumeSessionStore.KIND_LESSON -> {
                // Consume immediately: resuming is a one-time recovery, not a standing rule.
                resumeStore.clear()
                saved.second.toIntOrNull()?.let { startLesson(it) }
            }
            ResumeSessionStore.KIND_CHECKPOINT -> viewModelScope.launch {
                val progress = repository.getUserProgress().filterNotNull().first()
                val stars = repository
                    .observeLevelScores(progress.userId, progress.activeCourseId)
                    .first()
                val unlocked = LevelStars.isBandUnlocked(
                    saved.second,
                    LevelStars.levelsForCourse(progress.activeCourseId),
                    stars,
                )
                resumeStore.clear()
                if (unlocked) {
                    startCheckpoint(saved.second, progress.activeCourseId, stars)
                }
            }
        }
    }

    fun startLesson(lessonId: Int) {
        isInPracticeSession = false
        isInCheckpoint = false
        isReviewingMistakes = false
        lessonRetryQueue.clear()
        sessionStartJob?.cancel()
        sessionStartJob = viewModelScope.launch {
            val challenges = repository.getChallengesForLesson(lessonId)
            if (challenges.isEmpty()) {
                // The placement-error channel doubles as the generic session-start toast.
                _placementError.value = "This lesson has no challenges yet"
                return@launch
            }
            currentLessonChallenges = challenges
            lessonPointsAccumulated = 0
            lessonMistakes = 0
            lessonCombo = 0
            val firstChallenge = challenges[0]
            firstChallenge.challenge.audioSrc?.let { playVoiceIfEnabled(it) }
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = lessonId,
                challengeIndex = 0,
                totalChallenges = challenges.size,
                currentChallenge = firstChallenge,
            )
            resumeStore.save(ResumeSessionStore.KIND_LESSON, lessonId.toString())
        }
    }

    fun startMistakePractice() {
        // Defensive: a practice session is not a checkpoint, however the learner
        // arrived here (an abandoned placement run used to leave the flag set).
        isInCheckpoint = false
        isReviewingMistakes = false
        lessonRetryQueue.clear()
        sessionStartJob?.cancel()
        sessionStartJob = viewModelScope.launch {
            val challenges = repository.getMistakeChallenges(userProgress.value?.activeCourseId ?: 1)
            if (challenges.isNotEmpty()) {
                isInPracticeSession = true
                currentLessonChallenges = challenges
                lessonPointsAccumulated = 0
                lessonMistakes = 0
                lessonCombo = 0
                val firstChallenge = challenges[0]
                firstChallenge.challenge.audioSrc?.let { playVoiceIfEnabled(it) }
                _activeScreen.value = ActiveScreen.Exercise(
                    lessonId = -1,
                    challengeIndex = 0,
                    totalChallenges = challenges.size,
                    currentChallenge = firstChallenge,
                )
            }
        }
    }
    fun selectOption(optionId: Int) {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        if (current.feedback != null) return // Already checked
        _activeScreen.value = current.copy(selectedOptionId = optionId)
        // Pronounce the tap, so an option with no clip still says itself.
        val option = current.currentChallenge.options.find { it.id == optionId }
        val isJapanese = userProgress.value?.activeCourseId == 2
        if (option != null && (option.audioSrc != null || !isJapanese || com.openlingo.app.ui.components.FuriganaParser.containsJapanese(option.text))) {
            pronounceOption(option)
        }
    }

    /**
     * Pronounce the option behind a tap, with a text-to-speech fallback.
     *
     * Every tile that carries an `audioSrc` plays its bundled clip, and every
     * tile that does not still says its own word. That second case is the point:
     * Spanish Unit 1's word bank spells `¡Hola!`, `buenos` and `días` as tiles
     * with no clip between them, and a silent tile is indistinguishable from a
     * broken one — the learner cannot tell "this word is unavailable" from
     * "this word does not exist", which is exactly the dead-tap boundary the
     * dictionary refuses to blur.
     *
     * `fallbackText` is also handed to [playVoiceIfEnabled] itself, because that
     * parameter covers the case where the option *does* name a clip and the file
     * turns out to be missing from the bundle. Without it a broken asset and an
     * absent one behave differently, which is not a distinction worth preserving.
     *
     * One helper for every tile type, so the word bank cannot drift back into
     * being the one exercise type whose tiles are mute.
     */
    private fun pronounceOption(option: ChallengeOptionEntity?) {
        if (option == null) return
        val audio = option.audioSrc?.takeIf { it.isNotBlank() }
        if (audio != null) {
            playVoiceIfEnabled(audio, fallbackText = option.text)
        } else if (option.text.isNotBlank()) {
            speakText(option.text)
        }
    }

    fun selectWordTile(optionId: Int) {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        if (current.feedback != null) return
        if (current.selectedWordTileIds.contains(optionId)) return
        val option = current.currentChallenge.options.find { it.id == optionId }
        val isJapanese = userProgress.value?.activeCourseId == 2
        if (option != null && (option.audioSrc != null || !isJapanese || com.openlingo.app.ui.components.FuriganaParser.containsJapanese(option.text))) {
            pronounceOption(option)
        }
        _activeScreen.value = current.copy(
            selectedWordTileIds = current.selectedWordTileIds + optionId
        )
    }

    fun selectPairTile(optionId: Int) {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        if (current.feedback != null) return
        if (current.matchedPairIds.contains(optionId)) return

        val option = current.currentChallenge.options.find { it.id == optionId }
        val isJapanese = userProgress.value?.activeCourseId == 2
        if (option != null && (option.audioSrc != null || !isJapanese || com.openlingo.app.ui.components.FuriganaParser.containsJapanese(option.text))) {
            pronounceOption(option)
        }

        val firstId = current.selectedPairFirstId
        if (firstId == null) {
            _activeScreen.value = current.copy(selectedPairFirstId = optionId)
            return
        }
        if (firstId == optionId) {
            _activeScreen.value = current.copy(selectedPairFirstId = null)
            return
        }

        // The board's pairs are the authored consecutive pairs, so the pairing is
        // positional over the id-ascending board — see MatchPairs, and why `id xor 1`
        // could never clear the first and last tile of a board authored from an odd id.
        val options = current.currentChallenge.options
        if (MatchPairs.isPair(options, firstId, optionId)) {
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.tick(getApplication())
            val nextMatched = current.matchedPairIds + setOf(firstId, optionId)
            val allMatched = MatchPairs.isComplete(options, nextMatched)
            _activeScreen.value = current.copy(
                selectedPairFirstId = null,
                matchedPairIds = nextMatched,
                pairMissHint = null,
                feedback = if (allMatched) FeedbackState.Correct(pointsGained = 10, combo = 0) else null,
            )
            if (allMatched) {
                // The board grades itself, so it tallies here too: the answer is
                // already known to be correct, and the score must not wait on the
                // write below — the learner can hit CONTINUE before it lands.
                recordCheckpointAnswer(current.currentChallenge.challenge.id, isCorrect = true)
                viewModelScope.launch {
                    // Placement is practice: isPractice keeps this write free of the
                    // completion / XP / quest / streak side effects, exactly as the
                    // CHECK path does for every other exercise type.
                    repository.submitAnswer(
                        current.currentChallenge.challenge.id,
                        isCorrect = true,
                        isPractice = isInPracticeSession,
                    )
                }
                if (soundOn()) audioPlayer.playCorrectSound()
                if (hapticsOn()) com.openlingo.app.feedback.Haptics.correct(getApplication())
                lessonPointsAccumulated += 10
            }
        } else {
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.incorrect(getApplication())
            val firstBoardMiss = !current.pairMissCharged
            _activeScreen.value = current.copy(
                selectedPairFirstId = null,
                pairMissCharged = true,
                pairMissHint = "Not a pair — try another tile.",
            )
            // A board is one challenge: the first wrong pair books the miss once;
            // later mis-taps only clear the selection.
            recordCheckpointAnswer(current.currentChallenge.challenge.id, isCorrect = false)
            if (firstBoardMiss) {
                if (!isInPracticeSession && !isInCheckpoint) {
                    val missed = current.currentChallenge
                    if (lessonRetryQueue.none { it.challenge.id == missed.challenge.id }) {
                        lessonRetryQueue.add(missed)
                    }
                    lessonMistakes += 1
                    lessonCombo = 0
                }
                viewModelScope.launch {
                    repository.submitAnswer(
                        current.currentChallenge.challenge.id,
                        isCorrect = false,
                        isPractice = isInPracticeSession,
                    )
                }
            }
        }
    }

    /**
     * The checkpoint tally for one graded challenge: a correct item counts toward
     * the score, a missed one is queued for review. Both the CHECK path
     * ([checkAnswer]) and the match-pairs board, which grades itself, have to run
     * this — the board used to submit its answer without tallying, so every board
     * in a placement run scored zero.
     *
     * A challenge is booked once. A board the learner fumbled and then cleared is
     * still a miss: the bad pair already booked it, and counting it correct as
     * well would push `correct` above what the practice list shows.
     */
    private fun recordCheckpointAnswer(challengeId: Int, isCorrect: Boolean) {
        if (!isInCheckpoint) return
        when {
            challengeId in checkpointMissedIds -> Unit
            isCorrect -> checkpointCorrect += 1
            else -> checkpointMissedIds = checkpointMissedIds + challengeId
        }
    }

    /**
     * Takes a placed tile back off the sentence.
     *
     * The assembled chip is also where a learner checks how a word sounds before
     * committing it, and this is the only tap on a tile that has left the bank —
     * so it speaks the word it is returning. Removing is otherwise silent, and a
     * silent tile looks broken in exactly the way a mute tile did.
     */
    fun removeWordTile(optionId: Int) {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        if (current.feedback != null) return
        pronounceOption(current.currentChallenge.options.find { it.id == optionId })
        _activeScreen.value = current.copy(
            selectedWordTileIds = current.selectedWordTileIds - optionId
        )
    }

    /** Records the learner's keystrokes on a FILL_BLANK challenge. */
    fun updateTypedAnswer(text: String) {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        if (current.feedback != null) return
        _activeScreen.value = current.copy(typedAnswer = text)
    }

    fun checkAnswer() {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        val challenge = current.currentChallenge.challenge
        if (current.feedback != null) return

        // An INTRO card presents a new word, kana or concept: there is nothing to grade,
        // so it writes nothing at all. No streak, no XP, no completion and no
        // mistake — the screen only has to offer CONTINUE, which advances the lesson.
        if (challenge.type == ChallengeType.INTRO) {
            _activeScreen.value = current.copy(
                feedback = FeedbackState.Intro,
            )
            return
        }
        if (gradingChallengeId == challenge.id) return

        val isCorrect: Boolean
        val correctSolution: String
        /** WI-09: the option(s) this attempt was built from, for the error hint. */
        val chosenOptions: List<com.openlingo.app.data.local.entities.ChallengeOptionEntity>

        when (challenge.type) {
            ChallengeType.WORD_BANK -> {
                if (current.selectedWordTileIds.isEmpty()) return
                val correctOptions = current.currentChallenge.options
                    .filter { it.correct }
                    .sortedBy { it.id }
                correctSolution = correctOptions.joinToString(" ") { it.text }
                val chosenSentence = current.selectedWordTileIds.mapNotNull { id ->
                    current.currentChallenge.options.find { it.id == id }?.text
                }.joinToString(" ")

                isCorrect = chosenSentence.trim().equals(correctSolution.trim(), ignoreCase = true)
                chosenOptions = current.selectedWordTileIds.mapNotNull { id ->
                    current.currentChallenge.options.find { it.id == id }
                }
            }
            ChallengeType.FILL_BLANK -> {
                if (current.typedAnswer.isBlank()) return
                // The primary answer stays on the correct option; acceptedAnswers
                // adds the legitimate variants ("soy|estoy"). Accents and
                // full-width IME output are forgiven — see AnswerGrader.
                val primary = current.currentChallenge.options.firstOrNull { it.correct }?.text
                val accepted = listOfNotNull(primary) + AnswerGrader.acceptedVariants(challenge.acceptedAnswers)
                correctSolution = primary.orEmpty()
                isCorrect = AnswerGrader.matches(current.typedAnswer, accepted)
                // Typed answers have no picked option, so there is no tag to
                // read: the hint comes from the focus and the required form.
                chosenOptions = emptyList()
            }
            else -> {
                val selectedId = current.selectedOptionId ?: return
                val chosenOption = current.currentChallenge.options.find { it.id == selectedId } ?: return
                isCorrect = chosenOption.correct
                correctSolution = current.currentChallenge.options.find { it.correct }?.text ?: ""
                chosenOptions = listOf(chosenOption)
            }
        }

        // Derived once, on the miss, so a correct answer pays nothing for it.
        val hint = if (isCorrect) {
            null
        } else {
            errorHint(challenge, correctSolution, chosenOptions, current.typedAnswer)
        }

        // Latch only now that grading will actually run: the branches above
        // return before launch, and latching there made every later check for
        // this challenge a silent no-op (feedback never arrived).
        gradingChallengeId = challenge.id
        gradingJob?.cancel()
        gradingJob = viewModelScope.launch {
            try {
            // A recovery-round miss carries no further charge: it is still recorded
            // for the persistent review list, and that is the whole cost.
            // A recovery-round *correct* answer is graded normally, so the challenge it
            // recovers is marked complete and the lesson it belongs to can finish.
            val isPracticeWrite = isInPracticeSession || (isReviewingMistakes && !isCorrect)
            when (val result = repository.submitAnswer(current.currentChallenge.challenge.id, isCorrect, isPractice = isPracticeWrite)) {
                is AnswerResult.Correct -> {
                    recordCheckpointAnswer(current.currentChallenge.challenge.id, isCorrect = true)
                    if (soundOn()) audioPlayer.playCorrectSound()
                    lessonPointsAccumulated += result.pointsGained
                    lessonCombo += 1
                    if (result.streakRepaired) {
                        android.widget.Toast.makeText(
                            getApplication(),
                            "Streak repaired! 🔥",
                            android.widget.Toast.LENGTH_LONG,
                        ).show()
                    }
                    applyFeedback(
                        current,
                        FeedbackState.Correct(result.pointsGained, lessonCombo, result.streakRepaired),
                    )
                }
                is AnswerResult.Incorrect -> {
                    recordCheckpointAnswer(current.currentChallenge.challenge.id, isCorrect = false)
                    // A miss in a lesson is replayed before the lesson can finish, and a
                    // miss inside the recovery round is replayed again: the loop ends
                    // only when the learner clears it. Dedup keeps a challenge queued
                    // once however many times it is missed.
                    if (!isInPracticeSession && !isInCheckpoint) {
                        val missed = current.currentChallenge
                        if (lessonRetryQueue.none { it.challenge.id == missed.challenge.id }) {
                            lessonRetryQueue.add(missed)
                        }
                    }
                    if (soundOn()) audioPlayer.playIncorrectSound()
                    if (hapticsOn()) com.openlingo.app.feedback.Haptics.incorrect(getApplication())
                    lessonMistakes += 1
                    lessonCombo = 0
                    applyFeedback(
                        current,
                        FeedbackState.Incorrect(correctSolution, challenge.ruleText, hint),
                    )
                }
            }
            com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
            } finally {
                if (gradingChallengeId == challenge.id) gradingChallengeId = -1
            }
        }
    }

    /** Applies grading feedback only if the same exercise is still on screen. */
    private fun applyFeedback(graded: ActiveScreen.Exercise, feedback: FeedbackState) {
        val latest = _activeScreen.value as? ActiveScreen.Exercise ?: return
        if (latest.lessonId != graded.lessonId ||
            latest.challengeIndex != graded.challengeIndex ||
            latest.currentChallenge.challenge.id != graded.currentChallenge.challenge.id
        ) return
        _activeScreen.value = latest.copy(feedback = feedback)
    }

    /**
     * The error-specific explanation for a miss (WI-09).
     *
     * A picked option carries the reason it is wrong in its own `errorTag`, so
     * the sentence names the rule *this* answer broke. On a WORD_BANK assembly
     * several options are in play; a specific grammar tag is preferred over a
     * plain "different word", because that is the one the learner can act on.
     * With no option at all (FILL_BLANK / ASSIST) the explanation is derived
     * from the focus and the form that fills the slot. Returns null when the
     * data offers nothing to derive, leaving the challenge's `ruleText` to
     * explain the miss on its own.
     */
    private fun errorHint(
        challenge: com.openlingo.app.data.local.entities.ChallengeEntity,
        correctSolution: String,
        chosenOptions: List<com.openlingo.app.data.local.entities.ChallengeOptionEntity>,
        typedAnswer: String,
    ): String? {
        if (chosenOptions.isEmpty()) {
            return ErrorHint.forTypedAnswer(typedAnswer, correctSolution, challenge.grammaticalFocus)
        }
        val tagSource = chosenOptions.firstOrNull { !it.errorTag.isNullOrBlank() && it.errorTag != "UNRELATED" }
            ?: chosenOptions.firstOrNull { !it.errorTag.isNullOrBlank() }
        val chosen = tagSource?.text ?: chosenOptions.first().text
        return ErrorHint.forChoice(chosen, correctSolution, tagSource?.errorTag, challenge.grammaticalFocus)
    }

    /** Skips a LISTEN challenge when the learner can't listen right now (0 XP, never a mistake). */
    fun skipListeningChallenge(expectedChallengeId: Int) {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        val challenge = current.currentChallenge.challenge
        if (challenge.type != ChallengeType.LISTEN || current.feedback != null) return
        if (challenge.id != expectedChallengeId) return
        if (!isInPracticeSession && !isInCheckpoint) {
            viewModelScope.launch { repository.skipChallenge(challenge.id) }
        }
        advanceFromExercise(current)
    }

    fun nextChallengeOrFinish() {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        // Only valid from CONTINUE, i.e. after feedback. A double-tap's second
        // call lands on the next challenge, whose feedback is null.
        if (current.feedback == null) return
        advanceFromExercise(current)
    }

    private fun advanceFromExercise(current: ActiveScreen.Exercise) {
        val nextIndex = current.challengeIndex + 1

        if (nextIndex < currentLessonChallenges.size) {
            val nextChallenge = currentLessonChallenges[nextIndex]
            nextChallenge.challenge.audioSrc?.let { playVoiceIfEnabled(it) }
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = current.lessonId,
                challengeIndex = nextIndex,
                totalChallenges = currentLessonChallenges.size,
                currentChallenge = nextChallenge,
            )
        } else if (isInCheckpoint) {
            // Checkpoint done — show results now so a second CONTINUE tap cannot
            // re-enter this flow, then persist in the background.
            isInCheckpoint = false
            isInPracticeSession = false
            val total = currentLessonChallenges.size
            val correct = checkpointCorrect
            val missedIds = checkpointMissedIds
            val level = checkpointLevel
            val courseId = checkpointCourseId
            // The screen reads the same outcome the unlock will apply, so a
            // 70-79% placement is not shown as a pass into a tier it did not reach.
            val placement = if (level == "Placement") placementOutcome(courseId, correct, total) else null
            val passed = placement?.passed
                ?: (total > 0 && (correct * 100) / total >= CHECKPOINT_PASS_PERCENT)
            audioPlayer.stopVoice()
            if (soundOn()) audioPlayer.playFanfare()
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.celebrate(getApplication())
            refreshProfileStats()
            resumeStore.clear()
            _activeScreen.value = ActiveScreen.CheckpointResult(
                level = level,
                correct = correct,
                total = total,
                passed = passed,
                tierLabel = placement?.label,
            )
            viewModelScope.launch {
                val userId = userProgress.value?.userId ?: "guest_local"
                // A placement is not a level checkpoint: its row would carry the
                // level "Placement", which nothing renders and a backup would
                // carry forever. Only a real checkpoint is persisted.
                if (level != "Placement") {
                    repository.saveCheckpointScore(userId, courseId, level, correct, total)
                }
                if (missedIds.isNotEmpty()) {
                    repository.queueMistakes(missedIds)
                }
                com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
            }
        } else if (isInPracticeSession) {
            // Practice session done — back to Practice tab, no lesson credit.
            isInPracticeSession = false
            audioPlayer.stopVoice()
            if (soundOn()) audioPlayer.playCorrectSound()
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.correct(getApplication())
            refreshProfileStats()
            _activeScreen.value = ActiveScreen.LessonMap
            _currentTab.value = MainTab.Practice
            com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
        } else if (lessonRetryQueue.isNotEmpty()) {
            // The pass ended with misses: replay them as a "Review what you missed"
            // round instead of finishing. A miss in that round is queued again,
            // so this repeats until the learner clears the queue. Reached only for an
            // ordinary lesson — the checkpoint and practice branches above returned for
            // their own sessions.
            val review = lessonRetryQueue.toList()
            lessonRetryQueue.clear()
            isReviewingMistakes = true
            currentLessonChallenges = review
            val first = review.first()
            first.challenge.audioSrc?.let { playVoiceIfEnabled(it) }
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = current.lessonId,
                challengeIndex = 0,
                totalChallenges = review.size,
                currentChallenge = first,
            )
        } else {
            // Regular lesson completed. Show the screen synchronously so a second
            // CONTINUE tap cannot award the perfect bonus twice.
            isReviewingMistakes = false
            audioPlayer.stopVoice()
            if (soundOn()) audioPlayer.playFanfare()
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.celebrate(getApplication())
            refreshProfileStats()
            // A finished lesson leaves nothing to resume; drop any pending ticket.
            resumeStore.clear()
            val bonus = if (lessonMistakes == 0) LocalProgressRepository.PERFECT_BONUS else 0
            _activeScreen.value = ActiveScreen.LessonComplete(
                lessonId = current.lessonId,
                pointsGained = lessonPointsAccumulated + bonus,
                perfectBonus = bonus,
            )
            viewModelScope.launch {
                // Kana mastery is recorded on every completion — perfect ones
                // included; it used to hide inside the recovery branch, so
                // 0-mistake lessons never recorded any.
                repository.recordKanaMasteryForLesson(current.lessonId)
                if (bonus > 0) repository.awardPerfectBonus()
                com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
            }
        }
    }

    fun playVoice(audioSrc: String, speed: Float = 1.0f, fallbackText: String? = null) {
        playVoiceIfEnabled(audioSrc, speed, fallbackText)
    }

    fun closeCheckpointResult() {
        resumeStore.clear()
        val current = _activeScreen.value as? ActiveScreen.CheckpointResult
        if (current != null && current.level == "Placement") {
            applyPlacementScore(current.correct, current.total)
        } else {
            _activeScreen.value = ActiveScreen.LessonMap
        }
    }

    fun speakText(text: String, speed: Float = 1.0f) {
        val lang = ttsLanguage()
        if (soundOn()) audioPlayer.speakText(text, lang, speed)
    }
    fun stopVoice() {
        audioPlayer.stopVoice()
    }

    /**
     * Leaves the exercise screen. The session flags go with it: an abandoned
     * placement run used to keep `isInCheckpoint` set, so the next ordinary lesson
     * ended in the checkpoint branch and its CONTINUE granted a placement unlock
     * for a test the learner never finished.
     */
    fun exitExercise() {
        audioPlayer.stopVoice()
        sessionStartJob?.cancel()
        gradingJob?.cancel()
        gradingJob = null
        gradingChallengeId = -1
        isInCheckpoint = false
        isInPracticeSession = false
        isReviewingMistakes = false
        lessonRetryQueue.clear()
        // Deliberately leaving must not resurrect the session on next launch.
        resumeStore.clear()
        _activeScreen.value = ActiveScreen.LessonMap
    }

}
