package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.models.ChallengeType

/**
 * Spanish A2 grammar expansion (Phase 2): present perfect, direct and indirect
 * object pronouns, regular future and por/para. Lessons are appended after the
 * unit's existing, reading and vocabulary lessons; IDs start at lesson 740,
 * challenge 9,300,000 and option 93,000,000.
 */
object SpanishA2GrammarData {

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

    private fun i(
        prompt: String,
        correct: String,
        wrong1: String,
        tag1: String,
        wrong2: String,
        tag2: String,
    ) = Item(prompt, correct, wrong1, tag1, wrong2, tag2)

    private val SPECS: List<Spec> = listOf(
        Spec(18, 740, "Grammar: Present perfect", "es.present_perfect",
            "The present perfect is haber in the present (he, has, ha, hemos, habéis, han) plus a participle: he comido, has vivido. había is the past perfect and states something earlier in the past.",
            listOf(
                i("Which form completes: 'Hoy ___ comido pasta'?", "he", "has", "WRONG_PERSON", "había", "WRONG_TENSE"),
                i("Which form completes: '¿___ visto la película?' (tú)", "has", "he", "WRONG_PERSON", "hemos", "WRONG_PERSON"),
                i("'Ella ___ escrito una carta.' Which form completes the sentence?", "ha", "he", "WRONG_PERSON", "habían", "WRONG_TENSE"),
                i("'Nosotros ___ vivido aquí dos años.' Which form completes the sentence?", "hemos", "han", "WRONG_PERSON", "habíamos", "WRONG_TENSE"),
                i("'¿Vosotros ___ terminado los deberes?' Which form completes the sentence?", "habéis", "hemos", "WRONG_PERSON", "han", "WRONG_PERSON"),
                i("'Ellos ___ llegado esta mañana.' Which form completes the sentence?", "han", "hemos", "WRONG_PERSON", "habían", "WRONG_TENSE"),
                i("'Yo no ___ dormido bien.' Which form completes the sentence?", "he", "ha", "WRONG_PERSON", "había", "WRONG_TENSE"),
                i("'¿___ comido ya, usted?' Which form completes the sentence?", "ha", "he", "WRONG_PERSON", "había", "WRONG_TENSE"),
                i("'Marta y Luis ___ comprado un coche.' Which form completes the sentence?", "han", "habéis", "WRONG_PERSON", "habían", "WRONG_TENSE"),
                i("'Nunca ___ estado en Sevilla.' (yo) Which form completes the sentence?", "he", "ha", "WRONG_PERSON", "había", "WRONG_TENSE"),
            ),
        ),
        Spec(18, 741, "Grammar: Direct object pronouns", "es.object_pronoun.direct",
            "A direct object pronoun replaces the thing being acted on: lo (masculine singular), la (feminine singular), los (masculine plural), las (feminine plural). It goes before the verb: Lo veo.",
            listOf(
                i("Which pronoun replaces 'el coche' in 'Ayer vi el coche'?", "lo", "la", "WRONG_PERSON", "los", "WRONG_PERSON"),
                i("Which pronoun replaces 'la casa' in 'Compré la casa'?", "la", "lo", "WRONG_PERSON", "las", "WRONG_PERSON"),
                i("'¿Dónde ___ compraste?' (los zapatos) Which pronoun completes the question?", "los", "las", "WRONG_PERSON", "lo", "WRONG_PERSON"),
                i("'___ veo todos los días.' (a mis amigas) Which pronoun completes the sentence?", "las", "los", "WRONG_PERSON", "la", "WRONG_PERSON"),
                i("Which pronoun replaces 'el libro' in 'Leí el libro ayer'?", "lo", "la", "WRONG_PERSON", "le", "WRONG_PERSON"),
                i("Which pronoun replaces 'las flores' in 'Compré las flores'?", "las", "los", "WRONG_PERSON", "la", "WRONG_PERSON"),
                i("Which pronoun replaces 'la mesa' in 'Pongo la mesa'?", "la", "lo", "WRONG_PERSON", "las", "WRONG_PERSON"),
                i("'¿___ tienes?' (el billete) Which pronoun completes the question?", "lo", "la", "WRONG_PERSON", "los", "WRONG_PERSON"),
                i("'No ___ conozco.' (a tu hermano) Which pronoun completes the sentence?", "lo", "la", "WRONG_PERSON", "los", "WRONG_PERSON"),
                i("'___ voy a llamar mañana.' (a mis padres) Which pronoun completes the sentence?", "los", "las", "WRONG_PERSON", "la", "WRONG_PERSON"),
            ),
        ),
        Spec(18, 742, "Grammar: Indirect object pronouns", "es.object_pronoun.indirect",
            "An indirect object pronoun names who receives something: me, te, le, nos, os, les. Le and les change to se before lo, la, los and las: Se lo doy.",
            listOf(
                i("'___ doy el libro a mi hermana.' Which pronoun completes the sentence?", "le", "me", "WRONG_PERSON", "te", "WRONG_PERSON"),
                i("'___ escribo una carta a mis padres.' Which pronoun completes the sentence?", "les", "le", "WRONG_PERSON", "nos", "WRONG_PERSON"),
                i("'¿___ prestas el bolígrafo?' (a nosotros) Which pronoun completes the question?", "nos", "me", "WRONG_PERSON", "te", "WRONG_PERSON"),
                i("'El profesor ___ explica la lección.' (a nosotros) Which pronoun completes the sentence?", "nos", "os", "WRONG_PERSON", "les", "WRONG_PERSON"),
                i("'¿___ das el regalo a vosotros?' Which pronoun completes the question?", "os", "nos", "WRONG_PERSON", "le", "WRONG_PERSON"),
                i("'Quiero dar ___ las gracias.' (a ustedes) Which pronoun completes the sentence?", "les", "me", "WRONG_PERSON", "te", "WRONG_PERSON"),
                i("'Mi madre ___ prepara la cena.' (a nosotros) Which pronoun completes the sentence?", "nos", "me", "WRONG_PERSON", "le", "WRONG_PERSON"),
                i("'___ pido perdón a ella.' Which pronoun completes the sentence?", "le", "me", "WRONG_PERSON", "nos", "WRONG_PERSON"),
            ),
        ),
        Spec(19, 743, "Grammar: Regular future", "es.future.regular",
            "The future adds -é, -ás, -á, -emos, -éis, -án to the whole infinitive: hablaré, comerás, vivirá. The ending changes with the person, not the verb stem.",
            listOf(
                i("Which future form of hablar goes with 'yo'?", "hablaré", "hablarás", "WRONG_PERSON", "hablaba", "WRONG_TENSE"),
                i("Which future form of comer goes with 'tú'?", "comerás", "comeré", "WRONG_PERSON", "comía", "WRONG_TENSE"),
                i("Which future form of vivir goes with 'ella'?", "vivirá", "vivirás", "WRONG_PERSON", "vivía", "WRONG_TENSE"),
                i("Which future form of hablar goes with 'nosotros'?", "hablaremos", "hablaréis", "WRONG_PERSON", "hablábamos", "WRONG_TENSE"),
                i("Which future form of comer goes with 'vosotros'?", "comeréis", "comeremos", "WRONG_PERSON", "comíais", "WRONG_TENSE"),
                i("Which future form of vivir goes with 'ellos'?", "vivirán", "vivirás", "WRONG_PERSON", "vivían", "WRONG_TENSE"),
                i("'Mañana ___ el libro.' (leer, yo) Which form completes the sentence?", "leeré", "leerás", "WRONG_PERSON", "leía", "WRONG_TENSE"),
                i("'El año que viene ___ español.' (estudiar, ella) Which form completes the sentence?", "estudiará", "estudiaré", "WRONG_PERSON", "estudiaba", "WRONG_TENSE"),
                i("'La próxima semana ___ a mis padres.' (visitar, nosotros) Which form completes the sentence?", "visitaremos", "visitaréis", "WRONG_PERSON", "visitábamos", "WRONG_TENSE"),
                i("'Mañana ellos ___ en casa.' (trabajar, ellos) Which form completes the sentence?", "trabajarán", "trabajarás", "WRONG_PERSON", "trabajaban", "WRONG_TENSE"),
            ),
        ),
        Spec(19, 744, "Grammar: por and para", "es.por_para",
            "por marks a cause, an exchange, a means or a reason; para marks a purpose, a destination or a recipient. Gracias por tu ayuda gives the reason; un regalo para ti gives the recipient.",
            listOf(
                i("Gracias ___ tu ayuda.", "por", "para", "WRONG_FORM", "de", "WRONG_FORM"),
                i("Viajo a Sevilla ___ tren.", "por", "para", "WRONG_FORM", "de", "WRONG_FORM"),
                i("Lucho ___ la igualdad.", "por", "para", "WRONG_FORM", "a", "WRONG_FORM"),
                i("No fui a la fiesta ___ estar cansado.", "por", "para", "WRONG_FORM", "a", "WRONG_FORM"),
                i("Estudio español ___ gusto.", "por", "para", "WRONG_FORM", "de", "WRONG_FORM"),
                i("Gracias ___ venir.", "por", "para", "WRONG_FORM", "a", "WRONG_FORM"),
                i("Pagué veinte euros ___ la entrada.", "por", "para", "WRONG_FORM", "a", "WRONG_FORM"),
                i("Compré el libro ___ diez euros.", "por", "para", "WRONG_FORM", "a", "WRONG_FORM"),
            ),
        ),
    )

