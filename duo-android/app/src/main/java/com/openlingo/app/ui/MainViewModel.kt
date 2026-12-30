package com.openlingo.app.ui
import com.openlingo.app.domain.LevelStars

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.openlingo.app.data.ResumeSessionStore
import com.openlingo.app.OpenLingoApplication
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import com.openlingo.app.data.repository.AnswerResult
import com.openlingo.app.data.repository.ChallengeWithOptions
import com.openlingo.app.data.repository.LocalProgressRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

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
    private var applyingPlacement = false


    private val _activeScreen = MutableStateFlow<ActiveScreen>(ActiveScreen.LessonMap)
    val activeScreen: StateFlow<ActiveScreen> = _activeScreen.asStateFlow()

    private val learnerState = LearnerContentState(repository, viewModelScope, _activeScreen)
    val userProgress get() = learnerState.userProgress
    val courses get() = learnerState.courses
    val unitsWithLessons get() = learnerState.unitsWithLessons
    val unitRuleTexts get() = learnerState.unitRuleTexts
    val completedChallengeIds get() = learnerState.completedChallengeIds
    val completedLessonIds get() = learnerState.completedLessonIds
    val courseComplete get() = learnerState.courseComplete
    val completedLessonCount get() = learnerState.completedLessonCount
    val courseCompletedChallengeCount get() = learnerState.courseCompletedChallengeCount
    val masteredCharacters get() = learnerState.masteredCharacters
    val characterTraceCounts get() = learnerState.characterTraceCounts
    val characterMasteryMap get() = learnerState.characterMasteryMap
    val mistakes get() = learnerState.mistakes
    val exerciseTypeStats get() = learnerState.exerciseTypeStats
    val dictionary get() = learnerState.dictionary
    val grammarDrills get() = learnerState.grammarDrills
    val unitVocabulary get() = learnerState.unitVocabulary
    val unitVocabCounts get() = learnerState.unitVocabCounts
    val unlockedWords get() = learnerState.unlockedWords
    val dueVocab get() = learnerState.dueVocab
    val dueVocabCount get() = learnerState.dueVocabCount
    val allVocab get() = learnerState.allVocab
    val unitDrillCounts get() = learnerState.unitDrillCounts
    val skillBandScores get() = learnerState.skillBandScores
    val dailyQuest get() = learnerState.dailyQuest
    val checkpointStars get() = learnerState.checkpointStars
    val skillCheckScore get() = learnerState.skillCheckScore

    private val session = ExerciseSession()

    init {
        audioPlayer.soundOn = ::soundOn
    }

    private val _currentTab = MutableStateFlow<MainTab>(MainTab.Learn)
    val currentTab: StateFlow<MainTab> = _currentTab.asStateFlow()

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
        viewModelScope.launch { learnerState.refreshProfileStats() }
    }

    fun openUnitVocabulary(unitId: Int) {
        _activeScreen.value = ActiveScreen.UnitVocabulary(unitId)
    }

    fun closeUnitVocabulary() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openGrammarDrills(unitId: Int) {
        _activeScreen.value = ActiveScreen.GrammarDrills(unitId)
    }

    fun closeGrammarDrills() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openSpeakingPractice() {
        _activeScreen.value = ActiveScreen.SpeakingPractice
    }

    fun closeSpeakingPractice() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openWritingPractice() {
        _activeScreen.value = ActiveScreen.WritingPractice
    }

    fun closeWritingPractice() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openListeningPractice() {
        _activeScreen.value = ActiveScreen.ListeningPractice
    }

    fun closeListeningPractice() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openDialoguePractice() {
        _activeScreen.value = ActiveScreen.DialoguePractice
    }

    fun closeDialoguePractice() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openSkillCheck() {
        _activeScreen.value = ActiveScreen.SkillCheck
    }

    fun closeSkillCheck() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.LessonMap
    }

    fun openLevelSkillCheck() {
        _activeScreen.value = ActiveScreen.LevelSkillCheck
    }

    fun closeLevelSkillCheck() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.LessonMap
    }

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

    private fun autoPlayChallengeAudio(challenge: ChallengeWithOptions) {
        val audio = when (challenge.challenge.type) {
            ChallengeType.STORY -> challenge.passage?.audioSrc ?: challenge.challenge.audioSrc
            ChallengeType.LISTEN -> challenge.challenge.audioSrc
                ?: challenge.options.firstOrNull { it.correct }?.audioSrc
            else -> challenge.challenge.audioSrc
        } ?: return
        val fallback = when (challenge.challenge.type) {
            ChallengeType.STORY -> challenge.passage?.body?.takeIf { it.isNotBlank() }
                ?: challenge.challenge.question.takeIf { it.isNotBlank() }
            else -> challenge.options.firstOrNull { it.correct }?.text?.takeIf { it.isNotBlank() }
                ?: challenge.challenge.question.takeIf { it.isNotBlank() }
        }
        playVoiceIfEnabled(audio, fallbackText = fallback)
    }

    fun setSoundEnabled(enabled: Boolean) {
        if (!enabled) audioPlayer.stopVoice()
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
        viewModelScope.launch {
            repository.setDailyQuestGoal(goal)
            com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
        }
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
            resumeStore.clear()
            repository.resetAllProgress()
            refreshProfileStats()
            _activeScreen.value = ActiveScreen.LessonMap
            com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
        }
    }

    fun openSettings() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.Settings
    }

    fun closeSettings() {
        audioPlayer.stopVoice()
        _activeScreen.value = ActiveScreen.LessonMap
    }
    fun exportBackup(onResult: (String) -> Unit) {
        viewModelScope.launch {
            val json = repository.exportBackupJson()
            onResult(json)
        }
    }

    fun importBackup(jsonString: String, onResult: (Boolean, String?) -> Unit) {
        viewModelScope.launch {
            val result = repository.importBackupJson(jsonString)
            if (result.isSuccess) {
                resumeStore.clear()
                if (repository.getUserProgressDirect()?.activeCourseId != 2 && _currentTab.value is MainTab.Characters) {
                    _currentTab.value = MainTab.Learn
                }
                refreshProfileStats()
                com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
            }
            onResult(result.isSuccess, result.exceptionOrNull()?.message)
        }
    }

    fun switchCourse(courseId: Int) {
        audioPlayer.stopVoice()
        viewModelScope.launch {
            repository.switchCourse(courseId)
            refreshProfileStats()
            _currentTab.value = MainTab.Learn
            _activeScreen.value = ActiveScreen.LessonMap
        }
    }

    fun selectTab(tab: MainTab) {
        audioPlayer.stopVoice()
        _currentTab.value = tab
        if (tab is MainTab.Profile) refreshProfileStats()
        if (_activeScreen.value !is ActiveScreen.Exercise && _activeScreen.value !is ActiveScreen.CharacterDrawing) {
            _activeScreen.value = ActiveScreen.LessonMap
        }
    }

    fun playCharacterVoice(text: String) {
        if (!soundOn()) return
        val bundled = com.openlingo.app.data.local.curriculum.JapaneseIntroAudio.srcFor(text)
        if (bundled != null) {
            audioPlayer.playVoice(bundled, fallbackText = text, languageCode = "ja")
        } else {
            audioPlayer.speakText(text, "ja")
        }
    }
    fun startCharacterDrawing(character: com.openlingo.app.data.local.character.JapaneseCharacter) {
        val existingReps = (characterTraceCounts.value[character.character] ?: 0)
            .coerceIn(0, REQUIRED_CHARACTER_TRACES)
        _activeScreen.value = ActiveScreen.CharacterDrawing(
            character = character,
            completedStrokes = 0,
            isCompleted = false,
            completedReps = existingReps,
            requiredReps = REQUIRED_CHARACTER_TRACES,
            forceMemoryMode = false,
            peekGuide = false,
        )
        playCharacterVoice(character.character)
    }
    fun startMemoryRun(script: com.openlingo.app.data.local.character.ScriptType) {
        val pool = if (script == com.openlingo.app.data.local.character.ScriptType.HIRAGANA) {
            com.openlingo.app.data.local.character.KanaRepository.hiraganaList
        } else {
            com.openlingo.app.data.local.character.KanaRepository.katakanaList
        }
        val queue = CharacterMasteryLogic.buildMemoryRunQueue(
            characters = pool,
            masteryByChar = characterMasteryMap.value,
        )
        val first = queue.firstOrNull() ?: return
        _activeScreen.value = ActiveScreen.CharacterDrawing(
            character = first,
            completedStrokes = 0,
            isCompleted = false,
            completedReps = 0,
            requiredReps = 1,
            forceMemoryMode = true,
            peekGuide = false,
            queue = queue.drop(1),
            queueIndex = 0,
            queueTotal = queue.size,
        )
        playCharacterVoice(first.character)
    }
    fun peekCharacterGuide() {
        val current = _activeScreen.value as? ActiveScreen.CharacterDrawing ?: return
        _activeScreen.value = current.copy(peekGuide = true)
    }
    fun advanceCharacterOrFinish() {
        val current = _activeScreen.value as? ActiveScreen.CharacterDrawing ?: return
        val next = current.queue.firstOrNull()
        if (next == null) {
            exitCharacterDrawing()
            return
        }
        _activeScreen.value = ActiveScreen.CharacterDrawing(
            character = next,
            completedStrokes = 0,
            isCompleted = false,
            completedReps = 0,
            requiredReps = 1,
            forceMemoryMode = current.forceMemoryMode,
            peekGuide = false,
            queue = current.queue.drop(1),
            queueIndex = current.queueIndex + 1,
            queueTotal = current.queueTotal,
        )
        playCharacterVoice(next.character)
    }
    fun onStrokeCompleted(strokeIndex: Int) {
        val current = _activeScreen.value as? ActiveScreen.CharacterDrawing ?: return
        val character = current.character
        val nextStrokes = current.completedStrokes + 1
        val isFinished = nextStrokes >= character.strokes.size
        if (isFinished) {
            val nextReps = (current.completedReps + 1).coerceAtMost(current.requiredReps)
            val nowMastered = nextReps >= current.requiredReps
            if (soundOn()) {
                if (nowMastered) audioPlayer.playSparkle() else audioPlayer.playCorrectSound()
            }
            if (hapticsOn()) {
                if (nowMastered) {
                    com.openlingo.app.feedback.Haptics.celebrate(getApplication())
                } else {
                    com.openlingo.app.feedback.Haptics.correct(getApplication())
                }
            }
            viewModelScope.launch {
                repository.markCharacterMastered(character.character, character.scriptType.name)
            }
            _activeScreen.value = current.copy(
                completedStrokes = nextStrokes,
                isCompleted = true,
                completedReps = nextReps,
            )
        } else {
            if (soundOn()) audioPlayer.playCorrectSound()
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.tick(getApplication())
            _activeScreen.value = current.copy(
                completedStrokes = nextStrokes,
            )
        }
    }
    fun traceCharacterAgain() {
        val current = _activeScreen.value as? ActiveScreen.CharacterDrawing ?: return
        _activeScreen.value = current.copy(
            completedStrokes = 0,
            isCompleted = false,
            peekGuide = false,
        )
    }
    fun exitCharacterDrawing() {
        audioPlayer.stopVoice()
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
        session.isInCheckpoint = true
        session.checkpointLevel = level
        session.checkpointCourseId = resolvedCourseId
        session.checkpointCorrect = 0
        session.checkpointMissedIds = emptyList()
        session.sessionStartJob?.cancel()
        session.gradingJob?.cancel()
        session.gradingJob = null
        session.gradingChallengeId = -1
        session.sessionStartJob = viewModelScope.launch {
            // Determine unit IDs for this level
            val unitIds = getUnitIdsForLevel(resolvedCourseId, level)
            if (unitIds.isEmpty()) {
                session.isInCheckpoint = false
                _placementError.value = "No questions are available for this level right now"
                return@launch
            }
            val heldOut = repository.getHeldOutChallengesForUnits(unitIds)
                .filter { it.challenge.type != ChallengeType.INTRO }
                .shuffled()
            val heldOutIds = heldOut.map { it.challenge.id }.toSet()
            val taught = repository.getChallengesForUnits(unitIds)
                .filter { it.challenge.type != ChallengeType.INTRO && it.challenge.id !in heldOutIds }
                .shuffled()
            if (heldOut.isEmpty() && taught.isEmpty()) {
                session.isInCheckpoint = false
                _placementError.value = "No questions are available for this level right now"
                return@launch
            }
            // Every held-out item is included; taught items top the session up to the cap.
            val sample = (heldOut + taught.take((MAX_CHECKPOINT_CHALLENGES - heldOut.size).coerceAtLeast(0)))
                .shuffled()
                .map { ExerciseQuizRules.withShuffledOptions(it) }
            session.isInPracticeSession = true
            session.challenges = sample
            session.pointsAccumulated = 0
            session.mistakes = 0
            session.combo = 0
            val firstChallenge = sample[0]
            autoPlayChallengeAudio(firstChallenge)
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = -1,
                challengeIndex = 0,
                totalChallenges = sample.size,
                currentChallenge = firstChallenge,
                isAssessment = true,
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
        session.checkpointCourseId = courseId
        session.checkpointLevel = "Placement"
        session.checkpointCorrect = 0
        session.checkpointMissedIds = emptyList()

        session.sessionStartJob?.cancel()
        session.gradingJob?.cancel()
        session.gradingJob = null
        session.gradingChallengeId = -1
        session.sessionStartJob = viewModelScope.launch {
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
            val shuffledSample = sample.map { ExerciseQuizRules.withShuffledOptions(it) }
            session.isInPracticeSession = true
            session.isInCheckpoint = true
            session.challenges = shuffledSample
            session.pointsAccumulated = 0
            session.mistakes = 0
            session.combo = 0
            val first = shuffledSample[0]
            autoPlayChallengeAudio(first)
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = -1,
                challengeIndex = 0,
                totalChallenges = shuffledSample.size,
                currentChallenge = first,
                isAssessment = true,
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
            repository.getChallengesForUnits(getUnitIdsForLevel(courseId, level))
                .filter { it.challenge.type != ChallengeType.INTRO }
                .shuffled()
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
    fun applyPlacementScore(correct: Int, total: Int, navigateToMap: Boolean = true) {
        if (applyingPlacement) return
        applyingPlacement = true
        val courseId = session.checkpointCourseId
        viewModelScope.launch {
            try {
                val outcome = placementOutcome(courseId, correct, total)
                if (outcome.units.isNotEmpty()) {
                    repository.completeChallengesUpToUnit(outcome.units)
                }
                val userId = userProgress.value?.userId ?: "guest_local"
                when (outcome.label) {
                    "B1" -> {
                        repository.saveCheckpointScore(userId, courseId, "A1", correct, total)
                        repository.saveCheckpointScore(userId, courseId, "A2", correct, total)
                    }
                    "A2", "N4" -> {
                        val bypassedBand = if (courseId == 2) "N5" else "A1"
                        repository.saveCheckpointScore(userId, courseId, bypassedBand, correct, total)
                    }
                }
                if (courseId == 2 && (outcome.label == "N4" || outcome.label == "mid-N5")) {
                    repository.recordKanaMasteryForLesson(200)
                    repository.recordKanaMasteryForLesson(201)
                }
                repository.setOnboardingSeen()
                refreshProfileStats()
                com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
                if (navigateToMap) {
                    _activeScreen.value = ActiveScreen.LessonMap
                }
            } finally {
                applyingPlacement = false
            }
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
            ResumeSessionStore.KIND_LESSON -> viewModelScope.launch {
                // Wait for profile/initial seeding on cold upgrade before loading the lesson.
                repository.getUserProgress().filterNotNull().first()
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
        session.isInPracticeSession = false
        session.isInCheckpoint = false
        session.isReviewingMistakes = false
        session.retryQueue.clear()
        session.sessionStartJob?.cancel()
        session.gradingJob?.cancel()
        session.gradingJob = null
        session.gradingChallengeId = -1
        session.sessionStartJob = viewModelScope.launch {
            val challenges = repository.getChallengesForLesson(lessonId)
            if (challenges.isEmpty()) {
                // The placement-error channel doubles as the generic session-start toast.
                _placementError.value = "This lesson has no challenges yet"
                return@launch
            }
            val shuffledChallenges = challenges.map { ExerciseQuizRules.withShuffledOptions(it) }
            session.challenges = shuffledChallenges
            session.pointsAccumulated = 0
            session.mistakes = 0
            session.combo = 0
            val firstChallenge = shuffledChallenges[0]
            autoPlayChallengeAudio(firstChallenge)
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = lessonId,
                challengeIndex = 0,
                totalChallenges = shuffledChallenges.size,
                currentChallenge = firstChallenge,
            )
            resumeStore.save(ResumeSessionStore.KIND_LESSON, lessonId.toString())
        }
    }

    fun startMistakePractice() {
        // Defensive: a practice session is not a checkpoint, however the learner
        // arrived here (an abandoned placement run used to leave the flag set).
        session.isInCheckpoint = false
        session.isReviewingMistakes = false
        session.retryQueue.clear()
        session.sessionStartJob?.cancel()
        session.gradingJob?.cancel()
        session.gradingJob = null
        session.gradingChallengeId = -1
        session.sessionStartJob = viewModelScope.launch {
            val challenges = repository.getMistakeChallenges(userProgress.value?.activeCourseId ?: 1)
            if (challenges.isNotEmpty()) {
                val shuffledChallenges = challenges.map { ExerciseQuizRules.withShuffledOptions(it) }
                session.isInPracticeSession = true
                session.challenges = shuffledChallenges
                session.pointsAccumulated = 0
                session.mistakes = 0
                session.combo = 0
                val firstChallenge = shuffledChallenges[0]
                autoPlayChallengeAudio(firstChallenge)
                _activeScreen.value = ActiveScreen.Exercise(
                    lessonId = -1,
                    challengeIndex = 0,
                    totalChallenges = shuffledChallenges.size,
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
        if (option != null && ExerciseQuizRules.shouldPronounceOptionOnTap(
                challenge = current.currentChallenge.challenge,
                option = option,
                isJapanese = isJapanese,
                isChecked = false,
            )
        ) {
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
        if (option != null && ExerciseQuizRules.shouldPronounceOptionOnTap(
                challenge = current.currentChallenge.challenge,
                option = option,
                isJapanese = isJapanese,
                isChecked = false,
            )
        ) {
            pronounceOption(option)
        }
        _activeScreen.value = current.copy(
            selectedWordTileIds = current.selectedWordTileIds + optionId
        )
    }

    fun selectPairTile(optionId: Int) {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        if (current.feedback != null) return
        if (session.gradingChallengeId == current.currentChallenge.challenge.id) return
        if (current.matchedPairIds.contains(optionId)) return

        val option = current.currentChallenge.options.find { it.id == optionId }
        val isJapanese = userProgress.value?.activeCourseId == 2
        if (option != null && ExerciseQuizRules.shouldPronounceOptionOnTap(
                challenge = current.currentChallenge.challenge,
                option = option,
                isJapanese = isJapanese,
                isChecked = false,
            )
        ) {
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
        val isPlacement = session.isInCheckpoint && session.checkpointLevel == "Placement"
        val options = current.currentChallenge.options
        if (MatchPairs.isPair(options, firstId, optionId)) {
            val challengeId = current.currentChallenge.challenge.id
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.tick(getApplication())
            val nextMatched = current.matchedPairIds + setOf(firstId, optionId)
            val allMatched = MatchPairs.isComplete(options, nextMatched)
            val updatedScreen = current.copy(
                selectedPairFirstId = null,
                matchedPairIds = nextMatched,
                pairMissHint = null,
                feedback = null,
            )
            _activeScreen.value = updatedScreen
            if (allMatched) {
                session.gradingChallengeId = challengeId
                session.gradingJob?.cancel()
                session.gradingJob = viewModelScope.launch {
                    try {
                        val result = repository.submitAnswer(
                            challengeId,
                            isCorrect = true,
                            isPractice = session.isInPracticeSession,
                            isPlacement = isPlacement,
                        )
                        session.recordCheckpointAnswer(challengeId, isCorrect = true)
                        val pointsGained = (result as? AnswerResult.Correct)?.pointsGained ?: 0
                        val streakRepaired = (result as? AnswerResult.Correct)?.streakRepaired ?: false
                        session.pointsAccumulated += pointsGained
                        if (pointsGained > 0) {
                            session.combo += 1
                        }
                        if (soundOn()) audioPlayer.playCorrectSound()
                        if (hapticsOn()) com.openlingo.app.feedback.Haptics.correct(getApplication())
                        if (streakRepaired) {
                            android.widget.Toast.makeText(
                                getApplication(),
                                "Streak repaired! 🔥",
                                android.widget.Toast.LENGTH_LONG,
                            ).show()
                        }
                        applyFeedback(
                            updatedScreen,
                            FeedbackState.Correct(
                                pointsGained = pointsGained,
                                combo = session.combo,
                                streakRepaired = streakRepaired,
                            ),
                        )
                        com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
                    } finally {
                        if (session.gradingChallengeId == challengeId) session.gradingChallengeId = -1
                    }
                }
            }
        } else {
            val isAssessment = session.isInCheckpoint
            val nextMissCount = current.pairMissCount + 1
            // In regular lessons and practice, forgive the very first mis-tap on a
            // board so one slip doesn't book a mistake and force a full-board replay.
            val chargeMiss = !current.pairMissCharged && (isAssessment || nextMissCount >= 2)
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.incorrect(getApplication())
            _activeScreen.value = current.copy(
                selectedPairFirstId = null,
                pairMissCount = nextMissCount,
                pairMissCharged = current.pairMissCharged || chargeMiss,
                pairMissHint = if (chargeMiss || current.pairMissCharged) {
                    "Not a pair — try another tile."
                } else {
                    "Not a pair — try again (one free miss left)."
                },
            )
            // A board is one challenge: the first charged wrong pair books the miss once;
            // later mis-taps only clear the selection.
            if (chargeMiss) {
                session.recordCheckpointAnswer(current.currentChallenge.challenge.id, isCorrect = false)
                if (!session.isInPracticeSession && !session.isInCheckpoint) {
                    val missed = current.currentChallenge
                    if (session.retryQueue.none { it.challenge.id == missed.challenge.id }) {
                        session.retryQueue.add(missed)
                    }
                    session.mistakes += 1
                    session.combo = 0
                }
                viewModelScope.launch {
                    repository.submitAnswer(
                        current.currentChallenge.challenge.id,
                        isCorrect = false,
                        isPractice = session.isInPracticeSession,
                        isPlacement = isPlacement,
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
        val option = current.currentChallenge.options.find { it.id == optionId }
        val isJapanese = userProgress.value?.activeCourseId == 2
        if (option != null && ExerciseQuizRules.shouldPronounceOptionOnTap(
                challenge = current.currentChallenge.challenge,
                option = option,
                isJapanese = isJapanese,
                isChecked = false,
            )
        ) {
            pronounceOption(option)
        }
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
            advanceFromExercise(current)
            return
        }
        if (session.gradingChallengeId == challenge.id) return

        val attempt = ExerciseGrader.grade(current) ?: return
        val isCorrect = attempt.isCorrect
        val correctSolution = attempt.correctSolution
        val hint = attempt.hint

        // Latch only now that grading will actually run: the branches above
        // return before launch, and latching there made every later check for
        // this challenge a silent no-op (feedback never arrived).
        session.gradingChallengeId = challenge.id
        session.gradingJob?.cancel()
        session.gradingJob = viewModelScope.launch {
            try {
            // A recovery-round miss carries no further charge: it is still recorded
            // for the persistent review list, and that is the whole cost.
            // A recovery-round *correct* answer is graded normally, so the challenge it
            // recovers is marked complete and the lesson it belongs to can finish.
            val isPracticeWrite = session.isInPracticeSession || (session.isReviewingMistakes && !isCorrect)
            val isPlacementWrite = session.isInCheckpoint && session.checkpointLevel == "Placement"
            when (val result = repository.submitAnswer(current.currentChallenge.challenge.id, isCorrect, isPractice = isPracticeWrite, isPlacement = isPlacementWrite)) {
                is AnswerResult.Correct -> {
                    session.recordCheckpointAnswer(current.currentChallenge.challenge.id, isCorrect = true)
                    if (soundOn()) audioPlayer.playCorrectSound()
                    session.pointsAccumulated += result.pointsGained
                    if (result.pointsGained > 0) {
                        session.combo += 1
                    }
                    if (result.streakRepaired) {
                        android.widget.Toast.makeText(
                            getApplication(),
                            "Streak repaired! 🔥",
                            android.widget.Toast.LENGTH_LONG,
                        ).show()
                    }
                    applyFeedback(
                        current,
                        FeedbackState.Correct(result.pointsGained, session.combo, result.streakRepaired),
                    )
                }
                is AnswerResult.Incorrect -> {
                    session.recordCheckpointAnswer(current.currentChallenge.challenge.id, isCorrect = false)
                    // A miss in a lesson is replayed before the lesson can finish, and a
                    // miss inside the recovery round is replayed again: the loop ends
                    // only when the learner clears it. Dedup keeps a challenge queued
                    // once however many times it is missed.
                    if (!session.isInPracticeSession && !session.isInCheckpoint) {
                        val missed = current.currentChallenge
                        if (session.retryQueue.none { it.challenge.id == missed.challenge.id }) {
                            session.retryQueue.add(missed)
                        }
                    }
                    if (soundOn()) audioPlayer.playIncorrectSound()
                    if (hapticsOn()) com.openlingo.app.feedback.Haptics.incorrect(getApplication())
                    session.mistakes += 1
                    session.combo = 0
                    applyFeedback(
                        current,
                        FeedbackState.Incorrect(correctSolution, challenge.ruleText, hint),
                    )
                }
            }
            com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
            } finally {
                if (session.gradingChallengeId == challenge.id) session.gradingChallengeId = -1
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

        /** Skips a LISTEN challenge when the learner can't listen right now (0 XP, never a mistake). */
    fun skipListeningChallenge(expectedChallengeId: Int) {
        val current = _activeScreen.value as? ActiveScreen.Exercise ?: return
        val challenge = current.currentChallenge.challenge
        if (challenge.type != ChallengeType.LISTEN || current.feedback != null) return
        if (challenge.id != expectedChallengeId) return
        if (!session.isInPracticeSession && !session.isInCheckpoint) {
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

        if (nextIndex < session.challenges.size) {
            val nextChallenge = session.challenges[nextIndex]
            autoPlayChallengeAudio(nextChallenge)
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = current.lessonId,
                challengeIndex = nextIndex,
                totalChallenges = session.challenges.size,
                currentChallenge = nextChallenge,
                isAssessment = current.isAssessment,
                isReviewingMistakes = session.isReviewingMistakes,
            )
        } else if (session.isInCheckpoint) {
            // Checkpoint done — show results now so a second CONTINUE tap cannot
            // re-enter this flow, then persist in the background.
            session.isInCheckpoint = false
            session.isInPracticeSession = false
            val total = session.challenges.size
            val correct = session.checkpointCorrect
            val missedIds = session.checkpointMissedIds
            val level = session.checkpointLevel
            val courseId = session.checkpointCourseId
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
            if (level == "Placement") {
                // Persist placement immediately so process kill on the result screen
                // cannot lose the learner's placement unlock.
                applyPlacementScore(correct, total, navigateToMap = false)
            } else {
                viewModelScope.launch {
                    val userId = userProgress.value?.userId ?: "guest_local"
                    repository.saveCheckpointScore(userId, courseId, level, correct, total)
                    if (missedIds.isNotEmpty()) {
                        repository.queueMistakes(missedIds)
                    }
                    com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
                }
            }
        } else if (session.isInPracticeSession) {
            // Practice session done — back to Practice tab, no lesson credit.
            session.isInPracticeSession = false
            audioPlayer.stopVoice()
            if (soundOn()) audioPlayer.playCorrectSound()
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.correct(getApplication())
            refreshProfileStats()
            _activeScreen.value = ActiveScreen.LessonMap
            _currentTab.value = MainTab.Practice
            com.openlingo.app.widget.OpenLingoWidgetProvider.updateAll(getApplication())
        } else if (session.retryQueue.isNotEmpty()) {
            // The pass ended with misses: replay them as a "Review what you missed"
            // round instead of finishing. A miss in that round is queued again,
            // so this repeats until the learner clears the queue. Reached only for an
            // ordinary lesson — the checkpoint and practice branches above returned for
            // their own sessions.
            val review = session.retryQueue.toList().map { ExerciseQuizRules.withShuffledOptions(it) }
            session.retryQueue.clear()
            session.isReviewingMistakes = true
            session.challenges = review
            val first = review.first()
            autoPlayChallengeAudio(first)
            _activeScreen.value = ActiveScreen.Exercise(
                lessonId = current.lessonId,
                challengeIndex = 0,
                totalChallenges = review.size,
                currentChallenge = first,
                isReviewingMistakes = true,
            )
        } else {
            // Regular lesson completed. Show the screen synchronously so a second
            // CONTINUE tap cannot award the perfect bonus twice.
            session.isReviewingMistakes = false
            audioPlayer.stopVoice()
            if (soundOn()) audioPlayer.playFanfare()
            if (hapticsOn()) com.openlingo.app.feedback.Haptics.celebrate(getApplication())
            refreshProfileStats()
            // A finished lesson leaves nothing to resume; drop any pending ticket.
            resumeStore.clear()
            val bonus = if (session.mistakes == 0) LocalProgressRepository.PERFECT_BONUS else 0
            _activeScreen.value = ActiveScreen.LessonComplete(
                lessonId = current.lessonId,
                pointsGained = session.pointsAccumulated + bonus,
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
        _activeScreen.value = ActiveScreen.LessonMap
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
     * placement run used to keep `session.isInCheckpoint` set, so the next ordinary lesson
     * ended in the checkpoint branch and its CONTINUE granted a placement unlock
     * for a test the learner never finished.
     */
    fun exitExercise() {
        audioPlayer.stopVoice()
        session.sessionStartJob?.cancel()
        session.gradingJob?.cancel()
        session.gradingJob = null
        session.gradingChallengeId = -1
        session.isInCheckpoint = false
        session.isInPracticeSession = false
        session.isReviewingMistakes = false
        session.retryQueue.clear()
        // Deliberately leaving must not resurrect the session on next launch.
        resumeStore.clear()
        _activeScreen.value = ActiveScreen.LessonMap
    }

    override fun onCleared() {
        super.onCleared()
        audioPlayer.release()
    }

}
