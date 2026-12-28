package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.CourseEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.entities.UnitEntity

/**
 * Course 3: Latin American Spanish (Mexico), a mirror of the Castilian Spanish
 * course with regional vocabulary and grammar tweaks.
 *
 * Nothing is re-authored: the course is derived from every Spanish payload
 * (base curriculum, vocabulary, reading and grammar phases) with dedicated ID
 * blocks, so progress, mistakes and checkpoints are completely separate from the
 * Spain course. Text is transformed with a small, explicit Peninsular ->
 * Mexican mapping; vocabulary, reading passages, dialogues, and example
 * sentences carry bundled `audio/es_mx` clips, while any unbundled legacy
 * challenge whose Castilian audio would contradict the new text drops its clip
 * and falls back to the device's `es-MX` TTS voice.
 */
object LatinAmericanSpanishData {
    const val COURSE_ID = 3
    const val LESSON_OFFSET = 1_000_000
    const val CHALLENGE_OFFSET = 20_000_000
    const val OPTION_OFFSET = 200_000_000
    const val PASSAGE_OFFSET = 20_000_000
    private const val UNIT_OFFSET = 1000

    /**
     * Word, passage, and example clips exist for the Mexican course under
     * audio/es_mx (seseo + yeísmo G2P); legacy challenge clips remain under audio/es.
     */
    private fun mxAudioSrc(src: String?): String? = src?.let {
        val name = it.substringAfterLast("/")
        if (name.startsWith("vocab_") || name.startsWith("passage_") || name.startsWith("manual_vocab_")) {
            it.replaceFirst("asset:///audio/es/", "asset:///audio/es_mx/")
        } else {
            it
        }
    }

    val course: CourseEntity = CourseEntity(
        id = COURSE_ID,
        title = "Latin American Spanish",
        imageSrc = "🇲🇽",
    )

    val payloads: List<UnitPayload> by lazy {
        val basePayloads = BaseCurriculumData.spanishBaseUnits +
            ExpandedCurriculumData.spanishExpandedUnits +
            AdvancedCurriculumData.spanishAdvancedUnits +
            B1CurriculumData.spanishA2Units +
            B1CurriculumData.spanishB1Units +
            SpanishB2VocabData.spanishB2Units +
            SpanishB2ExtensionVocabData.spanishB2ExtensionUnits +
            SpanishB2StretchVocabData.spanishB2StretchUnits
        val supplementalByUnit = (
            SpanishReadingA1A2Data.payloads +
                SpanishA1A2VocabData.payloads +
                SpanishReadingA1A2MoreData.payloads +
                SpanishA2GrammarData.payloads +
                SpanishB1VocabData.payloads +
                SpanishB1ReadingData.payloads +
                SpanishB1GrammarData.payloads
            ).groupBy { it.unitId }

        basePayloads.map { base ->
            val extra = supplementalByUnit[base.unit.id].orEmpty()
            val full = base.copy(
                lessons = base.lessons + extra.flatMap { it.lessons },
                challenges = base.challenges + extra.flatMap { it.challenges },
                options = base.options + extra.flatMap { it.options },
                passages = base.passages + extra.flatMap { it.passages },
            )
            mirror(full)
        }
    }

