package com.example.tms_diplom.domen.models

class ConverterModel(
    val valueStr: String = "1.0",
    val rateList: List<RateModel> = emptyList(),
    val convertedValueList: List<RateModel> = emptyList()
)