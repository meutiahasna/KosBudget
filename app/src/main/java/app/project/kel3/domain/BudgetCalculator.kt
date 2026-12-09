package app.project.kel3.domain

import app.project.kel3.data.local.entity.BudgetEntity
import app.project.kel3.data.local.entity.DailyExpenseEntity
import app.project.kel3.data.local.entity.MandatoryExpenseEntity


data class BudgetSummary(
    val hasBudget: Boolean = false,
    val monthlyBudget: Long = 0L,
    val endDateMillis: Long? = null,
    val totalMandatory: Long = 0L,
    val totalDailyExpenses: Long = 0L,
    val remainingMoney: Long = 0L,
    val remainingDays: Int = 0,
    val dailyAllowance: Long = 0L,
    val progressFraction: Float = 0f,
    val spentFraction: Float = 0f,
    val isOverBudget: Boolean = false,
    val isPeriodExpired: Boolean = false,
)

object BudgetCalculator {
    private const val MILLIS_PER_DAY = 86_400_000L

    fun calculate(
        budget: BudgetEntity?,
        mandatoryExpenses: List<MandatoryExpenseEntity>,
        dailyExpenses: List<DailyExpenseEntity>,
        todayUtcMillis: Long = app.project.kel3.domain.DateUtils.todayUtcMidnightMillis(),
    ): app.project.kel3.domain.BudgetSummary {
        val monthlyBudget = budget?.monthlyAmount ?: 0L
        val totalMandatory = mandatoryExpenses
            .filter { it.isSelected }
            .sumOf { it.amount.coerceAtLeast(0L) }
        val totalDaily = dailyExpenses
            .sumOf { it.amount.coerceAtLeast(0L) }

        val remainingMoney = monthlyBudget - totalMandatory - totalDaily

        val remainingDays = if (budget == null) {
            0
        } else {
            val endDay = app.project.kel3.domain.DateUtils.normalizeUtcMidnight(budget.endDateMillis)
            val today = app.project.kel3.domain.DateUtils.normalizeUtcMidnight(todayUtcMillis)
            if (endDay < today) {
                0
            } else {
                ((endDay - today) / MILLIS_PER_DAY).toInt() + 1
            }
        }

        val dailyAllowance = if (remainingDays > 0 && remainingMoney > 0L) {
            remainingMoney / remainingDays
        } else {
            0L
        }

        val progressFraction = if (monthlyBudget > 0L) {
            (remainingMoney.toFloat() / monthlyBudget.toFloat()).coerceIn(0f, 1f)
        } else {
            0f
        }

        val spentFraction = if (monthlyBudget > 0L) {
            ((totalMandatory + totalDaily).toFloat() / monthlyBudget.toFloat()).coerceIn(0f, 1f)
        } else {
            0f
        }

        return app.project.kel3.domain.BudgetSummary(
            hasBudget = budget != null && monthlyBudget > 0L,
            monthlyBudget = monthlyBudget,
            endDateMillis = budget?.endDateMillis,
            totalMandatory = totalMandatory,
            totalDailyExpenses = totalDaily,
            remainingMoney = remainingMoney,
            remainingDays = remainingDays,
            dailyAllowance = dailyAllowance,
            progressFraction = progressFraction,
            spentFraction = spentFraction,
            isOverBudget = budget != null && remainingMoney < 0L,
            isPeriodExpired = budget != null && remainingDays == 0,
        )
    }
}
