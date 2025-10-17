package com.example.tms_diplom.data.api

import retrofit2.http.Query
import retrofit2.http.GET
import retrofit2.http.Path

interface NbrbApiService {

    @GET("rates?periodicity=0")
    suspend fun fetchDailyRates(): List<Rate>?

    @GET("rates?periodicity=1")
    suspend fun fetchMonthlyRates(): List<Rate>?

    @GET("rates/dynamics/{curId}")
    suspend fun fetchRateDynamic(@Path("curId") curId: Int,
                                 @Query("startDate") startDate: String,
                                 @Query("endDate") endDate: String): List<RateShort>?

}