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

package org.polyfrost.overflowanimations.util.config

import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.util.enums.ArmorGlintSetting
import org.polyfrost.overflowanimations.util.enums.BackwardsWalkingSetting
import org.polyfrost.overflowanimations.util.enums.BlockHittingParticlesSetting
import org.polyfrost.overflowanimations.util.enums.BlockHittingSetting
import org.polyfrost.overflowanimations.util.enums.BlockMiningProgressSetting
import org.polyfrost.overflowanimations.util.enums.CameraVersionSetting
import org.polyfrost.overflowanimations.util.enums.CapeMovementSetting
import org.polyfrost.overflowanimations.util.enums.DamageTiltSetting
import org.polyfrost.overflowanimations.util.enums.DamageTintSetting
import org.polyfrost.overflowanimations.util.enums.DebugCrosshairSetting
import org.polyfrost.overflowanimations.util.enums.DropSwingSetting
import org.polyfrost.overflowanimations.util.enums.DroppedItemsSetting
import org.polyfrost.overflowanimations.util.enums.EquipAnimationVersionSetting
import org.polyfrost.overflowanimations.util.enums.FirstPersonItemPositionsSetting
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting
import org.polyfrost.overflowanimations.util.enums.HeadRotationInterpolationSetting
import org.polyfrost.overflowanimations.util.enums.HeartFlashingSetting
import org.polyfrost.overflowanimations.util.enums.HitColorArmorSetting
import org.polyfrost.overflowanimations.util.enums.InventoryEffectsSetting
import org.polyfrost.overflowanimations.util.enums.ItemGlintSetting
import org.polyfrost.overflowanimations.util.enums.PotionGlintSetting
import org.polyfrost.overflowanimations.util.enums.SlimArmPositionSetting
import org.polyfrost.overflowanimations.util.enums.SneakAnimationSetting
import org.polyfrost.overflowanimations.util.enums.SneakBobbingSetting
import org.polyfrost.overflowanimations.util.enums.SneakEyeHeightSetting
import org.polyfrost.overflowanimations.util.enums.SwapSwingAnimationSetting
import org.polyfrost.overflowanimations.util.enums.TabListSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonBlockAnimationSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonCrosshairSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonItemPositionsSetting
import org.polyfrost.overflowanimations.util.enums.UnsneakSetting
import org.polyfrost.overflowanimations.util.enums.UseEquipAnimationSetting
import org.polyfrost.overflowanimations.util.enums.UsingTextureInGUISetting
import org.polyfrost.overflowanimations.util.enums.ViewBobbingTiltSetting
import org.polyfrost.overflowanimations.util.enums.VoidFogSetting

