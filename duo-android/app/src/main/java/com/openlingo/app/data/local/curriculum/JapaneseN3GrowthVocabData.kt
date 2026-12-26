package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.models.ChallengeType

/**
 * Japanese N3 growth (388 additional JLPT N3 lemmas plus 4 graded passages), units 56-57.
 * Glosses follow the open-anki-jlpt-decks N3 list; see NOTICE.
 */
object JapaneseN3GrowthVocabData {
    private data class ScopeWord(val lemma: String, val reading: String, val gloss: String, val pos: String, val audioFile: String)

    private val WORDS: List<ScopeWord> = """
種類|しゅるい|variety|noun|ja_n3c_vocab_0.ogg
あらゆる|あらゆる|all|det|ja_n3c_vocab_1.ogg
感想|かんそう|impressions|noun|ja_n3c_vocab_2.ogg
救助|きゅうじょ|relief|noun|ja_n3c_vocab_3.ogg
苦痛|くつう|pain|noun|ja_n3c_vocab_4.ogg
身|み|body|noun|ja_n3c_vocab_5.ogg
名刺|めいし|card|noun|ja_n3c_vocab_6.ogg
物音|ものおと|sounds|noun|ja_n3c_vocab_7.ogg
友情|ゆうじょう|friendship|noun|ja_n3c_vocab_8.ogg
有能|ゆうのう|able|noun|ja_n3c_vocab_9.ogg
予算|よさん|estimate|noun|ja_n3c_vocab_10.ogg
理想|りそう|ideal|noun|ja_n3c_vocab_11.ogg
連想|れんそう|association|noun|ja_n3c_vocab_12.ogg
悪口|わるくち|abuse|noun|ja_n3c_vocab_13.ogg
埋まる|うまる|to be buried|verb|ja_n3c_vocab_14.ogg
減少|げんしょう|decrease|noun|ja_n3c_vocab_15.ogg
全身|ぜんしん|the whole body|noun|ja_n3c_vocab_16.ogg
全体|ぜんたい|whole|noun|ja_n3c_vocab_17.ogg
体温|たいおん|temperature|noun|ja_n3c_vocab_18.ogg
題名|だいめい|title|noun|ja_n3c_vocab_19.ogg
高める|たかめる|to raise|verb|ja_n3c_vocab_20.ogg
種|たね|seed|noun|ja_n3c_vocab_21.ogg
手間|てま|time|noun|ja_n3c_vocab_22.ogg
中身|なかみ|content|noun|ja_n3c_vocab_23.ogg
握る|にぎる|to grasp|verb|ja_n3c_vocab_24.ogg
残す|のこす|to leave|verb|ja_n3c_vocab_25.ogg
否定|ひてい|negation|noun|ja_n3c_vocab_26.ogg
等しい|ひとしい|equal|adj|ja_n3c_vocab_27.ogg
冷やす|ひやす|to cool|verb|ja_n3c_vocab_28.ogg
平等|びょうどう|equality|noun|ja_n3c_vocab_29.ogg
夫婦|ふうふ|married couple|noun|ja_n3c_vocab_30.ogg
分野|ぶんや|field|noun|ja_n3c_vocab_31.ogg
交ぜる|まぜる|to be mixed|verb|ja_n3c_vocab_32.ogg
生やす|はやす|to grow|verb|ja_n3c_vocab_33.ogg
深める|ふかめる|to deepen|verb|ja_n3c_vocab_34.ogg
世|よ|world|noun|ja_n3c_vocab_35.ogg
予想|よそう|expectation|noun|ja_n3c_vocab_36.ogg
支配|しはい|rule|noun|ja_n3c_vocab_37.ogg
周囲|しゅうい|surroundings|noun|ja_n3c_vocab_38.ogg
集団|しゅうだん|group|noun|ja_n3c_vocab_39.ogg
障害|しょうがい|obstacle|noun|ja_n3c_vocab_40.ogg
書斎|しょさい|study|noun|ja_n3c_vocab_41.ogg
進歩|しんぽ|improvement|noun|ja_n3c_vocab_42.ogg
姿|すがた|figure|noun|ja_n3c_vocab_43.ogg
頭痛|ずつう|headache|noun|ja_n3c_vocab_44.ogg
性質|せいしつ|nature|noun|ja_n3c_vocab_45.ogg
精神|せいしん|mind|noun|ja_n3c_vocab_46.ogg
製造|せいぞう|manufacture|noun|ja_n3c_vocab_47.ogg
石油|せきゆ|oil|noun|ja_n3c_vocab_48.ogg
設計|せっけい|plan|noun|ja_n3c_vocab_49.ogg
印象|いんしょう|impression|noun|ja_n3c_vocab_50.ogg
永久|えいきゅう|eternity|noun|ja_n3c_vocab_51.ogg
活躍|かつやく|activity|noun|ja_n3c_vocab_52.ogg
殻|から|shell|noun|ja_n3c_vocab_53.ogg
柄|がら|pattern|noun|ja_n3c_vocab_54.ogg
刈る|かる|to cut|verb|ja_n3c_vocab_55.ogg
皮|かわ|skin|noun|ja_n3c_vocab_56.ogg
乾かす|かわかす|to dry|verb|ja_n3c_vocab_57.ogg
缶|かん|can|noun|ja_n3c_vocab_58.ogg
感覚|かんかく|sense|noun|ja_n3c_vocab_59.ogg
歓迎|かんげい|welcome|noun|ja_n3c_vocab_60.ogg
完成|かんせい|complete|noun|ja_n3c_vocab_61.ogg
管理|かんり|control|noun|ja_n3c_vocab_62.ogg
企業|きぎょう|industry|noun|ja_n3c_vocab_63.ogg
技師|ぎし|engineer|noun|ja_n3c_vocab_64.ogg
傷|きず|wound|noun|ja_n3c_vocab_65.ogg
記念|きねん|commemoration|noun|ja_n3c_vocab_66.ogg
寄付|きふ|contribution|noun|ja_n3c_vocab_67.ogg
基本|きほん|basic|noun|ja_n3c_vocab_68.ogg
疑問|ぎもん|question|noun|ja_n3c_vocab_69.ogg
逆|ぎゃく|reverse|noun|ja_n3c_vocab_70.ogg
休息|きゅうそく|rest|noun|ja_n3c_vocab_71.ogg
行儀|ぎょうぎ|manners|noun|ja_n3c_vocab_72.ogg
供給|きょうきゅう|supply|noun|ja_n3c_vocab_73.ogg
共通|きょうつう|commonness|noun|ja_n3c_vocab_74.ogg
共同|きょうどう|cooperation|noun|ja_n3c_vocab_75.ogg
恐怖|きょうふ|fear|noun|ja_n3c_vocab_76.ogg
局|きょく|office|noun|ja_n3c_vocab_77.ogg
金属|きんぞく|metal|noun|ja_n3c_vocab_78.ogg
緊張|きんちょう|tension|noun|ja_n3c_vocab_79.ogg
筋肉|きんにく|muscle|noun|ja_n3c_vocab_80.ogg
金融|きんゆう|finance|noun|ja_n3c_vocab_81.ogg
鎖|くさり|chain|noun|ja_n3c_vocab_82.ogg
腐る|くさる|to rot|verb|ja_n3c_vocab_83.ogg
癖|くせ|a habit|noun|ja_n3c_vocab_84.ogg
管|くだ|pipe|noun|ja_n3c_vocab_85.ogg
具体|ぐたい|concrete|noun|ja_n3c_vocab_86.ogg
組|くみ|class|noun|ja_n3c_vocab_87.ogg
組む|くむ|to put together|verb|ja_n3c_vocab_88.ogg
繰り返す|くりかえす|to repeat|verb|ja_n3c_vocab_89.ogg
狂う|くるう|to go mad|verb|ja_n3c_vocab_90.ogg
暮れ|くれ|year end|noun|ja_n3c_vocab_91.ogg
軍|ぐん|army|noun|ja_n3c_vocab_92.ogg
訓練|くんれん|practice|noun|ja_n3c_vocab_93.ogg
傾向|けいこう|tendency|noun|ja_n3c_vocab_94.ogg
掲示|けいじ|notice|noun|ja_n3c_vocab_95.ogg
劇場|げきじょう|theater|noun|ja_n3c_vocab_96.ogg
欠陥|けっかん|defect|noun|ja_n3c_vocab_97.ogg
煙|けむり|smoke|noun|ja_n3c_vocab_98.ogg
蹴る|ける|to kick|verb|ja_n3c_vocab_99.ogg
限界|げんかい|limit|noun|ja_n3c_vocab_100.ogg
建設|けんせつ|construction|noun|ja_n3c_vocab_101.ogg
憲法|けんぽう|constitution|noun|ja_n3c_vocab_102.ogg
恋人|こいびと|lover|noun|ja_n3c_vocab_103.ogg
航空|こうくう|aviation|noun|ja_n3c_vocab_104.ogg
高速|こうそく|high speed|noun|ja_n3c_vocab_105.ogg
後輩|こうはい|junior members of a group|noun|ja_n3c_vocab_106.ogg
越える|こえる|to exceed|verb|ja_n3c_vocab_107.ogg
氷|こおり|ice|noun|ja_n3c_vocab_108.ogg
凍る|こおる|to freeze|verb|ja_n3c_vocab_109.ogg
誤解|ごかい|misunderstanding|noun|ja_n3c_vocab_110.ogg
国籍|こくせき|nationality|noun|ja_n3c_vocab_111.ogg
克服|こくふく|conquest|noun|ja_n3c_vocab_112.ogg
穀物|こくもつ|grain|noun|ja_n3c_vocab_113.ogg
個人|こじん|individual|noun|ja_n3c_vocab_114.ogg
越す|こす|to go over|verb|ja_n3c_vocab_115.ogg
骨折|こっせつ|bone fracture|noun|ja_n3c_vocab_116.ogg
諺|ことわざ|proverb|noun|ja_n3c_vocab_117.ogg
粉|こな|flour|noun|ja_n3c_vocab_118.ogg
好み|このみ|liking|noun|ja_n3c_vocab_119.ogg
小麦|こむぎ|wheat|noun|ja_n3c_vocab_120.ogg
混雑|こんざつ|confusion|noun|ja_n3c_vocab_121.ogg
婚約|こんやく|engagement|noun|ja_n3c_vocab_122.ogg
最低|さいてい|least|noun|ja_n3c_vocab_123.ogg
材料|ざいりょう|ingredients|noun|ja_n3c_vocab_124.ogg
逆らう|さからう|to go against|verb|ja_n3c_vocab_125.ogg
盛り|さかり|helping|noun|ja_n3c_vocab_126.ogg
裂く|さく|to tear|verb|ja_n3c_vocab_127.ogg
桜|さくら|cherry blossom|noun|ja_n3c_vocab_128.ogg
酒|さけ|alcohol|noun|ja_n3c_vocab_129.ogg
誘う|さそう|to invite|verb|ja_n3c_vocab_130.ogg
豆|まめ|beans|noun|ja_n3c_vocab_131.ogg
見舞い|みまい|expression of sympathy|noun|ja_n3c_vocab_132.ogg
妙|みょう|strange|noun|ja_n3c_vocab_133.ogg
未来|みらい|future|noun|ja_n3c_vocab_134.ogg
魅力|みりょく|charm|noun|ja_n3c_vocab_135.ogg
蒸す|むす|to steam|verb|ja_n3c_vocab_136.ogg
命令|めいれい|order|noun|ja_n3c_vocab_137.ogg
飯|めし|meals|noun|ja_n3c_vocab_138.ogg
申し訳|もうしわけ|apology|noun|ja_n3c_vocab_139.ogg
毛布|もうふ|blanket|noun|ja_n3c_vocab_140.ogg
燃える|もえる|to burn|verb|ja_n3c_vocab_141.ogg
目標|もくひょう|mark|noun|ja_n3c_vocab_142.ogg
元|もと|origin|noun|ja_n3c_vocab_143.ogg
基づく|もとづく|to be grounded on|verb|ja_n3c_vocab_144.ogg
文句|もんく|a complaint|noun|ja_n3c_vocab_145.ogg
役|やく|role|noun|ja_n3c_vocab_146.ogg
訳す|やくす|to translate|verb|ja_n3c_vocab_147.ogg
役割|やくわり|assigning parts|noun|ja_n3c_vocab_148.ogg
厄介|やっかい|trouble|noun|ja_n3c_vocab_149.ogg
雇う|やとう|to employ|verb|ja_n3c_vocab_150.ogg
唯一|ゆいいつ|only|noun|ja_n3c_vocab_151.ogg
優勝|ゆうしょう|overall victory|noun|ja_n3c_vocab_152.ogg
茹でる|ゆでる|to boil|verb|ja_n3c_vocab_153.ogg
酔う|よう|to get drunk|verb|ja_n3c_vocab_154.ogg
様子|ようす|aspect|noun|ja_n3c_vocab_155.ogg
横切る|よこぎる|to cross|verb|ja_n3c_vocab_156.ogg
寄せる|よせる|to collect|verb|ja_n3c_vocab_157.ogg
予測|よそく|prediction|noun|ja_n3c_vocab_158.ogg
余分|よぶん|extra|noun|ja_n3c_vocab_159.ogg
予防|よぼう|prevention|noun|ja_n3c_vocab_160.ogg
嫁|よめ|bride|noun|ja_n3c_vocab_161.ogg
因る|よる|to come from|verb|ja_n3c_vocab_162.ogg
陸|りく|land|noun|ja_n3c_vocab_163.ogg
率|りつ|rate|noun|ja_n3c_vocab_164.ogg
流行|りゅうこう|fashionable|noun|ja_n3c_vocab_165.ogg
量|りょう|quantity|noun|ja_n3c_vocab_166.ogg
例|れい|instance|noun|ja_n3c_vocab_167.ogg
例外|れいがい|exception|noun|ja_n3c_vocab_168.ogg
輪|わ|ring|noun|ja_n3c_vocab_169.ogg
脇|わき|side|noun|ja_n3c_vocab_170.ogg
綿|わた|cotton|noun|ja_n3c_vocab_171.ogg
笑い|わらい|laugh|noun|ja_n3c_vocab_172.ogg
湾|わん|bay|noun|ja_n3c_vocab_173.ogg
炒める|いためる|to stir-fry|verb|ja_n3c_vocab_174.ogg
渦|うず|swirl|noun|ja_n3c_vocab_175.ogg
縁|えん|chance|noun|ja_n3c_vocab_176.ogg
尾|お|tail|noun|ja_n3c_vocab_177.ogg
狩り|かり|hunting|noun|ja_n3c_vocab_178.ogg
癌|がん|cancer|noun|ja_n3c_vocab_179.ogg
刊行|かんこう|publication|noun|ja_n3c_vocab_180.ogg
官僚|かんりょう|bureaucrat|noun|ja_n3c_vocab_181.ogg
築く|きずく|to build|verb|ja_n3c_vocab_182.ogg
規制|きせい|regulation|noun|ja_n3c_vocab_183.ogg
丘陵|きゅうりょう|hill|noun|ja_n3c_vocab_184.ogg
協議|きょうぎ|conference|noun|ja_n3c_vocab_185.ogg
刑|けい|penalty|noun|ja_n3c_vocab_186.ogg
興奮|こうふん|excitement|noun|ja_n3c_vocab_187.ogg
語句|ごく|words|noun|ja_n3c_vocab_188.ogg
設備|せつび|equipment|noun|ja_n3c_vocab_189.ogg
絶滅|ぜつめつ|destruction|noun|ja_n3c_vocab_190.ogg
善|ぜん|good|noun|ja_n3c_vocab_191.ogg
洗剤|せんざい|detergent|noun|ja_n3c_vocab_192.ogg
象|ぞう|elephant|noun|ja_n3c_vocab_193.ogg
騒音|そうおん|noise|noun|ja_n3c_vocab_194.ogg
増加|ぞうか|increase|noun|ja_n3c_vocab_195.ogg
操作|そうさ|operation|noun|ja_n3c_vocab_196.ogg
想像|そうぞう|imagination|noun|ja_n3c_vocab_197.ogg
注ぐ|そそぐ|to pour|verb|ja_n3c_vocab_198.ogg
袖|そで|sleeve|noun|ja_n3c_vocab_199.ogg
揃う|そろう|to become complete|verb|ja_n3c_vocab_200.ogg
揃える|そろえる|to put things in order|verb|ja_n3c_vocab_201.ogg
損|そん|loss|noun|ja_n3c_vocab_202.ogg
損害|そんがい|damage|noun|ja_n3c_vocab_203.ogg
尊重|そんちょう|respect|noun|ja_n3c_vocab_204.ogg
体重|たいじゅう|weight|noun|ja_n3c_vocab_205.ogg
対象|たいしょう|target|noun|ja_n3c_vocab_206.ogg
大陸|たいりく|continent|noun|ja_n3c_vocab_207.ogg
宝|たから|treasure|noun|ja_n3c_vocab_208.ogg
唯|ただ|mere|adv|ja_n3c_vocab_209.ogg
畳む|たたむ|to fold|verb|ja_n3c_vocab_210.ogg
束|たば|bunch|noun|ja_n3c_vocab_211.ogg
溜める|ためる|to accumulate|verb|ja_n3c_vocab_212.ogg
団体|だんたい|organization|noun|ja_n3c_vocab_213.ogg
担当|たんとう|charge|noun|ja_n3c_vocab_214.ogg
単に|たんに|simply|adv|ja_n3c_vocab_215.ogg
地位|ちい|position|noun|ja_n3c_vocab_216.ogg
知恵|ちえ|wisdom|noun|ja_n3c_vocab_217.ogg
近頃|ちかごろ|lately|noun|ja_n3c_vocab_218.ogg
地区|ちく|district|noun|ja_n3c_vocab_219.ogg
注|ちゅう|annotation|noun|ja_n3c_vocab_220.ogg
中央|ちゅうおう|central|noun|ja_n3c_vocab_221.ogg
駐車|ちゅうしゃ|parking|noun|ja_n3c_vocab_222.ogg
通訳|つうやく|interpretation|noun|ja_n3c_vocab_223.ogg
捕まる|つかまる|to be arrested|verb|ja_n3c_vocab_224.ogg
掴む|つかむ|to seize|verb|ja_n3c_vocab_225.ogg
繋ぐ|つなぐ|to tie|verb|ja_n3c_vocab_226.ogg
繋げる|つなげる|to connect|verb|ja_n3c_vocab_227.ogg
翼|つばさ|wings|noun|ja_n3c_vocab_228.ogg
罪|つみ|crime|noun|ja_n3c_vocab_229.ogg
積む|つむ|to pile up|verb|ja_n3c_vocab_230.ogg
詰める|つめる|to pack|verb|ja_n3c_vocab_231.ogg
程度|ていど|degree|noun|ja_n3c_vocab_232.ogg
敵|てき|enemy|noun|ja_n3c_vocab_233.ogg
適する|てきする|to fit|verb|ja_n3c_vocab_234.ogg
適用|てきよう|applying|noun|ja_n3c_vocab_235.ogg
哲学|てつがく|philosophy|noun|ja_n3c_vocab_236.ogg
鉄道|てつどう|railway|noun|ja_n3c_vocab_237.ogg
徹夜|てつや|staying up all night|noun|ja_n3c_vocab_238.ogg
天候|てんこう|weather|noun|ja_n3c_vocab_239.ogg
答案|とうあん|examination paper|noun|ja_n3c_vocab_240.ogg
銅貨|どうか|copper coin|noun|ja_n3c_vocab_241.ogg
動詞|どうし|verb|noun|ja_n3c_vocab_242.ogg
道徳|どうとく|morals|noun|ja_n3c_vocab_243.ogg
東洋|とうよう|Orient|noun|ja_n3c_vocab_244.ogg
独身|どくしん|single|noun|ja_n3c_vocab_245.ogg
独立|どくりつ|independence|noun|ja_n3c_vocab_246.ogg
登山|とざん|mountain-climbing|noun|ja_n3c_vocab_247.ogg
途端|とたん|just|noun|ja_n3c_vocab_248.ogg
虎|とら|tiger|noun|ja_n3c_vocab_249.ogg
内容|ないよう|subject|noun|ja_n3c_vocab_250.ogg
流す|ながす|to drain|verb|ja_n3c_vocab_251.ogg
眺める|ながめる|to view|verb|ja_n3c_vocab_252.ogg
流れる|ながれる|to flow|verb|ja_n3c_vocab_253.ogg
殴る|なぐる|to strike|verb|ja_n3c_vocab_254.ogg
謎|なぞ|riddle|noun|ja_n3c_vocab_255.ogg
納得|なっとく|consent|noun|ja_n3c_vocab_256.ogg
怠ける|なまける|to be idle|verb|ja_n3c_vocab_257.ogg
涙|なみだ|tear|noun|ja_n3c_vocab_258.ogg
悩む|なやむ|to agonize|verb|ja_n3c_vocab_259.ogg
鳴らす|ならす|to ring|verb|ja_n3c_vocab_260.ogg
縄|なわ|rope|noun|ja_n3c_vocab_261.ogg
日常|にちじょう|ordinary|noun|ja_n3c_vocab_262.ogg
日光|にっこう|sunlight|noun|ja_n3c_vocab_263.ogg
抜く|ぬく|to extract|verb|ja_n3c_vocab_264.ogg
抜ける|ぬける|to come out|verb|ja_n3c_vocab_265.ogg
濡らす|ぬらす|to wet|verb|ja_n3c_vocab_266.ogg
鼠|ねずみ|mouse|noun|ja_n3c_vocab_267.ogg
熱帯|ねったい|tropics|noun|ja_n3c_vocab_268.ogg
熱中|ねっちゅう|enthusiasm|noun|ja_n3c_vocab_269.ogg
農家|のうか|farmer|noun|ja_n3c_vocab_270.ogg
農業|のうぎょう|agriculture|noun|ja_n3c_vocab_271.ogg
農民|のうみん|farmers|noun|ja_n3c_vocab_272.ogg
軒|のき|eaves|noun|ja_n3c_vocab_273.ogg
灰|はい|ash|noun|ja_n3c_vocab_274.ogg
俳優|はいゆう|actor|noun|ja_n3c_vocab_275.ogg
拍手|はくしゅ|clapping hands|noun|ja_n3c_vocab_276.ogg
莫大|ばくだい|enormous|noun|ja_n3c_vocab_277.ogg
爆発|ばくはつ|explosion|noun|ja_n3c_vocab_278.ogg
破産|はさん|bankruptcy|noun|ja_n3c_vocab_279.ogg
旗|はた|flag|noun|ja_n3c_vocab_280.ogg
裸|はだか|naked|noun|ja_n3c_vocab_281.ogg
罰する|ばっする|to punish|verb|ja_n3c_vocab_282.ogg
発展|はってん|development|noun|ja_n3c_vocab_283.ogg
派手|はで|showy|noun|ja_n3c_vocab_284.ogg
放す|はなす|to separate|verb|ja_n3c_vocab_285.ogg
幅|はば|width|noun|ja_n3c_vocab_286.ogg
省く|はぶく|to omit|verb|ja_n3c_vocab_287.ogg
流行る|はやる|to be popular|verb|ja_n3c_vocab_288.ogg
腹|はら|abdomen|noun|ja_n3c_vocab_289.ogg
針|はり|needle|noun|ja_n3c_vocab_290.ogg
範囲|はんい|extent|noun|ja_n3c_vocab_291.ogg
反抗|はんこう|opposition|noun|ja_n3c_vocab_292.ogg
反省|はんせい|reflection|noun|ja_n3c_vocab_293.ogg
販売|はんばい|sale|noun|ja_n3c_vocab_294.ogg
独り|ひとり|alone|noun|ja_n3c_vocab_295.ogg
紐|ひも|string|noun|ja_n3c_vocab_296.ogg
費用|ひよう|cost|noun|ja_n3c_vocab_297.ogg
秒|びょう|second|noun|ja_n3c_vocab_298.ogg
評価|ひょうか|assessment|noun|ja_n3c_vocab_299.ogg
風景|ふうけい|scenery|noun|ja_n3c_vocab_300.ogg
服装|ふくそう|clothes|noun|ja_n3c_vocab_301.ogg
含む|ふくむ|to contain|verb|ja_n3c_vocab_302.ogg
含める|ふくめる|to include|verb|ja_n3c_vocab_303.ogg
双子|ふたご|twins|noun|ja_n3c_vocab_304.ogg
打つ|ぶつ|to hit|verb|ja_n3c_vocab_305.ogg
物質|ぶっしつ|material|noun|ja_n3c_vocab_306.ogg
筆|ふで|writing brush|noun|ja_n3c_vocab_307.ogg
震える|ふるえる|to shiver|verb|ja_n3c_vocab_308.ogg
触れる|ふれる|to touch|verb|ja_n3c_vocab_309.ogg
雰囲気|ふんいき|atmosphere|noun|ja_n3c_vocab_310.ogg
塀|へい|wall|noun|ja_n3c_vocab_311.ogg
平均|へいきん|equilibrium|noun|ja_n3c_vocab_312.ogg
変更|へんこう|change|noun|ja_n3c_vocab_313.ogg
包装|ほうそう|packing|noun|ja_n3c_vocab_314.ogg
吠える|ほえる|to bark|verb|ja_n3c_vocab_315.ogg
保証|ほしょう|guarantee|noun|ja_n3c_vocab_316.ogg
保存|ほぞん|preservation|noun|ja_n3c_vocab_317.ogg
仏|ほとけ|Buddha|noun|ja_n3c_vocab_318.ogg
骨|ほね|bone|noun|ja_n3c_vocab_319.ogg
炎|ほのお|flame|noun|ja_n3c_vocab_320.ogg
頬|ほお|cheek|noun|ja_n3c_vocab_321.ogg
迷子|まいご|lost child|noun|ja_n3c_vocab_322.ogg
任せる|まかせる|to entrust to another|verb|ja_n3c_vocab_323.ogg
巻く|まく|to wind|verb|ja_n3c_vocab_324.ogg
孫|まご|grandchild|noun|ja_n3c_vocab_325.ogg
増す|ます|to increase|verb|ja_n3c_vocab_326.ogg
真似|まね|mimicry|noun|ja_n3c_vocab_327.ogg
裁く|さばく|to judge|verb|ja_n3c_vocab_328.ogg
志望|しぼう|wish|noun|ja_n3c_vocab_329.ogg
擦る|する|to rub|verb|ja_n3c_vocab_330.ogg
精算|せいさん|exact calculation|noun|ja_n3c_vocab_331.ogg
沿う|そう|to run along|verb|ja_n3c_vocab_332.ogg
盾|たて|shield|noun|ja_n3c_vocab_333.ogg
挑戦|ちょうせん|challenge|noun|ja_n3c_vocab_334.ogg
治療|ちりょう|medical treatment|noun|ja_n3c_vocab_335.ogg
動揺|どうよう|disturbance|noun|ja_n3c_vocab_336.ogg
脳|のう|brain|noun|ja_n3c_vocab_337.ogg
碑|ひ|stone monument bearing an inscription|noun|ja_n3c_vocab_338.ogg
保護|ほご|care|noun|ja_n3c_vocab_339.ogg
捲る|めくる|to turn over|verb|ja_n3c_vocab_340.ogg
弱まる|よわまる|to weaken|verb|ja_n3c_vocab_341.ogg
枠|わく|frame|noun|ja_n3c_vocab_342.ogg
指導|しどう|leadership|noun|ja_n3c_vocab_343.ogg
重視|じゅうし|importance|noun|ja_n3c_vocab_344.ogg
条件|じょうけん|conditions|noun|ja_n3c_vocab_345.ogg
常識|じょうしき|common sense|noun|ja_n3c_vocab_346.ogg
消費|しょうひ|consumption|noun|ja_n3c_vocab_347.ogg
消防|しょうぼう|fire fighting|noun|ja_n3c_vocab_348.ogg
省略|しょうりゃく|omission|noun|ja_n3c_vocab_349.ogg
真剣|しんけん|seriousness|noun|ja_n3c_vocab_350.ogg
審判|しんぱん|umpire|noun|ja_n3c_vocab_351.ogg
清潔|せいけつ|clean|noun|ja_n3c_vocab_352.ogg
贅沢|ぜいたく|luxury|noun|ja_n3c_vocab_353.ogg
石炭|せきたん|coal|noun|ja_n3c_vocab_354.ogg
異常|いじょう|strangeness|noun|ja_n3c_vocab_355.ogg
従兄弟|いとこ|cousin|noun|ja_n3c_vocab_356.ogg
宇宙|うちゅう|universe|noun|ja_n3c_vocab_357.ogg
影響|えいきょう|influence|noun|ja_n3c_vocab_358.ogg
衛星|えいせい|satellite|noun|ja_n3c_vocab_359.ogg
栄養|えいよう|nutrition|noun|ja_n3c_vocab_360.ogg
笑顔|えがお|smile|noun|ja_n3c_vocab_361.ogg
横断|おうだん|crossing|noun|ja_n3c_vocab_362.ogg
改善|かいぜん|betterment|noun|ja_n3c_vocab_363.ogg
覚悟|かくご|resolution|noun|ja_n3c_vocab_364.ogg
髪の毛|かみのけ|hair|noun|ja_n3c_vocab_365.ogg
監督|かんとく|supervision|noun|ja_n3c_vocab_366.ogg
禁煙|きんえん|No Smoking|noun|ja_n3c_vocab_367.ogg
区別|くべつ|distinction|noun|ja_n3c_vocab_368.ogg
化粧|けしょう|make-up|noun|ja_n3c_vocab_369.ogg
血液|けつえき|blood|noun|ja_n3c_vocab_370.ogg
豪華|ごうか|luxurious|noun|ja_n3c_vocab_371.ogg
光景|こうけい|scene|noun|ja_n3c_vocab_372.ogg
攻撃|こうげき|attack|noun|ja_n3c_vocab_373.ogg
候補|こうほ|candidacy|noun|ja_n3c_vocab_374.ogg
故郷|こきょう|hometown|noun|ja_n3c_vocab_375.ogg
胡椒|こしょう|pepper|noun|ja_n3c_vocab_376.ogg
混乱|こんらん|chaos|noun|ja_n3c_vocab_377.ogg
裁判|さいばん|trial|noun|ja_n3c_vocab_378.ogg
蒸し暑い|むしあつい|humid|adj|ja_n3c_vocab_379.ogg
虫歯|むしば|cavity|noun|ja_n3c_vocab_380.ogg
愉快|ゆかい|pleasant|noun|ja_n3c_vocab_381.ogg
余裕|よゆう|excess|noun|ja_n3c_vocab_382.ogg
逮捕|たいほ|arrest|noun|ja_n3c_vocab_383.ogg
単位|たんい|credit|noun|ja_n3c_vocab_384.ogg
抵抗|ていこう|resistance|noun|ja_n3c_vocab_385.ogg
徹底|てってい|thoroughness|noun|ja_n3c_vocab_386.ogg
典型|てんけい|type|noun|ja_n3c_vocab_387.ogg
    """.trimIndent().lines().map { line ->
        val p = line.split('|')
        ScopeWord(p[0], p[1], p[2], p[3], p[4])
    }

