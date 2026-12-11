package com.example.osnovi.domain.usecases.books

import com.example.osnovi.data.repository.book.BookRepositoryImpl
import com.example.osnovi.data.room.model.Book
import com.example.osnovi.domain.extensions.checkIfYearGreaterThan2000
import javax.inject.Inject

class InsertBookUseCase @Inject constructor(
    private val booksRepository: BookRepositoryImpl
) {

    suspend fun insertBook(book : Book){
        if(book.checkIfYearGreaterThan2000()){
            //...
        }
        booksRepository.insertBook(book)
    }
}