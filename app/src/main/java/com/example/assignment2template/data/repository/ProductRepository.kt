package com.example.assignment2template.data.repository

import com.example.assignment2template.data.remote.api.ProductApi
import com.example.assignment2template.data.remote.model.ProductResponse
import com.example.assignment2template.data.local.dao.ProductDao
import com.example.assignment2template.data.local.entity.ProductEntity
class ProductRepository(
private val api: ProductApi,
    private val productDao: ProductDao
) {
    //Milestone 1: API operations
    suspend fun getProducts(): ProductResponse {
        return api.getProducts()
    }
    suspend fun searchProducts(searchTerm: String): ProductResponse {
        return api.searchProducts(searchTerm)
    }
    //Milestone 2: Room database operations
    suspend fun insertProduct(product: ProductEntity) {
        productDao.insertProduct(product)
    }
    suspend fun getAllFavoriteProducts(): List<ProductEntity> {
        return productDao.getAllFavoriteProducts()
    }

    suspend fun deleteProduct(productId: Int) {
        productDao.deleteProduct(productId)
    }
}
