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

import com.google.common.collect.HashBiMap
//? if 26.3 {
/*import com.mojang.renderpearl.api.pipeline.RenderPipeline
*///?} else {
import com.mojang.blaze3d.pipeline.RenderPipeline
//?}
//? if 26.2
//import net.minecraft.client.renderer.RenderPipelines
//? if <26.1 {
/*import net.minecraft.client.renderer.entity.ItemRenderer
*///?} else {
import net.minecraft.client.renderer.feature.ItemFeatureRenderer
//?}
import net.minecraft.client.renderer.rendertype.LayeringTransform
//? if 26.2
//import net.minecraft.client.renderer.rendertype.OutputTarget
import net.minecraft.client.renderer.rendertype.RenderSetup
import net.minecraft.client.renderer.rendertype.RenderType
import net.minecraft.client.renderer.rendertype.RenderTypes
import net.minecraft.client.renderer.rendertype.TextureTransform
import net.minecraft.resources.Identifier

object OverflowAnimationsRenderTypes {
    // Glint
    @JvmField
    val ARMOR_GLINT = RenderType.create(
        "overflowanimations_armor_glint",
        //~ if >=26.4 'builder(' -> 'nonOitBuilder('
        RenderSetup.nonOitBuilder(OverflowAnimationsPipelines.ARMOR_GLINT)
            //? if <26.1 {
            /*.withTexture("Sampler0", ItemRenderer.ENCHANTED_GLINT_ARMOR)
            *///?} else {
            .withTexture("Sampler0", ItemFeatureRenderer.ENCHANTED_GLINT_ARMOR)
            //?}
            .setTextureTransform(TextureTransform.ARMOR_ENTITY_GLINT_TEXTURING)
            .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
            .useOverlay()
            .createRenderSetup()
    )

    @JvmField
    val ARMOR_HURT_OVERLAY = armorHurtOverlay("overflowanimations_armor_hurt_overlay", OverflowAnimationsPipelines.ARMOR_HURT_OVERLAY)

    @JvmField
    val SHARED_ARMOR_HURT_OVERLAY = armorHurtOverlay("overflowanimations_shared_armor_hurt_overlay", OverflowAnimationsPipelines.SHARED_ARMOR_HURT_OVERLAY)

    //? if 26.2 {
    /*// Draws are shared by everything but the name, and this never equals vanilla's main target
    private val HURT_ARMOR_TARGET = OutputTarget("main_target", OutputTarget.MAIN_TARGET::getRenderTarget)

    *///?}
    private val HURT_ARMOR = HashBiMap.create<Identifier, RenderType>()

    /**
     * Vanilla's armor type under its own name, so hurt armor never shares a draw with unhurt armor.
     */
    @JvmStatic
    fun hurtArmor(texture: Identifier): RenderType = HURT_ARMOR.getOrPut(texture) {
        //? if 26.2 {
        /*RenderType.create(
            "overflowanimations_hurt_armor",
            RenderSetup.builder(RenderPipelines.ARMOR_CUTOUT_NO_CULL)
                .withTexture("Sampler0", texture)
                .useLightmap()
                .useOverlay()
                .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                .setOutputTarget(HURT_ARMOR_TARGET)
                .affectsCrumbling()
                .setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE)
                .createRenderSetup()
        )
        *///?} else {
        RenderType.create("overflowanimations_hurt_armor", RenderTypes.armorCutoutNoCull(texture).state)
        //?}
    }

    @JvmStatic
    fun isHurtArmor(renderType: RenderType) = HURT_ARMOR.containsValue(renderType)

    private fun armorHurtOverlay(name: String, pipeline: RenderPipeline) = RenderType.create(
        name,
        //~ if >=26.4 'builder(' -> 'nonOitBuilder('
        RenderSetup.nonOitBuilder(pipeline)
            .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
            .useLightmap()
            .useOverlay()
            .createRenderSetup()
    )
}
