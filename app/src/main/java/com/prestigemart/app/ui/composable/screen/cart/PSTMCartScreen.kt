package com.prestigemart.app.ui.composable.screen.cart

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.prestigemart.app.R
import com.prestigemart.app.ui.composable.shared.BottomButtonBox
import com.prestigemart.app.ui.composable.shared.DataBasedContainer
import com.prestigemart.app.ui.composable.shared.DataEmptyContent
import com.prestigemart.app.ui.composable.shared.ItemsList
import com.prestigemart.app.ui.state.PSTMCartItemUiState
import com.prestigemart.app.ui.state.PSTMDataUiState
import com.prestigemart.app.ui.viewmodel.PSTMCartViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CartScreen(
    modifier: Modifier = Modifier,
    viewModel: PSTMCartViewModel = koinViewModel(),
    onNavigateToCheckoutScreen: () -> Unit,
) {
    val cartItemsState by viewModel.cartItemsState.collectAsStateWithLifecycle()
    val totalPrice by viewModel.totalPrice.collectAsStateWithLifecycle()

    val onPlusItemClick = { itemId: Int ->
        viewModel.incrementProductInCart(itemId)
    }

    val onMinusItemClick = { itemId: Int ->
        viewModel.decrementItemInCart(itemId)
    }

    CartScreenContent(
        cartItemsState = cartItemsState,
        modifier = modifier,
        totalPrice = totalPrice,
        onPlusItemClick = onPlusItemClick,
        onMinusItemClick = onMinusItemClick,
        onCompleteOrderButtonClick = onNavigateToCheckoutScreen,
    )
}

@Composable
private fun CartScreenContent(
    cartItemsState: PSTMDataUiState<List<PSTMCartItemUiState>>,
    modifier: Modifier = Modifier,
    totalPrice: Double,
    onPlusItemClick: (Int) -> Unit,
    onMinusItemClick: (Int) -> Unit,
    onCompleteOrderButtonClick: () -> Unit,
) {
    Column(modifier = modifier) {

        DataBasedContainer(
            dataState = cartItemsState,

            dataPopulated = {
                CartPopulated(
                    cartItems = (cartItemsState as PSTMDataUiState.Populated).data,
                    totalPrice = totalPrice,
                    onPlusItemClick = onPlusItemClick,
                    onMinusItemClick = onMinusItemClick,
                    onCompleteOrderButtonClick = onCompleteOrderButtonClick,
                )
            },

            dataEmpty = {
                DataEmptyContent(
                    primaryText = stringResource(R.string.cart_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun CartPopulated(
    cartItems: List<PSTMCartItemUiState>,
    modifier: Modifier = Modifier,
    totalPrice: Double,
    onPlusItemClick: (Int) -> Unit,
    onMinusItemClick: (Int) -> Unit,
    onCompleteOrderButtonClick: () -> Unit,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ItemsList(
            items = cartItems,
            modifier = Modifier.weight(1f),
            itemCard = { cartItem ->
                CartItem(
                    cartItem = cartItem,
                    onPlusClick = { onPlusItemClick(cartItem.productId) },
                    onMinusClick = { onMinusItemClick(cartItem.productId) },
                )
            }
        )

        BottomButtonBox(
            onButtonClick = onCompleteOrderButtonClick,
            buttonText = stringResource(R.string.button_place_order_label, totalPrice),
        )
    }
}