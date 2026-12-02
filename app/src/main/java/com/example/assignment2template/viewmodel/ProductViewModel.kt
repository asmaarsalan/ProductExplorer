package com.example.assignment2template.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment2template.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.assignment2template.data.remote.model.Product
import com.example.assignment2template.data.local.entity.ProductEntity

class ProductViewModel(
    private val repository: ProductRepository
    ) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products = _products.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage = _errorMessage.asStateFlow()

    private val _favoriteProducts =
        MutableStateFlow<List<ProductEntity>>(emptyList())

    val favoriteProducts = _favoriteProducts.asStateFlow()

    fun getProducts() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null

                val response = repository.getProducts()

                _products.value = response.products

            } catch (e: Exception) {
                _errorMessage.value = "Unable to load products. Please check your internet connection and try again."
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun searchProducts(searchTerm: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null

                val response = repository.searchProducts(searchTerm)

                _products.value = response.products

            } catch (e: Exception) {
                _errorMessage.value = "Unable to search products. Please check your internet connection and try again."

            } finally {
                _isLoading.value = false
            }
        }
    }
    fun loadFavorites() {
        viewModelScope.launch {
            try {
                val savedProducts = repository.getAllFavoriteProducts()
                _errorMessage.value = null
                _favoriteProducts.value = savedProducts

            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Unable to load favourites"
            }
        }
    }

    fun addToFavorites(product: Product) {
        viewModelScope.launch {
            try {
                val favorite = ProductEntity(
                    id = product.id,
                    title = product.title,
                    description = product.description,
                    price = product.price,
                    category = product.category,
                    thumbnail = product.thumbnail
                )

                repository.insertProduct(favorite)
                loadFavorites()

            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Unable to save favourite"
            }
        }
    }
    fun removeFromFavorites(productId: Int) {
        viewModelScope.launch {
            try {
                repository.deleteProduct(productId)
                loadFavorites()

            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Unable to remove favourite"
            }
        }
    }
    init {
        loadFavorites()
    }
    }