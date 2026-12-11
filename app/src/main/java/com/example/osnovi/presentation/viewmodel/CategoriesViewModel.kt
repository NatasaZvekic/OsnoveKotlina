package com.example.osnovi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.osnovi.data.room.model.Category
import com.example.osnovi.domain.usecases.category.GetCategoriesUseCase
import com.example.osnovi.domain.usecases.category.InsertCategoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoriesViewModel @Inject constructor(
    private val insertCategoryUseCase: InsertCategoryUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel(){

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    fun getCategories(){
        viewModelScope.launch(Dispatchers.IO) {
            getCategoriesUseCase.invoke().collect { result ->
                _categories.value = result
            }
        }
    }

    fun insertCategory(category: Category){
        viewModelScope.launch(Dispatchers.IO) {
            insertCategoryUseCase.invoke(category)
        }
    }

}