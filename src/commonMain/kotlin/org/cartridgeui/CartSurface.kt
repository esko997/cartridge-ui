package org.cartridgeui

/**
 * Minimal platform host surface for Cartridge rendering: blits the whole-pixel ARGB IntArray once per frame
 * at integer scale [scale] without filtering.
 */
interface CartSurface {
    fun blitPixels(argb: IntArray, width: Int, height: Int, left: Float, top: Float, scale: Int)
}
