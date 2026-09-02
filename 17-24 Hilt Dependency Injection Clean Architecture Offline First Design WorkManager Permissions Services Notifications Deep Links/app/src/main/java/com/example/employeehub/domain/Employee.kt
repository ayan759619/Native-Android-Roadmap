package com.example.employeehub.domain

data class Employee(
    val id: Int,
    val name: String,
    val email: String,
    val department: String,
    val role: String,
    val isFavorite: Boolean = false
)
