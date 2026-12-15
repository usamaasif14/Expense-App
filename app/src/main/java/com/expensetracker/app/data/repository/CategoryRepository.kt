package com.expensetracker.app.data.repository

import com.expensetracker.app.data.local.CategoryDao
import com.expensetracker.app.data.model.CategoryEntity
import com.expensetracker.app.data.model.TransactionType
import kotlinx.coroutines.flow.Flow

class CategoryRepository(private val categoryDao: CategoryDao) {
    
    fun getAllCategories(): Flow<List<CategoryEntity>> = 
        categoryDao.getAllCategories()

    fun getCategoriesByType(type: TransactionType): Flow<List<CategoryEntity>> =
        categoryDao.getCategoriesByType(type)

    suspend fun insertCategory(category: CategoryEntity): Long =
        categoryDao.insertCategory(category)

    suspend fun deleteCategory(category: CategoryEntity) =
        categoryDao.deleteCategory(category)

    suspend fun getCategoryByNameAndType(name: String, type: TransactionType): CategoryEntity? =
        categoryDao.getCategoryByNameAndType(name, type)
}
