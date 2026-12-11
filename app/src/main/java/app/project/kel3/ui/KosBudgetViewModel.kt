package app.project.kel3.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import app.project.kel3.data.local.entity.BudgetEntity
import app.project.kel3.data.local.entity.DailyExpenseEntity
import app.project.kel3.data.local.entity.MandatoryExpenseEntity
import app.project.kel3.data.repository.KosBudgetRepository
import app.project.kel3.domain.BudgetCalculator
import app.project.kel3.domain.BudgetSummary
import app.project.kel3.domain.DateUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class FeedbackBannerType {
    EXPENSE_SAVED,
    BUDGET_SAVED,
    MANDATORY_SAVED,
}

data class KosBudgetUiState(
    val isLoading: Boolean = true,
    val budget: BudgetEntity? = null,
    val mandatoryExpenses: List<MandatoryExpenseEntity> = emptyList(),
    val dailyExpenses: List<DailyExpenseEntity> = emptyList(),
    val summary: BudgetSummary = BudgetSummary(),
    val feedbackBanner: FeedbackBannerType? = null,
)

class KosBudgetViewModel(
    private val repository: KosBudgetRepository,
) : ViewModel() {

    private val feedbackBannerFlow = MutableStateFlow<FeedbackBannerType?>(null)

    init {
        viewModelScope.launch {
            repository.ensureDefaultMandatoryTemplates()
        }
    }

    val uiState: StateFlow<KosBudgetUiState> = combine(
        repository.budgetFlow,
        repository.mandatoryExpensesFlow,
        repository.dailyExpensesFlow,
        feedbackBannerFlow,
    ) { budget, mandatory, daily, banner ->
        val activePeriodExpenses = if (budget != null && budget.startDateMillis > 0L) {
            daily.filter { it.dateMillis >= budget.startDateMillis }
        } else {
            daily
        }
        val summary = BudgetCalculator.calculate(
            budget = budget,
            mandatoryExpenses = mandatory,
            dailyExpenses = activePeriodExpenses,
        )
        KosBudgetUiState(
            isLoading = false,
            budget = budget,
            mandatoryExpenses = mandatory,
            dailyExpenses = daily,
            summary = summary,
            feedbackBanner = banner,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = KosBudgetUiState(isLoading = true),
    )

    fun saveMonthlyBudget(monthlyAmount: Long, endDateMillis: Long) {
        viewModelScope.launch {
            val currentState = uiState.value
            val currentBudget = currentState.budget
            val todayMillis = DateUtils.normalizeUtcMidnight(System.currentTimeMillis())

            val resolvedStartDateMillis = if (
                currentBudget == null ||
                currentBudget.startDateMillis <= 0L ||
                currentState.summary.isPeriodExpired
            ) {
                todayMillis
            } else {
                currentBudget.startDateMillis
            }

            repository.saveBudget(
                monthlyAmount = monthlyAmount,
                endDateMillis = endDateMillis,
                startDateMillis = resolvedStartDateMillis,
            )
            feedbackBannerFlow.value = FeedbackBannerType.BUDGET_SAVED
        }
    }

    fun saveMandatoryExpenses(items: List<MandatoryExpenseEntity>) {
        viewModelScope.launch {
            repository.saveMandatoryExpenses(items)
            feedbackBannerFlow.value = FeedbackBannerType.MANDATORY_SAVED
        }
    }

    fun addMandatoryExpense(name: String, amount: Long, categoryKey: String = "lainnya") {
        if (name.isBlank()) return
        viewModelScope.launch {
            repository.addMandatoryExpense(
                name = name,
                amount = amount,
                categoryKey = categoryKey,
                isSelected = true,
            )
        }
    }

    fun deleteMandatoryExpense(id: Int) {
        viewModelScope.launch {
            repository.deleteMandatoryExpense(id)
        }
    }

    fun addDailyExpense(
        name: String,
        amount: Long,
        dateMillis: Long,
        categoryKey: String,
    ) {
        if (name.isBlank() || amount <= 0L) return
        viewModelScope.launch {
            repository.addDailyExpense(
                name = name,
                amount = amount,
                dateMillis = dateMillis,
                categoryKey = categoryKey,
            )
            feedbackBannerFlow.value = FeedbackBannerType.EXPENSE_SAVED
        }
    }

    fun deleteDailyExpense(id: Int) {
        viewModelScope.launch {
            repository.deleteDailyExpense(id)
        }
    }

    fun dismissBanner() {
        feedbackBannerFlow.value = null
    }

    fun resetAllData() {
        viewModelScope.launch {
            repository.resetAllData()
            feedbackBannerFlow.value = null
        }
    }
}

class KosBudgetViewModelFactory(
    private val repository: KosBudgetRepository,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(KosBudgetViewModel::class.java)) {
            return KosBudgetViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}