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

package org.polyfrost.overflowanimations.legacy.hud

import net.minecraft.client.Minecraft
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.GuiElement
import net.minecraft.client.render.Window
import net.minecraft.core.BlockPos
import net.minecraft.util.Mth
import net.minecraft.world.level.LightLayer
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import java.lang.String.format
import java.util.regex.Pattern

object LegacyDebugScreen {
    private val FACINGS = arrayOf("SOUTH", "WEST", "NORTH", "EAST")
    private const val WHITE = 16777215
    private const val GRAY = 14737632

    private val CHUNK_UPDATES = Pattern.compile(" \\((\\d+) chunk updates?\\).*")

    @JvmStatic
    fun drawGameInfo(minecraft: Minecraft, textRenderer: Font) {
        val fps = CHUNK_UPDATES.matcher(minecraft.fpsDebugInfo).replaceFirst(", $1 chunk updates")
        draw(textRenderer, "Minecraft 1.8.9 ($fps)", 2, 2, WHITE)
        draw(textRenderer, minecraft.levelRenderer.chunkDebugInfo, 2, 12, WHITE)
        draw(textRenderer, minecraft.levelRenderer.entityDebugInfo, 2, 22, WHITE)
        draw(textRenderer, "P: ${minecraft.particleEngine.debugInfo}. T: ${minecraft.level.debugInfo}", 2, 32, WHITE)
        draw(textRenderer, minecraft.level.chunkSourceDebugInfo, 2, 42, WHITE)

        val player = minecraft.player
        if (player.isReducedDebugInfo || minecraft.options.reducedDebugInfo) {
            return
        }

        val eyeY = player.y + player.eyeHeight
        val x = Mth.floor(player.x)
        val y = Mth.floor(eyeY)
        val z = Mth.floor(player.z)
        draw(textRenderer, format("x: %.5f (%d) // c: %d (%d)", player.x, x, x shr 4, x and 15), 2, 64, GRAY)
        draw(textRenderer, format("y: %.3f (feet pos, %.3f eyes pos)", player.boundingBox.minY, eyeY), 2, 72, GRAY)
        draw(textRenderer, format("z: %.5f (%d) // c: %d (%d)", player.z, z, z shr 4, z and 15), 2, 80, GRAY)
        val facing = Mth.floor(player.yRot * 4.0F / 360.0F + 0.5) and 3
        draw(textRenderer, "f: $facing (${FACINGS[facing]}) / ${Mth.wrapDegrees(player.yRot)}", 2, 88, GRAY)
        val pos = BlockPos(x, y, z)
        if (minecraft.level.isChunkLoaded(pos)) {
            val chunk = minecraft.level.getChunk(pos)
            draw(
                textRenderer,
                "lc: ${chunk.highestSectionOffset + 15} b: ${chunk.getBiome(pos, minecraft.level.biomeSource).name} bl: ${chunk.getLight(LightLayer.BLOCK, pos)} sl: ${chunk.getLight(LightLayer.SKY, pos)} rl: ${chunk.getLight(pos, 0)}",
                2,
                96,
                GRAY,
            )
        }
        draw(textRenderer, format("ws: %.3f, fs: %.3f, g: %b, fl: %d", player.abilities.walkSpeed, player.abilities.flySpeed, player.onGround, minecraft.level.getHeight(pos).y), 2, 104, GRAY)
        if (minecraft.gameRenderer != null && minecraft.gameRenderer.hasShader()) {
            draw(textRenderer, format("shader: %s", minecraft.gameRenderer.shader.name), 2, 112, GRAY)
        }
    }

    @JvmStatic
    fun drawSystemInfo(textRenderer: Font, window: Window) {
        val max = Runtime.getRuntime().maxMemory()
        val total = Runtime.getRuntime().totalMemory()
        val used = total - Runtime.getRuntime().freeMemory()
        val usedMemory = "Used memory: ${used * 100L / max}% (${used / 1024L / 1024L}MB) of ${max / 1024L / 1024L}MB"
        val allocatedMemory = "Allocated memory: ${total * 100L / max}% (${total / 1024L / 1024L}MB)"
        draw(textRenderer, usedMemory, window.width - textRenderer.width(usedMemory) - 2, 2, GRAY)
        draw(textRenderer, allocatedMemory, window.width - textRenderer.width(allocatedMemory) - 2, 12, GRAY)
    }

    private fun draw(textRenderer: Font, text: String, x: Int, y: Int, color: Int) {
        val config = OverflowAnimationsConfig.instance().screen
        if (!config.disableDebugHudBackground.isOld) {
            GuiElement.fill(x - 1, y - 1, x + textRenderer.width(text) + 1, y + textRenderer.lineHeight - 1, -1873784752)
        }
        textRenderer.draw(text, x.toFloat(), y.toFloat(), color, config.debugHudTextShadow.isOld)
    }
}
