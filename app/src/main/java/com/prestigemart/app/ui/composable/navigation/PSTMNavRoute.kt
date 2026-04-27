package com.prestigemart.app.ui.composable.navigation

import kotlinx.serialization.Serializable

sealed class PSTMNavRoute {
    @Serializable
    object Splash : PSTMNavRoute()

    @Serializable
    object Onboarding : PSTMNavRoute()

    @Serializable
    object Home : PSTMNavRoute()

    @Serializable
    object Cart : PSTMNavRoute()

    @Serializable
    object Checkout : PSTMNavRoute()

    @Serializable
    object Orders : PSTMNavRoute()

    @Serializable
    object Settings : PSTMNavRoute()

    @Serializable
    data class ProductDetails(val id: Int) : PSTMNavRoute()
}