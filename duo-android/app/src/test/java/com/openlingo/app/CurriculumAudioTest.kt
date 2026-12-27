package com.openlingo.app

import com.openlingo.app.data.local.curriculum.UnitPayload
import com.openlingo.app.data.local.models.ChallengeType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import com.openlingo.app.ui.DialogueCatalog
import java.io.File
import java.security.MessageDigest

/**
 * Audio integrity: every referenced clip exists in the bundle, LISTEN
 * challenges carry a playable clip, and declared readings match the audio.
 */
class CurriculumAudioTest {

    private val allPayloads: List<UnitPayload> = Corpus.allPayloads

    private val auditedJapaneseReadings = listOf(
        Triple(6300086, "見られる", "mirareru"),
        Triple(6300121, "見られる", "mirareru"),
        Triple(6300285, "見られる", "mirareru"),
        Triple(6300584, "待たせる", "mataseru"),
        Triple(6300586, "飲ませる", "nomaseru"),
        Triple(6400001, "雨が降ったら、家にいてください。", "ame ga futtara, ie ni ite kudasai"),
        Triple(6400002, "雨が降ると、家にいてください。", "ame ga furuto, ie ni ite kudasai"),
        Triple(6400003, "雨が降るたら、家にいてください。", "ame ga furutara, ie ni ite kudasai"),
        Triple(6400004, "雨が降りましたら、家にいてください。", "ame ga furimashitara, ie ni ite kudasai"),
        Triple(6400013, "仕事が終わったら、帰りましょう。", "shigoto ga owattara, kaerimashou"),
        Triple(6400014, "仕事が変わるなら、帰りましょう。", "shigoto ga kawarunara, kaerimashou"),
        Triple(6400015, "仕事が終われば、帰りましょう。", "shigoto ga owareba, kaerimashou"),
        Triple(6400016, "仕事が終わって、帰りましょう。", "shigoto ga owatte, kaerimashou"),
        Triple(6400065, "社長がお昼を召し上がります。", "shachou ga ohiru o meshiagarimasu"),
        Triple(6400066, "お昼をいただきます。", "ohiru o itadakimasu"),
        Triple(6400067, "社長がお昼を食べます。", "shachou ga ohiru o tabemasu"),
        Triple(6400068, "社長がお昼を食べなさいます。", "shachou ga ohiru o tabenasaimasu"),
        Triple(6400069, "部長が契約書をお読みになります。", "buchou ga keiyakusho o oyomi ni narimasu"),
        Triple(6400071, "部長が契約書をお読みます。", "buchou ga keiyakusho o oyomimasu"),
        Triple(6400076, "ご覧になる", "goran ni naru"),
        Triple(6400109, "私はその映画を見られます。", "watashi wa sono eiga o miraremasu"),
        Triple(6500061, "定休日", "teikyuubi"),
        Triple(6500072, "現金で払わなければなりません。", "genkin de harawanakereba narimasen"),
        Triple(6500074, "現金で払わなくてもいいです。", "genkin de harawanakutemo ii desu"),
        Triple(6500075, "現金で払わなかった。", "genkin de harawanakatta"),
        Triple(6500113, "領収書", "ryoushuusho"),
        Triple(6500153, "領収書", "ryoushuusho"),
        Triple(6500172, "領収書", "ryoushuusho"),
        Triple(7500013, "停留所", "teiryuujo"),
        Triple(7500053, "停留所", "teiryuujo"),
        Triple(7500073, "停留所", "teiryuujo"),
        Triple(7500220, "今日は風が強いです。", "kyou wa kaze ga tsuyoi desu"),
        Triple(7500221, "今日は風が強くです。", "kyou wa kaze ga tsuyoku desu"),
        Triple(7500222, "今日は風が強いでした。", "kyou wa kaze ga tsuyoi deshita"),
        Triple(20102, "千円", "sen'en"),
        Triple(20104, "千円", "sen'en"),
    )

    @Test
    fun `every referenced audio file exists in assets`() {
        val referenced = allPayloads.flatMap { it.challenges }.mapNotNull { it.audioSrc } +
            allPayloads.flatMap { it.challenges }.mapNotNull { it.exampleAudioSrc } +
            allPayloads.flatMap { it.options }.mapNotNull { it.audioSrc } +
            allPayloads.flatMap { it.passages }.mapNotNull { it.audioSrc } +
            DialogueCatalog.all.flatMap { it.lines }.mapNotNull { it.audioSrc }
        AudioAssets.assertAllExist(referenced)
    }

    @Test
    fun `every LISTEN challenge carries a clip that exists in assets`() {
        val available = AudioAssets.available
        val dead = allPayloads.flatMap { it.challenges }
            .filter { it.type == ChallengeType.LISTEN }
            .mapNotNull { challenge ->
                val src = challenge.audioSrc
                when {
                    src.isNullOrBlank() ->
                        "LISTEN challenge ${challenge.id} has no audioSrc, so the learner is told to tap what they hear and hears nothing"
                    src.removePrefix("asset:///audio/") !in available ->
                        "LISTEN challenge ${challenge.id} points at $src, which is not in assets"
                    else -> null
                }
            }
        assertEquals(
            "LISTEN challenges with no playable clip: $dead",
            emptyList<String>(),
            dead,
        )
    }

