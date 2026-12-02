
package com.example.assignment2template.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.OnConflictStrategy
import com.example.assignment2template.data.local.entity.ProductEntity

@Dao
interface ProductDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductEntity)

    @Query("SELECT * FROM favorite_products")
    suspend fun getAllFavoriteProducts(): List<ProductEntity>

    @Query("DELETE FROM favorite_products WHERE id = :productId")
    suspend fun deleteProduct(productId: Int)
}
