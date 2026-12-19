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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.data.model.TaskEntity
import com.dhanno.assistant.data.model.TaskState
import com.dhanno.assistant.ui.components.ApprovalDialog
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.EmptyStateView
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.theme.StatusBlocked
import com.dhanno.assistant.ui.theme.StatusLimited
import com.dhanno.assistant.ui.theme.StatusWorking

@Composable
fun TaskCenterScreen(
    tasks: List<TaskEntity>,
    onBack: () -> Unit,
    onCreateGoal: (String) -> Unit,
    onToggleStep: (TaskEntity, Int) -> Unit,
    onApproveTask: (TaskEntity) -> Unit,
    onPauseResume: (TaskEntity) -> Unit,
    onCancelTask: (TaskEntity) -> Unit,
    onDeleteTask: (TaskEntity) -> Unit
) {
    BackHandler(onBack = onBack)

    var goalInput by remember { mutableStateOf("") }
    var approvalTarget by remember { mutableStateOf<TaskEntity?>(null) }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.TASKS.title,
            subtitle = "लक्ष्य → योजना → मंजूरी गेट → प्रमाण",
            status = ServiceStatus.WORKING,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                DhannoCard(borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)) {
                    Text("नया लक्ष्य लिखें (हिंदी/English)", style = MaterialTheme.typography.titleSmall)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = goalInput,
                        onValueChange = { goalInput = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("task_goal_input"),
                        placeholder = { Text("उदा: वीडियो स्टोरीबोर्ड बनाओ या WhatsApp संदेश भेजो") },
                        minLines = 2,
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(10.dp))
                    Button(
                        onClick = {
                            if (goalInput.isNotBlank()) {
                                onCreateGoal(goalInput)
                                goalInput = ""
                            }
                        },
                        enabled = goalInput.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("task_create_button")
                    ) {
                        Text("योजना बनाएँ और जोड़ें")
                    }
                }
            }

            if (tasks.isEmpty()) {
                item {
                    EmptyStateView(
                        icon = Icons.Default.Checklist,
                        title = "अभी कोई टास्क नहीं है",
                        subtitle = "ऊपर कोई भी लक्ष्य लिखें — धन्नो सुरक्षित चरण और अनुमति गेट अपने आप तैयार करेगी।"
                    )
                }
            } else {
                items(tasks, key = { it.id }) { task ->
                    val stateEnum = enumValues<TaskState>().firstOrNull { it.name == task.state } ?: TaskState.QUEUED
                    val badgeStatus = when (stateEnum) {
                        TaskState.COMPLETED -> ServiceStatus.WORKING
                        TaskState.WAITING_FOR_APPROVAL -> ServiceStatus.LIMITED
                        TaskState.BLOCKED, TaskState.FAILED, TaskState.CANCELLED -> ServiceStatus.BLOCKED
                        else -> ServiceStatus.DEMO_ONLY
                    }
                    DhannoCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = task.title,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(8.dp))
                            StatusBadge(status = badgeStatus)
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "स्थिति: ${stateEnum.labelHi} (${stateEnum.label}) • जोखिम: ${task.riskLevel}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (task.riskLevel == "HIGH") StatusBlocked
                            else if (task.riskLevel == "MEDIUM") StatusLimited
                            else StatusWorking
                        )
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { task.progressPercent / 100f },
                            modifier = Modifier.fillMaxWidth().height(6.dp)
                        )
                        Spacer(Modifier.height(10.dp))

                        val stepLines = task.stepsText.lines().filter { it.isNotBlank() }
                        stepLines.forEachIndexed { idx, line ->
                            val isDone = line.startsWith("[x] ")
                            val label = line.removePrefix("[x] ").removePrefix("[ ] ")
                            Surface(
                                onClick = { onToggleStep(task, idx) },
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (isDone) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
                                        contentDescription = if (isDone) "पूरा हुआ" else "बाकी",
                                        tint = if (isDone) StatusWorking else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        if (task.requiresApproval) {
                            Spacer(Modifier.height(8.dp))
                            Button(
                                onClick = { approvalTarget = task },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("task_approve_${task.id}")
                            ) {
                                Icon(Icons.Default.Shield, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("मंजूरी समीक्षा (${task.approvalReason})")
                            }
                        }

                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "लॉग: ${task.logsText}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (task.evidenceText.isNotBlank()) {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "प्रमाण: ${task.evidenceText}",
                                style = MaterialTheme.typography.labelSmall,
                                color = StatusWorking
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedButton(
                                onClick = { onPauseResume(task) },
                                modifier = Modifier.height(48.dp)
                            ) {
                                Icon(
                                    imageVector = if (task.isPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                                    contentDescription = if (task.isPaused) "फिर शुरू करें" else "रोकें",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(if (task.isPaused) "जारी" else "रोकें")
                            }
                            OutlinedButton(
                                onClick = { onCancelTask(task) },
                                modifier = Modifier.height(48.dp)
                            ) {
                                Icon(Icons.Default.Cancel, contentDescription = "रद्द करें", modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("रद्द")
                            }
                            Spacer(Modifier.weight(1f))
                            IconButton(onClick = { onDeleteTask(task) }) {
                                Icon(Icons.Default.Delete, contentDescription = "टास्क हटाएँ", tint = StatusBlocked)
                            }
                        }
                    }
                }
            }
        }
    }

    approvalTarget?.let { t ->
        ApprovalDialog(
            title = "संवेदनशील कार्य की मंजूरी",
            details = "टास्क: ${t.goal}\nकारण: ${t.approvalReason}\nजोखिम स्तर: ${t.riskLevel}\n\nध्यान दें: यह केवल स्थानीय योजना को चालू करेगा; कोई असली बाहरी भुगतान/कॉल/संदेश नहीं भेजा जाएगा।",
            onConfirm = {
                onApproveTask(t)
                approvalTarget = null
            },
            onDismiss = { approvalTarget = null }
        )
    }
}
