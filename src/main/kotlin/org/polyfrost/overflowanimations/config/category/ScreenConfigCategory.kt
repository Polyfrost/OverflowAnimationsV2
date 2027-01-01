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
//? if >1.8.9
import org.polyfrost.overflowanimations.util.reinitializeInventorySlots
import org.polyfrost.overflowanimations.util.enums.InventoryEffectsSetting
import org.polyfrost.overflowanimations.util.enums.TabListSetting
import org.polyfrost.overflowanimations.util.enums.DebugCrosshairSetting
import org.polyfrost.overflowanimations.util.enums.CameraVersionSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonCrosshairSetting
import org.polyfrost.overflowanimations.util.enums.HeartFlashingSetting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_12Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_13Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_14Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_15Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_16Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_20_5Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_21_2Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_8Setting
import org.polyfrost.overflowanimations.util.enums.ChangedIn1_9Setting

class ScreenConfigCategory : Category {
    @JvmField
    var cameraVersion = if (LEGACY) CameraVersionSetting.V1_8 else CameraVersionSetting.VANILLA

    @JvmField
    var thirdPersonCrosshair = if (LEGACY) ThirdPersonCrosshairSetting.V1_9 else ThirdPersonCrosshairSetting.VANILLA

    @JvmField
    var healthBarFlashing = if (LEGACY) HeartFlashingSetting.V1_7 else HeartFlashingSetting.VANILLA

    @JvmField
    var centerScrollableListWidgets = ChangedIn1_8Setting.VANILLA

    @JvmField
    var listWidgetSelectedBorderColor = ChangedIn1_16Setting.VANILLA

    @JvmField
    var legacyWidgetHoverTextColor = ChangedIn1_15Setting.VANILLA

    @JvmField
    var disableDebugHudBackground = ChangedIn1_8Setting.VANILLA

    @JvmField
    var debugHudTextShadow = ChangedIn1_8Setting.VANILLA

    @JvmField
    var disableCameraTransparentPassthrough = ChangedIn1_16Setting.VANILLA

    @JvmField
    var tooltipStyleRendering = ChangedIn1_21_2Setting.VANILLA

    @JvmField
    var slotHoverStyleRendering = ChangedIn1_21_2Setting.VANILLA

    @JvmField
    var listBackgroundGradient = ChangedIn1_20_5Setting.VANILLA

    @JvmField
    var inventoryEffects = if (LEGACY) InventoryEffectsSetting.V1_8 else InventoryEffectsSetting.VANILLA

    @JvmField
    var panoramaRendering = ChangedIn1_13Setting.VANILLA

    @JvmField
    var legacyLoadingScreen = ChangedIn1_14Setting.VANILLA

    @JvmField
    var oldChatPosition = ChangedIn1_12Setting.VANILLA

    @JvmField
    var oldCrosshairPosition = ChangedIn1_14Setting.VANILLA

    @JvmField
    var disconnectServerToTitleScreen = ChangedIn1_8Setting.VANILLA

    @JvmField
    var oldCraftingSlotsPosition = ChangedIn1_9Setting.VANILLA

    @JvmField
    var debugCrosshairStyle = DebugCrosshairSetting.VANILLA

    @JvmField
    var tabListStyle = TabListSetting.VANILLA

    @JvmField
    var legacyDebugScreen = ChangedIn1_8Setting.VANILLA

    override fun bundle(): EntryBundle {
        val bundle = EntryBundle(this, "screen")

        bundle.tab("interaction")
            .enumEntry("cameraVersion", CameraVersionSetting::class.java)

        bundle.tab("hud")
            .enumEntry("healthBarFlashing", HeartFlashingSetting::class.java)
            .enumEntry("thirdPersonCrosshair", ThirdPersonCrosshairSetting::class.java)
            .enumEntry("inventoryEffects", InventoryEffectsSetting::class.java)
            .enumEntry("tabListStyle", TabListSetting::class.java)
            .enumEntry("debugCrosshairStyle", DebugCrosshairSetting::class.java)

        bundle.enumEntry("centerScrollableListWidgets", ChangedIn1_8Setting::class.java)
        bundle.enumEntry("listWidgetSelectedBorderColor", ChangedIn1_16Setting::class.java)
        bundle.enumEntry("legacyWidgetHoverTextColor", ChangedIn1_15Setting::class.java)
        bundle.enumEntry("disableDebugHudBackground", ChangedIn1_8Setting::class.java)
        bundle.enumEntry("debugHudTextShadow", ChangedIn1_8Setting::class.java)
        bundle.enumEntry("disableCameraTransparentPassthrough", ChangedIn1_16Setting::class.java)
        bundle.enumEntry("tooltipStyleRendering", ChangedIn1_21_2Setting::class.java)
        bundle.enumEntry("slotHoverStyleRendering", ChangedIn1_21_2Setting::class.java)
        bundle.enumEntry("listBackgroundGradient", ChangedIn1_20_5Setting::class.java)
        bundle.enumEntry("panoramaRendering", ChangedIn1_13Setting::class.java)
        bundle.enumEntry("legacyLoadingScreen", ChangedIn1_14Setting::class.java)
        bundle.enumEntry("oldChatPosition", ChangedIn1_12Setting::class.java)
        bundle.enumEntry("oldCrosshairPosition", ChangedIn1_14Setting::class.java)
        bundle.enumEntry("disconnectServerToTitleScreen", ChangedIn1_8Setting::class.java)
        //? if >1.8.9 {
        bundle.enumEntry("oldCraftingSlotsPosition", ChangedIn1_9Setting::class.java) { reinitializeInventorySlots() }
        //?} else
        //bundle.enumEntry("oldCraftingSlotsPosition", ChangedIn1_9Setting::class.java)

        bundle.group("legacy_hud")
            .enumEntry("legacyDebugScreen", ChangedIn1_8Setting::class.java)

        return bundle
    }
}
