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

import net.minecraft.client.Minecraft
import org.polyfrost.overflowanimations.handler.compatibility.HAS_LUNAR_CLIENT
import org.polyfrost.overflowanimations.handler.config.bundle.EntryBundle
import org.polyfrost.overflowanimations.handler.config.category.Category
import org.polyfrost.overflowanimations.handler.config.category.Category.Companion.LEGACY
//? if >1.8.9
import org.polyfrost.overflowanimations.handler.rendering.updateOverlayTint
//? if >=1.21.6
import org.polyfrost.overflowanimations.handler.rendering.lighting.LegacyDiffuseLighting
import org.polyfrost.overflowanimations.util.enums.DamageTintSetting
import org.polyfrost.overflowanimations.util.enums.VoidFogSetting
import org.polyfrost.overflowanimations.util.enums.HitColorArmorSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonBlockAnimationSetting
import org.polyfrost.overflowanimations.util.enums.BlockMiningProgressSetting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_13Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_13_2Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_14Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_15Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_16Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_17Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_19_4Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_20Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_20_2Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_21Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_21_6Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_8Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_9Setting

class OtherConfigCategory : Category {
    // Sky
    @JvmField
    var blueVoidSky = ChangedIn1_14Setting.VANILLA

    @JvmField
    var cloudHeight = ChangedIn1_17Setting.VANILLA

    @JvmField
    var playerVoidBox = ChangedIn1_13Setting.VANILLA

    @JvmField
    var oldCloudRendering = ChangedIn1_21_6Setting.VANILLA

    @JvmField
    var voidFog = if (LEGACY) VoidFogSetting.PARTICLES else VoidFogSetting.VANILLA

    // Damage Tint
    @JvmField
    var hitColorArmor = if (LEGACY) HitColorArmorSetting.RED else HitColorArmorSetting.VANILLA

    @JvmField
    var glintAffectsArmorTint = ChangedIn1_8Setting.VANILLA

    @JvmField
    var damageTintStyle = DamageTintSetting.VANILLA

    // Other
    @JvmField
    var restoreParticleBlending = ChangedIn1_21Setting.VANILLA

    @JvmField
    var lockBlockingArmRotation = ChangedIn1_20Setting.VANILLA

    @JvmField
    var blockMiningProgress = if (LEGACY) BlockMiningProgressSetting.V1_20 else BlockMiningProgressSetting.VANILLA

    @JvmField
    var projectileAgeCheck = ChangedIn1_15Setting.VANILLA

    @JvmField
    var blockOutlineRendering = ChangedIn1_15Setting.VANILLA

    @JvmField
    var disableModelWhilstSleeping = ChangedIn1_13Setting.VANILLA

    @JvmField
    var flameDimensions = ChangedIn1_13Setting.VANILLA

    @JvmField
    var heldItemArmLogic = ChangedIn1_9Setting.VANILLA

    @JvmField
    var thirdPersonBlockAnimation = if (LEGACY) ThirdPersonBlockAnimationSetting.V1_7 else ThirdPersonBlockAnimationSetting.VANILLA

    @JvmField
    var disableInventoryEntityScissor = ChangedIn1_20_2Setting.VANILLA

    @JvmField
    var maxGlintProperties = if (LEGACY) ChangedIn1_19_4Setting.V1_19_4 else ChangedIn1_19_4Setting.VANILLA

    @JvmField
    var flameOffset = if (LEGACY) ChangedIn1_8Setting.V1_7 else ChangedIn1_8Setting.VANILLA

    @JvmField
    var persistentBlockOutline = ChangedIn1_8Setting.VANILLA

    @JvmField
    var fastGrass = ChangedIn1_8Setting.VANILLA

    @JvmField
    var oldY0Height = ChangedIn1_17Setting.VANILLA

    @JvmField
    var oldWaterOverlayOpacity = ChangedIn1_13Setting.VANILLA

    @JvmField
    var oldWaterColorFog = ChangedIn1_13Setting.VANILLA

    @JvmField
    var oldWaterColorEffects = ChangedIn1_13Setting.VANILLA

    @JvmField
    var disableRandomBlockRotations = ChangedIn1_8Setting.VANILLA

    @JvmField
    var legacyDiffuseLighting = ChangedIn1_16Setting.VANILLA

    @JvmField
    var legacyLightmap = ChangedIn1_13Setting.VANILLA

    @JvmField
    var legacyFogDarkness = ChangedIn1_13_2Setting.VANILLA

