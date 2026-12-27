package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.models.ChallengeType

/**
 * Spanish B2 extension (400 additional lemmas plus 4 graded passages), units 52-53.
 * Examples are attributed Tatoeba rows in docs/curriculum-scope/spanish-examples.tsv.
 */
object SpanishB2ExtensionVocabData {
    val spanishB2ExtensionUnits: List<UnitPayload> = listOf(
        unit(id = 54, courseId = 1, title = "Unit 21: Spanish B2 Vocabulary III", description = "Society, science, negotiation and learning at B2 level", orderIndex = 20) {
            lesson(id = 12500, title = "Vocabulary: ahí - asunto", orderIndex = 0)
            lesson(id = 12501, title = "Vocabulary: vacación - ley", orderIndex = 1)
            lesson(id = 12502, title = "Vocabulary: frente - uso", orderIndex = 2)
            lesson(id = 12503, title = "Vocabulary: alma - atrás", orderIndex = 3)
            lesson(id = 12504, title = "Vocabulary: convertir - frecuencia", orderIndex = 4)
            lesson(id = 12505, title = "Vocabulary: matemática - seguridad", orderIndex = 5)
            lesson(id = 12506, title = "Vocabulary: humor - belleza", orderIndex = 6)
            lesson(id = 12507, title = "Vocabulary: coma - requerir", orderIndex = 7)
            lesson(id = 12508, title = "Vocabulary: sonido - botón", orderIndex = 8)
            lesson(id = 12509, title = "Vocabulary: cárcel - fantasma", orderIndex = 9)
            lesson(id = 12510, title = "Vocabulary: matrimonio - tesis", orderIndex = 10)
            lesson(id = 12511, title = "Vocabulary: inteligencia - conejo", orderIndex = 11)
            lesson(id = 12512, title = "Vocabulary: araña - apartamento", orderIndex = 12)
            lesson(id = 12513, title = "Vocabulary: gallina - cargo", orderIndex = 13)
            lesson(id = 12514, title = "Vocabulary: hábito - víctima", orderIndex = 14)
            lesson(id = 12515, title = "Vocabulary: victoria - ejército", orderIndex = 15)
            lesson(id = 12516, title = "Vocabulary: batalla - voluntad", orderIndex = 16)
            lesson(id = 12517, title = "Vocabulary: lentamente - corte", orderIndex = 17)
            lesson(id = 12518, title = "Vocabulary: recién - violencia", orderIndex = 18)
            lesson(id = 12519, title = "Vocabulary: enfadar - granja", orderIndex = 19)
            lesson(id = 12520, title = "Vocabulary: instante - crédito", orderIndex = 20)
            lesson(id = 12521, title = "Vocabulary: emplear - muerto", orderIndex = 21)
            lesson(id = 12522, title = "Vocabulary: uña - genio", orderIndex = 22)
            lesson(id = 12523, title = "Vocabulary: construcción - ministro", orderIndex = 23)
            lesson(id = 12524, title = "Vocabulary: pistola - autoridad", orderIndex = 24)
            lesson(id = 12525, title = "Reading: El voluntariado y la comunidad", orderIndex = 25)
            challenge(id = 581000000, lessonId = 12500, type = ChallengeType.INTRO, question = "there", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("ahí"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ahí")) {
                option(id = 1450000000, text = "ahí", correct = true, audioSrc = "asset:///audio/es/vocab_ahii.ogg")
            }
            challenge(id = 581000001, lessonId = 12500, type = ChallengeType.INTRO, question = "really", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("realmente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("realmente")) {
                option(id = 1450000001, text = "realmente", correct = true, audioSrc = "asset:///audio/es/vocab_realmente.ogg")
            }
            challenge(id = 581000002, lessonId = 12500, type = ChallengeType.INTRO, question = "accident", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("accidente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("accidente")) {
                option(id = 1450000002, text = "accidente", correct = true, audioSrc = "asset:///audio/es/vocab_accidente.ogg")
            }
            challenge(id = 581000003, lessonId = 12500, type = ChallengeType.INTRO, question = "death", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("muerte"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("muerte")) {
                option(id = 1450000003, text = "muerte", correct = true, audioSrc = "asset:///audio/es/vocab_muerte.ogg")
            }
            challenge(id = 581000004, lessonId = 12500, type = ChallengeType.INTRO, question = "half", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("medio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("medio")) {
                option(id = 1450000004, text = "medio", correct = true, audioSrc = "asset:///audio/es/vocab_medio.ogg")
            }
            challenge(id = 581000005, lessonId = 12500, type = ChallengeType.INTRO, question = "case", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("caso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("caso")) {
                option(id = 1450000005, text = "caso", correct = true, audioSrc = "asset:///audio/es/vocab_caso.ogg")
            }
            challenge(id = 581000006, lessonId = 12500, type = ChallengeType.INTRO, question = "never", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("jamás"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("jamás")) {
                option(id = 1450000006, text = "jamás", correct = true, audioSrc = "asset:///audio/es/vocab_jamaas.ogg")
            }
            challenge(id = 581000007, lessonId = 12500, type = ChallengeType.INTRO, question = "matter", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("asunto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("asunto")) {
                option(id = 1450000007, text = "asunto", correct = true, audioSrc = "asset:///audio/es/vocab_asunto.ogg")
            }
            challenge(id = 581000008, lessonId = 12500, type = ChallengeType.SELECT, question = "Which word means 'there'?", orderIndex = 8) {
                option(id = 1450000008, text = "accidente", correct = false, audioSrc = "asset:///audio/es/vocab_accidente.ogg")
                option(id = 1450000009, text = "ahí", correct = true, audioSrc = "asset:///audio/es/vocab_ahii.ogg")
                option(id = 1450000010, text = "realmente", correct = false, audioSrc = "asset:///audio/es/vocab_realmente.ogg")
            }
            challenge(id = 581000009, lessonId = 12500, type = ChallengeType.SELECT, question = "Which word means 'really'?", orderIndex = 9) {
                option(id = 1450000011, text = "accidente", correct = false, audioSrc = "asset:///audio/es/vocab_accidente.ogg")
                option(id = 1450000012, text = "ahí", correct = false, audioSrc = "asset:///audio/es/vocab_ahii.ogg")
                option(id = 1450000013, text = "realmente", correct = true, audioSrc = "asset:///audio/es/vocab_realmente.ogg")
            }
            challenge(id = 581000010, lessonId = 12500, type = ChallengeType.SELECT, question = "Which word means 'accident'?", orderIndex = 10) {
                option(id = 1450000014, text = "accidente", correct = true, audioSrc = "asset:///audio/es/vocab_accidente.ogg")
                option(id = 1450000015, text = "ahí", correct = false, audioSrc = "asset:///audio/es/vocab_ahii.ogg")
                option(id = 1450000016, text = "realmente", correct = false, audioSrc = "asset:///audio/es/vocab_realmente.ogg")
            }
            challenge(id = 581000011, lessonId = 12500, type = ChallengeType.SELECT, question = "Which word means 'death'?", orderIndex = 11) {
                option(id = 1450000017, text = "ahí", correct = false, audioSrc = "asset:///audio/es/vocab_ahii.ogg")
                option(id = 1450000018, text = "muerte", correct = true, audioSrc = "asset:///audio/es/vocab_muerte.ogg")
                option(id = 1450000019, text = "realmente", correct = false, audioSrc = "asset:///audio/es/vocab_realmente.ogg")
            }
            challenge(id = 581000012, lessonId = 12500, type = ChallengeType.SELECT, question = "Which word means 'half'?", orderIndex = 12) {
                option(id = 1450000020, text = "ahí", correct = false, audioSrc = "asset:///audio/es/vocab_ahii.ogg")
                option(id = 1450000021, text = "medio", correct = true, audioSrc = "asset:///audio/es/vocab_medio.ogg")
                option(id = 1450000022, text = "realmente", correct = false, audioSrc = "asset:///audio/es/vocab_realmente.ogg")
            }
            challenge(id = 581000013, lessonId = 12500, type = ChallengeType.SELECT, question = "Which word means 'case'?", orderIndex = 13) {
                option(id = 1450000023, text = "ahí", correct = false, audioSrc = "asset:///audio/es/vocab_ahii.ogg")
                option(id = 1450000024, text = "caso", correct = true, audioSrc = "asset:///audio/es/vocab_caso.ogg")
                option(id = 1450000025, text = "realmente", correct = false, audioSrc = "asset:///audio/es/vocab_realmente.ogg")
            }
            challenge(id = 581000014, lessonId = 12500, type = ChallengeType.SELECT, question = "Which word means 'never'?", orderIndex = 14) {
                option(id = 1450000026, text = "ahí", correct = false, audioSrc = "asset:///audio/es/vocab_ahii.ogg")
                option(id = 1450000027, text = "jamás", correct = true, audioSrc = "asset:///audio/es/vocab_jamaas.ogg")
                option(id = 1450000028, text = "realmente", correct = false, audioSrc = "asset:///audio/es/vocab_realmente.ogg")
            }
            challenge(id = 581000015, lessonId = 12500, type = ChallengeType.SELECT, question = "Which word means 'matter'?", orderIndex = 15) {
                option(id = 1450000029, text = "ahí", correct = false, audioSrc = "asset:///audio/es/vocab_ahii.ogg")
                option(id = 1450000030, text = "asunto", correct = true, audioSrc = "asset:///audio/es/vocab_asunto.ogg")
                option(id = 1450000031, text = "realmente", correct = false, audioSrc = "asset:///audio/es/vocab_realmente.ogg")
            }
            challenge(id = 581000016, lessonId = 12501, type = ChallengeType.INTRO, question = "vacation", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("vacación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vacación")) {
                option(id = 1450000032, text = "vacación", correct = true, audioSrc = "asset:///audio/es/vocab_vacacioon.ogg")
            }
            challenge(id = 581000017, lessonId = 12501, type = ChallengeType.INTRO, question = "then", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("allá"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("allá")) {
                option(id = 1450000033, text = "allá", correct = true, audioSrc = "asset:///audio/es/vocab_allaa.ogg")
            }
            challenge(id = 581000018, lessonId = 12501, type = ChallengeType.INTRO, question = "Esperanto", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("esperanto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("esperanto")) {
                option(id = 1450000034, text = "esperanto", correct = true, audioSrc = "asset:///audio/es/vocab_esperanto.ogg")
            }
            challenge(id = 581000019, lessonId = 12501, type = ChallengeType.INTRO, question = "odium", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("odio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("odio")) {
                option(id = 1450000035, text = "odio", correct = true, audioSrc = "asset:///audio/es/vocab_odio.ogg")
            }
            challenge(id = 581000020, lessonId = 12501, type = ChallengeType.INTRO, question = "to marry", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("casar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("casar")) {
                option(id = 1450000036, text = "casar", correct = true, audioSrc = "asset:///audio/es/vocab_casar.ogg")
            }
            challenge(id = 581000021, lessonId = 12501, type = ChallengeType.INTRO, question = "tennis", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("tenis"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tenis")) {
                option(id = 1450000037, text = "tenis", correct = true, audioSrc = "asset:///audio/es/vocab_tenis.ogg")
            }
            challenge(id = 581000022, lessonId = 12501, type = ChallengeType.INTRO, question = "doctor", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("doctor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("doctor")) {
                option(id = 1450000038, text = "doctor", correct = true, audioSrc = "asset:///audio/es/vocab_doctor.ogg")
            }
            challenge(id = 581000023, lessonId = 12501, type = ChallengeType.INTRO, question = "law", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("ley"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ley")) {
                option(id = 1450000039, text = "ley", correct = true, audioSrc = "asset:///audio/es/vocab_ley.ogg")
            }
            challenge(id = 581000024, lessonId = 12501, type = ChallengeType.SELECT, question = "Which word means 'vacation'?", orderIndex = 8) {
                option(id = 1450000040, text = "allá", correct = false, audioSrc = "asset:///audio/es/vocab_allaa.ogg")
                option(id = 1450000041, text = "esperanto", correct = false, audioSrc = "asset:///audio/es/vocab_esperanto.ogg")
                option(id = 1450000042, text = "vacación", correct = true, audioSrc = "asset:///audio/es/vocab_vacacioon.ogg")
            }
            challenge(id = 581000025, lessonId = 12501, type = ChallengeType.SELECT, question = "Which word means 'then'?", orderIndex = 9) {
                option(id = 1450000043, text = "allá", correct = true, audioSrc = "asset:///audio/es/vocab_allaa.ogg")
                option(id = 1450000044, text = "esperanto", correct = false, audioSrc = "asset:///audio/es/vocab_esperanto.ogg")
                option(id = 1450000045, text = "vacación", correct = false, audioSrc = "asset:///audio/es/vocab_vacacioon.ogg")
            }
            challenge(id = 581000026, lessonId = 12501, type = ChallengeType.SELECT, question = "Which noun names the constructed international auxiliary language created by Zamenhof?", orderIndex = 10) {
                option(id = 1450000046, text = "allá", correct = false, audioSrc = "asset:///audio/es/vocab_allaa.ogg")
                option(id = 1450000047, text = "esperanto", correct = true, audioSrc = "asset:///audio/es/vocab_esperanto.ogg")
                option(id = 1450000048, text = "vacación", correct = false, audioSrc = "asset:///audio/es/vocab_vacacioon.ogg")
            }
            challenge(id = 581000027, lessonId = 12501, type = ChallengeType.SELECT, question = "Which word means 'odium'?", orderIndex = 11) {
                option(id = 1450000049, text = "allá", correct = false, audioSrc = "asset:///audio/es/vocab_allaa.ogg")
                option(id = 1450000050, text = "odio", correct = true, audioSrc = "asset:///audio/es/vocab_odio.ogg")
                option(id = 1450000051, text = "vacación", correct = false, audioSrc = "asset:///audio/es/vocab_vacacioon.ogg")
            }
            challenge(id = 581000028, lessonId = 12501, type = ChallengeType.SELECT, question = "Which word means 'to marry'?", orderIndex = 12) {
                option(id = 1450000052, text = "allá", correct = false, audioSrc = "asset:///audio/es/vocab_allaa.ogg")
                option(id = 1450000053, text = "casar", correct = true, audioSrc = "asset:///audio/es/vocab_casar.ogg")
                option(id = 1450000054, text = "vacación", correct = false, audioSrc = "asset:///audio/es/vocab_vacacioon.ogg")
            }
            challenge(id = 581000029, lessonId = 12501, type = ChallengeType.SELECT, question = "Which word means 'tennis'?", orderIndex = 13) {
                option(id = 1450000055, text = "allá", correct = false, audioSrc = "asset:///audio/es/vocab_allaa.ogg")
                option(id = 1450000056, text = "tenis", correct = true, audioSrc = "asset:///audio/es/vocab_tenis.ogg")
                option(id = 1450000057, text = "vacación", correct = false, audioSrc = "asset:///audio/es/vocab_vacacioon.ogg")
            }
            challenge(id = 581000030, lessonId = 12501, type = ChallengeType.SELECT, question = "Which noun names a qualified medical practitioner who treats patients?", orderIndex = 14) {
                option(id = 1450000058, text = "allá", correct = false, audioSrc = "asset:///audio/es/vocab_allaa.ogg")
                option(id = 1450000059, text = "doctor", correct = true, audioSrc = "asset:///audio/es/vocab_doctor.ogg")
                option(id = 1450000060, text = "vacación", correct = false, audioSrc = "asset:///audio/es/vocab_vacacioon.ogg")
            }
            challenge(id = 581000031, lessonId = 12501, type = ChallengeType.SELECT, question = "Which word means 'law'?", orderIndex = 15) {
                option(id = 1450000061, text = "allá", correct = false, audioSrc = "asset:///audio/es/vocab_allaa.ogg")
                option(id = 1450000062, text = "ley", correct = true, audioSrc = "asset:///audio/es/vocab_ley.ogg")
                option(id = 1450000063, text = "vacación", correct = false, audioSrc = "asset:///audio/es/vocab_vacacioon.ogg")
            }
            challenge(id = 581000032, lessonId = 12502, type = ChallengeType.INTRO, question = "forehead", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("frente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("frente")) {
                option(id = 1450000064, text = "frente", correct = true, audioSrc = "asset:///audio/es/vocab_frente.ogg")
            }
            challenge(id = 581000033, lessonId = 12502, type = ChallengeType.INTRO, question = "to happen", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("suceder"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("suceder")) {
                option(id = 1450000065, text = "suceder", correct = true, audioSrc = "asset:///audio/es/vocab_suceder.ogg")
            }
            challenge(id = 581000034, lessonId = 12502, type = ChallengeType.INTRO, question = "to abandon", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("abandonar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("abandonar")) {
                option(id = 1450000066, text = "abandonar", correct = true, audioSrc = "asset:///audio/es/vocab_abandonar.ogg")
            }
            challenge(id = 581000035, lessonId = 12502, type = ChallengeType.INTRO, question = "to respect", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("respetar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("respetar")) {
                option(id = 1450000067, text = "respetar", correct = true, audioSrc = "asset:///audio/es/vocab_respetar.ogg")
            }
            challenge(id = 581000036, lessonId = 12502, type = ChallengeType.INTRO, question = "piano", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("piano"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("piano")) {
                option(id = 1450000068, text = "piano", correct = true, audioSrc = "asset:///audio/es/vocab_piano.ogg")
            }
            challenge(id = 581000037, lessonId = 12502, type = ChallengeType.INTRO, question = "to reach", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("alcanzar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alcanzar")) {
                option(id = 1450000069, text = "alcanzar", correct = true, audioSrc = "asset:///audio/es/vocab_alcanzar.ogg")
            }
            challenge(id = 581000038, lessonId = 12502, type = ChallengeType.INTRO, question = "totally", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("totalmente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("totalmente")) {
                option(id = 1450000070, text = "totalmente", correct = true, audioSrc = "asset:///audio/es/vocab_totalmente.ogg")
            }
            challenge(id = 581000039, lessonId = 12502, type = ChallengeType.INTRO, question = "use", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("uso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("uso")) {
                option(id = 1450000071, text = "uso", correct = true, audioSrc = "asset:///audio/es/vocab_uso.ogg")
            }
            challenge(id = 581000040, lessonId = 12502, type = ChallengeType.SELECT, question = "Which word means 'forehead'?", orderIndex = 8) {
                option(id = 1450000072, text = "abandonar", correct = false, audioSrc = "asset:///audio/es/vocab_abandonar.ogg")
                option(id = 1450000073, text = "frente", correct = true, audioSrc = "asset:///audio/es/vocab_frente.ogg")
                option(id = 1450000074, text = "suceder", correct = false, audioSrc = "asset:///audio/es/vocab_suceder.ogg")
            }
            challenge(id = 581000041, lessonId = 12502, type = ChallengeType.SELECT, question = "Which word means 'to happen'?", orderIndex = 9) {
                option(id = 1450000075, text = "abandonar", correct = false, audioSrc = "asset:///audio/es/vocab_abandonar.ogg")
                option(id = 1450000076, text = "frente", correct = false, audioSrc = "asset:///audio/es/vocab_frente.ogg")
                option(id = 1450000077, text = "suceder", correct = true, audioSrc = "asset:///audio/es/vocab_suceder.ogg")
            }
            challenge(id = 581000042, lessonId = 12502, type = ChallengeType.SELECT, question = "Which word means 'to abandon'?", orderIndex = 10) {
                option(id = 1450000078, text = "abandonar", correct = true, audioSrc = "asset:///audio/es/vocab_abandonar.ogg")
                option(id = 1450000079, text = "frente", correct = false, audioSrc = "asset:///audio/es/vocab_frente.ogg")
                option(id = 1450000080, text = "suceder", correct = false, audioSrc = "asset:///audio/es/vocab_suceder.ogg")
            }
            challenge(id = 581000043, lessonId = 12502, type = ChallengeType.SELECT, question = "Which word means 'to respect'?", orderIndex = 11) {
                option(id = 1450000081, text = "frente", correct = false, audioSrc = "asset:///audio/es/vocab_frente.ogg")
                option(id = 1450000082, text = "respetar", correct = true, audioSrc = "asset:///audio/es/vocab_respetar.ogg")
                option(id = 1450000083, text = "suceder", correct = false, audioSrc = "asset:///audio/es/vocab_suceder.ogg")
            }
            challenge(id = 581000044, lessonId = 12502, type = ChallengeType.SELECT, question = "Which noun names a large keyboard instrument with hammers striking strings?", orderIndex = 12) {
                option(id = 1450000084, text = "frente", correct = false, audioSrc = "asset:///audio/es/vocab_frente.ogg")
                option(id = 1450000085, text = "piano", correct = true, audioSrc = "asset:///audio/es/vocab_piano.ogg")
                option(id = 1450000086, text = "suceder", correct = false, audioSrc = "asset:///audio/es/vocab_suceder.ogg")
            }
            challenge(id = 581000045, lessonId = 12502, type = ChallengeType.SELECT, question = "Which word means 'to reach'?", orderIndex = 13) {
                option(id = 1450000087, text = "alcanzar", correct = true, audioSrc = "asset:///audio/es/vocab_alcanzar.ogg")
                option(id = 1450000088, text = "frente", correct = false, audioSrc = "asset:///audio/es/vocab_frente.ogg")
                option(id = 1450000089, text = "suceder", correct = false, audioSrc = "asset:///audio/es/vocab_suceder.ogg")
            }
            challenge(id = 581000046, lessonId = 12502, type = ChallengeType.SELECT, question = "Which word means 'totally'?", orderIndex = 14) {
                option(id = 1450000090, text = "frente", correct = false, audioSrc = "asset:///audio/es/vocab_frente.ogg")
                option(id = 1450000091, text = "suceder", correct = false, audioSrc = "asset:///audio/es/vocab_suceder.ogg")
                option(id = 1450000092, text = "totalmente", correct = true, audioSrc = "asset:///audio/es/vocab_totalmente.ogg")
            }
            challenge(id = 581000047, lessonId = 12502, type = ChallengeType.SELECT, question = "Which word means 'use'?", orderIndex = 15) {
                option(id = 1450000093, text = "frente", correct = false, audioSrc = "asset:///audio/es/vocab_frente.ogg")
                option(id = 1450000094, text = "suceder", correct = false, audioSrc = "asset:///audio/es/vocab_suceder.ogg")
                option(id = 1450000095, text = "uso", correct = true, audioSrc = "asset:///audio/es/vocab_uso.ogg")
            }
            challenge(id = 581000048, lessonId = 12503, type = ChallengeType.INTRO, question = "soul", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("alma"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alma")) {
                option(id = 1450000096, text = "alma", correct = true, audioSrc = "asset:///audio/es/vocab_alma.ogg")
            }
            challenge(id = 581000049, lessonId = 12503, type = ChallengeType.INTRO, question = "lawyer", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("abogado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("abogado")) {
                option(id = 1450000097, text = "abogado", correct = true, audioSrc = "asset:///audio/es/vocab_abogado.ogg")
            }
            challenge(id = 581000050, lessonId = 12503, type = ChallengeType.INTRO, question = "silence", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("silencio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("silencio")) {
                option(id = 1450000098, text = "silencio", correct = true, audioSrc = "asset:///audio/es/vocab_silencio.ogg")
            }
            challenge(id = 581000051, lessonId = 12503, type = ChallengeType.INTRO, question = "to put in", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("meter"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("meter")) {
                option(id = 1450000099, text = "meter", correct = true, audioSrc = "asset:///audio/es/vocab_meter.ogg")
            }
            challenge(id = 581000052, lessonId = 12503, type = ChallengeType.INTRO, question = "weapon", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("arma"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("arma")) {
                option(id = 1450000100, text = "arma", correct = true, audioSrc = "asset:///audio/es/vocab_arma.ogg")
            }
            challenge(id = 581000053, lessonId = 12503, type = ChallengeType.INTRO, question = "intention", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("intención"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("intención")) {
                option(id = 1450000101, text = "intención", correct = true, audioSrc = "asset:///audio/es/vocab_intencioon.ogg")
            }
            challenge(id = 581000054, lessonId = 12503, type = ChallengeType.INTRO, question = "to smell", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("oler"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("oler")) {
                option(id = 1450000102, text = "oler", correct = true, audioSrc = "asset:///audio/es/vocab_oler.ogg")
            }
            challenge(id = 581000055, lessonId = 12503, type = ChallengeType.INTRO, question = "behind", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("atrás"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("atrás")) {
                option(id = 1450000103, text = "atrás", correct = true, audioSrc = "asset:///audio/es/vocab_atraas.ogg")
            }
            challenge(id = 581000056, lessonId = 12503, type = ChallengeType.SELECT, question = "Which word means 'soul'?", orderIndex = 8) {
                option(id = 1450000104, text = "abogado", correct = false, audioSrc = "asset:///audio/es/vocab_abogado.ogg")
                option(id = 1450000105, text = "alma", correct = true, audioSrc = "asset:///audio/es/vocab_alma.ogg")
                option(id = 1450000106, text = "silencio", correct = false, audioSrc = "asset:///audio/es/vocab_silencio.ogg")
            }
            challenge(id = 581000057, lessonId = 12503, type = ChallengeType.SELECT, question = "Which word means 'lawyer'?", orderIndex = 9) {
                option(id = 1450000107, text = "abogado", correct = true, audioSrc = "asset:///audio/es/vocab_abogado.ogg")
                option(id = 1450000108, text = "alma", correct = false, audioSrc = "asset:///audio/es/vocab_alma.ogg")
                option(id = 1450000109, text = "silencio", correct = false, audioSrc = "asset:///audio/es/vocab_silencio.ogg")
            }
            challenge(id = 581000058, lessonId = 12503, type = ChallengeType.SELECT, question = "Which word means 'silence'?", orderIndex = 10) {
                option(id = 1450000110, text = "abogado", correct = false, audioSrc = "asset:///audio/es/vocab_abogado.ogg")
                option(id = 1450000111, text = "alma", correct = false, audioSrc = "asset:///audio/es/vocab_alma.ogg")
                option(id = 1450000112, text = "silencio", correct = true, audioSrc = "asset:///audio/es/vocab_silencio.ogg")
            }
            challenge(id = 581000059, lessonId = 12503, type = ChallengeType.SELECT, question = "Which word means 'to put in'?", orderIndex = 11) {
                option(id = 1450000113, text = "abogado", correct = false, audioSrc = "asset:///audio/es/vocab_abogado.ogg")
                option(id = 1450000114, text = "alma", correct = false, audioSrc = "asset:///audio/es/vocab_alma.ogg")
                option(id = 1450000115, text = "meter", correct = true, audioSrc = "asset:///audio/es/vocab_meter.ogg")
            }
            challenge(id = 581000060, lessonId = 12503, type = ChallengeType.SELECT, question = "Which word means 'weapon'?", orderIndex = 12) {
                option(id = 1450000116, text = "abogado", correct = false, audioSrc = "asset:///audio/es/vocab_abogado.ogg")
                option(id = 1450000117, text = "alma", correct = false, audioSrc = "asset:///audio/es/vocab_alma.ogg")
                option(id = 1450000118, text = "arma", correct = true, audioSrc = "asset:///audio/es/vocab_arma.ogg")
            }
            challenge(id = 581000061, lessonId = 12503, type = ChallengeType.SELECT, question = "Which word means 'intention'?", orderIndex = 13) {
                option(id = 1450000119, text = "abogado", correct = false, audioSrc = "asset:///audio/es/vocab_abogado.ogg")
                option(id = 1450000120, text = "alma", correct = false, audioSrc = "asset:///audio/es/vocab_alma.ogg")
                option(id = 1450000121, text = "intención", correct = true, audioSrc = "asset:///audio/es/vocab_intencioon.ogg")
            }
            challenge(id = 581000062, lessonId = 12503, type = ChallengeType.SELECT, question = "Which word means 'to smell'?", orderIndex = 14) {
                option(id = 1450000122, text = "abogado", correct = false, audioSrc = "asset:///audio/es/vocab_abogado.ogg")
                option(id = 1450000123, text = "alma", correct = false, audioSrc = "asset:///audio/es/vocab_alma.ogg")
                option(id = 1450000124, text = "oler", correct = true, audioSrc = "asset:///audio/es/vocab_oler.ogg")
            }
            challenge(id = 581000063, lessonId = 12503, type = ChallengeType.SELECT, question = "Which word means 'behind'?", orderIndex = 15) {
                option(id = 1450000125, text = "abogado", correct = false, audioSrc = "asset:///audio/es/vocab_abogado.ogg")
                option(id = 1450000126, text = "alma", correct = false, audioSrc = "asset:///audio/es/vocab_alma.ogg")
                option(id = 1450000127, text = "atrás", correct = true, audioSrc = "asset:///audio/es/vocab_atraas.ogg")
            }
            challenge(id = 581000064, lessonId = 12504, type = ChallengeType.INTRO, question = "to turn into", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("convertir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("convertir")) {
                option(id = 1450000128, text = "convertir", correct = true, audioSrc = "asset:///audio/es/vocab_convertir.ogg")
            }
            challenge(id = 581000065, lessonId = 12504, type = ChallengeType.INTRO, question = "to act", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("actuar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("actuar")) {
                option(id = 1450000129, text = "actuar", correct = true, audioSrc = "asset:///audio/es/vocab_actuar.ogg")
            }
            challenge(id = 581000066, lessonId = 12504, type = ChallengeType.INTRO, question = "to jump", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("saltar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("saltar")) {
                option(id = 1450000130, text = "saltar", correct = true, audioSrc = "asset:///audio/es/vocab_saltar.ogg")
            }
            challenge(id = 581000067, lessonId = 12504, type = ChallengeType.INTRO, question = "sufficiently", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("suficientemente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("suficientemente")) {
                option(id = 1450000131, text = "suficientemente", correct = true, audioSrc = "asset:///audio/es/vocab_suficientemente.ogg")
            }
            challenge(id = 581000068, lessonId = 12504, type = ChallengeType.INTRO, question = "respect", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("respecto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("respecto")) {
                option(id = 1450000132, text = "respecto", correct = true, audioSrc = "asset:///audio/es/vocab_respecto.ogg")
            }
            challenge(id = 581000069, lessonId = 12504, type = ChallengeType.INTRO, question = "to make ill", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("enfermar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("enfermar")) {
                option(id = 1450000133, text = "enfermar", correct = true, audioSrc = "asset:///audio/es/vocab_enfermar.ogg")
            }
            challenge(id = 581000070, lessonId = 12504, type = ChallengeType.INTRO, question = "objective", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("objetivo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("objetivo")) {
                option(id = 1450000134, text = "objetivo", correct = true, audioSrc = "asset:///audio/es/vocab_objetivo.ogg")
            }
            challenge(id = 581000071, lessonId = 12504, type = ChallengeType.INTRO, question = "frequency", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("frecuencia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("frecuencia")) {
                option(id = 1450000135, text = "frecuencia", correct = true, audioSrc = "asset:///audio/es/vocab_frecuencia.ogg")
            }
            challenge(id = 581000072, lessonId = 12504, type = ChallengeType.SELECT, question = "Which word means 'to turn into'?", orderIndex = 8) {
                option(id = 1450000136, text = "actuar", correct = false, audioSrc = "asset:///audio/es/vocab_actuar.ogg")
                option(id = 1450000137, text = "convertir", correct = true, audioSrc = "asset:///audio/es/vocab_convertir.ogg")
                option(id = 1450000138, text = "saltar", correct = false, audioSrc = "asset:///audio/es/vocab_saltar.ogg")
            }
            challenge(id = 581000073, lessonId = 12504, type = ChallengeType.SELECT, question = "Which word means 'to act'?", orderIndex = 9) {
                option(id = 1450000139, text = "actuar", correct = true, audioSrc = "asset:///audio/es/vocab_actuar.ogg")
                option(id = 1450000140, text = "convertir", correct = false, audioSrc = "asset:///audio/es/vocab_convertir.ogg")
                option(id = 1450000141, text = "saltar", correct = false, audioSrc = "asset:///audio/es/vocab_saltar.ogg")
            }
            challenge(id = 581000074, lessonId = 12504, type = ChallengeType.SELECT, question = "Which word means 'to jump'?", orderIndex = 10) {
                option(id = 1450000142, text = "actuar", correct = false, audioSrc = "asset:///audio/es/vocab_actuar.ogg")
                option(id = 1450000143, text = "convertir", correct = false, audioSrc = "asset:///audio/es/vocab_convertir.ogg")
                option(id = 1450000144, text = "saltar", correct = true, audioSrc = "asset:///audio/es/vocab_saltar.ogg")
            }
            challenge(id = 581000075, lessonId = 12504, type = ChallengeType.SELECT, question = "Which word means 'sufficiently'?", orderIndex = 11) {
                option(id = 1450000145, text = "actuar", correct = false, audioSrc = "asset:///audio/es/vocab_actuar.ogg")
                option(id = 1450000146, text = "convertir", correct = false, audioSrc = "asset:///audio/es/vocab_convertir.ogg")
                option(id = 1450000147, text = "suficientemente", correct = true, audioSrc = "asset:///audio/es/vocab_suficientemente.ogg")
            }
            challenge(id = 581000076, lessonId = 12504, type = ChallengeType.SELECT, question = "Which word means 'respect'?", orderIndex = 12) {
                option(id = 1450000148, text = "actuar", correct = false, audioSrc = "asset:///audio/es/vocab_actuar.ogg")
                option(id = 1450000149, text = "convertir", correct = false, audioSrc = "asset:///audio/es/vocab_convertir.ogg")
                option(id = 1450000150, text = "respecto", correct = true, audioSrc = "asset:///audio/es/vocab_respecto.ogg")
            }
            challenge(id = 581000077, lessonId = 12504, type = ChallengeType.SELECT, question = "Which word means 'to make ill'?", orderIndex = 13) {
                option(id = 1450000151, text = "actuar", correct = false, audioSrc = "asset:///audio/es/vocab_actuar.ogg")
                option(id = 1450000152, text = "convertir", correct = false, audioSrc = "asset:///audio/es/vocab_convertir.ogg")
                option(id = 1450000153, text = "enfermar", correct = true, audioSrc = "asset:///audio/es/vocab_enfermar.ogg")
            }
            challenge(id = 581000078, lessonId = 12504, type = ChallengeType.SELECT, question = "Which word means 'objective'?", orderIndex = 14) {
                option(id = 1450000154, text = "actuar", correct = false, audioSrc = "asset:///audio/es/vocab_actuar.ogg")
                option(id = 1450000155, text = "convertir", correct = false, audioSrc = "asset:///audio/es/vocab_convertir.ogg")
                option(id = 1450000156, text = "objetivo", correct = true, audioSrc = "asset:///audio/es/vocab_objetivo.ogg")
            }
            challenge(id = 581000079, lessonId = 12504, type = ChallengeType.SELECT, question = "Which word means 'frequency'?", orderIndex = 15) {
                option(id = 1450000157, text = "actuar", correct = false, audioSrc = "asset:///audio/es/vocab_actuar.ogg")
                option(id = 1450000158, text = "convertir", correct = false, audioSrc = "asset:///audio/es/vocab_convertir.ogg")
                option(id = 1450000159, text = "frecuencia", correct = true, audioSrc = "asset:///audio/es/vocab_frecuencia.ogg")
            }
            challenge(id = 581000080, lessonId = 12505, type = ChallengeType.INTRO, question = "mathematics", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("matemática"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("matemática")) {
                option(id = 1450000160, text = "matemática", correct = true, audioSrc = "asset:///audio/es/vocab_matemaatica.ogg")
            }
            challenge(id = 581000081, lessonId = 12505, type = ChallengeType.INTRO, question = "text", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("texto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("texto")) {
                option(id = 1450000161, text = "texto", correct = true, audioSrc = "asset:///audio/es/vocab_texto.ogg")
            }
            challenge(id = 581000082, lessonId = 12505, type = ChallengeType.INTRO, question = "discourse", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("discurso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("discurso")) {
                option(id = 1450000162, text = "discurso", correct = true, audioSrc = "asset:///audio/es/vocab_discurso.ogg")
            }
            challenge(id = 581000083, lessonId = 12505, type = ChallengeType.INTRO, question = "truthfully", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("verdaderamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("verdaderamente")) {
                option(id = 1450000163, text = "verdaderamente", correct = true, audioSrc = "asset:///audio/es/vocab_verdaderamente.ogg")
            }
            challenge(id = 581000084, lessonId = 12505, type = ChallengeType.INTRO, question = "to accept", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("admitir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("admitir")) {
                option(id = 1450000164, text = "admitir", correct = true, audioSrc = "asset:///audio/es/vocab_admitir.ogg")
            }
            challenge(id = 581000085, lessonId = 12505, type = ChallengeType.INTRO, question = "to escape", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("escapar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("escapar")) {
                option(id = 1450000165, text = "escapar", correct = true, audioSrc = "asset:///audio/es/vocab_escapar.ogg")
            }
            challenge(id = 581000086, lessonId = 12505, type = ChallengeType.INTRO, question = "baseball", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("béisbol"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("béisbol")) {
                option(id = 1450000166, text = "béisbol", correct = true, audioSrc = "asset:///audio/es/vocab_beeisbol.ogg")
            }
            challenge(id = 581000087, lessonId = 12505, type = ChallengeType.INTRO, question = "safety", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("seguridad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("seguridad")) {
                option(id = 1450000167, text = "seguridad", correct = true, audioSrc = "asset:///audio/es/vocab_seguridad.ogg")
            }
            challenge(id = 581000088, lessonId = 12505, type = ChallengeType.SELECT, question = "Which word means 'mathematics'?", orderIndex = 8) {
                option(id = 1450000168, text = "discurso", correct = false, audioSrc = "asset:///audio/es/vocab_discurso.ogg")
                option(id = 1450000169, text = "matemática", correct = true, audioSrc = "asset:///audio/es/vocab_matemaatica.ogg")
                option(id = 1450000170, text = "texto", correct = false, audioSrc = "asset:///audio/es/vocab_texto.ogg")
            }
            challenge(id = 581000089, lessonId = 12505, type = ChallengeType.SELECT, question = "Which word means 'text'?", orderIndex = 9) {
                option(id = 1450000171, text = "discurso", correct = false, audioSrc = "asset:///audio/es/vocab_discurso.ogg")
                option(id = 1450000172, text = "matemática", correct = false, audioSrc = "asset:///audio/es/vocab_matemaatica.ogg")
                option(id = 1450000173, text = "texto", correct = true, audioSrc = "asset:///audio/es/vocab_texto.ogg")
            }
            challenge(id = 581000090, lessonId = 12505, type = ChallengeType.SELECT, question = "Which word means 'discourse'?", orderIndex = 10) {
                option(id = 1450000174, text = "discurso", correct = true, audioSrc = "asset:///audio/es/vocab_discurso.ogg")
                option(id = 1450000175, text = "matemática", correct = false, audioSrc = "asset:///audio/es/vocab_matemaatica.ogg")
                option(id = 1450000176, text = "texto", correct = false, audioSrc = "asset:///audio/es/vocab_texto.ogg")
            }
            challenge(id = 581000091, lessonId = 12505, type = ChallengeType.SELECT, question = "Which word means 'truthfully'?", orderIndex = 11) {
                option(id = 1450000177, text = "matemática", correct = false, audioSrc = "asset:///audio/es/vocab_matemaatica.ogg")
                option(id = 1450000178, text = "texto", correct = false, audioSrc = "asset:///audio/es/vocab_texto.ogg")
                option(id = 1450000179, text = "verdaderamente", correct = true, audioSrc = "asset:///audio/es/vocab_verdaderamente.ogg")
            }
            challenge(id = 581000092, lessonId = 12505, type = ChallengeType.SELECT, question = "Which word means 'to accept'?", orderIndex = 12) {
                option(id = 1450000180, text = "admitir", correct = true, audioSrc = "asset:///audio/es/vocab_admitir.ogg")
                option(id = 1450000181, text = "matemática", correct = false, audioSrc = "asset:///audio/es/vocab_matemaatica.ogg")
                option(id = 1450000182, text = "texto", correct = false, audioSrc = "asset:///audio/es/vocab_texto.ogg")
            }
            challenge(id = 581000093, lessonId = 12505, type = ChallengeType.SELECT, question = "Which word means 'to escape'?", orderIndex = 13) {
                option(id = 1450000183, text = "escapar", correct = true, audioSrc = "asset:///audio/es/vocab_escapar.ogg")
                option(id = 1450000184, text = "matemática", correct = false, audioSrc = "asset:///audio/es/vocab_matemaatica.ogg")
                option(id = 1450000185, text = "texto", correct = false, audioSrc = "asset:///audio/es/vocab_texto.ogg")
            }
            challenge(id = 581000094, lessonId = 12505, type = ChallengeType.SELECT, question = "Which word means 'baseball'?", orderIndex = 14) {
                option(id = 1450000186, text = "béisbol", correct = true, audioSrc = "asset:///audio/es/vocab_beeisbol.ogg")
                option(id = 1450000187, text = "matemática", correct = false, audioSrc = "asset:///audio/es/vocab_matemaatica.ogg")
                option(id = 1450000188, text = "texto", correct = false, audioSrc = "asset:///audio/es/vocab_texto.ogg")
            }
            challenge(id = 581000095, lessonId = 12505, type = ChallengeType.SELECT, question = "Which word means 'safety'?", orderIndex = 15) {
                option(id = 1450000189, text = "matemática", correct = false, audioSrc = "asset:///audio/es/vocab_matemaatica.ogg")
                option(id = 1450000190, text = "seguridad", correct = true, audioSrc = "asset:///audio/es/vocab_seguridad.ogg")
                option(id = 1450000191, text = "texto", correct = false, audioSrc = "asset:///audio/es/vocab_texto.ogg")
            }
            challenge(id = 581000096, lessonId = 12506, type = ChallengeType.INTRO, question = "mood", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("humor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("humor")) {
                option(id = 1450000192, text = "humor", correct = true, audioSrc = "asset:///audio/es/vocab_humor.ogg")
            }
            challenge(id = 581000097, lessonId = 12506, type = ChallengeType.INTRO, question = "rest", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("resto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("resto")) {
                option(id = 1450000193, text = "resto", correct = true, audioSrc = "asset:///audio/es/vocab_resto.ogg")
            }
            challenge(id = 581000098, lessonId = 12506, type = ChallengeType.INTRO, question = "singer", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("cantante"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cantante")) {
                option(id = 1450000194, text = "cantante", correct = true, audioSrc = "asset:///audio/es/vocab_cantante.ogg")
            }
            challenge(id = 581000099, lessonId = 12506, type = ChallengeType.INTRO, question = "capacity", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("capacidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("capacidad")) {
                option(id = 1450000195, text = "capacidad", correct = true, audioSrc = "asset:///audio/es/vocab_capacidad.ogg")
            }
            challenge(id = 581000100, lessonId = 12506, type = ChallengeType.INTRO, question = "election", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("elección"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("elección")) {
                option(id = 1450000196, text = "elección", correct = true, audioSrc = "asset:///audio/es/vocab_eleccioon.ogg")
            }
            challenge(id = 581000101, lessonId = 12506, type = ChallengeType.INTRO, question = "idiot", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("idiota"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("idiota")) {
                option(id = 1450000197, text = "idiota", correct = true, audioSrc = "asset:///audio/es/vocab_idiota.ogg")
            }
            challenge(id = 581000102, lessonId = 12506, type = ChallengeType.INTRO, question = "ice", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("hielo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("hielo")) {
                option(id = 1450000198, text = "hielo", correct = true, audioSrc = "asset:///audio/es/vocab_hielo.ogg")
            }
            challenge(id = 581000103, lessonId = 12506, type = ChallengeType.INTRO, question = "beauty", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("belleza"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("belleza")) {
                option(id = 1450000199, text = "belleza", correct = true, audioSrc = "asset:///audio/es/vocab_belleza.ogg")
            }
            challenge(id = 581000104, lessonId = 12506, type = ChallengeType.SELECT, question = "Which word means 'mood'?", orderIndex = 8) {
                option(id = 1450000200, text = "cantante", correct = false, audioSrc = "asset:///audio/es/vocab_cantante.ogg")
                option(id = 1450000201, text = "humor", correct = true, audioSrc = "asset:///audio/es/vocab_humor.ogg")
                option(id = 1450000202, text = "resto", correct = false, audioSrc = "asset:///audio/es/vocab_resto.ogg")
            }
            challenge(id = 581000105, lessonId = 12506, type = ChallengeType.SELECT, question = "Which word means 'rest'?", orderIndex = 9) {
                option(id = 1450000203, text = "cantante", correct = false, audioSrc = "asset:///audio/es/vocab_cantante.ogg")
                option(id = 1450000204, text = "humor", correct = false, audioSrc = "asset:///audio/es/vocab_humor.ogg")
                option(id = 1450000205, text = "resto", correct = true, audioSrc = "asset:///audio/es/vocab_resto.ogg")
            }
            challenge(id = 581000106, lessonId = 12506, type = ChallengeType.SELECT, question = "Which word means 'singer'?", orderIndex = 10) {
                option(id = 1450000206, text = "cantante", correct = true, audioSrc = "asset:///audio/es/vocab_cantante.ogg")
                option(id = 1450000207, text = "humor", correct = false, audioSrc = "asset:///audio/es/vocab_humor.ogg")
                option(id = 1450000208, text = "resto", correct = false, audioSrc = "asset:///audio/es/vocab_resto.ogg")
            }
            challenge(id = 581000107, lessonId = 12506, type = ChallengeType.SELECT, question = "Which word means 'capacity'?", orderIndex = 11) {
                option(id = 1450000209, text = "capacidad", correct = true, audioSrc = "asset:///audio/es/vocab_capacidad.ogg")
                option(id = 1450000210, text = "humor", correct = false, audioSrc = "asset:///audio/es/vocab_humor.ogg")
                option(id = 1450000211, text = "resto", correct = false, audioSrc = "asset:///audio/es/vocab_resto.ogg")
            }
            challenge(id = 581000108, lessonId = 12506, type = ChallengeType.SELECT, question = "Which word means 'election'?", orderIndex = 12) {
                option(id = 1450000212, text = "elección", correct = true, audioSrc = "asset:///audio/es/vocab_eleccioon.ogg")
                option(id = 1450000213, text = "humor", correct = false, audioSrc = "asset:///audio/es/vocab_humor.ogg")
                option(id = 1450000214, text = "resto", correct = false, audioSrc = "asset:///audio/es/vocab_resto.ogg")
            }
            challenge(id = 581000109, lessonId = 12506, type = ChallengeType.SELECT, question = "Which word means 'idiot'?", orderIndex = 13) {
                option(id = 1450000215, text = "humor", correct = false, audioSrc = "asset:///audio/es/vocab_humor.ogg")
                option(id = 1450000216, text = "idiota", correct = true, audioSrc = "asset:///audio/es/vocab_idiota.ogg")
                option(id = 1450000217, text = "resto", correct = false, audioSrc = "asset:///audio/es/vocab_resto.ogg")
            }
            challenge(id = 581000110, lessonId = 12506, type = ChallengeType.SELECT, question = "Which word means 'ice'?", orderIndex = 14) {
                option(id = 1450000218, text = "hielo", correct = true, audioSrc = "asset:///audio/es/vocab_hielo.ogg")
                option(id = 1450000219, text = "humor", correct = false, audioSrc = "asset:///audio/es/vocab_humor.ogg")
                option(id = 1450000220, text = "resto", correct = false, audioSrc = "asset:///audio/es/vocab_resto.ogg")
            }
            challenge(id = 581000111, lessonId = 12506, type = ChallengeType.SELECT, question = "Which word means 'beauty'?", orderIndex = 15) {
                option(id = 1450000221, text = "belleza", correct = true, audioSrc = "asset:///audio/es/vocab_belleza.ogg")
                option(id = 1450000222, text = "humor", correct = false, audioSrc = "asset:///audio/es/vocab_humor.ogg")
                option(id = 1450000223, text = "resto", correct = false, audioSrc = "asset:///audio/es/vocab_resto.ogg")
            }
            challenge(id = 581000112, lessonId = 12507, type = ChallengeType.INTRO, question = "comma", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("coma"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("coma")) {
                option(id = 1450000224, text = "coma", correct = true, audioSrc = "asset:///audio/es/vocab_coma.ogg")
            }
            challenge(id = 581000113, lessonId = 12507, type = ChallengeType.INTRO, question = "interest", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("interés"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("interés")) {
                option(id = 1450000225, text = "interés", correct = true, audioSrc = "asset:///audio/es/vocab_interees.ogg")
            }
            challenge(id = 581000114, lessonId = 12507, type = ChallengeType.INTRO, question = "to excuse", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("disculpar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("disculpar")) {
                option(id = 1450000226, text = "disculpar", correct = true, audioSrc = "asset:///audio/es/vocab_disculpar.ogg")
            }
            challenge(id = 581000115, lessonId = 12507, type = ChallengeType.INTRO, question = "artist", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("artista"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("artista")) {
                option(id = 1450000227, text = "artista", correct = true, audioSrc = "asset:///audio/es/vocab_artista.ogg")
            }
            challenge(id = 581000116, lessonId = 12507, type = ChallengeType.INTRO, question = "to hate", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("odiar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("odiar")) {
                option(id = 1450000228, text = "odiar", correct = true, audioSrc = "asset:///audio/es/vocab_odiar.ogg")
            }
            challenge(id = 581000117, lessonId = 12507, type = ChallengeType.INTRO, question = "action", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("acción"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("acción")) {
                option(id = 1450000229, text = "acción", correct = true, audioSrc = "asset:///audio/es/vocab_accioon.ogg")
            }
            challenge(id = 581000118, lessonId = 12507, type = ChallengeType.INTRO, question = "story", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("cuento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cuento")) {
                option(id = 1450000230, text = "cuento", correct = true, audioSrc = "asset:///audio/es/vocab_cuento.ogg")
            }
            challenge(id = 581000119, lessonId = 12507, type = ChallengeType.INTRO, question = "to require", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("requerir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("requerir")) {
                option(id = 1450000231, text = "requerir", correct = true, audioSrc = "asset:///audio/es/vocab_requerir.ogg")
            }
            challenge(id = 581000120, lessonId = 12507, type = ChallengeType.SELECT, question = "Which word means 'comma'?", orderIndex = 8) {
                option(id = 1450000232, text = "coma", correct = true, audioSrc = "asset:///audio/es/vocab_coma.ogg")
                option(id = 1450000233, text = "disculpar", correct = false, audioSrc = "asset:///audio/es/vocab_disculpar.ogg")
                option(id = 1450000234, text = "interés", correct = false, audioSrc = "asset:///audio/es/vocab_interees.ogg")
            }
            challenge(id = 581000121, lessonId = 12507, type = ChallengeType.SELECT, question = "Which word means 'interest'?", orderIndex = 9) {
                option(id = 1450000235, text = "coma", correct = false, audioSrc = "asset:///audio/es/vocab_coma.ogg")
                option(id = 1450000236, text = "disculpar", correct = false, audioSrc = "asset:///audio/es/vocab_disculpar.ogg")
                option(id = 1450000237, text = "interés", correct = true, audioSrc = "asset:///audio/es/vocab_interees.ogg")
            }
            challenge(id = 581000122, lessonId = 12507, type = ChallengeType.SELECT, question = "Which word means 'to excuse'?", orderIndex = 10) {
                option(id = 1450000238, text = "coma", correct = false, audioSrc = "asset:///audio/es/vocab_coma.ogg")
                option(id = 1450000239, text = "disculpar", correct = true, audioSrc = "asset:///audio/es/vocab_disculpar.ogg")
                option(id = 1450000240, text = "interés", correct = false, audioSrc = "asset:///audio/es/vocab_interees.ogg")
            }
            challenge(id = 581000123, lessonId = 12507, type = ChallengeType.SELECT, question = "Which word means 'artist'?", orderIndex = 11) {
                option(id = 1450000241, text = "artista", correct = true, audioSrc = "asset:///audio/es/vocab_artista.ogg")
                option(id = 1450000242, text = "coma", correct = false, audioSrc = "asset:///audio/es/vocab_coma.ogg")
                option(id = 1450000243, text = "interés", correct = false, audioSrc = "asset:///audio/es/vocab_interees.ogg")
            }
            challenge(id = 581000124, lessonId = 12507, type = ChallengeType.SELECT, question = "Which word means 'to hate'?", orderIndex = 12) {
                option(id = 1450000244, text = "coma", correct = false, audioSrc = "asset:///audio/es/vocab_coma.ogg")
                option(id = 1450000245, text = "interés", correct = false, audioSrc = "asset:///audio/es/vocab_interees.ogg")
                option(id = 1450000246, text = "odiar", correct = true, audioSrc = "asset:///audio/es/vocab_odiar.ogg")
            }
            challenge(id = 581000125, lessonId = 12507, type = ChallengeType.SELECT, question = "Which word means 'action'?", orderIndex = 13) {
                option(id = 1450000247, text = "acción", correct = true, audioSrc = "asset:///audio/es/vocab_accioon.ogg")
                option(id = 1450000248, text = "coma", correct = false, audioSrc = "asset:///audio/es/vocab_coma.ogg")
                option(id = 1450000249, text = "interés", correct = false, audioSrc = "asset:///audio/es/vocab_interees.ogg")
            }
            challenge(id = 581000126, lessonId = 12507, type = ChallengeType.SELECT, question = "Which word means 'story'?", orderIndex = 14) {
                option(id = 1450000250, text = "coma", correct = false, audioSrc = "asset:///audio/es/vocab_coma.ogg")
                option(id = 1450000251, text = "cuento", correct = true, audioSrc = "asset:///audio/es/vocab_cuento.ogg")
                option(id = 1450000252, text = "interés", correct = false, audioSrc = "asset:///audio/es/vocab_interees.ogg")
            }
            challenge(id = 581000127, lessonId = 12507, type = ChallengeType.SELECT, question = "Which word means 'to require'?", orderIndex = 15) {
                option(id = 1450000253, text = "coma", correct = false, audioSrc = "asset:///audio/es/vocab_coma.ogg")
                option(id = 1450000254, text = "interés", correct = false, audioSrc = "asset:///audio/es/vocab_interees.ogg")
                option(id = 1450000255, text = "requerir", correct = true, audioSrc = "asset:///audio/es/vocab_requerir.ogg")
            }
            challenge(id = 581000128, lessonId = 12508, type = ChallengeType.INTRO, question = "sound", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("sonido"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sonido")) {
                option(id = 1450000256, text = "sonido", correct = true, audioSrc = "asset:///audio/es/vocab_sonido.ogg")
            }
            challenge(id = 581000129, lessonId = 12508, type = ChallengeType.INTRO, question = "to bring close", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("acercar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("acercar")) {
                option(id = 1450000257, text = "acercar", correct = true, audioSrc = "asset:///audio/es/vocab_acercar.ogg")
            }
            challenge(id = 581000130, lessonId = 12508, type = ChallengeType.INTRO, question = "job", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("empleo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("empleo")) {
                option(id = 1450000258, text = "empleo", correct = true, audioSrc = "asset:///audio/es/vocab_empleo.ogg")
            }
            challenge(id = 581000131, lessonId = 12508, type = ChallengeType.INTRO, question = "to hit", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("golpear"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("golpear")) {
                option(id = 1450000259, text = "golpear", correct = true, audioSrc = "asset:///audio/es/vocab_golpear.ogg")
            }
            challenge(id = 581000132, lessonId = 12508, type = ChallengeType.INTRO, question = "to hide", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("ocultar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ocultar")) {
                option(id = 1450000260, text = "ocultar", correct = true, audioSrc = "asset:///audio/es/vocab_ocultar.ogg")
            }
            challenge(id = 581000133, lessonId = 12508, type = ChallengeType.INTRO, question = "easily", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("fácilmente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fácilmente")) {
                option(id = 1450000261, text = "fácilmente", correct = true, audioSrc = "asset:///audio/es/vocab_faacilmente.ogg")
            }
            challenge(id = 581000134, lessonId = 12508, type = ChallengeType.INTRO, question = "shame", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("vergüenza"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vergüenza")) {
                option(id = 1450000262, text = "vergüenza", correct = true, audioSrc = "asset:///audio/es/vocab_verguuenza.ogg")
            }
            challenge(id = 581000135, lessonId = 12508, type = ChallengeType.INTRO, question = "button", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("botón"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("botón")) {
                option(id = 1450000263, text = "botón", correct = true, audioSrc = "asset:///audio/es/vocab_botoon.ogg")
            }
            challenge(id = 581000136, lessonId = 12508, type = ChallengeType.SELECT, question = "Which word means 'sound'?", orderIndex = 8) {
                option(id = 1450000264, text = "acercar", correct = false, audioSrc = "asset:///audio/es/vocab_acercar.ogg")
                option(id = 1450000265, text = "empleo", correct = false, audioSrc = "asset:///audio/es/vocab_empleo.ogg")
                option(id = 1450000266, text = "sonido", correct = true, audioSrc = "asset:///audio/es/vocab_sonido.ogg")
            }
            challenge(id = 581000137, lessonId = 12508, type = ChallengeType.SELECT, question = "Which word means 'to bring close'?", orderIndex = 9) {
                option(id = 1450000267, text = "acercar", correct = true, audioSrc = "asset:///audio/es/vocab_acercar.ogg")
                option(id = 1450000268, text = "empleo", correct = false, audioSrc = "asset:///audio/es/vocab_empleo.ogg")
                option(id = 1450000269, text = "sonido", correct = false, audioSrc = "asset:///audio/es/vocab_sonido.ogg")
            }
            challenge(id = 581000138, lessonId = 12508, type = ChallengeType.SELECT, question = "Which word means 'job'?", orderIndex = 10) {
                option(id = 1450000270, text = "acercar", correct = false, audioSrc = "asset:///audio/es/vocab_acercar.ogg")
                option(id = 1450000271, text = "empleo", correct = true, audioSrc = "asset:///audio/es/vocab_empleo.ogg")
                option(id = 1450000272, text = "sonido", correct = false, audioSrc = "asset:///audio/es/vocab_sonido.ogg")
            }
            challenge(id = 581000139, lessonId = 12508, type = ChallengeType.SELECT, question = "Which word means 'to hit'?", orderIndex = 11) {
                option(id = 1450000273, text = "acercar", correct = false, audioSrc = "asset:///audio/es/vocab_acercar.ogg")
                option(id = 1450000274, text = "golpear", correct = true, audioSrc = "asset:///audio/es/vocab_golpear.ogg")
                option(id = 1450000275, text = "sonido", correct = false, audioSrc = "asset:///audio/es/vocab_sonido.ogg")
            }
            challenge(id = 581000140, lessonId = 12508, type = ChallengeType.SELECT, question = "Which word means 'to hide'?", orderIndex = 12) {
                option(id = 1450000276, text = "acercar", correct = false, audioSrc = "asset:///audio/es/vocab_acercar.ogg")
                option(id = 1450000277, text = "ocultar", correct = true, audioSrc = "asset:///audio/es/vocab_ocultar.ogg")
                option(id = 1450000278, text = "sonido", correct = false, audioSrc = "asset:///audio/es/vocab_sonido.ogg")
            }
            challenge(id = 581000141, lessonId = 12508, type = ChallengeType.SELECT, question = "Which word means 'easily'?", orderIndex = 13) {
                option(id = 1450000279, text = "acercar", correct = false, audioSrc = "asset:///audio/es/vocab_acercar.ogg")
                option(id = 1450000280, text = "fácilmente", correct = true, audioSrc = "asset:///audio/es/vocab_faacilmente.ogg")
                option(id = 1450000281, text = "sonido", correct = false, audioSrc = "asset:///audio/es/vocab_sonido.ogg")
            }
            challenge(id = 581000142, lessonId = 12508, type = ChallengeType.SELECT, question = "Which word means 'shame'?", orderIndex = 14) {
                option(id = 1450000282, text = "acercar", correct = false, audioSrc = "asset:///audio/es/vocab_acercar.ogg")
                option(id = 1450000283, text = "sonido", correct = false, audioSrc = "asset:///audio/es/vocab_sonido.ogg")
                option(id = 1450000284, text = "vergüenza", correct = true, audioSrc = "asset:///audio/es/vocab_verguuenza.ogg")
            }
            challenge(id = 581000143, lessonId = 12508, type = ChallengeType.SELECT, question = "Which word means 'button'?", orderIndex = 15) {
                option(id = 1450000285, text = "acercar", correct = false, audioSrc = "asset:///audio/es/vocab_acercar.ogg")
                option(id = 1450000286, text = "botón", correct = true, audioSrc = "asset:///audio/es/vocab_botoon.ogg")
                option(id = 1450000287, text = "sonido", correct = false, audioSrc = "asset:///audio/es/vocab_sonido.ogg")
            }
            challenge(id = 581000144, lessonId = 12509, type = ChallengeType.INTRO, question = "prison", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("cárcel"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cárcel")) {
                option(id = 1450000288, text = "cárcel", correct = true, audioSrc = "asset:///audio/es/vocab_caarcel.ogg")
            }
            challenge(id = 581000145, lessonId = 12509, type = ChallengeType.INTRO, question = "to order", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("ordenar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ordenar")) {
                option(id = 1450000289, text = "ordenar", correct = true, audioSrc = "asset:///audio/es/vocab_ordenar.ogg")
            }
            challenge(id = 581000146, lessonId = 12509, type = ChallengeType.INTRO, question = "forward", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("adelante"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("adelante")) {
                option(id = 1450000290, text = "adelante", correct = true, audioSrc = "asset:///audio/es/vocab_adelante.ogg")
            }
            challenge(id = 581000147, lessonId = 12509, type = ChallengeType.INTRO, question = "bird", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("ave"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ave")) {
                option(id = 1450000291, text = "ave", correct = true, audioSrc = "asset:///audio/es/vocab_ave.ogg")
            }
            challenge(id = 581000148, lessonId = 12509, type = ChallengeType.INTRO, question = "insect", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("insecto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("insecto")) {
                option(id = 1450000292, text = "insecto", correct = true, audioSrc = "asset:///audio/es/vocab_insecto.ogg")
            }
            challenge(id = 581000149, lessonId = 12509, type = ChallengeType.INTRO, question = "possibility", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("posibilidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("posibilidad")) {
                option(id = 1450000293, text = "posibilidad", correct = true, audioSrc = "asset:///audio/es/vocab_posibilidad.ogg")
            }
            challenge(id = 581000150, lessonId = 12509, type = ChallengeType.INTRO, question = "purpose", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("propósito"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("propósito")) {
                option(id = 1450000294, text = "propósito", correct = true, audioSrc = "asset:///audio/es/vocab_propoosito.ogg")
            }
            challenge(id = 581000151, lessonId = 12509, type = ChallengeType.INTRO, question = "ghost", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("fantasma"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fantasma")) {
                option(id = 1450000295, text = "fantasma", correct = true, audioSrc = "asset:///audio/es/vocab_fantasma.ogg")
            }
            challenge(id = 581000152, lessonId = 12509, type = ChallengeType.SELECT, question = "Which word means 'prison'?", orderIndex = 8) {
                option(id = 1450000296, text = "adelante", correct = false, audioSrc = "asset:///audio/es/vocab_adelante.ogg")
                option(id = 1450000297, text = "cárcel", correct = true, audioSrc = "asset:///audio/es/vocab_caarcel.ogg")
                option(id = 1450000298, text = "ordenar", correct = false, audioSrc = "asset:///audio/es/vocab_ordenar.ogg")
            }
            challenge(id = 581000153, lessonId = 12509, type = ChallengeType.SELECT, question = "Which word means 'to order'?", orderIndex = 9) {
                option(id = 1450000299, text = "adelante", correct = false, audioSrc = "asset:///audio/es/vocab_adelante.ogg")
                option(id = 1450000300, text = "cárcel", correct = false, audioSrc = "asset:///audio/es/vocab_caarcel.ogg")
                option(id = 1450000301, text = "ordenar", correct = true, audioSrc = "asset:///audio/es/vocab_ordenar.ogg")
            }
            challenge(id = 581000154, lessonId = 12509, type = ChallengeType.SELECT, question = "Which word means 'forward'?", orderIndex = 10) {
                option(id = 1450000302, text = "adelante", correct = true, audioSrc = "asset:///audio/es/vocab_adelante.ogg")
                option(id = 1450000303, text = "cárcel", correct = false, audioSrc = "asset:///audio/es/vocab_caarcel.ogg")
                option(id = 1450000304, text = "ordenar", correct = false, audioSrc = "asset:///audio/es/vocab_ordenar.ogg")
            }
            challenge(id = 581000155, lessonId = 12509, type = ChallengeType.SELECT, question = "Which word means 'bird'?", orderIndex = 11) {
                option(id = 1450000305, text = "ave", correct = true, audioSrc = "asset:///audio/es/vocab_ave.ogg")
                option(id = 1450000306, text = "cárcel", correct = false, audioSrc = "asset:///audio/es/vocab_caarcel.ogg")
                option(id = 1450000307, text = "ordenar", correct = false, audioSrc = "asset:///audio/es/vocab_ordenar.ogg")
            }
            challenge(id = 581000156, lessonId = 12509, type = ChallengeType.SELECT, question = "Which word means 'insect'?", orderIndex = 12) {
                option(id = 1450000308, text = "cárcel", correct = false, audioSrc = "asset:///audio/es/vocab_caarcel.ogg")
                option(id = 1450000309, text = "insecto", correct = true, audioSrc = "asset:///audio/es/vocab_insecto.ogg")
                option(id = 1450000310, text = "ordenar", correct = false, audioSrc = "asset:///audio/es/vocab_ordenar.ogg")
            }
            challenge(id = 581000157, lessonId = 12509, type = ChallengeType.SELECT, question = "Which word means 'possibility'?", orderIndex = 13) {
                option(id = 1450000311, text = "cárcel", correct = false, audioSrc = "asset:///audio/es/vocab_caarcel.ogg")
                option(id = 1450000312, text = "ordenar", correct = false, audioSrc = "asset:///audio/es/vocab_ordenar.ogg")
                option(id = 1450000313, text = "posibilidad", correct = true, audioSrc = "asset:///audio/es/vocab_posibilidad.ogg")
            }
            challenge(id = 581000158, lessonId = 12509, type = ChallengeType.SELECT, question = "Which word means 'purpose'?", orderIndex = 14) {
                option(id = 1450000314, text = "cárcel", correct = false, audioSrc = "asset:///audio/es/vocab_caarcel.ogg")
                option(id = 1450000315, text = "ordenar", correct = false, audioSrc = "asset:///audio/es/vocab_ordenar.ogg")
                option(id = 1450000316, text = "propósito", correct = true, audioSrc = "asset:///audio/es/vocab_propoosito.ogg")
            }
            challenge(id = 581000159, lessonId = 12509, type = ChallengeType.SELECT, question = "Which word means 'ghost'?", orderIndex = 15) {
                option(id = 1450000317, text = "cárcel", correct = false, audioSrc = "asset:///audio/es/vocab_caarcel.ogg")
                option(id = 1450000318, text = "fantasma", correct = true, audioSrc = "asset:///audio/es/vocab_fantasma.ogg")
                option(id = 1450000319, text = "ordenar", correct = false, audioSrc = "asset:///audio/es/vocab_ordenar.ogg")
            }
            challenge(id = 581000160, lessonId = 12510, type = ChallengeType.INTRO, question = "matrimony", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("matrimonio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("matrimonio")) {
                option(id = 1450000320, text = "matrimonio", correct = true, audioSrc = "asset:///audio/es/vocab_matrimonio.ogg")
            }
            challenge(id = 581000161, lessonId = 12510, type = ChallengeType.INTRO, question = "religion", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("religión"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("religión")) {
                option(id = 1450000321, text = "religión", correct = true, audioSrc = "asset:///audio/es/vocab_religioon.ogg")
            }
            challenge(id = 581000162, lessonId = 12510, type = ChallengeType.INTRO, question = "to occupy", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("ocupar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ocupar")) {
                option(id = 1450000322, text = "ocupar", correct = true, audioSrc = "asset:///audio/es/vocab_ocupar.ogg")
            }
            challenge(id = 581000163, lessonId = 12510, type = ChallengeType.INTRO, question = "goal", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("meta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("meta")) {
                option(id = 1450000323, text = "meta", correct = true, audioSrc = "asset:///audio/es/vocab_meta.ogg")
            }
            challenge(id = 581000164, lessonId = 12510, type = ChallengeType.INTRO, question = "excuse", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("disculpa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("disculpa")) {
                option(id = 1450000324, text = "disculpa", correct = true, audioSrc = "asset:///audio/es/vocab_disculpa.ogg")
            }
            challenge(id = 581000165, lessonId = 12510, type = ChallengeType.INTRO, question = "conversation", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("conversación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("conversación")) {
                option(id = 1450000325, text = "conversación", correct = true, audioSrc = "asset:///audio/es/vocab_conversacioon.ogg")
            }
            challenge(id = 581000166, lessonId = 12510, type = ChallengeType.INTRO, question = "to tire", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("cansar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cansar")) {
                option(id = 1450000326, text = "cansar", correct = true, audioSrc = "asset:///audio/es/vocab_cansar.ogg")
            }
            challenge(id = 581000167, lessonId = 12510, type = ChallengeType.INTRO, question = "thesis", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tesis"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tesis")) {
                option(id = 1450000327, text = "tesis", correct = true, audioSrc = "asset:///audio/es/vocab_tesis.ogg")
            }
            challenge(id = 581000168, lessonId = 12510, type = ChallengeType.SELECT, question = "Which word means 'matrimony'?", orderIndex = 8) {
                option(id = 1450000328, text = "matrimonio", correct = true, audioSrc = "asset:///audio/es/vocab_matrimonio.ogg")
                option(id = 1450000329, text = "ocupar", correct = false, audioSrc = "asset:///audio/es/vocab_ocupar.ogg")
                option(id = 1450000330, text = "religión", correct = false, audioSrc = "asset:///audio/es/vocab_religioon.ogg")
            }
            challenge(id = 581000169, lessonId = 12510, type = ChallengeType.SELECT, question = "Which noun names an organised system of faith, worship, and moral beliefs?", orderIndex = 9) {
                option(id = 1450000331, text = "matrimonio", correct = false, audioSrc = "asset:///audio/es/vocab_matrimonio.ogg")
                option(id = 1450000332, text = "ocupar", correct = false, audioSrc = "asset:///audio/es/vocab_ocupar.ogg")
                option(id = 1450000333, text = "religión", correct = true, audioSrc = "asset:///audio/es/vocab_religioon.ogg")
            }
            challenge(id = 581000170, lessonId = 12510, type = ChallengeType.SELECT, question = "Which word means 'to occupy'?", orderIndex = 10) {
                option(id = 1450000334, text = "matrimonio", correct = false, audioSrc = "asset:///audio/es/vocab_matrimonio.ogg")
                option(id = 1450000335, text = "ocupar", correct = true, audioSrc = "asset:///audio/es/vocab_ocupar.ogg")
                option(id = 1450000336, text = "religión", correct = false, audioSrc = "asset:///audio/es/vocab_religioon.ogg")
            }
            challenge(id = 581000171, lessonId = 12510, type = ChallengeType.SELECT, question = "Which word means 'goal'?", orderIndex = 11) {
                option(id = 1450000337, text = "matrimonio", correct = false, audioSrc = "asset:///audio/es/vocab_matrimonio.ogg")
                option(id = 1450000338, text = "meta", correct = true, audioSrc = "asset:///audio/es/vocab_meta.ogg")
                option(id = 1450000339, text = "religión", correct = false, audioSrc = "asset:///audio/es/vocab_religioon.ogg")
            }
            challenge(id = 581000172, lessonId = 12510, type = ChallengeType.SELECT, question = "Which word means 'excuse'?", orderIndex = 12) {
                option(id = 1450000340, text = "disculpa", correct = true, audioSrc = "asset:///audio/es/vocab_disculpa.ogg")
                option(id = 1450000341, text = "matrimonio", correct = false, audioSrc = "asset:///audio/es/vocab_matrimonio.ogg")
                option(id = 1450000342, text = "religión", correct = false, audioSrc = "asset:///audio/es/vocab_religioon.ogg")
            }
            challenge(id = 581000173, lessonId = 12510, type = ChallengeType.SELECT, question = "Which word means 'conversation'?", orderIndex = 13) {
                option(id = 1450000343, text = "conversación", correct = true, audioSrc = "asset:///audio/es/vocab_conversacioon.ogg")
                option(id = 1450000344, text = "matrimonio", correct = false, audioSrc = "asset:///audio/es/vocab_matrimonio.ogg")
                option(id = 1450000345, text = "religión", correct = false, audioSrc = "asset:///audio/es/vocab_religioon.ogg")
            }
            challenge(id = 581000174, lessonId = 12510, type = ChallengeType.SELECT, question = "Which word means 'to tire'?", orderIndex = 14) {
                option(id = 1450000346, text = "cansar", correct = true, audioSrc = "asset:///audio/es/vocab_cansar.ogg")
                option(id = 1450000347, text = "matrimonio", correct = false, audioSrc = "asset:///audio/es/vocab_matrimonio.ogg")
                option(id = 1450000348, text = "religión", correct = false, audioSrc = "asset:///audio/es/vocab_religioon.ogg")
            }
            challenge(id = 581000175, lessonId = 12510, type = ChallengeType.SELECT, question = "Which word means 'thesis'?", orderIndex = 15) {
                option(id = 1450000349, text = "tesis", correct = true, audioSrc = "asset:///audio/es/vocab_tesis.ogg")
                option(id = 1450000350, text = "matrimonio", correct = false, audioSrc = "asset:///audio/es/vocab_matrimonio.ogg")
                option(id = 1450000351, text = "religión", correct = false, audioSrc = "asset:///audio/es/vocab_religioon.ogg")
            }
            challenge(id = 581000176, lessonId = 12511, type = ChallengeType.INTRO, question = "intelligence", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("inteligencia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("inteligencia")) {
                option(id = 1450000352, text = "inteligencia", correct = true, audioSrc = "asset:///audio/es/vocab_inteligencia.ogg")
            }
            challenge(id = 581000177, lessonId = 12511, type = ChallengeType.INTRO, question = "to dismiss", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("despedir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("despedir")) {
                option(id = 1450000353, text = "despedir", correct = true, audioSrc = "asset:///audio/es/vocab_despedir.ogg")
            }
            challenge(id = 581000178, lessonId = 12511, type = ChallengeType.INTRO, question = "height", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("altura"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("altura")) {
                option(id = 1450000354, text = "altura", correct = true, audioSrc = "asset:///audio/es/vocab_altura.ogg")
            }
            challenge(id = 581000179, lessonId = 12511, type = ChallengeType.INTRO, question = "kiss", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("beso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("beso")) {
                option(id = 1450000355, text = "beso", correct = true, audioSrc = "asset:///audio/es/vocab_beso.ogg")
            }
            challenge(id = 581000180, lessonId = 12511, type = ChallengeType.INTRO, question = "chance", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("casualidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("casualidad")) {
                option(id = 1450000356, text = "casualidad", correct = true, audioSrc = "asset:///audio/es/vocab_casualidad.ogg")
            }
            challenge(id = 581000181, lessonId = 12511, type = ChallengeType.INTRO, question = "author", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("autor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("autor")) {
                option(id = 1450000357, text = "autor", correct = true, audioSrc = "asset:///audio/es/vocab_autor.ogg")
            }
            challenge(id = 581000182, lessonId = 12511, type = ChallengeType.INTRO, question = "accent", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("acento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("acento")) {
                option(id = 1450000358, text = "acento", correct = true, audioSrc = "asset:///audio/es/vocab_acento.ogg")
            }
            challenge(id = 581000183, lessonId = 12511, type = ChallengeType.INTRO, question = "rabbit", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("conejo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("conejo")) {
                option(id = 1450000359, text = "conejo", correct = true, audioSrc = "asset:///audio/es/vocab_conejo.ogg")
            }
            challenge(id = 581000184, lessonId = 12511, type = ChallengeType.SELECT, question = "Which word means 'intelligence'?", orderIndex = 8) {
                option(id = 1450000360, text = "altura", correct = false, audioSrc = "asset:///audio/es/vocab_altura.ogg")
                option(id = 1450000361, text = "despedir", correct = false, audioSrc = "asset:///audio/es/vocab_despedir.ogg")
                option(id = 1450000362, text = "inteligencia", correct = true, audioSrc = "asset:///audio/es/vocab_inteligencia.ogg")
            }
            challenge(id = 581000185, lessonId = 12511, type = ChallengeType.SELECT, question = "Which word means 'to dismiss'?", orderIndex = 9) {
                option(id = 1450000363, text = "altura", correct = false, audioSrc = "asset:///audio/es/vocab_altura.ogg")
                option(id = 1450000364, text = "despedir", correct = true, audioSrc = "asset:///audio/es/vocab_despedir.ogg")
                option(id = 1450000365, text = "inteligencia", correct = false, audioSrc = "asset:///audio/es/vocab_inteligencia.ogg")
            }
            challenge(id = 581000186, lessonId = 12511, type = ChallengeType.SELECT, question = "Which word means 'height'?", orderIndex = 10) {
                option(id = 1450000366, text = "altura", correct = true, audioSrc = "asset:///audio/es/vocab_altura.ogg")
                option(id = 1450000367, text = "despedir", correct = false, audioSrc = "asset:///audio/es/vocab_despedir.ogg")
                option(id = 1450000368, text = "inteligencia", correct = false, audioSrc = "asset:///audio/es/vocab_inteligencia.ogg")
            }
            challenge(id = 581000187, lessonId = 12511, type = ChallengeType.SELECT, question = "Which word means 'kiss'?", orderIndex = 11) {
                option(id = 1450000369, text = "beso", correct = true, audioSrc = "asset:///audio/es/vocab_beso.ogg")
                option(id = 1450000370, text = "despedir", correct = false, audioSrc = "asset:///audio/es/vocab_despedir.ogg")
                option(id = 1450000371, text = "inteligencia", correct = false, audioSrc = "asset:///audio/es/vocab_inteligencia.ogg")
            }
            challenge(id = 581000188, lessonId = 12511, type = ChallengeType.SELECT, question = "Which word means 'chance'?", orderIndex = 12) {
                option(id = 1450000372, text = "casualidad", correct = true, audioSrc = "asset:///audio/es/vocab_casualidad.ogg")
                option(id = 1450000373, text = "despedir", correct = false, audioSrc = "asset:///audio/es/vocab_despedir.ogg")
                option(id = 1450000374, text = "inteligencia", correct = false, audioSrc = "asset:///audio/es/vocab_inteligencia.ogg")
            }
            challenge(id = 581000189, lessonId = 12511, type = ChallengeType.SELECT, question = "Which word means 'author'?", orderIndex = 13) {
                option(id = 1450000375, text = "autor", correct = true, audioSrc = "asset:///audio/es/vocab_autor.ogg")
                option(id = 1450000376, text = "despedir", correct = false, audioSrc = "asset:///audio/es/vocab_despedir.ogg")
                option(id = 1450000377, text = "inteligencia", correct = false, audioSrc = "asset:///audio/es/vocab_inteligencia.ogg")
            }
            challenge(id = 581000190, lessonId = 12511, type = ChallengeType.SELECT, question = "Which word means 'accent'?", orderIndex = 14) {
                option(id = 1450000378, text = "acento", correct = true, audioSrc = "asset:///audio/es/vocab_acento.ogg")
                option(id = 1450000379, text = "despedir", correct = false, audioSrc = "asset:///audio/es/vocab_despedir.ogg")
                option(id = 1450000380, text = "inteligencia", correct = false, audioSrc = "asset:///audio/es/vocab_inteligencia.ogg")
            }
            challenge(id = 581000191, lessonId = 12511, type = ChallengeType.SELECT, question = "Which word means 'rabbit'?", orderIndex = 15) {
                option(id = 1450000381, text = "conejo", correct = true, audioSrc = "asset:///audio/es/vocab_conejo.ogg")
                option(id = 1450000382, text = "despedir", correct = false, audioSrc = "asset:///audio/es/vocab_despedir.ogg")
                option(id = 1450000383, text = "inteligencia", correct = false, audioSrc = "asset:///audio/es/vocab_inteligencia.ogg")
            }
            challenge(id = 581000192, lessonId = 12512, type = ChallengeType.INTRO, question = "spider", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("araña"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("araña")) {
                option(id = 1450000384, text = "araña", correct = true, audioSrc = "asset:///audio/es/vocab_aranna.ogg")
            }
            challenge(id = 581000193, lessonId = 12512, type = ChallengeType.INTRO, question = "bomb", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("bomba"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("bomba")) {
                option(id = 1450000385, text = "bomba", correct = true, audioSrc = "asset:///audio/es/vocab_bomba.ogg")
            }
            challenge(id = 581000194, lessonId = 12512, type = ChallengeType.INTRO, question = "Arab", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("árabe"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("árabe")) {
                option(id = 1450000386, text = "árabe", correct = true, audioSrc = "asset:///audio/es/vocab_aarabe.ogg")
            }
            challenge(id = 581000195, lessonId = 12512, type = ChallengeType.INTRO, question = "to surpass", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("superar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("superar")) {
                option(id = 1450000387, text = "superar", correct = true, audioSrc = "asset:///audio/es/vocab_superar.ogg")
            }
            challenge(id = 581000196, lessonId = 12512, type = ChallengeType.INTRO, question = "humanity", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("humanidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("humanidad")) {
                option(id = 1450000388, text = "humanidad", correct = true, audioSrc = "asset:///audio/es/vocab_humanidad.ogg")
            }
            challenge(id = 581000197, lessonId = 12512, type = ChallengeType.INTRO, question = "posture", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("actitud"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("actitud")) {
                option(id = 1450000389, text = "actitud", correct = true, audioSrc = "asset:///audio/es/vocab_actitud.ogg")
            }
            challenge(id = 581000198, lessonId = 12512, type = ChallengeType.INTRO, question = "trap", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("trampa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("trampa")) {
                option(id = 1450000390, text = "trampa", correct = true, audioSrc = "asset:///audio/es/vocab_trampa.ogg")
            }
            challenge(id = 581000199, lessonId = 12512, type = ChallengeType.INTRO, question = "flat", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("apartamento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("apartamento")) {
                option(id = 1450000391, text = "apartamento", correct = true, audioSrc = "asset:///audio/es/vocab_apartamento.ogg")
            }
            challenge(id = 581000200, lessonId = 12512, type = ChallengeType.SELECT, question = "Which word means 'spider'?", orderIndex = 8) {
                option(id = 1450000392, text = "araña", correct = true, audioSrc = "asset:///audio/es/vocab_aranna.ogg")
                option(id = 1450000393, text = "bomba", correct = false, audioSrc = "asset:///audio/es/vocab_bomba.ogg")
                option(id = 1450000394, text = "árabe", correct = false, audioSrc = "asset:///audio/es/vocab_aarabe.ogg")
            }
            challenge(id = 581000201, lessonId = 12512, type = ChallengeType.SELECT, question = "Which word means 'bomb'?", orderIndex = 9) {
                option(id = 1450000395, text = "araña", correct = false, audioSrc = "asset:///audio/es/vocab_aranna.ogg")
                option(id = 1450000396, text = "bomba", correct = true, audioSrc = "asset:///audio/es/vocab_bomba.ogg")
                option(id = 1450000397, text = "árabe", correct = false, audioSrc = "asset:///audio/es/vocab_aarabe.ogg")
            }
            challenge(id = 581000202, lessonId = 12512, type = ChallengeType.SELECT, question = "Which word means 'Arab'?", orderIndex = 10) {
                option(id = 1450000398, text = "araña", correct = false, audioSrc = "asset:///audio/es/vocab_aranna.ogg")
                option(id = 1450000399, text = "bomba", correct = false, audioSrc = "asset:///audio/es/vocab_bomba.ogg")
                option(id = 1450000400, text = "árabe", correct = true, audioSrc = "asset:///audio/es/vocab_aarabe.ogg")
            }
            challenge(id = 581000203, lessonId = 12512, type = ChallengeType.SELECT, question = "Which word means 'to surpass'?", orderIndex = 11) {
                option(id = 1450000401, text = "araña", correct = false, audioSrc = "asset:///audio/es/vocab_aranna.ogg")
                option(id = 1450000402, text = "bomba", correct = false, audioSrc = "asset:///audio/es/vocab_bomba.ogg")
                option(id = 1450000403, text = "superar", correct = true, audioSrc = "asset:///audio/es/vocab_superar.ogg")
            }
            challenge(id = 581000204, lessonId = 12512, type = ChallengeType.SELECT, question = "Which word means 'humanity'?", orderIndex = 12) {
                option(id = 1450000404, text = "araña", correct = false, audioSrc = "asset:///audio/es/vocab_aranna.ogg")
                option(id = 1450000405, text = "bomba", correct = false, audioSrc = "asset:///audio/es/vocab_bomba.ogg")
                option(id = 1450000406, text = "humanidad", correct = true, audioSrc = "asset:///audio/es/vocab_humanidad.ogg")
            }
            challenge(id = 581000205, lessonId = 12512, type = ChallengeType.SELECT, question = "Which word means 'posture'?", orderIndex = 13) {
                option(id = 1450000407, text = "actitud", correct = true, audioSrc = "asset:///audio/es/vocab_actitud.ogg")
                option(id = 1450000408, text = "araña", correct = false, audioSrc = "asset:///audio/es/vocab_aranna.ogg")
                option(id = 1450000409, text = "bomba", correct = false, audioSrc = "asset:///audio/es/vocab_bomba.ogg")
            }
            challenge(id = 581000206, lessonId = 12512, type = ChallengeType.SELECT, question = "Which word means 'trap'?", orderIndex = 14) {
                option(id = 1450000410, text = "araña", correct = false, audioSrc = "asset:///audio/es/vocab_aranna.ogg")
                option(id = 1450000411, text = "bomba", correct = false, audioSrc = "asset:///audio/es/vocab_bomba.ogg")
                option(id = 1450000412, text = "trampa", correct = true, audioSrc = "asset:///audio/es/vocab_trampa.ogg")
            }
            challenge(id = 581000207, lessonId = 12512, type = ChallengeType.SELECT, question = "Which word means 'flat'?", orderIndex = 15) {
                option(id = 1450000413, text = "apartamento", correct = true, audioSrc = "asset:///audio/es/vocab_apartamento.ogg")
                option(id = 1450000414, text = "araña", correct = false, audioSrc = "asset:///audio/es/vocab_aranna.ogg")
                option(id = 1450000415, text = "bomba", correct = false, audioSrc = "asset:///audio/es/vocab_bomba.ogg")
            }
            challenge(id = 581000208, lessonId = 12513, type = ChallengeType.INTRO, question = "hen", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("gallina"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gallina")) {
                option(id = 1450000416, text = "gallina", correct = true, audioSrc = "asset:///audio/es/vocab_gallina.ogg")
            }
            challenge(id = 581000209, lessonId = 12513, type = ChallengeType.INTRO, question = "horseman", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("caballero"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("caballero")) {
                option(id = 1450000417, text = "caballero", correct = true, audioSrc = "asset:///audio/es/vocab_caballero.ogg")
            }
            challenge(id = 581000210, lessonId = 12513, type = ChallengeType.INTRO, question = "a touch", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("toque"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("toque")) {
                option(id = 1450000418, text = "toque", correct = true, audioSrc = "asset:///audio/es/vocab_toque.ogg")
            }
            challenge(id = 581000211, lessonId = 12513, type = ChallengeType.INTRO, question = "to survive", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("sobrevivir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sobrevivir")) {
                option(id = 1450000419, text = "sobrevivir", correct = true, audioSrc = "asset:///audio/es/vocab_sobrevivir.ogg")
            }
            challenge(id = 581000212, lessonId = 12513, type = ChallengeType.INTRO, question = "awareness", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("conciencia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("conciencia")) {
                option(id = 1450000420, text = "conciencia", correct = true, audioSrc = "asset:///audio/es/vocab_conciencia.ogg")
            }
            challenge(id = 581000213, lessonId = 12513, type = ChallengeType.INTRO, question = "towel", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("toalla"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("toalla")) {
                option(id = 1450000421, text = "toalla", correct = true, audioSrc = "asset:///audio/es/vocab_toalla.ogg")
            }
            challenge(id = 581000214, lessonId = 12513, type = ChallengeType.INTRO, question = "golf", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("golf"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("golf")) {
                option(id = 1450000422, text = "golf", correct = true, audioSrc = "asset:///audio/es/vocab_golf.ogg")
            }
            challenge(id = 581000215, lessonId = 12513, type = ChallengeType.INTRO, question = "charge", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("cargo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cargo")) {
                option(id = 1450000423, text = "cargo", correct = true, audioSrc = "asset:///audio/es/vocab_cargo.ogg")
            }
            challenge(id = 581000216, lessonId = 12513, type = ChallengeType.SELECT, question = "Which word means 'hen'?", orderIndex = 8) {
                option(id = 1450000424, text = "caballero", correct = false, audioSrc = "asset:///audio/es/vocab_caballero.ogg")
                option(id = 1450000425, text = "gallina", correct = true, audioSrc = "asset:///audio/es/vocab_gallina.ogg")
                option(id = 1450000426, text = "toque", correct = false, audioSrc = "asset:///audio/es/vocab_toque.ogg")
            }
            challenge(id = 581000217, lessonId = 12513, type = ChallengeType.SELECT, question = "Which word means 'horseman'?", orderIndex = 9) {
                option(id = 1450000427, text = "caballero", correct = true, audioSrc = "asset:///audio/es/vocab_caballero.ogg")
                option(id = 1450000428, text = "gallina", correct = false, audioSrc = "asset:///audio/es/vocab_gallina.ogg")
                option(id = 1450000429, text = "toque", correct = false, audioSrc = "asset:///audio/es/vocab_toque.ogg")
            }
            challenge(id = 581000218, lessonId = 12513, type = ChallengeType.SELECT, question = "Which word means 'a touch'?", orderIndex = 10) {
                option(id = 1450000430, text = "caballero", correct = false, audioSrc = "asset:///audio/es/vocab_caballero.ogg")
                option(id = 1450000431, text = "gallina", correct = false, audioSrc = "asset:///audio/es/vocab_gallina.ogg")
                option(id = 1450000432, text = "toque", correct = true, audioSrc = "asset:///audio/es/vocab_toque.ogg")
            }
            challenge(id = 581000219, lessonId = 12513, type = ChallengeType.SELECT, question = "Which word means 'to survive'?", orderIndex = 11) {
                option(id = 1450000433, text = "caballero", correct = false, audioSrc = "asset:///audio/es/vocab_caballero.ogg")
                option(id = 1450000434, text = "gallina", correct = false, audioSrc = "asset:///audio/es/vocab_gallina.ogg")
                option(id = 1450000435, text = "sobrevivir", correct = true, audioSrc = "asset:///audio/es/vocab_sobrevivir.ogg")
            }
            challenge(id = 581000220, lessonId = 12513, type = ChallengeType.SELECT, question = "Which word means 'awareness'?", orderIndex = 12) {
                option(id = 1450000436, text = "caballero", correct = false, audioSrc = "asset:///audio/es/vocab_caballero.ogg")
                option(id = 1450000437, text = "conciencia", correct = true, audioSrc = "asset:///audio/es/vocab_conciencia.ogg")
                option(id = 1450000438, text = "gallina", correct = false, audioSrc = "asset:///audio/es/vocab_gallina.ogg")
            }
            challenge(id = 581000221, lessonId = 12513, type = ChallengeType.SELECT, question = "Which word means 'towel'?", orderIndex = 13) {
                option(id = 1450000439, text = "caballero", correct = false, audioSrc = "asset:///audio/es/vocab_caballero.ogg")
                option(id = 1450000440, text = "gallina", correct = false, audioSrc = "asset:///audio/es/vocab_gallina.ogg")
                option(id = 1450000441, text = "toalla", correct = true, audioSrc = "asset:///audio/es/vocab_toalla.ogg")
            }
            challenge(id = 581000222, lessonId = 12513, type = ChallengeType.SELECT, question = "Which noun names the outdoor sport of hitting a small ball into holes with clubs?", orderIndex = 14) {
                option(id = 1450000442, text = "caballero", correct = false, audioSrc = "asset:///audio/es/vocab_caballero.ogg")
                option(id = 1450000443, text = "gallina", correct = false, audioSrc = "asset:///audio/es/vocab_gallina.ogg")
                option(id = 1450000444, text = "golf", correct = true, audioSrc = "asset:///audio/es/vocab_golf.ogg")
            }
            challenge(id = 581000223, lessonId = 12513, type = ChallengeType.SELECT, question = "Which word means 'charge'?", orderIndex = 15) {
                option(id = 1450000445, text = "caballero", correct = false, audioSrc = "asset:///audio/es/vocab_caballero.ogg")
                option(id = 1450000446, text = "cargo", correct = true, audioSrc = "asset:///audio/es/vocab_cargo.ogg")
                option(id = 1450000447, text = "gallina", correct = false, audioSrc = "asset:///audio/es/vocab_gallina.ogg")
            }
            challenge(id = 581000224, lessonId = 12514, type = ChallengeType.INTRO, question = "habit", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("hábito"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("hábito")) {
                option(id = 1450000448, text = "hábito", correct = true, audioSrc = "asset:///audio/es/vocab_haabito.ogg")
            }
            challenge(id = 581000225, lessonId = 12514, type = ChallengeType.INTRO, question = "at all", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("absolutamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("absolutamente")) {
                option(id = 1450000449, text = "absolutamente", correct = true, audioSrc = "asset:///audio/es/vocab_absolutamente.ogg")
            }
            challenge(id = 581000226, lessonId = 12514, type = ChallengeType.INTRO, question = "attack", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("ataque"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ataque")) {
                option(id = 1450000450, text = "ataque", correct = true, audioSrc = "asset:///audio/es/vocab_ataque.ogg")
            }
            challenge(id = 581000227, lessonId = 12514, type = ChallengeType.INTRO, question = "to not know", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("ignorar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ignorar")) {
                option(id = 1450000451, text = "ignorar", correct = true, audioSrc = "asset:///audio/es/vocab_ignorar.ogg")
            }
            challenge(id = 581000228, lessonId = 12514, type = ChallengeType.INTRO, question = "multitude", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("multitud"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("multitud")) {
                option(id = 1450000452, text = "multitud", correct = true, audioSrc = "asset:///audio/es/vocab_multitud.ogg")
            }
            challenge(id = 581000229, lessonId = 12514, type = ChallengeType.INTRO, question = "to possess", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("poseer"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("poseer")) {
                option(id = 1450000453, text = "poseer", correct = true, audioSrc = "asset:///audio/es/vocab_poseer.ogg")
            }
            challenge(id = 581000230, lessonId = 12514, type = ChallengeType.INTRO, question = "extremely", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("extremadamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("extremadamente")) {
                option(id = 1450000454, text = "extremadamente", correct = true, audioSrc = "asset:///audio/es/vocab_extremadamente.ogg")
            }
            challenge(id = 581000231, lessonId = 12514, type = ChallengeType.INTRO, question = "victim", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("víctima"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("víctima")) {
                option(id = 1450000455, text = "víctima", correct = true, audioSrc = "asset:///audio/es/vocab_viictima.ogg")
            }
            challenge(id = 581000232, lessonId = 12514, type = ChallengeType.SELECT, question = "Which word means 'habit'?", orderIndex = 8) {
                option(id = 1450000456, text = "absolutamente", correct = false, audioSrc = "asset:///audio/es/vocab_absolutamente.ogg")
                option(id = 1450000457, text = "ataque", correct = false, audioSrc = "asset:///audio/es/vocab_ataque.ogg")
                option(id = 1450000458, text = "hábito", correct = true, audioSrc = "asset:///audio/es/vocab_haabito.ogg")
            }
            challenge(id = 581000233, lessonId = 12514, type = ChallengeType.SELECT, question = "Which word means 'at all'?", orderIndex = 9) {
                option(id = 1450000459, text = "absolutamente", correct = true, audioSrc = "asset:///audio/es/vocab_absolutamente.ogg")
                option(id = 1450000460, text = "ataque", correct = false, audioSrc = "asset:///audio/es/vocab_ataque.ogg")
                option(id = 1450000461, text = "hábito", correct = false, audioSrc = "asset:///audio/es/vocab_haabito.ogg")
            }
            challenge(id = 581000234, lessonId = 12514, type = ChallengeType.SELECT, question = "Which word means 'attack'?", orderIndex = 10) {
                option(id = 1450000462, text = "absolutamente", correct = false, audioSrc = "asset:///audio/es/vocab_absolutamente.ogg")
                option(id = 1450000463, text = "ataque", correct = true, audioSrc = "asset:///audio/es/vocab_ataque.ogg")
                option(id = 1450000464, text = "hábito", correct = false, audioSrc = "asset:///audio/es/vocab_haabito.ogg")
            }
            challenge(id = 581000235, lessonId = 12514, type = ChallengeType.SELECT, question = "Which word means 'to not know'?", orderIndex = 11) {
                option(id = 1450000465, text = "absolutamente", correct = false, audioSrc = "asset:///audio/es/vocab_absolutamente.ogg")
                option(id = 1450000466, text = "hábito", correct = false, audioSrc = "asset:///audio/es/vocab_haabito.ogg")
                option(id = 1450000467, text = "ignorar", correct = true, audioSrc = "asset:///audio/es/vocab_ignorar.ogg")
            }
            challenge(id = 581000236, lessonId = 12514, type = ChallengeType.SELECT, question = "Which word means 'multitude'?", orderIndex = 12) {
                option(id = 1450000468, text = "absolutamente", correct = false, audioSrc = "asset:///audio/es/vocab_absolutamente.ogg")
                option(id = 1450000469, text = "hábito", correct = false, audioSrc = "asset:///audio/es/vocab_haabito.ogg")
                option(id = 1450000470, text = "multitud", correct = true, audioSrc = "asset:///audio/es/vocab_multitud.ogg")
            }
            challenge(id = 581000237, lessonId = 12514, type = ChallengeType.SELECT, question = "Which word means 'to possess'?", orderIndex = 13) {
                option(id = 1450000471, text = "absolutamente", correct = false, audioSrc = "asset:///audio/es/vocab_absolutamente.ogg")
                option(id = 1450000472, text = "hábito", correct = false, audioSrc = "asset:///audio/es/vocab_haabito.ogg")
                option(id = 1450000473, text = "poseer", correct = true, audioSrc = "asset:///audio/es/vocab_poseer.ogg")
            }
            challenge(id = 581000238, lessonId = 12514, type = ChallengeType.SELECT, question = "Which word means 'extremely'?", orderIndex = 14) {
                option(id = 1450000474, text = "absolutamente", correct = false, audioSrc = "asset:///audio/es/vocab_absolutamente.ogg")
                option(id = 1450000475, text = "extremadamente", correct = true, audioSrc = "asset:///audio/es/vocab_extremadamente.ogg")
                option(id = 1450000476, text = "hábito", correct = false, audioSrc = "asset:///audio/es/vocab_haabito.ogg")
            }
            challenge(id = 581000239, lessonId = 12514, type = ChallengeType.SELECT, question = "Which word means 'victim'?", orderIndex = 15) {
                option(id = 1450000477, text = "absolutamente", correct = false, audioSrc = "asset:///audio/es/vocab_absolutamente.ogg")
                option(id = 1450000478, text = "hábito", correct = false, audioSrc = "asset:///audio/es/vocab_haabito.ogg")
                option(id = 1450000479, text = "víctima", correct = true, audioSrc = "asset:///audio/es/vocab_viictima.ogg")
            }
            challenge(id = 581000240, lessonId = 12515, type = ChallengeType.INTRO, question = "victory", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("victoria"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("victoria")) {
                option(id = 1450000480, text = "victoria", correct = true, audioSrc = "asset:///audio/es/vocab_victoria.ogg")
            }
            challenge(id = 581000241, lessonId = 12515, type = ChallengeType.INTRO, question = "attempt", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("intento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("intento")) {
                option(id = 1450000481, text = "intento", correct = true, audioSrc = "asset:///audio/es/vocab_intento.ogg")
            }
            challenge(id = 581000242, lessonId = 12515, type = ChallengeType.INTRO, question = "datum", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("dato"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("dato")) {
                option(id = 1450000482, text = "dato", correct = true, audioSrc = "asset:///audio/es/vocab_dato.ogg")
            }
            challenge(id = 581000243, lessonId = 12515, type = ChallengeType.INTRO, question = "cancer", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("cáncer"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cáncer")) {
                option(id = 1450000483, text = "cáncer", correct = true, audioSrc = "asset:///audio/es/vocab_caancer.ogg")
            }
            challenge(id = 581000244, lessonId = 12515, type = ChallengeType.INTRO, question = "kilometre", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("kilómetro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("kilómetro")) {
                option(id = 1450000484, text = "kilómetro", correct = true, audioSrc = "asset:///audio/es/vocab_kiloometro.ogg")
            }
            challenge(id = 581000245, lessonId = 12515, type = ChallengeType.INTRO, question = "poet", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("poeta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("poeta")) {
                option(id = 1450000485, text = "poeta", correct = true, audioSrc = "asset:///audio/es/vocab_poeta.ogg")
            }
            challenge(id = 581000246, lessonId = 12515, type = ChallengeType.INTRO, question = "ease", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("facilidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("facilidad")) {
                option(id = 1450000486, text = "facilidad", correct = true, audioSrc = "asset:///audio/es/vocab_facilidad.ogg")
            }
            challenge(id = 581000247, lessonId = 12515, type = ChallengeType.INTRO, question = "army", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("ejército"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ejército")) {
                option(id = 1450000487, text = "ejército", correct = true, audioSrc = "asset:///audio/es/vocab_ejeercito.ogg")
            }
            challenge(id = 581000248, lessonId = 12515, type = ChallengeType.SELECT, question = "Which word means 'victory'?", orderIndex = 8) {
                option(id = 1450000488, text = "dato", correct = false, audioSrc = "asset:///audio/es/vocab_dato.ogg")
                option(id = 1450000489, text = "intento", correct = false, audioSrc = "asset:///audio/es/vocab_intento.ogg")
                option(id = 1450000490, text = "victoria", correct = true, audioSrc = "asset:///audio/es/vocab_victoria.ogg")
            }
            challenge(id = 581000249, lessonId = 12515, type = ChallengeType.SELECT, question = "Which word means 'attempt'?", orderIndex = 9) {
                option(id = 1450000491, text = "dato", correct = false, audioSrc = "asset:///audio/es/vocab_dato.ogg")
                option(id = 1450000492, text = "intento", correct = true, audioSrc = "asset:///audio/es/vocab_intento.ogg")
                option(id = 1450000493, text = "victoria", correct = false, audioSrc = "asset:///audio/es/vocab_victoria.ogg")
            }
            challenge(id = 581000250, lessonId = 12515, type = ChallengeType.SELECT, question = "Which word means 'datum'?", orderIndex = 10) {
                option(id = 1450000494, text = "dato", correct = true, audioSrc = "asset:///audio/es/vocab_dato.ogg")
                option(id = 1450000495, text = "intento", correct = false, audioSrc = "asset:///audio/es/vocab_intento.ogg")
                option(id = 1450000496, text = "victoria", correct = false, audioSrc = "asset:///audio/es/vocab_victoria.ogg")
            }
            challenge(id = 581000251, lessonId = 12515, type = ChallengeType.SELECT, question = "Which noun names a serious disease caused by uncontrolled cell growth?", orderIndex = 11) {
                option(id = 1450000497, text = "cáncer", correct = true, audioSrc = "asset:///audio/es/vocab_caancer.ogg")
                option(id = 1450000498, text = "intento", correct = false, audioSrc = "asset:///audio/es/vocab_intento.ogg")
                option(id = 1450000499, text = "victoria", correct = false, audioSrc = "asset:///audio/es/vocab_victoria.ogg")
            }
            challenge(id = 581000252, lessonId = 12515, type = ChallengeType.SELECT, question = "Which word means 'kilometre'?", orderIndex = 12) {
                option(id = 1450000500, text = "intento", correct = false, audioSrc = "asset:///audio/es/vocab_intento.ogg")
                option(id = 1450000501, text = "kilómetro", correct = true, audioSrc = "asset:///audio/es/vocab_kiloometro.ogg")
                option(id = 1450000502, text = "victoria", correct = false, audioSrc = "asset:///audio/es/vocab_victoria.ogg")
            }
            challenge(id = 581000253, lessonId = 12515, type = ChallengeType.SELECT, question = "Which word means 'poet'?", orderIndex = 13) {
                option(id = 1450000503, text = "intento", correct = false, audioSrc = "asset:///audio/es/vocab_intento.ogg")
                option(id = 1450000504, text = "poeta", correct = true, audioSrc = "asset:///audio/es/vocab_poeta.ogg")
                option(id = 1450000505, text = "victoria", correct = false, audioSrc = "asset:///audio/es/vocab_victoria.ogg")
            }
            challenge(id = 581000254, lessonId = 12515, type = ChallengeType.SELECT, question = "Which word means 'ease'?", orderIndex = 14) {
                option(id = 1450000506, text = "facilidad", correct = true, audioSrc = "asset:///audio/es/vocab_facilidad.ogg")
                option(id = 1450000507, text = "intento", correct = false, audioSrc = "asset:///audio/es/vocab_intento.ogg")
                option(id = 1450000508, text = "victoria", correct = false, audioSrc = "asset:///audio/es/vocab_victoria.ogg")
            }
            challenge(id = 581000255, lessonId = 12515, type = ChallengeType.SELECT, question = "Which word means 'army'?", orderIndex = 15) {
                option(id = 1450000509, text = "ejército", correct = true, audioSrc = "asset:///audio/es/vocab_ejeercito.ogg")
                option(id = 1450000510, text = "intento", correct = false, audioSrc = "asset:///audio/es/vocab_intento.ogg")
                option(id = 1450000511, text = "victoria", correct = false, audioSrc = "asset:///audio/es/vocab_victoria.ogg")
            }
            challenge(id = 581000256, lessonId = 12516, type = ChallengeType.INTRO, question = "battle", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("batalla"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("batalla")) {
                option(id = 1450000512, text = "batalla", correct = true, audioSrc = "asset:///audio/es/vocab_batalla.ogg")
            }
            challenge(id = 581000257, lessonId = 12516, type = ChallengeType.INTRO, question = "to go", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("marchar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("marchar")) {
                option(id = 1450000513, text = "marchar", correct = true, audioSrc = "asset:///audio/es/vocab_marchar.ogg")
            }
            challenge(id = 581000258, lessonId = 12516, type = ChallengeType.INTRO, question = "complaint", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("queja"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("queja")) {
                option(id = 1450000514, text = "queja", correct = true, audioSrc = "asset:///audio/es/vocab_queja.ogg")
            }
            challenge(id = 581000259, lessonId = 12516, type = ChallengeType.INTRO, question = "spade", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("espada"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("espada")) {
                option(id = 1450000515, text = "espada", correct = true, audioSrc = "asset:///audio/es/vocab_espada.ogg")
            }
            challenge(id = 581000260, lessonId = 12516, type = ChallengeType.INTRO, question = "kilo", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("kilo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("kilo")) {
                option(id = 1450000516, text = "kilo", correct = true, audioSrc = "asset:///audio/es/vocab_kilo.ogg")
            }
            challenge(id = 581000261, lessonId = 12516, type = ChallengeType.INTRO, question = "to adore", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("adorar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("adorar")) {
                option(id = 1450000517, text = "adorar", correct = true, audioSrc = "asset:///audio/es/vocab_adorar.ogg")
            }
            challenge(id = 581000262, lessonId = 12516, type = ChallengeType.INTRO, question = "milestone", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("moto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("moto")) {
                option(id = 1450000518, text = "moto", correct = true, audioSrc = "asset:///audio/es/vocab_moto.ogg")
            }
            challenge(id = 581000263, lessonId = 12516, type = ChallengeType.INTRO, question = "will", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("voluntad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("voluntad")) {
                option(id = 1450000519, text = "voluntad", correct = true, audioSrc = "asset:///audio/es/vocab_voluntad.ogg")
            }
            challenge(id = 581000264, lessonId = 12516, type = ChallengeType.SELECT, question = "Which word means 'battle'?", orderIndex = 8) {
                option(id = 1450000520, text = "batalla", correct = true, audioSrc = "asset:///audio/es/vocab_batalla.ogg")
                option(id = 1450000521, text = "marchar", correct = false, audioSrc = "asset:///audio/es/vocab_marchar.ogg")
                option(id = 1450000522, text = "queja", correct = false, audioSrc = "asset:///audio/es/vocab_queja.ogg")
            }
            challenge(id = 581000265, lessonId = 12516, type = ChallengeType.SELECT, question = "Which word means 'to go'?", orderIndex = 9) {
                option(id = 1450000523, text = "batalla", correct = false, audioSrc = "asset:///audio/es/vocab_batalla.ogg")
                option(id = 1450000524, text = "marchar", correct = true, audioSrc = "asset:///audio/es/vocab_marchar.ogg")
                option(id = 1450000525, text = "queja", correct = false, audioSrc = "asset:///audio/es/vocab_queja.ogg")
            }
            challenge(id = 581000266, lessonId = 12516, type = ChallengeType.SELECT, question = "Which word means 'complaint'?", orderIndex = 10) {
                option(id = 1450000526, text = "batalla", correct = false, audioSrc = "asset:///audio/es/vocab_batalla.ogg")
                option(id = 1450000527, text = "marchar", correct = false, audioSrc = "asset:///audio/es/vocab_marchar.ogg")
                option(id = 1450000528, text = "queja", correct = true, audioSrc = "asset:///audio/es/vocab_queja.ogg")
            }
            challenge(id = 581000267, lessonId = 12516, type = ChallengeType.SELECT, question = "Which word means 'spade'?", orderIndex = 11) {
                option(id = 1450000529, text = "batalla", correct = false, audioSrc = "asset:///audio/es/vocab_batalla.ogg")
                option(id = 1450000530, text = "espada", correct = true, audioSrc = "asset:///audio/es/vocab_espada.ogg")
                option(id = 1450000531, text = "marchar", correct = false, audioSrc = "asset:///audio/es/vocab_marchar.ogg")
            }
            challenge(id = 581000268, lessonId = 12516, type = ChallengeType.SELECT, question = "Which noun names the metric unit of mass equal to 1,000 grams?", orderIndex = 12) {
                option(id = 1450000532, text = "batalla", correct = false, audioSrc = "asset:///audio/es/vocab_batalla.ogg")
                option(id = 1450000533, text = "kilo", correct = true, audioSrc = "asset:///audio/es/vocab_kilo.ogg")
                option(id = 1450000534, text = "marchar", correct = false, audioSrc = "asset:///audio/es/vocab_marchar.ogg")
            }
            challenge(id = 581000269, lessonId = 12516, type = ChallengeType.SELECT, question = "Which word means 'to adore'?", orderIndex = 13) {
                option(id = 1450000535, text = "adorar", correct = true, audioSrc = "asset:///audio/es/vocab_adorar.ogg")
                option(id = 1450000536, text = "batalla", correct = false, audioSrc = "asset:///audio/es/vocab_batalla.ogg")
                option(id = 1450000537, text = "marchar", correct = false, audioSrc = "asset:///audio/es/vocab_marchar.ogg")
            }
            challenge(id = 581000270, lessonId = 12516, type = ChallengeType.SELECT, question = "Which word means 'milestone'?", orderIndex = 14) {
                option(id = 1450000538, text = "batalla", correct = false, audioSrc = "asset:///audio/es/vocab_batalla.ogg")
                option(id = 1450000539, text = "marchar", correct = false, audioSrc = "asset:///audio/es/vocab_marchar.ogg")
                option(id = 1450000540, text = "moto", correct = true, audioSrc = "asset:///audio/es/vocab_moto.ogg")
            }
            challenge(id = 581000271, lessonId = 12516, type = ChallengeType.SELECT, question = "Which word means 'will'?", orderIndex = 15) {
                option(id = 1450000541, text = "batalla", correct = false, audioSrc = "asset:///audio/es/vocab_batalla.ogg")
                option(id = 1450000542, text = "marchar", correct = false, audioSrc = "asset:///audio/es/vocab_marchar.ogg")
                option(id = 1450000543, text = "voluntad", correct = true, audioSrc = "asset:///audio/es/vocab_voluntad.ogg")
            }
            challenge(id = 581000272, lessonId = 12517, type = ChallengeType.INTRO, question = "slowly", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("lentamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("lentamente")) {
                option(id = 1450000544, text = "lentamente", correct = true, audioSrc = "asset:///audio/es/vocab_lentamente.ogg")
            }
            challenge(id = 581000273, lessonId = 12517, type = ChallengeType.INTRO, question = "defendant", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("actor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("actor")) {
                option(id = 1450000545, text = "actor", correct = true, audioSrc = "asset:///audio/es/vocab_actor.ogg")
            }
            challenge(id = 581000274, lessonId = 12517, type = ChallengeType.INTRO, question = "to judge", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("juzgar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("juzgar")) {
                option(id = 1450000546, text = "juzgar", correct = true, audioSrc = "asset:///audio/es/vocab_juzgar.ogg")
            }
            challenge(id = 581000275, lessonId = 12517, type = ChallengeType.INTRO, question = "movement", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("movimiento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("movimiento")) {
                option(id = 1450000547, text = "movimiento", correct = true, audioSrc = "asset:///audio/es/vocab_movimiento.ogg")
            }
            challenge(id = 581000276, lessonId = 12517, type = ChallengeType.INTRO, question = "to snow", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("nevar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("nevar")) {
                option(id = 1450000548, text = "nevar", correct = true, audioSrc = "asset:///audio/es/vocab_nevar.ogg")
            }
            challenge(id = 581000277, lessonId = 12517, type = ChallengeType.INTRO, question = "at present", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("actualmente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("actualmente")) {
                option(id = 1450000549, text = "actualmente", correct = true, audioSrc = "asset:///audio/es/vocab_actualmente.ogg")
            }
            challenge(id = 581000278, lessonId = 12517, type = ChallengeType.INTRO, question = "to feed", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("alimentar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alimentar")) {
                option(id = 1450000550, text = "alimentar", correct = true, audioSrc = "asset:///audio/es/vocab_alimentar.ogg")
            }
            challenge(id = 581000279, lessonId = 12517, type = ChallengeType.INTRO, question = "cut", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("corte"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("corte")) {
                option(id = 1450000551, text = "corte", correct = true, audioSrc = "asset:///audio/es/vocab_corte.ogg")
            }
            challenge(id = 581000280, lessonId = 12517, type = ChallengeType.SELECT, question = "Which word means 'slowly'?", orderIndex = 8) {
                option(id = 1450000552, text = "actor", correct = false, audioSrc = "asset:///audio/es/vocab_actor.ogg")
                option(id = 1450000553, text = "juzgar", correct = false, audioSrc = "asset:///audio/es/vocab_juzgar.ogg")
                option(id = 1450000554, text = "lentamente", correct = true, audioSrc = "asset:///audio/es/vocab_lentamente.ogg")
            }
            challenge(id = 581000281, lessonId = 12517, type = ChallengeType.SELECT, question = "Which word means 'defendant'?", orderIndex = 9) {
                option(id = 1450000555, text = "actor", correct = true, audioSrc = "asset:///audio/es/vocab_actor.ogg")
                option(id = 1450000556, text = "juzgar", correct = false, audioSrc = "asset:///audio/es/vocab_juzgar.ogg")
                option(id = 1450000557, text = "lentamente", correct = false, audioSrc = "asset:///audio/es/vocab_lentamente.ogg")
            }
            challenge(id = 581000282, lessonId = 12517, type = ChallengeType.SELECT, question = "Which word means 'to judge'?", orderIndex = 10) {
                option(id = 1450000558, text = "actor", correct = false, audioSrc = "asset:///audio/es/vocab_actor.ogg")
                option(id = 1450000559, text = "juzgar", correct = true, audioSrc = "asset:///audio/es/vocab_juzgar.ogg")
                option(id = 1450000560, text = "lentamente", correct = false, audioSrc = "asset:///audio/es/vocab_lentamente.ogg")
            }
            challenge(id = 581000283, lessonId = 12517, type = ChallengeType.SELECT, question = "Which word means 'movement'?", orderIndex = 11) {
                option(id = 1450000561, text = "actor", correct = false, audioSrc = "asset:///audio/es/vocab_actor.ogg")
                option(id = 1450000562, text = "lentamente", correct = false, audioSrc = "asset:///audio/es/vocab_lentamente.ogg")
                option(id = 1450000563, text = "movimiento", correct = true, audioSrc = "asset:///audio/es/vocab_movimiento.ogg")
            }
            challenge(id = 581000284, lessonId = 12517, type = ChallengeType.SELECT, question = "Which word means 'to snow'?", orderIndex = 12) {
                option(id = 1450000564, text = "actor", correct = false, audioSrc = "asset:///audio/es/vocab_actor.ogg")
                option(id = 1450000565, text = "lentamente", correct = false, audioSrc = "asset:///audio/es/vocab_lentamente.ogg")
                option(id = 1450000566, text = "nevar", correct = true, audioSrc = "asset:///audio/es/vocab_nevar.ogg")
            }
            challenge(id = 581000285, lessonId = 12517, type = ChallengeType.SELECT, question = "Which word means 'at present'?", orderIndex = 13) {
                option(id = 1450000567, text = "actor", correct = false, audioSrc = "asset:///audio/es/vocab_actor.ogg")
                option(id = 1450000568, text = "actualmente", correct = true, audioSrc = "asset:///audio/es/vocab_actualmente.ogg")
                option(id = 1450000569, text = "lentamente", correct = false, audioSrc = "asset:///audio/es/vocab_lentamente.ogg")
            }
            challenge(id = 581000286, lessonId = 12517, type = ChallengeType.SELECT, question = "Which word means 'to feed'?", orderIndex = 14) {
                option(id = 1450000570, text = "actor", correct = false, audioSrc = "asset:///audio/es/vocab_actor.ogg")
                option(id = 1450000571, text = "alimentar", correct = true, audioSrc = "asset:///audio/es/vocab_alimentar.ogg")
                option(id = 1450000572, text = "lentamente", correct = false, audioSrc = "asset:///audio/es/vocab_lentamente.ogg")
            }
            challenge(id = 581000287, lessonId = 12517, type = ChallengeType.SELECT, question = "Which word means 'cut'?", orderIndex = 15) {
                option(id = 1450000573, text = "actor", correct = false, audioSrc = "asset:///audio/es/vocab_actor.ogg")
                option(id = 1450000574, text = "corte", correct = true, audioSrc = "asset:///audio/es/vocab_corte.ogg")
                option(id = 1450000575, text = "lentamente", correct = false, audioSrc = "asset:///audio/es/vocab_lentamente.ogg")
            }
            challenge(id = 581000288, lessonId = 12518, type = ChallengeType.INTRO, question = "recently", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("recién"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("recién")) {
                option(id = 1450000576, text = "recién", correct = true, audioSrc = "asset:///audio/es/vocab_recieen.ogg")
            }
            challenge(id = 581000289, lessonId = 12518, type = ChallengeType.INTRO, question = "glass", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("vidrio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vidrio")) {
                option(id = 1450000577, text = "vidrio", correct = true, audioSrc = "asset:///audio/es/vocab_vidrio.ogg")
            }
            challenge(id = 581000290, lessonId = 12518, type = ChallengeType.INTRO, question = "beginning", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("comienzo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("comienzo")) {
                option(id = 1450000578, text = "comienzo", correct = true, audioSrc = "asset:///audio/es/vocab_comienzo.ogg")
            }
            challenge(id = 581000291, lessonId = 12518, type = ChallengeType.INTRO, question = "immediately", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("enseguida"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("enseguida")) {
                option(id = 1450000579, text = "enseguida", correct = true, audioSrc = "asset:///audio/es/vocab_enseguida.ogg")
            }
            challenge(id = 581000292, lessonId = 12518, type = ChallengeType.INTRO, question = "ability", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("habilidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("habilidad")) {
                option(id = 1450000580, text = "habilidad", correct = true, audioSrc = "asset:///audio/es/vocab_habilidad.ogg")
            }
            challenge(id = 581000293, lessonId = 12518, type = ChallengeType.INTRO, question = "to pilfer", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("pillar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pillar")) {
                option(id = 1450000581, text = "pillar", correct = true, audioSrc = "asset:///audio/es/vocab_pillar.ogg")
            }
            challenge(id = 581000294, lessonId = 12518, type = ChallengeType.INTRO, question = "assassination", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("asesinato"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("asesinato")) {
                option(id = 1450000582, text = "asesinato", correct = true, audioSrc = "asset:///audio/es/vocab_asesinato.ogg")
            }
            challenge(id = 581000295, lessonId = 12518, type = ChallengeType.INTRO, question = "violence", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("violencia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("violencia")) {
                option(id = 1450000583, text = "violencia", correct = true, audioSrc = "asset:///audio/es/vocab_violencia.ogg")
            }
            challenge(id = 581000296, lessonId = 12518, type = ChallengeType.SELECT, question = "Which word means 'recently'?", orderIndex = 8) {
                option(id = 1450000584, text = "comienzo", correct = false, audioSrc = "asset:///audio/es/vocab_comienzo.ogg")
                option(id = 1450000585, text = "recién", correct = true, audioSrc = "asset:///audio/es/vocab_recieen.ogg")
                option(id = 1450000586, text = "vidrio", correct = false, audioSrc = "asset:///audio/es/vocab_vidrio.ogg")
            }
            challenge(id = 581000297, lessonId = 12518, type = ChallengeType.SELECT, question = "Which word means 'glass'?", orderIndex = 9) {
                option(id = 1450000587, text = "comienzo", correct = false, audioSrc = "asset:///audio/es/vocab_comienzo.ogg")
                option(id = 1450000588, text = "recién", correct = false, audioSrc = "asset:///audio/es/vocab_recieen.ogg")
                option(id = 1450000589, text = "vidrio", correct = true, audioSrc = "asset:///audio/es/vocab_vidrio.ogg")
            }
            challenge(id = 581000298, lessonId = 12518, type = ChallengeType.SELECT, question = "Which word means 'beginning'?", orderIndex = 10) {
                option(id = 1450000590, text = "comienzo", correct = true, audioSrc = "asset:///audio/es/vocab_comienzo.ogg")
                option(id = 1450000591, text = "recién", correct = false, audioSrc = "asset:///audio/es/vocab_recieen.ogg")
                option(id = 1450000592, text = "vidrio", correct = false, audioSrc = "asset:///audio/es/vocab_vidrio.ogg")
            }
            challenge(id = 581000299, lessonId = 12518, type = ChallengeType.SELECT, question = "Which word means 'immediately'?", orderIndex = 11) {
                option(id = 1450000593, text = "enseguida", correct = true, audioSrc = "asset:///audio/es/vocab_enseguida.ogg")
                option(id = 1450000594, text = "recién", correct = false, audioSrc = "asset:///audio/es/vocab_recieen.ogg")
                option(id = 1450000595, text = "vidrio", correct = false, audioSrc = "asset:///audio/es/vocab_vidrio.ogg")
            }
            challenge(id = 581000300, lessonId = 12518, type = ChallengeType.SELECT, question = "Which word means 'ability'?", orderIndex = 12) {
                option(id = 1450000596, text = "habilidad", correct = true, audioSrc = "asset:///audio/es/vocab_habilidad.ogg")
                option(id = 1450000597, text = "recién", correct = false, audioSrc = "asset:///audio/es/vocab_recieen.ogg")
                option(id = 1450000598, text = "vidrio", correct = false, audioSrc = "asset:///audio/es/vocab_vidrio.ogg")
            }
            challenge(id = 581000301, lessonId = 12518, type = ChallengeType.SELECT, question = "Which word means 'to pilfer'?", orderIndex = 13) {
                option(id = 1450000599, text = "pillar", correct = true, audioSrc = "asset:///audio/es/vocab_pillar.ogg")
                option(id = 1450000600, text = "recién", correct = false, audioSrc = "asset:///audio/es/vocab_recieen.ogg")
                option(id = 1450000601, text = "vidrio", correct = false, audioSrc = "asset:///audio/es/vocab_vidrio.ogg")
            }
            challenge(id = 581000302, lessonId = 12518, type = ChallengeType.SELECT, question = "Which word means 'assassination'?", orderIndex = 14) {
                option(id = 1450000602, text = "asesinato", correct = true, audioSrc = "asset:///audio/es/vocab_asesinato.ogg")
                option(id = 1450000603, text = "recién", correct = false, audioSrc = "asset:///audio/es/vocab_recieen.ogg")
                option(id = 1450000604, text = "vidrio", correct = false, audioSrc = "asset:///audio/es/vocab_vidrio.ogg")
            }
            challenge(id = 581000303, lessonId = 12518, type = ChallengeType.SELECT, question = "Which word means 'violence'?", orderIndex = 15) {
                option(id = 1450000605, text = "recién", correct = false, audioSrc = "asset:///audio/es/vocab_recieen.ogg")
                option(id = 1450000606, text = "vidrio", correct = false, audioSrc = "asset:///audio/es/vocab_vidrio.ogg")
                option(id = 1450000607, text = "violencia", correct = true, audioSrc = "asset:///audio/es/vocab_violencia.ogg")
            }
            challenge(id = 581000304, lessonId = 12519, type = ChallengeType.INTRO, question = "to anger", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("enfadar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("enfadar")) {
                option(id = 1450000608, text = "enfadar", correct = true, audioSrc = "asset:///audio/es/vocab_enfadar.ogg")
            }
            challenge(id = 581000305, lessonId = 12519, type = ChallengeType.INTRO, question = "downfall", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("fracaso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fracaso")) {
                option(id = 1450000609, text = "fracaso", correct = true, audioSrc = "asset:///audio/es/vocab_fracaso.ogg")
            }
            challenge(id = 581000306, lessonId = 12519, type = ChallengeType.INTRO, question = "metal", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("metal"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("metal")) {
                option(id = 1450000610, text = "metal", correct = true, audioSrc = "asset:///audio/es/vocab_metal.ogg")
            }
            challenge(id = 581000307, lessonId = 12519, type = ChallengeType.INTRO, question = "hole", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("agujero"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("agujero")) {
                option(id = 1450000611, text = "agujero", correct = true, audioSrc = "asset:///audio/es/vocab_agujero.ogg")
            }
            challenge(id = 581000308, lessonId = 12519, type = ChallengeType.INTRO, question = "approximately", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("aproximadamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aproximadamente")) {
                option(id = 1450000612, text = "aproximadamente", correct = true, audioSrc = "asset:///audio/es/vocab_aproximadamente.ogg")
            }
            challenge(id = 581000309, lessonId = 12519, type = ChallengeType.INTRO, question = "act", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("acto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("acto")) {
                option(id = 1450000613, text = "acto", correct = true, audioSrc = "asset:///audio/es/vocab_acto.ogg")
            }
            challenge(id = 581000310, lessonId = 12519, type = ChallengeType.INTRO, question = "any vegetable or produce that is grown", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("fruto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fruto")) {
                option(id = 1450000614, text = "fruto", correct = true, audioSrc = "asset:///audio/es/vocab_fruto.ogg")
            }
            challenge(id = 581000311, lessonId = 12519, type = ChallengeType.INTRO, question = "farm", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("granja"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("granja")) {
                option(id = 1450000615, text = "granja", correct = true, audioSrc = "asset:///audio/es/vocab_granja.ogg")
            }
            challenge(id = 581000312, lessonId = 12519, type = ChallengeType.SELECT, question = "Which word means 'to anger'?", orderIndex = 8) {
                option(id = 1450000616, text = "enfadar", correct = true, audioSrc = "asset:///audio/es/vocab_enfadar.ogg")
                option(id = 1450000617, text = "fracaso", correct = false, audioSrc = "asset:///audio/es/vocab_fracaso.ogg")
                option(id = 1450000618, text = "metal", correct = false, audioSrc = "asset:///audio/es/vocab_metal.ogg")
            }
            challenge(id = 581000313, lessonId = 12519, type = ChallengeType.SELECT, question = "Which word means 'downfall'?", orderIndex = 9) {
                option(id = 1450000619, text = "enfadar", correct = false, audioSrc = "asset:///audio/es/vocab_enfadar.ogg")
                option(id = 1450000620, text = "fracaso", correct = true, audioSrc = "asset:///audio/es/vocab_fracaso.ogg")
                option(id = 1450000621, text = "metal", correct = false, audioSrc = "asset:///audio/es/vocab_metal.ogg")
            }
            challenge(id = 581000314, lessonId = 12519, type = ChallengeType.SELECT, question = "Which noun names a hard, shiny element such as iron, copper, or gold?", orderIndex = 10) {
                option(id = 1450000622, text = "enfadar", correct = false, audioSrc = "asset:///audio/es/vocab_enfadar.ogg")
                option(id = 1450000623, text = "fracaso", correct = false, audioSrc = "asset:///audio/es/vocab_fracaso.ogg")
                option(id = 1450000624, text = "metal", correct = true, audioSrc = "asset:///audio/es/vocab_metal.ogg")
            }
            challenge(id = 581000315, lessonId = 12519, type = ChallengeType.SELECT, question = "Which word means 'hole'?", orderIndex = 11) {
                option(id = 1450000625, text = "agujero", correct = true, audioSrc = "asset:///audio/es/vocab_agujero.ogg")
                option(id = 1450000626, text = "enfadar", correct = false, audioSrc = "asset:///audio/es/vocab_enfadar.ogg")
                option(id = 1450000627, text = "fracaso", correct = false, audioSrc = "asset:///audio/es/vocab_fracaso.ogg")
            }
            challenge(id = 581000316, lessonId = 12519, type = ChallengeType.SELECT, question = "Which word means 'approximately'?", orderIndex = 12) {
                option(id = 1450000628, text = "aproximadamente", correct = true, audioSrc = "asset:///audio/es/vocab_aproximadamente.ogg")
                option(id = 1450000629, text = "enfadar", correct = false, audioSrc = "asset:///audio/es/vocab_enfadar.ogg")
                option(id = 1450000630, text = "fracaso", correct = false, audioSrc = "asset:///audio/es/vocab_fracaso.ogg")
            }
            challenge(id = 581000317, lessonId = 12519, type = ChallengeType.SELECT, question = "Which word means 'act'?", orderIndex = 13) {
                option(id = 1450000631, text = "acto", correct = true, audioSrc = "asset:///audio/es/vocab_acto.ogg")
                option(id = 1450000632, text = "enfadar", correct = false, audioSrc = "asset:///audio/es/vocab_enfadar.ogg")
                option(id = 1450000633, text = "fracaso", correct = false, audioSrc = "asset:///audio/es/vocab_fracaso.ogg")
            }
            challenge(id = 581000318, lessonId = 12519, type = ChallengeType.SELECT, question = "Which word means 'any vegetable or produce that is grown'?", orderIndex = 14) {
                option(id = 1450000634, text = "enfadar", correct = false, audioSrc = "asset:///audio/es/vocab_enfadar.ogg")
                option(id = 1450000635, text = "fracaso", correct = false, audioSrc = "asset:///audio/es/vocab_fracaso.ogg")
                option(id = 1450000636, text = "fruto", correct = true, audioSrc = "asset:///audio/es/vocab_fruto.ogg")
            }
            challenge(id = 581000319, lessonId = 12519, type = ChallengeType.SELECT, question = "Which word means 'farm'?", orderIndex = 15) {
                option(id = 1450000637, text = "enfadar", correct = false, audioSrc = "asset:///audio/es/vocab_enfadar.ogg")
                option(id = 1450000638, text = "fracaso", correct = false, audioSrc = "asset:///audio/es/vocab_fracaso.ogg")
                option(id = 1450000639, text = "granja", correct = true, audioSrc = "asset:///audio/es/vocab_granja.ogg")
            }
            challenge(id = 581000320, lessonId = 12520, type = ChallengeType.INTRO, question = "instant", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("instante"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("instante")) {
                option(id = 1450000640, text = "instante", correct = true, audioSrc = "asset:///audio/es/vocab_instante.ogg")
            }
            challenge(id = 581000321, lessonId = 12520, type = ChallengeType.INTRO, question = "lip", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("labio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("labio")) {
                option(id = 1450000641, text = "labio", correct = true, audioSrc = "asset:///audio/es/vocab_labio.ogg")
            }
            challenge(id = 581000322, lessonId = 12520, type = ChallengeType.INTRO, question = "to be superfluous", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("sobrar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sobrar")) {
                option(id = 1450000642, text = "sobrar", correct = true, audioSrc = "asset:///audio/es/vocab_sobrar.ogg")
            }
            challenge(id = 581000323, lessonId = 12520, type = ChallengeType.INTRO, question = "to accuse", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("acusar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("acusar")) {
                option(id = 1450000643, text = "acusar", correct = true, audioSrc = "asset:///audio/es/vocab_acusar.ogg")
            }
            challenge(id = 581000324, lessonId = 12520, type = ChallengeType.INTRO, question = "to roll", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("rodar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("rodar")) {
                option(id = 1450000644, text = "rodar", correct = true, audioSrc = "asset:///audio/es/vocab_rodar.ogg")
            }
            challenge(id = 581000325, lessonId = 12520, type = ChallengeType.INTRO, question = "band", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("banda"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("banda")) {
                option(id = 1450000645, text = "banda", correct = true, audioSrc = "asset:///audio/es/vocab_banda.ogg")
            }
            challenge(id = 581000326, lessonId = 12520, type = ChallengeType.INTRO, question = "size", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("tamaño"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tamaño")) {
                option(id = 1450000646, text = "tamaño", correct = true, audioSrc = "asset:///audio/es/vocab_tamanno.ogg")
            }
            challenge(id = 581000327, lessonId = 12520, type = ChallengeType.INTRO, question = "credit", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("crédito"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("crédito")) {
                option(id = 1450000647, text = "crédito", correct = true, audioSrc = "asset:///audio/es/vocab_creedito.ogg")
            }
            challenge(id = 581000328, lessonId = 12520, type = ChallengeType.SELECT, question = "Which word means 'instant'?", orderIndex = 8) {
                option(id = 1450000648, text = "instante", correct = true, audioSrc = "asset:///audio/es/vocab_instante.ogg")
                option(id = 1450000649, text = "labio", correct = false, audioSrc = "asset:///audio/es/vocab_labio.ogg")
                option(id = 1450000650, text = "sobrar", correct = false, audioSrc = "asset:///audio/es/vocab_sobrar.ogg")
            }
            challenge(id = 581000329, lessonId = 12520, type = ChallengeType.SELECT, question = "Which word means 'lip'?", orderIndex = 9) {
                option(id = 1450000651, text = "instante", correct = false, audioSrc = "asset:///audio/es/vocab_instante.ogg")
                option(id = 1450000652, text = "labio", correct = true, audioSrc = "asset:///audio/es/vocab_labio.ogg")
                option(id = 1450000653, text = "sobrar", correct = false, audioSrc = "asset:///audio/es/vocab_sobrar.ogg")
            }
            challenge(id = 581000330, lessonId = 12520, type = ChallengeType.SELECT, question = "Which word means 'to be superfluous'?", orderIndex = 10) {
                option(id = 1450000654, text = "instante", correct = false, audioSrc = "asset:///audio/es/vocab_instante.ogg")
                option(id = 1450000655, text = "labio", correct = false, audioSrc = "asset:///audio/es/vocab_labio.ogg")
                option(id = 1450000656, text = "sobrar", correct = true, audioSrc = "asset:///audio/es/vocab_sobrar.ogg")
            }
            challenge(id = 581000331, lessonId = 12520, type = ChallengeType.SELECT, question = "Which word means 'to accuse'?", orderIndex = 11) {
                option(id = 1450000657, text = "acusar", correct = true, audioSrc = "asset:///audio/es/vocab_acusar.ogg")
                option(id = 1450000658, text = "instante", correct = false, audioSrc = "asset:///audio/es/vocab_instante.ogg")
                option(id = 1450000659, text = "labio", correct = false, audioSrc = "asset:///audio/es/vocab_labio.ogg")
            }
            challenge(id = 581000332, lessonId = 12520, type = ChallengeType.SELECT, question = "Which word means 'to roll'?", orderIndex = 12) {
                option(id = 1450000660, text = "instante", correct = false, audioSrc = "asset:///audio/es/vocab_instante.ogg")
                option(id = 1450000661, text = "labio", correct = false, audioSrc = "asset:///audio/es/vocab_labio.ogg")
                option(id = 1450000662, text = "rodar", correct = true, audioSrc = "asset:///audio/es/vocab_rodar.ogg")
            }
            challenge(id = 581000333, lessonId = 12520, type = ChallengeType.SELECT, question = "Which word means 'band'?", orderIndex = 13) {
                option(id = 1450000663, text = "banda", correct = true, audioSrc = "asset:///audio/es/vocab_banda.ogg")
                option(id = 1450000664, text = "instante", correct = false, audioSrc = "asset:///audio/es/vocab_instante.ogg")
                option(id = 1450000665, text = "labio", correct = false, audioSrc = "asset:///audio/es/vocab_labio.ogg")
            }
            challenge(id = 581000334, lessonId = 12520, type = ChallengeType.SELECT, question = "Which word means 'size'?", orderIndex = 14) {
                option(id = 1450000666, text = "instante", correct = false, audioSrc = "asset:///audio/es/vocab_instante.ogg")
                option(id = 1450000667, text = "labio", correct = false, audioSrc = "asset:///audio/es/vocab_labio.ogg")
                option(id = 1450000668, text = "tamaño", correct = true, audioSrc = "asset:///audio/es/vocab_tamanno.ogg")
            }
            challenge(id = 581000335, lessonId = 12520, type = ChallengeType.SELECT, question = "Which word means 'credit'?", orderIndex = 15) {
                option(id = 1450000669, text = "crédito", correct = true, audioSrc = "asset:///audio/es/vocab_creedito.ogg")
                option(id = 1450000670, text = "instante", correct = false, audioSrc = "asset:///audio/es/vocab_instante.ogg")
                option(id = 1450000671, text = "labio", correct = false, audioSrc = "asset:///audio/es/vocab_labio.ogg")
            }
            challenge(id = 581000336, lessonId = 12521, type = ChallengeType.INTRO, question = "to hire", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("emplear"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("emplear")) {
                option(id = 1450000672, text = "emplear", correct = true, audioSrc = "asset:///audio/es/vocab_emplear.ogg")
            }
            challenge(id = 581000337, lessonId = 12521, type = ChallengeType.INTRO, question = "midnight", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("medianoche"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("medianoche")) {
                option(id = 1450000673, text = "medianoche", correct = true, audioSrc = "asset:///audio/es/vocab_medianoche.ogg")
            }
            challenge(id = 581000338, lessonId = 12521, type = ChallengeType.INTRO, question = "pressure", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("presión"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("presión")) {
                option(id = 1450000674, text = "presión", correct = true, audioSrc = "asset:///audio/es/vocab_presioon.ogg")
            }
            challenge(id = 581000339, lessonId = 12521, type = ChallengeType.INTRO, question = "absence", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("ausencia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ausencia")) {
                option(id = 1450000675, text = "ausencia", correct = true, audioSrc = "asset:///audio/es/vocab_ausencia.ogg")
            }
            challenge(id = 581000340, lessonId = 12521, type = ChallengeType.INTRO, question = "responsibility", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("responsabilidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("responsabilidad")) {
                option(id = 1450000676, text = "responsabilidad", correct = true, audioSrc = "asset:///audio/es/vocab_responsabilidad.ogg")
            }
            challenge(id = 581000341, lessonId = 12521, type = ChallengeType.INTRO, question = "wing", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("ala"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ala")) {
                option(id = 1450000677, text = "ala", correct = true, audioSrc = "asset:///audio/es/vocab_ala.ogg")
            }
            challenge(id = 581000342, lessonId = 12521, type = ChallengeType.INTRO, question = "to fail", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("fracasar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fracasar")) {
                option(id = 1450000678, text = "fracasar", correct = true, audioSrc = "asset:///audio/es/vocab_fracasar.ogg")
            }
            challenge(id = 581000343, lessonId = 12521, type = ChallengeType.INTRO, question = "a dead person", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("muerto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("muerto")) {
                option(id = 1450000679, text = "muerto", correct = true, audioSrc = "asset:///audio/es/vocab_muerto.ogg")
            }
            challenge(id = 581000344, lessonId = 12521, type = ChallengeType.SELECT, question = "Which word means 'to hire'?", orderIndex = 8) {
                option(id = 1450000680, text = "emplear", correct = true, audioSrc = "asset:///audio/es/vocab_emplear.ogg")
                option(id = 1450000681, text = "medianoche", correct = false, audioSrc = "asset:///audio/es/vocab_medianoche.ogg")
                option(id = 1450000682, text = "presión", correct = false, audioSrc = "asset:///audio/es/vocab_presioon.ogg")
            }
            challenge(id = 581000345, lessonId = 12521, type = ChallengeType.SELECT, question = "Which word means 'midnight'?", orderIndex = 9) {
                option(id = 1450000683, text = "emplear", correct = false, audioSrc = "asset:///audio/es/vocab_emplear.ogg")
                option(id = 1450000684, text = "medianoche", correct = true, audioSrc = "asset:///audio/es/vocab_medianoche.ogg")
                option(id = 1450000685, text = "presión", correct = false, audioSrc = "asset:///audio/es/vocab_presioon.ogg")
            }
            challenge(id = 581000346, lessonId = 12521, type = ChallengeType.SELECT, question = "Which word means 'pressure'?", orderIndex = 10) {
                option(id = 1450000686, text = "emplear", correct = false, audioSrc = "asset:///audio/es/vocab_emplear.ogg")
                option(id = 1450000687, text = "medianoche", correct = false, audioSrc = "asset:///audio/es/vocab_medianoche.ogg")
                option(id = 1450000688, text = "presión", correct = true, audioSrc = "asset:///audio/es/vocab_presioon.ogg")
            }
            challenge(id = 581000347, lessonId = 12521, type = ChallengeType.SELECT, question = "Which word means 'absence'?", orderIndex = 11) {
                option(id = 1450000689, text = "ausencia", correct = true, audioSrc = "asset:///audio/es/vocab_ausencia.ogg")
                option(id = 1450000690, text = "emplear", correct = false, audioSrc = "asset:///audio/es/vocab_emplear.ogg")
                option(id = 1450000691, text = "medianoche", correct = false, audioSrc = "asset:///audio/es/vocab_medianoche.ogg")
            }
            challenge(id = 581000348, lessonId = 12521, type = ChallengeType.SELECT, question = "Which word means 'responsibility'?", orderIndex = 12) {
                option(id = 1450000692, text = "emplear", correct = false, audioSrc = "asset:///audio/es/vocab_emplear.ogg")
                option(id = 1450000693, text = "medianoche", correct = false, audioSrc = "asset:///audio/es/vocab_medianoche.ogg")
                option(id = 1450000694, text = "responsabilidad", correct = true, audioSrc = "asset:///audio/es/vocab_responsabilidad.ogg")
            }
            challenge(id = 581000349, lessonId = 12521, type = ChallengeType.SELECT, question = "Which word means 'wing'?", orderIndex = 13) {
                option(id = 1450000695, text = "ala", correct = true, audioSrc = "asset:///audio/es/vocab_ala.ogg")
                option(id = 1450000696, text = "emplear", correct = false, audioSrc = "asset:///audio/es/vocab_emplear.ogg")
                option(id = 1450000697, text = "medianoche", correct = false, audioSrc = "asset:///audio/es/vocab_medianoche.ogg")
            }
            challenge(id = 581000350, lessonId = 12521, type = ChallengeType.SELECT, question = "Which word means 'to fail'?", orderIndex = 14) {
                option(id = 1450000698, text = "emplear", correct = false, audioSrc = "asset:///audio/es/vocab_emplear.ogg")
                option(id = 1450000699, text = "fracasar", correct = true, audioSrc = "asset:///audio/es/vocab_fracasar.ogg")
                option(id = 1450000700, text = "medianoche", correct = false, audioSrc = "asset:///audio/es/vocab_medianoche.ogg")
            }
            challenge(id = 581000351, lessonId = 12521, type = ChallengeType.SELECT, question = "Which word means 'a dead person'?", orderIndex = 15) {
                option(id = 1450000701, text = "emplear", correct = false, audioSrc = "asset:///audio/es/vocab_emplear.ogg")
                option(id = 1450000702, text = "medianoche", correct = false, audioSrc = "asset:///audio/es/vocab_medianoche.ogg")
                option(id = 1450000703, text = "muerto", correct = true, audioSrc = "asset:///audio/es/vocab_muerto.ogg")
            }
            challenge(id = 581000352, lessonId = 12522, type = ChallengeType.INTRO, question = "fingernail", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("uña"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("uña")) {
                option(id = 1450000704, text = "uña", correct = true, audioSrc = "asset:///audio/es/vocab_unna.ogg")
            }
            challenge(id = 581000353, lessonId = 12522, type = ChallengeType.INTRO, question = "to measure", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("medir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("medir")) {
                option(id = 1450000705, text = "medir", correct = true, audioSrc = "asset:///audio/es/vocab_medir.ogg")
            }
            challenge(id = 581000354, lessonId = 12522, type = ChallengeType.INTRO, question = "base", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("base"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("base")) {
                option(id = 1450000706, text = "base", correct = true, audioSrc = "asset:///audio/es/vocab_base.ogg")
            }
            challenge(id = 581000355, lessonId = 12522, type = ChallengeType.INTRO, question = "hell", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("infierno"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("infierno")) {
                option(id = 1450000707, text = "infierno", correct = true, audioSrc = "asset:///audio/es/vocab_infierno.ogg")
            }
            challenge(id = 581000356, lessonId = 12522, type = ChallengeType.INTRO, question = "communication", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("comunicación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("comunicación")) {
                option(id = 1450000708, text = "comunicación", correct = true, audioSrc = "asset:///audio/es/vocab_comunicacioon.ogg")
            }
            challenge(id = 581000357, lessonId = 12522, type = ChallengeType.INTRO, question = "stamp / seal", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("sello"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sello")) {
                option(id = 1450000709, text = "sello", correct = true, audioSrc = "asset:///audio/es/vocab_sello.ogg")
            }
            challenge(id = 581000358, lessonId = 12522, type = ChallengeType.INTRO, question = "clearly", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("claramente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("claramente")) {
                option(id = 1450000710, text = "claramente", correct = true, audioSrc = "asset:///audio/es/vocab_claramente.ogg")
            }
            challenge(id = 581000359, lessonId = 12522, type = ChallengeType.INTRO, question = "genius", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("genio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("genio")) {
                option(id = 1450000711, text = "genio", correct = true, audioSrc = "asset:///audio/es/vocab_genio.ogg")
            }
            challenge(id = 581000360, lessonId = 12522, type = ChallengeType.SELECT, question = "Which word means 'fingernail'?", orderIndex = 8) {
                option(id = 1450000712, text = "base", correct = false, audioSrc = "asset:///audio/es/vocab_base.ogg")
                option(id = 1450000713, text = "medir", correct = false, audioSrc = "asset:///audio/es/vocab_medir.ogg")
                option(id = 1450000714, text = "uña", correct = true, audioSrc = "asset:///audio/es/vocab_unna.ogg")
            }
            challenge(id = 581000361, lessonId = 12522, type = ChallengeType.SELECT, question = "Which word means 'to measure'?", orderIndex = 9) {
                option(id = 1450000715, text = "base", correct = false, audioSrc = "asset:///audio/es/vocab_base.ogg")
                option(id = 1450000716, text = "medir", correct = true, audioSrc = "asset:///audio/es/vocab_medir.ogg")
                option(id = 1450000717, text = "uña", correct = false, audioSrc = "asset:///audio/es/vocab_unna.ogg")
            }
            challenge(id = 581000362, lessonId = 12522, type = ChallengeType.SELECT, question = "Which noun names the bottom support or foundation of an object or argument?", orderIndex = 10) {
                option(id = 1450000718, text = "base", correct = true, audioSrc = "asset:///audio/es/vocab_base.ogg")
                option(id = 1450000719, text = "medir", correct = false, audioSrc = "asset:///audio/es/vocab_medir.ogg")
                option(id = 1450000720, text = "uña", correct = false, audioSrc = "asset:///audio/es/vocab_unna.ogg")
            }
            challenge(id = 581000363, lessonId = 12522, type = ChallengeType.SELECT, question = "Which word means 'hell'?", orderIndex = 11) {
                option(id = 1450000721, text = "infierno", correct = true, audioSrc = "asset:///audio/es/vocab_infierno.ogg")
                option(id = 1450000722, text = "medir", correct = false, audioSrc = "asset:///audio/es/vocab_medir.ogg")
                option(id = 1450000723, text = "uña", correct = false, audioSrc = "asset:///audio/es/vocab_unna.ogg")
            }
            challenge(id = 581000364, lessonId = 12522, type = ChallengeType.SELECT, question = "Which word means 'communication'?", orderIndex = 12) {
                option(id = 1450000724, text = "comunicación", correct = true, audioSrc = "asset:///audio/es/vocab_comunicacioon.ogg")
                option(id = 1450000725, text = "medir", correct = false, audioSrc = "asset:///audio/es/vocab_medir.ogg")
                option(id = 1450000726, text = "uña", correct = false, audioSrc = "asset:///audio/es/vocab_unna.ogg")
            }
            challenge(id = 581000365, lessonId = 12522, type = ChallengeType.SELECT, question = "Which word means 'stamp / seal'?", orderIndex = 13) {
                option(id = 1450000727, text = "medir", correct = false, audioSrc = "asset:///audio/es/vocab_medir.ogg")
                option(id = 1450000728, text = "sello", correct = true, audioSrc = "asset:///audio/es/vocab_sello.ogg")
                option(id = 1450000729, text = "uña", correct = false, audioSrc = "asset:///audio/es/vocab_unna.ogg")
            }
            challenge(id = 581000366, lessonId = 12522, type = ChallengeType.SELECT, question = "Which word means 'clearly'?", orderIndex = 14) {
                option(id = 1450000730, text = "claramente", correct = true, audioSrc = "asset:///audio/es/vocab_claramente.ogg")
                option(id = 1450000731, text = "medir", correct = false, audioSrc = "asset:///audio/es/vocab_medir.ogg")
                option(id = 1450000732, text = "uña", correct = false, audioSrc = "asset:///audio/es/vocab_unna.ogg")
            }
            challenge(id = 581000367, lessonId = 12522, type = ChallengeType.SELECT, question = "Which word means 'genius'?", orderIndex = 15) {
                option(id = 1450000733, text = "genio", correct = true, audioSrc = "asset:///audio/es/vocab_genio.ogg")
                option(id = 1450000734, text = "medir", correct = false, audioSrc = "asset:///audio/es/vocab_medir.ogg")
                option(id = 1450000735, text = "uña", correct = false, audioSrc = "asset:///audio/es/vocab_unna.ogg")
            }
            challenge(id = 581000368, lessonId = 12523, type = ChallengeType.INTRO, question = "construction", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("construcción"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("construcción")) {
                option(id = 1450000736, text = "construcción", correct = true, audioSrc = "asset:///audio/es/vocab_construccioon.ogg")
            }
            challenge(id = 581000369, lessonId = 12523, type = ChallengeType.INTRO, question = "to enamor", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("enamorar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("enamorar")) {
                option(id = 1450000737, text = "enamorar", correct = true, audioSrc = "asset:///audio/es/vocab_enamorar.ogg")
            }
            challenge(id = 581000370, lessonId = 12523, type = ChallengeType.INTRO, question = "perfectly", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("perfectamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("perfectamente")) {
                option(id = 1450000738, text = "perfectamente", correct = true, audioSrc = "asset:///audio/es/vocab_perfectamente.ogg")
            }
            challenge(id = 581000371, lessonId = 12523, type = ChallengeType.INTRO, question = "web", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("web"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("web")) {
                option(id = 1450000739, text = "web", correct = true, audioSrc = "asset:///audio/es/vocab_web.ogg")
            }
            challenge(id = 581000372, lessonId = 12523, type = ChallengeType.INTRO, question = "separately", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("aparte"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aparte")) {
                option(id = 1450000740, text = "aparte", correct = true, audioSrc = "asset:///audio/es/vocab_aparte.ogg")
            }
            challenge(id = 581000373, lessonId = 12523, type = ChallengeType.INTRO, question = "captain", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("capitán"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("capitán")) {
                option(id = 1450000741, text = "capitán", correct = true, audioSrc = "asset:///audio/es/vocab_capitaan.ogg")
            }
            challenge(id = 581000374, lessonId = 12523, type = ChallengeType.INTRO, question = "load", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("carga"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("carga")) {
                option(id = 1450000742, text = "carga", correct = true, audioSrc = "asset:///audio/es/vocab_carga.ogg")
            }
            challenge(id = 581000375, lessonId = 12523, type = ChallengeType.INTRO, question = "minister", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("ministro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ministro")) {
                option(id = 1450000743, text = "ministro", correct = true, audioSrc = "asset:///audio/es/vocab_ministro.ogg")
            }
            challenge(id = 581000376, lessonId = 12523, type = ChallengeType.SELECT, question = "Which word means 'construction'?", orderIndex = 8) {
                option(id = 1450000744, text = "construcción", correct = true, audioSrc = "asset:///audio/es/vocab_construccioon.ogg")
                option(id = 1450000745, text = "enamorar", correct = false, audioSrc = "asset:///audio/es/vocab_enamorar.ogg")
                option(id = 1450000746, text = "perfectamente", correct = false, audioSrc = "asset:///audio/es/vocab_perfectamente.ogg")
            }
            challenge(id = 581000377, lessonId = 12523, type = ChallengeType.SELECT, question = "Which word means 'to enamor'?", orderIndex = 9) {
                option(id = 1450000747, text = "construcción", correct = false, audioSrc = "asset:///audio/es/vocab_construccioon.ogg")
                option(id = 1450000748, text = "enamorar", correct = true, audioSrc = "asset:///audio/es/vocab_enamorar.ogg")
                option(id = 1450000749, text = "perfectamente", correct = false, audioSrc = "asset:///audio/es/vocab_perfectamente.ogg")
            }
            challenge(id = 581000378, lessonId = 12523, type = ChallengeType.SELECT, question = "Which word means 'perfectly'?", orderIndex = 10) {
                option(id = 1450000750, text = "construcción", correct = false, audioSrc = "asset:///audio/es/vocab_construccioon.ogg")
                option(id = 1450000751, text = "enamorar", correct = false, audioSrc = "asset:///audio/es/vocab_enamorar.ogg")
                option(id = 1450000752, text = "perfectamente", correct = true, audioSrc = "asset:///audio/es/vocab_perfectamente.ogg")
            }
            challenge(id = 581000379, lessonId = 12523, type = ChallengeType.SELECT, question = "Which noun names the interconnected system of online pages viewed in a browser?", orderIndex = 11) {
                option(id = 1450000753, text = "construcción", correct = false, audioSrc = "asset:///audio/es/vocab_construccioon.ogg")
                option(id = 1450000754, text = "enamorar", correct = false, audioSrc = "asset:///audio/es/vocab_enamorar.ogg")
                option(id = 1450000755, text = "web", correct = true, audioSrc = "asset:///audio/es/vocab_web.ogg")
            }
            challenge(id = 581000380, lessonId = 12523, type = ChallengeType.SELECT, question = "Which word means 'separately'?", orderIndex = 12) {
                option(id = 1450000756, text = "aparte", correct = true, audioSrc = "asset:///audio/es/vocab_aparte.ogg")
                option(id = 1450000757, text = "construcción", correct = false, audioSrc = "asset:///audio/es/vocab_construccioon.ogg")
                option(id = 1450000758, text = "enamorar", correct = false, audioSrc = "asset:///audio/es/vocab_enamorar.ogg")
            }
            challenge(id = 581000381, lessonId = 12523, type = ChallengeType.SELECT, question = "Which word means 'captain'?", orderIndex = 13) {
                option(id = 1450000759, text = "capitán", correct = true, audioSrc = "asset:///audio/es/vocab_capitaan.ogg")
                option(id = 1450000760, text = "construcción", correct = false, audioSrc = "asset:///audio/es/vocab_construccioon.ogg")
                option(id = 1450000761, text = "enamorar", correct = false, audioSrc = "asset:///audio/es/vocab_enamorar.ogg")
            }
            challenge(id = 581000382, lessonId = 12523, type = ChallengeType.SELECT, question = "Which word means 'load'?", orderIndex = 14) {
                option(id = 1450000762, text = "carga", correct = true, audioSrc = "asset:///audio/es/vocab_carga.ogg")
                option(id = 1450000763, text = "construcción", correct = false, audioSrc = "asset:///audio/es/vocab_construccioon.ogg")
                option(id = 1450000764, text = "enamorar", correct = false, audioSrc = "asset:///audio/es/vocab_enamorar.ogg")
            }
            challenge(id = 581000383, lessonId = 12523, type = ChallengeType.SELECT, question = "Which word means 'minister'?", orderIndex = 15) {
                option(id = 1450000765, text = "construcción", correct = false, audioSrc = "asset:///audio/es/vocab_construccioon.ogg")
                option(id = 1450000766, text = "enamorar", correct = false, audioSrc = "asset:///audio/es/vocab_enamorar.ogg")
                option(id = 1450000767, text = "ministro", correct = true, audioSrc = "asset:///audio/es/vocab_ministro.ogg")
            }
            challenge(id = 581000384, lessonId = 12524, type = ChallengeType.INTRO, question = "pistol", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("pistola"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pistola")) {
                option(id = 1450000768, text = "pistola", correct = true, audioSrc = "asset:///audio/es/vocab_pistola.ogg")
            }
            challenge(id = 581000385, lessonId = 12524, type = ChallengeType.INTRO, question = "to renounce", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("renunciar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("renunciar")) {
                option(id = 1450000769, text = "renunciar", correct = true, audioSrc = "asset:///audio/es/vocab_renunciar.ogg")
            }
            challenge(id = 581000386, lessonId = 12524, type = ChallengeType.INTRO, question = "beard", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("barba"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("barba")) {
                option(id = 1450000770, text = "barba", correct = true, audioSrc = "asset:///audio/es/vocab_barba.ogg")
            }
            challenge(id = 581000387, lessonId = 12524, type = ChallengeType.INTRO, question = "to pass away", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("fallecer"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fallecer")) {
                option(id = 1450000771, text = "fallecer", correct = true, audioSrc = "asset:///audio/es/vocab_fallecer.ogg")
            }
            challenge(id = 581000388, lessonId = 12524, type = ChallengeType.INTRO, question = "to reduce", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("reducir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("reducir")) {
                option(id = 1450000772, text = "reducir", correct = true, audioSrc = "asset:///audio/es/vocab_reducir.ogg")
            }
            challenge(id = 581000389, lessonId = 12524, type = ChallengeType.INTRO, question = "to watch", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("velar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("velar")) {
                option(id = 1450000773, text = "velar", correct = true, audioSrc = "asset:///audio/es/vocab_velar.ogg")
            }
            challenge(id = 581000390, lessonId = 12524, type = ChallengeType.INTRO, question = "to aggregate", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("agregar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("agregar")) {
                option(id = 1450000774, text = "agregar", correct = true, audioSrc = "asset:///audio/es/vocab_agregar.ogg")
            }
            challenge(id = 581000391, lessonId = 12524, type = ChallengeType.INTRO, question = "authority", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("autoridad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("autoridad")) {
                option(id = 1450000775, text = "autoridad", correct = true, audioSrc = "asset:///audio/es/vocab_autoridad.ogg")
            }
            challenge(id = 581000392, lessonId = 12524, type = ChallengeType.SELECT, question = "Which word means 'pistol'?", orderIndex = 8) {
                option(id = 1450000776, text = "barba", correct = false, audioSrc = "asset:///audio/es/vocab_barba.ogg")
                option(id = 1450000777, text = "pistola", correct = true, audioSrc = "asset:///audio/es/vocab_pistola.ogg")
                option(id = 1450000778, text = "renunciar", correct = false, audioSrc = "asset:///audio/es/vocab_renunciar.ogg")
            }
            challenge(id = 581000393, lessonId = 12524, type = ChallengeType.SELECT, question = "Which word means 'to renounce'?", orderIndex = 9) {
                option(id = 1450000779, text = "barba", correct = false, audioSrc = "asset:///audio/es/vocab_barba.ogg")
                option(id = 1450000780, text = "pistola", correct = false, audioSrc = "asset:///audio/es/vocab_pistola.ogg")
                option(id = 1450000781, text = "renunciar", correct = true, audioSrc = "asset:///audio/es/vocab_renunciar.ogg")
            }
            challenge(id = 581000394, lessonId = 12524, type = ChallengeType.SELECT, question = "Which word means 'beard'?", orderIndex = 10) {
                option(id = 1450000782, text = "barba", correct = true, audioSrc = "asset:///audio/es/vocab_barba.ogg")
                option(id = 1450000783, text = "pistola", correct = false, audioSrc = "asset:///audio/es/vocab_pistola.ogg")
                option(id = 1450000784, text = "renunciar", correct = false, audioSrc = "asset:///audio/es/vocab_renunciar.ogg")
            }
            challenge(id = 581000395, lessonId = 12524, type = ChallengeType.SELECT, question = "Which word means 'to pass away'?", orderIndex = 11) {
                option(id = 1450000785, text = "fallecer", correct = true, audioSrc = "asset:///audio/es/vocab_fallecer.ogg")
                option(id = 1450000786, text = "pistola", correct = false, audioSrc = "asset:///audio/es/vocab_pistola.ogg")
                option(id = 1450000787, text = "renunciar", correct = false, audioSrc = "asset:///audio/es/vocab_renunciar.ogg")
            }
            challenge(id = 581000396, lessonId = 12524, type = ChallengeType.SELECT, question = "Which word means 'to reduce'?", orderIndex = 12) {
                option(id = 1450000788, text = "pistola", correct = false, audioSrc = "asset:///audio/es/vocab_pistola.ogg")
                option(id = 1450000789, text = "reducir", correct = true, audioSrc = "asset:///audio/es/vocab_reducir.ogg")
                option(id = 1450000790, text = "renunciar", correct = false, audioSrc = "asset:///audio/es/vocab_renunciar.ogg")
            }
            challenge(id = 581000397, lessonId = 12524, type = ChallengeType.SELECT, question = "Which word means 'to watch'?", orderIndex = 13) {
                option(id = 1450000791, text = "pistola", correct = false, audioSrc = "asset:///audio/es/vocab_pistola.ogg")
                option(id = 1450000792, text = "renunciar", correct = false, audioSrc = "asset:///audio/es/vocab_renunciar.ogg")
                option(id = 1450000793, text = "velar", correct = true, audioSrc = "asset:///audio/es/vocab_velar.ogg")
            }
            challenge(id = 581000398, lessonId = 12524, type = ChallengeType.SELECT, question = "Which word means 'to aggregate'?", orderIndex = 14) {
                option(id = 1450000794, text = "agregar", correct = true, audioSrc = "asset:///audio/es/vocab_agregar.ogg")
                option(id = 1450000795, text = "pistola", correct = false, audioSrc = "asset:///audio/es/vocab_pistola.ogg")
                option(id = 1450000796, text = "renunciar", correct = false, audioSrc = "asset:///audio/es/vocab_renunciar.ogg")
            }
            challenge(id = 581000399, lessonId = 12524, type = ChallengeType.SELECT, question = "Which word means 'authority'?", orderIndex = 15) {
                option(id = 1450000797, text = "autoridad", correct = true, audioSrc = "asset:///audio/es/vocab_autoridad.ogg")
                option(id = 1450000798, text = "pistola", correct = false, audioSrc = "asset:///audio/es/vocab_pistola.ogg")
                option(id = 1450000799, text = "renunciar", correct = false, audioSrc = "asset:///audio/es/vocab_renunciar.ogg")
            }
            challenge(id = 581000400, lessonId = 12525, type = ChallengeType.STORY, question = "What do volunteers often gain?", orderIndex = 0, passageId = 930007) {
                option(id = 1450000800, text = "A sense of usefulness and new neighbours", correct = true)
                option(id = 1450000801, text = "A large salary", correct = false)
                option(id = 1450000802, text = "Long paid holidays at coastal resorts every summer", correct = false)
            }
            challenge(id = 581000401, lessonId = 12525, type = ChallengeType.STORY, question = "What do experts say about volunteering?", orderIndex = 1, passageId = 930007) {
                option(id = 1450000803, text = "It should complement public responsibility", correct = true)
                option(id = 1450000804, text = "It should completely replace local public services", correct = false)
                option(id = 1450000805, text = "It is unnecessary in cities", correct = false)
            }
            challenge(id = 581000402, lessonId = 12525, type = ChallengeType.STORY, question = "What is essential to begin volunteering?", orderIndex = 2, passageId = 930007) {
                option(id = 1450000806, text = "Consistency and willingness to help", correct = true)
                option(id = 1450000807, text = "Previous professional experience", correct = false)
                option(id = 1450000808, text = "A university degree", correct = false)
            }
            challenge(id = 581000403, lessonId = 12525, type = ChallengeType.STORY, question = "What is science mainly described as?", orderIndex = 3, passageId = 930008) {
                option(id = 1450000809, text = "A way of thinking", correct = true)
                option(id = 1450000810, text = "A collection of isolated facts", correct = false)
                option(id = 1450000811, text = "A type of machine", correct = false)
            }
            challenge(id = 581000404, lessonId = 12525, type = ChallengeType.STORY, question = "What do scientists accept?", orderIndex = 4, passageId = 930008) {
                option(id = 1450000812, text = "The possibility of being wrong", correct = true)
                option(id = 1450000813, text = "That all opinions are equal", correct = false)
                option(id = 1450000814, text = "That data never change", correct = false)
            }
            challenge(id = 581000405, lessonId = 12525, type = ChallengeType.STORY, question = "What helps students become responsible?", orderIndex = 5, passageId = 930008) {
                option(id = 1450000815, text = "Learning to debate respectfully", correct = true)
                option(id = 1450000816, text = "Avoiding all questions", correct = false)
                option(id = 1450000817, text = "Memorising answers without evidence", correct = false)
            }
            challenge(id = 581001000, lessonId = 12525, type = ChallengeType.SELECT, question = "Complete: 'A pesar de la lluvia, ___ al parque.'", orderIndex = 6, heldOut = true, grammaticalFocus = "es.connectives", ruleText = "A pesar de takes a contrast outcome in the same sentence: seguimos yendo. sin embargo and por eso cannot follow the comma as the main verb phrase here.") {
                option(id = 1450002000, text = "salimos", correct = true)
                option(id = 1450002001, text = "sin embargo", correct = false, errorTag = "WRONG_FORM")
                option(id = 1450002002, text = "por eso", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 581001001, lessonId = 12525, type = ChallengeType.SELECT, question = "Complete: 'Le pedí que ___ el contrato antes del viernes.'", orderIndex = 7, heldOut = true, grammaticalFocus = "es.reported_speech.command", ruleText = "A past request (pedí que) uses the imperfect subjunctive: enviara. envía is present indicative, enviar is the infinitive, and enviaras is tú.") {
                option(id = 1450002004, text = "enviara", correct = true)
                option(id = 1450002005, text = "envía", correct = false, errorTag = "WRONG_TENSE")
                option(id = 1450002006, text = "enviar", correct = false, errorTag = "WRONG_FORM")
                option(id = 1450002007, text = "enviaras", correct = false, errorTag = "WRONG_PERSON")
            }
            passage(id = 930007, title = "El voluntariado y la comunidad", body = "El voluntariado es una de las formas más valiosas de participar en la vida de una comunidad. Cada semana, miles de personas dedican parte de su tiempo libre a acompañar a personas mayores, cuidar jardines públicos, enseñar a leer a niños o colaborar en bancos de alimentos. Aunque muchas veces no reciben dinero a cambio, obtienen algo igualmente importante: la satisfacción de sentirse útiles y de conocer a vecinos que, de otro modo, quizá nunca habrían conocido. Además, el trabajo voluntario fortalece los lazos sociales. Cuando varias generaciones comparten una misma actividad, aprenden a escucharse y a valorar puntos de vista diferentes. Las asociaciones locales suelen subrayar que no hace falta una gran experiencia previa para empezar; lo esencial es la constancia y la disposición a colaborar. En momentos difíciles, como una catástrofe natural o una crisis económica, la solidaridad de los voluntarios resulta especialmente importante. Sin embargo, los expertos advierten de que el voluntariado no debe sustituir la responsabilidad de las instituciones públicas, sino complementarla. Si cada persona aporta aunque sea una hora al mes, el efecto colectivo será enorme y las ciudades serán más humanas, más seguras y más acogedoras para todos.", orderIndex = 0, lessonId = 12525, audioSrc = "asset:///audio/es/passage_930007.ogg")
            passage(id = 930008, title = "La ciencia y el pensamiento crítico", body = "La ciencia no es solamente un conjunto de datos y fórmulas; es sobre todo una manera de pensar. Ante una noticia sorprendente o una promesa milagrosa, el pensamiento crítico invita a preguntar quién lo afirma, qué pruebas existen y cómo se han obtenido. Este hábito resulta cada vez más necesario en la era de internet, cuando una misma información puede difundirse en segundos por miles de dispositivos. Los científicos utilizan la observación, la experimentación y la revisión de los resultados para comprobar sus hipótesis. También aceptan la posibilidad de equivocarse, porque reconocer un error es una parte valiosa del proceso. En la vida diaria, aplicar esta actitud no significa desconfiar de todo, sino distinguir entre una opinión y una evidencia comprobada. Por ejemplo, antes de compartir un consejo sobre salud, conviene comprobar si procede de una institución reconocida o de una fuente fiable. Las escuelas que enseñan a debatir con respeto fomentan estudiantes más curiosos y responsables. Una sociedad que valora la educación científica está mejor preparada para afrontar retos como el cambio climático, las enfermedades o las nuevas tecnologías. En definitiva, aprender a hacerse buenas preguntas protege nuestra libertad de criterio y nos permite colaborar en decisiones colectivas con mayor confianza.", orderIndex = 1, lessonId = 12525, audioSrc = "asset:///audio/es/passage_930008.ogg")
        },
        unit(id = 55, courseId = 1, title = "Unit 22: Spanish B2 Vocabulary IV", description = "Community, critical thinking, memory and everyday life at B2 level", orderIndex = 21) {
            lesson(id = 12526, title = "Vocabulary: milagro - acostumbrar", orderIndex = 0)
            lesson(id = 12527, title = "Vocabulary: automóvil - canto", orderIndex = 1)
            lesson(id = 12528, title = "Vocabulary: instrumento - término", orderIndex = 2)
            lesson(id = 12529, title = "Vocabulary: estupidez - masa", orderIndex = 3)
            lesson(id = 12530, title = "Vocabulary: nacimiento - adivinar", orderIndex = 4)
            lesson(id = 12531, title = "Vocabulary: trago - abundar", orderIndex = 5)
            lesson(id = 12532, title = "Vocabulary: adolescente - democracia", orderIndex = 6)
            lesson(id = 12533, title = "Vocabulary: esquiar - aparato", orderIndex = 7)
            lesson(id = 12534, title = "Vocabulary: juicio - retraso", orderIndex = 8)
            lesson(id = 12535, title = "Vocabulary: santo - propiedad", orderIndex = 9)
            lesson(id = 12536, title = "Vocabulary: soplar - turista", orderIndex = 10)
            lesson(id = 12537, title = "Vocabulary: cajón - bordo", orderIndex = 11)
            lesson(id = 12538, title = "Vocabulary: desafortunadamente - comportar", orderIndex = 12)
            lesson(id = 12539, title = "Vocabulary: escritura - frecuentemente", orderIndex = 13)
            lesson(id = 12540, title = "Vocabulary: incidente - sembrar", orderIndex = 14)
            lesson(id = 12541, title = "Vocabulary: únicamente - demanda", orderIndex = 15)
            lesson(id = 12542, title = "Vocabulary: hartar - leyenda", orderIndex = 16)
            lesson(id = 12543, title = "Vocabulary: mosquito - cachorro", orderIndex = 17)
            lesson(id = 12544, title = "Vocabulary: cocinero - aclarar", orderIndex = 18)
            lesson(id = 12545, title = "Vocabulary: campaña - piloto", orderIndex = 19)
            lesson(id = 12546, title = "Vocabulary: rata - tallar", orderIndex = 20)
            lesson(id = 12547, title = "Vocabulary: combustible - traicionar", orderIndex = 21)
            lesson(id = 12548, title = "Vocabulary: belén - porqué", orderIndex = 22)
            lesson(id = 12549, title = "Vocabulary: sencillamente - mate", orderIndex = 23)
            lesson(id = 12550, title = "Vocabulary: murciélago - rodear", orderIndex = 24)
            lesson(id = 12551, title = "Reading: El arte de negociar", orderIndex = 25)
            challenge(id = 581000406, lessonId = 12526, type = ChallengeType.INTRO, question = "miracle", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("milagro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("milagro")) {
                option(id = 1450000818, text = "milagro", correct = true, audioSrc = "asset:///audio/es/vocab_milagro.ogg")
            }
            challenge(id = 581000407, lessonId = 12526, type = ChallengeType.INTRO, question = "side", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("vera"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vera")) {
                option(id = 1450000819, text = "vera", correct = true, audioSrc = "asset:///audio/es/vocab_vera.ogg")
            }
            challenge(id = 581000408, lessonId = 12526, type = ChallengeType.INTRO, question = "march", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("marcha"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("marcha")) {
                option(id = 1450000820, text = "marcha", correct = true, audioSrc = "asset:///audio/es/vocab_marcha.ogg")
            }
            challenge(id = 581000409, lessonId = 12526, type = ChallengeType.INTRO, question = "fight", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("pelea"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pelea")) {
                option(id = 1450000821, text = "pelea", correct = true, audioSrc = "asset:///audio/es/vocab_pelea.ogg")
            }
            challenge(id = 581000410, lessonId = 12526, type = ChallengeType.INTRO, question = "recently", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("recientemente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("recientemente")) {
                option(id = 1450000822, text = "recientemente", correct = true, audioSrc = "asset:///audio/es/vocab_recientemente.ogg")
            }
            challenge(id = 581000411, lessonId = 12526, type = ChallengeType.INTRO, question = "directly", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("directamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("directamente")) {
                option(id = 1450000823, text = "directamente", correct = true, audioSrc = "asset:///audio/es/vocab_directamente.ogg")
            }
            challenge(id = 581000412, lessonId = 12526, type = ChallengeType.INTRO, question = "event", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("evento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("evento")) {
                option(id = 1450000824, text = "evento", correct = true, audioSrc = "asset:///audio/es/vocab_evento.ogg")
            }
            challenge(id = 581000413, lessonId = 12526, type = ChallengeType.INTRO, question = "accustom", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("acostumbrar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("acostumbrar")) {
                option(id = 1450000825, text = "acostumbrar", correct = true, audioSrc = "asset:///audio/es/vocab_acostumbrar.ogg")
            }
            challenge(id = 581000414, lessonId = 12526, type = ChallengeType.SELECT, question = "Which word means 'miracle'?", orderIndex = 8) {
                option(id = 1450000826, text = "marcha", correct = false, audioSrc = "asset:///audio/es/vocab_marcha.ogg")
                option(id = 1450000827, text = "milagro", correct = true, audioSrc = "asset:///audio/es/vocab_milagro.ogg")
                option(id = 1450000828, text = "vera", correct = false, audioSrc = "asset:///audio/es/vocab_vera.ogg")
            }
            challenge(id = 581000415, lessonId = 12526, type = ChallengeType.SELECT, question = "Which word means 'side'?", orderIndex = 9) {
                option(id = 1450000829, text = "marcha", correct = false, audioSrc = "asset:///audio/es/vocab_marcha.ogg")
                option(id = 1450000830, text = "milagro", correct = false, audioSrc = "asset:///audio/es/vocab_milagro.ogg")
                option(id = 1450000831, text = "vera", correct = true, audioSrc = "asset:///audio/es/vocab_vera.ogg")
            }
            challenge(id = 581000416, lessonId = 12526, type = ChallengeType.SELECT, question = "Which word means 'march'?", orderIndex = 10) {
                option(id = 1450000832, text = "marcha", correct = true, audioSrc = "asset:///audio/es/vocab_marcha.ogg")
                option(id = 1450000833, text = "milagro", correct = false, audioSrc = "asset:///audio/es/vocab_milagro.ogg")
                option(id = 1450000834, text = "vera", correct = false, audioSrc = "asset:///audio/es/vocab_vera.ogg")
            }
            challenge(id = 581000417, lessonId = 12526, type = ChallengeType.SELECT, question = "Which word means 'fight'?", orderIndex = 11) {
                option(id = 1450000835, text = "milagro", correct = false, audioSrc = "asset:///audio/es/vocab_milagro.ogg")
                option(id = 1450000836, text = "pelea", correct = true, audioSrc = "asset:///audio/es/vocab_pelea.ogg")
                option(id = 1450000837, text = "vera", correct = false, audioSrc = "asset:///audio/es/vocab_vera.ogg")
            }
            challenge(id = 581000418, lessonId = 12526, type = ChallengeType.SELECT, question = "Which word means 'recently'?", orderIndex = 12) {
                option(id = 1450000838, text = "milagro", correct = false, audioSrc = "asset:///audio/es/vocab_milagro.ogg")
                option(id = 1450000839, text = "recientemente", correct = true, audioSrc = "asset:///audio/es/vocab_recientemente.ogg")
                option(id = 1450000840, text = "vera", correct = false, audioSrc = "asset:///audio/es/vocab_vera.ogg")
            }
            challenge(id = 581000419, lessonId = 12526, type = ChallengeType.SELECT, question = "Which word means 'directly'?", orderIndex = 13) {
                option(id = 1450000841, text = "directamente", correct = true, audioSrc = "asset:///audio/es/vocab_directamente.ogg")
                option(id = 1450000842, text = "milagro", correct = false, audioSrc = "asset:///audio/es/vocab_milagro.ogg")
                option(id = 1450000843, text = "vera", correct = false, audioSrc = "asset:///audio/es/vocab_vera.ogg")
            }
            challenge(id = 581000420, lessonId = 12526, type = ChallengeType.SELECT, question = "Which word means 'event'?", orderIndex = 14) {
                option(id = 1450000844, text = "evento", correct = true, audioSrc = "asset:///audio/es/vocab_evento.ogg")
                option(id = 1450000845, text = "milagro", correct = false, audioSrc = "asset:///audio/es/vocab_milagro.ogg")
                option(id = 1450000846, text = "vera", correct = false, audioSrc = "asset:///audio/es/vocab_vera.ogg")
            }
            challenge(id = 581000421, lessonId = 12526, type = ChallengeType.SELECT, question = "Which word means 'accustom'?", orderIndex = 15) {
                option(id = 1450000847, text = "acostumbrar", correct = true, audioSrc = "asset:///audio/es/vocab_acostumbrar.ogg")
                option(id = 1450000848, text = "milagro", correct = false, audioSrc = "asset:///audio/es/vocab_milagro.ogg")
                option(id = 1450000849, text = "vera", correct = false, audioSrc = "asset:///audio/es/vocab_vera.ogg")
            }
            challenge(id = 581000422, lessonId = 12527, type = ChallengeType.INTRO, question = "automobile", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("automóvil"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("automóvil")) {
                option(id = 1450000850, text = "automóvil", correct = true, audioSrc = "asset:///audio/es/vocab_automoovil.ogg")
            }
            challenge(id = 581000423, lessonId = 12527, type = ChallengeType.INTRO, question = "cigarette", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("cigarrillo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cigarrillo")) {
                option(id = 1450000851, text = "cigarrillo", correct = true, audioSrc = "asset:///audio/es/vocab_cigarrillo.ogg")
            }
            challenge(id = 581000424, lessonId = 12527, type = ChallengeType.INTRO, question = "faith", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("fe"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fe")) {
                option(id = 1450000852, text = "fe", correct = true, audioSrc = "asset:///audio/es/vocab_fe.ogg")
            }
            challenge(id = 581000425, lessonId = 12527, type = ChallengeType.INTRO, question = "kitten", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("gatito"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gatito")) {
                option(id = 1450000853, text = "gatito", correct = true, audioSrc = "asset:///audio/es/vocab_gatito.ogg")
            }
            challenge(id = 581000426, lessonId = 12527, type = ChallengeType.INTRO, question = "pastime", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("pasatiempo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pasatiempo")) {
                option(id = 1450000854, text = "pasatiempo", correct = true, audioSrc = "asset:///audio/es/vocab_pasatiempo.ogg")
            }
            challenge(id = 581000427, lessonId = 12527, type = ChallengeType.INTRO, question = "to bite", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("morder"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("morder")) {
                option(id = 1450000855, text = "morder", correct = true, audioSrc = "asset:///audio/es/vocab_morder.ogg")
            }
            challenge(id = 581000428, lessonId = 12527, type = ChallengeType.INTRO, question = "traffic light", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("semáforo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("semáforo")) {
                option(id = 1450000856, text = "semáforo", correct = true, audioSrc = "asset:///audio/es/vocab_semaaforo.ogg")
            }
            challenge(id = 581000429, lessonId = 12527, type = ChallengeType.INTRO, question = "singing", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("canto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("canto")) {
                option(id = 1450000857, text = "canto", correct = true, audioSrc = "asset:///audio/es/vocab_canto.ogg")
            }
            challenge(id = 581000430, lessonId = 12527, type = ChallengeType.SELECT, question = "Which word means 'automobile'?", orderIndex = 8) {
                option(id = 1450000858, text = "automóvil", correct = true, audioSrc = "asset:///audio/es/vocab_automoovil.ogg")
                option(id = 1450000859, text = "cigarrillo", correct = false, audioSrc = "asset:///audio/es/vocab_cigarrillo.ogg")
                option(id = 1450000860, text = "fe", correct = false, audioSrc = "asset:///audio/es/vocab_fe.ogg")
            }
            challenge(id = 581000431, lessonId = 12527, type = ChallengeType.SELECT, question = "Which word means 'cigarette'?", orderIndex = 9) {
                option(id = 1450000861, text = "automóvil", correct = false, audioSrc = "asset:///audio/es/vocab_automoovil.ogg")
                option(id = 1450000862, text = "cigarrillo", correct = true, audioSrc = "asset:///audio/es/vocab_cigarrillo.ogg")
                option(id = 1450000863, text = "fe", correct = false, audioSrc = "asset:///audio/es/vocab_fe.ogg")
            }
            challenge(id = 581000432, lessonId = 12527, type = ChallengeType.SELECT, question = "Which word means 'faith'?", orderIndex = 10) {
                option(id = 1450000864, text = "automóvil", correct = false, audioSrc = "asset:///audio/es/vocab_automoovil.ogg")
                option(id = 1450000865, text = "cigarrillo", correct = false, audioSrc = "asset:///audio/es/vocab_cigarrillo.ogg")
                option(id = 1450000866, text = "fe", correct = true, audioSrc = "asset:///audio/es/vocab_fe.ogg")
            }
            challenge(id = 581000433, lessonId = 12527, type = ChallengeType.SELECT, question = "Which word means 'kitten'?", orderIndex = 11) {
                option(id = 1450000867, text = "automóvil", correct = false, audioSrc = "asset:///audio/es/vocab_automoovil.ogg")
                option(id = 1450000868, text = "cigarrillo", correct = false, audioSrc = "asset:///audio/es/vocab_cigarrillo.ogg")
                option(id = 1450000869, text = "gatito", correct = true, audioSrc = "asset:///audio/es/vocab_gatito.ogg")
            }
            challenge(id = 581000434, lessonId = 12527, type = ChallengeType.SELECT, question = "Which word means 'pastime'?", orderIndex = 12) {
                option(id = 1450000870, text = "automóvil", correct = false, audioSrc = "asset:///audio/es/vocab_automoovil.ogg")
                option(id = 1450000871, text = "cigarrillo", correct = false, audioSrc = "asset:///audio/es/vocab_cigarrillo.ogg")
                option(id = 1450000872, text = "pasatiempo", correct = true, audioSrc = "asset:///audio/es/vocab_pasatiempo.ogg")
            }
            challenge(id = 581000435, lessonId = 12527, type = ChallengeType.SELECT, question = "Which word means 'to bite'?", orderIndex = 13) {
                option(id = 1450000873, text = "automóvil", correct = false, audioSrc = "asset:///audio/es/vocab_automoovil.ogg")
                option(id = 1450000874, text = "cigarrillo", correct = false, audioSrc = "asset:///audio/es/vocab_cigarrillo.ogg")
                option(id = 1450000875, text = "morder", correct = true, audioSrc = "asset:///audio/es/vocab_morder.ogg")
            }
            challenge(id = 581000436, lessonId = 12527, type = ChallengeType.SELECT, question = "Which word means 'traffic light'?", orderIndex = 14) {
                option(id = 1450000876, text = "automóvil", correct = false, audioSrc = "asset:///audio/es/vocab_automoovil.ogg")
                option(id = 1450000877, text = "cigarrillo", correct = false, audioSrc = "asset:///audio/es/vocab_cigarrillo.ogg")
                option(id = 1450000878, text = "semáforo", correct = true, audioSrc = "asset:///audio/es/vocab_semaaforo.ogg")
            }
            challenge(id = 581000437, lessonId = 12527, type = ChallengeType.SELECT, question = "Which word means 'singing'?", orderIndex = 15) {
                option(id = 1450000879, text = "automóvil", correct = false, audioSrc = "asset:///audio/es/vocab_automoovil.ogg")
                option(id = 1450000880, text = "canto", correct = true, audioSrc = "asset:///audio/es/vocab_canto.ogg")
                option(id = 1450000881, text = "cigarrillo", correct = false, audioSrc = "asset:///audio/es/vocab_cigarrillo.ogg")
            }
            challenge(id = 581000438, lessonId = 12528, type = ChallengeType.INTRO, question = "instrument", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("instrumento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("instrumento")) {
                option(id = 1450000882, text = "instrumento", correct = true, audioSrc = "asset:///audio/es/vocab_instrumento.ogg")
            }
            challenge(id = 581000439, lessonId = 12528, type = ChallengeType.INTRO, question = "madness", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("locura"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("locura")) {
                option(id = 1450000883, text = "locura", correct = true, audioSrc = "asset:///audio/es/vocab_locura.ogg")
            }
            challenge(id = 581000440, lessonId = 12528, type = ChallengeType.INTRO, question = "edge", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("borde"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("borde")) {
                option(id = 1450000884, text = "borde", correct = true, audioSrc = "asset:///audio/es/vocab_borde.ogg")
            }
            challenge(id = 581000441, lessonId = 12528, type = ChallengeType.INTRO, question = "network", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("cadena"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cadena")) {
                option(id = 1450000885, text = "cadena", correct = true, audioSrc = "asset:///audio/es/vocab_cadena.ogg")
            }
            challenge(id = 581000442, lessonId = 12528, type = ChallengeType.INTRO, question = "colleague", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("colega"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("colega")) {
                option(id = 1450000886, text = "colega", correct = true, audioSrc = "asset:///audio/es/vocab_colega.ogg")
            }
            challenge(id = 581000443, lessonId = 12528, type = ChallengeType.INTRO, question = "cure", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("cura"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cura")) {
                option(id = 1450000887, text = "cura", correct = true, audioSrc = "asset:///audio/es/vocab_cura.ogg")
            }
            challenge(id = 581000444, lessonId = 12528, type = ChallengeType.INTRO, question = "electricity", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("electricidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("electricidad")) {
                option(id = 1450000888, text = "electricidad", correct = true, audioSrc = "asset:///audio/es/vocab_electricidad.ogg")
            }
            challenge(id = 581000445, lessonId = 12528, type = ChallengeType.INTRO, question = "place", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("término"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("término")) {
                option(id = 1450000889, text = "término", correct = true, audioSrc = "asset:///audio/es/vocab_teermino.ogg")
            }
            challenge(id = 581000446, lessonId = 12528, type = ChallengeType.SELECT, question = "Which word means 'instrument'?", orderIndex = 8) {
                option(id = 1450000890, text = "borde", correct = false, audioSrc = "asset:///audio/es/vocab_borde.ogg")
                option(id = 1450000891, text = "instrumento", correct = true, audioSrc = "asset:///audio/es/vocab_instrumento.ogg")
                option(id = 1450000892, text = "locura", correct = false, audioSrc = "asset:///audio/es/vocab_locura.ogg")
            }
            challenge(id = 581000447, lessonId = 12528, type = ChallengeType.SELECT, question = "Which word means 'madness'?", orderIndex = 9) {
                option(id = 1450000893, text = "borde", correct = false, audioSrc = "asset:///audio/es/vocab_borde.ogg")
                option(id = 1450000894, text = "instrumento", correct = false, audioSrc = "asset:///audio/es/vocab_instrumento.ogg")
                option(id = 1450000895, text = "locura", correct = true, audioSrc = "asset:///audio/es/vocab_locura.ogg")
            }
            challenge(id = 581000448, lessonId = 12528, type = ChallengeType.SELECT, question = "Which word means 'edge'?", orderIndex = 10) {
                option(id = 1450000896, text = "borde", correct = true, audioSrc = "asset:///audio/es/vocab_borde.ogg")
                option(id = 1450000897, text = "instrumento", correct = false, audioSrc = "asset:///audio/es/vocab_instrumento.ogg")
                option(id = 1450000898, text = "locura", correct = false, audioSrc = "asset:///audio/es/vocab_locura.ogg")
            }
            challenge(id = 581000449, lessonId = 12528, type = ChallengeType.SELECT, question = "Which word means 'network'?", orderIndex = 11) {
                option(id = 1450000899, text = "cadena", correct = true, audioSrc = "asset:///audio/es/vocab_cadena.ogg")
                option(id = 1450000900, text = "instrumento", correct = false, audioSrc = "asset:///audio/es/vocab_instrumento.ogg")
                option(id = 1450000901, text = "locura", correct = false, audioSrc = "asset:///audio/es/vocab_locura.ogg")
            }
            challenge(id = 581000450, lessonId = 12528, type = ChallengeType.SELECT, question = "Which word means 'colleague'?", orderIndex = 12) {
                option(id = 1450000902, text = "colega", correct = true, audioSrc = "asset:///audio/es/vocab_colega.ogg")
                option(id = 1450000903, text = "instrumento", correct = false, audioSrc = "asset:///audio/es/vocab_instrumento.ogg")
                option(id = 1450000904, text = "locura", correct = false, audioSrc = "asset:///audio/es/vocab_locura.ogg")
            }
            challenge(id = 581000451, lessonId = 12528, type = ChallengeType.SELECT, question = "Which word means 'cure'?", orderIndex = 13) {
                option(id = 1450000905, text = "cura", correct = true, audioSrc = "asset:///audio/es/vocab_cura.ogg")
                option(id = 1450000906, text = "instrumento", correct = false, audioSrc = "asset:///audio/es/vocab_instrumento.ogg")
                option(id = 1450000907, text = "locura", correct = false, audioSrc = "asset:///audio/es/vocab_locura.ogg")
            }
            challenge(id = 581000452, lessonId = 12528, type = ChallengeType.SELECT, question = "Which word means 'electricity'?", orderIndex = 14) {
                option(id = 1450000908, text = "electricidad", correct = true, audioSrc = "asset:///audio/es/vocab_electricidad.ogg")
                option(id = 1450000909, text = "instrumento", correct = false, audioSrc = "asset:///audio/es/vocab_instrumento.ogg")
                option(id = 1450000910, text = "locura", correct = false, audioSrc = "asset:///audio/es/vocab_locura.ogg")
            }
            challenge(id = 581000453, lessonId = 12528, type = ChallengeType.SELECT, question = "Which word means 'place'?", orderIndex = 15) {
                option(id = 1450000911, text = "instrumento", correct = false, audioSrc = "asset:///audio/es/vocab_instrumento.ogg")
                option(id = 1450000912, text = "locura", correct = false, audioSrc = "asset:///audio/es/vocab_locura.ogg")
                option(id = 1450000913, text = "término", correct = true, audioSrc = "asset:///audio/es/vocab_teermino.ogg")
            }
            challenge(id = 581000454, lessonId = 12529, type = ChallengeType.INTRO, question = "stupidity", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("estupidez"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("estupidez")) {
                option(id = 1450000914, text = "estupidez", correct = true, audioSrc = "asset:///audio/es/vocab_estupidez.ogg")
            }
            challenge(id = 581000455, lessonId = 12529, type = ChallengeType.INTRO, question = "can", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("lata"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("lata")) {
                option(id = 1450000915, text = "lata", correct = true, audioSrc = "asset:///audio/es/vocab_lata.ogg")
            }
            challenge(id = 581000456, lessonId = 12529, type = ChallengeType.INTRO, question = "to solve", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("solucionar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("solucionar")) {
                option(id = 1450000916, text = "solucionar", correct = true, audioSrc = "asset:///audio/es/vocab_solucionar.ogg")
            }
            challenge(id = 581000457, lessonId = 12529, type = ChallengeType.INTRO, question = "to sink", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("hundir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("hundir")) {
                option(id = 1450000917, text = "hundir", correct = true, audioSrc = "asset:///audio/es/vocab_hundir.ogg")
            }
            challenge(id = 581000458, lessonId = 12529, type = ChallengeType.INTRO, question = "to read", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("rezar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("rezar")) {
                option(id = 1450000918, text = "rezar", correct = true, audioSrc = "asset:///audio/es/vocab_rezar.ogg")
            }
            challenge(id = 581000459, lessonId = 12529, type = ChallengeType.INTRO, question = "to defend", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("defender"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("defender")) {
                option(id = 1450000919, text = "defender", correct = true, audioSrc = "asset:///audio/es/vocab_defender.ogg")
            }
            challenge(id = 581000460, lessonId = 12529, type = ChallengeType.INTRO, question = "circumstance", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("circunstancia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("circunstancia")) {
                option(id = 1450000920, text = "circunstancia", correct = true, audioSrc = "asset:///audio/es/vocab_circunstancia.ogg")
            }
            challenge(id = 581000461, lessonId = 12529, type = ChallengeType.INTRO, question = "dough", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("masa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("masa")) {
                option(id = 1450000921, text = "masa", correct = true, audioSrc = "asset:///audio/es/vocab_masa.ogg")
            }
            challenge(id = 581000462, lessonId = 12529, type = ChallengeType.SELECT, question = "Which word means 'stupidity'?", orderIndex = 8) {
                option(id = 1450000922, text = "estupidez", correct = true, audioSrc = "asset:///audio/es/vocab_estupidez.ogg")
                option(id = 1450000923, text = "lata", correct = false, audioSrc = "asset:///audio/es/vocab_lata.ogg")
                option(id = 1450000924, text = "solucionar", correct = false, audioSrc = "asset:///audio/es/vocab_solucionar.ogg")
            }
            challenge(id = 581000463, lessonId = 12529, type = ChallengeType.SELECT, question = "Which word means 'can'?", orderIndex = 9) {
                option(id = 1450000925, text = "estupidez", correct = false, audioSrc = "asset:///audio/es/vocab_estupidez.ogg")
                option(id = 1450000926, text = "lata", correct = true, audioSrc = "asset:///audio/es/vocab_lata.ogg")
                option(id = 1450000927, text = "solucionar", correct = false, audioSrc = "asset:///audio/es/vocab_solucionar.ogg")
            }
            challenge(id = 581000464, lessonId = 12529, type = ChallengeType.SELECT, question = "Which word means 'to solve'?", orderIndex = 10) {
                option(id = 1450000928, text = "estupidez", correct = false, audioSrc = "asset:///audio/es/vocab_estupidez.ogg")
                option(id = 1450000929, text = "lata", correct = false, audioSrc = "asset:///audio/es/vocab_lata.ogg")
                option(id = 1450000930, text = "solucionar", correct = true, audioSrc = "asset:///audio/es/vocab_solucionar.ogg")
            }
            challenge(id = 581000465, lessonId = 12529, type = ChallengeType.SELECT, question = "Which word means 'to sink'?", orderIndex = 11) {
                option(id = 1450000931, text = "estupidez", correct = false, audioSrc = "asset:///audio/es/vocab_estupidez.ogg")
                option(id = 1450000932, text = "hundir", correct = true, audioSrc = "asset:///audio/es/vocab_hundir.ogg")
                option(id = 1450000933, text = "lata", correct = false, audioSrc = "asset:///audio/es/vocab_lata.ogg")
            }
            challenge(id = 581000466, lessonId = 12529, type = ChallengeType.SELECT, question = "Which word means 'to read'?", orderIndex = 12) {
                option(id = 1450000934, text = "estupidez", correct = false, audioSrc = "asset:///audio/es/vocab_estupidez.ogg")
                option(id = 1450000935, text = "lata", correct = false, audioSrc = "asset:///audio/es/vocab_lata.ogg")
                option(id = 1450000936, text = "rezar", correct = true, audioSrc = "asset:///audio/es/vocab_rezar.ogg")
            }
            challenge(id = 581000467, lessonId = 12529, type = ChallengeType.SELECT, question = "Which word means 'to defend'?", orderIndex = 13) {
                option(id = 1450000937, text = "defender", correct = true, audioSrc = "asset:///audio/es/vocab_defender.ogg")
                option(id = 1450000938, text = "estupidez", correct = false, audioSrc = "asset:///audio/es/vocab_estupidez.ogg")
                option(id = 1450000939, text = "lata", correct = false, audioSrc = "asset:///audio/es/vocab_lata.ogg")
            }
            challenge(id = 581000468, lessonId = 12529, type = ChallengeType.SELECT, question = "Which word means 'circumstance'?", orderIndex = 14) {
                option(id = 1450000940, text = "circunstancia", correct = true, audioSrc = "asset:///audio/es/vocab_circunstancia.ogg")
                option(id = 1450000941, text = "estupidez", correct = false, audioSrc = "asset:///audio/es/vocab_estupidez.ogg")
                option(id = 1450000942, text = "lata", correct = false, audioSrc = "asset:///audio/es/vocab_lata.ogg")
            }
            challenge(id = 581000469, lessonId = 12529, type = ChallengeType.SELECT, question = "Which word means 'dough'?", orderIndex = 15) {
                option(id = 1450000943, text = "estupidez", correct = false, audioSrc = "asset:///audio/es/vocab_estupidez.ogg")
                option(id = 1450000944, text = "lata", correct = false, audioSrc = "asset:///audio/es/vocab_lata.ogg")
                option(id = 1450000945, text = "masa", correct = true, audioSrc = "asset:///audio/es/vocab_masa.ogg")
            }
            challenge(id = 581000470, lessonId = 12530, type = ChallengeType.INTRO, question = "birth", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("nacimiento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("nacimiento")) {
                option(id = 1450000946, text = "nacimiento", correct = true, audioSrc = "asset:///audio/es/vocab_nacimiento.ogg")
            }
            challenge(id = 581000471, lessonId = 12530, type = ChallengeType.INTRO, question = "prince", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("príncipe"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("príncipe")) {
                option(id = 1450000947, text = "príncipe", correct = true, audioSrc = "asset:///audio/es/vocab_priincipe.ogg")
            }
            challenge(id = 581000472, lessonId = 12530, type = ChallengeType.INTRO, question = "dumb thing", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("tontería"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tontería")) {
                option(id = 1450000948, text = "tontería", correct = true, audioSrc = "asset:///audio/es/vocab_tonteriia.ogg")
            }
            challenge(id = 581000473, lessonId = 12530, type = ChallengeType.INTRO, question = "breath", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("aliento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aliento")) {
                option(id = 1450000949, text = "aliento", correct = true, audioSrc = "asset:///audio/es/vocab_aliento.ogg")
            }
            challenge(id = 581000474, lessonId = 12530, type = ChallengeType.INTRO, question = "still", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("aun"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aun")) {
                option(id = 1450000950, text = "aun", correct = true, audioSrc = "asset:///audio/es/vocab_aun.ogg")
            }
            challenge(id = 581000475, lessonId = 12530, type = ChallengeType.INTRO, question = "cockroach", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("cucaracha"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cucaracha")) {
                option(id = 1450000951, text = "cucaracha", correct = true, audioSrc = "asset:///audio/es/vocab_cucaracha.ogg")
            }
            challenge(id = 581000476, lessonId = 12530, type = ChallengeType.INTRO, question = "experiment", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("experimento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("experimento")) {
                option(id = 1450000952, text = "experimento", correct = true, audioSrc = "asset:///audio/es/vocab_experimento.ogg")
            }
            challenge(id = 581000477, lessonId = 12530, type = ChallengeType.INTRO, question = "to guess", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("adivinar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("adivinar")) {
                option(id = 1450000953, text = "adivinar", correct = true, audioSrc = "asset:///audio/es/vocab_adivinar.ogg")
            }
            challenge(id = 581000478, lessonId = 12530, type = ChallengeType.SELECT, question = "Which word means 'birth'?", orderIndex = 8) {
                option(id = 1450000954, text = "nacimiento", correct = true, audioSrc = "asset:///audio/es/vocab_nacimiento.ogg")
                option(id = 1450000955, text = "príncipe", correct = false, audioSrc = "asset:///audio/es/vocab_priincipe.ogg")
                option(id = 1450000956, text = "tontería", correct = false, audioSrc = "asset:///audio/es/vocab_tonteriia.ogg")
            }
            challenge(id = 581000479, lessonId = 12530, type = ChallengeType.SELECT, question = "Which word means 'prince'?", orderIndex = 9) {
                option(id = 1450000957, text = "nacimiento", correct = false, audioSrc = "asset:///audio/es/vocab_nacimiento.ogg")
                option(id = 1450000958, text = "príncipe", correct = true, audioSrc = "asset:///audio/es/vocab_priincipe.ogg")
                option(id = 1450000959, text = "tontería", correct = false, audioSrc = "asset:///audio/es/vocab_tonteriia.ogg")
            }
            challenge(id = 581000480, lessonId = 12530, type = ChallengeType.SELECT, question = "Which word means 'dumb thing'?", orderIndex = 10) {
                option(id = 1450000960, text = "nacimiento", correct = false, audioSrc = "asset:///audio/es/vocab_nacimiento.ogg")
                option(id = 1450000961, text = "príncipe", correct = false, audioSrc = "asset:///audio/es/vocab_priincipe.ogg")
                option(id = 1450000962, text = "tontería", correct = true, audioSrc = "asset:///audio/es/vocab_tonteriia.ogg")
            }
            challenge(id = 581000481, lessonId = 12530, type = ChallengeType.SELECT, question = "Which word means 'breath'?", orderIndex = 11) {
                option(id = 1450000963, text = "aliento", correct = true, audioSrc = "asset:///audio/es/vocab_aliento.ogg")
                option(id = 1450000964, text = "nacimiento", correct = false, audioSrc = "asset:///audio/es/vocab_nacimiento.ogg")
                option(id = 1450000965, text = "príncipe", correct = false, audioSrc = "asset:///audio/es/vocab_priincipe.ogg")
            }
            challenge(id = 581000482, lessonId = 12530, type = ChallengeType.SELECT, question = "Which word means 'still'?", orderIndex = 12) {
                option(id = 1450000966, text = "aun", correct = true, audioSrc = "asset:///audio/es/vocab_aun.ogg")
                option(id = 1450000967, text = "nacimiento", correct = false, audioSrc = "asset:///audio/es/vocab_nacimiento.ogg")
                option(id = 1450000968, text = "príncipe", correct = false, audioSrc = "asset:///audio/es/vocab_priincipe.ogg")
            }
            challenge(id = 581000483, lessonId = 12530, type = ChallengeType.SELECT, question = "Which word means 'cockroach'?", orderIndex = 13) {
                option(id = 1450000969, text = "cucaracha", correct = true, audioSrc = "asset:///audio/es/vocab_cucaracha.ogg")
                option(id = 1450000970, text = "nacimiento", correct = false, audioSrc = "asset:///audio/es/vocab_nacimiento.ogg")
                option(id = 1450000971, text = "príncipe", correct = false, audioSrc = "asset:///audio/es/vocab_priincipe.ogg")
            }
            challenge(id = 581000484, lessonId = 12530, type = ChallengeType.SELECT, question = "Which word means 'experiment'?", orderIndex = 14) {
                option(id = 1450000972, text = "experimento", correct = true, audioSrc = "asset:///audio/es/vocab_experimento.ogg")
                option(id = 1450000973, text = "nacimiento", correct = false, audioSrc = "asset:///audio/es/vocab_nacimiento.ogg")
                option(id = 1450000974, text = "príncipe", correct = false, audioSrc = "asset:///audio/es/vocab_priincipe.ogg")
            }
            challenge(id = 581000485, lessonId = 12530, type = ChallengeType.SELECT, question = "Which word means 'to guess'?", orderIndex = 15) {
                option(id = 1450000975, text = "adivinar", correct = true, audioSrc = "asset:///audio/es/vocab_adivinar.ogg")
                option(id = 1450000976, text = "nacimiento", correct = false, audioSrc = "asset:///audio/es/vocab_nacimiento.ogg")
                option(id = 1450000977, text = "príncipe", correct = false, audioSrc = "asset:///audio/es/vocab_priincipe.ogg")
            }
            challenge(id = 581000486, lessonId = 12531, type = ChallengeType.INTRO, question = "gulp", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("trago"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("trago")) {
                option(id = 1450000978, text = "trago", correct = true, audioSrc = "asset:///audio/es/vocab_trago.ogg")
            }
            challenge(id = 581000487, lessonId = 12531, type = ChallengeType.INTRO, question = "demon", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("demonio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("demonio")) {
                option(id = 1450000979, text = "demonio", correct = true, audioSrc = "asset:///audio/es/vocab_demonio.ogg")
            }
            challenge(id = 581000488, lessonId = 12531, type = ChallengeType.INTRO, question = "village", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("aldea"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aldea")) {
                option(id = 1450000980, text = "aldea", correct = true, audioSrc = "asset:///audio/es/vocab_aldea.ogg")
            }
            challenge(id = 581000489, lessonId = 12531, type = ChallengeType.INTRO, question = "alternative", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("alternativa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alternativa")) {
                option(id = 1450000981, text = "alternativa", correct = true, audioSrc = "asset:///audio/es/vocab_alternativa.ogg")
            }
            challenge(id = 581000490, lessonId = 12531, type = ChallengeType.INTRO, question = "donkey", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("burro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("burro")) {
                option(id = 1450000982, text = "burro", correct = true, audioSrc = "asset:///audio/es/vocab_burro.ogg")
            }
            challenge(id = 581000491, lessonId = 12531, type = ChallengeType.INTRO, question = "joke", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("chiste"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("chiste")) {
                option(id = 1450000983, text = "chiste", correct = true, audioSrc = "asset:///audio/es/vocab_chiste.ogg")
            }
            challenge(id = 581000492, lessonId = 12531, type = ChallengeType.INTRO, question = "certainly", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("ciertamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ciertamente")) {
                option(id = 1450000984, text = "ciertamente", correct = true, audioSrc = "asset:///audio/es/vocab_ciertamente.ogg")
            }
            challenge(id = 581000493, lessonId = 12531, type = ChallengeType.INTRO, question = "to abound", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("abundar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("abundar")) {
                option(id = 1450000985, text = "abundar", correct = true, audioSrc = "asset:///audio/es/vocab_abundar.ogg")
            }
            challenge(id = 581000494, lessonId = 12531, type = ChallengeType.SELECT, question = "Which word means 'gulp'?", orderIndex = 8) {
                option(id = 1450000986, text = "aldea", correct = false, audioSrc = "asset:///audio/es/vocab_aldea.ogg")
                option(id = 1450000987, text = "demonio", correct = false, audioSrc = "asset:///audio/es/vocab_demonio.ogg")
                option(id = 1450000988, text = "trago", correct = true, audioSrc = "asset:///audio/es/vocab_trago.ogg")
            }
            challenge(id = 581000495, lessonId = 12531, type = ChallengeType.SELECT, question = "Which word means 'demon'?", orderIndex = 9) {
                option(id = 1450000989, text = "aldea", correct = false, audioSrc = "asset:///audio/es/vocab_aldea.ogg")
                option(id = 1450000990, text = "demonio", correct = true, audioSrc = "asset:///audio/es/vocab_demonio.ogg")
                option(id = 1450000991, text = "trago", correct = false, audioSrc = "asset:///audio/es/vocab_trago.ogg")
            }
            challenge(id = 581000496, lessonId = 12531, type = ChallengeType.SELECT, question = "Which word means 'village'?", orderIndex = 10) {
                option(id = 1450000992, text = "aldea", correct = true, audioSrc = "asset:///audio/es/vocab_aldea.ogg")
                option(id = 1450000993, text = "demonio", correct = false, audioSrc = "asset:///audio/es/vocab_demonio.ogg")
                option(id = 1450000994, text = "trago", correct = false, audioSrc = "asset:///audio/es/vocab_trago.ogg")
            }
            challenge(id = 581000497, lessonId = 12531, type = ChallengeType.SELECT, question = "Which word means 'alternative'?", orderIndex = 11) {
                option(id = 1450000995, text = "alternativa", correct = true, audioSrc = "asset:///audio/es/vocab_alternativa.ogg")
                option(id = 1450000996, text = "demonio", correct = false, audioSrc = "asset:///audio/es/vocab_demonio.ogg")
                option(id = 1450000997, text = "trago", correct = false, audioSrc = "asset:///audio/es/vocab_trago.ogg")
            }
            challenge(id = 581000498, lessonId = 12531, type = ChallengeType.SELECT, question = "Which word means 'donkey'?", orderIndex = 12) {
                option(id = 1450000998, text = "burro", correct = true, audioSrc = "asset:///audio/es/vocab_burro.ogg")
                option(id = 1450000999, text = "demonio", correct = false, audioSrc = "asset:///audio/es/vocab_demonio.ogg")
                option(id = 1450001000, text = "trago", correct = false, audioSrc = "asset:///audio/es/vocab_trago.ogg")
            }
            challenge(id = 581000499, lessonId = 12531, type = ChallengeType.SELECT, question = "Which word means 'joke'?", orderIndex = 13) {
                option(id = 1450001001, text = "chiste", correct = true, audioSrc = "asset:///audio/es/vocab_chiste.ogg")
                option(id = 1450001002, text = "demonio", correct = false, audioSrc = "asset:///audio/es/vocab_demonio.ogg")
                option(id = 1450001003, text = "trago", correct = false, audioSrc = "asset:///audio/es/vocab_trago.ogg")
            }
            challenge(id = 581000500, lessonId = 12531, type = ChallengeType.SELECT, question = "Which word means 'certainly'?", orderIndex = 14) {
                option(id = 1450001004, text = "ciertamente", correct = true, audioSrc = "asset:///audio/es/vocab_ciertamente.ogg")
                option(id = 1450001005, text = "demonio", correct = false, audioSrc = "asset:///audio/es/vocab_demonio.ogg")
                option(id = 1450001006, text = "trago", correct = false, audioSrc = "asset:///audio/es/vocab_trago.ogg")
            }
            challenge(id = 581000501, lessonId = 12531, type = ChallengeType.SELECT, question = "Which word means 'to abound'?", orderIndex = 15) {
                option(id = 1450001007, text = "abundar", correct = true, audioSrc = "asset:///audio/es/vocab_abundar.ogg")
                option(id = 1450001008, text = "demonio", correct = false, audioSrc = "asset:///audio/es/vocab_demonio.ogg")
                option(id = 1450001009, text = "trago", correct = false, audioSrc = "asset:///audio/es/vocab_trago.ogg")
            }
            challenge(id = 581000502, lessonId = 12532, type = ChallengeType.INTRO, question = "adolescent", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("adolescente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("adolescente")) {
                option(id = 1450001010, text = "adolescente", correct = true, audioSrc = "asset:///audio/es/vocab_adolescente.ogg")
            }
            challenge(id = 581000503, lessonId = 12532, type = ChallengeType.INTRO, question = "threat", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("amenaza"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("amenaza")) {
                option(id = 1450001011, text = "amenaza", correct = true, audioSrc = "asset:///audio/es/vocab_amenaza.ogg")
            }
            challenge(id = 581000504, lessonId = 12532, type = ChallengeType.INTRO, question = "look", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("vistazo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vistazo")) {
                option(id = 1450001012, text = "vistazo", correct = true, audioSrc = "asset:///audio/es/vocab_vistazo.ogg")
            }
            challenge(id = 581000505, lessonId = 12532, type = ChallengeType.INTRO, question = "whale", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("ballena"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ballena")) {
                option(id = 1450001013, text = "ballena", correct = true, audioSrc = "asset:///audio/es/vocab_ballena.ogg")
            }
            challenge(id = 581000506, lessonId = 12532, type = ChallengeType.INTRO, question = "benefit", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("beneficio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("beneficio")) {
                option(id = 1450001014, text = "beneficio", correct = true, audioSrc = "asset:///audio/es/vocab_beneficio.ogg")
            }
            challenge(id = 581000507, lessonId = 12532, type = ChallengeType.INTRO, question = "concept", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("concepto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("concepto")) {
                option(id = 1450001015, text = "concepto", correct = true, audioSrc = "asset:///audio/es/vocab_concepto.ogg")
            }
            challenge(id = 581000508, lessonId = 12532, type = ChallengeType.INTRO, question = "correctly", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("correctamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("correctamente")) {
                option(id = 1450001016, text = "correctamente", correct = true, audioSrc = "asset:///audio/es/vocab_correctamente.ogg")
            }
            challenge(id = 581000509, lessonId = 12532, type = ChallengeType.INTRO, question = "democracy", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("democracia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("democracia")) {
                option(id = 1450001017, text = "democracia", correct = true, audioSrc = "asset:///audio/es/vocab_democracia.ogg")
            }
            challenge(id = 581000510, lessonId = 12532, type = ChallengeType.SELECT, question = "Which word means 'adolescent'?", orderIndex = 8) {
                option(id = 1450001018, text = "adolescente", correct = true, audioSrc = "asset:///audio/es/vocab_adolescente.ogg")
                option(id = 1450001019, text = "amenaza", correct = false, audioSrc = "asset:///audio/es/vocab_amenaza.ogg")
                option(id = 1450001020, text = "vistazo", correct = false, audioSrc = "asset:///audio/es/vocab_vistazo.ogg")
            }
            challenge(id = 581000511, lessonId = 12532, type = ChallengeType.SELECT, question = "Which word means 'threat'?", orderIndex = 9) {
                option(id = 1450001021, text = "adolescente", correct = false, audioSrc = "asset:///audio/es/vocab_adolescente.ogg")
                option(id = 1450001022, text = "amenaza", correct = true, audioSrc = "asset:///audio/es/vocab_amenaza.ogg")
                option(id = 1450001023, text = "vistazo", correct = false, audioSrc = "asset:///audio/es/vocab_vistazo.ogg")
            }
            challenge(id = 581000512, lessonId = 12532, type = ChallengeType.SELECT, question = "Which word means 'look'?", orderIndex = 10) {
                option(id = 1450001024, text = "adolescente", correct = false, audioSrc = "asset:///audio/es/vocab_adolescente.ogg")
                option(id = 1450001025, text = "amenaza", correct = false, audioSrc = "asset:///audio/es/vocab_amenaza.ogg")
                option(id = 1450001026, text = "vistazo", correct = true, audioSrc = "asset:///audio/es/vocab_vistazo.ogg")
            }
            challenge(id = 581000513, lessonId = 12532, type = ChallengeType.SELECT, question = "Which word means 'whale'?", orderIndex = 11) {
                option(id = 1450001027, text = "adolescente", correct = false, audioSrc = "asset:///audio/es/vocab_adolescente.ogg")
                option(id = 1450001028, text = "amenaza", correct = false, audioSrc = "asset:///audio/es/vocab_amenaza.ogg")
                option(id = 1450001029, text = "ballena", correct = true, audioSrc = "asset:///audio/es/vocab_ballena.ogg")
            }
            challenge(id = 581000514, lessonId = 12532, type = ChallengeType.SELECT, question = "Which word means 'benefit'?", orderIndex = 12) {
                option(id = 1450001030, text = "adolescente", correct = false, audioSrc = "asset:///audio/es/vocab_adolescente.ogg")
                option(id = 1450001031, text = "amenaza", correct = false, audioSrc = "asset:///audio/es/vocab_amenaza.ogg")
                option(id = 1450001032, text = "beneficio", correct = true, audioSrc = "asset:///audio/es/vocab_beneficio.ogg")
            }
            challenge(id = 581000515, lessonId = 12532, type = ChallengeType.SELECT, question = "Which word means 'concept'?", orderIndex = 13) {
                option(id = 1450001033, text = "adolescente", correct = false, audioSrc = "asset:///audio/es/vocab_adolescente.ogg")
                option(id = 1450001034, text = "amenaza", correct = false, audioSrc = "asset:///audio/es/vocab_amenaza.ogg")
                option(id = 1450001035, text = "concepto", correct = true, audioSrc = "asset:///audio/es/vocab_concepto.ogg")
            }
            challenge(id = 581000516, lessonId = 12532, type = ChallengeType.SELECT, question = "Which word means 'correctly'?", orderIndex = 14) {
                option(id = 1450001036, text = "adolescente", correct = false, audioSrc = "asset:///audio/es/vocab_adolescente.ogg")
                option(id = 1450001037, text = "amenaza", correct = false, audioSrc = "asset:///audio/es/vocab_amenaza.ogg")
                option(id = 1450001038, text = "correctamente", correct = true, audioSrc = "asset:///audio/es/vocab_correctamente.ogg")
            }
            challenge(id = 581000517, lessonId = 12532, type = ChallengeType.SELECT, question = "Which word means 'democracy'?", orderIndex = 15) {
                option(id = 1450001039, text = "adolescente", correct = false, audioSrc = "asset:///audio/es/vocab_adolescente.ogg")
                option(id = 1450001040, text = "amenaza", correct = false, audioSrc = "asset:///audio/es/vocab_amenaza.ogg")
                option(id = 1450001041, text = "democracia", correct = true, audioSrc = "asset:///audio/es/vocab_democracia.ogg")
            }
            challenge(id = 581000518, lessonId = 12533, type = ChallengeType.INTRO, question = "to ski", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("esquiar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("esquiar")) {
                option(id = 1450001042, text = "esquiar", correct = true, audioSrc = "asset:///audio/es/vocab_esquiar.ogg")
            }
            challenge(id = 581000519, lessonId = 12533, type = ChallengeType.INTRO, question = "entrance", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("ingreso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ingreso")) {
                option(id = 1450001043, text = "ingreso", correct = true, audioSrc = "asset:///audio/es/vocab_ingreso.ogg")
            }
            challenge(id = 581000520, lessonId = 12533, type = ChallengeType.INTRO, question = "command", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("mando"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mando")) {
                option(id = 1450001044, text = "mando", correct = true, audioSrc = "asset:///audio/es/vocab_mando.ogg")
            }
            challenge(id = 581000521, lessonId = 12533, type = ChallengeType.INTRO, question = "to catch", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("prender"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("prender")) {
                option(id = 1450001045, text = "prender", correct = true, audioSrc = "asset:///audio/es/vocab_prender.ogg")
            }
            challenge(id = 581000522, lessonId = 12533, type = ChallengeType.INTRO, question = "substance", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("sustancia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sustancia")) {
                option(id = 1450001046, text = "sustancia", correct = true, audioSrc = "asset:///audio/es/vocab_sustancia.ogg")
            }
            challenge(id = 581000523, lessonId = 12533, type = ChallengeType.INTRO, question = "instruction", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("instrucción"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("instrucción")) {
                option(id = 1450001047, text = "instrucción", correct = true, audioSrc = "asset:///audio/es/vocab_instruccioon.ogg")
            }
            challenge(id = 581000524, lessonId = 12533, type = ChallengeType.INTRO, question = "version", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("versión"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("versión")) {
                option(id = 1450001048, text = "versión", correct = true, audioSrc = "asset:///audio/es/vocab_versioon.ogg")
            }
            challenge(id = 581000525, lessonId = 12533, type = ChallengeType.INTRO, question = "apparatus", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("aparato"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aparato")) {
                option(id = 1450001049, text = "aparato", correct = true, audioSrc = "asset:///audio/es/vocab_aparato.ogg")
            }
            challenge(id = 581000526, lessonId = 12533, type = ChallengeType.SELECT, question = "Which word means 'to ski'?", orderIndex = 8) {
                option(id = 1450001050, text = "esquiar", correct = true, audioSrc = "asset:///audio/es/vocab_esquiar.ogg")
                option(id = 1450001051, text = "ingreso", correct = false, audioSrc = "asset:///audio/es/vocab_ingreso.ogg")
                option(id = 1450001052, text = "mando", correct = false, audioSrc = "asset:///audio/es/vocab_mando.ogg")
            }
            challenge(id = 581000527, lessonId = 12533, type = ChallengeType.SELECT, question = "Which word means 'entrance'?", orderIndex = 9) {
                option(id = 1450001053, text = "esquiar", correct = false, audioSrc = "asset:///audio/es/vocab_esquiar.ogg")
                option(id = 1450001054, text = "ingreso", correct = true, audioSrc = "asset:///audio/es/vocab_ingreso.ogg")
                option(id = 1450001055, text = "mando", correct = false, audioSrc = "asset:///audio/es/vocab_mando.ogg")
            }
            challenge(id = 581000528, lessonId = 12533, type = ChallengeType.SELECT, question = "Which word means 'command'?", orderIndex = 10) {
                option(id = 1450001056, text = "esquiar", correct = false, audioSrc = "asset:///audio/es/vocab_esquiar.ogg")
                option(id = 1450001057, text = "ingreso", correct = false, audioSrc = "asset:///audio/es/vocab_ingreso.ogg")
                option(id = 1450001058, text = "mando", correct = true, audioSrc = "asset:///audio/es/vocab_mando.ogg")
            }
            challenge(id = 581000529, lessonId = 12533, type = ChallengeType.SELECT, question = "Which word means 'to catch'?", orderIndex = 11) {
                option(id = 1450001059, text = "esquiar", correct = false, audioSrc = "asset:///audio/es/vocab_esquiar.ogg")
                option(id = 1450001060, text = "ingreso", correct = false, audioSrc = "asset:///audio/es/vocab_ingreso.ogg")
                option(id = 1450001061, text = "prender", correct = true, audioSrc = "asset:///audio/es/vocab_prender.ogg")
            }
            challenge(id = 581000530, lessonId = 12533, type = ChallengeType.SELECT, question = "Which word means 'substance'?", orderIndex = 12) {
                option(id = 1450001062, text = "esquiar", correct = false, audioSrc = "asset:///audio/es/vocab_esquiar.ogg")
                option(id = 1450001063, text = "ingreso", correct = false, audioSrc = "asset:///audio/es/vocab_ingreso.ogg")
                option(id = 1450001064, text = "sustancia", correct = true, audioSrc = "asset:///audio/es/vocab_sustancia.ogg")
            }
            challenge(id = 581000531, lessonId = 12533, type = ChallengeType.SELECT, question = "Which word means 'instruction'?", orderIndex = 13) {
                option(id = 1450001065, text = "esquiar", correct = false, audioSrc = "asset:///audio/es/vocab_esquiar.ogg")
                option(id = 1450001066, text = "ingreso", correct = false, audioSrc = "asset:///audio/es/vocab_ingreso.ogg")
                option(id = 1450001067, text = "instrucción", correct = true, audioSrc = "asset:///audio/es/vocab_instruccioon.ogg")
            }
            challenge(id = 581000532, lessonId = 12533, type = ChallengeType.SELECT, question = "Which noun names a particular form, edition, or adaptation of a text or software?", orderIndex = 14) {
                option(id = 1450001068, text = "esquiar", correct = false, audioSrc = "asset:///audio/es/vocab_esquiar.ogg")
                option(id = 1450001069, text = "ingreso", correct = false, audioSrc = "asset:///audio/es/vocab_ingreso.ogg")
                option(id = 1450001070, text = "versión", correct = true, audioSrc = "asset:///audio/es/vocab_versioon.ogg")
            }
            challenge(id = 581000533, lessonId = 12533, type = ChallengeType.SELECT, question = "Which word means 'apparatus'?", orderIndex = 15) {
                option(id = 1450001071, text = "aparato", correct = true, audioSrc = "asset:///audio/es/vocab_aparato.ogg")
                option(id = 1450001072, text = "esquiar", correct = false, audioSrc = "asset:///audio/es/vocab_esquiar.ogg")
                option(id = 1450001073, text = "ingreso", correct = false, audioSrc = "asset:///audio/es/vocab_ingreso.ogg")
            }
            challenge(id = 581000534, lessonId = 12534, type = ChallengeType.INTRO, question = "good judgement", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("juicio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("juicio")) {
                option(id = 1450001074, text = "juicio", correct = true, audioSrc = "asset:///audio/es/vocab_juicio.ogg")
            }
            challenge(id = 581000535, lessonId = 12534, type = ChallengeType.INTRO, question = "originate", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("provenir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("provenir")) {
                option(id = 1450001075, text = "provenir", correct = true, audioSrc = "asset:///audio/es/vocab_provenir.ogg")
            }
            challenge(id = 581000536, lessonId = 12534, type = ChallengeType.INTRO, question = "lover", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("amante"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("amante")) {
                option(id = 1450001076, text = "amante", correct = true, audioSrc = "asset:///audio/es/vocab_amante.ogg")
            }
            challenge(id = 581000537, lessonId = 12534, type = ChallengeType.INTRO, question = "squirrel", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("ardilla"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ardilla")) {
                option(id = 1450001077, text = "ardilla", correct = true, audioSrc = "asset:///audio/es/vocab_ardilla.ogg")
            }
            challenge(id = 581000538, lessonId = 12534, type = ChallengeType.INTRO, question = "key", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("clave"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("clave")) {
                option(id = 1450001078, text = "clave", correct = true, audioSrc = "asset:///audio/es/vocab_clave.ogg")
            }
            challenge(id = 581000539, lessonId = 12534, type = ChallengeType.INTRO, question = "structure", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("estructura"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("estructura")) {
                option(id = 1450001079, text = "estructura", correct = true, audioSrc = "asset:///audio/es/vocab_estructura.ogg")
            }
            challenge(id = 581000540, lessonId = 12534, type = ChallengeType.INTRO, question = "generation", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("generación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("generación")) {
                option(id = 1450001080, text = "generación", correct = true, audioSrc = "asset:///audio/es/vocab_generacioon.ogg")
            }
            challenge(id = 581000541, lessonId = 12534, type = ChallengeType.INTRO, question = "delay", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("retraso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("retraso")) {
                option(id = 1450001081, text = "retraso", correct = true, audioSrc = "asset:///audio/es/vocab_retraso.ogg")
            }
            challenge(id = 581000542, lessonId = 12534, type = ChallengeType.SELECT, question = "Which word means 'good judgement'?", orderIndex = 8) {
                option(id = 1450001082, text = "amante", correct = false, audioSrc = "asset:///audio/es/vocab_amante.ogg")
                option(id = 1450001083, text = "juicio", correct = true, audioSrc = "asset:///audio/es/vocab_juicio.ogg")
                option(id = 1450001084, text = "provenir", correct = false, audioSrc = "asset:///audio/es/vocab_provenir.ogg")
            }
            challenge(id = 581000543, lessonId = 12534, type = ChallengeType.SELECT, question = "Which word means 'originate'?", orderIndex = 9) {
                option(id = 1450001085, text = "amante", correct = false, audioSrc = "asset:///audio/es/vocab_amante.ogg")
                option(id = 1450001086, text = "juicio", correct = false, audioSrc = "asset:///audio/es/vocab_juicio.ogg")
                option(id = 1450001087, text = "provenir", correct = true, audioSrc = "asset:///audio/es/vocab_provenir.ogg")
            }
            challenge(id = 581000544, lessonId = 12534, type = ChallengeType.SELECT, question = "Which word means 'lover'?", orderIndex = 10) {
                option(id = 1450001088, text = "amante", correct = true, audioSrc = "asset:///audio/es/vocab_amante.ogg")
                option(id = 1450001089, text = "juicio", correct = false, audioSrc = "asset:///audio/es/vocab_juicio.ogg")
                option(id = 1450001090, text = "provenir", correct = false, audioSrc = "asset:///audio/es/vocab_provenir.ogg")
            }
            challenge(id = 581000545, lessonId = 12534, type = ChallengeType.SELECT, question = "Which word means 'squirrel'?", orderIndex = 11) {
                option(id = 1450001091, text = "ardilla", correct = true, audioSrc = "asset:///audio/es/vocab_ardilla.ogg")
                option(id = 1450001092, text = "juicio", correct = false, audioSrc = "asset:///audio/es/vocab_juicio.ogg")
                option(id = 1450001093, text = "provenir", correct = false, audioSrc = "asset:///audio/es/vocab_provenir.ogg")
            }
            challenge(id = 581000546, lessonId = 12534, type = ChallengeType.SELECT, question = "Which word means 'key'?", orderIndex = 12) {
                option(id = 1450001094, text = "clave", correct = true, audioSrc = "asset:///audio/es/vocab_clave.ogg")
                option(id = 1450001095, text = "juicio", correct = false, audioSrc = "asset:///audio/es/vocab_juicio.ogg")
                option(id = 1450001096, text = "provenir", correct = false, audioSrc = "asset:///audio/es/vocab_provenir.ogg")
            }
            challenge(id = 581000547, lessonId = 12534, type = ChallengeType.SELECT, question = "Which word means 'structure'?", orderIndex = 13) {
                option(id = 1450001097, text = "estructura", correct = true, audioSrc = "asset:///audio/es/vocab_estructura.ogg")
                option(id = 1450001098, text = "juicio", correct = false, audioSrc = "asset:///audio/es/vocab_juicio.ogg")
                option(id = 1450001099, text = "provenir", correct = false, audioSrc = "asset:///audio/es/vocab_provenir.ogg")
            }
            challenge(id = 581000548, lessonId = 12534, type = ChallengeType.SELECT, question = "Which word means 'generation'?", orderIndex = 14) {
                option(id = 1450001100, text = "generación", correct = true, audioSrc = "asset:///audio/es/vocab_generacioon.ogg")
                option(id = 1450001101, text = "juicio", correct = false, audioSrc = "asset:///audio/es/vocab_juicio.ogg")
                option(id = 1450001102, text = "provenir", correct = false, audioSrc = "asset:///audio/es/vocab_provenir.ogg")
            }
            challenge(id = 581000549, lessonId = 12534, type = ChallengeType.SELECT, question = "Which word means 'delay'?", orderIndex = 15) {
                option(id = 1450001103, text = "juicio", correct = false, audioSrc = "asset:///audio/es/vocab_juicio.ogg")
                option(id = 1450001104, text = "provenir", correct = false, audioSrc = "asset:///audio/es/vocab_provenir.ogg")
                option(id = 1450001105, text = "retraso", correct = true, audioSrc = "asset:///audio/es/vocab_retraso.ogg")
            }
            challenge(id = 581000550, lessonId = 12535, type = ChallengeType.INTRO, question = "male saint", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("santo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("santo")) {
                option(id = 1450001106, text = "santo", correct = true, audioSrc = "asset:///audio/es/vocab_santo.ogg")
            }
            challenge(id = 581000551, lessonId = 12535, type = ChallengeType.INTRO, question = "sex", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("sexo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sexo")) {
                option(id = 1450001107, text = "sexo", correct = true, audioSrc = "asset:///audio/es/vocab_sexo.ogg")
            }
            challenge(id = 581000552, lessonId = 12535, type = ChallengeType.INTRO, question = "to inform", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("enterar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("enterar")) {
                option(id = 1450001108, text = "enterar", correct = true, audioSrc = "asset:///audio/es/vocab_enterar.ogg")
            }
            challenge(id = 581000553, lessonId = 12535, type = ChallengeType.INTRO, question = "to fail", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("fallar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fallar")) {
                option(id = 1450001109, text = "fallar", correct = true, audioSrc = "asset:///audio/es/vocab_fallar.ogg")
            }
            challenge(id = 581000554, lessonId = 12535, type = ChallengeType.INTRO, question = "influence", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("influencia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("influencia")) {
                option(id = 1450001110, text = "influencia", correct = true, audioSrc = "asset:///audio/es/vocab_influencia.ogg")
            }
            challenge(id = 581000555, lessonId = 12535, type = ChallengeType.INTRO, question = "departure", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("partida"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("partida")) {
                option(id = 1450001111, text = "partida", correct = true, audioSrc = "asset:///audio/es/vocab_partida.ogg")
            }
            challenge(id = 581000556, lessonId = 12535, type = ChallengeType.INTRO, question = "to step", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("pisar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pisar")) {
                option(id = 1450001112, text = "pisar", correct = true, audioSrc = "asset:///audio/es/vocab_pisar.ogg")
            }
            challenge(id = 581000557, lessonId = 12535, type = ChallengeType.INTRO, question = "propriety", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("propiedad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("propiedad")) {
                option(id = 1450001113, text = "propiedad", correct = true, audioSrc = "asset:///audio/es/vocab_propiedad.ogg")
            }
            challenge(id = 581000558, lessonId = 12535, type = ChallengeType.SELECT, question = "Which word means 'male saint'?", orderIndex = 8) {
                option(id = 1450001114, text = "enterar", correct = false, audioSrc = "asset:///audio/es/vocab_enterar.ogg")
                option(id = 1450001115, text = "santo", correct = true, audioSrc = "asset:///audio/es/vocab_santo.ogg")
                option(id = 1450001116, text = "sexo", correct = false, audioSrc = "asset:///audio/es/vocab_sexo.ogg")
            }
            challenge(id = 581000559, lessonId = 12535, type = ChallengeType.SELECT, question = "Which word means 'sex'?", orderIndex = 9) {
                option(id = 1450001117, text = "enterar", correct = false, audioSrc = "asset:///audio/es/vocab_enterar.ogg")
                option(id = 1450001118, text = "santo", correct = false, audioSrc = "asset:///audio/es/vocab_santo.ogg")
                option(id = 1450001119, text = "sexo", correct = true, audioSrc = "asset:///audio/es/vocab_sexo.ogg")
            }
            challenge(id = 581000560, lessonId = 12535, type = ChallengeType.SELECT, question = "Which word means 'to inform'?", orderIndex = 10) {
                option(id = 1450001120, text = "enterar", correct = true, audioSrc = "asset:///audio/es/vocab_enterar.ogg")
                option(id = 1450001121, text = "santo", correct = false, audioSrc = "asset:///audio/es/vocab_santo.ogg")
                option(id = 1450001122, text = "sexo", correct = false, audioSrc = "asset:///audio/es/vocab_sexo.ogg")
            }
            challenge(id = 581000561, lessonId = 12535, type = ChallengeType.SELECT, question = "Which word means 'to fail'?", orderIndex = 11) {
                option(id = 1450001123, text = "fallar", correct = true, audioSrc = "asset:///audio/es/vocab_fallar.ogg")
                option(id = 1450001124, text = "santo", correct = false, audioSrc = "asset:///audio/es/vocab_santo.ogg")
                option(id = 1450001125, text = "sexo", correct = false, audioSrc = "asset:///audio/es/vocab_sexo.ogg")
            }
            challenge(id = 581000562, lessonId = 12535, type = ChallengeType.SELECT, question = "Which word means 'influence'?", orderIndex = 12) {
                option(id = 1450001126, text = "influencia", correct = true, audioSrc = "asset:///audio/es/vocab_influencia.ogg")
                option(id = 1450001127, text = "santo", correct = false, audioSrc = "asset:///audio/es/vocab_santo.ogg")
                option(id = 1450001128, text = "sexo", correct = false, audioSrc = "asset:///audio/es/vocab_sexo.ogg")
            }
            challenge(id = 581000563, lessonId = 12535, type = ChallengeType.SELECT, question = "Which word means 'departure'?", orderIndex = 13) {
                option(id = 1450001129, text = "partida", correct = true, audioSrc = "asset:///audio/es/vocab_partida.ogg")
                option(id = 1450001130, text = "santo", correct = false, audioSrc = "asset:///audio/es/vocab_santo.ogg")
                option(id = 1450001131, text = "sexo", correct = false, audioSrc = "asset:///audio/es/vocab_sexo.ogg")
            }
            challenge(id = 581000564, lessonId = 12535, type = ChallengeType.SELECT, question = "Which word means 'to step'?", orderIndex = 14) {
                option(id = 1450001132, text = "pisar", correct = true, audioSrc = "asset:///audio/es/vocab_pisar.ogg")
                option(id = 1450001133, text = "santo", correct = false, audioSrc = "asset:///audio/es/vocab_santo.ogg")
                option(id = 1450001134, text = "sexo", correct = false, audioSrc = "asset:///audio/es/vocab_sexo.ogg")
            }
            challenge(id = 581000565, lessonId = 12535, type = ChallengeType.SELECT, question = "Which word means 'propriety'?", orderIndex = 15) {
                option(id = 1450001135, text = "propiedad", correct = true, audioSrc = "asset:///audio/es/vocab_propiedad.ogg")
                option(id = 1450001136, text = "santo", correct = false, audioSrc = "asset:///audio/es/vocab_santo.ogg")
                option(id = 1450001137, text = "sexo", correct = false, audioSrc = "asset:///audio/es/vocab_sexo.ogg")
            }
            challenge(id = 581000566, lessonId = 12536, type = ChallengeType.INTRO, question = "to blow", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("soplar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("soplar")) {
                option(id = 1450001138, text = "soplar", correct = true, audioSrc = "asset:///audio/es/vocab_soplar.ogg")
            }
            challenge(id = 581000567, lessonId = 12536, type = ChallengeType.INTRO, question = "to bore", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("aburrir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aburrir")) {
                option(id = 1450001139, text = "aburrir", correct = true, audioSrc = "asset:///audio/es/vocab_aburrir.ogg")
            }
            challenge(id = 581000568, lessonId = 12536, type = ChallengeType.INTRO, question = "wanderer", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("vago"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vago")) {
                option(id = 1450001140, text = "vago", correct = true, audioSrc = "asset:///audio/es/vocab_vago.ogg")
            }
            challenge(id = 581000569, lessonId = 12536, type = ChallengeType.INTRO, question = "bee", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("abeja"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("abeja")) {
                option(id = 1450001141, text = "abeja", correct = true, audioSrc = "asset:///audio/es/vocab_abeja.ogg")
            }
            challenge(id = 581000570, lessonId = 12536, type = ChallengeType.INTRO, question = "increase", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("aumento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aumento")) {
                option(id = 1450001142, text = "aumento", correct = true, audioSrc = "asset:///audio/es/vocab_aumento.ogg")
            }
            challenge(id = 581000571, lessonId = 12536, type = ChallengeType.INTRO, question = "concourse", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("concurso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("concurso")) {
                option(id = 1450001143, text = "concurso", correct = true, audioSrc = "asset:///audio/es/vocab_concurso.ogg")
            }
            challenge(id = 581000572, lessonId = 12536, type = ChallengeType.INTRO, question = "to tolerate", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("tolerar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tolerar")) {
                option(id = 1450001144, text = "tolerar", correct = true, audioSrc = "asset:///audio/es/vocab_tolerar.ogg")
            }
            challenge(id = 581000573, lessonId = 12536, type = ChallengeType.INTRO, question = "tourist", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("turista"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("turista")) {
                option(id = 1450001145, text = "turista", correct = true, audioSrc = "asset:///audio/es/vocab_turista.ogg")
            }
            challenge(id = 581000574, lessonId = 12536, type = ChallengeType.SELECT, question = "Which word means 'to blow'?", orderIndex = 8) {
                option(id = 1450001146, text = "aburrir", correct = false, audioSrc = "asset:///audio/es/vocab_aburrir.ogg")
                option(id = 1450001147, text = "soplar", correct = true, audioSrc = "asset:///audio/es/vocab_soplar.ogg")
                option(id = 1450001148, text = "vago", correct = false, audioSrc = "asset:///audio/es/vocab_vago.ogg")
            }
            challenge(id = 581000575, lessonId = 12536, type = ChallengeType.SELECT, question = "Which word means 'to bore'?", orderIndex = 9) {
                option(id = 1450001149, text = "aburrir", correct = true, audioSrc = "asset:///audio/es/vocab_aburrir.ogg")
                option(id = 1450001150, text = "soplar", correct = false, audioSrc = "asset:///audio/es/vocab_soplar.ogg")
                option(id = 1450001151, text = "vago", correct = false, audioSrc = "asset:///audio/es/vocab_vago.ogg")
            }
            challenge(id = 581000576, lessonId = 12536, type = ChallengeType.SELECT, question = "Which word means 'wanderer'?", orderIndex = 10) {
                option(id = 1450001152, text = "aburrir", correct = false, audioSrc = "asset:///audio/es/vocab_aburrir.ogg")
                option(id = 1450001153, text = "soplar", correct = false, audioSrc = "asset:///audio/es/vocab_soplar.ogg")
                option(id = 1450001154, text = "vago", correct = true, audioSrc = "asset:///audio/es/vocab_vago.ogg")
            }
            challenge(id = 581000577, lessonId = 12536, type = ChallengeType.SELECT, question = "Which word means 'bee'?", orderIndex = 11) {
                option(id = 1450001155, text = "abeja", correct = true, audioSrc = "asset:///audio/es/vocab_abeja.ogg")
                option(id = 1450001156, text = "aburrir", correct = false, audioSrc = "asset:///audio/es/vocab_aburrir.ogg")
                option(id = 1450001157, text = "soplar", correct = false, audioSrc = "asset:///audio/es/vocab_soplar.ogg")
            }
            challenge(id = 581000578, lessonId = 12536, type = ChallengeType.SELECT, question = "Which word means 'increase'?", orderIndex = 12) {
                option(id = 1450001158, text = "aburrir", correct = false, audioSrc = "asset:///audio/es/vocab_aburrir.ogg")
                option(id = 1450001159, text = "aumento", correct = true, audioSrc = "asset:///audio/es/vocab_aumento.ogg")
                option(id = 1450001160, text = "soplar", correct = false, audioSrc = "asset:///audio/es/vocab_soplar.ogg")
            }
            challenge(id = 581000579, lessonId = 12536, type = ChallengeType.SELECT, question = "Which word means 'concourse'?", orderIndex = 13) {
                option(id = 1450001161, text = "aburrir", correct = false, audioSrc = "asset:///audio/es/vocab_aburrir.ogg")
                option(id = 1450001162, text = "concurso", correct = true, audioSrc = "asset:///audio/es/vocab_concurso.ogg")
                option(id = 1450001163, text = "soplar", correct = false, audioSrc = "asset:///audio/es/vocab_soplar.ogg")
            }
            challenge(id = 581000580, lessonId = 12536, type = ChallengeType.SELECT, question = "Which word means 'to tolerate'?", orderIndex = 14) {
                option(id = 1450001164, text = "aburrir", correct = false, audioSrc = "asset:///audio/es/vocab_aburrir.ogg")
                option(id = 1450001165, text = "soplar", correct = false, audioSrc = "asset:///audio/es/vocab_soplar.ogg")
                option(id = 1450001166, text = "tolerar", correct = true, audioSrc = "asset:///audio/es/vocab_tolerar.ogg")
            }
            challenge(id = 581000581, lessonId = 12536, type = ChallengeType.SELECT, question = "Which word means 'tourist'?", orderIndex = 15) {
                option(id = 1450001167, text = "aburrir", correct = false, audioSrc = "asset:///audio/es/vocab_aburrir.ogg")
                option(id = 1450001168, text = "soplar", correct = false, audioSrc = "asset:///audio/es/vocab_soplar.ogg")
                option(id = 1450001169, text = "turista", correct = true, audioSrc = "asset:///audio/es/vocab_turista.ogg")
            }
            challenge(id = 581000582, lessonId = 12537, type = ChallengeType.INTRO, question = "a large box", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("cajón"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cajón")) {
                option(id = 1450001170, text = "cajón", correct = true, audioSrc = "asset:///audio/es/vocab_cajoon.ogg")
            }
            challenge(id = 581000583, lessonId = 12537, type = ChallengeType.INTRO, question = "to mention", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("mencionar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mencionar")) {
                option(id = 1450001171, text = "mencionar", correct = true, audioSrc = "asset:///audio/es/vocab_mencionar.ogg")
            }
            challenge(id = 581000584, lessonId = 12537, type = ChallengeType.INTRO, question = "Pole", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("polaco"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("polaco")) {
                option(id = 1450001172, text = "polaco", correct = true, audioSrc = "asset:///audio/es/vocab_polaco.ogg")
            }
            challenge(id = 581000585, lessonId = 12537, type = ChallengeType.INTRO, question = "to state", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("afirmar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("afirmar")) {
                option(id = 1450001173, text = "afirmar", correct = true, audioSrc = "asset:///audio/es/vocab_afirmar.ogg")
            }
            challenge(id = 581000586, lessonId = 12537, type = ChallengeType.INTRO, question = "to erase", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("borrar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("borrar")) {
                option(id = 1450001174, text = "borrar", correct = true, audioSrc = "asset:///audio/es/vocab_borrar.ogg")
            }
            challenge(id = 581000587, lessonId = 12537, type = ChallengeType.INTRO, question = "grace", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("gracia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gracia")) {
                option(id = 1450001175, text = "gracia", correct = true, audioSrc = "asset:///audio/es/vocab_gracia.ogg")
            }
            challenge(id = 581000588, lessonId = 12537, type = ChallengeType.INTRO, question = "a title of respect to a man", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("don"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("don")) {
                option(id = 1450001176, text = "don", correct = true, audioSrc = "asset:///audio/es/vocab_don.ogg")
            }
            challenge(id = 581000589, lessonId = 12537, type = ChallengeType.INTRO, question = "side", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("bordo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("bordo")) {
                option(id = 1450001177, text = "bordo", correct = true, audioSrc = "asset:///audio/es/vocab_bordo.ogg")
            }
            challenge(id = 581000590, lessonId = 12537, type = ChallengeType.SELECT, question = "Which word means 'a large box'?", orderIndex = 8) {
                option(id = 1450001178, text = "cajón", correct = true, audioSrc = "asset:///audio/es/vocab_cajoon.ogg")
                option(id = 1450001179, text = "mencionar", correct = false, audioSrc = "asset:///audio/es/vocab_mencionar.ogg")
                option(id = 1450001180, text = "polaco", correct = false, audioSrc = "asset:///audio/es/vocab_polaco.ogg")
            }
            challenge(id = 581000591, lessonId = 12537, type = ChallengeType.SELECT, question = "Which word means 'to mention'?", orderIndex = 9) {
                option(id = 1450001181, text = "cajón", correct = false, audioSrc = "asset:///audio/es/vocab_cajoon.ogg")
                option(id = 1450001182, text = "mencionar", correct = true, audioSrc = "asset:///audio/es/vocab_mencionar.ogg")
                option(id = 1450001183, text = "polaco", correct = false, audioSrc = "asset:///audio/es/vocab_polaco.ogg")
            }
            challenge(id = 581000592, lessonId = 12537, type = ChallengeType.SELECT, question = "Which word means 'Pole'?", orderIndex = 10) {
                option(id = 1450001184, text = "cajón", correct = false, audioSrc = "asset:///audio/es/vocab_cajoon.ogg")
                option(id = 1450001185, text = "mencionar", correct = false, audioSrc = "asset:///audio/es/vocab_mencionar.ogg")
                option(id = 1450001186, text = "polaco", correct = true, audioSrc = "asset:///audio/es/vocab_polaco.ogg")
            }
            challenge(id = 581000593, lessonId = 12537, type = ChallengeType.SELECT, question = "Which word means 'to state'?", orderIndex = 11) {
                option(id = 1450001187, text = "afirmar", correct = true, audioSrc = "asset:///audio/es/vocab_afirmar.ogg")
                option(id = 1450001188, text = "cajón", correct = false, audioSrc = "asset:///audio/es/vocab_cajoon.ogg")
                option(id = 1450001189, text = "mencionar", correct = false, audioSrc = "asset:///audio/es/vocab_mencionar.ogg")
            }
            challenge(id = 581000594, lessonId = 12537, type = ChallengeType.SELECT, question = "Which word means 'to erase'?", orderIndex = 12) {
                option(id = 1450001190, text = "borrar", correct = true, audioSrc = "asset:///audio/es/vocab_borrar.ogg")
                option(id = 1450001191, text = "cajón", correct = false, audioSrc = "asset:///audio/es/vocab_cajoon.ogg")
                option(id = 1450001192, text = "mencionar", correct = false, audioSrc = "asset:///audio/es/vocab_mencionar.ogg")
            }
            challenge(id = 581000595, lessonId = 12537, type = ChallengeType.SELECT, question = "Which word means 'grace'?", orderIndex = 13) {
                option(id = 1450001193, text = "cajón", correct = false, audioSrc = "asset:///audio/es/vocab_cajoon.ogg")
                option(id = 1450001194, text = "gracia", correct = true, audioSrc = "asset:///audio/es/vocab_gracia.ogg")
                option(id = 1450001195, text = "mencionar", correct = false, audioSrc = "asset:///audio/es/vocab_mencionar.ogg")
            }
            challenge(id = 581000596, lessonId = 12537, type = ChallengeType.SELECT, question = "Which word means 'a title of respect to a man'?", orderIndex = 14) {
                option(id = 1450001196, text = "cajón", correct = false, audioSrc = "asset:///audio/es/vocab_cajoon.ogg")
                option(id = 1450001197, text = "don", correct = true, audioSrc = "asset:///audio/es/vocab_don.ogg")
                option(id = 1450001198, text = "mencionar", correct = false, audioSrc = "asset:///audio/es/vocab_mencionar.ogg")
            }
            challenge(id = 581000597, lessonId = 12537, type = ChallengeType.SELECT, question = "Which word means 'side'?", orderIndex = 15) {
                option(id = 1450001199, text = "bordo", correct = true, audioSrc = "asset:///audio/es/vocab_bordo.ogg")
                option(id = 1450001200, text = "cajón", correct = false, audioSrc = "asset:///audio/es/vocab_cajoon.ogg")
                option(id = 1450001201, text = "mencionar", correct = false, audioSrc = "asset:///audio/es/vocab_mencionar.ogg")
            }
            challenge(id = 581000598, lessonId = 12538, type = ChallengeType.INTRO, question = "unfortunately", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("desafortunadamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("desafortunadamente")) {
                option(id = 1450001202, text = "desafortunadamente", correct = true, audioSrc = "asset:///audio/es/vocab_desafortunadamente.ogg")
            }
            challenge(id = 581000599, lessonId = 12538, type = ChallengeType.INTRO, question = "to scale", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("escalar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("escalar")) {
                option(id = 1450001203, text = "escalar", correct = true, audioSrc = "asset:///audio/es/vocab_escalar.ogg")
            }
            challenge(id = 581000600, lessonId = 12538, type = ChallengeType.INTRO, question = "to govern", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("gobernar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gobernar")) {
                option(id = 1450001204, text = "gobernar", correct = true, audioSrc = "asset:///audio/es/vocab_gobernar.ogg")
            }
            challenge(id = 581000601, lessonId = 12538, type = ChallengeType.INTRO, question = "excuse", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("excusa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("excusa")) {
                option(id = 1450001205, text = "excusa", correct = true, audioSrc = "asset:///audio/es/vocab_excusa.ogg")
            }
            challenge(id = 581000602, lessonId = 12538, type = ChallengeType.INTRO, question = "newly", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("nuevamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("nuevamente")) {
                option(id = 1450001206, text = "nuevamente", correct = true, audioSrc = "asset:///audio/es/vocab_nuevamente.ogg")
            }
            challenge(id = 581000603, lessonId = 12538, type = ChallengeType.INTRO, question = "shutting", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("cierre"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cierre")) {
                option(id = 1450001207, text = "cierre", correct = true, audioSrc = "asset:///audio/es/vocab_cierre.ogg")
            }
            challenge(id = 581000604, lessonId = 12538, type = ChallengeType.INTRO, question = "custodian", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("guardia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("guardia")) {
                option(id = 1450001208, text = "guardia", correct = true, audioSrc = "asset:///audio/es/vocab_guardia.ogg")
            }
            challenge(id = 581000605, lessonId = 12538, type = ChallengeType.INTRO, question = "to involve", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("comportar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("comportar")) {
                option(id = 1450001209, text = "comportar", correct = true, audioSrc = "asset:///audio/es/vocab_comportar.ogg")
            }
            challenge(id = 581000606, lessonId = 12538, type = ChallengeType.SELECT, question = "Which word means 'unfortunately'?", orderIndex = 8) {
                option(id = 1450001210, text = "desafortunadamente", correct = true, audioSrc = "asset:///audio/es/vocab_desafortunadamente.ogg")
                option(id = 1450001211, text = "escalar", correct = false, audioSrc = "asset:///audio/es/vocab_escalar.ogg")
                option(id = 1450001212, text = "gobernar", correct = false, audioSrc = "asset:///audio/es/vocab_gobernar.ogg")
            }
            challenge(id = 581000607, lessonId = 12538, type = ChallengeType.SELECT, question = "Which word means 'to scale'?", orderIndex = 9) {
                option(id = 1450001213, text = "desafortunadamente", correct = false, audioSrc = "asset:///audio/es/vocab_desafortunadamente.ogg")
                option(id = 1450001214, text = "escalar", correct = true, audioSrc = "asset:///audio/es/vocab_escalar.ogg")
                option(id = 1450001215, text = "gobernar", correct = false, audioSrc = "asset:///audio/es/vocab_gobernar.ogg")
            }
            challenge(id = 581000608, lessonId = 12538, type = ChallengeType.SELECT, question = "Which word means 'to govern'?", orderIndex = 10) {
                option(id = 1450001216, text = "desafortunadamente", correct = false, audioSrc = "asset:///audio/es/vocab_desafortunadamente.ogg")
                option(id = 1450001217, text = "escalar", correct = false, audioSrc = "asset:///audio/es/vocab_escalar.ogg")
                option(id = 1450001218, text = "gobernar", correct = true, audioSrc = "asset:///audio/es/vocab_gobernar.ogg")
            }
            challenge(id = 581000609, lessonId = 12538, type = ChallengeType.SELECT, question = "Which word means 'excuse'?", orderIndex = 11) {
                option(id = 1450001219, text = "desafortunadamente", correct = false, audioSrc = "asset:///audio/es/vocab_desafortunadamente.ogg")
                option(id = 1450001220, text = "escalar", correct = false, audioSrc = "asset:///audio/es/vocab_escalar.ogg")
                option(id = 1450001221, text = "excusa", correct = true, audioSrc = "asset:///audio/es/vocab_excusa.ogg")
            }
            challenge(id = 581000610, lessonId = 12538, type = ChallengeType.SELECT, question = "Which word means 'newly'?", orderIndex = 12) {
                option(id = 1450001222, text = "desafortunadamente", correct = false, audioSrc = "asset:///audio/es/vocab_desafortunadamente.ogg")
                option(id = 1450001223, text = "escalar", correct = false, audioSrc = "asset:///audio/es/vocab_escalar.ogg")
                option(id = 1450001224, text = "nuevamente", correct = true, audioSrc = "asset:///audio/es/vocab_nuevamente.ogg")
            }
            challenge(id = 581000611, lessonId = 12538, type = ChallengeType.SELECT, question = "Which word means 'shutting'?", orderIndex = 13) {
                option(id = 1450001225, text = "cierre", correct = true, audioSrc = "asset:///audio/es/vocab_cierre.ogg")
                option(id = 1450001226, text = "desafortunadamente", correct = false, audioSrc = "asset:///audio/es/vocab_desafortunadamente.ogg")
                option(id = 1450001227, text = "escalar", correct = false, audioSrc = "asset:///audio/es/vocab_escalar.ogg")
            }
            challenge(id = 581000612, lessonId = 12538, type = ChallengeType.SELECT, question = "Which word means 'custodian'?", orderIndex = 14) {
                option(id = 1450001228, text = "desafortunadamente", correct = false, audioSrc = "asset:///audio/es/vocab_desafortunadamente.ogg")
                option(id = 1450001229, text = "escalar", correct = false, audioSrc = "asset:///audio/es/vocab_escalar.ogg")
                option(id = 1450001230, text = "guardia", correct = true, audioSrc = "asset:///audio/es/vocab_guardia.ogg")
            }
            challenge(id = 581000613, lessonId = 12538, type = ChallengeType.SELECT, question = "Which word means 'to involve'?", orderIndex = 15) {
                option(id = 1450001231, text = "comportar", correct = true, audioSrc = "asset:///audio/es/vocab_comportar.ogg")
                option(id = 1450001232, text = "desafortunadamente", correct = false, audioSrc = "asset:///audio/es/vocab_desafortunadamente.ogg")
                option(id = 1450001233, text = "escalar", correct = false, audioSrc = "asset:///audio/es/vocab_escalar.ogg")
            }
            challenge(id = 581000614, lessonId = 12539, type = ChallengeType.INTRO, question = "document", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("escritura"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("escritura")) {
                option(id = 1450001234, text = "escritura", correct = true, audioSrc = "asset:///audio/es/vocab_escritura.ogg")
            }
            challenge(id = 581000615, lessonId = 12539, type = ChallengeType.INTRO, question = "fluidity", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("fluidez"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fluidez")) {
                option(id = 1450001235, text = "fluidez", correct = true, audioSrc = "asset:///audio/es/vocab_fluidez.ogg")
            }
            challenge(id = 581000616, lessonId = 12539, type = ChallengeType.INTRO, question = "fishing", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("pesca"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pesca")) {
                option(id = 1450001236, text = "pesca", correct = true, audioSrc = "asset:///audio/es/vocab_pesca.ogg")
            }
            challenge(id = 581000617, lessonId = 12539, type = ChallengeType.INTRO, question = "venom", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("veneno"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("veneno")) {
                option(id = 1450001237, text = "veneno", correct = true, audioSrc = "asset:///audio/es/vocab_veneno.ogg")
            }
            challenge(id = 581000618, lessonId = 12539, type = ChallengeType.INTRO, question = "basketball", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("baloncesto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("baloncesto")) {
                option(id = 1450001238, text = "baloncesto", correct = true, audioSrc = "asset:///audio/es/vocab_baloncesto.ogg")
            }
            challenge(id = 581000619, lessonId = 12539, type = ChallengeType.INTRO, question = "content", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("contenido"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("contenido")) {
                option(id = 1450001239, text = "contenido", correct = true, audioSrc = "asset:///audio/es/vocab_contenido.ogg")
            }
            challenge(id = 581000620, lessonId = 12539, type = ChallengeType.INTRO, question = "diamond", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("diamante"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("diamante")) {
                option(id = 1450001240, text = "diamante", correct = true, audioSrc = "asset:///audio/es/vocab_diamante.ogg")
            }
            challenge(id = 581000621, lessonId = 12539, type = ChallengeType.INTRO, question = "often", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("frecuentemente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("frecuentemente")) {
                option(id = 1450001241, text = "frecuentemente", correct = true, audioSrc = "asset:///audio/es/vocab_frecuentemente.ogg")
            }
            challenge(id = 581000622, lessonId = 12539, type = ChallengeType.SELECT, question = "Which word means 'document'?", orderIndex = 8) {
                option(id = 1450001242, text = "escritura", correct = true, audioSrc = "asset:///audio/es/vocab_escritura.ogg")
                option(id = 1450001243, text = "fluidez", correct = false, audioSrc = "asset:///audio/es/vocab_fluidez.ogg")
                option(id = 1450001244, text = "pesca", correct = false, audioSrc = "asset:///audio/es/vocab_pesca.ogg")
            }
            challenge(id = 581000623, lessonId = 12539, type = ChallengeType.SELECT, question = "Which word means 'fluidity'?", orderIndex = 9) {
                option(id = 1450001245, text = "escritura", correct = false, audioSrc = "asset:///audio/es/vocab_escritura.ogg")
                option(id = 1450001246, text = "fluidez", correct = true, audioSrc = "asset:///audio/es/vocab_fluidez.ogg")
                option(id = 1450001247, text = "pesca", correct = false, audioSrc = "asset:///audio/es/vocab_pesca.ogg")
            }
            challenge(id = 581000624, lessonId = 12539, type = ChallengeType.SELECT, question = "Which word means 'fishing'?", orderIndex = 10) {
                option(id = 1450001248, text = "escritura", correct = false, audioSrc = "asset:///audio/es/vocab_escritura.ogg")
                option(id = 1450001249, text = "fluidez", correct = false, audioSrc = "asset:///audio/es/vocab_fluidez.ogg")
                option(id = 1450001250, text = "pesca", correct = true, audioSrc = "asset:///audio/es/vocab_pesca.ogg")
            }
            challenge(id = 581000625, lessonId = 12539, type = ChallengeType.SELECT, question = "Which word means 'venom'?", orderIndex = 11) {
                option(id = 1450001251, text = "escritura", correct = false, audioSrc = "asset:///audio/es/vocab_escritura.ogg")
                option(id = 1450001252, text = "fluidez", correct = false, audioSrc = "asset:///audio/es/vocab_fluidez.ogg")
                option(id = 1450001253, text = "veneno", correct = true, audioSrc = "asset:///audio/es/vocab_veneno.ogg")
            }
            challenge(id = 581000626, lessonId = 12539, type = ChallengeType.SELECT, question = "Which word means 'basketball'?", orderIndex = 12) {
                option(id = 1450001254, text = "baloncesto", correct = true, audioSrc = "asset:///audio/es/vocab_baloncesto.ogg")
                option(id = 1450001255, text = "escritura", correct = false, audioSrc = "asset:///audio/es/vocab_escritura.ogg")
                option(id = 1450001256, text = "fluidez", correct = false, audioSrc = "asset:///audio/es/vocab_fluidez.ogg")
            }
            challenge(id = 581000627, lessonId = 12539, type = ChallengeType.SELECT, question = "Which word means 'content'?", orderIndex = 13) {
                option(id = 1450001257, text = "contenido", correct = true, audioSrc = "asset:///audio/es/vocab_contenido.ogg")
                option(id = 1450001258, text = "escritura", correct = false, audioSrc = "asset:///audio/es/vocab_escritura.ogg")
                option(id = 1450001259, text = "fluidez", correct = false, audioSrc = "asset:///audio/es/vocab_fluidez.ogg")
            }
            challenge(id = 581000628, lessonId = 12539, type = ChallengeType.SELECT, question = "Which word means 'diamond'?", orderIndex = 14) {
                option(id = 1450001260, text = "diamante", correct = true, audioSrc = "asset:///audio/es/vocab_diamante.ogg")
                option(id = 1450001261, text = "escritura", correct = false, audioSrc = "asset:///audio/es/vocab_escritura.ogg")
                option(id = 1450001262, text = "fluidez", correct = false, audioSrc = "asset:///audio/es/vocab_fluidez.ogg")
            }
            challenge(id = 581000629, lessonId = 12539, type = ChallengeType.SELECT, question = "Which word means 'often'?", orderIndex = 15) {
                option(id = 1450001263, text = "escritura", correct = false, audioSrc = "asset:///audio/es/vocab_escritura.ogg")
                option(id = 1450001264, text = "fluidez", correct = false, audioSrc = "asset:///audio/es/vocab_fluidez.ogg")
                option(id = 1450001265, text = "frecuentemente", correct = true, audioSrc = "asset:///audio/es/vocab_frecuentemente.ogg")
            }
            challenge(id = 581000630, lessonId = 12540, type = ChallengeType.INTRO, question = "incident", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("incidente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("incidente")) {
                option(id = 1450001266, text = "incidente", correct = true, audioSrc = "asset:///audio/es/vocab_incidente.ogg")
            }
            challenge(id = 581000631, lessonId = 12540, type = ChallengeType.INTRO, question = "Muslim", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("musulmán"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("musulmán")) {
                option(id = 1450001267, text = "musulmán", correct = true, audioSrc = "asset:///audio/es/vocab_musulmaan.ogg")
            }
            challenge(id = 581000632, lessonId = 12540, type = ChallengeType.INTRO, question = "volume", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("volumen"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("volumen")) {
                option(id = 1450001268, text = "volumen", correct = true, audioSrc = "asset:///audio/es/vocab_volumen.ogg")
            }
            challenge(id = 581000633, lessonId = 12540, type = ChallengeType.INTRO, question = "actress", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("actriz"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("actriz")) {
                option(id = 1450001269, text = "actriz", correct = true, audioSrc = "asset:///audio/es/vocab_actriz.ogg")
            }
            challenge(id = 581000634, lessonId = 12540, type = ChallengeType.INTRO, question = "to warn", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("advertir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("advertir")) {
                option(id = 1450001270, text = "advertir", correct = true, audioSrc = "asset:///audio/es/vocab_advertir.ogg")
            }
            challenge(id = 581000635, lessonId = 12540, type = ChallengeType.INTRO, question = "fortunately", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("afortunadamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("afortunadamente")) {
                option(id = 1450001271, text = "afortunadamente", correct = true, audioSrc = "asset:///audio/es/vocab_afortunadamente.ogg")
            }
            challenge(id = 581000636, lessonId = 12540, type = ChallengeType.INTRO, question = "to peel", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("pelar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pelar")) {
                option(id = 1450001272, text = "pelar", correct = true, audioSrc = "asset:///audio/es/vocab_pelar.ogg")
            }
            challenge(id = 581000637, lessonId = 12540, type = ChallengeType.INTRO, question = "to sow", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("sembrar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sembrar")) {
                option(id = 1450001273, text = "sembrar", correct = true, audioSrc = "asset:///audio/es/vocab_sembrar.ogg")
            }
            challenge(id = 581000638, lessonId = 12540, type = ChallengeType.SELECT, question = "Which word means 'incident'?", orderIndex = 8) {
                option(id = 1450001274, text = "incidente", correct = true, audioSrc = "asset:///audio/es/vocab_incidente.ogg")
                option(id = 1450001275, text = "musulmán", correct = false, audioSrc = "asset:///audio/es/vocab_musulmaan.ogg")
                option(id = 1450001276, text = "volumen", correct = false, audioSrc = "asset:///audio/es/vocab_volumen.ogg")
            }
            challenge(id = 581000639, lessonId = 12540, type = ChallengeType.SELECT, question = "Which word means 'Muslim'?", orderIndex = 9) {
                option(id = 1450001277, text = "incidente", correct = false, audioSrc = "asset:///audio/es/vocab_incidente.ogg")
                option(id = 1450001278, text = "musulmán", correct = true, audioSrc = "asset:///audio/es/vocab_musulmaan.ogg")
                option(id = 1450001279, text = "volumen", correct = false, audioSrc = "asset:///audio/es/vocab_volumen.ogg")
            }
            challenge(id = 581000640, lessonId = 12540, type = ChallengeType.SELECT, question = "Which word means 'volume'?", orderIndex = 10) {
                option(id = 1450001280, text = "incidente", correct = false, audioSrc = "asset:///audio/es/vocab_incidente.ogg")
                option(id = 1450001281, text = "musulmán", correct = false, audioSrc = "asset:///audio/es/vocab_musulmaan.ogg")
                option(id = 1450001282, text = "volumen", correct = true, audioSrc = "asset:///audio/es/vocab_volumen.ogg")
            }
            challenge(id = 581000641, lessonId = 12540, type = ChallengeType.SELECT, question = "Which word means 'actress'?", orderIndex = 11) {
                option(id = 1450001283, text = "actriz", correct = true, audioSrc = "asset:///audio/es/vocab_actriz.ogg")
                option(id = 1450001284, text = "incidente", correct = false, audioSrc = "asset:///audio/es/vocab_incidente.ogg")
                option(id = 1450001285, text = "musulmán", correct = false, audioSrc = "asset:///audio/es/vocab_musulmaan.ogg")
            }
            challenge(id = 581000642, lessonId = 12540, type = ChallengeType.SELECT, question = "Which word means 'to warn'?", orderIndex = 12) {
                option(id = 1450001286, text = "advertir", correct = true, audioSrc = "asset:///audio/es/vocab_advertir.ogg")
                option(id = 1450001287, text = "incidente", correct = false, audioSrc = "asset:///audio/es/vocab_incidente.ogg")
                option(id = 1450001288, text = "musulmán", correct = false, audioSrc = "asset:///audio/es/vocab_musulmaan.ogg")
            }
            challenge(id = 581000643, lessonId = 12540, type = ChallengeType.SELECT, question = "Which word means 'fortunately'?", orderIndex = 13) {
                option(id = 1450001289, text = "afortunadamente", correct = true, audioSrc = "asset:///audio/es/vocab_afortunadamente.ogg")
                option(id = 1450001290, text = "incidente", correct = false, audioSrc = "asset:///audio/es/vocab_incidente.ogg")
                option(id = 1450001291, text = "musulmán", correct = false, audioSrc = "asset:///audio/es/vocab_musulmaan.ogg")
            }
            challenge(id = 581000644, lessonId = 12540, type = ChallengeType.SELECT, question = "Which word means 'to peel'?", orderIndex = 14) {
                option(id = 1450001292, text = "incidente", correct = false, audioSrc = "asset:///audio/es/vocab_incidente.ogg")
                option(id = 1450001293, text = "musulmán", correct = false, audioSrc = "asset:///audio/es/vocab_musulmaan.ogg")
                option(id = 1450001294, text = "pelar", correct = true, audioSrc = "asset:///audio/es/vocab_pelar.ogg")
            }
            challenge(id = 581000645, lessonId = 12540, type = ChallengeType.SELECT, question = "Which word means 'to sow'?", orderIndex = 15) {
                option(id = 1450001295, text = "incidente", correct = false, audioSrc = "asset:///audio/es/vocab_incidente.ogg")
                option(id = 1450001296, text = "musulmán", correct = false, audioSrc = "asset:///audio/es/vocab_musulmaan.ogg")
                option(id = 1450001297, text = "sembrar", correct = true, audioSrc = "asset:///audio/es/vocab_sembrar.ogg")
            }
            challenge(id = 581000646, lessonId = 12541, type = ChallengeType.INTRO, question = "only", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("únicamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("únicamente")) {
                option(id = 1450001298, text = "únicamente", correct = true, audioSrc = "asset:///audio/es/vocab_uunicamente.ogg")
            }
            challenge(id = 581000647, lessonId = 12541, type = ChallengeType.INTRO, question = "adult", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("adulto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("adulto")) {
                option(id = 1450001299, text = "adulto", correct = true, audioSrc = "asset:///audio/es/vocab_adulto.ogg")
            }
            challenge(id = 581000648, lessonId = 12541, type = ChallengeType.INTRO, question = "coward", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("cobarde"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cobarde")) {
                option(id = 1450001300, text = "cobarde", correct = true, audioSrc = "asset:///audio/es/vocab_cobarde.ogg")
            }
            challenge(id = 581000649, lessonId = 12541, type = ChallengeType.INTRO, question = "bill", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("factura"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("factura")) {
                option(id = 1450001301, text = "factura", correct = true, audioSrc = "asset:///audio/es/vocab_factura.ogg")
            }
            challenge(id = 581000650, lessonId = 12541, type = ChallengeType.INTRO, question = "to bleed", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("sangrar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sangrar")) {
                option(id = 1450001302, text = "sangrar", correct = true, audioSrc = "asset:///audio/es/vocab_sangrar.ogg")
            }
            challenge(id = 581000651, lessonId = 12541, type = ChallengeType.INTRO, question = "to transform", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("transformar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("transformar")) {
                option(id = 1450001303, text = "transformar", correct = true, audioSrc = "asset:///audio/es/vocab_transformar.ogg")
            }
            challenge(id = 581000652, lessonId = 12541, type = ChallengeType.INTRO, question = "unit", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("unidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("unidad")) {
                option(id = 1450001304, text = "unidad", correct = true, audioSrc = "asset:///audio/es/vocab_unidad.ogg")
            }
            challenge(id = 581000653, lessonId = 12541, type = ChallengeType.INTRO, question = "demand", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("demanda"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("demanda")) {
                option(id = 1450001305, text = "demanda", correct = true, audioSrc = "asset:///audio/es/vocab_demanda.ogg")
            }
            challenge(id = 581000654, lessonId = 12541, type = ChallengeType.SELECT, question = "Which word means 'only'?", orderIndex = 8) {
                option(id = 1450001306, text = "adulto", correct = false, audioSrc = "asset:///audio/es/vocab_adulto.ogg")
                option(id = 1450001307, text = "cobarde", correct = false, audioSrc = "asset:///audio/es/vocab_cobarde.ogg")
                option(id = 1450001308, text = "únicamente", correct = true, audioSrc = "asset:///audio/es/vocab_uunicamente.ogg")
            }
            challenge(id = 581000655, lessonId = 12541, type = ChallengeType.SELECT, question = "Which word means 'adult'?", orderIndex = 9) {
                option(id = 1450001309, text = "adulto", correct = true, audioSrc = "asset:///audio/es/vocab_adulto.ogg")
                option(id = 1450001310, text = "cobarde", correct = false, audioSrc = "asset:///audio/es/vocab_cobarde.ogg")
                option(id = 1450001311, text = "únicamente", correct = false, audioSrc = "asset:///audio/es/vocab_uunicamente.ogg")
            }
            challenge(id = 581000656, lessonId = 12541, type = ChallengeType.SELECT, question = "Which word means 'coward'?", orderIndex = 10) {
                option(id = 1450001312, text = "adulto", correct = false, audioSrc = "asset:///audio/es/vocab_adulto.ogg")
                option(id = 1450001313, text = "cobarde", correct = true, audioSrc = "asset:///audio/es/vocab_cobarde.ogg")
                option(id = 1450001314, text = "únicamente", correct = false, audioSrc = "asset:///audio/es/vocab_uunicamente.ogg")
            }
            challenge(id = 581000657, lessonId = 12541, type = ChallengeType.SELECT, question = "Which word means 'bill'?", orderIndex = 11) {
                option(id = 1450001315, text = "adulto", correct = false, audioSrc = "asset:///audio/es/vocab_adulto.ogg")
                option(id = 1450001316, text = "factura", correct = true, audioSrc = "asset:///audio/es/vocab_factura.ogg")
                option(id = 1450001317, text = "únicamente", correct = false, audioSrc = "asset:///audio/es/vocab_uunicamente.ogg")
            }
            challenge(id = 581000658, lessonId = 12541, type = ChallengeType.SELECT, question = "Which word means 'to bleed'?", orderIndex = 12) {
                option(id = 1450001318, text = "adulto", correct = false, audioSrc = "asset:///audio/es/vocab_adulto.ogg")
                option(id = 1450001319, text = "sangrar", correct = true, audioSrc = "asset:///audio/es/vocab_sangrar.ogg")
                option(id = 1450001320, text = "únicamente", correct = false, audioSrc = "asset:///audio/es/vocab_uunicamente.ogg")
            }
            challenge(id = 581000659, lessonId = 12541, type = ChallengeType.SELECT, question = "Which word means 'to transform'?", orderIndex = 13) {
                option(id = 1450001321, text = "adulto", correct = false, audioSrc = "asset:///audio/es/vocab_adulto.ogg")
                option(id = 1450001322, text = "transformar", correct = true, audioSrc = "asset:///audio/es/vocab_transformar.ogg")
                option(id = 1450001323, text = "únicamente", correct = false, audioSrc = "asset:///audio/es/vocab_uunicamente.ogg")
            }
            challenge(id = 581000660, lessonId = 12541, type = ChallengeType.SELECT, question = "Which word means 'unit'?", orderIndex = 14) {
                option(id = 1450001324, text = "adulto", correct = false, audioSrc = "asset:///audio/es/vocab_adulto.ogg")
                option(id = 1450001325, text = "unidad", correct = true, audioSrc = "asset:///audio/es/vocab_unidad.ogg")
                option(id = 1450001326, text = "únicamente", correct = false, audioSrc = "asset:///audio/es/vocab_uunicamente.ogg")
            }
            challenge(id = 581000661, lessonId = 12541, type = ChallengeType.SELECT, question = "Which word means 'demand'?", orderIndex = 15) {
                option(id = 1450001327, text = "adulto", correct = false, audioSrc = "asset:///audio/es/vocab_adulto.ogg")
                option(id = 1450001328, text = "demanda", correct = true, audioSrc = "asset:///audio/es/vocab_demanda.ogg")
                option(id = 1450001329, text = "únicamente", correct = false, audioSrc = "asset:///audio/es/vocab_uunicamente.ogg")
            }
            challenge(id = 581000662, lessonId = 12542, type = ChallengeType.INTRO, question = "to satisfy", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("hartar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("hartar")) {
                option(id = 1450001330, text = "hartar", correct = true, audioSrc = "asset:///audio/es/vocab_hartar.ogg")
            }
            challenge(id = 581000663, lessonId = 12542, type = ChallengeType.INTRO, question = "passion", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("pasión"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pasión")) {
                option(id = 1450001331, text = "pasión", correct = true, audioSrc = "asset:///audio/es/vocab_pasioon.ogg")
            }
            challenge(id = 581000664, lessonId = 12542, type = ChallengeType.INTRO, question = "English", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("pirata"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pirata")) {
                option(id = 1450001332, text = "pirata", correct = true, audioSrc = "asset:///audio/es/vocab_pirata.ogg")
            }
            challenge(id = 581000665, lessonId = 12542, type = ChallengeType.INTRO, question = "to estrange", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("alejar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alejar")) {
                option(id = 1450001333, text = "alejar", correct = true, audioSrc = "asset:///audio/es/vocab_alejar.ogg")
            }
            challenge(id = 581000666, lessonId = 12542, type = ChallengeType.INTRO, question = "apparently", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("aparentemente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aparentemente")) {
                option(id = 1450001334, text = "aparentemente", correct = true, audioSrc = "asset:///audio/es/vocab_aparentemente.ogg")
            }
            challenge(id = 581000667, lessonId = 12542, type = ChallengeType.INTRO, question = "courage", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("coraje"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("coraje")) {
                option(id = 1450001335, text = "coraje", correct = true, audioSrc = "asset:///audio/es/vocab_coraje.ogg")
            }
            challenge(id = 581000668, lessonId = 12542, type = ChallengeType.INTRO, question = "inundation", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("inundación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("inundación")) {
                option(id = 1450001336, text = "inundación", correct = true, audioSrc = "asset:///audio/es/vocab_inundacioon.ogg")
            }
            challenge(id = 581000669, lessonId = 12542, type = ChallengeType.INTRO, question = "legend", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("leyenda"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("leyenda")) {
                option(id = 1450001337, text = "leyenda", correct = true, audioSrc = "asset:///audio/es/vocab_leyenda.ogg")
            }
            challenge(id = 581000670, lessonId = 12542, type = ChallengeType.SELECT, question = "Which word means 'to satisfy'?", orderIndex = 8) {
                option(id = 1450001338, text = "hartar", correct = true, audioSrc = "asset:///audio/es/vocab_hartar.ogg")
                option(id = 1450001339, text = "pasión", correct = false, audioSrc = "asset:///audio/es/vocab_pasioon.ogg")
                option(id = 1450001340, text = "pirata", correct = false, audioSrc = "asset:///audio/es/vocab_pirata.ogg")
            }
            challenge(id = 581000671, lessonId = 12542, type = ChallengeType.SELECT, question = "Which word means 'passion'?", orderIndex = 9) {
                option(id = 1450001341, text = "hartar", correct = false, audioSrc = "asset:///audio/es/vocab_hartar.ogg")
                option(id = 1450001342, text = "pasión", correct = true, audioSrc = "asset:///audio/es/vocab_pasioon.ogg")
                option(id = 1450001343, text = "pirata", correct = false, audioSrc = "asset:///audio/es/vocab_pirata.ogg")
            }
            challenge(id = 581000672, lessonId = 12542, type = ChallengeType.SELECT, question = "Which word means 'English'?", orderIndex = 10) {
                option(id = 1450001344, text = "hartar", correct = false, audioSrc = "asset:///audio/es/vocab_hartar.ogg")
                option(id = 1450001345, text = "pasión", correct = false, audioSrc = "asset:///audio/es/vocab_pasioon.ogg")
                option(id = 1450001346, text = "pirata", correct = true, audioSrc = "asset:///audio/es/vocab_pirata.ogg")
            }
            challenge(id = 581000673, lessonId = 12542, type = ChallengeType.SELECT, question = "Which word means 'to estrange'?", orderIndex = 11) {
                option(id = 1450001347, text = "alejar", correct = true, audioSrc = "asset:///audio/es/vocab_alejar.ogg")
                option(id = 1450001348, text = "hartar", correct = false, audioSrc = "asset:///audio/es/vocab_hartar.ogg")
                option(id = 1450001349, text = "pasión", correct = false, audioSrc = "asset:///audio/es/vocab_pasioon.ogg")
            }
            challenge(id = 581000674, lessonId = 12542, type = ChallengeType.SELECT, question = "Which word means 'apparently'?", orderIndex = 12) {
                option(id = 1450001350, text = "aparentemente", correct = true, audioSrc = "asset:///audio/es/vocab_aparentemente.ogg")
                option(id = 1450001351, text = "hartar", correct = false, audioSrc = "asset:///audio/es/vocab_hartar.ogg")
                option(id = 1450001352, text = "pasión", correct = false, audioSrc = "asset:///audio/es/vocab_pasioon.ogg")
            }
            challenge(id = 581000675, lessonId = 12542, type = ChallengeType.SELECT, question = "Which word means 'courage'?", orderIndex = 13) {
                option(id = 1450001353, text = "coraje", correct = true, audioSrc = "asset:///audio/es/vocab_coraje.ogg")
                option(id = 1450001354, text = "hartar", correct = false, audioSrc = "asset:///audio/es/vocab_hartar.ogg")
                option(id = 1450001355, text = "pasión", correct = false, audioSrc = "asset:///audio/es/vocab_pasioon.ogg")
            }
            challenge(id = 581000676, lessonId = 12542, type = ChallengeType.SELECT, question = "Which word means 'inundation'?", orderIndex = 14) {
                option(id = 1450001356, text = "hartar", correct = false, audioSrc = "asset:///audio/es/vocab_hartar.ogg")
                option(id = 1450001357, text = "inundación", correct = true, audioSrc = "asset:///audio/es/vocab_inundacioon.ogg")
                option(id = 1450001358, text = "pasión", correct = false, audioSrc = "asset:///audio/es/vocab_pasioon.ogg")
            }
            challenge(id = 581000677, lessonId = 12542, type = ChallengeType.SELECT, question = "Which word means 'legend'?", orderIndex = 15) {
                option(id = 1450001359, text = "hartar", correct = false, audioSrc = "asset:///audio/es/vocab_hartar.ogg")
                option(id = 1450001360, text = "leyenda", correct = true, audioSrc = "asset:///audio/es/vocab_leyenda.ogg")
                option(id = 1450001361, text = "pasión", correct = false, audioSrc = "asset:///audio/es/vocab_pasioon.ogg")
            }
            challenge(id = 581000678, lessonId = 12543, type = ChallengeType.INTRO, question = "mosquito", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("mosquito"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mosquito")) {
                option(id = 1450001362, text = "mosquito", correct = true, audioSrc = "asset:///audio/es/vocab_mosquito.ogg")
            }
            challenge(id = 581000679, lessonId = 12543, type = ChallengeType.INTRO, question = "to navigate", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("navegar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("navegar")) {
                option(id = 1450001363, text = "navegar", correct = true, audioSrc = "asset:///audio/es/vocab_navegar.ogg")
            }
            challenge(id = 581000680, lessonId = 12543, type = ChallengeType.INTRO, question = "province", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("provincia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("provincia")) {
                option(id = 1450001364, text = "provincia", correct = true, audioSrc = "asset:///audio/es/vocab_provincia.ogg")
            }
            challenge(id = 581000681, lessonId = 12543, type = ChallengeType.INTRO, question = "to commit suicide", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("suicidar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("suicidar")) {
                option(id = 1450001365, text = "suicidar", correct = true, audioSrc = "asset:///audio/es/vocab_suicidar.ogg")
            }
            challenge(id = 581000682, lessonId = 12543, type = ChallengeType.INTRO, question = "German", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("alemán"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alemán")) {
                option(id = 1450001366, text = "alemán", correct = true, audioSrc = "asset:///audio/es/vocab_alemaan.ogg")
            }
            challenge(id = 581000683, lessonId = 12543, type = ChallengeType.INTRO, question = "disgust", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("asco"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("asco")) {
                option(id = 1450001367, text = "asco", correct = true, audioSrc = "asset:///audio/es/vocab_asco.ogg")
            }
            challenge(id = 581000684, lessonId = 12543, type = ChallengeType.INTRO, question = "witch", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("bruja"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("bruja")) {
                option(id = 1450001368, text = "bruja", correct = true, audioSrc = "asset:///audio/es/vocab_bruja.ogg")
            }
            challenge(id = 581000685, lessonId = 12543, type = ChallengeType.INTRO, question = "puppy", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("cachorro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cachorro")) {
                option(id = 1450001369, text = "cachorro", correct = true, audioSrc = "asset:///audio/es/vocab_cachorro.ogg")
            }
            challenge(id = 581000686, lessonId = 12543, type = ChallengeType.SELECT, question = "Which noun names a small flying insect whose bite leaves an itchy bump?", orderIndex = 8) {
                option(id = 1450001370, text = "mosquito", correct = true, audioSrc = "asset:///audio/es/vocab_mosquito.ogg")
                option(id = 1450001371, text = "navegar", correct = false, audioSrc = "asset:///audio/es/vocab_navegar.ogg")
                option(id = 1450001372, text = "provincia", correct = false, audioSrc = "asset:///audio/es/vocab_provincia.ogg")
            }
            challenge(id = 581000687, lessonId = 12543, type = ChallengeType.SELECT, question = "Which word means 'to navigate'?", orderIndex = 9) {
                option(id = 1450001373, text = "mosquito", correct = false, audioSrc = "asset:///audio/es/vocab_mosquito.ogg")
                option(id = 1450001374, text = "navegar", correct = true, audioSrc = "asset:///audio/es/vocab_navegar.ogg")
                option(id = 1450001375, text = "provincia", correct = false, audioSrc = "asset:///audio/es/vocab_provincia.ogg")
            }
            challenge(id = 581000688, lessonId = 12543, type = ChallengeType.SELECT, question = "Which word means 'province'?", orderIndex = 10) {
                option(id = 1450001376, text = "mosquito", correct = false, audioSrc = "asset:///audio/es/vocab_mosquito.ogg")
                option(id = 1450001377, text = "navegar", correct = false, audioSrc = "asset:///audio/es/vocab_navegar.ogg")
                option(id = 1450001378, text = "provincia", correct = true, audioSrc = "asset:///audio/es/vocab_provincia.ogg")
            }
            challenge(id = 581000689, lessonId = 12543, type = ChallengeType.SELECT, question = "Which word means 'to commit suicide'?", orderIndex = 11) {
                option(id = 1450001379, text = "mosquito", correct = false, audioSrc = "asset:///audio/es/vocab_mosquito.ogg")
                option(id = 1450001380, text = "navegar", correct = false, audioSrc = "asset:///audio/es/vocab_navegar.ogg")
                option(id = 1450001381, text = "suicidar", correct = true, audioSrc = "asset:///audio/es/vocab_suicidar.ogg")
            }
            challenge(id = 581000690, lessonId = 12543, type = ChallengeType.SELECT, question = "Which word means 'German'?", orderIndex = 12) {
                option(id = 1450001382, text = "alemán", correct = true, audioSrc = "asset:///audio/es/vocab_alemaan.ogg")
                option(id = 1450001383, text = "mosquito", correct = false, audioSrc = "asset:///audio/es/vocab_mosquito.ogg")
                option(id = 1450001384, text = "navegar", correct = false, audioSrc = "asset:///audio/es/vocab_navegar.ogg")
            }
            challenge(id = 581000691, lessonId = 12543, type = ChallengeType.SELECT, question = "Which word means 'disgust'?", orderIndex = 13) {
                option(id = 1450001385, text = "asco", correct = true, audioSrc = "asset:///audio/es/vocab_asco.ogg")
                option(id = 1450001386, text = "mosquito", correct = false, audioSrc = "asset:///audio/es/vocab_mosquito.ogg")
                option(id = 1450001387, text = "navegar", correct = false, audioSrc = "asset:///audio/es/vocab_navegar.ogg")
            }
            challenge(id = 581000692, lessonId = 12543, type = ChallengeType.SELECT, question = "Which word means 'witch'?", orderIndex = 14) {
                option(id = 1450001388, text = "bruja", correct = true, audioSrc = "asset:///audio/es/vocab_bruja.ogg")
                option(id = 1450001389, text = "mosquito", correct = false, audioSrc = "asset:///audio/es/vocab_mosquito.ogg")
                option(id = 1450001390, text = "navegar", correct = false, audioSrc = "asset:///audio/es/vocab_navegar.ogg")
            }
            challenge(id = 581000693, lessonId = 12543, type = ChallengeType.SELECT, question = "Which word means 'puppy'?", orderIndex = 15) {
                option(id = 1450001391, text = "cachorro", correct = true, audioSrc = "asset:///audio/es/vocab_cachorro.ogg")
                option(id = 1450001392, text = "mosquito", correct = false, audioSrc = "asset:///audio/es/vocab_mosquito.ogg")
                option(id = 1450001393, text = "navegar", correct = false, audioSrc = "asset:///audio/es/vocab_navegar.ogg")
            }
            challenge(id = 581000694, lessonId = 12544, type = ChallengeType.INTRO, question = "cook", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("cocinero"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cocinero")) {
                option(id = 1450001394, text = "cocinero", correct = true, audioSrc = "asset:///audio/es/vocab_cocinero.ogg")
            }
            challenge(id = 581000695, lessonId = 12544, type = ChallengeType.INTRO, question = "to sew", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("coser"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("coser")) {
                option(id = 1450001395, text = "coser", correct = true, audioSrc = "asset:///audio/es/vocab_coser.ogg")
            }
            challenge(id = 581000696, lessonId = 12544, type = ChallengeType.INTRO, question = "crime", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("delito"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("delito")) {
                option(id = 1450001396, text = "delito", correct = true, audioSrc = "asset:///audio/es/vocab_delito.ogg")
            }
            challenge(id = 581000697, lessonId = 12544, type = ChallengeType.INTRO, question = "obligation", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("obligación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("obligación")) {
                option(id = 1450001397, text = "obligación", correct = true, audioSrc = "asset:///audio/es/vocab_obligacioon.ogg")
            }
            challenge(id = 581000698, lessonId = 12544, type = ChallengeType.INTRO, question = "break", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("pausa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pausa")) {
                option(id = 1450001398, text = "pausa", correct = true, audioSrc = "asset:///audio/es/vocab_pausa.ogg")
            }
            challenge(id = 581000699, lessonId = 12544, type = ChallengeType.INTRO, question = "mainly", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("principalmente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("principalmente")) {
                option(id = 1450001399, text = "principalmente", correct = true, audioSrc = "asset:///audio/es/vocab_principalmente.ogg")
            }
            challenge(id = 581000700, lessonId = 12544, type = ChallengeType.INTRO, question = "to conquer", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("rendir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("rendir")) {
                option(id = 1450001400, text = "rendir", correct = true, audioSrc = "asset:///audio/es/vocab_rendir.ogg")
            }
            challenge(id = 581000701, lessonId = 12544, type = ChallengeType.INTRO, question = "to clarify", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("aclarar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aclarar")) {
                option(id = 1450001401, text = "aclarar", correct = true, audioSrc = "asset:///audio/es/vocab_aclarar.ogg")
            }
            challenge(id = 581000702, lessonId = 12544, type = ChallengeType.SELECT, question = "Which word means 'cook'?", orderIndex = 8) {
                option(id = 1450001402, text = "cocinero", correct = true, audioSrc = "asset:///audio/es/vocab_cocinero.ogg")
                option(id = 1450001403, text = "coser", correct = false, audioSrc = "asset:///audio/es/vocab_coser.ogg")
                option(id = 1450001404, text = "delito", correct = false, audioSrc = "asset:///audio/es/vocab_delito.ogg")
            }
            challenge(id = 581000703, lessonId = 12544, type = ChallengeType.SELECT, question = "Which word means 'to sew'?", orderIndex = 9) {
                option(id = 1450001405, text = "cocinero", correct = false, audioSrc = "asset:///audio/es/vocab_cocinero.ogg")
                option(id = 1450001406, text = "coser", correct = true, audioSrc = "asset:///audio/es/vocab_coser.ogg")
                option(id = 1450001407, text = "delito", correct = false, audioSrc = "asset:///audio/es/vocab_delito.ogg")
            }
            challenge(id = 581000704, lessonId = 12544, type = ChallengeType.SELECT, question = "Which word means 'crime'?", orderIndex = 10) {
                option(id = 1450001408, text = "cocinero", correct = false, audioSrc = "asset:///audio/es/vocab_cocinero.ogg")
                option(id = 1450001409, text = "coser", correct = false, audioSrc = "asset:///audio/es/vocab_coser.ogg")
                option(id = 1450001410, text = "delito", correct = true, audioSrc = "asset:///audio/es/vocab_delito.ogg")
            }
            challenge(id = 581000705, lessonId = 12544, type = ChallengeType.SELECT, question = "Which word means 'obligation'?", orderIndex = 11) {
                option(id = 1450001411, text = "cocinero", correct = false, audioSrc = "asset:///audio/es/vocab_cocinero.ogg")
                option(id = 1450001412, text = "coser", correct = false, audioSrc = "asset:///audio/es/vocab_coser.ogg")
                option(id = 1450001413, text = "obligación", correct = true, audioSrc = "asset:///audio/es/vocab_obligacioon.ogg")
            }
            challenge(id = 581000706, lessonId = 12544, type = ChallengeType.SELECT, question = "Which word means 'break'?", orderIndex = 12) {
                option(id = 1450001414, text = "cocinero", correct = false, audioSrc = "asset:///audio/es/vocab_cocinero.ogg")
                option(id = 1450001415, text = "coser", correct = false, audioSrc = "asset:///audio/es/vocab_coser.ogg")
                option(id = 1450001416, text = "pausa", correct = true, audioSrc = "asset:///audio/es/vocab_pausa.ogg")
            }
            challenge(id = 581000707, lessonId = 12544, type = ChallengeType.SELECT, question = "Which word means 'mainly'?", orderIndex = 13) {
                option(id = 1450001417, text = "cocinero", correct = false, audioSrc = "asset:///audio/es/vocab_cocinero.ogg")
                option(id = 1450001418, text = "coser", correct = false, audioSrc = "asset:///audio/es/vocab_coser.ogg")
                option(id = 1450001419, text = "principalmente", correct = true, audioSrc = "asset:///audio/es/vocab_principalmente.ogg")
            }
            challenge(id = 581000708, lessonId = 12544, type = ChallengeType.SELECT, question = "Which word means 'to conquer'?", orderIndex = 14) {
                option(id = 1450001420, text = "cocinero", correct = false, audioSrc = "asset:///audio/es/vocab_cocinero.ogg")
                option(id = 1450001421, text = "coser", correct = false, audioSrc = "asset:///audio/es/vocab_coser.ogg")
                option(id = 1450001422, text = "rendir", correct = true, audioSrc = "asset:///audio/es/vocab_rendir.ogg")
            }
            challenge(id = 581000709, lessonId = 12544, type = ChallengeType.SELECT, question = "Which word means 'to clarify'?", orderIndex = 15) {
                option(id = 1450001423, text = "aclarar", correct = true, audioSrc = "asset:///audio/es/vocab_aclarar.ogg")
                option(id = 1450001424, text = "cocinero", correct = false, audioSrc = "asset:///audio/es/vocab_cocinero.ogg")
                option(id = 1450001425, text = "coser", correct = false, audioSrc = "asset:///audio/es/vocab_coser.ogg")
            }
            challenge(id = 581000710, lessonId = 12545, type = ChallengeType.INTRO, question = "campaign", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("campaña"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("campaña")) {
                option(id = 1450001426, text = "campaña", correct = true, audioSrc = "asset:///audio/es/vocab_campanna.ogg")
            }
            challenge(id = 581000711, lessonId = 12545, type = ChallengeType.INTRO, question = "existence", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("existencia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("existencia")) {
                option(id = 1450001427, text = "existencia", correct = true, audioSrc = "asset:///audio/es/vocab_existencia.ogg")
            }
            challenge(id = 581000712, lessonId = 12545, type = ChallengeType.INTRO, question = "ship", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("nave"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("nave")) {
                option(id = 1450001428, text = "nave", correct = true, audioSrc = "asset:///audio/es/vocab_nave.ogg")
            }
            challenge(id = 581000713, lessonId = 12545, type = ChallengeType.INTRO, question = "precisely", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("precisamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("precisamente")) {
                option(id = 1450001429, text = "precisamente", correct = true, audioSrc = "asset:///audio/es/vocab_precisamente.ogg")
            }
            challenge(id = 581000714, lessonId = 12545, type = ChallengeType.INTRO, question = "to avenge", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("vengar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vengar")) {
                option(id = 1450001430, text = "vengar", correct = true, audioSrc = "asset:///audio/es/vocab_vengar.ogg")
            }
            challenge(id = 581000715, lessonId = 12545, type = ChallengeType.INTRO, question = "virus", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("virus"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("virus")) {
                option(id = 1450001431, text = "virus", correct = true, audioSrc = "asset:///audio/es/vocab_virus.ogg")
            }
            challenge(id = 581000716, lessonId = 12545, type = ChallengeType.INTRO, question = "to blame", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("culpar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("culpar")) {
                option(id = 1450001432, text = "culpar", correct = true, audioSrc = "asset:///audio/es/vocab_culpar.ogg")
            }
            challenge(id = 581000717, lessonId = 12545, type = ChallengeType.INTRO, question = "pilot", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("piloto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("piloto")) {
                option(id = 1450001433, text = "piloto", correct = true, audioSrc = "asset:///audio/es/vocab_piloto.ogg")
            }
            challenge(id = 581000718, lessonId = 12545, type = ChallengeType.SELECT, question = "Which word means 'campaign'?", orderIndex = 8) {
                option(id = 1450001434, text = "campaña", correct = true, audioSrc = "asset:///audio/es/vocab_campanna.ogg")
                option(id = 1450001435, text = "existencia", correct = false, audioSrc = "asset:///audio/es/vocab_existencia.ogg")
                option(id = 1450001436, text = "nave", correct = false, audioSrc = "asset:///audio/es/vocab_nave.ogg")
            }
            challenge(id = 581000719, lessonId = 12545, type = ChallengeType.SELECT, question = "Which word means 'existence'?", orderIndex = 9) {
                option(id = 1450001437, text = "campaña", correct = false, audioSrc = "asset:///audio/es/vocab_campanna.ogg")
                option(id = 1450001438, text = "existencia", correct = true, audioSrc = "asset:///audio/es/vocab_existencia.ogg")
                option(id = 1450001439, text = "nave", correct = false, audioSrc = "asset:///audio/es/vocab_nave.ogg")
            }
            challenge(id = 581000720, lessonId = 12545, type = ChallengeType.SELECT, question = "Which word means 'ship'?", orderIndex = 10) {
                option(id = 1450001440, text = "campaña", correct = false, audioSrc = "asset:///audio/es/vocab_campanna.ogg")
                option(id = 1450001441, text = "existencia", correct = false, audioSrc = "asset:///audio/es/vocab_existencia.ogg")
                option(id = 1450001442, text = "nave", correct = true, audioSrc = "asset:///audio/es/vocab_nave.ogg")
            }
            challenge(id = 581000721, lessonId = 12545, type = ChallengeType.SELECT, question = "Which word means 'precisely'?", orderIndex = 11) {
                option(id = 1450001443, text = "campaña", correct = false, audioSrc = "asset:///audio/es/vocab_campanna.ogg")
                option(id = 1450001444, text = "existencia", correct = false, audioSrc = "asset:///audio/es/vocab_existencia.ogg")
                option(id = 1450001445, text = "precisamente", correct = true, audioSrc = "asset:///audio/es/vocab_precisamente.ogg")
            }
            challenge(id = 581000722, lessonId = 12545, type = ChallengeType.SELECT, question = "Which word means 'to avenge'?", orderIndex = 12) {
                option(id = 1450001446, text = "campaña", correct = false, audioSrc = "asset:///audio/es/vocab_campanna.ogg")
                option(id = 1450001447, text = "existencia", correct = false, audioSrc = "asset:///audio/es/vocab_existencia.ogg")
                option(id = 1450001448, text = "vengar", correct = true, audioSrc = "asset:///audio/es/vocab_vengar.ogg")
            }
            challenge(id = 581000723, lessonId = 12545, type = ChallengeType.SELECT, question = "Which noun names a microscopic infectious agent that multiplies inside host cells?", orderIndex = 13) {
                option(id = 1450001449, text = "campaña", correct = false, audioSrc = "asset:///audio/es/vocab_campanna.ogg")
                option(id = 1450001450, text = "existencia", correct = false, audioSrc = "asset:///audio/es/vocab_existencia.ogg")
                option(id = 1450001451, text = "virus", correct = true, audioSrc = "asset:///audio/es/vocab_virus.ogg")
            }
            challenge(id = 581000724, lessonId = 12545, type = ChallengeType.SELECT, question = "Which word means 'to blame'?", orderIndex = 14) {
                option(id = 1450001452, text = "campaña", correct = false, audioSrc = "asset:///audio/es/vocab_campanna.ogg")
                option(id = 1450001453, text = "culpar", correct = true, audioSrc = "asset:///audio/es/vocab_culpar.ogg")
                option(id = 1450001454, text = "existencia", correct = false, audioSrc = "asset:///audio/es/vocab_existencia.ogg")
            }
            challenge(id = 581000725, lessonId = 12545, type = ChallengeType.SELECT, question = "Which word means 'pilot'?", orderIndex = 15) {
                option(id = 1450001455, text = "campaña", correct = false, audioSrc = "asset:///audio/es/vocab_campanna.ogg")
                option(id = 1450001456, text = "existencia", correct = false, audioSrc = "asset:///audio/es/vocab_existencia.ogg")
                option(id = 1450001457, text = "piloto", correct = true, audioSrc = "asset:///audio/es/vocab_piloto.ogg")
            }
            challenge(id = 581000726, lessonId = 12546, type = ChallengeType.INTRO, question = "rat", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("rata"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("rata")) {
                option(id = 1450001458, text = "rata", correct = true, audioSrc = "asset:///audio/es/vocab_rata.ogg")
            }
            challenge(id = 581000727, lessonId = 12546, type = ChallengeType.INTRO, question = "back", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("revés"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("revés")) {
                option(id = 1450001459, text = "revés", correct = true, audioSrc = "asset:///audio/es/vocab_revees.ogg")
            }
            challenge(id = 581000728, lessonId = 12546, type = ChallengeType.INTRO, question = "translator", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("traductor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("traductor")) {
                option(id = 1450001460, text = "traductor", correct = true, audioSrc = "asset:///audio/es/vocab_traductor.ogg")
            }
            challenge(id = 581000729, lessonId = 12546, type = ChallengeType.INTRO, question = "treatment", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("tratamiento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tratamiento")) {
                option(id = 1450001461, text = "tratamiento", correct = true, audioSrc = "asset:///audio/es/vocab_tratamiento.ogg")
            }
            challenge(id = 581000730, lessonId = 12546, type = ChallengeType.INTRO, question = "agent", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("agente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("agente")) {
                option(id = 1450001462, text = "agente", correct = true, audioSrc = "asset:///audio/es/vocab_agente.ogg")
            }
            challenge(id = 581000731, lessonId = 12546, type = ChallengeType.INTRO, question = "constantly", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("constantemente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("constantemente")) {
                option(id = 1450001463, text = "constantemente", correct = true, audioSrc = "asset:///audio/es/vocab_constantemente.ogg")
            }
            challenge(id = 581000732, lessonId = 12546, type = ChallengeType.INTRO, question = "tap", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("grifo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("grifo")) {
                option(id = 1450001464, text = "grifo", correct = true, audioSrc = "asset:///audio/es/vocab_grifo.ogg")
            }
            challenge(id = 581000733, lessonId = 12546, type = ChallengeType.INTRO, question = "to sculpt", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tallar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tallar")) {
                option(id = 1450001465, text = "tallar", correct = true, audioSrc = "asset:///audio/es/vocab_tallar.ogg")
            }
            challenge(id = 581000734, lessonId = 12546, type = ChallengeType.SELECT, question = "Which word means 'rat'?", orderIndex = 8) {
                option(id = 1450001466, text = "rata", correct = true, audioSrc = "asset:///audio/es/vocab_rata.ogg")
                option(id = 1450001467, text = "revés", correct = false, audioSrc = "asset:///audio/es/vocab_revees.ogg")
                option(id = 1450001468, text = "traductor", correct = false, audioSrc = "asset:///audio/es/vocab_traductor.ogg")
            }
            challenge(id = 581000735, lessonId = 12546, type = ChallengeType.SELECT, question = "Which word means 'back'?", orderIndex = 9) {
                option(id = 1450001469, text = "rata", correct = false, audioSrc = "asset:///audio/es/vocab_rata.ogg")
                option(id = 1450001470, text = "revés", correct = true, audioSrc = "asset:///audio/es/vocab_revees.ogg")
                option(id = 1450001471, text = "traductor", correct = false, audioSrc = "asset:///audio/es/vocab_traductor.ogg")
            }
            challenge(id = 581000736, lessonId = 12546, type = ChallengeType.SELECT, question = "Which word means 'translator'?", orderIndex = 10) {
                option(id = 1450001472, text = "rata", correct = false, audioSrc = "asset:///audio/es/vocab_rata.ogg")
                option(id = 1450001473, text = "revés", correct = false, audioSrc = "asset:///audio/es/vocab_revees.ogg")
                option(id = 1450001474, text = "traductor", correct = true, audioSrc = "asset:///audio/es/vocab_traductor.ogg")
            }
            challenge(id = 581000737, lessonId = 12546, type = ChallengeType.SELECT, question = "Which word means 'treatment'?", orderIndex = 11) {
                option(id = 1450001475, text = "rata", correct = false, audioSrc = "asset:///audio/es/vocab_rata.ogg")
                option(id = 1450001476, text = "revés", correct = false, audioSrc = "asset:///audio/es/vocab_revees.ogg")
                option(id = 1450001477, text = "tratamiento", correct = true, audioSrc = "asset:///audio/es/vocab_tratamiento.ogg")
            }
            challenge(id = 581000738, lessonId = 12546, type = ChallengeType.SELECT, question = "Which word means 'agent'?", orderIndex = 12) {
                option(id = 1450001478, text = "agente", correct = true, audioSrc = "asset:///audio/es/vocab_agente.ogg")
                option(id = 1450001479, text = "rata", correct = false, audioSrc = "asset:///audio/es/vocab_rata.ogg")
                option(id = 1450001480, text = "revés", correct = false, audioSrc = "asset:///audio/es/vocab_revees.ogg")
            }
            challenge(id = 581000739, lessonId = 12546, type = ChallengeType.SELECT, question = "Which word means 'constantly'?", orderIndex = 13) {
                option(id = 1450001481, text = "constantemente", correct = true, audioSrc = "asset:///audio/es/vocab_constantemente.ogg")
                option(id = 1450001482, text = "rata", correct = false, audioSrc = "asset:///audio/es/vocab_rata.ogg")
                option(id = 1450001483, text = "revés", correct = false, audioSrc = "asset:///audio/es/vocab_revees.ogg")
            }
            challenge(id = 581000740, lessonId = 12546, type = ChallengeType.SELECT, question = "Which word means 'tap'?", orderIndex = 14) {
                option(id = 1450001484, text = "grifo", correct = true, audioSrc = "asset:///audio/es/vocab_grifo.ogg")
                option(id = 1450001485, text = "rata", correct = false, audioSrc = "asset:///audio/es/vocab_rata.ogg")
                option(id = 1450001486, text = "revés", correct = false, audioSrc = "asset:///audio/es/vocab_revees.ogg")
            }
            challenge(id = 581000741, lessonId = 12546, type = ChallengeType.SELECT, question = "Which word means 'to sculpt'?", orderIndex = 15) {
                option(id = 1450001487, text = "rata", correct = false, audioSrc = "asset:///audio/es/vocab_rata.ogg")
                option(id = 1450001488, text = "revés", correct = false, audioSrc = "asset:///audio/es/vocab_revees.ogg")
                option(id = 1450001489, text = "tallar", correct = true, audioSrc = "asset:///audio/es/vocab_tallar.ogg")
            }
            challenge(id = 581000742, lessonId = 12547, type = ChallengeType.INTRO, question = "fuel", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("combustible"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("combustible")) {
                option(id = 1450001490, text = "combustible", correct = true, audioSrc = "asset:///audio/es/vocab_combustible.ogg")
            }
            challenge(id = 581000743, lessonId = 12547, type = ChallengeType.INTRO, question = "defect", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("defecto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("defecto")) {
                option(id = 1450001491, text = "defecto", correct = true, audioSrc = "asset:///audio/es/vocab_defecto.ogg")
            }
            challenge(id = 581000744, lessonId = 12547, type = ChallengeType.INTRO, question = "explosion", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("explosión"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("explosión")) {
                option(id = 1450001492, text = "explosión", correct = true, audioSrc = "asset:///audio/es/vocab_explosioon.ogg")
            }
            challenge(id = 581000745, lessonId = 12547, type = ChallengeType.INTRO, question = "mutually", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("mutuamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mutuamente")) {
                option(id = 1450001493, text = "mutuamente", correct = true, audioSrc = "asset:///audio/es/vocab_mutuamente.ogg")
            }
            challenge(id = 581000746, lessonId = 12547, type = ChallengeType.INTRO, question = "to darken", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("oscurecer"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("oscurecer")) {
                option(id = 1450001494, text = "oscurecer", correct = true, audioSrc = "asset:///audio/es/vocab_oscurecer.ogg")
            }
            challenge(id = 581000747, lessonId = 12547, type = ChallengeType.INTRO, question = "prisoner", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("prisionero"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("prisionero")) {
                option(id = 1450001495, text = "prisionero", correct = true, audioSrc = "asset:///audio/es/vocab_prisionero.ogg")
            }
            challenge(id = 581000748, lessonId = 12547, type = ChallengeType.INTRO, question = "throw", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("tiro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tiro")) {
                option(id = 1450001496, text = "tiro", correct = true, audioSrc = "asset:///audio/es/vocab_tiro.ogg")
            }
            challenge(id = 581000749, lessonId = 12547, type = ChallengeType.INTRO, question = "to betray", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("traicionar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("traicionar")) {
                option(id = 1450001497, text = "traicionar", correct = true, audioSrc = "asset:///audio/es/vocab_traicionar.ogg")
            }
            challenge(id = 581000750, lessonId = 12547, type = ChallengeType.SELECT, question = "Which word means 'fuel'?", orderIndex = 8) {
                option(id = 1450001498, text = "combustible", correct = true, audioSrc = "asset:///audio/es/vocab_combustible.ogg")
                option(id = 1450001499, text = "defecto", correct = false, audioSrc = "asset:///audio/es/vocab_defecto.ogg")
                option(id = 1450001500, text = "explosión", correct = false, audioSrc = "asset:///audio/es/vocab_explosioon.ogg")
            }
            challenge(id = 581000751, lessonId = 12547, type = ChallengeType.SELECT, question = "Which word means 'defect'?", orderIndex = 9) {
                option(id = 1450001501, text = "combustible", correct = false, audioSrc = "asset:///audio/es/vocab_combustible.ogg")
                option(id = 1450001502, text = "defecto", correct = true, audioSrc = "asset:///audio/es/vocab_defecto.ogg")
                option(id = 1450001503, text = "explosión", correct = false, audioSrc = "asset:///audio/es/vocab_explosioon.ogg")
            }
            challenge(id = 581000752, lessonId = 12547, type = ChallengeType.SELECT, question = "Which noun names a sudden, violent burst of energy accompanied by a loud blast?", orderIndex = 10) {
                option(id = 1450001504, text = "combustible", correct = false, audioSrc = "asset:///audio/es/vocab_combustible.ogg")
                option(id = 1450001505, text = "defecto", correct = false, audioSrc = "asset:///audio/es/vocab_defecto.ogg")
                option(id = 1450001506, text = "explosión", correct = true, audioSrc = "asset:///audio/es/vocab_explosioon.ogg")
            }
            challenge(id = 581000753, lessonId = 12547, type = ChallengeType.SELECT, question = "Which word means 'mutually'?", orderIndex = 11) {
                option(id = 1450001507, text = "combustible", correct = false, audioSrc = "asset:///audio/es/vocab_combustible.ogg")
                option(id = 1450001508, text = "defecto", correct = false, audioSrc = "asset:///audio/es/vocab_defecto.ogg")
                option(id = 1450001509, text = "mutuamente", correct = true, audioSrc = "asset:///audio/es/vocab_mutuamente.ogg")
            }
            challenge(id = 581000754, lessonId = 12547, type = ChallengeType.SELECT, question = "Which word means 'to darken'?", orderIndex = 12) {
                option(id = 1450001510, text = "combustible", correct = false, audioSrc = "asset:///audio/es/vocab_combustible.ogg")
                option(id = 1450001511, text = "defecto", correct = false, audioSrc = "asset:///audio/es/vocab_defecto.ogg")
                option(id = 1450001512, text = "oscurecer", correct = true, audioSrc = "asset:///audio/es/vocab_oscurecer.ogg")
            }
            challenge(id = 581000755, lessonId = 12547, type = ChallengeType.SELECT, question = "Which word means 'prisoner'?", orderIndex = 13) {
                option(id = 1450001513, text = "combustible", correct = false, audioSrc = "asset:///audio/es/vocab_combustible.ogg")
                option(id = 1450001514, text = "defecto", correct = false, audioSrc = "asset:///audio/es/vocab_defecto.ogg")
                option(id = 1450001515, text = "prisionero", correct = true, audioSrc = "asset:///audio/es/vocab_prisionero.ogg")
            }
            challenge(id = 581000756, lessonId = 12547, type = ChallengeType.SELECT, question = "Which word means 'throw'?", orderIndex = 14) {
                option(id = 1450001516, text = "combustible", correct = false, audioSrc = "asset:///audio/es/vocab_combustible.ogg")
                option(id = 1450001517, text = "defecto", correct = false, audioSrc = "asset:///audio/es/vocab_defecto.ogg")
                option(id = 1450001518, text = "tiro", correct = true, audioSrc = "asset:///audio/es/vocab_tiro.ogg")
            }
            challenge(id = 581000757, lessonId = 12547, type = ChallengeType.SELECT, question = "Which word means 'to betray'?", orderIndex = 15) {
                option(id = 1450001519, text = "combustible", correct = false, audioSrc = "asset:///audio/es/vocab_combustible.ogg")
                option(id = 1450001520, text = "defecto", correct = false, audioSrc = "asset:///audio/es/vocab_defecto.ogg")
                option(id = 1450001521, text = "traicionar", correct = true, audioSrc = "asset:///audio/es/vocab_traicionar.ogg")
            }
            challenge(id = 581000758, lessonId = 12548, type = ChallengeType.INTRO, question = "crib", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("belén"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("belén")) {
                option(id = 1450001522, text = "belén", correct = true, audioSrc = "asset:///audio/es/vocab_beleen.ogg")
            }
            challenge(id = 581000759, lessonId = 12548, type = ChallengeType.INTRO, question = "dozen", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("docena"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("docena")) {
                option(id = 1450001523, text = "docena", correct = true, audioSrc = "asset:///audio/es/vocab_docena.ogg")
            }
            challenge(id = 581000760, lessonId = 12548, type = ChallengeType.INTRO, question = "excess", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("exceso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("exceso")) {
                option(id = 1450001524, text = "exceso", correct = true, audioSrc = "asset:///audio/es/vocab_exceso.ogg")
            }
            challenge(id = 581000761, lessonId = 12548, type = ChallengeType.INTRO, question = "garage", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("garaje"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("garaje")) {
                option(id = 1450001525, text = "garaje", correct = true, audioSrc = "asset:///audio/es/vocab_garaje.ogg")
            }
            challenge(id = 581000762, lessonId = 12548, type = ChallengeType.INTRO, question = "incredibly", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("increíblemente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("increíblemente")) {
                option(id = 1450001526, text = "increíblemente", correct = true, audioSrc = "asset:///audio/es/vocab_increiiblemente.ogg")
            }
            challenge(id = 581000763, lessonId = 12548, type = ChallengeType.INTRO, question = "hare", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("liebre"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("liebre")) {
                option(id = 1450001527, text = "liebre", correct = true, audioSrc = "asset:///audio/es/vocab_liebre.ogg")
            }
            challenge(id = 581000764, lessonId = 12548, type = ChallengeType.INTRO, question = "to explain", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("parir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("parir")) {
                option(id = 1450001528, text = "parir", correct = true, audioSrc = "asset:///audio/es/vocab_parir.ogg")
            }
            challenge(id = 581000765, lessonId = 12548, type = ChallengeType.INTRO, question = "a reason", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("porqué"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("porqué")) {
                option(id = 1450001529, text = "porqué", correct = true, audioSrc = "asset:///audio/es/vocab_porquee.ogg")
            }
            challenge(id = 581000766, lessonId = 12548, type = ChallengeType.SELECT, question = "Which word means 'crib'?", orderIndex = 8) {
                option(id = 1450001530, text = "belén", correct = true, audioSrc = "asset:///audio/es/vocab_beleen.ogg")
                option(id = 1450001531, text = "docena", correct = false, audioSrc = "asset:///audio/es/vocab_docena.ogg")
                option(id = 1450001532, text = "exceso", correct = false, audioSrc = "asset:///audio/es/vocab_exceso.ogg")
            }
            challenge(id = 581000767, lessonId = 12548, type = ChallengeType.SELECT, question = "Which word means 'dozen'?", orderIndex = 9) {
                option(id = 1450001533, text = "belén", correct = false, audioSrc = "asset:///audio/es/vocab_beleen.ogg")
                option(id = 1450001534, text = "docena", correct = true, audioSrc = "asset:///audio/es/vocab_docena.ogg")
                option(id = 1450001535, text = "exceso", correct = false, audioSrc = "asset:///audio/es/vocab_exceso.ogg")
            }
            challenge(id = 581000768, lessonId = 12548, type = ChallengeType.SELECT, question = "Which word means 'excess'?", orderIndex = 10) {
                option(id = 1450001536, text = "belén", correct = false, audioSrc = "asset:///audio/es/vocab_beleen.ogg")
                option(id = 1450001537, text = "docena", correct = false, audioSrc = "asset:///audio/es/vocab_docena.ogg")
                option(id = 1450001538, text = "exceso", correct = true, audioSrc = "asset:///audio/es/vocab_exceso.ogg")
            }
            challenge(id = 581000769, lessonId = 12548, type = ChallengeType.SELECT, question = "Which word means 'garage'?", orderIndex = 11) {
                option(id = 1450001539, text = "belén", correct = false, audioSrc = "asset:///audio/es/vocab_beleen.ogg")
                option(id = 1450001540, text = "docena", correct = false, audioSrc = "asset:///audio/es/vocab_docena.ogg")
                option(id = 1450001541, text = "garaje", correct = true, audioSrc = "asset:///audio/es/vocab_garaje.ogg")
            }
            challenge(id = 581000770, lessonId = 12548, type = ChallengeType.SELECT, question = "Which word means 'incredibly'?", orderIndex = 12) {
                option(id = 1450001542, text = "belén", correct = false, audioSrc = "asset:///audio/es/vocab_beleen.ogg")
                option(id = 1450001543, text = "docena", correct = false, audioSrc = "asset:///audio/es/vocab_docena.ogg")
                option(id = 1450001544, text = "increíblemente", correct = true, audioSrc = "asset:///audio/es/vocab_increiiblemente.ogg")
            }
            challenge(id = 581000771, lessonId = 12548, type = ChallengeType.SELECT, question = "Which word means 'hare'?", orderIndex = 13) {
                option(id = 1450001545, text = "belén", correct = false, audioSrc = "asset:///audio/es/vocab_beleen.ogg")
                option(id = 1450001546, text = "docena", correct = false, audioSrc = "asset:///audio/es/vocab_docena.ogg")
                option(id = 1450001547, text = "liebre", correct = true, audioSrc = "asset:///audio/es/vocab_liebre.ogg")
            }
            challenge(id = 581000772, lessonId = 12548, type = ChallengeType.SELECT, question = "Which word means 'to explain'?", orderIndex = 14) {
                option(id = 1450001548, text = "belén", correct = false, audioSrc = "asset:///audio/es/vocab_beleen.ogg")
                option(id = 1450001549, text = "docena", correct = false, audioSrc = "asset:///audio/es/vocab_docena.ogg")
                option(id = 1450001550, text = "parir", correct = true, audioSrc = "asset:///audio/es/vocab_parir.ogg")
            }
            challenge(id = 581000773, lessonId = 12548, type = ChallengeType.SELECT, question = "Which word means 'a reason'?", orderIndex = 15) {
                option(id = 1450001551, text = "belén", correct = false, audioSrc = "asset:///audio/es/vocab_beleen.ogg")
                option(id = 1450001552, text = "docena", correct = false, audioSrc = "asset:///audio/es/vocab_docena.ogg")
                option(id = 1450001553, text = "porqué", correct = true, audioSrc = "asset:///audio/es/vocab_porquee.ogg")
            }
            challenge(id = 581000774, lessonId = 12549, type = ChallengeType.INTRO, question = "in a simple manner", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("sencillamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sencillamente")) {
                option(id = 1450001554, text = "sencillamente", correct = true, audioSrc = "asset:///audio/es/vocab_sencillamente.ogg")
            }
            challenge(id = 581000775, lessonId = 12549, type = ChallengeType.INTRO, question = "cadaver", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("cadáver"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cadáver")) {
                option(id = 1450001555, text = "cadáver", correct = true, audioSrc = "asset:///audio/es/vocab_cadaaver.ogg")
            }
            challenge(id = 581000776, lessonId = 12549, type = ChallengeType.INTRO, question = "fall", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("caída"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("caída")) {
                option(id = 1450001556, text = "caída", correct = true, audioSrc = "asset:///audio/es/vocab_caiida.ogg")
            }
            challenge(id = 581000777, lessonId = 12549, type = ChallengeType.INTRO, question = "ribbon", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("cinta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cinta")) {
                option(id = 1450001557, text = "cinta", correct = true, audioSrc = "asset:///audio/es/vocab_cinta.ogg")
            }
            challenge(id = 581000778, lessonId = 12549, type = ChallengeType.INTRO, question = "fiction", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("ficción"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ficción")) {
                option(id = 1450001558, text = "ficción", correct = true, audioSrc = "asset:///audio/es/vocab_ficcioon.ogg")
            }
            challenge(id = 581000779, lessonId = 12549, type = ChallengeType.INTRO, question = "insult", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("insulto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("insulto")) {
                option(id = 1450001559, text = "insulto", correct = true, audioSrc = "asset:///audio/es/vocab_insulto.ogg")
            }
            challenge(id = 581000780, lessonId = 12549, type = ChallengeType.INTRO, question = "to fight", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("lidiar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("lidiar")) {
                option(id = 1450001560, text = "lidiar", correct = true, audioSrc = "asset:///audio/es/vocab_lidiar.ogg")
            }
            challenge(id = 581000781, lessonId = 12549, type = ChallengeType.INTRO, question = "mate", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("mate"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mate")) {
                option(id = 1450001561, text = "mate", correct = true, audioSrc = "asset:///audio/es/vocab_mate.ogg")
            }
            challenge(id = 581000782, lessonId = 12549, type = ChallengeType.SELECT, question = "Which word means 'in a simple manner'?", orderIndex = 8) {
                option(id = 1450001562, text = "cadáver", correct = false, audioSrc = "asset:///audio/es/vocab_cadaaver.ogg")
                option(id = 1450001563, text = "caída", correct = false, audioSrc = "asset:///audio/es/vocab_caiida.ogg")
                option(id = 1450001564, text = "sencillamente", correct = true, audioSrc = "asset:///audio/es/vocab_sencillamente.ogg")
            }
            challenge(id = 581000783, lessonId = 12549, type = ChallengeType.SELECT, question = "Which noun names a dead human body, especially in a medical or legal context?", orderIndex = 9) {
                option(id = 1450001565, text = "cadáver", correct = true, audioSrc = "asset:///audio/es/vocab_cadaaver.ogg")
                option(id = 1450001566, text = "caída", correct = false, audioSrc = "asset:///audio/es/vocab_caiida.ogg")
                option(id = 1450001567, text = "sencillamente", correct = false, audioSrc = "asset:///audio/es/vocab_sencillamente.ogg")
            }
            challenge(id = 581000784, lessonId = 12549, type = ChallengeType.SELECT, question = "Which word means 'fall'?", orderIndex = 10) {
                option(id = 1450001568, text = "cadáver", correct = false, audioSrc = "asset:///audio/es/vocab_cadaaver.ogg")
                option(id = 1450001569, text = "caída", correct = true, audioSrc = "asset:///audio/es/vocab_caiida.ogg")
                option(id = 1450001570, text = "sencillamente", correct = false, audioSrc = "asset:///audio/es/vocab_sencillamente.ogg")
            }
            challenge(id = 581000785, lessonId = 12549, type = ChallengeType.SELECT, question = "Which word means 'ribbon'?", orderIndex = 11) {
                option(id = 1450001571, text = "cadáver", correct = false, audioSrc = "asset:///audio/es/vocab_cadaaver.ogg")
                option(id = 1450001572, text = "cinta", correct = true, audioSrc = "asset:///audio/es/vocab_cinta.ogg")
                option(id = 1450001573, text = "sencillamente", correct = false, audioSrc = "asset:///audio/es/vocab_sencillamente.ogg")
            }
            challenge(id = 581000786, lessonId = 12549, type = ChallengeType.SELECT, question = "Which word means 'fiction'?", orderIndex = 12) {
                option(id = 1450001574, text = "cadáver", correct = false, audioSrc = "asset:///audio/es/vocab_cadaaver.ogg")
                option(id = 1450001575, text = "ficción", correct = true, audioSrc = "asset:///audio/es/vocab_ficcioon.ogg")
                option(id = 1450001576, text = "sencillamente", correct = false, audioSrc = "asset:///audio/es/vocab_sencillamente.ogg")
            }
            challenge(id = 581000787, lessonId = 12549, type = ChallengeType.SELECT, question = "Which word means 'insult'?", orderIndex = 13) {
                option(id = 1450001577, text = "cadáver", correct = false, audioSrc = "asset:///audio/es/vocab_cadaaver.ogg")
                option(id = 1450001578, text = "insulto", correct = true, audioSrc = "asset:///audio/es/vocab_insulto.ogg")
                option(id = 1450001579, text = "sencillamente", correct = false, audioSrc = "asset:///audio/es/vocab_sencillamente.ogg")
            }
            challenge(id = 581000788, lessonId = 12549, type = ChallengeType.SELECT, question = "Which word means 'to fight'?", orderIndex = 14) {
                option(id = 1450001580, text = "cadáver", correct = false, audioSrc = "asset:///audio/es/vocab_cadaaver.ogg")
                option(id = 1450001581, text = "lidiar", correct = true, audioSrc = "asset:///audio/es/vocab_lidiar.ogg")
                option(id = 1450001582, text = "sencillamente", correct = false, audioSrc = "asset:///audio/es/vocab_sencillamente.ogg")
            }
            challenge(id = 581000789, lessonId = 12549, type = ChallengeType.SELECT, question = "Which noun names the traditional South American herbal infusion drunk with a bombilla?", orderIndex = 15) {
                option(id = 1450001583, text = "cadáver", correct = false, audioSrc = "asset:///audio/es/vocab_cadaaver.ogg")
                option(id = 1450001584, text = "mate", correct = true, audioSrc = "asset:///audio/es/vocab_mate.ogg")
                option(id = 1450001585, text = "sencillamente", correct = false, audioSrc = "asset:///audio/es/vocab_sencillamente.ogg")
            }
            challenge(id = 581000790, lessonId = 12550, type = ChallengeType.INTRO, question = "bat", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("murciélago"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("murciélago")) {
                option(id = 1450001586, text = "murciélago", correct = true, audioSrc = "asset:///audio/es/vocab_murcieelago.ogg")
            }
            challenge(id = 581000791, lessonId = 12550, type = ChallengeType.INTRO, question = "press", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("prensa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("prensa")) {
                option(id = 1450001587, text = "prensa", correct = true, audioSrc = "asset:///audio/es/vocab_prensa.ogg")
            }
            challenge(id = 581000792, lessonId = 12550, type = ChallengeType.INTRO, question = "deer", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("ciervo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ciervo")) {
                option(id = 1450001588, text = "ciervo", correct = true, audioSrc = "asset:///audio/es/vocab_ciervo.ogg")
            }
            challenge(id = 581000793, lessonId = 12550, type = ChallengeType.INTRO, question = "behaviour", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("conducta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("conducta")) {
                option(id = 1450001589, text = "conducta", correct = true, audioSrc = "asset:///audio/es/vocab_conducta.ogg")
            }
            challenge(id = 581000794, lessonId = 12550, type = ChallengeType.INTRO, question = "rooster", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("gallo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gallo")) {
                option(id = 1450001590, text = "gallo", correct = true, audioSrc = "asset:///audio/es/vocab_gallo.ogg")
            }
            challenge(id = 581000795, lessonId = 12550, type = ChallengeType.INTRO, question = "strike / unemployment", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("paro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("paro")) {
                option(id = 1450001591, text = "paro", correct = true, audioSrc = "asset:///audio/es/vocab_paro.ogg")
            }
            challenge(id = 581000796, lessonId = 12550, type = ChallengeType.INTRO, question = "patch", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("pedazo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pedazo")) {
                option(id = 1450001592, text = "pedazo", correct = true, audioSrc = "asset:///audio/es/vocab_pedazo.ogg")
            }
            challenge(id = 581000797, lessonId = 12550, type = ChallengeType.INTRO, question = "to round up", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("rodear"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("rodear")) {
                option(id = 1450001593, text = "rodear", correct = true, audioSrc = "asset:///audio/es/vocab_rodear.ogg")
            }
            challenge(id = 581000798, lessonId = 12550, type = ChallengeType.SELECT, question = "Which word means 'bat'?", orderIndex = 8) {
                option(id = 1450001594, text = "ciervo", correct = false, audioSrc = "asset:///audio/es/vocab_ciervo.ogg")
                option(id = 1450001595, text = "murciélago", correct = true, audioSrc = "asset:///audio/es/vocab_murcieelago.ogg")
                option(id = 1450001596, text = "prensa", correct = false, audioSrc = "asset:///audio/es/vocab_prensa.ogg")
            }
            challenge(id = 581000799, lessonId = 12550, type = ChallengeType.SELECT, question = "Which word means 'press'?", orderIndex = 9) {
                option(id = 1450001597, text = "ciervo", correct = false, audioSrc = "asset:///audio/es/vocab_ciervo.ogg")
                option(id = 1450001598, text = "murciélago", correct = false, audioSrc = "asset:///audio/es/vocab_murcieelago.ogg")
                option(id = 1450001599, text = "prensa", correct = true, audioSrc = "asset:///audio/es/vocab_prensa.ogg")
            }
            challenge(id = 581000800, lessonId = 12550, type = ChallengeType.SELECT, question = "Which word means 'deer'?", orderIndex = 10) {
                option(id = 1450001600, text = "ciervo", correct = true, audioSrc = "asset:///audio/es/vocab_ciervo.ogg")
                option(id = 1450001601, text = "murciélago", correct = false, audioSrc = "asset:///audio/es/vocab_murcieelago.ogg")
                option(id = 1450001602, text = "prensa", correct = false, audioSrc = "asset:///audio/es/vocab_prensa.ogg")
            }
            challenge(id = 581000801, lessonId = 12550, type = ChallengeType.SELECT, question = "Which word means 'behaviour'?", orderIndex = 11) {
                option(id = 1450001603, text = "conducta", correct = true, audioSrc = "asset:///audio/es/vocab_conducta.ogg")
                option(id = 1450001604, text = "murciélago", correct = false, audioSrc = "asset:///audio/es/vocab_murcieelago.ogg")
                option(id = 1450001605, text = "prensa", correct = false, audioSrc = "asset:///audio/es/vocab_prensa.ogg")
            }
            challenge(id = 581000802, lessonId = 12550, type = ChallengeType.SELECT, question = "Which word means 'rooster'?", orderIndex = 12) {
                option(id = 1450001606, text = "gallo", correct = true, audioSrc = "asset:///audio/es/vocab_gallo.ogg")
                option(id = 1450001607, text = "murciélago", correct = false, audioSrc = "asset:///audio/es/vocab_murcieelago.ogg")
                option(id = 1450001608, text = "prensa", correct = false, audioSrc = "asset:///audio/es/vocab_prensa.ogg")
            }
            challenge(id = 581000803, lessonId = 12550, type = ChallengeType.SELECT, question = "Which word means 'strike / unemployment'?", orderIndex = 13) {
                option(id = 1450001609, text = "murciélago", correct = false, audioSrc = "asset:///audio/es/vocab_murcieelago.ogg")
                option(id = 1450001610, text = "paro", correct = true, audioSrc = "asset:///audio/es/vocab_paro.ogg")
                option(id = 1450001611, text = "prensa", correct = false, audioSrc = "asset:///audio/es/vocab_prensa.ogg")
            }
            challenge(id = 581000804, lessonId = 12550, type = ChallengeType.SELECT, question = "Which word means 'patch'?", orderIndex = 14) {
                option(id = 1450001612, text = "murciélago", correct = false, audioSrc = "asset:///audio/es/vocab_murcieelago.ogg")
                option(id = 1450001613, text = "pedazo", correct = true, audioSrc = "asset:///audio/es/vocab_pedazo.ogg")
                option(id = 1450001614, text = "prensa", correct = false, audioSrc = "asset:///audio/es/vocab_prensa.ogg")
            }
            challenge(id = 581000805, lessonId = 12550, type = ChallengeType.SELECT, question = "Which word means 'to round up'?", orderIndex = 15) {
                option(id = 1450001615, text = "murciélago", correct = false, audioSrc = "asset:///audio/es/vocab_murcieelago.ogg")
                option(id = 1450001616, text = "prensa", correct = false, audioSrc = "asset:///audio/es/vocab_prensa.ogg")
                option(id = 1450001617, text = "rodear", correct = true, audioSrc = "asset:///audio/es/vocab_rodear.ogg")
            }
            challenge(id = 581000806, lessonId = 12551, type = ChallengeType.STORY, question = "What is the first step of a good negotiation?", orderIndex = 0, passageId = 930009) {
                option(id = 1450001618, text = "Listening to the other side's needs", correct = true)
                option(id = 1450001619, text = "Repeating your own demands louder until others agree", correct = false)
                option(id = 1450001620, text = "Avoiding all conversation", correct = false)
            }
            challenge(id = 581000807, lessonId = 12551, type = ChallengeType.STORY, question = "What do specialists recommend?", orderIndex = 1, passageId = 930009) {
                option(id = 1450001621, text = "Separating people from the problem", correct = true)
                option(id = 1450001622, text = "Using personal accusations", correct = false)
                option(id = 1450001623, text = "Making impossible promises", correct = false)
            }
            challenge(id = 581000808, lessonId = 12551, type = ChallengeType.STORY, question = "What does a satisfactory negotiation produce?", orderIndex = 2, passageId = 930009) {
                option(id = 1450001624, text = "A result both sides consider reasonable", correct = true)
                option(id = 1450001625, text = "A guarantee that everyone gets everything", correct = false)
                option(id = 1450001626, text = "A permanent argument", correct = false)
            }
            challenge(id = 581000809, lessonId = 12551, type = ChallengeType.STORY, question = "How does the brain remember information more easily?", orderIndex = 3, passageId = 930010) {
                option(id = 1450001627, text = "By spacing out active review", correct = true)
                option(id = 1450001628, text = "By rereading notes all night", correct = false)
                option(id = 1450001629, text = "By studying without sleeping", correct = false)
            }
            challenge(id = 581000810, lessonId = 12551, type = ChallengeType.STORY, question = "Why is sleeping important?", orderIndex = 4, passageId = 930010) {
                option(id = 1450001630, text = "The brain consolidates the day's memories", correct = true)
                option(id = 1450001631, text = "It completely replaces active review and regular practice", correct = false)
                option(id = 1450001632, text = "It prevents all mistakes", correct = false)
            }
            challenge(id = 581000811, lessonId = 12551, type = ChallengeType.STORY, question = "What happens when learners correct a mistake?", orderIndex = 5, passageId = 930010) {
                option(id = 1450001633, text = "Their understanding often becomes deeper", correct = true)
                option(id = 1450001634, text = "The topic should be abandoned", correct = false)
                option(id = 1450001635, text = "Memory disappears completely", correct = false)
            }
            challenge(id = 581001002, lessonId = 12551, type = ChallengeType.SELECT, question = "Complete: 'Antes de que ___ el curso, entrega el proyecto.'", orderIndex = 6, heldOut = true, grammaticalFocus = "es.subjunctive.purpose_concession", ruleText = "antes de que always takes the subjunctive: termine. termina is indicative, terminar is the infinitive, and termines is tú.") {
                option(id = 1450002008, text = "termine", correct = true)
                option(id = 1450002009, text = "termina", correct = false, errorTag = "WRONG_FORM")
                option(id = 1450002010, text = "terminar", correct = false, errorTag = "WRONG_FORM")
                option(id = 1450002011, text = "termines", correct = false, errorTag = "WRONG_PERSON")
            }
            challenge(id = 581001003, lessonId = 12551, type = ChallengeType.SELECT, question = "Complete: 'Ojalá ___ el tiempo mañana.'", orderIndex = 7, heldOut = true, grammaticalFocus = "es.subjunctive.wants", ruleText = "ojalá expressing a hope about the near future triggers present subjunctive: mejore. mejora is indicative, mejorar is the infinitive, and mejores is tú.") {
                option(id = 1450002012, text = "mejore", correct = true)
                option(id = 1450002013, text = "mejora", correct = false, errorTag = "WRONG_FORM")
                option(id = 1450002014, text = "mejorar", correct = false, errorTag = "WRONG_FORM")
                option(id = 1450002015, text = "mejores", correct = false, errorTag = "WRONG_PERSON")
            }
            passage(id = 930009, title = "El arte de negociar", body = "Negociar no se limita a los empresarios o a los políticos; casi cualquier persona debe llegar a acuerdos en su trabajo, en su familia o en su comunidad. El primer paso de una buena negociación consiste en escuchar con atención lo que la otra parte necesita y explicar con claridad los propios intereses. Cuando las dos partes comprenden las razones del otro, resulta más sencillo encontrar soluciones que beneficien a todos. Los especialistas recomiendan separar las personas del problema y centrarse en datos concretos, sin recurrir a insultos ni acusaciones. Asimismo, es útil preparar alternativas antes de sentarse a conversar, de modo que una negativa no cierre todas las puertas. La paciencia y el respeto igualan la confianza necesaria para mantener relaciones duraderas. En cambio, la presión excesiva o las promesas imposibles suelen destruir la credibilidad. Una negociación satisfactoria no siempre significa que todos consigan todo lo que querían, pero sí que las partes sienten que han sido escuchadas y que el resultado es razonable. En una discusión cotidiana, preguntar «¿qué te parece si probamos otra opción?» puede abrir un camino mucho más constructivo que imponer una decisión. En definitiva, saber negociar con honestidad es una habilidad práctica que mejora la convivencia en cualquier ámbito de la vida.", orderIndex = 0, lessonId = 12551, audioSrc = "asset:///audio/es/passage_930009.ogg")
            passage(id = 930010, title = "La memoria y el aprendizaje", body = "Estudiar durante muchas horas seguidas no siempre garantiza que aprendamos mejor. Los investigadores de la memoria han descubierto que el cerebro recuerda con más facilidad la información que repasa de forma espaciada y activa. En lugar de releer apuntes una y otra vez, conviene intentar recordar lo aprendido sin mirar, explicar el tema con las propias palabras y responder preguntas prácticas. Dormir lo suficiente también es fundamental, porque durante el sueño el cerebro consolida los recuerdos del día. Por otra parte, cometer errores mientras se practica no es una señal de fracaso: al corregir un error, la comprensión suele volverse más profunda y duradera. Los expertos recomiendan distribuir el estudio en sesiones cortas, alternar los temas y relacionar la materia nueva con experiencias cotidianas. Un calendario realista y un ambiente tranquilo ayudan a mantener la concentración y reducen la ansiedad antes de los exámenes. En definitiva, aprender de manera eficaz exige más estrategia que esfuerzo ciego; pequeñas mejoras en el método pueden marcar una gran diferencia en los resultados. La constancia, además, transforma una práctica difícil en un hábito cómodo que acompaña a la persona durante toda su vida.", orderIndex = 1, lessonId = 12551, audioSrc = "asset:///audio/es/passage_930010.ogg")
        }
    )
}
