package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.models.ChallengeType

/**
 * Spanish B1 graded reading library (Phase 3): 30 visible passages (180-350 words,
 * three comprehension questions each) attached across units 30-37, plus four
 * unseen held-out passages with two questions each for the B1 checkpoint.
 * Visible reading lessons are appended after SpanishB1VocabData's lessons.
 */
object SpanishB1ReadingData {

    private data class Question(val prompt: String, val correct: String, val distractors: List<String>)
    private data class Spec(
        val unitId: Int,
        val passageId: Int,
        val title: String,
        val body: String,
        val heldOut: Boolean,
        val questions: List<Question>,
    )

    private fun q(prompt: String, correct: String, w1: String, w2: String) =
        Question(prompt, correct, listOf(w1, w2))

    private val SPECS: List<Spec> = listOf(
        Spec(30, 920001, "El día que perdí el tren",
            "El lunes pasado tuve que levantarme muy temprano porque tenía una reunión en Barcelona. Preparé la maleta la noche anterior y dejé el billete encima de la mesa. Sin embargo, cuando llegué a la estación, la puerta de acceso estaba cerrada y tuve que hacer cola. Cuando por fin entré, el tren ya había salido. No pude creerlo. Llamé a mi jefe y le expliqué lo que había pasado. Él me dijo que no me preocupara y que buscara otro tren. Fui a la ventanilla y compré un billete para el siguiente, que salió una hora más tarde. Durante el viaje leí un libro y escribí algunas notas para la reunión. Al final llegué solo veinte minutos tarde. Mi jefe me recibió con una sonrisa y me dijo que el cliente había llegado todavía más tarde que yo. Fue un día complicado, pero todo salió bien. Aunque llegué cansado, decidí que la próxima vez saldría de casa con media hora de antelación. También guardaré una copia del billete en el móvil para no tener que buscarlo con prisas. A partir de ahora siempre prepararé la ropa y el desayuno la noche anterior para no pasar nervios por la mañana.",
            false,
            listOf(
                q("Why did the speaker get up early?", "To attend a meeting in Barcelona", "To catch an early international flight", "To visit a friend"),
                q("What happened at the station?", "The speaker missed the first train", "The train was cancelled", "The speaker forgot both tickets at home"),
                q("How did the boss react?", "He told the speaker not to worry", "He was very angry", "He cancelled the morning team meeting"),
            ),
        ),
        Spec(30, 920002, "Una visita inesperada",
            "El sábado por la tarde estaba en casa cuando alguien llamó a la puerta. No esperaba visitas, así que me sorprendí mucho al ver a mi antigua profesora de inglés. Me dijo que había venido a la ciudad para visitar a su hija y que había recordado mi dirección. La invité a pasar y preparé café. Durante dos horas hablamos de mis estudios y de los compañeros de clase. Ella me contó que había dejado la escuela y que ahora trabajaba en una biblioteca. También me dijo que nunca había olvidado a sus primeros alumnos. Antes de irse me dio un libro que había escrito su marido. Le dije que lo leería durante las vacaciones. Cuando cerré la puerta me sentí muy feliz. Aquella visita inesperada cambió mi tarde y me hizo recordar la importancia de los profesores que nos acompañan al principio. Esa noche le escribí una carta de agradecimiento y le conté lo mucho que había significado para mí su visita. Al día siguiente empecé a leer el libro y descubrí que también me gustaba escribir. Con el tiempo, aquel encuentro me animó a estudiar magisterio, porque quiero ayudar a otros alumnos como ella me ayudó a mí.",
            false,
            listOf(
                q("Who visited the speaker?", "A former English teacher", "A cousin from another city", "A neighbour"),
                q("What is the teacher doing now?", "Working in a library", "Teaching at a school", "Writing books"),
                q("What did the teacher give the speaker?", "A book written by her husband", "A letter from old classmates", "A box of coffee"),
            ),
        ),
        Spec(30, 920003, "El examen sorpresa",
            "El martes llegué a clase con sueño porque había estudiado hasta muy tarde. Pensaba que el profesor iba a explicar un tema nuevo, pero al entrar nos dijo que hoy teníamos un examen sorpresa. Todos los alumnos nos miramos con miedo. Yo había repasado el capítulo anterior, pero no recordaba bien las fechas. Aun así, respiré profundamente y empecé a contestar. Algunas preguntas fueron difíciles, aunque otras eran más fáciles de lo que esperaba. Cuando terminé, entregué la hoja y salí al pasillo. Mis amigos y yo hablamos de las respuestas y descubrimos que ninguno había estudiado la última parte. Dos días después el profesor devolvió los exámenes. Para mi sorpresa, saqué un ocho. El profesor escribió en mi hoja que había explicado muy bien los ejemplos. Aprendí que a veces sabemos más de lo que creemos y que el miedo nos hace dudar sin necesidad. Cuando llegué a casa se lo conté todo a mi madre, que se alegró mucho. Esa noche dormí tranquilo por primera vez en toda la semana y prometí repasar los apuntes cada día en lugar de dejarlo todo para el final.",
            false,
            listOf(
                q("What did the students expect at the beginning of class?", "A new lesson", "A writing workshop", "A holiday announcement"),
                q("How did the speaker feel after finishing the exam?", "Uncertain and eager to compare answers", "Angry with the grading teacher afterwards", "Completely confident"),
                q("What grade did the speaker receive?", "Eight", "Six", "Ten"),
            ),
        ),
        Spec(30, 920004, "Un accidente en la cocina",
            "El domingo pasado decidimos preparar una paella para toda la familia. Mi hermano dijo que él se encargaba del fuego y yo busqué los ingredientes. Cuando volví de la tienda, el arroz ya estaba en la sartén y el caldo estaba hirviendo. Todo parecía perfecto hasta que mi hermano dejó la puerta abierta y entró un poco de viento. La llama subió de repente y él se asustó. Mientras yo cerraba la puerta, él apagó el fuego del gas y tapó la sartén con una tapa. Por suerte no pasó nada grave. Después de unos minutos, volvimos a encender el fuego muy despacio y terminamos la comida sin más problemas. La paella quedó deliciosa, aunque el arroz estaba un poco duro. Mi madre nos dijo que había sido el susto de su vida y que nunca volveríamos a cocinar con tanta prisa. Todos nos reímos y prometimos tener más cuidado la próxima vez. Después de comer, todos nos quedamos un rato en la terraza tomando café y hablando del verano. Mi hermano dijo que aquel día había aprendido una lección importante: nunca hay que cocinar con prisa ni dejar la puerta abierta cuando se usa el fuego.",
            false,
            listOf(
                q("Why did the flame rise suddenly?", "The wind came in through the door", "The pan was too hot", "The brother accidentally added too much oil"),
                q("What did they do to control the situation?", "They closed the door and turned off the gas", "They threw water on the pan", "They immediately called the local fire brigade"),
                q("How was the paella in the end?", "Tasty but slightly hard", "Slightly burnt and completely cold", "Too salty"),
            ),
        ),
        Spec(31, 920005, "Si tuviera un millón de euros",
            "Muchas personas sueñan con ganar la lotería, pero yo nunca he comprado un billete. Si tuviera un millón de euros, primero dejaría mi trabajo actual y buscaría uno más tranquilo. También viajaría por América Latina durante un año para mejorar mi español. Sin embargo, no me compraría un coche deportivo ni una casa enorme, porque creo que no los necesitaría para ser feliz. En lugar de eso, ayudaría a mis padres a pagar sus deudas y crearíamos juntos un pequeño restaurante. Además, donaría una parte del dinero a una organización que trabaja con niños. Dicen que el dinero no da la felicidad, pero estoy seguro de que puede resolver muchos problemas. Si ganara ese premio, seguiría estudiando idiomas y leería todos los libros que tengo pendientes. En resumen, intentaría usar el dinero con cabeza y no cambiar demasiado mi carácter. Con ese dinero también crearía una pequeña biblioteca en mi antiguo barrio, porque cuando era niño había muy pocos libros y muchos niños tenían que estudiar con material prestado. Sería mi manera de devolver algo a la gente que me ayudó.",
            false,
            listOf(
                q("What would the speaker do first with the money?", "Leave their current job and look for a quieter one", "Buy a sports car", "Move straight into an enormous countryside house"),
                q("Why would the speaker not buy a huge house?", "They believe they would not need it to be happy", "They already own a house", "They prefer living comfortably in another country"),
                q("What would the speaker do with their parents?", "Help them pay debts and open a restaurant", "Buy them a large apartment in another city", "Send them on a long holiday"),
            ),
        ),
        Spec(31, 920006, "La decisión más difícil",
            "Cuando terminé el instituto, tenía dos opciones: quedarme en mi ciudad y trabajar en la tienda de mi tío, o mudarme a Madrid para estudiar una carrera. Si me quedaba, tendría un sueldo desde el primer mes y estaría cerca de mi familia. Sin embargo, si me iba, aunque al principio pasaría más necesidades, podría llegar a ser arquitecta. Hablé con mis padres durante varias semanas, pero ninguno quería decidir por mí. Finalmente, elegí la universidad porque no quería arrepentirme dentro de unos años. El primer curso fue duro; compartía piso con dos estudiantes y tenía que estudiar por la noche. Aun así, nunca me faltó el apoyo de mi familia. Hoy trabajo en un estudio pequeño, pero estoy contenta con lo que hago. Si no hubiera tomado aquella decisión, mi vida sería completamente diferente. Creo que a veces hay que arriesgarse para descubrir lo que uno es capaz de hacer. A veces pienso en mi tío y en la tienda y me pregunto cómo sería mi vida si me hubiera quedado. Sin embargo, no me arrepiento de nada. Cada vez que vuelvo a mi ciudad me gusta contarle a los jóvenes que estudiar fuera cambió mi forma de ver el mundo.",
            false,
            listOf(
                q("Which two options did the speaker have?", "Staying and working, or studying in Madrid", "Working permanently abroad, or staying home", "Starting a business, or travelling"),
                q("Why did the speaker choose the university?", "She did not want to regret it later", "Her parents forced her to go", "Her uncle offered her a scholarship"),
                q("How was the first year at university?", "Hard, with night study and shared accommodation", "Very easy and relaxing", "She decided to abandon the degree after one month"),
            ),
        ),
        Spec(31, 920007, "Un viaje soñado",
            "Si pudiera elegir cualquier viaje, iría a Japón en primavera. Me gustaría visitar Kyoto y caminar por sus calles antiguas, aunque sé que habrá mucha gente en esa época del año. También quisiera viajar en tren hasta el norte, donde todavía se ven campos de nieve en las montañas. Antes de salir tendría que ahorrar mucho dinero y pedir vacaciones en el trabajo. Además, tendría que preparar la maleta con ropa ligera, porque durante el día hará calor, pero por la noche refrescará. Si aprendiera algo de japonés, podría pedir comida en los restaurantes sin usar el inglés. Me gustaría quedarme dos semanas y conocer a gente de allí. No me importaría dormir en hoteles pequeños con habitaciones sencillas, porque el viaje progresaría más despacio y podría ver más sitios. Si todo sale bien, empezaré a preparar el viaje el año que viene. Por ahora solo es un sueño, pero cada semana aparto un poco de dinero en una hucha y leo blogs de viajeros para aprender más sobre el país. Si sigo así, dentro de dos años podré comprar el billete sin pedir dinero a nadie.",
            false,
            listOf(
                q("When would the speaker like to travel to Japan?", "In spring", "In winter", "In autumn"),
                q("What would the speaker have to do before travelling?", "Save money and ask for leave at work", "Learn fluent English and purchase a new car", "Open a business in Kyoto"),
                q("Where would the speaker stay?", "In small hotels with simple rooms", "In a five-star hotel", "With close friends staying in central Tokyo"),
            ),
        ),
        Spec(31, 920008, "El proyecto del barrio",
            "El mes pasado, los vecinos nos reunimos para hablar de un problema: no había ningún parque infantil cerca del barrio. Los niños tenían que ir hasta el centro, y muchas familias no tenían tiempo para acompañarlos. Primero pensamos en escribir una carta al ayuntamiento, pero luego decidimos hacer algo más práctico. Si presentábamos un buen proyecto, quizás el alcalde nos escucharía. Recogimos firmas durante tres semanas y conseguimos más de quinientas. Yo dibujé un plano del terreno y mi vecina, que es arquitecta, preparó una propuesta sencilla. Como había un terreno vacío junto a la biblioteca, propusimos construir allí columpios y bancos. La semana pasada llevamos los documentos al ayuntamiento y nos atendieron con amabilidad. Aún no tenemos una respuesta definitiva, pero el alcalde prometió visitar el barrio. Mientras esperamos, seguimos organizando actividades para que la gente participe y no se olvide del proyecto. Los vecinos más jóvenes también se han ofrecido a pintar un mural en la pared del colegio si finalmente construyen el parque. Creo que, si todos seguimos colaborando, conseguiremos que el barrio sea un lugar más agradable para las familias.",
            false,
            listOf(
                q("What was the neighbours' problem?", "There was no playground near the neighbourhood", "The library was closed", "The main streets were far too noisy and crowded"),
                q("What did they collect for the project?", "More than five hundred signatures", "Money for the architect", "Dozens of old books for the town library"),
                q("Where did they propose to build the playground?", "On an empty plot next to the library", "Directly behind the old municipal town hall", "In the school yard"),
            ),
        ),
        Spec(32, 920009, "Ojalá llueva mañana",
            "Este verano casi no ha llovido en nuestra región. Los agricultores están preocupados porque los campos están secos y las cosechas podrían perderse. Ayer hablé con mi abuelo, que ha trabajado toda su vida en el campo, y me dijo que ojalá llueva pronto. No quiere que perdamos el trabajo de todo el año. La radio también ha anunciado que quizá haya tormentas durante el fin de semana. Aunque todavía no está seguro, mi familia ha decidido guardar agua en el depósito por si acaso. Cuando llueva, mi abuelo quiere que ayudemos a limpiar los canales de riego. Espero que la lluvia llegue antes de que sea demasiado tarde. Mientras tanto, procuramos no gastar mucha agua en casa y compartimos el coche siempre que podemos. A veces no valoramos lo importante que es el agua hasta que nos falta. Mi abuelo dice que los veranos de antes eran más frescos y que los inviernos también han cambiado. Yo no sé si tiene razón, pero me preocupa el futuro del campo. Por eso, en el colegio hemos empezado a estudiar cómo ahorrar agua en casa.",
            false,
            listOf(
                q("Why are the farmers worried?", "The fields are dry and crops could be lost", "The monthly price of city water is far too high", "There are too many storms"),
                q("What does the grandfather hope for?", "That it rains soon", "That the summer ends early", "That they move to the city"),
                q("What does the grandfather want the family to do when it rains?", "Help clean the irrigation channels", "Collect rainwater in large plastic bottles", "Stay indoors all day"),
            ),
        ),
        Spec(32, 920010, "El jefe exigente",
            "Cuando Marta entró en la empresa, su jefe le dijo que quería que ella presentara el informe antes del viernes. Aunque Marta trabajó día y noche, el jueves todavía le faltaban algunos datos. Le pidió a su compañero que la ayudara, pero él tenía mucho trabajo. Entonces ella decidió hablar con el jefe y explicarle la situación. Le dijo que prefería que el informe estuviera completo y no que se entregara con prisa. Para su sorpresa, el jefe no se enfadó. Al contrario, le contestó que le parecía muy bien que fuera tan responsable y le dio hasta el lunes. Marta se sintió aliviada. Sin embargo, también le dijo que, aunque el plazo fuera más largo, esperaba que ella misma presentara los resultados delante del equipo. Marta preparó la presentación con calma y el lunes hizo un trabajo excelente. Desde entonces su jefe confía más en ella y le da tareas más importantes. Al final del trimestre, Marta recibió una felicitación por escrito de la dirección de la empresa. Su jefe la llamó a su despacho y le dijo que podía contar con ella para el nuevo proyecto internacional. Ella se lo contó todo a su familia y celebraron juntos el viernes por la noche.",
            false,
            listOf(
                q("What did Marta's boss ask her to do?", "Present the report before Friday", "Organise a longer team meeting for Monday", "Help a colleague with his work"),
                q("What did Marta tell her boss?", "She preferred a complete report even if it took longer", "She wanted to resign and leave the company right away", "She needed a new computer"),
                q("What happened on Monday?", "Marta gave an excellent presentation", "Marta missed the deadline", "Her boss cancelled the entire client project"),
            ),
        ),
        Spec(32, 920011, "Una carta importante",
            "Mi hermana vive en Alemania desde hace dos años y no ha venido a casa este año. Hace un mes recibió una carta de la universidad en la que le decían que había conseguido una beca para estudiar en Madrid. En la carta le explicaban que debía contestar antes del día quince. Mi hermana se puso muy contenta, aunque tenía dudas: quería que nosotros la viéramos, pero también le apetecía quedarse en Alemania para terminar su máster. Le escribí un correo y le dije que hiciera lo que le resultara mejor. Mi madre, en cambio, prefería que volviera pronto para estar juntos. Finalmente, mi hermana decidió aceptar la beca y venir en septiembre. Nosotros nos alegramos mucho. Ahora estamos preparando su habitación para que se sienta cómoda cuando llegue. Es posible que tenga que compartir la habitación con mi prima durante unas semanas, pero estoy segura de que se entenderán bien y pasaremos un tiempo estupendo. Estamos todos muy contentos con la noticia y ya hemos empezado a organizar el viaje para ir a buscarla a la estación. Mi madre ha preparado una lista con todas las cosas que quiere enseñarle y yo le he reservado entradas para un concierto en octubre.",
            false,
            listOf(
                q("Who received a letter from the university?", "The speaker's sister", "The speaker's mother", "The speaker's cousin"),
                q("What did the sister have to do before the fifteenth?", "Reply to the university", "Buy a plane ticket", "Send a letter to her parents"),
                q("Where will the sister study?", "In Madrid", "In Germany", "In London"),
            ),
        ),
        Spec(32, 920012, "La casa de mis sueños",
            "Cuando era pequeña soñaba con vivir en una casa con un jardín enorme y un perro que corriera por el césped. Ahora mis gustos han cambiado un poco. No me importaría tener un perro, pero preferiría vivir en un piso pequeño y moderno cerca del centro. Quiero que mi casa tenga buena luz y una cocina amplia, porque me encanta cocinar para mis amigos. Además, sería importante que el barrio fuera tranquilo y que hubiera transporte público cerca. Ojalá encontrara algo así a un precio razonable, aunque en esta ciudad la vivienda está muy cara. A veces dudo de si será mejor quedarme donde estoy o buscar un piso nuevo. Mis padres me aconsejan que no me apresure y que ahorre durante un año más. Mientras tanto, intento mejorar la habitación que tengo ahora y no perder la esperanza de encontrar el lugar perfecto. Mientras buscamos algo mejor, procuro pasear por los barrios que me gustan y fijarme en las casas antiguas que tienen balcones y patios. Algunas están reformadas y tienen mucho encanto. Quién sabe si un día me animaré a comprar uno de esos pisos.",
            false,
            listOf(
                q("What did the speaker dream of as a child?", "A big house with a garden and a dog", "A tiny modern apartment in the city centre", "A house near the sea"),
                q("What does the speaker want in a new home?", "Good light and a spacious kitchen", "A large garage", "A heated outdoor swimming pool and deck"),
                q("What do the speaker's parents advise?", "Not to hurry and save for another year", "To buy the first available house immediately", "To move to another city"),
            ),
        ),
        Spec(33, 920013, "La mañana de Marta",
            "Marta se levanta todos los días a las siete. Primero se ducha y después se viste rápidamente porque el autobús pasa a las siete y media. Ayer, sin embargo, se quedó dormida. Cuando miró el reloj, ya eran las ocho menos cuarto. Se vistió en cinco minutos y salió corriendo sin desayunar. En la parada le preguntó a una señora si el autobús ya había pasado. La señora le dijo que sí, pero que había otro en diez minutos. Marta respiró aliviada. Mientras esperaba, compró un café y un cruasán en una cafetería cercana. Al llegar a la oficina, su compañera le dijo que el jefe había preguntado por ella. Por suerte, él todavía no había llegado. Marta se sentó, encendió el ordenador y se prometió que aquella noche pondría dos alarmas. Aquel día llegó al trabajo con el pelo aún mojado y la camisa algo arrugada. Su compañera le prestó un peine y le ofreció un poco de agua. Desde entonces, Marta deja la ropa preparada en la silla antes de dormir y pone el despertador lejos de la cama.",
            false,
            listOf(
                q("What time does Marta usually get up?", "At seven", "At half past seven", "At eight"),
                q("Why was yesterday different?", "She overslept", "She had to go to the doctor", "The bus was cancelled"),
                q("What did she do while waiting for the next bus?", "Bought coffee and a croissant", "Called her boss", "Walked briskly toward the office"),
            ),
        ),
        Spec(33, 920014, "Un favor entre amigos",
            "Carlos y Ana son vecinos desde hace muchos años. Ayer Carlos necesitaba pedir un favor, pero le daba vergüenza. Tenía que llevar a su madre al médico y no tenía coche porque estaba en el taller. Ana se dio cuenta de que Carlos estaba preocupado y le preguntó qué le pasaba. Él le explicó el problema y ella se ofreció inmediatamente a acompañarlos. A las diez pasó por su casa y los llevó al hospital. Mientras esperaban, Ana y la madre de Carlos hablaron de libros y de recetas antiguas. Al terminar la visita, Carlos le dio las gracias y le compró chocolate para su hija. Ana le dijo que no necesitaba nada, que para eso estaban los amigos. Desde aquel día, los dos se ayudan siempre que pueden y sus familias pasan los domingos juntas. El domingo siguiente, los dos fueron juntos al mercado y compraron fruta para toda la semana. Desde entonces, siempre se avisan cuando necesitan algo o cuando tienen una buena noticia. La verdad es que un buen vecino puede convertirse en un amigo para siempre.",
            false,
            listOf(
                q("Why didn't Carlos use his car?", "It was at the garage", "He had sold it", "He had lost his licence"),
                q("What did Ana do when she heard the problem?", "She offered to take them to the hospital", "She lent him her car", "She called a private taxi to pick them up"),
                q("How did Carlos thank Ana?", "He bought chocolate for her daughter", "He gave her a book", "He invited her family to a fancy dinner"),
            ),
        ),
        Spec(33, 920015, "La fiesta de cumpleaños",
            "El jueves fue el cumpleaños de mi abuelo y decidimos prepararle una fiesta. Mi tía se encargó de la comida y yo me ocupé de las bebidas. Aunque llovió durante toda la tarde, nadie se quejó. Sus amigos llegaron a las seis y le trajeron un álbum enorme con fotos antiguas. Mi abuelo se emocionó mucho al verlas. Luego le cantamos y le pedimos que cerrara los ojos para pedir un deseo. Él dijo que no necesitaba nada más, que ya tenía lo más importante. Nos quedamos todos callados porque no sabíamos qué contestar. Después mi prima tocó el violín y algunos vecinos cantaron con ella. A las once empezamos a recoger los platos y a limpiar la cocina. Mi abuelo nos abrazó a todos y nos dio las gracias. Fue una noche inolvidable y sé que él la recordará durante mucho tiempo. Al día siguiente, mi abuelo puso la foto más bonita del álbum en la pared del salón. Cada vez que venía visita, la mostraba con orgullo y contaba la historia de cada persona que aparecía en ella. Nosotros le escuchábamos aunque ya nos la hubiera contado mil veces.",
            false,
            listOf(
                q("What did the grandfather's friends bring?", "A large album of old photos", "A violin for the party", "A birthday cake"),
                q("How did the grandfather react to the photos?", "He was very moved", "He started crying and left the room", "He said he did not remember them"),
                q("What did the family do after the party?", "They cleaned the dishes and kitchen", "They went out to a restaurant", "They sat down and listened to music all night"),
            ),
        ),
        Spec(33, 920016, "Consejos para la ciudad",
            "Ayer mis padres me dieron algunos consejos antes de que me mudara a la ciudad. Mi padre me dijo que no caminara solo por calles vacías de noche y que llevara siempre la cartera cerrada. Mi madre, en cambio, me recomendó que hablara con los vecinos y que preguntara cualquier duda a la gente del barrio. También me dijo que me apuntara a alguna actividad cultural para conocer gente. Aunque al principio me molestaron un poco tantas advertencias, ahora entiendo que tenían razón. Hoy he decidido que me presentaré al director de la biblioteca y que buscaré un grupo de lectura. Además, voy a guardar los números de emergencia en el móvil. Si sigo estos consejos, estoy segura de que me adaptaré pronto y disfrutaré de la vida en la ciudad. He decidido escribir una lista con todo lo que voy a hacer durante mis primeros meses en la ciudad y revisarla cada domingo. Si consigo al menos la mitad de mis propósitos, me daré un pequeño premio. Así me sentiré más segura y con más confianza en mí misma.",
            false,
            listOf(
                q("What did the father advise?", "Not to walk alone on empty streets at night", "To join a reading club", "To ask the neighbours for help"),
                q("What did the mother recommend in particular?", "Talking to neighbours and joining cultural activities", "Never going out at night", "Buying a new mobile phone"),
                q("How does the speaker feel about the advice now?", "She understands that her parents were right", "She still finds it completely unnecessary", "She regrets having listened to them"),
            ),
        ),
        Spec(34, 920017, "La sorpresa de la abuela",
            "El sábado pasado organizamos una comida familiar sin decirle nada a mi abuela. Queríamos celebrar su setenta cumpleaños y pensamos que la mejor idea era reunir a todos en su casa. Mi madre había preparado una tarta enorme y mi tío había comprado flores. Sin embargo, cuando llegamos, la puerta estaba cerrada. Llamamos varias veces, pero nadie contestó. Mi tía recordó entonces que la abuela había ido por la mañana al mercado y que probablemente todavía no había vuelto. Esperamos en la calle durante media hora. Cuando por fin apareció, llevaba dos bolsas llenas de verduras y nos miró con sorpresa. Le dijimos que había llegado tarde a su propia fiesta. Ella se rió y nos abrió la puerta. Antes de comer, nos contó que había invitado a dos vecinas porque pensaba que íbamos a estar solos. Al final se sentaron todos a la mesa y pasamos una tarde maravillosa. Al despedirnos, la abuela nos dio a cada uno un tarro de mermelada casera que había preparado aquella misma mañana con las frutas del mercado. Ella siempre dice que la comida sabe mejor cuando se comparte con la familia.",
            false,
            listOf(
                q("Why did the family go to the grandmother's house?", "To celebrate her seventieth birthday", "To help her move house", "To pick up some vegetables"),
                q("Why was nobody home when they arrived?", "The grandmother had gone to the market", "She had travelled to another city", "She had forgotten the date"),
                q("Who else joined the meal?", "Two neighbours the grandmother had invited", "The grandmother's doctor", "The uncle's children"),
            ),
        ),
        Spec(34, 920018, "Cuando llegamos a la fiesta",
            "Cuando llegamos a la fiesta, casi todo el mundo ya había comido. Nosotros nos habíamos perdido en el camino porque nadie nos había explicado bien cómo llegar al salón. Mi amigo había puesto la dirección en el móvil, pero la batería se había agotado. Al final encontramos la casa gracias a un vecino que nos acompañó hasta la puerta. Cuando entramos, la música estaba muy alta y las mesas estaban llenas de platos vacíos. Pensé que ya no quedaría nada para nosotros, pero el anfitrión nos guardó un par de raciones en la cocina. Nos sentamos en la terraza y charlamos con unos compañeros de la universidad. Habían viajado allí desde otra ciudad y estaban muy contentos de haber venido. Antes de irnos, ayudamos a recoger las copas y dimos las gracias al anfitrión. Aunque llegamos tarde, la noche resultó divertida. Cuando volvimos a casa, nos reímos de lo ocurrido y decidimos que la próxima vez saldríamos con más tiempo y llevaríamos un mapa de papel por si acaso. La próxima vez llevaremos también algo de comer y bebida para compartir con el anfitrión.",
            false,
            listOf(
                q("Why were the speakers late?", "They had got lost on the way", "They had forgotten the invitation", "They were waiting for a friend"),
                q("Why couldn't they use the mobile phone?", "The battery had run out", "There was no signal in the area", "It was broken"),
                q("What did the host do for them?", "He kept some food for them", "He gave them a lift home", "He started the party again"),
            ),
        ),
        Spec(34, 920019, "El libro perdido",
            "Había buscado el libro durante semanas y ya había comprado otro ejemplar cuando mi hermana lo encontró. Lo había dejado en casa de mis padres el verano anterior y nadie lo había echado en falta. Cuando me lo devolvió, las primeras páginas estaban un poco dobladas y alguien había escrito algunas notas en los márgenes. Al principio me molestó un poco, pero después me di cuenta de que mi padre había leído el libro antes que yo. Las notas eran sus comentarios sobre los personajes y el final. Me senté en el salón y las leí todas seguidas. Fue como charlar con él sobre la historia, aunque hacía años que vivía en otra ciudad y no nos veíamos mucho. Esa noche lo llamé por teléfono y le pregunté por qué había subrayado aquella frase. Se rió y dijo que había olvidado que yo tenía el libro. Desde entonces siempre le pido que me recomiende una lectura. Le regalé el ejemplar nuevo a mi hermana y me quedé con el viejo, porque ahora tenía algo que el otro no tenía: las palabras de mi padre escritas en los márgenes.",
            false,
            listOf(
                q("Where was the book found?", "At the speaker's parents' house", "In a bookshop", "At the sister's office"),
                q("Whose notes were in the margins?", "The speaker's father's", "The sister's", "A previous owner's"),
                q("What did the speaker do after reading the notes?", "Called the father to talk about the book", "Bought another copy of the book", "Wrote a letter to the author"),
            ),
        ),
        Spec(35, 920020, "Una llamada de mi hermano",
            "Mi hermano me llamó anoche desde Argentina y me dijo que había encontrado un trabajo nuevo. Me explicó que trabajaba en una empresa de turismo y que le gustaba mucho el ambiente. También me aseguró que pronto podría ahorrar para visitarnos. Al principio pensé que me estaba gastando una broma, porque siempre había dicho que quería quedarse en nuestra ciudad. Sin embargo, la voz le sonaba muy seria y me contó muchos detalles del país. Le pregunté si pensaba quedarse allí para siempre y me contestó que todavía no lo sabía. Le dije que nos encantaría tenerlo en casa cuando quisiera venir. Cuando colgué, llamé a mi madre para contarle la noticia. Ella se alegró mucho, aunque también se emocionó un poco. Es normal: vivimos lejos y siempre echamos de menos a mi hermano, sobre todo en las fechas importantes. Le prometí que iríamos a visitarlo en cuanto tuviéramos vacaciones y que le llevaríamos productos típicos de nuestra tierra, porque decía que los echaba mucho de menos. Nos prometimos llamarnos más a menudo, aunque sea solo unos minutos para saber cómo estamos.",
            false,
            listOf(
                q("Where does the speaker's brother live?", "In Argentina", "In Spain", "In Brazil"),
                q("What did the brother assure the speaker?", "He would soon be able to save for a visit", "He had bought a house", "He would come back the next week"),
                q("How did the mother react to the news?", "She was happy but a little emotional", "She was disappointed", "She was angry at the brother"),
            ),
        ),
        Spec(35, 920021, "La carta del banco",
            "Ayer recibí una carta del banco en la que me explicaban que habían cambiado las condiciones de mi cuenta. Según decían, a partir del mes próximo tendría que pagar una comisión si no ingresaba un mínimo cada mes. Me pareció un abuso, así que decidí ir a la oficina para hablar con alguien. La empleada me escuchó con paciencia y me explicó que la norma era nueva y afectaba a muchos clientes. Le pregunté si podía hacer algo para evitarla y me propuso cambiar a un tipo de cuenta sin comisiones, aunque con menos ventajas. Estuve pensando un rato y acepté. Ella me pidió que firmara unos papeles y me aseguró que el cambio se haría efectivo en dos días. Al salir, me sentí mejor porque había resuelto el problema sin enfadarme. Además, la empleada me había tratado tan bien que ahora recomendaré aquella sucursal a mis amigos. Antes de salir, la empleada me dio su tarjeta y me pidió que la llamara si tenía cualquier duda. Ahora entiendo que a veces las explicaciones claras evitan muchos enfados. A partir de ahora leeré con más atención las cartas que me envíe el banco.",
            false,
            listOf(
                q("Why did the speaker go to the bank?", "Because of a change in account conditions", "To ask for a loan", "To open a savings account"),
                q("What did the employee offer?", "A different account without fees but with fewer advantages", "To close the account immediately", "A loan with no interest"),
                q("How did the speaker feel after leaving the bank?", "Better, because the problem was solved calmly", "Furious because the employee was rude", "Worried because the papers were missing"),
            ),
        ),
        Spec(35, 920022, "Un mensaje confuso",
            "Ayer recibí un mensaje de mi jefa en el que me pedía que la llamara urgente. Como no contestaba el teléfono, pensé que había pasado algo grave en la oficina. Salí corriendo de clase y la llamé desde el pasillo. Ella me dijo que no me preocupara, que simplemente quería confirmar si podía sustituir a un compañero durante la reunión de la tarde. Le expliqué que sí, pero que necesitaba preparar la presentación durante el recreo. Ella me dio las gracias y me pidió que le enviara el archivo antes de las dos. Cuando llegué a casa por la noche, me di cuenta de que no había escrito nada de lo ocurrido. Mañana se lo contaré a mis compañeros y seguro que se reirán conmigo. A veces un mensaje demasiado corto puede asustarnos sin motivo. Esa misma tarde preparé la presentación con calma y la envié antes de la hora acordada. La reunión salió muy bien y mi jefa me felicitó delante de todos mis compañeros. Aprendí que conviene leer los mensajes dos veces antes de preocuparse. Y mañana será otro día.",
            false,
            listOf(
                q("Why did the speaker call the boss?", "Because of an urgent message", "To ask for a holiday", "To cancel a meeting"),
                q("What did the boss actually want?", "To know if the speaker could replace a colleague meeting", "To complain about a report", "To offer a new job"),
                q("What must the speaker send before two?", "The file", "A message to the colleagues", "A signature"),
            ),
        ),
        Spec(35, 920023, "El regalo perfecto",
            "Quería hacerle un regalo especial a mi mejor amiga por su boda, pero no tenía demasiado dinero. Después de pensar durante varios días, se me ocurrió encargar un álbum con fotos de nuestra infancia. Pedí ayuda a mi madre, que guardaba muchas fotos antiguas en una caja. Estuvimos horas eligiendo las mejores y escribiendo pequeñas frases en el reverso de cada una. Mi amiga siempre decía que los regalos caros no tenían sentido si no venían acompañados de tiempo y cariño. Por eso, además del álbum, le preparé una cena en casa el día antes de la ceremonia. Cuando lo abrió, se emocionó y me abrazó sin decir nada. Su madre también se acercó a ver las fotos y nos contó historias que nosotras habíamos olvidado. Aquella noche entendí que lo más importante de un regalo no es su precio, sino el esfuerzo que hay detrás. Después de la boda, mi amiga me mandó una foto del álbum abierto en la mesa de su casa y me dijo que sería lo primero que se llevaría si algún día tenía que mudarse.",
            false,
            listOf(
                q("Why didn't the speaker buy an expensive gift?", "She didn't have much money", "She thought her friend already had everything", "The shops were closed"),
                q("Who helped the speaker with the album?", "Her mother", "Her friend's mother", "Her sister"),
                q("What did they do the night before the wedding?", "The speaker cooked a dinner at home", "They went to a restaurant", "They watched an old film"),
            ),
        ),
        Spec(36, 920024, "En la consulta del médico",
            "El martes por la mañana fui al médico porque llevaba varios días con dolor de garganta. En la sala de espera había muchas personas y tuve que esperar casi una hora. Cuando entré en la consulta, la doctora me preguntó qué me pasaba y le expliqué los síntomas. Me miró la boca y me tomó la temperatura. También me preguntó si tenía alergia a algún medicamento. Le dije que no y entonces me recetó un jarabe para la tos y unas pastillas para la fiebre. Me recomendó beber mucha agua y descansar durante el fin de semana. Antes de salir, me dio una cita para el lunes siguiente por si no mejoraba. Compré la medicina en la farmacia de debajo de casa y pasé todo el sábado en el sofá. Por suerte, el domingo ya me sentía mucho mejor. El lunes volví al trabajo todavía con un poco de tos, pero ya casi no tenía fiebre. Mis compañeros me preguntaron qué me había dicho la doctora y les conté que solo necesitaba descansar y beber agua. El médico también me recomendó evitar las bebidas frías durante unos días.",
            false,
            listOf(
                q("Why did the speaker go to the doctor?", "A sore throat that had lasted several days", "A broken arm", "A bad headache"),
                q("What did the doctor prescribe?", "Syrup for the cough and pills for the fever", "An injection and some vitamins", "Only a special drink"),
                q("What did the doctor recommend?", "Drinking water and resting for the weekend", "Going back to work immediately", "Doing exercise every morning"),
            ),
        ),
        Spec(36, 920025, "La casa de mis vecinos",
            "Mis vecinos son una familia encantadora que vive en el piso de al lado. Hace poco reformaron su cocina y nos invitaron a ver cómo había quedado. Quitaron la pared que separaba la cocina del salón y pusieron una ventana más grande para tener más luz. También compraron una nevera nueva y una mesa de madera para seis personas. El marido trabaja en una empresa de muebles y él mismo hizo la estantería del salón. Su hija pequeña nos enseñó su habitación, que está pintada de azul y llena de dibujos. Me sorprendió lo bien que habían aprovechado el espacio, porque el piso no es demasiado grande. Nosotros estamos pensando en cambiar la alfombra del salón y quizá comprar unas cortinas nuevas. Tal vez les pidamos consejo antes de empezar. Lo mejor de todo es que, desde que llegaron, siempre están dispuestos a ayudarnos con cualquier cosa. Al terminar la visita, nos invitaron a un refresco en su nueva cocina y estuvimos hablando de las reformas durante un buen rato. Su hija nos enseñó los dibujos que había hecho para la pared.",
            false,
            listOf(
                q("What did the neighbours recently renovate?", "Their kitchen", "Their bedroom", "The building entrance"),
                q("What did the husband make himself?", "A shelf for the living room", "The kitchen table", "A wardrobe for his daughter"),
                q("What are the speaker's neighbours always ready to do?", "Help with anything they need", "Invite them to dinner every night", "Lend them their car"),
            ),
        ),
        Spec(36, 920026, "La cena del domingo",
            "En mi familia, la cena del domingo es la comida más importante de la semana. Normalmente, nos reunimos en casa de mis padres y cocinamos entre todos. Mi madre prepara la carne o el pescado, y mi hermano y yo nos encargamos de las verduras y de la ensalada. Mi padre siempre pone su postre especial, que es un pastel de queso que le sale buenísimo. A veces también viene mi abuela y entonces ella hace la sopa. Cuando terminamos de comer, recogemos los platos y nos sentamos en el salón a tomar un café. Es el único momento en que podemos hablar tranquilamente de lo que ha pasado durante la semana. Ayer nos contó mi hermano que había empezado un curso de fotografía y que le estaba gustando mucho. Todos estuvimos de acuerdo en que debería enseñarnos algunas de sus fotos cuando las tuviera listas. Cuando el pastel estuvo listo, mi padre nos sirvió un trozo a cada uno y nos preguntó qué pensábamos. Todos dijimos que era el mejor que había hecho hasta entonces y él se puso muy contento.",
            false,
            listOf(
                q("Where does the family usually have Sunday dinner?", "At the parents' house", "In a restaurant", "At the grandmother's house"),
                q("What does the father prepare?", "A delicious cheesecake", "The soup", "The salad"),
                q("What news did the brother share?", "He had started a photography course", "He was going to move abroad", "He had bought a new car"),
            ),
        ),
        Spec(36, 920027, "Un mercado muy especial",
            "El jueves por la mañana mis amigos y yo fuimos a un mercado que se celebra en la plaza del ayuntamiento. Hay puestos de fruta, de pan, de queso y de artesanía. Me llamó la atención una señora que vendía jabones caseros con olor a lavanda. Compramos un trozo de queso de cabra y unas galletas de chocolate. Mientras paseábamos, escuchamos a un grupo que tocaba música tradicional y mucha gente bailaba. A la hora de comer nos sentamos en la terraza de un bar y probamos una sopa de verduras que estaba riquísima. También compré una jarra de cerámica para regalarle a mi vecina, porque sé que le gustan mucho las cosas hechas a mano. Aunque hizo un poco de frío por la mañana, después salió el sol y pasamos un día estupendo. Volveremos el mes que viene. Al salir del mercado, pasamos por la panadería y compramos un pan grande para la cena. Aún quedaba mucha gente en la plaza y el ambiente era muy alegre, así que decidimos quedarnos un rato más. La próxima vez llevaré una cesta más grande para comprar más productos locales.",
            false,
            listOf(
                q("What did the speaker buy for the neighbour?", "A ceramic jug", "A piece of cheese", "Homemade soap"),
                q("What did they eat at the bar?", "A vegetable soup", "A chocolate cake", "A plate of grilled fish"),
                q("When will they return to the market?", "Next month", "Next week", "Next year"),
            ),
        ),
        Spec(37, 920028, "Un viaje de trabajo",
            "La semana pasada tuve que viajar a Salamanca por motivos de trabajo. Salí de casa muy temprano y llegué al hotel sobre las once. Después de dejar la maleta, cogí el tranvía y me reuní con el equipo en la oficina. La reunión duró tres horas y nos explicaron cómo funcionaba el nuevo proyecto. Por la tarde pude pasear por la ciudad y visitar la plaza mayor. Me gustó mucho la universidad y las calles llenas de piedra. Cené en un restaurante pequeño con dos españoles y les pregunté cómo se movían por la ciudad. Ellos me dijeron que el coche no era necesario y que lo mejor era caminar. Al día siguiente terminé mi trabajo y volví en tren. El viaje fue agotador, pero me sentí satisfecho porque todo había salido según lo previsto. En el hotel me explicaron que había una piscina y un gimnasio, aunque no tuve tiempo de usarlos. Antes de coger el tren, compré un recuerdo para mi familia en una tienda de la estación. En el tren aproveché para leer un poco y descansar antes de volver a casa.",
            false,
            listOf(
                q("Why did the speaker travel to Salamanca?", "For work", "For a holiday", "To visit relatives"),
                q("How did the speaker get to the office?", "By tram", "By car", "On foot"),
                q("What did the Spanish colleagues say about getting around the city?", "It is best to walk", "You must rent a car", "The buses are always crowded"),
            ),
        ),
        Spec(37, 920029, "Perdidos en la ciudad",
            "Cuando llegamos a la ciudad por primera vez, nos perdimos enseguida. Habíamos tomado el metro en la estación y luego caminamos en la dirección equivocada durante media hora. No teníamos internet y mi mapa estaba en español, pero nadie nos entendía porque no hablábamos bien el idioma. Al final, una chica que estudiaba medicina nos preguntó si necesitábamos ayuda. Le mostramos la dirección del hotel y ella se ofreció a acompañarnos. Nos explicó que el edificio estaba a quince minutos y que no había tren hasta el centro. Por el camino nos dio algunos consejos sobre los lugares que debíamos visitar y los mercados donde se comía mejor. Llegamos al hotel cansados, pero con la impresión de que la gente de aquella ciudad era muy amable. Cuando por fin entramos en el hotel, el recepcionista nos dijo que habíamos llegado al edificio correcto y nos ofreció un plano de la ciudad. Nos pareció un detalle muy amable después de un día tan largo. Desde entonces siempre llevo un mapa descargado en el móvil cuando visito una ciudad nueva. Fue una aventura que nunca olvidaremos.",
            false,
            listOf(
                q("Why couldn't they ask for help easily?", "They did not speak the language well", "They had no money", "They were in a hurry"),
                q("Who helped them find the hotel?", "A medical student", "A taxi driver", "A shop assistant"),
                q("What advice did she give them?", "Places to visit and markets with good food", "To take a taxi everywhere", "To visit the station museum"),
            ),
        ),
        Spec(37, 920030, "La entrevista de trabajo",
            "Ayer tuve una entrevista para un puesto en una empresa de viajes. Antes de salir de casa repasé mi currículum y practiqué algunas respuestas en voz alta. Cuando llegué, tuve que esperar en una sala con otros tres candidatos. Estaba muy nervioso, pero me recordé que había preparado bien el examen. Me recibieron dos personas: el director y la jefa de recursos humanos. Me preguntaron por qué quería trabajar allí y les expliqué que me gustaba mucho el trato con la gente. También me hicieron algunas preguntas en inglés. Aunque me costó un poco responder, creo que lo hice bien. Al final me dijeron que me avisarían el viernes. Cuando salí a la calle, me sentí más tranquilo. Hoy he decidido que, si no me aceptan, seguiré buscando trabajo porque la experiencia me ha servido para aprender. A la salida, el director me acompañó hasta la puerta y me dijo que me llamaría personalmente para darme la respuesta final. Aunque estaba nervioso, me fui a casa satisfecho por haber dado lo mejor de mí. Ahora solo queda esperar la respuesta y seguir con mis estudios mientras tanto.",
            false,
            listOf(
                q("How did the speaker prepare for the interview?", "Reviewed the CV and practised answers aloud", "Studied English all morning", "Researched the company's clients"),
                q("How many people conducted the interview?", "Two", "One", "Four"),
                q("When will the company contact the speaker?", "On Friday", "The next morning", "At the end of the month"),
            ),
        ),
        Spec(30, 920031, "Held-out: El mensaje del museo",
            "El miércoles, un empleado del museo local encontró una carta antigua escondida detrás de un cuadro. La carta había sido escrita por un pintor del siglo XIX que había vivido muchos años en la ciudad. En ella contaba que había dejado su cuadro favorito en una casa de campo por miedo a perderlo durante una guerra. El empleado llevó la carta a la directora del museo, que decidió investigar el caso. Después de varias semanas de búsqueda, una familia del pueblo anunció que todavía conservaba un cuadro sin firmar en el salón de su casa. Los historiadores lo examinaron y confirmaron que era del mismo pintor. Ahora el museo prepara una exposición especial con el cuadro y la carta. La exposición abrirá al público el mes que viene y todos los vecinos esperan verla con curiosidad. Los vecinos están tan entusiasmados que algunos ya se han ofrecido como voluntarios para explicar el cuadro a los visitantes durante el primer mes de la exposición. El cuadro, según parece, lleva más de cien años en la misma familia del pueblo. Todos quieren verlo cuanto antes.",
            true,
            listOf(
                q("Where did the museum employee find the old letter?", "Behind a painting", "In the museum garden", "Inside a book"),
                q("What does the museum plan to do next month?", "Open a special exhibition", "Sell the painting", "Close the museum for repairs"),
            ),
        ),
        Spec(31, 920032, "Held-out: La feria del pueblo",
            "Si el tiempo lo permite, el año que viene nuestro pueblo organizará una feria de artesanía más grande que la de este año. Los organizadores esperan que vengan artesanos de otras regiones y que los visitantes puedan comprar productos hechos a mano. Aunque todavía faltan meses, ya han empezado a preparar el programa. Si consiguen el dinero necesario, construirán una carpa para las actuaciones musicales y mejorarán la iluminación de la plaza. Los vecinos creen que la feria ayudará a los pequeños comercios y también dará a conocer el pueblo. Sin embargo, algunos están preocupados por el tráfico y piden que se organicen más aparcamientos. En la última reunión, el alcalde prometió estudiar la propuesta y tomar una decisión antes de diciembre. Sea cual sea el resultado, todos coinciden en que hace falta dinamizar la vida cultural del lugar. Además, los organizadores quieren incluir talleres para niños y una zona dedicada a la gastronomía local, con la esperanza de atraer a familias de toda la comarca. El ayuntamiento también ha prometido revisar el transporte público para esos días. Será una fiesta inolvidable para el pueblo.",
            true,
            listOf(
                q("What does the town hope to do next year?", "Hold a bigger crafts fair", "Build a new school", "Open a train station"),
                q("What are some neighbours worried about?", "Traffic and parking", "The weather", "The price of the tickets"),
            ),
        ),
        Spec(32, 920033, "Held-out: Unas vacaciones distintas",
            "Este verano mis padres querían que fuéramos todos juntos a la playa como siempre, pero yo preferí que alquiláramos una casa en la montaña. Al principio mi madre no estaba muy convencida, aunque mi padre pensaba que era una buena idea. Al final decidimos probar y reservamos una casa pequeña cerca de un lago. Aunque no había tantas tiendas como en la costa, el paisaje era impresionante. Todos los días hacíamos una ruta por el bosque y por la tarde jugábamos a las cartas. Mi hermana, que nunca quería salir de casa, se animó a practicar senderismo con nosotros. Espero que repitamos la experiencia el año que viene, porque hemos vuelto más unidos y con menos estrés que otras veces. Mis padres dicen que ojalá hubiera hecho antes esta propuesta. El último día subimos hasta un mirador y desde allí pudimos ver todo el valle. Hicimos muchas fotos y prometimos volver el próximo verano, aunque fuera solo por unos días. Mis padres dicen que ahora entienden por qué yo prefería la montaña a la playa. Ojalá podamos repetirlo pronto. Lo recordaremos siempre.",
            true,
            listOf(
                q("Where did the family finally spend the summer?", "In a small house near a lake in the mountains", "In a hotel on the coast", "At their old beach apartment"),
                q("What did the sister do that she had never wanted to do before?", "Go hiking", "Play cards", "Swim in the lake"),
            ),
        ),
        Spec(33, 920034, "Held-out: El ordenador prestado",
            "El lunes por la mañana, Daniel se dio cuenta de que había olvidado el ordenador en casa. Como tenía que entregar un trabajo aquella tarde, le pidió a su compañera Clara que le prestara el suyo. Ella lo abrió y le explicó cómo guardar los archivos en una carpeta. Mientras Daniel escribía, Clara aprovechó para leer un libro. Al terminar el trabajo, él le dio las gracias y le compró un café en la cafetería del edificio. Cuando volvió a su casa por la noche, comprobó que había copiado el documento en su correo electrónico. A la mañana siguiente, se acordó de felicitar a Clara por su presentación. Ella se rio y le dijo que el café le había dado mucha energía. Desde entonces, los dos intercambian apuntes y se ayudan siempre que alguno tiene un examen importante. Al final del curso, Daniel le regaló a Clara un libro con una nota de agradecimiento, y ella lo guardó en su estantería como recuerdo de aquel día tan divertido. Desde aquel día, Daniel siempre revisa su mochila antes de salir de casa por la mañana.",
            true,
            listOf(
                q("What had Daniel forgotten at home?", "His computer", "His folder", "His mobile phone"),
                q("How did Daniel thank Clara?", "He bought her a coffee", "He gave her his notes", "He lent her his computer"),
            ),
        ),
    )

