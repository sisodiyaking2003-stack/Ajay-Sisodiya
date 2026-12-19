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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.text.input.KeyboardType
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.BusinessEntryEntity
import com.dhanno.assistant.data.model.NoteEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.EmptyStateView
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.theme.StatusBlocked
import com.dhanno.assistant.ui.theme.StatusWorking
import kotlinx.coroutines.launch

@Composable
fun BusinessScreen(
    notes: List<NoteEntity>,
    entries: List<BusinessEntryEntity>,
    onBack: () -> Unit,
    onAddNote: (String, String, String) -> Unit,
    onDeleteNote: (NoteEntity) -> Unit,
    onAddEntry: (String, String, Double, String, String) -> Unit,
    onDeleteEntry: (BusinessEntryEntity) -> Unit,
    onBuildCsv: suspend () -> String,
    onNotice: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var tabIndex by remember { mutableIntStateOf(0) }
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Business") }

    var entryType by remember { mutableStateOf("INCOME") }
    var entryTitle by remember { mutableStateOf("") }
    var entryAmountText by remember { mutableStateOf("") }
    var entryCategory by remember { mutableStateOf("Sales") }
    var entryNote by remember { mutableStateOf("") }

    val totalIncome = entries.filter { it.type == "INCOME" }.sumOf { it.amountInr }
    val totalExpense = entries.filter { it.type == "EXPENSE" }.sumOf { it.amountInr }
    val netBalance = totalIncome - totalExpense

    val csvExporter = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv")
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            runCatching {
                val csv = onBuildCsv()
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(csv.toByteArray(Charsets.UTF_8))
                }
            }.onSuccess {
                onNotice("बिजनेस नोट्स CSV के रूप में एक्सपोर्ट हो गए।")
            }.onFailure {
                onNotice("CSV एक्सपोर्ट विफल: ${it.localizedMessage}")
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.BUSINESS.title,
            subtitle = "नोट्स, आय/व्यय बही और असली CSV एक्सपोर्ट",
            status = ServiceStatus.WORKING,
            onBack = onBack
        )

        TabRow(selectedTabIndex = tabIndex, containerColor = MaterialTheme.colorScheme.background) {
            Tab(selected = tabIndex == 0, onClick = { tabIndex = 0 }, text = { Text("नोट्स / योजना") })
            Tab(selected = tabIndex == 1, onClick = { tabIndex = 1 }, text = { Text("आय / व्यय बही") })
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (tabIndex == 0) {
            item {
                DhannoCard {
                    Text("नया बिजनेस नोट / योजना", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("शीर्षक") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("business_title_input"),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = body,
                        onValueChange = { body = it },
                        label = { Text("विवरण / एक्शन पॉइंट्स") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("business_body_input"),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Business", "Research", "Idea").forEach { cat ->
                            FilterChip(selected = category == cat, onClick = { category = cat }, label = { Text(cat) })
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                onAddNote(title, body, category)
                                title = ""
                                body = ""
                            },
                            enabled = title.isNotBlank(),
                            modifier = Modifier.weight(1f).height(48.dp).testTag("business_save_button")
                        ) { Text("नोट सहेजें") }
                        OutlinedButton(
                            onClick = { csvExporter.launch("dhanno_business_notes.csv") },
                            enabled = notes.isNotEmpty(),
                            modifier = Modifier.height(48.dp).testTag("business_export_csv_button")
                        ) {
                            Icon(Icons.Default.Download, contentDescription = null)
                            Spacer(Modifier.padding(2.dp))
                            Text("CSV")
                        }
                    }
                }
            }

            if (notes.isEmpty()) {
                item {
                    EmptyStateView(
                        icon = Icons.Default.BusinessCenter,
                        title = "कोई बिजनेस नोट नहीं है",
                        subtitle = "अपनी पहली योजना या रिसर्च नोट जोड़ें — बाद में CSV के रूप में एक्सपोर्ट भी कर सकते हैं।"
                    )
                }
            } else {
                items(notes, key = { it.id }) { note ->
                    DhannoCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(note.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                            IconButton(onClick = { onDeleteNote(note) }) {
                                Icon(Icons.Default.Delete, contentDescription = "नोट हटाएँ", tint = StatusBlocked)
                            }
                        }
                        Text(note.category, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                        Spacer(Modifier.height(4.dp))
                        Text(note.body, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            item {
                DhannoCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("बाहरी कनेक्टर (Gmail / Sheets / CRM)", style = MaterialTheme.typography.titleMedium)
                        StatusBadge(ServiceStatus.NOT_CONNECTED)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "कोई भी ईमेल भेजने, पब्लिश करने या डेटा साझा करने से पहले स्पष्ट पुष्टि अनिवार्य होगी। अभी बाहरी OAuth कनेक्टर जुड़े नहीं हैं।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            } else {
                item {
                    DhannoCard {
                        Text("वित्तीय सारांश (लोकल रिपोर्ट)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text("कुल आय", style = MaterialTheme.typography.labelSmall)
                                Text("₹${String.format("%.2f", totalIncome)}", style = MaterialTheme.typography.titleMedium, color = StatusWorking)
                            }
                            Column {
                                Text("कुल खर्च", style = MaterialTheme.typography.labelSmall)
                                Text("₹${String.format("%.2f", totalExpense)}", style = MaterialTheme.typography.titleMedium, color = StatusBlocked)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("शुद्ध बचत", style = MaterialTheme.typography.labelSmall)
                                Text(
                                    "₹${String.format("%.2f", netBalance)}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (netBalance >= 0) StatusWorking else StatusBlocked
                                )
                            }
                        }
                    }
                }
                item {
                    DhannoCard {
                        Text("नया लेन-देन जोड़ें", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(selected = entryType == "INCOME", onClick = { entryType = "INCOME" }, label = { Text("आय (Income)") })
                            FilterChip(selected = entryType == "EXPENSE", onClick = { entryType = "EXPENSE" }, label = { Text("खर्च (Expense)") })
                        }
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = entryTitle,
                            onValueChange = { entryTitle = it },
                            label = { Text("विवरण / शीर्षक") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("business_entry_title_input"),
                            shape = RoundedCornerShape(14.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = entryAmountText,
                                onValueChange = { entryAmountText = it },
                                label = { Text("राशि (₹)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                singleLine = true,
                                modifier = Modifier.weight(1f).testTag("business_entry_amount_input"),
                                shape = RoundedCornerShape(14.dp)
                            )
                            OutlinedTextField(
                                value = entryCategory,
                                onValueChange = { entryCategory = it },
                                label = { Text("श्रेणी") },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp)
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Button(
                            onClick = {
                                val amt = entryAmountText.toDoubleOrNull() ?: 0.0
                                if (entryTitle.isNotBlank() && amt > 0.0) {
                                    onAddEntry(entryType, entryTitle, amt, entryCategory, entryNote)
                                    entryTitle = ""
                                    entryAmountText = ""
                                    entryNote = ""
                                }
                            },
                            enabled = entryTitle.isNotBlank() && (entryAmountText.toDoubleOrNull() ?: 0.0) > 0.0,
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("business_entry_save_button")
                        ) { Text("लेन-देन दर्ज करें") }
                    }
                }
                items(entries, key = { it.id }) { e ->
                    DhannoCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(e.title, style = MaterialTheme.typography.titleSmall)
                                Text("${e.type} • ${e.category}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text(
                                text = "${if (e.type == "INCOME") "+" else "-"}₹${String.format("%.2f", e.amountInr)}",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (e.type == "INCOME") StatusWorking else StatusBlocked
                            )
                            IconButton(onClick = { onDeleteEntry(e) }) {
                                Icon(Icons.Default.Delete, contentDescription = "लेन-देन हटाएँ", tint = StatusBlocked)
                            }
                        }
                    }
                }
            }
        }
    }
}
