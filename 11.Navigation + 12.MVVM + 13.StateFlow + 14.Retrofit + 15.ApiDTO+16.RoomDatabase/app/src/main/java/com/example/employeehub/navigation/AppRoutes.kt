package com.example.employeehub.navigation

object AppRoutes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val DETAILS = "details/{employeeId}"

    fun details(employeeId: Int) = "details/$employeeId"
}
