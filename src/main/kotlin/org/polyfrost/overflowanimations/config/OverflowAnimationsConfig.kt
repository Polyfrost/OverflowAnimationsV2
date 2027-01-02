/*
 * OverflowAnimations
 * The all-you-could-want legacy animations mod for modern minecraft versions.
 * Brings back animations from the 1.7/1.8 era and more.
 * <p>
 * Copyright (C) 2024-2027 lowercasebtw
 * Copyright (C) 2024-2027 mixces
 * Copyright (C) 2024-2027 Contributors to the project retain their copyright
 * <p>
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * <p>
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * <p>
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses/>.
 * <p>
 * "MINECRAFT" LINKING EXCEPTION TO THE GPL
 */

package org.polyfrost.overflowanimations.config

import com.google.gson.FieldNamingPolicy
import com.google.gson.GsonBuilder
import com.google.gson.JsonObject
import com.google.gson.JsonPrimitive
import net.fabricmc.loader.api.FabricLoader
import org.apache.logging.log4j.LogManager
import org.polyfrost.compose.render.PolyColor
import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.Properties
import org.polyfrost.oneconfig.api.config.v1.Property
import org.polyfrost.oneconfig.api.config.v1.Tree
import org.polyfrost.oneconfig.api.config.v1.Visualizer
import org.polyfrost.oneconfig.api.ui.v1.ExperimentalOneConfigUiApi
import org.polyfrost.oneconfig.api.ui.v1.OneConfigUI
import org.polyfrost.oneconfig.api.ui.v1.page.OneConfigDestination
import org.polyfrost.oneconfig.api.ui.v1.page.OneConfigPages
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.OverflowAnimationsConstants
import org.polyfrost.overflowanimations.config.category.FixesConfigCategory
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory
import org.polyfrost.overflowanimations.config.category.MovementConfigCategory
import org.polyfrost.overflowanimations.config.category.OtherConfigCategory
import org.polyfrost.overflowanimations.config.category.ScreenConfigCategory
import org.polyfrost.overflowanimations.handler.compatibility.HAS_LUNAR_CLIENT
//? if >1.8.9 {
import org.polyfrost.overflowanimations.util.config.GeneralConfigUtil
import org.polyfrost.overflowanimations.util.config.PresetVersion
//?}
import org.polyfrost.overflowanimations.util.enums.ArmorGlintSetting
import org.polyfrost.overflowanimations.util.enums.BackwardsWalkingSetting
import org.polyfrost.overflowanimations.util.enums.BlockMiningProgressSetting
import org.polyfrost.overflowanimations.util.enums.CameraVersionSetting
import org.polyfrost.overflowanimations.util.enums.DropSwingSetting
import org.polyfrost.overflowanimations.util.enums.HeadRotationInterpolationSetting
import org.polyfrost.overflowanimations.util.enums.SlimArmPositionSetting
import org.polyfrost.overflowanimations.util.enums.SneakAnimationSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonCrosshairSetting
import org.polyfrost.overflowanimations.util.enums.UsingTextureInGUISetting
import org.polyfrost.overflowanimations.util.enums.ViewBobbingTiltSetting
import org.polyfrost.overflowanimations.util.enums.CapeMovementSetting
import org.polyfrost.overflowanimations.util.enums.DebugCrosshairSetting
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting
import org.polyfrost.overflowanimations.util.enums.DamageTiltSetting
import org.polyfrost.overflowanimations.util.enums.DamageTintHeldItemsSetting
import org.polyfrost.overflowanimations.util.enums.DamageTintSetting
import org.polyfrost.overflowanimations.util.enums.InventoryEffectsSetting
import org.polyfrost.overflowanimations.util.enums.ItemGlintSetting
import org.polyfrost.overflowanimations.util.enums.BlockHittingParticlesSetting
import org.polyfrost.overflowanimations.util.enums.BlockHittingSetting
import org.polyfrost.overflowanimations.util.enums.DroppedItemsSetting
import org.polyfrost.overflowanimations.util.enums.FirstPersonItemPositionsSetting
import org.polyfrost.overflowanimations.util.enums.HeartFlashingSetting
import org.polyfrost.overflowanimations.util.enums.HitColorArmorSetting
import org.polyfrost.overflowanimations.util.enums.LegacyToggle
import org.polyfrost.overflowanimations.util.enums.ThirdPersonBlockAnimationSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonItemPositionsSetting
import org.polyfrost.overflowanimations.util.enums.UnsneakSetting
import org.polyfrost.overflowanimations.util.enums.PotionGlintSetting
import org.polyfrost.overflowanimations.util.enums.SneakBobbingSetting
import java.lang.reflect.Modifier
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.util.function.Supplier

