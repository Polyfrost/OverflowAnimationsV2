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

import com.mojang.blaze3d.platform.GlStateManager
import net.minecraft.block.AbstractPressurePlateBlock
import net.minecraft.block.CarpetBlock
import net.minecraft.block.DaylightDetectorBlock
import net.minecraft.block.DispenserBlock
import net.minecraft.block.FurnaceBlock
import net.minecraft.block.PumpkinBlock
import net.minecraft.block.SnowLayerBlock
import net.minecraft.block.TrapdoorBlock
import net.minecraft.client.Minecraft
import net.minecraft.client.render.model.block.BakedModel
import net.minecraft.client.resource.model.ModelTransformation
import net.minecraft.client.resource.model.ModelTransformations
import net.minecraft.item.UseAction
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.block.Block
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory

object ThirdPersonItemTransforms {
    private const val BLOCK_TRANSLATION_Y = 1.5F / 16.0F

    @JvmStatic
    fun apply(entity: LivingEntity, stack: ItemStack) {
        val model = Minecraft.getInstance().itemRenderer.modelShaper.getModel(stack)
        if (model.isCustomRenderer) {
            return
        }

        val items = OverflowAnimationsConfig.instance().items
        val item = stack.item
        val isBlock = model.isGui3d && item is BlockItem
        val blocking = entity is Player && entity.itemUseTimer > 0 && stack.useAction == UseAction.BLOCK
        val swordBlocking = blocking && OverflowAnimationsConfig.instance().other.thirdPersonBlockAnimation.isOld
        val transformation = model.transformations.get(ModelTransformations.Type.THIRD_PERSON)
        val legacy = ItemTransformOverrides.usesLegacyThirdPerson(model) && (entity is Player || items.entityItemPositions) &&
            (!items.strictItemPositionsInThirdPerson || isBlock || item === Items.BOW || isHandheld(item)) &&
            transformation.scale.x != 0.0F && transformation.scale.y != 0.0F && transformation.scale.z != 0.0F

        if (blocking && items.customizesThirdPersonBlocking()) {
            applyBlockingOffset(items)
        }

        if (!legacy) {
            if (swordBlocking) {
                applySwordBlocking()
            }

            if (items.thinBlockPositions && isBlock && isThinBlock(Block.byItem(item)) && transformation.translation.y < BLOCK_TRANSLATION_Y) {
                GlStateManager.translatef(0.0F, 2.0F * (BLOCK_TRANSLATION_Y - transformation.translation.y), 0.0F)
            }

            return
        }

        if (isBlock) {
            GlStateManager.translatef(0.0F, 0.1875F, -0.3125F)
            GlStateManager.rotatef(20.0F, 1.0F, 0.0F, 0.0F)
            GlStateManager.rotatef(45.0F, 0.0F, 1.0F, 0.0F)
            GlStateManager.scalef(-0.375F, -0.375F, 0.375F)
        } else if (item === Items.BOW) {
            GlStateManager.translatef(0.0F, 0.125F, 0.3125F)
            GlStateManager.rotatef(-20.0F, 0.0F, 1.0F, 0.0F)
            GlStateManager.scalef(0.625F, -0.625F, 0.625F)
            GlStateManager.rotatef(-100.0F, 1.0F, 0.0F, 0.0F)
            GlStateManager.rotatef(45.0F, 0.0F, 1.0F, 0.0F)
        } else if (isHandheld(item)) {
            if (item.isFlippedWhenWielded) {
                GlStateManager.rotatef(180.0F, 0.0F, 0.0F, 1.0F)
                GlStateManager.translatef(0.0F, -0.125F, 0.0F)
            }

            if (swordBlocking) {
                applySwordBlocking()
            }

            GlStateManager.translatef(0.0F, 0.1875F, 0.0F)
            GlStateManager.scalef(0.625F, -0.625F, 0.625F)
            GlStateManager.rotatef(-100.0F, 1.0F, 0.0F, 0.0F)
            GlStateManager.rotatef(45.0F, 0.0F, 1.0F, 0.0F)
        } else {
            GlStateManager.translatef(0.25F, 0.1875F, -0.1875F)
            GlStateManager.scalef(0.375F, 0.375F, 0.375F)
            GlStateManager.rotatef(60.0F, 0.0F, 0.0F, 1.0F)
            GlStateManager.rotatef(-90.0F, 1.0F, 0.0F, 0.0F)
            GlStateManager.rotatef(20.0F, 0.0F, 0.0F, 1.0F)
        }

        if (isBlock) {
            GlStateManager.rotatef(90.0F, 0.0F, 1.0F, 0.0F)
            val block = Block.byItem(item)
            val frontOnSouth = block is FurnaceBlock || block is DispenserBlock || block is PumpkinBlock
            if (frontOnSouth) {
                GlStateManager.rotatef(180.0F, 0.0F, 1.0F, 0.0F)
            }

            GlStateManager.scalef(2.0F, 2.0F, 2.0F)
            undo(transformation)
            GlStateManager.scalef(0.5F, 0.5F, 0.5F)
        } else {
            GlStateManager.translatef(0.0F, -0.3F, 0.0F)
            GlStateManager.scalef(1.5F, 1.5F, 1.5F)
            GlStateManager.rotatef(50.0F, 0.0F, 1.0F, 0.0F)
            GlStateManager.rotatef(335.0F, 0.0F, 0.0F, 1.0F)
            GlStateManager.translatef(-0.9375F, -0.0625F, 0.0F)
            GlStateManager.translatef(0.5F, 0.5F, -0.03125F)
            GlStateManager.rotatef(180.0F, 0.0F, 1.0F, 0.0F)
            GlStateManager.scalef(2.0F, 2.0F, 2.0F)
            undo(transformation)
            GlStateManager.scalef(0.5F, 0.5F, 0.5F)
        }
    }

