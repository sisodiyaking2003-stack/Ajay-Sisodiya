package com.dhanno.assistant.ui.voice

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

/**
 * Shared lifecycle-safe Android TextToSpeech controller for Hindi & English voice output.
 * Never records audio; strictly outputs speech when requested or when auto-speak is enabled.
 */
class DhannoVoiceController(context: Context) {
    private val appContext = context.applicationContext
    private var tts: TextToSpeech? = null

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _statusText = MutableStateFlow("TTS शुरू हो रहा है...")
    val statusText: StateFlow<String> = _statusText.asStateFlow()

    init {
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val engine = tts
                val hiResult = engine?.setLanguage(Locale.forLanguageTag("hi-IN"))
                if (hiResult == TextToSpeech.LANG_MISSING_DATA || hiResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    engine?.setLanguage(Locale.US)
                    _statusText.value = "हिंदी वॉइस पैक नहीं मिला — English TTS सक्रिय (LIMITED)।"
                } else {
                    _statusText.value = "हिंदी (hi-IN) TTS तैयार है।"
                }
                engine?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                    }
                })
                _isReady.value = true
            } else {
                _isReady.value = false
                _statusText.value = "इस डिवाइस पर TTS सेवा उपलब्ध नहीं है (LIMITED)।"
            }
        }
    }

    fun speak(
        text: String,
        languageCode: String = "HI",
        rate: Float = 0.95f,
        pitch: Float = 1.0f
    ) {
        val clean = text.trim()
        val engine = tts ?: return
        if (!_isReady.value || clean.isEmpty()) return

        val hasDevanagari = clean.any { it in '\u0900'..'\u097F' }
        val targetLocale = when {
            languageCode == "EN" && !hasDevanagari -> Locale.US
            else -> Locale.forLanguageTag("hi-IN")
        }
        val langRes = engine.setLanguage(targetLocale)
        if (langRes == TextToSpeech.LANG_MISSING_DATA || langRes == TextToSpeech.LANG_NOT_SUPPORTED) {
            engine.setLanguage(Locale.US)
            _statusText.value = "हिंदी वॉइस पैक अनुपलब्ध — English TTS उपयोग हो रहा है।"
        } else {
            _statusText.value = if (targetLocale.language == "hi") "हिंदी (hi-IN) TTS सक्रिय" else "English (en-US) TTS सक्रिय"
        }
        engine.setSpeechRate(rate.coerceIn(0.6f, 1.5f))
        engine.setPitch(pitch.coerceIn(0.7f, 1.4f))
        engine.speak(clean, TextToSpeech.QUEUE_FLUSH, null, "dhanno_utt_${System.currentTimeMillis()}")
    }

    fun stop() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun shutdown() {
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
        _isReady.value = false
        _isSpeaking.value = false
    }
}
