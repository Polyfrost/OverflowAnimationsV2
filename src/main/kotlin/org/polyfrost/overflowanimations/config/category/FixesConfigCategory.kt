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
import org.polyfrost.overflowanimations.util.enums.UseEquipAnimationSetting
import org.polyfrost.overflowanimations.util.enums.ViewBobbingTiltSetting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_12Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_13Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_14Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_18Setting

class FixesConfigCategory : Category {
    @JvmField
    var fixSneakingFeetPosition = ChangedIn1_12Setting.VANILLA

    @JvmField
    var fixOffHandUsingPose = ChangedIn1_18Setting.VANILLA

    @JvmField
    var fixFireballClientsideVisual = ChangedIn1_14Setting.VANILLA

    @JvmField
    var fixTextStrikethroughStyle = ChangedIn1_13Setting.VANILLA

    @JvmField
    var viewBobbingTilt = if (LEGACY) ViewBobbingTiltSetting.V1_14 else ViewBobbingTiltSetting.VANILLA

    @JvmField
    var useEquipAnimation = if (LEGACY) UseEquipAnimationSetting.V1_8 else UseEquipAnimationSetting.VANILLA

    @JvmField
    var oldSkyRenderingCheck = ChangedIn1_18Setting.VANILLA

    @JvmField
    var smoothParticles = ChangedIn1_14Setting.VANILLA

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "fixes")

        bundle.enumEntry("fixSneakingFeetPosition", ChangedIn1_12Setting::class.java)
        bundle.enumEntry("fixOffHandUsingPose", ChangedIn1_18Setting::class.java)
        bundle.enumEntry("fixFireballClientsideVisual", ChangedIn1_14Setting::class.java)
        bundle.enumEntry("fixTextStrikethroughStyle", ChangedIn1_13Setting::class.java)
        bundle.enumEntry("viewBobbingTilt", ViewBobbingTiltSetting::class.java)
        bundle.enumEntry("useEquipAnimation", UseEquipAnimationSetting::class.java)
        bundle.enumEntry("oldSkyRenderingCheck", ChangedIn1_18Setting::class.java)
        bundle.enumEntry("smoothParticles", ChangedIn1_14Setting::class.java)

        return bundle
    }
}
