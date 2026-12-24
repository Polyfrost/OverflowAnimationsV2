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

import org.polyfrost.overflowanimations.handler.compatibility.HAS_VFP
import org.polyfrost.overflowanimations.handler.config.bundle.EntryBundle
import org.polyfrost.overflowanimations.handler.config.category.Category
import org.polyfrost.overflowanimations.handler.config.category.Category.Companion.LEGACY
import org.polyfrost.overflowanimations.util.enums.UseEquipAnimationSetting
import org.polyfrost.overflowanimations.util.enums.ViewBobbingTiltSetting

class FixesConfigCategory : Category {
    @JvmField
    var fixSneakingFeetPosition = true

    @JvmField
    var fixMirrorArmSwing = true

    @JvmField
    var fixOffHandUsingPose = true

    @JvmField
    var fixCastLineCheck = true

    @JvmField
    var fixCastLineSwing = true

    @JvmField
    var fixFireballClientsideVisual = true

    @JvmField
    var fixTextStrikethroughStyle = true

    @JvmField
    var fixHighAttackSpeedIndicator = true

    @JvmField
    var viewBobbingTilt = if (LEGACY) ViewBobbingTiltSetting.V1_14 else ViewBobbingTiltSetting.VANILLA

    @JvmField
    var upMinPixelTransparencyLimit = true

    @JvmField
    var useEquipAnimation = UseEquipAnimationSetting.V1_8

    @JvmField
    var fixItemUsageVisualInGUI = true

    @JvmField
    var fixDoubleUsageVisual = true

    @JvmField
    var fixArmorSwapEmptyHand = true

    @JvmField
    var oldSkyRenderingCheck = true

    //? if >=26.1 {
    @JvmField
    var smoothParticles = true
    //?}

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "fixes")

        bundle.booleanEntry("fixSneakingFeetPosition")
        bundle.booleanEntry("fixMirrorArmSwing")
        bundle.booleanEntry("fixOffHandUsingPose")
        bundle.booleanEntry("fixCastLineCheck")
        bundle.booleanEntry("fixCastLineSwing")
        bundle.booleanEntry("fixFireballClientsideVisual")
        if (!HAS_VFP) {
            bundle.booleanEntry("fixTextStrikethroughStyle")
        }

        bundle.booleanEntry("fixHighAttackSpeedIndicator")
        bundle.enumEntry("viewBobbingTilt", ViewBobbingTiltSetting::class.java)
        bundle.booleanEntry("upMinPixelTransparencyLimit")
        bundle.enumEntry("useEquipAnimation", UseEquipAnimationSetting::class.java)
        bundle.booleanEntry("fixItemUsageVisualInGUI")
        bundle.booleanEntry("fixDoubleUsageVisual")
        bundle.booleanEntry("fixArmorSwapEmptyHand")
        bundle.booleanEntry("oldSkyRenderingCheck")
        //? if >=26.1 {
        bundle.booleanEntry("smoothParticles")
        //?}

        return bundle
    }
}
