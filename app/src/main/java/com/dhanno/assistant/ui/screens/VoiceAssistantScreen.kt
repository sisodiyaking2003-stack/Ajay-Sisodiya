package com.dhanno.assistant.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.AvatarVisualState
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.components.DhannoAvatarOrb
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.TruthBanner
import com.dhanno.assistant.ui.theme.StatusBlocked
import com.dhanno.assistant.ui.theme.StatusWorking

@Composable
fun VoiceAssistantScreen(
    ttsReady: Boolean,
    isSpeaking: Boolean,
    ttsStatusText: String,
    ttsRate: Float,
    ttsPitch: Float,
    onBack: () -> Unit,
    onSpeakText: (String) -> Unit,
    onStopSpeaking: () -> Unit,
    onSendToChat: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    var hasMicPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        )
    }
    val speechAvailable = remember { SpeechRecognizer.isRecognitionAvailable(context) }
    var isRecording by remember { mutableStateOf(false) }
    var transcript by remember { mutableStateOf("") }
    var isProcessing by remember { mutableStateOf(false) }
    var dictationLocale by remember { mutableStateOf("hi-IN") }
    var voiceStatus by remember { mutableStateOf("बोलने के लिए माइक बटन दबाएँ। कोई बैकग्राउंड रिकॉर्डिंग नहीं होती।") }
    var speakInput by remember { mutableStateOf("नमस्ते! मैं धन्नो AI हूँ। आज मैं तुम्हारी क्या मदद करूँ?") }

    val speechRecognizer = remember {
        if (speechAvailable) SpeechRecognizer.createSpeechRecognizer(context) else null
    }
    DisposableEffect(speechRecognizer) {
        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                voiceStatus = "सुन रही हूँ (${dictationLocale})... बोलें (रोकने के लिए Stop दबाएँ)"
            }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {
                isRecording = false
                isProcessing = true
                voiceStatus = "आवाज प्रोसेस हो रही है..."
            }
            override fun onError(error: Int) {
                isRecording = false
                isProcessing = false
                voiceStatus = mapSpeechErrorHi(error)
            }
            override fun onResults(results: Bundle?) {
                isRecording = false
                isProcessing = false
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val first = matches?.firstOrNull().orEmpty()
                if (first.isNotBlank()) {
                    transcript = first
                    voiceStatus = "सफलतापूर्वक ट्रांसक्राइब हुआ।"
                } else {
                    voiceStatus = "स्पष्ट आवाज नहीं मिली।"
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {
                val partial = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                if (!partial.isNullOrBlank()) transcript = partial
            }
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        onDispose {
            speechRecognizer?.destroy()
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasMicPermission = granted
        voiceStatus = if (granted) "माइक्रोफ़ोन अनुमति मिली। अब बोलने के लिए माइक दबाएँ।"
        else "माइक्रोफ़ोन अनुमति अस्वीकृत — आप टेक्स्ट चैट का उपयोग जारी रख सकते हैं।"
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.VOICE.title,
            subtitle = "Android SpeechRecognizer + हिंदी TTS",
            status = if (speechAvailable || ttsReady) ServiceStatus.WORKING else ServiceStatus.LIMITED,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!speechAvailable) {
                item {
                    TruthBanner(
                        text = "इस डिवाइस/एमुलेटर पर SpeechRecognizer सेवा उपलब्ध नहीं है। टेक्स्ट चैट पूरी तरह उपलब्ध है।",
                        status = ServiceStatus.LIMITED
                    )
                }
            }

            item {
                DhannoCard {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val visualState = when {
                            isRecording -> AvatarVisualState.LISTENING
                            isProcessing -> AvatarVisualState.THINKING
                            isSpeaking -> AvatarVisualState.SPEAKING
                            else -> AvatarVisualState.IDLE
                        }
                        DhannoAvatarOrb(state = visualState, sizeDp = 112, showCaption = true)
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = when {
                                isRecording -> "🔴 रिकॉर्डिंग चालू है..."
                                isProcessing -> "सोच रही हूँ..."
                                isSpeaking -> "बोल रही हूँ..."
                                else -> "वॉइस कमांड (सिर्फ़ टैप करने पर)"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = if (isRecording) StatusBlocked else MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(voiceStatus, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(
                                selected = dictationLocale == "hi-IN",
                                onClick = { dictationLocale = "hi-IN" },
                                label = { Text("हिंदी (hi-IN)") }
                            )
                            FilterChip(
                                selected = dictationLocale == "en-US",
                                onClick = { dictationLocale = "en-US" },
                                label = { Text("English (en-US)") }
                            )
                        }
                        Spacer(Modifier.height(10.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = {
                                    if (!hasMicPermission) {
                                        permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                    } else if (isRecording) {
                                        speechRecognizer?.stopListening()
                                        isRecording = false
                                        voiceStatus = "रिकॉर्डिंग रोकी गई।"
                                    } else if (speechRecognizer != null) {
                                        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                                            putExtra(RecognizerIntent.EXTRA_LANGUAGE, dictationLocale)
                                            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                                        }
                                        isRecording = true
                                        speechRecognizer.startListening(intent)
                                    } else {
                                        voiceStatus = "SpeechRecognizer उपलब्ध नहीं — कृपया टेक्स्ट चैट का उपयोग करें।"
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isRecording) StatusBlocked else MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier.height(48.dp).testTag("voice_record_button")
                            ) {
                                Text(
                                    when {
                                        !hasMicPermission -> "माइक अनुमति दें"
                                        isRecording -> "Stop"
                                        else -> "सुनना शुरू करें"
                                    }
                                )
                            }
                        }
                    }
                }
            }

            if (transcript.isNotBlank()) {
                item {
                    DhannoCard {
                        Text("ट्रांसक्रिप्ट:", style = MaterialTheme.typography.labelLarge, color = StatusWorking)
                        Spacer(Modifier.height(6.dp))
                        Text(transcript, style = MaterialTheme.typography.bodyLarge)
                        Spacer(Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = { onSendToChat(transcript) },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text("इसे AI Chat में भेजें")
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Text("हिंदी Text-to-Speech (TTS)", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (ttsReady) "$ttsStatusText • गति: ${String.format("%.2f", ttsRate)} • पिच: ${String.format("%.2f", ttsPitch)}" else ttsStatusText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(
                        value = speakInput,
                        onValueChange = { speakInput = it },
                        modifier = Modifier.fillMaxWidth().testTag("voice_tts_input"),
                        label = { Text("बुलवाने के लिए हिंदी/English वाक्य") },
                        minLines = 2,
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { onSpeakText(speakInput) },
                            enabled = ttsReady && speakInput.isNotBlank(),
                            modifier = Modifier.weight(1f).height(48.dp).testTag("voice_speak_button")
                        ) {
                            Icon(Icons.Default.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("बोलो")
                        }
                        OutlinedButton(
                            onClick = onStopSpeaking,
                            modifier = Modifier.height(48.dp)
                        ) {
                            Text("रोकें")
                        }
                    }
                }
            }
        }
    }
}

private fun mapSpeechErrorHi(error: Int): String = when (error) {
    SpeechRecognizer.ERROR_AUDIO -> "ऑडियो रिकॉर्डिंग त्रुटि। कृपया माइक जाँचें।"
    SpeechRecognizer.ERROR_CLIENT -> "डिवाइस स्पीच क्लाइंट ने सत्र रोक दिया।"
    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "माइक्रोफ़ोन अनुमति नहीं मिली।"
    SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "ऑफ़लाइन/नेटवर्क त्रुटि: इंटरनेट उपलब्ध नहीं है।"
    SpeechRecognizer.ERROR_NO_MATCH -> "आवाज स्पष्ट समझ नहीं आई। दोबारा बोलें।"
    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> "स्पीच सेवा व्यस्त है। कुछ सेकंड बाद प्रयास करें।"
    SpeechRecognizer.ERROR_SERVER -> "स्पीच सर्वर से उत्तर नहीं मिला।"
    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "कोई आवाज नहीं सुनाई दी।"
    else -> "आवाज पहचान त्रुटि (कोड $error)। कृपया दोबारा प्रयास करें या टेक्स्ट चैट का उपयोग करें।"
}
