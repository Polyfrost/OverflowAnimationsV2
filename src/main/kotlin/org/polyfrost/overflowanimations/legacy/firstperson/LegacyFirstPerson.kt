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

package org.polyfrost.overflowanimations.legacy.firstperson

import com.mojang.blaze3d.platform.GlStateManager
import net.minecraft.block.CarpetBlock
import net.minecraft.block.ChestBlock
import net.minecraft.block.DaylightDetectorBlock
import net.minecraft.block.DispenserBlock
import net.minecraft.block.EnderChestBlock
import net.minecraft.block.FurnaceBlock
import net.minecraft.block.PumpkinBlock
import net.minecraft.block.SnowLayerBlock
import net.minecraft.block.TrapdoorBlock
import net.minecraft.client.render.model.block.BakedModel
import net.minecraft.enchantment.EnchantmentHelper
import net.minecraft.entity.MobType
import net.minecraft.entity.living.effect.StatusEffect
import net.minecraft.item.SwordItem
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.block.Block
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory
import org.polyfrost.overflowanimations.handler.compatibility.HAS_OVERFLOW_PARTICLES
import org.polyfrost.overflowanimations.handler.compatibility.OverflowParticlesCompat
import org.polyfrost.overflowanimations.legacy.model.ItemTransformOverrides
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting
import kotlin.math.exp

object LegacyFirstPerson {
    private const val ITEM_RENDERER_FLAT_SCALE = 2.0F

    @JvmField
    var closingMenu = false

    @JvmStatic
    fun items(): ItemsConfigCategory = OverflowAnimationsConfig.instance().items

    @JvmStatic
    fun fakeSwing(entity: LivingEntity) {
        val duration = entity.armSwingDuration
        if (!entity.armSwinging || entity.armSwingingTicks >= duration / 2 || entity.armSwingingTicks < 0) {
            entity.armSwingingTicks = -1
            entity.armSwinging = true
        }
    }

    @JvmStatic
    fun fakeAttackParticles(player: Player, target: Entity) {
        if (player.isSpectator || !target.canBePunched()) {
            return
        }
        val living = target is LivingEntity
        if (player.fallDistance > 0.0F && !player.onGround && !player.isClimbing && !player.isInWater && !player.hasStatusEffect(StatusEffect.BLINDNESS) && player.vehicle == null && living) {
            player.addCritParticles(target)
        }
        if (EnchantmentHelper.modifyDamage(player.mainHandItem, if (living) target.mobType else MobType.UNDEFINED) > 0.0F) {
            player.addEnchantedCritParticles(target)
        }
        if (HAS_OVERFLOW_PARTICLES) {
            OverflowParticlesCompat.postAttack(player, target)
        }
    }

    @JvmStatic
    fun cannotMine(player: Player, block: Block?): Boolean {
        if (player.canModifyWorld()) {
            return false
        }
        val stack = player.mainHandItem
        return block == null || stack == null || !stack.hasMineBlockOverride(block)
    }

    @JvmStatic
    fun swingDuration(entity: LivingEntity, original: Int): Int {
        val items = items()
        if (!OverflowAnimations.isEnabled() || !items.customSwingSpeed) {
            return original
        }
        return if (entity.hasStatusEffect(StatusEffect.HASTE) && !items.ignoreHasteSpeed) {
            scaleSwingDuration(6 - (1 + entity.getEffectInstance(StatusEffect.HASTE).amplifier), items.hasteSwingSpeed)
        } else if (entity.hasStatusEffect(StatusEffect.MINING_FATIGUE) && !items.ignoreMiningFatigueSpeed) {
            scaleSwingDuration(6 + (1 + entity.getEffectInstance(StatusEffect.MINING_FATIGUE).amplifier) * 2, items.miningFatigueSwingSpeed)
        } else {
            scaleSwingDuration(6, items.itemSwingSpeed)
        }
    }

    private fun scaleSwingDuration(duration: Int, speed: Float): Int = maxOf((duration * exp(-speed.toDouble())).toInt(), 1)

    private fun isThinBlock(block: Block): Boolean = block is CarpetBlock || block is SnowLayerBlock || block is DaylightDetectorBlock || block is TrapdoorBlock

    @JvmStatic
    fun isBlockLike(model: BakedModel): Boolean = model.isGui3d || model.isCustomRenderer

    @JvmStatic
    fun applyFirstPersonTransform(stack: ItemStack, model: BakedModel): Boolean {
        if (!OverflowAnimations.isEnabled()) {
            return false
        }
        val items = items()
        val item = stack.item
        val block = if (item is BlockItem) item.block else null
        if (model.isCustomRenderer) {
            if (ItemTransformOverrides.usesLegacyFirstPerson(model) && !items.lunarItemPositions && (block is ChestBlock || block is EnderChestBlock)) {
                GlStateManager.rotatef(-90.0F, 0.0F, 1.0F, 0.0F)
            }
            return false
        }

        if (item.isFlippedWhenWielded) {
            when (items.fishingRodVersion) {
                FishingRodVersionSetting.V1_7 -> {
                    GlStateManager.rotatef(180.0F, 0.0F, 1.0F, 0.0F)
                    if (!items.lunarItemPositions && !model.isGui3d) {
                        applyLegacyItemTransform()
                        return true
                    }
                }
                FishingRodVersionSetting.V1_13, FishingRodVersionSetting.V1_17 -> moveRodTo1_9Pose(if (model.isGui3d) 1.0F else ITEM_RENDERER_FLAT_SCALE)
                else -> {}
            }
            return false
        }

        if (model.isGui3d) {
            if (block == null || items.lunarItemPositions) {
                return false
            }
            if (ItemTransformOverrides.usesLegacyFirstPerson(model)) {
                val frontOnSouth = block is FurnaceBlock || block is DispenserBlock || block is PumpkinBlock
                GlStateManager.rotatef(if (frontOnSouth) 270.0F else 90.0F, 0.0F, 1.0F, 0.0F)
            }
            if (items.thinBlockPositions && isThinBlock(block)) {
                if (block is TrapdoorBlock) {
                    GlStateManager.translatef(0.0F, 6.5F / 32.0F, 0.0F)
                }
                return true
            }
            return false
        }

        if (items.lunarItemPositions || !ItemTransformOverrides.usesLegacyFirstPerson(model) || (items.lunarBlockHitPosition && item is SwordItem)) {
            return false
        }
        applyLegacyItemTransform()
        return true
    }

    private fun moveRodTo1_9Pose(currentScale: Float) {
        GlStateManager.translatef(-0.08838834F / currentScale, -0.25F / currentScale, -0.16161166F / currentScale)
    }

    private fun applyLegacyItemTransform() {
        GlStateManager.scalef(0.5F, 0.5F, 0.5F)
        GlStateManager.translatef(0.0F, -0.3F, 0.0F)
        GlStateManager.scalef(1.5F, 1.5F, 1.5F)
        GlStateManager.rotatef(50.0F, 0.0F, 1.0F, 0.0F)
        GlStateManager.rotatef(335.0F, 0.0F, 0.0F, 1.0F)
        GlStateManager.translatef(-0.9375F, -0.0625F, 0.0F)
        GlStateManager.translatef(0.5F, 0.5F, 0.25F)
        GlStateManager.rotatef(180.0F, 0.0F, 1.0F, 0.0F)
        GlStateManager.translatef(0.0F, 0.0F, 0.28125F)
        GlStateManager.scalef(2.0F, 2.0F, 2.0F)
    }
}
