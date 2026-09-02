package com.example.employeehub.ui.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.employeehub.domain.repository.EmployeeRepository
import com.example.employeehub.domain.Employee
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface DetailsUiState {
    data object Loading : DetailsUiState
    data class Success(val employee: Employee) : DetailsUiState
    data object Error : DetailsUiState
}

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: EmployeeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
    val uiState = _uiState.asStateFlow()

    fun loadEmployee(id: Int) {
        viewModelScope.launch {
            _uiState.value = DetailsUiState.Loading
            val employee = repository.getEmployee(id)
            _uiState.value = if (employee != null) {
                DetailsUiState.Success(employee)
            } else {
                DetailsUiState.Error
            }
        }
    }
}
