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

//? if >=26.3 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.player.FirstPersonHandsAndItems;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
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
//?}

//? if >=26.3 {
@Mixin(FirstPersonHandsAndItems.class)
public abstract class MixinFirstPersonHandsAndItems_EquipAnimationChecks {
    @Shadow
    private float mainHandHeight;
//?}

    //? if >=26.3 {
    @Shadow
    private ItemStack mainHandItem;
    //?}

    //? if >=26.3 {
    @Unique
    private int overflowanimations$currentSlot = -1;
    //?}

    //? if >=26.3 {
    @Unique
    private ItemStack overflowanimations$mainHandItem = ItemStack.EMPTY;
    //?}

    //? if >=26.3 {
    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/FirstPersonHandsAndItems;shouldInstantlyReplaceVisibleItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/player/LocalPlayer;)Z", ordinal = 0))
    private boolean overflowanimations$disableEquipConstraint(final boolean original) {
        return (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().items.equipAnimationVersion.useStackForRendering()) && original;
    }
    //?}

    //? if >=26.3 {
    @ModifyReturnValue(method = "shouldInstantlyReplaceVisibleItem", at = @At("RETURN"))
    private boolean overflowanimations$skipEquipAnimation(final boolean original) {
        return original || (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion == EquipAnimationVersionSetting.DISABLED);
    }
    //?}

    //? if >=26.3 {
    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isHandsBusy()Z"))
    private boolean overflowanimations$heldItemVisibilityInBoat(final boolean original) {
        return (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().items.heldItemVisibilityInBoat.isOld()) && original;
    }
    //?}

    //? if >=26.3 {
    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale(F)F"))
    private float overflowanimations$legacySwingAnimation(final float original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.legacySwingAnimation.isOld()) {
            return 1.0F;
        } else {
            return original;
        }
    }
    //?}

    //? if >=26.3 {
    // Fixes MC-262560
    @ModifyArg(method = "tick", at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(FFF)F", ordinal = 2), index = 0)
    private float overflowanimations$handleEquipLogic(final float value, @Local(argsOnly = true, name = "player") final LocalPlayer player, @Local(name = "attackAnim") float attackAnim) {
        final EquipAnimationVersionSetting setting = OverflowAnimationsConfig.instance().items.equipAnimationVersion;
        if (OverflowAnimations.isEnabled() && setting != EquipAnimationVersionSetting.VANILLA && setting != EquipAnimationVersionSetting.DISABLED && player != null) {
            final float scale = (float) Math.pow(attackAnim, 3);
            final ItemStack stackCopy = player.getInventory().getSelectedItem().copy();
    //?}

            //? if >=26.3 {
            float mainHandTargetHeight = this.overflowanimations$mainHandItem.isEmpty() && stackCopy.isEmpty() ? scale : 0;
            //?}

            //? if >=26.3 {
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
            //?}

            //? if >=26.3 {
            if (setting == EquipAnimationVersionSetting.V1_7 && this.overflowanimations$currentSlot != player.getInventory().getSelectedSlot()) {
                mainHandTargetHeight = 0;
            }
            //?}

            //? if >=26.3 {
            return mainHandTargetHeight - this.mainHandHeight;
        } else {
            return value;
        }
    }
            //?}

    //? if >=26.3 {
    @Inject(method = "tick", at = @At("TAIL"))
    private void overflowanimations$updateFakeItem(final LocalPlayer player, final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion != EquipAnimationVersionSetting.VANILLA && OverflowAnimationsConfig.instance().items.equipAnimationVersion != EquipAnimationVersionSetting.DISABLED && player != null && this.mainHandHeight < 0.1F) {
            this.overflowanimations$mainHandItem = this.mainHandItem.copy();
            this.overflowanimations$currentSlot = player.getInventory().getSelectedSlot();
        }
    }
    //?}

    //? if >=26.3 {
    /**
     * Mixces: TODO/NOTE: Should we just override mainHandItem in the vanilla state instead or?
     * Me (lowercasebtw) tried porting what we had prior to the new code, might be possible to cleanup/make better
     */
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void overflowanimations$injectMainHandItem(final LocalPlayer player, final float partialTicks, final FirstPersonHandsAndItemsRenderState state, final CallbackInfo ci) {
        state.overflowanimations$setMainHandItem(this.overflowanimations$mainHandItem);
    }
}
    //?}
