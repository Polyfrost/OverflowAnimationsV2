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

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
//? if <26.3 {
/*import com.mojang.blaze3d.textures.GpuTexture;
*///?} else {
import com.mojang.renderpearl.api.textures.GpuTexture;
//?}
import com.mojang.blaze3d.vertex.PoseStack;
import com.moulberry.mixinconstraints.annotations.IfModAbsent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
//? if <26.3 {
/*import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
*///?} else {
import net.minecraft.client.renderer.SubmitNodeCollector;
//?}
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.resources.model.EquipmentClientInfo;
//? if <26.3 {
/*import net.minecraft.client.renderer.texture.TextureAtlasSprite;
*///?} else {
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.UvMapping;
//?}
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import java.util.List;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.lint.annotations.AllowInjector;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
//? if >=26.3 {
import org.polyfrost.overflowanimations.handler.compatibility.IrisUtil;
//?}
import org.polyfrost.overflowanimations.handler.rendering.pipeline.ArmorGlint;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.ArmorShaderOverride;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.OverflowAnimationsRenderTypes;

@IfModAbsent("ichor")
@Mixin(EquipmentLayerRenderer.class)
public abstract class MixinEquipmentLayerRenderer_DamageTintArmor {
    @Unique
    //? if <26.4 {
    /*private static final String RENDER_LAYERS_TARGET = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V";
    *///?} else {
    private static final String RENDER_LAYERS_TARGET = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)I";
    //?}

    @Unique
    private static final int overflowanimations$DAMAGE_UV = 196608;

    @Unique
    private boolean overflowanimations$hurtOverlay;

    //? if >=26.3 {
    @Unique
    private boolean overflowanimations$glintSwapped;
    //?}

    // only the first layer gets the overlay, even if a pack lists an equal one twice
    @SuppressWarnings("ReferenceEquality")
    @WrapOperation(method = RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private <S> RenderType overflowanimations$renderLayerArmorTint(final Identifier texture, final Operation<RenderType> original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> model, final S state, final ItemStack itemStack, @Local final EquipmentClientInfo.Layer layer, @Local final List<EquipmentClientInfo.Layer> layers) {
        if (this.overflowanimations$isArmorHurt(state)) {
            if (this.overflowanimations$isVanillaProportions(texture) && !ArmorShaderOverride.isOverridden()) {
                //? if <26.1 {
                /*return RenderTypes.entityCutoutNoCullZOffset(texture);
                *///?} else {
                return RenderTypes.entityCutoutZOffset(texture);
                //?}
            }
            if (layer == layers.getFirst()) {
                //? if >=26.3 {
                if (this.overflowanimations$canShareHurtDraw(itemStack)) {
                    return OverflowAnimationsRenderTypes.hurtArmor(texture);
                }
                //?}
                this.overflowanimations$hurtOverlay = true;
            }
        }
        return original.call(texture);
    }

    //? if <26.3 {
    /*@WrapOperation(method = RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V", ordinal = 0))
    private <S> void overflowanimations$submitHurtOverlay(final OrderedSubmitNodeCollector instance, final Model<? super S> model, final S state, final PoseStack poseStack, final RenderType renderType, final int lightCoords, final int overlayCoords, final int color, final @Nullable TextureAtlasSprite sprite, final int outlineColor, final ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay, final Operation<Void> original) {
        original.call(instance, model, state, poseStack, renderType, lightCoords, overlayCoords, color, sprite, outlineColor, crumblingOverlay);
        if (this.overflowanimations$hurtOverlay) {
            this.overflowanimations$hurtOverlay = false;
            instance.submitModel(model, state, poseStack, OverflowAnimationsRenderTypes.ARMOR_HURT_OVERLAY, lightCoords, overlayCoords, -1, null, 0, null);
        }
    }
    *///?}

    //? if <26.3 {
    /*@WrapOperation(method = RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet(Z)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    *///?}
    //? if <26.1 {
    /*private <S> RenderType overflowanimations$renderLayerArmorTrimTint(final boolean decal, final Operation<RenderType> original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> model, final S state, @Local(ordinal = 0) final TextureAtlasSprite sprite) {
    *///?} elif >=26.1 <26.3 {
    /*private <S> RenderType overflowanimations$renderLayerArmorTrimTint(final boolean decal, final Operation<RenderType> original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> model, final S state, @Local(name = "sprite") final TextureAtlasSprite sprite) {
    *///?} else {
    @WrapOperation(method = RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorTrim(Lnet/minecraft/resources/Identifier;Z)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private <S> RenderType overflowanimations$renderLayerArmorTrimTint(final Identifier texture, final boolean decal, final Operation<RenderType> original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> model, final S state) {
    //?}
        if (this.overflowanimations$isArmorHurt(state) && !decal
                //? if >=26.1
                && !ArmorShaderOverride.isOverridden()
        ) {
            //? if <26.1 {
            /*return RenderTypes.entityCutoutNoCullZOffset(sprite.atlasLocation());
            *///?} elif >=26.1 <26.3 {
            /*return RenderTypes.entityCutoutZOffset(sprite.atlasLocation());
            *///?} else {
            return RenderTypes.entityCutoutZOffset(texture);
            //?}
        } else {
            //? if <26.3 {
            /*return original.call(decal);
            *///?} else {
            return original.call(texture, decal);
            //?}
        }
    }

    //? if <26.3 {
    /*@WrapOperation(method = RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorEntityGlint()Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    *///?}
    //? if <26.3 {
    /*private <S> RenderType overflowanimations$useOverlayArmorGlint(final Operation<RenderType> original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> model, final S state) {
    *///?}
    //? if <26.3 {
    /*if (this.overflowanimations$isArmorHurt(state) && OverflowAnimationsConfig.instance().other.glintAffectsArmorTint && !Minecraft.getInstance().options.improvedTransparency().get()) {
    *///?}
    //? if <26.3 {
    /*return OverflowAnimationsRenderTypes.ARMOR_GLINT;
    *///?} else {
    @WrapOperation(method = RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCullGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private <S> RenderType overflowanimations$disableVanillaGlint(final Identifier texture, final Operation<RenderType> original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> model, final S state, final ItemStack itemStack) {
        if (this.overflowanimations$isArmorHurt(state)) {
            this.overflowanimations$glintSwapped = true;
            if (this.overflowanimations$isVanillaProportions(texture) && !ArmorShaderOverride.isOverridden()) {
                return RenderTypes.entityCutoutZOffset(texture);
            }
            if (this.overflowanimations$canShareHurtDraw(itemStack)) {
                return OverflowAnimationsRenderTypes.hurtArmor(texture);
            }
            this.overflowanimations$hurtOverlay = true;
            return RenderTypes.armorCutoutNoCull(texture);
    //?}
        } else {
            //? if <26.3 {
            /*return original.call();
            *///?} else {
            return original.call(texture);
        }
    }
            //?}

    //? if >=26.3 {
    @AllowInjector.OriginalCall(reason = "Mods that hide the layer by wrapping this call have to catch the extra pass too")
    @WrapOperation(method = RENDER_LAYERS_TARGET, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V", ordinal = 0))
    private <S> void overflowanimations$useOverlayArmorGlint(final OrderedSubmitNodeCollector instance, final Model<? super S> model, final S state, final PoseStack poseStack, final RenderType renderType, final int lightCoords, final int overlayCoords, final int color, final @Nullable UvMapping uvMapping, final int outlineColor, final Operation<Void> original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> layerModel, final S layerState, final ItemStack itemStack, final PoseStack layerPoseStack, final SubmitNodeCollector submitNodeCollector, @Local(name = "nextOrder") final int nextOrder) {
        original.call(instance, model, state, poseStack, renderType, lightCoords, overlayCoords, color, uvMapping, outlineColor);
        if (this.overflowanimations$hurtOverlay) {
            this.overflowanimations$hurtOverlay = false;
            submitNodeCollector.order(nextOrder).submitModel(model, state, poseStack, OverflowAnimationsRenderTypes.ARMOR_HURT_OVERLAY, lightCoords, overlayCoords, -1, null, 0);
        }
        final boolean glintSwapped = this.overflowanimations$glintSwapped;
        this.overflowanimations$glintSwapped = false;
        if (this.overflowanimations$isArmorHurt(state) && this.overflowanimations$usesTintedGlint(itemStack)) {
            original.call(instance, model, state, poseStack, OverflowAnimationsRenderTypes.ARMOR_GLINT, lightCoords, overlayCoords, color, uvMapping, outlineColor);
        } else if (glintSwapped) {
            submitNodeCollector.order(nextOrder).submitModel(model, state, poseStack, RenderTypes.trimmedArmorGlint(), lightCoords, OverlayTexture.NO_OVERLAY, -1, null, 0);
    //?}
        }
    }

    @ModifyExpressionValue(method = RENDER_LAYERS_TARGET, at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/texture/OverlayTexture;NO_OVERLAY:I", opcode = Opcodes.GETSTATIC))
    private <S> int overflowanimations$applyOverlayUV(final int original, final EquipmentClientInfo.LayerType layerType, final ResourceKey<EquipmentAsset> assetId, final Model<? super S> model, final S state) {
        return this.overflowanimations$isArmorHurt(state) ? overflowanimations$DAMAGE_UV : original;
    }

    //? if >=26.3 {
    @Unique
    private boolean overflowanimations$usesTintedGlint(final ItemStack itemStack) {
        return OverflowAnimationsConfig.instance().other.glintAffectsArmorTint && !Minecraft.getInstance().options.improvedTransparency().get() && itemStack.hasFoil() && ArmorGlint.layers().isEmpty();
    }

    // Polydium's instancing leaves no vertices to draw again unless a pack overrides the entity shader, and Iris changes the vertex format.
    // The tinted glint is translucent, so a tint in the solid pass would end up under it
    @Unique
    private boolean overflowanimations$canShareHurtDraw(final ItemStack itemStack) {
        return ArmorShaderOverride.isOverridden() && !IrisUtil.isShaderPackInUse() && !this.overflowanimations$usesTintedGlint(itemStack);
    }
    //?}

    @Unique
    private <S> boolean overflowanimations$isArmorHurt(final S state) {
        return OverflowAnimations.isEnabled() &&
                OverflowAnimationsConfig.instance().other.hitColorArmor.isOld() &&
                state instanceof LivingEntityRenderState livingEntityRenderState &&
                livingEntityRenderState.hasRedOverlay;
    }

    // Patches (https://github.com/Legacy-Visuals-Project/Animatium/issues/76)
    @Unique
    private boolean overflowanimations$isVanillaProportions(final Identifier location) {
        //~ if >=26.4 'getTexture(location).getTexture()' -> 'getTexture(location).textureView().texture()'
        final GpuTexture texture = Minecraft.getInstance().getTextureManager().getTexture(location).textureView().texture();
        return texture.getWidth(0) == texture.getHeight(0) * 2;
    }
}
