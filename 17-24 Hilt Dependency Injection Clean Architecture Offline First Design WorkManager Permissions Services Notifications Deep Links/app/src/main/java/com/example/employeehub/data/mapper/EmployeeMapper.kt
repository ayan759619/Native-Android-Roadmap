package com.example.employeehub.data.mapper

import com.example.employeehub.data.local.EmployeeEntity
import com.example.employeehub.data.remote.EmployeeDto
import com.example.employeehub.domain.Employee

fun EmployeeDto.toEntity(): EmployeeEntity = EmployeeEntity(
    id = id,
    name = name,
    email = email,
    department = company.name,
    role = "Employee",
    isFavorite = false
)

fun EmployeeEntity.toDomain(): Employee = Employee(
    id = id,
    name = name,
    email = email,
    department = department,
    role = role,
    isFavorite = isFavorite
)

fun Employee.toEntity(): EmployeeEntity = EmployeeEntity(
    id = id,
    name = name,
    email = email,
    department = department,
    role = role,
    isFavorite = isFavorite
)
