package com.prestigemart.app.ui.state

sealed class PSTMDataUiState<out T> {

    object Initial : PSTMDataUiState<Nothing>()
    object Empty : PSTMDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : PSTMDataUiState<T>()

    companion object {

        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): PSTMDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}