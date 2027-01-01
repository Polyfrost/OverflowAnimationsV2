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
import org.polyfrost.overflowanimations.util.enums.LegacyToggle
import java.lang.reflect.Field

internal object SwitchMigration {
    // the only switch that turned on the newer version's behavior
    private const val INVERTED_OPTION = "fireballModel"

    fun migrate(options: JsonObject, categories: Collection<Any>): Boolean {
        var changed = false
        for (field in categories.flatMap { it.javaClass.fields.asList() }) {
            val value = replacement(field, options.get(field.name)) ?: continue
            options.add(field.name, JsonObject().apply {
                addProperty("class", field.type.name)
                addProperty("value", value.name)
            })
            changed = true
        }
        return changed
    }

    fun replacement(field: Field, saved: JsonElement?): Enum<*>? {
        if (saved !is JsonPrimitive || !saved.isBoolean || !LegacyToggle::class.java.isAssignableFrom(field.type)) return null
        val old = saved.asBoolean != (field.name == INVERTED_OPTION)
        val values = field.type.enumConstants.filter { (it as LegacyToggle).isOld == old }
        return (values.find { (it as Enum<*>).name == "VANILLA" && !saved.asBoolean } ?: values.first()) as Enum<*>
    }
}
