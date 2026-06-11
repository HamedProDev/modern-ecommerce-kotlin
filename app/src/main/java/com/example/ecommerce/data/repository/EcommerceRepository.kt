package com.example.ecommerce.data.repository

import com.example.ecommerce.data.local.EcommerceDao
import com.example.ecommerce.domain.model.CartItem
import com.example.ecommerce.domain.model.Product
import kotlinx.coroutines.flow.Flow

class EcommerceRepository(private val dao: EcommerceDao) {
    val allProducts: Flow<List<Product>> = dao.getAllProducts()
    val cartItems: Flow<List<CartItem>> = dao.getCartItems()

    suspend fun getProductById(id: Int) = dao.getProductById(id)
    
    suspend fun insertProducts(products: List<Product>) = dao.insertProducts(products)
    
    suspend fun updateProduct(product: Product) = dao.updateProduct(product)

    suspend fun addToCart(cartItem: CartItem) = dao.addToCart(cartItem)

    suspend fun removeFromCart(cartItem: CartItem) = dao.removeFromCart(cartItem)

    suspend fun clearCart() = dao.clearCart()
}
