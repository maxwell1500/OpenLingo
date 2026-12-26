package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.models.ChallengeType

/**
 * Spanish B2 foundation (453 additional lemmas from the B1 scope list plus
 * 6 graded passages), cumulative taught lemmas 2,953. Units 50-51.
 */
object SpanishB2VocabData {
    val spanishB2Units: List<UnitPayload> = listOf(
        unit(id = 50, courseId = 1, title = "Unit 19: Spanish B2 Vocabulary I", description = "Work, environment, education and everyday life at B2 level", orderIndex = 18) {
            lesson(id = 12000, title = "Vocabulary: costar - lugar", orderIndex = 0)
            lesson(id = 12001, title = "Vocabulary: momento - salvavidas", orderIndex = 1)
            lesson(id = 12002, title = "Vocabulary: sangre - selva", orderIndex = 2)
            lesson(id = 12003, title = "Vocabulary: semilla - serpiente", orderIndex = 3)
            lesson(id = 12004, title = "Vocabulary: servicio - sillón", orderIndex = 4)
            lesson(id = 12005, title = "Vocabulary: símbolo - socorro", orderIndex = 5)
            lesson(id = 12006, title = "Vocabulary: soldado - suerte", orderIndex = 6)
            lesson(id = 12007, title = "Vocabulary: sujeto - tablero", orderIndex = 7)
            lesson(id = 12008, title = "Vocabulary: talento - tecnología", orderIndex = 8)
            lesson(id = 12009, title = "Vocabulary: tejado - temporada", orderIndex = 9)
            lesson(id = 12010, title = "Vocabulary: teoría - tijera", orderIndex = 10)
            lesson(id = 12011, title = "Vocabulary: tinta - tono", orderIndex = 11)
            lesson(id = 12012, title = "Vocabulary: tormenta - traducción", orderIndex = 12)
            lesson(id = 12013, title = "Vocabulary: tráfico - tribu", orderIndex = 13)
            lesson(id = 12014, title = "Vocabulary: trigo - tumba", orderIndex = 14)
            lesson(id = 12015, title = "Vocabulary: túnel - variedad", orderIndex = 15)
            lesson(id = 12016, title = "Vocabulary: vegetal - verdad", orderIndex = 16)
            lesson(id = 12017, title = "Vocabulary: verja - virtud", orderIndex = 17)
            lesson(id = 12018, title = "Vocabulary: visado - zapatilla", orderIndex = 18)
            lesson(id = 12019, title = "Vocabulary: zorro - bello", orderIndex = 19)
            lesson(id = 12020, title = "Vocabulary: blando - complicado", orderIndex = 20)
            lesson(id = 12021, title = "Vocabulary: comprensivo - descuidado", orderIndex = 21)
            lesson(id = 12022, title = "Vocabulary: digno - fantástico", orderIndex = 22)
            lesson(id = 12023, title = "Vocabulary: favorito - gratis", orderIndex = 23)
            lesson(id = 12024, title = "Vocabulary: grave - imposible", orderIndex = 24)
            lesson(id = 12025, title = "Vocabulary: increíble - molesto", orderIndex = 25)
            lesson(id = 12026, title = "Vocabulary: negativo - preferido", orderIndex = 26)
            lesson(id = 12027, title = "Vocabulary: preocupado - razonable", orderIndex = 27)
            lesson(id = 12028, title = "Vocabulary: real - romántico", orderIndex = 28)
            lesson(id = 12029, title = "Reading: Trabajar desde casa", orderIndex = 29)
            challenge(id = 520000000, lessonId = 12000, type = ChallengeType.INTRO, question = "to cost", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("costar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("costar")) {
                option(id = 1400000000, text = "costar", correct = true, audioSrc = "asset:///audio/es/vocab_costar.ogg")
            }
            challenge(id = 520000001, lessonId = 12000, type = ChallengeType.INTRO, question = "to pick up", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("recoger"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("recoger")) {
                option(id = 1400000001, text = "recoger", correct = true, audioSrc = "asset:///audio/es/manual_vocab_949200.ogg")
            }
            challenge(id = 520000002, lessonId = 12000, type = ChallengeType.INTRO, question = "chocolate", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("chocolate"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("chocolate")) {
                option(id = 1400000002, text = "chocolate", correct = true, audioSrc = "asset:///audio/es/vocab_chocolate.ogg")
            }
            challenge(id = 520000003, lessonId = 12000, type = ChallengeType.INTRO, question = "drawing", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("dibujo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("dibujo")) {
                option(id = 1400000003, text = "dibujo", correct = true, audioSrc = "asset:///audio/es/vocab_dibujo.ogg")
            }
            challenge(id = 520000004, lessonId = 12000, type = ChallengeType.INTRO, question = "study", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("estudio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("estudio")) {
                option(id = 1400000004, text = "estudio", correct = true, audioSrc = "asset:///audio/es/vocab_estudio.ogg")
            }
            challenge(id = 520000005, lessonId = 12000, type = ChallengeType.INTRO, question = "English", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("inglés"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("inglés")) {
                option(id = 1400000005, text = "inglés", correct = true, audioSrc = "asset:///audio/es/vocab_inglees.ogg")
            }
            challenge(id = 520000006, lessonId = 12000, type = ChallengeType.INTRO, question = "side", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("lado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("lado")) {
                option(id = 1400000006, text = "lado", correct = true, audioSrc = "asset:///audio/es/vocab_lado.ogg")
            }
            challenge(id = 520000007, lessonId = 12000, type = ChallengeType.INTRO, question = "place", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("lugar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("lugar")) {
                option(id = 1400000007, text = "lugar", correct = true, audioSrc = "asset:///audio/es/vocab_lugar.ogg")
            }
            challenge(id = 520000008, lessonId = 12000, type = ChallengeType.SELECT, question = "Which word means 'to cost'?", orderIndex = 8) {
                option(id = 1400000008, text = "costar", correct = true, audioSrc = "asset:///audio/es/vocab_costar.ogg")
                option(id = 1400000009, text = "chocolate", correct = false, audioSrc = "asset:///audio/es/vocab_chocolate.ogg")
                option(id = 1400000010, text = "recoger", correct = false, audioSrc = "asset:///audio/es/manual_vocab_949200.ogg")
            }
            challenge(id = 520000009, lessonId = 12000, type = ChallengeType.SELECT, question = "Which word means 'to pick up'?", orderIndex = 9) {
                option(id = 1400000011, text = "chocolate", correct = false, audioSrc = "asset:///audio/es/vocab_chocolate.ogg")
                option(id = 1400000012, text = "recoger", correct = true, audioSrc = "asset:///audio/es/manual_vocab_949200.ogg")
                option(id = 1400000013, text = "dibujo", correct = false, audioSrc = "asset:///audio/es/vocab_dibujo.ogg")
            }
            challenge(id = 520000010, lessonId = 12000, type = ChallengeType.SELECT, question = "Which word names a sweet brown confection made from cacao?", orderIndex = 10) {
                option(id = 1400000014, text = "dibujo", correct = false, audioSrc = "asset:///audio/es/vocab_dibujo.ogg")
                option(id = 1400000015, text = "estudio", correct = false, audioSrc = "asset:///audio/es/vocab_estudio.ogg")
                option(id = 1400000016, text = "chocolate", correct = true, audioSrc = "asset:///audio/es/vocab_chocolate.ogg")
            }
            challenge(id = 520000011, lessonId = 12000, type = ChallengeType.SELECT, question = "Which word means 'drawing'?", orderIndex = 11) {
                option(id = 1400000017, text = "dibujo", correct = true, audioSrc = "asset:///audio/es/vocab_dibujo.ogg")
                option(id = 1400000018, text = "estudio", correct = false, audioSrc = "asset:///audio/es/vocab_estudio.ogg")
                option(id = 1400000019, text = "inglés", correct = false, audioSrc = "asset:///audio/es/vocab_inglees.ogg")
            }
            challenge(id = 520000012, lessonId = 12000, type = ChallengeType.SELECT, question = "Which word means 'study'?", orderIndex = 12) {
                option(id = 1400000020, text = "inglés", correct = false, audioSrc = "asset:///audio/es/vocab_inglees.ogg")
                option(id = 1400000021, text = "estudio", correct = true, audioSrc = "asset:///audio/es/vocab_estudio.ogg")
                option(id = 1400000022, text = "lado", correct = false, audioSrc = "asset:///audio/es/vocab_lado.ogg")
            }
            challenge(id = 520000013, lessonId = 12000, type = ChallengeType.SELECT, question = "Which word means 'English'?", orderIndex = 13) {
                option(id = 1400000023, text = "lado", correct = false, audioSrc = "asset:///audio/es/vocab_lado.ogg")
                option(id = 1400000024, text = "lugar", correct = false, audioSrc = "asset:///audio/es/vocab_lugar.ogg")
                option(id = 1400000025, text = "inglés", correct = true, audioSrc = "asset:///audio/es/vocab_inglees.ogg")
            }
            challenge(id = 520000014, lessonId = 12000, type = ChallengeType.SELECT, question = "Which word means 'side'?", orderIndex = 14) {
                option(id = 1400000026, text = "lado", correct = true, audioSrc = "asset:///audio/es/vocab_lado.ogg")
                option(id = 1400000027, text = "costar", correct = false, audioSrc = "asset:///audio/es/vocab_costar.ogg")
                option(id = 1400000028, text = "lugar", correct = false, audioSrc = "asset:///audio/es/vocab_lugar.ogg")
            }
            challenge(id = 520000015, lessonId = 12000, type = ChallengeType.SELECT, question = "Which word means 'place'?", orderIndex = 15) {
                option(id = 1400000029, text = "costar", correct = false, audioSrc = "asset:///audio/es/vocab_costar.ogg")
                option(id = 1400000030, text = "lugar", correct = true, audioSrc = "asset:///audio/es/vocab_lugar.ogg")
                option(id = 1400000031, text = "recoger", correct = false, audioSrc = "asset:///audio/es/manual_vocab_949200.ogg")
            }
            challenge(id = 520000016, lessonId = 12001, type = ChallengeType.INTRO, question = "moment", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("momento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("momento")) {
                option(id = 1400000032, text = "momento", correct = true, audioSrc = "asset:///audio/es/vocab_momento.ogg")
            }
            challenge(id = 520000017, lessonId = 12001, type = ChallengeType.INTRO, question = "pasta", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("pasta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pasta")) {
                option(id = 1400000033, text = "pasta", correct = true, audioSrc = "asset:///audio/es/vocab_pasta.ogg")
            }
            challenge(id = 520000018, lessonId = 12001, type = ChallengeType.INTRO, question = "playground / courtyard", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("patio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("patio")) {
                option(id = 1400000034, text = "patio", correct = true, audioSrc = "asset:///audio/es/vocab_patio.ogg")
            }
            challenge(id = 520000019, lessonId = 12001, type = ChallengeType.INTRO, question = "sausage", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("salchicha"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("salchicha")) {
                option(id = 1400000035, text = "salchicha", correct = true, audioSrc = "asset:///audio/es/vocab_salchicha.ogg")
            }
            challenge(id = 520000020, lessonId = 12001, type = ChallengeType.INTRO, question = "exit", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("salida"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("salida")) {
                option(id = 1400000036, text = "salida", correct = true, audioSrc = "asset:///audio/es/vocab_salida.ogg")
            }
            challenge(id = 520000021, lessonId = 12001, type = ChallengeType.INTRO, question = "jump", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("salto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("salto")) {
                option(id = 1400000037, text = "salto", correct = true, audioSrc = "asset:///audio/es/vocab_salto.ogg")
            }
            challenge(id = 520000022, lessonId = 12001, type = ChallengeType.INTRO, question = "greeting", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("saludo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("saludo")) {
                option(id = 1400000038, text = "saludo", correct = true, audioSrc = "asset:///audio/es/vocab_saludo.ogg")
            }
            challenge(id = 520000023, lessonId = 12001, type = ChallengeType.INTRO, question = "lifeboat", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("salvavidas"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("salvavidas")) {
                option(id = 1400000039, text = "salvavidas", correct = true, audioSrc = "asset:///audio/es/vocab_salvavidas.ogg")
            }
            challenge(id = 520000024, lessonId = 12001, type = ChallengeType.SELECT, question = "Which word means 'moment'?", orderIndex = 8) {
                option(id = 1400000040, text = "momento", correct = true, audioSrc = "asset:///audio/es/vocab_momento.ogg")
                option(id = 1400000041, text = "pasta", correct = false, audioSrc = "asset:///audio/es/vocab_pasta.ogg")
                option(id = 1400000042, text = "patio", correct = false, audioSrc = "asset:///audio/es/vocab_patio.ogg")
            }
            challenge(id = 520000025, lessonId = 12001, type = ChallengeType.SELECT, question = "Which word names Italian wheat dishes like spaghetti or macaroni?", orderIndex = 9) {
                option(id = 1400000043, text = "patio", correct = false, audioSrc = "asset:///audio/es/vocab_patio.ogg")
                option(id = 1400000044, text = "pasta", correct = true, audioSrc = "asset:///audio/es/vocab_pasta.ogg")
                option(id = 1400000045, text = "salchicha", correct = false, audioSrc = "asset:///audio/es/vocab_salchicha.ogg")
            }
            challenge(id = 520000026, lessonId = 12001, type = ChallengeType.SELECT, question = "Which word means 'playground / courtyard'?", orderIndex = 10) {
                option(id = 1400000046, text = "salchicha", correct = false, audioSrc = "asset:///audio/es/vocab_salchicha.ogg")
                option(id = 1400000047, text = "salida", correct = false, audioSrc = "asset:///audio/es/vocab_salida.ogg")
                option(id = 1400000048, text = "patio", correct = true, audioSrc = "asset:///audio/es/vocab_patio.ogg")
            }
            challenge(id = 520000027, lessonId = 12001, type = ChallengeType.SELECT, question = "Which word means 'sausage'?", orderIndex = 11) {
                option(id = 1400000049, text = "salchicha", correct = true, audioSrc = "asset:///audio/es/vocab_salchicha.ogg")
                option(id = 1400000050, text = "salida", correct = false, audioSrc = "asset:///audio/es/vocab_salida.ogg")
                option(id = 1400000051, text = "salto", correct = false, audioSrc = "asset:///audio/es/vocab_salto.ogg")
            }
            challenge(id = 520000028, lessonId = 12001, type = ChallengeType.SELECT, question = "Which word means 'exit'?", orderIndex = 12) {
                option(id = 1400000052, text = "salto", correct = false, audioSrc = "asset:///audio/es/vocab_salto.ogg")
                option(id = 1400000053, text = "salida", correct = true, audioSrc = "asset:///audio/es/vocab_salida.ogg")
                option(id = 1400000054, text = "saludo", correct = false, audioSrc = "asset:///audio/es/vocab_saludo.ogg")
            }
            challenge(id = 520000029, lessonId = 12001, type = ChallengeType.SELECT, question = "Which word means 'jump'?", orderIndex = 13) {
                option(id = 1400000055, text = "saludo", correct = false, audioSrc = "asset:///audio/es/vocab_saludo.ogg")
                option(id = 1400000056, text = "salvavidas", correct = false, audioSrc = "asset:///audio/es/vocab_salvavidas.ogg")
                option(id = 1400000057, text = "salto", correct = true, audioSrc = "asset:///audio/es/vocab_salto.ogg")
            }
            challenge(id = 520000030, lessonId = 12001, type = ChallengeType.SELECT, question = "Which word means 'greeting'?", orderIndex = 14) {
                option(id = 1400000058, text = "saludo", correct = true, audioSrc = "asset:///audio/es/vocab_saludo.ogg")
                option(id = 1400000059, text = "momento", correct = false, audioSrc = "asset:///audio/es/vocab_momento.ogg")
                option(id = 1400000060, text = "salvavidas", correct = false, audioSrc = "asset:///audio/es/vocab_salvavidas.ogg")
            }
            challenge(id = 520000031, lessonId = 12001, type = ChallengeType.SELECT, question = "Which word means 'lifeboat'?", orderIndex = 15) {
                option(id = 1400000061, text = "momento", correct = false, audioSrc = "asset:///audio/es/vocab_momento.ogg")
                option(id = 1400000062, text = "salvavidas", correct = true, audioSrc = "asset:///audio/es/vocab_salvavidas.ogg")
                option(id = 1400000063, text = "pasta", correct = false, audioSrc = "asset:///audio/es/vocab_pasta.ogg")
            }
            challenge(id = 520000032, lessonId = 12002, type = ChallengeType.INTRO, question = "blood", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("sangre"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sangre")) {
                option(id = 1400000064, text = "sangre", correct = true, audioSrc = "asset:///audio/es/vocab_sangre.ogg")
            }
            challenge(id = 520000033, lessonId = 12002, type = ChallengeType.INTRO, question = "frying pan", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("sartén"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sartén")) {
                option(id = 1400000065, text = "sartén", correct = true, audioSrc = "asset:///audio/es/vocab_sarteen.ogg")
            }
            challenge(id = 520000034, lessonId = 12002, type = ChallengeType.INTRO, question = "tailor", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("sastre"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sastre")) {
                option(id = 1400000066, text = "sastre", correct = true, audioSrc = "asset:///audio/es/vocab_sastre.ogg")
            }
            challenge(id = 520000035, lessonId = 12002, type = ChallengeType.INTRO, question = "hairdryer", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("secador"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("secador")) {
                option(id = 1400000067, text = "secador", correct = true, audioSrc = "asset:///audio/es/vocab_secador.ogg")
            }
            challenge(id = 520000036, lessonId = 12002, type = ChallengeType.INTRO, question = "secretary", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("secretario"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("secretario")) {
                option(id = 1400000068, text = "secretario", correct = true, audioSrc = "asset:///audio/es/vocab_secretario.ogg")
            }
            challenge(id = 520000037, lessonId = 12002, type = ChallengeType.INTRO, question = "sector", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("sector"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sector")) {
                option(id = 1400000069, text = "sector", correct = true, audioSrc = "asset:///audio/es/vocab_sector.ogg")
            }
            challenge(id = 520000038, lessonId = 12002, type = ChallengeType.INTRO, question = "silk", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("seda"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("seda")) {
                option(id = 1400000070, text = "seda", correct = true, audioSrc = "asset:///audio/es/vocab_seda.ogg")
            }
            challenge(id = 520000039, lessonId = 12002, type = ChallengeType.INTRO, question = "jungle", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("selva"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("selva")) {
                option(id = 1400000071, text = "selva", correct = true, audioSrc = "asset:///audio/es/vocab_selva.ogg")
            }
            challenge(id = 520000040, lessonId = 12002, type = ChallengeType.SELECT, question = "Which word means 'blood'?", orderIndex = 8) {
                option(id = 1400000072, text = "sangre", correct = true, audioSrc = "asset:///audio/es/vocab_sangre.ogg")
                option(id = 1400000073, text = "sartén", correct = false, audioSrc = "asset:///audio/es/vocab_sarteen.ogg")
                option(id = 1400000074, text = "sastre", correct = false, audioSrc = "asset:///audio/es/vocab_sastre.ogg")
            }
            challenge(id = 520000041, lessonId = 12002, type = ChallengeType.SELECT, question = "Which word means 'frying pan'?", orderIndex = 9) {
                option(id = 1400000075, text = "sastre", correct = false, audioSrc = "asset:///audio/es/vocab_sastre.ogg")
                option(id = 1400000076, text = "sartén", correct = true, audioSrc = "asset:///audio/es/vocab_sarteen.ogg")
                option(id = 1400000077, text = "secador", correct = false, audioSrc = "asset:///audio/es/vocab_secador.ogg")
            }
            challenge(id = 520000042, lessonId = 12002, type = ChallengeType.SELECT, question = "Which word means 'tailor'?", orderIndex = 10) {
                option(id = 1400000078, text = "secador", correct = false, audioSrc = "asset:///audio/es/vocab_secador.ogg")
                option(id = 1400000079, text = "secretario", correct = false, audioSrc = "asset:///audio/es/vocab_secretario.ogg")
                option(id = 1400000080, text = "sastre", correct = true, audioSrc = "asset:///audio/es/vocab_sastre.ogg")
            }
            challenge(id = 520000043, lessonId = 12002, type = ChallengeType.SELECT, question = "Which word means 'hairdryer'?", orderIndex = 11) {
                option(id = 1400000081, text = "secador", correct = true, audioSrc = "asset:///audio/es/vocab_secador.ogg")
                option(id = 1400000082, text = "secretario", correct = false, audioSrc = "asset:///audio/es/vocab_secretario.ogg")
                option(id = 1400000083, text = "sector", correct = false, audioSrc = "asset:///audio/es/vocab_sector.ogg")
            }
            challenge(id = 520000044, lessonId = 12002, type = ChallengeType.SELECT, question = "Which word means 'secretary'?", orderIndex = 12) {
                option(id = 1400000084, text = "sector", correct = false, audioSrc = "asset:///audio/es/vocab_sector.ogg")
                option(id = 1400000085, text = "secretario", correct = true, audioSrc = "asset:///audio/es/vocab_secretario.ogg")
                option(id = 1400000086, text = "seda", correct = false, audioSrc = "asset:///audio/es/vocab_seda.ogg")
            }
            challenge(id = 520000045, lessonId = 12002, type = ChallengeType.SELECT, question = "Which word names a distinct branch or area of the economy or society?", orderIndex = 13) {
                option(id = 1400000087, text = "seda", correct = false, audioSrc = "asset:///audio/es/vocab_seda.ogg")
                option(id = 1400000088, text = "selva", correct = false, audioSrc = "asset:///audio/es/vocab_selva.ogg")
                option(id = 1400000089, text = "sector", correct = true, audioSrc = "asset:///audio/es/vocab_sector.ogg")
            }
            challenge(id = 520000046, lessonId = 12002, type = ChallengeType.SELECT, question = "Which word means 'silk'?", orderIndex = 14) {
                option(id = 1400000090, text = "seda", correct = true, audioSrc = "asset:///audio/es/vocab_seda.ogg")
                option(id = 1400000091, text = "sangre", correct = false, audioSrc = "asset:///audio/es/vocab_sangre.ogg")
                option(id = 1400000092, text = "selva", correct = false, audioSrc = "asset:///audio/es/vocab_selva.ogg")
            }
            challenge(id = 520000047, lessonId = 12002, type = ChallengeType.SELECT, question = "Which word means 'jungle'?", orderIndex = 15) {
                option(id = 1400000093, text = "sangre", correct = false, audioSrc = "asset:///audio/es/vocab_sangre.ogg")
                option(id = 1400000094, text = "selva", correct = true, audioSrc = "asset:///audio/es/vocab_selva.ogg")
                option(id = 1400000095, text = "sartén", correct = false, audioSrc = "asset:///audio/es/vocab_sarteen.ogg")
            }
            challenge(id = 520000048, lessonId = 12003, type = ChallengeType.INTRO, question = "seed", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("semilla"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("semilla")) {
                option(id = 1400000096, text = "semilla", correct = true, audioSrc = "asset:///audio/es/vocab_semilla.ogg")
            }
            challenge(id = 520000049, lessonId = 12003, type = ChallengeType.INTRO, question = "feeling", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("sensación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sensación")) {
                option(id = 1400000097, text = "sensación", correct = true, audioSrc = "asset:///audio/es/vocab_sensacioon.ogg")
            }
            challenge(id = 520000050, lessonId = 12003, type = ChallengeType.INTRO, question = "sense", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("sentido"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sentido")) {
                option(id = 1400000098, text = "sentido", correct = true, audioSrc = "asset:///audio/es/vocab_sentido.ogg")
            }
            challenge(id = 520000051, lessonId = 12003, type = ChallengeType.INTRO, question = "feeling", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("sentimiento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sentimiento")) {
                option(id = 1400000099, text = "sentimiento", correct = true, audioSrc = "asset:///audio/es/vocab_sentimiento.ogg")
            }
            challenge(id = 520000052, lessonId = 12003, type = ChallengeType.INTRO, question = "sign", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("señal"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("señal")) {
                option(id = 1400000100, text = "señal", correct = true, audioSrc = "asset:///audio/es/vocab_sennal.ogg")
            }
            challenge(id = 520000053, lessonId = 12003, type = ChallengeType.INTRO, question = "grave", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("sepultura"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sepultura")) {
                option(id = 1400000101, text = "sepultura", correct = true, audioSrc = "asset:///audio/es/vocab_sepultura.ogg")
            }
            challenge(id = 520000054, lessonId = 12003, type = ChallengeType.INTRO, question = "series", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("serie"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("serie")) {
                option(id = 1400000102, text = "serie", correct = true, audioSrc = "asset:///audio/es/vocab_serie.ogg")
            }
            challenge(id = 520000055, lessonId = 12003, type = ChallengeType.INTRO, question = "snake", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("serpiente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("serpiente")) {
                option(id = 1400000103, text = "serpiente", correct = true, audioSrc = "asset:///audio/es/vocab_serpiente.ogg")
            }
            challenge(id = 520000056, lessonId = 12003, type = ChallengeType.SELECT, question = "Which word means 'seed'?", orderIndex = 8) {
                option(id = 1400000104, text = "semilla", correct = true, audioSrc = "asset:///audio/es/vocab_semilla.ogg")
                option(id = 1400000105, text = "sensación", correct = false, audioSrc = "asset:///audio/es/vocab_sensacioon.ogg")
                option(id = 1400000106, text = "sentido", correct = false, audioSrc = "asset:///audio/es/vocab_sentido.ogg")
            }
            challenge(id = 520000057, lessonId = 12003, type = ChallengeType.SELECT, question = "Which word means 'feeling'?", orderIndex = 9) {
                option(id = 1400000107, text = "sentido", correct = false, audioSrc = "asset:///audio/es/vocab_sentido.ogg")
                option(id = 1400000108, text = "sensación", correct = true, audioSrc = "asset:///audio/es/vocab_sensacioon.ogg")
                option(id = 1400000109, text = "señal", correct = false, audioSrc = "asset:///audio/es/vocab_sennal.ogg")
            }
            challenge(id = 520000058, lessonId = 12003, type = ChallengeType.SELECT, question = "Which word means 'sense'?", orderIndex = 10) {
                option(id = 1400000110, text = "sentimiento", correct = false, audioSrc = "asset:///audio/es/vocab_sentimiento.ogg")
                option(id = 1400000111, text = "señal", correct = false, audioSrc = "asset:///audio/es/vocab_sennal.ogg")
                option(id = 1400000112, text = "sentido", correct = true, audioSrc = "asset:///audio/es/vocab_sentido.ogg")
            }
            challenge(id = 520000059, lessonId = 12003, type = ChallengeType.SELECT, question = "Which word means 'feeling'?", orderIndex = 11) {
                option(id = 1400000113, text = "sentimiento", correct = true, audioSrc = "asset:///audio/es/vocab_sentimiento.ogg")
                option(id = 1400000114, text = "sepultura", correct = false, audioSrc = "asset:///audio/es/vocab_sepultura.ogg")
                option(id = 1400000115, text = "señal", correct = false, audioSrc = "asset:///audio/es/vocab_sennal.ogg")
            }
            challenge(id = 520000060, lessonId = 12003, type = ChallengeType.SELECT, question = "Which word means 'sign'?", orderIndex = 12) {
                option(id = 1400000116, text = "sepultura", correct = false, audioSrc = "asset:///audio/es/vocab_sepultura.ogg")
                option(id = 1400000117, text = "señal", correct = true, audioSrc = "asset:///audio/es/vocab_sennal.ogg")
                option(id = 1400000118, text = "serie", correct = false, audioSrc = "asset:///audio/es/vocab_serie.ogg")
            }
            challenge(id = 520000061, lessonId = 12003, type = ChallengeType.SELECT, question = "Which word means 'grave'?", orderIndex = 13) {
                option(id = 1400000119, text = "serie", correct = false, audioSrc = "asset:///audio/es/vocab_serie.ogg")
                option(id = 1400000120, text = "serpiente", correct = false, audioSrc = "asset:///audio/es/vocab_serpiente.ogg")
                option(id = 1400000121, text = "sepultura", correct = true, audioSrc = "asset:///audio/es/vocab_sepultura.ogg")
            }
            challenge(id = 520000062, lessonId = 12003, type = ChallengeType.SELECT, question = "Which word means 'series'?", orderIndex = 14) {
                option(id = 1400000122, text = "serie", correct = true, audioSrc = "asset:///audio/es/vocab_serie.ogg")
                option(id = 1400000123, text = "semilla", correct = false, audioSrc = "asset:///audio/es/vocab_semilla.ogg")
                option(id = 1400000124, text = "serpiente", correct = false, audioSrc = "asset:///audio/es/vocab_serpiente.ogg")
            }
            challenge(id = 520000063, lessonId = 12003, type = ChallengeType.SELECT, question = "Which word means 'snake'?", orderIndex = 15) {
                option(id = 1400000125, text = "semilla", correct = false, audioSrc = "asset:///audio/es/vocab_semilla.ogg")
                option(id = 1400000126, text = "serpiente", correct = true, audioSrc = "asset:///audio/es/vocab_serpiente.ogg")
                option(id = 1400000127, text = "sensación", correct = false, audioSrc = "asset:///audio/es/vocab_sensacioon.ogg")
            }
            challenge(id = 520000064, lessonId = 12004, type = ChallengeType.INTRO, question = "service", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("servicio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("servicio")) {
                option(id = 1400000128, text = "servicio", correct = true, audioSrc = "asset:///audio/es/vocab_servicio.ogg")
            }
            challenge(id = 520000065, lessonId = 12004, type = ChallengeType.INTRO, question = "server", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("servidor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("servidor")) {
                option(id = 1400000129, text = "servidor", correct = true, audioSrc = "asset:///audio/es/vocab_servidor.ogg")
            }
            challenge(id = 520000066, lessonId = 12004, type = ChallengeType.INTRO, question = "session", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("sesión"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sesión")) {
                option(id = 1400000130, text = "sesión", correct = true, audioSrc = "asset:///audio/es/vocab_sesioon.ogg")
            }
            challenge(id = 520000067, lessonId = 12004, type = ChallengeType.INTRO, question = "mushroom", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("seta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("seta")) {
                option(id = 1400000131, text = "seta", correct = true, audioSrc = "asset:///audio/es/vocab_seta.ogg")
            }
            challenge(id = 520000068, lessonId = 12004, type = ChallengeType.INTRO, question = "century", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("siglo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("siglo")) {
                option(id = 1400000132, text = "siglo", correct = true, audioSrc = "asset:///audio/es/vocab_siglo.ogg")
            }
            challenge(id = 520000069, lessonId = 12004, type = ChallengeType.INTRO, question = "meaning", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("significado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("significado")) {
                option(id = 1400000133, text = "significado", correct = true, audioSrc = "asset:///audio/es/vocab_significado.ogg")
            }
            challenge(id = 520000070, lessonId = 12004, type = ChallengeType.INTRO, question = "sign", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("signo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("signo")) {
                option(id = 1400000134, text = "signo", correct = true, audioSrc = "asset:///audio/es/vocab_signo.ogg")
            }
            challenge(id = 520000071, lessonId = 12004, type = ChallengeType.INTRO, question = "armchair", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("sillón"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sillón")) {
                option(id = 1400000135, text = "sillón", correct = true, audioSrc = "asset:///audio/es/vocab_silloon.ogg")
            }
            challenge(id = 520000072, lessonId = 12004, type = ChallengeType.SELECT, question = "Which word means 'service'?", orderIndex = 8) {
                option(id = 1400000136, text = "servicio", correct = true, audioSrc = "asset:///audio/es/vocab_servicio.ogg")
                option(id = 1400000137, text = "servidor", correct = false, audioSrc = "asset:///audio/es/vocab_servidor.ogg")
                option(id = 1400000138, text = "sesión", correct = false, audioSrc = "asset:///audio/es/vocab_sesioon.ogg")
            }
            challenge(id = 520000073, lessonId = 12004, type = ChallengeType.SELECT, question = "Which word means 'server'?", orderIndex = 9) {
                option(id = 1400000139, text = "sesión", correct = false, audioSrc = "asset:///audio/es/vocab_sesioon.ogg")
                option(id = 1400000140, text = "servidor", correct = true, audioSrc = "asset:///audio/es/vocab_servidor.ogg")
                option(id = 1400000141, text = "seta", correct = false, audioSrc = "asset:///audio/es/vocab_seta.ogg")
            }
            challenge(id = 520000074, lessonId = 12004, type = ChallengeType.SELECT, question = "Which word means 'session'?", orderIndex = 10) {
                option(id = 1400000142, text = "seta", correct = false, audioSrc = "asset:///audio/es/vocab_seta.ogg")
                option(id = 1400000143, text = "siglo", correct = false, audioSrc = "asset:///audio/es/vocab_siglo.ogg")
                option(id = 1400000144, text = "sesión", correct = true, audioSrc = "asset:///audio/es/vocab_sesioon.ogg")
            }
            challenge(id = 520000075, lessonId = 12004, type = ChallengeType.SELECT, question = "Which word means 'mushroom'?", orderIndex = 11) {
                option(id = 1400000145, text = "seta", correct = true, audioSrc = "asset:///audio/es/vocab_seta.ogg")
                option(id = 1400000146, text = "siglo", correct = false, audioSrc = "asset:///audio/es/vocab_siglo.ogg")
                option(id = 1400000147, text = "significado", correct = false, audioSrc = "asset:///audio/es/vocab_significado.ogg")
            }
            challenge(id = 520000076, lessonId = 12004, type = ChallengeType.SELECT, question = "Which word means 'century'?", orderIndex = 12) {
                option(id = 1400000148, text = "significado", correct = false, audioSrc = "asset:///audio/es/vocab_significado.ogg")
                option(id = 1400000149, text = "siglo", correct = true, audioSrc = "asset:///audio/es/vocab_siglo.ogg")
                option(id = 1400000150, text = "signo", correct = false, audioSrc = "asset:///audio/es/vocab_signo.ogg")
            }
            challenge(id = 520000077, lessonId = 12004, type = ChallengeType.SELECT, question = "Which word means 'meaning'?", orderIndex = 13) {
                option(id = 1400000151, text = "signo", correct = false, audioSrc = "asset:///audio/es/vocab_signo.ogg")
                option(id = 1400000152, text = "sillón", correct = false, audioSrc = "asset:///audio/es/vocab_silloon.ogg")
                option(id = 1400000153, text = "significado", correct = true, audioSrc = "asset:///audio/es/vocab_significado.ogg")
            }
            challenge(id = 520000078, lessonId = 12004, type = ChallengeType.SELECT, question = "Which word means 'sign'?", orderIndex = 14) {
                option(id = 1400000154, text = "signo", correct = true, audioSrc = "asset:///audio/es/vocab_signo.ogg")
                option(id = 1400000155, text = "servicio", correct = false, audioSrc = "asset:///audio/es/vocab_servicio.ogg")
                option(id = 1400000156, text = "sillón", correct = false, audioSrc = "asset:///audio/es/vocab_silloon.ogg")
            }
            challenge(id = 520000079, lessonId = 12004, type = ChallengeType.SELECT, question = "Which word means 'armchair'?", orderIndex = 15) {
                option(id = 1400000157, text = "servicio", correct = false, audioSrc = "asset:///audio/es/vocab_servicio.ogg")
                option(id = 1400000158, text = "sillón", correct = true, audioSrc = "asset:///audio/es/vocab_silloon.ogg")
                option(id = 1400000159, text = "servidor", correct = false, audioSrc = "asset:///audio/es/vocab_servidor.ogg")
            }
            challenge(id = 520000080, lessonId = 12005, type = ChallengeType.INTRO, question = "symbol", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("símbolo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("símbolo")) {
                option(id = 1400000160, text = "símbolo", correct = true, audioSrc = "asset:///audio/es/vocab_siimbolo.ogg")
            }
            challenge(id = 520000081, lessonId = 12005, type = ChallengeType.INTRO, question = "friendliness", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("simpatía"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("simpatía")) {
                option(id = 1400000161, text = "simpatía", correct = true, audioSrc = "asset:///audio/es/vocab_simpatiia.ogg")
            }
            challenge(id = 520000082, lessonId = 12005, type = ChallengeType.INTRO, question = "symptom", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("síntoma"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("síntoma")) {
                option(id = 1400000162, text = "síntoma", correct = true, audioSrc = "asset:///audio/es/vocab_siintoma.ogg")
            }
            challenge(id = 520000083, lessonId = 12005, type = ChallengeType.INTRO, question = "siren", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("sirena"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sirena")) {
                option(id = 1400000163, text = "sirena", correct = true, audioSrc = "asset:///audio/es/vocab_sirena.ogg")
            }
            challenge(id = 520000084, lessonId = 12005, type = ChallengeType.INTRO, question = "system", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("sistema"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sistema")) {
                option(id = 1400000164, text = "sistema", correct = true, audioSrc = "asset:///audio/es/vocab_sistema.ogg")
            }
            challenge(id = 520000085, lessonId = 12005, type = ChallengeType.INTRO, question = "situation", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("situación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("situación")) {
                option(id = 1400000165, text = "situación", correct = true, audioSrc = "asset:///audio/es/vocab_situacioon.ogg")
            }
            challenge(id = 520000086, lessonId = 12005, type = ChallengeType.INTRO, question = "society", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("sociedad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sociedad")) {
                option(id = 1400000166, text = "sociedad", correct = true, audioSrc = "asset:///audio/es/vocab_sociedad.ogg")
            }
            challenge(id = 520000087, lessonId = 12005, type = ChallengeType.INTRO, question = "help", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("socorro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("socorro")) {
                option(id = 1400000167, text = "socorro", correct = true, audioSrc = "asset:///audio/es/vocab_socorro.ogg")
            }
            challenge(id = 520000088, lessonId = 12005, type = ChallengeType.SELECT, question = "Which word means 'symbol'?", orderIndex = 8) {
                option(id = 1400000168, text = "símbolo", correct = true, audioSrc = "asset:///audio/es/vocab_siimbolo.ogg")
                option(id = 1400000169, text = "simpatía", correct = false, audioSrc = "asset:///audio/es/vocab_simpatiia.ogg")
                option(id = 1400000170, text = "síntoma", correct = false, audioSrc = "asset:///audio/es/vocab_siintoma.ogg")
            }
            challenge(id = 520000089, lessonId = 12005, type = ChallengeType.SELECT, question = "Which word means 'friendliness'?", orderIndex = 9) {
                option(id = 1400000171, text = "sirena", correct = false, audioSrc = "asset:///audio/es/vocab_sirena.ogg")
                option(id = 1400000172, text = "simpatía", correct = true, audioSrc = "asset:///audio/es/vocab_simpatiia.ogg")
                option(id = 1400000173, text = "síntoma", correct = false, audioSrc = "asset:///audio/es/vocab_siintoma.ogg")
            }
            challenge(id = 520000090, lessonId = 12005, type = ChallengeType.SELECT, question = "Which word means 'symptom'?", orderIndex = 10) {
                option(id = 1400000174, text = "sirena", correct = false, audioSrc = "asset:///audio/es/vocab_sirena.ogg")
                option(id = 1400000175, text = "sistema", correct = false, audioSrc = "asset:///audio/es/vocab_sistema.ogg")
                option(id = 1400000176, text = "síntoma", correct = true, audioSrc = "asset:///audio/es/vocab_siintoma.ogg")
            }
            challenge(id = 520000091, lessonId = 12005, type = ChallengeType.SELECT, question = "Which word means 'siren'?", orderIndex = 11) {
                option(id = 1400000177, text = "sirena", correct = true, audioSrc = "asset:///audio/es/vocab_sirena.ogg")
                option(id = 1400000178, text = "sistema", correct = false, audioSrc = "asset:///audio/es/vocab_sistema.ogg")
                option(id = 1400000179, text = "situación", correct = false, audioSrc = "asset:///audio/es/vocab_situacioon.ogg")
            }
            challenge(id = 520000092, lessonId = 12005, type = ChallengeType.SELECT, question = "Which word means 'system'?", orderIndex = 12) {
                option(id = 1400000180, text = "situación", correct = false, audioSrc = "asset:///audio/es/vocab_situacioon.ogg")
                option(id = 1400000181, text = "sistema", correct = true, audioSrc = "asset:///audio/es/vocab_sistema.ogg")
                option(id = 1400000182, text = "sociedad", correct = false, audioSrc = "asset:///audio/es/vocab_sociedad.ogg")
            }
            challenge(id = 520000093, lessonId = 12005, type = ChallengeType.SELECT, question = "Which word means 'situation'?", orderIndex = 13) {
                option(id = 1400000183, text = "sociedad", correct = false, audioSrc = "asset:///audio/es/vocab_sociedad.ogg")
                option(id = 1400000184, text = "socorro", correct = false, audioSrc = "asset:///audio/es/vocab_socorro.ogg")
                option(id = 1400000185, text = "situación", correct = true, audioSrc = "asset:///audio/es/vocab_situacioon.ogg")
            }
            challenge(id = 520000094, lessonId = 12005, type = ChallengeType.SELECT, question = "Which word means 'society'?", orderIndex = 14) {
                option(id = 1400000186, text = "sociedad", correct = true, audioSrc = "asset:///audio/es/vocab_sociedad.ogg")
                option(id = 1400000187, text = "socorro", correct = false, audioSrc = "asset:///audio/es/vocab_socorro.ogg")
                option(id = 1400000188, text = "símbolo", correct = false, audioSrc = "asset:///audio/es/vocab_siimbolo.ogg")
            }
            challenge(id = 520000095, lessonId = 12005, type = ChallengeType.SELECT, question = "Which word means 'help'?", orderIndex = 15) {
                option(id = 1400000189, text = "simpatía", correct = false, audioSrc = "asset:///audio/es/vocab_simpatiia.ogg")
                option(id = 1400000190, text = "socorro", correct = true, audioSrc = "asset:///audio/es/vocab_socorro.ogg")
                option(id = 1400000191, text = "símbolo", correct = false, audioSrc = "asset:///audio/es/vocab_siimbolo.ogg")
            }
            challenge(id = 520000096, lessonId = 12006, type = ChallengeType.INTRO, question = "soldier", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("soldado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("soldado")) {
                option(id = 1400000192, text = "soldado", correct = true, audioSrc = "asset:///audio/es/vocab_soldado.ogg")
            }
            challenge(id = 520000097, lessonId = 12006, type = ChallengeType.INTRO, question = "solution", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("solución"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("solución")) {
                option(id = 1400000193, text = "solución", correct = true, audioSrc = "asset:///audio/es/vocab_solucioon.ogg")
            }
            challenge(id = 520000098, lessonId = 12006, type = ChallengeType.INTRO, question = "shadow", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("sombra"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sombra")) {
                option(id = 1400000194, text = "sombra", correct = true, audioSrc = "asset:///audio/es/vocab_sombra.ogg")
            }
            challenge(id = 520000099, lessonId = 12006, type = ChallengeType.INTRO, question = "suspicion", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("sospecha"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sospecha")) {
                option(id = 1400000195, text = "sospecha", correct = true, audioSrc = "asset:///audio/es/vocab_sospecha.ogg")
            }
            challenge(id = 520000100, lessonId = 12006, type = ChallengeType.INTRO, question = "basement", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("sótano"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sótano")) {
                option(id = 1400000196, text = "sótano", correct = true, audioSrc = "asset:///audio/es/vocab_sootano.ogg")
            }
            challenge(id = 520000101, lessonId = 12006, type = ChallengeType.INTRO, question = "softness", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("suavidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("suavidad")) {
                option(id = 1400000197, text = "suavidad", correct = true, audioSrc = "asset:///audio/es/vocab_suavidad.ogg")
            }
            challenge(id = 520000102, lessonId = 12006, type = ChallengeType.INTRO, question = "salary", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("sueldo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sueldo")) {
                option(id = 1400000198, text = "sueldo", correct = true, audioSrc = "asset:///audio/es/vocab_sueldo.ogg")
            }
            challenge(id = 520000103, lessonId = 12006, type = ChallengeType.INTRO, question = "luck", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("suerte"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("suerte")) {
                option(id = 1400000199, text = "suerte", correct = true, audioSrc = "asset:///audio/es/vocab_suerte.ogg")
            }
            challenge(id = 520000104, lessonId = 12006, type = ChallengeType.SELECT, question = "Which word means 'soldier'?", orderIndex = 8) {
                option(id = 1400000200, text = "soldado", correct = true, audioSrc = "asset:///audio/es/vocab_soldado.ogg")
                option(id = 1400000201, text = "solución", correct = false, audioSrc = "asset:///audio/es/vocab_solucioon.ogg")
                option(id = 1400000202, text = "sombra", correct = false, audioSrc = "asset:///audio/es/vocab_sombra.ogg")
            }
            challenge(id = 520000105, lessonId = 12006, type = ChallengeType.SELECT, question = "Which word means 'solution'?", orderIndex = 9) {
                option(id = 1400000203, text = "sombra", correct = false, audioSrc = "asset:///audio/es/vocab_sombra.ogg")
                option(id = 1400000204, text = "solución", correct = true, audioSrc = "asset:///audio/es/vocab_solucioon.ogg")
                option(id = 1400000205, text = "sospecha", correct = false, audioSrc = "asset:///audio/es/vocab_sospecha.ogg")
            }
            challenge(id = 520000106, lessonId = 12006, type = ChallengeType.SELECT, question = "Which word means 'shadow'?", orderIndex = 10) {
                option(id = 1400000206, text = "sospecha", correct = false, audioSrc = "asset:///audio/es/vocab_sospecha.ogg")
                option(id = 1400000207, text = "sótano", correct = false, audioSrc = "asset:///audio/es/vocab_sootano.ogg")
                option(id = 1400000208, text = "sombra", correct = true, audioSrc = "asset:///audio/es/vocab_sombra.ogg")
            }
            challenge(id = 520000107, lessonId = 12006, type = ChallengeType.SELECT, question = "Which word means 'suspicion'?", orderIndex = 11) {
                option(id = 1400000209, text = "sospecha", correct = true, audioSrc = "asset:///audio/es/vocab_sospecha.ogg")
                option(id = 1400000210, text = "suavidad", correct = false, audioSrc = "asset:///audio/es/vocab_suavidad.ogg")
                option(id = 1400000211, text = "sótano", correct = false, audioSrc = "asset:///audio/es/vocab_sootano.ogg")
            }
            challenge(id = 520000108, lessonId = 12006, type = ChallengeType.SELECT, question = "Which word means 'basement'?", orderIndex = 12) {
                option(id = 1400000212, text = "suavidad", correct = false, audioSrc = "asset:///audio/es/vocab_suavidad.ogg")
                option(id = 1400000213, text = "sótano", correct = true, audioSrc = "asset:///audio/es/vocab_sootano.ogg")
                option(id = 1400000214, text = "sueldo", correct = false, audioSrc = "asset:///audio/es/vocab_sueldo.ogg")
            }
            challenge(id = 520000109, lessonId = 12006, type = ChallengeType.SELECT, question = "Which word means 'softness'?", orderIndex = 13) {
                option(id = 1400000215, text = "sueldo", correct = false, audioSrc = "asset:///audio/es/vocab_sueldo.ogg")
                option(id = 1400000216, text = "suerte", correct = false, audioSrc = "asset:///audio/es/vocab_suerte.ogg")
                option(id = 1400000217, text = "suavidad", correct = true, audioSrc = "asset:///audio/es/vocab_suavidad.ogg")
            }
            challenge(id = 520000110, lessonId = 12006, type = ChallengeType.SELECT, question = "Which word means 'salary'?", orderIndex = 14) {
                option(id = 1400000218, text = "sueldo", correct = true, audioSrc = "asset:///audio/es/vocab_sueldo.ogg")
                option(id = 1400000219, text = "soldado", correct = false, audioSrc = "asset:///audio/es/vocab_soldado.ogg")
                option(id = 1400000220, text = "suerte", correct = false, audioSrc = "asset:///audio/es/vocab_suerte.ogg")
            }
            challenge(id = 520000111, lessonId = 12006, type = ChallengeType.SELECT, question = "Which word means 'luck'?", orderIndex = 15) {
                option(id = 1400000221, text = "soldado", correct = false, audioSrc = "asset:///audio/es/vocab_soldado.ogg")
                option(id = 1400000222, text = "suerte", correct = true, audioSrc = "asset:///audio/es/vocab_suerte.ogg")
                option(id = 1400000223, text = "solución", correct = false, audioSrc = "asset:///audio/es/vocab_solucioon.ogg")
            }
            challenge(id = 520000112, lessonId = 12007, type = ChallengeType.INTRO, question = "subject", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("sujeto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sujeto")) {
                option(id = 1400000224, text = "sujeto", correct = true, audioSrc = "asset:///audio/es/vocab_sujeto.ogg")
            }
            challenge(id = 520000113, lessonId = 12007, type = ChallengeType.INTRO, question = "sum", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("suma"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("suma")) {
                option(id = 1400000225, text = "suma", correct = true, audioSrc = "asset:///audio/es/vocab_suma.ogg")
            }
            challenge(id = 520000114, lessonId = 12007, type = ChallengeType.INTRO, question = "surface", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("superficie"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("superficie")) {
                option(id = 1400000226, text = "superficie", correct = true, audioSrc = "asset:///audio/es/vocab_superficie.ogg")
            }
            challenge(id = 520000115, lessonId = 12007, type = ChallengeType.INTRO, question = "supplement", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("suplemento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("suplemento")) {
                option(id = 1400000227, text = "suplemento", correct = true, audioSrc = "asset:///audio/es/vocab_suplemento.ogg")
            }
            challenge(id = 520000116, lessonId = 12007, type = ChallengeType.INTRO, question = "fright", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("susto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("susto")) {
                option(id = 1400000228, text = "susto", correct = true, audioSrc = "asset:///audio/es/vocab_susto.ogg")
            }
            challenge(id = 520000117, lessonId = 12007, type = ChallengeType.INTRO, question = "tobacco", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("tabaco"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tabaco")) {
                option(id = 1400000229, text = "tabaco", correct = true, audioSrc = "asset:///audio/es/vocab_tabaco.ogg")
            }
            challenge(id = 520000118, lessonId = 12007, type = ChallengeType.INTRO, question = "plank", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("tabla"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tabla")) {
                option(id = 1400000230, text = "tabla", correct = true, audioSrc = "asset:///audio/es/vocab_tabla.ogg")
            }
            challenge(id = 520000119, lessonId = 12007, type = ChallengeType.INTRO, question = "board", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tablero"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tablero")) {
                option(id = 1400000231, text = "tablero", correct = true, audioSrc = "asset:///audio/es/vocab_tablero.ogg")
            }
            challenge(id = 520000120, lessonId = 12007, type = ChallengeType.SELECT, question = "Which word means 'subject'?", orderIndex = 8) {
                option(id = 1400000232, text = "sujeto", correct = true, audioSrc = "asset:///audio/es/vocab_sujeto.ogg")
                option(id = 1400000233, text = "suma", correct = false, audioSrc = "asset:///audio/es/vocab_suma.ogg")
                option(id = 1400000234, text = "superficie", correct = false, audioSrc = "asset:///audio/es/vocab_superficie.ogg")
            }
            challenge(id = 520000121, lessonId = 12007, type = ChallengeType.SELECT, question = "Which word means 'sum'?", orderIndex = 9) {
                option(id = 1400000235, text = "superficie", correct = false, audioSrc = "asset:///audio/es/vocab_superficie.ogg")
                option(id = 1400000236, text = "suma", correct = true, audioSrc = "asset:///audio/es/vocab_suma.ogg")
                option(id = 1400000237, text = "suplemento", correct = false, audioSrc = "asset:///audio/es/vocab_suplemento.ogg")
            }
            challenge(id = 520000122, lessonId = 12007, type = ChallengeType.SELECT, question = "Which word means 'surface'?", orderIndex = 10) {
                option(id = 1400000238, text = "suplemento", correct = false, audioSrc = "asset:///audio/es/vocab_suplemento.ogg")
                option(id = 1400000239, text = "susto", correct = false, audioSrc = "asset:///audio/es/vocab_susto.ogg")
                option(id = 1400000240, text = "superficie", correct = true, audioSrc = "asset:///audio/es/vocab_superficie.ogg")
            }
            challenge(id = 520000123, lessonId = 12007, type = ChallengeType.SELECT, question = "Which word means 'supplement'?", orderIndex = 11) {
                option(id = 1400000241, text = "suplemento", correct = true, audioSrc = "asset:///audio/es/vocab_suplemento.ogg")
                option(id = 1400000242, text = "susto", correct = false, audioSrc = "asset:///audio/es/vocab_susto.ogg")
                option(id = 1400000243, text = "tabaco", correct = false, audioSrc = "asset:///audio/es/vocab_tabaco.ogg")
            }
            challenge(id = 520000124, lessonId = 12007, type = ChallengeType.SELECT, question = "Which word means 'fright'?", orderIndex = 12) {
                option(id = 1400000244, text = "tabaco", correct = false, audioSrc = "asset:///audio/es/vocab_tabaco.ogg")
                option(id = 1400000245, text = "susto", correct = true, audioSrc = "asset:///audio/es/vocab_susto.ogg")
                option(id = 1400000246, text = "tabla", correct = false, audioSrc = "asset:///audio/es/vocab_tabla.ogg")
            }
            challenge(id = 520000125, lessonId = 12007, type = ChallengeType.SELECT, question = "Which word means 'tobacco'?", orderIndex = 13) {
                option(id = 1400000247, text = "tabla", correct = false, audioSrc = "asset:///audio/es/vocab_tabla.ogg")
                option(id = 1400000248, text = "tablero", correct = false, audioSrc = "asset:///audio/es/vocab_tablero.ogg")
                option(id = 1400000249, text = "tabaco", correct = true, audioSrc = "asset:///audio/es/vocab_tabaco.ogg")
            }
            challenge(id = 520000126, lessonId = 12007, type = ChallengeType.SELECT, question = "Which word means 'plank'?", orderIndex = 14) {
                option(id = 1400000250, text = "tabla", correct = true, audioSrc = "asset:///audio/es/vocab_tabla.ogg")
                option(id = 1400000251, text = "sujeto", correct = false, audioSrc = "asset:///audio/es/vocab_sujeto.ogg")
                option(id = 1400000252, text = "tablero", correct = false, audioSrc = "asset:///audio/es/vocab_tablero.ogg")
            }
            challenge(id = 520000127, lessonId = 12007, type = ChallengeType.SELECT, question = "Which word means 'board'?", orderIndex = 15) {
                option(id = 1400000253, text = "sujeto", correct = false, audioSrc = "asset:///audio/es/vocab_sujeto.ogg")
                option(id = 1400000254, text = "tablero", correct = true, audioSrc = "asset:///audio/es/vocab_tablero.ogg")
                option(id = 1400000255, text = "suma", correct = false, audioSrc = "asset:///audio/es/vocab_suma.ogg")
            }
            challenge(id = 520000128, lessonId = 12008, type = ChallengeType.INTRO, question = "talent", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("talento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("talento")) {
                option(id = 1400000256, text = "talento", correct = true, audioSrc = "asset:///audio/es/vocab_talento.ogg")
            }
            challenge(id = 520000129, lessonId = 12008, type = ChallengeType.INTRO, question = "size", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("talla"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("talla")) {
                option(id = 1400000257, text = "talla", correct = true, audioSrc = "asset:///audio/es/vocab_talla.ogg")
            }
            challenge(id = 520000130, lessonId = 12008, type = ChallengeType.INTRO, question = "workshop", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("taller"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("taller")) {
                option(id = 1400000258, text = "taller", correct = true, audioSrc = "asset:///audio/es/vocab_taller.ogg")
            }
            challenge(id = 520000131, lessonId = 12008, type = ChallengeType.INTRO, question = "lid", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("tapa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tapa")) {
                option(id = 1400000259, text = "tapa", correct = true, audioSrc = "asset:///audio/es/vocab_tapa.ogg")
            }
            challenge(id = 520000132, lessonId = 12008, type = ChallengeType.INTRO, question = "fare", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("tarifa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tarifa")) {
                option(id = 1400000260, text = "tarifa", correct = true, audioSrc = "asset:///audio/es/vocab_tarifa.ogg")
            }
            challenge(id = 520000133, lessonId = 12008, type = ChallengeType.INTRO, question = "key", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("tecla"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tecla")) {
                option(id = 1400000261, text = "tecla", correct = true, audioSrc = "asset:///audio/es/vocab_tecla.ogg")
            }
            challenge(id = 520000134, lessonId = 12008, type = ChallengeType.INTRO, question = "keyboard", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("teclado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("teclado")) {
                option(id = 1400000262, text = "teclado", correct = true, audioSrc = "asset:///audio/es/vocab_teclado.ogg")
            }
            challenge(id = 520000135, lessonId = 12008, type = ChallengeType.INTRO, question = "technology", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tecnología"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tecnología")) {
                option(id = 1400000263, text = "tecnología", correct = true, audioSrc = "asset:///audio/es/vocab_tecnologiia.ogg")
            }
            challenge(id = 520000136, lessonId = 12008, type = ChallengeType.SELECT, question = "Which word means 'talent'?", orderIndex = 8) {
                option(id = 1400000264, text = "talento", correct = true, audioSrc = "asset:///audio/es/vocab_talento.ogg")
                option(id = 1400000265, text = "talla", correct = false, audioSrc = "asset:///audio/es/vocab_talla.ogg")
                option(id = 1400000266, text = "taller", correct = false, audioSrc = "asset:///audio/es/vocab_taller.ogg")
            }
            challenge(id = 520000137, lessonId = 12008, type = ChallengeType.SELECT, question = "Which word means 'size'?", orderIndex = 9) {
                option(id = 1400000267, text = "taller", correct = false, audioSrc = "asset:///audio/es/vocab_taller.ogg")
                option(id = 1400000268, text = "talla", correct = true, audioSrc = "asset:///audio/es/vocab_talla.ogg")
                option(id = 1400000269, text = "tapa", correct = false, audioSrc = "asset:///audio/es/vocab_tapa.ogg")
            }
            challenge(id = 520000138, lessonId = 12008, type = ChallengeType.SELECT, question = "Which word means 'workshop'?", orderIndex = 10) {
                option(id = 1400000270, text = "tapa", correct = false, audioSrc = "asset:///audio/es/vocab_tapa.ogg")
                option(id = 1400000271, text = "tarifa", correct = false, audioSrc = "asset:///audio/es/vocab_tarifa.ogg")
                option(id = 1400000272, text = "taller", correct = true, audioSrc = "asset:///audio/es/vocab_taller.ogg")
            }
            challenge(id = 520000139, lessonId = 12008, type = ChallengeType.SELECT, question = "Which word means 'lid'?", orderIndex = 11) {
                option(id = 1400000273, text = "tapa", correct = true, audioSrc = "asset:///audio/es/vocab_tapa.ogg")
                option(id = 1400000274, text = "tarifa", correct = false, audioSrc = "asset:///audio/es/vocab_tarifa.ogg")
                option(id = 1400000275, text = "tecla", correct = false, audioSrc = "asset:///audio/es/vocab_tecla.ogg")
            }
            challenge(id = 520000140, lessonId = 12008, type = ChallengeType.SELECT, question = "Which word means 'fare'?", orderIndex = 12) {
                option(id = 1400000276, text = "tecla", correct = false, audioSrc = "asset:///audio/es/vocab_tecla.ogg")
                option(id = 1400000277, text = "tarifa", correct = true, audioSrc = "asset:///audio/es/vocab_tarifa.ogg")
                option(id = 1400000278, text = "teclado", correct = false, audioSrc = "asset:///audio/es/vocab_teclado.ogg")
            }
            challenge(id = 520000141, lessonId = 12008, type = ChallengeType.SELECT, question = "Which word means 'key'?", orderIndex = 13) {
                option(id = 1400000279, text = "teclado", correct = false, audioSrc = "asset:///audio/es/vocab_teclado.ogg")
                option(id = 1400000280, text = "tecnología", correct = false, audioSrc = "asset:///audio/es/vocab_tecnologiia.ogg")
                option(id = 1400000281, text = "tecla", correct = true, audioSrc = "asset:///audio/es/vocab_tecla.ogg")
            }
            challenge(id = 520000142, lessonId = 12008, type = ChallengeType.SELECT, question = "Which word means 'keyboard'?", orderIndex = 14) {
                option(id = 1400000282, text = "teclado", correct = true, audioSrc = "asset:///audio/es/vocab_teclado.ogg")
                option(id = 1400000283, text = "talento", correct = false, audioSrc = "asset:///audio/es/vocab_talento.ogg")
                option(id = 1400000284, text = "tecnología", correct = false, audioSrc = "asset:///audio/es/vocab_tecnologiia.ogg")
            }
            challenge(id = 520000143, lessonId = 12008, type = ChallengeType.SELECT, question = "Which word means 'technology'?", orderIndex = 15) {
                option(id = 1400000285, text = "talento", correct = false, audioSrc = "asset:///audio/es/vocab_talento.ogg")
                option(id = 1400000286, text = "tecnología", correct = true, audioSrc = "asset:///audio/es/vocab_tecnologiia.ogg")
                option(id = 1400000287, text = "talla", correct = false, audioSrc = "asset:///audio/es/vocab_talla.ogg")
            }
            challenge(id = 520000144, lessonId = 12009, type = ChallengeType.INTRO, question = "roof", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("tejado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tejado")) {
                option(id = 1400000288, text = "tejado", correct = true, audioSrc = "asset:///audio/es/vocab_tejado.ogg")
            }
            challenge(id = 520000145, lessonId = 12009, type = ChallengeType.INTRO, question = "fabric", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("tejido"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tejido")) {
                option(id = 1400000289, text = "tejido", correct = true, audioSrc = "asset:///audio/es/vocab_tejido.ogg")
            }
            challenge(id = 520000146, lessonId = 12009, type = ChallengeType.INTRO, question = "cloth", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("tela"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tela")) {
                option(id = 1400000290, text = "tela", correct = true, audioSrc = "asset:///audio/es/vocab_tela.ogg")
            }
            challenge(id = 520000147, lessonId = 12009, type = ChallengeType.INTRO, question = "topic", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("tema"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tema")) {
                option(id = 1400000291, text = "tema", correct = true, audioSrc = "asset:///audio/es/vocab_tema.ogg")
            }
            challenge(id = 520000148, lessonId = 12009, type = ChallengeType.INTRO, question = "fear", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("temor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("temor")) {
                option(id = 1400000292, text = "temor", correct = true, audioSrc = "asset:///audio/es/vocab_temor.ogg")
            }
            challenge(id = 520000149, lessonId = 12009, type = ChallengeType.INTRO, question = "temperature", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("temperatura"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("temperatura")) {
                option(id = 1400000293, text = "temperatura", correct = true, audioSrc = "asset:///audio/es/vocab_temperatura.ogg")
            }
            challenge(id = 520000150, lessonId = 12009, type = ChallengeType.INTRO, question = "temple", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("templo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("templo")) {
                option(id = 1400000294, text = "templo", correct = true, audioSrc = "asset:///audio/es/vocab_templo.ogg")
            }
            challenge(id = 520000151, lessonId = 12009, type = ChallengeType.INTRO, question = "season", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("temporada"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("temporada")) {
                option(id = 1400000295, text = "temporada", correct = true, audioSrc = "asset:///audio/es/vocab_temporada.ogg")
            }
            challenge(id = 520000152, lessonId = 12009, type = ChallengeType.SELECT, question = "Which word means 'roof'?", orderIndex = 8) {
                option(id = 1400000296, text = "tejado", correct = true, audioSrc = "asset:///audio/es/vocab_tejado.ogg")
                option(id = 1400000297, text = "tejido", correct = false, audioSrc = "asset:///audio/es/vocab_tejido.ogg")
                option(id = 1400000298, text = "tela", correct = false, audioSrc = "asset:///audio/es/vocab_tela.ogg")
            }
            challenge(id = 520000153, lessonId = 12009, type = ChallengeType.SELECT, question = "Which word means 'fabric'?", orderIndex = 9) {
                option(id = 1400000299, text = "tela", correct = false, audioSrc = "asset:///audio/es/vocab_tela.ogg")
                option(id = 1400000300, text = "tejido", correct = true, audioSrc = "asset:///audio/es/vocab_tejido.ogg")
                option(id = 1400000301, text = "tema", correct = false, audioSrc = "asset:///audio/es/vocab_tema.ogg")
            }
            challenge(id = 520000154, lessonId = 12009, type = ChallengeType.SELECT, question = "Which word means 'cloth'?", orderIndex = 10) {
                option(id = 1400000302, text = "tema", correct = false, audioSrc = "asset:///audio/es/vocab_tema.ogg")
                option(id = 1400000303, text = "temor", correct = false, audioSrc = "asset:///audio/es/vocab_temor.ogg")
                option(id = 1400000304, text = "tela", correct = true, audioSrc = "asset:///audio/es/vocab_tela.ogg")
            }
            challenge(id = 520000155, lessonId = 12009, type = ChallengeType.SELECT, question = "Which word means 'topic'?", orderIndex = 11) {
                option(id = 1400000305, text = "tema", correct = true, audioSrc = "asset:///audio/es/vocab_tema.ogg")
                option(id = 1400000306, text = "temor", correct = false, audioSrc = "asset:///audio/es/vocab_temor.ogg")
                option(id = 1400000307, text = "temperatura", correct = false, audioSrc = "asset:///audio/es/vocab_temperatura.ogg")
            }
            challenge(id = 520000156, lessonId = 12009, type = ChallengeType.SELECT, question = "Which word means 'fear'?", orderIndex = 12) {
                option(id = 1400000308, text = "temperatura", correct = false, audioSrc = "asset:///audio/es/vocab_temperatura.ogg")
                option(id = 1400000309, text = "temor", correct = true, audioSrc = "asset:///audio/es/vocab_temor.ogg")
                option(id = 1400000310, text = "templo", correct = false, audioSrc = "asset:///audio/es/vocab_templo.ogg")
            }
            challenge(id = 520000157, lessonId = 12009, type = ChallengeType.SELECT, question = "Which word means 'temperature'?", orderIndex = 13) {
                option(id = 1400000311, text = "templo", correct = false, audioSrc = "asset:///audio/es/vocab_templo.ogg")
                option(id = 1400000312, text = "temporada", correct = false, audioSrc = "asset:///audio/es/vocab_temporada.ogg")
                option(id = 1400000313, text = "temperatura", correct = true, audioSrc = "asset:///audio/es/vocab_temperatura.ogg")
            }
            challenge(id = 520000158, lessonId = 12009, type = ChallengeType.SELECT, question = "Which word means 'temple'?", orderIndex = 14) {
                option(id = 1400000314, text = "templo", correct = true, audioSrc = "asset:///audio/es/vocab_templo.ogg")
                option(id = 1400000315, text = "tejado", correct = false, audioSrc = "asset:///audio/es/vocab_tejado.ogg")
                option(id = 1400000316, text = "temporada", correct = false, audioSrc = "asset:///audio/es/vocab_temporada.ogg")
            }
            challenge(id = 520000159, lessonId = 12009, type = ChallengeType.SELECT, question = "Which word means 'season'?", orderIndex = 15) {
                option(id = 1400000317, text = "tejado", correct = false, audioSrc = "asset:///audio/es/vocab_tejado.ogg")
                option(id = 1400000318, text = "temporada", correct = true, audioSrc = "asset:///audio/es/vocab_temporada.ogg")
                option(id = 1400000319, text = "tejido", correct = false, audioSrc = "asset:///audio/es/vocab_tejido.ogg")
            }
            challenge(id = 520000160, lessonId = 12010, type = ChallengeType.INTRO, question = "theory", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("teoría"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("teoría")) {
                option(id = 1400000320, text = "teoría", correct = true, audioSrc = "asset:///audio/es/vocab_teoriia.ogg")
            }
            challenge(id = 520000161, lessonId = 12010, type = ChallengeType.INTRO, question = "therapy", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("terapia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("terapia")) {
                option(id = 1400000321, text = "terapia", correct = true, audioSrc = "asset:///audio/es/vocab_terapia.ogg")
            }
            challenge(id = 520000162, lessonId = 12010, type = ChallengeType.INTRO, question = "terrace", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("terraza"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("terraza")) {
                option(id = 1400000322, text = "terraza", correct = true, audioSrc = "asset:///audio/es/vocab_terraza.ogg")
            }
            challenge(id = 520000163, lessonId = 12010, type = ChallengeType.INTRO, question = "earthquake", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("terremoto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("terremoto")) {
                option(id = 1400000323, text = "terremoto", correct = true, audioSrc = "asset:///audio/es/vocab_terremoto.ogg")
            }
            challenge(id = 520000164, lessonId = 12010, type = ChallengeType.INTRO, question = "terrain", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("terreno"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("terreno")) {
                option(id = 1400000324, text = "terreno", correct = true, audioSrc = "asset:///audio/es/vocab_terreno.ogg")
            }
            challenge(id = 520000165, lessonId = 12010, type = ChallengeType.INTRO, question = "treasure", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("tesoro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tesoro")) {
                option(id = 1400000325, text = "tesoro", correct = true, audioSrc = "asset:///audio/es/vocab_tesoro.ogg")
            }
            challenge(id = 520000166, lessonId = 12010, type = ChallengeType.INTRO, question = "witness", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("testigo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("testigo")) {
                option(id = 1400000326, text = "testigo", correct = true, audioSrc = "asset:///audio/es/vocab_testigo.ogg")
            }
            challenge(id = 520000167, lessonId = 12010, type = ChallengeType.INTRO, question = "scissors", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tijera"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tijera")) {
                option(id = 1400000327, text = "tijera", correct = true, audioSrc = "asset:///audio/es/vocab_tijera.ogg")
            }
            challenge(id = 520000168, lessonId = 12010, type = ChallengeType.SELECT, question = "Which word means 'theory'?", orderIndex = 8) {
                option(id = 1400000328, text = "teoría", correct = true, audioSrc = "asset:///audio/es/vocab_teoriia.ogg")
                option(id = 1400000329, text = "terapia", correct = false, audioSrc = "asset:///audio/es/vocab_terapia.ogg")
                option(id = 1400000330, text = "terraza", correct = false, audioSrc = "asset:///audio/es/vocab_terraza.ogg")
            }
            challenge(id = 520000169, lessonId = 12010, type = ChallengeType.SELECT, question = "Which word means 'therapy'?", orderIndex = 9) {
                option(id = 1400000331, text = "terraza", correct = false, audioSrc = "asset:///audio/es/vocab_terraza.ogg")
                option(id = 1400000332, text = "terapia", correct = true, audioSrc = "asset:///audio/es/vocab_terapia.ogg")
                option(id = 1400000333, text = "terremoto", correct = false, audioSrc = "asset:///audio/es/vocab_terremoto.ogg")
            }
            challenge(id = 520000170, lessonId = 12010, type = ChallengeType.SELECT, question = "Which word means 'terrace'?", orderIndex = 10) {
                option(id = 1400000334, text = "terremoto", correct = false, audioSrc = "asset:///audio/es/vocab_terremoto.ogg")
                option(id = 1400000335, text = "terreno", correct = false, audioSrc = "asset:///audio/es/vocab_terreno.ogg")
                option(id = 1400000336, text = "terraza", correct = true, audioSrc = "asset:///audio/es/vocab_terraza.ogg")
            }
            challenge(id = 520000171, lessonId = 12010, type = ChallengeType.SELECT, question = "Which word means 'earthquake'?", orderIndex = 11) {
                option(id = 1400000337, text = "terremoto", correct = true, audioSrc = "asset:///audio/es/vocab_terremoto.ogg")
                option(id = 1400000338, text = "terreno", correct = false, audioSrc = "asset:///audio/es/vocab_terreno.ogg")
                option(id = 1400000339, text = "tesoro", correct = false, audioSrc = "asset:///audio/es/vocab_tesoro.ogg")
            }
            challenge(id = 520000172, lessonId = 12010, type = ChallengeType.SELECT, question = "Which word means 'terrain'?", orderIndex = 12) {
                option(id = 1400000340, text = "tesoro", correct = false, audioSrc = "asset:///audio/es/vocab_tesoro.ogg")
                option(id = 1400000341, text = "terreno", correct = true, audioSrc = "asset:///audio/es/vocab_terreno.ogg")
                option(id = 1400000342, text = "testigo", correct = false, audioSrc = "asset:///audio/es/vocab_testigo.ogg")
            }
            challenge(id = 520000173, lessonId = 12010, type = ChallengeType.SELECT, question = "Which word means 'treasure'?", orderIndex = 13) {
                option(id = 1400000343, text = "testigo", correct = false, audioSrc = "asset:///audio/es/vocab_testigo.ogg")
                option(id = 1400000344, text = "tijera", correct = false, audioSrc = "asset:///audio/es/vocab_tijera.ogg")
                option(id = 1400000345, text = "tesoro", correct = true, audioSrc = "asset:///audio/es/vocab_tesoro.ogg")
            }
            challenge(id = 520000174, lessonId = 12010, type = ChallengeType.SELECT, question = "Which word means 'witness'?", orderIndex = 14) {
                option(id = 1400000346, text = "testigo", correct = true, audioSrc = "asset:///audio/es/vocab_testigo.ogg")
                option(id = 1400000347, text = "teoría", correct = false, audioSrc = "asset:///audio/es/vocab_teoriia.ogg")
                option(id = 1400000348, text = "tijera", correct = false, audioSrc = "asset:///audio/es/vocab_tijera.ogg")
            }
            challenge(id = 520000175, lessonId = 12010, type = ChallengeType.SELECT, question = "Which word means 'scissors'?", orderIndex = 15) {
                option(id = 1400000349, text = "teoría", correct = false, audioSrc = "asset:///audio/es/vocab_teoriia.ogg")
                option(id = 1400000350, text = "tijera", correct = true, audioSrc = "asset:///audio/es/vocab_tijera.ogg")
                option(id = 1400000351, text = "terapia", correct = false, audioSrc = "asset:///audio/es/vocab_terapia.ogg")
            }
            challenge(id = 520000176, lessonId = 12011, type = ChallengeType.INTRO, question = "ink", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("tinta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tinta")) {
                option(id = 1400000352, text = "tinta", correct = true, audioSrc = "asset:///audio/es/vocab_tinta.ogg")
            }
            challenge(id = 520000177, lessonId = 12011, type = ChallengeType.INTRO, question = "type", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("tipo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tipo")) {
                option(id = 1400000353, text = "tipo", correct = true, audioSrc = "asset:///audio/es/vocab_tipo.ogg")
            }
            challenge(id = 520000178, lessonId = 12011, type = ChallengeType.INTRO, question = "strip", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("tira"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tira")) {
                option(id = 1400000354, text = "tira", correct = true, audioSrc = "asset:///audio/es/vocab_tira.ogg")
            }
            challenge(id = 520000179, lessonId = 12011, type = ChallengeType.INTRO, question = "title", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("título"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("título")) {
                option(id = 1400000355, text = "título", correct = true, audioSrc = "asset:///audio/es/vocab_tiitulo.ogg")
            }
            challenge(id = 520000180, lessonId = 12011, type = ChallengeType.INTRO, question = "ankle", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("tobillo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tobillo")) {
                option(id = 1400000356, text = "tobillo", correct = true, audioSrc = "asset:///audio/es/manual_vocab_908400.ogg")
            }
            challenge(id = 520000181, lessonId = 12011, type = ChallengeType.INTRO, question = "bacon", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("tocino"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tocino")) {
                option(id = 1400000357, text = "tocino", correct = true, audioSrc = "asset:///audio/es/vocab_tocino.ogg")
            }
            challenge(id = 520000182, lessonId = 12011, type = ChallengeType.INTRO, question = "thyme", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("tomillo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tomillo")) {
                option(id = 1400000358, text = "tomillo", correct = true, audioSrc = "asset:///audio/es/vocab_tomillo.ogg")
            }
            challenge(id = 520000183, lessonId = 12011, type = ChallengeType.INTRO, question = "tone", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tono"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tono")) {
                option(id = 1400000359, text = "tono", correct = true, audioSrc = "asset:///audio/es/vocab_tono.ogg")
            }
            challenge(id = 520000184, lessonId = 12011, type = ChallengeType.SELECT, question = "Which word means 'ink'?", orderIndex = 8) {
                option(id = 1400000360, text = "tinta", correct = true, audioSrc = "asset:///audio/es/vocab_tinta.ogg")
                option(id = 1400000361, text = "tipo", correct = false, audioSrc = "asset:///audio/es/vocab_tipo.ogg")
                option(id = 1400000362, text = "tira", correct = false, audioSrc = "asset:///audio/es/vocab_tira.ogg")
            }
            challenge(id = 520000185, lessonId = 12011, type = ChallengeType.SELECT, question = "Which word means 'type'?", orderIndex = 9) {
                option(id = 1400000363, text = "tira", correct = false, audioSrc = "asset:///audio/es/vocab_tira.ogg")
                option(id = 1400000364, text = "tipo", correct = true, audioSrc = "asset:///audio/es/vocab_tipo.ogg")
                option(id = 1400000365, text = "título", correct = false, audioSrc = "asset:///audio/es/vocab_tiitulo.ogg")
            }
            challenge(id = 520000186, lessonId = 12011, type = ChallengeType.SELECT, question = "Which word means 'strip'?", orderIndex = 10) {
                option(id = 1400000366, text = "tobillo", correct = false, audioSrc = "asset:///audio/es/manual_vocab_908400.ogg")
                option(id = 1400000367, text = "título", correct = false, audioSrc = "asset:///audio/es/vocab_tiitulo.ogg")
                option(id = 1400000368, text = "tira", correct = true, audioSrc = "asset:///audio/es/vocab_tira.ogg")
            }
            challenge(id = 520000187, lessonId = 12011, type = ChallengeType.SELECT, question = "Which word means 'title'?", orderIndex = 11) {
                option(id = 1400000369, text = "título", correct = true, audioSrc = "asset:///audio/es/vocab_tiitulo.ogg")
                option(id = 1400000370, text = "tobillo", correct = false, audioSrc = "asset:///audio/es/manual_vocab_908400.ogg")
                option(id = 1400000371, text = "tocino", correct = false, audioSrc = "asset:///audio/es/vocab_tocino.ogg")
            }
            challenge(id = 520000188, lessonId = 12011, type = ChallengeType.SELECT, question = "Which word means 'ankle'?", orderIndex = 12) {
                option(id = 1400000372, text = "tocino", correct = false, audioSrc = "asset:///audio/es/vocab_tocino.ogg")
                option(id = 1400000373, text = "tobillo", correct = true, audioSrc = "asset:///audio/es/manual_vocab_908400.ogg")
                option(id = 1400000374, text = "tomillo", correct = false, audioSrc = "asset:///audio/es/vocab_tomillo.ogg")
            }
            challenge(id = 520000189, lessonId = 12011, type = ChallengeType.SELECT, question = "Which word means 'bacon'?", orderIndex = 13) {
                option(id = 1400000375, text = "tomillo", correct = false, audioSrc = "asset:///audio/es/vocab_tomillo.ogg")
                option(id = 1400000376, text = "tono", correct = false, audioSrc = "asset:///audio/es/vocab_tono.ogg")
                option(id = 1400000377, text = "tocino", correct = true, audioSrc = "asset:///audio/es/vocab_tocino.ogg")
            }
            challenge(id = 520000190, lessonId = 12011, type = ChallengeType.SELECT, question = "Which word means 'thyme'?", orderIndex = 14) {
                option(id = 1400000378, text = "tomillo", correct = true, audioSrc = "asset:///audio/es/vocab_tomillo.ogg")
                option(id = 1400000379, text = "tinta", correct = false, audioSrc = "asset:///audio/es/vocab_tinta.ogg")
                option(id = 1400000380, text = "tono", correct = false, audioSrc = "asset:///audio/es/vocab_tono.ogg")
            }
            challenge(id = 520000191, lessonId = 12011, type = ChallengeType.SELECT, question = "Which word means 'tone'?", orderIndex = 15) {
                option(id = 1400000381, text = "tinta", correct = false, audioSrc = "asset:///audio/es/vocab_tinta.ogg")
                option(id = 1400000382, text = "tono", correct = true, audioSrc = "asset:///audio/es/vocab_tono.ogg")
                option(id = 1400000383, text = "tipo", correct = false, audioSrc = "asset:///audio/es/vocab_tipo.ogg")
            }
            challenge(id = 520000192, lessonId = 12012, type = ChallengeType.INTRO, question = "storm", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("tormenta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tormenta")) {
                option(id = 1400000384, text = "tormenta", correct = true, audioSrc = "asset:///audio/es/vocab_tormenta.ogg")
            }
            challenge(id = 520000193, lessonId = 12012, type = ChallengeType.INTRO, question = "tornado", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("tornado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tornado")) {
                option(id = 1400000385, text = "tornado", correct = true, audioSrc = "asset:///audio/es/vocab_tornado.ogg")
            }
            challenge(id = 520000194, lessonId = 12012, type = ChallengeType.INTRO, question = "tournament", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("torneo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("torneo")) {
                option(id = 1400000386, text = "torneo", correct = true, audioSrc = "asset:///audio/es/vocab_torneo.ogg")
            }
            challenge(id = 520000195, lessonId = 12012, type = ChallengeType.INTRO, question = "tower", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("torre"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("torre")) {
                option(id = 1400000387, text = "torre", correct = true, audioSrc = "asset:///audio/es/vocab_torre.ogg")
            }
            challenge(id = 520000196, lessonId = 12012, type = ChallengeType.INTRO, question = "cake", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("torta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("torta")) {
                option(id = 1400000388, text = "torta", correct = true, audioSrc = "asset:///audio/es/vocab_torta.ogg")
            }
            challenge(id = 520000197, lessonId = 12012, type = ChallengeType.INTRO, question = "worker", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("trabajador"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("trabajador")) {
                option(id = 1400000389, text = "trabajador", correct = true, audioSrc = "asset:///audio/es/vocab_trabajador.ogg")
            }
            challenge(id = 520000198, lessonId = 12012, type = ChallengeType.INTRO, question = "tradition", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("tradición"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tradición")) {
                option(id = 1400000390, text = "tradición", correct = true, audioSrc = "asset:///audio/es/vocab_tradicioon.ogg")
            }
            challenge(id = 520000199, lessonId = 12012, type = ChallengeType.INTRO, question = "translation", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("traducción"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("traducción")) {
                option(id = 1400000391, text = "traducción", correct = true, audioSrc = "asset:///audio/es/vocab_traduccioon.ogg")
            }
            challenge(id = 520000200, lessonId = 12012, type = ChallengeType.SELECT, question = "Which word means 'storm'?", orderIndex = 8) {
                option(id = 1400000392, text = "tormenta", correct = true, audioSrc = "asset:///audio/es/vocab_tormenta.ogg")
                option(id = 1400000393, text = "tornado", correct = false, audioSrc = "asset:///audio/es/vocab_tornado.ogg")
                option(id = 1400000394, text = "torneo", correct = false, audioSrc = "asset:///audio/es/vocab_torneo.ogg")
            }
            challenge(id = 520000201, lessonId = 12012, type = ChallengeType.SELECT, question = "Which word names a violently rotating column of wind touching the ground?", orderIndex = 9) {
                option(id = 1400000395, text = "torneo", correct = false, audioSrc = "asset:///audio/es/vocab_torneo.ogg")
                option(id = 1400000396, text = "tornado", correct = true, audioSrc = "asset:///audio/es/vocab_tornado.ogg")
                option(id = 1400000397, text = "torre", correct = false, audioSrc = "asset:///audio/es/vocab_torre.ogg")
            }
            challenge(id = 520000202, lessonId = 12012, type = ChallengeType.SELECT, question = "Which word means 'tournament'?", orderIndex = 10) {
                option(id = 1400000398, text = "torre", correct = false, audioSrc = "asset:///audio/es/vocab_torre.ogg")
                option(id = 1400000399, text = "torta", correct = false, audioSrc = "asset:///audio/es/vocab_torta.ogg")
                option(id = 1400000400, text = "torneo", correct = true, audioSrc = "asset:///audio/es/vocab_torneo.ogg")
            }
            challenge(id = 520000203, lessonId = 12012, type = ChallengeType.SELECT, question = "Which word means 'tower'?", orderIndex = 11) {
                option(id = 1400000401, text = "torre", correct = true, audioSrc = "asset:///audio/es/vocab_torre.ogg")
                option(id = 1400000402, text = "torta", correct = false, audioSrc = "asset:///audio/es/vocab_torta.ogg")
                option(id = 1400000403, text = "trabajador", correct = false, audioSrc = "asset:///audio/es/vocab_trabajador.ogg")
            }
            challenge(id = 520000204, lessonId = 12012, type = ChallengeType.SELECT, question = "Which word means 'cake'?", orderIndex = 12) {
                option(id = 1400000404, text = "trabajador", correct = false, audioSrc = "asset:///audio/es/vocab_trabajador.ogg")
                option(id = 1400000405, text = "torta", correct = true, audioSrc = "asset:///audio/es/vocab_torta.ogg")
                option(id = 1400000406, text = "tradición", correct = false, audioSrc = "asset:///audio/es/vocab_tradicioon.ogg")
            }
            challenge(id = 520000205, lessonId = 12012, type = ChallengeType.SELECT, question = "Which word means 'worker'?", orderIndex = 13) {
                option(id = 1400000407, text = "tradición", correct = false, audioSrc = "asset:///audio/es/vocab_tradicioon.ogg")
                option(id = 1400000408, text = "traducción", correct = false, audioSrc = "asset:///audio/es/vocab_traduccioon.ogg")
                option(id = 1400000409, text = "trabajador", correct = true, audioSrc = "asset:///audio/es/vocab_trabajador.ogg")
            }
            challenge(id = 520000206, lessonId = 12012, type = ChallengeType.SELECT, question = "Which word means 'tradition'?", orderIndex = 14) {
                option(id = 1400000410, text = "tradición", correct = true, audioSrc = "asset:///audio/es/vocab_tradicioon.ogg")
                option(id = 1400000411, text = "tormenta", correct = false, audioSrc = "asset:///audio/es/vocab_tormenta.ogg")
                option(id = 1400000412, text = "traducción", correct = false, audioSrc = "asset:///audio/es/vocab_traduccioon.ogg")
            }
            challenge(id = 520000207, lessonId = 12012, type = ChallengeType.SELECT, question = "Which word means 'translation'?", orderIndex = 15) {
                option(id = 1400000413, text = "tormenta", correct = false, audioSrc = "asset:///audio/es/vocab_tormenta.ogg")
                option(id = 1400000414, text = "traducción", correct = true, audioSrc = "asset:///audio/es/vocab_traduccioon.ogg")
                option(id = 1400000415, text = "tornado", correct = false, audioSrc = "asset:///audio/es/vocab_tornado.ogg")
            }
            challenge(id = 520000208, lessonId = 12013, type = ChallengeType.INTRO, question = "traffic", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("tráfico"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tráfico")) {
                option(id = 1400000416, text = "tráfico", correct = true, audioSrc = "asset:///audio/es/vocab_traafico.ogg")
            }
            challenge(id = 520000209, lessonId = 12013, type = ChallengeType.INTRO, question = "section", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("tramo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tramo")) {
                option(id = 1400000417, text = "tramo", correct = true, audioSrc = "asset:///audio/es/vocab_tramo.ogg")
            }
            challenge(id = 520000210, lessonId = 12013, type = ChallengeType.INTRO, question = "calm", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("tranquilidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tranquilidad")) {
                option(id = 1400000418, text = "tranquilidad", correct = true, audioSrc = "asset:///audio/es/vocab_tranquilidad.ogg")
            }
            challenge(id = 520000211, lessonId = 12013, type = ChallengeType.INTRO, question = "tram", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("tranvía"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tranvía")) {
                option(id = 1400000419, text = "tranvía", correct = true, audioSrc = "asset:///audio/es/vocab_tranviia.ogg")
            }
            challenge(id = 520000212, lessonId = 12013, type = ChallengeType.INTRO, question = "rag", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("trapo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("trapo")) {
                option(id = 1400000420, text = "trapo", correct = true, audioSrc = "asset:///audio/es/vocab_trapo.ogg")
            }
            challenge(id = 520000213, lessonId = 12013, type = ChallengeType.INTRO, question = "deal", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("trato"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("trato")) {
                option(id = 1400000421, text = "trato", correct = true, audioSrc = "asset:///audio/es/vocab_trato.ogg")
            }
            challenge(id = 520000214, lessonId = 12013, type = ChallengeType.INTRO, question = "journey", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("trayecto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("trayecto")) {
                option(id = 1400000422, text = "trayecto", correct = true, audioSrc = "asset:///audio/es/vocab_trayecto.ogg")
            }
            challenge(id = 520000215, lessonId = 12013, type = ChallengeType.INTRO, question = "tribe", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tribu"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tribu")) {
                option(id = 1400000423, text = "tribu", correct = true, audioSrc = "asset:///audio/es/vocab_tribu.ogg")
            }
            challenge(id = 520000216, lessonId = 12013, type = ChallengeType.SELECT, question = "Which word means 'traffic'?", orderIndex = 8) {
                option(id = 1400000424, text = "tráfico", correct = true, audioSrc = "asset:///audio/es/vocab_traafico.ogg")
                option(id = 1400000425, text = "tramo", correct = false, audioSrc = "asset:///audio/es/vocab_tramo.ogg")
                option(id = 1400000426, text = "tranquilidad", correct = false, audioSrc = "asset:///audio/es/vocab_tranquilidad.ogg")
            }
            challenge(id = 520000217, lessonId = 12013, type = ChallengeType.SELECT, question = "Which word means 'section'?", orderIndex = 9) {
                option(id = 1400000427, text = "tranquilidad", correct = false, audioSrc = "asset:///audio/es/vocab_tranquilidad.ogg")
                option(id = 1400000428, text = "tramo", correct = true, audioSrc = "asset:///audio/es/vocab_tramo.ogg")
                option(id = 1400000429, text = "tranvía", correct = false, audioSrc = "asset:///audio/es/vocab_tranviia.ogg")
            }
            challenge(id = 520000218, lessonId = 12013, type = ChallengeType.SELECT, question = "Which word means 'calm'?", orderIndex = 10) {
                option(id = 1400000430, text = "tranvía", correct = false, audioSrc = "asset:///audio/es/vocab_tranviia.ogg")
                option(id = 1400000431, text = "trapo", correct = false, audioSrc = "asset:///audio/es/vocab_trapo.ogg")
                option(id = 1400000432, text = "tranquilidad", correct = true, audioSrc = "asset:///audio/es/vocab_tranquilidad.ogg")
            }
            challenge(id = 520000219, lessonId = 12013, type = ChallengeType.SELECT, question = "Which word means 'tram'?", orderIndex = 11) {
                option(id = 1400000433, text = "tranvía", correct = true, audioSrc = "asset:///audio/es/vocab_tranviia.ogg")
                option(id = 1400000434, text = "trapo", correct = false, audioSrc = "asset:///audio/es/vocab_trapo.ogg")
                option(id = 1400000435, text = "trato", correct = false, audioSrc = "asset:///audio/es/vocab_trato.ogg")
            }
            challenge(id = 520000220, lessonId = 12013, type = ChallengeType.SELECT, question = "Which word means 'rag'?", orderIndex = 12) {
                option(id = 1400000436, text = "trato", correct = false, audioSrc = "asset:///audio/es/vocab_trato.ogg")
                option(id = 1400000437, text = "trapo", correct = true, audioSrc = "asset:///audio/es/vocab_trapo.ogg")
                option(id = 1400000438, text = "trayecto", correct = false, audioSrc = "asset:///audio/es/vocab_trayecto.ogg")
            }
            challenge(id = 520000221, lessonId = 12013, type = ChallengeType.SELECT, question = "Which word means 'deal'?", orderIndex = 13) {
                option(id = 1400000439, text = "trayecto", correct = false, audioSrc = "asset:///audio/es/vocab_trayecto.ogg")
                option(id = 1400000440, text = "tribu", correct = false, audioSrc = "asset:///audio/es/vocab_tribu.ogg")
                option(id = 1400000441, text = "trato", correct = true, audioSrc = "asset:///audio/es/vocab_trato.ogg")
            }
            challenge(id = 520000222, lessonId = 12013, type = ChallengeType.SELECT, question = "Which word means 'journey'?", orderIndex = 14) {
                option(id = 1400000442, text = "trayecto", correct = true, audioSrc = "asset:///audio/es/vocab_trayecto.ogg")
                option(id = 1400000443, text = "tribu", correct = false, audioSrc = "asset:///audio/es/vocab_tribu.ogg")
                option(id = 1400000444, text = "tráfico", correct = false, audioSrc = "asset:///audio/es/vocab_traafico.ogg")
            }
            challenge(id = 520000223, lessonId = 12013, type = ChallengeType.SELECT, question = "Which word means 'tribe'?", orderIndex = 15) {
                option(id = 1400000445, text = "tramo", correct = false, audioSrc = "asset:///audio/es/vocab_tramo.ogg")
                option(id = 1400000446, text = "tribu", correct = true, audioSrc = "asset:///audio/es/vocab_tribu.ogg")
                option(id = 1400000447, text = "tráfico", correct = false, audioSrc = "asset:///audio/es/vocab_traafico.ogg")
            }
            challenge(id = 520000224, lessonId = 12014, type = ChallengeType.INTRO, question = "wheat", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("trigo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("trigo")) {
                option(id = 1400000448, text = "trigo", correct = true, audioSrc = "asset:///audio/es/vocab_trigo.ogg")
            }
            challenge(id = 520000225, lessonId = 12014, type = ChallengeType.INTRO, question = "sadness", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("tristeza"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tristeza")) {
                option(id = 1400000449, text = "tristeza", correct = true, audioSrc = "asset:///audio/es/vocab_tristeza.ogg")
            }
            challenge(id = 520000226, lessonId = 12014, type = ChallengeType.INTRO, question = "triumph", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("triunfo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("triunfo")) {
                option(id = 1400000450, text = "triunfo", correct = true, audioSrc = "asset:///audio/es/vocab_triunfo.ogg")
            }
            challenge(id = 520000227, lessonId = 12014, type = ChallengeType.INTRO, question = "piece", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("trozo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("trozo")) {
                option(id = 1400000451, text = "trozo", correct = true, audioSrc = "asset:///audio/es/vocab_trozo.ogg")
            }
            challenge(id = 520000228, lessonId = 12014, type = ChallengeType.INTRO, question = "pipe", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("tubería"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tubería")) {
                option(id = 1400000452, text = "tubería", correct = true, audioSrc = "asset:///audio/es/vocab_tuberiia.ogg")
            }
            challenge(id = 520000229, lessonId = 12014, type = ChallengeType.INTRO, question = "tube", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("tubo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tubo")) {
                option(id = 1400000453, text = "tubo", correct = true, audioSrc = "asset:///audio/es/vocab_tubo.ogg")
            }
            challenge(id = 520000230, lessonId = 12014, type = ChallengeType.INTRO, question = "nut", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("tuerca"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tuerca")) {
                option(id = 1400000454, text = "tuerca", correct = true, audioSrc = "asset:///audio/es/vocab_tuerca.ogg")
            }
            challenge(id = 520000231, lessonId = 12014, type = ChallengeType.INTRO, question = "tomb", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tumba"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tumba")) {
                option(id = 1400000455, text = "tumba", correct = true, audioSrc = "asset:///audio/es/vocab_tumba.ogg")
            }
            challenge(id = 520000232, lessonId = 12014, type = ChallengeType.SELECT, question = "Which word means 'wheat'?", orderIndex = 8) {
                option(id = 1400000456, text = "trigo", correct = true, audioSrc = "asset:///audio/es/vocab_trigo.ogg")
                option(id = 1400000457, text = "tristeza", correct = false, audioSrc = "asset:///audio/es/vocab_tristeza.ogg")
                option(id = 1400000458, text = "triunfo", correct = false, audioSrc = "asset:///audio/es/vocab_triunfo.ogg")
            }
            challenge(id = 520000233, lessonId = 12014, type = ChallengeType.SELECT, question = "Which word means 'sadness'?", orderIndex = 9) {
                option(id = 1400000459, text = "triunfo", correct = false, audioSrc = "asset:///audio/es/vocab_triunfo.ogg")
                option(id = 1400000460, text = "tristeza", correct = true, audioSrc = "asset:///audio/es/vocab_tristeza.ogg")
                option(id = 1400000461, text = "trozo", correct = false, audioSrc = "asset:///audio/es/vocab_trozo.ogg")
            }
            challenge(id = 520000234, lessonId = 12014, type = ChallengeType.SELECT, question = "Which word means 'triumph'?", orderIndex = 10) {
                option(id = 1400000462, text = "trozo", correct = false, audioSrc = "asset:///audio/es/vocab_trozo.ogg")
                option(id = 1400000463, text = "tubería", correct = false, audioSrc = "asset:///audio/es/vocab_tuberiia.ogg")
                option(id = 1400000464, text = "triunfo", correct = true, audioSrc = "asset:///audio/es/vocab_triunfo.ogg")
            }
            challenge(id = 520000235, lessonId = 12014, type = ChallengeType.SELECT, question = "Which word means 'piece'?", orderIndex = 11) {
                option(id = 1400000465, text = "trozo", correct = true, audioSrc = "asset:///audio/es/vocab_trozo.ogg")
                option(id = 1400000466, text = "tubería", correct = false, audioSrc = "asset:///audio/es/vocab_tuberiia.ogg")
                option(id = 1400000467, text = "tubo", correct = false, audioSrc = "asset:///audio/es/vocab_tubo.ogg")
            }
            challenge(id = 520000236, lessonId = 12014, type = ChallengeType.SELECT, question = "Which word means 'pipe'?", orderIndex = 12) {
                option(id = 1400000468, text = "tubo", correct = false, audioSrc = "asset:///audio/es/vocab_tubo.ogg")
                option(id = 1400000469, text = "tubería", correct = true, audioSrc = "asset:///audio/es/vocab_tuberiia.ogg")
                option(id = 1400000470, text = "tuerca", correct = false, audioSrc = "asset:///audio/es/vocab_tuerca.ogg")
            }
            challenge(id = 520000237, lessonId = 12014, type = ChallengeType.SELECT, question = "Which word means 'tube'?", orderIndex = 13) {
                option(id = 1400000471, text = "tuerca", correct = false, audioSrc = "asset:///audio/es/vocab_tuerca.ogg")
                option(id = 1400000472, text = "tumba", correct = false, audioSrc = "asset:///audio/es/vocab_tumba.ogg")
                option(id = 1400000473, text = "tubo", correct = true, audioSrc = "asset:///audio/es/vocab_tubo.ogg")
            }
            challenge(id = 520000238, lessonId = 12014, type = ChallengeType.SELECT, question = "Which word means 'nut'?", orderIndex = 14) {
                option(id = 1400000474, text = "tuerca", correct = true, audioSrc = "asset:///audio/es/vocab_tuerca.ogg")
                option(id = 1400000475, text = "trigo", correct = false, audioSrc = "asset:///audio/es/vocab_trigo.ogg")
                option(id = 1400000476, text = "tumba", correct = false, audioSrc = "asset:///audio/es/vocab_tumba.ogg")
            }
            challenge(id = 520000239, lessonId = 12014, type = ChallengeType.SELECT, question = "Which word means 'tomb'?", orderIndex = 15) {
                option(id = 1400000477, text = "trigo", correct = false, audioSrc = "asset:///audio/es/vocab_trigo.ogg")
                option(id = 1400000478, text = "tumba", correct = true, audioSrc = "asset:///audio/es/vocab_tumba.ogg")
                option(id = 1400000479, text = "tristeza", correct = false, audioSrc = "asset:///audio/es/vocab_tristeza.ogg")
            }
            challenge(id = 520000240, lessonId = 12015, type = ChallengeType.INTRO, question = "tunnel", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("túnel"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("túnel")) {
                option(id = 1400000480, text = "túnel", correct = true, audioSrc = "asset:///audio/es/vocab_tuunel.ogg")
            }
            challenge(id = 520000241, lessonId = 12015, type = ChallengeType.INTRO, question = "shift", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("turno"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("turno")) {
                option(id = 1400000481, text = "turno", correct = true, audioSrc = "asset:///audio/es/vocab_turno.ogg")
            }
            challenge(id = 520000242, lessonId = 12015, type = ChallengeType.INTRO, question = "holidays", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("vacaciones"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vacaciones")) {
                option(id = 1400000482, text = "vacaciones", correct = true, audioSrc = "asset:///audio/es/vocab_vacaciones.ogg")
            }
            challenge(id = 520000243, lessonId = 12015, type = ChallengeType.INTRO, question = "vaccine", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("vacuna"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vacuna")) {
                option(id = 1400000483, text = "vacuna", correct = true, audioSrc = "asset:///audio/es/vocab_vacuna.ogg")
            }
            challenge(id = 520000244, lessonId = 12015, type = ChallengeType.INTRO, question = "valley", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("valle"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("valle")) {
                option(id = 1400000484, text = "valle", correct = true, audioSrc = "asset:///audio/es/vocab_valle.ogg")
            }
            challenge(id = 520000245, lessonId = 12015, type = ChallengeType.INTRO, question = "value", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("valor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("valor")) {
                option(id = 1400000485, text = "valor", correct = true, audioSrc = "asset:///audio/es/vocab_valor.ogg")
            }
            challenge(id = 520000246, lessonId = 12015, type = ChallengeType.INTRO, question = "steam", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("vapor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vapor")) {
                option(id = 1400000486, text = "vapor", correct = true, audioSrc = "asset:///audio/es/vocab_vapor.ogg")
            }
            challenge(id = 520000247, lessonId = 12015, type = ChallengeType.INTRO, question = "variety", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("variedad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("variedad")) {
                option(id = 1400000487, text = "variedad", correct = true, audioSrc = "asset:///audio/es/vocab_variedad.ogg")
            }
            challenge(id = 520000248, lessonId = 12015, type = ChallengeType.SELECT, question = "Which word means 'tunnel'?", orderIndex = 8) {
                option(id = 1400000488, text = "túnel", correct = true, audioSrc = "asset:///audio/es/vocab_tuunel.ogg")
                option(id = 1400000489, text = "turno", correct = false, audioSrc = "asset:///audio/es/vocab_turno.ogg")
                option(id = 1400000490, text = "vacaciones", correct = false, audioSrc = "asset:///audio/es/vocab_vacaciones.ogg")
            }
            challenge(id = 520000249, lessonId = 12015, type = ChallengeType.SELECT, question = "Which word means 'shift'?", orderIndex = 9) {
                option(id = 1400000491, text = "vacaciones", correct = false, audioSrc = "asset:///audio/es/vocab_vacaciones.ogg")
                option(id = 1400000492, text = "turno", correct = true, audioSrc = "asset:///audio/es/vocab_turno.ogg")
                option(id = 1400000493, text = "vacuna", correct = false, audioSrc = "asset:///audio/es/vocab_vacuna.ogg")
            }
            challenge(id = 520000250, lessonId = 12015, type = ChallengeType.SELECT, question = "Which word means 'holidays'?", orderIndex = 10) {
                option(id = 1400000494, text = "vacuna", correct = false, audioSrc = "asset:///audio/es/vocab_vacuna.ogg")
                option(id = 1400000495, text = "valle", correct = false, audioSrc = "asset:///audio/es/vocab_valle.ogg")
                option(id = 1400000496, text = "vacaciones", correct = true, audioSrc = "asset:///audio/es/vocab_vacaciones.ogg")
            }
            challenge(id = 520000251, lessonId = 12015, type = ChallengeType.SELECT, question = "Which word means 'vaccine'?", orderIndex = 11) {
                option(id = 1400000497, text = "vacuna", correct = true, audioSrc = "asset:///audio/es/vocab_vacuna.ogg")
                option(id = 1400000498, text = "valle", correct = false, audioSrc = "asset:///audio/es/vocab_valle.ogg")
                option(id = 1400000499, text = "valor", correct = false, audioSrc = "asset:///audio/es/vocab_valor.ogg")
            }
            challenge(id = 520000252, lessonId = 12015, type = ChallengeType.SELECT, question = "Which word means 'valley'?", orderIndex = 12) {
                option(id = 1400000500, text = "valor", correct = false, audioSrc = "asset:///audio/es/vocab_valor.ogg")
                option(id = 1400000501, text = "valle", correct = true, audioSrc = "asset:///audio/es/vocab_valle.ogg")
                option(id = 1400000502, text = "vapor", correct = false, audioSrc = "asset:///audio/es/vocab_vapor.ogg")
            }
            challenge(id = 520000253, lessonId = 12015, type = ChallengeType.SELECT, question = "Which word means 'value'?", orderIndex = 13) {
                option(id = 1400000503, text = "vapor", correct = false, audioSrc = "asset:///audio/es/vocab_vapor.ogg")
                option(id = 1400000504, text = "variedad", correct = false, audioSrc = "asset:///audio/es/vocab_variedad.ogg")
                option(id = 1400000505, text = "valor", correct = true, audioSrc = "asset:///audio/es/vocab_valor.ogg")
            }
            challenge(id = 520000254, lessonId = 12015, type = ChallengeType.SELECT, question = "Which word means 'steam'?", orderIndex = 14) {
                option(id = 1400000506, text = "vapor", correct = true, audioSrc = "asset:///audio/es/vocab_vapor.ogg")
                option(id = 1400000507, text = "túnel", correct = false, audioSrc = "asset:///audio/es/vocab_tuunel.ogg")
                option(id = 1400000508, text = "variedad", correct = false, audioSrc = "asset:///audio/es/vocab_variedad.ogg")
            }
            challenge(id = 520000255, lessonId = 12015, type = ChallengeType.SELECT, question = "Which word means 'variety'?", orderIndex = 15) {
                option(id = 1400000509, text = "turno", correct = false, audioSrc = "asset:///audio/es/vocab_turno.ogg")
                option(id = 1400000510, text = "variedad", correct = true, audioSrc = "asset:///audio/es/vocab_variedad.ogg")
                option(id = 1400000511, text = "túnel", correct = false, audioSrc = "asset:///audio/es/vocab_tuunel.ogg")
            }
            challenge(id = 520000256, lessonId = 12016, type = ChallengeType.INTRO, question = "vegetable", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("vegetal"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vegetal")) {
                option(id = 1400000512, text = "vegetal", correct = true, audioSrc = "asset:///audio/es/vocab_vegetal.ogg")
            }
            challenge(id = 520000257, lessonId = 12016, type = ChallengeType.INTRO, question = "vehicle", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("vehículo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vehículo")) {
                option(id = 1400000513, text = "vehículo", correct = true, audioSrc = "asset:///audio/es/vocab_vehiiculo.ogg")
            }
            challenge(id = 520000258, lessonId = 12016, type = ChallengeType.INTRO, question = "candle", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("vela"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vela")) {
                option(id = 1400000514, text = "vela", correct = true, audioSrc = "asset:///audio/es/vocab_vela.ogg")
            }
            challenge(id = 520000259, lessonId = 12016, type = ChallengeType.INTRO, question = "speed", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("velocidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("velocidad")) {
                option(id = 1400000515, text = "velocidad", correct = true, audioSrc = "asset:///audio/es/vocab_velocidad.ogg")
            }
            challenge(id = 520000260, lessonId = 12016, type = ChallengeType.INTRO, question = "vein", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("vena"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vena")) {
                option(id = 1400000516, text = "vena", correct = true, audioSrc = "asset:///audio/es/vocab_vena.ogg")
            }
            challenge(id = 520000261, lessonId = 12016, type = ChallengeType.INTRO, question = "sale", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("venta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("venta")) {
                option(id = 1400000517, text = "venta", correct = true, audioSrc = "asset:///audio/es/vocab_venta.ogg")
            }
            challenge(id = 520000262, lessonId = 12016, type = ChallengeType.INTRO, question = "advantage", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("ventaja"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ventaja")) {
                option(id = 1400000518, text = "ventaja", correct = true, audioSrc = "asset:///audio/es/vocab_ventaja.ogg")
            }
            challenge(id = 520000263, lessonId = 12016, type = ChallengeType.INTRO, question = "truth", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("verdad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("verdad")) {
                option(id = 1400000519, text = "verdad", correct = true, audioSrc = "asset:///audio/es/vocab_verdad.ogg")
            }
            challenge(id = 520000264, lessonId = 12016, type = ChallengeType.SELECT, question = "Which word means 'vegetable'?", orderIndex = 8) {
                option(id = 1400000520, text = "vegetal", correct = true, audioSrc = "asset:///audio/es/vocab_vegetal.ogg")
                option(id = 1400000521, text = "vehículo", correct = false, audioSrc = "asset:///audio/es/vocab_vehiiculo.ogg")
                option(id = 1400000522, text = "vela", correct = false, audioSrc = "asset:///audio/es/vocab_vela.ogg")
            }
            challenge(id = 520000265, lessonId = 12016, type = ChallengeType.SELECT, question = "Which word means 'vehicle'?", orderIndex = 9) {
                option(id = 1400000523, text = "vela", correct = false, audioSrc = "asset:///audio/es/vocab_vela.ogg")
                option(id = 1400000524, text = "vehículo", correct = true, audioSrc = "asset:///audio/es/vocab_vehiiculo.ogg")
                option(id = 1400000525, text = "velocidad", correct = false, audioSrc = "asset:///audio/es/vocab_velocidad.ogg")
            }
            challenge(id = 520000266, lessonId = 12016, type = ChallengeType.SELECT, question = "Which word means 'candle'?", orderIndex = 10) {
                option(id = 1400000526, text = "velocidad", correct = false, audioSrc = "asset:///audio/es/vocab_velocidad.ogg")
                option(id = 1400000527, text = "vena", correct = false, audioSrc = "asset:///audio/es/vocab_vena.ogg")
                option(id = 1400000528, text = "vela", correct = true, audioSrc = "asset:///audio/es/vocab_vela.ogg")
            }
            challenge(id = 520000267, lessonId = 12016, type = ChallengeType.SELECT, question = "Which word means 'speed'?", orderIndex = 11) {
                option(id = 1400000529, text = "velocidad", correct = true, audioSrc = "asset:///audio/es/vocab_velocidad.ogg")
                option(id = 1400000530, text = "vena", correct = false, audioSrc = "asset:///audio/es/vocab_vena.ogg")
                option(id = 1400000531, text = "venta", correct = false, audioSrc = "asset:///audio/es/vocab_venta.ogg")
            }
            challenge(id = 520000268, lessonId = 12016, type = ChallengeType.SELECT, question = "Which word means 'vein'?", orderIndex = 12) {
                option(id = 1400000532, text = "venta", correct = false, audioSrc = "asset:///audio/es/vocab_venta.ogg")
                option(id = 1400000533, text = "vena", correct = true, audioSrc = "asset:///audio/es/vocab_vena.ogg")
                option(id = 1400000534, text = "ventaja", correct = false, audioSrc = "asset:///audio/es/vocab_ventaja.ogg")
            }
            challenge(id = 520000269, lessonId = 12016, type = ChallengeType.SELECT, question = "Which word means 'sale'?", orderIndex = 13) {
                option(id = 1400000535, text = "ventaja", correct = false, audioSrc = "asset:///audio/es/vocab_ventaja.ogg")
                option(id = 1400000536, text = "verdad", correct = false, audioSrc = "asset:///audio/es/vocab_verdad.ogg")
                option(id = 1400000537, text = "venta", correct = true, audioSrc = "asset:///audio/es/vocab_venta.ogg")
            }
            challenge(id = 520000270, lessonId = 12016, type = ChallengeType.SELECT, question = "Which word means 'advantage'?", orderIndex = 14) {
                option(id = 1400000538, text = "ventaja", correct = true, audioSrc = "asset:///audio/es/vocab_ventaja.ogg")
                option(id = 1400000539, text = "vegetal", correct = false, audioSrc = "asset:///audio/es/vocab_vegetal.ogg")
                option(id = 1400000540, text = "verdad", correct = false, audioSrc = "asset:///audio/es/vocab_verdad.ogg")
            }
            challenge(id = 520000271, lessonId = 12016, type = ChallengeType.SELECT, question = "Which word means 'truth'?", orderIndex = 15) {
                option(id = 1400000541, text = "vegetal", correct = false, audioSrc = "asset:///audio/es/vocab_vegetal.ogg")
                option(id = 1400000542, text = "verdad", correct = true, audioSrc = "asset:///audio/es/vocab_verdad.ogg")
                option(id = 1400000543, text = "vehículo", correct = false, audioSrc = "asset:///audio/es/vocab_vehiiculo.ogg")
            }
            challenge(id = 520000272, lessonId = 12017, type = ChallengeType.INTRO, question = "gate", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("verja"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("verja")) {
                option(id = 1400000544, text = "verja", correct = true, audioSrc = "asset:///audio/es/vocab_verja.ogg")
            }
            challenge(id = 520000273, lessonId = 12017, type = ChallengeType.INTRO, question = "changing room", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("vestuario"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vestuario")) {
                option(id = 1400000545, text = "vestuario", correct = true, audioSrc = "asset:///audio/es/vocab_vestuario.ogg")
            }
            challenge(id = 520000274, lessonId = 12017, type = ChallengeType.INTRO, question = "vet", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("veterinario"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("veterinario")) {
                option(id = 1400000546, text = "veterinario", correct = true, audioSrc = "asset:///audio/es/vocab_veterinario.ogg")
            }
            challenge(id = 520000275, lessonId = 12017, type = ChallengeType.INTRO, question = "track", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("vía"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vía")) {
                option(id = 1400000547, text = "vía", correct = true, audioSrc = "asset:///audio/es/vocab_viia.ogg")
            }
            challenge(id = 520000276, lessonId = 12017, type = ChallengeType.INTRO, question = "traveller", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("viajero"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("viajero")) {
                option(id = 1400000548, text = "viajero", correct = true, audioSrc = "asset:///audio/es/vocab_viajero.ogg")
            }
            challenge(id = 520000277, lessonId = 12017, type = ChallengeType.INTRO, question = "video game", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("videojuego"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("videojuego")) {
                option(id = 1400000549, text = "videojuego", correct = true, audioSrc = "asset:///audio/es/vocab_videojuego.ogg")
            }
            challenge(id = 520000278, lessonId = 12017, type = ChallengeType.INTRO, question = "violin", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("violín"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("violín")) {
                option(id = 1400000550, text = "violín", correct = true, audioSrc = "asset:///audio/es/vocab_violiin.ogg")
            }
            challenge(id = 520000279, lessonId = 12017, type = ChallengeType.INTRO, question = "virtue", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("virtud"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("virtud")) {
                option(id = 1400000551, text = "virtud", correct = true, audioSrc = "asset:///audio/es/vocab_virtud.ogg")
            }
            challenge(id = 520000280, lessonId = 12017, type = ChallengeType.SELECT, question = "Which word means 'gate'?", orderIndex = 8) {
                option(id = 1400000552, text = "verja", correct = true, audioSrc = "asset:///audio/es/vocab_verja.ogg")
                option(id = 1400000553, text = "vestuario", correct = false, audioSrc = "asset:///audio/es/vocab_vestuario.ogg")
                option(id = 1400000554, text = "veterinario", correct = false, audioSrc = "asset:///audio/es/vocab_veterinario.ogg")
            }
            challenge(id = 520000281, lessonId = 12017, type = ChallengeType.SELECT, question = "Which word means 'changing room'?", orderIndex = 9) {
                option(id = 1400000555, text = "veterinario", correct = false, audioSrc = "asset:///audio/es/vocab_veterinario.ogg")
                option(id = 1400000556, text = "vestuario", correct = true, audioSrc = "asset:///audio/es/vocab_vestuario.ogg")
                option(id = 1400000557, text = "vía", correct = false, audioSrc = "asset:///audio/es/vocab_viia.ogg")
            }
            challenge(id = 520000282, lessonId = 12017, type = ChallengeType.SELECT, question = "Which word means 'vet'?", orderIndex = 10) {
                option(id = 1400000558, text = "viajero", correct = false, audioSrc = "asset:///audio/es/vocab_viajero.ogg")
                option(id = 1400000559, text = "vía", correct = false, audioSrc = "asset:///audio/es/vocab_viia.ogg")
                option(id = 1400000560, text = "veterinario", correct = true, audioSrc = "asset:///audio/es/vocab_veterinario.ogg")
            }
            challenge(id = 520000283, lessonId = 12017, type = ChallengeType.SELECT, question = "Which word means 'track'?", orderIndex = 11) {
                option(id = 1400000561, text = "vía", correct = true, audioSrc = "asset:///audio/es/vocab_viia.ogg")
                option(id = 1400000562, text = "viajero", correct = false, audioSrc = "asset:///audio/es/vocab_viajero.ogg")
                option(id = 1400000563, text = "videojuego", correct = false, audioSrc = "asset:///audio/es/vocab_videojuego.ogg")
            }
            challenge(id = 520000284, lessonId = 12017, type = ChallengeType.SELECT, question = "Which word means 'traveller'?", orderIndex = 12) {
                option(id = 1400000564, text = "videojuego", correct = false, audioSrc = "asset:///audio/es/vocab_videojuego.ogg")
                option(id = 1400000565, text = "viajero", correct = true, audioSrc = "asset:///audio/es/vocab_viajero.ogg")
                option(id = 1400000566, text = "violín", correct = false, audioSrc = "asset:///audio/es/vocab_violiin.ogg")
            }
            challenge(id = 520000285, lessonId = 12017, type = ChallengeType.SELECT, question = "Which word means 'video game'?", orderIndex = 13) {
                option(id = 1400000567, text = "violín", correct = false, audioSrc = "asset:///audio/es/vocab_violiin.ogg")
                option(id = 1400000568, text = "virtud", correct = false, audioSrc = "asset:///audio/es/vocab_virtud.ogg")
                option(id = 1400000569, text = "videojuego", correct = true, audioSrc = "asset:///audio/es/vocab_videojuego.ogg")
            }
            challenge(id = 520000286, lessonId = 12017, type = ChallengeType.SELECT, question = "Which word names a small four-stringed orchestral instrument played with a bow?", orderIndex = 14) {
                option(id = 1400000570, text = "violín", correct = true, audioSrc = "asset:///audio/es/vocab_violiin.ogg")
                option(id = 1400000571, text = "verja", correct = false, audioSrc = "asset:///audio/es/vocab_verja.ogg")
                option(id = 1400000572, text = "virtud", correct = false, audioSrc = "asset:///audio/es/vocab_virtud.ogg")
            }
            challenge(id = 520000287, lessonId = 12017, type = ChallengeType.SELECT, question = "Which word means 'virtue'?", orderIndex = 15) {
                option(id = 1400000573, text = "verja", correct = false, audioSrc = "asset:///audio/es/vocab_verja.ogg")
                option(id = 1400000574, text = "virtud", correct = true, audioSrc = "asset:///audio/es/vocab_virtud.ogg")
                option(id = 1400000575, text = "vestuario", correct = false, audioSrc = "asset:///audio/es/vocab_vestuario.ogg")
            }
            challenge(id = 520000288, lessonId = 12018, type = ChallengeType.INTRO, question = "visa", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("visado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("visado")) {
                option(id = 1400000576, text = "visado", correct = true, audioSrc = "asset:///audio/es/vocab_visado.ogg")
            }
            challenge(id = 520000289, lessonId = 12018, type = ChallengeType.INTRO, question = "view", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("vista"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vista")) {
                option(id = 1400000577, text = "vista", correct = true, audioSrc = "asset:///audio/es/vocab_vista.ogg")
            }
            challenge(id = 520000290, lessonId = 12018, type = ChallengeType.INTRO, question = "vitamin", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("vitamina"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vitamina")) {
                option(id = 1400000578, text = "vitamina", correct = true, audioSrc = "asset:///audio/es/vocab_vitamina.ogg")
            }
            challenge(id = 520000291, lessonId = 12018, type = ChallengeType.INTRO, question = "home", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("vivienda"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vivienda")) {
                option(id = 1400000579, text = "vivienda", correct = true, audioSrc = "asset:///audio/es/vocab_vivienda.ogg")
            }
            challenge(id = 520000292, lessonId = 12018, type = ChallengeType.INTRO, question = "flight", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("vuelo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vuelo")) {
                option(id = 1400000580, text = "vuelo", correct = true, audioSrc = "asset:///audio/es/vocab_vuelo.ogg")
            }
            challenge(id = 520000293, lessonId = 12018, type = ChallengeType.INTRO, question = "return", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("vuelta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vuelta")) {
                option(id = 1400000581, text = "vuelta", correct = true, audioSrc = "asset:///audio/es/vocab_vuelta.ogg")
            }
            challenge(id = 520000294, lessonId = 12018, type = ChallengeType.INTRO, question = "carrot", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("zanahoria"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("zanahoria")) {
                option(id = 1400000582, text = "zanahoria", correct = true, audioSrc = "asset:///audio/es/vocab_zanahoria.ogg")
            }
            challenge(id = 520000295, lessonId = 12018, type = ChallengeType.INTRO, question = "slipper", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("zapatilla"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("zapatilla")) {
                option(id = 1400000583, text = "zapatilla", correct = true, audioSrc = "asset:///audio/es/vocab_zapatilla.ogg")
            }
            challenge(id = 520000296, lessonId = 12018, type = ChallengeType.SELECT, question = "Which word means 'visa'?", orderIndex = 8) {
                option(id = 1400000584, text = "visado", correct = true, audioSrc = "asset:///audio/es/vocab_visado.ogg")
                option(id = 1400000585, text = "vista", correct = false, audioSrc = "asset:///audio/es/vocab_vista.ogg")
                option(id = 1400000586, text = "vitamina", correct = false, audioSrc = "asset:///audio/es/vocab_vitamina.ogg")
            }
            challenge(id = 520000297, lessonId = 12018, type = ChallengeType.SELECT, question = "Which word means 'view'?", orderIndex = 9) {
                option(id = 1400000587, text = "vitamina", correct = false, audioSrc = "asset:///audio/es/vocab_vitamina.ogg")
                option(id = 1400000588, text = "vista", correct = true, audioSrc = "asset:///audio/es/vocab_vista.ogg")
                option(id = 1400000589, text = "vivienda", correct = false, audioSrc = "asset:///audio/es/vocab_vivienda.ogg")
            }
            challenge(id = 520000298, lessonId = 12018, type = ChallengeType.SELECT, question = "Which word means 'vitamin'?", orderIndex = 10) {
                option(id = 1400000590, text = "vivienda", correct = false, audioSrc = "asset:///audio/es/vocab_vivienda.ogg")
                option(id = 1400000591, text = "vuelo", correct = false, audioSrc = "asset:///audio/es/vocab_vuelo.ogg")
                option(id = 1400000592, text = "vitamina", correct = true, audioSrc = "asset:///audio/es/vocab_vitamina.ogg")
            }
            challenge(id = 520000299, lessonId = 12018, type = ChallengeType.SELECT, question = "Which word means 'home'?", orderIndex = 11) {
                option(id = 1400000593, text = "vivienda", correct = true, audioSrc = "asset:///audio/es/vocab_vivienda.ogg")
                option(id = 1400000594, text = "vuelo", correct = false, audioSrc = "asset:///audio/es/vocab_vuelo.ogg")
                option(id = 1400000595, text = "vuelta", correct = false, audioSrc = "asset:///audio/es/vocab_vuelta.ogg")
            }
            challenge(id = 520000300, lessonId = 12018, type = ChallengeType.SELECT, question = "Which word means 'flight'?", orderIndex = 12) {
                option(id = 1400000596, text = "vuelta", correct = false, audioSrc = "asset:///audio/es/vocab_vuelta.ogg")
                option(id = 1400000597, text = "vuelo", correct = true, audioSrc = "asset:///audio/es/vocab_vuelo.ogg")
                option(id = 1400000598, text = "zanahoria", correct = false, audioSrc = "asset:///audio/es/vocab_zanahoria.ogg")
            }
            challenge(id = 520000301, lessonId = 12018, type = ChallengeType.SELECT, question = "Which word means 'return'?", orderIndex = 13) {
                option(id = 1400000599, text = "zanahoria", correct = false, audioSrc = "asset:///audio/es/vocab_zanahoria.ogg")
                option(id = 1400000600, text = "zapatilla", correct = false, audioSrc = "asset:///audio/es/vocab_zapatilla.ogg")
                option(id = 1400000601, text = "vuelta", correct = true, audioSrc = "asset:///audio/es/vocab_vuelta.ogg")
            }
            challenge(id = 520000302, lessonId = 12018, type = ChallengeType.SELECT, question = "Which word means 'carrot'?", orderIndex = 14) {
                option(id = 1400000602, text = "zanahoria", correct = true, audioSrc = "asset:///audio/es/vocab_zanahoria.ogg")
                option(id = 1400000603, text = "visado", correct = false, audioSrc = "asset:///audio/es/vocab_visado.ogg")
                option(id = 1400000604, text = "zapatilla", correct = false, audioSrc = "asset:///audio/es/vocab_zapatilla.ogg")
            }
            challenge(id = 520000303, lessonId = 12018, type = ChallengeType.SELECT, question = "Which word means 'slipper'?", orderIndex = 15) {
                option(id = 1400000605, text = "visado", correct = false, audioSrc = "asset:///audio/es/vocab_visado.ogg")
                option(id = 1400000606, text = "zapatilla", correct = true, audioSrc = "asset:///audio/es/vocab_zapatilla.ogg")
                option(id = 1400000607, text = "vista", correct = false, audioSrc = "asset:///audio/es/vocab_vista.ogg")
            }
            challenge(id = 520000304, lessonId = 12019, type = ChallengeType.INTRO, question = "fox", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("zorro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("zorro")) {
                option(id = 1400000608, text = "zorro", correct = true, audioSrc = "asset:///audio/es/vocab_zorro.ogg")
            }
            challenge(id = 520000305, lessonId = 12019, type = ChallengeType.INTRO, question = "pleasant", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("agradable"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("agradable")) {
                option(id = 1400000609, text = "agradable", correct = true, audioSrc = "asset:///audio/es/vocab_agradable.ogg")
            }
            challenge(id = 520000306, lessonId = 12019, type = ChallengeType.INTRO, question = "bitter", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("amargo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("amargo")) {
                option(id = 1400000610, text = "amargo", correct = true, audioSrc = "asset:///audio/es/vocab_amargo.ogg")
            }
            challenge(id = 520000307, lessonId = 12019, type = ChallengeType.INTRO, question = "wide", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("amplio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("amplio")) {
                option(id = 1400000611, text = "amplio", correct = true, audioSrc = "asset:///audio/es/vocab_amplio.ogg")
            }
            challenge(id = 520000308, lessonId = 12019, type = ChallengeType.INTRO, question = "passionate", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("apasionado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("apasionado")) {
                option(id = 1400000612, text = "apasionado", correct = true, audioSrc = "asset:///audio/es/vocab_apasionado.ogg")
            }
            challenge(id = 520000309, lessonId = 12019, type = ChallengeType.INTRO, question = "bold", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("atrevido"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("atrevido")) {
                option(id = 1400000613, text = "atrevido", correct = true, audioSrc = "asset:///audio/es/vocab_atrevido.ogg")
            }
            challenge(id = 520000310, lessonId = 12019, type = ChallengeType.INTRO, question = "mean", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("avaro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("avaro")) {
                option(id = 1400000614, text = "avaro", correct = true, audioSrc = "asset:///audio/es/vocab_avaro.ogg")
            }
            challenge(id = 520000311, lessonId = 12019, type = ChallengeType.INTRO, question = "beautiful", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("bello"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("bello")) {
                option(id = 1400000615, text = "bello", correct = true, audioSrc = "asset:///audio/es/vocab_bello.ogg")
            }
            challenge(id = 520000312, lessonId = 12019, type = ChallengeType.SELECT, question = "Which word means 'fox'?", orderIndex = 8) {
                option(id = 1400000616, text = "zorro", correct = true, audioSrc = "asset:///audio/es/vocab_zorro.ogg")
                option(id = 1400000617, text = "agradable", correct = false, audioSrc = "asset:///audio/es/vocab_agradable.ogg")
                option(id = 1400000618, text = "amargo", correct = false, audioSrc = "asset:///audio/es/vocab_amargo.ogg")
            }
            challenge(id = 520000313, lessonId = 12019, type = ChallengeType.SELECT, question = "Which word means 'pleasant'?", orderIndex = 9) {
                option(id = 1400000619, text = "amargo", correct = false, audioSrc = "asset:///audio/es/vocab_amargo.ogg")
                option(id = 1400000620, text = "agradable", correct = true, audioSrc = "asset:///audio/es/vocab_agradable.ogg")
                option(id = 1400000621, text = "amplio", correct = false, audioSrc = "asset:///audio/es/vocab_amplio.ogg")
            }
            challenge(id = 520000314, lessonId = 12019, type = ChallengeType.SELECT, question = "Which word means 'bitter'?", orderIndex = 10) {
                option(id = 1400000622, text = "amplio", correct = false, audioSrc = "asset:///audio/es/vocab_amplio.ogg")
                option(id = 1400000623, text = "apasionado", correct = false, audioSrc = "asset:///audio/es/vocab_apasionado.ogg")
                option(id = 1400000624, text = "amargo", correct = true, audioSrc = "asset:///audio/es/vocab_amargo.ogg")
            }
            challenge(id = 520000315, lessonId = 12019, type = ChallengeType.SELECT, question = "Which word means 'wide'?", orderIndex = 11) {
                option(id = 1400000625, text = "amplio", correct = true, audioSrc = "asset:///audio/es/vocab_amplio.ogg")
                option(id = 1400000626, text = "apasionado", correct = false, audioSrc = "asset:///audio/es/vocab_apasionado.ogg")
                option(id = 1400000627, text = "atrevido", correct = false, audioSrc = "asset:///audio/es/vocab_atrevido.ogg")
            }
            challenge(id = 520000316, lessonId = 12019, type = ChallengeType.SELECT, question = "Which word means 'passionate'?", orderIndex = 12) {
                option(id = 1400000628, text = "atrevido", correct = false, audioSrc = "asset:///audio/es/vocab_atrevido.ogg")
                option(id = 1400000629, text = "apasionado", correct = true, audioSrc = "asset:///audio/es/vocab_apasionado.ogg")
                option(id = 1400000630, text = "avaro", correct = false, audioSrc = "asset:///audio/es/vocab_avaro.ogg")
            }
            challenge(id = 520000317, lessonId = 12019, type = ChallengeType.SELECT, question = "Which word means 'bold'?", orderIndex = 13) {
                option(id = 1400000631, text = "avaro", correct = false, audioSrc = "asset:///audio/es/vocab_avaro.ogg")
                option(id = 1400000632, text = "bello", correct = false, audioSrc = "asset:///audio/es/vocab_bello.ogg")
                option(id = 1400000633, text = "atrevido", correct = true, audioSrc = "asset:///audio/es/vocab_atrevido.ogg")
            }
            challenge(id = 520000318, lessonId = 12019, type = ChallengeType.SELECT, question = "Which word means 'mean'?", orderIndex = 14) {
                option(id = 1400000634, text = "avaro", correct = true, audioSrc = "asset:///audio/es/vocab_avaro.ogg")
                option(id = 1400000635, text = "bello", correct = false, audioSrc = "asset:///audio/es/vocab_bello.ogg")
                option(id = 1400000636, text = "zorro", correct = false, audioSrc = "asset:///audio/es/vocab_zorro.ogg")
            }
            challenge(id = 520000319, lessonId = 12019, type = ChallengeType.SELECT, question = "Which word means 'beautiful'?", orderIndex = 15) {
                option(id = 1400000637, text = "agradable", correct = false, audioSrc = "asset:///audio/es/vocab_agradable.ogg")
                option(id = 1400000638, text = "bello", correct = true, audioSrc = "asset:///audio/es/vocab_bello.ogg")
                option(id = 1400000639, text = "zorro", correct = false, audioSrc = "asset:///audio/es/vocab_zorro.ogg")
            }
            challenge(id = 520000320, lessonId = 12020, type = ChallengeType.INTRO, question = "soft", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("blando"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("blando")) {
                option(id = 1400000640, text = "blando", correct = true, audioSrc = "asset:///audio/es/vocab_blando.ogg")
            }
            challenge(id = 520000321, lessonId = 12020, type = ChallengeType.INTRO, question = "bright", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("brillante"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("brillante")) {
                option(id = 1400000641, text = "brillante", correct = true, audioSrc = "asset:///audio/es/vocab_brillante.ogg")
            }
            challenge(id = 520000322, lessonId = 12020, type = ChallengeType.INTRO, question = "hot", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("caluroso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("caluroso")) {
                option(id = 1400000642, text = "caluroso", correct = true, audioSrc = "asset:///audio/es/vocab_caluroso.ogg")
            }
            challenge(id = 520000323, lessonId = 12020, type = ChallengeType.INTRO, question = "affectionate", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("cariñoso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cariñoso")) {
                option(id = 1400000643, text = "cariñoso", correct = true, audioSrc = "asset:///audio/es/vocab_carinnoso.ogg")
            }
            challenge(id = 520000324, lessonId = 12020, type = ChallengeType.INTRO, question = "casual", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("casual"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("casual")) {
                option(id = 1400000644, text = "casual", correct = true, audioSrc = "asset:///audio/es/vocab_casual.ogg")
            }
            challenge(id = 520000325, lessonId = 12020, type = ChallengeType.INTRO, question = "jealous", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("celoso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("celoso")) {
                option(id = 1400000645, text = "celoso", correct = true, audioSrc = "asset:///audio/es/vocab_celoso.ogg")
            }
            challenge(id = 520000326, lessonId = 12020, type = ChallengeType.INTRO, question = "true", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("cierto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cierto")) {
                option(id = 1400000646, text = "cierto", correct = true, audioSrc = "asset:///audio/es/vocab_cierto.ogg")
            }
            challenge(id = 520000327, lessonId = 12020, type = ChallengeType.INTRO, question = "complicated", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("complicado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("complicado")) {
                option(id = 1400000647, text = "complicado", correct = true, audioSrc = "asset:///audio/es/vocab_complicado.ogg")
            }
            challenge(id = 520000328, lessonId = 12020, type = ChallengeType.SELECT, question = "Which word means 'soft'?", orderIndex = 8) {
                option(id = 1400000648, text = "blando", correct = true, audioSrc = "asset:///audio/es/vocab_blando.ogg")
                option(id = 1400000649, text = "brillante", correct = false, audioSrc = "asset:///audio/es/vocab_brillante.ogg")
                option(id = 1400000650, text = "caluroso", correct = false, audioSrc = "asset:///audio/es/vocab_caluroso.ogg")
            }
            challenge(id = 520000329, lessonId = 12020, type = ChallengeType.SELECT, question = "Which word means 'bright'?", orderIndex = 9) {
                option(id = 1400000651, text = "caluroso", correct = false, audioSrc = "asset:///audio/es/vocab_caluroso.ogg")
                option(id = 1400000652, text = "brillante", correct = true, audioSrc = "asset:///audio/es/vocab_brillante.ogg")
                option(id = 1400000653, text = "cariñoso", correct = false, audioSrc = "asset:///audio/es/vocab_carinnoso.ogg")
            }
            challenge(id = 520000330, lessonId = 12020, type = ChallengeType.SELECT, question = "Which word means 'hot'?", orderIndex = 10) {
                option(id = 1400000654, text = "cariñoso", correct = false, audioSrc = "asset:///audio/es/vocab_carinnoso.ogg")
                option(id = 1400000655, text = "casual", correct = false, audioSrc = "asset:///audio/es/vocab_casual.ogg")
                option(id = 1400000656, text = "caluroso", correct = true, audioSrc = "asset:///audio/es/vocab_caluroso.ogg")
            }
            challenge(id = 520000331, lessonId = 12020, type = ChallengeType.SELECT, question = "Which word means 'affectionate'?", orderIndex = 11) {
                option(id = 1400000657, text = "cariñoso", correct = true, audioSrc = "asset:///audio/es/vocab_carinnoso.ogg")
                option(id = 1400000658, text = "casual", correct = false, audioSrc = "asset:///audio/es/vocab_casual.ogg")
                option(id = 1400000659, text = "celoso", correct = false, audioSrc = "asset:///audio/es/vocab_celoso.ogg")
            }
            challenge(id = 520000332, lessonId = 12020, type = ChallengeType.SELECT, question = "Which adjective describes relaxed, informal dress or an unplanned event?", orderIndex = 12) {
                option(id = 1400000660, text = "celoso", correct = false, audioSrc = "asset:///audio/es/vocab_celoso.ogg")
                option(id = 1400000661, text = "casual", correct = true, audioSrc = "asset:///audio/es/vocab_casual.ogg")
                option(id = 1400000662, text = "cierto", correct = false, audioSrc = "asset:///audio/es/vocab_cierto.ogg")
            }
            challenge(id = 520000333, lessonId = 12020, type = ChallengeType.SELECT, question = "Which word means 'jealous'?", orderIndex = 13) {
                option(id = 1400000663, text = "cierto", correct = false, audioSrc = "asset:///audio/es/vocab_cierto.ogg")
                option(id = 1400000664, text = "complicado", correct = false, audioSrc = "asset:///audio/es/vocab_complicado.ogg")
                option(id = 1400000665, text = "celoso", correct = true, audioSrc = "asset:///audio/es/vocab_celoso.ogg")
            }
            challenge(id = 520000334, lessonId = 12020, type = ChallengeType.SELECT, question = "Which word means 'true'?", orderIndex = 14) {
                option(id = 1400000666, text = "cierto", correct = true, audioSrc = "asset:///audio/es/vocab_cierto.ogg")
                option(id = 1400000667, text = "blando", correct = false, audioSrc = "asset:///audio/es/vocab_blando.ogg")
                option(id = 1400000668, text = "complicado", correct = false, audioSrc = "asset:///audio/es/vocab_complicado.ogg")
            }
            challenge(id = 520000335, lessonId = 12020, type = ChallengeType.SELECT, question = "Which word means 'complicated'?", orderIndex = 15) {
                option(id = 1400000669, text = "blando", correct = false, audioSrc = "asset:///audio/es/vocab_blando.ogg")
                option(id = 1400000670, text = "complicado", correct = true, audioSrc = "asset:///audio/es/vocab_complicado.ogg")
                option(id = 1400000671, text = "brillante", correct = false, audioSrc = "asset:///audio/es/vocab_brillante.ogg")
            }
            challenge(id = 520000336, lessonId = 12021, type = ChallengeType.INTRO, question = "understanding", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("comprensivo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("comprensivo")) {
                option(id = 1400000672, text = "comprensivo", correct = true, audioSrc = "asset:///audio/es/vocab_comprensivo.ogg")
            }
            challenge(id = 520000337, lessonId = 12021, type = ChallengeType.INTRO, question = "well known", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("conocido"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("conocido")) {
                option(id = 1400000673, text = "conocido", correct = true, audioSrc = "asset:///audio/es/vocab_conocido.ogg")
            }
            challenge(id = 520000338, lessonId = 12021, type = ChallengeType.INTRO, question = "aware", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("consciente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("consciente")) {
                option(id = 1400000674, text = "consciente", correct = true, audioSrc = "asset:///audio/es/vocab_consciente.ogg")
            }
            challenge(id = 520000339, lessonId = 12021, type = ChallengeType.INTRO, question = "careful", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("cuidadoso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cuidadoso")) {
                option(id = 1400000675, text = "cuidadoso", correct = true, audioSrc = "asset:///audio/es/vocab_cuidadoso.ogg")
            }
            challenge(id = 520000340, lessonId = 12021, type = ChallengeType.INTRO, question = "curious", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("curioso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("curioso")) {
                option(id = 1400000676, text = "curioso", correct = true, audioSrc = "asset:///audio/es/vocab_curioso.ogg")
            }
            challenge(id = 520000341, lessonId = 12021, type = ChallengeType.INTRO, question = "delicious", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("delicioso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("delicioso")) {
                option(id = 1400000677, text = "delicioso", correct = true, audioSrc = "asset:///audio/es/vocab_delicioso.ogg")
            }
            challenge(id = 520000342, lessonId = 12021, type = ChallengeType.INTRO, question = "mistrustful", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("desconfiado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("desconfiado")) {
                option(id = 1400000678, text = "desconfiado", correct = true, audioSrc = "asset:///audio/es/vocab_desconfiado.ogg")
            }
            challenge(id = 520000343, lessonId = 12021, type = ChallengeType.INTRO, question = "careless", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("descuidado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("descuidado")) {
                option(id = 1400000679, text = "descuidado", correct = true, audioSrc = "asset:///audio/es/vocab_descuidado.ogg")
            }
            challenge(id = 520000344, lessonId = 12021, type = ChallengeType.SELECT, question = "Which word means 'understanding'?", orderIndex = 8) {
                option(id = 1400000680, text = "comprensivo", correct = true, audioSrc = "asset:///audio/es/vocab_comprensivo.ogg")
                option(id = 1400000681, text = "conocido", correct = false, audioSrc = "asset:///audio/es/vocab_conocido.ogg")
                option(id = 1400000682, text = "consciente", correct = false, audioSrc = "asset:///audio/es/vocab_consciente.ogg")
            }
            challenge(id = 520000345, lessonId = 12021, type = ChallengeType.SELECT, question = "Which word means 'well known'?", orderIndex = 9) {
                option(id = 1400000683, text = "consciente", correct = false, audioSrc = "asset:///audio/es/vocab_consciente.ogg")
                option(id = 1400000684, text = "conocido", correct = true, audioSrc = "asset:///audio/es/vocab_conocido.ogg")
                option(id = 1400000685, text = "cuidadoso", correct = false, audioSrc = "asset:///audio/es/vocab_cuidadoso.ogg")
            }
            challenge(id = 520000346, lessonId = 12021, type = ChallengeType.SELECT, question = "Which word means 'aware'?", orderIndex = 10) {
                option(id = 1400000686, text = "cuidadoso", correct = false, audioSrc = "asset:///audio/es/vocab_cuidadoso.ogg")
                option(id = 1400000687, text = "curioso", correct = false, audioSrc = "asset:///audio/es/vocab_curioso.ogg")
                option(id = 1400000688, text = "consciente", correct = true, audioSrc = "asset:///audio/es/vocab_consciente.ogg")
            }
            challenge(id = 520000347, lessonId = 12021, type = ChallengeType.SELECT, question = "Which word means 'careful'?", orderIndex = 11) {
                option(id = 1400000689, text = "cuidadoso", correct = true, audioSrc = "asset:///audio/es/vocab_cuidadoso.ogg")
                option(id = 1400000690, text = "curioso", correct = false, audioSrc = "asset:///audio/es/vocab_curioso.ogg")
                option(id = 1400000691, text = "delicioso", correct = false, audioSrc = "asset:///audio/es/vocab_delicioso.ogg")
            }
            challenge(id = 520000348, lessonId = 12021, type = ChallengeType.SELECT, question = "Which word means 'curious'?", orderIndex = 12) {
                option(id = 1400000692, text = "delicioso", correct = false, audioSrc = "asset:///audio/es/vocab_delicioso.ogg")
                option(id = 1400000693, text = "curioso", correct = true, audioSrc = "asset:///audio/es/vocab_curioso.ogg")
                option(id = 1400000694, text = "desconfiado", correct = false, audioSrc = "asset:///audio/es/vocab_desconfiado.ogg")
            }
            challenge(id = 520000349, lessonId = 12021, type = ChallengeType.SELECT, question = "Which word means 'delicious'?", orderIndex = 13) {
                option(id = 1400000695, text = "desconfiado", correct = false, audioSrc = "asset:///audio/es/vocab_desconfiado.ogg")
                option(id = 1400000696, text = "descuidado", correct = false, audioSrc = "asset:///audio/es/vocab_descuidado.ogg")
                option(id = 1400000697, text = "delicioso", correct = true, audioSrc = "asset:///audio/es/vocab_delicioso.ogg")
            }
            challenge(id = 520000350, lessonId = 12021, type = ChallengeType.SELECT, question = "Which word means 'mistrustful'?", orderIndex = 14) {
                option(id = 1400000698, text = "desconfiado", correct = true, audioSrc = "asset:///audio/es/vocab_desconfiado.ogg")
                option(id = 1400000699, text = "comprensivo", correct = false, audioSrc = "asset:///audio/es/vocab_comprensivo.ogg")
                option(id = 1400000700, text = "descuidado", correct = false, audioSrc = "asset:///audio/es/vocab_descuidado.ogg")
            }
            challenge(id = 520000351, lessonId = 12021, type = ChallengeType.SELECT, question = "Which word means 'careless'?", orderIndex = 15) {
                option(id = 1400000701, text = "comprensivo", correct = false, audioSrc = "asset:///audio/es/vocab_comprensivo.ogg")
                option(id = 1400000702, text = "descuidado", correct = true, audioSrc = "asset:///audio/es/vocab_descuidado.ogg")
                option(id = 1400000703, text = "conocido", correct = false, audioSrc = "asset:///audio/es/vocab_conocido.ogg")
            }
            challenge(id = 520000352, lessonId = 12022, type = ChallengeType.INTRO, question = "worthy", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("digno"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("digno")) {
                option(id = 1400000704, text = "digno", correct = true, audioSrc = "asset:///audio/es/vocab_digno.ogg")
            }
            challenge(id = 520000353, lessonId = 12022, type = ChallengeType.INTRO, question = "polite", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("educado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("educado")) {
                option(id = 1400000705, text = "educado", correct = true, audioSrc = "asset:///audio/es/vocab_educado.ogg")
            }
            challenge(id = 520000354, lessonId = 12022, type = ChallengeType.INTRO, question = "special", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("especial"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("especial")) {
                option(id = 1400000706, text = "especial", correct = true, audioSrc = "asset:///audio/es/vocab_especial.ogg")
            }
            challenge(id = 520000355, lessonId = 12022, type = ChallengeType.INTRO, question = "strict", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("estricto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("estricto")) {
                option(id = 1400000707, text = "estricto", correct = true, audioSrc = "asset:///audio/es/vocab_estricto.ogg")
            }
            challenge(id = 520000356, lessonId = 12022, type = ChallengeType.INTRO, question = "excellent", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("excelente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("excelente")) {
                option(id = 1400000708, text = "excelente", correct = true, audioSrc = "asset:///audio/es/vocab_excelente.ogg")
            }
            challenge(id = 520000357, lessonId = 12022, type = ChallengeType.INTRO, question = "strange", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("extraño"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("extraño")) {
                option(id = 1400000709, text = "extraño", correct = true, audioSrc = "asset:///audio/es/vocab_extranno.ogg")
            }
            challenge(id = 520000358, lessonId = 12022, type = ChallengeType.INTRO, question = "famous", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("famoso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("famoso")) {
                option(id = 1400000710, text = "famoso", correct = true, audioSrc = "asset:///audio/es/vocab_famoso.ogg")
            }
            challenge(id = 520000359, lessonId = 12022, type = ChallengeType.INTRO, question = "fantastic", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("fantástico"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fantástico")) {
                option(id = 1400000711, text = "fantástico", correct = true, audioSrc = "asset:///audio/es/vocab_fantaastico.ogg")
            }
            challenge(id = 520000360, lessonId = 12022, type = ChallengeType.SELECT, question = "Which word means 'worthy'?", orderIndex = 8) {
                option(id = 1400000712, text = "digno", correct = true, audioSrc = "asset:///audio/es/vocab_digno.ogg")
                option(id = 1400000713, text = "educado", correct = false, audioSrc = "asset:///audio/es/vocab_educado.ogg")
                option(id = 1400000714, text = "especial", correct = false, audioSrc = "asset:///audio/es/vocab_especial.ogg")
            }
            challenge(id = 520000361, lessonId = 12022, type = ChallengeType.SELECT, question = "Which word means 'polite'?", orderIndex = 9) {
                option(id = 1400000715, text = "especial", correct = false, audioSrc = "asset:///audio/es/vocab_especial.ogg")
                option(id = 1400000716, text = "educado", correct = true, audioSrc = "asset:///audio/es/vocab_educado.ogg")
                option(id = 1400000717, text = "estricto", correct = false, audioSrc = "asset:///audio/es/vocab_estricto.ogg")
            }
            challenge(id = 520000362, lessonId = 12022, type = ChallengeType.SELECT, question = "Which word means 'special'?", orderIndex = 10) {
                option(id = 1400000718, text = "estricto", correct = false, audioSrc = "asset:///audio/es/vocab_estricto.ogg")
                option(id = 1400000719, text = "excelente", correct = false, audioSrc = "asset:///audio/es/vocab_excelente.ogg")
                option(id = 1400000720, text = "especial", correct = true, audioSrc = "asset:///audio/es/vocab_especial.ogg")
            }
            challenge(id = 520000363, lessonId = 12022, type = ChallengeType.SELECT, question = "Which word means 'strict'?", orderIndex = 11) {
                option(id = 1400000721, text = "estricto", correct = true, audioSrc = "asset:///audio/es/vocab_estricto.ogg")
                option(id = 1400000722, text = "excelente", correct = false, audioSrc = "asset:///audio/es/vocab_excelente.ogg")
                option(id = 1400000723, text = "extraño", correct = false, audioSrc = "asset:///audio/es/vocab_extranno.ogg")
            }
            challenge(id = 520000364, lessonId = 12022, type = ChallengeType.SELECT, question = "Which word means 'excellent'?", orderIndex = 12) {
                option(id = 1400000724, text = "extraño", correct = false, audioSrc = "asset:///audio/es/vocab_extranno.ogg")
                option(id = 1400000725, text = "excelente", correct = true, audioSrc = "asset:///audio/es/vocab_excelente.ogg")
                option(id = 1400000726, text = "famoso", correct = false, audioSrc = "asset:///audio/es/vocab_famoso.ogg")
            }
            challenge(id = 520000365, lessonId = 12022, type = ChallengeType.SELECT, question = "Which word means 'strange'?", orderIndex = 13) {
                option(id = 1400000727, text = "famoso", correct = false, audioSrc = "asset:///audio/es/vocab_famoso.ogg")
                option(id = 1400000728, text = "fantástico", correct = false, audioSrc = "asset:///audio/es/vocab_fantaastico.ogg")
                option(id = 1400000729, text = "extraño", correct = true, audioSrc = "asset:///audio/es/vocab_extranno.ogg")
            }
            challenge(id = 520000366, lessonId = 12022, type = ChallengeType.SELECT, question = "Which word means 'famous'?", orderIndex = 14) {
                option(id = 1400000730, text = "famoso", correct = true, audioSrc = "asset:///audio/es/vocab_famoso.ogg")
                option(id = 1400000731, text = "digno", correct = false, audioSrc = "asset:///audio/es/vocab_digno.ogg")
                option(id = 1400000732, text = "fantástico", correct = false, audioSrc = "asset:///audio/es/vocab_fantaastico.ogg")
            }
            challenge(id = 520000367, lessonId = 12022, type = ChallengeType.SELECT, question = "Which word means 'fantastic'?", orderIndex = 15) {
                option(id = 1400000733, text = "digno", correct = false, audioSrc = "asset:///audio/es/vocab_digno.ogg")
                option(id = 1400000734, text = "fantástico", correct = true, audioSrc = "asset:///audio/es/vocab_fantaastico.ogg")
                option(id = 1400000735, text = "educado", correct = false, audioSrc = "asset:///audio/es/vocab_educado.ogg")
            }
            challenge(id = 520000368, lessonId = 12023, type = ChallengeType.INTRO, question = "favourite", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("favorito"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("favorito")) {
                option(id = 1400000736, text = "favorito", correct = true, audioSrc = "asset:///audio/es/vocab_favorito.ogg")
            }
            challenge(id = 520000369, lessonId = 12023, type = ChallengeType.INTRO, question = "faithful", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("fiel"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fiel")) {
                option(id = 1400000737, text = "fiel", correct = true, audioSrc = "asset:///audio/es/vocab_fiel.ogg")
            }
            challenge(id = 520000370, lessonId = 12023, type = ChallengeType.INTRO, question = "flexible", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("flexible"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("flexible")) {
                option(id = 1400000738, text = "flexible", correct = true, audioSrc = "asset:///audio/es/vocab_flexible.ogg")
            }
            challenge(id = 520000371, lessonId = 12023, type = ChallengeType.INTRO, question = "formidable", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("formidable"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("formidable")) {
                option(id = 1400000739, text = "formidable", correct = true, audioSrc = "asset:///audio/es/vocab_formidable.ogg")
            }
            challenge(id = 520000372, lessonId = 12023, type = ChallengeType.INTRO, question = "frequent", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("frecuente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("frecuente")) {
                option(id = 1400000740, text = "frecuente", correct = true, audioSrc = "asset:///audio/es/vocab_frecuente.ogg")
            }
            challenge(id = 520000373, lessonId = 12023, type = ChallengeType.INTRO, question = "generous", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("generoso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("generoso")) {
                option(id = 1400000741, text = "generoso", correct = true, audioSrc = "asset:///audio/es/vocab_generoso.ogg")
            }
            challenge(id = 520000374, lessonId = 12023, type = ChallengeType.INTRO, question = "great", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("genial"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("genial")) {
                option(id = 1400000742, text = "genial", correct = true, audioSrc = "asset:///audio/es/vocab_genial.ogg")
            }
            challenge(id = 520000375, lessonId = 12023, type = ChallengeType.INTRO, question = "free", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("gratis"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gratis")) {
                option(id = 1400000743, text = "gratis", correct = true, audioSrc = "asset:///audio/es/vocab_gratis.ogg")
            }
            challenge(id = 520000376, lessonId = 12023, type = ChallengeType.SELECT, question = "Which word means 'favourite'?", orderIndex = 8) {
                option(id = 1400000744, text = "favorito", correct = true, audioSrc = "asset:///audio/es/vocab_favorito.ogg")
                option(id = 1400000745, text = "fiel", correct = false, audioSrc = "asset:///audio/es/vocab_fiel.ogg")
                option(id = 1400000746, text = "flexible", correct = false, audioSrc = "asset:///audio/es/vocab_flexible.ogg")
            }
            challenge(id = 520000377, lessonId = 12023, type = ChallengeType.SELECT, question = "Which word means 'faithful'?", orderIndex = 9) {
                option(id = 1400000747, text = "flexible", correct = false, audioSrc = "asset:///audio/es/vocab_flexible.ogg")
                option(id = 1400000748, text = "fiel", correct = true, audioSrc = "asset:///audio/es/vocab_fiel.ogg")
                option(id = 1400000749, text = "formidable", correct = false, audioSrc = "asset:///audio/es/vocab_formidable.ogg")
            }
            challenge(id = 520000378, lessonId = 12023, type = ChallengeType.SELECT, question = "Which adjective describes something able to bend or adapt easily?", orderIndex = 10) {
                option(id = 1400000750, text = "formidable", correct = false, audioSrc = "asset:///audio/es/vocab_formidable.ogg")
                option(id = 1400000751, text = "frecuente", correct = false, audioSrc = "asset:///audio/es/vocab_frecuente.ogg")
                option(id = 1400000752, text = "flexible", correct = true, audioSrc = "asset:///audio/es/vocab_flexible.ogg")
            }
            challenge(id = 520000379, lessonId = 12023, type = ChallengeType.SELECT, question = "Which adjective describes something impressive, daunting, or remarkably strong?", orderIndex = 11) {
                option(id = 1400000753, text = "formidable", correct = true, audioSrc = "asset:///audio/es/vocab_formidable.ogg")
                option(id = 1400000754, text = "frecuente", correct = false, audioSrc = "asset:///audio/es/vocab_frecuente.ogg")
                option(id = 1400000755, text = "generoso", correct = false, audioSrc = "asset:///audio/es/vocab_generoso.ogg")
            }
            challenge(id = 520000380, lessonId = 12023, type = ChallengeType.SELECT, question = "Which word means 'frequent'?", orderIndex = 12) {
                option(id = 1400000756, text = "generoso", correct = false, audioSrc = "asset:///audio/es/vocab_generoso.ogg")
                option(id = 1400000757, text = "frecuente", correct = true, audioSrc = "asset:///audio/es/vocab_frecuente.ogg")
                option(id = 1400000758, text = "genial", correct = false, audioSrc = "asset:///audio/es/vocab_genial.ogg")
            }
            challenge(id = 520000381, lessonId = 12023, type = ChallengeType.SELECT, question = "Which word means 'generous'?", orderIndex = 13) {
                option(id = 1400000759, text = "genial", correct = false, audioSrc = "asset:///audio/es/vocab_genial.ogg")
                option(id = 1400000760, text = "gratis", correct = false, audioSrc = "asset:///audio/es/vocab_gratis.ogg")
                option(id = 1400000761, text = "generoso", correct = true, audioSrc = "asset:///audio/es/vocab_generoso.ogg")
            }
            challenge(id = 520000382, lessonId = 12023, type = ChallengeType.SELECT, question = "Which word means 'great'?", orderIndex = 14) {
                option(id = 1400000762, text = "genial", correct = true, audioSrc = "asset:///audio/es/vocab_genial.ogg")
                option(id = 1400000763, text = "favorito", correct = false, audioSrc = "asset:///audio/es/vocab_favorito.ogg")
                option(id = 1400000764, text = "gratis", correct = false, audioSrc = "asset:///audio/es/vocab_gratis.ogg")
            }
            challenge(id = 520000383, lessonId = 12023, type = ChallengeType.SELECT, question = "Which word means 'free'?", orderIndex = 15) {
                option(id = 1400000765, text = "favorito", correct = false, audioSrc = "asset:///audio/es/vocab_favorito.ogg")
                option(id = 1400000766, text = "gratis", correct = true, audioSrc = "asset:///audio/es/vocab_gratis.ogg")
                option(id = 1400000767, text = "fiel", correct = false, audioSrc = "asset:///audio/es/vocab_fiel.ogg")
            }
            challenge(id = 520000384, lessonId = 12024, type = ChallengeType.INTRO, question = "serious", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("grave"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("grave")) {
                option(id = 1400000768, text = "grave", correct = true, audioSrc = "asset:///audio/es/vocab_grave.ogg")
            }
            challenge(id = 520000385, lessonId = 12024, type = ChallengeType.INTRO, question = "thick", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("grueso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("grueso")) {
                option(id = 1400000769, text = "grueso", correct = true, audioSrc = "asset:///audio/es/vocab_grueso.ogg")
            }
            challenge(id = 520000386, lessonId = 12024, type = ChallengeType.INTRO, question = "usual", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("habitual"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("habitual")) {
                option(id = 1400000770, text = "habitual", correct = true, audioSrc = "asset:///audio/es/vocab_habitual.ogg")
            }
            challenge(id = 520000387, lessonId = 12024, type = ChallengeType.INTRO, question = "beautiful", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("hermoso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("hermoso")) {
                option(id = 1400000771, text = "hermoso", correct = true, audioSrc = "asset:///audio/es/vocab_hermoso.ogg")
            }
            challenge(id = 520000388, lessonId = 12024, type = ChallengeType.INTRO, question = "honest", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("honesto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("honesto")) {
                option(id = 1400000772, text = "honesto", correct = true, audioSrc = "asset:///audio/es/vocab_honesto.ogg")
            }
            challenge(id = 520000389, lessonId = 12024, type = ChallengeType.INTRO, question = "damp", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("húmedo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("húmedo")) {
                option(id = 1400000773, text = "húmedo", correct = true, audioSrc = "asset:///audio/es/vocab_huumedo.ogg")
            }
            challenge(id = 520000390, lessonId = 12024, type = ChallengeType.INTRO, question = "important", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("importante"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("importante")) {
                option(id = 1400000774, text = "importante", correct = true, audioSrc = "asset:///audio/es/vocab_importante.ogg")
            }
            challenge(id = 520000391, lessonId = 12024, type = ChallengeType.INTRO, question = "impossible", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("imposible"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("imposible")) {
                option(id = 1400000775, text = "imposible", correct = true, audioSrc = "asset:///audio/es/vocab_imposible.ogg")
            }
            challenge(id = 520000392, lessonId = 12024, type = ChallengeType.SELECT, question = "Which word means 'serious'?", orderIndex = 8) {
                option(id = 1400000776, text = "grave", correct = true, audioSrc = "asset:///audio/es/vocab_grave.ogg")
                option(id = 1400000777, text = "grueso", correct = false, audioSrc = "asset:///audio/es/vocab_grueso.ogg")
                option(id = 1400000778, text = "habitual", correct = false, audioSrc = "asset:///audio/es/vocab_habitual.ogg")
            }
            challenge(id = 520000393, lessonId = 12024, type = ChallengeType.SELECT, question = "Which word means 'thick'?", orderIndex = 9) {
                option(id = 1400000779, text = "habitual", correct = false, audioSrc = "asset:///audio/es/vocab_habitual.ogg")
                option(id = 1400000780, text = "grueso", correct = true, audioSrc = "asset:///audio/es/vocab_grueso.ogg")
                option(id = 1400000781, text = "hermoso", correct = false, audioSrc = "asset:///audio/es/vocab_hermoso.ogg")
            }
            challenge(id = 520000394, lessonId = 12024, type = ChallengeType.SELECT, question = "Which word means 'usual'?", orderIndex = 10) {
                option(id = 1400000782, text = "hermoso", correct = false, audioSrc = "asset:///audio/es/vocab_hermoso.ogg")
                option(id = 1400000783, text = "honesto", correct = false, audioSrc = "asset:///audio/es/vocab_honesto.ogg")
                option(id = 1400000784, text = "habitual", correct = true, audioSrc = "asset:///audio/es/vocab_habitual.ogg")
            }
            challenge(id = 520000395, lessonId = 12024, type = ChallengeType.SELECT, question = "Which word means 'beautiful'?", orderIndex = 11) {
                option(id = 1400000785, text = "hermoso", correct = true, audioSrc = "asset:///audio/es/vocab_hermoso.ogg")
                option(id = 1400000786, text = "honesto", correct = false, audioSrc = "asset:///audio/es/vocab_honesto.ogg")
                option(id = 1400000787, text = "húmedo", correct = false, audioSrc = "asset:///audio/es/vocab_huumedo.ogg")
            }
            challenge(id = 520000396, lessonId = 12024, type = ChallengeType.SELECT, question = "Which word means 'honest'?", orderIndex = 12) {
                option(id = 1400000788, text = "húmedo", correct = false, audioSrc = "asset:///audio/es/vocab_huumedo.ogg")
                option(id = 1400000789, text = "honesto", correct = true, audioSrc = "asset:///audio/es/vocab_honesto.ogg")
                option(id = 1400000790, text = "importante", correct = false, audioSrc = "asset:///audio/es/vocab_importante.ogg")
            }
            challenge(id = 520000397, lessonId = 12024, type = ChallengeType.SELECT, question = "Which word means 'damp'?", orderIndex = 13) {
                option(id = 1400000791, text = "importante", correct = false, audioSrc = "asset:///audio/es/vocab_importante.ogg")
                option(id = 1400000792, text = "imposible", correct = false, audioSrc = "asset:///audio/es/vocab_imposible.ogg")
                option(id = 1400000793, text = "húmedo", correct = true, audioSrc = "asset:///audio/es/vocab_huumedo.ogg")
            }
            challenge(id = 520000398, lessonId = 12024, type = ChallengeType.SELECT, question = "Which word means 'important'?", orderIndex = 14) {
                option(id = 1400000794, text = "importante", correct = true, audioSrc = "asset:///audio/es/vocab_importante.ogg")
                option(id = 1400000795, text = "grave", correct = false, audioSrc = "asset:///audio/es/vocab_grave.ogg")
                option(id = 1400000796, text = "imposible", correct = false, audioSrc = "asset:///audio/es/vocab_imposible.ogg")
            }
            challenge(id = 520000399, lessonId = 12024, type = ChallengeType.SELECT, question = "Which word means 'impossible'?", orderIndex = 15) {
                option(id = 1400000797, text = "grave", correct = false, audioSrc = "asset:///audio/es/vocab_grave.ogg")
                option(id = 1400000798, text = "imposible", correct = true, audioSrc = "asset:///audio/es/vocab_imposible.ogg")
                option(id = 1400000799, text = "grueso", correct = false, audioSrc = "asset:///audio/es/vocab_grueso.ogg")
            }
            challenge(id = 520000400, lessonId = 12025, type = ChallengeType.INTRO, question = "incredible", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("increíble"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("increíble")) {
                option(id = 1400000800, text = "increíble", correct = true, audioSrc = "asset:///audio/es/vocab_increiible.ogg")
            }
            challenge(id = 520000401, lessonId = 12025, type = ChallengeType.INTRO, question = "independent", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("independiente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("independiente")) {
                option(id = 1400000801, text = "independiente", correct = true, audioSrc = "asset:///audio/es/vocab_independiente.ogg")
            }
            challenge(id = 520000402, lessonId = 12025, type = ChallengeType.INTRO, question = "useless", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("inútil"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("inútil")) {
                option(id = 1400000802, text = "inútil", correct = true, audioSrc = "asset:///audio/es/vocab_inuutil.ogg")
            }
            challenge(id = 520000403, lessonId = 12025, type = ChallengeType.INTRO, question = "fair", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("justo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("justo")) {
                option(id = 1400000803, text = "justo", correct = true, audioSrc = "asset:///audio/es/vocab_justo.ogg")
            }
            challenge(id = 520000404, lessonId = 12025, type = ChallengeType.INTRO, question = "regrettable", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("lamentable"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("lamentable")) {
                option(id = 1400000804, text = "lamentable", correct = true, audioSrc = "asset:///audio/es/vocab_lamentable.ogg")
            }
            challenge(id = 520000405, lessonId = 12025, type = ChallengeType.INTRO, question = "light", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("ligero"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ligero")) {
                option(id = 1400000805, text = "ligero", correct = true, audioSrc = "asset:///audio/es/vocab_ligero.ogg")
            }
            challenge(id = 520000406, lessonId = 12025, type = ChallengeType.INTRO, question = "wonderful", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("maravilloso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("maravilloso")) {
                option(id = 1400000806, text = "maravilloso", correct = true, audioSrc = "asset:///audio/es/vocab_maravilloso.ogg")
            }
            challenge(id = 520000407, lessonId = 12025, type = ChallengeType.INTRO, question = "annoying", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("molesto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("molesto")) {
                option(id = 1400000807, text = "molesto", correct = true, audioSrc = "asset:///audio/es/vocab_molesto.ogg")
            }
            challenge(id = 520000408, lessonId = 12025, type = ChallengeType.SELECT, question = "Which word means 'incredible'?", orderIndex = 8) {
                option(id = 1400000808, text = "increíble", correct = true, audioSrc = "asset:///audio/es/vocab_increiible.ogg")
                option(id = 1400000809, text = "independiente", correct = false, audioSrc = "asset:///audio/es/vocab_independiente.ogg")
                option(id = 1400000810, text = "inútil", correct = false, audioSrc = "asset:///audio/es/vocab_inuutil.ogg")
            }
            challenge(id = 520000409, lessonId = 12025, type = ChallengeType.SELECT, question = "Which word means 'independent'?", orderIndex = 9) {
                option(id = 1400000811, text = "inútil", correct = false, audioSrc = "asset:///audio/es/vocab_inuutil.ogg")
                option(id = 1400000812, text = "independiente", correct = true, audioSrc = "asset:///audio/es/vocab_independiente.ogg")
                option(id = 1400000813, text = "justo", correct = false, audioSrc = "asset:///audio/es/vocab_justo.ogg")
            }
            challenge(id = 520000410, lessonId = 12025, type = ChallengeType.SELECT, question = "Which word means 'useless'?", orderIndex = 10) {
                option(id = 1400000814, text = "justo", correct = false, audioSrc = "asset:///audio/es/vocab_justo.ogg")
                option(id = 1400000815, text = "lamentable", correct = false, audioSrc = "asset:///audio/es/vocab_lamentable.ogg")
                option(id = 1400000816, text = "inútil", correct = true, audioSrc = "asset:///audio/es/vocab_inuutil.ogg")
            }
            challenge(id = 520000411, lessonId = 12025, type = ChallengeType.SELECT, question = "Which word means 'fair'?", orderIndex = 11) {
                option(id = 1400000817, text = "justo", correct = true, audioSrc = "asset:///audio/es/vocab_justo.ogg")
                option(id = 1400000818, text = "lamentable", correct = false, audioSrc = "asset:///audio/es/vocab_lamentable.ogg")
                option(id = 1400000819, text = "ligero", correct = false, audioSrc = "asset:///audio/es/vocab_ligero.ogg")
            }
            challenge(id = 520000412, lessonId = 12025, type = ChallengeType.SELECT, question = "Which word means 'regrettable'?", orderIndex = 12) {
                option(id = 1400000820, text = "ligero", correct = false, audioSrc = "asset:///audio/es/vocab_ligero.ogg")
                option(id = 1400000821, text = "lamentable", correct = true, audioSrc = "asset:///audio/es/vocab_lamentable.ogg")
                option(id = 1400000822, text = "maravilloso", correct = false, audioSrc = "asset:///audio/es/vocab_maravilloso.ogg")
            }
            challenge(id = 520000413, lessonId = 12025, type = ChallengeType.SELECT, question = "Which word means 'light'?", orderIndex = 13) {
                option(id = 1400000823, text = "maravilloso", correct = false, audioSrc = "asset:///audio/es/vocab_maravilloso.ogg")
                option(id = 1400000824, text = "molesto", correct = false, audioSrc = "asset:///audio/es/vocab_molesto.ogg")
                option(id = 1400000825, text = "ligero", correct = true, audioSrc = "asset:///audio/es/vocab_ligero.ogg")
            }
            challenge(id = 520000414, lessonId = 12025, type = ChallengeType.SELECT, question = "Which word means 'wonderful'?", orderIndex = 14) {
                option(id = 1400000826, text = "maravilloso", correct = true, audioSrc = "asset:///audio/es/vocab_maravilloso.ogg")
                option(id = 1400000827, text = "increíble", correct = false, audioSrc = "asset:///audio/es/vocab_increiible.ogg")
                option(id = 1400000828, text = "molesto", correct = false, audioSrc = "asset:///audio/es/vocab_molesto.ogg")
            }
            challenge(id = 520000415, lessonId = 12025, type = ChallengeType.SELECT, question = "Which word means 'annoying'?", orderIndex = 15) {
                option(id = 1400000829, text = "increíble", correct = false, audioSrc = "asset:///audio/es/vocab_increiible.ogg")
                option(id = 1400000830, text = "molesto", correct = true, audioSrc = "asset:///audio/es/vocab_molesto.ogg")
                option(id = 1400000831, text = "independiente", correct = false, audioSrc = "asset:///audio/es/vocab_independiente.ogg")
            }
            challenge(id = 520000416, lessonId = 12026, type = ChallengeType.INTRO, question = "negative", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("negativo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("negativo")) {
                option(id = 1400000832, text = "negativo", correct = true, audioSrc = "asset:///audio/es/vocab_negativo.ogg")
            }
            challenge(id = 520000417, lessonId = 12026, type = ChallengeType.INTRO, question = "nervous", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("nervioso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("nervioso")) {
                option(id = 1400000833, text = "nervioso", correct = true, audioSrc = "asset:///audio/es/vocab_nervioso.ogg")
            }
            challenge(id = 520000418, lessonId = 12026, type = ChallengeType.INTRO, question = "normal", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("normal"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("normal")) {
                option(id = 1400000834, text = "normal", correct = true, audioSrc = "asset:///audio/es/vocab_normal.ogg")
            }
            challenge(id = 520000419, lessonId = 12026, type = ChallengeType.INTRO, question = "patient", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("paciente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("paciente")) {
                option(id = 1400000835, text = "paciente", correct = true, audioSrc = "asset:///audio/es/vocab_paciente.ogg")
            }
            challenge(id = 520000420, lessonId = 12026, type = ChallengeType.INTRO, question = "lazy", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("perezoso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("perezoso")) {
                option(id = 1400000836, text = "perezoso", correct = true, audioSrc = "asset:///audio/es/vocab_perezoso.ogg")
            }
            challenge(id = 520000421, lessonId = 12026, type = ChallengeType.INTRO, question = "powerful", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("poderoso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("poderoso")) {
                option(id = 1400000837, text = "poderoso", correct = true, audioSrc = "asset:///audio/es/vocab_poderoso.ogg")
            }
            challenge(id = 520000422, lessonId = 12026, type = ChallengeType.INTRO, question = "positive", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("positivo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("positivo")) {
                option(id = 1400000838, text = "positivo", correct = true, audioSrc = "asset:///audio/es/vocab_positivo.ogg")
            }
            challenge(id = 520000423, lessonId = 12026, type = ChallengeType.INTRO, question = "favourite", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("preferido"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("preferido")) {
                option(id = 1400000839, text = "preferido", correct = true, audioSrc = "asset:///audio/es/vocab_preferido.ogg")
            }
            challenge(id = 520000424, lessonId = 12026, type = ChallengeType.SELECT, question = "Which word means 'negative'?", orderIndex = 8) {
                option(id = 1400000840, text = "negativo", correct = true, audioSrc = "asset:///audio/es/vocab_negativo.ogg")
                option(id = 1400000841, text = "nervioso", correct = false, audioSrc = "asset:///audio/es/vocab_nervioso.ogg")
                option(id = 1400000842, text = "normal", correct = false, audioSrc = "asset:///audio/es/vocab_normal.ogg")
            }
            challenge(id = 520000425, lessonId = 12026, type = ChallengeType.SELECT, question = "Which word means 'nervous'?", orderIndex = 9) {
                option(id = 1400000843, text = "normal", correct = false, audioSrc = "asset:///audio/es/vocab_normal.ogg")
                option(id = 1400000844, text = "nervioso", correct = true, audioSrc = "asset:///audio/es/vocab_nervioso.ogg")
                option(id = 1400000845, text = "paciente", correct = false, audioSrc = "asset:///audio/es/vocab_paciente.ogg")
            }
            challenge(id = 520000426, lessonId = 12026, type = ChallengeType.SELECT, question = "Which adjective describes what is usual, typical, or expected?", orderIndex = 10) {
                option(id = 1400000846, text = "paciente", correct = false, audioSrc = "asset:///audio/es/vocab_paciente.ogg")
                option(id = 1400000847, text = "perezoso", correct = false, audioSrc = "asset:///audio/es/vocab_perezoso.ogg")
                option(id = 1400000848, text = "normal", correct = true, audioSrc = "asset:///audio/es/vocab_normal.ogg")
            }
            challenge(id = 520000427, lessonId = 12026, type = ChallengeType.SELECT, question = "Which word means 'patient'?", orderIndex = 11) {
                option(id = 1400000849, text = "paciente", correct = true, audioSrc = "asset:///audio/es/vocab_paciente.ogg")
                option(id = 1400000850, text = "perezoso", correct = false, audioSrc = "asset:///audio/es/vocab_perezoso.ogg")
                option(id = 1400000851, text = "poderoso", correct = false, audioSrc = "asset:///audio/es/vocab_poderoso.ogg")
            }
            challenge(id = 520000428, lessonId = 12026, type = ChallengeType.SELECT, question = "Which word means 'lazy'?", orderIndex = 12) {
                option(id = 1400000852, text = "poderoso", correct = false, audioSrc = "asset:///audio/es/vocab_poderoso.ogg")
                option(id = 1400000853, text = "perezoso", correct = true, audioSrc = "asset:///audio/es/vocab_perezoso.ogg")
                option(id = 1400000854, text = "positivo", correct = false, audioSrc = "asset:///audio/es/vocab_positivo.ogg")
            }
            challenge(id = 520000429, lessonId = 12026, type = ChallengeType.SELECT, question = "Which word means 'powerful'?", orderIndex = 13) {
                option(id = 1400000855, text = "positivo", correct = false, audioSrc = "asset:///audio/es/vocab_positivo.ogg")
                option(id = 1400000856, text = "preferido", correct = false, audioSrc = "asset:///audio/es/vocab_preferido.ogg")
                option(id = 1400000857, text = "poderoso", correct = true, audioSrc = "asset:///audio/es/vocab_poderoso.ogg")
            }
            challenge(id = 520000430, lessonId = 12026, type = ChallengeType.SELECT, question = "Which word means 'positive'?", orderIndex = 14) {
                option(id = 1400000858, text = "positivo", correct = true, audioSrc = "asset:///audio/es/vocab_positivo.ogg")
                option(id = 1400000859, text = "negativo", correct = false, audioSrc = "asset:///audio/es/vocab_negativo.ogg")
                option(id = 1400000860, text = "preferido", correct = false, audioSrc = "asset:///audio/es/vocab_preferido.ogg")
            }
            challenge(id = 520000431, lessonId = 12026, type = ChallengeType.SELECT, question = "Which word means 'favourite'?", orderIndex = 15) {
                option(id = 1400000861, text = "negativo", correct = false, audioSrc = "asset:///audio/es/vocab_negativo.ogg")
                option(id = 1400000862, text = "preferido", correct = true, audioSrc = "asset:///audio/es/vocab_preferido.ogg")
                option(id = 1400000863, text = "nervioso", correct = false, audioSrc = "asset:///audio/es/vocab_nervioso.ogg")
            }
            challenge(id = 520000432, lessonId = 12027, type = ChallengeType.INTRO, question = "worried", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("preocupado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("preocupado")) {
                option(id = 1400000864, text = "preocupado", correct = true, audioSrc = "asset:///audio/es/vocab_preocupado.ogg")
            }
            challenge(id = 520000433, lessonId = 12027, type = ChallengeType.INTRO, question = "ready", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("preparado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("preparado")) {
                option(id = 1400000865, text = "preparado", correct = true, audioSrc = "asset:///audio/es/vocab_preparado.ogg")
            }
            challenge(id = 520000434, lessonId = 12027, type = ChallengeType.INTRO, question = "deep", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("profundo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("profundo")) {
                option(id = 1400000866, text = "profundo", correct = true, audioSrc = "asset:///audio/es/vocab_profundo.ogg")
            }
            challenge(id = 520000435, lessonId = 12027, type = ChallengeType.INTRO, question = "own", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("propio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("propio")) {
                option(id = 1400000867, text = "propio", correct = true, audioSrc = "asset:///audio/es/vocab_propio.ogg")
            }
            challenge(id = 520000436, lessonId = 12027, type = ChallengeType.INTRO, question = "public", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("público"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("público")) {
                option(id = 1400000868, text = "público", correct = true, audioSrc = "asset:///audio/es/vocab_puublico.ogg")
            }
            challenge(id = 520000437, lessonId = 12027, type = ChallengeType.INTRO, question = "dear", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("querido"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("querido")) {
                option(id = 1400000869, text = "querido", correct = true, audioSrc = "asset:///audio/es/vocab_querido.ogg")
            }
            challenge(id = 520000438, lessonId = 12027, type = ChallengeType.INTRO, question = "strange", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("raro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("raro")) {
                option(id = 1400000870, text = "raro", correct = true, audioSrc = "asset:///audio/es/vocab_raro.ogg")
            }
            challenge(id = 520000439, lessonId = 12027, type = ChallengeType.INTRO, question = "reasonable", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("razonable"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("razonable")) {
                option(id = 1400000871, text = "razonable", correct = true, audioSrc = "asset:///audio/es/vocab_razonable.ogg")
            }
            challenge(id = 520000440, lessonId = 12027, type = ChallengeType.SELECT, question = "Which word means 'worried'?", orderIndex = 8) {
                option(id = 1400000872, text = "preocupado", correct = true, audioSrc = "asset:///audio/es/vocab_preocupado.ogg")
                option(id = 1400000873, text = "preparado", correct = false, audioSrc = "asset:///audio/es/vocab_preparado.ogg")
                option(id = 1400000874, text = "profundo", correct = false, audioSrc = "asset:///audio/es/vocab_profundo.ogg")
            }
            challenge(id = 520000441, lessonId = 12027, type = ChallengeType.SELECT, question = "Which word means 'ready'?", orderIndex = 9) {
                option(id = 1400000875, text = "profundo", correct = false, audioSrc = "asset:///audio/es/vocab_profundo.ogg")
                option(id = 1400000876, text = "preparado", correct = true, audioSrc = "asset:///audio/es/vocab_preparado.ogg")
                option(id = 1400000877, text = "propio", correct = false, audioSrc = "asset:///audio/es/vocab_propio.ogg")
            }
            challenge(id = 520000442, lessonId = 12027, type = ChallengeType.SELECT, question = "Which word means 'deep'?", orderIndex = 10) {
                option(id = 1400000878, text = "propio", correct = false, audioSrc = "asset:///audio/es/vocab_propio.ogg")
                option(id = 1400000879, text = "público", correct = false, audioSrc = "asset:///audio/es/vocab_puublico.ogg")
                option(id = 1400000880, text = "profundo", correct = true, audioSrc = "asset:///audio/es/vocab_profundo.ogg")
            }
            challenge(id = 520000443, lessonId = 12027, type = ChallengeType.SELECT, question = "Which word means 'own'?", orderIndex = 11) {
                option(id = 1400000881, text = "propio", correct = true, audioSrc = "asset:///audio/es/vocab_propio.ogg")
                option(id = 1400000882, text = "público", correct = false, audioSrc = "asset:///audio/es/vocab_puublico.ogg")
                option(id = 1400000883, text = "querido", correct = false, audioSrc = "asset:///audio/es/vocab_querido.ogg")
            }
            challenge(id = 520000444, lessonId = 12027, type = ChallengeType.SELECT, question = "Which word means 'public'?", orderIndex = 12) {
                option(id = 1400000884, text = "querido", correct = false, audioSrc = "asset:///audio/es/vocab_querido.ogg")
                option(id = 1400000885, text = "público", correct = true, audioSrc = "asset:///audio/es/vocab_puublico.ogg")
                option(id = 1400000886, text = "raro", correct = false, audioSrc = "asset:///audio/es/vocab_raro.ogg")
            }
            challenge(id = 520000445, lessonId = 12027, type = ChallengeType.SELECT, question = "Which word means 'dear'?", orderIndex = 13) {
                option(id = 1400000887, text = "raro", correct = false, audioSrc = "asset:///audio/es/vocab_raro.ogg")
                option(id = 1400000888, text = "razonable", correct = false, audioSrc = "asset:///audio/es/vocab_razonable.ogg")
                option(id = 1400000889, text = "querido", correct = true, audioSrc = "asset:///audio/es/vocab_querido.ogg")
            }
            challenge(id = 520000446, lessonId = 12027, type = ChallengeType.SELECT, question = "Which word means 'strange'?", orderIndex = 14) {
                option(id = 1400000890, text = "raro", correct = true, audioSrc = "asset:///audio/es/vocab_raro.ogg")
                option(id = 1400000891, text = "preocupado", correct = false, audioSrc = "asset:///audio/es/vocab_preocupado.ogg")
                option(id = 1400000892, text = "razonable", correct = false, audioSrc = "asset:///audio/es/vocab_razonable.ogg")
            }
            challenge(id = 520000447, lessonId = 12027, type = ChallengeType.SELECT, question = "Which word means 'reasonable'?", orderIndex = 15) {
                option(id = 1400000893, text = "preocupado", correct = false, audioSrc = "asset:///audio/es/vocab_preocupado.ogg")
                option(id = 1400000894, text = "razonable", correct = true, audioSrc = "asset:///audio/es/vocab_razonable.ogg")
                option(id = 1400000895, text = "preparado", correct = false, audioSrc = "asset:///audio/es/vocab_preparado.ogg")
            }
            challenge(id = 520000448, lessonId = 12028, type = ChallengeType.INTRO, question = "real", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("real"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("real")) {
                option(id = 1400000896, text = "real", correct = true, audioSrc = "asset:///audio/es/vocab_real.ogg")
            }
            challenge(id = 520000449, lessonId = 12028, type = ChallengeType.INTRO, question = "strong", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("recio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("recio")) {
                option(id = 1400000897, text = "recio", correct = true, audioSrc = "asset:///audio/es/vocab_recio.ogg")
            }
            challenge(id = 520000450, lessonId = 12028, type = ChallengeType.INTRO, question = "romantic", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("romántico"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("romántico")) {
                option(id = 1400000898, text = "romántico", correct = true, audioSrc = "asset:///audio/es/vocab_romaantico.ogg")
            }
            challenge(id = 520000451, lessonId = 12028, type = ChallengeType.SELECT, question = "Which adjective describes something genuine and existing in fact, not imaginary?", orderIndex = 3) {
                option(id = 1400000899, text = "real", correct = true, audioSrc = "asset:///audio/es/vocab_real.ogg")
                option(id = 1400000900, text = "recio", correct = false, audioSrc = "asset:///audio/es/vocab_recio.ogg")
                option(id = 1400000901, text = "romántico", correct = false, audioSrc = "asset:///audio/es/vocab_romaantico.ogg")
            }
            challenge(id = 520000452, lessonId = 12028, type = ChallengeType.SELECT, question = "Which word means 'strong'?", orderIndex = 4) {
                option(id = 1400000902, text = "real", correct = false, audioSrc = "asset:///audio/es/vocab_real.ogg")
                option(id = 1400000903, text = "recio", correct = true, audioSrc = "asset:///audio/es/vocab_recio.ogg")
                option(id = 1400000904, text = "romántico", correct = false, audioSrc = "asset:///audio/es/vocab_romaantico.ogg")
            }
            challenge(id = 520000453, lessonId = 12028, type = ChallengeType.SELECT, question = "Which word means 'romantic'?", orderIndex = 5) {
                option(id = 1400000905, text = "real", correct = false, audioSrc = "asset:///audio/es/vocab_real.ogg")
                option(id = 1400000906, text = "recio", correct = false, audioSrc = "asset:///audio/es/vocab_recio.ogg")
                option(id = 1400000907, text = "romántico", correct = true, audioSrc = "asset:///audio/es/vocab_romaantico.ogg")
            }
            challenge(id = 520000454, lessonId = 12029, type = ChallengeType.STORY, question = "What advantage of working from home is mentioned?", orderIndex = 0, passageId = 930001) {
                option(id = 1400000908, text = "Saves time", correct = true)
                option(id = 1400000909, text = "Earns more money", correct = false)
                option(id = 1400000910, text = "Meets more people", correct = false)
            }
            challenge(id = 520000455, lessonId = 12029, type = ChallengeType.STORY, question = "What problem can working from home cause?", orderIndex = 1, passageId = 930001) {
                option(id = 1400000911, text = "Feeling lonely", correct = true)
                option(id = 1400000912, text = "Working fewer hours", correct = false)
                option(id = 1400000913, text = "Losing equipment", correct = false)
            }
            challenge(id = 520000456, lessonId = 12029, type = ChallengeType.STORY, question = "What should companies do?", orderIndex = 2, passageId = 930001) {
                option(id = 1400000914, text = "Agree clear objectives and meet often", correct = true)
                option(id = 1400000915, text = "Close the office permanently and cut staff", correct = false)
                option(id = 1400000916, text = "Reduce salaries", correct = false)
            }
            challenge(id = 520000457, lessonId = 12029, type = ChallengeType.STORY, question = "What can contaminate city air?", orderIndex = 3, passageId = 930002) {
                option(id = 1400000917, text = "Traffic and industry", correct = true)
                option(id = 1400000918, text = "Public bicycles and leafy parks", correct = false)
                option(id = 1400000919, text = "Rain and wind", correct = false)
            }
            challenge(id = 520000458, lessonId = 12029, type = ChallengeType.STORY, question = "Which small action helps the environment?", orderIndex = 4, passageId = 930002) {
                option(id = 1400000920, text = "Recycling rubbish", correct = true)
                option(id = 1400000921, text = "Buying more plastic", correct = false)
                option(id = 1400000922, text = "Wasting water", correct = false)
            }
            challenge(id = 520000459, lessonId = 12029, type = ChallengeType.STORY, question = "Who is responsible for protecting the environment?", orderIndex = 5, passageId = 930002) {
                option(id = 1400000923, text = "Everyone", correct = true)
                option(id = 1400000924, text = "Only governments", correct = false)
                option(id = 1400000925, text = "Only farmers", correct = false)
            }
            challenge(id = 520000460, lessonId = 12029, type = ChallengeType.STORY, question = "What is different at university compared with school?", orderIndex = 6, passageId = 930003) {
                option(id = 1400000926, text = "Classes are bigger and the pace faster", correct = true)
                option(id = 1400000927, text = "There are far fewer textbooks and assignments overall", correct = false)
                option(id = 1400000928, text = "Students never work", correct = false)
            }
            challenge(id = 520000461, lessonId = 12029, type = ChallengeType.STORY, question = "What habit is essential at university?", orderIndex = 7, passageId = 930003) {
                option(id = 1400000929, text = "Delivering work on time", correct = true)
                option(id = 1400000930, text = "Avoiding reading", correct = false)
                option(id = 1400000931, text = "Working every night", correct = false)
            }
            challenge(id = 520000462, lessonId = 12029, type = ChallengeType.STORY, question = "What else does university life teach?", orderIndex = 8, passageId = 930003) {
                option(id = 1400000932, text = "Independence and responsibility", correct = true)
                option(id = 1400000933, text = "How to drive", correct = false)
                option(id = 1400000934, text = "How to cook professionally in busy kitchens", correct = false)
            }
            challenge(id = 520001000, lessonId = 12029, type = ChallengeType.SELECT, question = "Complete: 'Te llamo ___ llegue a casa.'", orderIndex = 9, heldOut = true, grammaticalFocus = "es.connectives", ruleText = "Future-time clauses use en cuanto + subjunctive. aunque means although, and porque introduces a cause.") {
                option(id = 1400002000, text = "en cuanto", correct = true)
                option(id = 1400002001, text = "aunque", correct = false, errorTag = "WRONG_FORM")
                option(id = 1400002002, text = "porque", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 520001001, lessonId = 12029, type = ChallengeType.SELECT, question = "Complete: 'No creo que ___ una solución sencilla.'", orderIndex = 10, heldOut = true, grammaticalFocus = "es.subjunctive.emotion_doubt", ruleText = "Negated belief (no creo que) triggers the subjunctive: exista. existe is indicative, existir is the infinitive, and existas is tú.") {
                option(id = 1400002004, text = "exista", correct = true)
                option(id = 1400002005, text = "existe", correct = false, errorTag = "WRONG_FORM")
                option(id = 1400002006, text = "existir", correct = false, errorTag = "WRONG_FORM")
                option(id = 1400002007, text = "existas", correct = false, errorTag = "WRONG_PERSON")
            }
            passage(id = 930001, title = "Trabajar desde casa", body = "En los últimos años, muchas personas han cambiado su forma de trabajar. Antes, la mayoría iba cada día a una oficina y pasaba mucho tiempo en el transporte. Ahora, algunos profesionales pueden trabajar desde casa varios días por semana. Esta opción ofrece ventajas claras: se ahorra tiempo, se reduce el ruido y es más fácil concentrarse en las tareas importantes. Sin embargo, también tiene inconvenientes. Algunas personas se sienten solas, mezclan el tiempo de trabajo con el descanso y echan de menos las conversaciones con sus compañeros. Para evitar estos problemas, conviene crear un espacio tranquilo, seguir un horario fijo y salir a pasear entre las tareas. Las empresas, por su parte, deben acordar objetivos claros y reunirse con frecuencia para mantener el contacto. En resumen, trabajar desde casa puede funcionar muy bien cuando hay disciplina, confianza y comunicación constante entre todas las personas. Muchas empresas han descubierto que la confianza aumenta cuando los equipos pueden elegir dónde concentrarse mejor. Con reuniones cortas por videollamada y mensajes claros, los compañeros siguen muy unidos aunque trabajen en ciudades distintas durante toda la semana.", orderIndex = 0, lessonId = 12029, audioSrc = "asset:///audio/es/passage_930001.ogg")
            passage(id = 930002, title = "Proteger el medio ambiente", body = "El cuidado del medio ambiente se ha convertido en una preocupación importante para muchas comunidades. El aire, el agua y los bosques necesitan protección porque las personas dependen de ellos para vivir con salud. En las ciudades, el tráfico y la industria pueden contaminar el aire, por eso cada vez hay más carriles para bicicletas y zonas verdes. En el campo, es necesario cuidar los ríos y evitar el uso excesivo de productos químicos en la agricultura. Los pequeños gestos también cuentan: reciclar la basura, ahorrar agua y energía, y comprar productos locales ayudan a reducir el daño. Además, la educación ambiental enseña a los niños a respetar la naturaleza desde pequeños. Los gobiernos deben crear normas claras, pero la responsabilidad es de todas las personas. Si cada comunidad protege su entorno hoy, las generaciones futuras podrán disfrutar de un mundo más limpio y equilibrado. Las familias también pueden participar plantando árboles, cuidando los espacios comunes y hablando con los vecinos sobre las normas del barrio. Cuando muchas personas cambian un hábito pequeño cada semana, el efecto acumulado es grande y visible en parques, calles y ríos de toda la región durante los años siguientes.", orderIndex = 1, lessonId = 12029, audioSrc = "asset:///audio/es/passage_930002.ogg")
            passage(id = 930003, title = "Aprender en la universidad", body = "Entrar en la universidad es un paso importante en la vida de muchos jóvenes. Al principio, las clases son más grandes y el ritmo de estudio es más rápido que en el instituto. Los estudiantes deben organizar su tiempo, leer mucho y participar en los debates. Sin embargo, la universidad también ofrece oportunidades para conocer personas de diferentes lugares y descubrir nuevas ideas. Algunos jóvenes trabajan a tiempo parcial para pagar sus gastos, mientras que otros reciben becas gracias a sus buenos resultados. La vida universitaria enseña independencia, pero también exige responsabilidad: entregar los trabajos a tiempo y estudiar regularmente son hábitos esenciales. Al final de la carrera, los estudiantes no solo han aprendido una profesión; también han madurado, han hecho amistades duraderas y han descubierto lo que quieren hacer en el futuro con más claridad y confianza. Los estudiantes que aprovechan la biblioteca, los seminarios y las actividades culturales suelen terminar la carrera con una visión mucho más amplia del mundo. Conocen profesores e investigadores que abren puertas profesionales inesperadas. Esta etapa exige esfuerzo constante, pero deja recuerdos, amistades y conocimientos que acompañan a cada persona durante el resto de su vida adulta.", orderIndex = 2, lessonId = 12029, audioSrc = "asset:///audio/es/passage_930003.ogg")
        },
        unit(id = 51, courseId = 1, title = "Unit 20: Spanish B2 Vocabulary II", description = "Travel, health, cities and society at B2 level", orderIndex = 19) {
            lesson(id = 12030, title = "Vocabulary: sabio - tacaño", orderIndex = 0)
            lesson(id = 12031, title = "Vocabulary: tenso - vivo", orderIndex = 1)
            lesson(id = 12032, title = "Vocabulary: además - de repente", orderIndex = 2)
            lesson(id = 12033, title = "Vocabulary: de vez en cuando - exactamente", orderIndex = 3)
            lesson(id = 12034, title = "Vocabulary: excepto - muy poco", orderIndex = 4)
            lesson(id = 12035, title = "Vocabulary: nada más - por lo menos", orderIndex = 5)
            lesson(id = 12036, title = "Vocabulary: por supuesto - sobre todo", orderIndex = 6)
            lesson(id = 12037, title = "Vocabulary: solamente - una vez", orderIndex = 7)
            lesson(id = 12038, title = "Vocabulary: ya que - delante de", orderIndex = 8)
            lesson(id = 12039, title = "Vocabulary: alrededor de - fresco", orderIndex = 9)
            lesson(id = 12040, title = "Vocabulary: vendedor - dejar", orderIndex = 10)
            lesson(id = 12041, title = "Vocabulary: rato - español", orderIndex = 11)
            lesson(id = 12042, title = "Vocabulary: aire - propuesta", orderIndex = 12)
            lesson(id = 12043, title = "Vocabulary: sentar - mostrar", orderIndex = 13)
            lesson(id = 12044, title = "Vocabulary: mudar - uniforme", orderIndex = 14)
            lesson(id = 12045, title = "Vocabulary: época - ruidoso", orderIndex = 15)
            lesson(id = 12046, title = "Vocabulary: satisfecho - esfuerzo", orderIndex = 16)
            lesson(id = 12047, title = "Vocabulary: frase - típico", orderIndex = 17)
            lesson(id = 12048, title = "Vocabulary: inolvidable - mermelada", orderIndex = 18)
            lesson(id = 12049, title = "Vocabulary: tarro - currículum", orderIndex = 19)
            lesson(id = 12050, title = "Vocabulary: candidato - simplemente", orderIndex = 20)
            lesson(id = 12051, title = "Vocabulary: urgente - tal", orderIndex = 21)
            lesson(id = 12052, title = "Vocabulary: varios - visitante", orderIndex = 22)
            lesson(id = 12053, title = "Vocabulary: voluntario - comarca", orderIndex = 23)
            lesson(id = 12054, title = "Vocabulary: dinamizar - musical", orderIndex = 24)
            lesson(id = 12055, title = "Vocabulary: enferma - profundamente", orderIndex = 25)
            lesson(id = 12056, title = "Vocabulary: quejar - arrugado", orderIndex = 26)
            lesson(id = 12057, title = "Vocabulary: cruasán - repente", orderIndex = 27)
            lesson(id = 12058, title = "Vocabulary: tostar - empinado", orderIndex = 28)
            lesson(id = 12059, title = "Reading: Viajar con poco dinero", orderIndex = 29)
            challenge(id = 520000463, lessonId = 12030, type = ChallengeType.INTRO, question = "wise", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("sabio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sabio")) {
                option(id = 1400000935, text = "sabio", correct = true, audioSrc = "asset:///audio/es/vocab_sabio.ogg")
            }
            challenge(id = 520000464, lessonId = 12030, type = ChallengeType.INTRO, question = "tasty", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("sabroso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sabroso")) {
                option(id = 1400000936, text = "sabroso", correct = true, audioSrc = "asset:///audio/es/vocab_sabroso.ogg")
            }
            challenge(id = 520000465, lessonId = 12030, type = ChallengeType.INTRO, question = "secret", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("secreto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("secreto")) {
                option(id = 1400000937, text = "secreto", correct = true, audioSrc = "asset:///audio/es/vocab_secreto.ogg")
            }
            challenge(id = 520000466, lessonId = 12030, type = ChallengeType.INTRO, question = "simple", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("sencillo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sencillo")) {
                option(id = 1400000938, text = "sencillo", correct = true, audioSrc = "asset:///audio/es/vocab_sencillo.ogg")
            }
            challenge(id = 520000467, lessonId = 12030, type = ChallengeType.INTRO, question = "sincere", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("sincero"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sincero")) {
                option(id = 1400000939, text = "sincero", correct = true, audioSrc = "asset:///audio/es/vocab_sincero.ogg")
            }
            challenge(id = 520000468, lessonId = 12030, type = ChallengeType.INTRO, question = "lonely", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("solitario"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("solitario")) {
                option(id = 1400000940, text = "solitario", correct = true, audioSrc = "asset:///audio/es/vocab_solitario.ogg")
            }
            challenge(id = 520000469, lessonId = 12030, type = ChallengeType.INTRO, question = "subtle", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("sutil"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sutil")) {
                option(id = 1400000941, text = "sutil", correct = true, audioSrc = "asset:///audio/es/vocab_sutil.ogg")
            }
            challenge(id = 520000470, lessonId = 12030, type = ChallengeType.INTRO, question = "stingy", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tacaño"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tacaño")) {
                option(id = 1400000942, text = "tacaño", correct = true, audioSrc = "asset:///audio/es/vocab_tacanno.ogg")
            }
            challenge(id = 520000471, lessonId = 12030, type = ChallengeType.SELECT, question = "Which word means 'wise'?", orderIndex = 8) {
                option(id = 1400000943, text = "sabio", correct = true, audioSrc = "asset:///audio/es/vocab_sabio.ogg")
                option(id = 1400000944, text = "sabroso", correct = false, audioSrc = "asset:///audio/es/vocab_sabroso.ogg")
                option(id = 1400000945, text = "secreto", correct = false, audioSrc = "asset:///audio/es/vocab_secreto.ogg")
            }
            challenge(id = 520000472, lessonId = 12030, type = ChallengeType.SELECT, question = "Which word means 'tasty'?", orderIndex = 9) {
                option(id = 1400000946, text = "secreto", correct = false, audioSrc = "asset:///audio/es/vocab_secreto.ogg")
                option(id = 1400000947, text = "sabroso", correct = true, audioSrc = "asset:///audio/es/vocab_sabroso.ogg")
                option(id = 1400000948, text = "sencillo", correct = false, audioSrc = "asset:///audio/es/vocab_sencillo.ogg")
            }
            challenge(id = 520000473, lessonId = 12030, type = ChallengeType.SELECT, question = "Which word means 'secret'?", orderIndex = 10) {
                option(id = 1400000949, text = "sencillo", correct = false, audioSrc = "asset:///audio/es/vocab_sencillo.ogg")
                option(id = 1400000950, text = "sincero", correct = false, audioSrc = "asset:///audio/es/vocab_sincero.ogg")
                option(id = 1400000951, text = "secreto", correct = true, audioSrc = "asset:///audio/es/vocab_secreto.ogg")
            }
            challenge(id = 520000474, lessonId = 12030, type = ChallengeType.SELECT, question = "Which word means 'simple'?", orderIndex = 11) {
                option(id = 1400000952, text = "sencillo", correct = true, audioSrc = "asset:///audio/es/vocab_sencillo.ogg")
                option(id = 1400000953, text = "sincero", correct = false, audioSrc = "asset:///audio/es/vocab_sincero.ogg")
                option(id = 1400000954, text = "solitario", correct = false, audioSrc = "asset:///audio/es/vocab_solitario.ogg")
            }
            challenge(id = 520000475, lessonId = 12030, type = ChallengeType.SELECT, question = "Which word means 'sincere'?", orderIndex = 12) {
                option(id = 1400000955, text = "solitario", correct = false, audioSrc = "asset:///audio/es/vocab_solitario.ogg")
                option(id = 1400000956, text = "sincero", correct = true, audioSrc = "asset:///audio/es/vocab_sincero.ogg")
                option(id = 1400000957, text = "sutil", correct = false, audioSrc = "asset:///audio/es/vocab_sutil.ogg")
            }
            challenge(id = 520000476, lessonId = 12030, type = ChallengeType.SELECT, question = "Which word means 'lonely'?", orderIndex = 13) {
                option(id = 1400000958, text = "sutil", correct = false, audioSrc = "asset:///audio/es/vocab_sutil.ogg")
                option(id = 1400000959, text = "tacaño", correct = false, audioSrc = "asset:///audio/es/vocab_tacanno.ogg")
                option(id = 1400000960, text = "solitario", correct = true, audioSrc = "asset:///audio/es/vocab_solitario.ogg")
            }
            challenge(id = 520000477, lessonId = 12030, type = ChallengeType.SELECT, question = "Which word means 'subtle'?", orderIndex = 14) {
                option(id = 1400000961, text = "sutil", correct = true, audioSrc = "asset:///audio/es/vocab_sutil.ogg")
                option(id = 1400000962, text = "sabio", correct = false, audioSrc = "asset:///audio/es/vocab_sabio.ogg")
                option(id = 1400000963, text = "tacaño", correct = false, audioSrc = "asset:///audio/es/vocab_tacanno.ogg")
            }
            challenge(id = 520000478, lessonId = 12030, type = ChallengeType.SELECT, question = "Which word means 'stingy'?", orderIndex = 15) {
                option(id = 1400000964, text = "sabio", correct = false, audioSrc = "asset:///audio/es/vocab_sabio.ogg")
                option(id = 1400000965, text = "tacaño", correct = true, audioSrc = "asset:///audio/es/vocab_tacanno.ogg")
                option(id = 1400000966, text = "sabroso", correct = false, audioSrc = "asset:///audio/es/vocab_sabroso.ogg")
            }
            challenge(id = 520000479, lessonId = 12031, type = ChallengeType.INTRO, question = "tense", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("tenso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tenso")) {
                option(id = 1400000967, text = "tenso", correct = true, audioSrc = "asset:///audio/es/vocab_tenso.ogg")
            }
            challenge(id = 520000480, lessonId = 12031, type = ChallengeType.INTRO, question = "terrible", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("terrible"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("terrible")) {
                option(id = 1400000968, text = "terrible", correct = true, audioSrc = "asset:///audio/es/vocab_terrible.ogg")
            }
            challenge(id = 520000481, lessonId = 12031, type = ChallengeType.INTRO, question = "shy", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("tímido"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tímido")) {
                option(id = 1400000969, text = "tímido", correct = true, audioSrc = "asset:///audio/es/vocab_tiimido.ogg")
            }
            challenge(id = 520000482, lessonId = 12031, type = ChallengeType.INTRO, question = "silly", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("tonto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tonto")) {
                option(id = 1400000970, text = "tonto", correct = true, audioSrc = "asset:///audio/es/vocab_tonto.ogg")
            }
            challenge(id = 520000483, lessonId = 12031, type = ChallengeType.INTRO, question = "brave", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("valiente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("valiente")) {
                option(id = 1400000971, text = "valiente", correct = true, audioSrc = "asset:///audio/es/vocab_valiente.ogg")
            }
            challenge(id = 520000484, lessonId = 12031, type = ChallengeType.INTRO, question = "vigorous", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("vigoroso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vigoroso")) {
                option(id = 1400000972, text = "vigoroso", correct = true, audioSrc = "asset:///audio/es/vocab_vigoroso.ogg")
            }
            challenge(id = 520000485, lessonId = 12031, type = ChallengeType.INTRO, question = "visible", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("visible"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("visible")) {
                option(id = 1400000973, text = "visible", correct = true, audioSrc = "asset:///audio/es/vocab_visible.ogg")
            }
            challenge(id = 520000486, lessonId = 12031, type = ChallengeType.INTRO, question = "alive", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("vivo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vivo")) {
                option(id = 1400000974, text = "vivo", correct = true, audioSrc = "asset:///audio/es/legacy_95700_vivo.ogg")
            }
            challenge(id = 520000487, lessonId = 12031, type = ChallengeType.SELECT, question = "Which word means 'tense'?", orderIndex = 8) {
                option(id = 1400000975, text = "tenso", correct = true, audioSrc = "asset:///audio/es/vocab_tenso.ogg")
                option(id = 1400000976, text = "terrible", correct = false, audioSrc = "asset:///audio/es/vocab_terrible.ogg")
                option(id = 1400000977, text = "tímido", correct = false, audioSrc = "asset:///audio/es/vocab_tiimido.ogg")
            }
            challenge(id = 520000488, lessonId = 12031, type = ChallengeType.SELECT, question = "Which adjective describes something extremely bad, awful, or frightening?", orderIndex = 9) {
                option(id = 1400000978, text = "tonto", correct = false, audioSrc = "asset:///audio/es/vocab_tonto.ogg")
                option(id = 1400000979, text = "terrible", correct = true, audioSrc = "asset:///audio/es/vocab_terrible.ogg")
                option(id = 1400000980, text = "tímido", correct = false, audioSrc = "asset:///audio/es/vocab_tiimido.ogg")
            }
            challenge(id = 520000489, lessonId = 12031, type = ChallengeType.SELECT, question = "Which word means 'shy'?", orderIndex = 10) {
                option(id = 1400000981, text = "tonto", correct = false, audioSrc = "asset:///audio/es/vocab_tonto.ogg")
                option(id = 1400000982, text = "valiente", correct = false, audioSrc = "asset:///audio/es/vocab_valiente.ogg")
                option(id = 1400000983, text = "tímido", correct = true, audioSrc = "asset:///audio/es/vocab_tiimido.ogg")
            }
            challenge(id = 520000490, lessonId = 12031, type = ChallengeType.SELECT, question = "Which word means 'silly'?", orderIndex = 11) {
                option(id = 1400000984, text = "tonto", correct = true, audioSrc = "asset:///audio/es/vocab_tonto.ogg")
                option(id = 1400000985, text = "valiente", correct = false, audioSrc = "asset:///audio/es/vocab_valiente.ogg")
                option(id = 1400000986, text = "vigoroso", correct = false, audioSrc = "asset:///audio/es/vocab_vigoroso.ogg")
            }
            challenge(id = 520000491, lessonId = 12031, type = ChallengeType.SELECT, question = "Which word means 'brave'?", orderIndex = 12) {
                option(id = 1400000987, text = "vigoroso", correct = false, audioSrc = "asset:///audio/es/vocab_vigoroso.ogg")
                option(id = 1400000988, text = "valiente", correct = true, audioSrc = "asset:///audio/es/vocab_valiente.ogg")
                option(id = 1400000989, text = "visible", correct = false, audioSrc = "asset:///audio/es/vocab_visible.ogg")
            }
            challenge(id = 520000492, lessonId = 12031, type = ChallengeType.SELECT, question = "Which word means 'vigorous'?", orderIndex = 13) {
                option(id = 1400000990, text = "visible", correct = false, audioSrc = "asset:///audio/es/vocab_visible.ogg")
                option(id = 1400000991, text = "vivo", correct = false, audioSrc = "asset:///audio/es/legacy_95700_vivo.ogg")
                option(id = 1400000992, text = "vigoroso", correct = true, audioSrc = "asset:///audio/es/vocab_vigoroso.ogg")
            }
            challenge(id = 520000493, lessonId = 12031, type = ChallengeType.SELECT, question = "Which adjective describes something that can be seen with the eye?", orderIndex = 14) {
                option(id = 1400000993, text = "visible", correct = true, audioSrc = "asset:///audio/es/vocab_visible.ogg")
                option(id = 1400000994, text = "tenso", correct = false, audioSrc = "asset:///audio/es/vocab_tenso.ogg")
                option(id = 1400000995, text = "vivo", correct = false, audioSrc = "asset:///audio/es/legacy_95700_vivo.ogg")
            }
            challenge(id = 520000494, lessonId = 12031, type = ChallengeType.SELECT, question = "Which word means 'alive'?", orderIndex = 15) {
                option(id = 1400000996, text = "tenso", correct = false, audioSrc = "asset:///audio/es/vocab_tenso.ogg")
                option(id = 1400000997, text = "vivo", correct = true, audioSrc = "asset:///audio/es/legacy_95700_vivo.ogg")
                option(id = 1400000998, text = "terrible", correct = false, audioSrc = "asset:///audio/es/vocab_terrible.ogg")
            }
            challenge(id = 520000495, lessonId = 12032, type = ChallengeType.INTRO, question = "besides", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("además"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("además")) {
                option(id = 1400000999, text = "además", correct = true, audioSrc = "asset:///audio/es/vocab_ademaas.ogg")
            }
            challenge(id = 520000496, lessonId = 12032, type = ChallengeType.INTRO, question = "on purpose", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("adrede"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("adrede")) {
                option(id = 1400001000, text = "adrede", correct = true, audioSrc = "asset:///audio/es/vocab_adrede.ogg")
            }
            challenge(id = 520000497, lessonId = 12032, type = ChallengeType.INTRO, question = "hardly", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("apenas"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("apenas")) {
                option(id = 1400001001, text = "apenas", correct = true, audioSrc = "asset:///audio/es/vocab_apenas.ogg")
            }
            challenge(id = 520000498, lessonId = 12032, type = ChallengeType.INTRO, question = "so", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("así que"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("así que")) {
                option(id = 1400001002, text = "así que", correct = true, audioSrc = "asset:///audio/es/vocab_asii_que.ogg")
            }
            challenge(id = 520000499, lessonId = 12032, type = ChallengeType.INTRO, question = "although", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("aunque"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aunque")) {
                option(id = 1400001003, text = "aunque", correct = true, audioSrc = "asset:///audio/es/vocab_aunque.ogg")
            }
            challenge(id = 520000500, lessonId = 12032, type = ChallengeType.INTRO, question = "almost always", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("casi siempre"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("casi siempre")) {
                option(id = 1400001004, text = "casi siempre", correct = true, audioSrc = "asset:///audio/es/vocab_casi_siempre.ogg")
            }
            challenge(id = 520000501, lessonId = 12032, type = ChallengeType.INTRO, question = "of course", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("claro que sí"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("claro que sí")) {
                option(id = 1400001005, text = "claro que sí", correct = true, audioSrc = "asset:///audio/es/vocab_claro_que_sii.ogg")
            }
            challenge(id = 520000502, lessonId = 12032, type = ChallengeType.INTRO, question = "suddenly", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("de repente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("de repente")) {
                option(id = 1400001006, text = "de repente", correct = true, audioSrc = "asset:///audio/es/vocab_de_repente.ogg")
            }
            challenge(id = 520000503, lessonId = 12032, type = ChallengeType.SELECT, question = "Which word means 'besides'?", orderIndex = 8) {
                option(id = 1400001007, text = "además", correct = true, audioSrc = "asset:///audio/es/vocab_ademaas.ogg")
                option(id = 1400001008, text = "adrede", correct = false, audioSrc = "asset:///audio/es/vocab_adrede.ogg")
                option(id = 1400001009, text = "apenas", correct = false, audioSrc = "asset:///audio/es/vocab_apenas.ogg")
            }
            challenge(id = 520000504, lessonId = 12032, type = ChallengeType.SELECT, question = "Which word means 'on purpose'?", orderIndex = 9) {
                option(id = 1400001010, text = "apenas", correct = false, audioSrc = "asset:///audio/es/vocab_apenas.ogg")
                option(id = 1400001011, text = "adrede", correct = true, audioSrc = "asset:///audio/es/vocab_adrede.ogg")
                option(id = 1400001012, text = "así que", correct = false, audioSrc = "asset:///audio/es/vocab_asii_que.ogg")
            }
            challenge(id = 520000505, lessonId = 12032, type = ChallengeType.SELECT, question = "Which word means 'hardly'?", orderIndex = 10) {
                option(id = 1400001013, text = "así que", correct = false, audioSrc = "asset:///audio/es/vocab_asii_que.ogg")
                option(id = 1400001014, text = "aunque", correct = false, audioSrc = "asset:///audio/es/vocab_aunque.ogg")
                option(id = 1400001015, text = "apenas", correct = true, audioSrc = "asset:///audio/es/vocab_apenas.ogg")
            }
            challenge(id = 520000506, lessonId = 12032, type = ChallengeType.SELECT, question = "Which word means 'so'?", orderIndex = 11) {
                option(id = 1400001016, text = "así que", correct = true, audioSrc = "asset:///audio/es/vocab_asii_que.ogg")
                option(id = 1400001017, text = "aunque", correct = false, audioSrc = "asset:///audio/es/vocab_aunque.ogg")
                option(id = 1400001018, text = "casi siempre", correct = false, audioSrc = "asset:///audio/es/vocab_casi_siempre.ogg")
            }
            challenge(id = 520000507, lessonId = 12032, type = ChallengeType.SELECT, question = "Which word means 'although'?", orderIndex = 12) {
                option(id = 1400001019, text = "casi siempre", correct = false, audioSrc = "asset:///audio/es/vocab_casi_siempre.ogg")
                option(id = 1400001020, text = "aunque", correct = true, audioSrc = "asset:///audio/es/vocab_aunque.ogg")
                option(id = 1400001021, text = "claro que sí", correct = false, audioSrc = "asset:///audio/es/vocab_claro_que_sii.ogg")
            }
            challenge(id = 520000508, lessonId = 12032, type = ChallengeType.SELECT, question = "Which word means 'almost always'?", orderIndex = 13) {
                option(id = 1400001022, text = "claro que sí", correct = false, audioSrc = "asset:///audio/es/vocab_claro_que_sii.ogg")
                option(id = 1400001023, text = "de repente", correct = false, audioSrc = "asset:///audio/es/vocab_de_repente.ogg")
                option(id = 1400001024, text = "casi siempre", correct = true, audioSrc = "asset:///audio/es/vocab_casi_siempre.ogg")
            }
            challenge(id = 520000509, lessonId = 12032, type = ChallengeType.SELECT, question = "Which word means 'of course'?", orderIndex = 14) {
                option(id = 1400001025, text = "claro que sí", correct = true, audioSrc = "asset:///audio/es/vocab_claro_que_sii.ogg")
                option(id = 1400001026, text = "además", correct = false, audioSrc = "asset:///audio/es/vocab_ademaas.ogg")
                option(id = 1400001027, text = "de repente", correct = false, audioSrc = "asset:///audio/es/vocab_de_repente.ogg")
            }
            challenge(id = 520000510, lessonId = 12032, type = ChallengeType.SELECT, question = "Which word means 'suddenly'?", orderIndex = 15) {
                option(id = 1400001028, text = "además", correct = false, audioSrc = "asset:///audio/es/vocab_ademaas.ogg")
                option(id = 1400001029, text = "de repente", correct = true, audioSrc = "asset:///audio/es/vocab_de_repente.ogg")
                option(id = 1400001030, text = "adrede", correct = false, audioSrc = "asset:///audio/es/vocab_adrede.ogg")
            }
            challenge(id = 520000511, lessonId = 12033, type = ChallengeType.INTRO, question = "from time to time", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("de vez en cuando"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("de vez en cuando")) {
                option(id = 1400001031, text = "de vez en cuando", correct = true, audioSrc = "asset:///audio/es/vocab_de_vez_en_cuando.ogg")
            }
            challenge(id = 520000512, lessonId = 12033, type = ChallengeType.INTRO, question = "definitely", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("definitivamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("definitivamente")) {
                option(id = 1400001032, text = "definitivamente", correct = true, audioSrc = "asset:///audio/es/vocab_definitivamente.ogg")
            }
            challenge(id = 520000513, lessonId = 12033, type = ChallengeType.INTRO, question = "inside", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("dentro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("dentro")) {
                option(id = 1400001033, text = "dentro", correct = true, audioSrc = "asset:///audio/es/vocab_dentro.ogg")
            }
            challenge(id = 520000514, lessonId = 12033, type = ChallengeType.INTRO, question = "of course", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("desde luego"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("desde luego")) {
                option(id = 1400001034, text = "desde luego", correct = true, audioSrc = "asset:///audio/es/vocab_desde_luego.ogg")
            }
            challenge(id = 520000515, lessonId = 12033, type = ChallengeType.INTRO, question = "after all", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("después de todo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("después de todo")) {
                option(id = 1400001035, text = "después de todo", correct = true, audioSrc = "asset:///audio/es/vocab_despuees_de_todo.ogg")
            }
            challenge(id = 520000516, lessonId = 12033, type = ChallengeType.INTRO, question = "actually", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("en realidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("en realidad")) {
                option(id = 1400001036, text = "en realidad", correct = true, audioSrc = "asset:///audio/es/vocab_en_realidad.ogg")
            }
            challenge(id = 520000517, lessonId = 12033, type = ChallengeType.INTRO, question = "especially", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("especialmente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("especialmente")) {
                option(id = 1400001037, text = "especialmente", correct = true, audioSrc = "asset:///audio/es/vocab_especialmente.ogg")
            }
            challenge(id = 520000518, lessonId = 12033, type = ChallengeType.INTRO, question = "exactly", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("exactamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("exactamente")) {
                option(id = 1400001038, text = "exactamente", correct = true, audioSrc = "asset:///audio/es/vocab_exactamente.ogg")
            }
            challenge(id = 520000519, lessonId = 12033, type = ChallengeType.SELECT, question = "Which word means 'from time to time'?", orderIndex = 8) {
                option(id = 1400001039, text = "de vez en cuando", correct = true, audioSrc = "asset:///audio/es/vocab_de_vez_en_cuando.ogg")
                option(id = 1400001040, text = "definitivamente", correct = false, audioSrc = "asset:///audio/es/vocab_definitivamente.ogg")
                option(id = 1400001041, text = "dentro", correct = false, audioSrc = "asset:///audio/es/vocab_dentro.ogg")
            }
            challenge(id = 520000520, lessonId = 12033, type = ChallengeType.SELECT, question = "Which word means 'definitely'?", orderIndex = 9) {
                option(id = 1400001042, text = "dentro", correct = false, audioSrc = "asset:///audio/es/vocab_dentro.ogg")
                option(id = 1400001043, text = "definitivamente", correct = true, audioSrc = "asset:///audio/es/vocab_definitivamente.ogg")
                option(id = 1400001044, text = "desde luego", correct = false, audioSrc = "asset:///audio/es/vocab_desde_luego.ogg")
            }
            challenge(id = 520000521, lessonId = 12033, type = ChallengeType.SELECT, question = "Which word means 'inside'?", orderIndex = 10) {
                option(id = 1400001045, text = "desde luego", correct = false, audioSrc = "asset:///audio/es/vocab_desde_luego.ogg")
                option(id = 1400001046, text = "después de todo", correct = false, audioSrc = "asset:///audio/es/vocab_despuees_de_todo.ogg")
                option(id = 1400001047, text = "dentro", correct = true, audioSrc = "asset:///audio/es/vocab_dentro.ogg")
            }
            challenge(id = 520000522, lessonId = 12033, type = ChallengeType.SELECT, question = "Which word means 'of course'?", orderIndex = 11) {
                option(id = 1400001048, text = "desde luego", correct = true, audioSrc = "asset:///audio/es/vocab_desde_luego.ogg")
                option(id = 1400001049, text = "después de todo", correct = false, audioSrc = "asset:///audio/es/vocab_despuees_de_todo.ogg")
                option(id = 1400001050, text = "en realidad", correct = false, audioSrc = "asset:///audio/es/vocab_en_realidad.ogg")
            }
            challenge(id = 520000523, lessonId = 12033, type = ChallengeType.SELECT, question = "Which word means 'after all'?", orderIndex = 12) {
                option(id = 1400001051, text = "en realidad", correct = false, audioSrc = "asset:///audio/es/vocab_en_realidad.ogg")
                option(id = 1400001052, text = "después de todo", correct = true, audioSrc = "asset:///audio/es/vocab_despuees_de_todo.ogg")
                option(id = 1400001053, text = "especialmente", correct = false, audioSrc = "asset:///audio/es/vocab_especialmente.ogg")
            }
            challenge(id = 520000524, lessonId = 12033, type = ChallengeType.SELECT, question = "Which word means 'actually'?", orderIndex = 13) {
                option(id = 1400001054, text = "especialmente", correct = false, audioSrc = "asset:///audio/es/vocab_especialmente.ogg")
                option(id = 1400001055, text = "exactamente", correct = false, audioSrc = "asset:///audio/es/vocab_exactamente.ogg")
                option(id = 1400001056, text = "en realidad", correct = true, audioSrc = "asset:///audio/es/vocab_en_realidad.ogg")
            }
            challenge(id = 520000525, lessonId = 12033, type = ChallengeType.SELECT, question = "Which word means 'especially'?", orderIndex = 14) {
                option(id = 1400001057, text = "especialmente", correct = true, audioSrc = "asset:///audio/es/vocab_especialmente.ogg")
                option(id = 1400001058, text = "de vez en cuando", correct = false, audioSrc = "asset:///audio/es/vocab_de_vez_en_cuando.ogg")
                option(id = 1400001059, text = "exactamente", correct = false, audioSrc = "asset:///audio/es/vocab_exactamente.ogg")
            }
            challenge(id = 520000526, lessonId = 12033, type = ChallengeType.SELECT, question = "Which word means 'exactly'?", orderIndex = 15) {
                option(id = 1400001060, text = "de vez en cuando", correct = false, audioSrc = "asset:///audio/es/vocab_de_vez_en_cuando.ogg")
                option(id = 1400001061, text = "exactamente", correct = true, audioSrc = "asset:///audio/es/vocab_exactamente.ogg")
                option(id = 1400001062, text = "definitivamente", correct = false, audioSrc = "asset:///audio/es/vocab_definitivamente.ogg")
            }
            challenge(id = 520000527, lessonId = 12034, type = ChallengeType.INTRO, question = "except", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("excepto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("excepto")) {
                option(id = 1400001063, text = "excepto", correct = true, audioSrc = "asset:///audio/es/vocab_excepto.ogg")
            }
            challenge(id = 520000528, lessonId = 12034, type = ChallengeType.INTRO, question = "outside", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("fuera"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fuera")) {
                option(id = 1400001064, text = "fuera", correct = true, audioSrc = "asset:///audio/es/vocab_fuera.ogg")
            }
            challenge(id = 520000529, lessonId = 12034, type = ChallengeType.INTRO, question = "generally", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("generalmente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("generalmente")) {
                option(id = 1400001065, text = "generalmente", correct = true, audioSrc = "asset:///audio/es/vocab_generalmente.ogg")
            }
            challenge(id = 520000530, lessonId = 12034, type = ChallengeType.INTRO, question = "thanks to", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("gracias a"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gracias a")) {
                option(id = 1400001066, text = "gracias a", correct = true, audioSrc = "asset:///audio/es/vocab_gracias_a.ogg")
            }
            challenge(id = 520000531, lessonId = 12034, type = ChallengeType.INTRO, question = "even", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("incluso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("incluso")) {
                option(id = 1400001067, text = "incluso", correct = true, audioSrc = "asset:///audio/es/vocab_incluso.ogg")
            }
            challenge(id = 520000532, lessonId = 12034, type = ChallengeType.INTRO, question = "while", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("mientras"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mientras")) {
                option(id = 1400001068, text = "mientras", correct = true, audioSrc = "asset:///audio/es/vocab_mientras.ogg")
            }
            challenge(id = 520000533, lessonId = 12034, type = ChallengeType.INTRO, question = "meanwhile", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("mientras tanto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mientras tanto")) {
                option(id = 1400001069, text = "mientras tanto", correct = true, audioSrc = "asset:///audio/es/vocab_mientras_tanto.ogg")
            }
            challenge(id = 520000534, lessonId = 12034, type = ChallengeType.INTRO, question = "very little", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("muy poco"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("muy poco")) {
                option(id = 1400001070, text = "muy poco", correct = true, audioSrc = "asset:///audio/es/vocab_muy_poco.ogg")
            }
            challenge(id = 520000535, lessonId = 12034, type = ChallengeType.SELECT, question = "Which word means 'except'?", orderIndex = 8) {
                option(id = 1400001071, text = "excepto", correct = true, audioSrc = "asset:///audio/es/vocab_excepto.ogg")
                option(id = 1400001072, text = "fuera", correct = false, audioSrc = "asset:///audio/es/vocab_fuera.ogg")
                option(id = 1400001073, text = "generalmente", correct = false, audioSrc = "asset:///audio/es/vocab_generalmente.ogg")
            }
            challenge(id = 520000536, lessonId = 12034, type = ChallengeType.SELECT, question = "Which word means 'outside'?", orderIndex = 9) {
                option(id = 1400001074, text = "generalmente", correct = false, audioSrc = "asset:///audio/es/vocab_generalmente.ogg")
                option(id = 1400001075, text = "fuera", correct = true, audioSrc = "asset:///audio/es/vocab_fuera.ogg")
                option(id = 1400001076, text = "gracias a", correct = false, audioSrc = "asset:///audio/es/vocab_gracias_a.ogg")
            }
            challenge(id = 520000537, lessonId = 12034, type = ChallengeType.SELECT, question = "Which word means 'generally'?", orderIndex = 10) {
                option(id = 1400001077, text = "gracias a", correct = false, audioSrc = "asset:///audio/es/vocab_gracias_a.ogg")
                option(id = 1400001078, text = "incluso", correct = false, audioSrc = "asset:///audio/es/vocab_incluso.ogg")
                option(id = 1400001079, text = "generalmente", correct = true, audioSrc = "asset:///audio/es/vocab_generalmente.ogg")
            }
            challenge(id = 520000538, lessonId = 12034, type = ChallengeType.SELECT, question = "Which word means 'thanks to'?", orderIndex = 11) {
                option(id = 1400001080, text = "gracias a", correct = true, audioSrc = "asset:///audio/es/vocab_gracias_a.ogg")
                option(id = 1400001081, text = "incluso", correct = false, audioSrc = "asset:///audio/es/vocab_incluso.ogg")
                option(id = 1400001082, text = "mientras", correct = false, audioSrc = "asset:///audio/es/vocab_mientras.ogg")
            }
            challenge(id = 520000539, lessonId = 12034, type = ChallengeType.SELECT, question = "Which word means 'even'?", orderIndex = 12) {
                option(id = 1400001083, text = "mientras", correct = false, audioSrc = "asset:///audio/es/vocab_mientras.ogg")
                option(id = 1400001084, text = "incluso", correct = true, audioSrc = "asset:///audio/es/vocab_incluso.ogg")
                option(id = 1400001085, text = "mientras tanto", correct = false, audioSrc = "asset:///audio/es/vocab_mientras_tanto.ogg")
            }
            challenge(id = 520000540, lessonId = 12034, type = ChallengeType.SELECT, question = "Which word means 'while'?", orderIndex = 13) {
                option(id = 1400001086, text = "mientras tanto", correct = false, audioSrc = "asset:///audio/es/vocab_mientras_tanto.ogg")
                option(id = 1400001087, text = "muy poco", correct = false, audioSrc = "asset:///audio/es/vocab_muy_poco.ogg")
                option(id = 1400001088, text = "mientras", correct = true, audioSrc = "asset:///audio/es/vocab_mientras.ogg")
            }
            challenge(id = 520000541, lessonId = 12034, type = ChallengeType.SELECT, question = "Which word means 'meanwhile'?", orderIndex = 14) {
                option(id = 1400001089, text = "mientras tanto", correct = true, audioSrc = "asset:///audio/es/vocab_mientras_tanto.ogg")
                option(id = 1400001090, text = "excepto", correct = false, audioSrc = "asset:///audio/es/vocab_excepto.ogg")
                option(id = 1400001091, text = "muy poco", correct = false, audioSrc = "asset:///audio/es/vocab_muy_poco.ogg")
            }
            challenge(id = 520000542, lessonId = 12034, type = ChallengeType.SELECT, question = "Which word means 'very little'?", orderIndex = 15) {
                option(id = 1400001092, text = "excepto", correct = false, audioSrc = "asset:///audio/es/vocab_excepto.ogg")
                option(id = 1400001093, text = "muy poco", correct = true, audioSrc = "asset:///audio/es/vocab_muy_poco.ogg")
                option(id = 1400001094, text = "fuera", correct = false, audioSrc = "asset:///audio/es/vocab_fuera.ogg")
            }
            challenge(id = 520000543, lessonId = 12035, type = ChallengeType.INTRO, question = "nothing else", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("nada más"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("nada más")) {
                option(id = 1400001095, text = "nada más", correct = true, audioSrc = "asset:///audio/es/vocab_nada_maas.ogg")
            }
            challenge(id = 520000544, lessonId = 12035, type = ChallengeType.INTRO, question = "never again", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("nunca más"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("nunca más")) {
                option(id = 1400001096, text = "nunca más", correct = true, audioSrc = "asset:///audio/es/vocab_nunca_maas.ogg")
            }
            challenge(id = 520000545, lessonId = 12035, type = ChallengeType.INTRO, question = "forever", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("para siempre"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("para siempre")) {
                option(id = 1400001097, text = "para siempre", correct = true, audioSrc = "asset:///audio/es/vocab_para_siempre.ogg")
            }
            challenge(id = 520000546, lessonId = 12035, type = ChallengeType.INTRO, question = "by the way", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("por cierto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("por cierto")) {
                option(id = 1400001098, text = "por cierto", correct = true, audioSrc = "asset:///audio/es/vocab_por_cierto.ogg")
            }
            challenge(id = 520000547, lessonId = 12035, type = ChallengeType.INTRO, question = "for example", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("por ejemplo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("por ejemplo")) {
                option(id = 1400001099, text = "por ejemplo", correct = true, audioSrc = "asset:///audio/es/vocab_por_ejemplo.ogg")
            }
            challenge(id = 520000548, lessonId = 12035, type = ChallengeType.INTRO, question = "that's why", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("por eso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("por eso")) {
                option(id = 1400001100, text = "por eso", correct = true, audioSrc = "asset:///audio/es/vocab_por_eso.ogg")
            }
            challenge(id = 520000549, lessonId = 12035, type = ChallengeType.INTRO, question = "finally", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("por fin"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("por fin")) {
                option(id = 1400001101, text = "por fin", correct = true, audioSrc = "asset:///audio/es/vocab_por_fin.ogg")
            }
            challenge(id = 520000550, lessonId = 12035, type = ChallengeType.INTRO, question = "at least", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("por lo menos"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("por lo menos")) {
                option(id = 1400001102, text = "por lo menos", correct = true, audioSrc = "asset:///audio/es/vocab_por_lo_menos.ogg")
            }
            challenge(id = 520000551, lessonId = 12035, type = ChallengeType.SELECT, question = "Which word means 'nothing else'?", orderIndex = 8) {
                option(id = 1400001103, text = "nada más", correct = true, audioSrc = "asset:///audio/es/vocab_nada_maas.ogg")
                option(id = 1400001104, text = "nunca más", correct = false, audioSrc = "asset:///audio/es/vocab_nunca_maas.ogg")
                option(id = 1400001105, text = "para siempre", correct = false, audioSrc = "asset:///audio/es/vocab_para_siempre.ogg")
            }
            challenge(id = 520000552, lessonId = 12035, type = ChallengeType.SELECT, question = "Which word means 'never again'?", orderIndex = 9) {
                option(id = 1400001106, text = "para siempre", correct = false, audioSrc = "asset:///audio/es/vocab_para_siempre.ogg")
                option(id = 1400001107, text = "nunca más", correct = true, audioSrc = "asset:///audio/es/vocab_nunca_maas.ogg")
                option(id = 1400001108, text = "por cierto", correct = false, audioSrc = "asset:///audio/es/vocab_por_cierto.ogg")
            }
            challenge(id = 520000553, lessonId = 12035, type = ChallengeType.SELECT, question = "Which word means 'forever'?", orderIndex = 10) {
                option(id = 1400001109, text = "por cierto", correct = false, audioSrc = "asset:///audio/es/vocab_por_cierto.ogg")
                option(id = 1400001110, text = "por ejemplo", correct = false, audioSrc = "asset:///audio/es/vocab_por_ejemplo.ogg")
                option(id = 1400001111, text = "para siempre", correct = true, audioSrc = "asset:///audio/es/vocab_para_siempre.ogg")
            }
            challenge(id = 520000554, lessonId = 12035, type = ChallengeType.SELECT, question = "Which word means 'by the way'?", orderIndex = 11) {
                option(id = 1400001112, text = "por cierto", correct = true, audioSrc = "asset:///audio/es/vocab_por_cierto.ogg")
                option(id = 1400001113, text = "por ejemplo", correct = false, audioSrc = "asset:///audio/es/vocab_por_ejemplo.ogg")
                option(id = 1400001114, text = "por eso", correct = false, audioSrc = "asset:///audio/es/vocab_por_eso.ogg")
            }
            challenge(id = 520000555, lessonId = 12035, type = ChallengeType.SELECT, question = "Which word means 'for example'?", orderIndex = 12) {
                option(id = 1400001115, text = "por eso", correct = false, audioSrc = "asset:///audio/es/vocab_por_eso.ogg")
                option(id = 1400001116, text = "por ejemplo", correct = true, audioSrc = "asset:///audio/es/vocab_por_ejemplo.ogg")
                option(id = 1400001117, text = "por fin", correct = false, audioSrc = "asset:///audio/es/vocab_por_fin.ogg")
            }
            challenge(id = 520000556, lessonId = 12035, type = ChallengeType.SELECT, question = "Which word means 'that's why'?", orderIndex = 13) {
                option(id = 1400001118, text = "por fin", correct = false, audioSrc = "asset:///audio/es/vocab_por_fin.ogg")
                option(id = 1400001119, text = "por lo menos", correct = false, audioSrc = "asset:///audio/es/vocab_por_lo_menos.ogg")
                option(id = 1400001120, text = "por eso", correct = true, audioSrc = "asset:///audio/es/vocab_por_eso.ogg")
            }
            challenge(id = 520000557, lessonId = 12035, type = ChallengeType.SELECT, question = "Which word means 'finally'?", orderIndex = 14) {
                option(id = 1400001121, text = "por fin", correct = true, audioSrc = "asset:///audio/es/vocab_por_fin.ogg")
                option(id = 1400001122, text = "nada más", correct = false, audioSrc = "asset:///audio/es/vocab_nada_maas.ogg")
                option(id = 1400001123, text = "por lo menos", correct = false, audioSrc = "asset:///audio/es/vocab_por_lo_menos.ogg")
            }
            challenge(id = 520000558, lessonId = 12035, type = ChallengeType.SELECT, question = "Which word means 'at least'?", orderIndex = 15) {
                option(id = 1400001124, text = "nada más", correct = false, audioSrc = "asset:///audio/es/vocab_nada_maas.ogg")
                option(id = 1400001125, text = "por lo menos", correct = true, audioSrc = "asset:///audio/es/vocab_por_lo_menos.ogg")
                option(id = 1400001126, text = "nunca más", correct = false, audioSrc = "asset:///audio/es/vocab_nunca_maas.ogg")
            }
            challenge(id = 520000559, lessonId = 12036, type = ChallengeType.INTRO, question = "of course", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("por supuesto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("por supuesto")) {
                option(id = 1400001127, text = "por supuesto", correct = true, audioSrc = "asset:///audio/es/vocab_por_supuesto.ogg")
            }
            challenge(id = 520000560, lessonId = 12036, type = ChallengeType.INTRO, question = "practically", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("prácticamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("prácticamente")) {
                option(id = 1400001128, text = "prácticamente", correct = true, audioSrc = "asset:///audio/es/vocab_praacticamente.ogg")
            }
            challenge(id = 520000561, lessonId = 12036, type = ChallengeType.INTRO, question = "probably", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("probablemente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("probablemente")) {
                option(id = 1400001129, text = "probablemente", correct = true, audioSrc = "asset:///audio/es/vocab_probablemente.ogg")
            }
            challenge(id = 520000562, lessonId = 12036, type = ChallengeType.INTRO, question = "perhaps", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("quizá"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("quizá")) {
                option(id = 1400001130, text = "quizá", correct = true, audioSrc = "asset:///audio/es/vocab_quizaa.ogg")
            }
            challenge(id = 520000563, lessonId = 12036, type = ChallengeType.INTRO, question = "rarely", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("rara vez"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("rara vez")) {
                option(id = 1400001131, text = "rara vez", correct = true, audioSrc = "asset:///audio/es/vocab_rara_vez.ogg")
            }
            challenge(id = 520000564, lessonId = 12036, type = ChallengeType.INTRO, question = "surely", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("seguramente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("seguramente")) {
                option(id = 1400001132, text = "seguramente", correct = true, audioSrc = "asset:///audio/es/vocab_seguramente.ogg")
            }
            challenge(id = 520000565, lessonId = 12036, type = ChallengeType.INTRO, question = "without doubt", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("sin duda"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sin duda")) {
                option(id = 1400001133, text = "sin duda", correct = true, audioSrc = "asset:///audio/es/vocab_sin_duda.ogg")
            }
            challenge(id = 520000566, lessonId = 12036, type = ChallengeType.INTRO, question = "above all", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("sobre todo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sobre todo")) {
                option(id = 1400001134, text = "sobre todo", correct = true, audioSrc = "asset:///audio/es/vocab_sobre_todo.ogg")
            }
            challenge(id = 520000567, lessonId = 12036, type = ChallengeType.SELECT, question = "Which word means 'of course'?", orderIndex = 8) {
                option(id = 1400001135, text = "por supuesto", correct = true, audioSrc = "asset:///audio/es/vocab_por_supuesto.ogg")
                option(id = 1400001136, text = "probablemente", correct = false, audioSrc = "asset:///audio/es/vocab_probablemente.ogg")
                option(id = 1400001137, text = "prácticamente", correct = false, audioSrc = "asset:///audio/es/vocab_praacticamente.ogg")
            }
            challenge(id = 520000568, lessonId = 12036, type = ChallengeType.SELECT, question = "Which word means 'practically'?", orderIndex = 9) {
                option(id = 1400001138, text = "probablemente", correct = false, audioSrc = "asset:///audio/es/vocab_probablemente.ogg")
                option(id = 1400001139, text = "prácticamente", correct = true, audioSrc = "asset:///audio/es/vocab_praacticamente.ogg")
                option(id = 1400001140, text = "quizá", correct = false, audioSrc = "asset:///audio/es/vocab_quizaa.ogg")
            }
            challenge(id = 520000569, lessonId = 12036, type = ChallengeType.SELECT, question = "Which word means 'probably'?", orderIndex = 10) {
                option(id = 1400001141, text = "quizá", correct = false, audioSrc = "asset:///audio/es/vocab_quizaa.ogg")
                option(id = 1400001142, text = "rara vez", correct = false, audioSrc = "asset:///audio/es/vocab_rara_vez.ogg")
                option(id = 1400001143, text = "probablemente", correct = true, audioSrc = "asset:///audio/es/vocab_probablemente.ogg")
            }
            challenge(id = 520000570, lessonId = 12036, type = ChallengeType.SELECT, question = "Which word means 'perhaps'?", orderIndex = 11) {
                option(id = 1400001144, text = "quizá", correct = true, audioSrc = "asset:///audio/es/vocab_quizaa.ogg")
                option(id = 1400001145, text = "rara vez", correct = false, audioSrc = "asset:///audio/es/vocab_rara_vez.ogg")
                option(id = 1400001146, text = "seguramente", correct = false, audioSrc = "asset:///audio/es/vocab_seguramente.ogg")
            }
            challenge(id = 520000571, lessonId = 12036, type = ChallengeType.SELECT, question = "Which word means 'rarely'?", orderIndex = 12) {
                option(id = 1400001147, text = "seguramente", correct = false, audioSrc = "asset:///audio/es/vocab_seguramente.ogg")
                option(id = 1400001148, text = "rara vez", correct = true, audioSrc = "asset:///audio/es/vocab_rara_vez.ogg")
                option(id = 1400001149, text = "sin duda", correct = false, audioSrc = "asset:///audio/es/vocab_sin_duda.ogg")
            }
            challenge(id = 520000572, lessonId = 12036, type = ChallengeType.SELECT, question = "Which word means 'surely'?", orderIndex = 13) {
                option(id = 1400001150, text = "sin duda", correct = false, audioSrc = "asset:///audio/es/vocab_sin_duda.ogg")
                option(id = 1400001151, text = "sobre todo", correct = false, audioSrc = "asset:///audio/es/vocab_sobre_todo.ogg")
                option(id = 1400001152, text = "seguramente", correct = true, audioSrc = "asset:///audio/es/vocab_seguramente.ogg")
            }
            challenge(id = 520000573, lessonId = 12036, type = ChallengeType.SELECT, question = "Which word means 'without doubt'?", orderIndex = 14) {
                option(id = 1400001153, text = "sin duda", correct = true, audioSrc = "asset:///audio/es/vocab_sin_duda.ogg")
                option(id = 1400001154, text = "por supuesto", correct = false, audioSrc = "asset:///audio/es/vocab_por_supuesto.ogg")
                option(id = 1400001155, text = "sobre todo", correct = false, audioSrc = "asset:///audio/es/vocab_sobre_todo.ogg")
            }
            challenge(id = 520000574, lessonId = 12036, type = ChallengeType.SELECT, question = "Which word means 'above all'?", orderIndex = 15) {
                option(id = 1400001156, text = "por supuesto", correct = false, audioSrc = "asset:///audio/es/vocab_por_supuesto.ogg")
                option(id = 1400001157, text = "sobre todo", correct = true, audioSrc = "asset:///audio/es/vocab_sobre_todo.ogg")
                option(id = 1400001158, text = "prácticamente", correct = false, audioSrc = "asset:///audio/es/vocab_praacticamente.ogg")
            }
            challenge(id = 520000575, lessonId = 12037, type = ChallengeType.INTRO, question = "only", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("solamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("solamente")) {
                option(id = 1400001159, text = "solamente", correct = true, audioSrc = "asset:///audio/es/vocab_solamente.ogg")
            }
            challenge(id = 520000576, lessonId = 12037, type = ChallengeType.INTRO, question = "so", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("tan"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tan")) {
                option(id = 1400001160, text = "tan", correct = true, audioSrc = "asset:///audio/es/vocab_tan.ogg")
            }
            challenge(id = 520000577, lessonId = 12037, type = ChallengeType.INTRO, question = "so much", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("tanto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tanto")) {
                option(id = 1400001161, text = "tanto", correct = true, audioSrc = "asset:///audio/es/vocab_tanto.ogg")
            }
            challenge(id = 520000578, lessonId = 12037, type = ChallengeType.INTRO, question = "not yet", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("todavía no"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("todavía no")) {
                option(id = 1400001162, text = "todavía no", correct = true, audioSrc = "asset:///audio/es/vocab_todaviia_no.ogg")
            }
            challenge(id = 520000579, lessonId = 12037, type = ChallengeType.INTRO, question = "everyone", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("todo el mundo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("todo el mundo")) {
                option(id = 1400001163, text = "todo el mundo", correct = true, audioSrc = "asset:///audio/es/vocab_todo_el_mundo.ogg")
            }
            challenge(id = 520000580, lessonId = 12037, type = ChallengeType.INTRO, question = "three times", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("tres veces"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tres veces")) {
                option(id = 1400001164, text = "tres veces", correct = true, audioSrc = "asset:///audio/es/vocab_tres_veces.ogg")
            }
            challenge(id = 520000581, lessonId = 12037, type = ChallengeType.INTRO, question = "lately", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("últimamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("últimamente")) {
                option(id = 1400001165, text = "últimamente", correct = true, audioSrc = "asset:///audio/es/vocab_uultimamente.ogg")
            }
            challenge(id = 520000582, lessonId = 12037, type = ChallengeType.INTRO, question = "once", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("una vez"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("una vez")) {
                option(id = 1400001166, text = "una vez", correct = true, audioSrc = "asset:///audio/es/vocab_una_vez.ogg")
            }
            challenge(id = 520000583, lessonId = 12037, type = ChallengeType.SELECT, question = "Which word means 'only'?", orderIndex = 8) {
                option(id = 1400001167, text = "solamente", correct = true, audioSrc = "asset:///audio/es/vocab_solamente.ogg")
                option(id = 1400001168, text = "tan", correct = false, audioSrc = "asset:///audio/es/vocab_tan.ogg")
                option(id = 1400001169, text = "tanto", correct = false, audioSrc = "asset:///audio/es/vocab_tanto.ogg")
            }
            challenge(id = 520000584, lessonId = 12037, type = ChallengeType.SELECT, question = "Which word means 'so'?", orderIndex = 9) {
                option(id = 1400001170, text = "tanto", correct = false, audioSrc = "asset:///audio/es/vocab_tanto.ogg")
                option(id = 1400001171, text = "tan", correct = true, audioSrc = "asset:///audio/es/vocab_tan.ogg")
                option(id = 1400001172, text = "todavía no", correct = false, audioSrc = "asset:///audio/es/vocab_todaviia_no.ogg")
            }
            challenge(id = 520000585, lessonId = 12037, type = ChallengeType.SELECT, question = "Which word means 'so much'?", orderIndex = 10) {
                option(id = 1400001173, text = "todavía no", correct = false, audioSrc = "asset:///audio/es/vocab_todaviia_no.ogg")
                option(id = 1400001174, text = "todo el mundo", correct = false, audioSrc = "asset:///audio/es/vocab_todo_el_mundo.ogg")
                option(id = 1400001175, text = "tanto", correct = true, audioSrc = "asset:///audio/es/vocab_tanto.ogg")
            }
            challenge(id = 520000586, lessonId = 12037, type = ChallengeType.SELECT, question = "Which word means 'not yet'?", orderIndex = 11) {
                option(id = 1400001176, text = "todavía no", correct = true, audioSrc = "asset:///audio/es/vocab_todaviia_no.ogg")
                option(id = 1400001177, text = "todo el mundo", correct = false, audioSrc = "asset:///audio/es/vocab_todo_el_mundo.ogg")
                option(id = 1400001178, text = "tres veces", correct = false, audioSrc = "asset:///audio/es/vocab_tres_veces.ogg")
            }
            challenge(id = 520000587, lessonId = 12037, type = ChallengeType.SELECT, question = "Which word means 'everyone'?", orderIndex = 12) {
                option(id = 1400001179, text = "tres veces", correct = false, audioSrc = "asset:///audio/es/vocab_tres_veces.ogg")
                option(id = 1400001180, text = "todo el mundo", correct = true, audioSrc = "asset:///audio/es/vocab_todo_el_mundo.ogg")
                option(id = 1400001181, text = "últimamente", correct = false, audioSrc = "asset:///audio/es/vocab_uultimamente.ogg")
            }
            challenge(id = 520000588, lessonId = 12037, type = ChallengeType.SELECT, question = "Which word means 'three times'?", orderIndex = 13) {
                option(id = 1400001182, text = "una vez", correct = false, audioSrc = "asset:///audio/es/vocab_una_vez.ogg")
                option(id = 1400001183, text = "últimamente", correct = false, audioSrc = "asset:///audio/es/vocab_uultimamente.ogg")
                option(id = 1400001184, text = "tres veces", correct = true, audioSrc = "asset:///audio/es/vocab_tres_veces.ogg")
            }
            challenge(id = 520000589, lessonId = 12037, type = ChallengeType.SELECT, question = "Which word means 'lately'?", orderIndex = 14) {
                option(id = 1400001185, text = "últimamente", correct = true, audioSrc = "asset:///audio/es/vocab_uultimamente.ogg")
                option(id = 1400001186, text = "solamente", correct = false, audioSrc = "asset:///audio/es/vocab_solamente.ogg")
                option(id = 1400001187, text = "una vez", correct = false, audioSrc = "asset:///audio/es/vocab_una_vez.ogg")
            }
            challenge(id = 520000590, lessonId = 12037, type = ChallengeType.SELECT, question = "Which word means 'once'?", orderIndex = 15) {
                option(id = 1400001188, text = "solamente", correct = false, audioSrc = "asset:///audio/es/vocab_solamente.ogg")
                option(id = 1400001189, text = "una vez", correct = true, audioSrc = "asset:///audio/es/vocab_una_vez.ogg")
                option(id = 1400001190, text = "tan", correct = false, audioSrc = "asset:///audio/es/vocab_tan.ogg")
            }
            challenge(id = 520000591, lessonId = 12038, type = ChallengeType.INTRO, question = "since", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("ya que"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ya que")) {
                option(id = 1400001191, text = "ya que", correct = true, audioSrc = "asset:///audio/es/vocab_ya_que.ogg")
            }
            challenge(id = 520000592, lessonId = 12038, type = ChallengeType.INTRO, question = "next to", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("junto a"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("junto a")) {
                option(id = 1400001192, text = "junto a", correct = true, audioSrc = "asset:///audio/es/vocab_junto_a.ogg")
            }
            challenge(id = 520000593, lessonId = 12038, type = ChallengeType.INTRO, question = "under", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("debajo de"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("debajo de")) {
                option(id = 1400001193, text = "debajo de", correct = true, audioSrc = "asset:///audio/es/vocab_debajo_de.ogg")
            }
            challenge(id = 520000594, lessonId = 12038, type = ChallengeType.INTRO, question = "on top of", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("encima de"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("encima de")) {
                option(id = 1400001194, text = "encima de", correct = true, audioSrc = "asset:///audio/es/vocab_encima_de.ogg")
            }
            challenge(id = 520000595, lessonId = 12038, type = ChallengeType.INTRO, question = "next to", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("al lado de"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("al lado de")) {
                option(id = 1400001195, text = "al lado de", correct = true, audioSrc = "asset:///audio/es/vocab_al_lado_de.ogg")
            }
            challenge(id = 520000596, lessonId = 12038, type = ChallengeType.INTRO, question = "near", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("cerca de"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cerca de")) {
                option(id = 1400001196, text = "cerca de", correct = true, audioSrc = "asset:///audio/es/vocab_cerca_de.ogg")
            }
            challenge(id = 520000597, lessonId = 12038, type = ChallengeType.INTRO, question = "behind", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("detrás de"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("detrás de")) {
                option(id = 1400001197, text = "detrás de", correct = true, audioSrc = "asset:///audio/es/vocab_detraas_de.ogg")
            }
            challenge(id = 520000598, lessonId = 12038, type = ChallengeType.INTRO, question = "in front of", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("delante de"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("delante de")) {
                option(id = 1400001198, text = "delante de", correct = true, audioSrc = "asset:///audio/es/vocab_delante_de.ogg")
            }
            challenge(id = 520000599, lessonId = 12038, type = ChallengeType.SELECT, question = "Which word means 'since'?", orderIndex = 8) {
                option(id = 1400001199, text = "ya que", correct = true, audioSrc = "asset:///audio/es/vocab_ya_que.ogg")
                option(id = 1400001200, text = "debajo de", correct = false, audioSrc = "asset:///audio/es/vocab_debajo_de.ogg")
                option(id = 1400001201, text = "junto a", correct = false, audioSrc = "asset:///audio/es/vocab_junto_a.ogg")
            }
            challenge(id = 520000600, lessonId = 12038, type = ChallengeType.SELECT, question = "Which word means 'next to'?", orderIndex = 9) {
                option(id = 1400001202, text = "debajo de", correct = false, audioSrc = "asset:///audio/es/vocab_debajo_de.ogg")
                option(id = 1400001203, text = "junto a", correct = true, audioSrc = "asset:///audio/es/vocab_junto_a.ogg")
                option(id = 1400001204, text = "encima de", correct = false, audioSrc = "asset:///audio/es/vocab_encima_de.ogg")
            }
            challenge(id = 520000601, lessonId = 12038, type = ChallengeType.SELECT, question = "Which word means 'under'?", orderIndex = 10) {
                option(id = 1400001205, text = "al lado de", correct = false, audioSrc = "asset:///audio/es/vocab_al_lado_de.ogg")
                option(id = 1400001206, text = "encima de", correct = false, audioSrc = "asset:///audio/es/vocab_encima_de.ogg")
                option(id = 1400001207, text = "debajo de", correct = true, audioSrc = "asset:///audio/es/vocab_debajo_de.ogg")
            }
            challenge(id = 520000602, lessonId = 12038, type = ChallengeType.SELECT, question = "Which word means 'on top of'?", orderIndex = 11) {
                option(id = 1400001208, text = "encima de", correct = true, audioSrc = "asset:///audio/es/vocab_encima_de.ogg")
                option(id = 1400001209, text = "al lado de", correct = false, audioSrc = "asset:///audio/es/vocab_al_lado_de.ogg")
                option(id = 1400001210, text = "cerca de", correct = false, audioSrc = "asset:///audio/es/vocab_cerca_de.ogg")
            }
            challenge(id = 520000603, lessonId = 12038, type = ChallengeType.SELECT, question = "Which word means 'next to'?", orderIndex = 12) {
                option(id = 1400001211, text = "cerca de", correct = false, audioSrc = "asset:///audio/es/vocab_cerca_de.ogg")
                option(id = 1400001212, text = "al lado de", correct = true, audioSrc = "asset:///audio/es/vocab_al_lado_de.ogg")
                option(id = 1400001213, text = "detrás de", correct = false, audioSrc = "asset:///audio/es/vocab_detraas_de.ogg")
            }
            challenge(id = 520000604, lessonId = 12038, type = ChallengeType.SELECT, question = "Which word means 'near'?", orderIndex = 13) {
                option(id = 1400001214, text = "delante de", correct = false, audioSrc = "asset:///audio/es/vocab_delante_de.ogg")
                option(id = 1400001215, text = "detrás de", correct = false, audioSrc = "asset:///audio/es/vocab_detraas_de.ogg")
                option(id = 1400001216, text = "cerca de", correct = true, audioSrc = "asset:///audio/es/vocab_cerca_de.ogg")
            }
            challenge(id = 520000605, lessonId = 12038, type = ChallengeType.SELECT, question = "Which word means 'behind'?", orderIndex = 14) {
                option(id = 1400001217, text = "detrás de", correct = true, audioSrc = "asset:///audio/es/vocab_detraas_de.ogg")
                option(id = 1400001218, text = "delante de", correct = false, audioSrc = "asset:///audio/es/vocab_delante_de.ogg")
                option(id = 1400001219, text = "ya que", correct = false, audioSrc = "asset:///audio/es/vocab_ya_que.ogg")
            }
            challenge(id = 520000606, lessonId = 12038, type = ChallengeType.SELECT, question = "Which word means 'in front of'?", orderIndex = 15) {
                option(id = 1400001220, text = "junto a", correct = false, audioSrc = "asset:///audio/es/vocab_junto_a.ogg")
                option(id = 1400001221, text = "delante de", correct = true, audioSrc = "asset:///audio/es/vocab_delante_de.ogg")
                option(id = 1400001222, text = "ya que", correct = false, audioSrc = "asset:///audio/es/vocab_ya_que.ogg")
            }
            challenge(id = 520000607, lessonId = 12039, type = ChallengeType.INTRO, question = "around", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("alrededor de"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alrededor de")) {
                option(id = 1400001223, text = "alrededor de", correct = true, audioSrc = "asset:///audio/es/vocab_alrededor_de.ogg")
            }
            challenge(id = 520000608, lessonId = 12039, type = ChallengeType.INTRO, question = "more", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("más"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("más")) {
                option(id = 1400001224, text = "más", correct = true, audioSrc = "asset:///audio/es/vocab_maas.ogg")
            }
            challenge(id = 520000609, lessonId = 12039, type = ChallengeType.INTRO, question = "less", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("menos"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("menos")) {
                option(id = 1400001225, text = "menos", correct = true, audioSrc = "asset:///audio/es/vocab_menos.ogg")
            }
            challenge(id = 520000610, lessonId = 12039, type = ChallengeType.INTRO, question = "during", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("durante"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("durante")) {
                option(id = 1400001226, text = "durante", correct = true, audioSrc = "asset:///audio/es/vocab_durante.ogg")
            }
            challenge(id = 520000611, lessonId = 12039, type = ChallengeType.INTRO, question = "thing", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("cosa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cosa")) {
                option(id = 1400001227, text = "cosa", correct = true, audioSrc = "asset:///audio/es/vocab_cosa.ogg")
            }
            challenge(id = 520000612, lessonId = 12039, type = ChallengeType.INTRO, question = "end", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("fin"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fin")) {
                option(id = 1400001228, text = "fin", correct = true, audioSrc = "asset:///audio/es/vocab_fin.ogg")
            }
            challenge(id = 520000613, lessonId = 12039, type = ChallengeType.INTRO, question = "tidy", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("ordenado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ordenado")) {
                option(id = 1400001229, text = "ordenado", correct = true, audioSrc = "asset:///audio/es/vocab_ordenado.ogg")
            }
            challenge(id = 520000614, lessonId = 12039, type = ChallengeType.INTRO, question = "fresh", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("fresco"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("fresco")) {
                option(id = 1400001230, text = "fresco", correct = true, audioSrc = "asset:///audio/es/vocab_fresco.ogg")
            }
            challenge(id = 520000615, lessonId = 12039, type = ChallengeType.SELECT, question = "Which word means 'around'?", orderIndex = 8) {
                option(id = 1400001231, text = "alrededor de", correct = true, audioSrc = "asset:///audio/es/vocab_alrededor_de.ogg")
                option(id = 1400001232, text = "menos", correct = false, audioSrc = "asset:///audio/es/vocab_menos.ogg")
                option(id = 1400001233, text = "más", correct = false, audioSrc = "asset:///audio/es/vocab_maas.ogg")
            }
            challenge(id = 520000616, lessonId = 12039, type = ChallengeType.SELECT, question = "Which word means 'more'?", orderIndex = 9) {
                option(id = 1400001234, text = "durante", correct = false, audioSrc = "asset:///audio/es/vocab_durante.ogg")
                option(id = 1400001235, text = "más", correct = true, audioSrc = "asset:///audio/es/vocab_maas.ogg")
                option(id = 1400001236, text = "menos", correct = false, audioSrc = "asset:///audio/es/vocab_menos.ogg")
            }
            challenge(id = 520000617, lessonId = 12039, type = ChallengeType.SELECT, question = "Which word means 'less'?", orderIndex = 10) {
                option(id = 1400001237, text = "cosa", correct = false, audioSrc = "asset:///audio/es/vocab_cosa.ogg")
                option(id = 1400001238, text = "durante", correct = false, audioSrc = "asset:///audio/es/vocab_durante.ogg")
                option(id = 1400001239, text = "menos", correct = true, audioSrc = "asset:///audio/es/vocab_menos.ogg")
            }
            challenge(id = 520000618, lessonId = 12039, type = ChallengeType.SELECT, question = "Which word means 'during'?", orderIndex = 11) {
                option(id = 1400001240, text = "durante", correct = true, audioSrc = "asset:///audio/es/vocab_durante.ogg")
                option(id = 1400001241, text = "cosa", correct = false, audioSrc = "asset:///audio/es/vocab_cosa.ogg")
                option(id = 1400001242, text = "fin", correct = false, audioSrc = "asset:///audio/es/vocab_fin.ogg")
            }
            challenge(id = 520000619, lessonId = 12039, type = ChallengeType.SELECT, question = "Which word means 'thing'?", orderIndex = 12) {
                option(id = 1400001243, text = "fin", correct = false, audioSrc = "asset:///audio/es/vocab_fin.ogg")
                option(id = 1400001244, text = "cosa", correct = true, audioSrc = "asset:///audio/es/vocab_cosa.ogg")
                option(id = 1400001245, text = "ordenado", correct = false, audioSrc = "asset:///audio/es/vocab_ordenado.ogg")
            }
            challenge(id = 520000620, lessonId = 12039, type = ChallengeType.SELECT, question = "Which word means 'end'?", orderIndex = 13) {
                option(id = 1400001246, text = "fresco", correct = false, audioSrc = "asset:///audio/es/vocab_fresco.ogg")
                option(id = 1400001247, text = "ordenado", correct = false, audioSrc = "asset:///audio/es/vocab_ordenado.ogg")
                option(id = 1400001248, text = "fin", correct = true, audioSrc = "asset:///audio/es/vocab_fin.ogg")
            }
            challenge(id = 520000621, lessonId = 12039, type = ChallengeType.SELECT, question = "Which word means 'tidy'?", orderIndex = 14) {
                option(id = 1400001249, text = "ordenado", correct = true, audioSrc = "asset:///audio/es/vocab_ordenado.ogg")
                option(id = 1400001250, text = "alrededor de", correct = false, audioSrc = "asset:///audio/es/vocab_alrededor_de.ogg")
                option(id = 1400001251, text = "fresco", correct = false, audioSrc = "asset:///audio/es/vocab_fresco.ogg")
            }
            challenge(id = 520000622, lessonId = 12039, type = ChallengeType.SELECT, question = "Which word means 'fresh'?", orderIndex = 15) {
                option(id = 1400001252, text = "alrededor de", correct = false, audioSrc = "asset:///audio/es/vocab_alrededor_de.ogg")
                option(id = 1400001253, text = "fresco", correct = true, audioSrc = "asset:///audio/es/vocab_fresco.ogg")
                option(id = 1400001254, text = "más", correct = false, audioSrc = "asset:///audio/es/vocab_maas.ogg")
            }
            challenge(id = 520000623, lessonId = 12040, type = ChallengeType.INTRO, question = "seller", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("vendedor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vendedor")) {
                option(id = 1400001255, text = "vendedor", correct = true, audioSrc = "asset:///audio/es/vocab_vendedor.ogg")
            }
            challenge(id = 520000624, lessonId = 12040, type = ChallengeType.INTRO, question = "teacher (female)", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("maestra"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("maestra")) {
                option(id = 1400001256, text = "maestra", correct = true, audioSrc = "asset:///audio/es/vocab_maestra.ogg")
            }
            challenge(id = 520000625, lessonId = 12040, type = ChallengeType.INTRO, question = "teacher (female)", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("profesora"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("profesora")) {
                option(id = 1400001257, text = "profesora", correct = true, audioSrc = "asset:///audio/es/vocab_profesora.ogg")
            }
            challenge(id = 520000626, lessonId = 12040, type = ChallengeType.INTRO, question = "turn", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("giro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("giro")) {
                option(id = 1400001258, text = "giro", correct = true, audioSrc = "asset:///audio/es/vocab_giro.ogg")
            }
            challenge(id = 520000627, lessonId = 12040, type = ChallengeType.INTRO, question = "to water", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("regar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("regar")) {
                option(id = 1400001259, text = "regar", correct = true, audioSrc = "asset:///audio/es/vocab_regar.ogg")
            }
            challenge(id = 520000628, lessonId = 12040, type = ChallengeType.INTRO, question = "time (occasion)", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("vez"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("vez")) {
                option(id = 1400001260, text = "vez", correct = true, audioSrc = "asset:///audio/es/vocab_vez.ogg")
            }
            challenge(id = 520000629, lessonId = 12040, type = ChallengeType.INTRO, question = "times", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("veces"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("veces")) {
                option(id = 1400001261, text = "veces", correct = true, audioSrc = "asset:///audio/es/vocab_veces.ogg")
            }
            challenge(id = 520000630, lessonId = 12040, type = ChallengeType.INTRO, question = "to leave", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("dejar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("dejar")) {
                option(id = 1400001262, text = "dejar", correct = true, audioSrc = "asset:///audio/es/vocab_dejar.ogg")
            }
            challenge(id = 520000631, lessonId = 12040, type = ChallengeType.SELECT, question = "Which word means 'seller'?", orderIndex = 8) {
                option(id = 1400001263, text = "vendedor", correct = true, audioSrc = "asset:///audio/es/vocab_vendedor.ogg")
                option(id = 1400001264, text = "maestra", correct = false, audioSrc = "asset:///audio/es/vocab_maestra.ogg")
                option(id = 1400001265, text = "profesora", correct = false, audioSrc = "asset:///audio/es/vocab_profesora.ogg")
            }
            challenge(id = 520000632, lessonId = 12040, type = ChallengeType.SELECT, question = "Which word means 'teacher (female)'?", orderIndex = 9) {
                option(id = 1400001266, text = "giro", correct = false, audioSrc = "asset:///audio/es/vocab_giro.ogg")
                option(id = 1400001267, text = "maestra", correct = true, audioSrc = "asset:///audio/es/vocab_maestra.ogg")
                option(id = 1400001268, text = "regar", correct = false, audioSrc = "asset:///audio/es/vocab_regar.ogg")
            }
            challenge(id = 520000633, lessonId = 12040, type = ChallengeType.SELECT, question = "Which word means 'teacher (female)'?", orderIndex = 10) {
                option(id = 1400001269, text = "giro", correct = false, audioSrc = "asset:///audio/es/vocab_giro.ogg")
                option(id = 1400001270, text = "regar", correct = false, audioSrc = "asset:///audio/es/vocab_regar.ogg")
                option(id = 1400001271, text = "profesora", correct = true, audioSrc = "asset:///audio/es/vocab_profesora.ogg")
            }
            challenge(id = 520000634, lessonId = 12040, type = ChallengeType.SELECT, question = "Which word means 'turn'?", orderIndex = 11) {
                option(id = 1400001272, text = "giro", correct = true, audioSrc = "asset:///audio/es/vocab_giro.ogg")
                option(id = 1400001273, text = "regar", correct = false, audioSrc = "asset:///audio/es/vocab_regar.ogg")
                option(id = 1400001274, text = "vez", correct = false, audioSrc = "asset:///audio/es/vocab_vez.ogg")
            }
            challenge(id = 520000635, lessonId = 12040, type = ChallengeType.SELECT, question = "Which word means 'to water'?", orderIndex = 12) {
                option(id = 1400001275, text = "veces", correct = false, audioSrc = "asset:///audio/es/vocab_veces.ogg")
                option(id = 1400001276, text = "regar", correct = true, audioSrc = "asset:///audio/es/vocab_regar.ogg")
                option(id = 1400001277, text = "vez", correct = false, audioSrc = "asset:///audio/es/vocab_vez.ogg")
            }
            challenge(id = 520000636, lessonId = 12040, type = ChallengeType.SELECT, question = "Which word means 'time (occasion)'?", orderIndex = 13) {
                option(id = 1400001278, text = "dejar", correct = false, audioSrc = "asset:///audio/es/vocab_dejar.ogg")
                option(id = 1400001279, text = "veces", correct = false, audioSrc = "asset:///audio/es/vocab_veces.ogg")
                option(id = 1400001280, text = "vez", correct = true, audioSrc = "asset:///audio/es/vocab_vez.ogg")
            }
            challenge(id = 520000637, lessonId = 12040, type = ChallengeType.SELECT, question = "Which word means 'times'?", orderIndex = 14) {
                option(id = 1400001281, text = "veces", correct = true, audioSrc = "asset:///audio/es/vocab_veces.ogg")
                option(id = 1400001282, text = "dejar", correct = false, audioSrc = "asset:///audio/es/vocab_dejar.ogg")
                option(id = 1400001283, text = "vendedor", correct = false, audioSrc = "asset:///audio/es/vocab_vendedor.ogg")
            }
            challenge(id = 520000638, lessonId = 12040, type = ChallengeType.SELECT, question = "Which word means 'to leave'?", orderIndex = 15) {
                option(id = 1400001284, text = "maestra", correct = false, audioSrc = "asset:///audio/es/vocab_maestra.ogg")
                option(id = 1400001285, text = "dejar", correct = true, audioSrc = "asset:///audio/es/vocab_dejar.ogg")
                option(id = 1400001286, text = "vendedor", correct = false, audioSrc = "asset:///audio/es/vocab_vendedor.ogg")
            }
            challenge(id = 520000639, lessonId = 12041, type = ChallengeType.INTRO, question = "while / moment", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("rato"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("rato")) {
                option(id = 1400001287, text = "rato", correct = true, audioSrc = "asset:///audio/es/vocab_rato.ogg")
            }
            challenge(id = 520000640, lessonId = 12041, type = ChallengeType.INTRO, question = "change", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("cambio"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cambio")) {
                option(id = 1400001288, text = "cambio", correct = true, audioSrc = "asset:///audio/es/vocab_cambio.ogg")
            }
            challenge(id = 520000641, lessonId = 12041, type = ChallengeType.INTRO, question = "sure / safe", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("seguro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("seguro")) {
                option(id = 1400001289, text = "seguro", correct = true, audioSrc = "asset:///audio/es/vocab_seguro.ogg")
            }
            challenge(id = 520000642, lessonId = 12041, type = ChallengeType.INTRO, question = "next", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("siguiente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("siguiente")) {
                option(id = 1400001290, text = "siguiente", correct = true, audioSrc = "asset:///audio/es/vocab_siguiente.ogg")
            }
            challenge(id = 520000643, lessonId = 12041, type = ChallengeType.INTRO, question = "next", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("próximo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("próximo")) {
                option(id = 1400001291, text = "próximo", correct = true, audioSrc = "asset:///audio/es/vocab_prooximo.ogg")
            }
            challenge(id = 520000644, lessonId = 12041, type = ChallengeType.INTRO, question = "previous", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("anterior"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("anterior")) {
                option(id = 1400001292, text = "anterior", correct = true, audioSrc = "asset:///audio/es/vocab_anterior.ogg")
            }
            challenge(id = 520000645, lessonId = 12041, type = ChallengeType.INTRO, question = "good", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("buen"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("buen")) {
                option(id = 1400001293, text = "buen", correct = true, audioSrc = "asset:///audio/es/vocab_buen.ogg")
            }
            challenge(id = 520000646, lessonId = 12041, type = ChallengeType.INTRO, question = "Spanish", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("español"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("español")) {
                option(id = 1400001294, text = "español", correct = true, audioSrc = "asset:///audio/es/vocab_espannol.ogg")
            }
            challenge(id = 520000647, lessonId = 12041, type = ChallengeType.SELECT, question = "Which word means 'while / moment'?", orderIndex = 8) {
                option(id = 1400001295, text = "rato", correct = true, audioSrc = "asset:///audio/es/vocab_rato.ogg")
                option(id = 1400001296, text = "cambio", correct = false, audioSrc = "asset:///audio/es/vocab_cambio.ogg")
                option(id = 1400001297, text = "seguro", correct = false, audioSrc = "asset:///audio/es/vocab_seguro.ogg")
            }
            challenge(id = 520000648, lessonId = 12041, type = ChallengeType.SELECT, question = "Which word means 'change'?", orderIndex = 9) {
                option(id = 1400001298, text = "seguro", correct = false, audioSrc = "asset:///audio/es/vocab_seguro.ogg")
                option(id = 1400001299, text = "cambio", correct = true, audioSrc = "asset:///audio/es/vocab_cambio.ogg")
                option(id = 1400001300, text = "siguiente", correct = false, audioSrc = "asset:///audio/es/vocab_siguiente.ogg")
            }
            challenge(id = 520000649, lessonId = 12041, type = ChallengeType.SELECT, question = "Which word means 'sure / safe'?", orderIndex = 10) {
                option(id = 1400001301, text = "próximo", correct = false, audioSrc = "asset:///audio/es/vocab_prooximo.ogg")
                option(id = 1400001302, text = "siguiente", correct = false, audioSrc = "asset:///audio/es/vocab_siguiente.ogg")
                option(id = 1400001303, text = "seguro", correct = true, audioSrc = "asset:///audio/es/vocab_seguro.ogg")
            }
            challenge(id = 520000650, lessonId = 12041, type = ChallengeType.SELECT, question = "Which word means 'next'?", orderIndex = 11) {
                option(id = 1400001304, text = "siguiente", correct = true, audioSrc = "asset:///audio/es/vocab_siguiente.ogg")
                option(id = 1400001305, text = "anterior", correct = false, audioSrc = "asset:///audio/es/vocab_anterior.ogg")
                option(id = 1400001306, text = "buen", correct = false, audioSrc = "asset:///audio/es/vocab_buen.ogg")
            }
            challenge(id = 520000651, lessonId = 12041, type = ChallengeType.SELECT, question = "Which word means 'next'?", orderIndex = 12) {
                option(id = 1400001307, text = "anterior", correct = false, audioSrc = "asset:///audio/es/vocab_anterior.ogg")
                option(id = 1400001308, text = "próximo", correct = true, audioSrc = "asset:///audio/es/vocab_prooximo.ogg")
                option(id = 1400001309, text = "buen", correct = false, audioSrc = "asset:///audio/es/vocab_buen.ogg")
            }
            challenge(id = 520000652, lessonId = 12041, type = ChallengeType.SELECT, question = "Which word means 'previous'?", orderIndex = 13) {
                option(id = 1400001310, text = "buen", correct = false, audioSrc = "asset:///audio/es/vocab_buen.ogg")
                option(id = 1400001311, text = "español", correct = false, audioSrc = "asset:///audio/es/vocab_espannol.ogg")
                option(id = 1400001312, text = "anterior", correct = true, audioSrc = "asset:///audio/es/vocab_anterior.ogg")
            }
            challenge(id = 520000653, lessonId = 12041, type = ChallengeType.SELECT, question = "Which word means 'good'?", orderIndex = 14) {
                option(id = 1400001313, text = "buen", correct = true, audioSrc = "asset:///audio/es/vocab_buen.ogg")
                option(id = 1400001314, text = "español", correct = false, audioSrc = "asset:///audio/es/vocab_espannol.ogg")
                option(id = 1400001315, text = "rato", correct = false, audioSrc = "asset:///audio/es/vocab_rato.ogg")
            }
            challenge(id = 520000654, lessonId = 12041, type = ChallengeType.SELECT, question = "Which word means 'Spanish'?", orderIndex = 15) {
                option(id = 1400001316, text = "cambio", correct = false, audioSrc = "asset:///audio/es/vocab_cambio.ogg")
                option(id = 1400001317, text = "español", correct = true, audioSrc = "asset:///audio/es/vocab_espannol.ogg")
                option(id = 1400001318, text = "rato", correct = false, audioSrc = "asset:///audio/es/vocab_rato.ogg")
            }
            challenge(id = 520000655, lessonId = 12042, type = ChallengeType.INTRO, question = "air", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("aire"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aire")) {
                option(id = 1400001319, text = "aire", correct = true, audioSrc = "asset:///audio/es/vocab_aire.ogg")
            }
            challenge(id = 520000656, lessonId = 12042, type = ChallengeType.INTRO, question = "free", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("libre"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("libre")) {
                option(id = 1400001320, text = "libre", correct = true, audioSrc = "asset:///audio/es/vocab_libre.ogg")
            }
            challenge(id = 520000657, lessonId = 12042, type = ChallengeType.INTRO, question = "idea", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("idea"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("idea")) {
                option(id = 1400001321, text = "idea", correct = true, audioSrc = "asset:///audio/es/vocab_idea.ogg")
            }
            challenge(id = 520000658, lessonId = 12042, type = ChallengeType.INTRO, question = "calm", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("calma"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("calma")) {
                option(id = 1400001322, text = "calma", correct = true, audioSrc = "asset:///audio/es/vocab_calma.ogg")
            }
            challenge(id = 520000659, lessonId = 12042, type = ChallengeType.INTRO, question = "experience", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("experiencia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("experiencia")) {
                option(id = 1400001323, text = "experiencia", correct = true, audioSrc = "asset:///audio/es/vocab_experiencia.ogg")
            }
            challenge(id = 520000660, lessonId = 12042, type = ChallengeType.INTRO, question = "project", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("proyecto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("proyecto")) {
                option(id = 1400001324, text = "proyecto", correct = true, audioSrc = "asset:///audio/es/vocab_proyecto.ogg")
            }
            challenge(id = 520000661, lessonId = 12042, type = ChallengeType.INTRO, question = "presentation", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("presentación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("presentación")) {
                option(id = 1400001325, text = "presentación", correct = true, audioSrc = "asset:///audio/es/vocab_presentacioon.ogg")
            }
            challenge(id = 520000662, lessonId = 12042, type = ChallengeType.INTRO, question = "proposal", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("propuesta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("propuesta")) {
                option(id = 1400001326, text = "propuesta", correct = true, audioSrc = "asset:///audio/es/vocab_propuesta.ogg")
            }
            challenge(id = 520000663, lessonId = 12042, type = ChallengeType.SELECT, question = "Which word means 'air'?", orderIndex = 8) {
                option(id = 1400001327, text = "aire", correct = true, audioSrc = "asset:///audio/es/vocab_aire.ogg")
                option(id = 1400001328, text = "idea", correct = false, audioSrc = "asset:///audio/es/vocab_idea.ogg")
                option(id = 1400001329, text = "libre", correct = false, audioSrc = "asset:///audio/es/vocab_libre.ogg")
            }
            challenge(id = 520000664, lessonId = 12042, type = ChallengeType.SELECT, question = "Which word means 'free'?", orderIndex = 9) {
                option(id = 1400001330, text = "calma", correct = false, audioSrc = "asset:///audio/es/vocab_calma.ogg")
                option(id = 1400001331, text = "libre", correct = true, audioSrc = "asset:///audio/es/vocab_libre.ogg")
                option(id = 1400001332, text = "idea", correct = false, audioSrc = "asset:///audio/es/vocab_idea.ogg")
            }
            challenge(id = 520000665, lessonId = 12042, type = ChallengeType.SELECT, question = "Which noun names a thought, plan, or suggestion formed in the mind?", orderIndex = 10) {
                option(id = 1400001333, text = "calma", correct = false, audioSrc = "asset:///audio/es/vocab_calma.ogg")
                option(id = 1400001334, text = "experiencia", correct = false, audioSrc = "asset:///audio/es/vocab_experiencia.ogg")
                option(id = 1400001335, text = "idea", correct = true, audioSrc = "asset:///audio/es/vocab_idea.ogg")
            }
            challenge(id = 520000666, lessonId = 12042, type = ChallengeType.SELECT, question = "Which word means 'calm'?", orderIndex = 11) {
                option(id = 1400001336, text = "calma", correct = true, audioSrc = "asset:///audio/es/vocab_calma.ogg")
                option(id = 1400001337, text = "experiencia", correct = false, audioSrc = "asset:///audio/es/vocab_experiencia.ogg")
                option(id = 1400001338, text = "proyecto", correct = false, audioSrc = "asset:///audio/es/vocab_proyecto.ogg")
            }
            challenge(id = 520000667, lessonId = 12042, type = ChallengeType.SELECT, question = "Which word means 'experience'?", orderIndex = 12) {
                option(id = 1400001339, text = "presentación", correct = false, audioSrc = "asset:///audio/es/vocab_presentacioon.ogg")
                option(id = 1400001340, text = "experiencia", correct = true, audioSrc = "asset:///audio/es/vocab_experiencia.ogg")
                option(id = 1400001341, text = "proyecto", correct = false, audioSrc = "asset:///audio/es/vocab_proyecto.ogg")
            }
            challenge(id = 520000668, lessonId = 12042, type = ChallengeType.SELECT, question = "Which word means 'project'?", orderIndex = 13) {
                option(id = 1400001342, text = "presentación", correct = false, audioSrc = "asset:///audio/es/vocab_presentacioon.ogg")
                option(id = 1400001343, text = "propuesta", correct = false, audioSrc = "asset:///audio/es/vocab_propuesta.ogg")
                option(id = 1400001344, text = "proyecto", correct = true, audioSrc = "asset:///audio/es/vocab_proyecto.ogg")
            }
            challenge(id = 520000669, lessonId = 12042, type = ChallengeType.SELECT, question = "Which word means 'presentation'?", orderIndex = 14) {
                option(id = 1400001345, text = "presentación", correct = true, audioSrc = "asset:///audio/es/vocab_presentacioon.ogg")
                option(id = 1400001346, text = "aire", correct = false, audioSrc = "asset:///audio/es/vocab_aire.ogg")
                option(id = 1400001347, text = "propuesta", correct = false, audioSrc = "asset:///audio/es/vocab_propuesta.ogg")
            }
            challenge(id = 520000670, lessonId = 12042, type = ChallengeType.SELECT, question = "Which word means 'proposal'?", orderIndex = 15) {
                option(id = 1400001348, text = "aire", correct = false, audioSrc = "asset:///audio/es/vocab_aire.ogg")
                option(id = 1400001349, text = "propuesta", correct = true, audioSrc = "asset:///audio/es/vocab_propuesta.ogg")
                option(id = 1400001350, text = "libre", correct = false, audioSrc = "asset:///audio/es/vocab_libre.ogg")
            }
            challenge(id = 520000671, lessonId = 12043, type = ChallengeType.INTRO, question = "to seat", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("sentar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sentar")) {
                option(id = 1400001351, text = "sentar", correct = true, audioSrc = "asset:///audio/es/vocab_sentar.ogg")
            }
            challenge(id = 520000672, lessonId = 12043, type = ChallengeType.INTRO, question = "to lift", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("levantar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("levantar")) {
                option(id = 1400001352, text = "levantar", correct = true, audioSrc = "asset:///audio/es/vocab_levantar.ogg")
            }
            challenge(id = 520000673, lessonId = 12043, type = ChallengeType.INTRO, question = "to hug", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("abrazar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("abrazar")) {
                option(id = 1400001353, text = "abrazar", correct = true, audioSrc = "asset:///audio/es/vocab_abrazar.ogg")
            }
            challenge(id = 520000674, lessonId = 12043, type = ChallengeType.INTRO, question = "to accept", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("aceptar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aceptar")) {
                option(id = 1400001354, text = "aceptar", correct = true, audioSrc = "asset:///audio/es/vocab_aceptar.ogg")
            }
            challenge(id = 520000675, lessonId = 12043, type = ChallengeType.INTRO, question = "to put to bed", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("acostar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("acostar")) {
                option(id = 1400001355, text = "acostar", correct = true, audioSrc = "asset:///audio/es/vocab_acostar.ogg")
            }
            challenge(id = 520000676, lessonId = 12043, type = ChallengeType.INTRO, question = "to make happy", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("alegrar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alegrar")) {
                option(id = 1400001356, text = "alegrar", correct = true, audioSrc = "asset:///audio/es/vocab_alegrar.ogg")
            }
            challenge(id = 520000677, lessonId = 12043, type = ChallengeType.INTRO, question = "to encourage", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("animar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("animar")) {
                option(id = 1400001357, text = "animar", correct = true, audioSrc = "asset:///audio/es/vocab_animar.ogg")
            }
            challenge(id = 520000678, lessonId = 12043, type = ChallengeType.INTRO, question = "to show", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("mostrar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mostrar")) {
                option(id = 1400001358, text = "mostrar", correct = true, audioSrc = "asset:///audio/es/vocab_mostrar.ogg")
            }
            challenge(id = 520000679, lessonId = 12043, type = ChallengeType.SELECT, question = "Which word means 'to seat'?", orderIndex = 8) {
                option(id = 1400001359, text = "sentar", correct = true, audioSrc = "asset:///audio/es/vocab_sentar.ogg")
                option(id = 1400001360, text = "abrazar", correct = false, audioSrc = "asset:///audio/es/vocab_abrazar.ogg")
                option(id = 1400001361, text = "levantar", correct = false, audioSrc = "asset:///audio/es/vocab_levantar.ogg")
            }
            challenge(id = 520000680, lessonId = 12043, type = ChallengeType.SELECT, question = "Which word means 'to lift'?", orderIndex = 9) {
                option(id = 1400001362, text = "abrazar", correct = false, audioSrc = "asset:///audio/es/vocab_abrazar.ogg")
                option(id = 1400001363, text = "levantar", correct = true, audioSrc = "asset:///audio/es/vocab_levantar.ogg")
                option(id = 1400001364, text = "aceptar", correct = false, audioSrc = "asset:///audio/es/vocab_aceptar.ogg")
            }
            challenge(id = 520000681, lessonId = 12043, type = ChallengeType.SELECT, question = "Which word means 'to hug'?", orderIndex = 10) {
                option(id = 1400001365, text = "aceptar", correct = false, audioSrc = "asset:///audio/es/vocab_aceptar.ogg")
                option(id = 1400001366, text = "acostar", correct = false, audioSrc = "asset:///audio/es/vocab_acostar.ogg")
                option(id = 1400001367, text = "abrazar", correct = true, audioSrc = "asset:///audio/es/vocab_abrazar.ogg")
            }
            challenge(id = 520000682, lessonId = 12043, type = ChallengeType.SELECT, question = "Which word means 'to accept'?", orderIndex = 11) {
                option(id = 1400001368, text = "aceptar", correct = true, audioSrc = "asset:///audio/es/vocab_aceptar.ogg")
                option(id = 1400001369, text = "acostar", correct = false, audioSrc = "asset:///audio/es/vocab_acostar.ogg")
                option(id = 1400001370, text = "alegrar", correct = false, audioSrc = "asset:///audio/es/vocab_alegrar.ogg")
            }
            challenge(id = 520000683, lessonId = 12043, type = ChallengeType.SELECT, question = "Which word means 'to put to bed'?", orderIndex = 12) {
                option(id = 1400001371, text = "alegrar", correct = false, audioSrc = "asset:///audio/es/vocab_alegrar.ogg")
                option(id = 1400001372, text = "acostar", correct = true, audioSrc = "asset:///audio/es/vocab_acostar.ogg")
                option(id = 1400001373, text = "animar", correct = false, audioSrc = "asset:///audio/es/vocab_animar.ogg")
            }
            challenge(id = 520000684, lessonId = 12043, type = ChallengeType.SELECT, question = "Which word means 'to make happy'?", orderIndex = 13) {
                option(id = 1400001374, text = "animar", correct = false, audioSrc = "asset:///audio/es/vocab_animar.ogg")
                option(id = 1400001375, text = "mostrar", correct = false, audioSrc = "asset:///audio/es/vocab_mostrar.ogg")
                option(id = 1400001376, text = "alegrar", correct = true, audioSrc = "asset:///audio/es/vocab_alegrar.ogg")
            }
            challenge(id = 520000685, lessonId = 12043, type = ChallengeType.SELECT, question = "Which word means 'to encourage'?", orderIndex = 14) {
                option(id = 1400001377, text = "animar", correct = true, audioSrc = "asset:///audio/es/vocab_animar.ogg")
                option(id = 1400001378, text = "mostrar", correct = false, audioSrc = "asset:///audio/es/vocab_mostrar.ogg")
                option(id = 1400001379, text = "sentar", correct = false, audioSrc = "asset:///audio/es/vocab_sentar.ogg")
            }
            challenge(id = 520000686, lessonId = 12043, type = ChallengeType.SELECT, question = "Which word means 'to show'?", orderIndex = 15) {
                option(id = 1400001380, text = "levantar", correct = false, audioSrc = "asset:///audio/es/vocab_levantar.ogg")
                option(id = 1400001381, text = "mostrar", correct = true, audioSrc = "asset:///audio/es/vocab_mostrar.ogg")
                option(id = 1400001382, text = "sentar", correct = false, audioSrc = "asset:///audio/es/vocab_sentar.ogg")
            }
            challenge(id = 520000687, lessonId = 12044, type = ChallengeType.INTRO, question = "to move", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("mudar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mudar")) {
                option(id = 1400001383, text = "mudar", correct = true, audioSrc = "asset:///audio/es/vocab_mudar.ogg")
            }
            challenge(id = 520000688, lessonId = 12044, type = ChallengeType.INTRO, question = "dentist", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("dentista"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("dentista")) {
                option(id = 1400001384, text = "dentista", correct = true, audioSrc = "asset:///audio/es/vocab_dentista.ogg")
            }
            challenge(id = 520000689, lessonId = 12044, type = ChallengeType.INTRO, question = "doctor (female)", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("doctora"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("doctora")) {
                option(id = 1400001385, text = "doctora", correct = true, audioSrc = "asset:///audio/es/vocab_doctora.ogg")
            }
            challenge(id = 520000690, lessonId = 12044, type = ChallengeType.INTRO, question = "tooth", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("muela"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("muela")) {
                option(id = 1400001386, text = "muela", correct = true, audioSrc = "asset:///audio/es/vocab_muela.ogg")
            }
            challenge(id = 520000691, lessonId = 12044, type = ChallengeType.INTRO, question = "medicine", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("medicamento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("medicamento")) {
                option(id = 1400001387, text = "medicamento", correct = true, audioSrc = "asset:///audio/es/vocab_medicamento.ogg")
            }
            challenge(id = 520000692, lessonId = 12044, type = ChallengeType.INTRO, question = "pharmacist", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("farmacéutico"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("farmacéutico")) {
                option(id = 1400001388, text = "farmacéutico", correct = true, audioSrc = "asset:///audio/es/vocab_farmaceeutico.ogg")
            }
            challenge(id = 520000693, lessonId = 12044, type = ChallengeType.INTRO, question = "blackboard", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("pizarra"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pizarra")) {
                option(id = 1400001389, text = "pizarra", correct = true, audioSrc = "asset:///audio/es/vocab_pizarra.ogg")
            }
            challenge(id = 520000694, lessonId = 12044, type = ChallengeType.INTRO, question = "uniform", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("uniforme"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("uniforme")) {
                option(id = 1400001390, text = "uniforme", correct = true, audioSrc = "asset:///audio/es/vocab_uniforme.ogg")
            }
            challenge(id = 520000695, lessonId = 12044, type = ChallengeType.SELECT, question = "Which word means 'to move'?", orderIndex = 8) {
                option(id = 1400001391, text = "mudar", correct = true, audioSrc = "asset:///audio/es/vocab_mudar.ogg")
                option(id = 1400001392, text = "dentista", correct = false, audioSrc = "asset:///audio/es/vocab_dentista.ogg")
                option(id = 1400001393, text = "doctora", correct = false, audioSrc = "asset:///audio/es/vocab_doctora.ogg")
            }
            challenge(id = 520000696, lessonId = 12044, type = ChallengeType.SELECT, question = "Which word means 'dentist'?", orderIndex = 9) {
                option(id = 1400001394, text = "doctora", correct = false, audioSrc = "asset:///audio/es/vocab_doctora.ogg")
                option(id = 1400001395, text = "dentista", correct = true, audioSrc = "asset:///audio/es/vocab_dentista.ogg")
                option(id = 1400001396, text = "muela", correct = false, audioSrc = "asset:///audio/es/vocab_muela.ogg")
            }
            challenge(id = 520000697, lessonId = 12044, type = ChallengeType.SELECT, question = "Which word means 'doctor (female)'?", orderIndex = 10) {
                option(id = 1400001397, text = "medicamento", correct = false, audioSrc = "asset:///audio/es/vocab_medicamento.ogg")
                option(id = 1400001398, text = "muela", correct = false, audioSrc = "asset:///audio/es/vocab_muela.ogg")
                option(id = 1400001399, text = "doctora", correct = true, audioSrc = "asset:///audio/es/vocab_doctora.ogg")
            }
            challenge(id = 520000698, lessonId = 12044, type = ChallengeType.SELECT, question = "Which word means 'tooth'?", orderIndex = 11) {
                option(id = 1400001400, text = "muela", correct = true, audioSrc = "asset:///audio/es/vocab_muela.ogg")
                option(id = 1400001401, text = "farmacéutico", correct = false, audioSrc = "asset:///audio/es/vocab_farmaceeutico.ogg")
                option(id = 1400001402, text = "medicamento", correct = false, audioSrc = "asset:///audio/es/vocab_medicamento.ogg")
            }
            challenge(id = 520000699, lessonId = 12044, type = ChallengeType.SELECT, question = "Which word means 'medicine'?", orderIndex = 12) {
                option(id = 1400001403, text = "farmacéutico", correct = false, audioSrc = "asset:///audio/es/vocab_farmaceeutico.ogg")
                option(id = 1400001404, text = "medicamento", correct = true, audioSrc = "asset:///audio/es/vocab_medicamento.ogg")
                option(id = 1400001405, text = "pizarra", correct = false, audioSrc = "asset:///audio/es/vocab_pizarra.ogg")
            }
            challenge(id = 520000700, lessonId = 12044, type = ChallengeType.SELECT, question = "Which word means 'pharmacist'?", orderIndex = 13) {
                option(id = 1400001406, text = "pizarra", correct = false, audioSrc = "asset:///audio/es/vocab_pizarra.ogg")
                option(id = 1400001407, text = "uniforme", correct = false, audioSrc = "asset:///audio/es/vocab_uniforme.ogg")
                option(id = 1400001408, text = "farmacéutico", correct = true, audioSrc = "asset:///audio/es/vocab_farmaceeutico.ogg")
            }
            challenge(id = 520000701, lessonId = 12044, type = ChallengeType.SELECT, question = "Which word means 'blackboard'?", orderIndex = 14) {
                option(id = 1400001409, text = "pizarra", correct = true, audioSrc = "asset:///audio/es/vocab_pizarra.ogg")
                option(id = 1400001410, text = "mudar", correct = false, audioSrc = "asset:///audio/es/vocab_mudar.ogg")
                option(id = 1400001411, text = "uniforme", correct = false, audioSrc = "asset:///audio/es/vocab_uniforme.ogg")
            }
            challenge(id = 520000702, lessonId = 12044, type = ChallengeType.SELECT, question = "Which word means 'uniform'?", orderIndex = 15) {
                option(id = 1400001412, text = "dentista", correct = false, audioSrc = "asset:///audio/es/vocab_dentista.ogg")
                option(id = 1400001413, text = "uniforme", correct = true, audioSrc = "asset:///audio/es/vocab_uniforme.ogg")
                option(id = 1400001414, text = "mudar", correct = false, audioSrc = "asset:///audio/es/vocab_mudar.ogg")
            }
            challenge(id = 520000703, lessonId = 12045, type = ChallengeType.INTRO, question = "era", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("época"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("época")) {
                option(id = 1400001415, text = "época", correct = true, audioSrc = "asset:///audio/es/vocab_eepoca.ogg")
            }
            challenge(id = 520000704, lessonId = 12045, type = ChallengeType.INTRO, question = "stew", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("guiso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("guiso")) {
                option(id = 1400001416, text = "guiso", correct = true, audioSrc = "asset:///audio/es/vocab_guiso.ogg")
            }
            challenge(id = 520000705, lessonId = 12045, type = ChallengeType.INTRO, question = "ingredient", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("ingrediente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ingrediente")) {
                option(id = 1400001417, text = "ingrediente", correct = true, audioSrc = "asset:///audio/es/vocab_ingrediente.ogg")
            }
            challenge(id = 520000706, lessonId = 12045, type = ChallengeType.INTRO, question = "postcard", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("postal"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("postal")) {
                option(id = 1400001418, text = "postal", correct = true, audioSrc = "asset:///audio/es/vocab_postal.ogg")
            }
            challenge(id = 520000707, lessonId = 12045, type = ChallengeType.INTRO, question = "chapter", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("capítulo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("capítulo")) {
                option(id = 1400001419, text = "capítulo", correct = true, audioSrc = "asset:///audio/es/vocab_capiitulo.ogg")
            }
            challenge(id = 520000708, lessonId = 12045, type = ChallengeType.INTRO, question = "coach", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("entrenador"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("entrenador")) {
                option(id = 1400001420, text = "entrenador", correct = true, audioSrc = "asset:///audio/es/vocab_entrenador.ogg")
            }
            challenge(id = 520000709, lessonId = 12045, type = ChallengeType.INTRO, question = "goal", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("gol"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gol")) {
                option(id = 1400001421, text = "gol", correct = true, audioSrc = "asset:///audio/es/vocab_gol.ogg")
            }
            challenge(id = 520000710, lessonId = 12045, type = ChallengeType.INTRO, question = "noisy", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("ruidoso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ruidoso")) {
                option(id = 1400001422, text = "ruidoso", correct = true, audioSrc = "asset:///audio/es/vocab_ruidoso.ogg")
            }
            challenge(id = 520000711, lessonId = 12045, type = ChallengeType.SELECT, question = "Which word means 'era'?", orderIndex = 8) {
                option(id = 1400001423, text = "época", correct = true, audioSrc = "asset:///audio/es/vocab_eepoca.ogg")
                option(id = 1400001424, text = "guiso", correct = false, audioSrc = "asset:///audio/es/vocab_guiso.ogg")
                option(id = 1400001425, text = "ingrediente", correct = false, audioSrc = "asset:///audio/es/vocab_ingrediente.ogg")
            }
            challenge(id = 520000712, lessonId = 12045, type = ChallengeType.SELECT, question = "Which word means 'stew'?", orderIndex = 9) {
                option(id = 1400001426, text = "ingrediente", correct = false, audioSrc = "asset:///audio/es/vocab_ingrediente.ogg")
                option(id = 1400001427, text = "guiso", correct = true, audioSrc = "asset:///audio/es/vocab_guiso.ogg")
                option(id = 1400001428, text = "postal", correct = false, audioSrc = "asset:///audio/es/vocab_postal.ogg")
            }
            challenge(id = 520000713, lessonId = 12045, type = ChallengeType.SELECT, question = "Which word means 'ingredient'?", orderIndex = 10) {
                option(id = 1400001429, text = "capítulo", correct = false, audioSrc = "asset:///audio/es/vocab_capiitulo.ogg")
                option(id = 1400001430, text = "postal", correct = false, audioSrc = "asset:///audio/es/vocab_postal.ogg")
                option(id = 1400001431, text = "ingrediente", correct = true, audioSrc = "asset:///audio/es/vocab_ingrediente.ogg")
            }
            challenge(id = 520000714, lessonId = 12045, type = ChallengeType.SELECT, question = "Which word means 'postcard'?", orderIndex = 11) {
                option(id = 1400001432, text = "postal", correct = true, audioSrc = "asset:///audio/es/vocab_postal.ogg")
                option(id = 1400001433, text = "capítulo", correct = false, audioSrc = "asset:///audio/es/vocab_capiitulo.ogg")
                option(id = 1400001434, text = "entrenador", correct = false, audioSrc = "asset:///audio/es/vocab_entrenador.ogg")
            }
            challenge(id = 520000715, lessonId = 12045, type = ChallengeType.SELECT, question = "Which word means 'chapter'?", orderIndex = 12) {
                option(id = 1400001435, text = "entrenador", correct = false, audioSrc = "asset:///audio/es/vocab_entrenador.ogg")
                option(id = 1400001436, text = "capítulo", correct = true, audioSrc = "asset:///audio/es/vocab_capiitulo.ogg")
                option(id = 1400001437, text = "gol", correct = false, audioSrc = "asset:///audio/es/vocab_gol.ogg")
            }
            challenge(id = 520000716, lessonId = 12045, type = ChallengeType.SELECT, question = "Which word means 'coach'?", orderIndex = 13) {
                option(id = 1400001438, text = "gol", correct = false, audioSrc = "asset:///audio/es/vocab_gol.ogg")
                option(id = 1400001439, text = "ruidoso", correct = false, audioSrc = "asset:///audio/es/vocab_ruidoso.ogg")
                option(id = 1400001440, text = "entrenador", correct = true, audioSrc = "asset:///audio/es/vocab_entrenador.ogg")
            }
            challenge(id = 520000717, lessonId = 12045, type = ChallengeType.SELECT, question = "Which word means 'goal'?", orderIndex = 14) {
                option(id = 1400001441, text = "gol", correct = true, audioSrc = "asset:///audio/es/vocab_gol.ogg")
                option(id = 1400001442, text = "ruidoso", correct = false, audioSrc = "asset:///audio/es/vocab_ruidoso.ogg")
                option(id = 1400001443, text = "época", correct = false, audioSrc = "asset:///audio/es/vocab_eepoca.ogg")
            }
            challenge(id = 520000718, lessonId = 12045, type = ChallengeType.SELECT, question = "Which word means 'noisy'?", orderIndex = 15) {
                option(id = 1400001444, text = "guiso", correct = false, audioSrc = "asset:///audio/es/vocab_guiso.ogg")
                option(id = 1400001445, text = "ruidoso", correct = true, audioSrc = "asset:///audio/es/vocab_ruidoso.ogg")
                option(id = 1400001446, text = "época", correct = false, audioSrc = "asset:///audio/es/vocab_eepoca.ogg")
            }
            challenge(id = 520000719, lessonId = 12046, type = ChallengeType.INTRO, question = "satisfied", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("satisfecho"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("satisfecho")) {
                option(id = 1400001447, text = "satisfecho", correct = true, audioSrc = "asset:///audio/es/vocab_satisfecho.ogg")
            }
            challenge(id = 520000720, lessonId = 12046, type = ChallengeType.INTRO, question = "boss (female)", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("jefa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("jefa")) {
                option(id = 1400001448, text = "jefa", correct = true, audioSrc = "asset:///audio/es/vocab_jefa.ogg")
            }
            challenge(id = 520000721, lessonId = 12046, type = ChallengeType.INTRO, question = "employee", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("empleado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("empleado")) {
                option(id = 1400001449, text = "empleado", correct = true, audioSrc = "asset:///audio/es/vocab_empleado.ogg")
            }
            challenge(id = 520000722, lessonId = 12046, type = ChallengeType.INTRO, question = "employee (female)", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("empleada"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("empleada")) {
                option(id = 1400001450, text = "empleada", correct = true, audioSrc = "asset:///audio/es/vocab_empleada.ogg")
            }
            challenge(id = 520000723, lessonId = 12046, type = ChallengeType.INTRO, question = "host", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("anfitrión"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("anfitrión")) {
                option(id = 1400001451, text = "anfitrión", correct = true, audioSrc = "asset:///audio/es/vocab_anfitrioon.ogg")
            }
            challenge(id = 520000724, lessonId = 12046, type = ChallengeType.INTRO, question = "album", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("álbum"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("álbum")) {
                option(id = 1400001452, text = "álbum", correct = true, audioSrc = "asset:///audio/es/vocab_aalbum.ogg")
            }
            challenge(id = 520000725, lessonId = 12046, type = ChallengeType.INTRO, question = "ceremony", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("ceremonia"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ceremonia")) {
                option(id = 1400001453, text = "ceremonia", correct = true, audioSrc = "asset:///audio/es/vocab_ceremonia.ogg")
            }
            challenge(id = 520000726, lessonId = 12046, type = ChallengeType.INTRO, question = "effort", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("esfuerzo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("esfuerzo")) {
                option(id = 1400001454, text = "esfuerzo", correct = true, audioSrc = "asset:///audio/es/vocab_esfuerzo.ogg")
            }
            challenge(id = 520000727, lessonId = 12046, type = ChallengeType.SELECT, question = "Which word means 'satisfied'?", orderIndex = 8) {
                option(id = 1400001455, text = "satisfecho", correct = true, audioSrc = "asset:///audio/es/vocab_satisfecho.ogg")
                option(id = 1400001456, text = "empleado", correct = false, audioSrc = "asset:///audio/es/vocab_empleado.ogg")
                option(id = 1400001457, text = "jefa", correct = false, audioSrc = "asset:///audio/es/vocab_jefa.ogg")
            }
            challenge(id = 520000728, lessonId = 12046, type = ChallengeType.SELECT, question = "Which word means 'boss (female)'?", orderIndex = 9) {
                option(id = 1400001458, text = "empleada", correct = false, audioSrc = "asset:///audio/es/vocab_empleada.ogg")
                option(id = 1400001459, text = "jefa", correct = true, audioSrc = "asset:///audio/es/vocab_jefa.ogg")
                option(id = 1400001460, text = "empleado", correct = false, audioSrc = "asset:///audio/es/vocab_empleado.ogg")
            }
            challenge(id = 520000729, lessonId = 12046, type = ChallengeType.SELECT, question = "Which word means 'employee'?", orderIndex = 10) {
                option(id = 1400001461, text = "anfitrión", correct = false, audioSrc = "asset:///audio/es/vocab_anfitrioon.ogg")
                option(id = 1400001462, text = "empleada", correct = false, audioSrc = "asset:///audio/es/vocab_empleada.ogg")
                option(id = 1400001463, text = "empleado", correct = true, audioSrc = "asset:///audio/es/vocab_empleado.ogg")
            }
            challenge(id = 520000730, lessonId = 12046, type = ChallengeType.SELECT, question = "Which word means 'employee (female)'?", orderIndex = 11) {
                option(id = 1400001464, text = "empleada", correct = true, audioSrc = "asset:///audio/es/vocab_empleada.ogg")
                option(id = 1400001465, text = "anfitrión", correct = false, audioSrc = "asset:///audio/es/vocab_anfitrioon.ogg")
                option(id = 1400001466, text = "álbum", correct = false, audioSrc = "asset:///audio/es/vocab_aalbum.ogg")
            }
            challenge(id = 520000731, lessonId = 12046, type = ChallengeType.SELECT, question = "Which word means 'host'?", orderIndex = 12) {
                option(id = 1400001467, text = "ceremonia", correct = false, audioSrc = "asset:///audio/es/vocab_ceremonia.ogg")
                option(id = 1400001468, text = "anfitrión", correct = true, audioSrc = "asset:///audio/es/vocab_anfitrioon.ogg")
                option(id = 1400001469, text = "álbum", correct = false, audioSrc = "asset:///audio/es/vocab_aalbum.ogg")
            }
            challenge(id = 520000732, lessonId = 12046, type = ChallengeType.SELECT, question = "Which noun names a collection of recorded songs or mounted photographs?", orderIndex = 13) {
                option(id = 1400001470, text = "ceremonia", correct = false, audioSrc = "asset:///audio/es/vocab_ceremonia.ogg")
                option(id = 1400001471, text = "esfuerzo", correct = false, audioSrc = "asset:///audio/es/vocab_esfuerzo.ogg")
                option(id = 1400001472, text = "álbum", correct = true, audioSrc = "asset:///audio/es/vocab_aalbum.ogg")
            }
            challenge(id = 520000733, lessonId = 12046, type = ChallengeType.SELECT, question = "Which word means 'ceremony'?", orderIndex = 14) {
                option(id = 1400001473, text = "ceremonia", correct = true, audioSrc = "asset:///audio/es/vocab_ceremonia.ogg")
                option(id = 1400001474, text = "esfuerzo", correct = false, audioSrc = "asset:///audio/es/vocab_esfuerzo.ogg")
                option(id = 1400001475, text = "satisfecho", correct = false, audioSrc = "asset:///audio/es/vocab_satisfecho.ogg")
            }
            challenge(id = 520000734, lessonId = 12046, type = ChallengeType.SELECT, question = "Which word means 'effort'?", orderIndex = 15) {
                option(id = 1400001476, text = "jefa", correct = false, audioSrc = "asset:///audio/es/vocab_jefa.ogg")
                option(id = 1400001477, text = "esfuerzo", correct = true, audioSrc = "asset:///audio/es/vocab_esfuerzo.ogg")
                option(id = 1400001478, text = "satisfecho", correct = false, audioSrc = "asset:///audio/es/vocab_satisfecho.ogg")
            }
            challenge(id = 520000735, lessonId = 12047, type = ChallengeType.INTRO, question = "sentence", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("frase"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("frase")) {
                option(id = 1400001479, text = "frase", correct = true, audioSrc = "asset:///audio/es/vocab_frase.ogg")
            }
            challenge(id = 520000736, lessonId = 12047, type = ChallengeType.INTRO, question = "affection", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("cariño"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cariño")) {
                option(id = 1400001480, text = "cariño", correct = true, audioSrc = "asset:///audio/es/vocab_carinno.ogg")
            }
            challenge(id = 520000737, lessonId = 12047, type = ChallengeType.INTRO, question = "gratitude", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("agradecimiento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("agradecimiento")) {
                option(id = 1400001481, text = "agradecimiento", correct = true, audioSrc = "asset:///audio/es/vocab_agradecimiento.ogg")
            }
            challenge(id = 520000738, lessonId = 12047, type = ChallengeType.INTRO, question = "activity", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("actividad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("actividad")) {
                option(id = 1400001482, text = "actividad", correct = true, audioSrc = "asset:///audio/es/vocab_actividad.ogg")
            }
            challenge(id = 520000739, lessonId = 12047, type = ChallengeType.INTRO, question = "cultural", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("cultural"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cultural")) {
                option(id = 1400001483, text = "cultural", correct = true, audioSrc = "asset:///audio/es/vocab_cultural.ogg")
            }
            challenge(id = 520000740, lessonId = 12047, type = ChallengeType.INTRO, question = "local", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("local"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("local")) {
                option(id = 1400001484, text = "local", correct = true, audioSrc = "asset:///audio/es/vocab_local.ogg")
            }
            challenge(id = 520000741, lessonId = 12047, type = ChallengeType.INTRO, question = "tourism", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("turismo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("turismo")) {
                option(id = 1400001485, text = "turismo", correct = true, audioSrc = "asset:///audio/es/vocab_turismo.ogg")
            }
            challenge(id = 520000742, lessonId = 12047, type = ChallengeType.INTRO, question = "typical", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("típico"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("típico")) {
                option(id = 1400001486, text = "típico", correct = true, audioSrc = "asset:///audio/es/vocab_tiipico.ogg")
            }
            challenge(id = 520000743, lessonId = 12047, type = ChallengeType.SELECT, question = "Which word means 'sentence'?", orderIndex = 8) {
                option(id = 1400001487, text = "frase", correct = true, audioSrc = "asset:///audio/es/vocab_frase.ogg")
                option(id = 1400001488, text = "agradecimiento", correct = false, audioSrc = "asset:///audio/es/vocab_agradecimiento.ogg")
                option(id = 1400001489, text = "cariño", correct = false, audioSrc = "asset:///audio/es/vocab_carinno.ogg")
            }
            challenge(id = 520000744, lessonId = 12047, type = ChallengeType.SELECT, question = "Which word means 'affection'?", orderIndex = 9) {
                option(id = 1400001490, text = "actividad", correct = false, audioSrc = "asset:///audio/es/vocab_actividad.ogg")
                option(id = 1400001491, text = "cariño", correct = true, audioSrc = "asset:///audio/es/vocab_carinno.ogg")
                option(id = 1400001492, text = "agradecimiento", correct = false, audioSrc = "asset:///audio/es/vocab_agradecimiento.ogg")
            }
            challenge(id = 520000745, lessonId = 12047, type = ChallengeType.SELECT, question = "Which word means 'gratitude'?", orderIndex = 10) {
                option(id = 1400001493, text = "actividad", correct = false, audioSrc = "asset:///audio/es/vocab_actividad.ogg")
                option(id = 1400001494, text = "cultural", correct = false, audioSrc = "asset:///audio/es/vocab_cultural.ogg")
                option(id = 1400001495, text = "agradecimiento", correct = true, audioSrc = "asset:///audio/es/vocab_agradecimiento.ogg")
            }
            challenge(id = 520000746, lessonId = 12047, type = ChallengeType.SELECT, question = "Which word means 'activity'?", orderIndex = 11) {
                option(id = 1400001496, text = "actividad", correct = true, audioSrc = "asset:///audio/es/vocab_actividad.ogg")
                option(id = 1400001497, text = "cultural", correct = false, audioSrc = "asset:///audio/es/vocab_cultural.ogg")
                option(id = 1400001498, text = "local", correct = false, audioSrc = "asset:///audio/es/vocab_local.ogg")
            }
            challenge(id = 520000747, lessonId = 12047, type = ChallengeType.SELECT, question = "Which adjective relates to the arts, customs, and traditions of a society?", orderIndex = 12) {
                option(id = 1400001499, text = "local", correct = false, audioSrc = "asset:///audio/es/vocab_local.ogg")
                option(id = 1400001500, text = "cultural", correct = true, audioSrc = "asset:///audio/es/vocab_cultural.ogg")
                option(id = 1400001501, text = "turismo", correct = false, audioSrc = "asset:///audio/es/vocab_turismo.ogg")
            }
            challenge(id = 520000748, lessonId = 12047, type = ChallengeType.SELECT, question = "Which adjective refers to a nearby neighbourhood, town, or specific area?", orderIndex = 13) {
                option(id = 1400001502, text = "turismo", correct = false, audioSrc = "asset:///audio/es/vocab_turismo.ogg")
                option(id = 1400001503, text = "típico", correct = false, audioSrc = "asset:///audio/es/vocab_tiipico.ogg")
                option(id = 1400001504, text = "local", correct = true, audioSrc = "asset:///audio/es/vocab_local.ogg")
            }
            challenge(id = 520000749, lessonId = 12047, type = ChallengeType.SELECT, question = "Which word means 'tourism'?", orderIndex = 14) {
                option(id = 1400001505, text = "turismo", correct = true, audioSrc = "asset:///audio/es/vocab_turismo.ogg")
                option(id = 1400001506, text = "frase", correct = false, audioSrc = "asset:///audio/es/vocab_frase.ogg")
                option(id = 1400001507, text = "típico", correct = false, audioSrc = "asset:///audio/es/vocab_tiipico.ogg")
            }
            challenge(id = 520000750, lessonId = 12047, type = ChallengeType.SELECT, question = "Which word means 'typical'?", orderIndex = 15) {
                option(id = 1400001508, text = "cariño", correct = false, audioSrc = "asset:///audio/es/vocab_carinno.ogg")
                option(id = 1400001509, text = "típico", correct = true, audioSrc = "asset:///audio/es/vocab_tiipico.ogg")
                option(id = 1400001510, text = "frase", correct = false, audioSrc = "asset:///audio/es/vocab_frase.ogg")
            }
            challenge(id = 520000751, lessonId = 12048, type = ChallengeType.INTRO, question = "unforgettable", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("inolvidable"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("inolvidable")) {
                option(id = 1400001511, text = "inolvidable", correct = true, audioSrc = "asset:///audio/es/vocab_inolvidable.ogg")
            }
            challenge(id = 520000752, lessonId = 12048, type = ChallengeType.INTRO, question = "craftsmanship", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("artesanía"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("artesanía")) {
                option(id = 1400001512, text = "artesanía", correct = true, audioSrc = "asset:///audio/es/vocab_artesaniia.ogg")
            }
            challenge(id = 520000753, lessonId = 12048, type = ChallengeType.INTRO, question = "town hall", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("ayuntamiento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ayuntamiento")) {
                option(id = 1400001513, text = "ayuntamiento", correct = true, audioSrc = "asset:///audio/es/vocab_ayuntamiento.ogg")
            }
            challenge(id = 520000754, lessonId = 12048, type = ChallengeType.INTRO, question = "mayor", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("alcalde"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alcalde")) {
                option(id = 1400001514, text = "alcalde", correct = true, audioSrc = "asset:///audio/es/vocab_alcalde.ogg")
            }
            challenge(id = 520000755, lessonId = 12048, type = ChallengeType.INTRO, question = "architect", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("arquitecto"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("arquitecto")) {
                option(id = 1400001515, text = "arquitecto", correct = true, audioSrc = "asset:///audio/es/vocab_arquitecto.ogg")
            }
            challenge(id = 520000756, lessonId = 12048, type = ChallengeType.INTRO, question = "architect (female)", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("arquitecta"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("arquitecta")) {
                option(id = 1400001516, text = "arquitecta", correct = true, audioSrc = "asset:///audio/es/vocab_arquitecta.ogg")
            }
            challenge(id = 520000757, lessonId = 12048, type = ChallengeType.INTRO, question = "homemade", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("casero"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("casero")) {
                option(id = 1400001517, text = "casero", correct = true, audioSrc = "asset:///audio/es/vocab_casero.ogg")
            }
            challenge(id = 520000758, lessonId = 12048, type = ChallengeType.INTRO, question = "jam", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("mermelada"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mermelada")) {
                option(id = 1400001518, text = "mermelada", correct = true, audioSrc = "asset:///audio/es/vocab_mermelada.ogg")
            }
            challenge(id = 520000759, lessonId = 12048, type = ChallengeType.SELECT, question = "Which word means 'unforgettable'?", orderIndex = 8) {
                option(id = 1400001519, text = "inolvidable", correct = true, audioSrc = "asset:///audio/es/vocab_inolvidable.ogg")
                option(id = 1400001520, text = "artesanía", correct = false, audioSrc = "asset:///audio/es/vocab_artesaniia.ogg")
                option(id = 1400001521, text = "ayuntamiento", correct = false, audioSrc = "asset:///audio/es/vocab_ayuntamiento.ogg")
            }
            challenge(id = 520000760, lessonId = 12048, type = ChallengeType.SELECT, question = "Which word means 'craftsmanship'?", orderIndex = 9) {
                option(id = 1400001522, text = "alcalde", correct = false, audioSrc = "asset:///audio/es/vocab_alcalde.ogg")
                option(id = 1400001523, text = "artesanía", correct = true, audioSrc = "asset:///audio/es/vocab_artesaniia.ogg")
                option(id = 1400001524, text = "ayuntamiento", correct = false, audioSrc = "asset:///audio/es/vocab_ayuntamiento.ogg")
            }
            challenge(id = 520000761, lessonId = 12048, type = ChallengeType.SELECT, question = "Which word means 'town hall'?", orderIndex = 10) {
                option(id = 1400001525, text = "alcalde", correct = false, audioSrc = "asset:///audio/es/vocab_alcalde.ogg")
                option(id = 1400001526, text = "arquitecto", correct = false, audioSrc = "asset:///audio/es/vocab_arquitecto.ogg")
                option(id = 1400001527, text = "ayuntamiento", correct = true, audioSrc = "asset:///audio/es/vocab_ayuntamiento.ogg")
            }
            challenge(id = 520000762, lessonId = 12048, type = ChallengeType.SELECT, question = "Which word means 'mayor'?", orderIndex = 11) {
                option(id = 1400001528, text = "alcalde", correct = true, audioSrc = "asset:///audio/es/vocab_alcalde.ogg")
                option(id = 1400001529, text = "arquitecta", correct = false, audioSrc = "asset:///audio/es/vocab_arquitecta.ogg")
                option(id = 1400001530, text = "arquitecto", correct = false, audioSrc = "asset:///audio/es/vocab_arquitecto.ogg")
            }
            challenge(id = 520000763, lessonId = 12048, type = ChallengeType.SELECT, question = "Which word means 'architect'?", orderIndex = 12) {
                option(id = 1400001531, text = "arquitecta", correct = false, audioSrc = "asset:///audio/es/vocab_arquitecta.ogg")
                option(id = 1400001532, text = "arquitecto", correct = true, audioSrc = "asset:///audio/es/vocab_arquitecto.ogg")
                option(id = 1400001533, text = "casero", correct = false, audioSrc = "asset:///audio/es/vocab_casero.ogg")
            }
            challenge(id = 520000764, lessonId = 12048, type = ChallengeType.SELECT, question = "Which word means 'architect (female)'?", orderIndex = 13) {
                option(id = 1400001534, text = "casero", correct = false, audioSrc = "asset:///audio/es/vocab_casero.ogg")
                option(id = 1400001535, text = "mermelada", correct = false, audioSrc = "asset:///audio/es/vocab_mermelada.ogg")
                option(id = 1400001536, text = "arquitecta", correct = true, audioSrc = "asset:///audio/es/vocab_arquitecta.ogg")
            }
            challenge(id = 520000765, lessonId = 12048, type = ChallengeType.SELECT, question = "Which word means 'homemade'?", orderIndex = 14) {
                option(id = 1400001537, text = "casero", correct = true, audioSrc = "asset:///audio/es/vocab_casero.ogg")
                option(id = 1400001538, text = "inolvidable", correct = false, audioSrc = "asset:///audio/es/vocab_inolvidable.ogg")
                option(id = 1400001539, text = "mermelada", correct = false, audioSrc = "asset:///audio/es/vocab_mermelada.ogg")
            }
            challenge(id = 520000766, lessonId = 12048, type = ChallengeType.SELECT, question = "Which word means 'jam'?", orderIndex = 15) {
                option(id = 1400001540, text = "artesanía", correct = false, audioSrc = "asset:///audio/es/vocab_artesaniia.ogg")
                option(id = 1400001541, text = "mermelada", correct = true, audioSrc = "asset:///audio/es/vocab_mermelada.ogg")
                option(id = 1400001542, text = "inolvidable", correct = false, audioSrc = "asset:///audio/es/vocab_inolvidable.ogg")
            }
            challenge(id = 520000767, lessonId = 12049, type = ChallengeType.INTRO, question = "jar", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("tarro"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tarro")) {
                option(id = 1400001543, text = "tarro", correct = true, audioSrc = "asset:///audio/es/vocab_tarro.ogg")
            }
            challenge(id = 520000768, lessonId = 12049, type = ChallengeType.INTRO, question = "soft drink", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("refresco"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("refresco")) {
                option(id = 1400001544, text = "refresco", correct = true, audioSrc = "asset:///audio/es/vocab_refresco.ogg")
            }
            challenge(id = 520000769, lessonId = 12049, type = ChallengeType.INTRO, question = "hiking", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("senderismo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("senderismo")) {
                option(id = 1400001545, text = "senderismo", correct = true, audioSrc = "asset:///audio/es/vocab_senderismo.ogg")
            }
            challenge(id = 520000770, lessonId = 12049, type = ChallengeType.INTRO, question = "viewpoint", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("mirador"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mirador")) {
                option(id = 1400001546, text = "mirador", correct = true, audioSrc = "asset:///audio/es/vocab_mirador.ogg")
            }
            challenge(id = 520000771, lessonId = 12049, type = ChallengeType.INTRO, question = "money box", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("hucha"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("hucha")) {
                option(id = 1400001547, text = "hucha", correct = true, audioSrc = "asset:///audio/es/vocab_hucha.ogg")
            }
            challenge(id = 520000772, lessonId = 12049, type = ChallengeType.INTRO, question = "lottery", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("lotería"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("lotería")) {
                option(id = 1400001548, text = "lotería", correct = true, audioSrc = "asset:///audio/es/vocab_loteriia.ogg")
            }
            challenge(id = 520000773, lessonId = 12049, type = ChallengeType.INTRO, question = "debt", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("deuda"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("deuda")) {
                option(id = 1400001549, text = "deuda", correct = true, audioSrc = "asset:///audio/es/vocab_deuda.ogg")
            }
            challenge(id = 520000774, lessonId = 12049, type = ChallengeType.INTRO, question = "CV", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("currículum"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("currículum")) {
                option(id = 1400001550, text = "currículum", correct = true, audioSrc = "asset:///audio/es/vocab_curriiculum.ogg")
            }
            challenge(id = 520000775, lessonId = 12049, type = ChallengeType.SELECT, question = "Which word means 'jar'?", orderIndex = 8) {
                option(id = 1400001551, text = "tarro", correct = true, audioSrc = "asset:///audio/es/vocab_tarro.ogg")
                option(id = 1400001552, text = "refresco", correct = false, audioSrc = "asset:///audio/es/vocab_refresco.ogg")
                option(id = 1400001553, text = "senderismo", correct = false, audioSrc = "asset:///audio/es/vocab_senderismo.ogg")
            }
            challenge(id = 520000776, lessonId = 12049, type = ChallengeType.SELECT, question = "Which word means 'soft drink'?", orderIndex = 9) {
                option(id = 1400001554, text = "mirador", correct = false, audioSrc = "asset:///audio/es/vocab_mirador.ogg")
                option(id = 1400001555, text = "refresco", correct = true, audioSrc = "asset:///audio/es/vocab_refresco.ogg")
                option(id = 1400001556, text = "senderismo", correct = false, audioSrc = "asset:///audio/es/vocab_senderismo.ogg")
            }
            challenge(id = 520000777, lessonId = 12049, type = ChallengeType.SELECT, question = "Which word means 'hiking'?", orderIndex = 10) {
                option(id = 1400001557, text = "hucha", correct = false, audioSrc = "asset:///audio/es/vocab_hucha.ogg")
                option(id = 1400001558, text = "mirador", correct = false, audioSrc = "asset:///audio/es/vocab_mirador.ogg")
                option(id = 1400001559, text = "senderismo", correct = true, audioSrc = "asset:///audio/es/vocab_senderismo.ogg")
            }
            challenge(id = 520000778, lessonId = 12049, type = ChallengeType.SELECT, question = "Which word means 'viewpoint'?", orderIndex = 11) {
                option(id = 1400001560, text = "mirador", correct = true, audioSrc = "asset:///audio/es/vocab_mirador.ogg")
                option(id = 1400001561, text = "hucha", correct = false, audioSrc = "asset:///audio/es/vocab_hucha.ogg")
                option(id = 1400001562, text = "lotería", correct = false, audioSrc = "asset:///audio/es/vocab_loteriia.ogg")
            }
            challenge(id = 520000779, lessonId = 12049, type = ChallengeType.SELECT, question = "Which word means 'money box'?", orderIndex = 12) {
                option(id = 1400001563, text = "deuda", correct = false, audioSrc = "asset:///audio/es/vocab_deuda.ogg")
                option(id = 1400001564, text = "hucha", correct = true, audioSrc = "asset:///audio/es/vocab_hucha.ogg")
                option(id = 1400001565, text = "lotería", correct = false, audioSrc = "asset:///audio/es/vocab_loteriia.ogg")
            }
            challenge(id = 520000780, lessonId = 12049, type = ChallengeType.SELECT, question = "Which word means 'lottery'?", orderIndex = 13) {
                option(id = 1400001566, text = "currículum", correct = false, audioSrc = "asset:///audio/es/vocab_curriiculum.ogg")
                option(id = 1400001567, text = "deuda", correct = false, audioSrc = "asset:///audio/es/vocab_deuda.ogg")
                option(id = 1400001568, text = "lotería", correct = true, audioSrc = "asset:///audio/es/vocab_loteriia.ogg")
            }
            challenge(id = 520000781, lessonId = 12049, type = ChallengeType.SELECT, question = "Which word means 'debt'?", orderIndex = 14) {
                option(id = 1400001569, text = "deuda", correct = true, audioSrc = "asset:///audio/es/vocab_deuda.ogg")
                option(id = 1400001570, text = "currículum", correct = false, audioSrc = "asset:///audio/es/vocab_curriiculum.ogg")
                option(id = 1400001571, text = "tarro", correct = false, audioSrc = "asset:///audio/es/vocab_tarro.ogg")
            }
            challenge(id = 520000782, lessonId = 12049, type = ChallengeType.SELECT, question = "Which word means 'CV'?", orderIndex = 15) {
                option(id = 1400001572, text = "refresco", correct = false, audioSrc = "asset:///audio/es/vocab_refresco.ogg")
                option(id = 1400001573, text = "currículum", correct = true, audioSrc = "asset:///audio/es/vocab_curriiculum.ogg")
                option(id = 1400001574, text = "tarro", correct = false, audioSrc = "asset:///audio/es/vocab_tarro.ogg")
            }
            challenge(id = 520000783, lessonId = 12050, type = ChallengeType.INTRO, question = "candidate", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("candidato"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("candidato")) {
                option(id = 1400001575, text = "candidato", correct = true, audioSrc = "asset:///audio/es/vocab_candidato.ogg")
            }
            challenge(id = 520000784, lessonId = 12050, type = ChallengeType.INTRO, question = "room", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("sala"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sala")) {
                option(id = 1400001576, text = "sala", correct = true, audioSrc = "asset:///audio/es/vocab_sala.ogg")
            }
            challenge(id = 520000785, lessonId = 12050, type = ChallengeType.INTRO, question = "resource", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("recurso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("recurso")) {
                option(id = 1400001577, text = "recurso", correct = true, audioSrc = "asset:///audio/es/vocab_recurso.ogg")
            }
            challenge(id = 520000786, lessonId = 12050, type = ChallengeType.INTRO, question = "file", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("archivo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("archivo")) {
                option(id = 1400001578, text = "archivo", correct = true, audioSrc = "asset:///audio/es/vocab_archivo.ogg")
            }
            challenge(id = 520000787, lessonId = 12050, type = ChallengeType.INTRO, question = "perhaps", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("acaso"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("acaso")) {
                option(id = 1400001579, text = "acaso", correct = true, audioSrc = "asset:///audio/es/vocab_acaso.ogg")
            }
            challenge(id = 520000788, lessonId = 12050, type = ChallengeType.INTRO, question = "finally", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("finalmente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("finalmente")) {
                option(id = 1400001580, text = "finalmente", correct = true, audioSrc = "asset:///audio/es/vocab_finalmente.ogg")
            }
            challenge(id = 520000789, lessonId = 12050, type = ChallengeType.INTRO, question = "normally", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("normalmente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("normalmente")) {
                option(id = 1400001581, text = "normalmente", correct = true, audioSrc = "asset:///audio/es/vocab_normalmente.ogg")
            }
            challenge(id = 520000790, lessonId = 12050, type = ChallengeType.INTRO, question = "simply", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("simplemente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("simplemente")) {
                option(id = 1400001582, text = "simplemente", correct = true, audioSrc = "asset:///audio/es/vocab_simplemente.ogg")
            }
            challenge(id = 520000791, lessonId = 12050, type = ChallengeType.SELECT, question = "Which word means 'candidate'?", orderIndex = 8) {
                option(id = 1400001583, text = "candidato", correct = true, audioSrc = "asset:///audio/es/vocab_candidato.ogg")
                option(id = 1400001584, text = "recurso", correct = false, audioSrc = "asset:///audio/es/vocab_recurso.ogg")
                option(id = 1400001585, text = "sala", correct = false, audioSrc = "asset:///audio/es/vocab_sala.ogg")
            }
            challenge(id = 520000792, lessonId = 12050, type = ChallengeType.SELECT, question = "Which word means 'room'?", orderIndex = 9) {
                option(id = 1400001586, text = "archivo", correct = false, audioSrc = "asset:///audio/es/vocab_archivo.ogg")
                option(id = 1400001587, text = "sala", correct = true, audioSrc = "asset:///audio/es/vocab_sala.ogg")
                option(id = 1400001588, text = "recurso", correct = false, audioSrc = "asset:///audio/es/vocab_recurso.ogg")
            }
            challenge(id = 520000793, lessonId = 12050, type = ChallengeType.SELECT, question = "Which word means 'resource'?", orderIndex = 10) {
                option(id = 1400001589, text = "acaso", correct = false, audioSrc = "asset:///audio/es/vocab_acaso.ogg")
                option(id = 1400001590, text = "archivo", correct = false, audioSrc = "asset:///audio/es/vocab_archivo.ogg")
                option(id = 1400001591, text = "recurso", correct = true, audioSrc = "asset:///audio/es/vocab_recurso.ogg")
            }
            challenge(id = 520000794, lessonId = 12050, type = ChallengeType.SELECT, question = "Which word means 'file'?", orderIndex = 11) {
                option(id = 1400001592, text = "archivo", correct = true, audioSrc = "asset:///audio/es/vocab_archivo.ogg")
                option(id = 1400001593, text = "acaso", correct = false, audioSrc = "asset:///audio/es/vocab_acaso.ogg")
                option(id = 1400001594, text = "finalmente", correct = false, audioSrc = "asset:///audio/es/vocab_finalmente.ogg")
            }
            challenge(id = 520000795, lessonId = 12050, type = ChallengeType.SELECT, question = "Which word means 'perhaps'?", orderIndex = 12) {
                option(id = 1400001595, text = "finalmente", correct = false, audioSrc = "asset:///audio/es/vocab_finalmente.ogg")
                option(id = 1400001596, text = "acaso", correct = true, audioSrc = "asset:///audio/es/vocab_acaso.ogg")
                option(id = 1400001597, text = "normalmente", correct = false, audioSrc = "asset:///audio/es/vocab_normalmente.ogg")
            }
            challenge(id = 520000796, lessonId = 12050, type = ChallengeType.SELECT, question = "Which word means 'finally'?", orderIndex = 13) {
                option(id = 1400001598, text = "normalmente", correct = false, audioSrc = "asset:///audio/es/vocab_normalmente.ogg")
                option(id = 1400001599, text = "simplemente", correct = false, audioSrc = "asset:///audio/es/vocab_simplemente.ogg")
                option(id = 1400001600, text = "finalmente", correct = true, audioSrc = "asset:///audio/es/vocab_finalmente.ogg")
            }
            challenge(id = 520000797, lessonId = 12050, type = ChallengeType.SELECT, question = "Which word means 'normally'?", orderIndex = 14) {
                option(id = 1400001601, text = "normalmente", correct = true, audioSrc = "asset:///audio/es/vocab_normalmente.ogg")
                option(id = 1400001602, text = "candidato", correct = false, audioSrc = "asset:///audio/es/vocab_candidato.ogg")
                option(id = 1400001603, text = "simplemente", correct = false, audioSrc = "asset:///audio/es/vocab_simplemente.ogg")
            }
            challenge(id = 520000798, lessonId = 12050, type = ChallengeType.SELECT, question = "Which word means 'simply'?", orderIndex = 15) {
                option(id = 1400001604, text = "candidato", correct = false, audioSrc = "asset:///audio/es/vocab_candidato.ogg")
                option(id = 1400001605, text = "simplemente", correct = true, audioSrc = "asset:///audio/es/vocab_simplemente.ogg")
                option(id = 1400001606, text = "sala", correct = false, audioSrc = "asset:///audio/es/vocab_sala.ogg")
            }
            challenge(id = 520000799, lessonId = 12051, type = ChallengeType.INTRO, question = "urgent", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("urgente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("urgente")) {
                option(id = 1400001607, text = "urgente", correct = true, audioSrc = "asset:///audio/es/vocab_urgente.ogg")
            }
            challenge(id = 520000800, lessonId = 12051, type = ChallengeType.INTRO, question = "to replace", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("sustituir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("sustituir")) {
                option(id = 1400001608, text = "sustituir", correct = true, audioSrc = "asset:///audio/es/vocab_sustituir.ogg")
            }
            challenge(id = 520000801, lessonId = 12051, type = ChallengeType.INTRO, question = "break", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("recreo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("recreo")) {
                option(id = 1400001609, text = "recreo", correct = true, audioSrc = "asset:///audio/es/vocab_recreo.ogg")
            }
            challenge(id = 520000802, lessonId = 12051, type = ChallengeType.INTRO, question = "to worry", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("preocupar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("preocupar")) {
                option(id = 1400001610, text = "preocupar", correct = true, audioSrc = "asset:///audio/es/vocab_preocupar.ogg")
            }
            challenge(id = 520000803, lessonId = 12051, type = ChallengeType.INTRO, question = "embargo (in sin embargo)", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("embargo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("embargo")) {
                option(id = 1400001611, text = "embargo", correct = true, audioSrc = "asset:///audio/es/vocab_embargo.ogg")
            }
            challenge(id = 520000804, lessonId = 12051, type = ChallengeType.INTRO, question = "fact / done", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("hecho"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("hecho")) {
                option(id = 1400001612, text = "hecho", correct = true, audioSrc = "asset:///audio/es/vocab_hecho.ogg")
            }
            challenge(id = 520000805, lessonId = 12051, type = ChallengeType.INTRO, question = "to leave / divide", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("partir"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("partir")) {
                option(id = 1400001613, text = "partir", correct = true, audioSrc = "asset:///audio/es/vocab_partir.ogg")
            }
            challenge(id = 520000806, lessonId = 12051, type = ChallengeType.INTRO, question = "such", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("tal"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tal")) {
                option(id = 1400001614, text = "tal", correct = true, audioSrc = "asset:///audio/es/vocab_tal.ogg")
            }
            challenge(id = 520000807, lessonId = 12051, type = ChallengeType.SELECT, question = "Which word means 'urgent'?", orderIndex = 8) {
                option(id = 1400001615, text = "urgente", correct = true, audioSrc = "asset:///audio/es/vocab_urgente.ogg")
                option(id = 1400001616, text = "recreo", correct = false, audioSrc = "asset:///audio/es/vocab_recreo.ogg")
                option(id = 1400001617, text = "sustituir", correct = false, audioSrc = "asset:///audio/es/vocab_sustituir.ogg")
            }
            challenge(id = 520000808, lessonId = 12051, type = ChallengeType.SELECT, question = "Which word means 'to replace'?", orderIndex = 9) {
                option(id = 1400001618, text = "preocupar", correct = false, audioSrc = "asset:///audio/es/vocab_preocupar.ogg")
                option(id = 1400001619, text = "sustituir", correct = true, audioSrc = "asset:///audio/es/vocab_sustituir.ogg")
                option(id = 1400001620, text = "recreo", correct = false, audioSrc = "asset:///audio/es/vocab_recreo.ogg")
            }
            challenge(id = 520000809, lessonId = 12051, type = ChallengeType.SELECT, question = "Which word means 'break'?", orderIndex = 10) {
                option(id = 1400001621, text = "embargo", correct = false, audioSrc = "asset:///audio/es/vocab_embargo.ogg")
                option(id = 1400001622, text = "preocupar", correct = false, audioSrc = "asset:///audio/es/vocab_preocupar.ogg")
                option(id = 1400001623, text = "recreo", correct = true, audioSrc = "asset:///audio/es/vocab_recreo.ogg")
            }
            challenge(id = 520000810, lessonId = 12051, type = ChallengeType.SELECT, question = "Which word means 'to worry'?", orderIndex = 11) {
                option(id = 1400001624, text = "preocupar", correct = true, audioSrc = "asset:///audio/es/vocab_preocupar.ogg")
                option(id = 1400001625, text = "embargo", correct = false, audioSrc = "asset:///audio/es/vocab_embargo.ogg")
                option(id = 1400001626, text = "hecho", correct = false, audioSrc = "asset:///audio/es/vocab_hecho.ogg")
            }
            challenge(id = 520000811, lessonId = 12051, type = ChallengeType.SELECT, question = "Which noun is used in 'sin ___' to mean 'however' or 'nevertheless'?", orderIndex = 12) {
                option(id = 1400001627, text = "hecho", correct = false, audioSrc = "asset:///audio/es/vocab_hecho.ogg")
                option(id = 1400001628, text = "embargo", correct = true, audioSrc = "asset:///audio/es/vocab_embargo.ogg")
                option(id = 1400001629, text = "partir", correct = false, audioSrc = "asset:///audio/es/vocab_partir.ogg")
            }
            challenge(id = 520000812, lessonId = 12051, type = ChallengeType.SELECT, question = "Which word means 'fact / done'?", orderIndex = 13) {
                option(id = 1400001630, text = "partir", correct = false, audioSrc = "asset:///audio/es/vocab_partir.ogg")
                option(id = 1400001631, text = "tal", correct = false, audioSrc = "asset:///audio/es/vocab_tal.ogg")
                option(id = 1400001632, text = "hecho", correct = true, audioSrc = "asset:///audio/es/vocab_hecho.ogg")
            }
            challenge(id = 520000813, lessonId = 12051, type = ChallengeType.SELECT, question = "Which word means 'to leave / divide'?", orderIndex = 14) {
                option(id = 1400001633, text = "partir", correct = true, audioSrc = "asset:///audio/es/vocab_partir.ogg")
                option(id = 1400001634, text = "tal", correct = false, audioSrc = "asset:///audio/es/vocab_tal.ogg")
                option(id = 1400001635, text = "urgente", correct = false, audioSrc = "asset:///audio/es/vocab_urgente.ogg")
            }
            challenge(id = 520000814, lessonId = 12051, type = ChallengeType.SELECT, question = "Which word means 'such'?", orderIndex = 15) {
                option(id = 1400001636, text = "sustituir", correct = false, audioSrc = "asset:///audio/es/vocab_sustituir.ogg")
                option(id = 1400001637, text = "tal", correct = true, audioSrc = "asset:///audio/es/vocab_tal.ogg")
                option(id = 1400001638, text = "urgente", correct = false, audioSrc = "asset:///audio/es/vocab_urgente.ogg")
            }
            challenge(id = 520000815, lessonId = 12052, type = ChallengeType.INTRO, question = "several", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("varios"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("varios")) {
                option(id = 1400001639, text = "varios", correct = true, audioSrc = "asset:///audio/es/vocab_varios.ogg")
            }
            challenge(id = 520000816, lessonId = 12052, type = ChallengeType.INTRO, question = "small / frequent", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("menudo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("menudo")) {
                option(id = 1400001640, text = "menudo", correct = true, audioSrc = "asset:///audio/es/vocab_menudo.ogg")
            }
            challenge(id = 520000817, lessonId = 12052, type = ChallengeType.INTRO, question = "painter", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("pintor"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("pintor")) {
                option(id = 1400001641, text = "pintor", correct = true, audioSrc = "asset:///audio/es/vocab_pintor.ogg")
            }
            challenge(id = 520000818, lessonId = 12052, type = ChallengeType.INTRO, question = "director (female)", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("directora"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("directora")) {
                option(id = 1400001642, text = "directora", correct = true, audioSrc = "asset:///audio/es/vocab_directora.ogg")
            }
            challenge(id = 520000819, lessonId = 12052, type = ChallengeType.INTRO, question = "search", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("búsqueda"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("búsqueda")) {
                option(id = 1400001643, text = "búsqueda", correct = true, audioSrc = "asset:///audio/es/vocab_buusqueda.ogg")
            }
            challenge(id = 520000820, lessonId = 12052, type = ChallengeType.INTRO, question = "curiosity", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("curiosidad"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("curiosidad")) {
                option(id = 1400001644, text = "curiosidad", correct = true, audioSrc = "asset:///audio/es/vocab_curiosidad.ogg")
            }
            challenge(id = 520000821, lessonId = 12052, type = ChallengeType.INTRO, question = "historian", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("historiador"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("historiador")) {
                option(id = 1400001645, text = "historiador", correct = true, audioSrc = "asset:///audio/es/vocab_historiador.ogg")
            }
            challenge(id = 520000822, lessonId = 12052, type = ChallengeType.INTRO, question = "visitor", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("visitante"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("visitante")) {
                option(id = 1400001646, text = "visitante", correct = true, audioSrc = "asset:///audio/es/vocab_visitante.ogg")
            }
            challenge(id = 520000823, lessonId = 12052, type = ChallengeType.SELECT, question = "Which word means 'several'?", orderIndex = 8) {
                option(id = 1400001647, text = "varios", correct = true, audioSrc = "asset:///audio/es/vocab_varios.ogg")
                option(id = 1400001648, text = "menudo", correct = false, audioSrc = "asset:///audio/es/vocab_menudo.ogg")
                option(id = 1400001649, text = "pintor", correct = false, audioSrc = "asset:///audio/es/vocab_pintor.ogg")
            }
            challenge(id = 520000824, lessonId = 12052, type = ChallengeType.SELECT, question = "Which word means 'small / frequent'?", orderIndex = 9) {
                option(id = 1400001650, text = "directora", correct = false, audioSrc = "asset:///audio/es/vocab_directora.ogg")
                option(id = 1400001651, text = "menudo", correct = true, audioSrc = "asset:///audio/es/vocab_menudo.ogg")
                option(id = 1400001652, text = "pintor", correct = false, audioSrc = "asset:///audio/es/vocab_pintor.ogg")
            }
            challenge(id = 520000825, lessonId = 12052, type = ChallengeType.SELECT, question = "Which word means 'painter'?", orderIndex = 10) {
                option(id = 1400001653, text = "búsqueda", correct = false, audioSrc = "asset:///audio/es/vocab_buusqueda.ogg")
                option(id = 1400001654, text = "directora", correct = false, audioSrc = "asset:///audio/es/vocab_directora.ogg")
                option(id = 1400001655, text = "pintor", correct = true, audioSrc = "asset:///audio/es/vocab_pintor.ogg")
            }
            challenge(id = 520000826, lessonId = 12052, type = ChallengeType.SELECT, question = "Which word means 'director (female)'?", orderIndex = 11) {
                option(id = 1400001656, text = "directora", correct = true, audioSrc = "asset:///audio/es/vocab_directora.ogg")
                option(id = 1400001657, text = "búsqueda", correct = false, audioSrc = "asset:///audio/es/vocab_buusqueda.ogg")
                option(id = 1400001658, text = "curiosidad", correct = false, audioSrc = "asset:///audio/es/vocab_curiosidad.ogg")
            }
            challenge(id = 520000827, lessonId = 12052, type = ChallengeType.SELECT, question = "Which word means 'search'?", orderIndex = 12) {
                option(id = 1400001659, text = "curiosidad", correct = false, audioSrc = "asset:///audio/es/vocab_curiosidad.ogg")
                option(id = 1400001660, text = "búsqueda", correct = true, audioSrc = "asset:///audio/es/vocab_buusqueda.ogg")
                option(id = 1400001661, text = "historiador", correct = false, audioSrc = "asset:///audio/es/vocab_historiador.ogg")
            }
            challenge(id = 520000828, lessonId = 12052, type = ChallengeType.SELECT, question = "Which word means 'curiosity'?", orderIndex = 13) {
                option(id = 1400001662, text = "historiador", correct = false, audioSrc = "asset:///audio/es/vocab_historiador.ogg")
                option(id = 1400001663, text = "visitante", correct = false, audioSrc = "asset:///audio/es/vocab_visitante.ogg")
                option(id = 1400001664, text = "curiosidad", correct = true, audioSrc = "asset:///audio/es/vocab_curiosidad.ogg")
            }
            challenge(id = 520000829, lessonId = 12052, type = ChallengeType.SELECT, question = "Which word means 'historian'?", orderIndex = 14) {
                option(id = 1400001665, text = "historiador", correct = true, audioSrc = "asset:///audio/es/vocab_historiador.ogg")
                option(id = 1400001666, text = "varios", correct = false, audioSrc = "asset:///audio/es/vocab_varios.ogg")
                option(id = 1400001667, text = "visitante", correct = false, audioSrc = "asset:///audio/es/vocab_visitante.ogg")
            }
            challenge(id = 520000830, lessonId = 12052, type = ChallengeType.SELECT, question = "Which word means 'visitor'?", orderIndex = 15) {
                option(id = 1400001668, text = "menudo", correct = false, audioSrc = "asset:///audio/es/vocab_menudo.ogg")
                option(id = 1400001669, text = "visitante", correct = true, audioSrc = "asset:///audio/es/vocab_visitante.ogg")
                option(id = 1400001670, text = "varios", correct = false, audioSrc = "asset:///audio/es/vocab_varios.ogg")
            }
            challenge(id = 520000831, lessonId = 12053, type = ChallengeType.INTRO, question = "volunteer", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("voluntario"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("voluntario")) {
                option(id = 1400001671, text = "voluntario", correct = true, audioSrc = "asset:///audio/es/vocab_voluntario.ogg")
            }
            challenge(id = 520000832, lessonId = 12053, type = ChallengeType.INTRO, question = "impression", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("impresión"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("impresión")) {
                option(id = 1400001672, text = "impresión", correct = true, audioSrc = "asset:///audio/es/vocab_impresioon.ogg")
            }
            challenge(id = 520000833, lessonId = 12053, type = ChallengeType.INTRO, question = "receptionist", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("recepcionista"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("recepcionista")) {
                option(id = 1400001673, text = "recepcionista", correct = true, audioSrc = "asset:///audio/es/vocab_recepcionista.ogg")
            }
            challenge(id = 520000834, lessonId = 12053, type = ChallengeType.INTRO, question = "internet", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("internet"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("internet")) {
                option(id = 1400001674, text = "internet", correct = true, audioSrc = "asset:///audio/es/vocab_internet.ogg")
            }
            challenge(id = 520000835, lessonId = 12053, type = ChallengeType.INTRO, question = "craftsman", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("artesano"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("artesano")) {
                option(id = 1400001675, text = "artesano", correct = true, audioSrc = "asset:///audio/es/vocab_artesano.ogg")
            }
            challenge(id = 520000836, lessonId = 12053, type = ChallengeType.INTRO, question = "parking", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("aparcamiento"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aparcamiento")) {
                option(id = 1400001676, text = "aparcamiento", correct = true, audioSrc = "asset:///audio/es/vocab_aparcamiento.ogg")
            }
            challenge(id = 520000837, lessonId = 12053, type = ChallengeType.INTRO, question = "marquee", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("carpa"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("carpa")) {
                option(id = 1400001677, text = "carpa", correct = true, audioSrc = "asset:///audio/es/vocab_carpa.ogg")
            }
            challenge(id = 520000838, lessonId = 12053, type = ChallengeType.INTRO, question = "region", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("comarca"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("comarca")) {
                option(id = 1400001678, text = "comarca", correct = true, audioSrc = "asset:///audio/es/vocab_comarca.ogg")
            }
            challenge(id = 520000839, lessonId = 12053, type = ChallengeType.SELECT, question = "Which word means 'volunteer'?", orderIndex = 8) {
                option(id = 1400001679, text = "voluntario", correct = true, audioSrc = "asset:///audio/es/vocab_voluntario.ogg")
                option(id = 1400001680, text = "impresión", correct = false, audioSrc = "asset:///audio/es/vocab_impresioon.ogg")
                option(id = 1400001681, text = "recepcionista", correct = false, audioSrc = "asset:///audio/es/vocab_recepcionista.ogg")
            }
            challenge(id = 520000840, lessonId = 12053, type = ChallengeType.SELECT, question = "Which word means 'impression'?", orderIndex = 9) {
                option(id = 1400001682, text = "internet", correct = false, audioSrc = "asset:///audio/es/vocab_internet.ogg")
                option(id = 1400001683, text = "impresión", correct = true, audioSrc = "asset:///audio/es/vocab_impresioon.ogg")
                option(id = 1400001684, text = "recepcionista", correct = false, audioSrc = "asset:///audio/es/vocab_recepcionista.ogg")
            }
            challenge(id = 520000841, lessonId = 12053, type = ChallengeType.SELECT, question = "Which word means 'receptionist'?", orderIndex = 10) {
                option(id = 1400001685, text = "artesano", correct = false, audioSrc = "asset:///audio/es/vocab_artesano.ogg")
                option(id = 1400001686, text = "internet", correct = false, audioSrc = "asset:///audio/es/vocab_internet.ogg")
                option(id = 1400001687, text = "recepcionista", correct = true, audioSrc = "asset:///audio/es/vocab_recepcionista.ogg")
            }
            challenge(id = 520000842, lessonId = 12053, type = ChallengeType.SELECT, question = "Which noun names the global network connecting computers worldwide?", orderIndex = 11) {
                option(id = 1400001688, text = "internet", correct = true, audioSrc = "asset:///audio/es/vocab_internet.ogg")
                option(id = 1400001689, text = "aparcamiento", correct = false, audioSrc = "asset:///audio/es/vocab_aparcamiento.ogg")
                option(id = 1400001690, text = "artesano", correct = false, audioSrc = "asset:///audio/es/vocab_artesano.ogg")
            }
            challenge(id = 520000843, lessonId = 12053, type = ChallengeType.SELECT, question = "Which word means 'craftsman'?", orderIndex = 12) {
                option(id = 1400001691, text = "aparcamiento", correct = false, audioSrc = "asset:///audio/es/vocab_aparcamiento.ogg")
                option(id = 1400001692, text = "artesano", correct = true, audioSrc = "asset:///audio/es/vocab_artesano.ogg")
                option(id = 1400001693, text = "carpa", correct = false, audioSrc = "asset:///audio/es/vocab_carpa.ogg")
            }
            challenge(id = 520000844, lessonId = 12053, type = ChallengeType.SELECT, question = "Which word means 'parking'?", orderIndex = 13) {
                option(id = 1400001694, text = "carpa", correct = false, audioSrc = "asset:///audio/es/vocab_carpa.ogg")
                option(id = 1400001695, text = "comarca", correct = false, audioSrc = "asset:///audio/es/vocab_comarca.ogg")
                option(id = 1400001696, text = "aparcamiento", correct = true, audioSrc = "asset:///audio/es/vocab_aparcamiento.ogg")
            }
            challenge(id = 520000845, lessonId = 12053, type = ChallengeType.SELECT, question = "Which word means 'marquee'?", orderIndex = 14) {
                option(id = 1400001697, text = "carpa", correct = true, audioSrc = "asset:///audio/es/vocab_carpa.ogg")
                option(id = 1400001698, text = "comarca", correct = false, audioSrc = "asset:///audio/es/vocab_comarca.ogg")
                option(id = 1400001699, text = "voluntario", correct = false, audioSrc = "asset:///audio/es/vocab_voluntario.ogg")
            }
            challenge(id = 520000846, lessonId = 12053, type = ChallengeType.SELECT, question = "Which word means 'region'?", orderIndex = 15) {
                option(id = 1400001700, text = "impresión", correct = false, audioSrc = "asset:///audio/es/vocab_impresioon.ogg")
                option(id = 1400001701, text = "comarca", correct = true, audioSrc = "asset:///audio/es/vocab_comarca.ogg")
                option(id = 1400001702, text = "voluntario", correct = false, audioSrc = "asset:///audio/es/vocab_voluntario.ogg")
            }
            challenge(id = 520000847, lessonId = 12054, type = ChallengeType.INTRO, question = "to energise", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("dinamizar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("dinamizar")) {
                option(id = 1400001703, text = "dinamizar", correct = true, audioSrc = "asset:///audio/es/vocab_dinamizar.ogg")
            }
            challenge(id = 520000848, lessonId = 12054, type = ChallengeType.INTRO, question = "gastronomy", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("gastronomía"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gastronomía")) {
                option(id = 1400001704, text = "gastronomía", correct = true, audioSrc = "asset:///audio/es/vocab_gastronomiia.ogg")
            }
            challenge(id = 520000849, lessonId = 12054, type = ChallengeType.INTRO, question = "lighting", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("iluminación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("iluminación")) {
                option(id = 1400001705, text = "iluminación", correct = true, audioSrc = "asset:///audio/es/vocab_iluminacioon.ogg")
            }
            challenge(id = 520000850, lessonId = 12054, type = ChallengeType.INTRO, question = "organiser", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("organizador"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("organizador")) {
                option(id = 1400001706, text = "organizador", correct = true, audioSrc = "asset:///audio/es/vocab_organizador.ogg")
            }
            challenge(id = 520000851, lessonId = 12054, type = ChallengeType.INTRO, question = "transport", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("transporte"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("transporte")) {
                option(id = 1400001707, text = "transporte", correct = true, audioSrc = "asset:///audio/es/vocab_transporte.ogg")
            }
            challenge(id = 520000852, lessonId = 12054, type = ChallengeType.INTRO, question = "to attract", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("atraer"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("atraer")) {
                option(id = 1400001708, text = "atraer", correct = true, audioSrc = "asset:///audio/es/vocab_atraer.ogg")
            }
            challenge(id = 520000853, lessonId = 12054, type = ChallengeType.INTRO, question = "dedicated", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("dedicado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("dedicado")) {
                option(id = 1400001709, text = "dedicado", correct = true, audioSrc = "asset:///audio/es/vocab_dedicado.ogg")
            }
            challenge(id = 520000854, lessonId = 12054, type = ChallengeType.INTRO, question = "musical", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("musical"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("musical")) {
                option(id = 1400001710, text = "musical", correct = true, audioSrc = "asset:///audio/es/vocab_musical.ogg")
            }
            challenge(id = 520000855, lessonId = 12054, type = ChallengeType.SELECT, question = "Which word means 'to energise'?", orderIndex = 8) {
                option(id = 1400001711, text = "dinamizar", correct = true, audioSrc = "asset:///audio/es/vocab_dinamizar.ogg")
                option(id = 1400001712, text = "gastronomía", correct = false, audioSrc = "asset:///audio/es/vocab_gastronomiia.ogg")
                option(id = 1400001713, text = "iluminación", correct = false, audioSrc = "asset:///audio/es/vocab_iluminacioon.ogg")
            }
            challenge(id = 520000856, lessonId = 12054, type = ChallengeType.SELECT, question = "Which word means 'gastronomy'?", orderIndex = 9) {
                option(id = 1400001714, text = "iluminación", correct = false, audioSrc = "asset:///audio/es/vocab_iluminacioon.ogg")
                option(id = 1400001715, text = "gastronomía", correct = true, audioSrc = "asset:///audio/es/vocab_gastronomiia.ogg")
                option(id = 1400001716, text = "organizador", correct = false, audioSrc = "asset:///audio/es/vocab_organizador.ogg")
            }
            challenge(id = 520000857, lessonId = 12054, type = ChallengeType.SELECT, question = "Which word means 'lighting'?", orderIndex = 10) {
                option(id = 1400001717, text = "organizador", correct = false, audioSrc = "asset:///audio/es/vocab_organizador.ogg")
                option(id = 1400001718, text = "transporte", correct = false, audioSrc = "asset:///audio/es/vocab_transporte.ogg")
                option(id = 1400001719, text = "iluminación", correct = true, audioSrc = "asset:///audio/es/vocab_iluminacioon.ogg")
            }
            challenge(id = 520000858, lessonId = 12054, type = ChallengeType.SELECT, question = "Which word means 'organiser'?", orderIndex = 11) {
                option(id = 1400001720, text = "organizador", correct = true, audioSrc = "asset:///audio/es/vocab_organizador.ogg")
                option(id = 1400001721, text = "atraer", correct = false, audioSrc = "asset:///audio/es/vocab_atraer.ogg")
                option(id = 1400001722, text = "transporte", correct = false, audioSrc = "asset:///audio/es/vocab_transporte.ogg")
            }
            challenge(id = 520000859, lessonId = 12054, type = ChallengeType.SELECT, question = "Which word means 'transport'?", orderIndex = 12) {
                option(id = 1400001723, text = "atraer", correct = false, audioSrc = "asset:///audio/es/vocab_atraer.ogg")
                option(id = 1400001724, text = "transporte", correct = true, audioSrc = "asset:///audio/es/vocab_transporte.ogg")
                option(id = 1400001725, text = "dedicado", correct = false, audioSrc = "asset:///audio/es/vocab_dedicado.ogg")
            }
            challenge(id = 520000860, lessonId = 12054, type = ChallengeType.SELECT, question = "Which word means 'to attract'?", orderIndex = 13) {
                option(id = 1400001726, text = "dedicado", correct = false, audioSrc = "asset:///audio/es/vocab_dedicado.ogg")
                option(id = 1400001727, text = "musical", correct = false, audioSrc = "asset:///audio/es/vocab_musical.ogg")
                option(id = 1400001728, text = "atraer", correct = true, audioSrc = "asset:///audio/es/vocab_atraer.ogg")
            }
            challenge(id = 520000861, lessonId = 12054, type = ChallengeType.SELECT, question = "Which word means 'dedicated'?", orderIndex = 14) {
                option(id = 1400001729, text = "dedicado", correct = true, audioSrc = "asset:///audio/es/vocab_dedicado.ogg")
                option(id = 1400001730, text = "dinamizar", correct = false, audioSrc = "asset:///audio/es/vocab_dinamizar.ogg")
                option(id = 1400001731, text = "musical", correct = false, audioSrc = "asset:///audio/es/vocab_musical.ogg")
            }
            challenge(id = 520000862, lessonId = 12054, type = ChallengeType.SELECT, question = "Which adjective describes something related to melodies, songs, or performance?", orderIndex = 15) {
                option(id = 1400001732, text = "dinamizar", correct = false, audioSrc = "asset:///audio/es/vocab_dinamizar.ogg")
                option(id = 1400001733, text = "musical", correct = true, audioSrc = "asset:///audio/es/vocab_musical.ogg")
                option(id = 1400001734, text = "gastronomía", correct = false, audioSrc = "asset:///audio/es/vocab_gastronomiia.ogg")
            }
            challenge(id = 520000863, lessonId = 12055, type = ChallengeType.INTRO, question = "ill (female)", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("enferma"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("enferma")) {
                option(id = 1400001735, text = "enferma", correct = true, audioSrc = "asset:///audio/es/vocab_enferma.ogg")
            }
            challenge(id = 520000864, lessonId = 12055, type = ChallengeType.INTRO, question = "listening", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("escucha"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("escucha")) {
                option(id = 1400001736, text = "escucha", correct = true, audioSrc = "asset:///audio/es/vocab_escucha.ogg")
            }
            challenge(id = 520000865, lessonId = 12055, type = ChallengeType.INTRO, question = "written", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("escrito"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("escrito")) {
                option(id = 1400001737, text = "escrito", correct = true, audioSrc = "asset:///audio/es/vocab_escrito.ogg")
            }
            challenge(id = 520000866, lessonId = 12055, type = ChallengeType.INTRO, question = "copy", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("ejemplar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("ejemplar")) {
                option(id = 1400001738, text = "ejemplar", correct = true, audioSrc = "asset:///audio/es/vocab_ejemplar.ogg")
            }
            challenge(id = 520000867, lessonId = 12055, type = ChallengeType.INTRO, question = "character", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("personaje"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("personaje")) {
                option(id = 1400001739, text = "personaje", correct = true, audioSrc = "asset:///audio/es/vocab_personaje.ogg")
            }
            challenge(id = 520000868, lessonId = 12055, type = ChallengeType.INTRO, question = "to underline", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("subrayar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("subrayar")) {
                option(id = 1400001740, text = "subrayar", correct = true, audioSrc = "asset:///audio/es/vocab_subrayar.ogg")
            }
            challenge(id = 520000869, lessonId = 12055, type = ChallengeType.INTRO, question = "to doubt", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("dudar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("dudar")) {
                option(id = 1400001741, text = "dudar", correct = true, audioSrc = "asset:///audio/es/vocab_dudar.ogg")
            }
            challenge(id = 520000870, lessonId = 12055, type = ChallengeType.INTRO, question = "deeply", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("profundamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("profundamente")) {
                option(id = 1400001742, text = "profundamente", correct = true, audioSrc = "asset:///audio/es/vocab_profundamente.ogg")
            }
            challenge(id = 520000871, lessonId = 12055, type = ChallengeType.SELECT, question = "Which word means 'ill (female)'?", orderIndex = 8) {
                option(id = 1400001743, text = "enferma", correct = true, audioSrc = "asset:///audio/es/vocab_enferma.ogg")
                option(id = 1400001744, text = "escrito", correct = false, audioSrc = "asset:///audio/es/vocab_escrito.ogg")
                option(id = 1400001745, text = "escucha", correct = false, audioSrc = "asset:///audio/es/vocab_escucha.ogg")
            }
            challenge(id = 520000872, lessonId = 12055, type = ChallengeType.SELECT, question = "Which word means 'listening'?", orderIndex = 9) {
                option(id = 1400001746, text = "ejemplar", correct = false, audioSrc = "asset:///audio/es/vocab_ejemplar.ogg")
                option(id = 1400001747, text = "escucha", correct = true, audioSrc = "asset:///audio/es/vocab_escucha.ogg")
                option(id = 1400001748, text = "escrito", correct = false, audioSrc = "asset:///audio/es/vocab_escrito.ogg")
            }
            challenge(id = 520000873, lessonId = 12055, type = ChallengeType.SELECT, question = "Which word means 'written'?", orderIndex = 10) {
                option(id = 1400001749, text = "ejemplar", correct = false, audioSrc = "asset:///audio/es/vocab_ejemplar.ogg")
                option(id = 1400001750, text = "personaje", correct = false, audioSrc = "asset:///audio/es/vocab_personaje.ogg")
                option(id = 1400001751, text = "escrito", correct = true, audioSrc = "asset:///audio/es/vocab_escrito.ogg")
            }
            challenge(id = 520000874, lessonId = 12055, type = ChallengeType.SELECT, question = "Which word means 'copy'?", orderIndex = 11) {
                option(id = 1400001752, text = "ejemplar", correct = true, audioSrc = "asset:///audio/es/vocab_ejemplar.ogg")
                option(id = 1400001753, text = "personaje", correct = false, audioSrc = "asset:///audio/es/vocab_personaje.ogg")
                option(id = 1400001754, text = "subrayar", correct = false, audioSrc = "asset:///audio/es/vocab_subrayar.ogg")
            }
            challenge(id = 520000875, lessonId = 12055, type = ChallengeType.SELECT, question = "Which word means 'character'?", orderIndex = 12) {
                option(id = 1400001755, text = "dudar", correct = false, audioSrc = "asset:///audio/es/vocab_dudar.ogg")
                option(id = 1400001756, text = "personaje", correct = true, audioSrc = "asset:///audio/es/vocab_personaje.ogg")
                option(id = 1400001757, text = "subrayar", correct = false, audioSrc = "asset:///audio/es/vocab_subrayar.ogg")
            }
            challenge(id = 520000876, lessonId = 12055, type = ChallengeType.SELECT, question = "Which word means 'to underline'?", orderIndex = 13) {
                option(id = 1400001758, text = "dudar", correct = false, audioSrc = "asset:///audio/es/vocab_dudar.ogg")
                option(id = 1400001759, text = "profundamente", correct = false, audioSrc = "asset:///audio/es/vocab_profundamente.ogg")
                option(id = 1400001760, text = "subrayar", correct = true, audioSrc = "asset:///audio/es/vocab_subrayar.ogg")
            }
            challenge(id = 520000877, lessonId = 12055, type = ChallengeType.SELECT, question = "Which word means 'to doubt'?", orderIndex = 14) {
                option(id = 1400001761, text = "dudar", correct = true, audioSrc = "asset:///audio/es/vocab_dudar.ogg")
                option(id = 1400001762, text = "enferma", correct = false, audioSrc = "asset:///audio/es/vocab_enferma.ogg")
                option(id = 1400001763, text = "profundamente", correct = false, audioSrc = "asset:///audio/es/vocab_profundamente.ogg")
            }
            challenge(id = 520000878, lessonId = 12055, type = ChallengeType.SELECT, question = "Which word means 'deeply'?", orderIndex = 15) {
                option(id = 1400001764, text = "enferma", correct = false, audioSrc = "asset:///audio/es/vocab_enferma.ogg")
                option(id = 1400001765, text = "profundamente", correct = true, audioSrc = "asset:///audio/es/vocab_profundamente.ogg")
                option(id = 1400001766, text = "escucha", correct = false, audioSrc = "asset:///audio/es/vocab_escucha.ogg")
            }
            challenge(id = 520000879, lessonId = 12056, type = ChallengeType.INTRO, question = "to complain", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("quejar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("quejar")) {
                option(id = 1400001767, text = "quejar", correct = true, audioSrc = "asset:///audio/es/vocab_quejar.ogg")
            }
            challenge(id = 520000880, lessonId = 12056, type = ChallengeType.INTRO, question = "congratulation", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("felicitación"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("felicitación")) {
                option(id = 1400001768, text = "felicitación", correct = true, audioSrc = "asset:///audio/es/vocab_felicitacioon.ogg")
            }
            challenge(id = 520000881, lessonId = 12056, type = ChallengeType.INTRO, question = "term", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("trimestre"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("trimestre")) {
                option(id = 1400001769, text = "trimestre", correct = true, audioSrc = "asset:///audio/es/vocab_trimestre.ogg")
            }
            challenge(id = 520000882, lessonId = 12056, type = ChallengeType.INTRO, question = "responsible", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("responsable"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("responsable")) {
                option(id = 1400001770, text = "responsable", correct = true, audioSrc = "asset:///audio/es/vocab_responsable.ogg")
            }
            challenge(id = 520000883, lessonId = 12056, type = ChallengeType.INTRO, question = "international", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("internacional"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("internacional")) {
                option(id = 1400001771, text = "internacional", correct = true, audioSrc = "asset:///audio/es/vocab_internacional.ogg")
            }
            challenge(id = 520000884, lessonId = 12056, type = ChallengeType.INTRO, question = "complete", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("completo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("completo")) {
                option(id = 1400001772, text = "completo", correct = true, audioSrc = "asset:///audio/es/vocab_completo.ogg")
            }
            challenge(id = 520000885, lessonId = 12056, type = ChallengeType.INTRO, question = "relieved", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("aliviado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("aliviado")) {
                option(id = 1400001773, text = "aliviado", correct = true, audioSrc = "asset:///audio/es/vocab_aliviado.ogg")
            }
            challenge(id = 520000886, lessonId = 12056, type = ChallengeType.INTRO, question = "wrinkled", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("arrugado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("arrugado")) {
                option(id = 1400001774, text = "arrugado", correct = true, audioSrc = "asset:///audio/es/vocab_arrugado.ogg")
            }
            challenge(id = 520000887, lessonId = 12056, type = ChallengeType.SELECT, question = "Which word means 'to complain'?", orderIndex = 8) {
                option(id = 1400001775, text = "quejar", correct = true, audioSrc = "asset:///audio/es/vocab_quejar.ogg")
                option(id = 1400001776, text = "felicitación", correct = false, audioSrc = "asset:///audio/es/vocab_felicitacioon.ogg")
                option(id = 1400001777, text = "trimestre", correct = false, audioSrc = "asset:///audio/es/vocab_trimestre.ogg")
            }
            challenge(id = 520000888, lessonId = 12056, type = ChallengeType.SELECT, question = "Which word means 'congratulation'?", orderIndex = 9) {
                option(id = 1400001778, text = "responsable", correct = false, audioSrc = "asset:///audio/es/vocab_responsable.ogg")
                option(id = 1400001779, text = "felicitación", correct = true, audioSrc = "asset:///audio/es/vocab_felicitacioon.ogg")
                option(id = 1400001780, text = "trimestre", correct = false, audioSrc = "asset:///audio/es/vocab_trimestre.ogg")
            }
            challenge(id = 520000889, lessonId = 12056, type = ChallengeType.SELECT, question = "Which word means 'term'?", orderIndex = 10) {
                option(id = 1400001781, text = "internacional", correct = false, audioSrc = "asset:///audio/es/vocab_internacional.ogg")
                option(id = 1400001782, text = "responsable", correct = false, audioSrc = "asset:///audio/es/vocab_responsable.ogg")
                option(id = 1400001783, text = "trimestre", correct = true, audioSrc = "asset:///audio/es/vocab_trimestre.ogg")
            }
            challenge(id = 520000890, lessonId = 12056, type = ChallengeType.SELECT, question = "Which word means 'responsible'?", orderIndex = 11) {
                option(id = 1400001784, text = "responsable", correct = true, audioSrc = "asset:///audio/es/vocab_responsable.ogg")
                option(id = 1400001785, text = "completo", correct = false, audioSrc = "asset:///audio/es/vocab_completo.ogg")
                option(id = 1400001786, text = "internacional", correct = false, audioSrc = "asset:///audio/es/vocab_internacional.ogg")
            }
            challenge(id = 520000891, lessonId = 12056, type = ChallengeType.SELECT, question = "Which word means 'international'?", orderIndex = 12) {
                option(id = 1400001787, text = "aliviado", correct = false, audioSrc = "asset:///audio/es/vocab_aliviado.ogg")
                option(id = 1400001788, text = "internacional", correct = true, audioSrc = "asset:///audio/es/vocab_internacional.ogg")
                option(id = 1400001789, text = "completo", correct = false, audioSrc = "asset:///audio/es/vocab_completo.ogg")
            }
            challenge(id = 520000892, lessonId = 12056, type = ChallengeType.SELECT, question = "Which word means 'complete'?", orderIndex = 13) {
                option(id = 1400001790, text = "aliviado", correct = false, audioSrc = "asset:///audio/es/vocab_aliviado.ogg")
                option(id = 1400001791, text = "arrugado", correct = false, audioSrc = "asset:///audio/es/vocab_arrugado.ogg")
                option(id = 1400001792, text = "completo", correct = true, audioSrc = "asset:///audio/es/vocab_completo.ogg")
            }
            challenge(id = 520000893, lessonId = 12056, type = ChallengeType.SELECT, question = "Which word means 'relieved'?", orderIndex = 14) {
                option(id = 1400001793, text = "aliviado", correct = true, audioSrc = "asset:///audio/es/vocab_aliviado.ogg")
                option(id = 1400001794, text = "arrugado", correct = false, audioSrc = "asset:///audio/es/vocab_arrugado.ogg")
                option(id = 1400001795, text = "quejar", correct = false, audioSrc = "asset:///audio/es/vocab_quejar.ogg")
            }
            challenge(id = 520000894, lessonId = 12056, type = ChallengeType.SELECT, question = "Which word means 'wrinkled'?", orderIndex = 15) {
                option(id = 1400001796, text = "felicitación", correct = false, audioSrc = "asset:///audio/es/vocab_felicitacioon.ogg")
                option(id = 1400001797, text = "arrugado", correct = true, audioSrc = "asset:///audio/es/vocab_arrugado.ogg")
                option(id = 1400001798, text = "quejar", correct = false, audioSrc = "asset:///audio/es/vocab_quejar.ogg")
            }
            challenge(id = 520000895, lessonId = 12057, type = ChallengeType.INTRO, question = "croissant", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("cruasán"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("cruasán")) {
                option(id = 1400001799, text = "cruasán", correct = true, audioSrc = "asset:///audio/es/vocab_cruasaan.ogg")
            }
            challenge(id = 520000896, lessonId = 12057, type = ChallengeType.INTRO, question = "alarm clock", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("despertador"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("despertador")) {
                option(id = 1400001800, text = "despertador", correct = true, audioSrc = "asset:///audio/es/vocab_despertador.ogg")
            }
            challenge(id = 520000897, lessonId = 12057, type = ChallengeType.INTRO, question = "wet", orderIndex = 2, exampleSentence = SpanishExampleSentences.forLemma("mojado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("mojado")) {
                option(id = 1400001801, text = "mojado", correct = true, audioSrc = "asset:///audio/es/vocab_mojado.ogg")
            }
            challenge(id = 520000898, lessonId = 12057, type = ChallengeType.INTRO, question = "quickly", orderIndex = 3, exampleSentence = SpanishExampleSentences.forLemma("rápidamente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("rápidamente")) {
                option(id = 1400001802, text = "rápidamente", correct = true, audioSrc = "asset:///audio/es/vocab_raapidamente.ogg")
            }
            challenge(id = 520000899, lessonId = 12057, type = ChallengeType.INTRO, question = "alarm", orderIndex = 4, exampleSentence = SpanishExampleSentences.forLemma("alarma"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("alarma")) {
                option(id = 1400001803, text = "alarma", correct = true, audioSrc = "asset:///audio/es/vocab_alarma.ogg")
            }
            challenge(id = 520000900, lessonId = 12057, type = ChallengeType.INTRO, question = "broth", orderIndex = 5, exampleSentence = SpanishExampleSentences.forLemma("caldo"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("caldo")) {
                option(id = 1400001804, text = "caldo", correct = true, audioSrc = "asset:///audio/es/vocab_caldo.ogg")
            }
            challenge(id = 520000901, lessonId = 12057, type = ChallengeType.INTRO, question = "gas", orderIndex = 6, exampleSentence = SpanishExampleSentences.forLemma("gas"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("gas")) {
                option(id = 1400001805, text = "gas", correct = true, audioSrc = "asset:///audio/es/vocab_gas.ogg")
            }
            challenge(id = 520000902, lessonId = 12057, type = ChallengeType.INTRO, question = "sudden impulse", orderIndex = 7, exampleSentence = SpanishExampleSentences.forLemma("repente"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("repente")) {
                option(id = 1400001806, text = "repente", correct = true, audioSrc = "asset:///audio/es/vocab_repente.ogg")
            }
            challenge(id = 520000903, lessonId = 12057, type = ChallengeType.SELECT, question = "Which word means 'croissant'?", orderIndex = 8) {
                option(id = 1400001807, text = "cruasán", correct = true, audioSrc = "asset:///audio/es/vocab_cruasaan.ogg")
                option(id = 1400001808, text = "despertador", correct = false, audioSrc = "asset:///audio/es/vocab_despertador.ogg")
                option(id = 1400001809, text = "mojado", correct = false, audioSrc = "asset:///audio/es/vocab_mojado.ogg")
            }
            challenge(id = 520000904, lessonId = 12057, type = ChallengeType.SELECT, question = "Which word means 'alarm clock'?", orderIndex = 9) {
                option(id = 1400001810, text = "mojado", correct = false, audioSrc = "asset:///audio/es/vocab_mojado.ogg")
                option(id = 1400001811, text = "despertador", correct = true, audioSrc = "asset:///audio/es/vocab_despertador.ogg")
                option(id = 1400001812, text = "rápidamente", correct = false, audioSrc = "asset:///audio/es/vocab_raapidamente.ogg")
            }
            challenge(id = 520000905, lessonId = 12057, type = ChallengeType.SELECT, question = "Which word means 'wet'?", orderIndex = 10) {
                option(id = 1400001813, text = "alarma", correct = false, audioSrc = "asset:///audio/es/vocab_alarma.ogg")
                option(id = 1400001814, text = "rápidamente", correct = false, audioSrc = "asset:///audio/es/vocab_raapidamente.ogg")
                option(id = 1400001815, text = "mojado", correct = true, audioSrc = "asset:///audio/es/vocab_mojado.ogg")
            }
            challenge(id = 520000906, lessonId = 12057, type = ChallengeType.SELECT, question = "Which word means 'quickly'?", orderIndex = 11) {
                option(id = 1400001816, text = "rápidamente", correct = true, audioSrc = "asset:///audio/es/vocab_raapidamente.ogg")
                option(id = 1400001817, text = "alarma", correct = false, audioSrc = "asset:///audio/es/vocab_alarma.ogg")
                option(id = 1400001818, text = "caldo", correct = false, audioSrc = "asset:///audio/es/vocab_caldo.ogg")
            }
            challenge(id = 520000907, lessonId = 12057, type = ChallengeType.SELECT, question = "Which word means 'alarm'?", orderIndex = 12) {
                option(id = 1400001819, text = "caldo", correct = false, audioSrc = "asset:///audio/es/vocab_caldo.ogg")
                option(id = 1400001820, text = "alarma", correct = true, audioSrc = "asset:///audio/es/vocab_alarma.ogg")
                option(id = 1400001821, text = "gas", correct = false, audioSrc = "asset:///audio/es/vocab_gas.ogg")
            }
            challenge(id = 520000908, lessonId = 12057, type = ChallengeType.SELECT, question = "Which word means 'broth'?", orderIndex = 13) {
                option(id = 1400001822, text = "gas", correct = false, audioSrc = "asset:///audio/es/vocab_gas.ogg")
                option(id = 1400001823, text = "repente", correct = false, audioSrc = "asset:///audio/es/vocab_repente.ogg")
                option(id = 1400001824, text = "caldo", correct = true, audioSrc = "asset:///audio/es/vocab_caldo.ogg")
            }
            challenge(id = 520000909, lessonId = 12057, type = ChallengeType.SELECT, question = "Which noun names a fluid fuel or air-like substance with no fixed shape?", orderIndex = 14) {
                option(id = 1400001825, text = "gas", correct = true, audioSrc = "asset:///audio/es/vocab_gas.ogg")
                option(id = 1400001826, text = "cruasán", correct = false, audioSrc = "asset:///audio/es/vocab_cruasaan.ogg")
                option(id = 1400001827, text = "repente", correct = false, audioSrc = "asset:///audio/es/vocab_repente.ogg")
            }
            challenge(id = 520000910, lessonId = 12057, type = ChallengeType.SELECT, question = "Which word means 'sudden impulse'?", orderIndex = 15) {
                option(id = 1400001828, text = "cruasán", correct = false, audioSrc = "asset:///audio/es/vocab_cruasaan.ogg")
                option(id = 1400001829, text = "repente", correct = true, audioSrc = "asset:///audio/es/vocab_repente.ogg")
                option(id = 1400001830, text = "despertador", correct = false, audioSrc = "asset:///audio/es/vocab_despertador.ogg")
            }
            challenge(id = 520000911, lessonId = 12058, type = ChallengeType.INTRO, question = "to toast", orderIndex = 0, exampleSentence = SpanishExampleSentences.forLemma("tostar"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("tostar")) {
                option(id = 1400001831, text = "tostar", correct = true, audioSrc = "asset:///audio/es/vocab_tostar.ogg")
            }
            challenge(id = 520000912, lessonId = 12058, type = ChallengeType.INTRO, question = "steep", orderIndex = 1, exampleSentence = SpanishExampleSentences.forLemma("empinado"), exampleAudioSrc = SpanishExampleSentences.audioSrcFor("empinado")) {
                option(id = 1400001832, text = "empinado", correct = true, audioSrc = "asset:///audio/es/vocab_empinado.ogg")
            }
            challenge(id = 520000913, lessonId = 12058, type = ChallengeType.SELECT, question = "Which word means 'to toast'?", orderIndex = 2) {
                option(id = 1400001833, text = "tostar", correct = true, audioSrc = "asset:///audio/es/vocab_tostar.ogg")
                option(id = 1400001834, text = "empinado", correct = false, audioSrc = "asset:///audio/es/vocab_empinado.ogg")
            }
            challenge(id = 520000914, lessonId = 12058, type = ChallengeType.SELECT, question = "Which word means 'steep'?", orderIndex = 3) {
                option(id = 1400001835, text = "tostar", correct = false, audioSrc = "asset:///audio/es/vocab_tostar.ogg")
                option(id = 1400001836, text = "empinado", correct = true, audioSrc = "asset:///audio/es/vocab_empinado.ogg")
            }
            challenge(id = 520000915, lessonId = 12059, type = ChallengeType.STORY, question = "How can a small budget traveller save on accommodation?", orderIndex = 0, passageId = 930004) {
                option(id = 1400001837, text = "Booking early and choosing simple rooms", correct = true)
                option(id = 1400001838, text = "Renting a luxury hotel", correct = false)
                option(id = 1400001839, text = "Booking luxury resorts exclusively during high season", correct = false)
            }
            challenge(id = 520000916, lessonId = 12059, type = ChallengeType.STORY, question = "Why is walking useful when travelling?", orderIndex = 1, passageId = 930004) {
                option(id = 1400001840, text = "It is a cheap way to get to know the city", correct = true)
                option(id = 1400001841, text = "It is usually faster than underground trains or buses", correct = false)
                option(id = 1400001842, text = "It avoids needing a map", correct = false)
            }
            challenge(id = 520000917, lessonId = 12059, type = ChallengeType.STORY, question = "What attitude is recommended?", orderIndex = 2, passageId = 930004) {
                option(id = 1400001843, text = "Flexible and patient", correct = true)
                option(id = 1400001844, text = "Rigid and hurried", correct = false)
                option(id = 1400001845, text = "Afraid of changes", correct = false)
            }
            challenge(id = 520000918, lessonId = 12059, type = ChallengeType.STORY, question = "What does the body need?", orderIndex = 3, passageId = 930005) {
                option(id = 1400001846, text = "Proteins, vitamins and minerals", correct = true)
                option(id = 1400001847, text = "Only meat and sugar", correct = false)
                option(id = 1400001848, text = "Only water", correct = false)
            }
            challenge(id = 520000919, lessonId = 12059, type = ChallengeType.STORY, question = "What should be reduced?", orderIndex = 4, passageId = 930005) {
                option(id = 1400001849, text = "Sugar and salt", correct = true)
                option(id = 1400001850, text = "Vegetables and fruit", correct = false)
                option(id = 1400001851, text = "Water and cereals", correct = false)
            }
            challenge(id = 520000920, lessonId = 12059, type = ChallengeType.STORY, question = "Why is cooking at home useful?", orderIndex = 5, passageId = 930005) {
                option(id = 1400001852, text = "It lets you control ingredients", correct = true)
                option(id = 1400001853, text = "It is always faster", correct = false)
                option(id = 1400001854, text = "It avoids eating with family", correct = false)
            }
            challenge(id = 520000921, lessonId = 12059, type = ChallengeType.STORY, question = "What does population growth require cities to improve?", orderIndex = 6, passageId = 930006) {
                option(id = 1400001855, text = "Public transport and affordable housing", correct = true)
                option(id = 1400001856, text = "More cars and roads", correct = false)
                option(id = 1400001857, text = "Fewer green parks and much wider parking lots", correct = false)
            }
            challenge(id = 520000922, lessonId = 12059, type = ChallengeType.STORY, question = "What can help manage resources in future cities?", orderIndex = 7, passageId = 930006) {
                option(id = 1400001858, text = "Technology", correct = true)
                option(id = 1400001859, text = "Luck", correct = false)
                option(id = 1400001860, text = "Tradition", correct = false)
            }
            challenge(id = 520000923, lessonId = 12059, type = ChallengeType.STORY, question = "Why is neighbour participation important?", orderIndex = 8, passageId = 930006) {
                option(id = 1400001861, text = "To choose priorities fairly", correct = true)
                option(id = 1400001862, text = "To avoid all change", correct = false)
                option(id = 1400001863, text = "To build more offices", correct = false)
            }
            challenge(id = 520001002, lessonId = 12059, type = ChallengeType.SELECT, question = "Complete: 'El informe fue revisado ___ el director.'", orderIndex = 9, heldOut = true, grammaticalFocus = "es.por_para", ruleText = "The agent in a passive sentence is introduced by por. para marks recipient or purpose, and hacia marks direction.") {
                option(id = 1400002008, text = "por", correct = true)
                option(id = 1400002009, text = "para", correct = false, errorTag = "WRONG_FORM")
                option(id = 1400002010, text = "hacia", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 520001003, lessonId = 12059, type = ChallengeType.SELECT, question = "Complete: 'Si hubiera ahorrado, ya ___ una casa.'", orderIndex = 10, heldOut = true, grammaticalFocus = "es.conditional.unreal_past", ruleText = "A past condition with a present result takes the simple conditional: tendría. tengo is present, tener is the infinitive, and tendrías is tú.") {
                option(id = 1400002012, text = "tendría", correct = true)
                option(id = 1400002013, text = "tengo", correct = false, errorTag = "WRONG_TENSE")
                option(id = 1400002014, text = "tener", correct = false, errorTag = "WRONG_FORM")
                option(id = 1400002015, text = "tendrías", correct = false, errorTag = "WRONG_PERSON")
            }
            passage(id = 930004, title = "Viajar con poco dinero", body = "Viajar no tiene por qué ser caro si se planifica con cuidado. Una persona con poco presupuesto puede elegir destinos cercanos, reservar el alojamiento con tiempo y viajar fuera de temporada alta. Dormir en albergues o en habitaciones sencillas permite ahorrar mucho dinero, y cocinar algunas comidas en lugar de comer siempre en restaurantes ayuda todavía más. Caminar por la ciudad es una excelente manera de conocerla sin gastar en transporte. Además, muchos museos y parques son gratuitos o tienen descuentos para estudiantes y jóvenes. Lo más importante es tener una actitud flexible: a veces surge un problema, como un retraso o un cambio de planes, y hay que adaptarse sin perder el humor. Con paciencia y creatividad, viajar con poco dinero puede ser una experiencia rica, llena de encuentros interesantes y recuerdos inolvidables para toda la vida. Quien viaja con poco dinero aprende a observar con más atención, a conversar con la gente local y a valorar las experiencias sencillas. Una comida compartida, un paseo al amanecer o una conversación en un mercado pueden enseñar más que cualquier visita organizada y cara. Estos momentos humildes terminan siendo, con el tiempo, los recuerdos más queridos del viaje completo.", orderIndex = 0, lessonId = 12059, audioSrc = "asset:///audio/es/passage_930004.ogg")
            passage(id = 930005, title = "Una alimentación equilibrada", body = "Una alimentación equilibrada es fundamental para mantener una buena salud. El cuerpo necesita proteínas, vitaminas y minerales, que se encuentran en alimentos variados como las verduras, las frutas, los cereales y las legumbres. Comer demasiado rápido o saltarse comidas puede afectar a la energía y a la concentración durante el día. Por eso, los especialistas recomiendan hacer tres comidas principales y beber suficiente agua. También es importante reducir el consumo de azúcar y sal, porque su exceso aumenta el riesgo de enfermedades. Cocinar en casa permite controlar los ingredientes y descubrir sabores nuevos. Compartir las comidas con la familia o con amigos hace además que el momento de comer sea más agradable. Con hábitos sencillos y constantes, cualquier persona puede sentirse mejor, tener más energía y cuidar su salud durante muchos años. Los hábitos saludables no exigen sacrificios imposibles; basta con cocinar más en casa, caminar a diario y dormir lo suficiente cada noche. Con el tiempo, el cuerpo responde con más energía, mejor concentración y un ánimo mucho más estable para estudiantes, trabajadores y familias ocupadas en cualquier ciudad.", orderIndex = 1, lessonId = 12059, audioSrc = "asset:///audio/es/passage_930005.ogg")
            passage(id = 930006, title = "El futuro de las ciudades", body = "Las ciudades del futuro deberán ser más limpias, seguras y agradables para vivir. El crecimiento de la población obliga a mejorar el transporte público, crear más espacios verdes y construir viviendas asequibles cerca del centro. La tecnología puede ayudar a gestionar mejor la energía, el agua y el tráfico, pero también plantea preguntas sobre la privacidad y el acceso de todas las personas a esos servicios. Los urbanistas defienden barrios donde sea fácil caminar, con escuelas, tiendas y servicios cerca de casa. Así se reduce el uso del coche y se fortalece la vida de la comunidad. La participación de los vecinos es esencial para elegir prioridades y evitar proyectos que beneficien solo a unos pocos. Con planificación responsable y cooperación entre instituciones y ciudadanos, las ciudades pueden ofrecer igualdad de oportunidades y una mejor calidad de vida para las generaciones presentes y futuras. Las ciudades inteligentes también deben proteger la privacidad de sus habitantes y garantizar que nadie quede excluido por falta de recursos o conocimientos tecnológicos. Bibliotecas, centros comunitarios y servicios públicos cercanos ayudan a que la innovación llegue a todos los barrios por igual, sin importar la edad, el origen o los ingresos de cada vecino.", orderIndex = 2, lessonId = 12059, audioSrc = "asset:///audio/es/passage_930006.ogg")
        }
    )
}
