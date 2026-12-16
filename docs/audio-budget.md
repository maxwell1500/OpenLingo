# Bundled audio budget and distribution decision

Status: **v1.9.0 (versionCode 20)**; signed APK `OpenLingo-1.9.0.apk` is 125,366,021 bytes (~119.6 MiB).

## Current bundle

| Metric | Value |
|---|---:|
| Audio clips on disk | 14,618 |
| Audio asset bytes | 120,304,651 (~114.7 MiB) |
| Clip directories | `es` 6,512 · `es_mx` 3,483 · `ja` 4,623 |
| Manifest rows (`tools/audio/audio_manifest.tsv`) | 14,223 |
| Japanese example clips (`ja_example_*.ogg`) | 2,022 (24 kbps Opus, ~20.5 MB) |
| Manifest hashes | SHA-256 per clip; checked by `CurriculumAudioTest` |
| Signed release APK | 125,366,021 bytes (~119.6 MiB) |

Core speech is pre-rendered Kokoro-82M audio encoded as mono Opus (32 kbps for
vocabulary/passages, 24 kbps for example sentences). The app has no `INTERNET`
permission, so optional on-demand downloading is impossible without changing
the privacy contract; device TTS is only a fallback for clips that are absent.

## Decision

Accept the offline bundle at roughly 115 MiB of audio for v1.9.0. The release
APK remains a single signed APK with bundled assets. Do not add a network
download path. If the APK grows beyond about 150 MB, reduce encode bitrate or
tier optional/extra content rather than silently dropping required coverage.
Revisit this decision when a release adds large new audio sets (full B2/N3
vocabulary expansion or recordings).

## Checks

- `CurriculumAudioTest` verifies every referenced clip exists, manifest hashes
  and declared text match, Japanese examples are manifest-covered, and
  coverage thresholds are met.
- `tools/audio/generate_audio.py` is idempotent and records SHA-256 rows.
- Japanese example attribution is in `docs/curriculum-scope/japanese-examples.tsv`
  and `NOTICE`.
