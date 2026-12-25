package gord.hamed.indicator

import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.test.assertRangeInfoEquals
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class RatioIndicatorTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun `takes the width of its segments and reports the page`() {
        show(Modifier)
        compose.onNodeWithTag(TAG)
            .assertWidthIsEqualTo(80.dp)
            .assertRangeInfoEquals(ProgressBarRangeInfo(1f, 0f..2f, steps = 1))
    }

    @Test
    fun `follows the width of the modifier`() {
        show(Modifier.width(40.dp))
        compose.onNodeWithTag(TAG).assertWidthIsEqualTo(40.dp)
    }

    private fun show(modifier: Modifier) = compose.setContent {
        RatioIndicator(
            pageCount = 3,
            position = { 1f },
            activeColor = Color.Blue,
            inactiveColor = Color.LightGray,
            modifier = modifier.testTag(TAG),
            firstSegmentWidth = 10.dp,
            spacing = 5.dp,
        )
    }

    private companion object {
        const val TAG = "indicator"
    }
}
