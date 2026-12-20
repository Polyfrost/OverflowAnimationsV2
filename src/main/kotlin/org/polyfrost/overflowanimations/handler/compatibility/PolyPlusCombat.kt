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

package org.polyfrost.overflowanimations.handler.compatibility

import net.fabricmc.loader.api.FabricLoader
import java.lang.invoke.MethodHandle
import java.lang.invoke.MethodHandles

/** Combat options a server turned on through PolyPlus, from Apollo's combat module or OneClient's server API. */
object PolyPlusCombat {
    // Keyed by Apollo's combat option names; older PolyPlus builds have no CombatBindings.
    private val flags: Map<String, MethodHandle> = runCatching {
        if (!FabricLoader.getInstance().isModLoaded("polyplus")) return@runCatching emptyMap()
        val bindings = Class.forName("org.polyfrost.polyplus.server.bindings.CombatBindings")
        mapOf(
            "disable-miss-penalty" to "disableMissPenalty",
            "disable-block-miss-penalty" to "disableBlockMissPenalty",
            "allow-dig-and-use" to "allowDigAndUse",
        ).mapValues { (_, field) -> MethodHandles.publicLookup().findStaticGetter(bindings, field, Boolean::class.javaPrimitiveType) }
    }.getOrDefault(emptyMap())

    @JvmField
    val AVAILABLE = flags.isNotEmpty()

    fun isOn(option: String?) = flags[option]?.invoke() as? Boolean ?: false
}
