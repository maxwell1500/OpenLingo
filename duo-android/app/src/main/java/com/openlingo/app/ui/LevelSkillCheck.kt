package com.openlingo.app.ui

import com.openlingo.app.dictionary.Dictionary
import com.openlingo.app.domain.LevelStars
import java.util.Locale
import kotlin.random.Random

/** One reading-comprehension question sampled from a dialogue. */
data class LevelReadingQuestion(
    val dialogueId: Int,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val dialogueLines: List<DialogueLine> = emptyList(),
)

/** Shuffle the choices while keeping the same correct answer. */
fun LevelReadingQuestion.shuffledOptions(random: Random = Random.Default): LevelReadingQuestion {
    val order = options.indices.shuffled(random)
    return copy(options = order.map { options[it] }, correctIndex = order.indexOf(correctIndex))
}

/** How many questions a fixed-size paper is short of in each section. */
data class SectionReadiness(val missing: Map<String, Int>) {
    val canStart: Boolean get() = missing.isEmpty()
}

/** One dictation question sampled from an unlocked example sentence. */
data class LevelListeningQuestion(
    val term: String,
    val sentence: String,
    val audioSrc: String?,
)

/** One typed-production question sampled from an unlocked word. */
data class LevelWritingQuestion(
    val term: String,
    val gloss: String,
    val audioSrc: String?,
    val accepted: Set<String>,
)

/** One shadowing question sampled from an unlocked example sentence. */
data class LevelSpeakingQuestion(
    val term: String,
    val sentence: String,
    val audioSrc: String?,
)

/** A level skills check: reading + listening + writing + speaking prompts for one band. */
data class LevelSkillCheckData(
    val band: String,
    val reading: List<LevelReadingQuestion>,
    val listening: List<LevelListeningQuestion>,
    val writing: List<LevelWritingQuestion>,
    val speaking: List<LevelSpeakingQuestion>,
) {
    val totalQuestions: Int get() = reading.size + listening.size + writing.size + speaking.size
}

/** Builds and grades the formal per-band skills check and the mixed mock test. */
object LevelSkillCheck {

    const val MOCK_SECTION_SIZE = 3
    const val EXAM_SECTION_SIZE = 6
    const val READING_BANK_LIMIT = 12

    fun currentBand(courseId: Int, stars: Map<String, Int>): String {
        val bands = LevelStars.levelsForCourse(courseId)
        var current = bands.first()
        for (band in bands) {
            if (LevelStars.isBandUnlocked(band, bands, stars)) current = band
        }
        return current
    }

    fun build(
        words: List<UnitWord>,
        dictionary: Dictionary,
        courseId: Int,
        band: String,
        random: Random = Random.Default,
    ): LevelSkillCheckData {
        val bands = LevelStars.levelsForCourse(courseId)
        val bandIndex = bands.indexOf(band).coerceAtLeast(0)
        val eligibleWords = words.filter { it.level == band } + words.filter {
            it.level == null || bands.indexOf(it.level) in 0 until bandIndex
        }
        val reading = DialogueCatalog.forCourseAndLevel(courseId, band)
            .flatMap { dialogue ->
                dialogue.questions.map { q ->
                    val shuffled = q.shuffledOptions(random)
                    LevelReadingQuestion(
                        dialogueId = dialogue.id,
                        prompt = shuffled.prompt,
                        options = shuffled.options,
                        correctIndex = shuffled.correctIndex,
                        dialogueLines = dialogue.lines,
                    )
                }
            }
            .shuffled(random)
            .take(READING_BANK_LIMIT)

        val listPrompts = ListeningPractice.prompts(eligibleWords, dictionary)
            .filter { it.sentence != it.term }
            .shuffled(random)
        val usedTerms = mutableSetOf<String>()
        val listening = mutableListOf<LevelListeningQuestion>()
        for (prompt in listPrompts) {
            if (listening.size >= 6) break
            if (usedTerms.add(prompt.term.trim().lowercase(Locale.ROOT))) {
                listening += LevelListeningQuestion(prompt.term, prompt.sentence, prompt.audioSrc)
            }
        }

        val writing = mutableListOf<LevelWritingQuestion>()
        for (prompt in WritingPractice.prompts(eligibleWords, dictionary).shuffled(random)) {
            if (writing.size >= 6) break
            if (usedTerms.add(prompt.term.trim().lowercase(Locale.ROOT))) {
                writing += LevelWritingQuestion(prompt.term, prompt.gloss, prompt.audioSrc, prompt.accepted)
            }
        }

        val speaking = mutableListOf<LevelSpeakingQuestion>()
        for (prompt in listPrompts) {
            if (speaking.size >= 4) break
            speaking += LevelSpeakingQuestion(prompt.term, prompt.sentence, prompt.audioSrc)
        }

        return LevelSkillCheckData(band, reading, listening, writing, speaking)
    }

