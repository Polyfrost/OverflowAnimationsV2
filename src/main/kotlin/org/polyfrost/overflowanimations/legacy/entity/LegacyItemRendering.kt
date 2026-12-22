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

package org.polyfrost.overflowanimations.legacy.entity

import com.mojang.blaze3d.platform.GlStateManager
import net.minecraft.client.Minecraft
import net.minecraft.client.render.model.block.BakedModel
import net.minecraft.client.render.model.block.BakedQuad
import net.minecraft.client.resource.model.ModelTransformations
import net.minecraft.core.Direction
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.legacy.tint.LegacyGlint
import java.util.Collections
import java.util.WeakHashMap
import kotlin.math.exp

object LegacyItemRendering {
    private val FLAT_MODELS = WeakHashMap<BakedModel, BakedModel>()
    private val FLAT_LIT_MODELS = WeakHashMap<BakedModel, BakedModel>()
    private val FLAT = Collections.newSetFromMap(WeakHashMap<BakedModel, Boolean>())

    @JvmField
    var transform: ModelTransformations.Type? = null

    @JvmField
    var flat = false

    @JvmStatic
    fun isFlat(model: BakedModel?): Boolean {
        if (!OverflowAnimations.isEnabled() || model == null || model.isGui3d) {
            return false
        }

        val items = OverflowAnimationsConfig.instance().items
        return (transform == ModelTransformations.Type.GROUND && items.droppedItems2D.isOld) || (transform == ModelTransformations.Type.FIXED && items.itemFramed2D)
    }

    @JvmStatic
    fun flatModel(model: BakedModel): BakedModel {
        val lit = OverflowAnimationsConfig.instance().items.itemDrops2DColors
        return (if (lit) FLAT_LIT_MODELS else FLAT_MODELS).computeIfAbsent(model) { key ->
            val flatModel = LegacyGlint.transform(key) { quad ->
                if (quad.face != Direction.SOUTH) {
                    null
                } else if (lit) {
                    BakedQuad(quad.vertices, quad.tintIndex, Direction.UP)
                } else {
                    quad
                }
            }
            FLAT.add(flatModel)
            flatModel
        }
    }

    @JvmStatic
    fun isFlatModel(model: BakedModel?): Boolean = FLAT.contains(model)

    @JvmStatic
    fun hideGlint(model: BakedModel?): Boolean {
        if (!isFlat(model)) {
            return false
        }

        val items = OverflowAnimationsConfig.instance().items
        return if (transform == ModelTransformations.Type.GROUND) !items.glintOnItemDrops2D else !items.glintOnItemFramed2D
    }

    @JvmStatic
    fun guiUseModel(item: ItemStack): String? {
        val player = Minecraft.getInstance().player
        if (!OverflowAnimations.isEnabled() || OverflowAnimationsConfig.instance().items.usingTextureInGUI.isLegacy || player == null) {
            return null
        }

        // the exact held stack instance matters, not a stack with equal contents
        if (item.item === Items.FISHING_ROD && player.fishingBobber != null && item === player.mainHandItem) {
            return "fishing_rod_cast"
        }
        if (item.item === Items.BOW && item === player.useItem) {
            val useTicks = item.useDuration - player.itemUseTimer
            if (useTicks >= 18) {
                return "bow_pulling_2"
            } else if (useTicks > 13) {
                return "bow_pulling_1"
            } else if (useTicks > 0) {
                return "bow_pulling_0"
            }
        }
        return null
    }

    @JvmStatic
    fun applyTransform(x: Float, y: Float, z: Float, rotationX: Float, rotationY: Float, rotationZ: Float, scale: Float) {
        if (x == 0.0F && y == 0.0F && z == 0.0F && rotationX == 0.0F && rotationY == 0.0F && rotationZ == 0.0F && scale == 0.0F) {
            return
        }

        GlStateManager.translatef(x, y, z)
        GlStateManager.rotatef(rotationX, 1.0F, 0.0F, 0.0F)
        GlStateManager.rotatef(rotationY, 0.0F, 1.0F, 0.0F)
        GlStateManager.rotatef(rotationZ, 0.0F, 0.0F, 1.0F)
        val factor = exp(scale)
        GlStateManager.scalef(factor, factor, factor)
    }
}
