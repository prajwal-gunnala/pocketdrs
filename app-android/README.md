# PocketDRS Android demo

A basic, offline pitch-stage demo of PocketDRS (Pocket Decision Review System) for street cricket. It is not the real product.

## What it does
Pick a role, calibrate the popping crease by tapping 4 points on the camera preview, then watch live. When frame-difference motion crosses the crease line, the app shows an orange call banner, plays a tone and speaks the call. You can record a short clip and review it in slow motion (0.25x) with a verdict card.

## Screens
1. Home: wordmark, sport cards (Cricket enabled; Volleyball and Basketball "coming soon").
2. Role: Caller, Recorder, Hub, Line (kept in a ViewModel).
3. Calibrate: tap 4 points (1-2 = popping crease line, 3-4 = batter's legal side). Stored normalized 0..1 in SharedPreferences.
4. Live: CameraX preview + ImageAnalysis + VideoCapture, crease overlay, call banner, REVIEW and Record buttons.
5. Review: Media3 ExoPlayer at 0.25x with a scrubber, verdict from `RuleEngine` (NO BALL, FAIR DELIVERY, or UNSURE below 0.6 confidence or when mostly occluded) with confidence %.
6. Scoreboard: runs, wickets, overs.

## Build
Needs JDK 17+ and the Android SDK (`local.properties` with `sdk.dir`).
```
./gradlew --no-daemon assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```
Versions: AGP 8.7.3, Gradle 8.9, Kotlin 2.0.21, Compose BOM 2024.10.01, CameraX 1.4.0, Media3 1.4.1, compile/target SDK 35, min SDK 26. The app is landscape-only and has no INTERNET permission.

## Placeholder vs planned
- Placeholder: `MotionDiffDetector` is plain frame differencing in a region around the crease. It does not recognise a ball or a foot; its motion centroid stands in for the "foot landing point", and its confidence is a simple function of how much changed. The verdict is therefore a demo, not a measurement.
- Planned: real detection (YOLO via LiteRT) behind the `BallDetector` interface, multi-phone roles and sync, high-speed recording, volleyball and basketball.

## Layout
`ui/` screens and theme, `camera/` preview and clip recorder, `calibration/` point storage, `detection/` detector interface and implementation, `decision/` `RuleEngine` (unit-tested), `audio/` `CallAnnouncer`.
