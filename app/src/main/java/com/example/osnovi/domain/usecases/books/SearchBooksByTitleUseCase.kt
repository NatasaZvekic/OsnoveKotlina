package com.example.osnovi.domain.usecases.books

import com.example.osnovi.data.repository.book.BookRepository
import com.example.osnovi.data.room.model.Book
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchBooksByTitleUseCase @Inject constructor(
    private val booksRepository: BookRepository
) {

    fun searchBooksByTitle(query : String) : Flow<List<Book>>{
        return booksRepository.searchBooksByTitle(query)
    }
}