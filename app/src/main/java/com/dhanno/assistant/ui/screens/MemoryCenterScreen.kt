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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.ConversationEntity
import com.dhanno.assistant.data.model.MemoryEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.data.model.TaskEntity
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.EmptyStateView
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.components.TruthBanner
import com.dhanno.assistant.ui.theme.StatusBlocked
import com.dhanno.assistant.ui.theme.StatusWorking
import kotlinx.coroutines.launch

@Composable
fun MemoryCenterScreen(
    memories: List<MemoryEntity>,
    conversations: List<ConversationEntity>,
    tasks: List<TaskEntity>,
    onBack: () -> Unit,
    onAddMemory: (String, String) -> Unit,
    onUpdateMemory: (MemoryEntity, String, String) -> Unit,
    onDeleteMemory: (MemoryEntity) -> Unit,
    onBuildMemoryExportJson: suspend () -> String,
    onNotice: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var memoryInput by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Preference") }
    var consentChecked by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var filterCategory by remember { mutableStateOf("ALL") }
    var editTarget by remember { mutableStateOf<MemoryEntity?>(null) }
    var editContent by remember { mutableStateOf("") }
    var editCategory by remember { mutableStateOf("Preference") }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            runCatching {
                val json = onBuildMemoryExportJson()
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(json.toByteArray(Charsets.UTF_8))
                }
            }.onSuccess {
                onNotice("मेमोरी डेटा JSON फाइल में एक्सपोर्ट हो गया।")
            }.onFailure {
                onNotice("एक्सपोर्ट विफल: ${it.localizedMessage}")
            }
        }
    }

    val filtered = remember(memories, searchQuery, filterCategory) {
        memories.filter { m ->
            val catOk = filterCategory == "ALL" || m.category.equals(filterCategory, ignoreCase = true)
            val qOk = searchQuery.isBlank() || m.content.contains(searchQuery, ignoreCase = true) ||
                m.category.contains(searchQuery, ignoreCase = true)
            catOk && qOk
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.MEMORY.title,
            subtitle = "केवल आपकी अनुमति से सहेजी गई लोकल मेमोरी",
            status = ServiceStatus.WORKING,
            onBack = onBack,
            actions = {
                IconButton(
                    onClick = { exportLauncher.launch("dhanno_memories.json") },
                    modifier = Modifier.testTag("memory_export_button")
                ) {
                    Icon(Icons.Default.Download, contentDescription = "मेमोरी एक्सपोर्ट करें")
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                TruthBanner(
                    text = "स्थायी स्टोरेज: अभी सभी यादें केवल इस डिवाइस (Room DB) में सुरक्षित हैं। क्लाउड सिंक अभी NOT CONNECTED है — बिना आपकी मंजूरी कोई तथ्य सेव नहीं होता।",
                    status = ServiceStatus.LIMITED
                )
            }

            item {
                DhannoCard {
                    Text("नई मेमोरी जोड़ें (आपकी सहमति आवश्यक)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = memoryInput,
                        onValueChange = { memoryInput = it },
                        label = { Text("पसंद, तथ्य या लक्ष्य लिखें") },
                        placeholder = { Text("उदा: मुझे छोटे हिंदी उत्तर पसंद हैं") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth().testTag("memory_input"),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Preference", "Fact", "Goal").forEach { cat ->
                            FilterChip(
                                selected = selectedCategory == cat,
                                onClick = { selectedCategory = cat },
                                label = { Text(cat) }
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = consentChecked,
                            onCheckedChange = { consentChecked = it },
                            modifier = Modifier.testTag("memory_consent_checkbox")
                        )
                        Text(
                            text = "मैं इस तथ्य को लोकल मेमोरी में सहेजने की अनुमति देता/देती हूँ।",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Button(
                        onClick = {
                            onAddMemory(memoryInput, selectedCategory)
                            memoryInput = ""
                            consentChecked = false
                        },
                        enabled = memoryInput.isNotBlank() && consentChecked,
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("memory_save_button")
                    ) {
                        Text("स्वीकृत मेमोरी सहेजें")
                    }
                }
            }

            item {
                DhannoCard {
                    Text("बातचीत और टास्क सारांश", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("सहेजी गई चैट: ${conversations.size}", style = MaterialTheme.typography.bodySmall)
                        Text("मेमोरी आइटम: ${memories.size}", style = MaterialTheme.typography.bodySmall, color = StatusWorking)
                    }
                    val completedTasks = tasks.count { it.progressPercent == 100 }
                    Text(
                        "टास्क प्रगति: $completedTasks / ${tasks.size} पूरे हुए",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("क्लाउड बैकअप (Firestore)", style = MaterialTheme.typography.bodySmall)
                        StatusBadge(ServiceStatus.NOT_CONNECTED)
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("मेमोरी खोजें...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("memory_search_input"),
                    shape = RoundedCornerShape(14.dp)
                )
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("ALL", "Preference", "Fact", "Goal").forEach { cat ->
                        FilterChip(
                            selected = filterCategory == cat,
                            onClick = { filterCategory = cat },
                            label = { Text(cat) }
                        )
                    }
                }
            }

            if (filtered.isEmpty()) {
                item {
                    EmptyStateView(
                        icon = Icons.Default.Psychology,
                        title = "कोई मेमोरी नहीं मिली",
                        subtitle = "ऊपर अपनी पहली पसंद या लक्ष्य जोड़ें — चैट उत्तर उन्हें ध्यान में रखकर बनेंगे।"
                    )
                }
            } else {
                items(filtered, key = { it.id }) { mem ->
                    DhannoCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = mem.category,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Row {
                                IconButton(
                                    onClick = {
                                        editTarget = mem
                                        editContent = mem.content
                                        editCategory = mem.category
                                    }
                                ) {
                                    Icon(Icons.Default.Edit, contentDescription = "मेमोरी संपादित करें", modifier = Modifier.size(18.dp))
                                }
                                IconButton(onClick = { onDeleteMemory(mem) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "मेमोरी हटाएँ", tint = StatusBlocked, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                        Text(mem.content, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = if (mem.approvedByUser) "यूज़र-स्वीकृत • लोकल Room" else "समीक्षा बाकी",
                            style = MaterialTheme.typography.labelSmall,
                            color = StatusWorking
                        )
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = { exportLauncher.launch("dhanno_memories.json") },
                    enabled = memories.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text("मेमोरी JSON में एक्सपोर्ट करें")
                }
            }
        }
    }

    editTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { editTarget = null },
            title = { Text("मेमोरी संपादित करें") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = editContent,
                        onValueChange = { editContent = it },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("Preference", "Fact", "Goal").forEach { cat ->
                            FilterChip(selected = editCategory == cat, onClick = { editCategory = cat }, label = { Text(cat) })
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateMemory(target, editContent, editCategory)
                        editTarget = null
                    },
                    enabled = editContent.isNotBlank()
                ) { Text("सहेजें") }
            },
            dismissButton = {
                TextButton(onClick = { editTarget = null }) { Text("रद्द करें") }
            }
        )
    }
}
