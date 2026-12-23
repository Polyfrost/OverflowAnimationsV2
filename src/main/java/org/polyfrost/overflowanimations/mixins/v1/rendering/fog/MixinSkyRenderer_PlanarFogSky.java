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

package org.polyfrost.overflowanimations.mixins.v1.rendering.fog;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
//? if <26.2 {
/*import com.mojang.blaze3d.buffers.GpuBuffer;
*///?} elif 26.2 {
/*import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
*///?}
//? if <26.3 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
*///?}
import com.mojang.blaze3d.systems.RenderSystem;
//? if <26.2 {
/*import com.mojang.blaze3d.vertex.VertexFormat;
*///?} elif >=26.3 {
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
//?}
import net.minecraft.client.renderer.SkyRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
//? if >=26.3 {
import org.polyfrost.overflowanimations.handler.rendering.LegacySkyRenderer;
//?}
//? if >=26.2 {
import org.polyfrost.overflowanimations.handler.rendering.pipeline.OverflowAnimationsPipelines;
//?}
//? if >=26.1 <26.3 {
/*import org.polyfrost.overflowanimations.handler.rendering.LegacySkyRenderer;
*///?}
//? if <26.2 {
/*import org.polyfrost.overflowanimations.handler.rendering.pipeline.OverflowAnimationsPipelines;
*///?}
//? if <26.1 {
/*import org.polyfrost.overflowanimations.handler.rendering.LegacySkyRenderer;
*///?}

@Mixin(SkyRenderer.class)
public abstract class MixinSkyRenderer_PlanarFogSky {
    // set at the end of SkyRenderer's constructor, before any of the injectors that read it can run
    @SuppressWarnings("NullAway.Init")
    @Unique
    private static RenderSystem.AutoStorageIndexBuffer overflowanimations$skyIndexBuffer;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void overflowanimations$initSkyRenderer(final CallbackInfo ci) {
        // Load them before anything (Static Variables don't load until used, which would cause a issue in the RenderPass)
        //? if <26.3 {
        /*LegacySkyRenderer.TOP_GEOMETRY.getVertexBuffer();
        LegacySkyRenderer.BOTTOM_GEOMETRY.getVertexBuffer();
        *///?}
        //? if <26.2 {
        /*overflowanimations$skyIndexBuffer = RenderSystem.getSequentialBuffer(VertexFormat.Mode.QUADS);
        *///?} elif >=26.3 {
        LegacySkyRenderer.initialize();
        //?}
        //? if >=26.2 {
        overflowanimations$skyIndexBuffer = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
        //?}
    }

