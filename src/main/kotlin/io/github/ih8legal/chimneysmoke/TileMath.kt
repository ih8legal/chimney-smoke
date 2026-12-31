package io.github.ih8legal.chimneysmoke

import kotlin.math.abs

/** Pure maths on a tile's column-major matrix. Assumes an orthographic projection (w = 1). */
object TileMath {
    /**
     * Tile-local y of the point at screen fraction [f] from the TOP (0 = top, 1 = bottom), for
     * [Placement.y]. NaN when the matrix is degenerate.
     */
    fun localYForScreenFraction(mvp: FloatArray, f: Float): Float {
        if (mvp.size < 16) return Float.NaN
        val m5 = mvp[5]
        if (!m5.isFinite() || abs(m5) < 1e-9f) return Float.NaN
        val y = (1f - 2f * f - mvp[13]) / m5
        return if (y.isFinite()) y else Float.NaN
    }

    /** Tile-local direction (+1 or −1) that moves toward the TOP of the screen. */
    fun up(mvp: FloatArray): Float = if (mvp[5] < 0f) -1f else 1f
}
