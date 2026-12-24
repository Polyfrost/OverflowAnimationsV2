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

package org.polyfrost.overflowanimations.mixins.v1.entity.armor_hurt;

//? if >=26.3 {
import com.mojang.renderpearl.api.commands.RenderPass;
import com.moulberry.mixinconstraints.annotations.IfModAbsent;
import net.minecraft.client.renderer.feature.FeatureFrameContext;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import org.polyfrost.overflowanimations.handler.rendering.pipeline.HurtArmorDraws;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@IfModAbsent("ichor")
@Mixin(FeatureRenderDispatcher.PreparedFrame.class)
public abstract class MixinFeatureRenderDispatcher_PreparedFrame_HurtArmorDraws {
    @Shadow
    private FeatureFrameContext context;

    // The tint goes over trims and glint, which are all drawn by the end of the solid pass
    @Inject(method = "executeSolid", at = @At("TAIL"))
    private void overflowanimations$drawHurtOverlays(final RenderPass renderPass, final CallbackInfo ci) {
        ((HurtArmorDraws) this.context.stagedVertexBuffer()).overflowanimations$drawHurtOverlays(renderPass);
    }
}
//?}
