package app.project.kel3.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.project.kel3.data.local.entity.BudgetEntity
import app.project.kel3.domain.CurrencyFormatter
import app.project.kel3.domain.DateUtils
import app.project.kel3.ui.components.EnvelopeMoneyIllustration
import app.project.kel3.ui.components.KosTopBar
import app.project.kel3.ui.components.PrimaryPillButton
import app.project.kel3.ui.components.RupiahThousandVisualTransformation
import app.project.kel3.ui.theme.PastelLavenderCard
import app.project.kel3.ui.theme.PrimaryPurple
import app.project.kel3.ui.theme.SoftLavenderBorder

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MonthlyBudgetScreen(
    existingBudget: BudgetEntity?,
    onSave: (monthlyAmount: Long, endDateMillis: Long) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var amountDigits by remember(existingBudget) {
        mutableStateOf(
            if (existingBudget != null && existingBudget.monthlyAmount > 0L) {
                existingBudget.monthlyAmount.toString()
            } else {
                ""
            }
        )
    }
    var selectedEndDateMillis by remember(existingBudget) {
        mutableLongStateOf(
            existingBudget?.endDateMillis ?: DateUtils.endOfCurrentMonthUtcMillis()
        )
    }
    var showDatePicker by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val quickAmounts = listOf(
        1_000_000L to "Rp1 Jt",
        1_500_000L to "Rp1,5 Jt",
        2_000_000L to "Rp2 Jt",
        3_000_000L to "Rp3 Jt",
    )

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
                title = "Input Uang Bulanan",
                onBackClick = onBackClick,
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp),
            ) {
                EnvelopeMoneyIllustration(size = 132.dp)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Masukkan jumlah uang yang kamu terima\ndan tanggal akhir periode.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Amount Input Card
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, SoftLavenderBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Jumlah Uang Bulanan",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = amountDigits,
                            onValueChange = { input ->
                                val filtered = input.filter { it.isDigit() }.take(12)
                                amountDigits = filtered
                                errorMessage = null
                            },
                            prefix = {
                                Text(
                                    text = "Rp ",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            },
                            placeholder = {
                                Text(
                                    text = "2.000.000",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f),
                                )
                            },
                            textStyle = MaterialTheme.typography.headlineMedium,
                            singleLine = true,
                            visualTransformation = RupiahThousandVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = SoftLavenderBorder,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("monthly_amount_input"),
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            quickAmounts.forEach { (value, label) ->
                                val isSelected = amountDigits == value.toString()
                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        amountDigits = value.toString()
                                        errorMessage = null
                                    },
                                    label = { Text(label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PastelLavenderCard,
                                        selectedLabelColor = PrimaryPurple,
                                    ),
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // End Date Picker Card
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, SoftLavenderBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { showDatePicker = true }
                        .testTag("end_date_picker_button"),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(16.dp),
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(PastelLavenderCard),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CalendarMonth,
                                contentDescription = "Tanggal Akhir Periode",
                                tint = PrimaryPurple,
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Tanggal Akhir Periode",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = DateUtils.formatFullIndonesianDate(selectedEndDateMillis),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.testTag("selected_end_date_text"),
                            )
                        }
                        Icon(
                            imageVector = Icons.Filled.CalendarMonth,
                            contentDescription = "Ubah tanggal",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                if (errorMessage != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = errorMessage!!,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
                PrimaryPillButton(
                    text = "Simpan",
                    testTag = "save_budget_button",
                    onClick = {
                        val parsed = CurrencyFormatter.parseDigitsToLong(amountDigits)
                        if (parsed <= 0L) {
                            errorMessage = "Masukkan nominal uang bulanan terlebih dahulu."
                        } else {
                            onSave(parsed, selectedEndDateMillis)
                        }
                    },
                )
            }
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedEndDateMillis,
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let {
                            selectedEndDateMillis = DateUtils.normalizeUtcMidnight(it)
                        }
                        showDatePicker = false
                    },
                ) {
                    Text("Pilih")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Batal")
                }
            },
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
