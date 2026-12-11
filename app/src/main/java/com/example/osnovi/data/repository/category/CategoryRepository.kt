package com.example.osnovi.data.repository.category

import com.example.osnovi.data.room.dao.CategoryDao
import com.example.osnovi.data.room.model.Category
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepository @Inject constructor(
    val categoryDao: CategoryDao
){

    fun getAllCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories()
    }

    suspend fun insertCategories(category : Category) {
        categoryDao.insertCategory(category)
    }
}