# Bundled audio budget and distribution decision

Status: **v1.19.0 (versionCode 44)**; signed APK `OpenLingo-1.19.0.apk` is 188,365,532 bytes (~179.6 MiB), SHA-256 `af8c12b8a77973c60132ab48c78234a8e8637573acd5525681018307dea0ee84`.

## Current bundle

| Metric | Value |
|---|---:|
| Audio clips on disk | 24,663 |
| Audio asset bytes | 181,134,259 (~172.74 MiB) |
| Clip directories | `es` 9,450 (67.25 MiB) · `es_mx` 8,985 (64.73 MiB) · `ja` 6,228 (40.76 MiB) |
| Manifest rows (`tools/audio/audio_manifest.tsv`) | 24,271 |
| Mexican Spanish example clips (`es_mx/example_*.ogg`) | 4,341 clips (24 kbps Opus) covering 4,483 Course 3 example attachments |
| Japanese example clips (`ja_example_*.ogg`) | 2,607 clips (24 kbps Opus) for 3,298 example sentences |
| Manifest hashes | SHA-256 per clip; checked by `CurriculumAudioTest` |
| Signed release APK | 188,365,532 bytes (~179.6 MiB), certificate `CN=OpenLingo, O=OpenLingo FOSS` |

Core speech is pre-rendered Kokoro-82M audio encoded as 24 kbps mono Opus for
every clip family (vocabulary, passages, examples, dialogues). The app has no
`INTERNET` permission, so optional on-demand downloading is impossible without
changing the privacy contract; device TTS is only a fallback for clips that are
absent.

## Decision

In **v1.19.0**, the project deliberately lifted the previous 145 MiB / ~150 MB
self-imposed APK target to bundle dedicated **Mexican Spanish (`es_mx`, Kokoro
`em_alex`)** clips for all **4,341** distinct Spanish example sentences (4,483
Course 3 example attachments, +41,614,079 bytes of Opus audio, +42,285,367 bytes
APK delta over v1.18.0). Course 3 now plays native Mexican-accented Kokoro
audio for vocabulary, passages, dialogues, and example sentences without reusing
Castilian example clips or falling back to device TTS for changed examples. The
release APK remains a single signed APK with bundled assets and zero network
download path.

*(Historical context: v1.15.6 kept unchanged Mexican example items shared on
Castilian clips to hold the APK at 140.0 MiB under the earlier 145 MiB cap.)*

## Checks

- `CurriculumAudioTest` verifies every referenced clip exists, manifest hashes
  and declared text match, Japanese examples are manifest-covered, and
  coverage thresholds are met.
- `tools/audio/generate_audio.py` is idempotent and records SHA-256 rows.
- Japanese example attribution is in `docs/curriculum-scope/japanese-examples.tsv`
  and `NOTICE`.

## Phase 2 audit (2026-12-17)

Measured from `app/src/main/assets/audio/**` and `tools/audio/audio_manifest.tsv`
at v1.11.0:

| Group | Clips | Bytes | Note |
|---|---:|---:|---|
| Example sentences (`es` + `es_mx` + `ja`) | 5,873 | 56,753,806 | already 24 kbps |
| Vocabulary word clips (`es`, `es_mx`, `ja`) | 9,772 | 35,917,874 | 32 kbps |
| Passage clips (245 passages across courses) | 245 | 33,629,447 | 32 kbps |
| Dialogue lines | 77 | 955,727 | 32 kbps |
| Legacy manifest clips | 24 | 83,844 | 32 kbps |
| Unmanifested legacy clips (early curriculum, still referenced) | 395 | 4,695,585 | not in manifest; do not delete |
| **Total assets on disk** | **16,386** | **132,036,283** | manifest covers 15,991 rows / 127,340,698 bytes |

Findings:

- **32→24 kbps on non-example clips** (70,586,892 bytes): expected saving
  ~25%, about **16.8 MiB** (17,646,723 bytes). Example clips are already 24 kbps.
- **Duplicate text/voice rows**: 472 groups of identical `(lang, voice, text)`
  hold 615 extra files worth **6,194,570 bytes (~5.9 MiB)**; most are one example
  sentence reused for two lemmas. Reclaiming it needs reference aliasing in the
  curriculum/audio plans, not just deleting files.
