package org.polyfrost.overflowanimations.test

//? if > 1.8.9 {
import io.netty.buffer.Unpooled
import net.minecraft.network.FriendlyByteBuf
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.polyfrost.overflowanimations.handler.networking.payloads.SetServerFeaturesPayload
import org.polyfrost.overflowanimations.handler.server_features.ServerFeatures

class ServerFeaturesTest {
    @Test
    fun `feature ids never change`() {
        assertEquals(
            listOf(
                "all", "miss_penalty", "left_click_item_usage", "mining_item_usage", "hide_rod_bobber", "pick_inflation",
                "old_sneak_height", "clientside_entities", "disable_sprint_item_use", "disable_sprint_sneaking"
            ),
            (0..<ServerFeatures.totalFeatures()).map { ServerFeatures.byRawId(it)?.identifier?.path }
        )
    }

    @Test
    fun `payload survives a round trip`() {
        val features = setOf(ServerFeatures.MISS_PENALTY, ServerFeatures.FIX_SPRINT_SNEAKING)
        val buffer = FriendlyByteBuf(Unpooled.buffer())
        SetServerFeaturesPayload.FEATURE_SET_CODEC.encode(buffer, features)
        assertEquals(2, buffer.readableBytes())
        assertEquals(features, SetServerFeaturesPayload.FEATURE_SET_CODEC.decode(buffer))
    }
}
//?}
