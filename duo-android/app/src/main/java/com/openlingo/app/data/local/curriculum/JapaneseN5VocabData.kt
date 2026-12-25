package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.models.ChallengeType
import java.util.Locale

/**
 * Generated Japanese N5 vocabulary (Phase 4): 825 scope lemmas from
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
かれ|かれ|he|pron|ja_vocab_2.ogg
かのじょ|かのじょ|she|pron|ja_vocab_3.ogg
私たち|わたくしたち|we|pron|ja_vocab_4.ogg
人|ひと|person|noun|ja_vocab_5.ogg
男|おとこ|man|noun|ja_vocab_6.ogg
女|おんな|woman|noun|ja_vocab_7.ogg
男の人|おとこのひと|man|noun|ja_vocab_8.ogg
女の人|おんなのひと|woman|noun|ja_vocab_9.ogg
こども|こども|child|noun|ja_vocab_10.ogg
大人|おとな|adult|noun|ja_vocab_11.ogg
ともだち|ともだち|friend|noun|ja_vocab_12.ogg
かぞく|かぞく|family|noun|ja_vocab_13.ogg
父|ちち|father|noun|ja_vocab_14.ogg
母|はは|mother|noun|ja_vocab_15.ogg
りょうしん|りょうしん|parents|noun|ja_vocab_16.ogg
あに|あに|older brother|noun|ja_vocab_17.ogg
あね|あね|older sister|noun|ja_vocab_18.ogg
おとうと|おとうと|younger brother|noun|ja_vocab_19.ogg
いもうと|いもうと|younger sister|noun|ja_vocab_20.ogg
お父さん|おとうさん|father|noun|ja_vocab_21.ogg
お母さん|おかあさん|mother|noun|ja_vocab_22.ogg
おにいさん|おにいさん|older brother|noun|ja_vocab_23.ogg
おねえさん|おねえさん|older sister|noun|ja_vocab_24.ogg
おとうとさん|おとうとさん|younger brother|noun|ja_vocab_25.ogg
いもうとさん|いもうとさん|younger sister|noun|ja_vocab_26.ogg
おじいさん|おじいさん|grandfather|noun|ja_vocab_27.ogg
おばあさん|おばあさん|grandmother|noun|ja_vocab_28.ogg
おじさん|おじさん|uncle|noun|ja_vocab_29.ogg
おばさん|おばさん|aunt|noun|ja_vocab_30.ogg
しゅじん|しゅじん|husband|noun|ja_vocab_31.ogg
おくさん|おくさん|wife|noun|ja_vocab_32.ogg
赤ちゃん|あかちゃん|baby|noun|ja_vocab_33.ogg
先生|せんせい|teacher|noun|ja_vocab_34.ogg
学生|がくせい|student|noun|ja_vocab_35.ogg
りゅうがくせい|りゅうがくせい|international student|noun|ja_vocab_36.ogg
いしゃ|いしゃ|doctor|noun|ja_vocab_37.ogg
かんごし|かんごし|nurse|noun|ja_vocab_38.ogg
かいしゃいん|かいしゃいん|company employee|noun|ja_vocab_39.ogg
ぎんこういん|ぎんこういん|bank employee|noun|ja_vocab_40.ogg
けいさつ|けいさつ|police officer|noun|ja_vocab_41.ogg
てんいん|てんいん|shop assistant|noun|ja_vocab_42.ogg
うんてんしゅ|うんてんしゅ|driver|noun|ja_vocab_43.ogg
りょうりにん|りょうりにん|cook|noun|ja_vocab_44.ogg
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
だれ|だれ|who|pron|ja_vocab_61.ogg
何|nan|what|pron|ja_vocab_62.ogg
いつ|いつ|when|adv|ja_vocab_63.ogg
どこで|どこで|where|phrase|ja_vocab_64.ogg
なぜ|なぜ|why|adv|ja_vocab_65.ogg
どう|どう|how|adv|ja_vocab_66.ogg
どんな|どんな|what kind|det|ja_vocab_67.ogg
いくら|いくら|how much|phrase|ja_vocab_68.ogg
いくつ|いくつ|how many|phrase|ja_vocab_69.ogg
どれくらい|どれくらい|how long|phrase|ja_vocab_70.ogg
はい|Hai|はい — Yes|interj|ja_vocab_71.ogg
いいえ|いいえ|no|interj|ja_vocab_72.ogg
そうです|そうです|that is right|phrase|ja_vocab_73.ogg
ちがいます|ちがいます|that is wrong|phrase|ja_vocab_74.ogg
お願いします|Onegaishimasu|please|phrase|ja_vocab_75.ogg
ありがとうございます|ありがとうございます|thank you|phrase|ja_vocab_76.ogg
ありがとう|Arigatou|ありがとう — Thank you|phrase|ja_vocab_77.ogg
すみません|Sumimasen|Excuse me / Sorry|phrase|ja_vocab_78.ogg
ごめんなさい|ごめんなさい|I am sorry|phrase|ja_vocab_79.ogg
はじめまして|はじめまして|nice to meet you|phrase|ja_vocab_80.ogg
どうぞ|どうぞ|please go ahead|phrase|ja_vocab_81.ogg
いただきます|Itadakimasu|thank you for the meal (before eating)|phrase|ja_vocab_82.ogg
ごちそうさまでした|ごちそうさまでした|thank you for the meal (after eating)|phrase|ja_vocab_83.ogg
おやすみなさい|おやすみなさい|good night|phrase|ja_vocab_84.ogg
さようなら|さようなら|goodbye|phrase|ja_vocab_85.ogg
行ってきます|いってきます|I am leaving|phrase|ja_vocab_86.ogg
ただいま|ただいま|I am home|phrase|ja_vocab_87.ogg
おかえりなさい|おかえりなさい|welcome back|phrase|ja_vocab_88.ogg
名前|なまえ|name|noun|ja_vocab_89.ogg
せい|せい|surname|noun|ja_vocab_90.ogg
年|ねん|year|noun|ja_vocab_91.ogg
とし|とし|years old|noun|ja_vocab_92.ogg
月|tsuki|month|noun|ja_vocab_93.ogg
日|hi|day|noun|ja_vocab_94.ogg
曜日|ようび|day of the week|noun|ja_vocab_95.ogg
今日|きょう|today|noun|ja_vocab_96.ogg
あす|あす|tomorrow|noun|ja_vocab_97.ogg
昨日|kinou|yesterday|noun|ja_vocab_98.ogg
一昨日|いっさくひ|the day before yesterday|noun|ja_vocab_99.ogg
みょうごにち|みょうごにち|the day after tomorrow|noun|ja_vocab_100.ogg
まいにち|まいにち|every day|noun|ja_vocab_101.ogg
まいあさ|まいあさ|every morning|noun|ja_vocab_102.ogg
まいばん|まいばん|every night|noun|ja_vocab_103.ogg
まいしゅう|まいしゅう|every week|noun|ja_vocab_104.ogg
まいつき|まいつき|every month|noun|ja_vocab_105.ogg
まいとし|まいとし|every year|noun|ja_vocab_106.ogg
今|ima|now|noun|ja_vocab_107.ogg
朝|asa|morning|noun|ja_vocab_108.ogg
昼|hiru|noon|noun|ja_vocab_109.ogg
夜|yoru|night|noun|ja_vocab_110.ogg
晩|ばん|evening|noun|ja_vocab_111.ogg
ごぜん|ごぜん|AM|noun|ja_vocab_112.ogg
ごご|ごご|PM|noun|ja_vocab_113.ogg
時間|Jikan|time|noun|ja_vocab_114.ogg
時|とき|o'clock|noun|ja_vocab_115.ogg
分|ぶん|minute|noun|ja_vocab_116.ogg
半|はん|half|noun|ja_vocab_117.ogg
今朝|kesa|this morning|noun|ja_vocab_118.ogg
今晩|こんばん|this evening|noun|ja_vocab_119.ogg
来週|らいしゅう|next week|noun|ja_vocab_120.ogg
先週|せんしゅう|last week|noun|ja_vocab_121.ogg
さらいしゅう|さらいしゅう|week after next|noun|ja_vocab_122.ogg
来月|らいげつ|next month|noun|ja_vocab_123.ogg
先月|せんげつ|last month|noun|ja_vocab_124.ogg
来年|らいねん|next year|noun|ja_vocab_125.ogg
きょねん|きょねん|last year|noun|ja_vocab_126.ogg
一昨年|いっさくねん|year before last|noun|ja_vocab_127.ogg
月曜日|げつようひ|Monday|noun|ja_vocab_128.ogg
火曜日|かようひ|Tuesday|noun|ja_vocab_129.ogg
水曜日|すいようひ|Wednesday|noun|ja_vocab_130.ogg
木曜日|もくようひ|Thursday|noun|ja_vocab_131.ogg
きんようひ|きんようひ|Friday|noun|ja_vocab_132.ogg
どようひ|どようひ|Saturday|noun|ja_vocab_133.ogg
日曜日|にちようひ|Sunday|noun|ja_vocab_134.ogg
しゅうまつ|しゅうまつ|weekend|noun|ja_vocab_135.ogg
たんじょうひ|たんじょうひ|birthday|noun|ja_vocab_136.ogg
休み|やすみ|holiday|noun|ja_vocab_137.ogg
なつやすみ|なつやすみ|summer holiday|noun|ja_vocab_138.ogg
はるやすみ|はるやすみ|spring holiday|noun|ja_vocab_139.ogg
ふゆやすみ|ふゆやすみ|winter holiday|noun|ja_vocab_140.ogg
一|ichi|One (1)|num|ja_vocab_141.ogg
二|ni|Two (2)|num|ja_vocab_142.ogg
三|san|Three (3)|num|ja_vocab_143.ogg
四|よん|four|num|ja_vocab_144.ogg
五|ご|five|num|ja_vocab_145.ogg
六|ろく|six|num|ja_vocab_146.ogg
七|なな|seven|num|ja_vocab_147.ogg
八|はち|eight|num|ja_vocab_148.ogg
九|きゅう|nine|num|ja_vocab_149.ogg
十|じゅう|ten|num|ja_vocab_150.ogg
十一|じゅういち|eleven|num|ja_vocab_151.ogg
十二|じゅうに|twelve|num|ja_vocab_152.ogg
二十|にじゅう|twenty|num|ja_vocab_153.ogg
百|ひゃく|hundred|num|ja_vocab_154.ogg
千|せん|thousand|num|ja_vocab_155.ogg
万|よろず|ten thousand|num|ja_vocab_156.ogg
れい|れい|zero|num|ja_vocab_157.ogg
いちばん|いちばん|number one|num|ja_vocab_158.ogg
にばん|にばん|number two|num|ja_vocab_159.ogg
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
いちまい|いちまい|one flat object|num|ja_vocab_177.ogg
にまい|にまい|two flat objects|num|ja_vocab_178.ogg
一冊|Issatsu|One book (books classifier)|num|ja_vocab_179.ogg
二冊|にさつ|two books|num|ja_vocab_180.ogg
いちだい|いちだい|one machine|num|ja_vocab_181.ogg
にだい|にだい|two machines|num|ja_vocab_182.ogg
いちこ|いちこ|one small object|num|ja_vocab_183.ogg
にこ|にこ|two small objects|num|ja_vocab_184.ogg
いっぱい|いっぱい|one cup|num|ja_vocab_185.ogg
にはい|にはい|two cups|num|ja_vocab_186.ogg
ぴき|ぴき|small animal counter|phrase|ja_vocab_187.ogg
いちぴき|いちぴき|one small animal|num|ja_vocab_188.ogg
にぴき|にぴき|two small animals|num|ja_vocab_189.ogg
かい|かい|times|noun|ja_vocab_190.ogg
いちかい|いちかい|one time|num|ja_vocab_191.ogg
にかい|にかい|two times|num|ja_vocab_192.ogg
時々|tokidoki|sometimes|adv|ja_vocab_193.ogg
朝ごはん|あさごはん|breakfast|noun|ja_vocab_194.ogg
昼ごはん|ひるごはん|lunch|noun|ja_vocab_195.ogg
晩ごはん|ばんごはん|dinner|noun|ja_vocab_196.ogg
今週|こんしゅう|this week|noun|ja_vocab_197.ogg
何日|なんにち|what day|phrase|ja_vocab_198.ogg
何時|なんじ|what time|phrase|ja_vocab_199.ogg
何分|なにぶん|what minute|phrase|ja_vocab_200.ogg
なんさい|なんさい|how old|phrase|ja_vocab_201.ogg
何月|なんがつ|what month|phrase|ja_vocab_202.ogg
何曜日|なんようひ|what day of the week|phrase|ja_vocab_203.ogg
前|まえ|before|noun|ja_vocab_204.ogg
後|あと|after|noun|ja_vocab_205.ogg
先|さき|previous|noun|ja_vocab_206.ogg
つぎ|つぎ|next|noun|ja_vocab_207.ogg
さいきん|さいきん|recently|adv|ja_vocab_208.ogg
すぐ|すぐ|soon|adv|ja_vocab_209.ogg
もう|もう|already|adv|ja_vocab_210.ogg
まだ|まだ|not yet|adv|ja_vocab_211.ogg
あとで|あとで|later|adv|ja_vocab_212.ogg
いま|いま|now|adv|ja_vocab_213.ogg
いつも|いつも|always|adv|ja_vocab_214.ogg
たいてい|たいてい|usually|adv|ja_vocab_215.ogg
たまに|たまに|occasionally|adv|ja_vocab_216.ogg
けっして|けっして|never|adv|ja_vocab_217.ogg
かならず|かならず|certainly|adv|ja_vocab_218.ogg
きっと|きっと|surely|adv|ja_vocab_219.ogg
ごはん|ごはん|rice|noun|ja_vocab_220.ogg
こめ|こめ|rice|noun|ja_vocab_221.ogg
パン|Pan|bread|noun|ja_vocab_222.ogg
にく|にく|meat|noun|ja_vocab_223.ogg
ぎゅうにく|ぎゅうにく|beef|noun|ja_vocab_224.ogg
ぶたにく|ぶたにく|pork|noun|ja_vocab_225.ogg
けいにく|けいにく|chicken|noun|ja_vocab_226.ogg
さかな|さかな|fish|noun|ja_vocab_227.ogg
たまご|たまご|egg|noun|ja_vocab_228.ogg
やさい|やさい|vegetables|noun|ja_vocab_229.ogg
くだもの|くだもの|fruit|noun|ja_vocab_230.ogg
りんご|りんご|apple|noun|ja_vocab_231.ogg
みかん|みかん|mandarin orange|noun|ja_vocab_232.ogg
ぶどう|ぶどう|grape|noun|ja_vocab_233.ogg
バナナ|ばなな|banana|noun|ja_vocab_234.ogg
もも|もも|peach|noun|ja_vocab_235.ogg
いちご|いちご|strawberry|noun|ja_vocab_236.ogg
やさいさらだ|やさいさらだ|vegetable salad|noun|ja_vocab_237.ogg
サラダ|さらだ|salad|noun|ja_vocab_238.ogg
スープ|すーぷ|soup|noun|ja_vocab_239.ogg
みそしる|みそしる|miso soup|noun|ja_vocab_240.ogg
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
さとう|さとう|sugar|noun|ja_vocab_255.ogg
しお|しお|salt|noun|ja_vocab_256.ogg
しょうゆ|しょうゆ|soy sauce|noun|ja_vocab_257.ogg
こしょう|こしょう|pepper|noun|ja_vocab_258.ogg
バター|ばたー|butter|noun|ja_vocab_259.ogg
ぎゅうにゅう|ぎゅうにゅう|milk|noun|ja_vocab_260.ogg
ミルク|みるく|milk|noun|ja_vocab_261.ogg
お茶|Ocha|Green Tea|noun|ja_vocab_262.ogg
こうちゃ|こうちゃ|black tea|noun|ja_vocab_263.ogg
コーヒー|Koohii|Coffee|noun|ja_vocab_264.ogg
コーラ|こーら|cola|noun|ja_vocab_265.ogg
ジュース|じゅーす|juice|noun|ja_vocab_266.ogg
ビール|biiru|beer|noun|ja_vocab_267.ogg
おさけ|おさけ|alcohol|noun|ja_vocab_268.ogg
水|みず|water|noun|ja_vocab_269.ogg
おゆ|おゆ|hot water|noun|ja_vocab_270.ogg
ゆ|ゆ|hot water|noun|ja_vocab_271.ogg
こおり|こおり|ice|noun|ja_vocab_272.ogg
おさら|おさら|plate|noun|ja_vocab_273.ogg
さら|さら|plate|noun|ja_vocab_274.ogg
ちゃわん|ちゃわん|rice bowl|noun|ja_vocab_275.ogg
コップ|こっぷ|glass|noun|ja_vocab_276.ogg
グラス|ぐらす|glass|noun|ja_vocab_277.ogg
はし|はし|chopsticks|noun|ja_vocab_278.ogg
スプーン|すぷーん|spoon|noun|ja_vocab_279.ogg
フォーク|ふぉーく|fork|noun|ja_vocab_280.ogg
ナイフ|ないふ|knife|noun|ja_vocab_281.ogg
しょっき|しょっき|tableware|noun|ja_vocab_283.ogg
なべ|なべ|pot|noun|ja_vocab_284.ogg
フライパン|ふらいぱん|frying pan|noun|ja_vocab_285.ogg
やかん|やかん|kettle|noun|ja_vocab_286.ogg
れいぞうこ|れいぞうこ|refrigerator|noun|ja_vocab_287.ogg
電子レンジ|でんしれんじ|microwave|noun|ja_vocab_288.ogg
だいどころ|だいどころ|kitchen|noun|ja_vocab_289.ogg
キッチン|きっちん|kitchen|noun|ja_vocab_290.ogg
しょくどう|しょくどう|dining hall|noun|ja_vocab_291.ogg
レストラン|Resutoran|Restaurant|noun|ja_vocab_292.ogg
きっさてん|きっさてん|coffee shop|noun|ja_vocab_293.ogg
カフェ|かふぇ|cafe|noun|ja_vocab_294.ogg
店|mise|shop|noun|ja_vocab_295.ogg
お店|おみせ|shop|noun|ja_vocab_296.ogg
ほんや|ほんや|bookstore|noun|ja_vocab_297.ogg
はなや|はなや|flower shop|noun|ja_vocab_298.ogg
さかなや|さかなや|a fish shop|noun|ja_vocab_299.ogg
にくや|にくや|butcher|noun|ja_vocab_300.ogg
やおや|やおや|vegetable shop|noun|ja_vocab_301.ogg
ぱんや|ぱんや|bakery|noun|ja_vocab_302.ogg
くすりや|くすりや|pharmacy|noun|ja_vocab_303.ogg
やっきょく|やっきょく|pharmacy|noun|ja_vocab_304.ogg
スーパー|suupaa|supermarket|noun|ja_vocab_305.ogg
コンビニ|konbini|a convenience store|noun|ja_vocab_306.ogg
デパート|でぱーと|department store|noun|ja_vocab_307.ogg
ぎんこう|ぎんこう|bank|noun|ja_vocab_308.ogg
ゆうびんきょく|ゆうびんきょく|post office|noun|ja_vocab_309.ogg
びょういん|びょういん|hospital|noun|ja_vocab_310.ogg
はいしゃ|はいしゃ|dentist|noun|ja_vocab_311.ogg
学校|がっこう|school|noun|ja_vocab_312.ogg
小学校|しょうがっこう|elementary school|noun|ja_vocab_313.ogg
中学校|ちゅうがっこう|junior high school|noun|ja_vocab_314.ogg
高校|こうこう|high school|noun|ja_vocab_315.ogg
大学|だいがく|university|noun|ja_vocab_316.ogg
きょうしつ|きょうしつ|classroom|noun|ja_vocab_317.ogg
としょかん|としょかん|library|noun|ja_vocab_318.ogg
こうえん|こうえん|park|noun|ja_vocab_319.ogg
どうぶつえん|どうぶつえん|zoo|noun|ja_vocab_320.ogg
ゆうえんち|ゆうえんち|amusement park|noun|ja_vocab_321.ogg
はくぶつかん|はくぶつかん|museum|noun|ja_vocab_322.ogg
びじゅつかん|びじゅつかん|art museum|noun|ja_vocab_323.ogg
えいがかん|えいがかん|cinema|noun|ja_vocab_324.ogg
げきじょう|げきじょう|theatre|noun|ja_vocab_325.ogg
かいじょう|かいじょう|venue|noun|ja_vocab_326.ogg
ホテル|Hoteru|Hotel|noun|ja_vocab_327.ogg
りょかん|りょかん|Japanese inn|noun|ja_vocab_328.ogg
いえ|いえ|house|noun|ja_vocab_329.ogg
うち|うち|home|noun|ja_vocab_330.ogg
へや|へや|room|noun|ja_vocab_331.ogg
おふろ|おふろ|bath|noun|ja_vocab_332.ogg
ふろ|ふろ|bath|noun|ja_vocab_333.ogg
トイレ|といれ|toilet|noun|ja_vocab_334.ogg
おてあらい|おてあらい|toilet|noun|ja_vocab_335.ogg
せんめんしょ|せんめんしょ|washroom|noun|ja_vocab_336.ogg
げんかん|げんかん|entrance|noun|ja_vocab_337.ogg
まど|まど|window|noun|ja_vocab_338.ogg
ドア|doa|door|noun|ja_vocab_339.ogg
と|と|door|noun|ja_vocab_340.ogg
かべ|かべ|wall|noun|ja_vocab_341.ogg
ゆか|ゆか|floor|noun|ja_vocab_342.ogg
てんじょう|てんじょう|ceiling|noun|ja_vocab_343.ogg
やね|やね|roof|noun|ja_vocab_344.ogg
にわ|にわ|garden|noun|ja_vocab_345.ogg
ちゅうしゃじょう|ちゅうしゃじょう|parking lot|noun|ja_vocab_346.ogg
かいだん|かいだん|stairs|noun|ja_vocab_347.ogg
エレベーター|えれべーたー|elevator|noun|ja_vocab_348.ogg
エスカレーター|えすかれーたー|escalator|noun|ja_vocab_349.ogg
アパート|あぱーと|apartment|noun|ja_vocab_350.ogg
マンション|まんしょん|apartment building|noun|ja_vocab_351.ogg
ビル|びる|building|noun|ja_vocab_352.ogg
たてもの|たてもの|A building|noun|ja_vocab_353.ogg
駅|Eki|Station|noun|ja_vocab_354.ogg
空港|Kuukou|airport|noun|ja_vocab_355.ogg
港|みなと|port|noun|ja_vocab_356.ogg
しじょう|しじょう|market|noun|ja_vocab_357.ogg
道|みち|road|noun|ja_vocab_358.ogg
とおり|とおり|street|noun|ja_vocab_359.ogg
こうさてん|こうさてん|Crossroads|noun|ja_vocab_360.ogg
かど|かど|A corner|noun|ja_vocab_361.ogg
しんごう|しんごう|A signal|noun|ja_vocab_363.ogg
車|くるま|car|noun|ja_vocab_364.ogg
じどうしゃ|じどうしゃ|car|noun|ja_vocab_365.ogg
電車|でんしゃ|train|noun|ja_vocab_366.ogg
ちかてつ|ちかてつ|subway|noun|ja_vocab_367.ogg
しんかんせん|しんかんせん|bullet train|noun|ja_vocab_368.ogg
バス|ばす|bus|noun|ja_vocab_369.ogg
タクシー|Takushii|Taxi|noun|ja_vocab_370.ogg
じてんしゃ|じてんしゃ|bicycle|noun|ja_vocab_371.ogg
バイク|ばいく|motorcycle|noun|ja_vocab_372.ogg
ふね|ふね|ship|noun|ja_vocab_373.ogg
ひこうき|ひこうき|airplane|noun|ja_vocab_374.ogg
のりもの|のりもの|vehicle|noun|ja_vocab_375.ogg
きっぷ|きっぷ|ticket|noun|ja_vocab_376.ogg
ていきけん|ていきけん|a season ticket|noun|ja_vocab_377.ogg
ちず|ちず|map|noun|ja_vocab_378.ogg
にもつ|にもつ|baggage|noun|ja_vocab_379.ogg
かばん|kaban|bag|noun|ja_vocab_380.ogg
スーツケース|すーつけーす|suitcase|noun|ja_vocab_382.ogg
りょこう|りょこう|trip|noun|ja_vocab_383.ogg
かんこう|かんこう|sightseeing|noun|ja_vocab_384.ogg
みちじゅん|みちじゅん|route|noun|ja_vocab_385.ogg
右|みぎ|right|noun|ja_vocab_386.ogg
左|ひだり|left|noun|ja_vocab_387.ogg
後ろ|うしろ|back|noun|ja_vocab_388.ogg
上|うえ|top|noun|ja_vocab_389.ogg
下|か|below|noun|ja_vocab_390.ogg
中|なか|inside|noun|ja_vocab_391.ogg
外|そと|outside|noun|ja_vocab_392.ogg
となり|となり|next to|noun|ja_vocab_393.ogg
ちかく|ちかく|nearby|noun|ja_vocab_394.ogg
むこう|むこう|beyond|noun|ja_vocab_395.ogg
東|ひがし|east|noun|ja_vocab_396.ogg
西|にし|west|noun|ja_vocab_397.ogg
南|みなみ|south|noun|ja_vocab_398.ogg
北|きた|north|noun|ja_vocab_399.ogg
山|Yama|mountain|noun|ja_vocab_400.ogg
川|kawa|river|noun|ja_vocab_401.ogg
海|うみ|sea|noun|ja_vocab_402.ogg
みずうみ|みずうみ|lake|noun|ja_vocab_403.ogg
いけ|いけ|pond|noun|ja_vocab_404.ogg
もり|もり|forest|noun|ja_vocab_405.ogg
はやし|はやし|woods|noun|ja_vocab_406.ogg
木|き|tree|noun|ja_vocab_407.ogg
花|はな|flower|noun|ja_vocab_408.ogg
くさ|くさ|grass|noun|ja_vocab_409.ogg
空|そら|sky|noun|ja_vocab_410.ogg
天気|tenki|weather|noun|ja_vocab_411.ogg
雨|Ame|rain|noun|ja_vocab_412.ogg
雪|yuki|snow|noun|ja_vocab_413.ogg
風|kaze|wind|noun|ja_vocab_414.ogg
くも|くも|cloud|noun|ja_vocab_415.ogg
晴れ|hare|clear weather|noun|ja_vocab_416.ogg
くもり|くもり|cloudy weather|noun|ja_vocab_417.ogg
たいふう|たいふう|typhoon|noun|ja_vocab_418.ogg
はる|はる|spring|noun|ja_vocab_419.ogg
なつ|なつ|summer|noun|ja_vocab_420.ogg
あき|あき|autumn|noun|ja_vocab_421.ogg
ふゆ|ふゆ|winter|noun|ja_vocab_422.ogg
きせつ|きせつ|season|noun|ja_vocab_423.ogg
たいよう|たいよう|sun|noun|ja_vocab_424.ogg
ほし|ほし|star|noun|ja_vocab_425.ogg
いぬ|いぬ|dog|noun|ja_vocab_426.ogg
ねこ|ねこ|cat|noun|ja_vocab_427.ogg
とり|とり|bird|noun|ja_vocab_428.ogg
うま|うま|horse|noun|ja_vocab_429.ogg
うし|うし|cow|noun|ja_vocab_430.ogg
ぶた|ぶた|pig|noun|ja_vocab_431.ogg
ひつじ|ひつじ|sheep|noun|ja_vocab_432.ogg
ぞう|ぞう|elephant|noun|ja_vocab_433.ogg
くま|くま|bear|noun|ja_vocab_434.ogg
うさぎ|うさぎ|rabbit|noun|ja_vocab_435.ogg
むし|むし|insect|noun|ja_vocab_436.ogg
どうぶつ|どうぶつ|animal|noun|ja_vocab_437.ogg
ペット|ぺっと|pet|noun|ja_vocab_438.ogg
ふく|ふく|clothes|noun|ja_vocab_439.ogg
きもの|きもの|kimono|noun|ja_vocab_440.ogg
ようふく|ようふく|Western clothes|noun|ja_vocab_441.ogg
シャツ|しゃつ|shirt|noun|ja_vocab_442.ogg
Tシャツ|てぃーしゃつ|T-shirt|noun|ja_vocab_443.ogg
ワイシャツ|わいしゃつ|white shirt|noun|ja_vocab_444.ogg
うわぎ|うわぎ|jacket|noun|ja_vocab_445.ogg
コート|こーと|coat|noun|ja_vocab_446.ogg
セーター|せーたー|sweater|noun|ja_vocab_447.ogg
ズボン|ずぼん|trousers|noun|ja_vocab_448.ogg
スカート|すかーと|skirt|noun|ja_vocab_449.ogg
ワンピース|わんぴーす|one-piece dress|noun|ja_vocab_450.ogg
ぼうし|ぼうし|hat|noun|ja_vocab_451.ogg
くつ|くつ|shoes|noun|ja_vocab_452.ogg
くつした|くつした|socks|noun|ja_vocab_454.ogg
ネクタイ|ねくたい|necktie|noun|ja_vocab_455.ogg
てぶくろ|てぶくろ|gloves|noun|ja_vocab_456.ogg
めがね|めがね|glasses|noun|ja_vocab_457.ogg
さいふ|さいふ|wallet|noun|ja_vocab_458.ogg
とけい|とけい|watch|noun|ja_vocab_459.ogg
かさ|かさ|umbrella|noun|ja_vocab_460.ogg
かぎ|かぎ|key|noun|ja_vocab_461.ogg
はこ|はこ|box|noun|ja_vocab_463.ogg
かみ|かみ|paper|noun|ja_vocab_464.ogg
ノート|のーと|notebook|noun|ja_vocab_465.ogg
てちょう|てちょう|notebook|noun|ja_vocab_466.ogg
えんぴつ|えんぴつ|pencil|noun|ja_vocab_467.ogg
ペン|ぺん|pen|noun|ja_vocab_469.ogg
ボールペン|ぼーるぺん|ballpoint pen|noun|ja_vocab_470.ogg
まんねんひつ|まんねんひつ|fountain pen|noun|ja_vocab_471.ogg
けしごむ|けしごむ|eraser|noun|ja_vocab_472.ogg
じょうぎ|じょうぎ|ruler|noun|ja_vocab_473.ogg
本|hon|book|noun|ja_vocab_474.ogg
じしょ|じしょ|dictionary|noun|ja_vocab_475.ogg
ざっし|ざっし|magazine|noun|ja_vocab_476.ogg
新聞|しんぶん|newspaper|noun|ja_vocab_477.ogg
てがみ|てがみ|letter|noun|ja_vocab_478.ogg
はがき|はがき|postcard|noun|ja_vocab_479.ogg
ふうとう|ふうとう|envelope|noun|ja_vocab_480.ogg
きって|きって|stamp|noun|ja_vocab_481.ogg
しゃしん|しゃしん|photograph|noun|ja_vocab_482.ogg
え|え|picture|noun|ja_vocab_483.ogg
えほん|えほん|picture book|noun|ja_vocab_484.ogg
シーディー|しーでぃー|CD|noun|ja_vocab_485.ogg
テープ|てーぷ|tape|noun|ja_vocab_486.ogg
ビデオ|びでお|video|noun|ja_vocab_487.ogg
ラジオ|らじお|radio|noun|ja_vocab_488.ogg
テレビ|Terebi|Television|noun|ja_vocab_489.ogg
カメラ|Kamera|Camera|noun|ja_vocab_490.ogg
電話|でんわ|telephone|noun|ja_vocab_491.ogg
けいたいでんわ|けいたいでんわ|mobile phone|noun|ja_vocab_492.ogg
パソコン|ぱそこん|personal computer|noun|ja_vocab_493.ogg
コンピューター|こんぴゅーたー|computer|noun|ja_vocab_494.ogg
でんとう|でんとう|electric light|noun|ja_vocab_495.ogg
電気|denki|electricity|noun|ja_vocab_496.ogg
あかり|あかり|light|noun|ja_vocab_497.ogg
ストーブ|すとーぶ|heater|noun|ja_vocab_498.ogg
エアコン|えあこん|air conditioner|noun|ja_vocab_499.ogg
せんぷうき|せんぷうき|electric fan|noun|ja_vocab_500.ogg
せんたくき|せんたくき|a washing machine|noun|ja_vocab_501.ogg
そうじき|そうじき|vacuum cleaner|noun|ja_vocab_502.ogg
プール|ぷーる|pool|noun|ja_vocab_503.ogg
シャワー|しゃわー|shower|noun|ja_vocab_504.ogg
せっけん|せっけん|soap|noun|ja_vocab_505.ogg
タオル|たおる|towel|noun|ja_vocab_506.ogg
ハンカチ|はんかち|handkerchief|noun|ja_vocab_507.ogg
ティッシュ|てぃっしゅ|tissue|noun|ja_vocab_508.ogg
はぶらし|はぶらし|toothbrush|noun|ja_vocab_509.ogg
かがみ|かがみ|mirror|noun|ja_vocab_510.ogg
くし|くし|comb|noun|ja_vocab_511.ogg
どうぐ|どうぐ|tool|noun|ja_vocab_512.ogg
ゴミ|ごみ|trash|noun|ja_vocab_513.ogg
ごみ|ごみ|trash|noun|ja_vocab_514.ogg
もの|もの|thing|noun|ja_vocab_515.ogg
しなもの|しなもの|goods|noun|ja_vocab_516.ogg
おかね|おかね|money|noun|ja_vocab_517.ogg
かね|かね|money|noun|ja_vocab_518.ogg
円|en|Yen (currency)|noun|ja_vocab_519.ogg
おふだ|おふだ|banknote|noun|ja_vocab_520.ogg
こうか|こうか|coin|noun|ja_vocab_521.ogg
ねだん|ねだん|price|noun|ja_vocab_522.ogg
安い円|やすいえん|cheap yen|phrase|ja_vocab_523.ogg
エーティーエム|えーてぃーえむ|ATM|noun|ja_vocab_524.ogg
行く|iku|to go|verb|ja_vocab_525.ogg
来る|くる|to come|verb|ja_vocab_526.ogg
かえる|かえる|to return home|verb|ja_vocab_527.ogg
行きます|ikimasu|go|verb|ja_vocab_528.ogg
来ます|きます|to come (polite)|verb|ja_vocab_529.ogg
かえります|かえります|to return home (polite)|verb|ja_vocab_530.ogg
食べる|taberu|to eat|verb|ja_vocab_531.ogg
飲む|nomu|to drink|verb|ja_vocab_532.ogg
見る|miru|to see|verb|ja_vocab_533.ogg
聞く|きく|to listen|verb|ja_vocab_534.ogg
読む|yomu|to read|verb|ja_vocab_535.ogg
書く|kaku|to write|verb|ja_vocab_536.ogg
話す|hanasu|to speak|verb|ja_vocab_537.ogg
言う|iu|to say|verb|ja_vocab_538.ogg
買う|kau|to buy|verb|ja_vocab_539.ogg
うる|うる|to sell|verb|ja_vocab_540.ogg
つくる|つくる|to make|verb|ja_vocab_541.ogg
つかう|つかう|to use|verb|ja_vocab_542.ogg
待つ|まつ|to wait|verb|ja_vocab_543.ogg
入る|はいる|to enter|verb|ja_vocab_544.ogg
出る|でる|to exit|verb|ja_vocab_545.ogg
あける|あける|to open|verb|ja_vocab_546.ogg
しめる|しめる|to close|verb|ja_vocab_547.ogg
ひらく|ひらく|to open|verb|ja_vocab_548.ogg
しまる|しまる|to close|verb|ja_vocab_549.ogg
おきる|おきる|to get up|verb|ja_vocab_550.ogg
ねる|ねる|to sleep|verb|ja_vocab_551.ogg
きる|きる|to wear|verb|ja_vocab_552.ogg
ぬぐ|ぬぐ|to take off|verb|ja_vocab_553.ogg
はく|はく|to put on footwear|verb|ja_vocab_554.ogg
かぶる|かぶる|to put on headwear|verb|ja_vocab_555.ogg
かける|かける|to put on glasses|verb|ja_vocab_556.ogg
あらう|あらう|to wash|verb|ja_vocab_557.ogg
そうじする|そうじする|to clean|verb|ja_vocab_558.ogg
りょうりする|りょうりする|to cook|verb|ja_vocab_559.ogg
べんきょうする|べんきょうする|to study|verb|ja_vocab_560.ogg
はたらく|はたらく|to work|verb|ja_vocab_561.ogg
休む|やすむ|to rest|verb|ja_vocab_562.ogg
あそぶ|あそぶ|to play|verb|ja_vocab_563.ogg
うんどうする|うんどうする|to exercise|verb|ja_vocab_564.ogg
さんぽする|さんぽする|to take a walk|verb|ja_vocab_565.ogg
かいものする|かいものする|to shop|verb|ja_vocab_566.ogg
りょこうする|りょこうする|to travel|verb|ja_vocab_567.ogg
電話する|でんわする|to call|verb|ja_vocab_568.ogg
あう|あう|to meet|verb|ja_vocab_569.ogg
分かる|わかる|to understand|verb|ja_vocab_570.ogg
しる|しる|to know|verb|ja_vocab_571.ogg
おしえる|おしえる|to teach|verb|ja_vocab_572.ogg
おぼえる|おぼえる|to memorize|verb|ja_vocab_573.ogg
わすれる|わすれる|to forget|verb|ja_vocab_574.ogg
おもいだす|おもいだす|to remember|verb|ja_vocab_575.ogg
かんがえる|かんがえる|to think|verb|ja_vocab_576.ogg
おもう|おもう|to think|verb|ja_vocab_577.ogg
見せる|miseru|to show|verb|ja_vocab_578.ogg
かす|かす|to lend|verb|ja_vocab_579.ogg
かりる|かりる|to borrow|verb|ja_vocab_580.ogg
かえす|かえす|to return|verb|ja_vocab_581.ogg
わたす|わたす|to hand over|verb|ja_vocab_582.ogg
うけとる|うけとる|to receive|verb|ja_vocab_583.ogg
もらう|もらう|to receive|verb|ja_vocab_584.ogg
あげる|あげる|to give|verb|ja_vocab_585.ogg
くれる|くれる|to give me|verb|ja_vocab_586.ogg
おくる|おくる|to send|verb|ja_vocab_587.ogg
とどける|とどける|to deliver|verb|ja_vocab_588.ogg
もつ|もつ|to hold|verb|ja_vocab_589.ogg
おく|おく|to place|verb|ja_vocab_590.ogg
とる|とる|to take|verb|ja_vocab_591.ogg
ひろう|ひろう|to pick up|verb|ja_vocab_592.ogg
すてる|すてる|to throw away|verb|ja_vocab_593.ogg
さがす|さがす|to search|verb|ja_vocab_594.ogg
見つける|みつける|to find|verb|ja_vocab_595.ogg
なくす|なくす|to lose|verb|ja_vocab_596.ogg
おとす|おとす|to drop|verb|ja_vocab_597.ogg
おちる|おちる|to fall|verb|ja_vocab_598.ogg
立つ|たつ|to stand|verb|ja_vocab_599.ogg
すわる|すわる|to sit|verb|ja_vocab_600.ogg
よこになる|よこになる|to lie down|verb|ja_vocab_601.ogg
あるく|あるく|to walk|verb|ja_vocab_602.ogg
はしる|はしる|to run|verb|ja_vocab_603.ogg
とぶ|とぶ|to fly|verb|ja_vocab_604.ogg
およぐ|およぐ|to swim|verb|ja_vocab_605.ogg
のる|のる|to ride|verb|ja_vocab_606.ogg
おりる|おりる|to get off|verb|ja_vocab_607.ogg
とまる|とまる|to stop|verb|ja_vocab_608.ogg
まがる|まがる|to turn|verb|ja_vocab_609.ogg
わたる|わたる|to cross|verb|ja_vocab_610.ogg
とおる|とおる|to pass through|verb|ja_vocab_611.ogg
入れる|いれる|to put in|verb|ja_vocab_612.ogg
出す|だす|to take out|verb|ja_vocab_613.ogg
つける|つける|to turn on|verb|ja_vocab_614.ogg
けす|けす|to turn off|verb|ja_vocab_615.ogg
はじめる|はじめる|to begin|verb|ja_vocab_616.ogg
はじまる|はじまる|to begin|verb|ja_vocab_617.ogg
おわる|おわる|to finish|verb|ja_vocab_618.ogg
おえる|おえる|to finish|verb|ja_vocab_619.ogg
つづける|つづける|to continue|verb|ja_vocab_620.ogg
やめる|やめる|to stop|verb|ja_vocab_621.ogg
きめる|きめる|to decide|verb|ja_vocab_622.ogg
かわる|かわる|to change|verb|ja_vocab_624.ogg
ふえる|ふえる|to increase|verb|ja_vocab_625.ogg
へる|へる|to decrease|verb|ja_vocab_626.ogg
上がる|あがる|to rise|verb|ja_vocab_627.ogg
下がる|さがる|to fall|verb|ja_vocab_628.ogg
うごく|うごく|to move|verb|ja_vocab_629.ogg
うごかす|うごかす|to move something|verb|ja_vocab_630.ogg
とめる|とめる|to stop something|verb|ja_vocab_631.ogg
いそぐ|いそぐ|to hurry|verb|ja_vocab_632.ogg
まにあう|まにあう|to be in time|verb|ja_vocab_633.ogg
おくれる|おくれる|to be late|verb|ja_vocab_634.ogg
よやくする|よやくする|to reserve|verb|ja_vocab_635.ogg
よていする|よていする|to plan|verb|ja_vocab_636.ogg
よういする|よういする|to prepare|verb|ja_vocab_637.ogg
じゅんびする|じゅんびする|to prepare|verb|ja_vocab_638.ogg
かたづける|かたづける|to tidy up|verb|ja_vocab_639.ogg
おもいつく|おもいつく|to think of|verb|ja_vocab_640.ogg
しらべる|しらべる|to investigate|verb|ja_vocab_641.ogg
しつもんする|しつもんする|to ask a question|verb|ja_vocab_642.ogg
こたえる|こたえる|to answer|verb|ja_vocab_643.ogg
せつめいする|せつめいする|to explain|verb|ja_vocab_644.ogg
れんしゅうする|れんしゅうする|to practice|verb|ja_vocab_645.ogg
ふくしゅうする|ふくしゅうする|to review|verb|ja_vocab_646.ogg
よしゅうする|よしゅうする|to prepare for class|verb|ja_vocab_647.ogg
はっぴょうする|はっぴょうする|to present|verb|ja_vocab_648.ogg
さんかする|さんかする|to participate|verb|ja_vocab_649.ogg
しょうたいする|しょうたいする|to invite|verb|ja_vocab_650.ogg
しょうかいする|しょうかいする|to introduce|verb|ja_vocab_651.ogg
あんないする|あんないする|to guide|verb|ja_vocab_652.ogg
うんてんする|うんてんする|to drive|verb|ja_vocab_653.ogg
りようする|りようする|to use|verb|ja_vocab_654.ogg
ちゅういする|ちゅういする|to be careful|verb|ja_vocab_655.ogg
しんぱいする|しんぱいする|to worry|verb|ja_vocab_656.ogg
あんしんする|あんしんする|to feel relieved|verb|ja_vocab_657.ogg
よろこぶ|よろこぶ|to rejoice|verb|ja_vocab_658.ogg
なく|なく|to cry|verb|ja_vocab_659.ogg
わらう|わらう|to laugh|verb|ja_vocab_660.ogg
おこる|おこる|to get angry|verb|ja_vocab_661.ogg
つかれる|つかれる|to get tired|verb|ja_vocab_662.ogg
ねぼうする|ねぼうする|to oversleep|verb|ja_vocab_663.ogg
かぜおひく|かぜおひく|to catch a cold|verb|ja_vocab_664.ogg
ねつがある|ねつがある|to have a fever|phrase|ja_vocab_665.ogg
いたい|いたい|to hurt|adj|ja_vocab_666.ogg
けがする|けがする|to get injured|verb|ja_vocab_667.ogg
にゅういんする|にゅういんする|to be hospitalized|verb|ja_vocab_668.ogg
たいいんする|たいいんする|to leave hospital|verb|ja_vocab_669.ogg
しぬ|しぬ|to die|verb|ja_vocab_670.ogg
生きる|いきる|to live|verb|ja_vocab_671.ogg
生まれる|うまれる|to be born|verb|ja_vocab_672.ogg
そだつ|そだつ|to grow up|verb|ja_vocab_673.ogg
ふとる|ふとる|to gain weight|verb|ja_vocab_674.ogg
やせる|やせる|to lose weight|verb|ja_vocab_675.ogg
にあう|にあう|to suit|verb|ja_vocab_676.ogg
にている|にている|to resemble|phrase|ja_vocab_677.ogg
ちがう|ちがう|to differ|verb|ja_vocab_678.ogg
まちがえる|まちがえる|to make a mistake|verb|ja_vocab_679.ogg
なおす|なおす|to fix|verb|ja_vocab_680.ogg
なおる|なおる|to recover|verb|ja_vocab_681.ogg
よごれる|よごれる|to become dirty|verb|ja_vocab_682.ogg
よごす|よごす|to dirty|verb|ja_vocab_683.ogg
こわれる|こわれる|to break|verb|ja_vocab_684.ogg
こわす|こわす|to break something|verb|ja_vocab_685.ogg
われる|われる|to break|verb|ja_vocab_686.ogg
わる|わる|to break something|verb|ja_vocab_687.ogg
きれる|きれる|to tear|verb|ja_vocab_689.ogg
むすぶ|むすぶ|to tie|verb|ja_vocab_691.ogg
しばる|しばる|to bind|verb|ja_vocab_692.ogg
つつむ|つつむ|to wrap|verb|ja_vocab_693.ogg
はこぶ|はこぶ|to carry|verb|ja_vocab_694.ogg
おす|おす|to push|verb|ja_vocab_695.ogg
ひく|ひく|to pull|verb|ja_vocab_696.ogg
ひっぱる|ひっぱる|to pull|verb|ja_vocab_697.ogg
なげる|なげる|to throw|verb|ja_vocab_698.ogg
うつ|うつ|to hit|verb|ja_vocab_699.ogg
さわる|さわる|to touch|verb|ja_vocab_700.ogg
かんじる|かんじる|to feel|verb|ja_vocab_701.ogg
しんじる|しんじる|to believe|verb|ja_vocab_702.ogg
うたがう|うたがう|to doubt|verb|ja_vocab_703.ogg
のぞむ|のぞむ|to wish|verb|ja_vocab_704.ogg
ほしい|ほしい|to want|adj|ja_vocab_706.ogg
すき|すき|to like|adj|ja_vocab_707.ogg
きらい|きらい|to dislike|adj|ja_vocab_708.ogg
上手|うわて|to be good at|adj|ja_vocab_709.ogg
下手|へた|to be bad at|adj|ja_vocab_710.ogg
とくい|とくい|to be good at|adj|ja_vocab_711.ogg
にがて|にがて|to be poor at|adj|ja_vocab_712.ogg
大丈夫|daijoubu|all right|adj|ja_vocab_713.ogg
たいへん|たいへん|hard|adj|ja_vocab_714.ogg
げんき|げんき|healthy|adj|ja_vocab_715.ogg
しずか|しずか|quiet|adj|ja_vocab_716.ogg
にぎやか|にぎやか|lively|adj|ja_vocab_717.ogg
ゆうめい|ゆうめい|famous|adj|ja_vocab_718.ogg
しんせつ|しんせつ|kind|adj|ja_vocab_719.ogg
べんり|べんり|convenient|adj|ja_vocab_720.ogg
ふべん|ふべん|inconvenient|adj|ja_vocab_721.ogg
あんぜん|あんぜん|safe|adj|ja_vocab_722.ogg
あぶない|あぶない|dangerous|adj|ja_vocab_723.ogg
かんたん|かんたん|easy|adj|ja_vocab_724.ogg
むずかしい|むずかしい|difficult|adj|ja_vocab_725.ogg
やさしい|やさしい|kind|adj|ja_vocab_726.ogg
きびしい|きびしい|strict|adj|ja_vocab_727.ogg
おもしろい|おもしろい|interesting|adj|ja_vocab_728.ogg
つまらない|つまらない|boring|adj|ja_vocab_729.ogg
たのしい|たのしい|fun|adj|ja_vocab_730.ogg
うれしい|うれしい|happy|adj|ja_vocab_731.ogg
かなしい|かなしい|sad|adj|ja_vocab_732.ogg
さびしい|さびしい|lonely|adj|ja_vocab_733.ogg
こわい|こわい|scary|adj|ja_vocab_734.ogg
かわいい|かわいい|cute|adj|ja_vocab_735.ogg
うつくしい|うつくしい|beautiful|adj|ja_vocab_736.ogg
きれい|きれい|beautiful|adj|ja_vocab_737.ogg
きたない|きたない|dirty|adj|ja_vocab_738.ogg
新しい|atarashii|new|adj|ja_vocab_739.ogg
古い|furui|old|adj|ja_vocab_740.ogg
わかい|わかい|young|adj|ja_vocab_741.ogg
いい|いい|good|adj|ja_vocab_742.ogg
よい|よい|good|adj|ja_vocab_743.ogg
わるい|わるい|bad|adj|ja_vocab_744.ogg
高い|takai|tall or expensive|adj|ja_vocab_745.ogg
安い|yasui|cheap|adj|ja_vocab_746.ogg
ひくい|ひくい|low|adj|ja_vocab_747.ogg
長い|ながい|long|adj|ja_vocab_748.ogg
短い|みじかい|short|adj|ja_vocab_749.ogg
大きい|ookii|big|adj|ja_vocab_750.ogg
小さい|chiisai|small|adj|ja_vocab_751.ogg
ふとい|ふとい|thick|adj|ja_vocab_752.ogg
ほそい|ほそい|thin|adj|ja_vocab_753.ogg
おもい|おもい|heavy|adj|ja_vocab_754.ogg
かるい|かるい|light|adj|ja_vocab_755.ogg
ひろい|ひろい|wide|adj|ja_vocab_756.ogg
せまい|せまい|narrow|adj|ja_vocab_757.ogg
遠い|Tōi|far|adj|ja_vocab_758.ogg
ちかい|ちかい|near|adj|ja_vocab_759.ogg
あつい|あつい|hot|adj|ja_vocab_760.ogg
あたたかい|あたたかい|warm|adj|ja_vocab_762.ogg
さむい|さむい|cold|adj|ja_vocab_763.ogg
つめたい|つめたい|cold|adj|ja_vocab_764.ogg
すずしい|すずしい|cool|adj|ja_vocab_765.ogg
はやい|はやい|fast|adj|ja_vocab_766.ogg
早い|はやい|early|adj|ja_vocab_767.ogg
おそい|おそい|slow or late|adj|ja_vocab_768.ogg
多い|おおい|many|adj|ja_vocab_769.ogg
少ない|すくない|few|adj|ja_vocab_770.ogg
あかるい|あかるい|bright|adj|ja_vocab_771.ogg
くらい|くらい|dark|adj|ja_vocab_772.ogg
つよい|つよい|strong|adj|ja_vocab_773.ogg
よわい|よわい|weak|adj|ja_vocab_774.ogg
白い|しろい|white|adj|ja_vocab_775.ogg
黒い|くろい|black|adj|ja_vocab_776.ogg
赤い|あかい|red|adj|ja_vocab_777.ogg
青い|あおい|blue|adj|ja_vocab_778.ogg
きいろい|きいろい|yellow|adj|ja_vocab_779.ogg
ちゃいろい|ちゃいろい|brown|adj|ja_vocab_780.ogg
みどり|みどり|green|noun|ja_vocab_781.ogg
いろ|いろ|color|noun|ja_vocab_782.ogg
おなじ|おなじ|same|adj|ja_vocab_783.ogg
とくべつ|とくべつ|special|adj|ja_vocab_784.ogg
たいせつ|たいせつ|important|adj|ja_vocab_785.ogg
ひつよう|ひつよう|necessary|adj|ja_vocab_786.ogg
十分|じゅうぶん|enough|adj|ja_vocab_787.ogg
ぜんぶ|ぜんぶ|all|noun|ja_vocab_788.ogg
半分|はんぶん|half|noun|ja_vocab_789.ogg
少し|sukoshi|a little|adv|ja_vocab_790.ogg
ちょっと|chotto|a little|adv|ja_vocab_791.ogg
たくさん|たくさん|many|adv|ja_vocab_792.ogg
おおぜい|おおぜい|many people|adv|ja_vocab_793.ogg
みんな|みんな|everyone|pron|ja_vocab_794.ogg
みなさん|みなさん|everyone|noun|ja_vocab_795.ogg
だいたい|だいたい|mostly|adv|ja_vocab_796.ogg
とても|とても|very|adv|ja_vocab_797.ogg
すごく|すごく|very|adv|ja_vocab_798.ogg
あまり|amari|not very|adv|ja_vocab_799.ogg
ぜんぜん|ぜんぜん|not at all|adv|ja_vocab_800.ogg
もっと|もっと|more|adv|ja_vocab_801.ogg
もっとも|もっとも|most|adv|ja_vocab_802.ogg
早く|はやく|early|adv|ja_vocab_803.ogg
おそく|おそく|late|adv|ja_vocab_804.ogg
遠く|とおく|far away|adv|ja_vocab_805.ogg
ゆっくり|ゆっくり|slowly|adv|ja_vocab_806.ogg
はっきり|はっきり|clearly|adv|ja_vocab_807.ogg
しっかり|しっかり|firmly|adv|ja_vocab_808.ogg
きれいに|きれいに|neatly|adv|ja_vocab_809.ogg
いっしょに|いっしょに|together|adv|ja_vocab_810.ogg
べつに|べつに|separately|adv|ja_vocab_811.ogg
一人で|ひとりで|alone|adv|ja_vocab_812.ogg
じぶんで|じぶんで|by oneself|adv|ja_vocab_813.ogg
もういちど|もういちど|once more|phrase|ja_vocab_814.ogg
はじめて|はじめて|for the first time|adv|ja_vocab_815.ogg
もちろん|もちろん|of course|adv|ja_vocab_817.ogg
たぶん|たぶん|probably|adv|ja_vocab_818.ogg
やはり|やはり|as expected|adv|ja_vocab_819.ogg
とつぜん|とつぜん|suddenly|adv|ja_vocab_820.ogg
きゅうに|きゅうに|suddenly|adv|ja_vocab_821.ogg
だんだん|だんだん|gradually|adv|ja_vocab_822.ogg
そろそろ|そろそろ|soon|adv|ja_vocab_823.ogg
ちょうど|ちょうど|just|adv|ja_vocab_824.ogg
まっすぐ|まっすぐ|straight|adv|ja_vocab_825.ogg
右へ|みぎへ|to the right|phrase|ja_vocab_826.ogg
左へ|ひだりへ|to the left|phrase|ja_vocab_827.ogg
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
                    val candidates = (1 until chunk.size)
                        .map { (index + it) % chunk.size }
                        .map { chunk[it] }
                        .filter { it.lemma != word.lemma }
                        .distinctBy { it.lemma.lowercase(Locale.ROOT) }
                    val targetGloss = word.gloss.trim().lowercase(Locale.ROOT)
                    val distinctGloss = candidates.filter { it.gloss.trim().lowercase(Locale.ROOT) != targetGloss }
                    val distractors = (distinctGloss + candidates.filterNot { it in distinctGloss }).take(2)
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
