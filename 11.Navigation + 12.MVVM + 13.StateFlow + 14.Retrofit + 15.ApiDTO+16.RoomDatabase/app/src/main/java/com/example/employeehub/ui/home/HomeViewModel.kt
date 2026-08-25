package com.example.employeehub.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.employeehub.data.repository.EmployeeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: EmployeeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val search = MutableStateFlow("")
    val searchQuery: StateFlow<String> = search.asStateFlow()

    init {
        observeData()
        refresh()
    }

    private fun observeData() {
        viewModelScope.launch {
            combine(repository.observeEmployees(), search) { employees, query ->
                val trimmedQuery = query.trim()
                if (trimmedQuery.isEmpty()) employees
                else employees.filter {
                    it.name.contains(trimmedQuery, true) ||
                    it.email.contains(trimmedQuery, true) ||
                    it.department.contains(trimmedQuery, true)
                }
            }.collect { filtered ->
                _uiState.value = if (filtered.isEmpty()) HomeUiState.Empty
                else HomeUiState.Success(filtered)
            }
        }
    }

    fun setSearch(value: String) {
        search.value = value
    }

    fun refresh() {
        viewModelScope.launch {
            val result = repository.refresh()
            if (result.isFailure) {
                // If Room has cached data, the observer can still show it.
                if (_uiState.value is HomeUiState.Loading) {
                    _uiState.value = HomeUiState.Error(
                        result.exceptionOrNull()?.message ?: "Unable to load employees"
                    )
                }
            }
        }
    }

    fun toggleFavorite(id: Int) {
        viewModelScope.launch {
            repository.toggleFavorite(id)
        }
    }

    companion object {
        fun factory(repository: EmployeeRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    HomeViewModel(repository) as T
            }
    }
}
