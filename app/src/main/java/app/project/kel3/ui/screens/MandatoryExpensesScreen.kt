package app.project.kel3.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.project.kel3.data.local.entity.MandatoryExpenseEntity
import app.project.kel3.domain.CurrencyFormatter
import app.project.kel3.ui.components.CategoryIconBadge
import app.project.kel3.ui.components.KosTopBar
import app.project.kel3.ui.components.PrimaryPillButton
import app.project.kel3.ui.components.RupiahThousandVisualTransformation
import app.project.kel3.ui.theme.PastelLavenderCard
import app.project.kel3.ui.theme.PrimaryPurple
import app.project.kel3.ui.theme.SoftLavenderBorder


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MandatoryExpensesScreen(
    mandatoryExpenses: List<MandatoryExpenseEntity>,
    onSaveAll: (List<MandatoryExpenseEntity>) -> Unit,
    onAddCustomExpense: (name: String, amount: Long, categoryKey: String) -> Unit,
    onDeleteExpense: (Int) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val draftList = remember { mutableStateListOf<MandatoryExpenseEntity>() }

    LaunchedEffect(mandatoryExpenses) {
        val currentMap = draftList.associateBy { it.id }
        draftList.clear()
        mandatoryExpenses.forEach { dbItem ->
            val localDraft = currentMap[dbItem.id]
            if (localDraft != null) {
                draftList.add(localDraft)
            } else {
                draftList.add(dbItem)
            }
        }
    }

    var editingItem by remember { mutableStateOf<MandatoryExpenseEntity?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    val totalSelected = draftList.filter { it.isSelected }.sumOf { it.amount }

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
                title = "Pengaturan Biaya Wajib",
                onBackClick = onBackClick,
            )

            Text(
                text = "Atur biaya rutin yang harus kamu bayar setiap bulan.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 4.dp),
            )

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f),
            ) {
                items(
                    items = draftList,
                    key = { it.id },
                ) { item ->
                    MandatoryExpenseRow(
                        item = item,
                        onEditAmount = { editingItem = item },
                        onToggleSelected = {
                            val idx = draftList.indexOfFirst { it.id == item.id }
                            if (idx >= 0) {
                                val nextSelected = !item.isSelected
                                if (nextSelected && item.amount == 0L) {
                                    editingItem = item.copy(isSelected = true)
                                } else {
                                    draftList[idx] = item.copy(isSelected = nextSelected)
                                }
                            }
                        },
                        onDelete = if (!item.isDefaultTemplate) {
                            { onDeleteExpense(item.id) }
                        } else {
                            null
                        },
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedButton(
                        onClick = { showAddDialog = true },
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.5.dp, PrimaryPurple),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("add_custom_mandatory_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = null,
                            tint = PrimaryPurple,
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Tambah Biaya Lainnya",
                            style = MaterialTheme.typography.titleSmall,
                            color = PrimaryPurple,
                        )
                    }
                }
            }

            // Bottom total & Save button
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 3.dp,
                shadowElevation = 6.dp,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = "Total Biaya Wajib",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = CurrencyFormatter.formatRupiah(totalSelected),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.testTag("mandatory_draft_total_text"),
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    PrimaryPillButton(
                        text = "Simpan",
                        testTag = "save_mandatory_button",
                        onClick = { onSaveAll(draftList.toList()) },
                    )
                }
            }
        }
    }

    editingItem?.let { item ->
        var amountDigits by remember(item.id) {
            mutableStateOf(if (item.amount > 0L) item.amount.toString() else "")
        }
        AlertDialog(
            onDismissRequest = { editingItem = null },
            title = { Text("Nominal ${item.name}") },
            text = {
                OutlinedTextField(
                    value = amountDigits,
                    onValueChange = { input ->
                        amountDigits = input.filter { it.isDigit() }.take(12)
                    },
                    prefix = { Text("Rp ") },
                    placeholder = { Text("500.000") },
                    singleLine = true,
                    visualTransformation = RupiahThousandVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_mandatory_amount_input"),
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val parsed = CurrencyFormatter.parseDigitsToLong(amountDigits)
                        val idx = draftList.indexOfFirst { it.id == item.id }
                        if (idx >= 0) {
                            draftList[idx] = item.copy(
                                amount = parsed,
                                isSelected = parsed > 0L,
                            )
                        }
                        editingItem = null
                    },
                    modifier = Modifier.testTag("confirm_mandatory_amount_button"),
                ) {
                    Text("Terapkan")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingItem = null }) {
                    Text("Batal")
                }
            },
        )
    }

    if (showAddDialog) {
        var customName by remember { mutableStateOf("") }
        var customAmount by remember { mutableStateOf("") }
        var selectedCat by remember { mutableStateOf("lainnya") }
        val categories = listOf(
            "kos" to "Kos",
            "listrik" to "Listrik",
            "internet" to "Internet",
            "air" to "Air",
            "lainnya" to "Lainnya",
        )

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Tambah Biaya Wajib") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = customName,
                        onValueChange = { customName = it },
                        label = { Text("Nama Biaya") },
                        placeholder = { Text("Misal: Laundry / Iuran Sampah") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_mandatory_name_input"),
                    )
                    OutlinedTextField(
                        value = customAmount,
                        onValueChange = { customAmount = it.filter { c -> c.isDigit() }.take(12) },
                        label = { Text("Nominal") },
                        prefix = { Text("Rp ") },
                        placeholder = { Text("100.000") },
                        singleLine = true,
                        visualTransformation = RupiahThousandVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_mandatory_amount_input"),
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        categories.forEach { (key, label) ->
                            FilterChip(
                                selected = selectedCat == key,
                                onClick = { selectedCat = key },
                                label = { Text(label) },
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val parsed = CurrencyFormatter.parseDigitsToLong(customAmount)
                        if (customName.isNotBlank() && parsed > 0L) {
                            onAddCustomExpense(customName, parsed, selectedCat)
                            showAddDialog = false
                        }
                    },
                    modifier = Modifier.testTag("confirm_add_custom_mandatory"),
                ) {
                    Text("Tambah")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Batal")
                }
            },
        )
    }
}

