package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.entities.LessonEntity
import com.openlingo.app.data.local.models.ChallengeType
import java.util.Locale

/**
 * Generated Japanese N4 vocabulary (Phase 5): 1165 additional scope lemmas
 * from docs/curriculum-scope/ja-n4.tsv appended to N5 across units 28-29 and
 * 40-47 as INTRO/SELECT lessons.
 */
object JapaneseN4VocabData {

    private data class ScopeWord(
        val lemma: String,
        val reading: String,
        val gloss: String,
        val pos: String,
        val audioFile: String,
    )

    private val WORDS: List<ScopeWord> = """
ぶんか|ぶんか|culture|noun|ja_n4_vocab_0.ogg
文学|ぶんがく|literature|noun|ja_n4_vocab_1.ogg
げーじゅつ|げーじゅつ|art|noun|ja_n4_vocab_2.ogg
おんがく|おんがく|music|noun|ja_n4_vocab_3.ogg
コンサート|こんさーと|concert|noun|ja_n4_vocab_4.ogg
てんらんかい|てんらんかい|exhibition|noun|ja_n4_vocab_5.ogg
しばい|しばい|play|noun|ja_n4_vocab_6.ogg
ぶたい|ぶたい|stage|noun|ja_n4_vocab_7.ogg
かしゅ|かしゅ|singer|noun|ja_n4_vocab_8.ogg
はいゆー|はいゆー|actor|noun|ja_n4_vocab_9.ogg
画家|がか|painter|noun|ja_n4_vocab_10.ogg
作家|さっか|writer|noun|ja_n4_vocab_11.ogg
きしゃ|きしゃ|journalist|noun|ja_n4_vocab_12.ogg
新聞社|しんぶんしゃ|newspaper company|noun|ja_n4_vocab_13.ogg
雑誌社|ざっししゃ|magazine company|noun|ja_n4_vocab_14.ogg
しゅっぱんしゃ|しゅっぱんしゃ|publisher|noun|ja_n4_vocab_15.ogg
ほーそーきょく|ほーそーきょく|broadcasting station|noun|ja_n4_vocab_16.ogg
けんきゅーしょ|けんきゅーしょ|research institute|noun|ja_n4_vocab_17.ogg
じっけん|じっけん|experiment|noun|ja_n4_vocab_18.ogg
けんきゅー|けんきゅー|research|noun|ja_n4_vocab_19.ogg
かがく|かがく|science|noun|ja_n4_vocab_20.ogg
すーがく|すーがく|mathematics|noun|ja_n4_vocab_21.ogg
物理|ぶつり|physics|noun|ja_n4_vocab_22.ogg
生物|せーぶつ|biology|noun|ja_n4_vocab_24.ogg
ちり|ちり|geography|noun|ja_n4_vocab_25.ogg
れきし|れきし|history|noun|ja_n4_vocab_26.ogg
せーじ|せーじ|politics|noun|ja_n4_vocab_27.ogg
けーざい|けーざい|economy|noun|ja_n4_vocab_28.ogg
社会|しゃかい|society|noun|ja_n4_vocab_29.ogg
せかい|せかい|world|noun|ja_n4_vocab_30.ogg
こくさい|こくさい|international|noun|ja_n4_vocab_31.ogg
へーわ|へーわ|peace|noun|ja_n4_vocab_32.ogg
せんそー|せんそー|war|noun|ja_n4_vocab_33.ogg
もんだい|もんだい|problem|noun|ja_n4_vocab_34.ogg
りゆー|りゆー|reason|noun|ja_n4_vocab_35.ogg
げんいん|げんいん|cause|noun|ja_n4_vocab_36.ogg
結果|けっか|result|noun|ja_n4_vocab_37.ogg
もくてき|もくてき|purpose|noun|ja_n4_vocab_38.ogg
ほーほー|ほーほー|method|noun|ja_n4_vocab_39.ogg
いけん|いけん|opinion|noun|ja_n4_vocab_40.ogg
かんがえ|かんがえ|idea|noun|ja_n4_vocab_41.ogg
いみ|いみ|meaning|noun|ja_n4_vocab_42.ogg
せつめー|せつめー|explanation|noun|ja_n4_vocab_43.ogg
じょーほー|じょーほー|information|noun|ja_n4_vocab_44.ogg
ちしき|ちしき|knowledge|noun|ja_n4_vocab_45.ogg
けーけん|けーけん|experience|noun|ja_n4_vocab_46.ogg
ぎじゅつ|ぎじゅつ|technique|noun|ja_n4_vocab_47.ogg
のーりょく|のーりょく|ability|noun|ja_n4_vocab_48.ogg
どりょく|どりょく|effort|noun|ja_n4_vocab_49.ogg
れんしゅー|れんしゅー|practice|noun|ja_n4_vocab_50.ogg
ふくしゅー|ふくしゅー|review|noun|ja_n4_vocab_51.ogg
よしゅー|よしゅー|preparation|noun|ja_n4_vocab_52.ogg
じゅぎょー|じゅぎょー|class|noun|ja_n4_vocab_53.ogg
しけん|しけん|exam|noun|ja_n4_vocab_54.ogg
テスト|てすと|test|noun|ja_n4_vocab_55.ogg
宿題|しゅくだい|homework|noun|ja_n4_vocab_56.ogg
かだい|かだい|assignment|noun|ja_n4_vocab_57.ogg
せーせき|せーせき|grade|noun|ja_n4_vocab_58.ogg
ごーかく|ごーかく|passing an exam|noun|ja_n4_vocab_59.ogg
ふごーかく|ふごーかく|failure|noun|ja_n4_vocab_60.ogg
入学|にゅーがく|entrance to school|noun|ja_n4_vocab_61.ogg
そつぎょー|そつぎょー|graduation|noun|ja_n4_vocab_62.ogg
しんがく|しんがく|advancing to higher school|noun|ja_n4_vocab_63.ogg
留学|りゅーがく|study abroad|noun|ja_n4_vocab_64.ogg
しょーがくきん|しょーがくきん|scholarship|noun|ja_n4_vocab_65.ogg
生徒|せーと|pupil|noun|ja_n4_vocab_66.ogg
きょーじゅ|きょーじゅ|professor|noun|ja_n4_vocab_67.ogg
こーし|こーし|lecturer|noun|ja_n4_vocab_68.ogg
校長|こーちょー|principal|noun|ja_n4_vocab_69.ogg
がっか|がっか|subject|noun|ja_n4_vocab_70.ogg
かもく|かもく|subject|noun|ja_n4_vocab_71.ogg
せんもん|せんもん|specialty|noun|ja_n4_vocab_72.ogg
けんきゅーひ|けんきゅーひ|research budget|noun|ja_n4_vocab_73.ogg
こーてー|こーてー|schoolyard|noun|ja_n4_vocab_74.ogg
りょー|りょー|dormitory|noun|ja_n4_vocab_75.ogg
としょしつ|としょしつ|library room|noun|ja_n4_vocab_76.ogg
資料|しりょー|materials|noun|ja_n4_vocab_77.ogg
じてん|じてん|dictionary|noun|ja_n4_vocab_78.ogg
たんご|たんご|word|noun|ja_n4_vocab_79.ogg
ぶんぽー|ぶんぽー|grammar|noun|ja_n4_vocab_80.ogg
はつおん|はつおん|pronunciation|noun|ja_n4_vocab_81.ogg
会話|かいわ|conversation|noun|ja_n4_vocab_82.ogg
作文|さくぶん|composition|noun|ja_n4_vocab_83.ogg
日記|にっき|diary|noun|ja_n4_vocab_84.ogg
小包|こずつみ|parcel|noun|ja_n4_vocab_85.ogg
ゆーびん|ゆーびん|mail|noun|ja_n4_vocab_86.ogg
ゆーびんばんごー|ゆーびんばんごー|postal code|noun|ja_n4_vocab_87.ogg
住所|じゅーしょ|address|noun|ja_n4_vocab_88.ogg
でんわばんごー|でんわばんごー|phone number|noun|ja_n4_vocab_89.ogg
ばんごー|ばんごー|number|noun|ja_n4_vocab_90.ogg
予約|よやく|reservation|noun|ja_n4_vocab_91.ogg
やくそく|やくそく|promise|noun|ja_n4_vocab_92.ogg
れんらく|れんらく|contact|noun|ja_n4_vocab_93.ogg
ほーこく|ほーこく|report|noun|ja_n4_vocab_94.ogg
そーだん|そーだん|consultation|noun|ja_n4_vocab_95.ogg
話|はなし|story|noun|ja_n4_vocab_96.ogg
うわさ|うわさ|rumour|noun|ja_n4_vocab_97.ogg
ひみつ|ひみつ|secret|noun|ja_n4_vocab_98.ogg
じょーだん|じょーだん|joke|noun|ja_n4_vocab_99.ogg
しゅみ|しゅみ|hobby|noun|ja_n4_vocab_100.ogg
とくぎ|とくぎ|skill|noun|ja_n4_vocab_101.ogg
じまん|じまん|pride|noun|ja_n4_vocab_102.ogg
えんりょ|えんりょ|reserve|noun|ja_n4_vocab_103.ogg
がまん|がまん|endurance|noun|ja_n4_vocab_104.ogg
しんぱい|しんぱい|worry|noun|ja_n4_vocab_105.ogg
あんしん|あんしん|relief|noun|ja_n4_vocab_106.ogg
期待|きたい|expectation|noun|ja_n4_vocab_107.ogg
きぼー|きぼー|hope|noun|ja_n4_vocab_108.ogg
ゆめ|ゆめ|dream|noun|ja_n4_vocab_109.ogg
もくひょー|もくひょー|goal|noun|ja_n4_vocab_110.ogg
計画|けーかく|plan|noun|ja_n4_vocab_111.ogg
予定|よてー|schedule|noun|ja_n4_vocab_112.ogg
じゅんび|じゅんび|preparation|noun|ja_n4_vocab_113.ogg
よーい|よーい|arrangement|noun|ja_n4_vocab_114.ogg
よーいしゅーとー|よーいしゅーとー|careful preparation|phrase|ja_n4_vocab_115.ogg
よーじ|よーじ|errand|noun|ja_n4_vocab_116.ogg
仕事|しごと|work|noun|ja_n4_vocab_117.ogg
職業|しょくぎょー|occupation|noun|ja_n4_vocab_118.ogg
会議|かいぎ|meeting|noun|ja_n4_vocab_119.ogg
会社|かいしゃ|company|noun|ja_n4_vocab_120.ogg
やくしょ|やくしょ|government office|noun|ja_n4_vocab_121.ogg
やくにん|やくにん|official|noun|ja_n4_vocab_122.ogg
事務所|じむしょ|office|noun|ja_n4_vocab_123.ogg
工場|こーじょー|factory|noun|ja_n4_vocab_124.ogg
そーこ|そーこ|warehouse|noun|ja_n4_vocab_125.ogg
きかい|きかい|machine|noun|ja_n4_vocab_126.ogg
きぐ|きぐ|instrument|noun|ja_n4_vocab_127.ogg
部品|ぶひん|part|noun|ja_n4_vocab_128.ogg
せーひん|せーひん|product|noun|ja_n4_vocab_129.ogg
商品|しょーひん|goods|noun|ja_n4_vocab_130.ogg
ざいりょー|ざいりょー|material|noun|ja_n4_vocab_131.ogg
げんりょー|げんりょー|raw material|noun|ja_n4_vocab_132.ogg
さんぎょー|さんぎょー|industry|noun|ja_n4_vocab_133.ogg
工業|こーぎょー|manufacturing|noun|ja_n4_vocab_134.ogg
のーぎょー|のーぎょー|agriculture|noun|ja_n4_vocab_135.ogg
商業|しょーぎょー|commerce|noun|ja_n4_vocab_136.ogg
ぼーえき|ぼーえき|trade|noun|ja_n4_vocab_137.ogg
ゆしゅつ|ゆしゅつ|export|noun|ja_n4_vocab_138.ogg
ゆにゅー|ゆにゅー|import|noun|ja_n4_vocab_139.ogg
税|ぜー|tax|noun|ja_n4_vocab_140.ogg
税金|ぜーきん|tax|noun|ja_n4_vocab_141.ogg
給料|きゅーりょー|salary|noun|ja_n4_vocab_142.ogg
ちんぎん|ちんぎん|wages|noun|ja_n4_vocab_143.ogg
ひよー|ひよー|expense|noun|ja_n4_vocab_144.ogg
料金|りょーきん|fee|noun|ja_n4_vocab_145.ogg
入場料|にゅーじょーりょー|admission fee|noun|ja_n4_vocab_146.ogg
料金所|りょーきんしょ|toll gate|noun|ja_n4_vocab_147.ogg
おつり|おつり|change|noun|ja_n4_vocab_148.ogg
割引|わりびき|discount|noun|ja_n4_vocab_149.ogg
値引き|ねびき|price reduction|noun|ja_n4_vocab_150.ogg
セール|せーる|sale|noun|ja_n4_vocab_151.ogg
品切れ|しなぎれ|out of stock|noun|ja_n4_vocab_152.ogg
在庫|ざいこ|stock|noun|ja_n4_vocab_153.ogg
ちゅーもん|ちゅーもん|order|noun|ja_n4_vocab_154.ogg
客|きゃく|customer|noun|ja_n4_vocab_155.ogg
商人|しょーにん|merchant|noun|ja_n4_vocab_156.ogg
商売|しょーばい|business|noun|ja_n4_vocab_157.ogg
売り場|うりば|sales floor|noun|ja_n4_vocab_158.ogg
レジ|れじ|register|noun|ja_n4_vocab_159.ogg
ふくろ|ふくろ|bag|noun|ja_n4_vocab_160.ogg
レシート|れしーと|receipt|noun|ja_n4_vocab_161.ogg
領収書|りょーしゅーしょ|receipt|noun|ja_n4_vocab_162.ogg
小銭|こぜに|small change|noun|ja_n4_vocab_163.ogg
両替|りょーがえ|money exchange|noun|ja_n4_vocab_164.ogg
ちょきん|ちょきん|savings|noun|ja_n4_vocab_165.ogg
よきん|よきん|deposit|noun|ja_n4_vocab_166.ogg
こーざ|こーざ|account|noun|ja_n4_vocab_167.ogg
キャッシュカード|きゃっしゅかーど|cash card|noun|ja_n4_vocab_168.ogg
あんしょーばんごー|あんしょーばんごー|PIN number|noun|ja_n4_vocab_169.ogg
そーきん|そーきん|remittance|noun|ja_n4_vocab_170.ogg
うんちん|うんちん|fare|noun|ja_n4_vocab_171.ogg
切符売り場|きっぷうりば|ticket office|noun|ja_n4_vocab_172.ogg
かいさつくち|かいさつくち|ticket gate|noun|ja_n4_vocab_173.ogg
乗車券|じょーしゃけん|passenger ticket|noun|ja_n4_vocab_174.ogg
乗り場|のりば|boarding place|noun|ja_n4_vocab_175.ogg
停車場|てーしゃじょー|stopping place|noun|ja_n4_vocab_176.ogg
発車|はっしゃ|departure|noun|ja_n4_vocab_177.ogg
到着|とーちゃく|arrival|noun|ja_n4_vocab_178.ogg
出発|しゅっぱつ|departure|noun|ja_n4_vocab_179.ogg
時間割|じかんわり|timetable|noun|ja_n4_vocab_180.ogg
めざましとけー|めざましとけー|alarm clock|noun|ja_n4_vocab_181.ogg
ひずけ|ひずけ|date|noun|ja_n4_vocab_182.ogg
へーじつ|へーじつ|weekday|noun|ja_n4_vocab_183.ogg
休日|きゅーじつ|holiday|noun|ja_n4_vocab_184.ogg
しゅくじつ|しゅくじつ|national holiday|noun|ja_n4_vocab_185.ogg
まつり|まつり|festival|noun|ja_n4_vocab_186.ogg
花見|はなみ|cherry blossom viewing|noun|ja_n4_vocab_187.ogg
しょーがつ|しょーがつ|New Year|noun|ja_n4_vocab_188.ogg
がんじつ|がんじつ|New Year's Day|noun|ja_n4_vocab_189.ogg
おーみそか|おーみそか|New Year's Eve|noun|ja_n4_vocab_190.ogg
たんじょー|たんじょー|birth|noun|ja_n4_vocab_191.ogg
けっこん|けっこん|marriage|noun|ja_n4_vocab_192.ogg
りこん|りこん|divorce|noun|ja_n4_vocab_193.ogg
そーしき|そーしき|funeral|noun|ja_n4_vocab_194.ogg
しき|しき|ceremony|noun|ja_n4_vocab_195.ogg
そつぎょーしき|そつぎょーしき|graduation ceremony|noun|ja_n4_vocab_196.ogg
にゅーがくしき|にゅーがくしき|entrance ceremony|noun|ja_n4_vocab_197.ogg
会合|かいごー|meeting|noun|ja_n4_vocab_198.ogg
あつまり|あつまり|gathering|noun|ja_n4_vocab_199.ogg
パーティー|ぱーてぃー|party|noun|ja_n4_vocab_200.ogg
かんげー|かんげー|welcome|noun|ja_n4_vocab_201.ogg
そーべつ|そーべつ|farewell|noun|ja_n4_vocab_202.ogg
あいさつ|あいさつ|greeting|noun|ja_n4_vocab_203.ogg
返事|へんじ|reply|noun|ja_n4_vocab_204.ogg
しつもん|しつもん|question|noun|ja_n4_vocab_205.ogg
こたえ|こたえ|answer|noun|ja_n4_vocab_206.ogg
せつめーしょ|せつめーしょ|manual|noun|ja_n4_vocab_207.ogg
あんない|あんない|guidance|noun|ja_n4_vocab_208.ogg
かたくらい|かたくらい|compass direction|noun|ja_n4_vocab_209.ogg
ほーこー|ほーこー|direction|noun|ja_n4_vocab_210.ogg
きょり|きょり|distance|noun|ja_n4_vocab_211.ogg
場所|ばしょ|place|noun|ja_n4_vocab_212.ogg
いち|いち|position|noun|ja_n4_vocab_213.ogg
まわり|まわり|surroundings|noun|ja_n4_vocab_214.ogg
しゅーへん|しゅーへん|vicinity|noun|ja_n4_vocab_215.ogg
きんじょ|きんじょ|neighbourhood|noun|ja_n4_vocab_216.ogg
都会|とかい|city|noun|ja_n4_vocab_217.ogg
いなか|いなか|countryside|noun|ja_n4_vocab_218.ogg
ちほー|ちほー|region|noun|ja_n4_vocab_219.ogg
ちいき|ちいき|area|noun|ja_n4_vocab_220.ogg
し|し|city|noun|ja_n4_vocab_221.ogg
く|く|ward|noun|ja_n4_vocab_222.ogg
まち|まち|ward or town|noun|ja_n4_vocab_223.ogg
むら|むら|village|noun|ja_n4_vocab_224.ogg
けん|けん|prefecture|noun|ja_n4_vocab_225.ogg
都|みやこ|metropolis|noun|ja_n4_vocab_226.ogg
どーふけん|どーふけん|prefectures|noun|ja_n4_vocab_227.ogg
ぜんこく|ぜんこく|whole country|noun|ja_n4_vocab_228.ogg
こくど|こくど|national land|noun|ja_n4_vocab_229.ogg
人口|じんこー|population|noun|ja_n4_vocab_230.ogg
じゅーみん|じゅーみん|inhabitant|noun|ja_n4_vocab_231.ogg
外国人|がいこくじん|foreigner|noun|ja_n4_vocab_232.ogg
しみん|しみん|citizen|noun|ja_n4_vocab_233.ogg
こくみん|こくみん|national|noun|ja_n4_vocab_234.ogg
しゅしょー|しゅしょー|prime minister|noun|ja_n4_vocab_235.ogg
だいじん|だいじん|minister|noun|ja_n4_vocab_236.ogg
せーじか|せーじか|politician|noun|ja_n4_vocab_237.ogg
せんきょ|せんきょ|election|noun|ja_n4_vocab_238.ogg
ほーりつ|ほーりつ|law|noun|ja_n4_vocab_239.ogg
きそく|きそく|rule|noun|ja_n4_vocab_240.ogg
きまり|きまり|rule|noun|ja_n4_vocab_241.ogg
きょか|きょか|permission|noun|ja_n4_vocab_242.ogg
きんし|きんし|prohibition|noun|ja_n4_vocab_243.ogg
せきにん|せきにん|responsibility|noun|ja_n4_vocab_244.ogg
ぎむ|ぎむ|duty|noun|ja_n4_vocab_245.ogg
けんり|けんり|right|noun|ja_n4_vocab_246.ogg
じゆー|じゆー|freedom|noun|ja_n4_vocab_247.ogg
びょーどー|びょーどー|equality|noun|ja_n4_vocab_248.ogg
ふこーへー|ふこーへー|unfairness|noun|ja_n4_vocab_249.ogg
さべつ|さべつ|discrimination|noun|ja_n4_vocab_250.ogg
じけん|じけん|incident|noun|ja_n4_vocab_251.ogg
じこ|じこ|accident|noun|ja_n4_vocab_252.ogg
火事|かじ|fire|noun|ja_n4_vocab_253.ogg
じしん|じしん|earthquake|noun|ja_n4_vocab_254.ogg
こーずい|こーずい|flood|noun|ja_n4_vocab_255.ogg
さいがい|さいがい|disaster|noun|ja_n4_vocab_256.ogg
ひがい|ひがい|damage|noun|ja_n4_vocab_257.ogg
けが|けが|injury|noun|ja_n4_vocab_258.ogg
病気|びょーき|illness|noun|ja_n4_vocab_259.ogg
しょーじょー|しょーじょー|symptom|noun|ja_n4_vocab_260.ogg
ねつ|ねつ|fever|noun|ja_n4_vocab_261.ogg
かぜ|かぜ|cold|noun|ja_n4_vocab_262.ogg
せき|せき|cough|noun|ja_n4_vocab_263.ogg
ずつー|ずつー|headache|noun|ja_n4_vocab_264.ogg
ふくつー|ふくつー|stomach ache|noun|ja_n4_vocab_265.ogg
はいた|はいた|toothache|noun|ja_n4_vocab_266.ogg
薬|くすり|medicine|noun|ja_n4_vocab_267.ogg
薬品|やくひん|chemicals|noun|ja_n4_vocab_268.ogg
ちゅーしゃ|ちゅーしゃ|injection|noun|ja_n4_vocab_269.ogg
しゅじゅつ|しゅじゅつ|surgery|noun|ja_n4_vocab_270.ogg
ちりょー|ちりょー|treatment|noun|ja_n4_vocab_271.ogg
しんさつ|しんさつ|medical examination|noun|ja_n4_vocab_272.ogg
かんじゃ|かんじゃ|patient|noun|ja_n4_vocab_273.ogg
かんごふ|かんごふ|nurse|noun|ja_n4_vocab_274.ogg
きゅーきゅーしゃ|きゅーきゅーしゃ|ambulance|noun|ja_n4_vocab_275.ogg
にゅーいん|にゅーいん|hospitalization|noun|ja_n4_vocab_276.ogg
たいいん|たいいん|leaving hospital|noun|ja_n4_vocab_277.ogg
けんこー|けんこー|health|noun|ja_n4_vocab_278.ogg
たいりょく|たいりょく|physical strength|noun|ja_n4_vocab_279.ogg
たいじゅー|たいじゅー|body weight|noun|ja_n4_vocab_280.ogg
しんちょー|しんちょー|height|noun|ja_n4_vocab_281.ogg
ち|ち|blood|noun|ja_n4_vocab_282.ogg
こころ|こころ|heart|noun|ja_n4_vocab_283.ogg
あたま|あたま|head|noun|ja_n4_vocab_284.ogg
かお|かお|face|noun|ja_n4_vocab_285.ogg
くび|くび|neck|noun|ja_n4_vocab_286.ogg
かた|かた|shoulder|noun|ja_n4_vocab_287.ogg
うで|うで|arm|noun|ja_n4_vocab_288.ogg
手|て|hand|noun|ja_n4_vocab_289.ogg
ゆび|ゆび|finger|noun|ja_n4_vocab_290.ogg
むね|むね|chest|noun|ja_n4_vocab_291.ogg
せなか|せなか|back|noun|ja_n4_vocab_292.ogg
おなか|おなか|belly|noun|ja_n4_vocab_293.ogg
こし|こし|waist|noun|ja_n4_vocab_294.ogg
ひざ|ひざ|knee|noun|ja_n4_vocab_295.ogg
あしくび|あしくび|ankle|noun|ja_n4_vocab_296.ogg
ひふ|ひふ|skin|noun|ja_n4_vocab_297.ogg
け|け|hair|noun|ja_n4_vocab_298.ogg
ひげ|ひげ|beard|noun|ja_n4_vocab_299.ogg
まゆげ|まゆげ|eyebrow|noun|ja_n4_vocab_300.ogg
くちびる|くちびる|lip|noun|ja_n4_vocab_301.ogg
は|は|tooth|noun|ja_n4_vocab_302.ogg
した|した|tongue|noun|ja_n4_vocab_303.ogg
のど|のど|throat|noun|ja_n4_vocab_304.ogg
いき|いき|breath|noun|ja_n4_vocab_305.ogg
こえ|こえ|voice|noun|ja_n4_vocab_306.ogg
ちから|ちから|strength|noun|ja_n4_vocab_307.ogg
ゆーき|ゆーき|courage|noun|ja_n4_vocab_308.ogg
気持ち|きもち|feeling|noun|ja_n4_vocab_309.ogg
気分|きぶん|mood|noun|ja_n4_vocab_310.ogg
かんじょー|かんじょー|emotion|noun|ja_n4_vocab_311.ogg
いかり|いかり|anger|noun|ja_n4_vocab_312.ogg
かなしみ|かなしみ|sadness|noun|ja_n4_vocab_313.ogg
よろこび|よろこび|joy|noun|ja_n4_vocab_314.ogg
ふあん|ふあん|anxiety|noun|ja_n4_vocab_315.ogg
しんぱいこと|しんぱいこと|worry|noun|ja_n4_vocab_316.ogg
きょーふ|きょーふ|fear|noun|ja_n4_vocab_317.ogg
おどろき|おどろき|surprise|noun|ja_n4_vocab_318.ogg
かんどー|かんどー|impression|noun|ja_n4_vocab_319.ogg
こーかい|こーかい|regret|noun|ja_n4_vocab_320.ogg
満足|まんぞく|satisfaction|noun|ja_n4_vocab_321.ogg
ふまん|ふまん|dissatisfaction|noun|ja_n4_vocab_322.ogg
ぜつぼー|ぜつぼー|despair|noun|ja_n4_vocab_323.ogg
自信|じしん|confidence|noun|ja_n4_vocab_324.ogg
しゅーちゅー|しゅーちゅー|concentration|noun|ja_n4_vocab_325.ogg
ちゅーい|ちゅーい|attention|noun|ja_n4_vocab_326.ogg
いしき|いしき|consciousness|noun|ja_n4_vocab_327.ogg
きおく|きおく|memory|noun|ja_n4_vocab_328.ogg
そーぞー|そーぞー|imagination|noun|ja_n4_vocab_329.ogg
はんだん|はんだん|judgement|noun|ja_n4_vocab_330.ogg
せんたく|せんたく|choice|noun|ja_n4_vocab_331.ogg
けってー|けってー|decision|noun|ja_n4_vocab_332.ogg
かいけつ|かいけつ|solution|noun|ja_n4_vocab_333.ogg
せーこー|せーこー|success|noun|ja_n4_vocab_334.ogg
しっぱい|しっぱい|failure|noun|ja_n4_vocab_335.ogg
ちょーせん|ちょーせん|challenge|noun|ja_n4_vocab_336.ogg
試し|ためし|trial|noun|ja_n4_vocab_337.ogg
機会|きかい|opportunity|noun|ja_n4_vocab_338.ogg
かのーせー|かのーせー|possibility|noun|ja_n4_vocab_339.ogg
運|うん|fortune|noun|ja_n4_vocab_340.ogg
うんめー|うんめー|fate|noun|ja_n4_vocab_341.ogg
チャンス|ちゃんす|chance|noun|ja_n4_vocab_342.ogg
きけん|きけん|danger|noun|ja_n4_vocab_343.ogg
あんしんかん|あんしんかん|sense of security|noun|ja_n4_vocab_344.ogg
ほしょー|ほしょー|guarantee|noun|ja_n4_vocab_345.ogg
ほけん|ほけん|insurance|noun|ja_n4_vocab_346.ogg
契約|けーやく|contract|noun|ja_n4_vocab_347.ogg
じょーけん|じょーけん|condition|noun|ja_n4_vocab_348.ogg
きげん|きげん|deadline|noun|ja_n4_vocab_349.ogg
しめきり|しめきり|deadline|noun|ja_n4_vocab_350.ogg
てーしゅつ|てーしゅつ|submission|noun|ja_n4_vocab_351.ogg
じゅり|じゅり|acceptance|noun|ja_n4_vocab_352.ogg
かくにん|かくにん|confirmation|noun|ja_n4_vocab_353.ogg
けんさ|けんさ|inspection|noun|ja_n4_vocab_354.ogg
しんさ|しんさ|examination|noun|ja_n4_vocab_355.ogg
面接|めんせつ|interview|noun|ja_n4_vocab_356.ogg
履歴書|りれきしょ|resume|noun|ja_n4_vocab_357.ogg
しかく|しかく|qualification|noun|ja_n4_vocab_358.ogg
めんきょ|めんきょ|license|noun|ja_n4_vocab_359.ogg
きょかしょー|きょかしょー|permit|noun|ja_n4_vocab_360.ogg
しょーめーしょ|しょーめーしょ|certificate|noun|ja_n4_vocab_361.ogg
しょるい|しょるい|documents|noun|ja_n4_vocab_362.ogg
データ|でーた|data|noun|ja_n4_vocab_363.ogg
ファイル|ふぁいる|file|noun|ja_n4_vocab_364.ogg
フォルダー|ふぉるだー|folder|noun|ja_n4_vocab_365.ogg
プリンター|ぷりんたー|printer|noun|ja_n4_vocab_366.ogg
コピー|こぴー|copy|noun|ja_n4_vocab_367.ogg
いんさつ|いんさつ|printing|noun|ja_n4_vocab_368.ogg
スキャン|すきゃん|scan|noun|ja_n4_vocab_369.ogg
メール|めーる|email|noun|ja_n4_vocab_370.ogg
インターネット|いんたーねっと|internet|noun|ja_n4_vocab_371.ogg
サイト|さいと|site|noun|ja_n4_vocab_372.ogg
ページ|ぺーじ|page|noun|ja_n4_vocab_373.ogg
画面|がめん|screen|noun|ja_n4_vocab_374.ogg
そーさ|そーさ|operation|noun|ja_n4_vocab_375.ogg
せってー|せってー|setting|noun|ja_n4_vocab_376.ogg
とーろく|とーろく|registration|noun|ja_n4_vocab_377.ogg
ログイン|ろぐいん|login|noun|ja_n4_vocab_378.ogg
ログアウト|ろぐあうと|logout|noun|ja_n4_vocab_379.ogg
パスワード|ぱすわーど|password|noun|ja_n4_vocab_380.ogg
アカウント|あかうんと|account|noun|ja_n4_vocab_381.ogg
ニュース|にゅーす|news|noun|ja_n4_vocab_382.ogg
記事|きじ|article|noun|ja_n4_vocab_383.ogg
こーこく|こーこく|advertisement|noun|ja_n4_vocab_384.ogg
せんでん|せんでん|advertising|noun|ja_n4_vocab_385.ogg
ほーどー|ほーどー|reporting|noun|ja_n4_vocab_386.ogg
ばんぐみ|ばんぐみ|program|noun|ja_n4_vocab_387.ogg
ほーそー|ほーそー|broadcast|noun|ja_n4_vocab_388.ogg
でんぱ|でんぱ|radio wave|noun|ja_n4_vocab_389.ogg
発明|はつめー|invention|noun|ja_n4_vocab_390.ogg
発見|はっけん|discovery|noun|ja_n4_vocab_391.ogg
じっけんしつ|じっけんしつ|laboratory|noun|ja_n4_vocab_392.ogg
かんさつ|かんさつ|observation|noun|ja_n4_vocab_393.ogg
ぶんせき|ぶんせき|analysis|noun|ja_n4_vocab_394.ogg
しょーこ|しょーこ|evidence|noun|ja_n4_vocab_395.ogg
じじつ|じじつ|fact|noun|ja_n4_vocab_396.ogg
しんじつ|しんじつ|truth|noun|ja_n4_vocab_397.ogg
うそ|うそ|lie|noun|ja_n4_vocab_398.ogg
あやまり|あやまり|mistake|noun|ja_n4_vocab_399.ogg
まちがい|まちがい|mistake|noun|ja_n4_vocab_400.ogg
記録|きろく|record|noun|ja_n4_vocab_401.ogg
しゅーかん|しゅーかん|custom|noun|ja_n4_vocab_403.ogg
ふーしゅー|ふーしゅー|custom|noun|ja_n4_vocab_404.ogg
文明|ぶんめー|civilization|noun|ja_n4_vocab_405.ogg
しゅーきょー|しゅーきょー|religion|noun|ja_n4_vocab_406.ogg
かみさま|かみさま|god|noun|ja_n4_vocab_407.ogg
じんじゃ|じんじゃ|shrine|noun|ja_n4_vocab_408.ogg
おてら|おてら|temple|noun|ja_n4_vocab_409.ogg
教会|きょーかい|church|noun|ja_n4_vocab_410.ogg
はか|はか|grave|noun|ja_n4_vocab_411.ogg
天国|てんごく|heaven|noun|ja_n4_vocab_412.ogg
じごく|じごく|hell|noun|ja_n4_vocab_413.ogg
いのち|いのち|life|noun|ja_n4_vocab_414.ogg
人生|じんせー|life|noun|ja_n4_vocab_415.ogg
人間|にんげん|human|noun|ja_n4_vocab_416.ogg
自然|しぜん|nature|noun|ja_n4_vocab_417.ogg
かんきょー|かんきょー|environment|noun|ja_n4_vocab_418.ogg
空気|くーき|air|noun|ja_n4_vocab_419.ogg
すいじょーき|すいじょーき|water vapour|noun|ja_n4_vocab_420.ogg
おんど|おんど|temperature|noun|ja_n4_vocab_421.ogg
きおん|きおん|air temperature|noun|ja_n4_vocab_422.ogg
しつど|しつど|humidity|noun|ja_n4_vocab_423.ogg
てんこー|てんこー|weather|noun|ja_n4_vocab_424.ogg
きこー|きこー|climate|noun|ja_n4_vocab_425.ogg
梅雨|つゆ|rainy season|noun|ja_n4_vocab_426.ogg
火山|かざん|volcano|noun|ja_n4_vocab_427.ogg
とー|とー|island|noun|ja_n4_vocab_428.ogg
かいがん|かいがん|coast|noun|ja_n4_vocab_429.ogg
すなはま|すなはま|sandy beach|noun|ja_n4_vocab_430.ogg
なみ|なみ|wave|noun|ja_n4_vocab_431.ogg
ながれ|ながれ|current|noun|ja_n4_vocab_432.ogg
いずみ|いずみ|spring|noun|ja_n4_vocab_433.ogg
たき|たき|waterfall|noun|ja_n4_vocab_434.ogg
たに|たに|valley|noun|ja_n4_vocab_435.ogg
いわ|いわ|rock|noun|ja_n4_vocab_436.ogg
いし|いし|stone|noun|ja_n4_vocab_437.ogg
すな|すな|sand|noun|ja_n4_vocab_438.ogg
どろ|どろ|mud|noun|ja_n4_vocab_439.ogg
つち|つち|soil|noun|ja_n4_vocab_440.ogg
はたけ|はたけ|field|noun|ja_n4_vocab_441.ogg
田んぼ|たんぼ|rice field|noun|ja_n4_vocab_442.ogg
のーじょー|のーじょー|farm|noun|ja_n4_vocab_443.ogg
ぼくじょー|ぼくじょー|ranch|noun|ja_n4_vocab_444.ogg
しんりん|しんりん|forest|noun|ja_n4_vocab_445.ogg
木々|きぎ|trees|noun|ja_n4_vocab_446.ogg
えだ|えだ|branch|noun|ja_n4_vocab_448.ogg
ね|ね|root|noun|ja_n4_vocab_449.ogg
しゅ|しゅ|seed|noun|ja_n4_vocab_450.ogg
花びら|はなびら|petal|noun|ja_n4_vocab_451.ogg
かじつ|かじつ|fruit|noun|ja_n4_vocab_452.ogg
やさいはたけ|やさいはたけ|vegetable field|noun|ja_n4_vocab_453.ogg
かちく|かちく|livestock|noun|ja_n4_vocab_454.ogg
にわとり|にわとり|chicken|noun|ja_n4_vocab_455.ogg
乳|にゅー|breast|noun|ja_n4_vocab_456.ogg
こめや|こめや|rice shop|noun|ja_n4_vocab_457.ogg
さかや|さかや|liquor shop|noun|ja_n4_vocab_458.ogg
菓子屋|かしや|confectionery shop|noun|ja_n4_vocab_459.ogg
古本屋|ふるほんや|second-hand bookshop|noun|ja_n4_vocab_460.ogg
靴屋|くつや|shoe shop|noun|ja_n4_vocab_461.ogg
時計屋|とけーや|watch shop|noun|ja_n4_vocab_462.ogg
乗物|のりもの|vehicle|noun|ja_n4_vocab_463.ogg
自転車屋|じてんしゃや|bicycle shop|noun|ja_n4_vocab_464.ogg
商店街|しょーてんがい|shopping street|noun|ja_n4_vocab_465.ogg
あおものしじょー|あおものしじょー|vegetable market|noun|ja_n4_vocab_466.ogg
ろてんしょー|ろてんしょー|street vendor|noun|ja_n4_vocab_467.ogg
品|しな|goods|noun|ja_n4_vocab_468.ogg
かかく|かかく|price|noun|ja_n4_vocab_469.ogg
半額|はんがく|half price|noun|ja_n4_vocab_470.ogg
定価|てーか|list price|noun|ja_n4_vocab_471.ogg
とくばい|とくばい|special sale|noun|ja_n4_vocab_472.ogg
ポイント|ぽいんと|points|noun|ja_n4_vocab_473.ogg
現金|げんきん|cash|noun|ja_n4_vocab_474.ogg
カード|かーど|card|noun|ja_n4_vocab_475.ogg
クレジットカード|くれじっとかーど|credit card|noun|ja_n4_vocab_476.ogg
りょーしゅーしょー|りょーしゅーしょー|receipt|noun|ja_n4_vocab_477.ogg
しはらい|しはらい|payment|noun|ja_n4_vocab_478.ogg
おかんじょー|おかんじょー|check|noun|ja_n4_vocab_480.ogg
会計|かいけー|account|noun|ja_n4_vocab_481.ogg
小銭入れ|しょーぜにいれ|coin purse|noun|ja_n4_vocab_482.ogg
れじふくろ|れじふくろ|plastic bag|noun|ja_n4_vocab_483.ogg
たくはいびん|たくはいびん|home delivery|noun|ja_n4_vocab_484.ogg
はいたつ|はいたつ|delivery|noun|ja_n4_vocab_485.ogg
ゆーびんや|ゆーびんや|postman|noun|ja_n4_vocab_486.ogg
ゆーびんうけ|ゆーびんうけ|mailbox|noun|ja_n4_vocab_487.ogg
あてさき|あてさき|address|noun|ja_n4_vocab_488.ogg
差出人|さしだしひと|sender|noun|ja_n4_vocab_489.ogg
うけとりひと|うけとりひと|recipient|noun|ja_n4_vocab_490.ogg
本文|ほんぶん|text|noun|ja_n4_vocab_491.ogg
けんめー|けんめー|subject|noun|ja_n4_vocab_492.ogg
てんぷ|てんぷ|attachment|noun|ja_n4_vocab_493.ogg
さんこー|さんこー|reference|noun|ja_n4_vocab_494.ogg
読書|どくしょ|reading|noun|ja_n4_vocab_495.ogg
読書家|どくしょか|book lover|noun|ja_n4_vocab_496.ogg
さくしゃ|さくしゃ|author|noun|ja_n4_vocab_497.ogg
とーじょーじんぶつ|とーじょーじんぶつ|character|noun|ja_n4_vocab_498.ogg
しゅじんこー|しゅじんこー|main character|noun|ja_n4_vocab_499.ogg
物語|ものがたり|story|noun|ja_n4_vocab_500.ogg
しょーせつ|しょーせつ|novel|noun|ja_n4_vocab_501.ogg
どーわ|どーわ|fairy tale|noun|ja_n4_vocab_502.ogg
うた|うた|song|noun|ja_n4_vocab_504.ogg
かし|かし|lyrics|noun|ja_n4_vocab_505.ogg
おんがくかい|おんがくかい|concert|noun|ja_n4_vocab_506.ogg
えんそー|えんそー|performance|noun|ja_n4_vocab_507.ogg
がっき|がっき|musical instrument|noun|ja_n4_vocab_508.ogg
ピアノ|ぴあの|piano|noun|ja_n4_vocab_509.ogg
ギター|ぎたー|guitar|noun|ja_n4_vocab_510.ogg
たいこ|たいこ|drum|noun|ja_n4_vocab_511.ogg
ふえ|ふえ|flute|noun|ja_n4_vocab_512.ogg
うたうこと|うたうこと|singing|noun|ja_n4_vocab_513.ogg
がっしょー|がっしょー|chorus|noun|ja_n4_vocab_514.ogg
かんきゃく|かんきゃく|audience|noun|ja_n4_vocab_516.ogg
にゅーじょーしゃ|にゅーじょーしゃ|visitor|noun|ja_n4_vocab_517.ogg
てんじ|てんじ|exhibition|noun|ja_n4_vocab_518.ogg
作品|さくひん|work|noun|ja_n4_vocab_519.ogg
げーじゅつか|げーじゅつか|artist|noun|ja_n4_vocab_520.ogg
かいが|かいが|painting|noun|ja_n4_vocab_521.ogg
ちょーこく|ちょーこく|sculpture|noun|ja_n4_vocab_522.ogg
しゃしんか|しゃしんか|photographer|noun|ja_n4_vocab_523.ogg
さつえー|さつえー|photo shoot|noun|ja_n4_vocab_524.ogg
えーがかんとく|えーがかんとく|film director|noun|ja_n4_vocab_525.ogg
えーがさい|えーがさい|film festival|noun|ja_n4_vocab_526.ogg
じまく|じまく|subtitles|noun|ja_n4_vocab_527.ogg
ふきかえ|ふきかえ|dubbing|noun|ja_n4_vocab_528.ogg
場面|ばめん|scene|noun|ja_n4_vocab_529.ogg
えんぎ|えんぎ|acting|noun|ja_n4_vocab_530.ogg
きゃくほん|きゃくほん|script|noun|ja_n4_vocab_531.ogg
えんしゅつ|えんしゅつ|direction|noun|ja_n4_vocab_532.ogg
げき|げき|play|noun|ja_n4_vocab_533.ogg
きげき|きげき|comedy|noun|ja_n4_vocab_534.ogg
ひげき|ひげき|tragedy|noun|ja_n4_vocab_535.ogg
人気|にんき|popularity|noun|ja_n4_vocab_536.ogg
ひょーばん|ひょーばん|reputation|noun|ja_n4_vocab_537.ogg
話題|わだい|topic|noun|ja_n4_vocab_538.ogg
りゅーこー|りゅーこー|fashion|noun|ja_n4_vocab_539.ogg
ブーム|ぶーむ|boom|noun|ja_n4_vocab_540.ogg
ファン|ふぁん|fan|noun|ja_n4_vocab_541.ogg
アイドル|あいどる|idol|noun|ja_n4_vocab_542.ogg
スター|すたー|star|noun|ja_n4_vocab_543.ogg
げーのーかい|げーのーかい|entertainment world|noun|ja_n4_vocab_544.ogg
見出し|みだし|headline|noun|ja_n4_vocab_545.ogg
一面|いちめん|front page|noun|ja_n4_vocab_546.ogg
ゆーかん|ゆーかん|evening paper|noun|ja_n4_vocab_547.ogg
ちょーかん|ちょーかん|morning paper|noun|ja_n4_vocab_548.ogg
しゅーかんし|しゅーかんし|weekly magazine|noun|ja_n4_vocab_549.ogg
げっかんし|げっかんし|monthly magazine|noun|ja_n4_vocab_550.ogg
発行|はっこー|publication|noun|ja_n4_vocab_551.ogg
発売|はつばい|release|noun|ja_n4_vocab_552.ogg
しゅっぱん|しゅっぱん|publication|noun|ja_n4_vocab_553.ogg
ばん|ばん|edition|noun|ja_n4_vocab_554.ogg
まき|まき|volume|noun|ja_n4_vocab_555.ogg
号|ごー|issue|noun|ja_n4_vocab_556.ogg
ちょしゃ|ちょしゃ|author|noun|ja_n4_vocab_557.ogg
やくしゃ|やくしゃ|translator|noun|ja_n4_vocab_558.ogg
ほんやく|ほんやく|translation|noun|ja_n4_vocab_559.ogg
つーやく|つーやく|interpreter|noun|ja_n4_vocab_560.ogg
たんごちょー|たんごちょー|vocabulary book|noun|ja_n4_vocab_562.ogg
さんこーしょ|さんこーしょ|reference book|noun|ja_n4_vocab_563.ogg
もんだいしゅー|もんだいしゅー|workbook|noun|ja_n4_vocab_564.ogg
きょーかしょ|きょーかしょ|textbook|noun|ja_n4_vocab_565.ogg
きょーざい|きょーざい|teaching material|noun|ja_n4_vocab_566.ogg
きょーぐ|きょーぐ|teaching tool|noun|ja_n4_vocab_567.ogg
こくばん|こくばん|blackboard|noun|ja_n4_vocab_568.ogg
出席|しゅっせき|attendance|noun|ja_n4_vocab_569.ogg
けっせき|けっせき|absence|noun|ja_n4_vocab_570.ogg
ちこく|ちこく|latness|noun|ja_n4_vocab_571.ogg
早退|そーたい|leaving early|noun|ja_n4_vocab_572.ogg
休憩|きゅーけー|break|noun|ja_n4_vocab_573.ogg
給食|きゅーしょく|school lunch|noun|ja_n4_vocab_574.ogg
こーそく|こーそく|school rules|noun|ja_n4_vocab_575.ogg
せーふく|せーふく|uniform|noun|ja_n4_vocab_576.ogg
たいそー|たいそー|gymnastics|noun|ja_n4_vocab_577.ogg
たいいく|たいいく|physical education|noun|ja_n4_vocab_578.ogg
うんどーかい|うんどーかい|sports day|noun|ja_n4_vocab_579.ogg
ぶんかさい|ぶんかさい|culture festival|noun|ja_n4_vocab_580.ogg
がくえんさい|がくえんさい|school festival|noun|ja_n4_vocab_581.ogg
遠足|えんそく|excursion|noun|ja_n4_vocab_582.ogg
しゅーがくりょこー|しゅーがくりょこー|school trip|noun|ja_n4_vocab_583.ogg
にゅーがくしけん|にゅーがくしけん|entrance examination|noun|ja_n4_vocab_584.ogg
そつぎょーろんぶん|そつぎょーろんぶん|graduation thesis|noun|ja_n4_vocab_585.ogg
がくくらい|がくくらい|degree|noun|ja_n4_vocab_586.ogg
はかせ|はかせ|doctor|noun|ja_n4_vocab_587.ogg
留学生会|りゅーがくせーかい|international student association|noun|ja_n4_vocab_588.ogg
外国人留学生|がいこくじんりゅーがくせー|international student|noun|ja_n4_vocab_589.ogg
日本語学校|にっぽんごがっこー|Japanese language school|noun|ja_n4_vocab_590.ogg
にっぽんごのーりょくしけん|にっぽんごのーりょくしけん|Japanese language proficiency test|noun|ja_n4_vocab_591.ogg
かいわりょく|かいわりょく|conversation ability|noun|ja_n4_vocab_592.ogg
どっかいりょく|どっかいりょく|reading comprehension|noun|ja_n4_vocab_593.ogg
ちょーかいりょく|ちょーかいりょく|listening comprehension|noun|ja_n4_vocab_594.ogg
さくぶんりょく|さくぶんりょく|writing ability|noun|ja_n4_vocab_595.ogg
ぶんぽーしょ|ぶんぽーしょ|grammar book|noun|ja_n4_vocab_596.ogg
はつおんきごー|はつおんきごー|phonetic symbol|noun|ja_n4_vocab_597.ogg
かんじじてん|かんじじてん|kanji dictionary|noun|ja_n4_vocab_598.ogg
ぶしゅ|ぶしゅ|radical|noun|ja_n4_vocab_599.ogg
ひつじゅん|ひつじゅん|stroke order|noun|ja_n4_vocab_600.ogg
読み方|よみかた|reading|noun|ja_n4_vocab_601.ogg
書き方|かきかた|writing|noun|ja_n4_vocab_602.ogg
使い方|つかいかた|usage|noun|ja_n4_vocab_603.ogg
いみあい|いみあい|nuance|noun|ja_n4_vocab_604.ogg
ニュアンス|にゅあんす|nuance|noun|ja_n4_vocab_605.ogg
ひょーげん|ひょーげん|expression|noun|ja_n4_vocab_606.ogg
言い方|いーかた|way of saying|noun|ja_n4_vocab_607.ogg
ことばずかい|ことばずかい|wording|noun|ja_n4_vocab_608.ogg
敬語|けーご|polite language|noun|ja_n4_vocab_609.ogg
てーねーご|てーねーご|polite language|noun|ja_n4_vocab_610.ogg
謙譲語|けんじょーご|humble language|noun|ja_n4_vocab_611.ogg
尊敬語|そんけーご|honorific language|noun|ja_n4_vocab_612.ogg
方言|ほーげん|dialect|noun|ja_n4_vocab_613.ogg
ひょーじゅんご|ひょーじゅんご|standard language|noun|ja_n4_vocab_614.ogg
なまり|なまり|accent|noun|ja_n4_vocab_615.ogg
発言|はつげん|remark|noun|ja_n4_vocab_616.ogg
はっせー|はっせー|vocalisation|noun|ja_n4_vocab_617.ogg
おと|おと|sound|noun|ja_n4_vocab_618.ogg
おんせー|おんせー|audio|noun|ja_n4_vocab_619.ogg
ねいろ|ねいろ|timbre|noun|ja_n4_vocab_620.ogg
そーおん|そーおん|noise|noun|ja_n4_vocab_621.ogg
静けさ|しずけさ|quietness|noun|ja_n4_vocab_622.ogg
ひびき|ひびき|echo|noun|ja_n4_vocab_623.ogg
リズム|りずむ|rhythm|noun|ja_n4_vocab_624.ogg
メロディー|めろでぃー|melody|noun|ja_n4_vocab_625.ogg
テンポ|てんぽ|tempo|noun|ja_n4_vocab_626.ogg
ハーモニー|はーもにー|harmony|noun|ja_n4_vocab_627.ogg
りずむかん|りずむかん|sense of rhythm|noun|ja_n4_vocab_628.ogg
えんそーかい|えんそーかい|concert|noun|ja_n4_vocab_629.ogg
はっぴょーかい|はっぴょーかい|recital|noun|ja_n4_vocab_630.ogg
もよーし|もよーし|event|noun|ja_n4_vocab_631.ogg
行事|ぎょーじ|event|noun|ja_n4_vocab_632.ogg
ぎしき|ぎしき|ceremony|noun|ja_n4_vocab_633.ogg
さいてん|さいてん|festival|noun|ja_n4_vocab_634.ogg
まつりやたい|まつりやたい|festival stall|noun|ja_n4_vocab_635.ogg
屋台|やたい|street stall|noun|ja_n4_vocab_636.ogg
花火|はなび|fireworks|noun|ja_n4_vocab_637.ogg
ぼんおどり|ぼんおどり|Bon festival dance|noun|ja_n4_vocab_638.ogg
ゆかた|ゆかた|yukata|noun|ja_n4_vocab_639.ogg
わふく|わふく|Japanese clothes|noun|ja_n4_vocab_640.ogg
わしょく|わしょく|Japanese food|noun|ja_n4_vocab_641.ogg
よーしょく|よーしょく|Western food|noun|ja_n4_vocab_642.ogg
ちゅーかりょーり|ちゅーかりょーり|Chinese food|noun|ja_n4_vocab_643.ogg
日本料理|にっぽんりょーり|Japanese cuisine|noun|ja_n4_vocab_644.ogg
きょーどりょーり|きょーどりょーり|local cuisine|noun|ja_n4_vocab_645.ogg
とくさんひん|とくさんひん|speciality product|noun|ja_n4_vocab_646.ogg
めーさん|めーさん|noted product|noun|ja_n4_vocab_647.ogg
名物|めーぶつ|famous product|noun|ja_n4_vocab_648.ogg
名所|めーしょ|famous place|noun|ja_n4_vocab_649.ogg
かんこーち|かんこーち|sightseeing spot|noun|ja_n4_vocab_650.ogg
かんこーきゃく|かんこーきゃく|tourist|noun|ja_n4_vocab_651.ogg
りょこーしゃ|りょこーしゃ|traveller|noun|ja_n4_vocab_652.ogg
みんしゅく|みんしゅく|private lodging|noun|ja_n4_vocab_653.ogg
しゅくはく|しゅくはく|lodging|noun|ja_n4_vocab_654.ogg
宿|やど|inn|noun|ja_n4_vocab_655.ogg
わしつ|わしつ|Japanese-style room|noun|ja_n4_vocab_656.ogg
よーしつ|よーしつ|Western-style room|noun|ja_n4_vocab_657.ogg
おしいれ|おしいれ|closet|noun|ja_n4_vocab_658.ogg
ふとん|ふとん|futon|noun|ja_n4_vocab_659.ogg
まくら|まくら|pillow|noun|ja_n4_vocab_660.ogg
もーふ|もーふ|blanket|noun|ja_n4_vocab_661.ogg
タオルケット|たおるけっと|towel blanket|noun|ja_n4_vocab_662.ogg
シーツ|しーつ|sheet|noun|ja_n4_vocab_663.ogg
ベッド|べっど|bed|noun|ja_n4_vocab_664.ogg
つくえ|つくえ|desk|noun|ja_n4_vocab_665.ogg
椅子|いす|chair|noun|ja_n4_vocab_666.ogg
たな|たな|shelf|noun|ja_n4_vocab_667.ogg
ほんだな|ほんだな|bookshelf|noun|ja_n4_vocab_668.ogg
引き出し|ひきだし|drawer|noun|ja_n4_vocab_669.ogg
とだな|とだな|cupboard|noun|ja_n4_vocab_670.ogg
すいはんき|すいはんき|rice cooker|noun|ja_n4_vocab_671.ogg
ゆわかし|ゆわかし|kettle|noun|ja_n4_vocab_672.ogg
しょっきたな|しょっきたな|sideboard|noun|ja_n4_vocab_673.ogg
ながしだい|ながしだい|sink|noun|ja_n4_vocab_674.ogg
じゃぐち|じゃぐち|faucet|noun|ja_n4_vocab_675.ogg
ふろば|ふろば|bathroom|noun|ja_n4_vocab_676.ogg
洗面台|せんめんだい|washbasin|noun|ja_n4_vocab_677.ogg
ドアノブ|どあのぶ|doorknob|noun|ja_n4_vocab_678.ogg
あいかぎ|あいかぎ|duplicate key|noun|ja_n4_vocab_679.ogg
ゆーびんぽすと|ゆーびんぽすと|postbox|noun|ja_n4_vocab_680.ogg
ひょーさつ|ひょーさつ|nameplate|noun|ja_n4_vocab_681.ogg
もん|もん|gate|noun|ja_n4_vocab_682.ogg
へー|へー|fence|noun|ja_n4_vocab_683.ogg
うえき|うえき|potted plant|noun|ja_n4_vocab_684.ogg
はち|はち|pot|noun|ja_n4_vocab_685.ogg
しばふ|しばふ|lawn|noun|ja_n4_vocab_686.ogg
ひあたり|ひあたり|sunlight exposure|noun|ja_n4_vocab_687.ogg
ひかげ|ひかげ|shade|noun|ja_n4_vocab_688.ogg
換気|かんき|ventilation|noun|ja_n4_vocab_689.ogg
だんぼー|だんぼー|heating|noun|ja_n4_vocab_690.ogg
れーぼー|れーぼー|air conditioning|noun|ja_n4_vocab_691.ogg
でんきだい|でんきだい|electricity bill|noun|ja_n4_vocab_692.ogg
すいどーだい|すいどーだい|water bill|noun|ja_n4_vocab_693.ogg
やちん|やちん|rent|noun|ja_n4_vocab_694.ogg
大家|おーや|landlord|noun|ja_n4_vocab_695.ogg
しゃくやじん|しゃくやじん|tenant|noun|ja_n4_vocab_696.ogg
ふどーさんや|ふどーさんや|real estate agent|noun|ja_n4_vocab_697.ogg
ひっこし|ひっこし|moving|noun|ja_n4_vocab_698.ogg
にずくり|にずくり|packing|noun|ja_n4_vocab_699.ogg
にほどき|にほどき|unpacking|noun|ja_n4_vocab_700.ogg
じゅーしょへんこー|じゅーしょへんこー|change of address|noun|ja_n4_vocab_701.ogg
転校|てんこー|changing schools|noun|ja_n4_vocab_702.ogg
転職|てんしょく|changing jobs|noun|ja_n4_vocab_703.ogg
しゅーしょく|しゅーしょく|finding employment|noun|ja_n4_vocab_704.ogg
退職|たいしょく|retirement|noun|ja_n4_vocab_705.ogg
しつぎょー|しつぎょー|unemployment|noun|ja_n4_vocab_706.ogg
きゅーじん|きゅーじん|job offer|noun|ja_n4_vocab_707.ogg
ぼしゅー|ぼしゅー|recruitment|noun|ja_n4_vocab_708.ogg
めんせつかん|めんせつかん|interviewer|noun|ja_n4_vocab_709.ogg
おーぼしゃ|おーぼしゃ|applicant|noun|ja_n4_vocab_710.ogg
さいよー|さいよー|hiring|noun|ja_n4_vocab_711.ogg
ふさいよー|ふさいよー|rejection|noun|ja_n4_vocab_712.ogg
上司|じょーし|boss|noun|ja_n4_vocab_713.ogg
部下|ぶか|subordinate|noun|ja_n4_vocab_714.ogg
同僚|どーりょー|colleague|noun|ja_n4_vocab_715.ogg
せんぱい|せんぱい|senior|noun|ja_n4_vocab_716.ogg
こーはい|こーはい|junior|noun|ja_n4_vocab_717.ogg
なかま|なかま|companion|noun|ja_n4_vocab_718.ogg
チーム|ちーむ|team|noun|ja_n4_vocab_719.ogg
メンバー|めんばー|member|noun|ja_n4_vocab_720.ogg
リーダー|りーだー|leader|noun|ja_n4_vocab_721.ogg
会長|かいちょー|chairman|noun|ja_n4_vocab_722.ogg
社長|しゃちょー|company president|noun|ja_n4_vocab_723.ogg
部長|ぶちょー|department manager|noun|ja_n4_vocab_724.ogg
かちょー|かちょー|section manager|noun|ja_n4_vocab_725.ogg
かかりちょー|かかりちょー|subsection chief|noun|ja_n4_vocab_726.ogg
しゅにん|しゅにん|chief|noun|ja_n4_vocab_727.ogg
社員|しゃいん|employee|noun|ja_n4_vocab_728.ogg
じゅーぎょーいん|じゅーぎょーいん|worker|noun|ja_n4_vocab_729.ogg
職員|しょくいん|staff member|noun|ja_n4_vocab_730.ogg
公務員|こーむいん|civil servant|noun|ja_n4_vocab_731.ogg
議員|ぎいん|member of parliament|noun|ja_n4_vocab_732.ogg
大使|たいし|ambassador|noun|ja_n4_vocab_733.ogg
外交|がいこー|diplomacy|noun|ja_n4_vocab_734.ogg
外国|がいこく|foreign country|noun|ja_n4_vocab_735.ogg
国内|こくない|domestic|noun|ja_n4_vocab_736.ogg
海外|かいがい|overseas|noun|ja_n4_vocab_737.ogg
ゆにゅーひん|ゆにゅーひん|imported goods|noun|ja_n4_vocab_738.ogg
ゆしゅつひん|ゆしゅつひん|export goods|noun|ja_n4_vocab_739.ogg
ぼーえきかいしゃ|ぼーえきかいしゃ|trading company|noun|ja_n4_vocab_740.ogg
商社|しょーしゃ|trading firm|noun|ja_n4_vocab_741.ogg
契約書|けーやくしょ|written contract|noun|ja_n4_vocab_742.ogg
しょめー|しょめー|signature|noun|ja_n4_vocab_743.ogg
いんかん|いんかん|seal|noun|ja_n4_vocab_744.ogg
なついん|なついん|seal impression|noun|ja_n4_vocab_745.ogg
しょるいてーしゅつ|しょるいてーしゅつ|document submission|noun|ja_n4_vocab_746.ogg
しんせー|しんせー|application|noun|ja_n4_vocab_747.ogg
てつずき|てつずき|procedure|noun|ja_n4_vocab_748.ogg
てすーりょー|てすーりょー|handling fee|noun|ja_n4_vocab_749.ogg
うけつけ|うけつけ|reception|noun|ja_n4_vocab_750.ogg
窓口|まどぐち|counter|noun|ja_n4_vocab_751.ogg
あんないしょ|あんないしょ|information desk|noun|ja_n4_vocab_752.ogg
けーじばん|けーじばん|bulletin board|noun|ja_n4_vocab_753.ogg
おしらせ|おしらせ|notice|noun|ja_n4_vocab_754.ogg
つーち|つーち|notification|noun|ja_n4_vocab_755.ogg
れんらくさき|れんらくさき|contact information|noun|ja_n4_vocab_756.ogg
スマートフォン|すまーとふぉん|smartphone|noun|ja_n4_vocab_757.ogg
じゅーでん|じゅーでん|charging|noun|ja_n4_vocab_758.ogg
でんち|でんち|battery|noun|ja_n4_vocab_759.ogg
がめんひょーじ|がめんひょーじ|screen display|noun|ja_n4_vocab_760.ogg
メッセージ|めっせーじ|message|noun|ja_n4_vocab_761.ogg
つーわ|つーわ|call|noun|ja_n4_vocab_762.ogg
着信|ちゃくしん|incoming call|noun|ja_n4_vocab_763.ogg
発信|はっしん|outgoing call|noun|ja_n4_vocab_764.ogg
じゅしん|じゅしん|receipt|noun|ja_n4_vocab_765.ogg
そーしん|そーしん|sending|noun|ja_n4_vocab_766.ogg
返信|へんしん|reply|noun|ja_n4_vocab_767.ogg
そーじゅしん|そーじゅしん|sending and receiving|noun|ja_n4_vocab_768.ogg
つーしん|つーしん|communication|noun|ja_n4_vocab_769.ogg
ゆーびんぶつ|ゆーびんぶつ|mail|noun|ja_n4_vocab_770.ogg
たくはい|たくはい|home delivery|noun|ja_n4_vocab_771.ogg
はいそー|はいそー|delivery|noun|ja_n4_vocab_772.ogg
とどけさき|とどけさき|destination|noun|ja_n4_vocab_773.ogg
はいたついん|はいたついん|delivery person|noun|ja_n4_vocab_774.ogg
じゅりょー|じゅりょー|receipt|noun|ja_n4_vocab_775.ogg
領収|りょーしゅー|receipt|noun|ja_n4_vocab_776.ogg
しはらいしょーめーしょ|しはらいしょーめーしょ|payment certificate|noun|ja_n4_vocab_777.ogg
しんせーしょ|しんせーしょ|application form|noun|ja_n4_vocab_778.ogg
よーし|よーし|form|noun|ja_n4_vocab_779.ogg
紙切れ|かみきれ|scrap of paper|noun|ja_n4_vocab_780.ogg
メモ|めも|memo|noun|ja_n4_vocab_781.ogg
よてーひょー|よてーひょー|schedule|noun|ja_n4_vocab_782.ogg
じかんひょー|じかんひょー|timetable|noun|ja_n4_vocab_783.ogg
ちずちょー|ちずちょー|atlas|noun|ja_n4_vocab_784.ogg
ろせんず|ろせんず|route map|noun|ja_n4_vocab_785.ogg
乗り換え|のりかえ|transfer|noun|ja_n4_vocab_786.ogg
かいさつ|かいさつ|ticket gate|noun|ja_n4_vocab_787.ogg
こーない|こーない|station grounds|noun|ja_n4_vocab_788.ogg
ホーム|ほーむ|platform|noun|ja_n4_vocab_789.ogg
線路|せんろ|railway track|noun|ja_n4_vocab_790.ogg
ふみきり|ふみきり|railway crossing|noun|ja_n4_vocab_791.ogg
てっきょー|てっきょー|steel bridge|noun|ja_n4_vocab_792.ogg
トンネル|とんねる|tunnel|noun|ja_n4_vocab_793.ogg
道路|どーろ|road|noun|ja_n4_vocab_794.ogg
こーそくどーろ|こーそくどーろ|expressway|noun|ja_n4_vocab_795.ogg
ゆーりょーどーろ|ゆーりょーどーろ|toll road|noun|ja_n4_vocab_796.ogg
国道|こくどー|national highway|noun|ja_n4_vocab_797.ogg
けんどー|けんどー|prefectural road|noun|ja_n4_vocab_798.ogg
しがいち|しがいち|urban area|noun|ja_n4_vocab_799.ogg
ちゅーしんぶ|ちゅーしんぶ|central area|noun|ja_n4_vocab_800.ogg
こーがい|こーがい|suburbs|noun|ja_n4_vocab_801.ogg
じゅーたくがい|じゅーたくがい|residential area|noun|ja_n4_vocab_802.ogg
はんかがい|はんかがい|business district|noun|ja_n4_vocab_803.ogg
こーじょーちたい|こーじょーちたい|industrial area|noun|ja_n4_vocab_804.ogg
ひこーじょー|ひこーじょー|airfield|noun|ja_n4_vocab_805.ogg
かっそーろ|かっそーろ|runway|noun|ja_n4_vocab_806.ogg
ちゅーりんじょー|ちゅーりんじょー|bicycle parking|noun|ja_n4_vocab_807.ogg
ガソリンスタンド|がそりんすたんど|petrol station|noun|ja_n4_vocab_808.ogg
じどーしゃせーびこーじょー|じどーしゃせーびこーじょー|car repair shop|noun|ja_n4_vocab_809.ogg
洗車|せんしゃ|car wash|noun|ja_n4_vocab_810.ogg
めんきょしょー|めんきょしょー|driver's license|noun|ja_n4_vocab_811.ogg
こーつーきそく|こーつーきそく|traffic rules|noun|ja_n4_vocab_812.ogg
ひょーしき|ひょーしき|sign|noun|ja_n4_vocab_813.ogg
信号機|しんごーき|traffic light|noun|ja_n4_vocab_814.ogg
おーだんほどー|おーだんほどー|crosswalk|noun|ja_n4_vocab_815.ogg
歩道|ほどー|sidewalk|noun|ja_n4_vocab_816.ogg
車道|しゃどー|roadway|noun|ja_n4_vocab_817.ogg
じゅーたい|じゅーたい|traffic jam|noun|ja_n4_vocab_818.ogg
いはん|いはん|violation|noun|ja_n4_vocab_819.ogg
ばっきん|ばっきん|fine|noun|ja_n4_vocab_820.ogg
そくど|そくど|speed|noun|ja_n4_vocab_821.ogg
せーげん|せーげん|limit|noun|ja_n4_vocab_822.ogg
そくどせーげん|そくどせーげん|speed limit|noun|ja_n4_vocab_823.ogg
あんぜんうんてん|あんぜんうんてん|safe driving|noun|ja_n4_vocab_824.ogg
うんてんめんきょ|うんてんめんきょ|driving licence|noun|ja_n4_vocab_825.ogg
あつめる|あつめる|to collect|verb|ja_n4_vocab_826.ogg
あつまる|あつまる|to gather|verb|ja_n4_vocab_827.ogg
とどく|とどく|to arrive|verb|ja_n4_vocab_828.ogg
ささえる|ささえる|to support|verb|ja_n4_vocab_829.ogg
しはらう|しはらう|to pay|verb|ja_n4_vocab_830.ogg
ことわる|ことわる|to refuse|verb|ja_n4_vocab_831.ogg
あやまる|あやまる|to apologize|verb|ja_n4_vocab_832.ogg
褒める|ほめる|to praise|verb|ja_n4_vocab_833.ogg
叱る|しかる|to scold|verb|ja_n4_vocab_834.ogg
褒められる|ほめられる|to be praised|verb|ja_n4_vocab_835.ogg
叱られる|しかられる|to be scolded|verb|ja_n4_vocab_836.ogg
いじめる|いじめる|to bully|verb|ja_n4_vocab_837.ogg
たすける|たすける|to help|verb|ja_n4_vocab_838.ogg
たすかる|たすかる|to be saved|verb|ja_n4_vocab_839.ogg
まもる|まもる|to protect|verb|ja_n4_vocab_840.ogg
せめる|せめる|to attack|verb|ja_n4_vocab_841.ogg
ふせぐ|ふせぐ|to prevent|verb|ja_n4_vocab_842.ogg
さける|さける|to avoid|verb|ja_n4_vocab_843.ogg
にげる|にげる|to escape|verb|ja_n4_vocab_844.ogg
かくす|かくす|to hide something|verb|ja_n4_vocab_845.ogg
かくれる|かくれる|to hide oneself|verb|ja_n4_vocab_846.ogg
見つかる|みつかる|to be found|verb|ja_n4_vocab_847.ogg
おれーおいう|おれーおいう|to say thanks|phrase|ja_n4_vocab_848.ogg
おわびする|おわびする|to apologize|phrase|ja_n4_vocab_849.ogg
おいわいする|おいわいする|to celebrate|phrase|ja_n4_vocab_850.ogg
ほーもんする|ほーもんする|to visit|verb|ja_n4_vocab_851.ogg
たずねる|たずねる|to visit|verb|ja_n4_vocab_852.ogg
こたえられる|こたえられる|to be able to answer|verb|ja_n4_vocab_854.ogg
せつめーできる|せつめーできる|to be able to explain|verb|ja_n4_vocab_855.ogg
つたえる|つたえる|to convey|verb|ja_n4_vocab_856.ogg
つたわる|つたわる|to be conveyed|verb|ja_n4_vocab_857.ogg
しらせる|しらせる|to inform|verb|ja_n4_vocab_858.ogg
ほーこくする|ほーこくする|to report|verb|ja_n4_vocab_859.ogg
そーだんする|そーだんする|to consult|verb|ja_n4_vocab_860.ogg
話し合う|はなしあう|to discuss|verb|ja_n4_vocab_861.ogg
いーあらそう|いーあらそう|to argue|verb|ja_n4_vocab_862.ogg
けんかする|けんかする|to quarrel|verb|ja_n4_vocab_863.ogg
なかなおりする|なかなおりする|to make up|verb|ja_n4_vocab_864.ogg
あやまりあう|あやまりあう|to apologize to each other|verb|ja_n4_vocab_865.ogg
ゆるす|ゆるす|to forgive|verb|ja_n4_vocab_866.ogg
期待する|きたいする|to expect|verb|ja_n4_vocab_867.ogg
あきらめる|あきらめる|to give up|verb|ja_n4_vocab_868.ogg
けっしんする|けっしんする|to resolve|verb|ja_n4_vocab_869.ogg
かくごする|かくごする|to prepare oneself|verb|ja_n4_vocab_870.ogg
どりょくする|どりょくする|to make an effort|verb|ja_n4_vocab_871.ogg
がまんする|がまんする|to endure|verb|ja_n4_vocab_872.ogg
しゅーちゅーする|しゅーちゅーする|to concentrate|verb|ja_n4_vocab_873.ogg
気をつける|きおつける|to be careful|verb|ja_n4_vocab_874.ogg
気になる|きになる|to be on one's mind|verb|ja_n4_vocab_875.ogg
気に入る|きにはいる|to like|verb|ja_n4_vocab_876.ogg
すききらいする|すききらいする|to like or dislike|phrase|ja_n4_vocab_877.ogg
きらう|きらう|to dislike|verb|ja_n4_vocab_878.ogg
このむ|このむ|to prefer|verb|ja_n4_vocab_879.ogg
はずかしがる|はずかしがる|to feel shy|verb|ja_n4_vocab_880.ogg
こわがる|こわがる|to be afraid|verb|ja_n4_vocab_881.ogg
おどろく|おどろく|to be surprised|verb|ja_n4_vocab_882.ogg
かなしむ|かなしむ|to be sad|verb|ja_n4_vocab_883.ogg
おこりだす|おこりだす|to get angry|verb|ja_n4_vocab_884.ogg
わらいだす|わらいだす|to burst out laughing|verb|ja_n4_vocab_885.ogg
なきだす|なきだす|to burst into tears|verb|ja_n4_vocab_886.ogg
おちつく|おちつく|to calm down|verb|ja_n4_vocab_887.ogg
あんしんできる|あんしんできる|to be able to relax|verb|ja_n4_vocab_888.ogg
きんちょーする|きんちょーする|to be nervous|verb|ja_n4_vocab_889.ogg
こーふんする|こーふんする|to get excited|verb|ja_n4_vocab_890.ogg
満足する|まんぞくする|to be satisfied|verb|ja_n4_vocab_891.ogg
こーかいする|こーかいする|to regret|verb|ja_n4_vocab_892.ogg
はんせーする|はんせーする|to reflect on|verb|ja_n4_vocab_893.ogg
じまんする|じまんする|to boast|verb|ja_n4_vocab_894.ogg
えんりょする|えんりょする|to hold back|verb|ja_n4_vocab_895.ogg
あまえる|あまえる|to act spoiled|verb|ja_n4_vocab_896.ogg
がんばる|がんばる|to do one's best|verb|ja_n4_vocab_897.ogg
つずく|つずく|to continue|verb|ja_n4_vocab_899.ogg
くらべる|くらべる|to compare|verb|ja_n4_vocab_900.ogg
ちがえる|ちがえる|to mistake|verb|ja_n4_vocab_901.ogg
たしかめる|たしかめる|to confirm|verb|ja_n4_vocab_902.ogg
しらべなおす|しらべなおす|to check again|verb|ja_n4_vocab_903.ogg
治す|なおす|to cure|verb|ja_n4_vocab_905.ogg
ふやす|ふやす|to increase|verb|ja_n4_vocab_906.ogg
へらす|へらす|to decrease|verb|ja_n4_vocab_907.ogg
上げる|あげる|to raise|verb|ja_n4_vocab_908.ogg
下げる|さげる|to lower|verb|ja_n4_vocab_909.ogg
すすむ|すすむ|to advance|verb|ja_n4_vocab_910.ogg
すすめる|すすめる|to advance something|verb|ja_n4_vocab_911.ogg
遅らせる|おくらせる|to delay|verb|ja_n4_vocab_912.ogg
間に合わせる|まにあわせる|to make it in time|verb|ja_n4_vocab_913.ogg
いそがせる|いそがせる|to rush someone|verb|ja_n4_vocab_914.ogg
休ませる|やすませる|to let someone rest|verb|ja_n4_vocab_915.ogg
働かせる|はたらかせる|to make someone work|verb|ja_n4_vocab_916.ogg
たのむ|たのむ|to request|verb|ja_n4_vocab_917.ogg
たのまれる|たのまれる|to be asked|verb|ja_n4_vocab_918.ogg
めーれーする|めーれーする|to order|verb|ja_n4_vocab_919.ogg
きんしする|きんしする|to prohibit|verb|ja_n4_vocab_920.ogg
きょかする|きょかする|to permit|verb|ja_n4_vocab_921.ogg
きそくおまもる|きそくおまもる|to follow rules|phrase|ja_n4_vocab_922.ogg
もんくおいう|もんくおいう|to complain|phrase|ja_n4_vocab_923.ogg
くじょーおいう|くじょーおいう|to complain|phrase|ja_n4_vocab_924.ogg
お願いする|おねがいする|to request|phrase|ja_n4_vocab_925.ogg
てーあんする|てーあんする|to propose|verb|ja_n4_vocab_927.ogg
はんたいする|はんたいする|to oppose|verb|ja_n4_vocab_928.ogg
さんせーする|さんせーする|to agree|verb|ja_n4_vocab_929.ogg
出席する|しゅっせきする|to attend|verb|ja_n4_vocab_930.ogg
けっせきする|けっせきする|to be absent|verb|ja_n4_vocab_931.ogg
さんかできる|さんかできる|to be able to participate|verb|ja_n4_vocab_932.ogg
申し込む|もーしこむ|to apply|verb|ja_n4_vocab_933.ogg
おーぼする|おーぼする|to apply|verb|ja_n4_vocab_934.ogg
とーろくする|とーろくする|to register|verb|ja_n4_vocab_935.ogg
キャンセルする|きゃんせるする|to cancel|verb|ja_n4_vocab_936.ogg
へんこーする|へんこーする|to change|verb|ja_n4_vocab_937.ogg
えんきする|えんきする|to postpone|verb|ja_n4_vocab_938.ogg
中止する|ちゅーしする|to cancel|verb|ja_n4_vocab_939.ogg
閉じる|とじる|to close|verb|ja_n4_vocab_940.ogg
つく|つく|to turn on|verb|ja_n4_vocab_941.ogg
きえる|きえる|to disappear|verb|ja_n4_vocab_942.ogg
つながる|つながる|to connect|verb|ja_n4_vocab_943.ogg
折る|おる|to fold|verb|ja_n4_vocab_944.ogg
やぶる|やぶる|to tear|verb|ja_n4_vocab_945.ogg
やぶれる|やぶれる|to tear|verb|ja_n4_vocab_946.ogg
片づける|かたずける|to tidy up|verb|ja_n4_vocab_947.ogg
片づく|かたずく|to be tidied up|verb|ja_n4_vocab_948.ogg
ならべる|ならべる|to line up|verb|ja_n4_vocab_949.ogg
ならぶ|ならぶ|to stand in line|verb|ja_n4_vocab_950.ogg
かさねる|かさねる|to pile up|verb|ja_n4_vocab_951.ogg
かさなる|かさなる|to overlap|verb|ja_n4_vocab_952.ogg
とく|とく|to untie|verb|ja_n4_vocab_953.ogg
引っぱる|ひっぱる|to pull hard|verb|ja_n4_vocab_954.ogg
折り返す|おりかえす|to turn back|verb|ja_n4_vocab_955.ogg
曲げる|まげる|to bend|verb|ja_n4_vocab_956.ogg
のばす|のばす|to stretch|verb|ja_n4_vocab_957.ogg
のびる|のびる|to grow|verb|ja_n4_vocab_958.ogg
ちじむ|ちじむ|to shrink|verb|ja_n4_vocab_959.ogg
広げる|ひろげる|to spread|verb|ja_n4_vocab_960.ogg
広がる|ひろがる|to spread out|verb|ja_n4_vocab_961.ogg
狭める|せばめる|to narrow|verb|ja_n4_vocab_962.ogg
そだてる|そだてる|to raise|verb|ja_n4_vocab_963.ogg
選ぶ|えらぶ|to choose|verb|ja_n4_vocab_964.ogg
選べる|えらべる|to be able to choose|verb|ja_n4_vocab_965.ogg
きまる|きまる|to be decided|verb|ja_n4_vocab_966.ogg
まよう|まよう|to hesitate|verb|ja_n4_vocab_967.ogg
まよわせる|まよわせる|to confuse|verb|ja_n4_vocab_968.ogg
こまる|こまる|to be troubled|verb|ja_n4_vocab_969.ogg
こまらせる|こまらせる|to cause trouble|verb|ja_n4_vocab_970.ogg
たすけあう|たすけあう|to help each other|verb|ja_n4_vocab_971.ogg
きょーりょくする|きょーりょくする|to cooperate|verb|ja_n4_vocab_972.ogg
きょーそーする|きょーそーする|to compete|verb|ja_n4_vocab_973.ogg
かつ|かつ|to win|verb|ja_n4_vocab_974.ogg
まける|まける|to lose|verb|ja_n4_vocab_975.ogg
引き分ける|ひきわける|to draw|verb|ja_n4_vocab_976.ogg
試す|ためす|to try|verb|ja_n4_vocab_977.ogg
ちょーせんする|ちょーせんする|to challenge|verb|ja_n4_vocab_978.ogg
せーこーする|せーこーする|to succeed|verb|ja_n4_vocab_979.ogg
しっぱいする|しっぱいする|to fail|verb|ja_n4_vocab_980.ogg
なれる|なれる|to get used to|verb|ja_n4_vocab_981.ogg
しゅーかんにする|しゅーかんにする|to make a habit|phrase|ja_n4_vocab_982.ogg
れんしゅーできる|れんしゅーできる|to be able to practice|verb|ja_n4_vocab_983.ogg
上手になる|じょーずになる|to become good at|phrase|ja_n4_vocab_984.ogg
下手になる|へたになる|to become bad at|phrase|ja_n4_vocab_985.ogg
めずらしー|めずらしー|rare|adj|ja_n4_vocab_986.ogg
くわしー|くわしー|detailed|adj|ja_n4_vocab_987.ogg
ただしー|ただしー|correct|adj|ja_n4_vocab_988.ogg
なつかしー|なつかしー|nostalgic|adj|ja_n4_vocab_989.ogg
はずかしー|はずかしー|embarrassing|adj|ja_n4_vocab_990.ogg
すばらしー|すばらしー|wonderful|adj|ja_n4_vocab_991.ogg
はげしー|はげしー|violent|adj|ja_n4_vocab_992.ogg
忙しい|いそがしー|busy|adj|ja_n4_vocab_993.ogg
空しい|むなしー|empty|adj|ja_n4_vocab_994.ogg
くやしー|くやしー|vexing|adj|ja_n4_vocab_995.ogg
うらやましー|うらやましー|envious|adj|ja_n4_vocab_996.ogg
おそろしー|おそろしー|frightening|adj|ja_n4_vocab_997.ogg
あやしー|あやしー|suspicious|adj|ja_n4_vocab_998.ogg
くるしー|くるしー|painful|adj|ja_n4_vocab_999.ogg
にがい|にがい|bitter|adj|ja_n4_vocab_1000.ogg
あまい|あまい|sweet|adj|ja_n4_vocab_1001.ogg
辛い|つらい|spicy|adj|ja_n4_vocab_1002.ogg
しおからい|しおからい|salty|adj|ja_n4_vocab_1003.ogg
すっぱい|すっぱい|sour|adj|ja_n4_vocab_1004.ogg
うすい|うすい|thin or weak|adj|ja_n4_vocab_1005.ogg
こい|こい|strong or dark|adj|ja_n4_vocab_1007.ogg
かたい|かたい|hard|adj|ja_n4_vocab_1008.ogg
やわらかい|やわらかい|soft|adj|ja_n4_vocab_1009.ogg
なめらか|なめらか|smooth|adj|ja_n4_vocab_1010.ogg
たしか|たしか|certain|adj|ja_n4_vocab_1011.ogg
ふたしか|ふたしか|uncertain|adj|ja_n4_vocab_1012.ogg
ふつー|ふつー|ordinary|adj|ja_n4_vocab_1013.ogg
ふくざつ|ふくざつ|complicated|adj|ja_n4_vocab_1014.ogg
ぐたいてき|ぐたいてき|concrete|adj|ja_n4_vocab_1016.ogg
ちゅーしょーてき|ちゅーしょーてき|abstract|adj|ja_n4_vocab_1017.ogg
いっぱんてき|いっぱんてき|general|adj|ja_n4_vocab_1018.ogg
こじんてき|こじんてき|personal|adj|ja_n4_vocab_1019.ogg
しゃかいてき|しゃかいてき|social|adj|ja_n4_vocab_1020.ogg
せーじてき|せーじてき|political|adj|ja_n4_vocab_1021.ogg
けーざいてき|けーざいてき|economic|adj|ja_n4_vocab_1022.ogg
ぶんかてき|ぶんかてき|cultural|adj|ja_n4_vocab_1023.ogg
こくさいてき|こくさいてき|international|adj|ja_n4_vocab_1024.ogg
せっきょくてき|せっきょくてき|positive|adj|ja_n4_vocab_1025.ogg
しょーきょくてき|しょーきょくてき|negative|adj|ja_n4_vocab_1026.ogg
だいたん|だいたん|bold|adj|ja_n4_vocab_1028.ogg
てーねー|てーねー|polite|adj|ja_n4_vocab_1029.ogg
しつれー|しつれー|rude|adj|ja_n4_vocab_1030.ogg
げんかく|げんかく|strict|adj|ja_n4_vocab_1031.ogg
しょーじき|しょーじき|honest|adj|ja_n4_vocab_1032.ogg
うそつき|うそつき|liar|noun|ja_n4_vocab_1033.ogg
まじめ|まじめ|serious|adj|ja_n4_vocab_1034.ogg
ねっしん|ねっしん|enthusiastic|adj|ja_n4_vocab_1035.ogg
いっしょーけんめー|いっしょーけんめー|hard-working|adj|ja_n4_vocab_1036.ogg
なまけもの|なまけもの|lazy person|noun|ja_n4_vocab_1037.ogg
かって|かって|arbitrary|adj|ja_n4_vocab_1038.ogg
わがまま|わがまま|selfish|adj|ja_n4_vocab_1039.ogg
すなお|すなお|obedient|adj|ja_n4_vocab_1040.ogg
がんこ|がんこ|stubborn|adj|ja_n4_vocab_1041.ogg
冷静|れーせー|calm|adj|ja_n4_vocab_1042.ogg
こーふん|こーふん|excited|adj|ja_n4_vocab_1043.ogg
きんちょー|きんちょー|tense|adj|ja_n4_vocab_1044.ogg
がく|がく|comfortable|adj|ja_n4_vocab_1045.ogg
たいくつ|たいくつ|boring|adj|ja_n4_vocab_1046.ogg
おかしー|おかしー|funny|adj|ja_n4_vocab_1047.ogg
へん|へん|strange|adj|ja_n4_vocab_1048.ogg
きみょー|きみょー|strange|adj|ja_n4_vocab_1049.ogg
ばちがい|ばちがい|out of place|adj|ja_n4_vocab_1050.ogg
てきとー|てきとー|suitable|adj|ja_n4_vocab_1051.ogg
かいてき|かいてき|comfortable|adj|ja_n4_vocab_1052.ogg
しんこく|しんこく|serious|adj|ja_n4_vocab_1053.ogg
じゅーだい|じゅーだい|important|adj|ja_n4_vocab_1054.ogg
じゅーよー|じゅーよー|important|adj|ja_n4_vocab_1055.ogg
ふよー|ふよー|unnecessary|adj|ja_n4_vocab_1056.ogg
むり|むり|impossible|adj|ja_n4_vocab_1057.ogg
かのー|かのー|possible|adj|ja_n4_vocab_1058.ogg
ふかのー|ふかのー|impossible|adj|ja_n4_vocab_1059.ogg
ひとしー|ひとしー|equal|adj|ja_n4_vocab_1060.ogg
ことなる|ことなる|to differ|verb|ja_n4_vocab_1061.ogg
くらべものにならない|くらべものにならない|incomparable|phrase|ja_n4_vocab_1062.ogg
たびたび|たびたび|often|adv|ja_n4_vocab_1063.ogg
しばしば|しばしば|often|adv|ja_n4_vocab_1064.ogg
めったに|めったに|rarely|adv|ja_n4_vocab_1065.ogg
ほとんど|ほとんど|almost|adv|ja_n4_vocab_1066.ogg
ひじょーに|ひじょーに|very|adv|ja_n4_vocab_1068.ogg
かなり|かなり|fairly|adv|ja_n4_vocab_1069.ogg
ずいぶん|ずいぶん|considerably|adv|ja_n4_vocab_1070.ogg
だいぶ|だいぶ|considerably|adv|ja_n4_vocab_1071.ogg
なるべく|なるべく|as much as possible|adv|ja_n4_vocab_1072.ogg
できるだけ|できるだけ|as much as possible|adv|ja_n4_vocab_1073.ogg
ぜひ|ぜひ|by all means|adv|ja_n4_vocab_1074.ogg
おそらく|おそらく|probably|adv|ja_n4_vocab_1075.ogg
さすが|さすが|as expected|adv|ja_n4_vocab_1076.ogg
じつわ|じつわ|actually|adv|ja_n4_vocab_1077.ogg
じつに|じつに|really|adv|ja_n4_vocab_1078.ogg
たしかに|たしかに|certainly|adv|ja_n4_vocab_1079.ogg
ぜったいに|ぜったいに|absolutely|adv|ja_n4_vocab_1080.ogg
それほど|それほど|not so much|adv|ja_n4_vocab_1081.ogg
ちっとも|ちっとも|not at all|adv|ja_n4_vocab_1082.ogg
ふつーわ|ふつーわ|normally|adv|ja_n4_vocab_1083.ogg
ふだん|ふだん|usually|adv|ja_n4_vocab_1084.ogg
いつまでも|いつまでも|forever|adv|ja_n4_vocab_1085.ogg
今でも|いまでも|still|adv|ja_n4_vocab_1086.ogg
もうすぐ|もーすぐ|soon|adv|ja_n4_vocab_1087.ogg
まもなく|まもなく|soon|adv|ja_n4_vocab_1088.ogg
やがて|やがて|before long|adv|ja_n4_vocab_1089.ogg
そのうち|そのうち|before long|adv|ja_n4_vocab_1090.ogg
のんびり|のんびり|relaxedly|adv|ja_n4_vocab_1091.ogg
いそいで|いそいで|quickly|adv|ja_n4_vocab_1092.ogg
すぐに|すぐに|immediately|adv|ja_n4_vocab_1093.ogg
ただちに|ただちに|immediately|adv|ja_n4_vocab_1094.ogg
いきなり|いきなり|suddenly|adv|ja_n4_vocab_1095.ogg
少しずつ|すこしずつ|little by little|adv|ja_n4_vocab_1096.ogg
しだいに|しだいに|gradually|adv|ja_n4_vocab_1097.ogg
ようやく|よーやく|finally|adv|ja_n4_vocab_1098.ogg
とうとう|とーとー|finally|adv|ja_n4_vocab_1099.ogg
ついに|ついに|finally|adv|ja_n4_vocab_1100.ogg
やっと|やっと|at last|adv|ja_n4_vocab_1101.ogg
にどと|にどと|never again|adv|ja_n4_vocab_1102.ogg
ふたたび|ふたたび|again|adv|ja_n4_vocab_1103.ogg
くりかえし|くりかえし|repeatedly|adv|ja_n4_vocab_1104.ogg
なんども|なんども|many times|adv|ja_n4_vocab_1105.ogg
なんかいも|なんかいも|many times|adv|ja_n4_vocab_1106.ogg
たまたま|たまたま|by chance|adv|ja_n4_vocab_1108.ogg
ぐーぜん|ぐーぜん|by chance|adv|ja_n4_vocab_1109.ogg
わざと|わざと|on purpose|adv|ja_n4_vocab_1110.ogg
こいに|こいに|deliberately|adv|ja_n4_vocab_1111.ogg
うっかり|うっかり|carelessly|adv|ja_n4_vocab_1112.ogg
思わず|おもわず|unintentionally|adv|ja_n4_vocab_1113.ogg
つい|つい|accidentally|adv|ja_n4_vocab_1114.ogg
まちがえて|まちがえて|by mistake|adv|ja_n4_vocab_1115.ogg
ただしく|ただしく|correctly|adv|ja_n4_vocab_1116.ogg
上手に|じょーずに|skillfully|adv|ja_n4_vocab_1117.ogg
うまく|うまく|well|adv|ja_n4_vocab_1118.ogg
下手に|へたに|poorly|adv|ja_n4_vocab_1119.ogg
きちんと|きちんと|properly|adv|ja_n4_vocab_1120.ogg
ちゃんと|ちゃんと|properly|adv|ja_n4_vocab_1121.ogg
たいして|たいして|not much|adv|ja_n4_vocab_1124.ogg
なるたけ|なるたけ|as much as possible|adv|ja_n4_vocab_1125.ogg
できるかぎり|できるかぎり|as far as possible|adv|ja_n4_vocab_1126.ogg
そのまま|そのまま|as it is|adv|ja_n4_vocab_1127.ogg
そのうちに|そのうちに|before long|adv|ja_n4_vocab_1128.ogg
それから|それから|after that|conj|ja_n4_vocab_1129.ogg
それでは|それでわ|well then|conj|ja_n4_vocab_1130.ogg
ところで|ところで|by the way|conj|ja_n4_vocab_1131.ogg
しかし|しかし|however|conj|ja_n4_vocab_1132.ogg
けれども|けれども|however|conj|ja_n4_vocab_1133.ogg
だが|だが|but|conj|ja_n4_vocab_1134.ogg
でも|でも|but|conj|ja_n4_vocab_1135.ogg
ところが|ところが|however|conj|ja_n4_vocab_1136.ogg
それなのに|それなのに|nevertheless|conj|ja_n4_vocab_1137.ogg
だから|だから|so|conj|ja_n4_vocab_1138.ogg
ですから|ですから|therefore|conj|ja_n4_vocab_1139.ogg
したがって|したがって|therefore|conj|ja_n4_vocab_1140.ogg
そのため|そのため|for that reason|conj|ja_n4_vocab_1141.ogg
また|また|also|conj|ja_n4_vocab_1142.ogg
さらに|さらに|furthermore|conj|ja_n4_vocab_1143.ogg
そのうえ|そのうえ|moreover|conj|ja_n4_vocab_1144.ogg
それに|それに|besides|conj|ja_n4_vocab_1145.ogg
つまり|つまり|that is|conj|ja_n4_vocab_1146.ogg
すなわち|すなわち|namely|conj|ja_n4_vocab_1147.ogg
たとえば|たとえば|for example|conj|ja_n4_vocab_1148.ogg
および|および|and|conj|ja_n4_vocab_1150.ogg
または|またわ|or|conj|ja_n4_vocab_1151.ogg
もしくは|もしくわ|or|conj|ja_n4_vocab_1152.ogg
ないしは|ないしわ|or|conj|ja_n4_vocab_1153.ogg
というのは|とゆーのわ|because|conj|ja_n4_vocab_1154.ogg
なぜなら|なぜなら|because|conj|ja_n4_vocab_1155.ogg
それなら|それなら|in that case|conj|ja_n4_vocab_1156.ogg
それならば|それならば|in that case|conj|ja_n4_vocab_1157.ogg
では|でわ|then|conj|ja_n4_vocab_1158.ogg
じゃあ|じゃー|well then|conj|ja_n4_vocab_1159.ogg
それで|それで|and so|conj|ja_n4_vocab_1160.ogg
そこで|そこで|so there|conj|ja_n4_vocab_1161.ogg
ようするに|よーするに|in short|conj|ja_n4_vocab_1162.ogg
よーするに|よーするに|in short|conj|ja_n4_vocab_1163.ogg
けっきょく|けっきょく|after all|adv|ja_n4_vocab_1164.ogg
    """.trimIndent().lines().map { line ->
        val p = line.split('|')
        ScopeWord(p[0], p[1], p[2], p[3], p[4])
    }

    internal val FIRST_ORDER = mapOf(
        28 to 2, 29 to 2, 40 to 3, 41 to 3, 42 to 3, 43 to 4,
        44 to 3, 45 to 3, 46 to 3, 47 to 4,
    )

    val payloads: List<ReadingUnitPayload> by lazy {
        var lessonId = 10000
        var challengeId = 440_000_000
        var optionId = 1_100_000_000
        val units = listOf(28, 29, 40, 41, 42, 43, 44, 45, 46, 47)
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
