package com.example.tms_diplom.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.tms_diplom.data.api.Rate
import java.util.Date

@Entity("rates")
data class RateEntity(
    @PrimaryKey(autoGenerate = false) val curID: Int,
    val curAbbreviation: String,
    val curScale: Int,
    val curName: String,
    val currentRate: Double
) {
    constructor(rate: Rate) :
        this(
            curID = rate.Cur_ID,
            curAbbreviation = rate.Cur_Abbreviation,
            curScale = rate.Cur_Scale,
            curName = rate.Cur_Name,
            currentRate = rate.Cur_OfficialRate
        )
}