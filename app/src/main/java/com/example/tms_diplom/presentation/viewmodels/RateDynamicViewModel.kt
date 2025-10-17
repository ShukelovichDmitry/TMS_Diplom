package com.example.tms_diplom.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tms_diplom.domen.models.RateDynamicModel
import com.example.tms_diplom.domen.usecases.GetCurrencyUseCase
import com.example.tms_diplom.domen.usecases.GetRateDynamicUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import javax.inject.Inject

@HiltViewModel
class RateDynamicViewModel @Inject constructor(
    private val getCurrency: GetCurrencyUseCase,
    private val getRateDynamic: GetRateDynamicUseCase
): ViewModel() {
    companion object {
        const val MILLIS_IN_DAY = 1000 * 60 * 60 * 24L
        const val MILLIS_IN_YEAR = 365 * MILLIS_IN_DAY
        const val STEPS = 7
        const val RATE_FORMAT = "%.4f"
        const val LABEL_FORMAT = "Курс на %s: %.4f"
    }

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, exception ->
        println("Возникло исключение в RateDynamicViewModel. $exception")
    }

    private val _currencyDescription = MutableStateFlow("")
    val currencyDescription = _currencyDescription.asStateFlow()

    private val _openDialog = MutableStateFlow(false)
    val openDialog = _openDialog.asStateFlow()

    private val _rateDynamicModel = MutableStateFlow(RateDynamicModel())
    val rateDynamicModel = _rateDynamicModel.asStateFlow()

    fun openDialog() {
        _openDialog.update { true }
    }

    fun closeDialog() {
        _openDialog.update { false }
    }

    fun getStartDate() = rateDynamicModel.value.startDate.toEpochDay() * MILLIS_IN_DAY

    fun getEndDate() = rateDynamicModel.value.endDate.toEpochDay() * MILLIS_IN_DAY

    fun getPeriodText() =
        rateDynamicModel.value.startDate.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)) + " - " +
                rateDynamicModel.value.endDate.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT))

    fun getCurrencyDescription(curId: Int) {
        viewModelScope.launch(coroutineExceptionHandler) {
            val currencyEntity = getCurrency.invoke(curId)
            _currencyDescription.update {
                "${currencyEntity.curAbbreviation} ${currencyEntity.curName}"
            }
        }
    }

    fun getRateDynamic(curId: Int, startMilli: Long, endMilli: Long): Boolean {
        if (endMilli - startMilli > MILLIS_IN_YEAR)
            return false

        viewModelScope.launch(coroutineExceptionHandler) {
            val startDate = LocalDate.ofEpochDay(startMilli / MILLIS_IN_DAY)
            val endDate = LocalDate.ofEpochDay(endMilli / MILLIS_IN_DAY)
            val newRateDynamic = getRateDynamic.invoke(curId, startDate, endDate)

            val yAxisMin = newRateDynamic.minOf { rate -> rate.currentRate }
            val yAxisMax = newRateDynamic.maxOf { rate -> rate.currentRate }

            _rateDynamicModel.update {
                RateDynamicModel(
                    startDate = startDate,
                    endDate = endDate,
                    values = newRateDynamic,
                    yAxisMin = yAxisMin,
                    yAxisMax = yAxisMax
                )
            }
        }

        return true
    }

    fun getXAxisLabel(index: Int): String {
        if (index == 0) return ""

        return _rateDynamicModel.value.values[index].date
    }

    fun getYAxisLabel(index: Int): String {
        val yAxisMax = _rateDynamicModel.value.yAxisMax
        val yAxisMin = _rateDynamicModel.value.yAxisMin

        if (index == 0) return RATE_FORMAT.format(yAxisMin)
        if (index == STEPS) return RATE_FORMAT.format(yAxisMax)

        return RATE_FORMAT.format((yAxisMax - yAxisMin) * index / STEPS + yAxisMin)
    }

    fun getPopUpLabel(index: Int): String {
        val value = _rateDynamicModel.value.values[index]

        val rate = value.currentRate
        val date = value.date

        return LABEL_FORMAT.format(date, rate)
    }
}














