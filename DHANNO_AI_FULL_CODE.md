# DHANNO AI — Complete Android Project Source Bundle (`com.dhanno.assistant`)

**Total Files:** 56


## `README.md`

````markdown
# DHANNO AI (धन्नो AI) — Native Android (Kotlin + Jetpack Compose)

हिंदी-फर्स्ट, मोबाइल-फर्स्ट और पूरी तरह पारदर्शी Personal AI Assistant प्रोजेक्ट।

## तकनीकी पहचान
- **App Name:** `DHANNO AI`
- **`namespace`:** `com.dhanno.assistant`
- **`applicationId`:** `com.dhanno.assistant`
- **`minSdk`:** `26` (Android 8.0+)
- **`targetSdk`:** `37`
- **UI & Storage:** Kotlin, Jetpack Compose, Material 3, Room Database v3 (`MIGRATION_1_2` + `MIGRATION_2_3`), Coroutines/Flow
- **APK File Name:** `DHANNO_AI.apk` (Gradle output: `app/build/outputs/apk/debug/app-debug.apk`)

## मॉड्यूल और वास्तविक स्थिति (Truth Rule)

| # | मॉड्यूल | स्थिति | विवरण |
| --- | --- | --- | --- |
| 1 | AI Chat | `LIMITED` | हिस्ट्री/खोज/नाम बदलना/हटाना, फाइल वैलिडेशन, ऑफ़लाइन कतार (queue), per-reply TTS सुनें बटन, और होलोग्राफ़िक `AI Character` अवतार। असली Gemini AI अभी `NOT CONNECTED` |
| 2 | Voice Assistant | `WORKING` | Android `SpeechRecognizer` (runtime `RECORD_AUDIO`, `hi-IN` / `en-US` टॉगल, साफ़ हिंदी त्रुटि संदेश) + साझा `DhannoVoiceController` हिंदी/English `TextToSpeech` |
| 3 | Phone Assistant | `LIMITED` | ON_RESUME पर लाइव अनुमति रिफ्रेश, SAF, Camera/Browser/Maps Intents, Call (`ACTION_DIAL`) / Msg (`ACTION_SENDTO`) ड्राफ्ट पुष्टि गेट, और वैकल्पिक पासवर्ड-सुरक्षित `DhannoAccessibilityService` |
| 4 | Task Command Center | `WORKING` | हिंदी/English लक्ष्य से योजना, चेकलिस्ट, जोखिम जाँच, रोकें/रद्द/पुनः प्रयास और मंजूरी गेट (Room में सेव) |
| 5 | Memory Center | `WORKING` | सहमति (consent) चेकबॉक्स, श्रेणी फ़िल्टर, खोज, एडिट, डिलीट, चैट/टास्क सारांश और SAF JSON एक्सपोर्ट (लोकल Room DB; क्लाउड सिंक `NOT CONNECTED`) |
| 6 | Photo Studio | `LIMITED` | Photo Picker + लोकल ब्राइटनेस/सैचुरेशन/रोटेशन/JPEG सेव + प्रॉम्प्ट बिल्डर, हिस्ट्री व Share (`ACTION_SEND`); AI इमेज जेनरेशन अभी `NOT CONNECTED` |
| 7 | Video Studio | `LIMITED` | स्टोरीबोर्ड/शॉट लिस्ट CRUD और `ACTION_SEND` शेयर; MP4 क्लाउड रेंडरिंग अभी `NOT CONNECTED` |
| 8 | Trading Workspace | `DEMO ONLY` | केवल पेपर ट्रेडिंग (`SIMULATED` डेटा), वॉचलिस्ट, SL/Target, SMA/RSI, P&L, बैकटेस्ट और Kill Switch; असली ब्रोकर `NOT CONNECTED` |
| 9 | Business Assistant | `WORKING` | 2 टैब: नोट्स/योजना (SAF CSV एक्सपोर्ट सहित) और लाइव आय/व्यय बही (Income/Expense/Net गणना, Room DB) |
| 10 | Autonomous Tool Workshop | `LIMITED` | टेम्पलेट चिप्स (`Compose Screen`, `REST API Client`, `HTML Web Page`, `README Docs`), कॉपी, SAF एक्सपोर्ट, सुरक्षा स्कैन और रोलबैक; कोड ऑटो-एग्जीक्यूट नहीं होता |
| 11 | Self-Improvement Center | `LIMITED` | बैकलॉग, स्टेज्ड समीक्षा और स्थिति नियंत्रण; कोई बैकग्राउंड ऑटो-अपडेटर नहीं |
| 12 | Help & Activity History | `WORKING` | लाइव ऑनलाइन/ऑफ़लाइन स्थिति, ऑफ़लाइन कतारबध्द अनुरोध (Retry/Delete), API/बैकएंड सेटअप गाइड, APK कमांड और खोजने योग्य ऑडिट लॉग |
| 13 | Settings & Privacy | `WORKING` | भाषा, डार्क/लाइट थीम, TTS स्लाइडर, `autoSpeakReplies` स्विच, पूर्ण JSON एक्सपोर्ट, सारा डेटा मिटाएँ और Emergency Stop |

## सुरक्षा और Gemini AI कॉन्फ़िगरेशन
- **कोई API की APK में हार्डकोड नहीं है** (`GeminiConfig.kt` + `.env.example` में `GEMINI_API_KEY` commented है)।
- **Accessibility Service (`DhannoAccessibilityService`)** पूरी तरह opt-in है: `canPerformGestures="false"`, `canRetrieveWindowContent="false"`, `isPassword` और बैंकिंग/UPI पैकेज स्वतः स्किप होते हैं, और कोई डेटा नेटवर्क पर नहीं भेजा जाता।
- `android:allowBackup="false"` के साथ स्थानीय Room डेटाबेस और प्राथमिकताएँ अनएन्क्रिप्टेड बैकअप से बाहर रखी गई हैं।
- असली Gemini जोड़ने के लिए **Firebase AI Logic (`ai_logic`) + App Check** को `com.dhanno.assistant` के लिए प्रोविज़न करें (कोई client API key आवश्यक नहीं)।

## Debug APK बनाने और टेस्ट करने के कमांड
```bash
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleDebug
cp app/build/outputs/apk/debug/app-debug.apk DHANNO_AI.apk
```
````


## `app/build.gradle.kts`

```kotlin
import com.google.gms.googleservices.GoogleServicesPlugin.MissingGoogleServicesStrategy

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.devtools.ksp)
  alias(libs.plugins.secrets)
  alias(libs.plugins.google.services) apply false
}

android {
  namespace = "com.dhanno.assistant"
  compileSdk { version = release(37) { minorApiLevel = 0 } }

  defaultConfig {
    applicationId = "com.dhanno.assistant"
    minSdk = 26
    targetSdk = 37
    versionCode = 1
    versionName = "1.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  // Do not remove or modify these signingConfigs. They are necessary for building, installing,
  // and updating Android apps in AI Studio.
  signingConfigs {
    create("release") {
      val keystorePath = System.getenv("KEYSTORE_PATH") ?: "${rootDir}/my-upload-key.jks"
      storeFile = file(keystorePath)
      storePassword = System.getenv("STORE_PASSWORD")
      keyAlias = "upload"
      keyPassword = System.getenv("KEY_PASSWORD")
    }
    create("debugConfig") {
      storeFile = file("${rootDir}/debug.keystore")
      storePassword = "android"
      keyAlias = "androiddebugkey"
      keyPassword = "android"
    }
  }

  buildTypes {
    release {
      isCrunchPngs = false
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      // Do not remove or modify this signingConfig assignment. It is necessary for Android apps in
      // AI Studio.
      signingConfig = signingConfigs.getByName("release")
    }
    debug {
      // Do not remove or modify this signingConfig assignment. It is necessary for Android apps in
      // AI Studio.
      signingConfig = signingConfigs.getByName("debugConfig")
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
  dependenciesInfo {
    includeInApk = false
    includeInBundle = true
  }
}

// Configure the Secrets Gradle Plugin to use .env and .env.example files
// to match the convention used in Web projects.
secrets {
  propertiesFileName = ".env"
  defaultPropertiesFileName = ".env.example"
  ignoreList.add("FIREBASE_APPCHECK_DEBUG_TOKEN")
}

val googleServicesFile = file("google-services.json")
if (googleServicesFile.exists() && googleServicesFile.readText().contains("\"package_name\": \"com.dhanno.assistant\"")) {
  apply(plugin = "com.google.gms.google-services")
  extensions.configure<com.google.gms.googleservices.GoogleServicesPlugin.GoogleServicesPluginConfig> {
    missingGoogleServicesStrategy = MissingGoogleServicesStrategy.WARN
  }
}

// Some unused dependencies are commented out below instead of being removed.
// This makes it easy to add them back in the future if needed.
dependencies {
  implementation(platform(libs.androidx.compose.bom))
  implementation(platform(libs.firebase.bom))
  // implementation(libs.accompanist.permissions)
  implementation(libs.androidx.activity.compose)
  // implementation(libs.androidx.camera.camera2)
  // implementation(libs.androidx.camera.core)
  // implementation(libs.androidx.camera.lifecycle)
  // implementation(libs.androidx.camera.view)
  implementation(libs.androidx.compose.material.icons.core)
  implementation(libs.androidx.compose.material.icons.extended)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  // implementation(libs.androidx.datastore.preferences)
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.lifecycle.viewmodel.compose)
  // implementation(libs.androidx.navigation.compose)
  implementation(libs.androidx.room.ktx)
  implementation(libs.androidx.room.runtime)
  // implementation(libs.coil.compose)
  // implementation(libs.converter.moshi)
  // implementation(libs.firebase.ai)
  // Uncomment to use Firestore:
  // implementation(libs.firebase.firestore)

  // Uncomment ALL FOUR of the following dependencies together to use Firebase Auth and Google
  // Sign-In via Credential Manager:
  // implementation(libs.firebase.auth)
  // implementation(libs.androidx.credentials)
  // implementation(libs.androidx.credentials.play.services)
  // implementation(libs.googleid)
  // implementation(libs.firebase.appcheck.recaptcha)
  // implementation(libs.firebase.appcheck.debug)
  implementation(libs.kotlinx.coroutines.android)
  implementation(libs.kotlinx.coroutines.core)
  // implementation(libs.logging.interceptor)
  // implementation(libs.moshi.kotlin)
  // implementation(libs.okhttp)
  // implementation(libs.play.services.location)
  // implementation(libs.retrofit)
  testImplementation(libs.androidx.compose.ui.test.junit4)
  testImplementation(libs.androidx.core)
  testImplementation(libs.androidx.junit)
  testImplementation(libs.junit)
  testImplementation(libs.kotlinx.coroutines.test)
  testImplementation(libs.robolectric)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.runner)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
  "ksp"(libs.androidx.room.compiler)
  // "ksp"(libs.moshi.kotlin.codegen)
}
```


## `app/src/androidTest/java/com/dhanno/assistant/ExampleInstrumentedTest.kt`

```kotlin
package com.dhanno.assistant

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
  @Test
  fun useAppContext() {
    // Context of the app under test.
    val appContext = InstrumentationRegistry.getInstrumentation().targetContext
    assertEquals(BuildConfig.APPLICATION_ID, appContext.packageName)
  }
}
```


## `app/src/main/AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <!-- Normal permissions (install-time only; never requested at runtime) -->
    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />

    <!-- Dangerous runtime permissions (requested only when user taps Voice or Notification controls) -->
    <uses-permission android:name="android.permission.RECORD_AUDIO" />
    <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />

    <!-- Package visibility for Android 11+ (speech, TTS, and user-approved safe intents) -->
    <queries>
        <intent>
            <action android:name="android.speech.RecognitionService" />
        </intent>
        <intent>
            <action android:name="android.intent.action.TTS_SERVICE" />
        </intent>
        <intent>
            <action android:name="android.media.action.STILL_IMAGE_CAMERA" />
        </intent>
        <intent>
            <action android:name="android.intent.action.VIEW" />
            <data android:scheme="https" />
        </intent>
        <intent>
            <action android:name="android.intent.action.VIEW" />
            <data android:scheme="geo" />
        </intent>
        <intent>
            <action android:name="android.intent.action.DIAL" />
            <data android:scheme="tel" />
        </intent>
        <intent>
            <action android:name="android.intent.action.SENDTO" />
            <data android:scheme="smsto" />
        </intent>
        <intent>
            <action android:name="android.intent.action.SENDTO" />
            <data android:scheme="mailto" />
        </intent>
    </queries>

    <application
        android:allowBackup="false"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.DhannoAI">

        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:label="@string/app_name"
            android:windowSoftInputMode="adjustResize"
            android:theme="@style/Theme.DhannoAI">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <!-- Strictly opt-in, gesture-free, password-safe Accessibility Service -->
        <service
            android:name=".service.DhannoAccessibilityService"
            android:exported="false"
            android:label="@string/app_name"
            android:permission="android.permission.BIND_ACCESSIBILITY_SERVICE">
            <intent-filter>
                <action android:name="android.accessibilityservice.AccessibilityService" />
            </intent-filter>
            <meta-data
                android:name="android.accessibilityservice"
                android:resource="@xml/dhanno_accessibility_service" />
        </service>
    </application>

