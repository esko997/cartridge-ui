package org.cartridgeui

/**
 * Built-in color palettes for the shared Cartridge visual language (used by Thor Tracker and PatchCart).
 * Themes only change color tokens — layout, spacing, pixel geometry, and widgets stay identical.
 */
enum class CartTheme(
    val displayName: String,
    val ink: Int,
    val night: Int,
    val band: Int,
    val bar: Int,
    val dusk: Int,
    val deep: Int,
    val slate: Int,
    val fog: Int,
    val bone: Int,
    val gold: Int,
    val white: Int,
    val error: Int,
    val onAccent: Int,
    val lanes: IntArray,
) {
    CARTRIDGE(
        displayName = "CARTRIDGE",
        ink      = 0xFF0F0F1B.toInt(),
        night    = 0xFF1A1A33.toInt(),
        band     = 0xFF212244.toInt(),
        bar      = 0xFF2A2C58.toInt(),
        dusk     = 0xFF2C2F5E.toInt(),
        deep     = 0xFF34376F.toInt(),
        slate    = 0xFF4B5192.toInt(),
        fog      = 0xFF8F94C9.toInt(),
        bone     = 0xFFF2EFDC.toInt(),
        gold     = 0xFFFFC53D.toInt(),
        white    = 0xFFFFFFFF.toInt(),
        error    = 0xFFFF7A6B.toInt(),
        onAccent = 0xFF0F0F1B.toInt(),
        lanes    = intArrayOf(
            0xFF5FE0B7.toInt(),
            0xFF5AB6FF.toInt(),
            0xFFFF6FA8.toInt(),
            0xFFFF9A4D.toInt(),
            0xFFB6E05F.toInt(),
            0xFFB08CFF.toInt(),
            0xFF5FD6E6.toInt(),
            0xFFE0C890.toInt(),
        ),
    ),
    DARK(
        displayName = "CLASSIC DARK",
        ink      = 0xFF090A0D.toInt(),
        night    = 0xFF13151A.toInt(),
        band     = 0xFF1A1D24.toInt(),
        bar      = 0xFF222630.toInt(),
        dusk     = 0xFF20242D.toInt(),
        deep     = 0xFF2B303C.toInt(),
        slate    = 0xFF454D5E.toInt(),
        fog      = 0xFF8E96A8.toInt(),
        bone     = 0xFFECEFF4.toInt(),
        gold     = 0xFFFFB833.toInt(),
        white    = 0xFFFFFFFF.toInt(),
        error    = 0xFFFF6B63.toInt(),
        onAccent = 0xFF090A0D.toInt(),
        lanes    = intArrayOf(
            0xFF4CE0B3.toInt(),
            0xFF52B2FF.toInt(),
            0xFFFF6A9E.toInt(),
            0xFFFF984A.toInt(),
            0xFFAEE052.toInt(),
            0xFFB38BFF.toInt(),
            0xFF52D9E6.toInt(),
            0xFFD8C28B.toInt(),
        ),
    ),
    LIGHT(
        displayName = "LIGHT RACK",
        ink      = 0xFF1A1D26.toInt(),
        night    = 0xFFEAE6DC.toInt(),
        band     = 0xFFDFDBD0.toInt(),
        bar      = 0xFFD2CDBE.toInt(),
        dusk     = 0xFFD9D4C7.toInt(),
        deep     = 0xFFC5C0B0.toInt(),
        slate    = 0xFF72747E.toInt(),
        fog      = 0xFF5A5B63.toInt(),
        bone     = 0xFF1B1E28.toInt(),
        gold     = 0xFFC47300.toInt(),
        white    = 0xFFFFFFFF.toInt(),
        error    = 0xFFD6382E.toInt(),
        onAccent = 0xFFFFFFFF.toInt(),
        lanes    = intArrayOf(
            0xFF0E8F6E.toInt(),
            0xFF1B6EC7.toInt(),
            0xFFC92C6A.toInt(),
            0xFFC95E12.toInt(),
            0xFF588A16.toInt(),
            0xFF6F48C9.toInt(),
            0xFF0E8299.toInt(),
            0xFF8F6822.toInt(),
        ),
    );

    fun next(): CartTheme = entries[(ordinal + 1) % entries.size]

    companion object {
        fun byNameOrDefault(name: String?): CartTheme =
            entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: CARTRIDGE
    }
}

/**
 * The shared Cartridge visual language palette (used by Thor Tracker and PatchCart).
 * [GOLD] is focus/cursor, [WHITE] is bright active highlight, [BONE] is readable text, [FOG] is quiet text,
 * and [lane] identifies channel/signal families cleanly across all [CartTheme]s.
 */
object Cart {
    var theme: CartTheme = CartTheme.CARTRIDGE

    val INK: Int get() = theme.ink
    val NIGHT: Int get() = theme.night
    val BAND: Int get() = theme.band
    val BAR: Int get() = theme.bar
    val DUSK: Int get() = theme.dusk
    val DEEP: Int get() = theme.deep
    val SLATE: Int get() = theme.slate
    val FOG: Int get() = theme.fog
    val BONE: Int get() = theme.bone
    val GOLD: Int get() = theme.gold
    val WHITE: Int get() = theme.white
    val ERROR: Int get() = theme.error
    val ON_ACCENT: Int get() = theme.onAccent

    fun lane(i: Int): Int {
        val arr = theme.lanes
        return arr[i.mod(arr.size)]
    }

    fun mix(a: Int, b: Int, t: Float): Int {
        val f = t.coerceIn(0f, 1f)
        val aA = (a ushr 24) and 0xFF; val aR = (a ushr 16) and 0xFF; val aG = (a ushr 8) and 0xFF; val aB = a and 0xFF
        val bA = (b ushr 24) and 0xFF; val bR = (b ushr 16) and 0xFF; val bG = (b ushr 8) and 0xFF; val bB = b and 0xFF
        val oA = (aA + (bA - aA) * f).toInt()
        val oR = (aR + (bR - aR) * f).toInt()
        val oG = (aG + (bG - aG) * f).toInt()
        val oB = (aB + (bB - aB) * f).toInt()
        return (oA shl 24) or (oR shl 16) or (oG shl 8) or oB
    }

    fun withAlpha(argb: Int, alpha: Int): Int = ((alpha.coerceIn(0, 255)) shl 24) or (argb and 0x00FFFFFF)

    const val HEADER = 18
    const val FOOTER = 14
    const val MIN_WIDTH = 320
    const val MIN_HEIGHT = 240
}
