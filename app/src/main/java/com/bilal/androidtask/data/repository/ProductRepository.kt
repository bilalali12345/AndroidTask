package com.bilal.androidtask.data.repository

import com.bilal.androidtask.data.model.ProductResponse
import com.bilal.androidtask.data.network.RetrofitClient

class ProductRepository {
    private val api = RetrofitClient.instance

    suspend fun getProduct(productId: String, variantId: String): ProductResponse {
        return api.getProductDetails(productId, variantId)
    }
}