    @Test
    fun `a challenge with multiple correct options carries no challenge-level audio`() {
        val optionsByChallenge = allPayloads.flatMap { it.options }.groupBy { it.challengeId }
        val failures = mutableListOf<String>()

        allPayloads.flatMap { it.challenges }.forEach { challenge ->
            if (challenge.type == ChallengeType.WORD_BANK) return@forEach
            if (challenge.audioSrc == null) return@forEach
            val correctCount = optionsByChallenge[challenge.id].orEmpty().count { it.correct }
            if (correctCount > 1) {
                failures += "challenge ${challenge.id} (${challenge.type.rawValue}) has $correctCount correct options " +
                    "but carries audioSrc '${challenge.audioSrc}', which speaks one form as the answer"
            }
        }

        assertEquals(
            "multi-answer challenges carrying challenge-level audio: $failures",
            emptyList<String>(),
            failures,
        )
    }

    @Test
    fun `a japanese reading that the audio pronounces differently is declared as the audio says it`() {
        val optionsById = allPayloads.flatMap { it.options }.associateBy { it.id }
        val drifted = auditedJapaneseReadings.mapNotNull { (id, text, romaji) ->
            val option = optionsById[id] ?: return@mapNotNull "option $id is gone"
            if (option.text == text && option.romaji == romaji) {
                null
            } else {
                "option $id reads ${option.text} as '${option.romaji}', " +
                    "expected $text as '$romaji'"
            }
        }
        assertEquals(
            "declared readings that contradict the shipped audio",
            emptyList<String>(),
            drifted,
        )
    }

    @Test
    fun `the option that plays an audited clip declares the reading that clip pronounces`() {
        val audited = auditedJapaneseReadings
            .mapNotNull { (id, _, romaji) ->
                allPayloads.flatMap { it.options }
                    .firstOrNull { it.id == id && it.audioSrc != null }
                    ?.let { it.audioSrc!! to romaji }
            }
            .toMap()
        assertTrue("no audited clip-carrying option was found", audited.isNotEmpty())

        val optionsByAudio = allPayloads.flatMap { it.options }
            .filter { it.audioSrc != null }
            .groupBy { it.audioSrc }
        val mismatched = audited.filter { (audio, romaji) ->
            val declared = optionsByAudio[audio].orEmpty().mapNotNull { it.romaji }.distinct()
            declared.isNotEmpty() && romaji !in declared
        }
        assertEquals(
            "clips whose declaring option no longer states the audited reading",
            emptyMap<String, String>(),
            mismatched.toMap(),
        )
    }

    private data class AudioManifestRow(
        val lang: String,
        val voice: String,
        val text: String,
        val file: String,
        val sha256: String,
    )

    private fun readAudioManifest(): List<AudioManifestRow> {
        val manifest = File("../tools/audio/audio_manifest.tsv")
        assertTrue("audio manifest is missing at ${manifest.absolutePath}", manifest.isFile)
        val lines = manifest.readLines(Charsets.UTF_8).filter { it.isNotBlank() && !it.startsWith("#") }
        assertEquals(listOf("lang", "voice", "text", "file", "sha256"), lines.first().split("\t"))
        return lines.drop(1).map { line ->
            val parts = line.split("\t")
            assertEquals("bad manifest row: $line", 5, parts.size)
            AudioManifestRow(parts[0], parts[1], parts[2], parts[3], parts[4])
        }
    }