    private fun mirror(source: UnitPayload): UnitPayload {
        val newUnitId = source.unit.id + UNIT_OFFSET
        val unit = source.unit.copy(
            id = newUnitId,
            courseId = COURSE_ID,
            title = mx(source.unit.title),
            description = mx(source.unit.description),
        )
        val lessons = source.lessons.map { lesson ->
            lesson.copy(
                id = lesson.id + LESSON_OFFSET,
                unitId = newUnitId,
                title = mx(lesson.title),
            )
        }
        val passages = source.passages.map { passage ->
            val newTitle = mx(passage.title)
            val newBody = mx(passage.body)
            val changed = newTitle != passage.title || newBody != passage.body
            passage.copy(
                id = passage.id + PASSAGE_OFFSET,
                unitId = newUnitId,
                lessonId = passage.lessonId?.plus(LESSON_OFFSET),
                title = newTitle,
                body = newBody,
                audioSrc = if (changed) {
                    "asset:///audio/es_mx/passage_${passage.id + PASSAGE_OFFSET}.ogg"
                } else {
                    mxAudioSrc(passage.audioSrc)
                },
            )
        }
        val optionsByChallenge = source.options.groupBy { it.challengeId }
        val challenges = mutableListOf<ChallengeEntity>()
        val options = mutableListOf<ChallengeOptionEntity>()
        source.challenges.forEach { challenge ->
            val rawOptions = optionsByChallenge[challenge.id].orEmpty()
            val preserveBillete = rawOptions.any { it.text.contains("boleto", ignoreCase = true) } ||
                challenge.ruleText.orEmpty().contains("boleto", ignoreCase = true) ||
                challenge.exampleSentence.orEmpty().contains("contiene billetes", ignoreCase = true) ||
                challenge.exampleSentence.orEmpty().contains("lotería", ignoreCase = true)
            val ctx = Ctx(challengeId = challenge.id, preserveBillete = preserveBillete)

            val newQuestion = when (challenge.id) {
                91400 -> "Guardo la leche en el ___ para que no se estropee."
                91460 -> mx(challenge.question, ctx).replace("un salón", "una sala")
                else -> mx(challenge.question, ctx)
            }
            val newRule = when (challenge.id) {
                30004 -> RULE_30004
                70015 -> RULE_70015
                80024 -> RULE_80024
                91400 -> RULE_91400
                93380 -> challenge.ruleText
                91480 -> "The clip says El refrigerador está en la cocina. El refrigerador está en la cocina. is the answer. El refrigerador está en el cocina uses the wrong gender article for feminine cocina. Los refrigerador está en la cocina pairs a plural article with singular refrigerador. El refrigerador está en las cocina pairs a plural article with singular cocina."
                94400 -> RULE_94400
                in 9_300_028..9_300_037 -> RULE_FUTURE_MX
                else -> mx(challenge.ruleText.orEmpty(), ctx).takeIf { challenge.ruleText != null }
            }
            val newAccepted = when (challenge.id) {
                80042 -> "tomó"
                91400 -> "refrigerador|refri"
                else -> challenge.acceptedAnswers?.split('|')?.joinToString("|") { mx(it, ctx) }
            }

            val newOptions = rawOptions.map { option ->
                var text = mx(option.text, ctx)
                var correct = option.correct
                var tag = option.errorTag
                when {
                    challenge.id == 70015 && option.text == "estéis" -> {
                        text = "estés"
                        correct = false
                        tag = "WRONG_PERSON"
                    }
                    challenge.id == 80024 && option.text == "hubieseis" -> {
                        text = "hubiera"
                        correct = false
                        tag = "WRONG_PERSON"
                    }
                    challenge.id == 80024 && option.text == "hubierais" -> {
                        text = "hubieras"
                        correct = false
                        tag = "WRONG_PERSON"
                    }
                    challenge.id == 9300004 && option.text == "han" && !option.correct -> {
                        text = "habían"
                        tag = "WRONG_TENSE"
                    }
                    challenge.id == 9300008 && option.text == "habéis" && !option.correct -> {
                        text = "hemos"
                        tag = "WRONG_PERSON"
                    }
                    challenge.id == 9300023 && option.text == "os" && !option.correct -> {
                        text = "te"
                    }
                    challenge.id == 9300024 && option.text == "os" && option.correct -> {
                        text = "les"
                    }
                    challenge.id == 91400 && option.id == 928001 -> {
                        text = "refrigeradores"
                    }
                    challenge.id == 91480 && option.text == "La nevera está en la cocina." -> {
                        text = "El refrigerador está en la cocina."
                    }
                    challenge.id == 91480 && option.text == "La nevera está en el cocina" -> {
                        text = "El refrigerador está en el cocina"
                    }
                    challenge.id == 91480 && option.text == "Las nevera está en la cocina" -> {
                        text = "Los refrigerador está en la cocina"
                    }
                    challenge.id == 91480 && option.text == "La nevera está en las cocina" -> {
                        text = "El refrigerador está en las cocina"
                    }
                    challenge.id == 94400 && option.text == "hacéis" -> {
                        text = "hacían"
                        tag = "WRONG_TENSE"
                    }
                }
                val changed = text != option.text
                option.copy(
                    id = option.id + OPTION_OFFSET,
                    challengeId = challenge.id + CHALLENGE_OFFSET,
                    text = text,
                    correct = correct,
                    romaji = if (changed) null else option.romaji,
                    audioSrc = when {
                        challenge.id == 91480 && option.text == "La nevera está en la cocina." ->
                            "asset:///audio/es_mx/listen_20091480.ogg"
                        option.audioSrc?.contains("/vocab_") == true ||
                            option.audioSrc in setOf(
                                "asset:///audio/es/manual_vocab_908000.ogg",
                                "asset:///audio/es/manual_vocab_908400.ogg",
                                "asset:///audio/es/manual_vocab_909200.ogg",
                                "asset:///audio/es/manual_vocab_928000.ogg",
                                "asset:///audio/es/manual_vocab_945600.ogg",
                                "asset:///audio/es/manual_vocab_946000.ogg",
                                "asset:///audio/es/manual_vocab_949200.ogg",
                                "asset:///audio/es/manual_vocab_1007200.ogg",
                                "asset:///audio/es/manual_vocab_1009200.ogg",
                                "asset:///audio/es/legacy_95700_vivo.ogg",
                            ) ->
                            vocabularyAudioSrcOriginal(text).replace("asset:///audio/es/", "asset:///audio/es_mx/")
                        option.audioSrc?.contains("/manual_vocab_") == true ->
                            option.audioSrc.replaceFirst("asset:///audio/es/", "asset:///audio/es_mx/")
                        !changed -> mxAudioSrc(option.audioSrc)
                        else -> null
                    },
                    errorTag = tag,
                )
            }
            options += newOptions

            val correctChanged = rawOptions.filter { it.correct }.map { it.text } !=
                newOptions.filter { it.correct }.map { it.text }
            val acceptedChanged = newAccepted != challenge.acceptedAnswers
            val questionChanged = newQuestion != challenge.question
            val newAudio = when {
                challenge.id == 91480 -> "asset:///audio/es_mx/listen_20091480.ogg"
                questionChanged || correctChanged || acceptedChanged -> null
                else -> mxAudioSrc(challenge.audioSrc)
            }
            val newRomaji = if (questionChanged || correctChanged) null else challenge.romaji
            val preservePiso = challenge.exampleSentence.orEmpty().let {
                it.contains("segundo piso", ignoreCase = true) ||
                    it.contains("escupir al piso", ignoreCase = true)
            }
            val newExampleSentence = challenge.exampleSentence?.let {
                mx(it, ctx.copy(preservePiso = preservePiso))
            }
            // All Course 3 example sentences carry dedicated bundled es_mx clips.
            val newExampleAudioSrc = challenge.exampleAudioSrc
                ?.replaceFirst("asset:///audio/es/", "asset:///audio/es_mx/")
            challenges += challenge.copy(
                id = challenge.id + CHALLENGE_OFFSET,
                lessonId = challenge.lessonId + LESSON_OFFSET,
                question = newQuestion,
                ruleText = newRule,
                acceptedAnswers = newAccepted,
                audioSrc = newAudio,
                romaji = newRomaji,
                passageId = challenge.passageId?.plus(PASSAGE_OFFSET),
                exampleSentence = newExampleSentence,
                exampleAudioSrc = newExampleAudioSrc,
            )
        }
        return UnitPayload(
            unit = unit,
            lessons = lessons,
            challenges = challenges,
            options = options,
            passages = passages,
        )
    }

