package com.example.tms_diplom.di

import com.example.tms_diplom.data.api.NbrbApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
//import okhttp3.OkHttpClient
//import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

//    @Provides
//    @Singleton
//    fun provideLoggerInterceptor(): HttpLoggingInterceptor {
//        return HttpLoggingInterceptor().apply {
//            level = HttpLoggingInterceptor.Level.BODY
//        }
//    }
//
//    @Provides
//    @Singleton
//    fun provideOkHttpClient(
//        loggerInterceptor: HttpLoggingInterceptor
//    ): OkHttpClient {
//        val client = OkHttpClient.Builder()
//            .addInterceptor(loggerInterceptor)
//            .build()
//        return client
//    }

    @Provides
    @Singleton
    fun provideNbrbRetrofit(/*okHttpClient: OkHttpClient*/): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.nbrb.by/exrates/")
            .addConverterFactory(GsonConverterFactory.create())
            //.client(okHttpClient)
            .build()
    }

    @Provides
    @Singleton
    fun provideNbrbApiService(retrofit: Retrofit): NbrbApiService {
        return retrofit.create(NbrbApiService::class.java)
    }
}