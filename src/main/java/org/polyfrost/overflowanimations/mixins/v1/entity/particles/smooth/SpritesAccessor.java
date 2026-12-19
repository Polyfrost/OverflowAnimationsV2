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

package org.polyfrost.overflowanimations.mixins.v1.entity.particles.smooth;

//? if >=26.1 {
import net.minecraft.client.particle.AttackSweepParticle;
import net.minecraft.client.particle.BaseAshSmokeParticle;
import net.minecraft.client.particle.BubblePopParticle;
import net.minecraft.client.particle.DragonBreathParticle;
import net.minecraft.client.particle.DustParticleBase;
import net.minecraft.client.particle.ExplodeParticle;
import net.minecraft.client.particle.FallingDustParticle;
import net.minecraft.client.particle.GlowParticle;
import net.minecraft.client.particle.GustParticle;
import net.minecraft.client.particle.HugeExplosionParticle;
import net.minecraft.client.particle.PlayerCloudParticle;
import net.minecraft.client.particle.SculkChargeParticle;
import net.minecraft.client.particle.SculkChargePopParticle;
import net.minecraft.client.particle.SimpleAnimatedParticle;
import net.minecraft.client.particle.SnowflakeParticle;
import net.minecraft.client.particle.SpellParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TrialSpawnerDetectionParticle;
import net.minecraft.client.particle.WakeParticle;
//?}
//? if >=26.3
import net.minecraft.client.particle.EmissiveRisingParticle;
//? if >=26.2
import net.minecraft.client.particle.GeyserPlumeParticle;
//? if >=26.1 <26.3
//import net.minecraft.client.particle.SoulParticle;
//? if >=26.1 {
import org.polyfrost.lint.annotations.AllowInjector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
//?}

//? if >=26.1 {
@Mixin({
        AttackSweepParticle.class,
        BaseAshSmokeParticle.class,
        BubblePopParticle.class,
        DragonBreathParticle.class,
        DustParticleBase.class,
//?}
        //? if >=26.3 {
        EmissiveRisingParticle.class,
        //?}
        //? if >=26.1 {
        ExplodeParticle.class,
        FallingDustParticle.class,
        //?}
        //? if >=26.2 {
        GeyserPlumeParticle.class,
        //?}
        //? if >=26.1 {
        GlowParticle.class,
        GustParticle.class,
        HugeExplosionParticle.class,
        PlayerCloudParticle.class,
        SculkChargeParticle.class,
        SculkChargePopParticle.class,
        SimpleAnimatedParticle.class,
        SnowflakeParticle.class,
        //?}
        //? if >=26.1 <26.3 {
        /*SoulParticle.class,
        *///?}
        //? if >=26.1 {
        SpellParticle.class,
        TrialSpawnerDetectionParticle.class,
        WakeParticle.class
})
public interface SpritesAccessor {
    @AllowInjector.VanillaAccessor(reason = "One interface reads the same field on every animated particle class")
    @Accessor("sprites")
    SpriteSet overflowanimations$sprites();
}
        //?}
