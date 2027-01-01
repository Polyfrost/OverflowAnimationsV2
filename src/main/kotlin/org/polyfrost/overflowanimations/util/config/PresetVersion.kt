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
import org.polyfrost.overflowanimations.util.enums.PotionColorsSetting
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
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_11Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_12Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_13Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_13_2Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_14Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_15Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_16Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_17Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_18Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_19_4Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_20Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_20_2Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_20_5Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_21Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_21_2Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_21_6Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_8Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_9Setting

enum class PresetVersion(private val applier: Runnable) {
    V1_7({
        // Values
        val movement = OverflowAnimationsConfig.instance().movement
        movement.sneakAnimation = SneakAnimationSetting.V1_7
        movement.sneakEyeHeight = SneakEyeHeightSetting.V1_8
        movement.longerUnsneak = UnsneakSetting.LONG
        movement.capeMovement = CapeMovementSetting.V1_12
        movement.disableCapeSwingRotation = ChangedIn1_21_2Setting.V1_21_1
        movement.capeChestplateTranslation = ChangedIn1_8Setting.V1_7
        movement.capeSneakPosition = ChangedIn1_8Setting.V1_7
        movement.backwardsWalking = BackwardsWalkingSetting.V1_8
        movement.uncapBlockingHeadRotation = ChangedIn1_20_2Setting.V1_20_1
        movement.headRotationInterpolation = HeadRotationInterpolationSetting.V1_8
        movement.sneakBobbing = SneakBobbingSetting.V1_21_1
        movement.deathLimbs = ChangedIn1_14Setting.V1_13
        movement.bowArmMovement = ChangedIn1_8Setting.V1_7
        movement.slimArmPosition = SlimArmPositionSetting.V1_8
        movement.damageTilt = DamageTiltSetting.V1_8
        movement.offsetHurtTiltTime = ChangedIn1_8Setting.V1_7

        val screen = OverflowAnimationsConfig.instance().screen
        screen.thirdPersonCrosshair = ThirdPersonCrosshairSetting.V1_8
        screen.oldCraftingSlotsPosition = ChangedIn1_9Setting.V1_8
        screen.debugCrosshairStyle = DebugCrosshairSetting.V1_7
        screen.tabListStyle = TabListSetting.V1_7
        screen.healthBarFlashing = HeartFlashingSetting.V1_7
        screen.centerScrollableListWidgets = ChangedIn1_8Setting.V1_7
        screen.listWidgetSelectedBorderColor = ChangedIn1_16Setting.V1_15
        screen.legacyWidgetHoverTextColor = ChangedIn1_15Setting.V1_14
        screen.disableDebugHudBackground = ChangedIn1_8Setting.V1_7
        screen.debugHudTextShadow = ChangedIn1_8Setting.V1_7
        screen.disableCameraTransparentPassthrough = ChangedIn1_16Setting.V1_15
        screen.tooltipStyleRendering = ChangedIn1_21_2Setting.V1_21_1
        screen.slotHoverStyleRendering = ChangedIn1_21_2Setting.V1_21_1
        screen.listBackgroundGradient = ChangedIn1_20_5Setting.V1_20_4
        screen.inventoryEffects = InventoryEffectsSetting.V1_8
        screen.panoramaRendering = ChangedIn1_13Setting.V1_12
        screen.legacyLoadingScreen = ChangedIn1_14Setting.V1_13
        screen.oldChatPosition = ChangedIn1_12Setting.V1_11
        screen.oldCrosshairPosition = ChangedIn1_14Setting.V1_13
        screen.disconnectServerToTitleScreen = ChangedIn1_8Setting.V1_7
        screen.cameraVersion = CameraVersionSetting.V1_8

        val items = OverflowAnimationsConfig.instance().items
        items.itemGlint = ItemGlintSetting.V1_7
        items.armorGlint = ArmorGlintSetting.V1_8
        items.potionGlint = PotionGlintSetting.V1_7
        items.droppedItems2D = DroppedItemsSetting.FLAT
        items.itemFramed2D = ChangedIn1_8Setting.V1_7
        items.itemDrops2DColors = ChangedIn1_8Setting.V1_7
        items.potionColors = PotionColorsSetting.V1_8
        items.firstPersonItemPositions = FirstPersonItemPositionsSetting.V1_7
        items.thirdPersonItemPositions = ThirdPersonItemPositionsSetting.V1_7
        items.thinBlockPositions = ChangedIn1_8Setting.V1_7
        items.skullPosition = ChangedIn1_9Setting.V1_8
        items.fishingRodVersion = FishingRodVersionSetting.V1_7
        items.punchingDuringUsageParticles = BlockHittingParticlesSetting.SHOWN
        items.fakeMissPenaltySwing = ChangedIn1_8Setting.V1_7
        items.legacySwingAnimation = ChangedIn1_9Setting.V1_8
        items.swapSwingAnimation = SwapSwingAnimationSetting.V26_2
        items.xpOrbPosition = ChangedIn1_8Setting.V1_7
        items.punchingDuringUsage = BlockHittingSetting.V1_7
        items.equipAnimationVersion = EquipAnimationVersionSetting.V1_7
        items.disableSwingOnUse = ChangedIn1_15Setting.V1_14
        items.dropSwing = DropSwingSetting.V1_8
        items.disableSwingOnEntityInteract = ChangedIn1_15Setting.V1_14
        items.usingTextureInGUI = UsingTextureInGUISetting.V1_8
        items.durabilityBarColors = ChangedIn1_11Setting.V1_10
        items.legacyItemRarities = ChangedIn1_21_2Setting.V1_21_1
        items.heldItemVisibilityInBoat = ChangedIn1_9Setting.V1_8
        items.itemPickupPosition = ChangedIn1_8Setting.V1_7
        items.eggSnowballParticles = ChangedIn1_8Setting.V1_7

        val other = OverflowAnimationsConfig.instance().other
        other.blueVoidSky = ChangedIn1_14Setting.V1_13
        other.cloudHeight = ChangedIn1_17Setting.V1_16
        other.playerVoidBox = ChangedIn1_13Setting.V1_12
        other.thirdPersonBlockAnimation = ThirdPersonBlockAnimationSetting.V1_7
        other.lockBlockingArmRotation = ChangedIn1_20Setting.V1_19_4
        other.projectileAgeCheck = ChangedIn1_15Setting.V1_14
        other.blockMiningProgress = BlockMiningProgressSetting.V1_8
        other.disableInventoryEntityScissor = ChangedIn1_20_2Setting.V1_20_1
        other.blockOutlineRendering = ChangedIn1_15Setting.V1_14
        other.disableModelWhilstSleeping = ChangedIn1_13Setting.V1_12
        other.hitColorArmor = HitColorArmorSetting.RED
        other.glintAffectsArmorTint = ChangedIn1_8Setting.V1_7
        other.damageTintStyle = DamageTintSetting.V1_7
        other.maxGlintProperties = ChangedIn1_19_4Setting.V1_19_3
        other.restoreParticleBlending = ChangedIn1_21Setting.V1_20_6
        other.heldItemArmLogic = ChangedIn1_9Setting.VANILLA
        other.flameDimensions = ChangedIn1_13Setting.V1_12
        other.flameOffset = ChangedIn1_8Setting.V1_7
        other.persistentBlockOutline = ChangedIn1_8Setting.V1_7
        other.oldCloudRendering = ChangedIn1_21_6Setting.V1_21_5
        other.fastGrass = ChangedIn1_8Setting.VANILLA
        other.voidFog = VoidFogSetting.PARTICLES
        other.oldY0Height = ChangedIn1_17Setting.VANILLA
        other.oldWaterColorEffects = ChangedIn1_13Setting.VANILLA
        other.oldWaterOverlayOpacity = ChangedIn1_13Setting.V1_12
        other.oldWaterColorFog = ChangedIn1_13Setting.V1_12
        other.disableRandomBlockRotations = ChangedIn1_8Setting.V1_7
        other.legacyDiffuseLighting = ChangedIn1_16Setting.V1_15
        other.legacyLightmap = ChangedIn1_13Setting.V1_12
        other.legacyFogDarkness = ChangedIn1_13_2Setting.V1_13_1
        other.legacySplashPosition = ChangedIn1_13Setting.V1_12

        val fixes = OverflowAnimationsConfig.instance().fixes
        fixes.fixSneakingFeetPosition = ChangedIn1_12Setting.V1_11
        fixes.fixOffHandUsingPose = ChangedIn1_18Setting.V1_17
        fixes.fixFireballClientsideVisual = ChangedIn1_14Setting.V1_13
        fixes.fixTextStrikethroughStyle = ChangedIn1_13Setting.V1_12
        fixes.viewBobbingTilt = ViewBobbingTiltSetting.V1_8
        fixes.useEquipAnimation = UseEquipAnimationSetting.V1_8
        fixes.oldSkyRenderingCheck = ChangedIn1_18Setting.V1_17
        fixes.smoothParticles = ChangedIn1_14Setting.V1_13
    }),
    V1_8({
        // Values
        val movement = OverflowAnimationsConfig.instance().movement
        movement.sneakAnimation = SneakAnimationSetting.V1_8
        movement.sneakEyeHeight = SneakEyeHeightSetting.V1_8
        movement.longerUnsneak = UnsneakSetting.MATCH_SNEAK_ANIMATION
        movement.capeMovement = CapeMovementSetting.V1_12
        movement.disableCapeSwingRotation = ChangedIn1_21_2Setting.V1_21_1
        movement.capeChestplateTranslation = ChangedIn1_8Setting.V1_8
        movement.capeSneakPosition = ChangedIn1_8Setting.V1_8
        movement.backwardsWalking = BackwardsWalkingSetting.V1_8
        movement.uncapBlockingHeadRotation = ChangedIn1_20_2Setting.V1_20_1
        movement.headRotationInterpolation = HeadRotationInterpolationSetting.V1_8
        movement.sneakBobbing = SneakBobbingSetting.V1_21_1
        movement.deathLimbs = ChangedIn1_14Setting.V1_13
        movement.bowArmMovement = ChangedIn1_8Setting.V1_8
        movement.slimArmPosition = SlimArmPositionSetting.V1_8
        movement.damageTilt = DamageTiltSetting.V1_8
        movement.offsetHurtTiltTime = ChangedIn1_8Setting.V1_8

        val screen = OverflowAnimationsConfig.instance().screen
        screen.thirdPersonCrosshair = ThirdPersonCrosshairSetting.V1_8
        screen.oldCraftingSlotsPosition = ChangedIn1_9Setting.V1_8
        screen.debugCrosshairStyle = DebugCrosshairSetting.V1_8
        screen.tabListStyle = TabListSetting.V1_8
        screen.healthBarFlashing = HeartFlashingSetting.V1_8
        screen.centerScrollableListWidgets = ChangedIn1_8Setting.V1_8
        screen.listWidgetSelectedBorderColor = ChangedIn1_16Setting.V1_15
        screen.legacyWidgetHoverTextColor = ChangedIn1_15Setting.V1_14
        screen.disableDebugHudBackground = ChangedIn1_8Setting.V1_8
        screen.debugHudTextShadow = ChangedIn1_8Setting.V1_8
        screen.disableCameraTransparentPassthrough = ChangedIn1_16Setting.V1_15
        screen.tooltipStyleRendering = ChangedIn1_21_2Setting.V1_21_1
        screen.slotHoverStyleRendering = ChangedIn1_21_2Setting.V1_21_1
        screen.listBackgroundGradient = ChangedIn1_20_5Setting.V1_20_4
        screen.inventoryEffects = InventoryEffectsSetting.V1_8
        screen.panoramaRendering = ChangedIn1_13Setting.V1_12
        screen.legacyLoadingScreen = ChangedIn1_14Setting.V1_13
        screen.oldChatPosition = ChangedIn1_12Setting.V1_11
        screen.oldCrosshairPosition = ChangedIn1_14Setting.V1_13
        screen.disconnectServerToTitleScreen = ChangedIn1_8Setting.V1_8
        screen.cameraVersion = CameraVersionSetting.V1_8

        val items = OverflowAnimationsConfig.instance().items
        items.itemGlint = ItemGlintSetting.V1_8
        items.armorGlint = ArmorGlintSetting.V1_8
        items.potionGlint = PotionGlintSetting.V1_8
        items.droppedItems2D = DroppedItemsSetting.MODEL
        items.itemFramed2D = ChangedIn1_8Setting.V1_8
        items.itemDrops2DColors = ChangedIn1_8Setting.V1_8
        items.potionColors = PotionColorsSetting.V1_8
        items.firstPersonItemPositions = FirstPersonItemPositionsSetting.V1_8
        items.thirdPersonItemPositions = ThirdPersonItemPositionsSetting.V1_8
        items.thinBlockPositions = ChangedIn1_8Setting.V1_8
        items.skullPosition = ChangedIn1_9Setting.V1_8
        items.fishingRodVersion = FishingRodVersionSetting.V1_8
        items.punchingDuringUsageParticles = BlockHittingParticlesSetting.HIDDEN
        items.fakeMissPenaltySwing = ChangedIn1_8Setting.V1_8
        items.legacySwingAnimation = ChangedIn1_9Setting.V1_8
        items.swapSwingAnimation = SwapSwingAnimationSetting.V26_2
        items.xpOrbPosition = ChangedIn1_8Setting.V1_8
        items.punchingDuringUsage = BlockHittingSetting.V1_8
        items.equipAnimationVersion = EquipAnimationVersionSetting.V1_8
        items.disableSwingOnUse = ChangedIn1_15Setting.V1_14
        items.dropSwing = DropSwingSetting.V1_8
        items.disableSwingOnEntityInteract = ChangedIn1_15Setting.V1_14
        items.usingTextureInGUI = UsingTextureInGUISetting.V1_8
        items.durabilityBarColors = ChangedIn1_11Setting.V1_10
        items.legacyItemRarities = ChangedIn1_21_2Setting.V1_21_1
        items.heldItemVisibilityInBoat = ChangedIn1_9Setting.V1_8
        items.itemPickupPosition = ChangedIn1_8Setting.V1_8
        items.eggSnowballParticles = ChangedIn1_8Setting.V1_8

        val other = OverflowAnimationsConfig.instance().other
        other.blueVoidSky = ChangedIn1_14Setting.V1_13
        other.cloudHeight = ChangedIn1_17Setting.V1_16
        other.playerVoidBox = ChangedIn1_13Setting.V1_12
        other.thirdPersonBlockAnimation = ThirdPersonBlockAnimationSetting.V1_8
        other.lockBlockingArmRotation = ChangedIn1_20Setting.V1_19_4
        other.projectileAgeCheck = ChangedIn1_15Setting.V1_14
        other.blockMiningProgress = BlockMiningProgressSetting.V1_8
        other.disableInventoryEntityScissor = ChangedIn1_20_2Setting.V1_20_1
        other.blockOutlineRendering = ChangedIn1_15Setting.V1_14
        other.disableModelWhilstSleeping = ChangedIn1_13Setting.V1_12
        other.hitColorArmor = HitColorArmorSetting.UNCHANGED
        other.glintAffectsArmorTint = ChangedIn1_8Setting.V1_8
        other.damageTintStyle = DamageTintSetting.VANILLA
        other.maxGlintProperties = ChangedIn1_19_4Setting.V1_19_3
        other.restoreParticleBlending = ChangedIn1_21Setting.V1_20_6
        other.heldItemArmLogic = ChangedIn1_9Setting.V1_8
        other.flameDimensions = ChangedIn1_13Setting.V1_12
        other.flameOffset = ChangedIn1_8Setting.V1_8
        other.persistentBlockOutline = ChangedIn1_8Setting.V1_8
        other.oldCloudRendering = ChangedIn1_21_6Setting.V1_21_5
        other.fastGrass = ChangedIn1_8Setting.V1_8
        other.voidFog = VoidFogSetting.OFF
        other.oldY0Height = ChangedIn1_17Setting.VANILLA
        other.oldWaterColorEffects = ChangedIn1_13Setting.VANILLA
        other.oldWaterOverlayOpacity = ChangedIn1_13Setting.V1_12
        other.oldWaterColorFog = ChangedIn1_13Setting.V1_12
        other.disableRandomBlockRotations = ChangedIn1_8Setting.V1_8
        other.legacyDiffuseLighting = ChangedIn1_16Setting.V1_15
        other.legacyLightmap = ChangedIn1_13Setting.V1_12
        other.legacyFogDarkness = ChangedIn1_13_2Setting.V1_13_1
        other.legacySplashPosition = ChangedIn1_13Setting.V1_12

        val fixes = OverflowAnimationsConfig.instance().fixes
        fixes.fixSneakingFeetPosition = ChangedIn1_12Setting.V1_11
        fixes.fixOffHandUsingPose = ChangedIn1_18Setting.V1_17
        fixes.fixFireballClientsideVisual = ChangedIn1_14Setting.V1_13
        fixes.fixTextStrikethroughStyle = ChangedIn1_13Setting.V1_12
        fixes.viewBobbingTilt = ViewBobbingTiltSetting.V1_8
        fixes.useEquipAnimation = UseEquipAnimationSetting.V1_8
        fixes.oldSkyRenderingCheck = ChangedIn1_18Setting.V1_17
        fixes.smoothParticles = ChangedIn1_14Setting.V1_13
    }),
    VANILLA({
        // Values
        val movement = OverflowAnimationsConfig.instance().movement
        movement.sneakAnimation = SneakAnimationSetting.VANILLA
        movement.sneakEyeHeight = SneakEyeHeightSetting.VANILLA
        movement.longerUnsneak = UnsneakSetting.VANILLA
        movement.capeMovement = CapeMovementSetting.VANILLA
        movement.disableCapeSwingRotation = ChangedIn1_21_2Setting.VANILLA
        movement.capeChestplateTranslation = ChangedIn1_8Setting.VANILLA
        movement.capeSneakPosition = ChangedIn1_8Setting.VANILLA
        movement.backwardsWalking = BackwardsWalkingSetting.VANILLA
        movement.uncapBlockingHeadRotation = ChangedIn1_20_2Setting.VANILLA
        movement.headRotationInterpolation = HeadRotationInterpolationSetting.VANILLA
        movement.sneakBobbing = SneakBobbingSetting.VANILLA
        movement.deathLimbs = ChangedIn1_14Setting.VANILLA
        movement.bowArmMovement = ChangedIn1_8Setting.VANILLA
        movement.slimArmPosition = SlimArmPositionSetting.VANILLA
        movement.damageTilt = DamageTiltSetting.VANILLA
        movement.offsetHurtTiltTime = ChangedIn1_8Setting.VANILLA

        val screen = OverflowAnimationsConfig.instance().screen
        screen.thirdPersonCrosshair = ThirdPersonCrosshairSetting.VANILLA
        screen.oldCraftingSlotsPosition = ChangedIn1_9Setting.VANILLA
        screen.debugCrosshairStyle = DebugCrosshairSetting.VANILLA
        screen.tabListStyle = TabListSetting.VANILLA
        screen.healthBarFlashing = HeartFlashingSetting.VANILLA
        screen.centerScrollableListWidgets = ChangedIn1_8Setting.VANILLA
        screen.listWidgetSelectedBorderColor = ChangedIn1_16Setting.VANILLA
        screen.legacyWidgetHoverTextColor = ChangedIn1_15Setting.VANILLA
        screen.disableDebugHudBackground = ChangedIn1_8Setting.VANILLA
        screen.debugHudTextShadow = ChangedIn1_8Setting.VANILLA
        screen.disableCameraTransparentPassthrough = ChangedIn1_16Setting.VANILLA
        screen.tooltipStyleRendering = ChangedIn1_21_2Setting.VANILLA
        screen.slotHoverStyleRendering = ChangedIn1_21_2Setting.VANILLA
        screen.listBackgroundGradient = ChangedIn1_20_5Setting.VANILLA
        screen.inventoryEffects = InventoryEffectsSetting.VANILLA
        screen.panoramaRendering = ChangedIn1_13Setting.VANILLA
        screen.legacyLoadingScreen = ChangedIn1_14Setting.VANILLA
        screen.oldChatPosition = ChangedIn1_12Setting.VANILLA
        screen.oldCrosshairPosition = ChangedIn1_14Setting.VANILLA
        screen.disconnectServerToTitleScreen = ChangedIn1_8Setting.VANILLA
        screen.cameraVersion = CameraVersionSetting.VANILLA

        val items = OverflowAnimationsConfig.instance().items
        items.itemGlint = ItemGlintSetting.VANILLA
        items.armorGlint = ArmorGlintSetting.VANILLA
        items.potionGlint = PotionGlintSetting.VANILLA
        items.droppedItems2D = DroppedItemsSetting.VANILLA
        items.itemFramed2D = ChangedIn1_8Setting.VANILLA
        items.itemDrops2DColors = ChangedIn1_8Setting.VANILLA
        items.potionColors = PotionColorsSetting.VANILLA
        items.firstPersonItemPositions = FirstPersonItemPositionsSetting.VANILLA
        items.thirdPersonItemPositions = ThirdPersonItemPositionsSetting.VANILLA
        items.thinBlockPositions = ChangedIn1_8Setting.VANILLA
        items.skullPosition = ChangedIn1_9Setting.VANILLA
        items.fishingRodVersion = FishingRodVersionSetting.VANILLA
        items.punchingDuringUsageParticles = BlockHittingParticlesSetting.VANILLA
        items.fakeMissPenaltySwing = ChangedIn1_8Setting.VANILLA
        items.legacySwingAnimation = ChangedIn1_9Setting.VANILLA
        items.swapSwingAnimation = SwapSwingAnimationSetting.VANILLA
        items.xpOrbPosition = ChangedIn1_8Setting.VANILLA
        items.punchingDuringUsage = BlockHittingSetting.VANILLA
        items.equipAnimationVersion = EquipAnimationVersionSetting.VANILLA
        items.disableSwingOnUse = ChangedIn1_15Setting.VANILLA
        items.dropSwing = DropSwingSetting.VANILLA
        items.disableSwingOnEntityInteract = ChangedIn1_15Setting.VANILLA
        items.usingTextureInGUI = UsingTextureInGUISetting.VANILLA
        items.durabilityBarColors = ChangedIn1_11Setting.VANILLA
        items.legacyItemRarities = ChangedIn1_21_2Setting.VANILLA
        items.heldItemVisibilityInBoat = ChangedIn1_9Setting.VANILLA
        items.itemPickupPosition = ChangedIn1_8Setting.VANILLA
        items.eggSnowballParticles = ChangedIn1_8Setting.VANILLA

        val other = OverflowAnimationsConfig.instance().other
        other.blueVoidSky = ChangedIn1_14Setting.VANILLA
        other.cloudHeight = ChangedIn1_17Setting.VANILLA
        other.playerVoidBox = ChangedIn1_13Setting.VANILLA
        other.thirdPersonBlockAnimation = ThirdPersonBlockAnimationSetting.VANILLA
        other.lockBlockingArmRotation = ChangedIn1_20Setting.VANILLA
        other.projectileAgeCheck = ChangedIn1_15Setting.VANILLA
        other.blockMiningProgress = BlockMiningProgressSetting.VANILLA
        other.disableInventoryEntityScissor = ChangedIn1_20_2Setting.VANILLA
        other.blockOutlineRendering = ChangedIn1_15Setting.VANILLA
        other.disableModelWhilstSleeping = ChangedIn1_13Setting.VANILLA
        other.hitColorArmor = HitColorArmorSetting.VANILLA
        other.glintAffectsArmorTint = ChangedIn1_8Setting.VANILLA
        other.damageTintStyle = DamageTintSetting.VANILLA
        other.maxGlintProperties = ChangedIn1_19_4Setting.VANILLA
        other.restoreParticleBlending = ChangedIn1_21Setting.VANILLA
        other.heldItemArmLogic = ChangedIn1_9Setting.VANILLA
        other.flameDimensions = ChangedIn1_13Setting.VANILLA
        other.flameOffset = ChangedIn1_8Setting.VANILLA
        other.persistentBlockOutline = ChangedIn1_8Setting.VANILLA
        other.oldCloudRendering = ChangedIn1_21_6Setting.VANILLA
        other.fastGrass = ChangedIn1_8Setting.VANILLA
        other.voidFog = VoidFogSetting.VANILLA
        other.oldY0Height = ChangedIn1_17Setting.VANILLA
        other.oldWaterColorEffects = ChangedIn1_13Setting.VANILLA
        other.oldWaterOverlayOpacity = ChangedIn1_13Setting.VANILLA
        other.oldWaterColorFog = ChangedIn1_13Setting.VANILLA
        other.disableRandomBlockRotations = ChangedIn1_8Setting.VANILLA
        other.legacyDiffuseLighting = ChangedIn1_16Setting.VANILLA
        other.legacyLightmap = ChangedIn1_13Setting.VANILLA
        other.legacyFogDarkness = ChangedIn1_13_2Setting.VANILLA
        other.legacySplashPosition = ChangedIn1_13Setting.VANILLA

        val fixes = OverflowAnimationsConfig.instance().fixes
        fixes.fixSneakingFeetPosition = ChangedIn1_12Setting.VANILLA
        fixes.fixOffHandUsingPose = ChangedIn1_18Setting.VANILLA
        fixes.fixFireballClientsideVisual = ChangedIn1_14Setting.VANILLA
        fixes.fixTextStrikethroughStyle = ChangedIn1_13Setting.VANILLA
        fixes.viewBobbingTilt = ViewBobbingTiltSetting.VANILLA
        fixes.useEquipAnimation = UseEquipAnimationSetting.VANILLA
        fixes.oldSkyRenderingCheck = ChangedIn1_18Setting.VANILLA
        fixes.smoothParticles = ChangedIn1_14Setting.VANILLA
    });

    fun apply(reload: Boolean = true) {
        this.applier.run()
        OverflowAnimationsConfig.instance().save()
        if (reload) {
            OverflowAnimations.reload()
        }
    }
}
