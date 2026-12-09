package app.project.kel3

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import app.project.kel3.data.local.KosBudgetDatabase
import app.project.kel3.data.repository.KosBudgetRepository
import app.project.kel3.ui.KosBudgetApp
import app.project.kel3.ui.KosBudgetViewModel
import app.project.kel3.ui.KosBudgetViewModelFactory
import app.project.kel3.ui.theme.KosBudgetTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                Color.TRANSPARENT,
                Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                Color.TRANSPARENT,
                Color.TRANSPARENT
            )
        )

        val database = KosBudgetDatabase.getInstance(applicationContext)
        val repository = KosBudgetRepository(
            budgetDao = database.budgetDao(),
            mandatoryExpenseDao = database.mandatoryExpenseDao(),
            dailyExpenseDao = database.dailyExpenseDao(),
        )
        val factory = KosBudgetViewModelFactory(repository)

        setContent {
            KosBudgetTheme(darkTheme = false) {
                val viewModel: KosBudgetViewModel = viewModel(factory = factory)
                KosBudgetApp(viewModel = viewModel)
            }
        }
    }
}
