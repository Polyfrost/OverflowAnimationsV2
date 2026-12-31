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

package org.polyfrost.overflowanimations.handler.rendering.pipeline

//? if <26.2 {
/*import com.mojang.blaze3d.pipeline.BlendFunction
*///?}
//? if 26.1 {
/*import com.mojang.blaze3d.pipeline.ColorTargetState
import com.mojang.blaze3d.pipeline.DepthStencilState
*///?}
//? if <26.2 {
/*import com.mojang.blaze3d.pipeline.RenderPipeline
*///?}
//? if <26.1 {
/*import com.mojang.blaze3d.platform.DepthTestFunction
*///?} elif 26.2 {
/*import com.mojang.blaze3d.GpuFormat
import com.mojang.blaze3d.PrimitiveTopology
import com.mojang.blaze3d.pipeline.BindGroupLayout
import com.mojang.blaze3d.pipeline.BlendFunction
import com.mojang.blaze3d.pipeline.ColorTargetState
import com.mojang.blaze3d.pipeline.DepthStencilState
import com.mojang.blaze3d.pipeline.RenderPipeline
import com.mojang.blaze3d.platform.BlendFactor
*///?}
//? if >=26.1 <26.3 {
/*import com.mojang.blaze3d.platform.CompareOp
*///?}
//? if <26.2 {
/*import com.mojang.blaze3d.platform.DestFactor
import com.mojang.blaze3d.platform.SourceFactor
*///?}
//? if <26.3 {
/*import com.mojang.blaze3d.shaders.UniformType
*///?} elif >=26.4 {
import com.mojang.blaze3d.pipeline.RenderPipeline
//?}
import com.mojang.blaze3d.vertex.DefaultVertexFormat
//? if <26.3 {
/*import com.mojang.blaze3d.vertex.VertexFormat
*///?}
//? if <26.2 {
/*import com.mojang.blaze3d.vertex.VertexFormatElement
*///?} elif >=26.4 {
import com.mojang.blaze3d.vertex.VertexFormat
//?}
//? if >=26.3 {
import com.mojang.renderpearl.api.GpuFormat
import com.mojang.renderpearl.api.pipeline.BindGroupLayout
import com.mojang.renderpearl.api.pipeline.BlendFactor
import com.mojang.renderpearl.api.pipeline.BlendFunction
import com.mojang.renderpearl.api.pipeline.ColorTargetState
import com.mojang.renderpearl.api.pipeline.CompareOp
import com.mojang.renderpearl.api.pipeline.DepthStencilState
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology
import com.mojang.renderpearl.api.pipeline.UniformType
//?}
//? if 26.3
//import com.mojang.renderpearl.api.pipeline.RenderPipeline
//? if 26.3 {
/*import com.mojang.renderpearl.api.vertex.VertexFormat
*///?}
//? if >=26.2 {
import net.minecraft.client.renderer.BindGroupLayouts
//?}
import net.minecraft.client.renderer.pipeline.RenderPipelines
import org.polyfrost.overflowanimations.OverflowAnimations.location
import org.polyfrost.overflowanimations.handler.rendering.clouds.CloudPipelineSet
//? if >=26.1 {
import java.util.Optional
//?}

