package com.expensetracker.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class NavigationItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : NavigationItem("home", "Home", Icons.Default.Home)
    object Transactions : NavigationItem("transactions", "Transactions", Icons.Default.Receipt)
    object Statistics : NavigationItem("statistics", "Statistics", Icons.Default.PieChart)
    object Settings : NavigationItem("settings", "Settings", Icons.Default.Settings)
    object AddTransaction : NavigationItem("add_transaction", "Add Transaction", Icons.Default.Add)
}