</manifest>
```


## `app/src/main/java/com/dhanno/assistant/MainActivity.kt`

```kotlin
package com.dhanno.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.AvatarVisualState
import com.dhanno.assistant.data.model.TaskState
import com.dhanno.assistant.ui.DhannoViewModel
import com.dhanno.assistant.ui.screens.BusinessScreen
import com.dhanno.assistant.ui.screens.ChatScreen
import com.dhanno.assistant.ui.screens.HelpActivityScreen
import com.dhanno.assistant.ui.screens.HomeScreen
import com.dhanno.assistant.ui.screens.MemoryCenterScreen
import com.dhanno.assistant.ui.screens.PhoneCompanionScreen
import com.dhanno.assistant.ui.screens.PhotoStudioScreen
import com.dhanno.assistant.ui.screens.SelfImprovementScreen
import com.dhanno.assistant.ui.screens.SettingsPrivacyScreen
import com.dhanno.assistant.ui.screens.TaskCenterScreen
import com.dhanno.assistant.ui.screens.ToolWorkshopScreen
import com.dhanno.assistant.ui.screens.TradingWorkspaceScreen
import com.dhanno.assistant.ui.screens.VideoStudioScreen
import com.dhanno.assistant.ui.screens.VoiceAssistantScreen
import com.dhanno.assistant.ui.theme.DhannoTheme
import com.dhanno.assistant.ui.voice.DhannoVoiceController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: DhannoViewModel = viewModel()
            val settings by viewModel.settings.collectAsStateWithLifecycle()
            DhannoTheme(darkTheme = settings.darkTheme) {
                DhannoRootApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
private fun DhannoRootApp(viewModel: DhannoViewModel) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val conversations by viewModel.conversations.collectAsStateWithLifecycle()
    val activeConvId by viewModel.activeConversationId.collectAsStateWithLifecycle()
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val isChatBusy by viewModel.isChatBusy.collectAsStateWithLifecycle()
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()
    val tools by viewModel.tools.collectAsStateWithLifecycle()
    val improvements by viewModel.improvements.collectAsStateWithLifecycle()
    val orders by viewModel.paperOrders.collectAsStateWithLifecycle()
    val positions by viewModel.positions.collectAsStateWithLifecycle()
    val notes by viewModel.notes.collectAsStateWithLifecycle()
    val businessEntries by viewModel.businessEntries.collectAsStateWithLifecycle()
    val shots by viewModel.storyboardShots.collectAsStateWithLifecycle()
    val studioHistory by viewModel.studioHistory.collectAsStateWithLifecycle()
    val auditLogs by viewModel.auditLogs.collectAsStateWithLifecycle()
    val memories by viewModel.memories.collectAsStateWithLifecycle()
    val queuedRequests by viewModel.queuedRequests.collectAsStateWithLifecycle()
    val isOnline by viewModel.isOnline.collectAsStateWithLifecycle()
    val pendingSpeakText by viewModel.pendingSpeakText.collectAsStateWithLifecycle()
    val bannerMessage by viewModel.statusBannerMessage.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val voiceController = remember(context) { DhannoVoiceController(context) }
    val ttsReady by voiceController.isReady.collectAsStateWithLifecycle()
    val isSpeaking by voiceController.isSpeaking.collectAsStateWithLifecycle()
    val ttsStatusText by voiceController.statusText.collectAsStateWithLifecycle()

    DisposableEffect(voiceController) {
        onDispose { voiceController.shutdown() }
    }

    LaunchedEffect(pendingSpeakText, settings.autoSpeakReplies, ttsReady) {
        val text = pendingSpeakText ?: return@LaunchedEffect
        if (settings.autoSpeakReplies && ttsReady) {
            voiceController.speak(
                text = text,
                languageCode = settings.language,
                rate = settings.ttsRate,
                pitch = settings.ttsPitch
            )
            viewModel.clearPendingSpeak()
        } else if (!settings.autoSpeakReplies) {
            viewModel.clearPendingSpeak()
        }
    }

    val queuedCount = remember(queuedRequests) {
        queuedRequests.count { it.status == "QUEUED" }
    }
    val avatarState = when {
        isSpeaking -> AvatarVisualState.SPEAKING
        isChatBusy -> AvatarVisualState.THINKING
        else -> AvatarVisualState.IDLE
    }

    var currentRouteName by rememberSaveable { mutableStateOf(AppScreen.HOME.name) }
    val currentScreen = enumValues<AppScreen>().firstOrNull { it.name == currentRouteName } ?: AppScreen.HOME
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(bannerMessage) {
        val msg = bannerMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.clearBanner()
    }

    val navItems = remember {
        listOf(
            Triple(AppScreen.HOME, "होम", Icons.Default.Home),
            Triple(AppScreen.CHAT, "चैट", Icons.AutoMirrored.Filled.Chat),
            Triple(AppScreen.TASKS, "टास्क", Icons.Default.Checklist),
            Triple(AppScreen.TRADING, "ट्रेडिंग", Icons.Default.ShowChart),
            Triple(AppScreen.SETTINGS, "सेटिंग्स", Icons.Default.Settings)
        )
    }

    val navigate: (AppScreen) -> Unit = { target ->
        currentRouteName = target.name
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        navItems.forEach { (screen, label, icon) ->
                            NavigationBarItem(
                                selected = currentScreen == screen,
                                onClick = { navigate(screen) },
                                icon = { Icon(icon, contentDescription = label) },
                                label = { Text(label, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                        navItems.forEach { (screen, label, icon) ->
                            NavigationRailItem(
                                selected = currentScreen == screen,
                                onClick = { navigate(screen) },
                                icon = { Icon(icon, contentDescription = label) },
                                label = { Text(label, maxLines = 1, softWrap = false) }
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Box(modifier = Modifier.widthIn(max = 720.dp).fillMaxSize()) {
                        when (currentScreen) {
                            AppScreen.HOME -> HomeScreen(
                                emergencyStop = settings.emergencyStop,
                                isOnline = isOnline,
                                queuedCount = queuedCount,
                                avatarState = avatarState,
                                taskCount = tasks.size,
                                pendingApprovalCount = tasks.count { it.requiresApproval },
                                onNavigate = navigate,
                                onQuickGoalSubmit = { viewModel.addGoalTask(it) },
                                onToggleEmergencyStop = { enabled ->
                                    viewModel.updateSettings { it.copy(emergencyStop = enabled) }
                                }
                            )
                            AppScreen.CHAT -> ChatScreen(
                                conversations = conversations,
                                activeConversationId = activeConvId,
                                messages = messages,
                                isBusy = isChatBusy,
                                isOnline = isOnline,
                                queuedCount = queuedCount,
                                avatarState = avatarState,
                                emergencyStop = settings.emergencyStop,
                                onBack = { navigate(AppScreen.HOME) },
                                onSelectConversation = { viewModel.selectConversation(it) },
                                onNewConversation = { viewModel.createConversation(it) },
                                onRenameConversation = { id, title -> viewModel.renameConversation(id, title) },
                                onDeleteConversation = { viewModel.deleteConversation(it) },
                                onSendMessage = { text, name, mime, size ->
                                    viewModel.sendChatMessage(text, name, mime, size)
                                },
                                onQueueOfflineRequest = { payload ->
                                    viewModel.queueOfflineRequest("CHAT", payload)
                                },
                                onSpeakText = { text ->
                                    voiceController.speak(text, settings.language, settings.ttsRate, settings.ttsPitch)
                                },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.TASKS -> TaskCenterScreen(
                                tasks = tasks,
                                onBack = { navigate(AppScreen.HOME) },
                                onCreateGoal = { viewModel.addGoalTask(it) },
                                onToggleStep = { t, idx -> viewModel.toggleTaskStep(t, idx) },
                                onApproveTask = { viewModel.approveTask(it) },
                                onPauseResume = { t ->
                                    val nextPaused = !t.isPaused
                                    val nextState = if (nextPaused) TaskState.BLOCKED else TaskState.RUNNING
                                    viewModel.updateTaskState(t, nextState, paused = nextPaused, reason = if (nextPaused) "उपयोगकर्ता द्वारा रोका गया" else "पुनः शुरू")
                                },
                                onCancelTask = { t -> viewModel.updateTaskState(t, TaskState.CANCELLED, paused = false, reason = "उपयोगकर्ता द्वारा रद्द") },
                                onDeleteTask = { viewModel.deleteTask(it) }
                            )
                            AppScreen.TOOLS -> ToolWorkshopScreen(
                                tools = tools,
                                onBack = { navigate(AppScreen.HOME) },
                                onGenerateTool = { n, p, perm -> viewModel.generateAndSaveTool(n, p, perm) },
                                onScanTool = { viewModel.runToolSafetyScan(it) },
                                onRollbackTool = { viewModel.rollbackToolCode(it) },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.IMPROVE -> SelfImprovementScreen(
                                items = improvements,
                                onBack = { navigate(AppScreen.HOME) },
                                onAddItem = { t, c, p, imp -> viewModel.addImprovementItem(t, c, p, imp) },
                                onUpdateStatus = { item, s -> viewModel.updateImprovementStatus(item, s) }
                            )
                            AppScreen.VOICE -> VoiceAssistantScreen(
                                ttsReady = ttsReady,
                                isSpeaking = isSpeaking,
                                ttsStatusText = ttsStatusText,
                                ttsRate = settings.ttsRate,
                                ttsPitch = settings.ttsPitch,
                                onBack = { navigate(AppScreen.HOME) },
                                onSpeakText = { text ->
                                    voiceController.speak(text, settings.language, settings.ttsRate, settings.ttsPitch)
                                },
                                onStopSpeaking = { voiceController.stop() },
                                onSendToChat = { text ->
                                    viewModel.sendChatMessage(text)
                                    navigate(AppScreen.CHAT)
                                }
                            )
                            AppScreen.PHONE -> PhoneCompanionScreen(
                                onBack = { navigate(AppScreen.HOME) },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.TRADING -> TradingWorkspaceScreen(
                                cashInr = settings.paperCashInr,
                                killSwitchActive = settings.paperTradingKillSwitch || settings.emergencyStop,
                                orders = orders,
                                positions = positions,
                                onBack = { navigate(AppScreen.HOME) },
                                onSubmitPaperOrder = { sym, side, qty, price, sl, tgt ->
                                    viewModel.submitPaperOrder(sym, side, qty, price, sl, tgt)
                                },
                                onToggleKillSwitch = { viewModel.togglePaperKillSwitch(it) },
                                onResetPortfolio = { viewModel.resetPaperPortfolio() }
                            )
                            AppScreen.PHOTO -> PhotoStudioScreen(
                                promptHistory = studioHistory,
                                onBack = { navigate(AppScreen.HOME) },
                                onSavePrompt = { prompt, ratio -> viewModel.saveStudioPrompt("PHOTO", prompt, ratio) },
                                onDeletePrompt = { viewModel.deleteStudioPrompt(it) },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.VIDEO -> VideoStudioScreen(
                                shots = shots,
                                onBack = { navigate(AppScreen.HOME) },
                                onAddShot = { t, p, n, d, ar, res -> viewModel.addStoryboardShot(t, p, n, d, ar, res) },
                                onDeleteShot = { viewModel.deleteStoryboardShot(it) }
                            )
                            AppScreen.BUSINESS -> BusinessScreen(
                                notes = notes,
                                entries = businessEntries,
                                onBack = { navigate(AppScreen.HOME) },
                                onAddNote = { t, b, c -> viewModel.addNote(t, b, c) },
                                onDeleteNote = { viewModel.deleteNote(it) },
                                onAddEntry = { type, title, amount, cat, note ->
                                    viewModel.addBusinessEntry(type, title, amount, cat, note)
                                },
                                onDeleteEntry = { viewModel.deleteBusinessEntry(it) },
                                onBuildCsv = { viewModel.buildNotesCsv() },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.MEMORY -> MemoryCenterScreen(
                                memories = memories,
                                conversations = conversations,
                                tasks = tasks,
                                onBack = { navigate(AppScreen.HOME) },
                                onAddMemory = { content, category -> viewModel.addApprovedMemory(content, category) },
                                onUpdateMemory = { mem, content, category -> viewModel.updateMemory(mem, content, category) },
                                onDeleteMemory = { viewModel.deleteMemory(it) },
                                onBuildMemoryExportJson = { viewModel.buildMemoriesExportJson() },
                                onNotice = { viewModel.postNotice(it) }
                            )
                            AppScreen.HELP -> HelpActivityScreen(
                                isOnline = isOnline,
                                auditLogs = auditLogs,
                                queuedRequests = queuedRequests,
                                onBack = { navigate(AppScreen.HOME) },
                                onRetryQueuedRequest = { viewModel.retryQueuedRequest(it) },
                                onDeleteQueuedRequest = { viewModel.deleteQueuedRequest(it) }
                            )
                            AppScreen.SETTINGS -> SettingsPrivacyScreen(
                                settings = settings,
                                isOnline = isOnline,
                                auditLogs = auditLogs,
                                onBack = { navigate(AppScreen.HOME) },
                                onUpdateSettings = { viewModel.updateSettings(it) },
                                onBuildExportJson = { viewModel.buildFullExportJson() },
                                onWipeAllData = { viewModel.wipeAllUserData() },
                                onNotice = { viewModel.postNotice(it) }
                            )
                        }
                    }
                }
            }
        }
    }
}
```


## `app/src/main/java/com/dhanno/assistant/data/ai/AiRepository.kt`

```kotlin
package com.dhanno.assistant.data.ai

import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.domain.ExecutionPolicy
import com.dhanno.assistant.domain.TaskPlanner

data class AiReply(
    val text: String,
    val status: ServiceStatus,
    val providerLabel: String
)

/**
 * Single clean AI contract for DHANNO AI.
 * Currently backed by [OfflinePlaceholderAiRepository] until Firebase AI Logic
 * is confirmed and provisioned in AI Studio. Never embeds API keys or direct REST calls.
 */
interface AiRepository {
    val providerStatus: ServiceStatus
    val providerName: String
    suspend fun chat(
        userMessage: String,
        attachmentSummary: String?,
        language: String,
        approvedMemories: List<String> = emptyList()
    ): AiReply
    suspend fun suggestTaskPlan(goal: String): List<String>
    suspend fun generateUtilityTemplate(name: String, purpose: String): String
}

class OfflinePlaceholderAiRepository : AiRepository {
    override val providerStatus: ServiceStatus = ServiceStatus.LIMITED
    override val providerName: String =
        if (GeminiConfig.IS_BACKEND_CONNECTED) "Firebase AI Logic"
        else "Local Offline Helper (Gemini ${GeminiConfig.connectionStatus.label})"

    override suspend fun chat(
        userMessage: String,
        attachmentSummary: String?,
        language: String,
        approvedMemories: List<String>
    ): AiReply {
        val clean = userMessage.trim()
        val policy = ExecutionPolicy.evaluate(clean)
        val hasDevanagari = clean.any { it in '\u0900'..'\u097F' }
        val respondInEnglish = language == "EN" && !hasDevanagari

        val attachNote = if (!attachmentSummary.isNullOrBlank()) {
            if (respondInEnglish) {
                "\nAttachment check: $attachmentSummary (cloud file analysis unavailable in offline mode)."
            } else {
                "\nअटैचमेंट जाँच: $attachmentSummary (ऑफ़लाइन मोड में फाइल विश्लेषण उपलब्ध नहीं है)।"
            }
        } else ""

        val memoryHint = if (approvedMemories.isNotEmpty()) {
            if (respondInEnglish) {
                "\nSaved memory context active: ${approvedMemories.size} approved note(s)."
            } else {
                "\nसक्रिय यूजर-अप्रूव्ड मेमोरी: ${approvedMemories.size} सहेजी गई यादें।"
            }
        } else ""

        val baseReply = when {
            policy.requiresApproval -> {
                if (respondInEnglish) {
                    "Caution: This request involves a sensitive action (${policy.reason}). " +
                        "I will not spend money, place real trades, send messages, make calls, or delete data without your explicit approval."
                } else {
                    "सावधानी: इस अनुरोध में संवेदनशील क्रिया (${policy.reason}) जुड़ी है। " +
                        "बिना आपकी स्पष्ट अनुमति के मैं पैसे, असली ट्रेड, संदेश भेजने, कॉल करने या डेटा हटाने जैसा कोई काम नहीं करूँगी। " +
                        "Firebase AI Logic जुड़ने के बाद ही लाइव बुद्धिमान विश्लेषण उपलब्ध होगा।"
                }
            }
            clean.contains("ट्रेड", ignoreCase = true) || clean.contains("trade", ignoreCase = true) ||
                clean.contains("stock", ignoreCase = true) || clean.contains("market", ignoreCase = true) -> {
                if (respondInEnglish) {
                    "Paper Trading is active inside Trading Workspace (DEMO ONLY / SIMULATED data). " +
                        "I never guarantee profits — always verify risk sizing and stop loss first."
                } else {
                    "Trading Workspace में सुरक्षित पेपर ट्रेडिंग (DEMO ONLY / SIMULATED डेटा) चालू है। " +
                        "मैं मुनाफे की गारंटी नहीं देती — पहले रिस्क साइजिंग और स्टॉप-लॉस जाँचें।"
                }
            }
            clean.contains("plan", ignoreCase = true) || clean.contains("योजना", ignoreCase = true) ||
                clean.contains("task", ignoreCase = true) || clean.contains("काम", ignoreCase = true) -> {
                val steps = TaskPlanner.buildSteps(clean).take(4)
                    .mapIndexed { idx, s -> "${idx + 1}. $s" }.joinToString("\n")
                if (respondInEnglish) {
                    "I prepared an initial offline plan (save it inside Task Command):\n$steps"
                } else {
                    "मैंने एक प्रारंभिक ऑफ़लाइन योजना बनाई है (इसे Task Command में सेव कर सकते हैं):\n$steps"
                }
            }
            clean.contains("नमस्ते", ignoreCase = true) || clean.contains("hello", ignoreCase = true) ||
                clean.contains("hi", ignoreCase = true) -> {
                if (respondInEnglish) {
                    "Hello! I am DHANNO AI. I can speak and reply in both Hindi and English. Live Gemini AI requires Firebase Setup confirmation."
                } else {
                    "नमस्ते! मैं धन्नो AI हूँ। मैं हिंदी और अंग्रेजी दोनों में बात कर और बोल सकती हूँ। असली Gemini उत्तर के लिए Firebase सेटअप सक्षम करें।"
                }
            }
            respondInEnglish -> {
                "I received your message: \"$clean\". Note: Firebase AI Logic is not connected yet, " +
                    "so this is a transparent local guidance reply (LIMITED). Enable Firebase setup to connect real Gemini responses."
            }
            else -> {
                "तुम्हारा संदेश मिल गया: \"$clean\"।\n" +
                    "ईमानदार स्थिति: अभी Firebase AI Logic जुड़ा नहीं है, इसलिए यह ऑफ़लाइन स्थानीय उत्तर है। " +
                    "तुम Task Command, Voice Assistant, Photo Studio (लोकल एडिट), Video Storyboard, Paper Trading और Business Notes का अभी पूरा उपयोग कर सकती/सकते हो।"
            }
        }

        return AiReply(
            text = baseReply + attachNote + memoryHint,
            status = ServiceStatus.LIMITED,
            providerLabel = providerName
        )
    }

    override suspend fun suggestTaskPlan(goal: String): List<String> = TaskPlanner.buildSteps(goal)

    override suspend fun generateUtilityTemplate(name: String, purpose: String): String {
        val safeClassName = name.replace(Regex("[^a-zA-Z0-9]"), "")
            .ifBlank { "DhannoUtility" }
            .replaceFirstChar { it.uppercaseChar() }
        return """
            // [TEMPLATE - NOT EXECUTED]
            // Generated in isolated draft mode by DHANNO AI Tool Workshop
            // Review, test, and approve before installing or publishing.
            package com.dhanno.workshop.draft

            /**
             * Tool: $name
             * Purpose: $purpose
             * Permissions: None by default (least-privilege)
             */
            class $safeClassName {
                fun run(input: String): Result<String> {
                    if (input.isBlank()) {
                        return Result.failure(IllegalArgumentException("Input must not be blank"))
                    }
                    // TODO: Implement verified business logic inside sandbox
                    return Result.success("Validated input (${'$'}{input.length} chars) for $name")
                }
            }
        """.trimIndent()
    }
}
```


## `app/src/main/java/com/dhanno/assistant/data/ai/GeminiConfig.kt`

```kotlin
package com.dhanno.assistant.data.ai

import com.dhanno.assistant.data.model.ServiceStatus

/**
 * Honest, zero-secret configuration contract for Gemini / cloud AI integration.
 *
 * Security invariants:
 * - No GEMINI_API_KEY or client-side secret is ever embedded in source code or the APK.
 * - Cloud Gemini calls are intended to run exclusively via Firebase AI Logic + App Check
 *   once the user approves Firebase setup for applicationId `com.dhanno.assistant`.
 */
object GeminiConfig {
    const val PACKAGE_ID: String = "com.dhanno.assistant"
    const val RECOMMENDED_PRIMARY_MODEL: String = "gemini-4-hydrogen"
    const val RECOMMENDED_FALLBACK_MODEL: String = "gemini-3.5-flash-lite"
    const val AUTH_MECHANISM: String = "Firebase AI Logic + App Check (No Client API Key)"

    // Stays false until Firebase AI Logic is provisioned and wired for com.dhanno.assistant.
    const val IS_BACKEND_CONNECTED: Boolean = false

    val connectionStatus: ServiceStatus
        get() = if (IS_BACKEND_CONNECTED) ServiceStatus.WORKING else ServiceStatus.NOT_CONNECTED

    val statusMessageHi: String
        get() = if (IS_BACKEND_CONNECTED) {
            "Firebase AI Logic कनेक्टेड है।"
        } else {
            "NOT CONNECTED — कोई API की APK में हार्डकोड नहीं है। असली Gemini के लिए Firebase AI Logic सेटअप स्वीकृत करें।"
        }
}
```


## `app/src/main/java/com/dhanno/assistant/data/local/DhannoDao.kt`

```kotlin
package com.dhanno.assistant.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.dhanno.assistant.data.model.AppSettingsEntity
import com.dhanno.assistant.data.model.AuditLogEntity
import com.dhanno.assistant.data.model.BusinessEntryEntity
import com.dhanno.assistant.data.model.ChatMessageEntity
import com.dhanno.assistant.data.model.ConversationEntity
import com.dhanno.assistant.data.model.ImprovementEntity
import com.dhanno.assistant.data.model.MemoryEntity
import com.dhanno.assistant.data.model.NoteEntity
import com.dhanno.assistant.data.model.PaperOrderEntity
import com.dhanno.assistant.data.model.PositionEntity
import com.dhanno.assistant.data.model.QueuedRequestEntity
import com.dhanno.assistant.data.model.StoryboardShotEntity
import com.dhanno.assistant.data.model.StudioPromptHistoryEntity
import com.dhanno.assistant.data.model.TaskEntity
import com.dhanno.assistant.data.model.ToolEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DhannoDao {
    // Conversations & Chat
    @Query("SELECT * FROM conversations ORDER BY updatedAt DESC")
    fun observeConversations(): Flow<List<ConversationEntity>>

    @Insert
    suspend fun insertConversation(conversation: ConversationEntity): Long

    @Query("UPDATE conversations SET title = :title, updatedAt = :updatedAt WHERE id = :id")
    suspend fun renameConversation(id: Long, title: String, updatedAt: Long = System.currentTimeMillis())

    @Query("UPDATE conversations SET updatedAt = :updatedAt WHERE id = :id")
    suspend fun touchConversation(id: Long, updatedAt: Long = System.currentTimeMillis())

    @Query("DELETE FROM conversations WHERE id = :id")
    suspend fun deleteConversation(id: Long)

    @Query("DELETE FROM chat_messages WHERE conversationId = :conversationId")
    suspend fun deleteMessagesForConversation(conversationId: Long)

    @Query("SELECT * FROM chat_messages WHERE conversationId = :conversationId ORDER BY timestamp ASC")
    fun observeMessages(conversationId: Long): Flow<List<ChatMessageEntity>>

    @Insert
    suspend fun insertMessage(message: ChatMessageEntity): Long

    @Query("SELECT * FROM chat_messages ORDER BY timestamp ASC")
    suspend fun getAllMessages(): List<ChatMessageEntity>

    // Tasks
    @Query("SELECT * FROM tasks ORDER BY updatedAt DESC")
    fun observeTasks(): Flow<List<TaskEntity>>

    @Insert
    suspend fun insertTask(task: TaskEntity): Long

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Query("SELECT * FROM tasks")
    suspend fun getAllTasks(): List<TaskEntity>

    // Tools
    @Query("SELECT * FROM tools ORDER BY name ASC")
    fun observeTools(): Flow<List<ToolEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTool(tool: ToolEntity): Long

    @Query("SELECT COUNT(*) FROM tools")
    suspend fun getToolCount(): Int

    @Query("SELECT * FROM tools")
    suspend fun getAllTools(): List<ToolEntity>

    // Improvements
    @Query("SELECT * FROM improvements ORDER BY createdAt DESC")
    fun observeImprovements(): Flow<List<ImprovementEntity>>

    @Insert
    suspend fun insertImprovement(item: ImprovementEntity): Long

    @Update
    suspend fun updateImprovement(item: ImprovementEntity)

    @Query("SELECT COUNT(*) FROM improvements")
    suspend fun getImprovementCount(): Int

    @Query("SELECT * FROM improvements")
    suspend fun getAllImprovements(): List<ImprovementEntity>

    // Paper Trading
    @Query("SELECT * FROM paper_orders ORDER BY timestamp DESC")
    fun observePaperOrders(): Flow<List<PaperOrderEntity>>

    @Insert
    suspend fun insertPaperOrder(order: PaperOrderEntity): Long

    @Query("SELECT * FROM paper_positions ORDER BY symbol ASC")
    fun observePositions(): Flow<List<PositionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPosition(position: PositionEntity)

    @Query("DELETE FROM paper_positions WHERE symbol = :symbol")
    suspend fun deletePosition(symbol: String)

    @Query("DELETE FROM paper_orders")
    suspend fun clearPaperOrders()

    @Query("DELETE FROM paper_positions")
    suspend fun clearPositions()

    @Query("SELECT * FROM paper_orders")
    suspend fun getAllPaperOrders(): List<PaperOrderEntity>

    // Notes
    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    fun observeNotes(): Flow<List<NoteEntity>>

    @Insert
    suspend fun insertNote(note: NoteEntity): Long

    @Update
    suspend fun updateNote(note: NoteEntity)

    @Delete
    suspend fun deleteNote(note: NoteEntity)

    @Query("SELECT * FROM notes")
    suspend fun getAllNotes(): List<NoteEntity>

    // Storyboard
    @Query("SELECT * FROM storyboard_shots ORDER BY sceneNumber ASC, updatedAt ASC")
    fun observeShots(): Flow<List<StoryboardShotEntity>>

    @Insert
    suspend fun insertShot(shot: StoryboardShotEntity): Long

    @Delete
    suspend fun deleteShot(shot: StoryboardShotEntity)

    @Query("SELECT * FROM storyboard_shots")
    suspend fun getAllShots(): List<StoryboardShotEntity>

    // Audit Logs
    @Query("SELECT * FROM audit_logs ORDER BY timestamp DESC LIMIT 200")
    fun observeAuditLogs(): Flow<List<AuditLogEntity>>

    @Insert
    suspend fun insertAuditLog(log: AuditLogEntity): Long

    @Query("SELECT * FROM audit_logs ORDER BY timestamp DESC LIMIT 500")
    suspend fun getAllAuditLogs(): List<AuditLogEntity>

    // Settings
    @Query("SELECT * FROM app_settings WHERE id = 1")
    fun observeSettings(): Flow<AppSettingsEntity?>

    @Query("SELECT * FROM app_settings WHERE id = 1")
    suspend fun getSettings(): AppSettingsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSettings(settings: AppSettingsEntity)

    // Wipe user data (Settings & Privacy)
    @Query("DELETE FROM chat_messages")
    suspend fun clearAllMessages()

    @Query("DELETE FROM conversations")
    suspend fun clearAllConversations()

    @Query("DELETE FROM tasks")
    suspend fun clearAllTasks()

    @Query("DELETE FROM notes")
    suspend fun clearAllNotes()

    @Query("DELETE FROM storyboard_shots")
    suspend fun clearAllShots()

    // User-Approved Memory
    @Query("SELECT * FROM approved_memories ORDER BY createdAt DESC")
    fun observeMemories(): Flow<List<MemoryEntity>>

    @Insert
    suspend fun insertMemory(memory: MemoryEntity): Long

    @Update
    suspend fun updateMemory(memory: MemoryEntity)

    @Delete
    suspend fun deleteMemory(memory: MemoryEntity)

    @Query("SELECT * FROM approved_memories ORDER BY createdAt DESC")
    suspend fun getAllMemories(): List<MemoryEntity>

    @Query("DELETE FROM approved_memories")
    suspend fun clearAllMemories()

    // Business Expense & Income Ledger
    @Query("SELECT * FROM business_entries ORDER BY timestamp DESC")
    fun observeBusinessEntries(): Flow<List<BusinessEntryEntity>>

    @Insert
    suspend fun insertBusinessEntry(entry: BusinessEntryEntity): Long

    @Delete
    suspend fun deleteBusinessEntry(entry: BusinessEntryEntity)

    @Query("SELECT * FROM business_entries ORDER BY timestamp DESC")
    suspend fun getAllBusinessEntries(): List<BusinessEntryEntity>

    @Query("DELETE FROM business_entries")
    suspend fun clearAllBusinessEntries()

    // Photo & Video Prompt History
    @Query("SELECT * FROM studio_prompt_history ORDER BY timestamp DESC")
    fun observeStudioHistory(): Flow<List<StudioPromptHistoryEntity>>

    @Insert
    suspend fun insertStudioHistory(item: StudioPromptHistoryEntity): Long

    @Delete
    suspend fun deleteStudioHistory(item: StudioPromptHistoryEntity)

    @Query("SELECT * FROM studio_prompt_history ORDER BY timestamp DESC")
    suspend fun getAllStudioHistory(): List<StudioPromptHistoryEntity>

    @Query("DELETE FROM studio_prompt_history")
    suspend fun clearAllStudioHistory()

    // Offline Queued Requests
    @Query("SELECT * FROM queued_requests ORDER BY createdAt DESC")
    fun observeQueuedRequests(): Flow<List<QueuedRequestEntity>>

    @Insert
    suspend fun insertQueuedRequest(req: QueuedRequestEntity): Long

    @Update
    suspend fun updateQueuedRequest(req: QueuedRequestEntity)

    @Delete
    suspend fun deleteQueuedRequest(req: QueuedRequestEntity)

    @Query("SELECT * FROM queued_requests ORDER BY createdAt DESC")
    suspend fun getAllQueuedRequests(): List<QueuedRequestEntity>

    @Query("DELETE FROM queued_requests")
    suspend fun clearAllQueuedRequests()

    @Query("DELETE FROM audit_logs")
    suspend fun clearAllAuditLogs()
}
```


## `app/src/main/java/com/dhanno/assistant/data/local/DhannoDatabase.kt`

```kotlin
package com.dhanno.assistant.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.dhanno.assistant.data.model.AppSettingsEntity
import com.dhanno.assistant.data.model.AuditLogEntity
import com.dhanno.assistant.data.model.BusinessEntryEntity
import com.dhanno.assistant.data.model.ChatMessageEntity
import com.dhanno.assistant.data.model.ConversationEntity
import com.dhanno.assistant.data.model.ImprovementEntity
import com.dhanno.assistant.data.model.MemoryEntity
import com.dhanno.assistant.data.model.NoteEntity
import com.dhanno.assistant.data.model.PaperOrderEntity
import com.dhanno.assistant.data.model.PositionEntity
import com.dhanno.assistant.data.model.QueuedRequestEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.data.model.StoryboardShotEntity
import com.dhanno.assistant.data.model.StudioPromptHistoryEntity
import com.dhanno.assistant.data.model.TaskEntity
import com.dhanno.assistant.data.model.ToolEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Database(
    entities = [
        ConversationEntity::class,
        ChatMessageEntity::class,
        TaskEntity::class,
        ToolEntity::class,
        ImprovementEntity::class,
        PaperOrderEntity::class,
        PositionEntity::class,
        NoteEntity::class,
        StoryboardShotEntity::class,
        AuditLogEntity::class,
        MemoryEntity::class,
        BusinessEntryEntity::class,
        StudioPromptHistoryEntity::class,
        QueuedRequestEntity::class,
        AppSettingsEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class DhannoDatabase : RoomDatabase() {
    abstract fun dao(): DhannoDao

    companion object {
        @Volatile
        private var INSTANCE: DhannoDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `approved_memories` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`content` TEXT NOT NULL, " +
                        "`category` TEXT NOT NULL, " +
                        "`approvedByUser` INTEGER NOT NULL, " +
                        "`createdAt` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "ALTER TABLE `app_settings` ADD COLUMN `autoSpeakReplies` INTEGER NOT NULL DEFAULT 1"
                )
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `business_entries` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`type` TEXT NOT NULL, " +
                        "`title` TEXT NOT NULL, " +
                        "`amountInr` REAL NOT NULL, " +
                        "`category` TEXT NOT NULL, " +
                        "`note` TEXT NOT NULL, " +
                        "`timestamp` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `studio_prompt_history` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`studioType` TEXT NOT NULL, " +
                        "`promptText` TEXT NOT NULL, " +
                        "`aspectRatio` TEXT NOT NULL, " +
                        "`statusNote` TEXT NOT NULL, " +
                        "`timestamp` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `queued_requests` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`module` TEXT NOT NULL, " +
                        "`payload` TEXT NOT NULL, " +
                        "`status` TEXT NOT NULL, " +
                        "`createdAt` INTEGER NOT NULL)"
                )
            }
        }

        fun getInstance(context: Context): DhannoDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    DhannoDatabase::class.java,
                    "dhanno_local.db"
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

suspend fun seedInitialDataIfEmpty(dao: DhannoDao) = withContext(Dispatchers.IO) {
    if (dao.getSettings() == null) {
        dao.saveSettings(AppSettingsEntity())
    }

    if (dao.getToolCount() == 0) {
        val defaultTools = listOf(
            ToolEntity(
                name = "Local Goal Planner",
                purpose = "हिंदी/English लक्ष्य को चरणों और जोखिम जाँच में बदलता है।",
                permissions = "None (local computation)",
                status = ServiceStatus.WORKING.name,
                version = "1.0.0",
                health = "HEALTHY",
                securityScore = 10,
                reliabilityScore = 9,
                costTier = "FREE",
                compatibility = "Android 7+ Offline"
            ),
            ToolEntity(
                name = "Android Speech & Hindi TTS",
                purpose = "डिवाइस SpeechRecognizer और TextToSpeech से हिंदी बातचीत।",
                permissions = "RECORD_AUDIO (runtime)",
                status = ServiceStatus.WORKING.name,
                version = "1.0.0",
                health = "HEALTHY",
                securityScore = 9,
                reliabilityScore = 8,
                costTier = "FREE",
                compatibility = "Device Speech Service"
            ),
            ToolEntity(
                name = "CSV / JSON Safe Exporter",
                purpose = "बिजनेस नोट्स और ऐप डेटा को SAF के माध्यम से एक्सपोर्ट करता है।",
                permissions = "Storage Access Framework (zero broad storage)",
                status = ServiceStatus.WORKING.name,
                version = "1.0.0",
                health = "HEALTHY",
                securityScore = 10,
                reliabilityScore = 10,
                costTier = "FREE",
                compatibility = "All Android versions"
            ),
            ToolEntity(
                name = "Firebase AI Logic (Gemini)",
                purpose = "चैट, प्लानिंग, इमेज विश्लेषण और जेनरेशन के लिए क्लाउड AI।",
                permissions = "INTERNET + App Check",
                status = ServiceStatus.NOT_CONNECTED.name,
                version = "Pending setup",
                health = "OFFLINE",
                securityScore = 9,
                reliabilityScore = 9,
                costTier = "UNKNOWN",
                compatibility = "Requires Firebase consent"
            ),
            ToolEntity(
                name = "Live Market Broker Adapter",
                purpose = "असली ब्रोकर ऑर्डर और लाइव प्राइस फीड (डिफ़ॉल्ट बंद)।",
                permissions = "Server-side OAuth + per-order confirm",
                status = ServiceStatus.NOT_CONNECTED.name,
                version = "0.0.0-stub",
                health = "OFFLINE",
                securityScore = 8,
                reliabilityScore = 5,
                costTier = "PAID",
                compatibility = "Disabled until configured"
            ),
            ToolEntity(
                name = "Cloud Video Renderer (MP4)",
                purpose = "स्टोरीबोर्ड से असली MP4 वीडियो रेंडरिंग।",
                permissions = "Cloud provider API",
                status = ServiceStatus.NOT_CONNECTED.name,
                version = "0.0.0-stub",
                health = "OFFLINE",
                securityScore = 8,
                reliabilityScore = 6,
                costTier = "PAID",
                compatibility = "No provider connected"
            )
        )
        defaultTools.forEach { dao.upsertTool(it) }
    }

    if (dao.getImprovementCount() == 0) {
        val defaultImprovements = listOf(
            ImprovementEntity(
                title = "Firebase AI Logic (Gemini) जोड़ें",
                category = "CAPABILITY",
                priority = "HIGH",
                status = "BACKLOG",
                impactNote = "चैट, स्मार्ट प्लानिंग और इमेज विश्लेषण को असली Gemini से जोड़ेगा।",
                securityImpact = "App Check आवश्यक; कोई API की ऐप में नहीं रखी जाएगी।",
                costImpact = "Firebase टियर / उपयोग आधारित"
            ),
            ImprovementEntity(
                title = "Firestore क्लाउड सिंक और Google Sign-In",
                category = "CAPABILITY",
                priority = "HIGH",
                status = "BACKLOG",
                impactNote = "अभी डेटा केवल इस डिवाइस (Room) पर सेव है; रीइंस्टॉल पर हट सकता है।",
                securityImpact = "Google Sign-In (Credential Manager) + zero-trust rules",
                costImpact = "Firebase Spark मुफ्त कोटा"
            ),
            ImprovementEntity(
                title = "लाइव मार्केट डेटा API कनेक्टर",
                category = "UPGRADE",
                priority = "MEDIUM",
                status = "BACKLOG",
                impactNote = "अभी पेपर ट्रेडिंग में स्पष्ट SIMULATED डेटा उपयोग हो रहा है।",
                securityImpact = "API की केवल सर्वर-साइड पर सुरक्षित रखनी होगी।",
                costImpact = "डेटा प्रोवाइडर प्लान आवश्यक"
            )
        )
        defaultImprovements.forEach { dao.insertImprovement(it) }
    }
}
```


## `app/src/main/java/com/dhanno/assistant/data/model/DhannoModels.kt`

```kotlin
package com.dhanno.assistant.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Truth-Rule status labels mandated across DHANNO AI.
 * Never mark a feature WORKING unless its real implementation exists and runs.
 */
enum class ServiceStatus(val label: String, val labelHi: String) {
    WORKING("WORKING", "चालू"),
    LIMITED("LIMITED", "सीमित"),
    DEMO_ONLY("DEMO ONLY", "डेमो"),
    NOT_CONNECTED("NOT CONNECTED", "कनेक्ट नहीं"),
    BLOCKED("BLOCKED", "रुका हुआ")
}

enum class TaskState(val label: String, val labelHi: String) {
    QUEUED("queued", "कतार में"),
    PLANNING("planning", "योजना बन रही"),
    WAITING_FOR_APPROVAL("waiting for approval", "मंजूरी बाकी"),
    RUNNING("running", "चालू है"),
    VERIFYING("verifying", "जाँच हो रही"),
    COMPLETED("completed", "पूरा हुआ"),
    BLOCKED("blocked", "रुका हुआ"),
    FAILED("failed", "विफल"),
    CANCELLED("cancelled", "रद्द")
}

enum class AppScreen(
    val route: String,
    val title: String,
    val subtitleHi: String,
    val status: ServiceStatus
) {
    HOME("home", "DHANNO AI", "तुम्हारी Personal AI Assistant", ServiceStatus.WORKING),
    CHAT("chat", "AI Chat", "बुद्धिमान बातचीत (ऑफ़लाइन ड्राफ्ट मोड)", ServiceStatus.LIMITED),
    VOICE("voice", "Voice Assistant", "Android Speech और हिंदी TTS", ServiceStatus.WORKING),
    PHONE("phone", "Phone Assistant", "अनुमति-आधारित Android Intents", ServiceStatus.LIMITED),
    TASKS("tasks", "Task Center", "लक्ष्य से योजना और प्रगति ट्रैकर", ServiceStatus.WORKING),
    MEMORY("memory", "Memory Center", "यूज़र-स्वीकृत यादें, खोज और एक्सपोर्ट", ServiceStatus.WORKING),
    PHOTO("photo", "Photo Studio", "लोकल एडिट चालू • AI जनरेशन बंद", ServiceStatus.LIMITED),
    VIDEO("video", "Video Studio", "स्टोरीबोर्ड चालू • MP4 रेंडर बंद", ServiceStatus.LIMITED),
    TRADING("trading", "Trading Workspace", "सिर्फ़ पेपर ट्रेडिंग (सिमुलेटेड डेटा)", ServiceStatus.DEMO_ONLY),
    BUSINESS("business", "Business Assistant", "योजना, आय/व्यय बही और CSV एक्सपोर्ट", ServiceStatus.WORKING),
    TOOLS("tools", "Tool Workshop", "कोड/प्रोजेक्ट टेम्पलेट और सुरक्षा स्कैन", ServiceStatus.LIMITED),
    IMPROVE("improve", "Self-Improvement", "त्रुटि, फीडबैक और अपग्रेड बैकलॉग", ServiceStatus.LIMITED),
    SETTINGS("settings", "Settings & Privacy", "भाषा, थीम, सुरक्षा और डेटा नियंत्रण", ServiceStatus.WORKING),
    HELP("help", "Help & Activity", "सेटअप गाइड, सीमाएँ और गतिविधि इतिहास", ServiceStatus.WORKING)
}

@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val conversationId: Long,
    val content: String,
    val isUser: Boolean,
    val attachmentName: String? = null,
    val attachmentMime: String? = null,
    val attachmentSizeBytes: Long = 0L,
    val statusNote: String? = null,
    val isError: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val goal: String,
    val state: String = TaskState.QUEUED.name,
    val riskLevel: String = "LOW", // LOW, MEDIUM, HIGH
    val requiresApproval: Boolean = false,
    val approvalReason: String = "",
    val stepsText: String = "", // newline-delimited checklist with [x] / [ ]
    val progressPercent: Int = 0,
    val logsText: String = "",
    val evidenceText: String = "",
    val isPaused: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "tools")
data class ToolEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val name: String,
    val purpose: String,
    val permissions: String,
    val status: String, // ServiceStatus.name
    val version: String,
    val health: String, // HEALTHY, DEGRADED, OFFLINE
    val securityScore: Int, // 1-10
    val reliabilityScore: Int, // 1-10
    val costTier: String, // FREE, PAID, UNKNOWN
    val compatibility: String,
    val generatedCode: String = "",
    val previousCodeBackup: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "improvements")
data class ImprovementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val category: String, // ERROR, FEEDBACK, CAPABILITY, UPGRADE
    val priority: String, // HIGH, MEDIUM, LOW
    val status: String, // BACKLOG, STAGED, APPROVED, APPLIED, ROLLED_BACK
    val impactNote: String,
    val securityImpact: String,
    val costImpact: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "paper_orders")
data class PaperOrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val symbol: String,
    val side: String, // BUY, SELL
    val quantity: Double,
    val price: Double,
    val stopLoss: Double? = null,
    val target: Double? = null,
    val orderType: String = "MARKET",
    val estimatedValue: Double,
    val dataSourceLabel: String = "SIMULATED",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "paper_positions")
data class PositionEntity(
    @PrimaryKey val symbol: String,
    val quantity: Double,
    val averagePrice: Double,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val body: String,
    val category: String = "Business", // Business, Task, Research, Idea
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "storyboard_shots")
data class StoryboardShotEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val sceneNumber: Int,
    val title: String,
    val visualPrompt: String,
    val narrationHi: String,
    val durationSeconds: Int = 5,
    val aspectRatio: String = "16:9",
    val resolution: String = "1080p",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "audit_logs")
data class AuditLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val module: String,
    val action: String,
    val detail: String,
    val severity: String = "INFO", // INFO, WARN, BLOCK
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "approved_memories")
data class MemoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val content: String,
    val category: String = "Preference", // Preference, Fact, Goal
    val approvedByUser: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "app_settings")
data class AppSettingsEntity(
    @PrimaryKey val id: Int = 1,
    val language: String = "HI", // HI, EN, HINGLISH
    val darkTheme: Boolean = true,
    val ttsRate: Float = 0.95f,
    val ttsPitch: Float = 1.0f,
    val autoSpeakReplies: Boolean = true,
    val emergencyStop: Boolean = false,
    val paperCashInr: Double = 100000.0,
    val paperTradingKillSwitch: Boolean = false
)

enum class AvatarVisualState(val labelHi: String, val labelEn: String) {
    IDLE("तैयार", "Ready"),
    LISTENING("सुन रही हूँ", "Listening"),
    THINKING("सोच रही हूँ", "Thinking"),
    SPEAKING("बोल रही हूँ", "Speaking")
}

@Entity(tableName = "business_entries")
data class BusinessEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val type: String, // INCOME, EXPENSE
    val title: String,
    val amountInr: Double,
    val category: String = "General",
    val note: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "studio_prompt_history")
