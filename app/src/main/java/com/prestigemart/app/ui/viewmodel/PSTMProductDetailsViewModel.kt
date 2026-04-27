package com.prestigemart.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prestigemart.app.data.model.Product
import com.prestigemart.app.data.repository.PSTMCartRepository
import com.prestigemart.app.data.repository.PSTMProductRepository
import com.prestigemart.app.ui.state.PSTMDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PSTMProductDetailsViewModel(
    private val productRepository: PSTMProductRepository,
    private val cartRepository: PSTMCartRepository,
) : ViewModel() {
    private val _productDetailState =
        MutableStateFlow<PSTMDataUiState<Product>>(PSTMDataUiState.Initial)
    val productDetailsState: StateFlow<PSTMDataUiState<Product>>
        get() = _productDetailState.asStateFlow()

    fun observeProductDetails(productId: Int) {
        viewModelScope.launch {
            productRepository.observeById(productId).collect { product ->
                _productDetailState.update {
                    PSTMDataUiState.from(product)
                }
            }
        }
    }

    fun addProductToCart() {
        viewModelScope.launch {
            val state = _productDetailState.value
            if (state is PSTMDataUiState.Populated) {
                cartRepository.incrementProductQuantityOrAdd(state.data)
            }
        }
    }
}