package com.prestigemart.app.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.prestigemart.app.ui.state.PSTMDataUiState

@Composable
fun <T> DataBasedContainer(
    modifier: Modifier = Modifier,
    dataState: PSTMDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is PSTMDataUiState.Populated -> {
                dataPopulated()
            }

            PSTMDataUiState.Empty -> {
                dataEmpty()
            }

            PSTMDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}