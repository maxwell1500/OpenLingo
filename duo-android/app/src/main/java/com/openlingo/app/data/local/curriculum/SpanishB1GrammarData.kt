package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.models.ChallengeType

/**
 * Spanish B1 grammar expansion (Phase 3): imperfect subjunctive, richer reporting
 * verbs and reported commands. Lessons are appended after each unit's vocabulary
 * and reading lessons.
 */
object SpanishB1GrammarData {

    private data class Item(
        val prompt: String,
        val correct: String,
        val wrong1: String,
        val tag1: String,
        val wrong2: String,
        val tag2: String,
    )

    private data class Spec(
        val unitId: Int,
        val lessonId: Int,
        val title: String,
        val focus: String,
        val rule: String,
        val items: List<Item>,
    )

    private fun i(prompt: String, correct: String, wrong1: String, tag1: String, wrong2: String, tag2: String) =
        Item(prompt, correct, wrong1, tag1, wrong2, tag2)

    private val SPECS: List<Spec> = listOf(
        Spec(32, 5600, "Grammar: Imperfect subjunctive", "es.subjunctive.imperfect",
            "The imperfect subjunctive ends in -ra or -se: hablar -> hablara, comer -> comiera, vivir -> viviera. It follows si for unreal conditions, ojalá, and past-tense verbs of wanting: quería que vinieras.",
            listOf(
                i("Which imperfect subjunctive form of hablar goes with 'yo'?", "hablara", "hablaría", "WRONG_TENSE", "hablaba", "WRONG_TENSE"),
                i("Which imperfect subjunctive form of comer goes with 'tú'?", "comieras", "comerías", "WRONG_TENSE", "comías", "WRONG_TENSE"),
                i("Which imperfect subjunctive form of vivir goes with 'nosotros'?", "viviéramos", "viviríamos", "WRONG_TENSE", "vivíamos", "WRONG_TENSE"),
                i("'Si ___ dinero, viajaría.' (tener, yo) Which form completes the sentence?", "tuviera", "tendría", "WRONG_TENSE", "tenía", "WRONG_TENSE"),
                i("'Ojalá ___ pronto.' (llegar, ellos) Which form completes the sentence?", "llegaran", "llegarían", "WRONG_TENSE", "llegaban", "WRONG_TENSE"),
                i("'Quería que ___ con nosotros.' (venir, tú) Which form completes the sentence?", "vinieras", "vendrías", "WRONG_TENSE", "venías", "WRONG_TENSE"),
                i("'No creía que ___ tan difícil.' (ser, el examen) Which form completes the sentence?", "fuera", "sería", "WRONG_TENSE", "era", "WRONG_TENSE"),
                i("'Le pedí que ___ la puerta.' (cerrar, él) Which form completes the sentence?", "cerrara", "cerraría", "WRONG_TENSE", "cerraba", "WRONG_TENSE"),
                i("'Si ___ más temprano, habríamos visto la película.' (salir, nosotros) Which form completes the sentence?", "saliéramos", "saldríamos", "WRONG_TENSE", "salíamos", "WRONG_TENSE"),
                i("'Ojalá ___ que teníamos razón.' (saber, ellos) Which form completes the sentence?", "supieran", "sabrían", "WRONG_TENSE", "sabían", "WRONG_TENSE"),
            ),
        ),
        Spec(35, 5601, "Grammar: More reporting verbs", "es.reported_speech.reporting_verbs",
            "Besides decir, Spanish reports speech with contar, explicar, asegurar, afirmar and anunciar. The reporting verb agrees with its subject: ella dice, ellos explican, nosotros dijimos.",
            listOf(
                i("Marta ___ que viene mañana. Which reporting verb completes the sentence?", "dice", "dicen", "WRONG_PERSON", "decía", "WRONG_TENSE"),
                i("Ellos ___ que el tren sale a las ocho. Which verb means 'they explain'?", "explican", "explica", "WRONG_PERSON", "explicaban", "WRONG_TENSE"),
                i("El testigo ___ que vio todo. Which form means 'he assures'?", "asegura", "aseguran", "WRONG_PERSON", "aseguró", "WRONG_TENSE"),
                i("Mi abuela siempre ___ que antes había menos tráfico. Which form means 'she tells'?", "cuenta", "cuentan", "WRONG_PERSON", "contaba", "WRONG_TENSE"),
                i("El periódico ___ que habrá elecciones. Which form means 'it announces'?", "anuncia", "anuncian", "WRONG_PERSON", "anunció", "WRONG_TENSE"),
                i("Nosotros le ___ que no estábamos de acuerdo. Which form means 'we said'?", "dijimos", "decimos", "WRONG_TENSE", "dijeron", "WRONG_PERSON"),
                i("El portavoz ___ que la reunión terminó bien. Which form means 'he stated'?", "afirmó", "afirma", "WRONG_TENSE", "afirmaron", "WRONG_PERSON"),
                i("Ella me ___ que había perdido las llaves. Which form means 'she explained'?", "explicó", "explica", "WRONG_TENSE", "explicaron", "WRONG_PERSON"),
            ),
        ),
        Spec(35, 5602, "Grammar: Reported commands", "es.reported_speech.command",
            "A reported command uses que plus the imperfect subjunctive: «Ven aquí» becomes me dijo que viniera aquí; «Cierra la puerta» becomes le pidió que cerrara la puerta.",
            listOf(
                i("Ven aquí. -> Me dijo que ___ aquí.", "viniera", "venía", "WRONG_TENSE", "vendría", "WRONG_TENSE"),
                i("Cierra la puerta. -> Le pidió que ___ la puerta.", "cerrara", "cerraba", "WRONG_TENSE", "cerraría", "WRONG_TENSE"),
                i("Espera un momento. -> Me pidió que ___ un momento.", "esperara", "esperaba", "WRONG_TENSE", "esperaría", "WRONG_TENSE"),
                i("No hables alto. -> Nos dijo que no ___ alto.", "habláramos", "hablábamos", "WRONG_TENSE", "hablaríamos", "WRONG_TENSE"),
                i("Haz la cama. -> Me pidió que ___ la cama.", "hiciera", "hacía", "WRONG_TENSE", "haría", "WRONG_TENSE"),
                i("Venid pronto. -> Nos pidió que ___ pronto.", "viniéramos", "veníamos", "WRONG_TENSE", "vendríamos", "WRONG_TENSE"),
                i("Abre la ventana. -> Le dijo que ___ la ventana.", "abriera", "abría", "WRONG_TENSE", "abriría", "WRONG_TENSE"),
                i("No salgas solo. -> Le dijo que no ___ solo.", "saliera", "salía", "WRONG_TENSE", "saldría", "WRONG_TENSE"),
            ),
        ),
    )

