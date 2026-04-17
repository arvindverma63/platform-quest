# Platform Quest

Platform Quest is a **2D side-scrolling platformer** built with **LibGDX** for **desktop and Android**. It is inspired by classic run-and-jump games, but uses its own original art direction, UI, levels, and characters.

The project is designed as a polished **platformer game template** and a playable game prototype with:

- smooth player movement and jumping
- coins, hazards, checkpoints, enemies, and boss fights
- a screen-based UI flow with title, level select, gameplay, pause, results, settings, and credits
- CC0 assets from Kenney for rapid development
- desktop and Android Gradle builds

## Features

- **Desktop game build** with LWJGL3
- **Android launcher** for mobile packaging
- **Scene2D UI** menus and HUD
- **Tile-based levels** with reusable level data
- **Parallax backgrounds** and themed worlds
- **Save/progress tracking** for unlocked levels and best scores

## Screens

- Title screen
- Level select
- Gameplay
- Pause menu
- Results screen
- Settings
- Credits

## Controls

- **Move:** `A` / `D` or `Left Arrow` / `Right Arrow`
- **Jump:** `Space`, `W`, or `Up Arrow`
- **Pause:** `Esc`

## Run On Desktop

From the project root:

```powershell
.\gradlew.bat lwjgl3:run
```

## Build

```powershell
.\gradlew.bat build
```

## Android

The project includes an Android module. Open the Gradle project in Android Studio or build it with Gradle after configuring the Android SDK path in `local.properties`.

## Project Structure

- `core/` - shared game logic, screens, gameplay, and UI
- `lwjgl3/` - desktop launcher
- `android/` - Android launcher and manifest
- `assets/` - game art and UI assets

## Assets

The project uses CC0 asset packs from Kenney:

- [New Platformer Pack](https://kenney.nl/assets/new-platformer-pack)
- [UI Pack](https://kenney.nl/assets/ui-pack)
- [Background Elements](https://kenney.nl/assets/background-elements)

Asset attribution details are recorded in [`assets/ASSET_SOURCES.md`](assets/ASSET_SOURCES.md).

## Tech Stack

- Java 17
- LibGDX 1.14.x
- Gradle
- LWJGL3 desktop backend
- Android backend

## About The Game

Platform Quest is being shaped into a modern-feeling platformer with a clean UI, original level flow, and a more polished presentation than a basic starter project. The long-term goal is a full campaign with multiple worlds, collectibles, enemies, and a boss finale.

## Development Notes

- The game uses a screen-driven architecture for menus and gameplay.
- Assets are loaded through a shared `GameAssets` manager.
- Level data is defined in code for now, with room to move to external level files later.

## Search Keywords

2D platformer, platform game, LibGDX game, Java game, desktop game, Android game, side-scrolling platformer, game UI, level select, boss fight, tile-based game, indie platformer, game prototype.

