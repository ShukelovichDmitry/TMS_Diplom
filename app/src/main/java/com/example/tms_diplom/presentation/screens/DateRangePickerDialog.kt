package com.example.tms_diplom.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerFormatter
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.DateRangePickerDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.tms_diplom.R

const val DEFAULT_LOCAL_DATE = 0L
const val CALENDAR_WEIGHT = .95F

@Composable
fun DateRangePickerDialog(
    startDate: Long,
    endDate: Long,
    onSetClick: (Long, Long) -> Boolean,
    onCloseDialog: () -> Unit
) {
    val context = LocalContext.current

    val dateRangePickerState = rememberDateRangePickerState(
        initialSelectedStartDateMillis = startDate,
        initialSelectedEndDateMillis = endDate,
    )

    val dateFormat = stringResource(R.string.date_format)
    val datePadding = dimensionResource(R.dimen.date_padding_12)

    val dateFormatter = remember { DatePickerDefaults.dateFormatter(
        selectedDateSkeleton = dateFormat
    ) }

    Dialog(onDismissRequest = onCloseDialog) {
        Column(modifier = Modifier.background(Color.White)) {
            DateRangePicker(
                modifier = Modifier.weight(CALENDAR_WEIGHT),
                state = dateRangePickerState,
                colors = DatePickerDefaults.colors(containerColor = Color.White),
                dateFormatter = dateFormatter,
                title = {},
                headline = {
                    DateRangePickerDefaults.DateRangePickerHeadline(
                        selectedStartDateMillis = dateRangePickerState.selectedStartDateMillis,
                        selectedEndDateMillis = dateRangePickerState.selectedEndDateMillis,
                        displayMode = dateRangePickerState.displayMode,
                        dateFormatter = dateFormatter,
                        modifier = Modifier.padding(
                            start = datePadding,
                            bottom = datePadding
                        ),
                    )
                }
            )
            TextButton(onClick = {
                val startMilli = dateRangePickerState.selectedStartDateMillis ?: DEFAULT_LOCAL_DATE
                val endMilli = dateRangePickerState.selectedEndDateMillis ?: DEFAULT_LOCAL_DATE
                if (onSetClick(startMilli, endMilli)) {
                    onCloseDialog()
                } else {
                    Toast.makeText(context, R.string.invalid_period_selected, Toast.LENGTH_LONG).show()
                }
            }) {
                Text(stringResource(R.string.set_date))
            }
        }
    }
}