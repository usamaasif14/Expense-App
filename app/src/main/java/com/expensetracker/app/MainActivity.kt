package com.expensetracker.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.expensetracker.app.data.local.AppDatabase
import com.expensetracker.app.data.repository.CategoryRepository
import com.expensetracker.app.data.repository.TransactionRepository
import com.expensetracker.app.ui.navigation.NavigationItem
import com.expensetracker.app.ui.screens.*
import com.expensetracker.app.ui.theme.ExpenseTrackerTheme
import com.expensetracker.app.ui.viewmodel.TransactionViewModel
import com.expensetracker.app.ui.viewmodel.ViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val database = AppDatabase.getDatabase(applicationContext)
        val transactionRepository = TransactionRepository(database.transactionDao())
        val categoryRepository = CategoryRepository(database.categoryDao())
        val viewModelFactory = ViewModelFactory(transactionRepository, categoryRepository)
        
        setContent {
            ExpenseTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: TransactionViewModel = viewModel(factory = viewModelFactory)
                    ExpenseTrackerApp(viewModel = viewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseTrackerApp(
    viewModel: TransactionViewModel
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarScreens = listOf(
        NavigationItem.Home,
        NavigationItem.Transactions,
        NavigationItem.Statistics,
        NavigationItem.Settings
    )

    Scaffold(
        bottomBar = {
            if (currentRoute in bottomBarScreens.map { it.route }) {
                NavigationBar {
                    bottomBarScreens.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(NavigationItem.Home.route) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavigationGraph(
            navController = navController,
            viewModel = viewModel,
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Composable
fun NavigationGraph(
    navController: NavHostController,
    viewModel: TransactionViewModel,
    modifier: Modifier = Modifier
) {
    val allTransactions by viewModel.allTransactions.collectAsState()
    val balance by viewModel.balance.collectAsState()
    val totalIncome by viewModel.totalIncome.collectAsState()
    val totalExpense by viewModel.totalExpense.collectAsState()
    val customCategories by viewModel.allCategories.collectAsState()
    val selectedTransaction by viewModel.selectedTransaction.collectAsState()
    
    val incomeCategoryTotals by viewModel.getCategoryTotals(
        com.expensetracker.app.data.model.TransactionType.INCOME
    ).collectAsState()
    
    val expenseCategoryTotals by viewModel.getCategoryTotals(
        com.expensetracker.app.data.model.TransactionType.EXPENSE
    ).collectAsState()

    NavHost(
        navController = navController,
        startDestination = NavigationItem.Home.route,
        modifier = modifier
    ) {
        composable(NavigationItem.Home.route) {
            HomeScreen(
                balance = balance,
                totalIncome = totalIncome,
                totalExpense = totalExpense,
                recentTransactions = allTransactions,
                onAddTransaction = {
                    viewModel.selectTransaction(null)
                    navController.navigate(NavigationItem.AddTransaction.route)
                },
                onTransactionClick = { transaction ->
                    viewModel.selectTransaction(transaction)
                    navController.navigate(NavigationItem.AddTransaction.route)
                }
            )
        }

        composable(NavigationItem.Transactions.route) {
            TransactionsScreen(
                transactions = allTransactions,
                onTransactionClick = { transaction ->
                    viewModel.selectTransaction(transaction)
                    navController.navigate(NavigationItem.AddTransaction.route)
                },
                onDeleteTransaction = { transaction ->
                    viewModel.deleteTransaction(transaction)
                }
            )
        }

        composable(NavigationItem.Statistics.route) {
            StatisticsScreen(
                totalIncome = totalIncome,
                totalExpense = totalExpense,
                incomeCategoryTotals = incomeCategoryTotals,
                expenseCategoryTotals = expenseCategoryTotals
            )
        }

        composable(NavigationItem.Settings.route) {
            SettingsScreen(
                customCategories = customCategories,
                onDeleteCategory = { category ->
                    viewModel.deleteCategory(category)
                }
            )
        }

        composable(NavigationItem.AddTransaction.route) {
            AddTransactionScreen(
                customCategories = customCategories,
                initialTransaction = selectedTransaction,
                onSave = { transaction ->
                    if (transaction.id == 0L) {
                        viewModel.insertTransaction(transaction)
                    } else {
                        viewModel.updateTransaction(transaction)
                    }
                    viewModel.selectTransaction(null)
                    navController.popBackStack()
                },
                onCancel = {
                    viewModel.selectTransaction(null)
                    navController.popBackStack()
                },
                onAddCategory = { category ->
                    viewModel.addCategory(category)
                }
            )
        }
    }
}
