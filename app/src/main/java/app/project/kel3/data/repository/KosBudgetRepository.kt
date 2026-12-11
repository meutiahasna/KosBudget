package app.project.kel3.data.repository

import app.project.kel3.data.local.dao.BudgetDao
import app.project.kel3.data.local.dao.DailyExpenseDao
import app.project.kel3.data.local.dao.MandatoryExpenseDao
import app.project.kel3.data.local.entity.BudgetEntity
import app.project.kel3.data.local.entity.DailyExpenseEntity
import app.project.kel3.data.local.entity.MandatoryExpenseEntity
import app.project.kel3.domain.DateUtils
import kotlinx.coroutines.flow.Flow

class KosBudgetRepository(
    private val budgetDao: BudgetDao,
    private val mandatoryExpenseDao: MandatoryExpenseDao,
    private val dailyExpenseDao: DailyExpenseDao,
) {
    val budgetFlow: Flow<BudgetEntity?> = budgetDao.observeBudget()
    val mandatoryExpensesFlow: Flow<List<MandatoryExpenseEntity>> = mandatoryExpenseDao.observeAll()
    val dailyExpensesFlow: Flow<List<DailyExpenseEntity>> = dailyExpenseDao.observeAll()

    suspend fun ensureDefaultMandatoryTemplates() {
        if (mandatoryExpenseDao.countAll() == 0) {
            mandatoryExpenseDao.insertAll(defaultTemplates())
        }
    }

    suspend fun saveBudget(
        monthlyAmount: Long,
        endDateMillis: Long,
        startDateMillis: Long = DateUtils.normalizeUtcMidnight(System.currentTimeMillis()),
    ) {
        budgetDao.upsertBudget(
            BudgetEntity(
                id = 1,
                monthlyAmount = monthlyAmount.coerceAtLeast(0L),
                startDateMillis = startDateMillis,
                endDateMillis = endDateMillis,
                updatedAtMillis = System.currentTimeMillis(),
            )
        )
    }

    suspend fun saveMandatoryExpenses(items: List<MandatoryExpenseEntity>) {
        mandatoryExpenseDao.updateAll(items)
    }

    suspend fun addMandatoryExpense(
        name: String,
        amount: Long,
        categoryKey: String = "lainnya",
        isSelected: Boolean = true,
    ) {
        mandatoryExpenseDao.insert(
            MandatoryExpenseEntity(
                name = name.trim(),
                amount = amount.coerceAtLeast(0L),
                categoryKey = categoryKey,
                isSelected = isSelected,
                isDefaultTemplate = false,
            )
        )
    }

    suspend fun deleteMandatoryExpense(id: Int) {
        mandatoryExpenseDao.deleteById(id)
    }

    suspend fun addDailyExpense(
        name: String,
        amount: Long,
        dateMillis: Long,
        categoryKey: String,
    ) {
        dailyExpenseDao.insert(
            DailyExpenseEntity(
                name = name.trim(),
                amount = amount.coerceAtLeast(0L),
                dateMillis = dateMillis,
                categoryKey = categoryKey,
                createdAtMillis = System.currentTimeMillis(),
            )
        )
    }

    suspend fun deleteDailyExpense(id: Int) {
        dailyExpenseDao.deleteById(id)
    }

    suspend fun resetAllData() {
        budgetDao.deleteAll()
        dailyExpenseDao.deleteAll()
        mandatoryExpenseDao.deleteAll()
        mandatoryExpenseDao.insertAll(defaultTemplates())
    }

    companion object {
        fun defaultTemplates(): List<MandatoryExpenseEntity> = listOf(
            MandatoryExpenseEntity(
                name = "Biaya Kos",
                amount = 0L,
                categoryKey = "kos",
                isSelected = false,
                isDefaultTemplate = true,
            ),
            MandatoryExpenseEntity(
                name = "Listrik",
                amount = 0L,
                categoryKey = "listrik",
                isSelected = false,
                isDefaultTemplate = true,
            ),
            MandatoryExpenseEntity(
                name = "Internet",
                amount = 0L,
                categoryKey = "internet",
                isSelected = false,
                isDefaultTemplate = true,
            ),
            MandatoryExpenseEntity(
                name = "Air",
                amount = 0L,
                categoryKey = "air",
                isSelected = false,
                isDefaultTemplate = true,
            ),
            MandatoryExpenseEntity(
                name = "Lainnya",
                amount = 0L,
                categoryKey = "lainnya",
                isSelected = false,
                isDefaultTemplate = true,
            ),
        )
    }
}