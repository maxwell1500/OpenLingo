package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.models.ChallengeType

/**
 * Japanese N3 extension (500 additional JLPT N3 lemmas plus 4 graded passages), units 52-53.
 * Glosses follow the open-anki-jlpt-decks N3 list (CC BY-SA 4.0, derived from JMdict/EDRDG); see NOTICE.
 */
object JapaneseN3ExtensionVocabData {
    private data class ScopeWord(val lemma: String, val reading: String, val gloss: String, val pos: String, val audioFile: String)

    private val WORDS: List<ScopeWord> = """
作法|さほう|manners|noun|ja_n3b_vocab_0.ogg
冷ます|さます|to cool|verb|ja_n3b_vocab_1.ogg
冷める|さめる|to become cool|verb|ja_n3b_vocab_2.ogg
左右|さゆう|left and right|noun|ja_n3b_vocab_3.ogg
去る|さる|to leave|verb|ja_n3b_vocab_4.ogg
参考|さんこう|reference|noun|ja_n3b_vocab_5.ogg
時期|じき|time|noun|ja_n3b_vocab_6.ogg
自殺|じさつ|suicide|noun|ja_n3b_vocab_7.ogg
事情|じじょう|circumstances|noun|ja_n3b_vocab_8.ogg
親しい|したしい|intimate|adj|ja_n3b_vocab_9.ogg
失業|しつぎょう|unemployment|noun|ja_n3b_vocab_10.ogg
実現|じつげん|implementation|noun|ja_n3b_vocab_11.ogg
じっと|じっと|patiently|adv|ja_n3b_vocab_12.ogg
失望|しつぼう|disappointment|noun|ja_n3b_vocab_13.ogg
実力|じつりょく|ability|noun|ja_n3b_vocab_14.ogg
資本|しほん|funds|noun|ja_n3b_vocab_15.ogg
霜|しも|frost|noun|ja_n3b_vocab_16.ogg
週|しゅう|week|noun|ja_n3b_vocab_17.ogg
修正|しゅうせい|amendment|noun|ja_n3b_vocab_18.ogg
住宅|じゅうたく|resident|noun|ja_n3b_vocab_19.ogg
手段|しゅだん|means|noun|ja_n3b_vocab_20.ogg
出場|しゅつじょう|participation|noun|ja_n3b_vocab_21.ogg
使用|しよう|use|noun|ja_n3b_vocab_22.ogg
乗客|じょうきゃく|passenger|noun|ja_n3b_vocab_23.ogg
上達|じょうたつ|improvement|noun|ja_n3b_vocab_24.ogg
承認|しょうにん|recognition|noun|ja_n3b_vocab_25.ogg
職|しょく|employment|noun|ja_n3b_vocab_26.ogg
食品|しょくひん|foodstuff|noun|ja_n3b_vocab_27.ogg
食物|しょくもつ|food|noun|ja_n3b_vocab_28.ogg
助手|じょしゅ|helper|noun|ja_n3b_vocab_29.ogg
書物|しょもつ|books|noun|ja_n3b_vocab_30.ogg
女優|じょゆう|actress|noun|ja_n3b_vocab_31.ogg
信号|しんごう|traffic lights|noun|ja_n3b_vocab_32.ogg
人工|じんこう|artificial|noun|ja_n3b_vocab_33.ogg
人物|じんぶつ|character|noun|ja_n3b_vocab_34.ogg
親友|しんゆう|close friend|noun|ja_n3b_vocab_35.ogg
心理|しんり|mentality|noun|ja_n3b_vocab_36.ogg
図|ず|figure|noun|ja_n3b_vocab_37.ogg
数字|すうじ|numeral|noun|ja_n3b_vocab_38.ogg
全て|すべて|all|noun|ja_n3b_vocab_39.ogg
角|すみ|corner|noun|ja_n3b_vocab_40.ogg
正|せい|true|noun|ja_n3b_vocab_41.ogg
成人|せいじん|adult|noun|ja_n3b_vocab_42.ogg
青年|せいねん|youth|noun|ja_n3b_vocab_43.ogg
整理|せいり|sorting|noun|ja_n3b_vocab_44.ogg
世間|せけん|world|noun|ja_n3b_vocab_45.ogg
説|せつ|theory|noun|ja_n3b_vocab_46.ogg
愛情|あいじょう|love|noun|ja_n3b_vocab_47.ogg
合図|あいず|sign|noun|ja_n3b_vocab_48.ogg
当てる|あてる|to hit|verb|ja_n3b_vocab_49.ogg
嵐|あらし|storm|noun|ja_n3b_vocab_50.ogg
争う|あらそう|to dispute|verb|ja_n3b_vocab_51.ogg
案|あん|plan|noun|ja_n3b_vocab_52.ogg
案外|あんがい|unexpectedly|adv|ja_n3b_vocab_53.ogg
暗記|あんき|memorization|noun|ja_n3b_vocab_54.ogg
安定|あんてい|stability|noun|ja_n3b_vocab_55.ogg
生き物|いきもの|living thing|noun|ja_n3b_vocab_56.ogg
一時|いちじ|for a time|noun|ja_n3b_vocab_57.ogg
一家|いっか|family|noun|ja_n3b_vocab_58.ogg
一致|いっち|agreement|noun|ja_n3b_vocab_59.ogg
一方|いっぽう|on the other hand|noun|ja_n3b_vocab_60.ogg
居眠り|いねむり|dozing|noun|ja_n3b_vocab_61.ogg
衣服|いふく|clothes|noun|ja_n3b_vocab_62.ogg
以来|いらい|since|noun|ja_n3b_vocab_63.ogg
言わば|いわば|so to speak|adv|ja_n3b_vocab_64.ogg
引退|いんたい|retirement|noun|ja_n3b_vocab_65.ogg
引用|いんよう|quotation|noun|ja_n3b_vocab_66.ogg
魚|うお|fish|noun|ja_n3b_vocab_67.ogg
映す|うつす|to project|verb|ja_n3b_vocab_68.ogg
映る|うつる|to be reflected|verb|ja_n3b_vocab_69.ogg
梅|うめ|plum|noun|ja_n3b_vocab_70.ogg
売れる|うれる|to be sold|verb|ja_n3b_vocab_71.ogg
営業|えいぎょう|business|noun|ja_n3b_vocab_72.ogg
得る|える|to get|verb|ja_n3b_vocab_73.ogg
応援|おうえん|aid|noun|ja_n3b_vocab_74.ogg
収める|おさめる|to store to pay|verb|ja_n3b_vocab_75.ogg
汚染|おせん|pollution|noun|ja_n3b_vocab_76.ogg
恐ろしい|おそろしい|terrible|adj|ja_n3b_vocab_77.ogg
教わる|おそわる|to be taught|verb|ja_n3b_vocab_78.ogg
大人しい|おとなしい|obedient|adj|ja_n3b_vocab_79.ogg
思い出|おもいで|memories|noun|ja_n3b_vocab_80.ogg
主に|おもに|mainly|adv|ja_n3b_vocab_81.ogg
下す|おろす|to lower|verb|ja_n3b_vocab_82.ogg
会員|かいいん|member|noun|ja_n3b_vocab_83.ogg
係|かかり|person in charge|noun|ja_n3b_vocab_84.ogg
学習|がくしゅう|study|noun|ja_n3b_vocab_85.ogg
学問|がくもん|scholarship|noun|ja_n3b_vocab_86.ogg
陰|かげ|shade|noun|ja_n3b_vocab_87.ogg
過去|かこ|past|noun|ja_n3b_vocab_88.ogg
数|かず|number|noun|ja_n3b_vocab_89.ogg
数える|かぞえる|to count|verb|ja_n3b_vocab_90.ogg
片付く|かたづく|to put in order|verb|ja_n3b_vocab_91.ogg
語る|かたる|to talk|verb|ja_n3b_vocab_92.ogg
がっかり|がっかり|feel disappointed|adv|ja_n3b_vocab_93.ogg
雷|かみなり|thunder|noun|ja_n3b_vocab_94.ogg
可愛らしい|かわいらしい|lovely|adj|ja_n3b_vocab_95.ogg
感動|かんどう|being deeply moved|noun|ja_n3b_vocab_96.ogg
関連|かんれん|relation|noun|ja_n3b_vocab_97.ogg
議会|ぎかい|Diet|noun|ja_n3b_vocab_98.ogg
期間|きかん|period|noun|ja_n3b_vocab_99.ogg
議長|ぎちょう|chairman|noun|ja_n3b_vocab_100.ogg
きつい|きつい|tight|adj|ja_n3b_vocab_101.ogg
記入|きにゅう|entry|noun|ja_n3b_vocab_102.ogg
機能|きのう|function|noun|ja_n3b_vocab_103.ogg
気味|きみ|-like|noun|ja_n3b_vocab_104.ogg
球|きゅう|globe|noun|ja_n3b_vocab_105.ogg
吸収|きゅうしゅう|absorption|noun|ja_n3b_vocab_106.ogg
教授|きょうじゅ|teaching|noun|ja_n3b_vocab_107.ogg
強調|きょうちょう|emphasis|noun|ja_n3b_vocab_108.ogg
霧|きり|fog|noun|ja_n3b_vocab_109.ogg
金|きん|gold|noun|ja_n3b_vocab_110.ogg
金額|きんがく|amount of money|noun|ja_n3b_vocab_111.ogg
金庫|きんこ|safe|noun|ja_n3b_vocab_112.ogg
金銭|きんせん|money|noun|ja_n3b_vocab_113.ogg
近代|きんだい|modern times|noun|ja_n3b_vocab_114.ogg
食う|くう|to eat|verb|ja_n3b_vocab_115.ogg
下り|くだり|down-train|noun|ja_n3b_vocab_116.ogg
ぐっすり|ぐっすり|sound asleep|adv|ja_n3b_vocab_117.ogg
悔しい|くやしい|regrettable|adj|ja_n3b_vocab_118.ogg
苦しい|くるしい|tough|adj|ja_n3b_vocab_119.ogg
苦しむ|くるしむ|to suffer|verb|ja_n3b_vocab_120.ogg
加える|くわえる|to append|verb|ja_n3b_vocab_121.ogg
加わる|くわわる|to join in|verb|ja_n3b_vocab_122.ogg
敬意|けいい|respect|noun|ja_n3b_vocab_123.ogg
経営|けいえい|management|noun|ja_n3b_vocab_124.ogg
警告|けいこく|warning|noun|ja_n3b_vocab_125.ogg
計算|けいさん|calculation|noun|ja_n3b_vocab_126.ogg
経由|けいゆ|go by the way|noun|ja_n3b_vocab_127.ogg
けち|けち|stinginess|noun|ja_n3b_vocab_128.ogg
結論|けつろん|conclusion|noun|ja_n3b_vocab_129.ogg
見解|けんかい|opinion|noun|ja_n3b_vocab_130.ogg
現実|げんじつ|reality|noun|ja_n3b_vocab_131.ogg
現状|げんじょう|present condition|noun|ja_n3b_vocab_132.ogg
現代|げんだい|today|noun|ja_n3b_vocab_133.ogg
見当|けんとう|estimate|noun|ja_n3b_vocab_134.ogg
現場|げんば|actual spot|noun|ja_n3b_vocab_135.ogg
高価|こうか|high price|noun|ja_n3b_vocab_136.ogg
交換|こうかん|exchange|noun|ja_n3b_vocab_137.ogg
合計|ごうけい|sum total|noun|ja_n3b_vocab_138.ogg
広告|こうこく|advertisement|noun|ja_n3b_vocab_139.ogg
交際|こうさい|friendship|noun|ja_n3b_vocab_140.ogg
後者|こうしゃ|the latter|noun|ja_n3b_vocab_141.ogg
公正|こうせい|justice|noun|ja_n3b_vocab_142.ogg
強盗|ごうとう|robbery|noun|ja_n3b_vocab_143.ogg
公平|こうへい|fairness|noun|ja_n3b_vocab_144.ogg
語学|ごがく|language study|noun|ja_n3b_vocab_145.ogg
呼吸|こきゅう|breath|noun|ja_n3b_vocab_146.ogg
国語|こくご|national language|noun|ja_n3b_vocab_147.ogg
国家|こっか|state|noun|ja_n3b_vocab_148.ogg
国会|こっかい|National Diet|noun|ja_n3b_vocab_149.ogg
国境|こっきょう|national or state border|noun|ja_n3b_vocab_150.ogg
小屋|こや|hut|noun|ja_n3b_vocab_151.ogg
殺す|ころす|to kill|verb|ja_n3b_vocab_152.ogg
転ぶ|ころぶ|to fall down|verb|ja_n3b_vocab_153.ogg
今回|こんかい|now|noun|ja_n3b_vocab_154.ogg
今後|こんご|from now on|noun|ja_n3b_vocab_155.ogg
差|さ|difference|noun|ja_n3b_vocab_156.ogg
際|さい|on the occasion of|noun|ja_n3b_vocab_157.ogg
最高|さいこう|highest|noun|ja_n3b_vocab_158.ogg
最終|さいしゅう|last|noun|ja_n3b_vocab_159.ogg
最中|さいちゅう|in the middle of|noun|ja_n3b_vocab_160.ogg
幸い|さいわい|fortunately|adv|ja_n3b_vocab_161.ogg
境|さかい|border|noun|ja_n3b_vocab_162.ogg
作業|さぎょう|work|noun|ja_n3b_vocab_163.ogg
作物|さくもつ|produce|noun|ja_n3b_vocab_164.ogg
座席|ざせき|seat|noun|ja_n3b_vocab_165.ogg
札|さつ|bill|noun|ja_n3b_vocab_166.ogg
作曲|さっきょく|composition|noun|ja_n3b_vocab_167.ogg
さっぱり|さっぱり|feeling refreshed|adv|ja_n3b_vocab_168.ogg
万一|まんいち|by some chance|noun|ja_n3b_vocab_169.ogg
味方|みかた|ally|noun|ja_n3b_vocab_170.ogg
見事|みごと|splendid|adv|ja_n3b_vocab_171.ogg
満ちる|みちる|to be full|verb|ja_n3b_vocab_172.ogg
土産|みやげ|souvenir|noun|ja_n3b_vocab_173.ogg
明後日|みょうごにち|day after tomorrow|noun|ja_n3b_vocab_174.ogg
向く|むく|to face|verb|ja_n3b_vocab_175.ogg
無料|むりょう|free|noun|ja_n3b_vocab_176.ogg
名人|めいじん|master|noun|ja_n3b_vocab_177.ogg
目上|めうえ|person of higher status|noun|ja_n3b_vocab_178.ogg
面|めん|face|noun|ja_n3b_vocab_179.ogg
文字|もじ|letter|noun|ja_n3b_vocab_180.ogg
持ち上げる|もちあげる|to raise|verb|ja_n3b_vocab_181.ogg
用いる|もちいる|to use|verb|ja_n3b_vocab_182.ogg
戻す|もどす|to restore|verb|ja_n3b_vocab_183.ogg
物事|ものごと|things|noun|ja_n3b_vocab_184.ogg
やや|やや|a little|adv|ja_n3b_vocab_185.ogg
譲る|ゆずる|to turn over|verb|ja_n3b_vocab_186.ogg
夜明け|よあけ|dawn|noun|ja_n3b_vocab_187.ogg
陽気|ようき|season|noun|ja_n3b_vocab_188.ogg
用心|ようじん|care|noun|ja_n3b_vocab_189.ogg
要素|ようそ|element|noun|ja_n3b_vocab_190.ogg
要点|ようてん|gist|noun|ja_n3b_vocab_191.ogg
予期|よき|expectation|noun|ja_n3b_vocab_192.ogg
止す|よす|to cease|verb|ja_n3b_vocab_193.ogg
夜中|よなか|midnight|noun|ja_n3b_vocab_194.ogg
世の中|よのなか|society|noun|ja_n3b_vocab_195.ogg
予報|よほう|forecast|noun|ja_n3b_vocab_196.ogg
利益|りえき|profits|noun|ja_n3b_vocab_197.ogg
列|れつ|queue|noun|ja_n3b_vocab_198.ogg
連続|れんぞく|consecutive|noun|ja_n3b_vocab_199.ogg
論争|ろんそう|controversy|noun|ja_n3b_vocab_200.ogg
論文|ろんぶん|thesis|noun|ja_n3b_vocab_201.ogg
分かれる|わかれる|to branch off|verb|ja_n3b_vocab_202.ogg
分ける|わける|to divide|verb|ja_n3b_vocab_203.ogg
意地|いじ|disposition|noun|ja_n3b_vocab_204.ogg
衣料|いりょう|clothing|noun|ja_n3b_vocab_205.ogg
欠く|かく|to lack|verb|ja_n3b_vocab_206.ogg
学歴|がくれき|academic background|noun|ja_n3b_vocab_207.ogg
片付け|かたづけ|tidying up|noun|ja_n3b_vocab_208.ogg
機構|きこう|mechanism|noun|ja_n3b_vocab_209.ogg
契機|けいき|opportunity|noun|ja_n3b_vocab_210.ogg
形態|けいたい|form|noun|ja_n3b_vocab_211.ogg
決行|けっこう|doing|noun|ja_n3b_vocab_212.ogg
公演|こうえん|public performance|noun|ja_n3b_vocab_213.ogg
節約|せつやく|economizing|noun|ja_n3b_vocab_214.ogg
前者|ぜんしゃ|the former|noun|ja_n3b_vocab_215.ogg
相続|そうぞく|succession|noun|ja_n3b_vocab_216.ogg
相当|そうとう|considerably|adv|ja_n3b_vocab_217.ogg
そして|そして|and then|conj|ja_n3b_vocab_218.ogg
そっくり|そっくり|the splitting image of|adv|ja_n3b_vocab_219.ogg
そっと|そっと|softly|adv|ja_n3b_vocab_220.ogg
備える|そなえる|to prepare|verb|ja_n3b_vocab_221.ogg
対|たい|pair|noun|ja_n3b_vocab_222.ogg
題|だい|title|noun|ja_n3b_vocab_223.ogg
大会|たいかい|convention|noun|ja_n3b_vocab_224.ogg
大気|たいき|atmosphere|noun|ja_n3b_vocab_225.ogg
代金|だいきん|price|noun|ja_n3b_vocab_226.ogg
大した|たいした|significant|det|ja_n3b_vocab_227.ogg
大戦|たいせん|great war|noun|ja_n3b_vocab_228.ogg
大半|たいはん|most of|noun|ja_n3b_vocab_229.ogg
代表|だいひょう|representative|noun|ja_n3b_vocab_230.ogg
代理|だいり|representation|noun|ja_n3b_vocab_231.ogg
倒す|たおす|to throw down|verb|ja_n3b_vocab_232.ogg
宅|たく|house|noun|ja_n3b_vocab_233.ogg
多少|たしょう|a little|noun|ja_n3b_vocab_234.ogg
立ち上がる|たちあがる|to stand up|verb|ja_n3b_vocab_235.ogg
立場|たちば|standpoint|noun|ja_n3b_vocab_236.ogg
達する|たっする|to reach|verb|ja_n3b_vocab_237.ogg
たっぷり|たっぷり|full|adv|ja_n3b_vocab_238.ogg
度|たび|counter for occurrences|noun|ja_n3b_vocab_239.ogg
偶|たま|even number|adv|ja_n3b_vocab_240.ogg
段|だん|step|noun|ja_n3b_vocab_241.ogg
男子|だんし|young man|noun|ja_n3b_vocab_242.ogg
地下|ちか|basement|noun|ja_n3b_vocab_243.ogg
知事|ちじ|prefectural governor|noun|ja_n3b_vocab_244.ogg
知能|ちのう|intelligence|noun|ja_n3b_vocab_245.ogg
地方|ちほう|area|noun|ja_n3b_vocab_246.ogg
茶|ちゃ|tea|noun|ja_n3b_vocab_247.ogg
中学|ちゅうがく|middle school|noun|ja_n3b_vocab_248.ogg
中古|ちゅうこ|used|noun|ja_n3b_vocab_249.ogg
中止|ちゅうし|suspension|noun|ja_n3b_vocab_250.ogg
中心|ちゅうしん|center|noun|ja_n3b_vocab_251.ogg
長期|ちょうき|long time period|noun|ja_n3b_vocab_252.ogg
調子|ちょうし|condition|noun|ja_n3b_vocab_253.ogg
頂上|ちょうじょう|top|noun|ja_n3b_vocab_254.ogg
直接|ちょくせつ|direct|adv|ja_n3b_vocab_255.ogg
散らす|ちらす|to scatter|verb|ja_n3b_vocab_256.ogg
散る|ちる|to fall|verb|ja_n3b_vocab_257.ogg
通過|つうか|passage through|noun|ja_n3b_vocab_258.ogg
通学|つうがく|commuting to school|noun|ja_n3b_vocab_259.ogg
通勤|つうきん|commuting to work|noun|ja_n3b_vocab_260.ogg
通行|つうこう|passage|noun|ja_n3b_vocab_261.ogg
通信|つうしん|correspondence|noun|ja_n3b_vocab_262.ogg
次ぐ|つぐ|to rank next to|verb|ja_n3b_vocab_263.ogg
出会い|であい|meeting|noun|ja_n3b_vocab_264.ogg
定期|ていき|fixed term|noun|ja_n3b_vocab_265.ogg
停電|ていでん|failure of electricity|noun|ja_n3b_vocab_266.ogg
出来事|できごと|incident happening|noun|ja_n3b_vocab_267.ogg
手品|てじな|conjuring trick|noun|ja_n3b_vocab_268.ogg
手伝い|てつだい|help|noun|ja_n3b_vocab_269.ogg
電子|でんし|electron|noun|ja_n3b_vocab_270.ogg
伝統|でんとう|tradition|noun|ja_n3b_vocab_271.ogg
天然|てんねん|nature|noun|ja_n3b_vocab_272.ogg
問い|とい|question|noun|ja_n3b_vocab_273.ogg
同時|どうじ|simultaneous|noun|ja_n3b_vocab_274.ogg
通り過ぎる|とおりすぎる|to pass|verb|ja_n3b_vocab_275.ogg
退く|どく|to retreat|verb|ja_n3b_vocab_276.ogg
特長|とくちょう|forte|noun|ja_n3b_vocab_277.ogg
解ける|とける|to come untied|verb|ja_n3b_vocab_278.ogg
土地|とち|plot of land|noun|ja_n3b_vocab_279.ogg
飛ばす|とばす|to skip over|verb|ja_n3b_vocab_280.ogg
飛び出す|とびだす|to jump out|verb|ja_n3b_vocab_281.ogg
友|とも|friend|noun|ja_n3b_vocab_282.ogg
取り上げる|とりあげる|to take up|verb|ja_n3b_vocab_283.ogg
取れる|とれる|to come off|verb|ja_n3b_vocab_284.ogg
半ば|なかば|middle|noun|ja_n3b_vocab_285.ogg
生|なま|raw|noun|ja_n3b_vocab_286.ogg
生る|なる|to bear fruit|verb|ja_n3b_vocab_287.ogg
にっこり|にっこり|smile sweetly|adv|ja_n3b_vocab_288.ogg
日本|にっぽん|Japan|noun|ja_n3b_vocab_289.ogg
入場|にゅうじょう|entrance|noun|ja_n3b_vocab_290.ogg
布|ぬの|cloth|noun|ja_n3b_vocab_291.ogg
年間|ねんかん|year|noun|ja_n3b_vocab_292.ogg
年中|ねんじゅう|whole year|noun|ja_n3b_vocab_293.ogg
年代|ねんだい|age|noun|ja_n3b_vocab_294.ogg
野|の|field|noun|ja_n3b_vocab_295.ogg
残り|のこり|remaining|noun|ja_n3b_vocab_296.ogg
乗せる|のせる|to place on|verb|ja_n3b_vocab_297.ogg
除く|のぞく|to remove|verb|ja_n3b_vocab_298.ogg
上る|のぼる|to ascend|verb|ja_n3b_vocab_299.ogg
場|ば|place|noun|ja_n3b_vocab_300.ogg
生える|はえる|to grow|verb|ja_n3b_vocab_301.ogg
外す|はずす|to unfasten|verb|ja_n3b_vocab_302.ogg
外れる|はずれる|to be disconnected|verb|ja_n3b_vocab_303.ogg
発達|はったつ|development|noun|ja_n3b_vocab_304.ogg
ばったり|ばったり|by chance|adv|ja_n3b_vocab_305.ogg
発表|はっぴょう|announcement|noun|ja_n3b_vocab_306.ogg
犯人|はんにん|offender|noun|ja_n3b_vocab_307.ogg
美人|びじん|beautiful person|noun|ja_n3b_vocab_308.ogg
額|ひたい|forehead|noun|ja_n3b_vocab_309.ogg
ぴったり|ぴったり|exactly|adv|ja_n3b_vocab_310.ogg
一言|ひとこと|one word|noun|ja_n3b_vocab_311.ogg
人込み|ひとごみ|crowd of people|noun|ja_n3b_vocab_312.ogg
一人一人|ひとりひとり|one by one|noun|ja_n3b_vocab_313.ogg
表|ひょう|table|noun|ja_n3b_vocab_314.ogg
表現|ひょうげん|expression|noun|ja_n3b_vocab_315.ogg
表情|ひょうじょう|facial expression|noun|ja_n3b_vocab_316.ogg
表面|ひょうめん|surface|noun|ja_n3b_vocab_317.ogg
広める|ひろめる|to broaden|verb|ja_n3b_vocab_318.ogg
便|びん|way|noun|ja_n3b_vocab_319.ogg
深まる|ふかまる|to deepen|verb|ja_n3b_vocab_320.ogg
不幸|ふこう|unhappiness|noun|ja_n3b_vocab_321.ogg
節|ふし|tune|noun|ja_n3b_vocab_322.ogg
無事|ぶじ|safety|noun|ja_n3b_vocab_323.ogg
不思議|ふしぎ|mystery|noun|ja_n3b_vocab_324.ogg
夫人|ふじん|wife|noun|ja_n3b_vocab_325.ogg
不正|ふせい|injustice|noun|ja_n3b_vocab_326.ogg
物価|ぶっか|prices|noun|ja_n3b_vocab_327.ogg
ぶつかる|ぶつかる|to strike|verb|ja_n3b_vocab_328.ogg
ぶつける|ぶつける|to knock|verb|ja_n3b_vocab_329.ogg
不平|ふへい|complaint|noun|ja_n3b_vocab_330.ogg
不利|ふり|disadvantage|noun|ja_n3b_vocab_331.ogg
弁当|べんとう|box lunch|noun|ja_n3b_vocab_332.ogg
法|ほう|Act|noun|ja_n3b_vocab_333.ogg
棒|ぼう|pole|noun|ja_n3b_vocab_334.ogg
方向|ほうこう|direction|noun|ja_n3b_vocab_335.ogg
報告|ほうこく|report|noun|ja_n3b_vocab_336.ogg
他|ほか|other|noun|ja_n3b_vocab_337.ogg
本当|ほんと|truth|noun|ja_n3b_vocab_338.ogg
本人|ほんにん|the person himself|noun|ja_n3b_vocab_339.ogg
本物|ほんもの|genuine article|noun|ja_n3b_vocab_340.ogg
ぼんやり|ぼんやり|dim|adv|ja_n3b_vocab_341.ogg
間|ま|space|noun|ja_n3b_vocab_342.ogg
まあ|まあ|well|adv|ja_n3b_vocab_343.ogg
まさか|まさか|by no means|adv|ja_n3b_vocab_344.ogg
交じる|まじる|to be mixed|verb|ja_n3b_vocab_345.ogg
全く|まったく|really|adv|ja_n3b_vocab_346.ogg
招く|まねく|to invite|verb|ja_n3b_vocab_347.ogg
住|じゅう|dwelling|noun|ja_n3b_vocab_348.ogg
情|じょう|feelings|noun|ja_n3b_vocab_349.ogg
新興|しんこう|rising|noun|ja_n3b_vocab_350.ogg
水洗|すいせん|flushing|noun|ja_n3b_vocab_351.ogg
先行|せんこう|preceding|noun|ja_n3b_vocab_352.ogg
退学|たいがく|dropping out of school|noun|ja_n3b_vocab_353.ogg
高まる|たかまる|to rise|verb|ja_n3b_vocab_354.ogg
強まる|つよまる|to get strong|verb|ja_n3b_vocab_355.ogg
強める|つよめる|to strengthen|verb|ja_n3b_vocab_356.ogg
伝言|でんごん|verbal message|noun|ja_n3b_vocab_357.ogg
問う|とう|to ask|verb|ja_n3b_vocab_358.ogg
倒産|とうさん|bankruptcy|noun|ja_n3b_vocab_359.ogg
当然|とうぜん|obvious|adv|ja_n3b_vocab_360.ogg
図る|はかる|to plot|verb|ja_n3b_vocab_361.ogg
広まる|ひろまる|to spread|verb|ja_n3b_vocab_362.ogg
ほっと|ほっと|feel relieved|adv|ja_n3b_vocab_363.ogg
見掛ける|みかける|to|verb|ja_n3b_vocab_364.ogg
表示|ひょうじ|display|noun|ja_n3b_vocab_365.ogg
酸素|さんそ|oxygen|noun|ja_n3b_vocab_366.ogg
支給|しきゅう|payment|noun|ja_n3b_vocab_367.ogg
刺激|しげき|stimulus|noun|ja_n3b_vocab_368.ogg
資源|しげん|resources|noun|ja_n3b_vocab_369.ogg
支出|ししゅつ|expenditure|noun|ja_n3b_vocab_370.ogg
沈む|しずむ|to sink|verb|ja_n3b_vocab_371.ogg
思想|しそう|thought|noun|ja_n3b_vocab_372.ogg
湿気|しっけ|moisture|noun|ja_n3b_vocab_373.ogg
実施|じっし|enforcement|noun|ja_n3b_vocab_374.ogg
支店|してん|branch store|noun|ja_n3b_vocab_375.ogg
姉妹|しまい|sisters|noun|ja_n3b_vocab_376.ogg
収穫|しゅうかく|harvest|noun|ja_n3b_vocab_377.ogg
宗教|しゅうきょう|religion|noun|ja_n3b_vocab_378.ogg
就職|しゅうしょく|finding employment|noun|ja_n3b_vocab_379.ogg
渋滞|じゅうたい|congestion|noun|ja_n3b_vocab_380.ogg
集中|しゅうちゅう|concentration|noun|ja_n3b_vocab_381.ogg
住民|じゅうみん|inhabitants|noun|ja_n3b_vocab_382.ogg
首相|しゅしょう|Prime Minister|noun|ja_n3b_vocab_383.ogg
出身|しゅっしん|come from|noun|ja_n3b_vocab_384.ogg
首都|しゅと|capital city|noun|ja_n3b_vocab_385.ogg
主婦|しゅふ|housewife|noun|ja_n3b_vocab_386.ogg
需要|じゅよう|demand|noun|ja_n3b_vocab_387.ogg
順|じゅん|order|noun|ja_n3b_vocab_388.ogg
瞬間|しゅんかん|moment|noun|ja_n3b_vocab_389.ogg
順番|じゅんばん|turn|noun|ja_n3b_vocab_390.ogg
章|しょう|chapter|noun|ja_n3b_vocab_391.ogg
正午|しょうご|noon|noun|ja_n3b_vocab_392.ogg
症状|しょうじょう|symptoms|noun|ja_n3b_vocab_393.ogg
上等|じょうとう|first class|noun|ja_n3b_vocab_394.ogg
衝突|しょうとつ|collision|noun|ja_n3b_vocab_395.ogg
賞品|しょうひん|prize|noun|ja_n3b_vocab_396.ogg
証明|しょうめい|proof|noun|ja_n3b_vocab_397.ogg
女王|じょおう|queen|noun|ja_n3b_vocab_398.ogg
食卓|しょくたく|dining table|noun|ja_n3b_vocab_399.ogg
植物|しょくぶつ|plant|noun|ja_n3b_vocab_400.ogg
食欲|しょくよく|appetite|noun|ja_n3b_vocab_401.ogg
食糧|しょくりょう|provisions|noun|ja_n3b_vocab_402.ogg
署名|しょめい|signature|noun|ja_n3b_vocab_403.ogg
処理|しょり|processing|noun|ja_n3b_vocab_404.ogg
尻|しり|buttocks|noun|ja_n3b_vocab_405.ogg
印|しるし|mark|noun|ja_n3b_vocab_406.ogg
神経|しんけい|nerve|noun|ja_n3b_vocab_407.ogg
人種|じんしゅ|race|noun|ja_n3b_vocab_408.ogg
親戚|しんせき|relative|noun|ja_n3b_vocab_409.ogg
心臓|しんぞう|heart|noun|ja_n3b_vocab_410.ogg
身長|しんちょう|height|noun|ja_n3b_vocab_411.ogg
人類|じんるい|mankind|noun|ja_n3b_vocab_412.ogg
巣|す|nest|noun|ja_n3b_vocab_413.ogg
水準|すいじゅん|level|noun|ja_n3b_vocab_414.ogg
睡眠|すいみん|sleep|noun|ja_n3b_vocab_415.ogg
救う|すくう|to rescue from|verb|ja_n3b_vocab_416.ogg
筋|すじ|muscle|noun|ja_n3b_vocab_417.ogg
澄む|すむ|to clear|verb|ja_n3b_vocab_418.ogg
鋭い|するどい|pointed|adj|ja_n3b_vocab_419.ogg
世紀|せいき|century|noun|ja_n3b_vocab_420.ogg
請求|せいきゅう|claim|noun|ja_n3b_vocab_421.ogg
制限|せいげん|restriction|noun|ja_n3b_vocab_422.ogg
成功|せいこう|success|noun|ja_n3b_vocab_423.ogg
成績|せいせき|grade|noun|ja_n3b_vocab_424.ogg
制度|せいど|system|noun|ja_n3b_vocab_425.ogg
製品|せいひん|manufactured goods|noun|ja_n3b_vocab_426.ogg
生命|せいめい|life|noun|ja_n3b_vocab_427.ogg
飽きる|あきる|to get tired of|verb|ja_n3b_vocab_428.ogg
握手|あくしゅ|handshake|noun|ja_n3b_vocab_429.ogg
悪魔|あくま|devil|noun|ja_n3b_vocab_430.ogg
預かる|あずかる|to keep for|verb|ja_n3b_vocab_431.ogg
預ける|あずける|to give into custody|verb|ja_n3b_vocab_432.ogg
汗|あせ|sweat|noun|ja_n3b_vocab_433.ogg
温まる|あたたまる|to warm oneself|verb|ja_n3b_vocab_434.ogg
温める|あたためる|to warm|verb|ja_n3b_vocab_435.ogg
辺り|あたり|vicinity|noun|ja_n3b_vocab_436.ogg
穴|あな|hole|noun|ja_n3b_vocab_437.ogg
油|あぶら|oil|noun|ja_n3b_vocab_438.ogg
泡|あわ|bubble|noun|ja_n3b_vocab_439.ogg
慌てる|あわてる|to become confused|verb|ja_n3b_vocab_440.ogg
哀れ|あわれ|helpless|noun|ja_n3b_vocab_441.ogg
委員|いいん|committee member|noun|ja_n3b_vocab_442.ogg
勢い|いきおい|force|noun|ja_n3b_vocab_443.ogg
板|いた|board|noun|ja_n3b_vocab_444.ogg
抱く|いだく|to hold|verb|ja_n3b_vocab_445.ogg
痛み|いたみ|pain|noun|ja_n3b_vocab_446.ogg
至る|いたる|to come|verb|ja_n3b_vocab_447.ogg
市場|いちば|market|noun|ja_n3b_vocab_448.ogg
一種|いっしゅ|a species|noun|ja_n3b_vocab_449.ogg
一瞬|いっしゅん|a moment|noun|ja_n3b_vocab_450.ogg
一層|いっそう|much more|adv|ja_n3b_vocab_451.ogg
一体|いったい|one object|adv|ja_n3b_vocab_452.ogg
一般|いっぱん|general|noun|ja_n3b_vocab_453.ogg
移動|いどう|migration|noun|ja_n3b_vocab_454.ogg
稲|いね|rice-plant|noun|ja_n3b_vocab_455.ogg
否|いや|no|noun|ja_n3b_vocab_456.ogg
祝い|いわい|celebration|noun|ja_n3b_vocab_457.ogg
祝う|いわう|to congratulate|verb|ja_n3b_vocab_458.ogg
訴える|うったえる|to complain|verb|ja_n3b_vocab_459.ogg
有無|うむ|yes or no|noun|ja_n3b_vocab_460.ogg
埋める|うめる|to bury|verb|ja_n3b_vocab_461.ogg
裏切る|うらぎる|to betray|verb|ja_n3b_vocab_462.ogg
羨ましい|うらやましい|envious|adj|ja_n3b_vocab_463.ogg
永遠|えいえん|eternity|noun|ja_n3b_vocab_464.ogg
餌|えさ|feed|noun|ja_n3b_vocab_465.ogg
延期|えんき|postponement|noun|ja_n3b_vocab_466.ogg
演奏|えんそう|musical performance|noun|ja_n3b_vocab_467.ogg
追い付く|おいつく|to overtake|verb|ja_n3b_vocab_468.ogg
王|おう|king|noun|ja_n3b_vocab_469.ogg
王子|おうじ|prince|noun|ja_n3b_vocab_470.ogg
覆う|おおう|to cover|verb|ja_n3b_vocab_471.ogg
丘|おか|hill|noun|ja_n3b_vocab_472.ogg
沖|おき|open sea|noun|ja_n3b_vocab_473.ogg
幼い|おさない|very young|adj|ja_n3b_vocab_474.ogg
鬼|おに|ogre|noun|ja_n3b_vocab_475.ogg
帯|おび|band|noun|ja_n3b_vocab_476.ogg
溺れる|おぼれる|to be drowned|verb|ja_n3b_vocab_477.ogg
及ぼす|およぼす|to exert|verb|ja_n3b_vocab_478.ogg
音|おん|sound|noun|ja_n3b_vocab_479.ogg
害|がい|harm|noun|ja_n3b_vocab_480.ogg
開始|かいし|start|noun|ja_n3b_vocab_481.ogg
解釈|かいしゃく|explanation|noun|ja_n3b_vocab_482.ogg
飼う|かう|to keep|verb|ja_n3b_vocab_483.ogg
香り|かおり|aroma|noun|ja_n3b_vocab_484.ogg
抱える|かかえる|to hold or carry under or in the arms|verb|ja_n3b_vocab_485.ogg
嗅ぐ|かぐ|to sniff|verb|ja_n3b_vocab_486.ogg
拡大|かくだい|magnification|noun|ja_n3b_vocab_487.ogg
加減|かげん|adjustment|noun|ja_n3b_vocab_488.ogg
籠|かご|basket|noun|ja_n3b_vocab_489.ogg
囲む|かこむ|to surround|verb|ja_n3b_vocab_490.ogg
火災|かさい|conflagration|noun|ja_n3b_vocab_491.ogg
飾り|かざり|decoration|noun|ja_n3b_vocab_492.ogg
稼ぐ|かせぐ|to earn income|verb|ja_n3b_vocab_493.ogg
刀|かたな|sword|noun|ja_n3b_vocab_494.ogg
活気|かっき|vigor|noun|ja_n3b_vocab_495.ogg
活動|かつどう|action|noun|ja_n3b_vocab_496.ogg
活用|かつよう|conjugation|noun|ja_n3b_vocab_497.ogg
仮定|かてい|assumption|noun|ja_n3b_vocab_498.ogg
株|かぶ|stock|noun|ja_n3b_vocab_499.ogg
    """.trimIndent().lines().map { line ->
        val p = line.split('|')
        ScopeWord(p[0], p[1], p[2], p[3], p[4])
    }

    val japaneseN3ExtensionUnits: List<UnitPayload> by lazy {
        val all = WORDS
        listOf(
            unit(id = 52, courseId = 2, title = "Unit 21: Japanese N3 Vocabulary III", description = "Community, science and everyday life at N3 level", orderIndex = 20) {
            lesson(id = 13600, title = "Vocabulary: 作法 - 自殺", orderIndex = 0)
            lesson(id = 13601, title = "Vocabulary: 事情 - 資本", orderIndex = 1)
            lesson(id = 13602, title = "Vocabulary: 霜 - 乗客", orderIndex = 2)
            lesson(id = 13603, title = "Vocabulary: 上達 - 女優", orderIndex = 3)
            lesson(id = 13604, title = "Vocabulary: 信号 - 全て", orderIndex = 4)
            lesson(id = 13605, title = "Vocabulary: 角 - 愛情", orderIndex = 5)
            lesson(id = 13606, title = "Vocabulary: 合図 - 安定", orderIndex = 6)
            lesson(id = 13607, title = "Vocabulary: 生き物 - 以来", orderIndex = 7)
            lesson(id = 13608, title = "Vocabulary: 言わば - 売れる", orderIndex = 8)
            lesson(id = 13609, title = "Vocabulary: 営業 - 大人しい", orderIndex = 9)
            lesson(id = 13610, title = "Vocabulary: 思い出 - 陰", orderIndex = 10)
            lesson(id = 13611, title = "Vocabulary: 過去 - 可愛らしい", orderIndex = 11)
            lesson(id = 13612, title = "Vocabulary: 感動 - 機能", orderIndex = 12)
            lesson(id = 13613, title = "Vocabulary: 気味 - 金額", orderIndex = 13)
            lesson(id = 13614, title = "Vocabulary: 金庫 - 苦しい", orderIndex = 14)
            lesson(id = 13615, title = "Vocabulary: 苦しむ - 経由", orderIndex = 15)
            lesson(id = 13616, title = "Vocabulary: けち - 現場", orderIndex = 16)
            lesson(id = 13617, title = "Vocabulary: 高価 - 強盗", orderIndex = 17)
            lesson(id = 13618, title = "Vocabulary: 公平 - 小屋", orderIndex = 18)
            lesson(id = 13619, title = "Vocabulary: 殺す - 最終", orderIndex = 19)
            lesson(id = 13620, title = "Vocabulary: 最中 - 作曲", orderIndex = 20)
            lesson(id = 13621, title = "Vocabulary: さっぱり - 向く", orderIndex = 21)
            lesson(id = 13622, title = "Vocabulary: 無料 - 戻す", orderIndex = 22)
            lesson(id = 13623, title = "Vocabulary: 物事 - 要点", orderIndex = 23)
            lesson(id = 13624, title = "Vocabulary: 予期 - 連続", orderIndex = 24)
            lesson(id = 13625, title = "Vocabulary: 論争 - 学歴", orderIndex = 25)
            lesson(id = 13626, title = "Vocabulary: 片付け - 前者", orderIndex = 26)
            lesson(id = 13627, title = "Vocabulary: 相続 - 題", orderIndex = 27)
            lesson(id = 13628, title = "Vocabulary: 大会 - 代理", orderIndex = 28)
            lesson(id = 13629, title = "Vocabulary: 倒す - 度", orderIndex = 29)
            lesson(id = 13630, title = "Vocabulary: 偶 - 中古", orderIndex = 30)
            lesson(id = 13631, title = "Reading: ボランティア活動", orderIndex = 31)
            challenge(id = 570000000, lessonId = 13600, type = ChallengeType.INTRO, question = "manners", orderIndex = 0) {
                option(id = 1701000000, text = "作法", romaji = "さほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_0.ogg")
            }
            challenge(id = 570000001, lessonId = 13600, type = ChallengeType.INTRO, question = "to cool", orderIndex = 1) {
                option(id = 1701000001, text = "冷ます", romaji = "さます", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_1.ogg")
            }
            challenge(id = 570000002, lessonId = 13600, type = ChallengeType.INTRO, question = "to become cool", orderIndex = 2) {
                option(id = 1701000002, text = "冷める", romaji = "さめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_2.ogg")
            }
            challenge(id = 570000003, lessonId = 13600, type = ChallengeType.INTRO, question = "left and right", orderIndex = 3) {
                option(id = 1701000003, text = "左右", romaji = "さゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_3.ogg")
            }
            challenge(id = 570000004, lessonId = 13600, type = ChallengeType.INTRO, question = "to leave", orderIndex = 4) {
                option(id = 1701000004, text = "去る", romaji = "さる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_4.ogg")
            }
            challenge(id = 570000005, lessonId = 13600, type = ChallengeType.INTRO, question = "reference", orderIndex = 5) {
                option(id = 1701000005, text = "参考", romaji = "さんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_5.ogg")
            }
            challenge(id = 570000006, lessonId = 13600, type = ChallengeType.INTRO, question = "time", orderIndex = 6) {
                option(id = 1701000006, text = "時期", romaji = "じき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_6.ogg")
            }
            challenge(id = 570000007, lessonId = 13600, type = ChallengeType.INTRO, question = "suicide", orderIndex = 7) {
                option(id = 1701000007, text = "自殺", romaji = "じさつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_7.ogg")
            }
            challenge(id = 570000008, lessonId = 13600, type = ChallengeType.SELECT, question = "Which word means 'manners'?", orderIndex = 8) {
                option(id = 1701000008, text = "作法", romaji = "さほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_0.ogg")
                option(id = 1701000009, text = "冷ます", romaji = "さます", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_1.ogg")
                option(id = 1701000010, text = "冷める", romaji = "さめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_2.ogg")
            }
            challenge(id = 570000009, lessonId = 13600, type = ChallengeType.SELECT, question = "Which word means 'to cool'?", orderIndex = 9) {
                option(id = 1701000011, text = "作法", romaji = "さほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_0.ogg")
                option(id = 1701000012, text = "冷ます", romaji = "さます", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_1.ogg")
                option(id = 1701000013, text = "冷める", romaji = "さめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_2.ogg")
            }
            challenge(id = 570000010, lessonId = 13600, type = ChallengeType.SELECT, question = "Which word means 'to become cool'?", orderIndex = 10) {
                option(id = 1701000014, text = "作法", romaji = "さほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_0.ogg")
                option(id = 1701000015, text = "冷ます", romaji = "さます", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_1.ogg")
                option(id = 1701000016, text = "冷める", romaji = "さめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_2.ogg")
            }
            challenge(id = 570000011, lessonId = 13600, type = ChallengeType.SELECT, question = "Which word means 'left and right'?", orderIndex = 11) {
                option(id = 1701000017, text = "作法", romaji = "さほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_0.ogg")
                option(id = 1701000018, text = "冷ます", romaji = "さます", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_1.ogg")
                option(id = 1701000019, text = "左右", romaji = "さゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_3.ogg")
            }
            challenge(id = 570000012, lessonId = 13600, type = ChallengeType.SELECT, question = "Which word means 'to leave'?", orderIndex = 12) {
                option(id = 1701000020, text = "作法", romaji = "さほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_0.ogg")
                option(id = 1701000021, text = "冷ます", romaji = "さます", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_1.ogg")
                option(id = 1701000022, text = "去る", romaji = "さる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_4.ogg")
            }
            challenge(id = 570000013, lessonId = 13600, type = ChallengeType.SELECT, question = "Which word means 'reference'?", orderIndex = 13) {
                option(id = 1701000023, text = "作法", romaji = "さほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_0.ogg")
                option(id = 1701000024, text = "冷ます", romaji = "さます", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_1.ogg")
                option(id = 1701000025, text = "参考", romaji = "さんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_5.ogg")
            }
            challenge(id = 570000014, lessonId = 13600, type = ChallengeType.SELECT, question = "Which word means 'time'?", orderIndex = 14) {
                option(id = 1701000026, text = "作法", romaji = "さほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_0.ogg")
                option(id = 1701000027, text = "冷ます", romaji = "さます", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_1.ogg")
                option(id = 1701000028, text = "時期", romaji = "じき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_6.ogg")
            }
            challenge(id = 570000015, lessonId = 13600, type = ChallengeType.SELECT, question = "Which word means 'suicide'?", orderIndex = 15) {
                option(id = 1701000029, text = "作法", romaji = "さほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_0.ogg")
                option(id = 1701000030, text = "冷ます", romaji = "さます", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_1.ogg")
                option(id = 1701000031, text = "自殺", romaji = "じさつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_7.ogg")
            }
            challenge(id = 570000016, lessonId = 13601, type = ChallengeType.INTRO, question = "circumstances", orderIndex = 0) {
                option(id = 1701000032, text = "事情", romaji = "じじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_8.ogg")
            }
            challenge(id = 570000017, lessonId = 13601, type = ChallengeType.INTRO, question = "intimate", orderIndex = 1) {
                option(id = 1701000033, text = "親しい", romaji = "したしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_9.ogg")
            }
            challenge(id = 570000018, lessonId = 13601, type = ChallengeType.INTRO, question = "unemployment", orderIndex = 2) {
                option(id = 1701000034, text = "失業", romaji = "しつぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_10.ogg")
            }
            challenge(id = 570000019, lessonId = 13601, type = ChallengeType.INTRO, question = "implementation", orderIndex = 3) {
                option(id = 1701000035, text = "実現", romaji = "じつげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_11.ogg")
            }
            challenge(id = 570000020, lessonId = 13601, type = ChallengeType.INTRO, question = "patiently", orderIndex = 4) {
                option(id = 1701000036, text = "じっと", romaji = "じっと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_12.ogg")
            }
            challenge(id = 570000021, lessonId = 13601, type = ChallengeType.INTRO, question = "disappointment", orderIndex = 5) {
                option(id = 1701000037, text = "失望", romaji = "しつぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_13.ogg")
            }
            challenge(id = 570000022, lessonId = 13601, type = ChallengeType.INTRO, question = "ability", orderIndex = 6) {
                option(id = 1701000038, text = "実力", romaji = "じつりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_14.ogg")
            }
            challenge(id = 570000023, lessonId = 13601, type = ChallengeType.INTRO, question = "funds", orderIndex = 7) {
                option(id = 1701000039, text = "資本", romaji = "しほん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_15.ogg")
            }
            challenge(id = 570000024, lessonId = 13601, type = ChallengeType.SELECT, question = "Which word means 'circumstances'?", orderIndex = 8) {
                option(id = 1701000040, text = "事情", romaji = "じじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_8.ogg")
                option(id = 1701000041, text = "失業", romaji = "しつぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_10.ogg")
                option(id = 1701000042, text = "親しい", romaji = "したしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_9.ogg")
            }
            challenge(id = 570000025, lessonId = 13601, type = ChallengeType.SELECT, question = "Which word means 'intimate'?", orderIndex = 9) {
                option(id = 1701000043, text = "事情", romaji = "じじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_8.ogg")
                option(id = 1701000044, text = "失業", romaji = "しつぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_10.ogg")
                option(id = 1701000045, text = "親しい", romaji = "したしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_9.ogg")
            }
            challenge(id = 570000026, lessonId = 13601, type = ChallengeType.SELECT, question = "Which word means 'unemployment'?", orderIndex = 10) {
                option(id = 1701000046, text = "事情", romaji = "じじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_8.ogg")
                option(id = 1701000047, text = "失業", romaji = "しつぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_10.ogg")
                option(id = 1701000048, text = "親しい", romaji = "したしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_9.ogg")
            }
            challenge(id = 570000027, lessonId = 13601, type = ChallengeType.SELECT, question = "Which word means 'implementation'?", orderIndex = 11) {
                option(id = 1701000049, text = "事情", romaji = "じじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_8.ogg")
                option(id = 1701000050, text = "実現", romaji = "じつげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_11.ogg")
                option(id = 1701000051, text = "親しい", romaji = "したしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_9.ogg")
            }
            challenge(id = 570000028, lessonId = 13601, type = ChallengeType.SELECT, question = "Which word means 'patiently'?", orderIndex = 12) {
                option(id = 1701000052, text = "じっと", romaji = "じっと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_12.ogg")
                option(id = 1701000053, text = "事情", romaji = "じじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_8.ogg")
                option(id = 1701000054, text = "親しい", romaji = "したしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_9.ogg")
            }
            challenge(id = 570000029, lessonId = 13601, type = ChallengeType.SELECT, question = "Which word means 'disappointment'?", orderIndex = 13) {
                option(id = 1701000055, text = "事情", romaji = "じじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_8.ogg")
                option(id = 1701000056, text = "失望", romaji = "しつぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_13.ogg")
                option(id = 1701000057, text = "親しい", romaji = "したしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_9.ogg")
            }
            challenge(id = 570000030, lessonId = 13601, type = ChallengeType.SELECT, question = "Which word means 'ability'?", orderIndex = 14) {
                option(id = 1701000058, text = "事情", romaji = "じじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_8.ogg")
                option(id = 1701000059, text = "実力", romaji = "じつりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_14.ogg")
                option(id = 1701000060, text = "親しい", romaji = "したしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_9.ogg")
            }
            challenge(id = 570000031, lessonId = 13601, type = ChallengeType.SELECT, question = "Which word means 'funds'?", orderIndex = 15) {
                option(id = 1701000061, text = "事情", romaji = "じじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_8.ogg")
                option(id = 1701000062, text = "親しい", romaji = "したしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_9.ogg")
                option(id = 1701000063, text = "資本", romaji = "しほん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_15.ogg")
            }
            challenge(id = 570000032, lessonId = 13602, type = ChallengeType.INTRO, question = "frost", orderIndex = 0) {
                option(id = 1701000064, text = "霜", romaji = "しも", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_16.ogg")
            }
            challenge(id = 570000033, lessonId = 13602, type = ChallengeType.INTRO, question = "week", orderIndex = 1) {
                option(id = 1701000065, text = "週", romaji = "しゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_17.ogg")
            }
            challenge(id = 570000034, lessonId = 13602, type = ChallengeType.INTRO, question = "amendment", orderIndex = 2) {
                option(id = 1701000066, text = "修正", romaji = "しゅうせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_18.ogg")
            }
            challenge(id = 570000035, lessonId = 13602, type = ChallengeType.INTRO, question = "resident", orderIndex = 3) {
                option(id = 1701000067, text = "住宅", romaji = "じゅうたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_19.ogg")
            }
            challenge(id = 570000036, lessonId = 13602, type = ChallengeType.INTRO, question = "means", orderIndex = 4) {
                option(id = 1701000068, text = "手段", romaji = "しゅだん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_20.ogg")
            }
            challenge(id = 570000037, lessonId = 13602, type = ChallengeType.INTRO, question = "participation", orderIndex = 5) {
                option(id = 1701000069, text = "出場", romaji = "しゅつじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_21.ogg")
            }
            challenge(id = 570000038, lessonId = 13602, type = ChallengeType.INTRO, question = "use", orderIndex = 6) {
                option(id = 1701000070, text = "使用", romaji = "しよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_22.ogg")
            }
            challenge(id = 570000039, lessonId = 13602, type = ChallengeType.INTRO, question = "passenger", orderIndex = 7) {
                option(id = 1701000071, text = "乗客", romaji = "じょうきゃく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_23.ogg")
            }
            challenge(id = 570000040, lessonId = 13602, type = ChallengeType.SELECT, question = "Which word means 'frost'?", orderIndex = 8) {
                option(id = 1701000072, text = "修正", romaji = "しゅうせい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_18.ogg")
                option(id = 1701000073, text = "週", romaji = "しゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_17.ogg")
                option(id = 1701000074, text = "霜", romaji = "しも", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_16.ogg")
            }
            challenge(id = 570000041, lessonId = 13602, type = ChallengeType.SELECT, question = "Which word means 'week'?", orderIndex = 9) {
                option(id = 1701000075, text = "修正", romaji = "しゅうせい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_18.ogg")
                option(id = 1701000076, text = "週", romaji = "しゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_17.ogg")
                option(id = 1701000077, text = "霜", romaji = "しも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_16.ogg")
            }
            challenge(id = 570000042, lessonId = 13602, type = ChallengeType.SELECT, question = "Which word means 'amendment'?", orderIndex = 10) {
                option(id = 1701000078, text = "修正", romaji = "しゅうせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_18.ogg")
                option(id = 1701000079, text = "週", romaji = "しゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_17.ogg")
                option(id = 1701000080, text = "霜", romaji = "しも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_16.ogg")
            }
            challenge(id = 570000043, lessonId = 13602, type = ChallengeType.SELECT, question = "Which word means 'resident'?", orderIndex = 11) {
                option(id = 1701000081, text = "住宅", romaji = "じゅうたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_19.ogg")
                option(id = 1701000082, text = "週", romaji = "しゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_17.ogg")
                option(id = 1701000083, text = "霜", romaji = "しも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_16.ogg")
            }
            challenge(id = 570000044, lessonId = 13602, type = ChallengeType.SELECT, question = "Which word means 'means'?", orderIndex = 12) {
                option(id = 1701000084, text = "手段", romaji = "しゅだん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_20.ogg")
                option(id = 1701000085, text = "週", romaji = "しゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_17.ogg")
                option(id = 1701000086, text = "霜", romaji = "しも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_16.ogg")
            }
            challenge(id = 570000045, lessonId = 13602, type = ChallengeType.SELECT, question = "Which word means 'participation'?", orderIndex = 13) {
                option(id = 1701000087, text = "出場", romaji = "しゅつじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_21.ogg")
                option(id = 1701000088, text = "週", romaji = "しゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_17.ogg")
                option(id = 1701000089, text = "霜", romaji = "しも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_16.ogg")
            }
            challenge(id = 570000046, lessonId = 13602, type = ChallengeType.SELECT, question = "Which word means 'use'?", orderIndex = 14) {
                option(id = 1701000090, text = "使用", romaji = "しよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_22.ogg")
                option(id = 1701000091, text = "週", romaji = "しゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_17.ogg")
                option(id = 1701000092, text = "霜", romaji = "しも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_16.ogg")
            }
            challenge(id = 570000047, lessonId = 13602, type = ChallengeType.SELECT, question = "Which word means 'passenger'?", orderIndex = 15) {
                option(id = 1701000093, text = "乗客", romaji = "じょうきゃく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_23.ogg")
                option(id = 1701000094, text = "週", romaji = "しゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_17.ogg")
                option(id = 1701000095, text = "霜", romaji = "しも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_16.ogg")
            }
            challenge(id = 570000048, lessonId = 13603, type = ChallengeType.INTRO, question = "improvement", orderIndex = 0) {
                option(id = 1701000096, text = "上達", romaji = "じょうたつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_24.ogg")
            }
            challenge(id = 570000049, lessonId = 13603, type = ChallengeType.INTRO, question = "recognition", orderIndex = 1) {
                option(id = 1701000097, text = "承認", romaji = "しょうにん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_25.ogg")
            }
            challenge(id = 570000050, lessonId = 13603, type = ChallengeType.INTRO, question = "employment", orderIndex = 2) {
                option(id = 1701000098, text = "職", romaji = "しょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_26.ogg")
            }
            challenge(id = 570000051, lessonId = 13603, type = ChallengeType.INTRO, question = "foodstuff", orderIndex = 3) {
                option(id = 1701000099, text = "食品", romaji = "しょくひん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_27.ogg")
            }
            challenge(id = 570000052, lessonId = 13603, type = ChallengeType.INTRO, question = "food", orderIndex = 4) {
                option(id = 1701000100, text = "食物", romaji = "しょくもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_28.ogg")
            }
            challenge(id = 570000053, lessonId = 13603, type = ChallengeType.INTRO, question = "helper", orderIndex = 5) {
                option(id = 1701000101, text = "助手", romaji = "じょしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_29.ogg")
            }
            challenge(id = 570000054, lessonId = 13603, type = ChallengeType.INTRO, question = "books", orderIndex = 6) {
                option(id = 1701000102, text = "書物", romaji = "しょもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_30.ogg")
            }
            challenge(id = 570000055, lessonId = 13603, type = ChallengeType.INTRO, question = "actress", orderIndex = 7) {
                option(id = 1701000103, text = "女優", romaji = "じょゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_31.ogg")
            }
            challenge(id = 570000056, lessonId = 13603, type = ChallengeType.SELECT, question = "Which word means 'improvement'?", orderIndex = 8) {
                option(id = 1701000104, text = "上達", romaji = "じょうたつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_24.ogg")
                option(id = 1701000105, text = "承認", romaji = "しょうにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_25.ogg")
                option(id = 1701000106, text = "職", romaji = "しょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_26.ogg")
            }
            challenge(id = 570000057, lessonId = 13603, type = ChallengeType.SELECT, question = "Which word means 'recognition'?", orderIndex = 9) {
                option(id = 1701000107, text = "上達", romaji = "じょうたつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_24.ogg")
                option(id = 1701000108, text = "承認", romaji = "しょうにん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_25.ogg")
                option(id = 1701000109, text = "職", romaji = "しょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_26.ogg")
            }
            challenge(id = 570000058, lessonId = 13603, type = ChallengeType.SELECT, question = "Which word means 'employment'?", orderIndex = 10) {
                option(id = 1701000110, text = "上達", romaji = "じょうたつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_24.ogg")
                option(id = 1701000111, text = "承認", romaji = "しょうにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_25.ogg")
                option(id = 1701000112, text = "職", romaji = "しょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_26.ogg")
            }
            challenge(id = 570000059, lessonId = 13603, type = ChallengeType.SELECT, question = "Which word means 'foodstuff'?", orderIndex = 11) {
                option(id = 1701000113, text = "上達", romaji = "じょうたつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_24.ogg")
                option(id = 1701000114, text = "承認", romaji = "しょうにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_25.ogg")
                option(id = 1701000115, text = "食品", romaji = "しょくひん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_27.ogg")
            }
            challenge(id = 570000060, lessonId = 13603, type = ChallengeType.SELECT, question = "Which word means 'food'?", orderIndex = 12) {
                option(id = 1701000116, text = "上達", romaji = "じょうたつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_24.ogg")
                option(id = 1701000117, text = "承認", romaji = "しょうにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_25.ogg")
                option(id = 1701000118, text = "食物", romaji = "しょくもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_28.ogg")
            }
            challenge(id = 570000061, lessonId = 13603, type = ChallengeType.SELECT, question = "Which word means 'helper'?", orderIndex = 13) {
                option(id = 1701000119, text = "上達", romaji = "じょうたつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_24.ogg")
                option(id = 1701000120, text = "助手", romaji = "じょしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_29.ogg")
                option(id = 1701000121, text = "承認", romaji = "しょうにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_25.ogg")
            }
            challenge(id = 570000062, lessonId = 13603, type = ChallengeType.SELECT, question = "Which word means 'books'?", orderIndex = 14) {
                option(id = 1701000122, text = "上達", romaji = "じょうたつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_24.ogg")
                option(id = 1701000123, text = "承認", romaji = "しょうにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_25.ogg")
                option(id = 1701000124, text = "書物", romaji = "しょもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_30.ogg")
            }
            challenge(id = 570000063, lessonId = 13603, type = ChallengeType.SELECT, question = "Which word means 'actress'?", orderIndex = 15) {
                option(id = 1701000125, text = "上達", romaji = "じょうたつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_24.ogg")
                option(id = 1701000126, text = "女優", romaji = "じょゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_31.ogg")
                option(id = 1701000127, text = "承認", romaji = "しょうにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_25.ogg")
            }
            challenge(id = 570000064, lessonId = 13604, type = ChallengeType.INTRO, question = "traffic lights", orderIndex = 0) {
                option(id = 1701000128, text = "信号", romaji = "しんごう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_32.ogg")
            }
            challenge(id = 570000065, lessonId = 13604, type = ChallengeType.INTRO, question = "artificial", orderIndex = 1) {
                option(id = 1701000129, text = "人工", romaji = "じんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_33.ogg")
            }
            challenge(id = 570000066, lessonId = 13604, type = ChallengeType.INTRO, question = "character", orderIndex = 2) {
                option(id = 1701000130, text = "人物", romaji = "じんぶつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_34.ogg")
            }
            challenge(id = 570000067, lessonId = 13604, type = ChallengeType.INTRO, question = "close friend", orderIndex = 3) {
                option(id = 1701000131, text = "親友", romaji = "しんゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_35.ogg")
            }
            challenge(id = 570000068, lessonId = 13604, type = ChallengeType.INTRO, question = "mentality", orderIndex = 4) {
                option(id = 1701000132, text = "心理", romaji = "しんり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_36.ogg")
            }
            challenge(id = 570000069, lessonId = 13604, type = ChallengeType.INTRO, question = "figure", orderIndex = 5) {
                option(id = 1701000133, text = "図", romaji = "ず", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_37.ogg")
            }
            challenge(id = 570000070, lessonId = 13604, type = ChallengeType.INTRO, question = "numeral", orderIndex = 6) {
                option(id = 1701000134, text = "数字", romaji = "すうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_38.ogg")
            }
            challenge(id = 570000071, lessonId = 13604, type = ChallengeType.INTRO, question = "all", orderIndex = 7) {
                option(id = 1701000135, text = "全て", romaji = "すべて", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_39.ogg")
            }
            challenge(id = 570000072, lessonId = 13604, type = ChallengeType.SELECT, question = "Which word means 'traffic lights'?", orderIndex = 8) {
                option(id = 1701000136, text = "人工", romaji = "じんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_33.ogg")
                option(id = 1701000137, text = "人物", romaji = "じんぶつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_34.ogg")
                option(id = 1701000138, text = "信号", romaji = "しんごう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_32.ogg")
            }
            challenge(id = 570000073, lessonId = 13604, type = ChallengeType.SELECT, question = "Which word means 'artificial'?", orderIndex = 9) {
                option(id = 1701000139, text = "人工", romaji = "じんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_33.ogg")
                option(id = 1701000140, text = "人物", romaji = "じんぶつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_34.ogg")
                option(id = 1701000141, text = "信号", romaji = "しんごう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_32.ogg")
            }
            challenge(id = 570000074, lessonId = 13604, type = ChallengeType.SELECT, question = "Which word means 'character'?", orderIndex = 10) {
                option(id = 1701000142, text = "人工", romaji = "じんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_33.ogg")
                option(id = 1701000143, text = "人物", romaji = "じんぶつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_34.ogg")
                option(id = 1701000144, text = "信号", romaji = "しんごう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_32.ogg")
            }
            challenge(id = 570000075, lessonId = 13604, type = ChallengeType.SELECT, question = "Which word means 'close friend'?", orderIndex = 11) {
                option(id = 1701000145, text = "人工", romaji = "じんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_33.ogg")
                option(id = 1701000146, text = "信号", romaji = "しんごう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_32.ogg")
                option(id = 1701000147, text = "親友", romaji = "しんゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_35.ogg")
            }
            challenge(id = 570000076, lessonId = 13604, type = ChallengeType.SELECT, question = "Which word means 'mentality'?", orderIndex = 12) {
                option(id = 1701000148, text = "人工", romaji = "じんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_33.ogg")
                option(id = 1701000149, text = "信号", romaji = "しんごう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_32.ogg")
                option(id = 1701000150, text = "心理", romaji = "しんり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_36.ogg")
            }
            challenge(id = 570000077, lessonId = 13604, type = ChallengeType.SELECT, question = "Which word means 'figure'?", orderIndex = 13) {
                option(id = 1701000151, text = "人工", romaji = "じんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_33.ogg")
                option(id = 1701000152, text = "信号", romaji = "しんごう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_32.ogg")
                option(id = 1701000153, text = "図", romaji = "ず", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_37.ogg")
            }
            challenge(id = 570000078, lessonId = 13604, type = ChallengeType.SELECT, question = "Which word means 'numeral'?", orderIndex = 14) {
                option(id = 1701000154, text = "人工", romaji = "じんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_33.ogg")
                option(id = 1701000155, text = "信号", romaji = "しんごう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_32.ogg")
                option(id = 1701000156, text = "数字", romaji = "すうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_38.ogg")
            }
            challenge(id = 570000079, lessonId = 13604, type = ChallengeType.SELECT, question = "Which word means 'all'?", orderIndex = 15) {
                option(id = 1701000157, text = "人工", romaji = "じんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_33.ogg")
                option(id = 1701000158, text = "信号", romaji = "しんごう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_32.ogg")
                option(id = 1701000159, text = "全て", romaji = "すべて", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_39.ogg")
            }
            challenge(id = 570000080, lessonId = 13605, type = ChallengeType.INTRO, question = "corner", orderIndex = 0) {
                option(id = 1701000160, text = "角", romaji = "すみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_40.ogg")
            }
            challenge(id = 570000081, lessonId = 13605, type = ChallengeType.INTRO, question = "true", orderIndex = 1) {
                option(id = 1701000161, text = "正", romaji = "せい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_41.ogg")
            }
            challenge(id = 570000082, lessonId = 13605, type = ChallengeType.INTRO, question = "adult", orderIndex = 2) {
                option(id = 1701000162, text = "成人", romaji = "せいじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_42.ogg")
            }
            challenge(id = 570000083, lessonId = 13605, type = ChallengeType.INTRO, question = "youth", orderIndex = 3) {
                option(id = 1701000163, text = "青年", romaji = "せいねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_43.ogg")
            }
            challenge(id = 570000084, lessonId = 13605, type = ChallengeType.INTRO, question = "sorting", orderIndex = 4) {
                option(id = 1701000164, text = "整理", romaji = "せいり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_44.ogg")
            }
            challenge(id = 570000085, lessonId = 13605, type = ChallengeType.INTRO, question = "world", orderIndex = 5) {
                option(id = 1701000165, text = "世間", romaji = "せけん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_45.ogg")
            }
            challenge(id = 570000086, lessonId = 13605, type = ChallengeType.INTRO, question = "theory", orderIndex = 6) {
                option(id = 1701000166, text = "説", romaji = "せつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_46.ogg")
            }
            challenge(id = 570000087, lessonId = 13605, type = ChallengeType.INTRO, question = "love", orderIndex = 7) {
                option(id = 1701000167, text = "愛情", romaji = "あいじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_47.ogg")
            }
            challenge(id = 570000088, lessonId = 13605, type = ChallengeType.SELECT, question = "Which word means 'corner'?", orderIndex = 8) {
                option(id = 1701000168, text = "成人", romaji = "せいじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_42.ogg")
                option(id = 1701000169, text = "正", romaji = "せい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_41.ogg")
                option(id = 1701000170, text = "角", romaji = "すみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_40.ogg")
            }
            challenge(id = 570000089, lessonId = 13605, type = ChallengeType.SELECT, question = "Which word means 'true'?", orderIndex = 9) {
                option(id = 1701000171, text = "成人", romaji = "せいじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_42.ogg")
                option(id = 1701000172, text = "正", romaji = "せい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_41.ogg")
                option(id = 1701000173, text = "角", romaji = "すみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_40.ogg")
            }
            challenge(id = 570000090, lessonId = 13605, type = ChallengeType.SELECT, question = "Which word means 'adult'?", orderIndex = 10) {
                option(id = 1701000174, text = "成人", romaji = "せいじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_42.ogg")
                option(id = 1701000175, text = "正", romaji = "せい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_41.ogg")
                option(id = 1701000176, text = "角", romaji = "すみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_40.ogg")
            }
            challenge(id = 570000091, lessonId = 13605, type = ChallengeType.SELECT, question = "Which word means 'youth'?", orderIndex = 11) {
                option(id = 1701000177, text = "正", romaji = "せい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_41.ogg")
                option(id = 1701000178, text = "角", romaji = "すみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_40.ogg")
                option(id = 1701000179, text = "青年", romaji = "せいねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_43.ogg")
            }
            challenge(id = 570000092, lessonId = 13605, type = ChallengeType.SELECT, question = "Which word means 'sorting'?", orderIndex = 12) {
                option(id = 1701000180, text = "整理", romaji = "せいり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_44.ogg")
                option(id = 1701000181, text = "正", romaji = "せい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_41.ogg")
                option(id = 1701000182, text = "角", romaji = "すみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_40.ogg")
            }
            challenge(id = 570000093, lessonId = 13605, type = ChallengeType.SELECT, question = "Which word means 'world'?", orderIndex = 13) {
                option(id = 1701000183, text = "世間", romaji = "せけん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_45.ogg")
                option(id = 1701000184, text = "正", romaji = "せい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_41.ogg")
                option(id = 1701000185, text = "角", romaji = "すみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_40.ogg")
            }
            challenge(id = 570000094, lessonId = 13605, type = ChallengeType.SELECT, question = "Which word means 'theory'?", orderIndex = 14) {
                option(id = 1701000186, text = "正", romaji = "せい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_41.ogg")
                option(id = 1701000187, text = "角", romaji = "すみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_40.ogg")
                option(id = 1701000188, text = "説", romaji = "せつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_46.ogg")
            }
            challenge(id = 570000095, lessonId = 13605, type = ChallengeType.SELECT, question = "Which word means 'love'?", orderIndex = 15) {
                option(id = 1701000189, text = "愛情", romaji = "あいじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_47.ogg")
                option(id = 1701000190, text = "正", romaji = "せい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_41.ogg")
                option(id = 1701000191, text = "角", romaji = "すみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_40.ogg")
            }
            challenge(id = 570000096, lessonId = 13606, type = ChallengeType.INTRO, question = "sign", orderIndex = 0) {
                option(id = 1701000192, text = "合図", romaji = "あいず", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_48.ogg")
            }
            challenge(id = 570000097, lessonId = 13606, type = ChallengeType.INTRO, question = "to hit", orderIndex = 1) {
                option(id = 1701000193, text = "当てる", romaji = "あてる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_49.ogg")
            }
            challenge(id = 570000098, lessonId = 13606, type = ChallengeType.INTRO, question = "storm", orderIndex = 2) {
                option(id = 1701000194, text = "嵐", romaji = "あらし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_50.ogg")
            }
            challenge(id = 570000099, lessonId = 13606, type = ChallengeType.INTRO, question = "to dispute", orderIndex = 3) {
                option(id = 1701000195, text = "争う", romaji = "あらそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_51.ogg")
            }
            challenge(id = 570000100, lessonId = 13606, type = ChallengeType.INTRO, question = "plan", orderIndex = 4) {
                option(id = 1701000196, text = "案", romaji = "あん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_52.ogg")
            }
            challenge(id = 570000101, lessonId = 13606, type = ChallengeType.INTRO, question = "unexpectedly", orderIndex = 5) {
                option(id = 1701000197, text = "案外", romaji = "あんがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_53.ogg")
            }
            challenge(id = 570000102, lessonId = 13606, type = ChallengeType.INTRO, question = "memorization", orderIndex = 6) {
                option(id = 1701000198, text = "暗記", romaji = "あんき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_54.ogg")
            }
            challenge(id = 570000103, lessonId = 13606, type = ChallengeType.INTRO, question = "stability", orderIndex = 7) {
                option(id = 1701000199, text = "安定", romaji = "あんてい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_55.ogg")
            }
            challenge(id = 570000104, lessonId = 13606, type = ChallengeType.SELECT, question = "Which word means 'sign'?", orderIndex = 8) {
                option(id = 1701000200, text = "合図", romaji = "あいず", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_48.ogg")
                option(id = 1701000201, text = "嵐", romaji = "あらし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_50.ogg")
                option(id = 1701000202, text = "当てる", romaji = "あてる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_49.ogg")
            }
            challenge(id = 570000105, lessonId = 13606, type = ChallengeType.SELECT, question = "Which word means 'to hit'?", orderIndex = 9) {
                option(id = 1701000203, text = "合図", romaji = "あいず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_48.ogg")
                option(id = 1701000204, text = "嵐", romaji = "あらし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_50.ogg")
                option(id = 1701000205, text = "当てる", romaji = "あてる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_49.ogg")
            }
            challenge(id = 570000106, lessonId = 13606, type = ChallengeType.SELECT, question = "Which word means 'storm'?", orderIndex = 10) {
                option(id = 1701000206, text = "合図", romaji = "あいず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_48.ogg")
                option(id = 1701000207, text = "嵐", romaji = "あらし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_50.ogg")
                option(id = 1701000208, text = "当てる", romaji = "あてる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_49.ogg")
            }
            challenge(id = 570000107, lessonId = 13606, type = ChallengeType.SELECT, question = "Which word means 'to dispute'?", orderIndex = 11) {
                option(id = 1701000209, text = "争う", romaji = "あらそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_51.ogg")
                option(id = 1701000210, text = "合図", romaji = "あいず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_48.ogg")
                option(id = 1701000211, text = "当てる", romaji = "あてる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_49.ogg")
            }
            challenge(id = 570000108, lessonId = 13606, type = ChallengeType.SELECT, question = "Which word means 'plan'?", orderIndex = 12) {
                option(id = 1701000212, text = "合図", romaji = "あいず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_48.ogg")
                option(id = 1701000213, text = "当てる", romaji = "あてる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_49.ogg")
                option(id = 1701000214, text = "案", romaji = "あん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_52.ogg")
            }
            challenge(id = 570000109, lessonId = 13606, type = ChallengeType.SELECT, question = "Which word means 'unexpectedly'?", orderIndex = 13) {
                option(id = 1701000215, text = "合図", romaji = "あいず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_48.ogg")
                option(id = 1701000216, text = "当てる", romaji = "あてる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_49.ogg")
                option(id = 1701000217, text = "案外", romaji = "あんがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_53.ogg")
            }
            challenge(id = 570000110, lessonId = 13606, type = ChallengeType.SELECT, question = "Which word means 'memorization'?", orderIndex = 14) {
                option(id = 1701000218, text = "合図", romaji = "あいず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_48.ogg")
                option(id = 1701000219, text = "当てる", romaji = "あてる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_49.ogg")
                option(id = 1701000220, text = "暗記", romaji = "あんき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_54.ogg")
            }
            challenge(id = 570000111, lessonId = 13606, type = ChallengeType.SELECT, question = "Which word means 'stability'?", orderIndex = 15) {
                option(id = 1701000221, text = "合図", romaji = "あいず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_48.ogg")
                option(id = 1701000222, text = "安定", romaji = "あんてい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_55.ogg")
                option(id = 1701000223, text = "当てる", romaji = "あてる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_49.ogg")
            }
            challenge(id = 570000112, lessonId = 13607, type = ChallengeType.INTRO, question = "living thing", orderIndex = 0) {
                option(id = 1701000224, text = "生き物", romaji = "いきもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_56.ogg")
            }
            challenge(id = 570000113, lessonId = 13607, type = ChallengeType.INTRO, question = "for a time", orderIndex = 1) {
                option(id = 1701000225, text = "一時", romaji = "いちじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_57.ogg")
            }
            challenge(id = 570000114, lessonId = 13607, type = ChallengeType.INTRO, question = "family", orderIndex = 2) {
                option(id = 1701000226, text = "一家", romaji = "いっか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_58.ogg")
            }
            challenge(id = 570000115, lessonId = 13607, type = ChallengeType.INTRO, question = "agreement", orderIndex = 3) {
                option(id = 1701000227, text = "一致", romaji = "いっち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_59.ogg")
            }
            challenge(id = 570000116, lessonId = 13607, type = ChallengeType.INTRO, question = "on the other hand", orderIndex = 4) {
                option(id = 1701000228, text = "一方", romaji = "いっぽう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_60.ogg")
            }
            challenge(id = 570000117, lessonId = 13607, type = ChallengeType.INTRO, question = "dozing", orderIndex = 5) {
                option(id = 1701000229, text = "居眠り", romaji = "いねむり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_61.ogg")
            }
            challenge(id = 570000118, lessonId = 13607, type = ChallengeType.INTRO, question = "clothes", orderIndex = 6) {
                option(id = 1701000230, text = "衣服", romaji = "いふく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_62.ogg")
            }
            challenge(id = 570000119, lessonId = 13607, type = ChallengeType.INTRO, question = "since", orderIndex = 7) {
                option(id = 1701000231, text = "以来", romaji = "いらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_63.ogg")
            }
            challenge(id = 570000120, lessonId = 13607, type = ChallengeType.SELECT, question = "Which word means 'living thing'?", orderIndex = 8) {
                option(id = 1701000232, text = "一家", romaji = "いっか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_58.ogg")
                option(id = 1701000233, text = "一時", romaji = "いちじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_57.ogg")
                option(id = 1701000234, text = "生き物", romaji = "いきもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_56.ogg")
            }
            challenge(id = 570000121, lessonId = 13607, type = ChallengeType.SELECT, question = "Which word means 'for a time'?", orderIndex = 9) {
                option(id = 1701000235, text = "一家", romaji = "いっか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_58.ogg")
                option(id = 1701000236, text = "一時", romaji = "いちじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_57.ogg")
                option(id = 1701000237, text = "生き物", romaji = "いきもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_56.ogg")
            }
            challenge(id = 570000122, lessonId = 13607, type = ChallengeType.SELECT, question = "Which word means 'family'?", orderIndex = 10) {
                option(id = 1701000238, text = "一家", romaji = "いっか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_58.ogg")
                option(id = 1701000239, text = "一時", romaji = "いちじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_57.ogg")
                option(id = 1701000240, text = "生き物", romaji = "いきもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_56.ogg")
            }
            challenge(id = 570000123, lessonId = 13607, type = ChallengeType.SELECT, question = "Which word means 'agreement'?", orderIndex = 11) {
                option(id = 1701000241, text = "一時", romaji = "いちじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_57.ogg")
                option(id = 1701000242, text = "一致", romaji = "いっち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_59.ogg")
                option(id = 1701000243, text = "生き物", romaji = "いきもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_56.ogg")
            }
            challenge(id = 570000124, lessonId = 13607, type = ChallengeType.SELECT, question = "Which word means 'on the other hand'?", orderIndex = 12) {
                option(id = 1701000244, text = "一方", romaji = "いっぽう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_60.ogg")
                option(id = 1701000245, text = "一時", romaji = "いちじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_57.ogg")
                option(id = 1701000246, text = "生き物", romaji = "いきもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_56.ogg")
            }
            challenge(id = 570000125, lessonId = 13607, type = ChallengeType.SELECT, question = "Which word means 'dozing'?", orderIndex = 13) {
                option(id = 1701000247, text = "一時", romaji = "いちじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_57.ogg")
                option(id = 1701000248, text = "居眠り", romaji = "いねむり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_61.ogg")
                option(id = 1701000249, text = "生き物", romaji = "いきもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_56.ogg")
            }
            challenge(id = 570000126, lessonId = 13607, type = ChallengeType.SELECT, question = "Which word means 'clothes'?", orderIndex = 14) {
                option(id = 1701000250, text = "一時", romaji = "いちじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_57.ogg")
                option(id = 1701000251, text = "生き物", romaji = "いきもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_56.ogg")
                option(id = 1701000252, text = "衣服", romaji = "いふく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_62.ogg")
            }
            challenge(id = 570000127, lessonId = 13607, type = ChallengeType.SELECT, question = "Which word means 'since'?", orderIndex = 15) {
                option(id = 1701000253, text = "一時", romaji = "いちじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_57.ogg")
                option(id = 1701000254, text = "以来", romaji = "いらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_63.ogg")
                option(id = 1701000255, text = "生き物", romaji = "いきもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_56.ogg")
            }
            challenge(id = 570000128, lessonId = 13608, type = ChallengeType.INTRO, question = "so to speak", orderIndex = 0) {
                option(id = 1701000256, text = "言わば", romaji = "いわば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_64.ogg")
            }
            challenge(id = 570000129, lessonId = 13608, type = ChallengeType.INTRO, question = "retirement", orderIndex = 1) {
                option(id = 1701000257, text = "引退", romaji = "いんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_65.ogg")
            }
            challenge(id = 570000130, lessonId = 13608, type = ChallengeType.INTRO, question = "quotation", orderIndex = 2) {
                option(id = 1701000258, text = "引用", romaji = "いんよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_66.ogg")
            }
            challenge(id = 570000131, lessonId = 13608, type = ChallengeType.INTRO, question = "fish", orderIndex = 3) {
                option(id = 1701000259, text = "魚", romaji = "うお", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_67.ogg")
            }
            challenge(id = 570000132, lessonId = 13608, type = ChallengeType.INTRO, question = "to project", orderIndex = 4) {
                option(id = 1701000260, text = "映す", romaji = "うつす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_68.ogg")
            }
            challenge(id = 570000133, lessonId = 13608, type = ChallengeType.INTRO, question = "to be reflected", orderIndex = 5) {
                option(id = 1701000261, text = "映る", romaji = "うつる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_69.ogg")
            }
            challenge(id = 570000134, lessonId = 13608, type = ChallengeType.INTRO, question = "plum", orderIndex = 6) {
                option(id = 1701000262, text = "梅", romaji = "うめ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_70.ogg")
            }
            challenge(id = 570000135, lessonId = 13608, type = ChallengeType.INTRO, question = "to be sold", orderIndex = 7) {
                option(id = 1701000263, text = "売れる", romaji = "うれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_71.ogg")
            }
            challenge(id = 570000136, lessonId = 13608, type = ChallengeType.SELECT, question = "Which word means 'so to speak'?", orderIndex = 8) {
                option(id = 1701000264, text = "引用", romaji = "いんよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_66.ogg")
                option(id = 1701000265, text = "引退", romaji = "いんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_65.ogg")
                option(id = 1701000266, text = "言わば", romaji = "いわば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_64.ogg")
            }
            challenge(id = 570000137, lessonId = 13608, type = ChallengeType.SELECT, question = "Which word means 'retirement'?", orderIndex = 9) {
                option(id = 1701000267, text = "引用", romaji = "いんよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_66.ogg")
                option(id = 1701000268, text = "引退", romaji = "いんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_65.ogg")
                option(id = 1701000269, text = "言わば", romaji = "いわば", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_64.ogg")
            }
            challenge(id = 570000138, lessonId = 13608, type = ChallengeType.SELECT, question = "Which word means 'quotation'?", orderIndex = 10) {
                option(id = 1701000270, text = "引用", romaji = "いんよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_66.ogg")
                option(id = 1701000271, text = "引退", romaji = "いんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_65.ogg")
                option(id = 1701000272, text = "言わば", romaji = "いわば", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_64.ogg")
            }
            challenge(id = 570000139, lessonId = 13608, type = ChallengeType.SELECT, question = "Which word means 'fish'?", orderIndex = 11) {
                option(id = 1701000273, text = "引退", romaji = "いんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_65.ogg")
                option(id = 1701000274, text = "言わば", romaji = "いわば", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_64.ogg")
                option(id = 1701000275, text = "魚", romaji = "うお", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_67.ogg")
            }
            challenge(id = 570000140, lessonId = 13608, type = ChallengeType.SELECT, question = "Which word means 'to project'?", orderIndex = 12) {
                option(id = 1701000276, text = "引退", romaji = "いんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_65.ogg")
                option(id = 1701000277, text = "映す", romaji = "うつす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_68.ogg")
                option(id = 1701000278, text = "言わば", romaji = "いわば", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_64.ogg")
            }
            challenge(id = 570000141, lessonId = 13608, type = ChallengeType.SELECT, question = "Which word means 'to be reflected'?", orderIndex = 13) {
                option(id = 1701000279, text = "引退", romaji = "いんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_65.ogg")
                option(id = 1701000280, text = "映る", romaji = "うつる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_69.ogg")
                option(id = 1701000281, text = "言わば", romaji = "いわば", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_64.ogg")
            }
            challenge(id = 570000142, lessonId = 13608, type = ChallengeType.SELECT, question = "Which word means 'plum'?", orderIndex = 14) {
                option(id = 1701000282, text = "引退", romaji = "いんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_65.ogg")
                option(id = 1701000283, text = "梅", romaji = "うめ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_70.ogg")
                option(id = 1701000284, text = "言わば", romaji = "いわば", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_64.ogg")
            }
            challenge(id = 570000143, lessonId = 13608, type = ChallengeType.SELECT, question = "Which word means 'to be sold'?", orderIndex = 15) {
                option(id = 1701000285, text = "売れる", romaji = "うれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_71.ogg")
                option(id = 1701000286, text = "引退", romaji = "いんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_65.ogg")
                option(id = 1701000287, text = "言わば", romaji = "いわば", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_64.ogg")
            }
            challenge(id = 570000144, lessonId = 13609, type = ChallengeType.INTRO, question = "business", orderIndex = 0) {
                option(id = 1701000288, text = "営業", romaji = "えいぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_72.ogg")
            }
            challenge(id = 570000145, lessonId = 13609, type = ChallengeType.INTRO, question = "to get", orderIndex = 1) {
                option(id = 1701000289, text = "得る", romaji = "える", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_73.ogg")
            }
            challenge(id = 570000146, lessonId = 13609, type = ChallengeType.INTRO, question = "aid", orderIndex = 2) {
                option(id = 1701000290, text = "応援", romaji = "おうえん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_74.ogg")
            }
            challenge(id = 570000147, lessonId = 13609, type = ChallengeType.INTRO, question = "to store to pay", orderIndex = 3) {
                option(id = 1701000291, text = "収める", romaji = "おさめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_75.ogg")
            }
            challenge(id = 570000148, lessonId = 13609, type = ChallengeType.INTRO, question = "pollution", orderIndex = 4) {
                option(id = 1701000292, text = "汚染", romaji = "おせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_76.ogg")
            }
            challenge(id = 570000149, lessonId = 13609, type = ChallengeType.INTRO, question = "terrible", orderIndex = 5) {
                option(id = 1701000293, text = "恐ろしい", romaji = "おそろしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_77.ogg")
            }
            challenge(id = 570000150, lessonId = 13609, type = ChallengeType.INTRO, question = "to be taught", orderIndex = 6) {
                option(id = 1701000294, text = "教わる", romaji = "おそわる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_78.ogg")
            }
            challenge(id = 570000151, lessonId = 13609, type = ChallengeType.INTRO, question = "obedient", orderIndex = 7) {
                option(id = 1701000295, text = "大人しい", romaji = "おとなしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_79.ogg")
            }
            challenge(id = 570000152, lessonId = 13609, type = ChallengeType.SELECT, question = "Which word means 'business'?", orderIndex = 8) {
                option(id = 1701000296, text = "営業", romaji = "えいぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_72.ogg")
                option(id = 1701000297, text = "得る", romaji = "える", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_73.ogg")
                option(id = 1701000298, text = "応援", romaji = "おうえん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_74.ogg")
            }
            challenge(id = 570000153, lessonId = 13609, type = ChallengeType.SELECT, question = "Which word means 'to get'?", orderIndex = 9) {
                option(id = 1701000299, text = "営業", romaji = "えいぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_72.ogg")
                option(id = 1701000300, text = "得る", romaji = "える", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_73.ogg")
                option(id = 1701000301, text = "応援", romaji = "おうえん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_74.ogg")
            }
            challenge(id = 570000154, lessonId = 13609, type = ChallengeType.SELECT, question = "Which word means 'aid'?", orderIndex = 10) {
                option(id = 1701000302, text = "営業", romaji = "えいぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_72.ogg")
                option(id = 1701000303, text = "得る", romaji = "える", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_73.ogg")
                option(id = 1701000304, text = "応援", romaji = "おうえん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_74.ogg")
            }
            challenge(id = 570000155, lessonId = 13609, type = ChallengeType.SELECT, question = "Which word means 'to store to pay'?", orderIndex = 11) {
                option(id = 1701000305, text = "収める", romaji = "おさめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_75.ogg")
                option(id = 1701000306, text = "営業", romaji = "えいぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_72.ogg")
                option(id = 1701000307, text = "得る", romaji = "える", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_73.ogg")
            }
            challenge(id = 570000156, lessonId = 13609, type = ChallengeType.SELECT, question = "Which word means 'pollution'?", orderIndex = 12) {
                option(id = 1701000308, text = "営業", romaji = "えいぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_72.ogg")
                option(id = 1701000309, text = "得る", romaji = "える", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_73.ogg")
                option(id = 1701000310, text = "汚染", romaji = "おせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_76.ogg")
            }
            challenge(id = 570000157, lessonId = 13609, type = ChallengeType.SELECT, question = "Which word means 'terrible'?", orderIndex = 13) {
                option(id = 1701000311, text = "営業", romaji = "えいぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_72.ogg")
                option(id = 1701000312, text = "得る", romaji = "える", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_73.ogg")
                option(id = 1701000313, text = "恐ろしい", romaji = "おそろしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_77.ogg")
            }
            challenge(id = 570000158, lessonId = 13609, type = ChallengeType.SELECT, question = "Which word means 'to be taught'?", orderIndex = 14) {
                option(id = 1701000314, text = "営業", romaji = "えいぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_72.ogg")
                option(id = 1701000315, text = "得る", romaji = "える", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_73.ogg")
                option(id = 1701000316, text = "教わる", romaji = "おそわる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_78.ogg")
            }
            challenge(id = 570000159, lessonId = 13609, type = ChallengeType.SELECT, question = "Which word means 'obedient'?", orderIndex = 15) {
                option(id = 1701000317, text = "営業", romaji = "えいぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_72.ogg")
                option(id = 1701000318, text = "大人しい", romaji = "おとなしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_79.ogg")
                option(id = 1701000319, text = "得る", romaji = "える", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_73.ogg")
            }
            challenge(id = 570000160, lessonId = 13610, type = ChallengeType.INTRO, question = "memories", orderIndex = 0) {
                option(id = 1701000320, text = "思い出", romaji = "おもいで", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_80.ogg")
            }
            challenge(id = 570000161, lessonId = 13610, type = ChallengeType.INTRO, question = "mainly", orderIndex = 1) {
                option(id = 1701000321, text = "主に", romaji = "おもに", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_81.ogg")
            }
            challenge(id = 570000162, lessonId = 13610, type = ChallengeType.INTRO, question = "to lower", orderIndex = 2) {
                option(id = 1701000322, text = "下す", romaji = "おろす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_82.ogg")
            }
            challenge(id = 570000163, lessonId = 13610, type = ChallengeType.INTRO, question = "member", orderIndex = 3) {
                option(id = 1701000323, text = "会員", romaji = "かいいん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_83.ogg")
            }
            challenge(id = 570000164, lessonId = 13610, type = ChallengeType.INTRO, question = "person in charge", orderIndex = 4) {
                option(id = 1701000324, text = "係", romaji = "かかり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_84.ogg")
            }
            challenge(id = 570000165, lessonId = 13610, type = ChallengeType.INTRO, question = "study", orderIndex = 5) {
                option(id = 1701000325, text = "学習", romaji = "がくしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_85.ogg")
            }
            challenge(id = 570000166, lessonId = 13610, type = ChallengeType.INTRO, question = "scholarship", orderIndex = 6) {
                option(id = 1701000326, text = "学問", romaji = "がくもん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_86.ogg")
            }
            challenge(id = 570000167, lessonId = 13610, type = ChallengeType.INTRO, question = "shade", orderIndex = 7) {
                option(id = 1701000327, text = "陰", romaji = "かげ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_87.ogg")
            }
            challenge(id = 570000168, lessonId = 13610, type = ChallengeType.SELECT, question = "Which word means 'memories'?", orderIndex = 8) {
                option(id = 1701000328, text = "下す", romaji = "おろす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_82.ogg")
                option(id = 1701000329, text = "主に", romaji = "おもに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_81.ogg")
                option(id = 1701000330, text = "思い出", romaji = "おもいで", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_80.ogg")
            }
            challenge(id = 570000169, lessonId = 13610, type = ChallengeType.SELECT, question = "Which word means 'mainly'?", orderIndex = 9) {
                option(id = 1701000331, text = "下す", romaji = "おろす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_82.ogg")
                option(id = 1701000332, text = "主に", romaji = "おもに", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_81.ogg")
                option(id = 1701000333, text = "思い出", romaji = "おもいで", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_80.ogg")
            }
            challenge(id = 570000170, lessonId = 13610, type = ChallengeType.SELECT, question = "Which word means 'to lower'?", orderIndex = 10) {
                option(id = 1701000334, text = "下す", romaji = "おろす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_82.ogg")
                option(id = 1701000335, text = "主に", romaji = "おもに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_81.ogg")
                option(id = 1701000336, text = "思い出", romaji = "おもいで", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_80.ogg")
            }
            challenge(id = 570000171, lessonId = 13610, type = ChallengeType.SELECT, question = "Which word means 'member'?", orderIndex = 11) {
                option(id = 1701000337, text = "主に", romaji = "おもに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_81.ogg")
                option(id = 1701000338, text = "会員", romaji = "かいいん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_83.ogg")
                option(id = 1701000339, text = "思い出", romaji = "おもいで", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_80.ogg")
            }
            challenge(id = 570000172, lessonId = 13610, type = ChallengeType.SELECT, question = "Which word means 'person in charge'?", orderIndex = 12) {
                option(id = 1701000340, text = "主に", romaji = "おもに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_81.ogg")
                option(id = 1701000341, text = "係", romaji = "かかり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_84.ogg")
                option(id = 1701000342, text = "思い出", romaji = "おもいで", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_80.ogg")
            }
            challenge(id = 570000173, lessonId = 13610, type = ChallengeType.SELECT, question = "Which word means 'study'?", orderIndex = 13) {
                option(id = 1701000343, text = "主に", romaji = "おもに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_81.ogg")
                option(id = 1701000344, text = "学習", romaji = "がくしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_85.ogg")
                option(id = 1701000345, text = "思い出", romaji = "おもいで", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_80.ogg")
            }
            challenge(id = 570000174, lessonId = 13610, type = ChallengeType.SELECT, question = "Which word means 'scholarship'?", orderIndex = 14) {
                option(id = 1701000346, text = "主に", romaji = "おもに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_81.ogg")
                option(id = 1701000347, text = "学問", romaji = "がくもん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_86.ogg")
                option(id = 1701000348, text = "思い出", romaji = "おもいで", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_80.ogg")
            }
            challenge(id = 570000175, lessonId = 13610, type = ChallengeType.SELECT, question = "Which word means 'shade'?", orderIndex = 15) {
                option(id = 1701000349, text = "主に", romaji = "おもに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_81.ogg")
                option(id = 1701000350, text = "思い出", romaji = "おもいで", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_80.ogg")
                option(id = 1701000351, text = "陰", romaji = "かげ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_87.ogg")
            }
            challenge(id = 570000176, lessonId = 13611, type = ChallengeType.INTRO, question = "past", orderIndex = 0) {
                option(id = 1701000352, text = "過去", romaji = "かこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_88.ogg")
            }
            challenge(id = 570000177, lessonId = 13611, type = ChallengeType.INTRO, question = "number", orderIndex = 1) {
                option(id = 1701000353, text = "数", romaji = "かず", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_89.ogg")
            }
            challenge(id = 570000178, lessonId = 13611, type = ChallengeType.INTRO, question = "to count", orderIndex = 2) {
                option(id = 1701000354, text = "数える", romaji = "かぞえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_90.ogg")
            }
            challenge(id = 570000179, lessonId = 13611, type = ChallengeType.INTRO, question = "to put in order", orderIndex = 3) {
                option(id = 1701000355, text = "片付く", romaji = "かたづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_91.ogg")
            }
            challenge(id = 570000180, lessonId = 13611, type = ChallengeType.INTRO, question = "to talk", orderIndex = 4) {
                option(id = 1701000356, text = "語る", romaji = "かたる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_92.ogg")
            }
            challenge(id = 570000181, lessonId = 13611, type = ChallengeType.INTRO, question = "feel disappointed", orderIndex = 5) {
                option(id = 1701000357, text = "がっかり", romaji = "がっかり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_93.ogg")
            }
            challenge(id = 570000182, lessonId = 13611, type = ChallengeType.INTRO, question = "thunder", orderIndex = 6) {
                option(id = 1701000358, text = "雷", romaji = "かみなり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_94.ogg")
            }
            challenge(id = 570000183, lessonId = 13611, type = ChallengeType.INTRO, question = "lovely", orderIndex = 7) {
                option(id = 1701000359, text = "可愛らしい", romaji = "かわいらしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_95.ogg")
            }
            challenge(id = 570000184, lessonId = 13611, type = ChallengeType.SELECT, question = "Which word means 'past'?", orderIndex = 8) {
                option(id = 1701000360, text = "数", romaji = "かず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_89.ogg")
                option(id = 1701000361, text = "数える", romaji = "かぞえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_90.ogg")
                option(id = 1701000362, text = "過去", romaji = "かこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_88.ogg")
            }
            challenge(id = 570000185, lessonId = 13611, type = ChallengeType.SELECT, question = "Which word means 'number'?", orderIndex = 9) {
                option(id = 1701000363, text = "数", romaji = "かず", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_89.ogg")
                option(id = 1701000364, text = "数える", romaji = "かぞえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_90.ogg")
                option(id = 1701000365, text = "過去", romaji = "かこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_88.ogg")
            }
            challenge(id = 570000186, lessonId = 13611, type = ChallengeType.SELECT, question = "Which word means 'to count'?", orderIndex = 10) {
                option(id = 1701000366, text = "数", romaji = "かず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_89.ogg")
                option(id = 1701000367, text = "数える", romaji = "かぞえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_90.ogg")
                option(id = 1701000368, text = "過去", romaji = "かこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_88.ogg")
            }
            challenge(id = 570000187, lessonId = 13611, type = ChallengeType.SELECT, question = "Which word means 'to put in order'?", orderIndex = 11) {
                option(id = 1701000369, text = "数", romaji = "かず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_89.ogg")
                option(id = 1701000370, text = "片付く", romaji = "かたづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_91.ogg")
                option(id = 1701000371, text = "過去", romaji = "かこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_88.ogg")
            }
            challenge(id = 570000188, lessonId = 13611, type = ChallengeType.SELECT, question = "Which word means 'to talk'?", orderIndex = 12) {
                option(id = 1701000372, text = "数", romaji = "かず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_89.ogg")
                option(id = 1701000373, text = "語る", romaji = "かたる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_92.ogg")
                option(id = 1701000374, text = "過去", romaji = "かこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_88.ogg")
            }
            challenge(id = 570000189, lessonId = 13611, type = ChallengeType.SELECT, question = "Which word means 'feel disappointed'?", orderIndex = 13) {
                option(id = 1701000375, text = "がっかり", romaji = "がっかり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_93.ogg")
                option(id = 1701000376, text = "数", romaji = "かず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_89.ogg")
                option(id = 1701000377, text = "過去", romaji = "かこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_88.ogg")
            }
            challenge(id = 570000190, lessonId = 13611, type = ChallengeType.SELECT, question = "Which word means 'thunder'?", orderIndex = 14) {
                option(id = 1701000378, text = "数", romaji = "かず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_89.ogg")
                option(id = 1701000379, text = "過去", romaji = "かこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_88.ogg")
                option(id = 1701000380, text = "雷", romaji = "かみなり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_94.ogg")
            }
            challenge(id = 570000191, lessonId = 13611, type = ChallengeType.SELECT, question = "Which word means 'lovely'?", orderIndex = 15) {
                option(id = 1701000381, text = "可愛らしい", romaji = "かわいらしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_95.ogg")
                option(id = 1701000382, text = "数", romaji = "かず", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_89.ogg")
                option(id = 1701000383, text = "過去", romaji = "かこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_88.ogg")
            }
            challenge(id = 570000192, lessonId = 13612, type = ChallengeType.INTRO, question = "being deeply moved", orderIndex = 0) {
                option(id = 1701000384, text = "感動", romaji = "かんどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_96.ogg")
            }
            challenge(id = 570000193, lessonId = 13612, type = ChallengeType.INTRO, question = "relation", orderIndex = 1) {
                option(id = 1701000385, text = "関連", romaji = "かんれん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_97.ogg")
            }
            challenge(id = 570000194, lessonId = 13612, type = ChallengeType.INTRO, question = "Diet", orderIndex = 2) {
                option(id = 1701000386, text = "議会", romaji = "ぎかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_98.ogg")
            }
            challenge(id = 570000195, lessonId = 13612, type = ChallengeType.INTRO, question = "period", orderIndex = 3) {
                option(id = 1701000387, text = "期間", romaji = "きかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_99.ogg")
            }
            challenge(id = 570000196, lessonId = 13612, type = ChallengeType.INTRO, question = "chairman", orderIndex = 4) {
                option(id = 1701000388, text = "議長", romaji = "ぎちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_100.ogg")
            }
            challenge(id = 570000197, lessonId = 13612, type = ChallengeType.INTRO, question = "tight", orderIndex = 5) {
                option(id = 1701000389, text = "きつい", romaji = "きつい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_101.ogg")
            }
            challenge(id = 570000198, lessonId = 13612, type = ChallengeType.INTRO, question = "entry", orderIndex = 6) {
                option(id = 1701000390, text = "記入", romaji = "きにゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_102.ogg")
            }
            challenge(id = 570000199, lessonId = 13612, type = ChallengeType.INTRO, question = "function", orderIndex = 7) {
                option(id = 1701000391, text = "機能", romaji = "きのう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_103.ogg")
            }
            challenge(id = 570000200, lessonId = 13612, type = ChallengeType.SELECT, question = "Which word means 'being deeply moved'?", orderIndex = 8) {
                option(id = 1701000392, text = "感動", romaji = "かんどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_96.ogg")
                option(id = 1701000393, text = "議会", romaji = "ぎかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_98.ogg")
                option(id = 1701000394, text = "関連", romaji = "かんれん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_97.ogg")
            }
            challenge(id = 570000201, lessonId = 13612, type = ChallengeType.SELECT, question = "Which word means 'relation'?", orderIndex = 9) {
                option(id = 1701000395, text = "感動", romaji = "かんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_96.ogg")
                option(id = 1701000396, text = "議会", romaji = "ぎかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_98.ogg")
                option(id = 1701000397, text = "関連", romaji = "かんれん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_97.ogg")
            }
            challenge(id = 570000202, lessonId = 13612, type = ChallengeType.SELECT, question = "Which word means 'Diet'?", orderIndex = 10) {
                option(id = 1701000398, text = "感動", romaji = "かんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_96.ogg")
                option(id = 1701000399, text = "議会", romaji = "ぎかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_98.ogg")
                option(id = 1701000400, text = "関連", romaji = "かんれん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_97.ogg")
            }
            challenge(id = 570000203, lessonId = 13612, type = ChallengeType.SELECT, question = "Which word means 'period'?", orderIndex = 11) {
                option(id = 1701000401, text = "感動", romaji = "かんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_96.ogg")
                option(id = 1701000402, text = "期間", romaji = "きかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_99.ogg")
                option(id = 1701000403, text = "関連", romaji = "かんれん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_97.ogg")
            }
            challenge(id = 570000204, lessonId = 13612, type = ChallengeType.SELECT, question = "Which word means 'chairman'?", orderIndex = 12) {
                option(id = 1701000404, text = "感動", romaji = "かんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_96.ogg")
                option(id = 1701000405, text = "議長", romaji = "ぎちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_100.ogg")
                option(id = 1701000406, text = "関連", romaji = "かんれん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_97.ogg")
            }
            challenge(id = 570000205, lessonId = 13612, type = ChallengeType.SELECT, question = "Which word means 'tight'?", orderIndex = 13) {
                option(id = 1701000407, text = "きつい", romaji = "きつい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_101.ogg")
                option(id = 1701000408, text = "感動", romaji = "かんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_96.ogg")
                option(id = 1701000409, text = "関連", romaji = "かんれん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_97.ogg")
            }
            challenge(id = 570000206, lessonId = 13612, type = ChallengeType.SELECT, question = "Which word means 'entry'?", orderIndex = 14) {
                option(id = 1701000410, text = "感動", romaji = "かんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_96.ogg")
                option(id = 1701000411, text = "記入", romaji = "きにゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_102.ogg")
                option(id = 1701000412, text = "関連", romaji = "かんれん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_97.ogg")
            }
            challenge(id = 570000207, lessonId = 13612, type = ChallengeType.SELECT, question = "Which word means 'function'?", orderIndex = 15) {
                option(id = 1701000413, text = "感動", romaji = "かんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_96.ogg")
                option(id = 1701000414, text = "機能", romaji = "きのう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_103.ogg")
                option(id = 1701000415, text = "関連", romaji = "かんれん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_97.ogg")
            }
            challenge(id = 570000208, lessonId = 13613, type = ChallengeType.INTRO, question = "-like", orderIndex = 0) {
                option(id = 1701000416, text = "気味", romaji = "きみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_104.ogg")
            }
            challenge(id = 570000209, lessonId = 13613, type = ChallengeType.INTRO, question = "globe", orderIndex = 1) {
                option(id = 1701000417, text = "球", romaji = "きゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_105.ogg")
            }
            challenge(id = 570000210, lessonId = 13613, type = ChallengeType.INTRO, question = "absorption", orderIndex = 2) {
                option(id = 1701000418, text = "吸収", romaji = "きゅうしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_106.ogg")
            }
            challenge(id = 570000211, lessonId = 13613, type = ChallengeType.INTRO, question = "teaching", orderIndex = 3) {
                option(id = 1701000419, text = "教授", romaji = "きょうじゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_107.ogg")
            }
            challenge(id = 570000212, lessonId = 13613, type = ChallengeType.INTRO, question = "emphasis", orderIndex = 4) {
                option(id = 1701000420, text = "強調", romaji = "きょうちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_108.ogg")
            }
            challenge(id = 570000213, lessonId = 13613, type = ChallengeType.INTRO, question = "fog", orderIndex = 5) {
                option(id = 1701000421, text = "霧", romaji = "きり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_109.ogg")
            }
            challenge(id = 570000214, lessonId = 13613, type = ChallengeType.INTRO, question = "gold", orderIndex = 6) {
                option(id = 1701000422, text = "金", romaji = "きん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_110.ogg")
            }
            challenge(id = 570000215, lessonId = 13613, type = ChallengeType.INTRO, question = "amount of money", orderIndex = 7) {
                option(id = 1701000423, text = "金額", romaji = "きんがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_111.ogg")
            }
            challenge(id = 570000216, lessonId = 13613, type = ChallengeType.SELECT, question = "Which word means '-like'?", orderIndex = 8) {
                option(id = 1701000424, text = "吸収", romaji = "きゅうしゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_106.ogg")
                option(id = 1701000425, text = "気味", romaji = "きみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_104.ogg")
                option(id = 1701000426, text = "球", romaji = "きゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_105.ogg")
            }
            challenge(id = 570000217, lessonId = 13613, type = ChallengeType.SELECT, question = "Which word means 'globe'?", orderIndex = 9) {
                option(id = 1701000427, text = "吸収", romaji = "きゅうしゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_106.ogg")
                option(id = 1701000428, text = "気味", romaji = "きみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_104.ogg")
                option(id = 1701000429, text = "球", romaji = "きゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_105.ogg")
            }
            challenge(id = 570000218, lessonId = 13613, type = ChallengeType.SELECT, question = "Which word means 'absorption'?", orderIndex = 10) {
                option(id = 1701000430, text = "吸収", romaji = "きゅうしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_106.ogg")
                option(id = 1701000431, text = "気味", romaji = "きみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_104.ogg")
                option(id = 1701000432, text = "球", romaji = "きゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_105.ogg")
            }
            challenge(id = 570000219, lessonId = 13613, type = ChallengeType.SELECT, question = "Which word means 'teaching'?", orderIndex = 11) {
                option(id = 1701000433, text = "教授", romaji = "きょうじゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_107.ogg")
                option(id = 1701000434, text = "気味", romaji = "きみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_104.ogg")
                option(id = 1701000435, text = "球", romaji = "きゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_105.ogg")
            }
            challenge(id = 570000220, lessonId = 13613, type = ChallengeType.SELECT, question = "Which word means 'emphasis'?", orderIndex = 12) {
                option(id = 1701000436, text = "強調", romaji = "きょうちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_108.ogg")
                option(id = 1701000437, text = "気味", romaji = "きみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_104.ogg")
                option(id = 1701000438, text = "球", romaji = "きゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_105.ogg")
            }
            challenge(id = 570000221, lessonId = 13613, type = ChallengeType.SELECT, question = "Which word means 'fog'?", orderIndex = 13) {
                option(id = 1701000439, text = "気味", romaji = "きみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_104.ogg")
                option(id = 1701000440, text = "球", romaji = "きゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_105.ogg")
                option(id = 1701000441, text = "霧", romaji = "きり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_109.ogg")
            }
            challenge(id = 570000222, lessonId = 13613, type = ChallengeType.SELECT, question = "Which word means 'gold'?", orderIndex = 14) {
                option(id = 1701000442, text = "気味", romaji = "きみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_104.ogg")
                option(id = 1701000443, text = "球", romaji = "きゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_105.ogg")
                option(id = 1701000444, text = "金", romaji = "きん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_110.ogg")
            }
            challenge(id = 570000223, lessonId = 13613, type = ChallengeType.SELECT, question = "Which word means 'amount of money'?", orderIndex = 15) {
                option(id = 1701000445, text = "気味", romaji = "きみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_104.ogg")
                option(id = 1701000446, text = "球", romaji = "きゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_105.ogg")
                option(id = 1701000447, text = "金額", romaji = "きんがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_111.ogg")
            }
            challenge(id = 570000224, lessonId = 13614, type = ChallengeType.INTRO, question = "safe", orderIndex = 0) {
                option(id = 1701000448, text = "金庫", romaji = "きんこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_112.ogg")
            }
            challenge(id = 570000225, lessonId = 13614, type = ChallengeType.INTRO, question = "money", orderIndex = 1) {
                option(id = 1701000449, text = "金銭", romaji = "きんせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_113.ogg")
            }
            challenge(id = 570000226, lessonId = 13614, type = ChallengeType.INTRO, question = "modern times", orderIndex = 2) {
                option(id = 1701000450, text = "近代", romaji = "きんだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_114.ogg")
            }
            challenge(id = 570000227, lessonId = 13614, type = ChallengeType.INTRO, question = "to eat", orderIndex = 3) {
                option(id = 1701000451, text = "食う", romaji = "くう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_115.ogg")
            }
            challenge(id = 570000228, lessonId = 13614, type = ChallengeType.INTRO, question = "down-train", orderIndex = 4) {
                option(id = 1701000452, text = "下り", romaji = "くだり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_116.ogg")
            }
            challenge(id = 570000229, lessonId = 13614, type = ChallengeType.INTRO, question = "sound asleep", orderIndex = 5) {
                option(id = 1701000453, text = "ぐっすり", romaji = "ぐっすり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_117.ogg")
            }
            challenge(id = 570000230, lessonId = 13614, type = ChallengeType.INTRO, question = "regrettable", orderIndex = 6) {
                option(id = 1701000454, text = "悔しい", romaji = "くやしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_118.ogg")
            }
            challenge(id = 570000231, lessonId = 13614, type = ChallengeType.INTRO, question = "tough", orderIndex = 7) {
                option(id = 1701000455, text = "苦しい", romaji = "くるしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_119.ogg")
            }
            challenge(id = 570000232, lessonId = 13614, type = ChallengeType.SELECT, question = "Which word means 'safe'?", orderIndex = 8) {
                option(id = 1701000456, text = "近代", romaji = "きんだい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_114.ogg")
                option(id = 1701000457, text = "金庫", romaji = "きんこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_112.ogg")
                option(id = 1701000458, text = "金銭", romaji = "きんせん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_113.ogg")
            }
            challenge(id = 570000233, lessonId = 13614, type = ChallengeType.SELECT, question = "Which word means 'money'?", orderIndex = 9) {
                option(id = 1701000459, text = "近代", romaji = "きんだい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_114.ogg")
                option(id = 1701000460, text = "金庫", romaji = "きんこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_112.ogg")
                option(id = 1701000461, text = "金銭", romaji = "きんせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_113.ogg")
            }
            challenge(id = 570000234, lessonId = 13614, type = ChallengeType.SELECT, question = "Which word means 'modern times'?", orderIndex = 10) {
                option(id = 1701000462, text = "近代", romaji = "きんだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_114.ogg")
                option(id = 1701000463, text = "金庫", romaji = "きんこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_112.ogg")
                option(id = 1701000464, text = "金銭", romaji = "きんせん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_113.ogg")
            }
            challenge(id = 570000235, lessonId = 13614, type = ChallengeType.SELECT, question = "Which word means 'to eat'?", orderIndex = 11) {
                option(id = 1701000465, text = "金庫", romaji = "きんこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_112.ogg")
                option(id = 1701000466, text = "金銭", romaji = "きんせん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_113.ogg")
                option(id = 1701000467, text = "食う", romaji = "くう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_115.ogg")
            }
            challenge(id = 570000236, lessonId = 13614, type = ChallengeType.SELECT, question = "Which word means 'down-train'?", orderIndex = 12) {
                option(id = 1701000468, text = "下り", romaji = "くだり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_116.ogg")
                option(id = 1701000469, text = "金庫", romaji = "きんこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_112.ogg")
                option(id = 1701000470, text = "金銭", romaji = "きんせん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_113.ogg")
            }
            challenge(id = 570000237, lessonId = 13614, type = ChallengeType.SELECT, question = "Which word means 'sound asleep'?", orderIndex = 13) {
                option(id = 1701000471, text = "ぐっすり", romaji = "ぐっすり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_117.ogg")
                option(id = 1701000472, text = "金庫", romaji = "きんこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_112.ogg")
                option(id = 1701000473, text = "金銭", romaji = "きんせん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_113.ogg")
            }
            challenge(id = 570000238, lessonId = 13614, type = ChallengeType.SELECT, question = "Which word means 'regrettable'?", orderIndex = 14) {
                option(id = 1701000474, text = "悔しい", romaji = "くやしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_118.ogg")
                option(id = 1701000475, text = "金庫", romaji = "きんこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_112.ogg")
                option(id = 1701000476, text = "金銭", romaji = "きんせん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_113.ogg")
            }
            challenge(id = 570000239, lessonId = 13614, type = ChallengeType.SELECT, question = "Which word means 'tough'?", orderIndex = 15) {
                option(id = 1701000477, text = "苦しい", romaji = "くるしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_119.ogg")
                option(id = 1701000478, text = "金庫", romaji = "きんこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_112.ogg")
                option(id = 1701000479, text = "金銭", romaji = "きんせん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_113.ogg")
            }
            challenge(id = 570000240, lessonId = 13615, type = ChallengeType.INTRO, question = "to suffer", orderIndex = 0) {
                option(id = 1701000480, text = "苦しむ", romaji = "くるしむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_120.ogg")
            }
            challenge(id = 570000241, lessonId = 13615, type = ChallengeType.INTRO, question = "to append", orderIndex = 1) {
                option(id = 1701000481, text = "加える", romaji = "くわえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_121.ogg")
            }
            challenge(id = 570000242, lessonId = 13615, type = ChallengeType.INTRO, question = "to join in", orderIndex = 2) {
                option(id = 1701000482, text = "加わる", romaji = "くわわる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_122.ogg")
            }
            challenge(id = 570000243, lessonId = 13615, type = ChallengeType.INTRO, question = "respect", orderIndex = 3) {
                option(id = 1701000483, text = "敬意", romaji = "けいい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_123.ogg")
            }
            challenge(id = 570000244, lessonId = 13615, type = ChallengeType.INTRO, question = "management", orderIndex = 4) {
                option(id = 1701000484, text = "経営", romaji = "けいえい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_124.ogg")
            }
            challenge(id = 570000245, lessonId = 13615, type = ChallengeType.INTRO, question = "warning", orderIndex = 5) {
                option(id = 1701000485, text = "警告", romaji = "けいこく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_125.ogg")
            }
            challenge(id = 570000246, lessonId = 13615, type = ChallengeType.INTRO, question = "calculation", orderIndex = 6) {
                option(id = 1701000486, text = "計算", romaji = "けいさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_126.ogg")
            }
            challenge(id = 570000247, lessonId = 13615, type = ChallengeType.INTRO, question = "go by the way", orderIndex = 7) {
                option(id = 1701000487, text = "経由", romaji = "けいゆ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_127.ogg")
            }
            challenge(id = 570000248, lessonId = 13615, type = ChallengeType.SELECT, question = "Which word means 'to suffer'?", orderIndex = 8) {
                option(id = 1701000488, text = "加える", romaji = "くわえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_121.ogg")
                option(id = 1701000489, text = "加わる", romaji = "くわわる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_122.ogg")
                option(id = 1701000490, text = "苦しむ", romaji = "くるしむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_120.ogg")
            }
            challenge(id = 570000249, lessonId = 13615, type = ChallengeType.SELECT, question = "Which word means 'to append'?", orderIndex = 9) {
                option(id = 1701000491, text = "加える", romaji = "くわえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_121.ogg")
                option(id = 1701000492, text = "加わる", romaji = "くわわる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_122.ogg")
                option(id = 1701000493, text = "苦しむ", romaji = "くるしむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_120.ogg")
            }
            challenge(id = 570000250, lessonId = 13615, type = ChallengeType.SELECT, question = "Which word means 'to join in'?", orderIndex = 10) {
                option(id = 1701000494, text = "加える", romaji = "くわえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_121.ogg")
                option(id = 1701000495, text = "加わる", romaji = "くわわる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_122.ogg")
                option(id = 1701000496, text = "苦しむ", romaji = "くるしむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_120.ogg")
            }
            challenge(id = 570000251, lessonId = 13615, type = ChallengeType.SELECT, question = "Which word means 'respect'?", orderIndex = 11) {
                option(id = 1701000497, text = "加える", romaji = "くわえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_121.ogg")
                option(id = 1701000498, text = "敬意", romaji = "けいい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_123.ogg")
                option(id = 1701000499, text = "苦しむ", romaji = "くるしむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_120.ogg")
            }
            challenge(id = 570000252, lessonId = 13615, type = ChallengeType.SELECT, question = "Which word means 'management'?", orderIndex = 12) {
                option(id = 1701000500, text = "加える", romaji = "くわえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_121.ogg")
                option(id = 1701000501, text = "経営", romaji = "けいえい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_124.ogg")
                option(id = 1701000502, text = "苦しむ", romaji = "くるしむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_120.ogg")
            }
            challenge(id = 570000253, lessonId = 13615, type = ChallengeType.SELECT, question = "Which word means 'warning'?", orderIndex = 13) {
                option(id = 1701000503, text = "加える", romaji = "くわえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_121.ogg")
                option(id = 1701000504, text = "苦しむ", romaji = "くるしむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_120.ogg")
                option(id = 1701000505, text = "警告", romaji = "けいこく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_125.ogg")
            }
            challenge(id = 570000254, lessonId = 13615, type = ChallengeType.SELECT, question = "Which word means 'calculation'?", orderIndex = 14) {
                option(id = 1701000506, text = "加える", romaji = "くわえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_121.ogg")
                option(id = 1701000507, text = "苦しむ", romaji = "くるしむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_120.ogg")
                option(id = 1701000508, text = "計算", romaji = "けいさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_126.ogg")
            }
            challenge(id = 570000255, lessonId = 13615, type = ChallengeType.SELECT, question = "Which word means 'go by the way'?", orderIndex = 15) {
                option(id = 1701000509, text = "加える", romaji = "くわえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_121.ogg")
                option(id = 1701000510, text = "経由", romaji = "けいゆ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_127.ogg")
                option(id = 1701000511, text = "苦しむ", romaji = "くるしむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_120.ogg")
            }
            challenge(id = 570000256, lessonId = 13616, type = ChallengeType.INTRO, question = "stinginess", orderIndex = 0) {
                option(id = 1701000512, text = "けち", romaji = "けち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_128.ogg")
            }
            challenge(id = 570000257, lessonId = 13616, type = ChallengeType.INTRO, question = "conclusion", orderIndex = 1) {
                option(id = 1701000513, text = "結論", romaji = "けつろん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_129.ogg")
            }
            challenge(id = 570000258, lessonId = 13616, type = ChallengeType.INTRO, question = "opinion", orderIndex = 2) {
                option(id = 1701000514, text = "見解", romaji = "けんかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_130.ogg")
            }
            challenge(id = 570000259, lessonId = 13616, type = ChallengeType.INTRO, question = "reality", orderIndex = 3) {
                option(id = 1701000515, text = "現実", romaji = "げんじつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_131.ogg")
            }
            challenge(id = 570000260, lessonId = 13616, type = ChallengeType.INTRO, question = "present condition", orderIndex = 4) {
                option(id = 1701000516, text = "現状", romaji = "げんじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_132.ogg")
            }
            challenge(id = 570000261, lessonId = 13616, type = ChallengeType.INTRO, question = "today", orderIndex = 5) {
                option(id = 1701000517, text = "現代", romaji = "げんだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_133.ogg")
            }
            challenge(id = 570000262, lessonId = 13616, type = ChallengeType.INTRO, question = "estimate", orderIndex = 6) {
                option(id = 1701000518, text = "見当", romaji = "けんとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_134.ogg")
            }
            challenge(id = 570000263, lessonId = 13616, type = ChallengeType.INTRO, question = "actual spot", orderIndex = 7) {
                option(id = 1701000519, text = "現場", romaji = "げんば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_135.ogg")
            }
            challenge(id = 570000264, lessonId = 13616, type = ChallengeType.SELECT, question = "Which word means 'stinginess'?", orderIndex = 8) {
                option(id = 1701000520, text = "けち", romaji = "けち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_128.ogg")
                option(id = 1701000521, text = "結論", romaji = "けつろん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_129.ogg")
                option(id = 1701000522, text = "見解", romaji = "けんかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_130.ogg")
            }
            challenge(id = 570000265, lessonId = 13616, type = ChallengeType.SELECT, question = "Which word means 'conclusion'?", orderIndex = 9) {
                option(id = 1701000523, text = "けち", romaji = "けち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_128.ogg")
                option(id = 1701000524, text = "結論", romaji = "けつろん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_129.ogg")
                option(id = 1701000525, text = "見解", romaji = "けんかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_130.ogg")
            }
            challenge(id = 570000266, lessonId = 13616, type = ChallengeType.SELECT, question = "Which word means 'opinion'?", orderIndex = 10) {
                option(id = 1701000526, text = "けち", romaji = "けち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_128.ogg")
                option(id = 1701000527, text = "結論", romaji = "けつろん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_129.ogg")
                option(id = 1701000528, text = "見解", romaji = "けんかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_130.ogg")
            }
            challenge(id = 570000267, lessonId = 13616, type = ChallengeType.SELECT, question = "Which word means 'reality'?", orderIndex = 11) {
                option(id = 1701000529, text = "けち", romaji = "けち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_128.ogg")
                option(id = 1701000530, text = "現実", romaji = "げんじつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_131.ogg")
                option(id = 1701000531, text = "結論", romaji = "けつろん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_129.ogg")
            }
            challenge(id = 570000268, lessonId = 13616, type = ChallengeType.SELECT, question = "Which word means 'present condition'?", orderIndex = 12) {
                option(id = 1701000532, text = "けち", romaji = "けち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_128.ogg")
                option(id = 1701000533, text = "現状", romaji = "げんじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_132.ogg")
                option(id = 1701000534, text = "結論", romaji = "けつろん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_129.ogg")
            }
            challenge(id = 570000269, lessonId = 13616, type = ChallengeType.SELECT, question = "Which word means 'today'?", orderIndex = 13) {
                option(id = 1701000535, text = "けち", romaji = "けち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_128.ogg")
                option(id = 1701000536, text = "現代", romaji = "げんだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_133.ogg")
                option(id = 1701000537, text = "結論", romaji = "けつろん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_129.ogg")
            }
            challenge(id = 570000270, lessonId = 13616, type = ChallengeType.SELECT, question = "Which word means 'estimate'?", orderIndex = 14) {
                option(id = 1701000538, text = "けち", romaji = "けち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_128.ogg")
                option(id = 1701000539, text = "結論", romaji = "けつろん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_129.ogg")
                option(id = 1701000540, text = "見当", romaji = "けんとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_134.ogg")
            }
            challenge(id = 570000271, lessonId = 13616, type = ChallengeType.SELECT, question = "Which word means 'actual spot'?", orderIndex = 15) {
                option(id = 1701000541, text = "けち", romaji = "けち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_128.ogg")
                option(id = 1701000542, text = "現場", romaji = "げんば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_135.ogg")
                option(id = 1701000543, text = "結論", romaji = "けつろん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_129.ogg")
            }
            challenge(id = 570000272, lessonId = 13617, type = ChallengeType.INTRO, question = "high price", orderIndex = 0) {
                option(id = 1701000544, text = "高価", romaji = "こうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_136.ogg")
            }
            challenge(id = 570000273, lessonId = 13617, type = ChallengeType.INTRO, question = "exchange", orderIndex = 1) {
                option(id = 1701000545, text = "交換", romaji = "こうかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_137.ogg")
            }
            challenge(id = 570000274, lessonId = 13617, type = ChallengeType.INTRO, question = "sum total", orderIndex = 2) {
                option(id = 1701000546, text = "合計", romaji = "ごうけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_138.ogg")
            }
            challenge(id = 570000275, lessonId = 13617, type = ChallengeType.INTRO, question = "advertisement", orderIndex = 3) {
                option(id = 1701000547, text = "広告", romaji = "こうこく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_139.ogg")
            }
            challenge(id = 570000276, lessonId = 13617, type = ChallengeType.INTRO, question = "friendship", orderIndex = 4) {
                option(id = 1701000548, text = "交際", romaji = "こうさい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_140.ogg")
            }
            challenge(id = 570000277, lessonId = 13617, type = ChallengeType.INTRO, question = "the latter", orderIndex = 5) {
                option(id = 1701000549, text = "後者", romaji = "こうしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_141.ogg")
            }
            challenge(id = 570000278, lessonId = 13617, type = ChallengeType.INTRO, question = "justice", orderIndex = 6) {
                option(id = 1701000550, text = "公正", romaji = "こうせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_142.ogg")
            }
            challenge(id = 570000279, lessonId = 13617, type = ChallengeType.INTRO, question = "robbery", orderIndex = 7) {
                option(id = 1701000551, text = "強盗", romaji = "ごうとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_143.ogg")
            }
            challenge(id = 570000280, lessonId = 13617, type = ChallengeType.SELECT, question = "Which word means 'high price'?", orderIndex = 8) {
                option(id = 1701000552, text = "交換", romaji = "こうかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_137.ogg")
                option(id = 1701000553, text = "合計", romaji = "ごうけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_138.ogg")
                option(id = 1701000554, text = "高価", romaji = "こうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_136.ogg")
            }
            challenge(id = 570000281, lessonId = 13617, type = ChallengeType.SELECT, question = "Which word means 'exchange'?", orderIndex = 9) {
                option(id = 1701000555, text = "交換", romaji = "こうかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_137.ogg")
                option(id = 1701000556, text = "合計", romaji = "ごうけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_138.ogg")
                option(id = 1701000557, text = "高価", romaji = "こうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_136.ogg")
            }
            challenge(id = 570000282, lessonId = 13617, type = ChallengeType.SELECT, question = "Which word means 'sum total'?", orderIndex = 10) {
                option(id = 1701000558, text = "交換", romaji = "こうかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_137.ogg")
                option(id = 1701000559, text = "合計", romaji = "ごうけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_138.ogg")
                option(id = 1701000560, text = "高価", romaji = "こうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_136.ogg")
            }
            challenge(id = 570000283, lessonId = 13617, type = ChallengeType.SELECT, question = "Which word means 'advertisement'?", orderIndex = 11) {
                option(id = 1701000561, text = "交換", romaji = "こうかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_137.ogg")
                option(id = 1701000562, text = "広告", romaji = "こうこく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_139.ogg")
                option(id = 1701000563, text = "高価", romaji = "こうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_136.ogg")
            }
            challenge(id = 570000284, lessonId = 13617, type = ChallengeType.SELECT, question = "Which word means 'friendship'?", orderIndex = 12) {
                option(id = 1701000564, text = "交換", romaji = "こうかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_137.ogg")
                option(id = 1701000565, text = "交際", romaji = "こうさい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_140.ogg")
                option(id = 1701000566, text = "高価", romaji = "こうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_136.ogg")
            }
            challenge(id = 570000285, lessonId = 13617, type = ChallengeType.SELECT, question = "Which word means 'the latter'?", orderIndex = 13) {
                option(id = 1701000567, text = "交換", romaji = "こうかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_137.ogg")
                option(id = 1701000568, text = "後者", romaji = "こうしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_141.ogg")
                option(id = 1701000569, text = "高価", romaji = "こうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_136.ogg")
            }
            challenge(id = 570000286, lessonId = 13617, type = ChallengeType.SELECT, question = "Which word means 'justice'?", orderIndex = 14) {
                option(id = 1701000570, text = "交換", romaji = "こうかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_137.ogg")
                option(id = 1701000571, text = "公正", romaji = "こうせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_142.ogg")
                option(id = 1701000572, text = "高価", romaji = "こうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_136.ogg")
            }
            challenge(id = 570000287, lessonId = 13617, type = ChallengeType.SELECT, question = "Which word means 'robbery'?", orderIndex = 15) {
                option(id = 1701000573, text = "交換", romaji = "こうかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_137.ogg")
                option(id = 1701000574, text = "強盗", romaji = "ごうとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_143.ogg")
                option(id = 1701000575, text = "高価", romaji = "こうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_136.ogg")
            }
            challenge(id = 570000288, lessonId = 13618, type = ChallengeType.INTRO, question = "fairness", orderIndex = 0) {
                option(id = 1701000576, text = "公平", romaji = "こうへい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_144.ogg")
            }
            challenge(id = 570000289, lessonId = 13618, type = ChallengeType.INTRO, question = "language study", orderIndex = 1) {
                option(id = 1701000577, text = "語学", romaji = "ごがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_145.ogg")
            }
            challenge(id = 570000290, lessonId = 13618, type = ChallengeType.INTRO, question = "breath", orderIndex = 2) {
                option(id = 1701000578, text = "呼吸", romaji = "こきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_146.ogg")
            }
            challenge(id = 570000291, lessonId = 13618, type = ChallengeType.INTRO, question = "national language", orderIndex = 3) {
                option(id = 1701000579, text = "国語", romaji = "こくご", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_147.ogg")
            }
            challenge(id = 570000292, lessonId = 13618, type = ChallengeType.INTRO, question = "state", orderIndex = 4) {
                option(id = 1701000580, text = "国家", romaji = "こっか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_148.ogg")
            }
            challenge(id = 570000293, lessonId = 13618, type = ChallengeType.INTRO, question = "National Diet", orderIndex = 5) {
                option(id = 1701000581, text = "国会", romaji = "こっかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_149.ogg")
            }
            challenge(id = 570000294, lessonId = 13618, type = ChallengeType.INTRO, question = "national or state border", orderIndex = 6) {
                option(id = 1701000582, text = "国境", romaji = "こっきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_150.ogg")
            }
            challenge(id = 570000295, lessonId = 13618, type = ChallengeType.INTRO, question = "hut", orderIndex = 7) {
                option(id = 1701000583, text = "小屋", romaji = "こや", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_151.ogg")
            }
            challenge(id = 570000296, lessonId = 13618, type = ChallengeType.SELECT, question = "Which word means 'fairness'?", orderIndex = 8) {
                option(id = 1701000584, text = "公平", romaji = "こうへい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_144.ogg")
                option(id = 1701000585, text = "呼吸", romaji = "こきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_146.ogg")
                option(id = 1701000586, text = "語学", romaji = "ごがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_145.ogg")
            }
            challenge(id = 570000297, lessonId = 13618, type = ChallengeType.SELECT, question = "Which word means 'language study'?", orderIndex = 9) {
                option(id = 1701000587, text = "公平", romaji = "こうへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_144.ogg")
                option(id = 1701000588, text = "呼吸", romaji = "こきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_146.ogg")
                option(id = 1701000589, text = "語学", romaji = "ごがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_145.ogg")
            }
            challenge(id = 570000298, lessonId = 13618, type = ChallengeType.SELECT, question = "Which word means 'breath'?", orderIndex = 10) {
                option(id = 1701000590, text = "公平", romaji = "こうへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_144.ogg")
                option(id = 1701000591, text = "呼吸", romaji = "こきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_146.ogg")
                option(id = 1701000592, text = "語学", romaji = "ごがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_145.ogg")
            }
            challenge(id = 570000299, lessonId = 13618, type = ChallengeType.SELECT, question = "Which word means 'national language'?", orderIndex = 11) {
                option(id = 1701000593, text = "公平", romaji = "こうへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_144.ogg")
                option(id = 1701000594, text = "国語", romaji = "こくご", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_147.ogg")
                option(id = 1701000595, text = "語学", romaji = "ごがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_145.ogg")
            }
            challenge(id = 570000300, lessonId = 13618, type = ChallengeType.SELECT, question = "Which word means 'state'?", orderIndex = 12) {
                option(id = 1701000596, text = "公平", romaji = "こうへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_144.ogg")
                option(id = 1701000597, text = "国家", romaji = "こっか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_148.ogg")
                option(id = 1701000598, text = "語学", romaji = "ごがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_145.ogg")
            }
            challenge(id = 570000301, lessonId = 13618, type = ChallengeType.SELECT, question = "Which word means 'National Diet'?", orderIndex = 13) {
                option(id = 1701000599, text = "公平", romaji = "こうへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_144.ogg")
                option(id = 1701000600, text = "国会", romaji = "こっかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_149.ogg")
                option(id = 1701000601, text = "語学", romaji = "ごがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_145.ogg")
            }
            challenge(id = 570000302, lessonId = 13618, type = ChallengeType.SELECT, question = "Which word means 'national or state border'?", orderIndex = 14) {
                option(id = 1701000602, text = "公平", romaji = "こうへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_144.ogg")
                option(id = 1701000603, text = "国境", romaji = "こっきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_150.ogg")
                option(id = 1701000604, text = "語学", romaji = "ごがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_145.ogg")
            }
            challenge(id = 570000303, lessonId = 13618, type = ChallengeType.SELECT, question = "Which word means 'hut'?", orderIndex = 15) {
                option(id = 1701000605, text = "公平", romaji = "こうへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_144.ogg")
                option(id = 1701000606, text = "小屋", romaji = "こや", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_151.ogg")
                option(id = 1701000607, text = "語学", romaji = "ごがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_145.ogg")
            }
            challenge(id = 570000304, lessonId = 13619, type = ChallengeType.INTRO, question = "to kill", orderIndex = 0) {
                option(id = 1701000608, text = "殺す", romaji = "ころす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_152.ogg")
            }
            challenge(id = 570000305, lessonId = 13619, type = ChallengeType.INTRO, question = "to fall down", orderIndex = 1) {
                option(id = 1701000609, text = "転ぶ", romaji = "ころぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_153.ogg")
            }
            challenge(id = 570000306, lessonId = 13619, type = ChallengeType.INTRO, question = "now", orderIndex = 2) {
                option(id = 1701000610, text = "今回", romaji = "こんかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_154.ogg")
            }
            challenge(id = 570000307, lessonId = 13619, type = ChallengeType.INTRO, question = "from now on", orderIndex = 3) {
                option(id = 1701000611, text = "今後", romaji = "こんご", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_155.ogg")
            }
            challenge(id = 570000308, lessonId = 13619, type = ChallengeType.INTRO, question = "difference", orderIndex = 4) {
                option(id = 1701000612, text = "差", romaji = "さ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_156.ogg")
            }
            challenge(id = 570000309, lessonId = 13619, type = ChallengeType.INTRO, question = "on the occasion of", orderIndex = 5) {
                option(id = 1701000613, text = "際", romaji = "さい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_157.ogg")
            }
            challenge(id = 570000310, lessonId = 13619, type = ChallengeType.INTRO, question = "highest", orderIndex = 6) {
                option(id = 1701000614, text = "最高", romaji = "さいこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_158.ogg")
            }
            challenge(id = 570000311, lessonId = 13619, type = ChallengeType.INTRO, question = "last", orderIndex = 7) {
                option(id = 1701000615, text = "最終", romaji = "さいしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_159.ogg")
            }
            challenge(id = 570000312, lessonId = 13619, type = ChallengeType.SELECT, question = "Which word means 'to kill'?", orderIndex = 8) {
                option(id = 1701000616, text = "今回", romaji = "こんかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_154.ogg")
                option(id = 1701000617, text = "殺す", romaji = "ころす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_152.ogg")
                option(id = 1701000618, text = "転ぶ", romaji = "ころぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_153.ogg")
            }
            challenge(id = 570000313, lessonId = 13619, type = ChallengeType.SELECT, question = "Which word means 'to fall down'?", orderIndex = 9) {
                option(id = 1701000619, text = "今回", romaji = "こんかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_154.ogg")
                option(id = 1701000620, text = "殺す", romaji = "ころす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_152.ogg")
                option(id = 1701000621, text = "転ぶ", romaji = "ころぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_153.ogg")
            }
            challenge(id = 570000314, lessonId = 13619, type = ChallengeType.SELECT, question = "Which word means 'now'?", orderIndex = 10) {
                option(id = 1701000622, text = "今回", romaji = "こんかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_154.ogg")
                option(id = 1701000623, text = "殺す", romaji = "ころす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_152.ogg")
                option(id = 1701000624, text = "転ぶ", romaji = "ころぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_153.ogg")
            }
            challenge(id = 570000315, lessonId = 13619, type = ChallengeType.SELECT, question = "Which word means 'from now on'?", orderIndex = 11) {
                option(id = 1701000625, text = "今後", romaji = "こんご", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_155.ogg")
                option(id = 1701000626, text = "殺す", romaji = "ころす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_152.ogg")
                option(id = 1701000627, text = "転ぶ", romaji = "ころぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_153.ogg")
            }
            challenge(id = 570000316, lessonId = 13619, type = ChallengeType.SELECT, question = "Which word means 'difference'?", orderIndex = 12) {
                option(id = 1701000628, text = "差", romaji = "さ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_156.ogg")
                option(id = 1701000629, text = "殺す", romaji = "ころす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_152.ogg")
                option(id = 1701000630, text = "転ぶ", romaji = "ころぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_153.ogg")
            }
            challenge(id = 570000317, lessonId = 13619, type = ChallengeType.SELECT, question = "Which word means 'on the occasion of'?", orderIndex = 13) {
                option(id = 1701000631, text = "殺す", romaji = "ころす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_152.ogg")
                option(id = 1701000632, text = "転ぶ", romaji = "ころぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_153.ogg")
                option(id = 1701000633, text = "際", romaji = "さい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_157.ogg")
            }
            challenge(id = 570000318, lessonId = 13619, type = ChallengeType.SELECT, question = "Which word means 'highest'?", orderIndex = 14) {
                option(id = 1701000634, text = "最高", romaji = "さいこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_158.ogg")
                option(id = 1701000635, text = "殺す", romaji = "ころす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_152.ogg")
                option(id = 1701000636, text = "転ぶ", romaji = "ころぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_153.ogg")
            }
            challenge(id = 570000319, lessonId = 13619, type = ChallengeType.SELECT, question = "Which word means 'last'?", orderIndex = 15) {
                option(id = 1701000637, text = "最終", romaji = "さいしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_159.ogg")
                option(id = 1701000638, text = "殺す", romaji = "ころす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_152.ogg")
                option(id = 1701000639, text = "転ぶ", romaji = "ころぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_153.ogg")
            }
            challenge(id = 570000320, lessonId = 13620, type = ChallengeType.INTRO, question = "in the middle of", orderIndex = 0) {
                option(id = 1701000640, text = "最中", romaji = "さいちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_160.ogg")
            }
            challenge(id = 570000321, lessonId = 13620, type = ChallengeType.INTRO, question = "fortunately", orderIndex = 1) {
                option(id = 1701000641, text = "幸い", romaji = "さいわい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_161.ogg")
            }
            challenge(id = 570000322, lessonId = 13620, type = ChallengeType.INTRO, question = "border", orderIndex = 2) {
                option(id = 1701000642, text = "境", romaji = "さかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_162.ogg")
            }
            challenge(id = 570000323, lessonId = 13620, type = ChallengeType.INTRO, question = "work", orderIndex = 3) {
                option(id = 1701000643, text = "作業", romaji = "さぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_163.ogg")
            }
            challenge(id = 570000324, lessonId = 13620, type = ChallengeType.INTRO, question = "produce", orderIndex = 4) {
                option(id = 1701000644, text = "作物", romaji = "さくもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_164.ogg")
            }
            challenge(id = 570000325, lessonId = 13620, type = ChallengeType.INTRO, question = "seat", orderIndex = 5) {
                option(id = 1701000645, text = "座席", romaji = "ざせき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_165.ogg")
            }
            challenge(id = 570000326, lessonId = 13620, type = ChallengeType.INTRO, question = "bill", orderIndex = 6) {
                option(id = 1701000646, text = "札", romaji = "さつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_166.ogg")
            }
            challenge(id = 570000327, lessonId = 13620, type = ChallengeType.INTRO, question = "composition", orderIndex = 7) {
                option(id = 1701000647, text = "作曲", romaji = "さっきょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_167.ogg")
            }
            challenge(id = 570000328, lessonId = 13620, type = ChallengeType.SELECT, question = "Which word means 'in the middle of'?", orderIndex = 8) {
                option(id = 1701000648, text = "境", romaji = "さかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_162.ogg")
                option(id = 1701000649, text = "幸い", romaji = "さいわい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_161.ogg")
                option(id = 1701000650, text = "最中", romaji = "さいちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_160.ogg")
            }
            challenge(id = 570000329, lessonId = 13620, type = ChallengeType.SELECT, question = "Which word means 'fortunately'?", orderIndex = 9) {
                option(id = 1701000651, text = "境", romaji = "さかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_162.ogg")
                option(id = 1701000652, text = "幸い", romaji = "さいわい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_161.ogg")
                option(id = 1701000653, text = "最中", romaji = "さいちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_160.ogg")
            }
            challenge(id = 570000330, lessonId = 13620, type = ChallengeType.SELECT, question = "Which word means 'border'?", orderIndex = 10) {
                option(id = 1701000654, text = "境", romaji = "さかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_162.ogg")
                option(id = 1701000655, text = "幸い", romaji = "さいわい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_161.ogg")
                option(id = 1701000656, text = "最中", romaji = "さいちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_160.ogg")
            }
            challenge(id = 570000331, lessonId = 13620, type = ChallengeType.SELECT, question = "Which word means 'work'?", orderIndex = 11) {
                option(id = 1701000657, text = "作業", romaji = "さぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_163.ogg")
                option(id = 1701000658, text = "幸い", romaji = "さいわい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_161.ogg")
                option(id = 1701000659, text = "最中", romaji = "さいちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_160.ogg")
            }
            challenge(id = 570000332, lessonId = 13620, type = ChallengeType.SELECT, question = "Which word means 'produce'?", orderIndex = 12) {
                option(id = 1701000660, text = "作物", romaji = "さくもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_164.ogg")
                option(id = 1701000661, text = "幸い", romaji = "さいわい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_161.ogg")
                option(id = 1701000662, text = "最中", romaji = "さいちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_160.ogg")
            }
            challenge(id = 570000333, lessonId = 13620, type = ChallengeType.SELECT, question = "Which word means 'seat'?", orderIndex = 13) {
                option(id = 1701000663, text = "幸い", romaji = "さいわい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_161.ogg")
                option(id = 1701000664, text = "座席", romaji = "ざせき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_165.ogg")
                option(id = 1701000665, text = "最中", romaji = "さいちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_160.ogg")
            }
            challenge(id = 570000334, lessonId = 13620, type = ChallengeType.SELECT, question = "Which word means 'bill'?", orderIndex = 14) {
                option(id = 1701000666, text = "幸い", romaji = "さいわい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_161.ogg")
                option(id = 1701000667, text = "最中", romaji = "さいちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_160.ogg")
                option(id = 1701000668, text = "札", romaji = "さつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_166.ogg")
            }
            challenge(id = 570000335, lessonId = 13620, type = ChallengeType.SELECT, question = "Which word means 'composition'?", orderIndex = 15) {
                option(id = 1701000669, text = "作曲", romaji = "さっきょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_167.ogg")
                option(id = 1701000670, text = "幸い", romaji = "さいわい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_161.ogg")
                option(id = 1701000671, text = "最中", romaji = "さいちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_160.ogg")
            }
            challenge(id = 570000336, lessonId = 13621, type = ChallengeType.INTRO, question = "feeling refreshed", orderIndex = 0) {
                option(id = 1701000672, text = "さっぱり", romaji = "さっぱり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_168.ogg")
            }
            challenge(id = 570000337, lessonId = 13621, type = ChallengeType.INTRO, question = "by some chance", orderIndex = 1) {
                option(id = 1701000673, text = "万一", romaji = "まんいち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_169.ogg")
            }
            challenge(id = 570000338, lessonId = 13621, type = ChallengeType.INTRO, question = "ally", orderIndex = 2) {
                option(id = 1701000674, text = "味方", romaji = "みかた", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_170.ogg")
            }
            challenge(id = 570000339, lessonId = 13621, type = ChallengeType.INTRO, question = "splendid", orderIndex = 3) {
                option(id = 1701000675, text = "見事", romaji = "みごと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_171.ogg")
            }
            challenge(id = 570000340, lessonId = 13621, type = ChallengeType.INTRO, question = "to be full", orderIndex = 4) {
                option(id = 1701000676, text = "満ちる", romaji = "みちる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_172.ogg")
            }
            challenge(id = 570000341, lessonId = 13621, type = ChallengeType.INTRO, question = "souvenir", orderIndex = 5) {
                option(id = 1701000677, text = "土産", romaji = "みやげ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_173.ogg")
            }
            challenge(id = 570000342, lessonId = 13621, type = ChallengeType.INTRO, question = "day after tomorrow", orderIndex = 6) {
                option(id = 1701000678, text = "明後日", romaji = "みょうごにち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_174.ogg")
            }
            challenge(id = 570000343, lessonId = 13621, type = ChallengeType.INTRO, question = "to face", orderIndex = 7) {
                option(id = 1701000679, text = "向く", romaji = "むく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_175.ogg")
            }
            challenge(id = 570000344, lessonId = 13621, type = ChallengeType.SELECT, question = "Which word means 'feeling refreshed'?", orderIndex = 8) {
                option(id = 1701000680, text = "さっぱり", romaji = "さっぱり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_168.ogg")
                option(id = 1701000681, text = "万一", romaji = "まんいち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_169.ogg")
                option(id = 1701000682, text = "味方", romaji = "みかた", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_170.ogg")
            }
            challenge(id = 570000345, lessonId = 13621, type = ChallengeType.SELECT, question = "Which word means 'by some chance'?", orderIndex = 9) {
                option(id = 1701000683, text = "さっぱり", romaji = "さっぱり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_168.ogg")
                option(id = 1701000684, text = "万一", romaji = "まんいち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_169.ogg")
                option(id = 1701000685, text = "味方", romaji = "みかた", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_170.ogg")
            }
            challenge(id = 570000346, lessonId = 13621, type = ChallengeType.SELECT, question = "Which word means 'ally'?", orderIndex = 10) {
                option(id = 1701000686, text = "さっぱり", romaji = "さっぱり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_168.ogg")
                option(id = 1701000687, text = "万一", romaji = "まんいち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_169.ogg")
                option(id = 1701000688, text = "味方", romaji = "みかた", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_170.ogg")
            }
            challenge(id = 570000347, lessonId = 13621, type = ChallengeType.SELECT, question = "Which word means 'splendid'?", orderIndex = 11) {
                option(id = 1701000689, text = "さっぱり", romaji = "さっぱり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_168.ogg")
                option(id = 1701000690, text = "万一", romaji = "まんいち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_169.ogg")
                option(id = 1701000691, text = "見事", romaji = "みごと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_171.ogg")
            }
            challenge(id = 570000348, lessonId = 13621, type = ChallengeType.SELECT, question = "Which word means 'to be full'?", orderIndex = 12) {
                option(id = 1701000692, text = "さっぱり", romaji = "さっぱり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_168.ogg")
                option(id = 1701000693, text = "万一", romaji = "まんいち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_169.ogg")
                option(id = 1701000694, text = "満ちる", romaji = "みちる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_172.ogg")
            }
            challenge(id = 570000349, lessonId = 13621, type = ChallengeType.SELECT, question = "Which word means 'souvenir'?", orderIndex = 13) {
                option(id = 1701000695, text = "さっぱり", romaji = "さっぱり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_168.ogg")
                option(id = 1701000696, text = "万一", romaji = "まんいち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_169.ogg")
                option(id = 1701000697, text = "土産", romaji = "みやげ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_173.ogg")
            }
            challenge(id = 570000350, lessonId = 13621, type = ChallengeType.SELECT, question = "Which word means 'day after tomorrow'?", orderIndex = 14) {
                option(id = 1701000698, text = "さっぱり", romaji = "さっぱり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_168.ogg")
                option(id = 1701000699, text = "万一", romaji = "まんいち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_169.ogg")
                option(id = 1701000700, text = "明後日", romaji = "みょうごにち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_174.ogg")
            }
            challenge(id = 570000351, lessonId = 13621, type = ChallengeType.SELECT, question = "Which word means 'to face'?", orderIndex = 15) {
                option(id = 1701000701, text = "さっぱり", romaji = "さっぱり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_168.ogg")
                option(id = 1701000702, text = "万一", romaji = "まんいち", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_169.ogg")
                option(id = 1701000703, text = "向く", romaji = "むく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_175.ogg")
            }
            challenge(id = 570000352, lessonId = 13622, type = ChallengeType.INTRO, question = "free", orderIndex = 0) {
                option(id = 1701000704, text = "無料", romaji = "むりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_176.ogg")
            }
            challenge(id = 570000353, lessonId = 13622, type = ChallengeType.INTRO, question = "master", orderIndex = 1) {
                option(id = 1701000705, text = "名人", romaji = "めいじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_177.ogg")
            }
            challenge(id = 570000354, lessonId = 13622, type = ChallengeType.INTRO, question = "person of higher status", orderIndex = 2) {
                option(id = 1701000706, text = "目上", romaji = "めうえ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_178.ogg")
            }
            challenge(id = 570000355, lessonId = 13622, type = ChallengeType.INTRO, question = "face", orderIndex = 3) {
                option(id = 1701000707, text = "面", romaji = "めん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_179.ogg")
            }
            challenge(id = 570000356, lessonId = 13622, type = ChallengeType.INTRO, question = "letter", orderIndex = 4) {
                option(id = 1701000708, text = "文字", romaji = "もじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_180.ogg")
            }
            challenge(id = 570000357, lessonId = 13622, type = ChallengeType.INTRO, question = "to raise", orderIndex = 5) {
                option(id = 1701000709, text = "持ち上げる", romaji = "もちあげる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_181.ogg")
            }
            challenge(id = 570000358, lessonId = 13622, type = ChallengeType.INTRO, question = "to use", orderIndex = 6) {
                option(id = 1701000710, text = "用いる", romaji = "もちいる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_182.ogg")
            }
            challenge(id = 570000359, lessonId = 13622, type = ChallengeType.INTRO, question = "to restore", orderIndex = 7) {
                option(id = 1701000711, text = "戻す", romaji = "もどす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_183.ogg")
            }
            challenge(id = 570000360, lessonId = 13622, type = ChallengeType.SELECT, question = "Which word means 'free'?", orderIndex = 8) {
                option(id = 1701000712, text = "名人", romaji = "めいじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_177.ogg")
                option(id = 1701000713, text = "無料", romaji = "むりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_176.ogg")
                option(id = 1701000714, text = "目上", romaji = "めうえ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_178.ogg")
            }
            challenge(id = 570000361, lessonId = 13622, type = ChallengeType.SELECT, question = "Which word means 'master'?", orderIndex = 9) {
                option(id = 1701000715, text = "名人", romaji = "めいじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_177.ogg")
                option(id = 1701000716, text = "無料", romaji = "むりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_176.ogg")
                option(id = 1701000717, text = "目上", romaji = "めうえ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_178.ogg")
            }
            challenge(id = 570000362, lessonId = 13622, type = ChallengeType.SELECT, question = "Which word means 'person of higher status'?", orderIndex = 10) {
                option(id = 1701000718, text = "名人", romaji = "めいじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_177.ogg")
                option(id = 1701000719, text = "無料", romaji = "むりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_176.ogg")
                option(id = 1701000720, text = "目上", romaji = "めうえ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_178.ogg")
            }
            challenge(id = 570000363, lessonId = 13622, type = ChallengeType.SELECT, question = "Which word means 'face'?", orderIndex = 11) {
                option(id = 1701000721, text = "名人", romaji = "めいじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_177.ogg")
                option(id = 1701000722, text = "無料", romaji = "むりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_176.ogg")
                option(id = 1701000723, text = "面", romaji = "めん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_179.ogg")
            }
            challenge(id = 570000364, lessonId = 13622, type = ChallengeType.SELECT, question = "Which word means 'letter'?", orderIndex = 12) {
                option(id = 1701000724, text = "名人", romaji = "めいじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_177.ogg")
                option(id = 1701000725, text = "文字", romaji = "もじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_180.ogg")
                option(id = 1701000726, text = "無料", romaji = "むりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_176.ogg")
            }
            challenge(id = 570000365, lessonId = 13622, type = ChallengeType.SELECT, question = "Which word means 'to raise'?", orderIndex = 13) {
                option(id = 1701000727, text = "名人", romaji = "めいじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_177.ogg")
                option(id = 1701000728, text = "持ち上げる", romaji = "もちあげる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_181.ogg")
                option(id = 1701000729, text = "無料", romaji = "むりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_176.ogg")
            }
            challenge(id = 570000366, lessonId = 13622, type = ChallengeType.SELECT, question = "Which word means 'to use'?", orderIndex = 14) {
                option(id = 1701000730, text = "名人", romaji = "めいじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_177.ogg")
                option(id = 1701000731, text = "無料", romaji = "むりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_176.ogg")
                option(id = 1701000732, text = "用いる", romaji = "もちいる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_182.ogg")
            }
            challenge(id = 570000367, lessonId = 13622, type = ChallengeType.SELECT, question = "Which word means 'to restore'?", orderIndex = 15) {
                option(id = 1701000733, text = "名人", romaji = "めいじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_177.ogg")
                option(id = 1701000734, text = "戻す", romaji = "もどす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_183.ogg")
                option(id = 1701000735, text = "無料", romaji = "むりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_176.ogg")
            }
            challenge(id = 570000368, lessonId = 13623, type = ChallengeType.INTRO, question = "things", orderIndex = 0) {
                option(id = 1701000736, text = "物事", romaji = "ものごと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_184.ogg")
            }
            challenge(id = 570000369, lessonId = 13623, type = ChallengeType.INTRO, question = "a little", orderIndex = 1) {
                option(id = 1701000737, text = "やや", romaji = "やや", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_185.ogg")
            }
            challenge(id = 570000370, lessonId = 13623, type = ChallengeType.INTRO, question = "to turn over", orderIndex = 2) {
                option(id = 1701000738, text = "譲る", romaji = "ゆずる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_186.ogg")
            }
            challenge(id = 570000371, lessonId = 13623, type = ChallengeType.INTRO, question = "dawn", orderIndex = 3) {
                option(id = 1701000739, text = "夜明け", romaji = "よあけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_187.ogg")
            }
            challenge(id = 570000372, lessonId = 13623, type = ChallengeType.INTRO, question = "season", orderIndex = 4) {
                option(id = 1701000740, text = "陽気", romaji = "ようき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_188.ogg")
            }
            challenge(id = 570000373, lessonId = 13623, type = ChallengeType.INTRO, question = "care", orderIndex = 5) {
                option(id = 1701000741, text = "用心", romaji = "ようじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_189.ogg")
            }
            challenge(id = 570000374, lessonId = 13623, type = ChallengeType.INTRO, question = "element", orderIndex = 6) {
                option(id = 1701000742, text = "要素", romaji = "ようそ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_190.ogg")
            }
            challenge(id = 570000375, lessonId = 13623, type = ChallengeType.INTRO, question = "gist", orderIndex = 7) {
                option(id = 1701000743, text = "要点", romaji = "ようてん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_191.ogg")
            }
            challenge(id = 570000376, lessonId = 13623, type = ChallengeType.SELECT, question = "Which word means 'things'?", orderIndex = 8) {
                option(id = 1701000744, text = "やや", romaji = "やや", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_185.ogg")
                option(id = 1701000745, text = "物事", romaji = "ものごと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_184.ogg")
                option(id = 1701000746, text = "譲る", romaji = "ゆずる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_186.ogg")
            }
            challenge(id = 570000377, lessonId = 13623, type = ChallengeType.SELECT, question = "Which word means 'a little'?", orderIndex = 9) {
                option(id = 1701000747, text = "やや", romaji = "やや", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_185.ogg")
                option(id = 1701000748, text = "物事", romaji = "ものごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_184.ogg")
                option(id = 1701000749, text = "譲る", romaji = "ゆずる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_186.ogg")
            }
            challenge(id = 570000378, lessonId = 13623, type = ChallengeType.SELECT, question = "Which word means 'to turn over'?", orderIndex = 10) {
                option(id = 1701000750, text = "やや", romaji = "やや", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_185.ogg")
                option(id = 1701000751, text = "物事", romaji = "ものごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_184.ogg")
                option(id = 1701000752, text = "譲る", romaji = "ゆずる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_186.ogg")
            }
            challenge(id = 570000379, lessonId = 13623, type = ChallengeType.SELECT, question = "Which word means 'dawn'?", orderIndex = 11) {
                option(id = 1701000753, text = "やや", romaji = "やや", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_185.ogg")
                option(id = 1701000754, text = "夜明け", romaji = "よあけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_187.ogg")
                option(id = 1701000755, text = "物事", romaji = "ものごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_184.ogg")
            }
            challenge(id = 570000380, lessonId = 13623, type = ChallengeType.SELECT, question = "Which word means 'season'?", orderIndex = 12) {
                option(id = 1701000756, text = "やや", romaji = "やや", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_185.ogg")
                option(id = 1701000757, text = "物事", romaji = "ものごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_184.ogg")
                option(id = 1701000758, text = "陽気", romaji = "ようき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_188.ogg")
            }
            challenge(id = 570000381, lessonId = 13623, type = ChallengeType.SELECT, question = "Which word means 'care'?", orderIndex = 13) {
                option(id = 1701000759, text = "やや", romaji = "やや", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_185.ogg")
                option(id = 1701000760, text = "物事", romaji = "ものごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_184.ogg")
                option(id = 1701000761, text = "用心", romaji = "ようじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_189.ogg")
            }
            challenge(id = 570000382, lessonId = 13623, type = ChallengeType.SELECT, question = "Which word means 'element'?", orderIndex = 14) {
                option(id = 1701000762, text = "やや", romaji = "やや", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_185.ogg")
                option(id = 1701000763, text = "物事", romaji = "ものごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_184.ogg")
                option(id = 1701000764, text = "要素", romaji = "ようそ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_190.ogg")
            }
            challenge(id = 570000383, lessonId = 13623, type = ChallengeType.SELECT, question = "Which word means 'gist'?", orderIndex = 15) {
                option(id = 1701000765, text = "やや", romaji = "やや", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_185.ogg")
                option(id = 1701000766, text = "物事", romaji = "ものごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_184.ogg")
                option(id = 1701000767, text = "要点", romaji = "ようてん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_191.ogg")
            }
            challenge(id = 570000384, lessonId = 13624, type = ChallengeType.INTRO, question = "expectation", orderIndex = 0) {
                option(id = 1701000768, text = "予期", romaji = "よき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_192.ogg")
            }
            challenge(id = 570000385, lessonId = 13624, type = ChallengeType.INTRO, question = "to cease", orderIndex = 1) {
                option(id = 1701000769, text = "止す", romaji = "よす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_193.ogg")
            }
            challenge(id = 570000386, lessonId = 13624, type = ChallengeType.INTRO, question = "midnight", orderIndex = 2) {
                option(id = 1701000770, text = "夜中", romaji = "よなか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_194.ogg")
            }
            challenge(id = 570000387, lessonId = 13624, type = ChallengeType.INTRO, question = "society", orderIndex = 3) {
                option(id = 1701000771, text = "世の中", romaji = "よのなか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_195.ogg")
            }
            challenge(id = 570000388, lessonId = 13624, type = ChallengeType.INTRO, question = "forecast", orderIndex = 4) {
                option(id = 1701000772, text = "予報", romaji = "よほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_196.ogg")
            }
            challenge(id = 570000389, lessonId = 13624, type = ChallengeType.INTRO, question = "profits", orderIndex = 5) {
                option(id = 1701000773, text = "利益", romaji = "りえき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_197.ogg")
            }
            challenge(id = 570000390, lessonId = 13624, type = ChallengeType.INTRO, question = "queue", orderIndex = 6) {
                option(id = 1701000774, text = "列", romaji = "れつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_198.ogg")
            }
            challenge(id = 570000391, lessonId = 13624, type = ChallengeType.INTRO, question = "consecutive", orderIndex = 7) {
                option(id = 1701000775, text = "連続", romaji = "れんぞく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_199.ogg")
            }
            challenge(id = 570000392, lessonId = 13624, type = ChallengeType.SELECT, question = "Which word means 'expectation'?", orderIndex = 8) {
                option(id = 1701000776, text = "予期", romaji = "よき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_192.ogg")
                option(id = 1701000777, text = "夜中", romaji = "よなか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_194.ogg")
                option(id = 1701000778, text = "止す", romaji = "よす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_193.ogg")
            }
            challenge(id = 570000393, lessonId = 13624, type = ChallengeType.SELECT, question = "Which word means 'to cease'?", orderIndex = 9) {
                option(id = 1701000779, text = "予期", romaji = "よき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_192.ogg")
                option(id = 1701000780, text = "夜中", romaji = "よなか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_194.ogg")
                option(id = 1701000781, text = "止す", romaji = "よす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_193.ogg")
            }
            challenge(id = 570000394, lessonId = 13624, type = ChallengeType.SELECT, question = "Which word means 'midnight'?", orderIndex = 10) {
                option(id = 1701000782, text = "予期", romaji = "よき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_192.ogg")
                option(id = 1701000783, text = "夜中", romaji = "よなか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_194.ogg")
                option(id = 1701000784, text = "止す", romaji = "よす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_193.ogg")
            }
            challenge(id = 570000395, lessonId = 13624, type = ChallengeType.SELECT, question = "Which word means 'society'?", orderIndex = 11) {
                option(id = 1701000785, text = "世の中", romaji = "よのなか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_195.ogg")
                option(id = 1701000786, text = "予期", romaji = "よき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_192.ogg")
                option(id = 1701000787, text = "止す", romaji = "よす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_193.ogg")
            }
            challenge(id = 570000396, lessonId = 13624, type = ChallengeType.SELECT, question = "Which word means 'forecast'?", orderIndex = 12) {
                option(id = 1701000788, text = "予報", romaji = "よほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_196.ogg")
                option(id = 1701000789, text = "予期", romaji = "よき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_192.ogg")
                option(id = 1701000790, text = "止す", romaji = "よす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_193.ogg")
            }
            challenge(id = 570000397, lessonId = 13624, type = ChallengeType.SELECT, question = "Which word means 'profits'?", orderIndex = 13) {
                option(id = 1701000791, text = "予期", romaji = "よき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_192.ogg")
                option(id = 1701000792, text = "利益", romaji = "りえき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_197.ogg")
                option(id = 1701000793, text = "止す", romaji = "よす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_193.ogg")
            }
            challenge(id = 570000398, lessonId = 13624, type = ChallengeType.SELECT, question = "Which word means 'queue'?", orderIndex = 14) {
                option(id = 1701000794, text = "予期", romaji = "よき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_192.ogg")
                option(id = 1701000795, text = "列", romaji = "れつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_198.ogg")
                option(id = 1701000796, text = "止す", romaji = "よす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_193.ogg")
            }
            challenge(id = 570000399, lessonId = 13624, type = ChallengeType.SELECT, question = "Which word means 'consecutive'?", orderIndex = 15) {
                option(id = 1701000797, text = "予期", romaji = "よき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_192.ogg")
                option(id = 1701000798, text = "止す", romaji = "よす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_193.ogg")
                option(id = 1701000799, text = "連続", romaji = "れんぞく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_199.ogg")
            }
            challenge(id = 570000400, lessonId = 13625, type = ChallengeType.INTRO, question = "controversy", orderIndex = 0) {
                option(id = 1701000800, text = "論争", romaji = "ろんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_200.ogg")
            }
            challenge(id = 570000401, lessonId = 13625, type = ChallengeType.INTRO, question = "thesis", orderIndex = 1) {
                option(id = 1701000801, text = "論文", romaji = "ろんぶん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_201.ogg")
            }
            challenge(id = 570000402, lessonId = 13625, type = ChallengeType.INTRO, question = "to branch off", orderIndex = 2) {
                option(id = 1701000802, text = "分かれる", romaji = "わかれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_202.ogg")
            }
            challenge(id = 570000403, lessonId = 13625, type = ChallengeType.INTRO, question = "to divide", orderIndex = 3) {
                option(id = 1701000803, text = "分ける", romaji = "わける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_203.ogg")
            }
            challenge(id = 570000404, lessonId = 13625, type = ChallengeType.INTRO, question = "disposition", orderIndex = 4) {
                option(id = 1701000804, text = "意地", romaji = "いじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_204.ogg")
            }
            challenge(id = 570000405, lessonId = 13625, type = ChallengeType.INTRO, question = "clothing", orderIndex = 5) {
                option(id = 1701000805, text = "衣料", romaji = "いりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_205.ogg")
            }
            challenge(id = 570000406, lessonId = 13625, type = ChallengeType.INTRO, question = "to lack", orderIndex = 6) {
                option(id = 1701000806, text = "欠く", romaji = "かく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_206.ogg")
            }
            challenge(id = 570000407, lessonId = 13625, type = ChallengeType.INTRO, question = "academic background", orderIndex = 7) {
                option(id = 1701000807, text = "学歴", romaji = "がくれき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_207.ogg")
            }
            challenge(id = 570000408, lessonId = 13625, type = ChallengeType.SELECT, question = "Which word means 'controversy'?", orderIndex = 8) {
                option(id = 1701000808, text = "分かれる", romaji = "わかれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_202.ogg")
                option(id = 1701000809, text = "論争", romaji = "ろんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_200.ogg")
                option(id = 1701000810, text = "論文", romaji = "ろんぶん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_201.ogg")
            }
            challenge(id = 570000409, lessonId = 13625, type = ChallengeType.SELECT, question = "Which word means 'thesis'?", orderIndex = 9) {
                option(id = 1701000811, text = "分かれる", romaji = "わかれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_202.ogg")
                option(id = 1701000812, text = "論争", romaji = "ろんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_200.ogg")
                option(id = 1701000813, text = "論文", romaji = "ろんぶん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_201.ogg")
            }
            challenge(id = 570000410, lessonId = 13625, type = ChallengeType.SELECT, question = "Which word means 'to branch off'?", orderIndex = 10) {
                option(id = 1701000814, text = "分かれる", romaji = "わかれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_202.ogg")
                option(id = 1701000815, text = "論争", romaji = "ろんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_200.ogg")
                option(id = 1701000816, text = "論文", romaji = "ろんぶん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_201.ogg")
            }
            challenge(id = 570000411, lessonId = 13625, type = ChallengeType.SELECT, question = "Which word means 'to divide'?", orderIndex = 11) {
                option(id = 1701000817, text = "分ける", romaji = "わける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_203.ogg")
                option(id = 1701000818, text = "論争", romaji = "ろんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_200.ogg")
                option(id = 1701000819, text = "論文", romaji = "ろんぶん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_201.ogg")
            }
            challenge(id = 570000412, lessonId = 13625, type = ChallengeType.SELECT, question = "Which word means 'disposition'?", orderIndex = 12) {
                option(id = 1701000820, text = "意地", romaji = "いじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_204.ogg")
                option(id = 1701000821, text = "論争", romaji = "ろんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_200.ogg")
                option(id = 1701000822, text = "論文", romaji = "ろんぶん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_201.ogg")
            }
            challenge(id = 570000413, lessonId = 13625, type = ChallengeType.SELECT, question = "Which word means 'clothing'?", orderIndex = 13) {
                option(id = 1701000823, text = "衣料", romaji = "いりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_205.ogg")
                option(id = 1701000824, text = "論争", romaji = "ろんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_200.ogg")
                option(id = 1701000825, text = "論文", romaji = "ろんぶん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_201.ogg")
            }
            challenge(id = 570000414, lessonId = 13625, type = ChallengeType.SELECT, question = "Which word means 'to lack'?", orderIndex = 14) {
                option(id = 1701000826, text = "欠く", romaji = "かく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_206.ogg")
                option(id = 1701000827, text = "論争", romaji = "ろんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_200.ogg")
                option(id = 1701000828, text = "論文", romaji = "ろんぶん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_201.ogg")
            }
            challenge(id = 570000415, lessonId = 13625, type = ChallengeType.SELECT, question = "Which word means 'academic background'?", orderIndex = 15) {
                option(id = 1701000829, text = "学歴", romaji = "がくれき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_207.ogg")
                option(id = 1701000830, text = "論争", romaji = "ろんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_200.ogg")
                option(id = 1701000831, text = "論文", romaji = "ろんぶん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_201.ogg")
            }
            challenge(id = 570000416, lessonId = 13626, type = ChallengeType.INTRO, question = "tidying up", orderIndex = 0) {
                option(id = 1701000832, text = "片付け", romaji = "かたづけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_208.ogg")
            }
            challenge(id = 570000417, lessonId = 13626, type = ChallengeType.INTRO, question = "mechanism", orderIndex = 1) {
                option(id = 1701000833, text = "機構", romaji = "きこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_209.ogg")
            }
            challenge(id = 570000418, lessonId = 13626, type = ChallengeType.INTRO, question = "opportunity", orderIndex = 2) {
                option(id = 1701000834, text = "契機", romaji = "けいき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_210.ogg")
            }
            challenge(id = 570000419, lessonId = 13626, type = ChallengeType.INTRO, question = "form", orderIndex = 3) {
                option(id = 1701000835, text = "形態", romaji = "けいたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_211.ogg")
            }
            challenge(id = 570000420, lessonId = 13626, type = ChallengeType.INTRO, question = "doing", orderIndex = 4) {
                option(id = 1701000836, text = "決行", romaji = "けっこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_212.ogg")
            }
            challenge(id = 570000421, lessonId = 13626, type = ChallengeType.INTRO, question = "public performance", orderIndex = 5) {
                option(id = 1701000837, text = "公演", romaji = "こうえん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_213.ogg")
            }
            challenge(id = 570000422, lessonId = 13626, type = ChallengeType.INTRO, question = "economizing", orderIndex = 6) {
                option(id = 1701000838, text = "節約", romaji = "せつやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_214.ogg")
            }
            challenge(id = 570000423, lessonId = 13626, type = ChallengeType.INTRO, question = "the former", orderIndex = 7) {
                option(id = 1701000839, text = "前者", romaji = "ぜんしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_215.ogg")
            }
            challenge(id = 570000424, lessonId = 13626, type = ChallengeType.SELECT, question = "Which word means 'tidying up'?", orderIndex = 8) {
                option(id = 1701000840, text = "契機", romaji = "けいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_210.ogg")
                option(id = 1701000841, text = "機構", romaji = "きこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_209.ogg")
                option(id = 1701000842, text = "片付け", romaji = "かたづけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_208.ogg")
            }
            challenge(id = 570000425, lessonId = 13626, type = ChallengeType.SELECT, question = "Which word means 'mechanism'?", orderIndex = 9) {
                option(id = 1701000843, text = "契機", romaji = "けいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_210.ogg")
                option(id = 1701000844, text = "機構", romaji = "きこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_209.ogg")
                option(id = 1701000845, text = "片付け", romaji = "かたづけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_208.ogg")
            }
            challenge(id = 570000426, lessonId = 13626, type = ChallengeType.SELECT, question = "Which word means 'opportunity'?", orderIndex = 10) {
                option(id = 1701000846, text = "契機", romaji = "けいき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_210.ogg")
                option(id = 1701000847, text = "機構", romaji = "きこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_209.ogg")
                option(id = 1701000848, text = "片付け", romaji = "かたづけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_208.ogg")
            }
            challenge(id = 570000427, lessonId = 13626, type = ChallengeType.SELECT, question = "Which word means 'form'?", orderIndex = 11) {
                option(id = 1701000849, text = "形態", romaji = "けいたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_211.ogg")
                option(id = 1701000850, text = "機構", romaji = "きこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_209.ogg")
                option(id = 1701000851, text = "片付け", romaji = "かたづけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_208.ogg")
            }
            challenge(id = 570000428, lessonId = 13626, type = ChallengeType.SELECT, question = "Which word means 'doing'?", orderIndex = 12) {
                option(id = 1701000852, text = "機構", romaji = "きこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_209.ogg")
                option(id = 1701000853, text = "決行", romaji = "けっこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_212.ogg")
                option(id = 1701000854, text = "片付け", romaji = "かたづけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_208.ogg")
            }
            challenge(id = 570000429, lessonId = 13626, type = ChallengeType.SELECT, question = "Which word means 'public performance'?", orderIndex = 13) {
                option(id = 1701000855, text = "公演", romaji = "こうえん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_213.ogg")
                option(id = 1701000856, text = "機構", romaji = "きこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_209.ogg")
                option(id = 1701000857, text = "片付け", romaji = "かたづけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_208.ogg")
            }
            challenge(id = 570000430, lessonId = 13626, type = ChallengeType.SELECT, question = "Which word means 'economizing'?", orderIndex = 14) {
                option(id = 1701000858, text = "機構", romaji = "きこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_209.ogg")
                option(id = 1701000859, text = "片付け", romaji = "かたづけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_208.ogg")
                option(id = 1701000860, text = "節約", romaji = "せつやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_214.ogg")
            }
            challenge(id = 570000431, lessonId = 13626, type = ChallengeType.SELECT, question = "Which word means 'the former'?", orderIndex = 15) {
                option(id = 1701000861, text = "前者", romaji = "ぜんしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_215.ogg")
                option(id = 1701000862, text = "機構", romaji = "きこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_209.ogg")
                option(id = 1701000863, text = "片付け", romaji = "かたづけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_208.ogg")
            }
            challenge(id = 570000432, lessonId = 13627, type = ChallengeType.INTRO, question = "succession", orderIndex = 0) {
                option(id = 1701000864, text = "相続", romaji = "そうぞく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_216.ogg")
            }
            challenge(id = 570000433, lessonId = 13627, type = ChallengeType.INTRO, question = "considerably", orderIndex = 1) {
                option(id = 1701000865, text = "相当", romaji = "そうとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_217.ogg")
            }
            challenge(id = 570000434, lessonId = 13627, type = ChallengeType.INTRO, question = "and then", orderIndex = 2) {
                option(id = 1701000866, text = "そして", romaji = "そして", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_218.ogg")
            }
            challenge(id = 570000435, lessonId = 13627, type = ChallengeType.INTRO, question = "the splitting image of", orderIndex = 3) {
                option(id = 1701000867, text = "そっくり", romaji = "そっくり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_219.ogg")
            }
            challenge(id = 570000436, lessonId = 13627, type = ChallengeType.INTRO, question = "softly", orderIndex = 4) {
                option(id = 1701000868, text = "そっと", romaji = "そっと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_220.ogg")
            }
            challenge(id = 570000437, lessonId = 13627, type = ChallengeType.INTRO, question = "to prepare", orderIndex = 5) {
                option(id = 1701000869, text = "備える", romaji = "そなえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_221.ogg")
            }
            challenge(id = 570000438, lessonId = 13627, type = ChallengeType.INTRO, question = "pair", orderIndex = 6) {
                option(id = 1701000870, text = "対", romaji = "たい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_222.ogg")
            }
            challenge(id = 570000439, lessonId = 13627, type = ChallengeType.INTRO, question = "title", orderIndex = 7) {
                option(id = 1701000871, text = "題", romaji = "だい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_223.ogg")
            }
            challenge(id = 570000440, lessonId = 13627, type = ChallengeType.SELECT, question = "Which word means 'succession'?", orderIndex = 8) {
                option(id = 1701000872, text = "そして", romaji = "そして", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_218.ogg")
                option(id = 1701000873, text = "相当", romaji = "そうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_217.ogg")
                option(id = 1701000874, text = "相続", romaji = "そうぞく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_216.ogg")
            }
            challenge(id = 570000441, lessonId = 13627, type = ChallengeType.SELECT, question = "Which word means 'considerably'?", orderIndex = 9) {
                option(id = 1701000875, text = "そして", romaji = "そして", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_218.ogg")
                option(id = 1701000876, text = "相当", romaji = "そうとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_217.ogg")
                option(id = 1701000877, text = "相続", romaji = "そうぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_216.ogg")
            }
            challenge(id = 570000442, lessonId = 13627, type = ChallengeType.SELECT, question = "Which word means 'and then'?", orderIndex = 10) {
                option(id = 1701000878, text = "そして", romaji = "そして", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_218.ogg")
                option(id = 1701000879, text = "相当", romaji = "そうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_217.ogg")
                option(id = 1701000880, text = "相続", romaji = "そうぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_216.ogg")
            }
            challenge(id = 570000443, lessonId = 13627, type = ChallengeType.SELECT, question = "Which word means 'the splitting image of'?", orderIndex = 11) {
                option(id = 1701000881, text = "そっくり", romaji = "そっくり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_219.ogg")
                option(id = 1701000882, text = "相当", romaji = "そうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_217.ogg")
                option(id = 1701000883, text = "相続", romaji = "そうぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_216.ogg")
            }
            challenge(id = 570000444, lessonId = 13627, type = ChallengeType.SELECT, question = "Which word means 'softly'?", orderIndex = 12) {
                option(id = 1701000884, text = "そっと", romaji = "そっと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_220.ogg")
                option(id = 1701000885, text = "相当", romaji = "そうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_217.ogg")
                option(id = 1701000886, text = "相続", romaji = "そうぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_216.ogg")
            }
            challenge(id = 570000445, lessonId = 13627, type = ChallengeType.SELECT, question = "Which word means 'to prepare'?", orderIndex = 13) {
                option(id = 1701000887, text = "備える", romaji = "そなえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_221.ogg")
                option(id = 1701000888, text = "相当", romaji = "そうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_217.ogg")
                option(id = 1701000889, text = "相続", romaji = "そうぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_216.ogg")
            }
            challenge(id = 570000446, lessonId = 13627, type = ChallengeType.SELECT, question = "Which word means 'pair'?", orderIndex = 14) {
                option(id = 1701000890, text = "対", romaji = "たい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_222.ogg")
                option(id = 1701000891, text = "相当", romaji = "そうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_217.ogg")
                option(id = 1701000892, text = "相続", romaji = "そうぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_216.ogg")
            }
            challenge(id = 570000447, lessonId = 13627, type = ChallengeType.SELECT, question = "Which word means 'title'?", orderIndex = 15) {
                option(id = 1701000893, text = "相当", romaji = "そうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_217.ogg")
                option(id = 1701000894, text = "相続", romaji = "そうぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_216.ogg")
                option(id = 1701000895, text = "題", romaji = "だい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_223.ogg")
            }
            challenge(id = 570000448, lessonId = 13628, type = ChallengeType.INTRO, question = "convention", orderIndex = 0) {
                option(id = 1701000896, text = "大会", romaji = "たいかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_224.ogg")
            }
            challenge(id = 570000449, lessonId = 13628, type = ChallengeType.INTRO, question = "atmosphere", orderIndex = 1) {
                option(id = 1701000897, text = "大気", romaji = "たいき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_225.ogg")
            }
            challenge(id = 570000450, lessonId = 13628, type = ChallengeType.INTRO, question = "price", orderIndex = 2) {
                option(id = 1701000898, text = "代金", romaji = "だいきん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_226.ogg")
            }
            challenge(id = 570000451, lessonId = 13628, type = ChallengeType.INTRO, question = "significant", orderIndex = 3) {
                option(id = 1701000899, text = "大した", romaji = "たいした", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_227.ogg")
            }
            challenge(id = 570000452, lessonId = 13628, type = ChallengeType.INTRO, question = "great war", orderIndex = 4) {
                option(id = 1701000900, text = "大戦", romaji = "たいせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_228.ogg")
            }
            challenge(id = 570000453, lessonId = 13628, type = ChallengeType.INTRO, question = "most of", orderIndex = 5) {
                option(id = 1701000901, text = "大半", romaji = "たいはん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_229.ogg")
            }
            challenge(id = 570000454, lessonId = 13628, type = ChallengeType.INTRO, question = "representative", orderIndex = 6) {
                option(id = 1701000902, text = "代表", romaji = "だいひょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_230.ogg")
            }
            challenge(id = 570000455, lessonId = 13628, type = ChallengeType.INTRO, question = "representation", orderIndex = 7) {
                option(id = 1701000903, text = "代理", romaji = "だいり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_231.ogg")
            }
            challenge(id = 570000456, lessonId = 13628, type = ChallengeType.SELECT, question = "Which word means 'convention'?", orderIndex = 8) {
                option(id = 1701000904, text = "代金", romaji = "だいきん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_226.ogg")
                option(id = 1701000905, text = "大会", romaji = "たいかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_224.ogg")
                option(id = 1701000906, text = "大気", romaji = "たいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_225.ogg")
            }
            challenge(id = 570000457, lessonId = 13628, type = ChallengeType.SELECT, question = "Which word means 'atmosphere'?", orderIndex = 9) {
                option(id = 1701000907, text = "代金", romaji = "だいきん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_226.ogg")
                option(id = 1701000908, text = "大会", romaji = "たいかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_224.ogg")
                option(id = 1701000909, text = "大気", romaji = "たいき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_225.ogg")
            }
            challenge(id = 570000458, lessonId = 13628, type = ChallengeType.SELECT, question = "Which word means 'price'?", orderIndex = 10) {
                option(id = 1701000910, text = "代金", romaji = "だいきん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_226.ogg")
                option(id = 1701000911, text = "大会", romaji = "たいかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_224.ogg")
                option(id = 1701000912, text = "大気", romaji = "たいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_225.ogg")
            }
            challenge(id = 570000459, lessonId = 13628, type = ChallengeType.SELECT, question = "Which word means 'significant'?", orderIndex = 11) {
                option(id = 1701000913, text = "大した", romaji = "たいした", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_227.ogg")
                option(id = 1701000914, text = "大会", romaji = "たいかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_224.ogg")
                option(id = 1701000915, text = "大気", romaji = "たいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_225.ogg")
            }
            challenge(id = 570000460, lessonId = 13628, type = ChallengeType.SELECT, question = "Which word means 'great war'?", orderIndex = 12) {
                option(id = 1701000916, text = "大会", romaji = "たいかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_224.ogg")
                option(id = 1701000917, text = "大戦", romaji = "たいせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_228.ogg")
                option(id = 1701000918, text = "大気", romaji = "たいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_225.ogg")
            }
            challenge(id = 570000461, lessonId = 13628, type = ChallengeType.SELECT, question = "Which word means 'most of'?", orderIndex = 13) {
                option(id = 1701000919, text = "大会", romaji = "たいかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_224.ogg")
                option(id = 1701000920, text = "大半", romaji = "たいはん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_229.ogg")
                option(id = 1701000921, text = "大気", romaji = "たいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_225.ogg")
            }
            challenge(id = 570000462, lessonId = 13628, type = ChallengeType.SELECT, question = "Which word means 'representative'?", orderIndex = 14) {
                option(id = 1701000922, text = "代表", romaji = "だいひょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_230.ogg")
                option(id = 1701000923, text = "大会", romaji = "たいかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_224.ogg")
                option(id = 1701000924, text = "大気", romaji = "たいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_225.ogg")
            }
            challenge(id = 570000463, lessonId = 13628, type = ChallengeType.SELECT, question = "Which word means 'representation'?", orderIndex = 15) {
                option(id = 1701000925, text = "代理", romaji = "だいり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_231.ogg")
                option(id = 1701000926, text = "大会", romaji = "たいかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_224.ogg")
                option(id = 1701000927, text = "大気", romaji = "たいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_225.ogg")
            }
            challenge(id = 570000464, lessonId = 13629, type = ChallengeType.INTRO, question = "to throw down", orderIndex = 0) {
                option(id = 1701000928, text = "倒す", romaji = "たおす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_232.ogg")
            }
            challenge(id = 570000465, lessonId = 13629, type = ChallengeType.INTRO, question = "house", orderIndex = 1) {
                option(id = 1701000929, text = "宅", romaji = "たく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_233.ogg")
            }
            challenge(id = 570000466, lessonId = 13629, type = ChallengeType.INTRO, question = "a little", orderIndex = 2) {
                option(id = 1701000930, text = "多少", romaji = "たしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_234.ogg")
            }
            challenge(id = 570000467, lessonId = 13629, type = ChallengeType.INTRO, question = "to stand up", orderIndex = 3) {
                option(id = 1701000931, text = "立ち上がる", romaji = "たちあがる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_235.ogg")
            }
            challenge(id = 570000468, lessonId = 13629, type = ChallengeType.INTRO, question = "standpoint", orderIndex = 4) {
                option(id = 1701000932, text = "立場", romaji = "たちば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_236.ogg")
            }
            challenge(id = 570000469, lessonId = 13629, type = ChallengeType.INTRO, question = "to reach", orderIndex = 5) {
                option(id = 1701000933, text = "達する", romaji = "たっする", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_237.ogg")
            }
            challenge(id = 570000470, lessonId = 13629, type = ChallengeType.INTRO, question = "full", orderIndex = 6) {
                option(id = 1701000934, text = "たっぷり", romaji = "たっぷり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_238.ogg")
            }
            challenge(id = 570000471, lessonId = 13629, type = ChallengeType.INTRO, question = "counter for occurrences", orderIndex = 7) {
                option(id = 1701000935, text = "度", romaji = "たび", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_239.ogg")
            }
            challenge(id = 570000472, lessonId = 13629, type = ChallengeType.SELECT, question = "Which word means 'to throw down'?", orderIndex = 8) {
                option(id = 1701000936, text = "倒す", romaji = "たおす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_232.ogg")
                option(id = 1701000937, text = "多少", romaji = "たしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_234.ogg")
                option(id = 1701000938, text = "宅", romaji = "たく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_233.ogg")
            }
            challenge(id = 570000473, lessonId = 13629, type = ChallengeType.SELECT, question = "Which word means 'house'?", orderIndex = 9) {
                option(id = 1701000939, text = "倒す", romaji = "たおす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_232.ogg")
                option(id = 1701000940, text = "多少", romaji = "たしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_234.ogg")
                option(id = 1701000941, text = "宅", romaji = "たく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_233.ogg")
            }
            challenge(id = 570000474, lessonId = 13629, type = ChallengeType.SELECT, question = "Which word means 'a little'?", orderIndex = 10) {
                option(id = 1701000942, text = "倒す", romaji = "たおす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_232.ogg")
                option(id = 1701000943, text = "多少", romaji = "たしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_234.ogg")
                option(id = 1701000944, text = "宅", romaji = "たく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_233.ogg")
            }
            challenge(id = 570000475, lessonId = 13629, type = ChallengeType.SELECT, question = "Which word means 'to stand up'?", orderIndex = 11) {
                option(id = 1701000945, text = "倒す", romaji = "たおす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_232.ogg")
                option(id = 1701000946, text = "宅", romaji = "たく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_233.ogg")
                option(id = 1701000947, text = "立ち上がる", romaji = "たちあがる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_235.ogg")
            }
            challenge(id = 570000476, lessonId = 13629, type = ChallengeType.SELECT, question = "Which word means 'standpoint'?", orderIndex = 12) {
                option(id = 1701000948, text = "倒す", romaji = "たおす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_232.ogg")
                option(id = 1701000949, text = "宅", romaji = "たく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_233.ogg")
                option(id = 1701000950, text = "立場", romaji = "たちば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_236.ogg")
            }
            challenge(id = 570000477, lessonId = 13629, type = ChallengeType.SELECT, question = "Which word means 'to reach'?", orderIndex = 13) {
                option(id = 1701000951, text = "倒す", romaji = "たおす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_232.ogg")
                option(id = 1701000952, text = "宅", romaji = "たく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_233.ogg")
                option(id = 1701000953, text = "達する", romaji = "たっする", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_237.ogg")
            }
            challenge(id = 570000478, lessonId = 13629, type = ChallengeType.SELECT, question = "Which word means 'full'?", orderIndex = 14) {
                option(id = 1701000954, text = "たっぷり", romaji = "たっぷり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_238.ogg")
                option(id = 1701000955, text = "倒す", romaji = "たおす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_232.ogg")
                option(id = 1701000956, text = "宅", romaji = "たく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_233.ogg")
            }
            challenge(id = 570000479, lessonId = 13629, type = ChallengeType.SELECT, question = "Which word means 'counter for occurrences'?", orderIndex = 15) {
                option(id = 1701000957, text = "倒す", romaji = "たおす", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_232.ogg")
                option(id = 1701000958, text = "宅", romaji = "たく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_233.ogg")
                option(id = 1701000959, text = "度", romaji = "たび", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_239.ogg")
            }
            challenge(id = 570000480, lessonId = 13630, type = ChallengeType.INTRO, question = "even number", orderIndex = 0) {
                option(id = 1701000960, text = "偶", romaji = "たま", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
            }
            challenge(id = 570000481, lessonId = 13630, type = ChallengeType.INTRO, question = "step", orderIndex = 1) {
                option(id = 1701000961, text = "段", romaji = "だん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
            }
            challenge(id = 570000482, lessonId = 13630, type = ChallengeType.INTRO, question = "young man", orderIndex = 2) {
                option(id = 1701000962, text = "男子", romaji = "だんし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_242.ogg")
            }
            challenge(id = 570000483, lessonId = 13630, type = ChallengeType.INTRO, question = "basement", orderIndex = 3) {
                option(id = 1701000963, text = "地下", romaji = "ちか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_243.ogg")
            }
            challenge(id = 570000484, lessonId = 13630, type = ChallengeType.INTRO, question = "prefectural governor", orderIndex = 4) {
                option(id = 1701000964, text = "知事", romaji = "ちじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_244.ogg")
            }
            challenge(id = 570000485, lessonId = 13630, type = ChallengeType.INTRO, question = "intelligence", orderIndex = 5) {
                option(id = 1701000965, text = "知能", romaji = "ちのう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_245.ogg")
            }
            challenge(id = 570000486, lessonId = 13630, type = ChallengeType.INTRO, question = "area", orderIndex = 6) {
                option(id = 1701000966, text = "地方", romaji = "ちほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_246.ogg")
            }
            challenge(id = 570000487, lessonId = 13630, type = ChallengeType.INTRO, question = "tea", orderIndex = 7) {
                option(id = 1701000967, text = "茶", romaji = "ちゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_247.ogg")
            }
            challenge(id = 570000488, lessonId = 13630, type = ChallengeType.INTRO, question = "middle school", orderIndex = 8) {
                option(id = 1701000968, text = "中学", romaji = "ちゅうがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_248.ogg")
            }
            challenge(id = 570000489, lessonId = 13630, type = ChallengeType.INTRO, question = "used", orderIndex = 9) {
                option(id = 1701000969, text = "中古", romaji = "ちゅうこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_249.ogg")
            }
            challenge(id = 570000490, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'even number'?", orderIndex = 10) {
                option(id = 1701000970, text = "偶", romaji = "たま", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000971, text = "段", romaji = "だん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
                option(id = 1701000972, text = "男子", romaji = "だんし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_242.ogg")
            }
            challenge(id = 570000491, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'step'?", orderIndex = 11) {
                option(id = 1701000973, text = "偶", romaji = "たま", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000974, text = "段", romaji = "だん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
                option(id = 1701000975, text = "男子", romaji = "だんし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_242.ogg")
            }
            challenge(id = 570000492, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'young man'?", orderIndex = 12) {
                option(id = 1701000976, text = "偶", romaji = "たま", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000977, text = "段", romaji = "だん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
                option(id = 1701000978, text = "男子", romaji = "だんし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_242.ogg")
            }
            challenge(id = 570000493, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'basement'?", orderIndex = 13) {
                option(id = 1701000979, text = "偶", romaji = "たま", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000980, text = "地下", romaji = "ちか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_243.ogg")
                option(id = 1701000981, text = "段", romaji = "だん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
            }
            challenge(id = 570000494, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'prefectural governor'?", orderIndex = 14) {
                option(id = 1701000982, text = "偶", romaji = "たま", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000983, text = "段", romaji = "だん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
                option(id = 1701000984, text = "知事", romaji = "ちじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_244.ogg")
            }
            challenge(id = 570000495, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'intelligence'?", orderIndex = 15) {
                option(id = 1701000985, text = "偶", romaji = "たま", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000986, text = "段", romaji = "だん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
                option(id = 1701000987, text = "知能", romaji = "ちのう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_245.ogg")
            }
            challenge(id = 570000496, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'area'?", orderIndex = 16) {
                option(id = 1701000988, text = "偶", romaji = "たま", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000989, text = "地方", romaji = "ちほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_246.ogg")
                option(id = 1701000990, text = "段", romaji = "だん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
            }
            challenge(id = 570000497, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'tea'?", orderIndex = 17) {
                option(id = 1701000991, text = "偶", romaji = "たま", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000992, text = "段", romaji = "だん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
                option(id = 1701000993, text = "茶", romaji = "ちゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_247.ogg")
            }
            challenge(id = 570000498, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'middle school'?", orderIndex = 18) {
                option(id = 1701000994, text = "中学", romaji = "ちゅうがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_248.ogg")
                option(id = 1701000995, text = "偶", romaji = "たま", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000996, text = "段", romaji = "だん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
            }
            challenge(id = 570000499, lessonId = 13630, type = ChallengeType.SELECT, question = "Which word means 'used'?", orderIndex = 19) {
                option(id = 1701000997, text = "中古", romaji = "ちゅうこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_249.ogg")
                option(id = 1701000998, text = "偶", romaji = "たま", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_240.ogg")
                option(id = 1701000999, text = "段", romaji = "だん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_241.ogg")
            }
            challenge(id = 570000500, lessonId = 13631, type = ChallengeType.STORY, question = "What do volunteers do?", orderIndex = 0, passageId = 33000001) {
                option(id = 1701001000, text = "Help elderly people, clean parks, and teach children", correct = true)
                option(id = 1701001001, text = "Sell handmade clothes and food at local weekend markets", correct = false)
                option(id = 1701001002, text = "Build new roads", correct = false)
            }
            challenge(id = 570000501, lessonId = 13631, type = ChallengeType.STORY, question = "What do experts say is important?", orderIndex = 1, passageId = 33000001) {
                option(id = 1701001003, text = "Cooperating with public services", correct = true)
                option(id = 1701001004, text = "Replacing all government services", correct = false)
                option(id = 1701001005, text = "Only volunteering once a year", correct = false)
            }
            challenge(id = 570000502, lessonId = 13631, type = ChallengeType.STORY, question = "What benefit does volunteering give?", orderIndex = 2, passageId = 33000001) {
                option(id = 1701001006, text = "Chances to meet local people and feel useful", correct = true)
                option(id = 1701001007, text = "A guaranteed high monthly salary from city hall", correct = false)
                option(id = 1701001008, text = "Free bus tickets", correct = false)
            }
            challenge(id = 570000503, lessonId = 13631, type = ChallengeType.STORY, question = "What do scientists do to check results?", orderIndex = 3, passageId = 33000002) {
                option(id = 1701001009, text = "Observe and experiment", correct = true)
                option(id = 1701001010, text = "Share rumours", correct = false)
                option(id = 1701001011, text = "Avoid looking at data", correct = false)
            }
            challenge(id = 570000504, lessonId = 13631, type = ChallengeType.STORY, question = "What should we think about surprising news?", orderIndex = 4, passageId = 33000002) {
                option(id = 1701001012, text = "Who wrote it and whether there is evidence", correct = true)
                option(id = 1701001013, text = "Whether our friends like it", correct = false)
                option(id = 1701001014, text = "Whether it is easy to share", correct = false)
            }
            challenge(id = 570000505, lessonId = 13631, type = ChallengeType.STORY, question = "What does learning to discuss at school help people do?", orderIndex = 5, passageId = 33000002) {
                option(id = 1701001015, text = "Explain opinions calmly and respect others", correct = true)
                option(id = 1701001016, text = "Win every debate without changing your own view", correct = false)
                option(id = 1701001017, text = "Avoid asking questions", correct = false)
            }
            challenge(id = 570002000, lessonId = 13631, type = ChallengeType.SELECT, question = "Complete: 'この漢字は ___ ことができます。' ('I can read this kanji.')", orderIndex = 6, heldOut = true, grammaticalFocus = "ja.ability_polite", ruleText = "ことができる attaches to the dictionary form: 読む. 読んで is the te-form, and 読みました is polite past.") {
                option(id = 1701003000, text = "読む", correct = true)
                option(id = 1701003001, text = "読んで", correct = false, errorTag = "WRONG_FORM")
                option(id = 1701003002, text = "読みました", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 570002001, lessonId = 13631, type = ChallengeType.SELECT, question = "Complete: 'もっと勉強___、合格できますよ。' ('If you study more, you can pass.')", orderIndex = 7, heldOut = true, grammaticalFocus = "ja.conditional_ba", ruleText = "Conditional 〜ば for する is すれば. して is the te-form, and しましょう means 'let's do'.") {
                option(id = 1701003004, text = "すれば", correct = true)
                option(id = 1701003005, text = "して", correct = false, errorTag = "WRONG_FORM")
                option(id = 1701003006, text = "しましょう", correct = false, errorTag = "WRONG_REGISTER")
            }
            passage(id = 33000001, title = "ボランティア活動", body = "最近、地域のボランティア活動に参加する人が増えています。活動の内容はさまざまで、お年寄りの話し相手になったり、公園の掃除をしたり、子どもに勉強を教えたりします。ボランティアはお金をもらう仕事ではありませんが、地域の人と知り合う機会になり、生活にやりがいを感じることができます。ただ、専門家は、ボランティアだけに頼るのではなく、行政のサービスと協力して活動を続けることが大切だと言っています。一人が月に一度でも参加すれば、地域はもっと住みやすくなるでしょう。", orderIndex = 0, lessonId = 13631, audioSrc = "asset:///audio/ja/ja_n3b_passage_33000001.ogg")
            passage(id = 33000002, title = "科学と情報", body = "インターネットで情報を調べることは便利ですが、すべてが正しいとは限りません。科学者は、観察や実験をして、結果が本当に正しいかどうかを確かめます。また、間違いが見つかったときは、それを認めてやり直すことも大切にしています。私たちも、驚くようなニュースを読んだときは、誰が書いたのか、ほかに証拠があるかを考える必要があります。学校で議論の方法を学ぶと、自分の意見を冷静に説明し、相手の考えも尊重できるようになります。情報をうのみにしない習慣が、よりよい社会を作る第一歩になるでしょう。", orderIndex = 1, lessonId = 13631, audioSrc = "asset:///audio/ja/ja_n3b_passage_33000002.ogg")
            },
            unit(id = 53, courseId = 2, title = "Unit 22: Japanese N3 Vocabulary IV", description = "Negotiation, memory and study habits at N3 level", orderIndex = 21) {
            lesson(id = 13632, title = "Vocabulary: 中止 - 散る", orderIndex = 0)
            lesson(id = 13633, title = "Vocabulary: 通過 - 定期", orderIndex = 1)
            lesson(id = 13634, title = "Vocabulary: 停電 - 問い", orderIndex = 2)
            lesson(id = 13635, title = "Vocabulary: 同時 - 飛び出す", orderIndex = 3)
            lesson(id = 13636, title = "Vocabulary: 友 - 日本", orderIndex = 4)
            lesson(id = 13637, title = "Vocabulary: 入場 - 乗せる", orderIndex = 5)
            lesson(id = 13638, title = "Vocabulary: 除く - ばったり", orderIndex = 6)
            lesson(id = 13639, title = "Vocabulary: 発表 - 一人一人", orderIndex = 7)
            lesson(id = 13640, title = "Vocabulary: 表 - 不幸", orderIndex = 8)
            lesson(id = 13641, title = "Vocabulary: 節 - ぶつける", orderIndex = 9)
            lesson(id = 13642, title = "Vocabulary: 不平 - 他", orderIndex = 10)
            lesson(id = 13643, title = "Vocabulary: 本当 - 交じる", orderIndex = 11)
            lesson(id = 13644, title = "Vocabulary: 全く - 退学", orderIndex = 12)
            lesson(id = 13645, title = "Vocabulary: 高まる - 図る", orderIndex = 13)
            lesson(id = 13646, title = "Vocabulary: 広まる - 資源", orderIndex = 14)
            lesson(id = 13647, title = "Vocabulary: 支出 - 収穫", orderIndex = 15)
            lesson(id = 13648, title = "Vocabulary: 宗教 - 首都", orderIndex = 16)
            lesson(id = 13649, title = "Vocabulary: 主婦 - 症状", orderIndex = 17)
            lesson(id = 13650, title = "Vocabulary: 上等 - 食欲", orderIndex = 18)
            lesson(id = 13651, title = "Vocabulary: 食糧 - 親戚", orderIndex = 19)
            lesson(id = 13652, title = "Vocabulary: 心臓 - 筋", orderIndex = 20)
            lesson(id = 13653, title = "Vocabulary: 澄む - 制度", orderIndex = 21)
            lesson(id = 13654, title = "Vocabulary: 製品 - 汗", orderIndex = 22)
            lesson(id = 13655, title = "Vocabulary: 温まる - 哀れ", orderIndex = 23)
            lesson(id = 13656, title = "Vocabulary: 委員 - 一種", orderIndex = 24)
            lesson(id = 13657, title = "Vocabulary: 一瞬 - 祝い", orderIndex = 25)
            lesson(id = 13658, title = "Vocabulary: 祝う - 餌", orderIndex = 26)
            lesson(id = 13659, title = "Vocabulary: 延期 - 沖", orderIndex = 27)
            lesson(id = 13660, title = "Vocabulary: 幼い - 開始", orderIndex = 28)
            lesson(id = 13661, title = "Vocabulary: 解釈 - 籠", orderIndex = 29)
            lesson(id = 13662, title = "Vocabulary: 囲む - 株", orderIndex = 30)
            lesson(id = 13663, title = "Reading: 交渉と協力", orderIndex = 31)
            challenge(id = 570000506, lessonId = 13632, type = ChallengeType.INTRO, question = "suspension", orderIndex = 0) {
                option(id = 1701001018, text = "中止", romaji = "ちゅうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_250.ogg")
            }
            challenge(id = 570000507, lessonId = 13632, type = ChallengeType.INTRO, question = "center", orderIndex = 1) {
                option(id = 1701001019, text = "中心", romaji = "ちゅうしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_251.ogg")
            }
            challenge(id = 570000508, lessonId = 13632, type = ChallengeType.INTRO, question = "long time period", orderIndex = 2) {
                option(id = 1701001020, text = "長期", romaji = "ちょうき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_252.ogg")
            }
            challenge(id = 570000509, lessonId = 13632, type = ChallengeType.INTRO, question = "condition", orderIndex = 3) {
                option(id = 1701001021, text = "調子", romaji = "ちょうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_253.ogg")
            }
            challenge(id = 570000510, lessonId = 13632, type = ChallengeType.INTRO, question = "top", orderIndex = 4) {
                option(id = 1701001022, text = "頂上", romaji = "ちょうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_254.ogg")
            }
            challenge(id = 570000511, lessonId = 13632, type = ChallengeType.INTRO, question = "direct", orderIndex = 5) {
                option(id = 1701001023, text = "直接", romaji = "ちょくせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_255.ogg")
            }
            challenge(id = 570000512, lessonId = 13632, type = ChallengeType.INTRO, question = "to scatter", orderIndex = 6) {
                option(id = 1701001024, text = "散らす", romaji = "ちらす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_256.ogg")
            }
            challenge(id = 570000513, lessonId = 13632, type = ChallengeType.INTRO, question = "to fall", orderIndex = 7) {
                option(id = 1701001025, text = "散る", romaji = "ちる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_257.ogg")
            }
            challenge(id = 570000514, lessonId = 13632, type = ChallengeType.SELECT, question = "Which word means 'suspension'?", orderIndex = 8) {
                option(id = 1701001026, text = "中心", romaji = "ちゅうしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_251.ogg")
                option(id = 1701001027, text = "中止", romaji = "ちゅうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_250.ogg")
                option(id = 1701001028, text = "長期", romaji = "ちょうき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_252.ogg")
            }
            challenge(id = 570000515, lessonId = 13632, type = ChallengeType.SELECT, question = "Which word means 'center'?", orderIndex = 9) {
                option(id = 1701001029, text = "中心", romaji = "ちゅうしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_251.ogg")
                option(id = 1701001030, text = "中止", romaji = "ちゅうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_250.ogg")
                option(id = 1701001031, text = "長期", romaji = "ちょうき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_252.ogg")
            }
            challenge(id = 570000516, lessonId = 13632, type = ChallengeType.SELECT, question = "Which word means 'long time period'?", orderIndex = 10) {
                option(id = 1701001032, text = "中心", romaji = "ちゅうしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_251.ogg")
                option(id = 1701001033, text = "中止", romaji = "ちゅうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_250.ogg")
                option(id = 1701001034, text = "長期", romaji = "ちょうき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_252.ogg")
            }
            challenge(id = 570000517, lessonId = 13632, type = ChallengeType.SELECT, question = "Which word means 'condition'?", orderIndex = 11) {
                option(id = 1701001035, text = "中心", romaji = "ちゅうしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_251.ogg")
                option(id = 1701001036, text = "中止", romaji = "ちゅうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_250.ogg")
                option(id = 1701001037, text = "調子", romaji = "ちょうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_253.ogg")
            }
            challenge(id = 570000518, lessonId = 13632, type = ChallengeType.SELECT, question = "Which word means 'top'?", orderIndex = 12) {
                option(id = 1701001038, text = "中心", romaji = "ちゅうしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_251.ogg")
                option(id = 1701001039, text = "中止", romaji = "ちゅうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_250.ogg")
                option(id = 1701001040, text = "頂上", romaji = "ちょうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_254.ogg")
            }
            challenge(id = 570000519, lessonId = 13632, type = ChallengeType.SELECT, question = "Which word means 'direct'?", orderIndex = 13) {
                option(id = 1701001041, text = "中心", romaji = "ちゅうしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_251.ogg")
                option(id = 1701001042, text = "中止", romaji = "ちゅうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_250.ogg")
                option(id = 1701001043, text = "直接", romaji = "ちょくせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_255.ogg")
            }
            challenge(id = 570000520, lessonId = 13632, type = ChallengeType.SELECT, question = "Which word means 'to scatter'?", orderIndex = 14) {
                option(id = 1701001044, text = "中心", romaji = "ちゅうしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_251.ogg")
                option(id = 1701001045, text = "中止", romaji = "ちゅうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_250.ogg")
                option(id = 1701001046, text = "散らす", romaji = "ちらす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_256.ogg")
            }
            challenge(id = 570000521, lessonId = 13632, type = ChallengeType.SELECT, question = "Which word means 'to fall'?", orderIndex = 15) {
                option(id = 1701001047, text = "中心", romaji = "ちゅうしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_251.ogg")
                option(id = 1701001048, text = "中止", romaji = "ちゅうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_250.ogg")
                option(id = 1701001049, text = "散る", romaji = "ちる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_257.ogg")
            }
            challenge(id = 570000522, lessonId = 13633, type = ChallengeType.INTRO, question = "passage through", orderIndex = 0) {
                option(id = 1701001050, text = "通過", romaji = "つうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_258.ogg")
            }
            challenge(id = 570000523, lessonId = 13633, type = ChallengeType.INTRO, question = "commuting to school", orderIndex = 1) {
                option(id = 1701001051, text = "通学", romaji = "つうがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_259.ogg")
            }
            challenge(id = 570000524, lessonId = 13633, type = ChallengeType.INTRO, question = "commuting to work", orderIndex = 2) {
                option(id = 1701001052, text = "通勤", romaji = "つうきん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_260.ogg")
            }
            challenge(id = 570000525, lessonId = 13633, type = ChallengeType.INTRO, question = "passage", orderIndex = 3) {
                option(id = 1701001053, text = "通行", romaji = "つうこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_261.ogg")
            }
            challenge(id = 570000526, lessonId = 13633, type = ChallengeType.INTRO, question = "correspondence", orderIndex = 4) {
                option(id = 1701001054, text = "通信", romaji = "つうしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_262.ogg")
            }
            challenge(id = 570000527, lessonId = 13633, type = ChallengeType.INTRO, question = "to rank next to", orderIndex = 5) {
                option(id = 1701001055, text = "次ぐ", romaji = "つぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_263.ogg")
            }
            challenge(id = 570000528, lessonId = 13633, type = ChallengeType.INTRO, question = "meeting", orderIndex = 6) {
                option(id = 1701001056, text = "出会い", romaji = "であい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_264.ogg")
            }
            challenge(id = 570000529, lessonId = 13633, type = ChallengeType.INTRO, question = "fixed term", orderIndex = 7) {
                option(id = 1701001057, text = "定期", romaji = "ていき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_265.ogg")
            }
            challenge(id = 570000530, lessonId = 13633, type = ChallengeType.SELECT, question = "Which word means 'passage through'?", orderIndex = 8) {
                option(id = 1701001058, text = "通勤", romaji = "つうきん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_260.ogg")
                option(id = 1701001059, text = "通学", romaji = "つうがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_259.ogg")
                option(id = 1701001060, text = "通過", romaji = "つうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_258.ogg")
            }
            challenge(id = 570000531, lessonId = 13633, type = ChallengeType.SELECT, question = "Which word means 'commuting to school'?", orderIndex = 9) {
                option(id = 1701001061, text = "通勤", romaji = "つうきん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_260.ogg")
                option(id = 1701001062, text = "通学", romaji = "つうがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_259.ogg")
                option(id = 1701001063, text = "通過", romaji = "つうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_258.ogg")
            }
            challenge(id = 570000532, lessonId = 13633, type = ChallengeType.SELECT, question = "Which word means 'commuting to work'?", orderIndex = 10) {
                option(id = 1701001064, text = "通勤", romaji = "つうきん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_260.ogg")
                option(id = 1701001065, text = "通学", romaji = "つうがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_259.ogg")
                option(id = 1701001066, text = "通過", romaji = "つうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_258.ogg")
            }
            challenge(id = 570000533, lessonId = 13633, type = ChallengeType.SELECT, question = "Which word means 'passage'?", orderIndex = 11) {
                option(id = 1701001067, text = "通学", romaji = "つうがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_259.ogg")
                option(id = 1701001068, text = "通行", romaji = "つうこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_261.ogg")
                option(id = 1701001069, text = "通過", romaji = "つうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_258.ogg")
            }
            challenge(id = 570000534, lessonId = 13633, type = ChallengeType.SELECT, question = "Which word means 'correspondence'?", orderIndex = 12) {
                option(id = 1701001070, text = "通信", romaji = "つうしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_262.ogg")
                option(id = 1701001071, text = "通学", romaji = "つうがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_259.ogg")
                option(id = 1701001072, text = "通過", romaji = "つうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_258.ogg")
            }
            challenge(id = 570000535, lessonId = 13633, type = ChallengeType.SELECT, question = "Which word means 'to rank next to'?", orderIndex = 13) {
                option(id = 1701001073, text = "次ぐ", romaji = "つぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_263.ogg")
                option(id = 1701001074, text = "通学", romaji = "つうがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_259.ogg")
                option(id = 1701001075, text = "通過", romaji = "つうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_258.ogg")
            }
            challenge(id = 570000536, lessonId = 13633, type = ChallengeType.SELECT, question = "Which word means 'meeting'?", orderIndex = 14) {
                option(id = 1701001076, text = "出会い", romaji = "であい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_264.ogg")
                option(id = 1701001077, text = "通学", romaji = "つうがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_259.ogg")
                option(id = 1701001078, text = "通過", romaji = "つうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_258.ogg")
            }
            challenge(id = 570000537, lessonId = 13633, type = ChallengeType.SELECT, question = "Which word means 'fixed term'?", orderIndex = 15) {
                option(id = 1701001079, text = "定期", romaji = "ていき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_265.ogg")
                option(id = 1701001080, text = "通学", romaji = "つうがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_259.ogg")
                option(id = 1701001081, text = "通過", romaji = "つうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_258.ogg")
            }
            challenge(id = 570000538, lessonId = 13634, type = ChallengeType.INTRO, question = "failure of electricity", orderIndex = 0) {
                option(id = 1701001082, text = "停電", romaji = "ていでん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_266.ogg")
            }
            challenge(id = 570000539, lessonId = 13634, type = ChallengeType.INTRO, question = "incident happening", orderIndex = 1) {
                option(id = 1701001083, text = "出来事", romaji = "できごと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_267.ogg")
            }
            challenge(id = 570000540, lessonId = 13634, type = ChallengeType.INTRO, question = "conjuring trick", orderIndex = 2) {
                option(id = 1701001084, text = "手品", romaji = "てじな", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_268.ogg")
            }
            challenge(id = 570000541, lessonId = 13634, type = ChallengeType.INTRO, question = "help", orderIndex = 3) {
                option(id = 1701001085, text = "手伝い", romaji = "てつだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_269.ogg")
            }
            challenge(id = 570000542, lessonId = 13634, type = ChallengeType.INTRO, question = "electron", orderIndex = 4) {
                option(id = 1701001086, text = "電子", romaji = "でんし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_270.ogg")
            }
            challenge(id = 570000543, lessonId = 13634, type = ChallengeType.INTRO, question = "tradition", orderIndex = 5) {
                option(id = 1701001087, text = "伝統", romaji = "でんとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_271.ogg")
            }
            challenge(id = 570000544, lessonId = 13634, type = ChallengeType.INTRO, question = "nature", orderIndex = 6) {
                option(id = 1701001088, text = "天然", romaji = "てんねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_272.ogg")
            }
            challenge(id = 570000545, lessonId = 13634, type = ChallengeType.INTRO, question = "question", orderIndex = 7) {
                option(id = 1701001089, text = "問い", romaji = "とい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_273.ogg")
            }
            challenge(id = 570000546, lessonId = 13634, type = ChallengeType.SELECT, question = "Which word means 'failure of electricity'?", orderIndex = 8) {
                option(id = 1701001090, text = "停電", romaji = "ていでん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_266.ogg")
                option(id = 1701001091, text = "出来事", romaji = "できごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_267.ogg")
                option(id = 1701001092, text = "手品", romaji = "てじな", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_268.ogg")
            }
            challenge(id = 570000547, lessonId = 13634, type = ChallengeType.SELECT, question = "Which word means 'incident happening'?", orderIndex = 9) {
                option(id = 1701001093, text = "停電", romaji = "ていでん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_266.ogg")
                option(id = 1701001094, text = "出来事", romaji = "できごと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_267.ogg")
                option(id = 1701001095, text = "手品", romaji = "てじな", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_268.ogg")
            }
            challenge(id = 570000548, lessonId = 13634, type = ChallengeType.SELECT, question = "Which word means 'conjuring trick'?", orderIndex = 10) {
                option(id = 1701001096, text = "停電", romaji = "ていでん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_266.ogg")
                option(id = 1701001097, text = "出来事", romaji = "できごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_267.ogg")
                option(id = 1701001098, text = "手品", romaji = "てじな", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_268.ogg")
            }
            challenge(id = 570000549, lessonId = 13634, type = ChallengeType.SELECT, question = "Which word means 'help'?", orderIndex = 11) {
                option(id = 1701001099, text = "停電", romaji = "ていでん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_266.ogg")
                option(id = 1701001100, text = "出来事", romaji = "できごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_267.ogg")
                option(id = 1701001101, text = "手伝い", romaji = "てつだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_269.ogg")
            }
            challenge(id = 570000550, lessonId = 13634, type = ChallengeType.SELECT, question = "Which word means 'electron'?", orderIndex = 12) {
                option(id = 1701001102, text = "停電", romaji = "ていでん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_266.ogg")
                option(id = 1701001103, text = "出来事", romaji = "できごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_267.ogg")
                option(id = 1701001104, text = "電子", romaji = "でんし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_270.ogg")
            }
            challenge(id = 570000551, lessonId = 13634, type = ChallengeType.SELECT, question = "Which word means 'tradition'?", orderIndex = 13) {
                option(id = 1701001105, text = "伝統", romaji = "でんとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_271.ogg")
                option(id = 1701001106, text = "停電", romaji = "ていでん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_266.ogg")
                option(id = 1701001107, text = "出来事", romaji = "できごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_267.ogg")
            }
            challenge(id = 570000552, lessonId = 13634, type = ChallengeType.SELECT, question = "Which word means 'nature'?", orderIndex = 14) {
                option(id = 1701001108, text = "停電", romaji = "ていでん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_266.ogg")
                option(id = 1701001109, text = "出来事", romaji = "できごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_267.ogg")
                option(id = 1701001110, text = "天然", romaji = "てんねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_272.ogg")
            }
            challenge(id = 570000553, lessonId = 13634, type = ChallengeType.SELECT, question = "Which word means 'question'?", orderIndex = 15) {
                option(id = 1701001111, text = "停電", romaji = "ていでん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_266.ogg")
                option(id = 1701001112, text = "出来事", romaji = "できごと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_267.ogg")
                option(id = 1701001113, text = "問い", romaji = "とい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_273.ogg")
            }
            challenge(id = 570000554, lessonId = 13635, type = ChallengeType.INTRO, question = "simultaneous", orderIndex = 0) {
                option(id = 1701001114, text = "同時", romaji = "どうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_274.ogg")
            }
            challenge(id = 570000555, lessonId = 13635, type = ChallengeType.INTRO, question = "to pass", orderIndex = 1) {
                option(id = 1701001115, text = "通り過ぎる", romaji = "とおりすぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_275.ogg")
            }
            challenge(id = 570000556, lessonId = 13635, type = ChallengeType.INTRO, question = "to retreat", orderIndex = 2) {
                option(id = 1701001116, text = "退く", romaji = "どく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_276.ogg")
            }
            challenge(id = 570000557, lessonId = 13635, type = ChallengeType.INTRO, question = "forte", orderIndex = 3) {
                option(id = 1701001117, text = "特長", romaji = "とくちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_277.ogg")
            }
            challenge(id = 570000558, lessonId = 13635, type = ChallengeType.INTRO, question = "to come untied", orderIndex = 4) {
                option(id = 1701001118, text = "解ける", romaji = "とける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_278.ogg")
            }
            challenge(id = 570000559, lessonId = 13635, type = ChallengeType.INTRO, question = "plot of land", orderIndex = 5) {
                option(id = 1701001119, text = "土地", romaji = "とち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_279.ogg")
            }
            challenge(id = 570000560, lessonId = 13635, type = ChallengeType.INTRO, question = "to skip over", orderIndex = 6) {
                option(id = 1701001120, text = "飛ばす", romaji = "とばす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_280.ogg")
            }
            challenge(id = 570000561, lessonId = 13635, type = ChallengeType.INTRO, question = "to jump out", orderIndex = 7) {
                option(id = 1701001121, text = "飛び出す", romaji = "とびだす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_281.ogg")
            }
            challenge(id = 570000562, lessonId = 13635, type = ChallengeType.SELECT, question = "Which word means 'simultaneous'?", orderIndex = 8) {
                option(id = 1701001122, text = "同時", romaji = "どうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_274.ogg")
                option(id = 1701001123, text = "退く", romaji = "どく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_276.ogg")
                option(id = 1701001124, text = "通り過ぎる", romaji = "とおりすぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_275.ogg")
            }
            challenge(id = 570000563, lessonId = 13635, type = ChallengeType.SELECT, question = "Which word means 'to pass'?", orderIndex = 9) {
                option(id = 1701001125, text = "同時", romaji = "どうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_274.ogg")
                option(id = 1701001126, text = "退く", romaji = "どく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_276.ogg")
                option(id = 1701001127, text = "通り過ぎる", romaji = "とおりすぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_275.ogg")
            }
            challenge(id = 570000564, lessonId = 13635, type = ChallengeType.SELECT, question = "Which word means 'to retreat'?", orderIndex = 10) {
                option(id = 1701001128, text = "同時", romaji = "どうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_274.ogg")
                option(id = 1701001129, text = "退く", romaji = "どく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_276.ogg")
                option(id = 1701001130, text = "通り過ぎる", romaji = "とおりすぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_275.ogg")
            }
            challenge(id = 570000565, lessonId = 13635, type = ChallengeType.SELECT, question = "Which word means 'forte'?", orderIndex = 11) {
                option(id = 1701001131, text = "同時", romaji = "どうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_274.ogg")
                option(id = 1701001132, text = "特長", romaji = "とくちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_277.ogg")
                option(id = 1701001133, text = "通り過ぎる", romaji = "とおりすぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_275.ogg")
            }
            challenge(id = 570000566, lessonId = 13635, type = ChallengeType.SELECT, question = "Which word means 'to come untied'?", orderIndex = 12) {
                option(id = 1701001134, text = "同時", romaji = "どうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_274.ogg")
                option(id = 1701001135, text = "解ける", romaji = "とける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_278.ogg")
                option(id = 1701001136, text = "通り過ぎる", romaji = "とおりすぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_275.ogg")
            }
            challenge(id = 570000567, lessonId = 13635, type = ChallengeType.SELECT, question = "Which word means 'plot of land'?", orderIndex = 13) {
                option(id = 1701001137, text = "同時", romaji = "どうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_274.ogg")
                option(id = 1701001138, text = "土地", romaji = "とち", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_279.ogg")
                option(id = 1701001139, text = "通り過ぎる", romaji = "とおりすぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_275.ogg")
            }
            challenge(id = 570000568, lessonId = 13635, type = ChallengeType.SELECT, question = "Which word means 'to skip over'?", orderIndex = 14) {
                option(id = 1701001140, text = "同時", romaji = "どうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_274.ogg")
                option(id = 1701001141, text = "通り過ぎる", romaji = "とおりすぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_275.ogg")
                option(id = 1701001142, text = "飛ばす", romaji = "とばす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_280.ogg")
            }
            challenge(id = 570000569, lessonId = 13635, type = ChallengeType.SELECT, question = "Which word means 'to jump out'?", orderIndex = 15) {
                option(id = 1701001143, text = "同時", romaji = "どうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_274.ogg")
                option(id = 1701001144, text = "通り過ぎる", romaji = "とおりすぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_275.ogg")
                option(id = 1701001145, text = "飛び出す", romaji = "とびだす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_281.ogg")
            }
            challenge(id = 570000570, lessonId = 13636, type = ChallengeType.INTRO, question = "friend", orderIndex = 0) {
                option(id = 1701001146, text = "友", romaji = "とも", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_282.ogg")
            }
            challenge(id = 570000571, lessonId = 13636, type = ChallengeType.INTRO, question = "to take up", orderIndex = 1) {
                option(id = 1701001147, text = "取り上げる", romaji = "とりあげる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_283.ogg")
            }
            challenge(id = 570000572, lessonId = 13636, type = ChallengeType.INTRO, question = "to come off", orderIndex = 2) {
                option(id = 1701001148, text = "取れる", romaji = "とれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_284.ogg")
            }
            challenge(id = 570000573, lessonId = 13636, type = ChallengeType.INTRO, question = "middle", orderIndex = 3) {
                option(id = 1701001149, text = "半ば", romaji = "なかば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_285.ogg")
            }
            challenge(id = 570000574, lessonId = 13636, type = ChallengeType.INTRO, question = "raw", orderIndex = 4) {
                option(id = 1701001150, text = "生", romaji = "なま", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_286.ogg")
            }
            challenge(id = 570000575, lessonId = 13636, type = ChallengeType.INTRO, question = "to bear fruit", orderIndex = 5) {
                option(id = 1701001151, text = "生る", romaji = "なる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_287.ogg")
            }
            challenge(id = 570000576, lessonId = 13636, type = ChallengeType.INTRO, question = "smile sweetly", orderIndex = 6) {
                option(id = 1701001152, text = "にっこり", romaji = "にっこり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_288.ogg")
            }
            challenge(id = 570000577, lessonId = 13636, type = ChallengeType.INTRO, question = "Japan", orderIndex = 7) {
                option(id = 1701001153, text = "日本", romaji = "にっぽん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_289.ogg")
            }
            challenge(id = 570000578, lessonId = 13636, type = ChallengeType.SELECT, question = "Which word means 'friend'?", orderIndex = 8) {
                option(id = 1701001154, text = "友", romaji = "とも", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_282.ogg")
                option(id = 1701001155, text = "取り上げる", romaji = "とりあげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_283.ogg")
                option(id = 1701001156, text = "取れる", romaji = "とれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_284.ogg")
            }
            challenge(id = 570000579, lessonId = 13636, type = ChallengeType.SELECT, question = "Which word means 'to take up'?", orderIndex = 9) {
                option(id = 1701001157, text = "友", romaji = "とも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_282.ogg")
                option(id = 1701001158, text = "取り上げる", romaji = "とりあげる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_283.ogg")
                option(id = 1701001159, text = "取れる", romaji = "とれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_284.ogg")
            }
            challenge(id = 570000580, lessonId = 13636, type = ChallengeType.SELECT, question = "Which word means 'to come off'?", orderIndex = 10) {
                option(id = 1701001160, text = "友", romaji = "とも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_282.ogg")
                option(id = 1701001161, text = "取り上げる", romaji = "とりあげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_283.ogg")
                option(id = 1701001162, text = "取れる", romaji = "とれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_284.ogg")
            }
            challenge(id = 570000581, lessonId = 13636, type = ChallengeType.SELECT, question = "Which word means 'middle'?", orderIndex = 11) {
                option(id = 1701001163, text = "半ば", romaji = "なかば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_285.ogg")
                option(id = 1701001164, text = "友", romaji = "とも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_282.ogg")
                option(id = 1701001165, text = "取り上げる", romaji = "とりあげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_283.ogg")
            }
            challenge(id = 570000582, lessonId = 13636, type = ChallengeType.SELECT, question = "Which word means 'raw'?", orderIndex = 12) {
                option(id = 1701001166, text = "友", romaji = "とも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_282.ogg")
                option(id = 1701001167, text = "取り上げる", romaji = "とりあげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_283.ogg")
                option(id = 1701001168, text = "生", romaji = "なま", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_286.ogg")
            }
            challenge(id = 570000583, lessonId = 13636, type = ChallengeType.SELECT, question = "Which word means 'to bear fruit'?", orderIndex = 13) {
                option(id = 1701001169, text = "友", romaji = "とも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_282.ogg")
                option(id = 1701001170, text = "取り上げる", romaji = "とりあげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_283.ogg")
                option(id = 1701001171, text = "生る", romaji = "なる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_287.ogg")
            }
            challenge(id = 570000584, lessonId = 13636, type = ChallengeType.SELECT, question = "Which word means 'smile sweetly'?", orderIndex = 14) {
                option(id = 1701001172, text = "にっこり", romaji = "にっこり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_288.ogg")
                option(id = 1701001173, text = "友", romaji = "とも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_282.ogg")
                option(id = 1701001174, text = "取り上げる", romaji = "とりあげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_283.ogg")
            }
            challenge(id = 570000585, lessonId = 13636, type = ChallengeType.SELECT, question = "Which word means 'Japan'?", orderIndex = 15) {
                option(id = 1701001175, text = "友", romaji = "とも", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_282.ogg")
                option(id = 1701001176, text = "取り上げる", romaji = "とりあげる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_283.ogg")
                option(id = 1701001177, text = "日本", romaji = "にっぽん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_289.ogg")
            }
            challenge(id = 570000586, lessonId = 13637, type = ChallengeType.INTRO, question = "entrance", orderIndex = 0) {
                option(id = 1701001178, text = "入場", romaji = "にゅうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_290.ogg")
            }
            challenge(id = 570000587, lessonId = 13637, type = ChallengeType.INTRO, question = "cloth", orderIndex = 1) {
                option(id = 1701001179, text = "布", romaji = "ぬの", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_291.ogg")
            }
            challenge(id = 570000588, lessonId = 13637, type = ChallengeType.INTRO, question = "year", orderIndex = 2) {
                option(id = 1701001180, text = "年間", romaji = "ねんかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_292.ogg")
            }
            challenge(id = 570000589, lessonId = 13637, type = ChallengeType.INTRO, question = "whole year", orderIndex = 3) {
                option(id = 1701001181, text = "年中", romaji = "ねんじゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_293.ogg")
            }
            challenge(id = 570000590, lessonId = 13637, type = ChallengeType.INTRO, question = "age", orderIndex = 4) {
                option(id = 1701001182, text = "年代", romaji = "ねんだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_294.ogg")
            }
            challenge(id = 570000591, lessonId = 13637, type = ChallengeType.INTRO, question = "field", orderIndex = 5) {
                option(id = 1701001183, text = "野", romaji = "の", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_295.ogg")
            }
            challenge(id = 570000592, lessonId = 13637, type = ChallengeType.INTRO, question = "remaining", orderIndex = 6) {
                option(id = 1701001184, text = "残り", romaji = "のこり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_296.ogg")
            }
            challenge(id = 570000593, lessonId = 13637, type = ChallengeType.INTRO, question = "to place on", orderIndex = 7) {
                option(id = 1701001185, text = "乗せる", romaji = "のせる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_297.ogg")
            }
            challenge(id = 570000594, lessonId = 13637, type = ChallengeType.SELECT, question = "Which word means 'entrance'?", orderIndex = 8) {
                option(id = 1701001186, text = "入場", romaji = "にゅうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_290.ogg")
                option(id = 1701001187, text = "布", romaji = "ぬの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_291.ogg")
                option(id = 1701001188, text = "年間", romaji = "ねんかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_292.ogg")
            }
            challenge(id = 570000595, lessonId = 13637, type = ChallengeType.SELECT, question = "Which word means 'cloth'?", orderIndex = 9) {
                option(id = 1701001189, text = "入場", romaji = "にゅうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_290.ogg")
                option(id = 1701001190, text = "布", romaji = "ぬの", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_291.ogg")
                option(id = 1701001191, text = "年間", romaji = "ねんかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_292.ogg")
            }
            challenge(id = 570000596, lessonId = 13637, type = ChallengeType.SELECT, question = "Which word means 'year'?", orderIndex = 10) {
                option(id = 1701001192, text = "入場", romaji = "にゅうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_290.ogg")
                option(id = 1701001193, text = "布", romaji = "ぬの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_291.ogg")
                option(id = 1701001194, text = "年間", romaji = "ねんかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_292.ogg")
            }
            challenge(id = 570000597, lessonId = 13637, type = ChallengeType.SELECT, question = "Which word means 'whole year'?", orderIndex = 11) {
                option(id = 1701001195, text = "入場", romaji = "にゅうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_290.ogg")
                option(id = 1701001196, text = "布", romaji = "ぬの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_291.ogg")
                option(id = 1701001197, text = "年中", romaji = "ねんじゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_293.ogg")
            }
            challenge(id = 570000598, lessonId = 13637, type = ChallengeType.SELECT, question = "Which word means 'age'?", orderIndex = 12) {
                option(id = 1701001198, text = "入場", romaji = "にゅうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_290.ogg")
                option(id = 1701001199, text = "布", romaji = "ぬの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_291.ogg")
                option(id = 1701001200, text = "年代", romaji = "ねんだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_294.ogg")
            }
            challenge(id = 570000599, lessonId = 13637, type = ChallengeType.SELECT, question = "Which word means 'field'?", orderIndex = 13) {
                option(id = 1701001201, text = "入場", romaji = "にゅうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_290.ogg")
                option(id = 1701001202, text = "布", romaji = "ぬの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_291.ogg")
                option(id = 1701001203, text = "野", romaji = "の", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_295.ogg")
            }
            challenge(id = 570000600, lessonId = 13637, type = ChallengeType.SELECT, question = "Which word means 'remaining'?", orderIndex = 14) {
                option(id = 1701001204, text = "入場", romaji = "にゅうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_290.ogg")
                option(id = 1701001205, text = "布", romaji = "ぬの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_291.ogg")
                option(id = 1701001206, text = "残り", romaji = "のこり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_296.ogg")
            }
            challenge(id = 570000601, lessonId = 13637, type = ChallengeType.SELECT, question = "Which word means 'to place on'?", orderIndex = 15) {
                option(id = 1701001207, text = "乗せる", romaji = "のせる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_297.ogg")
                option(id = 1701001208, text = "入場", romaji = "にゅうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_290.ogg")
                option(id = 1701001209, text = "布", romaji = "ぬの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_291.ogg")
            }
            challenge(id = 570000602, lessonId = 13638, type = ChallengeType.INTRO, question = "to remove", orderIndex = 0) {
                option(id = 1701001210, text = "除く", romaji = "のぞく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_298.ogg")
            }
            challenge(id = 570000603, lessonId = 13638, type = ChallengeType.INTRO, question = "to ascend", orderIndex = 1) {
                option(id = 1701001211, text = "上る", romaji = "のぼる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_299.ogg")
            }
            challenge(id = 570000604, lessonId = 13638, type = ChallengeType.INTRO, question = "place", orderIndex = 2) {
                option(id = 1701001212, text = "場", romaji = "ば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_300.ogg")
            }
            challenge(id = 570000605, lessonId = 13638, type = ChallengeType.INTRO, question = "to grow", orderIndex = 3) {
                option(id = 1701001213, text = "生える", romaji = "はえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_301.ogg")
            }
            challenge(id = 570000606, lessonId = 13638, type = ChallengeType.INTRO, question = "to unfasten", orderIndex = 4) {
                option(id = 1701001214, text = "外す", romaji = "はずす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_302.ogg")
            }
            challenge(id = 570000607, lessonId = 13638, type = ChallengeType.INTRO, question = "to be disconnected", orderIndex = 5) {
                option(id = 1701001215, text = "外れる", romaji = "はずれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_303.ogg")
            }
            challenge(id = 570000608, lessonId = 13638, type = ChallengeType.INTRO, question = "development", orderIndex = 6) {
                option(id = 1701001216, text = "発達", romaji = "はったつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_304.ogg")
            }
            challenge(id = 570000609, lessonId = 13638, type = ChallengeType.INTRO, question = "by chance", orderIndex = 7) {
                option(id = 1701001217, text = "ばったり", romaji = "ばったり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_305.ogg")
            }
            challenge(id = 570000610, lessonId = 13638, type = ChallengeType.SELECT, question = "Which word means 'to remove'?", orderIndex = 8) {
                option(id = 1701001218, text = "上る", romaji = "のぼる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_299.ogg")
                option(id = 1701001219, text = "場", romaji = "ば", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_300.ogg")
                option(id = 1701001220, text = "除く", romaji = "のぞく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_298.ogg")
            }
            challenge(id = 570000611, lessonId = 13638, type = ChallengeType.SELECT, question = "Which word means 'to ascend'?", orderIndex = 9) {
                option(id = 1701001221, text = "上る", romaji = "のぼる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_299.ogg")
                option(id = 1701001222, text = "場", romaji = "ば", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_300.ogg")
                option(id = 1701001223, text = "除く", romaji = "のぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_298.ogg")
            }
            challenge(id = 570000612, lessonId = 13638, type = ChallengeType.SELECT, question = "Which word means 'place'?", orderIndex = 10) {
                option(id = 1701001224, text = "上る", romaji = "のぼる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_299.ogg")
                option(id = 1701001225, text = "場", romaji = "ば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_300.ogg")
                option(id = 1701001226, text = "除く", romaji = "のぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_298.ogg")
            }
            challenge(id = 570000613, lessonId = 13638, type = ChallengeType.SELECT, question = "Which word means 'to grow'?", orderIndex = 11) {
                option(id = 1701001227, text = "上る", romaji = "のぼる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_299.ogg")
                option(id = 1701001228, text = "生える", romaji = "はえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_301.ogg")
                option(id = 1701001229, text = "除く", romaji = "のぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_298.ogg")
            }
            challenge(id = 570000614, lessonId = 13638, type = ChallengeType.SELECT, question = "Which word means 'to unfasten'?", orderIndex = 12) {
                option(id = 1701001230, text = "上る", romaji = "のぼる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_299.ogg")
                option(id = 1701001231, text = "外す", romaji = "はずす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_302.ogg")
                option(id = 1701001232, text = "除く", romaji = "のぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_298.ogg")
            }
            challenge(id = 570000615, lessonId = 13638, type = ChallengeType.SELECT, question = "Which word means 'to be disconnected'?", orderIndex = 13) {
                option(id = 1701001233, text = "上る", romaji = "のぼる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_299.ogg")
                option(id = 1701001234, text = "外れる", romaji = "はずれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_303.ogg")
                option(id = 1701001235, text = "除く", romaji = "のぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_298.ogg")
            }
            challenge(id = 570000616, lessonId = 13638, type = ChallengeType.SELECT, question = "Which word means 'development'?", orderIndex = 14) {
                option(id = 1701001236, text = "上る", romaji = "のぼる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_299.ogg")
                option(id = 1701001237, text = "発達", romaji = "はったつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_304.ogg")
                option(id = 1701001238, text = "除く", romaji = "のぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_298.ogg")
            }
            challenge(id = 570000617, lessonId = 13638, type = ChallengeType.SELECT, question = "Which word means 'by chance'?", orderIndex = 15) {
                option(id = 1701001239, text = "ばったり", romaji = "ばったり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_305.ogg")
                option(id = 1701001240, text = "上る", romaji = "のぼる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_299.ogg")
                option(id = 1701001241, text = "除く", romaji = "のぞく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_298.ogg")
            }
            challenge(id = 570000618, lessonId = 13639, type = ChallengeType.INTRO, question = "announcement", orderIndex = 0) {
                option(id = 1701001242, text = "発表", romaji = "はっぴょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_306.ogg")
            }
            challenge(id = 570000619, lessonId = 13639, type = ChallengeType.INTRO, question = "offender", orderIndex = 1) {
                option(id = 1701001243, text = "犯人", romaji = "はんにん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_307.ogg")
            }
            challenge(id = 570000620, lessonId = 13639, type = ChallengeType.INTRO, question = "beautiful person", orderIndex = 2) {
                option(id = 1701001244, text = "美人", romaji = "びじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_308.ogg")
            }
            challenge(id = 570000621, lessonId = 13639, type = ChallengeType.INTRO, question = "forehead", orderIndex = 3) {
                option(id = 1701001245, text = "額", romaji = "ひたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_309.ogg")
            }
            challenge(id = 570000622, lessonId = 13639, type = ChallengeType.INTRO, question = "exactly", orderIndex = 4) {
                option(id = 1701001246, text = "ぴったり", romaji = "ぴったり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_310.ogg")
            }
            challenge(id = 570000623, lessonId = 13639, type = ChallengeType.INTRO, question = "one word", orderIndex = 5) {
                option(id = 1701001247, text = "一言", romaji = "ひとこと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_311.ogg")
            }
            challenge(id = 570000624, lessonId = 13639, type = ChallengeType.INTRO, question = "crowd of people", orderIndex = 6) {
                option(id = 1701001248, text = "人込み", romaji = "ひとごみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_312.ogg")
            }
            challenge(id = 570000625, lessonId = 13639, type = ChallengeType.INTRO, question = "one by one", orderIndex = 7) {
                option(id = 1701001249, text = "一人一人", romaji = "ひとりひとり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_313.ogg")
            }
            challenge(id = 570000626, lessonId = 13639, type = ChallengeType.SELECT, question = "Which word means 'announcement'?", orderIndex = 8) {
                option(id = 1701001250, text = "犯人", romaji = "はんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_307.ogg")
                option(id = 1701001251, text = "発表", romaji = "はっぴょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_306.ogg")
                option(id = 1701001252, text = "美人", romaji = "びじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_308.ogg")
            }
            challenge(id = 570000627, lessonId = 13639, type = ChallengeType.SELECT, question = "Which word means 'offender'?", orderIndex = 9) {
                option(id = 1701001253, text = "犯人", romaji = "はんにん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_307.ogg")
                option(id = 1701001254, text = "発表", romaji = "はっぴょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_306.ogg")
                option(id = 1701001255, text = "美人", romaji = "びじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_308.ogg")
            }
            challenge(id = 570000628, lessonId = 13639, type = ChallengeType.SELECT, question = "Which word means 'beautiful person'?", orderIndex = 10) {
                option(id = 1701001256, text = "犯人", romaji = "はんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_307.ogg")
                option(id = 1701001257, text = "発表", romaji = "はっぴょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_306.ogg")
                option(id = 1701001258, text = "美人", romaji = "びじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_308.ogg")
            }
            challenge(id = 570000629, lessonId = 13639, type = ChallengeType.SELECT, question = "Which word means 'forehead'?", orderIndex = 11) {
                option(id = 1701001259, text = "犯人", romaji = "はんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_307.ogg")
                option(id = 1701001260, text = "発表", romaji = "はっぴょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_306.ogg")
                option(id = 1701001261, text = "額", romaji = "ひたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_309.ogg")
            }
            challenge(id = 570000630, lessonId = 13639, type = ChallengeType.SELECT, question = "Which word means 'exactly'?", orderIndex = 12) {
                option(id = 1701001262, text = "ぴったり", romaji = "ぴったり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_310.ogg")
                option(id = 1701001263, text = "犯人", romaji = "はんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_307.ogg")
                option(id = 1701001264, text = "発表", romaji = "はっぴょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_306.ogg")
            }
            challenge(id = 570000631, lessonId = 13639, type = ChallengeType.SELECT, question = "Which word means 'one word'?", orderIndex = 13) {
                option(id = 1701001265, text = "一言", romaji = "ひとこと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_311.ogg")
                option(id = 1701001266, text = "犯人", romaji = "はんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_307.ogg")
                option(id = 1701001267, text = "発表", romaji = "はっぴょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_306.ogg")
            }
            challenge(id = 570000632, lessonId = 13639, type = ChallengeType.SELECT, question = "Which word means 'crowd of people'?", orderIndex = 14) {
                option(id = 1701001268, text = "人込み", romaji = "ひとごみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_312.ogg")
                option(id = 1701001269, text = "犯人", romaji = "はんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_307.ogg")
                option(id = 1701001270, text = "発表", romaji = "はっぴょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_306.ogg")
            }
            challenge(id = 570000633, lessonId = 13639, type = ChallengeType.SELECT, question = "Which word means 'one by one'?", orderIndex = 15) {
                option(id = 1701001271, text = "一人一人", romaji = "ひとりひとり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_313.ogg")
                option(id = 1701001272, text = "犯人", romaji = "はんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_307.ogg")
                option(id = 1701001273, text = "発表", romaji = "はっぴょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_306.ogg")
            }
            challenge(id = 570000634, lessonId = 13640, type = ChallengeType.INTRO, question = "table", orderIndex = 0) {
                option(id = 1701001274, text = "表", romaji = "ひょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_314.ogg")
            }
            challenge(id = 570000635, lessonId = 13640, type = ChallengeType.INTRO, question = "expression", orderIndex = 1) {
                option(id = 1701001275, text = "表現", romaji = "ひょうげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_315.ogg")
            }
            challenge(id = 570000636, lessonId = 13640, type = ChallengeType.INTRO, question = "facial expression", orderIndex = 2) {
                option(id = 1701001276, text = "表情", romaji = "ひょうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_316.ogg")
            }
            challenge(id = 570000637, lessonId = 13640, type = ChallengeType.INTRO, question = "surface", orderIndex = 3) {
                option(id = 1701001277, text = "表面", romaji = "ひょうめん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_317.ogg")
            }
            challenge(id = 570000638, lessonId = 13640, type = ChallengeType.INTRO, question = "to broaden", orderIndex = 4) {
                option(id = 1701001278, text = "広める", romaji = "ひろめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_318.ogg")
            }
            challenge(id = 570000639, lessonId = 13640, type = ChallengeType.INTRO, question = "way", orderIndex = 5) {
                option(id = 1701001279, text = "便", romaji = "びん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_319.ogg")
            }
            challenge(id = 570000640, lessonId = 13640, type = ChallengeType.INTRO, question = "to deepen", orderIndex = 6) {
                option(id = 1701001280, text = "深まる", romaji = "ふかまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_320.ogg")
            }
            challenge(id = 570000641, lessonId = 13640, type = ChallengeType.INTRO, question = "unhappiness", orderIndex = 7) {
                option(id = 1701001281, text = "不幸", romaji = "ふこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_321.ogg")
            }
            challenge(id = 570000642, lessonId = 13640, type = ChallengeType.SELECT, question = "Which word means 'table'?", orderIndex = 8) {
                option(id = 1701001282, text = "表", romaji = "ひょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_314.ogg")
                option(id = 1701001283, text = "表情", romaji = "ひょうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_316.ogg")
                option(id = 1701001284, text = "表現", romaji = "ひょうげん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_315.ogg")
            }
            challenge(id = 570000643, lessonId = 13640, type = ChallengeType.SELECT, question = "Which word means 'expression'?", orderIndex = 9) {
                option(id = 1701001285, text = "表", romaji = "ひょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_314.ogg")
                option(id = 1701001286, text = "表情", romaji = "ひょうじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_316.ogg")
                option(id = 1701001287, text = "表現", romaji = "ひょうげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_315.ogg")
            }
            challenge(id = 570000644, lessonId = 13640, type = ChallengeType.SELECT, question = "Which word means 'facial expression'?", orderIndex = 10) {
                option(id = 1701001288, text = "表", romaji = "ひょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_314.ogg")
                option(id = 1701001289, text = "表情", romaji = "ひょうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_316.ogg")
                option(id = 1701001290, text = "表現", romaji = "ひょうげん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_315.ogg")
            }
            challenge(id = 570000645, lessonId = 13640, type = ChallengeType.SELECT, question = "Which word means 'surface'?", orderIndex = 11) {
                option(id = 1701001291, text = "表", romaji = "ひょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_314.ogg")
                option(id = 1701001292, text = "表現", romaji = "ひょうげん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_315.ogg")
                option(id = 1701001293, text = "表面", romaji = "ひょうめん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_317.ogg")
            }
            challenge(id = 570000646, lessonId = 13640, type = ChallengeType.SELECT, question = "Which word means 'to broaden'?", orderIndex = 12) {
                option(id = 1701001294, text = "広める", romaji = "ひろめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_318.ogg")
                option(id = 1701001295, text = "表", romaji = "ひょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_314.ogg")
                option(id = 1701001296, text = "表現", romaji = "ひょうげん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_315.ogg")
            }
            challenge(id = 570000647, lessonId = 13640, type = ChallengeType.SELECT, question = "Which word means 'way'?", orderIndex = 13) {
                option(id = 1701001297, text = "便", romaji = "びん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_319.ogg")
                option(id = 1701001298, text = "表", romaji = "ひょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_314.ogg")
                option(id = 1701001299, text = "表現", romaji = "ひょうげん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_315.ogg")
            }
            challenge(id = 570000648, lessonId = 13640, type = ChallengeType.SELECT, question = "Which word means 'to deepen'?", orderIndex = 14) {
                option(id = 1701001300, text = "深まる", romaji = "ふかまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_320.ogg")
                option(id = 1701001301, text = "表", romaji = "ひょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_314.ogg")
                option(id = 1701001302, text = "表現", romaji = "ひょうげん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_315.ogg")
            }
            challenge(id = 570000649, lessonId = 13640, type = ChallengeType.SELECT, question = "Which word means 'unhappiness'?", orderIndex = 15) {
                option(id = 1701001303, text = "不幸", romaji = "ふこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_321.ogg")
                option(id = 1701001304, text = "表", romaji = "ひょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_314.ogg")
                option(id = 1701001305, text = "表現", romaji = "ひょうげん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_315.ogg")
            }
            challenge(id = 570000650, lessonId = 13641, type = ChallengeType.INTRO, question = "tune", orderIndex = 0) {
                option(id = 1701001306, text = "節", romaji = "ふし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_322.ogg")
            }
            challenge(id = 570000651, lessonId = 13641, type = ChallengeType.INTRO, question = "safety", orderIndex = 1) {
                option(id = 1701001307, text = "無事", romaji = "ぶじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_323.ogg")
            }
            challenge(id = 570000652, lessonId = 13641, type = ChallengeType.INTRO, question = "mystery", orderIndex = 2) {
                option(id = 1701001308, text = "不思議", romaji = "ふしぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_324.ogg")
            }
            challenge(id = 570000653, lessonId = 13641, type = ChallengeType.INTRO, question = "wife", orderIndex = 3) {
                option(id = 1701001309, text = "夫人", romaji = "ふじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_325.ogg")
            }
            challenge(id = 570000654, lessonId = 13641, type = ChallengeType.INTRO, question = "injustice", orderIndex = 4) {
                option(id = 1701001310, text = "不正", romaji = "ふせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_326.ogg")
            }
            challenge(id = 570000655, lessonId = 13641, type = ChallengeType.INTRO, question = "prices", orderIndex = 5) {
                option(id = 1701001311, text = "物価", romaji = "ぶっか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_327.ogg")
            }
            challenge(id = 570000656, lessonId = 13641, type = ChallengeType.INTRO, question = "to strike", orderIndex = 6) {
                option(id = 1701001312, text = "ぶつかる", romaji = "ぶつかる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_328.ogg")
            }
            challenge(id = 570000657, lessonId = 13641, type = ChallengeType.INTRO, question = "to knock", orderIndex = 7) {
                option(id = 1701001313, text = "ぶつける", romaji = "ぶつける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_329.ogg")
            }
            challenge(id = 570000658, lessonId = 13641, type = ChallengeType.SELECT, question = "Which word means 'tune'?", orderIndex = 8) {
                option(id = 1701001314, text = "不思議", romaji = "ふしぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_324.ogg")
                option(id = 1701001315, text = "無事", romaji = "ぶじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_323.ogg")
                option(id = 1701001316, text = "節", romaji = "ふし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_322.ogg")
            }
            challenge(id = 570000659, lessonId = 13641, type = ChallengeType.SELECT, question = "Which word means 'safety'?", orderIndex = 9) {
                option(id = 1701001317, text = "不思議", romaji = "ふしぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_324.ogg")
                option(id = 1701001318, text = "無事", romaji = "ぶじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_323.ogg")
                option(id = 1701001319, text = "節", romaji = "ふし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_322.ogg")
            }
            challenge(id = 570000660, lessonId = 13641, type = ChallengeType.SELECT, question = "Which word means 'mystery'?", orderIndex = 10) {
                option(id = 1701001320, text = "不思議", romaji = "ふしぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_324.ogg")
                option(id = 1701001321, text = "無事", romaji = "ぶじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_323.ogg")
                option(id = 1701001322, text = "節", romaji = "ふし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_322.ogg")
            }
            challenge(id = 570000661, lessonId = 13641, type = ChallengeType.SELECT, question = "Which word means 'wife'?", orderIndex = 11) {
                option(id = 1701001323, text = "夫人", romaji = "ふじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_325.ogg")
                option(id = 1701001324, text = "無事", romaji = "ぶじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_323.ogg")
                option(id = 1701001325, text = "節", romaji = "ふし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_322.ogg")
            }
            challenge(id = 570000662, lessonId = 13641, type = ChallengeType.SELECT, question = "Which word means 'injustice'?", orderIndex = 12) {
                option(id = 1701001326, text = "不正", romaji = "ふせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_326.ogg")
                option(id = 1701001327, text = "無事", romaji = "ぶじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_323.ogg")
                option(id = 1701001328, text = "節", romaji = "ふし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_322.ogg")
            }
            challenge(id = 570000663, lessonId = 13641, type = ChallengeType.SELECT, question = "Which word means 'prices'?", orderIndex = 13) {
                option(id = 1701001329, text = "無事", romaji = "ぶじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_323.ogg")
                option(id = 1701001330, text = "物価", romaji = "ぶっか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_327.ogg")
                option(id = 1701001331, text = "節", romaji = "ふし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_322.ogg")
            }
            challenge(id = 570000664, lessonId = 13641, type = ChallengeType.SELECT, question = "Which word means 'to strike'?", orderIndex = 14) {
                option(id = 1701001332, text = "ぶつかる", romaji = "ぶつかる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_328.ogg")
                option(id = 1701001333, text = "無事", romaji = "ぶじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_323.ogg")
                option(id = 1701001334, text = "節", romaji = "ふし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_322.ogg")
            }
            challenge(id = 570000665, lessonId = 13641, type = ChallengeType.SELECT, question = "Which word means 'to knock'?", orderIndex = 15) {
                option(id = 1701001335, text = "ぶつける", romaji = "ぶつける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_329.ogg")
                option(id = 1701001336, text = "無事", romaji = "ぶじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_323.ogg")
                option(id = 1701001337, text = "節", romaji = "ふし", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_322.ogg")
            }
            challenge(id = 570000666, lessonId = 13642, type = ChallengeType.INTRO, question = "complaint", orderIndex = 0) {
                option(id = 1701001338, text = "不平", romaji = "ふへい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_330.ogg")
            }
            challenge(id = 570000667, lessonId = 13642, type = ChallengeType.INTRO, question = "disadvantage", orderIndex = 1) {
                option(id = 1701001339, text = "不利", romaji = "ふり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_331.ogg")
            }
            challenge(id = 570000668, lessonId = 13642, type = ChallengeType.INTRO, question = "box lunch", orderIndex = 2) {
                option(id = 1701001340, text = "弁当", romaji = "べんとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_332.ogg")
            }
            challenge(id = 570000669, lessonId = 13642, type = ChallengeType.INTRO, question = "Act", orderIndex = 3) {
                option(id = 1701001341, text = "法", romaji = "ほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_333.ogg")
            }
            challenge(id = 570000670, lessonId = 13642, type = ChallengeType.INTRO, question = "pole", orderIndex = 4) {
                option(id = 1701001342, text = "棒", romaji = "ぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_334.ogg")
            }
            challenge(id = 570000671, lessonId = 13642, type = ChallengeType.INTRO, question = "direction", orderIndex = 5) {
                option(id = 1701001343, text = "方向", romaji = "ほうこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_335.ogg")
            }
            challenge(id = 570000672, lessonId = 13642, type = ChallengeType.INTRO, question = "report", orderIndex = 6) {
                option(id = 1701001344, text = "報告", romaji = "ほうこく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_336.ogg")
            }
            challenge(id = 570000673, lessonId = 13642, type = ChallengeType.INTRO, question = "other", orderIndex = 7) {
                option(id = 1701001345, text = "他", romaji = "ほか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_337.ogg")
            }
            challenge(id = 570000674, lessonId = 13642, type = ChallengeType.SELECT, question = "Which word means 'complaint'?", orderIndex = 8) {
                option(id = 1701001346, text = "不利", romaji = "ふり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_331.ogg")
                option(id = 1701001347, text = "不平", romaji = "ふへい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_330.ogg")
                option(id = 1701001348, text = "弁当", romaji = "べんとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_332.ogg")
            }
            challenge(id = 570000675, lessonId = 13642, type = ChallengeType.SELECT, question = "Which word means 'disadvantage'?", orderIndex = 9) {
                option(id = 1701001349, text = "不利", romaji = "ふり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_331.ogg")
                option(id = 1701001350, text = "不平", romaji = "ふへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_330.ogg")
                option(id = 1701001351, text = "弁当", romaji = "べんとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_332.ogg")
            }
            challenge(id = 570000676, lessonId = 13642, type = ChallengeType.SELECT, question = "Which word means 'box lunch'?", orderIndex = 10) {
                option(id = 1701001352, text = "不利", romaji = "ふり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_331.ogg")
                option(id = 1701001353, text = "不平", romaji = "ふへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_330.ogg")
                option(id = 1701001354, text = "弁当", romaji = "べんとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_332.ogg")
            }
            challenge(id = 570000677, lessonId = 13642, type = ChallengeType.SELECT, question = "Which word means 'Act'?", orderIndex = 11) {
                option(id = 1701001355, text = "不利", romaji = "ふり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_331.ogg")
                option(id = 1701001356, text = "不平", romaji = "ふへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_330.ogg")
                option(id = 1701001357, text = "法", romaji = "ほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_333.ogg")
            }
            challenge(id = 570000678, lessonId = 13642, type = ChallengeType.SELECT, question = "Which word means 'pole'?", orderIndex = 12) {
                option(id = 1701001358, text = "不利", romaji = "ふり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_331.ogg")
                option(id = 1701001359, text = "不平", romaji = "ふへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_330.ogg")
                option(id = 1701001360, text = "棒", romaji = "ぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_334.ogg")
            }
            challenge(id = 570000679, lessonId = 13642, type = ChallengeType.SELECT, question = "Which word means 'direction'?", orderIndex = 13) {
                option(id = 1701001361, text = "不利", romaji = "ふり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_331.ogg")
                option(id = 1701001362, text = "不平", romaji = "ふへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_330.ogg")
                option(id = 1701001363, text = "方向", romaji = "ほうこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_335.ogg")
            }
            challenge(id = 570000680, lessonId = 13642, type = ChallengeType.SELECT, question = "Which word means 'report'?", orderIndex = 14) {
                option(id = 1701001364, text = "不利", romaji = "ふり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_331.ogg")
                option(id = 1701001365, text = "不平", romaji = "ふへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_330.ogg")
                option(id = 1701001366, text = "報告", romaji = "ほうこく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_336.ogg")
            }
            challenge(id = 570000681, lessonId = 13642, type = ChallengeType.SELECT, question = "Which word means 'other'?", orderIndex = 15) {
                option(id = 1701001367, text = "不利", romaji = "ふり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_331.ogg")
                option(id = 1701001368, text = "不平", romaji = "ふへい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_330.ogg")
                option(id = 1701001369, text = "他", romaji = "ほか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_337.ogg")
            }
            challenge(id = 570000682, lessonId = 13643, type = ChallengeType.INTRO, question = "truth", orderIndex = 0) {
                option(id = 1701001370, text = "本当", romaji = "ほんと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_338.ogg")
            }
            challenge(id = 570000683, lessonId = 13643, type = ChallengeType.INTRO, question = "the person himself", orderIndex = 1) {
                option(id = 1701001371, text = "本人", romaji = "ほんにん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_339.ogg")
            }
            challenge(id = 570000684, lessonId = 13643, type = ChallengeType.INTRO, question = "genuine article", orderIndex = 2) {
                option(id = 1701001372, text = "本物", romaji = "ほんもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_340.ogg")
            }
            challenge(id = 570000685, lessonId = 13643, type = ChallengeType.INTRO, question = "dim", orderIndex = 3) {
                option(id = 1701001373, text = "ぼんやり", romaji = "ぼんやり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_341.ogg")
            }
            challenge(id = 570000686, lessonId = 13643, type = ChallengeType.INTRO, question = "space", orderIndex = 4) {
                option(id = 1701001374, text = "間", romaji = "ま", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_342.ogg")
            }
            challenge(id = 570000687, lessonId = 13643, type = ChallengeType.INTRO, question = "well", orderIndex = 5) {
                option(id = 1701001375, text = "まあ", romaji = "まあ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_343.ogg")
            }
            challenge(id = 570000688, lessonId = 13643, type = ChallengeType.INTRO, question = "by no means", orderIndex = 6) {
                option(id = 1701001376, text = "まさか", romaji = "まさか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_344.ogg")
            }
            challenge(id = 570000689, lessonId = 13643, type = ChallengeType.INTRO, question = "to be mixed", orderIndex = 7) {
                option(id = 1701001377, text = "交じる", romaji = "まじる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_345.ogg")
            }
            challenge(id = 570000690, lessonId = 13643, type = ChallengeType.SELECT, question = "Which word means 'truth'?", orderIndex = 8) {
                option(id = 1701001378, text = "本人", romaji = "ほんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_339.ogg")
                option(id = 1701001379, text = "本当", romaji = "ほんと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_338.ogg")
                option(id = 1701001380, text = "本物", romaji = "ほんもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_340.ogg")
            }
            challenge(id = 570000691, lessonId = 13643, type = ChallengeType.SELECT, question = "Which word means 'the person himself'?", orderIndex = 9) {
                option(id = 1701001381, text = "本人", romaji = "ほんにん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_339.ogg")
                option(id = 1701001382, text = "本当", romaji = "ほんと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_338.ogg")
                option(id = 1701001383, text = "本物", romaji = "ほんもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_340.ogg")
            }
            challenge(id = 570000692, lessonId = 13643, type = ChallengeType.SELECT, question = "Which word means 'genuine article'?", orderIndex = 10) {
                option(id = 1701001384, text = "本人", romaji = "ほんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_339.ogg")
                option(id = 1701001385, text = "本当", romaji = "ほんと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_338.ogg")
                option(id = 1701001386, text = "本物", romaji = "ほんもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_340.ogg")
            }
            challenge(id = 570000693, lessonId = 13643, type = ChallengeType.SELECT, question = "Which word means 'dim'?", orderIndex = 11) {
                option(id = 1701001387, text = "ぼんやり", romaji = "ぼんやり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_341.ogg")
                option(id = 1701001388, text = "本人", romaji = "ほんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_339.ogg")
                option(id = 1701001389, text = "本当", romaji = "ほんと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_338.ogg")
            }
            challenge(id = 570000694, lessonId = 13643, type = ChallengeType.SELECT, question = "Which word means 'space'?", orderIndex = 12) {
                option(id = 1701001390, text = "本人", romaji = "ほんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_339.ogg")
                option(id = 1701001391, text = "本当", romaji = "ほんと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_338.ogg")
                option(id = 1701001392, text = "間", romaji = "ま", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_342.ogg")
            }
            challenge(id = 570000695, lessonId = 13643, type = ChallengeType.SELECT, question = "Which word means 'well'?", orderIndex = 13) {
                option(id = 1701001393, text = "まあ", romaji = "まあ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_343.ogg")
                option(id = 1701001394, text = "本人", romaji = "ほんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_339.ogg")
                option(id = 1701001395, text = "本当", romaji = "ほんと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_338.ogg")
            }
            challenge(id = 570000696, lessonId = 13643, type = ChallengeType.SELECT, question = "Which word means 'by no means'?", orderIndex = 14) {
                option(id = 1701001396, text = "まさか", romaji = "まさか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_344.ogg")
                option(id = 1701001397, text = "本人", romaji = "ほんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_339.ogg")
                option(id = 1701001398, text = "本当", romaji = "ほんと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_338.ogg")
            }
            challenge(id = 570000697, lessonId = 13643, type = ChallengeType.SELECT, question = "Which word means 'to be mixed'?", orderIndex = 15) {
                option(id = 1701001399, text = "交じる", romaji = "まじる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_345.ogg")
                option(id = 1701001400, text = "本人", romaji = "ほんにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_339.ogg")
                option(id = 1701001401, text = "本当", romaji = "ほんと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_338.ogg")
            }
            challenge(id = 570000698, lessonId = 13644, type = ChallengeType.INTRO, question = "really", orderIndex = 0) {
                option(id = 1701001402, text = "全く", romaji = "まったく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_346.ogg")
            }
            challenge(id = 570000699, lessonId = 13644, type = ChallengeType.INTRO, question = "to invite", orderIndex = 1) {
                option(id = 1701001403, text = "招く", romaji = "まねく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_347.ogg")
            }
            challenge(id = 570000700, lessonId = 13644, type = ChallengeType.INTRO, question = "dwelling", orderIndex = 2) {
                option(id = 1701001404, text = "住", romaji = "じゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_348.ogg")
            }
            challenge(id = 570000701, lessonId = 13644, type = ChallengeType.INTRO, question = "feelings", orderIndex = 3) {
                option(id = 1701001405, text = "情", romaji = "じょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_349.ogg")
            }
            challenge(id = 570000702, lessonId = 13644, type = ChallengeType.INTRO, question = "rising", orderIndex = 4) {
                option(id = 1701001406, text = "新興", romaji = "しんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_350.ogg")
            }
            challenge(id = 570000703, lessonId = 13644, type = ChallengeType.INTRO, question = "flushing", orderIndex = 5) {
                option(id = 1701001407, text = "水洗", romaji = "すいせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_351.ogg")
            }
            challenge(id = 570000704, lessonId = 13644, type = ChallengeType.INTRO, question = "preceding", orderIndex = 6) {
                option(id = 1701001408, text = "先行", romaji = "せんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_352.ogg")
            }
            challenge(id = 570000705, lessonId = 13644, type = ChallengeType.INTRO, question = "dropping out of school", orderIndex = 7) {
                option(id = 1701001409, text = "退学", romaji = "たいがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_353.ogg")
            }
            challenge(id = 570000706, lessonId = 13644, type = ChallengeType.SELECT, question = "Which word means 'really'?", orderIndex = 8) {
                option(id = 1701001410, text = "住", romaji = "じゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_348.ogg")
                option(id = 1701001411, text = "全く", romaji = "まったく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_346.ogg")
                option(id = 1701001412, text = "招く", romaji = "まねく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_347.ogg")
            }
            challenge(id = 570000707, lessonId = 13644, type = ChallengeType.SELECT, question = "Which word means 'to invite'?", orderIndex = 9) {
                option(id = 1701001413, text = "住", romaji = "じゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_348.ogg")
                option(id = 1701001414, text = "全く", romaji = "まったく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_346.ogg")
                option(id = 1701001415, text = "招く", romaji = "まねく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_347.ogg")
            }
            challenge(id = 570000708, lessonId = 13644, type = ChallengeType.SELECT, question = "Which word means 'dwelling'?", orderIndex = 10) {
                option(id = 1701001416, text = "住", romaji = "じゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_348.ogg")
                option(id = 1701001417, text = "全く", romaji = "まったく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_346.ogg")
                option(id = 1701001418, text = "招く", romaji = "まねく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_347.ogg")
            }
            challenge(id = 570000709, lessonId = 13644, type = ChallengeType.SELECT, question = "Which word means 'feelings'?", orderIndex = 11) {
                option(id = 1701001419, text = "全く", romaji = "まったく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_346.ogg")
                option(id = 1701001420, text = "情", romaji = "じょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_349.ogg")
                option(id = 1701001421, text = "招く", romaji = "まねく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_347.ogg")
            }
            challenge(id = 570000710, lessonId = 13644, type = ChallengeType.SELECT, question = "Which word means 'rising'?", orderIndex = 12) {
                option(id = 1701001422, text = "全く", romaji = "まったく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_346.ogg")
                option(id = 1701001423, text = "招く", romaji = "まねく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_347.ogg")
                option(id = 1701001424, text = "新興", romaji = "しんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_350.ogg")
            }
            challenge(id = 570000711, lessonId = 13644, type = ChallengeType.SELECT, question = "Which word means 'flushing'?", orderIndex = 13) {
                option(id = 1701001425, text = "全く", romaji = "まったく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_346.ogg")
                option(id = 1701001426, text = "招く", romaji = "まねく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_347.ogg")
                option(id = 1701001427, text = "水洗", romaji = "すいせん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_351.ogg")
            }
            challenge(id = 570000712, lessonId = 13644, type = ChallengeType.SELECT, question = "Which word means 'preceding'?", orderIndex = 14) {
                option(id = 1701001428, text = "先行", romaji = "せんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_352.ogg")
                option(id = 1701001429, text = "全く", romaji = "まったく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_346.ogg")
                option(id = 1701001430, text = "招く", romaji = "まねく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_347.ogg")
            }
            challenge(id = 570000713, lessonId = 13644, type = ChallengeType.SELECT, question = "Which word means 'dropping out of school'?", orderIndex = 15) {
                option(id = 1701001431, text = "全く", romaji = "まったく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_346.ogg")
                option(id = 1701001432, text = "招く", romaji = "まねく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_347.ogg")
                option(id = 1701001433, text = "退学", romaji = "たいがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_353.ogg")
            }
            challenge(id = 570000714, lessonId = 13645, type = ChallengeType.INTRO, question = "to rise", orderIndex = 0) {
                option(id = 1701001434, text = "高まる", romaji = "たかまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_354.ogg")
            }
            challenge(id = 570000715, lessonId = 13645, type = ChallengeType.INTRO, question = "to get strong", orderIndex = 1) {
                option(id = 1701001435, text = "強まる", romaji = "つよまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_355.ogg")
            }
            challenge(id = 570000716, lessonId = 13645, type = ChallengeType.INTRO, question = "to strengthen", orderIndex = 2) {
                option(id = 1701001436, text = "強める", romaji = "つよめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_356.ogg")
            }
            challenge(id = 570000717, lessonId = 13645, type = ChallengeType.INTRO, question = "verbal message", orderIndex = 3) {
                option(id = 1701001437, text = "伝言", romaji = "でんごん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_357.ogg")
            }
            challenge(id = 570000718, lessonId = 13645, type = ChallengeType.INTRO, question = "to ask", orderIndex = 4) {
                option(id = 1701001438, text = "問う", romaji = "とう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_358.ogg")
            }
            challenge(id = 570000719, lessonId = 13645, type = ChallengeType.INTRO, question = "bankruptcy", orderIndex = 5) {
                option(id = 1701001439, text = "倒産", romaji = "とうさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_359.ogg")
            }
            challenge(id = 570000720, lessonId = 13645, type = ChallengeType.INTRO, question = "obvious", orderIndex = 6) {
                option(id = 1701001440, text = "当然", romaji = "とうぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_360.ogg")
            }
            challenge(id = 570000721, lessonId = 13645, type = ChallengeType.INTRO, question = "to plot", orderIndex = 7) {
                option(id = 1701001441, text = "図る", romaji = "はかる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_361.ogg")
            }
            challenge(id = 570000722, lessonId = 13645, type = ChallengeType.SELECT, question = "Which word means 'to rise'?", orderIndex = 8) {
                option(id = 1701001442, text = "強まる", romaji = "つよまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_355.ogg")
                option(id = 1701001443, text = "強める", romaji = "つよめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_356.ogg")
                option(id = 1701001444, text = "高まる", romaji = "たかまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_354.ogg")
            }
            challenge(id = 570000723, lessonId = 13645, type = ChallengeType.SELECT, question = "Which word means 'to get strong'?", orderIndex = 9) {
                option(id = 1701001445, text = "強まる", romaji = "つよまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_355.ogg")
                option(id = 1701001446, text = "強める", romaji = "つよめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_356.ogg")
                option(id = 1701001447, text = "高まる", romaji = "たかまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_354.ogg")
            }
            challenge(id = 570000724, lessonId = 13645, type = ChallengeType.SELECT, question = "Which word means 'to strengthen'?", orderIndex = 10) {
                option(id = 1701001448, text = "強まる", romaji = "つよまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_355.ogg")
                option(id = 1701001449, text = "強める", romaji = "つよめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_356.ogg")
                option(id = 1701001450, text = "高まる", romaji = "たかまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_354.ogg")
            }
            challenge(id = 570000725, lessonId = 13645, type = ChallengeType.SELECT, question = "Which word means 'verbal message'?", orderIndex = 11) {
                option(id = 1701001451, text = "伝言", romaji = "でんごん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_357.ogg")
                option(id = 1701001452, text = "強まる", romaji = "つよまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_355.ogg")
                option(id = 1701001453, text = "高まる", romaji = "たかまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_354.ogg")
            }
            challenge(id = 570000726, lessonId = 13645, type = ChallengeType.SELECT, question = "Which word means 'to ask'?", orderIndex = 12) {
                option(id = 1701001454, text = "問う", romaji = "とう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_358.ogg")
                option(id = 1701001455, text = "強まる", romaji = "つよまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_355.ogg")
                option(id = 1701001456, text = "高まる", romaji = "たかまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_354.ogg")
            }
            challenge(id = 570000727, lessonId = 13645, type = ChallengeType.SELECT, question = "Which word means 'bankruptcy'?", orderIndex = 13) {
                option(id = 1701001457, text = "倒産", romaji = "とうさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_359.ogg")
                option(id = 1701001458, text = "強まる", romaji = "つよまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_355.ogg")
                option(id = 1701001459, text = "高まる", romaji = "たかまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_354.ogg")
            }
            challenge(id = 570000728, lessonId = 13645, type = ChallengeType.SELECT, question = "Which word means 'obvious'?", orderIndex = 14) {
                option(id = 1701001460, text = "強まる", romaji = "つよまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_355.ogg")
                option(id = 1701001461, text = "当然", romaji = "とうぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_360.ogg")
                option(id = 1701001462, text = "高まる", romaji = "たかまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_354.ogg")
            }
            challenge(id = 570000729, lessonId = 13645, type = ChallengeType.SELECT, question = "Which word means 'to plot'?", orderIndex = 15) {
                option(id = 1701001463, text = "図る", romaji = "はかる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_361.ogg")
                option(id = 1701001464, text = "強まる", romaji = "つよまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_355.ogg")
                option(id = 1701001465, text = "高まる", romaji = "たかまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_354.ogg")
            }
            challenge(id = 570000730, lessonId = 13646, type = ChallengeType.INTRO, question = "to spread", orderIndex = 0) {
                option(id = 1701001466, text = "広まる", romaji = "ひろまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_362.ogg")
            }
            challenge(id = 570000731, lessonId = 13646, type = ChallengeType.INTRO, question = "feel relieved", orderIndex = 1) {
                option(id = 1701001467, text = "ほっと", romaji = "ほっと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_363.ogg")
            }
            challenge(id = 570000732, lessonId = 13646, type = ChallengeType.INTRO, question = "to", orderIndex = 2) {
                option(id = 1701001468, text = "見掛ける", romaji = "みかける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_364.ogg")
            }
            challenge(id = 570000733, lessonId = 13646, type = ChallengeType.INTRO, question = "display", orderIndex = 3) {
                option(id = 1701001469, text = "表示", romaji = "ひょうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_365.ogg")
            }
            challenge(id = 570000734, lessonId = 13646, type = ChallengeType.INTRO, question = "oxygen", orderIndex = 4) {
                option(id = 1701001470, text = "酸素", romaji = "さんそ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_366.ogg")
            }
            challenge(id = 570000735, lessonId = 13646, type = ChallengeType.INTRO, question = "payment", orderIndex = 5) {
                option(id = 1701001471, text = "支給", romaji = "しきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_367.ogg")
            }
            challenge(id = 570000736, lessonId = 13646, type = ChallengeType.INTRO, question = "stimulus", orderIndex = 6) {
                option(id = 1701001472, text = "刺激", romaji = "しげき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_368.ogg")
            }
            challenge(id = 570000737, lessonId = 13646, type = ChallengeType.INTRO, question = "resources", orderIndex = 7) {
                option(id = 1701001473, text = "資源", romaji = "しげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_369.ogg")
            }
            challenge(id = 570000738, lessonId = 13646, type = ChallengeType.SELECT, question = "Which word means 'to spread'?", orderIndex = 8) {
                option(id = 1701001474, text = "ほっと", romaji = "ほっと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_363.ogg")
                option(id = 1701001475, text = "広まる", romaji = "ひろまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_362.ogg")
                option(id = 1701001476, text = "見掛ける", romaji = "みかける", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_364.ogg")
            }
            challenge(id = 570000739, lessonId = 13646, type = ChallengeType.SELECT, question = "Which word means 'feel relieved'?", orderIndex = 9) {
                option(id = 1701001477, text = "ほっと", romaji = "ほっと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_363.ogg")
                option(id = 1701001478, text = "広まる", romaji = "ひろまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_362.ogg")
                option(id = 1701001479, text = "見掛ける", romaji = "みかける", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_364.ogg")
            }
            challenge(id = 570000740, lessonId = 13646, type = ChallengeType.SELECT, question = "Which word means 'to'?", orderIndex = 10) {
                option(id = 1701001480, text = "ほっと", romaji = "ほっと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_363.ogg")
                option(id = 1701001481, text = "広まる", romaji = "ひろまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_362.ogg")
                option(id = 1701001482, text = "見掛ける", romaji = "みかける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_364.ogg")
            }
            challenge(id = 570000741, lessonId = 13646, type = ChallengeType.SELECT, question = "Which word means 'display'?", orderIndex = 11) {
                option(id = 1701001483, text = "ほっと", romaji = "ほっと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_363.ogg")
                option(id = 1701001484, text = "広まる", romaji = "ひろまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_362.ogg")
                option(id = 1701001485, text = "表示", romaji = "ひょうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_365.ogg")
            }
            challenge(id = 570000742, lessonId = 13646, type = ChallengeType.SELECT, question = "Which word means 'oxygen'?", orderIndex = 12) {
                option(id = 1701001486, text = "ほっと", romaji = "ほっと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_363.ogg")
                option(id = 1701001487, text = "広まる", romaji = "ひろまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_362.ogg")
                option(id = 1701001488, text = "酸素", romaji = "さんそ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_366.ogg")
            }
            challenge(id = 570000743, lessonId = 13646, type = ChallengeType.SELECT, question = "Which word means 'payment'?", orderIndex = 13) {
                option(id = 1701001489, text = "ほっと", romaji = "ほっと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_363.ogg")
                option(id = 1701001490, text = "広まる", romaji = "ひろまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_362.ogg")
                option(id = 1701001491, text = "支給", romaji = "しきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_367.ogg")
            }
            challenge(id = 570000744, lessonId = 13646, type = ChallengeType.SELECT, question = "Which word means 'stimulus'?", orderIndex = 14) {
                option(id = 1701001492, text = "ほっと", romaji = "ほっと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_363.ogg")
                option(id = 1701001493, text = "刺激", romaji = "しげき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_368.ogg")
                option(id = 1701001494, text = "広まる", romaji = "ひろまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_362.ogg")
            }
            challenge(id = 570000745, lessonId = 13646, type = ChallengeType.SELECT, question = "Which word means 'resources'?", orderIndex = 15) {
                option(id = 1701001495, text = "ほっと", romaji = "ほっと", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_363.ogg")
                option(id = 1701001496, text = "広まる", romaji = "ひろまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_362.ogg")
                option(id = 1701001497, text = "資源", romaji = "しげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_369.ogg")
            }
            challenge(id = 570000746, lessonId = 13647, type = ChallengeType.INTRO, question = "expenditure", orderIndex = 0) {
                option(id = 1701001498, text = "支出", romaji = "ししゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_370.ogg")
            }
            challenge(id = 570000747, lessonId = 13647, type = ChallengeType.INTRO, question = "to sink", orderIndex = 1) {
                option(id = 1701001499, text = "沈む", romaji = "しずむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_371.ogg")
            }
            challenge(id = 570000748, lessonId = 13647, type = ChallengeType.INTRO, question = "thought", orderIndex = 2) {
                option(id = 1701001500, text = "思想", romaji = "しそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_372.ogg")
            }
            challenge(id = 570000749, lessonId = 13647, type = ChallengeType.INTRO, question = "moisture", orderIndex = 3) {
                option(id = 1701001501, text = "湿気", romaji = "しっけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_373.ogg")
            }
            challenge(id = 570000750, lessonId = 13647, type = ChallengeType.INTRO, question = "enforcement", orderIndex = 4) {
                option(id = 1701001502, text = "実施", romaji = "じっし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_374.ogg")
            }
            challenge(id = 570000751, lessonId = 13647, type = ChallengeType.INTRO, question = "branch store", orderIndex = 5) {
                option(id = 1701001503, text = "支店", romaji = "してん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_375.ogg")
            }
            challenge(id = 570000752, lessonId = 13647, type = ChallengeType.INTRO, question = "sisters", orderIndex = 6) {
                option(id = 1701001504, text = "姉妹", romaji = "しまい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_376.ogg")
            }
            challenge(id = 570000753, lessonId = 13647, type = ChallengeType.INTRO, question = "harvest", orderIndex = 7) {
                option(id = 1701001505, text = "収穫", romaji = "しゅうかく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_377.ogg")
            }
            challenge(id = 570000754, lessonId = 13647, type = ChallengeType.SELECT, question = "Which word means 'expenditure'?", orderIndex = 8) {
                option(id = 1701001506, text = "思想", romaji = "しそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_372.ogg")
                option(id = 1701001507, text = "支出", romaji = "ししゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_370.ogg")
                option(id = 1701001508, text = "沈む", romaji = "しずむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_371.ogg")
            }
            challenge(id = 570000755, lessonId = 13647, type = ChallengeType.SELECT, question = "Which word means 'to sink'?", orderIndex = 9) {
                option(id = 1701001509, text = "思想", romaji = "しそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_372.ogg")
                option(id = 1701001510, text = "支出", romaji = "ししゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_370.ogg")
                option(id = 1701001511, text = "沈む", romaji = "しずむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_371.ogg")
            }
            challenge(id = 570000756, lessonId = 13647, type = ChallengeType.SELECT, question = "Which word means 'thought'?", orderIndex = 10) {
                option(id = 1701001512, text = "思想", romaji = "しそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_372.ogg")
                option(id = 1701001513, text = "支出", romaji = "ししゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_370.ogg")
                option(id = 1701001514, text = "沈む", romaji = "しずむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_371.ogg")
            }
            challenge(id = 570000757, lessonId = 13647, type = ChallengeType.SELECT, question = "Which word means 'moisture'?", orderIndex = 11) {
                option(id = 1701001515, text = "支出", romaji = "ししゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_370.ogg")
                option(id = 1701001516, text = "沈む", romaji = "しずむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_371.ogg")
                option(id = 1701001517, text = "湿気", romaji = "しっけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_373.ogg")
            }
            challenge(id = 570000758, lessonId = 13647, type = ChallengeType.SELECT, question = "Which word means 'enforcement'?", orderIndex = 12) {
                option(id = 1701001518, text = "実施", romaji = "じっし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_374.ogg")
                option(id = 1701001519, text = "支出", romaji = "ししゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_370.ogg")
                option(id = 1701001520, text = "沈む", romaji = "しずむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_371.ogg")
            }
            challenge(id = 570000759, lessonId = 13647, type = ChallengeType.SELECT, question = "Which word means 'branch store'?", orderIndex = 13) {
                option(id = 1701001521, text = "支出", romaji = "ししゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_370.ogg")
                option(id = 1701001522, text = "支店", romaji = "してん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_375.ogg")
                option(id = 1701001523, text = "沈む", romaji = "しずむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_371.ogg")
            }
            challenge(id = 570000760, lessonId = 13647, type = ChallengeType.SELECT, question = "Which word means 'sisters'?", orderIndex = 14) {
                option(id = 1701001524, text = "姉妹", romaji = "しまい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_376.ogg")
                option(id = 1701001525, text = "支出", romaji = "ししゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_370.ogg")
                option(id = 1701001526, text = "沈む", romaji = "しずむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_371.ogg")
            }
            challenge(id = 570000761, lessonId = 13647, type = ChallengeType.SELECT, question = "Which word means 'harvest'?", orderIndex = 15) {
                option(id = 1701001527, text = "収穫", romaji = "しゅうかく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_377.ogg")
                option(id = 1701001528, text = "支出", romaji = "ししゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_370.ogg")
                option(id = 1701001529, text = "沈む", romaji = "しずむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_371.ogg")
            }
            challenge(id = 570000762, lessonId = 13648, type = ChallengeType.INTRO, question = "religion", orderIndex = 0) {
                option(id = 1701001530, text = "宗教", romaji = "しゅうきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_378.ogg")
            }
            challenge(id = 570000763, lessonId = 13648, type = ChallengeType.INTRO, question = "finding employment", orderIndex = 1) {
                option(id = 1701001531, text = "就職", romaji = "しゅうしょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_379.ogg")
            }
            challenge(id = 570000764, lessonId = 13648, type = ChallengeType.INTRO, question = "congestion", orderIndex = 2) {
                option(id = 1701001532, text = "渋滞", romaji = "じゅうたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_380.ogg")
            }
            challenge(id = 570000765, lessonId = 13648, type = ChallengeType.INTRO, question = "concentration", orderIndex = 3) {
                option(id = 1701001533, text = "集中", romaji = "しゅうちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_381.ogg")
            }
            challenge(id = 570000766, lessonId = 13648, type = ChallengeType.INTRO, question = "inhabitants", orderIndex = 4) {
                option(id = 1701001534, text = "住民", romaji = "じゅうみん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_382.ogg")
            }
            challenge(id = 570000767, lessonId = 13648, type = ChallengeType.INTRO, question = "Prime Minister", orderIndex = 5) {
                option(id = 1701001535, text = "首相", romaji = "しゅしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_383.ogg")
            }
            challenge(id = 570000768, lessonId = 13648, type = ChallengeType.INTRO, question = "come from", orderIndex = 6) {
                option(id = 1701001536, text = "出身", romaji = "しゅっしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_384.ogg")
            }
            challenge(id = 570000769, lessonId = 13648, type = ChallengeType.INTRO, question = "capital city", orderIndex = 7) {
                option(id = 1701001537, text = "首都", romaji = "しゅと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_385.ogg")
            }
            challenge(id = 570000770, lessonId = 13648, type = ChallengeType.SELECT, question = "Which word means 'religion'?", orderIndex = 8) {
                option(id = 1701001538, text = "宗教", romaji = "しゅうきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_378.ogg")
                option(id = 1701001539, text = "就職", romaji = "しゅうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_379.ogg")
                option(id = 1701001540, text = "渋滞", romaji = "じゅうたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_380.ogg")
            }
            challenge(id = 570000771, lessonId = 13648, type = ChallengeType.SELECT, question = "Which word means 'finding employment'?", orderIndex = 9) {
                option(id = 1701001541, text = "宗教", romaji = "しゅうきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_378.ogg")
                option(id = 1701001542, text = "就職", romaji = "しゅうしょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_379.ogg")
                option(id = 1701001543, text = "渋滞", romaji = "じゅうたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_380.ogg")
            }
            challenge(id = 570000772, lessonId = 13648, type = ChallengeType.SELECT, question = "Which word means 'congestion'?", orderIndex = 10) {
                option(id = 1701001544, text = "宗教", romaji = "しゅうきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_378.ogg")
                option(id = 1701001545, text = "就職", romaji = "しゅうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_379.ogg")
                option(id = 1701001546, text = "渋滞", romaji = "じゅうたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_380.ogg")
            }
            challenge(id = 570000773, lessonId = 13648, type = ChallengeType.SELECT, question = "Which word means 'concentration'?", orderIndex = 11) {
                option(id = 1701001547, text = "宗教", romaji = "しゅうきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_378.ogg")
                option(id = 1701001548, text = "就職", romaji = "しゅうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_379.ogg")
                option(id = 1701001549, text = "集中", romaji = "しゅうちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_381.ogg")
            }
            challenge(id = 570000774, lessonId = 13648, type = ChallengeType.SELECT, question = "Which word means 'inhabitants'?", orderIndex = 12) {
                option(id = 1701001550, text = "住民", romaji = "じゅうみん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_382.ogg")
                option(id = 1701001551, text = "宗教", romaji = "しゅうきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_378.ogg")
                option(id = 1701001552, text = "就職", romaji = "しゅうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_379.ogg")
            }
            challenge(id = 570000775, lessonId = 13648, type = ChallengeType.SELECT, question = "Which word means 'Prime Minister'?", orderIndex = 13) {
                option(id = 1701001553, text = "宗教", romaji = "しゅうきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_378.ogg")
                option(id = 1701001554, text = "就職", romaji = "しゅうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_379.ogg")
                option(id = 1701001555, text = "首相", romaji = "しゅしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_383.ogg")
            }
            challenge(id = 570000776, lessonId = 13648, type = ChallengeType.SELECT, question = "Which word means 'come from'?", orderIndex = 14) {
                option(id = 1701001556, text = "出身", romaji = "しゅっしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_384.ogg")
                option(id = 1701001557, text = "宗教", romaji = "しゅうきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_378.ogg")
                option(id = 1701001558, text = "就職", romaji = "しゅうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_379.ogg")
            }
            challenge(id = 570000777, lessonId = 13648, type = ChallengeType.SELECT, question = "Which word means 'capital city'?", orderIndex = 15) {
                option(id = 1701001559, text = "宗教", romaji = "しゅうきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_378.ogg")
                option(id = 1701001560, text = "就職", romaji = "しゅうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_379.ogg")
                option(id = 1701001561, text = "首都", romaji = "しゅと", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_385.ogg")
            }
            challenge(id = 570000778, lessonId = 13649, type = ChallengeType.INTRO, question = "housewife", orderIndex = 0) {
                option(id = 1701001562, text = "主婦", romaji = "しゅふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_386.ogg")
            }
            challenge(id = 570000779, lessonId = 13649, type = ChallengeType.INTRO, question = "demand", orderIndex = 1) {
                option(id = 1701001563, text = "需要", romaji = "じゅよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_387.ogg")
            }
            challenge(id = 570000780, lessonId = 13649, type = ChallengeType.INTRO, question = "order", orderIndex = 2) {
                option(id = 1701001564, text = "順", romaji = "じゅん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_388.ogg")
            }
            challenge(id = 570000781, lessonId = 13649, type = ChallengeType.INTRO, question = "moment", orderIndex = 3) {
                option(id = 1701001565, text = "瞬間", romaji = "しゅんかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_389.ogg")
            }
            challenge(id = 570000782, lessonId = 13649, type = ChallengeType.INTRO, question = "turn", orderIndex = 4) {
                option(id = 1701001566, text = "順番", romaji = "じゅんばん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_390.ogg")
            }
            challenge(id = 570000783, lessonId = 13649, type = ChallengeType.INTRO, question = "chapter", orderIndex = 5) {
                option(id = 1701001567, text = "章", romaji = "しょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_391.ogg")
            }
            challenge(id = 570000784, lessonId = 13649, type = ChallengeType.INTRO, question = "noon", orderIndex = 6) {
                option(id = 1701001568, text = "正午", romaji = "しょうご", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_392.ogg")
            }
            challenge(id = 570000785, lessonId = 13649, type = ChallengeType.INTRO, question = "symptoms", orderIndex = 7) {
                option(id = 1701001569, text = "症状", romaji = "しょうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_393.ogg")
            }
            challenge(id = 570000786, lessonId = 13649, type = ChallengeType.SELECT, question = "Which word means 'housewife'?", orderIndex = 8) {
                option(id = 1701001570, text = "主婦", romaji = "しゅふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_386.ogg")
                option(id = 1701001571, text = "需要", romaji = "じゅよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_387.ogg")
                option(id = 1701001572, text = "順", romaji = "じゅん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_388.ogg")
            }
            challenge(id = 570000787, lessonId = 13649, type = ChallengeType.SELECT, question = "Which word means 'demand'?", orderIndex = 9) {
                option(id = 1701001573, text = "主婦", romaji = "しゅふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_386.ogg")
                option(id = 1701001574, text = "需要", romaji = "じゅよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_387.ogg")
                option(id = 1701001575, text = "順", romaji = "じゅん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_388.ogg")
            }
            challenge(id = 570000788, lessonId = 13649, type = ChallengeType.SELECT, question = "Which word means 'order'?", orderIndex = 10) {
                option(id = 1701001576, text = "主婦", romaji = "しゅふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_386.ogg")
                option(id = 1701001577, text = "需要", romaji = "じゅよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_387.ogg")
                option(id = 1701001578, text = "順", romaji = "じゅん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_388.ogg")
            }
            challenge(id = 570000789, lessonId = 13649, type = ChallengeType.SELECT, question = "Which word means 'moment'?", orderIndex = 11) {
                option(id = 1701001579, text = "主婦", romaji = "しゅふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_386.ogg")
                option(id = 1701001580, text = "瞬間", romaji = "しゅんかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_389.ogg")
                option(id = 1701001581, text = "需要", romaji = "じゅよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_387.ogg")
            }
            challenge(id = 570000790, lessonId = 13649, type = ChallengeType.SELECT, question = "Which word means 'turn'?", orderIndex = 12) {
                option(id = 1701001582, text = "主婦", romaji = "しゅふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_386.ogg")
                option(id = 1701001583, text = "需要", romaji = "じゅよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_387.ogg")
                option(id = 1701001584, text = "順番", romaji = "じゅんばん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_390.ogg")
            }
            challenge(id = 570000791, lessonId = 13649, type = ChallengeType.SELECT, question = "Which word means 'chapter'?", orderIndex = 13) {
                option(id = 1701001585, text = "主婦", romaji = "しゅふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_386.ogg")
                option(id = 1701001586, text = "章", romaji = "しょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_391.ogg")
                option(id = 1701001587, text = "需要", romaji = "じゅよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_387.ogg")
            }
            challenge(id = 570000792, lessonId = 13649, type = ChallengeType.SELECT, question = "Which word means 'noon'?", orderIndex = 14) {
                option(id = 1701001588, text = "主婦", romaji = "しゅふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_386.ogg")
                option(id = 1701001589, text = "正午", romaji = "しょうご", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_392.ogg")
                option(id = 1701001590, text = "需要", romaji = "じゅよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_387.ogg")
            }
            challenge(id = 570000793, lessonId = 13649, type = ChallengeType.SELECT, question = "Which word means 'symptoms'?", orderIndex = 15) {
                option(id = 1701001591, text = "主婦", romaji = "しゅふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_386.ogg")
                option(id = 1701001592, text = "症状", romaji = "しょうじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_393.ogg")
                option(id = 1701001593, text = "需要", romaji = "じゅよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_387.ogg")
            }
            challenge(id = 570000794, lessonId = 13650, type = ChallengeType.INTRO, question = "first class", orderIndex = 0) {
                option(id = 1701001594, text = "上等", romaji = "じょうとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_394.ogg")
            }
            challenge(id = 570000795, lessonId = 13650, type = ChallengeType.INTRO, question = "collision", orderIndex = 1) {
                option(id = 1701001595, text = "衝突", romaji = "しょうとつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_395.ogg")
            }
            challenge(id = 570000796, lessonId = 13650, type = ChallengeType.INTRO, question = "prize", orderIndex = 2) {
                option(id = 1701001596, text = "賞品", romaji = "しょうひん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_396.ogg")
            }
            challenge(id = 570000797, lessonId = 13650, type = ChallengeType.INTRO, question = "proof", orderIndex = 3) {
                option(id = 1701001597, text = "証明", romaji = "しょうめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_397.ogg")
            }
            challenge(id = 570000798, lessonId = 13650, type = ChallengeType.INTRO, question = "queen", orderIndex = 4) {
                option(id = 1701001598, text = "女王", romaji = "じょおう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_398.ogg")
            }
            challenge(id = 570000799, lessonId = 13650, type = ChallengeType.INTRO, question = "dining table", orderIndex = 5) {
                option(id = 1701001599, text = "食卓", romaji = "しょくたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_399.ogg")
            }
            challenge(id = 570000800, lessonId = 13650, type = ChallengeType.INTRO, question = "plant", orderIndex = 6) {
                option(id = 1701001600, text = "植物", romaji = "しょくぶつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_400.ogg")
            }
            challenge(id = 570000801, lessonId = 13650, type = ChallengeType.INTRO, question = "appetite", orderIndex = 7) {
                option(id = 1701001601, text = "食欲", romaji = "しょくよく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_401.ogg")
            }
            challenge(id = 570000802, lessonId = 13650, type = ChallengeType.SELECT, question = "Which word means 'first class'?", orderIndex = 8) {
                option(id = 1701001602, text = "上等", romaji = "じょうとう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_394.ogg")
                option(id = 1701001603, text = "衝突", romaji = "しょうとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_395.ogg")
                option(id = 1701001604, text = "賞品", romaji = "しょうひん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_396.ogg")
            }
            challenge(id = 570000803, lessonId = 13650, type = ChallengeType.SELECT, question = "Which word means 'collision'?", orderIndex = 9) {
                option(id = 1701001605, text = "上等", romaji = "じょうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_394.ogg")
                option(id = 1701001606, text = "衝突", romaji = "しょうとつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_395.ogg")
                option(id = 1701001607, text = "賞品", romaji = "しょうひん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_396.ogg")
            }
            challenge(id = 570000804, lessonId = 13650, type = ChallengeType.SELECT, question = "Which word means 'prize'?", orderIndex = 10) {
                option(id = 1701001608, text = "上等", romaji = "じょうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_394.ogg")
                option(id = 1701001609, text = "衝突", romaji = "しょうとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_395.ogg")
                option(id = 1701001610, text = "賞品", romaji = "しょうひん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_396.ogg")
            }
            challenge(id = 570000805, lessonId = 13650, type = ChallengeType.SELECT, question = "Which word means 'proof'?", orderIndex = 11) {
                option(id = 1701001611, text = "上等", romaji = "じょうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_394.ogg")
                option(id = 1701001612, text = "衝突", romaji = "しょうとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_395.ogg")
                option(id = 1701001613, text = "証明", romaji = "しょうめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_397.ogg")
            }
            challenge(id = 570000806, lessonId = 13650, type = ChallengeType.SELECT, question = "Which word means 'queen'?", orderIndex = 12) {
                option(id = 1701001614, text = "上等", romaji = "じょうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_394.ogg")
                option(id = 1701001615, text = "女王", romaji = "じょおう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_398.ogg")
                option(id = 1701001616, text = "衝突", romaji = "しょうとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_395.ogg")
            }
            challenge(id = 570000807, lessonId = 13650, type = ChallengeType.SELECT, question = "Which word means 'dining table'?", orderIndex = 13) {
                option(id = 1701001617, text = "上等", romaji = "じょうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_394.ogg")
                option(id = 1701001618, text = "衝突", romaji = "しょうとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_395.ogg")
                option(id = 1701001619, text = "食卓", romaji = "しょくたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_399.ogg")
            }
            challenge(id = 570000808, lessonId = 13650, type = ChallengeType.SELECT, question = "Which word means 'plant'?", orderIndex = 14) {
                option(id = 1701001620, text = "上等", romaji = "じょうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_394.ogg")
                option(id = 1701001621, text = "植物", romaji = "しょくぶつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_400.ogg")
                option(id = 1701001622, text = "衝突", romaji = "しょうとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_395.ogg")
            }
            challenge(id = 570000809, lessonId = 13650, type = ChallengeType.SELECT, question = "Which word means 'appetite'?", orderIndex = 15) {
                option(id = 1701001623, text = "上等", romaji = "じょうとう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_394.ogg")
                option(id = 1701001624, text = "衝突", romaji = "しょうとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_395.ogg")
                option(id = 1701001625, text = "食欲", romaji = "しょくよく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_401.ogg")
            }
            challenge(id = 570000810, lessonId = 13651, type = ChallengeType.INTRO, question = "provisions", orderIndex = 0) {
                option(id = 1701001626, text = "食糧", romaji = "しょくりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_402.ogg")
            }
            challenge(id = 570000811, lessonId = 13651, type = ChallengeType.INTRO, question = "signature", orderIndex = 1) {
                option(id = 1701001627, text = "署名", romaji = "しょめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_403.ogg")
            }
            challenge(id = 570000812, lessonId = 13651, type = ChallengeType.INTRO, question = "processing", orderIndex = 2) {
                option(id = 1701001628, text = "処理", romaji = "しょり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_404.ogg")
            }
            challenge(id = 570000813, lessonId = 13651, type = ChallengeType.INTRO, question = "buttocks", orderIndex = 3) {
                option(id = 1701001629, text = "尻", romaji = "しり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_405.ogg")
            }
            challenge(id = 570000814, lessonId = 13651, type = ChallengeType.INTRO, question = "mark", orderIndex = 4) {
                option(id = 1701001630, text = "印", romaji = "しるし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_406.ogg")
            }
            challenge(id = 570000815, lessonId = 13651, type = ChallengeType.INTRO, question = "nerve", orderIndex = 5) {
                option(id = 1701001631, text = "神経", romaji = "しんけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_407.ogg")
            }
            challenge(id = 570000816, lessonId = 13651, type = ChallengeType.INTRO, question = "race", orderIndex = 6) {
                option(id = 1701001632, text = "人種", romaji = "じんしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_408.ogg")
            }
            challenge(id = 570000817, lessonId = 13651, type = ChallengeType.INTRO, question = "relative", orderIndex = 7) {
                option(id = 1701001633, text = "親戚", romaji = "しんせき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_409.ogg")
            }
            challenge(id = 570000818, lessonId = 13651, type = ChallengeType.SELECT, question = "Which word means 'provisions'?", orderIndex = 8) {
                option(id = 1701001634, text = "処理", romaji = "しょり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_404.ogg")
                option(id = 1701001635, text = "署名", romaji = "しょめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_403.ogg")
                option(id = 1701001636, text = "食糧", romaji = "しょくりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_402.ogg")
            }
            challenge(id = 570000819, lessonId = 13651, type = ChallengeType.SELECT, question = "Which word means 'signature'?", orderIndex = 9) {
                option(id = 1701001637, text = "処理", romaji = "しょり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_404.ogg")
                option(id = 1701001638, text = "署名", romaji = "しょめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_403.ogg")
                option(id = 1701001639, text = "食糧", romaji = "しょくりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_402.ogg")
            }
            challenge(id = 570000820, lessonId = 13651, type = ChallengeType.SELECT, question = "Which word means 'processing'?", orderIndex = 10) {
                option(id = 1701001640, text = "処理", romaji = "しょり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_404.ogg")
                option(id = 1701001641, text = "署名", romaji = "しょめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_403.ogg")
                option(id = 1701001642, text = "食糧", romaji = "しょくりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_402.ogg")
            }
            challenge(id = 570000821, lessonId = 13651, type = ChallengeType.SELECT, question = "Which word means 'buttocks'?", orderIndex = 11) {
                option(id = 1701001643, text = "尻", romaji = "しり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_405.ogg")
                option(id = 1701001644, text = "署名", romaji = "しょめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_403.ogg")
                option(id = 1701001645, text = "食糧", romaji = "しょくりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_402.ogg")
            }
            challenge(id = 570000822, lessonId = 13651, type = ChallengeType.SELECT, question = "Which word means 'mark'?", orderIndex = 12) {
                option(id = 1701001646, text = "印", romaji = "しるし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_406.ogg")
                option(id = 1701001647, text = "署名", romaji = "しょめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_403.ogg")
                option(id = 1701001648, text = "食糧", romaji = "しょくりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_402.ogg")
            }
            challenge(id = 570000823, lessonId = 13651, type = ChallengeType.SELECT, question = "Which word means 'nerve'?", orderIndex = 13) {
                option(id = 1701001649, text = "神経", romaji = "しんけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_407.ogg")
                option(id = 1701001650, text = "署名", romaji = "しょめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_403.ogg")
                option(id = 1701001651, text = "食糧", romaji = "しょくりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_402.ogg")
            }
            challenge(id = 570000824, lessonId = 13651, type = ChallengeType.SELECT, question = "Which word means 'race'?", orderIndex = 14) {
                option(id = 1701001652, text = "人種", romaji = "じんしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_408.ogg")
                option(id = 1701001653, text = "署名", romaji = "しょめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_403.ogg")
                option(id = 1701001654, text = "食糧", romaji = "しょくりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_402.ogg")
            }
            challenge(id = 570000825, lessonId = 13651, type = ChallengeType.SELECT, question = "Which word means 'relative'?", orderIndex = 15) {
                option(id = 1701001655, text = "署名", romaji = "しょめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_403.ogg")
                option(id = 1701001656, text = "親戚", romaji = "しんせき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_409.ogg")
                option(id = 1701001657, text = "食糧", romaji = "しょくりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_402.ogg")
            }
            challenge(id = 570000826, lessonId = 13652, type = ChallengeType.INTRO, question = "heart", orderIndex = 0) {
                option(id = 1701001658, text = "心臓", romaji = "しんぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_410.ogg")
            }
            challenge(id = 570000827, lessonId = 13652, type = ChallengeType.INTRO, question = "height", orderIndex = 1) {
                option(id = 1701001659, text = "身長", romaji = "しんちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_411.ogg")
            }
            challenge(id = 570000828, lessonId = 13652, type = ChallengeType.INTRO, question = "mankind", orderIndex = 2) {
                option(id = 1701001660, text = "人類", romaji = "じんるい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_412.ogg")
            }
            challenge(id = 570000829, lessonId = 13652, type = ChallengeType.INTRO, question = "nest", orderIndex = 3) {
                option(id = 1701001661, text = "巣", romaji = "す", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_413.ogg")
            }
            challenge(id = 570000830, lessonId = 13652, type = ChallengeType.INTRO, question = "level", orderIndex = 4) {
                option(id = 1701001662, text = "水準", romaji = "すいじゅん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_414.ogg")
            }
            challenge(id = 570000831, lessonId = 13652, type = ChallengeType.INTRO, question = "sleep", orderIndex = 5) {
                option(id = 1701001663, text = "睡眠", romaji = "すいみん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_415.ogg")
            }
            challenge(id = 570000832, lessonId = 13652, type = ChallengeType.INTRO, question = "to rescue from", orderIndex = 6) {
                option(id = 1701001664, text = "救う", romaji = "すくう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_416.ogg")
            }
            challenge(id = 570000833, lessonId = 13652, type = ChallengeType.INTRO, question = "muscle", orderIndex = 7) {
                option(id = 1701001665, text = "筋", romaji = "すじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_417.ogg")
            }
            challenge(id = 570000834, lessonId = 13652, type = ChallengeType.SELECT, question = "Which word means 'heart'?", orderIndex = 8) {
                option(id = 1701001666, text = "人類", romaji = "じんるい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_412.ogg")
                option(id = 1701001667, text = "心臓", romaji = "しんぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_410.ogg")
                option(id = 1701001668, text = "身長", romaji = "しんちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_411.ogg")
            }
            challenge(id = 570000835, lessonId = 13652, type = ChallengeType.SELECT, question = "Which word means 'height'?", orderIndex = 9) {
                option(id = 1701001669, text = "人類", romaji = "じんるい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_412.ogg")
                option(id = 1701001670, text = "心臓", romaji = "しんぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_410.ogg")
                option(id = 1701001671, text = "身長", romaji = "しんちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_411.ogg")
            }
            challenge(id = 570000836, lessonId = 13652, type = ChallengeType.SELECT, question = "Which word means 'mankind'?", orderIndex = 10) {
                option(id = 1701001672, text = "人類", romaji = "じんるい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_412.ogg")
                option(id = 1701001673, text = "心臓", romaji = "しんぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_410.ogg")
                option(id = 1701001674, text = "身長", romaji = "しんちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_411.ogg")
            }
            challenge(id = 570000837, lessonId = 13652, type = ChallengeType.SELECT, question = "Which word means 'nest'?", orderIndex = 11) {
                option(id = 1701001675, text = "巣", romaji = "す", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_413.ogg")
                option(id = 1701001676, text = "心臓", romaji = "しんぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_410.ogg")
                option(id = 1701001677, text = "身長", romaji = "しんちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_411.ogg")
            }
            challenge(id = 570000838, lessonId = 13652, type = ChallengeType.SELECT, question = "Which word means 'level'?", orderIndex = 12) {
                option(id = 1701001678, text = "心臓", romaji = "しんぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_410.ogg")
                option(id = 1701001679, text = "水準", romaji = "すいじゅん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_414.ogg")
                option(id = 1701001680, text = "身長", romaji = "しんちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_411.ogg")
            }
            challenge(id = 570000839, lessonId = 13652, type = ChallengeType.SELECT, question = "Which word means 'sleep'?", orderIndex = 13) {
                option(id = 1701001681, text = "心臓", romaji = "しんぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_410.ogg")
                option(id = 1701001682, text = "睡眠", romaji = "すいみん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_415.ogg")
                option(id = 1701001683, text = "身長", romaji = "しんちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_411.ogg")
            }
            challenge(id = 570000840, lessonId = 13652, type = ChallengeType.SELECT, question = "Which word means 'to rescue from'?", orderIndex = 14) {
                option(id = 1701001684, text = "心臓", romaji = "しんぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_410.ogg")
                option(id = 1701001685, text = "救う", romaji = "すくう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_416.ogg")
                option(id = 1701001686, text = "身長", romaji = "しんちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_411.ogg")
            }
            challenge(id = 570000841, lessonId = 13652, type = ChallengeType.SELECT, question = "Which word means 'muscle'?", orderIndex = 15) {
                option(id = 1701001687, text = "心臓", romaji = "しんぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_410.ogg")
                option(id = 1701001688, text = "筋", romaji = "すじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_417.ogg")
                option(id = 1701001689, text = "身長", romaji = "しんちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_411.ogg")
            }
            challenge(id = 570000842, lessonId = 13653, type = ChallengeType.INTRO, question = "to clear", orderIndex = 0) {
                option(id = 1701001690, text = "澄む", romaji = "すむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_418.ogg")
            }
            challenge(id = 570000843, lessonId = 13653, type = ChallengeType.INTRO, question = "pointed", orderIndex = 1) {
                option(id = 1701001691, text = "鋭い", romaji = "するどい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_419.ogg")
            }
            challenge(id = 570000844, lessonId = 13653, type = ChallengeType.INTRO, question = "century", orderIndex = 2) {
                option(id = 1701001692, text = "世紀", romaji = "せいき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_420.ogg")
            }
            challenge(id = 570000845, lessonId = 13653, type = ChallengeType.INTRO, question = "claim", orderIndex = 3) {
                option(id = 1701001693, text = "請求", romaji = "せいきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_421.ogg")
            }
            challenge(id = 570000846, lessonId = 13653, type = ChallengeType.INTRO, question = "restriction", orderIndex = 4) {
                option(id = 1701001694, text = "制限", romaji = "せいげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_422.ogg")
            }
            challenge(id = 570000847, lessonId = 13653, type = ChallengeType.INTRO, question = "success", orderIndex = 5) {
                option(id = 1701001695, text = "成功", romaji = "せいこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_423.ogg")
            }
            challenge(id = 570000848, lessonId = 13653, type = ChallengeType.INTRO, question = "grade", orderIndex = 6) {
                option(id = 1701001696, text = "成績", romaji = "せいせき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_424.ogg")
            }
            challenge(id = 570000849, lessonId = 13653, type = ChallengeType.INTRO, question = "system", orderIndex = 7) {
                option(id = 1701001697, text = "制度", romaji = "せいど", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_425.ogg")
            }
            challenge(id = 570000850, lessonId = 13653, type = ChallengeType.SELECT, question = "Which word means 'to clear'?", orderIndex = 8) {
                option(id = 1701001698, text = "世紀", romaji = "せいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_420.ogg")
                option(id = 1701001699, text = "澄む", romaji = "すむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_418.ogg")
                option(id = 1701001700, text = "鋭い", romaji = "するどい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_419.ogg")
            }
            challenge(id = 570000851, lessonId = 13653, type = ChallengeType.SELECT, question = "Which word means 'pointed'?", orderIndex = 9) {
                option(id = 1701001701, text = "世紀", romaji = "せいき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_420.ogg")
                option(id = 1701001702, text = "澄む", romaji = "すむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_418.ogg")
                option(id = 1701001703, text = "鋭い", romaji = "するどい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_419.ogg")
            }
            challenge(id = 570000852, lessonId = 13653, type = ChallengeType.SELECT, question = "Which word means 'century'?", orderIndex = 10) {
                option(id = 1701001704, text = "世紀", romaji = "せいき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_420.ogg")
                option(id = 1701001705, text = "澄む", romaji = "すむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_418.ogg")
                option(id = 1701001706, text = "鋭い", romaji = "するどい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_419.ogg")
            }
            challenge(id = 570000853, lessonId = 13653, type = ChallengeType.SELECT, question = "Which word means 'claim'?", orderIndex = 11) {
                option(id = 1701001707, text = "澄む", romaji = "すむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_418.ogg")
                option(id = 1701001708, text = "請求", romaji = "せいきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_421.ogg")
                option(id = 1701001709, text = "鋭い", romaji = "するどい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_419.ogg")
            }
            challenge(id = 570000854, lessonId = 13653, type = ChallengeType.SELECT, question = "Which word means 'restriction'?", orderIndex = 12) {
                option(id = 1701001710, text = "制限", romaji = "せいげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_422.ogg")
                option(id = 1701001711, text = "澄む", romaji = "すむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_418.ogg")
                option(id = 1701001712, text = "鋭い", romaji = "するどい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_419.ogg")
            }
            challenge(id = 570000855, lessonId = 13653, type = ChallengeType.SELECT, question = "Which word means 'success'?", orderIndex = 13) {
                option(id = 1701001713, text = "成功", romaji = "せいこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_423.ogg")
                option(id = 1701001714, text = "澄む", romaji = "すむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_418.ogg")
                option(id = 1701001715, text = "鋭い", romaji = "するどい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_419.ogg")
            }
            challenge(id = 570000856, lessonId = 13653, type = ChallengeType.SELECT, question = "Which word means 'grade'?", orderIndex = 14) {
                option(id = 1701001716, text = "成績", romaji = "せいせき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_424.ogg")
                option(id = 1701001717, text = "澄む", romaji = "すむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_418.ogg")
                option(id = 1701001718, text = "鋭い", romaji = "するどい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_419.ogg")
            }
            challenge(id = 570000857, lessonId = 13653, type = ChallengeType.SELECT, question = "Which word means 'system'?", orderIndex = 15) {
                option(id = 1701001719, text = "制度", romaji = "せいど", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_425.ogg")
                option(id = 1701001720, text = "澄む", romaji = "すむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_418.ogg")
                option(id = 1701001721, text = "鋭い", romaji = "するどい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_419.ogg")
            }
            challenge(id = 570000858, lessonId = 13654, type = ChallengeType.INTRO, question = "manufactured goods", orderIndex = 0) {
                option(id = 1701001722, text = "製品", romaji = "せいひん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_426.ogg")
            }
            challenge(id = 570000859, lessonId = 13654, type = ChallengeType.INTRO, question = "life", orderIndex = 1) {
                option(id = 1701001723, text = "生命", romaji = "せいめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_427.ogg")
            }
            challenge(id = 570000860, lessonId = 13654, type = ChallengeType.INTRO, question = "to get tired of", orderIndex = 2) {
                option(id = 1701001724, text = "飽きる", romaji = "あきる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_428.ogg")
            }
            challenge(id = 570000861, lessonId = 13654, type = ChallengeType.INTRO, question = "handshake", orderIndex = 3) {
                option(id = 1701001725, text = "握手", romaji = "あくしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_429.ogg")
            }
            challenge(id = 570000862, lessonId = 13654, type = ChallengeType.INTRO, question = "devil", orderIndex = 4) {
                option(id = 1701001726, text = "悪魔", romaji = "あくま", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_430.ogg")
            }
            challenge(id = 570000863, lessonId = 13654, type = ChallengeType.INTRO, question = "to keep for", orderIndex = 5) {
                option(id = 1701001727, text = "預かる", romaji = "あずかる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_431.ogg")
            }
            challenge(id = 570000864, lessonId = 13654, type = ChallengeType.INTRO, question = "to give into custody", orderIndex = 6) {
                option(id = 1701001728, text = "預ける", romaji = "あずける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_432.ogg")
            }
            challenge(id = 570000865, lessonId = 13654, type = ChallengeType.INTRO, question = "sweat", orderIndex = 7) {
                option(id = 1701001729, text = "汗", romaji = "あせ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_433.ogg")
            }
            challenge(id = 570000866, lessonId = 13654, type = ChallengeType.SELECT, question = "Which word means 'manufactured goods'?", orderIndex = 8) {
                option(id = 1701001730, text = "生命", romaji = "せいめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_427.ogg")
                option(id = 1701001731, text = "製品", romaji = "せいひん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_426.ogg")
                option(id = 1701001732, text = "飽きる", romaji = "あきる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_428.ogg")
            }
            challenge(id = 570000867, lessonId = 13654, type = ChallengeType.SELECT, question = "Which word means 'life'?", orderIndex = 9) {
                option(id = 1701001733, text = "生命", romaji = "せいめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_427.ogg")
                option(id = 1701001734, text = "製品", romaji = "せいひん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_426.ogg")
                option(id = 1701001735, text = "飽きる", romaji = "あきる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_428.ogg")
            }
            challenge(id = 570000868, lessonId = 13654, type = ChallengeType.SELECT, question = "Which word means 'to get tired of'?", orderIndex = 10) {
                option(id = 1701001736, text = "生命", romaji = "せいめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_427.ogg")
                option(id = 1701001737, text = "製品", romaji = "せいひん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_426.ogg")
                option(id = 1701001738, text = "飽きる", romaji = "あきる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_428.ogg")
            }
            challenge(id = 570000869, lessonId = 13654, type = ChallengeType.SELECT, question = "Which word means 'handshake'?", orderIndex = 11) {
                option(id = 1701001739, text = "握手", romaji = "あくしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_429.ogg")
                option(id = 1701001740, text = "生命", romaji = "せいめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_427.ogg")
                option(id = 1701001741, text = "製品", romaji = "せいひん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_426.ogg")
            }
            challenge(id = 570000870, lessonId = 13654, type = ChallengeType.SELECT, question = "Which word means 'devil'?", orderIndex = 12) {
                option(id = 1701001742, text = "悪魔", romaji = "あくま", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_430.ogg")
                option(id = 1701001743, text = "生命", romaji = "せいめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_427.ogg")
                option(id = 1701001744, text = "製品", romaji = "せいひん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_426.ogg")
            }
            challenge(id = 570000871, lessonId = 13654, type = ChallengeType.SELECT, question = "Which word means 'to keep for'?", orderIndex = 13) {
                option(id = 1701001745, text = "生命", romaji = "せいめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_427.ogg")
                option(id = 1701001746, text = "製品", romaji = "せいひん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_426.ogg")
                option(id = 1701001747, text = "預かる", romaji = "あずかる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_431.ogg")
            }
            challenge(id = 570000872, lessonId = 13654, type = ChallengeType.SELECT, question = "Which word means 'to give into custody'?", orderIndex = 14) {
                option(id = 1701001748, text = "生命", romaji = "せいめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_427.ogg")
                option(id = 1701001749, text = "製品", romaji = "せいひん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_426.ogg")
                option(id = 1701001750, text = "預ける", romaji = "あずける", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_432.ogg")
            }
            challenge(id = 570000873, lessonId = 13654, type = ChallengeType.SELECT, question = "Which word means 'sweat'?", orderIndex = 15) {
                option(id = 1701001751, text = "汗", romaji = "あせ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_433.ogg")
                option(id = 1701001752, text = "生命", romaji = "せいめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_427.ogg")
                option(id = 1701001753, text = "製品", romaji = "せいひん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_426.ogg")
            }
            challenge(id = 570000874, lessonId = 13655, type = ChallengeType.INTRO, question = "to warm oneself", orderIndex = 0) {
                option(id = 1701001754, text = "温まる", romaji = "あたたまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_434.ogg")
            }
            challenge(id = 570000875, lessonId = 13655, type = ChallengeType.INTRO, question = "to warm", orderIndex = 1) {
                option(id = 1701001755, text = "温める", romaji = "あたためる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_435.ogg")
            }
            challenge(id = 570000876, lessonId = 13655, type = ChallengeType.INTRO, question = "vicinity", orderIndex = 2) {
                option(id = 1701001756, text = "辺り", romaji = "あたり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_436.ogg")
            }
            challenge(id = 570000877, lessonId = 13655, type = ChallengeType.INTRO, question = "hole", orderIndex = 3) {
                option(id = 1701001757, text = "穴", romaji = "あな", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_437.ogg")
            }
            challenge(id = 570000878, lessonId = 13655, type = ChallengeType.INTRO, question = "oil", orderIndex = 4) {
                option(id = 1701001758, text = "油", romaji = "あぶら", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_438.ogg")
            }
            challenge(id = 570000879, lessonId = 13655, type = ChallengeType.INTRO, question = "bubble", orderIndex = 5) {
                option(id = 1701001759, text = "泡", romaji = "あわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_439.ogg")
            }
            challenge(id = 570000880, lessonId = 13655, type = ChallengeType.INTRO, question = "to become confused", orderIndex = 6) {
                option(id = 1701001760, text = "慌てる", romaji = "あわてる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_440.ogg")
            }
            challenge(id = 570000881, lessonId = 13655, type = ChallengeType.INTRO, question = "helpless", orderIndex = 7) {
                option(id = 1701001761, text = "哀れ", romaji = "あわれ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_441.ogg")
            }
            challenge(id = 570000882, lessonId = 13655, type = ChallengeType.SELECT, question = "Which word means 'to warm oneself'?", orderIndex = 8) {
                option(id = 1701001762, text = "温まる", romaji = "あたたまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_434.ogg")
                option(id = 1701001763, text = "温める", romaji = "あたためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_435.ogg")
                option(id = 1701001764, text = "辺り", romaji = "あたり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_436.ogg")
            }
            challenge(id = 570000883, lessonId = 13655, type = ChallengeType.SELECT, question = "Which word means 'to warm'?", orderIndex = 9) {
                option(id = 1701001765, text = "温まる", romaji = "あたたまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_434.ogg")
                option(id = 1701001766, text = "温める", romaji = "あたためる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_435.ogg")
                option(id = 1701001767, text = "辺り", romaji = "あたり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_436.ogg")
            }
            challenge(id = 570000884, lessonId = 13655, type = ChallengeType.SELECT, question = "Which word means 'vicinity'?", orderIndex = 10) {
                option(id = 1701001768, text = "温まる", romaji = "あたたまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_434.ogg")
                option(id = 1701001769, text = "温める", romaji = "あたためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_435.ogg")
                option(id = 1701001770, text = "辺り", romaji = "あたり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_436.ogg")
            }
            challenge(id = 570000885, lessonId = 13655, type = ChallengeType.SELECT, question = "Which word means 'hole'?", orderIndex = 11) {
                option(id = 1701001771, text = "温まる", romaji = "あたたまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_434.ogg")
                option(id = 1701001772, text = "温める", romaji = "あたためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_435.ogg")
                option(id = 1701001773, text = "穴", romaji = "あな", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_437.ogg")
            }
            challenge(id = 570000886, lessonId = 13655, type = ChallengeType.SELECT, question = "Which word means 'oil'?", orderIndex = 12) {
                option(id = 1701001774, text = "油", romaji = "あぶら", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_438.ogg")
                option(id = 1701001775, text = "温まる", romaji = "あたたまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_434.ogg")
                option(id = 1701001776, text = "温める", romaji = "あたためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_435.ogg")
            }
            challenge(id = 570000887, lessonId = 13655, type = ChallengeType.SELECT, question = "Which word means 'bubble'?", orderIndex = 13) {
                option(id = 1701001777, text = "泡", romaji = "あわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_439.ogg")
                option(id = 1701001778, text = "温まる", romaji = "あたたまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_434.ogg")
                option(id = 1701001779, text = "温める", romaji = "あたためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_435.ogg")
            }
            challenge(id = 570000888, lessonId = 13655, type = ChallengeType.SELECT, question = "Which word means 'to become confused'?", orderIndex = 14) {
                option(id = 1701001780, text = "慌てる", romaji = "あわてる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_440.ogg")
                option(id = 1701001781, text = "温まる", romaji = "あたたまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_434.ogg")
                option(id = 1701001782, text = "温める", romaji = "あたためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_435.ogg")
            }
            challenge(id = 570000889, lessonId = 13655, type = ChallengeType.SELECT, question = "Which word means 'helpless'?", orderIndex = 15) {
                option(id = 1701001783, text = "哀れ", romaji = "あわれ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_441.ogg")
                option(id = 1701001784, text = "温まる", romaji = "あたたまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_434.ogg")
                option(id = 1701001785, text = "温める", romaji = "あたためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_435.ogg")
            }
            challenge(id = 570000890, lessonId = 13656, type = ChallengeType.INTRO, question = "committee member", orderIndex = 0) {
                option(id = 1701001786, text = "委員", romaji = "いいん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_442.ogg")
            }
            challenge(id = 570000891, lessonId = 13656, type = ChallengeType.INTRO, question = "force", orderIndex = 1) {
                option(id = 1701001787, text = "勢い", romaji = "いきおい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_443.ogg")
            }
            challenge(id = 570000892, lessonId = 13656, type = ChallengeType.INTRO, question = "board", orderIndex = 2) {
                option(id = 1701001788, text = "板", romaji = "いた", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_444.ogg")
            }
            challenge(id = 570000893, lessonId = 13656, type = ChallengeType.INTRO, question = "to hold", orderIndex = 3) {
                option(id = 1701001789, text = "抱く", romaji = "いだく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_445.ogg")
            }
            challenge(id = 570000894, lessonId = 13656, type = ChallengeType.INTRO, question = "pain", orderIndex = 4) {
                option(id = 1701001790, text = "痛み", romaji = "いたみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_446.ogg")
            }
            challenge(id = 570000895, lessonId = 13656, type = ChallengeType.INTRO, question = "to come", orderIndex = 5) {
                option(id = 1701001791, text = "至る", romaji = "いたる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_447.ogg")
            }
            challenge(id = 570000896, lessonId = 13656, type = ChallengeType.INTRO, question = "market", orderIndex = 6) {
                option(id = 1701001792, text = "市場", romaji = "いちば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_448.ogg")
            }
            challenge(id = 570000897, lessonId = 13656, type = ChallengeType.INTRO, question = "a species", orderIndex = 7) {
                option(id = 1701001793, text = "一種", romaji = "いっしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_449.ogg")
            }
            challenge(id = 570000898, lessonId = 13656, type = ChallengeType.SELECT, question = "Which word means 'committee member'?", orderIndex = 8) {
                option(id = 1701001794, text = "勢い", romaji = "いきおい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_443.ogg")
                option(id = 1701001795, text = "委員", romaji = "いいん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_442.ogg")
                option(id = 1701001796, text = "板", romaji = "いた", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_444.ogg")
            }
            challenge(id = 570000899, lessonId = 13656, type = ChallengeType.SELECT, question = "Which word means 'force'?", orderIndex = 9) {
                option(id = 1701001797, text = "勢い", romaji = "いきおい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_443.ogg")
                option(id = 1701001798, text = "委員", romaji = "いいん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_442.ogg")
                option(id = 1701001799, text = "板", romaji = "いた", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_444.ogg")
            }
            challenge(id = 570000900, lessonId = 13656, type = ChallengeType.SELECT, question = "Which word means 'board'?", orderIndex = 10) {
                option(id = 1701001800, text = "勢い", romaji = "いきおい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_443.ogg")
                option(id = 1701001801, text = "委員", romaji = "いいん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_442.ogg")
                option(id = 1701001802, text = "板", romaji = "いた", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_444.ogg")
            }
            challenge(id = 570000901, lessonId = 13656, type = ChallengeType.SELECT, question = "Which word means 'to hold'?", orderIndex = 11) {
                option(id = 1701001803, text = "勢い", romaji = "いきおい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_443.ogg")
                option(id = 1701001804, text = "委員", romaji = "いいん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_442.ogg")
                option(id = 1701001805, text = "抱く", romaji = "いだく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_445.ogg")
            }
            challenge(id = 570000902, lessonId = 13656, type = ChallengeType.SELECT, question = "Which word means 'pain'?", orderIndex = 12) {
                option(id = 1701001806, text = "勢い", romaji = "いきおい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_443.ogg")
                option(id = 1701001807, text = "委員", romaji = "いいん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_442.ogg")
                option(id = 1701001808, text = "痛み", romaji = "いたみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_446.ogg")
            }
            challenge(id = 570000903, lessonId = 13656, type = ChallengeType.SELECT, question = "Which word means 'to come'?", orderIndex = 13) {
                option(id = 1701001809, text = "勢い", romaji = "いきおい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_443.ogg")
                option(id = 1701001810, text = "委員", romaji = "いいん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_442.ogg")
                option(id = 1701001811, text = "至る", romaji = "いたる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_447.ogg")
            }
            challenge(id = 570000904, lessonId = 13656, type = ChallengeType.SELECT, question = "Which word means 'market'?", orderIndex = 14) {
                option(id = 1701001812, text = "勢い", romaji = "いきおい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_443.ogg")
                option(id = 1701001813, text = "委員", romaji = "いいん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_442.ogg")
                option(id = 1701001814, text = "市場", romaji = "いちば", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_448.ogg")
            }
            challenge(id = 570000905, lessonId = 13656, type = ChallengeType.SELECT, question = "Which word means 'a species'?", orderIndex = 15) {
                option(id = 1701001815, text = "一種", romaji = "いっしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_449.ogg")
                option(id = 1701001816, text = "勢い", romaji = "いきおい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_443.ogg")
                option(id = 1701001817, text = "委員", romaji = "いいん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_442.ogg")
            }
            challenge(id = 570000906, lessonId = 13657, type = ChallengeType.INTRO, question = "a moment", orderIndex = 0) {
                option(id = 1701001818, text = "一瞬", romaji = "いっしゅん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_450.ogg")
            }
            challenge(id = 570000907, lessonId = 13657, type = ChallengeType.INTRO, question = "much more", orderIndex = 1) {
                option(id = 1701001819, text = "一層", romaji = "いっそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_451.ogg")
            }
            challenge(id = 570000908, lessonId = 13657, type = ChallengeType.INTRO, question = "one object", orderIndex = 2) {
                option(id = 1701001820, text = "一体", romaji = "いったい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_452.ogg")
            }
            challenge(id = 570000909, lessonId = 13657, type = ChallengeType.INTRO, question = "general", orderIndex = 3) {
                option(id = 1701001821, text = "一般", romaji = "いっぱん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_453.ogg")
            }
            challenge(id = 570000910, lessonId = 13657, type = ChallengeType.INTRO, question = "migration", orderIndex = 4) {
                option(id = 1701001822, text = "移動", romaji = "いどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_454.ogg")
            }
            challenge(id = 570000911, lessonId = 13657, type = ChallengeType.INTRO, question = "rice-plant", orderIndex = 5) {
                option(id = 1701001823, text = "稲", romaji = "いね", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_455.ogg")
            }
            challenge(id = 570000912, lessonId = 13657, type = ChallengeType.INTRO, question = "no", orderIndex = 6) {
                option(id = 1701001824, text = "否", romaji = "いや", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_456.ogg")
            }
            challenge(id = 570000913, lessonId = 13657, type = ChallengeType.INTRO, question = "celebration", orderIndex = 7) {
                option(id = 1701001825, text = "祝い", romaji = "いわい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_457.ogg")
            }
            challenge(id = 570000914, lessonId = 13657, type = ChallengeType.SELECT, question = "Which word means 'a moment'?", orderIndex = 8) {
                option(id = 1701001826, text = "一体", romaji = "いったい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_452.ogg")
                option(id = 1701001827, text = "一層", romaji = "いっそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_451.ogg")
                option(id = 1701001828, text = "一瞬", romaji = "いっしゅん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_450.ogg")
            }
            challenge(id = 570000915, lessonId = 13657, type = ChallengeType.SELECT, question = "Which word means 'much more'?", orderIndex = 9) {
                option(id = 1701001829, text = "一体", romaji = "いったい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_452.ogg")
                option(id = 1701001830, text = "一層", romaji = "いっそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_451.ogg")
                option(id = 1701001831, text = "一瞬", romaji = "いっしゅん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_450.ogg")
            }
            challenge(id = 570000916, lessonId = 13657, type = ChallengeType.SELECT, question = "Which word means 'one object'?", orderIndex = 10) {
                option(id = 1701001832, text = "一体", romaji = "いったい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_452.ogg")
                option(id = 1701001833, text = "一層", romaji = "いっそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_451.ogg")
                option(id = 1701001834, text = "一瞬", romaji = "いっしゅん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_450.ogg")
            }
            challenge(id = 570000917, lessonId = 13657, type = ChallengeType.SELECT, question = "Which word means 'general'?", orderIndex = 11) {
                option(id = 1701001835, text = "一層", romaji = "いっそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_451.ogg")
                option(id = 1701001836, text = "一瞬", romaji = "いっしゅん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_450.ogg")
                option(id = 1701001837, text = "一般", romaji = "いっぱん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_453.ogg")
            }
            challenge(id = 570000918, lessonId = 13657, type = ChallengeType.SELECT, question = "Which word means 'migration'?", orderIndex = 12) {
                option(id = 1701001838, text = "一層", romaji = "いっそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_451.ogg")
                option(id = 1701001839, text = "一瞬", romaji = "いっしゅん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_450.ogg")
                option(id = 1701001840, text = "移動", romaji = "いどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_454.ogg")
            }
            challenge(id = 570000919, lessonId = 13657, type = ChallengeType.SELECT, question = "Which word means 'rice-plant'?", orderIndex = 13) {
                option(id = 1701001841, text = "一層", romaji = "いっそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_451.ogg")
                option(id = 1701001842, text = "一瞬", romaji = "いっしゅん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_450.ogg")
                option(id = 1701001843, text = "稲", romaji = "いね", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_455.ogg")
            }
            challenge(id = 570000920, lessonId = 13657, type = ChallengeType.SELECT, question = "Which word means 'no'?", orderIndex = 14) {
                option(id = 1701001844, text = "一層", romaji = "いっそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_451.ogg")
                option(id = 1701001845, text = "一瞬", romaji = "いっしゅん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_450.ogg")
                option(id = 1701001846, text = "否", romaji = "いや", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_456.ogg")
            }
            challenge(id = 570000921, lessonId = 13657, type = ChallengeType.SELECT, question = "Which word means 'celebration'?", orderIndex = 15) {
                option(id = 1701001847, text = "一層", romaji = "いっそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_451.ogg")
                option(id = 1701001848, text = "一瞬", romaji = "いっしゅん", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_450.ogg")
                option(id = 1701001849, text = "祝い", romaji = "いわい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_457.ogg")
            }
            challenge(id = 570000922, lessonId = 13658, type = ChallengeType.INTRO, question = "to congratulate", orderIndex = 0) {
                option(id = 1701001850, text = "祝う", romaji = "いわう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_458.ogg")
            }
            challenge(id = 570000923, lessonId = 13658, type = ChallengeType.INTRO, question = "to complain", orderIndex = 1) {
                option(id = 1701001851, text = "訴える", romaji = "うったえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_459.ogg")
            }
            challenge(id = 570000924, lessonId = 13658, type = ChallengeType.INTRO, question = "yes or no", orderIndex = 2) {
                option(id = 1701001852, text = "有無", romaji = "うむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_460.ogg")
            }
            challenge(id = 570000925, lessonId = 13658, type = ChallengeType.INTRO, question = "to bury", orderIndex = 3) {
                option(id = 1701001853, text = "埋める", romaji = "うめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_461.ogg")
            }
            challenge(id = 570000926, lessonId = 13658, type = ChallengeType.INTRO, question = "to betray", orderIndex = 4) {
                option(id = 1701001854, text = "裏切る", romaji = "うらぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_462.ogg")
            }
            challenge(id = 570000927, lessonId = 13658, type = ChallengeType.INTRO, question = "envious", orderIndex = 5) {
                option(id = 1701001855, text = "羨ましい", romaji = "うらやましい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_463.ogg")
            }
            challenge(id = 570000928, lessonId = 13658, type = ChallengeType.INTRO, question = "eternity", orderIndex = 6) {
                option(id = 1701001856, text = "永遠", romaji = "えいえん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_464.ogg")
            }
            challenge(id = 570000929, lessonId = 13658, type = ChallengeType.INTRO, question = "feed", orderIndex = 7) {
                option(id = 1701001857, text = "餌", romaji = "えさ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_465.ogg")
            }
            challenge(id = 570000930, lessonId = 13658, type = ChallengeType.SELECT, question = "Which word means 'to congratulate'?", orderIndex = 8) {
                option(id = 1701001858, text = "有無", romaji = "うむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_460.ogg")
                option(id = 1701001859, text = "祝う", romaji = "いわう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_458.ogg")
                option(id = 1701001860, text = "訴える", romaji = "うったえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_459.ogg")
            }
            challenge(id = 570000931, lessonId = 13658, type = ChallengeType.SELECT, question = "Which word means 'to complain'?", orderIndex = 9) {
                option(id = 1701001861, text = "有無", romaji = "うむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_460.ogg")
                option(id = 1701001862, text = "祝う", romaji = "いわう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_458.ogg")
                option(id = 1701001863, text = "訴える", romaji = "うったえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_459.ogg")
            }
            challenge(id = 570000932, lessonId = 13658, type = ChallengeType.SELECT, question = "Which word means 'yes or no'?", orderIndex = 10) {
                option(id = 1701001864, text = "有無", romaji = "うむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_460.ogg")
                option(id = 1701001865, text = "祝う", romaji = "いわう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_458.ogg")
                option(id = 1701001866, text = "訴える", romaji = "うったえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_459.ogg")
            }
            challenge(id = 570000933, lessonId = 13658, type = ChallengeType.SELECT, question = "Which word means 'to bury'?", orderIndex = 11) {
                option(id = 1701001867, text = "埋める", romaji = "うめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_461.ogg")
                option(id = 1701001868, text = "祝う", romaji = "いわう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_458.ogg")
                option(id = 1701001869, text = "訴える", romaji = "うったえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_459.ogg")
            }
            challenge(id = 570000934, lessonId = 13658, type = ChallengeType.SELECT, question = "Which word means 'to betray'?", orderIndex = 12) {
                option(id = 1701001870, text = "祝う", romaji = "いわう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_458.ogg")
                option(id = 1701001871, text = "裏切る", romaji = "うらぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_462.ogg")
                option(id = 1701001872, text = "訴える", romaji = "うったえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_459.ogg")
            }
            challenge(id = 570000935, lessonId = 13658, type = ChallengeType.SELECT, question = "Which word means 'envious'?", orderIndex = 13) {
                option(id = 1701001873, text = "祝う", romaji = "いわう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_458.ogg")
                option(id = 1701001874, text = "羨ましい", romaji = "うらやましい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_463.ogg")
                option(id = 1701001875, text = "訴える", romaji = "うったえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_459.ogg")
            }
            challenge(id = 570000936, lessonId = 13658, type = ChallengeType.SELECT, question = "Which word means 'eternity'?", orderIndex = 14) {
                option(id = 1701001876, text = "永遠", romaji = "えいえん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_464.ogg")
                option(id = 1701001877, text = "祝う", romaji = "いわう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_458.ogg")
                option(id = 1701001878, text = "訴える", romaji = "うったえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_459.ogg")
            }
            challenge(id = 570000937, lessonId = 13658, type = ChallengeType.SELECT, question = "Which word means 'feed'?", orderIndex = 15) {
                option(id = 1701001879, text = "祝う", romaji = "いわう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_458.ogg")
                option(id = 1701001880, text = "訴える", romaji = "うったえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_459.ogg")
                option(id = 1701001881, text = "餌", romaji = "えさ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_465.ogg")
            }
            challenge(id = 570000938, lessonId = 13659, type = ChallengeType.INTRO, question = "postponement", orderIndex = 0) {
                option(id = 1701001882, text = "延期", romaji = "えんき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_466.ogg")
            }
            challenge(id = 570000939, lessonId = 13659, type = ChallengeType.INTRO, question = "musical performance", orderIndex = 1) {
                option(id = 1701001883, text = "演奏", romaji = "えんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_467.ogg")
            }
            challenge(id = 570000940, lessonId = 13659, type = ChallengeType.INTRO, question = "to overtake", orderIndex = 2) {
                option(id = 1701001884, text = "追い付く", romaji = "おいつく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_468.ogg")
            }
            challenge(id = 570000941, lessonId = 13659, type = ChallengeType.INTRO, question = "king", orderIndex = 3) {
                option(id = 1701001885, text = "王", romaji = "おう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_469.ogg")
            }
            challenge(id = 570000942, lessonId = 13659, type = ChallengeType.INTRO, question = "prince", orderIndex = 4) {
                option(id = 1701001886, text = "王子", romaji = "おうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_470.ogg")
            }
            challenge(id = 570000943, lessonId = 13659, type = ChallengeType.INTRO, question = "to cover", orderIndex = 5) {
                option(id = 1701001887, text = "覆う", romaji = "おおう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_471.ogg")
            }
            challenge(id = 570000944, lessonId = 13659, type = ChallengeType.INTRO, question = "hill", orderIndex = 6) {
                option(id = 1701001888, text = "丘", romaji = "おか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_472.ogg")
            }
            challenge(id = 570000945, lessonId = 13659, type = ChallengeType.INTRO, question = "open sea", orderIndex = 7) {
                option(id = 1701001889, text = "沖", romaji = "おき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_473.ogg")
            }
            challenge(id = 570000946, lessonId = 13659, type = ChallengeType.SELECT, question = "Which word means 'postponement'?", orderIndex = 8) {
                option(id = 1701001890, text = "延期", romaji = "えんき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_466.ogg")
                option(id = 1701001891, text = "演奏", romaji = "えんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_467.ogg")
                option(id = 1701001892, text = "追い付く", romaji = "おいつく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_468.ogg")
            }
            challenge(id = 570000947, lessonId = 13659, type = ChallengeType.SELECT, question = "Which word means 'musical performance'?", orderIndex = 9) {
                option(id = 1701001893, text = "延期", romaji = "えんき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_466.ogg")
                option(id = 1701001894, text = "演奏", romaji = "えんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_467.ogg")
                option(id = 1701001895, text = "追い付く", romaji = "おいつく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_468.ogg")
            }
            challenge(id = 570000948, lessonId = 13659, type = ChallengeType.SELECT, question = "Which word means 'to overtake'?", orderIndex = 10) {
                option(id = 1701001896, text = "延期", romaji = "えんき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_466.ogg")
                option(id = 1701001897, text = "演奏", romaji = "えんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_467.ogg")
                option(id = 1701001898, text = "追い付く", romaji = "おいつく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_468.ogg")
            }
            challenge(id = 570000949, lessonId = 13659, type = ChallengeType.SELECT, question = "Which word means 'king'?", orderIndex = 11) {
                option(id = 1701001899, text = "延期", romaji = "えんき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_466.ogg")
                option(id = 1701001900, text = "演奏", romaji = "えんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_467.ogg")
                option(id = 1701001901, text = "王", romaji = "おう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_469.ogg")
            }
            challenge(id = 570000950, lessonId = 13659, type = ChallengeType.SELECT, question = "Which word means 'prince'?", orderIndex = 12) {
                option(id = 1701001902, text = "延期", romaji = "えんき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_466.ogg")
                option(id = 1701001903, text = "演奏", romaji = "えんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_467.ogg")
                option(id = 1701001904, text = "王子", romaji = "おうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_470.ogg")
            }
            challenge(id = 570000951, lessonId = 13659, type = ChallengeType.SELECT, question = "Which word means 'to cover'?", orderIndex = 13) {
                option(id = 1701001905, text = "延期", romaji = "えんき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_466.ogg")
                option(id = 1701001906, text = "演奏", romaji = "えんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_467.ogg")
                option(id = 1701001907, text = "覆う", romaji = "おおう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_471.ogg")
            }
            challenge(id = 570000952, lessonId = 13659, type = ChallengeType.SELECT, question = "Which word means 'hill'?", orderIndex = 14) {
                option(id = 1701001908, text = "丘", romaji = "おか", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_472.ogg")
                option(id = 1701001909, text = "延期", romaji = "えんき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_466.ogg")
                option(id = 1701001910, text = "演奏", romaji = "えんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_467.ogg")
            }
            challenge(id = 570000953, lessonId = 13659, type = ChallengeType.SELECT, question = "Which word means 'open sea'?", orderIndex = 15) {
                option(id = 1701001911, text = "延期", romaji = "えんき", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_466.ogg")
                option(id = 1701001912, text = "沖", romaji = "おき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_473.ogg")
                option(id = 1701001913, text = "演奏", romaji = "えんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_467.ogg")
            }
            challenge(id = 570000954, lessonId = 13660, type = ChallengeType.INTRO, question = "very young", orderIndex = 0) {
                option(id = 1701001914, text = "幼い", romaji = "おさない", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_474.ogg")
            }
            challenge(id = 570000955, lessonId = 13660, type = ChallengeType.INTRO, question = "ogre", orderIndex = 1) {
                option(id = 1701001915, text = "鬼", romaji = "おに", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_475.ogg")
            }
            challenge(id = 570000956, lessonId = 13660, type = ChallengeType.INTRO, question = "band", orderIndex = 2) {
                option(id = 1701001916, text = "帯", romaji = "おび", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_476.ogg")
            }
            challenge(id = 570000957, lessonId = 13660, type = ChallengeType.INTRO, question = "to be drowned", orderIndex = 3) {
                option(id = 1701001917, text = "溺れる", romaji = "おぼれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_477.ogg")
            }
            challenge(id = 570000958, lessonId = 13660, type = ChallengeType.INTRO, question = "to exert", orderIndex = 4) {
                option(id = 1701001918, text = "及ぼす", romaji = "およぼす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_478.ogg")
            }
            challenge(id = 570000959, lessonId = 13660, type = ChallengeType.INTRO, question = "sound", orderIndex = 5) {
                option(id = 1701001919, text = "音", romaji = "おん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_479.ogg")
            }
            challenge(id = 570000960, lessonId = 13660, type = ChallengeType.INTRO, question = "harm", orderIndex = 6) {
                option(id = 1701001920, text = "害", romaji = "がい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_480.ogg")
            }
            challenge(id = 570000961, lessonId = 13660, type = ChallengeType.INTRO, question = "start", orderIndex = 7) {
                option(id = 1701001921, text = "開始", romaji = "かいし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_481.ogg")
            }
            challenge(id = 570000962, lessonId = 13660, type = ChallengeType.SELECT, question = "Which word means 'very young'?", orderIndex = 8) {
                option(id = 1701001922, text = "帯", romaji = "おび", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_476.ogg")
                option(id = 1701001923, text = "幼い", romaji = "おさない", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_474.ogg")
                option(id = 1701001924, text = "鬼", romaji = "おに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_475.ogg")
            }
            challenge(id = 570000963, lessonId = 13660, type = ChallengeType.SELECT, question = "Which word means 'ogre'?", orderIndex = 9) {
                option(id = 1701001925, text = "帯", romaji = "おび", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_476.ogg")
                option(id = 1701001926, text = "幼い", romaji = "おさない", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_474.ogg")
                option(id = 1701001927, text = "鬼", romaji = "おに", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_475.ogg")
            }
            challenge(id = 570000964, lessonId = 13660, type = ChallengeType.SELECT, question = "Which word means 'band'?", orderIndex = 10) {
                option(id = 1701001928, text = "帯", romaji = "おび", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_476.ogg")
                option(id = 1701001929, text = "幼い", romaji = "おさない", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_474.ogg")
                option(id = 1701001930, text = "鬼", romaji = "おに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_475.ogg")
            }
            challenge(id = 570000965, lessonId = 13660, type = ChallengeType.SELECT, question = "Which word means 'to be drowned'?", orderIndex = 11) {
                option(id = 1701001931, text = "幼い", romaji = "おさない", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_474.ogg")
                option(id = 1701001932, text = "溺れる", romaji = "おぼれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_477.ogg")
                option(id = 1701001933, text = "鬼", romaji = "おに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_475.ogg")
            }
            challenge(id = 570000966, lessonId = 13660, type = ChallengeType.SELECT, question = "Which word means 'to exert'?", orderIndex = 12) {
                option(id = 1701001934, text = "及ぼす", romaji = "およぼす", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_478.ogg")
                option(id = 1701001935, text = "幼い", romaji = "おさない", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_474.ogg")
                option(id = 1701001936, text = "鬼", romaji = "おに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_475.ogg")
            }
            challenge(id = 570000967, lessonId = 13660, type = ChallengeType.SELECT, question = "Which word means 'sound'?", orderIndex = 13) {
                option(id = 1701001937, text = "幼い", romaji = "おさない", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_474.ogg")
                option(id = 1701001938, text = "音", romaji = "おん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_479.ogg")
                option(id = 1701001939, text = "鬼", romaji = "おに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_475.ogg")
            }
            challenge(id = 570000968, lessonId = 13660, type = ChallengeType.SELECT, question = "Which word means 'harm'?", orderIndex = 14) {
                option(id = 1701001940, text = "害", romaji = "がい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_480.ogg")
                option(id = 1701001941, text = "幼い", romaji = "おさない", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_474.ogg")
                option(id = 1701001942, text = "鬼", romaji = "おに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_475.ogg")
            }
            challenge(id = 570000969, lessonId = 13660, type = ChallengeType.SELECT, question = "Which word means 'start'?", orderIndex = 15) {
                option(id = 1701001943, text = "幼い", romaji = "おさない", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_474.ogg")
                option(id = 1701001944, text = "開始", romaji = "かいし", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_481.ogg")
                option(id = 1701001945, text = "鬼", romaji = "おに", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_475.ogg")
            }
            challenge(id = 570000970, lessonId = 13661, type = ChallengeType.INTRO, question = "explanation", orderIndex = 0) {
                option(id = 1701001946, text = "解釈", romaji = "かいしゃく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_482.ogg")
            }
            challenge(id = 570000971, lessonId = 13661, type = ChallengeType.INTRO, question = "to keep", orderIndex = 1) {
                option(id = 1701001947, text = "飼う", romaji = "かう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_483.ogg")
            }
            challenge(id = 570000972, lessonId = 13661, type = ChallengeType.INTRO, question = "aroma", orderIndex = 2) {
                option(id = 1701001948, text = "香り", romaji = "かおり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_484.ogg")
            }
            challenge(id = 570000973, lessonId = 13661, type = ChallengeType.INTRO, question = "to hold or carry under or in the arms", orderIndex = 3) {
                option(id = 1701001949, text = "抱える", romaji = "かかえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_485.ogg")
            }
            challenge(id = 570000974, lessonId = 13661, type = ChallengeType.INTRO, question = "to sniff", orderIndex = 4) {
                option(id = 1701001950, text = "嗅ぐ", romaji = "かぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_486.ogg")
            }
            challenge(id = 570000975, lessonId = 13661, type = ChallengeType.INTRO, question = "magnification", orderIndex = 5) {
                option(id = 1701001951, text = "拡大", romaji = "かくだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_487.ogg")
            }
            challenge(id = 570000976, lessonId = 13661, type = ChallengeType.INTRO, question = "adjustment", orderIndex = 6) {
                option(id = 1701001952, text = "加減", romaji = "かげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_488.ogg")
            }
            challenge(id = 570000977, lessonId = 13661, type = ChallengeType.INTRO, question = "basket", orderIndex = 7) {
                option(id = 1701001953, text = "籠", romaji = "かご", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_489.ogg")
            }
            challenge(id = 570000978, lessonId = 13661, type = ChallengeType.SELECT, question = "Which word means 'explanation'?", orderIndex = 8) {
                option(id = 1701001954, text = "解釈", romaji = "かいしゃく", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_482.ogg")
                option(id = 1701001955, text = "飼う", romaji = "かう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_483.ogg")
                option(id = 1701001956, text = "香り", romaji = "かおり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_484.ogg")
            }
            challenge(id = 570000979, lessonId = 13661, type = ChallengeType.SELECT, question = "Which word means 'to keep'?", orderIndex = 9) {
                option(id = 1701001957, text = "解釈", romaji = "かいしゃく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_482.ogg")
                option(id = 1701001958, text = "飼う", romaji = "かう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_483.ogg")
                option(id = 1701001959, text = "香り", romaji = "かおり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_484.ogg")
            }
            challenge(id = 570000980, lessonId = 13661, type = ChallengeType.SELECT, question = "Which word means 'aroma'?", orderIndex = 10) {
                option(id = 1701001960, text = "解釈", romaji = "かいしゃく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_482.ogg")
                option(id = 1701001961, text = "飼う", romaji = "かう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_483.ogg")
                option(id = 1701001962, text = "香り", romaji = "かおり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_484.ogg")
            }
            challenge(id = 570000981, lessonId = 13661, type = ChallengeType.SELECT, question = "Which word means 'to hold or carry under or in the arms'?", orderIndex = 11) {
                option(id = 1701001963, text = "抱える", romaji = "かかえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_485.ogg")
                option(id = 1701001964, text = "解釈", romaji = "かいしゃく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_482.ogg")
                option(id = 1701001965, text = "飼う", romaji = "かう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_483.ogg")
            }
            challenge(id = 570000982, lessonId = 13661, type = ChallengeType.SELECT, question = "Which word means 'to sniff'?", orderIndex = 12) {
                option(id = 1701001966, text = "嗅ぐ", romaji = "かぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_486.ogg")
                option(id = 1701001967, text = "解釈", romaji = "かいしゃく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_482.ogg")
                option(id = 1701001968, text = "飼う", romaji = "かう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_483.ogg")
            }
            challenge(id = 570000983, lessonId = 13661, type = ChallengeType.SELECT, question = "Which word means 'magnification'?", orderIndex = 13) {
                option(id = 1701001969, text = "拡大", romaji = "かくだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_487.ogg")
                option(id = 1701001970, text = "解釈", romaji = "かいしゃく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_482.ogg")
                option(id = 1701001971, text = "飼う", romaji = "かう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_483.ogg")
            }
            challenge(id = 570000984, lessonId = 13661, type = ChallengeType.SELECT, question = "Which word means 'adjustment'?", orderIndex = 14) {
                option(id = 1701001972, text = "加減", romaji = "かげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_488.ogg")
                option(id = 1701001973, text = "解釈", romaji = "かいしゃく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_482.ogg")
                option(id = 1701001974, text = "飼う", romaji = "かう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_483.ogg")
            }
            challenge(id = 570000985, lessonId = 13661, type = ChallengeType.SELECT, question = "Which word means 'basket'?", orderIndex = 15) {
                option(id = 1701001975, text = "籠", romaji = "かご", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_489.ogg")
                option(id = 1701001976, text = "解釈", romaji = "かいしゃく", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_482.ogg")
                option(id = 1701001977, text = "飼う", romaji = "かう", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_483.ogg")
            }
            challenge(id = 570000986, lessonId = 13662, type = ChallengeType.INTRO, question = "to surround", orderIndex = 0) {
                option(id = 1701001978, text = "囲む", romaji = "かこむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
            }
            challenge(id = 570000987, lessonId = 13662, type = ChallengeType.INTRO, question = "conflagration", orderIndex = 1) {
                option(id = 1701001979, text = "火災", romaji = "かさい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
            }
            challenge(id = 570000988, lessonId = 13662, type = ChallengeType.INTRO, question = "decoration", orderIndex = 2) {
                option(id = 1701001980, text = "飾り", romaji = "かざり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_492.ogg")
            }
            challenge(id = 570000989, lessonId = 13662, type = ChallengeType.INTRO, question = "to earn income", orderIndex = 3) {
                option(id = 1701001981, text = "稼ぐ", romaji = "かせぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_493.ogg")
            }
            challenge(id = 570000990, lessonId = 13662, type = ChallengeType.INTRO, question = "sword", orderIndex = 4) {
                option(id = 1701001982, text = "刀", romaji = "かたな", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_494.ogg")
            }
            challenge(id = 570000991, lessonId = 13662, type = ChallengeType.INTRO, question = "vigor", orderIndex = 5) {
                option(id = 1701001983, text = "活気", romaji = "かっき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_495.ogg")
            }
            challenge(id = 570000992, lessonId = 13662, type = ChallengeType.INTRO, question = "action", orderIndex = 6) {
                option(id = 1701001984, text = "活動", romaji = "かつどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_496.ogg")
            }
            challenge(id = 570000993, lessonId = 13662, type = ChallengeType.INTRO, question = "conjugation", orderIndex = 7) {
                option(id = 1701001985, text = "活用", romaji = "かつよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_497.ogg")
            }
            challenge(id = 570000994, lessonId = 13662, type = ChallengeType.INTRO, question = "assumption", orderIndex = 8) {
                option(id = 1701001986, text = "仮定", romaji = "かてい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_498.ogg")
            }
            challenge(id = 570000995, lessonId = 13662, type = ChallengeType.INTRO, question = "stock", orderIndex = 9) {
                option(id = 1701001987, text = "株", romaji = "かぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_499.ogg")
            }
            challenge(id = 570000996, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'to surround'?", orderIndex = 10) {
                option(id = 1701001988, text = "囲む", romaji = "かこむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701001989, text = "火災", romaji = "かさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
                option(id = 1701001990, text = "飾り", romaji = "かざり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_492.ogg")
            }
            challenge(id = 570000997, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'conflagration'?", orderIndex = 11) {
                option(id = 1701001991, text = "囲む", romaji = "かこむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701001992, text = "火災", romaji = "かさい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
                option(id = 1701001993, text = "飾り", romaji = "かざり", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_492.ogg")
            }
            challenge(id = 570000998, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'decoration'?", orderIndex = 12) {
                option(id = 1701001994, text = "囲む", romaji = "かこむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701001995, text = "火災", romaji = "かさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
                option(id = 1701001996, text = "飾り", romaji = "かざり", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_492.ogg")
            }
            challenge(id = 570000999, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'to earn income'?", orderIndex = 13) {
                option(id = 1701001997, text = "囲む", romaji = "かこむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701001998, text = "火災", romaji = "かさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
                option(id = 1701001999, text = "稼ぐ", romaji = "かせぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_493.ogg")
            }
            challenge(id = 570001000, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'sword'?", orderIndex = 14) {
                option(id = 1701002000, text = "刀", romaji = "かたな", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_494.ogg")
                option(id = 1701002001, text = "囲む", romaji = "かこむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701002002, text = "火災", romaji = "かさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
            }
            challenge(id = 570001001, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'vigor'?", orderIndex = 15) {
                option(id = 1701002003, text = "囲む", romaji = "かこむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701002004, text = "活気", romaji = "かっき", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_495.ogg")
                option(id = 1701002005, text = "火災", romaji = "かさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
            }
            challenge(id = 570001002, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'action'?", orderIndex = 16) {
                option(id = 1701002006, text = "囲む", romaji = "かこむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701002007, text = "活動", romaji = "かつどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_496.ogg")
                option(id = 1701002008, text = "火災", romaji = "かさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
            }
            challenge(id = 570001003, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'conjugation'?", orderIndex = 17) {
                option(id = 1701002009, text = "囲む", romaji = "かこむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701002010, text = "活用", romaji = "かつよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_497.ogg")
                option(id = 1701002011, text = "火災", romaji = "かさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
            }
            challenge(id = 570001004, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'assumption'?", orderIndex = 18) {
                option(id = 1701002012, text = "仮定", romaji = "かてい", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_498.ogg")
                option(id = 1701002013, text = "囲む", romaji = "かこむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701002014, text = "火災", romaji = "かさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
            }
            challenge(id = 570001005, lessonId = 13662, type = ChallengeType.SELECT, question = "Which word means 'stock'?", orderIndex = 19) {
                option(id = 1701002015, text = "囲む", romaji = "かこむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_490.ogg")
                option(id = 1701002016, text = "株", romaji = "かぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3b_vocab_499.ogg")
                option(id = 1701002017, text = "火災", romaji = "かさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3b_vocab_491.ogg")
            }
            challenge(id = 570001006, lessonId = 13663, type = ChallengeType.STORY, question = "What is the first step of good negotiation?", orderIndex = 0, passageId = 33000003) {
                option(id = 1701002018, text = "Listening to what the other person needs", correct = true)
                option(id = 1701002019, text = "Repeating your demands loudly until others agree", correct = false)
                option(id = 1701002020, text = "Hiding your goals", correct = false)
            }
            challenge(id = 570001007, lessonId = 13663, type = ChallengeType.STORY, question = "What helps when talks reach a dead end?", orderIndex = 1, passageId = 33000003) {
                option(id = 1701002021, text = "Having another proposal prepared", correct = true)
                option(id = 1701002022, text = "Ending the friendship", correct = false)
                option(id = 1701002023, text = "Ignoring the facts", correct = false)
            }
            challenge(id = 570001008, lessonId = 13663, type = ChallengeType.STORY, question = "How is a successful negotiation judged?", orderIndex = 2, passageId = 33000003) {
                option(id = 1701002024, text = "Whether both sides accept it and can cooperate again", correct = true)
                option(id = 1701002025, text = "Solely by which side wins the larger financial share", correct = false)
                option(id = 1701002026, text = "By whoever manages to talk the longest in the meeting", correct = false)
            }
            challenge(id = 570001009, lessonId = 13663, type = ChallengeType.STORY, question = "What makes knowledge stay longer?", orderIndex = 3, passageId = 33000004) {
                option(id = 1701002027, text = "Reviewing little by little and recalling without the book", correct = true)
                option(id = 1701002028, text = "Cramming continuously all night without getting any sleep", correct = false)
                option(id = 1701002029, text = "Rereading the exact same textbook page without stopping", correct = false)
            }
            challenge(id = 570001010, lessonId = 13663, type = ChallengeType.STORY, question = "What does correcting a mistaken answer mean?", orderIndex = 4, passageId = 33000004) {
                option(id = 1701002030, text = "A valuable chance to understand more deeply", correct = true)
                option(id = 1701002031, text = "A clear signal that you should switch to a simpler topic", correct = false)
                option(id = 1701002032, text = "A waste of time", correct = false)
            }
            challenge(id = 570001011, lessonId = 13663, type = ChallengeType.STORY, question = "What is a good way to plan study?", orderIndex = 5, passageId = 33000004) {
                option(id = 1701002033, text = "Split it into short sessions and alternate subjects", correct = true)
                option(id = 1701002034, text = "Study only one subject for days", correct = false)
                option(id = 1701002035, text = "Avoid making any plan", correct = false)
            }
            challenge(id = 570002002, lessonId = 13663, type = ChallengeType.SELECT, question = "Choose the passive-with-agent particle: '先生 ___ ほめられました。'", orderIndex = 6, heldOut = true, grammaticalFocus = "ja.passive_particles", ruleText = "In passive sentences, the agent is marked by に: に. を marks direct objects, and へ marks direction.") {
                option(id = 1701003008, text = "に", correct = true)
                option(id = 1701003009, text = "を", correct = false, errorTag = "WRONG_FORM")
                option(id = 1701003010, text = "へ", correct = false, errorTag = "WRONG_FORM")
            }
            challenge(id = 570002003, lessonId = 13663, type = ChallengeType.SELECT, question = "Choose the polite request: 'Please wait a moment.'", orderIndex = 7, heldOut = true, grammaticalFocus = "ja.request_polite", ruleText = "Polite request uses te-form + ください: 待ってください. 待ちます is a plain statement, and 待つ is casual dictionary form.") {
                option(id = 1701003012, text = "待ってください", correct = true)
                option(id = 1701003013, text = "待ちます", correct = false, errorTag = "WRONG_FORM")
                option(id = 1701003014, text = "待つ", correct = false, errorTag = "WRONG_REGISTER")
            }
            passage(id = 33000003, title = "交渉と協力", body = "仕事でも家庭でも、相手と意見が違うときには話し合いが必要です。よい交渉の第一歩は、自分の要求だけを押しつけるのではなく、相手が何を必要としているかを聞くことです。そして、感情をぶつける代わりに、具体的な事実をもとに解決策を考えます。あらかじめ別の案を用意しておくと、話し合いが行き詰まったときにも役立ちます。交渉が成功したかどうかは、勝ち負けだけでは決まりません。お互いが納得し、今後も協力できる関係を築けるかどうかが大切です。話し合いを重ねることで、日常生活の人間関係も穏やかになっていくでしょう。", orderIndex = 0, lessonId = 13663, audioSrc = "asset:///audio/ja/ja_n3b_passage_33000003.ogg")
            passage(id = 33000004, title = "記憶と勉強", body = "長い時間続けて勉強しても、覚えられるとは限りません。記憶の研究によると、少しずつ間を空けて復習し、教科書を見ないで思い出す練習をすると、知識は長く残りやすくなります。また、間違えた問題を直すことは失敗ではなく、理解を深める大切な機会です。寝る前に今日覚えたことを短く確認し、十分に睡眠をとることも効果的です。勉強の計画を立てるときは、短い時間に分けて、別の科目を交互に学ぶとよいそうです。大切なのは、やみくもに努力するのではなく、自分に合った方法を見つけて続けることです。", orderIndex = 1, lessonId = 13663, audioSrc = "asset:///audio/ja/ja_n3b_passage_33000004.ogg")
            }
        )
    }
}
