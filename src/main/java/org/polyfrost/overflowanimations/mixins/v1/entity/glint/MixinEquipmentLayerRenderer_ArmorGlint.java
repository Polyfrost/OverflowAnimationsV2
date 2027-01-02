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

package org.polyfrost.overflowanimations.mixins.v1.entity.glint;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
//? if >=26.3 {
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
//?}
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
//? if <26.3 {
/*import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
*///?}
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
//? if <26.3 {
/*import net.minecraft.client.renderer.texture.TextureAtlasSprite;
*///?} else {
import net.minecraft.client.renderer.texture.UvMapping;
//?}
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import org.polyfrost.lint.annotations.AllowInjector;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.ArmorGlint;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(EquipmentLayerRenderer.class)
public abstract class MixinEquipmentLayerRenderer_ArmorGlint {
    @Unique
    //? if <26.4 {
    /*private static final String overflowanimations$RENDER_LAYERS_TARGET = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V";
    *///?} else {
    private static final String overflowanimations$RENDER_LAYERS_TARGET = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)I";
    //?}

    //? if <26.3 {
    /*// Translucent models are only batched while the render type stays the same, so each glint layer needs an order of its own.
    // Vanilla numbers the armor layers and the trim up from 1, and the glint goes on top of them
    @Unique
    private static final int overflowanimations$GLINT_ORDER = 100;
    *///?}

    @Unique
    private List<RenderType> overflowanimations$glint = List.of();

    @ModifyExpressionValue(method = overflowanimations$RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hasFoil()Z"))
    private boolean overflowanimations$replaceGlint(final boolean original) {
        this.overflowanimations$glint = original ? ArmorGlint.layers() : List.of();
        return original && this.overflowanimations$glint.isEmpty();
    }

    //? if <26.3 {
    /*@AllowInjector.OriginalCall(reason = "Mods that hide the layer by wrapping this call have to catch the extra pass too")
    @WrapOperation(method = overflowanimations$RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V", ordinal = 0))
    private <S> void overflowanimations$submitGlint(final OrderedSubmitNodeCollector instance, final Model<? super S> model, final S state, final PoseStack poseStack, final RenderType renderType, final int lightCoords, final int overlayCoords, final int color, final TextureAtlasSprite sprite, final int outlineColor, final ModelFeatureRenderer.CrumblingOverlay crumblingOverlay, final Operation<Void> original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> layerModel, final S layerState, final ItemStack itemStack, final PoseStack layerPoseStack, final SubmitNodeCollector submitNodeCollector) {
        original.call(instance, model, state, poseStack, renderType, lightCoords, overlayCoords, color, sprite, outlineColor, crumblingOverlay);
        final int glintOverlay = ArmorGlint.tintsWithArmor() ? overlayCoords : OverlayTexture.NO_OVERLAY;
        int glintOrder = overflowanimations$GLINT_ORDER;
        for (final RenderType glint : this.overflowanimations$glint) {
            original.call(submitNodeCollector.order(glintOrder++), model, state, poseStack, glint, lightCoords, glintOverlay, color, null, outlineColor, null);
        }

        this.overflowanimations$glint = List.of();
    }
    *///?} else {
    @AllowInjector.OriginalCall(reason = "Mods that hide the layer by wrapping this call have to catch the extra pass too")
    @WrapOperation(method = overflowanimations$RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V", ordinal = 0))
    private <S> void overflowanimations$submitGlint(final OrderedSubmitNodeCollector instance, final Model<? super S> model, final S state, final PoseStack poseStack, final RenderType renderType, final int lightCoords, final int overlayCoords, final int color, final UvMapping uvMapping, final int outlineColor, final Operation<Void> original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> layerModel, final S layerState, final ItemStack itemStack, final PoseStack layerPoseStack, final SubmitNodeCollector submitNodeCollector, @Local(name = "nextOrder") final LocalIntRef nextOrder) {
        original.call(instance, model, state, poseStack, renderType, lightCoords, overlayCoords, color, uvMapping, outlineColor);
        if (!this.overflowanimations$glint.isEmpty()) {
            final int glintOrder = nextOrder.get();
            nextOrder.set(glintOrder + 1);
            final OrderedSubmitNodeCollector glintCollector = submitNodeCollector.order(glintOrder);
            final int glintOverlay = ArmorGlint.tintsWithArmor() ? overlayCoords : OverlayTexture.NO_OVERLAY;
            for (final RenderType glint : this.overflowanimations$glint) {
                original.call(glintCollector, model, state, poseStack, glint, lightCoords, glintOverlay, color, null, 0);
            }
        }

        this.overflowanimations$glint = List.of();
    }
    //?}
}
