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

package org.polyfrost.overflowanimations.handler.networking

import com.google.gson.JsonElement
import com.google.gson.JsonObject
//? if >1.8.9 {
import com.google.gson.JsonParser
import com.mojang.serialization.DynamicOps
import com.mojang.serialization.JsonOps
import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.ComponentSerialization
//?} else {
/*import net.minecraft.text.Text
*///?}
import java.lang.Long as JavaLong
import java.util.UUID

object ApolloNametags {
    private const val OVERRIDE_MESSAGE = "/lunarclient.apollo.nametag.v1.OverrideNametagMessage"
    private const val RESET_MESSAGE = "/lunarclient.apollo.nametag.v1.ResetNametagMessage"
    private const val RESET_ALL_MESSAGE = "/lunarclient.apollo.nametag.v1.ResetNametagsMessage"
    private val VISIBILITIES = listOf("NAMETAG_VISIBILITY_OVERRIDE_UNSPECIFIED", "NAMETAG_VISIBILITY_OVERRIDE_NONE", "NAMETAG_VISIBILITY_OVERRIDE_SHOWN", "NAMETAG_VISIBILITY_OVERRIDE_HIDDEN")

    class Nametag(val lines: List<String>, private val visibility: Int) {
        val shown get() = visibility == 2
        val hidden get() = visibility == 3

        fun forcesShown(invisibleToViewer: Boolean) = shown && !invisibleToViewer

        //? if >1.8.9 {
        val components: List<Component> by lazy {
            val ops: DynamicOps<JsonElement> = Minecraft.getInstance().connection?.registryAccess()?.createSerializationContext(JsonOps.INSTANCE) ?: JsonOps.INSTANCE
            lines.mapNotNull { line -> runCatching { ComponentSerialization.CODEC.parse(ops, JsonParser.parseString(line)).result().orElse(null) }.getOrNull() }
        }
        //?} else {
        /*val formattedLines: List<String> by lazy {
            lines.mapNotNull { line -> runCatching { Text.Serializer.fromJson(line)?.formattedString }.getOrNull() }
        }
        *///?}
    }

    private val nametags = hashMapOf<UUID, Nametag>()

    operator fun get(uuid: UUID): Nametag? = nametags[uuid]

    fun reset() = nametags.clear()

    internal fun handle(type: String, message: List<Field>): Boolean {
        when {
            type.endsWith(OVERRIDE_MESSAGE) -> message.messages(1).firstOrNull()?.uuid()?.let {
                nametags[it] = Nametag(message.strings(3), message.long(4).toInt())
            }
            type.endsWith(RESET_MESSAGE) -> message.messages(1).firstOrNull()?.uuid()?.let { nametags.remove(it) }
            type.endsWith(RESET_ALL_MESSAGE) -> reset()
            else -> return false
        }
        return true
    }

    fun handleJson(type: String, message: JsonObject): Boolean {
        when {
            type.endsWith(OVERRIDE_MESSAGE) -> message.uuid()?.let { uuid ->
                val lines = message.getAsJsonArray("adventure_json_lines")?.map { it.asString }.orEmpty()
                nametags[uuid] = Nametag(lines, message.get("visibility_override").visibility())
            }
            type.endsWith(RESET_MESSAGE) -> message.uuid()?.let { nametags.remove(it) }
            type.endsWith(RESET_ALL_MESSAGE) -> reset()
            else -> return false
        }
        return true
    }

    private fun List<Field>.uuid() = UUID(long(1), long(2))

    private fun JsonObject.uuid(): UUID? {
        val uuid = getAsJsonObject("player_uuid") ?: return null
        return UUID(JavaLong.parseUnsignedLong(uuid.get("high64").asString), JavaLong.parseUnsignedLong(uuid.get("low64").asString))
    }

    private fun JsonElement?.visibility(): Int {
        val value = this?.takeIf { it.isJsonPrimitive }?.asJsonPrimitive ?: return 0
        return if (value.isNumber) value.asInt else VISIBILITIES.indexOf(value.asString).coerceAtLeast(0)
    }
}
