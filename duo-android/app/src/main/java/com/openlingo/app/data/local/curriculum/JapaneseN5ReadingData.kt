package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.entities.ReadingPassageEntity
import com.openlingo.app.data.local.models.ChallengeType

/**
 * Generated Japanese N5 graded reading (Phase 4): 20 passages of 40-120
 * characters across units 20-27, with three comprehension questions each.
 */
object JapaneseN5ReadingData {

    private data class Spec(
        val id: Int,
        val unitId: Int,
        val title: String,
        val body: String,
        val questions: List<List<String>>,
    )

    private val SPECS: List<Spec> = """
30000001|20|わたしの一日|わたしは まいあさ ろくじに おきます。あさごはんを たべてから、じてんしゃで がっこうへ いきます。よるは じゅうじに ねます。|What time does the speaker get up?|Six o'clock|Seven o'clock|Eight o'clock|How does the speaker go to school?|By bicycle|By bus|On foot today|When does the speaker go to bed?|At ten o'clock|At nine o'clock|At eleven o'clock
30000002|20|かぞく|わたしの かぞくは よにんです。ちちと ははと あねと わたしです。あねは だいがくせいで、まいにち べんきょうします。|How many people are in the speaker's family?|Four|Three|Five|Who is a university student?|The older sister|The older brother|The father|What does the older sister do every day?|Study|Work at a bank|Cook dinner
30000003|21|あさごはん|わたしは まいあさ パンと たまごを たべます。ぎゅうにゅうも のみます。あさごはんの あとで、はを みがきます。|What does the speaker eat for breakfast?|Bread and eggs|Rice and fish|Soup and salad|What else does the speaker drink?|Milk|Tea|Coffee|What does the speaker do after breakfast?|Brush their teeth|Go to bed|Clean the bedroom well
30000004|21|がっこう|がっこうは えきの ちかくに あります。わたしは まいにち あるいて いきます。ともだちと いっしょに べんきょうします。|Where is the school?|Near the station|Near the park|Next to the hospital|How does the speaker go to school?|On foot|By train|By car|Who does the speaker study with?|Friends|A teacher|Family
30000005|22|すきな たべもの|わたしは すしが すきです。でも、なっとうは あまり すきではありません。まいしゅう にちようびに かぞくと すしを たべます。|What food does the speaker like?|Sushi|Natto|Curry|What food does the speaker not like very much?|Natto|Sushi|Fish|When does the family eat sushi?|On Sundays|On Saturdays|Every morning
30000006|22|しゅうまつ|どようびに こうえんへ いきました。こうえんは とても きれいでした。そこで ともだちと サッカーを しました。|Where did the speaker go on Saturday?|To the park|To the library|To the sea|How was the park?|Very beautiful|Very small|Very noisy|What did the speaker do with a friend?|Played football|Read books|Ate lunch
30000007|23|てんき|きょうは あさから あめが ふっています。だから、かさを もって がっこうへ いきます。あしたは はれると おもいます。|What is the weather like today?|It is raining|It is snowing|It is sunny|What does the speaker take to school?|An umbrella|A coat|A hat|What does the speaker think about tomorrow?|It will be sunny|It will snow|It will be windy
30000008|23|ともだち|わたしの ともだちは アナさんです。アナさんは スペインから きました。にほんごが じょうずです。いっしょに えいがを みます。|Where is Ana from?|Spain|France|Japan|What is Ana good at?|Japanese|Cooking|Music|What do they do together?|Watch movies|Play tennis|Study math
30000009|24|へや|わたしの へやは あまり おおきくありません。つくえの うえに ほんが あります。まどから やまが みえます。|How big is the speaker's room?|Not very big|Very big|Very small and dark|What is on the desk?|Books|A cat|A telephone|What can the speaker see from the window?|A mountain|The sea|A station
30000010|24|かいもの|きのう デパートへ いきました。あたらしい くつを かいました。ねだんは さんぜんえんでした。とても やすいです。|Where did the speaker go yesterday?|To a department store|To a station|To a hospital|What did the speaker buy?|New shoes|A new bag|A new hat|How much did the shoes cost?|3,000 yen|300 yen|30,000 yen
30000011|25|でんしゃ|まいにち でんしゃで かいしゃへ いきます。でんしゃは あさ とても こみます。わたしは いつも ほんを よみます。|How does the speaker go to the office?|By train|By bus|By car|When is the train very crowded?|In the morning|At night|On Sundays|What does the speaker always read?|A book|A newspaper|A magazine
30000012|25|たんじょうび|わたしの たんじょうびは しがつに あります。せんげつ、ともだちが ケーキを つくりました。とても おいしかったです。|When is the speaker's birthday?|In April|In August|In January|What did a friend make last month?|A cake|A book|A meal|How was the cake?|Very delicious|Too sweet|Not good
30000013|26|ペット|わたしの いえには ねこが います。ねこは しろくて ちいさいです。まいばん わたしの そばで ねます。|What pet does the speaker have?|A cat|A dog|A bird|What is the pet like?|White and small|Black and big|Brown and quiet|Where does the cat sleep every night?|Beside the speaker|On the desk|Outside
30000014|26|なつやすみ|なつやすみに かぞくと うみへ いきました。うみは あおくて きれいでした。そこで すいかを たべました。|Where did the family go in summer vacation?|To the sea|To the mountains|To a library|What was the sea like?|Blue and beautiful|Cold and dark|Small and dirty|What did they eat there?|Watermelon|Ice cream|Sushi
30000015|27|りょうり|わたしは りょうりが すきです。にちようびに ははと いっしょに カレーを つくります。とても おいしいです。|What does the speaker like?|Cooking|Shopping|Sports|When do they cook curry?|On Sundays|On weekdays|Every morning|Who cooks with the speaker?|The mother|A friend|The father
30000016|27|しゅみ|わたしの しゅみは おんがくを きくことです。まいにち よる ラジオで にほんの うたを ききます。|What is the speaker's hobby?|Listening to music|Reading books|Playing football|When does the speaker listen to music?|Every night|Every morning|On weekends|What kind of songs does the speaker listen to?|Japanese songs|English songs|Spanish songs
30000017|20|としょかん|としょかんは がっこうの となりに あります。しずかで、べんきょうが しやすいです。わたしは よく そこで ほんを よみます。|Where is the library?|Next to the school|In front of the station|Near the hospital|What is the library like?|Quiet and easy to study in|Big and noisy|Small and bright|What does the speaker often do there?|Read books|Meet friends|Drink coffee
30000018|21|いぬ|わたしの いえの ちかくに こうえんが あります。まいあさ、そこで いぬと さんぽを します。いぬは とても げんきです。|What is near the speaker's house?|A park|A school|A station|What does the speaker do every morning?|Walk the dog|Go shopping|Clean the house|How is the dog?|Very lively|Very quiet|Very old
30000019|22|りょこう|らいげつ、ともだちと きょうとへ いきます。きょうとは てらが おおいそうです。しゃしんを たくさん とりたいです。|When will the speaker go to Kyoto?|Next month|Next week|Tomorrow|Who will the speaker go with?|A friend|Family|A teacher|What does the speaker want to take many of?|Photos|Books|Presents
30000020|23|にほん|わたしは にほんごを まいにち べんきょうしています。むずかしいですが、おもしろいです。いつか にほんで はたらきたいです。|What does the speaker study every day?|Japanese|English|History|How does the speaker find Japanese?|Difficult but interesting|Easy and boring|Difficult and boring|What does the speaker want to do someday?|Work in Japan|Travel to Spain|Teach English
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
        var lessonId = 9500
        var challengeId = 420_000_000
        var optionId = 1_000_000_000
        val vocabLessons = JapaneseN5VocabData.payloads.associate { it.unitId to it.lessons.size }
        SPECS.groupBy { it.unitId }.toSortedMap().map { (unitId, unitSpecs) ->
            val lessons = mutableListOf<LessonEntity>()
            val passages = mutableListOf<ReadingPassageEntity>()
            val challenges = mutableListOf<ChallengeEntity>()
            val options = mutableListOf<ChallengeOptionEntity>()
            val lessonIdForUnit = lessonId++
            val order = JapaneseN5VocabData.FIRST_ORDER.getValue(unitId) + vocabLessons.getValue(unitId)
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
                    audioSrc = "asset:///audio/ja/ja_passage_${spec.id}.ogg",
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
                    choices.forEachIndexed { index, (text, correct) ->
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
