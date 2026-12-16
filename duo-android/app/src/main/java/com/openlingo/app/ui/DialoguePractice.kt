package com.openlingo.app.ui

/** One speaker line in a dialogue practice script. */
data class DialogueLine(
    val speaker: String,
    val text: String,
    val translation: String,
    val audioSrc: String,
)

/** One comprehension question for a dialogue. */
data class DialogueQuestion(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
)

/** A short authored listening-comprehension dialogue. */
data class Dialogue(
    val id: Int,
    val courses: Set<Int>,
    val level: String,
    val lang: String,
    val title: String,
    val lines: List<DialogueLine>,
    val questions: List<DialogueQuestion>,
)

object DialogueCatalog {
    val all: List<Dialogue> = listOf(
        Dialogue(
            id = 1,
            courses = setOf(1, 3),
            level = "A1",
            lang = "es",
            title = "En el café",
            lines = listOf(
                DialogueLine("Ana", "Buenos días, ¿qué desea tomar?", "Good morning, what would you like to drink?", "asset:///audio/es/dialogue_1_0.ogg"),
                DialogueLine("Luis", "Un café con leche y una tostada, por favor.", "A coffee with milk and a piece of toast, please.", "asset:///audio/es/dialogue_1_1.ogg"),
                DialogueLine("Ana", "¿Algo más?", "Anything else?", "asset:///audio/es/dialogue_1_2.ogg"),
                DialogueLine("Luis", "No, gracias. ¿Cuánto es?", "No, thanks. How much is it?", "asset:///audio/es/dialogue_1_3.ogg"),
                DialogueLine("Ana", "Son tres euros.", "It is three euros.", "asset:///audio/es/dialogue_1_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("Where are Ana and Luis?", listOf("In a café", "At a train station", "In a library"), 0),
                DialogueQuestion("What does Luis order?", listOf("Coffee with milk and toast", "Tea and cake", "Water and fruit"), 0),
                DialogueQuestion("How much does it cost?", listOf("Three euros", "Two euros", "Five euros"), 0),
            ),
        ),
        Dialogue(
            id = 2,
            courses = setOf(1, 3),
            level = "A2",
            lang = "es",
            title = "Una visita al médico",
            lines = listOf(
                DialogueLine("Doctora", "Buenos días, ¿qué le pasa?", "Good morning, what is wrong?", "asset:///audio/es/dialogue_2_0.ogg"),
                DialogueLine("Marta", "Me duele la garganta y tengo un poco de fiebre.", "My throat hurts and I have a slight fever.", "asset:///audio/es/dialogue_2_1.ogg"),
                DialogueLine("Doctora", "¿Desde cuándo?", "Since when?", "asset:///audio/es/dialogue_2_2.ogg"),
                DialogueLine("Marta", "Desde el lunes.", "Since Monday.", "asset:///audio/es/dialogue_2_3.ogg"),
                DialogueLine("Doctora", "Tome esta pastilla dos veces al día y descanse.", "Take this tablet twice a day and rest.", "asset:///audio/es/dialogue_2_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("What are Marta's symptoms?", listOf("A sore throat and a slight fever", "A headache and a cough", "A stomach ache and a cold"), 0),
                DialogueQuestion("When did the symptoms start?", listOf("On Monday", "On Tuesday", "On Sunday"), 0),
                DialogueQuestion("What does the doctor tell Marta to do?", listOf("Take a tablet twice a day and rest", "Go to hospital immediately", "Drink more coffee"), 0),
            ),
        ),
        Dialogue(
            id = 3,
            courses = setOf(1, 3),
            level = "B1",
            lang = "es",
            title = "En la estación",
            lines = listOf(
                DialogueLine("Empleado", "Buenas tardes, ¿en qué puedo ayudarle?", "Good afternoon, how can I help you?", "asset:///audio/es/dialogue_3_0.ogg"),
                DialogueLine("Carlos", "Quiero comprar un billete de ida y vuelta a Sevilla para mañana.", "I want to buy a return ticket to Seville for tomorrow.", "asset:///audio/es/dialogue_3_1.ogg"),
                DialogueLine("Empleado", "El tren sale a las nueve y media de la mañana.", "The train leaves at half past nine in the morning.", "asset:///audio/es/dialogue_3_2.ogg"),
                DialogueLine("Carlos", "¿Cuánto tarda el viaje?", "How long does the journey take?", "asset:///audio/es/dialogue_3_3.ogg"),
                DialogueLine("Empleado", "Dos horas y media. Debe hacer trasbordo en Córdoba.", "Two and a half hours. You must change in Córdoba.", "asset:///audio/es/dialogue_3_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("Where is Carlos going?", listOf("To Seville", "To Córdoba", "To Madrid"), 0),
                DialogueQuestion("When does the train leave?", listOf("At 9:30 in the morning", "At 9:00 in the morning", "At 10:30 in the morning"), 0),
                DialogueQuestion("Where must Carlos change trains?", listOf("In Córdoba", "In Seville", "In Madrid"), 0),
            ),
        ),
        Dialogue(
            id = 4,
            courses = setOf(2),
            level = "N5",
            lang = "ja",
            title = "学校で",
            lines = listOf(
                DialogueLine("A", "おはようございます。田中さんは いますか。", "Good morning. Is Mr. Tanaka here?", "asset:///audio/ja/dialogue_4_0.ogg"),
                DialogueLine("B", "いいえ、いません。図書館へ 行きました。", "No, he is not. He went to the library.", "asset:///audio/ja/dialogue_4_1.ogg"),
                DialogueLine("A", "そうですか。何を しに 行きましたか。", "I see. What did he go there to do?", "asset:///audio/ja/dialogue_4_2.ogg"),
                DialogueLine("B", "本を 借りに 行きました。", "He went to borrow a book.", "asset:///audio/ja/dialogue_4_3.ogg"),
                DialogueLine("A", "わかりました。ありがとうございます。", "I understand. Thank you.", "asset:///audio/ja/dialogue_4_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("Who is the first speaker looking for?", listOf("Mr. Tanaka", "The librarian", "A teacher"), 0),
                DialogueQuestion("Where did Mr. Tanaka go?", listOf("To the library", "To the classroom", "To the station"), 0),
                DialogueQuestion("Why did he go there?", listOf("To borrow a book", "To buy a book", "To study"), 0),
            ),
        ),
        Dialogue(
            id = 5,
            courses = setOf(2),
            level = "N4",
            lang = "ja",
            title = "旅行の相談",
            lines = listOf(
                DialogueLine("A", "来月の旅行は どこへ 行きますか。", "Where shall we go on next month's trip?", "asset:///audio/ja/dialogue_5_0.ogg"),
                DialogueLine("B", "京都は どうですか。駅から 近い ホテルを 予約しました。", "How about Kyoto? I booked a hotel near the station.", "asset:///audio/ja/dialogue_5_1.ogg"),
                DialogueLine("A", "いいですね。でも、週末は 人が 多いですよ。", "Sounds good. But weekends are crowded.", "asset:///audio/ja/dialogue_5_2.ogg"),
                DialogueLine("B", "では、金曜日に 行きましょう。新幹線の 切符も 買わなければなりません。", "Then let's go on Friday. We also have to buy shinkansen tickets.", "asset:///audio/ja/dialogue_5_3.ogg"),
                DialogueLine("A", "私は ネットで 買います。安いですから。", "I will buy mine online. Because it is cheaper.", "asset:///audio/ja/dialogue_5_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("Where do they decide to go?", listOf("Kyoto", "Osaka", "Tokyo"), 0),
                DialogueQuestion("When will they go?", listOf("On Friday", "On Saturday", "On Sunday"), 0),
                DialogueQuestion("How will speaker A buy their ticket?", listOf("Online", "At the station", "By phone"), 0),
            ),
        ),
    )

    fun forCourse(courseId: Int): List<Dialogue> = all.filter { courseId in it.courses }
}
