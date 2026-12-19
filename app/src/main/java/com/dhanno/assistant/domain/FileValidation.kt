package com.dhanno.assistant.domain

data class ValidationResult(
    val isValid: Boolean,
    val message: String
)

object FileValidation {
    const val MAX_ATTACHMENT_BYTES: Long = 20L * 1024L * 1024L // 20 MB

    private val allowedMimePrefixes = listOf("image/", "text/", "audio/")
    private val allowedExactMimes = setOf(
        "application/pdf",
        "application/json",
        "text/csv"
    )

    fun validateAttachment(mimeType: String?, sizeBytes: Long): ValidationResult {
        if (sizeBytes <= 0L) {
            return ValidationResult(false, "फाइल खाली है या साइज पढ़ा नहीं जा सका।")
        }
        if (sizeBytes > MAX_ATTACHMENT_BYTES) {
            return ValidationResult(false, "फाइल 20 MB सीमा से बड़ी है। कृपया छोटी फाइल चुनें।")
        }
        val mime = mimeType?.lowercase().orEmpty()
        val allowed = allowedMimePrefixes.any { mime.startsWith(it) } || mime in allowedExactMimes
        if (!allowed) {
            return ValidationResult(false, "असमर्थित फाइल प्रकार ($mime)। केवल इमेज, PDF, टेक्स्ट, CSV, JSON या ऑडियो अनुमत हैं।")
        }
        return ValidationResult(true, "फाइल सत्यापित (${sizeBytes / 1024} KB)")
    }

    fun checkToolCodeSafety(code: String): ValidationResult {
        val blockedPatterns = listOf(
            "Runtime.getRuntime" to "शेल/सिस्टम कमांड निष्पादन की अनुमति नहीं है",
            "ProcessBuilder" to "बाहरी प्रोसेस चलाना ब्लॉक है",
            "System.exit" to "ऐप को बलपूर्वक बंद करने वाला कोड ब्लॉक है",
            "GEMINI_API_KEY" to "हार्डकोडेड API की संदर्भ वर्जित है",
            "sk-" to "संभावित गुप्त कुंजी (secret key) मिली",
            "AIza" to "संभावित हार्डकोडेड Google API की मिली"
        )
        for ((pattern, reason) in blockedPatterns) {
            if (code.contains(pattern, ignoreCase = false)) {
                return ValidationResult(false, "सुरक्षा जाँच विफल: $reason")
            }
        }
        return ValidationResult(true, "स्टैटिक सुरक्षा जाँच पास (सैंडबॉक्स ड्राफ्ट — निष्पादित नहीं किया गया)")
    }

    fun escapeCsv(value: String): String {
        val safeValue = if (value.isNotEmpty() && value[0] in charArrayOf('=', '+', '-', '@', '\t', '\r')) {
            "'$value"
        } else {
            value
        }
        val sanitized = safeValue.replace("\"", "\"\"")
        return "\"$sanitized\""
    }
}
