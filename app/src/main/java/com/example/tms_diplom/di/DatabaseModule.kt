package com.example.tms_diplom.di

import android.content.Context
import androidx.room.Room
import com.example.tms_diplom.data.LastUpdateDate
import com.example.tms_diplom.data.db.RateDao
import com.example.tms_diplom.data.db.RateDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {
    @Provides
    fun provideAppDatabase(@ApplicationContext context: Context): RateDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            RateDatabase::class.java,
            "RATES_DATABASE"
        ).build()
    }

    @Provides
    fun providePostsDAO(appDatabase: RateDatabase): RateDao {
        return appDatabase.getRateDao()
    }

    @Provides
    fun provideLastUpdateDate(@ApplicationContext context: Context): LastUpdateDate {
        return LastUpdateDate(context)
    }
}