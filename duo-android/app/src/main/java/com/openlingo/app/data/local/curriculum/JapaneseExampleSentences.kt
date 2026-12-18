package com.openlingo.app.data.local.curriculum

import com.openlingo.app.data.local.entities.ChallengeEntity
import com.openlingo.app.data.local.entities.ChallengeOptionEntity
import com.openlingo.app.data.local.models.ChallengeType
import java.io.Reader

/** Tatoeba examples are loaded from the checked-in, attributed TSV at seed time. */
internal object JapaneseExampleSentences {
    data class Example(val sentence: String, val audioFile: String)

    fun read(reader: Reader): Map<String, Example> {
        val lines = reader.buffered().readLines().filter { it.isNotBlank() }
        require(lines.firstOrNull() == "level\tlemma\tsentence_id\tcontributor\tsentence\taudio_file") {
            "Bad Japanese example TSV header"
        }
        val examples = LinkedHashMap<String, Example>()
        for (line in lines.drop(1)) {
            val fields = line.split('\t', limit = 6)
            require(fields.size == 6 && fields.all { it.isNotBlank() }) { "Bad Japanese example row: $line" }
            val level = fields[0]
            val lemma = fields[1]
            val sentenceId = fields[2]
            val contributor = fields[3]
            val sentence = fields[4]
            val audioFile = fields[5]
            val isTatoeba = sentenceId.all(Char::isDigit) && contributor != "\\N"
            val isOriginal = sentenceId == "original" && contributor == "OpenLingo"
            require(level in setOf("N5", "N4", "N3", "N2") && (isTatoeba || isOriginal)) { "Bad Japanese example provenance: $line" }
            require(audioFile.matches(Regex("ja_example_[0-9]+\\.ogg"))) { "Bad Japanese example attribution/audio: $line" }
            require(examples.put(lemma, Example(sentence, audioFile)) == null) { "Duplicate Japanese example for $lemma" }
        }
        return examples
    }

    fun attach(
        challenges: List<ChallengeEntity>,
        options: List<ChallengeOptionEntity>,
        examples: Map<String, Example>,
    ): List<ChallengeEntity> {
        val correctByChallenge = options.filter { it.correct }.groupBy { it.challengeId }
        return challenges.map { challenge ->
            if (challenge.type != ChallengeType.INTRO || challenge.exampleSentence != null) return@map challenge
            val lemma = correctByChallenge[challenge.id]?.firstOrNull()?.text ?: return@map challenge
            val example = examples[lemma] ?: return@map challenge
            challenge.copy(
                exampleSentence = example.sentence,
                exampleAudioSrc = "asset:///audio/ja/${example.audioFile}",
            )
        }
    }

    fun attach(payload: ReadingUnitPayload, examples: Map<String, Example>): ReadingUnitPayload =
        payload.copy(challenges = attach(payload.challenges, payload.options, examples))

    fun attach(payload: UnitPayload, examples: Map<String, Example>): UnitPayload =
        payload.copy(challenges = attach(payload.challenges, payload.options, examples))
}
