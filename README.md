# cartridge-ui

Shared Kotlin Multiplatform (`jvm`, `linuxX64`, `linuxArm64`) whole-pixel UI kit powering the **Cartridge** aesthetic across [Thor Tracker](https://github.com/esko997/thortracker) and [PatchCart](https://github.com/esko997/patchcart).

## What’s inside (`org.cartridgeui`)
- **`Cart`**: Fixed Cartridge palette (`INK`, `NIGHT`, `BAND`, `BAR`, `DUSK`, `DEEP`, `SLATE`, `FOG`, `BONE`, `GOLD`, `WHITE`, `ERROR`, 8 `LANES`), alpha/color blending, chrome constants.
- **`CartFont`**: Zero-allocation 5×7 bitmap font (ASCII + lowercase + musical/math/arrow glyphs) stored as pre-encoded horizontal pixel runs.
- **`CartSurface` & `Px`**: Integer-scaled whole-pixel `IntArray` software canvas with single-draw blitting, integer zoom steps (`zoomOutSteps`), clipping, RPG frames, button caps, blinking corner cursors, sliders, meters, discs, rings, lines, rotary dials, Eurorack jacks with bipolar voltage LEDs, and pixel catenary cables.
- **`HitMap`**: Zero-allocation hit testing & spatial D-pad snap cursor navigation.

## License
GPL-3.0-or-later. See [LICENSE](LICENSE).
