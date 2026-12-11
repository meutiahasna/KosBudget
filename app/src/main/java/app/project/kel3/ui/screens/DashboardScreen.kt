package app.project.kel3.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.project.kel3.data.local.entity.DailyExpenseEntity
import app.project.kel3.domain.CurrencyFormatter
import app.project.kel3.domain.DateUtils
import app.project.kel3.ui.FeedbackBannerType
import app.project.kel3.ui.KosBudgetUiState
import app.project.kel3.ui.components.CategoryIconBadge
import app.project.kel3.ui.components.KosBudgetLogoMark
import app.project.kel3.ui.theme.AlertRed
import app.project.kel3.ui.theme.PastelAmberBg
import app.project.kel3.ui.theme.PastelBlueBg
import app.project.kel3.ui.theme.PastelGreenBg
import app.project.kel3.ui.theme.PastelLavenderCard
import app.project.kel3.ui.theme.PastelPeachBg
import app.project.kel3.ui.theme.PrimaryPurple
import app.project.kel3.ui.theme.SkyBlue
import app.project.kel3.ui.theme.SoftLavenderBorder
import app.project.kel3.ui.theme.SoftRedBg
import app.project.kel3.ui.theme.SuccessGreen
import app.project.kel3.ui.theme.WarmAmber
import app.project.kel3.ui.theme.WarmOrange

