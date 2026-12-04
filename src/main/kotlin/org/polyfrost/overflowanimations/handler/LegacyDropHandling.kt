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

package org.polyfrost.overflowanimations.handler

import net.minecraft.client.player.LocalPlayer
//? if <1.21.11 {
/*import net.minecraft.Util
*///?} else {
import net.minecraft.util.Util
//?}
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.item.ItemStack
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig

object LegacyDropHandling {
    private class PendingDrop(val inventory: Inventory, val slot: Int, val stack: ItemStack, val count: Int, val deadline: Long)

    private const val FALLBACK_TIMEOUT_MS = 1000L
    private const val MAX_SPAWN_DISTANCE_SQR = 4.0

    private val pending = ArrayDeque<PendingDrop>()

    @JvmStatic
    fun isEnabled() = OverflowAnimations.isEnabled() && OverflowAnimationsConfig.instance().items.legacyDropHandling

    @JvmStatic
    fun deferDrop(player: LocalPlayer, all: Boolean): ItemStack {
        val inventory = player.inventory
        //? if <1.21.5 {
        /*val slot = inventory.selected
        *///?} else {
        val slot = inventory.selectedSlot
        //?}
        val stack = inventory.getItem(slot)
        if (!stack.isEmpty) {
            pending.addLast(PendingDrop(inventory, slot, stack, if (all) stack.count else 1, Util.getMillis() + FALLBACK_TIMEOUT_MS))
        }

        return stack
    }

    @JvmStatic
    fun onEntityData(player: LocalPlayer?, entity: Entity?) {
        if (pending.isEmpty() || player == null || entity !is ItemEntity || entity.distanceToSqr(player.x, player.eyeY, player.z) > MAX_SPAWN_DISTANCE_SQR) {
            return
        }

        val spawned = entity.item
        val iterator = pending.iterator()
        while (iterator.hasNext()) {
            val drop = iterator.next()
            if (drop.inventory === player.inventory && drop.inventory.getItem(drop.slot) === drop.stack && drop.count == spawned.count && ItemStack.isSameItemSameComponents(drop.stack, spawned)) {
                drop.inventory.removeItem(drop.slot, drop.count)
                iterator.remove()
                return
            }
        }
    }

    @JvmStatic
    fun tick(player: LocalPlayer?) {
        if (pending.isEmpty()) {
            return
        }

        val now = Util.getMillis()
        val iterator = pending.iterator()
        while (iterator.hasNext()) {
            val drop = iterator.next()
            if (player == null || drop.inventory !== player.inventory || drop.inventory.getItem(drop.slot) !== drop.stack) {
                iterator.remove()
            } else if (now >= drop.deadline) {
                drop.inventory.removeItem(drop.slot, drop.count)
                iterator.remove()
            }
        }
    }
}
