package com.example.tms_diplom.domen.models

import com.example.tms_diplom.data.db.entities.RateEntity

class RateModel(
    val curAbbreviation: String,
    val currentRate: Double
) {
    constructor(rate: RateEntity) : this(rate.curAbbreviation, rate.currentRate)
}