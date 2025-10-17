package com.example.tms_diplom.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("convertible_currency")
data class ConvertibleCurrencyEntity(
    @PrimaryKey(autoGenerate = false) val curID: Int
)