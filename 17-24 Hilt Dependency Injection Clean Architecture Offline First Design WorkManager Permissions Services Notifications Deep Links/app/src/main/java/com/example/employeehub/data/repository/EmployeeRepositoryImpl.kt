package com.example.employeehub.data.repository

import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.employeehub.data.local.EmployeeDao
import com.example.employeehub.data.mapper.toDomain
import com.example.employeehub.data.mapper.toEntity
import com.example.employeehub.data.remote.EmployeeApi
import com.example.employeehub.domain.Employee
import com.example.employeehub.domain.repository.EmployeeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EmployeeRepositoryImpl @Inject constructor(
    private val dao: EmployeeDao,
    private val api: EmployeeApi,
    private val prefs: SharedPreferences
) : EmployeeRepository {

    private val _lastSyncTime = MutableStateFlow(prefs.getLong("last_sync", 0L))

    override fun observeEmployees(): Flow<List<Employee>> =
        dao.observeEmployees().map { list -> list.map { it.toDomain() } }

    override suspend fun refresh(): Boolean {
        return try {
            val remote = api.getEmployees()
            val favoriteIds = dao.getFavoriteIds().toSet()
            
            val entities = remote.map { dto ->
                dto.toEntity().copy(isFavorite = favoriteIds.contains(dto.id))
            }
            
            dao.insertAll(entities)
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun getEmployee(id: Int): Employee? = dao.getEmployee(id)?.toDomain()

    override suspend fun toggleFavorite(id: Int) = dao.toggleFavorite(id)

    override fun observeLastSyncTime(): Flow<Long> = _lastSyncTime.asStateFlow()

    override suspend fun updateLastSyncTime(time: Long) {
        prefs.edit(commit = false) {
            putLong("last_sync", time)
        }
        _lastSyncTime.value = time
    }
}
