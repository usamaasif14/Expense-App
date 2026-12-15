package com.expensetracker.app.ui.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.vector.ImageVector

data class Category(
    val name: String,
    val icon: ImageVector
)

object CategoryData {
    val expenseCategories = listOf(
        Category("Food & Dining", Icons.Default.Restaurant),
        Category("Shopping", Icons.Default.ShoppingCart),
        Category("Transportation", Icons.Default.DirectionsCar),
        Category("Entertainment", Icons.Default.Movie),
        Category("Bills & Utilities", Icons.Default.Receipt),
        Category("Healthcare", Icons.Default.LocalHospital),
        Category("Education", Icons.Default.School),
        Category("Travel", Icons.Default.Flight),
        Category("Personal Care", Icons.Default.Face),
        Category("Other", Icons.Default.MoreHoriz)
    )

    val incomeCategories = listOf(
        Category("Salary", Icons.Default.Work),
        Category("Business", Icons.Default.Business),
        Category("Investment", Icons.Default.TrendingUp),
        Category("Freelance", Icons.Default.Star),
        Category("Gift", Icons.Default.Favorite),
        Category("Other", Icons.Default.MoreHoriz)
    )

    val iconOptions = listOf(
        "Category" to Icons.Default.Category,
        "Restaurant" to Icons.Default.Restaurant,
        "Shopping" to Icons.Default.ShoppingCart,
        "Car" to Icons.Default.DirectionsCar,
        "Movie" to Icons.Default.Movie,
        "Receipt" to Icons.Default.Receipt,
        "Hospital" to Icons.Default.LocalHospital,
        "School" to Icons.Default.School,
        "Flight" to Icons.Default.Flight,
        "Face" to Icons.Default.Face,
        "Work" to Icons.Default.Work,
        "Business" to Icons.Default.Business,
        "TrendingUp" to Icons.Default.TrendingUp,
        "Money" to Icons.Default.Money,
        "Favorite" to Icons.Default.Favorite,
        "Home" to Icons.Default.Home,
        "Phone" to Icons.Default.Phone,
        "Star" to Icons.Default.Star,
        "Build" to Icons.Default.Build,
        "Add" to Icons.Default.Add
    )

    fun getIconForCategory(categoryName: String): ImageVector {
        val allCategories = expenseCategories + incomeCategories
        return allCategories.find { it.name == categoryName }?.icon
            ?: getIconByName(categoryName)
    }

    fun getIconByName(iconName: String): ImageVector {
        return iconOptions.find { it.first == iconName }?.second ?: Icons.Default.Category
    }
}