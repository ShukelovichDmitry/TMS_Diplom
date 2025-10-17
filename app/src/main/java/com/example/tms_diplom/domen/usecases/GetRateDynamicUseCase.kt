package com.example.tms_diplom.domen.usecases

import com.example.tms_diplom.domen.RateRepository
import com.example.tms_diplom.domen.models.RateShortModel
import java.time.LocalDate
import javax.inject.Inject

class GetRateDynamicUseCase @Inject constructor(private val rateRepository: RateRepository) {
    suspend fun invoke(curId: Int, startDate: LocalDate, endDate: LocalDate): List<RateShortModel> {
        return rateRepository.getRateDynamic(curId, startDate, endDate).map { rateShort ->
            RateShortModel(rateShort)
        }
    }
}