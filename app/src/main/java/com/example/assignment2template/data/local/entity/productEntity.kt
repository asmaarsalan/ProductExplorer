
package com.example.assignment2template.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_products")
data class ProductEntity(

    @PrimaryKey
    val id: Int,

    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val thumbnail: String
)
