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

package org.polyfrost.overflowanimations.handler.rendering.pipeline

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.minecraft.resources.Identifier
import net.minecraft.server.packs.resources.ResourceManager
import net.minecraft.server.packs.resources.ResourceManagerReloadListener
import org.polyfrost.overflowanimations.handler.compatibility.IrisUtil

object ArmorShaderOverride : ResourceManagerReloadListener {
    private val ARMOR_SHADERS = listOf("shaders/core/entity.vsh", "shaders/core/entity.fsh").map(Identifier::withDefaultNamespace)

    private var overridden = false
    private var shaderPackInUse = false

    @JvmField
    var isDrawingGui = false

    init {
        ClientTickEvents.END_CLIENT_TICK.register { shaderPackInUse = IrisUtil.isShaderPackInUse() }
    }

    /**
     * Iris shader packs replace the entity shader and vertex format in the world, but not for entities drawn in a GUI.
     */
    @JvmStatic
    val isOverridden get() = overridden && (isDrawingGui || !shaderPackInUse)

    override fun onResourceManagerReload(resourceManager: ResourceManager) {
        overridden = ARMOR_SHADERS.any { shader ->
            resourceManager.getResource(shader).map { it.sourcePackId() != "vanilla" }.orElse(false)
        }
    }
}
