package com.example.tms_diplom.data.api

data class Rate (
    val Cur_ID: Int,
    val Date: String,
    val Cur_Abbreviation: String,
    val Cur_Scale: Int,
    val Cur_Name: String,
    val Cur_OfficialRate: Double
)

/*
Cur_ID – внутренний код
Date – дата, на которую запрашивается курс
Cur_Abbreviation – буквенный код
Cur_Scale – количество единиц иностранной валюты
Cur_Name – наименование валюты на русском языке во множественном, либо в единственном числе, в зависимости от количества единиц
Cur_OfficialRate – курс
*/