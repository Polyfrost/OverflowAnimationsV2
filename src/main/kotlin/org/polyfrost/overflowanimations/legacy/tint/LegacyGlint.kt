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

package org.polyfrost.overflowanimations.legacy.tint

import com.mojang.blaze3d.platform.GlStateManager
import net.minecraft.client.Minecraft
import net.minecraft.client.render.model.block.BakedModel
import net.minecraft.client.render.model.block.BakedQuad
import net.minecraft.client.render.model.block.MiningQuad
import net.minecraft.client.render.texture.TextureAtlasSprite
import net.minecraft.client.render.vertex.DefaultVertexFormat
import net.minecraft.client.render.vertex.Tesselator
import net.minecraft.client.resource.model.ModelTransformations
import net.minecraft.core.Direction
import net.minecraft.resources.ResourceLocation
import org.lwjgl.opengl.GL11
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.util.enums.ArmorGlintSetting
import java.util.WeakHashMap
import java.util.function.Function

// Other mods reach into this object, so its functions have to stay static. GlintColorizer's mixins hook itemColor, armorColor,
// replacesArmorGlint, and renderGuiGlint.
object LegacyGlint {
    const val ITEM_COLOR = 0xFF61309B.toInt()
    const val GUI_ITEM_COLOR = 0xFF8040CC.toInt()

    @JvmField
    val MODERN_ITEM_TEXTURE = ResourceLocation("overflowanimations", "textures/misc/enchanted_glint_item.png")

    @JvmField
    val MODERN_ARMOR_TEXTURE = ResourceLocation("overflowanimations", "textures/misc/enchanted_glint_armor.png")

    private val ITEM_SPACE = object : TextureAtlasSprite("overflowanimations:legacy_glint") {
        override fun getU(u: Double): Float = (-u / 16.0).toFloat()

        override fun getV(v: Double): Float = (v / 16.0).toFloat()
    }

    private val ITEM_SPACE_MODELS = WeakHashMap<BakedModel, BakedModel>()
    private val POTION_LIQUID_MODELS = WeakHashMap<BakedModel, BakedModel>()

    @JvmField
    var renderingGui = false

    @JvmStatic
    fun itemSpace(model: BakedModel): BakedModel = ITEM_SPACE_MODELS.computeIfAbsent(model) { key ->
        transform(key) { quad -> if (key.isGui3d) MiningQuad(quad, ITEM_SPACE) else flatItemSpace(quad) }
    }

    private fun flatItemSpace(quad: BakedQuad): BakedQuad {
        val vertices = quad.vertices.copyOf()
        val stride = vertices.size / 4
        for (vertex in 0 until 4) {
            val at = vertex * stride
            vertices[at + 4] = (1.0F - Float.fromBits(vertices[at])).toRawBits()
            vertices[at + 5] = (1.0F - Float.fromBits(vertices[at + 1])).toRawBits()
        }

        return BakedQuad(vertices, quad.tintIndex, quad.face)
    }

    @JvmStatic
    fun potionLiquid(model: BakedModel): BakedModel = POTION_LIQUID_MODELS.computeIfAbsent(model) { key -> transform(key) { quad -> if (quad.tintIndex == 0) quad else null } }

    @JvmStatic
    fun transform(model: BakedModel, mapper: Function<BakedQuad, BakedQuad?>): BakedModel {
        val quads = ArrayList<BakedQuad>()
        for (direction in Direction.entries) {
            map(model.getQuads(direction), mapper, quads)
        }

        map(model.quads, mapper, quads)
        val ambientOcclusion = model.useAmbientOcclusion()
        val gui3d = model.isGui3d
        val customRenderer = model.isCustomRenderer
        val particle = model.particleIcon
        val transformations = model.transformations
        return object : BakedModel {
            override fun getQuads(face: Direction): List<BakedQuad> = emptyList()

            override fun getQuads(): List<BakedQuad> = quads

            override fun useAmbientOcclusion(): Boolean = ambientOcclusion

            override fun isGui3d(): Boolean = gui3d

            override fun isCustomRenderer(): Boolean = customRenderer

            override fun getParticleIcon(): TextureAtlasSprite = particle

            override fun getTransformations(): ModelTransformations = transformations
        }
    }

    private fun map(from: List<BakedQuad>, mapper: Function<BakedQuad, BakedQuad?>, to: MutableList<BakedQuad>) {
        for (quad in from) {
            val mapped = mapper.apply(quad)
            if (mapped != null) {
                to.add(mapped)
            }
        }
    }