data class StudioPromptHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val studioType: String, // PHOTO, VIDEO
    val promptText: String,
    val aspectRatio: String = "1:1",
    val statusNote: String = "DRAFT SAVED • API NOT CONNECTED",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "queued_requests")
data class QueuedRequestEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val module: String, // CHAT, PHOTO, VIDEO
    val payload: String,
    val status: String = "QUEUED", // QUEUED, PROCESSED, CANCELLED
    val createdAt: Long = System.currentTimeMillis()
)
```


## `app/src/main/java/com/dhanno/assistant/domain/ExecutionPolicy.kt`

```kotlin
package com.dhanno.assistant.domain

data class PolicyDecision(
    val riskLevel: String, // LOW, MEDIUM, HIGH
    val requiresApproval: Boolean,
    val reason: String
)

/**
 * Autonomous execution safety gate enforcing explicit user approval
 * before spending money, real trades, messages/calls, publishing, deleting data,
 * or granting sensitive permissions.
 */
object ExecutionPolicy {
    private val highRiskPatterns = listOf(
        "real money" to "असली पैसे / वित्तीय लेन-देन",
        "transfer" to "पैसे ट्रांसफर",
        "buy stock" to "असली ट्रेड / निवेश",
        "sell stock" to "असली ट्रेड / निवेश",
        "broker" to "असली ब्रोकर ऑर्डर",
        "पैसे भेजो" to "पैसे ट्रांसफर",
        "खरीद" to "खरीदारी / खर्च",
        "भुगतान" to "भुगतान / खर्च",
        "payment" to "भुगतान / खर्च",
        "subscribe" to "सब्सक्रिप्शन / खर्च",
        "delete all" to "महत्वपूर्ण डेटा हटाना",
        "डिलीट" to "डेटा हटाना",
        "हटाओ" to "डेटा हटाना",
        "password" to "पासवर्ड / सुरक्षा सेटिंग",
        "otp" to "OTP / निजी सुरक्षा डेटा"
    )

    private val mediumRiskPatterns = listOf(
        "send message" to "संदेश भेजना",
        "whatsapp" to "बाहरी संदेश भेजना",
        "email" to "ईमेल भेजना",
        "संदेश भेजो" to "संदेश भेजना",
        "कॉल करो" to "फ़ोन कॉल करना",
        "call " to "फ़ोन कॉल करना",
        "publish" to "पब्लिक पब्लिश करना",
        "share" to "बाहरी सेवा पर डेटा साझा करना",
        "install" to "ऐप/टूल इंस्टॉल करना",
        "permission" to "संवेदनशील अनुमति बदलना",
        "परमिशन" to "संवेदनशील अनुमति बदलना"
    )

    fun evaluate(input: String): PolicyDecision {
        val text = input.trim().lowercase()
        if (text.isEmpty()) {
            return PolicyDecision("LOW", false, "कोई जोखिम नहीं")
        }

        for ((keyword, reason) in highRiskPatterns) {
            if (text.contains(keyword)) {
                return PolicyDecision("HIGH", true, reason)
            }
        }
        for ((keyword, reason) in mediumRiskPatterns) {
            if (text.contains(keyword)) {
                return PolicyDecision("MEDIUM", true, reason)
            }
        }
        return PolicyDecision("LOW", false, "कम जोखिम, रिवर्सेबल लोकल कार्य")
    }
}
```


## `app/src/main/java/com/dhanno/assistant/domain/FileValidation.kt`

```kotlin
package com.dhanno.assistant.domain

data class ValidationResult(
    val isValid: Boolean,
    val message: String
)

object FileValidation {
    const val MAX_ATTACHMENT_BYTES: Long = 20L * 1024L * 1024L // 20 MB

    private val allowedMimePrefixes = listOf("image/", "text/", "audio/")
    private val allowedExactMimes = setOf(
        "application/pdf",
        "application/json",
        "text/csv"
    )

    fun validateAttachment(mimeType: String?, sizeBytes: Long): ValidationResult {
        if (sizeBytes <= 0L) {
            return ValidationResult(false, "फाइल खाली है या साइज पढ़ा नहीं जा सका।")
        }
        if (sizeBytes > MAX_ATTACHMENT_BYTES) {
            return ValidationResult(false, "फाइल 20 MB सीमा से बड़ी है। कृपया छोटी फाइल चुनें।")
        }
        val mime = mimeType?.lowercase().orEmpty()
        val allowed = allowedMimePrefixes.any { mime.startsWith(it) } || mime in allowedExactMimes
        if (!allowed) {
            return ValidationResult(false, "असमर्थित फाइल प्रकार ($mime)। केवल इमेज, PDF, टेक्स्ट, CSV, JSON या ऑडियो अनुमत हैं।")
        }
        return ValidationResult(true, "फाइल सत्यापित (${sizeBytes / 1024} KB)")
    }

    fun checkToolCodeSafety(code: String): ValidationResult {
        val blockedPatterns = listOf(
            "Runtime.getRuntime" to "शेल/सिस्टम कमांड निष्पादन की अनुमति नहीं है",
            "ProcessBuilder" to "बाहरी प्रोसेस चलाना ब्लॉक है",
            "System.exit" to "ऐप को बलपूर्वक बंद करने वाला कोड ब्लॉक है",
            "GEMINI_API_KEY" to "हार्डकोडेड API की संदर्भ वर्जित है",
            "sk-" to "संभावित गुप्त कुंजी (secret key) मिली",
            "AIza" to "संभावित हार्डकोडेड Google API की मिली"
        )
        for ((pattern, reason) in blockedPatterns) {
            if (code.contains(pattern, ignoreCase = false)) {
                return ValidationResult(false, "सुरक्षा जाँच विफल: $reason")
            }
        }
        return ValidationResult(true, "स्टैटिक सुरक्षा जाँच पास (सैंडबॉक्स ड्राफ्ट — निष्पादित नहीं किया गया)")
    }

    fun escapeCsv(value: String): String {
        val safeValue = if (value.isNotEmpty() && value[0] in charArrayOf('=', '+', '-', '@', '\t', '\r')) {
            "'$value"
        } else {
            value
        }
        val sanitized = safeValue.replace("\"", "\"\"")
        return "\"$sanitized\""
    }
}
```


## `app/src/main/java/com/dhanno/assistant/domain/TaskPlanner.kt`

```kotlin
package com.dhanno.assistant.domain

import com.dhanno.assistant.data.model.TaskEntity
import com.dhanno.assistant.data.model.TaskState

/**
 * Deterministic local Hindi/English/Hinglish goal-to-plan converter.
 * Works fully offline without fabricating external tool execution.
 */
object TaskPlanner {
    fun buildSteps(goal: String): List<String> {
        val text = goal.lowercase()
        val steps = mutableListOf<String>()

        steps.add("लक्ष्य का स्पष्ट उद्देश्य और सफलता मानदंड तय करें")
        steps.add("उपलब्ध लोकल टूल्स और आवश्यक अनुमतियों की जाँच करें")

        when {
            text.contains("video") || text.contains("वीडियो") || text.contains("reel") -> {
                steps.add("Video Studio में दृश्य-वार स्टोरीबोर्ड और वॉइस स्क्रिप्ट तैयार करें")
                steps.add("अवधि, 16:9/9:16 अनुपात और रेंडरिंग सीमाएँ सत्यापित करें")
                steps.add("क्लाउड रेंडरर उपलब्ध न होने पर ड्राफ्ट प्रॉम्प्ट एक्सपोर्ट करें")
            }
            text.contains("photo") || text.contains("फोटो") || text.contains("image") -> {
                steps.add("Photo Picker से सुरक्षित रूप से इमेज चुनें (कोई ब्रॉड स्टोरेज परमिशन नहीं)")
                steps.add("Photo Studio में लोकल रंग/रोटेशन सुधार लागू करें")
                steps.add("आउटपुट का प्रीव्यू जाँचकर JPEG के रूप में सहेजें")
            }
            text.contains("trade") || text.contains("ट्रेड") || text.contains("stock") || text.contains("nifty") -> {
                steps.add("SIMULATED / पेपर ट्रेडिंग मोड में ही रणनीति जाँचें (असली ऑर्डर बंद)")
                steps.add("रिस्क साइजिंग, स्टॉप-लॉस और टारगेट अनुपात की गणना करें")
                steps.add("ब्रोकर ऑर्डर के लिए अलग से स्पष्ट पुष्टि और ऑडिट लॉग अनिवार्य रखें")
            }
            text.contains("business") || text.contains("बिजनेस") || text.contains("csv") || text.contains("report") -> {
                steps.add("Business मॉड्यूल में मुख्य बिंदु और डेटा नोट्स तैयार करें")
                steps.add("CSV/JSON एक्सपोर्ट से पहले गोपनीय जानकारी की जाँच करें")
                steps.add("बाहरी सेवा पर साझा करने से पहले उपयोगकर्ता की मंजूरी लें")
            }
            text.contains("tool") || text.contains("script") || text.contains("code") || text.contains("टूल") -> {
                steps.add("Tool Workshop में सुरक्षा और अनुमति समीक्षा के साथ ड्राफ्ट टेम्पलेट बनाएँ")
                steps.add("स्टैटिक सुरक्षा जाँच चलाएँ (असुरक्षित exec/secret पैटर्न ब्लॉक करें)")
                steps.add("इंस्टॉल या पब्लिश करने से पहले मानव स्वीकृति लें")
            }
            else -> {
                steps.add("मुख्य कार्य को छोटे सत्यापन योग्य उप-कार्यों में बाँटें")
                steps.add("केवल स्वीकृत और उपलब्ध लोकल टूल्स का उपयोग करें")
            }
        }

        val decision = ExecutionPolicy.evaluate(goal)
        if (decision.requiresApproval) {
            steps.add("मंजूरी गेट: '${decision.reason}' से पहले स्पष्ट पुष्टि लें")
        }
        steps.add("परिणाम की सत्यता जाँचें और वास्तविक प्रमाण/सीमाएँ दर्ज करें")
        return steps
    }

    fun createTaskFromGoal(goal: String): TaskEntity {
        val cleanGoal = goal.trim()
        val decision = ExecutionPolicy.evaluate(cleanGoal)
        val steps = buildSteps(cleanGoal)
        val title = if (cleanGoal.length > 42) cleanGoal.take(42).trim() + "…" else cleanGoal
        val initialState = if (decision.requiresApproval) {
            TaskState.WAITING_FOR_APPROVAL.name
        } else {
            TaskState.QUEUED.name
        }
        val stepsText = steps.joinToString("\n") { "[ ] $it" }
        val log = buildString {
            append("[PLAN] ${steps.size} चरण तैयार किए गए।")
            if (decision.requiresApproval) {
                append("\n[GATE] रोक: ${decision.reason} के लिए उपयोगकर्ता की अनुमति आवश्यक।")
            }
        }
        return TaskEntity(
            title = title,
            goal = cleanGoal,
            state = initialState,
            riskLevel = decision.riskLevel,
            requiresApproval = decision.requiresApproval,
            approvalReason = decision.reason,
            stepsText = stepsText,
            progressPercent = 0,
            logsText = log,
            evidenceText = "योजना स्थानीय TaskPlanner से बनी (ऑफ़लाइन सत्यापित)।"
        )
    }

    fun toggleStep(stepsText: String, index: Int): Pair<String, Int> {
        val lines = stepsText.lines().filter { it.isNotBlank() }.toMutableList()
        if (index !in lines.indices) return stepsText to 0
        val line = lines[index]
        lines[index] = if (line.startsWith("[x] ")) {
            "[ ] " + line.removePrefix("[x] ")
        } else {
            "[x] " + line.removePrefix("[ ] ")
        }
        val done = lines.count { it.startsWith("[x] ") }
        val pct = if (lines.isEmpty()) 0 else (done * 100) / lines.size
        return lines.joinToString("\n") to pct
    }
}
```


## `app/src/main/java/com/dhanno/assistant/domain/TradingEngine.kt`

```kotlin
package com.dhanno.assistant.domain

