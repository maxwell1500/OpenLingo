package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.models.ChallengeType

object A2CurriculumData {
    val spanishA2Units: List<UnitPayload> = listOf(
        unit(id = 18, courseId = 1, title = "Unit 9: Past Tense — Pretérito", description = "Completed past actions: hablé, comí, viví, llegamos, fui", orderIndex = 8) {
            lesson(id = 116, title = "Lesson 16: I Did It", orderIndex = 0)
            lesson(id = 117, title = "Lesson 17: A Trip to Sevilla", orderIndex = 1)
            lesson(id = 1201, title = "Lesson 18: Irregular Pretérito: ir & ser", orderIndex = 2)
            challenge(id = 1082, lessonId = 116, type = ChallengeType.SELECT, question = "Which one means 'I spoke with him yesterday'?", audioSrc = "asset:///audio/es/hable_con_el.ogg", orderIndex = 0, grammaticalFocus = "es.preterito.regular", ruleText = "The preterite marks one completed event: 1st person singular ends in -é, so hablé.\nhablaba is the imperfecto (an ongoing habit) and hablaré is the future. The ending decides which one you said.") {
                option(id = 10309, text = "Hablé con él ayer", romaji = "abhlˈe kon el ˈayer", correct = true, audioSrc = "asset:///audio/es/hable_con_el.ogg")
                option(id = 10310, text = "Hablaba con él ayer", correct = false, errorTag = "WRONG_TENSE")
                option(id = 10311, text = "Hablé con ella ayer", correct = false)
            }
            challenge(id = 1083, lessonId = 116, type = ChallengeType.WORD_BANK, question = "Assemble: 'We arrived on time'", orderIndex = 1, grammaticalFocus = "es.preterito.regular", ruleText = "nosotros in the preterite takes -amos, so llegamos.\nThe present is also llegamos, and the imperfecto is llegábamos. llegué belongs to 'yo' and llegáis to vosotros — neither can finish 'we'.") {
                option(id = 10312, text = "Llegamos", correct = true)
                option(id = 10313, text = "a", correct = true)
                option(id = 10314, text = "tiempo", correct = true)
                option(id = 10315, text = "llegué", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300006, text = "llegaba", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 1084, lessonId = 116, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/llegamos_a_tiempo.ogg", orderIndex = 2, grammaticalFocus = "es.preterito.regular", ruleText = "nosotros in the preterite takes -amos: llegamos a tiempo.\nllegué is 'I arrived' and llegaba is the imperfecto 'we/they used to arrive'. Same three words, different ending.") {
                option(id = 10316, text = "Llegamos a tiempo", romaji = "yeghˈamos a tˈiempo", correct = true)
                option(id = 10317, text = "Llegué a tiempo", correct = false, errorTag = "WRONG_PERSON")
                option(id = 10318, text = "Llegaba a tiempo", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30001, lessonId = 116, type = ChallengeType.CONJUGATE, question = "Which present form of hablar goes with 'yo'?", orderIndex = 3, grammaticalFocus = "es.present_person", ruleText = "Present -ar verbs drop the -ar and add the person ending: -o, -as, -a, -amos, -an.\nAfter 'yo' only hablo fits — hablas is tú, hablan is ellos, and hablé is a different tense entirely.") {
                option(id = 300100, text = "hablo", correct = true)
                option(id = 300101, text = "hablas", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300102, text = "hablan", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300103, text = "hablé", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30002, lessonId = 116, type = ChallengeType.WORD_BANK, question = "Assemble: 'Yo ___ español' — one subject, one tense, one ending", orderIndex = 4, grammaticalFocus = "es.present_person", ruleText = "Present + yo → hablo.\nEvery wrong tile here is the right frame with the wrong morpheme: hablas and hablan break person agreement, comí and hablaré break the tense. No amount of vocabulary knowledge gets you through this one.") {
                option(id = 300104, text = "Yo", correct = true)
                option(id = 300105, text = "hablo", correct = true)
                option(id = 300106, text = "español", correct = true)
                option(id = 300107, text = "hablas", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300108, text = "hablan", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300109, text = "comí", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300110, text = "hablaré", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30003, lessonId = 116, type = ChallengeType.FILL_BLANK, question = "Cuando era niño, yo ___ en Madrid.", orderIndex = 5, grammaticalFocus = "es.imperfecto", acceptedAnswers = "vivía|vivia", ruleText = "The imperfecto sets the scene rather than counting events: yo vivía 'I used to live'.\n-ar/-er take -aba, -ir takes -ía. viví is the preterite (one completed move) and vivo is the present.") {
                option(id = 300111, text = "vivía", correct = true)
                option(id = 300112, text = "viví", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300113, text = "vivo", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30004, lessonId = 116, type = ChallengeType.CONJUGATE, question = "Which preterite form of hablar goes with 'nosotros'?", orderIndex = 6, grammaticalFocus = "es.preterito.regular", ruleText = "Regular preterite endings: -é, -aste, -ó, -amos, -asteis, -aron.\n-nosotros takes -amos, so hablamos. hablábamos is the imperfecto — a habit, not a completed event.") {
                option(id = 300114, text = "hablamos", correct = true)
                option(id = 300115, text = "habláis", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300116, text = "hablaron", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300117, text = "hablábamos", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30005, lessonId = 116, type = ChallengeType.FILL_BLANK, question = "Ayer nosotros ___ a Sevilla.", orderIndex = 7, grammaticalFocus = "es.preterito.regular", acceptedAnswers = "viajamos", ruleText = "'Ayer' signals a completed event, so the preterite: nosotros + viajar → viajamos.\nviajábamos would be 'we used to travel' and viaja is 3rd person — both are the wrong shape for 'nosotros'.") {
                option(id = 300118, text = "viajamos", correct = true)
                option(id = 300119, text = "viajábamos", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300120, text = "viaja", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 1085, lessonId = 117, type = ChallengeType.SELECT, question = "Which one means 'I bought the train ticket'?", audioSrc = "asset:///audio/es/compre_el_billete.ogg", orderIndex = 0, grammaticalFocus = "es.preterito.regular", ruleText = "1st person singular preterite of an -ar verb: the infinitive loses -ar and gains an accented -é — comprar → compré.\nCompramos is 'we bought' and compro is the present 'I buy'.") {
                option(id = 10319, text = "Compré el billete de tren", romaji = "komprˈe el biyˈete de tren", correct = true, audioSrc = "asset:///audio/es/compre_el_billete.ogg")
                option(id = 10320, text = "Compramos el billete de tren", correct = false, errorTag = "WRONG_PERSON")
                option(id = 10321, text = "Compro el billete de tren", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 1086, lessonId = 117, type = ChallengeType.WORD_BANK, question = "Assemble: 'I spoke with him yesterday'", orderIndex = 1, grammaticalFocus = "es.preterito.regular", ruleText = "1st person singular preterite of hablar is hablé.\nhablaba is the imperfecto ('I used to speak') and hablamos is the preterite of 'we'. Neither can go with 'yo' + 'ayer'.") {
                option(id = 10322, text = "Hablé", correct = true)
                option(id = 10323, text = "con", correct = true)
                option(id = 10324, text = "él", correct = true)
                option(id = 10325, text = "ayer", correct = true)
                option(id = 10326, text = "hablaba", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300007, text = "hablamos", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 1087, romaji = "un bjˈaje en tren ˈana ˈola kˈarlos a dˈonde bas kˈarlos bˈoi a sebhˈiya komprˈe el biyˈete ˈayer en la estasˈion ˈana ke bien yˈo biajˈe a sebhˈiya el ˈaño pasˈadho yeghˈamos a tˈiempo y la komˈidha fue fantˈastika kˈarlos espˈero tenˈer sˈuerte tambˈien", lessonId = 117, type = ChallengeType.STORY, question = "📖 Un Viaje en Tren\n\nAna: \"¡Hola Carlos! ¿A dónde vas?\"\nCarlos: \"Voy a Sevilla. Compré el billete ayer en la estación.\"\nAna: \"¡Qué bien! Yo viajé a Sevilla el año pasado. Llegamos a tiempo y la comida fue fantástica.\"\nCarlos: \"Espero tener suerte también.\"\n\n❓ What did Carlos buy?", audioSrc = "asset:///audio/es/compre_el_billete.ogg", orderIndex = 2) {
                option(id = 10327, text = "Bought the train ticket", correct = true)
                option(id = 10328, text = "Arrived on time", correct = false)
                option(id = 10329, text = "Spoke with him", correct = false)
            }
            challenge(id = 30006, lessonId = 117, type = ChallengeType.CONJUGATE, question = "Which preterite form of llegar goes with 'ellos'?", orderIndex = 3, grammaticalFocus = "es.preterito.regular", ruleText = "The 3rd person plural preterite ends in -aron: llegaron.\nllegué is 'I arrived' (1st person singular) and llegaba is the imperfecto.") {
                option(id = 300121, text = "llegaron", correct = true)
                option(id = 300122, text = "llegué", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300123, text = "llegaba", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300124, text = "llega", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30007, lessonId = 117, type = ChallengeType.FILL_BLANK, question = "Mi amigo ___ el billete ayer.", orderIndex = 4, grammaticalFocus = "es.preterito.regular", acceptedAnswers = "compró", ruleText = "A single completed purchase in the past is preterite: él compró.\nThe 3rd person preterite of -ar/-er is an accented -ó; the present of the same verb is compra, with no accent.") {
                option(id = 300125, text = "compró", correct = true)
                option(id = 300126, text = "compra", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300127, text = "compraba", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30008, lessonId = 117, type = ChallengeType.WORD_BANK, question = "Assemble: 'Nosotros ___ a tiempo' — the preterite ending set", orderIndex = 5, grammaticalFocus = "es.preterito.regular", ruleText = "nosotros + llegar in the preterite → llegamos.\nllegué belongs to 'yo', llegáis to vosotros, and llegaba is the imperfecto. The subject fixes the ending.") {
                option(id = 300128, text = "Nosotros", correct = true)
                option(id = 300129, text = "llegamos", correct = true)
                option(id = 300130, text = "a", correct = true)
                option(id = 300131, text = "tiempo", correct = true)
                option(id = 300132, text = "llegué", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300133, text = "llegáis", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300134, text = "llegaba", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 31002, lessonId = 117, type = ChallengeType.CONJUGATE, question = "Which preterite form of escribir goes with 'yo'?", orderIndex = 6, heldOut = true, grammaticalFocus = "es.preterito.regular", ruleText = "1st person singular preterite of an -ir verb: escribir → escribí (accented -í).\nescribes is the present and escribía the imperfecto; escribimos is the preterite of 'we'.") {
                option(id = 310000, text = "escribí", correct = true)
                option(id = 310001, text = "escribes", correct = false, errorTag = "WRONG_TENSE")
                option(id = 310002, text = "escribía", correct = false, errorTag = "WRONG_TENSE")
                option(id = 310003, text = "escribimos", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 31003, lessonId = 117, type = ChallengeType.WORD_BANK, question = "Assemble: 'Ayer yo ___ una carta'", orderIndex = 7, heldOut = true, grammaticalFocus = "es.preterito.regular", ruleText = "1st person singular preterite of an -ir verb ends in -í: yo escribí.\nescribo is the present, escribíamos the imperfecto, and escribimos needs 'nosotros'.") {
                option(id = 310004, text = "Ayer", correct = true)
                option(id = 310005, text = "yo", correct = true)
                option(id = 310006, text = "escribí", correct = true)
                option(id = 310007, text = "una", correct = true)
                option(id = 310008, text = "carta", correct = true)
                option(id = 310009, text = "escribía", correct = false, errorTag = "WRONG_TENSE")
                option(id = 310010, text = "escribimos", correct = false, errorTag = "WRONG_PERSON")
                option(id = 310011, text = "escribo", correct = false, errorTag = "WRONG_TENSE")
            }
            // Lesson 1201: Irregular preterite of ir & ser (fui, fuiste, fue, fuimos, fueron)
            challenge(id = 110201, lessonId = 1201, type = ChallengeType.SELECT, question = "Which sentence means 'I went to Barcelona yesterday'?", orderIndex = 0, grammaticalFocus = "es.preterito.irregular", ruleText = "ir and ser share the same irregular preterite: fui, fuiste, fue, fuimos, fueron.\n'I went' is yo fui. voy is present and iba is imperfecto.") {
                option(id = 8002001, text = "Ayer fui a Barcelona", correct = true)
                option(id = 8002002, text = "Ayer voy a Barcelona", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002003, text = "Ayer fuiste a Barcelona", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110202, lessonId = 1201, type = ChallengeType.CONJUGATE, question = "Which preterite form of ir goes with 'nosotros'?", orderIndex = 1, grammaticalFocus = "es.preterito.irregular", ruleText = "Preterite of ir/ser: fui, fuiste, fue, fuimos, fueron.\nFor nosotros it is fuimos.") {
                option(id = 8002004, text = "fuimos", correct = true)
                option(id = 8002005, text = "fui", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002006, text = "fueron", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002007, text = "íbamos", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110203, lessonId = 1201, type = ChallengeType.FILL_BLANK, question = "El concierto ___ increíble anoche.", orderIndex = 2, grammaticalFocus = "es.preterito.irregular", acceptedAnswers = "fue", ruleText = "An event that ended ('anoche') uses preterite of ser: fue.\nfui is yo and es is present.") {
                option(id = 8002008, text = "fue", correct = true)
                option(id = 8002009, text = "fui", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002010, text = "es", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110204, lessonId = 1201, type = ChallengeType.WORD_BANK, question = "Assemble: 'They went to the beach'", orderIndex = 3, grammaticalFocus = "es.preterito.irregular", ruleText = "3rd person plural preterite of ir is fueron: Ellos fueron a la playa.\nfue is singular and van is present.") {
                option(id = 8002011, text = "Ellos", correct = true)
                option(id = 8002012, text = "fueron", correct = true)
                option(id = 8002013, text = "a", correct = true)
                option(id = 8002014, text = "la", correct = true)
                option(id = 8002015, text = "playa", correct = true)
                option(id = 8002016, text = "fue", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002017, text = "van", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110205, lessonId = 1201, type = ChallengeType.MATCH_PAIRS, question = "Match the ir/ser preterite forms", orderIndex = 4) {
                option(id = 8002018, text = "Fui", correct = true)
                option(id = 8002019, text = "I went / was", correct = true)
                option(id = 8002020, text = "Fuiste", correct = true)
                option(id = 8002021, text = "You went / were", correct = true)
                option(id = 8002022, text = "Fue", correct = true)
                option(id = 8002023, text = "He/She went / was", correct = true)
                option(id = 8002024, text = "Fuimos", correct = true)
                option(id = 8002025, text = "We went / were", correct = true)
            }
            challenge(id = 110206, lessonId = 1201, type = ChallengeType.STORY, question = "📖 El Fin de Semana\n\nLucía: \"¿Qué hiciste el sábado?\"\nMateo: \"Fui al museo con mi hermana. La exposición fue muy interesante.\"\nLucía: \"¡Qué bien! Nosotros fuimos al cine.\"\n\n❓ Where did Mateo go on Saturday?", orderIndex = 5) {
                option(id = 8002026, text = "To the museum with his sister", correct = true)
                option(id = 8002027, text = "To the cinema", correct = false)
                option(id = 8002028, text = "To the beach", correct = false)
            }
            challenge(id = 110207, lessonId = 1201, type = ChallengeType.CONJUGATE, question = "Which preterite form of ir goes with 'tú'?", orderIndex = 6, heldOut = true, grammaticalFocus = "es.preterito.irregular", ruleText = "The preterite of ir/ser for tú is fuiste.\nfui is yo, vas is present, and ibas is imperfecto.") {
                option(id = 8002029, text = "fuiste", correct = true)
                option(id = 8002030, text = "fui", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002031, text = "vas", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002032, text = "ibas", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110208, lessonId = 1201, type = ChallengeType.FILL_BLANK, question = "Mis amigos ___ al concierto el viernes.", orderIndex = 7, heldOut = true, grammaticalFocus = "es.preterito.irregular", acceptedAnswers = "fueron", ruleText = "Plural 'mis amigos' in a finished past event takes fueron.\nfue is singular and van is present.") {
                option(id = 8002033, text = "fueron", correct = true)
                option(id = 8002034, text = "fue", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002035, text = "van", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110209, lessonId = 1201, type = ChallengeType.CONJUGATE, question = "Which preterite form of ser goes with 'ellos'?", orderIndex = 8, heldOut = true, grammaticalFocus = "es.preterito.irregular", ruleText = "The preterite of ser for ellos is fueron.\neran is imperfecto, son is present, and fui is 1st person.") {
                option(id = 8002036, text = "fueron", correct = true)
                option(id = 8002037, text = "eran", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002038, text = "son", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002039, text = "fui", correct = false, errorTag = "WRONG_PERSON")
            }
        },
        unit(id = 19, courseId = 1, title = "Unit 10: Imperfecto, Future & Comparisons", description = "Past habits (era, vivía), near future (ir + a), and comparisons", orderIndex = 9) {
            lesson(id = 118, title = "Lesson 18: When I Was a Child", orderIndex = 0)
            lesson(id = 119, title = "Lesson 19: Past Habits", orderIndex = 1)
            lesson(id = 1202, title = "Lesson 20: Future with ir + a", orderIndex = 2)
            lesson(id = 1203, title = "Lesson 21: Comparisons & Daily Routine", orderIndex = 3)
            challenge(id = 1088, lessonId = 118, type = ChallengeType.SELECT, question = "Which one means 'When I was a child I lived in Madrid'?", audioSrc = "asset:///audio/es/cuando_era_nino.ogg", orderIndex = 0, grammaticalFocus = "es.imperfecto", ruleText = "era and vivía are both imperfecto: they describe how things were over a stretch of time.\nfue and viví are the preterite, which pins the sentence to a single completed event instead.") {
                option(id = 10330, text = "Cuando era niño vivía en Madrid", romaji = "kwˈando era nˈiño bibhˈia en madhrˈid", correct = true, audioSrc = "asset:///audio/es/cuando_era_nino.ogg")
                option(id = 10331, text = "Cuando fue niño vivía en Madrid", correct = false, errorTag = "WRONG_TENSE")
                option(id = 10332, text = "Cuando era niña vivía en Madrid", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 1089, lessonId = 118, type = ChallengeType.WORD_BANK, question = "Assemble: 'When I was a child I lived in Madrid'", orderIndex = 1, grammaticalFocus = "es.imperfecto", ruleText = "Cuando era niño vivía en Madrid: era (he was) and vivía (I lived) are both imperfecto, so the whole scene stays open.\nvivió is the preterite — one move, not a childhood — and viven cannot agree with 'yo'.") {
                option(id = 10333, text = "Cuando", correct = true)
                option(id = 10334, text = "era", correct = true)
                option(id = 10335, text = "niño", correct = true)
                option(id = 10336, text = "vivía", correct = true)
                option(id = 10337, text = "en", correct = true)
                option(id = 10338, text = "Madrid", correct = true)
                option(id = 10339, text = "vivió", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300008, text = "viven", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 1090, lessonId = 118, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/cuando_era_nino.ogg", orderIndex = 2, grammaticalFocus = "es.imperfecto", ruleText = "era, vivía, hacía — the -ía/-ía/-ía forms are the imperfecto.\nfue and viví are the preterite. The audio differs from the near-misses by one ending, so listen for it.") {
                option(id = 10340, text = "Cuando era niño vivía en Madrid", romaji = "kwˈando era nˈiño bibhˈia en madhrˈid", correct = true)
                option(id = 10341, text = "Cuando fue niño vivía en Madrid", correct = false, errorTag = "WRONG_TENSE")
                option(id = 10342, text = "Cuando era niño viví en Madrid", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30009, lessonId = 118, type = ChallengeType.CONJUGATE, question = "Which imperfect form of vivir goes with 'yo'?", orderIndex = 3, grammaticalFocus = "es.imperfecto", ruleText = "-ir verbs take -ía / -ías / -ía / -íamos / -ían in the imperfecto.\nAfter 'yo' that is vivía. viví is the preterite and vivimos/viven are the nosotros/ellos forms.") {
                option(id = 300135, text = "vivía", correct = true)
                option(id = 300136, text = "viví", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300137, text = "vivimos", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300138, text = "viven", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 30010, lessonId = 118, type = ChallengeType.WORD_BANK, question = "Assemble: 'Cuando era niño yo ___ en Madrid' — the imperfect ending set", orderIndex = 4, grammaticalFocus = "es.imperfecto", ruleText = "A childhood that lasted needs the imperfecto: yo vivía.\nviví is the preterite (one completed move), viviré the future, and viven cannot agree with 'yo'.") {
                option(id = 300139, text = "Cuando", correct = true)
                option(id = 300140, text = "era", correct = true)
                option(id = 300141, text = "niño", correct = true)
                option(id = 300142, text = "yo", correct = true)
                option(id = 300143, text = "vivía", correct = true)
                option(id = 300144, text = "en", correct = true)
                option(id = 300145, text = "Madrid", correct = true)
                option(id = 300146, text = "viví", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300147, text = "viven", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300148, text = "viviré", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30011, lessonId = 118, type = ChallengeType.FILL_BLANK, question = "De niño, todos los días ___ buen tiempo.", orderIndex = 5, grammaticalFocus = "es.imperfecto", acceptedAnswers = "hacía|hacia", ruleText = "'Todos los días' describes a repetition, so the imperfecto: hacía.\nHizo is the preterite and hará the future — both describe a single point, not every day of a season.") {
                option(id = 300149, text = "hacía", correct = true)
                option(id = 300150, text = "hizo", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300151, text = "hará", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 1091, lessonId = 119, type = ChallengeType.SELECT, question = "Which one means 'The weather was nice every day'?", audioSrc = "asset:///audio/es/hacia_buen_tiempo.ogg", orderIndex = 0, grammaticalFocus = "es.imperfecto", ruleText = "'Todos los días' describes a repetition, so the imperfecto: hacía buen tiempo.\nHizo is one finished afternoon and hará is a forecast, not a description of the whole summer.") {
                option(id = 10343, text = "Hacía buen tiempo todos los días", romaji = "asˈia buen tˈiempo tˈodhos los dˈias", correct = true, audioSrc = "asset:///audio/es/hacia_buen_tiempo.ogg")
                option(id = 10344, text = "Hizo buen tiempo todos los días", correct = false, errorTag = "WRONG_TENSE")
                option(id = 10345, text = "Hará buen tiempo todos los días", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 1092, lessonId = 119, type = ChallengeType.WORD_BANK, question = "Assemble: 'The weather was nice every day'", orderIndex = 1, grammaticalFocus = "es.imperfecto", ruleText = "hacer in the imperfecto is regular -er: yo hacía, tú hacías, él hacía, nosotros hacíamos, ellos hacían.\nHizo is the preterite and hará the future. Only hacía describes the weather day after day.") {
                option(id = 10346, text = "Hacía", correct = true)
                option(id = 10347, text = "buen", correct = true)
                option(id = 10348, text = "tiempo", correct = true)
                option(id = 10349, text = "todos", correct = true)
                option(id = 10350, text = "los", correct = true)
                option(id = 10351, text = "días", correct = true)
                option(id = 10352, text = "Hizo", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300009, text = "Hará", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 1093, lessonId = 119, type = ChallengeType.LISTEN, question = "Tap what you hear", audioSrc = "asset:///audio/es/hacia_buen_tiempo.ogg", orderIndex = 2, grammaticalFocus = "es.imperfecto", ruleText = "The imperfecto of hacer is hacía; Hizo and hará are the preterite and the future.\nAll three near-misses differ from the correct sentence by that one verb form — the rest of the words are identical.") {
                option(id = 10353, text = "Hacía buen tiempo todos los días", romaji = "asˈia buen tˈiempo tˈodhos los dˈias", correct = true)
                option(id = 10354, text = "Hizo buen tiempo todos los días", correct = false, errorTag = "WRONG_TENSE")
                option(id = 10355, text = "Hará buen tiempo todos los días", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 1094, romaji = "rrekˈuerdhos de infˈansia abhˈuela kwˈando era nˈiña bibhˈia en madhrˈid kon mis pˈadhres y ermˈanos nˈieto y asˈia buen tˈiempo abhˈuela asˈia buen tˈiempo tˈodhos los dˈias en berˈano jughˈabamos en el pˈarke ˈasta la nˈoche nˈieto sonˈabha marabhiyˈoso", lessonId = 119, type = ChallengeType.STORY, question = "📖 Recuerdos de Infancia\n\nAbuela: \"Cuando era niña, vivía en Madrid con mis padres y hermanos.\"\nNieto: \"¿Y hacía buen tiempo?\"\nAbuela: \"Hacía buen tiempo todos los días en verano. Jugábamos en el parque hasta la noche.\"\nNieto: \"¡Sonaba maravilloso!\"\n\n❓ Where did the grandmother live as a child?", audioSrc = "asset:///audio/es/cuando_era_nino.ogg", orderIndex = 3) {
                option(id = 10356, text = "In Madrid with her family", correct = true)
                option(id = 10357, text = "In Sevilla alone", correct = false)
                option(id = 10358, text = "In a train station", correct = false)
            }
            challenge(id = 30012, lessonId = 119, type = ChallengeType.CONJUGATE, question = "Which imperfect form of hacer goes with 'nosotros'?", orderIndex = 4, grammaticalFocus = "es.imperfecto", ruleText = "-er verbs take -ía / -ías / -ía / -íamos / -ían in the imperfecto.\nAfter 'nosotros' that is hacíamos. hacían is ellos/ellas, and hicimos/hacen belong to a different tense.") {
                option(id = 300152, text = "hacíamos", correct = true)
                option(id = 300153, text = "hacían", correct = false, errorTag = "WRONG_PERSON")
                option(id = 300154, text = "hicimos", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300155, text = "hacen", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 30013, lessonId = 119, type = ChallengeType.FILL_BLANK, question = "Los domingos ___ en el parque con mis amigos.", orderIndex = 5, grammaticalFocus = "es.imperfecto", acceptedAnswers = "jugábamos|jugabamos", ruleText = "A repeated Sunday habit is imperfecto: nosotros jugábamos.\nJugamos is the preterite ('they played once') and jugaba is the él/ella form — neither fits 'los domingos' with 'nosotros'.") {
                option(id = 300156, text = "jugábamos", correct = true)
                option(id = 300157, text = "jugamos", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300158, text = "jugaba", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 30014, lessonId = 119, type = ChallengeType.CONJUGATE, question = "Which preterite form of hablar fits 'Ellos ___ con ella ayer'?", orderIndex = 6, grammaticalFocus = "es.preterito.regular", ruleText = "3rd person plural preterite ends in -aron: hablaron.\nhablaban is the imperfecto and hablan the present — both describe an ongoing situation, not a finished conversation with 'ayer'.") {
                option(id = 300159, text = "hablaron", correct = true)
                option(id = 300160, text = "hablaban", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300161, text = "hablan", correct = false, errorTag = "WRONG_TENSE")
                option(id = 300162, text = "hablé", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 31000, lessonId = 119, type = ChallengeType.CONJUGATE, question = "Which imperfect form of trabajar goes with 'nosotros'?", orderIndex = 7, heldOut = true, grammaticalFocus = "es.imperfecto", ruleText = "-ar verbs take -aba / -abas / -aba / -ábamos / -aban in the imperfecto.\nAfter 'nosotros' that is trabajábamos. trabajaban is ellos/ellas, and trabajamos/trabajaron belong to a different tense.") {
                option(id = 310012, text = "trabajábamos", correct = true)
                option(id = 310013, text = "trabajaban", correct = false, errorTag = "WRONG_PERSON")
                option(id = 310014, text = "trabajamos", correct = false, errorTag = "WRONG_TENSE")
                option(id = 310015, text = "trabajaron", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 31001, lessonId = 119, type = ChallengeType.FILL_BLANK, question = "Cuando era pequeño, ___ en Barcelona.", orderIndex = 8, heldOut = true, grammaticalFocus = "es.imperfecto", acceptedAnswers = "vivía|vivia", ruleText = "A childhood that lasted is imperfecto: yo vivía.\nviví is the preterite (one completed move) and vivo is the present.") {
                option(id = 310016, text = "vivía", correct = true)
                option(id = 310017, text = "viví", correct = false, errorTag = "WRONG_TENSE")
                option(id = 310018, text = "vivo", correct = false, errorTag = "WRONG_TENSE")
            }
            // Lesson 1202: Future with ir + a + infinitive
            challenge(id = 110220, lessonId = 1202, type = ChallengeType.SELECT, question = "How do you say 'I am going to travel tomorrow'?", orderIndex = 0, grammaticalFocus = "es.present_person", ruleText = "Near future uses present of ir + a + infinitive: Voy a viajar mañana.\nFui is past and viajo is simple present.") {
                option(id = 8002101, text = "Voy a viajar mañana", correct = true)
                option(id = 8002102, text = "Fui a viajar mañana", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002103, text = "Vas a viajar mañana", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110221, lessonId = 1202, type = ChallengeType.WORD_BANK, question = "Assemble: 'We are going to eat paella'", orderIndex = 1, grammaticalFocus = "es.present_person", ruleText = "ir + a + infinitive for nosotros: Vamos a comer paella.\nvoy is yo and fueron is past.") {
                option(id = 8002104, text = "Vamos", correct = true)
                option(id = 8002105, text = "a", correct = true)
                option(id = 8002106, text = "comer", correct = true)
                option(id = 8002107, text = "paella", correct = true)
                option(id = 8002108, text = "Voy", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002109, text = "Fueron", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110222, lessonId = 1202, type = ChallengeType.FILL_BLANK, question = "Mañana tú ___ a estudiar español.", orderIndex = 2, grammaticalFocus = "es.present_person", acceptedAnswers = "vas", ruleText = "Present of ir for tú is vas: tú vas a estudiar.\nvoy is yo and va is él/ella.") {
                option(id = 8002110, text = "vas", correct = true)
                option(id = 8002111, text = "voy", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002112, text = "va", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110223, lessonId = 1202, type = ChallengeType.CONJUGATE, question = "Which present form of ir goes with 'ellos'?", orderIndex = 3, grammaticalFocus = "es.present_person", ruleText = "Present of ir: voy, vas, va, vamos, van.\nFor ellos it is van.") {
                option(id = 8002113, text = "van", correct = true)
                option(id = 8002114, text = "vamos", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002115, text = "va", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002116, text = "fueron", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110224, lessonId = 1202, type = ChallengeType.MATCH_PAIRS, question = "Match the future plans", orderIndex = 4) {
                option(id = 8002117, text = "Voy a salir", correct = true)
                option(id = 8002118, text = "I am going to go out", correct = true)
                option(id = 8002119, text = "Vas a leer", correct = true)
                option(id = 8002120, text = "You are going to read", correct = true)
                option(id = 8002121, text = "Vamos a volver", correct = true)
                option(id = 8002122, text = "We are going to return", correct = true)
            }
            challenge(id = 110225, lessonId = 1202, type = ChallengeType.FILL_BLANK, question = "Ella ___ a comprar un regalo hoy.", orderIndex = 5, grammaticalFocus = "es.present_person", acceptedAnswers = "va", ruleText = "Present of ir for ella is va: Ella va a comprar.\nvoy is yo and van is ellos.") {
                option(id = 8002123, text = "va", correct = true)
                option(id = 8002124, text = "voy", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002125, text = "van", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110226, lessonId = 1202, type = ChallengeType.CONJUGATE, question = "Which imperfect form of tener goes with 'yo'?", orderIndex = 6, heldOut = true, grammaticalFocus = "es.imperfecto", ruleText = "The imperfecto of tener for yo is tenía.\ntuve is preterite, tengo is present, and tenían is ellos.") {
                option(id = 8002126, text = "tenía", correct = true)
                option(id = 8002127, text = "tuve", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002128, text = "tengo", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002129, text = "tenían", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110227, lessonId = 1202, type = ChallengeType.FILL_BLANK, question = "Antes nosotros ___ un perro pequeño.", orderIndex = 7, heldOut = true, grammaticalFocus = "es.imperfecto", acceptedAnswers = "teníamos|teniamos", ruleText = "An ongoing possession in the past uses imperfecto: teníamos.\ntuvimos is preterite and tenemos is present.") {
                option(id = 8002130, text = "teníamos", correct = true)
                option(id = 8002131, text = "tuvimos", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002132, text = "tenemos", correct = false, errorTag = "WRONG_TENSE")
            }
            // Lesson 1203: Comparisons & Daily Routine
            challenge(id = 110230, lessonId = 1203, type = ChallengeType.SELECT, question = "Which one means 'This train is faster than the bus'?", orderIndex = 0) {
                option(id = 8002201, text = "Este tren es más rápido que el autobús", correct = true)
                option(id = 8002202, text = "Este tren es menos rápido que el autobús", correct = false)
                option(id = 8002203, text = "Este tren es tan rápido", correct = false)
            }
            challenge(id = 110231, lessonId = 1203, type = ChallengeType.WORD_BANK, question = "Assemble: 'Madrid is bigger than Sevilla'", orderIndex = 1, grammaticalFocus = "es.ser_estar", ruleText = "Comparisons of size use ser + más + adjective + que: Madrid es más grande que Sevilla.\nestá is location/state and son is plural.") {
                option(id = 8002204, text = "Madrid", correct = true)
                option(id = 8002205, text = "es", correct = true)
                option(id = 8002206, text = "más", correct = true)
                option(id = 8002207, text = "grande", correct = true)
                option(id = 8002208, text = "que", correct = true)
                option(id = 8002209, text = "Sevilla", correct = true)
                option(id = 8002210, text = "está", correct = false, errorTag = "WRONG_COPULA")
                option(id = 8002211, text = "son", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110232, lessonId = 1203, type = ChallengeType.FILL_BLANK, question = "Todos los días yo ___ levanto a las siete.", orderIndex = 2, grammaticalFocus = "es.reflexive.pronoun", acceptedAnswers = "me", ruleText = "Reflexive verbs match the subject: yo me levanto.\nte is tú and se is él/ella/ellos.") {
                option(id = 8002212, text = "me", correct = true)
                option(id = 8002213, text = "te", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002214, text = "se", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 110233, lessonId = 1203, type = ChallengeType.CONJUGATE, question = "Which form of ducharse fits 'Tú te ___ cada mañana'?", orderIndex = 3, grammaticalFocus = "es.reflexive.pronoun", ruleText = "For tú, use te + verb ending in -as: te duchas.\nducho is yo, ducha is él/ella, and ducharse is the infinitive.") {
                option(id = 8002215, text = "duchas", correct = true)
                option(id = 8002216, text = "ducho", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002217, text = "ducha", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002218, text = "ducharse", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 110234, lessonId = 1203, type = ChallengeType.MATCH_PAIRS, question = "Match the comparisons and routines", orderIndex = 4) {
                option(id = 8002219, text = "Más que", correct = true)
                option(id = 8002220, text = "More than", correct = true)
                option(id = 8002221, text = "Menos que", correct = true)
                option(id = 8002222, text = "Less than", correct = true)
                option(id = 8002223, text = "Mejor", correct = true)
                option(id = 8002224, text = "Better", correct = true)
                option(id = 8002225, text = "Peor", correct = true)
                option(id = 8002226, text = "Worse", correct = true)
            }
            challenge(id = 110235, lessonId = 1203, type = ChallengeType.STORY, question = "📖 La Rutina de Sofía\n\nSofía: \"Me levanto a las siete todos los días. El café de casa es mejor que el del trabajo, así que desayuno antes de salir.\"\n\n❓ Why does Sofía have breakfast at home?", orderIndex = 5) {
                option(id = 8002227, text = "Her coffee at home is better than at work", correct = true)
                option(id = 8002228, text = "She wakes up at noon", correct = false)
                option(id = 8002229, text = "She works from home", correct = false)
            }
            challenge(id = 110236, lessonId = 1203, type = ChallengeType.CONJUGATE, question = "Which imperfect form of ser goes with 'nosotros'?", orderIndex = 6, heldOut = true, grammaticalFocus = "es.imperfecto", ruleText = "The imperfecto of ser is irregular: era, eras, era, éramos, eran.\nFor nosotros it is éramos. eran is ellos, fuimos is preterite, and somos is present.") {
                option(id = 8002230, text = "éramos", correct = true)
                option(id = 8002231, text = "eran", correct = false, errorTag = "WRONG_PERSON")
                option(id = 8002232, text = "fuimos", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002233, text = "somos", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 110237, lessonId = 1203, type = ChallengeType.FILL_BLANK, question = "Cuando ___ estudiantes, estudiábamos en la biblioteca.", orderIndex = 7, heldOut = true, grammaticalFocus = "es.imperfecto", acceptedAnswers = "éramos|eramos", ruleText = "Ongoing past description uses imperfecto of ser: éramos.\nfuimos is preterite and somos is present.") {
                option(id = 8002234, text = "éramos", correct = true)
                option(id = 8002235, text = "fuimos", correct = false, errorTag = "WRONG_TENSE")
                option(id = 8002236, text = "somos", correct = false, errorTag = "WRONG_TENSE")
            }
        },
    )
}
