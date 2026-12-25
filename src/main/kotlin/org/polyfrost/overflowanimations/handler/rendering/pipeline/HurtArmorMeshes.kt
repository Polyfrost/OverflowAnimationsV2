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

//? if 26.1 {
/*import com.mojang.blaze3d.vertex.ByteBufferBuilder
import com.mojang.blaze3d.vertex.MeshData
import net.minecraft.client.renderer.rendertype.RenderType
import org.lwjgl.system.MemoryUtil

/^*
 * Copies of the hurt armor meshes drawn in the solid pass. Trims are drawn after them and reuse their GPU buffer, and the tint has to go over both.
 ^/
object HurtArmorMeshes {
    private val buffer = ByteBufferBuilder(RenderType.SMALL_BUFFER_SIZE)
    private val meshes = ArrayList<MeshData>()

    @JvmStatic
    fun add(mesh: MeshData) {
        val vertices = mesh.vertexBuffer()
        val size = vertices.remaining()
        MemoryUtil.memCopy(vertices, MemoryUtil.memByteBuffer(buffer.reserve(size), size))
        meshes += MeshData(checkNotNull(buffer.build()), mesh.drawState())
    }

    @JvmStatic
    fun drawOverlays() {
        meshes.forEach(OverflowAnimationsRenderTypes.SHARED_ARMOR_HURT_OVERLAY::draw)
        meshes.clear()
    }
}
*///?}
