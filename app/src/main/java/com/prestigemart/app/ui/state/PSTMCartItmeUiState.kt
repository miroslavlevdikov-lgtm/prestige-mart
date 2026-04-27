package com.prestigemart.app.ui.state

import androidx.annotation.DrawableRes

data class PSTMCartItemUiState(
    val productId: Int,
    val productTitle: String,
    val productPrice: Double,
    val quantity: Int,
    @field:DrawableRes val productImageRes: Int? = null,
)