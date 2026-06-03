package com.bilal.androidtask.data.model

data class ConfigurableOption(
    val attribute_id: Int,
    val type: String,                  // e.g. "color"
    val attribute_code: String,
    val attributes: List<ColorAttribute>   // list of color options
)