package com.example.tms_diplom.domen.usecases

import com.example.tms_diplom.data.db.entities.RateEntity
import com.example.tms_diplom.domen.RateRepository
import javax.inject.Inject

class GetRatesUseCase @Inject constructor(private val rateRepository: RateRepository) {
    suspend fun invoke(): List<RateEntity> {
        return rateRepository.getAllRates()
    }
}