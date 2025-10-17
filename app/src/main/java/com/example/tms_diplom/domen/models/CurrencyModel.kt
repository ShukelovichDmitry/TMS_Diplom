package com.example.tms_diplom.domen.models

class CurrencyModel(
    val curID: Int,
    val curAbbreviation: String,
    val curName: String,
    var isConvertible: Boolean
)