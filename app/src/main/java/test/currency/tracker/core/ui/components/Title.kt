package test.currency.tracker.core.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import test.currency.tracker.core.ui.theme.AppTypography
import test.currency.tracker.core.ui.theme.LightColorScheme

@Composable
fun Title(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = LightColorScheme.onSurface,
    textAlign: TextAlign? = null,
    maxLines: Int = 1,
    overflow: TextOverflow = TextOverflow.Ellipsis
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = AppTypography.headlineSmall,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow
    )
}