@Composable
private fun MandatoryExpenseRow(
    item: MandatoryExpenseEntity,
    onEditAmount: () -> Unit,
    onToggleSelected: () -> Unit,
    onDelete: (() -> Unit)?,
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (item.isSelected) PrimaryPurple.copy(alpha = 0.35f) else SoftLavenderBorder,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onEditAmount)
            .testTag("mandatory_item_${item.id}"),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
        ) {
            CategoryIconBadge(categoryKey = item.categoryKey)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = if (item.amount > 0L) "Ketuk untuk ubah nominal" else "Ketuk untuk isi nominal",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Surface(
                color = if (item.amount > 0L) PastelLavenderCard else MaterialTheme.colorScheme.background,
                shape = RoundedCornerShape(10.dp),
            ) {
                Text(
                    text = CurrencyFormatter.formatRupiah(item.amount),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (item.amount > 0L) PrimaryPurple else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                )
            }

            if (onDelete != null) {
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.minimumInteractiveComponentSize(),
                ) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = "Hapus ${item.name}",
                        tint = MaterialTheme.colorScheme.error,
                    )
                }
            }

            IconButton(
                onClick = onToggleSelected,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("toggle_mandatory_${item.id}"),
            ) {
                Icon(
                    imageVector = if (item.isSelected) {
                        Icons.Filled.CheckCircle
                    } else {
                        Icons.Outlined.RadioButtonUnchecked
                    },
                    contentDescription = if (item.isSelected) "Aktif" else "Nonaktif",
                    tint = if (item.isSelected) PrimaryPurple else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(26.dp),
                )
            }
        }
    }
}