enum class PresetVersion(private val applier: Runnable) {
    V1_7({
        // Values
        val movement = OverflowAnimationsConfig.instance().movement
        movement.sneakAnimation = SneakAnimationSetting.V1_7
        movement.sneakEyeHeight = SneakEyeHeightSetting.V1_8
        movement.longerUnsneak = UnsneakSetting.LONG
        movement.capeMovement = CapeMovementSetting.V1_12
        movement.disableCapeSwingRotation = true
        movement.capeChestplateTranslation = true
        movement.capeSneakPosition = true
        movement.backwardsWalking = BackwardsWalkingSetting.V1_8
        movement.uncapBlockingHeadRotation = true
        movement.headRotationInterpolation = HeadRotationInterpolationSetting.V1_8
        movement.sneakBobbing = SneakBobbingSetting.V1_21_1
        movement.deathLimbs = true
        movement.bowArmMovement = true
        movement.slimArmPosition = SlimArmPositionSetting.V1_8
        movement.damageTilt = DamageTiltSetting.V1_8
        movement.offsetHurtTiltTime = true

        val screen = OverflowAnimationsConfig.instance().screen
        screen.thirdPersonCrosshair = ThirdPersonCrosshairSetting.V1_8
        screen.oldCraftingSlotsPosition = true
        screen.debugCrosshairStyle = DebugCrosshairSetting.V1_7
        screen.tabListStyle = TabListSetting.V1_7
        screen.healthBarFlashing = HeartFlashingSetting.V1_7
        screen.centerScrollableListWidgets = true
        screen.listWidgetSelectedBorderColor = true
        screen.legacyWidgetHoverTextColor = true
        screen.disableDebugHudBackground = true
        screen.debugHudTextShadow = true
        screen.disableCameraTransparentPassthrough = true
        screen.tooltipStyleRendering = true
        screen.slotHoverStyleRendering = true
        screen.listBackgroundGradient = true
        screen.inventoryEffects = InventoryEffectsSetting.V1_8
        screen.panoramaRendering = true
        screen.legacyLoadingScreen = true
        screen.oldChatPosition = true
        screen.oldCrosshairPosition = true
        screen.disconnectServerToTitleScreen = true
        screen.cameraVersion = CameraVersionSetting.V1_8

        val items = OverflowAnimationsConfig.instance().items
        items.itemGlint = ItemGlintSetting.V1_7
        items.armorGlint = ArmorGlintSetting.V1_8
        items.potionGlint = PotionGlintSetting.V1_7
        items.droppedItems2D = DroppedItemsSetting.FLAT
        items.itemFramed2D = true
        items.firstPersonItemPositions = FirstPersonItemPositionsSetting.V1_7
        items.thirdPersonItemPositions = ThirdPersonItemPositionsSetting.V1_7
        items.thinBlockPositions = true
        items.skullPosition = true
        items.fishingRodVersion = FishingRodVersionSetting.V1_7
        items.punchingDuringUsageParticles = BlockHittingParticlesSetting.SHOWN
        items.fakeMissPenaltySwing = true
        items.legacySwingAnimation = true
        items.swapSwingAnimation = SwapSwingAnimationSetting.V26_2
        items.xpOrbPosition = true
        items.punchingDuringUsage = BlockHittingSetting.V1_7
        items.equipAnimationVersion = EquipAnimationVersionSetting.V1_7
        items.disableSwingOnUse = true
        items.dropSwing = DropSwingSetting.V1_8
        items.disableSwingOnEntityInteract = true
        items.usingTextureInGUI = UsingTextureInGUISetting.V1_8
        items.durabilityBarColors = true
        items.legacyItemRarities = true
        items.heldItemVisibilityInBoat = true
        items.itemPickupPosition = true
        items.eggSnowballParticles = true

        val other = OverflowAnimationsConfig.instance().other
        other.blueVoidSky = true
        other.cloudHeight = true
        other.playerVoidBox = true
        other.thirdPersonBlockAnimation = ThirdPersonBlockAnimationSetting.V1_7
        other.lockBlockingArmRotation = true
        other.projectileAgeCheck = true
        other.blockMiningProgress = BlockMiningProgressSetting.V1_8
        other.disableInventoryEntityScissor = true
        other.blockOutlineRendering = true
        other.disableModelWhilstSleeping = true
        other.hitColorArmor = HitColorArmorSetting.RED
        other.glintAffectsArmorTint = true
        other.damageTintStyle = DamageTintSetting.V1_7
        other.maxGlintProperties = true
        other.restoreParticleBlending = true
        other.heldItemArmLogic = false
        other.flameDimensions = true
        other.flameOffset = true
        other.persistentBlockOutline = true
        other.oldCloudRendering = true
        other.fastGrass = false
        other.voidFog = VoidFogSetting.PARTICLES
        other.oldY0Height = false
        other.oldWaterColorEffects = false
        other.oldWaterOverlayOpacity = true
        other.oldWaterColorFog = true
        other.disableRandomBlockRotations = true
        other.legacyDiffuseLighting = true
        other.legacyLightmap = true
        other.legacyFogDarkness = true
        other.legacySplashPosition = true

        val fixes = OverflowAnimationsConfig.instance().fixes
        fixes.fixSneakingFeetPosition = true
        fixes.fixOffHandUsingPose = true
        fixes.fixFireballClientsideVisual = true
        fixes.fixTextStrikethroughStyle = true
        fixes.viewBobbingTilt = ViewBobbingTiltSetting.V1_8
        fixes.useEquipAnimation = UseEquipAnimationSetting.V1_8
        fixes.oldSkyRenderingCheck = true
        //? if >=26.1
        fixes.smoothParticles = true
    }),
    V1_8({
        // Values
        val movement = OverflowAnimationsConfig.instance().movement
        movement.sneakAnimation = SneakAnimationSetting.V1_8
        movement.sneakEyeHeight = SneakEyeHeightSetting.V1_8
        movement.longerUnsneak = UnsneakSetting.MATCH_SNEAK_ANIMATION
        movement.capeMovement = CapeMovementSetting.V1_12
        movement.disableCapeSwingRotation = true
        movement.capeChestplateTranslation = false
        movement.capeSneakPosition = false
        movement.backwardsWalking = BackwardsWalkingSetting.V1_8
        movement.uncapBlockingHeadRotation = true
        movement.headRotationInterpolation = HeadRotationInterpolationSetting.V1_8
        movement.sneakBobbing = SneakBobbingSetting.V1_21_1
        movement.deathLimbs = true
        movement.bowArmMovement = false
        movement.slimArmPosition = SlimArmPositionSetting.V1_8
        movement.damageTilt = DamageTiltSetting.V1_8
        movement.offsetHurtTiltTime = false

        val screen = OverflowAnimationsConfig.instance().screen
        screen.thirdPersonCrosshair = ThirdPersonCrosshairSetting.V1_8
        screen.oldCraftingSlotsPosition = true
        screen.debugCrosshairStyle = DebugCrosshairSetting.V1_8
        screen.tabListStyle = TabListSetting.V1_8
        screen.healthBarFlashing = HeartFlashingSetting.V1_8
        screen.centerScrollableListWidgets = false
        screen.listWidgetSelectedBorderColor = true
        screen.legacyWidgetHoverTextColor = true
        screen.disableDebugHudBackground = false
        screen.debugHudTextShadow = false
        screen.disableCameraTransparentPassthrough = true
        screen.tooltipStyleRendering = true
        screen.slotHoverStyleRendering = true
        screen.listBackgroundGradient = true
        screen.inventoryEffects = InventoryEffectsSetting.V1_8
        screen.panoramaRendering = true
        screen.legacyLoadingScreen = true
        screen.oldChatPosition = true
        screen.oldCrosshairPosition = true
        screen.disconnectServerToTitleScreen = false
        screen.cameraVersion = CameraVersionSetting.V1_8

        val items = OverflowAnimationsConfig.instance().items
        items.itemGlint = ItemGlintSetting.V1_8
        items.armorGlint = ArmorGlintSetting.V1_8
        items.potionGlint = PotionGlintSetting.V1_8
        items.droppedItems2D = DroppedItemsSetting.MODEL
        items.itemFramed2D = false
        items.firstPersonItemPositions = FirstPersonItemPositionsSetting.V1_8
        items.thirdPersonItemPositions = ThirdPersonItemPositionsSetting.V1_8
        items.thinBlockPositions = false
        items.skullPosition = true
        items.fishingRodVersion = FishingRodVersionSetting.V1_8
        items.punchingDuringUsageParticles = BlockHittingParticlesSetting.HIDDEN
        items.fakeMissPenaltySwing = false
        items.legacySwingAnimation = true
        items.swapSwingAnimation = SwapSwingAnimationSetting.V26_2
        items.xpOrbPosition = false
        items.punchingDuringUsage = BlockHittingSetting.V1_8
        items.equipAnimationVersion = EquipAnimationVersionSetting.V1_8
        items.disableSwingOnUse = true
        items.dropSwing = DropSwingSetting.V1_8
        items.disableSwingOnEntityInteract = true
        items.usingTextureInGUI = UsingTextureInGUISetting.V1_8
        items.durabilityBarColors = true
        items.legacyItemRarities = true
        items.heldItemVisibilityInBoat = true
        items.itemPickupPosition = false
        items.eggSnowballParticles = false

        val other = OverflowAnimationsConfig.instance().other
        other.blueVoidSky = true
        other.cloudHeight = true
        other.playerVoidBox = true
        other.thirdPersonBlockAnimation = ThirdPersonBlockAnimationSetting.V1_8
        other.lockBlockingArmRotation = true
        other.projectileAgeCheck = true
        other.blockMiningProgress = BlockMiningProgressSetting.V1_8
        other.disableInventoryEntityScissor = true
        other.blockOutlineRendering = true
        other.disableModelWhilstSleeping = true
        other.hitColorArmor = HitColorArmorSetting.UNCHANGED
        other.glintAffectsArmorTint = false
        other.damageTintStyle = DamageTintSetting.VANILLA
        other.maxGlintProperties = true
        other.restoreParticleBlending = true
        other.heldItemArmLogic = true
        other.flameDimensions = true
        other.flameOffset = false
        other.persistentBlockOutline = false
        other.oldCloudRendering = true
        other.fastGrass = false
        other.voidFog = VoidFogSetting.OFF
        other.oldY0Height = false
        other.oldWaterColorEffects = false
        other.oldWaterOverlayOpacity = true
        other.oldWaterColorFog = true
        other.disableRandomBlockRotations = false
        other.legacyDiffuseLighting = true
        other.legacyLightmap = true
        other.legacyFogDarkness = true
        other.legacySplashPosition = true

        val fixes = OverflowAnimationsConfig.instance().fixes
        fixes.fixSneakingFeetPosition = true
        fixes.fixOffHandUsingPose = true
        fixes.fixFireballClientsideVisual = true
        fixes.fixTextStrikethroughStyle = true
        fixes.viewBobbingTilt = ViewBobbingTiltSetting.V1_8
        fixes.useEquipAnimation = UseEquipAnimationSetting.V1_8
        fixes.oldSkyRenderingCheck = true
        //? if >=26.1
        fixes.smoothParticles = true
    }),
    VANILLA({
        // Values
        val movement = OverflowAnimationsConfig.instance().movement
        movement.sneakAnimation = SneakAnimationSetting.VANILLA
        movement.sneakEyeHeight = SneakEyeHeightSetting.VANILLA
        movement.longerUnsneak = UnsneakSetting.MATCH_SNEAK_ANIMATION
        //? if <=1.8.9 {
        /*movement.capeMovement = CapeMovementSetting.V1_12
        *///?} else {
        movement.capeMovement = CapeMovementSetting.V1_13
        //?}
        movement.disableCapeSwingRotation = false
        movement.capeChestplateTranslation = false
        movement.capeSneakPosition = false
        movement.backwardsWalking = BackwardsWalkingSetting.VANILLA
        movement.uncapBlockingHeadRotation = false
        movement.headRotationInterpolation = HeadRotationInterpolationSetting.VANILLA
        movement.sneakBobbing = SneakBobbingSetting.VANILLA
        movement.deathLimbs = false
        movement.bowArmMovement = false
        movement.slimArmPosition = SlimArmPositionSetting.VANILLA
        movement.damageTilt = DamageTiltSetting.VANILLA
        movement.offsetHurtTiltTime = false

        val screen = OverflowAnimationsConfig.instance().screen
        screen.thirdPersonCrosshair = ThirdPersonCrosshairSetting.VANILLA
        screen.oldCraftingSlotsPosition = false
        screen.debugCrosshairStyle = DebugCrosshairSetting.VANILLA
        screen.tabListStyle = TabListSetting.V1_8
        screen.healthBarFlashing = HeartFlashingSetting.V1_8
        screen.centerScrollableListWidgets = false
        screen.listWidgetSelectedBorderColor = false
        screen.legacyWidgetHoverTextColor = false
        screen.disableDebugHudBackground = false
        screen.debugHudTextShadow = false
        screen.disableCameraTransparentPassthrough = false
        screen.tooltipStyleRendering = false
        screen.slotHoverStyleRendering = false
        screen.listBackgroundGradient = false
        screen.inventoryEffects = InventoryEffectsSetting.VANILLA
        screen.panoramaRendering = false
        screen.legacyLoadingScreen = false
        screen.oldChatPosition = false
        screen.oldCrosshairPosition = false
        screen.disconnectServerToTitleScreen = false
        screen.cameraVersion = CameraVersionSetting.VANILLA

        val items = OverflowAnimationsConfig.instance().items
        items.itemGlint = ItemGlintSetting.VANILLA
        items.armorGlint = ArmorGlintSetting.VANILLA
        items.potionGlint = PotionGlintSetting.VANILLA
        items.droppedItems2D = DroppedItemsSetting.MODEL
        items.itemFramed2D = false
        items.firstPersonItemPositions = FirstPersonItemPositionsSetting.V1_8
        items.thirdPersonItemPositions = ThirdPersonItemPositionsSetting.V1_8
        items.thinBlockPositions = false
        items.skullPosition = false
        items.fishingRodVersion = FishingRodVersionSetting.VANILLA
        items.punchingDuringUsageParticles = BlockHittingParticlesSetting.HIDDEN
        items.fakeMissPenaltySwing = false
        items.legacySwingAnimation = false
        items.swapSwingAnimation = SwapSwingAnimationSetting.VANILLA
        items.xpOrbPosition = false
        items.punchingDuringUsage = BlockHittingSetting.V1_8
        items.equipAnimationVersion = EquipAnimationVersionSetting.VANILLA
        items.disableSwingOnUse = false
        items.dropSwing = DropSwingSetting.VANILLA
        items.disableSwingOnEntityInteract = false
        items.usingTextureInGUI = UsingTextureInGUISetting.VANILLA
        items.durabilityBarColors = false
        items.legacyItemRarities = false
        items.heldItemVisibilityInBoat = false
        items.itemPickupPosition = false
        items.eggSnowballParticles = false

        val other = OverflowAnimationsConfig.instance().other
        other.blueVoidSky = false
        other.cloudHeight = false
        other.playerVoidBox = false
        other.thirdPersonBlockAnimation = ThirdPersonBlockAnimationSetting.V1_8
        other.lockBlockingArmRotation = false
        other.projectileAgeCheck = false
        other.blockMiningProgress = BlockMiningProgressSetting.VANILLA
        other.disableInventoryEntityScissor = false
        other.blockOutlineRendering = false
        other.disableModelWhilstSleeping = false
        other.hitColorArmor = HitColorArmorSetting.UNCHANGED
        other.glintAffectsArmorTint = false
        other.damageTintStyle = DamageTintSetting.VANILLA
        other.maxGlintProperties = false
        other.restoreParticleBlending = false
        other.heldItemArmLogic = false
        other.flameDimensions = false
        other.flameOffset = false
        other.persistentBlockOutline = false
        other.oldCloudRendering = false
        other.fastGrass = false
        other.voidFog = VoidFogSetting.OFF
        other.oldY0Height = false
        other.oldWaterColorEffects = false
        other.oldWaterOverlayOpacity = false
        other.oldWaterColorFog = false
        other.disableRandomBlockRotations = false
        other.legacyDiffuseLighting = false
        other.legacyLightmap = false
        other.legacyFogDarkness = false
        other.legacySplashPosition = false

        val fixes = OverflowAnimationsConfig.instance().fixes
        fixes.fixSneakingFeetPosition = false
        fixes.fixOffHandUsingPose = false
        fixes.fixFireballClientsideVisual = false
        fixes.fixTextStrikethroughStyle = false
        fixes.viewBobbingTilt = ViewBobbingTiltSetting.VANILLA
        fixes.useEquipAnimation = UseEquipAnimationSetting.VANILLA
        fixes.oldSkyRenderingCheck = false
        //? if >=26.1
        fixes.smoothParticles = false
    });

    fun apply(reload: Boolean = true) {
        this.applier.run()
        OverflowAnimationsConfig.instance().save()
        if (reload) {
            OverflowAnimations.reload()
        }
    }
}
