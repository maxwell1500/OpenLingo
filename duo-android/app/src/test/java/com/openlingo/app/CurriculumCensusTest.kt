package com.openlingo.app

import com.openlingo.app.data.local.curriculum.SpanishA1A2VocabData
import com.openlingo.app.data.local.curriculum.SpanishB1VocabData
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
        val taughtLemmas: Set<String>,
        val grammarFocusSet: Set<String>,
    )

    private fun levelOf(courseId: Int, unitId: Int): String? = when (courseId) {
        1 -> when (unitId) {
            in 10..17 -> "A1"
            in 18..19 -> "A2"
            in 30..37 -> "B1"
            in 50..51, in 54..55, in 60..65 -> "B2"
            else -> null
        }
        2 -> when (unitId) {
            in 20..27 -> "N5"
            in 28..29, in 40..47 -> "N4"
            in 48..49, in 52..53, in 56..57 -> "N3"
            58 -> "N2"
            else -> null
        }
        3 -> levelOf(1, unitId - 1000)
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
            "Spanish" to listOf("A1", "A2", "B1", "B2"),
            "Japanese" to listOf("N5", "N4", "N3", "N2"),
        )
        assertEquals("targets.tsv must list all eight levels", 8, targets.size)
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
        val n3 = readKanjiList("ja-n3-kanji.txt")
        val n2 = readKanjiList("ja-n2-kanji.txt")
        assertTrue("N5 kanji scope needs at least 100 characters, has ${n5.size}", n5.size >= 100)
        assertTrue("N4 kanji scope needs at least 300 cumulative characters, has ${n4.size}", n4.size >= 300)
        assertTrue(
            "N4 kanji scope must be cumulative and include all N5 kanji",
            n4.containsAll(n5),
        )
        assertTrue("N3 kanji scope must be cumulative and include all N4 kanji", n3.containsAll(n4))
        assertTrue("N2 kanji scope must be cumulative and include all N3 kanji", n2.containsAll(n3))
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
    fun `spanish A1 A2 and B1 word scope lists are cumulative and well formed`() {
        val targets = readTsv("targets.tsv").associateBy { it.getValue("course") to it.getValue("level") }
        val a1 = readWordScope("es-a1.tsv")
        val a2 = readWordScope("es-a2.tsv")
        val b1 = readWordScope("es-b1.tsv")
        val b2 = readWordScope("es-b2.tsv")
        val allowedPos = setOf("noun", "verb", "adj", "adv", "pron", "prep", "conj", "det", "interj", "num", "phrase")

        assertTrue("A1 scope below target", a1.size >= targets.getValue("Spanish" to "A1").getValue("target_lemmas").toInt())
        assertTrue("A2 cumulative scope below target", a2.size >= targets.getValue("Spanish" to "A2").getValue("target_lemmas").toInt())
        assertTrue("B1 cumulative scope below target", b1.size >= targets.getValue("Spanish" to "B1").getValue("target_lemmas").toInt())
        assertEquals("duplicate A1 lemmas", a1.size, a1.map { it.first }.toSet().size)
        assertEquals("duplicate A2 lemmas", a2.size, a2.map { it.first }.toSet().size)
        assertEquals("duplicate B1 lemmas", b1.size, b1.map { it.first }.toSet().size)
        assertTrue("A2 scope must be cumulative and include every A1 entry", a2.containsAll(a1))
        assertTrue("B1 scope must be cumulative and include every A2 entry", b1.containsAll(a2))
        assertTrue("B2 scope must be cumulative and include every B1 entry", b2.containsAll(b1))
        (a1 + a2 + b1).forEach { (lemma, gloss, pos) ->
            assertTrue("blank or uppercase lemma: '$lemma'", lemma.isNotBlank() && lemma == lemma.lowercase(Locale.ROOT))
            assertTrue("blank gloss for $lemma", gloss.isNotBlank())
            assertTrue("unknown part of speech '$pos' for $lemma", pos in allowedPos)
        }
    }

    @Test
    fun `japanese N5 and N4 word scope lists are well formed and cumulative`() {
        val allowedPos = setOf("noun", "verb", "adj", "adv", "pron", "prep", "conj", "det", "interj", "num", "phrase")
        val n5 = readWordScope("ja-n5.tsv")
        val n4 = readWordScope("ja-n4.tsv")
        val n3 = readWordScope("ja-n3.tsv")
        val n2 = readWordScope("ja-n2.tsv")
        assertTrue("N5 scope below target 800, has ${n5.size}", n5.size >= 800)
        assertTrue("N4 cumulative scope below target 1600, has ${n4.size}", n4.size >= 1600)
        assertEquals("duplicate N5 lemmas", n5.size, n5.map { it.first }.toSet().size)
        assertEquals("duplicate N4 lemmas", n4.size, n4.map { it.first }.toSet().size)
        assertTrue("N4 scope must include every N5 entry", n4.map { it.first }.toSet().containsAll(n5.map { it.first }))
        assertTrue("N3 scope must include every N4 entry", n3.map { it.first }.toSet().containsAll(n4.map { it.first }))
        assertTrue("N3 cumulative scope below target 3198, has ${n3.size}", n3.size >= 3198)
        assertTrue("N2 cumulative scope below target 3298, has ${n2.size}", n2.size >= 3298)
        assertEquals("duplicate N2 lemmas", n2.size, n2.map { it.first }.toSet().size)
        assertTrue("N2 scope must include every N3 entry", n2.map { it.first }.toSet().containsAll(n3.map { it.first }))
        (n5 + n4 + n3 + n2).forEach { (lemma, gloss, pos) ->
            assertTrue("blank Japanese lemma", lemma.isNotBlank())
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

        val measured = mutableMapOf<Pair<String, String>, LevelMetrics>()
        val n5Scope = readKanjiList("ja-n5-kanji.txt").toSet()
        val n4Scope = readKanjiList("ja-n4-kanji.txt").toSet()
        val n3Scope = readKanjiList("ja-n3-kanji.txt").toSet()
        val n2Scope = readKanjiList("ja-n2-kanji.txt").toSet()
        val jaN5Scope = readWordScope("ja-n5.tsv").map { it.first.trim().lowercase(Locale.ROOT) }.toSet()
        val jaN4Scope = readWordScope("ja-n4.tsv").map { it.first.trim().lowercase(Locale.ROOT) }.toSet()
        val jaN3Scope = readWordScope("ja-n3.tsv").map { it.first.trim().lowercase(Locale.ROOT) }.toSet()
        val jaN2Scope = readWordScope("ja-n2.tsv").map { it.first.trim().lowercase(Locale.ROOT) }.toSet()
        val esB2Scope = readWordScope("es-b2.tsv").map { it.first.trim().lowercase(Locale.ROOT) }.toSet()
        val esA1Scope = readWordScope("es-a1.tsv").map { it.first.trim().lowercase(Locale.ROOT) }.toSet()
        val esA2Scope = readWordScope("es-a2.tsv").map { it.first.trim().lowercase(Locale.ROOT) }.toSet()
        val esB1Scope = readWordScope("es-b1.tsv").map { it.first.trim().lowercase(Locale.ROOT) }.toSet()
        fun introTargetsOf(courseId: Int, levels: Set<String>): Set<String> =
            payloads.filter { levelOf(it.unit.courseId, it.unit.id) in levels && it.unit.courseId == courseId }
                .flatMap { payload ->
                    payload.challenges.filter { it.type == ChallengeType.INTRO }
                        .flatMap { c -> optionsByChallenge[c.id].orEmpty().filter { it.correct }.map { it.text.trim().lowercase(Locale.ROOT) } }
                }.toSet()

        listOf("Spanish" to 1 to listOf("A1", "A2", "B1", "B2"), "Japanese" to 2 to listOf("N5", "N4", "N3", "N2"))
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

                    val grammarFocusSet = path.mapNotNull { it.grammaticalFocus }.toSet()
                    val metrics = LevelMetrics(
                        pathChallenges = path.size,
                        targetStrings = targetStrings,
                        readingPassages = payloads
                            .filter { it.unit.courseId == courseId && levelOf(it.unit.courseId, it.unit.id) == level }
                            .sumOf { it.passages.size },
                        storyChallenges = story.size,
                        storyChars = story.sumOf { it.question.length },
                        taughtKanji = kanji,
                        grammarFocuses = grammarFocusSet.size,
                        taughtLemmas = when {
                            courseId == 1 && level == "A1" -> introTargetsOf(1, setOf("A1")).intersect(esA1Scope)
                            courseId == 1 && level == "A2" -> introTargetsOf(1, setOf("A1", "A2")).intersect(esA2Scope)
                            courseId == 1 && level == "B1" -> introTargetsOf(1, setOf("A1", "A2", "B1")).intersect(esB1Scope)
                            courseId == 1 && level == "B2" -> introTargetsOf(1, setOf("A1", "A2", "B1", "B2")).intersect(esB2Scope)
                            courseId == 2 && level == "N5" -> introTargetsOf(2, setOf("N5")).intersect(jaN5Scope)
                            courseId == 2 && level == "N4" -> introTargetsOf(2, setOf("N5", "N4")).intersect(jaN4Scope)
                            courseId == 2 && level == "N3" -> introTargetsOf(2, setOf("N5", "N4", "N3")).intersect(jaN3Scope)
                            courseId == 2 && level == "N2" -> introTargetsOf(2, setOf("N5", "N4", "N3", "N2")).intersect(jaN2Scope)
                            else -> emptySet()
                        },
                        grammarFocusSet = grammarFocusSet,
                    )
                    measured[course to level] = metrics

                    val target = targets.getValue(course to level)
                    // Passage readability: every graded passage must sit inside its level band.
                    val minPassage = target.getValue("min_passage_units").toInt()
                    val maxPassage = target.getValue("max_passage_units").toInt()
                    if (courseId == 1) {
                        payloads.filter { it.unit.courseId == 1 && levelOf(it.unit.courseId, it.unit.id) == level }
                            .flatMap { it.passages }
                            .forEach { passage ->
                                val words = passage.body.trim().split(Regex("\\s+")).size
                                assertTrue(
                                    "$course $level passage '${passage.title}' has $words words, outside $minPassage..$maxPassage",
                                    words in minPassage..maxPassage,
                                )
                            }
                    }
                    if (courseId == 2) {
                        payloads.filter { it.unit.courseId == 2 && levelOf(it.unit.courseId, it.unit.id) == level }
                            .flatMap { it.passages }
                            .forEach { passage ->
                                val chars = passage.body.trim().length
                                assertTrue(
                                    "$course $level passage '${passage.title}' has $chars chars, outside $minPassage..$maxPassage",
                                    chars in minPassage..maxPassage,
                                )
                            }
                    }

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
                    atLeast("taught_lemmas", metrics.taughtLemmas.size)

                    val lemmaTarget = target.getValue("target_lemmas").toInt()
                    val lemmaGap = lemmaTarget - metrics.taughtLemmas.size
                    val stringGap = lemmaTarget - metrics.targetStrings.size
                    val kanjiGap = target.getValue("target_kanji").toInt() - metrics.taughtKanji.size
                    val passageGap = target.getValue("target_passages").toInt() - metrics.readingPassages
                    println(
                        "CENSUS|$course|$level|exercises=${metrics.pathChallenges}|" +
                            "lemmas=${metrics.taughtLemmas.size}/$lemmaTarget (gap $lemmaGap)|" +
                            "targetStrings=${metrics.targetStrings.size} (gap $stringGap)|" +
                            "kanji=${metrics.taughtKanji.size}/${target.getValue("target_kanji")} (gap $kanjiGap)|" +
                            "passages=${metrics.readingPassages}/${target.getValue("target_passages")} (gap $passageGap)|" +
                            "stories=${metrics.storyChallenges} (${metrics.storyChars} chars)|" +
                            "grammarFocuses=${metrics.grammarFocuses}",
                    )
                    if (courseId == 1) {
                        val scope = if (level == "A1") esA1Scope else esA2Scope
                        val intros = if (level == "A1") introTargetsOf(1, setOf("A1")) else introTargetsOf(1, setOf("A1", "A2"))
                        val outOfScope = intros.filter { it !in scope }
                        if (outOfScope.isNotEmpty()) {
                            println("CENSUS|$course|$level|introOutOfScope=${outOfScope.size}:${outOfScope.sorted().joinToString(" | ")}")
                        }
                    }

                    if (courseId == 2) {
                        val scope = when (level) {
                            "N5" -> n5Scope
                            "N3" -> n3Scope
                            "N2" -> n2Scope
                            else -> n4Scope
                        }
                        val outOfScope = metrics.taughtKanji.filter { it !in scope }
                        println(
                            "CENSUS|$course|$level|kanjiOutOfScope=${outOfScope.size}:${outOfScope.joinToString("")}",
                        )
                        assertTrue(
                            "$course $level teaches kanji outside its scope list: ${outOfScope.joinToString("")}",
                            outOfScope.isEmpty(),
                        )
                    }
                }
            }

        println(
            "CENSUS|TOTAL|units=${payloads.size}|lessons=${payloads.sumOf { it.lessons.size }}|" +
                "challenges=${challenges.size}|pathChallenges=${challenges.count { !it.heldOut }}|" +
                "passages=${payloads.sumOf { it.passages.size }}",
        )

        // Phase 2 gate: Spanish A1/A2 must meet their vocabulary, passage and grammar targets.
        val a1 = measured.getValue("Spanish" to "A1")
        val a2 = measured.getValue("Spanish" to "A2")
        assertTrue("Spanish A1 lemma target missed: ${a1.taughtLemmas.size}/500", a1.taughtLemmas.size >= 500)
        assertTrue("Spanish A2 lemma target missed: ${a2.taughtLemmas.size}/1200", a2.taughtLemmas.size >= 1200)
        assertTrue("Spanish A1 passage target missed: ${a1.readingPassages}/25", a1.readingPassages >= 25)
        assertTrue("Spanish A2 passage target missed: ${a2.readingPassages}/25", a2.readingPassages >= 25)
        val requiredA2Focuses = setOf(
            "es.present_perfect",
            "es.future.regular",
            "es.object_pronoun.direct",
            "es.object_pronoun.indirect",
            "es.por_para",
        )
        val missingFocuses = requiredA2Focuses - a2.grammarFocusSet
        assertTrue("Spanish A2 grammar gaps still open: $missingFocuses", missingFocuses.isEmpty())

        // Generated vocabulary is scope-exact: every new INTRO card teaches a scope lemma.
        val newCorrectByChallenge = (SpanishA1A2VocabData.payloads + SpanishB1VocabData.payloads)
            .flatMap { it.options }
            .filter { it.correct }
            .associateBy { it.challengeId }
        (SpanishA1A2VocabData.payloads + SpanishB1VocabData.payloads).forEach { payload ->
            val scope = when {
                payload.unitId <= 17 -> esA1Scope
                payload.unitId <= 19 -> esA2Scope
                else -> esB1Scope
            }
            payload.challenges.filter { it.type == ChallengeType.INTRO }.forEach { intro ->
                val term = newCorrectByChallenge.getValue(intro.id).text.trim().lowercase(Locale.ROOT)
                assertTrue("new vocabulary INTRO ${intro.id} teaches out-of-scope '$term'", term in scope)
            }
        }

        // Phase 3 gate: Spanish B1 meets its vocabulary, passage, grammar and held-out-passage targets.
        val b1 = measured.getValue("Spanish" to "B1")
        assertTrue("Spanish B1 lemma target missed: ${b1.taughtLemmas.size}/2500", b1.taughtLemmas.size >= 2500)
        assertTrue("Spanish B1 passage target missed: ${b1.readingPassages}/30", b1.readingPassages >= 30)
        val requiredB1Focuses = setOf(
            "es.subjunctive.imperfect",
            "es.reported_speech.reporting_verbs",
            "es.reported_speech.command",
        )
        val missingB1 = requiredB1Focuses - b1.grammarFocusSet
        assertTrue("Spanish B1 grammar gaps still open: $missingB1", missingB1.isEmpty())
        val n5 = measured.getValue("Japanese" to "N5")
        assertTrue("Japanese N5 lemma target missed: ${n5.taughtLemmas.size}/800", n5.taughtLemmas.size >= 800)
        assertTrue("Japanese N5 passage target missed: ${n5.readingPassages}/20", n5.readingPassages >= 20)
        assertTrue("Japanese N5 kanji target missed: ${n5.taughtKanji.size}/100", n5.taughtKanji.size >= 100)
        val n4 = measured.getValue("Japanese" to "N4")
        assertTrue("Japanese N4 lemma target missed: ${n4.taughtLemmas.size}/1600", n4.taughtLemmas.size >= 1600)
        assertTrue("Japanese N4 passage target missed: ${n4.readingPassages}/25", n4.readingPassages >= 25)
        assertTrue("Japanese N4 kanji target missed: ${n4.taughtKanji.size}/300", n4.taughtKanji.size >= 300)
        val b2 = measured.getValue("Spanish" to "B2")
        assertTrue("Spanish B2 lemma target missed: ${b2.taughtLemmas.size}/4500", b2.taughtLemmas.size >= 4500)
        assertTrue("Spanish B2 passage target missed: ${b2.readingPassages}/18", b2.readingPassages >= 18)
        val n3 = measured.getValue("Japanese" to "N3")
        assertTrue("Japanese N3 lemma target missed: ${n3.taughtLemmas.size}/3198", n3.taughtLemmas.size >= 3198)
        assertTrue("Japanese N3 passage target missed: ${n3.readingPassages}/16", n3.readingPassages >= 16)
        assertTrue("Japanese N3 kanji target missed: ${n3.taughtKanji.size}/500", n3.taughtKanji.size >= 500)
        val n2 = measured.getValue("Japanese" to "N2")
        assertTrue("Japanese N2 lemma target missed: ${n2.taughtLemmas.size}/3298", n2.taughtLemmas.size >= 3298)
        assertTrue("Japanese N2 passage target missed: ${n2.readingPassages}/2", n2.readingPassages >= 2)
        assertTrue("Japanese N2 kanji target missed: ${n2.taughtKanji.size}/100", n2.taughtKanji.size >= 100)
        val b1HeldOutPassageQuestions = payloads
            .filter { it.unit.courseId == 1 && levelOf(it.unit.courseId, it.unit.id) == "B1" }
            .flatMap { it.challenges }
            .count { it.heldOut && it.passageId != null }
        assertTrue(
            "B1 checkpoint has no held-out reading questions: $b1HeldOutPassageQuestions",
            b1HeldOutPassageQuestions >= 8,
        )
    }
}