class OverflowAnimationsConfig private constructor() : Config(ID, "/assets/overflowanimations/icon.svg", "OverflowAnimations", Category.VISUALS) {
    companion object {
        private val LOGGER = LogManager.getLogger("OverflowAnimations/Config")
        private val GSON = GsonBuilder().setPrettyPrinting().create()
        private const val SHARED_ID = OverflowAnimationsConstants.MOD_ID + ".json"

        //? if <=1.8.9 {
        /*private const val ID = OverflowAnimationsConstants.MOD_ID + "-1.8.9.json"
        *///?} else
        private const val ID = SHARED_ID
        private val CONFIG_DIR = FabricLoader.getInstance().configDir
        private const val CONFIG_VERSION = 15

        private var savedConfig = readSavedConfig()
        private var legacyConfig = takeLegacyConfig()
        private var loaded = false

        // a plain static field, so instance() needs no synthetic accessor
        @JvmField
        internal val INSTANCE = OverflowAnimationsConfig()

        fun load() {
            INSTANCE.preload()
            loaded = true
        }

        fun isLoaded(): Boolean = loaded

        // the only way to open OneConfig on the page of one mod
        @OptIn(ExperimentalOneConfigUiApi::class)
        fun openScreen() {
            OneConfigUI.open(OneConfigDestination.ModConfig(OneConfigPages.modConfig(ID)))
        }

        @JvmStatic
        fun instance(): OverflowAnimationsConfig = INSTANCE

        private fun takeLegacyConfig(): JsonObject? {
            val filePath = CONFIG_DIR.resolve(ID)
            var root = readObject(filePath)
            if (root != null) {
                if (root.get("movement") !is JsonObject) {
                    return null
                }

                try {
                    Files.move(filePath, CONFIG_DIR.resolve("$ID.yacl"), StandardCopyOption.REPLACE_EXISTING)
                } catch (exception: Exception) {
                    LOGGER.error("Failed to move the YACL config file!", exception)
                    return null
                }
            } else {
                if (Files.exists(filePath)) return null
                root = readObject(CONFIG_DIR.resolve("animatium3.json")) ?: return null
            }

            migrateExtras(root)
            migrateSneakBobbing(root)
            migrateCapeMovement(root)
            migrateLegacyGlint(root)
            migrateVersionToggles(root)
            migrateDamageTintItems(root)
            migrateRenamedLegacyToggles(root)
            migrateDropsFaceCamera(root)
            return root
        }

        private fun readSavedConfig(): JsonObject? {
            val filePath = CONFIG_DIR.resolve(ID)
            //? if <=1.8.9 {
            /*val sharedPath = CONFIG_DIR.resolve(SHARED_ID)
            val shared = if (Files.exists(filePath)) null else readObject(sharedPath)
            if (shared != null && shared.get("movement") !is JsonObject) {
                try {
                    Files.copy(sharedPath, filePath)
                } catch (exception: Exception) {
                    LOGGER.error("Failed to copy the shared config file!", exception)
                }
            }
            *///?}
            return readObject(filePath)
        }

        private fun readObject(path: Path): JsonObject? = try {
            if (Files.exists(path)) GSON.fromJson(Files.readString(path), JsonObject::class.java) else null
        } catch (_: Exception) {
            null
        }

        // The Extras category was removed. Its surviving options moved to Other, Screen and Items, everything else was dropped.
        private fun migrateExtras(root: JsonObject) {
            val extras = root.remove("extras") as? JsonObject ?: return

            moveEntries(extras, root, "other", "damage_tint_items", "damage_tint_cape", "old_water_color_effects")
            moveEntries(extras, root, "screen", "legacy_loading_screen_progress_bar")
            moveEntries(extras, root, "items", "item_scale_x", "item_scale_y", "item_scale_z", "item_offset_x", "item_offset_y", "item_offset_z", "item_rotation_x", "item_rotation_y", "item_rotation_z", "apply_customization_to_block_items", "custom_swing_speed", "item_swing_speed", "haste_swing_speed", "mining_fatigue_swing_speed", "ignore_haste_speed", "ignore_mining_fatigue_speed", "offhand_usage_swinging", "always_usage_swing", "fake_miss_penalty_swing", "disable_swing_translate", "disable_swing_pivot", "legacy_swing_animation")
        }

        private fun migrateSneakBobbing(root: JsonObject) {
            val movement = root.get("movement") as? JsonObject ?: return
            if ((movement.remove("hand_view_bobbing_movement") as? JsonPrimitive)?.asBoolean == true) {
                movement.addProperty("sneak_bobbing", "V1_21_1")
            }
        }

        private fun migrateCapeMovement(root: JsonObject) {
            val movement = root.get("movement") as? JsonObject ?: return
            val value = movement.remove("old_cape_movement") as? JsonPrimitive ?: return
            movement.addProperty("cape_movement", if (value.asBoolean) "V1_12" else "V1_13")
        }

        private fun migrateVersionToggles(root: JsonObject) {
            val toggles = arrayOf(
                arrayOf("movement", "rotate_backwards_walking", "backwards_walking"),
                arrayOf("movement", "disable_head_rotation_interpolation", "head_rotation_interpolation"),
                arrayOf("movement", "legacy_damage_tilt", "damage_tilt"),
                arrayOf("movement", "fake_old_sneak_eye_height", "sneak_eye_height"),
                arrayOf("fixes", "fix_vertical_bobbing_tilt", "view_bobbing_tilt"),
                arrayOf("fixes", "fix_equip_animation_on_item_use", "use_equip_animation"),
                arrayOf("items", "disable_swing_on_drop", "drop_swing"),
                arrayOf("items", "disable_item_using_texture_in_g_u_i", "using_texture_in_g_u_i"),
                arrayOf("other", "legacy_block_mining_progress", "block_mining_progress"),
                arrayOf("screen", "crosshair_in_third_person", "third_person_crosshair"),
            )
            for ((categoryName, oldName, newName) in toggles) {
                val category = root.get(categoryName) as? JsonObject ?: continue
                if ((category.remove(oldName) as? JsonPrimitive)?.asBoolean == true) {
                    category.addProperty(newName, "V1_8")
                }
            }
        }

        private fun migrateRenamedLegacyToggles(root: JsonObject) {
            val toggles = arrayOf(
                arrayOf("items", "item_positions", "first_person_item_positions", "V1_7", "V1_8"),
                arrayOf("items", "item_positions_in_third_person", "third_person_item_positions", "V1_7", "V1_8"),
                arrayOf("items", "item_usage_swinging", "punching_during_usage", "V1_7", "V1_8"),
                arrayOf("items", "usage_swinging_particles", "punching_during_usage_particles", "SHOWN", "HIDDEN"),
                arrayOf("items", "item_drops2_d", "dropped_items2_d", "FLAT", "MODEL"),
                arrayOf("movement", "long_unsneak", "longer_unsneak", "LONG", "MATCH_SNEAK_ANIMATION"),
                arrayOf("screen", "disable_heart_flash", "health_bar_flashing", "V1_7", "V1_8"),
                arrayOf("other", "damage_tint_armor", "hit_color_armor", "RED", "UNCHANGED"),
                arrayOf("other", "third_person_sword_blocking_position", "third_person_block_animation", "V1_7", "V1_8"),
            )
            for ((categoryName, oldName, newName, enabledValue, disabledValue) in toggles) {
                val category = root.get(categoryName) as? JsonObject ?: continue
                val value = category.remove(oldName) as? JsonPrimitive ?: continue
                category.addProperty(newName, if (value.asBoolean) enabledValue else disabledValue)
            }
        }

        private fun migrateDropsFaceCamera(root: JsonObject) {
            val items = root.get("items") as? JsonObject ?: return
            if ((items.remove("item_drops_face_camera") as? JsonPrimitive)?.asBoolean == true && (items.get("dropped_items2_d") as? JsonPrimitive)?.asString != "FLAT") {
                items.addProperty("dropped_items2_d", "MODEL_FACING_CAMERA")
            }
        }

        private fun migrateDamageTintItems(root: JsonObject) {
            val other = root.get("other") as? JsonObject ?: return
            val value = other.remove("damage_tint_items") as? JsonPrimitive ?: return
            other.addProperty("damage_tint_held_items", if (value.asBoolean) "BOTH" else "OFF")
        }

        private fun migrateLegacyGlint(root: JsonObject) {
            val items = root.get("items") as? JsonObject ?: JsonObject()
            (items.remove("legacy_glint_speed") as? JsonPrimitive)?.let {
                items.addProperty("item_glint", if (it.asBoolean) "V1_8" else "VANILLA")
            }
            ((root.get("other") as? JsonObject)?.remove("item_glint_on_entity") as? JsonPrimitive)?.let {
                items.addProperty("armor_glint", if (it.asBoolean) "V1_8" else "VANILLA")
            }

            root.add("items", items)
        }

        private fun moveEntries(from: JsonObject, root: JsonObject, category: String, vararg keys: String) {
            val target = root.get(category) as? JsonObject ?: JsonObject()
            for (key in keys) {
                if (from.has(key)) {
                    target.add(key, from.get(key))
                }
            }
            root.add(category, target)
        }

        private fun <E> legacyToggle(saved: JsonObject, key: String, type: Class<E>): E where E : Enum<E>, E : LegacyToggle {
            val old = isTrue(saved, key)
            for (value in type.enumConstants) {
                if (value.isOld == old) {
                    return value
                }
            }
            throw IllegalArgumentException(type.name)
        }

        private fun isTrue(saved: JsonObject, key: String): Boolean = (saved.get(key) as? JsonPrimitive)?.asBoolean == true

        //? if >1.8.9
        private fun isFalse(saved: JsonObject?, key: String): Boolean = (saved?.get(key) as? JsonPrimitive)?.asBoolean == false
    }

