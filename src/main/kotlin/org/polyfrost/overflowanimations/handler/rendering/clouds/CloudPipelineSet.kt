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

package org.polyfrost.overflowanimations.handler.rendering.clouds

//? if 26.2 {
/*import com.mojang.blaze3d.GpuFormat
*///?}
//? if <26.3 {
/*import com.mojang.blaze3d.pipeline.BlendFunction
*///?}
//? if >=26.1 <26.3 {
/*import com.mojang.blaze3d.pipeline.ColorTargetState
*///?}
//? if <26.3 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline
*///?} elif >=26.4 {
import com.mojang.blaze3d.pipeline.RenderPipeline
//?}
//? if 26.3
//import com.mojang.renderpearl.api.GpuFormat
//? if >=26.3 {
import com.mojang.renderpearl.api.pipeline.BlendFunction
import com.mojang.renderpearl.api.pipeline.ColorTargetState
//?}
//? if 26.3 {
/*import com.mojang.renderpearl.api.pipeline.DepthStencilState
import com.mojang.renderpearl.api.pipeline.RenderPipeline
*///?}
import net.minecraft.client.CloudStatus
//? if 26.3
//import net.minecraft.client.renderer.oit.OitPipelineSet
import org.polyfrost.overflowanimations.OverflowAnimations.location
import org.polyfrost.overflowanimations.handler.rendering.pipeline.registerPipeline
//? if >=26.1 {
import java.util.Optional
//?}

data class CloudPipelineSet(
    val defaultPipeline: RenderPipeline,
    val depthOnlyPipeline: RenderPipeline,
    val flatPipeline: RenderPipeline,
    //? if 26.3 {
    /*val oitPipelines: OitPipelineSet,
    val flatOitPipelines: OitPipelineSet
    *///?}
) {
    companion object {
        //~ if 26.3 'snippet: RenderPipeline.Snippet)' -> 'snippet: RenderPipeline.Snippet, oitSnippet: RenderPipeline.Snippet)'
        fun create(name: String, snippet: RenderPipeline.Snippet): CloudPipelineSet {
            val defaultPipeline = registerPipeline(
                RenderPipeline.builder(snippet)
                    .withLocation(location("pipeline/$name"))
                    .build()
            )

            val depthOnlyPipeline = registerPipeline(
                RenderPipeline.builder(snippet)
                    .withLocation(location("pipeline/${name}_depth_only"))
                    //? if <26.1 {
                    /*.withBlend(BlendFunction.TRANSLUCENT)
                    .withColorWrite(false)
                    *///?} else {
                    .withColorTargetState(
                        ColorTargetState(
                            Optional.of(BlendFunction.TRANSLUCENT),
                    //?}
                            //? if >=26.2 <26.4 {
                            /*GpuFormat.RGBA8_UNORM,
                            *///?}
                            //? if >=26.1 {
                            ColorTargetState.WRITE_NONE
                        )
                    )
                            //?}
                    .build()
            )

            val flatPipeline = registerPipeline(
                RenderPipeline.builder(snippet)
                    .withLocation(location("pipeline/${name}_flat"))
                    .withCull(false)
                    .build()
            )

            //? if 26.3 {
            /*val oitPipelines = registerPipelines(
                OitPipelineSet.builder("overflowanimations_$name", RenderPipeline.builder(oitSnippet))
                    .withDepthBoundsModifier { it.withDepthStencilState(DepthStencilState.DEFAULT) }
                    .build()
            )

            val flatOitPipelines = registerPipelines(
                OitPipelineSet.builder("overflowanimations_${name}_flat", RenderPipeline.builder(oitSnippet).withCull(false))
                    .build()
            )

            return CloudPipelineSet(defaultPipeline, depthOnlyPipeline, flatPipeline, oitPipelines, flatOitPipelines)
            *///?} else {
            return CloudPipelineSet(defaultPipeline, depthOnlyPipeline, flatPipeline)
            //?}
        }

        //? if 26.3 {
        /*private fun registerPipelines(pipelines: OitPipelineSet): OitPipelineSet {
            registerPipeline(pipelines.depthBoundsPipeline())
            registerPipeline(pipelines.transmittancePipeline())
            registerPipeline(pipelines.accumulatePipeline())
            return pipelines
        }
        *///?}
    }

    fun get(status: CloudStatus) = if (status == CloudStatus.FANCY)
        defaultPipeline
    else
        flatPipeline

    //? if 26.3 {
    /*fun getOit(status: CloudStatus) = if (status == CloudStatus.FANCY)
        oitPipelines
    else
        flatOitPipelines
    *///?}
}