@Composable
fun DashboardScreen(
    uiState: KosBudgetUiState,
    onNavigateToMonthlyBudget: () -> Unit,
    onNavigateToMandatory: () -> Unit,
    onNavigateToDailyExpense: () -> Unit,
    onNavigateToAnalytics: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onDismissBanner: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showStatusDialog by remember { mutableStateOf(false) }
    val summary = uiState.summary

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .statusBarsPadding(),
        ) {
            // Top Brand Header
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        KosBudgetLogoMark(size = 34.dp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "KosBudget",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }

                    IconButton(
                        onClick = { showStatusDialog = true },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("dashboard_status_button"),
                    ) {
                        Icon(
                            imageVector = if (summary.isOverBudget) {
                                Icons.Filled.Notifications
                            } else {
                                Icons.Outlined.Notifications
                            },
                            contentDescription = "Info Anggaran",
                            tint = if (summary.isOverBudget) AlertRed else MaterialTheme.colorScheme.onBackground,
                        )
                    }
                }
            }

            // Success feedback banner (Dashboard Setelah Pengeluaran)
            item {
                AnimatedVisibility(
                    visible = uiState.feedbackBanner != null,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically(),
                ) {
                    val bannerText = when (uiState.feedbackBanner) {
                        FeedbackBannerType.EXPENSE_SAVED -> "Pengeluaran berhasil dicatat!"
                        FeedbackBannerType.BUDGET_SAVED -> "Anggaran bulanan berhasil disimpan!"
                        FeedbackBannerType.MANDATORY_SAVED -> "Biaya wajib berhasil diperbarui!"
                        null -> ""
                    }
                    Surface(
                        color = PastelGreenBg,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.25f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("success_feedback_banner"),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = SuccessGreen,
                                modifier = Modifier.size(22.dp),
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = bannerText,
                                style = MaterialTheme.typography.titleSmall,
                                color = Color(0xFF14532D),
                                modifier = Modifier.weight(1f),
                            )
                            IconButton(
                                onClick = onDismissBanner,
                                modifier = Modifier
                                    .size(36.dp)
                                    .testTag("dismiss_banner_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "Tutup notifikasi",
                                    tint = Color(0xFF14532D),
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }
                }
            }

            // Greeting
            item {
                Column {
                    Text(
                        text = "Hai, Anak Kos!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Semangat atur anggarannya ✨",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            // Ringkasan Anggaran Bulanan Card
            item {
                MonthlySummaryCard(
                    uiState = uiState,
                    onSetupBudgetClick = onNavigateToMonthlyBudget,
                )
            }

            // Sisa Hari & Jatah Harian Metric Cards
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    MetricInfoCard(
                        title = "Sisa Hari",
                        value = "${summary.remainingDays} Hari",
                        icon = Icons.Filled.CalendarMonth,
                        containerColor = PastelLavenderCard,
                        iconTint = PrimaryPurple,
                        valueColor = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("remaining_days_card"),
                    )
                    MetricInfoCard(
                        title = "Jatah Harian",
                        value = CurrencyFormatter.formatRupiah(summary.dailyAllowance),
                        icon = Icons.Filled.MonetizationOn,
                        containerColor = PastelAmberBg,
                        iconTint = WarmAmber,
                        valueColor = if (summary.isOverBudget) AlertRed else MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("daily_allowance_card"),
                    )
                }
            }

            // Menu Utama
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Menu Utama",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        QuickMenuTile(
                            label = "Input Uang\nBulanan",
                            icon = Icons.Filled.AccountBalanceWallet,
                            backgroundColor = PastelLavenderCard,
                            iconTint = PrimaryPurple,
                            onClick = onNavigateToMonthlyBudget,
                            testTag = "menu_monthly_budget",
                            modifier = Modifier.weight(1f),
                        )
                        QuickMenuTile(
                            label = "Biaya\nWajib",
                            icon = Icons.Filled.Home,
                            backgroundColor = PastelGreenBg,
                            iconTint = SuccessGreen,
                            onClick = onNavigateToMandatory,
                            testTag = "menu_mandatory",
                            modifier = Modifier.weight(1f),
                        )
                        QuickMenuTile(
                            label = "Pengeluaran\nHarian",
                            icon = Icons.Filled.ReceiptLong,
                            backgroundColor = PastelPeachBg,
                            iconTint = WarmOrange,
                            onClick = onNavigateToDailyExpense,
                            testTag = "menu_daily_expense",
                            modifier = Modifier.weight(1f),
                        )
                        QuickMenuTile(
                            label = "Dashboard",
                            icon = Icons.Filled.BarChart,
                            backgroundColor = PastelBlueBg,
                            iconTint = SkyBlue,
                            onClick = onNavigateToAnalytics,
                            testTag = "menu_analytics",
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            // Riwayat Pengeluaran Header
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Riwayat Pengeluaran",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    TextButton(
                        onClick = onNavigateToHistory,
                        modifier = Modifier.testTag("see_all_history_button"),
                    ) {
                        Text(
                            text = "Lihat Semua",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }

            if (uiState.dailyExpenses.isEmpty()) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, SoftLavenderBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 22.dp, horizontal = 16.dp),
                        ) {
                            CategoryIconBadge(categoryKey = "belanja", size = 48.dp, iconSize = 24.dp)
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Belum ada pengeluaran tercatat",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Catat pengeluaran harianmu agar jatah harian selalu terupdate.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            TextButton(
                                onClick = onNavigateToDailyExpense,
                                modifier = Modifier.testTag("empty_add_expense_button"),
                            ) {
                                Text("+ Catat Pengeluaran")
                            }
                        }
                    }
                }
            } else {
                items(
                    items = uiState.dailyExpenses.take(5),
                    key = { it.id },
                ) { expense ->
                    DailyExpenseRowCard(expense = expense)
                }
            }

            item {
                Spacer(modifier = Modifier.height(76.dp))
            }
        }
    }

    if (showStatusDialog) {
        val statusMessage = when {
            !summary.hasBudget -> "Kamu belum mengatur Uang Bulanan. Ketuk 'Input Uang Bulanan' untuk memulai."
            summary.isOverBudget -> "Perhatian! Sisa uangmu defisit (${CurrencyFormatter.formatRupiah(summary.remainingMoney)}). Evaluasi pengeluaranmu ya."
            summary.isPeriodExpired -> "Periode anggaran sudah berakhir. Atur ulang tanggal akhir periode untuk bulan baru."
            else -> "Jatah harianmu saat ini ${CurrencyFormatter.formatRupiah(summary.dailyAllowance)} untuk ${summary.remainingDays} hari tersisa."
        }
        AlertDialog(
            onDismissRequest = { showStatusDialog = false },
            title = { Text("Status Anggaran Kos") },
            text = { Text(statusMessage) },
            confirmButton = {
                TextButton(onClick = { showStatusDialog = false }) {
                    Text("Mengerti")
                }
            },
        )
    }
}

