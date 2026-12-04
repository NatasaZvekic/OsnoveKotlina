package com.example.osnovi.domain.usecases.books

import com.example.osnovi.data.repository.BookRepository
import javax.inject.Inject
import com.example.osnovi.data.room.model.Book
import kotlinx.coroutines.flow.Flow

class GetAllBooksUseCase @Inject constructor(
    private val booksRepository: BookRepository
) {

    fun getAllBooks() : Flow<List<Book>>{
        return booksRepository.getAllBooks()
    }
}