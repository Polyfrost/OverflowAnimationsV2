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

package org.polyfrost.overflowanimations.mixins.v1.gui.centered_widgets;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.AbstractScrollArea;
import net.minecraft.client.gui.components.AbstractSelectionList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;

@Mixin(AbstractScrollArea.class)
public abstract class MixinAbstractScrollArea_ScrollHandling {
    @WrapOperation(method = "setScrollAmount", at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(DDD)D"))
    private double overflowanimations$allowNegativeScrolling(final double scrollAmount, final double min, final double max, final Operation<Double> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.centerScrollableListWidgets.isOld() && (Object) this instanceof AbstractSelectionList<?> abstractSelectionList) {
            int maxScrollY = (int) max;
            if (maxScrollY < 0) {
                maxScrollY = abstractSelectionList.centerListVertically ? maxScrollY / 2 : 0;
            }

            return Math.min(Math.max(min, scrollAmount), maxScrollY);
        } else {
            return original.call(scrollAmount, min, max);
        }
    }

    @WrapOperation(method = "maxScrollAmount", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(II)I"))
    public int overflowanimations$modifyMaxScroll(final int left, final int right, final Operation<Integer> original) {
        if (OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().screen.centerScrollableListWidgets.isOld() && (Object) this instanceof AbstractSelectionList<?>) {
            return right;
        } else {
            return original.call(left, right);
        }
    }
}
