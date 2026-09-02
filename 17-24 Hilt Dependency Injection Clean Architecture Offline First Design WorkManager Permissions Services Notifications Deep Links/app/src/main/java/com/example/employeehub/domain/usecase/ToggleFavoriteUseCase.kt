package com.example.employeehub.domain.usecase

import com.example.employeehub.domain.repository.EmployeeRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: EmployeeRepository
) {
    suspend operator fun invoke(id: Int) {
        repository.toggleFavorite(id)
    }
}