    private val FIRST_VOCAB_ORDER = mapOf(
        30 to 3, 31 to 3, 32 to 3, 33 to 4, 34 to 3, 35 to 3, 36 to 3, 37 to 4,
    )

    val payloads: List<ReadingUnitPayload> by lazy {
        val vocabLessonsByUnit = SpanishB1VocabData.payloads.associate { it.unitId to it.lessons.size }
        var nextLessonId = 5500
        var nextChallengeId = 11_000_000
        var nextOptionId = 110_000_000

        val visibleByUnit = SPECS.filter { !it.heldOut }.groupBy { it.unitId }
        val heldOutSpecs = SPECS.filter { it.heldOut }

        val result = mutableListOf<ReadingUnitPayload>()
        val lessonIds = mutableMapOf<Int, Int>()
        for (unitId in (30..37)) {
            val specs = visibleByUnit[unitId].orEmpty()
            if (specs.isEmpty()) continue
            val lessonId = nextLessonId++
            lessonIds[unitId] = lessonId
            val lessons = mutableListOf(
                LessonEntity(
                    id = lessonId,
                    unitId = unitId,
                    title = "Reading: " + specs.first().title,
                    orderIndex = FIRST_VOCAB_ORDER.getValue(unitId) + vocabLessonsByUnit.getValue(unitId),
                ),
            )
            val passages = mutableListOf<ReadingPassageEntity>()
            val challenges = mutableListOf<ChallengeEntity>()
            val options = mutableListOf<ChallengeOptionEntity>()
            var passageOrder = 0
            var challengeOrder = 0
            specs.forEach { spec ->
                passages += ReadingPassageEntity(
                    id = spec.passageId,
                    unitId = unitId,
                    lessonId = lessonId,
                    title = spec.title,
                    body = spec.body,
                    audioSrc = readingPassageAudioSrc(spec.passageId),
                    orderIndex = passageOrder++,
                )
                spec.questions.forEach { question ->
                    val challengeId = nextChallengeId++
                    challenges += ChallengeEntity(
                        id = challengeId,
                        lessonId = lessonId,
                        type = ChallengeType.STORY,
                        question = question.prompt,
                        orderIndex = challengeOrder++,
                        passageId = spec.passageId,
                    )
                    val choices = listOf(question.correct to true) + question.distractors.map { it to false }
                    choices.forEach { (text, correct) ->
                        options += ChallengeOptionEntity(
                            id = nextOptionId++,
                            challengeId = challengeId,
                            text = text,
                            correct = correct,
                        )
                    }
                }
            }
            result += ReadingUnitPayload(unitId, lessons, passages, challenges, options)
        }

        // Held-out passages: unseen texts for the B1 checkpoint, attached to the
        // unit 30 reading lesson (which keeps its visible challenges).
        val hostUnit = 30
        val hostLessonId = lessonIds.getValue(hostUnit)
        val hostPayload = result.first { it.unitId == hostUnit }
        val extraPassages = mutableListOf<ReadingPassageEntity>()
        val extraChallenges = mutableListOf<ChallengeEntity>()
        val extraOptions = mutableListOf<ChallengeOptionEntity>()
        var passageOrder = 0
        var challengeOrder = hostPayload.challenges.size
        heldOutSpecs.forEach { spec ->
            extraPassages += ReadingPassageEntity(
                id = spec.passageId,
                unitId = hostUnit,
                lessonId = hostLessonId,
                title = spec.title,
                body = spec.body,
                audioSrc = readingPassageAudioSrc(spec.passageId),
                orderIndex = passageOrder++,
            )
            spec.questions.forEach { question ->
                val challengeId = nextChallengeId++
                extraChallenges += ChallengeEntity(
                    id = challengeId,
                    lessonId = hostLessonId,
                    type = ChallengeType.STORY,
                    question = question.prompt,
                    orderIndex = challengeOrder++,
                    heldOut = true,
                    passageId = spec.passageId,
                    grammaticalFocus = "es.reading.b1",
                    ruleText = "Read the passage carefully and choose the option that matches what the text says.",
                )
                val choices = listOf(question.correct to true) + question.distractors.map { it to false }
                choices.forEach { (text, correct) ->
                    extraOptions += ChallengeOptionEntity(
                        id = nextOptionId++,
                        challengeId = challengeId,
                        text = text,
                        correct = correct,
                    )
                }
            }
        }
        val merged = ReadingUnitPayload(
            unitId = hostUnit,
            lessons = hostPayload.lessons,
            passages = hostPayload.passages + extraPassages,
            challenges = hostPayload.challenges + extraChallenges,
            options = hostPayload.options + extraOptions,
        )
        result.map { if (it.unitId == hostUnit) merged else it }
    }
}
