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

package org.polyfrost.overflowanimations.renderer.impl

//? if <26.3 {
/*import com.mojang.blaze3d.buffers.GpuBuffer
import com.mojang.blaze3d.buffers.GpuBufferSlice
*///?}
//? if 26.2 {
/*import com.mojang.blaze3d.pipeline.BindGroupLayout
*///?}
//? if <26.3 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline
*///?}
//? if <26.2 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline.UniformDescription
*///?}
//? if <26.3 {
/*import com.mojang.blaze3d.systems.RenderPass
*///?} elif >=26.4 {
import com.mojang.blaze3d.pipeline.RenderPipeline
//?}
import com.mojang.blaze3d.systems.RenderSystem
//? if <26.3 {
/*import com.mojang.blaze3d.textures.GpuSampler
import com.mojang.blaze3d.textures.GpuTextureView
*///?} else {
import com.mojang.renderpearl.api.buffers.GpuBuffer
import com.mojang.renderpearl.api.buffers.GpuBufferSlice
import com.mojang.renderpearl.api.commands.RenderPass
import com.mojang.renderpearl.api.pipeline.BindGroupLayout
//?}
//? if 26.3 {
/*import com.mojang.renderpearl.api.pipeline.RenderPipeline
*///?}
//? if >=26.3 {
import com.mojang.renderpearl.api.pipeline.UniformType
import com.mojang.renderpearl.api.textures.GpuSampler
import com.mojang.renderpearl.api.textures.GpuTextureView
//?}
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap
import net.minecraft.resources.Identifier
import org.polyfrost.overflowanimations.handler.compatibility.IrisPipeline
import org.polyfrost.overflowanimations.handler.compatibility.IrisUtil
import org.polyfrost.overflowanimations.renderer.DynamicTransforms
import org.polyfrost.overflowanimations.renderer.buffer.Geometry
import org.polyfrost.overflowanimations.renderer.texture.TextureAndSampler

abstract class AbstractRenderer : AutoCloseable {
    companion object {
        private val samplerNameCache = Reference2ObjectOpenHashMap<RenderPipeline, List<String>>()
        private val uniformNameCache = Reference2ObjectOpenHashMap<RenderPipeline, List<String>>()

        private fun samplerNames(pipeline: RenderPipeline): List<String> =
            //? if <26.2 {
            /*pipeline.samplers
            *///?} elif 26.2 {
            /*BindGroupLayout.flattenSamplers(pipeline.bindGroupLayouts)
            *///?} else {
            BindGroupLayout.flattenUniforms(pipeline.bindGroupLayouts)
                .filter { it.type == UniformType.COMBINED_IMAGE_SAMPLER }
                .map(BindGroupLayout.UniformDescription::name)
            //?}

        private fun uniformNames(pipeline: RenderPipeline): List<String> =
            //? if <26.2 {
            /*pipeline.uniforms.map(UniformDescription::name)
            *///?} elif 26.2 {
            /*BindGroupLayout.flattenUniforms(pipeline.bindGroupLayouts).map(BindGroupLayout.UniformDescription::name)
            *///?} else {
            BindGroupLayout.flattenUniforms(pipeline.bindGroupLayouts)
                .filter { it.type == UniformType.UNIFORM_BUFFER }
                .map(BindGroupLayout.UniformDescription::name)
            //?}
    }

    protected var pipeline: RenderPipeline? = null
    private var samplerNames = emptyList<String>()
    private var uniformNames = emptyList<String>()
    protected val textures = Object2ObjectOpenHashMap<String, TextureAndSampler>()
    protected val uniforms = Object2ObjectOpenHashMap<String, GpuBufferSlice>()

    fun setPipeline(pipeline: RenderPipeline, irisPipeline: IrisPipeline): AbstractRenderer {
        this.pipeline = pipeline
        this.samplerNames = samplerNameCache.getOrPut(pipeline) { samplerNames(pipeline) }
        this.uniformNames = uniformNameCache.getOrPut(pipeline) { uniformNames(pipeline) }
        IrisUtil.assignPipeline(pipeline, irisPipeline)
        return this
    }

    fun setPipeline(pipeline: RenderPipeline): AbstractRenderer {
        return this.setPipeline(
            pipeline,
            if (samplerNameCache.getOrPut(pipeline) { samplerNames(pipeline) }.contains("Sampler0")) {
                IrisPipeline.TEXTURED
            } else {
                IrisPipeline.BASIC
            }
        )
    }

    fun setTexture(name: String, textureAndSampler: TextureAndSampler): AbstractRenderer {
        this.textures[name] = textureAndSampler
        return this
    }

    fun setTexture(name: String, textureView: GpuTextureView, sampler: GpuSampler) = this.setTexture(name, TextureAndSampler(textureView, sampler))

    fun setTexture(name: String, location: Identifier) = this.setTexture(name, TextureAndSampler.get(location))

    fun setUniform(name: String, data: GpuBufferSlice): AbstractRenderer {
        this.uniforms[name] = data
        return this
    }

    fun setUniform(name: String, data: GpuBuffer) = this.setUniform(name, data.slice())

    abstract fun draw(geometry: Geometry)

    protected fun render(pass: RenderPass, geometry: Geometry, dynamicTransforms: GpuBufferSlice) {
        val pipeline = this.pipeline ?: error("Cannot render, pipeline is null!")
        if (geometry.isClosed()) {
            error("Cannot render, the provided geometry has already been closed!")
        } else {
            //? if <26.3 {
            /*pass.setPipeline(pipeline)
            *///?} else {
            //~ if >=26.4 '(pipeline)' -> '(pipeline, pass.activeSubpass())'
            pass.setPipeline(RenderSystem.getCompiledPipeline(pipeline, pass.activeSubpass()))
            //?}

            //? if <26.2 {
            /*val indexBuffer = RenderSystem.getSequentialBuffer(pipeline.vertexFormatMode)
            *///?} else {
            val indexBuffer = RenderSystem.getSequentialBuffer(pipeline.primitiveTopology)
            //?}
            RenderSystem.bindDefaultUniforms(pass)
            pass.setUniform(DynamicTransforms.KEY, dynamicTransforms)
            for (entry in this.uniforms) {
                val name = entry.key
                if (name == DynamicTransforms.KEY) {
                    continue
                }

                if (this.uniformNames.contains(name)) {
                    pass.setUniform(entry.key, entry.value)
                }
            }

            for (entry in this.textures) {
                val name = entry.key
                if (this.samplerNames.contains(name)) {
                    //? if <26.3 {
                    /*pass.bindTexture(name, entry.value.textureView, entry.value.sampler)
                    *///?} else {
                    pass.setUniform(name, entry.value.textureView, entry.value.sampler)
                    //?}
                }
            }

            geometry.bind(pass, indexBuffer)
            geometry.draw(pass)
        }
    }

    override fun close() {
        this.textures.clear()
        this.uniforms.clear()
    }
}
