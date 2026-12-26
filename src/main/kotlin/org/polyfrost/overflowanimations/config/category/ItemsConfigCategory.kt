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

package org.polyfrost.overflowanimations.config.category

import org.polyfrost.overflowanimations.handler.config.bundle.EntryBundle
import org.polyfrost.overflowanimations.handler.config.category.Category
import org.polyfrost.overflowanimations.handler.config.category.Category.Companion.LEGACY
import org.polyfrost.overflowanimations.util.enums.ArmorGlintSetting
import org.polyfrost.overflowanimations.util.enums.DropSwingSetting
import org.polyfrost.overflowanimations.util.enums.EquipAnimationVersionSetting
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting
import org.polyfrost.overflowanimations.util.enums.ItemGlintSetting
import org.polyfrost.overflowanimations.util.enums.BlockHittingParticlesSetting
import org.polyfrost.overflowanimations.util.enums.BlockHittingSetting
import org.polyfrost.overflowanimations.util.enums.DroppedItemsSetting
import org.polyfrost.overflowanimations.util.enums.FirstPersonItemPositionsSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonItemPositionsSetting
import org.polyfrost.overflowanimations.util.enums.PotionColorsSetting
import org.polyfrost.overflowanimations.util.enums.PotionGlintSetting
import org.polyfrost.overflowanimations.util.enums.SwapSwingAnimationSetting
import org.polyfrost.overflowanimations.util.enums.UsingTextureInGUISetting

class ItemsConfigCategory : Category {
    // (Items) Enchantment Glint
    @JvmField
    var itemGlint = if (LEGACY) ItemGlintSetting.V1_15 else ItemGlintSetting.VANILLA

    @JvmField
    var armorGlint = if (LEGACY) ArmorGlintSetting.V1_8 else ArmorGlintSetting.VANILLA

    @JvmField
    var potionGlint = if (LEGACY) PotionGlintSetting.V1_7 else PotionGlintSetting.VANILLA

    @JvmField
    var glintOnItemDrops2D = !LEGACY

    @JvmField
    var glintOnItemFramed2D = !LEGACY

    // (Items) 2D Drops
    @JvmField
    var itemDropsFaceCameraRotationFix = false

    @JvmField
    var droppedItems2D = DroppedItemsSetting.MODEL

    @JvmField
    var itemFramed2D = false

    // (Items) Transformations
    @JvmField
    var firstPersonItemPositions = FirstPersonItemPositionsSetting.AUTO

    @JvmField
    var thirdPersonItemPositions = ThirdPersonItemPositionsSetting.AUTO

    @JvmField
    var strictItemPositionsInThirdPerson = true

    @JvmField
    var thinBlockPositions = false

    @JvmField
    var skullPosition = LEGACY

    @JvmField
    var fishingRodVersion = FishingRodVersionSetting.V1_7

    // (Items) Other
    @JvmField
    var thinFishingRodLineThickness = false

    @JvmField
    var punchingDuringUsage = BlockHittingSetting.V1_7

    @JvmField
    var punchingDuringUsageParticles = BlockHittingParticlesSetting.SHOWN

    @JvmField
    var disableSwingOnUse = LEGACY

    @JvmField
    var dropSwing = if (LEGACY) DropSwingSetting.V1_15 else DropSwingSetting.VANILLA

    @JvmField
    var disableSwingOnEntityInteract = LEGACY

    @JvmField
    var usingTextureInGUI = if (LEGACY) UsingTextureInGUISetting.V1_9 else UsingTextureInGUISetting.VANILLA

    @JvmField
    var equipAnimationVersion = if (LEGACY) EquipAnimationVersionSetting.V1_7 else EquipAnimationVersionSetting.VANILLA

    @JvmField
    var durabilityBarColors = LEGACY

    @JvmField
    var legacyItemRarities = LEGACY

    @JvmField
    var heldItemVisibilityInBoat = LEGACY

    @JvmField
    var itemPickupPosition = LEGACY

    @JvmField
    var eggSnowballParticles = LEGACY

    // Item Swing
    @JvmField
    var customSwingSpeed = false

    @JvmField
    var itemSwingSpeed = 0.0F

