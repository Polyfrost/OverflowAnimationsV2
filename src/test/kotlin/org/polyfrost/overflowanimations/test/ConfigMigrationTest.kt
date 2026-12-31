package org.polyfrost.overflowanimations.test

//? if > 1.8.9 {
import net.fabricmc.loader.impl.FabricLoaderImpl
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.MethodOrderer
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestMethodOrder
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.util.config.PresetVersion
import org.polyfrost.overflowanimations.util.enums.DamageTintSetting
import org.polyfrost.overflowanimations.util.enums.InventoryEffectsSetting
import org.polyfrost.overflowanimations.util.enums.UnsneakSetting
import java.lang.reflect.Modifier
import java.nio.file.Files
import java.nio.file.Path

@TestMethodOrder(MethodOrderer.OrderAnnotation::class)
class ConfigMigrationTest {
    companion object {
        @JvmStatic
        @BeforeAll
        fun loadLegacyConfig() {
            val directory = Path.of("config")
            Files.createDirectories(directory)
            Files.deleteIfExists(directory.resolve("overflowanimations.json"))
            FabricLoaderImpl::class.java.getDeclaredField("configDir").apply { isAccessible = true }.set(FabricLoaderImpl.INSTANCE, directory)
            Files.writeString(
                directory.resolve("animatium3.json"),
                """{
                    "movement":{"longer_unsneak":"LONG"},
                    "items":{"item_pickup_position":true,"fake_miss_penalty_swing":false},
                    "screen":{"inventory_effects":"V1_8"},
                    "other":{"damage_tint_style":"V1_7"}
                }"""
            )
            OverflowAnimationsConfig.load()
        }
    }

    @Test
    @Order(1)
    fun `an imported config keeps its choices`() {
        val config = OverflowAnimationsConfig.instance()
        assertEquals(UnsneakSetting.LONG, config.movement.longerUnsneak)
        assertEquals(true, config.items.itemPickupPosition)
        assertEquals(false, config.items.fakeMissPenaltySwing)
        assertEquals(InventoryEffectsSetting.V1_8, config.screen.inventoryEffects)
        assertEquals(DamageTintSetting.V1_7, config.other.damageTintStyle)
    }

    @Test
    @Order(2)
    fun `presets set every option`() {
        val legacyOnly = setOf("itemDrops2DColors", "legacyProjectiles", "fireballModel", "blockHitWhileMining", "potionColors", "legacyDebugScreen")
        val config = OverflowAnimationsConfig.instance()
        val options = listOf(config.movement, config.items, config.screen, config.fixes, config.other).flatMap { category ->
            category.javaClass.fields
                .filter { !Modifier.isStatic(it.modifiers) && !Modifier.isFinal(it.modifiers) && it.name !in legacyOnly }
                .map { category to it }
        }

        fun applyAfter(preset: PresetVersion, last: Boolean): Map<String, Any?> {
            for ((category, field) in options) {
                val values = field.type.enumConstants?.toList() ?: listOf(false, true)
                field.set(category, if (last) values.last() else values.first())
            }
            preset.apply(false)
            return options.associate { (category, field) -> field.name to field.get(category) }
        }

        for (preset in PresetVersion.entries) {
            assertEquals(applyAfter(preset, false), applyAfter(preset, true), preset.name)
        }
    }

    @Test
    @Order(3)
    fun `defaults match the vanilla preset`() {
        PresetVersion.VANILLA.apply(false)
        val config = OverflowAnimationsConfig.instance()
        val legacyOnly = setOf("blockHitWhileMining")
        for (category in listOf(config.movement, config.items, config.screen, config.fixes, config.other)) {
            val defaults = category.javaClass.getConstructor().newInstance()
            for (field in category.javaClass.fields) {
                if (Modifier.isStatic(field.modifiers) || field.name in legacyOnly) continue
                assertEquals(field.get(category), field.get(defaults), field.name)
            }
        }
    }
}
//?}
