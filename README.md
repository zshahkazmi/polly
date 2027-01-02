# Polly — the parrot who tells folk tales in your room

**Polly** is a spatial companion parrot for the **PICO Space Program (Build with AI)**,
Native Spatial SDK track (Kotlin). She sits on her perch in your room, talks with you,
and builds each folk tale around you — the river, the moon, the mango tree appear as
spatial props while she narrates. At the turning point of every tale, the listener
chooses what happens next, and the story branches.

> Suno suno! Main Polly hoon — Multan se aayi hui, kahaniyon ki shaukeen.

Demo video: https://youtu.be/ZwpuJ86fyHo

## Why Polly

- **Proven formula:** Kinship (AI sheep + cultural storytelling) won 1st in a PICO
  WebSpatial track; "chatty parrot" AI companions already sell in the real market.
  Polly is that formula with a desi heart: Punjabi/Urdu folk tales, dadi ki kahaniyan.
- **Spatial by nature:** the parrot lives in the room, props build the scene around
  the listener, choice orbs float within reach. The spatial feature is the product,
  not decoration.
- **Honest by design:** named tales always come from the authored library and work
  offline. AI chat (Groq) is labelled improvisation. Polly never claims to be human
  and admits what she doesn't know.

## The tales (authored, offline, branching)

| Tale | Hook | Choice moment |
|---|---|---|
| Heer and Ranjha | Punjab ki sab se mashhoor mohabbat | Song for Heer, or teach her the flute? |
| The Clever Crow and the Mango Tree | Dadi ki kahani, a thirsty crow | Pebbles in the well, or ask Polly for a hint? |
| The Moon Who Lost Her Reflection | Gentle bedtime tale | Fish's story, or Polly's song? |

Every tale is a scene graph (`domain/Tales.kt`) validated by tests: every edge
exists, every path can reach an ending, the engine can never skip a choice or
invent a scene.

## How it works

- **Spatial:** PICO Spatial SDK 6.2.8 — `MithuApplication` registers `mainApp` via
  `launch(::mainApp)`, `MainActivity : SpatialLaunchActivity`, `DefaultWindowContainer`
  hosts `MithuScene`, which renders Polly, her perch, scene props, and choice orbs
  as spatial entities (`content/MithuScene.kt`, layout in `platform/SpatialIntegration.kt`).
  Same proven launch pattern as ProofPipe. (Internal package and class names still
  use the project's former name, Mithu.)
- **Brain, two layers:** (1) authored offline intents (`domain/MithuBrain.kt`) —
  greetings, tale menu, tale-by-name, honest "samajh se bahar" fallback;
  (2) Groq free-tier LLM chat in Polly's voice when key + network exist, labelled
  as improvisation in the UI. Tales never go through the LLM.
- **Voice:** Android `TextToSpeech` + `SpeechRecognizer` behind
  `platform/VoiceIO.kt`, plus a tap-to-talk text fallback. PICO OS is AOSP-based;
  verify TTS/ASR availability on device early (see `docs/DEVICE_CHECKLIST.md`).
- **The bird:** code-built parrot (body/head/wings/tail/beak from SDK primitives —
  no external model dependency), procedural head-bob/wing-flap/talk animation.
  A GLB model can replace `content/ParrotBuilder.kt` later.

## Run it

**Browser demo (no headset):** open `demo/index.html` — a chat window with the same
brain logic in JS: greetings, tale menu, branching tales with choice buttons.
Use it to test the experience and record a concept video.

**On device:** open in Android Studio (AGP 8.7+, JDK 17), let it sync the PICO
Spatial SDK from Maven Central, run the `app` configuration on a PICO 4 Ultra /
PICO OS 6 device or the PICO emulator. Unit tests: `./gradlew test`.

Optional Groq key: put `GROQ_API_KEY=...` in `local.properties` (never commit it).
Without it, Polly stays fully offline with authored lines only.

## Status

Hackathon MVP scaffold: brain + tales + tests + browser demo complete; spatial
scene written against the documented SDK API (compile on first Android Studio
sync — see `docs/DEVICE_CHECKLIST.md` for the first-run fix list). Roadmap and
submission plan in `docs/`.
