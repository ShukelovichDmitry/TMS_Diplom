package com.example.tms_diplom.di

import com.example.tms_diplom.data.db.RateRepositoryImpl
import com.example.tms_diplom.domen.RateRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule {
    @Binds
    @Singleton
    abstract fun bindRateRepository(
        noteRepositoryImpl: RateRepositoryImpl
    ): RateRepository
}