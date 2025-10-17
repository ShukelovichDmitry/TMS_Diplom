package com.example.tms_diplom.domen.usecases

import com.example.tms_diplom.domen.RateRepository
import com.example.tms_diplom.domen.models.ConverterModel
import com.example.tms_diplom.domen.models.RateModel
import javax.inject.Inject

class ConvertUseCase @Inject constructor(private val rateRepository: RateRepository) {
    suspend fun invoke(newValue: Double): ConverterModel {
        val newRateList = rateRepository.getConvertibleCurrenciesRates()
        val newConverterModel = ConverterModel(
            valueStr = newValue.toString(),
            rateList = newRateList.map { rate -> RateModel(rate) },
            convertedValueList = newRateList.map { rate ->
                RateModel(
                    rate.curAbbreviation,
                    rate.currentRate * newValue
                )
            }
        )
        return newConverterModel
    }
}