package test.currency.tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import test.currency.tracker.core.ui.theme.TestCurrencyTrackerTheme
import test.currency.tracker.navigation.AppNavigation


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            TestCurrencyTrackerTheme {
                AppNavigation()
            }
        }
    }
}

