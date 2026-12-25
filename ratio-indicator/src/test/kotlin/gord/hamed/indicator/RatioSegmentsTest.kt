package gord.hamed.indicator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class RatioSegmentsTest {
    private val segments = RatioSegments(count = 3, ratio = 2f)

    @Test
    fun `each segment is ratio times as wide as the one before`() {
        // 10 + 20 + 40, plus two gaps of 5
        assertEquals(80f, segments.totalWidth(firstWidth = 10f, spacing = 5f), DELTA)
        assertSegment(0f, 10f, segments.at(0f, 80f, 5f))
        assertSegment(15f, 20f, segments.at(1f, 80f, 5f))
        assertSegment(40f, 40f, segments.at(2f, 80f, 5f))
    }

    @Test
    fun `other ratios work too`() {
        val tripled = RatioSegments(count = 3, ratio = 3f)
        assertEquals(130f, tripled.totalWidth(10f, 0f), DELTA)
        assertSegment(40f, 90f, tripled.at(2f, 130f, 0f))

        val equal = RatioSegments(count = 4, ratio = 1f)
        assertSegment(30f, 10f, equal.at(3f, 40f, 0f))
    }

    @Test
    fun `the segment stretches evenly between two pages`() {
        assertSegment(7.5f, 15f, segments.at(0.5f, 80f, 5f))
        assertSegment(27.5f, 30f, segments.at(1.5f, 80f, 5f))
    }

    @Test
    fun `positions outside the pages stay inside the indicator`() {
        assertEquals(segments.at(0f, 80f, 5f), segments.at(-0.4f, 80f, 5f))
        assertEquals(segments.at(2f, 80f, 5f), segments.at(2.4f, 80f, 5f))
    }

    @Test
    fun `segments shrink to the available width and keep their ratio`() {
        assertSegment(0f, 5f, segments.at(0f, 45f, 5f))
        assertSegment(25f, 20f, segments.at(2f, 45f, 5f))
        assertSegment(10f, 0f, segments.at(2f, 3f, 5f))
    }

    @Test
    fun `a single page is one full segment`() {
        assertSegment(0f, 20f, RatioSegments(1, 2f).at(0f, 20f, 5f))
    }

    @Test
    fun `invalid arguments are rejected`() {
        assertThrows(IllegalArgumentException::class.java) { RatioSegments(0, 2f) }
        assertThrows(IllegalArgumentException::class.java) { RatioSegments(3, 0f) }
    }

    private fun assertSegment(start: Float, width: Float, actual: Segment) {
        assertEquals("start", start, actual.start, DELTA)
        assertEquals("width", width, actual.width, DELTA)
    }

    private companion object {
        const val DELTA = 0.001f
    }
}
