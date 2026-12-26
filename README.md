# cartridge-ui

Shared Kotlin Multiplatform whole-pixel UI kit powering the **Cartridge** aesthetic across [Thor Tracker](https://github.com/esko997/thortracker) and [PatchCart](https://github.com/esko997/patchcart).

It renders into a reused ARGB `IntArray` at whole-pixel integer scale with zero per-frame heap allocation and flushes once per frame to any host canvas.

![Cartridge UI specimen showing built-in palettes, 5x7 bitmap font, buttons, rotary dials, meters, and modular patchbay jacks and cables](docs/specimen.png)

## Targets

Built with Kotlin Multiplatform (`org.cartridgeui`, JVM 17 bytecode):

| Target | Artifact |
| --- | --- |
| `jvm` | Desktop / Android JVM (`JvmTarget.JVM_17`) |
| `linuxX64` | Native Linux x86-64 |
| `linuxArm64` | Native Linux ARM64 |

## Core Primitives (`org.cartridgeui`)

- **`Cart` & `CartTheme`** — Three built-in color themes (`CARTRIDGE`, `DARK`, `LIGHT`) sharing identical layout, spacing, and pixel geometry. Exposes semantic tokens (`INK`, `NIGHT`, `BAND`, `BAR`, `DUSK`, `DEEP`, `SLATE`, `FOG`, `BONE`, `GOLD`, `WHITE`, `ERROR`, `ON_ACCENT`), 8 channel/signal `lane(i)` colors, `mix()` / `withAlpha()` helpers, and chrome constants (`HEADER = 18`, `FOOTER = 14`, `MIN_WIDTH = 320`, `MIN_HEIGHT = 240`).
- **`CartFont`** — Zero-allocation 5×7 bitmap typeface (`ADVANCE = 6`, `HEIGHT = 7`) stored as pre-encoded horizontal pixel runs. Covers ASCII uppercase/lowercase/digits, punctuation, arrows (`↑ ↓ ← → ↔ ► ◀ ▲ ▼`), and musical/math glyphs (`♪ ♯ ♭ ± µ ½ ° ≈ ≠ ≥ ‰`).
- **`CartSurface`** — Single-method platform host bridge (`blitPixels(argb, width, height, left, top, scale)`) for unfiltered nearest-neighbor integer blitting.
- **`Px`** — Whole-pixel software canvas with automatic integer scale calculation (`zoomOutSteps`), clipping (`setClip` / `resetClip`), coordinate mapping (`lx` / `ly`), alpha-blended `rect`, `text` / `textCenter` / `textRight`, RPG `frame`, `cap` badges, `corners`, blinking high-contrast `cursor` brackets, `button`, `disc`, `ring`, Bresenham `line`, tick-ring rotary `dial`, Eurorack `jack` with bipolar voltage LEDs, and shadowed catenary `cable`s with signal pulses.
- **`HitMap`** — Zero-allocation flat-array hit testing (`at`, `nearest`) and D-pad / gamepad spatial focus navigation (`moveSpatial`).

## Quick Usage

Implement `CartSurface` once for your backend (Android `Canvas`, Compose `ImageBitmap`, Skia, SDL, or framebuffer), then draw a frame with `Px`:

```kotlin
import org.cartridgeui.Cart
import org.cartridgeui.CartSurface
import org.cartridgeui.CartTheme
import org.cartridgeui.HitMap
import org.cartridgeui.Px

val surface = object : CartSurface {
    override fun blitPixels(
        argb: IntArray, width: Int, height: Int,
        left: Float, top: Float, scale: Int,
    ) {
        // Upload argb[0 until width * height] and draw nearest-neighbor at (left, top) * scale
    }
}

val px = Px(surface)
val hits = HitMap()

fun render(physW: Int, physH: Int, nowMs: Long, focusedId: Int) {
    Cart.theme = CartTheme.CARTRIDGE
    hits.clear()

    px.begin(physW, physH, zoomOutSteps = 0, full = true, nowMs = nowMs)
    px.frame(8, 8, 180, 92)
    px.cap(14, 14, "VCO-1", Cart.lane(0))

    px.button(14, 30, 48, 15, "PLAY", lit = true, accent = Cart.lane(0), focused = focusedId == 1, held = false)
    hits.add(id = 1, kind = 0, x = 14, y = 30, w = 48, h = 15)

    px.dial(40, 72, r = 12, normVal = 0.72f, accent = Cart.lane(0), focused = focusedId == 2, held = false, flashAmt = 0f)
    hits.add(id = 2, kind = 1, x = 24, y = 56, w = 32, h = 32)

    px.jack(110, 72, Cart.lane(0), isOutput = true, plugged = true, signalVolts = 4.2f,
        focused = false, pendingSource = false, snapTarget = false)
    px.jack(160, 72, Cart.lane(1), isOutput = false, plugged = true, signalVolts = 4.2f,
        focused = false, pendingSource = false, snapTarget = false)
    px.cable(110, 72, 160, 72, Cart.lane(0), sagPx = 3f, alpha = 235, pulsePhase = 0.35f)
    px.end()
}
```

## Used By

- **[Thor Tracker](https://github.com/esko997/thortracker)** — Portable pixel-art music tracker for handhelds and Android.
- **[PatchCart](https://github.com/esko997/patchcart)** — Pocket modular synthesizer and Eurorack patchbay.

## Building & Testing

Requires JDK 17+:

```sh
./gradlew jvmTest
./gradlew build
```

## License

Licensed under the GNU General Public License, version 3 or later (`GPL-3.0-or-later`). See [LICENSE](LICENSE).
