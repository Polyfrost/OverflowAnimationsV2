package org.polyfrost.overflowanimations.test

//? if > 1.8.9 {
import net.minecraft.SharedConstants
import net.minecraft.client.particle.ParticleResources
import net.minecraft.client.particle.SingleQuadParticle
import net.minecraft.client.particle.SpellParticle
import net.minecraft.client.renderer.item.ItemStackRenderState
import net.minecraft.server.Bootstrap
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.item.alchemy.PotionContents
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.polyfrost.overflowanimations.OverflowAnimations
import org.polyfrost.overflowanimations.config.OverflowAnimationsConfig
import org.polyfrost.overflowanimations.util.enums.PotionColorsSetting

class LegacyVisualsTest {
    private val items = OverflowAnimationsConfig.instance().items
    private val wasEnabled = OverflowAnimations.enabled

    @BeforeEach
    fun setUp() {
        SharedConstants.tryDetectVersion()
        Bootstrap.bootStrap()
        OverflowAnimations.enabled = true
    }

    @AfterEach
    fun restore() {
        items.potionColors = PotionColorsSetting.VANILLA
        OverflowAnimations.enabled = wasEnabled
    }

    private fun color(effect: MobEffectInstance) = PotionContents.getColorOptional(listOf(effect)).asInt and 0xFFFFFF

    @Test
    fun `old potion colors only replace effects that changed`() {
        val speed = MobEffectInstance(MobEffects.SPEED)
        val haste = MobEffectInstance(MobEffects.HASTE)
        val vanillaHaste = color(haste)
        assertEquals(0x33EBFF, color(speed))

        items.potionColors = PotionColorsSetting.V1_8
        assertEquals(0x7CAFC6, color(speed))
        assertEquals(vanillaHaste, color(haste))
    }

    @Test
    fun `mixins apply to particles and flat items`() {
        for (target in listOf(ParticleResources.MutableSpriteSet::class.java, SingleQuadParticle::class.java, SpellParticle::class.java, ItemStackRenderState.LayerRenderState::class.java)) {
            assertTrue(target.declaredMethods.any { "overflowanimations$" in it.name }, target.name)
        }
    }
}
//?}
