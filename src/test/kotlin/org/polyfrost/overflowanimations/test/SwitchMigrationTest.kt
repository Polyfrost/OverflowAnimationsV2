package org.polyfrost.overflowanimations.test

import com.google.gson.Gson
import com.google.gson.JsonObject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.polyfrost.overflowanimations.config.SwitchMigration
import org.polyfrost.overflowanimations.config.category.FixesConfigCategory
import org.polyfrost.overflowanimations.config.category.ItemsConfigCategory
import org.polyfrost.overflowanimations.config.category.OtherConfigCategory
import org.polyfrost.overflowanimations.handler.config.category.Category.Companion.LEGACY

class SwitchMigrationTest {
    private val categories = listOf(ItemsConfigCategory(), OtherConfigCategory(), FixesConfigCategory())

    private fun migrated(name: String, on: Boolean): String {
        val options = JsonObject().apply { addProperty(name, on) }
        assertTrue(SwitchMigration.migrate(options, categories))
        assertFalse(SwitchMigration.migrate(options, categories))
        return options.getAsJsonObject(name).get("value").asString
    }

    @Test
    fun `switches keep their behavior`() {
        assertEquals("V1_7", migrated("itemFramed2D", true))
        assertEquals("VANILLA", migrated("itemFramed2D", false))
        assertEquals("V1_19_3", migrated("maxGlintProperties", true))
        assertEquals(if (LEGACY) "V1_19_4" else "VANILLA", migrated("maxGlintProperties", false))
        assertEquals("V1_14", migrated("fireballModel", true))
        assertEquals(if (LEGACY) "VANILLA" else "V1_13", migrated("fireballModel", false))
    }

    @Test
    fun `other options are kept`() {
        val text = """{"configVersion":16,"modEnabled":true,"itemGlint":{"class":"ItemGlintSetting","value":"V1_8"}}"""
        val options = Gson().fromJson(text, JsonObject::class.java)
        assertFalse(SwitchMigration.migrate(options, categories))
        assertEquals(Gson().fromJson(text, JsonObject::class.java), options)
    }
}
