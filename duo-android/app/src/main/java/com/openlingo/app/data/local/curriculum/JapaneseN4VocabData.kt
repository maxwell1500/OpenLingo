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
文化|ぶんか|culture|noun|ja_n4_vocab_0.ogg
文学|ぶんがく|literature|noun|ja_n4_vocab_1.ogg
芸術|げーじゅつ|art|noun|ja_n4_vocab_2.ogg
音楽|おんがく|music|noun|ja_n4_vocab_3.ogg
コンサート|こんさーと|concert|noun|ja_n4_vocab_4.ogg
展覧会|てんらんかい|exhibition|noun|ja_n4_vocab_5.ogg
芝居|しばい|play|noun|ja_n4_vocab_6.ogg
舞台|ぶたい|stage|noun|ja_n4_vocab_7.ogg
歌手|かしゅ|singer|noun|ja_n4_vocab_8.ogg
俳優|はいゆー|actor|noun|ja_n4_vocab_9.ogg
画家|がか|painter|noun|ja_n4_vocab_10.ogg
作家|さっか|writer|noun|ja_n4_vocab_11.ogg
記者|きしゃ|journalist|noun|ja_n4_vocab_12.ogg
新聞社|しんぶんしゃ|newspaper company|noun|ja_n4_vocab_13.ogg
雑誌社|ざっししゃ|magazine company|noun|ja_n4_vocab_14.ogg
出版社|しゅっぱんしゃ|publisher|noun|ja_n4_vocab_15.ogg
放送局|ほーそーきょく|broadcasting station|noun|ja_n4_vocab_16.ogg
研究所|けんきゅーしょ|research institute|noun|ja_n4_vocab_17.ogg
実験|じっけん|experiment|noun|ja_n4_vocab_18.ogg
研究|けんきゅー|research|noun|ja_n4_vocab_19.ogg
科学|かがく|science|noun|ja_n4_vocab_20.ogg
数学|すーがく|mathematics|noun|ja_n4_vocab_21.ogg
物理|ぶつり|physics|noun|ja_n4_vocab_22.ogg
化学|かがく|chemistry|noun|ja_n4_vocab_23.ogg
生物|せーぶつ|biology|noun|ja_n4_vocab_24.ogg
地理|ちり|geography|noun|ja_n4_vocab_25.ogg
歴史|れきし|history|noun|ja_n4_vocab_26.ogg
政治|せーじ|politics|noun|ja_n4_vocab_27.ogg
経済|けーざい|economy|noun|ja_n4_vocab_28.ogg
社会|しゃかい|society|noun|ja_n4_vocab_29.ogg
世界|せかい|world|noun|ja_n4_vocab_30.ogg
国際|こくさい|international|noun|ja_n4_vocab_31.ogg
平和|へーわ|peace|noun|ja_n4_vocab_32.ogg
戦争|せんそー|war|noun|ja_n4_vocab_33.ogg
問題|もんだい|problem|noun|ja_n4_vocab_34.ogg
理由|りゆー|reason|noun|ja_n4_vocab_35.ogg
原因|げんいん|cause|noun|ja_n4_vocab_36.ogg
結果|けっか|result|noun|ja_n4_vocab_37.ogg
目的|もくてき|purpose|noun|ja_n4_vocab_38.ogg
方法|ほーほー|method|noun|ja_n4_vocab_39.ogg
意見|いけん|opinion|noun|ja_n4_vocab_40.ogg
考え|かんがえ|idea|noun|ja_n4_vocab_41.ogg
意味|いみ|meaning|noun|ja_n4_vocab_42.ogg
説明|せつめー|explanation|noun|ja_n4_vocab_43.ogg
情報|じょーほー|information|noun|ja_n4_vocab_44.ogg
知識|ちしき|knowledge|noun|ja_n4_vocab_45.ogg
経験|けーけん|experience|noun|ja_n4_vocab_46.ogg
技術|ぎじゅつ|technique|noun|ja_n4_vocab_47.ogg
能力|のーりょく|ability|noun|ja_n4_vocab_48.ogg
努力|どりょく|effort|noun|ja_n4_vocab_49.ogg
練習|れんしゅー|practice|noun|ja_n4_vocab_50.ogg
復習|ふくしゅー|review|noun|ja_n4_vocab_51.ogg
予習|よしゅー|preparation|noun|ja_n4_vocab_52.ogg
授業|じゅぎょー|class|noun|ja_n4_vocab_53.ogg
試験|しけん|exam|noun|ja_n4_vocab_54.ogg
テスト|てすと|test|noun|ja_n4_vocab_55.ogg
宿題|しゅくだい|homework|noun|ja_n4_vocab_56.ogg
課題|かだい|assignment|noun|ja_n4_vocab_57.ogg
成績|せーせき|grade|noun|ja_n4_vocab_58.ogg
合格|ごーかく|passing an exam|noun|ja_n4_vocab_59.ogg
不合格|ふごーかく|failure|noun|ja_n4_vocab_60.ogg
入学|にゅーがく|entrance to school|noun|ja_n4_vocab_61.ogg
卒業|そつぎょー|graduation|noun|ja_n4_vocab_62.ogg
進学|しんがく|advancing to higher school|noun|ja_n4_vocab_63.ogg
留学|りゅーがく|study abroad|noun|ja_n4_vocab_64.ogg
奨学金|しょーがくきん|scholarship|noun|ja_n4_vocab_65.ogg
生徒|せーと|pupil|noun|ja_n4_vocab_66.ogg
教授|きょーじゅ|professor|noun|ja_n4_vocab_67.ogg
講師|こーし|lecturer|noun|ja_n4_vocab_68.ogg
校長|こーちょー|principal|noun|ja_n4_vocab_69.ogg
学科|がっか|subject|noun|ja_n4_vocab_70.ogg
科目|かもく|subject|noun|ja_n4_vocab_71.ogg
専門|せんもん|specialty|noun|ja_n4_vocab_72.ogg
研究費|けんきゅーひ|research budget|noun|ja_n4_vocab_73.ogg
校庭|こーてー|schoolyard|noun|ja_n4_vocab_74.ogg
寮|りょー|dormitory|noun|ja_n4_vocab_75.ogg
図書室|としょしつ|library room|noun|ja_n4_vocab_76.ogg
資料|しりょー|materials|noun|ja_n4_vocab_77.ogg
辞典|じてん|dictionary|noun|ja_n4_vocab_78.ogg
単語|たんご|word|noun|ja_n4_vocab_79.ogg
文法|ぶんぽー|grammar|noun|ja_n4_vocab_80.ogg
発音|はつおん|pronunciation|noun|ja_n4_vocab_81.ogg
会話|かいわ|conversation|noun|ja_n4_vocab_82.ogg
作文|さくぶん|composition|noun|ja_n4_vocab_83.ogg
日記|にっき|diary|noun|ja_n4_vocab_84.ogg
小包|こずつみ|parcel|noun|ja_n4_vocab_85.ogg
郵便|ゆーびん|mail|noun|ja_n4_vocab_86.ogg
郵便番号|ゆーびんばんごー|postal code|noun|ja_n4_vocab_87.ogg
住所|じゅーしょ|address|noun|ja_n4_vocab_88.ogg
電話番号|でんわばんごー|phone number|noun|ja_n4_vocab_89.ogg
番号|ばんごー|number|noun|ja_n4_vocab_90.ogg
予約|よやく|reservation|noun|ja_n4_vocab_91.ogg
約束|やくそく|promise|noun|ja_n4_vocab_92.ogg
連絡|れんらく|contact|noun|ja_n4_vocab_93.ogg
報告|ほーこく|report|noun|ja_n4_vocab_94.ogg
相談|そーだん|consultation|noun|ja_n4_vocab_95.ogg
話|はなし|story|noun|ja_n4_vocab_96.ogg
噂|うわさ|rumour|noun|ja_n4_vocab_97.ogg
秘密|ひみつ|secret|noun|ja_n4_vocab_98.ogg
冗談|じょーだん|joke|noun|ja_n4_vocab_99.ogg
趣味|しゅみ|hobby|noun|ja_n4_vocab_100.ogg
特技|とくぎ|skill|noun|ja_n4_vocab_101.ogg
自慢|じまん|pride|noun|ja_n4_vocab_102.ogg
遠慮|えんりょ|reserve|noun|ja_n4_vocab_103.ogg
我慢|がまん|endurance|noun|ja_n4_vocab_104.ogg
心配|しんぱい|worry|noun|ja_n4_vocab_105.ogg
安心|あんしん|relief|noun|ja_n4_vocab_106.ogg
期待|きたい|expectation|noun|ja_n4_vocab_107.ogg
希望|きぼー|hope|noun|ja_n4_vocab_108.ogg
夢|ゆめ|dream|noun|ja_n4_vocab_109.ogg
目標|もくひょー|goal|noun|ja_n4_vocab_110.ogg
計画|けーかく|plan|noun|ja_n4_vocab_111.ogg
予定|よてー|schedule|noun|ja_n4_vocab_112.ogg
準備|じゅんび|preparation|noun|ja_n4_vocab_113.ogg
用意|よーい|arrangement|noun|ja_n4_vocab_114.ogg
用意周到|よーいしゅーとー|careful preparation|phrase|ja_n4_vocab_115.ogg
用事|よーじ|errand|noun|ja_n4_vocab_116.ogg
仕事|しごと|work|noun|ja_n4_vocab_117.ogg
職業|しょくぎょー|occupation|noun|ja_n4_vocab_118.ogg
会議|かいぎ|meeting|noun|ja_n4_vocab_119.ogg
会社|かいしゃ|company|noun|ja_n4_vocab_120.ogg
役所|やくしょ|government office|noun|ja_n4_vocab_121.ogg
役人|やくにん|official|noun|ja_n4_vocab_122.ogg
事務所|じむしょ|office|noun|ja_n4_vocab_123.ogg
工場|こーじょー|factory|noun|ja_n4_vocab_124.ogg
倉庫|そーこ|warehouse|noun|ja_n4_vocab_125.ogg
機械|きかい|machine|noun|ja_n4_vocab_126.ogg
器具|きぐ|instrument|noun|ja_n4_vocab_127.ogg
部品|ぶひん|part|noun|ja_n4_vocab_128.ogg
製品|せーひん|product|noun|ja_n4_vocab_129.ogg
商品|しょーひん|goods|noun|ja_n4_vocab_130.ogg
材料|ざいりょー|material|noun|ja_n4_vocab_131.ogg
原料|げんりょー|raw material|noun|ja_n4_vocab_132.ogg
産業|さんぎょー|industry|noun|ja_n4_vocab_133.ogg
工業|こーぎょー|manufacturing|noun|ja_n4_vocab_134.ogg
農業|のーぎょー|agriculture|noun|ja_n4_vocab_135.ogg
商業|しょーぎょー|commerce|noun|ja_n4_vocab_136.ogg
貿易|ぼーえき|trade|noun|ja_n4_vocab_137.ogg
輸出|ゆしゅつ|export|noun|ja_n4_vocab_138.ogg
輸入|ゆにゅー|import|noun|ja_n4_vocab_139.ogg
税|ぜー|tax|noun|ja_n4_vocab_140.ogg
税金|ぜーきん|tax|noun|ja_n4_vocab_141.ogg
給料|きゅーりょー|salary|noun|ja_n4_vocab_142.ogg
賃金|ちんぎん|wages|noun|ja_n4_vocab_143.ogg
費用|ひよー|expense|noun|ja_n4_vocab_144.ogg
料金|りょーきん|fee|noun|ja_n4_vocab_145.ogg
入場料|にゅーじょーりょー|admission fee|noun|ja_n4_vocab_146.ogg
料金所|りょーきんしょ|toll gate|noun|ja_n4_vocab_147.ogg
お釣り|おつり|change|noun|ja_n4_vocab_148.ogg
割引|わりびき|discount|noun|ja_n4_vocab_149.ogg
値引き|ねびき|price reduction|noun|ja_n4_vocab_150.ogg
セール|せーる|sale|noun|ja_n4_vocab_151.ogg
品切れ|しなぎれ|out of stock|noun|ja_n4_vocab_152.ogg
在庫|ざいこ|stock|noun|ja_n4_vocab_153.ogg
注文|ちゅーもん|order|noun|ja_n4_vocab_154.ogg
客|きゃく|customer|noun|ja_n4_vocab_155.ogg
商人|しょーにん|merchant|noun|ja_n4_vocab_156.ogg
商売|しょーばい|business|noun|ja_n4_vocab_157.ogg
売り場|うりば|sales floor|noun|ja_n4_vocab_158.ogg
レジ|れじ|register|noun|ja_n4_vocab_159.ogg
袋|ふくろ|bag|noun|ja_n4_vocab_160.ogg
レシート|れしーと|receipt|noun|ja_n4_vocab_161.ogg
領収書|りょーしゅーしょ|receipt|noun|ja_n4_vocab_162.ogg
小銭|こぜに|small change|noun|ja_n4_vocab_163.ogg
両替|りょーがえ|money exchange|noun|ja_n4_vocab_164.ogg
貯金|ちょきん|savings|noun|ja_n4_vocab_165.ogg
預金|よきん|deposit|noun|ja_n4_vocab_166.ogg
口座|こーざ|account|noun|ja_n4_vocab_167.ogg
キャッシュカード|きゃっしゅかーど|cash card|noun|ja_n4_vocab_168.ogg
暗証番号|あんしょーばんごー|PIN number|noun|ja_n4_vocab_169.ogg
送金|そーきん|remittance|noun|ja_n4_vocab_170.ogg
運賃|うんちん|fare|noun|ja_n4_vocab_171.ogg
切符売り場|きっぷうりば|ticket office|noun|ja_n4_vocab_172.ogg
改札口|かいさつくち|ticket gate|noun|ja_n4_vocab_173.ogg
乗車券|じょーしゃけん|passenger ticket|noun|ja_n4_vocab_174.ogg
乗り場|のりば|boarding place|noun|ja_n4_vocab_175.ogg
停車場|てーしゃじょー|stopping place|noun|ja_n4_vocab_176.ogg
発車|はっしゃ|departure|noun|ja_n4_vocab_177.ogg
到着|とーちゃく|arrival|noun|ja_n4_vocab_178.ogg
出発|しゅっぱつ|departure|noun|ja_n4_vocab_179.ogg
時間割|じかんわり|timetable|noun|ja_n4_vocab_180.ogg
目覚まし時計|めざましとけー|alarm clock|noun|ja_n4_vocab_181.ogg
日付|ひずけ|date|noun|ja_n4_vocab_182.ogg
平日|へーじつ|weekday|noun|ja_n4_vocab_183.ogg
休日|きゅーじつ|holiday|noun|ja_n4_vocab_184.ogg
祝日|しゅくじつ|national holiday|noun|ja_n4_vocab_185.ogg
祭り|まつり|festival|noun|ja_n4_vocab_186.ogg
花見|はなみ|cherry blossom viewing|noun|ja_n4_vocab_187.ogg
正月|しょーがつ|New Year|noun|ja_n4_vocab_188.ogg
元日|がんじつ|New Year's Day|noun|ja_n4_vocab_189.ogg
大晦日|おーみそか|New Year's Eve|noun|ja_n4_vocab_190.ogg
誕生|たんじょー|birth|noun|ja_n4_vocab_191.ogg
結婚|けっこん|marriage|noun|ja_n4_vocab_192.ogg
離婚|りこん|divorce|noun|ja_n4_vocab_193.ogg
葬式|そーしき|funeral|noun|ja_n4_vocab_194.ogg
式|しき|ceremony|noun|ja_n4_vocab_195.ogg
卒業式|そつぎょーしき|graduation ceremony|noun|ja_n4_vocab_196.ogg
入学式|にゅーがくしき|entrance ceremony|noun|ja_n4_vocab_197.ogg
会合|かいごー|meeting|noun|ja_n4_vocab_198.ogg
集まり|あつまり|gathering|noun|ja_n4_vocab_199.ogg
パーティー|ぱーてぃー|party|noun|ja_n4_vocab_200.ogg
歓迎|かんげー|welcome|noun|ja_n4_vocab_201.ogg
送別|そーべつ|farewell|noun|ja_n4_vocab_202.ogg
挨拶|あいさつ|greeting|noun|ja_n4_vocab_203.ogg
返事|へんじ|reply|noun|ja_n4_vocab_204.ogg
質問|しつもん|question|noun|ja_n4_vocab_205.ogg
答え|こたえ|answer|noun|ja_n4_vocab_206.ogg
説明書|せつめーしょ|manual|noun|ja_n4_vocab_207.ogg
案内|あんない|guidance|noun|ja_n4_vocab_208.ogg
方位|かたくらい|compass direction|noun|ja_n4_vocab_209.ogg
方向|ほーこー|direction|noun|ja_n4_vocab_210.ogg
距離|きょり|distance|noun|ja_n4_vocab_211.ogg
場所|ばしょ|place|noun|ja_n4_vocab_212.ogg
位置|いち|position|noun|ja_n4_vocab_213.ogg
周り|まわり|surroundings|noun|ja_n4_vocab_214.ogg
周辺|しゅーへん|vicinity|noun|ja_n4_vocab_215.ogg
近所|きんじょ|neighbourhood|noun|ja_n4_vocab_216.ogg
都会|とかい|city|noun|ja_n4_vocab_217.ogg
田舎|いなか|countryside|noun|ja_n4_vocab_218.ogg
地方|ちほー|region|noun|ja_n4_vocab_219.ogg
地域|ちいき|area|noun|ja_n4_vocab_220.ogg
市|し|city|noun|ja_n4_vocab_221.ogg
区|く|ward|noun|ja_n4_vocab_222.ogg
町|まち|ward or town|noun|ja_n4_vocab_223.ogg
村|むら|village|noun|ja_n4_vocab_224.ogg
県|けん|prefecture|noun|ja_n4_vocab_225.ogg
都|みやこ|metropolis|noun|ja_n4_vocab_226.ogg
道府県|どーふけん|prefectures|noun|ja_n4_vocab_227.ogg
全国|ぜんこく|whole country|noun|ja_n4_vocab_228.ogg
国土|こくど|national land|noun|ja_n4_vocab_229.ogg
人口|じんこー|population|noun|ja_n4_vocab_230.ogg
住民|じゅーみん|inhabitant|noun|ja_n4_vocab_231.ogg
外国人|がいこくじん|foreigner|noun|ja_n4_vocab_232.ogg
市民|しみん|citizen|noun|ja_n4_vocab_233.ogg
国民|こくみん|national|noun|ja_n4_vocab_234.ogg
首相|しゅしょー|prime minister|noun|ja_n4_vocab_235.ogg
大臣|だいじん|minister|noun|ja_n4_vocab_236.ogg
政治家|せーじか|politician|noun|ja_n4_vocab_237.ogg
選挙|せんきょ|election|noun|ja_n4_vocab_238.ogg
法律|ほーりつ|law|noun|ja_n4_vocab_239.ogg
規則|きそく|rule|noun|ja_n4_vocab_240.ogg
決まり|きまり|rule|noun|ja_n4_vocab_241.ogg
許可|きょか|permission|noun|ja_n4_vocab_242.ogg
禁止|きんし|prohibition|noun|ja_n4_vocab_243.ogg
責任|せきにん|responsibility|noun|ja_n4_vocab_244.ogg
義務|ぎむ|duty|noun|ja_n4_vocab_245.ogg
権利|けんり|right|noun|ja_n4_vocab_246.ogg
自由|じゆー|freedom|noun|ja_n4_vocab_247.ogg
平等|びょーどー|equality|noun|ja_n4_vocab_248.ogg
不公平|ふこーへー|unfairness|noun|ja_n4_vocab_249.ogg
差別|さべつ|discrimination|noun|ja_n4_vocab_250.ogg
事件|じけん|incident|noun|ja_n4_vocab_251.ogg
事故|じこ|accident|noun|ja_n4_vocab_252.ogg
火事|かじ|fire|noun|ja_n4_vocab_253.ogg
地震|じしん|earthquake|noun|ja_n4_vocab_254.ogg
洪水|こーずい|flood|noun|ja_n4_vocab_255.ogg
災害|さいがい|disaster|noun|ja_n4_vocab_256.ogg
被害|ひがい|damage|noun|ja_n4_vocab_257.ogg
怪我|けが|injury|noun|ja_n4_vocab_258.ogg
病気|びょーき|illness|noun|ja_n4_vocab_259.ogg
症状|しょーじょー|symptom|noun|ja_n4_vocab_260.ogg
熱|ねつ|fever|noun|ja_n4_vocab_261.ogg
風邪|かぜ|cold|noun|ja_n4_vocab_262.ogg
咳|せき|cough|noun|ja_n4_vocab_263.ogg
頭痛|ずつー|headache|noun|ja_n4_vocab_264.ogg
腹痛|ふくつー|stomach ache|noun|ja_n4_vocab_265.ogg
歯痛|はいた|toothache|noun|ja_n4_vocab_266.ogg
薬|くすり|medicine|noun|ja_n4_vocab_267.ogg
薬品|やくひん|chemicals|noun|ja_n4_vocab_268.ogg
注射|ちゅーしゃ|injection|noun|ja_n4_vocab_269.ogg
手術|しゅじゅつ|surgery|noun|ja_n4_vocab_270.ogg
治療|ちりょー|treatment|noun|ja_n4_vocab_271.ogg
診察|しんさつ|medical examination|noun|ja_n4_vocab_272.ogg
患者|かんじゃ|patient|noun|ja_n4_vocab_273.ogg
看護婦|かんごふ|nurse|noun|ja_n4_vocab_274.ogg
救急車|きゅーきゅーしゃ|ambulance|noun|ja_n4_vocab_275.ogg
入院|にゅーいん|hospitalization|noun|ja_n4_vocab_276.ogg
退院|たいいん|leaving hospital|noun|ja_n4_vocab_277.ogg
健康|けんこー|health|noun|ja_n4_vocab_278.ogg
体力|たいりょく|physical strength|noun|ja_n4_vocab_279.ogg
体重|たいじゅー|body weight|noun|ja_n4_vocab_280.ogg
身長|しんちょー|height|noun|ja_n4_vocab_281.ogg
血|ち|blood|noun|ja_n4_vocab_282.ogg
心|こころ|heart|noun|ja_n4_vocab_283.ogg
頭|あたま|head|noun|ja_n4_vocab_284.ogg
顔|かお|face|noun|ja_n4_vocab_285.ogg
首|くび|neck|noun|ja_n4_vocab_286.ogg
肩|かた|shoulder|noun|ja_n4_vocab_287.ogg
腕|うで|arm|noun|ja_n4_vocab_288.ogg
手|て|hand|noun|ja_n4_vocab_289.ogg
指|ゆび|finger|noun|ja_n4_vocab_290.ogg
胸|むね|chest|noun|ja_n4_vocab_291.ogg
背中|せなか|back|noun|ja_n4_vocab_292.ogg
お腹|おなか|belly|noun|ja_n4_vocab_293.ogg
腰|こし|waist|noun|ja_n4_vocab_294.ogg
膝|ひざ|knee|noun|ja_n4_vocab_295.ogg
足首|あしくび|ankle|noun|ja_n4_vocab_296.ogg
皮膚|ひふ|skin|noun|ja_n4_vocab_297.ogg
毛|け|hair|noun|ja_n4_vocab_298.ogg
髭|ひげ|beard|noun|ja_n4_vocab_299.ogg
眉毛|まゆげ|eyebrow|noun|ja_n4_vocab_300.ogg
唇|くちびる|lip|noun|ja_n4_vocab_301.ogg
歯|は|tooth|noun|ja_n4_vocab_302.ogg
舌|した|tongue|noun|ja_n4_vocab_303.ogg
喉|のど|throat|noun|ja_n4_vocab_304.ogg
息|いき|breath|noun|ja_n4_vocab_305.ogg
声|こえ|voice|noun|ja_n4_vocab_306.ogg
力|ちから|strength|noun|ja_n4_vocab_307.ogg
勇気|ゆーき|courage|noun|ja_n4_vocab_308.ogg
気持ち|きもち|feeling|noun|ja_n4_vocab_309.ogg
気分|きぶん|mood|noun|ja_n4_vocab_310.ogg
感情|かんじょー|emotion|noun|ja_n4_vocab_311.ogg
怒り|いかり|anger|noun|ja_n4_vocab_312.ogg
悲しみ|かなしみ|sadness|noun|ja_n4_vocab_313.ogg
喜び|よろこび|joy|noun|ja_n4_vocab_314.ogg
不安|ふあん|anxiety|noun|ja_n4_vocab_315.ogg
心配事|しんぱいこと|worry|noun|ja_n4_vocab_316.ogg
恐怖|きょーふ|fear|noun|ja_n4_vocab_317.ogg
驚き|おどろき|surprise|noun|ja_n4_vocab_318.ogg
感動|かんどー|impression|noun|ja_n4_vocab_319.ogg
後悔|こーかい|regret|noun|ja_n4_vocab_320.ogg
満足|まんぞく|satisfaction|noun|ja_n4_vocab_321.ogg
不満|ふまん|dissatisfaction|noun|ja_n4_vocab_322.ogg
絶望|ぜつぼー|despair|noun|ja_n4_vocab_323.ogg
自信|じしん|confidence|noun|ja_n4_vocab_324.ogg
集中|しゅーちゅー|concentration|noun|ja_n4_vocab_325.ogg
注意|ちゅーい|attention|noun|ja_n4_vocab_326.ogg
意識|いしき|consciousness|noun|ja_n4_vocab_327.ogg
記憶|きおく|memory|noun|ja_n4_vocab_328.ogg
想像|そーぞー|imagination|noun|ja_n4_vocab_329.ogg
判断|はんだん|judgement|noun|ja_n4_vocab_330.ogg
選択|せんたく|choice|noun|ja_n4_vocab_331.ogg
決定|けってー|decision|noun|ja_n4_vocab_332.ogg
解決|かいけつ|solution|noun|ja_n4_vocab_333.ogg
成功|せーこー|success|noun|ja_n4_vocab_334.ogg
失敗|しっぱい|failure|noun|ja_n4_vocab_335.ogg
挑戦|ちょーせん|challenge|noun|ja_n4_vocab_336.ogg
試し|ためし|trial|noun|ja_n4_vocab_337.ogg
機会|きかい|opportunity|noun|ja_n4_vocab_338.ogg
可能性|かのーせー|possibility|noun|ja_n4_vocab_339.ogg
運|うん|fortune|noun|ja_n4_vocab_340.ogg
運命|うんめー|fate|noun|ja_n4_vocab_341.ogg
チャンス|ちゃんす|chance|noun|ja_n4_vocab_342.ogg
危険|きけん|danger|noun|ja_n4_vocab_343.ogg
安心感|あんしんかん|sense of security|noun|ja_n4_vocab_344.ogg
保証|ほしょー|guarantee|noun|ja_n4_vocab_345.ogg
保険|ほけん|insurance|noun|ja_n4_vocab_346.ogg
契約|けーやく|contract|noun|ja_n4_vocab_347.ogg
条件|じょーけん|condition|noun|ja_n4_vocab_348.ogg
期限|きげん|deadline|noun|ja_n4_vocab_349.ogg
締め切り|しめきり|deadline|noun|ja_n4_vocab_350.ogg
提出|てーしゅつ|submission|noun|ja_n4_vocab_351.ogg
受理|じゅり|acceptance|noun|ja_n4_vocab_352.ogg
確認|かくにん|confirmation|noun|ja_n4_vocab_353.ogg
検査|けんさ|inspection|noun|ja_n4_vocab_354.ogg
審査|しんさ|examination|noun|ja_n4_vocab_355.ogg
面接|めんせつ|interview|noun|ja_n4_vocab_356.ogg
履歴書|りれきしょ|resume|noun|ja_n4_vocab_357.ogg
資格|しかく|qualification|noun|ja_n4_vocab_358.ogg
免許|めんきょ|license|noun|ja_n4_vocab_359.ogg
許可証|きょかしょー|permit|noun|ja_n4_vocab_360.ogg
証明書|しょーめーしょ|certificate|noun|ja_n4_vocab_361.ogg
書類|しょるい|documents|noun|ja_n4_vocab_362.ogg
データ|でーた|data|noun|ja_n4_vocab_363.ogg
ファイル|ふぁいる|file|noun|ja_n4_vocab_364.ogg
フォルダー|ふぉるだー|folder|noun|ja_n4_vocab_365.ogg
プリンター|ぷりんたー|printer|noun|ja_n4_vocab_366.ogg
コピー|こぴー|copy|noun|ja_n4_vocab_367.ogg
印刷|いんさつ|printing|noun|ja_n4_vocab_368.ogg
スキャン|すきゃん|scan|noun|ja_n4_vocab_369.ogg
メール|めーる|email|noun|ja_n4_vocab_370.ogg
インターネット|いんたーねっと|internet|noun|ja_n4_vocab_371.ogg
サイト|さいと|site|noun|ja_n4_vocab_372.ogg
ページ|ぺーじ|page|noun|ja_n4_vocab_373.ogg
画面|がめん|screen|noun|ja_n4_vocab_374.ogg
操作|そーさ|operation|noun|ja_n4_vocab_375.ogg
設定|せってー|setting|noun|ja_n4_vocab_376.ogg
登録|とーろく|registration|noun|ja_n4_vocab_377.ogg
ログイン|ろぐいん|login|noun|ja_n4_vocab_378.ogg
ログアウト|ろぐあうと|logout|noun|ja_n4_vocab_379.ogg
パスワード|ぱすわーど|password|noun|ja_n4_vocab_380.ogg
アカウント|あかうんと|account|noun|ja_n4_vocab_381.ogg
ニュース|にゅーす|news|noun|ja_n4_vocab_382.ogg
記事|きじ|article|noun|ja_n4_vocab_383.ogg
広告|こーこく|advertisement|noun|ja_n4_vocab_384.ogg
宣伝|せんでん|advertising|noun|ja_n4_vocab_385.ogg
報道|ほーどー|reporting|noun|ja_n4_vocab_386.ogg
番組|ばんぐみ|program|noun|ja_n4_vocab_387.ogg
放送|ほーそー|broadcast|noun|ja_n4_vocab_388.ogg
電波|でんぱ|radio wave|noun|ja_n4_vocab_389.ogg
発明|はつめー|invention|noun|ja_n4_vocab_390.ogg
発見|はっけん|discovery|noun|ja_n4_vocab_391.ogg
実験室|じっけんしつ|laboratory|noun|ja_n4_vocab_392.ogg
観察|かんさつ|observation|noun|ja_n4_vocab_393.ogg
分析|ぶんせき|analysis|noun|ja_n4_vocab_394.ogg
証拠|しょーこ|evidence|noun|ja_n4_vocab_395.ogg
事実|じじつ|fact|noun|ja_n4_vocab_396.ogg
真実|しんじつ|truth|noun|ja_n4_vocab_397.ogg
嘘|うそ|lie|noun|ja_n4_vocab_398.ogg
誤り|あやまり|mistake|noun|ja_n4_vocab_399.ogg
間違い|まちがい|mistake|noun|ja_n4_vocab_400.ogg
記録|きろく|record|noun|ja_n4_vocab_401.ogg
伝統|でんとー|tradition|noun|ja_n4_vocab_402.ogg
習慣|しゅーかん|custom|noun|ja_n4_vocab_403.ogg
風習|ふーしゅー|custom|noun|ja_n4_vocab_404.ogg
文明|ぶんめー|civilization|noun|ja_n4_vocab_405.ogg
宗教|しゅーきょー|religion|noun|ja_n4_vocab_406.ogg
神様|かみさま|god|noun|ja_n4_vocab_407.ogg
神社|じんじゃ|shrine|noun|ja_n4_vocab_408.ogg
お寺|おてら|temple|noun|ja_n4_vocab_409.ogg
教会|きょーかい|church|noun|ja_n4_vocab_410.ogg
墓|はか|grave|noun|ja_n4_vocab_411.ogg
天国|てんごく|heaven|noun|ja_n4_vocab_412.ogg
地獄|じごく|hell|noun|ja_n4_vocab_413.ogg
命|いのち|life|noun|ja_n4_vocab_414.ogg
人生|じんせー|life|noun|ja_n4_vocab_415.ogg
人間|にんげん|human|noun|ja_n4_vocab_416.ogg
自然|しぜん|nature|noun|ja_n4_vocab_417.ogg
環境|かんきょー|environment|noun|ja_n4_vocab_418.ogg
空気|くーき|air|noun|ja_n4_vocab_419.ogg
水蒸気|すいじょーき|water vapour|noun|ja_n4_vocab_420.ogg
温度|おんど|temperature|noun|ja_n4_vocab_421.ogg
気温|きおん|air temperature|noun|ja_n4_vocab_422.ogg
湿度|しつど|humidity|noun|ja_n4_vocab_423.ogg
天候|てんこー|weather|noun|ja_n4_vocab_424.ogg
気候|きこー|climate|noun|ja_n4_vocab_425.ogg
梅雨|つゆ|rainy season|noun|ja_n4_vocab_426.ogg
火山|かざん|volcano|noun|ja_n4_vocab_427.ogg
島|とー|island|noun|ja_n4_vocab_428.ogg
海岸|かいがん|coast|noun|ja_n4_vocab_429.ogg
砂浜|すなはま|sandy beach|noun|ja_n4_vocab_430.ogg
波|なみ|wave|noun|ja_n4_vocab_431.ogg
流れ|ながれ|current|noun|ja_n4_vocab_432.ogg
泉|いずみ|spring|noun|ja_n4_vocab_433.ogg
滝|たき|waterfall|noun|ja_n4_vocab_434.ogg
谷|たに|valley|noun|ja_n4_vocab_435.ogg
岩|いわ|rock|noun|ja_n4_vocab_436.ogg
石|いし|stone|noun|ja_n4_vocab_437.ogg
砂|すな|sand|noun|ja_n4_vocab_438.ogg
泥|どろ|mud|noun|ja_n4_vocab_439.ogg
土|つち|soil|noun|ja_n4_vocab_440.ogg
畑|はたけ|field|noun|ja_n4_vocab_441.ogg
田んぼ|たんぼ|rice field|noun|ja_n4_vocab_442.ogg
農場|のーじょー|farm|noun|ja_n4_vocab_443.ogg
牧場|ぼくじょー|ranch|noun|ja_n4_vocab_444.ogg
森林|しんりん|forest|noun|ja_n4_vocab_445.ogg
木々|きぎ|trees|noun|ja_n4_vocab_446.ogg
葉|は|leaf|noun|ja_n4_vocab_447.ogg
枝|えだ|branch|noun|ja_n4_vocab_448.ogg
根|ね|root|noun|ja_n4_vocab_449.ogg
種|しゅ|seed|noun|ja_n4_vocab_450.ogg
花びら|はなびら|petal|noun|ja_n4_vocab_451.ogg
果実|かじつ|fruit|noun|ja_n4_vocab_452.ogg
野菜畑|やさいはたけ|vegetable field|noun|ja_n4_vocab_453.ogg
家畜|かちく|livestock|noun|ja_n4_vocab_454.ogg
鶏|にわとり|chicken|noun|ja_n4_vocab_455.ogg
乳|にゅー|breast|noun|ja_n4_vocab_456.ogg
米屋|こめや|rice shop|noun|ja_n4_vocab_457.ogg
酒屋|さかや|liquor shop|noun|ja_n4_vocab_458.ogg
菓子屋|かしや|confectionery shop|noun|ja_n4_vocab_459.ogg
古本屋|ふるほんや|second-hand bookshop|noun|ja_n4_vocab_460.ogg
靴屋|くつや|shoe shop|noun|ja_n4_vocab_461.ogg
時計屋|とけーや|watch shop|noun|ja_n4_vocab_462.ogg
乗物|のりもの|vehicle|noun|ja_n4_vocab_463.ogg
自転車屋|じてんしゃや|bicycle shop|noun|ja_n4_vocab_464.ogg
商店街|しょーてんがい|shopping street|noun|ja_n4_vocab_465.ogg
青物市場|あおものしじょー|vegetable market|noun|ja_n4_vocab_466.ogg
露天商|ろてんしょー|street vendor|noun|ja_n4_vocab_467.ogg
品|しな|goods|noun|ja_n4_vocab_468.ogg
価格|かかく|price|noun|ja_n4_vocab_469.ogg
半額|はんがく|half price|noun|ja_n4_vocab_470.ogg
定価|てーか|list price|noun|ja_n4_vocab_471.ogg
特売|とくばい|special sale|noun|ja_n4_vocab_472.ogg
ポイント|ぽいんと|points|noun|ja_n4_vocab_473.ogg
現金|げんきん|cash|noun|ja_n4_vocab_474.ogg
カード|かーど|card|noun|ja_n4_vocab_475.ogg
クレジットカード|くれじっとかーど|credit card|noun|ja_n4_vocab_476.ogg
領収証|りょーしゅーしょー|receipt|noun|ja_n4_vocab_477.ogg
支払い|しはらい|payment|noun|ja_n4_vocab_478.ogg
勘定|かんじょー|bill|noun|ja_n4_vocab_479.ogg
お勘定|おかんじょー|check|noun|ja_n4_vocab_480.ogg
会計|かいけー|account|noun|ja_n4_vocab_481.ogg
小銭入れ|しょーぜにいれ|coin purse|noun|ja_n4_vocab_482.ogg
レジ袋|れじふくろ|plastic bag|noun|ja_n4_vocab_483.ogg
宅配便|たくはいびん|home delivery|noun|ja_n4_vocab_484.ogg
配達|はいたつ|delivery|noun|ja_n4_vocab_485.ogg
郵便屋|ゆーびんや|postman|noun|ja_n4_vocab_486.ogg
郵便受け|ゆーびんうけ|mailbox|noun|ja_n4_vocab_487.ogg
宛先|あてさき|address|noun|ja_n4_vocab_488.ogg
差出人|さしだしひと|sender|noun|ja_n4_vocab_489.ogg
受取人|うけとりひと|recipient|noun|ja_n4_vocab_490.ogg
本文|ほんぶん|text|noun|ja_n4_vocab_491.ogg
件名|けんめー|subject|noun|ja_n4_vocab_492.ogg
添付|てんぷ|attachment|noun|ja_n4_vocab_493.ogg
参考|さんこー|reference|noun|ja_n4_vocab_494.ogg
読書|どくしょ|reading|noun|ja_n4_vocab_495.ogg
読書家|どくしょか|book lover|noun|ja_n4_vocab_496.ogg
作者|さくしゃ|author|noun|ja_n4_vocab_497.ogg
登場人物|とーじょーじんぶつ|character|noun|ja_n4_vocab_498.ogg
主人公|しゅじんこー|main character|noun|ja_n4_vocab_499.ogg
物語|ものがたり|story|noun|ja_n4_vocab_500.ogg
小説|しょーせつ|novel|noun|ja_n4_vocab_501.ogg
童話|どーわ|fairy tale|noun|ja_n4_vocab_502.ogg
詩|し|poem|noun|ja_n4_vocab_503.ogg
歌|うた|song|noun|ja_n4_vocab_504.ogg
歌詞|かし|lyrics|noun|ja_n4_vocab_505.ogg
音楽会|おんがくかい|concert|noun|ja_n4_vocab_506.ogg
演奏|えんそー|performance|noun|ja_n4_vocab_507.ogg
楽器|がっき|musical instrument|noun|ja_n4_vocab_508.ogg
ピアノ|ぴあの|piano|noun|ja_n4_vocab_509.ogg
ギター|ぎたー|guitar|noun|ja_n4_vocab_510.ogg
太鼓|たいこ|drum|noun|ja_n4_vocab_511.ogg
笛|ふえ|flute|noun|ja_n4_vocab_512.ogg
歌うこと|うたうこと|singing|noun|ja_n4_vocab_513.ogg
合唱|がっしょー|chorus|noun|ja_n4_vocab_514.ogg
指揮|しき|conducting|noun|ja_n4_vocab_515.ogg
観客|かんきゃく|audience|noun|ja_n4_vocab_516.ogg
入場者|にゅーじょーしゃ|visitor|noun|ja_n4_vocab_517.ogg
展示|てんじ|exhibition|noun|ja_n4_vocab_518.ogg
作品|さくひん|work|noun|ja_n4_vocab_519.ogg
芸術家|げーじゅつか|artist|noun|ja_n4_vocab_520.ogg
絵画|かいが|painting|noun|ja_n4_vocab_521.ogg
彫刻|ちょーこく|sculpture|noun|ja_n4_vocab_522.ogg
写真家|しゃしんか|photographer|noun|ja_n4_vocab_523.ogg
撮影|さつえー|photo shoot|noun|ja_n4_vocab_524.ogg
映画監督|えーがかんとく|film director|noun|ja_n4_vocab_525.ogg
映画祭|えーがさい|film festival|noun|ja_n4_vocab_526.ogg
字幕|じまく|subtitles|noun|ja_n4_vocab_527.ogg
吹き替え|ふきかえ|dubbing|noun|ja_n4_vocab_528.ogg
場面|ばめん|scene|noun|ja_n4_vocab_529.ogg
演技|えんぎ|acting|noun|ja_n4_vocab_530.ogg
脚本|きゃくほん|script|noun|ja_n4_vocab_531.ogg
演出|えんしゅつ|direction|noun|ja_n4_vocab_532.ogg
劇|げき|play|noun|ja_n4_vocab_533.ogg
喜劇|きげき|comedy|noun|ja_n4_vocab_534.ogg
悲劇|ひげき|tragedy|noun|ja_n4_vocab_535.ogg
人気|にんき|popularity|noun|ja_n4_vocab_536.ogg
評判|ひょーばん|reputation|noun|ja_n4_vocab_537.ogg
話題|わだい|topic|noun|ja_n4_vocab_538.ogg
流行|りゅーこー|fashion|noun|ja_n4_vocab_539.ogg
ブーム|ぶーむ|boom|noun|ja_n4_vocab_540.ogg
ファン|ふぁん|fan|noun|ja_n4_vocab_541.ogg
アイドル|あいどる|idol|noun|ja_n4_vocab_542.ogg
スター|すたー|star|noun|ja_n4_vocab_543.ogg
芸能界|げーのーかい|entertainment world|noun|ja_n4_vocab_544.ogg
見出し|みだし|headline|noun|ja_n4_vocab_545.ogg
一面|いちめん|front page|noun|ja_n4_vocab_546.ogg
夕刊|ゆーかん|evening paper|noun|ja_n4_vocab_547.ogg
朝刊|ちょーかん|morning paper|noun|ja_n4_vocab_548.ogg
週刊誌|しゅーかんし|weekly magazine|noun|ja_n4_vocab_549.ogg
月刊誌|げっかんし|monthly magazine|noun|ja_n4_vocab_550.ogg
発行|はっこー|publication|noun|ja_n4_vocab_551.ogg
発売|はつばい|release|noun|ja_n4_vocab_552.ogg
出版|しゅっぱん|publication|noun|ja_n4_vocab_553.ogg
版|ばん|edition|noun|ja_n4_vocab_554.ogg
巻|まき|volume|noun|ja_n4_vocab_555.ogg
号|ごー|issue|noun|ja_n4_vocab_556.ogg
著者|ちょしゃ|author|noun|ja_n4_vocab_557.ogg
訳者|やくしゃ|translator|noun|ja_n4_vocab_558.ogg
翻訳|ほんやく|translation|noun|ja_n4_vocab_559.ogg
通訳|つーやく|interpreter|noun|ja_n4_vocab_560.ogg
事典|じてん|encyclopaedia|noun|ja_n4_vocab_561.ogg
単語帳|たんごちょー|vocabulary book|noun|ja_n4_vocab_562.ogg
参考書|さんこーしょ|reference book|noun|ja_n4_vocab_563.ogg
問題集|もんだいしゅー|workbook|noun|ja_n4_vocab_564.ogg
教科書|きょーかしょ|textbook|noun|ja_n4_vocab_565.ogg
教材|きょーざい|teaching material|noun|ja_n4_vocab_566.ogg
教具|きょーぐ|teaching tool|noun|ja_n4_vocab_567.ogg
黒板|こくばん|blackboard|noun|ja_n4_vocab_568.ogg
出席|しゅっせき|attendance|noun|ja_n4_vocab_569.ogg
欠席|けっせき|absence|noun|ja_n4_vocab_570.ogg
遅刻|ちこく|latness|noun|ja_n4_vocab_571.ogg
早退|そーたい|leaving early|noun|ja_n4_vocab_572.ogg
休憩|きゅーけー|break|noun|ja_n4_vocab_573.ogg
給食|きゅーしょく|school lunch|noun|ja_n4_vocab_574.ogg
校則|こーそく|school rules|noun|ja_n4_vocab_575.ogg
制服|せーふく|uniform|noun|ja_n4_vocab_576.ogg
体操|たいそー|gymnastics|noun|ja_n4_vocab_577.ogg
体育|たいいく|physical education|noun|ja_n4_vocab_578.ogg
運動会|うんどーかい|sports day|noun|ja_n4_vocab_579.ogg
文化祭|ぶんかさい|culture festival|noun|ja_n4_vocab_580.ogg
学園祭|がくえんさい|school festival|noun|ja_n4_vocab_581.ogg
遠足|えんそく|excursion|noun|ja_n4_vocab_582.ogg
修学旅行|しゅーがくりょこー|school trip|noun|ja_n4_vocab_583.ogg
入学試験|にゅーがくしけん|entrance examination|noun|ja_n4_vocab_584.ogg
卒業論文|そつぎょーろんぶん|graduation thesis|noun|ja_n4_vocab_585.ogg
学位|がくくらい|degree|noun|ja_n4_vocab_586.ogg
博士|はかせ|doctor|noun|ja_n4_vocab_587.ogg
留学生会|りゅーがくせーかい|international student association|noun|ja_n4_vocab_588.ogg
外国人留学生|がいこくじんりゅーがくせー|international student|noun|ja_n4_vocab_589.ogg
日本語学校|にっぽんごがっこー|Japanese language school|noun|ja_n4_vocab_590.ogg
日本語能力試験|にっぽんごのーりょくしけん|Japanese language proficiency test|noun|ja_n4_vocab_591.ogg
会話力|かいわりょく|conversation ability|noun|ja_n4_vocab_592.ogg
読解力|どっかいりょく|reading comprehension|noun|ja_n4_vocab_593.ogg
聴解力|ちょーかいりょく|listening comprehension|noun|ja_n4_vocab_594.ogg
作文力|さくぶんりょく|writing ability|noun|ja_n4_vocab_595.ogg
文法書|ぶんぽーしょ|grammar book|noun|ja_n4_vocab_596.ogg
発音記号|はつおんきごー|phonetic symbol|noun|ja_n4_vocab_597.ogg
漢字辞典|かんじじてん|kanji dictionary|noun|ja_n4_vocab_598.ogg
部首|ぶしゅ|radical|noun|ja_n4_vocab_599.ogg
筆順|ひつじゅん|stroke order|noun|ja_n4_vocab_600.ogg
読み方|よみかた|reading|noun|ja_n4_vocab_601.ogg
書き方|かきかた|writing|noun|ja_n4_vocab_602.ogg
使い方|つかいかた|usage|noun|ja_n4_vocab_603.ogg
意味合い|いみあい|nuance|noun|ja_n4_vocab_604.ogg
ニュアンス|にゅあんす|nuance|noun|ja_n4_vocab_605.ogg
表現|ひょーげん|expression|noun|ja_n4_vocab_606.ogg
言い方|いーかた|way of saying|noun|ja_n4_vocab_607.ogg
言葉遣い|ことばずかい|wording|noun|ja_n4_vocab_608.ogg
敬語|けーご|polite language|noun|ja_n4_vocab_609.ogg
丁寧語|てーねーご|polite language|noun|ja_n4_vocab_610.ogg
謙譲語|けんじょーご|humble language|noun|ja_n4_vocab_611.ogg
尊敬語|そんけーご|honorific language|noun|ja_n4_vocab_612.ogg
方言|ほーげん|dialect|noun|ja_n4_vocab_613.ogg
標準語|ひょーじゅんご|standard language|noun|ja_n4_vocab_614.ogg
訛り|なまり|accent|noun|ja_n4_vocab_615.ogg
発言|はつげん|remark|noun|ja_n4_vocab_616.ogg
発声|はっせー|vocalisation|noun|ja_n4_vocab_617.ogg
音|おと|sound|noun|ja_n4_vocab_618.ogg
音声|おんせー|audio|noun|ja_n4_vocab_619.ogg
音色|ねいろ|timbre|noun|ja_n4_vocab_620.ogg
騒音|そーおん|noise|noun|ja_n4_vocab_621.ogg
静けさ|しずけさ|quietness|noun|ja_n4_vocab_622.ogg
響き|ひびき|echo|noun|ja_n4_vocab_623.ogg
リズム|りずむ|rhythm|noun|ja_n4_vocab_624.ogg
メロディー|めろでぃー|melody|noun|ja_n4_vocab_625.ogg
テンポ|てんぽ|tempo|noun|ja_n4_vocab_626.ogg
ハーモニー|はーもにー|harmony|noun|ja_n4_vocab_627.ogg
リズム感|りずむかん|sense of rhythm|noun|ja_n4_vocab_628.ogg
演奏会|えんそーかい|concert|noun|ja_n4_vocab_629.ogg
発表会|はっぴょーかい|recital|noun|ja_n4_vocab_630.ogg
催し|もよーし|event|noun|ja_n4_vocab_631.ogg
行事|ぎょーじ|event|noun|ja_n4_vocab_632.ogg
儀式|ぎしき|ceremony|noun|ja_n4_vocab_633.ogg
祭典|さいてん|festival|noun|ja_n4_vocab_634.ogg
祭り屋台|まつりやたい|festival stall|noun|ja_n4_vocab_635.ogg
屋台|やたい|street stall|noun|ja_n4_vocab_636.ogg
花火|はなび|fireworks|noun|ja_n4_vocab_637.ogg
盆踊り|ぼんおどり|Bon festival dance|noun|ja_n4_vocab_638.ogg
浴衣|ゆかた|yukata|noun|ja_n4_vocab_639.ogg
和服|わふく|Japanese clothes|noun|ja_n4_vocab_640.ogg
和食|わしょく|Japanese food|noun|ja_n4_vocab_641.ogg
洋食|よーしょく|Western food|noun|ja_n4_vocab_642.ogg
中華料理|ちゅーかりょーり|Chinese food|noun|ja_n4_vocab_643.ogg
日本料理|にっぽんりょーり|Japanese cuisine|noun|ja_n4_vocab_644.ogg
郷土料理|きょーどりょーり|local cuisine|noun|ja_n4_vocab_645.ogg
特産品|とくさんひん|speciality product|noun|ja_n4_vocab_646.ogg
名産|めーさん|noted product|noun|ja_n4_vocab_647.ogg
名物|めーぶつ|famous product|noun|ja_n4_vocab_648.ogg
名所|めーしょ|famous place|noun|ja_n4_vocab_649.ogg
観光地|かんこーち|sightseeing spot|noun|ja_n4_vocab_650.ogg
観光客|かんこーきゃく|tourist|noun|ja_n4_vocab_651.ogg
旅行者|りょこーしゃ|traveller|noun|ja_n4_vocab_652.ogg
民宿|みんしゅく|private lodging|noun|ja_n4_vocab_653.ogg
宿泊|しゅくはく|lodging|noun|ja_n4_vocab_654.ogg
宿|やど|inn|noun|ja_n4_vocab_655.ogg
和室|わしつ|Japanese-style room|noun|ja_n4_vocab_656.ogg
洋室|よーしつ|Western-style room|noun|ja_n4_vocab_657.ogg
押入れ|おしいれ|closet|noun|ja_n4_vocab_658.ogg
布団|ふとん|futon|noun|ja_n4_vocab_659.ogg
枕|まくら|pillow|noun|ja_n4_vocab_660.ogg
毛布|もーふ|blanket|noun|ja_n4_vocab_661.ogg
タオルケット|たおるけっと|towel blanket|noun|ja_n4_vocab_662.ogg
シーツ|しーつ|sheet|noun|ja_n4_vocab_663.ogg
ベッド|べっど|bed|noun|ja_n4_vocab_664.ogg
机|つくえ|desk|noun|ja_n4_vocab_665.ogg
椅子|いす|chair|noun|ja_n4_vocab_666.ogg
棚|たな|shelf|noun|ja_n4_vocab_667.ogg
本棚|ほんだな|bookshelf|noun|ja_n4_vocab_668.ogg
引き出し|ひきだし|drawer|noun|ja_n4_vocab_669.ogg
戸棚|とだな|cupboard|noun|ja_n4_vocab_670.ogg
炊飯器|すいはんき|rice cooker|noun|ja_n4_vocab_671.ogg
湯沸かし|ゆわかし|kettle|noun|ja_n4_vocab_672.ogg
食器棚|しょっきたな|sideboard|noun|ja_n4_vocab_673.ogg
流し台|ながしだい|sink|noun|ja_n4_vocab_674.ogg
蛇口|じゃぐち|faucet|noun|ja_n4_vocab_675.ogg
風呂場|ふろば|bathroom|noun|ja_n4_vocab_676.ogg
洗面台|せんめんだい|washbasin|noun|ja_n4_vocab_677.ogg
ドアノブ|どあのぶ|doorknob|noun|ja_n4_vocab_678.ogg
合鍵|あいかぎ|duplicate key|noun|ja_n4_vocab_679.ogg
郵便ポスト|ゆーびんぽすと|postbox|noun|ja_n4_vocab_680.ogg
表札|ひょーさつ|nameplate|noun|ja_n4_vocab_681.ogg
門|もん|gate|noun|ja_n4_vocab_682.ogg
塀|へー|fence|noun|ja_n4_vocab_683.ogg
植木|うえき|potted plant|noun|ja_n4_vocab_684.ogg
鉢|はち|pot|noun|ja_n4_vocab_685.ogg
芝生|しばふ|lawn|noun|ja_n4_vocab_686.ogg
日当たり|ひあたり|sunlight exposure|noun|ja_n4_vocab_687.ogg
日陰|ひかげ|shade|noun|ja_n4_vocab_688.ogg
換気|かんき|ventilation|noun|ja_n4_vocab_689.ogg
暖房|だんぼー|heating|noun|ja_n4_vocab_690.ogg
冷房|れーぼー|air conditioning|noun|ja_n4_vocab_691.ogg
電気代|でんきだい|electricity bill|noun|ja_n4_vocab_692.ogg
水道代|すいどーだい|water bill|noun|ja_n4_vocab_693.ogg
家賃|やちん|rent|noun|ja_n4_vocab_694.ogg
大家|おーや|landlord|noun|ja_n4_vocab_695.ogg
借家人|しゃくやじん|tenant|noun|ja_n4_vocab_696.ogg
不動産屋|ふどーさんや|real estate agent|noun|ja_n4_vocab_697.ogg
引っ越し|ひっこし|moving|noun|ja_n4_vocab_698.ogg
荷造り|にずくり|packing|noun|ja_n4_vocab_699.ogg
荷解き|にほどき|unpacking|noun|ja_n4_vocab_700.ogg
住所変更|じゅーしょへんこー|change of address|noun|ja_n4_vocab_701.ogg
転校|てんこー|changing schools|noun|ja_n4_vocab_702.ogg
転職|てんしょく|changing jobs|noun|ja_n4_vocab_703.ogg
就職|しゅーしょく|finding employment|noun|ja_n4_vocab_704.ogg
退職|たいしょく|retirement|noun|ja_n4_vocab_705.ogg
失業|しつぎょー|unemployment|noun|ja_n4_vocab_706.ogg
求人|きゅーじん|job offer|noun|ja_n4_vocab_707.ogg
募集|ぼしゅー|recruitment|noun|ja_n4_vocab_708.ogg
面接官|めんせつかん|interviewer|noun|ja_n4_vocab_709.ogg
応募者|おーぼしゃ|applicant|noun|ja_n4_vocab_710.ogg
採用|さいよー|hiring|noun|ja_n4_vocab_711.ogg
不採用|ふさいよー|rejection|noun|ja_n4_vocab_712.ogg
上司|じょーし|boss|noun|ja_n4_vocab_713.ogg
部下|ぶか|subordinate|noun|ja_n4_vocab_714.ogg
同僚|どーりょー|colleague|noun|ja_n4_vocab_715.ogg
先輩|せんぱい|senior|noun|ja_n4_vocab_716.ogg
後輩|こーはい|junior|noun|ja_n4_vocab_717.ogg
仲間|なかま|companion|noun|ja_n4_vocab_718.ogg
チーム|ちーむ|team|noun|ja_n4_vocab_719.ogg
メンバー|めんばー|member|noun|ja_n4_vocab_720.ogg
リーダー|りーだー|leader|noun|ja_n4_vocab_721.ogg
会長|かいちょー|chairman|noun|ja_n4_vocab_722.ogg
社長|しゃちょー|company president|noun|ja_n4_vocab_723.ogg
部長|ぶちょー|department manager|noun|ja_n4_vocab_724.ogg
課長|かちょー|section manager|noun|ja_n4_vocab_725.ogg
係長|かかりちょー|subsection chief|noun|ja_n4_vocab_726.ogg
主任|しゅにん|chief|noun|ja_n4_vocab_727.ogg
社員|しゃいん|employee|noun|ja_n4_vocab_728.ogg
従業員|じゅーぎょーいん|worker|noun|ja_n4_vocab_729.ogg
職員|しょくいん|staff member|noun|ja_n4_vocab_730.ogg
公務員|こーむいん|civil servant|noun|ja_n4_vocab_731.ogg
議員|ぎいん|member of parliament|noun|ja_n4_vocab_732.ogg
大使|たいし|ambassador|noun|ja_n4_vocab_733.ogg
外交|がいこー|diplomacy|noun|ja_n4_vocab_734.ogg
外国|がいこく|foreign country|noun|ja_n4_vocab_735.ogg
国内|こくない|domestic|noun|ja_n4_vocab_736.ogg
海外|かいがい|overseas|noun|ja_n4_vocab_737.ogg
輸入品|ゆにゅーひん|imported goods|noun|ja_n4_vocab_738.ogg
輸出品|ゆしゅつひん|export goods|noun|ja_n4_vocab_739.ogg
貿易会社|ぼーえきかいしゃ|trading company|noun|ja_n4_vocab_740.ogg
商社|しょーしゃ|trading firm|noun|ja_n4_vocab_741.ogg
契約書|けーやくしょ|written contract|noun|ja_n4_vocab_742.ogg
署名|しょめー|signature|noun|ja_n4_vocab_743.ogg
印鑑|いんかん|seal|noun|ja_n4_vocab_744.ogg
捺印|なついん|seal impression|noun|ja_n4_vocab_745.ogg
書類提出|しょるいてーしゅつ|document submission|noun|ja_n4_vocab_746.ogg
申請|しんせー|application|noun|ja_n4_vocab_747.ogg
手続き|てつずき|procedure|noun|ja_n4_vocab_748.ogg
手数料|てすーりょー|handling fee|noun|ja_n4_vocab_749.ogg
受付|うけつけ|reception|noun|ja_n4_vocab_750.ogg
窓口|まどぐち|counter|noun|ja_n4_vocab_751.ogg
案内所|あんないしょ|information desk|noun|ja_n4_vocab_752.ogg
掲示板|けーじばん|bulletin board|noun|ja_n4_vocab_753.ogg
お知らせ|おしらせ|notice|noun|ja_n4_vocab_754.ogg
通知|つーち|notification|noun|ja_n4_vocab_755.ogg
連絡先|れんらくさき|contact information|noun|ja_n4_vocab_756.ogg
スマートフォン|すまーとふぉん|smartphone|noun|ja_n4_vocab_757.ogg
充電|じゅーでん|charging|noun|ja_n4_vocab_758.ogg
電池|でんち|battery|noun|ja_n4_vocab_759.ogg
画面表示|がめんひょーじ|screen display|noun|ja_n4_vocab_760.ogg
メッセージ|めっせーじ|message|noun|ja_n4_vocab_761.ogg
通話|つーわ|call|noun|ja_n4_vocab_762.ogg
着信|ちゃくしん|incoming call|noun|ja_n4_vocab_763.ogg
発信|はっしん|outgoing call|noun|ja_n4_vocab_764.ogg
受信|じゅしん|receipt|noun|ja_n4_vocab_765.ogg
送信|そーしん|sending|noun|ja_n4_vocab_766.ogg
返信|へんしん|reply|noun|ja_n4_vocab_767.ogg
送受信|そーじゅしん|sending and receiving|noun|ja_n4_vocab_768.ogg
通信|つーしん|communication|noun|ja_n4_vocab_769.ogg
郵便物|ゆーびんぶつ|mail|noun|ja_n4_vocab_770.ogg
宅配|たくはい|home delivery|noun|ja_n4_vocab_771.ogg
配送|はいそー|delivery|noun|ja_n4_vocab_772.ogg
届け先|とどけさき|destination|noun|ja_n4_vocab_773.ogg
配達員|はいたついん|delivery person|noun|ja_n4_vocab_774.ogg
受領|じゅりょー|receipt|noun|ja_n4_vocab_775.ogg
領収|りょーしゅー|receipt|noun|ja_n4_vocab_776.ogg
支払証明書|しはらいしょーめーしょ|payment certificate|noun|ja_n4_vocab_777.ogg
申請書|しんせーしょ|application form|noun|ja_n4_vocab_778.ogg
用紙|よーし|form|noun|ja_n4_vocab_779.ogg
紙切れ|かみきれ|scrap of paper|noun|ja_n4_vocab_780.ogg
メモ|めも|memo|noun|ja_n4_vocab_781.ogg
予定表|よてーひょー|schedule|noun|ja_n4_vocab_782.ogg
時間表|じかんひょー|timetable|noun|ja_n4_vocab_783.ogg
地図帳|ちずちょー|atlas|noun|ja_n4_vocab_784.ogg
路線図|ろせんず|route map|noun|ja_n4_vocab_785.ogg
乗り換え|のりかえ|transfer|noun|ja_n4_vocab_786.ogg
改札|かいさつ|ticket gate|noun|ja_n4_vocab_787.ogg
構内|こーない|station grounds|noun|ja_n4_vocab_788.ogg
ホーム|ほーむ|platform|noun|ja_n4_vocab_789.ogg
線路|せんろ|railway track|noun|ja_n4_vocab_790.ogg
踏切|ふみきり|railway crossing|noun|ja_n4_vocab_791.ogg
鉄橋|てっきょー|steel bridge|noun|ja_n4_vocab_792.ogg
トンネル|とんねる|tunnel|noun|ja_n4_vocab_793.ogg
道路|どーろ|road|noun|ja_n4_vocab_794.ogg
高速道路|こーそくどーろ|expressway|noun|ja_n4_vocab_795.ogg
有料道路|ゆーりょーどーろ|toll road|noun|ja_n4_vocab_796.ogg
国道|こくどー|national highway|noun|ja_n4_vocab_797.ogg
県道|けんどー|prefectural road|noun|ja_n4_vocab_798.ogg
市街地|しがいち|urban area|noun|ja_n4_vocab_799.ogg
中心部|ちゅーしんぶ|central area|noun|ja_n4_vocab_800.ogg
郊外|こーがい|suburbs|noun|ja_n4_vocab_801.ogg
住宅街|じゅーたくがい|residential area|noun|ja_n4_vocab_802.ogg
繁華街|はんかがい|business district|noun|ja_n4_vocab_803.ogg
工場地帯|こーじょーちたい|industrial area|noun|ja_n4_vocab_804.ogg
飛行場|ひこーじょー|airfield|noun|ja_n4_vocab_805.ogg
滑走路|かっそーろ|runway|noun|ja_n4_vocab_806.ogg
駐輪場|ちゅーりんじょー|bicycle parking|noun|ja_n4_vocab_807.ogg
ガソリンスタンド|がそりんすたんど|petrol station|noun|ja_n4_vocab_808.ogg
自動車整備工場|じどーしゃせーびこーじょー|car repair shop|noun|ja_n4_vocab_809.ogg
洗車|せんしゃ|car wash|noun|ja_n4_vocab_810.ogg
免許証|めんきょしょー|driver's license|noun|ja_n4_vocab_811.ogg
交通規則|こーつーきそく|traffic rules|noun|ja_n4_vocab_812.ogg
標識|ひょーしき|sign|noun|ja_n4_vocab_813.ogg
信号機|しんごーき|traffic light|noun|ja_n4_vocab_814.ogg
横断歩道|おーだんほどー|crosswalk|noun|ja_n4_vocab_815.ogg
歩道|ほどー|sidewalk|noun|ja_n4_vocab_816.ogg
車道|しゃどー|roadway|noun|ja_n4_vocab_817.ogg
渋滞|じゅーたい|traffic jam|noun|ja_n4_vocab_818.ogg
違反|いはん|violation|noun|ja_n4_vocab_819.ogg
罰金|ばっきん|fine|noun|ja_n4_vocab_820.ogg
速度|そくど|speed|noun|ja_n4_vocab_821.ogg
制限|せーげん|limit|noun|ja_n4_vocab_822.ogg
速度制限|そくどせーげん|speed limit|noun|ja_n4_vocab_823.ogg
安全運転|あんぜんうんてん|safe driving|noun|ja_n4_vocab_824.ogg
運転免許|うんてんめんきょ|driving licence|noun|ja_n4_vocab_825.ogg
集める|あつめる|to collect|verb|ja_n4_vocab_826.ogg
集まる|あつまる|to gather|verb|ja_n4_vocab_827.ogg
届く|とどく|to arrive|verb|ja_n4_vocab_828.ogg
支える|ささえる|to support|verb|ja_n4_vocab_829.ogg
支払う|しはらう|to pay|verb|ja_n4_vocab_830.ogg
断る|ことわる|to refuse|verb|ja_n4_vocab_831.ogg
謝る|あやまる|to apologize|verb|ja_n4_vocab_832.ogg
褒める|ほめる|to praise|verb|ja_n4_vocab_833.ogg
叱る|しかる|to scold|verb|ja_n4_vocab_834.ogg
褒められる|ほめられる|to be praised|verb|ja_n4_vocab_835.ogg
叱られる|しかられる|to be scolded|verb|ja_n4_vocab_836.ogg
いじめる|いじめる|to bully|verb|ja_n4_vocab_837.ogg
助ける|たすける|to help|verb|ja_n4_vocab_838.ogg
助かる|たすかる|to be saved|verb|ja_n4_vocab_839.ogg
守る|まもる|to protect|verb|ja_n4_vocab_840.ogg
攻める|せめる|to attack|verb|ja_n4_vocab_841.ogg
防ぐ|ふせぐ|to prevent|verb|ja_n4_vocab_842.ogg
避ける|さける|to avoid|verb|ja_n4_vocab_843.ogg
逃げる|にげる|to escape|verb|ja_n4_vocab_844.ogg
隠す|かくす|to hide something|verb|ja_n4_vocab_845.ogg
隠れる|かくれる|to hide oneself|verb|ja_n4_vocab_846.ogg
見つかる|みつかる|to be found|verb|ja_n4_vocab_847.ogg
お礼を言う|おれーおいう|to say thanks|phrase|ja_n4_vocab_848.ogg
お詫びする|おわびする|to apologize|phrase|ja_n4_vocab_849.ogg
お祝いする|おいわいする|to celebrate|phrase|ja_n4_vocab_850.ogg
訪問する|ほーもんする|to visit|verb|ja_n4_vocab_851.ogg
訪ねる|たずねる|to visit|verb|ja_n4_vocab_852.ogg
尋ねる|たずねる|to inquire|verb|ja_n4_vocab_853.ogg
答えられる|こたえられる|to be able to answer|verb|ja_n4_vocab_854.ogg
説明できる|せつめーできる|to be able to explain|verb|ja_n4_vocab_855.ogg
伝える|つたえる|to convey|verb|ja_n4_vocab_856.ogg
伝わる|つたわる|to be conveyed|verb|ja_n4_vocab_857.ogg
知らせる|しらせる|to inform|verb|ja_n4_vocab_858.ogg
報告する|ほーこくする|to report|verb|ja_n4_vocab_859.ogg
相談する|そーだんする|to consult|verb|ja_n4_vocab_860.ogg
話し合う|はなしあう|to discuss|verb|ja_n4_vocab_861.ogg
言い争う|いーあらそう|to argue|verb|ja_n4_vocab_862.ogg
喧嘩する|けんかする|to quarrel|verb|ja_n4_vocab_863.ogg
仲直りする|なかなおりする|to make up|verb|ja_n4_vocab_864.ogg
謝り合う|あやまりあう|to apologize to each other|verb|ja_n4_vocab_865.ogg
許す|ゆるす|to forgive|verb|ja_n4_vocab_866.ogg
期待する|きたいする|to expect|verb|ja_n4_vocab_867.ogg
諦める|あきらめる|to give up|verb|ja_n4_vocab_868.ogg
決心する|けっしんする|to resolve|verb|ja_n4_vocab_869.ogg
覚悟する|かくごする|to prepare oneself|verb|ja_n4_vocab_870.ogg
努力する|どりょくする|to make an effort|verb|ja_n4_vocab_871.ogg
我慢する|がまんする|to endure|verb|ja_n4_vocab_872.ogg
集中する|しゅーちゅーする|to concentrate|verb|ja_n4_vocab_873.ogg
気をつける|きおつける|to be careful|verb|ja_n4_vocab_874.ogg
気になる|きになる|to be on one's mind|verb|ja_n4_vocab_875.ogg
気に入る|きにはいる|to like|verb|ja_n4_vocab_876.ogg
好き嫌いする|すききらいする|to like or dislike|phrase|ja_n4_vocab_877.ogg
嫌う|きらう|to dislike|verb|ja_n4_vocab_878.ogg
好む|このむ|to prefer|verb|ja_n4_vocab_879.ogg
恥ずかしがる|はずかしがる|to feel shy|verb|ja_n4_vocab_880.ogg
怖がる|こわがる|to be afraid|verb|ja_n4_vocab_881.ogg
驚く|おどろく|to be surprised|verb|ja_n4_vocab_882.ogg
悲しむ|かなしむ|to be sad|verb|ja_n4_vocab_883.ogg
怒り出す|おこりだす|to get angry|verb|ja_n4_vocab_884.ogg
笑い出す|わらいだす|to burst out laughing|verb|ja_n4_vocab_885.ogg
泣き出す|なきだす|to burst into tears|verb|ja_n4_vocab_886.ogg
落ち着く|おちつく|to calm down|verb|ja_n4_vocab_887.ogg
安心できる|あんしんできる|to be able to relax|verb|ja_n4_vocab_888.ogg
緊張する|きんちょーする|to be nervous|verb|ja_n4_vocab_889.ogg
興奮する|こーふんする|to get excited|verb|ja_n4_vocab_890.ogg
満足する|まんぞくする|to be satisfied|verb|ja_n4_vocab_891.ogg
後悔する|こーかいする|to regret|verb|ja_n4_vocab_892.ogg
反省する|はんせーする|to reflect on|verb|ja_n4_vocab_893.ogg
自慢する|じまんする|to boast|verb|ja_n4_vocab_894.ogg
遠慮する|えんりょする|to hold back|verb|ja_n4_vocab_895.ogg
甘える|あまえる|to act spoiled|verb|ja_n4_vocab_896.ogg
頑張る|がんばる|to do one's best|verb|ja_n4_vocab_897.ogg
あきらめる|あきらめる|to give up|verb|ja_n4_vocab_898.ogg
続く|つずく|to continue|verb|ja_n4_vocab_899.ogg
比べる|くらべる|to compare|verb|ja_n4_vocab_900.ogg
違える|ちがえる|to mistake|verb|ja_n4_vocab_901.ogg
確かめる|たしかめる|to confirm|verb|ja_n4_vocab_902.ogg
調べ直す|しらべなおす|to check again|verb|ja_n4_vocab_903.ogg
直る|なおる|to be repaired|verb|ja_n4_vocab_904.ogg
治す|なおす|to cure|verb|ja_n4_vocab_905.ogg
増やす|ふやす|to increase|verb|ja_n4_vocab_906.ogg
減らす|へらす|to decrease|verb|ja_n4_vocab_907.ogg
上げる|あげる|to raise|verb|ja_n4_vocab_908.ogg
下げる|さげる|to lower|verb|ja_n4_vocab_909.ogg
進む|すすむ|to advance|verb|ja_n4_vocab_910.ogg
進める|すすめる|to advance something|verb|ja_n4_vocab_911.ogg
遅らせる|おくらせる|to delay|verb|ja_n4_vocab_912.ogg
間に合わせる|まにあわせる|to make it in time|verb|ja_n4_vocab_913.ogg
急がせる|いそがせる|to rush someone|verb|ja_n4_vocab_914.ogg
休ませる|やすませる|to let someone rest|verb|ja_n4_vocab_915.ogg
働かせる|はたらかせる|to make someone work|verb|ja_n4_vocab_916.ogg
頼む|たのむ|to request|verb|ja_n4_vocab_917.ogg
頼まれる|たのまれる|to be asked|verb|ja_n4_vocab_918.ogg
命令する|めーれーする|to order|verb|ja_n4_vocab_919.ogg
禁止する|きんしする|to prohibit|verb|ja_n4_vocab_920.ogg
許可する|きょかする|to permit|verb|ja_n4_vocab_921.ogg
規則を守る|きそくおまもる|to follow rules|phrase|ja_n4_vocab_922.ogg
文句を言う|もんくおいう|to complain|phrase|ja_n4_vocab_923.ogg
苦情を言う|くじょーおいう|to complain|phrase|ja_n4_vocab_924.ogg
お願いする|おねがいする|to request|phrase|ja_n4_vocab_925.ogg
勧める|すすめる|to recommend|verb|ja_n4_vocab_926.ogg
提案する|てーあんする|to propose|verb|ja_n4_vocab_927.ogg
反対する|はんたいする|to oppose|verb|ja_n4_vocab_928.ogg
賛成する|さんせーする|to agree|verb|ja_n4_vocab_929.ogg
出席する|しゅっせきする|to attend|verb|ja_n4_vocab_930.ogg
欠席する|けっせきする|to be absent|verb|ja_n4_vocab_931.ogg
参加できる|さんかできる|to be able to participate|verb|ja_n4_vocab_932.ogg
申し込む|もーしこむ|to apply|verb|ja_n4_vocab_933.ogg
応募する|おーぼする|to apply|verb|ja_n4_vocab_934.ogg
登録する|とーろくする|to register|verb|ja_n4_vocab_935.ogg
キャンセルする|きゃんせるする|to cancel|verb|ja_n4_vocab_936.ogg
変更する|へんこーする|to change|verb|ja_n4_vocab_937.ogg
延期する|えんきする|to postpone|verb|ja_n4_vocab_938.ogg
中止する|ちゅーしする|to cancel|verb|ja_n4_vocab_939.ogg
閉じる|とじる|to close|verb|ja_n4_vocab_940.ogg
つく|つく|to turn on|verb|ja_n4_vocab_941.ogg
消える|きえる|to disappear|verb|ja_n4_vocab_942.ogg
つながる|つながる|to connect|verb|ja_n4_vocab_943.ogg
折る|おる|to fold|verb|ja_n4_vocab_944.ogg
破る|やぶる|to tear|verb|ja_n4_vocab_945.ogg
破れる|やぶれる|to tear|verb|ja_n4_vocab_946.ogg
片づける|かたずける|to tidy up|verb|ja_n4_vocab_947.ogg
片づく|かたずく|to be tidied up|verb|ja_n4_vocab_948.ogg
並べる|ならべる|to line up|verb|ja_n4_vocab_949.ogg
並ぶ|ならぶ|to stand in line|verb|ja_n4_vocab_950.ogg
重ねる|かさねる|to pile up|verb|ja_n4_vocab_951.ogg
重なる|かさなる|to overlap|verb|ja_n4_vocab_952.ogg
解く|とく|to untie|verb|ja_n4_vocab_953.ogg
引っぱる|ひっぱる|to pull hard|verb|ja_n4_vocab_954.ogg
折り返す|おりかえす|to turn back|verb|ja_n4_vocab_955.ogg
曲げる|まげる|to bend|verb|ja_n4_vocab_956.ogg
伸ばす|のばす|to stretch|verb|ja_n4_vocab_957.ogg
伸びる|のびる|to grow|verb|ja_n4_vocab_958.ogg
縮む|ちじむ|to shrink|verb|ja_n4_vocab_959.ogg
広げる|ひろげる|to spread|verb|ja_n4_vocab_960.ogg
広がる|ひろがる|to spread out|verb|ja_n4_vocab_961.ogg
狭める|せばめる|to narrow|verb|ja_n4_vocab_962.ogg
育てる|そだてる|to raise|verb|ja_n4_vocab_963.ogg
選ぶ|えらぶ|to choose|verb|ja_n4_vocab_964.ogg
選べる|えらべる|to be able to choose|verb|ja_n4_vocab_965.ogg
決まる|きまる|to be decided|verb|ja_n4_vocab_966.ogg
迷う|まよう|to hesitate|verb|ja_n4_vocab_967.ogg
迷わせる|まよわせる|to confuse|verb|ja_n4_vocab_968.ogg
困る|こまる|to be troubled|verb|ja_n4_vocab_969.ogg
困らせる|こまらせる|to cause trouble|verb|ja_n4_vocab_970.ogg
助け合う|たすけあう|to help each other|verb|ja_n4_vocab_971.ogg
協力する|きょーりょくする|to cooperate|verb|ja_n4_vocab_972.ogg
競争する|きょーそーする|to compete|verb|ja_n4_vocab_973.ogg
勝つ|かつ|to win|verb|ja_n4_vocab_974.ogg
負ける|まける|to lose|verb|ja_n4_vocab_975.ogg
引き分ける|ひきわける|to draw|verb|ja_n4_vocab_976.ogg
試す|ためす|to try|verb|ja_n4_vocab_977.ogg
挑戦する|ちょーせんする|to challenge|verb|ja_n4_vocab_978.ogg
成功する|せーこーする|to succeed|verb|ja_n4_vocab_979.ogg
失敗する|しっぱいする|to fail|verb|ja_n4_vocab_980.ogg
慣れる|なれる|to get used to|verb|ja_n4_vocab_981.ogg
習慣にする|しゅーかんにする|to make a habit|phrase|ja_n4_vocab_982.ogg
練習できる|れんしゅーできる|to be able to practice|verb|ja_n4_vocab_983.ogg
上手になる|じょーずになる|to become good at|phrase|ja_n4_vocab_984.ogg
下手になる|へたになる|to become bad at|phrase|ja_n4_vocab_985.ogg
珍しい|めずらしー|rare|adj|ja_n4_vocab_986.ogg
詳しい|くわしー|detailed|adj|ja_n4_vocab_987.ogg
正しい|ただしー|correct|adj|ja_n4_vocab_988.ogg
懐かしい|なつかしー|nostalgic|adj|ja_n4_vocab_989.ogg
恥ずかしい|はずかしー|embarrassing|adj|ja_n4_vocab_990.ogg
素晴らしい|すばらしー|wonderful|adj|ja_n4_vocab_991.ogg
激しい|はげしー|violent|adj|ja_n4_vocab_992.ogg
忙しい|いそがしー|busy|adj|ja_n4_vocab_993.ogg
空しい|むなしー|empty|adj|ja_n4_vocab_994.ogg
悔しい|くやしー|vexing|adj|ja_n4_vocab_995.ogg
羨ましい|うらやましー|envious|adj|ja_n4_vocab_996.ogg
恐ろしい|おそろしー|frightening|adj|ja_n4_vocab_997.ogg
怪しい|あやしー|suspicious|adj|ja_n4_vocab_998.ogg
苦しい|くるしー|painful|adj|ja_n4_vocab_999.ogg
苦い|にがい|bitter|adj|ja_n4_vocab_1000.ogg
甘い|あまい|sweet|adj|ja_n4_vocab_1001.ogg
辛い|つらい|spicy|adj|ja_n4_vocab_1002.ogg
塩辛い|しおからい|salty|adj|ja_n4_vocab_1003.ogg
酸っぱい|すっぱい|sour|adj|ja_n4_vocab_1004.ogg
薄い|うすい|thin or weak|adj|ja_n4_vocab_1005.ogg
厚い|あつい|thick|adj|ja_n4_vocab_1006.ogg
濃い|こい|strong or dark|adj|ja_n4_vocab_1007.ogg
硬い|かたい|hard|adj|ja_n4_vocab_1008.ogg
柔らかい|やわらかい|soft|adj|ja_n4_vocab_1009.ogg
滑らか|なめらか|smooth|adj|ja_n4_vocab_1010.ogg
確か|たしか|certain|adj|ja_n4_vocab_1011.ogg
不確か|ふたしか|uncertain|adj|ja_n4_vocab_1012.ogg
普通|ふつー|ordinary|adj|ja_n4_vocab_1013.ogg
複雑|ふくざつ|complicated|adj|ja_n4_vocab_1014.ogg
易しい|やさしー|easy|adj|ja_n4_vocab_1015.ogg
具体的|ぐたいてき|concrete|adj|ja_n4_vocab_1016.ogg
抽象的|ちゅーしょーてき|abstract|adj|ja_n4_vocab_1017.ogg
一般的|いっぱんてき|general|adj|ja_n4_vocab_1018.ogg
個人的|こじんてき|personal|adj|ja_n4_vocab_1019.ogg
社会的|しゃかいてき|social|adj|ja_n4_vocab_1020.ogg
政治的|せーじてき|political|adj|ja_n4_vocab_1021.ogg
経済的|けーざいてき|economic|adj|ja_n4_vocab_1022.ogg
文化的|ぶんかてき|cultural|adj|ja_n4_vocab_1023.ogg
国際的|こくさいてき|international|adj|ja_n4_vocab_1024.ogg
積極的|せっきょくてき|positive|adj|ja_n4_vocab_1025.ogg
消極的|しょーきょくてき|negative|adj|ja_n4_vocab_1026.ogg
慎重|しんちょー|careful|adj|ja_n4_vocab_1027.ogg
大胆|だいたん|bold|adj|ja_n4_vocab_1028.ogg
丁寧|てーねー|polite|adj|ja_n4_vocab_1029.ogg
失礼|しつれー|rude|adj|ja_n4_vocab_1030.ogg
厳格|げんかく|strict|adj|ja_n4_vocab_1031.ogg
正直|しょーじき|honest|adj|ja_n4_vocab_1032.ogg
嘘つき|うそつき|liar|noun|ja_n4_vocab_1033.ogg
真面目|まじめ|serious|adj|ja_n4_vocab_1034.ogg
熱心|ねっしん|enthusiastic|adj|ja_n4_vocab_1035.ogg
一生懸命|いっしょーけんめー|hard-working|adj|ja_n4_vocab_1036.ogg
怠け者|なまけもの|lazy person|noun|ja_n4_vocab_1037.ogg
勝手|かって|arbitrary|adj|ja_n4_vocab_1038.ogg
わがまま|わがまま|selfish|adj|ja_n4_vocab_1039.ogg
素直|すなお|obedient|adj|ja_n4_vocab_1040.ogg
頑固|がんこ|stubborn|adj|ja_n4_vocab_1041.ogg
冷静|れーせー|calm|adj|ja_n4_vocab_1042.ogg
興奮|こーふん|excited|adj|ja_n4_vocab_1043.ogg
緊張|きんちょー|tense|adj|ja_n4_vocab_1044.ogg
楽|がく|comfortable|adj|ja_n4_vocab_1045.ogg
退屈|たいくつ|boring|adj|ja_n4_vocab_1046.ogg
可笑しい|おかしー|funny|adj|ja_n4_vocab_1047.ogg
変|へん|strange|adj|ja_n4_vocab_1048.ogg
奇妙|きみょー|strange|adj|ja_n4_vocab_1049.ogg
場違い|ばちがい|out of place|adj|ja_n4_vocab_1050.ogg
適当|てきとー|suitable|adj|ja_n4_vocab_1051.ogg
快適|かいてき|comfortable|adj|ja_n4_vocab_1052.ogg
深刻|しんこく|serious|adj|ja_n4_vocab_1053.ogg
重大|じゅーだい|important|adj|ja_n4_vocab_1054.ogg
重要|じゅーよー|important|adj|ja_n4_vocab_1055.ogg
不要|ふよー|unnecessary|adj|ja_n4_vocab_1056.ogg
無理|むり|impossible|adj|ja_n4_vocab_1057.ogg
可能|かのー|possible|adj|ja_n4_vocab_1058.ogg
不可能|ふかのー|impossible|adj|ja_n4_vocab_1059.ogg
等しい|ひとしー|equal|adj|ja_n4_vocab_1060.ogg
異なる|ことなる|to differ|verb|ja_n4_vocab_1061.ogg
比べ物にならない|くらべものにならない|incomparable|phrase|ja_n4_vocab_1062.ogg
たびたび|たびたび|often|adv|ja_n4_vocab_1063.ogg
しばしば|しばしば|often|adv|ja_n4_vocab_1064.ogg
めったに|めったに|rarely|adv|ja_n4_vocab_1065.ogg
ほとんど|ほとんど|almost|adv|ja_n4_vocab_1066.ogg
たいへん|たいへん|very|adv|ja_n4_vocab_1067.ogg
非常に|ひじょーに|very|adv|ja_n4_vocab_1068.ogg
かなり|かなり|fairly|adv|ja_n4_vocab_1069.ogg
ずいぶん|ずいぶん|considerably|adv|ja_n4_vocab_1070.ogg
だいぶ|だいぶ|considerably|adv|ja_n4_vocab_1071.ogg
なるべく|なるべく|as much as possible|adv|ja_n4_vocab_1072.ogg
できるだけ|できるだけ|as much as possible|adv|ja_n4_vocab_1073.ogg
ぜひ|ぜひ|by all means|adv|ja_n4_vocab_1074.ogg
おそらく|おそらく|probably|adv|ja_n4_vocab_1075.ogg
さすが|さすが|as expected|adv|ja_n4_vocab_1076.ogg
実は|じつわ|actually|adv|ja_n4_vocab_1077.ogg
実に|じつに|really|adv|ja_n4_vocab_1078.ogg
確かに|たしかに|certainly|adv|ja_n4_vocab_1079.ogg
絶対に|ぜったいに|absolutely|adv|ja_n4_vocab_1080.ogg
それほど|それほど|not so much|adv|ja_n4_vocab_1081.ogg
ちっとも|ちっとも|not at all|adv|ja_n4_vocab_1082.ogg
普通は|ふつーわ|normally|adv|ja_n4_vocab_1083.ogg
普段|ふだん|usually|adv|ja_n4_vocab_1084.ogg
いつまでも|いつまでも|forever|adv|ja_n4_vocab_1085.ogg
今でも|いまでも|still|adv|ja_n4_vocab_1086.ogg
もうすぐ|もーすぐ|soon|adv|ja_n4_vocab_1087.ogg
まもなく|まもなく|soon|adv|ja_n4_vocab_1088.ogg
やがて|やがて|before long|adv|ja_n4_vocab_1089.ogg
そのうち|そのうち|before long|adv|ja_n4_vocab_1090.ogg
のんびり|のんびり|relaxedly|adv|ja_n4_vocab_1091.ogg
急いで|いそいで|quickly|adv|ja_n4_vocab_1092.ogg
すぐに|すぐに|immediately|adv|ja_n4_vocab_1093.ogg
直ちに|ただちに|immediately|adv|ja_n4_vocab_1094.ogg
いきなり|いきなり|suddenly|adv|ja_n4_vocab_1095.ogg
少しずつ|すこしずつ|little by little|adv|ja_n4_vocab_1096.ogg
次第に|しだいに|gradually|adv|ja_n4_vocab_1097.ogg
ようやく|よーやく|finally|adv|ja_n4_vocab_1098.ogg
とうとう|とーとー|finally|adv|ja_n4_vocab_1099.ogg
ついに|ついに|finally|adv|ja_n4_vocab_1100.ogg
やっと|やっと|at last|adv|ja_n4_vocab_1101.ogg
二度と|にどと|never again|adv|ja_n4_vocab_1102.ogg
再び|ふたたび|again|adv|ja_n4_vocab_1103.ogg
繰り返し|くりかえし|repeatedly|adv|ja_n4_vocab_1104.ogg
何度も|なんども|many times|adv|ja_n4_vocab_1105.ogg
何回も|なんかいも|many times|adv|ja_n4_vocab_1106.ogg
度々|たびたび|often|adv|ja_n4_vocab_1107.ogg
たまたま|たまたま|by chance|adv|ja_n4_vocab_1108.ogg
偶然|ぐーぜん|by chance|adv|ja_n4_vocab_1109.ogg
わざと|わざと|on purpose|adv|ja_n4_vocab_1110.ogg
故意に|こいに|deliberately|adv|ja_n4_vocab_1111.ogg
うっかり|うっかり|carelessly|adv|ja_n4_vocab_1112.ogg
思わず|おもわず|unintentionally|adv|ja_n4_vocab_1113.ogg
つい|つい|accidentally|adv|ja_n4_vocab_1114.ogg
間違えて|まちがえて|by mistake|adv|ja_n4_vocab_1115.ogg
正しく|ただしく|correctly|adv|ja_n4_vocab_1116.ogg
上手に|じょーずに|skillfully|adv|ja_n4_vocab_1117.ogg
うまく|うまく|well|adv|ja_n4_vocab_1118.ogg
下手に|へたに|poorly|adv|ja_n4_vocab_1119.ogg
きちんと|きちんと|properly|adv|ja_n4_vocab_1120.ogg
ちゃんと|ちゃんと|properly|adv|ja_n4_vocab_1121.ogg
たしかに|たしかに|certainly|adv|ja_n4_vocab_1122.ogg
ぜんぜん|ぜんぜん|not at all|adv|ja_n4_vocab_1123.ogg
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
例えば|たとえば|for example|conj|ja_n4_vocab_1148.ogg
たとえば|たとえば|for example|conj|ja_n4_vocab_1149.ogg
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
要するに|よーするに|in short|conj|ja_n4_vocab_1163.ogg
結局|けっきょく|after all|adv|ja_n4_vocab_1164.ogg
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
