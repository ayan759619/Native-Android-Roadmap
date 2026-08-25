package com.example.employeehub

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.employeehub.navigation.AppNavGraph

@Composable
@Preview
fun EmployeeHubApp() {
    val navController = rememberNavController()
    AppNavGraph(navController)
}
