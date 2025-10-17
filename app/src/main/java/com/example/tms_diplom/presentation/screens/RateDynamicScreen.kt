package com.example.tms_diplom.presentation.screens

import android.graphics.Paint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import co.yml.charts.axis.AxisData
import co.yml.charts.axis.Gravity
import co.yml.charts.common.model.Point
import co.yml.charts.ui.linechart.LineChart
import co.yml.charts.ui.linechart.model.GridLines
import co.yml.charts.ui.linechart.model.IntersectionPoint
import co.yml.charts.ui.linechart.model.Line
import co.yml.charts.ui.linechart.model.LineChartData
import co.yml.charts.ui.linechart.model.LinePlotData
import co.yml.charts.ui.linechart.model.LineStyle
import co.yml.charts.ui.linechart.model.LineType
import co.yml.charts.ui.linechart.model.SelectionHighlightPoint
import co.yml.charts.ui.linechart.model.SelectionHighlightPopUp
import com.example.tms_diplom.R
import com.example.tms_diplom.domen.models.RateShortModel
import com.example.tms_diplom.presentation.viewmodels.RateDynamicViewModel

const val CHART_PADDING = 80
const val CHART_AXIS_PADDING = 35
const val DESCRIPTION_FONT = 28

@Composable
fun RateDynamicScreen(
    curID: Int,
    viewModel: RateDynamicViewModel = hiltViewModel()
) {

    LaunchedEffect(Unit) {
        viewModel.getCurrencyDescription(curID)
        viewModel.getRateDynamic(curID, viewModel.getStartDate(), viewModel.getEndDate())
    }

    val openDialog by viewModel.openDialog.collectAsState()
    if (openDialog) {
        DateRangePickerDialog(
            startDate = viewModel.getStartDate(),
            endDate = viewModel.getEndDate(),
            onSetClick = { startMilli, endMilli -> viewModel.getRateDynamic(curID, startMilli, endMilli) },
            onCloseDialog = { viewModel.closeDialog() }
        )
    } else {
        Column {
            val currencyDescription by viewModel.currencyDescription.collectAsState()
            val rateDynamicModel by viewModel.rateDynamicModel.collectAsState()

            Text(currencyDescription, textAlign = TextAlign.Center, fontSize = DESCRIPTION_FONT.sp)

            TextButton(onClick = viewModel::openDialog) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_edit_calendar_24),
                    contentDescription = null
                )
                Text(viewModel.getPeriodText())
            }

            RateDynamicChart(
                rateDynamicModel.values,
                viewModel::getXAxisLabel,
                viewModel::getYAxisLabel,
                viewModel::getPopUpLabel
            )
        }
    }
}

@Composable
fun RateDynamicChart(
    values: List<RateShortModel>,
    getXAxisLabel: (Int) -> String,
    getYAxisLabel: (Int) -> String,
    getPopUpLabel: (Int) -> String
) {

    if (values.isEmpty()) return

    val pointsData = values.mapIndexed { index, rate ->
        Point(index.toFloat(), rate.currentRate.toFloat())
    }

    val yAxisData = AxisData.Builder()
        .steps(RateDynamicViewModel.STEPS)
        .labelData(getYAxisLabel)
        .labelAndAxisLinePadding(CHART_AXIS_PADDING.dp)
        .build()

    val xAxisData = AxisData.Builder()
        .steps(values.size - 1)
        .labelData(getXAxisLabel)
        .axisStepSize(CHART_PADDING.dp)
        .build()

    val lineChartData = LineChartData(
        linePlotData = LinePlotData(
            lines = listOf(
                Line(
                    dataPoints = pointsData,
                    lineStyle = LineStyle(lineType = LineType.Straight()),
                    intersectionPoint = IntersectionPoint(),
                    selectionHighlightPoint = SelectionHighlightPoint(isHighlightLineRequired = false),
                    selectionHighlightPopUp = SelectionHighlightPopUp(
                        popUpLabel = { x, _ -> getPopUpLabel(x.toInt()) }
                    )
                )
            )
        ),
        gridLines = GridLines(),
        xAxisData = xAxisData,
        yAxisData = yAxisData,
        containerPaddingEnd = CHART_PADDING.dp
    )

    LineChart(
        modifier = Modifier.fillMaxSize(),
        lineChartData = lineChartData
    )
}