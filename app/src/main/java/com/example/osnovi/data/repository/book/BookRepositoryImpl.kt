package com.example.osnovi.data.repository.book

import com.example.osnovi.data.room.dao.BookDao
import com.example.osnovi.data.room.model.Book
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor(
    val bookDao : BookDao
) : BookRepository{

    override suspend fun insertBook(book : Book){
        bookDao.insertBook(book)
    }

    override fun searchBooksByTitle(query: String): Flow<List<Book>> {
        return bookDao.searchBooksByTitle(query)
    }

    override fun getAllBooks() : Flow<List<Book>> {
        return bookDao.getAllBooks()
    }
}