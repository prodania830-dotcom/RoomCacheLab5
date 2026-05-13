package com.example.roomcachelab5.data.repository

import com.example.roomcachelab5.data.local.ProductDao
import com.example.roomcachelab5.data.local.ProductEntity
import kotlinx.coroutines.flow.Flow

class ProductRepository(
    private val dao: ProductDao
) {

    fun getProducts(): Flow<List<ProductEntity>> {
        return dao.getAllProducts()
    }

    fun searchProducts(query: String): Flow<List<ProductEntity>> {
        return dao.searchProducts(query)
    }

    suspend fun refreshCache() {

        val newProducts = listOf(

            ProductEntity(
                name = "Laptop",
                category = "Electronics",
                price = 1500.0
            ),

            ProductEntity(
                name = "Mouse",
                category = "Accessories",
                price = 25.0
            ),

            ProductEntity(
                name = "Keyboard",
                category = "Accessories",
                price = 50.0
            )
        )

        dao.clearAll()

        dao.insertAll(newProducts)
    }
}