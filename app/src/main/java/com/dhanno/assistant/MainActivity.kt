package com.dhanno.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.AvatarVisualState
import com.dhanno.assistant.data.model.TaskState
import com.dhanno.assistant.ui.DhannoViewModel
import com.dhanno.assistant.ui.screens.BusinessScreen
import com.dhanno.assistant.ui.screens.ChatScreen
import com.dhanno.assistant.ui.screens.HelpActivityScreen
import com.dhanno.assistant.ui.screens.HomeScreen
import com.dhanno.assistant.ui.screens.MemoryCenterScreen
import com.dhanno.assistant.ui.screens.PhoneCompanionScreen
import com.dhanno.assistant.ui.screens.PhotoStudioScreen
import com.dhanno.assistant.ui.screens.SelfImprovementScreen
import com.dhanno.assistant.ui.screens.SettingsPrivacyScreen
import com.dhanno.assistant.ui.screens.TaskCenterScreen
import com.dhanno.assistant.ui.screens.ToolWorkshopScreen
import com.dhanno.assistant.ui.screens.TradingWorkspaceScreen
import com.dhanno.assistant.ui.screens.VideoStudioScreen
import com.dhanno.assistant.ui.screens.VoiceAssistantScreen
import com.dhanno.assistant.ui.theme.DhannoTheme
import com.dhanno.assistant.ui.voice.DhannoVoiceController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: DhannoViewModel = viewModel()
            val settings by viewModel.settings.collectAsStateWithLifecycle()
            DhannoTheme(darkTheme = settings.darkTheme) {
                DhannoRootApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
private fun DhannoRootApp(viewModel: DhannoViewModel) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val conversations by viewModel.conversations.collectAsStateWithLifecycle()
    val activeConvId by viewModel.activeConversationId.collectAsStateWithLifecycle()
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val isChatBusy by viewModel.isChatBusy.collectAsStateWithLifecycle()
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()
    val tools by viewModel.tools.collectAsStateWithLifecycle()
    val improvements by viewModel.improvements.collectAsStateWithLifecycle()
    val orders by viewModel.paperOrders.collectAsStateWithLifecycle()
    val positions by viewModel.positions.collectAsStateWithLifecycle()
    val notes by viewModel.notes.collectAsStateWithLifecycle()
    val businessEntries by viewModel.businessEntries.collectAsStateWithLifecycle()
    val shots by viewModel.storyboardShots.collectAsStateWithLifecycle()
    val studioHistory by viewModel.studioHistory.collectAsStateWithLifecycle()
    val auditLogs by viewModel.auditLogs.collectAsStateWithLifecycle()
    val memories by viewModel.memories.collectAsStateWithLifecycle()
    val queuedRequests by viewModel.queuedRequests.collectAsStateWithLifecycle()
    val isOnline by viewModel.isOnline.collectAsStateWithLifecycle()
    val pendingSpeakText by viewModel.pendingSpeakText.collectAsStateWithLifecycle()
    val bannerMessage by viewModel.statusBannerMessage.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val voiceController = remember(context) { DhannoVoiceController(context) }
    val ttsReady by voiceController.isReady.collectAsStateWithLifecycle()
    val isSpeaking by voiceController.isSpeaking.collectAsStateWithLifecycle()
    val ttsStatusText by voiceController.statusText.collectAsStateWithLifecycle()

    DisposableEffect(voiceController) {
        onDispose { voiceController.shutdown() }
    }

    LaunchedEffect(pendingSpeakText, settings.autoSpeakReplies, ttsReady) {
        val text = pendingSpeakText ?: return@LaunchedEffect
        if (settings.autoSpeakReplies && ttsReady) {
            voiceController.speak(
                text = text,
                languageCode = settings.language,
                rate = settings.ttsRate,
                pitch = settings.ttsPitch
            )
            viewModel.clearPendingSpeak()
        } else if (!settings.autoSpeakReplies) {
            viewModel.clearPendingSpeak()
        }
    }

    val queuedCount = remember(queuedRequests) {
        queuedRequests.count { it.status == "QUEUED" }
    }
    val avatarState = when {
        isSpeaking -> AvatarVisualState.SPEAKING
        isChatBusy -> AvatarVisualState.THINKING
        else -> AvatarVisualState.IDLE
    }

    var currentRouteName by rememberSaveable { mutableStateOf(AppScreen.HOME.name) }
    val currentScreen = enumValues<AppScreen>().firstOrNull { it.name == currentRouteName } ?: AppScreen.HOME
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(bannerMessage) {
        val msg = bannerMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.clearBanner()
    }

    val navItems = remember {
        listOf(
            Triple(AppScreen.HOME, "होम", Icons.Default.Home),
            Triple(AppScreen.CHAT, "चैट", Icons.AutoMirrored.Filled.Chat),
            Triple(AppScreen.TASKS, "टास्क", Icons.Default.Checklist),
            Triple(AppScreen.TRADING, "ट्रेडिंग", Icons.Default.ShowChart),
            Triple(AppScreen.SETTINGS, "सेटिंग्स", Icons.Default.Settings)
        )
    }

    val navigate: (AppScreen) -> Unit = { target ->
        currentRouteName = target.name
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        navItems.forEach { (screen, label, icon) ->
                            NavigationBarItem(
                                selected = currentScreen == screen,
                                onClick = { navigate(screen) },
                                icon = { Icon(icon, contentDescription = label) },
                                label = { Text(label, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                        navItems.forEach { (screen, label, icon) ->
                            NavigationRailItem(
                                selected = currentScreen == screen,
                                onClick = { navigate(screen) },
                                icon = { Icon(icon, contentDescription = label) },
                                label = { Text(label, maxLines = 1, softWrap = false) }
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Box(modifier = Modifier.widthIn(max = 720.dp).fillMaxSize()) {
                        when (currentScreen) {
                            AppScreen.HOME -> HomeScreen(
                                emergencyStop = settings.emergencyStop,
                                isOnline = isOnline,
                                queuedCount = queuedCount,
                                avatarState = avatarState,
                                taskCount = tasks.size,
                                pendingApprovalCount = tasks.count { it.requiresApproval },
                                onNavigate = navigate,
                                onQuickGoalSubmit = { viewModel.addGoalTask(it) },
                                onToggleEmergencyStop = { enabled ->
                                    viewModel.updateSettings { it.copy(emergencyStop = enabled) }
                                }
                            )
                            AppScreen.CHAT -> ChatScreen(
                                conversations = conversations,
                                activeConversationId = activeConvId,
                                messages = messages,
                                isBusy = isChatBusy,
                                isOnline = isOnline,
                                queuedCount = queuedCount,
                                avatarState = avatarState,
                                emergencyStop = settings.emergencyStop,
                                onBack = { navigate(AppScreen.HOME) },
                                onSelectConversation = { viewModel.selectConversation(it) },
                                onNewConversation = { viewModel.createConversation(it) },
                                onRenameConversation = { id, title -> viewModel.renameConversation(id, title) },
                                onDeleteConversation = { viewModel.deleteConversation(it) },
                                onSendMessage = { text, name, mime, size ->
                                    viewModel.sendChatMessage(text, name, mime, size)
                                },
                                onQueueOfflineRequest = { payload ->
                                    viewModel.queueOfflineRequest("CHAT", payload)
                                },
                                onSpeakText = { text ->
                                    voiceController.speak(text, settings.language, settings.ttsRate, settings.ttsPitch)
                                },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.TASKS -> TaskCenterScreen(
                                tasks = tasks,
                                onBack = { navigate(AppScreen.HOME) },
                                onCreateGoal = { viewModel.addGoalTask(it) },
                                onToggleStep = { t, idx -> viewModel.toggleTaskStep(t, idx) },
                                onApproveTask = { viewModel.approveTask(it) },
                                onPauseResume = { t ->
                                    val nextPaused = !t.isPaused
                                    val nextState = if (nextPaused) TaskState.BLOCKED else TaskState.RUNNING
                                    viewModel.updateTaskState(t, nextState, paused = nextPaused, reason = if (nextPaused) "उपयोगकर्ता द्वारा रोका गया" else "पुनः शुरू")
                                },
                                onCancelTask = { t -> viewModel.updateTaskState(t, TaskState.CANCELLED, paused = false, reason = "उपयोगकर्ता द्वारा रद्द") },
                                onDeleteTask = { viewModel.deleteTask(it) }
                            )
                            AppScreen.TOOLS -> ToolWorkshopScreen(
                                tools = tools,
                                onBack = { navigate(AppScreen.HOME) },
                                onGenerateTool = { n, p, perm -> viewModel.generateAndSaveTool(n, p, perm) },
                                onScanTool = { viewModel.runToolSafetyScan(it) },
                                onRollbackTool = { viewModel.rollbackToolCode(it) },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.IMPROVE -> SelfImprovementScreen(
                                items = improvements,
                                onBack = { navigate(AppScreen.HOME) },
                                onAddItem = { t, c, p, imp -> viewModel.addImprovementItem(t, c, p, imp) },
                                onUpdateStatus = { item, s -> viewModel.updateImprovementStatus(item, s) }
                            )
                            AppScreen.VOICE -> VoiceAssistantScreen(
                                ttsReady = ttsReady,
                                isSpeaking = isSpeaking,
                                ttsStatusText = ttsStatusText,
                                ttsRate = settings.ttsRate,
                                ttsPitch = settings.ttsPitch,
                                onBack = { navigate(AppScreen.HOME) },
                                onSpeakText = { text ->
                                    voiceController.speak(text, settings.language, settings.ttsRate, settings.ttsPitch)
                                },
                                onStopSpeaking = { voiceController.stop() },
                                onSendToChat = { text ->
                                    viewModel.sendChatMessage(text)
                                    navigate(AppScreen.CHAT)
                                }
                            )
                            AppScreen.PHONE -> PhoneCompanionScreen(
                                onBack = { navigate(AppScreen.HOME) },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.TRADING -> TradingWorkspaceScreen(
                                cashInr = settings.paperCashInr,
                                killSwitchActive = settings.paperTradingKillSwitch || settings.emergencyStop,
                                orders = orders,
                                positions = positions,
                                onBack = { navigate(AppScreen.HOME) },
                                onSubmitPaperOrder = { sym, side, qty, price, sl, tgt ->
                                    viewModel.submitPaperOrder(sym, side, qty, price, sl, tgt)
                                },
                                onToggleKillSwitch = { viewModel.togglePaperKillSwitch(it) },
                                onResetPortfolio = { viewModel.resetPaperPortfolio() }
                            )
                            AppScreen.PHOTO -> PhotoStudioScreen(
                                promptHistory = studioHistory,
                                onBack = { navigate(AppScreen.HOME) },
                                onSavePrompt = { prompt, ratio -> viewModel.saveStudioPrompt("PHOTO", prompt, ratio) },
                                onDeletePrompt = { viewModel.deleteStudioPrompt(it) },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.VIDEO -> VideoStudioScreen(
                                shots = shots,
                                onBack = { navigate(AppScreen.HOME) },
                                onAddShot = { t, p, n, d, ar, res -> viewModel.addStoryboardShot(t, p, n, d, ar, res) },
                                onDeleteShot = { viewModel.deleteStoryboardShot(it) }
                            )
                            AppScreen.BUSINESS -> BusinessScreen(
                                notes = notes,
                                entries = businessEntries,
                                onBack = { navigate(AppScreen.HOME) },
                                onAddNote = { t, b, c -> viewModel.addNote(t, b, c) },
                                onDeleteNote = { viewModel.deleteNote(it) },
                                onAddEntry = { type, title, amount, cat, note ->
                                    viewModel.addBusinessEntry(type, title, amount, cat, note)
                                },
                                onDeleteEntry = { viewModel.deleteBusinessEntry(it) },
                                onBuildCsv = { viewModel.buildNotesCsv() },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.MEMORY -> MemoryCenterScreen(
                                memories = memories,
                                conversations = conversations,
                                tasks = tasks,
                                onBack = { navigate(AppScreen.HOME) },
                                onAddMemory = { content, category -> viewModel.addApprovedMemory(content, category) },
                                onUpdateMemory = { mem, content, category -> viewModel.updateMemory(mem, content, category) },
                                onDeleteMemory = { viewModel.deleteMemory(it) },
                                onBuildMemoryExportJson = { viewModel.buildMemoriesExportJson() },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.HELP -> HelpActivityScreen(
                                isOnline = isOnline,
                                auditLogs = auditLogs,
                                queuedRequests = queuedRequests,
                                onBack = { navigate(AppScreen.HOME) },
                                onRetryQueuedRequest = { viewModel.retryQueuedRequest(it) },
                                onDeleteQueuedRequest = { viewModel.deleteQueuedRequest(it) }
                            )
                            AppScreen.SETTINGS -> SettingsPrivacyScreen(
                                settings = settings,
                                isOnline = isOnline,
                                auditLogs = auditLogs,
                                onBack = { navigate(AppScreen.HOME) },
                                onUpdateSettings = { viewModel.updateSettings(it) },
                                onBuildExportJson = { viewModel.buildFullExportJson() },
                                onWipeAllData = { viewModel.wipeAllUserData() },
                                onNotice = { viewModel.postNotice(it) }
                            )
                        }
                    }
                }
            }
        }
    }
}
