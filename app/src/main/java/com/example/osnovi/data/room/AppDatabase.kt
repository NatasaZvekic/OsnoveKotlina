package com.example.osnovi.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.osnovi.data.room.dao.BookDao
import com.example.osnovi.data.room.model.Book

@Database(
    entities = [Book::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao
}