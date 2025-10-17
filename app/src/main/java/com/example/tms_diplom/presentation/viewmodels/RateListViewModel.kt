package com.example.tms_diplom.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tms_diplom.data.db.entities.RateEntity
import com.example.tms_diplom.domen.usecases.GetRatesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RateListViewModel @Inject constructor(
    private val getRates: GetRatesUseCase
): ViewModel() {
    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, exception ->
        println("Возникло исключение в RateListViewModel. $exception")
    }

    private val _rateList = MutableStateFlow<List<RateEntity>>(emptyList())
    val rateList = _rateList.asStateFlow()

    init {
        getRates()
    }

    fun getRates() {
        viewModelScope.launch(coroutineExceptionHandler) {
            _rateList.update { getRates.invoke() }
        }
    }
}