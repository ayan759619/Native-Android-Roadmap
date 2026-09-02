package com.example.employeehub.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.employeehub.domain.Employee

@Entity(tableName = "employees")
data class EmployeeEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val email: String,
    val department: String,
    val role: String,
    val isFavorite: Boolean = false
)

fun EmployeeEntity.toDomain() = Employee(
    id, name, email, department, role, isFavorite
)

fun Employee.toEntity() = EmployeeEntity(
    id, name, email, department, role, isFavorite
)
