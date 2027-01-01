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
import org.polyfrost.overflowanimations.util.enums.CapeMovementSetting
import org.polyfrost.overflowanimations.util.enums.SneakAnimationSetting
import org.polyfrost.overflowanimations.util.enums.SneakBobbingSetting
import org.polyfrost.overflowanimations.util.enums.BackwardsWalkingSetting
import org.polyfrost.overflowanimations.util.enums.DamageTiltSetting
import org.polyfrost.overflowanimations.util.enums.HeadRotationInterpolationSetting
import org.polyfrost.overflowanimations.util.enums.UnsneakSetting
import org.polyfrost.overflowanimations.util.enums.SlimArmPositionSetting
import org.polyfrost.overflowanimations.util.enums.SneakEyeHeightSetting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_14Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_20_2Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_21_2Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_8Setting

class MovementConfigCategory : Category {
    // (Movement) Cape
    @JvmField
    var capeMovement = CapeMovementSetting.VANILLA

    @JvmField
    var disableCapeSwingRotation = ChangedIn1_21_2Setting.VANILLA

    @JvmField
    var capeChestplateTranslation = if (LEGACY) ChangedIn1_8Setting.V1_7 else ChangedIn1_8Setting.VANILLA

    @JvmField
    var capeSneakPosition = ChangedIn1_8Setting.VANILLA

    // (Movement) Other
    @JvmField
    var sneakAnimation = if (LEGACY) SneakAnimationSetting.V1_7 else SneakAnimationSetting.VANILLA

    @JvmField
    var longerUnsneak = if (LEGACY) UnsneakSetting.LONG else UnsneakSetting.VANILLA

    @JvmField
    var sneakEyeHeight = SneakEyeHeightSetting.VANILLA

    @JvmField
    var backwardsWalking = BackwardsWalkingSetting.VANILLA

    @JvmField
    var uncapBlockingHeadRotation = ChangedIn1_20_2Setting.VANILLA

    @JvmField
    var headRotationInterpolation = if (LEGACY) HeadRotationInterpolationSetting.V1_13 else HeadRotationInterpolationSetting.VANILLA

    @JvmField
    var sneakBobbing = if (LEGACY) SneakBobbingSetting.V1_21_2 else SneakBobbingSetting.VANILLA

    @JvmField
    var deathLimbs = ChangedIn1_14Setting.VANILLA

    @JvmField
    var bowArmMovement = if (LEGACY) ChangedIn1_8Setting.V1_7 else ChangedIn1_8Setting.VANILLA

    @JvmField
    var damageTilt = if (LEGACY) DamageTiltSetting.V1_8 else DamageTiltSetting.VANILLA

    @JvmField
    var offsetHurtTiltTime = if (LEGACY) ChangedIn1_8Setting.V1_7 else ChangedIn1_8Setting.VANILLA

    @JvmField
    var slimArmPosition = if (LEGACY) SlimArmPositionSetting.V1_15 else SlimArmPositionSetting.VANILLA

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "movement")

        bundle.tab("interaction")
            .enumEntry("sneakAnimation", SneakAnimationSetting::class.java)
            .enumEntry("longerUnsneak", UnsneakSetting::class.java)
            .enumEntry("damageTilt", DamageTiltSetting::class.java)

        bundle.group("other")
            .enumEntry("sneakEyeHeight", SneakEyeHeightSetting::class.java)
            .enumEntry("sneakBobbing", SneakBobbingSetting::class.java)
            .enumEntry("backwardsWalking", BackwardsWalkingSetting::class.java)
            .enumEntry("headRotationInterpolation", HeadRotationInterpolationSetting::class.java)
            .enumEntry("uncapBlockingHeadRotation", ChangedIn1_20_2Setting::class.java)
            .enumEntry("bowArmMovement", ChangedIn1_8Setting::class.java)
            .enumEntry("slimArmPosition", SlimArmPositionSetting::class.java)
            .enumEntry("deathLimbs", ChangedIn1_14Setting::class.java)

        bundle.group("modern")
            .enumEntry("offsetHurtTiltTime", ChangedIn1_8Setting::class.java)

        bundle.group("cape")
            .enumEntry("capeMovement", CapeMovementSetting::class.java)
            .enumEntry("disableCapeSwingRotation", ChangedIn1_21_2Setting::class.java)
            .enumEntry("capeChestplateTranslation", ChangedIn1_8Setting::class.java)
            .enumEntry("capeSneakPosition", ChangedIn1_8Setting::class.java)

        return bundle
    }
}