    @JvmField
    val movement = MovementConfigCategory()

    @JvmField
    val items = ItemsConfigCategory()

    @JvmField
    val screen = ScreenConfigCategory()

    @JvmField
    val fixes = FixesConfigCategory()

    @JvmField
    val other = OtherConfigCategory()

    @JvmField
    var configVersion = 0

    init {
        addAliases(*arrayOf("viewmodel", "view model", "item position", "item size", "hand position"))
    }

    override fun makeTree(): Tree {
        val tree = Tree.tree(ID)
        val toggle = Properties.functional(
            { OverflowAnimations.isEnabled() },
            { enabled ->
                // the utility config is where this is kept, so the copy saved alongside the options is not read back
                if (loaded) {
                    OverflowAnimations.enabled = enabled
                    OverflowAnimations.reloadIfInWorld()
                }
            },
            "modEnabled",
            OverflowAnimationsConstants.MOD_ID + ".modEnabled",
            OverflowAnimationsConstants.MOD_ID + ".modEnabled.description",
            Boolean::class.java,
        )
        toggle.addMetadata("visualizer", Visualizer.SwitchVisualizer::class.java)
        toggle.addMetadata("category", OverflowAnimationsConstants.MOD_ID + ".category.position")
        tree.put(toggle)
        val bundles = arrayOf(this.items.bundle(), this.movement.bundle(), this.screen.bundle(), this.other.bundle(), this.fixes.bundle())
        for (bundle in bundles) {
            bundle.installTabs(tree)
        }
        for (bundle in bundles) {
            bundle.installAdvanced(tree)
        }
        try {
            tree.put(
                Properties.field<Any?>(null, null, OverflowAnimationsConfig::class.java.getField("configVersion"), this)
                    .addDisplayCondition(Supplier { Property.Display.HIDDEN })
            )
        } catch (exception: NoSuchFieldException) {
            throw IllegalStateException(exception)
        }
        return tree
    }

