# Mithu — the parrot who tells folk tales in your room

**Mithu** is a spatial companion parrot for the **PICO Space Program (Build with AI)**,
Native Spatial SDK track (Kotlin). He sits on his perch in your room, talks with you,
and builds each folk tale around you — the river, the moon, the mango tree appear as
spatial props while he narrates. At the turning point of every tale, the listener
chooses what happens next, and the story branches.

> Suno suno! Main Mithu hoon — Multan se aaya hua tota, kahaniyon ka shaukeen.

## Why Mithu

- **Proven formula:** Kinship (AI sheep + cultural storytelling) won 1st in a PICO
  WebSpatial track; "chatty parrot" AI companions already sell in the real market.
  Mithu is that formula with a desi heart: Punjabi/Urdu folk tales, dadi ki kahaniyan.
- **Spatial by nature:** the parrot lives in the room, props build the scene around
  the listener, choice orbs float within reach. The spatial feature is the product,
  not decoration.
- **Honest by design:** named tales always come from the authored library and work
  offline. AI chat (Groq) is labelled improvisation. Mithu never claims to be human
  and admits what he doesn't know.

## The tales (authored, offline, branching)

| Tale | Hook | Choice moment |
|---|---|---|
| Heer and Ranjha | Punjab ki sab se mashhoor mohabbat | Song for Heer, or teach her the flute? |
| The Clever Crow and the Mango Tree | Dadi ki kahani, a thirsty crow | Pebbles in the well, or ask Mithu? |
| The Moon Who Lost Her Reflection | Gentle bedtime tale | Fish's story, or Mithu's song? |

Every tale is a scene graph (`domain/Tales.kt`) validated by tests: every edge
exists, every path can reach an ending, the engine can never skip a choice or
invent a scene.

## How it works

- **Spatial:** PICO Spatial SDK 6.2.8 — `MithuApplication` registers `mainApp` via
  `launch(::mainApp)`, `MainActivity : SpatialLaunchActivity`, `DefaultWindowContainer`
  hosts `MithuScene`, which renders Mithu, his perch, scene props, and choice orbs
  as spatial entities (`content/MithuScene.kt`, layout in `platform/SpatialIntegration.kt`).
  Same proven launch pattern as ProofPipe.
- **Brain, two layers:** (1) authored offline intents (`domain/MithuBrain.kt`) —
  greetings, tale menu, tale-by-name, honest "samajh se bahar" fallback;
  (2) Groq free-tier LLM chat in Mithu's voice when key + network exist, labelled
  `Source.AI`. AI failure falls back to layer 1 and says so.
- **Voice (planned):** PICO speech-to-text / Groq Whisper in, Android TTS out —
  simple English with Roman Urdu phrases.
- **3D model (planned):** Tripo-generated parrot (Pilot-perk credits) replaces the
  procedural placeholder meshes; entity names are kept stable for animation code.

## Web demo

`demo/index.html` — a single-file demo that runs the **real** story engine and chat
logic in the browser (same authored tales, branching, and offline intents as the
Kotlin domain layer). Optional Groq key field for AI chat; the key stays in the tab
and is never stored. The demo is labelled honestly: drawn parrot, named props —
the 3D room is the headset build.

## Project structure

```
app/src/main/java/com/mithu/
  Main.kt                  spatial containers (DefaultWindowContainer + PicoTheme)
  platform/
    MithuApplication.kt    launch(::mainApp) registration
    MainActivity.kt        SpatialLaunchActivity
    SpatialIntegration.kt  room layout math (perch, props, choice orbs)
  content/
    MithuScene.kt          SpatialView: parrot, perch, props, choice orbs
  domain/
    Story.kt               Tale / Scene / Choice / Prop / Mood + validation
    Tales.kt               the three authored tales
    StoryEngine.kt         branching engine (pure logic, tested)
    MithuBrain.kt          offline intents + Groq system prompt
app/src/test/.../MithuLogicTest.kt
demo/index.html            web demo (story engine + chat, Groq-ready)
docs/                      MVP scope, teammate build steps
```

## Status — honest

- ✅ Domain logic, tales, engine, brain, tests, spatial scene code, web demo.
- ⚠️ **Not yet run on the PICO emulator** (builder's PC is below emulator spec;
  teammate/emulator testing is the next step — see `docs/TEAMMATE-BUILD-STEPS.md`).
- ⚠️ Parrot is procedural placeholder meshes until the Tripo model lands.
- ⚠️ Voice in/out is designed, not wired yet.

## Build

Android Studio with the PICO Spatial plugin; open the project, sync, run on the
PICO emulator. Plugin/SDK versions in `gradle/libs.versions.toml` (Spatial SDK
6.2.8) — align AGP/Kotlin with the Spatial template on first build.
