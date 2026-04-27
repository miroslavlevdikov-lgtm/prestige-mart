package com.prestigemart.app.di

import com.prestigemart.app.data.repository.PSTMCartRepository
import com.prestigemart.app.data.repository.PSTMOnboardingRepository
import com.prestigemart.app.data.repository.PSTMOrderRepository
import com.prestigemart.app.data.repository.PSTMProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        PSTMOnboardingRepository(
            onboardingDataStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { PSTMProductRepository() }

    single {
        PSTMCartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        PSTMOrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}