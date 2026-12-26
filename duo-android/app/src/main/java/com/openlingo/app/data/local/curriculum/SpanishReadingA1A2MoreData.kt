package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.models.ChallengeType

/**
 * Second batch of graded Spanish A1/A2 reading passages (Phase 2): 20 A1
 * passages attached to units 10-17 and 20 A2 passages attached to units 18-19,
 * each with three comprehension questions. Lessons are appended after the
 * vocabulary lessons in each unit (see SpanishA1A2VocabData.FIRST_ORDER).
 */
object SpanishReadingA1A2MoreData {

    private data class Question(val prompt: String, val correct: String, val distractors: List<String>)
    private data class Spec(
        val unitId: Int,
        val passageId: Int,
        val title: String,
        val body: String,
        val questions: List<Question>,
    )

    private fun q(prompt: String, correct: String, w1: String, w2: String) =
        Question(prompt, correct, listOf(w1, w2))

    private val SPECS: List<Spec> = listOf(
        Spec(10, 910011, "La mañana de Ana",
            "Ana se levanta a las siete. Desayuna pan y leche. Después va a la escuela en autobús. Habla con su amiga Marta. A las dos come en casa con su familia. Por la tarde estudia y lee un libro. Se acuesta a las diez.",
            listOf(
                q("What does Ana have for breakfast?", "Bread and milk", "Coffee and fruit", "Eggs and water"),
                q("How does Ana go to school?", "By bus", "On foot", "By train"),
                q("Who does Ana talk to?", "Her friend Marta", "Her Spanish teacher", "Her brother"),
            ),
        ),
        Spec(10, 910012, "Un saludo nuevo",
            "Hoy es el primer día de clase de Pablo. Entra en el aula y dice: «Buenos días». La profesora se llama señora Ruiz. Ella dice: «Hola, Pablo. ¿Cómo estás?». Pablo contesta: «Muy bien, gracias». Después se sienta con dos compañeros.",
            listOf(
                q("What does Pablo say when he enters?", "Good morning", "Good night", "See you later"),
                q("What is the teacher's name?", "Mrs Ruiz", "Mrs Martín", "Miss Ana"),
                q("Where does Pablo sit?", "With two classmates", "Next to the teacher", "By the window alone"),
            ),
        ),
        Spec(10, 910013, "En la escuela",
            "Me llamo Lucía y tengo ocho años. Mi escuela es grande y tiene un patio bonito. Mi clase tiene veinte alumnos. Todos los días aprendo palabras nuevas y dibujo. Mi maestra es muy amable. Juego con mis amigos en el patio.",
            listOf(
                q("How old is Lucía?", "Eight", "Ten", "Six"),
                q("What does Lucía do in class?", "She learns new words and draws", "She sings and dances with friends", "She plays football"),
                q("Where does Lucía play with her friends?", "In the school playground", "In the upstairs classroom", "At the market"),
            ),
        ),
        Spec(11, 910014, "Mi mejor amigo",
            "Mi mejor amigo se llama Carlos. Es alto y tiene el pelo negro. Vivimos en la misma calle. Los sábados vamos al parque y jugamos al fútbol con otros amigos. Después comemos un helado. La familia de Carlos es muy simpática.",
            listOf(
                q("What is Carlos like?", "Tall with black hair", "Short with brown hair", "Tall and blonde"),
                q("What do they do on Saturdays?", "Play football in the park and eat ice cream", "Go to the afternoon cinema and eat hot pizza", "Study at home"),
                q("Where does Carlos live?", "On the same street as the speaker", "In another city", "Directly next to the primary school"),
            ),
        ),
        Spec(11, 910015, "Los abuelos",
            "Mis abuelos viven en un pueblo pequeño. Su casa es blanca y tiene un jardín. Mi abuela cocina muy bien. Mi abuelo lee el periódico por la mañana. Los domingos vamos a visitarlos. Comemos juntos y hablamos de la familia.",
            listOf(
                q("Where do the grandparents live?", "In a small village", "In a big noisy city", "Near the sea"),
                q("What does the grandmother do well?", "She cooks well", "She sings well", "She draws well"),
                q("When does the family visit them?", "On Sundays", "On Mondays", "Every morning"),
            ),
        ),
        Spec(11, 910016, "El cumpleaños de Marta",
            "Hoy es el cumpleaños de Marta y tiene diez años. Su madre hace un pastel de chocolate. Los amigos de Marta llegan a las cinco con regalos. Ella abre los regalos y sonríe. Todos cantan «feliz cumpleaños» y comen tarta.",
            listOf(
                q("How old is Marta today?", "Ten", "Nine", "Eleven"),
                q("What kind of cake does her mother make?", "Chocolate cake", "Fruit cake", "Cheese cake"),
                q("What do the friends bring?", "Presents", "Books for school", "Food for dinner"),
            ),
        ),
        Spec(12, 910017, "El desayuno",
            "Por la mañana, mi padre prepara el desayuno. Yo tomo un vaso de leche y una tostada. Mi hermana come fruta y bebe agua. Mi madre toma café con leche. Después de desayunar, todos salimos de casa.",
            listOf(
                q("What does the speaker drink at breakfast?", "A glass of milk", "Coffee", "Fresh orange juice"),
                q("What does the sister eat?", "Fruit", "Toast", "Eggs"),
                q("What does the mother drink?", "Coffee with milk", "Tea with lemon", "Water"),
            ),
        ),
        Spec(12, 910018, "En el restaurante",
            "Ayer mi familia y yo fuimos a un restaurante. Pedimos una ensalada para empezar. Yo comí pollo con patatas y mi padre comió pescado. Mi madre pidió sopa. De postre tomamos helado. El camarero fue muy amable y la comida estuvo deliciosa.",
            listOf(
                q("What did the speaker eat?", "Chicken with potatoes", "Fish and rice", "Warm soup and toasted bread"),
                q("What did the mother order?", "Soup", "Salad", "Ice cream"),
                q("How was the food?", "Delicious", "Cold and bad", "Too expensive"),
            ),
        ),
        Spec(12, 910019, "La cena de la familia",
            "Cada noche cenamos juntos en la cocina. Hoy mi madre cocina pasta con tomate. Yo pongo la mesa y mi hermano trae el agua. Mi padre corta el pan. Hablamos del día y luego recogemos los platos. A las diez todos estamos cansados.",
            listOf(
                q("What does the mother cook tonight?", "Pasta with tomato", "Fish with salad", "Rice with chicken"),
                q("What does the brother bring?", "Water", "Bread", "Plates"),
                q("What do they do after dinner?", "They clear the plates", "They watch a film", "They go out to the park"),
            ),
        ),
        Spec(13, 910020, "El sábado de Pablo",
            "El sábado Pablo no va a la escuela. Por la mañana ayuda a su madre en la casa. Después va en bicicleta al mercado y compra fruta. Por la tarde juega con su perro en el parque. Por la noche lee un libro y escucha música.",
            listOf(
                q("What does Pablo do in the morning?", "He helps his mother at home", "He plays outside with his dog", "He goes to school"),
                q("How does Pablo go to the market?", "By bicycle", "By bus", "On foot"),
                q("What does Pablo do at night?", "He reads and listens to music", "He goes to the cinema with friends", "He plays football"),
            ),
        ),
        Spec(13, 910021, "Trabajo y estudio",
            "Soy Marta y trabajo en una oficina. Todos los días empiezo a las nueve. Por la tarde estudio inglés en una escuela. Me gusta mucho leer y escuchar música. Los domingos descanso y cocino para mi familia. Nunca trabajo los domingos.",
            listOf(
                q("Where does Marta work?", "In an office", "In a school", "In a restaurant"),
                q("What does Marta study in the afternoon?", "English", "Spanish", "Music"),
                q("What does Marta do on Sundays?", "She rests and cooks for her family", "She goes to the downtown office early", "She studies English"),
            ),
        ),
        Spec(14, 910022, "La farmacia",
            "Mi abuela no se siente bien hoy. Tiene un poco de fiebre y tose. Vamos juntos a la farmacia que está cerca de casa. El farmacéutico le da una medicina. Mi abuela debe beber mucha agua y descansar en la cama.",
            listOf(
                q("Where do they go?", "To the pharmacy", "To the park", "To the shopping centre"),
                q("What does the grandmother have?", "A little fever and a cough", "A broken arm", "A bad stomach ache and cold"),
                q("What must the grandmother do?", "Drink water and rest in bed", "Go to work", "Take a long walk in the park"),
            ),
        ),
        Spec(14, 910023, "Un paseo por la ciudad",
            "Vivo en una ciudad pequeña. Hoy camino por el centro con mi amigo. Pasamos delante del museo y de la iglesia. La tienda de libros está a la derecha. A la izquierda hay un café y un parque. Compramos un mapa en la tienda.",
            listOf(
                q("What do they see near the church?", "A bookshop to the right", "A large hospital to the left", "A station behind them"),
                q("What is on the left?", "A café and a park", "A museum and a school", "A market and a bank"),
                q("What do they buy?", "A map", "A book", "A coffee"),
            ),
        ),
        Spec(15, 910024, "Mi casa nueva",
            "Mi familia vive en una casa nueva. Tiene tres habitaciones y un baño. La cocina es pequeña pero muy limpia. Mi cuarto tiene una cama, una mesa y una lámpara. En el salón hay un sofá azul. Delante de la casa hay un jardín con flores.",
            listOf(
                q("How many rooms does the house have?", "Three rooms", "Two rooms", "Five rooms"),
                q("What colour is the sofa?", "Blue", "Green", "Red"),
                q("What is in front of the house?", "A garden with flowers", "A shop", "A wide sunny green park"),
            ),
        ),
        Spec(15, 910025, "La habitación de Luis",
            "La habitación de Luis es pequeña y está muy ordenada. La cama está al lado de la ventana. Encima de la mesa hay un libro y un reloj. El armario está detrás de la puerta. Luis dice que su habitación es su lugar favorito de la casa.",
            listOf(
                q("Where is the bed?", "Next to the window", "Directly behind the door", "In the kitchen"),
                q("What is on the desk?", "A book and a clock", "A lamp and a photo", "A computer and a phone"),
                q("Where is the wardrobe?", "Behind the door", "In front of the window", "Next to the bed"),
            ),
        ),
        Spec(15, 910026, "En el jardín",
            "El jardín de mi casa es muy grande. Por la mañana mi padre riega las plantas. Mi madre corta las flores. Nuestro perro corre por el jardín. Hay un árbol alto cerca de la pared. En verano nos gusta comer al lado del árbol.",
            listOf(
                q("What does the father do in the morning?", "He waters the plants", "He trims the garden flowers", "He walks the dog"),
                q("Where does the dog run?", "In the garden", "In the house", "In the street"),
                q("Where do they like to eat in summer?", "Next to the tree", "In the kitchen", "By the window"),
            ),
        ),
        Spec(16, 910027, "De compras",
            "Hoy voy a comprar ropa con mi hermana. Ella busca una camisa azul y yo busco unos zapatos. En la tienda hay muchas cosas bonitas. Los zapatos son cómodos pero caros. Mi hermana compra la camisa y yo todavía pienso.",
            listOf(
                q("What does the sister look for?", "A blue shirt", "Red shoes", "A black dress"),
                q("What does the speaker look for?", "Shoes", "A shirt", "A jacket"),
                q("Why doesn't the speaker buy the shoes?", "They are expensive", "They are small", "They are ugly"),
            ),
        ),
        Spec(16, 910028, "Cuánto cuesta",
            "En el mercado pregunto: «¿Cuánto cuesta esta manzana?». El vendedor dice: «Un euro». Compro cuatro manzanas y un poco de queso. Pago con dinero en efectivo. El mercado está muy lleno hoy. La fruta es fresca y barata.",
            listOf(
                q("How much does one apple cost?", "One euro", "Two euros", "Fifty cents"),
                q("How does the speaker pay?", "In cash", "By card", "With a mobile phone"),
                q("What does the speaker think of the fruit?", "Fresh and cheap", "Old and expensive", "Sweet but dry"),
            ),
        ),
        Spec(17, 910029, "En la consulta",
            "Hoy Elena está enferma. Tiene dolor de estómago y no quiere comer. Su madre la lleva al médico. La doctora la escucha y le dice que debe descansar. También le da una medicina. Elena vuelve a casa y duerme toda la tarde.",
            listOf(
                q("What hurts Elena?", "Her stomach", "Her head", "Her back"),
                q("Who takes Elena to the doctor?", "Her mother", "Her father", "Her teacher"),
                q("What does the doctor tell Elena to do?", "Rest and take medicine", "Go to school", "Eat a big warm restaurant meal"),
            ),
        ),
        Spec(17, 910030, "Un dolor de cabeza",
            "Carlos trabaja mucho hoy. Después de leer muchas horas, le duele la cabeza. Su hermana le dice que beba agua y que cierre los ojos un momento. Carlos descansa diez minutos y se siente mejor. Luego vuelve a su trabajo.",
            listOf(
                q("Why does Carlos have a headache?", "He has been reading for many hours", "He has not eaten", "He has been running outside for too long"),
                q("What does his sister tell him to do?", "Drink water and close his eyes", "Take a cold tablet and go to bed", "Go for a long walk"),
                q("How does Carlos feel after resting?", "Better", "Worse", "Tired and hungry"),
            ),
        ),
        Spec(18, 910031, "El fin de semana",
            "El viernes por la tarde terminé el trabajo y fui al supermercado. Compré pan, leche y fruta para toda la semana. Después llamé a mi hermana y quedamos para cenar. Cenamos en un restaurante pequeño cerca de la plaza. Hablamos mucho y nos reímos. Volví a casa a las once y dormí hasta las nueve del sábado. Fue un comienzo de fin de semana muy tranquilo. El sábado por la mañana desayuné despacio y luego fui a dar un paseo por el parque.",
            listOf(
                q("Where did the speaker go after work?", "To the supermarket", "To the cinema", "To the local library"),
                q("What did the speaker and sister do?", "They had dinner and talked", "They watched a film", "They went shopping downtown"),
                q("What time did the speaker get home?", "At eleven", "At nine", "At midnight"),
            ),
        ),
        Spec(18, 910032, "Una tarde en el museo",
            "El domingo pasado visité el museo de la ciudad con mi prima. Llegamos a las diez y compramos las entradas. Vimos cuadros muy antiguos y escuchamos una explicación sobre la historia local. A mediodía comimos en el café del museo. Mi prima compró un libro y yo compré unas postales. Las compramos para nuestra abuela. Volvimos a casa cansados pero contentos. Antes de volver, nos sentamos un rato en la plaza y hablamos de nuestros cuadros favoritos. Fue una tarde muy agradable.",
            listOf(
                q("Who did the speaker visit the museum with?", "With a cousin", "With a teacher", "With a friend from work"),
                q("What did they listen to?", "An explanation about local history", "A concert", "A story about the painter"),
                q("What did they buy for their grandmother?", "Postcards", "A book", "A painting"),
            ),
        ),
        Spec(18, 910033, "La fiesta sorpresa",
            "La semana pasada preparamos una fiesta sorpresa para mi padre. Mi madre cocinó una tarta y yo compré los refrescos. Mis tíos llegaron a las seis con flores. Cuando mi padre abrió la puerta, todos gritamos: «¡Feliz cumpleaños!». Él se sorprendió mucho y nos abrazó. Comimos, cantamos y hablamos de su infancia. A las once recogimos todo y nos acostamos. Mi padre nos contó después que nunca había imaginado una fiesta tan bonita en casa. Todos guardamos fotos de aquella noche.",
            listOf(
                q("Who was the party for?", "The speaker's father", "The speaker's mother", "The speaker's uncle"),
                q("What did the speaker buy?", "Soft drinks", "A cake", "Flowers"),
                q("How did the father react?", "He was surprised and hugged them", "He was angry", "He said nothing and left"),
            ),
        ),
        Spec(18, 910034, "Un día de lluvia",
            "Ayer llovió todo el día. No pude salir a caminar, así que me quedé en casa. Leí dos capítulos de una novela y escuché música. Por la tarde llamé a mi amigo y hablamos un rato. Él estaba en la montaña y me dijo que hacía frío. Preparé una sopa caliente para cenar. Antes de dormir miré por la ventana y la lluvia había parado. También ordené un poco mi habitación y encontré unas fotos antiguas de la familia. Me sentí tranquilo en casa.",
            listOf(
                q("Why did the speaker stay at home?", "Because it rained all day", "Because they were ill", "Because they had visitors"),
                q("Where was the friend?", "In the mountains", "At work", "At the cinema"),
                q("What did the speaker notice before sleeping?", "The rain had stopped", "The telephone rang", "It had started to snow"),
            ),
        ),
        Spec(18, 910035, "Mi primer viaje en avión",
            "Cuando tenía dieciocho años, viajé en avión por primera vez. Salí de casa muy temprano y llegué al aeropuerto dos horas antes. En el control me pidieron el pasaporte. Esperé mucho porque el vuelo se retrasó. Cuando por fin subí al avión, sentí un poco de miedo. El viaje duró una hora y media. Al llegar, mi tía me esperaba en la terminal. Desde la ventana vi las nubes y los campos pequeños como un mapa. Aquella experiencia me encantó.",
            listOf(
                q("How old was the speaker on their first flight?", "Eighteen", "Sixteen", "Twenty"),
                q("Why did the speaker wait a long time?", "The flight was delayed", "They forgot their passport", "They arrived very late"),
                q("Who was waiting at the airport?", "The speaker's aunt", "The speaker's mother", "A friend from school"),
            ),
        ),
        Spec(18, 910036, "El examen de historia",
            "Estudié toda la semana para el examen de historia. El martes leí tres capítulos y el miércoles hice un resumen. El jueves repasé las fechas más importantes con mi compañera. El viernes llegué al aula media hora antes y me senté delante. El examen fue difícil, pero contesté todas las preguntas. Cuando recibí la nota, vi que había aprobado con un ocho. Mis padres se pusieron muy contentos. Después del examen, mis amigos y yo fuimos a comer algo juntos para celebrarlo.",
            listOf(
                q("When did the speaker review with a classmate?", "On Thursday", "On Tuesday", "On Friday"),
                q("Why did the speaker sit at the front?", "They arrived half an hour early", "They wanted to meet a friend", "The teacher asked them to"),
                q("What grade did the speaker get?", "Eight", "Six", "Ten"),
            ),
        ),
        Spec(18, 910037, "Una receta nueva",
            "Ayer aprendí a cocinar una receta nueva. Mi abuela me enseñó a hacer un guiso de verduras. Primero lavamos las zanahorias y cortamos las patatas. Después mezclamos todo con tomate y lo pusimos al fuego. Mientras esperábamos, la abuela me contó cómo aprendió a cocinar. El guiso estuvo listo en una hora. Lo probamos y estaba delicioso. Invité a mis padres a cenar con nosotros. Mis padres dijeron que el guiso estaba mejor que el del restaurante del barrio. Quiero repetir la receta pronto.",
            listOf(
                q("Who taught the speaker the recipe?", "The grandmother", "The mother", "A friend"),
                q("What did they do after cutting the vegetables?", "They mixed them with tomato and cooked them", "They put them in the fridge", "They bought more vegetables"),
                q("Who did the speaker invite to dinner?", "Their parents", "Neighbours", "The teacher"),
            ),
        ),
        Spec(18, 910038, "El partido de fútbol",
            "El sábado jugamos un partido muy importante. Nuestro equipo empezó mal y el otro equipo marcó primero. Al descanso, el entrenador nos dijo que no nos preocupáramos. En la segunda parte corrimos más y atacamos por la derecha. Mi amigo Luis marcó dos goles y yo marqué el tercero. Ganamos tres a uno. Después fuimos todos juntos a celebrarlo. El entrenador nos felicitó y nos dijo que habíamos jugado con mucha calma y trabajo en equipo. Celebramos con una merienda en el parque.",
            listOf(
                q("Who scored the third goal?", "The speaker", "Luis", "The coach"),
                q("What did the coach say at half-time?", "Not to worry", "To go home", "To stop playing"),
                q("What was the final score?", "Three to one", "Two to one", "Three to two"),
            ),
        ),
        Spec(18, 910039, "La visita al dentista",
            "Ayer fui al dentista porque me dolía una muela. La dentista me miró y me dijo que tenía que cuidar mejor mis dientes. Me limpió la boca y me puso una medicina. No fue agradable, pero duró poco. Al salir, compré un cepillo nuevo y pasta de dientes. Prometí cepillarme después de cada comida. Hoy ya me duele menos. La dentista me explicó que debía evitar los dulces entre horas y beber más agua. Ahora entiendo por qué es importante cuidar los dientes.",
            listOf(
                q("Why did the speaker go to the dentist?", "Because a tooth hurt", "For a normal check-up", "Because they fell"),
                q("What did the speaker buy afterwards?", "A new toothbrush and toothpaste", "Sweets", "A new book"),
                q("What did the speaker promise to do?", "Brush their teeth after every meal", "Never eat sweets again", "Go back the next day"),
            ),
        ),
        Spec(18, 910040, "Una llamada importante",
            "El martes por la mañana sonó mi teléfono. Era mi jefe y me propuso un nuevo puesto en la oficina. Le dije que necesitaba pensarlo. Por la tarde hablé con mi familia y ella me animó a aceptar. El miércoles llamé a mi jefe y dije que sí. Empecé el lunes siguiente. Fue un cambio importante, pero me sentí muy feliz. Mi jefe me explicó las nuevas tareas y me presentó a mis nuevos compañeros de equipo. Aprendí mucho en las primeras semanas.",
            listOf(
                q("Who called the speaker?", "Their boss", "Their mother", "A friend"),
                q("What did the speaker do before deciding?", "Talked with their family", "Asked a coworker", "Wrote a letter"),
                q("When did the speaker start the new job?", "The following Monday", "The same afternoon", "The next month"),
            ),
        ),
        Spec(19, 910041, "Mi infancia en el campo",
            "Cuando era niño, vivía en el campo con mis padres. No había muchos coches y la vida era más tranquila que ahora. Cada mañana mi perro me acompañaba a la escuela. Las clases empezaban a las nueve y terminaban a las dos. Por las tardes ayudaba a mi padre en la huerta. Los vecinos siempre nos visitaban y compartían la comida. Recuerdo aquellos años con mucho cariño. En verano nadábamos en el río y por la noche mirábamos las estrellas desde el jardín.",
            listOf(
                q("Where did the speaker live as a child?", "In the countryside", "In the city", "Near the airport"),
                q("What did the speaker do after school?", "Help their father in the vegetable garden", "Play computer games", "Go to a music class"),
                q("What does the speaker say about life then?", "It was calmer than now", "It was busier than now", "It was more expensive"),
            ),
        ),
        Spec(19, 910042, "Los veranos de mi abuela",
            "Cuando era pequeña, pasaba los veranos en la casa de mi abuela, cerca del mar. Ella se levantaba temprano y preparaba el desayuno. Mi hermano y yo íbamos a la playa todas las mañanas. Por la tarde leíamos o jugábamos a las cartas. Mi abuela nos cocinaba paella los domingos. Hacía mucho calor, pero las noches eran frescas. Eran los mejores meses del año. Cuando llovía, mi abuela nos enseñaba a hacer pan en la cocina. Esperábamos esas vacaciones todo el año.",
            listOf(
                q("Where did the speaker spend the summers?", "At the grandmother's house near the sea", "In a mountain hotel", "At a summer school"),
                q("What did the speaker and brother do in the mornings?", "Go to the beach", "Read books", "Play cards"),
                q("What was the weather like at night?", "Cool", "Very hot", "Rainy"),
            ),
        ),
        Spec(19, 910043, "La escuela antigua",
            "La escuela de mi pueblo era antigua y pequeña. Tenía solo tres aulas y un patio de tierra. Los maestros eran muy estrictos, pero también amables. En aquella época no había ordenadores; escribíamos en la pizarra y en cuadernos. Todos los alumnos llevábamos el mismo uniforme. Cuando terminábamos las clases, corríamos al parque. Era una escuela sencilla y querida por todos. A veces los viernes llevábamos libros a la biblioteca del pueblo y hacíamos una lectura en voz alta. Eran días felices.",
            listOf(
                q("How was the school?", "Old and small", "New and big", "Modern and expensive"),
                q("What did the students use to write?", "Blackboards and notebooks", "Computers and tablets", "Only their phones"),
                q("What did they do after school?", "They ran to the park", "They went to the library", "They played football in the classroom"),
            ),
        ),
        Spec(19, 910044, "Un pueblo más tranquilo",
            "Mi pueblo es más pequeño que la ciudad, pero me gusta más. No hay tantas tiendas ni restaurantes, aunque la gente es muy amable. Las calles son más estrechas y las casas son más bajas. Se vive despacio y sin prisa. Los sábados hay un mercado en la plaza y los niños juegan al aire libre. Quizá algún día me mudaré a la ciudad, pero hoy prefiero quedarme aquí. Para ir a cualquier sitio la gente camina o usa la bicicleta, porque los autobuses pasan pocas veces.",
            listOf(
                q("Why does the speaker prefer the village?", "The people are kind and life is calm", "The shops are bigger", "There are more restaurants"),
                q("What happens on Saturdays?", "There is a market in the square", "The shops close all day", "There is a football match"),
                q("What does the speaker say about the future?", "They may move to the city someday", "They will never leave the village", "They will move next week"),
            ),
        ),
        Spec(19, 910045, "Planes para el sábado",
            "El sábado vamos a pasar el día en la montaña. Mis amigos y yo vamos a salir muy temprano para aprovechar la mañana. Vamos a llevar comida, agua y una manta. El camino será empinado, pero será más corto que la ruta del año pasado. Si hace buen tiempo, vamos a subir hasta la cima y comeremos allí. Por la tarde volveremos antes de que sea de noche. Si lloviera, cambiaríamos el plan: iríamos al cine y comeríamos en un café del centro.",
            listOf(
                q("Where are they going on Saturday?", "To the mountains", "To the beach", "To the city centre"),
                q("What will they take?", "Food, water and a blanket", "Only their phones", "A map and a tent"),
                q("When will they return?", "Before night", "After midnight", "On Sunday morning"),
            ),
        ),
        Spec(19, 910046, "El verano que viene",
            "El verano que viene voy a hacer un viaje con mi familia. Vamos a visitar una ciudad muy bonita y a dormir en un hotel pequeño. Mi hermana quiere ir al museo y mi padre prefiere pasar el día en la playa. Vamos a quedarnos cinco días y después volveremos a casa. Este año trabajaremos menos que el año pasado, así que tendremos más tiempo para descansar. Ya hemos apuntado algunas ideas y mi hermana ha buscado los horarios de los museos.",
            listOf(
                q("How long will they stay on the trip?", "Five days", "Two weeks", "One month"),
                q("What does the father prefer to do?", "Spend the day at the beach", "Visit the museum", "Go shopping"),
                q("What does the speaker say about this year?", "They will work less than last year", "They will not travel", "They will work more than ever"),
            ),
        ),
        Spec(19, 910047, "Mi nuevo trabajo",
            "Desde enero trabajo en una oficina nueva. El horario es más flexible que en mi trabajo anterior y el sueldo es mejor. Los compañeros son simpáticos y me ayudan mucho. Tengo una mesa junto a la ventana y un ordenador moderno. A veces trabajo desde casa. Antes tenía que viajar una hora en autobús, pero ahora camino diez minutos. Estoy muy contento con el cambio. Después de un mes, el jefe me dijo que estaba satisfecho con mi trabajo y que podía seguir así.",
            listOf(
                q("What is better about the new job?", "The schedule and salary", "The distance from home", "The number of holidays"),
                q("How did the speaker travel to work before?", "By bus for an hour", "On foot for ten minutes", "By train for half an hour"),
                q("How does the speaker feel about the change?", "Very happy", "Worried", "Bored"),
            ),
        ),
        Spec(19, 910048, "La ciudad y el pueblo",
            "Cuando estudiaba en la universidad vivía en una ciudad muy grande. Había mucho tráfico y el metro siempre estaba lleno. Era más ruidosa que mi pueblo, pero también tenía más oportunidades. Ahora vivo en un pueblo pequeño, más tranquilo y más barato. Si tuviera la oportunidad, elegiría vivir cerca de la naturaleza y trabajar en remoto. La calidad de vida es más importante que la cantidad de tiendas. Ahora duermo mejor, tengo paseos más agradables y conozco a mis vecinos. No echo nada de menos el ruido.",
            listOf(
                q("What was the city like when the speaker studied?", "Busy, noisy and full of traffic", "Quiet and cheap", "Small and empty"),
                q("Why would the speaker choose a village now?", "Life near nature and remote work", "More shops and cinemas", "A bigger salary"),
                q("What does the speaker say is most important?", "Quality of life", "The number of shops", "The size of the house"),
            ),
        ),
        Spec(19, 910049, "Un día diferente",
            "Hoy es un día diferente para Sofía. Normalmente, se levanta a las ocho y desayuna en casa, pero esta mañana se levantó a las seis y desayunó en el café de la esquina. No fue en autobús al trabajo porque decidió caminar. Aunque hacía un poco de frío, el paseo le gustó mucho. Por la tarde saldrá antes de la oficina y visitará a su amiga. Mañana todo volverá a ser como siempre. Cuando llegó a la oficina, se tomó un café con mucho tiempo y habló con sus compañeros.",
            listOf(
                q("What time does Sofía usually get up?", "At eight", "At six", "At seven"),
                q("How did Sofía get to work today?", "She walked", "She took the bus", "She drove"),
                q("What will she do in the afternoon?", "Leave early and visit a friend", "Work until midnight", "Travel to another city"),
            ),
        ),
        Spec(19, 910050, "La comida de mi madre",
            "Mi madre cocina mucho mejor que yo. Cuando era pequeño, sus guisos eran los favoritos de toda la casa. Ahora vivo solo y a veces cocino pasta o arroz, pero nunca sabe tan bien como su comida. El domingo pasado fui a comer a su casa y ella preparó mi plato favorito. Le pedí la receta y ella me la escribió. La próxima semana voy a intentar cocinarla. Luego compraré los ingredientes en el mercado y la llamaré para preguntarle cualquier duda.",
            listOf(
                q("Who cooks better according to the speaker?", "Their mother", "The speaker", "The speaker's father"),
                q("What did the mother do on Sunday?", "Prepared the speaker's favourite dish", "Took the speaker to a restaurant", "Wrote a shopping list"),
                q("What will the speaker do next week?", "Try to cook the recipe", "Visit a new restaurant", "Buy a cookbook"),
            ),
        ),
    )

