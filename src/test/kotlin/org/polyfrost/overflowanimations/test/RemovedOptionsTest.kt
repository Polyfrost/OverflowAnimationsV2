package org.polyfrost.overflowanimations.test

import com.google.gson.Gson
import com.google.gson.JsonObject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.polyfrost.overflowanimations.config.RemovedOptions

class RemovedOptionsTest {
    private fun json(text: String): JsonObject = Gson().fromJson(text, JsonObject::class.java)

    private fun saved(name: String, type: String, value: String) =
        """{"$name":{"class":"org.polyfrost.overflowanimations.util.enums.$type","value":"$value"}}"""

    private fun assertMigrates(before: String, after: String) {
        val options = json(before)
        assertTrue(RemovedOptions.migrate(options))
        assertEquals(json(after), options)
        assertFalse(RemovedOptions.migrate(options))
    }

    @Test
    fun `removed values are replaced`() {
        assertMigrates(saved("droppedItems2D", "DroppedItemsSetting", "MODEL_FACING_CAMERA"), saved("droppedItems2D", "DroppedItemsSetting", "MODEL"))
        assertMigrates(saved("tabListStyle", "TabListSetting", "NO_HEADS"), saved("tabListStyle", "TabListSetting", "V1_8"))
        assertMigrates(saved("damageTintStyle", "DamageTintSetting", "V1_8_ORANGE_MARSHALL"), saved("damageTintStyle", "DamageTintSetting", "VANILLA"))
    }

    @Test
    fun `plain values from the YACL config are replaced`() {
        assertMigrates("""{"tab_list_style":"NO_HEADS"}""", """{"tab_list_style":"V1_8"}""")
    }

    @Test
    fun `options whose enum was deleted are dropped`() {
        assertMigrates(saved("damageTintHeldItems", "DamageTintHeldItemsSetting", "OFF"), "{}")
    }

    @Test
    fun `other options are kept`() {
        val options = """{"itemScaleX":0.7,"fastGrass":true,"droppedItems2D":{"class":"DroppedItemsSetting","value":"FLAT"},"title":null}"""
        val root = json(options)
        assertFalse(RemovedOptions.migrate(root))
        assertEquals(json(options), root)
    }
}
