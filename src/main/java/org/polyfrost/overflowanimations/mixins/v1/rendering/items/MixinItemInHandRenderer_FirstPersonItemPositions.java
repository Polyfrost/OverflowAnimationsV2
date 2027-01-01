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

//? if <26.3 {
/*import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
*///?}
//? if <26.3 {
/*import net.minecraft.client.renderer.SubmitNodeCollector;
*///?}
//? if <26.3 {
/*import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.EntityUtilKt;
import org.polyfrost.overflowanimations.util.ItemUtilKt;
import org.polyfrost.overflowanimations.util.enums.EquipAnimationVersionSetting;
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting;
*///?}

//? if <26.3 {
/*// TODO/NOTE: Why 500?
@Mixin(value = ItemInHandRenderer.class, priority = 500)
public abstract class MixinItemInHandRenderer_FirstPersonItemPositions {
    @Shadow
    private float mainHandHeight;
*///?}

//? if <26.3 {
/*@Shadow
private ItemStack mainHandItem;
*///?}

//? if <26.3 {
/*@Shadow
@Final
private Minecraft minecraft;
*///?}

//? if <26.3 {
/*@Shadow
@Final
private ItemModelResolver itemModelResolver;
*///?}

//? if <26.3 {
/*@Shadow
protected abstract void applyItemArmAttackTransform(final PoseStack poseStack, final HumanoidArm arm, final float attackValue);
*///?}

//? if <26.3 {
/*@Unique
private int overflowanimations$currentSlot = -1;
*///?}

//? if <26.3 {
/*@Unique
private ItemStack overflowanimations$mainHandItem = ItemStack.EMPTY;
*///?}

//? if <26.2 {
/*@WrapOperation(method = "renderArmWithItem", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V", ordinal = 1))
*///?}
//? if <26.1 {
/*private void overflowanimations$postBowTransform(final PoseStack instance, final float xScale, final float yScale, final float zScale, final Operation<Void> original, final AbstractClientPlayer player, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack) {
*///?} elif 26.2 {
/*@WrapOperation(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V", ordinal = 1))
*///?}
//? if >=26.1 <26.3 {
/*private void overflowanimations$postBowTransform(final PoseStack instance, final float xScale, final float yScale, final float zScale, final Operation<Void> original, final AbstractClientPlayer player, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack) {
*///?}
//? if <26.3 {
/*final int direction = EntityUtilKt.getHandMultiplier(player, hand);
final boolean legacy = OverflowAnimations.isEnabled() && ItemUtilKt.usesLegacyFirstPersonPositions(itemStack);
if (legacy) {
    instance.mulPose(Axis.ZP.rotationDegrees(direction * -335));
    instance.mulPose(Axis.YP.rotationDegrees(direction * -50.0F));
}
*///?}

//? if <26.3 {
/*original.call(instance, xScale, yScale, zScale);
if (legacy) {
    instance.mulPose(Axis.YP.rotationDegrees(direction * 50.0F));
    instance.mulPose(Axis.ZP.rotationDegrees(direction * 335));
}
}
*///?}

//? if <26.3 {
/*@Definition(id = "item", local = @Local(type = ItemStack.class, argsOnly = true))
@Definition(id = "getItem", method = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;")
@Definition(id = "ShieldItem", type = ShieldItem.class)
@Expression("item.getItem() instanceof ShieldItem")
*///?}
//? if <26.2 {
/*@ModifyExpressionValue(method = "renderArmWithItem", at = @At("MIXINEXTRAS:EXPRESSION"))
*///?}
//? if <26.1 {
/*private boolean overflowanimations$oldFirstPersonSwordBlock(final boolean original, final AbstractClientPlayer player, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack) {
*///?} elif 26.2 {
/*@ModifyExpressionValue(method = "submitArmWithItem", at = @At("MIXINEXTRAS:EXPRESSION"))
*///?}
//? if >=26.1 <26.3 {
/*private boolean overflowanimations$oldFirstPersonSwordBlock(final boolean original, final AbstractClientPlayer player, final float frameInterp, final float xRot, final InteractionHand hand, final float attack, final ItemStack itemStack, final float inverseArmHeight, final PoseStack poseStack) {
*///?}
//? if <26.3 {
/*if (OverflowAnimations.isEnabled() && ItemUtilKt.usesLegacyFirstPersonPositions(itemStack) && !(itemStack.getItem() instanceof ShieldItem)) {
    final int direction = EntityUtilKt.getHandMultiplier(player, hand);
    // We do this to fix a rounding error in Mojangs code.
    ItemUtilKt.applyLegacyFirstPersonTransforms(poseStack, direction, () -> {
        poseStack.translate(direction * -0.5F, 0.2F, 0.0F);
        poseStack.mulPose(Axis.YP.rotationDegrees(direction * 30.0F));
        poseStack.mulPose(Axis.XP.rotationDegrees(-80.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(direction * 60.0F));
    });
    return true; // Cancels the vanilla blocking code
} else {
    return original;
}
}
*///?}

