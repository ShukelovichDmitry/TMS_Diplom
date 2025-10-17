package com.example.tms_diplom.data.db

import com.example.tms_diplom.data.LastUpdateDate
import com.example.tms_diplom.data.api.NbrbApiService
import com.example.tms_diplom.data.api.RateShort
import com.example.tms_diplom.data.db.entities.ConvertibleCurrencyEntity
import com.example.tms_diplom.data.db.entities.RateEntity
import com.example.tms_diplom.domen.RateRepository
import com.example.tms_diplom.domen.models.CurrencyModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

class RateRepositoryImpl @Inject constructor(
    private val apiService: NbrbApiService,
    private val rateDAO: RateDao,
    private val lastUpdateDate: LastUpdateDate
): RateRepository {

    override suspend fun getAllRates(): List<RateEntity> =
        withContext(Dispatchers.IO) {
            if (lastUpdateDate.isMonthlyUpdate()) {
                rateDAO.insertRates(apiService.fetchMonthlyRates()?.let { monthlyRateList ->
                    monthlyRateList.map { monthlyRate -> RateEntity(monthlyRate) }
                }.orEmpty())
                lastUpdateDate.setMonthlyUpdate()
            }
            if (lastUpdateDate.isDailyUpdate()) {
                rateDAO.insertRates(apiService.fetchDailyRates()?.let { dailyRateList ->
                    dailyRateList.map { dailyRate -> RateEntity(dailyRate) }
                }.orEmpty())
                lastUpdateDate.setDailyUpdate()
            }
            rateDAO.getRates()
        }

    override suspend fun getRate(curId: Int): RateEntity? {
        return rateDAO.getRate(curId)
    }

    override suspend fun getCurrency(curId: Int): CurrencyModel =
        withContext(Dispatchers.IO) {
            rateDAO.getCurrency(curId)
        }

    override suspend fun getCurrencies(): List<CurrencyModel> =
        withContext(Dispatchers.IO) {
            rateDAO.getCurrencies()
        }

    override suspend fun getConvertibleCurrenciesRates(): List<RateEntity> =
        withContext(Dispatchers.IO) {
            rateDAO.getConvertibleCurrenciesRates()
        }

    override suspend fun addConvertibleCurrencies(convertibleCurrencyList: List<ConvertibleCurrencyEntity>) {
        withContext(Dispatchers.IO) {
            rateDAO.deleteCurrencies()
            rateDAO.insertCurrencies(convertibleCurrencyList)
        }
    }

    override suspend fun getRateDynamic(curId: Int, startDate: LocalDate, endDate: LocalDate): List<RateShort> =
        withContext(Dispatchers.IO) {
            apiService.fetchRateDynamic(
                curId,
                startDate.format(DateTimeFormatter.ISO_LOCAL_DATE),
                endDate.format(DateTimeFormatter.ISO_LOCAL_DATE)
            ).orEmpty()
        }
}