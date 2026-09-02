package com.example.employeehub.ui.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.employeehub.domain.usecase.GetEmployeesUseCase
import com.example.employeehub.domain.usecase.RefreshEmployeesUseCase
import com.example.employeehub.domain.usecase.ToggleFavoriteUseCase
import com.example.employeehub.domain.repository.EmployeeRepository
import com.example.employeehub.data.worker.SyncWorker
import androidx.work.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import com.example.employeehub.ui.home.HomeUiState

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getEmployeesUseCase: GetEmployeesUseCase,
    private val refreshEmployeesUseCase: RefreshEmployeesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val repository: EmployeeRepository,
    @dagger.hilt.android.qualifiers.ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val search = MutableStateFlow("")
    val searchQuery: StateFlow<String> = search.asStateFlow()

    val lastSyncTime: StateFlow<Long> = repository.observeLastSyncTime()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    init {
        observeData()
        scheduleSync()
        refresh()
    }

    private fun observeData() {
        viewModelScope.launch {
            search.collect { query ->
                getEmployeesUseCase(query).collect { filtered ->
                    _uiState.value = if (filtered.isEmpty()) HomeUiState.Empty
                    else HomeUiState.Success(filtered)
                }
            }
        }
    }

    private fun scheduleSync() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val syncRequest = PeriodicWorkRequestBuilder<SyncWorker>(
            1, TimeUnit.HOURS
        ).setConstraints(constraints).build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "SyncWorker",
            ExistingPeriodicWorkPolicy.KEEP,
            syncRequest
        )
    }

    fun setSearch(value: String) {
        search.value = value
    }

    fun refresh() {
        viewModelScope.launch {
            val success = refreshEmployeesUseCase()
            if (!success) {
                if (_uiState.value is HomeUiState.Loading) {
                    _uiState.value = HomeUiState.Error("Unable to load employees")
                }
            }
        }
    }

    fun toggleFavorite(id: Int) {
        viewModelScope.launch {
            toggleFavoriteUseCase(id)
        }
    }
}
