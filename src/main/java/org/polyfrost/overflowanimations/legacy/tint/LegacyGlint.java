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

package org.polyfrost.overflowanimations.legacy.tint;

import net.minecraft.client.Minecraft;
import net.minecraft.client.render.model.block.BakedModel;
import net.minecraft.client.render.model.block.BakedQuad;
import net.minecraft.client.render.model.block.MiningQuad;
import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraft.client.render.texture.TextureAtlasSprite;
import com.mojang.blaze3d.vertex.BufferBuilder;
import net.minecraft.client.render.vertex.DefaultVertexFormat;
import net.minecraft.client.render.vertex.Tesselator;
import net.minecraft.client.resource.model.ModelTransformations;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Direction;
import org.lwjgl.opengl.GL11;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.util.enums.ArmorGlintSetting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Function;

public final class LegacyGlint {
    public static final int ITEM_COLOR = 0xFF61309B;
    public static final int GUI_ITEM_COLOR = 0xFF8040CC;
    public static final ResourceLocation MODERN_ITEM_TEXTURE = new ResourceLocation("overflowanimations", "textures/misc/enchanted_glint_item.png");
    public static final ResourceLocation MODERN_ARMOR_TEXTURE = new ResourceLocation("overflowanimations", "textures/misc/enchanted_glint_armor.png");

    private static final TextureAtlasSprite ITEM_SPACE = new TextureAtlasSprite("overflowanimations:legacy_glint") {
        @Override
        public float getU(final double u) {
            return (float) (-u / 16.0);
        }

        @Override
        public float getV(final double v) {
            return (float) (v / 16.0);
        }
    };

    private static final Map<BakedModel, BakedModel> ITEM_SPACE_MODELS = new WeakHashMap<>();
    private static final Map<BakedModel, BakedModel> POTION_LIQUID_MODELS = new WeakHashMap<>();

    public static boolean renderingGui = false;

    private LegacyGlint() {
    }

    public static BakedModel itemSpace(final BakedModel model) {
        return ITEM_SPACE_MODELS.computeIfAbsent(model, key -> transform(key, key.isGui3d() ? quad -> new MiningQuad(quad, ITEM_SPACE) : LegacyGlint::flatItemSpace));
    }

    private static BakedQuad flatItemSpace(final BakedQuad quad) {
        final int[] vertices = Arrays.copyOf(quad.getVertices(), quad.getVertices().length);
        final int stride = vertices.length / 4;
        for (int vertex = 0; vertex < 4; vertex++) {
            final int at = vertex * stride;
            vertices[at + 4] = Float.floatToRawIntBits(1.0F - Float.intBitsToFloat(vertices[at]));
            vertices[at + 5] = Float.floatToRawIntBits(1.0F - Float.intBitsToFloat(vertices[at + 1]));
        }

        return new BakedQuad(vertices, quad.getTintIndex(), quad.getFace());
    }

    public static BakedModel potionLiquid(final BakedModel model) {
        return POTION_LIQUID_MODELS.computeIfAbsent(model, key -> transform(key, quad -> quad.getTintIndex() == 0 ? quad : null));
    }

    public static BakedModel transform(final BakedModel model, final Function<BakedQuad, BakedQuad> mapper) {
        final List<BakedQuad> quads = new ArrayList<>();
        for (final Direction direction : Direction.values()) {
            map(model.getQuads(direction), mapper, quads);
        }

        map(model.getQuads(), mapper, quads);
        final boolean ambientOcclusion = model.useAmbientOcclusion();
        final boolean gui3d = model.isGui3d();
        final boolean customRenderer = model.isCustomRenderer();
        final TextureAtlasSprite particle = model.getParticleIcon();
        final ModelTransformations transformations = model.getTransformations();
        return new BakedModel() {
            @Override
            public List<BakedQuad> getQuads(final Direction face) {
                return Collections.emptyList();
            }

            @Override
            public List<BakedQuad> getQuads() {
                return quads;
            }

            @Override
            public boolean useAmbientOcclusion() {
                return ambientOcclusion;
            }

            @Override
            public boolean isGui3d() {
                return gui3d;
            }

            @Override
            public boolean isCustomRenderer() {
                return customRenderer;
            }

            @Override
            public TextureAtlasSprite getParticleIcon() {
                return particle;
            }

            @Override
            public ModelTransformations getTransformations() {
                return transformations;
            }
        };
    }