    override fun initialize(byConfigManager: Boolean) {
        super.initialize(byConfigManager)
        if (this.tree != null) {
            this.disableAllUnless("modEnabled")
            this.migrateDropsFaceCamera()
            this.grayOutInertOptions()
        }
        val saved = savedConfig
        val legacy = legacyConfig
        if (saved == null && legacy == null) {
            this.configVersion = CONFIG_VERSION
            this.save()
            return
        }

        if (legacy != null && this.tree != null) {
            this.importLegacyConfig(legacy)
            legacyConfig = null
            this.save()
        }

        if (this.configVersion < CONFIG_VERSION) {
            if (this.configVersion < 9) {
                this.migrateLegacyToggles(saved)
            }

            if (this.configVersion < 1) {
                this.migrateGlint(saved)
                if (saved != null && saved.has("oldCapeMovement")) {
                    this.movement.capeMovement = if (isTrue(saved, "oldCapeMovement")) CapeMovementSetting.V1_12 else CapeMovementSetting.V1_13
                }
                this.migrateDefaults()
            }

            if (this.configVersion < 2) {
                this.movement.longerUnsneak = UnsneakSetting.LONG
            }

            if (this.configVersion < 3 && this.movement.sneakBobbing == SneakBobbingSetting.VANILLA) {
                this.movement.sneakBobbing = SneakBobbingSetting.V1_21_2
            }

            if (this.configVersion < 4) {
                this.screen.inventoryEffects = InventoryEffectsSetting.V1_21_10
            }

            if (this.configVersion < 5 && this.movement.damageTilt == DamageTiltSetting.V1_19_4) {
                this.movement.damageTilt = DamageTiltSetting.VANILLA
            }

            if (this.configVersion < 6 && this.items.potionGlint == PotionGlintSetting.V1_19_4) {
                this.items.potionGlint = PotionGlintSetting.VANILLA
            }

            //? if >1.8.9 {
            if (this.configVersion < 7 && !isFalse(saved, "longUnsneakLegacyOnly")) {
                this.movement.longerUnsneak = UnsneakSetting.MATCH_SNEAK_ANIMATION
            }
            //?}

            if (this.configVersion < 8 && saved != null && isTrue(saved, "damageTintItems")) {
                this.other.damageTintHeldItems = DamageTintHeldItemsSetting.BOTH
            }

            //? if >1.8.9 {
            if (this.configVersion < 10) {
                if (this.configVersion >= 7) {
                    this.migrateSplitDefaults()
                }
                this.migrateVanillaDefaults()
            }
            //?} else {
            /*if (this.configVersion >= 7 && this.configVersion < 10) {
                this.migrateLegacySplitDefaults()
            }
            if (this.configVersion < 11 && this.movement.backwardsWalking == BackwardsWalkingSetting.V1_12) {
                this.movement.backwardsWalking = BackwardsWalkingSetting.VANILLA
            }
            *///?}

            if (this.configVersion < 12) {
                this.items.fakeMissPenaltyParticles = false
            }

            if (this.configVersion < 13) {
                this.other.damageTintStyle = DamageTintSetting.VANILLA
            }

            if (this.configVersion < 14) {
                if (this.items.firstPersonItemPositions == FirstPersonItemPositionsSetting.V1_7) this.items.firstPersonItemPositions = FirstPersonItemPositionsSetting.AUTO
                if (this.items.thirdPersonItemPositions == ThirdPersonItemPositionsSetting.V1_7) this.items.thirdPersonItemPositions = ThirdPersonItemPositionsSetting.AUTO
            }

            //? if >1.8.9 {
            if (this.configVersion < 15 && GeneralConfigUtil.getEnum(GeneralConfigUtil.PRESET_VERSION_KEY, PresetVersion.VANILLA) == PresetVersion.V1_7) {
                this.other.fastGrass = false
            }
            //?}

            this.configVersion = CONFIG_VERSION
            this.save()
        }

        if (this.tree != null) {
            this.tree.onAllProps { _, property -> property.revaluateDisplay() }
        }
        savedConfig = null
    }

