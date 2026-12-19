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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import android.content.Intent
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.platform.LocalContext
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.data.model.StoryboardShotEntity
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.EmptyStateView
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.components.TruthBanner
import com.dhanno.assistant.ui.theme.StatusBlocked

@Composable
fun VideoStudioScreen(
    shots: List<StoryboardShotEntity>,
    onBack: () -> Unit,
    onAddShot: (String, String, String, Int, String, String) -> Unit,
    onDeleteShot: (StoryboardShotEntity) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current

    var title by remember { mutableStateOf("") }
    var prompt by remember { mutableStateOf("") }
    var narration by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("5") }
    var aspectRatio by remember { mutableStateOf("16:9") }
    var resolution by remember { mutableStateOf("1080p") }

    val totalSeconds = shots.sumOf { it.durationSeconds }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.VIDEO.title,
            subtitle = "स्टोरीबोर्ड चालू • MP4 रेंडरर बंद",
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
                    text = "स्टोरीबोर्ड, शॉट लिस्ट और प्रॉम्प्ट तैयारी WORKING है। क्लाउड MP4 वीडियो रेंडरर अभी NOT CONNECTED है — कोई नकली MP4 फाइल नहीं बनाई जाएगी।",
                    status = ServiceStatus.LIMITED
                )
            }

            item {
                DhannoCard {
                    Text("नया सीन / शॉट जोड़ें (कुल अवधि: ${totalSeconds}s)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("सीन शीर्षक") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("video_title_input"),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = prompt,
                        onValueChange = { prompt = it },
                        label = { Text("विजुअल प्रॉम्प्ट") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth().testTag("video_prompt_input"),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = narration,
                        onValueChange = { narration = it },
                        label = { Text("हिंदी वॉइसओवर स्क्रिप्ट (वैकल्पिक)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = duration,
                            onValueChange = { duration = it },
                            label = { Text("सेकंड") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        listOf("16:9", "9:16").forEach { ar ->
                            FilterChip(selected = aspectRatio == ar, onClick = { aspectRatio = ar }, label = { Text(ar) })
                        }
                        listOf("720p", "1080p").forEach { res ->
                            FilterChip(selected = resolution == res, onClick = { resolution = res }, label = { Text(res) })
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Button(
                        onClick = {
                            onAddShot(title, prompt, narration, duration.toIntOrNull() ?: 5, aspectRatio, resolution)
                            title = ""
                            prompt = ""
                            narration = ""
                        },
                        enabled = title.isNotBlank() && prompt.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("video_add_shot_button")
                    ) { Text("स्टोरीबोर्ड में शॉट जोड़ें") }
                }
            }

            if (shots.isEmpty()) {
                item {
                    EmptyStateView(
                        icon = Icons.Default.Movie,
                        title = "स्टोरीबोर्ड खाली है",
                        subtitle = "पहला सीन जोड़ें ताकि वीडियो योजना, अवधि और स्क्रिप्ट तैयार हो सके।"
                    )
                }
            } else {
                items(shots, key = { it.id }) { shot ->
                    DhannoCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("सीन ${shot.sceneNumber}: ${shot.title}", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                            IconButton(onClick = { onDeleteShot(shot) }) {
                                Icon(Icons.Default.Delete, contentDescription = "शॉट हटाएँ", tint = StatusBlocked)
                            }
                        }
                        Text("${shot.durationSeconds}s • ${shot.aspectRatio} • ${shot.resolution} • रेंडर: NOT CONNECTED", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                        Spacer(Modifier.height(4.dp))
                        Text("प्रॉम्प्ट: ${shot.visualPrompt}", style = MaterialTheme.typography.bodySmall)
                        if (shot.narrationHi.isNotBlank()) {
                            Spacer(Modifier.height(4.dp))
                            Text("वॉइसओवर: ${shot.narrationHi}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("MP4 Video Rendering", style = MaterialTheme.typography.titleMedium)
                        StatusBadge(ServiceStatus.NOT_CONNECTED)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "अवधि: ${totalSeconds}s • अनुमानित लागत: प्रोवाइडर कनेक्ट होने पर ही तय होगी। अभी कोई बाहरी वीडियो रेंडर प्रोवाइडर जुड़ा नहीं है।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (shots.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = {
                                val text = buildString {
                                    appendLine("DHANNO AI Video Storyboard (${totalSeconds}s)")
                                    shots.forEach { s ->
                                        appendLine("Scene ${s.sceneNumber}: ${s.title} (${s.durationSeconds}s, ${s.aspectRatio}, ${s.resolution})")
                                        appendLine("Prompt: ${s.visualPrompt}")
                                        if (s.narrationHi.isNotBlank()) appendLine("VO: ${s.narrationHi}")
                                        appendLine()
                                    }
                                }
                                val send = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, text)
                                }
                                runCatching { context.startActivity(Intent.createChooser(send, "स्टोरीबोर्ड शेयर करें")) }
                            },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) { Text("स्टोरीबोर्ड शेयर करें") }
                    }
                }
            }
        }
    }
}
