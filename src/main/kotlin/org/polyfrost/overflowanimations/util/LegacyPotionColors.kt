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

package org.polyfrost.overflowanimations.util

import net.minecraft.world.effect.MobEffect
import net.minecraft.world.effect.MobEffects

object LegacyPotionColors {
    private val COLORS: Map<MobEffect, Int> = mapOf(
        MobEffects.SPEED to 0x7CAFC6,
        MobEffects.SLOWNESS to 0x5A6C81,
        MobEffects.STRENGTH to 0x932423,
        MobEffects.INSTANT_DAMAGE to 0x430A09,
        MobEffects.JUMP_BOOST to 0x22FF4C,
        MobEffects.RESISTANCE to 0x99453A,
        MobEffects.FIRE_RESISTANCE to 0xE49A3A,
        MobEffects.WATER_BREATHING to 0x2E5299,
        MobEffects.INVISIBILITY to 0x7F8392,
        MobEffects.NIGHT_VISION to 0x1F1FA1,
        MobEffects.POISON to 0x4E9331,
        MobEffects.WITHER to 0x352A27,
    ).mapKeys { it.key.value() }

    @JvmStatic
    fun get(effect: MobEffect, original: Int): Int = COLORS[effect] ?: original
}
