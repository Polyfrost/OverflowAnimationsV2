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

package org.polyfrost.overflowanimations.legacy.model

import net.minecraft.client.render.model.block.BakedModel
import net.minecraft.client.resource.model.BlockModel
import net.minecraft.client.resource.model.ModelIdentifier
import net.minecraft.client.resource.model.ModelTransformations
import net.minecraft.client.resource.pack.ResourcePack
import net.minecraft.resources.ResourceLocation
import net.minecraft.util.registry.MappedRegistry
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.util.enums.FirstPersonItemPositionsSetting
import org.polyfrost.overflowanimations.util.enums.ThirdPersonItemPositionsSetting
import java.io.IOException
import java.io.InputStreamReader
import java.util.IdentityHashMap

object ItemTransformOverrides {
    private var vanillaTransforms = IdentityHashMap<BakedModel, ModelTransformations>()

    @JvmStatic
    fun usesLegacyFirstPerson(model: BakedModel): Boolean {
        val items = OverflowAnimationsConfig.instance().items
        return items.firstPersonItemPositions.isOld &&
            !(items.firstPersonItemPositions == FirstPersonItemPositionsSetting.AUTO && isOverridden(model, ModelTransformations.Type.FIRST_PERSON))
    }

    fun usesLegacyThirdPerson(model: BakedModel): Boolean {
        val items = OverflowAnimationsConfig.instance().items
        return items.thirdPersonItemPositions.isOld &&
            !(items.thirdPersonItemPositions == ThirdPersonItemPositionsSetting.AUTO && isOverridden(model, ModelTransformations.Type.THIRD_PERSON))
    }

    private fun isOverridden(model: BakedModel, type: ModelTransformations.Type): Boolean {
        val vanilla = vanillaTransforms[model]
        return vanilla != null && vanilla.get(type) != model.transformations.get(type)
    }

    @JvmStatic
    fun load(models: MappedRegistry<ModelIdentifier, BakedModel>, defaultPack: ResourcePack) {
        val loaded = IdentityHashMap<BakedModel, ModelTransformations>()
        for (id in models.keySet()) {
            if (id.variant != "inventory") {
                continue
            }
            val location = ResourceLocation(id.namespace, "models/item/${id.path}.json")
            try {
                InputStreamReader(defaultPack.getResource(location), Charsets.UTF_8).use { reader ->
                    loaded[models.get(id)] = BlockModel.fromJson(reader).transformations
                }
            } catch (_: IOException) {
                // vanilla has no item model for this id, so it has no transforms to compare against
            }
        }
        vanillaTransforms = loaded
    }
}
