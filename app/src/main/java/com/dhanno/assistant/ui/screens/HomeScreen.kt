package com.dhanno.assistant.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.R
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.AvatarVisualState
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.components.ConnectionStatusChip
import com.dhanno.assistant.ui.components.DhannoAvatarOrb
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.components.TruthBanner
import com.dhanno.assistant.ui.theme.DhannoBg
import com.dhanno.assistant.ui.theme.DhannoBlue
import com.dhanno.assistant.ui.theme.DhannoPurple
import com.dhanno.assistant.ui.theme.StatusBlocked
import com.dhanno.assistant.ui.theme.StatusWorking

private data class ModuleTile(
    val screen: AppScreen,
    val icon: ImageVector,
    val accent: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    emergencyStop: Boolean,
    isOnline: Boolean,
    queuedCount: Int,
    avatarState: AvatarVisualState,
    taskCount: Int,
    pendingApprovalCount: Int,
    onNavigate: (AppScreen) -> Unit,
    onQuickGoalSubmit: (String) -> Unit,
    onToggleEmergencyStop: (Boolean) -> Unit
) {
    var quickGoal by remember { mutableStateOf("") }
    var showAbout by remember { mutableStateOf(false) }

    val modules = remember {
        listOf(
            ModuleTile(AppScreen.CHAT, Icons.AutoMirrored.Filled.Chat, DhannoPurple),
            ModuleTile(AppScreen.VOICE, Icons.Default.Mic, DhannoPurple),
            ModuleTile(AppScreen.PHONE, Icons.Default.PhoneAndroid, DhannoBlue),
            ModuleTile(AppScreen.TASKS, Icons.Default.Checklist, StatusWorking),
            ModuleTile(AppScreen.MEMORY, Icons.Default.Psychology, Color(0xFFB794F4)),
            ModuleTile(AppScreen.PHOTO, Icons.Default.PhotoLibrary, Color(0xFFC49BFF)),
            ModuleTile(AppScreen.VIDEO, Icons.Default.Movie, Color(0xFF7DD3FC)),
            ModuleTile(AppScreen.TRADING, Icons.Default.ShowChart, Color(0xFF6CB4FF)),
            ModuleTile(AppScreen.BUSINESS, Icons.Default.BusinessCenter, StatusWorking),
            ModuleTile(AppScreen.TOOLS, Icons.Default.Build, DhannoBlue),
            ModuleTile(AppScreen.IMPROVE, Icons.Default.TrendingUp, Color(0xFFFFBE5C)),
            ModuleTile(AppScreen.SETTINGS, Icons.Default.Settings, Color(0xFFB8B6CC)),
            ModuleTile(AppScreen.HELP, Icons.Default.HelpOutline, DhannoBlue)
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
            title = {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Image(
                        painter = painterResource(R.drawable.img_dhanno_avatar),
                        contentDescription = stringResource(R.string.cd_dhanno_avatar),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                    )
                    Column {
                        Text(
                            text = "DHANNO AI",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = stringResource(R.string.app_tagline),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            },
            actions = {
                IconButton(
                    onClick = { onToggleEmergencyStop(!emergencyStop) },
                    modifier = Modifier.testTag("home_emergency_stop_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.StopCircle,
                        contentDescription = stringResource(R.string.cd_emergency_stop),
                        tint = if (emergencyStop) StatusBlocked else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                TextButton(
                    onClick = { showAbout = true },
                    modifier = Modifier.testTag("home_about_button")
                ) {
                    Text(stringResource(R.string.action_about), color = MaterialTheme.colorScheme.primary)
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (emergencyStop) {
                item {
                    TruthBanner(
                        text = stringResource(R.string.emergency_active_banner),
                        status = ServiceStatus.BLOCKED
                    )
                }
            }

            // Atmospheric Hero Command Card using generated artwork
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(R.drawable.img_hero_banner),
                            contentDescription = stringResource(R.string.cd_hero_banner),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            DhannoBg.copy(alpha = 0.94f),
                                            DhannoBg.copy(alpha = 0.72f),
                                            DhannoBg.copy(alpha = 0.45f)
                                        )
                                    )
                                )
                        )
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            DhannoAvatarOrb(state = avatarState, sizeDp = 86, showCaption = true)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "नमस्ते! ❤️",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = DhannoPurple
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = "मैं धन्नो AI हूँ (एक डिजिटल AI कैरेक्टर)। बताओ क्या काम पूरा करना है — मैं सुरक्षित योजना और मदद दूँगी।",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFF5F3FF)
                                )
                                Spacer(Modifier.height(10.dp))
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    ConnectionStatusChip(isOnline = isOnline, queuedCount = queuedCount)
                                    Surface(
                                        color = Color(0xFF1C1E2D).copy(alpha = 0.85f),
                                        shape = RoundedCornerShape(999.dp)
                                    ) {
                                        Text(
                                            text = "AI: LOCAL",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFFFFBE5C),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Quick Outcome Goal Input
            item {
                DhannoCard(borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)) {
                    Text(
                        text = "सीधे अपना लक्ष्य लिखें",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = quickGoal,
                        onValueChange = { quickGoal = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_quick_goal_input"),
                        placeholder = {
                            Text("उदा: मेरे बिजनेस के लिए 5 दिन की रिपोर्ट योजना बनाओ")
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        )
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = {
                                if (quickGoal.isNotBlank()) {
                                    onQuickGoalSubmit(quickGoal)
                                    quickGoal = ""
                                    onNavigate(AppScreen.TASKS)
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("home_plan_goal_button")
                        ) {
                            Text("योजना बनाएँ")
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = "$taskCount टास्क • $pendingApprovalCount मंजूरी",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = "तुम्हारे AI मॉड्यूल्स (${modules.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            items(modules) { tile ->
                DhannoCard(
                    onClick = { onNavigate(tile.screen) },
                    modifier = Modifier.testTag("module_card_${tile.screen.route}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(tile.accent.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = tile.icon,
                                contentDescription = tile.screen.title,
                                tint = tile.accent,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = tile.screen.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                                StatusBadge(status = tile.screen.status)
                            }
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = tile.screen.subtitleHi,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            item {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "DHANNO AI v3.0 • ईमानदार स्टेटस रिपोर्टिंग • लोकल Room स्टोरेज",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 24.dp)
                )
            }
        }
    }

    if (showAbout) {
        AlertDialog(
            onDismissRequest = { showAbout = false },
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            title = { Text("DHANNO AI v3.0") },
            text = {
                Text(
                    "तुम्हारी हिंदी-फर्स्ट Personal AI Assistant।\n\n" +
                        "• सच बोलने का नियम: हर मॉड्यूल की असली स्थिति (WORKING / LIMITED / DEMO ONLY / NOT CONNECTED / BLOCKED) दिखाई जाती है।\n" +
                        "• कोई भी असली ट्रेड, भुगतान, संदेश या डेटा हटाना आपकी स्पष्ट अनुमति के बिना नहीं होगा।\n" +
                        "• अभी डेटा केवल इस डिवाइस (Room DB) में सेव है। क्लाउड सिंक और Gemini AI के लिए Firebase सेटअप सक्षम करें।"
                )
            },
            confirmButton = {
                Button(onClick = { showAbout = false }) {
                    Text(stringResource(R.string.action_ok))
                }
            }
        )
    }
}
