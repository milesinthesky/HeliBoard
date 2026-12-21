# Experimental Japanese input

This work adapts [HeliBoard PR #2775](https://github.com/HeliBorg/HeliBoard/pull/2775) by syormon (source head d209a3453b534ca2837e8508887a5ef33f3c1f6f, GPL-3.0). The inherited code and assets retain their licenses and attribution; the bundled dictionary is derived from [Mozc](https://github.com/google/mozc), whose complete license notices are in app/src/main/assets/licenses/mozc.txt. The dictionary blob is 1e1ac880c8357b2c4dca94a5b0fcc53d9bcc2470, taken from that contribution; its exact upstream Mozc data revision is not recorded here. This uses a Kotlin kana-kanji converter, not the native Mozc engine.

## Usage
Enable either or both Japanese (Romaji) and Japanese (Kana flick) under Languages. They are separate Android input subtypes. Use the existing language-switch action (including long-pressing space when available). Tap a suggestion to select a conversion. Japanese input does not require network access. The normal HeliBoard long-press and language settings remain independent of Japanese flick directions.

## Validation
Experimental only, until the Android build/tests and hands-on input tests pass. Verify the two independent language switches, kana conversion and backspace, kanji selection, flick directions, language switching, emoji/clipboard, and existing French/English prediction. Do not publish a stable release before verification.
