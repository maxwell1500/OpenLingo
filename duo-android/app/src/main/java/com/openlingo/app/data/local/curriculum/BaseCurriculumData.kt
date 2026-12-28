package com.openlingo.app.data.local.curriculum
import com.openlingo.app.data.local.models.ChallengeType

/**
 * The two base courses, authored on the curriculum DSL. Migrated out of
 * `LocalProgressRepository.seedSpanishCourse` / `seedJapaneseCourse`, which
 * used to list the units, lessons, challenges and options as four separate
 * insert arguments; the repository now seeds them with the same generic
 * payload loop as every other curriculum.
 * An INTRO card's question is the ENGLISH it introduces; the word itself lives
 * on the option. Filing the Spanish word into `question` made the card show its
 * own word as its own meaning line, and made DictionaryIndex file "De nada" as
 * its own gloss -- a tautology that beat the honest "You're welcome" taught
 * later in the same unit.
 */
object BaseCurriculumData {

    val spanishBaseUnits: List<UnitPayload> = listOf(
        unit(id = 10, courseId = 1, title = "Unit 1: Spanish Essentials", description = "Learn foundational Spanish greetings, nouns, and phrases", orderIndex = 0) {
            lesson(id = 100, title = "Lesson 1: Greetings & Essentials", orderIndex = 0)
            challenge(id = 1001, lessonId = 100, type = ChallengeType.INTRO, question = "Hello", romaji = "ˈola", audioSrc = "asset:///audio/es/hola.ogg", orderIndex = 0) {
                option(id = 1000100, text = "¡Hola!", romaji = "ˈola", correct = true, audioSrc = "asset:///audio/es/hola.ogg")
            }
            challenge(id = 1002, lessonId = 100, type = ChallengeType.INTRO, question = "Good morning", romaji = "bˈuenos dˈias", audioSrc = "asset:///audio/es/buenos_dias.ogg", orderIndex = 1) {
                option(id = 1000101, text = "Buenos días", romaji = "bˈuenos dˈias", correct = true, audioSrc = "asset:///audio/es/buenos_dias.ogg")
            }
            challenge(id = 1003, lessonId = 100, type = ChallengeType.INTRO, question = "Goodbye", orderIndex = 2) {
                option(id = 1000102, text = "Adiós", correct = true)
            }
            challenge(id = 1004, lessonId = 100, type = ChallengeType.SELECT, question = "Which one means 'Hello'?", orderIndex = 3) {
                option(id = 1000103, text = "¡Hola!", romaji = "ˈola", correct = true)
                option(id = 1000104, text = "Buenos días", romaji = "bˈuenos dˈias", correct = false)
                option(id = 1000105, text = "Adiós", correct = false)
            }
            challenge(id = 1005, lessonId = 100, type = ChallengeType.SELECT, question = "Which phrase means 'Good morning'?", orderIndex = 4) {
                option(id = 1000106, text = "Buenos días", romaji = "bˈuenos dˈias", correct = true)
                option(id = 1000107, text = "Adiós", correct = false)
                option(id = 1000108, text = "¡Hola!", romaji = "ˈola", correct = false)
            }
            challenge(id = 1006, lessonId = 100, type = ChallengeType.ASSIST, question = "___ días", orderIndex = 5) {
                option(id = 1000109, text = "Buenos", correct = true)
                option(id = 1000110, text = "Adiós", correct = false)
                option(id = 1000111, text = "Hola", correct = false)
            }
            challenge(id = 1007, lessonId = 100, type = ChallengeType.WORD_BANK, question = "Translate: 'Hello, good morning'", orderIndex = 6) {
                option(id = 1000112, text = "¡Hola!", correct = true)
                option(id = 1000113, text = "buenos", correct = true)
                option(id = 1000114, text = "días", correct = true)
                option(id = 1000115, text = "adiós", correct = false)
            }
            challenge(id = 1008, lessonId = 100, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/buenos_dias.ogg", orderIndex = 7) {
                option(id = 1000116, text = "Buenos días", romaji = "bˈuenos dˈias", correct = true)
                option(id = 1000117, text = "Buenas noches", correct = false)
                option(id = 1000118, text = "¡Hola!", romaji = "ˈola", correct = false)
            }
            lesson(id = 101, title = "Lesson 2: Common & Polite Phrases", orderIndex = 1)
            challenge(id = 1009, lessonId = 101, type = ChallengeType.INTRO, question = "Please", romaji = "por fabhˈor", audioSrc = "asset:///audio/es/por_favor.ogg", orderIndex = 0) {
                option(id = 1000119, text = "Por favor", romaji = "por fabhˈor", correct = true, audioSrc = "asset:///audio/es/por_favor.ogg")
            }
            challenge(id = 1010, lessonId = 101, type = ChallengeType.INTRO, question = "Thank you", romaji = "grˈasias", audioSrc = "asset:///audio/es/gracias.ogg", orderIndex = 1) {
                option(id = 1000120, text = "Gracias", romaji = "grˈasias", correct = true, audioSrc = "asset:///audio/es/gracias.ogg")
            }
            challenge(id = 1011, lessonId = 101, type = ChallengeType.INTRO, question = "You're welcome", romaji = "de nˈadha", audioSrc = "asset:///audio/es/de_nada.ogg", orderIndex = 2) {
                option(id = 1000121, text = "De nada", romaji = "de nˈadha", correct = true, audioSrc = "asset:///audio/es/de_nada.ogg")
            }
            challenge(id = 1012, lessonId = 101, type = ChallengeType.INTRO, question = "Yes", orderIndex = 3) {
                option(id = 1000122, text = "Sí", correct = true)
            }
            challenge(id = 1013, lessonId = 101, type = ChallengeType.SELECT, question = "How do you say 'Thank you'?", orderIndex = 4) {
                option(id = 1000123, text = "Gracias", romaji = "grˈasias", correct = true)
                option(id = 1000124, text = "De nada", romaji = "de nˈadha", correct = false)
                option(id = 1000125, text = "Por favor", romaji = "por fabhˈor", correct = false)
            }
            challenge(id = 1014, lessonId = 101, type = ChallengeType.SELECT, question = "What is 'You're welcome'?", orderIndex = 5) {
                option(id = 1000126, text = "De nada", romaji = "de nˈadha", correct = true)
                option(id = 1000127, text = "Gracias", romaji = "grˈasias", correct = false)
                option(id = 1000128, text = "Por favor", romaji = "por fabhˈor", correct = false)
            }
            challenge(id = 1015, lessonId = 101, type = ChallengeType.ASSIST, question = "Sí, por ___", orderIndex = 6) {
                option(id = 1000129, text = "favor", correct = true)
                option(id = 1000130, text = "gracias", correct = false)
                option(id = 1000131, text = "nada", correct = false)
            }
            challenge(id = 100010, lessonId = 101, type = ChallengeType.WORD_BANK, question = "Translate: 'Yes, please'", orderIndex = 7) {
                option(id = 1000132, text = "Sí", correct = true)
                option(id = 1000133, text = "por", correct = true)
                option(id = 1000134, text = "favor", correct = true)
                option(id = 1000135, text = "gracias", correct = false)
                option(id = 1000136, text = "de", correct = false)
            }
            challenge(id = 100011, lessonId = 101, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/por_favor.ogg", orderIndex = 8) {
                option(id = 1000137, text = "Por favor", romaji = "por fabhˈor", correct = true)
                option(id = 1000138, text = "Gracias", romaji = "grˈasias", correct = false)
                option(id = 1000139, text = "De nada", romaji = "de nˈadha", correct = false)
            }
        },
        unit(id = 11, courseId = 1, title = "Unit 2: People & Family", description = "Talk about family members, people, and simple descriptions", orderIndex = 1) {
            lesson(id = 102, title = "Lesson 3: People & Family", orderIndex = 0)
            challenge(id = 100012, lessonId = 102, type = ChallengeType.INTRO, question = "The man", romaji = "el ˈombre", orderIndex = 0) {
                option(id = 1000140, text = "El hombre", romaji = "el ˈombre", correct = true)
            }
            challenge(id = 100013, lessonId = 102, type = ChallengeType.INTRO, question = "The woman", romaji = "la mujˈer", orderIndex = 1) {
                option(id = 1000141, text = "La mujer", romaji = "la mujˈer", correct = true)
            }
            challenge(id = 100014, lessonId = 102, type = ChallengeType.INTRO, question = "The father", romaji = "el pˈadhre", audioSrc = "asset:///audio/es/el_padre.ogg", orderIndex = 2) {
                option(id = 1000142, text = "El padre", romaji = "el pˈadhre", correct = true, audioSrc = "asset:///audio/es/el_padre.ogg")
            }
            challenge(id = 100015, lessonId = 102, type = ChallengeType.INTRO, question = "The mother", romaji = "la mˈadhre", audioSrc = "asset:///audio/es/la_madre.ogg", orderIndex = 3) {
                option(id = 1000143, text = "La madre", romaji = "la mˈadhre", correct = true, audioSrc = "asset:///audio/es/la_madre.ogg")
            }
            challenge(id = 100016, lessonId = 102, type = ChallengeType.INTRO, question = "The family", romaji = "la famˈilia", audioSrc = "asset:///audio/es/la_familia.ogg", orderIndex = 4) {
                option(id = 1000144, text = "La familia", romaji = "la famˈilia", correct = true, audioSrc = "asset:///audio/es/la_familia.ogg")
            }
            challenge(id = 100500, lessonId = 102, type = ChallengeType.INTRO, question = "and", romaji = "i", audioSrc = "asset:///audio/es/vocab_y.ogg", orderIndex = 5) {
                option(id = 1005000, text = "y", romaji = "i", correct = true, audioSrc = "asset:///audio/es/vocab_y.ogg")
            }
            challenge(id = 100017, lessonId = 102, type = ChallengeType.SELECT, question = "Translate: 'The father'", orderIndex = 6) {
                option(id = 1000145, text = "El padre", romaji = "el pˈadhre", correct = true)
                option(id = 1000146, text = "La madre", romaji = "la mˈadhre", correct = false)
                option(id = 1000147, text = "El hombre", romaji = "el ˈombre", correct = false)
            }
            challenge(id = 100018, lessonId = 102, type = ChallengeType.SELECT, question = "Translate: 'The mother'", orderIndex = 7) {
                option(id = 1000148, text = "La madre", romaji = "la mˈadhre", correct = true)
                option(id = 1000149, text = "La mujer", romaji = "la mujˈer", correct = false)
                option(id = 1000150, text = "El padre", romaji = "el pˈadhre", correct = false)
            }
            challenge(id = 100019, lessonId = 102, type = ChallengeType.SELECT, question = "Translate: 'The woman'", orderIndex = 8) {
                option(id = 1000151, text = "La mujer", romaji = "la mujˈer", correct = true)
                option(id = 1000152, text = "El hombre", romaji = "el ˈombre", correct = false)
                option(id = 1000153, text = "La madre", romaji = "la mˈadhre", correct = false)
            }
            challenge(id = 100020, lessonId = 102, type = ChallengeType.MATCH_PAIRS, question = "Match each person to their meaning", orderIndex = 9) {
                option(id = 1000154, text = "El hombre", romaji = "el ˈombre", correct = true)
                option(id = 1000155, text = "The man", correct = true)
                option(id = 1000156, text = "La mujer", romaji = "la mujˈer", correct = true)
                option(id = 1000157, text = "The woman", correct = true)
                option(id = 1000158, text = "El padre", romaji = "el pˈadhre", correct = true)
                option(id = 1000159, text = "The father", correct = true)
                option(id = 1000160, text = "La madre", romaji = "la mˈadhre", correct = true)
                option(id = 1000161, text = "The mother", correct = true)
            }
            challenge(id = 100021, lessonId = 102, type = ChallengeType.WORD_BANK, question = "Translate: 'The father and the mother'", orderIndex = 10) {
                option(id = 1000162, text = "El", correct = true)
                option(id = 1000163, text = "padre", correct = true)
                option(id = 1000164, text = "y", correct = true)
                option(id = 1000165, text = "la", correct = true)
                option(id = 1000166, text = "madre", correct = true)
                option(id = 1000167, text = "mujer", correct = false)
            }
            challenge(id = 100022, lessonId = 102, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/la_familia.ogg", orderIndex = 11) {
                option(id = 1000168, text = "La familia", romaji = "la famˈilia", correct = true)
                option(id = 1000169, text = "El padre", romaji = "el pˈadhre", correct = false)
                option(id = 1000170, text = "La madre", romaji = "la mˈadhre", correct = false)
            }
            lesson(id = 103, title = "Lesson 4: Introductions & Identity", orderIndex = 1)
            challenge(id = 100023, lessonId = 103, type = ChallengeType.INTRO, question = "Nice to meet you", romaji = "mˈucho gˈusto", audioSrc = "asset:///audio/es/mucho_gusto.ogg", orderIndex = 0) {
                option(id = 1000171, text = "¡Mucho gusto!", romaji = "mˈucho gˈusto", correct = true, audioSrc = "asset:///audio/es/mucho_gusto.ogg")
            }
            challenge(id = 100024, lessonId = 103, type = ChallengeType.INTRO, question = "I am", ruleText = "ser (to be, identity): yo soy = I am", orderIndex = 1) {
                option(id = 1000172, text = "Yo soy", correct = true)
            }
            challenge(id = 100025, lessonId = 103, type = ChallengeType.INTRO, question = "A boy", romaji = "un nˈiño", orderIndex = 2) {
                option(id = 1000173, text = "Un niño", romaji = "un nˈiño", correct = true)
            }
            challenge(id = 100026, lessonId = 103, type = ChallengeType.INTRO, question = "A girl", romaji = "ˈuna nˈiña", orderIndex = 3) {
                option(id = 1000174, text = "Una niña", romaji = "ˈuna nˈiña", correct = true)
            }
            challenge(id = 100027, lessonId = 103, type = ChallengeType.SELECT, question = "How do you say 'Nice to meet you'?", orderIndex = 4) {
                option(id = 1000175, text = "¡Mucho gusto!", romaji = "mˈucho gˈusto", correct = true)
                option(id = 1000176, text = "Buenos días", romaji = "bˈuenos dˈias", correct = false)
                option(id = 1000177, text = "Adiós", correct = false)
            }
            challenge(id = 100028, lessonId = 103, type = ChallengeType.ASSIST, question = "Yo ___ un niño", grammaticalFocus = "es.ser_present", ruleText = "ser (to be, identity): yo soy = I am. Use soy with yo.", orderIndex = 5) {
                option(id = 1000178, text = "soy", correct = true)
                option(id = 1000179, text = "es", correct = false, errorTag = "WRONG_PERSON")
                option(id = 1000180, text = "son", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 100029, lessonId = 103, type = ChallengeType.WORD_BANK, question = "Assemble: 'I am a boy'", grammaticalFocus = "es.ser_present", ruleText = "ser (to be, identity): yo soy = I am. Use soy with yo.", orderIndex = 6) {
                option(id = 1000181, text = "Yo", correct = true)
                option(id = 1000182, text = "soy", correct = true)
                option(id = 1000183, text = "un", correct = true)
                option(id = 1000184, text = "niño", correct = true)
                option(id = 1000185, text = "son", correct = false, errorTag = "WRONG_PERSON")
                option(id = 1000186, text = "estoy", correct = false, errorTag = "WRONG_COPULA")
            }
            challenge(id = 100030, lessonId = 103, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/yo_soy_un_nino.ogg", grammaticalFocus = "es.ser_present", ruleText = "ser (to be, identity): yo soy = I am. Use soy with yo.", orderIndex = 7) {
                option(id = 1000187, text = "Yo soy un niño", romaji = "yˈo sˈoi un nˈiño", correct = true)
                option(id = 1000188, text = "Yo estoy un niño", correct = false, errorTag = "WRONG_COPULA")
                option(id = 1000189, text = "Tú eres un niño", correct = false)
            }
        },
    ).withLegacyIntroAudio()

    val japaneseBaseUnits: List<UnitPayload> = listOf(
        unit(id = 20, courseId = 2, title = "Unit 1: Hiragana & Greetings", description = "Learn essential Japanese sounds, daily greetings, and numbers", orderIndex = 0) {
            lesson(id = 200, title = "Lesson 1: Vowels あ–お", orderIndex = 0)
            challenge(id = 2001, lessonId = 200, type = ChallengeType.INTRO, question = "あ", orderIndex = 0) {
                option(id = 200000, text = "あ", romaji = "a", correct = true)
            }
            challenge(id = 2002, lessonId = 200, type = ChallengeType.INTRO, question = "い", orderIndex = 1) {
                option(id = 200001, text = "い", romaji = "i", correct = true)
            }
            challenge(id = 20000, lessonId = 200, type = ChallengeType.INTRO, question = "う", orderIndex = 2) {
                option(id = 200002, text = "う", romaji = "u", correct = true)
            }
            challenge(id = 20001, lessonId = 200, type = ChallengeType.INTRO, question = "え", orderIndex = 3) {
                option(id = 200003, text = "え", romaji = "e", correct = true)
            }
            challenge(id = 20002, lessonId = 200, type = ChallengeType.INTRO, question = "お", orderIndex = 4) {
                option(id = 200004, text = "お", romaji = "o", correct = true)
            }
            challenge(id = 20003, lessonId = 200, type = ChallengeType.SELECT, question = "Which kana is 'a'?", orderIndex = 5) {
                option(id = 200005, text = "あ", correct = true)
                option(id = 200006, text = "い", correct = false)
                option(id = 200007, text = "う", correct = false)
            }
            challenge(id = 20004, lessonId = 200, type = ChallengeType.SELECT, question = "Which kana is 'u'?", orderIndex = 6) {
                option(id = 200008, text = "う", correct = true)
                option(id = 200009, text = "え", correct = false)
                option(id = 200010, text = "お", correct = false)
            }
            challenge(id = 20005, lessonId = 200, type = ChallengeType.MATCH_PAIRS, question = "Match each kana to its reading", orderIndex = 7) {
                option(id = 200011, text = "あ", correct = true)
                option(id = 200012, text = "a", correct = true)
                option(id = 200013, text = "い", correct = true)
                option(id = 200014, text = "i", correct = true)
                option(id = 200015, text = "う", correct = true)
                option(id = 200016, text = "u", correct = true)
                option(id = 200017, text = "え", correct = true)
                option(id = 200018, text = "e", correct = true)
                option(id = 200019, text = "お", correct = true)
                option(id = 200020, text = "o", correct = true)
            }
            challenge(id = 20006, lessonId = 200, type = ChallengeType.SELECT, question = "Which kana is 'o'?", orderIndex = 8) {
                option(id = 200021, text = "お", correct = true)
                option(id = 200022, text = "え", correct = false)
                option(id = 200023, text = "あ", correct = false)
            }
            lesson(id = 201, title = "Lesson 2: Consonants か & さ Rows", orderIndex = 1)
            challenge(id = 20007, lessonId = 201, type = ChallengeType.INTRO, question = "か", orderIndex = 0) {
                option(id = 200024, text = "か", romaji = "ka", correct = true)
            }
            challenge(id = 20008, lessonId = 201, type = ChallengeType.INTRO, question = "き", orderIndex = 1) {
                option(id = 200025, text = "き", romaji = "ki", correct = true)
            }
            challenge(id = 20009, lessonId = 201, type = ChallengeType.INTRO, question = "く", orderIndex = 2) {
                option(id = 200026, text = "く", romaji = "ku", correct = true)
            }
            challenge(id = 20010, lessonId = 201, type = ChallengeType.INTRO, question = "け", orderIndex = 3) {
                option(id = 200027, text = "け", romaji = "ke", correct = true)
            }
            challenge(id = 20011, lessonId = 201, type = ChallengeType.INTRO, question = "こ", orderIndex = 4) {
                option(id = 200028, text = "こ", romaji = "ko", correct = true)
            }
            challenge(id = 20012, lessonId = 201, type = ChallengeType.INTRO, question = "さ", orderIndex = 5) {
                option(id = 200029, text = "さ", romaji = "sa", correct = true)
            }
            challenge(id = 20013, lessonId = 201, type = ChallengeType.INTRO, question = "し", orderIndex = 6) {
                option(id = 200030, text = "し", romaji = "shi", correct = true)
            }
            challenge(id = 20014, lessonId = 201, type = ChallengeType.INTRO, question = "す", orderIndex = 7) {
                option(id = 200031, text = "す", romaji = "su", correct = true)
            }
            challenge(id = 20015, lessonId = 201, type = ChallengeType.INTRO, question = "せ", orderIndex = 8) {
                option(id = 200032, text = "せ", romaji = "se", correct = true)
            }
            challenge(id = 20016, lessonId = 201, type = ChallengeType.INTRO, question = "そ", orderIndex = 9) {
                option(id = 200033, text = "そ", romaji = "so", correct = true)
            }
            challenge(id = 20017, lessonId = 201, type = ChallengeType.SELECT, question = "Which kana is 'ka'?", orderIndex = 10) {
                option(id = 200034, text = "か", correct = true)
                option(id = 200035, text = "き", correct = false)
                option(id = 200036, text = "く", correct = false)
            }
            challenge(id = 20018, lessonId = 201, type = ChallengeType.SELECT, question = "Which kana is 'so'?", orderIndex = 11) {
                option(id = 200037, text = "そ", correct = true)
                option(id = 200038, text = "さ", correct = false)
                option(id = 200039, text = "し", correct = false)
            }
            challenge(id = 20019, lessonId = 201, type = ChallengeType.MATCH_PAIRS, question = "Match each kana to its reading", orderIndex = 12) {
                option(id = 200040, text = "か", correct = true)
                option(id = 200041, text = "ka", correct = true)
                option(id = 200042, text = "き", correct = true)
                option(id = 200043, text = "ki", correct = true)
                option(id = 200044, text = "く", correct = true)
                option(id = 200045, text = "ku", correct = true)
                option(id = 200046, text = "け", correct = true)
                option(id = 200047, text = "ke", correct = true)
                option(id = 200048, text = "こ", correct = true)
                option(id = 200049, text = "ko", correct = true)
            }
            challenge(id = 20020, lessonId = 201, type = ChallengeType.SELECT, question = "Which kana is 'shi'?", orderIndex = 13) {
                option(id = 200050, text = "し", correct = true)
                option(id = 200051, text = "さ", correct = false)
                option(id = 200052, text = "す", correct = false)
            }
            lesson(id = 2201, title = "Lesson 3: た Row", orderIndex = 2)
            challenge(id = 220100, lessonId = 2201, type = ChallengeType.INTRO, question = "Sound: ta", orderIndex = 0) {
                option(id = 2201000, text = "た", romaji = "ta", correct = true)
            }
            challenge(id = 220101, lessonId = 2201, type = ChallengeType.INTRO, question = "Sound: chi", orderIndex = 1) {
                option(id = 2201001, text = "ち", romaji = "chi", correct = true)
            }
            challenge(id = 220102, lessonId = 2201, type = ChallengeType.INTRO, question = "Sound: tsu", orderIndex = 2) {
                option(id = 2201002, text = "つ", romaji = "tsu", correct = true)
            }
            challenge(id = 230001, lessonId = 2201, type = ChallengeType.INTRO, question = "Sound: te", orderIndex = 3) {
                option(id = 2300001, text = "て", romaji = "te", correct = true)
            }
            challenge(id = 230002, lessonId = 2201, type = ChallengeType.INTRO, question = "Sound: to", orderIndex = 4) {
                option(id = 2300002, text = "と", romaji = "to", correct = true)
            }
            challenge(id = 220103, lessonId = 2201, type = ChallengeType.SELECT, question = "Which kana is 'chi'?", orderIndex = 5) {
                option(id = 2201003, text = "ち", correct = true)
                option(id = 2201004, text = "た", correct = false)
                option(id = 2201005, text = "つ", correct = false)
            }
            challenge(id = 230007, lessonId = 2201, type = ChallengeType.SELECT, question = "Which kana is 'te'?", orderIndex = 6) {
                option(id = 2300007, text = "て", correct = true)
                option(id = 2300008, text = "と", correct = false)
                option(id = 2300009, text = "た", correct = false)
            }
            challenge(id = 240001, lessonId = 2201, type = ChallengeType.SELECT, question = "Which kana is 'ta'?", orderIndex = 7) {
                option(id = 2400001, text = "た", correct = true)
                option(id = 2400002, text = "ち", correct = false)
                option(id = 2400003, text = "と", correct = false)
            }
            challenge(id = 240002, lessonId = 2201, type = ChallengeType.SELECT, question = "Which kana is 'tsu'?", orderIndex = 8) {
                option(id = 2400004, text = "つ", correct = true)
                option(id = 2400005, text = "て", correct = false)
                option(id = 2400006, text = "ち", correct = false)
            }
            challenge(id = 240003, lessonId = 2201, type = ChallengeType.SELECT, question = "Which kana is 'to'?", orderIndex = 9) {
                option(id = 2400007, text = "と", correct = true)
                option(id = 2400008, text = "て", correct = false)
                option(id = 2400009, text = "つ", correct = false)
            }
            lesson(id = 22011, title = "Lesson 4: な Row", orderIndex = 3)
            challenge(id = 220106, lessonId = 22011, type = ChallengeType.INTRO, question = "Sound: na", orderIndex = 0) {
                option(id = 2201012, text = "な", romaji = "na", correct = true)
            }
            challenge(id = 220107, lessonId = 22011, type = ChallengeType.INTRO, question = "Sound: ni", orderIndex = 1) {
                option(id = 2201013, text = "に", romaji = "ni", correct = true)
            }
            challenge(id = 220108, lessonId = 22011, type = ChallengeType.INTRO, question = "Sound: nu", orderIndex = 2) {
                option(id = 2201014, text = "ぬ", romaji = "nu", correct = true)
            }
            challenge(id = 230003, lessonId = 22011, type = ChallengeType.INTRO, question = "Sound: ne", orderIndex = 3) {
                option(id = 2300003, text = "ね", romaji = "ne", correct = true)
            }
            challenge(id = 230004, lessonId = 22011, type = ChallengeType.INTRO, question = "Sound: no", orderIndex = 4) {
                option(id = 2300004, text = "の", romaji = "no", correct = true)
            }
            challenge(id = 220104, lessonId = 22011, type = ChallengeType.SELECT, question = "Which kana is 'ni'?", orderIndex = 5) {
                option(id = 2201006, text = "に", correct = true)
                option(id = 2201007, text = "な", correct = false)
                option(id = 2201008, text = "ぬ", correct = false)
            }
            challenge(id = 230008, lessonId = 22011, type = ChallengeType.SELECT, question = "Which kana is 'ne'?", orderIndex = 6) {
                option(id = 2300010, text = "ね", correct = true)
                option(id = 2300011, text = "の", correct = false)
                option(id = 2300012, text = "ぬ", correct = false)
            }
            challenge(id = 240004, lessonId = 22011, type = ChallengeType.SELECT, question = "Which kana is 'na'?", orderIndex = 7) {
                option(id = 2400010, text = "な", correct = true)
                option(id = 2400011, text = "に", correct = false)
                option(id = 2400012, text = "の", correct = false)
            }
            challenge(id = 240005, lessonId = 22011, type = ChallengeType.SELECT, question = "Which kana is 'nu'?", orderIndex = 8) {
                option(id = 2400013, text = "ぬ", correct = true)
                option(id = 2400014, text = "ね", correct = false)
                option(id = 2400015, text = "に", correct = false)
            }
            challenge(id = 240006, lessonId = 22011, type = ChallengeType.SELECT, question = "Which kana is 'no'?", orderIndex = 9) {
                option(id = 2400016, text = "の", correct = true)
                option(id = 2400017, text = "ぬ", correct = false)
                option(id = 2400018, text = "な", correct = false)
            }
            lesson(id = 22012, title = "Lesson 5: は Row", orderIndex = 4)
            challenge(id = 220109, lessonId = 22012, type = ChallengeType.INTRO, question = "Sound: ha", orderIndex = 0) {
                option(id = 2201015, text = "は", romaji = "ha", correct = true)
            }
            challenge(id = 220110, lessonId = 22012, type = ChallengeType.INTRO, question = "Sound: hi", orderIndex = 1) {
                option(id = 2201016, text = "ひ", romaji = "hi", correct = true)
            }
            challenge(id = 230005, lessonId = 22012, type = ChallengeType.INTRO, question = "Sound: fu", orderIndex = 2) {
                option(id = 2300005, text = "ふ", romaji = "fu", correct = true)
            }
            challenge(id = 230006, lessonId = 22012, type = ChallengeType.INTRO, question = "Sound: he", orderIndex = 3) {
                option(id = 2300006, text = "へ", romaji = "he", correct = true)
            }
            challenge(id = 220111, lessonId = 22012, type = ChallengeType.INTRO, question = "Sound: ho", orderIndex = 4) {
                option(id = 2201017, text = "ほ", romaji = "ho", correct = true)
            }
            challenge(id = 220105, lessonId = 22012, type = ChallengeType.SELECT, question = "Which kana is 'ho'?", orderIndex = 5) {
                option(id = 2201009, text = "ほ", correct = true)
                option(id = 2201010, text = "は", correct = false)
                option(id = 2201011, text = "ひ", correct = false)
            }
            challenge(id = 230009, lessonId = 22012, type = ChallengeType.SELECT, question = "Which kana is 'fu'?", orderIndex = 6) {
                option(id = 2300013, text = "ふ", correct = true)
                option(id = 2300014, text = "へ", correct = false)
                option(id = 2300015, text = "ほ", correct = false)
            }
            challenge(id = 240007, lessonId = 22012, type = ChallengeType.SELECT, question = "Which kana is 'ha'?", orderIndex = 7) {
                option(id = 2400019, text = "は", correct = true)
                option(id = 2400020, text = "ほ", correct = false)
                option(id = 2400021, text = "ひ", correct = false)
            }
            challenge(id = 240008, lessonId = 22012, type = ChallengeType.SELECT, question = "Which kana is 'hi'?", orderIndex = 8) {
                option(id = 2400022, text = "ひ", correct = true)
                option(id = 2400023, text = "ふ", correct = false)
                option(id = 2400024, text = "へ", correct = false)
            }
            challenge(id = 240009, lessonId = 22012, type = ChallengeType.SELECT, question = "Which kana is 'he'?", orderIndex = 9) {
                option(id = 2400025, text = "へ", correct = true)
                option(id = 2400026, text = "ふ", correct = false)
                option(id = 2400027, text = "は", correct = false)
            }
            lesson(id = 2202, title = "Lesson 6: ま Row", orderIndex = 5)
            challenge(id = 230010, lessonId = 2202, type = ChallengeType.INTRO, question = "Sound: ma", orderIndex = 0) {
                option(id = 2300016, text = "ま", romaji = "ma", correct = true)
            }
            challenge(id = 230011, lessonId = 2202, type = ChallengeType.INTRO, question = "Sound: mi", orderIndex = 1) {
                option(id = 2300017, text = "み", romaji = "mi", correct = true)
            }
            challenge(id = 230012, lessonId = 2202, type = ChallengeType.INTRO, question = "Sound: mu", orderIndex = 2) {
                option(id = 2300018, text = "む", romaji = "mu", correct = true)
            }
            challenge(id = 230013, lessonId = 2202, type = ChallengeType.INTRO, question = "Sound: me", orderIndex = 3) {
                option(id = 2300019, text = "め", romaji = "me", correct = true)
            }
            challenge(id = 230014, lessonId = 2202, type = ChallengeType.INTRO, question = "Sound: mo", orderIndex = 4) {
                option(id = 2300020, text = "も", romaji = "mo", correct = true)
            }
            challenge(id = 230021, lessonId = 2202, type = ChallengeType.SELECT, question = "Which kana is 'ma'?", orderIndex = 5) {
                option(id = 2300027, text = "ま", correct = true)
                option(id = 2300028, text = "も", correct = false)
                option(id = 2300029, text = "み", correct = false)
            }
            challenge(id = 230024, lessonId = 2202, type = ChallengeType.SELECT, question = "Which kana is 'me'?", orderIndex = 6) {
                option(id = 2300036, text = "め", correct = true)
                option(id = 2300037, text = "む", correct = false)
                option(id = 2300038, text = "も", correct = false)
            }
            challenge(id = 240010, lessonId = 2202, type = ChallengeType.SELECT, question = "Which kana is 'mi'?", orderIndex = 7) {
                option(id = 2400028, text = "み", correct = true)
                option(id = 2400029, text = "ま", correct = false)
                option(id = 2400030, text = "む", correct = false)
            }
            challenge(id = 240011, lessonId = 2202, type = ChallengeType.SELECT, question = "Which kana is 'mu'?", orderIndex = 8) {
                option(id = 2400031, text = "む", correct = true)
                option(id = 2400032, text = "め", correct = false)
                option(id = 2400033, text = "も", correct = false)
            }
            challenge(id = 240012, lessonId = 2202, type = ChallengeType.SELECT, question = "Which kana is 'mo'?", orderIndex = 9) {
                option(id = 2400034, text = "も", correct = true)
                option(id = 2400035, text = "ま", correct = false)
                option(id = 2400036, text = "め", correct = false)
            }
            lesson(id = 22021, title = "Lesson 7: や & ら Rows", orderIndex = 6)
            challenge(id = 230015, lessonId = 22021, type = ChallengeType.INTRO, question = "Sound: ya", orderIndex = 0) {
                option(id = 2300021, text = "や", romaji = "ya", correct = true)
            }
            challenge(id = 230016, lessonId = 22021, type = ChallengeType.INTRO, question = "Sound: yu", orderIndex = 1) {
                option(id = 2300022, text = "ゆ", romaji = "yu", correct = true)
            }
            challenge(id = 230017, lessonId = 22021, type = ChallengeType.INTRO, question = "Sound: yo", orderIndex = 2) {
                option(id = 2300023, text = "よ", romaji = "yo", correct = true)
            }
            challenge(id = 220200, lessonId = 22021, type = ChallengeType.INTRO, question = "Sound: ra", orderIndex = 3) {
                option(id = 2202000, text = "ら", romaji = "ra", correct = true)
            }
            challenge(id = 220201, lessonId = 22021, type = ChallengeType.INTRO, question = "Sound: ri", orderIndex = 4) {
                option(id = 2202001, text = "り", romaji = "ri", correct = true)
            }
            challenge(id = 220202, lessonId = 22021, type = ChallengeType.INTRO, question = "Sound: ru", orderIndex = 5) {
                option(id = 2202002, text = "る", romaji = "ru", correct = true)
            }
            challenge(id = 230018, lessonId = 22021, type = ChallengeType.INTRO, question = "Sound: re", orderIndex = 6) {
                option(id = 2300024, text = "れ", romaji = "re", correct = true)
            }
            challenge(id = 230019, lessonId = 22021, type = ChallengeType.INTRO, question = "Sound: ro", orderIndex = 7) {
                option(id = 2300025, text = "ろ", romaji = "ro", correct = true)
            }
            challenge(id = 230022, lessonId = 22021, type = ChallengeType.SELECT, question = "Which kana is 'yo'?", orderIndex = 8) {
                option(id = 2300030, text = "よ", correct = true)
                option(id = 2300031, text = "や", correct = false)
                option(id = 2300032, text = "ゆ", correct = false)
            }
            challenge(id = 220204, lessonId = 22021, type = ChallengeType.SELECT, question = "Which kana is 'ri'?", orderIndex = 9) {
                option(id = 2202004, text = "り", correct = true)
                option(id = 2202005, text = "ら", correct = false)
                option(id = 2202006, text = "る", correct = false)
            }
            challenge(id = 240013, lessonId = 22021, type = ChallengeType.SELECT, question = "Which kana is 'ya'?", orderIndex = 10) {
                option(id = 2400037, text = "や", correct = true)
                option(id = 2400038, text = "ゆ", correct = false)
                option(id = 2400039, text = "よ", correct = false)
            }
            challenge(id = 240014, lessonId = 22021, type = ChallengeType.SELECT, question = "Which kana is 'yu'?", orderIndex = 11) {
                option(id = 2400040, text = "ゆ", correct = true)
                option(id = 2400041, text = "よ", correct = false)
                option(id = 2400042, text = "や", correct = false)
            }
            challenge(id = 240015, lessonId = 22021, type = ChallengeType.SELECT, question = "Which kana is 'ra'?", orderIndex = 12) {
                option(id = 2400043, text = "ら", correct = true)
                option(id = 2400044, text = "り", correct = false)
                option(id = 2400045, text = "ろ", correct = false)
            }
            challenge(id = 240016, lessonId = 22021, type = ChallengeType.SELECT, question = "Which kana is 'ru'?", orderIndex = 13) {
                option(id = 2400046, text = "る", correct = true)
                option(id = 2400047, text = "ろ", correct = false)
                option(id = 2400048, text = "れ", correct = false)
            }
            challenge(id = 240017, lessonId = 22021, type = ChallengeType.SELECT, question = "Which kana is 're'?", orderIndex = 14) {
                option(id = 2400049, text = "れ", correct = true)
                option(id = 2400050, text = "ら", correct = false)
                option(id = 2400051, text = "る", correct = false)
            }
            challenge(id = 240018, lessonId = 22021, type = ChallengeType.SELECT, question = "Which kana is 'ro'?", orderIndex = 15) {
                option(id = 2400052, text = "ろ", correct = true)
                option(id = 2400053, text = "る", correct = false)
                option(id = 2400054, text = "れ", correct = false)
            }
            lesson(id = 22022, title = "Lesson 8: わ・を・ん & Sounds", orderIndex = 7)
            challenge(id = 220203, lessonId = 22022, type = ChallengeType.INTRO, question = "Sound: wa", orderIndex = 0) {
                option(id = 2202003, text = "わ", romaji = "wa", correct = true)
            }
            challenge(id = 220208, lessonId = 22022, type = ChallengeType.INTRO, question = "Sound: o (object particle)", orderIndex = 1) {
                option(id = 2202014, text = "を", romaji = "o", correct = true)
            }
            challenge(id = 220209, lessonId = 22022, type = ChallengeType.INTRO, question = "Sound: n", orderIndex = 2, ruleText = "ん is the only consonant that stands alone as a full beat (mora). It never starts a word.") {
                option(id = 2202015, text = "ん", romaji = "n", correct = true)
            }
            challenge(id = 230020, lessonId = 22022, type = ChallengeType.INTRO, question = "Sound: ga (voiced か)", orderIndex = 3, ruleText = "Adding dakuten (゛) voices a consonant: か→が (ga), さ→ざ (za), た→だ (da), は→ば (ba). A small circle (゜) turns は-row into p: ぱ (pa).") {
                option(id = 2300026, text = "が", romaji = "ga", correct = true)
            }
            challenge(id = 220207, lessonId = 22022, type = ChallengeType.INTRO, question = "Sound: cha (combined)", orderIndex = 4, ruleText = "Small ゃ/ゅ/ょ combine with i-row kana: ちゃ (cha), しゃ (sha), きゅ (kyu).") {
                option(id = 2202013, text = "ちゃ", romaji = "cha", correct = true)
            }
            challenge(id = 220210, lessonId = 22022, type = ChallengeType.INTRO, question = "Sound: sha (combined)", orderIndex = 5) {
                option(id = 2202016, text = "しゃ", romaji = "sha", correct = true)
            }
            challenge(id = 220211, lessonId = 22022, type = ChallengeType.INTRO, question = "Sound: kyu (combined)", orderIndex = 6) {
                option(id = 2202017, text = "きゅ", romaji = "kyu", correct = true)
            }
            challenge(id = 220205, lessonId = 22022, type = ChallengeType.SELECT, question = "Which kana is 'n'?", orderIndex = 7) {
                option(id = 2202007, text = "ん", correct = true)
                option(id = 2202008, text = "わ", correct = false)
                option(id = 2202009, text = "を", correct = false)
            }
            challenge(id = 220206, lessonId = 22022, type = ChallengeType.SELECT, question = "Which combination reads 'cha'?", orderIndex = 8) {
                option(id = 2202010, text = "ちゃ", correct = true)
                option(id = 2202011, text = "しゃ", correct = false)
                option(id = 2202012, text = "きゅ", correct = false)
            }
            challenge(id = 230023, lessonId = 22022, type = ChallengeType.SELECT, question = "Which kana is 'ga'?", orderIndex = 9) {
                option(id = 2300033, text = "が", correct = true)
                option(id = 2300034, text = "わ", correct = false)
                option(id = 2300035, text = "を", correct = false)
            }
            challenge(id = 240019, lessonId = 22022, type = ChallengeType.SELECT, question = "Which kana is 'wa'?", orderIndex = 10) {
                option(id = 2400055, text = "わ", correct = true)
                option(id = 2400056, text = "を", correct = false)
                option(id = 2400057, text = "ん", correct = false)
            }
            challenge(id = 240020, lessonId = 22022, type = ChallengeType.SELECT, question = "Which kana is 'o' (object particle)?", orderIndex = 11) {
                option(id = 2400058, text = "を", correct = true)
                option(id = 2400059, text = "わ", correct = false)
                option(id = 2400060, text = "ん", correct = false)
            }
            challenge(id = 240021, lessonId = 22022, type = ChallengeType.SELECT, question = "Which combination reads 'sha'?", orderIndex = 12) {
                option(id = 2400061, text = "しゃ", correct = true)
                option(id = 2400062, text = "ちゃ", correct = false)
                option(id = 2400063, text = "きゅ", correct = false)
            }
            challenge(id = 240022, lessonId = 22022, type = ChallengeType.SELECT, question = "Which combination reads 'kyu'?", orderIndex = 13) {
                option(id = 2400064, text = "きゅ", correct = true)
                option(id = 2400065, text = "しゃ", correct = false)
                option(id = 2400066, text = "ちゃ", correct = false)
            }
            lesson(id = 20001, title = "Lesson 9: First Words", orderIndex = 8)
            challenge(id = 20021, lessonId = 20001, type = ChallengeType.INTRO, question = "あい — love", orderIndex = 0) {
                option(id = 200053, text = "あい", romaji = "ai", correct = true)
            }
            challenge(id = 20022, lessonId = 20001, type = ChallengeType.INTRO, question = "いえ — house", orderIndex = 1) {
                option(id = 200054, text = "いえ", romaji = "ie", correct = true)
            }
            challenge(id = 20023, lessonId = 20001, type = ChallengeType.INTRO, question = "うえ — up / above", orderIndex = 2) {
                option(id = 200055, text = "うえ", romaji = "ue", correct = true)
            }
            challenge(id = 20024, lessonId = 20001, type = ChallengeType.INTRO, question = "あお — blue", orderIndex = 3) {
                option(id = 200056, text = "あお", romaji = "ao", correct = true)
            }
            challenge(id = 20025, lessonId = 20001, type = ChallengeType.INTRO, question = "あさ — morning", orderIndex = 4) {
                option(id = 200057, text = "あさ", romaji = "asa", correct = true)
            }
            challenge(id = 20026, lessonId = 20001, type = ChallengeType.SELECT, question = "Which word means 'love'?", orderIndex = 5) {
                option(id = 200058, text = "あい", romaji = "ai", correct = true)
                option(id = 200059, text = "いえ", romaji = "ie", correct = false)
                option(id = 200060, text = "あお", romaji = "ao", correct = false)
            }
            challenge(id = 20027, lessonId = 20001, type = ChallengeType.SELECT, question = "Which word means 'morning'?", orderIndex = 6) {
                option(id = 200061, text = "あさ", romaji = "asa", correct = true)
                option(id = 200062, text = "うえ", romaji = "ue", correct = false)
                option(id = 200063, text = "あい", romaji = "ai", correct = false)
            }
            challenge(id = 20028, lessonId = 20001, type = ChallengeType.WORD_BANK, question = "Assemble: 'house'", orderIndex = 7) {
                option(id = 200064, text = "い", romaji = "i", correct = true)
                option(id = 200065, text = "え", romaji = "e", correct = true)
                option(id = 200066, text = "あ", romaji = "a", correct = false)
                option(id = 200067, text = "う", romaji = "u", correct = false)
            }
            challenge(id = 20029, lessonId = 20001, type = ChallengeType.SELECT, question = "Which one means 'up / above'?", orderIndex = 8) {
                option(id = 200068, text = "うえ", romaji = "ue", correct = true)
                option(id = 200069, text = "あお", romaji = "ao", correct = false)
                option(id = 200070, text = "あさ", romaji = "asa", correct = false)
            }
            lesson(id = 20002, title = "Lesson 10: Daily Greetings", orderIndex = 9)
            challenge(id = 20030, lessonId = 20002, type = ChallengeType.INTRO, question = "こんにちは — Hello", audioSrc = "asset:///audio/ja/konnichiwa.ogg", orderIndex = 0) {
                option(id = 200071, text = "こんにちは", romaji = "Konnichiwa", correct = true, audioSrc = "asset:///audio/ja/konnichiwa.ogg")
            }
            challenge(id = 20031, lessonId = 20002, type = ChallengeType.INTRO, question = "ありがとう — Thank you", audioSrc = "asset:///audio/ja/arigatou.ogg", orderIndex = 1) {
                option(id = 200072, text = "ありがとう", romaji = "Arigatou", correct = true, audioSrc = "asset:///audio/ja/arigatou.ogg")
            }
            challenge(id = 20032, lessonId = 20002, type = ChallengeType.INTRO, question = "はい — Yes", audioSrc = "asset:///audio/ja/hai.ogg", orderIndex = 2) {
                option(id = 200073, text = "はい", romaji = "Hai", correct = true, audioSrc = "asset:///audio/ja/hai.ogg")
            }
            challenge(id = 20033, lessonId = 20002, type = ChallengeType.SELECT, question = "Which one means 'Hello'?", orderIndex = 3) {
                option(id = 200074, text = "こんにちは", romaji = "Konnichiwa", correct = true, audioSrc = "asset:///audio/ja/konnichiwa.ogg")
                option(id = 200075, text = "ありがとう", romaji = "Arigatou", correct = false)
                option(id = 200076, text = "はい", romaji = "Hai", correct = false)
            }
            challenge(id = 20034, lessonId = 20002, type = ChallengeType.SELECT, question = "How do you say 'Thank you'?", orderIndex = 4) {
                option(id = 200077, text = "ありがとう", romaji = "Arigatou", correct = true, audioSrc = "asset:///audio/ja/arigatou.ogg")
                option(id = 200078, text = "はい", romaji = "Hai", correct = false)
                option(id = 200079, text = "こんにちは", romaji = "Konnichiwa", correct = false)
            }
            challenge(id = 20035, lessonId = 20002, type = ChallengeType.ASSIST, question = "Complete the greeting: 'Thank you' = ___", orderIndex = 5) {
                option(id = 200080, text = "ありがとう", romaji = "Arigatou", correct = true)
                option(id = 200081, text = "こんにちは", romaji = "Konnichiwa", correct = false)
                option(id = 200082, text = "はい", romaji = "Hai", correct = false)
            }
            challenge(id = 20036, lessonId = 20002, type = ChallengeType.WORD_BANK, question = "Assemble: 'Yes, thank you'", orderIndex = 6) {
                option(id = 200083, text = "はい", romaji = "hai", correct = true)
                option(id = 200084, text = "ありがとう", romaji = "arigatou", correct = true)
                option(id = 200085, text = "こんにちは", romaji = "konnichiwa", correct = false)
                option(id = 200086, text = "あい", romaji = "ai", correct = false)
            }
            challenge(id = 20037, lessonId = 20002, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/ja/konnichiwa.ogg", orderIndex = 7) {
                option(id = 200087, text = "こんにちは", romaji = "Konnichiwa", correct = true)
                option(id = 200088, text = "ありがとう", romaji = "Arigatou", correct = false)
                option(id = 200089, text = "はい", romaji = "Hai", correct = false)
            }
            lesson(id = 20003, title = "Lesson 11: Numbers 1–3", orderIndex = 10)
            challenge(id = 20038, lessonId = 20003, type = ChallengeType.INTRO, question = "いち (一) — One (1)", orderIndex = 0) {
                option(id = 200090, text = "いち", romaji = "ichi", correct = true)
            }
            challenge(id = 20039, lessonId = 20003, type = ChallengeType.INTRO, question = "に (二) — Two (2)", orderIndex = 1) {
                option(id = 200091, text = "に", romaji = "ni", correct = true)
            }
            challenge(id = 20040, lessonId = 20003, type = ChallengeType.INTRO, question = "さん (三) — Three (3)", orderIndex = 2) {
                option(id = 200092, text = "さん", romaji = "san", correct = true)
            }
            challenge(id = 20041, lessonId = 20003, type = ChallengeType.SELECT, question = "Which kanji is 'One (1)'?", orderIndex = 3) {
                option(id = 200093, text = "一", romaji = "ichi", correct = true)
                option(id = 200094, text = "二", romaji = "ni", correct = false)
                option(id = 200095, text = "三", romaji = "san", correct = false)
            }
            challenge(id = 20042, lessonId = 20003, type = ChallengeType.SELECT, question = "Which kanji is 'Two (2)'?", orderIndex = 4) {
                option(id = 200096, text = "二", romaji = "ni", correct = true)
                option(id = 200097, text = "一", romaji = "ichi", correct = false)
                option(id = 200098, text = "三", romaji = "san", correct = false)
            }
            challenge(id = 20043, lessonId = 20003, type = ChallengeType.SELECT, question = "Which kanji is 'Three (3)'?", orderIndex = 5) {
                option(id = 200099, text = "三", romaji = "san", correct = true)
                option(id = 200100, text = "一", romaji = "ichi", correct = false)
                option(id = 200101, text = "二", romaji = "ni", correct = false)
            }
            challenge(id = 20044, lessonId = 20003, type = ChallengeType.WORD_BANK, question = "Assemble: 'One, two, three'", orderIndex = 6) {
                option(id = 200102, text = "いち", romaji = "ichi", correct = true)
                option(id = 200103, text = "に", romaji = "ni", correct = true)
                option(id = 200104, text = "さん", romaji = "san", correct = true)
                option(id = 200105, text = "あい", romaji = "ai", correct = false)
                option(id = 200106, text = "あさ", romaji = "asa", correct = false)
            }
            challenge(id = 20045, lessonId = 20003, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/ja/ichi_ni_san.ogg", orderIndex = 7) {
                option(id = 200107, text = "いち に さん", romaji = "ichi ni san", correct = true)
                option(id = 200108, text = "いち に あさ", romaji = "ichi ni asa", correct = false)
                option(id = 200109, text = "あい に さん", romaji = "ai ni san", correct = false)
            }
        },
        unit(id = 21, courseId = 2, title = "Unit 2: Daily Life & Food", description = "Common phrases for dining, polite interactions, and refreshments", orderIndex = 1) {
            lesson(id = 202, title = "Lesson 12: Eating & Drinking", orderIndex = 0)
            challenge(id = 100501, lessonId = 202, type = ChallengeType.INTRO, question = "Water", romaji = "omizu", audioSrc = "asset:///audio/ja/mizu.ogg", orderIndex = 0) {
                option(id = 1005001, text = "おみず", romaji = "omizu", correct = true, audioSrc = "asset:///audio/ja/mizu.ogg")
            }
            challenge(id = 100502, lessonId = 202, type = ChallengeType.INTRO, question = "Green tea", romaji = "ocha", audioSrc = "asset:///audio/ja/ocha.ogg", orderIndex = 1) {
                option(id = 1005002, text = "おちゃ", romaji = "ocha", correct = true, audioSrc = "asset:///audio/ja/ocha.ogg")
            }
            challenge(id = 100503, lessonId = 202, type = ChallengeType.INTRO, question = "を — object particle", romaji = "o", orderIndex = 2, ruleText = "In Japanese, particles are tiny markers placed after a word to show its role.\nを (pronounced \"o\") marks the direct object — what you want, eat, or drink. Example: おみず を ください ('water, please').") {
                option(id = 1005003, text = "を", romaji = "o", correct = true)
            }
            challenge(id = 100504, lessonId = 202, type = ChallengeType.INTRO, question = "please", romaji = "kudasai", orderIndex = 3) {
                option(id = 1005004, text = "ください", romaji = "kudasai", correct = true)
            }
            challenge(id = 100505, lessonId = 202, type = ChallengeType.INTRO, question = "rice / meal", romaji = "gohan", orderIndex = 4) {
                option(id = 1005005, text = "ごはん", romaji = "gohan", correct = true)
            }
            challenge(id = 230030, lessonId = 202, type = ChallengeType.INTRO, question = "Phrase said before eating", romaji = "itadakimasu", audioSrc = "asset:///audio/ja/itadakimasu.ogg", orderIndex = 5) {
                option(id = 2300040, text = "いただきます", romaji = "itadakimasu", correct = true, audioSrc = "asset:///audio/ja/itadakimasu.ogg")
            }
            challenge(id = 2009, lessonId = 202, type = ChallengeType.SELECT, question = "What is 'Water' in Japanese?", orderIndex = 6) {
                option(id = 20029, text = "おみず", romaji = "omizu", correct = true, audioSrc = "asset:///audio/ja/mizu.ogg")
                option(id = 20030, text = "おちゃ", romaji = "Ocha", correct = false, audioSrc = "asset:///audio/ja/ocha.ogg")
                option(id = 20031, text = "ごはん", romaji = "Gohan", correct = false)
            }
            challenge(id = 2010, lessonId = 202, type = ChallengeType.SELECT, question = "What is 'Green Tea'?", orderIndex = 7) {
                option(id = 20032, text = "おちゃ", romaji = "Ocha", correct = true, audioSrc = "asset:///audio/ja/ocha.ogg")
                option(id = 20033, text = "おみず", romaji = "omizu", correct = false, audioSrc = "asset:///audio/ja/mizu.ogg")
                option(id = 20034, text = "ごはん", romaji = "Gohan", correct = false)
            }
            challenge(id = 2011, lessonId = 202, type = ChallengeType.WORD_BANK, question = "Assemble: 'Water, please'", orderIndex = 8) {
                option(id = 20035, text = "おみず", romaji = "omizu", correct = true, audioSrc = "asset:///audio/ja/mizu.ogg")
                option(id = 20036, text = "を", romaji = "o", correct = true)
                option(id = 20037, text = "ください", romaji = "kudasai", correct = true)
                option(id = 20038, text = "おちゃ", romaji = "ocha", correct = false)
                option(id = 20039, text = "はい", romaji = "hai", correct = false)
            }
            challenge(id = 2012, lessonId = 202, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/ja/itadakimasu.ogg", orderIndex = 9) {
                option(id = 20040, text = "いただきます", romaji = "Itadakimasu", correct = true)
                option(id = 20041, text = "いただきません", romaji = "Itadakimasen", correct = false)
                option(id = 20042, text = "いだきます", romaji = "Idakimasu", correct = false)
            }
            lesson(id = 203, title = "Lesson 13: Politeness & Gratitude", orderIndex = 1)
            challenge(id = 100506, lessonId = 203, type = ChallengeType.INTRO, question = "Yes (review)", romaji = "hai", audioSrc = "asset:///audio/ja/hai.ogg", orderIndex = 0) {
                option(id = 1005006, text = "はい", romaji = "hai", correct = true, audioSrc = "asset:///audio/ja/hai.ogg")
            }
            challenge(id = 100507, lessonId = 203, type = ChallengeType.INTRO, question = "Excuse me / Sorry", romaji = "sumimasen", audioSrc = "asset:///audio/ja/sumimasen.ogg", orderIndex = 1) {
                option(id = 1005007, text = "すみません", romaji = "sumimasen", correct = true, audioSrc = "asset:///audio/ja/sumimasen.ogg")
            }
            challenge(id = 100508, lessonId = 203, type = ChallengeType.INTRO, question = "Thank you (review)", romaji = "arigatou", audioSrc = "asset:///audio/ja/arigatou.ogg", orderIndex = 2) {
                option(id = 1005008, text = "ありがとう", romaji = "arigatou", correct = true, audioSrc = "asset:///audio/ja/arigatou.ogg")
            }
            challenge(id = 100509, lessonId = 203, type = ChallengeType.INTRO, question = "Good morning", romaji = "ohayou", audioSrc = "asset:///audio/ja/ohayou.ogg", orderIndex = 3) {
                option(id = 1005009, text = "おはよう", romaji = "ohayou", correct = true, audioSrc = "asset:///audio/ja/ohayou.ogg")
            }
            challenge(id = 230031, lessonId = 203, type = ChallengeType.INTRO, question = "Polite suffix (used after ありがとう)", romaji = "gozaimasu", orderIndex = 4) {
                option(id = 2300041, text = "ございます", romaji = "gozaimasu", correct = true)
            }
            challenge(id = 2013, lessonId = 203, type = ChallengeType.SELECT, question = "How do you say 'Yes' in Japanese?", orderIndex = 5) {
                option(id = 20043, text = "はい", romaji = "Hai", correct = true, audioSrc = "asset:///audio/ja/hai.ogg")
                option(id = 20044, text = "いいえ", romaji = "Iie", correct = false)
                option(id = 20045, text = "さようなら", romaji = "Sayounara", correct = false)
            }
            challenge(id = 2014, lessonId = 203, type = ChallengeType.SELECT, question = "How do you say 'Excuse me / Sorry'?", orderIndex = 6) {
                option(id = 20046, text = "すみません", romaji = "Sumimasen", correct = true, audioSrc = "asset:///audio/ja/sumimasen.ogg")
                option(id = 20047, text = "ありがとう", romaji = "Arigatou", correct = false, audioSrc = "asset:///audio/ja/arigatou.ogg")
                option(id = 20048, text = "おはよう", romaji = "Ohayou", correct = false)
            }
            challenge(id = 2015, lessonId = 203, type = ChallengeType.WORD_BANK, question = "Assemble: 'Yes, thank you (polite)'", orderIndex = 7, grammaticalFocus = "ja.polite_register", ruleText = "ございます is the polite form of あります. Use ある with friends and family, ございます in polite speech.\nSo the polite thank-you is ありがとうございます, never あります.") {
                option(id = 20049, text = "はい", romaji = "hai", correct = true, audioSrc = "asset:///audio/ja/hai.ogg")
                option(id = 20050, text = "ありがとう", romaji = "arigatou", correct = true, audioSrc = "asset:///audio/ja/arigatou.ogg")
                option(id = 20051, text = "ございます", romaji = "gozaimasu", correct = true)
                option(id = 20052, text = "あります", romaji = "arimasu", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 20053, text = "すみません", romaji = "sumimasen", correct = false)
            }
            challenge(id = 2016, lessonId = 203, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/ja/sumimasen.ogg", orderIndex = 8) {
                option(id = 20054, text = "すみません", romaji = "Sumimasen", correct = true)
                option(id = 20055, text = "すいせん", romaji = "Suinsen", correct = false)
                option(id = 20056, text = "みません", romaji = "Mimasen", correct = false)
            }
        },
    ).withLegacyIntroAudio()
}
