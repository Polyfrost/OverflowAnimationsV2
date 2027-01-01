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

package org.polyfrost.overflowanimations.mixins.v1.rendering.items.flat;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
//? if <26.1 {
/*import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemTransform;
*///?}
import net.minecraft.client.renderer.item.ItemStackRenderState;
//? if >=26.1 {
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.geometry.BakedQuad;
//?}
//? if >=26.3 {
import net.minecraft.client.resources.model.geometry.ItemQuads;
//?}
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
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
import org.polyfrost.overflowanimations.util.ItemUtilKt;
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting;
import org.joml.Quaternionf;
import org.joml.Vector3fc;

import java.util.ArrayList;
import java.util.List;

@Mixin(ItemStackRenderState.LayerRenderState.class)
public abstract class MixinItemStackRenderLayerState {
    //? if <26.1 {
    /*@Shadow
    ItemTransform transform;
    *///?} else {
    @Shadow
    private ItemTransform itemTransform;
    //?}

    //? if <26.1 {
    /*@Shadow(aliases = "field_55345")
    *///?} else {
    @Shadow(aliases = "this$0")
    //?}
    @Final
    ItemStackRenderState itemStackRenderState;

    @Shadow
    //? if <26.1 {
    /*boolean usesBlockLight;
    *///?} else {
    private boolean usesBlockLight;
    //?}