    @JvmField
    var hasteSwingSpeed = 0.0F

    @JvmField
    var miningFatigueSwingSpeed = 0.0F

    @JvmField
    var ignoreHasteSpeed = false

    @JvmField
    var ignoreMiningFatigueSpeed = false

    @JvmField
    var offhandUsageSwinging = false

    @JvmField
    var alwaysUsageSwing = false

    @JvmField
    var fakeMissPenaltySwing = true

    @JvmField
    var fakeMissPenaltyParticles = false

    @JvmField
    var disableSwingTranslate = false

    @JvmField
    var disableSwingPivot = false

    @JvmField
    var disableSwingRotation = false

    @JvmField
    var legacySwingAnimation = false

    @JvmField
    var swapSwingAnimation = SwapSwingAnimationSetting.V26_2

    // Item Modifications
    @JvmField
    var itemScaleX = 1.0F

    @JvmField
    var itemScaleY = 1.0F

    @JvmField
    var itemScaleZ = 1.0F

    @JvmField
    var itemOffsetX = 0.0F

    @JvmField
    var itemOffsetY = 0.0F

    @JvmField
    var itemOffsetZ = 0.0F

    @JvmField
    var itemRotationX = 0.0F

    @JvmField
    var itemRotationY = 0.0F

    @JvmField
    var itemRotationZ = 0.0F

    @JvmField
    var applyCustomizationToBlockItems = true

    @JvmField
    var scaleAnimationsWithItem = true

    @JvmField
    var scaleHandWithItem = false

    @JvmField
    var itemDrops2DColors = false

    @JvmField
    var legacyProjectiles = false

    @JvmField
    var xpOrbPosition = false

    @JvmField
    var fireballModel = false

    @JvmField
    var disableItemPickupAnimation = false

    @JvmField
    var itemPickupOffset = 0.0F

    @JvmField
    var entityItemPositions = true

    @JvmField
    var disableHandSway = false

    @JvmField
    var reequipSpeed = 0.4F

    @JvmField
    var smartSwingScaling = false

    @JvmField
    var disableDropSwingInContainers = false

    @JvmField
    var resetMiningOnUse = false

    @JvmField
    var blockHitWhileMining = true

    @JvmField
    var disableAdventureSwing = false

    @JvmField
    var disableAdventureUsageSwinging = false

    @JvmField
    var disableAdventureUsageParticles = false

    @JvmField
    var lunarBlockHitPosition = false

    @JvmField
    var lunarItemPositions = false

    @JvmField
    var potionColors = PotionColorsSetting.VANILLA

    @JvmField
    var coloredPotionBottles = false

    @JvmField
    var fishingRodLineFov = true

    @JvmField
    var fishingRodLineThickness = 0.0F

    @JvmField
    var customRodLine = false

    @JvmField
    var rodLinePositionX = 0.0F

    @JvmField
    var rodLinePositionY = 0.0F

    @JvmField
    var rodLinePositionZ = 0.0F

    @JvmField
    var swingPositionX = 0.0F

    @JvmField
    var swingPositionY = 0.0F

    @JvmField
    var swingPositionZ = 0.0F

    @JvmField
    var consumePositionX = 0.0F

    @JvmField
    var consumePositionY = 0.0F

    @JvmField
    var consumePositionZ = 0.0F

    @JvmField
    var consumeRotationX = 0.0F

    @JvmField
    var consumeRotationY = 0.0F

    @JvmField
    var consumeRotationZ = 0.0F

    @JvmField
    var consumeScale = 0.0F

    @JvmField
    var consumeIntensity = 0.0F

    @JvmField
    var consumeSpeed = 0.0F

    @JvmField
    var scaleConsumeWithItem = false

    @JvmField
    var disableConsumeCentering = false

    @JvmField
    var blockingPositionX = 0.0F

    @JvmField
    var blockingPositionY = 0.0F

    @JvmField
    var blockingPositionZ = 0.0F

    @JvmField
    var blockingRotationX = 0.0F

    @JvmField
    var blockingRotationY = 0.0F

    @JvmField
    var blockingRotationZ = 0.0F

