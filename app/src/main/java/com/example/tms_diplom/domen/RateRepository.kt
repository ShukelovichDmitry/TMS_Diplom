package com.example.tms_diplom.domen

import com.example.tms_diplom.data.api.RateShort
import com.example.tms_diplom.data.db.entities.ConvertibleCurrencyEntity
import com.example.tms_diplom.data.db.entities.RateEntity
import com.example.tms_diplom.domen.models.CurrencyModel
import java.time.LocalDate

interface RateRepository {
    suspend fun getAllRates(): List<RateEntity>
    suspend fun getRate(curId: Int): RateEntity?
    suspend fun getCurrency(curId: Int): CurrencyModel
    suspend fun getCurrencies(): List<CurrencyModel>
    suspend fun getConvertibleCurrenciesRates(): List<RateEntity>
    suspend fun addConvertibleCurrencies(convertibleCurrencyList: List<ConvertibleCurrencyEntity>)
    suspend fun getRateDynamic(curId: Int, startDate: LocalDate, endDate: LocalDate): List<RateShort>
}