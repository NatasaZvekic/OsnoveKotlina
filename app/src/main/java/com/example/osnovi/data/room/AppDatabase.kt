package com.example.osnovi.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.osnovi.data.room.dao.BookDao
import com.example.osnovi.data.room.dao.CategoryDao
import com.example.osnovi.data.room.model.Book
import com.example.osnovi.data.room.model.Category

@Database(
    entities = [
        Book::class,
        Category::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao

    abstract fun categoryDao () : CategoryDao
}