    private static void map(final List<BakedQuad> from, final Function<BakedQuad, BakedQuad> mapper, final List<BakedQuad> to) {
        for (final BakedQuad quad : from) {
            final BakedQuad mapped = mapper.apply(quad);
            if (mapped != null) {
                to.add(mapped);
            }
        }
    }

    public static void setupItemTexturing(final int layer) {
        final long period = layer == 0 ? 3000L : 4873L;
        final float offset = (Minecraft.getTime() % period) / (float) period * 8.0F;
        GlStateManager.scalef(0.125F, 0.125F, 0.125F);
        GlStateManager.translatef(layer == 0 ? offset : -offset, 0.0F, 0.0F);
        GlStateManager.rotatef(layer == 0 ? -50.0F : 10.0F, 0.0F, 0.0F, 1.0F);
    }

    public static boolean replacesArmorGlint() {
        final ArmorGlintSetting setting = OverflowAnimationsConfig.instance().items.armorGlint;
        return OverflowAnimations.isEnabled() && (setting == ArmorGlintSetting.V1_15 || setting == ArmorGlintSetting.V1_19_4);
    }

    public static double modernSpeed() {
        return OverflowAnimationsConfig.instance().other.maxGlintProperties ? 1.0 : 0.5;
    }

    public static float modernStrength() {
        return OverflowAnimationsConfig.instance().other.maxGlintProperties ? 1.0F : 0.75F;
    }

    public static int itemColor(final int fallback, final int layer) {
        return fallback;
    }

    public static int armorColor(final int fallback) {
        return fallback;
    }

    public static int gray(final float strength) {
        final int value = (int) (strength * 255.0F);
        return 0xFF000000 | value << 16 | value << 8 | value;
    }

    public static void color(final int argb) {
        GlStateManager.color4f((argb >> 16 & 255) / 255.0F, (argb >> 8 & 255) / 255.0F, (argb & 255) / 255.0F, 1.0F);
    }

    public static void setupModernTexturing(final float scale, final double speed) {
        final long time = (long) (Minecraft.getTime() * speed * 8.0);
        GlStateManager.translatef(-(time % 110000L) / 110000.0F, (time % 30000L) / 30000.0F, 0.0F);
        GlStateManager.rotatef(10.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.scalef(scale, scale, scale);
    }

    public static void renderGuiGlint(final int x, final int y, final float z) {
        if (!GL11.glIsEnabled(GL11.GL_DEPTH_TEST)) {
            return;
        }

        GlStateManager.depthFunc(GL11.GL_GEQUAL);
        GlStateManager.disableLighting();
        GlStateManager.depthMask(false);
        GlStateManager.enableAlphaTest();
        GlStateManager.enableBlend();
        final Tesselator tesselator = Tesselator.getInstance();
        final BufferBuilder buffer = tesselator.getBuffer();
        final int left = x - 2;
        final int top = y - 2;
        final int size = 20;
        final float texel = 1.0F / 256.0F;
        color(itemColor(GUI_ITEM_COLOR, 0));
        GlStateManager.blendFuncSeparate(GL11.GL_DST_ALPHA, GL11.GL_ONE, GL11.GL_ZERO, GL11.GL_ONE);
        final float period = 3000.0F;
        final float offset = (Minecraft.getTime() % (long) period) / period * 256.0F;
        final float skew = 4.0F;
        buffer.begin(GL11.GL_QUADS, DefaultVertexFormat.POSITION_TEX);
        buffer.vertex(left, top + size, z).texture((offset + size * skew) * texel, size * texel).nextVertex();
        buffer.vertex(left + size, top + size, z).texture((offset + size + size * skew) * texel, size * texel).nextVertex();
        buffer.vertex(left + size, top, z).texture((offset + size) * texel, 0.0).nextVertex();
        buffer.vertex(left, top, z).texture(offset * texel, 0.0).nextVertex();
        tesselator.end();

        GlStateManager.blendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO);
        GlStateManager.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableAlphaTest();
        GlStateManager.depthMask(true);
        GlStateManager.depthFunc(GL11.GL_LEQUAL);
    }
}
