package com.dhanno.assistant.data.ai

import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.domain.ExecutionPolicy
import com.dhanno.assistant.domain.TaskPlanner

data class AiReply(
    val text: String,
    val status: ServiceStatus,
    val providerLabel: String
)

/**
 * Single clean AI contract for DHANNO AI.
 * Currently backed by [OfflinePlaceholderAiRepository] until Firebase AI Logic
 * is confirmed and provisioned in AI Studio. Never embeds API keys or direct REST calls.
 */
interface AiRepository {
    val providerStatus: ServiceStatus
    val providerName: String
    suspend fun chat(
        userMessage: String,
        attachmentSummary: String?,
        language: String,
        approvedMemories: List<String> = emptyList()
    ): AiReply
    suspend fun suggestTaskPlan(goal: String): List<String>
    suspend fun generateUtilityTemplate(name: String, purpose: String): String
}

class OfflinePlaceholderAiRepository : AiRepository {
    override val providerStatus: ServiceStatus = ServiceStatus.LIMITED
    override val providerName: String =
        if (GeminiConfig.IS_BACKEND_CONNECTED) "Firebase AI Logic"
        else "Local Offline Helper (Gemini ${GeminiConfig.connectionStatus.label})"

    override suspend fun chat(
        userMessage: String,
        attachmentSummary: String?,
        language: String,
        approvedMemories: List<String>
    ): AiReply {
        val clean = userMessage.trim()
        val policy = ExecutionPolicy.evaluate(clean)
        val hasDevanagari = clean.any { it in '\u0900'..'\u097F' }
        val respondInEnglish = language == "EN" && !hasDevanagari

        val attachNote = if (!attachmentSummary.isNullOrBlank()) {
            if (respondInEnglish) {
                "\nAttachment check: $attachmentSummary (cloud file analysis unavailable in offline mode)."
            } else {
                "\nअटैचमेंट जाँच: $attachmentSummary (ऑफ़लाइन मोड में फाइल विश्लेषण उपलब्ध नहीं है)।"
            }
        } else ""

        val memoryHint = if (approvedMemories.isNotEmpty()) {
            if (respondInEnglish) {
                "\nSaved memory context active: ${approvedMemories.size} approved note(s)."
            } else {
                "\nसक्रिय यूजर-अप्रूव्ड मेमोरी: ${approvedMemories.size} सहेजी गई यादें।"
            }
        } else ""

        val baseReply = when {
            policy.requiresApproval -> {
                if (respondInEnglish) {
                    "Caution: This request involves a sensitive action (${policy.reason}). " +
                        "I will not spend money, place real trades, send messages, make calls, or delete data without your explicit approval."
                } else {
                    "सावधानी: इस अनुरोध में संवेदनशील क्रिया (${policy.reason}) जुड़ी है। " +
                        "बिना आपकी स्पष्ट अनुमति के मैं पैसे, असली ट्रेड, संदेश भेजने, कॉल करने या डेटा हटाने जैसा कोई काम नहीं करूँगी। " +
                        "Firebase AI Logic जुड़ने के बाद ही लाइव बुद्धिमान विश्लेषण उपलब्ध होगा।"
                }
            }
            clean.contains("ट्रेड", ignoreCase = true) || clean.contains("trade", ignoreCase = true) ||
                clean.contains("stock", ignoreCase = true) || clean.contains("market", ignoreCase = true) -> {
                if (respondInEnglish) {
                    "Paper Trading is active inside Trading Workspace (DEMO ONLY / SIMULATED data). " +
                        "I never guarantee profits — always verify risk sizing and stop loss first."
                } else {
                    "Trading Workspace में सुरक्षित पेपर ट्रेडिंग (DEMO ONLY / SIMULATED डेटा) चालू है। " +
                        "मैं मुनाफे की गारंटी नहीं देती — पहले रिस्क साइजिंग और स्टॉप-लॉस जाँचें।"
                }
            }
            clean.contains("plan", ignoreCase = true) || clean.contains("योजना", ignoreCase = true) ||
                clean.contains("task", ignoreCase = true) || clean.contains("काम", ignoreCase = true) -> {
                val steps = TaskPlanner.buildSteps(clean).take(4)
                    .mapIndexed { idx, s -> "${idx + 1}. $s" }.joinToString("\n")
                if (respondInEnglish) {
                    "I prepared an initial offline plan (save it inside Task Command):\n$steps"
                } else {
                    "मैंने एक प्रारंभिक ऑफ़लाइन योजना बनाई है (इसे Task Command में सेव कर सकते हैं):\n$steps"
                }
            }
            clean.contains("नमस्ते", ignoreCase = true) || clean.contains("hello", ignoreCase = true) ||
                clean.contains("hi", ignoreCase = true) -> {
                if (respondInEnglish) {
                    "Hello! I am DHANNO AI. I can speak and reply in both Hindi and English. Live Gemini AI requires Firebase Setup confirmation."
                } else {
                    "नमस्ते! मैं धन्नो AI हूँ। मैं हिंदी और अंग्रेजी दोनों में बात कर और बोल सकती हूँ। असली Gemini उत्तर के लिए Firebase सेटअप सक्षम करें।"
                }
            }
            respondInEnglish -> {
                "I received your message: \"$clean\". Note: Firebase AI Logic is not connected yet, " +
                    "so this is a transparent local guidance reply (LIMITED). Enable Firebase setup to connect real Gemini responses."
            }
            else -> {
                "तुम्हारा संदेश मिल गया: \"$clean\"।\n" +
                    "ईमानदार स्थिति: अभी Firebase AI Logic जुड़ा नहीं है, इसलिए यह ऑफ़लाइन स्थानीय उत्तर है। " +
                    "तुम Task Command, Voice Assistant, Photo Studio (लोकल एडिट), Video Storyboard, Paper Trading और Business Notes का अभी पूरा उपयोग कर सकती/सकते हो।"
            }
        }

        return AiReply(
            text = baseReply + attachNote + memoryHint,
            status = ServiceStatus.LIMITED,
            providerLabel = providerName
        )
    }

    override suspend fun suggestTaskPlan(goal: String): List<String> = TaskPlanner.buildSteps(goal)

    override suspend fun generateUtilityTemplate(name: String, purpose: String): String {
        val safeClassName = name.replace(Regex("[^a-zA-Z0-9]"), "")
            .ifBlank { "DhannoUtility" }
            .replaceFirstChar { it.uppercaseChar() }
        return """
            // [TEMPLATE - NOT EXECUTED]
            // Generated in isolated draft mode by DHANNO AI Tool Workshop
            // Review, test, and approve before installing or publishing.
            package com.dhanno.workshop.draft

            /**
             * Tool: $name
             * Purpose: $purpose
             * Permissions: None by default (least-privilege)
             */
            class $safeClassName {
                fun run(input: String): Result<String> {
                    if (input.isBlank()) {
                        return Result.failure(IllegalArgumentException("Input must not be blank"))
                    }
                    // TODO: Implement verified business logic inside sandbox
                    return Result.success("Validated input (${'$'}{input.length} chars) for $name")
                }
            }
        """.trimIndent()
    }
}
