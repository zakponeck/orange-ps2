package com.armsx2.config

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class RendererDefaultTest {
    @Test
    fun theDefaultRendererIsVulkan() {
        assertEquals("vulkan", Settings().output.renderer)
    }

    @Test
    fun aNewInstallStartsOnVulkanWhereTheDeviceHasVulkan11() {
        assertEquals("vulkan", ConfigStore.freshInstallSettings(hasVulkan11 = true).output.renderer)
    }

    @Test
    fun aNewInstallWithoutVulkan11StartsOnAuto() {
        assertEquals("auto", ConfigStore.freshInstallSettings(hasVulkan11 = false).output.renderer)
    }

    @Test
    fun aSavedAutoStaysAuto() {
        // Every global save written so far holds the renderer explicitly, Auto included; the new
        // default does not reach it.
        val saved = Settings().let { it.copy(output = it.output.copy(renderer = "auto")) }.toJson()
        assertEquals("auto", Settings.fromJson(JSONObject(saved.toString())).output.renderer)
    }

    @Test
    fun aNewInstallOnA4GbDeviceStartsOnTheLightPreset() {
        val s = ConfigStore.freshInstallSettings(hasVulkan11 = true, lowEnd = true)
        assertEquals(1.0f, s.output.upscaleFloat)
        assertEquals(1, s.graphics.texturePreloading) // Partial, not Full
        assertEquals(0, s.graphics.accurateBlendingUnit)
        assertFalse(s.graphics.hwMipmap)
        assertFalse(s.graphics.precacheTextureReplacements)
        assertFalse(s.graphics.fxaa)
        assertFalse(s.graphics.shaderChainEnabled)
        assertFalse(s.emuCore.cdvdPrecache)
        assertFalse(s.cpu.extraMemory)
        assertEquals(0, s.hwFixes.maxAnisotropy)
    }

    @Test
    fun aNewInstallOnACapableDeviceKeepsFullDefaults() {
        val s = ConfigStore.freshInstallSettings(hasVulkan11 = true, lowEnd = false)
        assertEquals(2, s.graphics.texturePreloading) // Full
        assertEquals(1, s.graphics.accurateBlendingUnit)
    }
}
