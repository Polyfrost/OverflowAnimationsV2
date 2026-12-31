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

package org.polyfrost.overflowanimations.handler.command

import com.mojang.brigadier.Command
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.context.CommandContext
//? if <26.1 {
/*import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager
*///?} else {
import net.fabricmc.fabric.api.client.command.v2.ClientCommands
//?}
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.network.chat.Component
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.handler.command.subcommands.OffSubCommand
import org.polyfrost.overflowanimations.handler.command.subcommands.OnSubCommand
import org.polyfrost.overflowanimations.handler.command.subcommands.PresetsSubCommand
import org.polyfrost.overflowanimations.handler.command.subcommands.ReloadSubCommand
import java.util.Random

class OverflowAnimationsCommand : Command<FabricClientCommandSource> {
    companion object {
        fun create(): LiteralArgumentBuilder<FabricClientCommandSource> {
            //? if <26.1 {
            /*val command = ClientCommandManager.literal("overflowanimations").executes(OverflowAnimationsCommand())
            *///?} else {
            val command = ClientCommands.literal("overflowanimations").executes(OverflowAnimationsCommand())
            //?}
            command.then(subCommand("on", OnSubCommand.UNIT))
            command.then(subCommand("off", OffSubCommand.UNIT))
            command.then(subCommand("reload", ReloadSubCommand.UNIT))
            command.then(subCommand("presets", PresetsSubCommand.UNIT))

            return command
        }

        private fun subCommand(name: String, command: Command<FabricClientCommandSource>) =
            LiteralArgumentBuilder.literal<FabricClientCommandSource>(name).executes(command)
    }

    override fun run(context: CommandContext<FabricClientCommandSource>): Int {
        val source = context.getSource()
        source.sendFeedback(Component.literal("Opening config menu...").withColor(Random().nextInt(0xFFFFFF)))

        source.client.schedule { OverflowAnimationsConfig.openScreen() }

        return Command.SINGLE_SUCCESS
    }
}
