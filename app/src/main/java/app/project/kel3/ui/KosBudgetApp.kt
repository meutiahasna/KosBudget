package app.project.kel3.ui

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import app.project.kel3.ui.screens.AnalyticsScreen
import app.project.kel3.ui.screens.DailyExpenseScreen
import app.project.kel3.ui.screens.DashboardScreen
import app.project.kel3.ui.screens.HistoryScreen
import app.project.kel3.ui.screens.MandatoryExpensesScreen
import app.project.kel3.ui.screens.MonthlyBudgetScreen
import app.project.kel3.ui.screens.SettingsScreen
import app.project.kel3.ui.screens.SplashScreen
import app.project.kel3.ui.theme.PastelLavenderCard
import app.project.kel3.ui.theme.PrimaryPurple

object KosRoutes {
    const val SPLASH = "splash"
    const val DASHBOARD = "dashboard"
    const val HISTORY = "history"
    const val SETTINGS = "settings"
    const val MONTHLY_BUDGET = "monthly_budget"
    const val MANDATORY_EXPENSES = "mandatory_expenses"
    const val DAILY_EXPENSE = "daily_expense"
    const val ANALYTICS = "analytics"
}

private data class BottomNavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

@Composable
fun KosBudgetApp(
    viewModel: app.project.kel3.ui.KosBudgetViewModel,
    startDestination: String = app.project.kel3.ui.KosRoutes.SPLASH,
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val tabs = listOf(
        app.project.kel3.ui.BottomNavTab(
            route = app.project.kel3.ui.KosRoutes.DASHBOARD,
            label = "Beranda",
            selectedIcon = Icons.Filled.Home,
            unselectedIcon = Icons.Outlined.Home,
            testTag = "nav_tab_home",
        ),
        app.project.kel3.ui.BottomNavTab(
            route = app.project.kel3.ui.KosRoutes.HISTORY,
            label = "Riwayat",
            selectedIcon = Icons.Filled.History,
            unselectedIcon = Icons.Outlined.History,
            testTag = "nav_tab_history",
        ),
        app.project.kel3.ui.BottomNavTab(
            route = app.project.kel3.ui.KosRoutes.SETTINGS,
            label = "Pengaturan",
            selectedIcon = Icons.Filled.Settings,
            unselectedIcon = Icons.Outlined.Settings,
            testTag = "nav_tab_settings",
        ),
    )

    val showNavigationChrome = currentRoute in setOf(
        app.project.kel3.ui.KosRoutes.DASHBOARD,
        app.project.kel3.ui.KosRoutes.HISTORY,
        app.project.kel3.ui.KosRoutes.SETTINGS,
    )

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(app.project.kel3.ui.KosRoutes.DASHBOARD) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (showNavigationChrome && !useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 4.dp,
                    ) {
                        tabs.forEach { tab ->
                            val selected = navBackStackEntry?.destination?.hierarchy?.any {
                                it.route == tab.route
                            } == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label,
                                    )
                                },
                                label = { Text(tab.label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = PrimaryPurple,
                                    selectedTextColor = PrimaryPurple,
                                    indicatorColor = PastelLavenderCard,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                modifier = Modifier.testTag(tab.testTag),
                            )
                        }
                    }
                }
            },
            floatingActionButton = {
                if (currentRoute == KosRoutes.DASHBOARD || currentRoute == KosRoutes.HISTORY) {
                    FloatingActionButton(
                        onClick = { navController.navigate(KosRoutes.DAILY_EXPENSE) },
                        containerColor = PrimaryPurple,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.testTag("fab_add_expense"),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = "Catat Pengeluaran",
                        )
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (showNavigationChrome && useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                    ) {
                        tabs.forEach { tab ->
                            val selected = navBackStackEntry?.destination?.hierarchy?.any {
                                it.route == tab.route
                            } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label,
                                    )
                                },
                                label = { Text(tab.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = PrimaryPurple,
                                    selectedTextColor = PrimaryPurple,
                                    indicatorColor = PastelLavenderCard,
                                ),
                                modifier = Modifier.testTag(tab.testTag),
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = startDestination,
                    enterTransition = { fadeIn() },
                    exitTransition = { fadeOut() },
                    popEnterTransition = { EnterTransition.None },
                    popExitTransition = { ExitTransition.None },
                    modifier = Modifier.weight(1f),
                ) {
                    composable(KosRoutes.SPLASH) {
                        SplashScreen(
                            onStartClick = {
                                navController.navigate(KosRoutes.DASHBOARD) {
                                    popUpTo(KosRoutes.SPLASH) { inclusive = true }
                                }
                            },
                        )
                    }

                    composable(KosRoutes.DASHBOARD) {
                        DashboardScreen(
                            uiState = uiState,
                            onNavigateToMonthlyBudget = {
                                navController.navigate(KosRoutes.MONTHLY_BUDGET)
                            },
                            onNavigateToMandatory = {
                                navController.navigate(KosRoutes.MANDATORY_EXPENSES)
                            },
                            onNavigateToDailyExpense = {
                                navController.navigate(KosRoutes.DAILY_EXPENSE)
                            },
                            onNavigateToAnalytics = {
                                navController.navigate(KosRoutes.ANALYTICS)
                            },
                            onNavigateToHistory = {
                                navigateToTab(KosRoutes.HISTORY)
                            },
                            onDismissBanner = viewModel::dismissBanner,
                        )
                    }

                    composable(KosRoutes.HISTORY) {
                        HistoryScreen(
                            uiState = uiState,
                            onDeleteExpense = viewModel::deleteDailyExpense,
                            onAddExpenseClick = {
                                navController.navigate(KosRoutes.DAILY_EXPENSE)
                            },
                        )
                    }

                    composable(KosRoutes.SETTINGS) {
                        SettingsScreen(
                            uiState = uiState,
                            onNavigateToMonthlyBudget = {
                                navController.navigate(KosRoutes.MONTHLY_BUDGET)
                            },
                            onNavigateToMandatory = {
                                navController.navigate(KosRoutes.MANDATORY_EXPENSES)
                            },
                            onResetAllData = viewModel::resetAllData,
                        )
                    }

                    composable(KosRoutes.MONTHLY_BUDGET) {
                        MonthlyBudgetScreen(
                            existingBudget = uiState.budget,
                            onSave = { amount, endDateMillis ->
                                viewModel.saveMonthlyBudget(amount, endDateMillis)
                                navController.popBackStack()
                            },
                            onBackClick = { navController.popBackStack() },
                        )
                    }

                    composable(KosRoutes.MANDATORY_EXPENSES) {
                        MandatoryExpensesScreen(
                            mandatoryExpenses = uiState.mandatoryExpenses,
                            onSaveAll = { items ->
                                viewModel.saveMandatoryExpenses(items)
                                navController.popBackStack()
                            },
                            onAddCustomExpense = { name, amount, cat ->
                                viewModel.addMandatoryExpense(name, amount, cat)
                            },
                            onDeleteExpense = viewModel::deleteMandatoryExpense,
                            onBackClick = { navController.popBackStack() },
                        )
                    }

                    composable(KosRoutes.DAILY_EXPENSE) {
                        DailyExpenseScreen(
                            onSave = { name, amount, dateMillis, cat ->
                                viewModel.addDailyExpense(name, amount, dateMillis, cat)
                                navController.popBackStack()
                            },
                            onBackClick = { navController.popBackStack() },
                        )
                    }

                    composable(KosRoutes.ANALYTICS) {
                        AnalyticsScreen(
                            uiState = uiState,
                            onBackClick = { navController.popBackStack() },
                        )
                    }
                }
            }
        }
    }
}