    //? if <26.3 {
    /*@WrapOperation(method = "renderSkyDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"))
    private void overflowanimations$planarFogPipeline$skyDisc(final RenderPass instance, final RenderPipeline renderPipeline, final Operation<Void> original) {
        RenderPipeline pipeline = renderPipeline;
    *///?} else {
    @WrapOperation(method = "renderSkyDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/commands/RenderPass;setPipeline(Lcom/mojang/renderpearl/api/pipeline/CompiledRenderPipeline;)V"))
    private void overflowanimations$planarFogPipeline$skyDisc(final RenderPass instance, final CompiledRenderPipeline renderPipeline, final Operation<Void> original) {
        CompiledRenderPipeline pipeline = renderPipeline;
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.planarSkyFog && LegacySkyRenderer.TOP_GEOMETRY != null) {
            //? if <26.3 {
            /*pipeline = OverflowAnimationsPipelines.LEGACY_SKY_PLANAR_FOG;
            *///?} else {
            //~ if >=26.4 'LEGACY_SKY_PLANAR_FOG)' -> 'LEGACY_SKY_PLANAR_FOG, instance.activeSubpass())'
            pipeline = RenderSystem.getCompiledPipeline(OverflowAnimationsPipelines.LEGACY_SKY_PLANAR_FOG, instance.activeSubpass());
            //?}
        }

        original.call(instance, pipeline);
    }

    //? if <26.2 {
    /*@WrapOperation(method = "renderSkyDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;setVertexBuffer(ILcom/mojang/blaze3d/buffers/GpuBuffer;)V", ordinal = 0))
    private void overflowanimations$planarFogPipeline$skyDisc$vertexBuffer(final RenderPass instance, final int slot, final GpuBuffer vertexBuffer, final Operation<Void> original) {
    *///?} elif 26.2 {
    /*@WrapOperation(method = "renderSkyDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;setVertexBuffer(ILcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", ordinal = 0))
    *///?} else {
    @WrapOperation(method = "renderSkyDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/commands/RenderPass;setVertexBuffer(ILcom/mojang/renderpearl/api/buffers/GpuBufferSlice;)V", ordinal = 0))
    //?}
    //? if >=26.2 {
    private void overflowanimations$planarFogPipeline$skyDisc$vertexBuffer(final RenderPass instance, final int slot, final GpuBufferSlice vertexBuffer, final Operation<Void> original) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.planarSkyFog && LegacySkyRenderer.TOP_GEOMETRY != null) {
            LegacySkyRenderer.TOP_GEOMETRY.bind(instance, overflowanimations$skyIndexBuffer);
        } else {
            original.call(instance, slot, vertexBuffer);
        }
    }

    // 26.4 replaced the dark disc with a fullscreen sky occluder
    //? if <26.4 {
    /*//? if <26.3 {
    /^@WrapOperation(method = "renderDarkDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"))
    private void overflowanimations$planarFogPipeline$darkSkyDisc(final RenderPass instance, final RenderPipeline renderPipeline, final Operation<Void> original) {
        RenderPipeline pipeline = renderPipeline;
    ^///?} else {
    @WrapOperation(method = "renderDarkDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/commands/RenderPass;setPipeline(Lcom/mojang/renderpearl/api/pipeline/CompiledRenderPipeline;)V"))
    private void overflowanimations$planarFogPipeline$darkSkyDisc(final RenderPass instance, final CompiledRenderPipeline renderPipeline, final Operation<Void> original) {
        CompiledRenderPipeline pipeline = renderPipeline;
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.planarSkyFog && LegacySkyRenderer.BOTTOM_GEOMETRY != null) {
            //? if <26.3 {
            /^pipeline = OverflowAnimationsPipelines.LEGACY_SKY_PLANAR_FOG;
            ^///?} else {
            pipeline = RenderSystem.getCompiledPipeline(OverflowAnimationsPipelines.LEGACY_SKY_PLANAR_FOG);
            //?}
        }

        original.call(instance, pipeline);
    }
    *///?}

    //? if <26.2 {
    /*@WrapOperation(method = "renderSkyDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;draw(II)V", ordinal = 0))
    private void overflowanimations$planarFogPipeline$skyDisc$draw(final RenderPass instance, final int firstVertex, final int vertexCount, final Operation<Void> original) {
    *///?} elif 26.2 {
    /*@WrapOperation(method = "renderSkyDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;draw(IIII)V", ordinal = 0))
    *///?} else {
    @WrapOperation(method = "renderSkyDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/commands/RenderPass;draw(IIII)V", ordinal = 0))
    //?}
    //? if >=26.2 {
    private void overflowanimations$planarFogPipeline$skyDisc$draw(final RenderPass instance, final int vertexCount, final int instanceCount, final int firstVertex, final int firstInstance, final Operation<Void> original) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.planarSkyFog && LegacySkyRenderer.TOP_GEOMETRY != null) {
            LegacySkyRenderer.TOP_GEOMETRY.draw(instance);
        } else {
            //? if <26.2 {
            /*original.call(instance, firstVertex, vertexCount);
            *///?} else {
            original.call(instance, vertexCount, instanceCount, firstVertex, firstInstance);
            //?}
        }
    }

    // 26.4 replaced the dark disc with a fullscreen sky occluder
    //? if <26.4 {
    /*//? if <26.2 {
    /^@WrapOperation(method = "renderDarkDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;setVertexBuffer(ILcom/mojang/blaze3d/buffers/GpuBuffer;)V", ordinal = 0))
    private void overflowanimations$planarFogPipeline$darkSkyDisc$vertexBuffer(final RenderPass instance, final int slot, final GpuBuffer vertexBuffer, final Operation<Void> original) {
    ^///?} elif 26.2 {
    /^@WrapOperation(method = "renderDarkDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;setVertexBuffer(ILcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", ordinal = 0))
    ^///?} else {
    @WrapOperation(method = "renderDarkDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/commands/RenderPass;setVertexBuffer(ILcom/mojang/renderpearl/api/buffers/GpuBufferSlice;)V", ordinal = 0))
    //?}
    //? if >=26.2 {
    private void overflowanimations$planarFogPipeline$darkSkyDisc$vertexBuffer(final RenderPass instance, final int slot, final GpuBufferSlice vertexBuffer, final Operation<Void> original) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.planarSkyFog && LegacySkyRenderer.BOTTOM_GEOMETRY != null) {
            LegacySkyRenderer.BOTTOM_GEOMETRY.bind(instance, overflowanimations$skyIndexBuffer);
        } else {
            original.call(instance, slot, vertexBuffer);
        }
    }

    //? if <26.2 {
    /^@WrapOperation(method = "renderDarkDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;draw(II)V", ordinal = 0))
    private void overflowanimations$planarFogPipeline$darkSkyDisc$draw(final RenderPass instance, final int firstVertex, final int vertexCount, final Operation<Void> original) {
    ^///?} elif 26.2 {
    /^@WrapOperation(method = "renderDarkDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderPass;draw(IIII)V", ordinal = 0))
    ^///?} else {
    @WrapOperation(method = "renderDarkDisc", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/commands/RenderPass;draw(IIII)V", ordinal = 0))
    //?}
    //? if >=26.2 {
    private void overflowanimations$planarFogPipeline$darkSkyDisc$draw(final RenderPass instance, final int vertexCount, final int instanceCount, final int firstVertex, final int firstInstance, final Operation<Void> original) {
    //?}
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().other.planarSkyFog && LegacySkyRenderer.BOTTOM_GEOMETRY != null) {
            LegacySkyRenderer.BOTTOM_GEOMETRY.draw(instance);
        } else {
            //? if <26.2 {
            /^original.call(instance, firstVertex, vertexCount);
            ^///?} else {
            original.call(instance, vertexCount, instanceCount, firstVertex, firstInstance);
            //?}
        }
    }
    *///?}
}
