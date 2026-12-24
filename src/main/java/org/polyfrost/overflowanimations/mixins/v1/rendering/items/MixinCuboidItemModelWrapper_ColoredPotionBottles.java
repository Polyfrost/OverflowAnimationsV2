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

package org.polyfrost.overflowanimations.mixins.v1.rendering.items;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.util.List;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.color.item.Potion;
//? if >=26.1 {
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
//?} else {
/*import net.minecraft.client.renderer.item.BlockModelWrapper;
*///?}
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

//? if >=26.1 {
@Mixin(CuboidItemModelWrapper.class)
//?} else {
/*@Mixin(BlockModelWrapper.class)
*///?}
public abstract class MixinCuboidItemModelWrapper_ColoredPotionBottles {
    //? if >=26.1 {
    @ModifyExpressionValue(method = "update", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/item/CuboidItemModelWrapper;tints:Ljava/util/List;", opcode = Opcodes.GETFIELD))
    //?} else {
    /*@ModifyExpressionValue(method = "update", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/item/BlockModelWrapper;tints:Ljava/util/List;", opcode = Opcodes.GETFIELD))
    *///?}
    private List<ItemTintSource> overflowanimations$tintBottle(final List<ItemTintSource> original, final ItemStackRenderState renderState, final ItemStack stack) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.coloredPotionBottles && original.size() == 1 && original.getFirst() instanceof Potion && stack.getItem() instanceof PotionItem) {
            return List.of(original.getFirst(), original.getFirst());
        } else {
            return original;
        }
    }
}