    // read from the tree instead of savedConfig, which only covers the default profile
    private fun migrateDropsFaceCamera() {
        val facesCamera = this.tree.remove("itemDropsFaceCamera") as? Property<*> ?: return
        if (facesCamera.get() == true && this.items.droppedItems2D == DroppedItemsSetting.MODEL) {
            this.items.droppedItems2D = DroppedItemsSetting.MODEL_FACING_CAMERA
        }
        this.save()
    }

    private fun grayOutInertOptions() {
        for (option in arrayOf("itemSwingSpeed", "hasteSwingSpeed", "miningFatigueSwingSpeed", "ignoreHasteSpeed", "ignoreMiningFatigueSpeed")) {
            addDependency(option, "customSwingSpeed")
        }
        for (option in arrayOf("rodLinePositionX", "rodLinePositionY", "rodLinePositionZ")) {
            addDependency(option, "customRodLine")
        }
        addDependency("glintOnItemFramed2D", "itemFramed2D")
        disableIf("glintOnItemDrops2D") { items.droppedItems2D != DroppedItemsSetting.FLAT }
        disableIf("itemDropsFaceCameraRotationFix") { !items.droppedItems2D.facesCamera }
        disableIf("itemPickupPosition") { items.disableItemPickupAnimation }
        disableIf("punchingDuringUsageParticles", "alwaysUsageSwing") { !items.punchingDuringUsage.isOld }
        disableIf("smartSwingScaling", "scaleConsumeWithItem", "disableSwingPivot") { items.scaleAnimationsWithItem }
        disableIf("swingPositionX", "swingPositionY", "swingPositionZ", "smartSwingScaling") { items.disableSwingTranslate }
        disableIf("strictItemPositionsInThirdPerson", "entityItemPositions") { !items.thirdPersonItemPositions.isOld }
        disableIf("dinnerboneMode") { movement.dinnerboneModeEntities }
        if (!HAS_LUNAR_CLIENT) disableIf("glintAffectsArmorTint") { !other.hitColorArmor.isOld }
        //? if >1.8.9 {
        disableIf("offhandUsageSwinging") { !items.punchingDuringUsage.isOld }
        addDependency("legacyLoadingScreenProgressBar", "legacyLoadingScreen")
        disableIf("longerUnsneak") { !movement.sneakAnimation.isSmooth() }
        disableIf("ignoreHasteSpeed", "ignoreMiningFatigueSpeed") {
            items.itemSwingSpeed == 0.0F && items.hasteSwingSpeed == 0.0F && items.miningFatigueSwingSpeed == 0.0F
        }
        //?} else {
        /*disableIf("disableAdventureUsageSwinging", "disableAdventureUsageParticles") { !items.punchingDuringUsage.isOld }
        disableIf("hasteSwingSpeed") { items.ignoreHasteSpeed }
        disableIf("miningFatigueSwingSpeed") { items.ignoreMiningFatigueSpeed }
        disableIf("fishingRodLineThickness") { items.thinFishingRodLineThickness }
        disableIf("itemPickupOffset") { items.disableItemPickupAnimation }
        disableIf("itemDrops2DColors") { items.droppedItems2D != DroppedItemsSetting.FLAT && !items.itemFramed2D }
        disableIf("disableDropSwingInContainers") { items.dropSwing.isLegacy }
        disableIf("disableAdventureUsageParticles") { !items.punchingDuringUsageParticles.isOld }
        disableIf("fishingRodLineFov") { items.fishingRodVersion == FishingRodVersionSetting.V1_13 || items.fishingRodVersion == FishingRodVersionSetting.V1_17 }
        disableIf("longerUnsneak") { movement.sneakAnimation == SneakAnimationSetting.V1_8 || movement.sneakAnimation == SneakAnimationSetting.VANILLA }
        disableIf("capeSneakPosition") { movement.capeMovement == CapeMovementSetting.V1_13 }
        disableIf("offsetHurtTiltTime", "damageTilt") { movement.disableHurtCamera }
        *///?}
    }

