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
