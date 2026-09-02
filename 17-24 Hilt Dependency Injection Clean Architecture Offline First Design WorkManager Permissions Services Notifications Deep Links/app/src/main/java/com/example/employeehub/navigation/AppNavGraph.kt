package com.example.employeehub.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.example.employeehub.ui.details.DetailsScreen
import com.example.employeehub.ui.home.HomeScreen
import com.example.employeehub.ui.login.LoginScreen

@Composable
@Preview
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.LOGIN
    ) {
        composable(AppRoutes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(AppRoutes.HOME) {
                        popUpTo(AppRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(AppRoutes.HOME) {
            HomeScreen(
                onEmployeeClick = { id ->
                    navController.navigate(AppRoutes.details(id))
                },
                onLogout = {
                    navController.navigate(AppRoutes.LOGIN) {
                        popUpTo(AppRoutes.HOME) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = AppRoutes.DETAILS,
            arguments = listOf(
                navArgument("employeeId") { type = NavType.IntType }
            ),
            deepLinks = listOf(
                navDeepLink { uriPattern = "myapp://employee/{employeeId}" }
            )
        ) { entry ->
            val id = entry.arguments?.getInt("employeeId") ?: 0
            DetailsScreen(
                employeeId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