object OverflowAnimationsPipelines {
    @JvmField
    //? if <26.1 {
    /*val NO_DEPTH_WRITE = RenderPipeline.builder()
        .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
        .withDepthWrite(false)
        .buildSnippet()
    *///?} elif 26.1 {
    /*val NO_DEPTH_WRITE = DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false)
    *///?} else {
    val NO_DEPTH_WRITE = DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)
    //?}

    // Panorama
    @JvmField
    val PANORAMA_BLEND = BlendFunction(
        //? if <26.2 {
        /*SourceFactor.SRC_ALPHA,
        DestFactor.ONE_MINUS_SRC_ALPHA,
        SourceFactor.ONE,
        DestFactor.ZERO
        *///?} else {
        BlendFactor.SRC_ALPHA,
        BlendFactor.ONE_MINUS_SRC_ALPHA,
        BlendFactor.ONE,
        BlendFactor.ZERO
        //?}
    )

    //? if >=26.1 {
    fun panoramaBlendState(colorMask: @ColorTargetState.WriteMask Int) =
    //?}
        //? if 26.1 || >=26.4 {
        ColorTargetState(Optional.of(PANORAMA_BLEND), colorMask)
        //?} elif >=26.2 {
        /*ColorTargetState(Optional.of(PANORAMA_BLEND), GpuFormat.RGBA8_UNORM, colorMask)
        *///?}

    @JvmField
    //? if <26.2 {
    /*val TEXTURED_QUAD = RenderPipeline.builder(RenderPipelines.MATRICES_PROJECTION_SNIPPET)
        .withSampler("Sampler0")
    *///?} else {
    val TEXTURED_QUAD = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
    //?}
        //? if 26.2 {
        /*.withBindGroupLayouts(BindGroupLayouts.MATRICES_PROJECTION, BindGroupLayouts.SAMPLER0)
        *///?} elif >=26.3 {
        .withBindGroupLayouts(
            BindGroupLayouts.DYNAMIC_TRANSFORMS,
            BindGroupLayouts.PROJECTION,
            BindGroupLayouts.SAMPLER0
        )
        //?}
        //? if >=26.2 {
        .withPrimitiveTopology(PrimitiveTopology.QUADS)
        //?}
        .buildSnippet()

    @JvmField
    val LEGACY_PANORAMA_SNIPPET = RenderPipeline.builder(TEXTURED_QUAD)
        .withVertexShader(location("core/legacy_panorama"))
        .withFragmentShader(location("core/legacy_panorama"))
        //? if <26.1 {
        /*.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST) // Required by 1.21.11 to render
        .withDepthWrite(false)
        *///?}
        .withCull(false)
        //? if <26.2 {
        /*.withVertexFormat(DefaultVertexFormat.POSITION, VertexFormat.Mode.QUADS)
        *///?} else {
        .withVertexFormat(DefaultVertexFormat.POSITION)
        //?}
        .buildSnippet()

    @JvmField
    val LEGACY_PANORAMA_1 = registerPipeline(
        RenderPipeline.builder(LEGACY_PANORAMA_SNIPPET)
            .withLocation(location("pipeline/legacy_panorama_1"))
            //? if <26.1 {
            /*.withBlend(PANORAMA_BLEND)
            *///?} else {
            .withColorTargetState(panoramaBlendState(ColorTargetState.WRITE_ALL))
            //?}
            .build()
    )

    @JvmField
    val LEGACY_PANORAMA_2 = registerPipeline(
        RenderPipeline.builder(LEGACY_PANORAMA_SNIPPET)
            .withLocation(location("pipeline/legacy_panorama_2"))
            //? if <26.1 {
            /*.withBlend(PANORAMA_BLEND)
            .withColorWrite(true, false)
            *///?} else {
            .withColorTargetState(panoramaBlendState(ColorTargetState.WRITE_COLOR))
            //?}
            .build()
    )

    @JvmField
    val LEGACY_PANORAMA_BLUR = registerPipeline(
        RenderPipeline.builder(TEXTURED_QUAD)
            .withLocation(location("pipeline/legacy_panorama_blur"))
            .withVertexShader(location("core/legacy_panorama_blur"))
            .withFragmentShader(location("core/legacy_panorama_blur"))
            //? if <26.1 {
            /*.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST) // Required by 1.21.11 to render
            .withDepthWrite(false)
            .withBlend(PANORAMA_BLEND)
            .withColorWrite(true, false)
            *///?} else {
            .withColorTargetState(panoramaBlendState(ColorTargetState.WRITE_COLOR))
            //?}
            //? if <26.2 {
            /*.withVertexFormat(DefaultVertexFormat.POSITION_TEX, VertexFormat.Mode.QUADS)
            *///?} else {
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX)
            //?}
            .build()
    )

    // Sky
    @JvmField
    val VOID_BOX_SNIPPET =
        //? if <26.1 {
        /*RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET, NO_DEPTH_WRITE)
        *///?} else {
        RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
        //?}
            .withVertexShader("core/position_color")
            .withFragmentShader("core/position_color")
            // 26.4 can draw the sky into a colour-only target, so like vanilla's sky it skips depth there
            //? if >=26.1 <26.4 {
            /*.withDepthStencilState(NO_DEPTH_WRITE)
            *///?}
            //? if <26.2 {
            /*.withVertexFormat(DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS)
            *///?} elif >=26.3 {
            .withColorTargetState(ColorTargetState.DEFAULT)
            //?}
            //? if >=26.2 {
            .withVertexFormat(DefaultVertexFormat.POSITION_COLOR)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            //?}
            .buildSnippet()

    @JvmField
    val VOID_BOX = registerPipeline(
        RenderPipeline.builder(VOID_BOX_SNIPPET)
            .withLocation(location("pipeline/void_box"))
            .build()
    )

    @JvmField
    val LEGACY_SKY_SNIPPET =
        //? if <26.1 {
        /*RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET, NO_DEPTH_WRITE)
        *///?} else {
        RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
        //?}
            .withLocation(location("pipeline/legacy_sky"))
            .withVertexShader(location("core/legacy_sky"))
            .withFragmentShader(location("core/legacy_sky"))
            // 26.4 can draw the sky into a colour-only target, so like vanilla's sky it skips depth there
            //? if >=26.1 <26.4 {
            /*.withDepthStencilState(NO_DEPTH_WRITE)
            *///?}
            //? if <26.2 {
            /*.withVertexFormat(DefaultVertexFormat.POSITION, VertexFormat.Mode.QUADS)
            *///?} elif >=26.3 {
            .withColorTargetState(ColorTargetState.DEFAULT)
            //?}
            //? if >=26.2 {
            .withVertexFormat(DefaultVertexFormat.POSITION)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            //?}
            .buildSnippet()

    @JvmField
    val LEGACY_SKY =
        registerPipeline(
            RenderPipeline.builder(LEGACY_SKY_SNIPPET)
                .withLocation(location("pipeline/legacy_sky"))
                .build()
        )

    @JvmField
    val LEGACY_SKY_PLANAR_FOG: RenderPipeline =
        registerPipeline(
            RenderPipeline.builder(LEGACY_SKY_SNIPPET)
                .withLocation(location("pipeline/legacy_sky_planar_fog"))
                .withShaderDefine("PLANAR_FOG")
                .build()
        )

    @JvmStatic
    fun getSkyPipeline(planar: Boolean) = if (planar)
        LEGACY_SKY_PLANAR_FOG
    else
        LEGACY_SKY

    // Clouds
    @JvmField
    val LEGACY_CLOUDS_SNIPPET = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
        .withVertexShader(location("core/legacy_clouds"))
        .withFragmentShader(location("core/legacy_clouds"))
        //? if <26.1 {
        /*.withBlend(BlendFunction.TRANSLUCENT)
        *///?} else {
        .withDepthStencilState(DepthStencilState.DEFAULT)
        .withColorTargetState(ColorTargetState(BlendFunction.TRANSLUCENT))
        //?}
        //? if <26.2 {
        /*.withVertexFormat(DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS)
        *///?} else {
        .withVertexFormat(DefaultVertexFormat.POSITION_COLOR)
        .withPrimitiveTopology(PrimitiveTopology.QUADS)
        //?}
        .buildSnippet()

    //? if 26.3 {
    /*@JvmField
    val LEGACY_CLOUDS_OIT_SNIPPET = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
        .withVertexShader(location("core/legacy_clouds"))
        .withFragmentShader(location("core/legacy_clouds"))
        .withVertexFormat(DefaultVertexFormat.POSITION_COLOR)
        .withPrimitiveTopology(PrimitiveTopology.QUADS)
        .buildSnippet()
    *///?}

    @JvmField
    val LEGACY_CLOUDS = CloudPipelineSet.create(
        "legacy_clouds",
        LEGACY_CLOUDS_SNIPPET,
        //? if 26.3
        //LEGACY_CLOUDS_OIT_SNIPPET
    )

    @JvmField
    val LEGACY_CLOUDS_PLANAR = CloudPipelineSet.create(
        "legacy_clouds_planar",
        RenderPipeline.builder(LEGACY_CLOUDS_SNIPPET)
            .withShaderDefine("PLANAR_FOG")
            .buildSnippet(),
        //? if 26.3 {
        /*RenderPipeline.builder(LEGACY_CLOUDS_OIT_SNIPPET)
            .withShaderDefine("PLANAR_FOG")
            .buildSnippet()
        *///?}
    )

    @JvmStatic
    fun getCloudsSet(planar: Boolean) = if (planar)
        LEGACY_CLOUDS_PLANAR
    else
        LEGACY_CLOUDS

    // Lighting
    //? if >=26.2 {
    @JvmField
    val LEGACY_LIGHTMAP_INFO: BindGroupLayout = BindGroupLayout.builder()
        .withUniform("LightmapInfo", UniformType.UNIFORM_BUFFER)
        .build()
    //?}

    @JvmField
    val LEGACY_LIGHTMAP: RenderPipeline = registerPipeline(
        RenderPipeline.builder()
            .withLocation(location("pipeline/legacy_lightmap"))
            //~ if >=26.4 'screenquad' -> 'screentriangle'
            .withVertexShader("core/screentriangle")
            .withFragmentShader(location("core/legacy_lightmap"))
            //? if <26.2 {
            /*.withUniform("LightmapInfo", UniformType.UNIFORM_BUFFER)
            .withVertexFormat(DefaultVertexFormat.EMPTY, VertexFormat.Mode.TRIANGLES)
            *///?} else {
            .withBindGroupLayout(LEGACY_LIGHTMAP_INFO)
            //?}
            //? if >=26.3 {
            .withColorTargetState(ColorTargetState.DEFAULT)
            //?}
            //? if >=26.2 {
            .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
            //?}
            .build()
    )

    // Glint
    @JvmField
    //? if <26.2 {
    /*val POSITION_TEX_OVERLAY = VertexFormat.builder()
        .add("Position", VertexFormatElement.POSITION)
        .add("UV0", VertexFormatElement.UV0)
        .add("UV1", VertexFormatElement.UV1)
    *///?} else {
    val POSITION_TEX_OVERLAY = VertexFormat.builder(0)
        .addAttribute("Position", GpuFormat.RGB32_FLOAT)
        .addAttribute("UV0", GpuFormat.RG32_FLOAT)
        .addAttribute("UV1", GpuFormat.RG16_SINT)
    //?}
        .build()

    @JvmField
    val ARMOR_GLINT = armorGlint("armor_glint").build()

    @JvmField
    val FULL_STRENGTH_ARMOR_GLINT = armorGlint("full_strength_armor_glint").withShaderDefine("FULL_GLINT_STRENGTH").build()

    @JvmField
    //? if <26.2 {
    /*val POSITION_OVERLAY_LIGHT = VertexFormat.builder()
        .add("Position", VertexFormatElement.POSITION)
        .add("UV1", VertexFormatElement.UV1)
        .add("UV2", VertexFormatElement.UV2)
    *///?} else {
    val POSITION_OVERLAY_LIGHT = VertexFormat.builder(0)
        .addAttribute("Position", GpuFormat.RGB32_FLOAT)
        .addAttribute("UV1", GpuFormat.RG16_SINT)
        .addAttribute("UV2", GpuFormat.RG16_SINT)
    //?}
        .build()

    @JvmField
    val ARMOR_HURT_OVERLAY = registerPipeline(
        RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
            .withLocation(location("pipeline/armor_hurt_overlay"))
            .withVertexShader(location("core/armor_hurt_overlay"))
            .withFragmentShader(location("core/armor_hurt_overlay"))
            //? if <26.2 {
            /*.withSampler("Sampler1")
            .withSampler("Sampler2")
            .withVertexFormat(POSITION_OVERLAY_LIGHT, VertexFormat.Mode.QUADS)
            *///?} else {
            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER2)
            .withVertexFormat(POSITION_OVERLAY_LIGHT)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            //?}
            //? if <26.1 {
            /*.withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.EQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            *///?} else {
            .withColorTargetState(ColorTargetState(BlendFunction.TRANSLUCENT))
            .withDepthStencilState(DepthStencilState(CompareOp.EQUAL, false))
            //?}
            .withCull(false)
            .build()
    )

    @JvmField
    val SHARED_ARMOR_HURT_OVERLAY = registerPipeline(
        ARMOR_HURT_OVERLAY.builder()
            .withLocation(location("pipeline/shared_armor_hurt_overlay"))
            //? if <26.1 {
            /*.withVertexFormat(DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS)
            *///?} elif 26.1 {
            /*.withVertexFormat(DefaultVertexFormat.ENTITY, VertexFormat.Mode.QUADS)
            *///?} else {
            .withVertexFormat(DefaultVertexFormat.ENTITY)
            //?}
            .build()
    )

    private fun armorGlint(name: String) = RenderPipelines.GLINT.builder()
        .withLocation(location("pipeline/$name"))
        .withVertexShader(location("core/armor_glint"))
        .withFragmentShader(location("core/armor_glint"))
        //? if <26.2 {
        /*.withSampler("Sampler1")
        .withVertexFormat(POSITION_TEX_OVERLAY, VertexFormat.Mode.QUADS)
        *///?} else {
        .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
        .withVertexFormat(POSITION_TEX_OVERLAY)
        //?}
}
