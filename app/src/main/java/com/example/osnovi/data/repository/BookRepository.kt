package com.example.osnovi.data.repository

import com.example.osnovi.data.room.dao.BookDao
import com.example.osnovi.data.room.model.Book
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BookRepository @Inject constructor(
    val bookDao : BookDao
) {

    suspend fun insertBook(book : Book){
        bookDao.insertBook(book)
    }

    fun getAllBooks() : Flow<List<Book>> {
        return bookDao.getAllBooks()
    }
}