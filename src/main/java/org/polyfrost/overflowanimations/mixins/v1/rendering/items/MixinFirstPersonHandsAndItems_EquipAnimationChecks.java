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
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
//? if <26.3 {
/*import net.minecraft.client.Minecraft;
*///?} else {
import net.minecraft.client.player.FirstPersonHandsAndItems;
//?}
import net.minecraft.client.player.LocalPlayer;
//? if <26.3 {
/*import net.minecraft.client.renderer.ItemInHandRenderer;
*///?} else {
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
//?}
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
//? if <26.3
//import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.EquipAnimationVersionSetting;

//~ if >=26.3 '(value = ItemInHandRenderer.class, priority = 500)' -> '(FirstPersonHandsAndItems.class)'
@Mixin(FirstPersonHandsAndItems.class)
public abstract class MixinFirstPersonHandsAndItems_EquipAnimationChecks {
    @Shadow
    private float mainHandHeight;

    @Shadow
    private ItemStack mainHandItem;

    //? if <26.3 {
    /*@Shadow
    @Final
    private Minecraft minecraft;
    *///?}

    @Unique
    private int overflowanimations$currentSlot = -1;

    @Unique
    private ItemStack overflowanimations$mainHandItem = ItemStack.EMPTY;

    //? if <26.3 {
    /*@ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;shouldInstantlyReplaceVisibleItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z", ordinal = 0))
    *///?} else {
    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/FirstPersonHandsAndItems;shouldInstantlyReplaceVisibleItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/player/LocalPlayer;)Z", ordinal = 0))
    //?}
    private boolean overflowanimations$disableEquipConstraint(final boolean original) {
        return (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().items.equipAnimationVersion.useStackForRendering()) && original;
    }

    @ModifyReturnValue(method = "shouldInstantlyReplaceVisibleItem", at = @At("RETURN"))
    private boolean overflowanimations$skipEquipAnimation(final boolean original) {
        return original || (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion == EquipAnimationVersionSetting.DISABLED);
    }

    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isHandsBusy()Z"))
    private boolean overflowanimations$heldItemVisibilityInBoat(final boolean original) {
        return (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().items.heldItemVisibilityInBoat.isOld()) && original;
    }

    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale(F)F"))
    private float overflowanimations$legacySwingAnimation(final float original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.legacySwingAnimation.isOld()) {
            return 1.0F;
        } else {
            return original;
        }
    }

    // Fixes MC-262560
    @ModifyArg(method = "tick", at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(FFF)F", ordinal = 2), index = 0)
    //? if <26.1 {
    /*private float overflowanimations$handleEquipLogic(final float value, @Local(ordinal = 0) float attackAnim) {
    *///?} elif <26.3 {
    /*private float overflowanimations$handleEquipLogic(final float value, @Local(name = "attackAnim") float attackAnim) {
    *///?} else {
    private float overflowanimations$handleEquipLogic(final float value, @Local(argsOnly = true, name = "player") final LocalPlayer player, @Local(name = "attackAnim") float attackAnim) {
    //?}
        //? if <26.3
        //final LocalPlayer player = this.minecraft.player;
        final EquipAnimationVersionSetting setting = OverflowAnimationsConfig.instance().items.equipAnimationVersion;
        if (OverflowAnimations.isEnabled() && setting != EquipAnimationVersionSetting.VANILLA && setting != EquipAnimationVersionSetting.DISABLED && player != null) {
            final float scale = (float) Math.pow(attackAnim, 3);
            final ItemStack stackCopy = player.getInventory().getSelectedItem().copy();
            float mainHandTargetHeight = this.overflowanimations$mainHandItem.isEmpty() && stackCopy.isEmpty() ? scale : 0;
            if (!stackCopy.isEmpty() && !this.overflowanimations$mainHandItem.isEmpty() &&
                    ItemStack.isSameItem(stackCopy, this.overflowanimations$mainHandItem) &&
                    (stackCopy.getDamageValue() == this.overflowanimations$mainHandItem.getDamageValue() || (this.overflowanimations$currentSlot == player.getInventory().getSelectedSlot() && player.isUsingItem() && player.getUsedItemHand() == InteractionHand.MAIN_HAND))) {
                this.overflowanimations$mainHandItem = stackCopy;
                this.mainHandItem = player.getInventory().getSelectedItem();
                if (setting != EquipAnimationVersionSetting.V1_7) {
                    this.overflowanimations$currentSlot = player.getInventory().getSelectedSlot();
                }
                mainHandTargetHeight = scale;
            }

            if (setting == EquipAnimationVersionSetting.V1_7 && this.overflowanimations$currentSlot != player.getInventory().getSelectedSlot()) {
                mainHandTargetHeight = 0;
            }

            return mainHandTargetHeight - this.mainHandHeight;
        } else {
            return value;
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    //? if <26.3 {
    /*private void overflowanimations$updateFakeItem(final CallbackInfo ci) {
        final LocalPlayer player = this.minecraft.player;
    *///?} else {
    private void overflowanimations$updateFakeItem(final LocalPlayer player, final CallbackInfo ci) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion != EquipAnimationVersionSetting.VANILLA && OverflowAnimationsConfig.instance().items.equipAnimationVersion != EquipAnimationVersionSetting.DISABLED && player != null && this.mainHandHeight < 0.1F) {
            this.overflowanimations$mainHandItem = this.mainHandItem.copy();
            this.overflowanimations$currentSlot = player.getInventory().getSelectedSlot();
        }
    }

    //? if <26.2 {
    /*@ModifyArg(method = "renderHandsWithItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V", ordinal = 0), index = 5)
    *///?} elif 26.2 {
    /*@ModifyArg(method = "submitHandsWithItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;submitArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V", ordinal = 0), index = 5)
    *///?}
    //? if <26.3 {
    /*private ItemStack overflowanimations$useCopyStackFieldForRender(final ItemStack original) {
        // TODO/NOTE: 26.2 makes the item persist in hand even when empty (temp check added)
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion.useStackForRendering() && !original.isEmpty() && !ItemStack.isSameItemSameComponents(original, this.overflowanimations$mainHandItem)) {
            return this.overflowanimations$mainHandItem;
        } else {
            return original;
        }
    }
    *///?} else {
    // TODO/NOTE: Should we just override mainHandItem in the vanilla state instead or?
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void overflowanimations$injectMainHandItem(final LocalPlayer player, final float partialTicks, final FirstPersonHandsAndItemsRenderState state, final CallbackInfo ci) {
        state.overflowanimations$setMainHandItem(this.overflowanimations$mainHandItem);
    }
    //?}
}
