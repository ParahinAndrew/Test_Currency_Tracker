package test.currency.tracker.core.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import test.currency.tracker.R
import test.currency.tracker.core.ui.theme.LightColorScheme

@Composable
fun CurrencyRateCard(
    value: String,
    textFrom: String = "",
    textFromIsVisible: Boolean,
    textTo: String,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = LightColorScheme.surfaceVariant,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Row {
            if (textFromIsVisible) {
                Text(text = "$textFrom/")
            }
            Text(text = textTo)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = value)

            Spacer(modifier = Modifier.width(16.dp))

            Icon(
                painter = if (isFavorite) painterResource(R.drawable.ic_favorite_on_24)
                else painterResource(R.drawable.ic_favorite_off_24),
                contentDescription = "Remove from favorites",
                tint = LightColorScheme.tertiary,
                modifier = Modifier
                    .size(24.dp)
                    .clickable(onClick = onFavoriteClick )
            )
        }
    }
}


@Preview(showBackground = true, name = "Light Theme")
@Composable
fun CustomCardPreviewLight() {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            background = Color.White
        )
    ) {
        Surface(
            modifier = Modifier.padding(16.dp)
        ) {
            CurrencyRateCard(
                value = "123",
                textTo = "RUB",
                textFrom = "USD",
                textFromIsVisible = true,
                onFavoriteClick = {},
                isFavorite = true,
            )
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Dark Theme"
)
@Composable
fun CustomCardPreviewDark() {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            background = Color(0xFF121212)
        )
    ) {
        Surface(
            modifier = Modifier.padding(16.dp)
        ) {
            CurrencyRateCard(
                value = "123",
                textTo = "RUB",
                textFrom = "USD",
                textFromIsVisible = false,
                onFavoriteClick = {},
                isFavorite = false
            )
        }
    }
}