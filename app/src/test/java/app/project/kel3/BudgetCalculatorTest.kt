package app.project.kel3

import app.project.kel3.data.local.entity.BudgetEntity
import app.project.kel3.data.local.entity.DailyExpenseEntity
import app.project.kel3.data.local.entity.MandatoryExpenseEntity
import app.project.kel3.domain.BudgetCalculator
import app.project.kel3.domain.CurrencyFormatter
import app.project.kel3.domain.DateUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BudgetCalculatorTest {

    @Test
    fun calculate_initialBudgetAndMandatory_returnsExactDailyAllowance() {
        val today = DateUtils.utcMidnightMillis(2026, 11, 12) // 12 Des 2026
        val endDate = DateUtils.utcMidnightMillis(2026, 11, 31) // 31 Des 2026 -> 20 hari inklusif

        val budget = BudgetEntity(monthlyAmount = 2_000_000L, endDateMillis = endDate)
        val mandatory = listOf(
            MandatoryExpenseEntity(id = 1, name = "Biaya Kos", amount = 500_000L, categoryKey = "kos", isSelected = true),
            MandatoryExpenseEntity(id = 2, name = "Listrik", amount = 150_000L, categoryKey = "listrik", isSelected = true),
            MandatoryExpenseEntity(id = 3, name = "Internet", amount = 100_000L, categoryKey = "internet", isSelected = true),
            MandatoryExpenseEntity(id = 4, name = "Lainnya", amount = 50_000L, categoryKey = "lainnya", isSelected = true),
            MandatoryExpenseEntity(id = 5, name = "Air", amount = 90_000L, categoryKey = "air", isSelected = false),
        )

        val summary = BudgetCalculator.calculate(
            budget = budget,
            mandatoryExpenses = mandatory,
            dailyExpenses = emptyList(),
            todayUtcMillis = today,
        )

        assertTrue(summary.hasBudget)
        assertEquals(800_000L, summary.totalMandatory)
        assertEquals(1_200_000L, summary.remainingMoney)
        assertEquals(20, summary.remainingDays)
        assertEquals(60_000L, summary.dailyAllowance)
        assertFalse(summary.isOverBudget)
    }

    @Test
    fun calculate_afterDailyExpense_recalculatesRemainingAndDailyAllowance() {
        val today = DateUtils.utcMidnightMillis(2026, 11, 13) // 13 Des 2026
        val endDate = DateUtils.utcMidnightMillis(2026, 11, 31) // 31 Des 2026 -> 19 hari

        val budget = BudgetEntity(monthlyAmount = 2_000_000L, endDateMillis = endDate)
        val mandatory = listOf(
            MandatoryExpenseEntity(id = 1, name = "Biaya Kos", amount = 800_000L, categoryKey = "kos", isSelected = true),
        )
        val daily = listOf(
            DailyExpenseEntity(id = 1, name = "Makan Siang", amount = 25_000L, dateMillis = today),
        )

        val summary = BudgetCalculator.calculate(
            budget = budget,
            mandatoryExpenses = mandatory,
            dailyExpenses = daily,
            todayUtcMillis = today,
        )

        assertEquals(1_175_000L, summary.remainingMoney)
        assertEquals(19, summary.remainingDays)
        assertEquals(61_842L, summary.dailyAllowance)
    }

    @Test
    fun calculate_whenOverBudget_flagsDeficitAndZeroDailyAllowance() {
        val today = DateUtils.utcMidnightMillis(2026, 11, 12)
        val endDate = DateUtils.utcMidnightMillis(2026, 11, 20)

        val budget = BudgetEntity(monthlyAmount = 500_000L, endDateMillis = endDate)
        val mandatory = listOf(
            MandatoryExpenseEntity(id = 1, name = "Biaya Kos", amount = 450_000L, categoryKey = "kos", isSelected = true),
        )
        val daily = listOf(
            DailyExpenseEntity(id = 1, name = "Makan", amount = 100_000L, dateMillis = today),
        )

        val summary = BudgetCalculator.calculate(budget, mandatory, daily, today)

        assertTrue(summary.isOverBudget)
        assertEquals(-50_000L, summary.remainingMoney)
        assertEquals(0L, summary.dailyAllowance)
    }

    @Test
    fun formatters_formatRupiahAndIndonesianDateCorrectly() {
        assertEquals("Rp2.000.000", CurrencyFormatter.formatRupiah(2_000_000L))
        assertEquals("-Rp50.000", CurrencyFormatter.formatRupiah(-50_000L))

        val dec31 = DateUtils.utcMidnightMillis(2026, 11, 31)
        assertEquals("31 Desember 2026", DateUtils.formatFullIndonesianDate(dec31))
        assertEquals("31 Des 2026", DateUtils.formatShortIndonesianDate(dec31))
    }
}
