package gord.hamed.indicator

import kotlin.math.floor
import kotlin.math.pow

internal data class Segment(val start: Float, val width: Float)

/**
 * Geometry of [count] segments in which each is [ratio] times as wide as the one before.
 * Free of Compose types, so it can be tested on its own.
 */
internal class RatioSegments(private val count: Int, private val ratio: Float) {
    init {
        require(count > 0) { "An indicator needs at least one page" }
        require(ratio > 0f) { "The ratio must be positive but was $ratio" }
    }

    /** Width of a segment when the first one is 1 wide. */
    private val weights = FloatArray(count) { ratio.pow(it) }
    private val totalWeight = weights.sum()

    fun totalWidth(firstWidth: Float, spacing: Float): Float =
        firstWidth * totalWeight + spacing * (count - 1)

    /**
     * The segment at [position] when all of them share [availableWidth]. Between two pages it
     * moves and stretches evenly from one segment to the next.
     */
    fun at(position: Float, availableWidth: Float, spacing: Float): Segment {
        val clamped = position.coerceIn(0f, (count - 1).toFloat())
        val unit = (availableWidth - spacing * (count - 1)).coerceAtLeast(0f) / totalWeight
        val page = floor(clamped).toInt()
        val from = segment(page, unit, spacing)
        val fraction = clamped - page
        if (fraction == 0f) return from

        val to = segment(page + 1, unit, spacing)
        return Segment(lerp(from.start, to.start, fraction), lerp(from.width, to.width, fraction))
    }

    private fun segment(index: Int, unit: Float, spacing: Float): Segment {
        var start = 0f
        for (i in 0 until index) start += weights[i] * unit + spacing
        return Segment(start, weights[index] * unit)
    }

    private fun lerp(from: Float, to: Float, fraction: Float) = from + (to - from) * fraction
}
