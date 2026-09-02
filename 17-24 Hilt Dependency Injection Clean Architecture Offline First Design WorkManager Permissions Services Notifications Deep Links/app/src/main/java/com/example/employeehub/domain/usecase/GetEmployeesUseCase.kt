package com.example.employeehub.domain.usecase

import com.example.employeehub.domain.Employee
import com.example.employeehub.domain.repository.EmployeeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetEmployeesUseCase @Inject constructor(
    private val repository: EmployeeRepository
) {
    operator fun invoke(query: String = ""): Flow<List<Employee>> {
        return repository.observeEmployees().map { employees ->
            if (query.isBlank()) employees
            else employees.filter {
                it.name.contains(query, ignoreCase = true) ||
                it.email.contains(query, ignoreCase = true) ||
                it.department.contains(query, ignoreCase = true)
            }
        }
    }
}