    @JvmField
    var legacySplashPosition = ChangedIn1_13Setting.VANILLA

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "other")

        bundle.tab("position")
            .enumEntry("thirdPersonBlockAnimation", ThirdPersonBlockAnimationSetting::class.java)

        // Lunar Client handles armor tint itself
        if (!HAS_LUNAR_CLIENT) {
            val interaction = bundle.tab("interaction")
            //? if >1.8.9 {
            interaction.enumEntry("damageTintStyle", DamageTintSetting::class.java) { updateOverlayTint(it) }
            //?} else {
            /*interaction.enumEntry("damageTintStyle", DamageTintSetting::class.java)
            *///?}
            interaction.enumEntry("hitColorArmor", HitColorArmorSetting::class.java)
            bundle.group("damage_tint")
                .enumEntry("glintAffectsArmorTint", ChangedIn1_8Setting::class.java)
        }

        bundle.group("other")
            .enumEntry("lockBlockingArmRotation", ChangedIn1_20Setting::class.java)
            .enumEntry("blockMiningProgress", BlockMiningProgressSetting::class.java)
            .enumEntry("persistentBlockOutline", ChangedIn1_8Setting::class.java)
            .enumEntry("blockOutlineRendering", ChangedIn1_15Setting::class.java)
            .enumEntry("restoreParticleBlending", ChangedIn1_21Setting::class.java)
            .enumEntry("projectileAgeCheck", ChangedIn1_15Setting::class.java)
            .enumEntry("disableModelWhilstSleeping", ChangedIn1_13Setting::class.java)
            .enumEntry("flameDimensions", ChangedIn1_13Setting::class.java)
            .enumEntry("heldItemArmLogic", ChangedIn1_9Setting::class.java)
            .enumEntry("disableInventoryEntityScissor", ChangedIn1_20_2Setting::class.java)
            .enumEntry("maxGlintProperties", ChangedIn1_19_4Setting::class.java)
            .enumEntry("flameOffset", ChangedIn1_8Setting::class.java)
            //? if <26.2 {
            /*.enumEntry("fastGrass", ChangedIn1_8Setting::class.java) { Minecraft.getInstance().levelRenderer.allChanged() }
            *///?} else {
            .enumEntry("fastGrass", ChangedIn1_8Setting::class.java) { Minecraft.getInstance().levelExtractor.allChanged() }
            //?}
            .enumEntry("oldY0Height", ChangedIn1_17Setting::class.java)
            .enumEntry("oldWaterOverlayOpacity", ChangedIn1_13Setting::class.java)
            .enumEntry("oldWaterColorFog", ChangedIn1_13Setting::class.java)
            //? if <=1.8.9 {
            /*.enumEntry("oldWaterColorEffects", ChangedIn1_13Setting::class.java)
            *///?} elif <26.2 {
            /*.enumEntry("oldWaterColorEffects", ChangedIn1_13Setting::class.java) { Minecraft.getInstance().levelRenderer.allChanged() }
            *///?} else {
            .enumEntry("oldWaterColorEffects", ChangedIn1_13Setting::class.java) { Minecraft.getInstance().levelExtractor.allChanged() }
            //?}
            //? if <=1.8.9 {
            /*.enumEntry("disableRandomBlockRotations", ChangedIn1_8Setting::class.java) { Minecraft.getInstance().levelRenderer.allChanged() }
            *///?} else
            .enumEntry("disableRandomBlockRotations", ChangedIn1_8Setting::class.java)
            //? if <1.21.6 {
            /*.enumEntry("legacyDiffuseLighting", ChangedIn1_16Setting::class.java)
            *///?} else {
            .enumEntry("legacyDiffuseLighting", ChangedIn1_16Setting::class.java) { LegacyDiffuseLighting.refresh() }
            //?}
            .enumEntry("legacyLightmap", ChangedIn1_13Setting::class.java)
            .enumEntry("legacyFogDarkness", ChangedIn1_13_2Setting::class.java)
            .enumEntry("legacySplashPosition", ChangedIn1_13Setting::class.java)

        bundle.group("sky")
            .enumEntry("oldCloudRendering", ChangedIn1_21_6Setting::class.java)
            .enumEntry("cloudHeight", ChangedIn1_17Setting::class.java)
            .enumEntry("blueVoidSky", ChangedIn1_14Setting::class.java)
            .enumEntry("playerVoidBox", ChangedIn1_13Setting::class.java)
            .enumEntry("voidFog", VoidFogSetting::class.java)

        return bundle
    }
}
