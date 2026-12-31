# Chimney smoke

A thin plume of chimney smoke for layered 2D landscapes on Android, drawn with one quad and one OpenGL ES 2.0
shader. It suggests a cabin hidden behind the trees, and it follows the weather.

- **Cold:** steady smoke at 5 °C and below, less as it warms up. On warm days only light wisps around meal times.
- **Wind:** leans the plume and makes it ragged.
- **Rain, snow and fog:** rain thins and flattens it, snow makes it fuller, fog dissolves the top.
- **Light:** takes its colour from the scene's own hills, sky and haze, or from built-in day, twilight and night colours.

Kotlin, no dependencies beyond the Android SDK, no textures or other assets. Copy the files in
[`src/main/kotlin`](src/main/kotlin/io/github/ih8legal/chimneysmoke) into your project.

## Using it

Everything runs on the GL thread.

```kotlin
private val smoke = SmokeRenderer()
private val smoother = Smoother(seconds = 5f)
private val chimney = Placement(x = 0.61f, y = 0.80f)

// onSurfaceCreated
smoke.forget()
smoke.create()

// onDrawFrame: after the nearest hill, before the trees that should hide the chimney
val weather = WeatherSnapshot(
    tempC = 3f, season = Season.WINTER, windKph = 12f, windFromDeg = 270f,
    raining = false, snowing = false, precipMm = 0f,
    fog = 0f, daylight = 1f, twilight = 0f,
)
val target = SmokeModel.params(weather, minuteOfDay = 12 * 60, intensity = 100)
val params = smoother.step(target, dtSec)
val baseY = TileMath.localYForScreenFraction(tileMvp, chimney.y)
smoke.draw(tileMvp, tileWidth, baseY, chimney, params, timeSec, light)
```

- `tileMvp` is the column-major matrix the hill tile was drawn with, for an orthographic projection. The y axis may point either way.
- `chimney.x` is a fraction of the tile width; `chimney.y` is a fraction of the screen height from the top.
- `windFromDeg` is where the wind comes from: 270 leans the smoke to the right, 90 to the left.
- If the hill repeats, call `draw` once for each copy on screen.
- Update the target a couple of times a second rather than every frame; `draw` itself allocates nothing.
- Face culling must be off. `draw` restores the GL state it changes.

### Matching the scene's colours

`light` is optional. Without it (`null`) the smoke uses its built-in colours. To match the scene, fill one
[`SceneLight`](src/main/kotlin/io/github/ih8legal/chimneysmoke/SceneLight.kt) per frame from the values your hills
are drawn with, and keep the sky gradient texture bound to `skyUnit`.

## Files

| File | What it does |
|---|---|
| `SmokeShader.kt` | The GLSL |
| `SmokeRenderer.kt` | Compiles and draws it |
| `Uniforms.kt` | Size and shape of the quad |
| `SmokeModel.kt` | Weather and time of day to smoke; smooth changes |
| `SceneLight.kt` | Optional colours from the scene |
| `Placement.kt`, `TileMath.kt` | Where the chimney stands |

Unit tests (JUnit 4) are in `src/test`.

## License

[CC0 1.0](LICENSE): public domain. Use it, change it and ship it however you like; no credit needed.
