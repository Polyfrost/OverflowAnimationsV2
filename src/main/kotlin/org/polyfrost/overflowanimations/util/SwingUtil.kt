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

package org.polyfrost.overflowanimations.util

import net.minecraft.client.player.LocalPlayer
//? if <26.3 {
/*import net.minecraft.network.protocol.game.ServerboundSwingPacket
*///?}
import net.minecraft.world.InteractionHand
//? if >=26.3 {
import net.minecraft.world.entity.LivingEntity
//?}
import net.minecraft.world.entity.player.Player
//? if >=26.3 {
import net.minecraft.world.item.component.SwingAnimation
//?}

//? if <26.3 {
/*// Fake Swinging, Doesn't Send A Packet
fun Player.fakeHandSwing(hand: InteractionHand) {
    if (this.isNotSwinging()) {
        this.swingTime = -1
        this.swinging = true
        this.swingingArm = hand
        this.`overflowanimations$lockSwing`(hand)
    }
}

fun Player.isNotSwinging() =
    !this.swinging || this.swingTime >= this.currentSwingDuration / 2 || this.swingTime < 0

// Sends necessary swing packets, without playing the player hand swing animation
fun LocalPlayer.sendSwingPacket(hand: InteractionHand) {
    this.connection.send(ServerboundSwingPacket(hand))
}
*///?} else {
fun swingState(livingEntity: LivingEntity) = livingEntity.swingState

fun activeSwing(livingEntity: LivingEntity) = swingState(livingEntity).currentSwing

fun swingingArm(livingEntity: LivingEntity) = activeSwing(livingEntity)?.hand

// Fake Swinging, Doesn't Send A Packet
fun Player.fakeHandSwing(hand: InteractionHand) {
    val animation = SwingAnimation.DEFAULT
    swingState(this).`overflowanimations$forceSwing`(
        hand,
        animation,
        this.getModifiedSwingDuration(animation)
    )
}

fun LocalPlayer.canStartSwing(): Boolean = swingState(this).`overflowanimations$canStartSwing`()
//?}
