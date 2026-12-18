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

package org.polyfrost.overflowanimations.mixins.legacy.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.living.LivingEntity;
import net.minecraft.entity.living.player.PlayerEntity;
import org.polyfrost.overflowanimations.handler.networking.ApolloNametags;
import org.polyfrost.overflowanimations.legacy.ApolloNametagRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRenderer_ApolloNametags extends EntityRenderer<LivingEntity> {
    protected MixinLivingEntityRenderer_ApolloNametags(final EntityRenderDispatcher dispatcher) {
        super(dispatcher);
    }

    @WrapMethod(method = "renderNameTag(Lnet/minecraft/entity/living/LivingEntity;DDD)V")
    private void overflowanimations$renderApolloNametag(final LivingEntity entity, final double dx, final double dy, final double dz, final Operation<Void> original) {
        final ApolloNametags.Nametag nametag = entity instanceof PlayerEntity ? ApolloNametags.INSTANCE.get(entity.getUuid()) : null;
        if (nametag == null || ApolloNametagRenderState.nametag != null) {
            original.call(entity, dx, dy, dz);
            return;
        }

        if (nametag.getHidden()) {
            return;
        }

        final List<String> lines = nametag.getFormattedLines();
        if (lines.isEmpty()) {
            original.call(entity, dx, dy, dz);
            return;
        }

        final double lineHeight = this.getTextRenderer().fontHeight * 1.15F * 0.02666667F;
        ApolloNametagRenderState.nametag = nametag;
        try {
            double offset = 0.0;
            for (int i = lines.size() - 1; i >= 0; i--) {
                ApolloNametagRenderState.line = lines.get(i);
                ApolloNametagRenderState.bottomLine = i == lines.size() - 1;
                ApolloNametagRenderState.scoreShown = false;
                ApolloNametagRenderState.bodyRan = false;
                original.call(entity, dx, dy + offset, dz);
                if (!ApolloNametagRenderState.bodyRan) {
                    break;
                }
                offset += ApolloNametagRenderState.scoreShown ? lineHeight * 2.0 : lineHeight;
            }
        } finally {
            ApolloNametagRenderState.nametag = null;
            ApolloNametagRenderState.line = null;
            ApolloNametagRenderState.bottomLine = false;
            ApolloNametagRenderState.scoreShown = false;
            ApolloNametagRenderState.bodyRan = false;
        }
    }

    @ModifyExpressionValue(method = "renderNameTag(Lnet/minecraft/entity/living/LivingEntity;DDD)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/LivingEntityRenderer;shouldRenderNameTag(Lnet/minecraft/entity/living/LivingEntity;)Z"))
    private boolean overflowanimations$markApolloNametagBody(final boolean shouldRender) {
        ApolloNametagRenderState.bodyRan = true;
        return shouldRender;
    }

    @ModifyExpressionValue(method = "renderNameTag(Lnet/minecraft/entity/living/LivingEntity;DDD)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/text/Text;getFormattedString()Ljava/lang/String;"))
    private String overflowanimations$apolloNametagLine(final String name) {
        return ApolloNametagRenderState.nametag != null ? ApolloNametagRenderState.line : name;
    }

    @ModifyReturnValue(method = "shouldRenderNameTag(Lnet/minecraft/entity/living/LivingEntity;)Z", at = @At("RETURN"))
    private boolean overflowanimations$showApolloNametag(final boolean shouldRender, @Local(argsOnly = true) final LivingEntity entity) {
        final ApolloNametags.Nametag nametag = ApolloNametagRenderState.nametag;
        if (nametag != null && nametag.forcesShown(entity.isInvisibleTo(Minecraft.getInstance().player))) {
            return Minecraft.isDisplayGui() && entity != this.dispatcher.camera;
        }

        return shouldRender;
    }
}
