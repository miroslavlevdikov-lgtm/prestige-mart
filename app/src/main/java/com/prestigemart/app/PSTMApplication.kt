package com.prestigemart.app

import android.app.Application
import com.prestigemart.app.di.dataModule
import com.prestigemart.app.di.dispatcherModule
import com.prestigemart.app.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class PSTMApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@PSTMApplication)
            modules(appModules)
        }
    }
}