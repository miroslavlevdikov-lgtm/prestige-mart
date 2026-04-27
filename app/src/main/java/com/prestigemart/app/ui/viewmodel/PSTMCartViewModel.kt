package com.prestigemart.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prestigemart.app.data.repository.PSTMCartRepository
import com.prestigemart.app.data.repository.PSTMProductRepository
import com.prestigemart.app.ui.state.PSTMCartItemUiState
import com.prestigemart.app.ui.state.PSTMDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class PSTMCartViewModel(
    private val cartRepository: PSTMCartRepository,
    private val productRepository: PSTMProductRepository,
) : ViewModel() {
    private val _cartItemsState =
        MutableStateFlow<PSTMDataUiState<List<PSTMCartItemUiState>>>(PSTMDataUiState.Initial)
    val cartItemsState: StateFlow<PSTMDataUiState<List<PSTMCartItemUiState>>>
        get() = _cartItemsState.asStateFlow()

    private val _totalPrice = MutableStateFlow<Double>(0.0)
    val totalPrice: StateFlow<Double>
        get() = _totalPrice.asStateFlow()

    init {
        observeCartItems()
    }

    private fun observeCartItems() {
        viewModelScope.launch {
            combine(
                cartRepository.observeAll(),
                productRepository.observeAll()
            ) { cartItems, products ->

                val productsMap = products.associateBy { it.id }

                val uiItems = cartItems.mapNotNull { cartItem ->
                    productsMap[cartItem.id]?.let { product ->
                        PSTMCartItemUiState(
                            productId = product.id,
                            productTitle = product.title,
                            productPrice = product.price,
                            quantity = cartItem.quantity,
                            productImageUrl = product.imageUrl,
                        )
                    }
                }

                if (uiItems.isEmpty()) PSTMDataUiState.Empty
                else {
                    _totalPrice.value = calculateTotalPrice(uiItems)
                    PSTMDataUiState.Populated(uiItems)
                }
            }.collect { state ->
                _cartItemsState.value = state
            }
        }
    }

    fun incrementProductInCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.incrementQuantity(productId)
        }
    }

    fun deleteFromCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.deleteById(productId)
        }
    }

    fun decrementItemInCart(productId: Int) {
        viewModelScope.launch {
            productRepository.getById(productId)?.let { product ->
                cartRepository.decrementProductQuantityOrRemove(product)
            }
        }
    }

    private fun calculateTotalPrice(items: List<PSTMCartItemUiState>): Double = items.sumOf { item ->
        item.productPrice * item.quantity
    }
}