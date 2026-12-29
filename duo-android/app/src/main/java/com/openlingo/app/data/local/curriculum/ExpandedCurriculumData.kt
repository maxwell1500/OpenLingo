package com.openlingo.app.data.local.curriculum
import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.entities.UnitEntity
import com.openlingo.app.data.local.models.ChallengeType
data class UnitPayload(
    val unit: UnitEntity,
    val lessons: List<LessonEntity>,
    val challenges: List<ChallengeEntity>,
    val options: List<ChallengeOptionEntity>,
    val passages: List<ReadingPassageEntity> = emptyList(),
)

object ExpandedCurriculumData {
    val spanishExpandedUnits: List<UnitPayload> = listOf(
        unit(id = 12, courseId = 1, title = "Unit 3: Food & Dining", description = "Order food, beverages, and ask for the bill at restaurants", orderIndex = 2) {
            lesson(id = 105, title = "Lesson 5: Ordering at a Café", orderIndex = 0)
            lesson(id = 106, title = "Lesson 6: Restaurant Phrases", orderIndex = 1)
            challenge(id = 100510, lessonId = 105, type = ChallengeType.INTRO, question = "Coffee", romaji = "kafˈe", audioSrc = "asset:///audio/es/vocab_cafee.ogg", orderIndex = 0) {
                option(id = 1005010, text = "café", romaji = "kafˈe", correct = true, audioSrc = "asset:///audio/es/vocab_cafee.ogg")
            }
            challenge(id = 100512, lessonId = 105, type = ChallengeType.INTRO, question = "Water", romaji = "ˈagwa", audioSrc = "asset:///audio/es/vocab_agua.ogg", orderIndex = 1) {
                option(id = 1005012, text = "agua", romaji = "ˈagwa", correct = true, audioSrc = "asset:///audio/es/vocab_agua.ogg")
            }
            challenge(id = 100513, lessonId = 105, type = ChallengeType.INTRO, question = "Bread", romaji = "pan", audioSrc = "asset:///audio/es/vocab_pan.ogg", orderIndex = 2) {
                option(id = 1005013, text = "pan", romaji = "pan", correct = true, audioSrc = "asset:///audio/es/vocab_pan.ogg")
            }
            challenge(id = 100514, lessonId = 105, type = ChallengeType.INTRO, question = "Glass", romaji = "bˈaso", audioSrc = "asset:///audio/es/vocab_vaso.ogg", orderIndex = 3) {
                option(id = 1005014, text = "vaso", romaji = "bˈaso", correct = true, audioSrc = "asset:///audio/es/vocab_vaso.ogg")
            }
            challenge(id = 100515, lessonId = 105, type = ChallengeType.INTRO, question = "Cold (feminine)", romaji = "frˈia", audioSrc = "asset:///audio/es/vocab_friia.ogg", orderIndex = 4) {
                option(id = 1005015, text = "fría", romaji = "frˈia", correct = true, audioSrc = "asset:///audio/es/vocab_friia.ogg")
            }
            challenge(id = 100511, lessonId = 105, type = ChallengeType.INTRO, question = "Please (review)", romaji = "por fabhˈor", audioSrc = "asset:///audio/es/vocab_por_favor.ogg", orderIndex = 5) {
                option(id = 1005011, text = "por favor", romaji = "por fabhˈor", correct = true, audioSrc = "asset:///audio/es/vocab_por_favor.ogg")
            }
            challenge(id = 230100, lessonId = 105, type = ChallengeType.INTRO, question = "Beer", audioSrc = "asset:///audio/es/vocab_cerveza.ogg", orderIndex = 6) {
                option(id = 2301000, text = "cerveza", correct = true, audioSrc = "asset:///audio/es/vocab_cerveza.ogg")
            }
            challenge(id = 230101, lessonId = 105, type = ChallengeType.INTRO, question = "Milk", audioSrc = "asset:///audio/es/vocab_leche.ogg", orderIndex = 7) {
                option(id = 2301001, text = "leche", correct = true, audioSrc = "asset:///audio/es/vocab_leche.ogg")
            }
            challenge(id = 230102, lessonId = 105, type = ChallengeType.INTRO, question = "I want (from querer)", audioSrc = "asset:///audio/es/vocab_quiero.ogg", orderIndex = 8) {
                option(id = 2301002, text = "quiero", correct = true, audioSrc = "asset:///audio/es/vocab_quiero.ogg")
            }
            challenge(id = 1017, lessonId = 105, type = ChallengeType.SELECT, question = "Which one means 'A coffee, please'?", orderIndex = 9) {
                option(id = 10057, text = "Un café, por favor", romaji = "un kafˈe por fabhˈor", correct = true, audioSrc = "asset:///audio/es/un_cafe_por_favor.ogg")
                option(id = 10058, text = "Una cerveza fría", correct = false)
                option(id = 10059, text = "Un vaso de leche", correct = false)
            }
            challenge(id = 1018, lessonId = 105, type = ChallengeType.WORD_BANK, question = "Assemble: 'Water and bread'", orderIndex = 10) {
                option(id = 10060, text = "Agua", correct = true)
                option(id = 10061, text = "y", correct = true)
                option(id = 10062, text = "pan", correct = true)
                option(id = 10063, text = "café", correct = false)
                option(id = 10064, text = "por favor", correct = false)
            }
            challenge(id = 1019, lessonId = 105, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/la_cuenta.ogg", orderIndex = 11) {
                option(id = 10065, text = "La cuenta", romaji = "la kwˈenta", correct = true)
                option(id = 10066, text = "El cuenta", correct = false)
                option(id = 10067, text = "Las cuentas", correct = false)
            }
            challenge(id = 230103, lessonId = 106, type = ChallengeType.INTRO, question = "The restaurant", orderIndex = 0) {
                option(id = 2301003, text = "el restaurante", correct = true)
            }
            challenge(id = 230104, lessonId = 106, type = ChallengeType.INTRO, question = "The bill", audioSrc = "asset:///audio/es/la_cuenta.ogg", orderIndex = 1) {
                option(id = 2301004, text = "la cuenta", correct = true, audioSrc = "asset:///audio/es/la_cuenta.ogg")
            }
            challenge(id = 230105, lessonId = 106, type = ChallengeType.INTRO, question = "Where is...?", orderIndex = 2) {
                option(id = 2301005, text = "¿Dónde está...?", correct = true)
            }
            challenge(id = 230106, lessonId = 106, type = ChallengeType.INTRO, question = "Delicious", orderIndex = 3) {
                option(id = 2301006, text = "delicioso", correct = true)
            }
            challenge(id = 230107, lessonId = 106, type = ChallengeType.INTRO, question = "Hot", orderIndex = 4) {
                option(id = 2301007, text = "caliente", correct = true)
            }
            challenge(id = 230117, lessonId = 106, type = ChallengeType.INTRO, question = "Please (review)", orderIndex = 5) {
                option(id = 2301017, text = "por favor", correct = true)
            }
            challenge(id = 230118, lessonId = 106, type = ChallengeType.INTRO, question = "A coffee (review)", orderIndex = 6) {
                option(id = 2301018, text = "un café", correct = true)
            }
            challenge(id = 1020, lessonId = 106, type = ChallengeType.SELECT, question = "How do you ask 'Where is the restaurant?'", orderIndex = 7) {
                option(id = 10068, text = "¿Dónde está el restaurante?", romaji = "dˈonde estˈa el rrestaurˈante", correct = true, audioSrc = "asset:///audio/es/donde_esta_el_restaurante.ogg")
                option(id = 10069, text = "¿Dónde está la estación?", correct = false)
                option(id = 10070, text = "¿Qué hora es?", correct = false)
            }
            challenge(id = 1021, lessonId = 106, type = ChallengeType.WORD_BANK, question = "Assemble: 'The bill, please'", orderIndex = 8) {
                option(id = 10071, text = "La cuenta", romaji = "la kwˈenta", correct = true, audioSrc = "asset:///audio/es/la_cuenta.ogg")
                option(id = 10072, text = "por favor", correct = true)
                option(id = 10073, text = "gracias", correct = false)
                option(id = 10074, text = "buenos días", correct = false)
            }
            challenge(id = 1022, lessonId = 106, type = ChallengeType.SELECT, question = "Which one means 'Delicious'?", orderIndex = 9) {
                option(id = 10075, text = "Delicioso", correct = true)
                option(id = 10076, text = "Caliente", correct = false)
                option(id = 10077, text = "Frío", correct = false)
            }
            challenge(id = 1080, lessonId = 106, type = ChallengeType.MATCH_PAIRS, question = "Match the café words", orderIndex = 10) {
                option(id = 10300, text = "Café", romaji = "kafˈe", correct = true, audioSrc = "asset:///audio/es/un_cafe_por_favor.ogg")
                option(id = 10301, text = "Coffee", correct = true)
                option(id = 10302, text = "Cuenta", romaji = "kwˈenta", correct = true, audioSrc = "asset:///audio/es/la_cuenta.ogg")
                option(id = 10303, text = "Bill", correct = true)
                option(id = 10304, text = "Agua", correct = true)
                option(id = 10305, text = "Water", correct = true)
            }
            challenge(id = 1081, lessonId = 106, type = ChallengeType.SELECT, question = "Dialogue at the café:\nCamarero: \"¿Qué desea tomar?\"\nCliente: \"Un café, por favor.\"\nWhat did the customer order?", orderIndex = 11) {
                option(id = 10306, text = "A coffee", correct = true, audioSrc = "asset:///audio/es/un_cafe_por_favor.ogg")
                option(id = 10307, text = "A beer", correct = false)
                option(id = 10308, text = "A glass of water", correct = false)
            }
            challenge(id = 110001, lessonId = 105, type = ChallengeType.SELECT, question = "Which one means 'A glass of water, please'?", orderIndex = 12) {
                option(id = 8000001, text = "Un vaso de agua, por favor", correct = true)
                option(id = 8000002, text = "Una taza de café, por favor", correct = false)
                option(id = 8000003, text = "Una cerveza fría", correct = false)
            }
            challenge(id = 110003, lessonId = 105, type = ChallengeType.FILL_BLANK, question = "Yo ___ una cerveza fría. (I want a cold beer)", orderIndex = 13, grammaticalFocus = "es.present_person", acceptedAnswers = "quiero", ruleText = "Present of querer for yo: quiero ('I want').\nquieres belongs to tú and quieren to ellos.") {
                option(id = 8000008, text = "quiero", correct = true)
                option(id = 8000009, text = "quieres", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000010, text = "quieren", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110004, lessonId = 105, type = ChallengeType.MATCH_PAIRS, question = "Match the café items", orderIndex = 14) {
                option(id = 8000011, text = "El pan", correct = true)
                option(id = 8000012, text = "The bread", correct = true)
                option(id = 8000013, text = "La leche", correct = true)
                option(id = 8000014, text = "The milk", correct = true)
                option(id = 8000015, text = "La cerveza", correct = true)
                option(id = 8000016, text = "The beer", correct = true)
            }
            challenge(id = 110006, lessonId = 106, type = ChallengeType.FILL_BLANK, question = "La cuenta, por ___.", orderIndex = 12, acceptedAnswers = "favor", ruleText = "'por favor' means 'please'.\n'La cuenta, por favor' is the standard polite way to ask for the bill.") {
                option(id = 8000021, text = "favor", correct = true)
                option(id = 8000022, text = "gracias", correct = false)
                option(id = 8000023, text = "buenos", correct = false)
            }
        },
        unit(id = 13, courseId = 1, title = "Unit 4: Daily Routine & Action Verbs", description = "Learn essential -ar, -er, and -ir verbs: hablar, comer, vivir", orderIndex = 3) {
            lesson(id = 107, title = "Lesson 7: Everyday Actions", orderIndex = 0)
            lesson(id = 108, title = "Lesson 8: Studying & Habits", orderIndex = 1)
            challenge(id = 10270, lessonId = 107, type = ChallengeType.INTRO, question = "I speak (-ar verb)", orderIndex = 0) {
                option(id = 300260, text = "Hablo", correct = true)
            }
            challenge(id = 10271, lessonId = 107, type = ChallengeType.INTRO, question = "I eat (-er verb)", orderIndex = 1) {
                option(id = 300261, text = "Como", correct = true)
            }
            challenge(id = 10272, lessonId = 107, type = ChallengeType.INTRO, question = "I live (-ir verb)", orderIndex = 2) {
                option(id = 300262, text = "Vivo", correct = true)
            }
            challenge(id = 10273, lessonId = 107, type = ChallengeType.INTRO, question = "Madrid", orderIndex = 3) {
                option(id = 300263, text = "Madrid", correct = true)
            }
            challenge(id = 1023, lessonId = 107, type = ChallengeType.SELECT, question = "What is 'I speak Spanish'?", orderIndex = 4, grammaticalFocus = "es.present_person", ruleText = "Regular -ar verbs in the present drop -ar and add -o for 'yo': yo hablo 'I speak'. 'Yo hablas español' uses the tú ending -as instead of -o, and 'Yo como manzana' is a different verb. español is the word for Spanish.") {
                option(id = 10078, text = "Yo hablo español", romaji = "yˈo ˈabhlo españˈol", correct = true, audioSrc = "asset:///audio/es/yo_hablo_espanol.ogg")
                option(id = 10079, text = "Yo hablas español", correct = false, errorTag = "WRONG_PERSON")
                option(id = 10080, text = "Yo como manzana", correct = false)
            }
            challenge(id = 10274, lessonId = 107, type = ChallengeType.SELECT, question = "Translate: 'I eat apples'", orderIndex = 5, grammaticalFocus = "es.present_person", ruleText = "Regular -er verbs in the present drop -er and add -o for 'yo': yo como 'I eat'. 'Yo comes manzanas' uses the tú ending -es instead of -o, and 'Yo vivo en manzanas' is a different verb. manzanas means apples.") {
                option(id = 300264, text = "Yo como manzanas", correct = true)
                option(id = 300265, text = "Yo comes manzanas", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300266, text = "Yo vivo en manzanas", correct = false)
            }
            challenge(id = 1024, lessonId = 107, type = ChallengeType.WORD_BANK, question = "Assemble: 'I live in Madrid'", orderIndex = 6, grammaticalFocus = "es.present_person", ruleText = "Regular -ir verbs in the present drop the -ir and add the person ending: yo vivo, tú vives, él vive, nosotros vivimos, ellos viven.\nAfter 'yo' the ending is always -o: neither vives nor viven can follow it.") {
                option(id = 10081, text = "Yo vivo", correct = true)
                option(id = 10082, text = "en", correct = true)
                option(id = 10083, text = "Madrid", correct = true)
                option(id = 10084, text = "viven", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300000, text = "vive", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 1025, lessonId = 107, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/yo_como_manzanas.ogg", orderIndex = 7) {
                option(id = 10085, text = "Yo como manzanas", romaji = "yˈo komo manzˈanas", correct = true)
                option(id = 10086, text = "Yo como mañana", correct = false)
                option(id = 10087, text = "Yo cómo manzanas", correct = false)
            }
            challenge(id = 99000, lessonId = 107, type = ChallengeType.CONJUGATE, question = "Which present form of hablar goes with 'yo'?", orderIndex = 8, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of hablar for yo is hablo.\nhablas is tú, habla is él/ella, and hablan is ellos/ellas.") {
                option(id = 7400000, text = "hablo", correct = true)
                option(id = 7400001, text = "hablas", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400002, text = "habla", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400003, text = "hablan", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 99020, lessonId = 107, type = ChallengeType.CONJUGATE, question = "Which present form of ser goes with 'él'?", orderIndex = 9, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of ser for él is es.\nsoy is yo, eres is tú, and son is ellos/ellas.") {
                option(id = 7400010, text = "es", correct = true)
                option(id = 7400011, text = "soy", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400012, text = "eres", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400013, text = "son", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 99040, lessonId = 107, type = ChallengeType.CONJUGATE, question = "Which present form of comer goes with 'nosotros'?", orderIndex = 10, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of comer for nosotros is comemos.\ncomo is yo, comes is tú, and comen is ellos/ellas.") {
                option(id = 7400020, text = "comemos", correct = true)
                option(id = 7400021, text = "como", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400022, text = "comes", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400023, text = "comen", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110002, lessonId = 107, type = ChallengeType.CONJUGATE, question = "Which present form of vivir goes with 'tú'?", orderIndex = 11, grammaticalFocus = "es.present_person", ruleText = "Regular -ir verbs in the present: yo vivo, tú vives, él vive, nosotros vivimos.\nAfter 'tú' the ending is -es: vives.") {
                option(id = 8000004, text = "vives", correct = true)
                option(id = 8000005, text = "vivo", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000006, text = "vivimos", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000007, text = "viven", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110005, lessonId = 108, type = ChallengeType.CONJUGATE, question = "Which present form of beber goes with 'yo'?", orderIndex = 8, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of beber for yo is bebo.\nbebes is tú, bebe is él/ella, and beben is ellos/ellas.") {
                option(id = 8000017, text = "bebo", correct = true)
                option(id = 8000018, text = "bebes", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000019, text = "bebe", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000020, text = "beben", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110007, lessonId = 108, type = ChallengeType.CONJUGATE, question = "Which present form of beber goes with 'nosotros'?", orderIndex = 9, grammaticalFocus = "es.present_person", ruleText = "Regular -er verbs take -emos for nosotros: beber → bebemos.\nbebo is yo, bebes is tú, and beben is ellos.") {
                option(id = 8000024, text = "bebemos", correct = true)
                option(id = 8000025, text = "bebo", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000026, text = "beben", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000027, text = "bebes", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 10260, lessonId = 108, type = ChallengeType.INTRO, question = "We study", orderIndex = 0) {
                option(id = 300184, text = "Estudiamos", romaji = "estudjˈamos", correct = true)
            }
            challenge(id = 10261, lessonId = 108, type = ChallengeType.INTRO, question = "Spanish", orderIndex = 1) {
                option(id = 300185, text = "El español", romaji = "el espaˈɲol", correct = true)
            }
            challenge(id = 10262, lessonId = 108, type = ChallengeType.INTRO, question = "He eats", orderIndex = 2) {
                option(id = 300186, text = "Él come", romaji = "el ˈkome", correct = true)
            }
            challenge(id = 10263, lessonId = 108, type = ChallengeType.INTRO, question = "Bread", orderIndex = 3) {
                option(id = 300187, text = "El pan", romaji = "el ˈpan", correct = true)
            }
            challenge(id = 1026, lessonId = 108, type = ChallengeType.SELECT, question = "Translate: 'We study Spanish'", orderIndex = 4) {
                option(id = 10088, text = "Nosotros estudiamos español", correct = true)
                option(id = 300188, text = "Nosotros hablamos español", correct = false)
                option(id = 300189, text = "Nosotros comemos pan", correct = false)
            }
            challenge(id = 10264, lessonId = 108, type = ChallengeType.SELECT, question = "Translate: 'He eats bread'", orderIndex = 5) {
                option(id = 300190, text = "Él come pan", correct = true)
                option(id = 300191, text = "Él come español", correct = false)
                option(id = 300192, text = "Él estudia pan", correct = false)
            }
            challenge(id = 1027, lessonId = 108, type = ChallengeType.WORD_BANK, question = "Assemble: 'He eats bread'", orderIndex = 6, grammaticalFocus = "es.present_person", ruleText = "Regular -er verbs in the present: yo como, tú comes, él come, nosotros comemos, ellos comen.\nÉl takes the third person ending, so él come. como is also the word 'as' — in this frame only come fits.") {
                option(id = 10090, text = "Él", correct = true)
                option(id = 10091, text = "come", correct = true)
                option(id = 10092, text = "pan", correct = true)
                option(id = 10093, text = "como", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300001, text = "comen", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 10265, lessonId = 108, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/estudio_espanol_para_viajar_a_espana.ogg", orderIndex = 7, grammaticalFocus = "es.present_person", ruleText = "An -ar verb in the present drops the -ar and adds the person ending: yo estudio, tú estudias, él estudia, nosotros estudiamos, ellos estudian.\nAfter 'yo' the ending is always -o: neither estudiamos nor estudió can follow it.") {
                option(id = 300193, text = "Estudio español para viajar a España", romaji = "estˈudhio españˈol pˈara biajˈar a espˈaña", correct = true, audioSrc = "asset:///audio/es/estudio_espanol_para_viajar_a_espana.ogg")
                option(id = 300194, text = "Estudiamos español para viajar a España", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300195, text = "Estudió español para viajar a España", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 99060, lessonId = 107, type = ChallengeType.CONJUGATE, question = "Which present form of vivir goes with 'ellos'?", orderIndex = 12, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of vivir for ellos is viven.\nvivo belongs to yo, vivía is the imperfecto, and vivieron the preterite, so none fills a present 'ellos' slot.") {
                option(id = 7400030, text = "viven", correct = true)
                option(id = 7400031, text = "vivo", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400032, text = "vivía", correct = false, errorTag = "WRONG_TENSE")
                option(id = 7400033, text = "vivieron", correct = false, errorTag = "WRONG_TENSE")
            }
        },
        unit(id = 14, courseId = 1, title = "Unit 5: City & Navigation", description = "Ask for directions, numbers, days, and telling time", orderIndex = 4) {
            lesson(id = 109, title = "Lesson 9: Finding Places", orderIndex = 0)
            lesson(id = 1200, title = "Lesson 10: Numbers, Days & Time", orderIndex = 1)
            challenge(id = 10280, lessonId = 109, type = ChallengeType.INTRO, question = "To the right", orderIndex = 0) {
                option(id = 300170, text = "A la derecha", correct = true)
            }
            challenge(id = 10281, lessonId = 109, type = ChallengeType.INTRO, question = "To the left", orderIndex = 1) {
                option(id = 300171, text = "A la izquierda", correct = true)
            }
            challenge(id = 10282, lessonId = 109, type = ChallengeType.INTRO, question = "Straight ahead", orderIndex = 2) {
                option(id = 300172, text = "Todo recto", correct = true)
            }
            challenge(id = 10283, lessonId = 109, type = ChallengeType.INTRO, question = "The station", audioSrc = "asset:///audio/es/la_estacion.ogg", orderIndex = 3) {
                option(id = 300173, text = "La estación", correct = true, audioSrc = "asset:///audio/es/la_estacion.ogg")
            }
            challenge(id = 230108, lessonId = 109, type = ChallengeType.INTRO, question = "The hotel", orderIndex = 4) {
                option(id = 2301008, text = "El hotel", correct = true)
            }
            challenge(id = 230109, lessonId = 109, type = ChallengeType.INTRO, question = "is (location, from estar)", orderIndex = 5) {
                option(id = 2301009, text = "está", correct = true)
            }
            challenge(id = 230110, lessonId = 109, type = ChallengeType.INTRO, question = "Here", orderIndex = 6) {
                option(id = 2301010, text = "aquí", correct = true)
            }
            challenge(id = 1028, lessonId = 109, type = ChallengeType.SELECT, question = "Which phrase means 'To the right'?", orderIndex = 7) {
                option(id = 10094, text = "A la derecha", correct = true)
                option(id = 10095, text = "A la izquierda", correct = false)
                option(id = 10096, text = "Todo recto", correct = false)
            }
            challenge(id = 10284, lessonId = 109, type = ChallengeType.SELECT, question = "Which phrase means 'To the left'?", orderIndex = 8) {
                option(id = 300174, text = "A la izquierda", correct = true)
                option(id = 300175, text = "A la derecha", correct = false)
                option(id = 300176, text = "Todo recto", correct = false)
            }
            challenge(id = 1029, lessonId = 109, type = ChallengeType.WORD_BANK, question = "Assemble: 'The hotel is here'", orderIndex = 9, grammaticalFocus = "es.ser_estar", ruleText = "estar marks location and temporary states: El hotel está aquí.\nser marks identity and lasting qualities: El hotel es grande, La casa es mi casa. With a place word you need está; están would not agree with the singular 'el hotel'.") {
                option(id = 10097, text = "El hotel", correct = true)
                option(id = 10098, text = "está", correct = true)
                option(id = 10099, text = "aquí", correct = true)
                option(id = 10100, text = "es", correct = false, errorTag = "WRONG_COPULA")
                option(id = 300002, text = "están", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 10285, lessonId = 109, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/la_estacion.ogg", orderIndex = 10) {
                option(id = 300177, text = "La estación", correct = true)
                option(id = 300178, text = "El hotel", correct = false)
                option(id = 300179, text = "La calle", correct = false)
            }
            challenge(id = 99080, lessonId = 109, type = ChallengeType.CONJUGATE, question = "Which present form of tener goes with 'yo'?", orderIndex = 11, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of tener for yo is tengo.\ntiene is él/ella, tienes is tú, and tienen is ellos/ellas.") {
                option(id = 7400040, text = "tengo", correct = true)
                option(id = 7400041, text = "tiene", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400042, text = "tienes", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400043, text = "tienen", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 230111, lessonId = 1200, type = ChallengeType.INTRO, question = "What time is it?", orderIndex = 0) {
                option(id = 2301011, text = "¿Qué hora es?", correct = true)
            }
            challenge(id = 230112, lessonId = 1200, type = ChallengeType.INTRO, question = "Monday", orderIndex = 1) {
                option(id = 2301012, text = "El lunes", correct = true)
            }
            challenge(id = 230113, lessonId = 1200, type = ChallengeType.INTRO, question = "Three", orderIndex = 2) {
                option(id = 2301013, text = "tres", correct = true)
            }
            challenge(id = 230114, lessonId = 1200, type = ChallengeType.INTRO, question = "Eight", orderIndex = 3) {
                option(id = 2301014, text = "ocho", correct = true)
            }
            challenge(id = 230115, lessonId = 1200, type = ChallengeType.INTRO, question = "We go (from ir)", orderIndex = 4) {
                option(id = 2301015, text = "vamos", correct = true)
            }
            challenge(id = 230116, lessonId = 1200, type = ChallengeType.INTRO, question = "It is (for plural hours 2–12)", orderIndex = 5) {
                option(id = 2301016, text = "Son las", correct = true)
            }
            challenge(id = 110010, lessonId = 1200, type = ChallengeType.SELECT, question = "How do you ask 'What time is it?'", orderIndex = 6) {
                option(id = 8000030, text = "¿Qué hora es?", correct = true)
                option(id = 8000031, text = "¿Dónde está?", correct = false)
                option(id = 8000032, text = "¿Cuánto cuesta?", correct = false)
            }
            challenge(id = 110011, lessonId = 1200, type = ChallengeType.SELECT, question = "Which word means 'Monday'?", orderIndex = 7) {
                option(id = 8000033, text = "El lunes", correct = true)
                option(id = 8000034, text = "El viernes", correct = false)
                option(id = 8000035, text = "El domingo", correct = false)
            }
            challenge(id = 110012, lessonId = 1200, type = ChallengeType.WORD_BANK, question = "Assemble: 'It is three o'clock'", orderIndex = 8, grammaticalFocus = "es.ser_present", ruleText = "Telling time uses ser: 'Son las tres' for plural hours (2–12) and 'Es la una' for 1 o'clock.\nestán is the wrong verb and soy is 1st person.") {
                option(id = 8000036, text = "Son", correct = true)
                option(id = 8000037, text = "las", correct = true)
                option(id = 8000038, text = "tres", correct = true)
                option(id = 8000039, text = "Están", correct = false, errorTag = "WRONG_COPULA")
                option(id = 8000040, text = "Soy", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110013, lessonId = 1200, type = ChallengeType.MATCH_PAIRS, question = "Match the numbers and days", orderIndex = 9) {
                option(id = 8000041, text = "Cinco", correct = true)
                option(id = 8000042, text = "Five", correct = true)
                option(id = 8000043, text = "Diez", correct = true)
                option(id = 8000044, text = "Ten", correct = true)
                option(id = 8000045, text = "Hoy", correct = true)
                option(id = 8000046, text = "Today", correct = true)
                option(id = 8000047, text = "Mañana", correct = true)
                option(id = 8000048, text = "Tomorrow", correct = true)
            }
            challenge(id = 110014, lessonId = 1200, type = ChallengeType.CONJUGATE, question = "Which present form of ir goes with 'nosotros'?", orderIndex = 10, grammaticalFocus = "es.present_person", ruleText = "The present of ir is irregular: voy, vas, va, vamos, van.\nFor nosotros it is vamos.") {
                option(id = 8000049, text = "vamos", correct = true)
                option(id = 8000050, text = "voy", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000051, text = "van", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000052, text = "vas", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110015, lessonId = 1200, type = ChallengeType.FILL_BLANK, question = "El tren sale a las ___. (The train leaves at eight)", orderIndex = 11, acceptedAnswers = "ocho", ruleText = "ocho means 'eight': El tren sale a las ocho ('The train leaves at eight').") {
                option(id = 8000053, text = "ocho", correct = true)
                option(id = 8000054, text = "lunes", correct = false)
                option(id = 8000055, text = "calle", correct = false)
            }
            challenge(id = 110016, lessonId = 1200, type = ChallengeType.CONJUGATE, question = "Which present form of ser goes with 'tú'?", orderIndex = 12, heldOut = true, grammaticalFocus = "es.ser_present", ruleText = "The present of ser for tú is eres.\nsoy belongs to yo, son to ellos/ellas, and estás is estar.") {
                option(id = 8000056, text = "eres", correct = true)
                option(id = 8000057, text = "soy", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000058, text = "son", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000059, text = "estás", correct = false, errorTag = "WRONG_COPULA")
            }
        },
    ).withLegacyIntroAudio()
    val japaneseExpandedUnits: List<UnitPayload> = listOf(
        unit(id = 22, courseId = 2, title = "Unit 3: Loanwords & Katakana", description = "Learn Katakana vocabulary: コーヒー, パン, テレビ, ホテル", orderIndex = 2) {
            lesson(id = 2203, title = "Lesson 14: Katakana Primer 1", orderIndex = 0)
            lesson(id = 22031, title = "Lesson 15: Katakana Primer 2", orderIndex = 1)
            lesson(id = 204, title = "Lesson 16: Café Katakana", orderIndex = 2)
            lesson(id = 205, title = "Lesson 17: Modern Items", orderIndex = 3)
            challenge(id = 220300, lessonId = 2203, type = ChallengeType.INTRO, question = "Long vowel mark (stretches the vowel before it)", orderIndex = 0, ruleText = "Katakana writes loanwords from other languages. A dash (ー) stretches the vowel sound before it, as in コーヒー (koohii).") {
                option(id = 2203000, text = "ー", romaji = "—", correct = true)
            }
            challenge(id = 220301, lessonId = 2203, type = ChallengeType.INTRO, question = "Sound: ko", orderIndex = 1) {
                option(id = 2203001, text = "コ", romaji = "ko", correct = true)
            }
            challenge(id = 230040, lessonId = 2203, type = ChallengeType.INTRO, question = "Sound: hi", orderIndex = 2) {
                option(id = 2300050, text = "ヒ", romaji = "hi", correct = true)
            }
            challenge(id = 220302, lessonId = 2203, type = ChallengeType.INTRO, question = "Sound: n", orderIndex = 3) {
                option(id = 2203002, text = "ン", romaji = "n", correct = true)
            }
            challenge(id = 220303, lessonId = 2203, type = ChallengeType.INTRO, question = "Sound: te", orderIndex = 4) {
                option(id = 2203003, text = "テ", romaji = "te", correct = true)
            }
            challenge(id = 220307, lessonId = 2203, type = ChallengeType.INTRO, question = "Sound: re", orderIndex = 5) {
                option(id = 2203013, text = "レ", romaji = "re", correct = true)
            }
            challenge(id = 220304, lessonId = 2203, type = ChallengeType.SELECT, question = "Which katakana marks a long vowel?", orderIndex = 6) {
                option(id = 2203004, text = "ー", correct = true)
                option(id = 2203005, text = "コ", correct = false)
                option(id = 2203006, text = "ン", correct = false)
            }
            challenge(id = 220305, lessonId = 2203, type = ChallengeType.SELECT, question = "Which katakana is 'te'?", orderIndex = 7) {
                option(id = 2203007, text = "テ", correct = true)
                option(id = 2203008, text = "レ", correct = false)
                option(id = 2203009, text = "ヒ", correct = false)
            }
            challenge(id = 230044, lessonId = 2203, type = ChallengeType.SELECT, question = "Which katakana is 'hi'?", orderIndex = 8) {
                option(id = 2300054, text = "ヒ", correct = true)
                option(id = 2300055, text = "コ", correct = false)
                option(id = 2300056, text = "ン", correct = false)
            }
            challenge(id = 240023, lessonId = 2203, type = ChallengeType.SELECT, question = "Which katakana is 'ko'?", orderIndex = 9) {
                option(id = 2400067, text = "コ", correct = true)
                option(id = 2400068, text = "ヒ", correct = false)
                option(id = 2400069, text = "テ", correct = false)
            }
            challenge(id = 240024, lessonId = 2203, type = ChallengeType.SELECT, question = "Which katakana is 'n'?", orderIndex = 10) {
                option(id = 2400070, text = "ン", correct = true)
                option(id = 2400071, text = "レ", correct = false)
                option(id = 2400072, text = "ー", correct = false)
            }
            challenge(id = 240025, lessonId = 2203, type = ChallengeType.SELECT, question = "Which katakana is 're'?", orderIndex = 11) {
                option(id = 2400073, text = "レ", correct = true)
                option(id = 2400074, text = "テ", correct = false)
                option(id = 2400075, text = "コ", correct = false)
            }
            challenge(id = 230041, lessonId = 22031, type = ChallengeType.INTRO, question = "Sound: ru", orderIndex = 0) {
                option(id = 2300051, text = "ル", romaji = "ru", correct = true)
            }
            challenge(id = 220308, lessonId = 22031, type = ChallengeType.INTRO, question = "Sound: ka", orderIndex = 1) {
                option(id = 2203014, text = "カ", romaji = "ka", correct = true)
            }
            challenge(id = 230042, lessonId = 22031, type = ChallengeType.INTRO, question = "Sound: me", orderIndex = 2) {
                option(id = 2300052, text = "メ", romaji = "me", correct = true)
            }
            challenge(id = 230043, lessonId = 22031, type = ChallengeType.INTRO, question = "Sound: ra", orderIndex = 3) {
                option(id = 2300053, text = "ラ", romaji = "ra", correct = true)
            }
            challenge(id = 220309, lessonId = 22031, type = ChallengeType.INTRO, question = "Sound: pa", orderIndex = 4) {
                option(id = 2203015, text = "パ", romaji = "pa", correct = true)
            }
            challenge(id = 220310, lessonId = 22031, type = ChallengeType.INTRO, question = "Sound: bi", orderIndex = 5) {
                option(id = 2203016, text = "ビ", romaji = "bi", correct = true)
            }
            challenge(id = 220311, lessonId = 22031, type = ChallengeType.INTRO, question = "Sound: ho", orderIndex = 6) {
                option(id = 2203017, text = "ホ", romaji = "ho", correct = true)
            }
            challenge(id = 220306, lessonId = 22031, type = ChallengeType.SELECT, question = "Which katakana is 'pa'?", orderIndex = 7) {
                option(id = 2203010, text = "パ", correct = true)
                option(id = 2203011, text = "ビ", correct = false)
                option(id = 2203012, text = "ホ", correct = false)
            }
            challenge(id = 230045, lessonId = 22031, type = ChallengeType.SELECT, question = "Which katakana is 'ra'?", orderIndex = 8) {
                option(id = 2300057, text = "ラ", correct = true)
                option(id = 2300058, text = "ル", correct = false)
                option(id = 2300059, text = "メ", correct = false)
            }
            challenge(id = 2300460, lessonId = 22031, type = ChallengeType.SELECT, question = "Which katakana is 'ka'?", orderIndex = 9) {
                option(id = 23000600, text = "カ", correct = true)
                option(id = 23000601, text = "ホ", correct = false)
                option(id = 23000602, text = "メ", correct = false)
            }
            challenge(id = 240026, lessonId = 22031, type = ChallengeType.SELECT, question = "Which katakana is 'ru'?", orderIndex = 10) {
                option(id = 2400076, text = "ル", correct = true)
                option(id = 2400077, text = "ラ", correct = false)
                option(id = 2400078, text = "メ", correct = false)
            }
            challenge(id = 240027, lessonId = 22031, type = ChallengeType.SELECT, question = "Which katakana is 'me'?", orderIndex = 11) {
                option(id = 2400079, text = "メ", correct = true)
                option(id = 2400080, text = "カ", correct = false)
                option(id = 2400081, text = "パ", correct = false)
            }
            challenge(id = 240028, lessonId = 22031, type = ChallengeType.SELECT, question = "Which katakana is 'bi'?", orderIndex = 12) {
                option(id = 2400082, text = "ビ", correct = true)
                option(id = 2400083, text = "パ", correct = false)
                option(id = 2400084, text = "ホ", correct = false)
            }
            challenge(id = 240029, lessonId = 22031, type = ChallengeType.SELECT, question = "Which katakana is 'ho'?", orderIndex = 13) {
                option(id = 2400085, text = "ホ", correct = true)
                option(id = 2400086, text = "ビ", correct = false)
                option(id = 2400087, text = "カ", correct = false)
            }
            challenge(id = 100516, lessonId = 204, type = ChallengeType.INTRO, question = "Coffee", romaji = "koohii", audioSrc = "asset:///audio/ja/koohii.ogg", orderIndex = 0) {
                option(id = 1005016, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
            }
            challenge(id = 100517, lessonId = 204, type = ChallengeType.INTRO, question = "Television", romaji = "terebi", audioSrc = "asset:///audio/ja/ja_vocab_489.ogg", orderIndex = 1) {
                option(id = 1005017, text = "テレビ", romaji = "terebi", correct = true, audioSrc = "asset:///audio/ja/ja_vocab_489.ogg")
            }
            challenge(id = 230046, lessonId = 204, type = ChallengeType.INTRO, question = "Bread", romaji = "pan", audioSrc = "asset:///audio/ja/pan.ogg", orderIndex = 2) {
                option(id = 2300060, text = "パン", romaji = "pan", correct = true, audioSrc = "asset:///audio/ja/pan.ogg")
            }
            challenge(id = 230047, lessonId = 204, type = ChallengeType.INTRO, question = "To drink (polite)", romaji = "nomimasu", audioSrc = "asset:///audio/ja/nomimasu.ogg", orderIndex = 3) {
                option(id = 2300061, text = "のみます", romaji = "nomimasu", correct = true, audioSrc = "asset:///audio/ja/nomimasu.ogg")
            }
            challenge(id = 2017, lessonId = 204, type = ChallengeType.SELECT, question = "Which one means 'Coffee' in Japanese?", orderIndex = 4) {
                option(id = 20057, text = "コーヒー", romaji = "Koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
                option(id = 20058, text = "おちゃ", romaji = "Ocha", correct = false)
                option(id = 20059, text = "パン", romaji = "Pan", correct = false)
            }
            challenge(id = 2018, lessonId = 204, type = ChallengeType.WORD_BANK, question = "Assemble: 'Coffee, please'", orderIndex = 5, grammaticalFocus = "ja.request_polite", ruleText = "Noun + をください is how you politely ask for an item: コーヒーをください ('a coffee, please').\nDropping ください leaves くれ, which sounds abrupt to a stranger.") {
                option(id = 20060, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
                option(id = 20061, text = "を", romaji = "o", correct = true)
                option(id = 20062, text = "ください", romaji = "kudasai", correct = true)
                option(id = 20063, text = "くれ", romaji = "kure", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 300003, text = "おちゃ", romaji = "ocha", correct = false)
            }
            challenge(id = 2019, lessonId = 204, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/ja/pan.ogg", orderIndex = 6) {
                option(id = 20064, text = "パン", romaji = "Pan", correct = true)
                option(id = 20065, text = "ばん", romaji = "ban", correct = false)
                option(id = 20066, text = "ハン", romaji = "han", correct = false)
            }
            challenge(id = 100518, lessonId = 205, type = ChallengeType.INTRO, question = "Hotel", romaji = "hoteru", audioSrc = "asset:///audio/ja/ja_vocab_327.ogg", orderIndex = 0) {
                option(id = 1005018, text = "ホテル", romaji = "hoteru", correct = true, audioSrc = "asset:///audio/ja/ja_vocab_327.ogg")
            }
            challenge(id = 100519, lessonId = 205, type = ChallengeType.INTRO, question = "Bread", romaji = "pan", audioSrc = "asset:///audio/ja/pan.ogg", orderIndex = 1) {
                option(id = 1005019, text = "パン", romaji = "pan", correct = true, audioSrc = "asset:///audio/ja/pan.ogg")
            }
            challenge(id = 100520, lessonId = 205, type = ChallengeType.INTRO, question = "と — and (particle connecting nouns)", romaji = "to", audioSrc = "asset:///audio/ja/ja_vocab_340.ogg", orderIndex = 2, ruleText = "The particle と connects nouns like English \"and\": パン と コーヒー ('bread and coffee').") {
                option(id = 1005020, text = "と", romaji = "to", correct = true, audioSrc = "asset:///audio/ja/ja_vocab_340.ogg")
            }
            challenge(id = 100521, lessonId = 205, type = ChallengeType.INTRO, question = "Coffee (review)", romaji = "koohii", audioSrc = "asset:///audio/ja/koohii.ogg", orderIndex = 3) {
                option(id = 1005021, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
            }
            challenge(id = 100522, lessonId = 205, type = ChallengeType.INTRO, question = "Camera", romaji = "kamera", audioSrc = "asset:///audio/ja/ja_vocab_490.ogg", orderIndex = 4) {
                option(id = 1005022, text = "カメラ", romaji = "kamera", correct = true, audioSrc = "asset:///audio/ja/ja_vocab_490.ogg")
            }
            challenge(id = 230048, lessonId = 205, type = ChallengeType.INTRO, question = "Where", romaji = "doko", orderIndex = 5) {
                option(id = 2300062, text = "どこ", romaji = "doko", correct = true)
            }
            challenge(id = 230049, lessonId = 205, type = ChallengeType.INTRO, question = "Is / are (polite)", romaji = "desu", orderIndex = 6) {
                option(id = 2300063, text = "です", romaji = "desu", correct = true)
            }
            challenge(id = 2020, lessonId = 205, type = ChallengeType.SELECT, question = "What is 'Hotel' in Katakana?", orderIndex = 7) {
                option(id = 20067, text = "ホテル", romaji = "Hoteru", correct = true)
                option(id = 20068, text = "テレビ", romaji = "Terebi", correct = false)
                option(id = 20069, text = "カメラ", romaji = "Kamera", correct = false)
            }
            challenge(id = 2021, lessonId = 205, type = ChallengeType.WORD_BANK, question = "Assemble: 'Bread and coffee'", orderIndex = 8) {
                option(id = 20070, text = "パン", romaji = "pan", correct = true, audioSrc = "asset:///audio/ja/pan.ogg")
                option(id = 20071, text = "と", romaji = "to", correct = true)
                option(id = 20072, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
                option(id = 20073, text = "おちゃ", romaji = "ocha", correct = false)
            }
            challenge(id = 2080, lessonId = 205, type = ChallengeType.MATCH_PAIRS, question = "Match the Katakana words", orderIndex = 9) {
                option(id = 20300, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
                option(id = 20301, text = "Coffee", correct = true)
                option(id = 20302, text = "パン", romaji = "pan", correct = true, audioSrc = "asset:///audio/ja/pan.ogg")
                option(id = 20303, text = "Bread", correct = true)
                option(id = 20304, text = "ホテル", romaji = "hoteru", correct = true)
                option(id = 20305, text = "Hotel", correct = true)
            }
            challenge(id = 210001, lessonId = 204, type = ChallengeType.SELECT, question = "What is 'Television' in Katakana?", orderIndex = 7) {
                option(id = 8100001, text = "テレビ", romaji = "Terebi", correct = true)
                option(id = 8100002, text = "カメラ", romaji = "Kamera", correct = false)
                option(id = 8100003, text = "ホテル", romaji = "Hoteru", correct = false)
            }
            challenge(id = 210002, lessonId = 204, type = ChallengeType.FILL_BLANK, question = "コーヒーを ___。", orderIndex = 8, grammaticalFocus = "ja.polite_verb", acceptedAnswers = "のみます|飲みます", ruleText = "のみます is the polite present ('I drink'). のむ is the plain dictionary form, and のみ is only the stem.") {
                option(id = 8100004, text = "のみます", romaji = "nomimasu", correct = true)
                option(id = 8100005, text = "のむ", romaji = "nomu", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100006, text = "のみ", romaji = "nomi", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 210004, lessonId = 205, type = ChallengeType.SELECT, question = "What is 'Camera' in Katakana?", orderIndex = 10) {
                option(id = 8100011, text = "カメラ", romaji = "Kamera", correct = true)
                option(id = 8100012, text = "テレビ", romaji = "Terebi", correct = false)
                option(id = 8100013, text = "ホテル", romaji = "Hoteru", correct = false)
            }
            challenge(id = 210005, lessonId = 205, type = ChallengeType.FILL_BLANK, question = "ホテルは ___ ですか。", orderIndex = 11, acceptedAnswers = "どこ", ruleText = "Two new particles appear here:\n• は (pronounced \"wa\") marks the topic of the sentence ('as for the hotel…').\n• か at the end turns a statement into a question.\nどこ means 'where': ホテルは どこ ですか ('Where is the hotel?').") {
                option(id = 8100014, text = "どこ", romaji = "doko", correct = true)
                option(id = 8100015, text = "だれ", romaji = "dare", correct = false)
                option(id = 8100016, text = "いつ", romaji = "itsu", correct = false)
            }
            challenge(id = 210006, lessonId = 205, type = ChallengeType.SELECT, question = "Which polite copula means 'is / are'?", orderIndex = 12, grammaticalFocus = "ja.copula_polite", ruleText = "です is the polite present copula ('is / are'). だ is plain/casual and ですか turns it into a question.") {
                option(id = 8100017, text = "です", romaji = "desu", correct = true)
                option(id = 8100018, text = "だ", romaji = "da", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100019, text = "ですか", romaji = "desu ka", correct = false)
            }
        },
        unit(id = 23, courseId = 2, title = "Unit 4: Daily Verbs & Actions", description = "Polite present verbs, demonstratives (これ・それ), and existence (あります・います)", orderIndex = 3) {
            lesson(id = 206, title = "Lesson 18: Eating & Drinking Verbs", orderIndex = 0)
            lesson(id = 2200, title = "Lesson 19: Demonstratives & Existence", orderIndex = 1)
            challenge(id = 100523, lessonId = 206, type = ChallengeType.INTRO, question = "To eat (polite)", romaji = "tabemasu", audioSrc = "asset:///audio/ja/tabemasu.ogg", orderIndex = 0) {
                option(id = 1005023, text = "たべます", romaji = "tabemasu", correct = true, audioSrc = "asset:///audio/ja/tabemasu.ogg")
            }
            challenge(id = 100524, lessonId = 206, type = ChallengeType.INTRO, question = "Bread (review)", romaji = "pan", audioSrc = "asset:///audio/ja/pan.ogg", orderIndex = 1) {
                option(id = 1005024, text = "パン", romaji = "pan", correct = true, audioSrc = "asset:///audio/ja/pan.ogg")
            }
            challenge(id = 100525, lessonId = 206, type = ChallengeType.INTRO, question = "を — object particle (review)", romaji = "o", orderIndex = 2, ruleText = "Remember the particle を (pronounced \"o\"): it marks the direct object of a verb, as in パン を たべます ('I eat bread').") {
                option(id = 1005025, text = "を", romaji = "o", correct = true)
            }
            challenge(id = 100526, lessonId = 206, type = ChallengeType.INTRO, question = "To go (polite)", romaji = "ikimasu", orderIndex = 3) {
                option(id = 1005026, text = "いきます", romaji = "ikimasu", correct = true)
            }
            challenge(id = 230050, lessonId = 206, type = ChallengeType.INTRO, question = "Station", romaji = "eki", audioSrc = "asset:///audio/ja/eki.ogg", orderIndex = 4) {
                option(id = 2300064, text = "えき", romaji = "eki", correct = true, audioSrc = "asset:///audio/ja/eki.ogg")
            }
            challenge(id = 230051, lessonId = 206, type = ChallengeType.INTRO, question = "To see / watch (polite)", romaji = "mimasu", orderIndex = 5) {
                option(id = 2300065, text = "みます", romaji = "mimasu", correct = true)
            }
            challenge(id = 2022, lessonId = 206, type = ChallengeType.SELECT, question = "Which verb means 'To eat' (polite)?", orderIndex = 6) {
                option(id = 20074, text = "たべます", romaji = "Tabemasu", correct = true, audioSrc = "asset:///audio/ja/tabemasu.ogg")
                option(id = 20075, text = "のみます", romaji = "Nomimasu", correct = false, audioSrc = "asset:///audio/ja/nomimasu.ogg")
                option(id = 20076, text = "いきます", romaji = "Ikimasu", correct = false)
            }
            challenge(id = 2023, lessonId = 206, type = ChallengeType.WORD_BANK, question = "Assemble: 'I eat bread'", orderIndex = 7, grammaticalFocus = "ja.polite_verb", ruleText = "The polite (ます) form of たべる is たべます: drop る and add ます.\nUse たべます at the end of a polite sentence, not plain たべる.") {
                option(id = 20077, text = "パン", romaji = "pan", correct = true)
                option(id = 20078, text = "を", romaji = "o", correct = true)
                option(id = 20079, text = "たべます", romaji = "tabemasu", correct = true, audioSrc = "asset:///audio/ja/tabemasu.ogg")
                option(id = 20080, text = "たべる", romaji = "taberu", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 300004, text = "たべて", romaji = "tabete", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 2024, lessonId = 206, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/ja/nomimasu.ogg", orderIndex = 8) {
                option(id = 20081, text = "のみます", romaji = "Nomimasu", correct = true)
                option(id = 20082, text = "のます", romaji = "nomasu", correct = false)
                option(id = 20083, text = "のみまず", romaji = "nomimazu", correct = false)
            }
            challenge(id = 210010, lessonId = 206, type = ChallengeType.CONJUGATE, question = "Which polite present form of いく (to go) means 'go'?", orderIndex = 9, grammaticalFocus = "ja.polite_verb", ruleText = "The polite ます form of いく is いきます.\nいく is the plain dictionary form, and いき is only the verb stem.") {
                option(id = 8100030, text = "いきます", romaji = "ikimasu", correct = true)
                option(id = 8100031, text = "いく", romaji = "iku", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100032, text = "いき", romaji = "iki", correct = false, errorTag = "WRONG_FORM")
                option(id = 8100033, text = "いか", romaji = "ika", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 210011, lessonId = 206, type = ChallengeType.FILL_BLANK, question = "えきへ ___。", orderIndex = 10, grammaticalFocus = "ja.polite_verb", acceptedAnswers = "いきます|行きます", ruleText = "The direction particle へ (pronounced \"e\") marks where you are going: えきへ いきます ('I go to the station').\nいく is plain and いき is only the stem.") {
                option(id = 8100034, text = "いきます", romaji = "ikimasu", correct = true)
                option(id = 8100035, text = "いく", romaji = "iku", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100036, text = "いき", romaji = "iki", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 210012, lessonId = 206, type = ChallengeType.MATCH_PAIRS, question = "Match the daily verbs", orderIndex = 11) {
                option(id = 8100037, text = "たべます", romaji = "tabemasu", correct = true)
                option(id = 8100038, text = "To eat", correct = true)
                option(id = 8100039, text = "のみます", romaji = "nomimasu", correct = true)
                option(id = 8100040, text = "To drink", correct = true)
                option(id = 8100041, text = "いきます", romaji = "ikimasu", correct = true)
                option(id = 8100042, text = "To go", correct = true)
                option(id = 8100043, text = "みます", romaji = "mimasu", correct = true)
                option(id = 8100044, text = "To see", correct = true)
            }
            challenge(id = 220400, lessonId = 206, type = ChallengeType.CONJUGATE, question = "Which polite present form of みる (to see) means 'see / watch'?", orderIndex = 12, heldOut = true, grammaticalFocus = "ja.polite_verb", ruleText = "The polite ます form of みる is みます.\nみる is the plain dictionary form, み is only the stem, and みて is the te-form.") {
                option(id = 2204000, text = "みます", romaji = "mimasu", correct = true)
                option(id = 2204001, text = "みる", romaji = "miru", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 2204002, text = "み", romaji = "mi", correct = false, errorTag = "WRONG_FORM")
                option(id = 2204003, text = "みて", romaji = "mite", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 100527, lessonId = 2200, type = ChallengeType.INTRO, question = "This (near me)", romaji = "kore", audioSrc = "asset:///audio/ja/ja_vocab_57.ogg", orderIndex = 0) {
                option(id = 1005027, text = "これ", romaji = "kore", correct = true, audioSrc = "asset:///audio/ja/ja_vocab_57.ogg")
            }
            challenge(id = 230052, lessonId = 2200, type = ChallengeType.INTRO, question = "That (near you)", romaji = "sore", orderIndex = 1) {
                option(id = 2300066, text = "それ", romaji = "sore", correct = true)
            }
            challenge(id = 230053, lessonId = 2200, type = ChallengeType.INTRO, question = "That (over there)", romaji = "are", orderIndex = 2) {
                option(id = 2300067, text = "あれ", romaji = "are", correct = true)
            }
            challenge(id = 230054, lessonId = 2200, type = ChallengeType.INTRO, question = "Book", romaji = "hon", orderIndex = 3) {
                option(id = 2300068, text = "ほん", romaji = "hon", correct = true)
            }
            challenge(id = 230055, lessonId = 2200, type = ChallengeType.INTRO, question = "Here", romaji = "koko", orderIndex = 4) {
                option(id = 2300069, text = "ここ", romaji = "koko", correct = true)
            }
            challenge(id = 100528, lessonId = 2200, type = ChallengeType.INTRO, question = "There is (non-living)", romaji = "arimasu", orderIndex = 5) {
                option(id = 1005028, text = "あります", romaji = "arimasu", correct = true)
            }
            challenge(id = 210013, lessonId = 2200, type = ChallengeType.SELECT, question = "Which word means 'this (near me)'?", orderIndex = 6) {
                option(id = 8100045, text = "これ", romaji = "kore", correct = true)
                option(id = 8100046, text = "それ", romaji = "sore", correct = false)
                option(id = 8100047, text = "あれ", romaji = "are", correct = false)
            }
            challenge(id = 210014, lessonId = 2200, type = ChallengeType.SELECT, question = "Which verb means 'there is' for non-living things (like a book or café)?", orderIndex = 7) {
                option(id = 8100048, text = "あります", romaji = "arimasu", correct = true)
                option(id = 8100049, text = "います", romaji = "imasu", correct = false)
                option(id = 8100050, text = "いきます", romaji = "ikimasu", correct = false)
            }
            challenge(id = 210015, lessonId = 2200, type = ChallengeType.WORD_BANK, question = "Assemble: 'This is a book'", orderIndex = 8, grammaticalFocus = "ja.copula_polite", ruleText = "これは ほん です means 'This is a book'. は (\"wa\") marks the topic これ, and です is the polite copula (だ is plain).") {
                option(id = 8100051, text = "これは", romaji = "kore wa", correct = true)
                option(id = 8100052, text = "ほん", romaji = "hon", correct = true)
                option(id = 8100053, text = "です", romaji = "desu", correct = true)
                option(id = 8100054, text = "だ", romaji = "da", correct = false, errorTag = "WRONG_REGISTER")
            }
            challenge(id = 210016, lessonId = 2200, type = ChallengeType.FILL_BLANK, question = "ここにパンが ___。", orderIndex = 9, acceptedAnswers = "あります", ruleText = "Two particles work together here:\n• に marks the location ('here', ここに).\n• が marks the thing that exists (パンが).\nNon-living things like bread take あります; living things take います.") {
                option(id = 8100055, text = "あります", romaji = "arimasu", correct = true)
                option(id = 8100056, text = "います", romaji = "imasu", correct = false)
            }
            challenge(id = 210017, lessonId = 2200, type = ChallengeType.MATCH_PAIRS, question = "Match the demonstratives", orderIndex = 10) {
                option(id = 8100057, text = "これ", romaji = "kore", correct = true)
                option(id = 8100058, text = "This", correct = true)
                option(id = 8100059, text = "それ", romaji = "sore", correct = true)
                option(id = 8100060, text = "That (near you)", correct = true)
                option(id = 8100061, text = "あれ", romaji = "are", correct = true)
                option(id = 8100062, text = "That (over there)", correct = true)
            }
        },
    ).withLegacyIntroAudio()
}
