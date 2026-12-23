# Better Player Mobs

Player-like mobs announce arrivals and departures through spawn and death events. Start with [PlayermobsSpawn](src/main/java/net/bili114514/ai/PlayermobsSpawn.java) in the Forge 1.19.2 source.

[CurseForge downloads](https://www.curseforge.com/minecraft/mc-mods/better-player-mobs) · [Source terms](LICENSE) · [Third-party notices](THIRD_PARTY.md)

**All Rights Reserved.** This is a public source snapshot. The project does not grant an open-source license.

## Install and build

1. Create a separate Forge profile for the chosen Minecraft version. Check the release file’s dependencies, add the matching JARs to `mods/` and launch the profile. Check the Mods screen before opening an existing save.
2. For source work, select the directory containing the matching build guide. Use JDK 17. The original MCreator workspace and optional mcreator.gradle are absent.
3. From that directory run `.\gradlew.bat build` in PowerShell or `bash gradlew build` in a Unix shell. Check `build/libs/` after success. A clean build and equivalence to published files remain unverified.

**Build guides** · [Root](BUILDING.md)

## Source history and bug reports

Latest Java import · [2026-12-09 · 378c364](https://github.com/villager-dusk/better-playermobs/commit/378c3648627c1511a802f1f3509dd4b96b13e0a8). The CurseForge counter covers the project’s file history.

[Report a problem](https://github.com/villager-dusk/better-playermobs/issues) with exact Forge and mod versions, steps, expected behavior and a redacted log. Record the mob type and whether a single spawn or death produced duplicate chat lines. Discuss proposed changes before sharing patches. Keep third-party JARs out of reports.

## 中文说明

项目源码采用 All Rights Reserved。第三方组件保留原有许可。

[构建环境和依赖](BUILDING.md)
