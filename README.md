# ArmorGlance

Originally developed privately, this project is now public.

Armor durability HUD with color-coded warnings.

[Download ArmorGlance 1.1.0](https://github.com/worldw1/ArmorGlance/raw/main/ArmorGlance-1.1.0.jar) · Minecraft Java 1.21.11 · Fabric · Java 21

## New options

In config/armorglance.properties set critical=10 and warning=30 to choose the two percentage boundaries. Set exact=1 for remaining uses. Unequipped slots collapse and the panel hides in menus.

Edit the config while Minecraft is closed. Existing installations can add the settings manually. Restart to apply.

## Install

Install Fabric Loader 0.18.4 or newer and [Fabric API for 1.21.11](https://modrinth.com/mod/fabric-api/versions?g=1.21.11). Put the linked JAR and Fabric API into your instance's mods folder. Launch the Fabric profile. Client only.

## Usage

Equipped armor appears on the right. Amber means 30% or less, red means 10% or less. Items without durability show a dash. F1 hides the display.

## Build

Open this folder as a Gradle project with JDK 21 and Gradle 9.2.1. Run `gradle clean build` and use `build/libs/ArmorGlance-1.1.0.jar`. The root contains the Java sources and Fabric metadata. The prebuilt JAR is excluded from the source set.

Built with Fabric Loom. In-game verification is pending. Report issues with your loader version and mod list, removing personal details from logs.

© worldw1. All rights reserved.
