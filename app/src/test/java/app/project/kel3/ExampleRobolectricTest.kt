package app.project.kel3

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import app.project.kel3.data.local.KosBudgetDatabase
import app.project.kel3.data.repository.KosBudgetRepository
import app.project.kel3.ui.KosBudgetApp
import app.project.kel3.ui.KosBudgetViewModel
import app.project.kel3.ui.theme.KosBudgetTheme
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private lateinit var database: KosBudgetDatabase
    private lateinit var viewModel: KosBudgetViewModel

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, KosBudgetDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val repository = KosBudgetRepository(
            budgetDao = database.budgetDao(),
            mandatoryExpenseDao = database.mandatoryExpenseDao(),
            dailyExpenseDao = database.dailyExpenseDao(),
        )
        viewModel = KosBudgetViewModel(repository)
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun readStringFromContext_returnsKosBudget() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("KosBudget", appName)
    }

    @Test
    fun cuj_splashToDashboard_saveBudgetAndExpense_updatesSummary() {
        composeTestRule.setContent {
            KosBudgetTheme {
                KosBudgetApp(viewModel = viewModel)
            }
        }
        composeTestRule.waitForIdle()

        // 1. Splash screen -> click Mulai Sekarang
        composeTestRule.onNodeWithTag("splash_start_button").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()

        // 2. Dashboard -> navigate to Input Uang Bulanan
        composeTestRule.onNodeWithTag("menu_monthly_budget").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("monthly_amount_input").performTextInput("2000000")
        composeTestRule.onNodeWithTag("save_budget_button").performClick()
        composeTestRule.waitForIdle()

        // Verify Dashboard displays Rp2.000.000
        composeTestRule.onNodeWithText("Rp2.000.000").assertIsDisplayed()

        // 3. Navigate to Input Pengeluaran Harian and record Rp25.000
        composeTestRule.onNodeWithTag("menu_daily_expense").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("expense_name_input").performTextInput("Makan Siang")
        composeTestRule.onNodeWithTag("expense_amount_input").performTextInput("25000")
        composeTestRule.onNodeWithTag("save_expense_button").performClick()
        composeTestRule.waitForIdle()

        // Verify Dashboard updates remaining money to Rp1.975.000 and shows banner
        composeTestRule.onNodeWithText("Pengeluaran berhasil dicatat!").assertIsDisplayed()
        composeTestRule.onNodeWithText("Rp1.975.000").assertIsDisplayed()
        composeTestRule.onNodeWithText("Makan Siang").assertIsDisplayed()
    }
}
