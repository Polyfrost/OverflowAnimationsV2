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

package org.polyfrost.overflowanimations.config

import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonPrimitive

internal object RemovedOptions {
    private val REPLACED_VALUES = mapOf(
        "MODEL_FACING_CAMERA" to "MODEL",
        "NO_HEADS" to "V1_8",
        "V1_8_ORANGE_MARSHALL" to "VANILLA",
    )

    fun migrate(options: JsonObject): Boolean {
        var changed = options.remove("damageTintHeldItems") != null
        for (option in options.entrySet()) {
            val saved = option.value
            // OneConfig saves an enum as its class and value, the YACL config only as its value
            val value = if (saved is JsonObject) saved.get("value") else saved
            val replacement = REPLACED_VALUES[string(value)] ?: continue
            if (saved is JsonObject) saved.addProperty("value", replacement) else option.setValue(JsonPrimitive(replacement))
            changed = true
        }
        return changed
    }

    private fun string(element: JsonElement?): String? = (element as? JsonPrimitive)?.takeIf { it.isString }?.asString
}
