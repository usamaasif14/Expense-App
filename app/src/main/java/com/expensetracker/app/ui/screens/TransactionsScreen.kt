package com.expensetracker.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.expensetracker.app.data.model.Transaction
import com.expensetracker.app.data.model.TransactionType
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionsScreen(
    transactions: List<Transaction>,
    onTransactionClick: (Transaction) -> Unit,
    onDeleteTransaction: (Transaction) -> Unit,
    modifier: Modifier = Modifier
) {
    var filterType by remember { mutableStateOf<TransactionType?>(null) }
    
    val filteredTransactions = when (filterType) {
        null -> transactions
        else -> transactions.filter { it.type == filterType }
    }
    
    val groupedTransactions = filteredTransactions.groupBy { transaction ->
        val calendar = Calendar.getInstance()
        calendar.time = transaction.date
        SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(calendar.time)
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        // Filter Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = filterType == null,
                onClick = { filterType = null },
                label = { Text("All") },
                leadingIcon = {
                    Icon(Icons.Default.List, "All", modifier = Modifier.size(18.dp))
                }
            )
            FilterChip(
                selected = filterType == TransactionType.INCOME,
                onClick = { filterType = TransactionType.INCOME },
                label = { Text("Income") },
                leadingIcon = {
                    Icon(Icons.Default.TrendingUp, "Income", modifier = Modifier.size(18.dp))
                }
            )
            FilterChip(
                selected = filterType == TransactionType.EXPENSE,
                onClick = { filterType = TransactionType.EXPENSE },
                label = { Text("Expense") },
                leadingIcon = {
                    Icon(Icons.Default.TrendingDown, "Expense", modifier = Modifier.size(18.dp))
                }
            )
        }

        if (filteredTransactions.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                EmptyState()
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                groupedTransactions.forEach { (month, monthTransactions) ->
                    item {
                        Text(
                            text = month,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                    
                    items(
                        items = monthTransactions,
                        key = { it.id }
                    ) { transaction ->
                        SwipeToDeleteTransactionItem(
                            transaction = transaction,
                            onClick = { onTransactionClick(transaction) },
                            onDelete = { onDeleteTransaction(transaction) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeToDeleteTransactionItem(
    transaction: Transaction,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Transaction") },
            text = { Text("Are you sure you want to delete this transaction?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete()
                        showDeleteDialog = false
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TransactionItem(
                transaction = transaction,
                onClick = onClick,
                modifier = Modifier.weight(1f)
            )
            
            IconButton(
                onClick = { showDeleteDialog = true }
            ) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
