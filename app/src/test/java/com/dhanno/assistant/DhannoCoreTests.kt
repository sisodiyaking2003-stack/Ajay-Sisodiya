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
