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

package org.polyfrost.overflowanimations.mixins.legacy.entity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.entity.FishingBobberRenderer;
import net.minecraft.world.phys.Vec3;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory;
import org.polyfrost.overflowanimations.util.enums.FishingRodVersionSetting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FishingBobberRenderer.class)
public abstract class MixinFishingBobberRenderer_FishingLine {
    @WrapOperation(method = "render(Lnet/minecraft/entity/FishingBobberEntity;DDDFF)V", at = @At(value = "NEW", target = "(DDD)Lnet/minecraft/world/phys/Vec3;"))
    private Vec3 overflowanimations$fishingLinePosition(final double x, final double y, final double z, final Operation<Vec3> original) {
        if (!OverflowAnimations.isEnabled()) {
            return original.call(x, y, z);
        }
        final ItemsConfigCategory items = OverflowAnimationsConfig.instance().items;
        final double baseX, baseY, baseZ;
        if (items.fishingRodVersion == FishingRodVersionSetting.V1_13) {
            final double scale = Minecraft.getInstance().options.fov / 100.0;
            baseX = -0.36 * scale;
            baseY = -0.045 * scale;
            baseZ = 0.4;
        } else if (items.fishingRodVersion == FishingRodVersionSetting.V1_17) {
            final Minecraft minecraft = Minecraft.getInstance();
            final double fov = minecraft.options.fov;
            final double scale = 960.0 / fov;
            final double planeHeight = Math.tan(Math.toRadians(fov) / 2.0) * 0.05;
            final double planeWidth = planeHeight * minecraft.width / Math.max(minecraft.height, 1);
            baseX = -0.525 * planeWidth * scale;
            baseY = -0.1 * planeHeight * scale;
            baseZ = 0.05 * scale;
        } else {
            final double fov = Minecraft.getInstance().options.fov / 110.0;
            baseX = -fov + fov / 2.5 - fov / 8.0 + 0.16;
            baseY = 0.0;
            baseZ = 0.4;
        }

        return original.call(baseX, baseY, baseZ);
    }
}
