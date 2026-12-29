# NoCreativeDrift

<p align="center">
    <a href="https://www.curseforge.com/minecraft/mc-mods/nocreativedrift">
      <img src="http://cf.way2muchnoise.eu/full_395069_downloads.svg" alt="Curseforge Downloads">
    </a>
    <a href="https://modrinth.com/mod/nocreativedrift">
      <img src="https://img.shields.io/modrinth/dt/VPrmY5T9?style=for-the-badge&label=MODRINTH&color=1BD96A" alt="Modrinth Downloads">
    </a>
</p>


A client-side Minecraft mod that stops you from drifting after you let go of the movement keys while flying. It works for creative flight, other kinds of flight and jetpacks from supported mods.

Download: [CurseForge](https://www.curseforge.com/minecraft/mc-mods/nocreativedrift) | [Modrinth](https://modrinth.com/mod/nocreativedrift)

## Supported jetpacks

This table is for Minecraft 1.20.1. A full list is on every branch

| Mod | Forge | Fabric |
|---|:---:|:---:|
| [Mekanism](https://modrinth.com/mod/mekanism) | ✅ | |
| [Iron Jetpacks](https://modrinth.com/mod/iron-jetpacks) | ✅ | |
| [Simply Jetpacks 2](https://www.curseforge.com/minecraft/mc-mods/simply-jetpacks-2) | ✅ | |
| [Create Jetpack](https://modrinth.com/mod/create-jetpack) | ✅ | ✅ |
| [Create Stuff 'N Additions](https://modrinth.com/mod/create-stuff-additions) | ✅ | ✅ |
| [Wooden Jetpack](https://modrinth.com/mod/wooden-jetpack) | ✅ | |
| [Builders' Jetpack Mod](https://www.curseforge.com/minecraft/mc-mods/builders-jetpack-mod) | ✅ | |
| [Builders Jetpack](https://modrinth.com/mod/builders-jetpack) | | ✅ |
| [Powered Jetpacks](https://modrinth.com/mod/powered-jetpacks) | | ✅ |
| [Modern Industrialization](https://modrinth.com/mod/modern-industrialization) | | ✅ |

## Configuration

On Forge the options are in `config/nocreativedrift-client.toml`. On Fabric they are in `config/nocreativedrift.json` and can also be changed in game with [Mod Menu](https://modrinth.com/mod/modmenu).

| Option | Default | Description |
|---|---|---|
| `driftStrength` | `3` | The current drift strength: 0 = vanilla, 1 = strong, 2 = weak, 3 = disabled |
| `disableVerticalDrift` | `false` | Disable the drift during vertical flight |
| `disableNonCreativeDrift` | `true` | Disable the drift during non-creative flight (e.g. Angel Ring mod) |
| `disableJetpackDrift` | `true` | Disable the drift on jetpacks |
| `enableToggleKeyBind` | `false` | Enable a key (default: C) that switches between the drift strengths. Fabric needs a restart to show the key in the controls menu |
| `saveConfigOnToggle` | `true` on Forge, `false` on Fabric | Save the drift strength whenever it is changed with the key |
| `enableHudMessage` | `false` | Show the current drift strength on the screen |
| `enableHudFading` | `false` | Only show the message for a few seconds after changing the drift strength |
| `hudOffset` | `0.3` | Vertical position of the message (0 is top, 0.95 is bottom) |
