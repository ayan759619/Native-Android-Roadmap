package com.example.employeehub.data.remote

import com.example.employeehub.domain.Employee

data class EmployeeDto(
    val id: Int,
    val name: String,
    val email: String,
    val company: CompanyDto
)

data class CompanyDto(
    val name: String
)

fun EmployeeDto.toDomain(): Employee =
    Employee(
        id = id,
        name = name,
        email = email,
        department = company.name,
        role = "Employee"
    )