    @Test
    fun `every manifest clip exists matches its hash and declares the corpus text`() {
        val rows = readAudioManifest()
        assertTrue("audio manifest has no entries", rows.isNotEmpty())
        assertTrue("manifest should cover vocabulary, passages, Mexican, example, Japanese example and dialogue audio: ${rows.size}", rows.size >= 24000)
        assertTrue(
            "attributed Japanese examples must have bundled clips (3,300 examples share 2,607 distinct sentence clips)",
            rows.count { it.lang == "ja" && it.file.startsWith("ja_example_") } >= 2600,
        )
        assertTrue(
            "Mexican Spanish examples must have bundled es_mx clips",
            rows.count { it.lang == "es_mx" && it.file.startsWith("example_") } >= 4341,
        )
        assertEquals(
            "duplicate manifest entries",
            rows.size,
            rows.map { it.lang to it.file }.toSet().size,
        )
        val optionTextsByPath = mutableMapOf<String, MutableList<String>>()
        allPayloads.flatMap { it.options }.forEach { option ->
            val src = option.audioSrc ?: return@forEach
            if (src.startsWith("asset:///audio/")) {
                optionTextsByPath.getOrPut(src.removePrefix("asset:///audio/")) { mutableListOf() } += option.text
            }
        }
        allPayloads.flatMap { it.passages }.forEach { passage ->
            val src = passage.audioSrc ?: return@forEach
            if (src.startsWith("asset:///audio/")) {
                optionTextsByPath.getOrPut(src.removePrefix("asset:///audio/")) { mutableListOf() } += passage.body
            }
        }
        allPayloads.flatMap { it.challenges }.forEach { challenge ->
            val src = challenge.exampleAudioSrc ?: return@forEach
            if (src.startsWith("asset:///audio/")) {
                optionTextsByPath.getOrPut(src.removePrefix("asset:///audio/")) { mutableListOf() } += challenge.exampleSentence.orEmpty()
            }
        }
        DialogueCatalog.all.flatMap { it.lines }.forEach { line ->
            val src = line.audioSrc
            if (src.startsWith("asset:///audio/")) {
                optionTextsByPath.getOrPut(src.removePrefix("asset:///audio/")) { mutableListOf() } += line.text
            }
        }
        rows.forEach { row ->
            assertTrue("unsupported manifest lang ${row.lang}", row.lang in setOf("es", "es_mx", "ja"))
            assertTrue("manifest voice is empty for ${row.file}", row.voice.isNotBlank())
            val clip = File("src/main/assets/audio/${row.lang}/${row.file}")
            assertTrue("manifest clip missing from assets: ${row.lang}/${row.file}", clip.isFile)
            val digest = MessageDigest.getInstance("SHA-256")
                .digest(clip.readBytes())
                .joinToString("") { "%02x".format(it) }
            assertEquals("stale sha256 for ${row.file}", row.sha256, digest)
            val reference = "${row.lang}/${row.file}"
            val texts = optionTextsByPath[reference].orEmpty()
            assertTrue("manifest clip $reference is not referenced by any corpus option", texts.isNotEmpty())
            assertTrue(
                "manifest text '${row.text}' does not match any option for $reference: $texts",
                row.text in texts,
            )
        }
    }

    @Test
    fun `generated vocabulary units carry bundled clips for every word`() {
        val manifestRefs = readAudioManifest().map { "${it.lang}/${it.file}" }.toSet()
        var totalIntros = 0
        val vocabUnits = allPayloads.filter {
            it.unit.courseId == 1 && (it.unit.id in 10..19 || it.unit.id in 30..37)
        }
        assertTrue("no Spanish vocabulary units found", vocabUnits.isNotEmpty())
        vocabUnits.forEach { unit ->
            val vocabLessonIds = unit.lessons
                .filter { it.title.startsWith("Vocabulary:") }
                .map { it.id }
                .toSet()
            val vocabChallenges = unit.challenges.filter { it.lessonId in vocabLessonIds }
            val intros = vocabChallenges.filter { it.type == ChallengeType.INTRO }
            val selects = vocabChallenges.filter { it.type == ChallengeType.SELECT }
            totalIntros += intros.size
            assertTrue("unit ${unit.unit.id} has vocabulary lessons but no SELECT challenges", selects.isNotEmpty())
            val optionsByChallenge = unit.options.groupBy { it.challengeId }

            fun assertBundled(challengeId: Int, option: com.openlingo.app.data.local.entities.ChallengeOptionEntity) {
                val src = option.audioSrc
                assertTrue(
                    "vocabulary option ${option.id} (${option.text}) in unit ${unit.unit.id} challenge $challengeId has no bundled clip",
                    src != null && src.startsWith("asset:///audio/") && src.endsWith(".ogg"),
                )
                val ref = src!!.removePrefix("asset:///audio/")
                assertTrue("$ref is not declared in the audio manifest", ref in manifestRefs)
            }

            intros.forEach { challenge ->
                val options = optionsByChallenge[challenge.id].orEmpty()
                assertEquals("INTRO ${challenge.id} should have one option", 1, options.size)
                assertBundled(challenge.id, options.first())
            }
            selects.forEach { challenge ->
                val options = optionsByChallenge[challenge.id].orEmpty()
                assertTrue("SELECT ${challenge.id} has no options", options.isNotEmpty())
                options.forEach { assertBundled(challenge.id, it) }
            }
        }
        assertTrue("all 2,500 taught scope lemmas should have INTRO cards, found $totalIntros", totalIntros >= 2500)
    }

    @Test
    fun `every castilian reading passage carries a bundled clip`() {
        val manifestByRef = readAudioManifest().associateBy { "${it.lang}/${it.file}" }
        val passages = allPayloads.filter { it.unit.courseId == 1 }.flatMap { it.passages }
        assertEquals("Castilian graded passage count", 102, passages.size)
        val failures = passages.mapNotNull { passage ->
            val src = passage.audioSrc
            if (src == null || !src.startsWith("asset:///audio/") || !src.endsWith(".ogg")) {
                "passage ${passage.id} has no bundled clip"
            } else {
                val ref = src.removePrefix("asset:///audio/")
                val row = manifestByRef[ref]
                when {
                    row == null -> "passage ${passage.id} clip $ref is missing from the manifest"
                    row.text != passage.body -> "passage ${passage.id} manifest text does not match its body"
                    else -> null
                }
            }
        }
        assertEquals("Castilian reading passages missing or mismatched audio", emptyList<String>(), failures)
    }

}
