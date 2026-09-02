package com.example.employeehub.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.employeehub.domain.Employee
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.platform.LocalContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onEmployeeClick: (Int) -> Unit,
    onLogout: () -> Unit,
    vm: HomeViewModel = hiltViewModel()
) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val searchQuery by vm.searchQuery.collectAsStateWithLifecycle()
    val lastSyncTime by vm.lastSyncTime.collectAsStateWithLifecycle()

    HomeScreenContent(
        state = state,
        searchQuery = searchQuery,
        lastSyncTime = lastSyncTime,
        onEmployeeClick = onEmployeeClick,
        onLogout = onLogout,
        onRefresh = vm::refresh,
        onSearch = vm::setSearch,
        onFavorite = vm::toggleFavorite
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenContent(
    state: HomeUiState,
    searchQuery: String,
    lastSyncTime: Long,
    onEmployeeClick: (Int) -> Unit,
    onLogout: () -> Unit,
    onRefresh: () -> Unit,
    onSearch: (String) -> Unit,
    onFavorite: (Int) -> Unit
) {
    val context = LocalContext.current
    val permissionLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) {
            // Logic for denial, e.g. show snackbar
        }
    }

    androidx.compose.runtime.LaunchedEffect(Unit) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Employees") },
                actions = {
                    IconButton(onClick = onRefresh) {
                        Icon(Icons.Default.Refresh, "Refresh")
                    }
                    IconButton(onClick = onLogout) {
                        Icon(Icons.Default.Logout, "Logout")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            if (lastSyncTime > 0) {
                val format = androidx.compose.runtime.remember {
                    SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                }
                Text(
                    text = "Last synced: ${format.format(Date(lastSyncTime))}",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearch,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Search") },
                singleLine = true
            )

            when (val s = state) {
                HomeUiState.Loading -> Text("Loading...", modifier = Modifier.padding(16.dp))
                HomeUiState.Empty -> Text("No employees found", modifier = Modifier.padding(16.dp))
                is HomeUiState.Error -> Text(
                    "Error: ${s.message}",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp)
                )
                is HomeUiState.Success -> LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(s.employees, key = { it.id }) { employee ->
                        EmployeeCard(
                            employee = employee,
                            onClick = { onEmployeeClick(employee.id) },
                            onFavorite = { onFavorite(employee.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmployeeCard(
    employee: Employee,
    onClick: () -> Unit,
    onFavorite: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(employee.name, style = MaterialTheme.typography.titleMedium)
            Text(employee.role)
            Text(employee.department)
            Text(employee.email)

            IconButton(onClick = onFavorite) {
                Icon(
                    if (employee.isFavorite) Icons.Default.Favorite
                    else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite"
                )
            }
        }
    }
}

@Preview
@Composable
private fun EmployeeCardPreview() {
    EmployeeCard(
        employee = Employee(
            id = 1,
            name = "John Doe",
            email = "john.doe@example.com",
            department = "Engineering",
            role = "Senior Software Engineer",
            isFavorite = true
        ),
        onClick = {},
        onFavorite = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    HomeScreenContent(
        state = HomeUiState.Success(
            employees = listOf(
                Employee(
                    id = 1,
                    name = "John Doe",
                    email = "john.doe@example.com",
                    department = "Engineering",
                    role = "Senior Software Engineer",
                    isFavorite = true
                ),
                Employee(
                    id = 2,
                    name = "Jane Smith",
                    email = "jane.smith@example.com",
                    department = "Design",
                    role = "UI/UX Designer",
                    isFavorite = false
                )
            )
        ),
        searchQuery = "",
        lastSyncTime = System.currentTimeMillis(),
        onEmployeeClick = {},
        onLogout = {},
        onRefresh = {},
        onSearch = {},
        onFavorite = {}
    )
}

