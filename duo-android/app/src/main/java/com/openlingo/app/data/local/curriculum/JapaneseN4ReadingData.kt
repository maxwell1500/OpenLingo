package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.models.ChallengeType

/**
 * Generated Japanese N4 graded reading (Phase 5): 25 passages of 120-300
 * characters across units 28-29 and 40-47, with three comprehension questions each.
 */
object JapaneseN4ReadingData {

    private data class Spec(
        val id: Int,
        val unitId: Int,
        val title: String,
        val body: String,
        val questions: List<List<String>>,
    )

    private val SPECS: List<Spec> = """
31000001|28|京都への旅行|先週、友達と京都へ旅行に行きました。朝早く駅に着きましたが、電車が遅れていたので、少し待ちました。京都に着いてから、古いお寺をいくつか見ました。写真をたくさん撮りました。帰りに、駅でおみやげを買いました。今度は家族と一緒に行きたいです。春の京都は特にきれいだと聞きました。|Where did the speaker travel last week?|Kyoto|Osaka|Tokyo|Why did they wait at the station?|The train was delayed|They forgot their tickets|The station was closed|What did they buy on the way home?|Souvenirs|Tickets|Lunch
31000002|28|アルバイト|わたしは 大学の 近くの カフェで アルバイトを しています。毎週 月曜日と 木曜日に 働きます。お客さんが 多いので、少し 大変ですが、とても 楽しいです。店長は 親切な 人です。来月からは週に三日働く予定です。お客さんに喜んでもらえるとうれしいです。|Where does the speaker work part-time?|At a cafe near the university|At a quiet public library nearby|At a bank|Which days does the speaker work?|Mondays and Thursdays|Tuesdays and Fridays|Saturdays and Sundays|What is the manager like?|Kind|Strict|Quiet
31000003|29|雨の季節|六月は 雨の 日が 多いです。毎日 かさを 持って 出かけます。家の中は 少し 暗いですが、雨の 音を 聞きながら 本を 読むのが 好きです。早く 夏が 来れば いいと 思います。梅雨が終わったら、海へ泳ぎに行くつもりです。夏が待ち遠しいです。|What month is the speaker talking about?|June|May|July|What does the speaker take every day?|An umbrella|A small pocket notebook|A bag|What does the speaker like doing while listening to the rain?|Reading books|Cooking|Drawing
31000004|29|カレーの作り方|にちようびに はじめて カレーを 作りました。野菜を 切ってから、なべで いためました。水を 入れて、肉と ルーを 加えました。少し 時間が かかりましたが、味は よかったです。こんどは もっと 早く 作れるように したいです。家族はみんなおいしいと言ってくれました。次は肉をたくさん入れてみたいです。|When did the speaker make curry for the first time?|On Sunday|On Saturday|On Monday|What did the speaker add after water?|Meat and roux|Eggs and milk|Fish and salt|What does the speaker want to do next time?|Make it faster|Make it sweeter|Add more vegetables
31000005|40|デパートで買い物|昨日、デパートで 新しい かばんを 買いました。色が 気に入ったので、すぐに 決めました。でも、ねだんが 少し 高かったので、友達に 相談しました。友達は いいと 言ってくれたので、買うことにしました。友達も同じかばんを買いたいと言っていました。明日一緒に店へ行く予定です。|What did the speaker buy yesterday?|A new bag|A new watch|A new coat|Why did the speaker ask a friend?|The price was a little high|The colour was wrong|The bag looked much too small|What did the friend say?|That it was good|That it was too expensive|That they should wait
31000006|40|電車が遅れて|今朝、いつもの 電車に 乗ろうと 思って 駅へ 行きました。しかし、事故の ため、電車が 三十分も 遅れていました。会社に 連絡してから、べつの 電車に 乗りました。さいわい、会議には 間に合いました。会社に着いたときは少し疲れましたが、仕事は無事に終わりました。|Why was the train delayed?|Because of an accident|Because of snow|Because of a strong typhoon|How late was the train?|Thirty minutes|Ten minutes|One hour|What did the speaker do after contacting the office?|Took another train|Went home|Took a taxi
31000007|41|試験の前|来週の 月曜日に 日本語の 試験が あります。わたしは 毎晩 一時間 勉強しています。漢字は まだ 難しいですが、先学期より よく 覚えられるように なりました。試験の あと、友達と 映画を 見に行く 予定です。漢字の勉強は毎日続けることが大切だと思っています。いい結果が出るといいです。|When is the Japanese exam?|Next Monday|Next Tuesday|Next Friday|How long does the speaker study every night?|One hour|Two hours|Half an hour|What will the speaker do after the exam?|Watch a movie with a friend|Go to work|Visit their parents back home
31000008|41|ひっこす友達|友達の 田中さんは 来月、大阪へ ひっこします。新しい 仕事が 決まったからです。わたしたちは いっしょに 買い物を したり、映画を 見たり しました。ひっこしても、ずっと 友達で いようと 約束しました。大阪は京都より大きい町だと聞きました。新しい生活に慣れるまで少し時間がかかるそうです。|Where will Tanaka move next month?|Osaka|Kyoto|Nagoya|Why will Tanaka move?|A new job was decided|To study at a university|To live near family|What did they promise?|To stay friends forever|To meet for lunch every single week|To move together
31000009|42|おばあさんの家|なつやすみに おばあさんの 家へ 行きました。おばあさんは 八十歳ですが、とても 元気です。わたしが 行くと、いつも おいしい 料理を 作ってくれます。ことしは いっしょに 庭で 花を 植えました。おばあさんは若いとき、学校の先生をしていたそうです。その話を聞くのがとても好きです。|When did the speaker visit their grandmother?|During summer vacation|During winter vacation|On a school trip|How old is the grandmother?|Eighty|Seventy|Ninety|What did they do together this year?|Planted flowers|Cooked dinner|Cleaned the house
31000010|42|風邪をひいた|きのうから 頭が 痛くて、熱も あります。たぶん 風邪だと 思います。今日は 学校を 休んで、家で 寝ています。母が 薬を 買ってきて くれたので、少し よくなりました。明日は 元気なら いいです。明日学校へ行けるかどうかは、朝の熱を見てから決めるつもりです。|What is wrong with the speaker?|They have a headache and fever|They hurt their leg|They have a bad stomach ache and cold|What did the speaker do today?|Rested at home|Went to school|Went to the hospital|Who bought medicine?|Their mother|Their father|A friend
31000011|43|写真が好き|わたしの しゅみは 写真を とることです。休みの 日は よく 公園へ 行って、花や 鳥の 写真を とります。いい 写真が とれたときは、とても うれしいです。友達にも 見せてあげます。もっといい写真が撮れるように、カメラの勉強も始めました。|What is the speaker's hobby?|Taking photographs|Drawing pictures|Playing music|When does the speaker often go to the park?|On holidays|Every morning|After work|Who does the speaker show their photos to?|Friends|Teachers|Nobody
31000012|43|うちの犬|わたしの 家では 犬を 一匹 飼っています。名前は モモです。毎朝、父が モモを さんぽに つれて行きます。モモは 人形が 好きで、いつも いっしょに 遊んでいます。とても かわいいです。休みの日には、家族と一緒に海や山へ行くこともあります。|How many dogs does the family have?|One|Two|Three|Who walks the dog every morning?|The father|The mother|The speaker|What does Momo like?|Dolls|Balls|Books
31000013|44|引っ越し|先月、新しい アパートに 引っ越しました。前の 家より 駅に 近いので、通学が 便利に なりました。部屋は 少し せまいですが、日当たりが いいです。友達が 手伝ってくれたので、早く 片づけられました。今の部屋は駅まで歩いて十分かかりますが、毎日歩くので体にいいと思います。|When did the speaker move?|Last month|Last week|Last year|What became more convenient?|Going to school|Cooking dinner|Shopping|Why could the speaker tidy up quickly?|A friend helped|The room was small|They had little luggage
31000014|44|夏祭り|きのう、近くの 公園で 夏祭りが ありました。わたしは 浴衣を 着て、家族と 出かけました。会場には 屋台が たくさん 並んでいて、たこ焼きや かき氷を 食べました。夜には 花火も 見ることができました。来年も行きたいと思っています。次は友達を誘ってみるつもりです。|Where was the summer festival?|At a nearby park|At a school|At the station|What did the speaker wear?|A yukata|A kimono|A uniform|What could they see at night?|Fireworks|A parade|A concert
31000015|45|図書館で|大学の 図書館は とても 広くて、本が 多いです。わたしは 週に 三回、そこで 勉強します。静かで 集中できるので、テストの 前は いつも 利用しています。でも、人気の 本は なかなか 借りられません。図書館で知り合った人と一緒に勉強することもあります。いい友達ができました。|How often does the speaker study at the library?|Three times a week|Every day|Once a month|Why does the speaker like the library?|It is quiet and easy to concentrate|It is very close to their family home|It has a cafe|What is difficult at the library?|Borrowing popular books|Finding a seat|Returning books
31000016|45|運動を始めた|健康の ために、先月から 毎朝 三十分 走ることにしました。最初は とても 疲れましたが、だんだん 慣れてきました。今は 走った あとで シャワーを 浴びてから 学校へ 行きます。体の 調子が よくなりました。来月は町のマラソン大会に参加するつもりです。それまでに少し長く走る練習もしたいです。|What did the speaker decide to do last month?|Run for thirty minutes every morning|Go swimming at the pool every single week|Walk to school|How does the speaker feel now?|More used to running|More tired than before|Unable to sleep|What does the speaker do after running?|Take a shower|Eat breakfast|Study English
31000017|46|映画の感想|先週、友達に すすめられて 新しい 映画を 見ました。話が とても おもしろくて、最後は 泣いてしまいました。わたしは この 映画を もう一度 見たいです。友達にも ぜひ 見てほしいです。映画館で見たので、大きな画面と音がすごかったです。また友達と行きたいです。|Why did the speaker watch the new movie?|A friend recommended it|They saw an advertisement|It was on TV|What happened at the end?|The speaker cried|The speaker laughed|The speaker fell asleep|What does the speaker want to do?|Watch the movie again|Buy the book|Visit the cinema
31000018|46|音楽会|きのう、学校の 音楽会に 行きました。友達が ピアノを ひいたので、わたしは とても 感動しました。音楽会の あと、みんなで 写真を とりました。友達は 来年も 出たいと 言っていました。友達は毎日練習したそうで、本番ではミスがありませんでした。わたしも習ってみたくなりました。|What did the speaker's friend play?|The piano|The guitar|The drums|How did the speaker feel?|Very moved|Bored|Nervous|What did everyone do after the concert?|Took photos|Went home|Ate dinner
31000019|47|沖縄旅行|去年の 夏、家族と 沖縄へ 行きました。海が とても きれいで、一日中 泳いでいました。昼ごはんに 沖縄の 料理を 食べました。日本語の 先生に すすめられた お店で、とても おいしかったです。次は冬に行ってみたいです。冬の海もきれいだと聞いたからです。|When did the speaker go to Okinawa?|Last summer|Last winter|This spring|What did the speaker do all day?|Swam in the sea|Read books|Took photos|Who recommended the restaurant?|Their Japanese teacher|Their father|A hotel clerk
31000020|47|お弁当を作る|大学へ 行く日は、なるべく お弁当を 作るように しています。朝は 時間が ないので、前の 晩に おかずを 用意しておきます。自分で 作った お弁当は、買う ものより 安くて おいしいです。料理が苦手な友達にも、簡単に作れる方法を教えてあげたいと思っています。|What does the speaker try to do on school days?|Make a lunch box|Buy lunch at school|Skip breakfast|When does the speaker prepare the side dishes?|The night before|In the morning|On weekends|What does the speaker say about homemade lunch?|Cheaper and tastier|Bigger and heavier|Difficult to make
31000021|47|雪の日|今朝 起きたら、外は 雪で まっ白でした。わたしは 子どもが 雪だるまを 作っているのを 見ました。学校へ 行く 道は 少し 危なかったので、いつもより ゆっくり 歩きました。バスが 時間どおりに 来るか 心配でした。昼ごろには雪がやみ、午後からは青い空が見えるようになりました。|What was the weather like this morning?|Snowy|Rainy|Sunny|What were the children making?|A snowman|A snowball|A snow house|Why did the speaker walk slowly?|The road was a little dangerous|They were tired|They had heavy bags
31000022|47|面接|先週、アルバイトの 面接を 受けました。店長に なぜ その 仕事を したいのか 聞かれました。わたしは 人と 話すことが 好きだと 答えました。緊張しましたが、最後まで 話すことができました。一週間後、店から電話をもらって、採用されたことが分かりました。とても安心しました。|What did the speaker have last week?|A part-time job interview|A final exam|A school meeting|What did the manager ask?|Why the speaker wanted the job|If the speaker could drive|When the speaker could start|What did the speaker say they like?|Talking with people|Working alone|Studying languages
31000023|47|クラブ活動|わたしは テニス部に 入っています。毎週 火曜日と 金曜日に 練習が あります。先週の 試合では 負けてしまいましたが、いい 経験に なりました。もっと 上手に なれるように 練習を 続けています。コーチは「負けても続けることが大切だ」と言ってくれました。来月の試合までに頑張りたいです。|Which club is the speaker in?|Tennis club|Football club|Music club|What happened in last week's match?|They lost|They won|It was cancelled|What is the speaker doing now?|Continuing to practice|Looking for a new club|Stopping tennis
31000024|47|母の料理|わたしの 母は 料理が とても 上手です。家族が 集まる 日は、いつも たくさんの 料理を 作ってくれます。わたしも 母のような 料理人に なりたいので、休みの 日は いっしょに 台所に 立っています。母は「料理は心で作るものだ」とよく話してくれます。わたしもそんな人になりたいです。|What is the speaker's mother good at?|Cooking|Singing|Painting|When does the mother cook many dishes?|On days when the family gathers|Every morning|On the speaker's birthday|What does the speaker do on holidays?|Cook with their mother|Go to work|Study at the library
31000025|47|将来の夢|わたしの 将来の 夢は、日本語を つかう 仕事に つくことです。その ために、毎日 単語を 覚えたり、ニュースを 聞いたりしています。まだ 難しいですが、あきらめずに 続ければ、きっと かなうと 思います。友達にも「毎日続ければ必ずできるようになるよ」と応援されています。|What is the speaker's dream for the future?|To have a job using Japanese|To become a teacher|To travel around Japan|What does the speaker do every day?|Memorises words and listens to news|Watches Japanese movies|Writes letters|What does the speaker believe?|Their dream will come true if they don't give up|Japanese is nearly impossible to learn without living there|They will change their dream
    """.trimIndent().lines().filter { it.isNotBlank() }.map { line ->
        val p = line.split('|')
        val questions = mutableListOf<List<String>>()
        var i = 4
        while (i + 3 < p.size) {
            questions += p.subList(i, i + 4)
            i += 4
        }
        Spec(p[0].toInt(), p[1].toInt(), p[2], p[3], questions)
    }

