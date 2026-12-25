package gord.hamed.indicator

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

/**
 * A pager indicator whose segments grow by a constant [ratio]: with a ratio of 2 every segment
 * is twice as wide as the one before it. The active segment stretches as the pager is dragged.
 *
 * @param firstSegmentWidth width of the first segment. When the whole indicator does not fit,
 * all segments shrink together and keep their ratio.
 */
@Composable
public fun RatioIndicator(
    pagerState: PagerState,
    activeColor: Color,
    inactiveColor: Color,
    modifier: Modifier = Modifier,
    ratio: Float = 2f,
    firstSegmentWidth: Dp = 20.dp,
    height: Dp = 7.dp,
    spacing: Dp = 3.dp,
) {
    RatioIndicator(
        pageCount = pagerState.pageCount,
        position = { pagerState.currentPage + pagerState.currentPageOffsetFraction },
        activeColor = activeColor,
        inactiveColor = inactiveColor,
        modifier = modifier,
        ratio = ratio,
        firstSegmentWidth = firstSegmentWidth,
        height = height,
        spacing = spacing,
    )
}

/**
 * The same indicator without a pager, for example for an onboarding flow or a stepper.
 *
 * @param position current page, with the fraction of the way to the next one. It is read only
 * while drawing, so scrolling redraws the indicator without recomposing it.
 */
@Composable
public fun RatioIndicator(
    pageCount: Int,
    position: () -> Float,
    activeColor: Color,
    inactiveColor: Color,
    modifier: Modifier = Modifier,
    ratio: Float = 2f,
    firstSegmentWidth: Dp = 20.dp,
    height: Dp = 7.dp,
    spacing: Dp = 3.dp,
) {
    if (pageCount <= 0) return
    val segments = remember(pageCount, ratio) { RatioSegments(pageCount, ratio) }

    Canvas(
        modifier
            .semantics {
                val last = (pageCount - 1).toFloat()
                progressBarRangeInfo = ProgressBarRangeInfo(
                    current = position().coerceIn(0f, last),
                    range = 0f..last,
                    steps = (pageCount - 2).coerceAtLeast(0),
                )
            }
            .size(segments.totalWidth(firstSegmentWidth.value, spacing.value).dp, height)
    ) {
        val gap = spacing.toPx()
        repeat(pageCount) { page ->
            drawSegment(segments.at(page.toFloat(), size.width, gap), inactiveColor)
        }
        drawSegment(segments.at(position(), size.width, gap), activeColor)
    }
}

private fun DrawScope.drawSegment(segment: Segment, color: Color) {
    val left = if (layoutDirection == LayoutDirection.Rtl) {
        size.width - segment.start - segment.width
    } else {
        segment.start
    }
    drawRoundRect(
        color = color,
        topLeft = Offset(left, 0f),
        size = Size(segment.width, size.height),
        cornerRadius = CornerRadius(size.height / 2),
    )
}
