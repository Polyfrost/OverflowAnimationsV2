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

class ScreenConfigCategory : Category {
    @JvmField
    var cameraVersion = if (LEGACY) CameraVersionSetting.V1_8 else CameraVersionSetting.VANILLA

    @JvmField
    var thirdPersonCrosshair = if (LEGACY) ThirdPersonCrosshairSetting.V1_9 else ThirdPersonCrosshairSetting.VANILLA

    @JvmField
    var healthBarFlashing = if (LEGACY) HeartFlashingSetting.V1_7 else HeartFlashingSetting.V1_8

    @JvmField
    var centerScrollableListWidgets = false

    @JvmField
    var listWidgetSelectedBorderColor = LEGACY

    @JvmField
    var legacyWidgetHoverTextColor = LEGACY

    @JvmField
    var disableDebugHudBackground = false

    @JvmField
    var debugHudTextShadow = false

    @JvmField
    var disableCameraTransparentPassthrough = LEGACY

    @JvmField
    var tooltipStyleRendering = LEGACY

    @JvmField
    var slotHoverStyleRendering = LEGACY

    @JvmField
    var listBackgroundGradient = LEGACY

    @JvmField
    var inventoryEffects = if (LEGACY) InventoryEffectsSetting.V1_8 else InventoryEffectsSetting.VANILLA

    @JvmField
    var panoramaRendering = LEGACY

    @JvmField
    var legacyLoadingScreen = LEGACY

    @JvmField
    var legacyLoadingScreenProgressBar = false

    @JvmField
    var oldChatPosition = LEGACY

    @JvmField
    var oldCrosshairPosition = LEGACY

    @JvmField
    var disconnectServerToTitleScreen = false

    @JvmField
    var oldCraftingSlotsPosition = false

    @JvmField
    var debugCrosshairStyle = DebugCrosshairSetting.VANILLA

    @JvmField
    var tabListStyle = TabListSetting.V1_8

    @JvmField
    var legacyDebugScreen = false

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

        bundle.booleanEntry("centerScrollableListWidgets")
        bundle.booleanEntry("listWidgetSelectedBorderColor")
        bundle.booleanEntry("legacyWidgetHoverTextColor")
        bundle.booleanEntry("disableDebugHudBackground")
        bundle.booleanEntry("debugHudTextShadow")
        bundle.booleanEntry("disableCameraTransparentPassthrough")
        bundle.booleanEntry("tooltipStyleRendering")
        bundle.booleanEntry("slotHoverStyleRendering")
        bundle.booleanEntry("listBackgroundGradient")
        bundle.booleanEntry("panoramaRendering")
        bundle.booleanEntry("legacyLoadingScreen")
        bundle.booleanEntry("legacyLoadingScreenProgressBar")
        bundle.booleanEntry("oldChatPosition")
        bundle.booleanEntry("oldCrosshairPosition")
        bundle.booleanEntry("disconnectServerToTitleScreen")
        //? if >1.8.9 {
        bundle.booleanEntry("oldCraftingSlotsPosition") { reinitializeInventorySlots() }
        //?} else
        //bundle.booleanEntry("oldCraftingSlotsPosition")

        bundle.group("legacy_hud")
            .booleanEntry("legacyDebugScreen")

        return bundle
    }
}
