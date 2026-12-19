package com.dhanno.assistant.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Truth-Rule status labels mandated across DHANNO AI.
 * Never mark a feature WORKING unless its real implementation exists and runs.
 */
enum class ServiceStatus(val label: String, val labelHi: String) {
    WORKING("WORKING", "चालू"),
    LIMITED("LIMITED", "सीमित"),
    DEMO_ONLY("DEMO ONLY", "डेमो"),
    NOT_CONNECTED("NOT CONNECTED", "कनेक्ट नहीं"),
    BLOCKED("BLOCKED", "रुका हुआ")
}

enum class TaskState(val label: String, val labelHi: String) {
    QUEUED("queued", "कतार में"),
    PLANNING("planning", "योजना बन रही"),
    WAITING_FOR_APPROVAL("waiting for approval", "मंजूरी बाकी"),
    RUNNING("running", "चालू है"),
    VERIFYING("verifying", "जाँच हो रही"),
    COMPLETED("completed", "पूरा हुआ"),
    BLOCKED("blocked", "रुका हुआ"),
    FAILED("failed", "विफल"),
    CANCELLED("cancelled", "रद्द")
}

enum class AppScreen(
    val route: String,
    val title: String,
    val subtitleHi: String,
    val status: ServiceStatus
) {
    HOME("home", "DHANNO AI", "तुम्हारी Personal AI Assistant", ServiceStatus.WORKING),
    CHAT("chat", "AI Chat", "बुद्धिमान बातचीत (ऑफ़लाइन ड्राफ्ट मोड)", ServiceStatus.LIMITED),
    VOICE("voice", "Voice Assistant", "Android Speech और हिंदी TTS", ServiceStatus.WORKING),
    PHONE("phone", "Phone Assistant", "अनुमति-आधारित Android Intents", ServiceStatus.LIMITED),
    TASKS("tasks", "Task Center", "लक्ष्य से योजना और प्रगति ट्रैकर", ServiceStatus.WORKING),
    MEMORY("memory", "Memory Center", "यूज़र-स्वीकृत यादें, खोज और एक्सपोर्ट", ServiceStatus.WORKING),
    PHOTO("photo", "Photo Studio", "लोकल एडिट चालू • AI जनरेशन बंद", ServiceStatus.LIMITED),
    VIDEO("video", "Video Studio", "स्टोरीबोर्ड चालू • MP4 रेंडर बंद", ServiceStatus.LIMITED),
    TRADING("trading", "Trading Workspace", "सिर्फ़ पेपर ट्रेडिंग (सिमुलेटेड डेटा)", ServiceStatus.DEMO_ONLY),
    BUSINESS("business", "Business Assistant", "योजना, आय/व्यय बही और CSV एक्सपोर्ट", ServiceStatus.WORKING),
    TOOLS("tools", "Tool Workshop", "कोड/प्रोजेक्ट टेम्पलेट और सुरक्षा स्कैन", ServiceStatus.LIMITED),
    IMPROVE("improve", "Self-Improvement", "त्रुटि, फीडबैक और अपग्रेड बैकलॉग", ServiceStatus.LIMITED),
    SETTINGS("settings", "Settings & Privacy", "भाषा, थीम, सुरक्षा और डेटा नियंत्रण", ServiceStatus.WORKING),
    HELP("help", "Help & Activity", "सेटअप गाइड, सीमाएँ और गतिविधि इतिहास", ServiceStatus.WORKING)
}

@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val conversationId: Long,
    val content: String,
    val isUser: Boolean,
    val attachmentName: String? = null,
    val attachmentMime: String? = null,
    val attachmentSizeBytes: Long = 0L,
    val statusNote: String? = null,
    val isError: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val goal: String,
    val state: String = TaskState.QUEUED.name,
    val riskLevel: String = "LOW", // LOW, MEDIUM, HIGH
    val requiresApproval: Boolean = false,
    val approvalReason: String = "",
    val stepsText: String = "", // newline-delimited checklist with [x] / [ ]
    val progressPercent: Int = 0,
    val logsText: String = "",
    val evidenceText: String = "",
    val isPaused: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "tools")
data class ToolEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val name: String,
    val purpose: String,
    val permissions: String,
    val status: String, // ServiceStatus.name
    val version: String,
    val health: String, // HEALTHY, DEGRADED, OFFLINE
    val securityScore: Int, // 1-10
    val reliabilityScore: Int, // 1-10
    val costTier: String, // FREE, PAID, UNKNOWN
    val compatibility: String,
    val generatedCode: String = "",
    val previousCodeBackup: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "improvements")
data class ImprovementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val category: String, // ERROR, FEEDBACK, CAPABILITY, UPGRADE
    val priority: String, // HIGH, MEDIUM, LOW
    val status: String, // BACKLOG, STAGED, APPROVED, APPLIED, ROLLED_BACK
    val impactNote: String,
    val securityImpact: String,
    val costImpact: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "paper_orders")
data class PaperOrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val symbol: String,
    val side: String, // BUY, SELL
    val quantity: Double,
    val price: Double,
    val stopLoss: Double? = null,
    val target: Double? = null,
    val orderType: String = "MARKET",
    val estimatedValue: Double,
    val dataSourceLabel: String = "SIMULATED",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "paper_positions")
data class PositionEntity(
    @PrimaryKey val symbol: String,
    val quantity: Double,
    val averagePrice: Double,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val body: String,
    val category: String = "Business", // Business, Task, Research, Idea
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "storyboard_shots")
data class StoryboardShotEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val sceneNumber: Int,
    val title: String,
    val visualPrompt: String,
    val narrationHi: String,
    val durationSeconds: Int = 5,
    val aspectRatio: String = "16:9",
    val resolution: String = "1080p",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "audit_logs")
data class AuditLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val module: String,
    val action: String,
    val detail: String,
    val severity: String = "INFO", // INFO, WARN, BLOCK
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "approved_memories")
data class MemoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val content: String,
    val category: String = "Preference", // Preference, Fact, Goal
    val approvedByUser: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "app_settings")
data class AppSettingsEntity(
    @PrimaryKey val id: Int = 1,
    val language: String = "HI", // HI, EN, HINGLISH
    val darkTheme: Boolean = true,
    val ttsRate: Float = 0.95f,
    val ttsPitch: Float = 1.0f,
    val autoSpeakReplies: Boolean = true,
    val emergencyStop: Boolean = false,
    val paperCashInr: Double = 100000.0,
    val paperTradingKillSwitch: Boolean = false
)

enum class AvatarVisualState(val labelHi: String, val labelEn: String) {
    IDLE("तैयार", "Ready"),
    LISTENING("सुन रही हूँ", "Listening"),
    THINKING("सोच रही हूँ", "Thinking"),
    SPEAKING("बोल रही हूँ", "Speaking")
}

@Entity(tableName = "business_entries")
data class BusinessEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val type: String, // INCOME, EXPENSE
    val title: String,
    val amountInr: Double,
    val category: String = "General",
    val note: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "studio_prompt_history")
data class StudioPromptHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val studioType: String, // PHOTO, VIDEO
    val promptText: String,
    val aspectRatio: String = "1:1",
    val statusNote: String = "DRAFT SAVED • API NOT CONNECTED",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "queued_requests")
data class QueuedRequestEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val module: String, // CHAT, PHOTO, VIDEO
    val payload: String,
    val status: String = "QUEUED", // QUEUED, PROCESSED, CANCELLED
    val createdAt: Long = System.currentTimeMillis()
)