    @JvmField
    var blockingScale = 0.0F

    @JvmField
    var thirdPersonBlockingPositionX = 0.0F

    @JvmField
    var thirdPersonBlockingPositionY = 0.0F

    @JvmField
    var thirdPersonBlockingPositionZ = 0.0F

    @JvmField
    var thirdPersonBlockingRotationX = 0.0F

    @JvmField
    var thirdPersonBlockingRotationY = 0.0F

    @JvmField
    var thirdPersonBlockingRotationZ = 0.0F

    @JvmField
    var droppedPositionX = 0.0F

    @JvmField
    var droppedPositionY = 0.0F

    @JvmField
    var droppedPositionZ = 0.0F

    @JvmField
    var droppedRotationX = 0.0F

    @JvmField
    var droppedRotationY = 0.0F

    @JvmField
    var droppedRotationZ = 0.0F

    @JvmField
    var droppedScale = 0.0F

    @JvmField
    var projectilePositionX = 0.0F

    @JvmField
    var projectilePositionY = 0.0F

    @JvmField
    var projectilePositionZ = 0.0F

    @JvmField
    var projectileRotationX = 0.0F

    @JvmField
    var projectileRotationY = 0.0F

    @JvmField
    var projectileRotationZ = 0.0F

    @JvmField
    var projectileScale = 0.0F

    @JvmField
    var fireballPositionX = 0.0F

    @JvmField
    var fireballPositionY = 0.0F

    @JvmField
    var fireballPositionZ = 0.0F

    @JvmField
    var fireballRotationX = 0.0F

    @JvmField
    var fireballRotationY = 0.0F

    @JvmField
    var fireballRotationZ = 0.0F

    @JvmField
    var fireballScale = 0.0F

    fun customizesItemOffsetOrScale(): Boolean =
        itemOffsetX != 0.0F || itemOffsetY != 0.0F || itemOffsetZ != 0.0F || itemScaleX != 1.0F || itemScaleY != 1.0F || itemScaleZ != 1.0F

