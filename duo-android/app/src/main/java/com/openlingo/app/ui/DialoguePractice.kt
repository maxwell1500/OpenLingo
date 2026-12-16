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
        Dialogue(
            id = 6,
            courses = setOf(1, 3),
            level = "A1",
            lang = "es",
            title = "En el hotel",
            lines = listOf(
                DialogueLine("Lucía", "Buenas noches, tengo una reserva a nombre de Lucía.", "Good evening, I have a reservation under the name Lucía.", "asset:///audio/es/dialogue_6_0.ogg"),
                DialogueLine("Recepcionista", "Buenas noches, sí. Una habitación doble por dos noches.", "Good evening, yes. A double room for two nights.", "asset:///audio/es/dialogue_6_1.ogg"),
                DialogueLine("Lucía", "¿A qué hora es el desayuno?", "What time is breakfast?", "asset:///audio/es/dialogue_6_2.ogg"),
                DialogueLine("Recepcionista", "De ocho a diez, en la planta baja.", "From eight to ten, on the ground floor.", "asset:///audio/es/dialogue_6_3.ogg"),
                DialogueLine("Lucía", "Perfecto. ¿Dónde está el ascensor?", "Perfect. Where is the lift?", "asset:///audio/es/dialogue_6_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("Why is Lucía at the hotel?", listOf("She has a reservation", "She is looking for work", "She is visiting a friend"), 0),
                DialogueQuestion("For how many nights is the room booked?", listOf("Two nights", "One night", "Three nights"), 0),
                DialogueQuestion("When is breakfast served?", listOf("From eight to ten", "From seven to nine", "From nine to eleven"), 0),
            ),
        ),
        Dialogue(
            id = 7,
            courses = setOf(1, 3),
            level = "A2",
            lang = "es",
            title = "En el mercado",
            lines = listOf(
                DialogueLine("Pablo", "Hola, ¿cuánto cuestan estas manzanas?", "Hello, how much are these apples?", "asset:///audio/es/dialogue_7_0.ogg"),
                DialogueLine("Vendedora", "Dos euros el kilo. Están muy dulces hoy.", "Two euros a kilo. They are very sweet today.", "asset:///audio/es/dialogue_7_1.ogg"),
                DialogueLine("Pablo", "Póngame un kilo, por favor. Y también tomates.", "Give me a kilo, please. And tomatoes too.", "asset:///audio/es/dialogue_7_2.ogg"),
                DialogueLine("Vendedora", "¿Cuántos tomates quiere?", "How many tomatoes do you want?", "asset:///audio/es/dialogue_7_3.ogg"),
                DialogueLine("Pablo", "Cuatro, gracias. ¿Aceptan tarjeta?", "Four, thanks. Do you accept card?", "asset:///audio/es/dialogue_7_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("How much do the apples cost per kilo?", listOf("Two euros", "Three euros", "One euro"), 0),
                DialogueQuestion("How many tomatoes does Pablo want?", listOf("Four", "Five", "Six"), 0),
                DialogueQuestion("What does Pablo ask at the end?", listOf("Whether they accept card", "Where the exit is", "If the shop is open"), 0),
            ),
        ),
        Dialogue(
            id = 8,
            courses = setOf(1, 3),
            level = "B1",
            lang = "es",
            title = "Planes para el fin de semana",
            lines = listOf(
                DialogueLine("Carmen", "Este fin de semana podríamos ir a la montaña si hace buen tiempo.", "This weekend we could go to the mountains if the weather is good.", "asset:///audio/es/dialogue_8_0.ogg"),
                DialogueLine("Jorge", "Me gustaría, pero ayer me torcí el tobillo y todavía me duele un poco.", "I would like to, but yesterday I twisted my ankle and it still hurts a little.", "asset:///audio/es/dialogue_8_1.ogg"),
                DialogueLine("Carmen", "Entonces vamos a caminar despacio cerca del río. Es un paseo tranquilo.", "Then let's walk slowly near the river. It is a gentle walk.", "asset:///audio/es/dialogue_8_2.ogg"),
                DialogueLine("Jorge", "Buena idea. Llevaremos agua y algo de comer.", "Good idea. We will take water and something to eat.", "asset:///audio/es/dialogue_8_3.ogg"),
                DialogueLine("Carmen", "Yo preparo los bocadillos esta noche.", "I will prepare the sandwiches tonight.", "asset:///audio/es/dialogue_8_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("Why can't Jorge go to the mountains?", listOf("He twisted his ankle", "He is working", "He has no money"), 0),
                DialogueQuestion("What alternative does Carmen suggest?", listOf("A gentle walk near the river", "Staying at home all day", "Going to the beach"), 0),
                DialogueQuestion("Who will prepare the sandwiches?", listOf("Carmen", "Jorge", "Lis parents"), 1),
            ),
        ),
        Dialogue(
            id = 9,
            courses = setOf(1, 3),
            level = "B2",
            lang = "es",
            title = "Trabajo a distancia",
            lines = listOf(
                DialogueLine("Marta", "Últimamente trabajo desde casa tres días por semana y me concentro mejor.", "Lately I work from home three days a week and I concentrate better.", "asset:///audio/es/dialogue_9_0.ogg"),
                DialogueLine("Diego", "A mí me pasa lo contrario; en la oficina resuelvo los problemas más rápido.", "The opposite happens to me; in the office I solve problems faster.", "asset:///audio/es/dialogue_9_1.ogg"),
                DialogueLine("Marta", "Creo que la clave está en organizar el tiempo y tener reuniones breves.", "I think the key is to organise time and keep meetings brief.", "asset:///audio/es/dialogue_9_2.ogg"),
                DialogueLine("Diego", "Puede ser. Si acordamos objetivos claros, el lugar de trabajo importa menos.", "It may be. If we agree on clear goals, the workplace matters less.", "asset:///audio/es/dialogue_9_3.ogg"),
                DialogueLine("Marta", "De acuerdo. Propondré un horario flexible en la próxima reunión.", "Agreed. I will propose a flexible schedule at the next meeting.", "asset:///audio/es/dialogue_9_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("How many days a week does Marta work from home?", listOf("Two days", "Five days", "Three days"), 2),
                DialogueQuestion("Why does Diego prefer the office?", listOf("He solves problems faster there", "He has a quieter desk", "He can leave earlier"), 0),
                DialogueQuestion("What will Marta propose?", listOf("A flexible schedule", "More office days", "Shorter holidays"), 0),
            ),
        ),
        Dialogue(
            id = 10,
            courses = setOf(1, 3),
            level = "B2",
            lang = "es",
            title = "Alquilar un piso",
            lines = listOf(
                DialogueLine("Agente", "El piso tiene dos habitaciones, una cocina amplia y un balcón con mucha luz.", "The flat has two bedrooms, a spacious kitchen and a balcony with lots of light.", "asset:///audio/es/dialogue_10_0.ogg"),
                DialogueLine("Sara", "Me gusta, pero el alquiler es más alto de lo que esperaba.", "I like it, but the rent is higher than I expected.", "asset:///audio/es/dialogue_10_1.ogg"),
                DialogueLine("Agente", "El precio incluye la comunidad y el seguro. Además, está cerca del metro.", "The price includes service charges and insurance. Besides, it is near the underground.", "asset:///audio/es/dialogue_10_2.ogg"),
                DialogueLine("Sara", "¿Desde cuándo podría mudarme?", "From when could I move in?", "asset:///audio/es/dialogue_10_3.ogg"),
                DialogueLine("Agente", "A partir del próximo mes, si firma el contrato esta semana.", "From next month, if you sign the contract this week.", "asset:///audio/es/dialogue_10_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("Why is Sara hesitating?", listOf("The rent is higher than expected", "The kitchen is too small", "There are too many rooms"), 0),
                DialogueQuestion("What is included in the price?", listOf("Service charges and insurance", "Furniture and parking", "Food and cleaning"), 0),
                DialogueQuestion("When could Sara move in?", listOf("Next month if she signs this week", "Immediately tomorrow", "In three months"), 0),
            ),
        ),
        Dialogue(
            id = 11,
            courses = setOf(2),
            level = "N5",
            lang = "ja",
            title = "毎日の生活",
            lines = listOf(
                DialogueLine("A", "あなたは 何時に 起きますか。", "What time do you get up?", "asset:///audio/ja/dialogue_11_0.ogg"),
                DialogueLine("B", "私は 毎朝 六時に 起きます。", "I get up at six every morning.", "asset:///audio/ja/dialogue_11_1.ogg"),
                DialogueLine("A", "朝ごはんは 何を 食べますか。", "What do you eat for breakfast?", "asset:///audio/ja/dialogue_11_2.ogg"),
                DialogueLine("B", "ご飯と 卵と みそ汁を 食べます。", "I eat rice, egg and miso soup.", "asset:///audio/ja/dialogue_11_3.ogg"),
                DialogueLine("A", "夜は 何時に 寝ますか。", "What time do you sleep at night?", "asset:///audio/ja/dialogue_11_4.ogg"),
                DialogueLine("B", "十時ごろに 寝ます。", "I sleep at around ten o'clock.", "asset:///audio/ja/dialogue_11_5.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("What time does B get up?", listOf("At six", "At seven", "At eight"), 0),
                DialogueQuestion("What does B eat for breakfast?", listOf("Rice, egg and miso soup", "Bread and milk", "Fish and salad"), 0),
                DialogueQuestion("When does B go to sleep?", listOf("At around ten", "At around nine", "At around eleven"), 0),
            ),
        ),
        Dialogue(
            id = 12,
            courses = setOf(2),
            level = "N4",
            lang = "ja",
            title = "週末の予定",
            lines = listOf(
                DialogueLine("A", "週末は 忙しいですか。", "Are you busy at the weekend?", "asset:///audio/ja/dialogue_12_0.ogg"),
                DialogueLine("B", "土曜日は 妹の 学校の 文化祭が あります。", "On Saturday there is my sister's school culture festival.", "asset:///audio/ja/dialogue_12_1.ogg"),
                DialogueLine("A", "日曜日は どうですか。", "How about Sunday?", "asset:///audio/ja/dialogue_12_2.ogg"),
                DialogueLine("B", "日曜日は 家族と 海へ 行くつもりです。", "On Sunday I plan to go to the sea with my family.", "asset:///audio/ja/dialogue_12_3.ogg"),
                DialogueLine("A", "いいですね。お土産を 買ってきてください。", "That sounds nice. Please buy me a souvenir.", "asset:///audio/ja/dialogue_12_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("What happens on Saturday?", listOf("The sister's school culture festival", "A family trip", "A school exam"), 0),
                DialogueQuestion("Where will B go on Sunday?", listOf("To the sea", "To the mountains", "To a museum"), 0),
                DialogueQuestion("What does A ask B to bring back?", listOf("A souvenir", "A book", "Photos"), 0),
            ),
        ),
        Dialogue(
            id = 13,
            courses = setOf(2),
            level = "N3",
            lang = "ja",
            title = "会議での発表",
            lines = listOf(
                DialogueLine("A", "今回の調査結果を 簡単に 説明していただけますか。", "Could you briefly explain the results of this survey?", "asset:///audio/ja/dialogue_13_0.ogg"),
                DialogueLine("B", "はい。参加者の 約八割が 週三回以上 運動すると 答えました。", "Yes. About 80% of participants answered that they exercise at least three times a week.", "asset:///audio/ja/dialogue_13_1.ogg"),
                DialogueLine("A", "年代別に 差は ありましたか。", "Were there differences by age group?", "asset:///audio/ja/dialogue_13_2.ogg"),
                DialogueLine("B", "若い世代ほど 通勤で 歩く時間が 長い 傾向が 見られました。", "Younger generations tended to spend longer walking for their commute.", "asset:///audio/ja/dialogue_13_3.ogg"),
                DialogueLine("A", "ありがとうございます。来週の 会議で 詳しく 共有してください。", "Thank you. Please share the details at next week's meeting.", "asset:///audio/ja/dialogue_13_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("What percentage exercise at least three times a week?", listOf("About 80%", "About 50%", "About 20%"), 0),
                DialogueQuestion("Which group walks longer for commuting?", listOf("Younger generations", "Older generations", "All groups equally"), 0),
                DialogueQuestion("What is B asked to do next week?", listOf("Share details at the meeting", "Repeat the survey", "Book a room"), 0),
            ),
        ),
        Dialogue(
            id = 14,
            courses = setOf(2),
            level = "N3",
            lang = "ja",
            title = "引っ越しの相談",
            lines = listOf(
                DialogueLine("A", "来月から 新しい マンションに 引っ越すことに しました。", "I decided to move to a new apartment from next month.", "asset:///audio/ja/dialogue_14_0.ogg"),
                DialogueLine("B", "理由は 何ですか。駅が 近いのですか。", "Why? Is it near the station?", "asset:///audio/ja/dialogue_14_1.ogg"),
                DialogueLine("A", "駅も 近いですが、一番の 理由は 家賃が 今より 安いことです。", "It is near the station, but the main reason is that the rent is cheaper than now.", "asset:///audio/ja/dialogue_14_2.ogg"),
                DialogueLine("B", "部屋の 広さは どうですか。", "How is the size of the room?", "asset:///audio/ja/dialogue_14_3.ogg"),
                DialogueLine("A", "今の 部屋より 広くて、キッチンも 明るいです。", "It is wider than my current room, and the kitchen is bright too.", "asset:///audio/ja/dialogue_14_4.ogg"),
                DialogueLine("B", "よかったですね。手伝いが 必要なら 言ってください。", "That's good. Let me know if you need help.", "asset:///audio/ja/dialogue_14_5.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("What is the main reason for moving?", listOf("Cheaper rent", "Nearer station", "Wider room"), 0),
                DialogueQuestion("How is the new kitchen?", listOf("Bright", "Small", "Old"), 0),
                DialogueQuestion("What does B offer?", listOf("Help moving", "A truck", "A new job"), 0),
            ),
        ),
        Dialogue(
            id = 15,
            courses = setOf(2),
            level = "N3",
            lang = "ja",
            title = "病院での受付",
            lines = listOf(
                DialogueLine("受付", "おはようございます。予約の 時間より 十五分 早く 来られましたね。", "Good morning. You arrived fifteen minutes earlier than your appointment.", "asset:///audio/ja/dialogue_15_0.ogg"),
                DialogueLine("患者", "すみません。電車が 思ったより 早かったものですから。", "Sorry. The train was earlier than I expected.", "asset:///audio/ja/dialogue_15_1.ogg"),
                DialogueLine("受付", "では、こちらに 座って お待ちください。名前を 呼ばれたら 窓口へ お越しください。", "Please sit here and wait. Come to the counter when your name is called.", "asset:///audio/ja/dialogue_15_2.ogg"),
                DialogueLine("患者", "保険証は そのまま 出せば いいですか。", "Can I just hand in my insurance card as it is?", "asset:///audio/ja/dialogue_15_3.ogg"),
                DialogueLine("受付", "はい。保険証と 診察券の 両方が 必要です。", "Yes. Both your insurance card and clinic card are needed.", "asset:///audio/ja/dialogue_15_4.ogg"),
            ),
            questions = listOf(
                DialogueQuestion("How early did the patient arrive?", listOf("Fifteen minutes early", "Thirty minutes early", "On time"), 0),
                DialogueQuestion("What two cards are needed?", listOf("Insurance card and clinic card", "Credit card and ID", "Student card and insurance card"), 0),
                DialogueQuestion("Why was the patient early?", listOf("The train was earlier than expected", "They left home late", "They had the wrong time"), 0),
            ),
        ),
    )

    fun forCourse(courseId: Int): List<Dialogue> = all.filter { courseId in it.courses }

    fun forCourseAndLevel(courseId: Int, level: String): List<Dialogue> =
        all.filter { courseId in it.courses && it.level == level }
}
