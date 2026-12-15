package com.expensetracker.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.expensetracker.app.data.local.CategoryTotal
import com.expensetracker.app.data.model.TransactionType
import com.expensetracker.app.ui.theme.CategoryColors
import com.expensetracker.app.ui.theme.ExpenseRed
import com.expensetracker.app.ui.theme.IncomeGreen
import com.expensetracker.app.ui.utils.CategoryData
import com.expensetracker.app.ui.utils.pakistaniRupeeFormat
import java.text.NumberFormat
import java.util.*

@Composable
fun StatisticsScreen(
    totalIncome: Double,
    totalExpense: Double,
    incomeCategoryTotals: List<CategoryTotal>,
    expenseCategoryTotals: List<CategoryTotal>,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(0) }
    val currencyFormat = pakistaniRupeeFormat()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Summary Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SummaryCard(
                title = "Total Income",
                amount = totalIncome,
                currencyFormat = currencyFormat,
                icon = Icons.Default.TrendingUp,
                color = IncomeGreen,
                modifier = Modifier.weight(1f)
            )
            
            SummaryCard(
                title = "Total Expense",
                amount = totalExpense,
                currencyFormat = currencyFormat,
                icon = Icons.Default.TrendingDown,
                color = ExpenseRed,
                modifier = Modifier.weight(1f)
            )
        }

        // Tabs
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Income by Category") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Expense by Category") }
            )
        }

        // Category Breakdown
        when (selectedTab) {
            0 -> CategoryBreakdown(
                categoryTotals = incomeCategoryTotals,
                total = totalIncome,
                color = IncomeGreen,
                currencyFormat = currencyFormat
            )
            1 -> CategoryBreakdown(
                categoryTotals = expenseCategoryTotals,
                total = totalExpense,
                color = ExpenseRed,
                currencyFormat = currencyFormat
            )
        }
    }
}

@Composable
fun CategoryBreakdown(
    categoryTotals: List<CategoryTotal>,
    total: Double,
    color: Color,
    currencyFormat: NumberFormat,
    modifier: Modifier = Modifier
) {
    if (categoryTotals.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.PieChart,
                    contentDescription = "No data",
                    modifier = Modifier.size(64.dp),
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "No data available",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categoryTotals) { categoryTotal ->
                val percentage = if (total > 0) (categoryTotal.total / total) * 100 else 0.0
                
                CategoryCard(
                    category = categoryTotal.category,
                    amount = categoryTotal.total,
                    percentage = percentage,
                    color = color,
                    currencyFormat = currencyFormat
                )
            }
        }
    }
}

@Composable
fun CategoryCard(
    category: String,
    amount: Double,
    percentage: Double,
    color: Color,
    currencyFormat: NumberFormat,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(color.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = CategoryData.getIconForCategory(category),
                            contentDescription = category,
                            tint = color
                        )
                    }
                    
                    Column {
                        Text(
                            text = category,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "${String.format("%.1f", percentage)}%",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
                
                Text(
                    text = currencyFormat.format(amount),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            LinearProgressIndicator(
                progress = (percentage / 100).toFloat(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = color,
                trackColor = color.copy(alpha = 0.2f)
            )
        }
    }
}
