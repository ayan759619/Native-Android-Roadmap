package com.example.employeehub.domain.repository

import com.example.employeehub.domain.Employee
import kotlinx.coroutines.flow.Flow

interface EmployeeRepository {
    fun observeEmployees(): Flow<List<Employee>>
    suspend fun refresh(): Boolean
    suspend fun getEmployee(id: Int): Employee?
    suspend fun toggleFavorite(id: Int)
    fun observeLastSyncTime(): Flow<Long>
    suspend fun updateLastSyncTime(time: Long)
}
