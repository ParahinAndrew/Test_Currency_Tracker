package test.currency.tracker.features.currencies.presentation

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuItemColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.serialization.Serializable
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import test.currency.tracker.R
import test.currency.tracker.core.common.Currency
import test.currency.tracker.core.ui.components.CurrencyRateCard
import test.currency.tracker.core.ui.components.Title
import test.currency.tracker.core.ui.theme.AppTypography
import test.currency.tracker.core.ui.theme.LightColorScheme
import test.currency.tracker.features.currencies.presentation.mvi.CurrenciesScreenAction
import test.currency.tracker.features.currencies.presentation.mvi.CurrenciesScreenSideEffect
import test.currency.tracker.features.currencies.presentation.mvi.CurrenciesScreenState

@Serializable
data object CurrenciesScreenDestination

@Composable
fun CurrenciesScreen(
    viewModel: CurrenciesScreenViewModel = hiltViewModel(),
    navigateToFilter: () -> Unit
) {
    val state by viewModel.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.dispatch(CurrenciesScreenAction.LoadCurrenciesRates)
        }
    }

    CurrenciesScreenContent(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        state = state,
        action = viewModel::dispatch,
        snackbarHostState = snackbarHostState
    )

    viewModel.collectSideEffect { effect ->
        when (effect) {
            CurrenciesScreenSideEffect.NavigateToFilter -> {
                navigateToFilter()
            }

            is CurrenciesScreenSideEffect.ShowError -> {
                snackbarHostState.showSnackbar(
                    message = effect.msg,
                    withDismissAction = true
                )
            }
        }
    }
}

@Composable
fun CurrenciesScreenContent(
    modifier: Modifier = Modifier,
    state: CurrenciesScreenState,
    action: (CurrenciesScreenAction) -> Unit,
    snackbarHostState: SnackbarHostState
) {

    Scaffold(
        modifier = modifier,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        topBar = {
            CurrenciesTopBar(
                state = state,
                onSelectCurrency = { currency ->
                    action(CurrenciesScreenAction.SelectCurrency(currency))
                },
                onToggleDropdown = {
                    action(CurrenciesScreenAction.ToggleDropdown)
                },
                onNavigateToFilter = {
                    action(CurrenciesScreenAction.NavigateToFilter)
                }
            )
        },
        contentWindowInsets = WindowInsets.systemBars
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = state.currencies
            ) { item ->

                CurrencyRateCard(
                    value = item.rate.toString(),
                    textFromIsVisible = false,
                    textTo = item.currency.toString(),
                    isFavorite = item.isFavorite,
                    onFavoriteClick = {
                        action(
                            CurrenciesScreenAction.RemoveFromFavorites(
                                base = state.selectedCurrency, target = item.currency
                            )
                        )
                    }
                )
            }
        }

    }

}


@Composable
fun CurrenciesTopBar(
    state: CurrenciesScreenState,
    onSelectCurrency: (Currency) -> Unit,
    onNavigateToFilter: () -> Unit,
    onToggleDropdown: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(LightColorScheme.surface)
            .statusBarsPadding()
    ) {

        Title("Currencies", Modifier.padding(16.dp, 10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            @OptIn(ExperimentalMaterial3Api::class)
            ExposedDropdownMenuBox(
                expanded = state.isDropdownExpanded,
                onExpandedChange = { onToggleDropdown() },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        color = LightColorScheme.onSecondary,
                        shape = RoundedCornerShape(8.dp)
                    )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                        .border(
                            1.dp,
                            LightColorScheme.secondary,
                            RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = state.selectedCurrency.name,
                        style = AppTypography.bodyMedium,
                        color = LightColorScheme.onSecondaryContainer
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_down_24),
                        contentDescription = null,
                        modifier = Modifier
                            .size(20.dp)
                            .rotate(
                                if (state.isDropdownExpanded) 180f else 0f
                            ),
                        tint = LightColorScheme.primary
                    )
                }

                ExposedDropdownMenu(
                    modifier = Modifier
                        .background(LightColorScheme.background),
                    expanded = state.isDropdownExpanded,
                    onDismissRequest = onToggleDropdown,
                    matchAnchorWidth = true
                ) {
                    Currency.entries.forEach { currency ->

                        val isSelected = currency == state.selectedCurrency

                        DropdownMenuItem(
                            modifier = Modifier.background(
                                color = if (isSelected) LightColorScheme.primaryContainer else Color.Transparent
                            ),
                            text = {
                                Text(
                                    currency.name,
                                    style = AppTypography.bodyMedium,
                                    color = LightColorScheme.onSecondaryContainer
                                )
                            },
                            onClick = {
                                onSelectCurrency(currency)
                                onToggleDropdown()
                            }
                        )
                    }
                }
            }


            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = onNavigateToFilter,
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = LightColorScheme.onSecondary,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .border(
                        1.dp,
                        LightColorScheme.secondary,
                        RoundedCornerShape(
                            8.dp
                        )
                    )

            ) {
                Icon(
                    modifier = Modifier
                        .size(48.dp),
                    painter = painterResource(R.drawable.ic_filter_48),
                    contentDescription = "Filter",
                    tint = LightColorScheme.primary
                )
            }
        }
    }
}


@Preview(
    showSystemUi = true,
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "Currencies Light Theme"
)
@Composable
fun CurrenciesScreenPreviewLight() {
    MaterialTheme {
        CurrenciesScreenContent(
            state = CurrenciesScreenState(),
            action = {},
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            snackbarHostState = SnackbarHostState()
        )
    }
}

@Preview(
    showSystemUi = true,
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Currencies Dark Theme"
)
@Composable
fun CurrenciesScreenPreviewDark() {
    MaterialTheme {
        CurrenciesScreenContent(
            state = CurrenciesScreenState(),
            action = {},
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            snackbarHostState = SnackbarHostState()
        )
    }
}