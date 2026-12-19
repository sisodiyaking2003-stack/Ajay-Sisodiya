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
