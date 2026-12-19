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
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.ui.platform.LocalContext
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.data.model.ToolEntity
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.components.TruthBanner
import com.dhanno.assistant.ui.theme.MonoFontFamily

@Composable
fun ToolWorkshopScreen(
    tools: List<ToolEntity>,
    onBack: () -> Unit,
    onGenerateTool: (String, String, String) -> Unit,
    onScanTool: (ToolEntity) -> Unit,
    onRollbackTool: (ToolEntity) -> Unit,
    onNotice: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    var pendingExportCode by remember { mutableStateOf("") }
    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/plain")
    ) { uri ->
        if (uri == null || pendingExportCode.isBlank()) return@rememberLauncherForActivityResult
        runCatching {
            context.contentResolver.openOutputStream(uri)?.use { out ->
                out.write(pendingExportCode.toByteArray(Charsets.UTF_8))
            }
        }.onSuccess {
            onNotice("कोड टेम्पलेट सफलतापूर्वक एक्सपोर्ट हो गया।")
        }.onFailure {
            onNotice("एक्सपोर्ट विफल: ${it.localizedMessage}")
        }
    }

    var toolName by remember { mutableStateOf("") }
    var toolPurpose by remember { mutableStateOf("") }
    var toolPermissions by remember { mutableStateOf("None (sandbox draft)") }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.TOOLS.title,
            subtitle = "रजिस्ट्री, तुलना और सुरक्षित ड्राफ्ट टेम्पलेट",
            status = ServiceStatus.LIMITED,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                TruthBanner(
                    text = "सुरक्षा नीति: जनरेट किया गया कोड कभी भी सीधे निष्पादित (execute) नहीं होता। यह केवल अलग ड्राफ्ट टेम्पलेट के रूप में सहेजा और स्टैटिक रूप से स्कैन किया जाता है।",
                    status = ServiceStatus.LIMITED
                )
            }

            item {
                DhannoCard(borderColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)) {
                    Text("नया यूटिलिटी / प्रोजेक्ट ड्राफ्ट बनाएँ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "Compose Screen" to "Reusable Material 3 Kotlin screen template",
                            "REST API Client" to "Safe backend API interface example (no key in APK)",
                            "HTML Web Page" to "Responsive Hindi/English landing prototype",
                            "README Docs" to "Project documentation & APK build steps"
                        ).forEach { (n, p) ->
                            FilterChip(
                                selected = toolName == n,
                                onClick = {
                                    toolName = n
                                    toolPurpose = p
                                },
                                label = { Text(n) }
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = toolName,
                        onValueChange = { toolName = it },
                        modifier = Modifier.fillMaxWidth().testTag("tool_name_input"),
                        label = { Text("टूल का नाम") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = toolPurpose,
                        onValueChange = { toolPurpose = it },
                        modifier = Modifier.fillMaxWidth().testTag("tool_purpose_input"),
                        label = { Text("उद्देश्य") },
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = toolPermissions,
                        onValueChange = { toolPermissions = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("आवश्यक अनुमतियाँ (न्यूनतम)") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(10.dp))
                    Button(
                        onClick = {
                            onGenerateTool(toolName, toolPurpose, toolPermissions)
                            toolName = ""
                            toolPurpose = ""
                        },
                        enabled = toolName.isNotBlank() && toolPurpose.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("tool_generate_button")
                    ) {
                        Text("ड्राफ्ट टेम्पलेट बनाएँ और स्कैन करें")
                    }
                }
            }

            items(tools, key = { it.id }) { tool ->
                val badge = enumValues<ServiceStatus>().firstOrNull { it.name == tool.status } ?: ServiceStatus.NOT_CONNECTED
                DhannoCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(tool.name, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                        StatusBadge(status = badge)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(tool.purpose, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "v${tool.version} • स्वास्थ्य: ${tool.health} • सुरक्षा: ${tool.securityScore}/10 • विश्वसनीयता: ${tool.reliabilityScore}/10 • लागत: ${tool.costTier}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "अनुमतियाँ: ${tool.permissions} • संगतता: ${tool.compatibility}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (tool.generatedCode.isNotBlank()) {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = tool.generatedCode,
                            fontFamily = MonoFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    val cb = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                    cb.setPrimaryClip(ClipData.newPlainText(tool.name, tool.generatedCode))
                                    onNotice("${tool.name} का कोड कॉपी हो गया।")
                                },
                                modifier = Modifier.height(48.dp)
                            ) { Text("Copy") }
                            OutlinedButton(
                                onClick = {
                                    pendingExportCode = tool.generatedCode
                                    val safeName = tool.name.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
                                    exportLauncher.launch("${safeName.ifBlank { "dhanno_tool" }}.kt")
                                },
                                modifier = Modifier.height(48.dp)
                            ) { Text("Export") }
                            OutlinedButton(
                                onClick = { onScanTool(tool) },
                                modifier = Modifier.height(48.dp)
                            ) { Text("सुरक्षा जाँच") }
                            if (tool.previousCodeBackup.isNotBlank()) {
                                OutlinedButton(
                                    onClick = { onRollbackTool(tool) },
                                    modifier = Modifier.height(48.dp)
                                ) { Text("रोलबैक") }
                            }
                        }
                    }
                }
            }
        }
    }
}
