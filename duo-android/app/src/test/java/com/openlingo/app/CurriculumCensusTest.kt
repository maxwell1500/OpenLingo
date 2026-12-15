package com.openlingo.app

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.models.ChallengeType
import java.io.File
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Level contract for the "real B1 / N4" curriculum build.
 *
 * Reads the scope contract in `docs/curriculum-scope/` and measures the shipped
 * corpus against it:
 *  - every level in `targets.tsv` must be present and parseable;
 *  - no metric may fall below `baseline.tsv` (the corpus as of Phase 1);
 *  - the kanji scope lists must be well-formed and cumulative;
 *  - a per-level census with current counts and the gap to target is printed.
 *
 * Vocabulary scope lists and the lemma counter arrive with the content phases;
 * until then `target_strings` is a documented upper-bound proxy (distinct
 * correct target-language strings, including inflected forms and phrases).
 */
class CurriculumCensusTest {

    private val jpScript = Regex("[\\u3040-\\u30ff\\u4e00-\\u9fff]")
    private val englishPrompt = Regex(
        "^(Which|How|Tap|Translate|Assemble|Match|What|Select|Choose|Pick|Fill|Complete|Read|Listen|Type|One|The|Write)",
        RegexOption.IGNORE_CASE,
    )

    private data class LevelMetrics(
        val pathChallenges: Int,
        val targetStrings: Set<String>,
        val readingPassages: Int,
        val storyChallenges: Int,
        val storyChars: Int,
        val taughtKanji: Set<Char>,
        val grammarFocuses: Int,
    )

    private fun levelOf(courseId: Int, unitId: Int): String? = when (courseId) {
        1 -> when (unitId) {
            in 10..17 -> "A1"
            in 18..19 -> "A2"
            in 30..37 -> "B1"
            else -> null
        }
        2 -> when (unitId) {
            in 20..27 -> "N5"
            in 28..29, in 40..47 -> "N4"
            else -> null
        }
        else -> null
    }

    private fun scopeFile(name: String): File {
        val file = File("../../docs/curriculum-scope/$name")
        assertTrue("missing scope contract file ${file.path}", file.isFile)
        return file
    }

    private fun readTsv(name: String): List<Map<String, String>> {
        val lines = scopeFile(name).readLines().filter { it.isNotBlank() }
        val header = lines.first().split('\t')
        return lines.drop(1).map { line ->
            val cells = line.split('\t')
            assertEquals("column count in $name: $line", header.size, cells.size)
            header.zip(cells).toMap()
        }
    }

    private fun readKanjiList(name: String): List<Char> {
        val chars = scopeFile(name).readLines()
            .flatMap { it.trim().toList() }
        assertTrue("$name must not be empty", chars.isNotEmpty())
        chars.forEach { c ->
            assertTrue("$name contains a non-kanji character: $c", c in '\u4e00'..'\u9fff')
        }
        assertEquals("$name contains duplicate kanji", chars.size, chars.toSet().size)
        return chars
    }

    @Test
    fun `level targets and kanji scope lists are well formed`() {
        val targets = readTsv("targets.tsv")
        val expectedLevels = mapOf(
            "Spanish" to listOf("A1", "A2", "B1"),
            "Japanese" to listOf("N5", "N4"),
        )
        assertEquals("targets.tsv must list all five levels", 5, targets.size)
        expectedLevels.forEach { (course, levels) ->
            levels.forEach { level ->
                val row = targets.firstOrNull { it["course"] == course && it["level"] == level }
                assertNotNull("targets.tsv is missing $course $level", row)
                assertTrue("$course $level target_lemmas must be positive", row!!.getValue("target_lemmas").toInt() > 0)
                assertTrue("$course $level target_passages must be positive", row.getValue("target_passages").toInt() > 0)
                val min = row.getValue("min_passage_units").toInt()
                val max = row.getValue("max_passage_units").toInt()
                assertTrue("$course $level passage range is inverted", min in 1..max)
            }
        }

        val n5 = readKanjiList("ja-n5-kanji.txt")
        val n4 = readKanjiList("ja-n4-kanji.txt")
        assertTrue("N5 kanji scope needs at least 100 characters, has ${n5.size}", n5.size >= 100)
        assertTrue("N4 kanji scope needs at least 300 cumulative characters, has ${n4.size}", n4.size >= 300)
        assertTrue(
            "N4 kanji scope must be cumulative and include all N5 kanji",
            n4.containsAll(n5),
        )
    }

