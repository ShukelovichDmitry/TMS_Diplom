package com.example.tms_diplom.data.api

import java.time.LocalDate

data class RateShort(
    val Cur_ID: Int,
    val Date: String,
    val Cur_OfficialRate: Double
)

/*
Cur_ID – внутренний код
Date – дата, на которую запрашивается курс
Cur_OfficialRate – курс*
 */