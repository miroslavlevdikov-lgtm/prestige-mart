package com.prestigemart.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prestigemart.app.data.repository.PSTMCartRepository
import com.prestigemart.app.ui.state.PSTMDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PSTMAppViewModel(
    private val cartRepository: PSTMCartRepository,
) : ViewModel() {
    private val _cartPopulatedState =
        MutableStateFlow<PSTMDataUiState<Unit>>(PSTMDataUiState.Initial)
    val cartPopulatedState: StateFlow<PSTMDataUiState<Unit>>
        get() = _cartPopulatedState.asStateFlow()

    private val _itemsInCartState = MutableStateFlow<Int>(0)
    val itemsInCartState: StateFlow<Int>
        get() = _itemsInCartState.asStateFlow()

    init {
        observeCart()
    }

    private fun observeCart() {
        viewModelScope.launch {
            cartRepository.observeAll().collect { items ->
                _cartPopulatedState.update {
                    if (items.isNotEmpty()) {
                        PSTMDataUiState.Populated(Unit)
                    } else {
                        PSTMDataUiState.Empty
                    }
                }
                _itemsInCartState.update { items.sumOf { it.quantity } }
            }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.deleteAll()
        }
    }
}