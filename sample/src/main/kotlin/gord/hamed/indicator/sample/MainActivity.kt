package gord.hamed.indicator.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import gord.hamed.indicator.RatioIndicator

private const val PAGES = 4

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                Demo()
            }
        }
    }
}

@Composable
private fun Demo() {
    val pagerState = rememberPagerState { PAGES }
    var ratio by rememberSaveable { mutableFloatStateOf(2f) }

    Scaffold { padding ->
        Column(
            Modifier.padding(padding).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            HorizontalPager(pagerState, Modifier.weight(1f)) { page ->
                Box(
                    Modifier.fillMaxSize().padding(24.dp).background(MaterialTheme.colorScheme.secondaryContainer),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("Page ${page + 1}", style = MaterialTheme.typography.headlineMedium)
                }
            }
            RatioIndicator(
                pagerState,
                activeColor = MaterialTheme.colorScheme.primary,
                inactiveColor = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier.padding(horizontal = 24.dp),
                ratio = ratio,
            )
            Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
                Text("Ratio: %.1f".format(ratio))
                Slider(ratio, onValueChange = { ratio = it }, valueRange = 0.5f..3f)
            }
        }
    }
}
