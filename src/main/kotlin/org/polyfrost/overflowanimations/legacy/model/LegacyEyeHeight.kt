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

package org.polyfrost.overflowanimations.legacy.model

import net.minecraft.client.Minecraft
import net.minecraft.util.Mth
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.player.Player
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.config.category.MovementConfigCategory
import org.polyfrost.overflowanimations.util.enums.SneakAnimationSetting
import java.lang.ref.WeakReference

// entities are compared by identity here, Entity.equals compares network IDs
object LegacyEyeHeight {
    private const val STANDING_EYE_HEIGHT = 1.62F
    private const val OLD_SNEAK_OFFSET = 0.08F

    private var lastEyeHeight = Float.NaN
    private var eyeHeight = 0.0F

    // weak because nothing ticks after leaving a world, which would keep the whole world loaded
    private var lastCamera = WeakReference<Entity>(null)
    private var lastSleeping = false

    private fun config(): MovementConfigCategory = OverflowAnimationsConfig.instance().movement

    private fun isSmooth(): Boolean {
        val setting = config().sneakAnimation
        return OverflowAnimations.isEnabled() && (setting == SneakAnimationSetting.V1_7 || setting == SneakAnimationSetting.V1_13 || setting == SneakAnimationSetting.V1_14)
    }

    private fun target(entity: Entity): Float {
        if (OverflowAnimations.isEnabled() && !config().sneakEyeHeight.isLegacy && entity is Player && entity.isSneaking && !entity.isSleeping && !entity.abilities.flying) {
            return 1.27F
        }

        return entity.eyeHeight
    }

    @JvmStatic
    fun tick(camera: Entity) {
        val target = target(camera)
        val sleeping = camera is Player && camera.isSleeping
        if (lastEyeHeight.isNaN() || camera !== lastCamera.get() || sleeping != lastSleeping) {
            eyeHeight = target
        }
        if (camera !== lastCamera.get()) {
            lastCamera = WeakReference(camera)
        }
        lastSleeping = sleeping

        lastEyeHeight = eyeHeight
        val sneakAnimation = config().sneakAnimation
        if (isSmooth() && config().longerUnsneak.isOld && target > eyeHeight) {
            eyeHeight += (target - eyeHeight) * 0.6F
        } else if (OverflowAnimations.isEnabled() && (sneakAnimation == SneakAnimationSetting.V1_13 || sneakAnimation == SneakAnimationSetting.V1_14)) {
            eyeHeight += (target - eyeHeight) * 0.5F
        } else {
            eyeHeight = target
        }
    }

    @JvmStatic
    fun get(camera: Entity, vanillaEyeHeight: Float, tickDelta: Float): Float {
        if (isSmooth()) {
            return lastEyeHeight + (eyeHeight - lastEyeHeight) * tickDelta
        }

        return if (!OverflowAnimations.isEnabled() || config().sneakEyeHeight.isLegacy) vanillaEyeHeight else target(camera)
    }

    @JvmStatic
    fun isOldSneakModel(): Boolean = OverflowAnimations.isEnabled() && config().sneakAnimation == SneakAnimationSetting.V1_7

    @JvmStatic
    fun isLocalSneakV113(entity: Entity): Boolean =
        OverflowAnimations.isEnabled() && config().sneakAnimation == SneakAnimationSetting.V1_13 && entity === Minecraft.getInstance().player && entity.isSneaking

    @JvmStatic
    fun modelOffset(entity: Entity, tickDelta: Float): Float {
        val minecraft = Minecraft.getInstance()
        if (!isOldSneakModel() || entity !== minecraft.player || minecraft.cameraEntity !== entity || minecraft.player.isSleeping) {
            return 0.0F
        }

        return Mth.clamp(STANDING_EYE_HEIGHT - get(entity, STANDING_EYE_HEIGHT, tickDelta), 0.0F, OLD_SNEAK_OFFSET)
    }
}
