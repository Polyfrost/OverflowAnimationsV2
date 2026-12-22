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

package org.polyfrost.overflowanimations.mixins.v1.rendering.lighting;

//? if >=26.1 {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
//?}
//? if >=26.1 <26.3 {
/*import com.mojang.blaze3d.textures.GpuTextureView;
*///?} elif >=26.3 {
import com.mojang.renderpearl.api.textures.GpuTextureView;
//?}
//? if >=26.1 {
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapRenderer;
import org.polyfrost.overflowanimations.handler.rendering.lighting.lightmap.LegacyLightmapState;
//?}

//? if >=26.1 {
@Mixin(Lightmap.class)
public abstract class MixinLightmap_LegacyLightmap {
    @Shadow
    @Final
    private GpuTextureView textureView;
//?}

    //? if >=26.1 {
    @Unique
    private final LegacyLightmapRenderer overflowanimations$renderer = new LegacyLightmapRenderer();
    //?}

    //? if >=26.1 {
    @WrapMethod(method = "render")
    private void overflowanimations$legacyLightmap(final LightmapRenderState renderState, final Operation<Void> original) {
        final LegacyLightmapState state = renderState.overflowanimations$getState();
        // null until the first extraction with the option turned on
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.legacyLightmap && state != null) {
            this.overflowanimations$renderer.render(state, this.textureView);
        } else {
            original.call(renderState);
        }
    }
    //?}

    //? if >=26.1 {
    @Inject(method = "close", at = @At("TAIL"))
    private void overflowanimations$legacyLightmap$close(final CallbackInfo ci) {
        this.overflowanimations$renderer.close();
    }
}
    //?}
