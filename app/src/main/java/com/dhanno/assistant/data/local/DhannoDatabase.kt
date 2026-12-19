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
