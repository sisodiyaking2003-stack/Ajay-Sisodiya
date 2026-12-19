package com.dhanno.assistant.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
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
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.compose.foundation.lazy.LazyColumn
import android.provider.MediaStore
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.DisposableEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.service.DhannoAccessibilityService
import com.dhanno.assistant.ui.components.ApprovalDialog
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.components.TruthBanner

@Composable
fun PhoneCompanionScreen(
    onBack: () -> Unit,
    onNotice: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val accessibilityConnected by DhannoAccessibilityService.isServiceConnected.collectAsStateWithLifecycle()
    val accessibilitySummary by DhannoAccessibilityService.lastActiveSummary.collectAsStateWithLifecycle()

    var micGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        )
    }
    var notifGranted by remember {
        mutableStateOf(
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
            } else true
        )
    }

    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                micGranted = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
                notifGranted = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
                } else true
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val notifLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        notifGranted = granted
        onNotice(if (granted) "नोटिफिकेशन अनुमति मिली।" else "नोटिफिकेशन अनुमति नहीं मिली।")
    }

    val safLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) onNotice("SAF फाइल एक्सेस सफल: $uri")
    }

    var contactInput by remember { mutableStateOf("") }
    var messageDraft by remember { mutableStateOf("") }
    var pendingIntentAction by remember { mutableStateOf<Triple<String, String, Intent>?>(null) }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.PHONE.title,
            subtitle = "केवल Android-अनुमत और पारदर्शी कार्य",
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
                    text = "स्पष्ट घोषणा: DHANNO AI 'बिना सीमा फ़ोन कंट्रोल' का दावा नहीं करती। यह लॉक स्क्रीन, OTP, पासवर्ड, बैंकिंग ऐप या Android सैंडबॉक्स को कभी बायपास नहीं करती।",
                    status = ServiceStatus.LIMITED
                )
            }

            item {
                DhannoCard {
                    Text("वर्तमान Android अनुमतियाँ", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("माइक्रोफ़ोन (RECORD_AUDIO)", style = MaterialTheme.typography.bodyLarge)
                            Text("केवल Voice Assistant में उपयोग", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        StatusBadge(if (micGranted) ServiceStatus.WORKING else ServiceStatus.NOT_CONNECTED)
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("नोटिफिकेशन (POST_NOTIFICATIONS)", style = MaterialTheme.typography.bodyLarge)
                            Text("टास्क अलर्ट के लिए वैकल्पिक", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        StatusBadge(if (notifGranted) ServiceStatus.WORKING else ServiceStatus.NOT_CONNECTED)
                    }
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !notifGranted) {
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = { notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) { Text("नोटिफिकेशन अनुमति मांगें") }
                    }
                }
            }

            item {
                DhannoCard {
                    Text("अनुमत Android Intents & SAF", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = { safLauncher.launch(arrayOf("*/*")) },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) { Text("Storage Access Framework से फाइल चुनें") }
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                                data = Uri.fromParts("package", context.packageName, null)
                            }
                            context.startActivity(intent)
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) { Text("अनुमतियाँ देखें / वापस लें (App Settings)") }
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            runCatching { context.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
                                .onFailure { onNotice("Accessibility सेटिंग्स नहीं खोली जा सकीं।") }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) { Text("Accessibility Settings (वैकल्पिक/उपयोगकर्ता द्वारा)") }
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            runCatching { context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
                                .onFailure { onNotice("Notification Listener सेटिंग्स नहीं खोली जा सकीं।") }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) { Text("Notification Listener Settings") }
                }
            }

            item {
                DhannoCard {
                    Text("सुरक्षित ऐप लॉन्च और ड्राफ्ट (Confirmation Gate)", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = {
                                val intent = Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA)
                                runCatching { context.startActivity(intent) }
                                    .onFailure { onNotice("कैमरा ऐप नहीं मिला।") }
                            },
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("Camera") }
                        OutlinedButton(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://developer.android.com"))
                                runCatching { context.startActivity(intent) }
                                    .onFailure { onNotice("ब्राउज़र उपलब्ध नहीं है।") }
                            },
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("Browser") }
                        OutlinedButton(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:28.6139,77.2090?q=New+Delhi"))
                                runCatching { context.startActivity(intent) }
                                    .onFailure { onNotice("Maps ऐप उपलब्ध नहीं है।") }
                            },
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("Maps") }
                    }
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(
                        value = contactInput,
                        onValueChange = { contactInput = it },
                        label = { Text("फ़ोन नंबर या ईमेल (वैकल्पिक ड्राफ्ट)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("phone_contact_input"),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = messageDraft,
                        onValueChange = { messageDraft = it },
                        label = { Text("संदेश ड्राफ्ट") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${contactInput.trim()}"))
                                pendingIntentAction = Triple(
                                    "कॉल डायलर खोलें?",
                                    "यह केवल फोन डायलर में नंबर भरकर खोलेगा (${contactInput.trim()}); कॉल आप स्वयं दबाएँगे।",
                                    dialIntent
                                )
                            },
                            enabled = contactInput.isNotBlank(),
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("Call Draft") }
                        Button(
                            onClick = {
                                val isEmail = contactInput.contains("@")
                                val intent = if (isEmail) {
                                    Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${contactInput.trim()}")).apply {
                                        putExtra(Intent.EXTRA_TEXT, messageDraft)
                                    }
                                } else {
                                    Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:${contactInput.trim()}")).apply {
                                        putExtra("sms_body", messageDraft)
                                    }
                                }
                                pendingIntentAction = Triple(
                                    if (isEmail) "ईमेल ड्राफ्ट खोलें?" else "SMS ड्राफ्ट खोलें?",
                                    "आपकी पुष्टि के बाद ही संबंधित ऐप खुलेगा। DHANNO AI अपने आप कोई संदेश नहीं भेजती।",
                                    intent
                                )
                            },
                            enabled = contactInput.isNotBlank(),
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("Msg Draft") }
                    }
                }
            }

            item {
                DhannoCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Accessibility Service (Opt-in)", style = MaterialTheme.typography.titleMedium)
                        StatusBadge(if (accessibilityConnected) ServiceStatus.WORKING else ServiceStatus.NOT_CONNECTED)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        accessibilitySummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "सुरक्षा: canPerformGestures=false • canRetrieveWindowContent=false • पासवर्ड/UPI/बैंकिंग ऐप स्वतः स्किप।",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                DhannoCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("प्रोजेक्ट और पेयरिंग कॉन्ट्रैक्ट", style = MaterialTheme.typography.titleMedium)
                        StatusBadge(ServiceStatus.NOT_CONNECTED)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "namespace / applicationId: com.dhanno.assistant\nminSdk: 26 (Android 8.0+) • targetSdk: 37\nक्लाउड पेयरिंग सर्वर अभी जुड़ा नहीं है; लोकल सुरक्षित Android Intents चालू हैं।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    pendingIntentAction?.let { (title, details, intent) ->
        ApprovalDialog(
            title = title,
            details = details,
            confirmLabel = "हाँ, खोलें",
            onConfirm = {
                runCatching { context.startActivity(intent) }
                    .onFailure { onNotice("इस कार्य के लिए उपयुक्त ऐप नहीं मिला।") }
                pendingIntentAction = null
            },
            onDismiss = { pendingIntentAction = null }
        )
    }
}
