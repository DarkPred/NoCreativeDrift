## Added
- If there is an issue with a jetpack mod the compatibility will be disabled and the error logged
- Added jetpack support on NeoForge for Modern Industrialization, Simply Jetpacks 2, Create Jetpack, Create Stuff 'N Additions, Wooden Jetpack, Builders' Jetpack Mod, Jetlytra, SolarJet, Stellaris and Oritech
- Added jetpack support on Fabric for Powered Jetpacks, Iron Jetpacks Refabricated, Builders Jetpack, Wooden Jetpack, Stellaris and Oritech
- Added the `disableJetpackDrift` config option on Fabric
- Added the `hudOffset` config option on Fabric

## Fixed
- Fixed the `disableNonCreativeDrift` config option working the wrong way around. It is now enabled by default
- Fixed a crash on Forge and NeoForge when another player is nearby
- Fixed the toggle key working while `enableToggleKeyBind` is disabled
- Fixed the drift strength sometimes being applied twice when flying with a jetpack
- Fixed the hudOffset config option having no effect
- Fixed inconsistency with the `enableHudFading` config option