    private data class Ctx(
        val challengeId: Int = -1,
        val preserveBillete: Boolean = false,
        val preservePiso: Boolean = false,
    )

    private val PHRASES: List<Pair<String, String>> = listOf(
        "El ordenador prestado" to "La computadora prestada",
        "un ordenador moderno" to "una computadora moderna",
        "había olvidado el ordenador en casa. Como tenía que entregar un trabajo aquella tarde, le pidió a su compañera Clara que le prestara el suyo. Ella lo abrió" to
            "había olvidado la computadora en casa. Como tenía que entregar un trabajo aquella tarde, le pidió a su compañera Clara que le prestara la suya. Ella la abrió",
        "Contestad cuando se os llame por vuestro nombre." to "Contesten cuando se les llame por su nombre.",
        "cogió un catarro" to "se resfrió",
        "es mejor que cojas la baja." to "es mejor que pidas incapacidad.",
        "No os comáis ningún bombón" to "No se coman ningún bombón",
        "¿Cuántos malvaviscos os comisteis" to "¿Cuántos malvaviscos se comieron",
        "No os dejéis arrastrar" to "No se dejen arrastrar",
        "¿Y creéis de veras que os van a exonerar" to "¿Y creen de veras que los van a exonerar",
        "¿Por qué os resulta tan difícil" to "¿Por qué les resulta tan difícil",
        "No os voy a conceder" to "No les voy a conceder",
        "¿Os van a convidar?" to "¿Los van a convidar?",
        "¿No os enseñaron" to "¿No les enseñaron",
        "con tostadas" to "con pan tostado",
        "los deberes" to "la tarea",
        "muchos deberes" to "mucha tarea",
        "sus deberes" to "su tarea",
        "El chándal está todo arrugado." to "Los pants están todos arrugados.",
        "Qué guay" to "Qué genial",
        "he, has, ha, hemos, habéis, han" to "he, has, ha, hemos, han",
        "me, te, le, nos, os, les" to "me, te, le, nos, les",
    )

