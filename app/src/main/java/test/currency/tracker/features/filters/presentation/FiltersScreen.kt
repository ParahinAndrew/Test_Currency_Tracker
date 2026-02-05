package test.currency.tracker.features.filters.presentation

import android.annotation.SuppressLint
import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlinx.serialization.Serializable
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import test.currency.tracker.R
import test.currency.tracker.core.common.SortOption
import test.currency.tracker.core.ui.components.MainButton
import test.currency.tracker.core.ui.components.Title
import test.currency.tracker.core.ui.theme.AppTypography
import test.currency.tracker.core.ui.theme.LightColorScheme
import test.currency.tracker.features.filters.presentation.mvi.FiltersScreenAction
import test.currency.tracker.features.filters.presentation.mvi.FiltersScreenSideEffect
import test.currency.tracker.features.filters.presentation.mvi.FiltersScreenState


@Serializable
data object FiltersScreenDestination

@Composable
fun FiltersScreen(
    modifier: Modifier = Modifier,
    viewModel: FiltersScreenViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.collectAsState()

    FiltersScreenContent(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        state = state,
        action = viewModel::dispatch
    )

    viewModel.collectSideEffect { effect ->
        when (effect) {
            FiltersScreenSideEffect.NavigateBack -> onBack()
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun FiltersScreenContent(
    modifier: Modifier = Modifier,
    state: FiltersScreenState,
    action: (FiltersScreenAction) -> Unit
) {

    Scaffold(
        modifier = modifier,
        topBar = {
            FiltersScreenTopBar(
                onBack = { action(FiltersScreenAction.ToBack) }
            )
        },
        contentWindowInsets = WindowInsets.systemBars
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 0.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Sort by".uppercase(),
                style = AppTypography.labelMedium,
                color = LightColorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(12.dp))

            SortOptions(
                selected = state.selectedSort,
                onSelect = {
                    action(FiltersScreenAction.SelectSort(it))
                }
            )

            Spacer(modifier = Modifier.weight(1.toFloat()))

            // Нижняя кнопка, прижата к низу
            MainButton(
                modifier = Modifier.fillMaxWidth(),
                text = "Apply",
                onClick = {
                    action(FiltersScreenAction.ApplyFilters)
                }
            )
        }
    }


}

@Composable
fun FiltersScreenTopBar(
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = LightColorScheme.surface)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .padding(4.dp, 0.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = R.drawable.ic_back_48),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .clickable {
                        onBack()
                    }
            )

            Spacer(
                modifier = Modifier.width(4.dp)
            )

            Title("Filters")

        }

        Spacer(
            modifier = Modifier
                .height(1.dp)
                .fillMaxWidth()
                .background(LightColorScheme.outline)
        )
    }


}

@Composable
private fun SortOptions(
    selected: SortOption,
    onSelect: (SortOption) -> Unit
) {
    Column {
        SortOption.entries.forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelect(option) },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = option.title,
                    style = AppTypography.bodyLarge,
                    color = LightColorScheme.onTertiary
                )

                Spacer(Modifier.weight(1f))

                RadioButton(
                    selected = option == selected,
                    onClick = { onSelect(option) },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = LightColorScheme.primary,
                        unselectedColor = LightColorScheme.onSurfaceVariant
                    )
                )
            }
        }
    }
}



@Preview(
    showSystemUi = true,
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "Filters Light Theme"
)
@Composable
fun FiltersScreenPreviewLight() {
    MaterialTheme {
        FiltersScreenContent(
            state = FiltersScreenState(
                selectedSort = SortOption.CODE_A_Z
            ),
            action = {}
        )
    }
}

@Preview(
    showSystemUi = true,
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Filters Dark Theme"
)
@Composable
fun FiltersScreenPreviewDark() {
    MaterialTheme {
        FiltersScreenContent(
            state = FiltersScreenState(
                selectedSort = SortOption.CODE_A_Z
            ),
            action = {}
        )
    }
}