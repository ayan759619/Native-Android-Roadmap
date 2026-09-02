package com.example.employeehub.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDao {
    @Query("SELECT * FROM employees ORDER BY name")
    fun observeEmployees(): Flow<List<EmployeeEntity>>

    @Query("SELECT id FROM employees WHERE isFavorite = 1")
    suspend fun getFavoriteIds(): List<Int>

    @Query("SELECT * FROM employees WHERE id = :id LIMIT 1")
    suspend fun getEmployee(id: Int): EmployeeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<EmployeeEntity>)

    @Update
    suspend fun update(item: EmployeeEntity)

    @Delete
    suspend fun delete(item: EmployeeEntity)

    @Query("UPDATE employees SET isFavorite = NOT isFavorite WHERE id = :id")
    suspend fun toggleFavorite(id: Int)
}
