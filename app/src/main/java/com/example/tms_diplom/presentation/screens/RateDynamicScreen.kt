package com.example.tms_diplom.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import co.yml.charts.axis.AxisData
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

            Text(
                currencyDescription,
                textAlign = TextAlign.Center,
                fontSize = dimensionResource(R.dimen.description_font_28).value.sp
            )

            TextButton(onClick = viewModel::openDialog) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_edit_calendar_24),
                    contentDescription = null
                )
                Text(viewModel.getPeriodText())
            }

            RateDynamicChart(
                rateDynamicModel.values,
                viewModel::getYAxisLabel
            )
        }
    }
}

@Composable
fun RateDynamicChart(
    values: List<RateShortModel>,
    getYAxisLabel: (Int) -> Double
) {
    val chartPadding = dimensionResource(R.dimen.chart_padding_80)
    val chartAxisPadding = dimensionResource(R.dimen.chart_axis_padding_35)

    val rateFormat = stringResource(R.string.rate_format)
    val labelFormat = stringResource(R.string.label_format)

    if (values.isEmpty()) return

    val pointsData = values.mapIndexed { index, rate ->
        Point(index.toFloat(), rate.currentRate.toFloat())
    }

    val yAxisData = AxisData.Builder()
        .steps(RateDynamicViewModel.STEPS)
        .labelData{ index -> rateFormat.format(getYAxisLabel(index)) }
        .labelAndAxisLinePadding(chartAxisPadding)
        .build()

    val xAxisData = AxisData.Builder()
        .steps(values.size - 1)
        .labelData { index ->
            if (index == 0) ""
            else values[index].date
        }
        .axisStepSize(chartPadding)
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
                        popUpLabel = { x, _ ->
                            val index = x.toInt()
                            labelFormat.format(values[index].date, values[index].currentRate)
                        }
                    )
                )
            )
        ),
        gridLines = GridLines(),
        xAxisData = xAxisData,
        yAxisData = yAxisData,
        containerPaddingEnd = chartPadding
    )

    LineChart(
        modifier = Modifier.fillMaxSize(),
        lineChartData = lineChartData
    )
}