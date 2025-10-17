package com.example.tms_diplom.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.tms_diplom.data.db.entities.ConvertibleCurrencyEntity
import com.example.tms_diplom.data.db.entities.RateEntity

@Database(entities = [RateEntity::class, ConvertibleCurrencyEntity::class], version = 1)
abstract class RateDatabase : RoomDatabase() {

    abstract fun getRateDao(): RateDao

}