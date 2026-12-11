package com.example.osnovi.data.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.osnovi.data.room.model.Category
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category : Category)


    @Query("SELECT * FROM categories")
    fun getAllCategories() : Flow<List<Category>>

}