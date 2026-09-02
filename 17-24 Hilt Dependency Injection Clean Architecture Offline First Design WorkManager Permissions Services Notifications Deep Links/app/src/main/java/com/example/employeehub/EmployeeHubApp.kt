package com.example.employeehub

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.employeehub.navigation.AppNavGraph

@Composable
fun EmployeeHubApp() {
    val navController = rememberNavController()
    AppNavGraph(navController = navController)
}
