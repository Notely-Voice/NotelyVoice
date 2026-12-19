<h1 align="center">Notely Voice</h1>

<p align="center">
  <strong>Speak once. Everyone understands.</strong><br>
  A Live Translator and private AI note taker for iPhone and Android.
</p>

<p align="center">
  <a href="https://notelyvoice.ai">Website</a> ·
  <a href="https://apps.apple.com/us/app/notely-voice-ai-voice-to-text/id6745835691">App Store</a> ·
  <a href="https://play.google.com/store/apps/details?id=com.module.notelycompose.android">Google Play</a> ·
  <a href="https://f-droid.org/en/packages/com.module.notelycompose.android">F-Droid</a> ·
  <a href="docs/LIVE_TRANSLATOR.md">Live Translator</a> ·
  <a href="https://github.com/Notely-Voice/NotelyVoice/issues/153">Roadmap</a> ·
  <a href="docs/FEATURES.md">Note taker features</a> ·
  <a href="LICENSE.md">GPL-3.0</a>
</p>

<p align="center">
  <a href="http://kotlinlang.org"><img src="https://img.shields.io/badge/kotlin-2.1.21-blue.svg?logo=kotlin" alt="Kotlin"></a>
  <a href="https://www.jetbrains.com/lp/compose-multiplatform"><img src="https://img.shields.io/badge/compose-1.8.0-blue.svg?logo=jetpackcompose" alt="Compose"></a>
  <a href="https://android-arsenal.com/api?level=21"><img src="https://img.shields.io/badge/API-21%2B-brightgreen.svg?style=flat" alt="API"></a>
</p>

---

## Live Translator

Talk in your own language. Everyone listening reads along in theirs, live, on their own phone or laptop.

Notely Voice started as a private voice note taker. Its direction now is **live translation for people who speak across languages**: talks and classes, tours, church services, team meetings, family, clients, interviews and travel.

**Guests join with a code at [app.notelyvoice.ai](https://app.notelyvoice.ai). No app and no account needed.**

| | Conference | Conversation | Face to face |
|---|---|---|---|
| **What it is** | Speak to an audience. Everyone reads along in their own language | Talk with others in different languages. Guests speak back | One phone, two people, no internet |
| **Best for** | Talks and classes, tours, church services, team meetings | Family, clients, interviews | Travel, appointments, no signal |
| **Needs internet** | Yes | Yes | **No** |
| **Joining** | QR code or join code at app.notelyvoice.ai | Join code and a name at app.notelyvoice.ai | Nothing to join |

- **100+ languages** to read, including Russian, French, Swahili, Yoruba and Cantonese.
- **Live as you speak:** translation appears while the sentence is still being spoken, so readers are never far behind.
- **Guests need nothing:** no app, no account, no download.
- **Face to face works fully offline.** Nothing leaves the phone.
- **Keep what was said.** Sessions are saved in your notes so you can reread or share them later.

<p align="center">
  <img src="docs/images/live-translator-sessions.png" alt="Live Translator sessions: Conference, Conversation and Face to face" width="240">
  <img src="docs/images/live-translator-how-it-works.png" alt="Choose your spoken language and how Live Session works" width="240">
  <img src="docs/images/live-translator-live-transcript.png" alt="Live transcription in progress with QR invite" width="240">
</p>

**[Read the full Live Translator guide →](docs/LIVE_TRANSLATOR.md)**

## Also a full voice note taker

Record or import audio, transcribe it privately on your device, summarise it, organise it and export it.

<p align="center">
  <img src="docs/images/notes-home.png" alt="Notes home screen" width="240">
  <img src="docs/images/notes-switch-mode.png" alt="Switch between Interpreter and Notes modes" width="240">
  <img src="docs/images/ai-assistants.png" alt="Connect ChatGPT and Claude to search your notes" width="240">
</p>

**[See all note taker features →](docs/FEATURES.md)**

### Voice Keyboard on Android

Type by voice in WhatsApp, Gmail, Telegram, Notes and other Android apps using the built-in Notely Voice keyboard. Switch between one-tap voice dictation, standard typing and language selection right from the keyboard bar.

<p align="center">
  <img src="docs/images/voice-keyboard-speak.png" alt="Notely Voice keyboard on Android in voice dictation mode" width="240">
  <img src="docs/images/voice-keyboard-typing.png" alt="Notely Voice keyboard on Android in typing mode" width="240">
  <img src="docs/images/voice-keyboard-languages.png" alt="Notely Voice keyboard on Android language picker" width="240">
</p>

## Get the app

- **iPhone:** [App Store](https://apps.apple.com/us/app/notely-voice-ai-voice-to-text/id6745835691)
- **Android:** [Google Play](https://play.google.com/store/apps/details?id=com.module.notelycompose.android)
- **Android (open source):** [F-Droid](https://f-droid.org/en/packages/com.module.notelycompose.android)
- **Guests:** [app.notelyvoice.ai](https://app.notelyvoice.ai) in any browser

Conference and Conversation are part of the Cloud AI plan. Face to face is unlimited on every paid plan. See [notelyvoice.ai/pricing](https://notelyvoice.ai/pricing) for current plans.

### Two versions of Notely Voice

> This repository is the **open source** version, distributed freely on [F-Droid](https://f-droid.org/en/packages/com.module.notelycompose.android) under GPL-3.0 and actively maintained. A separate, rebuilt version with a redesigned UI, Live Translator, and a subscription model is available on the App Store and Google Play. Revenue from the store version funds ongoing development of **both** versions.

| | F-Droid (this repo) | App Store & Google Play |
|---|---|---|
| **Price** | Free | Subscription |
| **Source** | Open source (GPL-3.0) | Proprietary |
| **Codebase** | This repository | Rebuilt from scratch |
| **UI** | Original | Fully redesigned |
| **Live Translator** | No | Yes |
| **Updates** | Active | Active |

**Open-source F-Droid version (this repository):**

<p align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.png" alt="Open-source F-Droid notes list" width="240">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" alt="Open-source F-Droid note with playback and formatting" width="240">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/3.png" alt="Open-source F-Droid transcription" width="240">
</p>

## Build from source

```bash
git clone https://github.com/Notely-Voice/NotelyVoice.git
cd NotelyVoice
```

- **Android:** open the project in Android Studio and run the `androidApp` configuration.
- **iOS:** open `iosApp/iosApp.xcworkspace` in Xcode and run the **Notely Voice** scheme.
- This repository builds the open source note taker. Live Translator (Conference, Conversation and Face to face) is part of the App Store and Google Play version and is not in this codebase.

## Contributing

Issues and pull requests are welcome. Before opening a pull request:

1. Make sure the app builds and the tests pass.
2. Keep each pull request to one logical change.
3. Ask in [Discussions](https://github.com/Notely-Voice/NotelyVoice/discussions) before starting something large.

Translations of the app's text are especially welcome. The app is available in 30 languages.

## Privacy

- **On-device features** (note taking, on-device transcription, Face to face) keep your audio and text on your phone.
- **Conference and Conversation** need an internet connection. The speaker's audio is processed online so words can appear in real time.
- The microphone opens only while you are recording or holding the talk button.

Full details are in the [Live Translator guide](docs/LIVE_TRANSLATOR.md#privacy-and-data).

## Licence

Notely Voice (this repository) is licensed under the **GNU General Public License v3.0**. See [LICENSE.md](LICENSE.md).
