package com.expensetracker.app.data.repository

import com.expensetracker.app.data.local.CategoryTotal
import com.expensetracker.app.data.local.TransactionDao
import com.expensetracker.app.data.model.Transaction
import com.expensetracker.app.data.model.TransactionType
import kotlinx.coroutines.flow.Flow

class TransactionRepository(private val transactionDao: TransactionDao) {
    
    fun getAllTransactions(): Flow<List<Transaction>> = 
        transactionDao.getAllTransactions()

    fun getTransactionsByType(type: TransactionType): Flow<List<Transaction>> =
        transactionDao.getTransactionsByType(type)

    fun getTotalIncome(): Flow<Double?> =
        transactionDao.getTotalIncome()

    fun getTotalExpense(): Flow<Double?> =
        transactionDao.getTotalExpense()

    fun getTransactionsByDateRange(startDate: Long, endDate: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsByDateRange(startDate, endDate)

    fun getCategoryTotals(type: TransactionType): Flow<List<CategoryTotal>> =
        transactionDao.getCategoryTotals(type)

    suspend fun insertTransaction(transaction: Transaction): Long =
        transactionDao.insertTransaction(transaction)

    suspend fun updateTransaction(transaction: Transaction) =
        transactionDao.updateTransaction(transaction)

    suspend fun deleteTransaction(transaction: Transaction) =
        transactionDao.deleteTransaction(transaction)

    suspend fun getTransactionById(id: Long): Transaction? =
        transactionDao.getTransactionById(id)
}
