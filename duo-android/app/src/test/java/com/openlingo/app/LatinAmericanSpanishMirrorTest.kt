package com.openlingo.app

import com.openlingo.app.data.local.curriculum.LatinAmericanSpanishData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Contract for the mirrored third course: Latin American Spanish is a complete
 * 1:1 mirror of Castilian Spanish with separate IDs and regional text tweaks.
 */
class LatinAmericanSpanishMirrorTest {

    private val spanish = Corpus.allPayloads.filter { it.unit.courseId == 1 }
    private val latin = Corpus.allPayloads.filter { it.unit.courseId == LatinAmericanSpanishData.COURSE_ID }

    @Test
    fun `mirror covers every castilian unit lesson challenge passage and option`() {
        assertEquals("Spanish course unit count changed unexpectedly", 28, spanish.size)
        assertEquals("Latin American course must mirror every Spanish unit", spanish.size, latin.size)
        val latinByUnit = latin.associateBy { it.unit.id }
        spanish.forEach { source ->
            val target = latinByUnit[source.unit.id + 1000]
            requireNotNull(target) { "missing mirrored unit for ${source.unit.id}" }
            assertEquals("Unit ${source.unit.id} lesson count", source.lessons.size, target.lessons.size)
            assertEquals("Unit ${source.unit.id} challenge count", source.challenges.size, target.challenges.size)
            assertEquals("Unit ${source.unit.id} option count", source.options.size, target.options.size)
            assertEquals("Unit ${source.unit.id} passage count", source.passages.size, target.passages.size)
            val sourceLessons = source.lessons.sortedBy { it.id }
            val targetLessons = target.lessons.sortedBy { it.id }
            sourceLessons.zip(targetLessons).forEach { (s, t) ->
                assertEquals(s.id + LatinAmericanSpanishData.LESSON_OFFSET, t.id)
                assertEquals(s.orderIndex, t.orderIndex)
            }
            val sourceChallenges = source.challenges.sortedBy { it.id }
            val targetChallenges = target.challenges.sortedBy { it.id }
            sourceChallenges.zip(targetChallenges).forEach { (s, t) ->
                assertEquals(s.id + LatinAmericanSpanishData.CHALLENGE_OFFSET, t.id)
                assertEquals(s.type, t.type)
                assertEquals(s.heldOut, t.heldOut)
                assertEquals(s.grammaticalFocus, t.grammaticalFocus)
            }
            val sourcePassages = source.passages.sortedBy { it.id }
            val targetPassages = target.passages.sortedBy { it.id }
            sourcePassages.zip(targetPassages).forEach { (s, t) ->
                assertEquals(s.id + LatinAmericanSpanishData.PASSAGE_OFFSET, t.id)
            }
        }
    }

    @Test
    fun `mirror uses latin american forms and no castilian-only markers`() {
        val allText = buildList {
            latin.forEach { payload ->
                add(payload.unit.title)
                add(payload.unit.description)
                payload.lessons.forEach { add(it.title) }
                payload.passages.forEach { add(it.title); add(it.body) }
                payload.challenges.forEach { c ->
                    add(c.question)
                    c.ruleText?.let { add(it) }
                    c.acceptedAnswers?.let { add(it) }
                }
                payload.options.forEach { add(it.text) }
            }
        }.joinToString("\n")

        val forbidden = listOf(
            "vosotros", "vosotras", "vuestro", "vuestra", "habéis", "hacéis", "estéis", "estáis",
            "corráis", "visitaréis", "hablaréis", "comeréis", "llegáis", "viviríais",
            "compraríais", "sabíais", "hubieseis", "tenéis", "podéis", "queréis", "sois",
            "coche", "coches", "ordenador", "ordenadores", "móvil", "móviles", "zumo",
            "aparcar", "aparcamiento", "patata", "patatas", "gafas", "chaqueta",
            "camarero", "camarera", "euro", "euros", "coger", "cogió", "cogería", "cogiera",
        )
        forbidden.forEach { word ->
            assertFalse(
                "Castilian marker '$word' survived in the Latin American mirror",
                Regex("(?i)(?<![\\p{L}\\p{N}])" + Regex.escape(word) + "(?![\\p{L}\\p{N}])").containsMatchIn(allText),
            )
        }
        // Contrastive billete/boleto lesson stays intentional.
        assertTrue("mirrored course never teaches boleto", allText.contains("boleto", ignoreCase = true))
        listOf("carro", "computadora", "celular", "jugo", "papas", "mesero").forEach { word ->
            assertTrue(
                "mirrored course is missing the regional word '$word'",
                allText.contains(word, ignoreCase = true),
            )
        }
    }