    private fun disableIf(vararg options: String, condition: () -> Boolean) {
        for (option in options) {
            addDependency(option, null) { if (condition()) Property.Display.DISABLED else Property.Display.SHOWN }
        }
    }

    private fun migrateLegacyToggles(saved: JsonObject?) {
        if (saved == null) {
            return
        }

        if (saved.has("itemPositions")) this.items.firstPersonItemPositions = legacyToggle(saved, "itemPositions", FirstPersonItemPositionsSetting::class.java)
        if (saved.has("itemPositionsInThirdPerson")) this.items.thirdPersonItemPositions = legacyToggle(saved, "itemPositionsInThirdPerson", ThirdPersonItemPositionsSetting::class.java)
        if (saved.has("itemUsageSwinging")) this.items.punchingDuringUsage = legacyToggle(saved, "itemUsageSwinging", BlockHittingSetting::class.java)
        if (saved.has("usageSwingingParticles")) this.items.punchingDuringUsageParticles = legacyToggle(saved, "usageSwingingParticles", BlockHittingParticlesSetting::class.java)
        if (isTrue(saved, "itemDrops2D")) this.items.droppedItems2D = DroppedItemsSetting.FLAT
        if (saved.has("longUnsneak")) this.movement.longerUnsneak = legacyToggle(saved, "longUnsneak", UnsneakSetting::class.java)
        if (saved.has("disableHeartFlash")) this.screen.healthBarFlashing = legacyToggle(saved, "disableHeartFlash", HeartFlashingSetting::class.java)
        if (saved.has("damageTintArmor")) this.other.hitColorArmor = legacyToggle(saved, "damageTintArmor", HitColorArmorSetting::class.java)
        if (saved.has("thirdPersonSwordBlockingPosition")) this.other.thirdPersonBlockAnimation = legacyToggle(saved, "thirdPersonSwordBlockingPosition", ThirdPersonBlockAnimationSetting::class.java)
    }

