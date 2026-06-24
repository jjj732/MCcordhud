# CoordsHUD - Fabric Mod

A client-side only Fabric mod for Minecraft 1.21.4. Press **Keypad 6** to open a
GUI showing your full coordinates. Works on any server — no server-side installation needed.

## Features
- Exact X/Y/Z position (4 decimal places)
- Block position (integers)
- Chunk coordinates
- Nether portal equivalent coords
- Facing direction + yaw angle
- Dimension name
- Biome name
- "Copy Coords" button to copy to clipboard
- GUI does **not** pause the game

## Build Instructions (requires Java 21 + internet)

### Prerequisites
- **Java 21 JDK** — https://adoptium.net/
- **Internet connection** (Gradle downloads dependencies automatically)

### Steps

**Windows:**
```
gradlew.bat build
```

**Mac / Linux:**
```
chmod +x gradlew
./gradlew build
```

The JAR will be at:
```
build/libs/coordshud-1.0.0.jar
```

### Install
1. Install **Fabric Loader 0.16.9** for Minecraft 1.21.4 — https://fabricmc.net/use/installer/
2. Install **Fabric API** — https://modrinth.com/mod/fabric-api
3. Drop `coordshud-1.0.0.jar` into your `.minecraft/mods/` folder
4. Launch Minecraft with the Fabric profile

## Usage
- In-game, press **Keypad 6** (the `6` on the number pad)
- The coordinate GUI opens without pausing gameplay
- Press **Close** or **Esc** to dismiss

## Version Info
- Minecraft: 1.21.4
- Fabric Loader: 0.16.9
- Fabric API: 0.119.2+1.21.4
- Java: 21
