package com.example.osnovi.domain.usecases.category

import com.example.osnovi.data.repository.category.CategoryRepository
import com.example.osnovi.data.room.model.Category
import javax.inject.Inject

class InsertCategoryUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    suspend  fun invoke(category : Category) {
        repository.insertCategories(category)
    }
}