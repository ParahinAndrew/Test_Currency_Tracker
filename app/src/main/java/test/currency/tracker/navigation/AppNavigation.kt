package test.currency.tracker.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import test.currency.tracker.core.ui.theme.LightColorScheme
import test.currency.tracker.features.filters.presentation.FiltersScreen
import test.currency.tracker.features.filters.presentation.FiltersScreenDestination

@Composable
fun AppNavigation() {

    val rootNavController = rememberNavController()

    NavHost(
        modifier = Modifier.fillMaxSize().background(LightColorScheme.background),
        navController = rootNavController,
        startDestination = BottomBarDestination
    ) {
        composable<BottomBarDestination> {
            BottomBarGraph(rootNavController)
        }

        composable<FiltersScreenDestination> {
            FiltersScreen {
                rootNavController.popBackStack()
            }
        }
    }
}
