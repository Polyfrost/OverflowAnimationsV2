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

package org.polyfrost.overflowanimations.mixins.v1.rendering.sky;

//? if 26.3 {
/*import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
*///?}
//? if >=26.3
import com.mojang.renderpearl.api.commands.RenderPass;
import net.minecraft.client.Camera;
//? if >=26.4
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
//? if >=26.4
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SkyRenderer;
//? if >=1.21.9 <26.1 {
/*import net.minecraft.client.renderer.state.SkyRenderState;
*///?} else {
import net.minecraft.client.renderer.state.level.SkyRenderState;
//?}
//? if >=26.3 {
import net.minecraft.util.ARGB;
import net.minecraft.world.level.dimension.DimensionType;
//?}
//? if >=26.4
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if >=26.3 {
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
//?}
import org.polyfrost.overflowanimations.handler.rendering.LegacySkyRenderer;

@Mixin(SkyRenderer.class)
public abstract class MixinSkyRenderer_SkyAdditions {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void overflowanimations$initSkyRenderer(final CallbackInfo ci) {
        // Load it before anything (Static Variables don't load until used, which would cause a issue in the RenderPass)
        //? if <26.3 {
        /*LegacySkyRenderer.BOTTOM_GEOMETRY.getVertexBuffer();
        *///?} else {
        LegacySkyRenderer.initialize();
        //?}
    }

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void overflowanimations$extractHorizonHeight(final ClientLevel level, final float tickDelta, final Camera camera, final SkyRenderState state, final CallbackInfo ci) {
        state.overflowanimations$setHorizonHeight(LegacySkyRenderer.getHorizonEyeHeight(level, tickDelta));
    }

    //? if 26.3 {
    /*@Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SkyRenderer;renderDarkDisc(Lcom/mojang/renderpearl/api/commands/RenderPass;)V", shift = At.Shift.AFTER))
    private void overflowanimations$voidBox(final GpuBufferSlice skyFog, final SkyRenderState state, final CallbackInfo ci, @Local(name = "renderPass") final RenderPass pass) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.playerVoidBox.isOld()) {
    *///?} elif >=26.4 {
    // the sky occluder replaced the dark disc, which was only drawn below the horizon and above water
    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SkyRenderer;renderSkyOccluder(Lcom/mojang/renderpearl/api/commands/RenderPass;Lorg/joml/Vector4f;)V", shift = At.Shift.AFTER))
    private void overflowanimations$voidBox(final SkyRenderState state, final RenderPass pass, final Vector4f fogColor, final CallbackInfo ci) {
        final LocalPlayer player = Minecraft.getInstance().player;
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.playerVoidBox.isOld() && state.overflowanimations$getHorizonHeight() < 0.0 && player != null && !player.isUnderWater()) {
    //?}
            //? if >=26.3 {
            LegacySkyRenderer.renderVoidBox(pass, state.overflowanimations$getHorizonHeight());
        }
    }

            //?}
    //? if 26.3 {
    /*@Inject(method = "render", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/commands/RenderPass;close()V"))
    private static void overflowanimations$blueVoid(final GpuBufferSlice skyFog, final SkyRenderState state, final CallbackInfo ci, @Local(name = "renderPass") final RenderPass pass) {
    *///?} elif >=26.4 {
    // the sky is drawn into a pass owned by the caller from 26.4 onwards
    @Inject(method = "render", at = @At("TAIL"))
    private static void overflowanimations$blueVoid(final SkyRenderState state, final RenderPass pass, final Vector4f fogColor, final CallbackInfo ci) {
    //?}
        //? if >=26.3 {
        // TODO/NOTE: Ignore the intellij warning for 'state.skyColor' here as it is wrong, it can be null
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.blueVoidSky.isOld() && state.skybox == DimensionType.Skybox.OVERWORLD && state.skyColor != null) {
            LegacySkyRenderer.renderBlueVoid(pass, ARGB.colorFromVector3f(state.skyColor), state.overflowanimations$getHorizonHeight());
        }
    }

    @Inject(method = "close", at = @At("TAIL"))
    private void overflowanimations$closeSkyRenderUtility(final CallbackInfo ci) {
        LegacySkyRenderer.close();
    }
        //?}
}
