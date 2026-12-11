<h1 align="center">Notely Voice</h1>

<p align="center">
  <strong>Speak once. Everyone understands.</strong><br>
  An open source Live Translator and private AI note taker for iPhone and Android.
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

<!-- TODO: hero image or short GIF: a host speaking, a listener reading the translation -->

---

## Live Translator

Talk in your own language. Everyone listening reads along in theirs, live, on their own phone or laptop.

Notely Voice started as a private voice note taker. Its direction now is **live translation for people who speak across languages**: talks and classes, tours, church services, team meetings, family, clients, interviews and travel.

**Guests join with a code at [app.notelyvoice.ai](https://app.notelyvoice.ai). No app and no account needed.**

| | Conference | Conversation | Face to face |
|---|---|---|---|
| **What it is** | Speak to an audience. Everyone reads along in their own language | Talk with others in different languages. Guests speak back | One phone, two people, no internet |
| **Best for** | Talks and classes, tours, church services, team meetings | Family, clients, interviews | Travel, appointments, no signal |
| **Needs internet** | Yes | Yes | **No**, runs on the phone |
| **Joining** | QR code or join code at app.notelyvoice.ai | Join code and a name at app.notelyvoice.ai | Nothing to join |

- **100+ languages** to read, including Yoruba, Igbo, Swahili and Cantonese. About 84 have dedicated speech recognition.
- **Live drafts:** translation starts before the sentence ends, so readers are never far behind.
- **Guests need nothing:** no app, no account, no download.
- **Face to face is fully offline:** speech recognition and translation both run on the phone.
- **Keep what was said.** Sessions are saved in your notes so you can reread or share them later.

**[Read the full Live Translator guide →](docs/LIVE_TRANSLATOR.md)**

## Also a full voice note taker

Record or import audio, transcribe it privately on your device, summarise it, organise it and export it. The note taker's features are open source.

**[See all note taker features →](docs/FEATURES.md)**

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
| **Updates** | Active | Active |

## Built with

- [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html) and [Compose Multiplatform](https://www.jetbrains.com/compose-multiplatform/) for one shared codebase on Android and iOS
- On-device speech recognition with [whisper.cpp](https://github.com/ggerganov/whisper.cpp) and on-device translation with Google ML Kit
- Koin, SQLDelight, Ktor, kotlinx.serialization and Coroutines

## Build from source

<!-- TODO: confirm the exact steps for outside contributors (JDK, Xcode, secrets) before publishing. -->

```bash
git clone https://github.com/Notely-Voice/NotelyVoice.git
cd NotelyVoice
```

- **Android:** open the project in Android Studio and run the `androidApp` configuration. Use Android Studio's bundled JDK for Gradle.
- **iOS:** open `iosApp/iosApp.xcworkspace` in Xcode and run the **Notely Voice** scheme.
- This repository builds the open source note taker. On-device transcription and note taking run on the phone. Live Translator (Conference, Conversation, and Face to face) is not in this codebase.

See [AGENTS.md](AGENTS.md) for the project's coding standards.

## Contributing

Issues and pull requests are welcome. Before opening a pull request:

1. Follow the standards in [AGENTS.md](AGENTS.md): no hardcoded strings or colours, no `!!`, state exposed as read-only `StateFlow`.
2. Run `./gradlew :shared:testDebugUnitTest`.
3. Keep each pull request to one logical change.

Translations of the app's text are especially welcome. The app is available in 30 languages.

## Privacy

- **On-device features** (note taking, on-device transcription, Face to face) keep your audio and text on your phone.
- **Conference and Conversation** send the speaker's audio over the internet to speech recognition and AI translation services so words can appear in real time.
- The microphone opens only while you are recording or holding the talk button.

Full details are in the [Live Translator guide](docs/LIVE_TRANSLATOR.md#privacy-and-data).

## Licence

Notely Voice is licensed under the **GNU General Public License v3.0**. See [LICENSE.md](LICENSE.md). Third-party components and their licences are listed in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
