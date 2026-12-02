package com.example.assignment2template.data

import com.example.assignment2template.data.remote.api.ProductApi
import com.example.assignment2template.data.remote.api.RetrofitInstance

object ProductApiProvider {

    val api: ProductApi = RetrofitInstance.retrofit.create(ProductApi::class.java)

}