    private val FIRST_VOCAB_ORDER = mapOf(
        30 to 3, 31 to 3, 32 to 3, 33 to 4, 34 to 3, 35 to 3, 36 to 3, 37 to 4,
    )

    val payloads: List<ReadingUnitPayload> by lazy {
        val vocab = SpanishB1VocabData.payloads.associate { it.unitId to it.lessons.size }
        val reading = SpanishB1ReadingData.payloads.associate { it.unitId to it.lessons.size }
        var nextChallengeId = 11_500_000
        var nextOptionId = 115_000_000

        SPECS.groupBy { it.unitId }.map { (unitId, specs) ->
            val lessons = mutableListOf<LessonEntity>()
            val challenges = mutableListOf<ChallengeEntity>()
            val options = mutableListOf<ChallengeOptionEntity>()
            var order = FIRST_VOCAB_ORDER.getValue(unitId) + vocab.getValue(unitId) + reading.getValue(unitId)
            specs.forEach { spec ->
                lessons += LessonEntity(id = spec.lessonId, unitId = unitId, title = spec.title, orderIndex = order++)
                spec.items.forEachIndexed { index, item ->
                    val challengeId = nextChallengeId++
                    challenges += ChallengeEntity(
                        id = challengeId,
                        lessonId = spec.lessonId,
                        type = ChallengeType.SELECT,
                        question = item.prompt,
                        orderIndex = index,
                        grammaticalFocus = spec.focus,
                        ruleText = spec.rule,
                    )
                    listOf(
                        Triple(item.correct, true, null),
                        Triple(item.wrong1, false, item.tag1),
                        Triple(item.wrong2, false, item.tag2),
                    ).forEach { (text, correct, tag) ->
                        options += ChallengeOptionEntity(
                            id = nextOptionId++,
                            challengeId = challengeId,
                            text = text,
                            correct = correct,
                            errorTag = tag,
                        )
                    }
                }
            }
            ReadingUnitPayload(unitId, lessons, emptyList(), challenges, options)
        }
    }
}
