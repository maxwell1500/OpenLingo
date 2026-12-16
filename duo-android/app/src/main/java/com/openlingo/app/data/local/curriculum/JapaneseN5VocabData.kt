package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.models.ChallengeType
import java.util.Locale

/**
 * Generated Japanese N5 vocabulary (Phase 4): 829 scope lemmas from
 * docs/curriculum-scope/ja-n5.tsv, taught as INTRO cards plus SELECT recall
 * checks across the existing N5 units 20-27.
 */
object JapaneseN5VocabData {

    private data class ScopeWord(
        val lemma: String,
        val reading: String,
        val gloss: String,
        val pos: String,
        val audioFile: String,
    )

    private val WORDS: List<ScopeWord> = """
私|わたくし|I|pron|ja_vocab_0.ogg
あなた|あなた|you|pron|ja_vocab_1.ogg
彼|かれ|he|pron|ja_vocab_2.ogg
彼女|かのじょ|she|pron|ja_vocab_3.ogg
私たち|わたくしたち|we|pron|ja_vocab_4.ogg
人|ひと|person|noun|ja_vocab_5.ogg
男|おとこ|man|noun|ja_vocab_6.ogg
女|おんな|woman|noun|ja_vocab_7.ogg
男の人|おとこのひと|man|noun|ja_vocab_8.ogg
女の人|おんなのひと|woman|noun|ja_vocab_9.ogg
子供|こども|child|noun|ja_vocab_10.ogg
大人|おとな|adult|noun|ja_vocab_11.ogg
友達|ともだち|friend|noun|ja_vocab_12.ogg
家族|かぞく|family|noun|ja_vocab_13.ogg
父|ちち|father|noun|ja_vocab_14.ogg
母|はは|mother|noun|ja_vocab_15.ogg
両親|りょーしん|parents|noun|ja_vocab_16.ogg
兄|あに|older brother|noun|ja_vocab_17.ogg
姉|あね|older sister|noun|ja_vocab_18.ogg
弟|おとーと|younger brother|noun|ja_vocab_19.ogg
妹|いもーと|younger sister|noun|ja_vocab_20.ogg
お父さん|おちちさん|father|noun|ja_vocab_21.ogg
お母さん|おははさん|mother|noun|ja_vocab_22.ogg
お兄さん|おあにさん|older brother|noun|ja_vocab_23.ogg
お姉さん|おねーさん|older sister|noun|ja_vocab_24.ogg
弟さん|おとーとさん|younger brother|noun|ja_vocab_25.ogg
妹さん|いもーとさん|younger sister|noun|ja_vocab_26.ogg
おじいさん|おじーさん|grandfather|noun|ja_vocab_27.ogg
おばあさん|おばーさん|grandmother|noun|ja_vocab_28.ogg
おじさん|おじさん|uncle|noun|ja_vocab_29.ogg
おばさん|おばさん|aunt|noun|ja_vocab_30.ogg
主人|しゅじん|husband|noun|ja_vocab_31.ogg
奥さん|おくさん|wife|noun|ja_vocab_32.ogg
赤ちゃん|あかちゃん|baby|noun|ja_vocab_33.ogg
先生|せんせー|teacher|noun|ja_vocab_34.ogg
学生|がくせー|student|noun|ja_vocab_35.ogg
留学生|りゅーがくせー|international student|noun|ja_vocab_36.ogg
医者|いしゃ|doctor|noun|ja_vocab_37.ogg
看護師|かんごし|nurse|noun|ja_vocab_38.ogg
会社員|kaishain|company employee|noun|ja_vocab_39.ogg
銀行員|ぎんこーいん|bank employee|noun|ja_vocab_40.ogg
警察|けーさつ|police officer|noun|ja_vocab_41.ogg
店員|てんいん|shop assistant|noun|ja_vocab_42.ogg
運転手|untenshu|driver|noun|ja_vocab_43.ogg
料理人|りょーりにん|cook|noun|ja_vocab_44.ogg
この|この|this|det|ja_vocab_45.ogg
その|その|that|det|ja_vocab_46.ogg
あの|あの|that over there|det|ja_vocab_47.ogg
どの|どの|which|det|ja_vocab_48.ogg
ここ|ここ|here|pron|ja_vocab_49.ogg
そこ|そこ|there|pron|ja_vocab_50.ogg
あそこ|あそこ|over there|pron|ja_vocab_51.ogg
どこ|doko|where|pron|ja_vocab_52.ogg
こちら|こちら|this way|phrase|ja_vocab_53.ogg
そちら|そちら|that way|phrase|ja_vocab_54.ogg
あちら|あちら|that way over there|phrase|ja_vocab_55.ogg
どちら|Dochira|which way|phrase|ja_vocab_56.ogg
これ|kore|this (near me)|pron|ja_vocab_57.ogg
それ|sore|that one|pron|ja_vocab_58.ogg
あれ|are|that one over there|pron|ja_vocab_59.ogg
どれ|どれ|which one|pron|ja_vocab_60.ogg
誰|だれ|who|pron|ja_vocab_61.ogg
何|nan|what|pron|ja_vocab_62.ogg
いつ|いつ|when|adv|ja_vocab_63.ogg
どこで|どこで|where|phrase|ja_vocab_64.ogg
なぜ|なぜ|why|adv|ja_vocab_65.ogg
どう|どー|how|adv|ja_vocab_66.ogg
どんな|どんな|what kind|det|ja_vocab_67.ogg
いくら|いくら|how much|phrase|ja_vocab_68.ogg
いくつ|いくつ|how many|phrase|ja_vocab_69.ogg
どれくらい|どれくらい|how long|phrase|ja_vocab_70.ogg
はい|Hai|はい — Yes|interj|ja_vocab_71.ogg
いいえ|いーえ|no|interj|ja_vocab_72.ogg
そうです|そーです|that is right|phrase|ja_vocab_73.ogg
違います|ちがいます|that is wrong|phrase|ja_vocab_74.ogg
お願いします|Onegaishimasu|please|phrase|ja_vocab_75.ogg
ありがとうございます|ありがとーございます|thank you|phrase|ja_vocab_76.ogg
ありがとう|Arigatou|ありがとう — Thank you|phrase|ja_vocab_77.ogg
すみません|Sumimasen|Excuse me / Sorry|phrase|ja_vocab_78.ogg
ごめんなさい|ごめんなさい|I am sorry|phrase|ja_vocab_79.ogg
はじめまして|はじめまして|nice to meet you|phrase|ja_vocab_80.ogg
どうぞ|どーぞ|please go ahead|phrase|ja_vocab_81.ogg
いただきます|Itadakimasu|thank you for the meal|phrase|ja_vocab_82.ogg
ごちそうさまでした|ごちそーさまでした|thank you for the meal|phrase|ja_vocab_83.ogg
おやすみなさい|おやすみなさい|good night|phrase|ja_vocab_84.ogg
さようなら|さよーなら|goodbye|phrase|ja_vocab_85.ogg
行ってきます|いってきます|I am leaving|phrase|ja_vocab_86.ogg
ただいま|ただいま|I am home|phrase|ja_vocab_87.ogg
おかえりなさい|おかえりなさい|welcome back|phrase|ja_vocab_88.ogg
名前|なまえ|name|noun|ja_vocab_89.ogg
姓|せー|surname|noun|ja_vocab_90.ogg
年|ねん|year|noun|ja_vocab_91.ogg
歳|とし|years old|noun|ja_vocab_92.ogg
月|tsuki|month|noun|ja_vocab_93.ogg
日|hi|day|noun|ja_vocab_94.ogg
曜日|よーび|day of the week|noun|ja_vocab_95.ogg
今日|きょー|today|noun|ja_vocab_96.ogg
明日|あす|tomorrow|noun|ja_vocab_97.ogg
昨日|kinou|yesterday|noun|ja_vocab_98.ogg
一昨日|いっさくひ|the day before yesterday|noun|ja_vocab_99.ogg
明後日|みょーごにち|the day after tomorrow|noun|ja_vocab_100.ogg
毎日|mainichi|every day|noun|ja_vocab_101.ogg
毎朝|まいあさ|every morning|noun|ja_vocab_102.ogg
毎晩|まいばん|every night|noun|ja_vocab_103.ogg
毎週|maishuu|every week|noun|ja_vocab_104.ogg
毎月|まいつき|every month|noun|ja_vocab_105.ogg
毎年|まいとし|every year|noun|ja_vocab_106.ogg
今|ima|now|noun|ja_vocab_107.ogg
朝|asa|morning|noun|ja_vocab_108.ogg
昼|hiru|noon|noun|ja_vocab_109.ogg
夜|yoru|night|noun|ja_vocab_110.ogg
晩|ばん|evening|noun|ja_vocab_111.ogg
午前|ごぜん|AM|noun|ja_vocab_112.ogg
午後|ごご|PM|noun|ja_vocab_113.ogg
時間|Jikan|time|noun|ja_vocab_114.ogg
時|とき|o'clock|noun|ja_vocab_115.ogg
分|ぶん|minute|noun|ja_vocab_116.ogg
半|はん|half|noun|ja_vocab_117.ogg
今朝|kesa|this morning|noun|ja_vocab_118.ogg
今晩|こんばん|this evening|noun|ja_vocab_119.ogg
来週|らいしゅー|next week|noun|ja_vocab_120.ogg
先週|せんしゅー|last week|noun|ja_vocab_121.ogg
再来週|さらいしゅー|week after next|noun|ja_vocab_122.ogg
来月|らいげつ|next month|noun|ja_vocab_123.ogg
先月|せんげつ|last month|noun|ja_vocab_124.ogg
来年|らいねん|next year|noun|ja_vocab_125.ogg
去年|きょねん|last year|noun|ja_vocab_126.ogg
一昨年|いっさくねん|year before last|noun|ja_vocab_127.ogg
月曜日|げつよーひ|Monday|noun|ja_vocab_128.ogg
火曜日|かよーひ|Tuesday|noun|ja_vocab_129.ogg
水曜日|すいよーひ|Wednesday|noun|ja_vocab_130.ogg
木曜日|もくよーひ|Thursday|noun|ja_vocab_131.ogg
金曜日|きんよーひ|Friday|noun|ja_vocab_132.ogg
土曜日|どよーひ|Saturday|noun|ja_vocab_133.ogg
日曜日|にちよーひ|Sunday|noun|ja_vocab_134.ogg
週末|しゅーまつ|weekend|noun|ja_vocab_135.ogg
誕生日|たんじょーひ|birthday|noun|ja_vocab_136.ogg
休み|やすみ|holiday|noun|ja_vocab_137.ogg
夏休み|なつやすみ|summer holiday|noun|ja_vocab_138.ogg
春休み|はるやすみ|spring holiday|noun|ja_vocab_139.ogg
冬休み|ふゆやすみ|winter holiday|noun|ja_vocab_140.ogg
一|ichi|One (1)|num|ja_vocab_141.ogg
二|ni|Two (2)|num|ja_vocab_142.ogg
三|san|Three (3)|num|ja_vocab_143.ogg
四|よん|four|num|ja_vocab_144.ogg
五|ご|five|num|ja_vocab_145.ogg
六|ろく|six|num|ja_vocab_146.ogg
七|なな|seven|num|ja_vocab_147.ogg
八|はち|eight|num|ja_vocab_148.ogg
九|きゅー|nine|num|ja_vocab_149.ogg
十|じゅー|ten|num|ja_vocab_150.ogg
十一|じゅーいち|eleven|num|ja_vocab_151.ogg
十二|じゅーに|twelve|num|ja_vocab_152.ogg
二十|にじゅー|twenty|num|ja_vocab_153.ogg
百|ひゃく|hundred|num|ja_vocab_154.ogg
千|せん|thousand|num|ja_vocab_155.ogg
万|よろず|ten thousand|num|ja_vocab_156.ogg
零|れー|zero|num|ja_vocab_157.ogg
一番|いちばん|number one|num|ja_vocab_158.ogg
二番|にばん|number two|num|ja_vocab_159.ogg
一つ|ひとつ|one thing|num|ja_vocab_160.ogg
二つ|ふたつ|two things|num|ja_vocab_161.ogg
三つ|みっつ|three things|num|ja_vocab_162.ogg
四つ|よっつ|four things|num|ja_vocab_163.ogg
五つ|いつつ|five things|num|ja_vocab_164.ogg
六つ|むっつ|six things|num|ja_vocab_165.ogg
七つ|ななつ|seven things|num|ja_vocab_166.ogg
八つ|やっつ|eight things|num|ja_vocab_167.ogg
九つ|ここのつ|nine things|num|ja_vocab_168.ogg
一人|Hitori|One person|num|ja_vocab_169.ogg
二人|Futari|Two people|num|ja_vocab_170.ogg
三人|Sannin|Three people|num|ja_vocab_171.ogg
四人|よにん|four people|num|ja_vocab_172.ogg
五人|ごにん|five people|num|ja_vocab_173.ogg
何人|なんにん|how many people|phrase|ja_vocab_174.ogg
一本|いちぽん|one long object|num|ja_vocab_175.ogg
二本|にぽん|two long objects|num|ja_vocab_176.ogg
一枚|いちまい|one flat object|num|ja_vocab_177.ogg
二枚|にまい|two flat objects|num|ja_vocab_178.ogg
一冊|Issatsu|One book (books classifier)|num|ja_vocab_179.ogg
二冊|にさつ|two books|num|ja_vocab_180.ogg
一台|いちだい|one machine|num|ja_vocab_181.ogg
二台|にだい|two machines|num|ja_vocab_182.ogg
一個|いちこ|one small object|num|ja_vocab_183.ogg
二個|にこ|two small objects|num|ja_vocab_184.ogg
一杯|いっぱい|one cup|num|ja_vocab_185.ogg
二杯|にはい|two cups|num|ja_vocab_186.ogg
匹|ぴき|small animal counter|phrase|ja_vocab_187.ogg
一匹|いちぴき|one small animal|num|ja_vocab_188.ogg
二匹|にぴき|two small animals|num|ja_vocab_189.ogg
回|かい|times|noun|ja_vocab_190.ogg
一回|いちかい|one time|num|ja_vocab_191.ogg
二回|にかい|two times|num|ja_vocab_192.ogg
時々|tokidoki|sometimes|adv|ja_vocab_193.ogg
朝ごはん|あさごはん|breakfast|noun|ja_vocab_194.ogg
昼ごはん|ひるごはん|lunch|noun|ja_vocab_195.ogg
晩ごはん|ばんごはん|dinner|noun|ja_vocab_196.ogg
今週|こんしゅー|this week|noun|ja_vocab_197.ogg
何日|なんにち|what day|phrase|ja_vocab_198.ogg
何時|なんじ|what time|phrase|ja_vocab_199.ogg
何分|なにぶん|what minute|phrase|ja_vocab_200.ogg
何歳|なんさい|how old|phrase|ja_vocab_201.ogg
何月|なんがつ|what month|phrase|ja_vocab_202.ogg
何曜日|なんよーひ|what day of the week|phrase|ja_vocab_203.ogg
前|まえ|before|noun|ja_vocab_204.ogg
後|あと|after|noun|ja_vocab_205.ogg
先|さき|previous|noun|ja_vocab_206.ogg
次|じ|next|noun|ja_vocab_207.ogg
最近|さいきん|recently|adv|ja_vocab_208.ogg
すぐ|すぐ|soon|adv|ja_vocab_209.ogg
もう|もー|already|adv|ja_vocab_210.ogg
まだ|まだ|not yet|adv|ja_vocab_211.ogg
あとで|あとで|later|adv|ja_vocab_212.ogg
いま|いま|now|adv|ja_vocab_213.ogg
いつも|いつも|always|adv|ja_vocab_214.ogg
たいてい|たいてい|usually|adv|ja_vocab_215.ogg
たまに|たまに|occasionally|adv|ja_vocab_216.ogg
決して|けっして|never|adv|ja_vocab_217.ogg
必ず|かならず|certainly|adv|ja_vocab_218.ogg
きっと|きっと|surely|adv|ja_vocab_219.ogg
ごはん|ごはん|rice|noun|ja_vocab_220.ogg
米|こめ|rice|noun|ja_vocab_221.ogg
パン|Pan|bread|noun|ja_vocab_222.ogg
肉|にく|meat|noun|ja_vocab_223.ogg
牛肉|ぎゅーにく|beef|noun|ja_vocab_224.ogg
豚肉|ぶたにく|pork|noun|ja_vocab_225.ogg
鶏肉|けーにく|chicken|noun|ja_vocab_226.ogg
魚|さかな|fish|noun|ja_vocab_227.ogg
卵|たまご|egg|noun|ja_vocab_228.ogg
野菜|yasai|vegetables|noun|ja_vocab_229.ogg
果物|くだもの|fruit|noun|ja_vocab_230.ogg
りんご|りんご|apple|noun|ja_vocab_231.ogg
みかん|みかん|mandarin orange|noun|ja_vocab_232.ogg
ぶどう|ぶどー|grape|noun|ja_vocab_233.ogg
バナナ|ばなな|banana|noun|ja_vocab_234.ogg
桃|もも|peach|noun|ja_vocab_235.ogg
いちご|いちご|strawberry|noun|ja_vocab_236.ogg
野菜サラダ|やさいさらだ|vegetable salad|noun|ja_vocab_237.ogg
サラダ|さらだ|salad|noun|ja_vocab_238.ogg
スープ|すーぷ|soup|noun|ja_vocab_239.ogg
みそ汁|みそしる|miso soup|noun|ja_vocab_240.ogg
ご飯|ごはん|cooked rice|noun|ja_vocab_241.ogg
おかず|おかず|side dish|noun|ja_vocab_242.ogg
寿司|Sushi|Sushi|noun|ja_vocab_243.ogg
天ぷら|てんぷら|tempura|noun|ja_vocab_244.ogg
ラーメン|らーめん|ramen|noun|ja_vocab_245.ogg
うどん|うどん|udon|noun|ja_vocab_246.ogg
そば|そば|soba|noun|ja_vocab_247.ogg
カレー|かれー|curry|noun|ja_vocab_248.ogg
ハンバーグ|はんばーぐ|hamburger steak|noun|ja_vocab_249.ogg
サンドイッチ|さんどいっち|sandwich|noun|ja_vocab_250.ogg
ピザ|Piza|pizza|noun|ja_vocab_251.ogg
ケーキ|けーき|cake|noun|ja_vocab_252.ogg
チョコレート|ちょこれーと|chocolate|noun|ja_vocab_253.ogg
アイスクリーム|あいすくりーむ|ice cream|noun|ja_vocab_254.ogg
砂糖|さとー|sugar|noun|ja_vocab_255.ogg
塩|しお|salt|noun|ja_vocab_256.ogg
しょうゆ|しょーゆ|soy sauce|noun|ja_vocab_257.ogg
こしょう|こしょー|pepper|noun|ja_vocab_258.ogg
バター|ばたー|butter|noun|ja_vocab_259.ogg
牛乳|ぎゅーにゅー|milk|noun|ja_vocab_260.ogg
ミルク|みるく|milk|noun|ja_vocab_261.ogg
お茶|Ocha|Green Tea|noun|ja_vocab_262.ogg
紅茶|こーちゃ|black tea|noun|ja_vocab_263.ogg
コーヒー|Koohii|Coffee|noun|ja_vocab_264.ogg
コーラ|こーら|cola|noun|ja_vocab_265.ogg
ジュース|じゅーす|juice|noun|ja_vocab_266.ogg
ビール|biiru|beer|noun|ja_vocab_267.ogg
お酒|おさけ|alcohol|noun|ja_vocab_268.ogg
水|みず|water|noun|ja_vocab_269.ogg
お湯|おゆ|hot water|noun|ja_vocab_270.ogg
湯|ゆ|hot water|noun|ja_vocab_271.ogg
氷|こーり|ice|noun|ja_vocab_272.ogg
お皿|おさら|plate|noun|ja_vocab_273.ogg
皿|sara|plate|noun|ja_vocab_274.ogg
茶碗|chawan|rice bowl|noun|ja_vocab_275.ogg
コップ|こっぷ|glass|noun|ja_vocab_276.ogg
グラス|ぐらす|glass|noun|ja_vocab_277.ogg
箸|hashi|chopsticks|noun|ja_vocab_278.ogg
スプーン|すぷーん|spoon|noun|ja_vocab_279.ogg
フォーク|ふぉーく|fork|noun|ja_vocab_280.ogg
ナイフ|ないふ|knife|noun|ja_vocab_281.ogg
はし|はし|chopsticks|noun|ja_vocab_282.ogg
食器|しょっき|tableware|noun|ja_vocab_283.ogg
鍋|nabe|pot|noun|ja_vocab_284.ogg
フライパン|ふらいぱん|frying pan|noun|ja_vocab_285.ogg
やかん|やかん|kettle|noun|ja_vocab_286.ogg
冷蔵庫|reezooko|refrigerator|noun|ja_vocab_287.ogg
電子レンジ|でんしれんじ|microwave|noun|ja_vocab_288.ogg
台所|daidokoro|kitchen|noun|ja_vocab_289.ogg
キッチン|きっちん|kitchen|noun|ja_vocab_290.ogg
食堂|しょくどー|dining hall|noun|ja_vocab_291.ogg
レストラン|Resutoran|Restaurant|noun|ja_vocab_292.ogg
喫茶店|きっさてん|coffee shop|noun|ja_vocab_293.ogg
カフェ|かふぇ|cafe|noun|ja_vocab_294.ogg
店|mise|shop|noun|ja_vocab_295.ogg
お店|おみせ|shop|noun|ja_vocab_296.ogg
本屋|ほんや|bookstore|noun|ja_vocab_297.ogg
花屋|はなや|flower shop|noun|ja_vocab_298.ogg
魚屋|sakana ya|a fish shop|noun|ja_vocab_299.ogg
肉屋|にくや|butcher|noun|ja_vocab_300.ogg
八百屋|yaoya|vegetable shop|noun|ja_vocab_301.ogg
パン屋|ぱんや|bakery|noun|ja_vocab_302.ogg
薬屋|kusuriya|pharmacy|noun|ja_vocab_303.ogg
薬局|やっきょく|pharmacy|noun|ja_vocab_304.ogg
スーパー|suupaa|supermarket|noun|ja_vocab_305.ogg
コンビニ|konbini|a convenience store|noun|ja_vocab_306.ogg
デパート|でぱーと|department store|noun|ja_vocab_307.ogg
銀行|ぎんこー|bank|noun|ja_vocab_308.ogg
郵便局|ゆーびんきょく|post office|noun|ja_vocab_309.ogg
病院|びょーいん|hospital|noun|ja_vocab_310.ogg
歯医者|はいしゃ|dentist|noun|ja_vocab_311.ogg
学校|がっこー|school|noun|ja_vocab_312.ogg
小学校|しょーがっこー|elementary school|noun|ja_vocab_313.ogg
中学校|ちゅーがっこー|junior high school|noun|ja_vocab_314.ogg
高校|こーこー|high school|noun|ja_vocab_315.ogg
大学|だいがく|university|noun|ja_vocab_316.ogg
教室|きょーしつ|classroom|noun|ja_vocab_317.ogg
図書館|としょかん|library|noun|ja_vocab_318.ogg
公園|こーえん|park|noun|ja_vocab_319.ogg
動物園|どーぶつえん|zoo|noun|ja_vocab_320.ogg
遊園地|ゆーえんち|amusement park|noun|ja_vocab_321.ogg
博物館|はくぶつかん|museum|noun|ja_vocab_322.ogg
美術館|びじゅつかん|art museum|noun|ja_vocab_323.ogg
映画館|えーがかん|cinema|noun|ja_vocab_324.ogg
劇場|げきじょー|theatre|noun|ja_vocab_325.ogg
会場|かいじょー|venue|noun|ja_vocab_326.ogg
ホテル|Hoteru|Hotel|noun|ja_vocab_327.ogg
旅館|りょかん|Japanese inn|noun|ja_vocab_328.ogg
家|いえ|house|noun|ja_vocab_329.ogg
うち|うち|home|noun|ja_vocab_330.ogg
部屋|へや|room|noun|ja_vocab_331.ogg
お風呂|おふろ|bath|noun|ja_vocab_332.ogg
風呂|ふろ|bath|noun|ja_vocab_333.ogg
トイレ|といれ|toilet|noun|ja_vocab_334.ogg
お手洗い|おてあらい|toilet|noun|ja_vocab_335.ogg
洗面所|senmenjo|washroom|noun|ja_vocab_336.ogg
玄関|げんかん|entrance|noun|ja_vocab_337.ogg
窓|mado|window|noun|ja_vocab_338.ogg
ドア|doa|door|noun|ja_vocab_339.ogg
戸|ど|door|noun|ja_vocab_340.ogg
壁|かべ|wall|noun|ja_vocab_341.ogg
床|ゆか|floor|noun|ja_vocab_342.ogg
天井|てんじょー|ceiling|noun|ja_vocab_343.ogg
屋根|やね|roof|noun|ja_vocab_344.ogg
庭|にわ|garden|noun|ja_vocab_345.ogg
駐車場|ちゅーしゃじょー|parking lot|noun|ja_vocab_346.ogg
階段|かいだん|stairs|noun|ja_vocab_347.ogg
エレベーター|えれべーたー|elevator|noun|ja_vocab_348.ogg
エスカレーター|えすかれーたー|escalator|noun|ja_vocab_349.ogg
アパート|あぱーと|apartment|noun|ja_vocab_350.ogg
マンション|まんしょん|apartment building|noun|ja_vocab_351.ogg
ビル|びる|building|noun|ja_vocab_352.ogg
建物|tatemono|A building|noun|ja_vocab_353.ogg
駅|Eki|Station|noun|ja_vocab_354.ogg
空港|Kuukou|airport|noun|ja_vocab_355.ogg
港|みなと|port|noun|ja_vocab_356.ogg
市場|しじょー|market|noun|ja_vocab_357.ogg
道|みち|road|noun|ja_vocab_358.ogg
通り|とーり|street|noun|ja_vocab_359.ogg
交差点|kousaten|Crossroads|noun|ja_vocab_360.ogg
角|kado|A corner|noun|ja_vocab_361.ogg
橋|はし|bridge|noun|ja_vocab_362.ogg
信号|shingou|A signal|noun|ja_vocab_363.ogg
車|くるま|car|noun|ja_vocab_364.ogg
自動車|じどーしゃ|car|noun|ja_vocab_365.ogg
電車|でんしゃ|train|noun|ja_vocab_366.ogg
地下鉄|ちかてつ|subway|noun|ja_vocab_367.ogg
新幹線|しんかんせん|bullet train|noun|ja_vocab_368.ogg
バス|ばす|bus|noun|ja_vocab_369.ogg
タクシー|Takushii|Taxi|noun|ja_vocab_370.ogg
自転車|じてんしゃ|bicycle|noun|ja_vocab_371.ogg
バイク|ばいく|motorcycle|noun|ja_vocab_372.ogg
船|ふね|ship|noun|ja_vocab_373.ogg
飛行機|ひこーき|airplane|noun|ja_vocab_374.ogg
乗り物|のりもの|vehicle|noun|ja_vocab_375.ogg
切符|kippu|ticket|noun|ja_vocab_376.ogg
定期券|teekiken|a season ticket|noun|ja_vocab_377.ogg
地図|ちず|map|noun|ja_vocab_378.ogg
荷物|にもつ|baggage|noun|ja_vocab_379.ogg
かばん|kaban|bag|noun|ja_vocab_380.ogg
鞄|かばん|bag|noun|ja_vocab_381.ogg
スーツケース|すーつけーす|suitcase|noun|ja_vocab_382.ogg
旅行|りょこー|trip|noun|ja_vocab_383.ogg
観光|かんこー|sightseeing|noun|ja_vocab_384.ogg
道順|みちじゅん|route|noun|ja_vocab_385.ogg
右|みぎ|right|noun|ja_vocab_386.ogg
左|ひだり|left|noun|ja_vocab_387.ogg
後ろ|うしろ|back|noun|ja_vocab_388.ogg
上|うえ|top|noun|ja_vocab_389.ogg
下|か|below|noun|ja_vocab_390.ogg
中|なか|inside|noun|ja_vocab_391.ogg
外|そと|outside|noun|ja_vocab_392.ogg
隣|となり|next to|noun|ja_vocab_393.ogg
近く|ちかく|nearby|noun|ja_vocab_394.ogg
向こう|むこー|beyond|noun|ja_vocab_395.ogg
東|ひがし|east|noun|ja_vocab_396.ogg
西|にし|west|noun|ja_vocab_397.ogg
南|みなみ|south|noun|ja_vocab_398.ogg
北|きた|north|noun|ja_vocab_399.ogg
山|Yama|mountain|noun|ja_vocab_400.ogg
川|kawa|river|noun|ja_vocab_401.ogg
海|うみ|sea|noun|ja_vocab_402.ogg
湖|こ|lake|noun|ja_vocab_403.ogg
池|いけ|pond|noun|ja_vocab_404.ogg
森|もり|forest|noun|ja_vocab_405.ogg
林|はやし|woods|noun|ja_vocab_406.ogg
木|き|tree|noun|ja_vocab_407.ogg
花|はな|flower|noun|ja_vocab_408.ogg
草|くさ|grass|noun|ja_vocab_409.ogg
空|そら|sky|noun|ja_vocab_410.ogg
天気|tenki|weather|noun|ja_vocab_411.ogg
雨|Ame|rain|noun|ja_vocab_412.ogg
雪|yuki|snow|noun|ja_vocab_413.ogg
風|kaze|wind|noun|ja_vocab_414.ogg
雲|kumo|cloud|noun|ja_vocab_415.ogg
晴れ|hare|clear weather|noun|ja_vocab_416.ogg
曇り|kumori|cloudy weather|noun|ja_vocab_417.ogg
台風|たいふー|typhoon|noun|ja_vocab_418.ogg
春|haru|spring|noun|ja_vocab_419.ogg
夏|natsu|summer|noun|ja_vocab_420.ogg
秋|aki|autumn|noun|ja_vocab_421.ogg
冬|fuyu|winter|noun|ja_vocab_422.ogg
季節|kisetsu|season|noun|ja_vocab_423.ogg
太陽|たいよー|sun|noun|ja_vocab_424.ogg
星|ほし|star|noun|ja_vocab_425.ogg
犬|いぬ|dog|noun|ja_vocab_426.ogg
猫|ねこ|cat|noun|ja_vocab_427.ogg
鳥|とり|bird|noun|ja_vocab_428.ogg
馬|うま|horse|noun|ja_vocab_429.ogg
牛|うし|cow|noun|ja_vocab_430.ogg
豚|ぶた|pig|noun|ja_vocab_431.ogg
羊|ひつじ|sheep|noun|ja_vocab_432.ogg
象|ぞー|elephant|noun|ja_vocab_433.ogg
熊|くま|bear|noun|ja_vocab_434.ogg
兎|うさぎ|rabbit|noun|ja_vocab_435.ogg
虫|むし|insect|noun|ja_vocab_436.ogg
動物|どーぶつ|animal|noun|ja_vocab_437.ogg
ペット|ぺっと|pet|noun|ja_vocab_438.ogg
服|fuku|clothes|noun|ja_vocab_439.ogg
着物|きもの|kimono|noun|ja_vocab_440.ogg
洋服|よーふく|Western clothes|noun|ja_vocab_441.ogg
シャツ|しゃつ|shirt|noun|ja_vocab_442.ogg
Tシャツ|てぃーしゃつ|T-shirt|noun|ja_vocab_443.ogg
ワイシャツ|わいしゃつ|white shirt|noun|ja_vocab_444.ogg
上着|うわぎ|jacket|noun|ja_vocab_445.ogg
コート|こーと|coat|noun|ja_vocab_446.ogg
セーター|せーたー|sweater|noun|ja_vocab_447.ogg
ズボン|ずぼん|trousers|noun|ja_vocab_448.ogg
スカート|すかーと|skirt|noun|ja_vocab_449.ogg
ワンピース|わんぴーす|one-piece dress|noun|ja_vocab_450.ogg
帽子|boshi|hat|noun|ja_vocab_451.ogg
靴|kutsu|shoes|noun|ja_vocab_452.ogg
くつ|くつ|shoes|noun|ja_vocab_453.ogg
靴下|kutsushita|socks|noun|ja_vocab_454.ogg
ネクタイ|ねくたい|necktie|noun|ja_vocab_455.ogg
手袋|てぶくろ|gloves|noun|ja_vocab_456.ogg
眼鏡|めがね|glasses|noun|ja_vocab_457.ogg
財布|saifu|wallet|noun|ja_vocab_458.ogg
時計|とけー|watch|noun|ja_vocab_459.ogg
傘|kasa|umbrella|noun|ja_vocab_460.ogg
鍵|かぎ|key|noun|ja_vocab_461.ogg
かぎ|かぎ|key|noun|ja_vocab_462.ogg
箱|はこ|box|noun|ja_vocab_463.ogg
紙|かみ|paper|noun|ja_vocab_464.ogg
ノート|のーと|notebook|noun|ja_vocab_465.ogg
手帳|てちょー|notebook|noun|ja_vocab_466.ogg
鉛筆|えんぴつ|pencil|noun|ja_vocab_467.ogg
えんぴつ|えんぴつ|pencil|noun|ja_vocab_468.ogg
ペン|ぺん|pen|noun|ja_vocab_469.ogg
ボールペン|ぼーるぺん|ballpoint pen|noun|ja_vocab_470.ogg
万年筆|まんねんひつ|fountain pen|noun|ja_vocab_471.ogg
消しゴム|けしごむ|eraser|noun|ja_vocab_472.ogg
定規|じょーぎ|ruler|noun|ja_vocab_473.ogg
本|hon|book|noun|ja_vocab_474.ogg
辞書|じしょ|dictionary|noun|ja_vocab_475.ogg
雑誌|ざっし|magazine|noun|ja_vocab_476.ogg
新聞|しんぶん|newspaper|noun|ja_vocab_477.ogg
手紙|tegami|letter|noun|ja_vocab_478.ogg
はがき|はがき|postcard|noun|ja_vocab_479.ogg
封筒|fuutoo|envelope|noun|ja_vocab_480.ogg
切手|kitte|stamp|noun|ja_vocab_481.ogg
写真|しゃしん|photograph|noun|ja_vocab_482.ogg
絵|え|picture|noun|ja_vocab_483.ogg
絵本|えほん|picture book|noun|ja_vocab_484.ogg
シーディー|しーでぃー|CD|noun|ja_vocab_485.ogg
テープ|てーぷ|tape|noun|ja_vocab_486.ogg
ビデオ|びでお|video|noun|ja_vocab_487.ogg
ラジオ|らじお|radio|noun|ja_vocab_488.ogg
テレビ|Terebi|Television|noun|ja_vocab_489.ogg
カメラ|Kamera|Camera|noun|ja_vocab_490.ogg
電話|でんわ|telephone|noun|ja_vocab_491.ogg
携帯電話|けーたいでんわ|mobile phone|noun|ja_vocab_492.ogg
パソコン|ぱそこん|personal computer|noun|ja_vocab_493.ogg
コンピューター|こんぴゅーたー|computer|noun|ja_vocab_494.ogg
電灯|でんとー|electric light|noun|ja_vocab_495.ogg
電気|denki|electricity|noun|ja_vocab_496.ogg
明かり|あかり|light|noun|ja_vocab_497.ogg
ストーブ|すとーぶ|heater|noun|ja_vocab_498.ogg
エアコン|えあこん|air conditioner|noun|ja_vocab_499.ogg
扇風機|せんぷーき|electric fan|noun|ja_vocab_500.ogg
洗濯機|sentakuki|a washing machine|noun|ja_vocab_501.ogg
掃除機|soojiki|vacuum cleaner|noun|ja_vocab_502.ogg
プール|ぷーる|pool|noun|ja_vocab_503.ogg
シャワー|しゃわー|shower|noun|ja_vocab_504.ogg
石鹸|せっけん|soap|noun|ja_vocab_505.ogg
タオル|たおる|towel|noun|ja_vocab_506.ogg
ハンカチ|はんかち|handkerchief|noun|ja_vocab_507.ogg
ティッシュ|てぃっしゅ|tissue|noun|ja_vocab_508.ogg
歯ブラシ|はぶらし|toothbrush|noun|ja_vocab_509.ogg
鏡|かがみ|mirror|noun|ja_vocab_510.ogg
櫛|くし|comb|noun|ja_vocab_511.ogg
道具|どーぐ|tool|noun|ja_vocab_512.ogg
ゴミ|ごみ|trash|noun|ja_vocab_513.ogg
ごみ|ごみ|trash|noun|ja_vocab_514.ogg
物|もの|thing|noun|ja_vocab_515.ogg
品物|shinamono|goods|noun|ja_vocab_516.ogg
お金|okane|money|noun|ja_vocab_517.ogg
金|かね|money|noun|ja_vocab_518.ogg
円|en|Yen (currency)|noun|ja_vocab_519.ogg
お札|おふだ|banknote|noun|ja_vocab_520.ogg
硬貨|こーか|coin|noun|ja_vocab_521.ogg
値段|nedan|price|noun|ja_vocab_522.ogg
安い円|やすいえん|cheap yen|phrase|ja_vocab_523.ogg
エーティーエム|えーてぃーえむ|ATM|noun|ja_vocab_524.ogg
行く|iku|to go|verb|ja_vocab_525.ogg
来る|くる|to come|verb|ja_vocab_526.ogg
帰る|かえる|to return home|verb|ja_vocab_527.ogg
行きます|ikimasu|go|verb|ja_vocab_528.ogg
来ます|きます|to come (polite)|verb|ja_vocab_529.ogg
帰ります|かえります|to return home (polite)|verb|ja_vocab_530.ogg
食べる|taberu|to eat|verb|ja_vocab_531.ogg
飲む|nomu|to drink|verb|ja_vocab_532.ogg
見る|miru|to see|verb|ja_vocab_533.ogg
聞く|きく|to listen|verb|ja_vocab_534.ogg
読む|yomu|to read|verb|ja_vocab_535.ogg
書く|kaku|to write|verb|ja_vocab_536.ogg
話す|hanasu|to speak|verb|ja_vocab_537.ogg
言う|iu|to say|verb|ja_vocab_538.ogg
買う|kau|to buy|verb|ja_vocab_539.ogg
売る|うる|to sell|verb|ja_vocab_540.ogg
作る|つくる|to make|verb|ja_vocab_541.ogg
使う|tsukau|to use|verb|ja_vocab_542.ogg
待つ|まつ|to wait|verb|ja_vocab_543.ogg
入る|はいる|to enter|verb|ja_vocab_544.ogg
出る|でる|to exit|verb|ja_vocab_545.ogg
開ける|あける|to open|verb|ja_vocab_546.ogg
閉める|しめる|to close|verb|ja_vocab_547.ogg
開く|ひらく|to open|verb|ja_vocab_548.ogg
閉まる|しまる|to close|verb|ja_vocab_549.ogg
起きる|おきる|to get up|verb|ja_vocab_550.ogg
寝る|ねる|to sleep|verb|ja_vocab_551.ogg
着る|きる|to wear|verb|ja_vocab_552.ogg
脱ぐ|ぬぐ|to take off|verb|ja_vocab_553.ogg
履く|はく|to put on footwear|verb|ja_vocab_554.ogg
かぶる|かぶる|to put on headwear|verb|ja_vocab_555.ogg
かける|かける|to put on glasses|verb|ja_vocab_556.ogg
洗う|あらう|to wash|verb|ja_vocab_557.ogg
掃除する|そーじする|to clean|verb|ja_vocab_558.ogg
料理する|りょーりする|to cook|verb|ja_vocab_559.ogg
勉強する|べんきょーする|to study|verb|ja_vocab_560.ogg
働く|はたらく|to work|verb|ja_vocab_561.ogg
休む|やすむ|to rest|verb|ja_vocab_562.ogg
遊ぶ|あそぶ|to play|verb|ja_vocab_563.ogg
運動する|うんどーする|to exercise|verb|ja_vocab_564.ogg
散歩する|さんぽする|to take a walk|verb|ja_vocab_565.ogg
買い物する|かいものする|to shop|verb|ja_vocab_566.ogg
旅行する|りょこーする|to travel|verb|ja_vocab_567.ogg
電話する|でんわする|to call|verb|ja_vocab_568.ogg
会う|あう|to meet|verb|ja_vocab_569.ogg
分かる|わかる|to understand|verb|ja_vocab_570.ogg
知る|しる|to know|verb|ja_vocab_571.ogg
教える|おしえる|to teach|verb|ja_vocab_572.ogg
覚える|おぼえる|to memorize|verb|ja_vocab_573.ogg
忘れる|わすれる|to forget|verb|ja_vocab_574.ogg
思い出す|おもいだす|to remember|verb|ja_vocab_575.ogg
考える|かんがえる|to think|verb|ja_vocab_576.ogg
思う|おもう|to think|verb|ja_vocab_577.ogg
見せる|miseru|to show|verb|ja_vocab_578.ogg
貸す|かす|to lend|verb|ja_vocab_579.ogg
借りる|かりる|to borrow|verb|ja_vocab_580.ogg
返す|かえす|to return|verb|ja_vocab_581.ogg
渡す|わたす|to hand over|verb|ja_vocab_582.ogg
受け取る|うけとる|to receive|verb|ja_vocab_583.ogg
もらう|もらう|to receive|verb|ja_vocab_584.ogg
あげる|あげる|to give|verb|ja_vocab_585.ogg
くれる|くれる|to give me|verb|ja_vocab_586.ogg
送る|おくる|to send|verb|ja_vocab_587.ogg
届ける|とどける|to deliver|verb|ja_vocab_588.ogg
持つ|もつ|to hold|verb|ja_vocab_589.ogg
置く|おく|to place|verb|ja_vocab_590.ogg
取る|とる|to take|verb|ja_vocab_591.ogg
拾う|ひろう|to pick up|verb|ja_vocab_592.ogg
捨てる|すてる|to throw away|verb|ja_vocab_593.ogg
探す|さがす|to search|verb|ja_vocab_594.ogg
見つける|みつける|to find|verb|ja_vocab_595.ogg
なくす|なくす|to lose|verb|ja_vocab_596.ogg
落とす|おとす|to drop|verb|ja_vocab_597.ogg
落ちる|おちる|to fall|verb|ja_vocab_598.ogg
立つ|たつ|to stand|verb|ja_vocab_599.ogg
座る|すわる|to sit|verb|ja_vocab_600.ogg
横になる|よこになる|to lie down|verb|ja_vocab_601.ogg
歩く|あるく|to walk|verb|ja_vocab_602.ogg
走る|はしる|to run|verb|ja_vocab_603.ogg
飛ぶ|とぶ|to fly|verb|ja_vocab_604.ogg
泳ぐ|oyogu|to swim|verb|ja_vocab_605.ogg
乗る|のる|to ride|verb|ja_vocab_606.ogg
降りる|おりる|to get off|verb|ja_vocab_607.ogg
止まる|とまる|to stop|verb|ja_vocab_608.ogg
曲がる|まがる|to turn|verb|ja_vocab_609.ogg
渡る|わたる|to cross|verb|ja_vocab_610.ogg
通る|とーる|to pass through|verb|ja_vocab_611.ogg
入れる|いれる|to put in|verb|ja_vocab_612.ogg
出す|だす|to take out|verb|ja_vocab_613.ogg
つける|つける|to turn on|verb|ja_vocab_614.ogg
消す|けす|to turn off|verb|ja_vocab_615.ogg
始める|はじめる|to begin|verb|ja_vocab_616.ogg
始まる|はじまる|to begin|verb|ja_vocab_617.ogg
終わる|おわる|to finish|verb|ja_vocab_618.ogg
終える|おえる|to finish|verb|ja_vocab_619.ogg
続ける|つずける|to continue|verb|ja_vocab_620.ogg
やめる|やめる|to stop|verb|ja_vocab_621.ogg
決める|きめる|to decide|verb|ja_vocab_622.ogg
変える|かえる|to change|verb|ja_vocab_623.ogg
変わる|かわる|to change|verb|ja_vocab_624.ogg
増える|ふえる|to increase|verb|ja_vocab_625.ogg
減る|へる|to decrease|verb|ja_vocab_626.ogg
上がる|あがる|to rise|verb|ja_vocab_627.ogg
下がる|さがる|to fall|verb|ja_vocab_628.ogg
動く|うごく|to move|verb|ja_vocab_629.ogg
動かす|うごかす|to move something|verb|ja_vocab_630.ogg
止める|とめる|to stop something|verb|ja_vocab_631.ogg
急ぐ|いそぐ|to hurry|verb|ja_vocab_632.ogg
間に合う|まにあう|to be in time|verb|ja_vocab_633.ogg
遅れる|おくれる|to be late|verb|ja_vocab_634.ogg
予約する|よやくする|to reserve|verb|ja_vocab_635.ogg
予定する|よてーする|to plan|verb|ja_vocab_636.ogg
用意する|よーいする|to prepare|verb|ja_vocab_637.ogg
準備する|じゅんびする|to prepare|verb|ja_vocab_638.ogg
片付ける|かたずける|to tidy up|verb|ja_vocab_639.ogg
思いつく|おもいつく|to think of|verb|ja_vocab_640.ogg
調べる|しらべる|to investigate|verb|ja_vocab_641.ogg
質問する|しつもんする|to ask a question|verb|ja_vocab_642.ogg
答える|こたえる|to answer|verb|ja_vocab_643.ogg
説明する|せつめーする|to explain|verb|ja_vocab_644.ogg
練習する|れんしゅーする|to practice|verb|ja_vocab_645.ogg
復習する|ふくしゅーする|to review|verb|ja_vocab_646.ogg
予習する|よしゅーする|to prepare for class|verb|ja_vocab_647.ogg
発表する|はっぴょーする|to present|verb|ja_vocab_648.ogg
参加する|さんかする|to participate|verb|ja_vocab_649.ogg
招待する|しょーたいする|to invite|verb|ja_vocab_650.ogg
紹介する|しょーかいする|to introduce|verb|ja_vocab_651.ogg
案内する|あんないする|to guide|verb|ja_vocab_652.ogg
運転する|unten suru|to drive|verb|ja_vocab_653.ogg
利用する|りよーする|to use|verb|ja_vocab_654.ogg
注意する|ちゅーいする|to be careful|verb|ja_vocab_655.ogg
心配する|しんぱいする|to worry|verb|ja_vocab_656.ogg
安心する|あんしんする|to feel relieved|verb|ja_vocab_657.ogg
喜ぶ|よろこぶ|to rejoice|verb|ja_vocab_658.ogg
泣く|なく|to cry|verb|ja_vocab_659.ogg
笑う|わらう|to laugh|verb|ja_vocab_660.ogg
怒る|おこる|to get angry|verb|ja_vocab_661.ogg
疲れる|つかれる|to get tired|verb|ja_vocab_662.ogg
寝坊する|ねぼーする|to oversleep|verb|ja_vocab_663.ogg
風邪を引く|かぜおひく|to catch a cold|verb|ja_vocab_664.ogg
熱がある|ねつがある|to have a fever|phrase|ja_vocab_665.ogg
痛い|いたい|to hurt|adj|ja_vocab_666.ogg
怪我する|けがする|to get injured|verb|ja_vocab_667.ogg
入院する|にゅーいんする|to be hospitalized|verb|ja_vocab_668.ogg
退院する|たいいんする|to leave hospital|verb|ja_vocab_669.ogg
死ぬ|しぬ|to die|verb|ja_vocab_670.ogg
生きる|いきる|to live|verb|ja_vocab_671.ogg
生まれる|うまれる|to be born|verb|ja_vocab_672.ogg
育つ|そだつ|to grow up|verb|ja_vocab_673.ogg
太る|ふとる|to gain weight|verb|ja_vocab_674.ogg
痩せる|やせる|to lose weight|verb|ja_vocab_675.ogg
似合う|にあう|to suit|verb|ja_vocab_676.ogg
似ている|にている|to resemble|phrase|ja_vocab_677.ogg
違う|ちがう|to differ|verb|ja_vocab_678.ogg
間違える|まちがえる|to make a mistake|verb|ja_vocab_679.ogg
直す|なおす|to fix|verb|ja_vocab_680.ogg
治る|なおる|to recover|verb|ja_vocab_681.ogg
汚れる|よごれる|to become dirty|verb|ja_vocab_682.ogg
汚す|よごす|to dirty|verb|ja_vocab_683.ogg
壊れる|こわれる|to break|verb|ja_vocab_684.ogg
壊す|こわす|to break something|verb|ja_vocab_685.ogg
割れる|われる|to break|verb|ja_vocab_686.ogg
割る|わる|to break something|verb|ja_vocab_687.ogg
切る|きる|to cut|verb|ja_vocab_688.ogg
切れる|きれる|to tear|verb|ja_vocab_689.ogg
貼る|はる|to paste|verb|ja_vocab_690.ogg
結ぶ|むすぶ|to tie|verb|ja_vocab_691.ogg
縛る|しばる|to bind|verb|ja_vocab_692.ogg
包む|つつむ|to wrap|verb|ja_vocab_693.ogg
運ぶ|はこぶ|to carry|verb|ja_vocab_694.ogg
押す|おす|to push|verb|ja_vocab_695.ogg
引く|ひく|to pull|verb|ja_vocab_696.ogg
引っ張る|ひっぱる|to pull|verb|ja_vocab_697.ogg
投げる|なげる|to throw|verb|ja_vocab_698.ogg
打つ|うつ|to hit|verb|ja_vocab_699.ogg
触る|さわる|to touch|verb|ja_vocab_700.ogg
感じる|かんじる|to feel|verb|ja_vocab_701.ogg
信じる|しんじる|to believe|verb|ja_vocab_702.ogg
疑う|うたがう|to doubt|verb|ja_vocab_703.ogg
望む|のぞむ|to wish|verb|ja_vocab_704.ogg
欲しい|ほしー|to want|adj|ja_vocab_705.ogg
ほしい|ほしー|to want|adj|ja_vocab_706.ogg
好き|すき|to like|adj|ja_vocab_707.ogg
嫌い|きらい|to dislike|adj|ja_vocab_708.ogg
上手|うわて|to be good at|adj|ja_vocab_709.ogg
下手|へた|to be bad at|adj|ja_vocab_710.ogg
得意|とくい|to be good at|adj|ja_vocab_711.ogg
苦手|にがて|to be poor at|adj|ja_vocab_712.ogg
大丈夫|daijoubu|all right|adj|ja_vocab_713.ogg
大変|たいへん|hard|adj|ja_vocab_714.ogg
元気|げんき|healthy|adj|ja_vocab_715.ogg
静か|しずか|quiet|adj|ja_vocab_716.ogg
賑やか|にぎやか|lively|adj|ja_vocab_717.ogg
有名|ゆーめー|famous|adj|ja_vocab_718.ogg
親切|しんせつ|kind|adj|ja_vocab_719.ogg
便利|べんり|convenient|adj|ja_vocab_720.ogg
不便|ふべん|inconvenient|adj|ja_vocab_721.ogg
安全|あんぜん|safe|adj|ja_vocab_722.ogg
危ない|あぶない|dangerous|adj|ja_vocab_723.ogg
簡単|かんたん|easy|adj|ja_vocab_724.ogg
難しい|むずかしー|difficult|adj|ja_vocab_725.ogg
優しい|やさしー|kind|adj|ja_vocab_726.ogg
厳しい|きびしー|strict|adj|ja_vocab_727.ogg
面白い|おもしろい|interesting|adj|ja_vocab_728.ogg
つまらない|つまらない|boring|adj|ja_vocab_729.ogg
楽しい|たのしー|fun|adj|ja_vocab_730.ogg
嬉しい|うれしー|happy|adj|ja_vocab_731.ogg
悲しい|かなしー|sad|adj|ja_vocab_732.ogg
寂しい|さびしー|lonely|adj|ja_vocab_733.ogg
怖い|こわい|scary|adj|ja_vocab_734.ogg
可愛い|かわいー|cute|adj|ja_vocab_735.ogg
美しい|うつくしー|beautiful|adj|ja_vocab_736.ogg
きれい|きれー|beautiful|adj|ja_vocab_737.ogg
汚い|きたない|dirty|adj|ja_vocab_738.ogg
新しい|atarashii|new|adj|ja_vocab_739.ogg
古い|furui|old|adj|ja_vocab_740.ogg
若い|わかい|young|adj|ja_vocab_741.ogg
いい|いー|good|adj|ja_vocab_742.ogg
良い|よい|good|adj|ja_vocab_743.ogg
悪い|わるい|bad|adj|ja_vocab_744.ogg
高い|takai|tall or expensive|adj|ja_vocab_745.ogg
安い|yasui|cheap|adj|ja_vocab_746.ogg
低い|ひくい|low|adj|ja_vocab_747.ogg
長い|ながい|long|adj|ja_vocab_748.ogg
短い|みじかい|short|adj|ja_vocab_749.ogg
大きい|ookii|big|adj|ja_vocab_750.ogg
小さい|chiisai|small|adj|ja_vocab_751.ogg
太い|ふとい|thick|adj|ja_vocab_752.ogg
細い|ほそい|thin|adj|ja_vocab_753.ogg
重い|おもい|heavy|adj|ja_vocab_754.ogg
軽い|かるい|light|adj|ja_vocab_755.ogg
広い|hiroi|wide|adj|ja_vocab_756.ogg
狭い|semai|narrow|adj|ja_vocab_757.ogg
遠い|Tōi|far|adj|ja_vocab_758.ogg
近い|ちかい|near|adj|ja_vocab_759.ogg
暑い|あつい|hot|adj|ja_vocab_760.ogg
熱い|あつい|hot|adj|ja_vocab_761.ogg
暖かい|あたたかい|warm|adj|ja_vocab_762.ogg
寒い|さむい|cold|adj|ja_vocab_763.ogg
冷たい|つめたい|cold|adj|ja_vocab_764.ogg
涼しい|すずしー|cool|adj|ja_vocab_765.ogg
速い|はやい|fast|adj|ja_vocab_766.ogg
早い|はやい|early|adj|ja_vocab_767.ogg
遅い|おそい|slow or late|adj|ja_vocab_768.ogg
多い|おーい|many|adj|ja_vocab_769.ogg
少ない|すくない|few|adj|ja_vocab_770.ogg
明るい|akarui|bright|adj|ja_vocab_771.ogg
暗い|kurai|dark|adj|ja_vocab_772.ogg
強い|つよい|strong|adj|ja_vocab_773.ogg
弱い|よわい|weak|adj|ja_vocab_774.ogg
白い|しろい|white|adj|ja_vocab_775.ogg
黒い|くろい|black|adj|ja_vocab_776.ogg
赤い|あかい|red|adj|ja_vocab_777.ogg
青い|あおい|blue|adj|ja_vocab_778.ogg
黄色い|きいろい|yellow|adj|ja_vocab_779.ogg
茶色い|ちゃいろい|brown|adj|ja_vocab_780.ogg
緑|みどり|green|noun|ja_vocab_781.ogg
色|いろ|color|noun|ja_vocab_782.ogg
同じ|おなじ|same|adj|ja_vocab_783.ogg
特別|とくべつ|special|adj|ja_vocab_784.ogg
大切|たいせつ|important|adj|ja_vocab_785.ogg
必要|ひつよー|necessary|adj|ja_vocab_786.ogg
十分|じゅーぶん|enough|adj|ja_vocab_787.ogg
全部|ぜんぶ|all|noun|ja_vocab_788.ogg
半分|はんぶん|half|noun|ja_vocab_789.ogg
少し|sukoshi|a little|adv|ja_vocab_790.ogg
ちょっと|chotto|a little|adv|ja_vocab_791.ogg
たくさん|たくさん|many|adv|ja_vocab_792.ogg
大勢|おーぜー|many people|adv|ja_vocab_793.ogg
みんな|みんな|everyone|pron|ja_vocab_794.ogg
みなさん|みなさん|everyone|noun|ja_vocab_795.ogg
だいたい|だいたい|mostly|adv|ja_vocab_796.ogg
とても|とても|very|adv|ja_vocab_797.ogg
すごく|すごく|very|adv|ja_vocab_798.ogg
あまり|amari|not very|adv|ja_vocab_799.ogg
全然|ぜんぜん|not at all|adv|ja_vocab_800.ogg
もっと|もっと|more|adv|ja_vocab_801.ogg
最も|もっとも|most|adv|ja_vocab_802.ogg
早く|はやく|early|adv|ja_vocab_803.ogg
遅く|おそく|late|adv|ja_vocab_804.ogg
遠く|とーく|far away|adv|ja_vocab_805.ogg
ゆっくり|ゆっくり|slowly|adv|ja_vocab_806.ogg
はっきり|はっきり|clearly|adv|ja_vocab_807.ogg
しっかり|しっかり|firmly|adv|ja_vocab_808.ogg
きれいに|きれーに|neatly|adv|ja_vocab_809.ogg
一緒に|いっしょに|together|adv|ja_vocab_810.ogg
別に|べつに|separately|adv|ja_vocab_811.ogg
一人で|ひとりで|alone|adv|ja_vocab_812.ogg
自分で|じぶんで|by oneself|adv|ja_vocab_813.ogg
もう一度|もーいちど|once more|phrase|ja_vocab_814.ogg
初めて|はじめて|for the first time|adv|ja_vocab_815.ogg
はじめて|はじめて|for the first time|adv|ja_vocab_816.ogg
もちろん|もちろん|of course|adv|ja_vocab_817.ogg
たぶん|たぶん|probably|adv|ja_vocab_818.ogg
やはり|やはり|as expected|adv|ja_vocab_819.ogg
突然|とつぜん|suddenly|adv|ja_vocab_820.ogg
急に|きゅーに|suddenly|adv|ja_vocab_821.ogg
だんだん|だんだん|gradually|adv|ja_vocab_822.ogg
そろそろ|そろそろ|soon|adv|ja_vocab_823.ogg
ちょうど|ちょーど|just|adv|ja_vocab_824.ogg
まっすぐ|まっすぐ|straight|adv|ja_vocab_825.ogg
右へ|みぎえ|to the right|phrase|ja_vocab_826.ogg
左へ|ひだりえ|to the left|phrase|ja_vocab_827.ogg
ゆっくりと|ゆっくりと|slowly|phrase|ja_vocab_828.ogg
口|くち|mouth|noun|ja_vocab_829.ogg
国|くに|country|noun|ja_vocab_830.ogg
字|じ|letter or character|noun|ja_vocab_831.ogg
文|ぶん|sentence|noun|ja_vocab_832.ogg
田|た|rice field|noun|ja_vocab_833.ogg
目|め|eye|noun|ja_vocab_834.ogg
耳|じ|ear|noun|ja_vocab_835.ogg
語|ご|language|noun|ja_vocab_836.ogg
足|あし|foot or leg|noun|ja_vocab_837.ogg
    """.trimIndent().lines().map { line ->
        val p = line.split('|')
        ScopeWord(p[0], p[1], p[2], p[3], p[4])
    }

