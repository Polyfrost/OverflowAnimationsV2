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

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
//? if <26.3 {
/*import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
*///?} else {
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
//?}
import net.minecraft.client.renderer.SubmitNodeCollector;
//? if <26.3
//import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
//? if >=26.3 {
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
//?}
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
//? if <26.3 {
/*import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
*///?}
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
//? if <26.3
//import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
//? if <26.3
//import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
//? if >=26.3
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.EntityUtilKt;
import org.polyfrost.overflowanimations.util.ItemUtilKt;
import org.polyfrost.overflowanimations.util.PoseStackUtilKt;
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting;

// TODO/NOTE: Why 500?
//~ if >=26.3 'ItemInHandRenderer.class' -> 'FirstPersonHandsAndItemsRenderer.class'
@Mixin(value = FirstPersonHandsAndItemsRenderer.class, priority = 500)
public abstract class MixinFirstPersonHandsAndItemsRenderer_FirstPersonItemPositions {
    //? if <26.3 {
    /*@Shadow
    @Final
    private ItemModelResolver itemModelResolver;

    @Unique
    private final ItemStackRenderState overflowanimations$blockLightState = new ItemStackRenderState();
    *///?}

    @Shadow
    protected abstract void applyItemArmAttackTransform(final PoseStack poseStack, final HumanoidArm arm, final float attackValue);

