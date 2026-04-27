package com.prestigemart.app.di

import com.prestigemart.app.ui.viewmodel.PSTMAppViewModel
import com.prestigemart.app.ui.viewmodel.PSTMCartViewModel
import com.prestigemart.app.ui.viewmodel.PSTMCheckoutViewModel
import com.prestigemart.app.ui.viewmodel.PSTMOnboardingViewModel
import com.prestigemart.app.ui.viewmodel.PSTMOrderViewModel
import com.prestigemart.app.ui.viewmodel.PSTMProductDetailsViewModel
import com.prestigemart.app.ui.viewmodel.PSTMProductViewModel
import com.prestigemart.app.ui.viewmodel.PSTMSplashViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        PSTMAppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        PSTMSplashViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        PSTMOnboardingViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        PSTMProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        PSTMProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        PSTMCheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        PSTMCartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        PSTMOrderViewModel(
            orderRepository = get(),
        )
    }
}