import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

data class SimulatedBar(
    val dayIndex: Int,
    val label: String,
    val closePrice: Double
)

data class SimulatedInstrument(
    val symbol: String,
    val name: String,
    val sourceLabel: String = "DEMO ONLY • SIMULATED",
    val bars: List<SimulatedBar>
) {
    val lastPrice: Double get() = bars.lastOrNull()?.closePrice ?: 0.0
    val changePercent: Double
        get() {
            if (bars.size < 2) return 0.0
            val prev = bars[bars.lastIndex - 1].closePrice
            return if (prev > 0) ((lastPrice - prev) / prev) * 100.0 else 0.0
        }
}

data class RiskSizingResult(
    val maxRiskAmountInr: Double,
    val perShareRisk: Double,
    val suggestedQuantity: Int,
    val rewardRiskRatio: Double?,
    val warning: String?
)

data class BacktestSummary(
    val symbol: String,
    val shortWindow: Int,
    val longWindow: Int,
    val totalTrades: Int,
    val returnPercent: Double,
    val maxDrawdownPercent: Double,
    val dataSourceLabel: String = "SIMULATED HISTORICAL SERIES — NOT LIVE MARKET DATA"
)

/**
 * Pure financial indicator & paper trading validation engine.
 * IMPORTANT: Never invents live prices or promises returns. Sample series are
 * explicitly labeled SIMULATED for offline paper trading & strategy education only.
 */
object TradingEngine {

    val simulatedInstruments: List<SimulatedInstrument> = listOf(
        SimulatedInstrument(
            symbol = "DEMO-INDEX",
            name = "Simulated Index ETF",
            bars = buildDeterministicSeries(start = 240.0, stepSeed = listOf(1.2, -0.8, 1.8, 0.9, -1.5, 2.1, 0.4, -0.6, 1.5, 1.1, -1.9, 0.7, 2.4, -0.5, 1.3, 0.8, -1.2, 1.6, 0.9, -0.4, 2.0, -0.7, 1.4, 0.6))
        ),
        SimulatedInstrument(
            symbol = "DEMO-TECH",
            name = "Simulated Tech Basket",
            bars = buildDeterministicSeries(start = 1520.0, stepSeed = listOf(8.0, -12.0, 15.0, 6.0, -18.0, 22.0, -5.0, 11.0, 14.0, -9.0, 7.0, 19.0, -14.0, 6.0, 13.0, -8.0, 21.0, -11.0, 16.0, 5.0, -7.0, 12.0, 9.0, -4.0))
        ),
        SimulatedInstrument(
            symbol = "DEMO-GOLD",
            name = "Simulated Gold ETF",
            bars = buildDeterministicSeries(start = 68.5, stepSeed = listOf(0.4, 0.2, -0.3, 0.5, 0.1, -0.2, 0.6, 0.3, -0.4, 0.2, 0.5, -0.1, 0.3, -0.5, 0.4, 0.2, 0.1, -0.2, 0.5, 0.3, -0.3, 0.4, 0.2, 0.1))
        )
    )

    private fun buildDeterministicSeries(start: Double, stepSeed: List<Double>): List<SimulatedBar> {
        var price = start
        return stepSeed.mapIndexed { idx, delta ->
            price = max(1.0, price + delta)
            SimulatedBar(
                dayIndex = idx + 1,
                label = "D${idx + 1}",
                closePrice = (price * 100.0).toLong() / 100.0
            )
        }
    }

    fun calculateSma(prices: List<Double>, period: Int): Double? {
        if (period <= 0 || prices.size < period) return null
        return prices.takeLast(period).average()
    }

    fun calculateRsi(prices: List<Double>, period: Int = 14): Double? {
        if (period <= 0 || prices.size <= period) return null
        var gains = 0.0
        var losses = 0.0
        val start = prices.size - period
        for (i in start until prices.size) {
            val change = prices[i] - prices[i - 1]
            if (change > 0) gains += change else losses += abs(change)
        }
        val avgGain = gains / period
        val avgLoss = losses / period
        if (avgLoss == 0.0) return 100.0
        val rs = avgGain / avgLoss
        return 100.0 - (100.0 / (1.0 + rs))
    }

    fun calculateRiskSizing(
        capitalInr: Double,
        riskPercent: Double,
        entryPrice: Double,
        stopLossPrice: Double,
        targetPrice: Double?
    ): RiskSizingResult {
        if (capitalInr <= 0 || entryPrice <= 0 || stopLossPrice <= 0) {
            return RiskSizingResult(0.0, 0.0, 0, null, "सही पूँजी, एंट्री और स्टॉप-लॉस मान दर्ज करें।")
        }
        val perShareRisk = abs(entryPrice - stopLossPrice)
        if (perShareRisk < 0.01) {
            return RiskSizingResult(0.0, 0.0, 0, null, "स्टॉप-लॉस एंट्री प्राइस से अलग होना चाहिए।")
        }
        val clampedRiskPct = min(max(riskPercent, 0.1), 10.0)
        val maxRiskInr = capitalInr * (clampedRiskPct / 100.0)
        val qty = (maxRiskInr / perShareRisk).toInt().coerceAtLeast(0)
        val rr = targetPrice?.let { target ->
            val reward = abs(target - entryPrice)
            if (reward > 0) reward / perShareRisk else null
        }
        val warning = when {
            riskPercent > 2.0 -> "चेतावनी: 2% से अधिक रिस्क प्रति ट्रेड उच्च जोखिम माना जाता है।"
            rr != null && rr < 1.5 -> "सावधानी: Risk-Reward अनुपात (${String.format("%.2f", rr)}:1) कम है।"
            else -> null
        }
        return RiskSizingResult(maxRiskInr, perShareRisk, qty, rr, warning)
    }

    fun runSmaCrossoverBacktest(
        instrument: SimulatedInstrument,
        shortWindow: Int = 3,
        longWindow: Int = 7
    ): BacktestSummary {
        val prices = instrument.bars.map { it.closePrice }
        if (prices.size <= longWindow || shortWindow >= longWindow || shortWindow < 1) {
            return BacktestSummary(instrument.symbol, shortWindow, longWindow, 0, 0.0, 0.0)
        }

        var cash = 100000.0
        var shares = 0.0
        var trades = 0
        var peakEquity = cash
        var maxDrawdownPct = 0.0

        for (i in longWindow until prices.size) {
            val slice = prices.subList(0, i + 1)
            val shortSma = calculateSma(slice, shortWindow) ?: continue
            val longSma = calculateSma(slice, longWindow) ?: continue
            val price = prices[i]

            if (shortSma > longSma && shares == 0.0) {
                shares = cash / price
                cash = 0.0
                trades++
            } else if (shortSma < longSma && shares > 0.0) {
                cash = shares * price
                shares = 0.0
                trades++
            }

            val equity = cash + (shares * price)
            if (equity > peakEquity) peakEquity = equity
            val dd = if (peakEquity > 0) ((peakEquity - equity) / peakEquity) * 100.0 else 0.0
            if (dd > maxDrawdownPct) maxDrawdownPct = dd
        }

        val finalEquity = cash + (shares * prices.last())
        val returnPct = ((finalEquity - 100000.0) / 100000.0) * 100.0
        return BacktestSummary(
            symbol = instrument.symbol,
            shortWindow = shortWindow,
            longWindow = longWindow,
            totalTrades = trades,
            returnPercent = returnPct,
            maxDrawdownPercent = maxDrawdownPct
        )
    }

    fun validatePaperOrder(
        side: String,
        quantity: Double,
        price: Double,
        cashAvailable: Double,
        ownedQuantity: Double,
        killSwitchActive: Boolean
    ): String? {
        if (killSwitchActive) return "KILL SWITCH सक्रिय है — सभी पेपर ऑर्डर रुके हैं।"
        if (quantity <= 0.0) return "मात्रा 0 से अधिक होनी चाहिए।"
        if (price <= 0.0) return "मूल्य मान्य नहीं है।"
        val value = quantity * price
        return when (side.uppercase()) {
            "BUY" -> if (value > cashAvailable) "अपर्याप्त पेपर बैलेंस (उपलब्ध: ₹${String.format("%.2f", cashAvailable)})।" else null
            "SELL" -> if (quantity > ownedQuantity) "अपर्याप्त होल्डिंग (उपलब्ध: $ownedQuantity)।" else null
            else -> "अमान्य ऑर्डर प्रकार।"
        }
    }
}
```


## `app/src/main/java/com/dhanno/assistant/service/DhannoAccessibilityService.kt`

```kotlin
package com.dhanno.assistant.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Strictly opt-in, privacy-preserving Accessibility Service for DHANNO AI.
 *
 * Safety invariants:
 * - Only runs when explicitly enabled by the user in Android Accessibility Settings.
 * - Never performs gestures, taps, form submissions, or automated input.
 * - Never reads or stores password fields or text from known sensitive categories.
 * - Keeps only the latest non-sensitive active app package label in memory; never sends it over the network.
 */
