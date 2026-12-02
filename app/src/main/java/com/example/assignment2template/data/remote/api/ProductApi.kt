package com.example.assignment2template.data.remote.api

import com.example.assignment2template.data.remote.model.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductApi {
    @GET("products")
    suspend fun getProducts(): ProductResponse

    @GET("products/search")
    suspend fun searchProducts(
        @Query("q") searchTerm: String
    ): ProductResponse

}