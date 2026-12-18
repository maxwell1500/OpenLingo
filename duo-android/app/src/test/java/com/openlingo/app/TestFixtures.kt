package com.openlingo.app

import com.openlingo.app.data.local.curriculum.AdvancedCurriculumData
import com.openlingo.app.data.local.curriculum.BaseCurriculumData
import com.openlingo.app.data.local.curriculum.B1CurriculumData
import com.openlingo.app.data.local.curriculum.ExpandedCurriculumData
import com.openlingo.app.data.local.curriculum.JapaneseN4CurriculumData
import com.openlingo.app.data.local.curriculum.JapaneseN4ReadingData
import com.openlingo.app.data.local.curriculum.JapaneseN4VocabData
import com.openlingo.app.data.local.curriculum.JapaneseN5ReadingData
import com.openlingo.app.data.local.curriculum.JapaneseExampleSentences
import com.openlingo.app.data.local.curriculum.JapaneseN2VocabData
import com.openlingo.app.data.local.curriculum.JapaneseN3ExtensionVocabData
import com.openlingo.app.data.local.curriculum.JapaneseN3GrowthVocabData
import com.openlingo.app.data.local.curriculum.JapaneseN3VocabData
import com.openlingo.app.data.local.curriculum.JapaneseN5VocabData
import com.openlingo.app.data.local.curriculum.LatinAmericanSpanishData
import com.openlingo.app.data.local.curriculum.SpanishA1A2VocabData
import com.openlingo.app.data.local.curriculum.SpanishA2GrammarData
import com.openlingo.app.data.local.curriculum.SpanishB1GrammarData
import com.openlingo.app.data.local.curriculum.SpanishB1ReadingData
import com.openlingo.app.data.local.curriculum.SpanishB1VocabData
import com.openlingo.app.data.local.curriculum.SpanishB2ExtensionVocabData
import com.openlingo.app.data.local.curriculum.SpanishB2StretchVocabData
import com.openlingo.app.data.local.curriculum.SpanishB2VocabData
import com.openlingo.app.data.local.curriculum.SpanishReadingA1A2Data
import com.openlingo.app.data.local.curriculum.SpanishReadingA1A2MoreData
import com.openlingo.app.data.local.curriculum.UnitPayload
import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.data.local.OpenLingoDatabase
import com.openlingo.app.data.repository.LocalProgressRepository
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.junit.Assert.assertTrue

/**
 * The bundled curriculum, in one place.
 *
 * Every corpus-walking test used to re-list the eight payload properties itself.
 * Adding or dropping a curriculum file meant editing five files, and forgetting
 * one left that file's tests silently skipping the new content — the exact
 * failure class the suite exists to hunt. One list, imported everywhere.
 */
object Corpus {
    private val japaneseExamples by lazy {
        File("src/main/assets/curriculum/japanese-examples.tsv").bufferedReader(Charsets.UTF_8).use(JapaneseExampleSentences::read)
    }

    private val basePayloads: List<UnitPayload> =
        BaseCurriculumData.spanishBaseUnits +
            BaseCurriculumData.japaneseBaseUnits +
        ExpandedCurriculumData.spanishExpandedUnits +
            ExpandedCurriculumData.japaneseExpandedUnits +
            AdvancedCurriculumData.spanishAdvancedUnits +
            AdvancedCurriculumData.japaneseAdvancedUnits +
            B1CurriculumData.spanishA2Units +
            B1CurriculumData.spanishB1Units +
            B1CurriculumData.japaneseN4Units +
            JapaneseN4CurriculumData.japaneseN4ExtensionUnits +
            SpanishB2VocabData.spanishB2Units +
            SpanishB2ExtensionVocabData.spanishB2ExtensionUnits +
            SpanishB2StretchVocabData.spanishB2StretchUnits +
            JapaneseN3VocabData.japaneseN3Units.map { JapaneseExampleSentences.attach(it, japaneseExamples) } +
            JapaneseN3ExtensionVocabData.japaneseN3ExtensionUnits.map { JapaneseExampleSentences.attach(it, japaneseExamples) } +
            JapaneseN3GrowthVocabData.japaneseN3GrowthUnits.map { JapaneseExampleSentences.attach(it, japaneseExamples) } +
            JapaneseN2VocabData.japaneseN2Units.map { JapaneseExampleSentences.attach(it, japaneseExamples) }

    /** The live corpus tests validate: the base payloads plus supplemental reading content. */
    val allPayloads: List<UnitPayload> by lazy {
        val supplementalByUnit = (SpanishReadingA1A2Data.payloads + SpanishA1A2VocabData.payloads +
            SpanishReadingA1A2MoreData.payloads + SpanishA2GrammarData.payloads +
            SpanishB1VocabData.payloads + SpanishB1ReadingData.payloads + SpanishB1GrammarData.payloads +
            JapaneseN5VocabData.payloads.map { JapaneseExampleSentences.attach(it, japaneseExamples) } + JapaneseN5ReadingData.payloads +
            JapaneseN4VocabData.payloads.map { JapaneseExampleSentences.attach(it, japaneseExamples) } + JapaneseN4ReadingData.payloads)
            .groupBy { it.unitId }
        val spanish = basePayloads.map { payload ->
            val extra = supplementalByUnit[payload.unit.id] ?: return@map payload
            payload.copy(
                lessons = payload.lessons + extra.flatMap { it.lessons },
                challenges = payload.challenges + extra.flatMap { it.challenges },
                options = payload.options + extra.flatMap { it.options },
                passages = payload.passages + extra.flatMap { it.passages },
            )
        }
        spanish + LatinAmericanSpanishData.payloads
    }
}

/**
 * The audio files the APK actually bundles, in one place.
 *
 * Walking `src/main/assets/audio` was copy-pasted into four tests; a new
 * audio-referencing surface had to re-add the check by hand. Walked once, lazily.
 */
object AudioAssets {
    private val root = File("src/main/assets/audio")
    val available: Set<String> by lazy {
        root.walkTopDown()
            .filter { it.isFile }
            .map { it.relativeTo(root).invariantSeparatorsPath }
            .toSet()
    }

    /** Fails on any referenced clip whose full language/file path is not in the bundle. */
    fun assertAllExist(referenced: List<String>) {
        assertTrue("no audio referenced at all", referenced.isNotEmpty())
        referenced.forEach { src ->
            assertTrue("audio source does not point into bundled assets: $src", src.startsWith("asset:///audio/"))
            val relative = src.removePrefix("asset:///audio/")
            assertTrue("missing audio asset for $src", relative in available)
        }
    }
}

/**
 * The insert preamble every ViewModel-level corpus test writes by hand:
 * clear, course → unit → lesson → challenges → options, then a progress reset
 * and the mute of sound and haptics. Three copies existed; one lives here so
 * they cannot drift.
 */
internal suspend fun OpenLingoDatabase.seedOneLessonCorpus(
    course: CourseEntity,
    unit: UnitEntity,
    lesson: LessonEntity,
    challenges: List<ChallengeEntity>,
    options: List<ChallengeOptionEntity>,
    repository: LocalProgressRepository,
) = withContext(Dispatchers.IO) {
    clearAllTables()
    courseDao().insertCourses(listOf(course))
    courseDao().insertUnits(listOf(unit))
    courseDao().insertLessons(listOf(lesson))
    lessonDao().insertChallenges(challenges)
    lessonDao().insertOptions(options)
    repository.resetAllProgress()
    repository.setSoundEnabled(false)
    repository.setHapticsEnabled(false)
}
