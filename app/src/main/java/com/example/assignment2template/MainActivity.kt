package com.example.assignment2template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.assignment2template.data.ProductApiProvider
import com.example.assignment2template.data.repository.ProductRepository
import com.example.assignment2template.ui.screens.HomeScreen
import com.example.assignment2template.ui.theme.Assignment2TemplateTheme
import com.example.assignment2template.data.local.database.ProductDatabase
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.assignment2template.viewmodel.ProductViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.assignment2template.ui.screens.FavoritesScreen

class MainActivity : ComponentActivity() {
    private val database by lazy {
        ProductDatabase.getDatabase(applicationContext)
    }

    private val repository by lazy {
        ProductRepository(
            ProductApiProvider.api,
            database.productDao()
        )
    }

    private val productViewModel: ProductViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return ProductViewModel(repository) as T
            }
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment2TemplateTheme {

                var showFavorites by remember {
                    mutableStateOf(false)
                }

                if (showFavorites) {
                    FavoritesScreen(
                        viewModel = productViewModel,
                        onHomeClick = {
                            showFavorites = false
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    HomeScreen(
                        viewModel = productViewModel,
                        onFavoritesClick = {
                            showFavorites = true
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
      //  lifecycleScope.launch {
        //    try {
                //val response = repository.getProducts()
        //        val response = repository.searchProducts("phone")
         //       Log.d("ProductAPI", "Search query: phone")

           //     response.products.take(3).forEach { product ->
              //      Log.d("ProductAPI", "Product: ${product.title}")
              //  }


             //   val firstProductTitle =
              //      response.products.firstOrNull()?.title ?: "No products found"

            //    Log.d("ProductAPI", "Total products: ${response.total}")
             //   Log.d("ProductAPI", "First product: $firstProductTitle")

          //  } catch (e: Exception) {
             //   Log.e("ProductAPI", "Error fetching products: ${e.message}")

          //  }

       // }

    }
}