    private val WORDS: List<Pair<String, String>> = listOf(
        "ordenador prestado" to "computadora prestada",
        "el ordenador" to "la computadora",
        "un ordenador" to "una computadora",
        "del ordenador" to "de la computadora",
        "al ordenador" to "a la computadora",
        "los ordenadores" to "las computadoras",
        "ordenadores" to "computadoras",
        "ordenador" to "computadora",
        "coche" to "carro",
        "coches" to "carros",
        "móvil" to "celular",
        "móviles" to "celulares",
        "zumo" to "jugo",
        "zumos" to "jugos",
        "aparcamiento" to "estacionamiento",
        "aparcamientos" to "estacionamientos",
        "aparcar" to "estacionar",
        "ascensor" to "elevador",
        "chaval" to "chavo",
        "jersey" to "suéter",
        "una tostada" to "un pan tostado",
        "la tostada" to "el pan tostado",
        "tostada" to "pan tostado",
        "una nevera nueva" to "un refrigerador nuevo",
        "una nevera" to "un refrigerador",
        "la nevera" to "el refrigerador",
        "frigorífico" to "refrigerador",
        "nevera" to "refrigerador",
        "el bolígrafo" to "la pluma",
        "bolígrafo" to "pluma",
        "bañador" to "traje de baño",
        "melocotón" to "durazno",
        "furgoneta" to "camioneta",
        "bocadillo" to "torta",
        "bocadillos" to "tortas",
        "patatas" to "papas",
        "patata" to "papa",
        "chaqueta" to "chamarra",
        "camarero" to "mesero",
        "camarera" to "mesera",
        "camareros" to "meseros",
        "camareras" to "meseras",
        "billete" to "boleto",
        "billetes" to "boletos",
        "euro" to "peso",
        "euros" to "pesos",
        "las gafas" to "los lentes",
        "unas gafas" to "unos lentes",
        "gafas rojas" to "lentes rojos",
        "gafas" to "lentes",
        "la tarta" to "el pastel",
        "una tarta" to "un pastel",
        "las tartas" to "los pasteles",
        "tarta" to "pastel",
        "los pisos" to "los departamentos",
        "esos pisos" to "esos departamentos",
        "el piso" to "el departamento",
        "un piso" to "un departamento",
        "del piso" to "del departamento",
        "al piso" to "al departamento",
        "piso" to "departamento",
        "cogería" to "tomaría",
        "cogiera" to "tomara",
        "cogieron" to "tomaron",
        "cogiendo" to "tomando",
        "cogemos" to "tomamos",
        "cogido" to "tomado",
        "coger" to "tomar",
        "cogí" to "tomé",
        "cogió" to "tomó",
        "cogio" to "tomo",
        "coge" to "toma",
        "cogen" to "toman",
        "conducir" to "manejar",
        "conducimos" to "manejamos",
        "conduzco" to "manejo",
        "conduces" to "manejas",
        "conduce" to "maneja",
        "condujo" to "manejó",
        "vosotros" to "ustedes",
        "vosotras" to "ustedes",
        "vuestro" to "su",
        "vuestra" to "su",
        "vuestros" to "sus",
        "vuestras" to "sus",
        "habéis" to "han",
        "hacéis" to "hacen",
        "estéis" to "estén",
        "estáis" to "están",
        "corráis" to "corran",
        "visitaréis" to "visitarán",
        "hablaréis" to "hablarán",
        "comeréis" to "comerán",
        "llegáis" to "llegan",
        "viviríais" to "vivirían",
        "compraríais" to "comprarían",
        "sabíais" to "sabían",
        "hubieseis" to "hubieran",
        "hubierais" to "hubieran",
        "tenéis" to "tienen",
        "podéis" to "pueden",
        "queréis" to "quieren",
        "sois" to "son",
        "vais" to "van",
        "coméis" to "comen",
        "vivís" to "viven",
        "venís" to "vienen",
        "habláis" to "hablan",
        "venid" to "vengan",
        "escuchad" to "escuchen",
        "comíais" to "comían",
        "deberíais" to "deberían",
        "podáis" to "puedan",
        "comáis" to "coman",
        "visteis" to "vieron",
        "comisteis" to "comieron",
        "dejéis" to "dejen",
        "creéis" to "creen",
        "seguís" to "siguen",
        "mirad" to "miren",
        "contestad" to "contesten",
        "probad" to "prueben",
        "cogeré" to "tomaré",
        "cojas" to "pidas",
        "tostadas" to "panes tostados",
        "deberes" to "tarea",
        "chándal" to "pants",
        "guay" to "genial",
        "piscina" to "alberca",
    )