    private fun applySwordBlocking() {
        GlStateManager.translatef(0.05F, 0.0F, -0.1F)
        GlStateManager.rotatef(-50.0F, 0.0F, 1.0F, 0.0F)
        GlStateManager.rotatef(-10.0F, 1.0F, 0.0F, 0.0F)
        GlStateManager.rotatef(-60.0F, 0.0F, 0.0F, 1.0F)
    }

    private fun applyBlockingOffset(items: ItemsConfigCategory) {
        GlStateManager.translatef(-items.thirdPersonBlockingPositionX, -items.thirdPersonBlockingPositionY, items.thirdPersonBlockingPositionZ)
        GlStateManager.rotatef(-items.thirdPersonBlockingRotationX, 1.0F, 0.0F, 0.0F)
        GlStateManager.rotatef(-items.thirdPersonBlockingRotationY, 0.0F, 1.0F, 0.0F)
        GlStateManager.rotatef(items.thirdPersonBlockingRotationZ, 0.0F, 0.0F, 1.0F)
    }

    private fun undo(transformation: ModelTransformation) {
        if (transformation === ModelTransformation.NONE) {
            return
        }

        GlStateManager.scalef(1.0F / transformation.scale.x, 1.0F / transformation.scale.y, 1.0F / transformation.scale.z)
        GlStateManager.rotatef(-transformation.rotation.z, 0.0F, 0.0F, 1.0F)
        GlStateManager.rotatef(-transformation.rotation.x, 1.0F, 0.0F, 0.0F)
        GlStateManager.rotatef(-transformation.rotation.y, 0.0F, 1.0F, 0.0F)
        GlStateManager.translatef(-transformation.translation.x, -transformation.translation.y, -transformation.translation.z)
    }

    private fun isHandheld(item: Item): Boolean = item.isWielded && item !== Items.BLAZE_ROD

    private fun isThinBlock(block: Block): Boolean = block is CarpetBlock || block is TrapdoorBlock || block is AbstractPressurePlateBlock ||
        block is SnowLayerBlock || block is DaylightDetectorBlock
}
