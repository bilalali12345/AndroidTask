package com.bilal.androidtask.data.model

data class ColorAttribute(
    val value: String,                 // color name
    val option_id: String,
    val attribute_image_url: String,
    val price: String,
    val images: List<String>,          // product images for this color
    val color_code: String?,           // hex color (may be null)
    val swatch_url: String             // thumbnail for swatch
)