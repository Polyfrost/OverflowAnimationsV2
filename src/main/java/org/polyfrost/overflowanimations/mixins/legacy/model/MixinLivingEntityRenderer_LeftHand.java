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

package org.polyfrost.overflowanimations.mixins.legacy.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.living.LivingEntity;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.legacy.firstperson.LegacyFirstPerson;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRenderer_LeftHand {
    private static final String RENDER = "render(Lnet/minecraft/entity/living/LivingEntity;DDDFF)V";

    @Inject(method = RENDER, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/LivingEntityRenderer;applyScale(Lnet/minecraft/entity/living/LivingEntity;F)V", shift = At.Shift.AFTER))
    private void overflowanimations$startLeftHandPose(final LivingEntity entity, final double x, final double y, final double z, final float yaw, final float tickDelta, final CallbackInfo ci) {
        LegacyFirstPerson.mirroringPlayerPose = OverflowAnimations.isEnabled() && LegacyFirstPerson.items().leftHanded && entity == Minecraft.getInstance().player;
    }

    @Inject(method = RENDER, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/platform/GlStateManager;enableCull()V"))
    private void overflowanimations$endLeftHandPose(final LivingEntity entity, final double x, final double y, final double z, final float yaw, final float tickDelta, final CallbackInfo ci) {
        LegacyFirstPerson.mirroringPlayerPose = false;
    }
}
