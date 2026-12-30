package com.openlingo.app.ui

import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.UnitWithLessons
import com.openlingo.app.data.local.entities.UserProgressEntity
import com.openlingo.app.data.repository.ChallengeWithOptions
import com.openlingo.app.data.repository.DailyQuest
import com.openlingo.app.data.repository.LocalProgressRepository
import com.openlingo.app.grammar.drills.StructureDrill
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.flow.stateIn

/** Repository-backed flows for the active course; read-only view state split out of MainViewModel (F16). */
@OptIn(ExperimentalCoroutinesApi::class)
internal class LearnerContentState(
    private val repository: LocalProgressRepository,
    private val scope: CoroutineScope,
    private val activeScreen: StateFlow<ActiveScreen>,
) {
    val userProgress: StateFlow<UserProgressEntity?> = repository.getUserProgress()
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), null)

    val courses: StateFlow<List<CourseEntity>> = repository.getAllCourses()
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

    val unitsWithLessons: StateFlow<List<UnitWithLessons>> = userProgress
        .flatMapLatest { progress ->
            val courseId = progress?.activeCourseId ?: 1
            repository.getUnitsWithLessonsForCourse(courseId)
        }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

    /**
     * The active course's lesson-path challenges, loaded once and shared by every
     * derivation below (rule texts, drill counts, unit vocabulary, unlocked words).
     * Uses SharingStarted.Lazily so backgrounding >5s doesn't reload the corpus.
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
        .stateIn(scope, SharingStarted.Lazily, emptyList())

    private val courseChallengeIdSet: StateFlow<Set<Int>> = courseChallenges
        .map { challenges -> challenges.map { it.challenge.id }.toSet() }
        .stateIn(scope, SharingStarted.Lazily, emptySet())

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
        .stateIn(scope, SharingStarted.Lazily, emptyMap())
    val completedChallengeIds: StateFlow<List<Int>> = repository.getCompletedChallengeIds()
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())
    /** Null until the saved completion history has loaded from Room. */
    val completedLessonIds: StateFlow<Set<Int>?> = repository.getCompletedLessonIds()
        .map { it.toSet() as Set<Int>? }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), null)

    val courseComplete: StateFlow<Boolean> = combine(
        unitsWithLessons,
        completedLessonIds,
    ) { units, completed ->
        val done = completed ?: return@combine false
        val coreLessonIds = units
            .flatMap { it.lessons }
            .filterNot { com.openlingo.app.ui.screens.isSupplementalLesson(it.title) }
            .map { it.id }
        coreLessonIds.isNotEmpty() && coreLessonIds.all { done.contains(it) }
    }.stateIn(scope, SharingStarted.WhileSubscribed(5000), false)



    /** Full mastery rows keyed by character (for status, due review, and Memory Run). */
    val characterMasteryMap: StateFlow<Map<String, com.openlingo.app.data.local.entities.CharacterMasteryEntity>> =
        repository.getCharacterMastery()
            .map { list -> list.associateBy { it.character } }
            .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyMap())

    /**
     * Tracing attempts recorded per character. Lesson-awarded rows carry
     * `attempts == 0` (SEEN, not yet traced); tracing mastery requires
     * [REQUIRED_CHARACTER_TRACES] completed tracings.
     */
    val characterTraceCounts: StateFlow<Map<String, Int>> = characterMasteryMap
        .map { map -> map.mapValues { it.value.attempts } }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val masteredCharacters: StateFlow<Set<String>> = characterMasteryMap
        .map { map ->
            map.filter { it.value.attempts >= REQUIRED_CHARACTER_TRACES }.keys
        }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptySet())

    /**
     * The active course's review queue, scoped the same way the lesson path is
     * (see [unitsWithLessons]): switching course switches which misses show.
     */
    val mistakes: StateFlow<List<com.openlingo.app.data.local.entities.MistakeEntry>> = userProgress
        .flatMapLatest { progress ->
            repository.getMistakes(progress?.activeCourseId ?: 1)
        }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

    val exerciseTypeStats: StateFlow<List<com.openlingo.app.data.local.entities.ExerciseTypeStatsEntity>> =
        repository.getExerciseTypeStats()
            .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val courseLanguage: StateFlow<String> = userProgress
        .map { progress ->
            when (progress?.activeCourseId) {
                2 -> "ja"
                3 -> "es_mx"
                else -> "es"
            }
        }
        .distinctUntilChanged()
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), "es")

    private val dueCards: StateFlow<List<com.openlingo.app.data.local.entities.VocabScheduleEntity>> =
        courseLanguage
            .flatMapLatest { language -> repository.getDueVocab(language) }
            .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val allCards: StateFlow<List<com.openlingo.app.data.local.entities.VocabScheduleEntity>> =
        courseLanguage
            .flatMapLatest { language -> repository.getAllVocab(language) }
            .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())


    /**
     * WI-11: the offline dictionary, built per active course from the tables already on the
     * device. Empty until it loads, and an empty dictionary declines every lookup, so a sheet
     * can never open on a half-built index. Uses SharingStarted.Lazily so backgrounding >5s
     * does not rebuild the index.
     */
    val dictionary: StateFlow<com.openlingo.app.dictionary.Dictionary> = userProgress
        .mapNotNull { it?.activeCourseId }
        .distinctUntilChanged()
        .flatMapLatest { courseId ->
            flow {
                unitsWithLessons.first { units ->
                    units.isNotEmpty() && units.first().unit.courseId == courseId
                }
                emit(repository.loadDictionary(courseId))
            }
        }
        .stateIn(scope, SharingStarted.Lazily, com.openlingo.app.dictionary.Dictionary.EMPTY)

    /** The headwords each unit teaches, keyed by unit id. */
    private val wordsByUnit: StateFlow<Map<Int, List<UnitWord>>> =
        combine(unitsWithLessons, courseChallenges) { units, challenges ->
            UnitVocabularyIndex.wordsByUnit(challenges, units)
        }
        .stateIn(scope, SharingStarted.Lazily, emptyMap())

    private val openUnitId: StateFlow<Int?> = activeScreen
        .map { (it as? ActiveScreen.UnitVocabulary)?.unitId }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), null)

    private val openDrillUnitId: StateFlow<Int?> = activeScreen
        .map { (it as? ActiveScreen.GrammarDrills)?.unitId }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), null)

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
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

    /**
     * Words the open unit teaches. See [UnitVocabularyIndex] for why the unit grouping
     * is derived from the corpus rather than stored, and why the FSRS review schedule
     * does not gate it; a unit that teaches no indexable term shows the empty state.
     */
    val unitVocabulary: StateFlow<List<UnitWord>> =
        combine(openUnitId, wordsByUnit) { unitId, words ->
            if (unitId == null) emptyList() else words[unitId].orEmpty()
        }.stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** Word count per unit, for the unit header affordance. */
    val unitVocabCounts: StateFlow<Map<Int, Int>> =
        wordsByUnit
            .map { UnitVocabularyIndex.countsByUnit(it) }
            .stateIn(scope, SharingStarted.Lazily, emptyMap())

    /** Completed challenge IDs scoped to the active course; avoids recomputing on other courses. */
    private val courseCompletedChallengeIds: StateFlow<Set<Int>> =
        combine(courseChallengeIdSet, completedChallengeIds) { courseIds, completed ->
            completed.filterTo(mutableSetOf()) { it in courseIds }
        }
            .distinctUntilChanged()
            .stateIn(scope, SharingStarted.Lazily, emptySet())

    /** Course-scoped completed challenge count for Profile achievements. */
    val courseCompletedChallengeCount: StateFlow<Int> = courseCompletedChallengeIds
        .map { it.size }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), 0)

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
        combine(unitsWithLessons, courseChallenges, courseCompletedChallengeIds) { units, challenges, completed ->
            LearnerVocabulary.wordsMet(units, challenges, completed)
        }.stateIn(scope, SharingStarted.Lazily, emptyList())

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
            .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

    val dueVocabCount: StateFlow<Int> = dueVocab
        .map { it.size }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), 0)

    /** The whole review deck for this learner, not the whole schedule table. */
    val allVocab: StateFlow<List<com.openlingo.app.data.local.entities.VocabScheduleEntity>> =
        combine(allCards, unlockedWords) { cards, met -> LearnerReview.cardsMet(cards, met) }
            .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyList())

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
        .stateIn(scope, SharingStarted.Lazily, emptyMap())


    /** Latest formal skills/mock scores for the active course, keyed like "B1:READING". */
    val skillBandScores: StateFlow<Map<String, com.openlingo.app.data.local.entities.CheckpointScoreEntity>> = userProgress
        .flatMapLatest { p -> repository.observeSkillBandScores(p?.userId ?: "guest_local", p?.activeCourseId ?: 1) }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyMap())


    val dailyQuest: StateFlow<DailyQuest> = repository.getDailyQuest()
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), DailyQuest(0, 30))

    /** Best-ever mastery stars per band of the active course, derived from stored attempts. */
    val checkpointStars: StateFlow<Map<String, Int>> = userProgress
        .flatMapLatest { p -> repository.observeLevelScores(p?.userId ?: "guest_local", p?.activeCourseId ?: 1) }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), emptyMap())

    /** Latest persisted local skills-check snapshot for the active course. */
    val skillCheckScore: StateFlow<com.openlingo.app.data.local.entities.CheckpointScoreEntity?> = userProgress
        .flatMapLatest { p ->
            repository.observeSkillCheckScore(p?.userId ?: "guest_local", p?.activeCourseId ?: 1)
        }
        .stateIn(scope, SharingStarted.WhileSubscribed(5000), null)

    /** Course-scoped completed lesson count derived reactively from active units and completions. */
    val completedLessonCount: StateFlow<Int> = combine(
        unitsWithLessons,
        completedLessonIds,
    ) { units, completed ->
        val done = completed ?: return@combine 0
        units.sumOf { unit -> unit.lessons.count { it.id in done } }
    }.stateIn(scope, SharingStarted.WhileSubscribed(5000), 0)

    suspend fun refreshProfileStats() = Unit
}