    fun customizesThirdPersonBlocking(): Boolean =
        thirdPersonBlockingPositionX != 0.0F || thirdPersonBlockingPositionY != 0.0F || thirdPersonBlockingPositionZ != 0.0F ||
            thirdPersonBlockingRotationX != 0.0F || thirdPersonBlockingRotationY != 0.0F || thirdPersonBlockingRotationZ != 0.0F

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "items")

        bundle.tab("position")
            .enumEntry("firstPersonItemPositions", FirstPersonItemPositionsSetting::class.java)
            .enumEntry("thirdPersonItemPositions", ThirdPersonItemPositionsSetting::class.java)
            .enumEntry("fishingRodVersion", FishingRodVersionSetting::class.java)

        bundle.tab("interaction")
            .enumEntry("punchingDuringUsage", BlockHittingSetting::class.java)
            .enumEntry("punchingDuringUsageParticles", BlockHittingParticlesSetting::class.java)
            .enumEntry("equipAnimationVersion", EquipAnimationVersionSetting::class.java)

        bundle.tab("item_visual")
            .enumEntry("itemGlint", ItemGlintSetting::class.java)
            .enumEntry("armorGlint", ArmorGlintSetting::class.java)
            .enumEntry("potionGlint", PotionGlintSetting::class.java)
            .enumEntry("droppedItems2D", DroppedItemsSetting::class.java)
            .enumEntry("usingTextureInGUI", UsingTextureInGUISetting::class.java)

        bundle.group("combat")
            .booleanEntry("blockHitWhileMining")
            .booleanEntry("lunarBlockHitPosition")
            .booleanEntry("alwaysUsageSwing")
            .booleanEntry("offhandUsageSwinging")
            .booleanEntry("fakeMissPenaltySwing")
            .booleanEntry("fakeMissPenaltyParticles")
            .booleanEntry("legacySwingAnimation")
            .floatRange("reequipSpeed", 0.1F, 1.0F, 0.05F)
            .booleanEntry("disableSwingOnUse")
            .booleanEntry("disableSwingOnEntityInteract")
            .enumEntry("dropSwing", DropSwingSetting::class.java)
            .booleanEntry("disableDropSwingInContainers")
            .enumEntry("swapSwingAnimation", SwapSwingAnimationSetting::class.java)
            .booleanEntry("disableHandSway")
            .booleanEntry("resetMiningOnUse")
            .booleanEntry("disableAdventureSwing")
            .booleanEntry("disableAdventureUsageSwinging")
            .booleanEntry("disableAdventureUsageParticles")

        bundle.group("transformations")
            .booleanEntry("strictItemPositionsInThirdPerson")
            .booleanEntry("entityItemPositions")
            .booleanEntry("lunarItemPositions")
            .booleanEntry("thinBlockPositions")
            .booleanEntry("skullPosition")
            .booleanEntry("heldItemVisibilityInBoat")

        bundle.group("item_modifications")
            .floatRange("itemScaleX", 0.2F, 2.0F, 0.1F)
            .floatRange("itemScaleY", 0.2F, 2.0F, 0.1F)
            .floatRange("itemScaleZ", 0.2F, 2.0F, 0.1F)
            .floatEntry("itemOffsetX")
            .floatEntry("itemOffsetY")
            .floatEntry("itemOffsetZ")
            .floatEntry("itemRotationX")
            .floatEntry("itemRotationY")
            .floatEntry("itemRotationZ")
            .booleanEntry("applyCustomizationToBlockItems")
            .booleanEntry("scaleAnimationsWithItem")
            .booleanEntry("scaleHandWithItem")
            .booleanEntry("smartSwingScaling")

        bundle.group("item_swing")
            .booleanEntry("customSwingSpeed")
            .floatRange("itemSwingSpeed", -2.0F, 1.0F, 0.1F)
            .floatRange("hasteSwingSpeed", -2.0F, 1.0F, 0.1F)
            .floatRange("miningFatigueSwingSpeed", -2.0F, 1.0F, 0.1F)
            .booleanEntry("ignoreHasteSpeed")
            .booleanEntry("ignoreMiningFatigueSpeed")
            .booleanEntry("disableSwingTranslate")
            .booleanEntry("disableSwingPivot")
            .booleanEntry("disableSwingRotation")

        bundle.group("drops2d")
            .booleanEntry("itemDropsFaceCameraRotationFix")
            .booleanEntry("glintOnItemDrops2D")
            .booleanEntry("itemDrops2DColors")
            .booleanEntry("itemFramed2D")
            .booleanEntry("glintOnItemFramed2D")
            .booleanEntry("itemPickupPosition")
            .booleanEntry("disableItemPickupAnimation")
            .floatRange("itemPickupOffset", -1.0F, 1.0F, 0.05F)

        bundle.group("legacy_drops")
            .booleanEntry("legacyProjectiles")
            .booleanEntry("fireballModel")
            .booleanEntry("eggSnowballParticles")
            .booleanEntry("xpOrbPosition")

        bundle.group("other")
            .booleanEntry("durabilityBarColors")
            .booleanEntry("legacyItemRarities")

        bundle.group("legacy_potions")
            .enumEntry("potionColors", PotionColorsSetting::class.java)
            .booleanEntry("coloredPotionBottles")

        bundle.group("legacy_fishing")
            .booleanEntry("thinFishingRodLineThickness")
            .booleanEntry("fishingRodLineFov")
            .floatRange("fishingRodLineThickness", 0.0F, 10.0F, 0.5F)
            .booleanEntry("customRodLine")
            .floatRange("rodLinePositionX", -2.0F, 2.0F, 0.01F)
            .floatRange("rodLinePositionY", -2.0F, 2.0F, 0.01F)
            .floatRange("rodLinePositionZ", -2.0F, 2.0F, 0.01F)

        bundle.group("swing_position")
            .floatRange("swingPositionX", -2.0F, 2.0F, 0.01F)
            .floatRange("swingPositionY", -2.0F, 2.0F, 0.01F)
            .floatRange("swingPositionZ", -2.0F, 2.0F, 0.01F)

        bundle.group("consume_position")
            .floatRange("consumePositionX", -2.0F, 2.0F, 0.01F)
            .floatRange("consumePositionY", -2.0F, 2.0F, 0.01F)
            .floatRange("consumePositionZ", -2.0F, 2.0F, 0.01F)
            .floatRange("consumeRotationX", -180.0F, 180.0F, 1.0F)
            .floatRange("consumeRotationY", -180.0F, 180.0F, 1.0F)
            .floatRange("consumeRotationZ", -180.0F, 180.0F, 1.0F)
            .floatRange("consumeScale", -1.0F, 1.0F, 0.01F)
            .floatRange("consumeIntensity", -1.0F, 1.0F, 0.05F)
            .floatRange("consumeSpeed", -1.0F, 1.0F, 0.05F)
            .booleanEntry("scaleConsumeWithItem")
            .booleanEntry("disableConsumeCentering")

        bundle.group("blocking_position")
            .floatRange("blockingPositionX", -2.0F, 2.0F, 0.01F)
            .floatRange("blockingPositionY", -2.0F, 2.0F, 0.01F)
            .floatRange("blockingPositionZ", -2.0F, 2.0F, 0.01F)
            .floatRange("blockingRotationX", -180.0F, 180.0F, 1.0F)
            .floatRange("blockingRotationY", -180.0F, 180.0F, 1.0F)
            .floatRange("blockingRotationZ", -180.0F, 180.0F, 1.0F)
            .floatRange("blockingScale", -1.0F, 1.0F, 0.01F)

        bundle.thirdPersonBlockingGroup()

        bundle.group("dropped_position")
            .floatRange("droppedPositionX", -2.0F, 2.0F, 0.01F)
            .floatRange("droppedPositionY", -2.0F, 2.0F, 0.01F)
            .floatRange("droppedPositionZ", -2.0F, 2.0F, 0.01F)
            .floatRange("droppedRotationX", -180.0F, 180.0F, 1.0F)
            .floatRange("droppedRotationY", -180.0F, 180.0F, 1.0F)
            .floatRange("droppedRotationZ", -180.0F, 180.0F, 1.0F)
            .floatRange("droppedScale", -1.0F, 1.0F, 0.01F)

        bundle.group("projectile_position")
            .floatRange("projectilePositionX", -2.0F, 2.0F, 0.01F)
            .floatRange("projectilePositionY", -2.0F, 2.0F, 0.01F)
            .floatRange("projectilePositionZ", -2.0F, 2.0F, 0.01F)
            .floatRange("projectileRotationX", -180.0F, 180.0F, 1.0F)
            .floatRange("projectileRotationY", -180.0F, 180.0F, 1.0F)
            .floatRange("projectileRotationZ", -180.0F, 180.0F, 1.0F)
            .floatRange("projectileScale", -1.0F, 1.0F, 0.01F)

        bundle.group("fireball_position")
            .floatRange("fireballPositionX", -2.0F, 2.0F, 0.01F)
            .floatRange("fireballPositionY", -2.0F, 2.0F, 0.01F)
            .floatRange("fireballPositionZ", -2.0F, 2.0F, 0.01F)
            .floatRange("fireballRotationX", -180.0F, 180.0F, 1.0F)
            .floatRange("fireballRotationY", -180.0F, 180.0F, 1.0F)
            .floatRange("fireballRotationZ", -180.0F, 180.0F, 1.0F)
            .floatRange("fireballScale", -1.0F, 1.0F, 0.01F)

        return bundle
    }

    private fun EntryBundle.thirdPersonBlockingGroup() {
        group("third_person_blocking_position")
            .floatRange("thirdPersonBlockingPositionX", -2.0F, 2.0F, 0.01F)
            .floatRange("thirdPersonBlockingPositionY", -2.0F, 2.0F, 0.01F)
            .floatRange("thirdPersonBlockingPositionZ", -2.0F, 2.0F, 0.01F)
            .floatRange("thirdPersonBlockingRotationX", -180.0F, 180.0F, 1.0F)
            .floatRange("thirdPersonBlockingRotationY", -180.0F, 180.0F, 1.0F)
            .floatRange("thirdPersonBlockingRotationZ", -180.0F, 180.0F, 1.0F)
    }
}
