package com.prestigemart.app.data.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.prestigemart.app.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    SPORTS_APPAREL(R.string.product_category_sports_apparel_title),
    FOOTWEAR(R.string.product_category_footwear_title),
    FITNESS_EQUIPMENT(R.string.product_category_fitness_equipment_title),
    OUTDOOR_ADVENTURE(R.string.product_category_outdoor_adventure_title)
}

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: ProductCategory,
    val price: Double,
    @field:DrawableRes val imageRes: Int,
)