package com.dhanno.assistant.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dhanno.assistant.data.ai.AiRepository
import com.dhanno.assistant.data.ai.OfflinePlaceholderAiRepository
import com.dhanno.assistant.data.local.DhannoDatabase
import com.dhanno.assistant.data.local.seedInitialDataIfEmpty
import com.dhanno.assistant.data.model.AppSettingsEntity
import com.dhanno.assistant.data.model.AuditLogEntity
import com.dhanno.assistant.data.model.BusinessEntryEntity
import com.dhanno.assistant.data.model.ChatMessageEntity
import com.dhanno.assistant.data.model.ConversationEntity
import com.dhanno.assistant.data.model.ImprovementEntity
import com.dhanno.assistant.data.model.MemoryEntity
import com.dhanno.assistant.data.model.NoteEntity
import com.dhanno.assistant.data.model.PaperOrderEntity
import com.dhanno.assistant.data.model.PositionEntity
import com.dhanno.assistant.data.model.QueuedRequestEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.data.model.StoryboardShotEntity
import com.dhanno.assistant.data.model.StudioPromptHistoryEntity
import com.dhanno.assistant.data.model.TaskEntity
import com.dhanno.assistant.data.model.TaskState
import com.dhanno.assistant.data.model.ToolEntity
import com.dhanno.assistant.domain.FileValidation
import com.dhanno.assistant.domain.TaskPlanner
import com.dhanno.assistant.domain.TradingEngine
import com.dhanno.assistant.util.NetworkMonitor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class DhannoViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val dao = DhannoDatabase.getInstance(application).dao()
    private val networkMonitor = NetworkMonitor(application)
    val aiRepository: AiRepository = OfflinePlaceholderAiRepository()

    val isOnline: StateFlow<Boolean> = networkMonitor.isOnline

    private val _activeConversationId = MutableStateFlow<Long?>(null)
    val activeConversationId: StateFlow<Long?> = _activeConversationId.asStateFlow()

    private val _isChatBusy = MutableStateFlow(false)
    val isChatBusy: StateFlow<Boolean> = _isChatBusy.asStateFlow()

    private val _statusBannerMessage = MutableStateFlow<String?>(null)
    val statusBannerMessage: StateFlow<String?> = _statusBannerMessage.asStateFlow()

    private val _pendingSpeakText = MutableStateFlow<String?>(null)
    val pendingSpeakText: StateFlow<String?> = _pendingSpeakText.asStateFlow()

    val settings: StateFlow<AppSettingsEntity> = dao.observeSettings()
        .map { it ?: AppSettingsEntity() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppSettingsEntity())

    val conversations: StateFlow<List<ConversationEntity>> = dao.observeConversations()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val messages: StateFlow<List<ChatMessageEntity>> = _activeConversationId
        .flatMapLatest { convId ->
            if (convId == null) flowOf(emptyList()) else dao.observeMessages(convId)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val tasks: StateFlow<List<TaskEntity>> = dao.observeTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val tools: StateFlow<List<ToolEntity>> = dao.observeTools()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val improvements: StateFlow<List<ImprovementEntity>> = dao.observeImprovements()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val paperOrders: StateFlow<List<PaperOrderEntity>> = dao.observePaperOrders()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val positions: StateFlow<List<PositionEntity>> = dao.observePositions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val notes: StateFlow<List<NoteEntity>> = dao.observeNotes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val storyboardShots: StateFlow<List<StoryboardShotEntity>> = dao.observeShots()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val auditLogs: StateFlow<List<AuditLogEntity>> = dao.observeAuditLogs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val memories: StateFlow<List<MemoryEntity>> = dao.observeMemories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val businessEntries: StateFlow<List<BusinessEntryEntity>> = dao.observeBusinessEntries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val studioHistory: StateFlow<List<StudioPromptHistoryEntity>> = dao.observeStudioHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val queuedRequests: StateFlow<List<QueuedRequestEntity>> = dao.observeQueuedRequests()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            seedInitialDataIfEmpty(dao)
            dao.observeConversations().collect { list ->
                if (_activeConversationId.value == null && list.isNotEmpty()) {
                    _activeConversationId.value = list.first().id
                }
                if (list.isEmpty()) {
                    createConversation("नमस्ते धन्नो")
                }
            }
        }
    }

    override fun onCleared() {
        networkMonitor.unregister()
        super.onCleared()
    }

    fun clearBanner() {
        _statusBannerMessage.value = null
    }

    fun clearPendingSpeak() {
        _pendingSpeakText.value = null
    }

    fun postNotice(message: String) {
        _statusBannerMessage.value = message
    }

    private suspend fun logAudit(module: String, action: String, detail: String, severity: String = "INFO") {
        dao.insertAuditLog(
            AuditLogEntity(module = module, action = action, detail = detail, severity = severity)
        )
    }

    // --- Chat ---
    fun createConversation(title: String = "नई बातचीत") {
        viewModelScope.launch {
            val convId = dao.insertConversation(ConversationEntity(title = title.trim().ifBlank { "नई बातचीत" }))
            dao.insertMessage(
                ChatMessageEntity(
                    conversationId = convId,
                    content = "नमस्ते! मैं धन्नो AI हूँ। बताओ, आज तुम्हारी क्या मदद करूँ?",
                    isUser = false,
                    statusNote = "LOCAL GREETING • Firebase AI Logic NOT CONNECTED"
                )
            )
            _activeConversationId.value = convId
            logAudit("CHAT", "CREATE_CONVERSATION", "Started conversation #$convId")
        }
    }

    fun selectConversation(id: Long) {
        _activeConversationId.value = id
    }

    fun renameConversation(id: Long, newTitle: String) {
        val clean = newTitle.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.renameConversation(id, clean)
            logAudit("CHAT", "RENAME_CONVERSATION", "Renamed #$id to $clean")
        }
    }

    fun deleteConversation(id: Long) {
        viewModelScope.launch {
            dao.deleteMessagesForConversation(id)
            dao.deleteConversation(id)
            if (_activeConversationId.value == id) {
                _activeConversationId.value = null
            }
            logAudit("CHAT", "DELETE_CONVERSATION", "Deleted conversation #$id", "WARN")
        }
    }

    fun sendChatMessage(
        text: String,
        attachmentName: String? = null,
        attachmentMime: String? = null,
        attachmentSizeBytes: Long = 0L
    ) {
        val trimmed = text.trim()
        if (trimmed.isEmpty() && attachmentName == null) return
        if (settings.value.emergencyStop) {
            _statusBannerMessage.value = "आपातकालीन रोक सक्रिय है — नया AI अनुरोध रुका हुआ है।"
            return
        }

        viewModelScope.launch {
            _isChatBusy.value = true
            try {
                val convId = _activeConversationId.value ?: run {
                    val created = dao.insertConversation(ConversationEntity(title = trimmed.take(28).ifBlank { "फाइल चैट" }))
                    _activeConversationId.value = created
                    created
                }
                val contentText = if (trimmed.isNotEmpty()) trimmed else "अटैचमेंट साझा किया: $attachmentName"
                dao.insertMessage(
                    ChatMessageEntity(
                        conversationId = convId,
                        content = contentText,
                        isUser = true,
                        attachmentName = attachmentName,
                        attachmentMime = attachmentMime,
                        attachmentSizeBytes = attachmentSizeBytes
                    )
                )
                dao.touchConversation(convId)

                val attachSummary = attachmentName?.let {
                    "$it (${attachmentMime ?: "unknown"}, ${attachmentSizeBytes / 1024} KB)"
                }
                val approvedMemTexts = memories.value.filter { it.approvedByUser }.map { it.content }
                val reply = aiRepository.chat(
                    userMessage = contentText,
                    attachmentSummary = attachSummary,
                    language = settings.value.language,
                    approvedMemories = approvedMemTexts
                )
                dao.insertMessage(
                    ChatMessageEntity(
                        conversationId = convId,
                        content = reply.text,
                        isUser = false,
                        statusNote = "${reply.status.label} • ${reply.providerLabel}"
                    )
                )
                if (settings.value.autoSpeakReplies) {
                    _pendingSpeakText.value = reply.text
                }
                dao.touchConversation(convId)
                logAudit("CHAT", "MESSAGE_SENT", "Local offline reply generated (${reply.status.label})")
            } catch (e: Exception) {
                val convId = _activeConversationId.value
                if (convId != null) {
                    dao.insertMessage(
                        ChatMessageEntity(
                            conversationId = convId,
                            content = "संदेश संसाधित करने में त्रुटि: ${e.localizedMessage ?: "Unknown error"}",
                            isUser = false,
                            isError = true,
                            statusNote = "ERROR"
                        )
                    )
                }
                logAudit("CHAT", "ERROR", e.localizedMessage ?: "Chat error", "BLOCK")
            } finally {
                _isChatBusy.value = false
            }
        }
    }

    // --- Task Command Center ---
    fun addGoalTask(goal: String) {
        val clean = goal.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            val task = TaskPlanner.createTaskFromGoal(clean)
            dao.insertTask(task)
            logAudit(
                "TASKS",
                "TASK_PLANNED",
                "Goal planned (${task.riskLevel}): ${task.title}",
                if (task.requiresApproval) "WARN" else "INFO"
            )
            _statusBannerMessage.value = if (task.requiresApproval) {
                "टास्क योजना बन गई — संवेदनशील क्रिया के लिए मंजूरी आवश्यक है।"
            } else {
                "टास्क सफलतापूर्वक जोड़ा गया।"
            }
        }
    }

    fun approveTask(task: TaskEntity) {
        if (settings.value.emergencyStop) {
            _statusBannerMessage.value = "पहले आपातकालीन रोक (Emergency Stop) हटाएँ।"
            return
        }
        viewModelScope.launch {
            val updatedLog = task.logsText + "\n[APPROVED] उपयोगकर्ता ने अनुमति दी।"
            dao.updateTask(
                task.copy(
                    state = TaskState.RUNNING.name,
                    requiresApproval = false,
                    logsText = updatedLog,
                    isPaused = false,
                    updatedAt = System.currentTimeMillis()
                )
            )
            logAudit("TASKS", "TASK_APPROVED", "Approved task #${task.id}: ${task.title}")
        }
    }

    fun toggleTaskStep(task: TaskEntity, stepIndex: Int) {
        viewModelScope.launch {
            val (newSteps, pct) = TaskPlanner.toggleStep(task.stepsText, stepIndex)
            val newState = when {
                pct == 100 && !task.requiresApproval -> TaskState.COMPLETED.name
                task.state == TaskState.QUEUED.name || task.state == TaskState.COMPLETED.name -> TaskState.RUNNING.name
                else -> task.state
            }
            val evidence = if (pct == 100) {
                "सभी ${newSteps.lines().count { it.isNotBlank() }} चरण उपयोगकर्ता द्वारा सत्यापित।"
            } else task.evidenceText
            dao.updateTask(
                task.copy(
                    stepsText = newSteps,
                    progressPercent = pct,
                    state = newState,
                    evidenceText = evidence,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    fun updateTaskState(task: TaskEntity, targetState: TaskState, paused: Boolean = task.isPaused, reason: String = "") {
        viewModelScope.launch {
            val note = if (reason.isNotBlank()) "[$targetState] $reason" else "[STATE] -> ${targetState.label}"
            dao.updateTask(
                task.copy(
                    state = targetState.name,
                    isPaused = paused,
                    logsText = (task.logsText + "\n$note").trim(),
                    updatedAt = System.currentTimeMillis()
                )
            )
            logAudit("TASKS", "STATE_CHANGE", "#${task.id} -> ${targetState.name}")
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            dao.deleteTask(task)
            logAudit("TASKS", "TASK_DELETED", "Deleted task #${task.id}", "WARN")
        }
    }

    // --- Autonomous Tool Workshop ---
    fun generateAndSaveTool(name: String, purpose: String, permissions: String) {
        val cleanName = name.trim()
        val cleanPurpose = purpose.trim()
        if (cleanName.isEmpty() || cleanPurpose.isEmpty()) return
        viewModelScope.launch {
            val code = aiRepository.generateUtilityTemplate(cleanName, cleanPurpose)
            val safety = FileValidation.checkToolCodeSafety(code)
            val toolStatus = if (safety.isValid) ServiceStatus.DEMO_ONLY.name else ServiceStatus.BLOCKED.name
            val tool = ToolEntity(
                name = cleanName,
                purpose = cleanPurpose,
                permissions = permissions.trim().ifBlank { "None (sandbox draft)" },
                status = toolStatus,
                version = "0.1.0-draft",
                health = if (safety.isValid) "HEALTHY" else "DEGRADED",
                securityScore = if (safety.isValid) 9 else 2,
                reliabilityScore = 7,
                costTier = "FREE",
                compatibility = "Kotlin / Draft only (not executed)",
                generatedCode = code,
                previousCodeBackup = ""
            )
            dao.upsertTool(tool)
            logAudit("TOOLS", "GENERATE_TEMPLATE", "$cleanName — ${safety.message}", if (safety.isValid) "INFO" else "BLOCK")
            _statusBannerMessage.value = safety.message
        }
    }

    fun runToolSafetyScan(tool: ToolEntity) {
        viewModelScope.launch {
            val result = FileValidation.checkToolCodeSafety(tool.generatedCode)
            dao.upsertTool(
                tool.copy(
                    securityScore = if (result.isValid) 9 else 2,
                    health = if (result.isValid) "HEALTHY" else "DEGRADED",
                    updatedAt = System.currentTimeMillis()
                )
            )
            _statusBannerMessage.value = result.message
            logAudit("TOOLS", "SAFETY_SCAN", "${tool.name}: ${result.message}", if (result.isValid) "INFO" else "BLOCK")
        }
    }

    fun saveToolCodeRevision(tool: ToolEntity, updatedCode: String) {
        viewModelScope.launch {
            val safety = FileValidation.checkToolCodeSafety(updatedCode)
            val bump = incrementPatch(tool.version)
            dao.upsertTool(
                tool.copy(
                    previousCodeBackup = tool.generatedCode,
                    generatedCode = updatedCode,
                    version = bump,
                    status = if (safety.isValid) tool.status else ServiceStatus.BLOCKED.name,
                    securityScore = if (safety.isValid) 9 else 2,
                    updatedAt = System.currentTimeMillis()
                )
            )
            _statusBannerMessage.value = "संस्करण $bump सहेजा गया। ${safety.message}"
            logAudit("TOOLS", "CODE_REVISION", "${tool.name} -> $bump")
        }
    }

    fun rollbackToolCode(tool: ToolEntity) {
        if (tool.previousCodeBackup.isBlank()) {
            _statusBannerMessage.value = "कोई पिछला बैकअप उपलब्ध नहीं है।"
            return
        }
        viewModelScope.launch {
            dao.upsertTool(
                tool.copy(
                    generatedCode = tool.previousCodeBackup,
                    previousCodeBackup = "",
                    updatedAt = System.currentTimeMillis()
                )
            )
            _statusBannerMessage.value = "${tool.name} को पिछले सुरक्षित संस्करण पर वापस लाया गया।"
            logAudit("TOOLS", "ROLLBACK", "Rolled back ${tool.name}", "WARN")
        }
    }

    private fun incrementPatch(version: String): String {
        val core = version.substringBefore("-")
        val parts = core.split(".").mapNotNull { it.toIntOrNull() }
        return if (parts.size == 3) {
            "${parts[0]}.${parts[1]}.${parts[2] + 1}-draft"
        } else "0.1.1-draft"
    }

    // --- Self-Improvement Center ---
    fun addImprovementItem(title: String, category: String, priority: String, impactNote: String) {
        val clean = title.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.insertImprovement(
                ImprovementEntity(
                    title = clean,
                    category = category,
                    priority = priority,
                    status = "BACKLOG",
                    impactNote = impactNote.trim().ifBlank { "उपयोगकर्ता द्वारा जोड़ा गया सुधार प्रस्ताव।" },
                    securityImpact = "मंजूरी और रिग्रेशन जाँच आवश्यक",
                    costImpact = "अज्ञात — मूल्यांकन बाकी"
                )
            )
            logAudit("IMPROVE", "ADD_BACKLOG", "Added [$priority] $clean")
        }
    }

    fun updateImprovementStatus(item: ImprovementEntity, newStatus: String) {
        viewModelScope.launch {
            dao.updateImprovement(item.copy(status = newStatus))
            logAudit("IMPROVE", "STATUS_UPDATE", "${item.title} -> $newStatus")
        }
    }

    // --- Paper Trading ---
    fun submitPaperOrder(
        symbol: String,
        side: String,
        quantity: Double,
        price: Double,
        stopLoss: Double?,
        target: Double?
    ) {
        viewModelScope.launch {
            val currentSettings = dao.getSettings() ?: AppSettingsEntity()
            val killActive = currentSettings.paperTradingKillSwitch || currentSettings.emergencyStop
            val currentPos = positions.value.firstOrNull { it.symbol == symbol }
            val error = TradingEngine.validatePaperOrder(
                side = side,
                quantity = quantity,
                price = price,
                cashAvailable = currentSettings.paperCashInr,
                ownedQuantity = currentPos?.quantity ?: 0.0,
                killSwitchActive = killActive
            )
            if (error != null) {
                _statusBannerMessage.value = error
                logAudit("TRADING", "ORDER_BLOCKED", "$side $quantity $symbol: $error", "BLOCK")
                return@launch
            }

            val value = quantity * price
            val newCash = if (side == "BUY") {
                currentSettings.paperCashInr - value
            } else {
                currentSettings.paperCashInr + value
            }
            dao.saveSettings(currentSettings.copy(paperCashInr = newCash))

            if (side == "BUY") {
                val oldQty = currentPos?.quantity ?: 0.0
                val oldAvg = currentPos?.averagePrice ?: 0.0
                val totalQty = oldQty + quantity
                val newAvg = ((oldQty * oldAvg) + value) / totalQty
                dao.upsertPosition(PositionEntity(symbol = symbol, quantity = totalQty, averagePrice = newAvg))
            } else {
                val remaining = (currentPos?.quantity ?: 0.0) - quantity
                if (remaining <= 0.0001) {
                    dao.deletePosition(symbol)
                } else {
                    dao.upsertPosition(currentPos!!.copy(quantity = remaining, updatedAt = System.currentTimeMillis()))
                }
            }

            dao.insertPaperOrder(
                PaperOrderEntity(
                    symbol = symbol,
                    side = side,
                    quantity = quantity,
                    price = price,
                    stopLoss = stopLoss,
                    target = target,
                    estimatedValue = value,
                    dataSourceLabel = "SIMULATED"
                )
            )
            _statusBannerMessage.value = "पेपर ऑर्डर दर्ज: $side $quantity $symbol @ ₹${String.format("%.2f", price)} (SIMULATED)"
            logAudit("TRADING", "PAPER_ORDER", "$side $quantity $symbol @ $price")
        }
    }

    fun togglePaperKillSwitch(enabled: Boolean) {
        viewModelScope.launch {
            val current = dao.getSettings() ?: AppSettingsEntity()
            dao.saveSettings(current.copy(paperTradingKillSwitch = enabled))
            logAudit("TRADING", "KILL_SWITCH", if (enabled) "Paper trading kill switch ON" else "Paper trading kill switch OFF", if (enabled) "BLOCK" else "INFO")
        }
    }

    fun resetPaperPortfolio() {
        viewModelScope.launch {
            dao.clearPaperOrders()
            dao.clearPositions()
            val current = dao.getSettings() ?: AppSettingsEntity()
            dao.saveSettings(current.copy(paperCashInr = 100000.0))
            _statusBannerMessage.value = "पेपर पोर्टफोलियो ₹1,00,000 पर रीसेट किया गया।"
            logAudit("TRADING", "RESET_PORTFOLIO", "Reset paper portfolio to 100000 INR", "WARN")
        }
    }

    // --- Video Studio Storyboard ---
    fun addStoryboardShot(title: String, prompt: String, narrationHi: String, durationSec: Int, aspectRatio: String, resolution: String) {
        if (title.isBlank() || prompt.isBlank()) return
        viewModelScope.launch {
            val nextScene = (storyboardShots.value.maxOfOrNull { it.sceneNumber } ?: 0) + 1
            dao.insertShot(
                StoryboardShotEntity(
                    sceneNumber = nextScene,
                    title = title.trim(),
                    visualPrompt = prompt.trim(),
                    narrationHi = narrationHi.trim(),
                    durationSeconds = durationSec.coerceIn(2, 60),
                    aspectRatio = aspectRatio,
                    resolution = resolution
                )
            )
            logAudit("VIDEO", "ADD_SHOT", "Added scene #$nextScene: $title")
        }
    }

    fun deleteStoryboardShot(shot: StoryboardShotEntity) {
        viewModelScope.launch {
            dao.deleteShot(shot)
            logAudit("VIDEO", "DELETE_SHOT", "Deleted scene #${shot.sceneNumber}")
        }
    }

    // --- Business Notes ---
    fun addNote(title: String, body: String, category: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            dao.insertNote(NoteEntity(title = title.trim(), body = body.trim(), category = category))
            logAudit("BUSINESS", "ADD_NOTE", "Saved note: $title")
        }
    }

    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch {
            dao.deleteNote(note)
            logAudit("BUSINESS", "DELETE_NOTE", "Deleted note: ${note.title}", "WARN")
        }
    }

    suspend fun buildNotesCsv(): String = withContext(Dispatchers.IO) {
        val allNotes = dao.getAllNotes()
        buildString {
            appendLine("id,title,category,body,updatedAt")
            allNotes.forEach { n ->
                appendLine(
                    listOf(
                        n.id.toString(),
                        FileValidation.escapeCsv(n.title),
                        FileValidation.escapeCsv(n.category),
                        FileValidation.escapeCsv(n.body),
                        n.updatedAt.toString()
                    ).joinToString(",")
                )
            }
        }
    }

    // --- Settings & Privacy ---
    fun updateSettings(transform: (AppSettingsEntity) -> AppSettingsEntity) {
        viewModelScope.launch {
            val current = dao.getSettings() ?: AppSettingsEntity()
            val updated = transform(current)
            dao.saveSettings(updated)
            if (updated.emergencyStop != current.emergencyStop) {
                logAudit(
                    "SECURITY",
                    "EMERGENCY_STOP",
                    if (updated.emergencyStop) "Global Emergency Stop ACTIVATED" else "Global Emergency Stop RELEASED",
                    if (updated.emergencyStop) "BLOCK" else "WARN"
                )
            }
        }
    }

    fun logCustomAudit(module: String, action: String, detail: String, severity: String = "INFO") {
        viewModelScope.launch { logAudit(module, action, detail, severity) }
    }

    suspend fun buildFullExportJson(): String = withContext(Dispatchers.IO) {
        val root = JSONObject()
        root.put("app", "DHANNO AI")
        root.put("storage", "Local Room DB (cloud sync NOT CONNECTED)")
        root.put("exportedAt", System.currentTimeMillis())

        val tasksArr = JSONArray()
        dao.getAllTasks().forEach { t ->
            tasksArr.put(JSONObject().apply {
                put("title", t.title); put("goal", t.goal); put("state", t.state); put("progress", t.progressPercent)
            })
        }
        root.put("tasks", tasksArr)

        val notesArr = JSONArray()
        dao.getAllNotes().forEach { n ->
            notesArr.put(JSONObject().apply {
                put("title", n.title); put("category", n.category); put("body", n.body)
            })
        }
        root.put("notes", notesArr)

        val ordersArr = JSONArray()
        dao.getAllPaperOrders().forEach { o ->
            ordersArr.put(JSONObject().apply {
                put("symbol", o.symbol); put("side", o.side); put("quantity", o.quantity); put("price", o.price); put("source", o.dataSourceLabel)
            })
        }
        root.put("paperOrders", ordersArr)

        val messagesArr = JSONArray()
        dao.getAllMessages().forEach { m ->
            messagesArr.put(JSONObject().apply {
                put("conversationId", m.conversationId); put("isUser", m.isUser); put("content", m.content)
            })
        }
        root.put("chatMessages", messagesArr)

        val shotsArr = JSONArray()
        dao.getAllShots().forEach { s ->
            shotsArr.put(JSONObject().apply {
                put("scene", s.sceneNumber); put("title", s.title); put("prompt", s.visualPrompt); put("durationSec", s.durationSeconds)
            })
        }
        root.put("storyboardShots", shotsArr)

        val memoriesArr = JSONArray()
        dao.getAllMemories().forEach { mem ->
            memoriesArr.put(JSONObject().apply {
                put("category", mem.category); put("content", mem.content); put("approvedByUser", mem.approvedByUser)
            })
        }
        root.put("approvedMemories", memoriesArr)

        val entriesArr = JSONArray()
        dao.getAllBusinessEntries().forEach { e ->
            entriesArr.put(JSONObject().apply {
                put("type", e.type); put("title", e.title); put("amountInr", e.amountInr); put("category", e.category); put("note", e.note)
            })
        }
        root.put("businessEntries", entriesArr)

        val studioArr = JSONArray()
        dao.getAllStudioHistory().forEach { h ->
            studioArr.put(JSONObject().apply {
                put("studioType", h.studioType); put("promptText", h.promptText); put("aspectRatio", h.aspectRatio)
            })
        }
        root.put("studioPromptHistory", studioArr)

        val queueArr = JSONArray()
        dao.getAllQueuedRequests().forEach { q ->
            queueArr.put(JSONObject().apply {
                put("module", q.module); put("payload", q.payload); put("status", q.status)
            })
        }
        root.put("queuedRequests", queueArr)

        val logsArr = JSONArray()
        dao.getAllAuditLogs().forEach { l ->
            logsArr.put(JSONObject().apply {
                put("module", l.module); put("action", l.action); put("detail", l.detail); put("severity", l.severity)
            })
        }
        root.put("auditLogs", logsArr)
        root.toString(2)
    }

    // --- User-Approved Memory ---
    fun addApprovedMemory(content: String, category: String = "Preference") {
        val clean = content.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.insertMemory(MemoryEntity(content = clean, category = category, approvedByUser = true))
            logAudit("MEMORY", "APPROVED_SAVE", "User approved memory (${category}): ${clean.take(40)}")
            _statusBannerMessage.value = "मेमोरी आपकी अनुमति से सुरक्षित सहेजी गई।"
        }
    }

    fun updateMemory(memory: MemoryEntity, newContent: String, newCategory: String) {
        val clean = newContent.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.updateMemory(memory.copy(content = clean, category = newCategory))
            logAudit("MEMORY", "UPDATE_MEMORY", "Updated memory #${memory.id} (${newCategory})")
            _statusBannerMessage.value = "मेमोरी अपडेट हो गई।"
        }
    }

    fun deleteMemory(memory: MemoryEntity) {
        viewModelScope.launch {
            dao.deleteMemory(memory)
            logAudit("MEMORY", "DELETE_MEMORY", "Deleted memory #${memory.id}", "WARN")
        }
    }

    suspend fun buildMemoriesExportJson(): String = withContext(Dispatchers.IO) {
        val root = JSONObject()
        root.put("app", "DHANNO AI")
        root.put("exportType", "approved_memories")
        root.put("exportedAt", System.currentTimeMillis())
        val arr = JSONArray()
        dao.getAllMemories().forEach { mem ->
            arr.put(JSONObject().apply {
                put("id", mem.id)
                put("category", mem.category)
                put("content", mem.content)
                put("approvedByUser", mem.approvedByUser)
                put("createdAt", mem.createdAt)
            })
        }
        root.put("memories", arr)
        root.toString(2)
    }

    // --- Business Income / Expense Ledger ---
    fun addBusinessEntry(type: String, title: String, amountInr: Double, category: String, note: String) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty() || amountInr <= 0.0) return
        viewModelScope.launch {
            dao.insertBusinessEntry(
                BusinessEntryEntity(
                    type = type,
                    title = cleanTitle,
                    amountInr = amountInr,
                    category = category.trim().ifBlank { "General" },
                    note = note.trim()
                )
            )
            logAudit("BUSINESS", "ADD_ENTRY", "$type ₹$amountInr — $cleanTitle")
            _statusBannerMessage.value = if (type == "INCOME") "आय प्रविष्टि सहेजी गई।" else "व्यय प्रविष्टि सहेजी गई।"
        }
    }

    fun deleteBusinessEntry(entry: BusinessEntryEntity) {
        viewModelScope.launch {
            dao.deleteBusinessEntry(entry)
            logAudit("BUSINESS", "DELETE_ENTRY", "Deleted entry #${entry.id}: ${entry.title}", "WARN")
        }
    }

    // --- Photo / Video Prompt History ---
    fun saveStudioPrompt(studioType: String, promptText: String, aspectRatio: String) {
        val clean = promptText.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.insertStudioHistory(
                StudioPromptHistoryEntity(
                    studioType = studioType,
                    promptText = clean,
                    aspectRatio = aspectRatio
                )
            )
            logAudit("STUDIO", "SAVE_PROMPT", "$studioType ($aspectRatio): ${clean.take(40)}")
            _statusBannerMessage.value = "प्रॉम्प्ट हिस्ट्री में सहेजा गया।"
        }
    }

    fun deleteStudioPrompt(item: StudioPromptHistoryEntity) {
        viewModelScope.launch {
            dao.deleteStudioHistory(item)
            logAudit("STUDIO", "DELETE_PROMPT", "Deleted prompt #${item.id}", "WARN")
        }
    }

    // --- Offline Request Queue ---
    fun queueOfflineRequest(module: String, payload: String) {
        val clean = payload.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.insertQueuedRequest(
                QueuedRequestEntity(module = module, payload = clean, status = "QUEUED")
            )
            logAudit("OFFLINE", "QUEUED_REQUEST", "$module: ${clean.take(40)}")
            _statusBannerMessage.value = "अनुरोध ऑफ़लाइन कतार में सहेजा गया। इंटरनेट आने पर Help & Activity से पुनः चलाएँ।"
        }
    }

    fun retryQueuedRequest(req: QueuedRequestEntity) {
        viewModelScope.launch {
            if (req.module == "CHAT") {
                sendChatMessage(req.payload)
                dao.updateQueuedRequest(req.copy(status = "PROCESSED"))
                logAudit("OFFLINE", "RETRY_QUEUED", "Processed queued CHAT #${req.id}")
                _statusBannerMessage.value = "कतारबद्ध अनुरोध चैट में भेजा गया (लोकल ऑफ़लाइन उत्तर)।"
            } else {
                dao.updateQueuedRequest(req.copy(status = "PROCESSED"))
                logAudit("OFFLINE", "RETRY_QUEUED", "Marked #${req.id} processed (${req.module})")
                _statusBannerMessage.value = "कतारबद्ध अनुरोध अद्यतन किया गया।"
            }
        }
    }

    fun deleteQueuedRequest(req: QueuedRequestEntity) {
        viewModelScope.launch {
            dao.deleteQueuedRequest(req)
            logAudit("OFFLINE", "DELETE_QUEUED", "Deleted queued request #${req.id}", "WARN")
        }
    }

    fun wipeAllUserData() {
        viewModelScope.launch {
            dao.clearAllMessages()
            dao.clearAllConversations()
            dao.clearAllTasks()
            dao.clearAllNotes()
            dao.clearAllShots()
            dao.clearPaperOrders()
            dao.clearPositions()
            dao.clearAllMemories()
            dao.clearAllBusinessEntries()
            dao.clearAllStudioHistory()
            dao.clearAllQueuedRequests()
            dao.clearAllAuditLogs()
            val current = dao.getSettings() ?: AppSettingsEntity()
            dao.saveSettings(current.copy(paperCashInr = 100000.0, emergencyStop = false))
            _activeConversationId.value = null
            createConversation("नमस्ते धन्नो")
            logAudit("PRIVACY", "WIPE_DATA", "User wiped all local app data", "WARN")
            _statusBannerMessage.value = "सारा लोकल डेटा हटा दिया गया है।"
        }
    }
}
