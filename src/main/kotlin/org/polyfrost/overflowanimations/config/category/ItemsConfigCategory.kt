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
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_11Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_14Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_15Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_21_2Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_8Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_9Setting

class ItemsConfigCategory : Category {
    // (Items) Enchantment Glint
    @JvmField
    var itemGlint = if (LEGACY) ItemGlintSetting.V1_15 else ItemGlintSetting.VANILLA

    @JvmField
    var armorGlint = if (LEGACY) ArmorGlintSetting.V1_8 else ArmorGlintSetting.VANILLA

    @JvmField
    var potionGlint = if (LEGACY) PotionGlintSetting.V1_7 else PotionGlintSetting.VANILLA

    // (Items) 2D Drops
    @JvmField
    var droppedItems2D = DroppedItemsSetting.VANILLA

    @JvmField
    var itemFramed2D = ChangedIn1_8Setting.VANILLA

    // (Items) Transformations
    @JvmField
    var firstPersonItemPositions = if (LEGACY) FirstPersonItemPositionsSetting.AUTO else FirstPersonItemPositionsSetting.VANILLA

    @JvmField
    var thirdPersonItemPositions = if (LEGACY) ThirdPersonItemPositionsSetting.AUTO else ThirdPersonItemPositionsSetting.VANILLA

    @JvmField
    var thinBlockPositions = ChangedIn1_8Setting.VANILLA

    @JvmField
    var skullPosition = ChangedIn1_9Setting.VANILLA

    @JvmField
    var fishingRodVersion = if (LEGACY) FishingRodVersionSetting.V1_7 else FishingRodVersionSetting.VANILLA

    // (Items) Other
    @JvmField
    var punchingDuringUsage = if (LEGACY) BlockHittingSetting.V1_7 else BlockHittingSetting.VANILLA

    @JvmField
    var punchingDuringUsageParticles = if (LEGACY) BlockHittingParticlesSetting.SHOWN else BlockHittingParticlesSetting.VANILLA

    @JvmField
    var disableSwingOnUse = ChangedIn1_15Setting.VANILLA

    @JvmField
    var dropSwing = if (LEGACY) DropSwingSetting.V1_15 else DropSwingSetting.VANILLA

    @JvmField
    var disableSwingOnEntityInteract = ChangedIn1_15Setting.VANILLA

    @JvmField
    var usingTextureInGUI = if (LEGACY) UsingTextureInGUISetting.V1_9 else UsingTextureInGUISetting.VANILLA

    @JvmField
    var equipAnimationVersion = if (LEGACY) EquipAnimationVersionSetting.V1_7 else EquipAnimationVersionSetting.VANILLA

    @JvmField
    var durabilityBarColors = ChangedIn1_11Setting.VANILLA

    @JvmField
    var legacyItemRarities = ChangedIn1_21_2Setting.VANILLA

    @JvmField
    var heldItemVisibilityInBoat = ChangedIn1_9Setting.VANILLA

    @JvmField
    var itemPickupPosition = if (LEGACY) ChangedIn1_8Setting.V1_7 else ChangedIn1_8Setting.VANILLA

    @JvmField
    var eggSnowballParticles = if (LEGACY) ChangedIn1_8Setting.V1_7 else ChangedIn1_8Setting.VANILLA

    // Item Swing
    @JvmField
    var fakeMissPenaltySwing = if (LEGACY) ChangedIn1_8Setting.V1_7 else ChangedIn1_8Setting.VANILLA

    @JvmField
    var legacySwingAnimation = ChangedIn1_9Setting.VANILLA

    @JvmField
    var swapSwingAnimation = if (LEGACY) SwapSwingAnimationSetting.V26_2 else SwapSwingAnimationSetting.VANILLA

    // (Items) Other Legacy
    @JvmField
    var itemDrops2DColors = ChangedIn1_8Setting.VANILLA

    @JvmField
    var legacyProjectiles = ChangedIn1_8Setting.VANILLA

    @JvmField
    var xpOrbPosition = ChangedIn1_8Setting.VANILLA

    @JvmField
    var fireballModel = ChangedIn1_14Setting.VANILLA

    @JvmField
    var blockHitWhileMining = if (LEGACY) ChangedIn1_8Setting.V1_7 else ChangedIn1_8Setting.VANILLA

    @JvmField
    var potionColors = PotionColorsSetting.VANILLA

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
            .enumEntry("blockHitWhileMining", ChangedIn1_8Setting::class.java)
            .enumEntry("fakeMissPenaltySwing", ChangedIn1_8Setting::class.java)
            .enumEntry("legacySwingAnimation", ChangedIn1_9Setting::class.java)
            .enumEntry("disableSwingOnUse", ChangedIn1_15Setting::class.java)
            .enumEntry("disableSwingOnEntityInteract", ChangedIn1_15Setting::class.java)
            .enumEntry("dropSwing", DropSwingSetting::class.java)
            .enumEntry("swapSwingAnimation", SwapSwingAnimationSetting::class.java)

        bundle.group("transformations")
            .enumEntry("thinBlockPositions", ChangedIn1_8Setting::class.java)
            .enumEntry("skullPosition", ChangedIn1_9Setting::class.java)
            .enumEntry("heldItemVisibilityInBoat", ChangedIn1_9Setting::class.java)

        bundle.group("drops2d")
            .enumEntry("itemDrops2DColors", ChangedIn1_8Setting::class.java)
            .enumEntry("itemFramed2D", ChangedIn1_8Setting::class.java)
            .enumEntry("itemPickupPosition", ChangedIn1_8Setting::class.java)

        bundle.group("legacy_drops")
            .enumEntry("legacyProjectiles", ChangedIn1_8Setting::class.java)
            .enumEntry("fireballModel", ChangedIn1_14Setting::class.java)
            .enumEntry("eggSnowballParticles", ChangedIn1_8Setting::class.java)
            .enumEntry("xpOrbPosition", ChangedIn1_8Setting::class.java)

        bundle.group("other")
            .enumEntry("durabilityBarColors", ChangedIn1_11Setting::class.java)
            .enumEntry("legacyItemRarities", ChangedIn1_21_2Setting::class.java)

        bundle.group("legacy_potions")
            .enumEntry("potionColors", PotionColorsSetting::class.java)

        return bundle
    }
}
