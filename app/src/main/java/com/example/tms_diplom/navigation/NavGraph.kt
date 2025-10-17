package com.example.tms_diplom.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tms_diplom.presentation.screens.ConverterScreen
import com.example.tms_diplom.presentation.screens.RateDynamicScreen
import com.example.tms_diplom.presentation.screens.RateListScreen

const val RATE_LIST = "rate_list"
const val CONVERTER = "converter"
const val RATE_DYNAMIC = "rate_dynamic"
const val CUR_ID = "cur_id"

@Composable
fun NavGraph(navController: NavHostController = rememberNavController()) {
    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = RATE_LIST,
            modifier = Modifier.padding(padding)
        ) {
            composable(RATE_LIST) {
                RateListScreen({ curID ->
                    navController.navigate("$RATE_DYNAMIC/$curID"){
                        launchSingleTop = true
                    }
                })
            }
            composable(route = CONVERTER) {
                ConverterScreen()
            }
            composable(
                route = "$RATE_DYNAMIC/{$CUR_ID}",
                arguments = listOf(navArgument(CUR_ID) { type = NavType.IntType })
            ) {
                val curID = it.arguments?.getInt(CUR_ID) ?: 0
                if (curID == 0) {
                    navController.popBackStack()
                }
                RateDynamicScreen(curID)
            }
        }
    }

}