class DhannoAccessibilityService : AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()
        _isServiceConnected.value = true
        _lastActiveSummary.value = "सक्रिय (केवल आपकी अनुमति पर, पासवर्ड व निजी डेटा ब्लॉक)"
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        if (event.isPassword) return
        if (event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return

        val pkg = event.packageName?.toString().orEmpty()
        if (!isSafePackageToDisplay(pkg)) {
            _lastActiveSummary.value = "संवेदनशील ऐप — पठन स्वतः स्किप किया गया।"
            return
        }
        _lastActiveSummary.value = "सक्रिय स्क्रीन ऐप: $pkg"
    }

    override fun onInterrupt() {
        _lastActiveSummary.value = "सेवा बाधित — कोई स्क्रीन डेटा संग्रहीत नहीं है।"
    }

    override fun onDestroy() {
        _isServiceConnected.value = false
        _lastActiveSummary.value = "बंद (डेटा साफ किया गया)"
        super.onDestroy()
    }

    companion object {
        private val BLOCKED_KEYWORDS = listOf(
            "bank", "pay", "upi", "wallet", "auth", "password",
            "keyguard", "systemui.keyguard", "permissioncontroller",
            "phonepe", "paytm", "gpay", "bhim"
        )

        private val _isServiceConnected = MutableStateFlow(false)
        val isServiceConnected: StateFlow<Boolean> = _isServiceConnected.asStateFlow()

        private val _lastActiveSummary = MutableStateFlow("सक्षम नहीं (Android Settings में वैकल्पिक)")
        val lastActiveSummary: StateFlow<String> = _lastActiveSummary.asStateFlow()

        /**
         * Pure helper verified by unit tests: skips blank packages and sensitive banking/auth apps.
         */
        fun isSafePackageToDisplay(packageName: String): Boolean {
            val clean = packageName.trim().lowercase()
            if (clean.isEmpty()) return false
            return BLOCKED_KEYWORDS.none { clean.contains(it) }
        }
    }
}
```


## `app/src/main/java/com/dhanno/assistant/ui/DhannoViewModel.kt`

```kotlin
package com.dhanno.assistant.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dhanno.assistant.data.ai.AiRepository
import com.dhanno.assistant.data.ai.OfflinePlaceholderAiRepository
import com.dhanno.assistant.data.local.DhannoDatabase
import com.dhanno.assistant.data.local.seedInitialDataIfEmpty
import com.dhanno.assistant.data.model.AppSettingsEntity
import com.dhanno.assistant.data.model.AuditLogEntity
import com.dhanno.assistant.data.model.BusinessEntryEntity
import com.dhanno.assistant.data.model.ChatMessageEntity
import com.dhanno.assistant.data.model.ConversationEntity
import com.dhanno.assistant.data.model.ImprovementEntity
import com.dhanno.assistant.data.model.MemoryEntity
import com.dhanno.assistant.data.model.NoteEntity
import com.dhanno.assistant.data.model.PaperOrderEntity
import com.dhanno.assistant.data.model.PositionEntity
import com.dhanno.assistant.data.model.QueuedRequestEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.data.model.StoryboardShotEntity
import com.dhanno.assistant.data.model.StudioPromptHistoryEntity
import com.dhanno.assistant.data.model.TaskEntity
import com.dhanno.assistant.data.model.TaskState
import com.dhanno.assistant.data.model.ToolEntity
import com.dhanno.assistant.domain.FileValidation
import com.dhanno.assistant.domain.TaskPlanner
import com.dhanno.assistant.domain.TradingEngine
import com.dhanno.assistant.util.NetworkMonitor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class DhannoViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val dao = DhannoDatabase.getInstance(application).dao()
    private val networkMonitor = NetworkMonitor(application)
    val aiRepository: AiRepository = OfflinePlaceholderAiRepository()

    val isOnline: StateFlow<Boolean> = networkMonitor.isOnline

    private val _activeConversationId = MutableStateFlow<Long?>(null)
    val activeConversationId: StateFlow<Long?> = _activeConversationId.asStateFlow()

    private val _isChatBusy = MutableStateFlow(false)
    val isChatBusy: StateFlow<Boolean> = _isChatBusy.asStateFlow()

    private val _statusBannerMessage = MutableStateFlow<String?>(null)
    val statusBannerMessage: StateFlow<String?> = _statusBannerMessage.asStateFlow()

    private val _pendingSpeakText = MutableStateFlow<String?>(null)
    val pendingSpeakText: StateFlow<String?> = _pendingSpeakText.asStateFlow()

    val settings: StateFlow<AppSettingsEntity> = dao.observeSettings()
        .map { it ?: AppSettingsEntity() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppSettingsEntity())

    val conversations: StateFlow<List<ConversationEntity>> = dao.observeConversations()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val messages: StateFlow<List<ChatMessageEntity>> = _activeConversationId
        .flatMapLatest { convId ->
            if (convId == null) flowOf(emptyList()) else dao.observeMessages(convId)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val tasks: StateFlow<List<TaskEntity>> = dao.observeTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val tools: StateFlow<List<ToolEntity>> = dao.observeTools()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val improvements: StateFlow<List<ImprovementEntity>> = dao.observeImprovements()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val paperOrders: StateFlow<List<PaperOrderEntity>> = dao.observePaperOrders()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val positions: StateFlow<List<PositionEntity>> = dao.observePositions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val notes: StateFlow<List<NoteEntity>> = dao.observeNotes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val storyboardShots: StateFlow<List<StoryboardShotEntity>> = dao.observeShots()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val auditLogs: StateFlow<List<AuditLogEntity>> = dao.observeAuditLogs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val memories: StateFlow<List<MemoryEntity>> = dao.observeMemories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val businessEntries: StateFlow<List<BusinessEntryEntity>> = dao.observeBusinessEntries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val studioHistory: StateFlow<List<StudioPromptHistoryEntity>> = dao.observeStudioHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val queuedRequests: StateFlow<List<QueuedRequestEntity>> = dao.observeQueuedRequests()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            seedInitialDataIfEmpty(dao)
            dao.observeConversations().collect { list ->
                if (_activeConversationId.value == null && list.isNotEmpty()) {
                    _activeConversationId.value = list.first().id
                }
                if (list.isEmpty()) {
                    createConversation("नमस्ते धन्नो")
                }
            }
        }
    }

    override fun onCleared() {
        networkMonitor.unregister()
        super.onCleared()
    }

    fun clearBanner() {
        _statusBannerMessage.value = null
    }

    fun clearPendingSpeak() {
        _pendingSpeakText.value = null
    }

    fun postNotice(message: String) {
        _statusBannerMessage.value = message
    }

    private suspend fun logAudit(module: String, action: String, detail: String, severity: String = "INFO") {
        dao.insertAuditLog(
            AuditLogEntity(module = module, action = action, detail = detail, severity = severity)
        )
    }

    // --- Chat ---
    fun createConversation(title: String = "नई बातचीत") {
        viewModelScope.launch {
            val convId = dao.insertConversation(ConversationEntity(title = title.trim().ifBlank { "नई बातचीत" }))
            dao.insertMessage(
                ChatMessageEntity(
                    conversationId = convId,
                    content = "नमस्ते! मैं धन्नो AI हूँ। बताओ, आज तुम्हारी क्या मदद करूँ?",
                    isUser = false,
                    statusNote = "LOCAL GREETING • Firebase AI Logic NOT CONNECTED"
                )
            )
            _activeConversationId.value = convId
            logAudit("CHAT", "CREATE_CONVERSATION", "Started conversation #$convId")
        }
    }

    fun selectConversation(id: Long) {
        _activeConversationId.value = id
    }

    fun renameConversation(id: Long, newTitle: String) {
        val clean = newTitle.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.renameConversation(id, clean)
            logAudit("CHAT", "RENAME_CONVERSATION", "Renamed #$id to $clean")
        }
    }

    fun deleteConversation(id: Long) {
        viewModelScope.launch {
            dao.deleteMessagesForConversation(id)
            dao.deleteConversation(id)
            if (_activeConversationId.value == id) {
                _activeConversationId.value = null
            }
            logAudit("CHAT", "DELETE_CONVERSATION", "Deleted conversation #$id", "WARN")
        }
    }

    fun sendChatMessage(
        text: String,
        attachmentName: String? = null,
        attachmentMime: String? = null,
        attachmentSizeBytes: Long = 0L
    ) {
        val trimmed = text.trim()
        if (trimmed.isEmpty() && attachmentName == null) return
        if (settings.value.emergencyStop) {
            _statusBannerMessage.value = "आपातकालीन रोक सक्रिय है — नया AI अनुरोध रुका हुआ है।"
            return
        }

        viewModelScope.launch {
            _isChatBusy.value = true
            try {
                val convId = _activeConversationId.value ?: run {
                    val created = dao.insertConversation(ConversationEntity(title = trimmed.take(28).ifBlank { "फाइल चैट" }))
                    _activeConversationId.value = created
                    created
                }
                val contentText = if (trimmed.isNotEmpty()) trimmed else "अटैचमेंट साझा किया: $attachmentName"
                dao.insertMessage(
                    ChatMessageEntity(
                        conversationId = convId,
                        content = contentText,
                        isUser = true,
                        attachmentName = attachmentName,
                        attachmentMime = attachmentMime,
                        attachmentSizeBytes = attachmentSizeBytes
                    )
                )
                dao.touchConversation(convId)

                val attachSummary = attachmentName?.let {
                    "$it (${attachmentMime ?: "unknown"}, ${attachmentSizeBytes / 1024} KB)"
                }
                val approvedMemTexts = memories.value.filter { it.approvedByUser }.map { it.content }
                val reply = aiRepository.chat(
                    userMessage = contentText,
                    attachmentSummary = attachSummary,
                    language = settings.value.language,
                    approvedMemories = approvedMemTexts
                )
                dao.insertMessage(
                    ChatMessageEntity(
                        conversationId = convId,
                        content = reply.text,
                        isUser = false,
                        statusNote = "${reply.status.label} • ${reply.providerLabel}"
                    )
                )
                if (settings.value.autoSpeakReplies) {
                    _pendingSpeakText.value = reply.text
                }
                dao.touchConversation(convId)
                logAudit("CHAT", "MESSAGE_SENT", "Local offline reply generated (${reply.status.label})")
            } catch (e: Exception) {
                val convId = _activeConversationId.value
                if (convId != null) {
                    dao.insertMessage(
                        ChatMessageEntity(
                            conversationId = convId,
                            content = "संदेश संसाधित करने में त्रुटि: ${e.localizedMessage ?: "Unknown error"}",
                            isUser = false,
                            isError = true,
                            statusNote = "ERROR"
                        )
                    )
                }
                logAudit("CHAT", "ERROR", e.localizedMessage ?: "Chat error", "BLOCK")
            } finally {
                _isChatBusy.value = false
            }
        }
    }

    // --- Task Command Center ---
    fun addGoalTask(goal: String) {
        val clean = goal.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            val task = TaskPlanner.createTaskFromGoal(clean)
            dao.insertTask(task)
            logAudit(
                "TASKS",
                "TASK_PLANNED",
                "Goal planned (${task.riskLevel}): ${task.title}",
                if (task.requiresApproval) "WARN" else "INFO"
            )
            _statusBannerMessage.value = if (task.requiresApproval) {
                "टास्क योजना बन गई — संवेदनशील क्रिया के लिए मंजूरी आवश्यक है।"
            } else {
                "टास्क सफलतापूर्वक जोड़ा गया।"
            }
        }
    }

    fun approveTask(task: TaskEntity) {
        if (settings.value.emergencyStop) {
            _statusBannerMessage.value = "पहले आपातकालीन रोक (Emergency Stop) हटाएँ।"
            return
        }
        viewModelScope.launch {
            val updatedLog = task.logsText + "\n[APPROVED] उपयोगकर्ता ने अनुमति दी।"
            dao.updateTask(
                task.copy(
                    state = TaskState.RUNNING.name,
                    requiresApproval = false,
                    logsText = updatedLog,
                    isPaused = false,
                    updatedAt = System.currentTimeMillis()
                )
            )
            logAudit("TASKS", "TASK_APPROVED", "Approved task #${task.id}: ${task.title}")
        }
    }

    fun toggleTaskStep(task: TaskEntity, stepIndex: Int) {
        viewModelScope.launch {
            val (newSteps, pct) = TaskPlanner.toggleStep(task.stepsText, stepIndex)
            val newState = when {
                pct == 100 && !task.requiresApproval -> TaskState.COMPLETED.name
                task.state == TaskState.QUEUED.name || task.state == TaskState.COMPLETED.name -> TaskState.RUNNING.name
                else -> task.state
            }
            val evidence = if (pct == 100) {
                "सभी ${newSteps.lines().count { it.isNotBlank() }} चरण उपयोगकर्ता द्वारा सत्यापित।"
            } else task.evidenceText
            dao.updateTask(
                task.copy(
                    stepsText = newSteps,
                    progressPercent = pct,
                    state = newState,
                    evidenceText = evidence,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    fun updateTaskState(task: TaskEntity, targetState: TaskState, paused: Boolean = task.isPaused, reason: String = "") {
        viewModelScope.launch {
            val note = if (reason.isNotBlank()) "[$targetState] $reason" else "[STATE] -> ${targetState.label}"
            dao.updateTask(
                task.copy(
                    state = targetState.name,
                    isPaused = paused,
                    logsText = (task.logsText + "\n$note").trim(),
                    updatedAt = System.currentTimeMillis()
                )
            )
            logAudit("TASKS", "STATE_CHANGE", "#${task.id} -> ${targetState.name}")
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            dao.deleteTask(task)
            logAudit("TASKS", "TASK_DELETED", "Deleted task #${task.id}", "WARN")
        }
    }

    // --- Autonomous Tool Workshop ---
    fun generateAndSaveTool(name: String, purpose: String, permissions: String) {
        val cleanName = name.trim()
        val cleanPurpose = purpose.trim()
        if (cleanName.isEmpty() || cleanPurpose.isEmpty()) return
        viewModelScope.launch {
            val code = aiRepository.generateUtilityTemplate(cleanName, cleanPurpose)
            val safety = FileValidation.checkToolCodeSafety(code)
            val toolStatus = if (safety.isValid) ServiceStatus.DEMO_ONLY.name else ServiceStatus.BLOCKED.name
            val tool = ToolEntity(
                name = cleanName,
                purpose = cleanPurpose,
                permissions = permissions.trim().ifBlank { "None (sandbox draft)" },
                status = toolStatus,
                version = "0.1.0-draft",
                health = if (safety.isValid) "HEALTHY" else "DEGRADED",
                securityScore = if (safety.isValid) 9 else 2,
                reliabilityScore = 7,
                costTier = "FREE",
                compatibility = "Kotlin / Draft only (not executed)",
                generatedCode = code,
                previousCodeBackup = ""
            )
            dao.upsertTool(tool)
            logAudit("TOOLS", "GENERATE_TEMPLATE", "$cleanName — ${safety.message}", if (safety.isValid) "INFO" else "BLOCK")
            _statusBannerMessage.value = safety.message
        }
    }

    fun runToolSafetyScan(tool: ToolEntity) {
        viewModelScope.launch {
            val result = FileValidation.checkToolCodeSafety(tool.generatedCode)
            dao.upsertTool(
                tool.copy(
                    securityScore = if (result.isValid) 9 else 2,
                    health = if (result.isValid) "HEALTHY" else "DEGRADED",
                    updatedAt = System.currentTimeMillis()
                )
            )
            _statusBannerMessage.value = result.message
            logAudit("TOOLS", "SAFETY_SCAN", "${tool.name}: ${result.message}", if (result.isValid) "INFO" else "BLOCK")
        }
    }

    fun saveToolCodeRevision(tool: ToolEntity, updatedCode: String) {
        viewModelScope.launch {
            val safety = FileValidation.checkToolCodeSafety(updatedCode)
            val bump = incrementPatch(tool.version)
            dao.upsertTool(
                tool.copy(
                    previousCodeBackup = tool.generatedCode,
                    generatedCode = updatedCode,
                    version = bump,
                    status = if (safety.isValid) tool.status else ServiceStatus.BLOCKED.name,
                    securityScore = if (safety.isValid) 9 else 2,
                    updatedAt = System.currentTimeMillis()
                )
            )
            _statusBannerMessage.value = "संस्करण $bump सहेजा गया। ${safety.message}"
            logAudit("TOOLS", "CODE_REVISION", "${tool.name} -> $bump")
        }
    }

    fun rollbackToolCode(tool: ToolEntity) {
        if (tool.previousCodeBackup.isBlank()) {
            _statusBannerMessage.value = "कोई पिछला बैकअप उपलब्ध नहीं है।"
            return
        }
        viewModelScope.launch {
            dao.upsertTool(
                tool.copy(
                    generatedCode = tool.previousCodeBackup,
                    previousCodeBackup = "",
                    updatedAt = System.currentTimeMillis()
                )
            )
            _statusBannerMessage.value = "${tool.name} को पिछले सुरक्षित संस्करण पर वापस लाया गया।"
            logAudit("TOOLS", "ROLLBACK", "Rolled back ${tool.name}", "WARN")
        }
    }

    private fun incrementPatch(version: String): String {
        val core = version.substringBefore("-")
        val parts = core.split(".").mapNotNull { it.toIntOrNull() }
        return if (parts.size == 3) {
            "${parts[0]}.${parts[1]}.${parts[2] + 1}-draft"
        } else "0.1.1-draft"
    }

    // --- Self-Improvement Center ---
    fun addImprovementItem(title: String, category: String, priority: String, impactNote: String) {
        val clean = title.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.insertImprovement(
                ImprovementEntity(
                    title = clean,
                    category = category,
                    priority = priority,
                    status = "BACKLOG",
                    impactNote = impactNote.trim().ifBlank { "उपयोगकर्ता द्वारा जोड़ा गया सुधार प्रस्ताव।" },
                    securityImpact = "मंजूरी और रिग्रेशन जाँच आवश्यक",
                    costImpact = "अज्ञात — मूल्यांकन बाकी"
                )
            )
            logAudit("IMPROVE", "ADD_BACKLOG", "Added [$priority] $clean")
        }
    }

    fun updateImprovementStatus(item: ImprovementEntity, newStatus: String) {
        viewModelScope.launch {
            dao.updateImprovement(item.copy(status = newStatus))
            logAudit("IMPROVE", "STATUS_UPDATE", "${item.title} -> $newStatus")
        }
    }

    // --- Paper Trading ---
    fun submitPaperOrder(
        symbol: String,
        side: String,
        quantity: Double,
        price: Double,
        stopLoss: Double?,
        target: Double?
    ) {
        viewModelScope.launch {
            val currentSettings = dao.getSettings() ?: AppSettingsEntity()
            val killActive = currentSettings.paperTradingKillSwitch || currentSettings.emergencyStop
            val currentPos = positions.value.firstOrNull { it.symbol == symbol }
            val error = TradingEngine.validatePaperOrder(
                side = side,
                quantity = quantity,
                price = price,
                cashAvailable = currentSettings.paperCashInr,
                ownedQuantity = currentPos?.quantity ?: 0.0,
                killSwitchActive = killActive
            )
            if (error != null) {
                _statusBannerMessage.value = error
                logAudit("TRADING", "ORDER_BLOCKED", "$side $quantity $symbol: $error", "BLOCK")
                return@launch
            }

            val value = quantity * price
            val newCash = if (side == "BUY") {
                currentSettings.paperCashInr - value
            } else {
                currentSettings.paperCashInr + value
            }
            dao.saveSettings(currentSettings.copy(paperCashInr = newCash))

            if (side == "BUY") {
                val oldQty = currentPos?.quantity ?: 0.0
                val oldAvg = currentPos?.averagePrice ?: 0.0
                val totalQty = oldQty + quantity
                val newAvg = ((oldQty * oldAvg) + value) / totalQty
                dao.upsertPosition(PositionEntity(symbol = symbol, quantity = totalQty, averagePrice = newAvg))
            } else {
                val remaining = (currentPos?.quantity ?: 0.0) - quantity
                if (remaining <= 0.0001) {
                    dao.deletePosition(symbol)
                } else {
                    dao.upsertPosition(currentPos!!.copy(quantity = remaining, updatedAt = System.currentTimeMillis()))
                }
            }

            dao.insertPaperOrder(
                PaperOrderEntity(
                    symbol = symbol,
                    side = side,
                    quantity = quantity,
                    price = price,
                    stopLoss = stopLoss,
                    target = target,
                    estimatedValue = value,
                    dataSourceLabel = "SIMULATED"
                )
            )
            _statusBannerMessage.value = "पेपर ऑर्डर दर्ज: $side $quantity $symbol @ ₹${String.format("%.2f", price)} (SIMULATED)"
            logAudit("TRADING", "PAPER_ORDER", "$side $quantity $symbol @ $price")
        }
    }

    fun togglePaperKillSwitch(enabled: Boolean) {
        viewModelScope.launch {
            val current = dao.getSettings() ?: AppSettingsEntity()
            dao.saveSettings(current.copy(paperTradingKillSwitch = enabled))
            logAudit("TRADING", "KILL_SWITCH", if (enabled) "Paper trading kill switch ON" else "Paper trading kill switch OFF", if (enabled) "BLOCK" else "INFO")
        }
    }

    fun resetPaperPortfolio() {
        viewModelScope.launch {
            dao.clearPaperOrders()
            dao.clearPositions()
            val current = dao.getSettings() ?: AppSettingsEntity()
            dao.saveSettings(current.copy(paperCashInr = 100000.0))
            _statusBannerMessage.value = "पेपर पोर्टफोलियो ₹1,00,000 पर रीसेट किया गया।"
            logAudit("TRADING", "RESET_PORTFOLIO", "Reset paper portfolio to 100000 INR", "WARN")
        }
    }

    // --- Video Studio Storyboard ---
    fun addStoryboardShot(title: String, prompt: String, narrationHi: String, durationSec: Int, aspectRatio: String, resolution: String) {
        if (title.isBlank() || prompt.isBlank()) return
        viewModelScope.launch {
            val nextScene = (storyboardShots.value.maxOfOrNull { it.sceneNumber } ?: 0) + 1
            dao.insertShot(
                StoryboardShotEntity(
                    sceneNumber = nextScene,
                    title = title.trim(),
                    visualPrompt = prompt.trim(),
                    narrationHi = narrationHi.trim(),
                    durationSeconds = durationSec.coerceIn(2, 60),
                    aspectRatio = aspectRatio,
                    resolution = resolution
                )
            )
            logAudit("VIDEO", "ADD_SHOT", "Added scene #$nextScene: $title")
        }
    }

    fun deleteStoryboardShot(shot: StoryboardShotEntity) {
        viewModelScope.launch {
            dao.deleteShot(shot)
            logAudit("VIDEO", "DELETE_SHOT", "Deleted scene #${shot.sceneNumber}")
        }
    }

    // --- Business Notes ---
    fun addNote(title: String, body: String, category: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            dao.insertNote(NoteEntity(title = title.trim(), body = body.trim(), category = category))
            logAudit("BUSINESS", "ADD_NOTE", "Saved note: $title")
        }
    }

    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch {
            dao.deleteNote(note)
            logAudit("BUSINESS", "DELETE_NOTE", "Deleted note: ${note.title}", "WARN")
        }
    }

    suspend fun buildNotesCsv(): String = withContext(Dispatchers.IO) {
        val allNotes = dao.getAllNotes()
        buildString {
            appendLine("id,title,category,body,updatedAt")
            allNotes.forEach { n ->
                appendLine(
                    listOf(
                        n.id.toString(),
                        FileValidation.escapeCsv(n.title),
                        FileValidation.escapeCsv(n.category),
                        FileValidation.escapeCsv(n.body),
                        n.updatedAt.toString()
                    ).joinToString(",")
                )
            }
        }
    }

    // --- Settings & Privacy ---
    fun updateSettings(transform: (AppSettingsEntity) -> AppSettingsEntity) {
        viewModelScope.launch {
            val current = dao.getSettings() ?: AppSettingsEntity()
            val updated = transform(current)
            dao.saveSettings(updated)
            if (updated.emergencyStop != current.emergencyStop) {
                logAudit(
                    "SECURITY",
                    "EMERGENCY_STOP",
                    if (updated.emergencyStop) "Global Emergency Stop ACTIVATED" else "Global Emergency Stop RELEASED",
                    if (updated.emergencyStop) "BLOCK" else "WARN"
                )
            }
        }
    }

    fun logCustomAudit(module: String, action: String, detail: String, severity: String = "INFO") {
        viewModelScope.launch { logAudit(module, action, detail, severity) }
    }

    suspend fun buildFullExportJson(): String = withContext(Dispatchers.IO) {
        val root = JSONObject()
        root.put("app", "DHANNO AI")
        root.put("storage", "Local Room DB (cloud sync NOT CONNECTED)")
        root.put("exportedAt", System.currentTimeMillis())

        val tasksArr = JSONArray()
        dao.getAllTasks().forEach { t ->
            tasksArr.put(JSONObject().apply {
                put("title", t.title); put("goal", t.goal); put("state", t.state); put("progress", t.progressPercent)
            })
        }
        root.put("tasks", tasksArr)

        val notesArr = JSONArray()
        dao.getAllNotes().forEach { n ->
            notesArr.put(JSONObject().apply {
                put("title", n.title); put("category", n.category); put("body", n.body)
            })
        }
        root.put("notes", notesArr)

        val ordersArr = JSONArray()
        dao.getAllPaperOrders().forEach { o ->
            ordersArr.put(JSONObject().apply {
                put("symbol", o.symbol); put("side", o.side); put("quantity", o.quantity); put("price", o.price); put("source", o.dataSourceLabel)
            })
        }
        root.put("paperOrders", ordersArr)

        val messagesArr = JSONArray()
        dao.getAllMessages().forEach { m ->
            messagesArr.put(JSONObject().apply {
                put("conversationId", m.conversationId); put("isUser", m.isUser); put("content", m.content)
            })
        }
        root.put("chatMessages", messagesArr)

        val shotsArr = JSONArray()
        dao.getAllShots().forEach { s ->
            shotsArr.put(JSONObject().apply {
                put("scene", s.sceneNumber); put("title", s.title); put("prompt", s.visualPrompt); put("durationSec", s.durationSeconds)
            })
        }
        root.put("storyboardShots", shotsArr)

        val memoriesArr = JSONArray()
        dao.getAllMemories().forEach { mem ->
            memoriesArr.put(JSONObject().apply {
                put("category", mem.category); put("content", mem.content); put("approvedByUser", mem.approvedByUser)
            })
        }
        root.put("approvedMemories", memoriesArr)

        val entriesArr = JSONArray()
        dao.getAllBusinessEntries().forEach { e ->
            entriesArr.put(JSONObject().apply {
                put("type", e.type); put("title", e.title); put("amountInr", e.amountInr); put("category", e.category); put("note", e.note)
            })
        }
        root.put("businessEntries", entriesArr)

        val studioArr = JSONArray()
        dao.getAllStudioHistory().forEach { h ->
            studioArr.put(JSONObject().apply {
                put("studioType", h.studioType); put("promptText", h.promptText); put("aspectRatio", h.aspectRatio)
            })
        }
        root.put("studioPromptHistory", studioArr)

        val queueArr = JSONArray()
        dao.getAllQueuedRequests().forEach { q ->
            queueArr.put(JSONObject().apply {
                put("module", q.module); put("payload", q.payload); put("status", q.status)
            })
        }
        root.put("queuedRequests", queueArr)

        val logsArr = JSONArray()
        dao.getAllAuditLogs().forEach { l ->
            logsArr.put(JSONObject().apply {
                put("module", l.module); put("action", l.action); put("detail", l.detail); put("severity", l.severity)
            })
        }
        root.put("auditLogs", logsArr)
        root.toString(2)
    }

    // --- User-Approved Memory ---
    fun addApprovedMemory(content: String, category: String = "Preference") {
        val clean = content.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.insertMemory(MemoryEntity(content = clean, category = category, approvedByUser = true))
            logAudit("MEMORY", "APPROVED_SAVE", "User approved memory (${category}): ${clean.take(40)}")
            _statusBannerMessage.value = "मेमोरी आपकी अनुमति से सुरक्षित सहेजी गई।"
        }
    }

    fun updateMemory(memory: MemoryEntity, newContent: String, newCategory: String) {
        val clean = newContent.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.updateMemory(memory.copy(content = clean, category = newCategory))
            logAudit("MEMORY", "UPDATE_MEMORY", "Updated memory #${memory.id} (${newCategory})")
            _statusBannerMessage.value = "मेमोरी अपडेट हो गई।"
        }
    }

    fun deleteMemory(memory: MemoryEntity) {
        viewModelScope.launch {
            dao.deleteMemory(memory)
            logAudit("MEMORY", "DELETE_MEMORY", "Deleted memory #${memory.id}", "WARN")
        }
    }

    suspend fun buildMemoriesExportJson(): String = withContext(Dispatchers.IO) {
        val root = JSONObject()
        root.put("app", "DHANNO AI")
        root.put("exportType", "approved_memories")
        root.put("exportedAt", System.currentTimeMillis())
        val arr = JSONArray()
        dao.getAllMemories().forEach { mem ->
            arr.put(JSONObject().apply {
                put("id", mem.id)
                put("category", mem.category)
                put("content", mem.content)
                put("approvedByUser", mem.approvedByUser)
                put("createdAt", mem.createdAt)
            })
        }
        root.put("memories", arr)
        root.toString(2)
    }

    // --- Business Income / Expense Ledger ---
    fun addBusinessEntry(type: String, title: String, amountInr: Double, category: String, note: String) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty() || amountInr <= 0.0) return
        viewModelScope.launch {
            dao.insertBusinessEntry(
                BusinessEntryEntity(
                    type = type,
                    title = cleanTitle,
                    amountInr = amountInr,
                    category = category.trim().ifBlank { "General" },
                    note = note.trim()
                )
            )
            logAudit("BUSINESS", "ADD_ENTRY", "$type ₹$amountInr — $cleanTitle")
            _statusBannerMessage.value = if (type == "INCOME") "आय प्रविष्टि सहेजी गई।" else "व्यय प्रविष्टि सहेजी गई।"
        }
    }

    fun deleteBusinessEntry(entry: BusinessEntryEntity) {
        viewModelScope.launch {
            dao.deleteBusinessEntry(entry)
            logAudit("BUSINESS", "DELETE_ENTRY", "Deleted entry #${entry.id}: ${entry.title}", "WARN")
        }
    }

    // --- Photo / Video Prompt History ---
    fun saveStudioPrompt(studioType: String, promptText: String, aspectRatio: String) {
        val clean = promptText.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.insertStudioHistory(
                StudioPromptHistoryEntity(
                    studioType = studioType,
                    promptText = clean,
                    aspectRatio = aspectRatio
                )
            )
            logAudit("STUDIO", "SAVE_PROMPT", "$studioType ($aspectRatio): ${clean.take(40)}")
            _statusBannerMessage.value = "प्रॉम्प्ट हिस्ट्री में सहेजा गया।"
        }
    }

    fun deleteStudioPrompt(item: StudioPromptHistoryEntity) {
        viewModelScope.launch {
            dao.deleteStudioHistory(item)
            logAudit("STUDIO", "DELETE_PROMPT", "Deleted prompt #${item.id}", "WARN")
        }
    }

    // --- Offline Request Queue ---
    fun queueOfflineRequest(module: String, payload: String) {
        val clean = payload.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            dao.insertQueuedRequest(
                QueuedRequestEntity(module = module, payload = clean, status = "QUEUED")
            )
            logAudit("OFFLINE", "QUEUED_REQUEST", "$module: ${clean.take(40)}")
            _statusBannerMessage.value = "अनुरोध ऑफ़लाइन कतार में सहेजा गया। इंटरनेट आने पर Help & Activity से पुनः चलाएँ।"
        }
    }

    fun retryQueuedRequest(req: QueuedRequestEntity) {
        viewModelScope.launch {
            if (req.module == "CHAT") {
                sendChatMessage(req.payload)
                dao.updateQueuedRequest(req.copy(status = "PROCESSED"))
                logAudit("OFFLINE", "RETRY_QUEUED", "Processed queued CHAT #${req.id}")
                _statusBannerMessage.value = "कतारबद्ध अनुरोध चैट में भेजा गया (लोकल ऑफ़लाइन उत्तर)।"
            } else {
                dao.updateQueuedRequest(req.copy(status = "PROCESSED"))
                logAudit("OFFLINE", "RETRY_QUEUED", "Marked #${req.id} processed (${req.module})")
                _statusBannerMessage.value = "कतारबद्ध अनुरोध अद्यतन किया गया।"
            }
        }
    }

    fun deleteQueuedRequest(req: QueuedRequestEntity) {
        viewModelScope.launch {
            dao.deleteQueuedRequest(req)
            logAudit("OFFLINE", "DELETE_QUEUED", "Deleted queued request #${req.id}", "WARN")
        }
    }

    fun wipeAllUserData() {
        viewModelScope.launch {
            dao.clearAllMessages()
            dao.clearAllConversations()
            dao.clearAllTasks()
            dao.clearAllNotes()
            dao.clearAllShots()
            dao.clearPaperOrders()
            dao.clearPositions()
            dao.clearAllMemories()
            dao.clearAllBusinessEntries()
            dao.clearAllStudioHistory()
            dao.clearAllQueuedRequests()
            dao.clearAllAuditLogs()
            val current = dao.getSettings() ?: AppSettingsEntity()
            dao.saveSettings(current.copy(paperCashInr = 100000.0, emergencyStop = false))
            _activeConversationId.value = null
            createConversation("नमस्ते धन्नो")
            logAudit("PRIVACY", "WIPE_DATA", "User wiped all local app data", "WARN")
            _statusBannerMessage.value = "सारा लोकल डेटा हटा दिया गया है।"
        }
    }
}
```


## `app/src/main/java/com/dhanno/assistant/ui/components/DhannoComponents.kt`

```kotlin
package com.dhanno.assistant.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.R
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.theme.StatusBlocked
import com.dhanno.assistant.ui.theme.StatusBlockedBg
import com.dhanno.assistant.ui.theme.StatusDemo
import com.dhanno.assistant.ui.theme.StatusDemoBg
import com.dhanno.assistant.ui.theme.StatusLimited
import com.dhanno.assistant.ui.theme.StatusLimitedBg
import com.dhanno.assistant.ui.theme.StatusOffline
import com.dhanno.assistant.ui.theme.StatusOfflineBg
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.dhanno.assistant.data.model.AvatarVisualState
import com.dhanno.assistant.ui.theme.DhannoBlue
import com.dhanno.assistant.ui.theme.DhannoPurple
import com.dhanno.assistant.ui.theme.StatusWorking
import com.dhanno.assistant.ui.theme.StatusWorkingBg

