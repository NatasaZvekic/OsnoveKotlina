package com.example.osnovi.data.repository.book

import com.example.osnovi.data.room.model.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {

    fun getAllBooks() : Flow<List<Book>>

    suspend fun insertBook(book : Book)

    fun searchBooksByTitle(query : String) : Flow<List<Book>>


}