package com.omni.noteplus

import com.omni.noteplus.ui.screens.isGeminiRefinementConfigured
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The dictation UI copy and the Gemini call path both key off this rule, so pin it here.
 * Release builds from CI carry no key, which is why the app must fall back to the
 * on-device formatter and drop the Gemini wording.
 */
class AiRefinementAvailabilityTest {

    @Test
    fun blankKeyMeansOnDeviceFormattingOnly() {
        assertFalse(isGeminiRefinementConfigured(""))
        assertFalse(isGeminiRefinementConfigured("   "))
    }

    @Test
    fun placeholderKeysAreTreatedAsUnconfigured() {
        assertFalse(isGeminiRefinementConfigured("YOUR_API_KEY_HERE"))
        assertFalse(isGeminiRefinementConfigured("YOUR_GOOGLE_KEY"))
    }

    @Test
    fun realKeyEnablesOnlineRefinement() {
        assertTrue(isGeminiRefinementConfigured("AIzaSyExampleKeyValue1234567890"))
        assertTrue(isGeminiRefinementConfigured("  AIzaSyPaddedKey  "))
    }
}
