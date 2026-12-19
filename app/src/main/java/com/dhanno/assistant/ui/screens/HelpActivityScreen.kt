package com.dhanno.assistant.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.AuditLogEntity
import com.dhanno.assistant.data.model.QueuedRequestEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.components.ConnectionStatusChip
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.theme.MonoFontFamily
import com.dhanno.assistant.ui.theme.StatusBlocked

@Composable
fun HelpActivityScreen(
    isOnline: Boolean,
    auditLogs: List<AuditLogEntity>,
    queuedRequests: List<QueuedRequestEntity>,
    onBack: () -> Unit,
    onRetryQueuedRequest: (QueuedRequestEntity) -> Unit,
    onDeleteQueuedRequest: (QueuedRequestEntity) -> Unit
) {
    BackHandler(onBack = onBack)

    var searchQuery by remember { mutableStateOf("") }
    val filteredLogs = remember(auditLogs, searchQuery) {
        auditLogs.filter {
            searchQuery.isBlank() ||
                it.module.contains(searchQuery, ignoreCase = true) ||
                it.action.contains(searchQuery, ignoreCase = true) ||
                it.detail.contains(searchQuery, ignoreCase = true)
        }
    }

    val setupChecklist = remember {
        listOf(
            "Gemini API (Firebase AI Logic)" to "AI Studio में Firebase सेटअप स्वीकृत करें; कोई API की APK में नहीं रखी जाती।",
            "Cloud Sync & Login (Firestore)" to "Google Sign-In (Credential Manager) + zero-trust Firestore rules सक्रिय करें।",
            "Image / Video Generation API" to "क्लाउड रेंडरर या Firebase AI Logic (+ Blaze) आवश्यक है; अभी नकली आउटपुट नहीं बनता।",
            "Live Broker / Market API" to "केवल सर्वर-साइड OAuth व हर ऑर्डर की अलग पुष्टि के साथ ही जुड़ना चाहिए।",
            "Android Permissions" to "RECORD_AUDIO केवल बोलने पर, POST_NOTIFICATIONS वैकल्पिक, Photo Picker बिना स्टोरेज परमिशन के।"
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.HELP.title,
            subtitle = "सेटअप गाइड, ऑफ़लाइन कतार और गतिविधि इतिहास",
            status = ServiceStatus.WORKING,
            onBack = onBack,
            actions = {
                ConnectionStatusChip(isOnline = isOnline, queuedCount = queuedRequests.count { it.status == "QUEUED" })
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                DhannoCard {
                    Text("आवश्यक सेटअप और API गाइड", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "DHANNO AI कभी किसी अधूरी या बिना API की सेवा को 'WORKING' नहीं बताती। नीचे हर बाहरी सेवा की असली ज़रूरत दी गई है:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(10.dp))
                    setupChecklist.forEach { (title, desc) ->
                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                                StatusBadge(
                                    if (title.startsWith("Android")) ServiceStatus.WORKING else ServiceStatus.NOT_CONNECTED
                                )
                            }
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Text("ऑफ़लाइन कतार (Queued Requests: ${queuedRequests.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "जब इंटरनेट बंद होता है, ऑनलाइन अनुरोध यहाँ सुरक्षित रहते हैं और नेटवर्क आने पर आप उन्हें दोबारा चला सकते हैं।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (queuedRequests.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        queuedRequests.forEach { req ->
                            Column(modifier = Modifier.padding(vertical = 6.dp)) {
                                Text("[${req.status}] ${req.module}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                Text(req.payload, style = MaterialTheme.typography.bodySmall)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(
                                        onClick = { onRetryQueuedRequest(req) },
                                        modifier = Modifier.height(48.dp)
                                    ) { Text("चलाएँ") }
                                    Button(
                                        onClick = { onDeleteQueuedRequest(req) },
                                        modifier = Modifier.height(48.dp)
                                    ) { Text("हटाएँ") }
                                }
                            }
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Text("APK बिल्ड और Gemini स्थिति", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Package: com.dhanno.assistant • minSdk: 26\n${com.dhanno.assistant.data.ai.GeminiConfig.statusMessageHi}\n\n./gradlew :app:testDebugUnitTest\n./gradlew :app:assembleDebug\ncp app/build/outputs/apk/debug/app-debug.apk DHANNO_AI.apk",
                        fontFamily = MonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            item {
                Text("गतिविधि इतिहास / Audit Log (${filteredLogs.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("मॉड्यूल या क्रिया खोजें...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("help_log_search_input"),
                    shape = RoundedCornerShape(14.dp)
                )
            }

            items(filteredLogs.take(60), key = { it.id }) { log ->
                DhannoCard {
                    Text(
                        text = "[${log.severity}] ${log.module} • ${log.action}",
                        fontFamily = MonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (log.severity == "BLOCK") StatusBlocked else MaterialTheme.colorScheme.secondary
                    )
                    Text(log.detail, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