    //~ if >=26.2 'renderArmWithItem' -> 'submitArmWithItem'
    @WrapOperation(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V", ordinal = 1))
    //~ if >=26.3 'final AbstractClientPlayer player,' -> 'final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState handsState,'
    private void overflowanimations$postBowTransform(final PoseStack instance, final float xScale, final float yScale, final float zScale, final Operation<Void> original, final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState handsState, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack) {
        //? if <26.3 {
        /*final int direction = EntityUtilKt.getHandMultiplier(player, hand);
        *///?} else {
        final int direction = playerState.avatarRenderState != null ? EntityUtilKt.getHandMultiplier(playerState.avatarRenderState, hand) : 1;
        //?}
        final boolean legacy = OverflowAnimations.isEnabled() && ItemUtilKt.usesLegacyFirstPersonPositions(itemStack);
        if (legacy) {
            PoseStackUtilKt.rotateBy(instance, Axis.ZP.rotationDegrees(direction * -335));
            PoseStackUtilKt.rotateBy(instance, Axis.YP.rotationDegrees(direction * -50.0F));
        }

        original.call(instance, xScale, yScale, zScale);
        if (legacy) {
            PoseStackUtilKt.rotateBy(instance, Axis.YP.rotationDegrees(direction * 50.0F));
            PoseStackUtilKt.rotateBy(instance, Axis.ZP.rotationDegrees(direction * 335));
        }
    }

    @Definition(id = "item", local = @Local(type = ItemStack.class, argsOnly = true))
    @Definition(id = "getItem", method = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;")
    @Definition(id = "ShieldItem", type = ShieldItem.class)
    @Expression("item.getItem() instanceof ShieldItem")
    //~ if >=26.2 'renderArmWithItem' -> 'submitArmWithItem'
    @ModifyExpressionValue(method = "submitArmWithItem", at = @At("MIXINEXTRAS:EXPRESSION"))
    //~ if >=26.3 'final AbstractClientPlayer player,' -> 'final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState handsState,'
    private boolean overflowanimations$oldFirstPersonSwordBlock(final boolean original, final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState handsState, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack) {
        if (OverflowAnimations.isEnabled()
                && ItemUtilKt.usesLegacyFirstPersonPositions(itemStack)
                //? if >=26.3
                && playerState.avatarRenderState != null
                && !(itemStack.getItem() instanceof ShieldItem)) {
            // We do this to fix a rounding error in Mojangs code.
            //~ if >=26.3 '(player, hand)' -> '(playerState.avatarRenderState, hand)'
            ItemUtilKt.applyLegacySwordBlock(poseStack, EntityUtilKt.getHandMultiplier(playerState.avatarRenderState, hand));
            return true; // Cancels the vanilla blocking code
        } else {
            return original;
        }
    }

    //? if <26.3 {
    /*@Unique
    private boolean overflowanimations$isBlock3d(final AbstractClientPlayer player, final InteractionHand hand, final ItemStack itemStack, final int lightCoords) {
        // resolving the model is expensive, and only the block light of block items matters
        if (!(itemStack.getItem() instanceof BlockItem)) {
            return false;
        }

        final ItemDisplayContext displayContext = hand == InteractionHand.MAIN_HAND ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
        this.itemModelResolver.updateForTopItem(this.overflowanimations$blockLightState, itemStack, displayContext, player.level(), player, lightCoords); // TODO/NOTE: Might be wrong
        return ItemUtilKt.isBlock3d(itemStack, this.overflowanimations$blockLightState.usesBlockLight());
    }
    *///?}

    //? if <26.2 {
    /*@Inject(method = "renderArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
    *///?} elif 26.2 {
    /*@Inject(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
    *///?} else {
    @Inject(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"))
    //?}
    //~ if >=26.3 'final AbstractClientPlayer player,' -> 'final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState handsState,'
    private void overflowanimations$itemPositions(final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState handsState, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final CallbackInfo ci) {
        //? if <26.3 {
        /*if (!OverflowAnimations.isEnabled()) {
        *///?} else {
        if (!OverflowAnimations.isEnabled() || playerState.avatarRenderState == null) {
        //?}
            return;
        }

        //~ if >=26.3 '(player, hand)' -> '(playerState.avatarRenderState, hand)'
        final int direction = EntityUtilKt.getHandMultiplier(playerState.avatarRenderState, hand);
        if (OverflowAnimationsConfig.instance().items.fishingRodVersion == FishingRodVersionSetting.V1_7 && ItemUtilKt.isFishingRodItem(itemStack)) {
            PoseStackUtilKt.rotateBy(poseStack, Axis.YP.rotationDegrees(direction * 180.0F));
        }

        if (ItemUtilKt.usesLegacyFirstPersonPositions(itemStack)
                && !ItemUtilKt.isItemBlacklisted(itemStack)
                //? if <26.3 {
                /*&& !this.overflowanimations$isBlock3d(player, hand, itemStack, lightCoords)) {
                *///?} else {
                && !ItemUtilKt.isBlock3d(itemStack, (hand == InteractionHand.MAIN_HAND ? handsState.mainHandRenderState : handsState.offHandRenderState).usesBlockLight())) {
                //?}
            final float radians = 0.43633232F;
            poseStack.scale(0.6F, 0.6F, 0.6F);
            PoseStackUtilKt.rotateBy(poseStack, Axis.YP.rotationDegrees(direction * 275.0F));
            PoseStackUtilKt.rotateBy(poseStack, Axis.ZP.rotationDegrees(direction * 25.0F));
            poseStack.translate(direction * (-0.2F * Math.sin(radians) + 0.4375F), -0.2F * Math.cos(radians) + 0.4375F, 0.03125F);
            poseStack.scale(1 / 0.68F, 1 / 0.68F, 1 / 0.68F);
            PoseStackUtilKt.rotateBy(poseStack, Axis.ZP.rotationDegrees(direction * -25.0F));
            PoseStackUtilKt.rotateBy(poseStack, Axis.YP.rotationDegrees(direction * 90.0F));
            poseStack.translate(direction * -1.13 * 0.0625F, -3.2 * 0.0625F, -1.13 * 0.0625F);
        }

        if (OverflowAnimationsConfig.instance().items.skullPosition.isOld() && ItemUtilKt.isSkullBlock(itemStack)) {
            PoseStackUtilKt.rotateBy(poseStack, Axis.YP.rotationDegrees(45.0F));
            poseStack.scale(0.4F, 0.4F, 0.4F);
            // TODO: This is not quite right... (@Mixces)
            PoseStackUtilKt.rotateBy(poseStack, Axis.YP.rotationDegrees(-180.0F));
            poseStack.scale(1.125F, 1.125F, 1.125F);
        }
    }

    //~ if >=26.2 'renderArmWithItem' -> 'submitArmWithItem'
    @Inject(method = "submitArmWithItem", at = {
            //~ if >=26.3 'ItemInHandRenderer;' -> 'FirstPersonHandsAndItemsRenderer;'
            @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V", ordinal = 1, shift = At.Shift.AFTER),
            //~ if >=26.3 'ItemInHandRenderer;' -> 'FirstPersonHandsAndItemsRenderer;'
            @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V", ordinal = 2, shift = At.Shift.AFTER)
    })
    //? if <26.1 {
    /*private void overflowanimations$itemUsageSwinging(final AbstractClientPlayer player, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final CallbackInfo ci, @Local(ordinal = 0) final HumanoidArm arm) {
    *///?} elif <26.3 {
    /*private void overflowanimations$itemUsageSwinging(final AbstractClientPlayer player, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final CallbackInfo ci, @Local(name = "arm") final HumanoidArm arm) {
    *///?} else {
    private void overflowanimations$itemUsageSwinging(final PlayerRenderState playerState, final FirstPersonHandsAndItemsRenderState handsState, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final CallbackInfo ci, @Local(name = "arm") final HumanoidArm arm) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.punchingDuringUsage.isOld()) {
            this.applyItemArmAttackTransform(poseStack, arm, attack);
        }
    }

    //? if >=26.3 {
    @ModifyArg(method = "submitHandsWithItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/FirstPersonHandsAndItemsRenderer;submitArmWithItem(Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/level/FirstPersonHandsAndItemsRenderState;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V", ordinal = 0), index = 6)
    private ItemStack overflowanimations$useCopyStackFieldForRender(final ItemStack original, @Local(argsOnly = true, name = "state") final FirstPersonHandsAndItemsRenderState state) {
        // TODO/NOTE: 26.2 makes the item persist in hand even when empty (temp check added)
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion.useStackForRendering() && !original.isEmpty()) {
            return state.overflowanimations$getMainHandItem();
        } else {
            return original;
        }
    }
    //?}
}
