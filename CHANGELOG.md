# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

OverflowAnimations now only includes features that match how a full vanilla release behaved. 108 of the 216 options are gone. Your other settings carry over.

### Changed

- New installations on 1.21.11+ now start with vanilla settings. 1.8.9 keeps its old animation defaults
- 2D dropped items now always face the camera
- Every option names the Minecraft version it comes from
- The 1.7 preset now tints the armor glint red with the armor. The 1.8 preset no longer sets this
- Third person item positions always use the 1.7 item rules and also apply to mobs
- The fishing rod line always accounts for FOV
- 2D dropped items and item frame items never show the enchantment glint
- Updated to OneConfig 1.12.1
- All patch releases of Minecraft 26.1, 26.2 and 26.3 are now accepted
- Slightly faster held items, and other players' held items on 1.21.11+
- Much faster 1.8 armor glint on 1.21.11, 26.1 and 26.2
- Much faster 1.8 block outline on detailed blocks on 1.21.11+
- Shorter stutter when a compass or clock first shows up in a hand on 1.21.11+
- Slightly faster 2D dropped items and player void box on 1.21.11+
- Held item options now show up when searching for "viewmodel" (#67)
- The 1.7 hurt tilt offset now holds the tilt until the next tick, like 1.7 did (#71)
- Presets now set every option and can be reapplied

### Removed

- Removed all position, rotation, scale and speed settings for items, swinging, projectiles and the fishing rod line. Use our other mod to customize items
- Removed Dinnerbone mode, wavy arms and `/overflowanimations birthday`
- Removed the damage tint on held items and capes
- Removed the Lunar Client item and block-hit positions, and the OptiFine cape lean and flat sky fog options
- Removed options no vanilla version had, such as disabling the hurt camera or hand sway, and colored potion bottles
- Removed vanilla bug fixes that don't restore another version's behavior, such as the mirrored arm swing fix
- Removed 3D Facing Camera dropped items (now 3D), the tab list without heads (now 1.8) and the Orange Marshall hit color (now Vanilla)
- Removed the commit hash from the debug screen
- Removed the hidden `/overflowanimations debug` command

### Fixed

- Fixed 2D dropped items vanishing for half of every spin
- Fixed the armor damage tint still applying alongside Ichor
- Fixed see-through enchanted items on the HUD with the 1.7 item glint on 1.8.9 (#59)
- Fixed the drop swing playing on 1.8.9 when a server replaces a menu with an item on the cursor (#69)
- Fixed "Equip Animation When Using Items" doing nothing with the 1.7 or 1.8 equip animation (#72)
- Fixed missing bow arrows and lowered shields with the 1.7 or 1.8 equip animation on 1.21.11 to 26.2 (#73)
- Fixed "Armor When Hit" breaking resource pack armor shaders (#70, #83)
- Fixed the 1.8 and 1.15 armor glint sometimes drawing under the armor on 26.3+ (#56)
- Fixed log warnings about compatible mods that aren't installed
- Fixed the strikethrough line sitting too high with ViaFabricPlus on servers up to 1.12.2
- Fixed "Fix Text Strikethrough Style" missing from the options with ViaFabricPlus
- Fixed stripes on hurt mobs with the 1.7 hit color on 1.8.9
- Fixed the last world staying in memory after leaving it on 1.8.9
- Fixed picked up items not showing on the cursor in the survival inventory after a reload on 1.21.11 to 26.3
- Fixed the hit color not updating when applying a preset or toggling the mod
- Fixed "Show Projectiles Right Away" and "Don't Move Cape With a Chestplate" being inverted on 1.21.11+
- Fixed the 1.7 void fog being far too thick on 1.21.11+
- Fixed Water Breathing not brightening the old water fog on 1.21.11+
- Fixed the camera jumping when a scaled player stops sneaking
- Fixed the 1.7 heart flashing never showing on 1.8.9
- Fixed the debug screen listing server features that aren't enabled
- Fixed some settings resetting when importing an old config
- Fixed first person pressure plates ignoring "Held Thin Block Position" on 1.8.9
- Fixed wrong cloud edges with non-square cloud textures

## [5.1.15] - 2026-12-21

### Removed

- Removed the Apollo integration. It has been moved to Poly+ (#75)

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

- Fixed the held item arm pose and arm swing for left-handed players

## [5.1.8] - 2026-11-15

### Changed

- Migrated everyone to Auto held item positions instead of 1.7

## [5.1.7] - 2026-11-12

### Fixed

- Fixed a legacy crosshair crash on 1.21.8+

## [5.1.6] - 2026-11-11

### Changed

- Updated to OneConfig 1.6.2

### Fixed

- Fixed the Old Title Screen Panorama crashing or hanging the game after opening certain OneConfig screens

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

- Restored the default settings on modern versions to what they were before 5.1.0, which had switched many of them to vanilla by mistake
- The 1.12 cape movement now moves the cape after the player moves, matching 1.8.9, on 1.21.9 and newer (#39)

## [5.1.0] - 2026-10-21

### Added

- Added an option to scale animations with item scaling
- Added an option to scale the empty hand with item scaling

### Changed

- Reorganized the config into Position, Interaction, Item Visual and HUD tabs, with less common options moved to an Advanced section
- Rewrote option names and descriptions to be shorter and easier to understand
- Several toggles are now choices between versions, like 1.7 or 1.8+ item positions, block hitting and heart flashing
- 1.8.9 now uses its own config file, copied from the shared one on first launch
- "Red Held Item When Hit" can now be set to first person, third person, both or off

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

- Fixed a vanilla bug where other players holding bows, crossbows or spyglasses from before you joined didn't register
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

- Added support for Minecraft 1.21.4 to 26.3 on Fabric and 1.8.9 on Ornithe
- Added new item transformation settings

### Changed

- Merged Animatium into OverflowAnimations, replacing the Forge 1.8.9 version
- Moved the config from YACL to OneConfig

### Fixed

- Fixed blue void rendering in the End
- Fixed a crash that could occur with blue void

## [2.2.5] - 2024-08-07

### Changed

- Modified Dulkir migration messages and detection
- Marked Dulkir Custom Animation features as incompatible with Overflow's

## [2.2.4] - 2024-07-24

### Fixed

- Fixed 1.7 enchantment glint compatibility with NEU

## [2.2.3] - 2024-07-24

### Added

- Added "1.19.4+ Damage Tilt", which makes the hurt camera shake directional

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
- Added different hit color modes, with the deep red 1.7 hit color now an option
- Implemented a proper 1.7 third person sneaking animation
- Added "Disable Item Re-equip Animation" and "Only Allow Re-equip Animation Upon Switching Slots"
- Added "Disable Hand View Sway"
- Added "Disable Potion Enchantment Glint"
- Added "Disable Item Pickup Animation"
- Added Custom Rod Line Position
- Added a Rod Thickness slider
- Added Item Pickup Animation Position
- Added Alpha/Indev Wavy Arms

### Removed

- Removed "Particle No-Clip", which OverflowParticles replaces

### Fixed

- Fixed support for very old versions of Dulkir
- Fixed the fishing rod line being detached from the rod with Patcher's parallax fix

## [2.1.1] - 2023-12-27

### Added

- Added an option to let particles no-clip through blocks by not checking for collisions
- Added the Custom Item Position "Ignore Haste Speed" option
- Added the Custom Item Position "Disable Swing Translation" option
- Added various item types to Custom Item Positions
- Added a toggle for Custom Item Positions

### Changed

- Split advanced item positions into a separate page
- Moved Dulkir transferring from notifications to a pop-up in the config

### Fixed

- Fixed the NEU Custom Enchantment Glint feature
- Fixed the Custom Item Positions haste settings

## [2.1.0] - 2023-12-24

### Added

- Added Custom Item Positions, written to have 1:1 parity with DulkirMod, so a position exported from Dulkir can be imported in the OverflowAnimations config
- Added 1.7 Third-Person Arm Block Position
- Added 1.15+ Backwards Walk Animation
- Added 1.7 Third-Person Fishing Rod Cast Texture
- Added "Render Fireball Projectile as a Model"
- Added "Swing Arm While Using an Item", a purely visual option similar to a fake kill-aura that swings the arm while clicking and using an item

### Changed

- Rewrote all item transformation code, so all resource packs capable of modifying item models are now fully compatible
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

- Added OneConfig, a free and open-source configuration library: press Right Shift to open any mod that uses or supports it
- Added 1.7 Punching During Usage Particles, which emulate digging particles when block-hitting on the ground, like in 1.7
- Added the 1.7 debug crosshair
- Added a "visual miss penalty swing" feature, which visually removes the miss penalty swing added in 1.8 (this is not NoHitDelay)
- Added a NoHurtCam feature
- Added an "Old Lunar Block-Hit" animation, which recreates Lunar's old block-hit animation
- Resource packs can now edit item transformations
- Added detection for Sk1er OAM

### Changed

- Rewrote the mod from Sk1er's OAM, which was relicensed to LGPL 3.0, so Sk1er OAM is no longer needed
- The new animations are much more accurate, don't need the old "Mixces Animations" toggle, and work with other mods and resource packs that change the position of items, such as DulkirMod
- Overhauled the settings menu, so old configs may not migrate over properly
- Changed the enchantment glint rendering
- Made Mixces Animations not apply on non-players

### Removed

- Removed OneCore and Essential

### Fixed

- Fixed the visual delay when breaking blocks (a client-side vanilla bug)
- Fixed toggling the mod not doing anything
- Fixed glitches with the block punch setting
- Fixed the tab overlay not working
- Fixed Sk1er OAM detection
