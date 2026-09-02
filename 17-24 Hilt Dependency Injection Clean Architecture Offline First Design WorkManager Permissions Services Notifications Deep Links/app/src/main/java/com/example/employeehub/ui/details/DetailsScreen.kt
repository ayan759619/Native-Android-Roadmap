package com.example.employeehub.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.employeehub.domain.Employee

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    employeeId: Int,
    onBack: () -> Unit,
    vm: DetailsViewModel = hiltViewModel()
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(employeeId) {
        vm.loadEmployee(employeeId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Employee Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            when (val s = state) {
                DetailsUiState.Loading -> Text("Loading...")
                DetailsUiState.Error -> Text("Employee not found")
                is DetailsUiState.Success -> {
                    EmployeeInfo(s.employee)
                }
            }
        }
    }
}

@Composable
private fun EmployeeInfo(employee: Employee) {
    Text("Name: ${employee.name}", style = MaterialTheme.typography.headlineSmall)
    Text("Role: ${employee.role}")
    Text("Department: ${employee.department}")
    Text("Email: ${employee.email}")
}
