package com.prestigemart.app.di

import androidx.room.Room
import com.prestigemart.app.data.database.PSTMDatabase
import org.koin.dsl.module

private const val DB_NAME = "pstm_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = PSTMDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<PSTMDatabase>().cartItemDao() }

    single { get<PSTMDatabase>().orderDao() }
}