    val japaneseN3GrowthUnits: List<UnitPayload> by lazy {
        val all = WORDS
        listOf(
            unit(id = 56, courseId = 2, title = "Unit 23: Japanese N3 Vocabulary V", description = "Work, society and daily life at N3 level", orderIndex = 22) {
            lesson(id = 16000, title = "Vocabulary: 種類 - 物音", orderIndex = 0)
            lesson(id = 16001, title = "Vocabulary: 友情 - 減少", orderIndex = 1)
            lesson(id = 16002, title = "Vocabulary: 全身 - 中身", orderIndex = 2)
            lesson(id = 16003, title = "Vocabulary: 握る - 分野", orderIndex = 3)
            lesson(id = 16004, title = "Vocabulary: 交ぜる - 集団", orderIndex = 4)
            lesson(id = 16005, title = "Vocabulary: 障害 - 製造", orderIndex = 5)
            lesson(id = 16006, title = "Vocabulary: 石油 - 刈る", orderIndex = 6)
            lesson(id = 16007, title = "Vocabulary: 皮 - 企業", orderIndex = 7)
            lesson(id = 16008, title = "Vocabulary: 技師 - 休息", orderIndex = 8)
            lesson(id = 16009, title = "Vocabulary: 行儀 - 緊張", orderIndex = 9)
            lesson(id = 16010, title = "Vocabulary: 筋肉 - 組", orderIndex = 10)
            lesson(id = 16011, title = "Vocabulary: 組む - 掲示", orderIndex = 11)
            lesson(id = 16012, title = "Vocabulary: 劇場 - 恋人", orderIndex = 12)
            lesson(id = 16013, title = "Vocabulary: 航空 - 国籍", orderIndex = 13)
            lesson(id = 16014, title = "Vocabulary: 克服 - 好み", orderIndex = 14)
            lesson(id = 16015, title = "Vocabulary: 小麦 - 裂く", orderIndex = 15)
            lesson(id = 16016, title = "Vocabulary: 桜 - 魅力", orderIndex = 16)
            lesson(id = 16017, title = "Vocabulary: 蒸す - 元", orderIndex = 17)
            lesson(id = 16018, title = "Vocabulary: 基づく - 唯一", orderIndex = 18)
            lesson(id = 16019, title = "Vocabulary: 優勝 - 余分", orderIndex = 19)
            lesson(id = 16020, title = "Vocabulary: 予防 - 例", orderIndex = 20)
            lesson(id = 16021, title = "Vocabulary: 例外 - 渦", orderIndex = 21)
            lesson(id = 16022, title = "Vocabulary: 縁 - 規制", orderIndex = 22)
            lesson(id = 16023, title = "Vocabulary: 丘陵 - 象", orderIndex = 23)
            lesson(id = 16024, title = "Reading: 日本語の勉強", orderIndex = 24)
            challenge(id = 660000000, lessonId = 16000, type = ChallengeType.INTRO, question = "variety", orderIndex = 0) {
                option(id = 2050000000, text = "種類", romaji = "しゅるい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_0.ogg")
            }
            challenge(id = 660000001, lessonId = 16000, type = ChallengeType.INTRO, question = "all", orderIndex = 1) {
                option(id = 2050000001, text = "あらゆる", romaji = "あらゆる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_1.ogg")
            }
            challenge(id = 660000002, lessonId = 16000, type = ChallengeType.INTRO, question = "impressions", orderIndex = 2) {
                option(id = 2050000002, text = "感想", romaji = "かんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_2.ogg")
            }
            challenge(id = 660000003, lessonId = 16000, type = ChallengeType.INTRO, question = "relief", orderIndex = 3) {
                option(id = 2050000003, text = "救助", romaji = "きゅうじょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_3.ogg")
            }
            challenge(id = 660000004, lessonId = 16000, type = ChallengeType.INTRO, question = "pain", orderIndex = 4) {
                option(id = 2050000004, text = "苦痛", romaji = "くつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_4.ogg")
            }
            challenge(id = 660000005, lessonId = 16000, type = ChallengeType.INTRO, question = "body", orderIndex = 5) {
                option(id = 2050000005, text = "身", romaji = "み", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_5.ogg")
            }
            challenge(id = 660000006, lessonId = 16000, type = ChallengeType.INTRO, question = "card", orderIndex = 6) {
                option(id = 2050000006, text = "名刺", romaji = "めいし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_6.ogg")
            }
            challenge(id = 660000007, lessonId = 16000, type = ChallengeType.INTRO, question = "sounds", orderIndex = 7) {
                option(id = 2050000007, text = "物音", romaji = "ものおと", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_7.ogg")
            }
            challenge(id = 660000008, lessonId = 16000, type = ChallengeType.SELECT, question = "Which word means 'variety'?", orderIndex = 8) {
                option(id = 2050000008, text = "あらゆる", romaji = "あらゆる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_1.ogg")
                option(id = 2050000009, text = "感想", romaji = "かんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_2.ogg")
                option(id = 2050000010, text = "種類", romaji = "しゅるい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_0.ogg")
            }
            challenge(id = 660000009, lessonId = 16000, type = ChallengeType.SELECT, question = "Which word means 'all'?", orderIndex = 9) {
                option(id = 2050000011, text = "あらゆる", romaji = "あらゆる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_1.ogg")
                option(id = 2050000012, text = "感想", romaji = "かんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_2.ogg")
                option(id = 2050000013, text = "種類", romaji = "しゅるい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_0.ogg")
            }
            challenge(id = 660000010, lessonId = 16000, type = ChallengeType.SELECT, question = "Which word means 'impressions'?", orderIndex = 10) {
                option(id = 2050000014, text = "あらゆる", romaji = "あらゆる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_1.ogg")
                option(id = 2050000015, text = "感想", romaji = "かんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_2.ogg")
                option(id = 2050000016, text = "種類", romaji = "しゅるい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_0.ogg")
            }
            challenge(id = 660000011, lessonId = 16000, type = ChallengeType.SELECT, question = "Which word means 'relief'?", orderIndex = 11) {
                option(id = 2050000017, text = "あらゆる", romaji = "あらゆる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_1.ogg")
                option(id = 2050000018, text = "救助", romaji = "きゅうじょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_3.ogg")
                option(id = 2050000019, text = "種類", romaji = "しゅるい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_0.ogg")
            }
            challenge(id = 660000012, lessonId = 16000, type = ChallengeType.SELECT, question = "Which word means 'pain'?", orderIndex = 12) {
                option(id = 2050000020, text = "あらゆる", romaji = "あらゆる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_1.ogg")
                option(id = 2050000021, text = "種類", romaji = "しゅるい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_0.ogg")
                option(id = 2050000022, text = "苦痛", romaji = "くつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_4.ogg")
            }
            challenge(id = 660000013, lessonId = 16000, type = ChallengeType.SELECT, question = "Which word means 'body'?", orderIndex = 13) {
                option(id = 2050000023, text = "あらゆる", romaji = "あらゆる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_1.ogg")
                option(id = 2050000024, text = "種類", romaji = "しゅるい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_0.ogg")
                option(id = 2050000025, text = "身", romaji = "み", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_5.ogg")
            }
            challenge(id = 660000014, lessonId = 16000, type = ChallengeType.SELECT, question = "Which word means 'card'?", orderIndex = 14) {
                option(id = 2050000026, text = "あらゆる", romaji = "あらゆる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_1.ogg")
                option(id = 2050000027, text = "名刺", romaji = "めいし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_6.ogg")
                option(id = 2050000028, text = "種類", romaji = "しゅるい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_0.ogg")
            }
            challenge(id = 660000015, lessonId = 16000, type = ChallengeType.SELECT, question = "Which word means 'sounds'?", orderIndex = 15) {
                option(id = 2050000029, text = "あらゆる", romaji = "あらゆる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_1.ogg")
                option(id = 2050000030, text = "物音", romaji = "ものおと", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_7.ogg")
                option(id = 2050000031, text = "種類", romaji = "しゅるい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_0.ogg")
            }
            challenge(id = 660000016, lessonId = 16001, type = ChallengeType.INTRO, question = "friendship", orderIndex = 0) {
                option(id = 2050000032, text = "友情", romaji = "ゆうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_8.ogg")
            }
            challenge(id = 660000017, lessonId = 16001, type = ChallengeType.INTRO, question = "able", orderIndex = 1) {
                option(id = 2050000033, text = "有能", romaji = "ゆうのう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_9.ogg")
            }
            challenge(id = 660000018, lessonId = 16001, type = ChallengeType.INTRO, question = "estimate", orderIndex = 2) {
                option(id = 2050000034, text = "予算", romaji = "よさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_10.ogg")
            }
            challenge(id = 660000019, lessonId = 16001, type = ChallengeType.INTRO, question = "ideal", orderIndex = 3) {
                option(id = 2050000035, text = "理想", romaji = "りそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_11.ogg")
            }
            challenge(id = 660000020, lessonId = 16001, type = ChallengeType.INTRO, question = "association", orderIndex = 4) {
                option(id = 2050000036, text = "連想", romaji = "れんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_12.ogg")
            }
            challenge(id = 660000021, lessonId = 16001, type = ChallengeType.INTRO, question = "abuse", orderIndex = 5) {
                option(id = 2050000037, text = "悪口", romaji = "わるくち", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_13.ogg")
            }
            challenge(id = 660000022, lessonId = 16001, type = ChallengeType.INTRO, question = "to be buried", orderIndex = 6) {
                option(id = 2050000038, text = "埋まる", romaji = "うまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_14.ogg")
            }
            challenge(id = 660000023, lessonId = 16001, type = ChallengeType.INTRO, question = "decrease", orderIndex = 7) {
                option(id = 2050000039, text = "減少", romaji = "げんしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_15.ogg")
            }
            challenge(id = 660000024, lessonId = 16001, type = ChallengeType.SELECT, question = "Which word means 'friendship'?", orderIndex = 8) {
                option(id = 2050000040, text = "予算", romaji = "よさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_10.ogg")
                option(id = 2050000041, text = "友情", romaji = "ゆうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_8.ogg")
                option(id = 2050000042, text = "有能", romaji = "ゆうのう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_9.ogg")
            }
            challenge(id = 660000025, lessonId = 16001, type = ChallengeType.SELECT, question = "Which word means 'able'?", orderIndex = 9) {
                option(id = 2050000043, text = "予算", romaji = "よさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_10.ogg")
                option(id = 2050000044, text = "友情", romaji = "ゆうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_8.ogg")
                option(id = 2050000045, text = "有能", romaji = "ゆうのう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_9.ogg")
            }
            challenge(id = 660000026, lessonId = 16001, type = ChallengeType.SELECT, question = "Which word means 'estimate'?", orderIndex = 10) {
                option(id = 2050000046, text = "予算", romaji = "よさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_10.ogg")
                option(id = 2050000047, text = "友情", romaji = "ゆうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_8.ogg")
                option(id = 2050000048, text = "有能", romaji = "ゆうのう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_9.ogg")
            }
            challenge(id = 660000027, lessonId = 16001, type = ChallengeType.SELECT, question = "Which word means 'ideal'?", orderIndex = 11) {
                option(id = 2050000049, text = "友情", romaji = "ゆうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_8.ogg")
                option(id = 2050000050, text = "有能", romaji = "ゆうのう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_9.ogg")
                option(id = 2050000051, text = "理想", romaji = "りそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_11.ogg")
            }
            challenge(id = 660000028, lessonId = 16001, type = ChallengeType.SELECT, question = "Which word means 'association'?", orderIndex = 12) {
                option(id = 2050000052, text = "友情", romaji = "ゆうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_8.ogg")
                option(id = 2050000053, text = "有能", romaji = "ゆうのう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_9.ogg")
                option(id = 2050000054, text = "連想", romaji = "れんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_12.ogg")
            }
            challenge(id = 660000029, lessonId = 16001, type = ChallengeType.SELECT, question = "Which word means 'abuse'?", orderIndex = 13) {
                option(id = 2050000055, text = "友情", romaji = "ゆうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_8.ogg")
                option(id = 2050000056, text = "悪口", romaji = "わるくち", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_13.ogg")
                option(id = 2050000057, text = "有能", romaji = "ゆうのう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_9.ogg")
            }
            challenge(id = 660000030, lessonId = 16001, type = ChallengeType.SELECT, question = "Which word means 'to be buried'?", orderIndex = 14) {
                option(id = 2050000058, text = "友情", romaji = "ゆうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_8.ogg")
                option(id = 2050000059, text = "埋まる", romaji = "うまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_14.ogg")
                option(id = 2050000060, text = "有能", romaji = "ゆうのう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_9.ogg")
            }
            challenge(id = 660000031, lessonId = 16001, type = ChallengeType.SELECT, question = "Which word means 'decrease'?", orderIndex = 15) {
                option(id = 2050000061, text = "友情", romaji = "ゆうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_8.ogg")
                option(id = 2050000062, text = "有能", romaji = "ゆうのう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_9.ogg")
                option(id = 2050000063, text = "減少", romaji = "げんしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_15.ogg")
            }
            challenge(id = 660000032, lessonId = 16002, type = ChallengeType.INTRO, question = "the whole body", orderIndex = 0) {
                option(id = 2050000064, text = "全身", romaji = "ぜんしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_16.ogg")
            }
            challenge(id = 660000033, lessonId = 16002, type = ChallengeType.INTRO, question = "whole", orderIndex = 1) {
                option(id = 2050000065, text = "全体", romaji = "ぜんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_17.ogg")
            }
            challenge(id = 660000034, lessonId = 16002, type = ChallengeType.INTRO, question = "temperature", orderIndex = 2) {
                option(id = 2050000066, text = "体温", romaji = "たいおん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_18.ogg")
            }
            challenge(id = 660000035, lessonId = 16002, type = ChallengeType.INTRO, question = "title", orderIndex = 3) {
                option(id = 2050000067, text = "題名", romaji = "だいめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_19.ogg")
            }
            challenge(id = 660000036, lessonId = 16002, type = ChallengeType.INTRO, question = "to raise", orderIndex = 4) {
                option(id = 2050000068, text = "高める", romaji = "たかめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_20.ogg")
            }
            challenge(id = 660000037, lessonId = 16002, type = ChallengeType.INTRO, question = "seed", orderIndex = 5) {
                option(id = 2050000069, text = "種", romaji = "たね", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_21.ogg")
            }
            challenge(id = 660000038, lessonId = 16002, type = ChallengeType.INTRO, question = "time", orderIndex = 6) {
                option(id = 2050000070, text = "手間", romaji = "てま", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_22.ogg")
            }
            challenge(id = 660000039, lessonId = 16002, type = ChallengeType.INTRO, question = "content", orderIndex = 7) {
                option(id = 2050000071, text = "中身", romaji = "なかみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_23.ogg")
            }
            challenge(id = 660000040, lessonId = 16002, type = ChallengeType.SELECT, question = "Which word means 'the whole body'?", orderIndex = 8) {
                option(id = 2050000072, text = "体温", romaji = "たいおん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_18.ogg")
                option(id = 2050000073, text = "全体", romaji = "ぜんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_17.ogg")
                option(id = 2050000074, text = "全身", romaji = "ぜんしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_16.ogg")
            }
            challenge(id = 660000041, lessonId = 16002, type = ChallengeType.SELECT, question = "Which word means 'whole'?", orderIndex = 9) {
                option(id = 2050000075, text = "体温", romaji = "たいおん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_18.ogg")
                option(id = 2050000076, text = "全体", romaji = "ぜんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_17.ogg")
                option(id = 2050000077, text = "全身", romaji = "ぜんしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_16.ogg")
            }
            challenge(id = 660000042, lessonId = 16002, type = ChallengeType.SELECT, question = "Which word means 'temperature'?", orderIndex = 10) {
                option(id = 2050000078, text = "体温", romaji = "たいおん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_18.ogg")
                option(id = 2050000079, text = "全体", romaji = "ぜんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_17.ogg")
                option(id = 2050000080, text = "全身", romaji = "ぜんしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_16.ogg")
            }
            challenge(id = 660000043, lessonId = 16002, type = ChallengeType.SELECT, question = "Which word means 'title'?", orderIndex = 11) {
                option(id = 2050000081, text = "全体", romaji = "ぜんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_17.ogg")
                option(id = 2050000082, text = "全身", romaji = "ぜんしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_16.ogg")
                option(id = 2050000083, text = "題名", romaji = "だいめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_19.ogg")
            }
            challenge(id = 660000044, lessonId = 16002, type = ChallengeType.SELECT, question = "Which word means 'to raise'?", orderIndex = 12) {
                option(id = 2050000084, text = "全体", romaji = "ぜんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_17.ogg")
                option(id = 2050000085, text = "全身", romaji = "ぜんしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_16.ogg")
                option(id = 2050000086, text = "高める", romaji = "たかめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_20.ogg")
            }
            challenge(id = 660000045, lessonId = 16002, type = ChallengeType.SELECT, question = "Which word means 'seed'?", orderIndex = 13) {
                option(id = 2050000087, text = "全体", romaji = "ぜんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_17.ogg")
                option(id = 2050000088, text = "全身", romaji = "ぜんしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_16.ogg")
                option(id = 2050000089, text = "種", romaji = "たね", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_21.ogg")
            }
            challenge(id = 660000046, lessonId = 16002, type = ChallengeType.SELECT, question = "Which word means 'time'?", orderIndex = 14) {
                option(id = 2050000090, text = "全体", romaji = "ぜんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_17.ogg")
                option(id = 2050000091, text = "全身", romaji = "ぜんしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_16.ogg")
                option(id = 2050000092, text = "手間", romaji = "てま", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_22.ogg")
            }
            challenge(id = 660000047, lessonId = 16002, type = ChallengeType.SELECT, question = "Which word means 'content'?", orderIndex = 15) {
                option(id = 2050000093, text = "中身", romaji = "なかみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_23.ogg")
                option(id = 2050000094, text = "全体", romaji = "ぜんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_17.ogg")
                option(id = 2050000095, text = "全身", romaji = "ぜんしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_16.ogg")
            }
            challenge(id = 660000048, lessonId = 16003, type = ChallengeType.INTRO, question = "to grasp", orderIndex = 0) {
                option(id = 2050000096, text = "握る", romaji = "にぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_24.ogg")
            }
            challenge(id = 660000049, lessonId = 16003, type = ChallengeType.INTRO, question = "to leave", orderIndex = 1) {
                option(id = 2050000097, text = "残す", romaji = "のこす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_25.ogg")
            }
            challenge(id = 660000050, lessonId = 16003, type = ChallengeType.INTRO, question = "negation", orderIndex = 2) {
                option(id = 2050000098, text = "否定", romaji = "ひてい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_26.ogg")
            }
            challenge(id = 660000051, lessonId = 16003, type = ChallengeType.INTRO, question = "equal", orderIndex = 3) {
                option(id = 2050000099, text = "等しい", romaji = "ひとしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_27.ogg")
            }
            challenge(id = 660000052, lessonId = 16003, type = ChallengeType.INTRO, question = "to cool", orderIndex = 4) {
                option(id = 2050000100, text = "冷やす", romaji = "ひやす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_28.ogg")
            }
            challenge(id = 660000053, lessonId = 16003, type = ChallengeType.INTRO, question = "equality", orderIndex = 5) {
                option(id = 2050000101, text = "平等", romaji = "びょうどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_29.ogg")
            }
            challenge(id = 660000054, lessonId = 16003, type = ChallengeType.INTRO, question = "married couple", orderIndex = 6) {
                option(id = 2050000102, text = "夫婦", romaji = "ふうふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_30.ogg")
            }
            challenge(id = 660000055, lessonId = 16003, type = ChallengeType.INTRO, question = "field", orderIndex = 7) {
                option(id = 2050000103, text = "分野", romaji = "ぶんや", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_31.ogg")
            }
            challenge(id = 660000056, lessonId = 16003, type = ChallengeType.SELECT, question = "Which word means 'to grasp'?", orderIndex = 8) {
                option(id = 2050000104, text = "否定", romaji = "ひてい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_26.ogg")
                option(id = 2050000105, text = "握る", romaji = "にぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_24.ogg")
                option(id = 2050000106, text = "残す", romaji = "のこす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_25.ogg")
            }
            challenge(id = 660000057, lessonId = 16003, type = ChallengeType.SELECT, question = "Which word means 'to leave'?", orderIndex = 9) {
                option(id = 2050000107, text = "否定", romaji = "ひてい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_26.ogg")
                option(id = 2050000108, text = "握る", romaji = "にぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_24.ogg")
                option(id = 2050000109, text = "残す", romaji = "のこす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_25.ogg")
            }
            challenge(id = 660000058, lessonId = 16003, type = ChallengeType.SELECT, question = "Which word means 'negation'?", orderIndex = 10) {
                option(id = 2050000110, text = "否定", romaji = "ひてい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_26.ogg")
                option(id = 2050000111, text = "握る", romaji = "にぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_24.ogg")
                option(id = 2050000112, text = "残す", romaji = "のこす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_25.ogg")
            }
            challenge(id = 660000059, lessonId = 16003, type = ChallengeType.SELECT, question = "Which word means 'equal'?", orderIndex = 11) {
                option(id = 2050000113, text = "握る", romaji = "にぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_24.ogg")
                option(id = 2050000114, text = "残す", romaji = "のこす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_25.ogg")
                option(id = 2050000115, text = "等しい", romaji = "ひとしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_27.ogg")
            }
            challenge(id = 660000060, lessonId = 16003, type = ChallengeType.SELECT, question = "Which word means 'to cool'?", orderIndex = 12) {
                option(id = 2050000116, text = "冷やす", romaji = "ひやす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_28.ogg")
                option(id = 2050000117, text = "握る", romaji = "にぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_24.ogg")
                option(id = 2050000118, text = "残す", romaji = "のこす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_25.ogg")
            }
            challenge(id = 660000061, lessonId = 16003, type = ChallengeType.SELECT, question = "Which word means 'equality'?", orderIndex = 13) {
                option(id = 2050000119, text = "平等", romaji = "びょうどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_29.ogg")
                option(id = 2050000120, text = "握る", romaji = "にぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_24.ogg")
                option(id = 2050000121, text = "残す", romaji = "のこす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_25.ogg")
            }
            challenge(id = 660000062, lessonId = 16003, type = ChallengeType.SELECT, question = "Which word means 'married couple'?", orderIndex = 14) {
                option(id = 2050000122, text = "夫婦", romaji = "ふうふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_30.ogg")
                option(id = 2050000123, text = "握る", romaji = "にぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_24.ogg")
                option(id = 2050000124, text = "残す", romaji = "のこす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_25.ogg")
            }
            challenge(id = 660000063, lessonId = 16003, type = ChallengeType.SELECT, question = "Which word means 'field'?", orderIndex = 15) {
                option(id = 2050000125, text = "分野", romaji = "ぶんや", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_31.ogg")
                option(id = 2050000126, text = "握る", romaji = "にぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_24.ogg")
                option(id = 2050000127, text = "残す", romaji = "のこす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_25.ogg")
            }
            challenge(id = 660000064, lessonId = 16004, type = ChallengeType.INTRO, question = "to be mixed", orderIndex = 0) {
                option(id = 2050000128, text = "交ぜる", romaji = "まぜる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_32.ogg")
            }
            challenge(id = 660000065, lessonId = 16004, type = ChallengeType.INTRO, question = "to grow", orderIndex = 1) {
                option(id = 2050000129, text = "生やす", romaji = "はやす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_33.ogg")
            }
            challenge(id = 660000066, lessonId = 16004, type = ChallengeType.INTRO, question = "to deepen", orderIndex = 2) {
                option(id = 2050000130, text = "深める", romaji = "ふかめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_34.ogg")
            }
            challenge(id = 660000067, lessonId = 16004, type = ChallengeType.INTRO, question = "world", orderIndex = 3) {
                option(id = 2050000131, text = "世", romaji = "よ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_35.ogg")
            }
            challenge(id = 660000068, lessonId = 16004, type = ChallengeType.INTRO, question = "expectation", orderIndex = 4) {
                option(id = 2050000132, text = "予想", romaji = "よそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_36.ogg")
            }
            challenge(id = 660000069, lessonId = 16004, type = ChallengeType.INTRO, question = "rule", orderIndex = 5) {
                option(id = 2050000133, text = "支配", romaji = "しはい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_37.ogg")
            }
            challenge(id = 660000070, lessonId = 16004, type = ChallengeType.INTRO, question = "surroundings", orderIndex = 6) {
                option(id = 2050000134, text = "周囲", romaji = "しゅうい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_38.ogg")
            }
            challenge(id = 660000071, lessonId = 16004, type = ChallengeType.INTRO, question = "group", orderIndex = 7) {
                option(id = 2050000135, text = "集団", romaji = "しゅうだん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_39.ogg")
            }
            challenge(id = 660000072, lessonId = 16004, type = ChallengeType.SELECT, question = "Which word means 'to be mixed'?", orderIndex = 8) {
                option(id = 2050000136, text = "交ぜる", romaji = "まぜる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_32.ogg")
                option(id = 2050000137, text = "深める", romaji = "ふかめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_34.ogg")
                option(id = 2050000138, text = "生やす", romaji = "はやす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_33.ogg")
            }
            challenge(id = 660000073, lessonId = 16004, type = ChallengeType.SELECT, question = "Which word means 'to grow'?", orderIndex = 9) {
                option(id = 2050000139, text = "交ぜる", romaji = "まぜる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_32.ogg")
                option(id = 2050000140, text = "深める", romaji = "ふかめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_34.ogg")
                option(id = 2050000141, text = "生やす", romaji = "はやす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_33.ogg")
            }
            challenge(id = 660000074, lessonId = 16004, type = ChallengeType.SELECT, question = "Which word means 'to deepen'?", orderIndex = 10) {
                option(id = 2050000142, text = "交ぜる", romaji = "まぜる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_32.ogg")
                option(id = 2050000143, text = "深める", romaji = "ふかめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_34.ogg")
                option(id = 2050000144, text = "生やす", romaji = "はやす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_33.ogg")
            }
            challenge(id = 660000075, lessonId = 16004, type = ChallengeType.SELECT, question = "Which word means 'world'?", orderIndex = 11) {
                option(id = 2050000145, text = "世", romaji = "よ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_35.ogg")
                option(id = 2050000146, text = "交ぜる", romaji = "まぜる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_32.ogg")
                option(id = 2050000147, text = "生やす", romaji = "はやす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_33.ogg")
            }
            challenge(id = 660000076, lessonId = 16004, type = ChallengeType.SELECT, question = "Which word means 'expectation'?", orderIndex = 12) {
                option(id = 2050000148, text = "予想", romaji = "よそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_36.ogg")
                option(id = 2050000149, text = "交ぜる", romaji = "まぜる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_32.ogg")
                option(id = 2050000150, text = "生やす", romaji = "はやす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_33.ogg")
            }
            challenge(id = 660000077, lessonId = 16004, type = ChallengeType.SELECT, question = "Which word means 'rule'?", orderIndex = 13) {
                option(id = 2050000151, text = "交ぜる", romaji = "まぜる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_32.ogg")
                option(id = 2050000152, text = "支配", romaji = "しはい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_37.ogg")
                option(id = 2050000153, text = "生やす", romaji = "はやす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_33.ogg")
            }
            challenge(id = 660000078, lessonId = 16004, type = ChallengeType.SELECT, question = "Which word means 'surroundings'?", orderIndex = 14) {
                option(id = 2050000154, text = "交ぜる", romaji = "まぜる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_32.ogg")
                option(id = 2050000155, text = "周囲", romaji = "しゅうい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_38.ogg")
                option(id = 2050000156, text = "生やす", romaji = "はやす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_33.ogg")
            }
            challenge(id = 660000079, lessonId = 16004, type = ChallengeType.SELECT, question = "Which word means 'group'?", orderIndex = 15) {
                option(id = 2050000157, text = "交ぜる", romaji = "まぜる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_32.ogg")
                option(id = 2050000158, text = "生やす", romaji = "はやす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_33.ogg")
                option(id = 2050000159, text = "集団", romaji = "しゅうだん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_39.ogg")
            }
            challenge(id = 660000080, lessonId = 16005, type = ChallengeType.INTRO, question = "obstacle", orderIndex = 0) {
                option(id = 2050000160, text = "障害", romaji = "しょうがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_40.ogg")
            }
            challenge(id = 660000081, lessonId = 16005, type = ChallengeType.INTRO, question = "study", orderIndex = 1) {
                option(id = 2050000161, text = "書斎", romaji = "しょさい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_41.ogg")
            }
            challenge(id = 660000082, lessonId = 16005, type = ChallengeType.INTRO, question = "improvement", orderIndex = 2) {
                option(id = 2050000162, text = "進歩", romaji = "しんぽ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_42.ogg")
            }
            challenge(id = 660000083, lessonId = 16005, type = ChallengeType.INTRO, question = "figure", orderIndex = 3) {
                option(id = 2050000163, text = "姿", romaji = "すがた", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_43.ogg")
            }
            challenge(id = 660000084, lessonId = 16005, type = ChallengeType.INTRO, question = "headache", orderIndex = 4) {
                option(id = 2050000164, text = "頭痛", romaji = "ずつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_44.ogg")
            }
            challenge(id = 660000085, lessonId = 16005, type = ChallengeType.INTRO, question = "nature", orderIndex = 5) {
                option(id = 2050000165, text = "性質", romaji = "せいしつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_45.ogg")
            }
            challenge(id = 660000086, lessonId = 16005, type = ChallengeType.INTRO, question = "mind", orderIndex = 6) {
                option(id = 2050000166, text = "精神", romaji = "せいしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_46.ogg")
            }
            challenge(id = 660000087, lessonId = 16005, type = ChallengeType.INTRO, question = "manufacture", orderIndex = 7) {
                option(id = 2050000167, text = "製造", romaji = "せいぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_47.ogg")
            }
            challenge(id = 660000088, lessonId = 16005, type = ChallengeType.SELECT, question = "Which word means 'obstacle'?", orderIndex = 8) {
                option(id = 2050000168, text = "書斎", romaji = "しょさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_41.ogg")
                option(id = 2050000169, text = "進歩", romaji = "しんぽ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_42.ogg")
                option(id = 2050000170, text = "障害", romaji = "しょうがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_40.ogg")
            }
            challenge(id = 660000089, lessonId = 16005, type = ChallengeType.SELECT, question = "Which word means 'study'?", orderIndex = 9) {
                option(id = 2050000171, text = "書斎", romaji = "しょさい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_41.ogg")
                option(id = 2050000172, text = "進歩", romaji = "しんぽ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_42.ogg")
                option(id = 2050000173, text = "障害", romaji = "しょうがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_40.ogg")
            }
            challenge(id = 660000090, lessonId = 16005, type = ChallengeType.SELECT, question = "Which word means 'improvement'?", orderIndex = 10) {
                option(id = 2050000174, text = "書斎", romaji = "しょさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_41.ogg")
                option(id = 2050000175, text = "進歩", romaji = "しんぽ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_42.ogg")
                option(id = 2050000176, text = "障害", romaji = "しょうがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_40.ogg")
            }
            challenge(id = 660000091, lessonId = 16005, type = ChallengeType.SELECT, question = "Which word means 'figure'?", orderIndex = 11) {
                option(id = 2050000177, text = "姿", romaji = "すがた", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_43.ogg")
                option(id = 2050000178, text = "書斎", romaji = "しょさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_41.ogg")
                option(id = 2050000179, text = "障害", romaji = "しょうがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_40.ogg")
            }
            challenge(id = 660000092, lessonId = 16005, type = ChallengeType.SELECT, question = "Which word means 'headache'?", orderIndex = 12) {
                option(id = 2050000180, text = "書斎", romaji = "しょさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_41.ogg")
                option(id = 2050000181, text = "障害", romaji = "しょうがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_40.ogg")
                option(id = 2050000182, text = "頭痛", romaji = "ずつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_44.ogg")
            }
            challenge(id = 660000093, lessonId = 16005, type = ChallengeType.SELECT, question = "Which word means 'nature'?", orderIndex = 13) {
                option(id = 2050000183, text = "性質", romaji = "せいしつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_45.ogg")
                option(id = 2050000184, text = "書斎", romaji = "しょさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_41.ogg")
                option(id = 2050000185, text = "障害", romaji = "しょうがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_40.ogg")
            }
            challenge(id = 660000094, lessonId = 16005, type = ChallengeType.SELECT, question = "Which word means 'mind'?", orderIndex = 14) {
                option(id = 2050000186, text = "書斎", romaji = "しょさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_41.ogg")
                option(id = 2050000187, text = "精神", romaji = "せいしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_46.ogg")
                option(id = 2050000188, text = "障害", romaji = "しょうがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_40.ogg")
            }
            challenge(id = 660000095, lessonId = 16005, type = ChallengeType.SELECT, question = "Which word means 'manufacture'?", orderIndex = 15) {
                option(id = 2050000189, text = "書斎", romaji = "しょさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_41.ogg")
                option(id = 2050000190, text = "製造", romaji = "せいぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_47.ogg")
                option(id = 2050000191, text = "障害", romaji = "しょうがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_40.ogg")
            }
            challenge(id = 660000096, lessonId = 16006, type = ChallengeType.INTRO, question = "oil", orderIndex = 0) {
                option(id = 2050000192, text = "石油", romaji = "せきゆ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_48.ogg")
            }
            challenge(id = 660000097, lessonId = 16006, type = ChallengeType.INTRO, question = "plan", orderIndex = 1) {
                option(id = 2050000193, text = "設計", romaji = "せっけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_49.ogg")
            }
            challenge(id = 660000098, lessonId = 16006, type = ChallengeType.INTRO, question = "impression", orderIndex = 2) {
                option(id = 2050000194, text = "印象", romaji = "いんしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_50.ogg")
            }
            challenge(id = 660000099, lessonId = 16006, type = ChallengeType.INTRO, question = "eternity", orderIndex = 3) {
                option(id = 2050000195, text = "永久", romaji = "えいきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_51.ogg")
            }
            challenge(id = 660000100, lessonId = 16006, type = ChallengeType.INTRO, question = "activity", orderIndex = 4) {
                option(id = 2050000196, text = "活躍", romaji = "かつやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_52.ogg")
            }
            challenge(id = 660000101, lessonId = 16006, type = ChallengeType.INTRO, question = "shell", orderIndex = 5) {
                option(id = 2050000197, text = "殻", romaji = "から", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_53.ogg")
            }
            challenge(id = 660000102, lessonId = 16006, type = ChallengeType.INTRO, question = "pattern", orderIndex = 6) {
                option(id = 2050000198, text = "柄", romaji = "がら", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_54.ogg")
            }
            challenge(id = 660000103, lessonId = 16006, type = ChallengeType.INTRO, question = "to cut", orderIndex = 7) {
                option(id = 2050000199, text = "刈る", romaji = "かる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_55.ogg")
            }
            challenge(id = 660000104, lessonId = 16006, type = ChallengeType.SELECT, question = "Which word means 'oil'?", orderIndex = 8) {
                option(id = 2050000200, text = "印象", romaji = "いんしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_50.ogg")
                option(id = 2050000201, text = "石油", romaji = "せきゆ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_48.ogg")
                option(id = 2050000202, text = "設計", romaji = "せっけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_49.ogg")
            }
            challenge(id = 660000105, lessonId = 16006, type = ChallengeType.SELECT, question = "Which word means 'plan'?", orderIndex = 9) {
                option(id = 2050000203, text = "印象", romaji = "いんしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_50.ogg")
                option(id = 2050000204, text = "石油", romaji = "せきゆ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_48.ogg")
                option(id = 2050000205, text = "設計", romaji = "せっけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_49.ogg")
            }
            challenge(id = 660000106, lessonId = 16006, type = ChallengeType.SELECT, question = "Which word means 'impression'?", orderIndex = 10) {
                option(id = 2050000206, text = "印象", romaji = "いんしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_50.ogg")
                option(id = 2050000207, text = "石油", romaji = "せきゆ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_48.ogg")
                option(id = 2050000208, text = "設計", romaji = "せっけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_49.ogg")
            }
            challenge(id = 660000107, lessonId = 16006, type = ChallengeType.SELECT, question = "Which word means 'eternity'?", orderIndex = 11) {
                option(id = 2050000209, text = "永久", romaji = "えいきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_51.ogg")
                option(id = 2050000210, text = "石油", romaji = "せきゆ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_48.ogg")
                option(id = 2050000211, text = "設計", romaji = "せっけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_49.ogg")
            }
            challenge(id = 660000108, lessonId = 16006, type = ChallengeType.SELECT, question = "Which word means 'activity'?", orderIndex = 12) {
                option(id = 2050000212, text = "活躍", romaji = "かつやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_52.ogg")
                option(id = 2050000213, text = "石油", romaji = "せきゆ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_48.ogg")
                option(id = 2050000214, text = "設計", romaji = "せっけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_49.ogg")
            }
            challenge(id = 660000109, lessonId = 16006, type = ChallengeType.SELECT, question = "Which word means 'shell'?", orderIndex = 13) {
                option(id = 2050000215, text = "殻", romaji = "から", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_53.ogg")
                option(id = 2050000216, text = "石油", romaji = "せきゆ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_48.ogg")
                option(id = 2050000217, text = "設計", romaji = "せっけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_49.ogg")
            }
            challenge(id = 660000110, lessonId = 16006, type = ChallengeType.SELECT, question = "Which word means 'pattern'?", orderIndex = 14) {
                option(id = 2050000218, text = "柄", romaji = "がら", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_54.ogg")
                option(id = 2050000219, text = "石油", romaji = "せきゆ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_48.ogg")
                option(id = 2050000220, text = "設計", romaji = "せっけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_49.ogg")
            }
            challenge(id = 660000111, lessonId = 16006, type = ChallengeType.SELECT, question = "Which word means 'to cut'?", orderIndex = 15) {
                option(id = 2050000221, text = "刈る", romaji = "かる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_55.ogg")
                option(id = 2050000222, text = "石油", romaji = "せきゆ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_48.ogg")
                option(id = 2050000223, text = "設計", romaji = "せっけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_49.ogg")
            }
            challenge(id = 660000112, lessonId = 16007, type = ChallengeType.INTRO, question = "skin", orderIndex = 0) {
                option(id = 2050000224, text = "皮", romaji = "かわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_56.ogg")
            }
            challenge(id = 660000113, lessonId = 16007, type = ChallengeType.INTRO, question = "to dry", orderIndex = 1) {
                option(id = 2050000225, text = "乾かす", romaji = "かわかす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_57.ogg")
            }
            challenge(id = 660000114, lessonId = 16007, type = ChallengeType.INTRO, question = "can", orderIndex = 2) {
                option(id = 2050000226, text = "缶", romaji = "かん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_58.ogg")
            }
            challenge(id = 660000115, lessonId = 16007, type = ChallengeType.INTRO, question = "sense", orderIndex = 3) {
                option(id = 2050000227, text = "感覚", romaji = "かんかく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_59.ogg")
            }
            challenge(id = 660000116, lessonId = 16007, type = ChallengeType.INTRO, question = "welcome", orderIndex = 4) {
                option(id = 2050000228, text = "歓迎", romaji = "かんげい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_60.ogg")
            }
            challenge(id = 660000117, lessonId = 16007, type = ChallengeType.INTRO, question = "complete", orderIndex = 5) {
                option(id = 2050000229, text = "完成", romaji = "かんせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_61.ogg")
            }
            challenge(id = 660000118, lessonId = 16007, type = ChallengeType.INTRO, question = "control", orderIndex = 6) {
                option(id = 2050000230, text = "管理", romaji = "かんり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_62.ogg")
            }
            challenge(id = 660000119, lessonId = 16007, type = ChallengeType.INTRO, question = "industry", orderIndex = 7) {
                option(id = 2050000231, text = "企業", romaji = "きぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_63.ogg")
            }
            challenge(id = 660000120, lessonId = 16007, type = ChallengeType.SELECT, question = "Which word means 'skin'?", orderIndex = 8) {
                option(id = 2050000232, text = "乾かす", romaji = "かわかす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_57.ogg")
                option(id = 2050000233, text = "皮", romaji = "かわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_56.ogg")
                option(id = 2050000234, text = "缶", romaji = "かん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_58.ogg")
            }
            challenge(id = 660000121, lessonId = 16007, type = ChallengeType.SELECT, question = "Which word means 'to dry'?", orderIndex = 9) {
                option(id = 2050000235, text = "乾かす", romaji = "かわかす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_57.ogg")
                option(id = 2050000236, text = "皮", romaji = "かわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_56.ogg")
                option(id = 2050000237, text = "缶", romaji = "かん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_58.ogg")
            }
            challenge(id = 660000122, lessonId = 16007, type = ChallengeType.SELECT, question = "Which word means 'can'?", orderIndex = 10) {
                option(id = 2050000238, text = "乾かす", romaji = "かわかす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_57.ogg")
                option(id = 2050000239, text = "皮", romaji = "かわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_56.ogg")
                option(id = 2050000240, text = "缶", romaji = "かん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_58.ogg")
            }
            challenge(id = 660000123, lessonId = 16007, type = ChallengeType.SELECT, question = "Which word means 'sense'?", orderIndex = 11) {
                option(id = 2050000241, text = "乾かす", romaji = "かわかす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_57.ogg")
                option(id = 2050000242, text = "感覚", romaji = "かんかく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_59.ogg")
                option(id = 2050000243, text = "皮", romaji = "かわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_56.ogg")
            }
            challenge(id = 660000124, lessonId = 16007, type = ChallengeType.SELECT, question = "Which word means 'welcome'?", orderIndex = 12) {
                option(id = 2050000244, text = "乾かす", romaji = "かわかす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_57.ogg")
                option(id = 2050000245, text = "歓迎", romaji = "かんげい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_60.ogg")
                option(id = 2050000246, text = "皮", romaji = "かわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_56.ogg")
            }
            challenge(id = 660000125, lessonId = 16007, type = ChallengeType.SELECT, question = "Which word means 'complete'?", orderIndex = 13) {
                option(id = 2050000247, text = "乾かす", romaji = "かわかす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_57.ogg")
                option(id = 2050000248, text = "完成", romaji = "かんせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_61.ogg")
                option(id = 2050000249, text = "皮", romaji = "かわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_56.ogg")
            }
            challenge(id = 660000126, lessonId = 16007, type = ChallengeType.SELECT, question = "Which word means 'control'?", orderIndex = 14) {
                option(id = 2050000250, text = "乾かす", romaji = "かわかす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_57.ogg")
                option(id = 2050000251, text = "皮", romaji = "かわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_56.ogg")
                option(id = 2050000252, text = "管理", romaji = "かんり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_62.ogg")
            }
            challenge(id = 660000127, lessonId = 16007, type = ChallengeType.SELECT, question = "Which word means 'industry'?", orderIndex = 15) {
                option(id = 2050000253, text = "乾かす", romaji = "かわかす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_57.ogg")
                option(id = 2050000254, text = "企業", romaji = "きぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_63.ogg")
                option(id = 2050000255, text = "皮", romaji = "かわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_56.ogg")
            }
            challenge(id = 660000128, lessonId = 16008, type = ChallengeType.INTRO, question = "engineer", orderIndex = 0) {
                option(id = 2050000256, text = "技師", romaji = "ぎし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_64.ogg")
            }
            challenge(id = 660000129, lessonId = 16008, type = ChallengeType.INTRO, question = "wound", orderIndex = 1) {
                option(id = 2050000257, text = "傷", romaji = "きず", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_65.ogg")
            }
            challenge(id = 660000130, lessonId = 16008, type = ChallengeType.INTRO, question = "commemoration", orderIndex = 2) {
                option(id = 2050000258, text = "記念", romaji = "きねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_66.ogg")
            }
            challenge(id = 660000131, lessonId = 16008, type = ChallengeType.INTRO, question = "contribution", orderIndex = 3) {
                option(id = 2050000259, text = "寄付", romaji = "きふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_67.ogg")
            }
            challenge(id = 660000132, lessonId = 16008, type = ChallengeType.INTRO, question = "basic", orderIndex = 4) {
                option(id = 2050000260, text = "基本", romaji = "きほん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_68.ogg")
            }
            challenge(id = 660000133, lessonId = 16008, type = ChallengeType.INTRO, question = "question", orderIndex = 5) {
                option(id = 2050000261, text = "疑問", romaji = "ぎもん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_69.ogg")
            }
            challenge(id = 660000134, lessonId = 16008, type = ChallengeType.INTRO, question = "reverse", orderIndex = 6) {
                option(id = 2050000262, text = "逆", romaji = "ぎゃく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_70.ogg")
            }
            challenge(id = 660000135, lessonId = 16008, type = ChallengeType.INTRO, question = "rest", orderIndex = 7) {
                option(id = 2050000263, text = "休息", romaji = "きゅうそく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_71.ogg")
            }
            challenge(id = 660000136, lessonId = 16008, type = ChallengeType.SELECT, question = "Which word means 'engineer'?", orderIndex = 8) {
                option(id = 2050000264, text = "傷", romaji = "きず", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_65.ogg")
                option(id = 2050000265, text = "技師", romaji = "ぎし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_64.ogg")
                option(id = 2050000266, text = "記念", romaji = "きねん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_66.ogg")
            }
            challenge(id = 660000137, lessonId = 16008, type = ChallengeType.SELECT, question = "Which word means 'wound'?", orderIndex = 9) {
                option(id = 2050000267, text = "傷", romaji = "きず", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_65.ogg")
                option(id = 2050000268, text = "技師", romaji = "ぎし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_64.ogg")
                option(id = 2050000269, text = "記念", romaji = "きねん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_66.ogg")
            }
            challenge(id = 660000138, lessonId = 16008, type = ChallengeType.SELECT, question = "Which word means 'commemoration'?", orderIndex = 10) {
                option(id = 2050000270, text = "傷", romaji = "きず", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_65.ogg")
                option(id = 2050000271, text = "技師", romaji = "ぎし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_64.ogg")
                option(id = 2050000272, text = "記念", romaji = "きねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_66.ogg")
            }
            challenge(id = 660000139, lessonId = 16008, type = ChallengeType.SELECT, question = "Which word means 'contribution'?", orderIndex = 11) {
                option(id = 2050000273, text = "傷", romaji = "きず", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_65.ogg")
                option(id = 2050000274, text = "寄付", romaji = "きふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_67.ogg")
                option(id = 2050000275, text = "技師", romaji = "ぎし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_64.ogg")
            }
            challenge(id = 660000140, lessonId = 16008, type = ChallengeType.SELECT, question = "Which word means 'basic'?", orderIndex = 12) {
                option(id = 2050000276, text = "傷", romaji = "きず", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_65.ogg")
                option(id = 2050000277, text = "基本", romaji = "きほん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_68.ogg")
                option(id = 2050000278, text = "技師", romaji = "ぎし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_64.ogg")
            }
            challenge(id = 660000141, lessonId = 16008, type = ChallengeType.SELECT, question = "Which word means 'question'?", orderIndex = 13) {
                option(id = 2050000279, text = "傷", romaji = "きず", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_65.ogg")
                option(id = 2050000280, text = "技師", romaji = "ぎし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_64.ogg")
                option(id = 2050000281, text = "疑問", romaji = "ぎもん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_69.ogg")
            }
            challenge(id = 660000142, lessonId = 16008, type = ChallengeType.SELECT, question = "Which word means 'reverse'?", orderIndex = 14) {
                option(id = 2050000282, text = "傷", romaji = "きず", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_65.ogg")
                option(id = 2050000283, text = "技師", romaji = "ぎし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_64.ogg")
                option(id = 2050000284, text = "逆", romaji = "ぎゃく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_70.ogg")
            }
            challenge(id = 660000143, lessonId = 16008, type = ChallengeType.SELECT, question = "Which word means 'rest'?", orderIndex = 15) {
                option(id = 2050000285, text = "休息", romaji = "きゅうそく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_71.ogg")
                option(id = 2050000286, text = "傷", romaji = "きず", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_65.ogg")
                option(id = 2050000287, text = "技師", romaji = "ぎし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_64.ogg")
            }
            challenge(id = 660000144, lessonId = 16009, type = ChallengeType.INTRO, question = "manners", orderIndex = 0) {
                option(id = 2050000288, text = "行儀", romaji = "ぎょうぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_72.ogg")
            }
            challenge(id = 660000145, lessonId = 16009, type = ChallengeType.INTRO, question = "supply", orderIndex = 1) {
                option(id = 2050000289, text = "供給", romaji = "きょうきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_73.ogg")
            }
            challenge(id = 660000146, lessonId = 16009, type = ChallengeType.INTRO, question = "commonness", orderIndex = 2) {
                option(id = 2050000290, text = "共通", romaji = "きょうつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_74.ogg")
            }
            challenge(id = 660000147, lessonId = 16009, type = ChallengeType.INTRO, question = "cooperation", orderIndex = 3) {
                option(id = 2050000291, text = "共同", romaji = "きょうどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_75.ogg")
            }
            challenge(id = 660000148, lessonId = 16009, type = ChallengeType.INTRO, question = "fear", orderIndex = 4) {
                option(id = 2050000292, text = "恐怖", romaji = "きょうふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_76.ogg")
            }
            challenge(id = 660000149, lessonId = 16009, type = ChallengeType.INTRO, question = "office", orderIndex = 5) {
                option(id = 2050000293, text = "局", romaji = "きょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_77.ogg")
            }
            challenge(id = 660000150, lessonId = 16009, type = ChallengeType.INTRO, question = "metal", orderIndex = 6) {
                option(id = 2050000294, text = "金属", romaji = "きんぞく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_78.ogg")
            }
            challenge(id = 660000151, lessonId = 16009, type = ChallengeType.INTRO, question = "tension", orderIndex = 7) {
                option(id = 2050000295, text = "緊張", romaji = "きんちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_79.ogg")
            }
            challenge(id = 660000152, lessonId = 16009, type = ChallengeType.SELECT, question = "Which word means 'manners'?", orderIndex = 8) {
                option(id = 2050000296, text = "供給", romaji = "きょうきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_73.ogg")
                option(id = 2050000297, text = "共通", romaji = "きょうつう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_74.ogg")
                option(id = 2050000298, text = "行儀", romaji = "ぎょうぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_72.ogg")
            }
            challenge(id = 660000153, lessonId = 16009, type = ChallengeType.SELECT, question = "Which word means 'supply'?", orderIndex = 9) {
                option(id = 2050000299, text = "供給", romaji = "きょうきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_73.ogg")
                option(id = 2050000300, text = "共通", romaji = "きょうつう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_74.ogg")
                option(id = 2050000301, text = "行儀", romaji = "ぎょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_72.ogg")
            }
            challenge(id = 660000154, lessonId = 16009, type = ChallengeType.SELECT, question = "Which word means 'commonness'?", orderIndex = 10) {
                option(id = 2050000302, text = "供給", romaji = "きょうきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_73.ogg")
                option(id = 2050000303, text = "共通", romaji = "きょうつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_74.ogg")
                option(id = 2050000304, text = "行儀", romaji = "ぎょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_72.ogg")
            }
            challenge(id = 660000155, lessonId = 16009, type = ChallengeType.SELECT, question = "Which word means 'cooperation'?", orderIndex = 11) {
                option(id = 2050000305, text = "供給", romaji = "きょうきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_73.ogg")
                option(id = 2050000306, text = "共同", romaji = "きょうどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_75.ogg")
                option(id = 2050000307, text = "行儀", romaji = "ぎょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_72.ogg")
            }
            challenge(id = 660000156, lessonId = 16009, type = ChallengeType.SELECT, question = "Which word means 'fear'?", orderIndex = 12) {
                option(id = 2050000308, text = "供給", romaji = "きょうきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_73.ogg")
                option(id = 2050000309, text = "恐怖", romaji = "きょうふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_76.ogg")
                option(id = 2050000310, text = "行儀", romaji = "ぎょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_72.ogg")
            }
            challenge(id = 660000157, lessonId = 16009, type = ChallengeType.SELECT, question = "Which word means 'office'?", orderIndex = 13) {
                option(id = 2050000311, text = "供給", romaji = "きょうきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_73.ogg")
                option(id = 2050000312, text = "局", romaji = "きょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_77.ogg")
                option(id = 2050000313, text = "行儀", romaji = "ぎょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_72.ogg")
            }
            challenge(id = 660000158, lessonId = 16009, type = ChallengeType.SELECT, question = "Which word means 'metal'?", orderIndex = 14) {
                option(id = 2050000314, text = "供給", romaji = "きょうきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_73.ogg")
                option(id = 2050000315, text = "行儀", romaji = "ぎょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_72.ogg")
                option(id = 2050000316, text = "金属", romaji = "きんぞく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_78.ogg")
            }
            challenge(id = 660000159, lessonId = 16009, type = ChallengeType.SELECT, question = "Which word means 'tension'?", orderIndex = 15) {
                option(id = 2050000317, text = "供給", romaji = "きょうきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_73.ogg")
                option(id = 2050000318, text = "緊張", romaji = "きんちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_79.ogg")
                option(id = 2050000319, text = "行儀", romaji = "ぎょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_72.ogg")
            }
            challenge(id = 660000160, lessonId = 16010, type = ChallengeType.INTRO, question = "muscle", orderIndex = 0) {
                option(id = 2050000320, text = "筋肉", romaji = "きんにく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_80.ogg")
            }
            challenge(id = 660000161, lessonId = 16010, type = ChallengeType.INTRO, question = "finance", orderIndex = 1) {
                option(id = 2050000321, text = "金融", romaji = "きんゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_81.ogg")
            }
            challenge(id = 660000162, lessonId = 16010, type = ChallengeType.INTRO, question = "chain", orderIndex = 2) {
                option(id = 2050000322, text = "鎖", romaji = "くさり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_82.ogg")
            }
            challenge(id = 660000163, lessonId = 16010, type = ChallengeType.INTRO, question = "to rot", orderIndex = 3) {
                option(id = 2050000323, text = "腐る", romaji = "くさる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_83.ogg")
            }
            challenge(id = 660000164, lessonId = 16010, type = ChallengeType.INTRO, question = "a habit", orderIndex = 4) {
                option(id = 2050000324, text = "癖", romaji = "くせ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_84.ogg")
            }
            challenge(id = 660000165, lessonId = 16010, type = ChallengeType.INTRO, question = "pipe", orderIndex = 5) {
                option(id = 2050000325, text = "管", romaji = "くだ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_85.ogg")
            }
            challenge(id = 660000166, lessonId = 16010, type = ChallengeType.INTRO, question = "concrete", orderIndex = 6) {
                option(id = 2050000326, text = "具体", romaji = "ぐたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_86.ogg")
            }
            challenge(id = 660000167, lessonId = 16010, type = ChallengeType.INTRO, question = "class", orderIndex = 7) {
                option(id = 2050000327, text = "組", romaji = "くみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_87.ogg")
            }
            challenge(id = 660000168, lessonId = 16010, type = ChallengeType.SELECT, question = "Which word means 'muscle'?", orderIndex = 8) {
                option(id = 2050000328, text = "筋肉", romaji = "きんにく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_80.ogg")
                option(id = 2050000329, text = "金融", romaji = "きんゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_81.ogg")
                option(id = 2050000330, text = "鎖", romaji = "くさり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_82.ogg")
            }
            challenge(id = 660000169, lessonId = 16010, type = ChallengeType.SELECT, question = "Which word means 'finance'?", orderIndex = 9) {
                option(id = 2050000331, text = "筋肉", romaji = "きんにく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_80.ogg")
                option(id = 2050000332, text = "金融", romaji = "きんゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_81.ogg")
                option(id = 2050000333, text = "鎖", romaji = "くさり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_82.ogg")
            }
            challenge(id = 660000170, lessonId = 16010, type = ChallengeType.SELECT, question = "Which word means 'chain'?", orderIndex = 10) {
                option(id = 2050000334, text = "筋肉", romaji = "きんにく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_80.ogg")
                option(id = 2050000335, text = "金融", romaji = "きんゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_81.ogg")
                option(id = 2050000336, text = "鎖", romaji = "くさり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_82.ogg")
            }
            challenge(id = 660000171, lessonId = 16010, type = ChallengeType.SELECT, question = "Which word means 'to rot'?", orderIndex = 11) {
                option(id = 2050000337, text = "筋肉", romaji = "きんにく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_80.ogg")
                option(id = 2050000338, text = "腐る", romaji = "くさる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_83.ogg")
                option(id = 2050000339, text = "金融", romaji = "きんゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_81.ogg")
            }
            challenge(id = 660000172, lessonId = 16010, type = ChallengeType.SELECT, question = "Which word means 'a habit'?", orderIndex = 12) {
                option(id = 2050000340, text = "癖", romaji = "くせ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_84.ogg")
                option(id = 2050000341, text = "筋肉", romaji = "きんにく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_80.ogg")
                option(id = 2050000342, text = "金融", romaji = "きんゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_81.ogg")
            }
            challenge(id = 660000173, lessonId = 16010, type = ChallengeType.SELECT, question = "Which word means 'pipe'?", orderIndex = 13) {
                option(id = 2050000343, text = "筋肉", romaji = "きんにく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_80.ogg")
                option(id = 2050000344, text = "管", romaji = "くだ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_85.ogg")
                option(id = 2050000345, text = "金融", romaji = "きんゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_81.ogg")
            }
            challenge(id = 660000174, lessonId = 16010, type = ChallengeType.SELECT, question = "Which word means 'concrete'?", orderIndex = 14) {
                option(id = 2050000346, text = "具体", romaji = "ぐたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_86.ogg")
                option(id = 2050000347, text = "筋肉", romaji = "きんにく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_80.ogg")
                option(id = 2050000348, text = "金融", romaji = "きんゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_81.ogg")
            }
            challenge(id = 660000175, lessonId = 16010, type = ChallengeType.SELECT, question = "Which word means 'class'?", orderIndex = 15) {
                option(id = 2050000349, text = "筋肉", romaji = "きんにく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_80.ogg")
                option(id = 2050000350, text = "組", romaji = "くみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_87.ogg")
                option(id = 2050000351, text = "金融", romaji = "きんゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_81.ogg")
            }
            challenge(id = 660000176, lessonId = 16011, type = ChallengeType.INTRO, question = "to put together", orderIndex = 0) {
                option(id = 2050000352, text = "組む", romaji = "くむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_88.ogg")
            }
            challenge(id = 660000177, lessonId = 16011, type = ChallengeType.INTRO, question = "to repeat", orderIndex = 1) {
                option(id = 2050000353, text = "繰り返す", romaji = "くりかえす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_89.ogg")
            }
            challenge(id = 660000178, lessonId = 16011, type = ChallengeType.INTRO, question = "to go mad", orderIndex = 2) {
                option(id = 2050000354, text = "狂う", romaji = "くるう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_90.ogg")
            }
            challenge(id = 660000179, lessonId = 16011, type = ChallengeType.INTRO, question = "year end", orderIndex = 3) {
                option(id = 2050000355, text = "暮れ", romaji = "くれ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_91.ogg")
            }
            challenge(id = 660000180, lessonId = 16011, type = ChallengeType.INTRO, question = "army", orderIndex = 4) {
                option(id = 2050000356, text = "軍", romaji = "ぐん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_92.ogg")
            }
            challenge(id = 660000181, lessonId = 16011, type = ChallengeType.INTRO, question = "practice", orderIndex = 5) {
                option(id = 2050000357, text = "訓練", romaji = "くんれん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_93.ogg")
            }
            challenge(id = 660000182, lessonId = 16011, type = ChallengeType.INTRO, question = "tendency", orderIndex = 6) {
                option(id = 2050000358, text = "傾向", romaji = "けいこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_94.ogg")
            }
            challenge(id = 660000183, lessonId = 16011, type = ChallengeType.INTRO, question = "notice", orderIndex = 7) {
                option(id = 2050000359, text = "掲示", romaji = "けいじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_95.ogg")
            }
            challenge(id = 660000184, lessonId = 16011, type = ChallengeType.SELECT, question = "Which word means 'to put together'?", orderIndex = 8) {
                option(id = 2050000360, text = "狂う", romaji = "くるう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_90.ogg")
                option(id = 2050000361, text = "組む", romaji = "くむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_88.ogg")
                option(id = 2050000362, text = "繰り返す", romaji = "くりかえす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_89.ogg")
            }
            challenge(id = 660000185, lessonId = 16011, type = ChallengeType.SELECT, question = "Which word means 'to repeat'?", orderIndex = 9) {
                option(id = 2050000363, text = "狂う", romaji = "くるう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_90.ogg")
                option(id = 2050000364, text = "組む", romaji = "くむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_88.ogg")
                option(id = 2050000365, text = "繰り返す", romaji = "くりかえす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_89.ogg")
            }
            challenge(id = 660000186, lessonId = 16011, type = ChallengeType.SELECT, question = "Which word means 'to go mad'?", orderIndex = 10) {
                option(id = 2050000366, text = "狂う", romaji = "くるう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_90.ogg")
                option(id = 2050000367, text = "組む", romaji = "くむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_88.ogg")
                option(id = 2050000368, text = "繰り返す", romaji = "くりかえす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_89.ogg")
            }
            challenge(id = 660000187, lessonId = 16011, type = ChallengeType.SELECT, question = "Which word means 'year end'?", orderIndex = 11) {
                option(id = 2050000369, text = "暮れ", romaji = "くれ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_91.ogg")
                option(id = 2050000370, text = "組む", romaji = "くむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_88.ogg")
                option(id = 2050000371, text = "繰り返す", romaji = "くりかえす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_89.ogg")
            }
            challenge(id = 660000188, lessonId = 16011, type = ChallengeType.SELECT, question = "Which word means 'army'?", orderIndex = 12) {
                option(id = 2050000372, text = "組む", romaji = "くむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_88.ogg")
                option(id = 2050000373, text = "繰り返す", romaji = "くりかえす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_89.ogg")
                option(id = 2050000374, text = "軍", romaji = "ぐん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_92.ogg")
            }
            challenge(id = 660000189, lessonId = 16011, type = ChallengeType.SELECT, question = "Which word means 'practice'?", orderIndex = 13) {
                option(id = 2050000375, text = "組む", romaji = "くむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_88.ogg")
                option(id = 2050000376, text = "繰り返す", romaji = "くりかえす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_89.ogg")
                option(id = 2050000377, text = "訓練", romaji = "くんれん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_93.ogg")
            }
            challenge(id = 660000190, lessonId = 16011, type = ChallengeType.SELECT, question = "Which word means 'tendency'?", orderIndex = 14) {
                option(id = 2050000378, text = "傾向", romaji = "けいこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_94.ogg")
                option(id = 2050000379, text = "組む", romaji = "くむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_88.ogg")
                option(id = 2050000380, text = "繰り返す", romaji = "くりかえす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_89.ogg")
            }
            challenge(id = 660000191, lessonId = 16011, type = ChallengeType.SELECT, question = "Which word means 'notice'?", orderIndex = 15) {
                option(id = 2050000381, text = "掲示", romaji = "けいじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_95.ogg")
                option(id = 2050000382, text = "組む", romaji = "くむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_88.ogg")
                option(id = 2050000383, text = "繰り返す", romaji = "くりかえす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_89.ogg")
            }
            challenge(id = 660000192, lessonId = 16012, type = ChallengeType.INTRO, question = "theater", orderIndex = 0) {
                option(id = 2050000384, text = "劇場", romaji = "げきじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_96.ogg")
            }
            challenge(id = 660000193, lessonId = 16012, type = ChallengeType.INTRO, question = "defect", orderIndex = 1) {
                option(id = 2050000385, text = "欠陥", romaji = "けっかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_97.ogg")
            }
            challenge(id = 660000194, lessonId = 16012, type = ChallengeType.INTRO, question = "smoke", orderIndex = 2) {
                option(id = 2050000386, text = "煙", romaji = "けむり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_98.ogg")
            }
            challenge(id = 660000195, lessonId = 16012, type = ChallengeType.INTRO, question = "to kick", orderIndex = 3) {
                option(id = 2050000387, text = "蹴る", romaji = "ける", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_99.ogg")
            }
            challenge(id = 660000196, lessonId = 16012, type = ChallengeType.INTRO, question = "limit", orderIndex = 4) {
                option(id = 2050000388, text = "限界", romaji = "げんかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_100.ogg")
            }
            challenge(id = 660000197, lessonId = 16012, type = ChallengeType.INTRO, question = "construction", orderIndex = 5) {
                option(id = 2050000389, text = "建設", romaji = "けんせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_101.ogg")
            }
            challenge(id = 660000198, lessonId = 16012, type = ChallengeType.INTRO, question = "constitution", orderIndex = 6) {
                option(id = 2050000390, text = "憲法", romaji = "けんぽう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_102.ogg")
            }
            challenge(id = 660000199, lessonId = 16012, type = ChallengeType.INTRO, question = "lover", orderIndex = 7) {
                option(id = 2050000391, text = "恋人", romaji = "こいびと", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_103.ogg")
            }
            challenge(id = 660000200, lessonId = 16012, type = ChallengeType.SELECT, question = "Which word means 'theater'?", orderIndex = 8) {
                option(id = 2050000392, text = "劇場", romaji = "げきじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_96.ogg")
                option(id = 2050000393, text = "欠陥", romaji = "けっかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_97.ogg")
                option(id = 2050000394, text = "煙", romaji = "けむり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_98.ogg")
            }
            challenge(id = 660000201, lessonId = 16012, type = ChallengeType.SELECT, question = "Which word means 'defect'?", orderIndex = 9) {
                option(id = 2050000395, text = "劇場", romaji = "げきじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_96.ogg")
                option(id = 2050000396, text = "欠陥", romaji = "けっかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_97.ogg")
                option(id = 2050000397, text = "煙", romaji = "けむり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_98.ogg")
            }
            challenge(id = 660000202, lessonId = 16012, type = ChallengeType.SELECT, question = "Which word means 'smoke'?", orderIndex = 10) {
                option(id = 2050000398, text = "劇場", romaji = "げきじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_96.ogg")
                option(id = 2050000399, text = "欠陥", romaji = "けっかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_97.ogg")
                option(id = 2050000400, text = "煙", romaji = "けむり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_98.ogg")
            }
            challenge(id = 660000203, lessonId = 16012, type = ChallengeType.SELECT, question = "Which word means 'to kick'?", orderIndex = 11) {
                option(id = 2050000401, text = "劇場", romaji = "げきじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_96.ogg")
                option(id = 2050000402, text = "欠陥", romaji = "けっかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_97.ogg")
                option(id = 2050000403, text = "蹴る", romaji = "ける", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_99.ogg")
            }
            challenge(id = 660000204, lessonId = 16012, type = ChallengeType.SELECT, question = "Which word means 'limit'?", orderIndex = 12) {
                option(id = 2050000404, text = "劇場", romaji = "げきじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_96.ogg")
                option(id = 2050000405, text = "欠陥", romaji = "けっかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_97.ogg")
                option(id = 2050000406, text = "限界", romaji = "げんかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_100.ogg")
            }
            challenge(id = 660000205, lessonId = 16012, type = ChallengeType.SELECT, question = "Which word means 'construction'?", orderIndex = 13) {
                option(id = 2050000407, text = "劇場", romaji = "げきじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_96.ogg")
                option(id = 2050000408, text = "建設", romaji = "けんせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_101.ogg")
                option(id = 2050000409, text = "欠陥", romaji = "けっかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_97.ogg")
            }
            challenge(id = 660000206, lessonId = 16012, type = ChallengeType.SELECT, question = "Which word means 'constitution'?", orderIndex = 14) {
                option(id = 2050000410, text = "劇場", romaji = "げきじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_96.ogg")
                option(id = 2050000411, text = "憲法", romaji = "けんぽう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_102.ogg")
                option(id = 2050000412, text = "欠陥", romaji = "けっかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_97.ogg")
            }
            challenge(id = 660000207, lessonId = 16012, type = ChallengeType.SELECT, question = "Which word means 'lover'?", orderIndex = 15) {
                option(id = 2050000413, text = "劇場", romaji = "げきじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_96.ogg")
                option(id = 2050000414, text = "恋人", romaji = "こいびと", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_103.ogg")
                option(id = 2050000415, text = "欠陥", romaji = "けっかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_97.ogg")
            }
            challenge(id = 660000208, lessonId = 16013, type = ChallengeType.INTRO, question = "aviation", orderIndex = 0) {
                option(id = 2050000416, text = "航空", romaji = "こうくう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_104.ogg")
            }
            challenge(id = 660000209, lessonId = 16013, type = ChallengeType.INTRO, question = "high speed", orderIndex = 1) {
                option(id = 2050000417, text = "高速", romaji = "こうそく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_105.ogg")
            }
            challenge(id = 660000210, lessonId = 16013, type = ChallengeType.INTRO, question = "junior members of a group", orderIndex = 2) {
                option(id = 2050000418, text = "後輩", romaji = "こうはい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_106.ogg")
            }
            challenge(id = 660000211, lessonId = 16013, type = ChallengeType.INTRO, question = "to exceed", orderIndex = 3) {
                option(id = 2050000419, text = "越える", romaji = "こえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_107.ogg")
            }
            challenge(id = 660000212, lessonId = 16013, type = ChallengeType.INTRO, question = "ice", orderIndex = 4) {
                option(id = 2050000420, text = "氷", romaji = "こおり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_108.ogg")
            }
            challenge(id = 660000213, lessonId = 16013, type = ChallengeType.INTRO, question = "to freeze", orderIndex = 5) {
                option(id = 2050000421, text = "凍る", romaji = "こおる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_109.ogg")
            }
            challenge(id = 660000214, lessonId = 16013, type = ChallengeType.INTRO, question = "misunderstanding", orderIndex = 6) {
                option(id = 2050000422, text = "誤解", romaji = "ごかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_110.ogg")
            }
            challenge(id = 660000215, lessonId = 16013, type = ChallengeType.INTRO, question = "nationality", orderIndex = 7) {
                option(id = 2050000423, text = "国籍", romaji = "こくせき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_111.ogg")
            }
            challenge(id = 660000216, lessonId = 16013, type = ChallengeType.SELECT, question = "Which word means 'aviation'?", orderIndex = 8) {
                option(id = 2050000424, text = "後輩", romaji = "こうはい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_106.ogg")
                option(id = 2050000425, text = "航空", romaji = "こうくう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_104.ogg")
                option(id = 2050000426, text = "高速", romaji = "こうそく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_105.ogg")
            }
            challenge(id = 660000217, lessonId = 16013, type = ChallengeType.SELECT, question = "Which word means 'high speed'?", orderIndex = 9) {
                option(id = 2050000427, text = "後輩", romaji = "こうはい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_106.ogg")
                option(id = 2050000428, text = "航空", romaji = "こうくう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_104.ogg")
                option(id = 2050000429, text = "高速", romaji = "こうそく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_105.ogg")
            }
            challenge(id = 660000218, lessonId = 16013, type = ChallengeType.SELECT, question = "Which word means 'junior members of a group'?", orderIndex = 10) {
                option(id = 2050000430, text = "後輩", romaji = "こうはい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_106.ogg")
                option(id = 2050000431, text = "航空", romaji = "こうくう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_104.ogg")
                option(id = 2050000432, text = "高速", romaji = "こうそく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_105.ogg")
            }
            challenge(id = 660000219, lessonId = 16013, type = ChallengeType.SELECT, question = "Which word means 'to exceed'?", orderIndex = 11) {
                option(id = 2050000433, text = "航空", romaji = "こうくう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_104.ogg")
                option(id = 2050000434, text = "越える", romaji = "こえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_107.ogg")
                option(id = 2050000435, text = "高速", romaji = "こうそく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_105.ogg")
            }
            challenge(id = 660000220, lessonId = 16013, type = ChallengeType.SELECT, question = "Which word means 'ice'?", orderIndex = 12) {
                option(id = 2050000436, text = "氷", romaji = "こおり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_108.ogg")
                option(id = 2050000437, text = "航空", romaji = "こうくう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_104.ogg")
                option(id = 2050000438, text = "高速", romaji = "こうそく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_105.ogg")
            }
            challenge(id = 660000221, lessonId = 16013, type = ChallengeType.SELECT, question = "Which word means 'to freeze'?", orderIndex = 13) {
                option(id = 2050000439, text = "凍る", romaji = "こおる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_109.ogg")
                option(id = 2050000440, text = "航空", romaji = "こうくう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_104.ogg")
                option(id = 2050000441, text = "高速", romaji = "こうそく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_105.ogg")
            }
            challenge(id = 660000222, lessonId = 16013, type = ChallengeType.SELECT, question = "Which word means 'misunderstanding'?", orderIndex = 14) {
                option(id = 2050000442, text = "航空", romaji = "こうくう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_104.ogg")
                option(id = 2050000443, text = "誤解", romaji = "ごかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_110.ogg")
                option(id = 2050000444, text = "高速", romaji = "こうそく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_105.ogg")
            }
            challenge(id = 660000223, lessonId = 16013, type = ChallengeType.SELECT, question = "Which word means 'nationality'?", orderIndex = 15) {
                option(id = 2050000445, text = "国籍", romaji = "こくせき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_111.ogg")
                option(id = 2050000446, text = "航空", romaji = "こうくう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_104.ogg")
                option(id = 2050000447, text = "高速", romaji = "こうそく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_105.ogg")
            }
            challenge(id = 660000224, lessonId = 16014, type = ChallengeType.INTRO, question = "conquest", orderIndex = 0) {
                option(id = 2050000448, text = "克服", romaji = "こくふく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_112.ogg")
            }
            challenge(id = 660000225, lessonId = 16014, type = ChallengeType.INTRO, question = "grain", orderIndex = 1) {
                option(id = 2050000449, text = "穀物", romaji = "こくもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_113.ogg")
            }
            challenge(id = 660000226, lessonId = 16014, type = ChallengeType.INTRO, question = "individual", orderIndex = 2) {
                option(id = 2050000450, text = "個人", romaji = "こじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_114.ogg")
            }
            challenge(id = 660000227, lessonId = 16014, type = ChallengeType.INTRO, question = "to go over", orderIndex = 3) {
                option(id = 2050000451, text = "越す", romaji = "こす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_115.ogg")
            }
            challenge(id = 660000228, lessonId = 16014, type = ChallengeType.INTRO, question = "bone fracture", orderIndex = 4) {
                option(id = 2050000452, text = "骨折", romaji = "こっせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_116.ogg")
            }
            challenge(id = 660000229, lessonId = 16014, type = ChallengeType.INTRO, question = "proverb", orderIndex = 5) {
                option(id = 2050000453, text = "諺", romaji = "ことわざ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_117.ogg")
            }
            challenge(id = 660000230, lessonId = 16014, type = ChallengeType.INTRO, question = "flour", orderIndex = 6) {
                option(id = 2050000454, text = "粉", romaji = "こな", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_118.ogg")
            }
            challenge(id = 660000231, lessonId = 16014, type = ChallengeType.INTRO, question = "liking", orderIndex = 7) {
                option(id = 2050000455, text = "好み", romaji = "このみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_119.ogg")
            }
            challenge(id = 660000232, lessonId = 16014, type = ChallengeType.SELECT, question = "Which word means 'conquest'?", orderIndex = 8) {
                option(id = 2050000456, text = "個人", romaji = "こじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_114.ogg")
                option(id = 2050000457, text = "克服", romaji = "こくふく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_112.ogg")
                option(id = 2050000458, text = "穀物", romaji = "こくもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_113.ogg")
            }
            challenge(id = 660000233, lessonId = 16014, type = ChallengeType.SELECT, question = "Which word means 'grain'?", orderIndex = 9) {
                option(id = 2050000459, text = "個人", romaji = "こじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_114.ogg")
                option(id = 2050000460, text = "克服", romaji = "こくふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_112.ogg")
                option(id = 2050000461, text = "穀物", romaji = "こくもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_113.ogg")
            }
            challenge(id = 660000234, lessonId = 16014, type = ChallengeType.SELECT, question = "Which word means 'individual'?", orderIndex = 10) {
                option(id = 2050000462, text = "個人", romaji = "こじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_114.ogg")
                option(id = 2050000463, text = "克服", romaji = "こくふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_112.ogg")
                option(id = 2050000464, text = "穀物", romaji = "こくもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_113.ogg")
            }
            challenge(id = 660000235, lessonId = 16014, type = ChallengeType.SELECT, question = "Which word means 'to go over'?", orderIndex = 11) {
                option(id = 2050000465, text = "克服", romaji = "こくふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_112.ogg")
                option(id = 2050000466, text = "穀物", romaji = "こくもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_113.ogg")
                option(id = 2050000467, text = "越す", romaji = "こす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_115.ogg")
            }
            challenge(id = 660000236, lessonId = 16014, type = ChallengeType.SELECT, question = "Which word means 'bone fracture'?", orderIndex = 12) {
                option(id = 2050000468, text = "克服", romaji = "こくふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_112.ogg")
                option(id = 2050000469, text = "穀物", romaji = "こくもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_113.ogg")
                option(id = 2050000470, text = "骨折", romaji = "こっせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_116.ogg")
            }
            challenge(id = 660000237, lessonId = 16014, type = ChallengeType.SELECT, question = "Which word means 'proverb'?", orderIndex = 13) {
                option(id = 2050000471, text = "克服", romaji = "こくふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_112.ogg")
                option(id = 2050000472, text = "穀物", romaji = "こくもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_113.ogg")
                option(id = 2050000473, text = "諺", romaji = "ことわざ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_117.ogg")
            }
            challenge(id = 660000238, lessonId = 16014, type = ChallengeType.SELECT, question = "Which word means 'flour'?", orderIndex = 14) {
                option(id = 2050000474, text = "克服", romaji = "こくふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_112.ogg")
                option(id = 2050000475, text = "穀物", romaji = "こくもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_113.ogg")
                option(id = 2050000476, text = "粉", romaji = "こな", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_118.ogg")
            }
            challenge(id = 660000239, lessonId = 16014, type = ChallengeType.SELECT, question = "Which word means 'liking'?", orderIndex = 15) {
                option(id = 2050000477, text = "克服", romaji = "こくふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_112.ogg")
                option(id = 2050000478, text = "好み", romaji = "このみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_119.ogg")
                option(id = 2050000479, text = "穀物", romaji = "こくもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_113.ogg")
            }
            challenge(id = 660000240, lessonId = 16015, type = ChallengeType.INTRO, question = "wheat", orderIndex = 0) {
                option(id = 2050000480, text = "小麦", romaji = "こむぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_120.ogg")
            }
            challenge(id = 660000241, lessonId = 16015, type = ChallengeType.INTRO, question = "confusion", orderIndex = 1) {
                option(id = 2050000481, text = "混雑", romaji = "こんざつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_121.ogg")
            }
            challenge(id = 660000242, lessonId = 16015, type = ChallengeType.INTRO, question = "engagement", orderIndex = 2) {
                option(id = 2050000482, text = "婚約", romaji = "こんやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_122.ogg")
            }
            challenge(id = 660000243, lessonId = 16015, type = ChallengeType.INTRO, question = "least", orderIndex = 3) {
                option(id = 2050000483, text = "最低", romaji = "さいてい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_123.ogg")
            }
            challenge(id = 660000244, lessonId = 16015, type = ChallengeType.INTRO, question = "ingredients", orderIndex = 4) {
                option(id = 2050000484, text = "材料", romaji = "ざいりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_124.ogg")
            }
            challenge(id = 660000245, lessonId = 16015, type = ChallengeType.INTRO, question = "to go against", orderIndex = 5) {
                option(id = 2050000485, text = "逆らう", romaji = "さからう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_125.ogg")
            }
            challenge(id = 660000246, lessonId = 16015, type = ChallengeType.INTRO, question = "helping", orderIndex = 6) {
                option(id = 2050000486, text = "盛り", romaji = "さかり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_126.ogg")
            }
            challenge(id = 660000247, lessonId = 16015, type = ChallengeType.INTRO, question = "to tear", orderIndex = 7) {
                option(id = 2050000487, text = "裂く", romaji = "さく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_127.ogg")
            }
            challenge(id = 660000248, lessonId = 16015, type = ChallengeType.SELECT, question = "Which word means 'wheat'?", orderIndex = 8) {
                option(id = 2050000488, text = "婚約", romaji = "こんやく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_122.ogg")
                option(id = 2050000489, text = "小麦", romaji = "こむぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_120.ogg")
                option(id = 2050000490, text = "混雑", romaji = "こんざつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_121.ogg")
            }
            challenge(id = 660000249, lessonId = 16015, type = ChallengeType.SELECT, question = "Which word means 'confusion'?", orderIndex = 9) {
                option(id = 2050000491, text = "婚約", romaji = "こんやく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_122.ogg")
                option(id = 2050000492, text = "小麦", romaji = "こむぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_120.ogg")
                option(id = 2050000493, text = "混雑", romaji = "こんざつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_121.ogg")
            }
            challenge(id = 660000250, lessonId = 16015, type = ChallengeType.SELECT, question = "Which word means 'engagement'?", orderIndex = 10) {
                option(id = 2050000494, text = "婚約", romaji = "こんやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_122.ogg")
                option(id = 2050000495, text = "小麦", romaji = "こむぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_120.ogg")
                option(id = 2050000496, text = "混雑", romaji = "こんざつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_121.ogg")
            }
            challenge(id = 660000251, lessonId = 16015, type = ChallengeType.SELECT, question = "Which word means 'least'?", orderIndex = 11) {
                option(id = 2050000497, text = "小麦", romaji = "こむぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_120.ogg")
                option(id = 2050000498, text = "最低", romaji = "さいてい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_123.ogg")
                option(id = 2050000499, text = "混雑", romaji = "こんざつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_121.ogg")
            }
            challenge(id = 660000252, lessonId = 16015, type = ChallengeType.SELECT, question = "Which word means 'ingredients'?", orderIndex = 12) {
                option(id = 2050000500, text = "小麦", romaji = "こむぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_120.ogg")
                option(id = 2050000501, text = "材料", romaji = "ざいりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_124.ogg")
                option(id = 2050000502, text = "混雑", romaji = "こんざつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_121.ogg")
            }
            challenge(id = 660000253, lessonId = 16015, type = ChallengeType.SELECT, question = "Which word means 'to go against'?", orderIndex = 13) {
                option(id = 2050000503, text = "小麦", romaji = "こむぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_120.ogg")
                option(id = 2050000504, text = "混雑", romaji = "こんざつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_121.ogg")
                option(id = 2050000505, text = "逆らう", romaji = "さからう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_125.ogg")
            }
            challenge(id = 660000254, lessonId = 16015, type = ChallengeType.SELECT, question = "Which word means 'helping'?", orderIndex = 14) {
                option(id = 2050000506, text = "小麦", romaji = "こむぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_120.ogg")
                option(id = 2050000507, text = "混雑", romaji = "こんざつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_121.ogg")
                option(id = 2050000508, text = "盛り", romaji = "さかり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_126.ogg")
            }
            challenge(id = 660000255, lessonId = 16015, type = ChallengeType.SELECT, question = "Which word means 'to tear'?", orderIndex = 15) {
                option(id = 2050000509, text = "小麦", romaji = "こむぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_120.ogg")
                option(id = 2050000510, text = "混雑", romaji = "こんざつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_121.ogg")
                option(id = 2050000511, text = "裂く", romaji = "さく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_127.ogg")
            }
            challenge(id = 660000256, lessonId = 16016, type = ChallengeType.INTRO, question = "cherry blossom", orderIndex = 0) {
                option(id = 2050000512, text = "桜", romaji = "さくら", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_128.ogg")
            }
            challenge(id = 660000257, lessonId = 16016, type = ChallengeType.INTRO, question = "alcohol", orderIndex = 1) {
                option(id = 2050000513, text = "酒", romaji = "さけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_129.ogg")
            }
            challenge(id = 660000258, lessonId = 16016, type = ChallengeType.INTRO, question = "to invite", orderIndex = 2) {
                option(id = 2050000514, text = "誘う", romaji = "さそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_130.ogg")
            }
            challenge(id = 660000259, lessonId = 16016, type = ChallengeType.INTRO, question = "beans", orderIndex = 3) {
                option(id = 2050000515, text = "豆", romaji = "まめ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_131.ogg")
            }
            challenge(id = 660000260, lessonId = 16016, type = ChallengeType.INTRO, question = "expression of sympathy", orderIndex = 4) {
                option(id = 2050000516, text = "見舞い", romaji = "みまい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_132.ogg")
            }
            challenge(id = 660000261, lessonId = 16016, type = ChallengeType.INTRO, question = "strange", orderIndex = 5) {
                option(id = 2050000517, text = "妙", romaji = "みょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_133.ogg")
            }
            challenge(id = 660000262, lessonId = 16016, type = ChallengeType.INTRO, question = "future", orderIndex = 6) {
                option(id = 2050000518, text = "未来", romaji = "みらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_134.ogg")
            }
            challenge(id = 660000263, lessonId = 16016, type = ChallengeType.INTRO, question = "charm", orderIndex = 7) {
                option(id = 2050000519, text = "魅力", romaji = "みりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_135.ogg")
            }
            challenge(id = 660000264, lessonId = 16016, type = ChallengeType.SELECT, question = "Which word means 'cherry blossom'?", orderIndex = 8) {
                option(id = 2050000520, text = "桜", romaji = "さくら", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_128.ogg")
                option(id = 2050000521, text = "誘う", romaji = "さそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_130.ogg")
                option(id = 2050000522, text = "酒", romaji = "さけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_129.ogg")
            }
            challenge(id = 660000265, lessonId = 16016, type = ChallengeType.SELECT, question = "Which word means 'alcohol'?", orderIndex = 9) {
                option(id = 2050000523, text = "桜", romaji = "さくら", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_128.ogg")
                option(id = 2050000524, text = "誘う", romaji = "さそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_130.ogg")
                option(id = 2050000525, text = "酒", romaji = "さけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_129.ogg")
            }
            challenge(id = 660000266, lessonId = 16016, type = ChallengeType.SELECT, question = "Which word means 'to invite'?", orderIndex = 10) {
                option(id = 2050000526, text = "桜", romaji = "さくら", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_128.ogg")
                option(id = 2050000527, text = "誘う", romaji = "さそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_130.ogg")
                option(id = 2050000528, text = "酒", romaji = "さけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_129.ogg")
            }
            challenge(id = 660000267, lessonId = 16016, type = ChallengeType.SELECT, question = "Which word means 'beans'?", orderIndex = 11) {
                option(id = 2050000529, text = "桜", romaji = "さくら", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_128.ogg")
                option(id = 2050000530, text = "豆", romaji = "まめ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_131.ogg")
                option(id = 2050000531, text = "酒", romaji = "さけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_129.ogg")
            }
            challenge(id = 660000268, lessonId = 16016, type = ChallengeType.SELECT, question = "Which word means 'expression of sympathy'?", orderIndex = 12) {
                option(id = 2050000532, text = "桜", romaji = "さくら", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_128.ogg")
                option(id = 2050000533, text = "見舞い", romaji = "みまい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_132.ogg")
                option(id = 2050000534, text = "酒", romaji = "さけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_129.ogg")
            }
            challenge(id = 660000269, lessonId = 16016, type = ChallengeType.SELECT, question = "Which word means 'strange'?", orderIndex = 13) {
                option(id = 2050000535, text = "妙", romaji = "みょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_133.ogg")
                option(id = 2050000536, text = "桜", romaji = "さくら", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_128.ogg")
                option(id = 2050000537, text = "酒", romaji = "さけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_129.ogg")
            }
            challenge(id = 660000270, lessonId = 16016, type = ChallengeType.SELECT, question = "Which word means 'future'?", orderIndex = 14) {
                option(id = 2050000538, text = "未来", romaji = "みらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_134.ogg")
                option(id = 2050000539, text = "桜", romaji = "さくら", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_128.ogg")
                option(id = 2050000540, text = "酒", romaji = "さけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_129.ogg")
            }
            challenge(id = 660000271, lessonId = 16016, type = ChallengeType.SELECT, question = "Which word means 'charm'?", orderIndex = 15) {
                option(id = 2050000541, text = "桜", romaji = "さくら", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_128.ogg")
                option(id = 2050000542, text = "酒", romaji = "さけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_129.ogg")
                option(id = 2050000543, text = "魅力", romaji = "みりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_135.ogg")
            }
            challenge(id = 660000272, lessonId = 16017, type = ChallengeType.INTRO, question = "to steam", orderIndex = 0) {
                option(id = 2050000544, text = "蒸す", romaji = "むす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_136.ogg")
            }
            challenge(id = 660000273, lessonId = 16017, type = ChallengeType.INTRO, question = "order", orderIndex = 1) {
                option(id = 2050000545, text = "命令", romaji = "めいれい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_137.ogg")
            }
            challenge(id = 660000274, lessonId = 16017, type = ChallengeType.INTRO, question = "meals", orderIndex = 2) {
                option(id = 2050000546, text = "飯", romaji = "めし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_138.ogg")
            }
            challenge(id = 660000275, lessonId = 16017, type = ChallengeType.INTRO, question = "apology", orderIndex = 3) {
                option(id = 2050000547, text = "申し訳", romaji = "もうしわけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_139.ogg")
            }
            challenge(id = 660000276, lessonId = 16017, type = ChallengeType.INTRO, question = "blanket", orderIndex = 4) {
                option(id = 2050000548, text = "毛布", romaji = "もうふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_140.ogg")
            }
            challenge(id = 660000277, lessonId = 16017, type = ChallengeType.INTRO, question = "to burn", orderIndex = 5) {
                option(id = 2050000549, text = "燃える", romaji = "もえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_141.ogg")
            }
            challenge(id = 660000278, lessonId = 16017, type = ChallengeType.INTRO, question = "mark", orderIndex = 6) {
                option(id = 2050000550, text = "目標", romaji = "もくひょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_142.ogg")
            }
            challenge(id = 660000279, lessonId = 16017, type = ChallengeType.INTRO, question = "origin", orderIndex = 7) {
                option(id = 2050000551, text = "元", romaji = "もと", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_143.ogg")
            }
            challenge(id = 660000280, lessonId = 16017, type = ChallengeType.SELECT, question = "Which word means 'to steam'?", orderIndex = 8) {
                option(id = 2050000552, text = "命令", romaji = "めいれい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_137.ogg")
                option(id = 2050000553, text = "蒸す", romaji = "むす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_136.ogg")
                option(id = 2050000554, text = "飯", romaji = "めし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_138.ogg")
            }
            challenge(id = 660000281, lessonId = 16017, type = ChallengeType.SELECT, question = "Which word means 'order'?", orderIndex = 9) {
                option(id = 2050000555, text = "命令", romaji = "めいれい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_137.ogg")
                option(id = 2050000556, text = "蒸す", romaji = "むす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_136.ogg")
                option(id = 2050000557, text = "飯", romaji = "めし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_138.ogg")
            }
            challenge(id = 660000282, lessonId = 16017, type = ChallengeType.SELECT, question = "Which word means 'meals'?", orderIndex = 10) {
                option(id = 2050000558, text = "命令", romaji = "めいれい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_137.ogg")
                option(id = 2050000559, text = "蒸す", romaji = "むす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_136.ogg")
                option(id = 2050000560, text = "飯", romaji = "めし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_138.ogg")
            }
            challenge(id = 660000283, lessonId = 16017, type = ChallengeType.SELECT, question = "Which word means 'apology'?", orderIndex = 11) {
                option(id = 2050000561, text = "命令", romaji = "めいれい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_137.ogg")
                option(id = 2050000562, text = "申し訳", romaji = "もうしわけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_139.ogg")
                option(id = 2050000563, text = "蒸す", romaji = "むす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_136.ogg")
            }
            challenge(id = 660000284, lessonId = 16017, type = ChallengeType.SELECT, question = "Which word means 'blanket'?", orderIndex = 12) {
                option(id = 2050000564, text = "命令", romaji = "めいれい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_137.ogg")
                option(id = 2050000565, text = "毛布", romaji = "もうふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_140.ogg")
                option(id = 2050000566, text = "蒸す", romaji = "むす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_136.ogg")
            }
            challenge(id = 660000285, lessonId = 16017, type = ChallengeType.SELECT, question = "Which word means 'to burn'?", orderIndex = 13) {
                option(id = 2050000567, text = "命令", romaji = "めいれい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_137.ogg")
                option(id = 2050000568, text = "燃える", romaji = "もえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_141.ogg")
                option(id = 2050000569, text = "蒸す", romaji = "むす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_136.ogg")
            }
            challenge(id = 660000286, lessonId = 16017, type = ChallengeType.SELECT, question = "Which word means 'mark'?", orderIndex = 14) {
                option(id = 2050000570, text = "命令", romaji = "めいれい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_137.ogg")
                option(id = 2050000571, text = "目標", romaji = "もくひょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_142.ogg")
                option(id = 2050000572, text = "蒸す", romaji = "むす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_136.ogg")
            }
            challenge(id = 660000287, lessonId = 16017, type = ChallengeType.SELECT, question = "Which word means 'origin'?", orderIndex = 15) {
                option(id = 2050000573, text = "元", romaji = "もと", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_143.ogg")
                option(id = 2050000574, text = "命令", romaji = "めいれい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_137.ogg")
                option(id = 2050000575, text = "蒸す", romaji = "むす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_136.ogg")
            }
            challenge(id = 660000288, lessonId = 16018, type = ChallengeType.INTRO, question = "to be grounded on", orderIndex = 0) {
                option(id = 2050000576, text = "基づく", romaji = "もとづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_144.ogg")
            }
            challenge(id = 660000289, lessonId = 16018, type = ChallengeType.INTRO, question = "a complaint", orderIndex = 1) {
                option(id = 2050000577, text = "文句", romaji = "もんく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_145.ogg")
            }
            challenge(id = 660000290, lessonId = 16018, type = ChallengeType.INTRO, question = "role", orderIndex = 2) {
                option(id = 2050000578, text = "役", romaji = "やく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_146.ogg")
            }
            challenge(id = 660000291, lessonId = 16018, type = ChallengeType.INTRO, question = "to translate", orderIndex = 3) {
                option(id = 2050000579, text = "訳す", romaji = "やくす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_147.ogg")
            }
            challenge(id = 660000292, lessonId = 16018, type = ChallengeType.INTRO, question = "assigning parts", orderIndex = 4) {
                option(id = 2050000580, text = "役割", romaji = "やくわり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_148.ogg")
            }
            challenge(id = 660000293, lessonId = 16018, type = ChallengeType.INTRO, question = "trouble", orderIndex = 5) {
                option(id = 2050000581, text = "厄介", romaji = "やっかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_149.ogg")
            }
            challenge(id = 660000294, lessonId = 16018, type = ChallengeType.INTRO, question = "to employ", orderIndex = 6) {
                option(id = 2050000582, text = "雇う", romaji = "やとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_150.ogg")
            }
            challenge(id = 660000295, lessonId = 16018, type = ChallengeType.INTRO, question = "only", orderIndex = 7) {
                option(id = 2050000583, text = "唯一", romaji = "ゆいいつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_151.ogg")
            }
            challenge(id = 660000296, lessonId = 16018, type = ChallengeType.SELECT, question = "Which word means 'to be grounded on'?", orderIndex = 8) {
                option(id = 2050000584, text = "基づく", romaji = "もとづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_144.ogg")
                option(id = 2050000585, text = "役", romaji = "やく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_146.ogg")
                option(id = 2050000586, text = "文句", romaji = "もんく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_145.ogg")
            }
            challenge(id = 660000297, lessonId = 16018, type = ChallengeType.SELECT, question = "Which word means 'a complaint'?", orderIndex = 9) {
                option(id = 2050000587, text = "基づく", romaji = "もとづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_144.ogg")
                option(id = 2050000588, text = "役", romaji = "やく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_146.ogg")
                option(id = 2050000589, text = "文句", romaji = "もんく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_145.ogg")
            }
            challenge(id = 660000298, lessonId = 16018, type = ChallengeType.SELECT, question = "Which word means 'role'?", orderIndex = 10) {
                option(id = 2050000590, text = "基づく", romaji = "もとづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_144.ogg")
                option(id = 2050000591, text = "役", romaji = "やく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_146.ogg")
                option(id = 2050000592, text = "文句", romaji = "もんく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_145.ogg")
            }
            challenge(id = 660000299, lessonId = 16018, type = ChallengeType.SELECT, question = "Which word means 'to translate'?", orderIndex = 11) {
                option(id = 2050000593, text = "基づく", romaji = "もとづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_144.ogg")
                option(id = 2050000594, text = "文句", romaji = "もんく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_145.ogg")
                option(id = 2050000595, text = "訳す", romaji = "やくす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_147.ogg")
            }
            challenge(id = 660000300, lessonId = 16018, type = ChallengeType.SELECT, question = "Which word means 'assigning parts'?", orderIndex = 12) {
                option(id = 2050000596, text = "基づく", romaji = "もとづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_144.ogg")
                option(id = 2050000597, text = "役割", romaji = "やくわり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_148.ogg")
                option(id = 2050000598, text = "文句", romaji = "もんく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_145.ogg")
            }
            challenge(id = 660000301, lessonId = 16018, type = ChallengeType.SELECT, question = "Which word means 'trouble'?", orderIndex = 13) {
                option(id = 2050000599, text = "厄介", romaji = "やっかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_149.ogg")
                option(id = 2050000600, text = "基づく", romaji = "もとづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_144.ogg")
                option(id = 2050000601, text = "文句", romaji = "もんく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_145.ogg")
            }
            challenge(id = 660000302, lessonId = 16018, type = ChallengeType.SELECT, question = "Which word means 'to employ'?", orderIndex = 14) {
                option(id = 2050000602, text = "基づく", romaji = "もとづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_144.ogg")
                option(id = 2050000603, text = "文句", romaji = "もんく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_145.ogg")
                option(id = 2050000604, text = "雇う", romaji = "やとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_150.ogg")
            }
            challenge(id = 660000303, lessonId = 16018, type = ChallengeType.SELECT, question = "Which word means 'only'?", orderIndex = 15) {
                option(id = 2050000605, text = "唯一", romaji = "ゆいいつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_151.ogg")
                option(id = 2050000606, text = "基づく", romaji = "もとづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_144.ogg")
                option(id = 2050000607, text = "文句", romaji = "もんく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_145.ogg")
            }
            challenge(id = 660000304, lessonId = 16019, type = ChallengeType.INTRO, question = "overall victory", orderIndex = 0) {
                option(id = 2050000608, text = "優勝", romaji = "ゆうしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_152.ogg")
            }
            challenge(id = 660000305, lessonId = 16019, type = ChallengeType.INTRO, question = "to boil", orderIndex = 1) {
                option(id = 2050000609, text = "茹でる", romaji = "ゆでる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_153.ogg")
            }
            challenge(id = 660000306, lessonId = 16019, type = ChallengeType.INTRO, question = "to get drunk", orderIndex = 2) {
                option(id = 2050000610, text = "酔う", romaji = "よう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_154.ogg")
            }
            challenge(id = 660000307, lessonId = 16019, type = ChallengeType.INTRO, question = "aspect", orderIndex = 3) {
                option(id = 2050000611, text = "様子", romaji = "ようす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_155.ogg")
            }
            challenge(id = 660000308, lessonId = 16019, type = ChallengeType.INTRO, question = "to cross", orderIndex = 4) {
                option(id = 2050000612, text = "横切る", romaji = "よこぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_156.ogg")
            }
            challenge(id = 660000309, lessonId = 16019, type = ChallengeType.INTRO, question = "to collect", orderIndex = 5) {
                option(id = 2050000613, text = "寄せる", romaji = "よせる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_157.ogg")
            }
            challenge(id = 660000310, lessonId = 16019, type = ChallengeType.INTRO, question = "prediction", orderIndex = 6) {
                option(id = 2050000614, text = "予測", romaji = "よそく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_158.ogg")
            }
            challenge(id = 660000311, lessonId = 16019, type = ChallengeType.INTRO, question = "extra", orderIndex = 7) {
                option(id = 2050000615, text = "余分", romaji = "よぶん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_159.ogg")
            }
            challenge(id = 660000312, lessonId = 16019, type = ChallengeType.SELECT, question = "Which word means 'overall victory'?", orderIndex = 8) {
                option(id = 2050000616, text = "優勝", romaji = "ゆうしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_152.ogg")
                option(id = 2050000617, text = "茹でる", romaji = "ゆでる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_153.ogg")
                option(id = 2050000618, text = "酔う", romaji = "よう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_154.ogg")
            }
            challenge(id = 660000313, lessonId = 16019, type = ChallengeType.SELECT, question = "Which word means 'to boil'?", orderIndex = 9) {
                option(id = 2050000619, text = "優勝", romaji = "ゆうしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_152.ogg")
                option(id = 2050000620, text = "茹でる", romaji = "ゆでる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_153.ogg")
                option(id = 2050000621, text = "酔う", romaji = "よう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_154.ogg")
            }
            challenge(id = 660000314, lessonId = 16019, type = ChallengeType.SELECT, question = "Which word means 'to get drunk'?", orderIndex = 10) {
                option(id = 2050000622, text = "優勝", romaji = "ゆうしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_152.ogg")
                option(id = 2050000623, text = "茹でる", romaji = "ゆでる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_153.ogg")
                option(id = 2050000624, text = "酔う", romaji = "よう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_154.ogg")
            }
            challenge(id = 660000315, lessonId = 16019, type = ChallengeType.SELECT, question = "Which word means 'aspect'?", orderIndex = 11) {
                option(id = 2050000625, text = "優勝", romaji = "ゆうしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_152.ogg")
                option(id = 2050000626, text = "様子", romaji = "ようす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_155.ogg")
                option(id = 2050000627, text = "茹でる", romaji = "ゆでる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_153.ogg")
            }
            challenge(id = 660000316, lessonId = 16019, type = ChallengeType.SELECT, question = "Which word means 'to cross'?", orderIndex = 12) {
                option(id = 2050000628, text = "優勝", romaji = "ゆうしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_152.ogg")
                option(id = 2050000629, text = "横切る", romaji = "よこぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_156.ogg")
                option(id = 2050000630, text = "茹でる", romaji = "ゆでる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_153.ogg")
            }
            challenge(id = 660000317, lessonId = 16019, type = ChallengeType.SELECT, question = "Which word means 'to collect'?", orderIndex = 13) {
                option(id = 2050000631, text = "優勝", romaji = "ゆうしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_152.ogg")
                option(id = 2050000632, text = "寄せる", romaji = "よせる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_157.ogg")
                option(id = 2050000633, text = "茹でる", romaji = "ゆでる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_153.ogg")
            }
            challenge(id = 660000318, lessonId = 16019, type = ChallengeType.SELECT, question = "Which word means 'prediction'?", orderIndex = 14) {
                option(id = 2050000634, text = "予測", romaji = "よそく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_158.ogg")
                option(id = 2050000635, text = "優勝", romaji = "ゆうしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_152.ogg")
                option(id = 2050000636, text = "茹でる", romaji = "ゆでる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_153.ogg")
            }
            challenge(id = 660000319, lessonId = 16019, type = ChallengeType.SELECT, question = "Which word means 'extra'?", orderIndex = 15) {
                option(id = 2050000637, text = "余分", romaji = "よぶん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_159.ogg")
                option(id = 2050000638, text = "優勝", romaji = "ゆうしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_152.ogg")
                option(id = 2050000639, text = "茹でる", romaji = "ゆでる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_153.ogg")
            }
            challenge(id = 660000320, lessonId = 16020, type = ChallengeType.INTRO, question = "prevention", orderIndex = 0) {
                option(id = 2050000640, text = "予防", romaji = "よぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_160.ogg")
            }
            challenge(id = 660000321, lessonId = 16020, type = ChallengeType.INTRO, question = "bride", orderIndex = 1) {
                option(id = 2050000641, text = "嫁", romaji = "よめ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_161.ogg")
            }
            challenge(id = 660000322, lessonId = 16020, type = ChallengeType.INTRO, question = "to come from", orderIndex = 2) {
                option(id = 2050000642, text = "因る", romaji = "よる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_162.ogg")
            }
            challenge(id = 660000323, lessonId = 16020, type = ChallengeType.INTRO, question = "land", orderIndex = 3) {
                option(id = 2050000643, text = "陸", romaji = "りく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_163.ogg")
            }
            challenge(id = 660000324, lessonId = 16020, type = ChallengeType.INTRO, question = "rate", orderIndex = 4) {
                option(id = 2050000644, text = "率", romaji = "りつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_164.ogg")
            }
            challenge(id = 660000325, lessonId = 16020, type = ChallengeType.INTRO, question = "fashionable", orderIndex = 5) {
                option(id = 2050000645, text = "流行", romaji = "りゅうこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_165.ogg")
            }
            challenge(id = 660000326, lessonId = 16020, type = ChallengeType.INTRO, question = "quantity", orderIndex = 6) {
                option(id = 2050000646, text = "量", romaji = "りょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_166.ogg")
            }
            challenge(id = 660000327, lessonId = 16020, type = ChallengeType.INTRO, question = "instance", orderIndex = 7) {
                option(id = 2050000647, text = "例", romaji = "れい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_167.ogg")
            }
            challenge(id = 660000328, lessonId = 16020, type = ChallengeType.SELECT, question = "Which word means 'prevention'?", orderIndex = 8) {
                option(id = 2050000648, text = "予防", romaji = "よぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_160.ogg")
                option(id = 2050000649, text = "因る", romaji = "よる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_162.ogg")
                option(id = 2050000650, text = "嫁", romaji = "よめ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_161.ogg")
            }
            challenge(id = 660000329, lessonId = 16020, type = ChallengeType.SELECT, question = "Which word means 'bride'?", orderIndex = 9) {
                option(id = 2050000651, text = "予防", romaji = "よぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_160.ogg")
                option(id = 2050000652, text = "因る", romaji = "よる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_162.ogg")
                option(id = 2050000653, text = "嫁", romaji = "よめ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_161.ogg")
            }
            challenge(id = 660000330, lessonId = 16020, type = ChallengeType.SELECT, question = "Which word means 'to come from'?", orderIndex = 10) {
                option(id = 2050000654, text = "予防", romaji = "よぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_160.ogg")
                option(id = 2050000655, text = "因る", romaji = "よる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_162.ogg")
                option(id = 2050000656, text = "嫁", romaji = "よめ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_161.ogg")
            }
            challenge(id = 660000331, lessonId = 16020, type = ChallengeType.SELECT, question = "Which word means 'land'?", orderIndex = 11) {
                option(id = 2050000657, text = "予防", romaji = "よぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_160.ogg")
                option(id = 2050000658, text = "嫁", romaji = "よめ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_161.ogg")
                option(id = 2050000659, text = "陸", romaji = "りく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_163.ogg")
            }
            challenge(id = 660000332, lessonId = 16020, type = ChallengeType.SELECT, question = "Which word means 'rate'?", orderIndex = 12) {
                option(id = 2050000660, text = "予防", romaji = "よぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_160.ogg")
                option(id = 2050000661, text = "嫁", romaji = "よめ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_161.ogg")
                option(id = 2050000662, text = "率", romaji = "りつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_164.ogg")
            }
            challenge(id = 660000333, lessonId = 16020, type = ChallengeType.SELECT, question = "Which word means 'fashionable'?", orderIndex = 13) {
                option(id = 2050000663, text = "予防", romaji = "よぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_160.ogg")
                option(id = 2050000664, text = "嫁", romaji = "よめ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_161.ogg")
                option(id = 2050000665, text = "流行", romaji = "りゅうこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_165.ogg")
            }
            challenge(id = 660000334, lessonId = 16020, type = ChallengeType.SELECT, question = "Which word means 'quantity'?", orderIndex = 14) {
                option(id = 2050000666, text = "予防", romaji = "よぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_160.ogg")
                option(id = 2050000667, text = "嫁", romaji = "よめ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_161.ogg")
                option(id = 2050000668, text = "量", romaji = "りょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_166.ogg")
            }
            challenge(id = 660000335, lessonId = 16020, type = ChallengeType.SELECT, question = "Which word means 'instance'?", orderIndex = 15) {
                option(id = 2050000669, text = "予防", romaji = "よぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_160.ogg")
                option(id = 2050000670, text = "例", romaji = "れい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_167.ogg")
                option(id = 2050000671, text = "嫁", romaji = "よめ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_161.ogg")
            }
            challenge(id = 660000336, lessonId = 16021, type = ChallengeType.INTRO, question = "exception", orderIndex = 0) {
                option(id = 2050000672, text = "例外", romaji = "れいがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_168.ogg")
            }
            challenge(id = 660000337, lessonId = 16021, type = ChallengeType.INTRO, question = "ring", orderIndex = 1) {
                option(id = 2050000673, text = "輪", romaji = "わ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_169.ogg")
            }
            challenge(id = 660000338, lessonId = 16021, type = ChallengeType.INTRO, question = "side", orderIndex = 2) {
                option(id = 2050000674, text = "脇", romaji = "わき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_170.ogg")
            }
            challenge(id = 660000339, lessonId = 16021, type = ChallengeType.INTRO, question = "cotton", orderIndex = 3) {
                option(id = 2050000675, text = "綿", romaji = "わた", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_171.ogg")
            }
            challenge(id = 660000340, lessonId = 16021, type = ChallengeType.INTRO, question = "laugh", orderIndex = 4) {
                option(id = 2050000676, text = "笑い", romaji = "わらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_172.ogg")
            }
            challenge(id = 660000341, lessonId = 16021, type = ChallengeType.INTRO, question = "bay", orderIndex = 5) {
                option(id = 2050000677, text = "湾", romaji = "わん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_173.ogg")
            }
            challenge(id = 660000342, lessonId = 16021, type = ChallengeType.INTRO, question = "to stir-fry", orderIndex = 6) {
                option(id = 2050000678, text = "炒める", romaji = "いためる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_174.ogg")
            }
            challenge(id = 660000343, lessonId = 16021, type = ChallengeType.INTRO, question = "swirl", orderIndex = 7) {
                option(id = 2050000679, text = "渦", romaji = "うず", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_175.ogg")
            }
            challenge(id = 660000344, lessonId = 16021, type = ChallengeType.SELECT, question = "Which word means 'exception'?", orderIndex = 8) {
                option(id = 2050000680, text = "例外", romaji = "れいがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_168.ogg")
                option(id = 2050000681, text = "脇", romaji = "わき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_170.ogg")
                option(id = 2050000682, text = "輪", romaji = "わ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_169.ogg")
            }
            challenge(id = 660000345, lessonId = 16021, type = ChallengeType.SELECT, question = "Which word means 'ring'?", orderIndex = 9) {
                option(id = 2050000683, text = "例外", romaji = "れいがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_168.ogg")
                option(id = 2050000684, text = "脇", romaji = "わき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_170.ogg")
                option(id = 2050000685, text = "輪", romaji = "わ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_169.ogg")
            }
            challenge(id = 660000346, lessonId = 16021, type = ChallengeType.SELECT, question = "Which word means 'side'?", orderIndex = 10) {
                option(id = 2050000686, text = "例外", romaji = "れいがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_168.ogg")
                option(id = 2050000687, text = "脇", romaji = "わき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_170.ogg")
                option(id = 2050000688, text = "輪", romaji = "わ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_169.ogg")
            }
            challenge(id = 660000347, lessonId = 16021, type = ChallengeType.SELECT, question = "Which word means 'cotton'?", orderIndex = 11) {
                option(id = 2050000689, text = "例外", romaji = "れいがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_168.ogg")
                option(id = 2050000690, text = "綿", romaji = "わた", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_171.ogg")
                option(id = 2050000691, text = "輪", romaji = "わ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_169.ogg")
            }
            challenge(id = 660000348, lessonId = 16021, type = ChallengeType.SELECT, question = "Which word means 'laugh'?", orderIndex = 12) {
                option(id = 2050000692, text = "例外", romaji = "れいがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_168.ogg")
                option(id = 2050000693, text = "笑い", romaji = "わらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_172.ogg")
                option(id = 2050000694, text = "輪", romaji = "わ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_169.ogg")
            }
            challenge(id = 660000349, lessonId = 16021, type = ChallengeType.SELECT, question = "Which word means 'bay'?", orderIndex = 13) {
                option(id = 2050000695, text = "例外", romaji = "れいがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_168.ogg")
                option(id = 2050000696, text = "湾", romaji = "わん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_173.ogg")
                option(id = 2050000697, text = "輪", romaji = "わ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_169.ogg")
            }
            challenge(id = 660000350, lessonId = 16021, type = ChallengeType.SELECT, question = "Which word means 'to stir-fry'?", orderIndex = 14) {
                option(id = 2050000698, text = "例外", romaji = "れいがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_168.ogg")
                option(id = 2050000699, text = "炒める", romaji = "いためる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_174.ogg")
                option(id = 2050000700, text = "輪", romaji = "わ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_169.ogg")
            }
            challenge(id = 660000351, lessonId = 16021, type = ChallengeType.SELECT, question = "Which word means 'swirl'?", orderIndex = 15) {
                option(id = 2050000701, text = "例外", romaji = "れいがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_168.ogg")
                option(id = 2050000702, text = "渦", romaji = "うず", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_175.ogg")
                option(id = 2050000703, text = "輪", romaji = "わ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_169.ogg")
            }
            challenge(id = 660000352, lessonId = 16022, type = ChallengeType.INTRO, question = "chance", orderIndex = 0) {
                option(id = 2050000704, text = "縁", romaji = "えん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_176.ogg")
            }
            challenge(id = 660000353, lessonId = 16022, type = ChallengeType.INTRO, question = "tail", orderIndex = 1) {
                option(id = 2050000705, text = "尾", romaji = "お", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_177.ogg")
            }
            challenge(id = 660000354, lessonId = 16022, type = ChallengeType.INTRO, question = "hunting", orderIndex = 2) {
                option(id = 2050000706, text = "狩り", romaji = "かり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_178.ogg")
            }
            challenge(id = 660000355, lessonId = 16022, type = ChallengeType.INTRO, question = "cancer", orderIndex = 3) {
                option(id = 2050000707, text = "癌", romaji = "がん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_179.ogg")
            }
            challenge(id = 660000356, lessonId = 16022, type = ChallengeType.INTRO, question = "publication", orderIndex = 4) {
                option(id = 2050000708, text = "刊行", romaji = "かんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_180.ogg")
            }
            challenge(id = 660000357, lessonId = 16022, type = ChallengeType.INTRO, question = "bureaucrat", orderIndex = 5) {
                option(id = 2050000709, text = "官僚", romaji = "かんりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_181.ogg")
            }
            challenge(id = 660000358, lessonId = 16022, type = ChallengeType.INTRO, question = "to build", orderIndex = 6) {
                option(id = 2050000710, text = "築く", romaji = "きずく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_182.ogg")
            }
            challenge(id = 660000359, lessonId = 16022, type = ChallengeType.INTRO, question = "regulation", orderIndex = 7) {
                option(id = 2050000711, text = "規制", romaji = "きせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_183.ogg")
            }
            challenge(id = 660000360, lessonId = 16022, type = ChallengeType.SELECT, question = "Which word means 'chance'?", orderIndex = 8) {
                option(id = 2050000712, text = "尾", romaji = "お", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_177.ogg")
                option(id = 2050000713, text = "狩り", romaji = "かり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_178.ogg")
                option(id = 2050000714, text = "縁", romaji = "えん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_176.ogg")
            }
            challenge(id = 660000361, lessonId = 16022, type = ChallengeType.SELECT, question = "Which word means 'tail'?", orderIndex = 9) {
                option(id = 2050000715, text = "尾", romaji = "お", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_177.ogg")
                option(id = 2050000716, text = "狩り", romaji = "かり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_178.ogg")
                option(id = 2050000717, text = "縁", romaji = "えん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_176.ogg")
            }
            challenge(id = 660000362, lessonId = 16022, type = ChallengeType.SELECT, question = "Which word means 'hunting'?", orderIndex = 10) {
                option(id = 2050000718, text = "尾", romaji = "お", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_177.ogg")
                option(id = 2050000719, text = "狩り", romaji = "かり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_178.ogg")
                option(id = 2050000720, text = "縁", romaji = "えん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_176.ogg")
            }
            challenge(id = 660000363, lessonId = 16022, type = ChallengeType.SELECT, question = "Which word means 'cancer'?", orderIndex = 11) {
                option(id = 2050000721, text = "尾", romaji = "お", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_177.ogg")
                option(id = 2050000722, text = "癌", romaji = "がん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_179.ogg")
                option(id = 2050000723, text = "縁", romaji = "えん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_176.ogg")
            }
            challenge(id = 660000364, lessonId = 16022, type = ChallengeType.SELECT, question = "Which word means 'publication'?", orderIndex = 12) {
                option(id = 2050000724, text = "刊行", romaji = "かんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_180.ogg")
                option(id = 2050000725, text = "尾", romaji = "お", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_177.ogg")
                option(id = 2050000726, text = "縁", romaji = "えん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_176.ogg")
            }
            challenge(id = 660000365, lessonId = 16022, type = ChallengeType.SELECT, question = "Which word means 'bureaucrat'?", orderIndex = 13) {
                option(id = 2050000727, text = "官僚", romaji = "かんりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_181.ogg")
                option(id = 2050000728, text = "尾", romaji = "お", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_177.ogg")
                option(id = 2050000729, text = "縁", romaji = "えん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_176.ogg")
            }
            challenge(id = 660000366, lessonId = 16022, type = ChallengeType.SELECT, question = "Which word means 'to build'?", orderIndex = 14) {
                option(id = 2050000730, text = "尾", romaji = "お", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_177.ogg")
                option(id = 2050000731, text = "築く", romaji = "きずく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_182.ogg")
                option(id = 2050000732, text = "縁", romaji = "えん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_176.ogg")
            }
            challenge(id = 660000367, lessonId = 16022, type = ChallengeType.SELECT, question = "Which word means 'regulation'?", orderIndex = 15) {
                option(id = 2050000733, text = "尾", romaji = "お", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_177.ogg")
                option(id = 2050000734, text = "縁", romaji = "えん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_176.ogg")
                option(id = 2050000735, text = "規制", romaji = "きせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_183.ogg")
            }
            challenge(id = 660000368, lessonId = 16023, type = ChallengeType.INTRO, question = "hill", orderIndex = 0) {
                option(id = 2050000736, text = "丘陵", romaji = "きゅうりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
            }
            challenge(id = 660000369, lessonId = 16023, type = ChallengeType.INTRO, question = "conference", orderIndex = 1) {
                option(id = 2050000737, text = "協議", romaji = "きょうぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
            }
            challenge(id = 660000370, lessonId = 16023, type = ChallengeType.INTRO, question = "penalty", orderIndex = 2) {
                option(id = 2050000738, text = "刑", romaji = "けい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_186.ogg")
            }
            challenge(id = 660000371, lessonId = 16023, type = ChallengeType.INTRO, question = "excitement", orderIndex = 3) {
                option(id = 2050000739, text = "興奮", romaji = "こうふん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_187.ogg")
            }
            challenge(id = 660000372, lessonId = 16023, type = ChallengeType.INTRO, question = "words", orderIndex = 4) {
                option(id = 2050000740, text = "語句", romaji = "ごく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_188.ogg")
            }
            challenge(id = 660000373, lessonId = 16023, type = ChallengeType.INTRO, question = "equipment", orderIndex = 5) {
                option(id = 2050000741, text = "設備", romaji = "せつび", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_189.ogg")
            }
            challenge(id = 660000374, lessonId = 16023, type = ChallengeType.INTRO, question = "destruction", orderIndex = 6) {
                option(id = 2050000742, text = "絶滅", romaji = "ぜつめつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_190.ogg")
            }
            challenge(id = 660000375, lessonId = 16023, type = ChallengeType.INTRO, question = "good", orderIndex = 7) {
                option(id = 2050000743, text = "善", romaji = "ぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_191.ogg")
            }
            challenge(id = 660000376, lessonId = 16023, type = ChallengeType.INTRO, question = "detergent", orderIndex = 8) {
                option(id = 2050000744, text = "洗剤", romaji = "せんざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_192.ogg")
            }
            challenge(id = 660000377, lessonId = 16023, type = ChallengeType.INTRO, question = "elephant", orderIndex = 9) {
                option(id = 2050000745, text = "象", romaji = "ぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_193.ogg")
            }
            challenge(id = 660000378, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'hill'?", orderIndex = 10) {
                option(id = 2050000746, text = "丘陵", romaji = "きゅうりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000747, text = "刑", romaji = "けい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_186.ogg")
                option(id = 2050000748, text = "協議", romaji = "きょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
            }
            challenge(id = 660000379, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'conference'?", orderIndex = 11) {
                option(id = 2050000749, text = "丘陵", romaji = "きゅうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000750, text = "刑", romaji = "けい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_186.ogg")
                option(id = 2050000751, text = "協議", romaji = "きょうぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
            }
            challenge(id = 660000380, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'penalty'?", orderIndex = 12) {
                option(id = 2050000752, text = "丘陵", romaji = "きゅうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000753, text = "刑", romaji = "けい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_186.ogg")
                option(id = 2050000754, text = "協議", romaji = "きょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
            }
            challenge(id = 660000381, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'excitement'?", orderIndex = 13) {
                option(id = 2050000755, text = "丘陵", romaji = "きゅうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000756, text = "協議", romaji = "きょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
                option(id = 2050000757, text = "興奮", romaji = "こうふん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_187.ogg")
            }
            challenge(id = 660000382, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'words'?", orderIndex = 14) {
                option(id = 2050000758, text = "丘陵", romaji = "きゅうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000759, text = "協議", romaji = "きょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
                option(id = 2050000760, text = "語句", romaji = "ごく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_188.ogg")
            }
            challenge(id = 660000383, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'equipment'?", orderIndex = 15) {
                option(id = 2050000761, text = "丘陵", romaji = "きゅうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000762, text = "協議", romaji = "きょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
                option(id = 2050000763, text = "設備", romaji = "せつび", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_189.ogg")
            }
            challenge(id = 660000384, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'destruction'?", orderIndex = 16) {
                option(id = 2050000764, text = "丘陵", romaji = "きゅうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000765, text = "協議", romaji = "きょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
                option(id = 2050000766, text = "絶滅", romaji = "ぜつめつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_190.ogg")
            }
            challenge(id = 660000385, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'good'?", orderIndex = 17) {
                option(id = 2050000767, text = "丘陵", romaji = "きゅうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000768, text = "協議", romaji = "きょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
                option(id = 2050000769, text = "善", romaji = "ぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_191.ogg")
            }
            challenge(id = 660000386, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'detergent'?", orderIndex = 18) {
                option(id = 2050000770, text = "丘陵", romaji = "きゅうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000771, text = "協議", romaji = "きょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
                option(id = 2050000772, text = "洗剤", romaji = "せんざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_192.ogg")
            }
            challenge(id = 660000387, lessonId = 16023, type = ChallengeType.SELECT, question = "Which word means 'elephant'?", orderIndex = 19) {
                option(id = 2050000773, text = "丘陵", romaji = "きゅうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_184.ogg")
                option(id = 2050000774, text = "協議", romaji = "きょうぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_185.ogg")
                option(id = 2050000775, text = "象", romaji = "ぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_193.ogg")
            }
            challenge(id = 660000388, lessonId = 16024, type = ChallengeType.STORY, question = "What do some students value more than memorising new words every day?", orderIndex = 0, passageId = 33000005) {
                option(id = 2050000776, text = "Reading books and articles they like", correct = true)
                option(id = 2050000777, text = "Checking a dictionary for every single unfamiliar word", correct = false)
                option(id = 2050000778, text = "Avoiding speaking practice with classmates", correct = false)
            }
            challenge(id = 660000389, lessonId = 16024, type = ChallengeType.STORY, question = "What helps a new word stay in memory?", orderIndex = 1, passageId = 33000005) {
                option(id = 2050000779, text = "Guessing its meaning from the context", correct = true)
                option(id = 2050000780, text = "Checking the exact dictionary entry immediately", correct = false)
                option(id = 2050000781, text = "Ignoring the surrounding sentences completely", correct = false)
            }
            challenge(id = 660000390, lessonId = 16024, type = ChallengeType.STORY, question = "What does the teacher say is a shortcut to improvement?", orderIndex = 2, passageId = 33000005) {
                option(id = 2050000782, text = "Continuing to speak without fearing mistakes", correct = true)
                option(id = 2050000783, text = "Waiting in silence until every sentence is perfect", correct = false)
                option(id = 2050000784, text = "Memorising only grammar rules", correct = false)
            }
            challenge(id = 660000391, lessonId = 16024, type = ChallengeType.STORY, question = "What is an important role of local festivals?", orderIndex = 3, passageId = 33000006) {
                option(id = 2050000785, text = "Passing old traditions to the next generation", correct = true)
                option(id = 2050000786, text = "Replacing neighbourhood shops", correct = false)
                option(id = 2050000787, text = "Making roads quieter", correct = false)
            }
            challenge(id = 660000392, lessonId = 16024, type = ChallengeType.STORY, question = "How do some foreign residents take part?", orderIndex = 4, passageId = 33000006) {
                option(id = 2050000788, text = "They volunteer and sell food from their countries", correct = true)
                option(id = 2050000789, text = "They usually avoid attending the festival altogether", correct = false)
                option(id = 2050000790, text = "They repair roads and repaint every storefront nearby", correct = false)
            }
            challenge(id = 660000393, lessonId = 16024, type = ChallengeType.STORY, question = "Why do more people bring their own bottles?", orderIndex = 5, passageId = 33000006) {
                option(id = 2050000791, text = "To reduce waste at the festival", correct = true)
                option(id = 2050000792, text = "To carry more souvenirs", correct = false)
                option(id = 2050000793, text = "To avoid drinking water", correct = false)
            }
            challenge(id = 660001000, lessonId = 16024, type = ChallengeType.SELECT, question = "Complete: '先生に質問して ___ いいですか。' ('May I ask the teacher a question?')", orderIndex = 6, heldOut = true, grammaticalFocus = "ja.permission", ruleText = "Asking permission uses 〜てもいいですか: も. ば is conditional, and たら is a different conditional form.") {
                option(id = 2050002000, text = "も", correct = true)
                option(id = 2050002001, text = "ば", correct = false, errorTag = "WRONG_FORM")
                option(id = 2050002002, text = "たら", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 660001001, lessonId = 16024, type = ChallengeType.SELECT, question = "Complete: '日本へ ___ ことがありますか。' ('Have you ever gone to Japan?')", orderIndex = 7, heldOut = true, grammaticalFocus = "ja.experience", ruleText = "Experience uses plain past + ことがある: 行った. 行く is non-past, and 行きます is polite non-past.") {
                option(id = 2050002004, text = "行った", correct = true)
                option(id = 2050002005, text = "行く", correct = false, errorTag = "WRONG_FORM")
                option(id = 2050002006, text = "行きます", correct = false, errorTag = "WRONG_REGISTER")
            }
            passage(id = 33000005, title = "日本語の勉強", body = "日本語を勉強している留学生の中には、毎日新しい単語を覚えるよりも、好きな本や記事を読むことを大切にしている人が多いそうです。知らない言葉が出てきても、すぐに辞書を引かず、前後の文から意味を想像してみると記憶に残りやすくなります。また、覚えた表現を友達との会話で使うと、間違いを直してもらえるだけでなく、自分の言葉で伝える自信にもつながります。先生は、間違いを恐れずに話し続けることが上達への近道だと話しています。", orderIndex = 0, lessonId = 16024, audioSrc = "asset:///audio/ja/ja_n3c_passage_33000005.ogg")
            passage(id = 33000006, title = "地域の祭り", body = "地域の祭りは、古い伝統を次の世代に伝える大切な機会です。祭りの準備は数か月前から始まり、大人も子どもも一緒に飾りを作ったり、食べ物を用意したりします。最近では、外国から来た住民もボランティアとして参加し、自分の国の料理を屋台で売ることも増えました。祭りの当日は、道が人でいっぱいになりますが、ゴミを減らすためにマイボトルを持ってくる人も増えています。こうした交流を通して、住民同士のつながりが強くなっていくのです。", orderIndex = 1, lessonId = 16024, audioSrc = "asset:///audio/ja/ja_n3c_passage_33000006.ogg")
            },
            unit(id = 57, courseId = 2, title = "Unit 24: Japanese N3 Vocabulary VI", description = "Reading, rest and study habits at N3 level", orderIndex = 23) {
            lesson(id = 16025, title = "Vocabulary: 騒音 - 揃える", orderIndex = 0)
            lesson(id = 16026, title = "Vocabulary: 損 - 唯", orderIndex = 1)
            lesson(id = 16027, title = "Vocabulary: 畳む - 知恵", orderIndex = 2)
            lesson(id = 16028, title = "Vocabulary: 近頃 - 掴む", orderIndex = 3)
            lesson(id = 16029, title = "Vocabulary: 繋ぐ - 敵", orderIndex = 4)
            lesson(id = 16030, title = "Vocabulary: 適する - 銅貨", orderIndex = 5)
            lesson(id = 16031, title = "Vocabulary: 動詞 - 虎", orderIndex = 6)
            lesson(id = 16032, title = "Vocabulary: 内容 - 怠ける", orderIndex = 7)
            lesson(id = 16033, title = "Vocabulary: 涙 - 抜ける", orderIndex = 8)
            lesson(id = 16034, title = "Vocabulary: 濡らす - 軒", orderIndex = 9)
            lesson(id = 16035, title = "Vocabulary: 灰 - 裸", orderIndex = 10)
            lesson(id = 16036, title = "Vocabulary: 罰する - 腹", orderIndex = 11)
            lesson(id = 16037, title = "Vocabulary: 針 - 費用", orderIndex = 12)
            lesson(id = 16038, title = "Vocabulary: 秒 - 打つ", orderIndex = 13)
            lesson(id = 16039, title = "Vocabulary: 物質 - 変更", orderIndex = 14)
            lesson(id = 16040, title = "Vocabulary: 包装 - 頬", orderIndex = 15)
            lesson(id = 16041, title = "Vocabulary: 迷子 - 志望", orderIndex = 16)
            lesson(id = 16042, title = "Vocabulary: 擦る - 脳", orderIndex = 17)
            lesson(id = 16043, title = "Vocabulary: 碑 - 条件", orderIndex = 18)
            lesson(id = 16044, title = "Vocabulary: 常識 - 贅沢", orderIndex = 19)
            lesson(id = 16045, title = "Vocabulary: 石炭 - 笑顔", orderIndex = 20)
            lesson(id = 16046, title = "Vocabulary: 横断 - 化粧", orderIndex = 21)
            lesson(id = 16047, title = "Vocabulary: 血液 - 混乱", orderIndex = 22)
            lesson(id = 16048, title = "Vocabulary: 裁判 - 典型", orderIndex = 23)
            lesson(id = 16049, title = "Reading: 仕事と休み", orderIndex = 24)
            challenge(id = 660000394, lessonId = 16025, type = ChallengeType.INTRO, question = "noise", orderIndex = 0) {
                option(id = 2050000794, text = "騒音", romaji = "そうおん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_194.ogg")
            }
            challenge(id = 660000395, lessonId = 16025, type = ChallengeType.INTRO, question = "increase", orderIndex = 1) {
                option(id = 2050000795, text = "増加", romaji = "ぞうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_195.ogg")
            }
            challenge(id = 660000396, lessonId = 16025, type = ChallengeType.INTRO, question = "operation", orderIndex = 2) {
                option(id = 2050000796, text = "操作", romaji = "そうさ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_196.ogg")
            }
            challenge(id = 660000397, lessonId = 16025, type = ChallengeType.INTRO, question = "imagination", orderIndex = 3) {
                option(id = 2050000797, text = "想像", romaji = "そうぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_197.ogg")
            }
            challenge(id = 660000398, lessonId = 16025, type = ChallengeType.INTRO, question = "to pour", orderIndex = 4) {
                option(id = 2050000798, text = "注ぐ", romaji = "そそぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_198.ogg")
            }
            challenge(id = 660000399, lessonId = 16025, type = ChallengeType.INTRO, question = "sleeve", orderIndex = 5) {
                option(id = 2050000799, text = "袖", romaji = "そで", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_199.ogg")
            }
            challenge(id = 660000400, lessonId = 16025, type = ChallengeType.INTRO, question = "to become complete", orderIndex = 6) {
                option(id = 2050000800, text = "揃う", romaji = "そろう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_200.ogg")
            }
            challenge(id = 660000401, lessonId = 16025, type = ChallengeType.INTRO, question = "to put things in order", orderIndex = 7) {
                option(id = 2050000801, text = "揃える", romaji = "そろえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_201.ogg")
            }
            challenge(id = 660000402, lessonId = 16025, type = ChallengeType.SELECT, question = "Which word means 'noise'?", orderIndex = 8) {
                option(id = 2050000802, text = "増加", romaji = "ぞうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_195.ogg")
                option(id = 2050000803, text = "操作", romaji = "そうさ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_196.ogg")
                option(id = 2050000804, text = "騒音", romaji = "そうおん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_194.ogg")
            }
            challenge(id = 660000403, lessonId = 16025, type = ChallengeType.SELECT, question = "Which word means 'increase'?", orderIndex = 9) {
                option(id = 2050000805, text = "増加", romaji = "ぞうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_195.ogg")
                option(id = 2050000806, text = "操作", romaji = "そうさ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_196.ogg")
                option(id = 2050000807, text = "騒音", romaji = "そうおん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_194.ogg")
            }
            challenge(id = 660000404, lessonId = 16025, type = ChallengeType.SELECT, question = "Which word means 'operation'?", orderIndex = 10) {
                option(id = 2050000808, text = "増加", romaji = "ぞうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_195.ogg")
                option(id = 2050000809, text = "操作", romaji = "そうさ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_196.ogg")
                option(id = 2050000810, text = "騒音", romaji = "そうおん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_194.ogg")
            }
            challenge(id = 660000405, lessonId = 16025, type = ChallengeType.SELECT, question = "Which word means 'imagination'?", orderIndex = 11) {
                option(id = 2050000811, text = "増加", romaji = "ぞうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_195.ogg")
                option(id = 2050000812, text = "想像", romaji = "そうぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_197.ogg")
                option(id = 2050000813, text = "騒音", romaji = "そうおん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_194.ogg")
            }
            challenge(id = 660000406, lessonId = 16025, type = ChallengeType.SELECT, question = "Which word means 'to pour'?", orderIndex = 12) {
                option(id = 2050000814, text = "増加", romaji = "ぞうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_195.ogg")
                option(id = 2050000815, text = "注ぐ", romaji = "そそぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_198.ogg")
                option(id = 2050000816, text = "騒音", romaji = "そうおん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_194.ogg")
            }
            challenge(id = 660000407, lessonId = 16025, type = ChallengeType.SELECT, question = "Which word means 'sleeve'?", orderIndex = 13) {
                option(id = 2050000817, text = "増加", romaji = "ぞうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_195.ogg")
                option(id = 2050000818, text = "袖", romaji = "そで", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_199.ogg")
                option(id = 2050000819, text = "騒音", romaji = "そうおん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_194.ogg")
            }
            challenge(id = 660000408, lessonId = 16025, type = ChallengeType.SELECT, question = "Which word means 'to become complete'?", orderIndex = 14) {
                option(id = 2050000820, text = "増加", romaji = "ぞうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_195.ogg")
                option(id = 2050000821, text = "揃う", romaji = "そろう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_200.ogg")
                option(id = 2050000822, text = "騒音", romaji = "そうおん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_194.ogg")
            }
            challenge(id = 660000409, lessonId = 16025, type = ChallengeType.SELECT, question = "Which word means 'to put things in order'?", orderIndex = 15) {
                option(id = 2050000823, text = "増加", romaji = "ぞうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_195.ogg")
                option(id = 2050000824, text = "揃える", romaji = "そろえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_201.ogg")
                option(id = 2050000825, text = "騒音", romaji = "そうおん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_194.ogg")
            }
            challenge(id = 660000410, lessonId = 16026, type = ChallengeType.INTRO, question = "loss", orderIndex = 0) {
                option(id = 2050000826, text = "損", romaji = "そん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_202.ogg")
            }
            challenge(id = 660000411, lessonId = 16026, type = ChallengeType.INTRO, question = "damage", orderIndex = 1) {
                option(id = 2050000827, text = "損害", romaji = "そんがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_203.ogg")
            }
            challenge(id = 660000412, lessonId = 16026, type = ChallengeType.INTRO, question = "respect", orderIndex = 2) {
                option(id = 2050000828, text = "尊重", romaji = "そんちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_204.ogg")
            }
            challenge(id = 660000413, lessonId = 16026, type = ChallengeType.INTRO, question = "weight", orderIndex = 3) {
                option(id = 2050000829, text = "体重", romaji = "たいじゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_205.ogg")
            }
            challenge(id = 660000414, lessonId = 16026, type = ChallengeType.INTRO, question = "target", orderIndex = 4) {
                option(id = 2050000830, text = "対象", romaji = "たいしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_206.ogg")
            }
            challenge(id = 660000415, lessonId = 16026, type = ChallengeType.INTRO, question = "continent", orderIndex = 5) {
                option(id = 2050000831, text = "大陸", romaji = "たいりく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_207.ogg")
            }
            challenge(id = 660000416, lessonId = 16026, type = ChallengeType.INTRO, question = "treasure", orderIndex = 6) {
                option(id = 2050000832, text = "宝", romaji = "たから", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_208.ogg")
            }
            challenge(id = 660000417, lessonId = 16026, type = ChallengeType.INTRO, question = "mere", orderIndex = 7) {
                option(id = 2050000833, text = "唯", romaji = "ただ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_209.ogg")
            }
            challenge(id = 660000418, lessonId = 16026, type = ChallengeType.SELECT, question = "Which word means 'loss'?", orderIndex = 8) {
                option(id = 2050000834, text = "尊重", romaji = "そんちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_204.ogg")
                option(id = 2050000835, text = "損", romaji = "そん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_202.ogg")
                option(id = 2050000836, text = "損害", romaji = "そんがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_203.ogg")
            }
            challenge(id = 660000419, lessonId = 16026, type = ChallengeType.SELECT, question = "Which word means 'damage'?", orderIndex = 9) {
                option(id = 2050000837, text = "尊重", romaji = "そんちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_204.ogg")
                option(id = 2050000838, text = "損", romaji = "そん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_202.ogg")
                option(id = 2050000839, text = "損害", romaji = "そんがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_203.ogg")
            }
            challenge(id = 660000420, lessonId = 16026, type = ChallengeType.SELECT, question = "Which word means 'respect'?", orderIndex = 10) {
                option(id = 2050000840, text = "尊重", romaji = "そんちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_204.ogg")
                option(id = 2050000841, text = "損", romaji = "そん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_202.ogg")
                option(id = 2050000842, text = "損害", romaji = "そんがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_203.ogg")
            }
            challenge(id = 660000421, lessonId = 16026, type = ChallengeType.SELECT, question = "Which word means 'weight'?", orderIndex = 11) {
                option(id = 2050000843, text = "体重", romaji = "たいじゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_205.ogg")
                option(id = 2050000844, text = "損", romaji = "そん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_202.ogg")
                option(id = 2050000845, text = "損害", romaji = "そんがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_203.ogg")
            }
            challenge(id = 660000422, lessonId = 16026, type = ChallengeType.SELECT, question = "Which word means 'target'?", orderIndex = 12) {
                option(id = 2050000846, text = "対象", romaji = "たいしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_206.ogg")
                option(id = 2050000847, text = "損", romaji = "そん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_202.ogg")
                option(id = 2050000848, text = "損害", romaji = "そんがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_203.ogg")
            }
            challenge(id = 660000423, lessonId = 16026, type = ChallengeType.SELECT, question = "Which word means 'continent'?", orderIndex = 13) {
                option(id = 2050000849, text = "大陸", romaji = "たいりく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_207.ogg")
                option(id = 2050000850, text = "損", romaji = "そん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_202.ogg")
                option(id = 2050000851, text = "損害", romaji = "そんがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_203.ogg")
            }
            challenge(id = 660000424, lessonId = 16026, type = ChallengeType.SELECT, question = "Which word means 'treasure'?", orderIndex = 14) {
                option(id = 2050000852, text = "宝", romaji = "たから", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_208.ogg")
                option(id = 2050000853, text = "損", romaji = "そん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_202.ogg")
                option(id = 2050000854, text = "損害", romaji = "そんがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_203.ogg")
            }
            challenge(id = 660000425, lessonId = 16026, type = ChallengeType.SELECT, question = "Which word means 'mere'?", orderIndex = 15) {
                option(id = 2050000855, text = "唯", romaji = "ただ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_209.ogg")
                option(id = 2050000856, text = "損", romaji = "そん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_202.ogg")
                option(id = 2050000857, text = "損害", romaji = "そんがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_203.ogg")
            }
            challenge(id = 660000426, lessonId = 16027, type = ChallengeType.INTRO, question = "to fold", orderIndex = 0) {
                option(id = 2050000858, text = "畳む", romaji = "たたむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_210.ogg")
            }
            challenge(id = 660000427, lessonId = 16027, type = ChallengeType.INTRO, question = "bunch", orderIndex = 1) {
                option(id = 2050000859, text = "束", romaji = "たば", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_211.ogg")
            }
            challenge(id = 660000428, lessonId = 16027, type = ChallengeType.INTRO, question = "to accumulate", orderIndex = 2) {
                option(id = 2050000860, text = "溜める", romaji = "ためる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_212.ogg")
            }
            challenge(id = 660000429, lessonId = 16027, type = ChallengeType.INTRO, question = "organization", orderIndex = 3) {
                option(id = 2050000861, text = "団体", romaji = "だんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_213.ogg")
            }
            challenge(id = 660000430, lessonId = 16027, type = ChallengeType.INTRO, question = "charge", orderIndex = 4) {
                option(id = 2050000862, text = "担当", romaji = "たんとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_214.ogg")
            }
            challenge(id = 660000431, lessonId = 16027, type = ChallengeType.INTRO, question = "simply", orderIndex = 5) {
                option(id = 2050000863, text = "単に", romaji = "たんに", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_215.ogg")
            }
            challenge(id = 660000432, lessonId = 16027, type = ChallengeType.INTRO, question = "position", orderIndex = 6) {
                option(id = 2050000864, text = "地位", romaji = "ちい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_216.ogg")
            }
            challenge(id = 660000433, lessonId = 16027, type = ChallengeType.INTRO, question = "wisdom", orderIndex = 7) {
                option(id = 2050000865, text = "知恵", romaji = "ちえ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_217.ogg")
            }
            challenge(id = 660000434, lessonId = 16027, type = ChallengeType.SELECT, question = "Which word means 'to fold'?", orderIndex = 8) {
                option(id = 2050000866, text = "束", romaji = "たば", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_211.ogg")
                option(id = 2050000867, text = "溜める", romaji = "ためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_212.ogg")
                option(id = 2050000868, text = "畳む", romaji = "たたむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_210.ogg")
            }
            challenge(id = 660000435, lessonId = 16027, type = ChallengeType.SELECT, question = "Which word means 'bunch'?", orderIndex = 9) {
                option(id = 2050000869, text = "束", romaji = "たば", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_211.ogg")
                option(id = 2050000870, text = "溜める", romaji = "ためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_212.ogg")
                option(id = 2050000871, text = "畳む", romaji = "たたむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_210.ogg")
            }
            challenge(id = 660000436, lessonId = 16027, type = ChallengeType.SELECT, question = "Which word means 'to accumulate'?", orderIndex = 10) {
                option(id = 2050000872, text = "束", romaji = "たば", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_211.ogg")
                option(id = 2050000873, text = "溜める", romaji = "ためる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_212.ogg")
                option(id = 2050000874, text = "畳む", romaji = "たたむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_210.ogg")
            }
            challenge(id = 660000437, lessonId = 16027, type = ChallengeType.SELECT, question = "Which word means 'organization'?", orderIndex = 11) {
                option(id = 2050000875, text = "団体", romaji = "だんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_213.ogg")
                option(id = 2050000876, text = "束", romaji = "たば", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_211.ogg")
                option(id = 2050000877, text = "畳む", romaji = "たたむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_210.ogg")
            }
            challenge(id = 660000438, lessonId = 16027, type = ChallengeType.SELECT, question = "Which word means 'charge'?", orderIndex = 12) {
                option(id = 2050000878, text = "担当", romaji = "たんとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_214.ogg")
                option(id = 2050000879, text = "束", romaji = "たば", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_211.ogg")
                option(id = 2050000880, text = "畳む", romaji = "たたむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_210.ogg")
            }
            challenge(id = 660000439, lessonId = 16027, type = ChallengeType.SELECT, question = "Which word means 'simply'?", orderIndex = 13) {
                option(id = 2050000881, text = "単に", romaji = "たんに", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_215.ogg")
                option(id = 2050000882, text = "束", romaji = "たば", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_211.ogg")
                option(id = 2050000883, text = "畳む", romaji = "たたむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_210.ogg")
            }
            challenge(id = 660000440, lessonId = 16027, type = ChallengeType.SELECT, question = "Which word means 'position'?", orderIndex = 14) {
                option(id = 2050000884, text = "地位", romaji = "ちい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_216.ogg")
                option(id = 2050000885, text = "束", romaji = "たば", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_211.ogg")
                option(id = 2050000886, text = "畳む", romaji = "たたむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_210.ogg")
            }
            challenge(id = 660000441, lessonId = 16027, type = ChallengeType.SELECT, question = "Which word means 'wisdom'?", orderIndex = 15) {
                option(id = 2050000887, text = "束", romaji = "たば", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_211.ogg")
                option(id = 2050000888, text = "畳む", romaji = "たたむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_210.ogg")
                option(id = 2050000889, text = "知恵", romaji = "ちえ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_217.ogg")
            }
            challenge(id = 660000442, lessonId = 16028, type = ChallengeType.INTRO, question = "lately", orderIndex = 0) {
                option(id = 2050000890, text = "近頃", romaji = "ちかごろ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_218.ogg")
            }
            challenge(id = 660000443, lessonId = 16028, type = ChallengeType.INTRO, question = "district", orderIndex = 1) {
                option(id = 2050000891, text = "地区", romaji = "ちく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_219.ogg")
            }
            challenge(id = 660000444, lessonId = 16028, type = ChallengeType.INTRO, question = "annotation", orderIndex = 2) {
                option(id = 2050000892, text = "注", romaji = "ちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_220.ogg")
            }
            challenge(id = 660000445, lessonId = 16028, type = ChallengeType.INTRO, question = "central", orderIndex = 3) {
                option(id = 2050000893, text = "中央", romaji = "ちゅうおう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_221.ogg")
            }
            challenge(id = 660000446, lessonId = 16028, type = ChallengeType.INTRO, question = "parking", orderIndex = 4) {
                option(id = 2050000894, text = "駐車", romaji = "ちゅうしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_222.ogg")
            }
            challenge(id = 660000447, lessonId = 16028, type = ChallengeType.INTRO, question = "interpretation", orderIndex = 5) {
                option(id = 2050000895, text = "通訳", romaji = "つうやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_223.ogg")
            }
            challenge(id = 660000448, lessonId = 16028, type = ChallengeType.INTRO, question = "to be arrested", orderIndex = 6) {
                option(id = 2050000896, text = "捕まる", romaji = "つかまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_224.ogg")
            }
            challenge(id = 660000449, lessonId = 16028, type = ChallengeType.INTRO, question = "to seize", orderIndex = 7) {
                option(id = 2050000897, text = "掴む", romaji = "つかむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_225.ogg")
            }
            challenge(id = 660000450, lessonId = 16028, type = ChallengeType.SELECT, question = "Which word means 'lately'?", orderIndex = 8) {
                option(id = 2050000898, text = "地区", romaji = "ちく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_219.ogg")
                option(id = 2050000899, text = "注", romaji = "ちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_220.ogg")
                option(id = 2050000900, text = "近頃", romaji = "ちかごろ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_218.ogg")
            }
            challenge(id = 660000451, lessonId = 16028, type = ChallengeType.SELECT, question = "Which word means 'district'?", orderIndex = 9) {
                option(id = 2050000901, text = "地区", romaji = "ちく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_219.ogg")
                option(id = 2050000902, text = "注", romaji = "ちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_220.ogg")
                option(id = 2050000903, text = "近頃", romaji = "ちかごろ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_218.ogg")
            }
            challenge(id = 660000452, lessonId = 16028, type = ChallengeType.SELECT, question = "Which word means 'annotation'?", orderIndex = 10) {
                option(id = 2050000904, text = "地区", romaji = "ちく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_219.ogg")
                option(id = 2050000905, text = "注", romaji = "ちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_220.ogg")
                option(id = 2050000906, text = "近頃", romaji = "ちかごろ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_218.ogg")
            }
            challenge(id = 660000453, lessonId = 16028, type = ChallengeType.SELECT, question = "Which word means 'central'?", orderIndex = 11) {
                option(id = 2050000907, text = "中央", romaji = "ちゅうおう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_221.ogg")
                option(id = 2050000908, text = "地区", romaji = "ちく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_219.ogg")
                option(id = 2050000909, text = "近頃", romaji = "ちかごろ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_218.ogg")
            }
            challenge(id = 660000454, lessonId = 16028, type = ChallengeType.SELECT, question = "Which word means 'parking'?", orderIndex = 12) {
                option(id = 2050000910, text = "地区", romaji = "ちく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_219.ogg")
                option(id = 2050000911, text = "近頃", romaji = "ちかごろ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_218.ogg")
                option(id = 2050000912, text = "駐車", romaji = "ちゅうしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_222.ogg")
            }
            challenge(id = 660000455, lessonId = 16028, type = ChallengeType.SELECT, question = "Which word means 'interpretation'?", orderIndex = 13) {
                option(id = 2050000913, text = "地区", romaji = "ちく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_219.ogg")
                option(id = 2050000914, text = "近頃", romaji = "ちかごろ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_218.ogg")
                option(id = 2050000915, text = "通訳", romaji = "つうやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_223.ogg")
            }
            challenge(id = 660000456, lessonId = 16028, type = ChallengeType.SELECT, question = "Which word means 'to be arrested'?", orderIndex = 14) {
                option(id = 2050000916, text = "地区", romaji = "ちく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_219.ogg")
                option(id = 2050000917, text = "捕まる", romaji = "つかまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_224.ogg")
                option(id = 2050000918, text = "近頃", romaji = "ちかごろ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_218.ogg")
            }
            challenge(id = 660000457, lessonId = 16028, type = ChallengeType.SELECT, question = "Which word means 'to seize'?", orderIndex = 15) {
                option(id = 2050000919, text = "地区", romaji = "ちく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_219.ogg")
                option(id = 2050000920, text = "掴む", romaji = "つかむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_225.ogg")
                option(id = 2050000921, text = "近頃", romaji = "ちかごろ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_218.ogg")
            }
            challenge(id = 660000458, lessonId = 16029, type = ChallengeType.INTRO, question = "to tie", orderIndex = 0) {
                option(id = 2050000922, text = "繋ぐ", romaji = "つなぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_226.ogg")
            }
            challenge(id = 660000459, lessonId = 16029, type = ChallengeType.INTRO, question = "to connect", orderIndex = 1) {
                option(id = 2050000923, text = "繋げる", romaji = "つなげる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_227.ogg")
            }
            challenge(id = 660000460, lessonId = 16029, type = ChallengeType.INTRO, question = "wings", orderIndex = 2) {
                option(id = 2050000924, text = "翼", romaji = "つばさ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_228.ogg")
            }
            challenge(id = 660000461, lessonId = 16029, type = ChallengeType.INTRO, question = "crime", orderIndex = 3) {
                option(id = 2050000925, text = "罪", romaji = "つみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_229.ogg")
            }
            challenge(id = 660000462, lessonId = 16029, type = ChallengeType.INTRO, question = "to pile up", orderIndex = 4) {
                option(id = 2050000926, text = "積む", romaji = "つむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_230.ogg")
            }
            challenge(id = 660000463, lessonId = 16029, type = ChallengeType.INTRO, question = "to pack", orderIndex = 5) {
                option(id = 2050000927, text = "詰める", romaji = "つめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_231.ogg")
            }
            challenge(id = 660000464, lessonId = 16029, type = ChallengeType.INTRO, question = "degree", orderIndex = 6) {
                option(id = 2050000928, text = "程度", romaji = "ていど", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_232.ogg")
            }
            challenge(id = 660000465, lessonId = 16029, type = ChallengeType.INTRO, question = "enemy", orderIndex = 7) {
                option(id = 2050000929, text = "敵", romaji = "てき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_233.ogg")
            }
            challenge(id = 660000466, lessonId = 16029, type = ChallengeType.SELECT, question = "Which word means 'to tie'?", orderIndex = 8) {
                option(id = 2050000930, text = "繋ぐ", romaji = "つなぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_226.ogg")
                option(id = 2050000931, text = "繋げる", romaji = "つなげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_227.ogg")
                option(id = 2050000932, text = "翼", romaji = "つばさ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_228.ogg")
            }
            challenge(id = 660000467, lessonId = 16029, type = ChallengeType.SELECT, question = "Which word means 'to connect'?", orderIndex = 9) {
                option(id = 2050000933, text = "繋ぐ", romaji = "つなぐ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_226.ogg")
                option(id = 2050000934, text = "繋げる", romaji = "つなげる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_227.ogg")
                option(id = 2050000935, text = "翼", romaji = "つばさ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_228.ogg")
            }
            challenge(id = 660000468, lessonId = 16029, type = ChallengeType.SELECT, question = "Which word means 'wings'?", orderIndex = 10) {
                option(id = 2050000936, text = "繋ぐ", romaji = "つなぐ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_226.ogg")
                option(id = 2050000937, text = "繋げる", romaji = "つなげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_227.ogg")
                option(id = 2050000938, text = "翼", romaji = "つばさ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_228.ogg")
            }
            challenge(id = 660000469, lessonId = 16029, type = ChallengeType.SELECT, question = "Which word means 'crime'?", orderIndex = 11) {
                option(id = 2050000939, text = "繋ぐ", romaji = "つなぐ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_226.ogg")
                option(id = 2050000940, text = "繋げる", romaji = "つなげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_227.ogg")
                option(id = 2050000941, text = "罪", romaji = "つみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_229.ogg")
            }
            challenge(id = 660000470, lessonId = 16029, type = ChallengeType.SELECT, question = "Which word means 'to pile up'?", orderIndex = 12) {
                option(id = 2050000942, text = "積む", romaji = "つむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_230.ogg")
                option(id = 2050000943, text = "繋ぐ", romaji = "つなぐ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_226.ogg")
                option(id = 2050000944, text = "繋げる", romaji = "つなげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_227.ogg")
            }
            challenge(id = 660000471, lessonId = 16029, type = ChallengeType.SELECT, question = "Which word means 'to pack'?", orderIndex = 13) {
                option(id = 2050000945, text = "繋ぐ", romaji = "つなぐ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_226.ogg")
                option(id = 2050000946, text = "繋げる", romaji = "つなげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_227.ogg")
                option(id = 2050000947, text = "詰める", romaji = "つめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_231.ogg")
            }
            challenge(id = 660000472, lessonId = 16029, type = ChallengeType.SELECT, question = "Which word means 'degree'?", orderIndex = 14) {
                option(id = 2050000948, text = "程度", romaji = "ていど", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_232.ogg")
                option(id = 2050000949, text = "繋ぐ", romaji = "つなぐ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_226.ogg")
                option(id = 2050000950, text = "繋げる", romaji = "つなげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_227.ogg")
            }
            challenge(id = 660000473, lessonId = 16029, type = ChallengeType.SELECT, question = "Which word means 'enemy'?", orderIndex = 15) {
                option(id = 2050000951, text = "敵", romaji = "てき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_233.ogg")
                option(id = 2050000952, text = "繋ぐ", romaji = "つなぐ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_226.ogg")
                option(id = 2050000953, text = "繋げる", romaji = "つなげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_227.ogg")
            }
            challenge(id = 660000474, lessonId = 16030, type = ChallengeType.INTRO, question = "to fit", orderIndex = 0) {
                option(id = 2050000954, text = "適する", romaji = "てきする", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_234.ogg")
            }
            challenge(id = 660000475, lessonId = 16030, type = ChallengeType.INTRO, question = "applying", orderIndex = 1) {
                option(id = 2050000955, text = "適用", romaji = "てきよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_235.ogg")
            }
            challenge(id = 660000476, lessonId = 16030, type = ChallengeType.INTRO, question = "philosophy", orderIndex = 2) {
                option(id = 2050000956, text = "哲学", romaji = "てつがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_236.ogg")
            }
            challenge(id = 660000477, lessonId = 16030, type = ChallengeType.INTRO, question = "railway", orderIndex = 3) {
                option(id = 2050000957, text = "鉄道", romaji = "てつどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_237.ogg")
            }
            challenge(id = 660000478, lessonId = 16030, type = ChallengeType.INTRO, question = "staying up all night", orderIndex = 4) {
                option(id = 2050000958, text = "徹夜", romaji = "てつや", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_238.ogg")
            }
            challenge(id = 660000479, lessonId = 16030, type = ChallengeType.INTRO, question = "weather", orderIndex = 5) {
                option(id = 2050000959, text = "天候", romaji = "てんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_239.ogg")
            }
            challenge(id = 660000480, lessonId = 16030, type = ChallengeType.INTRO, question = "examination paper", orderIndex = 6) {
                option(id = 2050000960, text = "答案", romaji = "とうあん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_240.ogg")
            }
            challenge(id = 660000481, lessonId = 16030, type = ChallengeType.INTRO, question = "copper coin", orderIndex = 7) {
                option(id = 2050000961, text = "銅貨", romaji = "どうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_241.ogg")
            }
            challenge(id = 660000482, lessonId = 16030, type = ChallengeType.SELECT, question = "Which word means 'to fit'?", orderIndex = 8) {
                option(id = 2050000962, text = "哲学", romaji = "てつがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_236.ogg")
                option(id = 2050000963, text = "適する", romaji = "てきする", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_234.ogg")
                option(id = 2050000964, text = "適用", romaji = "てきよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_235.ogg")
            }
            challenge(id = 660000483, lessonId = 16030, type = ChallengeType.SELECT, question = "Which word means 'applying'?", orderIndex = 9) {
                option(id = 2050000965, text = "哲学", romaji = "てつがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_236.ogg")
                option(id = 2050000966, text = "適する", romaji = "てきする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_234.ogg")
                option(id = 2050000967, text = "適用", romaji = "てきよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_235.ogg")
            }
            challenge(id = 660000484, lessonId = 16030, type = ChallengeType.SELECT, question = "Which word means 'philosophy'?", orderIndex = 10) {
                option(id = 2050000968, text = "哲学", romaji = "てつがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_236.ogg")
                option(id = 2050000969, text = "適する", romaji = "てきする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_234.ogg")
                option(id = 2050000970, text = "適用", romaji = "てきよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_235.ogg")
            }
            challenge(id = 660000485, lessonId = 16030, type = ChallengeType.SELECT, question = "Which word means 'railway'?", orderIndex = 11) {
                option(id = 2050000971, text = "適する", romaji = "てきする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_234.ogg")
                option(id = 2050000972, text = "適用", romaji = "てきよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_235.ogg")
                option(id = 2050000973, text = "鉄道", romaji = "てつどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_237.ogg")
            }
            challenge(id = 660000486, lessonId = 16030, type = ChallengeType.SELECT, question = "Which word means 'staying up all night'?", orderIndex = 12) {
                option(id = 2050000974, text = "徹夜", romaji = "てつや", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_238.ogg")
                option(id = 2050000975, text = "適する", romaji = "てきする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_234.ogg")
                option(id = 2050000976, text = "適用", romaji = "てきよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_235.ogg")
            }
            challenge(id = 660000487, lessonId = 16030, type = ChallengeType.SELECT, question = "Which word means 'weather'?", orderIndex = 13) {
                option(id = 2050000977, text = "天候", romaji = "てんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_239.ogg")
                option(id = 2050000978, text = "適する", romaji = "てきする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_234.ogg")
                option(id = 2050000979, text = "適用", romaji = "てきよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_235.ogg")
            }
            challenge(id = 660000488, lessonId = 16030, type = ChallengeType.SELECT, question = "Which word means 'examination paper'?", orderIndex = 14) {
                option(id = 2050000980, text = "答案", romaji = "とうあん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_240.ogg")
                option(id = 2050000981, text = "適する", romaji = "てきする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_234.ogg")
                option(id = 2050000982, text = "適用", romaji = "てきよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_235.ogg")
            }
            challenge(id = 660000489, lessonId = 16030, type = ChallengeType.SELECT, question = "Which word means 'copper coin'?", orderIndex = 15) {
                option(id = 2050000983, text = "適する", romaji = "てきする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_234.ogg")
                option(id = 2050000984, text = "適用", romaji = "てきよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_235.ogg")
                option(id = 2050000985, text = "銅貨", romaji = "どうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_241.ogg")
            }
            challenge(id = 660000490, lessonId = 16031, type = ChallengeType.INTRO, question = "verb", orderIndex = 0) {
                option(id = 2050000986, text = "動詞", romaji = "どうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_242.ogg")
            }
            challenge(id = 660000491, lessonId = 16031, type = ChallengeType.INTRO, question = "morals", orderIndex = 1) {
                option(id = 2050000987, text = "道徳", romaji = "どうとく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_243.ogg")
            }
            challenge(id = 660000492, lessonId = 16031, type = ChallengeType.INTRO, question = "Orient", orderIndex = 2) {
                option(id = 2050000988, text = "東洋", romaji = "とうよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_244.ogg")
            }
            challenge(id = 660000493, lessonId = 16031, type = ChallengeType.INTRO, question = "single", orderIndex = 3) {
                option(id = 2050000989, text = "独身", romaji = "どくしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_245.ogg")
            }
            challenge(id = 660000494, lessonId = 16031, type = ChallengeType.INTRO, question = "independence", orderIndex = 4) {
                option(id = 2050000990, text = "独立", romaji = "どくりつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_246.ogg")
            }
            challenge(id = 660000495, lessonId = 16031, type = ChallengeType.INTRO, question = "mountain-climbing", orderIndex = 5) {
                option(id = 2050000991, text = "登山", romaji = "とざん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_247.ogg")
            }
            challenge(id = 660000496, lessonId = 16031, type = ChallengeType.INTRO, question = "just", orderIndex = 6) {
                option(id = 2050000992, text = "途端", romaji = "とたん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_248.ogg")
            }
            challenge(id = 660000497, lessonId = 16031, type = ChallengeType.INTRO, question = "tiger", orderIndex = 7) {
                option(id = 2050000993, text = "虎", romaji = "とら", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_249.ogg")
            }
            challenge(id = 660000498, lessonId = 16031, type = ChallengeType.SELECT, question = "Which word means 'verb'?", orderIndex = 8) {
                option(id = 2050000994, text = "動詞", romaji = "どうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_242.ogg")
                option(id = 2050000995, text = "東洋", romaji = "とうよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_244.ogg")
                option(id = 2050000996, text = "道徳", romaji = "どうとく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_243.ogg")
            }
            challenge(id = 660000499, lessonId = 16031, type = ChallengeType.SELECT, question = "Which word means 'morals'?", orderIndex = 9) {
                option(id = 2050000997, text = "動詞", romaji = "どうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_242.ogg")
                option(id = 2050000998, text = "東洋", romaji = "とうよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_244.ogg")
                option(id = 2050000999, text = "道徳", romaji = "どうとく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_243.ogg")
            }
            challenge(id = 660000500, lessonId = 16031, type = ChallengeType.SELECT, question = "Which word means 'Orient'?", orderIndex = 10) {
                option(id = 2050001000, text = "動詞", romaji = "どうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_242.ogg")
                option(id = 2050001001, text = "東洋", romaji = "とうよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_244.ogg")
                option(id = 2050001002, text = "道徳", romaji = "どうとく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_243.ogg")
            }
            challenge(id = 660000501, lessonId = 16031, type = ChallengeType.SELECT, question = "Which word means 'single'?", orderIndex = 11) {
                option(id = 2050001003, text = "動詞", romaji = "どうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_242.ogg")
                option(id = 2050001004, text = "独身", romaji = "どくしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_245.ogg")
                option(id = 2050001005, text = "道徳", romaji = "どうとく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_243.ogg")
            }
            challenge(id = 660000502, lessonId = 16031, type = ChallengeType.SELECT, question = "Which word means 'independence'?", orderIndex = 12) {
                option(id = 2050001006, text = "動詞", romaji = "どうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_242.ogg")
                option(id = 2050001007, text = "独立", romaji = "どくりつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_246.ogg")
                option(id = 2050001008, text = "道徳", romaji = "どうとく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_243.ogg")
            }
            challenge(id = 660000503, lessonId = 16031, type = ChallengeType.SELECT, question = "Which word means 'mountain-climbing'?", orderIndex = 13) {
                option(id = 2050001009, text = "動詞", romaji = "どうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_242.ogg")
                option(id = 2050001010, text = "登山", romaji = "とざん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_247.ogg")
                option(id = 2050001011, text = "道徳", romaji = "どうとく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_243.ogg")
            }
            challenge(id = 660000504, lessonId = 16031, type = ChallengeType.SELECT, question = "Which word means 'just'?", orderIndex = 14) {
                option(id = 2050001012, text = "動詞", romaji = "どうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_242.ogg")
                option(id = 2050001013, text = "途端", romaji = "とたん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_248.ogg")
                option(id = 2050001014, text = "道徳", romaji = "どうとく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_243.ogg")
            }
            challenge(id = 660000505, lessonId = 16031, type = ChallengeType.SELECT, question = "Which word means 'tiger'?", orderIndex = 15) {
                option(id = 2050001015, text = "動詞", romaji = "どうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_242.ogg")
                option(id = 2050001016, text = "虎", romaji = "とら", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_249.ogg")
                option(id = 2050001017, text = "道徳", romaji = "どうとく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_243.ogg")
            }
            challenge(id = 660000506, lessonId = 16032, type = ChallengeType.INTRO, question = "subject", orderIndex = 0) {
                option(id = 2050001018, text = "内容", romaji = "ないよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_250.ogg")
            }
            challenge(id = 660000507, lessonId = 16032, type = ChallengeType.INTRO, question = "to drain", orderIndex = 1) {
                option(id = 2050001019, text = "流す", romaji = "ながす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_251.ogg")
            }
            challenge(id = 660000508, lessonId = 16032, type = ChallengeType.INTRO, question = "to view", orderIndex = 2) {
                option(id = 2050001020, text = "眺める", romaji = "ながめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_252.ogg")
            }
            challenge(id = 660000509, lessonId = 16032, type = ChallengeType.INTRO, question = "to flow", orderIndex = 3) {
                option(id = 2050001021, text = "流れる", romaji = "ながれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_253.ogg")
            }
            challenge(id = 660000510, lessonId = 16032, type = ChallengeType.INTRO, question = "to strike", orderIndex = 4) {
                option(id = 2050001022, text = "殴る", romaji = "なぐる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_254.ogg")
            }
            challenge(id = 660000511, lessonId = 16032, type = ChallengeType.INTRO, question = "riddle", orderIndex = 5) {
                option(id = 2050001023, text = "謎", romaji = "なぞ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_255.ogg")
            }
            challenge(id = 660000512, lessonId = 16032, type = ChallengeType.INTRO, question = "consent", orderIndex = 6) {
                option(id = 2050001024, text = "納得", romaji = "なっとく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_256.ogg")
            }
            challenge(id = 660000513, lessonId = 16032, type = ChallengeType.INTRO, question = "to be idle", orderIndex = 7) {
                option(id = 2050001025, text = "怠ける", romaji = "なまける", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_257.ogg")
            }
            challenge(id = 660000514, lessonId = 16032, type = ChallengeType.SELECT, question = "Which word means 'subject'?", orderIndex = 8) {
                option(id = 2050001026, text = "内容", romaji = "ないよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_250.ogg")
                option(id = 2050001027, text = "流す", romaji = "ながす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_251.ogg")
                option(id = 2050001028, text = "眺める", romaji = "ながめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_252.ogg")
            }
            challenge(id = 660000515, lessonId = 16032, type = ChallengeType.SELECT, question = "Which word means 'to drain'?", orderIndex = 9) {
                option(id = 2050001029, text = "内容", romaji = "ないよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_250.ogg")
                option(id = 2050001030, text = "流す", romaji = "ながす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_251.ogg")
                option(id = 2050001031, text = "眺める", romaji = "ながめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_252.ogg")
            }
            challenge(id = 660000516, lessonId = 16032, type = ChallengeType.SELECT, question = "Which word means 'to view'?", orderIndex = 10) {
                option(id = 2050001032, text = "内容", romaji = "ないよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_250.ogg")
                option(id = 2050001033, text = "流す", romaji = "ながす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_251.ogg")
                option(id = 2050001034, text = "眺める", romaji = "ながめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_252.ogg")
            }
            challenge(id = 660000517, lessonId = 16032, type = ChallengeType.SELECT, question = "Which word means 'to flow'?", orderIndex = 11) {
                option(id = 2050001035, text = "内容", romaji = "ないよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_250.ogg")
                option(id = 2050001036, text = "流す", romaji = "ながす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_251.ogg")
                option(id = 2050001037, text = "流れる", romaji = "ながれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_253.ogg")
            }
            challenge(id = 660000518, lessonId = 16032, type = ChallengeType.SELECT, question = "Which word means 'to strike'?", orderIndex = 12) {
                option(id = 2050001038, text = "内容", romaji = "ないよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_250.ogg")
                option(id = 2050001039, text = "殴る", romaji = "なぐる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_254.ogg")
                option(id = 2050001040, text = "流す", romaji = "ながす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_251.ogg")
            }
            challenge(id = 660000519, lessonId = 16032, type = ChallengeType.SELECT, question = "Which word means 'riddle'?", orderIndex = 13) {
                option(id = 2050001041, text = "内容", romaji = "ないよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_250.ogg")
                option(id = 2050001042, text = "流す", romaji = "ながす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_251.ogg")
                option(id = 2050001043, text = "謎", romaji = "なぞ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_255.ogg")
            }
            challenge(id = 660000520, lessonId = 16032, type = ChallengeType.SELECT, question = "Which word means 'consent'?", orderIndex = 14) {
                option(id = 2050001044, text = "内容", romaji = "ないよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_250.ogg")
                option(id = 2050001045, text = "流す", romaji = "ながす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_251.ogg")
                option(id = 2050001046, text = "納得", romaji = "なっとく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_256.ogg")
            }
            challenge(id = 660000521, lessonId = 16032, type = ChallengeType.SELECT, question = "Which word means 'to be idle'?", orderIndex = 15) {
                option(id = 2050001047, text = "内容", romaji = "ないよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_250.ogg")
                option(id = 2050001048, text = "怠ける", romaji = "なまける", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_257.ogg")
                option(id = 2050001049, text = "流す", romaji = "ながす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_251.ogg")
            }
            challenge(id = 660000522, lessonId = 16033, type = ChallengeType.INTRO, question = "tear", orderIndex = 0) {
                option(id = 2050001050, text = "涙", romaji = "なみだ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_258.ogg")
            }
            challenge(id = 660000523, lessonId = 16033, type = ChallengeType.INTRO, question = "to agonize", orderIndex = 1) {
                option(id = 2050001051, text = "悩む", romaji = "なやむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_259.ogg")
            }
            challenge(id = 660000524, lessonId = 16033, type = ChallengeType.INTRO, question = "to ring", orderIndex = 2) {
                option(id = 2050001052, text = "鳴らす", romaji = "ならす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_260.ogg")
            }
            challenge(id = 660000525, lessonId = 16033, type = ChallengeType.INTRO, question = "rope", orderIndex = 3) {
                option(id = 2050001053, text = "縄", romaji = "なわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_261.ogg")
            }
            challenge(id = 660000526, lessonId = 16033, type = ChallengeType.INTRO, question = "ordinary", orderIndex = 4) {
                option(id = 2050001054, text = "日常", romaji = "にちじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_262.ogg")
            }
            challenge(id = 660000527, lessonId = 16033, type = ChallengeType.INTRO, question = "sunlight", orderIndex = 5) {
                option(id = 2050001055, text = "日光", romaji = "にっこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_263.ogg")
            }
            challenge(id = 660000528, lessonId = 16033, type = ChallengeType.INTRO, question = "to extract", orderIndex = 6) {
                option(id = 2050001056, text = "抜く", romaji = "ぬく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_264.ogg")
            }
            challenge(id = 660000529, lessonId = 16033, type = ChallengeType.INTRO, question = "to come out", orderIndex = 7) {
                option(id = 2050001057, text = "抜ける", romaji = "ぬける", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_265.ogg")
            }
            challenge(id = 660000530, lessonId = 16033, type = ChallengeType.SELECT, question = "Which word means 'tear'?", orderIndex = 8) {
                option(id = 2050001058, text = "悩む", romaji = "なやむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_259.ogg")
                option(id = 2050001059, text = "涙", romaji = "なみだ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_258.ogg")
                option(id = 2050001060, text = "鳴らす", romaji = "ならす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_260.ogg")
            }
            challenge(id = 660000531, lessonId = 16033, type = ChallengeType.SELECT, question = "Which word means 'to agonize'?", orderIndex = 9) {
                option(id = 2050001061, text = "悩む", romaji = "なやむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_259.ogg")
                option(id = 2050001062, text = "涙", romaji = "なみだ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_258.ogg")
                option(id = 2050001063, text = "鳴らす", romaji = "ならす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_260.ogg")
            }
            challenge(id = 660000532, lessonId = 16033, type = ChallengeType.SELECT, question = "Which word means 'to ring'?", orderIndex = 10) {
                option(id = 2050001064, text = "悩む", romaji = "なやむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_259.ogg")
                option(id = 2050001065, text = "涙", romaji = "なみだ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_258.ogg")
                option(id = 2050001066, text = "鳴らす", romaji = "ならす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_260.ogg")
            }
            challenge(id = 660000533, lessonId = 16033, type = ChallengeType.SELECT, question = "Which word means 'rope'?", orderIndex = 11) {
                option(id = 2050001067, text = "悩む", romaji = "なやむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_259.ogg")
                option(id = 2050001068, text = "涙", romaji = "なみだ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_258.ogg")
                option(id = 2050001069, text = "縄", romaji = "なわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_261.ogg")
            }
            challenge(id = 660000534, lessonId = 16033, type = ChallengeType.SELECT, question = "Which word means 'ordinary'?", orderIndex = 12) {
                option(id = 2050001070, text = "悩む", romaji = "なやむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_259.ogg")
                option(id = 2050001071, text = "日常", romaji = "にちじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_262.ogg")
                option(id = 2050001072, text = "涙", romaji = "なみだ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_258.ogg")
            }
            challenge(id = 660000535, lessonId = 16033, type = ChallengeType.SELECT, question = "Which word means 'sunlight'?", orderIndex = 13) {
                option(id = 2050001073, text = "悩む", romaji = "なやむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_259.ogg")
                option(id = 2050001074, text = "日光", romaji = "にっこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_263.ogg")
                option(id = 2050001075, text = "涙", romaji = "なみだ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_258.ogg")
            }
            challenge(id = 660000536, lessonId = 16033, type = ChallengeType.SELECT, question = "Which word means 'to extract'?", orderIndex = 14) {
                option(id = 2050001076, text = "悩む", romaji = "なやむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_259.ogg")
                option(id = 2050001077, text = "抜く", romaji = "ぬく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_264.ogg")
                option(id = 2050001078, text = "涙", romaji = "なみだ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_258.ogg")
            }
            challenge(id = 660000537, lessonId = 16033, type = ChallengeType.SELECT, question = "Which word means 'to come out'?", orderIndex = 15) {
                option(id = 2050001079, text = "悩む", romaji = "なやむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_259.ogg")
                option(id = 2050001080, text = "抜ける", romaji = "ぬける", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_265.ogg")
                option(id = 2050001081, text = "涙", romaji = "なみだ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_258.ogg")
            }
            challenge(id = 660000538, lessonId = 16034, type = ChallengeType.INTRO, question = "to wet", orderIndex = 0) {
                option(id = 2050001082, text = "濡らす", romaji = "ぬらす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_266.ogg")
            }
            challenge(id = 660000539, lessonId = 16034, type = ChallengeType.INTRO, question = "mouse", orderIndex = 1) {
                option(id = 2050001083, text = "鼠", romaji = "ねずみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_267.ogg")
            }
            challenge(id = 660000540, lessonId = 16034, type = ChallengeType.INTRO, question = "tropics", orderIndex = 2) {
                option(id = 2050001084, text = "熱帯", romaji = "ねったい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_268.ogg")
            }
            challenge(id = 660000541, lessonId = 16034, type = ChallengeType.INTRO, question = "enthusiasm", orderIndex = 3) {
                option(id = 2050001085, text = "熱中", romaji = "ねっちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_269.ogg")
            }
            challenge(id = 660000542, lessonId = 16034, type = ChallengeType.INTRO, question = "farmer", orderIndex = 4) {
                option(id = 2050001086, text = "農家", romaji = "のうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_270.ogg")
            }
            challenge(id = 660000543, lessonId = 16034, type = ChallengeType.INTRO, question = "agriculture", orderIndex = 5) {
                option(id = 2050001087, text = "農業", romaji = "のうぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_271.ogg")
            }
            challenge(id = 660000544, lessonId = 16034, type = ChallengeType.INTRO, question = "farmers", orderIndex = 6) {
                option(id = 2050001088, text = "農民", romaji = "のうみん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_272.ogg")
            }
            challenge(id = 660000545, lessonId = 16034, type = ChallengeType.INTRO, question = "eaves", orderIndex = 7) {
                option(id = 2050001089, text = "軒", romaji = "のき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_273.ogg")
            }
            challenge(id = 660000546, lessonId = 16034, type = ChallengeType.SELECT, question = "Which word means 'to wet'?", orderIndex = 8) {
                option(id = 2050001090, text = "濡らす", romaji = "ぬらす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_266.ogg")
                option(id = 2050001091, text = "熱帯", romaji = "ねったい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_268.ogg")
                option(id = 2050001092, text = "鼠", romaji = "ねずみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_267.ogg")
            }
            challenge(id = 660000547, lessonId = 16034, type = ChallengeType.SELECT, question = "Which word means 'mouse'?", orderIndex = 9) {
                option(id = 2050001093, text = "濡らす", romaji = "ぬらす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_266.ogg")
                option(id = 2050001094, text = "熱帯", romaji = "ねったい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_268.ogg")
                option(id = 2050001095, text = "鼠", romaji = "ねずみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_267.ogg")
            }
            challenge(id = 660000548, lessonId = 16034, type = ChallengeType.SELECT, question = "Which word means 'tropics'?", orderIndex = 10) {
                option(id = 2050001096, text = "濡らす", romaji = "ぬらす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_266.ogg")
                option(id = 2050001097, text = "熱帯", romaji = "ねったい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_268.ogg")
                option(id = 2050001098, text = "鼠", romaji = "ねずみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_267.ogg")
            }
            challenge(id = 660000549, lessonId = 16034, type = ChallengeType.SELECT, question = "Which word means 'enthusiasm'?", orderIndex = 11) {
                option(id = 2050001099, text = "濡らす", romaji = "ぬらす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_266.ogg")
                option(id = 2050001100, text = "熱中", romaji = "ねっちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_269.ogg")
                option(id = 2050001101, text = "鼠", romaji = "ねずみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_267.ogg")
            }
            challenge(id = 660000550, lessonId = 16034, type = ChallengeType.SELECT, question = "Which word means 'farmer'?", orderIndex = 12) {
                option(id = 2050001102, text = "濡らす", romaji = "ぬらす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_266.ogg")
                option(id = 2050001103, text = "農家", romaji = "のうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_270.ogg")
                option(id = 2050001104, text = "鼠", romaji = "ねずみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_267.ogg")
            }
            challenge(id = 660000551, lessonId = 16034, type = ChallengeType.SELECT, question = "Which word means 'agriculture'?", orderIndex = 13) {
                option(id = 2050001105, text = "濡らす", romaji = "ぬらす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_266.ogg")
                option(id = 2050001106, text = "農業", romaji = "のうぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_271.ogg")
                option(id = 2050001107, text = "鼠", romaji = "ねずみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_267.ogg")
            }
            challenge(id = 660000552, lessonId = 16034, type = ChallengeType.SELECT, question = "Which word means 'farmers'?", orderIndex = 14) {
                option(id = 2050001108, text = "濡らす", romaji = "ぬらす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_266.ogg")
                option(id = 2050001109, text = "農民", romaji = "のうみん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_272.ogg")
                option(id = 2050001110, text = "鼠", romaji = "ねずみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_267.ogg")
            }
            challenge(id = 660000553, lessonId = 16034, type = ChallengeType.SELECT, question = "Which word means 'eaves'?", orderIndex = 15) {
                option(id = 2050001111, text = "濡らす", romaji = "ぬらす", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_266.ogg")
                option(id = 2050001112, text = "軒", romaji = "のき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_273.ogg")
                option(id = 2050001113, text = "鼠", romaji = "ねずみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_267.ogg")
            }
            challenge(id = 660000554, lessonId = 16035, type = ChallengeType.INTRO, question = "ash", orderIndex = 0) {
                option(id = 2050001114, text = "灰", romaji = "はい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_274.ogg")
            }
            challenge(id = 660000555, lessonId = 16035, type = ChallengeType.INTRO, question = "actor", orderIndex = 1) {
                option(id = 2050001115, text = "俳優", romaji = "はいゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_275.ogg")
            }
            challenge(id = 660000556, lessonId = 16035, type = ChallengeType.INTRO, question = "clapping hands", orderIndex = 2) {
                option(id = 2050001116, text = "拍手", romaji = "はくしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_276.ogg")
            }
            challenge(id = 660000557, lessonId = 16035, type = ChallengeType.INTRO, question = "enormous", orderIndex = 3) {
                option(id = 2050001117, text = "莫大", romaji = "ばくだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_277.ogg")
            }
            challenge(id = 660000558, lessonId = 16035, type = ChallengeType.INTRO, question = "explosion", orderIndex = 4) {
                option(id = 2050001118, text = "爆発", romaji = "ばくはつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_278.ogg")
            }
            challenge(id = 660000559, lessonId = 16035, type = ChallengeType.INTRO, question = "bankruptcy", orderIndex = 5) {
                option(id = 2050001119, text = "破産", romaji = "はさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_279.ogg")
            }
            challenge(id = 660000560, lessonId = 16035, type = ChallengeType.INTRO, question = "flag", orderIndex = 6) {
                option(id = 2050001120, text = "旗", romaji = "はた", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_280.ogg")
            }
            challenge(id = 660000561, lessonId = 16035, type = ChallengeType.INTRO, question = "naked", orderIndex = 7) {
                option(id = 2050001121, text = "裸", romaji = "はだか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_281.ogg")
            }
            challenge(id = 660000562, lessonId = 16035, type = ChallengeType.SELECT, question = "Which word means 'ash'?", orderIndex = 8) {
                option(id = 2050001122, text = "俳優", romaji = "はいゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_275.ogg")
                option(id = 2050001123, text = "拍手", romaji = "はくしゅ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_276.ogg")
                option(id = 2050001124, text = "灰", romaji = "はい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_274.ogg")
            }
            challenge(id = 660000563, lessonId = 16035, type = ChallengeType.SELECT, question = "Which word means 'actor'?", orderIndex = 9) {
                option(id = 2050001125, text = "俳優", romaji = "はいゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_275.ogg")
                option(id = 2050001126, text = "拍手", romaji = "はくしゅ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_276.ogg")
                option(id = 2050001127, text = "灰", romaji = "はい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_274.ogg")
            }
            challenge(id = 660000564, lessonId = 16035, type = ChallengeType.SELECT, question = "Which word means 'clapping hands'?", orderIndex = 10) {
                option(id = 2050001128, text = "俳優", romaji = "はいゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_275.ogg")
                option(id = 2050001129, text = "拍手", romaji = "はくしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_276.ogg")
                option(id = 2050001130, text = "灰", romaji = "はい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_274.ogg")
            }
            challenge(id = 660000565, lessonId = 16035, type = ChallengeType.SELECT, question = "Which word means 'enormous'?", orderIndex = 11) {
                option(id = 2050001131, text = "俳優", romaji = "はいゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_275.ogg")
                option(id = 2050001132, text = "灰", romaji = "はい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_274.ogg")
                option(id = 2050001133, text = "莫大", romaji = "ばくだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_277.ogg")
            }
            challenge(id = 660000566, lessonId = 16035, type = ChallengeType.SELECT, question = "Which word means 'explosion'?", orderIndex = 12) {
                option(id = 2050001134, text = "俳優", romaji = "はいゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_275.ogg")
                option(id = 2050001135, text = "灰", romaji = "はい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_274.ogg")
                option(id = 2050001136, text = "爆発", romaji = "ばくはつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_278.ogg")
            }
            challenge(id = 660000567, lessonId = 16035, type = ChallengeType.SELECT, question = "Which word means 'bankruptcy'?", orderIndex = 13) {
                option(id = 2050001137, text = "俳優", romaji = "はいゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_275.ogg")
                option(id = 2050001138, text = "灰", romaji = "はい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_274.ogg")
                option(id = 2050001139, text = "破産", romaji = "はさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_279.ogg")
            }
            challenge(id = 660000568, lessonId = 16035, type = ChallengeType.SELECT, question = "Which word means 'flag'?", orderIndex = 14) {
                option(id = 2050001140, text = "俳優", romaji = "はいゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_275.ogg")
                option(id = 2050001141, text = "旗", romaji = "はた", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_280.ogg")
                option(id = 2050001142, text = "灰", romaji = "はい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_274.ogg")
            }
            challenge(id = 660000569, lessonId = 16035, type = ChallengeType.SELECT, question = "Which word means 'naked'?", orderIndex = 15) {
                option(id = 2050001143, text = "俳優", romaji = "はいゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_275.ogg")
                option(id = 2050001144, text = "灰", romaji = "はい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_274.ogg")
                option(id = 2050001145, text = "裸", romaji = "はだか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_281.ogg")
            }
            challenge(id = 660000570, lessonId = 16036, type = ChallengeType.INTRO, question = "to punish", orderIndex = 0) {
                option(id = 2050001146, text = "罰する", romaji = "ばっする", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_282.ogg")
            }
            challenge(id = 660000571, lessonId = 16036, type = ChallengeType.INTRO, question = "development", orderIndex = 1) {
                option(id = 2050001147, text = "発展", romaji = "はってん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_283.ogg")
            }
            challenge(id = 660000572, lessonId = 16036, type = ChallengeType.INTRO, question = "showy", orderIndex = 2) {
                option(id = 2050001148, text = "派手", romaji = "はで", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_284.ogg")
            }
            challenge(id = 660000573, lessonId = 16036, type = ChallengeType.INTRO, question = "to separate", orderIndex = 3) {
                option(id = 2050001149, text = "放す", romaji = "はなす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_285.ogg")
            }
            challenge(id = 660000574, lessonId = 16036, type = ChallengeType.INTRO, question = "width", orderIndex = 4) {
                option(id = 2050001150, text = "幅", romaji = "はば", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_286.ogg")
            }
            challenge(id = 660000575, lessonId = 16036, type = ChallengeType.INTRO, question = "to omit", orderIndex = 5) {
                option(id = 2050001151, text = "省く", romaji = "はぶく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_287.ogg")
            }
            challenge(id = 660000576, lessonId = 16036, type = ChallengeType.INTRO, question = "to be popular", orderIndex = 6) {
                option(id = 2050001152, text = "流行る", romaji = "はやる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_288.ogg")
            }
            challenge(id = 660000577, lessonId = 16036, type = ChallengeType.INTRO, question = "abdomen", orderIndex = 7) {
                option(id = 2050001153, text = "腹", romaji = "はら", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_289.ogg")
            }
            challenge(id = 660000578, lessonId = 16036, type = ChallengeType.SELECT, question = "Which word means 'to punish'?", orderIndex = 8) {
                option(id = 2050001154, text = "派手", romaji = "はで", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_284.ogg")
                option(id = 2050001155, text = "発展", romaji = "はってん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_283.ogg")
                option(id = 2050001156, text = "罰する", romaji = "ばっする", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_282.ogg")
            }
            challenge(id = 660000579, lessonId = 16036, type = ChallengeType.SELECT, question = "Which word means 'development'?", orderIndex = 9) {
                option(id = 2050001157, text = "派手", romaji = "はで", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_284.ogg")
                option(id = 2050001158, text = "発展", romaji = "はってん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_283.ogg")
                option(id = 2050001159, text = "罰する", romaji = "ばっする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_282.ogg")
            }
            challenge(id = 660000580, lessonId = 16036, type = ChallengeType.SELECT, question = "Which word means 'showy'?", orderIndex = 10) {
                option(id = 2050001160, text = "派手", romaji = "はで", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_284.ogg")
                option(id = 2050001161, text = "発展", romaji = "はってん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_283.ogg")
                option(id = 2050001162, text = "罰する", romaji = "ばっする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_282.ogg")
            }
            challenge(id = 660000581, lessonId = 16036, type = ChallengeType.SELECT, question = "Which word means 'to separate'?", orderIndex = 11) {
                option(id = 2050001163, text = "放す", romaji = "はなす", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_285.ogg")
                option(id = 2050001164, text = "発展", romaji = "はってん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_283.ogg")
                option(id = 2050001165, text = "罰する", romaji = "ばっする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_282.ogg")
            }
            challenge(id = 660000582, lessonId = 16036, type = ChallengeType.SELECT, question = "Which word means 'width'?", orderIndex = 12) {
                option(id = 2050001166, text = "幅", romaji = "はば", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_286.ogg")
                option(id = 2050001167, text = "発展", romaji = "はってん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_283.ogg")
                option(id = 2050001168, text = "罰する", romaji = "ばっする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_282.ogg")
            }
            challenge(id = 660000583, lessonId = 16036, type = ChallengeType.SELECT, question = "Which word means 'to omit'?", orderIndex = 13) {
                option(id = 2050001169, text = "発展", romaji = "はってん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_283.ogg")
                option(id = 2050001170, text = "省く", romaji = "はぶく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_287.ogg")
                option(id = 2050001171, text = "罰する", romaji = "ばっする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_282.ogg")
            }
            challenge(id = 660000584, lessonId = 16036, type = ChallengeType.SELECT, question = "Which word means 'to be popular'?", orderIndex = 14) {
                option(id = 2050001172, text = "流行る", romaji = "はやる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_288.ogg")
                option(id = 2050001173, text = "発展", romaji = "はってん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_283.ogg")
                option(id = 2050001174, text = "罰する", romaji = "ばっする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_282.ogg")
            }
            challenge(id = 660000585, lessonId = 16036, type = ChallengeType.SELECT, question = "Which word means 'abdomen'?", orderIndex = 15) {
                option(id = 2050001175, text = "発展", romaji = "はってん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_283.ogg")
                option(id = 2050001176, text = "罰する", romaji = "ばっする", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_282.ogg")
                option(id = 2050001177, text = "腹", romaji = "はら", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_289.ogg")
            }
            challenge(id = 660000586, lessonId = 16037, type = ChallengeType.INTRO, question = "needle", orderIndex = 0) {
                option(id = 2050001178, text = "針", romaji = "はり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_290.ogg")
            }
            challenge(id = 660000587, lessonId = 16037, type = ChallengeType.INTRO, question = "extent", orderIndex = 1) {
                option(id = 2050001179, text = "範囲", romaji = "はんい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_291.ogg")
            }
            challenge(id = 660000588, lessonId = 16037, type = ChallengeType.INTRO, question = "opposition", orderIndex = 2) {
                option(id = 2050001180, text = "反抗", romaji = "はんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_292.ogg")
            }
            challenge(id = 660000589, lessonId = 16037, type = ChallengeType.INTRO, question = "reflection", orderIndex = 3) {
                option(id = 2050001181, text = "反省", romaji = "はんせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_293.ogg")
            }
            challenge(id = 660000590, lessonId = 16037, type = ChallengeType.INTRO, question = "sale", orderIndex = 4) {
                option(id = 2050001182, text = "販売", romaji = "はんばい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_294.ogg")
            }
            challenge(id = 660000591, lessonId = 16037, type = ChallengeType.INTRO, question = "alone", orderIndex = 5) {
                option(id = 2050001183, text = "独り", romaji = "ひとり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_295.ogg")
            }
            challenge(id = 660000592, lessonId = 16037, type = ChallengeType.INTRO, question = "string", orderIndex = 6) {
                option(id = 2050001184, text = "紐", romaji = "ひも", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_296.ogg")
            }
            challenge(id = 660000593, lessonId = 16037, type = ChallengeType.INTRO, question = "cost", orderIndex = 7) {
                option(id = 2050001185, text = "費用", romaji = "ひよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_297.ogg")
            }
            challenge(id = 660000594, lessonId = 16037, type = ChallengeType.SELECT, question = "Which word means 'needle'?", orderIndex = 8) {
                option(id = 2050001186, text = "反抗", romaji = "はんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_292.ogg")
                option(id = 2050001187, text = "範囲", romaji = "はんい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_291.ogg")
                option(id = 2050001188, text = "針", romaji = "はり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_290.ogg")
            }
            challenge(id = 660000595, lessonId = 16037, type = ChallengeType.SELECT, question = "Which word means 'extent'?", orderIndex = 9) {
                option(id = 2050001189, text = "反抗", romaji = "はんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_292.ogg")
                option(id = 2050001190, text = "範囲", romaji = "はんい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_291.ogg")
                option(id = 2050001191, text = "針", romaji = "はり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_290.ogg")
            }
            challenge(id = 660000596, lessonId = 16037, type = ChallengeType.SELECT, question = "Which word means 'opposition'?", orderIndex = 10) {
                option(id = 2050001192, text = "反抗", romaji = "はんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_292.ogg")
                option(id = 2050001193, text = "範囲", romaji = "はんい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_291.ogg")
                option(id = 2050001194, text = "針", romaji = "はり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_290.ogg")
            }
            challenge(id = 660000597, lessonId = 16037, type = ChallengeType.SELECT, question = "Which word means 'reflection'?", orderIndex = 11) {
                option(id = 2050001195, text = "反省", romaji = "はんせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_293.ogg")
                option(id = 2050001196, text = "範囲", romaji = "はんい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_291.ogg")
                option(id = 2050001197, text = "針", romaji = "はり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_290.ogg")
            }
            challenge(id = 660000598, lessonId = 16037, type = ChallengeType.SELECT, question = "Which word means 'sale'?", orderIndex = 12) {
                option(id = 2050001198, text = "範囲", romaji = "はんい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_291.ogg")
                option(id = 2050001199, text = "販売", romaji = "はんばい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_294.ogg")
                option(id = 2050001200, text = "針", romaji = "はり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_290.ogg")
            }
            challenge(id = 660000599, lessonId = 16037, type = ChallengeType.SELECT, question = "Which word means 'alone'?", orderIndex = 13) {
                option(id = 2050001201, text = "独り", romaji = "ひとり", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_295.ogg")
                option(id = 2050001202, text = "範囲", romaji = "はんい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_291.ogg")
                option(id = 2050001203, text = "針", romaji = "はり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_290.ogg")
            }
            challenge(id = 660000600, lessonId = 16037, type = ChallengeType.SELECT, question = "Which word means 'string'?", orderIndex = 14) {
                option(id = 2050001204, text = "範囲", romaji = "はんい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_291.ogg")
                option(id = 2050001205, text = "紐", romaji = "ひも", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_296.ogg")
                option(id = 2050001206, text = "針", romaji = "はり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_290.ogg")
            }
            challenge(id = 660000601, lessonId = 16037, type = ChallengeType.SELECT, question = "Which word means 'cost'?", orderIndex = 15) {
                option(id = 2050001207, text = "範囲", romaji = "はんい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_291.ogg")
                option(id = 2050001208, text = "費用", romaji = "ひよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_297.ogg")
                option(id = 2050001209, text = "針", romaji = "はり", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_290.ogg")
            }
            challenge(id = 660000602, lessonId = 16038, type = ChallengeType.INTRO, question = "second", orderIndex = 0) {
                option(id = 2050001210, text = "秒", romaji = "びょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_298.ogg")
            }
            challenge(id = 660000603, lessonId = 16038, type = ChallengeType.INTRO, question = "assessment", orderIndex = 1) {
                option(id = 2050001211, text = "評価", romaji = "ひょうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_299.ogg")
            }
            challenge(id = 660000604, lessonId = 16038, type = ChallengeType.INTRO, question = "scenery", orderIndex = 2) {
                option(id = 2050001212, text = "風景", romaji = "ふうけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_300.ogg")
            }
            challenge(id = 660000605, lessonId = 16038, type = ChallengeType.INTRO, question = "clothes", orderIndex = 3) {
                option(id = 2050001213, text = "服装", romaji = "ふくそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_301.ogg")
            }
            challenge(id = 660000606, lessonId = 16038, type = ChallengeType.INTRO, question = "to contain", orderIndex = 4) {
                option(id = 2050001214, text = "含む", romaji = "ふくむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_302.ogg")
            }
            challenge(id = 660000607, lessonId = 16038, type = ChallengeType.INTRO, question = "to include", orderIndex = 5) {
                option(id = 2050001215, text = "含める", romaji = "ふくめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_303.ogg")
            }
            challenge(id = 660000608, lessonId = 16038, type = ChallengeType.INTRO, question = "twins", orderIndex = 6) {
                option(id = 2050001216, text = "双子", romaji = "ふたご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_304.ogg")
            }
            challenge(id = 660000609, lessonId = 16038, type = ChallengeType.INTRO, question = "to hit", orderIndex = 7) {
                option(id = 2050001217, text = "打つ", romaji = "ぶつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_305.ogg")
            }
            challenge(id = 660000610, lessonId = 16038, type = ChallengeType.SELECT, question = "Which word means 'second'?", orderIndex = 8) {
                option(id = 2050001218, text = "秒", romaji = "びょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_298.ogg")
                option(id = 2050001219, text = "評価", romaji = "ひょうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_299.ogg")
                option(id = 2050001220, text = "風景", romaji = "ふうけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_300.ogg")
            }
            challenge(id = 660000611, lessonId = 16038, type = ChallengeType.SELECT, question = "Which word means 'assessment'?", orderIndex = 9) {
                option(id = 2050001221, text = "秒", romaji = "びょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_298.ogg")
                option(id = 2050001222, text = "評価", romaji = "ひょうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_299.ogg")
                option(id = 2050001223, text = "風景", romaji = "ふうけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_300.ogg")
            }
            challenge(id = 660000612, lessonId = 16038, type = ChallengeType.SELECT, question = "Which word means 'scenery'?", orderIndex = 10) {
                option(id = 2050001224, text = "秒", romaji = "びょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_298.ogg")
                option(id = 2050001225, text = "評価", romaji = "ひょうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_299.ogg")
                option(id = 2050001226, text = "風景", romaji = "ふうけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_300.ogg")
            }
            challenge(id = 660000613, lessonId = 16038, type = ChallengeType.SELECT, question = "Which word means 'clothes'?", orderIndex = 11) {
                option(id = 2050001227, text = "服装", romaji = "ふくそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_301.ogg")
                option(id = 2050001228, text = "秒", romaji = "びょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_298.ogg")
                option(id = 2050001229, text = "評価", romaji = "ひょうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_299.ogg")
            }
            challenge(id = 660000614, lessonId = 16038, type = ChallengeType.SELECT, question = "Which word means 'to contain'?", orderIndex = 12) {
                option(id = 2050001230, text = "含む", romaji = "ふくむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_302.ogg")
                option(id = 2050001231, text = "秒", romaji = "びょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_298.ogg")
                option(id = 2050001232, text = "評価", romaji = "ひょうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_299.ogg")
            }
            challenge(id = 660000615, lessonId = 16038, type = ChallengeType.SELECT, question = "Which word means 'to include'?", orderIndex = 13) {
                option(id = 2050001233, text = "含める", romaji = "ふくめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_303.ogg")
                option(id = 2050001234, text = "秒", romaji = "びょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_298.ogg")
                option(id = 2050001235, text = "評価", romaji = "ひょうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_299.ogg")
            }
            challenge(id = 660000616, lessonId = 16038, type = ChallengeType.SELECT, question = "Which word means 'twins'?", orderIndex = 14) {
                option(id = 2050001236, text = "双子", romaji = "ふたご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_304.ogg")
                option(id = 2050001237, text = "秒", romaji = "びょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_298.ogg")
                option(id = 2050001238, text = "評価", romaji = "ひょうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_299.ogg")
            }
            challenge(id = 660000617, lessonId = 16038, type = ChallengeType.SELECT, question = "Which word means 'to hit'?", orderIndex = 15) {
                option(id = 2050001239, text = "打つ", romaji = "ぶつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_305.ogg")
                option(id = 2050001240, text = "秒", romaji = "びょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_298.ogg")
                option(id = 2050001241, text = "評価", romaji = "ひょうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_299.ogg")
            }
            challenge(id = 660000618, lessonId = 16039, type = ChallengeType.INTRO, question = "material", orderIndex = 0) {
                option(id = 2050001242, text = "物質", romaji = "ぶっしつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_306.ogg")
            }
            challenge(id = 660000619, lessonId = 16039, type = ChallengeType.INTRO, question = "writing brush", orderIndex = 1) {
                option(id = 2050001243, text = "筆", romaji = "ふで", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_307.ogg")
            }
            challenge(id = 660000620, lessonId = 16039, type = ChallengeType.INTRO, question = "to shiver", orderIndex = 2) {
                option(id = 2050001244, text = "震える", romaji = "ふるえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_308.ogg")
            }
            challenge(id = 660000621, lessonId = 16039, type = ChallengeType.INTRO, question = "to touch", orderIndex = 3) {
                option(id = 2050001245, text = "触れる", romaji = "ふれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_309.ogg")
            }
            challenge(id = 660000622, lessonId = 16039, type = ChallengeType.INTRO, question = "atmosphere", orderIndex = 4) {
                option(id = 2050001246, text = "雰囲気", romaji = "ふんいき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_310.ogg")
            }
            challenge(id = 660000623, lessonId = 16039, type = ChallengeType.INTRO, question = "wall", orderIndex = 5) {
                option(id = 2050001247, text = "塀", romaji = "へい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_311.ogg")
            }
            challenge(id = 660000624, lessonId = 16039, type = ChallengeType.INTRO, question = "equilibrium", orderIndex = 6) {
                option(id = 2050001248, text = "平均", romaji = "へいきん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_312.ogg")
            }
            challenge(id = 660000625, lessonId = 16039, type = ChallengeType.INTRO, question = "change", orderIndex = 7) {
                option(id = 2050001249, text = "変更", romaji = "へんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_313.ogg")
            }
            challenge(id = 660000626, lessonId = 16039, type = ChallengeType.SELECT, question = "Which word means 'material'?", orderIndex = 8) {
                option(id = 2050001250, text = "物質", romaji = "ぶっしつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_306.ogg")
                option(id = 2050001251, text = "筆", romaji = "ふで", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_307.ogg")
                option(id = 2050001252, text = "震える", romaji = "ふるえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_308.ogg")
            }
            challenge(id = 660000627, lessonId = 16039, type = ChallengeType.SELECT, question = "Which word means 'writing brush'?", orderIndex = 9) {
                option(id = 2050001253, text = "物質", romaji = "ぶっしつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_306.ogg")
                option(id = 2050001254, text = "筆", romaji = "ふで", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_307.ogg")
                option(id = 2050001255, text = "震える", romaji = "ふるえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_308.ogg")
            }
            challenge(id = 660000628, lessonId = 16039, type = ChallengeType.SELECT, question = "Which word means 'to shiver'?", orderIndex = 10) {
                option(id = 2050001256, text = "物質", romaji = "ぶっしつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_306.ogg")
                option(id = 2050001257, text = "筆", romaji = "ふで", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_307.ogg")
                option(id = 2050001258, text = "震える", romaji = "ふるえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_308.ogg")
            }
            challenge(id = 660000629, lessonId = 16039, type = ChallengeType.SELECT, question = "Which word means 'to touch'?", orderIndex = 11) {
                option(id = 2050001259, text = "物質", romaji = "ぶっしつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_306.ogg")
                option(id = 2050001260, text = "筆", romaji = "ふで", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_307.ogg")
                option(id = 2050001261, text = "触れる", romaji = "ふれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_309.ogg")
            }
            challenge(id = 660000630, lessonId = 16039, type = ChallengeType.SELECT, question = "Which word means 'atmosphere'?", orderIndex = 12) {
                option(id = 2050001262, text = "物質", romaji = "ぶっしつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_306.ogg")
                option(id = 2050001263, text = "筆", romaji = "ふで", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_307.ogg")
                option(id = 2050001264, text = "雰囲気", romaji = "ふんいき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_310.ogg")
            }
            challenge(id = 660000631, lessonId = 16039, type = ChallengeType.SELECT, question = "Which word means 'wall'?", orderIndex = 13) {
                option(id = 2050001265, text = "塀", romaji = "へい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_311.ogg")
                option(id = 2050001266, text = "物質", romaji = "ぶっしつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_306.ogg")
                option(id = 2050001267, text = "筆", romaji = "ふで", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_307.ogg")
            }
            challenge(id = 660000632, lessonId = 16039, type = ChallengeType.SELECT, question = "Which word means 'equilibrium'?", orderIndex = 14) {
                option(id = 2050001268, text = "平均", romaji = "へいきん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_312.ogg")
                option(id = 2050001269, text = "物質", romaji = "ぶっしつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_306.ogg")
                option(id = 2050001270, text = "筆", romaji = "ふで", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_307.ogg")
            }
            challenge(id = 660000633, lessonId = 16039, type = ChallengeType.SELECT, question = "Which word means 'change'?", orderIndex = 15) {
                option(id = 2050001271, text = "変更", romaji = "へんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_313.ogg")
                option(id = 2050001272, text = "物質", romaji = "ぶっしつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_306.ogg")
                option(id = 2050001273, text = "筆", romaji = "ふで", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_307.ogg")
            }
            challenge(id = 660000634, lessonId = 16040, type = ChallengeType.INTRO, question = "packing", orderIndex = 0) {
                option(id = 2050001274, text = "包装", romaji = "ほうそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_314.ogg")
            }
            challenge(id = 660000635, lessonId = 16040, type = ChallengeType.INTRO, question = "to bark", orderIndex = 1) {
                option(id = 2050001275, text = "吠える", romaji = "ほえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_315.ogg")
            }
            challenge(id = 660000636, lessonId = 16040, type = ChallengeType.INTRO, question = "guarantee", orderIndex = 2) {
                option(id = 2050001276, text = "保証", romaji = "ほしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_316.ogg")
            }
            challenge(id = 660000637, lessonId = 16040, type = ChallengeType.INTRO, question = "preservation", orderIndex = 3) {
                option(id = 2050001277, text = "保存", romaji = "ほぞん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_317.ogg")
            }
            challenge(id = 660000638, lessonId = 16040, type = ChallengeType.INTRO, question = "Buddha", orderIndex = 4) {
                option(id = 2050001278, text = "仏", romaji = "ほとけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_318.ogg")
            }
            challenge(id = 660000639, lessonId = 16040, type = ChallengeType.INTRO, question = "bone", orderIndex = 5) {
                option(id = 2050001279, text = "骨", romaji = "ほね", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_319.ogg")
            }
            challenge(id = 660000640, lessonId = 16040, type = ChallengeType.INTRO, question = "flame", orderIndex = 6) {
                option(id = 2050001280, text = "炎", romaji = "ほのお", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_320.ogg")
            }
            challenge(id = 660000641, lessonId = 16040, type = ChallengeType.INTRO, question = "cheek", orderIndex = 7) {
                option(id = 2050001281, text = "頬", romaji = "ほお", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_321.ogg")
            }
            challenge(id = 660000642, lessonId = 16040, type = ChallengeType.SELECT, question = "Which word means 'packing'?", orderIndex = 8) {
                option(id = 2050001282, text = "保証", romaji = "ほしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_316.ogg")
                option(id = 2050001283, text = "包装", romaji = "ほうそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_314.ogg")
                option(id = 2050001284, text = "吠える", romaji = "ほえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_315.ogg")
            }
            challenge(id = 660000643, lessonId = 16040, type = ChallengeType.SELECT, question = "Which word means 'to bark'?", orderIndex = 9) {
                option(id = 2050001285, text = "保証", romaji = "ほしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_316.ogg")
                option(id = 2050001286, text = "包装", romaji = "ほうそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_314.ogg")
                option(id = 2050001287, text = "吠える", romaji = "ほえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_315.ogg")
            }
            challenge(id = 660000644, lessonId = 16040, type = ChallengeType.SELECT, question = "Which word means 'guarantee'?", orderIndex = 10) {
                option(id = 2050001288, text = "保証", romaji = "ほしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_316.ogg")
                option(id = 2050001289, text = "包装", romaji = "ほうそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_314.ogg")
                option(id = 2050001290, text = "吠える", romaji = "ほえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_315.ogg")
            }
            challenge(id = 660000645, lessonId = 16040, type = ChallengeType.SELECT, question = "Which word means 'preservation'?", orderIndex = 11) {
                option(id = 2050001291, text = "保存", romaji = "ほぞん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_317.ogg")
                option(id = 2050001292, text = "包装", romaji = "ほうそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_314.ogg")
                option(id = 2050001293, text = "吠える", romaji = "ほえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_315.ogg")
            }
            challenge(id = 660000646, lessonId = 16040, type = ChallengeType.SELECT, question = "Which word means 'Buddha'?", orderIndex = 12) {
                option(id = 2050001294, text = "仏", romaji = "ほとけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_318.ogg")
                option(id = 2050001295, text = "包装", romaji = "ほうそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_314.ogg")
                option(id = 2050001296, text = "吠える", romaji = "ほえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_315.ogg")
            }
            challenge(id = 660000647, lessonId = 16040, type = ChallengeType.SELECT, question = "Which word means 'bone'?", orderIndex = 13) {
                option(id = 2050001297, text = "包装", romaji = "ほうそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_314.ogg")
                option(id = 2050001298, text = "吠える", romaji = "ほえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_315.ogg")
                option(id = 2050001299, text = "骨", romaji = "ほね", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_319.ogg")
            }
            challenge(id = 660000648, lessonId = 16040, type = ChallengeType.SELECT, question = "Which word means 'flame'?", orderIndex = 14) {
                option(id = 2050001300, text = "包装", romaji = "ほうそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_314.ogg")
                option(id = 2050001301, text = "吠える", romaji = "ほえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_315.ogg")
                option(id = 2050001302, text = "炎", romaji = "ほのお", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_320.ogg")
            }
            challenge(id = 660000649, lessonId = 16040, type = ChallengeType.SELECT, question = "Which word means 'cheek'?", orderIndex = 15) {
                option(id = 2050001303, text = "包装", romaji = "ほうそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_314.ogg")
                option(id = 2050001304, text = "吠える", romaji = "ほえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_315.ogg")
                option(id = 2050001305, text = "頬", romaji = "ほお", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_321.ogg")
            }
            challenge(id = 660000650, lessonId = 16041, type = ChallengeType.INTRO, question = "lost child", orderIndex = 0) {
                option(id = 2050001306, text = "迷子", romaji = "まいご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_322.ogg")
            }
            challenge(id = 660000651, lessonId = 16041, type = ChallengeType.INTRO, question = "to entrust to another", orderIndex = 1) {
                option(id = 2050001307, text = "任せる", romaji = "まかせる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_323.ogg")
            }
            challenge(id = 660000652, lessonId = 16041, type = ChallengeType.INTRO, question = "to wind", orderIndex = 2) {
                option(id = 2050001308, text = "巻く", romaji = "まく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_324.ogg")
            }
            challenge(id = 660000653, lessonId = 16041, type = ChallengeType.INTRO, question = "grandchild", orderIndex = 3) {
                option(id = 2050001309, text = "孫", romaji = "まご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_325.ogg")
            }
            challenge(id = 660000654, lessonId = 16041, type = ChallengeType.INTRO, question = "to increase", orderIndex = 4) {
                option(id = 2050001310, text = "増す", romaji = "ます", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_326.ogg")
            }
            challenge(id = 660000655, lessonId = 16041, type = ChallengeType.INTRO, question = "mimicry", orderIndex = 5) {
                option(id = 2050001311, text = "真似", romaji = "まね", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_327.ogg")
            }
            challenge(id = 660000656, lessonId = 16041, type = ChallengeType.INTRO, question = "to judge", orderIndex = 6) {
                option(id = 2050001312, text = "裁く", romaji = "さばく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_328.ogg")
            }
            challenge(id = 660000657, lessonId = 16041, type = ChallengeType.INTRO, question = "wish", orderIndex = 7) {
                option(id = 2050001313, text = "志望", romaji = "しぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_329.ogg")
            }
            challenge(id = 660000658, lessonId = 16041, type = ChallengeType.SELECT, question = "Which word means 'lost child'?", orderIndex = 8) {
                option(id = 2050001314, text = "任せる", romaji = "まかせる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_323.ogg")
                option(id = 2050001315, text = "巻く", romaji = "まく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_324.ogg")
                option(id = 2050001316, text = "迷子", romaji = "まいご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_322.ogg")
            }
            challenge(id = 660000659, lessonId = 16041, type = ChallengeType.SELECT, question = "Which word means 'to entrust to another'?", orderIndex = 9) {
                option(id = 2050001317, text = "任せる", romaji = "まかせる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_323.ogg")
                option(id = 2050001318, text = "巻く", romaji = "まく", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_324.ogg")
                option(id = 2050001319, text = "迷子", romaji = "まいご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_322.ogg")
            }
            challenge(id = 660000660, lessonId = 16041, type = ChallengeType.SELECT, question = "Which word means 'to wind'?", orderIndex = 10) {
                option(id = 2050001320, text = "任せる", romaji = "まかせる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_323.ogg")
                option(id = 2050001321, text = "巻く", romaji = "まく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_324.ogg")
                option(id = 2050001322, text = "迷子", romaji = "まいご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_322.ogg")
            }
            challenge(id = 660000661, lessonId = 16041, type = ChallengeType.SELECT, question = "Which word means 'grandchild'?", orderIndex = 11) {
                option(id = 2050001323, text = "任せる", romaji = "まかせる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_323.ogg")
                option(id = 2050001324, text = "孫", romaji = "まご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_325.ogg")
                option(id = 2050001325, text = "迷子", romaji = "まいご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_322.ogg")
            }
            challenge(id = 660000662, lessonId = 16041, type = ChallengeType.SELECT, question = "Which word means 'to increase'?", orderIndex = 12) {
                option(id = 2050001326, text = "任せる", romaji = "まかせる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_323.ogg")
                option(id = 2050001327, text = "増す", romaji = "ます", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_326.ogg")
                option(id = 2050001328, text = "迷子", romaji = "まいご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_322.ogg")
            }
            challenge(id = 660000663, lessonId = 16041, type = ChallengeType.SELECT, question = "Which word means 'mimicry'?", orderIndex = 13) {
                option(id = 2050001329, text = "任せる", romaji = "まかせる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_323.ogg")
                option(id = 2050001330, text = "真似", romaji = "まね", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_327.ogg")
                option(id = 2050001331, text = "迷子", romaji = "まいご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_322.ogg")
            }
            challenge(id = 660000664, lessonId = 16041, type = ChallengeType.SELECT, question = "Which word means 'to judge'?", orderIndex = 14) {
                option(id = 2050001332, text = "任せる", romaji = "まかせる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_323.ogg")
                option(id = 2050001333, text = "裁く", romaji = "さばく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_328.ogg")
                option(id = 2050001334, text = "迷子", romaji = "まいご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_322.ogg")
            }
            challenge(id = 660000665, lessonId = 16041, type = ChallengeType.SELECT, question = "Which word means 'wish'?", orderIndex = 15) {
                option(id = 2050001335, text = "任せる", romaji = "まかせる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_323.ogg")
                option(id = 2050001336, text = "志望", romaji = "しぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_329.ogg")
                option(id = 2050001337, text = "迷子", romaji = "まいご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_322.ogg")
            }
            challenge(id = 660000666, lessonId = 16042, type = ChallengeType.INTRO, question = "to rub", orderIndex = 0) {
                option(id = 2050001338, text = "擦る", romaji = "する", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_330.ogg")
            }
            challenge(id = 660000667, lessonId = 16042, type = ChallengeType.INTRO, question = "exact calculation", orderIndex = 1) {
                option(id = 2050001339, text = "精算", romaji = "せいさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_331.ogg")
            }
            challenge(id = 660000668, lessonId = 16042, type = ChallengeType.INTRO, question = "to run along", orderIndex = 2) {
                option(id = 2050001340, text = "沿う", romaji = "そう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_332.ogg")
            }
            challenge(id = 660000669, lessonId = 16042, type = ChallengeType.INTRO, question = "shield", orderIndex = 3) {
                option(id = 2050001341, text = "盾", romaji = "たて", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_333.ogg")
            }
            challenge(id = 660000670, lessonId = 16042, type = ChallengeType.INTRO, question = "challenge", orderIndex = 4) {
                option(id = 2050001342, text = "挑戦", romaji = "ちょうせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_334.ogg")
            }
            challenge(id = 660000671, lessonId = 16042, type = ChallengeType.INTRO, question = "medical treatment", orderIndex = 5) {
                option(id = 2050001343, text = "治療", romaji = "ちりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_335.ogg")
            }
            challenge(id = 660000672, lessonId = 16042, type = ChallengeType.INTRO, question = "disturbance", orderIndex = 6) {
                option(id = 2050001344, text = "動揺", romaji = "どうよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_336.ogg")
            }
            challenge(id = 660000673, lessonId = 16042, type = ChallengeType.INTRO, question = "brain", orderIndex = 7) {
                option(id = 2050001345, text = "脳", romaji = "のう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_337.ogg")
            }
            challenge(id = 660000674, lessonId = 16042, type = ChallengeType.SELECT, question = "Which word means 'to rub'?", orderIndex = 8) {
                option(id = 2050001346, text = "擦る", romaji = "する", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_330.ogg")
                option(id = 2050001347, text = "沿う", romaji = "そう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_332.ogg")
                option(id = 2050001348, text = "精算", romaji = "せいさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_331.ogg")
            }
            challenge(id = 660000675, lessonId = 16042, type = ChallengeType.SELECT, question = "Which word means 'exact calculation'?", orderIndex = 9) {
                option(id = 2050001349, text = "擦る", romaji = "する", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_330.ogg")
                option(id = 2050001350, text = "沿う", romaji = "そう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_332.ogg")
                option(id = 2050001351, text = "精算", romaji = "せいさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_331.ogg")
            }
            challenge(id = 660000676, lessonId = 16042, type = ChallengeType.SELECT, question = "Which word means 'to run along'?", orderIndex = 10) {
                option(id = 2050001352, text = "擦る", romaji = "する", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_330.ogg")
                option(id = 2050001353, text = "沿う", romaji = "そう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_332.ogg")
                option(id = 2050001354, text = "精算", romaji = "せいさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_331.ogg")
            }
            challenge(id = 660000677, lessonId = 16042, type = ChallengeType.SELECT, question = "Which word means 'shield'?", orderIndex = 11) {
                option(id = 2050001355, text = "擦る", romaji = "する", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_330.ogg")
                option(id = 2050001356, text = "盾", romaji = "たて", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_333.ogg")
                option(id = 2050001357, text = "精算", romaji = "せいさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_331.ogg")
            }
            challenge(id = 660000678, lessonId = 16042, type = ChallengeType.SELECT, question = "Which word means 'challenge'?", orderIndex = 12) {
                option(id = 2050001358, text = "挑戦", romaji = "ちょうせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_334.ogg")
                option(id = 2050001359, text = "擦る", romaji = "する", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_330.ogg")
                option(id = 2050001360, text = "精算", romaji = "せいさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_331.ogg")
            }
            challenge(id = 660000679, lessonId = 16042, type = ChallengeType.SELECT, question = "Which word means 'medical treatment'?", orderIndex = 13) {
                option(id = 2050001361, text = "擦る", romaji = "する", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_330.ogg")
                option(id = 2050001362, text = "治療", romaji = "ちりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_335.ogg")
                option(id = 2050001363, text = "精算", romaji = "せいさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_331.ogg")
            }
            challenge(id = 660000680, lessonId = 16042, type = ChallengeType.SELECT, question = "Which word means 'disturbance'?", orderIndex = 14) {
                option(id = 2050001364, text = "動揺", romaji = "どうよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_336.ogg")
                option(id = 2050001365, text = "擦る", romaji = "する", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_330.ogg")
                option(id = 2050001366, text = "精算", romaji = "せいさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_331.ogg")
            }
            challenge(id = 660000681, lessonId = 16042, type = ChallengeType.SELECT, question = "Which word means 'brain'?", orderIndex = 15) {
                option(id = 2050001367, text = "擦る", romaji = "する", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_330.ogg")
                option(id = 2050001368, text = "精算", romaji = "せいさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_331.ogg")
                option(id = 2050001369, text = "脳", romaji = "のう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_337.ogg")
            }
            challenge(id = 660000682, lessonId = 16043, type = ChallengeType.INTRO, question = "stone monument bearing an inscription", orderIndex = 0) {
                option(id = 2050001370, text = "碑", romaji = "ひ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_338.ogg")
            }
            challenge(id = 660000683, lessonId = 16043, type = ChallengeType.INTRO, question = "care", orderIndex = 1) {
                option(id = 2050001371, text = "保護", romaji = "ほご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_339.ogg")
            }
            challenge(id = 660000684, lessonId = 16043, type = ChallengeType.INTRO, question = "to turn over", orderIndex = 2) {
                option(id = 2050001372, text = "捲る", romaji = "めくる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_340.ogg")
            }
            challenge(id = 660000685, lessonId = 16043, type = ChallengeType.INTRO, question = "to weaken", orderIndex = 3) {
                option(id = 2050001373, text = "弱まる", romaji = "よわまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_341.ogg")
            }
            challenge(id = 660000686, lessonId = 16043, type = ChallengeType.INTRO, question = "frame", orderIndex = 4) {
                option(id = 2050001374, text = "枠", romaji = "わく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_342.ogg")
            }
            challenge(id = 660000687, lessonId = 16043, type = ChallengeType.INTRO, question = "leadership", orderIndex = 5) {
                option(id = 2050001375, text = "指導", romaji = "しどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_343.ogg")
            }
            challenge(id = 660000688, lessonId = 16043, type = ChallengeType.INTRO, question = "importance", orderIndex = 6) {
                option(id = 2050001376, text = "重視", romaji = "じゅうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_344.ogg")
            }
            challenge(id = 660000689, lessonId = 16043, type = ChallengeType.INTRO, question = "conditions", orderIndex = 7) {
                option(id = 2050001377, text = "条件", romaji = "じょうけん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_345.ogg")
            }
            challenge(id = 660000690, lessonId = 16043, type = ChallengeType.SELECT, question = "Which word means 'stone monument bearing an inscription'?", orderIndex = 8) {
                option(id = 2050001378, text = "保護", romaji = "ほご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_339.ogg")
                option(id = 2050001379, text = "捲る", romaji = "めくる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_340.ogg")
                option(id = 2050001380, text = "碑", romaji = "ひ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_338.ogg")
            }
            challenge(id = 660000691, lessonId = 16043, type = ChallengeType.SELECT, question = "Which word means 'care'?", orderIndex = 9) {
                option(id = 2050001381, text = "保護", romaji = "ほご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_339.ogg")
                option(id = 2050001382, text = "捲る", romaji = "めくる", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_340.ogg")
                option(id = 2050001383, text = "碑", romaji = "ひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_338.ogg")
            }
            challenge(id = 660000692, lessonId = 16043, type = ChallengeType.SELECT, question = "Which word means 'to turn over'?", orderIndex = 10) {
                option(id = 2050001384, text = "保護", romaji = "ほご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_339.ogg")
                option(id = 2050001385, text = "捲る", romaji = "めくる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_340.ogg")
                option(id = 2050001386, text = "碑", romaji = "ひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_338.ogg")
            }
            challenge(id = 660000693, lessonId = 16043, type = ChallengeType.SELECT, question = "Which word means 'to weaken'?", orderIndex = 11) {
                option(id = 2050001387, text = "保護", romaji = "ほご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_339.ogg")
                option(id = 2050001388, text = "弱まる", romaji = "よわまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_341.ogg")
                option(id = 2050001389, text = "碑", romaji = "ひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_338.ogg")
            }
            challenge(id = 660000694, lessonId = 16043, type = ChallengeType.SELECT, question = "Which word means 'frame'?", orderIndex = 12) {
                option(id = 2050001390, text = "保護", romaji = "ほご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_339.ogg")
                option(id = 2050001391, text = "枠", romaji = "わく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_342.ogg")
                option(id = 2050001392, text = "碑", romaji = "ひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_338.ogg")
            }
            challenge(id = 660000695, lessonId = 16043, type = ChallengeType.SELECT, question = "Which word means 'leadership'?", orderIndex = 13) {
                option(id = 2050001393, text = "保護", romaji = "ほご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_339.ogg")
                option(id = 2050001394, text = "指導", romaji = "しどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_343.ogg")
                option(id = 2050001395, text = "碑", romaji = "ひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_338.ogg")
            }
            challenge(id = 660000696, lessonId = 16043, type = ChallengeType.SELECT, question = "Which word means 'importance'?", orderIndex = 14) {
                option(id = 2050001396, text = "保護", romaji = "ほご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_339.ogg")
                option(id = 2050001397, text = "碑", romaji = "ひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_338.ogg")
                option(id = 2050001398, text = "重視", romaji = "じゅうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_344.ogg")
            }
            challenge(id = 660000697, lessonId = 16043, type = ChallengeType.SELECT, question = "Which word means 'conditions'?", orderIndex = 15) {
                option(id = 2050001399, text = "保護", romaji = "ほご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_339.ogg")
                option(id = 2050001400, text = "条件", romaji = "じょうけん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_345.ogg")
                option(id = 2050001401, text = "碑", romaji = "ひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_338.ogg")
            }
            challenge(id = 660000698, lessonId = 16044, type = ChallengeType.INTRO, question = "common sense", orderIndex = 0) {
                option(id = 2050001402, text = "常識", romaji = "じょうしき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_346.ogg")
            }
            challenge(id = 660000699, lessonId = 16044, type = ChallengeType.INTRO, question = "consumption", orderIndex = 1) {
                option(id = 2050001403, text = "消費", romaji = "しょうひ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_347.ogg")
            }
            challenge(id = 660000700, lessonId = 16044, type = ChallengeType.INTRO, question = "fire fighting", orderIndex = 2) {
                option(id = 2050001404, text = "消防", romaji = "しょうぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_348.ogg")
            }
            challenge(id = 660000701, lessonId = 16044, type = ChallengeType.INTRO, question = "omission", orderIndex = 3) {
                option(id = 2050001405, text = "省略", romaji = "しょうりゃく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_349.ogg")
            }
            challenge(id = 660000702, lessonId = 16044, type = ChallengeType.INTRO, question = "seriousness", orderIndex = 4) {
                option(id = 2050001406, text = "真剣", romaji = "しんけん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_350.ogg")
            }
            challenge(id = 660000703, lessonId = 16044, type = ChallengeType.INTRO, question = "umpire", orderIndex = 5) {
                option(id = 2050001407, text = "審判", romaji = "しんぱん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_351.ogg")
            }
            challenge(id = 660000704, lessonId = 16044, type = ChallengeType.INTRO, question = "clean", orderIndex = 6) {
                option(id = 2050001408, text = "清潔", romaji = "せいけつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_352.ogg")
            }
            challenge(id = 660000705, lessonId = 16044, type = ChallengeType.INTRO, question = "luxury", orderIndex = 7) {
                option(id = 2050001409, text = "贅沢", romaji = "ぜいたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_353.ogg")
            }
            challenge(id = 660000706, lessonId = 16044, type = ChallengeType.SELECT, question = "Which word means 'common sense'?", orderIndex = 8) {
                option(id = 2050001410, text = "常識", romaji = "じょうしき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_346.ogg")
                option(id = 2050001411, text = "消費", romaji = "しょうひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_347.ogg")
                option(id = 2050001412, text = "消防", romaji = "しょうぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_348.ogg")
            }
            challenge(id = 660000707, lessonId = 16044, type = ChallengeType.SELECT, question = "Which word means 'consumption'?", orderIndex = 9) {
                option(id = 2050001413, text = "常識", romaji = "じょうしき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_346.ogg")
                option(id = 2050001414, text = "消費", romaji = "しょうひ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_347.ogg")
                option(id = 2050001415, text = "消防", romaji = "しょうぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_348.ogg")
            }
            challenge(id = 660000708, lessonId = 16044, type = ChallengeType.SELECT, question = "Which word means 'fire fighting'?", orderIndex = 10) {
                option(id = 2050001416, text = "常識", romaji = "じょうしき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_346.ogg")
                option(id = 2050001417, text = "消費", romaji = "しょうひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_347.ogg")
                option(id = 2050001418, text = "消防", romaji = "しょうぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_348.ogg")
            }
            challenge(id = 660000709, lessonId = 16044, type = ChallengeType.SELECT, question = "Which word means 'omission'?", orderIndex = 11) {
                option(id = 2050001419, text = "常識", romaji = "じょうしき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_346.ogg")
                option(id = 2050001420, text = "消費", romaji = "しょうひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_347.ogg")
                option(id = 2050001421, text = "省略", romaji = "しょうりゃく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_349.ogg")
            }
            challenge(id = 660000710, lessonId = 16044, type = ChallengeType.SELECT, question = "Which word means 'seriousness'?", orderIndex = 12) {
                option(id = 2050001422, text = "常識", romaji = "じょうしき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_346.ogg")
                option(id = 2050001423, text = "消費", romaji = "しょうひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_347.ogg")
                option(id = 2050001424, text = "真剣", romaji = "しんけん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_350.ogg")
            }
            challenge(id = 660000711, lessonId = 16044, type = ChallengeType.SELECT, question = "Which word means 'umpire'?", orderIndex = 13) {
                option(id = 2050001425, text = "審判", romaji = "しんぱん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_351.ogg")
                option(id = 2050001426, text = "常識", romaji = "じょうしき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_346.ogg")
                option(id = 2050001427, text = "消費", romaji = "しょうひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_347.ogg")
            }
            challenge(id = 660000712, lessonId = 16044, type = ChallengeType.SELECT, question = "Which word means 'clean'?", orderIndex = 14) {
                option(id = 2050001428, text = "常識", romaji = "じょうしき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_346.ogg")
                option(id = 2050001429, text = "消費", romaji = "しょうひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_347.ogg")
                option(id = 2050001430, text = "清潔", romaji = "せいけつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_352.ogg")
            }
            challenge(id = 660000713, lessonId = 16044, type = ChallengeType.SELECT, question = "Which word means 'luxury'?", orderIndex = 15) {
                option(id = 2050001431, text = "常識", romaji = "じょうしき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_346.ogg")
                option(id = 2050001432, text = "消費", romaji = "しょうひ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_347.ogg")
                option(id = 2050001433, text = "贅沢", romaji = "ぜいたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_353.ogg")
            }
            challenge(id = 660000714, lessonId = 16045, type = ChallengeType.INTRO, question = "coal", orderIndex = 0) {
                option(id = 2050001434, text = "石炭", romaji = "せきたん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_354.ogg")
            }
            challenge(id = 660000715, lessonId = 16045, type = ChallengeType.INTRO, question = "strangeness", orderIndex = 1) {
                option(id = 2050001435, text = "異常", romaji = "いじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_355.ogg")
            }
            challenge(id = 660000716, lessonId = 16045, type = ChallengeType.INTRO, question = "cousin", orderIndex = 2) {
                option(id = 2050001436, text = "従兄弟", romaji = "いとこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_356.ogg")
            }
            challenge(id = 660000717, lessonId = 16045, type = ChallengeType.INTRO, question = "universe", orderIndex = 3) {
                option(id = 2050001437, text = "宇宙", romaji = "うちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_357.ogg")
            }
            challenge(id = 660000718, lessonId = 16045, type = ChallengeType.INTRO, question = "influence", orderIndex = 4) {
                option(id = 2050001438, text = "影響", romaji = "えいきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_358.ogg")
            }
            challenge(id = 660000719, lessonId = 16045, type = ChallengeType.INTRO, question = "satellite", orderIndex = 5) {
                option(id = 2050001439, text = "衛星", romaji = "えいせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_359.ogg")
            }
            challenge(id = 660000720, lessonId = 16045, type = ChallengeType.INTRO, question = "nutrition", orderIndex = 6) {
                option(id = 2050001440, text = "栄養", romaji = "えいよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_360.ogg")
            }
            challenge(id = 660000721, lessonId = 16045, type = ChallengeType.INTRO, question = "smile", orderIndex = 7) {
                option(id = 2050001441, text = "笑顔", romaji = "えがお", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_361.ogg")
            }
            challenge(id = 660000722, lessonId = 16045, type = ChallengeType.SELECT, question = "Which word means 'coal'?", orderIndex = 8) {
                option(id = 2050001442, text = "従兄弟", romaji = "いとこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_356.ogg")
                option(id = 2050001443, text = "異常", romaji = "いじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_355.ogg")
                option(id = 2050001444, text = "石炭", romaji = "せきたん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_354.ogg")
            }
            challenge(id = 660000723, lessonId = 16045, type = ChallengeType.SELECT, question = "Which word means 'strangeness'?", orderIndex = 9) {
                option(id = 2050001445, text = "従兄弟", romaji = "いとこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_356.ogg")
                option(id = 2050001446, text = "異常", romaji = "いじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_355.ogg")
                option(id = 2050001447, text = "石炭", romaji = "せきたん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_354.ogg")
            }
            challenge(id = 660000724, lessonId = 16045, type = ChallengeType.SELECT, question = "Which word means 'cousin'?", orderIndex = 10) {
                option(id = 2050001448, text = "従兄弟", romaji = "いとこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_356.ogg")
                option(id = 2050001449, text = "異常", romaji = "いじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_355.ogg")
                option(id = 2050001450, text = "石炭", romaji = "せきたん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_354.ogg")
            }
            challenge(id = 660000725, lessonId = 16045, type = ChallengeType.SELECT, question = "Which word means 'universe'?", orderIndex = 11) {
                option(id = 2050001451, text = "宇宙", romaji = "うちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_357.ogg")
                option(id = 2050001452, text = "異常", romaji = "いじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_355.ogg")
                option(id = 2050001453, text = "石炭", romaji = "せきたん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_354.ogg")
            }
            challenge(id = 660000726, lessonId = 16045, type = ChallengeType.SELECT, question = "Which word means 'influence'?", orderIndex = 12) {
                option(id = 2050001454, text = "影響", romaji = "えいきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_358.ogg")
                option(id = 2050001455, text = "異常", romaji = "いじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_355.ogg")
                option(id = 2050001456, text = "石炭", romaji = "せきたん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_354.ogg")
            }
            challenge(id = 660000727, lessonId = 16045, type = ChallengeType.SELECT, question = "Which word means 'satellite'?", orderIndex = 13) {
                option(id = 2050001457, text = "異常", romaji = "いじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_355.ogg")
                option(id = 2050001458, text = "石炭", romaji = "せきたん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_354.ogg")
                option(id = 2050001459, text = "衛星", romaji = "えいせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_359.ogg")
            }
            challenge(id = 660000728, lessonId = 16045, type = ChallengeType.SELECT, question = "Which word means 'nutrition'?", orderIndex = 14) {
                option(id = 2050001460, text = "栄養", romaji = "えいよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_360.ogg")
                option(id = 2050001461, text = "異常", romaji = "いじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_355.ogg")
                option(id = 2050001462, text = "石炭", romaji = "せきたん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_354.ogg")
            }
            challenge(id = 660000729, lessonId = 16045, type = ChallengeType.SELECT, question = "Which word means 'smile'?", orderIndex = 15) {
                option(id = 2050001463, text = "異常", romaji = "いじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_355.ogg")
                option(id = 2050001464, text = "石炭", romaji = "せきたん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_354.ogg")
                option(id = 2050001465, text = "笑顔", romaji = "えがお", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_361.ogg")
            }
            challenge(id = 660000730, lessonId = 16046, type = ChallengeType.INTRO, question = "crossing", orderIndex = 0) {
                option(id = 2050001466, text = "横断", romaji = "おうだん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_362.ogg")
            }
            challenge(id = 660000731, lessonId = 16046, type = ChallengeType.INTRO, question = "betterment", orderIndex = 1) {
                option(id = 2050001467, text = "改善", romaji = "かいぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_363.ogg")
            }
            challenge(id = 660000732, lessonId = 16046, type = ChallengeType.INTRO, question = "resolution", orderIndex = 2) {
                option(id = 2050001468, text = "覚悟", romaji = "かくご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_364.ogg")
            }
            challenge(id = 660000733, lessonId = 16046, type = ChallengeType.INTRO, question = "hair", orderIndex = 3) {
                option(id = 2050001469, text = "髪の毛", romaji = "かみのけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_365.ogg")
            }
            challenge(id = 660000734, lessonId = 16046, type = ChallengeType.INTRO, question = "supervision", orderIndex = 4) {
                option(id = 2050001470, text = "監督", romaji = "かんとく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_366.ogg")
            }
            challenge(id = 660000735, lessonId = 16046, type = ChallengeType.INTRO, question = "No Smoking", orderIndex = 5) {
                option(id = 2050001471, text = "禁煙", romaji = "きんえん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_367.ogg")
            }
            challenge(id = 660000736, lessonId = 16046, type = ChallengeType.INTRO, question = "distinction", orderIndex = 6) {
                option(id = 2050001472, text = "区別", romaji = "くべつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_368.ogg")
            }
            challenge(id = 660000737, lessonId = 16046, type = ChallengeType.INTRO, question = "make-up", orderIndex = 7) {
                option(id = 2050001473, text = "化粧", romaji = "けしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_369.ogg")
            }
            challenge(id = 660000738, lessonId = 16046, type = ChallengeType.SELECT, question = "Which word means 'crossing'?", orderIndex = 8) {
                option(id = 2050001474, text = "改善", romaji = "かいぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_363.ogg")
                option(id = 2050001475, text = "横断", romaji = "おうだん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_362.ogg")
                option(id = 2050001476, text = "覚悟", romaji = "かくご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_364.ogg")
            }
            challenge(id = 660000739, lessonId = 16046, type = ChallengeType.SELECT, question = "Which word means 'betterment'?", orderIndex = 9) {
                option(id = 2050001477, text = "改善", romaji = "かいぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_363.ogg")
                option(id = 2050001478, text = "横断", romaji = "おうだん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_362.ogg")
                option(id = 2050001479, text = "覚悟", romaji = "かくご", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_364.ogg")
            }
            challenge(id = 660000740, lessonId = 16046, type = ChallengeType.SELECT, question = "Which word means 'resolution'?", orderIndex = 10) {
                option(id = 2050001480, text = "改善", romaji = "かいぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_363.ogg")
                option(id = 2050001481, text = "横断", romaji = "おうだん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_362.ogg")
                option(id = 2050001482, text = "覚悟", romaji = "かくご", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_364.ogg")
            }
            challenge(id = 660000741, lessonId = 16046, type = ChallengeType.SELECT, question = "Which word means 'hair'?", orderIndex = 11) {
                option(id = 2050001483, text = "改善", romaji = "かいぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_363.ogg")
                option(id = 2050001484, text = "横断", romaji = "おうだん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_362.ogg")
                option(id = 2050001485, text = "髪の毛", romaji = "かみのけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_365.ogg")
            }
            challenge(id = 660000742, lessonId = 16046, type = ChallengeType.SELECT, question = "Which word means 'supervision'?", orderIndex = 12) {
                option(id = 2050001486, text = "改善", romaji = "かいぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_363.ogg")
                option(id = 2050001487, text = "横断", romaji = "おうだん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_362.ogg")
                option(id = 2050001488, text = "監督", romaji = "かんとく", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_366.ogg")
            }
            challenge(id = 660000743, lessonId = 16046, type = ChallengeType.SELECT, question = "Which word means 'No Smoking'?", orderIndex = 13) {
                option(id = 2050001489, text = "改善", romaji = "かいぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_363.ogg")
                option(id = 2050001490, text = "横断", romaji = "おうだん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_362.ogg")
                option(id = 2050001491, text = "禁煙", romaji = "きんえん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_367.ogg")
            }
            challenge(id = 660000744, lessonId = 16046, type = ChallengeType.SELECT, question = "Which word means 'distinction'?", orderIndex = 14) {
                option(id = 2050001492, text = "区別", romaji = "くべつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_368.ogg")
                option(id = 2050001493, text = "改善", romaji = "かいぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_363.ogg")
                option(id = 2050001494, text = "横断", romaji = "おうだん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_362.ogg")
            }
            challenge(id = 660000745, lessonId = 16046, type = ChallengeType.SELECT, question = "Which word means 'make-up'?", orderIndex = 15) {
                option(id = 2050001495, text = "化粧", romaji = "けしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_369.ogg")
                option(id = 2050001496, text = "改善", romaji = "かいぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_363.ogg")
                option(id = 2050001497, text = "横断", romaji = "おうだん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_362.ogg")
            }
            challenge(id = 660000746, lessonId = 16047, type = ChallengeType.INTRO, question = "blood", orderIndex = 0) {
                option(id = 2050001498, text = "血液", romaji = "けつえき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_370.ogg")
            }
            challenge(id = 660000747, lessonId = 16047, type = ChallengeType.INTRO, question = "luxurious", orderIndex = 1) {
                option(id = 2050001499, text = "豪華", romaji = "ごうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_371.ogg")
            }
            challenge(id = 660000748, lessonId = 16047, type = ChallengeType.INTRO, question = "scene", orderIndex = 2) {
                option(id = 2050001500, text = "光景", romaji = "こうけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_372.ogg")
            }
            challenge(id = 660000749, lessonId = 16047, type = ChallengeType.INTRO, question = "attack", orderIndex = 3) {
                option(id = 2050001501, text = "攻撃", romaji = "こうげき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_373.ogg")
            }
            challenge(id = 660000750, lessonId = 16047, type = ChallengeType.INTRO, question = "candidacy", orderIndex = 4) {
                option(id = 2050001502, text = "候補", romaji = "こうほ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_374.ogg")
            }
            challenge(id = 660000751, lessonId = 16047, type = ChallengeType.INTRO, question = "hometown", orderIndex = 5) {
                option(id = 2050001503, text = "故郷", romaji = "こきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_375.ogg")
            }
            challenge(id = 660000752, lessonId = 16047, type = ChallengeType.INTRO, question = "pepper", orderIndex = 6) {
                option(id = 2050001504, text = "胡椒", romaji = "こしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_376.ogg")
            }
            challenge(id = 660000753, lessonId = 16047, type = ChallengeType.INTRO, question = "chaos", orderIndex = 7) {
                option(id = 2050001505, text = "混乱", romaji = "こんらん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_377.ogg")
            }
            challenge(id = 660000754, lessonId = 16047, type = ChallengeType.SELECT, question = "Which word means 'blood'?", orderIndex = 8) {
                option(id = 2050001506, text = "光景", romaji = "こうけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_372.ogg")
                option(id = 2050001507, text = "血液", romaji = "けつえき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_370.ogg")
                option(id = 2050001508, text = "豪華", romaji = "ごうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_371.ogg")
            }
            challenge(id = 660000755, lessonId = 16047, type = ChallengeType.SELECT, question = "Which word means 'luxurious'?", orderIndex = 9) {
                option(id = 2050001509, text = "光景", romaji = "こうけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_372.ogg")
                option(id = 2050001510, text = "血液", romaji = "けつえき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_370.ogg")
                option(id = 2050001511, text = "豪華", romaji = "ごうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_371.ogg")
            }
            challenge(id = 660000756, lessonId = 16047, type = ChallengeType.SELECT, question = "Which word means 'scene'?", orderIndex = 10) {
                option(id = 2050001512, text = "光景", romaji = "こうけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_372.ogg")
                option(id = 2050001513, text = "血液", romaji = "けつえき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_370.ogg")
                option(id = 2050001514, text = "豪華", romaji = "ごうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_371.ogg")
            }
            challenge(id = 660000757, lessonId = 16047, type = ChallengeType.SELECT, question = "Which word means 'attack'?", orderIndex = 11) {
                option(id = 2050001515, text = "攻撃", romaji = "こうげき", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_373.ogg")
                option(id = 2050001516, text = "血液", romaji = "けつえき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_370.ogg")
                option(id = 2050001517, text = "豪華", romaji = "ごうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_371.ogg")
            }
            challenge(id = 660000758, lessonId = 16047, type = ChallengeType.SELECT, question = "Which word means 'candidacy'?", orderIndex = 12) {
                option(id = 2050001518, text = "候補", romaji = "こうほ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_374.ogg")
                option(id = 2050001519, text = "血液", romaji = "けつえき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_370.ogg")
                option(id = 2050001520, text = "豪華", romaji = "ごうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_371.ogg")
            }
            challenge(id = 660000759, lessonId = 16047, type = ChallengeType.SELECT, question = "Which word means 'hometown'?", orderIndex = 13) {
                option(id = 2050001521, text = "故郷", romaji = "こきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_375.ogg")
                option(id = 2050001522, text = "血液", romaji = "けつえき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_370.ogg")
                option(id = 2050001523, text = "豪華", romaji = "ごうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_371.ogg")
            }
            challenge(id = 660000760, lessonId = 16047, type = ChallengeType.SELECT, question = "Which word means 'pepper'?", orderIndex = 14) {
                option(id = 2050001524, text = "胡椒", romaji = "こしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_376.ogg")
                option(id = 2050001525, text = "血液", romaji = "けつえき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_370.ogg")
                option(id = 2050001526, text = "豪華", romaji = "ごうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_371.ogg")
            }
            challenge(id = 660000761, lessonId = 16047, type = ChallengeType.SELECT, question = "Which word means 'chaos'?", orderIndex = 15) {
                option(id = 2050001527, text = "混乱", romaji = "こんらん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_377.ogg")
                option(id = 2050001528, text = "血液", romaji = "けつえき", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_370.ogg")
                option(id = 2050001529, text = "豪華", romaji = "ごうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_371.ogg")
            }
            challenge(id = 660000762, lessonId = 16048, type = ChallengeType.INTRO, question = "trial", orderIndex = 0) {
                option(id = 2050001530, text = "裁判", romaji = "さいばん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000763, lessonId = 16048, type = ChallengeType.INTRO, question = "humid", orderIndex = 1) {
                option(id = 2050001531, text = "蒸し暑い", romaji = "むしあつい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
            }
            challenge(id = 660000764, lessonId = 16048, type = ChallengeType.INTRO, question = "cavity", orderIndex = 2) {
                option(id = 2050001532, text = "虫歯", romaji = "むしば", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_380.ogg")
            }
            challenge(id = 660000765, lessonId = 16048, type = ChallengeType.INTRO, question = "pleasant", orderIndex = 3) {
                option(id = 2050001533, text = "愉快", romaji = "ゆかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_381.ogg")
            }
            challenge(id = 660000766, lessonId = 16048, type = ChallengeType.INTRO, question = "excess", orderIndex = 4) {
                option(id = 2050001534, text = "余裕", romaji = "よゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_382.ogg")
            }
            challenge(id = 660000767, lessonId = 16048, type = ChallengeType.INTRO, question = "arrest", orderIndex = 5) {
                option(id = 2050001535, text = "逮捕", romaji = "たいほ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_383.ogg")
            }
            challenge(id = 660000768, lessonId = 16048, type = ChallengeType.INTRO, question = "credit", orderIndex = 6) {
                option(id = 2050001536, text = "単位", romaji = "たんい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_384.ogg")
            }
            challenge(id = 660000769, lessonId = 16048, type = ChallengeType.INTRO, question = "resistance", orderIndex = 7) {
                option(id = 2050001537, text = "抵抗", romaji = "ていこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_385.ogg")
            }
            challenge(id = 660000770, lessonId = 16048, type = ChallengeType.INTRO, question = "thoroughness", orderIndex = 8) {
                option(id = 2050001538, text = "徹底", romaji = "てってい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_386.ogg")
            }
            challenge(id = 660000771, lessonId = 16048, type = ChallengeType.INTRO, question = "type", orderIndex = 9) {
                option(id = 2050001539, text = "典型", romaji = "てんけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_387.ogg")
            }
            challenge(id = 660000772, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'trial'?", orderIndex = 10) {
                option(id = 2050001540, text = "蒸し暑い", romaji = "むしあつい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001541, text = "虫歯", romaji = "むしば", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_380.ogg")
                option(id = 2050001542, text = "裁判", romaji = "さいばん", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000773, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'humid'?", orderIndex = 11) {
                option(id = 2050001543, text = "蒸し暑い", romaji = "むしあつい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001544, text = "虫歯", romaji = "むしば", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_380.ogg")
                option(id = 2050001545, text = "裁判", romaji = "さいばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000774, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'cavity'?", orderIndex = 12) {
                option(id = 2050001546, text = "蒸し暑い", romaji = "むしあつい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001547, text = "虫歯", romaji = "むしば", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_380.ogg")
                option(id = 2050001548, text = "裁判", romaji = "さいばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000775, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'pleasant'?", orderIndex = 13) {
                option(id = 2050001549, text = "愉快", romaji = "ゆかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_381.ogg")
                option(id = 2050001550, text = "蒸し暑い", romaji = "むしあつい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001551, text = "裁判", romaji = "さいばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000776, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'excess'?", orderIndex = 14) {
                option(id = 2050001552, text = "余裕", romaji = "よゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_382.ogg")
                option(id = 2050001553, text = "蒸し暑い", romaji = "むしあつい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001554, text = "裁判", romaji = "さいばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000777, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'arrest'?", orderIndex = 15) {
                option(id = 2050001555, text = "蒸し暑い", romaji = "むしあつい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001556, text = "裁判", romaji = "さいばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
                option(id = 2050001557, text = "逮捕", romaji = "たいほ", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_383.ogg")
            }
            challenge(id = 660000778, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'credit'?", orderIndex = 16) {
                option(id = 2050001558, text = "単位", romaji = "たんい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_384.ogg")
                option(id = 2050001559, text = "蒸し暑い", romaji = "むしあつい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001560, text = "裁判", romaji = "さいばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000779, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'resistance'?", orderIndex = 17) {
                option(id = 2050001561, text = "抵抗", romaji = "ていこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_385.ogg")
                option(id = 2050001562, text = "蒸し暑い", romaji = "むしあつい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001563, text = "裁判", romaji = "さいばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000780, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'thoroughness'?", orderIndex = 18) {
                option(id = 2050001564, text = "徹底", romaji = "てってい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_386.ogg")
                option(id = 2050001565, text = "蒸し暑い", romaji = "むしあつい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001566, text = "裁判", romaji = "さいばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000781, lessonId = 16048, type = ChallengeType.SELECT, question = "Which word means 'type'?", orderIndex = 19) {
                option(id = 2050001567, text = "典型", romaji = "てんけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3c_vocab_387.ogg")
                option(id = 2050001568, text = "蒸し暑い", romaji = "むしあつい", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_379.ogg")
                option(id = 2050001569, text = "裁判", romaji = "さいばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3c_vocab_378.ogg")
            }
            challenge(id = 660000782, lessonId = 16049, type = ChallengeType.STORY, question = "What happens when people work too much?", orderIndex = 0, passageId = 33000007) {
                option(id = 2050001570, text = "They lose concentration and may become ill", correct = true)
                option(id = 2050001571, text = "They become faster at everything", correct = false)
                option(id = 2050001572, text = "They never make mistakes", correct = false)
            }
            challenge(id = 660000783, lessonId = 16049, type = ChallengeType.STORY, question = "What did the recent survey find?", orderIndex = 1, passageId = 33000007) {
                option(id = 2050001573, text = "People who take short breaks make fewer mistakes", correct = true)
                option(id = 2050001574, text = "Working long hours without stops improves accuracy", correct = false)
                option(id = 2050001575, text = "Breaks should be avoided", correct = false)
            }
            challenge(id = 660000784, lessonId = 16049, type = ChallengeType.STORY, question = "How do some companies reduce stress?", orderIndex = 2, passageId = 33000007) {
                option(id = 2050001576, text = "Walking time at lunch or one early-leave day a week", correct = true)
                option(id = 2050001577, text = "Mandatory late meetings at the end of every evening", correct = false)
                option(id = 2050001578, text = "Fewer holidays", correct = false)
            }
            challenge(id = 660000785, lessonId = 16049, type = ChallengeType.STORY, question = "What does the passage suggest doing in a bookshop?", orderIndex = 3, passageId = 33000008) {
                option(id = 2050001579, text = "Reading the first few pages before choosing", correct = true)
                option(id = 2050001580, text = "Picking books solely by the cover design or title", correct = false)
                option(id = 2050001581, text = "Buying the longest book", correct = false)
            }
            challenge(id = 660000786, lessonId = 16049, type = ChallengeType.STORY, question = "What is an advantage of trying an unfamiliar field?", orderIndex = 4, passageId = 33000008) {
                option(id = 2050001582, text = "Meeting new ways of thinking", correct = true)
                option(id = 2050001583, text = "Finishing books faster", correct = false)
                option(id = 2050001584, text = "Avoiding recommendations", correct = false)
            }
            challenge(id = 660000787, lessonId = 16049, type = ChallengeType.STORY, question = "Why write down impressions after reading?", orderIndex = 5, passageId = 33000008) {
                option(id = 2050001585, text = "To remember the content and choose the next book better", correct = true)
                option(id = 2050001586, text = "To avoid needing to read any other books later on", correct = false)
                option(id = 2050001587, text = "To sell detailed reading summaries to classmates at school", correct = false)
            }
            challenge(id = 660001002, lessonId = 16049, type = ChallengeType.SELECT, question = "Choose the potential form in 'この部屋から海が___。' ('The sea can be seen from this room.')", orderIndex = 6, heldOut = true, grammaticalFocus = "ja.rareru_readings", ruleText = "Here 見られます means 'can be seen' (potential). 見させられます is causative-passive, and 見ました is simple past.") {
                option(id = 2050002008, text = "見られます", correct = true)
                option(id = 2050002009, text = "見させられます", correct = false, errorTag = "WRONG_FORM")
                option(id = 2050002010, text = "見ました", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 660001003, lessonId = 16049, type = ChallengeType.SELECT, question = "Choose the causative-progressive: 'The coach is having them run.'", orderIndex = 7, heldOut = true, grammaticalFocus = "ja.causative_teiru", ruleText = "Causative + ています = 〜させています: 走らせています. 走っています is non-causative, and 走らせました is past.") {
                option(id = 2050002012, text = "走らせています", correct = true)
                option(id = 2050002013, text = "走っています", correct = false, errorTag = "WRONG_FORM")
                option(id = 2050002014, text = "走らせました", correct = false, errorTag = "WRONG_TENSE")
            }
            passage(id = 33000007, title = "仕事と休み", body = "働きすぎると、集中力が落ちるだけでなく、体調を崩しやすくなります。最近の調査によると、短い休憩を意識的に取る人のほうが、長時間続けて作業する人よりも間違いが少ないという結果が出ました。会社によっては、昼休みに散歩をする時間を設けたり、週に一度早く帰る日を決めたりしています。また、仕事の内容を同僚と相談して優先順位を決めることも、無理な負担を減らす方法の一つです。休むことは怠けることではなく、よい仕事を続けるための準備だと考えられています。", orderIndex = 0, lessonId = 16049, audioSrc = "asset:///audio/ja/ja_n3c_passage_33000007.ogg")
            passage(id = 33000008, title = "本を選ぶ楽しさ", body = "書店に入ると、たくさんの本の中から何を読むか迷ってしまいます。そんなときは、表紙や題名だけで決めず、最初の数ページを読んでみるとよいでしょう。文章の調子が自分に合うかどうかは、短い部分でも意外に分かります。友達にすすめられた本を読むのも楽しいですが、時には普段選ばない分野に挑戦すると、新しい考え方に出会えます。読んだ感想をノートに少し書いておくと、後で内容を思い出しやすくなり、次の本を選ぶときの参考にもなります。", orderIndex = 1, lessonId = 16049, audioSrc = "asset:///audio/ja/ja_n3c_passage_33000008.ogg")
            }
        )
    }
}