//? if <26.3 {
/*@Unique
private boolean overflowanimations$isBlock3d(final AbstractClientPlayer player, final InteractionHand hand, final ItemStack itemStack, final int lightCoords) {
    // resolving the model is expensive, and only the block light of block items matters
    if (!(itemStack.getItem() instanceof BlockItem)) {
        return false;
    }
    final ItemDisplayContext displayContext = hand == InteractionHand.MAIN_HAND ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
    final ItemStackRenderState itemStackRenderState = new ItemStackRenderState();
    itemModelResolver.updateForTopItem(
            itemStackRenderState,
            itemStack,
            displayContext,
            player.level(),
            player,
            lightCoords
    ); // TODO/NOTE: Might be wrong
    return ItemUtilKt.isBlock3d(itemStack, itemStackRenderState.usesBlockLight());
}
*///?}

//? if <26.2 {
/*@Inject(method = "renderArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
*///?} elif 26.2 {
/*@Inject(method = "submitArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"))
*///?}
//? if <26.3 {
/*private void overflowanimations$itemPositions(final AbstractClientPlayer player, final float tickDelta, final float pitch, final InteractionHand hand, final float swingProgress, final ItemStack itemStack, final float equippedProgress, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final CallbackInfo ci) {
*///?}
//? if <26.3 {
/*if (OverflowAnimations.isEnabled()) {
    final int direction = EntityUtilKt.getHandMultiplier(player, hand);
    if (OverflowAnimationsConfig.instance().items.fishingRodVersion == FishingRodVersionSetting.V1_7 && ItemUtilKt.isFishingRodItem(itemStack)) {
        poseStack.mulPose(Axis.YP.rotationDegrees(direction * 180.0F));
    }

    if (ItemUtilKt.usesLegacyFirstPersonPositions(itemStack) && !ItemUtilKt.isItemBlacklisted(itemStack) && !this.overflowanimations$isBlock3d(player, hand, itemStack, lightCoords)) {
        final float radians = 0.43633232F;
        poseStack.scale(0.6F, 0.6F, 0.6F);
        poseStack.mulPose(Axis.YP.rotationDegrees(direction * 275.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(direction * 25.0F));
        poseStack.translate(direction * (-0.2F * Math.sin(radians) + 0.4375F), -0.2F * Math.cos(radians) + 0.4375F, 0.03125F);
        poseStack.scale(1 / 0.68F, 1 / 0.68F, 1 / 0.68F);
        poseStack.mulPose(Axis.ZP.rotationDegrees(direction * -25.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(direction * 90.0F));
        poseStack.translate(direction * -1.13 * 0.0625F, -3.2 * 0.0625F, -1.13 * 0.0625F);
    }

    if (OverflowAnimationsConfig.instance().items.skullPosition.isOld() && ItemUtilKt.isSkullBlock(itemStack)) {
        poseStack.mulPose(Axis.YP.rotationDegrees(45.0F));
        poseStack.scale(0.4F, 0.4F, 0.4F);
        // TODO: This is not quite right... (@Mixces)
        poseStack.mulPose(Axis.YP.rotationDegrees(-180.0F));
        poseStack.scale(1.125F, 1.125F, 1.125F);
    }
}
}
*///?}

//? if <26.2 {
/*@Inject(method = "renderArmWithItem",
*///?} elif 26.2 {
/*@Inject(method = "submitArmWithItem",
*///?}
//? if <26.3 {
/*at = {
        @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V", ordinal = 1, shift = At.Shift.AFTER),
        @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V", ordinal = 2, shift = At.Shift.AFTER)
})
*///?}
//? if <26.1 {
/*private void overflowanimations$itemUsageSwinging(final AbstractClientPlayer player, final float tickDelta, final float pitch, final InteractionHand hand, final float swingProgress, final ItemStack itemStack, final float equippedProgress, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final CallbackInfo ci, @Local(ordinal = 0) final HumanoidArm arm) {
*///?} elif >=26.1 <26.3 {
/*private void overflowanimations$itemUsageSwinging(final AbstractClientPlayer player, final float tickDelta, final float pitch, final InteractionHand hand, final float swingProgress, final ItemStack itemStack, final float equippedProgress, final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final CallbackInfo ci, @Local(name = "arm") final HumanoidArm arm) {
*///?}
//? if <26.3 {
/*if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.punchingDuringUsage.isOld()) {
    this.applyItemArmAttackTransform(poseStack, arm, swingProgress);
}
}
*///?}

//? if <26.3 {
/*@ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isHandsBusy()Z"))
private boolean overflowanimations$heldItemVisibilityInBoat(final boolean original) {
    return (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().items.heldItemVisibilityInBoat.isOld()) && original;
}
*///?}

