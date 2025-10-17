package com.example.tms_diplom.data

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

class StringResource(
    @StringRes val resId: Int,
    vararg val args: Any
) {
    @Composable
    fun asString(): String = stringResource(resId, *args)
}