    fun readinessOf(reading: Int, listening: Int, writing: Int, required: Int): SectionReadiness {
        val missing = linkedMapOf<String, Int>()
        if (reading < required) missing["reading"] = required - reading
        if (listening < required) missing["listening"] = required - listening
        if (writing < required) missing["writing"] = required - writing
        return SectionReadiness(missing)
    }

    fun mockReadiness(check: LevelSkillCheckData): SectionReadiness =
        readinessOf(check.reading.size, check.listening.size, check.writing.size, MOCK_SECTION_SIZE)

    fun countsLine(reading: Int, listening: Int, writing: Int, required: Int): String =
        "Reading $reading/$required · Listening $listening/$required · Writing $writing/$required"

    internal fun <T> sampleForPaper(items: List<T>, count: Int, random: Random): List<T> =
        items.shuffled(random).take(count)

    /** A fixed short mock paper: 3 questions in each section, shuffled for this attempt. */
    fun mockPaper(check: LevelSkillCheckData, random: Random = Random.Default): LevelSkillCheckData =
        LevelSkillCheckData(
            band = check.band,
            reading = sampleForPaper(check.reading, MOCK_SECTION_SIZE, random)
                .map { it.shuffledOptions(random) },
            listening = sampleForPaper(check.listening, MOCK_SECTION_SIZE, random),
            writing = sampleForPaper(check.writing, MOCK_SECTION_SIZE, random),
            speaking = emptyList(),
        )

    fun gradeTyped(accepted: Set<String>, input: String, allowArticleStrip: Boolean = true): WritingGrade {
        val normalized = WritingPractice.normalize(input)
        if (normalized.isEmpty()) return WritingGrade.EMPTY
        if (normalized in accepted) return WritingGrade.CORRECT
        if (allowArticleStrip && !WritingPractice.hasLeadingArticle(normalized)) {
            if (accepted.any { WritingPractice.stripArticle(it) == normalized }) {
                return WritingGrade.CORRECT
            }
        }
        return WritingGrade.WRONG
    }

    fun gradeListening(question: LevelListeningQuestion, input: String): WritingGrade =
        gradeTyped(setOf(WritingPractice.normalize(question.sentence)), input, allowArticleStrip = false)

    fun percent(correct: Int, total: Int): Int = if (total > 0) (correct * 100) / total else 0

    /** Written-exam style time limit for the mixed mock, in seconds per band. */
    fun mockTimeLimitSeconds(band: String): Int = when (band) {
        "A1", "N5" -> 8 * 60
        "A2", "N4" -> 12 * 60
        "B1", "N3" -> 18 * 60
        "B2" -> 25 * 60
        "N2" -> 30 * 60
        else -> 12 * 60
    }

    fun canDo(band: String, sectionPercent: Int): String = when (band) {
        "A1" -> if (sectionPercent >= 70) "You can handle everyday greetings and simple questions." else "Keep practising greetings and simple questions."
        "A2" -> if (sectionPercent >= 70) "You can manage routine exchanges and everyday information." else "Keep practising routine exchanges and everyday information."
        "B1" -> if (sectionPercent >= 70) "You can deal with most travel situations and explain plans and opinions." else "Keep practising travel situations, plans and opinions."
        "B2" -> if (sectionPercent >= 70) "You can argue and negotiate with a degree of fluency and spontaneity." else "Keep practising argument, negotiation and abstract vocabulary."
        "N5" -> if (sectionPercent >= 70) "You can understand basic Japanese for daily life and introduce yourself." else "Keep practising basic daily Japanese and self-introduction."
        "N4" -> if (sectionPercent >= 70) "You can handle everyday conversation and slow connected speech." else "Keep practising everyday conversation and connected speech."
        "N3" -> if (sectionPercent >= 70) "You can follow news-level speech and discuss familiar topics." else "Keep practising news-level speech and familiar topics."
        "N2" -> if (sectionPercent >= 70) "You can follow extended discussions and explain complex ideas." else "Keep practising extended discussion and complex ideas."
        else -> if (sectionPercent >= 70) "Good progress at this level." else "Keep practising — you are getting there."
    }
}