    val payloads: List<ReadingUnitPayload> by lazy {
        val vocab = SpanishA1A2VocabData.payloads.associate { it.unitId to it.lessons.size }
        val moreReading = SpanishReadingA1A2MoreData.payloads.associate { it.unitId to it.lessons.size }
        val firstOrder = mapOf(
            18 to 4 + vocab.getValue(18) + moreReading.getValue(18),
            19 to 5 + vocab.getValue(19) + moreReading.getValue(19),
        )
        var nextChallengeId = 9_300_000
        var nextOptionId = 93_000_000

        SPECS.groupBy { it.unitId }.map { (unitId, specs) ->
            val lessons = mutableListOf<LessonEntity>()
            val challenges = mutableListOf<ChallengeEntity>()
            val options = mutableListOf<ChallengeOptionEntity>()
            var order = firstOrder.getValue(unitId)
            specs.forEach { spec ->
                lessons += LessonEntity(
                    id = spec.lessonId,
                    unitId = unitId,
                    title = spec.title,
                    orderIndex = order++,
                )
                spec.items.forEachIndexed { itemIndex, item ->
                    val challengeId = nextChallengeId++
                    challenges += ChallengeEntity(
                        id = challengeId,
                        lessonId = spec.lessonId,
                        type = ChallengeType.SELECT,
                        question = item.prompt,
                        orderIndex = itemIndex,
                        grammaticalFocus = spec.focus,
                        ruleText = spec.rule,
                    )
                    val choices = listOf(
                        Triple(item.correct, true, null),
                        Triple(item.wrong1, false, item.tag1),
                        Triple(item.wrong2, false, item.tag2),
                    )
                    choices.forEach { (text, correct, tag) ->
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