    internal val FIRST_ORDER = mapOf(
        20 to 5, 21 to 2, 22 to 2, 23 to 2, 24 to 2, 25 to 2, 26 to 2, 27 to 2,
    )

    val payloads: List<ReadingUnitPayload> by lazy {
        var lessonId = 9000
        var challengeId = 400_000_000
        var optionId = 800_000_000
        val units = (20..27).toList()
        val byUnit = mutableMapOf<Int, MutableList<ScopeWord>>()
        units.forEach { byUnit[it] = mutableListOf() }
        WORDS.forEachIndexed { i, w -> byUnit.getValue(units[i * units.size / WORDS.size]).add(w) }

        units.map { unitId ->
            val lessons = mutableListOf<LessonEntity>()
            val challenges = mutableListOf<ChallengeEntity>()
            val options = mutableListOf<ChallengeOptionEntity>()
            var order = FIRST_ORDER.getValue(unitId)
            chunkLessons(byUnit.getValue(unitId)).forEach { chunk ->
                val id = lessonId++
                lessons += LessonEntity(
                    id = id,
                    unitId = unitId,
                    title = "Vocabulary: " + chunk.first().lemma + " - " + chunk.last().lemma,
                    orderIndex = order++,
                )
                var localOrder = 0
                chunk.forEach { word ->
                    val intro = challengeId++
                    challenges += ChallengeEntity(
                        id = intro,
                        lessonId = id,
                        type = ChallengeType.INTRO,
                        question = word.gloss,
                        orderIndex = localOrder++,
                    )
                    options += ChallengeOptionEntity(
                        id = optionId++,
                        challengeId = intro,
                        text = word.lemma,
                        romaji = word.reading,
                        correct = true,
                        audioSrc = "asset:///audio/ja/${word.audioFile}",
                    )
                }
                chunk.forEachIndexed { index, word ->
                    val challenge = challengeId++
                    challenges += ChallengeEntity(
                        id = challenge,
                        lessonId = id,
                        type = ChallengeType.SELECT,
                        question = "Which word means '${word.gloss}'?",
                        orderIndex = localOrder++,
                    )
                    val distractors = (1 until chunk.size)
                        .map { (index + it) % chunk.size }
                        .map { chunk[it] }
                        .filter { it.lemma != word.lemma }
                        .distinctBy { it.lemma.lowercase(Locale.ROOT) }
                        .take(2)
                    val choices = mutableListOf(word to true)
                    distractors.forEach { choices += it to false }
                    val ordered = choices.sortedBy { it.first.lemma.lowercase(Locale.ROOT) }.toMutableList()
                    val correctEntry = ordered.removeAt(ordered.indexOfFirst { it.second })
                    ordered.add(index % (ordered.size + 1), correctEntry)
                    ordered.forEach { (choice, correct) ->
                        options += ChallengeOptionEntity(
                            id = optionId++,
                            challengeId = challenge,
                            text = choice.lemma,
                            romaji = choice.reading,
                            correct = correct,
                            audioSrc = "asset:///audio/ja/${choice.audioFile}",
                        )
                    }
                }
            }
            ReadingUnitPayload(unitId, lessons, emptyList(), challenges, options)
        }
    }

