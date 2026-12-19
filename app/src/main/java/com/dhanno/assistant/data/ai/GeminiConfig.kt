package com.dhanno.assistant.data.ai

import com.dhanno.assistant.data.model.ServiceStatus

/**
 * Honest, zero-secret configuration contract for Gemini / cloud AI integration.
 *
 * Security invariants:
 * - No GEMINI_API_KEY or client-side secret is ever embedded in source code or the APK.
 * - Cloud Gemini calls are intended to run exclusively via Firebase AI Logic + App Check
 *   once the user approves Firebase setup for applicationId `com.dhanno.assistant`.
 */
object GeminiConfig {
    const val PACKAGE_ID: String = "com.dhanno.assistant"
    const val RECOMMENDED_PRIMARY_MODEL: String = "gemini-4-hydrogen"
    const val RECOMMENDED_FALLBACK_MODEL: String = "gemini-3.5-flash-lite"
    const val AUTH_MECHANISM: String = "Firebase AI Logic + App Check (No Client API Key)"

    // Stays false until Firebase AI Logic is provisioned and wired for com.dhanno.assistant.
    const val IS_BACKEND_CONNECTED: Boolean = false

    val connectionStatus: ServiceStatus
        get() = if (IS_BACKEND_CONNECTED) ServiceStatus.WORKING else ServiceStatus.NOT_CONNECTED

    val statusMessageHi: String
        get() = if (IS_BACKEND_CONNECTED) {
            "Firebase AI Logic कनेक्टेड है।"
        } else {
            "NOT CONNECTED — कोई API की APK में हार्डकोड नहीं है। असली Gemini के लिए Firebase AI Logic सेटअप स्वीकृत करें।"
        }
}
