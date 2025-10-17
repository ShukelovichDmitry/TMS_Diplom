package com.example.tms_diplom.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.tms_diplom.R
import com.example.tms_diplom.presentation.viewmodels.ConverterViewModel

const val ABR_WEIGHT = .1f
const val EDIT_TEXT_WEIGHT = .9f

@Composable
fun ConverterScreen(viewModel: ConverterViewModel = hiltViewModel()) {
    val textFiledColors = TextFieldDefaults.colors().copy(
        disabledTextColor = Color.Black,
        unfocusedContainerColor = Color.Transparent,
        focusedContainerColor = Color.Transparent,
        disabledContainerColor = Color.Transparent,
    )

    val openDialog by viewModel.openDialog.collectAsState()
    if (openDialog) {
        val currencyList by viewModel.currencyList.collectAsState()
        CurrencyListDialog(
            currencyList = currencyList,
            selectCurrency = viewModel::selectCurrency,
            renewCurrencyList = viewModel::renewCurrencyList,
            getBackgroundColor = viewModel::getBackgroundColor,
            onCloseDialog = viewModel::closeDialog
        )
    } else {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val converterModel by viewModel.converterModel.collectAsState()

            val rateFormat = stringResource(R.string.rate_format)
            val editTextBottomPadding = dimensionResource(R.dimen.edit_text_bottom_padding_20)

            TextButton(onClick = { viewModel.openDialog() }) {
                Text(stringResource(R.string.choose_currencies))
            }
            LazyColumn {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            stringResource(R.string.byn),
                            modifier = Modifier.weight(ABR_WEIGHT)
                        )
                        TextField(
                            value = converterModel.valueStr,
                            onValueChange = { newValueStr ->
                                viewModel.convert(newValueStr)
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            colors = textFiledColors,
                            modifier = Modifier.weight(EDIT_TEXT_WEIGHT)
                                .padding(bottom = editTextBottomPadding)
                        )
                    }
                }
                items(converterModel.convertedValueList) { convertedValue ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(convertedValue.curAbbreviation, modifier = Modifier.weight(ABR_WEIGHT))
                        TextField(
                            value = rateFormat.format(convertedValue.currentRate),
                            onValueChange = {},
                            enabled = false,
                            colors = textFiledColors,
                            modifier = Modifier.weight(EDIT_TEXT_WEIGHT)
                        )
                    }
                }
            }
        }
    }
}