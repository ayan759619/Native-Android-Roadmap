package com.example.employeehub.data.remote

import retrofit2.http.GET

interface EmployeeApi {
    @GET("users")
    suspend fun getEmployees(): List<EmployeeDto>
}
