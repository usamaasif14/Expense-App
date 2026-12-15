package com.expensetracker.app.ui.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.filled.SportsBaseball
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
        Category("Freelance", Icons.Default.Laptop),
        Category("Gift", Icons.Default.CardGiftcard),
        Category("Other", Icons.Default.MoreHoriz)
    )

    fun getIconForCategory(categoryName: String): ImageVector {
        val allCategories = expenseCategories + incomeCategories
        return allCategories.find { it.name == categoryName }?.icon 
            ?: getIconByName(categoryName)
    }

    private fun getIconByName(iconName: String): ImageVector {
        return when (iconName) {
            "Restaurant" -> Icons.Default.Restaurant
            "Shopping" -> Icons.Default.ShoppingCart
            "Car" -> Icons.Default.DirectionsCar
            "Movie" -> Icons.Default.Movie
            "Receipt" -> Icons.Default.Receipt
            "Hospital" -> Icons.Default.LocalHospital
            "School" -> Icons.Default.School
            "Flight" -> Icons.Default.Flight
            "Face" -> Icons.Default.Face
            "Work" -> Icons.Default.Work
            "Business" -> Icons.Default.Business
            "TrendingUp" -> Icons.Default.TrendingUp
            "Laptop" -> Icons.Default.Laptop
            "Gift" -> Icons.Default.CardGiftcard
            "Home" -> Icons.Default.Home
            "Phone" -> Icons.Default.Phone
            "Sports" -> Icons.Default.SportsBaseball
            "Pets" -> Icons.Default.Pets
            "Build" -> Icons.Default.Build
            else -> Icons.Default.Category
        }
    }
}
