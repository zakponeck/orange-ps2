package com.armsx2.config

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MaxSpeedPresetTest {
    @Test
    fun maxSpeedBuildsOnTheLightPresetAndAddsEeRelief() {
        val s = Settings.maxSpeedPreset(Settings())
        // Everything the light preset does stays.
        assertEquals(1.0f, s.output.upscaleFloat)
        assertEquals(1, s.graphics.texturePreloading)
        assertFalse(s.emuCore.cdvdPrecache)
        // Plus the extra EE relief.
        assertEquals(-1, s.cpu.eeCycleRate)
        assertEquals(2, s.cpu.eeCycleSkip)
        assertTrue(s.cpu.dynamicEeCycleRate)
    }

    @Test
    fun maxSpeedLeavesAccuracyClampsAlone() {
        val base = Settings()
        val s = Settings.maxSpeedPreset(base)
        assertEquals(base.cpu.eeClampMode, s.cpu.eeClampMode)
        assertEquals(base.cpu.vuClampMode, s.cpu.vuClampMode)
    }
}
