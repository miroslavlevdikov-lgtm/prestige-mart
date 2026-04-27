package com.prestigemart.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prestigemart.app.data.entity.PSTMOrderEntity
import com.prestigemart.app.data.repository.PSTMOrderRepository
import com.prestigemart.app.ui.state.PSTMDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PSTMOrderViewModel(
    private val orderRepository: PSTMOrderRepository,
) : ViewModel() {
    private val _ordersState =
        MutableStateFlow<PSTMDataUiState<List<PSTMOrderEntity>>>(PSTMDataUiState.Initial)
    val ordersState: StateFlow<PSTMDataUiState<List<PSTMOrderEntity>>>
        get() = _ordersState.asStateFlow()

    init {
        observeOrders()
    }

    private fun observeOrders() {
        viewModelScope.launch {
            orderRepository.observeAll().collect { orders ->
                _ordersState.update { PSTMDataUiState.from(orders) }
            }
        }
    }
}