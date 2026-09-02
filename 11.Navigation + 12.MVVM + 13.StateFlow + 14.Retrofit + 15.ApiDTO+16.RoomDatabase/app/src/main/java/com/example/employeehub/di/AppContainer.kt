package com.example.employeehub.di

import android.content.Context
import com.example.employeehub.data.remote.RetrofitClient
import com.example.employeehub.data.repository.EmployeeRepository

object AppContainer {
    fun repository(context: Context): EmployeeRepository =
        EmployeeRepository(context.applicationContext, RetrofitClient.api)
}