    //? if <26.1 {
    /*@ModifyArg(method = "submit", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILjava/util/List;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"), index = 6)
    *///?} elif >=26.1 <26.3 {
    /*@ModifyArg(method = "submit", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILjava/util/List;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"), index = 6)
    *///?}
    //? if <26.3 {
    /*private List<BakedQuad> overflowanimations$itemDrops2D(final List<BakedQuad> quads) {
    *///?} else {
    @ModifyArg(method = "submit", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILnet/minecraft/client/resources/model/geometry/ItemQuads;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"), index = 6)
    private ItemQuads overflowanimations$itemDrops2D(final ItemQuads quads) {
    //?}
        if (OverflowAnimations.isEnabled() && overflowanimations$isTransformationModeValid() && !this.usesBlockLight) {
            //? if <26.3 {
            /*return overflowanimations$flatten(quads);
            *///?} else {
            return new ItemQuads(overflowanimations$flatten(quads.all()), overflowanimations$flatten(quads.solid()), overflowanimations$flatten(quads.translucent()));
            //?}
        } else {
            return quads;
        }
    }

    @Unique
    private static List<BakedQuad> overflowanimations$flatten(final List<BakedQuad> quads) {
        final boolean legacyColors = OverflowAnimationsConfig.instance().items.itemDrops2DColors.isOld();
        final List<BakedQuad> front = new ArrayList<>(1);
        for (final BakedQuad quad : quads) {
            if (quad.direction() == Direction.SOUTH) {
                front.add(legacyColors ? overflowanimations$faceUp(quad) : quad);
            }
        }
        return front;
    }

    @Unique
    private static BakedQuad overflowanimations$faceUp(final BakedQuad quad) {
        //? if <26.1 {
        /*return new BakedQuad(quad.position0(), quad.position1(), quad.position2(), quad.position3(), quad.packedUV0(), quad.packedUV1(), quad.packedUV2(), quad.packedUV3(), quad.tintIndex(), Direction.UP, quad.sprite(), quad.shade(), quad.lightEmission());
        *///?} else {
        return new BakedQuad(quad.position0(), quad.position1(), quad.position2(), quad.position3(), quad.packedUV0(), quad.packedUV1(), quad.packedUV2(), quad.packedUV3(), Direction.UP, quad.materialInfo());
        //?}
    }

    //? if <26.1 {
    /*@ModifyArg(method = "submit", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILjava/util/List;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"), index = 8)
    *///?} elif >=26.1 <26.3 {
    /*@ModifyArg(method = "submit", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILjava/util/List;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"), index = 7)
    *///?} else {
    @ModifyArg(method = "submit", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILnet/minecraft/client/resources/model/geometry/ItemQuads;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"), index = 7)
    //?}
    private ItemStackRenderState.FoilType overflowanimations$disableGlintOn2DItems(final ItemStackRenderState.FoilType foilType) {
        if (OverflowAnimations.isEnabled() && this.overflowanimations$isTransformationModeValid()) {
            return ItemStackRenderState.FoilType.NONE;
        } else {
            return foilType;
        }
    }

    // TODO/MOVE
    //? if <26.1 {
    /*@Inject(method = "submit", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/block/model/ItemTransform;apply(ZLcom/mojang/blaze3d/vertex/PoseStack$Pose;)V"))
    private void overflowanimations$itemPositions(final PoseStack poseStack, final SubmitNodeCollector nodeCollector, final int packedLight, final int packedOverlay, final int outlineColor, final CallbackInfo ci) {
    *///?} else {
    @Inject(method = "applyTransform", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/model/cuboid/ItemTransform;apply(ZLcom/mojang/blaze3d/vertex/PoseStack$Pose;)V"))
    private void overflowanimations$itemPositions(final PoseStack.Pose localPose, final CallbackInfo ci) {
    //?}
        if (OverflowAnimations.isEnabled()) {
            final ItemStack stack = this.itemStackRenderState.overflowanimations$getItemStack();
            if (!stack.isEmpty()) {
                //? if <26.1 {
                /*final PoseStack.Pose localPose = poseStack.last();
                *///?}
                final ItemDisplayContext itemDisplayContext = this.itemStackRenderState.displayContext;
                final boolean isGui = itemDisplayContext == ItemDisplayContext.GUI;
                final boolean isFirstPerson = itemDisplayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND || itemDisplayContext == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
                final boolean isThirdPerson = itemDisplayContext == ItemDisplayContext.THIRD_PERSON_LEFT_HAND || itemDisplayContext == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
                //? if <26.1 {
                /*final ItemTransform transform = this.transform;
                *///?} else {
                final ItemTransform transform = this.itemTransform;
                //?}
                final Vector3fc translation = transform.translation(), rotation = transform.rotation(), scale = transform.scale();
                final float x = translation.x();
                final float y = translation.y();
                final float z = translation.z();
                if (OverflowAnimationsConfig.instance().items.fishingRodVersion != FishingRodVersionSetting.VANILLA && ItemUtilKt.isFishingRodItem(stack) && isFirstPerson) {
                    final FishingRodVersionSetting version = OverflowAnimationsConfig.instance().items.fishingRodVersion;
                    if (version.compareTo(FishingRodVersionSetting.V1_8) <= 0) {
                        localPose.translate(0.070625F, 0.1F, 0.020625F);
                    }

                    localPose.translate(x, y, z);
                    if (version == FishingRodVersionSetting.V1_7) {
                        overflowanimations$rotate(localPose, Axis.YP.rotationDegrees(180));
                    }

                    localPose.translate(-x, -y, -z);
                }

                if (OverflowAnimationsConfig.instance().items.thinBlockPositions.isOld() && ItemUtilKt.isThinBlockItem(stack)) {
                    if (isFirstPerson) {
                        localPose.translate(0.0F, -4.2F * 0.0625F, 0.0F);
                    } else if (isThirdPerson) {
                        localPose.translate(0.0F, 0.0F, -2.0F * 0.0625F);
                    }
                }

                // TODO/NEED TO FIX
                if (OverflowAnimationsConfig.instance().items.skullPosition.isOld() && ItemUtilKt.isSkullBlock(stack) && isGui) {
                    localPose.translate(x, y, z);
                    overflowanimations$rotate(localPose, Axis.XP.rotationDegrees(rotation.z()));
                    overflowanimations$rotate(localPose, Axis.YP.rotationDegrees(rotation.y()));
                    overflowanimations$rotate(localPose, Axis.ZP.rotationDegrees(rotation.x()));
                    localPose.scale(0.9F, 0.9F, 0.9F);
                    localPose.scale(scale.x(), scale.y(), scale.z());
                    overflowanimations$doInverseTransformations(localPose, translation, rotation, scale);
                }
            }
        }
    }

    @Unique
    private static void overflowanimations$rotate(final PoseStack.Pose localPose, final Quaternionf rotation) {
        localPose.rotate(rotation);
    }

    @Unique
    private static void overflowanimations$doInverseTransformations(final PoseStack.Pose localPose, final Vector3fc translation, final Vector3fc rotation, final Vector3fc scale) {
        localPose.scale(1 / scale.x(), 1 / scale.y(), 1 / scale.z());
        overflowanimations$rotate(localPose, Axis.ZP.rotationDegrees(-rotation.x()));
        overflowanimations$rotate(localPose, Axis.YP.rotationDegrees(-rotation.y()));
        overflowanimations$rotate(localPose, Axis.XP.rotationDegrees(-rotation.z()));
        localPose.translate(-translation.x(), -translation.y(), -translation.z());
    }

    @Unique
    private boolean overflowanimations$isTransformationModeValid() {
        final boolean itemDrops2D = OverflowAnimationsConfig.instance().items.droppedItems2D.isOld();
        final boolean itemFramed2D = OverflowAnimationsConfig.instance().items.itemFramed2D.isOld();
        return (itemDrops2D && this.itemStackRenderState.displayContext == ItemDisplayContext.GROUND) || (itemFramed2D && this.itemStackRenderState.displayContext == ItemDisplayContext.FIXED);
    }
}