    @Test
    fun `mirror vocabulary and reading passages use bundled mexican audio`() {
        val vocabUnits = latin.filter {
            it.unit.id in 1010..1019 || it.unit.id in 1030..1037 || it.unit.id in 1050..1051 || it.unit.id in 1054..1055 || it.unit.id in 1060..1065
        }
        assertTrue("mirrored vocabulary units missing", vocabUnits.isNotEmpty())
        val vocabOptions = vocabUnits.flatMap { payload ->
            val ids = payload.lessons.filter { it.title.startsWith("Vocabulary:") }.map { it.id }.toSet()
            val challenges = payload.challenges.filter { it.lessonId in ids }.map { it.id }.toSet()
            payload.options.filter { it.challengeId in challenges }
        }
        assertTrue("mirrored vocabulary options missing", vocabOptions.isNotEmpty())
        vocabOptions.forEach { option ->
            val src = option.audioSrc
            assertTrue(
                "mirrored vocabulary option ${option.id} (${option.text}) lacks es_mx audio: $src",
                src != null && src.startsWith("asset:///audio/es_mx/") && src.endsWith(".ogg"),
            )
        }
        val passages = latin.flatMap { it.passages }
        assertEquals("mirrored graded passage count", 102, passages.size)
        passages.forEach { passage ->
            val src = passage.audioSrc
            assertTrue(
                "mirrored passage ${passage.id} lacks es_mx audio: $src",
                src != null && src.startsWith("asset:///audio/es_mx/") && src.endsWith(".ogg"),
            )
        }
    }

    @Test
    fun `mirror challenges never repeat an option text`() {
        val duplicates = mutableListOf<String>()
        latin.forEach { payload ->
            val byChallenge = payload.options.groupBy { it.challengeId }
            payload.challenges.forEach { challenge ->
                val texts = byChallenge[challenge.id].orEmpty().map { it.text.trim() }
                if (texts.size != texts.toSet().size) {
                    duplicates += "challenge ${challenge.id} (${challenge.type}): ${byChallenge[challenge.id]?.map { it.text }}"
                }
            }
        }
        assertEquals("mirrored challenges with duplicate options: $duplicates", emptyList<String>(), duplicates)
    }

    @Test
    fun `mirror example sentences all use bundled mexican audio`() {
        val withExamples = latin.flatMap { it.challenges }
            .filter { !it.exampleSentence.isNullOrBlank() }
        assertEquals("mirrored INTRO challenges with example sentences", 4483, withExamples.size)
        val missingOrWrong = withExamples.mapNotNull { c ->
            val src = c.exampleAudioSrc
            if (src == null || !src.startsWith("asset:///audio/es_mx/example_") || !src.endsWith(".ogg")) {
                "challenge ${c.id}: $src"
            } else {
                null
            }
        }
        assertEquals(
            "mirrored examples missing es_mx audio: $missingOrWrong",
            emptyList<String>(),
            missingOrWrong,
        )
    }

    @Test
    fun `mirror fixes gender and agreement defects in passages and examples`() {
        val allText = buildList {
            latin.forEach { payload ->
                payload.passages.forEach { add(it.title); add(it.body) }
                payload.challenges.forEach { c ->
                    add(c.question)
                    c.exampleSentence?.let { add(it) }
                    c.ruleText?.let { add(it) }
                }
                payload.options.forEach { add(it.text) }
            }
        }.joinToString("\n")

        val forbidden = listOf(
            "el computadora",
            "un computadora",
            "el pluma",
            "la pan tostado",
            "lentes rojas",
            "esos pisos",
            "segundo departamento",
            "escupir al departamento",
        )
        forbidden.forEach { phrase ->
            assertFalse(
                "Defective phrase '$phrase' survived in Latin American mirror",
                allText.contains(phrase, ignoreCase = true),
            )
        }
    }
}
