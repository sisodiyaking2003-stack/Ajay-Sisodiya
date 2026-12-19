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
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.ImprovementEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.components.TruthBanner

@Composable
fun SelfImprovementScreen(
    items: List<ImprovementEntity>,
    onBack: () -> Unit,
    onAddItem: (String, String, String, String) -> Unit,
    onUpdateStatus: (ImprovementEntity, String) -> Unit
) {
    BackHandler(onBack = onBack)

    var title by remember { mutableStateOf("") }
    var impactNote by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("FEEDBACK") }
    var priority by remember { mutableStateOf("MEDIUM") }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.IMPROVE.title,
            subtitle = "सुधार बैकलॉग और स्टेज्ड समीक्षा",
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
                    text = "कोई छिपा हुआ बैकग्राउंड सेल्फ-अपडेटर नहीं चलता। हर अपग्रेड यहाँ बैकलॉग → स्टेज्ड → मंजूरी → रोलबैक की पारदर्शी प्रक्रिया से गुजरता है।",
                    status = ServiceStatus.LIMITED
                )
            }

            item {
                DhannoCard {
                    Text("नई कमी / सुधार प्रस्ताव जोड़ें", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        modifier = Modifier.fillMaxWidth().testTag("improve_title_input"),
                        label = { Text("शीर्षक") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = impactNote,
                        onValueChange = { impactNote = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("प्रभाव / नोट") },
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("ERROR", "FEEDBACK", "CAPABILITY").forEach { cat ->
                            FilterChip(
                                selected = category == cat,
                                onClick = { category = cat },
                                label = { Text(cat) }
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("HIGH", "MEDIUM", "LOW").forEach { p ->
                            FilterChip(
                                selected = priority == p,
                                onClick = { priority = p },
                                label = { Text(p) }
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = {
                            onAddItem(title, category, priority, impactNote)
                            title = ""
                            impactNote = ""
                        },
                        enabled = title.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("improve_add_button")
                    ) {
                        Text("बैकलॉग में जोड़ें")
                    }
                }
            }

            items(items, key = { it.id }) { item ->
                val statusBadge = when (item.status) {
                    "APPROVED", "APPLIED" -> ServiceStatus.WORKING
                    "STAGED" -> ServiceStatus.DEMO_ONLY
                    "ROLLED_BACK" -> ServiceStatus.BLOCKED
                    else -> ServiceStatus.LIMITED
                }
                DhannoCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(item.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                        StatusBadge(status = statusBadge)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "${item.category} • प्राथमिकता: ${item.priority} • स्थिति: ${item.status}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(item.impactNote, style = MaterialTheme.typography.bodySmall)
                    Text("सुरक्षा: ${item.securityImpact}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("लागत: ${item.costImpact}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (item.status == "BACKLOG") {
                            OutlinedButton(onClick = { onUpdateStatus(item, "STAGED") }, modifier = Modifier.height(48.dp)) {
                                Text("स्टेज करें")
                            }
                        }
                        if (item.status == "STAGED") {
                            Button(onClick = { onUpdateStatus(item, "APPROVED") }, modifier = Modifier.height(48.dp)) {
                                Text("मंजूरी दें")
                            }
                        }
                        if (item.status == "APPROVED") {
                            OutlinedButton(onClick = { onUpdateStatus(item, "ROLLED_BACK") }, modifier = Modifier.height(48.dp)) {
                                Text("रोलबैक")
                            }
                        }
                    }
                }
            }
        }
    }
}
