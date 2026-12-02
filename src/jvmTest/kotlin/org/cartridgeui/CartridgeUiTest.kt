package org.cartridgeui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CartridgeUiTest {
    @Test
    fun fontContainsThorTrackerAndPatchCartGlyphs() {
        for (ch in listOf('A', 'z', '0', '♪', '♯', '♭', 'µ', '↔', '►', '±')) {
            assertTrue("Missing glyph $ch", CartFont.has(ch))
            assertTrue("Empty runs for $ch", CartFont.runs(ch).isNotEmpty())
        }
    }

    @Test
    fun pxScalesIntegerStepsAndDrawsPrimitives() {
        var bw = 0; var bh = 0; var bk = 0
        val px = Px(object : CartSurface {
            override fun blitPixels(argb: IntArray, width: Int, height: Int, left: Float, top: Float, scale: Int) {
                bw = width; bh = height; bk = scale
            }
        })
        px.begin(1920, 1080, zoomOutSteps = 0, full = true, nowMs = 0L)
        px.frame(0, 0, 100, 60)
        px.dial(40, 30, 10, 0.5f, Cart.lane(0), focused = true, held = false, flashAmt = 0.5f)
        px.jack(80, 30, Cart.lane(1), isOutput = true, plugged = true, signalVolts = 4.2f, focused = false, pendingSource = false, snapTarget = false)
        px.cable(20, 30, 80, 30, Cart.lane(2), 2f, 235, 0.25f)
        px.end()
        assertEquals(4, bk)
        assertEquals(480, bw)
        assertEquals(270, bh)
    }

    @Test
    fun themesSwitchColorsWithoutChangingGeometry() {
        val prev = Cart.theme
        try {
            Cart.theme = CartTheme.CARTRIDGE
            val nightCart = Cart.NIGHT
            Cart.theme = CartTheme.DARK
            val nightDark = Cart.NIGHT
            Cart.theme = CartTheme.LIGHT
            val nightLight = Cart.NIGHT
            assertTrue(nightCart != nightDark && nightDark != nightLight)
            assertEquals(CartTheme.CARTRIDGE, CartTheme.LIGHT.next())
            assertEquals(CartTheme.DARK, CartTheme.byNameOrDefault("DARK"))
        } finally {
            Cart.theme = prev
        }
    }
}
