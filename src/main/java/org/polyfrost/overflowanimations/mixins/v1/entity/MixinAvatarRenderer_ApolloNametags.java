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

package org.polyfrost.overflowanimations.mixins.v1.entity;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
//? if <26.1 {
/*import net.minecraft.client.renderer.state.CameraRenderState;
*///?} else {
import net.minecraft.client.renderer.state.level.CameraRenderState;
//?}
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.player.Player;
import org.polyfrost.overflowanimations.handler.networking.ApolloNametags;
import org.polyfrost.overflowanimations.util.duck.ApolloNametagRenderStateExt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class MixinAvatarRenderer_ApolloNametags {
    @Unique
    private static final float overflowanimations$LINE_HEIGHT = 9.0F * 1.15F * 0.025F;

    @Unique
    private static ApolloNametags.Nametag overflowanimations$apolloNametag(final Avatar entity) {
        return entity instanceof Player ? ApolloNametags.INSTANCE.get(entity.getUUID()) : null;
    }

    @ModifyReturnValue(method = "shouldShowName(Lnet/minecraft/world/entity/Avatar;D)Z", at = @At("RETURN"))
    private boolean overflowanimations$apolloNametagVisibility(final boolean shouldShow, @Local(argsOnly = true) final Avatar entity, @Local(argsOnly = true) final double distanceToCameraSq) {
        final ApolloNametags.Nametag nametag = overflowanimations$apolloNametag(entity);
        if (nametag == null) {
            return shouldShow;
        }

        if (nametag.getHidden()) {
            return false;
        }

        final Minecraft minecraft = Minecraft.getInstance();
        if (nametag.forcesShown(entity.isInvisibleTo(minecraft.player)) && !nametag.getComponents().isEmpty() && (!entity.isDiscrete() || distanceToCameraSq < 1024.0)) {
            //? if <26.2 {
            /*return Minecraft.renderNames() && entity != minecraft.getCameraEntity();
            *///?} else {
            return !minecraft.gui.hud.isHidden() && entity != minecraft.getCameraEntity();
            //?}
        }

        return shouldShow;
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("TAIL"))
    private void overflowanimations$extractApolloNametag(final Avatar entity, final AvatarRenderState state, final float partialTicks, final CallbackInfo ci) {
        final ApolloNametagRenderStateExt ext = (ApolloNametagRenderStateExt) state;
        ext.overflowanimations$setApolloUpperLines(null);
        final ApolloNametags.Nametag nametag = overflowanimations$apolloNametag(entity);
        if (nametag == null) {
            return;
        }

        final List<Component> lines = nametag.getComponents();
        if (nametag.getHidden()) {
            state.nameTag = null;
            state.scoreText = null;
            return;
        }

        if (lines.isEmpty()) {
            return;
        }

        if (state.nameTag != null) {
            state.nameTag = lines.get(lines.size() - 1);
            ext.overflowanimations$setApolloUpperLines(lines.subList(0, lines.size() - 1));
        }
    }

    //? if <26.1 {
    /*@Inject(method = "submitNameTag(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", at = @At("TAIL"))
    *///?} else {
    @Inject(method = "submitNameDisplay(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("TAIL"))
    //?}
    private void overflowanimations$submitApolloUpperLines(final AvatarRenderState state, final PoseStack poseStack, final SubmitNodeCollector collector, final CameraRenderState camera, final CallbackInfo ci) {
        final List<Component> upperLines = ((ApolloNametagRenderStateExt) state).overflowanimations$getApolloUpperLines();
        if (upperLines == null || upperLines.isEmpty() || state.nameTag == null) {
            return;
        }

        final int offset = state.showExtraEars ? -10 : 0;
        poseStack.pushPose();
        poseStack.translate(0.0F, state.scoreText != null ? overflowanimations$LINE_HEIGHT * 2.0F : overflowanimations$LINE_HEIGHT, 0.0F);
        for (int i = upperLines.size() - 1; i >= 0; i--) {
            //? if <26.2 {
            /*collector.submitNameTag(poseStack, state.nameTagAttachment, offset, upperLines.get(i), !state.isDiscrete, state.lightCoords, state.distanceToCameraSq, camera);
            *///?} else {
            collector.submitNameTag(poseStack, state.nameTagAttachment, offset, upperLines.get(i), !state.isDiscrete, state.lightCoords, camera);
            //?}
            poseStack.translate(0.0F, overflowanimations$LINE_HEIGHT, 0.0F);
        }
        poseStack.popPose();
    }
}