    private fun chunkLessons(words: List<ScopeWord>): List<List<ScopeWord>> {
        val lessons = mutableListOf<MutableList<ScopeWord>>()
        var i = 0
        while (i < words.size) {
            val remaining = words.size - i
            val maxSize = if (remaining <= 12) remaining else 8
            val chunk = mutableListOf<ScopeWord>()
            val glosses = mutableSetOf<String>()
            while (i < words.size && chunk.size < maxSize) {
                val word = words[i]
                val key = word.gloss.trim().lowercase(Locale.ROOT)
                if (key in glosses) break
                chunk.add(word)
                glosses.add(key)
                i++
            }
            if (chunk.isEmpty()) { chunk.add(words[i]); i++ }
            lessons.add(chunk)
        }
        var idx = 0
        while (idx < lessons.size) {
            val chunk = lessons[idx]
            if (chunk.size >= 2) { idx++; continue }
            val tiny = chunk.first()
            val tinyKey = tiny.gloss.trim().lowercase(Locale.ROOT)
            var repaired = false
            for (j in lessons.indices) {
                if (j == idx) continue
                val donor = lessons[j]
                if (donor.size < 3) continue
                for (k in donor.indices) {
                    val candidate = donor[k]
                    val candidateKey = candidate.gloss.trim().lowercase(Locale.ROOT)
                    if (candidateKey == tinyKey) continue
                    val donorKeysAfter = donor.mapIndexedNotNull { di, d ->
                        if (di == k) null else d.gloss.trim().lowercase(Locale.ROOT)
                    }.toSet()
                    if (tinyKey in donorKeysAfter) continue
                    donor.removeAt(k)
                    chunk.add(candidate)
                    repaired = true
                    break
                }
                if (repaired) break
            }
            if (!repaired) {
                val other = if (idx + 1 < lessons.size) idx + 1 else idx - 1
                if (other in lessons.indices) {
                    lessons[other].addAll(chunk)
                    lessons.removeAt(idx)
                    if (other < idx) idx--
                    continue
                }
            }
            idx++
        }
        return lessons
    }
}
