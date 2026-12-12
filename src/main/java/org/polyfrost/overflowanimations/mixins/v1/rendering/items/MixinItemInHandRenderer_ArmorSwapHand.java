/**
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

//? if <26.3 {
/*import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(ItemInHandRenderer.class)
public abstract class MixinItemInHandRenderer_ArmorSwapHand {
    @Shadow
    private ItemStack mainHandItem;

    @Shadow
    private ItemStack offHandItem;

    @Unique
    private ItemStack overflowanimations$mainHandSource = ItemStack.EMPTY;

    @Unique
    private ItemStack overflowanimations$mainHandSnapshot = ItemStack.EMPTY;

    @Unique
    private ItemStack overflowanimations$offHandSource = ItemStack.EMPTY;

    @Unique
    private ItemStack overflowanimations$offHandSnapshot = ItemStack.EMPTY;
*///?}

    //? if <26.2 {
    /*@Inject(method = {"tick", "renderHandsWithItems"}, at = @At("HEAD"))
    *///?} elif 26.2 {
    /*@Inject(method = {"tick", "submitHandsWithItems"}, at = @At("HEAD"))
    *///?}
    //? if <26.3 {
    /*private void overflowanimations$restoreEquippedStacks(final CallbackInfo ci) {
        if (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().fixes.fixArmorSwapEmptyHand) {
            return;
        }

        if (overflowanimations$wasEquipped(this.mainHandItem, this.overflowanimations$mainHandSource, this.overflowanimations$mainHandSnapshot)) {
            this.mainHandItem = this.overflowanimations$mainHandSnapshot;
        }

        if (overflowanimations$wasEquipped(this.offHandItem, this.overflowanimations$offHandSource, this.overflowanimations$offHandSnapshot)) {
            this.offHandItem = this.overflowanimations$offHandSnapshot;
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void overflowanimations$snapshotVisibleStacks(final CallbackInfo ci) {
        if (this.mainHandItem != this.overflowanimations$mainHandSource) {
            this.overflowanimations$mainHandSource = this.mainHandItem;
            this.overflowanimations$mainHandSnapshot = this.mainHandItem.copy();
        }

        if (this.offHandItem != this.overflowanimations$offHandSource) {
            this.overflowanimations$offHandSource = this.offHandItem;
            this.overflowanimations$offHandSnapshot = this.offHandItem.copy();
        }
    }

    @Unique
    private static boolean overflowanimations$wasEquipped(final ItemStack visible, final ItemStack source, final ItemStack snapshot) {
        return visible == source && visible.isEmpty() && snapshot.has(DataComponents.EQUIPPABLE);
    }
}
*///?}
