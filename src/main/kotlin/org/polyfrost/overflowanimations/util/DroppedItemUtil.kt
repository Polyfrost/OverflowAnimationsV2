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

package org.polyfrost.overflowanimations.util

import kotlin.math.PI
import kotlin.math.sin

// twice the gap vanilla leaves between the copies of a flat stack
private const val DEPTH_SPREAD = 0.09375F
private const val BOB_HEIGHT = 0.1F

/**
 * How far to move a dropped item toward the camera. Items facing the camera are all parallel, so stacks in the same
 * spot would z-fight. [bobOffset] is random per entity and never changes, which keeps their order stable.
 *
 * [pitch] is the tilt in degrees. A tilted item gets closer and further as it bobs, so that part is taken out.
 */
fun facingCameraDepth(bobOffset: Float, ageInTicks: Float, pitch: Float): Float {
    val spread = (bobOffset / (2.0F * PI.toFloat()) - 0.5F) * DEPTH_SPREAD
    val bob = sin(ageInTicks / 10.0F + bobOffset) * BOB_HEIGHT
    return spread - bob * sin(pitch * PI.toFloat() / 180.0F)
}
