# Minecraft Forge Mod - Escudo World Trigger

## Overview
The Escudo World Trigger mod is a Minecraft Forge mod that enhances gameplay by allowing players to interact with the environment in unique ways. This mod introduces new mechanics related to player input and the spawning of special entities known as "Escudos."

## Features
- **Key Input Handling**: The mod listens for specific key inputs to trigger actions within the game.
- **Dynamic Entity Spawning**: Based on player actions, the mod can spawn entities that interact with the game world.

## File Structure
```
minecraft_forge_mod_escudo_worldtrigger
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── escudo
│   │   │               ├── KeyInputHandler.java
│   │   │               └── EscudoSpawner.java
│   │   └── resources
│   │       ├── META-INF
│   │       │   └── mods.toml
│   │       ├── pack.mcmeta
│   │       └── assets
│   │           └── escudo
│   │               ├── blockstates
│   │               ├── lang
│   │               │   └── en_us.json
│   │               └── models
│   └── test
│       └── java
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── gradle
│   └── wrapper
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
├── .gitignore
└── README.md
```

## Installation
1. Ensure you have Minecraft Forge installed.
2. Download the mod files.
3. Place the mod in the `mods` folder of your Minecraft installation.
4. Launch Minecraft with the Forge profile.

## Usage
- Press the **R** key to initiate the Escudo spawning mechanism.
- The mod will calculate the player's look direction and spawn an Escudo accordingly.

## Contributing
Contributions are welcome! Please fork the repository and submit a pull request for any enhancements or bug fixes.

## License
This project is licensed under the MIT License. See the LICENSE file for more details.