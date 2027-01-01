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

package org.polyfrost.overflowanimations.util.enums

import org.polyfrost.overflowanimations.handler.config.category.Category.Companion.LEGACY

enum class ChangedIn1_8Setting(override val isOld: Boolean) : LegacyToggle {
    V1_7(true),
    V1_8(false),
    VANILLA(false)
}

enum class ChangedIn1_9Setting(override val isOld: Boolean) : LegacyToggle {
    V1_8(true),
    V1_9(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_11Setting(override val isOld: Boolean) : LegacyToggle {
    V1_10(true),
    V1_11(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_12Setting(override val isOld: Boolean) : LegacyToggle {
    V1_11(true),
    V1_12(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_13Setting(override val isOld: Boolean) : LegacyToggle {
    V1_12(true),
    V1_13(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_13_2Setting(override val isOld: Boolean) : LegacyToggle {
    V1_13_1(true),
    V1_13_2(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_14Setting(override val isOld: Boolean) : LegacyToggle {
    V1_13(true),
    V1_14(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_15Setting(override val isOld: Boolean) : LegacyToggle {
    V1_14(true),
    V1_15(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_16Setting(override val isOld: Boolean) : LegacyToggle {
    V1_15(true),
    V1_16(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_17Setting(override val isOld: Boolean) : LegacyToggle {
    V1_16(true),
    V1_17(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_18Setting(override val isOld: Boolean) : LegacyToggle {
    V1_17(true),
    V1_18(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_19_4Setting(override val isOld: Boolean) : LegacyToggle {
    V1_19_3(true),
    V1_19_4(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_20Setting(override val isOld: Boolean) : LegacyToggle {
    V1_19_4(true),
    V1_20(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_20_2Setting(override val isOld: Boolean) : LegacyToggle {
    V1_20_1(true),
    V1_20_2(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_20_5Setting(override val isOld: Boolean) : LegacyToggle {
    V1_20_4(true),
    V1_20_5(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_21Setting(override val isOld: Boolean) : LegacyToggle {
    V1_20_6(true),
    V1_21(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_21_2Setting(override val isOld: Boolean) : LegacyToggle {
    V1_21_1(true),
    V1_21_2(false),
    VANILLA(LEGACY)
}

enum class ChangedIn1_21_6Setting(override val isOld: Boolean) : LegacyToggle {
    V1_21_5(true),
    V1_21_6(false),
    VANILLA(LEGACY)
}
