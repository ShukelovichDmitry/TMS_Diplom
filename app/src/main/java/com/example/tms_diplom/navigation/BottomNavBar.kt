package com.example.tms_diplom.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.tms_diplom.R

data class BottomNavBarItem(
    val route: String,
    val name: String,
    val iconResId: Int
)

@Composable
fun BottomNavBar(navController: NavHostController) {
    val navigationBarItems = listOf(
        BottomNavBarItem(RATE_LIST, stringResource(R.string.currency_rates), R.drawable.ic_currency_exchange_24),
        BottomNavBarItem(CONVERTER, stringResource(R.string.currency_converter), R.drawable.ic_calculate_24)
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route.orEmpty()

    NavigationBar {
        navigationBarItems.forEach { navigationBarItem ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(navigationBarItem.iconResId),
                        contentDescription = null
                    )
                },
                selected = currentRoute.equals(navigationBarItem.route),
                label = { Text(text = navigationBarItem.name) },
                onClick = {
                    navController.navigate(navigationBarItem.route){
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}