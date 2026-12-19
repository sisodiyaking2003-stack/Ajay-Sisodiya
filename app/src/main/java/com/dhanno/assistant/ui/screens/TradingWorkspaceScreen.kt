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
