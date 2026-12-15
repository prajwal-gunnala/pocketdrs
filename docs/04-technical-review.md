# 04 · Technical review: a mobile-hackathon judge's view

> **What this is:** an internal review of the repo as it stood on 15 Dec 2026 (after PR #3), written the way a judge at a phone hackathon would read it.
>
> **How it was done:**
> - The demo app was built and its tests run locally.
> - Every source file of the app was read.
> - Each technical claim in the README was checked against `research/` and primary sources.
>
> **Labels:**
> - `[measured]`: run here.
> - `[F]` / `[S]`: from the research files.
> - `[calc]`: arithmetic only.
> - The scores in §1 are our judgement, not measurements.

## 1. Scorecard

| Criterion | Score | Why |
|---|---|---|
| Fit for a **phone** hackathon | ★★★★★ | Built on what only a flagship phone has together: 240 fps capture, an on-device NPU, low-latency audio, an offline hotspot, and a mic and IMU in one device. It could not be a web app. |
| Problem and audience | ★★★★★ | Real, everyday, India-scale problem. CricHeroes alone logged 4.87 M matches in 2025 [F, research/04]. |
| Architecture depth | ★★★★☆ | Phone roles follow from real camera limits (no live frames in high-speed sessions). Sync, rules and latency are all sourced. |
| Evidence and honesty | ★★★★★ | Every figure is sourced. UNSURE is built into the product. The demo labels its placeholders. |
| Scope vs a 2-day build | ★★☆☆☆ | Three sports, 20+ call types, multi-phone fusion, 13-language commentary and an on-device LLM. Judges will ask what is actually built. |
| Working demo | ★★☆☆☆ | Builds and the whole flow works. Detection is still frame differencing, so the verdict is not yet a measurement (see §3). |

**The fix with the most leverage:** narrow the live demo to **one call done for real**: front-foot no-ball, one phone, 240 fps, an on-device model, and an on-screen ms readout. Keep the rest as roadmap.

## 2. Cross-check of the README's claims

| Claim | Check | Result |
|---|---|---|
| 4.87 M matches, 12.4 M active players (2025) | research/04: CricHeroes year-in-review | ✅ Company's own data, global but India-led |
| DRS ≈ ₹9–13 lakh per match day | research/04: The Week, Dec 2025, citing unnamed sources | ✅ but a **press estimate**, not a BCCI figure. Say so on stage. |
| Gully cricket "almost always" drops LBW | research/05: two gully-rule guides | ✅ |
| One phone can't analyse live and record high-speed in the same session | research/08: Camera2 constrained high-speed allows at most 2 surfaces, preview or encoder only, no ImageReader; CameraX 1.5 high-speed = preview + recording | ✅ This is the main reason for phone roles |
| "Video never leaves the phone" | `AndroidManifest.xml` | ✅ `[measured]` No `INTERNET` permission, and `allowBackup="false"` |
| Taps give each phone a homography | App code | ⚠️ **Design only.** The demo tests a line in image space (see §3, item 6) |
| Hub hotspot + UDP clock sync | research/08 | ⚠️ **Design only.** About 60 µs across 66 phones in arXiv 2501.04886 [F], against 4.17 ms per frame at 240 fps [calc] |
| Edge / caught behind (review) | research/05 | 🔴 **Research stage.** The only bat-vs-pad audio classifier found: 97.5 % on 40 clips, leather ball, broadcast stump mic. No tennis-ball or phone-mic data. |
| Travelling, fouls (review) | research/07 | 🔴 **Research stage.** No labelled travel or gather dataset. The open-source travel detector would flag legal layups. |
| Invisible net | research/06 | 🟡 Works only with the phone **in the net plane at net height**. The antenna needs a third view. |
| iQOO 16 can do 240 fps | Spec sites ([Beebom](https://gadgets.beebom.com/news/iqoo-16-launched-in-china-key-specs-pricing-availability), [FoneArena](https://www.fonearena.com/blog/?p=493703)) | 🟡 1080p 240 fps is listed for the camera app. **Third-party** CameraX high-speed access is unverified. Check it on day 1 of the finale. |

## 3. Demo app review (`app-android/`)

`[measured]`:
- `./gradlew assembleDebug testDebugUnitTest` passes on JDK 21 / AGP 8.7.3.
- The debug APK is 14.4 MB.
- Rule-engine tests: 5/5 before this review, 8/8 after.

| # | Finding | Severity | Status |
|---|---|---|---|
| 1 | **Preview and analysis were 4:3 inside a 16:9 box.** CameraX's default aspect is 4:3, and `PreviewView` (`FIT_CENTER`) pillarboxes it. Taps are normalised to the 16:9 box but tested against 4:3 analysis frames, so the crease line was shifted everywhere except the centre. | High | **Fixed:** Preview and ImageAnalysis now ask for 16:9 (`ResolutionSelector` + `RATIO_16_9_FALLBACK_AUTO_STRATEGY`), matching the box and `Quality.HD` video. Compiles and builds; **not yet tested on a phone**. |
| 2 | **The rule tested a single point (the motion centroid).** Law 21.5.2 makes the delivery fair if **some part** of the front foot lands behind the popping crease, grounded or raised. A foot that lands behind and then slides over is fair ([Cricket Australia explainer](https://www.cricket.com.au/news/4250458); [Wikipedia: No-ball](https://en.wikipedia.org/wiki/No-ball)). | High | **Fixed in the engine:** new `RuleEngine.judgeFoot(footPoints, …)` gives NO BALL only if **every** foot point is beyond the line, with 3 new tests. The live analyser still passes one centroid. Wire in `judgeFoot` when a foot or pose model lands. |
| 3 | **The crossing trigger fires on any motion across the line**: arms, the batter, shadows, a passing scooter. | Medium | Open. Limit the ROI to a thin ground strip around the crease, and only check during the delivery window. |
| 4 | **The review verdict is not tied to the clip.** `ReviewScreen` judges `vm.lastEvent` from the live analyser, while the video is whatever was last recorded, so they can be different deliveries. | Medium | Open. Record-then-analyse: keep a rolling buffer, and on REVIEW analyse the frames of that clip around the landing. |
| 5 | **Records at 30 fps HD.** The product story is 240 fps. | Medium | Open. CameraX 1.5 `HighSpeedVideoSessionConfig` (experimental). Check `Recorder.getHighSpeedVideoCapabilities()` first and fall back to 60/120 fps [F, research/03]. |
| 6 | **Parallax.** A line test in image space is right only when the camera looks **along** the crease line: on its extension, low and square. From any other angle, a foot in the air projects across the line. | Medium | Open. Add a placement guide on the Calibrate screen ("put the phone on the crease line, at ankle height"). This is also how broadcast no-ball cameras are placed. |
| 7 | Camera binding runs inside `AndroidView(update = …)`, which unbinds and rebinds whenever that block runs again. | Low | Open. Bind once in a `DisposableEffect` keyed on the use cases. |
| 8 | If Preview + ImageAnalysis + VideoCapture can't bind together, the fallback silently drops analysis, so live calls stop with no message. | Low | Open. Show a "live calls unavailable on this phone" banner. |
| 9 | Two `ByteArray` allocations per frame (luma copy + `copyOf`). | Low | Open. Reuse two buffers. |
| 10 | Confidence is `0.5 + 5 × motionFraction`, not a trained score. | Info | Already disclosed in the app and README. |

## 4. Performance budget

Nothing here has been measured on an iQOO 16 yet. It is the budget the design has to meet.

| Stage | Figure | Source |
|---|---|---|
| Detector per frame (YOLO26n, Snapdragon 8 Elite Gen 5, incl. pre/post) | ≈ 10 ms (GPU 10.6 / NPU 10.1) | [F] research/08 |
| Detector model call only (YOLOv11 INT8 on NPU, Snapdragon 8 Elite) | 0.92 ms | [F] research/03 (Qualcomm AI Hub, vendor figure) |
| Live caller at 60 fps | 16.7 ms frame budget, so the detector fits | [calc] |
| Instant call, end to end | ≈ 80–200 ms | [calc] research/08, not measured |
| Review: 2 s at 240 fps = 480 frames × ≈ 10 ms | ≈ 4.8 s | [calc]; target < 10 s |
| Review: landing window only (0.5 s = 120 frames) | ≈ 1.2 s | [calc] |
| Ball travel per frame at 130 km/h (36 m/s) | 15 cm at 240 fps · 60 cm at 60 fps | [calc] why 240 fps matters |
| Frame period vs sync error | 4.17 ms per frame vs ≈ 60 µs sync | [calc] + [F] research/08 |
| Light at 240 fps vs 30 fps | ≈ 3 stops less | [calc] research/08; fall back to 120 fps at dusk |

## 5. What would impress judges most (in order)

1. **One real model on the phone.**
   - Export a YOLO nano (ball + shoe) to LiteRT INT8 behind the existing `BallDetector` interface.
   - Run it only on the landing window.
   - Feed heel and toe points into `judgeFoot`.
2. **An on-screen performance readout:** fps, inference ms, delegate (NPU/GPU/CPU), frames analysed, total review time. At a phone hackathon this proves "on-device" better than any slide.
3. **A device-capability screen:** "240 fps ✓ · NPU delegate ✓ · USB-C video out ✗", read from the camera and LiteRT APIs at launch.
4. **True 240 fps record-then-analyse,** with a rolling buffer so REVIEW always shows the last delivery.
5. **A placement guide and bump detection:** if the IMU sees a jolt, ask for the crease to be tapped again.
6. **A small field test:**
   - 30–50 street deliveries filmed at 240 fps.
   - A human judges each one frame by frame.
   - Report the agreement rate and UNSURE rate in `docs/benchmarks.md`.
   - One honest table beats a list of claims.
7. **Two-phone sync** as the stretch goal: same event, two angles, aligned timestamps.

## 6. Repo polish

| Item | Status |
|---|---|
| CI: GitHub Actions builds the APK, runs the tests and uploads both as artifacts | Added (`.github/workflows/android.yml`) |
| README: build badge, phone-specific design, performance budget, proven-vs-not table, demo architecture | Added |
| This review | Added |
| Rename the deck and docs from DSS to **PocketDRS** (the final name) | To do |
| `LICENSE` | **Team decision.** The repo is public with no licence, so by default nobody may reuse the code. |
| GitHub description and topics (`android`, `computer-vision`, `cricket`, `on-device-ai`, `camerax`) | To do (one `gh repo edit`) |
| Release `v0.1-demo` with the APK attached | To do once the demo is tested on a phone |
| A 10-second GIF of the app (Map → Live → Review) at the top of the README | To do (needs a phone recording) |
