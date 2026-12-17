# Bundled audio budget and distribution decision

Status: **v1.10.1 (versionCode 22)**; signed APK `OpenLingo-1.10.1.apk` is 137,522,180 bytes (~131.2 MiB), SHA-256 `b20c012748760870e933fb6942524b71488c09b8ff11f7d1802224abe5b154be`.

## Current bundle

| Metric | Value |
|---|---:|
| Audio clips on disk | 16,386 |
| Audio asset bytes | 132,036,283 (~125.9 MiB) |
| Clip directories | `es` 7,316 · `es_mx` 3,445 · `ja` 5,625 |
| Manifest rows (`tools/audio/audio_manifest.tsv`) | 15,991 |
| Japanese example clips (`ja_example_*.ogg`) | 2,520 (24 kbps Opus) |
| Manifest hashes | SHA-256 per clip; checked by `CurriculumAudioTest` |
| Signed release APK | 137,522,180 bytes (~131.2 MiB) |

Core speech is pre-rendered Kokoro-82M audio encoded as mono Opus (32 kbps for
vocabulary/passages, 24 kbps for example sentences). The app has no `INTERNET`
permission, so optional on-demand downloading is impossible without changing
the privacy contract; device TTS is only a fallback for clips that are absent.

## Decision

Accept the offline bundle at roughly 126 MiB of audio for v1.10.1. The release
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
