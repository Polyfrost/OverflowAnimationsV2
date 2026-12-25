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

package org.polyfrost.overflowanimations.legacy.tint

import com.mojang.blaze3d.platform.GlStateManager
import net.minecraft.client.Minecraft
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.LivingEntity
import org.lwjgl.opengl.GL11
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.config.category.OtherConfigCategory
import org.polyfrost.overflowanimations.legacy.compat.Argentum
import org.polyfrost.overflowanimations.legacy.compat.DamageTint
import org.polyfrost.overflowanimations.util.enums.DamageTintSetting
import java.nio.FloatBuffer

object LegacyDamageTint {
    @JvmStatic
    fun config(): OtherConfigCategory = OverflowAnimationsConfig.instance().other

    @JvmStatic
    fun isHurt(entity: Entity): Boolean = entity is LivingEntity && (entity.hurtTime > 0 || entity.deathTime > 0)

    @JvmStatic
    fun flatTint(): Boolean = OverflowAnimations.isEnabled() && config().damageTintStyle == DamageTintSetting.V1_7 && !Argentum.capturingEntity()

    @JvmStatic
    fun usesFlatPass(entity: Entity): Boolean = flatTint() && isHurt(entity)

    @JvmStatic
    fun putCombinerTint(buffer: FloatBuffer, brightness: Float) {
        val style = config().damageTintStyle
        if (!OverflowAnimations.isEnabled() || style == DamageTintSetting.VANILLA) {
            return
        }

        val color = style.getColor(if (style == DamageTintSetting.V1_7) 1.0F else brightness)
        buffer.clear()
        buffer.put((color shr 16 and 0xFF) / 255.0F).put((color shr 8 and 0xFF) / 255.0F).put((color and 0xFF) / 255.0F).put(1.0F - (color ushr 24) / 255.0F)
    }

    // parts without a rotation undo their translation with a second one, whose rounding error would make a later pass or layer
    // miss the depth of this one, so each pass has to restore the matrix
    @JvmStatic
    fun beginBasePass(entity: Entity): Boolean {
        val savesMatrix = usesFlatPass(entity)
        if (savesMatrix) {
            GlStateManager.pushMatrix()
        }
        return savesMatrix
    }

    @JvmStatic
    fun beginFlatPass(entity: Entity, tickDelta: Float): Boolean {
        if (!usesFlatPass(entity)) {
            return false
        }

        val brightness = entity.getBrightness(tickDelta)
        val color = if (DamageTint.active() && entity is LivingEntity) damageTintColor(entity, brightness) else DamageTintSetting.V1_7.getColor(brightness)
        GlStateManager.pushMatrix()
        Minecraft.getInstance().gameRenderer.disableLightMap()
        GlStateManager.disableTexture()
        GlStateManager.disableAlphaTest()
        GlStateManager.enableBlend()
        GlStateManager.blendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA)
        GlStateManager.depthFunc(GL11.GL_EQUAL)
        GlStateManager.color4f((color shr 16 and 0xFF) / 255.0F, (color shr 8 and 0xFF) / 255.0F, (color and 0xFF) / 255.0F, 1.0F - (color ushr 24) / 255.0F)
        return true
    }

    private fun damageTintColor(entity: LivingEntity, brightness: Float): Int {
        val argb = DamageTint.argb(entity)
        val r = ((argb shr 16 and 0xFF) * brightness).toInt()
        val g = ((argb shr 8 and 0xFF) * brightness).toInt()
        val b = ((argb and 0xFF) * brightness).toInt()
        return ((255 - (argb ushr 24)) shl 24) or (r shl 16) or (g shl 8) or b
    }

    @JvmStatic
    fun endFlatPass() {
        GlStateManager.popMatrix()
        GlStateManager.color4f(1.0F, 1.0F, 1.0F, 1.0F)
        GlStateManager.depthFunc(GL11.GL_LEQUAL)
        GlStateManager.disableBlend()
        GlStateManager.enableAlphaTest()
        GlStateManager.enableTexture()
        Minecraft.getInstance().gameRenderer.enableLightMap()
    }
}
