package com.example.ecommerce.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val category: String,
    val rating: Double = 4.5,
    val isFavorite: Boolean = false
)

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey(autoGenerate = true)
    val cartId: Int = 0,
    val productId: Int,
    val quantity: Int = 1
)
