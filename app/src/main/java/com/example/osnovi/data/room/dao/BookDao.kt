package com.example.osnovi.data.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.osnovi.data.room.model.Book
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(book : Book)

    @Query("SELECT * FROM books")
    fun getAllBooks() : Flow<List<Book>>

    @Query("SELECT * from books where title LIKE '%' || :query || '%'")
    fun searchBooksByTitle(query : String) : Flow<List<Book>>

}