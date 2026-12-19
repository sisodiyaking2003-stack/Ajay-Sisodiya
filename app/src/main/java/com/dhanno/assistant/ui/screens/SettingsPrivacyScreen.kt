package com.dhanno.assistant.ui.screens

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.AppSettingsEntity
import com.dhanno.assistant.data.model.AuditLogEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.components.ApprovalDialog
import com.dhanno.assistant.ui.components.ConnectionStatusChip
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.theme.MonoFontFamily
import com.dhanno.assistant.ui.theme.StatusBlocked
import kotlinx.coroutines.launch

@Composable
fun SettingsPrivacyScreen(
    settings: AppSettingsEntity,
    isOnline: Boolean,
    auditLogs: List<AuditLogEntity>,
    onBack: () -> Unit,
    onUpdateSettings: ((AppSettingsEntity) -> AppSettingsEntity) -> Unit,
    onBuildExportJson: suspend () -> String,
    onWipeAllData: () -> Unit,
    onNotice: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var confirmWipe by remember { mutableStateOf(false) }

    val jsonExporter = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            runCatching {
                val json = onBuildExportJson()
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(json.toByteArray(Charsets.UTF_8))
                }
            }.onSuccess {
                onNotice("सारा डेटा JSON फाइल में एक्सपोर्ट हो गया।")
            }.onFailure {
                onNotice("एक्सपोर्ट विफल: ${it.localizedMessage}")
            }
        }
    }

    val healthMatrix = remember {
        listOf(
            "Local Room Database" to ServiceStatus.WORKING,
            "Task Planner & Policy Gate" to ServiceStatus.WORKING,
            "Voice (Speech + Hindi TTS)" to ServiceStatus.WORKING,
            "Photo Studio (Local Edit)" to ServiceStatus.LIMITED,
            "Video Studio (Storyboard)" to ServiceStatus.LIMITED,
            "Paper Trading (Simulated)" to ServiceStatus.DEMO_ONLY,
            "Firebase AI Logic (Gemini)" to ServiceStatus.NOT_CONNECTED,
            "Firestore Cloud Sync / Auth" to ServiceStatus.NOT_CONNECTED,
            "Real Broker API" to ServiceStatus.NOT_CONNECTED,
            "Cloud Video Renderer (MP4)" to ServiceStatus.NOT_CONNECTED
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.SETTINGS.title,
            subtitle = "गोपनीयता, भाषा, डेटा एक्सपोर्ट और ऑडिट लॉग",
            status = ServiceStatus.WORKING,
            onBack = onBack,
            actions = { ConnectionStatusChip(isOnline = isOnline) }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                DhannoCard(borderColor = if (settings.emergencyStop) StatusBlocked else MaterialTheme.colorScheme.outlineVariant) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("आपातकालीन रोक (Emergency Stop)", style = MaterialTheme.typography.titleMedium, color = if (settings.emergencyStop) StatusBlocked else MaterialTheme.colorScheme.onSurface)
                            Text("चालू होने पर चैट, टास्क मंजूरी और पेपर ऑर्डर रुक जाएँगे।", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = settings.emergencyStop,
                            onCheckedChange = { checked -> onUpdateSettings { it.copy(emergencyStop = checked) } },
                            modifier = Modifier.testTag("settings_emergency_switch")
                        )
                    }
                }
            }

            item {
                DhannoCard {
                    Text("भाषा और दिखने का तरीका", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("HI" to "हिंदी", "HINGLISH" to "Hinglish", "EN" to "English").forEach { (code, label) ->
                            FilterChip(
                                selected = settings.language == code,
                                onClick = { onUpdateSettings { it.copy(language = code) } },
                                label = { Text(label) }
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("डार्क थीम (Dark Mode)")
                        Switch(
                            checked = settings.darkTheme,
                            onCheckedChange = { dark -> onUpdateSettings { it.copy(darkTheme = dark) } }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("AI उत्तर अपने आप बोलें (Auto TTS)")
                        Switch(
                            checked = settings.autoSpeakReplies,
                            onCheckedChange = { auto -> onUpdateSettings { it.copy(autoSpeakReplies = auto) } },
                            modifier = Modifier.testTag("settings_autospeak_switch")
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("वॉइस गति (TTS Rate): ${String.format("%.2f", settings.ttsRate)}", style = MaterialTheme.typography.bodySmall)
                    Slider(
                        value = settings.ttsRate,
                        onValueChange = { r -> onUpdateSettings { it.copy(ttsRate = r) } },
                        valueRange = 0.6f..1.5f
                    )
                    Text("वॉइस पिच (TTS Pitch): ${String.format("%.2f", settings.ttsPitch)}", style = MaterialTheme.typography.bodySmall)
                    Slider(
                        value = settings.ttsPitch,
                        onValueChange = { p -> onUpdateSettings { it.copy(ttsPitch = p) } },
                        valueRange = 0.7f..1.4f
                    )
                }
            }

            item {
                DhannoCard {
                    Text("सर्विस हेल्थ और ईमानदार स्थिति", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    healthMatrix.forEach { (name, status) ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(name, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                            StatusBadge(status)
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Text("डेटा नियंत्रण (गोपनीयता)", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { jsonExporter.launch("dhanno_ai_backup.json") },
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("settings_export_json_button")
                    ) { Text("सारा लोकल डेटा JSON में एक्सपोर्ट करें") }
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = { confirmWipe = true },
                        colors = ButtonDefaults.buttonColors(containerColor = StatusBlocked),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("settings_wipe_button")
                    ) { Text("सारा लोकल डेटा हटाएँ") }
                }
            }

            item {
                Text("ऑडिट लॉग (नवीनतम ${auditLogs.size})", style = MaterialTheme.typography.titleMedium)
            }
            items(auditLogs.take(30), key = { it.id }) { log ->
                DhannoCard {
                    Text("[${log.severity}] ${log.module} • ${log.action}", fontFamily = MonoFontFamily, style = MaterialTheme.typography.labelSmall, color = if (log.severity == "BLOCK") StatusBlocked else MaterialTheme.colorScheme.secondary)
                    Text(log.detail, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }

    if (confirmWipe) {
        ApprovalDialog(
            title = "सारा लोकल डेटा हटाएँ?",
            details = "यह चैट इतिहास, टास्क, बिजनेस नोट्स, स्टोरीबोर्ड, पेपर ऑर्डर और ऑडिट लॉग इस डिवाइस से हमेशा के लिए हटा देगा। यह पूर्ववत नहीं किया जा सकता।",
            confirmLabel = "हाँ, सब हटाएँ",
            isDestructive = true,
            onConfirm = {
                onWipeAllData()
                confirmWipe = false
            },
            onDismiss = { confirmWipe = false }
        )
    }
}