    private fun migrateGlint(saved: JsonObject?) {
        if (saved != null && saved.has("legacyGlintSpeed")) {
            this.items.itemGlint = if (isTrue(saved, "legacyGlintSpeed")) ItemGlintSetting.V1_8 else ItemGlintSetting.VANILLA
            this.items.armorGlint = if (isTrue(saved, "itemGlintOnEntity")) ArmorGlintSetting.V1_8 else ArmorGlintSetting.VANILLA
        }
    }

    private fun migrateDefaults() {
        val items = this.items
        val screen = this.screen
        if (items.rodLinePositionX == -0.36F && items.rodLinePositionY == 0.03F && items.rodLinePositionZ == 0.35F) {
            items.rodLinePositionX = 0.0F
            items.rodLinePositionY = 0.0F
            items.rodLinePositionZ = 0.0F
        }

        if (items.fishingRodVersion == FishingRodVersionSetting.VANILLA) {
            items.fishingRodVersion = FishingRodVersionSetting.V1_17
        }

        if (screen.debugCrosshairStyle == DebugCrosshairSetting.V1_12 || screen.debugCrosshairStyle == DebugCrosshairSetting.V1_8) {
            screen.debugCrosshairStyle = DebugCrosshairSetting.VANILLA
        }

        items.itemPickupPosition = false
        items.fakeMissPenaltySwing = true
        //? if <=1.8.9 {
        /*items.itemGlint = ItemGlintSetting.V1_15
        items.armorGlint = ArmorGlintSetting.V1_19_4
        items.potionGlint = PotionGlintSetting.VANILLA
        *///?}
        items.fishingRodLineFov = true
    }

    //? if >1.8.9 {
    private fun migrateSplitDefaults() {
        val items = this.items
        val other = this.other
        if (items.firstPersonItemPositions == FirstPersonItemPositionsSetting.V1_8) items.firstPersonItemPositions = FirstPersonItemPositionsSetting.V1_7
        if (items.thirdPersonItemPositions == ThirdPersonItemPositionsSetting.V1_8) items.thirdPersonItemPositions = ThirdPersonItemPositionsSetting.V1_7
        if (items.fishingRodVersion == FishingRodVersionSetting.VANILLA) items.fishingRodVersion = FishingRodVersionSetting.V1_7
        if (items.punchingDuringUsage == BlockHittingSetting.V1_8) items.punchingDuringUsage = BlockHittingSetting.V1_7
        if (other.hitColorArmor == HitColorArmorSetting.UNCHANGED) other.hitColorArmor = HitColorArmorSetting.RED
        if (other.thirdPersonBlockAnimation == ThirdPersonBlockAnimationSetting.V1_8) other.thirdPersonBlockAnimation = ThirdPersonBlockAnimationSetting.V1_7
    }

