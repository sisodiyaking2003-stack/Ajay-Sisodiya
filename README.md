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