//? if >=1.21.11 <26.3 {
/*@ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale(F)F"))
private float overflowanimations$legacySwingAnimation(final float original) {
    if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.legacySwingAnimation.isOld()) {
        return 1.0F;
    } else {
        return original;
    }
}
*///?}

// Equip Animation Stuff
//? if <26.2 {
/*@ModifyArg(method = "renderHandsWithItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V", ordinal = 0), index = 5)
*///?} elif 26.2 {
/*@ModifyArg(method = "submitHandsWithItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;submitArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V", ordinal = 0), index = 5)
*///?}
//? if <26.3 {
/*private ItemStack overflowanimations$useCopyStackFieldForRender(final ItemStack original) {
    // TODO/NOTE: 26.2 makes the item persist in hand even when empty (temp check added)
    if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion.useStackForRendering() && !original.isEmpty() && !ItemStack.isSameItemSameComponents(original, this.overflowanimations$mainHandItem)) {
        // Use our copied stack field for hand animations
        return this.overflowanimations$mainHandItem;
    } else {
        return original;
    }
}
*///?}

//? if <26.3 {
/*@ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;shouldInstantlyReplaceVisibleItem(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z", ordinal = 0))
private boolean overflowanimations$disableEquipConstraint(final boolean original) {
    return (!OverflowAnimations.isEnabled() || !OverflowAnimationsConfig.instance().items.equipAnimationVersion.useStackForRendering()) && original;
}
*///?}

//? if <26.3 {
/*@ModifyReturnValue(method = "shouldInstantlyReplaceVisibleItem", at = @At("RETURN"))
private boolean overflowanimations$skipEquipAnimation(final boolean original) {
return original || (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion == EquipAnimationVersionSetting.DISABLED);
}
*///?}

//? if <26.3 {
/*// Fixes MC-262560
@ModifyArg(method = "tick", at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(FFF)F", ordinal = 2), index = 0)
*///?}
//? if <26.1 {
/*private float overflowanimations$handleEquipLogic(final float original, @Local(ordinal = 0) float attackAnim) {
*///?} elif >=26.1 <26.3 {
/*private float overflowanimations$handleEquipLogic(final float original, @Local(name = "attackAnim") float attackAnim) {
*///?}
//? if <26.3 {
/*final LocalPlayer player = this.minecraft.player;
final EquipAnimationVersionSetting setting = OverflowAnimationsConfig.instance().items.equipAnimationVersion;
if (OverflowAnimations.isEnabled() && setting != EquipAnimationVersionSetting.VANILLA && setting != EquipAnimationVersionSetting.DISABLED && player != null) {
    final float scale = (float) Math.pow(attackAnim, 3);
    final ItemStack stackCopy = player.getInventory().getSelectedItem().copy();
*///?}

//? if <26.3 {
/*float mainHandTargetHeight = this.overflowanimations$mainHandItem.isEmpty() && stackCopy.isEmpty() ? scale : 0;
*///?}

//? if <26.3 {
/*if (!stackCopy.isEmpty() && !this.overflowanimations$mainHandItem.isEmpty() &&
        ItemStack.isSameItem(stackCopy, this.overflowanimations$mainHandItem) &&
        (stackCopy.getDamageValue() == this.overflowanimations$mainHandItem.getDamageValue() || (this.overflowanimations$currentSlot == player.getInventory().getSelectedSlot() && player.isUsingItem() && player.getUsedItemHand() == InteractionHand.MAIN_HAND))) {
    this.overflowanimations$mainHandItem = stackCopy;
    this.mainHandItem = player.getInventory().getSelectedItem();
    if (setting != EquipAnimationVersionSetting.V1_7) {
        this.overflowanimations$currentSlot = player.getInventory().getSelectedSlot();
    }
    mainHandTargetHeight = scale;
}
*///?}

//? if <26.3 {
/*if (setting == EquipAnimationVersionSetting.V1_7 && this.overflowanimations$currentSlot != player.getInventory().getSelectedSlot()) {
    mainHandTargetHeight = 0;
}
*///?}

//? if <26.3 {
/*return mainHandTargetHeight - this.mainHandHeight;
} else {
return original;
}
}
*///?}

//? if <26.3 {
/*@Inject(method = "tick", at = @At("TAIL"))
private void overflowanimations$updateFakeItem(final CallbackInfo ci) {
    final LocalPlayer player = this.minecraft.player;
    if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.equipAnimationVersion != EquipAnimationVersionSetting.VANILLA && OverflowAnimationsConfig.instance().items.equipAnimationVersion != EquipAnimationVersionSetting.DISABLED && player != null && this.mainHandHeight < 0.1F) {
        this.overflowanimations$mainHandItem = this.mainHandItem.copy();
        this.overflowanimations$currentSlot = player.getInventory().getSelectedSlot();
    }
}
}
*///?}