    private fun migrateVanillaDefaults() {
        val items = this.items
        val movement = this.movement
        val screen = this.screen
        val fixes = this.fixes
        val other = this.other
        if (items.itemGlint == ItemGlintSetting.V1_15) items.itemGlint = ItemGlintSetting.VANILLA
        if (items.armorGlint == ArmorGlintSetting.V1_19_4) items.armorGlint = ArmorGlintSetting.VANILLA
        if (items.dropSwing == DropSwingSetting.V1_15) items.dropSwing = DropSwingSetting.VANILLA
        if (items.usingTextureInGUI == UsingTextureInGUISetting.V1_9) items.usingTextureInGUI = UsingTextureInGUISetting.VANILLA
        if (movement.sneakAnimation == SneakAnimationSetting.V1_14) movement.sneakAnimation = SneakAnimationSetting.VANILLA
        if (movement.backwardsWalking == BackwardsWalkingSetting.V1_12) movement.backwardsWalking = BackwardsWalkingSetting.VANILLA
        if (movement.headRotationInterpolation == HeadRotationInterpolationSetting.V1_13) movement.headRotationInterpolation = HeadRotationInterpolationSetting.VANILLA
        if (movement.slimArmPosition == SlimArmPositionSetting.V1_15) movement.slimArmPosition = SlimArmPositionSetting.VANILLA
        if (movement.sneakBobbing == SneakBobbingSetting.V1_21_2) movement.sneakBobbing = SneakBobbingSetting.VANILLA
        if (screen.inventoryEffects == InventoryEffectsSetting.V1_21_10) screen.inventoryEffects = InventoryEffectsSetting.VANILLA
        if (screen.cameraVersion == CameraVersionSetting.V1_14_4) screen.cameraVersion = CameraVersionSetting.VANILLA
        if (screen.thirdPersonCrosshair == ThirdPersonCrosshairSetting.V1_9) screen.thirdPersonCrosshair = ThirdPersonCrosshairSetting.VANILLA
        if (fixes.viewBobbingTilt == ViewBobbingTiltSetting.V1_14) fixes.viewBobbingTilt = ViewBobbingTiltSetting.VANILLA
        if (other.blockMiningProgress == BlockMiningProgressSetting.V1_20) other.blockMiningProgress = BlockMiningProgressSetting.VANILLA
    }
    //?} else {
    /*private fun migrateLegacySplitDefaults() {
        val items = this.items
        val movement = this.movement
        val screen = this.screen
        val other = this.other
        if (items.itemGlint == ItemGlintSetting.V1_7) items.itemGlint = ItemGlintSetting.V1_15
        if (items.dropSwing == DropSwingSetting.V1_8) items.dropSwing = DropSwingSetting.V1_15
        if (items.usingTextureInGUI == UsingTextureInGUISetting.V1_8) items.usingTextureInGUI = UsingTextureInGUISetting.V1_9
        items.thinBlockPositions = false
        if (movement.backwardsWalking == BackwardsWalkingSetting.V1_8) movement.backwardsWalking = BackwardsWalkingSetting.V1_12
        if (movement.headRotationInterpolation == HeadRotationInterpolationSetting.V1_8) movement.headRotationInterpolation = HeadRotationInterpolationSetting.V1_13
        if (movement.sneakBobbing == SneakBobbingSetting.V1_21_1) movement.sneakBobbing = SneakBobbingSetting.V1_21_2
        if (movement.slimArmPosition == SlimArmPositionSetting.V1_8) movement.slimArmPosition = SlimArmPositionSetting.V1_15
        movement.capeSneakPosition = false
        if (screen.thirdPersonCrosshair == ThirdPersonCrosshairSetting.V1_8) screen.thirdPersonCrosshair = ThirdPersonCrosshairSetting.V1_9
        screen.centerScrollableListWidgets = false
        screen.disableDebugHudBackground = false
        screen.debugHudTextShadow = false
        screen.disconnectServerToTitleScreen = false
        if (other.blockMiningProgress == BlockMiningProgressSetting.V1_8) other.blockMiningProgress = BlockMiningProgressSetting.V1_20
        other.persistentBlockOutline = false
        other.maxGlintProperties = false
        other.disableRandomBlockRotations = false
        other.planarSkyFog = false
    }
    *///?}

    private fun importLegacyConfig(root: JsonObject) {
        val categories = mapOf("movement" to this.movement, "items" to this.items, "screen" to this.screen, "fixes" to this.fixes, "other" to this.other)
        for ((name, category) in categories) {
            val values = root.get(name) as? JsonObject ?: continue

            for (field in category.javaClass.fields) {
                val value = values.get(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES.translateName(field))
                if (value == null || Modifier.isStatic(field.modifiers)) {
                    continue
                }

                try {
                    field.set(category, if (field.type == PolyColor::class.java) PolyColor(value.asInt) else GSON.fromJson<Any?>(value, field.genericType))
                } catch (exception: Exception) {
                    LOGGER.warn("Skipped importing config option {}", field.name, exception)
                }
            }
        }
        LOGGER.info("Imported YACL config file!")
    }
}
