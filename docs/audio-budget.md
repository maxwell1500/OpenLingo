# Bundled audio budget and distribution decision

Status: **v1.11.0 (versionCode 23)**; signed APK `OpenLingo-1.11.0.apk` is 137,587,736 bytes (~131.2 MiB), SHA-256 `1b60b395eef0b2a0e8698cd550edefcfe55933465efc34c028b52d395ab5d089`.

## Current bundle

| Metric | Value |
|---|---:|
| Audio clips on disk | 16,386 |
| Audio asset bytes | 132,036,283 (~125.9 MiB) |
| Clip directories | `es` 7,316 · `es_mx` 3,445 · `ja` 5,625 |
| Manifest rows (`tools/audio/audio_manifest.tsv`) | 15,991 |
| Japanese example clips (`ja_example_*.ogg`) | 2,520 (24 kbps Opus) |
| Manifest hashes | SHA-256 per clip; checked by `CurriculumAudioTest` |
| Signed release APK | 137,587,736 bytes (~131.2 MiB) |

Core speech is pre-rendered Kokoro-82M audio encoded as mono Opus (32 kbps for
vocabulary/passages, 24 kbps for example sentences). The app has no `INTERNET`
permission, so optional on-demand downloading is impossible without changing
the privacy contract; device TTS is only a fallback for clips that are absent.

## Decision

Accept the offline bundle at roughly 126 MiB of audio for v1.11.0. The release
APK remains a single signed APK with bundled assets. Do not add a network
download path. If the APK grows beyond about 150 MB, reduce encode bitrate or
tier optional/extra content rather than silently dropping required coverage.
Unchanged Mexican example items reuse the Castilian example clip; changed
Mexican examples use device `es-MX` TTS, and unreferenced Mexican example clips
were pruned (the mirror no longer points at missing files).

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
- **Gate status**: the v1.11.0 APK is 137,587,736 bytes (~131.2 MiB), already
  below the 140 MiB gate (≈8.8 MiB headroom under the 150 MB cap). Phase 2
  re-encode is therefore **not executed yet**; run it before Phase 3 adds
  content likely to exceed ~8 MiB, or when the APK crosses 140 MiB.

Decision: keep the current 24 kbps examples and 32 kbps vocab/passages for
v1.11.0. When Phase 3 audio is generated, switch `tools/audio/generate_audio.py`
to `--bitrate 24k` for new clips and re-encode/regenerate the existing 32 kbps
clips in one pass (expected result ~17 MiB smaller, ~114 MiB APK).
