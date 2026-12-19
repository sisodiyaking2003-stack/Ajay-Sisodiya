package com.dhanno.assistant.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Strictly opt-in, privacy-preserving Accessibility Service for DHANNO AI.
 *
 * Safety invariants:
 * - Only runs when explicitly enabled by the user in Android Accessibility Settings.
 * - Never performs gestures, taps, form submissions, or automated input.
 * - Never reads or stores password fields or text from known sensitive categories.
 * - Keeps only the latest non-sensitive active app package label in memory; never sends it over the network.
 */
class DhannoAccessibilityService : AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()
        _isServiceConnected.value = true
        _lastActiveSummary.value = "सक्रिय (केवल आपकी अनुमति पर, पासवर्ड व निजी डेटा ब्लॉक)"
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        if (event.isPassword) return
        if (event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return

        val pkg = event.packageName?.toString().orEmpty()
        if (!isSafePackageToDisplay(pkg)) {
            _lastActiveSummary.value = "संवेदनशील ऐप — पठन स्वतः स्किप किया गया।"
            return
        }
        _lastActiveSummary.value = "सक्रिय स्क्रीन ऐप: $pkg"
    }

    override fun onInterrupt() {
        _lastActiveSummary.value = "सेवा बाधित — कोई स्क्रीन डेटा संग्रहीत नहीं है।"
    }

    override fun onDestroy() {
        _isServiceConnected.value = false
        _lastActiveSummary.value = "बंद (डेटा साफ किया गया)"
        super.onDestroy()
    }

    companion object {
        private val BLOCKED_KEYWORDS = listOf(
            "bank", "pay", "upi", "wallet", "auth", "password",
            "keyguard", "systemui.keyguard", "permissioncontroller",
            "phonepe", "paytm", "gpay", "bhim"
        )

        private val _isServiceConnected = MutableStateFlow(false)
        val isServiceConnected: StateFlow<Boolean> = _isServiceConnected.asStateFlow()

        private val _lastActiveSummary = MutableStateFlow("सक्षम नहीं (Android Settings में वैकल्पिक)")
        val lastActiveSummary: StateFlow<String> = _lastActiveSummary.asStateFlow()

        /**
         * Pure helper verified by unit tests: skips blank packages and sensitive banking/auth apps.
         */
        fun isSafePackageToDisplay(packageName: String): Boolean {
            val clean = packageName.trim().lowercase()
            if (clean.isEmpty()) return false
            return BLOCKED_KEYWORDS.none { clean.contains(it) }
        }
    }
}
