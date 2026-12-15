package com.expensetracker.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.expensetracker.app.data.model.CategoryEntity
import com.expensetracker.app.data.model.Transaction
import com.expensetracker.app.data.model.TransactionType
import com.expensetracker.app.ui.theme.ExpenseRed
import com.expensetracker.app.ui.theme.IncomeGreen
import com.expensetracker.app.ui.utils.CategoryData
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionScreen(
    customCategories: List<CategoryEntity>,
    onSave: (Transaction) -> Unit,
    onCancel: () -> Unit,
    onAddCategory: (CategoryEntity) -> Unit,
    initialTransaction: Transaction? = null,
    modifier: Modifier = Modifier
) {
    var selectedType by remember(initialTransaction?.id) {
        mutableStateOf(initialTransaction?.type ?: TransactionType.EXPENSE)
    }
    var amount by remember(initialTransaction?.id) {
        mutableStateOf(initialTransaction?.amount?.toString() ?: "")
    }
    var selectedCategory by remember(initialTransaction?.id) {
        mutableStateOf(initialTransaction?.category)
    }
    var description by remember(initialTransaction?.id) {
        mutableStateOf(initialTransaction?.description ?: "")
    }
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedDate by remember(initialTransaction?.id) {
        mutableStateOf(initialTransaction?.date ?: Date())
    }
    var showAddCategoryDialog by remember { mutableStateOf(false) }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedDate.toPickerMillis()
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { selectedDate = it.toLocalDate() }
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    val defaultCategories = if (selectedType == TransactionType.EXPENSE)
        CategoryData.expenseCategories
    else
        CategoryData.incomeCategories

    val userCategories = customCategories.filter { it.type == selectedType }
    
    val allCategoryNames = (defaultCategories.map { it.name } + userCategories.map { it.name }).distinct()

    if (showAddCategoryDialog) {
        AddCategoryDialog(
            transactionType = selectedType,
            onDismiss = { showAddCategoryDialog = false },
            onAddCategory = { categoryName, iconName ->
                onAddCategory(
                    CategoryEntity(
                        name = categoryName,
                        type = selectedType,
                        iconName = iconName,
                        isCustom = true
                    )
                )
                showAddCategoryDialog = false
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (initialTransaction == null) "Add Transaction" else "Edit Transaction") },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.Default.Close, "Close")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Type Selector
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                ) {
                    TransactionTypeButton(
                        text = "Expense",
                        icon = Icons.Default.TrendingDown,
                        isSelected = selectedType == TransactionType.EXPENSE,
                        color = ExpenseRed,
                        onClick = { 
                            selectedType = TransactionType.EXPENSE
                            selectedCategory = null
                        },
                        modifier = Modifier.weight(1f)
                    )
                    
                    TransactionTypeButton(
                        text = "Income",
                        icon = Icons.Default.TrendingUp,
                        isSelected = selectedType == TransactionType.INCOME,
                        color = IncomeGreen,
                        onClick = { 
                            selectedType = TransactionType.INCOME
                            selectedCategory = null
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Amount Input
            OutlinedTextField(
                value = amount,
                onValueChange = { 
                    if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                        amount = it
                    }
                },
                label = { Text("Amount (PKR)") },
                leadingIcon = {
                    Text("Rs", fontWeight = FontWeight.SemiBold)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            OutlinedButton(
                onClick = { showDatePicker = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.CalendarToday, contentDescription = "Choose transaction date")
                Spacer(modifier = Modifier.width(8.dp))
                Text("${SimpleDateFormat("EEE, MMM d, yyyy", Locale.getDefault()).format(selectedDate)}")
            }

            // Category Selection
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Category",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                
                TextButton(onClick = { showAddCategoryDialog = true }) {
                    Icon(Icons.Default.Add, "Add Category", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add New")
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.height(240.dp)
            ) {
                items(defaultCategories) { category ->
                    CategoryItem(
                        category = category.name,
                        icon = category.icon,
                        isSelected = selectedCategory == category.name,
                        color = if (selectedType == TransactionType.INCOME) IncomeGreen else ExpenseRed,
                        onClick = { selectedCategory = category.name }
                    )
                }
                
                items(userCategories) { category ->
                    CategoryItem(
                        category = category.name,
                        icon = CategoryData.getIconForCategory(category.iconName),
                        isSelected = selectedCategory == category.name,
                        color = if (selectedType == TransactionType.INCOME) IncomeGreen else ExpenseRed,
                        onClick = { selectedCategory = category.name }
                    )
                }
            }

            // Description
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description (Optional)") },
                leadingIcon = {
                    Icon(Icons.Default.Description, "Description")
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                maxLines = 3
            )

            Spacer(modifier = Modifier.weight(1f))

            // Save Button
            Button(
                onClick = {
                    val amountDouble = amount.toDoubleOrNull()
                    if (amountDouble != null && amountDouble > 0 && selectedCategory != null) {
                        val transaction = Transaction(
                            id = initialTransaction?.id ?: 0L,
                            amount = amountDouble,
                            type = selectedType,
                            category = selectedCategory!!,
                            description = description,
                            date = selectedDate,
                            createdAt = initialTransaction?.createdAt ?: Date()
                        )
                        onSave(transaction)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                enabled = amount.toDoubleOrNull() != null && 
                         amount.toDoubleOrNull()!! > 0 && 
                         selectedCategory != null
            ) {
                Icon(Icons.Default.Check, "Save")
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    if (initialTransaction == null) "Save Transaction" else "Save Changes",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

private fun Date.toPickerMillis(): Long {
    val localDate = Calendar.getInstance().apply { time = this@toPickerMillis }
    return Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
        clear()
        set(localDate.get(Calendar.YEAR), localDate.get(Calendar.MONTH), localDate.get(Calendar.DAY_OF_MONTH))
    }.timeInMillis
}

private fun Long.toLocalDate(): Date {
    val utcDate = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply { timeInMillis = this@toLocalDate }
    return Calendar.getInstance().apply {
        clear()
        set(utcDate.get(Calendar.YEAR), utcDate.get(Calendar.MONTH), utcDate.get(Calendar.DAY_OF_MONTH))
    }.time
}

@Composable
fun TransactionTypeButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (isSelected) color.copy(alpha = 0.15f)
                else Color.Transparent
            )
            .clickable(onClick = onClick)
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                tint = if (isSelected) color else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) color else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCategoryDialog(
    transactionType: TransactionType,
    onDismiss: () -> Unit,
    onAddCategory: (String, String) -> Unit
) {
    var categoryName by remember { mutableStateOf("") }
    var selectedIcon by remember { mutableStateOf("Category") }

    val availableIcons = CategoryData.iconOptions

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Custom Category") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = categoryName,
                    onValueChange = { categoryName = it },
                    label = { Text("Category Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Select Icon",
                    style = MaterialTheme.typography.labelLarge
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(5),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.height(200.dp)
                ) {
                    items(availableIcons.size) { index ->
                        val (iconName, icon) = availableIcons[index]
                        IconButton(
                            onClick = { selectedIcon = iconName },
                            modifier = Modifier
                                .size(48.dp)
                                .background(
                                    if (selectedIcon == iconName)
                                        MaterialTheme.colorScheme.primaryContainer
                                    else
                                        Color.Transparent,
                                    RoundedCornerShape(8.dp)
                                )
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = iconName,
                                tint = if (selectedIcon == iconName)
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (categoryName.isNotBlank()) {
                        onAddCategory(categoryName.trim(), selectedIcon)
                    }
                },
                enabled = categoryName.isNotBlank()
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryItem(
    category: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.aspectRatio(1f),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected)
                color.copy(alpha = 0.15f)
            else
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        ),
        border = if (isSelected)
            androidx.compose.foundation.BorderStroke(2.dp, color)
        else
            null
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = category,
                modifier = Modifier.size(32.dp),
                tint = if (isSelected) color else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = category,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) color else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                maxLines = 2
            )
        }
    }
}
