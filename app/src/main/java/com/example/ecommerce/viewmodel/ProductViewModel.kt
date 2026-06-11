package com.example.ecommerce.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerce.data.local.AppDatabase
import com.example.ecommerce.data.repository.EcommerceRepository
import com.example.ecommerce.domain.model.CartItem
import com.example.ecommerce.domain.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: EcommerceRepository
    
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems

    init {
        val dao = AppDatabase.getDatabase(application).ecommerceDao()
        repository = EcommerceRepository(dao)
        
        viewModelScope.launch {
            repository.allProducts.collectLatest { 
                if (it.isEmpty()) {
                    seedDatabase()
                } else {
                    _products.value = it
                }
            }
        }

        viewModelScope.launch {
            repository.cartItems.collectLatest {
                _cartItems.value = it
            }
        }
    }

    private suspend fun seedDatabase() {
        val initialProducts = listOf(
            Product(title = "Wireless Headphones", description = "High-quality noise-canceling wireless headphones.", price = 199.99, imageUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500", category = "Electronics"),
            Product(title = "Smart Watch", description = "Track your fitness and stay connected.", price = 249.99, imageUrl = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500", category = "Electronics"),
            Product(title = "Modern Sneakers", description = "Comfortable and stylish sneakers for daily wear.", price = 89.99, imageUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500", category = "Fashion"),
            Product(title = "Leather Backpack", description = "Durable leather backpack for work and travel.", price = 129.99, imageUrl = "https://images.unsplash.com/photo-1548036328-c9fa89d128fa?w=500", category = "Accessories"),
            Product(title = "Minimalist Watch", description = "Elegant watch for any occasion.", price = 159.99, imageUrl = "https://images.unsplash.com/photo-1524592094714-0f0654e20314?w=500", category = "Accessories"),
            Product(title = "Coffee Maker", description = "Brew your favorite coffee at home.", price = 79.99, imageUrl = "https://images.unsplash.com/photo-1520970014086-2208d157c9e2?w=500", category = "Home")
        )
        repository.insertProducts(initialProducts)
    }

    fun toggleFavorite(product: Product) {
        viewModelScope.launch {
            repository.updateProduct(product.copy(isFavorite = !product.isFavorite))
        }
    }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            repository.addToCart(CartItem(productId = product.id))
        }
    }

    fun removeFromCart(cartItem: CartItem) {
        viewModelScope.launch {
            repository.removeFromCart(cartItem)
        }
    }
}
