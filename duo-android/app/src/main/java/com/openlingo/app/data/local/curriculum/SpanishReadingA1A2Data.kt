package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.models.ChallengeType

/**
 * Supplemental reading payload attached to an existing curriculum unit.
 * It adds a reading lesson, its passages, and the comprehension questions
 * (STORY challenges linked through `passageId`) without redefining the unit.
 */
data class ReadingUnitPayload(
    val unitId: Int,
    val lessons: List<LessonEntity>,
    val passages: List<ReadingPassageEntity>,
    val challenges: List<ChallengeEntity>,
    val options: List<ChallengeOptionEntity>,
)

/**
 * First graded reading batch for Spanish A1/A2 (Phase 2).
 *
 * Each passage carries three comprehension questions. IDs are allocated in
 * dedicated blocks: lesson 500+, passage 910001+, challenge `passageId * 10 + q`,
 * option `challengeId * 10 + o`.
 */
object SpanishReadingA1A2Data {

    data class Question(val prompt: String, val correct: String, val distractors: List<String>)

    data class ReadingSpec(
        val passageId: Int,
        val title: String,
        val body: String,
        val questions: List<Question>,
    )

    val payloads: List<ReadingUnitPayload> = listOf(
        readingUnit(
            unitId = 10,
            lessonId = 500,
            lessonOrder = 2,
            lessonTitle = "Reading: Primeros saludos",
            specs = listOf(
                ReadingSpec(
                    passageId = 910001,
                    title = "Mi saludo",
                    body = "Hola, me llamo Ana y soy de Madrid. Todos los días digo «buenos días» a mi familia. Soy una mujer alegre. Me gusta el café con leche por la mañana. ¿Y tú? ¿Cómo estás?",
                    questions = listOf(
                        Question("What is the speaker's name?", "Ana", listOf("Marta", "Lucía")),
                        Question("Where is Ana from?", "Madrid", listOf("Sevilla", "Barcelona")),
                        Question("What does Ana like in the morning?", "Coffee with milk", listOf("Bread with cheese", "Water with fruit")),
                    ),
                ),
            ),
        ),
        readingUnit(
            unitId = 11,
            lessonId = 501,
            lessonOrder = 2,
            lessonTitle = "Reading: Mi familia",
            specs = listOf(
                ReadingSpec(
                    passageId = 910002,
                    title = "Mi familia",
                    body = "Me llamo Luis y tengo una familia pequeña. Vivo con mi madre, mi padre y mi hermana. Mi hermana se llama Marta y tiene diez años. Los domingos comemos juntos en casa. Somos muy felices.",
                    questions = listOf(
                        Question("Who does Luis live with?", "His parents and sister", listOf("His grandparents", "His older brother and aunt")),
                        Question("How old is Marta?", "Ten", listOf("Twelve", "Eight")),
                        Question("When does the family eat together?", "On Sundays", listOf("On Mondays", "On Saturdays")),
                    ),
                ),
            ),
        ),
        readingUnit(
            unitId = 12,
            lessonId = 502,
            lessonOrder = 2,
            lessonTitle = "Reading: En el café",
            specs = listOf(
                ReadingSpec(
                    passageId = 910003,
                    title = "En el café",
                    body = "Hoy estoy en un café con mi amigo. Yo pido un café con leche y un pan. Mi amigo pide un vaso de agua y una manzana. La cuenta es barata. El camarero es muy amable. Después vamos al parque.",
                    questions = listOf(
                        Question("What does the speaker order?", "Coffee with milk and bread", listOf("Cold water and a fresh apple", "Tea and a cake")),
                        Question("What does the friend order?", "Water and an apple", listOf("Coffee and bread", "Milk and fruit")),
                        Question("Where do they go after the café?", "To the park", listOf("To the station", "To the market")),
                    ),
                ),
            ),
        ),
        readingUnit(
            unitId = 13,
            lessonId = 503,
            lessonOrder = 2,
            lessonTitle = "Reading: Mi día",
            specs = listOf(
                ReadingSpec(
                    passageId = 910004,
                    title = "Mi día",
                    body = "Me levanto a las siete todos los días. Desayuno pan y leche. Luego voy al trabajo en autobús. Como a las dos en casa. Por la tarde leo un libro y hablo con mi familia. A las diez de la noche duermo.",
                    questions = listOf(
                        Question("What time does the speaker get up?", "At seven", listOf("At eight", "At nine")),
                        Question("How does the speaker go to work?", "By bus", listOf("By train", "On foot")),
                        Question("What does the speaker do in the afternoon?", "Reads a book and talks with family", listOf("Cooks dinner and cleans the whole house", "Works and studies Spanish")),
                    ),
                ),
            ),
        ),
        readingUnit(
            unitId = 14,
            lessonId = 504,
            lessonOrder = 2,
            lessonTitle = "Reading: En la ciudad",
            specs = listOf(
                ReadingSpec(
                    passageId = 910005,
                    title = "En la ciudad",
                    body = "Vivo en una ciudad pequeña. Mi casa está cerca de la estación. Al lado hay un mercado y una farmacia. Para ir al centro, voy todo recto y giro a la derecha. El museo está delante del parque.",
                    questions = listOf(
                        Question("Where is the speaker's house?", "Near the station", listOf("Next to the museum", "Behind the market")),
                        Question("What is next to the house?", "A market and a pharmacy", listOf("A park and a school", "A train station and a small café")),
                        Question("How do you get to the centre?", "Go straight and turn right", listOf("Turn left and go straight", "Go back and turn right")),
                    ),
                ),
            ),
        ),
        readingUnit(
            unitId = 18,
            lessonId = 505,
            lessonOrder = 3,
            lessonTitle = "Reading: Historias del pasado",
            specs = listOf(
                ReadingSpec(
                    passageId = 910006,
                    title = "Ayer en el mercado",
                    body = "El sábado pasado fui al mercado con mi hermana. Compramos fruta, verdura y pescado fresco. Mi hermana pagó con tarjeta, pero yo pagué en efectivo. Después tomamos un café en una terraza cerca de la plaza. Había mucha gente y hacía buen tiempo. Cuando llegamos a casa, preparamos la comida y comimos juntos. Por la tarde vi una película y leí un libro. Fue un día tranquilo y feliz. Nos acostamos temprano porque estábamos cansados. Al día siguiente descansamos en casa y hablamos de la comida tan rica.",
                    questions = listOf(
                        Question("When did they go to the market?", "Last Saturday", listOf("Last Sunday", "Last Friday")),
                        Question("How did the speaker pay?", "In cash", listOf("By card", "With a coupon")),
                        Question("Why did they go to bed early?", "They were tired", listOf("They were hungry", "They had to work")),
                    ),
                ),
                ReadingSpec(
                    passageId = 910007,
                    title = "Un viaje a Sevilla",
                    body = "El año pasado viajé a Sevilla con mis amigos. Salimos de Madrid muy temprano y llegamos en tren a mediodía. Visitamos la catedral y caminamos por el barrio antiguo. Comimos tapas en un restaurante pequeño y probamos comida típica. Por la noche vimos un concierto al aire libre. No dormimos mucho porque hablamos hasta tarde, pero nos divertimos. El viaje fue corto e inolvidable. Volvimos a casa el domingo por la tarde. Sacamos muchas fotos y compramos un recuerdo para nuestra familia.",
                    questions = listOf(
                        Question("How did they travel to Seville?", "By train", listOf("By bus", "By car")),
                        Question("What did they do at night?", "They saw an outdoor concert", listOf("They visited a museum", "They cooked dinner")),
                        Question("When did they return home?", "On Sunday afternoon", listOf("On Saturday morning", "On Monday night")),
                    ),
                ),
                ReadingSpec(
                    passageId = 910008,
                    title = "Mi primer trabajo",
                    body = "Cuando terminé la escuela, encontré un trabajo en una librería. Empecé en septiembre y trabajé allí durante dos años. Mi jefe fue muy paciente y aprendí mucho. Todos los días abría la tienda a las nueve y ayudaba a los clientes. Un día llegó un señor que buscaba un libro antiguo. Lo buscamos juntos y lo encontramos al final. El señor sonrió y me dio las gracias. Nunca olvidé aquel día. Aprendí que escuchar con paciencia ayuda más que hablar rápido.",
                    questions = listOf(
                        Question("Where was the speaker's first job?", "In a bookshop", listOf("In a café", "In a library")),
                        Question("How long did the speaker work there?", "Two years", listOf("Two months", "Two weeks")),
                        Question("What was the customer looking for?", "An old book", listOf("A new magazine", "A map of the city")),
                    ),
                ),
            ),
        ),
        readingUnit(
            unitId = 19,
            lessonId = 506,
            lessonOrder = 4,
            lessonTitle = "Reading: Recuerdos y planes",
            specs = listOf(
                ReadingSpec(
                    passageId = 910009,
                    title = "Cuando era niño",
                    body = "Cuando era niño, vivía en un pueblo pequeño cerca de la montaña. Mi familia tenía una casa con un jardín grande. Todos los veranos invitábamos a mis primos y jugábamos hasta la noche. Hacía mucho calor por la mañana, pero las tardes eran frescas. Mi abuelo preparaba la comida y nos contaba historias antiguas. No había tren ni autobús, así que caminábamos a todas partes. Era una vida sencilla y feliz. Siempre sonreíamos y cantábamos juntos. Ahora vivo en la ciudad, pero recuerdo aquellos veranos con cariño.",
                    questions = listOf(
                        Question("Where did the speaker live as a child?", "In a small village near the mountains", listOf("In a big city near the sea", "In a town near the station")),
                        Question("What did the grandfather do?", "He cooked and told old stories", listOf("He worked in the garden", "He played football with the cousins")),
                        Question("Why did they walk everywhere?", "There was no train or bus", listOf("They did not like cars", "The village was very big")),
                    ),
                ),
                ReadingSpec(
                    passageId = 910010,
                    title = "Planes para mañana",
                    body = "Mañana vamos a tener un día muy ocupado. Por la mañana voy a estudiar español un poco y después voy a comprar fruta en el mercado. Mi hermana va a visitar a nuestra abuela porque está un poco enferma. Por la tarde vamos a ir al cine con dos amigos. La película nueva es más larga que la anterior, pero dicen que es más interesante. Vamos a volver a casa antes de las diez porque mañana tenemos que trabajar temprano.",
                    questions = listOf(
                        Question("What is the speaker going to do first?", "Study Spanish for a while", listOf("Go to the cinema", "Visit the grandmother")),
                        Question("Why is the sister visiting the grandmother?", "She is a little ill", listOf("It is her birthday", "She needs help shopping")),
                        Question("What is said about the new film?", "It is longer but more interesting", listOf("It is shorter and funnier", "It is longer and boring")),
                    ),
                ),
            ),
        ),
    )

