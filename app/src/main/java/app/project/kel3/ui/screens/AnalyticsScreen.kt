package app.project.kel3.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.project.kel3.domain.CurrencyFormatter
import app.project.kel3.ui.KosBudgetUiState
import app.project.kel3.ui.components.CategoryIconBadge
import app.project.kel3.ui.components.KosTopBar
import app.project.kel3.ui.theme.PastelLavenderCard
import app.project.kel3.ui.theme.PrimaryPurple
import app.project.kel3.ui.theme.SoftLavenderBorder
import app.project.kel3.ui.theme.SuccessGreen
import app.project.kel3.ui.theme.WarmOrange


@Composable
fun AnalyticsScreen(
    uiState: KosBudgetUiState,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val summary = uiState.summary
    val activeMandatory = uiState.mandatoryExpenses.filter { it.isSelected && it.amount > 0L }
    val remainingPositive = summary.remainingMoney.coerceAtLeast(0L)
    val totalSegments = (summary.totalMandatory + summary.totalDailyExpenses + remainingPositive).coerceAtLeast(1L)

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .statusBarsPadding()
                .navigationBarsPadding(),
        ) {
            KosTopBar(
                title = "Analisis Anggaran",
                onBackClick = onBackClick,
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
            ) {
                // Donut Breakdown Card
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, SoftLavenderBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(20.dp),
                    ) {
                        Text(
                            text = "Distribusi Uang Bulanan",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(modifier = Modifier.height(18.dp))

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(180.dp),
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val strokeWidth = 28.dp.toPx()
                                if (summary.monthlyBudget <= 0L) {
                                    drawArc(
                                        color = PastelLavenderCard,
                                        startAngle = 0f,
                                        sweepAngle = 360f,
                                        useCenter = false,
                                        style = Stroke(width = strokeWidth),
                                    )
                                } else {
                                    var startAngle = -90f
                                    val slices = listOf(
                                        summary.totalMandatory to SuccessGreen,
                                        summary.totalDailyExpenses to WarmOrange,
                                        remainingPositive to PrimaryPurple,
                                    )
                                    slices.forEach { (value, color) ->
                                        if (value > 0L) {
                                            val sweep = (value.toFloat() / totalSegments.toFloat()) * 360f
                                            drawArc(
                                                color = color,
                                                startAngle = startAngle,
                                                sweepAngle = sweep.coerceAtLeast(2f),
                                                useCenter = false,
                                                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt),
                                            )
                                            startAngle += sweep
                                        }
                                    }
                                }
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "Jatah Harian",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                Text(
                                    text = CurrencyFormatter.formatRupiah(summary.dailyAllowance),
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        LegendRow(
                            label = "Sisa Uang",
                            amount = summary.remainingMoney,
                            dotColor = PrimaryPurple,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LegendRow(
                            label = "Biaya Wajib",
                            amount = summary.totalMandatory,
                            dotColor = SuccessGreen,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LegendRow(
                            label = "Pengeluaran Harian",
                            amount = summary.totalDailyExpenses,
                            dotColor = WarmOrange,
                        )
                    }
                }

                // Active Mandatory Expenses Breakdown
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, SoftLavenderBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Rincian Biaya Wajib Aktif",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        if (activeMandatory.isEmpty()) {
                            Text(
                                text = "Belum ada biaya wajib yang dipilih.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        } else {
                            activeMandatory.forEachIndexed { index, item ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                ) {
                                    CategoryIconBadge(
                                        categoryKey = item.categoryKey,
                                        size = 34.dp,
                                        iconSize = 18.dp,
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = item.name,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f),
                                    )
                                    Text(
                                        text = CurrencyFormatter.formatRupiah(item.amount),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun LegendRow(
    label: String,
    amount: Long,
    dotColor: Color,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(CircleShape)
                .background(dotColor),
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = CurrencyFormatter.formatRupiah(amount),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
