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
            challenge(id = 100511, lessonId = 105, type = ChallengeType.INTRO, question = "Please", romaji = "por fabhˈor", audioSrc = "asset:///audio/es/vocab_por_favor.ogg", orderIndex = 1) {
                option(id = 1005011, text = "por favor", romaji = "por fabhˈor", correct = true, audioSrc = "asset:///audio/es/vocab_por_favor.ogg")
            }
            challenge(id = 100512, lessonId = 105, type = ChallengeType.INTRO, question = "Water", romaji = "ˈagwa", audioSrc = "asset:///audio/es/vocab_agua.ogg", orderIndex = 2) {
                option(id = 1005012, text = "agua", romaji = "ˈagwa", correct = true, audioSrc = "asset:///audio/es/vocab_agua.ogg")
            }
            challenge(id = 100513, lessonId = 105, type = ChallengeType.INTRO, question = "Bread", romaji = "pan", audioSrc = "asset:///audio/es/vocab_pan.ogg", orderIndex = 3) {
                option(id = 1005013, text = "pan", romaji = "pan", correct = true, audioSrc = "asset:///audio/es/vocab_pan.ogg")
            }
            challenge(id = 100514, lessonId = 105, type = ChallengeType.INTRO, question = "Glass", romaji = "bˈaso", audioSrc = "asset:///audio/es/vocab_vaso.ogg", orderIndex = 4) {
                option(id = 1005014, text = "vaso", romaji = "bˈaso", correct = true, audioSrc = "asset:///audio/es/vocab_vaso.ogg")
            }
            challenge(id = 100515, lessonId = 105, type = ChallengeType.INTRO, question = "Cold (feminine)", romaji = "frˈia", orderIndex = 5) {
                option(id = 1005015, text = "fría", romaji = "frˈia", correct = true)
            }
            challenge(id = 1017, lessonId = 105, type = ChallengeType.SELECT, question = "Which one means 'A coffee, please'?", audioSrc = "asset:///audio/es/un_cafe_por_favor.ogg", orderIndex = 6) {
                option(id = 10057, text = "Un café, por favor", romaji = "un kafˈe por fabhˈor", correct = true, audioSrc = "asset:///audio/es/un_cafe_por_favor.ogg")
                option(id = 10058, text = "Una cerveza fría", correct = false)
                option(id = 10059, text = "Un vaso de leche", correct = false)
            }
            challenge(id = 1018, lessonId = 105, type = ChallengeType.WORD_BANK, question = "Assemble: 'Water and bread'", orderIndex = 7) {
                option(id = 10060, text = "Agua", correct = true)
                option(id = 10061, text = "y", correct = true)
                option(id = 10062, text = "pan", correct = true)
                option(id = 10063, text = "café", correct = false)
                option(id = 10064, text = "por favor", correct = false)
            }
            challenge(id = 1019, lessonId = 105, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/la_cuenta.ogg", orderIndex = 8) {
                option(id = 10065, text = "La cuenta", romaji = "la kwˈenta", correct = true)
                option(id = 10066, text = "El cuenta", correct = false)
                option(id = 10067, text = "Las cuentas", correct = false)
            }
            challenge(id = 1020, lessonId = 106, type = ChallengeType.SELECT, question = "How do you ask 'Where is the restaurant?'", audioSrc = "asset:///audio/es/donde_esta_el_restaurante.ogg", orderIndex = 0) {
                option(id = 10068, text = "¿Dónde está el restaurante?", romaji = "dˈonde estˈa el rrestaurˈante", correct = true, audioSrc = "asset:///audio/es/donde_esta_el_restaurante.ogg")
                option(id = 10069, text = "¿Dónde está la estación?", correct = false)
                option(id = 10070, text = "¿Qué hora es?", correct = false)
            }
            challenge(id = 1021, lessonId = 106, type = ChallengeType.WORD_BANK, question = "Assemble: 'The bill, please'", orderIndex = 1) {
                option(id = 10071, text = "La cuenta", romaji = "la kwˈenta", correct = true, audioSrc = "asset:///audio/es/la_cuenta.ogg")
                option(id = 10072, text = "por favor", correct = true)
                option(id = 10073, text = "gracias", correct = false)
                option(id = 10074, text = "buenos días", correct = false)
            }
            challenge(id = 1022, lessonId = 106, type = ChallengeType.SELECT, question = "Which one means 'Delicious'?", orderIndex = 2) {
                option(id = 10075, text = "Delicioso", correct = true)
                option(id = 10076, text = "Caliente", correct = false)
                option(id = 10077, text = "Frío", correct = false)
            }
            challenge(id = 1080, lessonId = 106, type = ChallengeType.MATCH_PAIRS, question = "Match the café words", orderIndex = 3) {
                option(id = 10300, text = "Café", romaji = "kafˈe", correct = true, audioSrc = "asset:///audio/es/un_cafe_por_favor.ogg")
                option(id = 10301, text = "Coffee", correct = true)
                option(id = 10302, text = "Cuenta", romaji = "kwˈenta", correct = true, audioSrc = "asset:///audio/es/la_cuenta.ogg")
                option(id = 10303, text = "Bill", correct = true)
                option(id = 10304, text = "Agua", correct = true)
                option(id = 10305, text = "Water", correct = true)
            }
            challenge(id = 1081, lessonId = 106, type = ChallengeType.SELECT, question = "Dialogue at the café:\nCamarero: \"¿Qué desea tomar?\"\nCliente: \"Un café, por favor.\"\nWhat did the customer order?", audioSrc = "asset:///audio/es/un_cafe_por_favor.ogg", orderIndex = 4) {
                option(id = 10306, text = "A coffee", correct = true, audioSrc = "asset:///audio/es/un_cafe_por_favor.ogg")
                option(id = 10307, text = "A beer", correct = false)
                option(id = 10308, text = "A glass of water", correct = false)
            }
            challenge(id = 99040, lessonId = 105, type = ChallengeType.CONJUGATE, question = "Which present form of comer goes with 'nosotros'?", orderIndex = 9, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of comer for nosotros is comemos.\ncomo belongs to yo, comía is the imperfecto, and comió the preterite, so none fills a present 'nosotros' slot.") {
                option(id = 7400020, text = "comemos", correct = true)
                option(id = 7400021, text = "como", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400022, text = "comía", correct = false, errorTag = "WRONG_TENSE")
                option(id = 7400023, text = "comió", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110001, lessonId = 105, type = ChallengeType.SELECT, question = "Which one means 'A glass of water, please'?", orderIndex = 10) {
                option(id = 8000001, text = "Un vaso de agua, por favor", correct = true)
                option(id = 8000002, text = "Una taza de café, por favor", correct = false)
                option(id = 8000003, text = "Una cerveza fría", correct = false)
            }
            challenge(id = 110002, lessonId = 105, type = ChallengeType.CONJUGATE, question = "Which present form of vivir goes with 'tú'?", orderIndex = 11, grammaticalFocus = "es.present_person", ruleText = "Regular -ir verbs in the present: yo vivo, tú vives, él vive, nosotros vivimos.\nAfter 'tú' the ending is -es: vives.") {
                option(id = 8000004, text = "vives", correct = true)
                option(id = 8000005, text = "vivo", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000006, text = "vivimos", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000007, text = "vivió", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110003, lessonId = 105, type = ChallengeType.FILL_BLANK, question = "Yo ___ una cerveza fría.", orderIndex = 12, grammaticalFocus = "es.present_person", acceptedAnswers = "quiero", ruleText = "Present of querer for yo: quiero ('I want').\nquieres belongs to tú and quieren to ellos.") {
                option(id = 8000008, text = "quiero", correct = true)
                option(id = 8000009, text = "quieres", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000010, text = "quieren", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110004, lessonId = 105, type = ChallengeType.MATCH_PAIRS, question = "Match the café items", orderIndex = 13) {
                option(id = 8000011, text = "El pan", correct = true)
                option(id = 8000012, text = "The bread", correct = true)
                option(id = 8000013, text = "La leche", correct = true)
                option(id = 8000014, text = "The milk", correct = true)
                option(id = 8000015, text = "La cerveza", correct = true)
                option(id = 8000016, text = "The beer", correct = true)
            }
            challenge(id = 110005, lessonId = 105, type = ChallengeType.CONJUGATE, question = "Which present form of beber goes with 'yo'?", orderIndex = 14, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of beber for yo is bebo.\nbebes belongs to tú, bebía is the imperfecto, and bebió the preterite.") {
                option(id = 8000017, text = "bebo", correct = true)
                option(id = 8000018, text = "bebes", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000019, text = "bebía", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8000020, text = "bebió", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110006, lessonId = 106, type = ChallengeType.FILL_BLANK, question = "La cuenta, por ___.", orderIndex = 5, acceptedAnswers = "favor", ruleText = "'por favor' means 'please'.\n'La cuenta, por favor' is the standard polite way to ask for the bill.") {
                option(id = 8000021, text = "favor", correct = true)
                option(id = 8000022, text = "gracias", correct = false)
                option(id = 8000023, text = "buenos", correct = false)
            }
            challenge(id = 110007, lessonId = 106, type = ChallengeType.CONJUGATE, question = "Which present form of beber goes with 'nosotros'?", orderIndex = 6, grammaticalFocus = "es.present_person", ruleText = "Regular -er verbs take -emos for nosotros: beber → bebemos.\nbebo is yo and beben is ellos.") {
                option(id = 8000024, text = "bebemos", correct = true)
                option(id = 8000025, text = "bebo", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000026, text = "beben", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000027, text = "bebimos", correct = false, errorTag = "WRONG_TENSE")
            }
        },
        unit(id = 13, courseId = 1, title = "Unit 4: Daily Routine & Action Verbs", description = "Learn essential -ar, -er, and -ir verbs: hablar, comer, vivir", orderIndex = 3) {
            lesson(id = 107, title = "Lesson 7: Everyday Actions", orderIndex = 0)
            lesson(id = 108, title = "Lesson 8: Habits & Home", orderIndex = 1)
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
            challenge(id = 1023, lessonId = 107, type = ChallengeType.SELECT, question = "What is 'I speak Spanish'?", audioSrc = "asset:///audio/es/yo_hablo_espanol.ogg", orderIndex = 4, grammaticalFocus = "es.present_person", ruleText = "Regular -ar verbs in the present drop -ar and add -o for 'yo': yo hablo 'I speak'. 'Yo hablas español' uses the tú ending -as instead of -o, and 'Yo como manzana' is a different verb. español is the word for Spanish.") {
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
            challenge(id = 99060, lessonId = 107, type = ChallengeType.CONJUGATE, question = "Which present form of vivir goes with 'ellos'?", orderIndex = 8, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of vivir for ellos is viven.\nvivo belongs to yo, vivía is the imperfecto, and vivieron the preterite, so none fills a present 'ellos' slot.") {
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
            challenge(id = 1028, lessonId = 109, type = ChallengeType.SELECT, question = "Which phrase means 'To the right'?", orderIndex = 4) {
                option(id = 10094, text = "A la derecha", correct = true)
                option(id = 10095, text = "A la izquierda", correct = false)
                option(id = 10096, text = "Todo recto", correct = false)
            }
            challenge(id = 10284, lessonId = 109, type = ChallengeType.SELECT, question = "Which phrase means 'To the left'?", orderIndex = 5) {
                option(id = 300174, text = "A la izquierda", correct = true)
                option(id = 300175, text = "A la derecha", correct = false)
                option(id = 300176, text = "Todo recto", correct = false)
            }
            challenge(id = 1029, lessonId = 109, type = ChallengeType.WORD_BANK, question = "Assemble: 'The hotel is here'", orderIndex = 6, grammaticalFocus = "es.ser_estar", ruleText = "estar marks location and temporary states: El hotel está aquí.\nser marks identity and lasting qualities: El hotel es grande, La casa es mi casa. With a place word you need está; están would not agree with the singular 'el hotel'.") {
                option(id = 10097, text = "El hotel", correct = true)
                option(id = 10098, text = "está", correct = true)
                option(id = 10099, text = "aquí", correct = true)
                option(id = 10100, text = "es", correct = false, errorTag = "WRONG_COPULA")
                option(id = 300002, text = "están", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 10285, lessonId = 109, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/la_estacion.ogg", orderIndex = 7) {
                option(id = 300177, text = "La estación", correct = true)
                option(id = 300178, text = "El hotel", correct = false)
                option(id = 300179, text = "La calle", correct = false)
            }
            challenge(id = 99080, lessonId = 109, type = ChallengeType.CONJUGATE, question = "Which present form of tener goes with 'yo'?", orderIndex = 8, heldOut = true, grammaticalFocus = "es.present_person", ruleText = "The present of tener for yo is tengo.\ntiene belongs to él/ella, tenía is the imperfecto, and tuve the preterite, so none fills a present 'yo' slot.") {
                option(id = 7400040, text = "tengo", correct = true)
                option(id = 7400041, text = "tiene", correct = false, errorTag = "WRONG_PERSON")
                option(id = 7400042, text = "tenía", correct = false, errorTag = "WRONG_TENSE")
                option(id = 7400043, text = "tuve", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110010, lessonId = 1200, type = ChallengeType.SELECT, question = "How do you ask 'What time is it?'", orderIndex = 0) {
                option(id = 8000030, text = "¿Qué hora es?", correct = true)
                option(id = 8000031, text = "¿Dónde está?", correct = false)
                option(id = 8000032, text = "¿Cuánto cuesta?", correct = false)
            }
            challenge(id = 110011, lessonId = 1200, type = ChallengeType.SELECT, question = "Which word means 'Monday'?", orderIndex = 1) {
                option(id = 8000033, text = "El lunes", correct = true)
                option(id = 8000034, text = "El viernes", correct = false)
                option(id = 8000035, text = "El domingo", correct = false)
            }
            challenge(id = 110012, lessonId = 1200, type = ChallengeType.WORD_BANK, question = "Assemble: 'It is three o'clock'", orderIndex = 2, grammaticalFocus = "es.ser_present", ruleText = "Telling time uses ser: 'Son las tres' for plural hours (2–12) and 'Es la una' for 1 o'clock.\nestán is the wrong verb and soy is 1st person.") {
                option(id = 8000036, text = "Son", correct = true)
                option(id = 8000037, text = "las", correct = true)
                option(id = 8000038, text = "tres", correct = true)
                option(id = 8000039, text = "Están", correct = false, errorTag = "WRONG_COPULA")
                option(id = 8000040, text = "Soy", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110013, lessonId = 1200, type = ChallengeType.MATCH_PAIRS, question = "Match the numbers and days", orderIndex = 3) {
                option(id = 8000041, text = "Cinco", correct = true)
                option(id = 8000042, text = "Five", correct = true)
                option(id = 8000043, text = "Diez", correct = true)
                option(id = 8000044, text = "Ten", correct = true)
                option(id = 8000045, text = "Hoy", correct = true)
                option(id = 8000046, text = "Today", correct = true)
                option(id = 8000047, text = "Mañana", correct = true)
                option(id = 8000048, text = "Tomorrow", correct = true)
            }
            challenge(id = 110014, lessonId = 1200, type = ChallengeType.CONJUGATE, question = "Which present form of ir goes with 'nosotros'?", orderIndex = 4, grammaticalFocus = "es.present_person", ruleText = "The present of ir is irregular: voy, vas, va, vamos, van.\nFor nosotros it is vamos.") {
                option(id = 8000049, text = "vamos", correct = true)
                option(id = 8000050, text = "voy", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000051, text = "van", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000052, text = "fuimos", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110015, lessonId = 1200, type = ChallengeType.FILL_BLANK, question = "El tren sale a las ___.", orderIndex = 5, acceptedAnswers = "ocho", ruleText = "ocho means 'eight': El tren sale a las ocho ('The train leaves at eight').") {
                option(id = 8000053, text = "ocho", correct = true)
                option(id = 8000054, text = "lunes", correct = false)
                option(id = 8000055, text = "calle", correct = false)
            }
            challenge(id = 110016, lessonId = 1200, type = ChallengeType.CONJUGATE, question = "Which present form of ser goes with 'tú'?", orderIndex = 6, heldOut = true, grammaticalFocus = "es.ser_present", ruleText = "The present of ser for tú is eres.\nsoy belongs to yo, son to ellos/ellas, and estás is estar.") {
                option(id = 8000056, text = "eres", correct = true)
                option(id = 8000057, text = "soy", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000058, text = "son", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8000059, text = "estás", correct = false, errorTag = "WRONG_COPULA")
            }
        },
    ).withLegacyIntroAudio()
    val japaneseExpandedUnits: List<UnitPayload> = listOf(
        unit(id = 22, courseId = 2, title = "Unit 3: Loanwords & Katakana", description = "Learn Katakana vocabulary: コーヒー, パン, テレビ, ホテル", orderIndex = 2) {
            lesson(id = 204, title = "Lesson 8: Café Katakana", orderIndex = 0)
            lesson(id = 205, title = "Lesson 9: Modern Items", orderIndex = 1)
            challenge(id = 100516, lessonId = 204, type = ChallengeType.INTRO, question = "Coffee", romaji = "koohii", audioSrc = "asset:///audio/ja/koohii.ogg", orderIndex = 0) {
                option(id = 1005016, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
            }
            challenge(id = 100517, lessonId = 204, type = ChallengeType.INTRO, question = "Television", romaji = "terebi", audioSrc = "asset:///audio/ja/ja_vocab_489.ogg", orderIndex = 1) {
                option(id = 1005017, text = "テレビ", romaji = "terebi", correct = true, audioSrc = "asset:///audio/ja/ja_vocab_489.ogg")
            }
            challenge(id = 2017, lessonId = 204, type = ChallengeType.SELECT, question = "Which one means 'Coffee' in Japanese?", audioSrc = "asset:///audio/ja/koohii.ogg", orderIndex = 2) {
                option(id = 20057, text = "コーヒー", romaji = "Koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
                option(id = 20058, text = "お茶", romaji = "Ocha", correct = false)
                option(id = 20059, text = "パン", romaji = "Pan", correct = false)
            }
            challenge(id = 2018, lessonId = 204, type = ChallengeType.WORD_BANK, question = "Assemble: 'Coffee, please'", orderIndex = 3, grammaticalFocus = "ja.request_polite", ruleText = "~てください is the polite way to ask someone to do something: コーヒーをください 'a coffee, please'.\nDropping ください leaves the plain request くれ, which sounds abrupt to a stranger. おねがいします is the softer version of the same request.") {
                option(id = 20060, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
                option(id = 20061, text = "を", romaji = "o", correct = true)
                option(id = 20062, text = "ください", romaji = "kudasai", correct = true)
                option(id = 20063, text = "くれ", romaji = "kure", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 300003, text = "おねがいします", romaji = "onegai shimasu", correct = false, errorTag = "WRONG_REGISTER")
            }
            challenge(id = 2019, lessonId = 204, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/ja/pan.ogg", orderIndex = 4) {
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
            challenge(id = 100520, lessonId = 205, type = ChallengeType.INTRO, question = "and", romaji = "to", audioSrc = "asset:///audio/ja/ja_vocab_340.ogg", orderIndex = 2) {
                option(id = 1005020, text = "と", romaji = "to", correct = true, audioSrc = "asset:///audio/ja/ja_vocab_340.ogg")
            }
            challenge(id = 100521, lessonId = 205, type = ChallengeType.INTRO, question = "Coffee", romaji = "koohii", audioSrc = "asset:///audio/ja/koohii.ogg", orderIndex = 3) {
                option(id = 1005021, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
            }
            challenge(id = 100522, lessonId = 205, type = ChallengeType.INTRO, question = "Camera", romaji = "kamera", audioSrc = "asset:///audio/ja/ja_vocab_490.ogg", orderIndex = 4) {
                option(id = 1005022, text = "カメラ", romaji = "kamera", correct = true, audioSrc = "asset:///audio/ja/ja_vocab_490.ogg")
            }
            challenge(id = 2020, lessonId = 205, type = ChallengeType.SELECT, question = "What is 'Hotel' in Katakana?", orderIndex = 5) {
                option(id = 20067, text = "ホテル", romaji = "Hoteru", correct = true)
                option(id = 20068, text = "テレビ", romaji = "Terebi", correct = false)
                option(id = 20069, text = "カメラ", romaji = "Kamera", correct = false)
            }
            challenge(id = 2021, lessonId = 205, type = ChallengeType.WORD_BANK, question = "Assemble: 'Bread and coffee'", orderIndex = 6) {
                option(id = 20070, text = "パン", romaji = "pan", correct = true, audioSrc = "asset:///audio/ja/pan.ogg")
                option(id = 20071, text = "と", romaji = "to", correct = true)
                option(id = 20072, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
                option(id = 20073, text = "お茶", romaji = "ocha", correct = false)
            }
            challenge(id = 2080, lessonId = 205, type = ChallengeType.MATCH_PAIRS, question = "Match the Katakana words", orderIndex = 7) {
                option(id = 20300, text = "コーヒー", romaji = "koohii", correct = true, audioSrc = "asset:///audio/ja/koohii.ogg")
                option(id = 20301, text = "Coffee", correct = true)
                option(id = 20302, text = "パン", romaji = "pan", correct = true, audioSrc = "asset:///audio/ja/pan.ogg")
                option(id = 20303, text = "Bread", correct = true)
                option(id = 20304, text = "ホテル", romaji = "hoteru", correct = true)
                option(id = 20305, text = "Hotel", correct = true)
            }
            challenge(id = 99200, lessonId = 204, type = ChallengeType.CONJUGATE, question = "Which te-form of 話す means 'speaking'?", orderIndex = 5, heldOut = true, grammaticalFocus = "ja.te_form", ruleText = "A godan verb ending in -す takes -して: 話す → 話して.\n話します is the polite present, 話した the past, and 話す the dictionary form; none is the te-form.") {
                option(id = 7401020, text = "話して", correct = true)
                option(id = 7401021, text = "話します", correct = false, errorTag = "WRONG_FORM")
                option(id = 7401022, text = "話した", correct = false, errorTag = "WRONG_TENSE")
                option(id = 7401023, text = "話す", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 210001, lessonId = 204, type = ChallengeType.SELECT, question = "What is 'Television' in Katakana?", orderIndex = 6) {
                option(id = 8100001, text = "テレビ", romaji = "Terebi", correct = true)
                option(id = 8100002, text = "カメラ", romaji = "Kamera", correct = false)
                option(id = 8100003, text = "ホテル", romaji = "Hoteru", correct = false)
            }
            challenge(id = 210002, lessonId = 204, type = ChallengeType.FILL_BLANK, question = "コーヒーを ___。", orderIndex = 7, grammaticalFocus = "ja.polite_verb", acceptedAnswers = "飲みます|のみます", ruleText = "The polite present of 飲む is 飲みます ('I drink').\n飲む is the plain dictionary form, and 飲んだ is the plain past.") {
                option(id = 8100004, text = "飲みます", romaji = "nomimasu", correct = true)
                option(id = 8100005, text = "飲む", romaji = "nomu", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100006, text = "飲んだ", romaji = "nonda", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 210003, lessonId = 204, type = ChallengeType.CONJUGATE, question = "Which polite negative of 飲みます means 'do not drink'?", orderIndex = 8, grammaticalFocus = "ja.negative", ruleText = "A polite ます verb forms its negative by changing ます to ません: 飲みます → 飲みません.\n飲まない is the plain negative.") {
                option(id = 8100007, text = "飲みません", romaji = "nomimasen", correct = true)
                option(id = 8100008, text = "飲みます", romaji = "nomimasu", correct = false, errorTag = "WRONG_FORM")
                option(id = 8100009, text = "飲まない", romaji = "nomanai", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100010, text = "飲みました", romaji = "nomimashita", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 210004, lessonId = 205, type = ChallengeType.SELECT, question = "What is 'Camera' in Katakana?", orderIndex = 8) {
                option(id = 8100011, text = "カメラ", romaji = "Kamera", correct = true)
                option(id = 8100012, text = "テレビ", romaji = "Terebi", correct = false)
                option(id = 8100013, text = "ホテル", romaji = "Hoteru", correct = false)
            }
            challenge(id = 210005, lessonId = 205, type = ChallengeType.FILL_BLANK, question = "ホテルは ___ ですか。", orderIndex = 9, acceptedAnswers = "どこ", ruleText = "どこ means 'where': ホテルはどこですか ('Where is the hotel?').") {
                option(id = 8100014, text = "どこ", romaji = "doko", correct = true)
                option(id = 8100015, text = "だれ", romaji = "dare", correct = false)
                option(id = 8100016, text = "いつ", romaji = "itsu", correct = false)
            }
            challenge(id = 210006, lessonId = 205, type = ChallengeType.SELECT, question = "Which polite copula means 'is / are'?", orderIndex = 10, grammaticalFocus = "ja.copula_polite", ruleText = "です is the polite present copula. だ is plain/casual and でした is polite past.") {
                option(id = 8100017, text = "です", romaji = "desu", correct = true)
                option(id = 8100018, text = "だ", romaji = "da", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100019, text = "でした", romaji = "deshita", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 210007, lessonId = 204, type = ChallengeType.CONJUGATE, question = "Which te-form of 飲む means 'drinking'?", orderIndex = 9, heldOut = true, grammaticalFocus = "ja.te_form", ruleText = "A godan verb ending in -む takes -んで: 飲む → 飲んで.\n飲みます is the polite present, 飲んだ the past, and 飲む the dictionary form.") {
                option(id = 8100020, text = "飲んで", correct = true)
                option(id = 8100021, text = "飲みます", correct = false, errorTag = "WRONG_FORM")
                option(id = 8100022, text = "飲んだ", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8100023, text = "飲む", correct = false, errorTag = "WRONG_FORM")
            }
        },
        unit(id = 23, courseId = 2, title = "Unit 4: Daily Verbs & Actions", description = "Polite present verbs, demonstratives (これ・それ), and existence (あります・います)", orderIndex = 3) {
            lesson(id = 206, title = "Lesson 10: Eating & Drinking Verbs", orderIndex = 0)
            lesson(id = 2200, title = "Lesson 11: Demonstratives & Existence", orderIndex = 1)
            challenge(id = 100523, lessonId = 206, type = ChallengeType.INTRO, question = "To eat (polite)", romaji = "tabemasu", audioSrc = "asset:///audio/ja/tabemasu.ogg", orderIndex = 0) {
                option(id = 1005023, text = "たべます", romaji = "tabemasu", correct = true, audioSrc = "asset:///audio/ja/tabemasu.ogg")
            }
            challenge(id = 100524, lessonId = 206, type = ChallengeType.INTRO, question = "Bread", romaji = "pan", audioSrc = "asset:///audio/ja/pan.ogg", orderIndex = 1) {
                option(id = 1005024, text = "パン", romaji = "pan", correct = true, audioSrc = "asset:///audio/ja/pan.ogg")
            }
            challenge(id = 100525, lessonId = 206, type = ChallengeType.INTRO, question = "object particle (marks direct object)", romaji = "o", orderIndex = 2) {
                option(id = 1005025, text = "を", romaji = "o", correct = true)
            }
            challenge(id = 100526, lessonId = 206, type = ChallengeType.INTRO, question = "To go (polite)", romaji = "ikimasu", orderIndex = 3) {
                option(id = 1005026, text = "いきます", romaji = "ikimasu", correct = true)
            }
            challenge(id = 2022, lessonId = 206, type = ChallengeType.SELECT, question = "Which verb means 'To eat' (polite)?", audioSrc = "asset:///audio/ja/tabemasu.ogg", orderIndex = 4) {
                option(id = 20074, text = "たべます", romaji = "Tabemasu", correct = true, audioSrc = "asset:///audio/ja/tabemasu.ogg")
                option(id = 20075, text = "のみます", romaji = "Nomimasu", correct = false, audioSrc = "asset:///audio/ja/nomimasu.ogg")
                option(id = 20076, text = "いきます", romaji = "Ikimasu", correct = false)
            }
            challenge(id = 2023, lessonId = 206, type = ChallengeType.WORD_BANK, question = "Assemble: 'I eat bread'", orderIndex = 5, grammaticalFocus = "ja.polite_verb", ruleText = "The polite (です/ます) form of 食べる is たべます: drop the る and add ます.\nThe bare dictionary form 食べる is what you use before particles, never as a polite sentence ending.") {
                option(id = 20077, text = "パン", romaji = "pan", correct = true)
                option(id = 20078, text = "を", romaji = "o", correct = true)
                option(id = 20079, text = "たべます", romaji = "tabemasu", correct = true, audioSrc = "asset:///audio/ja/tabemasu.ogg")
                option(id = 20080, text = "たべる", romaji = "taberu", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 300004, text = "たべて", romaji = "tabete", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 2024, lessonId = 206, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/ja/nomimasu.ogg", orderIndex = 6) {
                option(id = 20081, text = "のみます", romaji = "Nomimasu", correct = true)
                option(id = 20082, text = "のます", romaji = "nomasu", correct = false)
                option(id = 20083, text = "のみまず", romaji = "nomimazu", correct = false)
            }
            challenge(id = 99220, lessonId = 206, type = ChallengeType.CONJUGATE, question = "Which te-form of 泳ぐ means 'swimming'?", orderIndex = 7, heldOut = true, grammaticalFocus = "ja.te_form", ruleText = "A godan verb ending in -ぐ takes -いで: 泳ぐ → 泳いで.\n泳ぎます is the polite present, 泳いだ the past, and 泳ぐ the dictionary form; none is the te-form.") {
                option(id = 7401030, text = "泳いで", correct = true)
                option(id = 7401031, text = "泳ぎます", correct = false, errorTag = "WRONG_FORM")
                option(id = 7401032, text = "泳いだ", correct = false, errorTag = "WRONG_TENSE")
                option(id = 7401033, text = "泳ぐ", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 210010, lessonId = 206, type = ChallengeType.CONJUGATE, question = "Which polite present form of 行く means 'go'?", orderIndex = 8, grammaticalFocus = "ja.polite_verb", ruleText = "The polite ます form of 行く is 行きます.\n行く is the plain dictionary form and 行きました is the polite past.") {
                option(id = 8100030, text = "行きます", romaji = "ikimasu", correct = true)
                option(id = 8100031, text = "行く", romaji = "iku", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100032, text = "行きました", romaji = "ikimashita", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8100033, text = "行って", romaji = "itte", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 210011, lessonId = 206, type = ChallengeType.FILL_BLANK, question = "駅へ ___。", orderIndex = 9, grammaticalFocus = "ja.polite_verb", acceptedAnswers = "行きます|いきます", ruleText = "駅へ行きます means 'I go to the station'. 行く is plain and 行きました is past.") {
                option(id = 8100034, text = "行きます", romaji = "ikimasu", correct = true)
                option(id = 8100035, text = "行く", romaji = "iku", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100036, text = "行きました", romaji = "ikimashita", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 210012, lessonId = 206, type = ChallengeType.MATCH_PAIRS, question = "Match the daily verbs", orderIndex = 10) {
                option(id = 8100037, text = "食べます", romaji = "tabemasu", correct = true)
                option(id = 8100038, text = "To eat", correct = true)
                option(id = 8100039, text = "飲みます", romaji = "nomimasu", correct = true)
                option(id = 8100040, text = "To drink", correct = true)
                option(id = 8100041, text = "行きます", romaji = "ikimasu", correct = true)
                option(id = 8100042, text = "To go", correct = true)
                option(id = 8100043, text = "見ます", romaji = "mimasu", correct = true)
                option(id = 8100044, text = "To see", correct = true)
            }
            challenge(id = 100527, lessonId = 2200, type = ChallengeType.INTRO, question = "This (near me)", romaji = "kore", audioSrc = "asset:///audio/ja/ja_vocab_57.ogg", orderIndex = 0) {
                option(id = 1005027, text = "これ", romaji = "kore", correct = true, audioSrc = "asset:///audio/ja/ja_vocab_57.ogg")
            }
            challenge(id = 100528, lessonId = 2200, type = ChallengeType.INTRO, question = "There is (non-living)", romaji = "arimasu", orderIndex = 1) {
                option(id = 1005028, text = "あります", romaji = "arimasu", correct = true)
            }
            challenge(id = 210013, lessonId = 2200, type = ChallengeType.SELECT, question = "Which word means 'this (near me)'?", orderIndex = 2) {
                option(id = 8100045, text = "これ", romaji = "kore", correct = true)
                option(id = 8100046, text = "それ", romaji = "sore", correct = false)
                option(id = 8100047, text = "あれ", romaji = "are", correct = false)
            }
            challenge(id = 210014, lessonId = 2200, type = ChallengeType.SELECT, question = "Which verb means 'there is' for non-living things (like a book or café)?", orderIndex = 3) {
                option(id = 8100048, text = "あります", romaji = "arimasu", correct = true)
                option(id = 8100049, text = "います", romaji = "imasu", correct = false)
                option(id = 8100050, text = "いきます", romaji = "ikimasu", correct = false)
            }
            challenge(id = 210015, lessonId = 2200, type = ChallengeType.WORD_BANK, question = "Assemble: 'This is a book'", orderIndex = 4, grammaticalFocus = "ja.copula_polite", ruleText = "これは本です means 'This is a book'. です is the polite copula; だ is plain.") {
                option(id = 8100051, text = "これは", romaji = "kore wa", correct = true)
                option(id = 8100052, text = "本", romaji = "hon", correct = true)
                option(id = 8100053, text = "です", romaji = "desu", correct = true)
                option(id = 8100054, text = "だ", romaji = "da", correct = false, errorTag = "WRONG_REGISTER")
            }
            challenge(id = 210016, lessonId = 2200, type = ChallengeType.FILL_BLANK, question = "ここにパンが ___。", orderIndex = 5, acceptedAnswers = "あります", ruleText = "Non-living things like bread take あります ('There is bread here'). Living things take います.") {
                option(id = 8100055, text = "あります", romaji = "arimasu", correct = true)
                option(id = 8100056, text = "います", romaji = "imasu", correct = false)
            }
            challenge(id = 210017, lessonId = 2200, type = ChallengeType.MATCH_PAIRS, question = "Match the demonstratives", orderIndex = 6) {
                option(id = 8100057, text = "これ", romaji = "kore", correct = true)
                option(id = 8100058, text = "This", correct = true)
                option(id = 8100059, text = "それ", romaji = "sore", correct = true)
                option(id = 8100060, text = "That (near you)", correct = true)
                option(id = 8100061, text = "あれ", romaji = "are", correct = true)
                option(id = 8100062, text = "That (over there)", correct = true)
            }
            challenge(id = 210018, lessonId = 2200, type = ChallengeType.CONJUGATE, question = "Which polite negative of 見ます means 'do not watch'?", orderIndex = 7, heldOut = true, grammaticalFocus = "ja.negative", ruleText = "The polite negative of 見ます is 見ません.\n見ない is plain negative, 見ます is polite present, and 見ました is polite past.") {
                option(id = 8100063, text = "見ません", correct = true)
                option(id = 8100064, text = "見ない", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 8100065, text = "見ます", correct = false, errorTag = "WRONG_FORM")
                option(id = 8100066, text = "見ました", correct = false, errorTag = "WRONG_TENSE")
            }
        },
    ).withLegacyIntroAudio()
}
