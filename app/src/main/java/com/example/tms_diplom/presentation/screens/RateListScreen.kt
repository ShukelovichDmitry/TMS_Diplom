package com.example.tms_diplom.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.tms_diplom.R
import com.example.tms_diplom.presentation.viewmodels.RateListViewModel

const val NAME_WEIGHT = .45f
const val COUNT_WEIGHT = .2f
const val CODE_WEIGHT = .15f
const val RATE_WEIGHT = .15f

@Composable
fun RateListScreen(
    goToRateDynamic: (Int) -> Unit,
    viewModel: RateListViewModel = hiltViewModel()
) {
    val rateList by viewModel.rateList.collectAsState()

    val dividerThickness = dimensionResource(R.dimen.divider_thickness_2)

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.background(Color.LightGray)) {
                Text(stringResource(R.string.currency_name), modifier = Modifier.weight(NAME_WEIGHT))
                Text(stringResource(R.string.currency_scale), modifier = Modifier.weight(COUNT_WEIGHT))
                Text(stringResource(R.string.currency_code), modifier = Modifier.weight(CODE_WEIGHT))
                Text(stringResource(R.string.currency_current_official_rate), modifier = Modifier.weight(RATE_WEIGHT))
            }
            HorizontalDivider(thickness = dividerThickness, color = Color.Black)
        }
        items(rateList) { rate ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { goToRateDynamic(rate.curID) }
            ) {
                Text(rate.curName, modifier = Modifier.weight(NAME_WEIGHT))
                Text(rate.curScale.toString(), modifier = Modifier.weight(COUNT_WEIGHT), textAlign = TextAlign.End)
                Text(rate.curAbbreviation, modifier = Modifier.weight(CODE_WEIGHT))
                Text(rate.currentRate.toString(), modifier = Modifier.weight(RATE_WEIGHT))
            }
            HorizontalDivider(thickness = dividerThickness, color = Color.Black)
        }
    }
}