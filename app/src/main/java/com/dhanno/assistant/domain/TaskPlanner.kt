package com.dhanno.assistant.domain

import com.dhanno.assistant.data.model.TaskEntity
import com.dhanno.assistant.data.model.TaskState

/**
 * Deterministic local Hindi/English/Hinglish goal-to-plan converter.
 * Works fully offline without fabricating external tool execution.
 */
object TaskPlanner {
    fun buildSteps(goal: String): List<String> {
        val text = goal.lowercase()
        val steps = mutableListOf<String>()

        steps.add("लक्ष्य का स्पष्ट उद्देश्य और सफलता मानदंड तय करें")
        steps.add("उपलब्ध लोकल टूल्स और आवश्यक अनुमतियों की जाँच करें")

        when {
            text.contains("video") || text.contains("वीडियो") || text.contains("reel") -> {
                steps.add("Video Studio में दृश्य-वार स्टोरीबोर्ड और वॉइस स्क्रिप्ट तैयार करें")
                steps.add("अवधि, 16:9/9:16 अनुपात और रेंडरिंग सीमाएँ सत्यापित करें")
                steps.add("क्लाउड रेंडरर उपलब्ध न होने पर ड्राफ्ट प्रॉम्प्ट एक्सपोर्ट करें")
            }
            text.contains("photo") || text.contains("फोटो") || text.contains("image") -> {
                steps.add("Photo Picker से सुरक्षित रूप से इमेज चुनें (कोई ब्रॉड स्टोरेज परमिशन नहीं)")
                steps.add("Photo Studio में लोकल रंग/रोटेशन सुधार लागू करें")
                steps.add("आउटपुट का प्रीव्यू जाँचकर JPEG के रूप में सहेजें")
            }
            text.contains("trade") || text.contains("ट्रेड") || text.contains("stock") || text.contains("nifty") -> {
                steps.add("SIMULATED / पेपर ट्रेडिंग मोड में ही रणनीति जाँचें (असली ऑर्डर बंद)")
                steps.add("रिस्क साइजिंग, स्टॉप-लॉस और टारगेट अनुपात की गणना करें")
                steps.add("ब्रोकर ऑर्डर के लिए अलग से स्पष्ट पुष्टि और ऑडिट लॉग अनिवार्य रखें")
            }
            text.contains("business") || text.contains("बिजनेस") || text.contains("csv") || text.contains("report") -> {
                steps.add("Business मॉड्यूल में मुख्य बिंदु और डेटा नोट्स तैयार करें")
                steps.add("CSV/JSON एक्सपोर्ट से पहले गोपनीय जानकारी की जाँच करें")
                steps.add("बाहरी सेवा पर साझा करने से पहले उपयोगकर्ता की मंजूरी लें")
            }
            text.contains("tool") || text.contains("script") || text.contains("code") || text.contains("टूल") -> {
                steps.add("Tool Workshop में सुरक्षा और अनुमति समीक्षा के साथ ड्राफ्ट टेम्पलेट बनाएँ")
                steps.add("स्टैटिक सुरक्षा जाँच चलाएँ (असुरक्षित exec/secret पैटर्न ब्लॉक करें)")
                steps.add("इंस्टॉल या पब्लिश करने से पहले मानव स्वीकृति लें")
            }
            else -> {
                steps.add("मुख्य कार्य को छोटे सत्यापन योग्य उप-कार्यों में बाँटें")
                steps.add("केवल स्वीकृत और उपलब्ध लोकल टूल्स का उपयोग करें")
            }
        }

        val decision = ExecutionPolicy.evaluate(goal)
        if (decision.requiresApproval) {
            steps.add("मंजूरी गेट: '${decision.reason}' से पहले स्पष्ट पुष्टि लें")
        }
        steps.add("परिणाम की सत्यता जाँचें और वास्तविक प्रमाण/सीमाएँ दर्ज करें")
        return steps
    }

    fun createTaskFromGoal(goal: String): TaskEntity {
        val cleanGoal = goal.trim()
        val decision = ExecutionPolicy.evaluate(cleanGoal)
        val steps = buildSteps(cleanGoal)
        val title = if (cleanGoal.length > 42) cleanGoal.take(42).trim() + "…" else cleanGoal
        val initialState = if (decision.requiresApproval) {
            TaskState.WAITING_FOR_APPROVAL.name
        } else {
            TaskState.QUEUED.name
        }
        val stepsText = steps.joinToString("\n") { "[ ] $it" }
        val log = buildString {
            append("[PLAN] ${steps.size} चरण तैयार किए गए।")
            if (decision.requiresApproval) {
                append("\n[GATE] रोक: ${decision.reason} के लिए उपयोगकर्ता की अनुमति आवश्यक।")
            }
        }
        return TaskEntity(
            title = title,
            goal = cleanGoal,
            state = initialState,
            riskLevel = decision.riskLevel,
            requiresApproval = decision.requiresApproval,
            approvalReason = decision.reason,
            stepsText = stepsText,
            progressPercent = 0,
            logsText = log,
            evidenceText = "योजना स्थानीय TaskPlanner से बनी (ऑफ़लाइन सत्यापित)।"
        )
    }

    fun toggleStep(stepsText: String, index: Int): Pair<String, Int> {
        val lines = stepsText.lines().filter { it.isNotBlank() }.toMutableList()
        if (index !in lines.indices) return stepsText to 0
        val line = lines[index]
        lines[index] = if (line.startsWith("[x] ")) {
            "[ ] " + line.removePrefix("[x] ")
        } else {
            "[x] " + line.removePrefix("[ ] ")
        }
        val done = lines.count { it.startsWith("[x] ") }
        val pct = if (lines.isEmpty()) 0 else (done * 100) / lines.size
        return lines.joinToString("\n") to pct
    }
}
