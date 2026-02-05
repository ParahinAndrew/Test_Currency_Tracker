package test.currency.tracker.core.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import test.currency.tracker.core.ui.theme.AppTypography
import test.currency.tracker.core.ui.theme.LightColorScheme


@Composable
fun MainButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        shape = RoundedCornerShape(100.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = LightColorScheme.primary,
            contentColor = LightColorScheme.onPrimary
        )
    ) {
        Text(
            text = text,
            style = AppTypography.labelLarge
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO, name = "MainButton Light Theme")
@Composable
fun MainButtonPreviewLight() {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = AppTypography
    ) {
        MainButton(
            text = "Click Me",
            onClick = {}
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "MainButton Dark Theme")
@Composable
fun MainButtonPreviewDark() {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = AppTypography
    ) {
        MainButton(
            text = "Click Me",
            onClick = {}
        )
    }
}