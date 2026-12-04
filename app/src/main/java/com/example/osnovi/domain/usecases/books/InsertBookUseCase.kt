package com.example.osnovi.domain.usecases.books

import com.example.osnovi.data.repository.BookRepository
import com.example.osnovi.data.room.model.Book
import javax.inject.Inject

class InsertBookUseCase @Inject constructor(
    private val booksRepository: BookRepository
) {

    suspend fun insertBook(book : Book){
        booksRepository.insertBook(book)
    }
}