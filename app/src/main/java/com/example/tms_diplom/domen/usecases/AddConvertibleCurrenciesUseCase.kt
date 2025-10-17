package com.example.tms_diplom.domen.usecases

import com.example.tms_diplom.data.db.entities.ConvertibleCurrencyEntity
import com.example.tms_diplom.domen.RateRepository
import javax.inject.Inject

class AddConvertibleCurrenciesUseCase @Inject constructor(private val rateRepository: RateRepository) {
    suspend fun invoke(convertibleCurrencyList: List<ConvertibleCurrencyEntity>) {
        rateRepository.addConvertibleCurrencies(convertibleCurrencyList)
    }
}