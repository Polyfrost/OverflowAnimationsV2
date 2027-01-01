# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

OverflowAnimations now only includes features that match how a full vanilla release behaved. 108 of the 216 options are gone. Your other settings carry over.

### Added

- Added the 1.8 potion colors on 1.21.11+
- Added "2D Drop Colors" on 1.21.11+, on in the 1.7 preset
- Added "Smooth Particles" on 1.21.11
- Added an "Off" choice to "Heart Flashing"

### Changed

- New 1.21.11+ installs now start vanilla. 1.8.9 is unchanged
- 2D dropped items now always face the camera
- Switches are now version choices. Saved choices carry over
- Every dropdown now has a "Vanilla" choice
- Only the 1.7 preset now tints the armor glint red
- Third person item positions use 1.7 rules, also on mobs
- The fishing rod line always accounts for FOV
- 2D dropped and framed items never show the enchantment glint
- Updated to OneConfig 1.12.1
- All 26.1, 26.2 and 26.3 patch releases are now accepted
- Slightly faster held items, also on other players (1.21.11+)
- Much faster 1.8 armor glint on 1.21.11, 26.1 and 26.2
- Much faster 1.8 outline on detailed blocks on 1.21.11+
- Shorter stutter on first compass or clock in hand (1.21.11+)
- Slightly faster 2D drops and player void box on 1.21.11+
- Searching "viewmodel" now finds the held item options (#67)
- The 1.7 hurt tilt offset now holds until the next tick (#71)
- Presets now set every option and can be reapplied

### Removed

- Removed position, rotation, scale and speed settings
- Removed Dinnerbone mode, wavy arms and the birthday command
- Removed the damage tint on held items and capes
- Removed Lunar positions, OptiFine cape lean and flat sky fog
- Removed options no vanilla version had, like no hurt camera
- Removed vanilla bug fixes that match no other version
- Removed 3D Facing Camera, headless tab and Orange Marshall
- Removed the commit hash from the debug screen
- Removed the hidden `/overflowanimations debug` command

### Fixed

- Fixed 2D dropped items vanishing for half of every spin
- Fixed the armor damage tint still applying alongside Ichor
- Fixed see-through HUD items with 1.7 glint on 1.8.9 (#59)
- Fixed drop swing when servers replace menus on 1.8.9 (#69)
- Fixed "Equip Animation When Using Items" doing nothing (#72)
- Fixed bow arrows and shields with old equip animations (#73)
- Fixed "Armor When Hit" breaking armor shaders (#70, #83)
- Fixed 1.8 and 1.15 glint drawing under armor on 26.3+ (#56)
- Fixed log warnings about mods that aren't installed
- Fixed strikethrough height with ViaFabricPlus up to 1.12.2
- Fixed missing strikethrough option with ViaFabricPlus
- Fixed stripes on hurt mobs with 1.7 hit color on 1.8.9
- Fixed the last world staying in memory on 1.8.9
- Fixed invisible cursor items in the survival inventory
- Fixed hit color not updating on preset change or mod toggle
- Fixed inverted projectile and cape options on 1.21.11+
- Fixed the 1.7 void fog being far too thick on 1.21.11+
- Fixed Water Breathing not brightening old fog on 1.21.11+
- Fixed the camera jumping when a scaled player stops sneaking
- Fixed the 1.7 heart flashing never showing on 1.8.9
- Fixed the debug screen listing disabled server features
- Fixed some settings resetting when importing an old config
- Fixed thin block position for pressure plates on 1.8.9
- Fixed wrong cloud edges with non-square cloud textures

## [5.1.15] - 2026-12-21

### Removed

- Moved the Apollo integration to Poly+ (#75)

## [5.1.14] - 2026-12-09

### Added

- Added support for Minecraft 26.4

### Changed

- Updated to OneConfig 1.11.2

### Removed

- Dropped support for Minecraft 1.21.4 to 1.21.10

## [5.1.13] - 2026-11-24

### Changed

- Block-hitting while mining now works with fists

## [5.1.12] - 2026-11-21

### Changed

- Block-hitting while mining now works with any held item

## [5.1.11] - 2026-11-18

### Changed

- Turned off fast grass by default, even on the 1.7 preset

## [5.1.10] - 2026-11-18

### Fixed

- Fixed compatibility with DamageTint on the 1.7 damage tint

## [5.1.9] - 2026-11-17

### Changed

- Updated to OneConfig 1.8.0

### Fixed

- Fixed held item arm pose and swing for left-handed players

## [5.1.8] - 2026-11-15

### Changed

- Moved everyone from 1.7 to Auto held item positions

## [5.1.7] - 2026-11-12

### Fixed

- Fixed a legacy crosshair crash on 1.21.8+

## [5.1.6] - 2026-11-11

### Changed

- Updated to OneConfig 1.6.2

### Fixed

- Fixed old panorama crashes after opening OneConfig screens

## [5.1.5] - 2026-11-07

### Added

- Added resource-pack-aware Auto held item positions
- Miss penalties now honor Apollo combat settings

### Changed

- Made the 1.8 hit color vanilla by default

### Fixed

- Kept the 1.7 hit tint flat with Argentum

## [5.1.4] - 2026-11-03

### Changed

- Turned fake miss penalty particles off by default

## [5.1.3] - 2026-10-29

### Changed

- Turned on 1.12+ backwards walking on 1.8 by default

## [5.1.2] - 2026-10-29

### Fixed

- Fixed up defaults

## [5.1.1] - 2026-10-27

### Changed

- Now requires OneConfig 1.5.0 or newer
- Updated Fabric Language Kotlin to 1.14.1 (Kotlin 2.4.20)

### Fixed

- Restored modern defaults that 5.1.0 set to vanilla
- 1.12 cape movement now matches 1.8.9 timing on 1.21.9+ (#39)

## [5.1.0] - 2026-10-21

### Added

- Added an option to scale animations with item scaling
- Added an option to scale the empty hand with item scaling

### Changed

- Reorganized the config into tabs and an Advanced section
- Made option names and descriptions shorter and clearer
- Several toggles are now choices between versions
- 1.8.9 now has its own config, copied from the shared one
- "Red Held Item When Hit" can now be set per perspective

### Removed

- Removed the 2D Mob Head Items option

## [5.0.9] - 2026-10-19

### Added

- Added an option to scale animations with item scaling
- Added an option to scale the empty hand with item scaling

## [5.0.8] - 2026-10-11

### Changed

- Set the potion color default to 1.8 on 1.8.9

### Fixed

- Fixed compatibility with GlintColorizer on 1.8.9

## [5.0.7] - 2026-10-11

### Added

- Added mod toggle support

### Changed

- Updated to OneConfig 1.4.0

### Fixed

- Fixed armor damage tint on 26.3
- Fixed the old heart flash not working on 1.8.9

## [5.0.6] - 2026-10-06

### Added

- Added swap swing animation customization

### Changed

- Made damage tilt vanilla by default

### Fixed

- Fixed item use poses of players from before you joined
- Fixed the spyglass position

## [5.0.5] - 2026-10-05

### Added

- Added fake miss penalty particles

## [5.0.4] - 2026-10-04

### Added

- Added an inventory potion effects position option

## [5.0.3] - 2026-10-03

### Fixed

- Fixed log error spam while launching the game

## [5.0.2] - 2026-10-03

### Added

- Added a slim arm position option (1.8 / 1.15+)

### Changed

- Updated to OneConfig 1.2.10

## [5.0.1] - 2026-10-02

### Changed

- Enabled long unsneak by default
- Set sneak bobbing to 1.21.2+ by default

### Removed

- Removed custom tint color

### Fixed

- Fixed 2D item glint toggles hiding glint on 3D items
- Fixed a crash bug
- Fixed the 1.8 debug crosshair on 26.2+

## [5.0.0] - 2026-09-30

### Added

- Added Fabric 1.21.4 to 26.3 and Ornithe 1.8.9 support
- Added new item transformation settings

### Changed

- Merged in Animatium, replacing the Forge 1.8.9 version
- Moved the config from YACL to OneConfig

### Fixed

- Fixed blue void rendering in the End
- Fixed a crash that could occur with blue void

## [2.2.5] - 2024-08-07

### Changed

- Modified Dulkir migration messages and detection
- Marked Dulkir Custom Animations as incompatible

## [2.2.4] - 2024-07-24

### Fixed

- Fixed 1.7 enchantment glint compatibility with NEU

## [2.2.3] - 2024-07-24

### Added

- Added "1.19.4+ Damage Tilt" for directional hurt shake

### Changed

- Rewrote Re-Equip Customization
- Rewrote "Old Lunar Item Positions"

### Fixed

- Made "1.7 Enchantment Glint" compatible with NEU
- Fixed "2D Items" compatibility with Item Physics
- Fixed settings re-opening after reset
- Fixed priority issues with PolyCrosshair and PolyPatcher
- Fixed a rare crash with null items

## [2.2.2] - 2024-06-26

### Added

- Added "Disable 1.15+ Drop Item Arm Swing in Chests"

### Removed

- Temporarily disabled 1.7 Potion Models and 1.7 Skulls

## [2.2.1] - 2024-06-24

### Fixed

- Fixed config corruption

## [2.2.0] - 2024-06-24

### Added

- Reimplemented 1.7 Enchantment Glint
- Added 1.9+ Bow Pullback / Fishing Cast GUI Animation
- Added 1.15+ Drop Item Arm Swing
- Added 1.19+ block breaking animation
- Added 1.15+ Head Yaw Fix
- Added 1.14+ View Bobbing
- Added 1.20+ Potion Colors
- Added Colored Potion Bottles
- Added 1.9+ Item Use Cooldown Animation
- Added 1.7 Skulls
- Added 1.7 Potion Models
- Added hit color modes, including the deep red 1.7 color
- Implemented a proper 1.7 third person sneaking animation
- Added two options to limit the item re-equip animation
- Added "Disable Hand View Sway"
- Added "Disable Potion Enchantment Glint"
- Added "Disable Item Pickup Animation"
- Added Custom Rod Line Position
- Added a Rod Thickness slider
- Added Item Pickup Animation Position
- Added Alpha/Indev Wavy Arms

### Removed

- Removed "Particle No-Clip", replaced by OverflowParticles

### Fixed

- Fixed support for very old versions of Dulkir
- Fixed the detached rod line with Patcher's parallax fix

## [2.1.1] - 2023-12-27

### Added

- Added an option to let particles no-clip through blocks
- Added "Ignore Haste Speed" to Custom Item Positions
- Added "Disable Swing Translation" to Custom Item Positions
- Added various item types to Custom Item Positions
- Added a toggle for Custom Item Positions

### Changed

- Split advanced item positions into a separate page
- Moved Dulkir transferring to a pop-up in the config

### Fixed

- Fixed the NEU Custom Enchantment Glint feature
- Fixed the Custom Item Positions haste settings

## [2.1.0] - 2023-12-24

### Added

- Added Custom Item Positions with DulkirMod import
- Added 1.7 Third-Person Arm Block Position
- Added 1.15+ Backwards Walk Animation
- Added 1.7 Third-Person Fishing Rod Cast Texture
- Added "Render Fireball Projectile as a Model"
- Added the visual "Swing Arm While Using an Item" option

### Changed

- Rewrote item transformations for resource pack support
- Rewrote the 2D Items code to be far more accurate to 1.7

### Removed

- Removed the 1.7 Enchantment Glint feature
- Removed the 1.15 Item Throwing animation
- Removed redundant settings

### Fixed

- Fixed 1.7 Item Switching animation misbehavior

## [2.0.1] - 2023-12-03

### Fixed

- Fixed 2D Items being on by default

## [2.0.0] - 2023-11-24

### Added

- Added OneConfig, opened with Right Shift
- Added 1.7 Punching During Usage Particles
- Added the 1.7 debug crosshair
- Added a "visual miss penalty swing" feature
- Added a NoHurtCam feature
- Added an "Old Lunar Block-Hit" animation
- Resource packs can now edit item transformations
- Added detection for Sk1er OAM

### Changed

- Rewrote the mod, so Sk1er OAM is no longer needed
- Made animations more accurate and compatible with other mods
- Overhauled settings, so old configs may not fully migrate
- Changed the enchantment glint rendering
- Made Mixces Animations not apply on non-players

### Removed

- Removed OneCore and Essential

### Fixed

- Fixed the visual delay when breaking blocks
- Fixed toggling the mod not doing anything
- Fixed glitches with the block punch setting
- Fixed the tab overlay not working
- Fixed Sk1er OAM detection
