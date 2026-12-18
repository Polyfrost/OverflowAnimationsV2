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

import net.minecraft.client.render.model.ModelPart;
import net.minecraft.client.render.model.entity.HumanoidModel;
import net.minecraft.entity.Entity;
import org.polyfrost.overflowanimations.legacy.firstperson.LegacyFirstPerson;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidModel.class)
public abstract class MixinHumanoidModel_LeftHand {
    @Shadow public ModelPart head;
    @Shadow public ModelPart hat;
    @Shadow public ModelPart body;
    @Shadow public ModelPart rightArm;
    @Shadow public ModelPart leftArm;
    @Shadow public ModelPart rightLeg;
    @Shadow public ModelPart leftLeg;

    @ModifyVariable(method = "setupAnimation", at = @At("HEAD"), argsOnly = true, ordinal = 3)
    private float overflowanimations$mirrorHeadYawInput(final float headYaw) {
        return LegacyFirstPerson.mirroringPlayerPose ? -headYaw : headYaw;
    }

    @Inject(method = "setupAnimation", at = @At("TAIL"))
    private void overflowanimations$mirrorPose(final float limbAngle, final float limbDistance, final float age, final float headYaw, final float headPitch, final float scale, final Entity entity, final CallbackInfo ci) {
        if (!LegacyFirstPerson.mirroringPlayerPose) return;
        overflowanimations$reflect(head);
        overflowanimations$reflect(hat);
        overflowanimations$reflect(body);
        overflowanimations$swap(rightArm, leftArm);
        overflowanimations$swap(rightLeg, leftLeg);
    }

    private static void overflowanimations$reflect(final ModelPart part) {
        part.x = -part.x;
        part.rotationY = -part.rotationY;
        part.rotationZ = -part.rotationZ;
    }

    private static void overflowanimations$swap(final ModelPart right, final ModelPart left) {
        final float x = right.x, y = right.y, z = right.z;
        final float pitch = right.rotationX, yaw = right.rotationY, roll = right.rotationZ;
        right.x = -left.x;
        right.y = left.y;
        right.z = left.z;
        right.rotationX = left.rotationX;
        right.rotationY = -left.rotationY;
        right.rotationZ = -left.rotationZ;
        left.x = -x;
        left.y = y;
        left.z = z;
        left.rotationX = pitch;
        left.rotationY = -yaw;
        left.rotationZ = -roll;
    }
}