    private val FIRST_VOCAB_ORDER = mapOf(
        10 to 3, 11 to 3, 12 to 3, 13 to 3, 14 to 3, 15 to 2, 16 to 2, 17 to 2,
        18 to 4, 19 to 5,
    )

    val payloads: List<ReadingUnitPayload> by lazy {
        val vocabLessonsByUnit = SpanishA1A2VocabData.payloads.associate { it.unitId to it.lessons.size }
        var nextLessonId = 720
        var nextChallengeId = 9_200_000
        var nextOptionId = 92_000_000

        SPECS.groupBy { it.unitId }.map { (unitId, unitSpecs) ->
            val lessons = mutableListOf<LessonEntity>()
            val passages = mutableListOf<ReadingPassageEntity>()
            val challenges = mutableListOf<ChallengeEntity>()
            val options = mutableListOf<ChallengeOptionEntity>()
            var lessonOrder = FIRST_VOCAB_ORDER.getValue(unitId) + vocabLessonsByUnit.getValue(unitId)
            unitSpecs.chunked(5).forEach { group ->
                val lessonId = nextLessonId++
                val title = "Reading: " + group.first().title
                lessons += LessonEntity(id = lessonId, unitId = unitId, title = title, orderIndex = lessonOrder++)
                var passageOrder = 0
                var challengeOrder = 0
                group.forEach { spec ->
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
                        val choices = listOf(question.correct to true) +
                            question.distractors.map { it to false }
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
            }
            ReadingUnitPayload(unitId, lessons, passages, challenges, options)
        }
    }
}