@Composable
fun StatusBadge(
    status: ServiceStatus,
    modifier: Modifier = Modifier
) {
    val (fg, bg) = when (status) {
        ServiceStatus.WORKING -> StatusWorking to StatusWorkingBg
        ServiceStatus.LIMITED -> StatusLimited to StatusLimitedBg
        ServiceStatus.DEMO_ONLY -> StatusDemo to StatusDemoBg
        ServiceStatus.NOT_CONNECTED -> StatusOffline to StatusOfflineBg
        ServiceStatus.BLOCKED -> StatusBlocked to StatusBlockedBg
    }
    Surface(
        modifier = modifier,
        color = bg,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, fg.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(fg)
            )
            Text(
                text = status.label,
                style = MaterialTheme.typography.labelSmall,
                color = fg,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun TruthBanner(
    text: String,
    status: ServiceStatus = ServiceStatus.LIMITED,
    modifier: Modifier = Modifier
) {
    val (fg, bg, icon) = when (status) {
        ServiceStatus.BLOCKED -> Triple(StatusBlocked, StatusBlockedBg, Icons.Default.Warning)
        ServiceStatus.DEMO_ONLY -> Triple(StatusDemo, StatusDemoBg, Icons.Default.Info)
        ServiceStatus.NOT_CONNECTED -> Triple(StatusOffline, StatusOfflineBg, Icons.Default.Shield)
        ServiceStatus.WORKING -> Triple(StatusWorking, StatusWorkingBg, Icons.Default.Shield)
        ServiceStatus.LIMITED -> Triple(StatusLimited, StatusLimitedBg, Icons.Default.Info)
    }
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = bg,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, fg.copy(alpha = 0.3f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = status.label,
                tint = fg,
                modifier = Modifier.size(18.dp).padding(top = 1.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun DhannoCard(
    modifier: Modifier = Modifier,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    val border = BorderStroke(1.dp, borderColor)
    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = colors,
            border = border
        ) {
            Column(modifier = Modifier.padding(16.dp), content = content)
        }
    } else {
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = colors,
            border = border
        ) {
            Column(modifier = Modifier.padding(16.dp), content = content)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModuleTopBar(
    title: String,
    subtitle: String,
    status: ServiceStatus,
    onBack: () -> Unit,
    actions: @Composable () -> Unit = {}
) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        navigationIcon = {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("module_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
        },
        title = {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    StatusBadge(status = status)
                }
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        },
        actions = { actions() }
    )
}

@Composable
fun SectionHeader(title: String, actionText: String? = null, onAction: (() -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold
        )
        if (actionText != null && onAction != null) {
            TextButton(onClick = onAction) {
                Text(actionText, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
fun EmptyStateView(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
        }
        Spacer(Modifier.height(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun ApprovalDialog(
    title: String,
    details: String,
    confirmLabel: String = stringResource(R.string.action_approve),
    isDestructive: Boolean = false,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        icon = {
            Icon(
                imageVector = if (isDestructive) Icons.Default.Warning else Icons.Default.Shield,
                contentDescription = null,
                tint = if (isDestructive) StatusBlocked else StatusLimited
            )
        },
        title = { Text(title, color = MaterialTheme.colorScheme.onSurface) },
        text = { Text(details, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isDestructive) StatusBlocked else MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.testTag("approval_confirm_button")
            ) {
                Text(confirmLabel)
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("approval_cancel_button")
            ) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}

/**
 * Holographic AI avatar orb with explicit AI-character identity and visual states:
 * IDLE, LISTENING, THINKING, SPEAKING.
 */
@Composable
fun DhannoAvatarOrb(
    state: AvatarVisualState,
    sizeDp: Int = 88,
    showCaption: Boolean = true,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "dhanno_avatar_orb")
    val pulse by infinite.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (state) {
                    AvatarVisualState.SPEAKING -> 420
                    AvatarVisualState.LISTENING -> 620
                    AvatarVisualState.THINKING -> 900
                    AvatarVisualState.IDLE -> 1800
                },
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "orb_pulse"
    )
    val sweepAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orb_sweep"
    )

    val ringColor = when (state) {
        AvatarVisualState.LISTENING -> DhannoBlue
        AvatarVisualState.THINKING -> StatusLimited
        AvatarVisualState.SPEAKING -> StatusWorking
        AvatarVisualState.IDLE -> DhannoPurple
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier.size(sizeDp.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val radius = size.minDimension / 2f
                val glowRadius = radius * (if (state == AvatarVisualState.IDLE) 0.95f else pulse.coerceAtMost(1.0f))
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ringColor.copy(alpha = 0.38f), Color.Transparent),
                        center = center,
                        radius = radius
                    ),
                    radius = glowRadius
                )
                drawCircle(
                    color = ringColor.copy(alpha = 0.5f),
                    radius = radius * 0.86f,
                    style = Stroke(width = 3f)
                )
                if (state == AvatarVisualState.THINKING || state == AvatarVisualState.SPEAKING || state == AvatarVisualState.LISTENING) {
                    drawArc(
                        color = ringColor,
                        startAngle = sweepAngle,
                        sweepAngle = if (state == AvatarVisualState.THINKING) 120f else 220f,
                        useCenter = false,
                        topLeft = Offset(size.width * 0.06f, size.height * 0.06f),
                        size = androidx.compose.ui.geometry.Size(size.width * 0.88f, size.height * 0.88f),
                        style = Stroke(width = 5f)
                    )
                }
            }
            Image(
                painter = painterResource(R.drawable.img_dhanno_avatar),
                contentDescription = "DHANNO AI काल्पनिक डिजिटल अवतार (${state.labelHi})",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size((sizeDp * 0.72f).dp)
                    .clip(CircleShape)
            )
        }
        if (showCaption) {
            Surface(
                color = ringColor.copy(alpha = 0.16f),
                shape = RoundedCornerShape(999.dp),
                border = BorderStroke(1.dp, ringColor.copy(alpha = 0.4f))
            ) {
                Text(
                    text = "AI Character • ${state.labelHi}",
                    style = MaterialTheme.typography.labelSmall,
                    color = ringColor,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                )
            }
        }
    }
}

@Composable
fun ConnectionStatusChip(
    isOnline: Boolean,
    queuedCount: Int = 0,
    modifier: Modifier = Modifier
) {
    val fg = if (isOnline) StatusWorking else StatusLimited
    val bg = if (isOnline) StatusWorkingBg else StatusLimitedBg
    val text = when {
        isOnline && queuedCount > 0 -> "ONLINE • $queuedCount कतार"
        isOnline -> "ONLINE"
        queuedCount > 0 -> "OFFLINE • $queuedCount कतार"
        else -> "OFFLINE"
    }
    Surface(
        modifier = modifier,
        color = bg,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, fg.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(fg)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = fg,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/BusinessScreen.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/ChatScreen.kt`

```kotlin
package com.dhanno.assistant.ui.screens

import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.R
import androidx.compose.material.icons.filled.CloudQueue
import androidx.compose.material.icons.filled.VolumeUp
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.AvatarVisualState
import com.dhanno.assistant.data.model.ChatMessageEntity
import com.dhanno.assistant.data.model.ConversationEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.domain.FileValidation
import com.dhanno.assistant.ui.components.ConnectionStatusChip
import com.dhanno.assistant.ui.components.DhannoAvatarOrb
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.TruthBanner
import com.dhanno.assistant.ui.theme.DhannoPurpleDim
import com.dhanno.assistant.ui.theme.StatusBlocked

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    conversations: List<ConversationEntity>,
    activeConversationId: Long?,
    messages: List<ChatMessageEntity>,
    isBusy: Boolean,
    isOnline: Boolean,
    queuedCount: Int,
    avatarState: AvatarVisualState,
    emergencyStop: Boolean,
    onBack: () -> Unit,
    onSelectConversation: (Long) -> Unit,
    onNewConversation: (String) -> Unit,
    onRenameConversation: (Long, String) -> Unit,
    onDeleteConversation: (Long) -> Unit,
    onSendMessage: (String, String?, String?, Long) -> Unit,
    onQueueOfflineRequest: (String) -> Unit,
    onSpeakText: (String) -> Unit,
    onNotice: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    var inputText by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }
    var showHistorySheet by remember { mutableStateOf(false) }
    var renameTarget by remember { mutableStateOf<ConversationEntity?>(null) }
    var renameText by remember { mutableStateOf("") }

    var pendingFileName by remember { mutableStateOf<String?>(null) }
    var pendingFileMime by remember { mutableStateOf<String?>(null) }
    var pendingFileSize by remember { mutableStateOf(0L) }

    val listState = rememberLazyListState()
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        val mime = context.contentResolver.getType(uri)
        var name = "attachment"
        var size = 0L
        context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val nameIdx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                val sizeIdx = cursor.getColumnIndex(OpenableColumns.SIZE)
                if (nameIdx >= 0) name = cursor.getString(nameIdx) ?: name
                if (sizeIdx >= 0) size = cursor.getLong(sizeIdx)
            }
        }
        val check = FileValidation.validateAttachment(mime, size)
        if (check.isValid) {
            pendingFileName = name
            pendingFileMime = mime
            pendingFileSize = size
            onNotice(check.message)
        } else {
            onNotice(check.message)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.CHAT.title,
            subtitle = "ऑफ़लाइन ड्राफ्ट मोड • हिस्ट्री सेव रहती है",
            status = ServiceStatus.LIMITED,
            onBack = onBack,
            actions = {
                IconButton(
                    onClick = { showHistorySheet = true },
                    modifier = Modifier.testTag("chat_history_button")
                ) {
                    Icon(Icons.Default.History, contentDescription = "चैट इतिहास")
                }
                IconButton(
                    onClick = { onNewConversation("नई बातचीत") },
                    modifier = Modifier.testTag("chat_new_button")
                ) {
                    Icon(Icons.Default.Add, contentDescription = stringResource(R.string.cd_new_chat))
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            TruthBanner(
                text = if (isOnline) stringResource(R.string.truth_notice_ai)
                else "आप अभी OFFLINE हैं। लोकल ड्राफ्ट चालू है; ऑनलाइन Gemini अनुरोध कतार में सहेज सकते हैं।",
                status = if (emergencyStop) ServiceStatus.BLOCKED else ServiceStatus.LIMITED
            )
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DhannoAvatarOrb(state = avatarState, sizeDp = 44, showCaption = false)
                    Text(
                        text = "AI Character • ${avatarState.labelHi}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                ConnectionStatusChip(isOnline = isOnline, queuedCount = queuedCount)
            }
            Spacer(Modifier.height(6.dp))

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(messages, key = { it.id }) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Surface(
                            color = when {
                                msg.isError -> MaterialTheme.colorScheme.errorContainer
                                msg.isUser -> DhannoPurpleDim
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            shape = RoundedCornerShape(
                                topStart = 18.dp,
                                topEnd = 18.dp,
                                bottomStart = if (msg.isUser) 18.dp else 4.dp,
                                bottomEnd = if (msg.isUser) 4.dp else 18.dp
                            ),
                            border = BorderStroke(
                                1.dp,
                                if (msg.isError) StatusBlocked.copy(alpha = 0.5f)
                                else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier.widthIn(max = 310.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                if (!msg.attachmentName.isNullOrBlank()) {
                                    Text(
                                        text = "📎 ${msg.attachmentName} (${msg.attachmentSizeBytes / 1024} KB)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Spacer(Modifier.height(4.dp))
                                }
                                Text(
                                    text = msg.content,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (!msg.statusNote.isNullOrBlank()) {
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = msg.statusNote,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (!msg.isUser && msg.content.isNotBlank()) {
                                    TextButton(onClick = { onSpeakText(msg.content) }) {
                                        Icon(Icons.Default.VolumeUp, contentDescription = "सुनें", modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("सुनें")
                                    }
                                }
                                if (msg.isError) {
                                    TextButton(
                                        onClick = { onSendMessage("पुनः प्रयास", null, null, 0L) }
                                    ) {
                                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text(stringResource(R.string.action_retry))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (pendingFileName != null) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "📎 $pendingFileName (${pendingFileSize / 1024} KB)",
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = {
                            pendingFileName = null; pendingFileMime = null; pendingFileSize = 0L
                        }) {
                            Icon(Icons.Default.Close, contentDescription = "अटैचमेंट हटाएँ", modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp, top = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                IconButton(
                    onClick = { filePickerLauncher.launch(arrayOf("*/*")) },
                    modifier = Modifier.testTag("chat_attach_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.AttachFile,
                        contentDescription = stringResource(R.string.cd_attach),
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
                if (!isOnline && inputText.isNotBlank()) {
                    IconButton(
                        onClick = {
                            onQueueOfflineRequest(inputText)
                            inputText = ""
                        },
                        modifier = Modifier.testTag("chat_queue_offline_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.CloudQueue,
                            contentDescription = "ऑफ़लाइन कतार में रखें",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("chat_message_input"),
                    placeholder = { Text("अपना संदेश लिखो...") },
                    maxLines = 4,
                    shape = RoundedCornerShape(18.dp)
                )
                if (isBusy) {
                    CircularProgressIndicator(modifier = Modifier.size(28.dp), strokeWidth = 2.dp)
                } else {
                    Button(
                        onClick = {
                            onSendMessage(inputText, pendingFileName, pendingFileMime, pendingFileSize)
                            inputText = ""
                            pendingFileName = null
                            pendingFileMime = null
                            pendingFileSize = 0L
                        },
                        enabled = !emergencyStop && (inputText.isNotBlank() || pendingFileName != null),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("chat_send_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = stringResource(R.string.cd_send), modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    }

    if (showHistorySheet) {
        ModalBottomSheet(
            onDismissRequest = { showHistorySheet = false },
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("बातचीत इतिहास", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("चैट खोजें...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )
                Spacer(Modifier.height(10.dp))
                val filtered = conversations.filter {
                    searchQuery.isBlank() || it.title.contains(searchQuery, ignoreCase = true)
                }
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.height(280.dp)
                ) {
                    items(filtered, key = { it.id }) { conv ->
                        Surface(
                            onClick = {
                                onSelectConversation(conv.id)
                                showHistorySheet = false
                            },
                            color = if (conv.id == activeConversationId) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = conv.title,
                                    style = MaterialTheme.typography.bodyLarge,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(onClick = {
                                    renameTarget = conv
                                    renameText = conv.title
                                }) {
                                    Icon(Icons.Default.Edit, contentDescription = "नाम बदलें", modifier = Modifier.size(18.dp))
                                }
                                IconButton(onClick = { onDeleteConversation(conv.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "हटाएँ", tint = StatusBlocked, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }

    renameTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { renameTarget = null },
            title = { Text("चैट का नाम बदलें") },
            text = {
                OutlinedTextField(
                    value = renameText,
                    onValueChange = { renameText = it },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    onRenameConversation(target.id, renameText)
                    renameTarget = null
                }) { Text(stringResource(R.string.action_save)) }
            },
            dismissButton = {
                TextButton(onClick = { renameTarget = null }) { Text(stringResource(R.string.action_cancel)) }
            }
        )
    }
}
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/HelpActivityScreen.kt`

```kotlin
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.AuditLogEntity
import com.dhanno.assistant.data.model.QueuedRequestEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.components.ConnectionStatusChip
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.theme.MonoFontFamily
import com.dhanno.assistant.ui.theme.StatusBlocked

@Composable
fun HelpActivityScreen(
    isOnline: Boolean,
    auditLogs: List<AuditLogEntity>,
    queuedRequests: List<QueuedRequestEntity>,
    onBack: () -> Unit,
    onRetryQueuedRequest: (QueuedRequestEntity) -> Unit,
    onDeleteQueuedRequest: (QueuedRequestEntity) -> Unit
) {
    BackHandler(onBack = onBack)

    var searchQuery by remember { mutableStateOf("") }
    val filteredLogs = remember(auditLogs, searchQuery) {
        auditLogs.filter {
            searchQuery.isBlank() ||
                it.module.contains(searchQuery, ignoreCase = true) ||
                it.action.contains(searchQuery, ignoreCase = true) ||
                it.detail.contains(searchQuery, ignoreCase = true)
        }
    }

    val setupChecklist = remember {
        listOf(
            "Gemini API (Firebase AI Logic)" to "AI Studio में Firebase सेटअप स्वीकृत करें; कोई API की APK में नहीं रखी जाती।",
            "Cloud Sync & Login (Firestore)" to "Google Sign-In (Credential Manager) + zero-trust Firestore rules सक्रिय करें।",
            "Image / Video Generation API" to "क्लाउड रेंडरर या Firebase AI Logic (+ Blaze) आवश्यक है; अभी नकली आउटपुट नहीं बनता।",
            "Live Broker / Market API" to "केवल सर्वर-साइड OAuth व हर ऑर्डर की अलग पुष्टि के साथ ही जुड़ना चाहिए।",
            "Android Permissions" to "RECORD_AUDIO केवल बोलने पर, POST_NOTIFICATIONS वैकल्पिक, Photo Picker बिना स्टोरेज परमिशन के।"
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.HELP.title,
            subtitle = "सेटअप गाइड, ऑफ़लाइन कतार और गतिविधि इतिहास",
            status = ServiceStatus.WORKING,
            onBack = onBack,
            actions = {
                ConnectionStatusChip(isOnline = isOnline, queuedCount = queuedRequests.count { it.status == "QUEUED" })
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                DhannoCard {
                    Text("आवश्यक सेटअप और API गाइड", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "DHANNO AI कभी किसी अधूरी या बिना API की सेवा को 'WORKING' नहीं बताती। नीचे हर बाहरी सेवा की असली ज़रूरत दी गई है:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(10.dp))
                    setupChecklist.forEach { (title, desc) ->
                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                                StatusBadge(
                                    if (title.startsWith("Android")) ServiceStatus.WORKING else ServiceStatus.NOT_CONNECTED
                                )
                            }
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Text("ऑफ़लाइन कतार (Queued Requests: ${queuedRequests.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "जब इंटरनेट बंद होता है, ऑनलाइन अनुरोध यहाँ सुरक्षित रहते हैं और नेटवर्क आने पर आप उन्हें दोबारा चला सकते हैं।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (queuedRequests.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        queuedRequests.forEach { req ->
                            Column(modifier = Modifier.padding(vertical = 6.dp)) {
                                Text("[${req.status}] ${req.module}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                Text(req.payload, style = MaterialTheme.typography.bodySmall)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(
                                        onClick = { onRetryQueuedRequest(req) },
                                        modifier = Modifier.height(48.dp)
                                    ) { Text("चलाएँ") }
                                    Button(
                                        onClick = { onDeleteQueuedRequest(req) },
                                        modifier = Modifier.height(48.dp)
                                    ) { Text("हटाएँ") }
                                }
                            }
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Text("APK बिल्ड और Gemini स्थिति", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Package: com.dhanno.assistant • minSdk: 26\n${com.dhanno.assistant.data.ai.GeminiConfig.statusMessageHi}\n\n./gradlew :app:testDebugUnitTest\n./gradlew :app:assembleDebug\ncp app/build/outputs/apk/debug/app-debug.apk DHANNO_AI.apk",
                        fontFamily = MonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            item {
                Text("गतिविधि इतिहास / Audit Log (${filteredLogs.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("मॉड्यूल या क्रिया खोजें...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("help_log_search_input"),
                    shape = RoundedCornerShape(14.dp)
                )
            }

            items(filteredLogs.take(60), key = { it.id }) { log ->
                DhannoCard {
                    Text(
                        text = "[${log.severity}] ${log.module} • ${log.action}",
                        fontFamily = MonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (log.severity == "BLOCK") StatusBlocked else MaterialTheme.colorScheme.secondary
                    )
                    Text(log.detail, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/HomeScreen.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/MemoryCenterScreen.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/PhoneCompanionScreen.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/PhotoStudioScreen.kt`

```kotlin
package com.dhanno.assistant.ui.screens

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas as AndroidCanvas
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Matrix
import android.graphics.Paint
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.R
import android.content.Intent
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.data.model.StudioPromptHistoryEntity
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.components.TruthBanner
import com.dhanno.assistant.ui.theme.StatusBlocked

@Composable
fun PhotoStudioScreen(
    promptHistory: List<StudioPromptHistoryEntity>,
    onBack: () -> Unit,
    onSavePrompt: (String, String) -> Unit,
    onDeletePrompt: (StudioPromptHistoryEntity) -> Unit,
    onNotice: (String) -> Unit
) {
    BackHandler(onBack = onBack)
    var promptDraft by remember { mutableStateOf("") }
    var promptRatio by remember { mutableStateOf("1:1") }

    val context = LocalContext.current
    var originalBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var brightness by remember { mutableFloatStateOf(0f) }
    var saturation by remember { mutableFloatStateOf(1f) }
    var rotationDegrees by remember { mutableFloatStateOf(0f) }
    var preset by remember { mutableStateOf("NORMAL") }

    val editedBitmap = remember(originalBitmap, brightness, saturation, rotationDegrees, preset) {
        originalBitmap?.let { src ->
            applyLocalEdit(src, brightness, saturation, rotationDegrees, preset)
        }
    }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        runCatching {
            context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream)
            }
        }.onSuccess { bmp ->
            if (bmp != null) {
                originalBitmap = bmp
                brightness = 0f
                saturation = 1f
                rotationDegrees = 0f
                preset = "NORMAL"
                onNotice("फोटो लोड हो गई — लोकल एडिट तैयार हैं।")
            } else {
                onNotice("इस इमेज को पढ़ा नहीं जा सका।")
            }
        }.onFailure {
            onNotice("फोटो खोलने में त्रुटि: ${it.localizedMessage}")
        }
    }

    val saveLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("image/jpeg")
    ) { uri ->
        val bmp = editedBitmap ?: return@rememberLauncherForActivityResult
        if (uri == null) return@rememberLauncherForActivityResult
        runCatching {
            context.contentResolver.openOutputStream(uri)?.use { out ->
                bmp.compress(Bitmap.CompressFormat.JPEG, 92, out)
            }
        }.onSuccess {
            onNotice("संपादित फोटो सफलतापूर्वक सहेजी गई।")
        }.onFailure {
            onNotice("फोटो सेव करने में त्रुटि: ${it.localizedMessage}")
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.PHOTO.title,
            subtitle = "असली लोकल एडिटिंग • Zero-permission Photo Picker",
            status = ServiceStatus.LIMITED,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Image(
                    painter = painterResource(R.drawable.img_studio_banner),
                    contentDescription = stringResource(R.string.cd_studio_banner),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .clip(RoundedCornerShape(18.dp))
                )
            }

            item {
                TruthBanner(
                    text = "लोकल फोटो पिकर, ब्राइटनेस, सैचुरेशन, B&W/Sepia और रोटेशन WORKING हैं। AI इमेज जेनरेशन अभी NOT CONNECTED है (Firebase AI Logic आवश्यक)।",
                    status = ServiceStatus.LIMITED
                )
            }

            item {
                DhannoCard {
                    Button(
                        onClick = {
                            photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("photo_pick_button")
                    ) { Text("Photo Picker से फोटो चुनें") }

                    if (editedBitmap != null) {
                        Spacer(Modifier.height(12.dp))
                        Image(
                            bitmap = editedBitmap.asImageBitmap(),
                            contentDescription = "संपादित फोटो प्रीव्यू",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(260.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Spacer(Modifier.height(12.dp))
                        Text("चमक (Brightness): ${brightness.toInt()}", style = MaterialTheme.typography.bodySmall)
                        Slider(value = brightness, onValueChange = { brightness = it }, valueRange = -80f..80f)
                        Text("रंग (Saturation): ${String.format("%.2f", saturation)}", style = MaterialTheme.typography.bodySmall)
                        Slider(value = saturation, onValueChange = { saturation = it }, valueRange = 0f..2f)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("NORMAL", "BW", "SEPIA").forEach { p ->
                                FilterChip(selected = preset == p, onClick = { preset = p }, label = { Text(p) })
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { rotationDegrees = (rotationDegrees + 90f) % 360f },
                                modifier = Modifier.weight(1f).height(48.dp)
                            ) { Text("90° घुमाएँ") }
                            Button(
                                onClick = { saveLauncher.launch("dhanno_edited_${System.currentTimeMillis()}.jpg") },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("photo_save_button")
                            ) { Text("JPEG सहेजें") }
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("AI Image Prompt Builder", style = MaterialTheme.typography.titleMedium)
                        StatusBadge(ServiceStatus.NOT_CONNECTED)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "असली AI इमेज बनाने के लिए Firebase AI Logic (+ Blaze प्लान) कनेक्ट होना जरूरी है। अभी आप प्रॉम्प्ट तैयार, सेव और शेयर कर सकते हैं — नकली आउटपुट नहीं दिखाया जाएगा।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = promptDraft,
                        onValueChange = { promptDraft = it },
                        label = { Text("इमेज प्रॉम्प्ट लिखें") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth().testTag("photo_prompt_input"),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("1:1", "16:9", "9:16").forEach { r ->
                            FilterChip(selected = promptRatio == r, onClick = { promptRatio = r }, label = { Text(r) })
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                onSavePrompt(promptDraft, promptRatio)
                                promptDraft = ""
                            },
                            enabled = promptDraft.isNotBlank(),
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("प्रॉम्प्ट सहेजें") }
                        OutlinedButton(
                            onClick = {
                                val send = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, "[$promptRatio] $promptDraft")
                                }
                                runCatching { context.startActivity(Intent.createChooser(send, "प्रॉम्प्ट शेयर करें")) }
                            },
                            enabled = promptDraft.isNotBlank(),
                            modifier = Modifier.height(48.dp)
                        ) { Text("Share") }
                    }
                }
            }

            if (promptHistory.isNotEmpty()) {
                items(promptHistory, key = { it.id }) { h ->
                    DhannoCard {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${h.aspectRatio} • ${h.statusNote}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                            IconButton(onClick = { onDeletePrompt(h) }) {
                                Icon(Icons.Default.Delete, contentDescription = "हटाएँ", tint = StatusBlocked)
                            }
                        }
                        Text(h.promptText, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

private fun applyLocalEdit(
    source: Bitmap,
    brightness: Float,
    saturation: Float,
    rotationDegrees: Float,
    preset: String
): Bitmap {
    val safeSource = if (rotationDegrees != 0f) {
        val matrix = Matrix().apply { postRotate(rotationDegrees) }
        Bitmap.createBitmap(source, 0, 0, source.width, source.height, matrix, true)
    } else source

    val out = Bitmap.createBitmap(safeSource.width, safeSource.height, Bitmap.Config.ARGB_8888)
    val canvas = AndroidCanvas(out)
    val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    val cm = ColorMatrix()
    when (preset) {
        "BW" -> cm.setSaturation(0f)
        "SEPIA" -> {
            cm.set(
                floatArrayOf(
                    0.393f, 0.769f, 0.189f, 0f, 0f,
                    0.349f, 0.686f, 0.168f, 0f, 0f,
                    0.272f, 0.534f, 0.131f, 0f, 0f,
                    0f, 0f, 0f, 1f, 0f
                )
            )
        }
        else -> cm.setSaturation(saturation)
    }
    val brightMatrix = ColorMatrix(
        floatArrayOf(
            1f, 0f, 0f, 0f, brightness,
            0f, 1f, 0f, 0f, brightness,
            0f, 0f, 1f, 0f, brightness,
            0f, 0f, 0f, 1f, 0f
        )
    )
    cm.postConcat(brightMatrix)
    paint.colorFilter = ColorMatrixColorFilter(cm)
    canvas.drawBitmap(safeSource, 0f, 0f, paint)
    return out
}
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/SelfImprovementScreen.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/SettingsPrivacyScreen.kt`

```kotlin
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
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
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.AppSettingsEntity
import com.dhanno.assistant.data.model.AuditLogEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.components.ApprovalDialog
import com.dhanno.assistant.ui.components.ConnectionStatusChip
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.theme.MonoFontFamily
import com.dhanno.assistant.ui.theme.StatusBlocked
import kotlinx.coroutines.launch

@Composable
fun SettingsPrivacyScreen(
    settings: AppSettingsEntity,
    isOnline: Boolean,
    auditLogs: List<AuditLogEntity>,
    onBack: () -> Unit,
    onUpdateSettings: ((AppSettingsEntity) -> AppSettingsEntity) -> Unit,
    onBuildExportJson: suspend () -> String,
    onWipeAllData: () -> Unit,
    onNotice: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var confirmWipe by remember { mutableStateOf(false) }

    val jsonExporter = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            runCatching {
                val json = onBuildExportJson()
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(json.toByteArray(Charsets.UTF_8))
                }
            }.onSuccess {
                onNotice("सारा डेटा JSON फाइल में एक्सपोर्ट हो गया।")
            }.onFailure {
                onNotice("एक्सपोर्ट विफल: ${it.localizedMessage}")
            }
        }
    }

    val healthMatrix = remember {
        listOf(
            "Local Room Database" to ServiceStatus.WORKING,
            "Task Planner & Policy Gate" to ServiceStatus.WORKING,
            "Voice (Speech + Hindi TTS)" to ServiceStatus.WORKING,
            "Photo Studio (Local Edit)" to ServiceStatus.LIMITED,
            "Video Studio (Storyboard)" to ServiceStatus.LIMITED,
            "Paper Trading (Simulated)" to ServiceStatus.DEMO_ONLY,
            "Firebase AI Logic (Gemini)" to ServiceStatus.NOT_CONNECTED,
            "Firestore Cloud Sync / Auth" to ServiceStatus.NOT_CONNECTED,
            "Real Broker API" to ServiceStatus.NOT_CONNECTED,
            "Cloud Video Renderer (MP4)" to ServiceStatus.NOT_CONNECTED
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.SETTINGS.title,
            subtitle = "गोपनीयता, भाषा, डेटा एक्सपोर्ट और ऑडिट लॉग",
            status = ServiceStatus.WORKING,
            onBack = onBack,
            actions = { ConnectionStatusChip(isOnline = isOnline) }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                DhannoCard(borderColor = if (settings.emergencyStop) StatusBlocked else MaterialTheme.colorScheme.outlineVariant) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("आपातकालीन रोक (Emergency Stop)", style = MaterialTheme.typography.titleMedium, color = if (settings.emergencyStop) StatusBlocked else MaterialTheme.colorScheme.onSurface)
                            Text("चालू होने पर चैट, टास्क मंजूरी और पेपर ऑर्डर रुक जाएँगे।", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = settings.emergencyStop,
                            onCheckedChange = { checked -> onUpdateSettings { it.copy(emergencyStop = checked) } },
                            modifier = Modifier.testTag("settings_emergency_switch")
                        )
                    }
                }
            }

            item {
                DhannoCard {
                    Text("भाषा और दिखने का तरीका", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("HI" to "हिंदी", "HINGLISH" to "Hinglish", "EN" to "English").forEach { (code, label) ->
                            FilterChip(
                                selected = settings.language == code,
                                onClick = { onUpdateSettings { it.copy(language = code) } },
                                label = { Text(label) }
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("डार्क थीम (Dark Mode)")
                        Switch(
                            checked = settings.darkTheme,
                            onCheckedChange = { dark -> onUpdateSettings { it.copy(darkTheme = dark) } }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("AI उत्तर अपने आप बोलें (Auto TTS)")
                        Switch(
                            checked = settings.autoSpeakReplies,
                            onCheckedChange = { auto -> onUpdateSettings { it.copy(autoSpeakReplies = auto) } },
                            modifier = Modifier.testTag("settings_autospeak_switch")
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("वॉइस गति (TTS Rate): ${String.format("%.2f", settings.ttsRate)}", style = MaterialTheme.typography.bodySmall)
                    Slider(
                        value = settings.ttsRate,
                        onValueChange = { r -> onUpdateSettings { it.copy(ttsRate = r) } },
                        valueRange = 0.6f..1.5f
                    )
                    Text("वॉइस पिच (TTS Pitch): ${String.format("%.2f", settings.ttsPitch)}", style = MaterialTheme.typography.bodySmall)
                    Slider(
                        value = settings.ttsPitch,
                        onValueChange = { p -> onUpdateSettings { it.copy(ttsPitch = p) } },
                        valueRange = 0.7f..1.4f
                    )
                }
            }

            item {
                DhannoCard {
                    Text("सर्विस हेल्थ और ईमानदार स्थिति", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    healthMatrix.forEach { (name, status) ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(name, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                            StatusBadge(status)
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Text("डेटा नियंत्रण (गोपनीयता)", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { jsonExporter.launch("dhanno_ai_backup.json") },
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("settings_export_json_button")
                    ) { Text("सारा लोकल डेटा JSON में एक्सपोर्ट करें") }
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = { confirmWipe = true },
                        colors = ButtonDefaults.buttonColors(containerColor = StatusBlocked),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("settings_wipe_button")
                    ) { Text("सारा लोकल डेटा हटाएँ") }
                }
            }

            item {
                Text("ऑडिट लॉग (नवीनतम ${auditLogs.size})", style = MaterialTheme.typography.titleMedium)
            }
            items(auditLogs.take(30), key = { it.id }) { log ->
                DhannoCard {
                    Text("[${log.severity}] ${log.module} • ${log.action}", fontFamily = MonoFontFamily, style = MaterialTheme.typography.labelSmall, color = if (log.severity == "BLOCK") StatusBlocked else MaterialTheme.colorScheme.secondary)
                    Text(log.detail, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }

    if (confirmWipe) {
        ApprovalDialog(
            title = "सारा लोकल डेटा हटाएँ?",
            details = "यह चैट इतिहास, टास्क, बिजनेस नोट्स, स्टोरीबोर्ड, पेपर ऑर्डर और ऑडिट लॉग इस डिवाइस से हमेशा के लिए हटा देगा। यह पूर्ववत नहीं किया जा सकता।",
            confirmLabel = "हाँ, सब हटाएँ",
            isDestructive = true,
            onConfirm = {
                onWipeAllData()
                confirmWipe = false
            },
            onDismiss = { confirmWipe = false }
        )
    }
}
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/TaskCenterScreen.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/ToolWorkshopScreen.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/TradingWorkspaceScreen.kt`

```kotlin
package com.dhanno.assistant.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.PaperOrderEntity
import com.dhanno.assistant.data.model.PositionEntity
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.domain.TradingEngine
import com.dhanno.assistant.ui.components.ApprovalDialog
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.components.TruthBanner
import com.dhanno.assistant.ui.theme.DhannoBlue
import com.dhanno.assistant.ui.theme.DhannoPurple
import com.dhanno.assistant.ui.theme.StatusBlocked
import com.dhanno.assistant.ui.theme.StatusWorking

@Composable
fun TradingWorkspaceScreen(
    cashInr: Double,
    killSwitchActive: Boolean,
    orders: List<PaperOrderEntity>,
    positions: List<PositionEntity>,
    onBack: () -> Unit,
    onSubmitPaperOrder: (String, String, Double, Double, Double?, Double?) -> Unit,
    onToggleKillSwitch: (Boolean) -> Unit,
    onResetPortfolio: () -> Unit
) {
    BackHandler(onBack = onBack)

    var tabIndex by remember { mutableIntStateOf(0) }
    var selectedSymbol by remember { mutableStateOf(TradingEngine.simulatedInstruments.first().symbol) }
    val instrument = TradingEngine.simulatedInstruments.first { it.symbol == selectedSymbol }
    val prices = instrument.bars.map { it.closePrice }
    val sma5 = TradingEngine.calculateSma(prices, 5)
    val rsi14 = TradingEngine.calculateRsi(prices, 14)

    var qtyText by remember { mutableStateOf("5") }
    var stopLossText by remember { mutableStateOf(String.format("%.2f", instrument.lastPrice * 0.96)) }
    var targetText by remember { mutableStateOf(String.format("%.2f", instrument.lastPrice * 1.08)) }
    var riskPctText by remember { mutableStateOf("1.5") }
    var pendingConfirmSide by remember { mutableStateOf<String?>(null) }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.TRADING.title,
            subtitle = "केवल पेपर ट्रेडिंग • असली ब्रोकर बंद",
            status = ServiceStatus.DEMO_ONLY,
            onBack = onBack
        )

        TabRow(selectedTabIndex = tabIndex, containerColor = MaterialTheme.colorScheme.background) {
            listOf("पेपर ट्रेड", "बैकटेस्ट", "पोर्टफोलियो", "ब्रोकर").forEachIndexed { idx, label ->
                Tab(selected = tabIndex == idx, onClick = { tabIndex = idx }, text = { Text(label) })
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                TruthBanner(
                    text = "DATA SOURCE: DEMO ONLY / SIMULATED। ये असली लाइव मार्केट भाव नहीं हैं और न ही किसी मुनाफे की गारंटी है।",
                    status = ServiceStatus.DEMO_ONLY
                )
            }

            item {
                DhannoCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Kill Switch (पेपर ऑर्डर लॉक)", style = MaterialTheme.typography.titleSmall)
                            Text("बंद करने पर कोई नया ऑर्डर नहीं लगेगा", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = killSwitchActive,
                            onCheckedChange = onToggleKillSwitch,
                            modifier = Modifier.testTag("trading_kill_switch")
                        )
                    }
                }
            }

            if (tabIndex == 0) {
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TradingEngine.simulatedInstruments.forEach { inst ->
                            FilterChip(
                                selected = selectedSymbol == inst.symbol,
                                onClick = {
                                    selectedSymbol = inst.symbol
                                    stopLossText = String.format("%.2f", inst.lastPrice * 0.96)
                                    targetText = String.format("%.2f", inst.lastPrice * 1.08)
                                },
                                label = { Text(inst.symbol) }
                            )
                        }
                    }
                }

                item {
                    DhannoCard {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text(instrument.symbol, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(instrument.name, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("₹${String.format("%.2f", instrument.lastPrice)}", style = MaterialTheme.typography.titleLarge)
                                Text(
                                    text = "${if (instrument.changePercent >= 0) "+" else ""}${String.format("%.2f", instrument.changePercent)}% (SIM)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (instrument.changePercent >= 0) StatusWorking else StatusBlocked
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        // Simple responsive sparkline using Canvas DrawScope sizes
                        Canvas(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(110.dp)
                        ) {
                            val minP = prices.minOrNull() ?: 0.0
                            val maxP = prices.maxOrNull() ?: 1.0
                            val span = (maxP - minP).coerceAtLeast(1.0)
                            val path = Path()
                            prices.forEachIndexed { idx, p ->
                                val x = (idx.toFloat() / (prices.lastIndex.coerceAtLeast(1))) * size.width
                                val y = size.height - (((p - minP) / span).toFloat() * (size.height - 16f) + 8f)
                                if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
                            }
                            drawPath(path = path, color = DhannoPurple, style = Stroke(width = 4f))
                            drawLine(
                                color = DhannoBlue.copy(alpha = 0.25f),
                                start = Offset(0f, size.height / 2f),
                                end = Offset(size.width, size.height / 2f),
                                strokeWidth = 1.5f
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "SMA(5): ${sma5?.let { "₹${String.format("%.2f", it)}" } ?: "N/A"} • RSI(14): ${rsi14?.let { String.format("%.1f", it) } ?: "N/A"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = DhannoBlue
                        )
                    }
                }

                item {
                    val riskVal = TradingEngine.calculateRiskSizing(
                        capitalInr = cashInr,
                        riskPercent = riskPctText.toDoubleOrNull() ?: 1.0,
                        entryPrice = instrument.lastPrice,
                        stopLossPrice = stopLossText.toDoubleOrNull() ?: 0.0,
                        targetPrice = targetText.toDoubleOrNull()
                    )
                    DhannoCard {
                        Text("पेपर ऑर्डर और रिस्क साइजिंग", style = MaterialTheme.typography.titleMedium)
                        Text("उपलब्ध पेपर कैश: ₹${String.format("%.2f", cashInr)}", style = MaterialTheme.typography.bodySmall, color = StatusWorking)
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = qtyText,
                                onValueChange = { qtyText = it },
                                label = { Text("मात्रा") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.weight(1f).testTag("trading_qty_input"),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = riskPctText,
                                onValueChange = { riskPctText = it },
                                label = { Text("रिस्क %") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = stopLossText,
                                onValueChange = { stopLossText = it },
                                label = { Text("Stop Loss") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = targetText,
                                onValueChange = { targetText = it },
                                label = { Text("Target") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "सुझावित मात्रा: ${riskVal.suggestedQuantity} • अधिकतम रिस्क: ₹${String.format("%.0f", riskVal.maxRiskAmountInr)}" +
                                (riskVal.rewardRiskRatio?.let { " • R:R ${String.format("%.2f", it)}:1" } ?: ""),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        riskVal.warning?.let {
                            Spacer(Modifier.height(4.dp))
                            Text(it, style = MaterialTheme.typography.bodySmall, color = StatusBlocked)
                        }
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { pendingConfirmSide = "BUY" },
                                enabled = !killSwitchActive,
                                modifier = Modifier.weight(1f).height(48.dp).testTag("trading_buy_button")
                            ) { Text("BUY (Paper)") }
                            Button(
                                onClick = { pendingConfirmSide = "SELL" },
                                enabled = !killSwitchActive,
                                colors = ButtonDefaults.buttonColors(containerColor = StatusBlocked),
                                modifier = Modifier.weight(1f).height(48.dp).testTag("trading_sell_button")
                            ) { Text("SELL (Paper)") }
                        }
                    }
                }
            } else if (tabIndex == 1) {
                items(TradingEngine.simulatedInstruments) { inst ->
                    val bt = remember(inst.symbol) { TradingEngine.runSmaCrossoverBacktest(inst, 3, 7) }
                    DhannoCard {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${bt.symbol} (SMA ${bt.shortWindow}/${bt.longWindow})", style = MaterialTheme.typography.titleMedium)
                            StatusBadge(ServiceStatus.DEMO_ONLY)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text("सिमुलेटेड ट्रेड: ${bt.totalTrades}", style = MaterialTheme.typography.bodyMedium)
                        Text(
                            "सिमुलेटेड रिटर्न: ${String.format("%.2f", bt.returnPercent)}% • Max Drawdown: ${String.format("%.2f", bt.maxDrawdownPercent)}%",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (bt.returnPercent >= 0) StatusWorking else StatusBlocked
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(bt.dataSourceLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            } else if (tabIndex == 2) {
                item {
                    DhannoCard {
                        Text("पेपर पोर्टफोलियो बैलेंस: ₹${String.format("%.2f", cashInr)}", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(onClick = onResetPortfolio, modifier = Modifier.height(48.dp)) {
                            Text("पोर्टफोलियो ₹1,00,000 पर रीसेट करें")
                        }
                    }
                }
                if (positions.isNotEmpty()) {
                    items(positions, key = { it.symbol }) { pos ->
                        DhannoCard {
                            Text("${pos.symbol} • मात्रा: ${pos.quantity}", style = MaterialTheme.typography.titleSmall)
                            Text("औसत मूल्य: ₹${String.format("%.2f", pos.averagePrice)} (SIMULATED)", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                items(orders, key = { it.id }) { o ->
                    DhannoCard {
                        Text("${o.side} ${o.quantity} ${o.symbol} @ ₹${String.format("%.2f", o.price)}", style = MaterialTheme.typography.bodyMedium)
                        Text("अनुमानित मूल्य: ₹${String.format("%.2f", o.estimatedValue)} • ${o.dataSourceLabel}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            } else {
                item {
                    DhannoCard {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("रियल ब्रोकर एडॉप्टर", style = MaterialTheme.typography.titleMedium)
                            StatusBadge(ServiceStatus.NOT_CONNECTED)
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "असली ब्रोकर कनेक्शन जानबूझकर बंद रखा गया है। इसके लिए:\n" +
                                "• समर्थित आधिकारिक ब्रोकर API की (केवल सर्वर-साइड पर)\n" +
                                "• प्रत्येक ऑर्डर के लिए अलग पुष्टि (symbol, side, qty, value, risk)\n" +
                                "• ब्रोकर रिस्पॉन्स सत्यापन और ऑडिट लॉग आवश्यक है।",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }

    pendingConfirmSide?.let { side ->
        val qty = qtyText.toDoubleOrNull() ?: 0.0
        val value = qty * instrument.lastPrice
        ApprovalDialog(
            title = "पेपर ऑर्डर पुष्टि ($side)",
            details = "प्रतीक: ${instrument.symbol}\nपक्ष: $side\nमात्रा: $qty\nप्रकार: MARKET (SIMULATED)\nअनुमानित मूल्य: ₹${String.format("%.2f", value)}\nStop Loss: $stopLossText • Target: $targetText\n\nचेतावनी: यह केवल पेपर ट्रेड है; कोई असली पैसा नहीं लगेगा।",
            confirmLabel = "$side पुष्टि करें",
            isDestructive = side == "SELL",
            onConfirm = {
                onSubmitPaperOrder(
                    instrument.symbol,
                    side,
                    qty,
                    instrument.lastPrice,
                    stopLossText.toDoubleOrNull(),
                    targetText.toDoubleOrNull()
                )
                pendingConfirmSide = null
            },
            onDismiss = { pendingConfirmSide = null }
        )
    }
}
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/VideoStudioScreen.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/ui/screens/VoiceAssistantScreen.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/ui/theme/Color.kt`

```kotlin
package com.dhanno.assistant.ui.theme

import androidx.compose.ui.graphics.Color

// Core brand palette inspired by user's DHANNO AI prototype
val DhannoBg = Color(0xFF10111B)
val DhannoSurfaceLow = Color(0xFF151725)
val DhannoSurface = Color(0xFF1C1E2D)
val DhannoSurfaceHigh = Color(0xFF25283D)
val DhannoSurfaceBright = Color(0xFF2E324B)
val DhannoOutline = Color(0xFF343857)
val DhannoOutlineSubtle = Color(0xFF252840)

// Primary & Secondary Accents (Purple / Blue)
val DhannoPurple = Color(0xFF9B7BFF)
val DhannoPurpleDim = Color(0xFF443477)
val DhannoPurpleContainer = Color(0xFF2B224B)
val DhannoBlue = Color(0xFF5AC8FA)
val DhannoBlueContainer = Color(0xFF172F47)

// Typography
val DhannoTextPrimary = Color(0xFFF5F3FF)
val DhannoTextSecondary = Color(0xFFB8B6CC)
val DhannoTextMuted = Color(0xFF817E99)

// Truth-rule semantic status colors
val StatusWorking = Color(0xFF66DDAA)
val StatusWorkingBg = Color(0xFF15342B)
val StatusLimited = Color(0xFFFFBE5C)
val StatusLimitedBg = Color(0xFF3A2D16)
val StatusDemo = Color(0xFF6CB4FF)
val StatusDemoBg = Color(0xFF172A42)
val StatusOffline = Color(0xFFA0A3B8)
val StatusOfflineBg = Color(0xFF262938)
val StatusBlocked = Color(0xFFFF6B7B)
val StatusBlockedBg = Color(0xFF3D1A22)
```


## `app/src/main/java/com/dhanno/assistant/ui/theme/Theme.kt`

```kotlin
package com.dhanno.assistant.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DhannoDarkColorScheme = darkColorScheme(
    primary = DhannoPurple,
    onPrimary = Color(0xFF140D2E),
    primaryContainer = DhannoPurpleContainer,
    onPrimaryContainer = DhannoTextPrimary,
    secondary = DhannoBlue,
    onSecondary = Color(0xFF042235),
    secondaryContainer = DhannoBlueContainer,
    onSecondaryContainer = DhannoTextPrimary,
    tertiary = StatusWorking,
    onTertiary = Color(0xFF06291D),
    tertiaryContainer = StatusWorkingBg,
    onTertiaryContainer = StatusWorking,
    background = DhannoBg,
    onBackground = DhannoTextPrimary,
    surface = DhannoSurfaceLow,
    onSurface = DhannoTextPrimary,
    surfaceVariant = DhannoSurface,
    onSurfaceVariant = DhannoTextSecondary,
    surfaceContainerLowest = DhannoBg,
    surfaceContainerLow = DhannoSurfaceLow,
    surfaceContainer = DhannoSurface,
    surfaceContainerHigh = DhannoSurfaceHigh,
    surfaceContainerHighest = DhannoSurfaceBright,
    outline = DhannoOutline,
    outlineVariant = DhannoOutlineSubtle,
    error = StatusBlocked,
    onError = Color(0xFF2B0710),
    errorContainer = StatusBlockedBg,
    onErrorContainer = StatusBlocked
)

// Optional high-contrast light fallback if user disables dark mode in Settings
private val DhannoLightColorScheme = lightColorScheme(
    primary = Color(0xFF6342D8),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEDE7FF),
    onPrimaryContainer = Color(0xFF22115C),
    secondary = Color(0xFF0077B6),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD9F0FF),
    onSecondaryContainer = Color(0xFF04283D),
    tertiary = Color(0xFF0E8F64),
    onTertiary = Color.White,
    background = Color(0xFFF6F6FB),
    onBackground = Color(0xFF141522),
    surface = Color.White,
    onSurface = Color(0xFF141522),
    surfaceVariant = Color(0xFFECEDF6),
    onSurfaceVariant = Color(0xFF474963),
    outline = Color(0xFFC5C7DC),
    outlineVariant = Color(0xFFE0E1EE),
    error = Color(0xFFBA2638),
    onError = Color.White
)

val DhannoShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DhannoTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DhannoDarkColorScheme else DhannoLightColorScheme,
        typography = DhannoTypography,
        shapes = DhannoShapes,
        content = content
    )
}
```


## `app/src/main/java/com/dhanno/assistant/ui/theme/Type.kt`

```kotlin
package com.dhanno.assistant.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.dhanno.assistant.R

val DisplayFontFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val DevanagariBodyFamily = FontFamily(
    Font(R.font.noto_sans_devanagari, FontWeight.Normal),
    Font(R.font.noto_sans_devanagari, FontWeight.Medium),
    Font(R.font.noto_sans_devanagari, FontWeight.SemiBold),
    Font(R.font.noto_sans_devanagari, FontWeight.Bold)
)

val MonoFontFamily = FontFamily(
    Font(R.font.jetbrains_mono, FontWeight.Normal),
    Font(R.font.jetbrains_mono, FontWeight.Medium),
    Font(R.font.jetbrains_mono, FontWeight.Bold)
)

val DhannoTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = DevanagariBodyFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp,
        lineHeight = 38.sp,
        letterSpacing = (-0.5).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = DevanagariBodyFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 32.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = DevanagariBodyFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleMedium = TextStyle(
        fontFamily = DevanagariBodyFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    titleSmall = TextStyle(
        fontFamily = DevanagariBodyFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = DevanagariBodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 23.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = DevanagariBodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp
    ),
    bodySmall = TextStyle(
        fontFamily = DevanagariBodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp
    ),
    labelLarge = TextStyle(
        fontFamily = DevanagariBodyFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = MonoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 15.sp,
        letterSpacing = 0.4.sp
    ),
    labelSmall = TextStyle(
        fontFamily = MonoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.5.sp
    )
)
```


## `app/src/main/java/com/dhanno/assistant/ui/voice/DhannoVoiceController.kt`

```kotlin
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
```


## `app/src/main/java/com/dhanno/assistant/util/NetworkMonitor.kt`

```kotlin
package com.dhanno.assistant.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Observes real Android network connectivity via ConnectivityManager.NetworkCallback.
 * Requires only normal install-time permission ACCESS_NETWORK_STATE.
 */
class NetworkMonitor(context: Context) {
    private val connectivityManager =
        context.applicationContext.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    private val _isOnline = MutableStateFlow(checkCurrentConnectivity())
    val isOnline: StateFlow<Boolean> = _isOnline.asStateFlow()

    private val callback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) {
            _isOnline.value = checkCurrentConnectivity()
        }

        override fun onLost(network: Network) {
            _isOnline.value = checkCurrentConnectivity()
        }

        override fun onCapabilitiesChanged(network: Network, networkCapabilities: NetworkCapabilities) {
            _isOnline.value = networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
        }
    }

    init {
        runCatching {
            val request = NetworkRequest.Builder()
                .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                .build()
            connectivityManager.registerNetworkCallback(request, callback)
        }
    }

    fun checkCurrentConnectivity(): Boolean {
        val activeNetwork = connectivityManager.activeNetwork ?: return false
        val caps = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }

    fun unregister() {
        runCatching {
            connectivityManager.unregisterNetworkCallback(callback)
        }
    }
}
```


## `app/src/main/res/drawable/ic_launcher_background.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="#10111B" />
</shape>
```


## `app/src/main/res/drawable/ic_launcher_foreground.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
    <item
        android:width="66dp"
        android:height="66dp"
        android:drawable="@drawable/ic_dhanno_launcher"
        android:gravity="center" />
</layer-list>
```


## `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@drawable/ic_launcher_foreground" />
    <monochrome android:drawable="@drawable/ic_launcher_foreground" />
</adaptive-icon>
```


## `app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@drawable/ic_launcher_foreground" />
    <monochrome android:drawable="@drawable/ic_launcher_foreground" />
</adaptive-icon>
```


## `app/src/main/res/values/colors.xml`

```xml
<resources>
    <color name="dhanno_bg">#FF10111B</color>
    <color name="dhanno_surface">#FF1C1E2D</color>
    <color name="dhanno_purple">#FF9B7BFF</color>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
</resources>
```


## `app/src/main/res/values/firebase_applet_config.xml`

```xml
<?xml version="1.0" encoding="utf-8" standalone="no"?>
<resources>
    <string name="firestore_database_id" translatable="false">ai-studio-android-dhannoai-0623a815-93b1-40d0-a837-a1e66212c81c</string>
    <string name="recaptcha_site_key" translatable="false">6Lfik0suAAAAAMRTqqqjZ9QnKqK7Qw7jWlJaSdlW</string>
</resources>
```


## `app/src/main/res/values/strings.xml`

```xml
<resources>
    <string name="app_name">DHANNO AI</string>
    <string name="app_tagline">तुम्हारी Personal AI Assistant</string>
    <string name="action_back">वापस जाएँ</string>
    <string name="action_home">मुख्य डैशबोर्ड</string>
    <string name="action_about">About</string>
    <string name="action_ok">ठीक है</string>
    <string name="action_cancel">रद्द करें</string>
    <string name="action_delete">हटाएँ</string>
    <string name="action_save">सहेजें</string>
    <string name="action_send">भेजें</string>
    <string name="action_retry">पुनः प्रयास</string>
    <string name="action_approve">मंजूरी दें</string>
    <string name="action_reject">अस्वीकार करें</string>
    <string name="action_close">बंद करें</string>
    <string name="cd_dhanno_avatar">धन्नो AI अवतार</string>
    <string name="cd_hero_banner">धन्नो AI कमांड डेक बैनर</string>
    <string name="cd_studio_banner">क्रिएटिव स्टूडियो बैनर</string>
    <string name="cd_back">पिछली स्क्रीन पर जाएँ</string>
    <string name="cd_mic">वॉइस रिकॉर्डिंग शुरू या बंद करें</string>
    <string name="cd_attach">फाइल या फोटो जोड़ें</string>
    <string name="cd_send">संदेश भेजें</string>
    <string name="cd_new_chat">नई बातचीत शुरू करें</string>
    <string name="cd_search">खोजें</string>
    <string name="cd_emergency_stop">आपातकालीन रोक (Kill Switch)</string>
    <string name="truth_notice_ai">Gemini AI (Firebase AI Logic) अभी जुड़ा नहीं है। यह ऑफ़लाइन स्थानीय उत्तर है — बिना API की हार्डकोड किए असली Gemini जोड़ने के लिए Firebase सेटअप सक्षम करें।</string>
    <string name="emergency_active_banner">आपातकालीन रोक सक्रिय है — सभी ऑटो टास्क और पेपर ऑर्डर रुके हैं।</string>
    <string name="accessibility_service_summary">वैकल्पिक, पासवर्ड-सुरक्षित सक्रिय ऐप पहचान</string>
    <string name="accessibility_service_description">DHANNO AI केवल आपकी स्पष्ट अनुमति पर सक्रिय ऐप का नाम देखती है। यह पासवर्ड, OTP, बैंकिंग स्क्रीन या निजी टेक्स्ट नहीं पढ़ती, कोई छिपे हुए टच/जेस्चर नहीं करती और कोई स्क्रीन डेटा बाहर नहीं भेजती।</string>
</resources>
```


## `app/src/main/res/values/themes.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <style name="Theme.DhannoAI" parent="android:Theme.DeviceDefault.NoActionBar">
        <item name="android:windowBackground">@color/dhanno_bg</item>
        <item name="android:statusBarColor">@color/dhanno_bg</item>
        <item name="android:navigationBarColor">@color/dhanno_bg</item>
    </style>
</resources>
```


## `app/src/main/res/xml/backup_rules.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<full-backup-content>
    <exclude domain="database" path="." />
    <exclude domain="sharedpref" path="." />
</full-backup-content>
```


## `app/src/main/res/xml/data_extraction_rules.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<data-extraction-rules>
    <cloud-backup>
        <exclude domain="database" path="." />
        <exclude domain="sharedpref" path="." />
    </cloud-backup>
    <device-transfer>
        <exclude domain="database" path="." />
        <exclude domain="sharedpref" path="." />
    </device-transfer>
</data-extraction-rules>
```


## `app/src/main/res/xml/dhanno_accessibility_service.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<accessibility-service xmlns:android="http://schemas.android.com/apk/res/android"
    android:accessibilityEventTypes="typeWindowStateChanged"
    android:accessibilityFeedbackType="feedbackGeneric"
    android:accessibilityFlags="flagDefault"
    android:canPerformGestures="false"
    android:canRetrieveWindowContent="false"
    android:description="@string/accessibility_service_description"
    android:notificationTimeout="300"
    android:settingsActivity="com.dhanno.assistant.MainActivity"
    android:summary="@string/accessibility_service_summary" />
```


## `app/src/test/java/com/dhanno/assistant/DhannoCoreTests.kt`

```kotlin
package com.dhanno.assistant

import com.dhanno.assistant.data.model.TaskState
import com.dhanno.assistant.domain.ExecutionPolicy
import com.dhanno.assistant.domain.FileValidation
import com.dhanno.assistant.domain.TaskPlanner
import com.dhanno.assistant.domain.TradingEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DhannoCoreTests {

    @Test
    fun executionPolicy_blocksHighRiskActionsWithoutApproval() {
        val transfer = ExecutionPolicy.evaluate("पैसे भेजो 5000")
        assertTrue(transfer.requiresApproval)
        assertEquals("HIGH", transfer.riskLevel)

        val delete = ExecutionPolicy.evaluate("delete all notes")
        assertTrue(delete.requiresApproval)
        assertEquals("HIGH", delete.riskLevel)
    }

    @Test
    fun executionPolicy_flagsMediumRiskAndAllowsSafeLocalWork() {
        val msg = ExecutionPolicy.evaluate("WhatsApp संदेश भेजो")
        assertTrue(msg.requiresApproval)
        assertEquals("MEDIUM", msg.riskLevel)

        val safe = ExecutionPolicy.evaluate("वीडियो स्टोरीबोर्ड बनाओ")
        assertFalse(safe.requiresApproval)
        assertEquals("LOW", safe.riskLevel)
    }

    @Test
    fun taskPlanner_createsWaitingApprovalTaskForRiskyGoal() {
        val task = TaskPlanner.createTaskFromGoal("असली broker ऑर्डर लगाओ")
        assertTrue(task.requiresApproval)
        assertEquals(TaskState.WAITING_FOR_APPROVAL.name, task.state)
        assertTrue(task.stepsText.isNotBlank())
    }

    @Test
    fun taskPlanner_togglesChecklistProgressAccurately() {
        val task = TaskPlanner.createTaskFromGoal("business report csv")
        val (updated, pct) = TaskPlanner.toggleStep(task.stepsText, 0)
        assertTrue(updated.startsWith("[x] "))
        assertTrue(pct > 0)
    }

    @Test
    fun fileValidation_rejectsOversizedAndUnsupportedAttachments() {
        val ok = FileValidation.validateAttachment("image/jpeg", 500_000L)
        assertTrue(ok.isValid)

        val tooBig = FileValidation.validateAttachment("image/png", FileValidation.MAX_ATTACHMENT_BYTES + 1)
        assertFalse(tooBig.isValid)

        val badMime = FileValidation.validateAttachment("application/x-msdownload", 1024L)
        assertFalse(badMime.isValid)
    }

    @Test
    fun fileValidation_blocksUnsafeToolCodePatterns() {
        val unsafeExec = FileValidation.checkToolCodeSafety("Runtime.getRuntime().exec(\"ls\")")
        assertFalse(unsafeExec.isValid)

        val unsafeKey = FileValidation.checkToolCodeSafety("val key = \"GEMINI_API_KEY\"")
        assertFalse(unsafeKey.isValid)

        val safe = FileValidation.checkToolCodeSafety("class SafeUtil { fun greet() = \"namaste\" }")
        assertTrue(safe.isValid)
    }

    @Test
    fun tradingEngine_enforcesKillSwitchAndCashLimits() {
        val killed = TradingEngine.validatePaperOrder("BUY", 1.0, 100.0, 10000.0, 0.0, killSwitchActive = true)
        assertNotNull(killed)

        val overBudget = TradingEngine.validatePaperOrder("BUY", 200.0, 100.0, 10000.0, 0.0, killSwitchActive = false)
        assertNotNull(overBudget)

        val validBuy = TradingEngine.validatePaperOrder("BUY", 5.0, 100.0, 10000.0, 0.0, killSwitchActive = false)
        assertNull(validBuy)

        val overSell = TradingEngine.validatePaperOrder("SELL", 10.0, 100.0, 10000.0, 3.0, killSwitchActive = false)
        assertNotNull(overSell)
    }

    @Test
    fun tradingEngine_computesRiskSizingAndBacktest() {
        val risk = TradingEngine.calculateRiskSizing(
            capitalInr = 100000.0,
            riskPercent = 1.0,
            entryPrice = 250.0,
            stopLossPrice = 240.0,
            targetPrice = 270.0
        )
        assertEquals(1000.0, risk.maxRiskAmountInr, 0.01)
        assertEquals(100, risk.suggestedQuantity)
        assertEquals(2.0, risk.rewardRiskRatio ?: 0.0, 0.01)

        val inst = TradingEngine.simulatedInstruments.first()
        assertNotNull(TradingEngine.calculateSma(inst.bars.map { it.closePrice }, 5))
        assertNotNull(TradingEngine.calculateRsi(inst.bars.map { it.closePrice }, 14))
        val bt = TradingEngine.runSmaCrossoverBacktest(inst, 3, 7)
        assertEquals(inst.symbol, bt.symbol)
    }

    @Test
    fun accessibilityService_blocksSensitiveAndBlankPackages() {
        assertFalse(com.dhanno.assistant.service.DhannoAccessibilityService.isSafePackageToDisplay(""))
        assertFalse(com.dhanno.assistant.service.DhannoAccessibilityService.isSafePackageToDisplay("com.google.android.apps.nbu.paisa.user.gpay"))
        assertFalse(com.dhanno.assistant.service.DhannoAccessibilityService.isSafePackageToDisplay("net.one97.paytm"))
        assertFalse(com.dhanno.assistant.service.DhannoAccessibilityService.isSafePackageToDisplay("com.android.bank.app"))
        assertFalse(com.dhanno.assistant.service.DhannoAccessibilityService.isSafePackageToDisplay("com.android.permissioncontroller"))
        assertTrue(com.dhanno.assistant.service.DhannoAccessibilityService.isSafePackageToDisplay("com.dhanno.assistant"))
    }

    @Test
    fun geminiConfig_reportsNotConnectedAndCorrectPackage() {
        assertEquals("com.dhanno.assistant", com.dhanno.assistant.data.ai.GeminiConfig.PACKAGE_ID)
        assertFalse(com.dhanno.assistant.data.ai.GeminiConfig.IS_BACKEND_CONNECTED)
        assertEquals(
            com.dhanno.assistant.data.model.ServiceStatus.NOT_CONNECTED,
            com.dhanno.assistant.data.ai.GeminiConfig.connectionStatus
        )
    }

    @Test
    fun offlineAiRepository_returnsHonestLimitedReplyWithMemoryContext() = kotlinx.coroutines.test.runTest {
        val repo = com.dhanno.assistant.data.ai.OfflinePlaceholderAiRepository()
        val reply = repo.chat(
            userMessage = "नमस्ते धन्नो",
            attachmentSummary = null,
            language = "HI",
            approvedMemories = listOf("पसंदीदा भाषा हिंदी")
        )
        assertEquals(com.dhanno.assistant.data.model.ServiceStatus.LIMITED, reply.status)
        assertTrue(reply.providerLabel.contains("NOT CONNECTED"))
        assertTrue(reply.text.contains("1"))
    }

    @Test
    fun fileValidation_escapesCsvValuesSafely() {
        val escaped = FileValidation.escapeCsv("=SUM(A1:A2),\"test\"")
        assertTrue(escaped.startsWith("\"'="))
        assertTrue(escaped.contains("\"\"test\"\""))
    }
}
```


## `app/src/test/java/com/dhanno/assistant/ExampleRobolectricTest.kt`

```kotlin
package com.dhanno.assistant

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertTrue("Expected non-blank app_name", appName.isNotBlank())
  }
}
```


## `app/src/test/java/com/dhanno/assistant/ExampleUnitTest.kt`

```kotlin
package com.dhanno.assistant

import org.junit.Assert.*
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }
}
```


## `app/src/test/resources/robolectric.properties`

```properties
# Robolectric 4.16.1 supports up to API 36; pin default SDK until Robolectric supports API 37.
sdk=36
```


## `build.gradle.kts`

```kotlin
// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.google.devtools.ksp) apply false
  alias(libs.plugins.secrets) apply false
  alias(libs.plugins.google.services) apply false
}
```


## `gradle.properties`

```properties
# Project-wide Gradle settings.
# IDE (e.g. Android Studio) users:
# Gradle settings configured through the IDE *will override*
# any settings specified in this file.
# For more details on how to configure your build environment visit
# http://www.gradle.org/docs/current/userguide/build_environment.html
# Specifies the JVM arguments used for the daemon process.
# The setting is particularly useful for tweaking memory settings.
org.gradle.jvmargs=-Xmx4g -Dfile.encoding=UTF-8
# When configured, Gradle will run in incubating parallel mode.
# This option should only be used with decoupled projects. For more details, visit
# https://developer.android.com/r/tools/gradle-multi-project-decoupled-projects
org.gradle.parallel=true
# Kotlin code style for this project: "official" or "obsolete":
kotlin.code.style=official
# Enables namespacing of each library's R class so that its R class includes only the
# resources declared in the library itself and none from the library's dependencies,
# thereby reducing the size of the R class for that library
android.nonTransitiveRClass=true
org.gradle.caching=true
org.gradle.configuration-cache=true
# Set the maximum number of workers to 4 to avoid overloading the machine.
org.gradle.workers.max=4
# Set the Kotlin compiler execution strategy to in-process to avoid "Could not
# connect to Kotlin compile daemon" error.
kotlin.compiler.execution.strategy=in-process
# Allow the google-services plugin to work even if the google-services.json is not present.
googleServices.missing.passthrough=true
```


## `gradle/libs.versions.toml`

```toml
[versions]
agp = "9.1.1"
coreKtx = "1.18.0"
junit = "4.13.2"
junitVersion = "1.3.0"
espressoCore = "3.7.0"
lifecycleRuntimeKtx = "2.8.7"
lifecycleViewmodelCompose = "2.8.7"
lifecycleRuntimeCompose = "2.8.7"
activityCompose = "1.10.1"
kotlin = "2.4.21"
composeBom = "2026.06.01"
googleDevtoolsKsp = "2.3.14"
navigationCompose = "2.8.9"
roomRuntime = "2.7.0"
roomKtx = "2.7.0"
roomCompiler = "2.7.0"
kotlinxCoroutinesTest = "1.10.2"
core = "1.6.1"
runner = "1.6.2"
coilCompose = "2.7.0"
retrofit = "2.12.0"
converterMoshi = "2.12.0"
kotlinxCoroutinesAndroid = "1.10.2"
kotlinxCoroutinesCore = "1.10.2"
accompanistPermissions = "0.37.3"
playServicesLocation = "21.3.0"
cameraCamera2 = "1.5.0"
cameraLifecycle = "1.5.0"
cameraView = "1.5.0"
cameraCore = "1.5.0"
loggingInterceptor = "4.10.0"
okhttp = "4.10.0"
moshiKotlin = "1.15.2"
moshiKotlinCodegen = "1.15.2"
datastorePreferences = "1.1.7"
robolectric = "4.16.1"
firebaseBom = "35.1.0"
secretsGradlePlugin = "2.0.1"
googleServices = "4.5.0"
credentials = "1.5.0"
googleid = "1.1.1"


[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
junit = { group = "junit", name = "junit", version.ref = "junit" }
androidx-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
androidx-espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycleRuntimeKtx" }
androidx-lifecycle-viewmodel-compose = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycleViewmodelCompose" }
androidx-lifecycle-runtime-compose = { group = "androidx.lifecycle", name = "lifecycle-runtime-compose", version.ref = "lifecycleRuntimeCompose" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
androidx-compose-ui = { group = "androidx.compose.ui", name = "ui" }
androidx-compose-ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
androidx-compose-ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
androidx-compose-ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
androidx-compose-ui-test-manifest = { group = "androidx.compose.ui", name = "ui-test-manifest" }
androidx-compose-ui-test-junit4 = { group = "androidx.compose.ui", name = "ui-test-junit4" }
androidx-navigation-compose = { group = "androidx.navigation", name = "navigation-compose", version.ref = "navigationCompose" }
androidx-room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "roomRuntime" }
androidx-room-ktx = { group = "androidx.room", name = "room-ktx", version.ref = "roomKtx" }
androidx-room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "roomCompiler" }
kotlinx-coroutines-test = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-test", version.ref = "kotlinxCoroutinesTest" }
androidx-core = { group = "androidx.test", name = "core", version.ref = "core" }
androidx-runner = { group = "androidx.test", name = "runner", version.ref = "runner" }
androidx-compose-material3 = { group = "androidx.compose.material3", name = "material3" }
androidx-compose-material-icons-core = { group = "androidx.compose.material", name = "material-icons-core" }
androidx-compose-material-icons-extended = { group = "androidx.compose.material", name = "material-icons-extended" }
coil-compose = { group = "io.coil-kt", name = "coil-compose", version.ref = "coilCompose" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
converter-moshi = { group = "com.squareup.retrofit2", name = "converter-moshi", version.ref = "converterMoshi" }
kotlinx-coroutines-android = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "kotlinxCoroutinesAndroid" }
kotlinx-coroutines-core = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-core", version.ref = "kotlinxCoroutinesCore" }
accompanist-permissions = { group = "com.google.accompanist", name = "accompanist-permissions", version.ref = "accompanistPermissions" }
play-services-location = { group = "com.google.android.gms", name = "play-services-location", version.ref = "playServicesLocation" }
androidx-camera-camera2 = { group = "androidx.camera", name = "camera-camera2", version.ref = "cameraCamera2" }
androidx-camera-lifecycle = { group = "androidx.camera", name = "camera-lifecycle", version.ref = "cameraLifecycle" }
androidx-camera-view = { group = "androidx.camera", name = "camera-view", version.ref = "cameraView" }
androidx-camera-core = { group = "androidx.camera", name = "camera-core", version.ref = "cameraCore" }
logging-interceptor = { group = "com.squareup.okhttp3", name = "logging-interceptor", version.ref = "loggingInterceptor" }
okhttp = { group = "com.squareup.okhttp3", name = "okhttp", version.ref = "okhttp" }
moshi-kotlin = { group = "com.squareup.moshi", name = "moshi-kotlin", version.ref = "moshiKotlin" }
moshi-kotlin-codegen = { group = "com.squareup.moshi", name = "moshi-kotlin-codegen", version.ref = "moshiKotlinCodegen" }
androidx-datastore-preferences = { group = "androidx.datastore", name = "datastore-preferences", version.ref = "datastorePreferences" }
robolectric = { group = "org.robolectric", name = "robolectric", version.ref = "robolectric" }
firebase-bom = { group = "com.google.firebase", name = "firebase-bom", version.ref = "firebaseBom" }
firebase-ai = { group = "com.google.firebase", name = "firebase-ai" }
firebase-appcheck-recaptcha = { group = "com.google.firebase", name = "firebase-appcheck-recaptcha" }
firebase-appcheck-debug = { group = "com.google.firebase", name = "firebase-appcheck-debug" }
firebase-firestore = { group = "com.google.firebase", name = "firebase-firestore" }
firebase-auth = { group = "com.google.firebase", name = "firebase-auth" }
androidx-credentials = { group = "androidx.credentials", name = "credentials", version.ref = "credentials" }
androidx-credentials-play-services = { group = "androidx.credentials", name = "credentials-play-services-auth", version.ref = "credentials" }
googleid = { group = "com.google.android.libraries.identity.googleid", name = "googleid", version.ref = "googleid" }


[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
google-devtools-ksp = { id = "com.google.devtools.ksp", version.ref = "googleDevtoolsKsp" }
secrets = { id = "com.google.android.libraries.mapsplatform.secrets-gradle-plugin", version.ref = "secretsGradlePlugin" }
google-services = { id = "com.google.gms.google-services", version.ref = "googleServices" }
```


## `metadata.json`

```json
{
  "name": "DHANNO AI",
  "description": "Hindi-first autonomous AI command center with chat, task planner, tool workshop, voice assistant, media studios, productivity, and paper trading.",
  "requestFramePermissions": [],
  "majorCapabilities": ["MAJOR_CAPABILITY_SERVER_SIDE_GEMINI_API"]
}
```


## `settings.gradle.kts`

```kotlin
pluginManagement {
  repositories {
    google {
      content {
        includeGroupByRegex("com\\.android.*")
        includeGroupByRegex("com\\.google.*")
        includeGroupByRegex("androidx.*")
      }
    }
    mavenCentral()
    gradlePluginPortal()
  }
}

plugins { id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0" }

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    google()
    mavenCentral()
  }
}

rootProject.name = "DHANNO AI"

include(":app")
```
