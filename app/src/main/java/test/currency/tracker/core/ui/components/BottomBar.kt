package test.currency.tracker.core.ui.components

import test.currency.tracker.R
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import test.currency.tracker.core.ui.theme.LightColorScheme
import test.currency.tracker.features.currencies.presentation.CurrenciesScreenDestination
import test.currency.tracker.features.favorites.presentation.FavoritesScreenDestination


@Composable
fun BottomBar(
    navController: NavController
) {
    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentDestination = backStackEntry
        ?.destination
        ?.route

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(68.dp)
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        BottomBarSegment(
            modifier = Modifier.weight(1f),
            selected = currentDestination ==
                    CurrenciesScreenDestination::class.qualifiedName,
            label = "Currencies",
            iconRes = R.drawable.ic_currencies_24,
            onClick = {
                navController.navigate(CurrenciesScreenDestination) {
                    popUpTo(CurrenciesScreenDestination) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )

        BottomBarSegment(
            modifier = Modifier.weight(1f),
            selected = currentDestination ==
                    FavoritesScreenDestination::class.qualifiedName,
            label = "Favorites",
            iconRes = R.drawable.ic_favorites_24,
            onClick = {
                navController.navigate(FavoritesScreenDestination) {
                    popUpTo(CurrenciesScreenDestination) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )
    }
}



@Composable
private fun BottomBarSegment(
    modifier: Modifier = Modifier,
    selected: Boolean,
    label: String,
    @DrawableRes iconRes: Int,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .height(68.dp)
            .clickable(onClick = onClick),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .height(32.dp)
                .width(if (selected) 64.dp else 32.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    if (selected) LightColorScheme.secondaryContainer
                    else Color.Transparent
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = label,
                tint = if (selected)
                    LightColorScheme.primary
                else
                    LightColorScheme.secondary,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (selected)
                FontWeight.SemiBold
            else
                FontWeight.Medium,
            color = if (selected)
                LightColorScheme.primary
            else
                LightColorScheme.secondary,
            textAlign = TextAlign.Center
        )
    }
}