- **Gate status**: the v1.11.1 APK is 120,634,568 bytes (~115.0 MiB), 25 MiB
  below the 140 MiB gate under the 150 MB cap.

Result (v1.11.1): **re-encode executed** — all 10,118 non-example manifest
clips were transcoded in place to 24 kbps Opus with ffmpeg, manifest SHA-256
rows were refreshed, and `tools/audio/generate_audio.py` now defaults to
`--bitrate 24k`. Manifest-covered bytes fell 127,340,698 → 110,387,866
(−16,952,832 bytes, −16.2 MiB); total assets fell 132,036,283 → 115,083,451.
`CurriculumAudioTest` passes on the refreshed manifest. Duplicate-text dedupe
(472 groups, ~5.9 MiB) was **not** executed; it needs reference aliasing in the
curriculum/audio plans and can be revisited if size becomes tight. After the
v1.13 Japanese example fill (+292 clips; pre-Phase-3 snapshot): 16,678 clips /
118,061,544 bytes, manifest 16,283 rows; see the Phase 3 section below for the
v1.14.0 totals.

## Phase 3 content audio (2026-12-17)

Phase 3 added 4,435 new clips (new vocabulary, example, passage and
dialogue clips) while keeping 24 kbps mono Opus:

- Spanish B2 stretch (units 60–65): 1,130 Castilian + 1,129 Mexican word clips
  (one unchanged Mexican clip was already bundled), 1,130 example clips, 8
  Castilian + 8 Mexican passage clips.
- Japanese N3 growth (units 56–57): 388 word clips + 4 passage clips; Japanese N2
  (unit 58): 100 word clips + 2 passage clips; 488 new Japanese example rows.
- 8 new dialogues (48 lines).

Two B2 words that violated the Castilian dialect standard were replaced with
`tesis` (was `computador`) and `campeonato` (was `frutilla`), regenerating six
clips; no net clip count change.

**Deduplication:** identical Japanese example sentences now share the first
row's `ja_example_*.ogg` clip. 693 duplicate clips were deleted and removed from
the manifest, saving ~6.8 MiB; 3,300 examples map to 2,607 distinct clips.
`gen_japanese_examples.py` performs the same canonicalisation and the Japanese
QA accepts shared clips only when the sentence text matches exactly. Spanish
example duplicates (~1.4 MiB) remain a future optional dedupe.

Final bundle: **20,420 clips / 140,341,292 bytes (~133.8 MiB)**, manifest
**20,025** rows; v1.14.0 release APK **146,800,759 bytes (~140.0 MiB)**.
Phase 4 (v1.15.0) adds no audio: signed APK **146,817,143 bytes (~140.0 MiB)**.
Phase 5 (v1.15.1/v1.15.2) removes the unused Media3 `WAKE_LOCK` permission and adds no audio:
signed APK **146,817,115 bytes (~140.0 MiB)**, SHA-256 `1a43e66789f4f5efbd39133073ae622821c06cac0d2db1400196f6230409e7cb`.
UX remediation (v1.15.3) adds 33 dialogue comprehension questions only (no audio) and keeps the
same bundle: signed APK **146,833,499 bytes (~140.0 MiB)**, SHA-256 `86de87393383c8993e837049a72f69c418b943827cb3b5e4ab6aec38bfd68da9`.
Kana stroke refresh (v1.15.4) and 8-phase follow-up (v1.15.5) add no audio: signed APK **146,866,267 bytes (~140.0 MiB)**, SHA-256 `7d4591c606d310f2cd98b9157518ccd34c9bbc9635081c69eb05dd094010ee43`.
Spanish passage 910049 punctuation/audio fix (v1.15.6) re-records two clips (-481 bytes): signed APK **146,865,783 bytes (~140.0 MiB)**, SHA-256 `2684ed72c6abce8af5b559e657dcc1d58d993c6d753a2e2f77b178a6fbc30e1f`.
`check_spanish_content.py` runs on 102 passages with 0 LanguageTool/dialect issues and now
fails CI on hard issues; `check_japanese_content.py` passes; full unit suite at v1.15.5/v1.15.6 is
378 tests / 51 classes.
