package com.bilal.androidtask.data.model

data class Product(
    val id: String,
    val sku: String,                   // was missing
    val name: String,
    val brand_name: String,
    val price: String,                 // original price
    val final_price: String,           // final price (use this)
    val image: String,                 // main image
    val images: List<String>,          // all images
    val description: String,           // HTML description
    val is_sale: Int,
    val remaining_qty: Int,
    val configurable_option: List<ConfigurableOption>,
    val review: Review
)
