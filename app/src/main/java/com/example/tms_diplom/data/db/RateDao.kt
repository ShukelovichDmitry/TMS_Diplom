package com.example.tms_diplom.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tms_diplom.data.db.entities.ConvertibleCurrencyEntity
import com.example.tms_diplom.data.db.entities.RateEntity
import com.example.tms_diplom.domen.models.CurrencyModel

@Dao
interface RateDao {
    @Query("SELECT * FROM rates")
    fun getRates(): List<RateEntity>

    @Query("SELECT * FROM rates WHERE curID = :id")
    fun getRate(id: Int): RateEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertRates(rates: List<RateEntity>)

    @Query("SELECT rates.curID, rates.curAbbreviation, rates.curName, " +
            "CASE WHEN convertible_currency.curID IS NOT NULL THEN true " +
            "ELSE false " +
            "END AS isConvertible " +
            "FROM rates " +
            "LEFT JOIN convertible_currency ON rates.curID = convertible_currency.curID")
    fun getCurrencies(): List<CurrencyModel>

    @Query("SELECT rates.curID, rates.curAbbreviation, rates.curName, false AS isConvertible " +
            "FROM rates " +
            "WHERE rates.curID = :curId")
    fun getCurrency(curId: Int): CurrencyModel

    @Query("SELECT rates.* FROM rates " +
            "INNER JOIN convertible_currency ON rates.curID = convertible_currency.curID")
    fun getConvertibleCurrenciesRates(): List<RateEntity>

    @Insert
    fun insertCurrencies(currencyList: List<ConvertibleCurrencyEntity>)

    @Query("DELETE FROM convertible_currency")
    fun deleteCurrencies()
}