package com.example.tms_diplom.domen.usecases

import com.example.tms_diplom.domen.RateRepository
import com.example.tms_diplom.domen.models.CurrencyModel
import javax.inject.Inject

class GetCurrencyUseCase @Inject constructor(private val rateRepository: RateRepository) {
    suspend fun invoke(curId: Int): CurrencyModel {
        return rateRepository.getCurrency(curId)
    }
}