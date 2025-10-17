package com.example.tms_diplom.domen.models

import java.time.LocalDate

data class RateDynamicModel (
    val startDate: LocalDate = LocalDate.now().minusDays(365),
    val endDate: LocalDate = LocalDate.now(),
    val values: List<RateShortModel> = emptyList(),
    val yAxisMin: Double = 0.0,
    val yAxisMax: Double = 0.0
)