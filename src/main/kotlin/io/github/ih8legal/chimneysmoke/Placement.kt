package io.github.ih8legal.chimneysmoke

/**
 * Where the chimney sits on the hill tile it is drawn with.
 *
 * - [x]: fraction across the tile, 0 = left edge, 1 = right edge.
 * - [y]: the base as a fraction of screen height from the top, chosen so trees drawn later hide it.
 * - [scale]: plume width multiplier, 1 = default.
 */
data class Placement(val x: Float, val y: Float, val scale: Float = 1f)