    private fun readingUnit(
        unitId: Int,
        lessonId: Int,
        lessonOrder: Int,
        lessonTitle: String,
        specs: List<ReadingSpec>,
    ): ReadingUnitPayload {
        val lessons = listOf(LessonEntity(id = lessonId, unitId = unitId, title = lessonTitle, orderIndex = lessonOrder))
        val passages = mutableListOf<ReadingPassageEntity>()
        val challenges = mutableListOf<ChallengeEntity>()
        val options = mutableListOf<ChallengeOptionEntity>()

        var challengeOrder = 0
        specs.forEachIndexed { readingIndex, spec ->
            passages += ReadingPassageEntity(
                id = spec.passageId,
                unitId = unitId,
                lessonId = lessonId,
                title = spec.title,
                body = spec.body,
                audioSrc = readingPassageAudioSrc(spec.passageId),
                orderIndex = readingIndex,
            )
            spec.questions.forEach { q ->
                val challengeId = spec.passageId * 10 + challengeOrder + 1
                challenges += ChallengeEntity(
                    id = challengeId,
                    lessonId = lessonId,
                    type = ChallengeType.STORY,
                    question = q.prompt,
                    orderIndex = challengeOrder,
                    passageId = spec.passageId,
                )
                val choices = listOf(q.correct to true) + q.distractors.map { it to false }
                choices.forEachIndexed { optionIndex, (text, correct) ->
                    options += ChallengeOptionEntity(
                        id = challengeId * 10 + optionIndex + 1,
                        challengeId = challengeId,
                        text = text,
                        correct = correct,
                    )
                }
                challengeOrder++
            }
        }
        return ReadingUnitPayload(unitId, lessons, passages, challenges, options)
    }
}
