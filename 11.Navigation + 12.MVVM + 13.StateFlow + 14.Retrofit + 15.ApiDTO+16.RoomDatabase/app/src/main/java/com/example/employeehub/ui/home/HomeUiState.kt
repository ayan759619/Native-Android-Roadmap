package com.example.employeehub.ui.home

import com.example.employeehub.domain.Employee

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val employees: List<Employee>) : HomeUiState
    data object Empty : HomeUiState
    data class Error(val message: String) : HomeUiState
}
