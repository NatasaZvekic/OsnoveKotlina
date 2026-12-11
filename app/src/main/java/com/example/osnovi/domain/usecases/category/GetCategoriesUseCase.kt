package com.example.osnovi.domain.usecases.category

import com.example.osnovi.data.repository.category.CategoryRepository
import com.example.osnovi.data.room.model.Category
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    fun invoke(): Flow<List<Category>> {
        return repository.getAllCategories()
    }
}