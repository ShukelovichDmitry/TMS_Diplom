package com.example.tms_diplom.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.tms_diplom.R
import com.example.tms_diplom.domen.models.CurrencyModel
import com.example.tms_diplom.presentation.viewmodels.ConverterViewModel

const val LIST_WEIGHT = .95f
const val SAVE_BTN_WEIGHT = .05f

@Composable
fun CurrencyListDialog(
    currencyList: List<CurrencyModel>,
    getBackgroundColor: (Boolean) -> Color,
    selectCurrency: (Int, Boolean) -> Unit,
    renewCurrencyList: () -> Unit,
    onCloseDialog: () -> Unit
) {
    val editTextPadding = dimensionResource(R.dimen.edit_text_padding_5)

    Dialog(onDismissRequest = onCloseDialog) {
        Column(modifier = Modifier.background(Color.White)) {
            LazyColumn(modifier = Modifier.weight(LIST_WEIGHT)) {
                itemsIndexed(currencyList) { index, currency ->
                    var isConvertible by remember { mutableStateOf(currency.isConvertible) }
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .background(getBackgroundColor(isConvertible))
                            .clickable {
                                selectCurrency(index, !isConvertible)
                                isConvertible = !isConvertible
                            }) {
                        Text(
                            currency.curAbbreviation,
                            modifier = Modifier.padding(editTextPadding)
                        )
                        Text(currency.curName, modifier = Modifier.padding(editTextPadding))
                    }
                }
            }
            TextButton(
                onClick = renewCurrencyList,
                modifier = Modifier.weight(SAVE_BTN_WEIGHT)
            ) {
                Text(text = stringResource(R.string.confirm))
            }
        }
    }
}