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
import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.EntityUtilKt;
import org.polyfrost.overflowanimations.util.ItemUtilKt;
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting;
//?}

//? if >=26.3 {
// TODO/NOTE: Why 500?
@Mixin(value = FirstPersonHandsAndItemsRenderer.class, priority = 500)
public abstract class MixinFirstPersonHandsAndItemsRenderer_FirstPersonItemPositions {
    @Shadow
    protected abstract void applyItemArmAttackTransform(final PoseStack poseStack, final HumanoidArm arm, final float attackValue);
    //?}

    //? if >=26.3 {
    @WrapOperation(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V", ordinal = 1))
    private void overflowanimations$postBowTransform(final PoseStack instance, final float xScale, final float yScale, final float zScale, final Operation<Void> original, final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState handsState, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack) {
        final int direction = playerState.avatarRenderState != null ? EntityUtilKt.getHandMultiplier(playerState.avatarRenderState, hand) : 1;
        final boolean legacy = OverflowAnimations.isEnabled() && ItemUtilKt.usesLegacyFirstPersonPositions(itemStack);
        if (legacy) {
            instance.rotate(Axis.ZP.rotationDegrees(direction * -335));
            instance.rotate(Axis.YP.rotationDegrees(direction * -50.0F));
        }
    //?}

        //? if >=26.3 {
        original.call(instance, xScale, yScale, zScale);
        if (legacy) {
            instance.rotate(Axis.YP.rotationDegrees(direction * 50.0F));
            instance.rotate(Axis.ZP.rotationDegrees(direction * 335));
        }
    }
        //?}

    //? if >=26.3 {
    @Definition(id = "item", local = @Local(type = ItemStack.class, argsOnly = true))
    @Definition(id = "getItem", method = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;")
    @Definition(id = "ShieldItem", type = ShieldItem.class)
    @Expression("item.getItem() instanceof ShieldItem")
    @ModifyExpressionValue(method = "submitArmWithItem", at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean overflowanimations$oldFirstPersonSwordBlock(final boolean original, final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState handsState, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack) {
        if (OverflowAnimations.isEnabled() && ItemUtilKt.usesLegacyFirstPersonPositions(itemStack) && !(itemStack.getItem() instanceof ShieldItem) && playerState.avatarRenderState != null) {
            final int direction = EntityUtilKt.getHandMultiplier(playerState.avatarRenderState, hand);
            // We do this to fix a rounding error in Mojangs code.
            ItemUtilKt.applyLegacyFirstPersonTransforms(poseStack, direction, () -> {
                poseStack.translate(direction * -0.5F, 0.2F, 0.0F);
                poseStack.rotate(Axis.YP.rotationDegrees(direction * 30.0F));
                poseStack.rotate(Axis.XP.rotationDegrees(-80.0F));
                poseStack.rotate(Axis.YP.rotationDegrees(direction * 60.0F));
            });
            return true; // Cancels the vanilla blocking code
        } else {
            return original;
        }
    }
    //?}

    //? if >=26.3 {
    @Inject(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"))
    private void overflowanimations$itemPositions(final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState state, final float tickDelta, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && playerState.avatarRenderState != null) {
            final int direction = EntityUtilKt.getHandMultiplier(playerState.avatarRenderState, hand);
            final ItemStackRenderState itemStackRenderState = hand == InteractionHand.MAIN_HAND ? state.mainHandRenderState : state.offHandRenderState;

            if (OverflowAnimationsConfig.instance().items.fishingRodVersion == FishingRodVersionSetting.V1_7 && ItemUtilKt.isFishingRodItem(itemStack)) {
                poseStack.rotate(Axis.YP.rotationDegrees(direction * 180.0F));
            }

            if (ItemUtilKt.usesLegacyFirstPersonPositions(itemStack) && !ItemUtilKt.isItemBlacklisted(itemStack) && !ItemUtilKt.isBlock3d(itemStack, itemStackRenderState.usesBlockLight())) {
                final float radians = 0.43633232F;
                poseStack.scale(0.6F, 0.6F, 0.6F);
                poseStack.rotate(Axis.YP.rotationDegrees(direction * 275.0F));
                poseStack.rotate(Axis.ZP.rotationDegrees(direction * 25.0F));
                poseStack.translate(direction * (-0.2F * Math.sin(radians) + 0.4375F), -0.2F * Math.cos(radians) + 0.4375F, 0.03125F);
                poseStack.scale(1 / 0.68F, 1 / 0.68F, 1 / 0.68F);
                poseStack.rotate(Axis.ZP.rotationDegrees(direction * -25.0F));
                poseStack.rotate(Axis.YP.rotationDegrees(direction * 90.0F));
                poseStack.translate(direction * -1.13 * 0.0625F, -3.2 * 0.0625F, -1.13 * 0.0625F);
            }

            if (OverflowAnimationsConfig.instance().items.skullPosition.isOld() && ItemUtilKt.isSkullBlock(itemStack)) {
                poseStack.rotate(Axis.YP.rotationDegrees(45.0F));
                poseStack.scale(0.4F, 0.4F, 0.4F);
                // TODO: This is not quite right... (@Mixces)
                poseStack.rotate(Axis.YP.rotationDegrees(-180.0F));
                poseStack.scale(1.125F, 1.125F, 1.125F);
            }
        }
    }
    //?}

    //? if >=26.3 {
    @Inject(method = "submitArmWithItem",
            at = {
                    @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V", ordinal = 1, shift = At.Shift.AFTER),
                    @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V", ordinal = 2, shift = At.Shift.AFTER)
            })
    private void overflowanimations$itemUsageSwinging(final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState state, final float tickDelta, final float xRot, final InteractionHand hand, final float swingProgress, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final CallbackInfo ci, @Local(name = "arm") final HumanoidArm arm) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.punchingDuringUsage.isOld()) {
            this.applyItemArmAttackTransform(poseStack, arm, swingProgress);
        }
    }
    //?}

    //? if >=26.3 {
    // Equip Animation Stuff
    @ModifyArg(method = "submitHandsWithItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;submitArmWithItem(Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/level/FirstPersonHandsAndItemsRenderState;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V", ordinal = 0), index = 6)
    private ItemStack overflowanimations$useCopyStackFieldForRender(final ItemStack original, @Local(argsOnly = true, name = "state") final FirstPersonHandsAndItemsRenderState state) {
        // TODO/NOTE: 26.2 makes the item persist in hand even when empty (temp check added)
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion.useStackForRendering() && !original.isEmpty()) {
            // Use our copied stack field for hand animations
            return state.overflowanimations$getMainHandItem();
        } else {
            return original;
        }
    }
}
    //?}