@Composable
private fun MonthlySummaryCard(
    uiState: KosBudgetUiState,
    onSetupBudgetClick: () -> Unit,
) {
    val summary = uiState.summary
    val animatedProgress by animateFloatAsState(
        targetValue = summary.progressFraction,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "budget_progress",
    )

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, SoftLavenderBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("monthly_summary_card"),
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(28.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(PastelLavenderCard),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CalendarMonth,
                            contentDescription = null,
                            tint = PrimaryPurple,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Ringkasan Anggaran Bulanan",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }

                if (summary.endDateMillis != null) {
                    Text(
                        text = "s/d ${DateUtils.formatShortIndonesianDate(summary.endDateMillis)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = CurrencyFormatter.formatRupiah(summary.monthlyBudget),
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.testTag("monthly_budget_amount_text"),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "/ bulan",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 4.dp),
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Smooth progress bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
                    .background(PastelLavenderCard),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(50))
                        .background(
                            if (summary.isOverBudget) AlertRed else MaterialTheme.colorScheme.primary,
                        ),
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Total Biaya Wajib",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = CurrencyFormatter.formatRupiah(summary.totalMandatory),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.testTag("total_mandatory_text"),
                    )
                }
                Column(
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        text = "Sisa Uang",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = CurrencyFormatter.formatRupiah(summary.remainingMoney),
                        style = MaterialTheme.typography.titleMedium,
                        color = if (summary.isOverBudget) AlertRed else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.testTag("remaining_money_text"),
                    )
                }
            }

            if (!summary.hasBudget) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    color = PastelLavenderCard,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onSetupBudgetClick)
                        .testTag("setup_budget_prompt"),
                ) {
                    Text(
                        text = "Belum ada anggaran. Ketuk untuk isi uang bulanan →",
                        style = MaterialTheme.typography.labelLarge,
                        color = PrimaryPurple,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
                    )
                }
            } else if (summary.isPeriodExpired) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    color = PastelAmberBg,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onSetupBudgetClick)
                        .testTag("expired_budget_prompt"),
                ) {
                    Text(
                        text = "Periode anggaran telah habis. Ketuk untuk mulai periode baru →",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFF92400E),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
                    )
                }
            } else if (summary.isOverBudget) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    color = SoftRedBg,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Anggaran melebihi batas! Periksa kembali biaya wajib atau pengeluaran.",
                        style = MaterialTheme.typography.labelMedium,
                        color = AlertRed,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun MetricInfoCard(
    title: String,
    value: String,
    icon: ImageVector,
    containerColor: Color,
    iconTint: Color,
    valueColor: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        color = containerColor,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.85f)),
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFF4B466C),
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = valueColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun QuickMenuTile(
    label: String,
    icon: ImageVector,
    backgroundColor: Color,
    iconTint: Color,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
            .height(98.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.72f)),
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label.replace("\n", " "),
                    tint = iconTint,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = Color(0xFF1F1A48),
                textAlign = TextAlign.Center,
                maxLines = 2,
            )
        }
    }
}

@Composable
fun DailyExpenseRowCard(
    expense: DailyExpenseEntity,
    modifier: Modifier = Modifier,
    trailingAction: (@Composable () -> Unit)? = null,
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, SoftLavenderBorder),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
        ) {
            CategoryIconBadge(categoryKey = expense.categoryKey)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = expense.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = DateUtils.formatShortIndonesianDate(expense.dateMillis),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                text = CurrencyFormatter.formatRupiah(expense.amount),
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (trailingAction != null) {
                Spacer(modifier = Modifier.width(4.dp))
                trailingAction()
            }
        }
    }
}
