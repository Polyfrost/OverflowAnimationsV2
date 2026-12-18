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

package org.polyfrost.overflowanimations.test

//? if > 1.8.9 {
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import io.netty.buffer.Unpooled
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.resources.Identifier
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.polyfrost.overflowanimations.handler.networking.ApolloCombat
import org.polyfrost.overflowanimations.handler.networking.ApolloNametags
import java.io.ByteArrayOutputStream
import java.lang.Long as JavaLong
import java.util.UUID

class ApolloNametagsTest {
    private companion object {
        const val TYPE_PREFIX = "type.googleapis.com/lunarclient.apollo.nametag.v1."
        val PLAYER: UUID = UUID.fromString("f7c77d99-9f15-4a66-a87d-c4a51ef30d19")
        val LINES = listOf("{\"text\":\"[StaffMode]\",\"color\":\"red\"}", "{\"text\":\"Player\"}")
    }

    private class Proto {
        private val out = ByteArrayOutputStream()

        private fun varint(value: Long) {
            var rest = value
            while (rest and 0x7FL.inv() != 0L) {
                out.write(((rest and 0x7F) or 0x80).toInt())
                rest = rest ushr 7
            }
            out.write(rest.toInt())
        }

        fun varint(number: Int, value: Long) = apply {
            varint((number shl 3).toLong())
            varint(value)
        }

        fun fixed64(number: Int, value: Long) = apply {
            varint((number shl 3 or 1).toLong())
            for (i in 0 until 8) out.write((value ushr (8 * i)).toInt() and 0xFF)
        }

        fun bytes(number: Int, value: ByteArray) = apply {
            varint((number shl 3 or 2).toLong())
            varint(value.size.toLong())
            out.write(value)
        }

        fun string(number: Int, value: String) = bytes(number, value.toByteArray())

        fun build(): ByteArray = out.toByteArray()
    }

    private fun uuid(uuid: UUID) = Proto().fixed64(1, uuid.mostSignificantBits).fixed64(2, uuid.leastSignificantBits).build()

    private fun any(type: String, value: ByteArray) = Proto().string(1, TYPE_PREFIX + type).bytes(2, value).build()

    private fun override(lines: List<String>, visibility: Long = 0): ByteArray {
        val message = Proto().bytes(1, uuid(PLAYER))
        lines.forEach { message.string(3, it) }
        if (visibility != 0L) message.varint(4, visibility)
        return any("OverrideNametagMessage", message.build())
    }

    private fun json(type: String, extra: JsonObject.() -> Unit = {}): ByteArray {
        val uuid = JsonObject()
        uuid.addProperty("high64", JavaLong.toUnsignedString(PLAYER.mostSignificantBits))
        uuid.addProperty("low64", JavaLong.toUnsignedString(PLAYER.leastSignificantBits))
        val message = JsonObject()
        message.addProperty("@type", TYPE_PREFIX + type)
        message.add("player_uuid", uuid)
        message.extra()
        return message.toString().toByteArray()
    }

    private fun tapJson(json: ByteArray) {
        val buf = FriendlyByteBuf(Unpooled.buffer()).writeIdentifier(Identifier.fromNamespaceAndPath("apollo", "json"))
        buf.writeBytes(json)
        ApolloCombat.tap(buf, Runnable::run)
    }

    @BeforeEach
    fun reset() = ApolloCombat.reset()

    @Test
    fun `reads override lines and visibility`() {
        ApolloCombat.handle(override(LINES, visibility = 3))
        val nametag = ApolloNametags[PLAYER]!!
        assertEquals(LINES, nametag.lines)
        assertTrue(nametag.hidden)
    }

    @Test
    fun `shown override does not reveal invisible players`() {
        ApolloCombat.handle(override(LINES, visibility = 2))
        val nametag = ApolloNametags[PLAYER]!!
        assertTrue(nametag.forcesShown(invisibleToViewer = false))
        assertFalse(nametag.forcesShown(invisibleToViewer = true))
    }

    @Test
    fun `reset message removes one override`() {
        ApolloCombat.handle(override(LINES))
        ApolloCombat.handle(any("ResetNametagMessage", Proto().bytes(1, uuid(PLAYER)).build()))
        assertNull(ApolloNametags[PLAYER])
    }

    @Test
    fun `reset all message removes every override`() {
        ApolloCombat.handle(override(LINES))
        ApolloCombat.handle(any("ResetNametagsMessage", ByteArray(0)))
        assertNull(ApolloNametags[PLAYER])
    }

    @Test
    fun `combat reset clears overrides`() {
        ApolloCombat.handle(override(LINES))
        ApolloCombat.reset()
        assertNull(ApolloNametags[PLAYER])
    }

    @Test
    fun `reads json override`() {
        tapJson(json("OverrideNametagMessage") {
            add("adventure_json_lines", JsonArray().apply { LINES.forEach(::add) })
            addProperty("visibility_override", "NAMETAG_VISIBILITY_OVERRIDE_SHOWN")
        })
        val nametag = ApolloNametags[PLAYER]!!
        assertEquals(LINES, nametag.lines)
        assertTrue(nametag.shown)
        tapJson(json("ResetNametagMessage"))
        assertNull(ApolloNametags[PLAYER])
    }
}
//?}
