package com.example.tms_diplom.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import android.icu.util.Calendar
import javax.inject.Inject

val Context.dataStore by preferencesDataStore(name = "datastore_prefs")

class LastUpdateDate @Inject constructor(private val context: Context) {

    companion object {
        private val FIRST_DAY = "1970-01-01"
        private val LAST_DAILY_UPDATE_DATE_KEY = stringPreferencesKey("datastore_last_daily_update_date")
        private val LAST_MONTHLY_UPDATE_DATE_KEY = stringPreferencesKey("datastore_last_monthly_update_date")
    }

    private suspend fun getLastDailyUpdate(): LocalDate {
        return context.dataStore.data.map {
            LocalDate.parse(it[LAST_DAILY_UPDATE_DATE_KEY] ?: FIRST_DAY)
        }.first()
    }

    private suspend fun getLastMonthlyUpdate(): LocalDate {
        return context.dataStore.data.map {
            LocalDate.parse(it[LAST_MONTHLY_UPDATE_DATE_KEY] ?: FIRST_DAY)
        }.first()
    }

    suspend fun setMonthlyUpdate() {
        context.dataStore.edit {
            it[LAST_MONTHLY_UPDATE_DATE_KEY] = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
        }
    }

    suspend fun isMonthlyUpdate() : Boolean {
        val lastUpdateMonth = getLastMonthlyUpdate()
        val currentDate = LocalDate.now()
        return !Calendar.getInstance().isWeekend &&
                !currentDate.isEqual(LocalDate.of(currentDate.year, 5, 1)) &&
                currentDate.isAfter(LocalDate.of(currentDate.year, 1, 2)) &&
                currentDate.year * 12 + currentDate.monthValue > lastUpdateMonth.year * 12 + lastUpdateMonth.monthValue ||
                lastUpdateMonth.year == 1970
    }

    suspend fun setDailyUpdate() {
        context.dataStore.edit {
            it[LAST_DAILY_UPDATE_DATE_KEY] = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
        }
    }

    suspend fun isDailyUpdate() : Boolean {
        val lastUpdateDay = getLastDailyUpdate()
        val currentDate = LocalDate.now()
        return !Calendar.getInstance().isWeekend &&
                !currentDate.isEqual(LocalDate.of(currentDate.year, 5, 1)) &&
                currentDate.isAfter(LocalDate.of(currentDate.year, 1, 2)) &&
                currentDate.isAfter(lastUpdateDay) ||
                lastUpdateDay.year == 1970
    }
}