    private const val RULE_30004 =
        "Regular preterite endings: -é, -aste, -ó, -amos, -aron.\n" +
            "nosotros takes -amos, so hablamos. hablábamos is the imperfecto — a habit, not a completed event."

    private const val RULE_FUTURE_MX =
        "The future adds -é, -ás, -á, -emos, -án to the whole infinitive: hablaré, comerás, vivirá. " +
            "The ending changes with the person, not the verb stem."

    private const val RULE_91400 =
        "The fridge is el refrigerador in Mexico (la nevera or el frigorífico in Spain). " +
            "refrigerador is the answer. refrigeradores is plural, while el calls for a singular noun. " +
            "nevar is a verb ('to snow'), not a noun for the blank. estropiar is a misspelling of estropear, not a noun for the blank."

    private const val RULE_94400 =
        "In Spain and Latin America the weather takes the third person singular of hacer, and a habit described for every winter is present: hace. " +
            "hace is the answer. hacen is plural, but impersonal weather expressions are singular. hacerse is reflexive/infinitive and cannot fill the slot. " +
            "hacían is imperfect plural, the wrong tense and number."

    private const val RULE_70015 =
        "The subjunctive plural of estar for ustedes is estén: it takes the -én ending where the present están takes -án.\n" +
            "están is the present indicative, which is a fact rather than a hope, and estar is the infinitive; " +
            "esté is the subjunctive but the wrong person, because that form is for él/ella/usted."

    private const val RULE_80024 =
        "Como si takes the subjunctive perfect, and for ustedes the form is hubieran: the -iera spelling carries the plural.\n" +
            "sabían is the imperfect indicative, which would make the knowing real; haber is the infinitive; " +
            "hubiera and hubieras are singular, and hubiese is singular too."

    private class WordRule(
        val from: String,
        val to: String,
        val isPiso: Boolean = from.contains("piso"),
        val isBillete: Boolean = from == "billete" || from == "billetes",
        val regex: Regex = Regex(
            "(?<![\\p{L}\\p{N}])" + Regex.escape(from) + "(?![\\p{L}\\p{N}])",
            RegexOption.IGNORE_CASE,
        ),
    )

    private val WORD_RULES: List<WordRule> by lazy {
        WORDS.map { (from, to) -> WordRule(from, to) }
    }

    private fun mx(text: String, ctx: Ctx = Ctx()): String {
        if (text.isEmpty()) return text
        var out = text
        for ((from, to) in PHRASES) {
            if (out.contains(from, ignoreCase = true)) {
                out = replaceLiteral(out, from, to)
            }
        }
        if (ctx.challengeId == 93380) {
            // Keep the conducir conjugation lesson intact: its rule teaches a c -> z
            // spelling change that belongs to conducir, not to the regular manejar.
            return out
        }
        for (rule in WORD_RULES) {
            if (rule.isBillete && ctx.preserveBillete) continue
            if (ctx.preservePiso && rule.isPiso) continue
            if (!out.contains(rule.from, ignoreCase = true)) continue
            out = replaceWord(out, rule.regex, rule.to)
        }
        return out
    }

    private fun replaceLiteral(text: String, from: String, to: String): String =
        text.replace(from, to, ignoreCase = true)

    private fun replaceWord(text: String, pattern: Regex, to: String): String {
        return pattern.replace(text) { match ->
            val matched = match.value
            when {
                matched.length > 1 && matched.all { it.isUpperCase() } -> to.uppercase()
                matched.first().isUpperCase() -> to.replaceFirstChar { it.uppercaseChar() }
                else -> to
            }
        }
    }
}
