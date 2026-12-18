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
import com.google.gson.JsonPrimitive
import java.lang.Long as JavaLong
import java.nio.ByteBuffer

internal class Field(val number: Int, val value: Long = 0, val bytes: ByteBuffer? = null)

internal fun List<Field>.string(number: Int) =
    firstOrNull { it.number == number }?.bytes?.let { Charsets.UTF_8.decode(it.duplicate()).toString() }

internal fun List<Field>.bool(number: Int) = any { it.number == number && it.value != 0L }

internal fun List<Field>.messages(number: Int) = filter { it.number == number }.mapNotNull { it.bytes?.duplicate()?.fields() }

private fun ByteBuffer.skip(length: Int) {
    position(position() + length)
}

private fun ByteBuffer.varint(): Long {
    var result = 0L
    for (shift in 0..63 step 7) {
        val byte = get().toInt()
        result = result or ((byte and 0x7F).toLong() shl shift)
        if (byte >= 0) return result
    }
    error("Varint too long")
}

internal fun ByteBuffer.fields(): List<Field> = buildList {
    while (hasRemaining()) {
        val tag = varint().toInt()
        val number = tag ushr 3
        when (tag and 7) {
            0 -> add(Field(number, value = varint()))
            1 -> add(Field(number, value = JavaLong.reverseBytes(getLong())))
            2 -> {
                val length = varint().toInt()
                add(Field(number, bytes = slice(position(), length)))
                skip(length)
            }
            5 -> skip(4)
            else -> error("Unknown wire type in tag $tag")
        }
    }
}

internal fun List<Field>.long(number: Int) = firstOrNull { it.number == number }?.value ?: 0L

internal fun List<Field>.strings(number: Int) =
    filter { it.number == number }.mapNotNull { field -> field.bytes?.let { Charsets.UTF_8.decode(it.duplicate()).toString() } }

internal fun JsonElement?.bool() = (this as? JsonPrimitive)?.takeIf { it.isBoolean }?.asBoolean
