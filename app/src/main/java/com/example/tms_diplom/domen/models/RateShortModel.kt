package com.example.tms_diplom.domen.models

import com.example.tms_diplom.data.api.RateShort
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

class RateShortModel(
    val date: String,
    val currentRate: Double
) {
    constructor(rateShort: RateShort) :
        this(
            LocalDateTime.parse(rateShort.Date).format(
                DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)
            ),
            rateShort.Cur_OfficialRate
        )
}