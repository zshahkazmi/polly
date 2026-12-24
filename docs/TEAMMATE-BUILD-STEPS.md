# Teammate build steps — Mithu

You need: Android Studio + PICO Spatial plugin, a PC that can run the PICO
emulator (16 GB RAM, GTX 1060-class GPU or better). The author's PC is below
emulator spec, which is why this step is yours.

1. Clone the repo, open in Android Studio, let Gradle sync.
2. If plugin versions complain, align AGP/Kotlin/Compose with the versions in
   the PICO Spatial WindowContainer template; keep Spatial SDK 6.2.8
   (`gradle/libs.versions.toml`). Tell us what you changed.
3. Run on the PICO emulator. Expected: Mithu (green placeholder parrot) on his
   perch, river + banyan props from Heer Ranjha's opening scene.
4. Screenshot/video the first run and send it back — that is our proof the
   spatial scene renders. Note any SDK API differences you had to fix.
5. Then, in order: scene transitions from StoryEngine, choice-orb selection,
   narration panel, voice in/out, Tripo model swap. See MVP-SCOPE.md.

Roles/prize: agreed upfront in writing with the team representative, per
PICO rules. Mithu's author builds with AI agents; you own emulator testing,
spatial UX feedback, and representative duties.
