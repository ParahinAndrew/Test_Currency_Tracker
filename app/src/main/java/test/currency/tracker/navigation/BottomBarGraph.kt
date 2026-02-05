package test.currency.tracker.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import test.currency.tracker.core.ui.components.BottomBar
import test.currency.tracker.features.currencies.presentation.CurrenciesScreen
import test.currency.tracker.features.currencies.presentation.CurrenciesScreenDestination
import test.currency.tracker.features.favorites.presentation.FavoritesScreen
import test.currency.tracker.features.favorites.presentation.FavoritesScreenDestination
import test.currency.tracker.features.filters.presentation.FiltersScreenDestination


@Serializable
data object BottomBarDestination

@Composable
fun BottomBarGraph(
    rootNavController: NavHostController
) {
    val bottomNavController = rememberNavController()

    Scaffold(
        bottomBar = { BottomBar(bottomNavController) }
    ) { paddingValues ->

        NavHost(
            navController = bottomNavController,
            startDestination = CurrenciesScreenDestination,
            modifier = Modifier.padding(paddingValues)
        ) {

            composable<CurrenciesScreenDestination> {
                CurrenciesScreen(
                    navigateToFilter = {
                        rootNavController.navigate(FiltersScreenDestination)
                    }
                )
            }

            composable<FavoritesScreenDestination> {
                FavoritesScreen()
            }
        }
    }
}