    val payloads: List<ReadingUnitPayload> by lazy {
        var lessonId = 11000
        var challengeId = 460_000_000
        var optionId = 1_200_000_000
        val vocabLessons = JapaneseN4VocabData.payloads.associate { it.unitId to it.lessons.size }
        SPECS.groupBy { it.unitId }.toSortedMap().map { (unitId, unitSpecs) ->
            val lessons = mutableListOf<LessonEntity>()
            val passages = mutableListOf<ReadingPassageEntity>()
            val challenges = mutableListOf<ChallengeEntity>()
            val options = mutableListOf<ChallengeOptionEntity>()
            val lessonIdForUnit = lessonId++
            val order = JapaneseN4VocabData.FIRST_ORDER.getValue(unitId) + vocabLessons.getValue(unitId)
            lessons += LessonEntity(
                id = lessonIdForUnit,
                unitId = unitId,
                title = "Reading: " + unitSpecs.first().title,
                orderIndex = order,
            )
            var passageOrder = 0
            var challengeOrder = 0
            unitSpecs.forEach { spec ->
                passages += ReadingPassageEntity(
                    id = spec.id,
                    unitId = unitId,
                    lessonId = lessonIdForUnit,
                    title = spec.title,
                    body = spec.body,
                    audioSrc = "asset:///audio/ja/ja_n4_passage_${spec.id}.ogg",
                    orderIndex = passageOrder++,
                )
                spec.questions.forEach { q ->
                    val id = challengeId++
                    challenges += ChallengeEntity(
                        id = id,
                        lessonId = lessonIdForUnit,
                        type = ChallengeType.STORY,
                        question = q[0],
                        orderIndex = challengeOrder++,
                        passageId = spec.id,
                    )
                    val choices = listOf(q[1] to true) + q.drop(2).map { it to false }
                    choices.forEachIndexed { _, (text, correct) ->
                        options += ChallengeOptionEntity(
                            id = optionId++,
                            challengeId = id,
                            text = text,
                            correct = correct,
                        )
                    }
                }
            }
            ReadingUnitPayload(unitId, lessons, passages, challenges, options)
        }
    }
}