    private fun readWordScope(name: String): List<Triple<String, String, String>> {
        val lines = scopeFile(name).readLines().filter { it.isNotBlank() }
        assertEquals("scope header in $name", "lemma\tgloss\tpart_of_speech", lines.first())
        return lines.drop(1).map { line ->
            val cells = line.split('\t')
            assertEquals("column count in $name: $line", 3, cells.size)
            Triple(cells[0], cells[1], cells[2])
        }
    }

    @Test
    fun `spanish A1 and A2 word scope lists are cumulative and well formed`() {
        val targets = readTsv("targets.tsv").associateBy { it.getValue("course") to it.getValue("level") }
        val a1 = readWordScope("es-a1.tsv")
        val a2 = readWordScope("es-a2.tsv")
        val allowedPos = setOf("noun", "verb", "adj", "adv", "pron", "prep", "conj", "det", "interj", "num", "phrase")

        assertTrue("A1 scope below target", a1.size >= targets.getValue("Spanish" to "A1").getValue("target_lemmas").toInt())
        assertTrue("A2 cumulative scope below target", a2.size >= targets.getValue("Spanish" to "A2").getValue("target_lemmas").toInt())
        assertEquals("duplicate A1 lemmas", a1.size, a1.map { it.first }.toSet().size)
        assertEquals("duplicate A2 lemmas", a2.size, a2.map { it.first }.toSet().size)
        assertTrue("A2 scope must be cumulative and include every A1 entry", a2.containsAll(a1))
        (a1 + a2).forEach { (lemma, gloss, pos) ->
            assertTrue("blank or uppercase lemma: '$lemma'", lemma.isNotBlank() && lemma == lemma.lowercase(Locale.ROOT))
            assertTrue("blank gloss for $lemma", gloss.isNotBlank())
            assertTrue("unknown part of speech '$pos' for $lemma", pos in allowedPos)
        }
    }

