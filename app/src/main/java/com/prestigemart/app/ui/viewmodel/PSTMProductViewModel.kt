package com.prestigemart.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prestigemart.app.data.model.Product
import com.prestigemart.app.data.model.ProductCategory
import com.prestigemart.app.data.repository.PSTMCartRepository
import com.prestigemart.app.data.repository.PSTMProductRepository
import com.prestigemart.app.ui.state.PSTMDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PSTMProductViewModel(
    private val productRepository: PSTMProductRepository,
    private val cartRepository: PSTMCartRepository,
) : ViewModel() {
    private val _allProductsState =
        MutableStateFlow<PSTMDataUiState<List<Product>>>(PSTMDataUiState.Initial)

    private val _productsState = MutableStateFlow<PSTMDataUiState<List<Product>>>(PSTMDataUiState.Initial)
    val productsState: StateFlow<PSTMDataUiState<List<Product>>>
        get() = _productsState.asStateFlow()

    private val _selectedCategoriesState = MutableStateFlow<Set<ProductCategory>>(emptySet())
    val selectedCategoriesState: StateFlow<Set<ProductCategory>>
        get() = _selectedCategoriesState.asStateFlow()

    init {
        observeProducts()
    }

    fun observeProducts() {
        viewModelScope.launch {
            productRepository.observeAll().collect { products ->
                _allProductsState.value = if (products.isNotEmpty()) {
                    PSTMDataUiState.Populated(products)
                } else {
                    PSTMDataUiState.Empty
                }

                updateProductsState()
            }
        }
    }

    private fun updateProductsState() {
        val allProductsState = _allProductsState.value
        val selectedCategories = _selectedCategoriesState.value

        _productsState.value = when (allProductsState) {
            PSTMDataUiState.Initial -> PSTMDataUiState.Initial

            PSTMDataUiState.Empty -> PSTMDataUiState.Empty

            is PSTMDataUiState.Populated -> {
                val filtered = if (selectedCategories.isEmpty()) {
                    allProductsState.data
                } else {
                    allProductsState.data.filter { it.category in selectedCategories }
                }

                if (filtered.isEmpty()) {
                    PSTMDataUiState.Empty
                } else {
                    PSTMDataUiState.Populated(filtered)
                }
            }

        }
    }


    fun selectCategory(category: ProductCategory) {
        _selectedCategoriesState.update { selected ->
            if (category in selected) selected - category else selected + category
        }
        updateProductsState()
    }

    fun addProductToCart(product: Product) {
        viewModelScope.launch {
            cartRepository.incrementProductQuantityOrAdd(product)
        }
    }
}