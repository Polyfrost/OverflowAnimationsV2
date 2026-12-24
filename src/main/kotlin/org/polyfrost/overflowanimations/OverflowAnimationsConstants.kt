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

package org.polyfrost.overflowanimations

//? if >=1.21.5
import net.fabricmc.fabric.api.client.model.loading.v1.ExtraModelKey
//? if >=1.21.5 <26.1 {
/*import net.minecraft.client.renderer.block.model.BlockStateModel
*///?} elif >=26.1 {
import net.minecraft.client.renderer.block.dispatch.BlockStateModel
//?}
//? if >1.8.9
import org.polyfrost.overflowanimations.handler.networking.payloads.InfoPayload
//? if >1.8.9
import org.polyfrost.overflowanimations.util.version.Version
//? if >1.8.9
import net.fabricmc.loader.api.FabricLoader
import java.util.Optional
import java.util.Properties

object OverflowAnimationsConstants {
    const val MOD_ID = "overflowanimations"

    // polyfrost-gradle marks beta builds for testers in this file
    @JvmField
    val IS_DEVELOPMENT = OverflowAnimationsConstants::class.java.getResourceAsStream("/$MOD_ID-build.properties")
        ?.use { Properties().apply { load(it) }.getProperty("beta").toBoolean() } ?: false

    //? if >1.8.9 {
    private val FULL_VERSION: String by lazy {
        FabricLoader.getInstance().getModContainer(MOD_ID).orElseThrow().metadata.version.friendlyString
    }

    val VERSION: Version by lazy { Version.parse(FULL_VERSION.substringBefore('-')) ?: Version.BOGUS }
    //?}

    //? if >1.8.9 {
    @JvmField
    val FAST_GRASS_MODEL_LOCATION = OverflowAnimations.location("block/fast_grass_block")

    @JvmField
    val FAST_GRASS_MODEL_KEY: ExtraModelKey<BlockStateModel> =
        ExtraModelKey.create(FAST_GRASS_MODEL_LOCATION::toString)

    val INFO_PAYLOAD by lazy { InfoPayload(VERSION, if (IS_DEVELOPMENT) Optional.of(FULL_VERSION) else Optional.empty()) }
    //?}
}
