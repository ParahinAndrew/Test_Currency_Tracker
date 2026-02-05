package test.currency.tracker.features.favorites.presentation

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlinx.serialization.Serializable
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import test.currency.tracker.core.ui.components.CurrencyRateCard
import test.currency.tracker.core.ui.components.Title
import test.currency.tracker.core.ui.theme.LightColorScheme
import test.currency.tracker.features.favorites.presentation.mvi.FavoritesScreenAction
import test.currency.tracker.features.favorites.presentation.mvi.FavoritesScreenState

@Serializable
data object FavoritesScreenDestination

@Composable
fun FavoritesScreen(
    viewModel: FavoritesScreenViewModel = hiltViewModel(),
) {
    val state by viewModel.collectAsState()

    FavoritesScreenContent(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        state = state,
        action = viewModel::dispatch
    )

    viewModel.collectSideEffect { effect ->
        /*when (effect) {
            else -> {}
        }*/
    }
}

@Composable
fun FavoritesScreenContent(
    modifier: Modifier = Modifier,
    state: FavoritesScreenState,
    action: (FavoritesScreenAction) -> Unit
) {

    Scaffold(
        modifier = modifier,
        topBar = {
            FavoritesTopBar()
        },
        contentWindowInsets = WindowInsets.systemBars
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = state.favoriteItems,
                key = { "${it.baseCurrency}_${it.targetCurrency}" }
            ) { item ->

                CurrencyRateCard(
                    value = item.lastQuote?.toString() ?: "-",
                    textFrom = item.baseCurrency,
                    textFromIsVisible = true,
                    textTo = item.targetCurrency,
                    isFavorite = true,
                    onFavoriteClick = {
                        action(
                            FavoritesScreenAction.RemoveFavorite(
                                base = item.baseCurrency,
                                target = item.targetCurrency
                            )
                        )
                    }
                )
            }
        }
    }

}


@Composable
fun FavoritesTopBar() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = LightColorScheme.surface)
            .statusBarsPadding()
    ) {

        Title("Favorites", Modifier.padding(16.dp, 10.dp))

        Spacer(
            modifier = Modifier
                .height(1.dp)
                .fillMaxWidth()
                .background(LightColorScheme.outline)
        )


    }
}

@Preview(
    showSystemUi = true,
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "Favorites Light Theme"
)
@Composable
fun FavoritesScreenPreviewLight() {
    MaterialTheme {
        FavoritesScreenContent(
            state = FavoritesScreenState(),
            action = {}
        )
    }
}

@Preview(
    showSystemUi = true,
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Favorites Dark Theme"
)
@Composable
fun FavoritesScreenPreviewDark() {
    MaterialTheme {
        FavoritesScreenContent(
            state = FavoritesScreenState(),
            action = {}
        )
    }
}