    @JvmStatic
    fun setupItemTexturing(layer: Int) {
        val period = if (layer == 0) 3000L else 4873L
        val offset = (Minecraft.getTime() % period) / period.toFloat() * 8.0F
        GlStateManager.scalef(0.125F, 0.125F, 0.125F)
        GlStateManager.translatef(if (layer == 0) offset else -offset, 0.0F, 0.0F)
        GlStateManager.rotatef(if (layer == 0) -50.0F else 10.0F, 0.0F, 0.0F, 1.0F)
    }

    @JvmStatic
    fun replacesArmorGlint(): Boolean {
        val setting = OverflowAnimationsConfig.instance().items.armorGlint
        return OverflowAnimations.isEnabled() && (setting == ArmorGlintSetting.V1_15 || setting == ArmorGlintSetting.V1_19_4)
    }

    @JvmStatic
    fun modernSpeed(): Double = if (OverflowAnimationsConfig.instance().other.maxGlintProperties.isOld) 1.0 else 0.5

    @JvmStatic
    fun modernStrength(): Float = if (OverflowAnimationsConfig.instance().other.maxGlintProperties.isOld) 1.0F else 0.75F

    // GlintColorizer reads the layer
    @Suppress("UnusedParameter")
    @JvmStatic
    fun itemColor(fallback: Int, layer: Int): Int = fallback

    @JvmStatic
    fun armorColor(fallback: Int): Int = fallback

    @JvmStatic
    fun gray(strength: Float): Int {
        val value = (strength * 255.0F).toInt()
        return 0xFF000000.toInt() or (value shl 16) or (value shl 8) or value
    }

    @JvmStatic
    fun color(argb: Int) {
        GlStateManager.color4f((argb shr 16 and 255) / 255.0F, (argb shr 8 and 255) / 255.0F, (argb and 255) / 255.0F, 1.0F)
    }

    @JvmStatic
    fun setupModernTexturing(scale: Float, speed: Double) {
        val time = (Minecraft.getTime() * speed * 8.0).toLong()
        GlStateManager.translatef(-(time % 110000L) / 110000.0F, (time % 30000L) / 30000.0F, 0.0F)
        GlStateManager.rotatef(10.0F, 0.0F, 0.0F, 1.0F)
        GlStateManager.scalef(scale, scale, scale)
    }

    @JvmStatic
    fun renderGuiGlint(x: Int, y: Int, z: Float) {
        if (!GL11.glIsEnabled(GL11.GL_DEPTH_TEST)) {
            return
        }

        GlStateManager.depthFunc(GL11.GL_GEQUAL)
        GlStateManager.disableLighting()
        GlStateManager.depthMask(false)
        GlStateManager.enableAlphaTest()
        GlStateManager.enableBlend()
        val tesselator = Tesselator.getInstance()
        val buffer = tesselator.buffer
        val size = 20
        val left = (x - 2).toDouble()
        val top = (y - 2).toDouble()
        val right = left + size
        val bottom = top + size
        val depth = z.toDouble()
        val texel = 1.0F / 256.0F
        color(itemColor(GUI_ITEM_COLOR, 0))
        GlStateManager.blendFuncSeparate(GL11.GL_DST_ALPHA, GL11.GL_ONE, GL11.GL_ZERO, GL11.GL_ONE)
        val period = 3000.0F
        val offset = (Minecraft.getTime() % period.toLong()) / period * 256.0F
        val skew = 4.0F
        val v = (size * texel).toDouble()
        buffer.begin(GL11.GL_QUADS, DefaultVertexFormat.POSITION_TEX)
        buffer.vertex(left, bottom, depth).texture(((offset + size * skew) * texel).toDouble(), v).nextVertex()
        buffer.vertex(right, bottom, depth).texture(((offset + size + size * skew) * texel).toDouble(), v).nextVertex()
        buffer.vertex(right, top, depth).texture(((offset + size) * texel).toDouble(), 0.0).nextVertex()
        buffer.vertex(left, top, depth).texture((offset * texel).toDouble(), 0.0).nextVertex()
        tesselator.end()

        GlStateManager.blendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO)
        GlStateManager.color4f(1.0F, 1.0F, 1.0F, 1.0F)
        GlStateManager.disableAlphaTest()
        GlStateManager.depthMask(true)
        GlStateManager.depthFunc(GL11.GL_LEQUAL)
    }
}
