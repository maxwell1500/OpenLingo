package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.models.ChallengeType

/**
 * Japanese N2 foundation (100 lemmas plus 2 graded passages), unit 58; staged contract in targets.tsv.
 * Glosses follow the open-anki-jlpt-decks N2 list; see NOTICE.
 */
object JapaneseN2VocabData {
    private data class ScopeWord(val lemma: String, val reading: String, val gloss: String, val pos: String, val audioFile: String)

    private val WORDS: List<ScopeWord> = """
青白い|あおじろい|pale|adj|ja_n2_vocab_0.ogg
飽くまで|あくまで|to the end|adv|ja_n2_vocab_1.ogg
明け方|あけがた|dawn|noun|ja_n2_vocab_2.ogg
足元|あしもと|at one's feet|noun|ja_n2_vocab_3.ogg
味わう|あじわう|to taste|verb|ja_n2_vocab_4.ogg
余る|あまる|to be left over|verb|ja_n2_vocab_5.ogg
改めて|あらためて|another time|adv|ja_n2_vocab_6.ogg
改める|あらためる|to change|verb|ja_n2_vocab_7.ogg
慌ただしい|あわただしい|busy|adj|ja_n2_vocab_8.ogg
言い付ける|いいつける|to tell|verb|ja_n2_vocab_9.ogg
意義|いぎ|meaning|noun|ja_n2_vocab_10.ogg
生き生き|いきいき|vividly|adv|ja_n2_vocab_11.ogg
生け花|いけばな|flower arrangement|noun|ja_n2_vocab_12.ogg
以後|いご|after this|noun|ja_n2_vocab_13.ogg
以降|いこう|on and after|noun|ja_n2_vocab_14.ogg
勇ましい|いさましい|brave|adj|ja_n2_vocab_15.ogg
一応|いちおう|tentatively|noun|ja_n2_vocab_16.ogg
一流|いちりゅう|first class|noun|ja_n2_vocab_17.ogg
一定|いってい|fixed|noun|ja_n2_vocab_18.ogg
移転|いてん|moving|noun|ja_n2_vocab_19.ogg
炒る|いる|to parch|verb|ja_n2_vocab_20.ogg
入れ物|いれもの|container|noun|ja_n2_vocab_21.ogg
引力|いんりょく|gravity|noun|ja_n2_vocab_22.ogg
承る|うけたまわる|to hear|verb|ja_n2_vocab_23.ogg
受け持つ|うけもつ|to take charge of|verb|ja_n2_vocab_24.ogg
打ち消す|うちけす|to deny|verb|ja_n2_vocab_25.ogg
敬う|うやまう|to show respect|verb|ja_n2_vocab_26.ogg
裏返す|うらがえす|to turn inside out|verb|ja_n2_vocab_27.ogg
裏口|うらぐち|backdoor|noun|ja_n2_vocab_28.ogg
羨む|うらやむ|to envy|verb|ja_n2_vocab_29.ogg
売り上げ|うりあげ|amount sold|noun|ja_n2_vocab_30.ogg
売り切れ|うりきれ|sold-out|noun|ja_n2_vocab_31.ogg
売り切れる|うりきれる|to be sold out|verb|ja_n2_vocab_32.ogg
売れ行き|うれゆき|sales|noun|ja_n2_vocab_33.ogg
うろうろ|うろうろ|loitering|adv|ja_n2_vocab_34.ogg
液体|えきたい|liquid|noun|ja_n2_vocab_35.ogg
園芸|えんげい|horticulture|noun|ja_n2_vocab_36.ogg
演劇|えんげき|play|noun|ja_n2_vocab_37.ogg
円周|えんしゅう|circumference|noun|ja_n2_vocab_38.ogg
延長|えんちょう|extension|noun|ja_n2_vocab_39.ogg
煙突|えんとつ|chimney|noun|ja_n2_vocab_40.ogg
追い越す|おいこす|to pass|verb|ja_n2_vocab_41.ogg
王女|おうじょ|princess|noun|ja_n2_vocab_42.ogg
応ずる|おうずる|to respond|verb|ja_n2_vocab_43.ogg
応接|おうせつ|reception|noun|ja_n2_vocab_44.ogg
応対|おうたい|receiving|noun|ja_n2_vocab_45.ogg
往復|おうふく|round trip|noun|ja_n2_vocab_46.ogg
応用|おうよう|application|noun|ja_n2_vocab_47.ogg
大通り|おおどおり|main street|noun|ja_n2_vocab_48.ogg
拝む|おがむ|to worship|verb|ja_n2_vocab_49.ogg
補う|おぎなう|to compensate for|verb|ja_n2_vocab_50.ogg
屋外|おくがい|outdoors|noun|ja_n2_vocab_51.ogg
怠る|おこたる|to neglect|verb|ja_n2_vocab_52.ogg
伯母|おば|aunt|noun|ja_n2_vocab_53.ogg
思い切り|おもいきり|with all one's strength|noun|ja_n2_vocab_54.ogg
思い込む|おもいこむ|to be under impression that|verb|ja_n2_vocab_55.ogg
重たい|おもたい|heavy|adj|ja_n2_vocab_56.ogg
親指|おやゆび|thumb|noun|ja_n2_vocab_57.ogg
温室|おんしつ|greenhouse|noun|ja_n2_vocab_58.ogg
温帯|おんたい|temperate zone|noun|ja_n2_vocab_59.ogg
開会|かいかい|opening of a meeting|noun|ja_n2_vocab_60.ogg
解散|かいさん|breakup|noun|ja_n2_vocab_61.ogg
回数|かいすう|number of times|noun|ja_n2_vocab_62.ogg
改正|かいせい|revision|noun|ja_n2_vocab_63.ogg
解説|かいせつ|explanation|noun|ja_n2_vocab_64.ogg
改造|かいぞう|remodeling|noun|ja_n2_vocab_65.ogg
開通|かいつう|opening|noun|ja_n2_vocab_66.ogg
回転|かいてん|rotation|noun|ja_n2_vocab_67.ogg
解答|かいとう|answer|noun|ja_n2_vocab_68.ogg
外部|がいぶ|the outside|noun|ja_n2_vocab_69.ogg
解放|かいほう|release|noun|ja_n2_vocab_70.ogg
海洋|かいよう|ocean|noun|ja_n2_vocab_71.ogg
家屋|かおく|house|noun|ja_n2_vocab_72.ogg
書留|かきとめ|registered mail|noun|ja_n2_vocab_73.ogg
学術|がくじゅつ|science|noun|ja_n2_vocab_74.ogg
拡張|かくちょう|expansion|noun|ja_n2_vocab_75.ogg
角度|かくど|angle|noun|ja_n2_vocab_76.ogg
学年|がくねん|year in school|noun|ja_n2_vocab_77.ogg
学部|がくぶ|department of a university undergraduate|noun|ja_n2_vocab_78.ogg
格別|かくべつ|exceptional|adv|ja_n2_vocab_79.ogg
確率|かくりつ|probability|noun|ja_n2_vocab_80.ogg
学力|がくりょく|scholarship|noun|ja_n2_vocab_81.ogg
掛け算|かけざん|multiplication|noun|ja_n2_vocab_82.ogg
可決|かけつ|approval|noun|ja_n2_vocab_83.ogg
火口|かこう|crater|noun|ja_n2_vocab_84.ogg
過失|かしつ|error|noun|ja_n2_vocab_85.ogg
箇所|かしょ|place|noun|ja_n2_vocab_86.ogg
下線|かせん|underline|noun|ja_n2_vocab_87.ogg
加速|かそく|acceleration|noun|ja_n2_vocab_88.ogg
片道|かたみち|one-way|noun|ja_n2_vocab_89.ogg
傾く|かたむく|to incline toward|verb|ja_n2_vocab_90.ogg
学会|がっかい|academic conference|noun|ja_n2_vocab_91.ogg
担ぐ|かつぐ|to shoulder|verb|ja_n2_vocab_92.ogg
活字|かつじ|printing type|noun|ja_n2_vocab_93.ogg
活力|かつりょく|vitality|noun|ja_n2_vocab_94.ogg
仮名|かな|kana|noun|ja_n2_vocab_95.ogg
加熱|かねつ|heating|noun|ja_n2_vocab_96.ogg
貨物|かもつ|cargo|noun|ja_n2_vocab_97.ogg
からかう|からかう|to ridicule|verb|ja_n2_vocab_98.ogg
空っぽ|からっぽ|empty|noun|ja_n2_vocab_99.ogg
    """.trimIndent().lines().map { line ->
        val p = line.split('|')
        ScopeWord(p[0], p[1], p[2], p[3], p[4])
    }

