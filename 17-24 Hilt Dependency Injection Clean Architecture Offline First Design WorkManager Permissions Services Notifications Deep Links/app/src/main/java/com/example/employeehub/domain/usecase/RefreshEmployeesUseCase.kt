package com.example.employeehub.domain.usecase

import com.example.employeehub.domain.repository.EmployeeRepository
import javax.inject.Inject

class RefreshEmployeesUseCase @Inject constructor(
    private val repository: EmployeeRepository
) {
    suspend operator fun invoke(): Boolean {
        val success = repository.refresh()
        if (success) {
            repository.updateLastSyncTime(System.currentTimeMillis())
        }
        return success
    }
}
