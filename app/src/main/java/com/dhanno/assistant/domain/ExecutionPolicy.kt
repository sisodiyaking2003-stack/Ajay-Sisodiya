package com.dhanno.assistant.domain

data class PolicyDecision(
    val riskLevel: String, // LOW, MEDIUM, HIGH
    val requiresApproval: Boolean,
    val reason: String
)

/**
 * Autonomous execution safety gate enforcing explicit user approval
 * before spending money, real trades, messages/calls, publishing, deleting data,
 * or granting sensitive permissions.
 */
object ExecutionPolicy {
    private val highRiskPatterns = listOf(
        "real money" to "असली पैसे / वित्तीय लेन-देन",
        "transfer" to "पैसे ट्रांसफर",
        "buy stock" to "असली ट्रेड / निवेश",
        "sell stock" to "असली ट्रेड / निवेश",
        "broker" to "असली ब्रोकर ऑर्डर",
        "पैसे भेजो" to "पैसे ट्रांसफर",
        "खरीद" to "खरीदारी / खर्च",
        "भुगतान" to "भुगतान / खर्च",
        "payment" to "भुगतान / खर्च",
        "subscribe" to "सब्सक्रिप्शन / खर्च",
        "delete all" to "महत्वपूर्ण डेटा हटाना",
        "डिलीट" to "डेटा हटाना",
        "हटाओ" to "डेटा हटाना",
        "password" to "पासवर्ड / सुरक्षा सेटिंग",
        "otp" to "OTP / निजी सुरक्षा डेटा"
    )

    private val mediumRiskPatterns = listOf(
        "send message" to "संदेश भेजना",
        "whatsapp" to "बाहरी संदेश भेजना",
        "email" to "ईमेल भेजना",
        "संदेश भेजो" to "संदेश भेजना",
        "कॉल करो" to "फ़ोन कॉल करना",
        "call " to "फ़ोन कॉल करना",
        "publish" to "पब्लिक पब्लिश करना",
        "share" to "बाहरी सेवा पर डेटा साझा करना",
        "install" to "ऐप/टूल इंस्टॉल करना",
        "permission" to "संवेदनशील अनुमति बदलना",
        "परमिशन" to "संवेदनशील अनुमति बदलना"
    )

    fun evaluate(input: String): PolicyDecision {
        val text = input.trim().lowercase()
        if (text.isEmpty()) {
            return PolicyDecision("LOW", false, "कोई जोखिम नहीं")
        }

        for ((keyword, reason) in highRiskPatterns) {
            if (text.contains(keyword)) {
                return PolicyDecision("HIGH", true, reason)
            }
        }
        for ((keyword, reason) in mediumRiskPatterns) {
            if (text.contains(keyword)) {
                return PolicyDecision("MEDIUM", true, reason)
            }
        }
        return PolicyDecision("LOW", false, "कम जोखिम, रिवर्सेबल लोकल कार्य")
    }
}
