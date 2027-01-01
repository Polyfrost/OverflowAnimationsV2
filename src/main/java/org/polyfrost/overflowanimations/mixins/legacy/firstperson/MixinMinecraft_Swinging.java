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

package org.polyfrost.overflowanimations.mixins.legacy.firstperson;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import net.minecraft.world.level.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.Nullable;
import org.polyfrost.overflowanimations.OverflowAnimations;
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory;
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig;
import org.polyfrost.overflowanimations.legacy.firstperson.LegacyFirstPerson;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft_Swinging {
    @Shadow
    public LocalPlayer player;

    @Shadow
    public ClientLevel level;

    @Shadow
    public @Nullable HitResult hitResult;

    @Shadow
    public ParticleEngine particleEngine;

    @Shadow
    public MultiPlayerGameMode gameMode;

    @Shadow
    public GameRenderer gameRenderer;

    @Shadow
    private int missTime;

    // items, materials and generator types are singletons, so identity is their equality
    @SuppressWarnings("ReferenceEquality")
    @Unique
    private @Nullable Block overflowanimations$targetedBlock() {
        if (this.hitResult == null || this.hitResult.type != HitResult.Type.BLOCK) {
            return null;
        }
        final Block block = this.level.getBlockState(this.hitResult.getPos()).getBlock();
        return block.getMaterial() == Material.AIR ? null : block;
    }

    @Inject(method = "continueAttack", at = @At("HEAD"))
    private void overflowanimations$usageSwinging(final boolean holdingAttack, final CallbackInfo ci) {
        final ItemsConfigCategory items = LegacyFirstPerson.items();
        if (!OverflowAnimations.isEnabled() || !items.punchingDuringUsage.isOld() || !holdingAttack || this.missTime > 0 || !this.player.hasItemInUse()) {
            return;
        }
        final HitResult hitResult = this.hitResult;
        if (hitResult == null || this.overflowanimations$targetedBlock() == null) {
            return;
        }
        if (items.punchingDuringUsageParticles.isOld()) {
            this.particleEngine.addBlockMiningParticles(hitResult.getPos(), hitResult.face);
        }
        LegacyFirstPerson.fakeSwing(this.player);
    }

    @Inject(method = "startAttack", at = @At("HEAD"))
    private void overflowanimations$fakeMissPenaltySwing(final CallbackInfo ci) {
        final HitResult hitResult = this.hitResult;
        if (!OverflowAnimations.isEnabled() || !LegacyFirstPerson.items().fakeMissPenaltySwing.isOld() || this.missTime <= 0 || this.missTime > 10 || hitResult == null || !this.gameMode.hasAttackCooldown()) {
            return;
        }
        if (hitResult.type == HitResult.Type.BLOCK && this.overflowanimations$targetedBlock() == null) {
            return;
        }
        LegacyFirstPerson.fakeSwing(this.player);
    }

    @ModifyExpressionValue(method = "startUseItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;isMiningBlock()Z"))
    private boolean overflowanimations$blockHitWhileMining(final boolean original) {
        return original && (!OverflowAnimations.isEnabled() || !LegacyFirstPerson.items().blockHitWhileMining.isOld());
    }

    @Inject(method = "startUseItem", at = @At("HEAD"))
    private void overflowanimations$captureUsing(final CallbackInfo ci, @Share("wasUsing") final LocalBooleanRef wasUsing) {
        wasUsing.set(this.player.hasItemInUse());
    }

    @Inject(method = "startUseItem", at = @At("TAIL"))
    private void overflowanimations$itemUseCooldownAnimation(final CallbackInfo ci, @Share("wasUsing") final LocalBooleanRef wasUsing) {
        if (OverflowAnimations.isEnabled() && !OverflowAnimationsConfig.instance().fixes.useEquipAnimation.isLegacy() && !wasUsing.get() && this.player.hasItemInUse()) {
            this.gameRenderer.itemInHandRenderer.onItemUsed();
        }
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;dropItem(Z)Lnet/minecraft/world/entity/item/ItemEntity;"))
    private void overflowanimations$dropItemSwing(final CallbackInfo ci) {
        if (OverflowAnimations.isEnabled() && !LegacyFirstPerson.items().dropSwing.isLegacy() && this.player.getMainHandItem() != null) {
            LegacyFirstPerson.fakeSwing(this.player);
        }
    }
}
