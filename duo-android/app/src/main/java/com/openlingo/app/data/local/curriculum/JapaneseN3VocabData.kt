package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.models.ChallengeType

/**
 * Japanese N3 foundation vocabulary and reading (units 48-49). Glosses are
 * derived from JMdict (EDRDG); see NOTICE. Readings are UniDic/fugashi kana.
 */
object JapaneseN3VocabData {
    val japaneseN3Units: List<UnitPayload> = listOf(
        unit(id = 48, courseId = 2, title = "Unit 19: Japanese N3 Vocabulary I", description = "Society, work and everyday life at N3 level", orderIndex = 18) {
            lesson(id = 13000, title = "Vocabulary: 受ける - 人々", orderIndex = 0)
            lesson(id = 13001, title = "Vocabulary: 飛行 - 知れる", orderIndex = 1)
            lesson(id = 13002, title = "Vocabulary: 両親 - 一生", orderIndex = 2)
            lesson(id = 13003, title = "Vocabulary: 警察 - 頂く", orderIndex = 3)
            lesson(id = 13004, title = "Vocabulary: 関係 - 戻る", orderIndex = 4)
            lesson(id = 13005, title = "Vocabulary: 他人 - 違い", orderIndex = 5)
            lesson(id = 13006, title = "Vocabulary: 小説 - 散歩", orderIndex = 6)
            lesson(id = 13007, title = "Vocabulary: 自由 - 幸せ", orderIndex = 7)
            lesson(id = 13008, title = "Vocabulary: 提案 - 野球", orderIndex = 8)
            lesson(id = 13009, title = "Vocabulary: 父親 - 聞こえる", orderIndex = 9)
            lesson(id = 13010, title = "Vocabulary: 歌う - 馬鹿", orderIndex = 10)
            lesson(id = 13011, title = "Vocabulary: 認める - 従う", orderIndex = 11)
            lesson(id = 13012, title = "Vocabulary: 無し - 授業", orderIndex = 12)
            lesson(id = 13013, title = "Vocabulary: 忠告 - 世話", orderIndex = 13)
            lesson(id = 13014, title = "Vocabulary: 赤ん坊 - 優しい", orderIndex = 14)
            lesson(id = 13015, title = "Vocabulary: 関わる - 経験", orderIndex = 15)
            lesson(id = 13016, title = "Vocabulary: 普通 - 要求", orderIndex = 16)
            lesson(id = 13017, title = "Vocabulary: 運動 - 尊敬", orderIndex = 17)
            lesson(id = 13018, title = "Vocabulary: 盗む - 銀行", orderIndex = 18)
            lesson(id = 13019, title = "Vocabulary: 嬉しい - 自動", orderIndex = 19)
            lesson(id = 13020, title = "Vocabulary: 平和 - 病院", orderIndex = 20)
            lesson(id = 13021, title = "Vocabulary: 助け - 労働", orderIndex = 21)
            lesson(id = 13022, title = "Reading: 環境問題", orderIndex = 22)
            challenge(id = 560000000, lessonId = 13000, type = ChallengeType.INTRO, question = "to receive", orderIndex = 0) {
                option(id = 1500000000, text = "受ける", romaji = "うける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_0.ogg")
            }
            challenge(id = 560000001, lessonId = 13000, type = ChallengeType.INTRO, question = "travel", orderIndex = 1) {
                option(id = 1500000001, text = "旅行", romaji = "りょこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_1.ogg")
            }
            challenge(id = 560000002, lessonId = 13000, type = ChallengeType.INTRO, question = "to take", orderIndex = 2) {
                option(id = 1500000002, text = "掛かる", romaji = "かかる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_2.ogg")
            }
            challenge(id = 560000003, lessonId = 13000, type = ChallengeType.INTRO, question = "boy", orderIndex = 3) {
                option(id = 1500000003, text = "少年", romaji = "しょうねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_3.ogg")
            }
            challenge(id = 560000004, lessonId = 13000, type = ChallengeType.INTRO, question = "health", orderIndex = 4) {
                option(id = 1500000004, text = "健康", romaji = "けんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_4.ogg")
            }
            challenge(id = 560000005, lessonId = 13000, type = ChallengeType.INTRO, question = "we", orderIndex = 5) {
                option(id = 1500000005, text = "我々", romaji = "われわれ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_5.ogg")
            }
            challenge(id = 560000006, lessonId = 13000, type = ChallengeType.INTRO, question = "language", orderIndex = 6) {
                option(id = 1500000006, text = "言葉", romaji = "ことば", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_6.ogg")
            }
            challenge(id = 560000007, lessonId = 13000, type = ChallengeType.INTRO, question = "people", orderIndex = 7) {
                option(id = 1500000007, text = "人々", romaji = "ひとびと", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_7.ogg")
            }
            challenge(id = 560000008, lessonId = 13000, type = ChallengeType.SELECT, question = "Which word means 'to receive'?", orderIndex = 8) {
                option(id = 1500000008, text = "受ける", romaji = "うける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_0.ogg")
                option(id = 1500000009, text = "掛かる", romaji = "かかる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_2.ogg")
                option(id = 1500000010, text = "旅行", romaji = "りょこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_1.ogg")
            }
            challenge(id = 560000009, lessonId = 13000, type = ChallengeType.SELECT, question = "Which word means 'travel'?", orderIndex = 9) {
                option(id = 1500000011, text = "少年", romaji = "しょうねん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_3.ogg")
                option(id = 1500000012, text = "旅行", romaji = "りょこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_1.ogg")
                option(id = 1500000013, text = "掛かる", romaji = "かかる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_2.ogg")
            }
            challenge(id = 560000010, lessonId = 13000, type = ChallengeType.SELECT, question = "Which word means 'to take'?", orderIndex = 10) {
                option(id = 1500000014, text = "健康", romaji = "けんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_4.ogg")
                option(id = 1500000015, text = "少年", romaji = "しょうねん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_3.ogg")
                option(id = 1500000016, text = "掛かる", romaji = "かかる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_2.ogg")
            }
            challenge(id = 560000011, lessonId = 13000, type = ChallengeType.SELECT, question = "Which word means 'boy'?", orderIndex = 11) {
                option(id = 1500000017, text = "少年", romaji = "しょうねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_3.ogg")
                option(id = 1500000018, text = "健康", romaji = "けんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_4.ogg")
                option(id = 1500000019, text = "我々", romaji = "われわれ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_5.ogg")
            }
            challenge(id = 560000012, lessonId = 13000, type = ChallengeType.SELECT, question = "Which word means 'health'?", orderIndex = 12) {
                option(id = 1500000020, text = "我々", romaji = "われわれ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_5.ogg")
                option(id = 1500000021, text = "健康", romaji = "けんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_4.ogg")
                option(id = 1500000022, text = "言葉", romaji = "ことば", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_6.ogg")
            }
            challenge(id = 560000013, lessonId = 13000, type = ChallengeType.SELECT, question = "Which word means 'we'?", orderIndex = 13) {
                option(id = 1500000023, text = "人々", romaji = "ひとびと", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_7.ogg")
                option(id = 1500000024, text = "言葉", romaji = "ことば", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_6.ogg")
                option(id = 1500000025, text = "我々", romaji = "われわれ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_5.ogg")
            }
            challenge(id = 560000014, lessonId = 13000, type = ChallengeType.SELECT, question = "Which word means 'language'?", orderIndex = 14) {
                option(id = 1500000026, text = "言葉", romaji = "ことば", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_6.ogg")
                option(id = 1500000027, text = "人々", romaji = "ひとびと", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_7.ogg")
                option(id = 1500000028, text = "受ける", romaji = "うける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_0.ogg")
            }
            challenge(id = 560000015, lessonId = 13000, type = ChallengeType.SELECT, question = "Which word means 'people'?", orderIndex = 15) {
                option(id = 1500000029, text = "受ける", romaji = "うける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_0.ogg")
                option(id = 1500000030, text = "人々", romaji = "ひとびと", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_7.ogg")
                option(id = 1500000031, text = "旅行", romaji = "りょこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_1.ogg")
            }
            challenge(id = 560000016, lessonId = 13001, type = ChallengeType.INTRO, question = "flight", orderIndex = 0) {
                option(id = 1500000032, text = "飛行", romaji = "ひこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_8.ogg")
            }
            challenge(id = 560000017, lessonId = 13001, type = ChallengeType.INTRO, question = "friend", orderIndex = 1) {
                option(id = 1500000033, text = "友人", romaji = "ゆうじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_9.ogg")
            }
            challenge(id = 560000018, lessonId = 13001, type = ChallengeType.INTRO, question = "train", orderIndex = 2) {
                option(id = 1500000034, text = "列車", romaji = "れっしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_10.ogg")
            }
            challenge(id = 560000019, lessonId = 13001, type = ChallengeType.INTRO, question = "to believe", orderIndex = 3) {
                option(id = 1500000035, text = "信ずる", romaji = "しんずる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_11.ogg")
            }
            challenge(id = 560000020, lessonId = 13001, type = ChallengeType.INTRO, question = "continuously", orderIndex = 4) {
                option(id = 1500000036, text = "ずっと", romaji = "ずっと", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_12.ogg")
            }
            challenge(id = 560000021, lessonId = 13001, type = ChallengeType.INTRO, question = "to descend", orderIndex = 5) {
                option(id = 1500000037, text = "降る", romaji = "くだる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_13.ogg")
            }
            challenge(id = 560000022, lessonId = 13001, type = ChallengeType.INTRO, question = "to go out", orderIndex = 6) {
                option(id = 1500000038, text = "出掛ける", romaji = "でかける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_14.ogg")
            }
            challenge(id = 560000023, lessonId = 13001, type = ChallengeType.INTRO, question = "to become known", orderIndex = 7) {
                option(id = 1500000039, text = "知れる", romaji = "しれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_15.ogg")
            }
            challenge(id = 560000024, lessonId = 13001, type = ChallengeType.SELECT, question = "Which word means 'flight'?", orderIndex = 8) {
                option(id = 1500000040, text = "飛行", romaji = "ひこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_8.ogg")
                option(id = 1500000041, text = "列車", romaji = "れっしゃ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_10.ogg")
                option(id = 1500000042, text = "友人", romaji = "ゆうじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_9.ogg")
            }
            challenge(id = 560000025, lessonId = 13001, type = ChallengeType.SELECT, question = "Which word means 'friend'?", orderIndex = 9) {
                option(id = 1500000043, text = "信ずる", romaji = "しんずる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_11.ogg")
                option(id = 1500000044, text = "友人", romaji = "ゆうじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_9.ogg")
                option(id = 1500000045, text = "列車", romaji = "れっしゃ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_10.ogg")
            }
            challenge(id = 560000026, lessonId = 13001, type = ChallengeType.SELECT, question = "Which word means 'train'?", orderIndex = 10) {
                option(id = 1500000046, text = "ずっと", romaji = "ずっと", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_12.ogg")
                option(id = 1500000047, text = "信ずる", romaji = "しんずる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_11.ogg")
                option(id = 1500000048, text = "列車", romaji = "れっしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_10.ogg")
            }
            challenge(id = 560000027, lessonId = 13001, type = ChallengeType.SELECT, question = "Which word means 'to believe'?", orderIndex = 11) {
                option(id = 1500000049, text = "信ずる", romaji = "しんずる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_11.ogg")
                option(id = 1500000050, text = "ずっと", romaji = "ずっと", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_12.ogg")
                option(id = 1500000051, text = "降る", romaji = "くだる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_13.ogg")
            }
            challenge(id = 560000028, lessonId = 13001, type = ChallengeType.SELECT, question = "Which word means 'continuously'?", orderIndex = 12) {
                option(id = 1500000052, text = "出掛ける", romaji = "でかける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_14.ogg")
                option(id = 1500000053, text = "ずっと", romaji = "ずっと", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_12.ogg")
                option(id = 1500000054, text = "降る", romaji = "くだる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_13.ogg")
            }
            challenge(id = 560000029, lessonId = 13001, type = ChallengeType.SELECT, question = "Which word means 'to descend'?", orderIndex = 13) {
                option(id = 1500000055, text = "出掛ける", romaji = "でかける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_14.ogg")
                option(id = 1500000056, text = "知れる", romaji = "しれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_15.ogg")
                option(id = 1500000057, text = "降る", romaji = "くだる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_13.ogg")
            }
            challenge(id = 560000030, lessonId = 13001, type = ChallengeType.SELECT, question = "Which word means 'to go out'?", orderIndex = 14) {
                option(id = 1500000058, text = "出掛ける", romaji = "でかける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_14.ogg")
                option(id = 1500000059, text = "知れる", romaji = "しれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_15.ogg")
                option(id = 1500000060, text = "飛行", romaji = "ひこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_8.ogg")
            }
            challenge(id = 560000031, lessonId = 13001, type = ChallengeType.SELECT, question = "Which word means 'to become known'?", orderIndex = 15) {
                option(id = 1500000061, text = "友人", romaji = "ゆうじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_9.ogg")
                option(id = 1500000062, text = "知れる", romaji = "しれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_15.ogg")
                option(id = 1500000063, text = "飛行", romaji = "ひこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_8.ogg")
            }
            challenge(id = 560000032, lessonId = 13002, type = ChallengeType.INTRO, question = "parents", orderIndex = 0) {
                option(id = 1500000064, text = "両親", romaji = "りょうしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_16.ogg")
            }
            challenge(id = 560000033, lessonId = 13002, type = ChallengeType.INTRO, question = "beautiful", orderIndex = 1) {
                option(id = 1500000065, text = "美しい", romaji = "うつくしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_17.ogg")
            }
            challenge(id = 560000034, lessonId = 13002, type = ChallengeType.INTRO, question = "to stand", orderIndex = 2) {
                option(id = 1500000066, text = "立てる", romaji = "たてる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_18.ogg")
            }
            challenge(id = 560000035, lessonId = 13002, type = ChallengeType.INTRO, question = "to face", orderIndex = 3) {
                option(id = 1500000067, text = "対する", romaji = "たいする", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_19.ogg")
            }
            challenge(id = 560000036, lessonId = 13002, type = ChallengeType.INTRO, question = "to give", orderIndex = 4) {
                option(id = 1500000068, text = "与える", romaji = "あたえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_20.ogg")
            }
            challenge(id = 560000037, lessonId = 13002, type = ChallengeType.INTRO, question = "to continue", orderIndex = 5) {
                option(id = 1500000069, text = "続ける", romaji = "つづける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_21.ogg")
            }
            challenge(id = 560000038, lessonId = 13002, type = ChallengeType.INTRO, question = "Sunday", orderIndex = 6) {
                option(id = 1500000070, text = "日曜", romaji = "にちよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_22.ogg")
            }
            challenge(id = 560000039, lessonId = 13002, type = ChallengeType.INTRO, question = "whole life", orderIndex = 7) {
                option(id = 1500000071, text = "一生", romaji = "いっしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_23.ogg")
            }
            challenge(id = 560000040, lessonId = 13002, type = ChallengeType.SELECT, question = "Which word means 'parents'?", orderIndex = 8) {
                option(id = 1500000072, text = "両親", romaji = "りょうしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_16.ogg")
                option(id = 1500000073, text = "立てる", romaji = "たてる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_18.ogg")
                option(id = 1500000074, text = "美しい", romaji = "うつくしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_17.ogg")
            }
            challenge(id = 560000041, lessonId = 13002, type = ChallengeType.SELECT, question = "Which word means 'beautiful'?", orderIndex = 9) {
                option(id = 1500000075, text = "対する", romaji = "たいする", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_19.ogg")
                option(id = 1500000076, text = "美しい", romaji = "うつくしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_17.ogg")
                option(id = 1500000077, text = "立てる", romaji = "たてる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_18.ogg")
            }
            challenge(id = 560000042, lessonId = 13002, type = ChallengeType.SELECT, question = "Which word means 'to stand'?", orderIndex = 10) {
                option(id = 1500000078, text = "与える", romaji = "あたえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_20.ogg")
                option(id = 1500000079, text = "対する", romaji = "たいする", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_19.ogg")
                option(id = 1500000080, text = "立てる", romaji = "たてる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_18.ogg")
            }
            challenge(id = 560000043, lessonId = 13002, type = ChallengeType.SELECT, question = "Which word means 'to face'?", orderIndex = 11) {
                option(id = 1500000081, text = "対する", romaji = "たいする", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_19.ogg")
                option(id = 1500000082, text = "与える", romaji = "あたえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_20.ogg")
                option(id = 1500000083, text = "続ける", romaji = "つづける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_21.ogg")
            }
            challenge(id = 560000044, lessonId = 13002, type = ChallengeType.SELECT, question = "Which word means 'to give'?", orderIndex = 12) {
                option(id = 1500000084, text = "日曜", romaji = "にちよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_22.ogg")
                option(id = 1500000085, text = "与える", romaji = "あたえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_20.ogg")
                option(id = 1500000086, text = "続ける", romaji = "つづける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_21.ogg")
            }
            challenge(id = 560000045, lessonId = 13002, type = ChallengeType.SELECT, question = "Which word means 'to continue'?", orderIndex = 13) {
                option(id = 1500000087, text = "一生", romaji = "いっしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_23.ogg")
                option(id = 1500000088, text = "日曜", romaji = "にちよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_22.ogg")
                option(id = 1500000089, text = "続ける", romaji = "つづける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_21.ogg")
            }
            challenge(id = 560000046, lessonId = 13002, type = ChallengeType.SELECT, question = "Which word means 'Sunday'?", orderIndex = 14) {
                option(id = 1500000090, text = "日曜", romaji = "にちよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_22.ogg")
                option(id = 1500000091, text = "一生", romaji = "いっしょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_23.ogg")
                option(id = 1500000092, text = "両親", romaji = "りょうしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_16.ogg")
            }
            challenge(id = 560000047, lessonId = 13002, type = ChallengeType.SELECT, question = "Which word means 'whole life'?", orderIndex = 15) {
                option(id = 1500000093, text = "両親", romaji = "りょうしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_16.ogg")
                option(id = 1500000094, text = "一生", romaji = "いっしょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_23.ogg")
                option(id = 1500000095, text = "美しい", romaji = "うつくしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_17.ogg")
            }
            challenge(id = 560000048, lessonId = 13003, type = ChallengeType.INTRO, question = "police", orderIndex = 0) {
                option(id = 1500000096, text = "警察", romaji = "けいさつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_24.ogg")
            }
            challenge(id = 560000049, lessonId = 13003, type = ChallengeType.INTRO, question = "understanding", orderIndex = 1) {
                option(id = 1500000097, text = "理解", romaji = "りかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_25.ogg")
            }
            challenge(id = 560000050, lessonId = 13003, type = ChallengeType.INTRO, question = "cruel", orderIndex = 2) {
                option(id = 1500000098, text = "酷い", romaji = "むごい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_26.ogg")
            }
            challenge(id = 560000051, lessonId = 13003, type = ChallengeType.INTRO, question = "to call out", orderIndex = 3) {
                option(id = 1500000099, text = "呼ぶ", romaji = "よぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_27.ogg")
            }
            challenge(id = 560000052, lessonId = 13003, type = ChallengeType.INTRO, question = "tennis", orderIndex = 4) {
                option(id = 1500000100, text = "テニス", romaji = "てにす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_28.ogg")
            }
            challenge(id = 560000053, lessonId = 13003, type = ChallengeType.INTRO, question = "animal", orderIndex = 5) {
                option(id = 1500000101, text = "動物", romaji = "どうぶつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_29.ogg")
            }
            challenge(id = 560000054, lessonId = 13003, type = ChallengeType.INTRO, question = "clock", orderIndex = 6) {
                option(id = 1500000102, text = "時計", romaji = "とけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_30.ogg")
            }
            challenge(id = 560000055, lessonId = 13003, type = ChallengeType.INTRO, question = "to receive", orderIndex = 7) {
                option(id = 1500000103, text = "頂く", romaji = "いただく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_31.ogg")
            }
            challenge(id = 560000056, lessonId = 13003, type = ChallengeType.SELECT, question = "Which word means 'police'?", orderIndex = 8) {
                option(id = 1500000104, text = "警察", romaji = "けいさつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_24.ogg")
                option(id = 1500000105, text = "理解", romaji = "りかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_25.ogg")
                option(id = 1500000106, text = "酷い", romaji = "むごい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_26.ogg")
            }
            challenge(id = 560000057, lessonId = 13003, type = ChallengeType.SELECT, question = "Which word means 'understanding'?", orderIndex = 9) {
                option(id = 1500000107, text = "呼ぶ", romaji = "よぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_27.ogg")
                option(id = 1500000108, text = "理解", romaji = "りかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_25.ogg")
                option(id = 1500000109, text = "酷い", romaji = "むごい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_26.ogg")
            }
            challenge(id = 560000058, lessonId = 13003, type = ChallengeType.SELECT, question = "Which word means 'cruel'?", orderIndex = 10) {
                option(id = 1500000110, text = "テニス", romaji = "てにす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_28.ogg")
                option(id = 1500000111, text = "呼ぶ", romaji = "よぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_27.ogg")
                option(id = 1500000112, text = "酷い", romaji = "むごい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_26.ogg")
            }
            challenge(id = 560000059, lessonId = 13003, type = ChallengeType.SELECT, question = "Which word means 'to call out'?", orderIndex = 11) {
                option(id = 1500000113, text = "呼ぶ", romaji = "よぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_27.ogg")
                option(id = 1500000114, text = "テニス", romaji = "てにす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_28.ogg")
                option(id = 1500000115, text = "動物", romaji = "どうぶつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_29.ogg")
            }
            challenge(id = 560000060, lessonId = 13003, type = ChallengeType.SELECT, question = "Which word means 'tennis'?", orderIndex = 12) {
                option(id = 1500000116, text = "動物", romaji = "どうぶつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_29.ogg")
                option(id = 1500000117, text = "テニス", romaji = "てにす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_28.ogg")
                option(id = 1500000118, text = "時計", romaji = "とけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_30.ogg")
            }
            challenge(id = 560000061, lessonId = 13003, type = ChallengeType.SELECT, question = "Which word means 'animal'?", orderIndex = 13) {
                option(id = 1500000119, text = "時計", romaji = "とけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_30.ogg")
                option(id = 1500000120, text = "頂く", romaji = "いただく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_31.ogg")
                option(id = 1500000121, text = "動物", romaji = "どうぶつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_29.ogg")
            }
            challenge(id = 560000062, lessonId = 13003, type = ChallengeType.SELECT, question = "Which word means 'clock'?", orderIndex = 14) {
                option(id = 1500000122, text = "時計", romaji = "とけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_30.ogg")
                option(id = 1500000123, text = "警察", romaji = "けいさつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_24.ogg")
                option(id = 1500000124, text = "頂く", romaji = "いただく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_31.ogg")
            }
            challenge(id = 560000063, lessonId = 13003, type = ChallengeType.SELECT, question = "Which word means 'to receive'?", orderIndex = 15) {
                option(id = 1500000125, text = "理解", romaji = "りかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_25.ogg")
                option(id = 1500000126, text = "頂く", romaji = "いただく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_31.ogg")
                option(id = 1500000127, text = "警察", romaji = "けいさつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_24.ogg")
            }
            challenge(id = 560000064, lessonId = 13004, type = ChallengeType.INTRO, question = "relation", orderIndex = 0) {
                option(id = 1500000128, text = "関係", romaji = "かんけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_32.ogg")
            }
            challenge(id = 560000065, lessonId = 13004, type = ChallengeType.INTRO, question = "honest", orderIndex = 1) {
                option(id = 1500000129, text = "正直", romaji = "しょうじき", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_33.ogg")
            }
            challenge(id = 560000066, lessonId = 13004, type = ChallengeType.INTRO, question = "difficult", orderIndex = 2) {
                option(id = 1500000130, text = "難しい", romaji = "むずかしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_34.ogg")
            }
            challenge(id = 560000067, lessonId = 13004, type = ChallengeType.INTRO, question = "to want", orderIndex = 3) {
                option(id = 1500000131, text = "求める", romaji = "もとめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_35.ogg")
            }
            challenge(id = 560000068, lessonId = 13004, type = ChallengeType.INTRO, question = "explanation", orderIndex = 4) {
                option(id = 1500000132, text = "説明", romaji = "せつめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_36.ogg")
            }
            challenge(id = 560000069, lessonId = 13004, type = ChallengeType.INTRO, question = "meal", orderIndex = 5) {
                option(id = 1500000133, text = "食事", romaji = "しょくじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_37.ogg")
            }
            challenge(id = 560000070, lessonId = 13004, type = ChallengeType.INTRO, question = "operation", orderIndex = 6) {
                option(id = 1500000134, text = "運転", romaji = "うんてん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_38.ogg")
            }
            challenge(id = 560000071, lessonId = 13004, type = ChallengeType.INTRO, question = "to turn back", orderIndex = 7) {
                option(id = 1500000135, text = "戻る", romaji = "もどる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_39.ogg")
            }
            challenge(id = 560000072, lessonId = 13004, type = ChallengeType.SELECT, question = "Which word means 'relation'?", orderIndex = 8) {
                option(id = 1500000136, text = "関係", romaji = "かんけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_32.ogg")
                option(id = 1500000137, text = "正直", romaji = "しょうじき", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_33.ogg")
                option(id = 1500000138, text = "難しい", romaji = "むずかしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_34.ogg")
            }
            challenge(id = 560000073, lessonId = 13004, type = ChallengeType.SELECT, question = "Which word means 'honest'?", orderIndex = 9) {
                option(id = 1500000139, text = "求める", romaji = "もとめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_35.ogg")
                option(id = 1500000140, text = "正直", romaji = "しょうじき", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_33.ogg")
                option(id = 1500000141, text = "難しい", romaji = "むずかしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_34.ogg")
            }
            challenge(id = 560000074, lessonId = 13004, type = ChallengeType.SELECT, question = "Which word means 'difficult'?", orderIndex = 10) {
                option(id = 1500000142, text = "求める", romaji = "もとめる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_35.ogg")
                option(id = 1500000143, text = "説明", romaji = "せつめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_36.ogg")
                option(id = 1500000144, text = "難しい", romaji = "むずかしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_34.ogg")
            }
            challenge(id = 560000075, lessonId = 13004, type = ChallengeType.SELECT, question = "Which word means 'to want'?", orderIndex = 11) {
                option(id = 1500000145, text = "求める", romaji = "もとめる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_35.ogg")
                option(id = 1500000146, text = "説明", romaji = "せつめい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_36.ogg")
                option(id = 1500000147, text = "食事", romaji = "しょくじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_37.ogg")
            }
            challenge(id = 560000076, lessonId = 13004, type = ChallengeType.SELECT, question = "Which word means 'explanation'?", orderIndex = 12) {
                option(id = 1500000148, text = "運転", romaji = "うんてん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_38.ogg")
                option(id = 1500000149, text = "説明", romaji = "せつめい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_36.ogg")
                option(id = 1500000150, text = "食事", romaji = "しょくじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_37.ogg")
            }
            challenge(id = 560000077, lessonId = 13004, type = ChallengeType.SELECT, question = "Which word means 'meal'?", orderIndex = 13) {
                option(id = 1500000151, text = "戻る", romaji = "もどる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_39.ogg")
                option(id = 1500000152, text = "運転", romaji = "うんてん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_38.ogg")
                option(id = 1500000153, text = "食事", romaji = "しょくじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_37.ogg")
            }
            challenge(id = 560000078, lessonId = 13004, type = ChallengeType.SELECT, question = "Which word means 'operation'?", orderIndex = 14) {
                option(id = 1500000154, text = "運転", romaji = "うんてん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_38.ogg")
                option(id = 1500000155, text = "戻る", romaji = "もどる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_39.ogg")
                option(id = 1500000156, text = "関係", romaji = "かんけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_32.ogg")
            }
            challenge(id = 560000079, lessonId = 13004, type = ChallengeType.SELECT, question = "Which word means 'to turn back'?", orderIndex = 15) {
                option(id = 1500000157, text = "正直", romaji = "しょうじき", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_33.ogg")
                option(id = 1500000158, text = "戻る", romaji = "もどる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_39.ogg")
                option(id = 1500000159, text = "関係", romaji = "かんけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_32.ogg")
            }
            challenge(id = 560000080, lessonId = 13005, type = ChallengeType.INTRO, question = "another person", orderIndex = 0) {
                option(id = 1500000160, text = "他人", romaji = "たにん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_40.ogg")
            }
            challenge(id = 560000081, lessonId = 13005, type = ChallengeType.INTRO, question = "to help", orderIndex = 1) {
                option(id = 1500000161, text = "手伝う", romaji = "てつだう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_41.ogg")
            }
            challenge(id = 560000082, lessonId = 13005, type = ChallengeType.INTRO, question = "match", orderIndex = 2) {
                option(id = 1500000162, text = "試合", romaji = "しあい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_42.ogg")
            }
            challenge(id = 560000083, lessonId = 13005, type = ChallengeType.INTRO, question = "news", orderIndex = 3) {
                option(id = 1500000163, text = "知らせ", romaji = "しらせ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_43.ogg")
            }
            challenge(id = 560000084, lessonId = 13005, type = ChallengeType.INTRO, question = "uncle", orderIndex = 4) {
                option(id = 1500000164, text = "伯父", romaji = "おじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_44.ogg")
            }
            challenge(id = 560000085, lessonId = 13005, type = ChallengeType.INTRO, question = "woman", orderIndex = 5) {
                option(id = 1500000165, text = "女性", romaji = "じょせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_45.ogg")
            }
            challenge(id = 560000086, lessonId = 13005, type = ChallengeType.INTRO, question = "evening meal", orderIndex = 6) {
                option(id = 1500000166, text = "夕食", romaji = "ゆうしょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_46.ogg")
            }
            challenge(id = 560000087, lessonId = 13005, type = ChallengeType.INTRO, question = "difference", orderIndex = 7) {
                option(id = 1500000167, text = "違い", romaji = "ちがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_47.ogg")
            }
            challenge(id = 560000088, lessonId = 13005, type = ChallengeType.SELECT, question = "Which word means 'another person'?", orderIndex = 8) {
                option(id = 1500000168, text = "他人", romaji = "たにん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_40.ogg")
                option(id = 1500000169, text = "手伝う", romaji = "てつだう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_41.ogg")
                option(id = 1500000170, text = "試合", romaji = "しあい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_42.ogg")
            }
            challenge(id = 560000089, lessonId = 13005, type = ChallengeType.SELECT, question = "Which word means 'to help'?", orderIndex = 9) {
                option(id = 1500000171, text = "知らせ", romaji = "しらせ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_43.ogg")
                option(id = 1500000172, text = "手伝う", romaji = "てつだう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_41.ogg")
                option(id = 1500000173, text = "試合", romaji = "しあい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_42.ogg")
            }
            challenge(id = 560000090, lessonId = 13005, type = ChallengeType.SELECT, question = "Which word means 'match'?", orderIndex = 10) {
                option(id = 1500000174, text = "伯父", romaji = "おじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_44.ogg")
                option(id = 1500000175, text = "知らせ", romaji = "しらせ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_43.ogg")
                option(id = 1500000176, text = "試合", romaji = "しあい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_42.ogg")
            }
            challenge(id = 560000091, lessonId = 13005, type = ChallengeType.SELECT, question = "Which word means 'news'?", orderIndex = 11) {
                option(id = 1500000177, text = "知らせ", romaji = "しらせ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_43.ogg")
                option(id = 1500000178, text = "伯父", romaji = "おじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_44.ogg")
                option(id = 1500000179, text = "女性", romaji = "じょせい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_45.ogg")
            }
            challenge(id = 560000092, lessonId = 13005, type = ChallengeType.SELECT, question = "Which word means 'uncle'?", orderIndex = 12) {
                option(id = 1500000180, text = "夕食", romaji = "ゆうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_46.ogg")
                option(id = 1500000181, text = "伯父", romaji = "おじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_44.ogg")
                option(id = 1500000182, text = "女性", romaji = "じょせい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_45.ogg")
            }
            challenge(id = 560000093, lessonId = 13005, type = ChallengeType.SELECT, question = "Which word means 'woman'?", orderIndex = 13) {
                option(id = 1500000183, text = "夕食", romaji = "ゆうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_46.ogg")
                option(id = 1500000184, text = "違い", romaji = "ちがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_47.ogg")
                option(id = 1500000185, text = "女性", romaji = "じょせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_45.ogg")
            }
            challenge(id = 560000094, lessonId = 13005, type = ChallengeType.SELECT, question = "Which word means 'evening meal'?", orderIndex = 14) {
                option(id = 1500000186, text = "夕食", romaji = "ゆうしょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_46.ogg")
                option(id = 1500000187, text = "他人", romaji = "たにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_40.ogg")
                option(id = 1500000188, text = "違い", romaji = "ちがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_47.ogg")
            }
            challenge(id = 560000095, lessonId = 13005, type = ChallengeType.SELECT, question = "Which word means 'difference'?", orderIndex = 15) {
                option(id = 1500000189, text = "他人", romaji = "たにん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_40.ogg")
                option(id = 1500000190, text = "違い", romaji = "ちがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_47.ogg")
                option(id = 1500000191, text = "手伝う", romaji = "てつだう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_41.ogg")
            }
            challenge(id = 560000096, lessonId = 13006, type = ChallengeType.INTRO, question = "novel", orderIndex = 0) {
                option(id = 1500000192, text = "小説", romaji = "しょうせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_48.ogg")
            }
            challenge(id = 560000097, lessonId = 13006, type = ChallengeType.INTRO, question = "girl", orderIndex = 1) {
                option(id = 1500000193, text = "少女", romaji = "しょうじょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_49.ogg")
            }
            challenge(id = 560000098, lessonId = 13006, type = ChallengeType.INTRO, question = "last night", orderIndex = 2) {
                option(id = 1500000194, text = "昨夜", romaji = "ゆうべ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_50.ogg")
            }
            challenge(id = 560000099, lessonId = 13006, type = ChallengeType.INTRO, question = "enjoyable", orderIndex = 3) {
                option(id = 1500000195, text = "楽しい", romaji = "たのしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_51.ogg")
            }
            challenge(id = 560000100, lessonId = 13006, type = ChallengeType.INTRO, question = "limit", orderIndex = 4) {
                option(id = 1500000196, text = "限り", romaji = "かぎり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_52.ogg")
            }
            challenge(id = 560000101, lessonId = 13006, type = ChallengeType.INTRO, question = "mother", orderIndex = 5) {
                option(id = 1500000197, text = "母親", romaji = "ははおや", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_53.ogg")
            }
            challenge(id = 560000102, lessonId = 13006, type = ChallengeType.INTRO, question = "to pay", orderIndex = 6) {
                option(id = 1500000198, text = "払う", romaji = "はらう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_54.ogg")
            }
            challenge(id = 560000103, lessonId = 13006, type = ChallengeType.INTRO, question = "walk", orderIndex = 7) {
                option(id = 1500000199, text = "散歩", romaji = "さんぽ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_55.ogg")
            }
            challenge(id = 560000104, lessonId = 13006, type = ChallengeType.SELECT, question = "Which word means 'novel'?", orderIndex = 8) {
                option(id = 1500000200, text = "小説", romaji = "しょうせつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_48.ogg")
                option(id = 1500000201, text = "少女", romaji = "しょうじょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_49.ogg")
                option(id = 1500000202, text = "昨夜", romaji = "ゆうべ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_50.ogg")
            }
            challenge(id = 560000105, lessonId = 13006, type = ChallengeType.SELECT, question = "Which word means 'girl'?", orderIndex = 9) {
                option(id = 1500000203, text = "昨夜", romaji = "ゆうべ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_50.ogg")
                option(id = 1500000204, text = "少女", romaji = "しょうじょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_49.ogg")
                option(id = 1500000205, text = "楽しい", romaji = "たのしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_51.ogg")
            }
            challenge(id = 560000106, lessonId = 13006, type = ChallengeType.SELECT, question = "Which word means 'last night'?", orderIndex = 10) {
                option(id = 1500000206, text = "楽しい", romaji = "たのしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_51.ogg")
                option(id = 1500000207, text = "限り", romaji = "かぎり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_52.ogg")
                option(id = 1500000208, text = "昨夜", romaji = "ゆうべ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_50.ogg")
            }
            challenge(id = 560000107, lessonId = 13006, type = ChallengeType.SELECT, question = "Which word means 'enjoyable'?", orderIndex = 11) {
                option(id = 1500000209, text = "楽しい", romaji = "たのしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_51.ogg")
                option(id = 1500000210, text = "母親", romaji = "ははおや", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_53.ogg")
                option(id = 1500000211, text = "限り", romaji = "かぎり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_52.ogg")
            }
            challenge(id = 560000108, lessonId = 13006, type = ChallengeType.SELECT, question = "Which word means 'limit'?", orderIndex = 12) {
                option(id = 1500000212, text = "払う", romaji = "はらう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_54.ogg")
                option(id = 1500000213, text = "限り", romaji = "かぎり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_52.ogg")
                option(id = 1500000214, text = "母親", romaji = "ははおや", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_53.ogg")
            }
            challenge(id = 560000109, lessonId = 13006, type = ChallengeType.SELECT, question = "Which word means 'mother'?", orderIndex = 13) {
                option(id = 1500000215, text = "払う", romaji = "はらう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_54.ogg")
                option(id = 1500000216, text = "散歩", romaji = "さんぽ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_55.ogg")
                option(id = 1500000217, text = "母親", romaji = "ははおや", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_53.ogg")
            }
            challenge(id = 560000110, lessonId = 13006, type = ChallengeType.SELECT, question = "Which word means 'to pay'?", orderIndex = 14) {
                option(id = 1500000218, text = "払う", romaji = "はらう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_54.ogg")
                option(id = 1500000219, text = "小説", romaji = "しょうせつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_48.ogg")
                option(id = 1500000220, text = "散歩", romaji = "さんぽ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_55.ogg")
            }
            challenge(id = 560000111, lessonId = 13006, type = ChallengeType.SELECT, question = "Which word means 'walk'?", orderIndex = 15) {
                option(id = 1500000221, text = "小説", romaji = "しょうせつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_48.ogg")
                option(id = 1500000222, text = "散歩", romaji = "さんぽ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_55.ogg")
                option(id = 1500000223, text = "少女", romaji = "しょうじょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_49.ogg")
            }
            challenge(id = 560000112, lessonId = 13007, type = ChallengeType.INTRO, question = "freedom", orderIndex = 0) {
                option(id = 1500000224, text = "自由", romaji = "じゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_56.ogg")
            }
            challenge(id = 560000113, lessonId = 13007, type = ChallengeType.INTRO, question = "politics", orderIndex = 1) {
                option(id = 1500000225, text = "政治", romaji = "せいじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_57.ogg")
            }
            challenge(id = 560000114, lessonId = 13007, type = ChallengeType.INTRO, question = "to sleep", orderIndex = 2) {
                option(id = 1500000226, text = "眠る", romaji = "ねむる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_58.ogg")
            }
            challenge(id = 560000115, lessonId = 13007, type = ChallengeType.INTRO, question = "beginning", orderIndex = 3) {
                option(id = 1500000227, text = "最初", romaji = "さいしょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_59.ogg")
            }
            challenge(id = 560000116, lessonId = 13007, type = ChallengeType.INTRO, question = "cooking", orderIndex = 4) {
                option(id = 1500000228, text = "料理", romaji = "りょうり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_60.ogg")
            }
            challenge(id = 560000117, lessonId = 13007, type = ChallengeType.INTRO, question = "opposition", orderIndex = 5) {
                option(id = 1500000229, text = "反対", romaji = "はんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_61.ogg")
            }
            challenge(id = 560000118, lessonId = 13007, type = ChallengeType.INTRO, question = "Sun", orderIndex = 6) {
                option(id = 1500000230, text = "太陽", romaji = "たいよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_62.ogg")
            }
            challenge(id = 560000119, lessonId = 13007, type = ChallengeType.INTRO, question = "happiness", orderIndex = 7) {
                option(id = 1500000231, text = "幸せ", romaji = "しあわせ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_63.ogg")
            }
            challenge(id = 560000120, lessonId = 13007, type = ChallengeType.SELECT, question = "Which word means 'freedom'?", orderIndex = 8) {
                option(id = 1500000232, text = "自由", romaji = "じゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_56.ogg")
                option(id = 1500000233, text = "政治", romaji = "せいじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_57.ogg")
                option(id = 1500000234, text = "眠る", romaji = "ねむる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_58.ogg")
            }
            challenge(id = 560000121, lessonId = 13007, type = ChallengeType.SELECT, question = "Which word means 'politics'?", orderIndex = 9) {
                option(id = 1500000235, text = "最初", romaji = "さいしょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_59.ogg")
                option(id = 1500000236, text = "政治", romaji = "せいじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_57.ogg")
                option(id = 1500000237, text = "眠る", romaji = "ねむる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_58.ogg")
            }
            challenge(id = 560000122, lessonId = 13007, type = ChallengeType.SELECT, question = "Which word means 'to sleep'?", orderIndex = 10) {
                option(id = 1500000238, text = "料理", romaji = "りょうり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_60.ogg")
                option(id = 1500000239, text = "最初", romaji = "さいしょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_59.ogg")
                option(id = 1500000240, text = "眠る", romaji = "ねむる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_58.ogg")
            }
            challenge(id = 560000123, lessonId = 13007, type = ChallengeType.SELECT, question = "Which word means 'beginning'?", orderIndex = 11) {
                option(id = 1500000241, text = "最初", romaji = "さいしょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_59.ogg")
                option(id = 1500000242, text = "反対", romaji = "はんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_61.ogg")
                option(id = 1500000243, text = "料理", romaji = "りょうり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_60.ogg")
            }
            challenge(id = 560000124, lessonId = 13007, type = ChallengeType.SELECT, question = "Which word means 'cooking'?", orderIndex = 12) {
                option(id = 1500000244, text = "反対", romaji = "はんたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_61.ogg")
                option(id = 1500000245, text = "料理", romaji = "りょうり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_60.ogg")
                option(id = 1500000246, text = "太陽", romaji = "たいよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_62.ogg")
            }
            challenge(id = 560000125, lessonId = 13007, type = ChallengeType.SELECT, question = "Which word means 'opposition'?", orderIndex = 13) {
                option(id = 1500000247, text = "太陽", romaji = "たいよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_62.ogg")
                option(id = 1500000248, text = "幸せ", romaji = "しあわせ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_63.ogg")
                option(id = 1500000249, text = "反対", romaji = "はんたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_61.ogg")
            }
            challenge(id = 560000126, lessonId = 13007, type = ChallengeType.SELECT, question = "Which word means 'Sun'?", orderIndex = 14) {
                option(id = 1500000250, text = "太陽", romaji = "たいよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_62.ogg")
                option(id = 1500000251, text = "幸せ", romaji = "しあわせ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_63.ogg")
                option(id = 1500000252, text = "自由", romaji = "じゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_56.ogg")
            }
            challenge(id = 560000127, lessonId = 13007, type = ChallengeType.SELECT, question = "Which word means 'happiness'?", orderIndex = 15) {
                option(id = 1500000253, text = "政治", romaji = "せいじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_57.ogg")
                option(id = 1500000254, text = "幸せ", romaji = "しあわせ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_63.ogg")
                option(id = 1500000255, text = "自由", romaji = "じゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_56.ogg")
            }
            challenge(id = 560000128, lessonId = 13008, type = ChallengeType.INTRO, question = "proposal", orderIndex = 0) {
                option(id = 1500000256, text = "提案", romaji = "ていあん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_64.ogg")
            }
            challenge(id = 560000129, lessonId = 13008, type = ChallengeType.INTRO, question = "action", orderIndex = 1) {
                option(id = 1500000257, text = "行動", romaji = "こうどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_65.ogg")
            }
            challenge(id = 560000130, lessonId = 13008, type = ChallengeType.INTRO, question = "deep", orderIndex = 2) {
                option(id = 1500000258, text = "深い", romaji = "ふかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_66.ogg")
            }
            challenge(id = 560000131, lessonId = 13008, type = ChallengeType.INTRO, question = "to feel", orderIndex = 3) {
                option(id = 1500000259, text = "感ずる", romaji = "かんずる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_67.ogg")
            }
            challenge(id = 560000132, lessonId = 13008, type = ChallengeType.INTRO, question = "this time", orderIndex = 4) {
                option(id = 1500000260, text = "今度", romaji = "こんど", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_68.ogg")
            }
            challenge(id = 560000133, lessonId = 13008, type = ChallengeType.INTRO, question = "right", orderIndex = 5) {
                option(id = 1500000261, text = "正しい", romaji = "ただしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_69.ogg")
            }
            challenge(id = 560000134, lessonId = 13008, type = ChallengeType.INTRO, question = "to take", orderIndex = 6) {
                option(id = 1500000262, text = "連れる", romaji = "つれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_70.ogg")
            }
            challenge(id = 560000135, lessonId = 13008, type = ChallengeType.INTRO, question = "baseball", orderIndex = 7) {
                option(id = 1500000263, text = "野球", romaji = "やきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_71.ogg")
            }
            challenge(id = 560000136, lessonId = 13008, type = ChallengeType.SELECT, question = "Which word means 'proposal'?", orderIndex = 8) {
                option(id = 1500000264, text = "提案", romaji = "ていあん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_64.ogg")
                option(id = 1500000265, text = "深い", romaji = "ふかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_66.ogg")
                option(id = 1500000266, text = "行動", romaji = "こうどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_65.ogg")
            }
            challenge(id = 560000137, lessonId = 13008, type = ChallengeType.SELECT, question = "Which word means 'action'?", orderIndex = 9) {
                option(id = 1500000267, text = "感ずる", romaji = "かんずる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_67.ogg")
                option(id = 1500000268, text = "行動", romaji = "こうどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_65.ogg")
                option(id = 1500000269, text = "深い", romaji = "ふかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_66.ogg")
            }
            challenge(id = 560000138, lessonId = 13008, type = ChallengeType.SELECT, question = "Which word means 'deep'?", orderIndex = 10) {
                option(id = 1500000270, text = "今度", romaji = "こんど", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_68.ogg")
                option(id = 1500000271, text = "感ずる", romaji = "かんずる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_67.ogg")
                option(id = 1500000272, text = "深い", romaji = "ふかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_66.ogg")
            }
            challenge(id = 560000139, lessonId = 13008, type = ChallengeType.SELECT, question = "Which word means 'to feel'?", orderIndex = 11) {
                option(id = 1500000273, text = "感ずる", romaji = "かんずる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_67.ogg")
                option(id = 1500000274, text = "今度", romaji = "こんど", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_68.ogg")
                option(id = 1500000275, text = "正しい", romaji = "ただしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_69.ogg")
            }
            challenge(id = 560000140, lessonId = 13008, type = ChallengeType.SELECT, question = "Which word means 'this time'?", orderIndex = 12) {
                option(id = 1500000276, text = "正しい", romaji = "ただしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_69.ogg")
                option(id = 1500000277, text = "今度", romaji = "こんど", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_68.ogg")
                option(id = 1500000278, text = "連れる", romaji = "つれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_70.ogg")
            }
            challenge(id = 560000141, lessonId = 13008, type = ChallengeType.SELECT, question = "Which word means 'right'?", orderIndex = 13) {
                option(id = 1500000279, text = "連れる", romaji = "つれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_70.ogg")
                option(id = 1500000280, text = "野球", romaji = "やきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_71.ogg")
                option(id = 1500000281, text = "正しい", romaji = "ただしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_69.ogg")
            }
            challenge(id = 560000142, lessonId = 13008, type = ChallengeType.SELECT, question = "Which word means 'to take'?", orderIndex = 14) {
                option(id = 1500000282, text = "連れる", romaji = "つれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_70.ogg")
                option(id = 1500000283, text = "提案", romaji = "ていあん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_64.ogg")
                option(id = 1500000284, text = "野球", romaji = "やきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_71.ogg")
            }
            challenge(id = 560000143, lessonId = 13008, type = ChallengeType.SELECT, question = "Which word means 'baseball'?", orderIndex = 15) {
                option(id = 1500000285, text = "提案", romaji = "ていあん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_64.ogg")
                option(id = 1500000286, text = "野球", romaji = "やきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_71.ogg")
                option(id = 1500000287, text = "行動", romaji = "こうどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_65.ogg")
            }
            challenge(id = 560000144, lessonId = 13009, type = ChallengeType.INTRO, question = "father", orderIndex = 0) {
                option(id = 1500000288, text = "父親", romaji = "ちちおや", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_72.ogg")
            }
            challenge(id = 560000145, lessonId = 13009, type = ChallengeType.INTRO, question = "week", orderIndex = 1) {
                option(id = 1500000289, text = "週間", romaji = "しゅうかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_73.ogg")
            }
            challenge(id = 560000146, lessonId = 13009, type = ChallengeType.INTRO, question = "this year", orderIndex = 2) {
                option(id = 1500000290, text = "今年", romaji = "ことし", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_74.ogg")
            }
            challenge(id = 560000147, lessonId = 13009, type = ChallengeType.INTRO, question = "rich person", orderIndex = 3) {
                option(id = 1500000291, text = "金持ち", romaji = "かねもち", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_75.ogg")
            }
            challenge(id = 560000148, lessonId = 13009, type = ChallengeType.INTRO, question = "government", orderIndex = 4) {
                option(id = 1500000292, text = "政府", romaji = "せいふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_76.ogg")
            }
            challenge(id = 560000149, lessonId = 13009, type = ChallengeType.INTRO, question = "to love", orderIndex = 5) {
                option(id = 1500000293, text = "愛する", romaji = "あいする", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_77.ogg")
            }
            challenge(id = 560000150, lessonId = 13009, type = ChallengeType.INTRO, question = "war", orderIndex = 6) {
                option(id = 1500000294, text = "戦争", romaji = "せんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_78.ogg")
            }
            challenge(id = 560000151, lessonId = 13009, type = ChallengeType.INTRO, question = "to be heard", orderIndex = 7) {
                option(id = 1500000295, text = "聞こえる", romaji = "きこえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_79.ogg")
            }
            challenge(id = 560000152, lessonId = 13009, type = ChallengeType.SELECT, question = "Which word means 'father'?", orderIndex = 8) {
                option(id = 1500000296, text = "父親", romaji = "ちちおや", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_72.ogg")
                option(id = 1500000297, text = "今年", romaji = "ことし", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_74.ogg")
                option(id = 1500000298, text = "週間", romaji = "しゅうかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_73.ogg")
            }
            challenge(id = 560000153, lessonId = 13009, type = ChallengeType.SELECT, question = "Which word means 'week'?", orderIndex = 9) {
                option(id = 1500000299, text = "今年", romaji = "ことし", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_74.ogg")
                option(id = 1500000300, text = "週間", romaji = "しゅうかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_73.ogg")
                option(id = 1500000301, text = "金持ち", romaji = "かねもち", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_75.ogg")
            }
            challenge(id = 560000154, lessonId = 13009, type = ChallengeType.SELECT, question = "Which word means 'this year'?", orderIndex = 10) {
                option(id = 1500000302, text = "政府", romaji = "せいふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_76.ogg")
                option(id = 1500000303, text = "金持ち", romaji = "かねもち", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_75.ogg")
                option(id = 1500000304, text = "今年", romaji = "ことし", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_74.ogg")
            }
            challenge(id = 560000155, lessonId = 13009, type = ChallengeType.SELECT, question = "Which word means 'rich person'?", orderIndex = 11) {
                option(id = 1500000305, text = "金持ち", romaji = "かねもち", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_75.ogg")
                option(id = 1500000306, text = "愛する", romaji = "あいする", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_77.ogg")
                option(id = 1500000307, text = "政府", romaji = "せいふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_76.ogg")
            }
            challenge(id = 560000156, lessonId = 13009, type = ChallengeType.SELECT, question = "Which word means 'government'?", orderIndex = 12) {
                option(id = 1500000308, text = "愛する", romaji = "あいする", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_77.ogg")
                option(id = 1500000309, text = "政府", romaji = "せいふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_76.ogg")
                option(id = 1500000310, text = "戦争", romaji = "せんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_78.ogg")
            }
            challenge(id = 560000157, lessonId = 13009, type = ChallengeType.SELECT, question = "Which word means 'to love'?", orderIndex = 13) {
                option(id = 1500000311, text = "戦争", romaji = "せんそう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_78.ogg")
                option(id = 1500000312, text = "聞こえる", romaji = "きこえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_79.ogg")
                option(id = 1500000313, text = "愛する", romaji = "あいする", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_77.ogg")
            }
            challenge(id = 560000158, lessonId = 13009, type = ChallengeType.SELECT, question = "Which word means 'war'?", orderIndex = 14) {
                option(id = 1500000314, text = "戦争", romaji = "せんそう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_78.ogg")
                option(id = 1500000315, text = "父親", romaji = "ちちおや", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_72.ogg")
                option(id = 1500000316, text = "聞こえる", romaji = "きこえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_79.ogg")
            }
            challenge(id = 560000159, lessonId = 13009, type = ChallengeType.SELECT, question = "Which word means 'to be heard'?", orderIndex = 15) {
                option(id = 1500000317, text = "父親", romaji = "ちちおや", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_72.ogg")
                option(id = 1500000318, text = "聞こえる", romaji = "きこえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_79.ogg")
                option(id = 1500000319, text = "週間", romaji = "しゅうかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_73.ogg")
            }
            challenge(id = 560000160, lessonId = 13010, type = ChallengeType.INTRO, question = "to sing", orderIndex = 0) {
                option(id = 1500000320, text = "歌う", romaji = "うたう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_80.ogg")
            }
            challenge(id = 560000161, lessonId = 13010, type = ChallengeType.INTRO, question = "research", orderIndex = 1) {
                option(id = 1500000321, text = "研究", romaji = "けんきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_81.ogg")
            }
            challenge(id = 560000162, lessonId = 13010, type = ChallengeType.INTRO, question = "period", orderIndex = 2) {
                option(id = 1500000322, text = "時代", romaji = "じだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_82.ogg")
            }
            challenge(id = 560000163, lessonId = 13010, type = ChallengeType.INTRO, question = "grace", orderIndex = 3) {
                option(id = 1500000323, text = "御陰", romaji = "おかげ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_83.ogg")
            }
            challenge(id = 560000164, lessonId = 13010, type = ChallengeType.INTRO, question = "movie", orderIndex = 4) {
                option(id = 1500000324, text = "映画", romaji = "えいが", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_84.ogg")
            }
            challenge(id = 560000165, lessonId = 13010, type = ChallengeType.INTRO, question = "to perform", orderIndex = 5) {
                option(id = 1500000325, text = "行う", romaji = "おこなう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_85.ogg")
            }
            challenge(id = 560000166, lessonId = 13010, type = ChallengeType.INTRO, question = "to face", orderIndex = 6) {
                option(id = 1500000326, text = "向かう", romaji = "むかう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_86.ogg")
            }
            challenge(id = 560000167, lessonId = 13010, type = ChallengeType.INTRO, question = "idiot", orderIndex = 7) {
                option(id = 1500000327, text = "馬鹿", romaji = "ばか", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_87.ogg")
            }
            challenge(id = 560000168, lessonId = 13010, type = ChallengeType.SELECT, question = "Which word means 'to sing'?", orderIndex = 8) {
                option(id = 1500000328, text = "歌う", romaji = "うたう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_80.ogg")
                option(id = 1500000329, text = "時代", romaji = "じだい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_82.ogg")
                option(id = 1500000330, text = "研究", romaji = "けんきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_81.ogg")
            }
            challenge(id = 560000169, lessonId = 13010, type = ChallengeType.SELECT, question = "Which word means 'research'?", orderIndex = 9) {
                option(id = 1500000331, text = "御陰", romaji = "おかげ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_83.ogg")
                option(id = 1500000332, text = "研究", romaji = "けんきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_81.ogg")
                option(id = 1500000333, text = "時代", romaji = "じだい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_82.ogg")
            }
            challenge(id = 560000170, lessonId = 13010, type = ChallengeType.SELECT, question = "Which word means 'period'?", orderIndex = 10) {
                option(id = 1500000334, text = "御陰", romaji = "おかげ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_83.ogg")
                option(id = 1500000335, text = "映画", romaji = "えいが", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_84.ogg")
                option(id = 1500000336, text = "時代", romaji = "じだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_82.ogg")
            }
            challenge(id = 560000171, lessonId = 13010, type = ChallengeType.SELECT, question = "Which word means 'grace'?", orderIndex = 11) {
                option(id = 1500000337, text = "御陰", romaji = "おかげ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_83.ogg")
                option(id = 1500000338, text = "映画", romaji = "えいが", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_84.ogg")
                option(id = 1500000339, text = "行う", romaji = "おこなう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_85.ogg")
            }
            challenge(id = 560000172, lessonId = 13010, type = ChallengeType.SELECT, question = "Which word means 'movie'?", orderIndex = 12) {
                option(id = 1500000340, text = "向かう", romaji = "むかう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_86.ogg")
                option(id = 1500000341, text = "映画", romaji = "えいが", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_84.ogg")
                option(id = 1500000342, text = "行う", romaji = "おこなう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_85.ogg")
            }
            challenge(id = 560000173, lessonId = 13010, type = ChallengeType.SELECT, question = "Which word means 'to perform'?", orderIndex = 13) {
                option(id = 1500000343, text = "向かう", romaji = "むかう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_86.ogg")
                option(id = 1500000344, text = "馬鹿", romaji = "ばか", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_87.ogg")
                option(id = 1500000345, text = "行う", romaji = "おこなう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_85.ogg")
            }
            challenge(id = 560000174, lessonId = 13010, type = ChallengeType.SELECT, question = "Which word means 'to face'?", orderIndex = 14) {
                option(id = 1500000346, text = "向かう", romaji = "むかう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_86.ogg")
                option(id = 1500000347, text = "歌う", romaji = "うたう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_80.ogg")
                option(id = 1500000348, text = "馬鹿", romaji = "ばか", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_87.ogg")
            }
            challenge(id = 560000175, lessonId = 13010, type = ChallengeType.SELECT, question = "Which word means 'idiot'?", orderIndex = 15) {
                option(id = 1500000349, text = "歌う", romaji = "うたう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_80.ogg")
                option(id = 1500000350, text = "馬鹿", romaji = "ばか", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_87.ogg")
                option(id = 1500000351, text = "研究", romaji = "けんきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_81.ogg")
            }
            challenge(id = 560000176, lessonId = 13011, type = ChallengeType.INTRO, question = "to write", orderIndex = 0) {
                option(id = 1500000352, text = "認める", romaji = "したためる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_88.ogg")
            }
            challenge(id = 560000177, lessonId = 13011, type = ChallengeType.INTRO, question = "to lose", orderIndex = 1) {
                option(id = 1500000353, text = "失う", romaji = "うしなう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_89.ogg")
            }
            challenge(id = 560000178, lessonId = 13011, type = ChallengeType.INTRO, question = "traffic", orderIndex = 2) {
                option(id = 1500000354, text = "交通", romaji = "こうつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_90.ogg")
            }
            challenge(id = 560000179, lessonId = 13011, type = ChallengeType.INTRO, question = "reason", orderIndex = 3) {
                option(id = 1500000355, text = "理由", romaji = "りゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_91.ogg")
            }
            challenge(id = 560000180, lessonId = 13011, type = ChallengeType.INTRO, question = "to enjoy", orderIndex = 4) {
                option(id = 1500000356, text = "楽しむ", romaji = "たのしむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_92.ogg")
            }
            challenge(id = 560000181, lessonId = 13011, type = ChallengeType.INTRO, question = "girl", orderIndex = 5) {
                option(id = 1500000357, text = "女の子", romaji = "おんなのこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_93.ogg")
            }
            challenge(id = 560000182, lessonId = 13011, type = ChallengeType.INTRO, question = "futility", orderIndex = 6) {
                option(id = 1500000358, text = "無駄", romaji = "むだ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_94.ogg")
            }
            challenge(id = 560000183, lessonId = 13011, type = ChallengeType.INTRO, question = "to obey", orderIndex = 7) {
                option(id = 1500000359, text = "従う", romaji = "したがう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_95.ogg")
            }
            challenge(id = 560000184, lessonId = 13011, type = ChallengeType.SELECT, question = "Which word means 'to write'?", orderIndex = 8) {
                option(id = 1500000360, text = "認める", romaji = "したためる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_88.ogg")
                option(id = 1500000361, text = "交通", romaji = "こうつう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_90.ogg")
                option(id = 1500000362, text = "失う", romaji = "うしなう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_89.ogg")
            }
            challenge(id = 560000185, lessonId = 13011, type = ChallengeType.SELECT, question = "Which word means 'to lose'?", orderIndex = 9) {
                option(id = 1500000363, text = "交通", romaji = "こうつう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_90.ogg")
                option(id = 1500000364, text = "失う", romaji = "うしなう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_89.ogg")
                option(id = 1500000365, text = "理由", romaji = "りゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_91.ogg")
            }
            challenge(id = 560000186, lessonId = 13011, type = ChallengeType.SELECT, question = "Which word means 'traffic'?", orderIndex = 10) {
                option(id = 1500000366, text = "楽しむ", romaji = "たのしむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_92.ogg")
                option(id = 1500000367, text = "理由", romaji = "りゆう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_91.ogg")
                option(id = 1500000368, text = "交通", romaji = "こうつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_90.ogg")
            }
            challenge(id = 560000187, lessonId = 13011, type = ChallengeType.SELECT, question = "Which word means 'reason'?", orderIndex = 11) {
                option(id = 1500000369, text = "理由", romaji = "りゆう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_91.ogg")
                option(id = 1500000370, text = "女の子", romaji = "おんなのこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_93.ogg")
                option(id = 1500000371, text = "楽しむ", romaji = "たのしむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_92.ogg")
            }
            challenge(id = 560000188, lessonId = 13011, type = ChallengeType.SELECT, question = "Which word means 'to enjoy'?", orderIndex = 12) {
                option(id = 1500000372, text = "女の子", romaji = "おんなのこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_93.ogg")
                option(id = 1500000373, text = "楽しむ", romaji = "たのしむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_92.ogg")
                option(id = 1500000374, text = "無駄", romaji = "むだ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_94.ogg")
            }
            challenge(id = 560000189, lessonId = 13011, type = ChallengeType.SELECT, question = "Which word means 'girl'?", orderIndex = 13) {
                option(id = 1500000375, text = "従う", romaji = "したがう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_95.ogg")
                option(id = 1500000376, text = "無駄", romaji = "むだ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_94.ogg")
                option(id = 1500000377, text = "女の子", romaji = "おんなのこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_93.ogg")
            }
            challenge(id = 560000190, lessonId = 13011, type = ChallengeType.SELECT, question = "Which word means 'futility'?", orderIndex = 14) {
                option(id = 1500000378, text = "無駄", romaji = "むだ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_94.ogg")
                option(id = 1500000379, text = "従う", romaji = "したがう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_95.ogg")
                option(id = 1500000380, text = "認める", romaji = "したためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_88.ogg")
            }
            challenge(id = 560000191, lessonId = 13011, type = ChallengeType.SELECT, question = "Which word means 'to obey'?", orderIndex = 15) {
                option(id = 1500000381, text = "失う", romaji = "うしなう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_89.ogg")
                option(id = 1500000382, text = "従う", romaji = "したがう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_95.ogg")
                option(id = 1500000383, text = "認める", romaji = "したためる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_88.ogg")
            }
            challenge(id = 560000192, lessonId = 13012, type = ChallengeType.INTRO, question = "without", orderIndex = 0) {
                option(id = 1500000384, text = "無し", romaji = "なし", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_96.ogg")
            }
            challenge(id = 560000193, lessonId = 13012, type = ChallengeType.INTRO, question = "this evening", orderIndex = 1) {
                option(id = 1500000385, text = "今夜", romaji = "こんや", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_97.ogg")
            }
            challenge(id = 560000194, lessonId = 13012, type = ChallengeType.INTRO, question = "happiness", orderIndex = 2) {
                option(id = 1500000386, text = "幸福", romaji = "こうふく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_98.ogg")
            }
            challenge(id = 560000195, lessonId = 13012, type = ChallengeType.INTRO, question = "to concern", orderIndex = 3) {
                option(id = 1500000387, text = "関する", romaji = "かんする", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_99.ogg")
            }
            challenge(id = 560000196, lessonId = 13012, type = ChallengeType.INTRO, question = "to notice", orderIndex = 4) {
                option(id = 1500000388, text = "気付く", romaji = "きづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_100.ogg")
            }
            challenge(id = 560000197, lessonId = 13012, type = ChallengeType.INTRO, question = "class", orderIndex = 5) {
                option(id = 1500000389, text = "クラス", romaji = "くらす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_101.ogg")
            }
            challenge(id = 560000198, lessonId = 13012, type = ChallengeType.INTRO, question = "to spend", orderIndex = 6) {
                option(id = 1500000390, text = "過ごす", romaji = "すごす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_102.ogg")
            }
            challenge(id = 560000199, lessonId = 13012, type = ChallengeType.INTRO, question = "lesson", orderIndex = 7) {
                option(id = 1500000391, text = "授業", romaji = "じゅぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_103.ogg")
            }
            challenge(id = 560000200, lessonId = 13012, type = ChallengeType.SELECT, question = "Which word means 'without'?", orderIndex = 8) {
                option(id = 1500000392, text = "無し", romaji = "なし", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_96.ogg")
                option(id = 1500000393, text = "今夜", romaji = "こんや", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_97.ogg")
                option(id = 1500000394, text = "幸福", romaji = "こうふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_98.ogg")
            }
            challenge(id = 560000201, lessonId = 13012, type = ChallengeType.SELECT, question = "Which word means 'this evening'?", orderIndex = 9) {
                option(id = 1500000395, text = "幸福", romaji = "こうふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_98.ogg")
                option(id = 1500000396, text = "今夜", romaji = "こんや", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_97.ogg")
                option(id = 1500000397, text = "関する", romaji = "かんする", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_99.ogg")
            }
            challenge(id = 560000202, lessonId = 13012, type = ChallengeType.SELECT, question = "Which word means 'happiness'?", orderIndex = 10) {
                option(id = 1500000398, text = "気付く", romaji = "きづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_100.ogg")
                option(id = 1500000399, text = "関する", romaji = "かんする", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_99.ogg")
                option(id = 1500000400, text = "幸福", romaji = "こうふく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_98.ogg")
            }
            challenge(id = 560000203, lessonId = 13012, type = ChallengeType.SELECT, question = "Which word means 'to concern'?", orderIndex = 11) {
                option(id = 1500000401, text = "関する", romaji = "かんする", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_99.ogg")
                option(id = 1500000402, text = "クラス", romaji = "くらす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_101.ogg")
                option(id = 1500000403, text = "気付く", romaji = "きづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_100.ogg")
            }
            challenge(id = 560000204, lessonId = 13012, type = ChallengeType.SELECT, question = "Which word means 'to notice'?", orderIndex = 12) {
                option(id = 1500000404, text = "クラス", romaji = "くらす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_101.ogg")
                option(id = 1500000405, text = "気付く", romaji = "きづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_100.ogg")
                option(id = 1500000406, text = "過ごす", romaji = "すごす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_102.ogg")
            }
            challenge(id = 560000205, lessonId = 13012, type = ChallengeType.SELECT, question = "Which word means 'class'?", orderIndex = 13) {
                option(id = 1500000407, text = "授業", romaji = "じゅぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_103.ogg")
                option(id = 1500000408, text = "過ごす", romaji = "すごす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_102.ogg")
                option(id = 1500000409, text = "クラス", romaji = "くらす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_101.ogg")
            }
            challenge(id = 560000206, lessonId = 13012, type = ChallengeType.SELECT, question = "Which word means 'to spend'?", orderIndex = 14) {
                option(id = 1500000410, text = "過ごす", romaji = "すごす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_102.ogg")
                option(id = 1500000411, text = "授業", romaji = "じゅぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_103.ogg")
                option(id = 1500000412, text = "無し", romaji = "なし", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_96.ogg")
            }
            challenge(id = 560000207, lessonId = 13012, type = ChallengeType.SELECT, question = "Which word means 'lesson'?", orderIndex = 15) {
                option(id = 1500000413, text = "今夜", romaji = "こんや", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_97.ogg")
                option(id = 1500000414, text = "授業", romaji = "じゅぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_103.ogg")
                option(id = 1500000415, text = "無し", romaji = "なし", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_96.ogg")
            }
            challenge(id = 560000208, lessonId = 13013, type = ChallengeType.INTRO, question = "advice", orderIndex = 0) {
                option(id = 1500000416, text = "忠告", romaji = "ちゅうこく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_104.ogg")
            }
            challenge(id = 560000209, lessonId = 13013, type = ChallengeType.INTRO, question = "use", orderIndex = 1) {
                option(id = 1500000417, text = "利用", romaji = "りよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_105.ogg")
            }
            challenge(id = 560000210, lessonId = 13013, type = ChallengeType.INTRO, question = "Earth", orderIndex = 2) {
                option(id = 1500000418, text = "地球", romaji = "ちきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_106.ogg")
            }
            challenge(id = 560000211, lessonId = 13013, type = ChallengeType.INTRO, question = "to desire", orderIndex = 3) {
                option(id = 1500000419, text = "願う", romaji = "ねがう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_107.ogg")
            }
            challenge(id = 560000212, lessonId = 13013, type = ChallengeType.INTRO, question = "interest", orderIndex = 4) {
                option(id = 1500000420, text = "興味", romaji = "きょうみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_108.ogg")
            }
            challenge(id = 560000213, lessonId = 13013, type = ChallengeType.INTRO, question = "going out", orderIndex = 5) {
                option(id = 1500000421, text = "外出", romaji = "がいしゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_109.ogg")
            }
            challenge(id = 560000214, lessonId = 13013, type = ChallengeType.INTRO, question = "passing", orderIndex = 6) {
                option(id = 1500000422, text = "合格", romaji = "ごうかく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_110.ogg")
            }
            challenge(id = 560000215, lessonId = 13013, type = ChallengeType.INTRO, question = "care", orderIndex = 7) {
                option(id = 1500000423, text = "世話", romaji = "せわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_111.ogg")
            }
            challenge(id = 560000216, lessonId = 13013, type = ChallengeType.SELECT, question = "Which word means 'advice'?", orderIndex = 8) {
                option(id = 1500000424, text = "忠告", romaji = "ちゅうこく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_104.ogg")
                option(id = 1500000425, text = "利用", romaji = "りよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_105.ogg")
                option(id = 1500000426, text = "地球", romaji = "ちきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_106.ogg")
            }
            challenge(id = 560000217, lessonId = 13013, type = ChallengeType.SELECT, question = "Which word means 'use'?", orderIndex = 9) {
                option(id = 1500000427, text = "地球", romaji = "ちきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_106.ogg")
                option(id = 1500000428, text = "利用", romaji = "りよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_105.ogg")
                option(id = 1500000429, text = "願う", romaji = "ねがう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_107.ogg")
            }
            challenge(id = 560000218, lessonId = 13013, type = ChallengeType.SELECT, question = "Which word means 'Earth'?", orderIndex = 10) {
                option(id = 1500000430, text = "興味", romaji = "きょうみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_108.ogg")
                option(id = 1500000431, text = "願う", romaji = "ねがう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_107.ogg")
                option(id = 1500000432, text = "地球", romaji = "ちきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_106.ogg")
            }
            challenge(id = 560000219, lessonId = 13013, type = ChallengeType.SELECT, question = "Which word means 'to desire'?", orderIndex = 11) {
                option(id = 1500000433, text = "願う", romaji = "ねがう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_107.ogg")
                option(id = 1500000434, text = "外出", romaji = "がいしゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_109.ogg")
                option(id = 1500000435, text = "興味", romaji = "きょうみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_108.ogg")
            }
            challenge(id = 560000220, lessonId = 13013, type = ChallengeType.SELECT, question = "Which word means 'interest'?", orderIndex = 12) {
                option(id = 1500000436, text = "合格", romaji = "ごうかく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_110.ogg")
                option(id = 1500000437, text = "興味", romaji = "きょうみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_108.ogg")
                option(id = 1500000438, text = "外出", romaji = "がいしゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_109.ogg")
            }
            challenge(id = 560000221, lessonId = 13013, type = ChallengeType.SELECT, question = "Which word means 'going out'?", orderIndex = 13) {
                option(id = 1500000439, text = "世話", romaji = "せわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_111.ogg")
                option(id = 1500000440, text = "合格", romaji = "ごうかく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_110.ogg")
                option(id = 1500000441, text = "外出", romaji = "がいしゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_109.ogg")
            }
            challenge(id = 560000222, lessonId = 13013, type = ChallengeType.SELECT, question = "Which word means 'passing'?", orderIndex = 14) {
                option(id = 1500000442, text = "合格", romaji = "ごうかく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_110.ogg")
                option(id = 1500000443, text = "世話", romaji = "せわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_111.ogg")
                option(id = 1500000444, text = "忠告", romaji = "ちゅうこく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_104.ogg")
            }
            challenge(id = 560000223, lessonId = 13013, type = ChallengeType.SELECT, question = "Which word means 'care'?", orderIndex = 15) {
                option(id = 1500000445, text = "利用", romaji = "りよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_105.ogg")
                option(id = 1500000446, text = "世話", romaji = "せわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_111.ogg")
                option(id = 1500000447, text = "忠告", romaji = "ちゅうこく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_104.ogg")
            }
            challenge(id = 560000224, lessonId = 13014, type = ChallengeType.INTRO, question = "baby", orderIndex = 0) {
                option(id = 1500000448, text = "赤ん坊", romaji = "あかんぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_112.ogg")
            }
            challenge(id = 560000225, lessonId = 13014, type = ChallengeType.INTRO, question = "each other", orderIndex = 1) {
                option(id = 1500000449, text = "互い", romaji = "たがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_113.ogg")
            }
            challenge(id = 560000226, lessonId = 13014, type = ChallengeType.INTRO, question = "wonderful", orderIndex = 2) {
                option(id = 1500000450, text = "素晴らしい", romaji = "すばらしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_114.ogg")
            }
            challenge(id = 560000227, lessonId = 13014, type = ChallengeType.INTRO, question = "reality", orderIndex = 3) {
                option(id = 1500000451, text = "実際", romaji = "じっさい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_115.ogg")
            }
            challenge(id = 560000228, lessonId = 13014, type = ChallengeType.INTRO, question = "end", orderIndex = 4) {
                option(id = 1500000452, text = "最後", romaji = "さいご", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_116.ogg")
            }
            challenge(id = 560000229, lessonId = 13014, type = ChallengeType.INTRO, question = "mathematics", orderIndex = 5) {
                option(id = 1500000453, text = "数学", romaji = "すうがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_117.ogg")
            }
            challenge(id = 560000230, lessonId = 13014, type = ChallengeType.INTRO, question = "approval", orderIndex = 6) {
                option(id = 1500000454, text = "賛成", romaji = "さんせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_118.ogg")
            }
            challenge(id = 560000231, lessonId = 13014, type = ChallengeType.INTRO, question = "tender", orderIndex = 7) {
                option(id = 1500000455, text = "優しい", romaji = "やさしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_119.ogg")
            }
            challenge(id = 560000232, lessonId = 13014, type = ChallengeType.SELECT, question = "Which word means 'baby'?", orderIndex = 8) {
                option(id = 1500000456, text = "赤ん坊", romaji = "あかんぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_112.ogg")
                option(id = 1500000457, text = "互い", romaji = "たがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_113.ogg")
                option(id = 1500000458, text = "素晴らしい", romaji = "すばらしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_114.ogg")
            }
            challenge(id = 560000233, lessonId = 13014, type = ChallengeType.SELECT, question = "Which word means 'each other'?", orderIndex = 9) {
                option(id = 1500000459, text = "実際", romaji = "じっさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_115.ogg")
                option(id = 1500000460, text = "互い", romaji = "たがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_113.ogg")
                option(id = 1500000461, text = "素晴らしい", romaji = "すばらしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_114.ogg")
            }
            challenge(id = 560000234, lessonId = 13014, type = ChallengeType.SELECT, question = "Which word means 'wonderful'?", orderIndex = 10) {
                option(id = 1500000462, text = "実際", romaji = "じっさい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_115.ogg")
                option(id = 1500000463, text = "最後", romaji = "さいご", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_116.ogg")
                option(id = 1500000464, text = "素晴らしい", romaji = "すばらしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_114.ogg")
            }
            challenge(id = 560000235, lessonId = 13014, type = ChallengeType.SELECT, question = "Which word means 'reality'?", orderIndex = 11) {
                option(id = 1500000465, text = "実際", romaji = "じっさい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_115.ogg")
                option(id = 1500000466, text = "数学", romaji = "すうがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_117.ogg")
                option(id = 1500000467, text = "最後", romaji = "さいご", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_116.ogg")
            }
            challenge(id = 560000236, lessonId = 13014, type = ChallengeType.SELECT, question = "Which word means 'end'?", orderIndex = 12) {
                option(id = 1500000468, text = "数学", romaji = "すうがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_117.ogg")
                option(id = 1500000469, text = "最後", romaji = "さいご", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_116.ogg")
                option(id = 1500000470, text = "賛成", romaji = "さんせい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_118.ogg")
            }
            challenge(id = 560000237, lessonId = 13014, type = ChallengeType.SELECT, question = "Which word means 'mathematics'?", orderIndex = 13) {
                option(id = 1500000471, text = "優しい", romaji = "やさしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_119.ogg")
                option(id = 1500000472, text = "賛成", romaji = "さんせい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_118.ogg")
                option(id = 1500000473, text = "数学", romaji = "すうがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_117.ogg")
            }
            challenge(id = 560000238, lessonId = 13014, type = ChallengeType.SELECT, question = "Which word means 'approval'?", orderIndex = 14) {
                option(id = 1500000474, text = "賛成", romaji = "さんせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_118.ogg")
                option(id = 1500000475, text = "優しい", romaji = "やさしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_119.ogg")
                option(id = 1500000476, text = "赤ん坊", romaji = "あかんぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_112.ogg")
            }
            challenge(id = 560000239, lessonId = 13014, type = ChallengeType.SELECT, question = "Which word means 'tender'?", orderIndex = 15) {
                option(id = 1500000477, text = "互い", romaji = "たがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_113.ogg")
                option(id = 1500000478, text = "優しい", romaji = "やさしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_119.ogg")
                option(id = 1500000479, text = "赤ん坊", romaji = "あかんぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_112.ogg")
            }
            challenge(id = 560000240, lessonId = 13015, type = ChallengeType.INTRO, question = "to be involved", orderIndex = 0) {
                option(id = 1500000480, text = "関わる", romaji = "かかわる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_120.ogg")
            }
            challenge(id = 560000241, lessonId = 13015, type = ChallengeType.INTRO, question = "one day", orderIndex = 1) {
                option(id = 1500000481, text = "一日", romaji = "いちにち", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_121.ogg")
            }
            challenge(id = 560000242, lessonId = 13015, type = ChallengeType.INTRO, question = "before", orderIndex = 2) {
                option(id = 1500000482, text = "以前", romaji = "いぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_122.ogg")
            }
            challenge(id = 560000243, lessonId = 13015, type = ChallengeType.INTRO, question = "lunch", orderIndex = 3) {
                option(id = 1500000483, text = "昼食", romaji = "ちゅうしょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_123.ogg")
            }
            challenge(id = 560000244, lessonId = 13015, type = ChallengeType.INTRO, question = "hat", orderIndex = 4) {
                option(id = 1500000484, text = "帽子", romaji = "ぼうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_124.ogg")
            }
            challenge(id = 560000245, lessonId = 13015, type = ChallengeType.INTRO, question = "to be mistaken", orderIndex = 5) {
                option(id = 1500000485, text = "間違う", romaji = "まちがう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_125.ogg")
            }
            challenge(id = 560000246, lessonId = 13015, type = ChallengeType.INTRO, question = "to learn", orderIndex = 6) {
                option(id = 1500000486, text = "学ぶ", romaji = "まなぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_126.ogg")
            }
            challenge(id = 560000247, lessonId = 13015, type = ChallengeType.INTRO, question = "experience", orderIndex = 7) {
                option(id = 1500000487, text = "経験", romaji = "けいけん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_127.ogg")
            }
            challenge(id = 560000248, lessonId = 13015, type = ChallengeType.SELECT, question = "Which word means 'to be involved'?", orderIndex = 8) {
                option(id = 1500000488, text = "関わる", romaji = "かかわる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_120.ogg")
                option(id = 1500000489, text = "一日", romaji = "いちにち", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_121.ogg")
                option(id = 1500000490, text = "以前", romaji = "いぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_122.ogg")
            }
            challenge(id = 560000249, lessonId = 13015, type = ChallengeType.SELECT, question = "Which word means 'one day'?", orderIndex = 9) {
                option(id = 1500000491, text = "以前", romaji = "いぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_122.ogg")
                option(id = 1500000492, text = "一日", romaji = "いちにち", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_121.ogg")
                option(id = 1500000493, text = "昼食", romaji = "ちゅうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_123.ogg")
            }
            challenge(id = 560000250, lessonId = 13015, type = ChallengeType.SELECT, question = "Which word means 'before'?", orderIndex = 10) {
                option(id = 1500000494, text = "帽子", romaji = "ぼうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_124.ogg")
                option(id = 1500000495, text = "昼食", romaji = "ちゅうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_123.ogg")
                option(id = 1500000496, text = "以前", romaji = "いぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_122.ogg")
            }
            challenge(id = 560000251, lessonId = 13015, type = ChallengeType.SELECT, question = "Which word means 'lunch'?", orderIndex = 11) {
                option(id = 1500000497, text = "昼食", romaji = "ちゅうしょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_123.ogg")
                option(id = 1500000498, text = "帽子", romaji = "ぼうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_124.ogg")
                option(id = 1500000499, text = "間違う", romaji = "まちがう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_125.ogg")
            }
            challenge(id = 560000252, lessonId = 13015, type = ChallengeType.SELECT, question = "Which word means 'hat'?", orderIndex = 12) {
                option(id = 1500000500, text = "学ぶ", romaji = "まなぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_126.ogg")
                option(id = 1500000501, text = "帽子", romaji = "ぼうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_124.ogg")
                option(id = 1500000502, text = "間違う", romaji = "まちがう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_125.ogg")
            }
            challenge(id = 560000253, lessonId = 13015, type = ChallengeType.SELECT, question = "Which word means 'to be mistaken'?", orderIndex = 13) {
                option(id = 1500000503, text = "学ぶ", romaji = "まなぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_126.ogg")
                option(id = 1500000504, text = "経験", romaji = "けいけん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_127.ogg")
                option(id = 1500000505, text = "間違う", romaji = "まちがう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_125.ogg")
            }
            challenge(id = 560000254, lessonId = 13015, type = ChallengeType.SELECT, question = "Which word means 'to learn'?", orderIndex = 14) {
                option(id = 1500000506, text = "学ぶ", romaji = "まなぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_126.ogg")
                option(id = 1500000507, text = "経験", romaji = "けいけん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_127.ogg")
                option(id = 1500000508, text = "関わる", romaji = "かかわる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_120.ogg")
            }
            challenge(id = 560000255, lessonId = 13015, type = ChallengeType.SELECT, question = "Which word means 'experience'?", orderIndex = 15) {
                option(id = 1500000509, text = "一日", romaji = "いちにち", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_121.ogg")
                option(id = 1500000510, text = "経験", romaji = "けいけん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_127.ogg")
                option(id = 1500000511, text = "関わる", romaji = "かかわる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_120.ogg")
            }
            challenge(id = 560000256, lessonId = 13016, type = ChallengeType.INTRO, question = "normal", orderIndex = 0) {
                option(id = 1500000512, text = "普通", romaji = "ふつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_128.ogg")
            }
            challenge(id = 560000257, lessonId = 13016, type = ChallengeType.INTRO, question = "one sun", orderIndex = 1) {
                option(id = 1500000513, text = "一寸", romaji = "いっすん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_129.ogg")
            }
            challenge(id = 560000258, lessonId = 13016, type = ChallengeType.INTRO, question = "returning home", orderIndex = 2) {
                option(id = 1500000514, text = "帰宅", romaji = "きたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_130.ogg")
            }
            challenge(id = 560000259, lessonId = 13016, type = ChallengeType.INTRO, question = "birth", orderIndex = 3) {
                option(id = 1500000515, text = "誕生", romaji = "たんじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_131.ogg")
            }
            challenge(id = 560000260, lessonId = 13016, type = ChallengeType.INTRO, question = "to visit", orderIndex = 4) {
                option(id = 1500000516, text = "訪れる", romaji = "おとずれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_132.ogg")
            }
            challenge(id = 560000261, lessonId = 13016, type = ChallengeType.INTRO, question = "the present", orderIndex = 5) {
                option(id = 1500000517, text = "現在", romaji = "げんざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_133.ogg")
            }
            challenge(id = 560000262, lessonId = 13016, type = ChallengeType.INTRO, question = "education", orderIndex = 6) {
                option(id = 1500000518, text = "教育", romaji = "きょういく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_134.ogg")
            }
            challenge(id = 560000263, lessonId = 13016, type = ChallengeType.INTRO, question = "demand", orderIndex = 7) {
                option(id = 1500000519, text = "要求", romaji = "ようきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_135.ogg")
            }
            challenge(id = 560000264, lessonId = 13016, type = ChallengeType.SELECT, question = "Which word means 'normal'?", orderIndex = 8) {
                option(id = 1500000520, text = "普通", romaji = "ふつう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_128.ogg")
                option(id = 1500000521, text = "一寸", romaji = "いっすん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_129.ogg")
                option(id = 1500000522, text = "帰宅", romaji = "きたく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_130.ogg")
            }
            challenge(id = 560000265, lessonId = 13016, type = ChallengeType.SELECT, question = "Which word means 'one sun'?", orderIndex = 9) {
                option(id = 1500000523, text = "帰宅", romaji = "きたく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_130.ogg")
                option(id = 1500000524, text = "一寸", romaji = "いっすん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_129.ogg")
                option(id = 1500000525, text = "誕生", romaji = "たんじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_131.ogg")
            }
            challenge(id = 560000266, lessonId = 13016, type = ChallengeType.SELECT, question = "Which word means 'returning home'?", orderIndex = 10) {
                option(id = 1500000526, text = "訪れる", romaji = "おとずれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_132.ogg")
                option(id = 1500000527, text = "誕生", romaji = "たんじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_131.ogg")
                option(id = 1500000528, text = "帰宅", romaji = "きたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_130.ogg")
            }
            challenge(id = 560000267, lessonId = 13016, type = ChallengeType.SELECT, question = "Which word means 'birth'?", orderIndex = 11) {
                option(id = 1500000529, text = "誕生", romaji = "たんじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_131.ogg")
                option(id = 1500000530, text = "現在", romaji = "げんざい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_133.ogg")
                option(id = 1500000531, text = "訪れる", romaji = "おとずれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_132.ogg")
            }
            challenge(id = 560000268, lessonId = 13016, type = ChallengeType.SELECT, question = "Which word means 'to visit'?", orderIndex = 12) {
                option(id = 1500000532, text = "教育", romaji = "きょういく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_134.ogg")
                option(id = 1500000533, text = "訪れる", romaji = "おとずれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_132.ogg")
                option(id = 1500000534, text = "現在", romaji = "げんざい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_133.ogg")
            }
            challenge(id = 560000269, lessonId = 13016, type = ChallengeType.SELECT, question = "Which word means 'the present'?", orderIndex = 13) {
                option(id = 1500000535, text = "教育", romaji = "きょういく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_134.ogg")
                option(id = 1500000536, text = "要求", romaji = "ようきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_135.ogg")
                option(id = 1500000537, text = "現在", romaji = "げんざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_133.ogg")
            }
            challenge(id = 560000270, lessonId = 13016, type = ChallengeType.SELECT, question = "Which word means 'education'?", orderIndex = 14) {
                option(id = 1500000538, text = "教育", romaji = "きょういく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_134.ogg")
                option(id = 1500000539, text = "普通", romaji = "ふつう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_128.ogg")
                option(id = 1500000540, text = "要求", romaji = "ようきゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_135.ogg")
            }
            challenge(id = 560000271, lessonId = 13016, type = ChallengeType.SELECT, question = "Which word means 'demand'?", orderIndex = 15) {
                option(id = 1500000541, text = "一寸", romaji = "いっすん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_129.ogg")
                option(id = 1500000542, text = "要求", romaji = "ようきゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_135.ogg")
                option(id = 1500000543, text = "普通", romaji = "ふつう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_128.ogg")
            }
            challenge(id = 560000272, lessonId = 13017, type = ChallengeType.INTRO, question = "exercise", orderIndex = 0) {
                option(id = 1500000544, text = "運動", romaji = "うんどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_136.ogg")
            }
            challenge(id = 560000273, lessonId = 13017, type = ChallengeType.INTRO, question = "speech", orderIndex = 1) {
                option(id = 1500000545, text = "演説", romaji = "えんぜつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_137.ogg")
            }
            challenge(id = 560000274, lessonId = 13017, type = ChallengeType.INTRO, question = "breakfast", orderIndex = 2) {
                option(id = 1500000546, text = "朝食", romaji = "ちょうしょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_138.ogg")
            }
            challenge(id = 560000275, lessonId = 13017, type = ChallengeType.INTRO, question = "on the way", orderIndex = 3) {
                option(id = 1500000547, text = "途中", romaji = "とちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_139.ogg")
            }
            challenge(id = 560000276, lessonId = 13017, type = ChallengeType.INTRO, question = "determination", orderIndex = 4) {
                option(id = 1500000548, text = "決心", romaji = "けっしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_140.ogg")
            }
            challenge(id = 560000277, lessonId = 13017, type = ChallengeType.INTRO, question = "economy", orderIndex = 5) {
                option(id = 1500000549, text = "経済", romaji = "けいざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_141.ogg")
            }
            challenge(id = 560000278, lessonId = 13017, type = ChallengeType.INTRO, question = "difficulty", orderIndex = 6) {
                option(id = 1500000550, text = "困難", romaji = "こんなん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_142.ogg")
            }
            challenge(id = 560000279, lessonId = 13017, type = ChallengeType.INTRO, question = "respect", orderIndex = 7) {
                option(id = 1500000551, text = "尊敬", romaji = "そんけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_143.ogg")
            }
            challenge(id = 560000280, lessonId = 13017, type = ChallengeType.SELECT, question = "Which word means 'exercise'?", orderIndex = 8) {
                option(id = 1500000552, text = "運動", romaji = "うんどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_136.ogg")
                option(id = 1500000553, text = "朝食", romaji = "ちょうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_138.ogg")
                option(id = 1500000554, text = "演説", romaji = "えんぜつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_137.ogg")
            }
            challenge(id = 560000281, lessonId = 13017, type = ChallengeType.SELECT, question = "Which word means 'speech'?", orderIndex = 9) {
                option(id = 1500000555, text = "朝食", romaji = "ちょうしょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_138.ogg")
                option(id = 1500000556, text = "演説", romaji = "えんぜつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_137.ogg")
                option(id = 1500000557, text = "途中", romaji = "とちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_139.ogg")
            }
            challenge(id = 560000282, lessonId = 13017, type = ChallengeType.SELECT, question = "Which word means 'breakfast'?", orderIndex = 10) {
                option(id = 1500000558, text = "決心", romaji = "けっしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_140.ogg")
                option(id = 1500000559, text = "途中", romaji = "とちゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_139.ogg")
                option(id = 1500000560, text = "朝食", romaji = "ちょうしょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_138.ogg")
            }
            challenge(id = 560000283, lessonId = 13017, type = ChallengeType.SELECT, question = "Which word means 'on the way'?", orderIndex = 11) {
                option(id = 1500000561, text = "途中", romaji = "とちゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_139.ogg")
                option(id = 1500000562, text = "決心", romaji = "けっしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_140.ogg")
                option(id = 1500000563, text = "経済", romaji = "けいざい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_141.ogg")
            }
            challenge(id = 560000284, lessonId = 13017, type = ChallengeType.SELECT, question = "Which word means 'determination'?", orderIndex = 12) {
                option(id = 1500000564, text = "困難", romaji = "こんなん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_142.ogg")
                option(id = 1500000565, text = "決心", romaji = "けっしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_140.ogg")
                option(id = 1500000566, text = "経済", romaji = "けいざい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_141.ogg")
            }
            challenge(id = 560000285, lessonId = 13017, type = ChallengeType.SELECT, question = "Which word means 'economy'?", orderIndex = 13) {
                option(id = 1500000567, text = "困難", romaji = "こんなん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_142.ogg")
                option(id = 1500000568, text = "尊敬", romaji = "そんけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_143.ogg")
                option(id = 1500000569, text = "経済", romaji = "けいざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_141.ogg")
            }
            challenge(id = 560000286, lessonId = 13017, type = ChallengeType.SELECT, question = "Which word means 'difficulty'?", orderIndex = 14) {
                option(id = 1500000570, text = "困難", romaji = "こんなん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_142.ogg")
                option(id = 1500000571, text = "尊敬", romaji = "そんけい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_143.ogg")
                option(id = 1500000572, text = "運動", romaji = "うんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_136.ogg")
            }
            challenge(id = 560000287, lessonId = 13017, type = ChallengeType.SELECT, question = "Which word means 'respect'?", orderIndex = 15) {
                option(id = 1500000573, text = "演説", romaji = "えんぜつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_137.ogg")
                option(id = 1500000574, text = "尊敬", romaji = "そんけい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_143.ogg")
                option(id = 1500000575, text = "運動", romaji = "うんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_136.ogg")
            }
            challenge(id = 560000288, lessonId = 13018, type = ChallengeType.INTRO, question = "to steal", orderIndex = 0) {
                option(id = 1500000576, text = "盗む", romaji = "ぬすむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_144.ogg")
            }
            challenge(id = 560000289, lessonId = 13018, type = ChallengeType.INTRO, question = "poor", orderIndex = 1) {
                option(id = 1500000577, text = "貧しい", romaji = "まずしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_145.ogg")
            }
            challenge(id = 560000290, lessonId = 13018, type = ChallengeType.INTRO, question = "president", orderIndex = 2) {
                option(id = 1500000578, text = "大統領", romaji = "だいとうりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_146.ogg")
            }
            challenge(id = 560000291, lessonId = 13018, type = ChallengeType.INTRO, question = "insufficiency", orderIndex = 3) {
                option(id = 1500000579, text = "不足", romaji = "ふそく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_147.ogg")
            }
            challenge(id = 560000292, lessonId = 13018, type = ChallengeType.INTRO, question = "future", orderIndex = 4) {
                option(id = 1500000580, text = "将来", romaji = "しょうらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_148.ogg")
            }
            challenge(id = 560000293, lessonId = 13018, type = ChallengeType.INTRO, question = "old person", orderIndex = 5) {
                option(id = 1500000581, text = "老人", romaji = "ろうじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_149.ogg")
            }
            challenge(id = 560000294, lessonId = 13018, type = ChallengeType.INTRO, question = "property", orderIndex = 6) {
                option(id = 1500000582, text = "財産", romaji = "ざいさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_150.ogg")
            }
            challenge(id = 560000295, lessonId = 13018, type = ChallengeType.INTRO, question = "bank", orderIndex = 7) {
                option(id = 1500000583, text = "銀行", romaji = "ぎんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_151.ogg")
            }
            challenge(id = 560000296, lessonId = 13018, type = ChallengeType.SELECT, question = "Which word means 'to steal'?", orderIndex = 8) {
                option(id = 1500000584, text = "盗む", romaji = "ぬすむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_144.ogg")
                option(id = 1500000585, text = "大統領", romaji = "だいとうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_146.ogg")
                option(id = 1500000586, text = "貧しい", romaji = "まずしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_145.ogg")
            }
            challenge(id = 560000297, lessonId = 13018, type = ChallengeType.SELECT, question = "Which word means 'poor'?", orderIndex = 9) {
                option(id = 1500000587, text = "不足", romaji = "ふそく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_147.ogg")
                option(id = 1500000588, text = "貧しい", romaji = "まずしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_145.ogg")
                option(id = 1500000589, text = "大統領", romaji = "だいとうりょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_146.ogg")
            }
            challenge(id = 560000298, lessonId = 13018, type = ChallengeType.SELECT, question = "Which word means 'president'?", orderIndex = 10) {
                option(id = 1500000590, text = "不足", romaji = "ふそく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_147.ogg")
                option(id = 1500000591, text = "将来", romaji = "しょうらい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_148.ogg")
                option(id = 1500000592, text = "大統領", romaji = "だいとうりょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_146.ogg")
            }
            challenge(id = 560000299, lessonId = 13018, type = ChallengeType.SELECT, question = "Which word means 'insufficiency'?", orderIndex = 11) {
                option(id = 1500000593, text = "不足", romaji = "ふそく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_147.ogg")
                option(id = 1500000594, text = "将来", romaji = "しょうらい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_148.ogg")
                option(id = 1500000595, text = "老人", romaji = "ろうじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_149.ogg")
            }
            challenge(id = 560000300, lessonId = 13018, type = ChallengeType.SELECT, question = "Which word means 'future'?", orderIndex = 12) {
                option(id = 1500000596, text = "老人", romaji = "ろうじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_149.ogg")
                option(id = 1500000597, text = "将来", romaji = "しょうらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_148.ogg")
                option(id = 1500000598, text = "財産", romaji = "ざいさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_150.ogg")
            }
            challenge(id = 560000301, lessonId = 13018, type = ChallengeType.SELECT, question = "Which word means 'old person'?", orderIndex = 13) {
                option(id = 1500000599, text = "財産", romaji = "ざいさん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_150.ogg")
                option(id = 1500000600, text = "銀行", romaji = "ぎんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_151.ogg")
                option(id = 1500000601, text = "老人", romaji = "ろうじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_149.ogg")
            }
            challenge(id = 560000302, lessonId = 13018, type = ChallengeType.SELECT, question = "Which word means 'property'?", orderIndex = 14) {
                option(id = 1500000602, text = "財産", romaji = "ざいさん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_150.ogg")
                option(id = 1500000603, text = "盗む", romaji = "ぬすむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_144.ogg")
                option(id = 1500000604, text = "銀行", romaji = "ぎんこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_151.ogg")
            }
            challenge(id = 560000303, lessonId = 13018, type = ChallengeType.SELECT, question = "Which word means 'bank'?", orderIndex = 15) {
                option(id = 1500000605, text = "盗む", romaji = "ぬすむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_144.ogg")
                option(id = 1500000606, text = "銀行", romaji = "ぎんこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_151.ogg")
                option(id = 1500000607, text = "貧しい", romaji = "まずしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_145.ogg")
            }
            challenge(id = 560000304, lessonId = 13019, type = ChallengeType.INTRO, question = "happy", orderIndex = 0) {
                option(id = 1500000608, text = "嬉しい", romaji = "うれしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_152.ogg")
            }
            challenge(id = 560000305, lessonId = 13019, type = ChallengeType.INTRO, question = "to raise", orderIndex = 1) {
                option(id = 1500000609, text = "起こす", romaji = "おこす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_153.ogg")
            }
            challenge(id = 560000306, lessonId = 13019, type = ChallengeType.INTRO, question = "counter for months", orderIndex = 2) {
                option(id = 1500000610, text = "箇月", romaji = "かげつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_154.ogg")
            }
            challenge(id = 560000307, lessonId = 13019, type = ChallengeType.INTRO, question = "companion", orderIndex = 3) {
                option(id = 1500000611, text = "相手", romaji = "あいて", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_155.ogg")
            }
            challenge(id = 560000308, lessonId = 13019, type = ChallengeType.INTRO, question = "shopping", orderIndex = 4) {
                option(id = 1500000612, text = "買い物", romaji = "かいもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_156.ogg")
            }
            challenge(id = 560000309, lessonId = 13019, type = ChallengeType.INTRO, question = "assistance", orderIndex = 5) {
                option(id = 1500000613, text = "援助", romaji = "えんじょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_157.ogg")
            }
            challenge(id = 560000310, lessonId = 13019, type = ChallengeType.INTRO, question = "coincidence", orderIndex = 6) {
                option(id = 1500000614, text = "偶然", romaji = "ぐうぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_158.ogg")
            }
            challenge(id = 560000311, lessonId = 13019, type = ChallengeType.INTRO, question = "automatic", orderIndex = 7) {
                option(id = 1500000615, text = "自動", romaji = "じどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_159.ogg")
            }
            challenge(id = 560000312, lessonId = 13019, type = ChallengeType.SELECT, question = "Which word means 'happy'?", orderIndex = 8) {
                option(id = 1500000616, text = "嬉しい", romaji = "うれしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_152.ogg")
                option(id = 1500000617, text = "箇月", romaji = "かげつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_154.ogg")
                option(id = 1500000618, text = "起こす", romaji = "おこす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_153.ogg")
            }
            challenge(id = 560000313, lessonId = 13019, type = ChallengeType.SELECT, question = "Which word means 'to raise'?", orderIndex = 9) {
                option(id = 1500000619, text = "相手", romaji = "あいて", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_155.ogg")
                option(id = 1500000620, text = "起こす", romaji = "おこす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_153.ogg")
                option(id = 1500000621, text = "箇月", romaji = "かげつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_154.ogg")
            }
            challenge(id = 560000314, lessonId = 13019, type = ChallengeType.SELECT, question = "Which word means 'counter for months'?", orderIndex = 10) {
                option(id = 1500000622, text = "相手", romaji = "あいて", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_155.ogg")
                option(id = 1500000623, text = "買い物", romaji = "かいもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_156.ogg")
                option(id = 1500000624, text = "箇月", romaji = "かげつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_154.ogg")
            }
            challenge(id = 560000315, lessonId = 13019, type = ChallengeType.SELECT, question = "Which word means 'companion'?", orderIndex = 11) {
                option(id = 1500000625, text = "相手", romaji = "あいて", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_155.ogg")
                option(id = 1500000626, text = "援助", romaji = "えんじょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_157.ogg")
                option(id = 1500000627, text = "買い物", romaji = "かいもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_156.ogg")
            }
            challenge(id = 560000316, lessonId = 13019, type = ChallengeType.SELECT, question = "Which word means 'shopping'?", orderIndex = 12) {
                option(id = 1500000628, text = "偶然", romaji = "ぐうぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_158.ogg")
                option(id = 1500000629, text = "買い物", romaji = "かいもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_156.ogg")
                option(id = 1500000630, text = "援助", romaji = "えんじょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_157.ogg")
            }
            challenge(id = 560000317, lessonId = 13019, type = ChallengeType.SELECT, question = "Which word means 'assistance'?", orderIndex = 13) {
                option(id = 1500000631, text = "偶然", romaji = "ぐうぜん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_158.ogg")
                option(id = 1500000632, text = "自動", romaji = "じどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_159.ogg")
                option(id = 1500000633, text = "援助", romaji = "えんじょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_157.ogg")
            }
            challenge(id = 560000318, lessonId = 13019, type = ChallengeType.SELECT, question = "Which word means 'coincidence'?", orderIndex = 14) {
                option(id = 1500000634, text = "偶然", romaji = "ぐうぜん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_158.ogg")
                option(id = 1500000635, text = "嬉しい", romaji = "うれしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_152.ogg")
                option(id = 1500000636, text = "自動", romaji = "じどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_159.ogg")
            }
            challenge(id = 560000319, lessonId = 13019, type = ChallengeType.SELECT, question = "Which word means 'automatic'?", orderIndex = 15) {
                option(id = 1500000637, text = "嬉しい", romaji = "うれしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_152.ogg")
                option(id = 1500000638, text = "自動", romaji = "じどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_159.ogg")
                option(id = 1500000639, text = "起こす", romaji = "おこす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_153.ogg")
            }
            challenge(id = 560000320, lessonId = 13020, type = ChallengeType.INTRO, question = "peace", orderIndex = 0) {
                option(id = 1500000640, text = "平和", romaji = "へいわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_160.ogg")
            }
            challenge(id = 560000321, lessonId = 13020, type = ChallengeType.INTRO, question = "execution", orderIndex = 1) {
                option(id = 1500000641, text = "実行", romaji = "じっこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_161.ogg")
            }
            challenge(id = 560000322, lessonId = 13020, type = ChallengeType.INTRO, question = "ability", orderIndex = 2) {
                option(id = 1500000642, text = "能力", romaji = "のうりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_162.ogg")
            }
            challenge(id = 560000323, lessonId = 13020, type = ChallengeType.INTRO, question = "food", orderIndex = 3) {
                option(id = 1500000643, text = "食べ物", romaji = "たべもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_163.ogg")
            }
            challenge(id = 560000324, lessonId = 13020, type = ChallengeType.INTRO, question = "enjoyment", orderIndex = 4) {
                option(id = 1500000644, text = "楽しみ", romaji = "たのしみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_164.ogg")
            }
            challenge(id = 560000325, lessonId = 13020, type = ChallengeType.INTRO, question = "violent", orderIndex = 5) {
                option(id = 1500000645, text = "激しい", romaji = "はげしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_165.ogg")
            }
            challenge(id = 560000326, lessonId = 13020, type = ChallengeType.INTRO, question = "to use up", orderIndex = 6) {
                option(id = 1500000646, text = "尽くす", romaji = "つくす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_166.ogg")
            }
            challenge(id = 560000327, lessonId = 13020, type = ChallengeType.INTRO, question = "hospital", orderIndex = 7) {
                option(id = 1500000647, text = "病院", romaji = "びょういん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_167.ogg")
            }
            challenge(id = 560000328, lessonId = 13020, type = ChallengeType.SELECT, question = "Which word means 'peace'?", orderIndex = 8) {
                option(id = 1500000648, text = "平和", romaji = "へいわ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_160.ogg")
                option(id = 1500000649, text = "実行", romaji = "じっこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_161.ogg")
                option(id = 1500000650, text = "能力", romaji = "のうりょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_162.ogg")
            }
            challenge(id = 560000329, lessonId = 13020, type = ChallengeType.SELECT, question = "Which word means 'execution'?", orderIndex = 9) {
                option(id = 1500000651, text = "能力", romaji = "のうりょく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_162.ogg")
                option(id = 1500000652, text = "実行", romaji = "じっこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_161.ogg")
                option(id = 1500000653, text = "食べ物", romaji = "たべもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_163.ogg")
            }
            challenge(id = 560000330, lessonId = 13020, type = ChallengeType.SELECT, question = "Which word means 'ability'?", orderIndex = 10) {
                option(id = 1500000654, text = "楽しみ", romaji = "たのしみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_164.ogg")
                option(id = 1500000655, text = "食べ物", romaji = "たべもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_163.ogg")
                option(id = 1500000656, text = "能力", romaji = "のうりょく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_162.ogg")
            }
            challenge(id = 560000331, lessonId = 13020, type = ChallengeType.SELECT, question = "Which word means 'food'?", orderIndex = 11) {
                option(id = 1500000657, text = "食べ物", romaji = "たべもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_163.ogg")
                option(id = 1500000658, text = "楽しみ", romaji = "たのしみ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_164.ogg")
                option(id = 1500000659, text = "激しい", romaji = "はげしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_165.ogg")
            }
            challenge(id = 560000332, lessonId = 13020, type = ChallengeType.SELECT, question = "Which word means 'enjoyment'?", orderIndex = 12) {
                option(id = 1500000660, text = "尽くす", romaji = "つくす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_166.ogg")
                option(id = 1500000661, text = "楽しみ", romaji = "たのしみ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_164.ogg")
                option(id = 1500000662, text = "激しい", romaji = "はげしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_165.ogg")
            }
            challenge(id = 560000333, lessonId = 13020, type = ChallengeType.SELECT, question = "Which word means 'violent'?", orderIndex = 13) {
                option(id = 1500000663, text = "尽くす", romaji = "つくす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_166.ogg")
                option(id = 1500000664, text = "病院", romaji = "びょういん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_167.ogg")
                option(id = 1500000665, text = "激しい", romaji = "はげしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_165.ogg")
            }
            challenge(id = 560000334, lessonId = 13020, type = ChallengeType.SELECT, question = "Which word means 'to use up'?", orderIndex = 14) {
                option(id = 1500000666, text = "尽くす", romaji = "つくす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_166.ogg")
                option(id = 1500000667, text = "平和", romaji = "へいわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_160.ogg")
                option(id = 1500000668, text = "病院", romaji = "びょういん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_167.ogg")
            }
            challenge(id = 560000335, lessonId = 13020, type = ChallengeType.SELECT, question = "Which word means 'hospital'?", orderIndex = 15) {
                option(id = 1500000669, text = "実行", romaji = "じっこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_161.ogg")
                option(id = 1500000670, text = "病院", romaji = "びょういん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_167.ogg")
                option(id = 1500000671, text = "平和", romaji = "へいわ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_160.ogg")
            }
            challenge(id = 560000336, lessonId = 13021, type = ChallengeType.INTRO, question = "assistance", orderIndex = 0) {
                option(id = 1500000672, text = "助け", romaji = "たすけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_168.ogg")
            }
            challenge(id = 560000337, lessonId = 13021, type = ChallengeType.INTRO, question = "labor", orderIndex = 1) {
                option(id = 1500000673, text = "労働", romaji = "ろうどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_169.ogg")
            }
            challenge(id = 560000338, lessonId = 13021, type = ChallengeType.SELECT, question = "Which word means 'assistance'?", orderIndex = 2) {
                option(id = 1500000674, text = "助け", romaji = "たすけ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_168.ogg")
                option(id = 1500000675, text = "労働", romaji = "ろうどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_169.ogg")
            }
            challenge(id = 560000339, lessonId = 13021, type = ChallengeType.SELECT, question = "Which word means 'labor'?", orderIndex = 3) {
                option(id = 1500000676, text = "助け", romaji = "たすけ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_168.ogg")
                option(id = 1500000677, text = "労働", romaji = "ろうどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_169.ogg")
            }
            challenge(id = 560000340, lessonId = 13022, type = ChallengeType.STORY, question = "What is rising interest in?", orderIndex = 0, passageId = 32000001) {
                option(id = 1500000678, text = "Environmental problems", correct = true)
                option(id = 1500000679, text = "Highway speed limits and tolls", correct = false)
                option(id = 1500000680, text = "City festivals", correct = false)
            }
            challenge(id = 560000341, lessonId = 13022, type = ChallengeType.STORY, question = "What pollutes city air?", orderIndex = 1, passageId = 32000001) {
                option(id = 1500000681, text = "Exhaust gas from traffic", correct = true)
                option(id = 1500000682, text = "Rain", correct = false)
                option(id = 1500000683, text = "Electric bicycles and scooters", correct = false)
            }
            challenge(id = 560000342, lessonId = 13022, type = ChallengeType.STORY, question = "Why must efforts continue?", orderIndex = 2, passageId = 32000001) {
                option(id = 1500000684, text = "For future generations", correct = true)
                option(id = 1500000685, text = "For tourists", correct = false)
                option(id = 1500000686, text = "For overseas manufacturing firms", correct = false)
            }
            challenge(id = 560000343, lessonId = 13022, type = ChallengeType.STORY, question = "What two things are important?", orderIndex = 3, passageId = 32000002) {
                option(id = 1500000687, text = "Diet and exercise", correct = true)
                option(id = 1500000688, text = "Money and time", correct = false)
                option(id = 1500000689, text = "Sleep and work", correct = false)
            }
            challenge(id = 560000344, lessonId = 13022, type = ChallengeType.STORY, question = "What food is described as good?", orderIndex = 4, passageId = 32000002) {
                option(id = 1500000690, text = "Vegetables and fish", correct = true)
                option(id = 1500000691, text = "Sweet desserts and soft drinks", correct = false)
                option(id = 1500000692, text = "Meat only", correct = false)
            }
            challenge(id = 560000345, lessonId = 13022, type = ChallengeType.STORY, question = "What is the secret to staying healthy?", orderIndex = 5, passageId = 32000002) {
                option(id = 1500000693, text = "Continuing good habits", correct = true)
                option(id = 1500000694, text = "Working longer hours each night", correct = false)
                option(id = 1500000695, text = "Eating less", correct = false)
            }
            challenge(id = 560000346, lessonId = 13022, type = ChallengeType.STORY, question = "Why is the library popular with students?", orderIndex = 6, passageId = 32000003) {
                option(id = 1500000696, text = "It is quiet for studying", correct = true)
                option(id = 1500000697, text = "It sells food", correct = false)
                option(id = 1500000698, text = "It is near a station", correct = false)
            }
            challenge(id = 560000347, lessonId = 13022, type = ChallengeType.STORY, question = "What can people do online?", orderIndex = 7, passageId = 32000003) {
                option(id = 1500000699, text = "Reserve books", correct = true)
                option(id = 1500000700, text = "Pay fines only", correct = false)
                option(id = 1500000701, text = "Borrow DVDs only", correct = false)
            }
            challenge(id = 560000348, lessonId = 13022, type = ChallengeType.STORY, question = "What events does the library hold?", orderIndex = 8, passageId = 32000003) {
                option(id = 1500000702, text = "Reading groups and lectures", correct = true)
                option(id = 1500000703, text = "Indoor sports tournaments and games", correct = false)
                option(id = 1500000704, text = "Film shoots", correct = false)
            }
            challenge(id = 560000349, lessonId = 13022, type = ChallengeType.STORY, question = "Why is cycling to work increasing?", orderIndex = 9, passageId = 32000004) {
                option(id = 1500000705, text = "It avoids traffic jams", correct = true)
                option(id = 1500000706, text = "It is cheaper than walking", correct = false)
                option(id = 1500000707, text = "The office requires it", correct = false)
            }
            challenge(id = 560000350, lessonId = 13022, type = ChallengeType.STORY, question = "What is a disadvantage of cycling?", orderIndex = 10, passageId = 32000004) {
                option(id = 1500000708, text = "Rainy days are inconvenient", correct = true)
                option(id = 1500000709, text = "There is nowhere to park", correct = false)
                option(id = 1500000710, text = "It is too slow", correct = false)
            }
            challenge(id = 560000351, lessonId = 13022, type = ChallengeType.STORY, question = "What do some companies do?", orderIndex = 11, passageId = 32000004) {
                option(id = 1500000711, text = "Provide parking and improve allowances", correct = true)
                option(id = 1500000712, text = "Ban bicycles", correct = false)
                option(id = 1500000713, text = "Rent bicycles to visiting tourists hourly", correct = false)
            }
            challenge(id = 560001000, lessonId = 13022, type = ChallengeType.SELECT, question = "Choose the contextual conditional for 'if you have time, let's talk'.", orderIndex = 12, heldOut = true, grammaticalFocus = "ja.conditional_nara", ruleText = "Context-based 'if it is the case that...' takes 〜なら: あるなら. あると marks automatic consequence, and あります is a statement.") {
                option(id = 1500002000, text = "あるなら", correct = true)
                option(id = 1500002001, text = "あると", correct = false, errorTag = "WRONG_FORM")
                option(id = 1500002002, text = "あります", correct = false, errorTag = "WRONG_REGISTER")
            }
            challenge(id = 560001001, lessonId = 13022, type = ChallengeType.SELECT, question = "Complete: '明日の天気は晴れだと ___。' ('I think tomorrow's weather will be sunny.')", orderIndex = 13, heldOut = true, grammaticalFocus = "ja.think", ruleText = "Stating your opinion politely uses 〜と思います: 思います. 思った is plain past, and 思いましょう means 'let's think'.") {
                option(id = 1500002004, text = "思います", correct = true)
                option(id = 1500002005, text = "思った", correct = false, errorTag = "WRONG_TENSE")
                option(id = 1500002006, text = "思いましょう", correct = false, errorTag = "WRONG_FORM")
            }
            passage(id = 32000001, title = "環境問題", body = "近年、環境問題への関心が高まっています。空気や水を汚すと、人の健康だけでなく、動物や植物の生活にも悪影響が出ます。都市では交通量が多く、排気ガスが問題になっています。一方で、市民がごみを分別したり、自転車を使ったりする小さな行動も大切です。将来の世代のために、自然を守る努力を続ける必要があります。一人ひとりの行動が、地球の未来を左右します。", orderIndex = 0, lessonId = 13022, audioSrc = "asset:///audio/ja/ja_n3_passage_32000001.ogg")
            passage(id = 32000002, title = "健康的な生活", body = "健康な生活を送るためには、食事と運動の両方が大切だと思います。野菜や魚を中心とした食事は体に良いとされています。また、毎日少し歩く習慣も、病気を予防する効果があります。忙しい人でも、階段を使うなど、生活の中で工夫できます。良い習慣を続けることが、長く元気でいる秘訣だと思います。規則正しい生活は、仕事や勉強の効率も高めてくれます。", orderIndex = 1, lessonId = 13022, audioSrc = "asset:///audio/ja/ja_n3_passage_32000002.ogg")
            passage(id = 32000003, title = "図書館の利用", body = "町の図書館は、静かに勉強できる場所として学生に人気があります。閲覧室の席は朝から埋まってしまうことも少なくありません。最近は、インターネットで本を予約し、窓口で受け取る人も増えました。図書館では、読書会や講演会などの行事も開かれています。地域の人たちが集まり、学ぶ機会として大切な役割を果たしています。", orderIndex = 2, lessonId = 13022, audioSrc = "asset:///audio/ja/ja_n3_passage_32000003.ogg")
            passage(id = 32000004, title = "自転車通勤", body = "最近、自転車で会社に通う人が増えています。自転車は、短い距離なら電車より速いこともありますし、渋滞にも巻き込まれません。運動不足の解消にもなりますが、雨の日は不便です。会社によっては、駐輪場を整備したり、通勤手当を改善したりして、自転車通勤を奨励しています。安全のために、ヘルメットを被る人も多いそうです。", orderIndex = 3, lessonId = 13022, audioSrc = "asset:///audio/ja/ja_n3_passage_32000004.ogg")
        },
        unit(id = 49, courseId = 2, title = "Unit 20: Japanese N3 Vocabulary II", description = "Environment, health, cities and society at N3 level", orderIndex = 19) {
            lesson(id = 13023, title = "Vocabulary: 価値 - 場合", orderIndex = 0)
            lesson(id = 13024, title = "Vocabulary: 選手 - 犯す", orderIndex = 1)
            lesson(id = 13025, title = "Vocabulary: 掃除 - 情報", orderIndex = 2)
            lesson(id = 13026, title = "Vocabulary: すっかり - 昨年", orderIndex = 3)
            lesson(id = 13027, title = "Vocabulary: 参加 - 喋る", orderIndex = 4)
            lesson(id = 13028, title = "Vocabulary: 若者 - スキー", orderIndex = 5)
            lesson(id = 13029, title = "Vocabulary: 祖父 - 当たる", orderIndex = 6)
            lesson(id = 13030, title = "Vocabulary: 法律 - 限る", orderIndex = 7)
            lesson(id = 13031, title = "Vocabulary: 示す - 益々", orderIndex = 8)
            lesson(id = 13032, title = "Vocabulary: 悲しい - 通す", orderIndex = 9)
            lesson(id = 13033, title = "Vocabulary: 致す - 番号", orderIndex = 10)
            lesson(id = 13034, title = "Vocabulary: パーセント - 決定", orderIndex = 11)
            lesson(id = 13035, title = "Vocabulary: 環境 - 迎える", orderIndex = 12)
            lesson(id = 13036, title = "Vocabulary: 貧乏 - スポーツ", orderIndex = 13)
            lesson(id = 13037, title = "Vocabulary: 学者 - 既に", orderIndex = 14)
            lesson(id = 13038, title = "Vocabulary: 存在 - 感情", orderIndex = 15)
            lesson(id = 13039, title = "Vocabulary: 御座る - 叩く", orderIndex = 16)
            lesson(id = 13040, title = "Vocabulary: 勤勉 - 考慮", orderIndex = 17)
            lesson(id = 13041, title = "Vocabulary: 苦労 - 邪魔", orderIndex = 18)
            lesson(id = 13042, title = "Vocabulary: 戦う - 当時", orderIndex = 19)
            lesson(id = 13043, title = "Vocabulary: 描く - 輝く", orderIndex = 20)
            lesson(id = 13044, title = "Vocabulary: 正確 - 頼る", orderIndex = 21)
            lesson(id = 13045, title = "Reading: 新しい仕事", orderIndex = 22)
            challenge(id = 560000352, lessonId = 13023, type = ChallengeType.INTRO, question = "value", orderIndex = 0) {
                option(id = 1500000714, text = "価値", romaji = "かち", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_170.ogg")
            }
            challenge(id = 560000353, lessonId = 13023, type = ChallengeType.INTRO, question = "invitation", orderIndex = 1) {
                option(id = 1500000715, text = "招待", romaji = "しょうたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_171.ogg")
            }
            challenge(id = 560000354, lessonId = 13023, type = ChallengeType.INTRO, question = "depending on", orderIndex = 2) {
                option(id = 1500000716, text = "次第", romaji = "しだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_172.ogg")
            }
            challenge(id = 560000355, lessonId = 13023, type = ChallengeType.INTRO, question = "to flip", orderIndex = 3) {
                option(id = 1500000717, text = "弾く", romaji = "はじく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_173.ogg")
            }
            challenge(id = 560000356, lessonId = 13023, type = ChallengeType.INTRO, question = "method", orderIndex = 4) {
                option(id = 1500000718, text = "方法", romaji = "ほうほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_174.ogg")
            }
            challenge(id = 560000357, lessonId = 13023, type = ChallengeType.INTRO, question = "persuasion", orderIndex = 5) {
                option(id = 1500000719, text = "説得", romaji = "せっとく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_175.ogg")
            }
            challenge(id = 560000358, lessonId = 13023, type = ChallengeType.INTRO, question = "dress", orderIndex = 6) {
                option(id = 1500000720, text = "ドレス", romaji = "どれす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_176.ogg")
            }
            challenge(id = 560000359, lessonId = 13023, type = ChallengeType.INTRO, question = "case", orderIndex = 7) {
                option(id = 1500000721, text = "場合", romaji = "ばあい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_177.ogg")
            }
            challenge(id = 560000360, lessonId = 13023, type = ChallengeType.SELECT, question = "Which word means 'value'?", orderIndex = 8) {
                option(id = 1500000722, text = "価値", romaji = "かち", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_170.ogg")
                option(id = 1500000723, text = "招待", romaji = "しょうたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_171.ogg")
                option(id = 1500000724, text = "次第", romaji = "しだい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_172.ogg")
            }
            challenge(id = 560000361, lessonId = 13023, type = ChallengeType.SELECT, question = "Which word means 'invitation'?", orderIndex = 9) {
                option(id = 1500000725, text = "弾く", romaji = "はじく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_173.ogg")
                option(id = 1500000726, text = "招待", romaji = "しょうたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_171.ogg")
                option(id = 1500000727, text = "次第", romaji = "しだい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_172.ogg")
            }
            challenge(id = 560000362, lessonId = 13023, type = ChallengeType.SELECT, question = "Which word means 'depending on'?", orderIndex = 10) {
                option(id = 1500000728, text = "弾く", romaji = "はじく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_173.ogg")
                option(id = 1500000729, text = "方法", romaji = "ほうほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_174.ogg")
                option(id = 1500000730, text = "次第", romaji = "しだい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_172.ogg")
            }
            challenge(id = 560000363, lessonId = 13023, type = ChallengeType.SELECT, question = "Which word means 'to flip'?", orderIndex = 11) {
                option(id = 1500000731, text = "弾く", romaji = "はじく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_173.ogg")
                option(id = 1500000732, text = "方法", romaji = "ほうほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_174.ogg")
                option(id = 1500000733, text = "説得", romaji = "せっとく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_175.ogg")
            }
            challenge(id = 560000364, lessonId = 13023, type = ChallengeType.SELECT, question = "Which word means 'method'?", orderIndex = 12) {
                option(id = 1500000734, text = "ドレス", romaji = "どれす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_176.ogg")
                option(id = 1500000735, text = "方法", romaji = "ほうほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_174.ogg")
                option(id = 1500000736, text = "説得", romaji = "せっとく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_175.ogg")
            }
            challenge(id = 560000365, lessonId = 13023, type = ChallengeType.SELECT, question = "Which word means 'persuasion'?", orderIndex = 13) {
                option(id = 1500000737, text = "ドレス", romaji = "どれす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_176.ogg")
                option(id = 1500000738, text = "場合", romaji = "ばあい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_177.ogg")
                option(id = 1500000739, text = "説得", romaji = "せっとく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_175.ogg")
            }
            challenge(id = 560000366, lessonId = 13023, type = ChallengeType.SELECT, question = "Which word means 'dress'?", orderIndex = 14) {
                option(id = 1500000740, text = "ドレス", romaji = "どれす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_176.ogg")
                option(id = 1500000741, text = "価値", romaji = "かち", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_170.ogg")
                option(id = 1500000742, text = "場合", romaji = "ばあい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_177.ogg")
            }
            challenge(id = 560000367, lessonId = 13023, type = ChallengeType.SELECT, question = "Which word means 'case'?", orderIndex = 15) {
                option(id = 1500000743, text = "価値", romaji = "かち", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_170.ogg")
                option(id = 1500000744, text = "場合", romaji = "ばあい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_177.ogg")
                option(id = 1500000745, text = "招待", romaji = "しょうたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_171.ogg")
            }
            challenge(id = 560000368, lessonId = 13024, type = ChallengeType.INTRO, question = "player", orderIndex = 0) {
                option(id = 1500000746, text = "選手", romaji = "せんしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_178.ogg")
            }
            challenge(id = 560000369, lessonId = 13024, type = ChallengeType.INTRO, question = "income", orderIndex = 1) {
                option(id = 1500000747, text = "収入", romaji = "しゅうにゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_179.ogg")
            }
            challenge(id = 560000370, lessonId = 13024, type = ChallengeType.INTRO, question = "books", orderIndex = 2) {
                option(id = 1500000748, text = "図書", romaji = "としょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_180.ogg")
            }
            challenge(id = 560000371, lessonId = 13024, type = ChallengeType.INTRO, question = "China", orderIndex = 3) {
                option(id = 1500000749, text = "中国", romaji = "ちゅうごく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_181.ogg")
            }
            challenge(id = 560000372, lessonId = 13024, type = ChallengeType.INTRO, question = "attitude", orderIndex = 4) {
                option(id = 1500000750, text = "態度", romaji = "たいど", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_182.ogg")
            }
            challenge(id = 560000373, lessonId = 13024, type = ChallengeType.INTRO, question = "stay", orderIndex = 5) {
                option(id = 1500000751, text = "滞在", romaji = "たいざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_183.ogg")
            }
            challenge(id = 560000374, lessonId = 13024, type = ChallengeType.INTRO, question = "joke", orderIndex = 6) {
                option(id = 1500000752, text = "冗談", romaji = "じょうだん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_184.ogg")
            }
            challenge(id = 560000375, lessonId = 13024, type = ChallengeType.INTRO, question = "to commit", orderIndex = 7) {
                option(id = 1500000753, text = "犯す", romaji = "おかす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_185.ogg")
            }
            challenge(id = 560000376, lessonId = 13024, type = ChallengeType.SELECT, question = "Which word means 'player'?", orderIndex = 8) {
                option(id = 1500000754, text = "選手", romaji = "せんしゅ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_178.ogg")
                option(id = 1500000755, text = "収入", romaji = "しゅうにゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_179.ogg")
                option(id = 1500000756, text = "図書", romaji = "としょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_180.ogg")
            }
            challenge(id = 560000377, lessonId = 13024, type = ChallengeType.SELECT, question = "Which word means 'income'?", orderIndex = 9) {
                option(id = 1500000757, text = "中国", romaji = "ちゅうごく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_181.ogg")
                option(id = 1500000758, text = "収入", romaji = "しゅうにゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_179.ogg")
                option(id = 1500000759, text = "図書", romaji = "としょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_180.ogg")
            }
            challenge(id = 560000378, lessonId = 13024, type = ChallengeType.SELECT, question = "Which word means 'books'?", orderIndex = 10) {
                option(id = 1500000760, text = "中国", romaji = "ちゅうごく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_181.ogg")
                option(id = 1500000761, text = "態度", romaji = "たいど", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_182.ogg")
                option(id = 1500000762, text = "図書", romaji = "としょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_180.ogg")
            }
            challenge(id = 560000379, lessonId = 13024, type = ChallengeType.SELECT, question = "Which word means 'China'?", orderIndex = 11) {
                option(id = 1500000763, text = "中国", romaji = "ちゅうごく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_181.ogg")
                option(id = 1500000764, text = "態度", romaji = "たいど", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_182.ogg")
                option(id = 1500000765, text = "滞在", romaji = "たいざい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_183.ogg")
            }
            challenge(id = 560000380, lessonId = 13024, type = ChallengeType.SELECT, question = "Which word means 'attitude'?", orderIndex = 12) {
                option(id = 1500000766, text = "冗談", romaji = "じょうだん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_184.ogg")
                option(id = 1500000767, text = "態度", romaji = "たいど", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_182.ogg")
                option(id = 1500000768, text = "滞在", romaji = "たいざい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_183.ogg")
            }
            challenge(id = 560000381, lessonId = 13024, type = ChallengeType.SELECT, question = "Which word means 'stay'?", orderIndex = 13) {
                option(id = 1500000769, text = "冗談", romaji = "じょうだん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_184.ogg")
                option(id = 1500000770, text = "犯す", romaji = "おかす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_185.ogg")
                option(id = 1500000771, text = "滞在", romaji = "たいざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_183.ogg")
            }
            challenge(id = 560000382, lessonId = 13024, type = ChallengeType.SELECT, question = "Which word means 'joke'?", orderIndex = 14) {
                option(id = 1500000772, text = "冗談", romaji = "じょうだん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_184.ogg")
                option(id = 1500000773, text = "犯す", romaji = "おかす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_185.ogg")
                option(id = 1500000774, text = "選手", romaji = "せんしゅ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_178.ogg")
            }
            challenge(id = 560000383, lessonId = 13024, type = ChallengeType.SELECT, question = "Which word means 'to commit'?", orderIndex = 15) {
                option(id = 1500000775, text = "収入", romaji = "しゅうにゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_179.ogg")
                option(id = 1500000776, text = "犯す", romaji = "おかす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_185.ogg")
                option(id = 1500000777, text = "選手", romaji = "せんしゅ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_178.ogg")
            }
            challenge(id = 560000384, lessonId = 13025, type = ChallengeType.INTRO, question = "cleaning", orderIndex = 0) {
                option(id = 1500000778, text = "掃除", romaji = "そうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_186.ogg")
            }
            challenge(id = 560000385, lessonId = 13025, type = ChallengeType.INTRO, question = "to appear", orderIndex = 1) {
                option(id = 1500000779, text = "現われる", romaji = "あらわれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_187.ogg")
            }
            challenge(id = 560000386, lessonId = 13025, type = ChallengeType.INTRO, question = "talent", orderIndex = 2) {
                option(id = 1500000780, text = "才能", romaji = "さいのう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_188.ogg")
            }
            challenge(id = 560000387, lessonId = 13025, type = ChallengeType.INTRO, question = "business", orderIndex = 3) {
                option(id = 1500000781, text = "事業", romaji = "じぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_189.ogg")
            }
            challenge(id = 560000388, lessonId = 13025, type = ChallengeType.INTRO, question = "fault", orderIndex = 4) {
                option(id = 1500000782, text = "欠点", romaji = "けってん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_190.ogg")
            }
            challenge(id = 560000389, lessonId = 13025, type = ChallengeType.INTRO, question = "office work", orderIndex = 5) {
                option(id = 1500000783, text = "事務", romaji = "じむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_191.ogg")
            }
            challenge(id = 560000390, lessonId = 13025, type = ChallengeType.INTRO, question = "to deal with", orderIndex = 6) {
                option(id = 1500000784, text = "扱う", romaji = "あつかう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_192.ogg")
            }
            challenge(id = 560000391, lessonId = 13025, type = ChallengeType.INTRO, question = "information", orderIndex = 7) {
                option(id = 1500000785, text = "情報", romaji = "じょうほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_193.ogg")
            }
            challenge(id = 560000392, lessonId = 13025, type = ChallengeType.SELECT, question = "Which word means 'cleaning'?", orderIndex = 8) {
                option(id = 1500000786, text = "掃除", romaji = "そうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_186.ogg")
                option(id = 1500000787, text = "才能", romaji = "さいのう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_188.ogg")
                option(id = 1500000788, text = "現われる", romaji = "あらわれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_187.ogg")
            }
            challenge(id = 560000393, lessonId = 13025, type = ChallengeType.SELECT, question = "Which word means 'to appear'?", orderIndex = 9) {
                option(id = 1500000789, text = "事業", romaji = "じぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_189.ogg")
                option(id = 1500000790, text = "現われる", romaji = "あらわれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_187.ogg")
                option(id = 1500000791, text = "才能", romaji = "さいのう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_188.ogg")
            }
            challenge(id = 560000394, lessonId = 13025, type = ChallengeType.SELECT, question = "Which word means 'talent'?", orderIndex = 10) {
                option(id = 1500000792, text = "事業", romaji = "じぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_189.ogg")
                option(id = 1500000793, text = "欠点", romaji = "けってん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_190.ogg")
                option(id = 1500000794, text = "才能", romaji = "さいのう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_188.ogg")
            }
            challenge(id = 560000395, lessonId = 13025, type = ChallengeType.SELECT, question = "Which word means 'business'?", orderIndex = 11) {
                option(id = 1500000795, text = "事業", romaji = "じぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_189.ogg")
                option(id = 1500000796, text = "事務", romaji = "じむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_191.ogg")
                option(id = 1500000797, text = "欠点", romaji = "けってん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_190.ogg")
            }
            challenge(id = 560000396, lessonId = 13025, type = ChallengeType.SELECT, question = "Which word means 'fault'?", orderIndex = 12) {
                option(id = 1500000798, text = "事務", romaji = "じむ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_191.ogg")
                option(id = 1500000799, text = "欠点", romaji = "けってん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_190.ogg")
                option(id = 1500000800, text = "扱う", romaji = "あつかう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_192.ogg")
            }
            challenge(id = 560000397, lessonId = 13025, type = ChallengeType.SELECT, question = "Which word means 'office work'?", orderIndex = 13) {
                option(id = 1500000801, text = "情報", romaji = "じょうほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_193.ogg")
                option(id = 1500000802, text = "扱う", romaji = "あつかう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_192.ogg")
                option(id = 1500000803, text = "事務", romaji = "じむ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_191.ogg")
            }
            challenge(id = 560000398, lessonId = 13025, type = ChallengeType.SELECT, question = "Which word means 'to deal with'?", orderIndex = 14) {
                option(id = 1500000804, text = "扱う", romaji = "あつかう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_192.ogg")
                option(id = 1500000805, text = "情報", romaji = "じょうほう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_193.ogg")
                option(id = 1500000806, text = "掃除", romaji = "そうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_186.ogg")
            }
            challenge(id = 560000399, lessonId = 13025, type = ChallengeType.SELECT, question = "Which word means 'information'?", orderIndex = 15) {
                option(id = 1500000807, text = "掃除", romaji = "そうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_186.ogg")
                option(id = 1500000808, text = "情報", romaji = "じょうほう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_193.ogg")
                option(id = 1500000809, text = "現われる", romaji = "あらわれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_187.ogg")
            }
            challenge(id = 560000400, lessonId = 13026, type = ChallengeType.INTRO, question = "all", orderIndex = 0) {
                option(id = 1500000810, text = "すっかり", romaji = "すっかり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_194.ogg")
            }
            challenge(id = 560000401, lessonId = 13026, type = ChallengeType.INTRO, question = "as if", orderIndex = 1) {
                option(id = 1500000811, text = "丸で", romaji = "まるで", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_195.ogg")
            }
            challenge(id = 560000402, lessonId = 13026, type = ChallengeType.INTRO, question = "agreement", orderIndex = 2) {
                option(id = 1500000812, text = "同意", romaji = "どうい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_196.ogg")
            }
            challenge(id = 560000403, lessonId = 13026, type = ChallengeType.INTRO, question = "to address", orderIndex = 3) {
                option(id = 1500000813, text = "話し掛ける", romaji = "はなしかける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_197.ogg")
            }
            challenge(id = 560000404, lessonId = 13026, type = ChallengeType.INTRO, question = "to be separated", orderIndex = 4) {
                option(id = 1500000814, text = "離れる", romaji = "はなれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_198.ogg")
            }
            challenge(id = 560000405, lessonId = 13026, type = ChallengeType.INTRO, question = "to resemble", orderIndex = 5) {
                option(id = 1500000815, text = "似る", romaji = "にる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_199.ogg")
            }
            challenge(id = 560000406, lessonId = 13026, type = ChallengeType.INTRO, question = "repair", orderIndex = 6) {
                option(id = 1500000816, text = "修理", romaji = "しゅうり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_200.ogg")
            }
            challenge(id = 560000407, lessonId = 13026, type = ChallengeType.INTRO, question = "last year", orderIndex = 7) {
                option(id = 1500000817, text = "昨年", romaji = "さくねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_201.ogg")
            }
            challenge(id = 560000408, lessonId = 13026, type = ChallengeType.SELECT, question = "Which word means 'all'?", orderIndex = 8) {
                option(id = 1500000818, text = "すっかり", romaji = "すっかり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_194.ogg")
                option(id = 1500000819, text = "丸で", romaji = "まるで", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_195.ogg")
                option(id = 1500000820, text = "同意", romaji = "どうい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_196.ogg")
            }
            challenge(id = 560000409, lessonId = 13026, type = ChallengeType.SELECT, question = "Which word means 'as if'?", orderIndex = 9) {
                option(id = 1500000821, text = "同意", romaji = "どうい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_196.ogg")
                option(id = 1500000822, text = "丸で", romaji = "まるで", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_195.ogg")
                option(id = 1500000823, text = "話し掛ける", romaji = "はなしかける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_197.ogg")
            }
            challenge(id = 560000410, lessonId = 13026, type = ChallengeType.SELECT, question = "Which word means 'agreement'?", orderIndex = 10) {
                option(id = 1500000824, text = "話し掛ける", romaji = "はなしかける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_197.ogg")
                option(id = 1500000825, text = "離れる", romaji = "はなれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_198.ogg")
                option(id = 1500000826, text = "同意", romaji = "どうい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_196.ogg")
            }
            challenge(id = 560000411, lessonId = 13026, type = ChallengeType.SELECT, question = "Which word means 'to address'?", orderIndex = 11) {
                option(id = 1500000827, text = "話し掛ける", romaji = "はなしかける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_197.ogg")
                option(id = 1500000828, text = "似る", romaji = "にる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_199.ogg")
                option(id = 1500000829, text = "離れる", romaji = "はなれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_198.ogg")
            }
            challenge(id = 560000412, lessonId = 13026, type = ChallengeType.SELECT, question = "Which word means 'to be separated'?", orderIndex = 12) {
                option(id = 1500000830, text = "似る", romaji = "にる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_199.ogg")
                option(id = 1500000831, text = "離れる", romaji = "はなれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_198.ogg")
                option(id = 1500000832, text = "修理", romaji = "しゅうり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_200.ogg")
            }
            challenge(id = 560000413, lessonId = 13026, type = ChallengeType.SELECT, question = "Which word means 'to resemble'?", orderIndex = 13) {
                option(id = 1500000833, text = "修理", romaji = "しゅうり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_200.ogg")
                option(id = 1500000834, text = "昨年", romaji = "さくねん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_201.ogg")
                option(id = 1500000835, text = "似る", romaji = "にる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_199.ogg")
            }
            challenge(id = 560000414, lessonId = 13026, type = ChallengeType.SELECT, question = "Which word means 'repair'?", orderIndex = 14) {
                option(id = 1500000836, text = "修理", romaji = "しゅうり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_200.ogg")
                option(id = 1500000837, text = "すっかり", romaji = "すっかり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_194.ogg")
                option(id = 1500000838, text = "昨年", romaji = "さくねん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_201.ogg")
            }
            challenge(id = 560000415, lessonId = 13026, type = ChallengeType.SELECT, question = "Which word means 'last year'?", orderIndex = 15) {
                option(id = 1500000839, text = "すっかり", romaji = "すっかり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_194.ogg")
                option(id = 1500000840, text = "昨年", romaji = "さくねん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_201.ogg")
                option(id = 1500000841, text = "丸で", romaji = "まるで", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_195.ogg")
            }
            challenge(id = 560000416, lessonId = 13027, type = ChallengeType.INTRO, question = "participation", orderIndex = 0) {
                option(id = 1500000842, text = "参加", romaji = "さんか", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_202.ogg")
            }
            challenge(id = 560000417, lessonId = 13027, type = ChallengeType.INTRO, question = "advocacy", orderIndex = 1) {
                option(id = 1500000843, text = "弁護", romaji = "べんご", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_203.ogg")
            }
            challenge(id = 560000418, lessonId = 13027, type = ChallengeType.INTRO, question = "conviction", orderIndex = 2) {
                option(id = 1500000844, text = "確信", romaji = "かくしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_204.ogg")
            }
            challenge(id = 560000419, lessonId = 13027, type = ChallengeType.INTRO, question = "rather", orderIndex = 3) {
                option(id = 1500000845, text = "寧ろ", romaji = "むしろ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_205.ogg")
            }
            challenge(id = 560000420, lessonId = 13027, type = ChallengeType.INTRO, question = "getting up early", orderIndex = 4) {
                option(id = 1500000846, text = "早起き", romaji = "はやおき", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_206.ogg")
            }
            challenge(id = 560000421, lessonId = 13027, type = ChallengeType.INTRO, question = "act", orderIndex = 5) {
                option(id = 1500000847, text = "所為", romaji = "しょい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_207.ogg")
            }
            challenge(id = 560000422, lessonId = 13027, type = ChallengeType.INTRO, question = "argument", orderIndex = 6) {
                option(id = 1500000848, text = "議論", romaji = "ぎろん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_208.ogg")
            }
            challenge(id = 560000423, lessonId = 13027, type = ChallengeType.INTRO, question = "to talk", orderIndex = 7) {
                option(id = 1500000849, text = "喋る", romaji = "しゃべる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_209.ogg")
            }
            challenge(id = 560000424, lessonId = 13027, type = ChallengeType.SELECT, question = "Which word means 'participation'?", orderIndex = 8) {
                option(id = 1500000850, text = "参加", romaji = "さんか", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_202.ogg")
                option(id = 1500000851, text = "弁護", romaji = "べんご", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_203.ogg")
                option(id = 1500000852, text = "確信", romaji = "かくしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_204.ogg")
            }
            challenge(id = 560000425, lessonId = 13027, type = ChallengeType.SELECT, question = "Which word means 'advocacy'?", orderIndex = 9) {
                option(id = 1500000853, text = "寧ろ", romaji = "むしろ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_205.ogg")
                option(id = 1500000854, text = "弁護", romaji = "べんご", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_203.ogg")
                option(id = 1500000855, text = "確信", romaji = "かくしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_204.ogg")
            }
            challenge(id = 560000426, lessonId = 13027, type = ChallengeType.SELECT, question = "Which word means 'conviction'?", orderIndex = 10) {
                option(id = 1500000856, text = "寧ろ", romaji = "むしろ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_205.ogg")
                option(id = 1500000857, text = "早起き", romaji = "はやおき", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_206.ogg")
                option(id = 1500000858, text = "確信", romaji = "かくしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_204.ogg")
            }
            challenge(id = 560000427, lessonId = 13027, type = ChallengeType.SELECT, question = "Which word means 'rather'?", orderIndex = 11) {
                option(id = 1500000859, text = "寧ろ", romaji = "むしろ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_205.ogg")
                option(id = 1500000860, text = "所為", romaji = "しょい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_207.ogg")
                option(id = 1500000861, text = "早起き", romaji = "はやおき", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_206.ogg")
            }
            challenge(id = 560000428, lessonId = 13027, type = ChallengeType.SELECT, question = "Which word means 'getting up early'?", orderIndex = 12) {
                option(id = 1500000862, text = "所為", romaji = "しょい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_207.ogg")
                option(id = 1500000863, text = "早起き", romaji = "はやおき", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_206.ogg")
                option(id = 1500000864, text = "議論", romaji = "ぎろん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_208.ogg")
            }
            challenge(id = 560000429, lessonId = 13027, type = ChallengeType.SELECT, question = "Which word means 'act'?", orderIndex = 13) {
                option(id = 1500000865, text = "喋る", romaji = "しゃべる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_209.ogg")
                option(id = 1500000866, text = "議論", romaji = "ぎろん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_208.ogg")
                option(id = 1500000867, text = "所為", romaji = "しょい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_207.ogg")
            }
            challenge(id = 560000430, lessonId = 13027, type = ChallengeType.SELECT, question = "Which word means 'argument'?", orderIndex = 14) {
                option(id = 1500000868, text = "議論", romaji = "ぎろん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_208.ogg")
                option(id = 1500000869, text = "参加", romaji = "さんか", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_202.ogg")
                option(id = 1500000870, text = "喋る", romaji = "しゃべる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_209.ogg")
            }
            challenge(id = 560000431, lessonId = 13027, type = ChallengeType.SELECT, question = "Which word means 'to talk'?", orderIndex = 15) {
                option(id = 1500000871, text = "参加", romaji = "さんか", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_202.ogg")
                option(id = 1500000872, text = "喋る", romaji = "しゃべる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_209.ogg")
                option(id = 1500000873, text = "弁護", romaji = "べんご", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_203.ogg")
            }
            challenge(id = 560000432, lessonId = 13028, type = ChallengeType.INTRO, question = "young person", orderIndex = 0) {
                option(id = 1500000874, text = "若者", romaji = "わかもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_210.ogg")
            }
            challenge(id = 560000433, lessonId = 13028, type = ChallengeType.INTRO, question = "boy", orderIndex = 1) {
                option(id = 1500000875, text = "男の子", romaji = "おとこのこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_211.ogg")
            }
            challenge(id = 560000434, lessonId = 13028, type = ChallengeType.INTRO, question = "table", orderIndex = 2) {
                option(id = 1500000876, text = "テーブル", romaji = "てーぶる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_212.ogg")
            }
            challenge(id = 560000435, lessonId = 13028, type = ChallengeType.INTRO, question = "portion", orderIndex = 3) {
                option(id = 1500000877, text = "部分", romaji = "ぶぶん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_213.ogg")
            }
            challenge(id = 560000436, lessonId = 13028, type = ChallengeType.INTRO, question = "courage", orderIndex = 4) {
                option(id = 1500000878, text = "勇気", romaji = "ゆうき", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_214.ogg")
            }
            challenge(id = 560000437, lessonId = 13028, type = ChallengeType.INTRO, question = "to be better", orderIndex = 5) {
                option(id = 1500000879, text = "優れる", romaji = "すぐれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_215.ogg")
            }
            challenge(id = 560000438, lessonId = 13028, type = ChallengeType.INTRO, question = "to be lost", orderIndex = 6) {
                option(id = 1500000880, text = "無くなる", romaji = "なくなる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_216.ogg")
            }
            challenge(id = 560000439, lessonId = 13028, type = ChallengeType.INTRO, question = "skiing", orderIndex = 7) {
                option(id = 1500000881, text = "スキー", romaji = "すきー", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_217.ogg")
            }
            challenge(id = 560000440, lessonId = 13028, type = ChallengeType.SELECT, question = "Which word means 'young person'?", orderIndex = 8) {
                option(id = 1500000882, text = "若者", romaji = "わかもの", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_210.ogg")
                option(id = 1500000883, text = "テーブル", romaji = "てーぶる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_212.ogg")
                option(id = 1500000884, text = "男の子", romaji = "おとこのこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_211.ogg")
            }
            challenge(id = 560000441, lessonId = 13028, type = ChallengeType.SELECT, question = "Which word means 'boy'?", orderIndex = 9) {
                option(id = 1500000885, text = "テーブル", romaji = "てーぶる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_212.ogg")
                option(id = 1500000886, text = "男の子", romaji = "おとこのこ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_211.ogg")
                option(id = 1500000887, text = "部分", romaji = "ぶぶん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_213.ogg")
            }
            challenge(id = 560000442, lessonId = 13028, type = ChallengeType.SELECT, question = "Which word means 'table'?", orderIndex = 10) {
                option(id = 1500000888, text = "勇気", romaji = "ゆうき", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_214.ogg")
                option(id = 1500000889, text = "部分", romaji = "ぶぶん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_213.ogg")
                option(id = 1500000890, text = "テーブル", romaji = "てーぶる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_212.ogg")
            }
            challenge(id = 560000443, lessonId = 13028, type = ChallengeType.SELECT, question = "Which word means 'portion'?", orderIndex = 11) {
                option(id = 1500000891, text = "部分", romaji = "ぶぶん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_213.ogg")
                option(id = 1500000892, text = "優れる", romaji = "すぐれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_215.ogg")
                option(id = 1500000893, text = "勇気", romaji = "ゆうき", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_214.ogg")
            }
            challenge(id = 560000444, lessonId = 13028, type = ChallengeType.SELECT, question = "Which word means 'courage'?", orderIndex = 12) {
                option(id = 1500000894, text = "優れる", romaji = "すぐれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_215.ogg")
                option(id = 1500000895, text = "勇気", romaji = "ゆうき", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_214.ogg")
                option(id = 1500000896, text = "無くなる", romaji = "なくなる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_216.ogg")
            }
            challenge(id = 560000445, lessonId = 13028, type = ChallengeType.SELECT, question = "Which word means 'to be better'?", orderIndex = 13) {
                option(id = 1500000897, text = "スキー", romaji = "すきー", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_217.ogg")
                option(id = 1500000898, text = "無くなる", romaji = "なくなる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_216.ogg")
                option(id = 1500000899, text = "優れる", romaji = "すぐれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_215.ogg")
            }
            challenge(id = 560000446, lessonId = 13028, type = ChallengeType.SELECT, question = "Which word means 'to be lost'?", orderIndex = 14) {
                option(id = 1500000900, text = "無くなる", romaji = "なくなる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_216.ogg")
                option(id = 1500000901, text = "スキー", romaji = "すきー", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_217.ogg")
                option(id = 1500000902, text = "若者", romaji = "わかもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_210.ogg")
            }
            challenge(id = 560000447, lessonId = 13028, type = ChallengeType.SELECT, question = "Which word means 'skiing'?", orderIndex = 15) {
                option(id = 1500000903, text = "男の子", romaji = "おとこのこ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_211.ogg")
                option(id = 1500000904, text = "スキー", romaji = "すきー", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_217.ogg")
                option(id = 1500000905, text = "若者", romaji = "わかもの", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_210.ogg")
            }
            challenge(id = 560000448, lessonId = 13029, type = ChallengeType.INTRO, question = "grandfather", orderIndex = 0) {
                option(id = 1500000906, text = "祖父", romaji = "そふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_218.ogg")
            }
            challenge(id = 560000449, lessonId = 13029, type = ChallengeType.INTRO, question = "to accomplish", orderIndex = 1) {
                option(id = 1500000907, text = "果たす", romaji = "はたす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_219.ogg")
            }
            challenge(id = 560000450, lessonId = 13029, type = ChallengeType.INTRO, question = "to remain", orderIndex = 2) {
                option(id = 1500000908, text = "残る", romaji = "のこる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_220.ogg")
            }
            challenge(id = 560000451, lessonId = 13029, type = ChallengeType.INTRO, question = "age", orderIndex = 3) {
                option(id = 1500000909, text = "年齢", romaji = "ねんれい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_221.ogg")
            }
            challenge(id = 560000452, lessonId = 13029, type = ChallengeType.INTRO, question = "no good", orderIndex = 4) {
                option(id = 1500000910, text = "駄目", romaji = "だめ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_222.ogg")
            }
            challenge(id = 560000453, lessonId = 13029, type = ChallengeType.INTRO, question = "embarrassing", orderIndex = 5) {
                option(id = 1500000911, text = "恥ずかしい", romaji = "はずかしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_223.ogg")
            }
            challenge(id = 560000454, lessonId = 13029, type = ChallengeType.INTRO, question = "trust", orderIndex = 6) {
                option(id = 1500000912, text = "信頼", romaji = "しんらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_224.ogg")
            }
            challenge(id = 560000455, lessonId = 13029, type = ChallengeType.INTRO, question = "to be hit", orderIndex = 7) {
                option(id = 1500000913, text = "当たる", romaji = "あたる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_225.ogg")
            }
            challenge(id = 560000456, lessonId = 13029, type = ChallengeType.SELECT, question = "Which word means 'grandfather'?", orderIndex = 8) {
                option(id = 1500000914, text = "祖父", romaji = "そふ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_218.ogg")
                option(id = 1500000915, text = "果たす", romaji = "はたす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_219.ogg")
                option(id = 1500000916, text = "残る", romaji = "のこる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_220.ogg")
            }
            challenge(id = 560000457, lessonId = 13029, type = ChallengeType.SELECT, question = "Which word means 'to accomplish'?", orderIndex = 9) {
                option(id = 1500000917, text = "年齢", romaji = "ねんれい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_221.ogg")
                option(id = 1500000918, text = "果たす", romaji = "はたす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_219.ogg")
                option(id = 1500000919, text = "残る", romaji = "のこる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_220.ogg")
            }
            challenge(id = 560000458, lessonId = 13029, type = ChallengeType.SELECT, question = "Which word means 'to remain'?", orderIndex = 10) {
                option(id = 1500000920, text = "年齢", romaji = "ねんれい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_221.ogg")
                option(id = 1500000921, text = "駄目", romaji = "だめ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_222.ogg")
                option(id = 1500000922, text = "残る", romaji = "のこる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_220.ogg")
            }
            challenge(id = 560000459, lessonId = 13029, type = ChallengeType.SELECT, question = "Which word means 'age'?", orderIndex = 11) {
                option(id = 1500000923, text = "年齢", romaji = "ねんれい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_221.ogg")
                option(id = 1500000924, text = "恥ずかしい", romaji = "はずかしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_223.ogg")
                option(id = 1500000925, text = "駄目", romaji = "だめ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_222.ogg")
            }
            challenge(id = 560000460, lessonId = 13029, type = ChallengeType.SELECT, question = "Which word means 'no good'?", orderIndex = 12) {
                option(id = 1500000926, text = "信頼", romaji = "しんらい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_224.ogg")
                option(id = 1500000927, text = "駄目", romaji = "だめ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_222.ogg")
                option(id = 1500000928, text = "恥ずかしい", romaji = "はずかしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_223.ogg")
            }
            challenge(id = 560000461, lessonId = 13029, type = ChallengeType.SELECT, question = "Which word means 'embarrassing'?", orderIndex = 13) {
                option(id = 1500000929, text = "信頼", romaji = "しんらい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_224.ogg")
                option(id = 1500000930, text = "当たる", romaji = "あたる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_225.ogg")
                option(id = 1500000931, text = "恥ずかしい", romaji = "はずかしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_223.ogg")
            }
            challenge(id = 560000462, lessonId = 13029, type = ChallengeType.SELECT, question = "Which word means 'trust'?", orderIndex = 14) {
                option(id = 1500000932, text = "信頼", romaji = "しんらい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_224.ogg")
                option(id = 1500000933, text = "当たる", romaji = "あたる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_225.ogg")
                option(id = 1500000934, text = "祖父", romaji = "そふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_218.ogg")
            }
            challenge(id = 560000463, lessonId = 13029, type = ChallengeType.SELECT, question = "Which word means 'to be hit'?", orderIndex = 15) {
                option(id = 1500000935, text = "果たす", romaji = "はたす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_219.ogg")
                option(id = 1500000936, text = "当たる", romaji = "あたる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_225.ogg")
                option(id = 1500000937, text = "祖父", romaji = "そふ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_218.ogg")
            }
            challenge(id = 560000464, lessonId = 13030, type = ChallengeType.INTRO, question = "law", orderIndex = 0) {
                option(id = 1500000938, text = "法律", romaji = "ほうりつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_226.ogg")
            }
            challenge(id = 560000465, lessonId = 13030, type = ChallengeType.INTRO, question = "holiday", orderIndex = 1) {
                option(id = 1500000939, text = "休暇", romaji = "きゅうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_227.ogg")
            }
            challenge(id = 560000466, lessonId = 13030, type = ChallengeType.INTRO, question = "to approach", orderIndex = 2) {
                option(id = 1500000940, text = "近付く", romaji = "ちかづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_228.ogg")
            }
            challenge(id = 560000467, lessonId = 13030, type = ChallengeType.INTRO, question = "call", orderIndex = 3) {
                option(id = 1500000941, text = "訪問", romaji = "ほうもん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_229.ogg")
            }
            challenge(id = 560000468, lessonId = 13030, type = ChallengeType.INTRO, question = "absence", orderIndex = 4) {
                option(id = 1500000942, text = "留守", romaji = "るす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_230.ogg")
            }
            challenge(id = 560000469, lessonId = 13030, type = ChallengeType.INTRO, question = "thief", orderIndex = 5) {
                option(id = 1500000943, text = "泥棒", romaji = "どろぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_231.ogg")
            }
            challenge(id = 560000470, lessonId = 13030, type = ChallengeType.INTRO, question = "to breathe in", orderIndex = 6) {
                option(id = 1500000944, text = "吸う", romaji = "すう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_232.ogg")
            }
            challenge(id = 560000471, lessonId = 13030, type = ChallengeType.INTRO, question = "to restrict", orderIndex = 7) {
                option(id = 1500000945, text = "限る", romaji = "かぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_233.ogg")
            }
            challenge(id = 560000472, lessonId = 13030, type = ChallengeType.SELECT, question = "Which word means 'law'?", orderIndex = 8) {
                option(id = 1500000946, text = "法律", romaji = "ほうりつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_226.ogg")
                option(id = 1500000947, text = "休暇", romaji = "きゅうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_227.ogg")
                option(id = 1500000948, text = "近付く", romaji = "ちかづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_228.ogg")
            }
            challenge(id = 560000473, lessonId = 13030, type = ChallengeType.SELECT, question = "Which word means 'holiday'?", orderIndex = 9) {
                option(id = 1500000949, text = "訪問", romaji = "ほうもん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_229.ogg")
                option(id = 1500000950, text = "休暇", romaji = "きゅうか", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_227.ogg")
                option(id = 1500000951, text = "近付く", romaji = "ちかづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_228.ogg")
            }
            challenge(id = 560000474, lessonId = 13030, type = ChallengeType.SELECT, question = "Which word means 'to approach'?", orderIndex = 10) {
                option(id = 1500000952, text = "留守", romaji = "るす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_230.ogg")
                option(id = 1500000953, text = "訪問", romaji = "ほうもん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_229.ogg")
                option(id = 1500000954, text = "近付く", romaji = "ちかづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_228.ogg")
            }
            challenge(id = 560000475, lessonId = 13030, type = ChallengeType.SELECT, question = "Which word means 'call'?", orderIndex = 11) {
                option(id = 1500000955, text = "訪問", romaji = "ほうもん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_229.ogg")
                option(id = 1500000956, text = "泥棒", romaji = "どろぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_231.ogg")
                option(id = 1500000957, text = "留守", romaji = "るす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_230.ogg")
            }
            challenge(id = 560000476, lessonId = 13030, type = ChallengeType.SELECT, question = "Which word means 'absence'?", orderIndex = 12) {
                option(id = 1500000958, text = "吸う", romaji = "すう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_232.ogg")
                option(id = 1500000959, text = "留守", romaji = "るす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_230.ogg")
                option(id = 1500000960, text = "泥棒", romaji = "どろぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_231.ogg")
            }
            challenge(id = 560000477, lessonId = 13030, type = ChallengeType.SELECT, question = "Which word means 'thief'?", orderIndex = 13) {
                option(id = 1500000961, text = "吸う", romaji = "すう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_232.ogg")
                option(id = 1500000962, text = "限る", romaji = "かぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_233.ogg")
                option(id = 1500000963, text = "泥棒", romaji = "どろぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_231.ogg")
            }
            challenge(id = 560000478, lessonId = 13030, type = ChallengeType.SELECT, question = "Which word means 'to breathe in'?", orderIndex = 14) {
                option(id = 1500000964, text = "吸う", romaji = "すう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_232.ogg")
                option(id = 1500000965, text = "法律", romaji = "ほうりつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_226.ogg")
                option(id = 1500000966, text = "限る", romaji = "かぎる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_233.ogg")
            }
            challenge(id = 560000479, lessonId = 13030, type = ChallengeType.SELECT, question = "Which word means 'to restrict'?", orderIndex = 15) {
                option(id = 1500000967, text = "休暇", romaji = "きゅうか", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_227.ogg")
                option(id = 1500000968, text = "限る", romaji = "かぎる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_233.ogg")
                option(id = 1500000969, text = "法律", romaji = "ほうりつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_226.ogg")
            }
            challenge(id = 560000480, lessonId = 13031, type = ChallengeType.INTRO, question = "to", orderIndex = 0) {
                option(id = 1500000970, text = "示す", romaji = "しめす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_234.ogg")
            }
            challenge(id = 560000481, lessonId = 13031, type = ChallengeType.INTRO, question = "graduation", orderIndex = 1) {
                option(id = 1500000971, text = "卒業", romaji = "そつぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_235.ogg")
            }
            challenge(id = 560000482, lessonId = 13031, type = ChallengeType.INTRO, question = "very", orderIndex = 2) {
                option(id = 1500000972, text = "大いに", romaji = "おおいに", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_236.ogg")
            }
            challenge(id = 560000483, lessonId = 13031, type = ChallengeType.INTRO, question = "substitute", orderIndex = 3) {
                option(id = 1500000973, text = "代わり", romaji = "かわり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_237.ogg")
            }
            challenge(id = 560000484, lessonId = 13031, type = ChallengeType.INTRO, question = "to go by", orderIndex = 4) {
                option(id = 1500000974, text = "通る", romaji = "とおる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_238.ogg")
            }
            challenge(id = 560000485, lessonId = 13031, type = ChallengeType.INTRO, question = "to be silent", orderIndex = 5) {
                option(id = 1500000975, text = "黙る", romaji = "だまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_239.ogg")
            }
            challenge(id = 560000486, lessonId = 13031, type = ChallengeType.INTRO, question = "teacher", orderIndex = 6) {
                option(id = 1500000976, text = "教師", romaji = "きょうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_240.ogg")
            }
            challenge(id = 560000487, lessonId = 13031, type = ChallengeType.INTRO, question = "increasingly", orderIndex = 7) {
                option(id = 1500000977, text = "益々", romaji = "ますます", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_241.ogg")
            }
            challenge(id = 560000488, lessonId = 13031, type = ChallengeType.SELECT, question = "Which word means 'to'?", orderIndex = 8) {
                option(id = 1500000978, text = "示す", romaji = "しめす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_234.ogg")
                option(id = 1500000979, text = "卒業", romaji = "そつぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_235.ogg")
                option(id = 1500000980, text = "大いに", romaji = "おおいに", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_236.ogg")
            }
            challenge(id = 560000489, lessonId = 13031, type = ChallengeType.SELECT, question = "Which word means 'graduation'?", orderIndex = 9) {
                option(id = 1500000981, text = "代わり", romaji = "かわり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_237.ogg")
                option(id = 1500000982, text = "卒業", romaji = "そつぎょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_235.ogg")
                option(id = 1500000983, text = "大いに", romaji = "おおいに", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_236.ogg")
            }
            challenge(id = 560000490, lessonId = 13031, type = ChallengeType.SELECT, question = "Which word means 'very'?", orderIndex = 10) {
                option(id = 1500000984, text = "代わり", romaji = "かわり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_237.ogg")
                option(id = 1500000985, text = "通る", romaji = "とおる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_238.ogg")
                option(id = 1500000986, text = "大いに", romaji = "おおいに", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_236.ogg")
            }
            challenge(id = 560000491, lessonId = 13031, type = ChallengeType.SELECT, question = "Which word means 'substitute'?", orderIndex = 11) {
                option(id = 1500000987, text = "代わり", romaji = "かわり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_237.ogg")
                option(id = 1500000988, text = "通る", romaji = "とおる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_238.ogg")
                option(id = 1500000989, text = "黙る", romaji = "だまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_239.ogg")
            }
            challenge(id = 560000492, lessonId = 13031, type = ChallengeType.SELECT, question = "Which word means 'to go by'?", orderIndex = 12) {
                option(id = 1500000990, text = "教師", romaji = "きょうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_240.ogg")
                option(id = 1500000991, text = "通る", romaji = "とおる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_238.ogg")
                option(id = 1500000992, text = "黙る", romaji = "だまる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_239.ogg")
            }
            challenge(id = 560000493, lessonId = 13031, type = ChallengeType.SELECT, question = "Which word means 'to be silent'?", orderIndex = 13) {
                option(id = 1500000993, text = "教師", romaji = "きょうし", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_240.ogg")
                option(id = 1500000994, text = "益々", romaji = "ますます", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_241.ogg")
                option(id = 1500000995, text = "黙る", romaji = "だまる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_239.ogg")
            }
            challenge(id = 560000494, lessonId = 13031, type = ChallengeType.SELECT, question = "Which word means 'teacher'?", orderIndex = 14) {
                option(id = 1500000996, text = "教師", romaji = "きょうし", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_240.ogg")
                option(id = 1500000997, text = "益々", romaji = "ますます", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_241.ogg")
                option(id = 1500000998, text = "示す", romaji = "しめす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_234.ogg")
            }
            challenge(id = 560000495, lessonId = 13031, type = ChallengeType.SELECT, question = "Which word means 'increasingly'?", orderIndex = 15) {
                option(id = 1500000999, text = "卒業", romaji = "そつぎょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_235.ogg")
                option(id = 1500001000, text = "益々", romaji = "ますます", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_241.ogg")
                option(id = 1500001001, text = "示す", romaji = "しめす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_234.ogg")
            }
            challenge(id = 560000496, lessonId = 13032, type = ChallengeType.INTRO, question = "sad", orderIndex = 0) {
                option(id = 1500001002, text = "悲しい", romaji = "かなしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_242.ogg")
            }
            challenge(id = 560000497, lessonId = 13032, type = ChallengeType.INTRO, question = "to trick", orderIndex = 1) {
                option(id = 1500001003, text = "騙す", romaji = "だます", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_243.ogg")
            }
            challenge(id = 560000498, lessonId = 13032, type = ChallengeType.INTRO, question = "Saturday", orderIndex = 2) {
                option(id = 1500001004, text = "土曜", romaji = "どよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_244.ogg")
            }
            challenge(id = 560000499, lessonId = 13032, type = ChallengeType.INTRO, question = "act", orderIndex = 3) {
                option(id = 1500001005, text = "行為", romaji = "こうい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_245.ogg")
            }
            challenge(id = 560000500, lessonId = 13032, type = ChallengeType.INTRO, question = "investigation", orderIndex = 4) {
                option(id = 1500001006, text = "調査", romaji = "ちょうさ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_246.ogg")
            }
            challenge(id = 560000501, lessonId = 13032, type = ChallengeType.INTRO, question = "all members", orderIndex = 5) {
                option(id = 1500001007, text = "全員", romaji = "ぜんいん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_247.ogg")
            }
            challenge(id = 560000502, lessonId = 13032, type = ChallengeType.INTRO, question = "to state", orderIndex = 6) {
                option(id = 1500001008, text = "述べる", romaji = "のべる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_248.ogg")
            }
            challenge(id = 560000503, lessonId = 13032, type = ChallengeType.INTRO, question = "to let pass", orderIndex = 7) {
                option(id = 1500001009, text = "通す", romaji = "とおす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_249.ogg")
            }
            challenge(id = 560000504, lessonId = 13032, type = ChallengeType.SELECT, question = "Which word means 'sad'?", orderIndex = 8) {
                option(id = 1500001010, text = "悲しい", romaji = "かなしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_242.ogg")
                option(id = 1500001011, text = "土曜", romaji = "どよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_244.ogg")
                option(id = 1500001012, text = "騙す", romaji = "だます", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_243.ogg")
            }
            challenge(id = 560000505, lessonId = 13032, type = ChallengeType.SELECT, question = "Which word means 'to trick'?", orderIndex = 9) {
                option(id = 1500001013, text = "土曜", romaji = "どよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_244.ogg")
                option(id = 1500001014, text = "騙す", romaji = "だます", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_243.ogg")
                option(id = 1500001015, text = "行為", romaji = "こうい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_245.ogg")
            }
            challenge(id = 560000506, lessonId = 13032, type = ChallengeType.SELECT, question = "Which word means 'Saturday'?", orderIndex = 10) {
                option(id = 1500001016, text = "行為", romaji = "こうい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_245.ogg")
                option(id = 1500001017, text = "調査", romaji = "ちょうさ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_246.ogg")
                option(id = 1500001018, text = "土曜", romaji = "どよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_244.ogg")
            }
            challenge(id = 560000507, lessonId = 13032, type = ChallengeType.SELECT, question = "Which word means 'act'?", orderIndex = 11) {
                option(id = 1500001019, text = "行為", romaji = "こうい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_245.ogg")
                option(id = 1500001020, text = "全員", romaji = "ぜんいん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_247.ogg")
                option(id = 1500001021, text = "調査", romaji = "ちょうさ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_246.ogg")
            }
            challenge(id = 560000508, lessonId = 13032, type = ChallengeType.SELECT, question = "Which word means 'investigation'?", orderIndex = 12) {
                option(id = 1500001022, text = "全員", romaji = "ぜんいん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_247.ogg")
                option(id = 1500001023, text = "調査", romaji = "ちょうさ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_246.ogg")
                option(id = 1500001024, text = "述べる", romaji = "のべる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_248.ogg")
            }
            challenge(id = 560000509, lessonId = 13032, type = ChallengeType.SELECT, question = "Which word means 'all members'?", orderIndex = 13) {
                option(id = 1500001025, text = "述べる", romaji = "のべる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_248.ogg")
                option(id = 1500001026, text = "通す", romaji = "とおす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_249.ogg")
                option(id = 1500001027, text = "全員", romaji = "ぜんいん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_247.ogg")
            }
            challenge(id = 560000510, lessonId = 13032, type = ChallengeType.SELECT, question = "Which word means 'to state'?", orderIndex = 14) {
                option(id = 1500001028, text = "述べる", romaji = "のべる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_248.ogg")
                option(id = 1500001029, text = "悲しい", romaji = "かなしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_242.ogg")
                option(id = 1500001030, text = "通す", romaji = "とおす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_249.ogg")
            }
            challenge(id = 560000511, lessonId = 13032, type = ChallengeType.SELECT, question = "Which word means 'to let pass'?", orderIndex = 15) {
                option(id = 1500001031, text = "悲しい", romaji = "かなしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_242.ogg")
                option(id = 1500001032, text = "通す", romaji = "とおす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_249.ogg")
                option(id = 1500001033, text = "騙す", romaji = "だます", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_243.ogg")
            }
            challenge(id = 560000512, lessonId = 13033, type = ChallengeType.INTRO, question = "to do", orderIndex = 0) {
                option(id = 1500001034, text = "致す", romaji = "いたす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_250.ogg")
            }
            challenge(id = 560000513, lessonId = 13033, type = ChallengeType.INTRO, question = "man", orderIndex = 1) {
                option(id = 1500001035, text = "男性", romaji = "だんせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_251.ogg")
            }
            challenge(id = 560000514, lessonId = 13033, type = ChallengeType.INTRO, question = "to be inferior to", orderIndex = 2) {
                option(id = 1500001036, text = "劣る", romaji = "おとる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_252.ogg")
            }
            challenge(id = 560000515, lessonId = 13033, type = ChallengeType.INTRO, question = "criticism", orderIndex = 3) {
                option(id = 1500001037, text = "非難", romaji = "ひなん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_253.ogg")
            }
            challenge(id = 560000516, lessonId = 13033, type = ChallengeType.INTRO, question = "to continue", orderIndex = 4) {
                option(id = 1500001038, text = "続く", romaji = "つづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_254.ogg")
            }
            challenge(id = 560000517, lessonId = 13033, type = ChallengeType.INTRO, question = "restoration", orderIndex = 5) {
                option(id = 1500001039, text = "回復", romaji = "かいふく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_255.ogg")
            }
            challenge(id = 560000518, lessonId = 13033, type = ChallengeType.INTRO, question = "Monday", orderIndex = 6) {
                option(id = 1500001040, text = "月曜", romaji = "げつよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_256.ogg")
            }
            challenge(id = 560000519, lessonId = 13033, type = ChallengeType.INTRO, question = "number", orderIndex = 7) {
                option(id = 1500001041, text = "番号", romaji = "ばんごう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_257.ogg")
            }
            challenge(id = 560000520, lessonId = 13033, type = ChallengeType.SELECT, question = "Which word means 'to do'?", orderIndex = 8) {
                option(id = 1500001042, text = "致す", romaji = "いたす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_250.ogg")
                option(id = 1500001043, text = "劣る", romaji = "おとる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_252.ogg")
                option(id = 1500001044, text = "男性", romaji = "だんせい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_251.ogg")
            }
            challenge(id = 560000521, lessonId = 13033, type = ChallengeType.SELECT, question = "Which word means 'man'?", orderIndex = 9) {
                option(id = 1500001045, text = "劣る", romaji = "おとる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_252.ogg")
                option(id = 1500001046, text = "男性", romaji = "だんせい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_251.ogg")
                option(id = 1500001047, text = "非難", romaji = "ひなん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_253.ogg")
            }
            challenge(id = 560000522, lessonId = 13033, type = ChallengeType.SELECT, question = "Which word means 'to be inferior to'?", orderIndex = 10) {
                option(id = 1500001048, text = "続く", romaji = "つづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_254.ogg")
                option(id = 1500001049, text = "非難", romaji = "ひなん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_253.ogg")
                option(id = 1500001050, text = "劣る", romaji = "おとる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_252.ogg")
            }
            challenge(id = 560000523, lessonId = 13033, type = ChallengeType.SELECT, question = "Which word means 'criticism'?", orderIndex = 11) {
                option(id = 1500001051, text = "非難", romaji = "ひなん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_253.ogg")
                option(id = 1500001052, text = "回復", romaji = "かいふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_255.ogg")
                option(id = 1500001053, text = "続く", romaji = "つづく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_254.ogg")
            }
            challenge(id = 560000524, lessonId = 13033, type = ChallengeType.SELECT, question = "Which word means 'to continue'?", orderIndex = 12) {
                option(id = 1500001054, text = "回復", romaji = "かいふく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_255.ogg")
                option(id = 1500001055, text = "続く", romaji = "つづく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_254.ogg")
                option(id = 1500001056, text = "月曜", romaji = "げつよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_256.ogg")
            }
            challenge(id = 560000525, lessonId = 13033, type = ChallengeType.SELECT, question = "Which word means 'restoration'?", orderIndex = 13) {
                option(id = 1500001057, text = "月曜", romaji = "げつよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_256.ogg")
                option(id = 1500001058, text = "番号", romaji = "ばんごう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_257.ogg")
                option(id = 1500001059, text = "回復", romaji = "かいふく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_255.ogg")
            }
            challenge(id = 560000526, lessonId = 13033, type = ChallengeType.SELECT, question = "Which word means 'Monday'?", orderIndex = 14) {
                option(id = 1500001060, text = "月曜", romaji = "げつよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_256.ogg")
                option(id = 1500001061, text = "番号", romaji = "ばんごう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_257.ogg")
                option(id = 1500001062, text = "致す", romaji = "いたす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_250.ogg")
            }
            challenge(id = 560000527, lessonId = 13033, type = ChallengeType.SELECT, question = "Which word means 'number'?", orderIndex = 15) {
                option(id = 1500001063, text = "男性", romaji = "だんせい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_251.ogg")
                option(id = 1500001064, text = "番号", romaji = "ばんごう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_257.ogg")
                option(id = 1500001065, text = "致す", romaji = "いたす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_250.ogg")
            }
            challenge(id = 560000528, lessonId = 13034, type = ChallengeType.INTRO, question = "percent", orderIndex = 0) {
                option(id = 1500001066, text = "パーセント", romaji = "ぱーせんと", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_258.ogg")
            }
            challenge(id = 560000529, lessonId = 13034, type = ChallengeType.INTRO, question = "mail service", orderIndex = 1) {
                option(id = 1500001067, text = "郵便", romaji = "ゆうびん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_259.ogg")
            }
            challenge(id = 560000530, lessonId = 13034, type = ChallengeType.INTRO, question = "introduction", orderIndex = 2) {
                option(id = 1500001068, text = "紹介", romaji = "しょうかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_260.ogg")
            }
            challenge(id = 560000531, lessonId = 13034, type = ChallengeType.INTRO, question = "poet", orderIndex = 3) {
                option(id = 1500001069, text = "詩人", romaji = "しじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_261.ogg")
            }
            challenge(id = 560000532, lessonId = 13034, type = ChallengeType.INTRO, question = "regret", orderIndex = 4) {
                option(id = 1500001070, text = "後悔", romaji = "こうかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_262.ogg")
            }
            challenge(id = 560000533, lessonId = 13034, type = ChallengeType.INTRO, question = "state", orderIndex = 5) {
                option(id = 1500001071, text = "状態", romaji = "じょうたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_263.ogg")
            }
            challenge(id = 560000534, lessonId = 13034, type = ChallengeType.INTRO, question = "to turn", orderIndex = 6) {
                option(id = 1500001072, text = "向ける", romaji = "むける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_264.ogg")
            }
            challenge(id = 560000535, lessonId = 13034, type = ChallengeType.INTRO, question = "decision", orderIndex = 7) {
                option(id = 1500001073, text = "決定", romaji = "けってい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_265.ogg")
            }
            challenge(id = 560000536, lessonId = 13034, type = ChallengeType.SELECT, question = "Which word means 'percent'?", orderIndex = 8) {
                option(id = 1500001074, text = "パーセント", romaji = "ぱーせんと", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_258.ogg")
                option(id = 1500001075, text = "紹介", romaji = "しょうかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_260.ogg")
                option(id = 1500001076, text = "郵便", romaji = "ゆうびん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_259.ogg")
            }
            challenge(id = 560000537, lessonId = 13034, type = ChallengeType.SELECT, question = "Which word means 'mail service'?", orderIndex = 9) {
                option(id = 1500001077, text = "紹介", romaji = "しょうかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_260.ogg")
                option(id = 1500001078, text = "郵便", romaji = "ゆうびん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_259.ogg")
                option(id = 1500001079, text = "詩人", romaji = "しじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_261.ogg")
            }
            challenge(id = 560000538, lessonId = 13034, type = ChallengeType.SELECT, question = "Which word means 'introduction'?", orderIndex = 10) {
                option(id = 1500001080, text = "後悔", romaji = "こうかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_262.ogg")
                option(id = 1500001081, text = "詩人", romaji = "しじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_261.ogg")
                option(id = 1500001082, text = "紹介", romaji = "しょうかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_260.ogg")
            }
            challenge(id = 560000539, lessonId = 13034, type = ChallengeType.SELECT, question = "Which word means 'poet'?", orderIndex = 11) {
                option(id = 1500001083, text = "詩人", romaji = "しじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_261.ogg")
                option(id = 1500001084, text = "後悔", romaji = "こうかい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_262.ogg")
                option(id = 1500001085, text = "状態", romaji = "じょうたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_263.ogg")
            }
            challenge(id = 560000540, lessonId = 13034, type = ChallengeType.SELECT, question = "Which word means 'regret'?", orderIndex = 12) {
                option(id = 1500001086, text = "向ける", romaji = "むける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_264.ogg")
                option(id = 1500001087, text = "後悔", romaji = "こうかい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_262.ogg")
                option(id = 1500001088, text = "状態", romaji = "じょうたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_263.ogg")
            }
            challenge(id = 560000541, lessonId = 13034, type = ChallengeType.SELECT, question = "Which word means 'state'?", orderIndex = 13) {
                option(id = 1500001089, text = "向ける", romaji = "むける", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_264.ogg")
                option(id = 1500001090, text = "決定", romaji = "けってい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_265.ogg")
                option(id = 1500001091, text = "状態", romaji = "じょうたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_263.ogg")
            }
            challenge(id = 560000542, lessonId = 13034, type = ChallengeType.SELECT, question = "Which word means 'to turn'?", orderIndex = 14) {
                option(id = 1500001092, text = "向ける", romaji = "むける", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_264.ogg")
                option(id = 1500001093, text = "パーセント", romaji = "ぱーせんと", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_258.ogg")
                option(id = 1500001094, text = "決定", romaji = "けってい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_265.ogg")
            }
            challenge(id = 560000543, lessonId = 13034, type = ChallengeType.SELECT, question = "Which word means 'decision'?", orderIndex = 15) {
                option(id = 1500001095, text = "パーセント", romaji = "ぱーせんと", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_258.ogg")
                option(id = 1500001096, text = "決定", romaji = "けってい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_265.ogg")
                option(id = 1500001097, text = "郵便", romaji = "ゆうびん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_259.ogg")
            }
            challenge(id = 560000544, lessonId = 13035, type = ChallengeType.INTRO, question = "environment", orderIndex = 0) {
                option(id = 1500001098, text = "環境", romaji = "かんきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_266.ogg")
            }
            challenge(id = 560000545, lessonId = 13035, type = ChallengeType.INTRO, question = "concern", orderIndex = 1) {
                option(id = 1500001099, text = "関心", romaji = "かんしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_267.ogg")
            }
            challenge(id = 560000546, lessonId = 13035, type = ChallengeType.INTRO, question = "opposite side", orderIndex = 2) {
                option(id = 1500001100, text = "向こう", romaji = "むこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_268.ogg")
            }
            challenge(id = 560000547, lessonId = 13035, type = ChallengeType.INTRO, question = "good luck", orderIndex = 3) {
                option(id = 1500001101, text = "幸運", romaji = "こううん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_269.ogg")
            }
            challenge(id = 560000548, lessonId = 13035, type = ChallengeType.INTRO, question = "to represent", orderIndex = 4) {
                option(id = 1500001102, text = "表わす", romaji = "あらわす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_270.ogg")
            }
            challenge(id = 560000549, lessonId = 13035, type = ChallengeType.INTRO, question = "for a moment", orderIndex = 5) {
                option(id = 1500001103, text = "暫く", romaji = "しばらく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_271.ogg")
            }
            challenge(id = 560000550, lessonId = 13035, type = ChallengeType.INTRO, question = "advice", orderIndex = 6) {
                option(id = 1500001104, text = "助言", romaji = "じょげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_272.ogg")
            }
            challenge(id = 560000551, lessonId = 13035, type = ChallengeType.INTRO, question = "to go out to meet", orderIndex = 7) {
                option(id = 1500001105, text = "迎える", romaji = "むかえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_273.ogg")
            }
            challenge(id = 560000552, lessonId = 13035, type = ChallengeType.SELECT, question = "Which word means 'environment'?", orderIndex = 8) {
                option(id = 1500001106, text = "環境", romaji = "かんきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_266.ogg")
                option(id = 1500001107, text = "向こう", romaji = "むこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_268.ogg")
                option(id = 1500001108, text = "関心", romaji = "かんしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_267.ogg")
            }
            challenge(id = 560000553, lessonId = 13035, type = ChallengeType.SELECT, question = "Which word means 'concern'?", orderIndex = 9) {
                option(id = 1500001109, text = "向こう", romaji = "むこう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_268.ogg")
                option(id = 1500001110, text = "関心", romaji = "かんしん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_267.ogg")
                option(id = 1500001111, text = "幸運", romaji = "こううん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_269.ogg")
            }
            challenge(id = 560000554, lessonId = 13035, type = ChallengeType.SELECT, question = "Which word means 'opposite side'?", orderIndex = 10) {
                option(id = 1500001112, text = "幸運", romaji = "こううん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_269.ogg")
                option(id = 1500001113, text = "表わす", romaji = "あらわす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_270.ogg")
                option(id = 1500001114, text = "向こう", romaji = "むこう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_268.ogg")
            }
            challenge(id = 560000555, lessonId = 13035, type = ChallengeType.SELECT, question = "Which word means 'good luck'?", orderIndex = 11) {
                option(id = 1500001115, text = "幸運", romaji = "こううん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_269.ogg")
                option(id = 1500001116, text = "暫く", romaji = "しばらく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_271.ogg")
                option(id = 1500001117, text = "表わす", romaji = "あらわす", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_270.ogg")
            }
            challenge(id = 560000556, lessonId = 13035, type = ChallengeType.SELECT, question = "Which word means 'to represent'?", orderIndex = 12) {
                option(id = 1500001118, text = "助言", romaji = "じょげん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_272.ogg")
                option(id = 1500001119, text = "表わす", romaji = "あらわす", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_270.ogg")
                option(id = 1500001120, text = "暫く", romaji = "しばらく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_271.ogg")
            }
            challenge(id = 560000557, lessonId = 13035, type = ChallengeType.SELECT, question = "Which word means 'for a moment'?", orderIndex = 13) {
                option(id = 1500001121, text = "助言", romaji = "じょげん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_272.ogg")
                option(id = 1500001122, text = "迎える", romaji = "むかえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_273.ogg")
                option(id = 1500001123, text = "暫く", romaji = "しばらく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_271.ogg")
            }
            challenge(id = 560000558, lessonId = 13035, type = ChallengeType.SELECT, question = "Which word means 'advice'?", orderIndex = 14) {
                option(id = 1500001124, text = "助言", romaji = "じょげん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_272.ogg")
                option(id = 1500001125, text = "環境", romaji = "かんきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_266.ogg")
                option(id = 1500001126, text = "迎える", romaji = "むかえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_273.ogg")
            }
            challenge(id = 560000559, lessonId = 13035, type = ChallengeType.SELECT, question = "Which word means 'to go out to meet'?", orderIndex = 15) {
                option(id = 1500001127, text = "環境", romaji = "かんきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_266.ogg")
                option(id = 1500001128, text = "迎える", romaji = "むかえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_273.ogg")
                option(id = 1500001129, text = "関心", romaji = "かんしん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_267.ogg")
            }
            challenge(id = 560000560, lessonId = 13036, type = ChallengeType.INTRO, question = "poverty-stricken", orderIndex = 0) {
                option(id = 1500001130, text = "貧乏", romaji = "びんぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_274.ogg")
            }
            challenge(id = 560000561, lessonId = 13036, type = ChallengeType.INTRO, question = "presentation", orderIndex = 1) {
                option(id = 1500001131, text = "提出", romaji = "ていしゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_275.ogg")
            }
            challenge(id = 560000562, lessonId = 13036, type = ChallengeType.INTRO, question = "to bear", orderIndex = 2) {
                option(id = 1500001132, text = "耐える", romaji = "たえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_276.ogg")
            }
            challenge(id = 560000563, lessonId = 13036, type = ChallengeType.INTRO, question = "wise", orderIndex = 3) {
                option(id = 1500001133, text = "賢い", romaji = "かしこい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_277.ogg")
            }
            challenge(id = 560000564, lessonId = 13036, type = ChallengeType.INTRO, question = "to mind", orderIndex = 4) {
                option(id = 1500001134, text = "構う", romaji = "かまう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_278.ogg")
            }
            challenge(id = 560000565, lessonId = 13036, type = ChallengeType.INTRO, question = "claim", orderIndex = 5) {
                option(id = 1500001135, text = "主張", romaji = "しゅちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_279.ogg")
            }
            challenge(id = 560000566, lessonId = 13036, type = ChallengeType.INTRO, question = "debt", orderIndex = 6) {
                option(id = 1500001136, text = "借金", romaji = "しゃっきん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_280.ogg")
            }
            challenge(id = 560000567, lessonId = 13036, type = ChallengeType.INTRO, question = "sport", orderIndex = 7) {
                option(id = 1500001137, text = "スポーツ", romaji = "すぽーつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_281.ogg")
            }
            challenge(id = 560000568, lessonId = 13036, type = ChallengeType.SELECT, question = "Which word means 'poverty-stricken'?", orderIndex = 8) {
                option(id = 1500001138, text = "貧乏", romaji = "びんぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_274.ogg")
                option(id = 1500001139, text = "提出", romaji = "ていしゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_275.ogg")
                option(id = 1500001140, text = "耐える", romaji = "たえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_276.ogg")
            }
            challenge(id = 560000569, lessonId = 13036, type = ChallengeType.SELECT, question = "Which word means 'presentation'?", orderIndex = 9) {
                option(id = 1500001141, text = "耐える", romaji = "たえる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_276.ogg")
                option(id = 1500001142, text = "提出", romaji = "ていしゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_275.ogg")
                option(id = 1500001143, text = "賢い", romaji = "かしこい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_277.ogg")
            }
            challenge(id = 560000570, lessonId = 13036, type = ChallengeType.SELECT, question = "Which word means 'to bear'?", orderIndex = 10) {
                option(id = 1500001144, text = "構う", romaji = "かまう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_278.ogg")
                option(id = 1500001145, text = "賢い", romaji = "かしこい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_277.ogg")
                option(id = 1500001146, text = "耐える", romaji = "たえる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_276.ogg")
            }
            challenge(id = 560000571, lessonId = 13036, type = ChallengeType.SELECT, question = "Which word means 'wise'?", orderIndex = 11) {
                option(id = 1500001147, text = "賢い", romaji = "かしこい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_277.ogg")
                option(id = 1500001148, text = "主張", romaji = "しゅちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_279.ogg")
                option(id = 1500001149, text = "構う", romaji = "かまう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_278.ogg")
            }
            challenge(id = 560000572, lessonId = 13036, type = ChallengeType.SELECT, question = "Which word means 'to mind'?", orderIndex = 12) {
                option(id = 1500001150, text = "主張", romaji = "しゅちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_279.ogg")
                option(id = 1500001151, text = "構う", romaji = "かまう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_278.ogg")
                option(id = 1500001152, text = "借金", romaji = "しゃっきん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_280.ogg")
            }
            challenge(id = 560000573, lessonId = 13036, type = ChallengeType.SELECT, question = "Which word means 'claim'?", orderIndex = 13) {
                option(id = 1500001153, text = "スポーツ", romaji = "すぽーつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_281.ogg")
                option(id = 1500001154, text = "借金", romaji = "しゃっきん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_280.ogg")
                option(id = 1500001155, text = "主張", romaji = "しゅちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_279.ogg")
            }
            challenge(id = 560000574, lessonId = 13036, type = ChallengeType.SELECT, question = "Which word means 'debt'?", orderIndex = 14) {
                option(id = 1500001156, text = "借金", romaji = "しゃっきん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_280.ogg")
                option(id = 1500001157, text = "スポーツ", romaji = "すぽーつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_281.ogg")
                option(id = 1500001158, text = "貧乏", romaji = "びんぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_274.ogg")
            }
            challenge(id = 560000575, lessonId = 13036, type = ChallengeType.SELECT, question = "Which word means 'sport'?", orderIndex = 15) {
                option(id = 1500001159, text = "提出", romaji = "ていしゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_275.ogg")
                option(id = 1500001160, text = "スポーツ", romaji = "すぽーつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_281.ogg")
                option(id = 1500001161, text = "貧乏", romaji = "びんぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_274.ogg")
            }
            challenge(id = 560000576, lessonId = 13037, type = ChallengeType.INTRO, question = "scholar", orderIndex = 0) {
                option(id = 1500001162, text = "学者", romaji = "がくしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_282.ogg")
            }
            challenge(id = 560000577, lessonId = 13037, type = ChallengeType.INTRO, question = "growth", orderIndex = 1) {
                option(id = 1500001163, text = "成長", romaji = "せいちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_283.ogg")
            }
            challenge(id = 560000578, lessonId = 13037, type = ChallengeType.INTRO, question = "severe", orderIndex = 2) {
                option(id = 1500001164, text = "厳しい", romaji = "きびしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_284.ogg")
            }
            challenge(id = 560000579, lessonId = 13037, type = ChallengeType.INTRO, question = "typhoon", orderIndex = 3) {
                option(id = 1500001165, text = "台風", romaji = "たいふう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_285.ogg")
            }
            challenge(id = 560000580, lessonId = 13037, type = ChallengeType.INTRO, question = "confidence", orderIndex = 4) {
                option(id = 1500001166, text = "信用", romaji = "しんよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_286.ogg")
            }
            challenge(id = 560000581, lessonId = 13037, type = ChallengeType.INTRO, question = "absolutely", orderIndex = 5) {
                option(id = 1500001167, text = "絶対", romaji = "ぜったい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_287.ogg")
            }
            challenge(id = 560000582, lessonId = 13037, type = ChallengeType.INTRO, question = "trouble", orderIndex = 6) {
                option(id = 1500001168, text = "面倒", romaji = "めんどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_288.ogg")
            }
            challenge(id = 560000583, lessonId = 13037, type = ChallengeType.INTRO, question = "already", orderIndex = 7) {
                option(id = 1500001169, text = "既に", romaji = "すでに", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_289.ogg")
            }
            challenge(id = 560000584, lessonId = 13037, type = ChallengeType.SELECT, question = "Which word means 'scholar'?", orderIndex = 8) {
                option(id = 1500001170, text = "学者", romaji = "がくしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_282.ogg")
                option(id = 1500001171, text = "厳しい", romaji = "きびしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_284.ogg")
                option(id = 1500001172, text = "成長", romaji = "せいちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_283.ogg")
            }
            challenge(id = 560000585, lessonId = 13037, type = ChallengeType.SELECT, question = "Which word means 'growth'?", orderIndex = 9) {
                option(id = 1500001173, text = "厳しい", romaji = "きびしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_284.ogg")
                option(id = 1500001174, text = "成長", romaji = "せいちょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_283.ogg")
                option(id = 1500001175, text = "台風", romaji = "たいふう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_285.ogg")
            }
            challenge(id = 560000586, lessonId = 13037, type = ChallengeType.SELECT, question = "Which word means 'severe'?", orderIndex = 10) {
                option(id = 1500001176, text = "信用", romaji = "しんよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_286.ogg")
                option(id = 1500001177, text = "台風", romaji = "たいふう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_285.ogg")
                option(id = 1500001178, text = "厳しい", romaji = "きびしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_284.ogg")
            }
            challenge(id = 560000587, lessonId = 13037, type = ChallengeType.SELECT, question = "Which word means 'typhoon'?", orderIndex = 11) {
                option(id = 1500001179, text = "台風", romaji = "たいふう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_285.ogg")
                option(id = 1500001180, text = "信用", romaji = "しんよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_286.ogg")
                option(id = 1500001181, text = "絶対", romaji = "ぜったい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_287.ogg")
            }
            challenge(id = 560000588, lessonId = 13037, type = ChallengeType.SELECT, question = "Which word means 'confidence'?", orderIndex = 12) {
                option(id = 1500001182, text = "絶対", romaji = "ぜったい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_287.ogg")
                option(id = 1500001183, text = "信用", romaji = "しんよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_286.ogg")
                option(id = 1500001184, text = "面倒", romaji = "めんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_288.ogg")
            }
            challenge(id = 560000589, lessonId = 13037, type = ChallengeType.SELECT, question = "Which word means 'absolutely'?", orderIndex = 13) {
                option(id = 1500001185, text = "既に", romaji = "すでに", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_289.ogg")
                option(id = 1500001186, text = "面倒", romaji = "めんどう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_288.ogg")
                option(id = 1500001187, text = "絶対", romaji = "ぜったい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_287.ogg")
            }
            challenge(id = 560000590, lessonId = 13037, type = ChallengeType.SELECT, question = "Which word means 'trouble'?", orderIndex = 14) {
                option(id = 1500001188, text = "面倒", romaji = "めんどう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_288.ogg")
                option(id = 1500001189, text = "学者", romaji = "がくしゃ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_282.ogg")
                option(id = 1500001190, text = "既に", romaji = "すでに", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_289.ogg")
            }
            challenge(id = 560000591, lessonId = 13037, type = ChallengeType.SELECT, question = "Which word means 'already'?", orderIndex = 15) {
                option(id = 1500001191, text = "学者", romaji = "がくしゃ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_282.ogg")
                option(id = 1500001192, text = "既に", romaji = "すでに", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_289.ogg")
                option(id = 1500001193, text = "成長", romaji = "せいちょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_283.ogg")
            }
            challenge(id = 560000592, lessonId = 13038, type = ChallengeType.INTRO, question = "existence", orderIndex = 0) {
                option(id = 1500001194, text = "存在", romaji = "そんざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_290.ogg")
            }
            challenge(id = 560000593, lessonId = 13038, type = ChallengeType.INTRO, question = "quarrel", orderIndex = 1) {
                option(id = 1500001195, text = "喧嘩", romaji = "けんか", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_291.ogg")
            }
            challenge(id = 560000594, lessonId = 13038, type = ChallengeType.INTRO, question = "to meet", orderIndex = 2) {
                option(id = 1500001196, text = "出会う", romaji = "であう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_292.ogg")
            }
            challenge(id = 560000595, lessonId = 13038, type = ChallengeType.INTRO, question = "art", orderIndex = 3) {
                option(id = 1500001197, text = "芸術", romaji = "げいじゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_293.ogg")
            }
            challenge(id = 560000596, lessonId = 13038, type = ChallengeType.INTRO, question = "pride", orderIndex = 4) {
                option(id = 1500001198, text = "誇り", romaji = "ほこり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_294.ogg")
            }
            challenge(id = 560000597, lessonId = 13038, type = ChallengeType.INTRO, question = "good", orderIndex = 5) {
                option(id = 1500001199, text = "宜しい", romaji = "よろしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_295.ogg")
            }
            challenge(id = 560000598, lessonId = 13038, type = ChallengeType.INTRO, question = "last night", orderIndex = 6) {
                option(id = 1500001200, text = "昨晩", romaji = "さくばん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_296.ogg")
            }
            challenge(id = 560000599, lessonId = 13038, type = ChallengeType.INTRO, question = "emotion", orderIndex = 7) {
                option(id = 1500001201, text = "感情", romaji = "かんじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_297.ogg")
            }
            challenge(id = 560000600, lessonId = 13038, type = ChallengeType.SELECT, question = "Which word means 'existence'?", orderIndex = 8) {
                option(id = 1500001202, text = "存在", romaji = "そんざい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_290.ogg")
                option(id = 1500001203, text = "出会う", romaji = "であう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_292.ogg")
                option(id = 1500001204, text = "喧嘩", romaji = "けんか", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_291.ogg")
            }
            challenge(id = 560000601, lessonId = 13038, type = ChallengeType.SELECT, question = "Which word means 'quarrel'?", orderIndex = 9) {
                option(id = 1500001205, text = "出会う", romaji = "であう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_292.ogg")
                option(id = 1500001206, text = "喧嘩", romaji = "けんか", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_291.ogg")
                option(id = 1500001207, text = "芸術", romaji = "げいじゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_293.ogg")
            }
            challenge(id = 560000602, lessonId = 13038, type = ChallengeType.SELECT, question = "Which word means 'to meet'?", orderIndex = 10) {
                option(id = 1500001208, text = "芸術", romaji = "げいじゅつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_293.ogg")
                option(id = 1500001209, text = "誇り", romaji = "ほこり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_294.ogg")
                option(id = 1500001210, text = "出会う", romaji = "であう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_292.ogg")
            }
            challenge(id = 560000603, lessonId = 13038, type = ChallengeType.SELECT, question = "Which word means 'art'?", orderIndex = 11) {
                option(id = 1500001211, text = "芸術", romaji = "げいじゅつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_293.ogg")
                option(id = 1500001212, text = "宜しい", romaji = "よろしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_295.ogg")
                option(id = 1500001213, text = "誇り", romaji = "ほこり", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_294.ogg")
            }
            challenge(id = 560000604, lessonId = 13038, type = ChallengeType.SELECT, question = "Which word means 'pride'?", orderIndex = 12) {
                option(id = 1500001214, text = "宜しい", romaji = "よろしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_295.ogg")
                option(id = 1500001215, text = "誇り", romaji = "ほこり", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_294.ogg")
                option(id = 1500001216, text = "昨晩", romaji = "さくばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_296.ogg")
            }
            challenge(id = 560000605, lessonId = 13038, type = ChallengeType.SELECT, question = "Which word means 'good'?", orderIndex = 13) {
                option(id = 1500001217, text = "感情", romaji = "かんじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_297.ogg")
                option(id = 1500001218, text = "昨晩", romaji = "さくばん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_296.ogg")
                option(id = 1500001219, text = "宜しい", romaji = "よろしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_295.ogg")
            }
            challenge(id = 560000606, lessonId = 13038, type = ChallengeType.SELECT, question = "Which word means 'last night'?", orderIndex = 14) {
                option(id = 1500001220, text = "昨晩", romaji = "さくばん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_296.ogg")
                option(id = 1500001221, text = "存在", romaji = "そんざい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_290.ogg")
                option(id = 1500001222, text = "感情", romaji = "かんじょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_297.ogg")
            }
            challenge(id = 560000607, lessonId = 13038, type = ChallengeType.SELECT, question = "Which word means 'emotion'?", orderIndex = 15) {
                option(id = 1500001223, text = "喧嘩", romaji = "けんか", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_291.ogg")
                option(id = 1500001224, text = "感情", romaji = "かんじょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_297.ogg")
                option(id = 1500001225, text = "存在", romaji = "そんざい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_290.ogg")
            }
            challenge(id = 560000608, lessonId = 13039, type = ChallengeType.INTRO, question = "to be", orderIndex = 0) {
                option(id = 1500001226, text = "御座る", romaji = "ござる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_298.ogg")
            }
            challenge(id = 560000609, lessonId = 13039, type = ChallengeType.INTRO, question = "to go to and from", orderIndex = 1) {
                option(id = 1500001227, text = "通う", romaji = "かよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_299.ogg")
            }
            challenge(id = 560000610, lessonId = 13039, type = ChallengeType.INTRO, question = "hope", orderIndex = 2) {
                option(id = 1500001228, text = "希望", romaji = "きぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_300.ogg")
            }
            challenge(id = 560000611, lessonId = 13039, type = ChallengeType.INTRO, question = "to fear", orderIndex = 3) {
                option(id = 1500001229, text = "恐れる", romaji = "おそれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_301.ogg")
            }
            challenge(id = 560000612, lessonId = 13039, type = ChallengeType.INTRO, question = "doctrine", orderIndex = 4) {
                option(id = 1500001230, text = "主義", romaji = "しゅぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_302.ogg")
            }
            challenge(id = 560000613, lessonId = 13039, type = ChallengeType.INTRO, question = "murder", orderIndex = 5) {
                option(id = 1500001231, text = "殺人", romaji = "さつじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_303.ogg")
            }
            challenge(id = 560000614, lessonId = 13039, type = ChallengeType.INTRO, question = "situation", orderIndex = 6) {
                option(id = 1500001232, text = "事態", romaji = "じたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_304.ogg")
            }
            challenge(id = 560000615, lessonId = 13039, type = ChallengeType.INTRO, question = "to strike", orderIndex = 7) {
                option(id = 1500001233, text = "叩く", romaji = "たたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_305.ogg")
            }
            challenge(id = 560000616, lessonId = 13039, type = ChallengeType.SELECT, question = "Which word means 'to be'?", orderIndex = 8) {
                option(id = 1500001234, text = "御座る", romaji = "ござる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_298.ogg")
                option(id = 1500001235, text = "希望", romaji = "きぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_300.ogg")
                option(id = 1500001236, text = "通う", romaji = "かよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_299.ogg")
            }
            challenge(id = 560000617, lessonId = 13039, type = ChallengeType.SELECT, question = "Which word means 'to go to and from'?", orderIndex = 9) {
                option(id = 1500001237, text = "希望", romaji = "きぼう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_300.ogg")
                option(id = 1500001238, text = "通う", romaji = "かよう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_299.ogg")
                option(id = 1500001239, text = "恐れる", romaji = "おそれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_301.ogg")
            }
            challenge(id = 560000618, lessonId = 13039, type = ChallengeType.SELECT, question = "Which word means 'hope'?", orderIndex = 10) {
                option(id = 1500001240, text = "主義", romaji = "しゅぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_302.ogg")
                option(id = 1500001241, text = "恐れる", romaji = "おそれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_301.ogg")
                option(id = 1500001242, text = "希望", romaji = "きぼう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_300.ogg")
            }
            challenge(id = 560000619, lessonId = 13039, type = ChallengeType.SELECT, question = "Which word means 'to fear'?", orderIndex = 11) {
                option(id = 1500001243, text = "恐れる", romaji = "おそれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_301.ogg")
                option(id = 1500001244, text = "主義", romaji = "しゅぎ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_302.ogg")
                option(id = 1500001245, text = "殺人", romaji = "さつじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_303.ogg")
            }
            challenge(id = 560000620, lessonId = 13039, type = ChallengeType.SELECT, question = "Which word means 'doctrine'?", orderIndex = 12) {
                option(id = 1500001246, text = "事態", romaji = "じたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_304.ogg")
                option(id = 1500001247, text = "主義", romaji = "しゅぎ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_302.ogg")
                option(id = 1500001248, text = "殺人", romaji = "さつじん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_303.ogg")
            }
            challenge(id = 560000621, lessonId = 13039, type = ChallengeType.SELECT, question = "Which word means 'murder'?", orderIndex = 13) {
                option(id = 1500001249, text = "事態", romaji = "じたい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_304.ogg")
                option(id = 1500001250, text = "叩く", romaji = "たたく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_305.ogg")
                option(id = 1500001251, text = "殺人", romaji = "さつじん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_303.ogg")
            }
            challenge(id = 560000622, lessonId = 13039, type = ChallengeType.SELECT, question = "Which word means 'situation'?", orderIndex = 14) {
                option(id = 1500001252, text = "事態", romaji = "じたい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_304.ogg")
                option(id = 1500001253, text = "叩く", romaji = "たたく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_305.ogg")
                option(id = 1500001254, text = "御座る", romaji = "ござる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_298.ogg")
            }
            challenge(id = 560000623, lessonId = 13039, type = ChallengeType.SELECT, question = "Which word means 'to strike'?", orderIndex = 15) {
                option(id = 1500001255, text = "御座る", romaji = "ござる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_298.ogg")
                option(id = 1500001256, text = "叩く", romaji = "たたく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_305.ogg")
                option(id = 1500001257, text = "通う", romaji = "かよう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_299.ogg")
            }
            challenge(id = 560000624, lessonId = 13040, type = ChallengeType.INTRO, question = "diligent", orderIndex = 0) {
                option(id = 1500001258, text = "勤勉", romaji = "きんべん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_306.ogg")
            }
            challenge(id = 560000625, lessonId = 13040, type = ChallengeType.INTRO, question = "first", orderIndex = 1) {
                option(id = 1500001259, text = "先ず", romaji = "まず", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_307.ogg")
            }
            challenge(id = 560000626, lessonId = 13040, type = ChallengeType.INTRO, question = "to go around", orderIndex = 2) {
                option(id = 1500001260, text = "回る", romaji = "めぐる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_308.ogg")
            }
            challenge(id = 560000627, lessonId = 13040, type = ChallengeType.INTRO, question = "Fuji", orderIndex = 3) {
                option(id = 1500001261, text = "フジ", romaji = "ふじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_309.ogg")
            }
            challenge(id = 560000628, lessonId = 13040, type = ChallengeType.INTRO, question = "excluding", orderIndex = 4) {
                option(id = 1500001262, text = "以外", romaji = "いがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_310.ogg")
            }
            challenge(id = 560000629, lessonId = 13040, type = ChallengeType.INTRO, question = "language", orderIndex = 5) {
                option(id = 1500001263, text = "言語", romaji = "げんご", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_311.ogg")
            }
            challenge(id = 560000630, lessonId = 13040, type = ChallengeType.INTRO, question = "to wave", orderIndex = 6) {
                option(id = 1500001264, text = "振る", romaji = "ふる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_312.ogg")
            }
            challenge(id = 560000631, lessonId = 13040, type = ChallengeType.INTRO, question = "consideration", orderIndex = 7) {
                option(id = 1500001265, text = "考慮", romaji = "こうりょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_313.ogg")
            }
            challenge(id = 560000632, lessonId = 13040, type = ChallengeType.SELECT, question = "Which word means 'diligent'?", orderIndex = 8) {
                option(id = 1500001266, text = "勤勉", romaji = "きんべん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_306.ogg")
                option(id = 1500001267, text = "先ず", romaji = "まず", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_307.ogg")
                option(id = 1500001268, text = "回る", romaji = "めぐる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_308.ogg")
            }
            challenge(id = 560000633, lessonId = 13040, type = ChallengeType.SELECT, question = "Which word means 'first'?", orderIndex = 9) {
                option(id = 1500001269, text = "フジ", romaji = "ふじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_309.ogg")
                option(id = 1500001270, text = "先ず", romaji = "まず", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_307.ogg")
                option(id = 1500001271, text = "回る", romaji = "めぐる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_308.ogg")
            }
            challenge(id = 560000634, lessonId = 13040, type = ChallengeType.SELECT, question = "Which word means 'to go around'?", orderIndex = 10) {
                option(id = 1500001272, text = "フジ", romaji = "ふじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_309.ogg")
                option(id = 1500001273, text = "以外", romaji = "いがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_310.ogg")
                option(id = 1500001274, text = "回る", romaji = "めぐる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_308.ogg")
            }
            challenge(id = 560000635, lessonId = 13040, type = ChallengeType.SELECT, question = "Which word means 'Fuji'?", orderIndex = 11) {
                option(id = 1500001275, text = "フジ", romaji = "ふじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_309.ogg")
                option(id = 1500001276, text = "以外", romaji = "いがい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_310.ogg")
                option(id = 1500001277, text = "言語", romaji = "げんご", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_311.ogg")
            }
            challenge(id = 560000636, lessonId = 13040, type = ChallengeType.SELECT, question = "Which word means 'excluding'?", orderIndex = 12) {
                option(id = 1500001278, text = "振る", romaji = "ふる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_312.ogg")
                option(id = 1500001279, text = "以外", romaji = "いがい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_310.ogg")
                option(id = 1500001280, text = "言語", romaji = "げんご", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_311.ogg")
            }
            challenge(id = 560000637, lessonId = 13040, type = ChallengeType.SELECT, question = "Which word means 'language'?", orderIndex = 13) {
                option(id = 1500001281, text = "振る", romaji = "ふる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_312.ogg")
                option(id = 1500001282, text = "考慮", romaji = "こうりょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_313.ogg")
                option(id = 1500001283, text = "言語", romaji = "げんご", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_311.ogg")
            }
            challenge(id = 560000638, lessonId = 13040, type = ChallengeType.SELECT, question = "Which word means 'to wave'?", orderIndex = 14) {
                option(id = 1500001284, text = "振る", romaji = "ふる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_312.ogg")
                option(id = 1500001285, text = "勤勉", romaji = "きんべん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_306.ogg")
                option(id = 1500001286, text = "考慮", romaji = "こうりょ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_313.ogg")
            }
            challenge(id = 560000639, lessonId = 13040, type = ChallengeType.SELECT, question = "Which word means 'consideration'?", orderIndex = 15) {
                option(id = 1500001287, text = "先ず", romaji = "まず", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_307.ogg")
                option(id = 1500001288, text = "考慮", romaji = "こうりょ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_313.ogg")
                option(id = 1500001289, text = "勤勉", romaji = "きんべん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_306.ogg")
            }
            challenge(id = 560000640, lessonId = 13041, type = ChallengeType.INTRO, question = "trouble", orderIndex = 0) {
                option(id = 1500001290, text = "苦労", romaji = "くろう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_314.ogg")
            }
            challenge(id = 560000641, lessonId = 13041, type = ChallengeType.INTRO, question = "proposal", orderIndex = 1) {
                option(id = 1500001291, text = "申し出", romaji = "もうしで", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_315.ogg")
            }
            challenge(id = 560000642, lessonId = 13041, type = ChallengeType.INTRO, question = "state of affairs", orderIndex = 2) {
                option(id = 1500001292, text = "状況", romaji = "じょうきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_316.ogg")
            }
            challenge(id = 560000643, lessonId = 13041, type = ChallengeType.INTRO, question = "nightclub", orderIndex = 3) {
                option(id = 1500001293, text = "クラブ", romaji = "くらぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_317.ogg")
            }
            challenge(id = 560000644, lessonId = 13041, type = ChallengeType.INTRO, question = "news", orderIndex = 4) {
                option(id = 1500001294, text = "便り", romaji = "たより", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_318.ogg")
            }
            challenge(id = 560000645, lessonId = 13041, type = ChallengeType.INTRO, question = "thanks", orderIndex = 5) {
                option(id = 1500001295, text = "感謝", romaji = "かんしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_319.ogg")
            }
            challenge(id = 560000646, lessonId = 13041, type = ChallengeType.INTRO, question = "to take", orderIndex = 6) {
                option(id = 1500001296, text = "奪う", romaji = "うばう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_320.ogg")
            }
            challenge(id = 560000647, lessonId = 13041, type = ChallengeType.INTRO, question = "hindrance", orderIndex = 7) {
                option(id = 1500001297, text = "邪魔", romaji = "じゃま", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_321.ogg")
            }
            challenge(id = 560000648, lessonId = 13041, type = ChallengeType.SELECT, question = "Which word means 'trouble'?", orderIndex = 8) {
                option(id = 1500001298, text = "苦労", romaji = "くろう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_314.ogg")
                option(id = 1500001299, text = "状況", romaji = "じょうきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_316.ogg")
                option(id = 1500001300, text = "申し出", romaji = "もうしで", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_315.ogg")
            }
            challenge(id = 560000649, lessonId = 13041, type = ChallengeType.SELECT, question = "Which word means 'proposal'?", orderIndex = 9) {
                option(id = 1500001301, text = "クラブ", romaji = "くらぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_317.ogg")
                option(id = 1500001302, text = "申し出", romaji = "もうしで", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_315.ogg")
                option(id = 1500001303, text = "状況", romaji = "じょうきょう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_316.ogg")
            }
            challenge(id = 560000650, lessonId = 13041, type = ChallengeType.SELECT, question = "Which word means 'state of affairs'?", orderIndex = 10) {
                option(id = 1500001304, text = "クラブ", romaji = "くらぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_317.ogg")
                option(id = 1500001305, text = "便り", romaji = "たより", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_318.ogg")
                option(id = 1500001306, text = "状況", romaji = "じょうきょう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_316.ogg")
            }
            challenge(id = 560000651, lessonId = 13041, type = ChallengeType.SELECT, question = "Which word means 'nightclub'?", orderIndex = 11) {
                option(id = 1500001307, text = "クラブ", romaji = "くらぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_317.ogg")
                option(id = 1500001308, text = "便り", romaji = "たより", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_318.ogg")
                option(id = 1500001309, text = "感謝", romaji = "かんしゃ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_319.ogg")
            }
            challenge(id = 560000652, lessonId = 13041, type = ChallengeType.SELECT, question = "Which word means 'news'?", orderIndex = 12) {
                option(id = 1500001310, text = "奪う", romaji = "うばう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_320.ogg")
                option(id = 1500001311, text = "便り", romaji = "たより", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_318.ogg")
                option(id = 1500001312, text = "感謝", romaji = "かんしゃ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_319.ogg")
            }
            challenge(id = 560000653, lessonId = 13041, type = ChallengeType.SELECT, question = "Which word means 'thanks'?", orderIndex = 13) {
                option(id = 1500001313, text = "奪う", romaji = "うばう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_320.ogg")
                option(id = 1500001314, text = "邪魔", romaji = "じゃま", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_321.ogg")
                option(id = 1500001315, text = "感謝", romaji = "かんしゃ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_319.ogg")
            }
            challenge(id = 560000654, lessonId = 13041, type = ChallengeType.SELECT, question = "Which word means 'to take'?", orderIndex = 14) {
                option(id = 1500001316, text = "奪う", romaji = "うばう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_320.ogg")
                option(id = 1500001317, text = "苦労", romaji = "くろう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_314.ogg")
                option(id = 1500001318, text = "邪魔", romaji = "じゃま", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_321.ogg")
            }
            challenge(id = 560000655, lessonId = 13041, type = ChallengeType.SELECT, question = "Which word means 'hindrance'?", orderIndex = 15) {
                option(id = 1500001319, text = "申し出", romaji = "もうしで", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_315.ogg")
                option(id = 1500001320, text = "邪魔", romaji = "じゃま", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_321.ogg")
                option(id = 1500001321, text = "苦労", romaji = "くろう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_314.ogg")
            }
            challenge(id = 560000656, lessonId = 13042, type = ChallengeType.INTRO, question = "to make war", orderIndex = 0) {
                option(id = 1500001322, text = "戦う", romaji = "たたかう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_322.ogg")
            }
            challenge(id = 560000657, lessonId = 13042, type = ChallengeType.INTRO, question = "practice", orderIndex = 1) {
                option(id = 1500001323, text = "練習", romaji = "れんしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_323.ogg")
            }
            challenge(id = 560000658, lessonId = 13042, type = ChallengeType.INTRO, question = "the other day", orderIndex = 2) {
                option(id = 1500001324, text = "先日", romaji = "せんじつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_324.ogg")
            }
            challenge(id = 560000659, lessonId = 13042, type = ChallengeType.INTRO, question = "weekend", orderIndex = 3) {
                option(id = 1500001325, text = "週末", romaji = "しゅうまつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_325.ogg")
            }
            challenge(id = 560000660, lessonId = 13042, type = ChallengeType.INTRO, question = "cute", orderIndex = 4) {
                option(id = 1500001326, text = "可愛い", romaji = "かわいい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_326.ogg")
            }
            challenge(id = 560000661, lessonId = 13042, type = ChallengeType.INTRO, question = "to clear up", orderIndex = 5) {
                option(id = 1500001327, text = "晴れる", romaji = "はれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_327.ogg")
            }
            challenge(id = 560000662, lessonId = 13042, type = ChallengeType.INTRO, question = "ball", orderIndex = 6) {
                option(id = 1500001328, text = "ボール", romaji = "ぼーる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_328.ogg")
            }
            challenge(id = 560000663, lessonId = 13042, type = ChallengeType.INTRO, question = "at that time", orderIndex = 7) {
                option(id = 1500001329, text = "当時", romaji = "とうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_329.ogg")
            }
            challenge(id = 560000664, lessonId = 13042, type = ChallengeType.SELECT, question = "Which word means 'to make war'?", orderIndex = 8) {
                option(id = 1500001330, text = "戦う", romaji = "たたかう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_322.ogg")
                option(id = 1500001331, text = "先日", romaji = "せんじつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_324.ogg")
                option(id = 1500001332, text = "練習", romaji = "れんしゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_323.ogg")
            }
            challenge(id = 560000665, lessonId = 13042, type = ChallengeType.SELECT, question = "Which word means 'practice'?", orderIndex = 9) {
                option(id = 1500001333, text = "先日", romaji = "せんじつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_324.ogg")
                option(id = 1500001334, text = "練習", romaji = "れんしゅう", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_323.ogg")
                option(id = 1500001335, text = "週末", romaji = "しゅうまつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_325.ogg")
            }
            challenge(id = 560000666, lessonId = 13042, type = ChallengeType.SELECT, question = "Which word means 'the other day'?", orderIndex = 10) {
                option(id = 1500001336, text = "可愛い", romaji = "かわいい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_326.ogg")
                option(id = 1500001337, text = "週末", romaji = "しゅうまつ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_325.ogg")
                option(id = 1500001338, text = "先日", romaji = "せんじつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_324.ogg")
            }
            challenge(id = 560000667, lessonId = 13042, type = ChallengeType.SELECT, question = "Which word means 'weekend'?", orderIndex = 11) {
                option(id = 1500001339, text = "週末", romaji = "しゅうまつ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_325.ogg")
                option(id = 1500001340, text = "可愛い", romaji = "かわいい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_326.ogg")
                option(id = 1500001341, text = "晴れる", romaji = "はれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_327.ogg")
            }
            challenge(id = 560000668, lessonId = 13042, type = ChallengeType.SELECT, question = "Which word means 'cute'?", orderIndex = 12) {
                option(id = 1500001342, text = "ボール", romaji = "ぼーる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_328.ogg")
                option(id = 1500001343, text = "可愛い", romaji = "かわいい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_326.ogg")
                option(id = 1500001344, text = "晴れる", romaji = "はれる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_327.ogg")
            }
            challenge(id = 560000669, lessonId = 13042, type = ChallengeType.SELECT, question = "Which word means 'to clear up'?", orderIndex = 13) {
                option(id = 1500001345, text = "ボール", romaji = "ぼーる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_328.ogg")
                option(id = 1500001346, text = "当時", romaji = "とうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_329.ogg")
                option(id = 1500001347, text = "晴れる", romaji = "はれる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_327.ogg")
            }
            challenge(id = 560000670, lessonId = 13042, type = ChallengeType.SELECT, question = "Which word means 'ball'?", orderIndex = 14) {
                option(id = 1500001348, text = "ボール", romaji = "ぼーる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_328.ogg")
                option(id = 1500001349, text = "当時", romaji = "とうじ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_329.ogg")
                option(id = 1500001350, text = "戦う", romaji = "たたかう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_322.ogg")
            }
            challenge(id = 560000671, lessonId = 13042, type = ChallengeType.SELECT, question = "Which word means 'at that time'?", orderIndex = 15) {
                option(id = 1500001351, text = "戦う", romaji = "たたかう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_322.ogg")
                option(id = 1500001352, text = "当時", romaji = "とうじ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_329.ogg")
                option(id = 1500001353, text = "練習", romaji = "れんしゅう", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_323.ogg")
            }
            challenge(id = 560000672, lessonId = 13043, type = ChallengeType.INTRO, question = "to draw", orderIndex = 0) {
                option(id = 1500001354, text = "描く", romaji = "えがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_330.ogg")
            }
            challenge(id = 560000673, lessonId = 13043, type = ChallengeType.INTRO, question = "grandmother", orderIndex = 1) {
                option(id = 1500001355, text = "祖母", romaji = "そぼ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_331.ogg")
            }
            challenge(id = 560000674, lessonId = 13043, type = ChallengeType.INTRO, question = "particularly", orderIndex = 2) {
                option(id = 1500001356, text = "特に", romaji = "とくに", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_332.ogg")
            }
            challenge(id = 560000675, lessonId = 13043, type = ChallengeType.INTRO, question = "to shout", orderIndex = 3) {
                option(id = 1500001357, text = "叫ぶ", romaji = "さけぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_333.ogg")
            }
            challenge(id = 560000676, lessonId = 13043, type = ChallengeType.INTRO, question = "to match", orderIndex = 4) {
                option(id = 1500001358, text = "合わせる", romaji = "あわせる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_334.ogg")
            }
            challenge(id = 560000677, lessonId = 13043, type = ChallengeType.INTRO, question = "detailed", orderIndex = 5) {
                option(id = 1500001359, text = "詳しい", romaji = "くわしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_335.ogg")
            }
            challenge(id = 560000678, lessonId = 13043, type = ChallengeType.INTRO, question = "days (duration)", orderIndex = 6) {
                option(id = 1500001360, text = "日間", romaji = "にちかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_336.ogg")
            }
            challenge(id = 560000679, lessonId = 13043, type = ChallengeType.INTRO, question = "to shine", orderIndex = 7) {
                option(id = 1500001361, text = "輝く", romaji = "かがやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_337.ogg")
            }
            challenge(id = 560000680, lessonId = 13043, type = ChallengeType.SELECT, question = "Which word means 'to draw'?", orderIndex = 8) {
                option(id = 1500001362, text = "描く", romaji = "えがく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_330.ogg")
                option(id = 1500001363, text = "特に", romaji = "とくに", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_332.ogg")
                option(id = 1500001364, text = "祖母", romaji = "そぼ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_331.ogg")
            }
            challenge(id = 560000681, lessonId = 13043, type = ChallengeType.SELECT, question = "Which word means 'grandmother'?", orderIndex = 9) {
                option(id = 1500001365, text = "叫ぶ", romaji = "さけぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_333.ogg")
                option(id = 1500001366, text = "祖母", romaji = "そぼ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_331.ogg")
                option(id = 1500001367, text = "特に", romaji = "とくに", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_332.ogg")
            }
            challenge(id = 560000682, lessonId = 13043, type = ChallengeType.SELECT, question = "Which word means 'particularly'?", orderIndex = 10) {
                option(id = 1500001368, text = "叫ぶ", romaji = "さけぶ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_333.ogg")
                option(id = 1500001369, text = "合わせる", romaji = "あわせる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_334.ogg")
                option(id = 1500001370, text = "特に", romaji = "とくに", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_332.ogg")
            }
            challenge(id = 560000683, lessonId = 13043, type = ChallengeType.SELECT, question = "Which word means 'to shout'?", orderIndex = 11) {
                option(id = 1500001371, text = "叫ぶ", romaji = "さけぶ", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_333.ogg")
                option(id = 1500001372, text = "合わせる", romaji = "あわせる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_334.ogg")
                option(id = 1500001373, text = "詳しい", romaji = "くわしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_335.ogg")
            }
            challenge(id = 560000684, lessonId = 13043, type = ChallengeType.SELECT, question = "Which word means 'to match'?", orderIndex = 12) {
                option(id = 1500001374, text = "日間", romaji = "にちかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_336.ogg")
                option(id = 1500001375, text = "合わせる", romaji = "あわせる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_334.ogg")
                option(id = 1500001376, text = "詳しい", romaji = "くわしい", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_335.ogg")
            }
            challenge(id = 560000685, lessonId = 13043, type = ChallengeType.SELECT, question = "Which word means 'detailed'?", orderIndex = 13) {
                option(id = 1500001377, text = "日間", romaji = "にちかん", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_336.ogg")
                option(id = 1500001378, text = "輝く", romaji = "かがやく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_337.ogg")
                option(id = 1500001379, text = "詳しい", romaji = "くわしい", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_335.ogg")
            }
            challenge(id = 560000686, lessonId = 13043, type = ChallengeType.SELECT, question = "Which word means 'days (duration)'?", orderIndex = 14) {
                option(id = 1500001380, text = "日間", romaji = "にちかん", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_336.ogg")
                option(id = 1500001381, text = "描く", romaji = "えがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_330.ogg")
                option(id = 1500001382, text = "輝く", romaji = "かがやく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_337.ogg")
            }
            challenge(id = 560000687, lessonId = 13043, type = ChallengeType.SELECT, question = "Which word means 'to shine'?", orderIndex = 15) {
                option(id = 1500001383, text = "描く", romaji = "えがく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_330.ogg")
                option(id = 1500001384, text = "輝く", romaji = "かがやく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_337.ogg")
                option(id = 1500001385, text = "祖母", romaji = "そぼ", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_331.ogg")
            }
            challenge(id = 560000688, lessonId = 13044, type = ChallengeType.INTRO, question = "accurate", orderIndex = 0) {
                option(id = 1500001386, text = "正確", romaji = "せいかく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_338.ogg")
            }
            challenge(id = 560000689, lessonId = 13044, type = ChallengeType.INTRO, question = "to rely on", orderIndex = 1) {
                option(id = 1500001387, text = "頼る", romaji = "たよる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_339.ogg")
            }
            challenge(id = 560000690, lessonId = 13044, type = ChallengeType.SELECT, question = "Which word means 'accurate'?", orderIndex = 2) {
                option(id = 1500001388, text = "正確", romaji = "せいかく", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_338.ogg")
                option(id = 1500001389, text = "頼る", romaji = "たよる", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_339.ogg")
            }
            challenge(id = 560000691, lessonId = 13044, type = ChallengeType.SELECT, question = "Which word means 'to rely on'?", orderIndex = 3) {
                option(id = 1500001390, text = "正確", romaji = "せいかく", correct = false, audioSrc = "asset:///audio/ja/ja_n3_vocab_338.ogg")
                option(id = 1500001391, text = "頼る", romaji = "たよる", correct = true, audioSrc = "asset:///audio/ja/ja_n3_vocab_339.ogg")
            }
            challenge(id = 560000692, lessonId = 13045, type = ChallengeType.STORY, question = "What did the father do?", orderIndex = 0, passageId = 32000005) {
                option(id = 1500001392, text = "Left his company and started a new job", correct = true)
                option(id = 1500001393, text = "Retired early and moved to a quiet village", correct = false)
                option(id = 1500001394, text = "Opened a shop", correct = false)
            }
            challenge(id = 560000693, lessonId = 13045, type = ChallengeType.STORY, question = "How did he learn the work?", orderIndex = 1, passageId = 32000005) {
                option(id = 1500001395, text = "By consulting colleagues", correct = true)
                option(id = 1500001396, text = "By reading old manuals by himself", correct = false)
                option(id = 1500001397, text = "Alone at night", correct = false)
            }
            challenge(id = 560000694, lessonId = 13045, type = ChallengeType.STORY, question = "What does the father say is important?", orderIndex = 2, passageId = 32000005) {
                option(id = 1500001398, text = "A challenging spirit", correct = true)
                option(id = 1500001399, text = "High salary", correct = false)
                option(id = 1500001400, text = "Short hours", correct = false)
            }
            challenge(id = 560000695, lessonId = 13045, type = ChallengeType.STORY, question = "When is the festival held?", orderIndex = 3, passageId = 32000006) {
                option(id = 1500001401, text = "Every autumn", correct = true)
                option(id = 1500001402, text = "Every spring", correct = false)
                option(id = 1500001403, text = "Every winter", correct = false)
            }
            challenge(id = 560000696, lessonId = 13045, type = ChallengeType.STORY, question = "What do children do at the festival?", orderIndex = 4, passageId = 32000006) {
                option(id = 1500001404, text = "Beat drums and dance", correct = true)
                option(id = 1500001405, text = "Sell tickets", correct = false)
                option(id = 1500001406, text = "Cook food", correct = false)
            }
            challenge(id = 560000697, lessonId = 13045, type = ChallengeType.STORY, question = "Why is the festival important?", orderIndex = 5, passageId = 32000006) {
                option(id = 1500001407, text = "It deepens local connections", correct = true)
                option(id = 1500001408, text = "It raises prices", correct = false)
                option(id = 1500001409, text = "It keeps the local shrine closed all autumn", correct = false)
            }
            challenge(id = 560000698, lessonId = 13045, type = ChallengeType.STORY, question = "How long was the study abroad?", orderIndex = 6, passageId = 32000007) {
                option(id = 1500001410, text = "One year", correct = true)
                option(id = 1500001411, text = "Six months", correct = false)
                option(id = 1500001412, text = "Three years", correct = false)
            }
            challenge(id = 560000699, lessonId = 13045, type = ChallengeType.STORY, question = "Who helped the speaker?", orderIndex = 7, passageId = 32000007) {
                option(id = 1500001413, text = "The host family", correct = true)
                option(id = 1500001414, text = "A teacher only", correct = false)
                option(id = 1500001415, text = "Classmates only", correct = false)
            }
            challenge(id = 560000700, lessonId = 13045, type = ChallengeType.STORY, question = "What did the speaker learn?", orderIndex = 8, passageId = 32000007) {
                option(id = 1500001416, text = "Respecting different cultures", correct = true)
                option(id = 1500001417, text = "Speaking perfectly", correct = false)
                option(id = 1500001418, text = "Living alone", correct = false)
            }
            challenge(id = 560000701, lessonId = 13045, type = ChallengeType.STORY, question = "What is needed as ageing progresses?", orderIndex = 9, passageId = 32000008) {
                option(id = 1500001419, text = "Nearby hospitals and shops", correct = true)
                option(id = 1500001420, text = "More cars", correct = false)
                option(id = 1500001421, text = "Taller buildings only", correct = false)
            }
            challenge(id = 560000702, lessonId = 13045, type = ChallengeType.STORY, question = "How can people live without cars?", orderIndex = 10, passageId = 32000008) {
                option(id = 1500001422, text = "By improving public transport", correct = true)
                option(id = 1500001423, text = "By walking everywhere", correct = false)
                option(id = 1500001424, text = "By cycling only", correct = false)
            }
            challenge(id = 560000703, lessonId = 13045, type = ChallengeType.STORY, question = "What is the first step to a safe town?", orderIndex = 11, passageId = 32000008) {
                option(id = 1500001425, text = "Residents discussing priorities", correct = true)
                option(id = 1500001426, text = "Building a large shopping mall downtown", correct = false)
                option(id = 1500001427, text = "Planting trees", correct = false)
            }
            challenge(id = 560001002, lessonId = 13045, type = ChallengeType.SELECT, question = "Choose the verb when someone politely receives help from a friend: '私は友達に手伝って ___。'", orderIndex = 12, heldOut = true, grammaticalFocus = "ja.giving_receiving", ruleText = "Receiving a favour takes 〜てもらいました. あげました means giving to someone else, and くれる has the giver as subject.") {
                option(id = 1500002008, text = "もらいました", correct = true)
                option(id = 1500002009, text = "あげました", correct = false, errorTag = "WRONG_FORM")
                option(id = 1500002010, text = "くれる", correct = false, errorTag = "WRONG_REGISTER")
            }
            challenge(id = 560001003, lessonId = 13045, type = ChallengeType.SELECT, question = "Choose the potential form of 書く ('can write').", orderIndex = 13, heldOut = true, grammaticalFocus = "ja.potential", ruleText = "Godan potential changes く → ける: 書ける. 書く is the dictionary form, and 書いた is past tense.") {
                option(id = 1500002012, text = "書ける", correct = true)
                option(id = 1500002013, text = "書く", correct = false, errorTag = "WRONG_FORM")
                option(id = 1500002014, text = "書いた", correct = false, errorTag = "WRONG_TENSE")
            }
            passage(id = 32000005, title = "新しい仕事", body = "父は長年勤めた会社を辞め、新しい仕事を始めました。最初は不安もありましたが、仲間に相談しながら仕事を覚え、今では責任ある立場を任されています。新しい環境に慣れるまでには時間がかかりますが、挑戦する気持ちが大切だと父は言います。家族も応援していて、週末には一緒に散歩を楽しむ時間が増えました。新しい挑戦は、視野を広げてくれると思います。", orderIndex = 0, lessonId = 13045, audioSrc = "asset:///audio/ja/ja_n3_passage_32000005.ogg")
            passage(id = 32000006, title = "地域の祭り", body = "毎年秋になると、地域の祭りが開かれます。神社には屋台が並び、地元の特産品を売る店も出ます。子どもたちが太鼓をたたいたり、踊ったりする姿は、訪れた人を楽しませます。祭りは、普段は会わない近所の人と話す機会にもなります。地域のつながりを深める大切な行事です。祭りの準備には、若い人から高齢者まで参加します。", orderIndex = 1, lessonId = 13045, audioSrc = "asset:///audio/ja/ja_n3_passage_32000006.ogg")
            passage(id = 32000007, title = "留学の経験", body = "高校時代に一年間、海外に留学した経験は、私にとって大きな転機になりました。最初は言葉の壁に悩みましたが、ホストファミリーに助けられ、少しずつ会話ができるようになりました。今では、その経験が進路を考える力になっています。異なる文化を尊重することの大切さを学んだことは、生涯の財産だと思います。その経験は、今も私の考え方の土台になっています。", orderIndex = 2, lessonId = 13045, audioSrc = "asset:///audio/ja/ja_n3_passage_32000007.ogg")
            passage(id = 32000008, title = "将来の都市", body = "将来の都市は、今より便利で環境に優しい姿が求められています。高齢化が進む中、病院や買い物施設を近くに整えるまちづくりが進んでいます。また、公共交通を充実させれば、車に頼らない生活も可能になります。住民が話し合い、優先順位を決めることが、誰もが安心して暮らせるまちへの第一歩です。持続可能な都市づくりが、今、強く求められています。", orderIndex = 3, lessonId = 13045, audioSrc = "asset:///audio/ja/ja_n3_passage_32000008.ogg")
        }
    )
}
