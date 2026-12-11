package com.example.osnovi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.osnovi.data.model.State
import com.example.osnovi.data.room.model.Book
import com.example.osnovi.domain.usecases.books.GetAllBooksUseCase
import com.example.osnovi.domain.usecases.books.InsertBookUseCase
import com.example.osnovi.domain.usecases.books.SearchBooksByTitleUseCase
import com.example.osnovi.presentation.model.UserUI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BooksViewModel @Inject constructor(
    private val insertBookUseCase: InsertBookUseCase,
    private val getAllBooksUseCase: GetAllBooksUseCase,
    private val searchBooksByTitleUseCase: SearchBooksByTitleUseCase
): ViewModel(){
    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books = _books.asStateFlow()
    private var searchJob : Job? = null

    fun insertBook(book : Book){
        viewModelScope.launch(Dispatchers.IO) {
            insertBookUseCase.insertBook(book)
        }
    }

    fun getAllBooks(){
        viewModelScope.launch(Dispatchers.IO) {
           getAllBooksUseCase.getAllBooks().collect { books ->
               _books.value = books
           }
        }
    }

    fun searchBook(query : String){
        searchJob?.cancel()

        searchJob = viewModelScope.launch(Dispatchers.IO) {
           searchBooksByTitleUseCase.searchBooksByTitle(query).collect {  books ->
               _books.value = books
           }
        }
    }
}