    val japaneseN2Units: List<UnitPayload> by lazy {
        val all = WORDS
        listOf(
            unit(id = 58, courseId = 2, title = "Unit 25: Japanese N2 Foundation", description = "Foundation vocabulary and first N2 reading passages", orderIndex = 24) {
            lesson(id = 17000, title = "Vocabulary: 青白い - 改める", orderIndex = 0)
            lesson(id = 17001, title = "Vocabulary: 慌ただしい - 勇ましい", orderIndex = 1)
            lesson(id = 17002, title = "Vocabulary: 一応 - 承る", orderIndex = 2)
            lesson(id = 17003, title = "Vocabulary: 受け持つ - 売り切れ", orderIndex = 3)
            lesson(id = 17004, title = "Vocabulary: 売り切れる - 延長", orderIndex = 4)
            lesson(id = 17005, title = "Vocabulary: 煙突 - 応用", orderIndex = 5)
            lesson(id = 17006, title = "Vocabulary: 大通り - 思い込む", orderIndex = 6)
            lesson(id = 17007, title = "Vocabulary: 重たい - 改正", orderIndex = 7)
            lesson(id = 17008, title = "Vocabulary: 解説 - 海洋", orderIndex = 8)
            lesson(id = 17009, title = "Vocabulary: 家屋 - 格別", orderIndex = 9)
            lesson(id = 17010, title = "Vocabulary: 確率 - 下線", orderIndex = 10)
            lesson(id = 17011, title = "Vocabulary: 加速 - 空っぽ", orderIndex = 11)
            lesson(id = 17012, title = "Reading: 都市の交通と暮らし", orderIndex = 12)
            challenge(id = 680000000, lessonId = 17000, type = ChallengeType.INTRO, question = "pale", orderIndex = 0) {
                option(id = 2100000000, text = "青白い", romaji = "あおじろい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_0.ogg")
            }
            challenge(id = 680000001, lessonId = 17000, type = ChallengeType.INTRO, question = "to the end", orderIndex = 1) {
                option(id = 2100000001, text = "飽くまで", romaji = "あくまで", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_1.ogg")
            }
            challenge(id = 680000002, lessonId = 17000, type = ChallengeType.INTRO, question = "dawn", orderIndex = 2) {
                option(id = 2100000002, text = "明け方", romaji = "あけがた", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_2.ogg")
            }
            challenge(id = 680000003, lessonId = 17000, type = ChallengeType.INTRO, question = "at one's feet", orderIndex = 3) {
                option(id = 2100000003, text = "足元", romaji = "あしもと", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_3.ogg")
            }
            challenge(id = 680000004, lessonId = 17000, type = ChallengeType.INTRO, question = "to taste", orderIndex = 4) {
                option(id = 2100000004, text = "味わう", romaji = "あじわう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_4.ogg")
            }
            challenge(id = 680000005, lessonId = 17000, type = ChallengeType.INTRO, question = "to be left over", orderIndex = 5) {
                option(id = 2100000005, text = "余る", romaji = "あまる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_5.ogg")
            }
            challenge(id = 680000006, lessonId = 17000, type = ChallengeType.INTRO, question = "another time", orderIndex = 6) {
                option(id = 2100000006, text = "改めて", romaji = "あらためて", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_6.ogg")
            }
            challenge(id = 680000007, lessonId = 17000, type = ChallengeType.INTRO, question = "to change", orderIndex = 7) {
                option(id = 2100000007, text = "改める", romaji = "あらためる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_7.ogg")
            }
            challenge(id = 680000008, lessonId = 17000, type = ChallengeType.SELECT, question = "Which word means 'pale'?", orderIndex = 8) {
                option(id = 2100000008, text = "明け方", romaji = "あけがた", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_2.ogg")
                option(id = 2100000009, text = "青白い", romaji = "あおじろい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_0.ogg")
                option(id = 2100000010, text = "飽くまで", romaji = "あくまで", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_1.ogg")
            }
            challenge(id = 680000009, lessonId = 17000, type = ChallengeType.SELECT, question = "Which word means 'to the end'?", orderIndex = 9) {
                option(id = 2100000011, text = "明け方", romaji = "あけがた", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_2.ogg")
                option(id = 2100000012, text = "青白い", romaji = "あおじろい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_0.ogg")
                option(id = 2100000013, text = "飽くまで", romaji = "あくまで", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_1.ogg")
            }
            challenge(id = 680000010, lessonId = 17000, type = ChallengeType.SELECT, question = "Which word means 'dawn'?", orderIndex = 10) {
                option(id = 2100000014, text = "明け方", romaji = "あけがた", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_2.ogg")
                option(id = 2100000015, text = "青白い", romaji = "あおじろい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_0.ogg")
                option(id = 2100000016, text = "飽くまで", romaji = "あくまで", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_1.ogg")
            }
            challenge(id = 680000011, lessonId = 17000, type = ChallengeType.SELECT, question = "Which word means 'at one's feet'?", orderIndex = 11) {
                option(id = 2100000017, text = "足元", romaji = "あしもと", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_3.ogg")
                option(id = 2100000018, text = "青白い", romaji = "あおじろい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_0.ogg")
                option(id = 2100000019, text = "飽くまで", romaji = "あくまで", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_1.ogg")
            }
            challenge(id = 680000012, lessonId = 17000, type = ChallengeType.SELECT, question = "Which word means 'to taste'?", orderIndex = 12) {
                option(id = 2100000020, text = "味わう", romaji = "あじわう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_4.ogg")
                option(id = 2100000021, text = "青白い", romaji = "あおじろい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_0.ogg")
                option(id = 2100000022, text = "飽くまで", romaji = "あくまで", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_1.ogg")
            }
            challenge(id = 680000013, lessonId = 17000, type = ChallengeType.SELECT, question = "Which word means 'to be left over'?", orderIndex = 13) {
                option(id = 2100000023, text = "余る", romaji = "あまる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_5.ogg")
                option(id = 2100000024, text = "青白い", romaji = "あおじろい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_0.ogg")
                option(id = 2100000025, text = "飽くまで", romaji = "あくまで", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_1.ogg")
            }
            challenge(id = 680000014, lessonId = 17000, type = ChallengeType.SELECT, question = "Which word means 'another time'?", orderIndex = 14) {
                option(id = 2100000026, text = "改めて", romaji = "あらためて", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_6.ogg")
                option(id = 2100000027, text = "青白い", romaji = "あおじろい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_0.ogg")
                option(id = 2100000028, text = "飽くまで", romaji = "あくまで", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_1.ogg")
            }
            challenge(id = 680000015, lessonId = 17000, type = ChallengeType.SELECT, question = "Which word means 'to change'?", orderIndex = 15) {
                option(id = 2100000029, text = "改める", romaji = "あらためる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_7.ogg")
                option(id = 2100000030, text = "青白い", romaji = "あおじろい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_0.ogg")
                option(id = 2100000031, text = "飽くまで", romaji = "あくまで", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_1.ogg")
            }
            challenge(id = 680000016, lessonId = 17001, type = ChallengeType.INTRO, question = "busy", orderIndex = 0) {
                option(id = 2100000032, text = "慌ただしい", romaji = "あわただしい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_8.ogg")
            }
            challenge(id = 680000017, lessonId = 17001, type = ChallengeType.INTRO, question = "to tell", orderIndex = 1) {
                option(id = 2100000033, text = "言い付ける", romaji = "いいつける", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_9.ogg")
            }
            challenge(id = 680000018, lessonId = 17001, type = ChallengeType.INTRO, question = "meaning", orderIndex = 2) {
                option(id = 2100000034, text = "意義", romaji = "いぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_10.ogg")
            }
            challenge(id = 680000019, lessonId = 17001, type = ChallengeType.INTRO, question = "vividly", orderIndex = 3) {
                option(id = 2100000035, text = "生き生き", romaji = "いきいき", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_11.ogg")
            }
            challenge(id = 680000020, lessonId = 17001, type = ChallengeType.INTRO, question = "flower arrangement", orderIndex = 4) {
                option(id = 2100000036, text = "生け花", romaji = "いけばな", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_12.ogg")
            }
            challenge(id = 680000021, lessonId = 17001, type = ChallengeType.INTRO, question = "after this", orderIndex = 5) {
                option(id = 2100000037, text = "以後", romaji = "いご", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_13.ogg")
            }
            challenge(id = 680000022, lessonId = 17001, type = ChallengeType.INTRO, question = "on and after", orderIndex = 6) {
                option(id = 2100000038, text = "以降", romaji = "いこう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_14.ogg")
            }
            challenge(id = 680000023, lessonId = 17001, type = ChallengeType.INTRO, question = "brave", orderIndex = 7) {
                option(id = 2100000039, text = "勇ましい", romaji = "いさましい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_15.ogg")
            }
            challenge(id = 680000024, lessonId = 17001, type = ChallengeType.SELECT, question = "Which word means 'busy'?", orderIndex = 8) {
                option(id = 2100000040, text = "意義", romaji = "いぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_10.ogg")
                option(id = 2100000041, text = "慌ただしい", romaji = "あわただしい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_8.ogg")
                option(id = 2100000042, text = "言い付ける", romaji = "いいつける", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_9.ogg")
            }
            challenge(id = 680000025, lessonId = 17001, type = ChallengeType.SELECT, question = "Which word means 'to tell'?", orderIndex = 9) {
                option(id = 2100000043, text = "意義", romaji = "いぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_10.ogg")
                option(id = 2100000044, text = "慌ただしい", romaji = "あわただしい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_8.ogg")
                option(id = 2100000045, text = "言い付ける", romaji = "いいつける", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_9.ogg")
            }
            challenge(id = 680000026, lessonId = 17001, type = ChallengeType.SELECT, question = "Which word means 'meaning'?", orderIndex = 10) {
                option(id = 2100000046, text = "意義", romaji = "いぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_10.ogg")
                option(id = 2100000047, text = "慌ただしい", romaji = "あわただしい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_8.ogg")
                option(id = 2100000048, text = "言い付ける", romaji = "いいつける", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_9.ogg")
            }
            challenge(id = 680000027, lessonId = 17001, type = ChallengeType.SELECT, question = "Which word means 'vividly'?", orderIndex = 11) {
                option(id = 2100000049, text = "慌ただしい", romaji = "あわただしい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_8.ogg")
                option(id = 2100000050, text = "生き生き", romaji = "いきいき", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_11.ogg")
                option(id = 2100000051, text = "言い付ける", romaji = "いいつける", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_9.ogg")
            }
            challenge(id = 680000028, lessonId = 17001, type = ChallengeType.SELECT, question = "Which word means 'flower arrangement'?", orderIndex = 12) {
                option(id = 2100000052, text = "慌ただしい", romaji = "あわただしい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_8.ogg")
                option(id = 2100000053, text = "生け花", romaji = "いけばな", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_12.ogg")
                option(id = 2100000054, text = "言い付ける", romaji = "いいつける", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_9.ogg")
            }
            challenge(id = 680000029, lessonId = 17001, type = ChallengeType.SELECT, question = "Which word means 'after this'?", orderIndex = 13) {
                option(id = 2100000055, text = "以後", romaji = "いご", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_13.ogg")
                option(id = 2100000056, text = "慌ただしい", romaji = "あわただしい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_8.ogg")
                option(id = 2100000057, text = "言い付ける", romaji = "いいつける", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_9.ogg")
            }
            challenge(id = 680000030, lessonId = 17001, type = ChallengeType.SELECT, question = "Which word means 'on and after'?", orderIndex = 14) {
                option(id = 2100000058, text = "以降", romaji = "いこう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_14.ogg")
                option(id = 2100000059, text = "慌ただしい", romaji = "あわただしい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_8.ogg")
                option(id = 2100000060, text = "言い付ける", romaji = "いいつける", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_9.ogg")
            }
            challenge(id = 680000031, lessonId = 17001, type = ChallengeType.SELECT, question = "Which word means 'brave'?", orderIndex = 15) {
                option(id = 2100000061, text = "勇ましい", romaji = "いさましい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_15.ogg")
                option(id = 2100000062, text = "慌ただしい", romaji = "あわただしい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_8.ogg")
                option(id = 2100000063, text = "言い付ける", romaji = "いいつける", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_9.ogg")
            }
            challenge(id = 680000032, lessonId = 17002, type = ChallengeType.INTRO, question = "tentatively", orderIndex = 0) {
                option(id = 2100000064, text = "一応", romaji = "いちおう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_16.ogg")
            }
            challenge(id = 680000033, lessonId = 17002, type = ChallengeType.INTRO, question = "first class", orderIndex = 1) {
                option(id = 2100000065, text = "一流", romaji = "いちりゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_17.ogg")
            }
            challenge(id = 680000034, lessonId = 17002, type = ChallengeType.INTRO, question = "fixed", orderIndex = 2) {
                option(id = 2100000066, text = "一定", romaji = "いってい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_18.ogg")
            }
            challenge(id = 680000035, lessonId = 17002, type = ChallengeType.INTRO, question = "moving", orderIndex = 3) {
                option(id = 2100000067, text = "移転", romaji = "いてん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_19.ogg")
            }
            challenge(id = 680000036, lessonId = 17002, type = ChallengeType.INTRO, question = "to parch", orderIndex = 4) {
                option(id = 2100000068, text = "炒る", romaji = "いる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_20.ogg")
            }
            challenge(id = 680000037, lessonId = 17002, type = ChallengeType.INTRO, question = "container", orderIndex = 5) {
                option(id = 2100000069, text = "入れ物", romaji = "いれもの", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_21.ogg")
            }
            challenge(id = 680000038, lessonId = 17002, type = ChallengeType.INTRO, question = "gravity", orderIndex = 6) {
                option(id = 2100000070, text = "引力", romaji = "いんりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_22.ogg")
            }
            challenge(id = 680000039, lessonId = 17002, type = ChallengeType.INTRO, question = "to hear", orderIndex = 7) {
                option(id = 2100000071, text = "承る", romaji = "うけたまわる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_23.ogg")
            }
            challenge(id = 680000040, lessonId = 17002, type = ChallengeType.SELECT, question = "Which word means 'tentatively'?", orderIndex = 8) {
                option(id = 2100000072, text = "一定", romaji = "いってい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_18.ogg")
                option(id = 2100000073, text = "一応", romaji = "いちおう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_16.ogg")
                option(id = 2100000074, text = "一流", romaji = "いちりゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_17.ogg")
            }
            challenge(id = 680000041, lessonId = 17002, type = ChallengeType.SELECT, question = "Which word means 'first class'?", orderIndex = 9) {
                option(id = 2100000075, text = "一定", romaji = "いってい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_18.ogg")
                option(id = 2100000076, text = "一応", romaji = "いちおう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_16.ogg")
                option(id = 2100000077, text = "一流", romaji = "いちりゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_17.ogg")
            }
            challenge(id = 680000042, lessonId = 17002, type = ChallengeType.SELECT, question = "Which word means 'fixed'?", orderIndex = 10) {
                option(id = 2100000078, text = "一定", romaji = "いってい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_18.ogg")
                option(id = 2100000079, text = "一応", romaji = "いちおう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_16.ogg")
                option(id = 2100000080, text = "一流", romaji = "いちりゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_17.ogg")
            }
            challenge(id = 680000043, lessonId = 17002, type = ChallengeType.SELECT, question = "Which word means 'moving'?", orderIndex = 11) {
                option(id = 2100000081, text = "一応", romaji = "いちおう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_16.ogg")
                option(id = 2100000082, text = "一流", romaji = "いちりゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_17.ogg")
                option(id = 2100000083, text = "移転", romaji = "いてん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_19.ogg")
            }
            challenge(id = 680000044, lessonId = 17002, type = ChallengeType.SELECT, question = "Which word means 'to parch'?", orderIndex = 12) {
                option(id = 2100000084, text = "一応", romaji = "いちおう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_16.ogg")
                option(id = 2100000085, text = "一流", romaji = "いちりゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_17.ogg")
                option(id = 2100000086, text = "炒る", romaji = "いる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_20.ogg")
            }
            challenge(id = 680000045, lessonId = 17002, type = ChallengeType.SELECT, question = "Which word means 'container'?", orderIndex = 13) {
                option(id = 2100000087, text = "一応", romaji = "いちおう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_16.ogg")
                option(id = 2100000088, text = "一流", romaji = "いちりゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_17.ogg")
                option(id = 2100000089, text = "入れ物", romaji = "いれもの", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_21.ogg")
            }
            challenge(id = 680000046, lessonId = 17002, type = ChallengeType.SELECT, question = "Which word means 'gravity'?", orderIndex = 14) {
                option(id = 2100000090, text = "一応", romaji = "いちおう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_16.ogg")
                option(id = 2100000091, text = "一流", romaji = "いちりゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_17.ogg")
                option(id = 2100000092, text = "引力", romaji = "いんりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_22.ogg")
            }
            challenge(id = 680000047, lessonId = 17002, type = ChallengeType.SELECT, question = "Which word means 'to hear'?", orderIndex = 15) {
                option(id = 2100000093, text = "一応", romaji = "いちおう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_16.ogg")
                option(id = 2100000094, text = "一流", romaji = "いちりゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_17.ogg")
                option(id = 2100000095, text = "承る", romaji = "うけたまわる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_23.ogg")
            }
            challenge(id = 680000048, lessonId = 17003, type = ChallengeType.INTRO, question = "to take charge of", orderIndex = 0) {
                option(id = 2100000096, text = "受け持つ", romaji = "うけもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_24.ogg")
            }
            challenge(id = 680000049, lessonId = 17003, type = ChallengeType.INTRO, question = "to deny", orderIndex = 1) {
                option(id = 2100000097, text = "打ち消す", romaji = "うちけす", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_25.ogg")
            }
            challenge(id = 680000050, lessonId = 17003, type = ChallengeType.INTRO, question = "to show respect", orderIndex = 2) {
                option(id = 2100000098, text = "敬う", romaji = "うやまう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_26.ogg")
            }
            challenge(id = 680000051, lessonId = 17003, type = ChallengeType.INTRO, question = "to turn inside out", orderIndex = 3) {
                option(id = 2100000099, text = "裏返す", romaji = "うらがえす", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_27.ogg")
            }
            challenge(id = 680000052, lessonId = 17003, type = ChallengeType.INTRO, question = "backdoor", orderIndex = 4) {
                option(id = 2100000100, text = "裏口", romaji = "うらぐち", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_28.ogg")
            }
            challenge(id = 680000053, lessonId = 17003, type = ChallengeType.INTRO, question = "to envy", orderIndex = 5) {
                option(id = 2100000101, text = "羨む", romaji = "うらやむ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_29.ogg")
            }
            challenge(id = 680000054, lessonId = 17003, type = ChallengeType.INTRO, question = "amount sold", orderIndex = 6) {
                option(id = 2100000102, text = "売り上げ", romaji = "うりあげ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_30.ogg")
            }
            challenge(id = 680000055, lessonId = 17003, type = ChallengeType.INTRO, question = "sold-out", orderIndex = 7) {
                option(id = 2100000103, text = "売り切れ", romaji = "うりきれ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_31.ogg")
            }
            challenge(id = 680000056, lessonId = 17003, type = ChallengeType.SELECT, question = "Which word means 'to take charge of'?", orderIndex = 8) {
                option(id = 2100000104, text = "受け持つ", romaji = "うけもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_24.ogg")
                option(id = 2100000105, text = "打ち消す", romaji = "うちけす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_25.ogg")
                option(id = 2100000106, text = "敬う", romaji = "うやまう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_26.ogg")
            }
            challenge(id = 680000057, lessonId = 17003, type = ChallengeType.SELECT, question = "Which word means 'to deny'?", orderIndex = 9) {
                option(id = 2100000107, text = "受け持つ", romaji = "うけもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_24.ogg")
                option(id = 2100000108, text = "打ち消す", romaji = "うちけす", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_25.ogg")
                option(id = 2100000109, text = "敬う", romaji = "うやまう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_26.ogg")
            }
            challenge(id = 680000058, lessonId = 17003, type = ChallengeType.SELECT, question = "Which word means 'to show respect'?", orderIndex = 10) {
                option(id = 2100000110, text = "受け持つ", romaji = "うけもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_24.ogg")
                option(id = 2100000111, text = "打ち消す", romaji = "うちけす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_25.ogg")
                option(id = 2100000112, text = "敬う", romaji = "うやまう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_26.ogg")
            }
            challenge(id = 680000059, lessonId = 17003, type = ChallengeType.SELECT, question = "Which word means 'to turn inside out'?", orderIndex = 11) {
                option(id = 2100000113, text = "受け持つ", romaji = "うけもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_24.ogg")
                option(id = 2100000114, text = "打ち消す", romaji = "うちけす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_25.ogg")
                option(id = 2100000115, text = "裏返す", romaji = "うらがえす", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_27.ogg")
            }
            challenge(id = 680000060, lessonId = 17003, type = ChallengeType.SELECT, question = "Which word means 'backdoor'?", orderIndex = 12) {
                option(id = 2100000116, text = "受け持つ", romaji = "うけもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_24.ogg")
                option(id = 2100000117, text = "打ち消す", romaji = "うちけす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_25.ogg")
                option(id = 2100000118, text = "裏口", romaji = "うらぐち", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_28.ogg")
            }
            challenge(id = 680000061, lessonId = 17003, type = ChallengeType.SELECT, question = "Which word means 'to envy'?", orderIndex = 13) {
                option(id = 2100000119, text = "受け持つ", romaji = "うけもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_24.ogg")
                option(id = 2100000120, text = "打ち消す", romaji = "うちけす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_25.ogg")
                option(id = 2100000121, text = "羨む", romaji = "うらやむ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_29.ogg")
            }
            challenge(id = 680000062, lessonId = 17003, type = ChallengeType.SELECT, question = "Which word means 'amount sold'?", orderIndex = 14) {
                option(id = 2100000122, text = "受け持つ", romaji = "うけもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_24.ogg")
                option(id = 2100000123, text = "売り上げ", romaji = "うりあげ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_30.ogg")
                option(id = 2100000124, text = "打ち消す", romaji = "うちけす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_25.ogg")
            }
            challenge(id = 680000063, lessonId = 17003, type = ChallengeType.SELECT, question = "Which word means 'sold-out'?", orderIndex = 15) {
                option(id = 2100000125, text = "受け持つ", romaji = "うけもつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_24.ogg")
                option(id = 2100000126, text = "売り切れ", romaji = "うりきれ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_31.ogg")
                option(id = 2100000127, text = "打ち消す", romaji = "うちけす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_25.ogg")
            }
            challenge(id = 680000064, lessonId = 17004, type = ChallengeType.INTRO, question = "to be sold out", orderIndex = 0) {
                option(id = 2100000128, text = "売り切れる", romaji = "うりきれる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_32.ogg")
            }
            challenge(id = 680000065, lessonId = 17004, type = ChallengeType.INTRO, question = "sales", orderIndex = 1) {
                option(id = 2100000129, text = "売れ行き", romaji = "うれゆき", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_33.ogg")
            }
            challenge(id = 680000066, lessonId = 17004, type = ChallengeType.INTRO, question = "loitering", orderIndex = 2) {
                option(id = 2100000130, text = "うろうろ", romaji = "うろうろ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_34.ogg")
            }
            challenge(id = 680000067, lessonId = 17004, type = ChallengeType.INTRO, question = "liquid", orderIndex = 3) {
                option(id = 2100000131, text = "液体", romaji = "えきたい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_35.ogg")
            }
            challenge(id = 680000068, lessonId = 17004, type = ChallengeType.INTRO, question = "horticulture", orderIndex = 4) {
                option(id = 2100000132, text = "園芸", romaji = "えんげい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_36.ogg")
            }
            challenge(id = 680000069, lessonId = 17004, type = ChallengeType.INTRO, question = "play", orderIndex = 5) {
                option(id = 2100000133, text = "演劇", romaji = "えんげき", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_37.ogg")
            }
            challenge(id = 680000070, lessonId = 17004, type = ChallengeType.INTRO, question = "circumference", orderIndex = 6) {
                option(id = 2100000134, text = "円周", romaji = "えんしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_38.ogg")
            }
            challenge(id = 680000071, lessonId = 17004, type = ChallengeType.INTRO, question = "extension", orderIndex = 7) {
                option(id = 2100000135, text = "延長", romaji = "えんちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_39.ogg")
            }
            challenge(id = 680000072, lessonId = 17004, type = ChallengeType.SELECT, question = "Which word means 'to be sold out'?", orderIndex = 8) {
                option(id = 2100000136, text = "うろうろ", romaji = "うろうろ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_34.ogg")
                option(id = 2100000137, text = "売り切れる", romaji = "うりきれる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_32.ogg")
                option(id = 2100000138, text = "売れ行き", romaji = "うれゆき", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_33.ogg")
            }
            challenge(id = 680000073, lessonId = 17004, type = ChallengeType.SELECT, question = "Which word means 'sales'?", orderIndex = 9) {
                option(id = 2100000139, text = "うろうろ", romaji = "うろうろ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_34.ogg")
                option(id = 2100000140, text = "売り切れる", romaji = "うりきれる", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_32.ogg")
                option(id = 2100000141, text = "売れ行き", romaji = "うれゆき", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_33.ogg")
            }
            challenge(id = 680000074, lessonId = 17004, type = ChallengeType.SELECT, question = "Which word means 'loitering'?", orderIndex = 10) {
                option(id = 2100000142, text = "うろうろ", romaji = "うろうろ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_34.ogg")
                option(id = 2100000143, text = "売り切れる", romaji = "うりきれる", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_32.ogg")
                option(id = 2100000144, text = "売れ行き", romaji = "うれゆき", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_33.ogg")
            }
            challenge(id = 680000075, lessonId = 17004, type = ChallengeType.SELECT, question = "Which word means 'liquid'?", orderIndex = 11) {
                option(id = 2100000145, text = "売り切れる", romaji = "うりきれる", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_32.ogg")
                option(id = 2100000146, text = "売れ行き", romaji = "うれゆき", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_33.ogg")
                option(id = 2100000147, text = "液体", romaji = "えきたい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_35.ogg")
            }
            challenge(id = 680000076, lessonId = 17004, type = ChallengeType.SELECT, question = "Which word means 'horticulture'?", orderIndex = 12) {
                option(id = 2100000148, text = "園芸", romaji = "えんげい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_36.ogg")
                option(id = 2100000149, text = "売り切れる", romaji = "うりきれる", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_32.ogg")
                option(id = 2100000150, text = "売れ行き", romaji = "うれゆき", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_33.ogg")
            }
            challenge(id = 680000077, lessonId = 17004, type = ChallengeType.SELECT, question = "Which word means 'play'?", orderIndex = 13) {
                option(id = 2100000151, text = "売り切れる", romaji = "うりきれる", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_32.ogg")
                option(id = 2100000152, text = "売れ行き", romaji = "うれゆき", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_33.ogg")
                option(id = 2100000153, text = "演劇", romaji = "えんげき", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_37.ogg")
            }
            challenge(id = 680000078, lessonId = 17004, type = ChallengeType.SELECT, question = "Which word means 'circumference'?", orderIndex = 14) {
                option(id = 2100000154, text = "円周", romaji = "えんしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_38.ogg")
                option(id = 2100000155, text = "売り切れる", romaji = "うりきれる", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_32.ogg")
                option(id = 2100000156, text = "売れ行き", romaji = "うれゆき", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_33.ogg")
            }
            challenge(id = 680000079, lessonId = 17004, type = ChallengeType.SELECT, question = "Which word means 'extension'?", orderIndex = 15) {
                option(id = 2100000157, text = "売り切れる", romaji = "うりきれる", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_32.ogg")
                option(id = 2100000158, text = "売れ行き", romaji = "うれゆき", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_33.ogg")
                option(id = 2100000159, text = "延長", romaji = "えんちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_39.ogg")
            }
            challenge(id = 680000080, lessonId = 17005, type = ChallengeType.INTRO, question = "chimney", orderIndex = 0) {
                option(id = 2100000160, text = "煙突", romaji = "えんとつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_40.ogg")
            }
            challenge(id = 680000081, lessonId = 17005, type = ChallengeType.INTRO, question = "to pass", orderIndex = 1) {
                option(id = 2100000161, text = "追い越す", romaji = "おいこす", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_41.ogg")
            }
            challenge(id = 680000082, lessonId = 17005, type = ChallengeType.INTRO, question = "princess", orderIndex = 2) {
                option(id = 2100000162, text = "王女", romaji = "おうじょ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_42.ogg")
            }
            challenge(id = 680000083, lessonId = 17005, type = ChallengeType.INTRO, question = "to respond", orderIndex = 3) {
                option(id = 2100000163, text = "応ずる", romaji = "おうずる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_43.ogg")
            }
            challenge(id = 680000084, lessonId = 17005, type = ChallengeType.INTRO, question = "reception", orderIndex = 4) {
                option(id = 2100000164, text = "応接", romaji = "おうせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_44.ogg")
            }
            challenge(id = 680000085, lessonId = 17005, type = ChallengeType.INTRO, question = "receiving", orderIndex = 5) {
                option(id = 2100000165, text = "応対", romaji = "おうたい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_45.ogg")
            }
            challenge(id = 680000086, lessonId = 17005, type = ChallengeType.INTRO, question = "round trip", orderIndex = 6) {
                option(id = 2100000166, text = "往復", romaji = "おうふく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_46.ogg")
            }
            challenge(id = 680000087, lessonId = 17005, type = ChallengeType.INTRO, question = "application", orderIndex = 7) {
                option(id = 2100000167, text = "応用", romaji = "おうよう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_47.ogg")
            }
            challenge(id = 680000088, lessonId = 17005, type = ChallengeType.SELECT, question = "Which word means 'chimney'?", orderIndex = 8) {
                option(id = 2100000168, text = "煙突", romaji = "えんとつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_40.ogg")
                option(id = 2100000169, text = "王女", romaji = "おうじょ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_42.ogg")
                option(id = 2100000170, text = "追い越す", romaji = "おいこす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_41.ogg")
            }
            challenge(id = 680000089, lessonId = 17005, type = ChallengeType.SELECT, question = "Which word means 'to pass'?", orderIndex = 9) {
                option(id = 2100000171, text = "煙突", romaji = "えんとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_40.ogg")
                option(id = 2100000172, text = "王女", romaji = "おうじょ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_42.ogg")
                option(id = 2100000173, text = "追い越す", romaji = "おいこす", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_41.ogg")
            }
            challenge(id = 680000090, lessonId = 17005, type = ChallengeType.SELECT, question = "Which word means 'princess'?", orderIndex = 10) {
                option(id = 2100000174, text = "煙突", romaji = "えんとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_40.ogg")
                option(id = 2100000175, text = "王女", romaji = "おうじょ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_42.ogg")
                option(id = 2100000176, text = "追い越す", romaji = "おいこす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_41.ogg")
            }
            challenge(id = 680000091, lessonId = 17005, type = ChallengeType.SELECT, question = "Which word means 'to respond'?", orderIndex = 11) {
                option(id = 2100000177, text = "応ずる", romaji = "おうずる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_43.ogg")
                option(id = 2100000178, text = "煙突", romaji = "えんとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_40.ogg")
                option(id = 2100000179, text = "追い越す", romaji = "おいこす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_41.ogg")
            }
            challenge(id = 680000092, lessonId = 17005, type = ChallengeType.SELECT, question = "Which word means 'reception'?", orderIndex = 12) {
                option(id = 2100000180, text = "応接", romaji = "おうせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_44.ogg")
                option(id = 2100000181, text = "煙突", romaji = "えんとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_40.ogg")
                option(id = 2100000182, text = "追い越す", romaji = "おいこす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_41.ogg")
            }
            challenge(id = 680000093, lessonId = 17005, type = ChallengeType.SELECT, question = "Which word means 'receiving'?", orderIndex = 13) {
                option(id = 2100000183, text = "応対", romaji = "おうたい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_45.ogg")
                option(id = 2100000184, text = "煙突", romaji = "えんとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_40.ogg")
                option(id = 2100000185, text = "追い越す", romaji = "おいこす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_41.ogg")
            }
            challenge(id = 680000094, lessonId = 17005, type = ChallengeType.SELECT, question = "Which word means 'round trip'?", orderIndex = 14) {
                option(id = 2100000186, text = "往復", romaji = "おうふく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_46.ogg")
                option(id = 2100000187, text = "煙突", romaji = "えんとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_40.ogg")
                option(id = 2100000188, text = "追い越す", romaji = "おいこす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_41.ogg")
            }
            challenge(id = 680000095, lessonId = 17005, type = ChallengeType.SELECT, question = "Which word means 'application'?", orderIndex = 15) {
                option(id = 2100000189, text = "応用", romaji = "おうよう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_47.ogg")
                option(id = 2100000190, text = "煙突", romaji = "えんとつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_40.ogg")
                option(id = 2100000191, text = "追い越す", romaji = "おいこす", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_41.ogg")
            }
            challenge(id = 680000096, lessonId = 17006, type = ChallengeType.INTRO, question = "main street", orderIndex = 0) {
                option(id = 2100000192, text = "大通り", romaji = "おおどおり", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_48.ogg")
            }
            challenge(id = 680000097, lessonId = 17006, type = ChallengeType.INTRO, question = "to worship", orderIndex = 1) {
                option(id = 2100000193, text = "拝む", romaji = "おがむ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_49.ogg")
            }
            challenge(id = 680000098, lessonId = 17006, type = ChallengeType.INTRO, question = "to compensate for", orderIndex = 2) {
                option(id = 2100000194, text = "補う", romaji = "おぎなう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_50.ogg")
            }
            challenge(id = 680000099, lessonId = 17006, type = ChallengeType.INTRO, question = "outdoors", orderIndex = 3) {
                option(id = 2100000195, text = "屋外", romaji = "おくがい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_51.ogg")
            }
            challenge(id = 680000100, lessonId = 17006, type = ChallengeType.INTRO, question = "to neglect", orderIndex = 4) {
                option(id = 2100000196, text = "怠る", romaji = "おこたる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_52.ogg")
            }
            challenge(id = 680000101, lessonId = 17006, type = ChallengeType.INTRO, question = "aunt", orderIndex = 5) {
                option(id = 2100000197, text = "伯母", romaji = "おば", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_53.ogg")
            }
            challenge(id = 680000102, lessonId = 17006, type = ChallengeType.INTRO, question = "with all one's strength", orderIndex = 6) {
                option(id = 2100000198, text = "思い切り", romaji = "おもいきり", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_54.ogg")
            }
            challenge(id = 680000103, lessonId = 17006, type = ChallengeType.INTRO, question = "to be under impression that", orderIndex = 7) {
                option(id = 2100000199, text = "思い込む", romaji = "おもいこむ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_55.ogg")
            }
            challenge(id = 680000104, lessonId = 17006, type = ChallengeType.SELECT, question = "Which word means 'main street'?", orderIndex = 8) {
                option(id = 2100000200, text = "大通り", romaji = "おおどおり", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_48.ogg")
                option(id = 2100000201, text = "拝む", romaji = "おがむ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_49.ogg")
                option(id = 2100000202, text = "補う", romaji = "おぎなう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_50.ogg")
            }
            challenge(id = 680000105, lessonId = 17006, type = ChallengeType.SELECT, question = "Which word means 'to worship'?", orderIndex = 9) {
                option(id = 2100000203, text = "大通り", romaji = "おおどおり", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_48.ogg")
                option(id = 2100000204, text = "拝む", romaji = "おがむ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_49.ogg")
                option(id = 2100000205, text = "補う", romaji = "おぎなう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_50.ogg")
            }
            challenge(id = 680000106, lessonId = 17006, type = ChallengeType.SELECT, question = "Which word means 'to compensate for'?", orderIndex = 10) {
                option(id = 2100000206, text = "大通り", romaji = "おおどおり", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_48.ogg")
                option(id = 2100000207, text = "拝む", romaji = "おがむ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_49.ogg")
                option(id = 2100000208, text = "補う", romaji = "おぎなう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_50.ogg")
            }
            challenge(id = 680000107, lessonId = 17006, type = ChallengeType.SELECT, question = "Which word means 'outdoors'?", orderIndex = 11) {
                option(id = 2100000209, text = "大通り", romaji = "おおどおり", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_48.ogg")
                option(id = 2100000210, text = "屋外", romaji = "おくがい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_51.ogg")
                option(id = 2100000211, text = "拝む", romaji = "おがむ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_49.ogg")
            }
            challenge(id = 680000108, lessonId = 17006, type = ChallengeType.SELECT, question = "Which word means 'to neglect'?", orderIndex = 12) {
                option(id = 2100000212, text = "大通り", romaji = "おおどおり", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_48.ogg")
                option(id = 2100000213, text = "怠る", romaji = "おこたる", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_52.ogg")
                option(id = 2100000214, text = "拝む", romaji = "おがむ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_49.ogg")
            }
            challenge(id = 680000109, lessonId = 17006, type = ChallengeType.SELECT, question = "Which word means 'aunt'?", orderIndex = 13) {
                option(id = 2100000215, text = "伯母", romaji = "おば", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_53.ogg")
                option(id = 2100000216, text = "大通り", romaji = "おおどおり", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_48.ogg")
                option(id = 2100000217, text = "拝む", romaji = "おがむ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_49.ogg")
            }
            challenge(id = 680000110, lessonId = 17006, type = ChallengeType.SELECT, question = "Which word means 'with all one's strength'?", orderIndex = 14) {
                option(id = 2100000218, text = "大通り", romaji = "おおどおり", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_48.ogg")
                option(id = 2100000219, text = "思い切り", romaji = "おもいきり", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_54.ogg")
                option(id = 2100000220, text = "拝む", romaji = "おがむ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_49.ogg")
            }
            challenge(id = 680000111, lessonId = 17006, type = ChallengeType.SELECT, question = "Which word means 'to be under impression that'?", orderIndex = 15) {
                option(id = 2100000221, text = "大通り", romaji = "おおどおり", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_48.ogg")
                option(id = 2100000222, text = "思い込む", romaji = "おもいこむ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_55.ogg")
                option(id = 2100000223, text = "拝む", romaji = "おがむ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_49.ogg")
            }
            challenge(id = 680000112, lessonId = 17007, type = ChallengeType.INTRO, question = "heavy", orderIndex = 0) {
                option(id = 2100000224, text = "重たい", romaji = "おもたい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_56.ogg")
            }
            challenge(id = 680000113, lessonId = 17007, type = ChallengeType.INTRO, question = "thumb", orderIndex = 1) {
                option(id = 2100000225, text = "親指", romaji = "おやゆび", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_57.ogg")
            }
            challenge(id = 680000114, lessonId = 17007, type = ChallengeType.INTRO, question = "greenhouse", orderIndex = 2) {
                option(id = 2100000226, text = "温室", romaji = "おんしつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_58.ogg")
            }
            challenge(id = 680000115, lessonId = 17007, type = ChallengeType.INTRO, question = "temperate zone", orderIndex = 3) {
                option(id = 2100000227, text = "温帯", romaji = "おんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_59.ogg")
            }
            challenge(id = 680000116, lessonId = 17007, type = ChallengeType.INTRO, question = "opening of a meeting", orderIndex = 4) {
                option(id = 2100000228, text = "開会", romaji = "かいかい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_60.ogg")
            }
            challenge(id = 680000117, lessonId = 17007, type = ChallengeType.INTRO, question = "breakup", orderIndex = 5) {
                option(id = 2100000229, text = "解散", romaji = "かいさん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_61.ogg")
            }
            challenge(id = 680000118, lessonId = 17007, type = ChallengeType.INTRO, question = "number of times", orderIndex = 6) {
                option(id = 2100000230, text = "回数", romaji = "かいすう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_62.ogg")
            }
            challenge(id = 680000119, lessonId = 17007, type = ChallengeType.INTRO, question = "revision", orderIndex = 7) {
                option(id = 2100000231, text = "改正", romaji = "かいせい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_63.ogg")
            }
            challenge(id = 680000120, lessonId = 17007, type = ChallengeType.SELECT, question = "Which word means 'heavy'?", orderIndex = 8) {
                option(id = 2100000232, text = "温室", romaji = "おんしつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_58.ogg")
                option(id = 2100000233, text = "親指", romaji = "おやゆび", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_57.ogg")
                option(id = 2100000234, text = "重たい", romaji = "おもたい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_56.ogg")
            }
            challenge(id = 680000121, lessonId = 17007, type = ChallengeType.SELECT, question = "Which word means 'thumb'?", orderIndex = 9) {
                option(id = 2100000235, text = "温室", romaji = "おんしつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_58.ogg")
                option(id = 2100000236, text = "親指", romaji = "おやゆび", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_57.ogg")
                option(id = 2100000237, text = "重たい", romaji = "おもたい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_56.ogg")
            }
            challenge(id = 680000122, lessonId = 17007, type = ChallengeType.SELECT, question = "Which word means 'greenhouse'?", orderIndex = 10) {
                option(id = 2100000238, text = "温室", romaji = "おんしつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_58.ogg")
                option(id = 2100000239, text = "親指", romaji = "おやゆび", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_57.ogg")
                option(id = 2100000240, text = "重たい", romaji = "おもたい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_56.ogg")
            }
            challenge(id = 680000123, lessonId = 17007, type = ChallengeType.SELECT, question = "Which word means 'temperate zone'?", orderIndex = 11) {
                option(id = 2100000241, text = "温帯", romaji = "おんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_59.ogg")
                option(id = 2100000242, text = "親指", romaji = "おやゆび", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_57.ogg")
                option(id = 2100000243, text = "重たい", romaji = "おもたい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_56.ogg")
            }
            challenge(id = 680000124, lessonId = 17007, type = ChallengeType.SELECT, question = "Which word means 'opening of a meeting'?", orderIndex = 12) {
                option(id = 2100000244, text = "親指", romaji = "おやゆび", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_57.ogg")
                option(id = 2100000245, text = "重たい", romaji = "おもたい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_56.ogg")
                option(id = 2100000246, text = "開会", romaji = "かいかい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_60.ogg")
            }
            challenge(id = 680000125, lessonId = 17007, type = ChallengeType.SELECT, question = "Which word means 'breakup'?", orderIndex = 13) {
                option(id = 2100000247, text = "親指", romaji = "おやゆび", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_57.ogg")
                option(id = 2100000248, text = "解散", romaji = "かいさん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_61.ogg")
                option(id = 2100000249, text = "重たい", romaji = "おもたい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_56.ogg")
            }
            challenge(id = 680000126, lessonId = 17007, type = ChallengeType.SELECT, question = "Which word means 'number of times'?", orderIndex = 14) {
                option(id = 2100000250, text = "回数", romaji = "かいすう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_62.ogg")
                option(id = 2100000251, text = "親指", romaji = "おやゆび", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_57.ogg")
                option(id = 2100000252, text = "重たい", romaji = "おもたい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_56.ogg")
            }
            challenge(id = 680000127, lessonId = 17007, type = ChallengeType.SELECT, question = "Which word means 'revision'?", orderIndex = 15) {
                option(id = 2100000253, text = "改正", romaji = "かいせい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_63.ogg")
                option(id = 2100000254, text = "親指", romaji = "おやゆび", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_57.ogg")
                option(id = 2100000255, text = "重たい", romaji = "おもたい", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_56.ogg")
            }
            challenge(id = 680000128, lessonId = 17008, type = ChallengeType.INTRO, question = "explanation", orderIndex = 0) {
                option(id = 2100000256, text = "解説", romaji = "かいせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_64.ogg")
            }
            challenge(id = 680000129, lessonId = 17008, type = ChallengeType.INTRO, question = "remodeling", orderIndex = 1) {
                option(id = 2100000257, text = "改造", romaji = "かいぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_65.ogg")
            }
            challenge(id = 680000130, lessonId = 17008, type = ChallengeType.INTRO, question = "opening", orderIndex = 2) {
                option(id = 2100000258, text = "開通", romaji = "かいつう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_66.ogg")
            }
            challenge(id = 680000131, lessonId = 17008, type = ChallengeType.INTRO, question = "rotation", orderIndex = 3) {
                option(id = 2100000259, text = "回転", romaji = "かいてん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_67.ogg")
            }
            challenge(id = 680000132, lessonId = 17008, type = ChallengeType.INTRO, question = "answer", orderIndex = 4) {
                option(id = 2100000260, text = "解答", romaji = "かいとう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_68.ogg")
            }
            challenge(id = 680000133, lessonId = 17008, type = ChallengeType.INTRO, question = "the outside", orderIndex = 5) {
                option(id = 2100000261, text = "外部", romaji = "がいぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_69.ogg")
            }
            challenge(id = 680000134, lessonId = 17008, type = ChallengeType.INTRO, question = "release", orderIndex = 6) {
                option(id = 2100000262, text = "解放", romaji = "かいほう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_70.ogg")
            }
            challenge(id = 680000135, lessonId = 17008, type = ChallengeType.INTRO, question = "ocean", orderIndex = 7) {
                option(id = 2100000263, text = "海洋", romaji = "かいよう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_71.ogg")
            }
            challenge(id = 680000136, lessonId = 17008, type = ChallengeType.SELECT, question = "Which word means 'explanation'?", orderIndex = 8) {
                option(id = 2100000264, text = "改造", romaji = "かいぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_65.ogg")
                option(id = 2100000265, text = "解説", romaji = "かいせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_64.ogg")
                option(id = 2100000266, text = "開通", romaji = "かいつう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_66.ogg")
            }
            challenge(id = 680000137, lessonId = 17008, type = ChallengeType.SELECT, question = "Which word means 'remodeling'?", orderIndex = 9) {
                option(id = 2100000267, text = "改造", romaji = "かいぞう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_65.ogg")
                option(id = 2100000268, text = "解説", romaji = "かいせつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_64.ogg")
                option(id = 2100000269, text = "開通", romaji = "かいつう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_66.ogg")
            }
            challenge(id = 680000138, lessonId = 17008, type = ChallengeType.SELECT, question = "Which word means 'opening'?", orderIndex = 10) {
                option(id = 2100000270, text = "改造", romaji = "かいぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_65.ogg")
                option(id = 2100000271, text = "解説", romaji = "かいせつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_64.ogg")
                option(id = 2100000272, text = "開通", romaji = "かいつう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_66.ogg")
            }
            challenge(id = 680000139, lessonId = 17008, type = ChallengeType.SELECT, question = "Which word means 'rotation'?", orderIndex = 11) {
                option(id = 2100000273, text = "回転", romaji = "かいてん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_67.ogg")
                option(id = 2100000274, text = "改造", romaji = "かいぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_65.ogg")
                option(id = 2100000275, text = "解説", romaji = "かいせつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_64.ogg")
            }
            challenge(id = 680000140, lessonId = 17008, type = ChallengeType.SELECT, question = "Which word means 'answer'?", orderIndex = 12) {
                option(id = 2100000276, text = "改造", romaji = "かいぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_65.ogg")
                option(id = 2100000277, text = "解答", romaji = "かいとう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_68.ogg")
                option(id = 2100000278, text = "解説", romaji = "かいせつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_64.ogg")
            }
            challenge(id = 680000141, lessonId = 17008, type = ChallengeType.SELECT, question = "Which word means 'the outside'?", orderIndex = 13) {
                option(id = 2100000279, text = "外部", romaji = "がいぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_69.ogg")
                option(id = 2100000280, text = "改造", romaji = "かいぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_65.ogg")
                option(id = 2100000281, text = "解説", romaji = "かいせつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_64.ogg")
            }
            challenge(id = 680000142, lessonId = 17008, type = ChallengeType.SELECT, question = "Which word means 'release'?", orderIndex = 14) {
                option(id = 2100000282, text = "改造", romaji = "かいぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_65.ogg")
                option(id = 2100000283, text = "解放", romaji = "かいほう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_70.ogg")
                option(id = 2100000284, text = "解説", romaji = "かいせつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_64.ogg")
            }
            challenge(id = 680000143, lessonId = 17008, type = ChallengeType.SELECT, question = "Which word means 'ocean'?", orderIndex = 15) {
                option(id = 2100000285, text = "改造", romaji = "かいぞう", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_65.ogg")
                option(id = 2100000286, text = "海洋", romaji = "かいよう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_71.ogg")
                option(id = 2100000287, text = "解説", romaji = "かいせつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_64.ogg")
            }
            challenge(id = 680000144, lessonId = 17009, type = ChallengeType.INTRO, question = "house", orderIndex = 0) {
                option(id = 2100000288, text = "家屋", romaji = "かおく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_72.ogg")
            }
            challenge(id = 680000145, lessonId = 17009, type = ChallengeType.INTRO, question = "registered mail", orderIndex = 1) {
                option(id = 2100000289, text = "書留", romaji = "かきとめ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_73.ogg")
            }
            challenge(id = 680000146, lessonId = 17009, type = ChallengeType.INTRO, question = "science", orderIndex = 2) {
                option(id = 2100000290, text = "学術", romaji = "がくじゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_74.ogg")
            }
            challenge(id = 680000147, lessonId = 17009, type = ChallengeType.INTRO, question = "expansion", orderIndex = 3) {
                option(id = 2100000291, text = "拡張", romaji = "かくちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_75.ogg")
            }
            challenge(id = 680000148, lessonId = 17009, type = ChallengeType.INTRO, question = "angle", orderIndex = 4) {
                option(id = 2100000292, text = "角度", romaji = "かくど", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_76.ogg")
            }
            challenge(id = 680000149, lessonId = 17009, type = ChallengeType.INTRO, question = "year in school", orderIndex = 5) {
                option(id = 2100000293, text = "学年", romaji = "がくねん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_77.ogg")
            }
            challenge(id = 680000150, lessonId = 17009, type = ChallengeType.INTRO, question = "department of a university undergraduate", orderIndex = 6) {
                option(id = 2100000294, text = "学部", romaji = "がくぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_78.ogg")
            }
            challenge(id = 680000151, lessonId = 17009, type = ChallengeType.INTRO, question = "exceptional", orderIndex = 7) {
                option(id = 2100000295, text = "格別", romaji = "かくべつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_79.ogg")
            }
            challenge(id = 680000152, lessonId = 17009, type = ChallengeType.SELECT, question = "Which word means 'house'?", orderIndex = 8) {
                option(id = 2100000296, text = "学術", romaji = "がくじゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_74.ogg")
                option(id = 2100000297, text = "家屋", romaji = "かおく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_72.ogg")
                option(id = 2100000298, text = "書留", romaji = "かきとめ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_73.ogg")
            }
            challenge(id = 680000153, lessonId = 17009, type = ChallengeType.SELECT, question = "Which word means 'registered mail'?", orderIndex = 9) {
                option(id = 2100000299, text = "学術", romaji = "がくじゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_74.ogg")
                option(id = 2100000300, text = "家屋", romaji = "かおく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_72.ogg")
                option(id = 2100000301, text = "書留", romaji = "かきとめ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_73.ogg")
            }
            challenge(id = 680000154, lessonId = 17009, type = ChallengeType.SELECT, question = "Which word means 'science'?", orderIndex = 10) {
                option(id = 2100000302, text = "学術", romaji = "がくじゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_74.ogg")
                option(id = 2100000303, text = "家屋", romaji = "かおく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_72.ogg")
                option(id = 2100000304, text = "書留", romaji = "かきとめ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_73.ogg")
            }
            challenge(id = 680000155, lessonId = 17009, type = ChallengeType.SELECT, question = "Which word means 'expansion'?", orderIndex = 11) {
                option(id = 2100000305, text = "家屋", romaji = "かおく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_72.ogg")
                option(id = 2100000306, text = "拡張", romaji = "かくちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_75.ogg")
                option(id = 2100000307, text = "書留", romaji = "かきとめ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_73.ogg")
            }
            challenge(id = 680000156, lessonId = 17009, type = ChallengeType.SELECT, question = "Which word means 'angle'?", orderIndex = 12) {
                option(id = 2100000308, text = "家屋", romaji = "かおく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_72.ogg")
                option(id = 2100000309, text = "書留", romaji = "かきとめ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_73.ogg")
                option(id = 2100000310, text = "角度", romaji = "かくど", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_76.ogg")
            }
            challenge(id = 680000157, lessonId = 17009, type = ChallengeType.SELECT, question = "Which word means 'year in school'?", orderIndex = 13) {
                option(id = 2100000311, text = "学年", romaji = "がくねん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_77.ogg")
                option(id = 2100000312, text = "家屋", romaji = "かおく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_72.ogg")
                option(id = 2100000313, text = "書留", romaji = "かきとめ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_73.ogg")
            }
            challenge(id = 680000158, lessonId = 17009, type = ChallengeType.SELECT, question = "Which word means 'department of a university undergraduate'?", orderIndex = 14) {
                option(id = 2100000314, text = "学部", romaji = "がくぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_78.ogg")
                option(id = 2100000315, text = "家屋", romaji = "かおく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_72.ogg")
                option(id = 2100000316, text = "書留", romaji = "かきとめ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_73.ogg")
            }
            challenge(id = 680000159, lessonId = 17009, type = ChallengeType.SELECT, question = "Which word means 'exceptional'?", orderIndex = 15) {
                option(id = 2100000317, text = "家屋", romaji = "かおく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_72.ogg")
                option(id = 2100000318, text = "書留", romaji = "かきとめ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_73.ogg")
                option(id = 2100000319, text = "格別", romaji = "かくべつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_79.ogg")
            }
            challenge(id = 680000160, lessonId = 17010, type = ChallengeType.INTRO, question = "probability", orderIndex = 0) {
                option(id = 2100000320, text = "確率", romaji = "かくりつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_80.ogg")
            }
            challenge(id = 680000161, lessonId = 17010, type = ChallengeType.INTRO, question = "scholarship", orderIndex = 1) {
                option(id = 2100000321, text = "学力", romaji = "がくりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_81.ogg")
            }
            challenge(id = 680000162, lessonId = 17010, type = ChallengeType.INTRO, question = "multiplication", orderIndex = 2) {
                option(id = 2100000322, text = "掛け算", romaji = "かけざん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_82.ogg")
            }
            challenge(id = 680000163, lessonId = 17010, type = ChallengeType.INTRO, question = "approval", orderIndex = 3) {
                option(id = 2100000323, text = "可決", romaji = "かけつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_83.ogg")
            }
            challenge(id = 680000164, lessonId = 17010, type = ChallengeType.INTRO, question = "crater", orderIndex = 4) {
                option(id = 2100000324, text = "火口", romaji = "かこう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_84.ogg")
            }
            challenge(id = 680000165, lessonId = 17010, type = ChallengeType.INTRO, question = "error", orderIndex = 5) {
                option(id = 2100000325, text = "過失", romaji = "かしつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_85.ogg")
            }
            challenge(id = 680000166, lessonId = 17010, type = ChallengeType.INTRO, question = "place", orderIndex = 6) {
                option(id = 2100000326, text = "箇所", romaji = "かしょ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_86.ogg")
            }
            challenge(id = 680000167, lessonId = 17010, type = ChallengeType.INTRO, question = "underline", orderIndex = 7) {
                option(id = 2100000327, text = "下線", romaji = "かせん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_87.ogg")
            }
            challenge(id = 680000168, lessonId = 17010, type = ChallengeType.SELECT, question = "Which word means 'probability'?", orderIndex = 8) {
                option(id = 2100000328, text = "学力", romaji = "がくりょく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_81.ogg")
                option(id = 2100000329, text = "掛け算", romaji = "かけざん", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_82.ogg")
                option(id = 2100000330, text = "確率", romaji = "かくりつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_80.ogg")
            }
            challenge(id = 680000169, lessonId = 17010, type = ChallengeType.SELECT, question = "Which word means 'scholarship'?", orderIndex = 9) {
                option(id = 2100000331, text = "学力", romaji = "がくりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_81.ogg")
                option(id = 2100000332, text = "掛け算", romaji = "かけざん", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_82.ogg")
                option(id = 2100000333, text = "確率", romaji = "かくりつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_80.ogg")
            }
            challenge(id = 680000170, lessonId = 17010, type = ChallengeType.SELECT, question = "Which word means 'multiplication'?", orderIndex = 10) {
                option(id = 2100000334, text = "学力", romaji = "がくりょく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_81.ogg")
                option(id = 2100000335, text = "掛け算", romaji = "かけざん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_82.ogg")
                option(id = 2100000336, text = "確率", romaji = "かくりつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_80.ogg")
            }
            challenge(id = 680000171, lessonId = 17010, type = ChallengeType.SELECT, question = "Which word means 'approval'?", orderIndex = 11) {
                option(id = 2100000337, text = "可決", romaji = "かけつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_83.ogg")
                option(id = 2100000338, text = "学力", romaji = "がくりょく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_81.ogg")
                option(id = 2100000339, text = "確率", romaji = "かくりつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_80.ogg")
            }
            challenge(id = 680000172, lessonId = 17010, type = ChallengeType.SELECT, question = "Which word means 'crater'?", orderIndex = 12) {
                option(id = 2100000340, text = "学力", romaji = "がくりょく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_81.ogg")
                option(id = 2100000341, text = "火口", romaji = "かこう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_84.ogg")
                option(id = 2100000342, text = "確率", romaji = "かくりつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_80.ogg")
            }
            challenge(id = 680000173, lessonId = 17010, type = ChallengeType.SELECT, question = "Which word means 'error'?", orderIndex = 13) {
                option(id = 2100000343, text = "学力", romaji = "がくりょく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_81.ogg")
                option(id = 2100000344, text = "確率", romaji = "かくりつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_80.ogg")
                option(id = 2100000345, text = "過失", romaji = "かしつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_85.ogg")
            }
            challenge(id = 680000174, lessonId = 17010, type = ChallengeType.SELECT, question = "Which word means 'place'?", orderIndex = 14) {
                option(id = 2100000346, text = "学力", romaji = "がくりょく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_81.ogg")
                option(id = 2100000347, text = "確率", romaji = "かくりつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_80.ogg")
                option(id = 2100000348, text = "箇所", romaji = "かしょ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_86.ogg")
            }
            challenge(id = 680000175, lessonId = 17010, type = ChallengeType.SELECT, question = "Which word means 'underline'?", orderIndex = 15) {
                option(id = 2100000349, text = "下線", romaji = "かせん", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_87.ogg")
                option(id = 2100000350, text = "学力", romaji = "がくりょく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_81.ogg")
                option(id = 2100000351, text = "確率", romaji = "かくりつ", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_80.ogg")
            }
            challenge(id = 680000176, lessonId = 17011, type = ChallengeType.INTRO, question = "acceleration", orderIndex = 0) {
                option(id = 2100000352, text = "加速", romaji = "かそく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
            }
            challenge(id = 680000177, lessonId = 17011, type = ChallengeType.INTRO, question = "one-way", orderIndex = 1) {
                option(id = 2100000353, text = "片道", romaji = "かたみち", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000178, lessonId = 17011, type = ChallengeType.INTRO, question = "to incline toward", orderIndex = 2) {
                option(id = 2100000354, text = "傾く", romaji = "かたむく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_90.ogg")
            }
            challenge(id = 680000179, lessonId = 17011, type = ChallengeType.INTRO, question = "academic conference", orderIndex = 3) {
                option(id = 2100000355, text = "学会", romaji = "がっかい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_91.ogg")
            }
            challenge(id = 680000180, lessonId = 17011, type = ChallengeType.INTRO, question = "to shoulder", orderIndex = 4) {
                option(id = 2100000356, text = "担ぐ", romaji = "かつぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_92.ogg")
            }
            challenge(id = 680000181, lessonId = 17011, type = ChallengeType.INTRO, question = "printing type", orderIndex = 5) {
                option(id = 2100000357, text = "活字", romaji = "かつじ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_93.ogg")
            }
            challenge(id = 680000182, lessonId = 17011, type = ChallengeType.INTRO, question = "vitality", orderIndex = 6) {
                option(id = 2100000358, text = "活力", romaji = "かつりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_94.ogg")
            }
            challenge(id = 680000183, lessonId = 17011, type = ChallengeType.INTRO, question = "kana", orderIndex = 7) {
                option(id = 2100000359, text = "仮名", romaji = "かな", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_95.ogg")
            }
            challenge(id = 680000184, lessonId = 17011, type = ChallengeType.INTRO, question = "heating", orderIndex = 8) {
                option(id = 2100000360, text = "加熱", romaji = "かねつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_96.ogg")
            }
            challenge(id = 680000185, lessonId = 17011, type = ChallengeType.INTRO, question = "cargo", orderIndex = 9) {
                option(id = 2100000361, text = "貨物", romaji = "かもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_97.ogg")
            }
            challenge(id = 680000186, lessonId = 17011, type = ChallengeType.INTRO, question = "to ridicule", orderIndex = 10) {
                option(id = 2100000362, text = "からかう", romaji = "からかう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_98.ogg")
            }
            challenge(id = 680000187, lessonId = 17011, type = ChallengeType.INTRO, question = "empty", orderIndex = 11) {
                option(id = 2100000363, text = "空っぽ", romaji = "からっぽ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_99.ogg")
            }
            challenge(id = 680000188, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'acceleration'?", orderIndex = 12) {
                option(id = 2100000364, text = "傾く", romaji = "かたむく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_90.ogg")
                option(id = 2100000365, text = "加速", romaji = "かそく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000366, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000189, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'one-way'?", orderIndex = 13) {
                option(id = 2100000367, text = "傾く", romaji = "かたむく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_90.ogg")
                option(id = 2100000368, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000369, text = "片道", romaji = "かたみち", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000190, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'to incline toward'?", orderIndex = 14) {
                option(id = 2100000370, text = "傾く", romaji = "かたむく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_90.ogg")
                option(id = 2100000371, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000372, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000191, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'academic conference'?", orderIndex = 15) {
                option(id = 2100000373, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000374, text = "学会", romaji = "がっかい", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_91.ogg")
                option(id = 2100000375, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000192, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'to shoulder'?", orderIndex = 16) {
                option(id = 2100000376, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000377, text = "担ぐ", romaji = "かつぐ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_92.ogg")
                option(id = 2100000378, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000193, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'printing type'?", orderIndex = 17) {
                option(id = 2100000379, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000380, text = "活字", romaji = "かつじ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_93.ogg")
                option(id = 2100000381, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000194, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'vitality'?", orderIndex = 18) {
                option(id = 2100000382, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000383, text = "活力", romaji = "かつりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_94.ogg")
                option(id = 2100000384, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000195, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'kana'?", orderIndex = 19) {
                option(id = 2100000385, text = "仮名", romaji = "かな", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_95.ogg")
                option(id = 2100000386, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000387, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000196, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'heating'?", orderIndex = 20) {
                option(id = 2100000388, text = "加熱", romaji = "かねつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_96.ogg")
                option(id = 2100000389, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000390, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000197, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'cargo'?", orderIndex = 21) {
                option(id = 2100000391, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000392, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
                option(id = 2100000393, text = "貨物", romaji = "かもつ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_97.ogg")
            }
            challenge(id = 680000198, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'to ridicule'?", orderIndex = 22) {
                option(id = 2100000394, text = "からかう", romaji = "からかう", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_98.ogg")
                option(id = 2100000395, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000396, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
            }
            challenge(id = 680000199, lessonId = 17011, type = ChallengeType.SELECT, question = "Which word means 'empty'?", orderIndex = 23) {
                option(id = 2100000397, text = "加速", romaji = "かそく", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_88.ogg")
                option(id = 2100000398, text = "片道", romaji = "かたみち", correct = false, audioSrc = "asset:///audio/ja/ja_n2_vocab_89.ogg")
                option(id = 2100000399, text = "空っぽ", romaji = "からっぽ", correct = true, audioSrc = "asset:///audio/ja/ja_n2_vocab_99.ogg")
            }
            challenge(id = 680000200, lessonId = 17012, type = ChallengeType.STORY, question = "What problems grow when car use increases?", orderIndex = 0, passageId = 34000001) {
                option(id = 2100000400, text = "Traffic jams, air pollution and noise", correct = true)
                option(id = 2100000401, text = "Lower fares and quieter suburban bus stops", correct = false)
                option(id = 2100000402, text = "Fewer pedestrians, cyclists, and local trains", correct = false)
            }
            challenge(id = 680000201, lessonId = 17012, type = ChallengeType.STORY, question = "Why must new train lines be planned carefully?", orderIndex = 1, passageId = 34000001) {
                option(id = 2100000403, text = "They cost a lot of money and time", correct = true)
                option(id = 2100000404, text = "They make buses disappear", correct = false)
                option(id = 2100000405, text = "They need no public discussion", correct = false)
            }
            challenge(id = 680000202, lessonId = 17012, type = ChallengeType.STORY, question = "What perspective does the passage say is essential?", orderIndex = 2, passageId = 34000001) {
                option(id = 2100000406, text = "Whether older people and families with children can use it easily", correct = true)
                option(id = 2100000407, text = "Whether commuters can replace their older private cars every few years", correct = false)
                option(id = 2100000408, text = "Whether commercial streets stay completely empty late at night", correct = false)
            }
            challenge(id = 680000203, lessonId = 17012, type = ChallengeType.STORY, question = "What is important when working with people from other cultures?", orderIndex = 3, passageId = 34000002) {
                option(id = 2100000409, text = "Trying to understand the other person's habits and views", correct = true)
                option(id = 2100000410, text = "Judging every coworker solely by your own background and habits", correct = false)
                option(id = 2100000411, text = "Avoiding direct questions", correct = false)
            }
            challenge(id = 680000204, lessonId = 17012, type = ChallengeType.STORY, question = "How can teams reduce differences in understanding?", orderIndex = 4, passageId = 34000002) {
                option(id = 2100000412, text = "Confirming decisions in writing", correct = true)
                option(id = 2100000413, text = "Relying only on speech", correct = false)
                option(id = 2100000414, text = "Blaming mistakes on foreigners", correct = false)
            }
            challenge(id = 680000205, lessonId = 17012, type = ChallengeType.STORY, question = "What happens in a workplace that discusses how to communicate better?", orderIndex = 5, passageId = 34000002) {
                option(id = 2100000415, text = "The whole team becomes stronger", correct = true)
                option(id = 2100000416, text = "International staff eventually leave the company", correct = false)
                option(id = 2100000417, text = "Every small mistake is strictly punished in public", correct = false)
            }
            challenge(id = 680001000, lessonId = 17012, type = ChallengeType.SELECT, question = "Choose the honorific (尊敬語) verb: 'The director looked at the report.'", orderIndex = 6, heldOut = true, grammaticalFocus = "ja.keigo_honorific", ruleText = "Honorific substitute for 見る is ご覧になりました. 見ました is neutral polite, and 拝見しました is humble (謙譲語).") {
                option(id = 2100001000, text = "ご覧になりました", correct = true)
                option(id = 2100001001, text = "見ました", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 2100001002, text = "拝見しました", correct = false, errorTag = "WRONG_REGISTER")
            }
            challenge(id = 680001001, lessonId = 17012, type = ChallengeType.SELECT, question = "Choose the humble (謙譲語) expression: 'I will visit your office tomorrow.'", orderIndex = 7, heldOut = true, grammaticalFocus = "ja.keigo_humble", ruleText = "Humble substitute for 行く/訪問する is 伺います. いらっしゃいます is honorific, and 行きました is neutral past.") {
                option(id = 2100001004, text = "伺います", correct = true)
                option(id = 2100001005, text = "いらっしゃいます", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 2100001006, text = "行きました", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 680001002, lessonId = 17012, type = ChallengeType.SELECT, question = "Choose the polite obligation: 'We must confirm the contract in writing.'", orderIndex = 8, heldOut = true, grammaticalFocus = "ja.necessity", ruleText = "Formal obligation uses 〜なければなりません: 確認しなければなりません. 確認してもいいです gives permission, and 確認しました is past.") {
                option(id = 2100001008, text = "確認しなければなりません", correct = true)
                option(id = 2100001009, text = "確認してもいいです", correct = false, errorTag = "WRONG_FORM")
                option(id = 2100001010, text = "確認しました", correct = false, errorTag = "WRONG_TENSE")
            }
            challenge(id = 680001003, lessonId = 17012, type = ChallengeType.SELECT, question = "Choose the polite volitional proposal: 'Let's discuss it calmly.'", orderIndex = 9, heldOut = true, grammaticalFocus = "ja.volition_polite", ruleText = "Formal proposal uses 〜ましょう: 話し合いましょう. 話し合おう is plain casual, and 話し合いました is past.") {
                option(id = 2100001012, text = "話し合いましょう", correct = true)
                option(id = 2100001013, text = "話し合おう", correct = false, errorTag = "WRONG_REGISTER")
                option(id = 2100001014, text = "話し合いました", correct = false, errorTag = "WRONG_TENSE")
            }
            passage(id = 34000001, title = "都市の交通と暮らし", body = "都市の交通をどのように改善するかは、住民の暮らしに直接関わる重要な課題です。自動車の利用が増えると移動は便利になりますが、渋滞や大気の汚れ、騒音といった問題も深刻になります。そこで多くの都市では、電車やバスなどの公共交通を充実させるとともに、歩行者や自転車が安全に移動できる道を整備しています。さらに、駅の近くに住宅や店を集め、車を使わなくても生活できる街づくりを進めている例もあります。一方で、新しい路線を作るには多額の費用と時間がかかるため、住民の意見を丁寧に聞きながら計画を進める必要があります。便利さだけでなく、高齢者や子育て中の家族にとって使いやすいかどうかという視点も欠かせません。交通の仕組みを考えることは、未来の都市の姿を選ぶことにつながっているのです。", orderIndex = 0, lessonId = 17012, audioSrc = "asset:///audio/ja/ja_n2_passage_34000001.ogg")
            passage(id = 34000002, title = "異文化コミュニケーション", body = "異なる文化を持つ人々が一緒に働く場面では、言葉の意味だけでなく、相手の習慣や考え方を理解しようとする姿勢が大切です。たとえば、会議で意見をはっきり述べることを重視する文化もあれば、相手に遠慮して間接的に伝えることを好む文化もあります。自分の常識だけで相手を判断すると、誤解が生まれやすくなります。コミュニケーションを円滑にするには、分からないことを素直に質問し、相手の説明を最後まで聞くことが役立ちます。また、決めた内容は口頭だけで済ませず、文書に残して確認し合うと、後で認識の違いが起きたときにも役に立ちます。失敗を責めるのではなく、どうすれば次にうまく伝えられるかを話し合える職場では、外国人も含めたチーム全体の力が高まっていくでしょう。", orderIndex = 1, lessonId = 17012, audioSrc = "asset:///audio/ja/ja_n2_passage_34000002.ogg")
            }
        )
    }
}
