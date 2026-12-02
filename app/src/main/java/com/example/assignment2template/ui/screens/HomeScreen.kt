package com.example.assignment2template.ui.screens

import android.R.attr.singleLine
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.assignment2template.viewmodel.ProductViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.layout.ContentScale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: ProductViewModel,
               onFavoritesClick: () -> Unit,
               modifier: Modifier = Modifier) {
    val products = viewModel.products.collectAsState()
    val isLoading = viewModel.isLoading.collectAsState()
    val errorMessage = viewModel.errorMessage.collectAsState()
    val favoriteProducts = viewModel.favoriteProducts.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getProducts()
    }


    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF4F6FA)
                ),
                title = { Text("Product Explorer") }
            )
        },
        containerColor = Color(0xFFF4F6FA),
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            var searchText by remember { mutableStateOf("") }

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Search products") },
                modifier = Modifier.fillMaxWidth()
                .height(56.dp),
                singleLine = true
            )

            Button(
                onClick = {
                    if (searchText.isNotBlank()) {
                        viewModel.searchProducts(searchText)
                    } else {
                        viewModel.getProducts()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Search",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold)
            }

            Button(
                onClick = onFavoritesClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View My Favourites ❤️",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            if (isLoading.value) {
                CircularProgressIndicator()
            }
            if (errorMessage.value != null) {
                Text(
                    text = errorMessage.value ?: "",
                    color = MaterialTheme.colorScheme.error
                )
            }
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(top = 16.dp, bottom = 20.dp)
            ) {
                items(products.value) { product ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        shape = RoundedCornerShape(16.dp),

                                colors = CardDefaults.cardColors(
                          containerColor = Color.White,
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 3.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            AsyncImage(
                                model = product.thumbnail,
                                contentDescription = product.title,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp),
                                contentScale = ContentScale.Fit
                            )
                            Text(
                                text = product.title,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = product.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF555555),
                                lineHeight = 18.sp
                            )

                            Text(
                                text = "$${product.price}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF394F85)
                            )

                                if (favoriteProducts.value.any { it.id == product.id }) {
                                    Button(
                                        onClick = {},
                                        enabled = false,
                                        modifier = Modifier.fillMaxWidth(),
                                        colors = ButtonDefaults.buttonColors(
                                            disabledContainerColor = Color(0xFFE0F2F1),
                                            disabledContentColor = Color(0xFF00695C)
                                        )
                                    ) {
                                        Text(
                                        "Already in Favourites ❤️",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold)
                                    }
                                } else {
                                    Button(
                                        onClick = {
                                            viewModel.addToFavorites(product)
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Add to Favourites ❤️",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }
                        }
                    }
                }
            }


        }
    }

