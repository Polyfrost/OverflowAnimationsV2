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

package org.polyfrost.overflowanimations.handler.rendering

import net.minecraft.util.Mth
import net.minecraft.world.entity.Entity

object LegacyFogDarkness {
    private var prevDarkness: Float = 0.0F
    private var darkness: Float = 0.0F

    @JvmStatic
    fun tick(entity: Entity, renderDistance: Int) {
        // deprecated without a replacement, and it's the brightness curve the 1.8 fog darkness uses
        @Suppress("DEPRECATION")
        val brightness = entity.level().getLightLevelDependentMagicValue(entity.blockPosition())
        this.prevDarkness = this.darkness
        this.darkness = Mth.lerp(0.1F, this.darkness, Mth.lerp(renderDistance / 32.0F, brightness, 1.0F))
    }

    @JvmStatic
    fun getDarkness(tickDelta: Float) = Mth.lerp(tickDelta, this.prevDarkness, this.darkness)
}
