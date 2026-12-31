package io.github.ih8legal.chimneysmoke

/**
 * The light of the scene, filled in by the host before [SmokeRenderer.draw] from the same values its own
 * hills are drawn with, so the smoke follows the palette, season, haze and weather. Reuse one instance.
 * All colours are RGB, 0..1 before HDR.
 */
class SceneLight {
    /** Texture unit the sky gradient is bound to (v 0 = top of the sky, 1 = horizon). */
    @JvmField var skyUnit = 0
    /** Colour of the nearest hill, HDR applied; [3] must be 1 (0 switches to the fixed colours). */
    @JvmField val hill = floatArrayOf(0f, 0f, 0f, 1f)
    /** Colour of sunlit haze, HDR applied; [3] = how far sunlit haze is that colour rather than the sky's, 0..1. */
    @JvmField val sun = FloatArray(4)
    /** HDR factor; share of the haze that is sunlit, 0..1 (0 at night); haze in front of the plume top, 0..1. */
    @JvmField val air = floatArrayOf(1f, 0f, 0f)
}