    @Test
    fun `shipped corpus meets the Phase 1 baseline and reports the gap to targets`() {
        val payloads = Corpus.allPayloads
        val challenges = payloads.flatMap { it.challenges }
        val optionsByChallenge = payloads.flatMap { it.options }.groupBy { it.challengeId }
        val courseByLesson = payloads.flatMap { p -> p.lessons.map { it.id to p.unit.courseId } }.toMap()
        val unitByLesson = payloads.flatMap { p -> p.lessons.map { it.id to p.unit.id } }.toMap()

        val targets = readTsv("targets.tsv").associateBy { it.getValue("course") to it.getValue("level") }
        val baselines = readTsv("baseline.tsv").associateBy { it.getValue("course") to it.getValue("level") }

        payloads.forEach { payload ->
            assertNotNull(
                "unit ${payload.unit.id} does not belong to a known level band",
                levelOf(payload.unit.courseId, payload.unit.id),
            )
        }

        val n5Scope = readKanjiList("ja-n5-kanji.txt").toSet()
        val n4Scope = readKanjiList("ja-n4-kanji.txt").toSet()

        listOf("Spanish" to 1 to listOf("A1", "A2", "B1"), "Japanese" to 2 to listOf("N5", "N4"))
            .forEach { (courseAndId, levels) ->
                val (course, courseId) = courseAndId
                levels.forEach { level ->
                    val levelChallenges = challenges.filter { c ->
                        courseByLesson[c.lessonId] == courseId &&
                            levelOf(courseId, unitByLesson[c.lessonId] ?: -1) == level
                    }
                    val path = levelChallenges.filter { !it.heldOut }
                    fun correctOptionTexts(c: ChallengeEntity) = optionsByChallenge[c.id]
                        .orEmpty()
                        .filter { it.correct }
                        .map { it.text.trim() }

                    val targetStrings = path.flatMap { c ->
                        when {
                            courseId == 2 -> correctOptionTexts(c).filter { jpScript.containsMatchIn(it) }
                            c.type == ChallengeType.WORD_BANK || c.type == ChallengeType.FILL_BLANK ||
                                c.type == ChallengeType.CONJUGATE || c.type == ChallengeType.LISTEN ||
                                c.type == ChallengeType.ASSIST || c.type == ChallengeType.INTRO ->
                                correctOptionTexts(c)
                            c.type == ChallengeType.SELECT && englishPrompt.containsMatchIn(c.question.trim()) ->
                                correctOptionTexts(c)
                            else -> emptyList()
                        }
                    }.map { it.lowercase(Locale.ROOT) }.toSet()

                    val story = path.filter { it.type == ChallengeType.STORY }
                    val kanji = if (courseId == 2) {
                        path.flatMap { correctOptionTexts(it) }
                            .joinToString(" ")
                            .filter { it in '\u4e00'..'\u9fff' }
                            .toSet()
                    } else emptySet()

                    val metrics = LevelMetrics(
                        pathChallenges = path.size,
                        targetStrings = targetStrings,
                        readingPassages = payloads
                            .filter { levelOf(it.unit.courseId, it.unit.id) == level }
                            .sumOf { it.passages.size },
                        storyChallenges = story.size,
                        storyChars = story.sumOf { it.question.length },
                        taughtKanji = kanji,
                        grammarFocuses = path.mapNotNull { it.grammaticalFocus }.distinct().size,
                    )

                    val baseline = baselines.getValue(course to level)
                    fun atLeast(field: String, actual: Int) {
                        val floor = baseline.getValue(field).toInt()
                        assertTrue(
                            "$course $level $field regressed: $actual < baseline $floor",
                            actual >= floor,
                        )
                    }
                    atLeast("path_challenges", metrics.pathChallenges)
                    atLeast("target_strings", metrics.targetStrings.size)
                    atLeast("reading_passages", metrics.readingPassages)
                    atLeast("story_challenges", metrics.storyChallenges)
                    atLeast("story_chars", metrics.storyChars)
                    atLeast("taught_kanji", metrics.taughtKanji.size)
                    atLeast("grammar_focuses", metrics.grammarFocuses)

                    val target = targets.getValue(course to level)
                    val lemmaGap = target.getValue("target_lemmas").toInt() - metrics.targetStrings.size
                    val kanjiGap = target.getValue("target_kanji").toInt() - metrics.taughtKanji.size
                    val passageGap = target.getValue("target_passages").toInt() - metrics.readingPassages
                    println(
                        "CENSUS|$course|$level|exercises=${metrics.pathChallenges}|" +
                            "targetStrings=${metrics.targetStrings.size}/${target.getValue("target_lemmas")} (gap $lemmaGap)|" +
                            "kanji=${metrics.taughtKanji.size}/${target.getValue("target_kanji")} (gap $kanjiGap)|" +
                            "passages=${metrics.readingPassages}/${target.getValue("target_passages")} (gap $passageGap)|" +
                            "stories=${metrics.storyChallenges} (${metrics.storyChars} chars)|" +
                            "grammarFocuses=${metrics.grammarFocuses}",
                    )

                    if (courseId == 2) {
                        val scope = if (level == "N5") n5Scope else n4Scope
                        val outOfScope = metrics.taughtKanji.filter { it !in scope }
                        println(
                            "CENSUS|$course|$level|kanjiOutOfScope=${outOfScope.size}:${outOfScope.joinToString("")}",
                        )
                    }
                }
            }
    }
}
