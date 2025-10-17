package com.example.tms_diplom.presentation.viewmodels

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tms_diplom.data.db.entities.ConvertibleCurrencyEntity
import com.example.tms_diplom.domen.models.ConverterModel
import com.example.tms_diplom.domen.models.CurrencyModel
import com.example.tms_diplom.domen.usecases.AddConvertibleCurrenciesUseCase
import com.example.tms_diplom.domen.usecases.ConvertUseCase
import com.example.tms_diplom.domen.usecases.GetCurrenciesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ConverterViewModel @Inject constructor(
    private val getCurrencies: GetCurrenciesUseCase,
    private val convertUseCase: ConvertUseCase,
    private val addConvertibleCurrenciesUseCase: AddConvertibleCurrenciesUseCase
): ViewModel() {

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, exception ->
        println("Возникло исключение в ConverterViewModel. $exception")
    }

    private var _currencyList = MutableStateFlow(emptyList<CurrencyModel>())
    val currencyList = _currencyList.asStateFlow()

    private val _converterModel = MutableStateFlow(ConverterModel())
    val converterModel = _converterModel.asStateFlow()

    private val _openDialog = MutableStateFlow(false)
    val openDialog = _openDialog.asStateFlow()

    init {
        viewModelScope.launch(coroutineExceptionHandler) {
            _converterModel.update { convertUseCase.invoke(1.0) }
        }
    }

    fun selectCurrency(index: Int, isConvertible: Boolean) {
        _currencyList.value[index].isConvertible = isConvertible
    }

    fun renewCurrencyList() {
        viewModelScope.launch(coroutineExceptionHandler) {
            addConvertibleCurrenciesUseCase.invoke(
                _currencyList.value.filter { it.isConvertible }.map {
                    ConvertibleCurrencyEntity(it.curID)
                }
            )
            _converterModel.update { convertUseCase.invoke(_converterModel.value.valueStr.toDouble()) }
            closeDialog()
        }
    }

    fun openDialog() {
        viewModelScope.launch(coroutineExceptionHandler) {
            _currencyList.update { getCurrencies.invoke() }
            _openDialog.update { true }
        }
    }

    fun closeDialog() {
        _openDialog.update { false }
    }

    fun getBackgroundColor(isConvertible: Boolean): Color {
        var result = Color.White
        if (isConvertible) result = Color.Cyan
        return result
    }

    fun convert(newValueStr: String) {
        val value = if (newValueStr.isEmpty()) 0.0
                    else newValueStr.toDoubleOrNull()
        if (value == null) return

        viewModelScope.launch(coroutineExceptionHandler) {
            _converterModel.update { convertUseCase.invoke(value) }
        }
    }
}