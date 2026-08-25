package com.example.employeehub.data.repository

import android.content.Context
import com.example.employeehub.data.local.AppDatabase
import com.example.employeehub.data.local.toDomain
import com.example.employeehub.data.local.toEntity
import com.example.employeehub.data.remote.EmployeeApi
import com.example.employeehub.data.remote.toDomain
import com.example.employeehub.domain.Employee
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import java.net.SocketTimeoutException

sealed interface RepositoryError {
    data object NoInternet : RepositoryError
    data object Timeout : RepositoryError
    data class Http(val code: Int) : RepositoryError
    data class Unknown(val message: String) : RepositoryError
}

class EmployeeRepository(
    context: Context,
    private val api: EmployeeApi
) {
    private val dao = androidx.room.Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "employeehub.db"
    ).build().employeeDao()

    fun observeEmployees(): Flow<List<Employee>> =
        dao.observeEmployees().map { list -> list.map { it.toDomain() } }

    suspend fun refresh(): Result<Unit> {
        return try {
            val remote = api.getEmployees()
            dao.insertAll(remote.map { it.toDomain().toEntity() })
            Result.success(Unit)
        } catch (e: SocketTimeoutException) {
            Result.failure(NetworkException(RepositoryError.Timeout))
        } catch (e: IOException) {
            Result.failure(NetworkException(RepositoryError.NoInternet))
        } catch (e: retrofit2.HttpException) {
            Result.failure(NetworkException(RepositoryError.Http(e.code())))
        } catch (e: Exception) {
            Result.failure(NetworkException(RepositoryError.Unknown(e.message ?: "Unknown error")))
        }
    }

    suspend fun getEmployee(id: Int): Employee? = dao.getEmployee(id)?.toDomain()

    suspend fun toggleFavorite(id: Int) = dao.toggleFavorite(id)
}

class NetworkException(val error: RepositoryError) : Exception()
