# DSS ("DRS for Street Sports"): System Feasibility Research (compiled 2026-12-15)

Scope: multi-phone (2 to 6+) offline system for street cricket and volleyball. It covers roles, a shared coordinate frame, ball tracking, instant audible calls in under 0.5 s on every phone, and slow-motion multi-angle review. Target device: iQOO 16 (hackathon finale).

Builds on, and does not repeat, `pocketdrs/research/03-technical-feasibility.md` (called **R03** below) and `pocketdrs/docs/03-architecture.md` (called **A03**).

**Evidence tags**
- **[F]**: I fetched the page and saw the figure there.
- **[S]**: the figure appeared only in a search-result snippet or summary.
- **[SELF]**: a company or vendor claim (combined with F or S).
- **[CALC]**: my own arithmetic from stated assumptions. It is not a source claim.
- **"Not found"**: I looked and found nothing.

Note: the shared web-search budget ran out near the end of this work. A few items in "Open gaps" were therefore not searched again.

---

## Summary

1. **iQOO 16 is a strong but unproven target.**
   - Hardware: Snapdragon 8 Elite Extreme Gen 6 (2 nm), Android 17 / OriginOS 7, rated battery 8,400 mAh (8,300 mAh typical), 8,500 mm² vapour chamber, USB 3.2 Gen 1, Wi-Fi 7 [F].
   - The chip's ISP supports 4K at 240 fps [F, SELF]. Spec aggregators list the phone at **1080p 240 fps slow motion only** [S].
   - India launch is reported for **7 Jan 2027** [S], after the 26–27 Dec 2026 finale [F]. Finale phones are probably pre-release or China units.
   - Not found anywhere: whether third-party apps get 240 fps through CameraX or Camera2, and whether USB-C display output works.
2. **The biggest architectural constraint is that "instant call" and "240 fps review" cannot share one camera stream.**
   - A Camera2 constrained high-speed session accepts at most 2 surfaces. Both must be encoder or preview surfaces (no ImageReader).
   - In that session, AE, AWB and AF are forced to auto, so manual short exposure is impossible [F].
   - Live detection therefore needs a normal 30/60 fps session, or a preview-surface GPU readback (unverified).
   - Design implication: give phones different roles. Some phones run 60 fps live "callers"; others run 240 fps "slow-mo recorders". Alternatively, one phone switches modes, which costs a session reconfiguration.
3. **The latency budget of under 0.5 s looks achievable on paper.**
   - Sensor to app: about 24 ms on one measured device [S].
   - YOLO26n on Snapdragon 8 Elite Gen 5: about 10 ms end to end, NPU or GPU [F].
   - Local Wi-Fi round trip: about 2 ms typical [F]. Spikes up to about 100 ms are reported [F].
   - Audio output: 45 ms or less on devices with the `low_latency` flag [F].
   - Total [CALC]: about 80–200 ms before the "wait for the event to finish" time. Nobody has measured this end to end.
4. **Clock sync is solved well enough.**
   - libsoftwaresync: under 250 µs [F], but tested only on Pixel 2/3/4, and the repo was **archived 19 Apr 2026** [F].
   - RecSync: under 1 ms on 47 devices; it needs the `REALTIME` timestamp source [F/S].
   - A UDP protocol on offline Wi-Fi gave about 60 µs across a 66-phone outdoor fleet [F].
   - What matters: 1 ms of sync error equals about 3 cm of ball travel at 30 m/s [CALC].
5. **Networking.** Use one phone as a LocalOnlyHotspot (or one dedicated Wi-Fi AP) with UDP for events and TCP for clips.
   - Wi-Fi Direct: 54 Mbps with one client, but client-to-client links fell to about 3 Mbps in a 4-peer group, and some phones cap at 4 clients [F].
   - Wi-Fi Aware support varies by device and may be disabled while a hotspot or Wi-Fi Direct is running [F].
   - Nearby Connections: Google publishes no latency or throughput numbers [F].
6. **The shared coordinate frame is the weakest link.**
   - The only phone-stereo ball accuracy I found: a static test with 2 iPhones calibrated from court corners averaged about 0.5 m error, worst 0.87 m, mostly in height [F].
   - A 2-phone badminton rig at 240 fps calibrated from court lines had 1.2–9 px reprojection residuals [F].
   - Street cricket has no painted lines, and street pitch length is not 20.12 m. Calibration must come from stumps, a placed target such as ChArUco, or user taps on measured points.
   - ARCore Cloud Anchors need internet [F], so they are ruled out offline.
7. **Thermal and outdoor conditions are unquantified risks.**
   - No study of sustained camera plus NPU use over 60–90 minutes was found.
   - On a Snapdragon 8 Elite, the NPU stayed below the throttle point over 15 minutes while the CPU throttled (lab: 23 °C, mains power) [F].
   - Indian street afternoons exceed the 35 °C ambient limit that phone makers specify [S].
   - At 240 fps, exposure is capped at 4.17 ms. That gives about 3 stops less light than 30 fps and noisy dusk footage [S, CALC]. Mains lighting can cause flicker [S].
8. **Privacy.**
   - The DPDP Act excludes "personal or domestic purpose" processing by an individual, under s.3(c)(i) [F].
   - DPDP Rules were notified 14 Nov 2025; core obligations apply from about May 2027 [F/S].
   - Processing on the device, with no upload, is a strong mitigation. Minors (common in street games) bring verifiable parental-consent duties if the app maker becomes a Data Fiduciary [F].
   - This is not legal advice.

---

## 1. iQOO 16 and the hackathon

### 1.1 Specs

| Item | Value | Tag / source |
|---|---|---|
| Chipset | Snapdragon 8 Elite Extreme Gen 6, 2 nm. CPU 2×5.01 + 3×4.03 + 3×3.74 GHz | [F] iQOO MY spec page [1]; [F] Android Central [2] |
| GPU | Adreno 850 | [F] UL Benchmarks [3] |
| NPU | Hexagon NPU (reengineered), "35% faster, up to 33% better perf/W" than the previous generation. **No TOPS figure published.** | [F, SELF] Qualcomm [4] |
| Extra chip | iQOO "Q4" gaming chip | [F] [2] |
| RAM / storage | 12/16 GB LPDDR5X Ultra Pro; UFS 4.1 | [F] [1] |
| Rear cameras | 3× 50 MP: main f/1.68, ultra-wide f/2.05, 3× periscope f/2.65. Sensor models and sizes **not listed** | [F] [1] |
| Front camera | 32 MP f/2.2 | [F] [1] |
| Video modes | 8K@30; 4K@24/30/60; 1080p@30/60/120/240; gyro-EIS | [S] spec aggregator summary [5] |
| Slow motion | **240 fps at 1080p** (nanoreview, tilifony). No official iQOO page states it | [S] [5] |
| ISP ceiling (chip) | 8K60 and **4K240** capture. The phone may not expose this | [F, SELF] Qualcomm [4] |
| Battery | 8,300 mAh typical (official MY page) / 8,400 mAh (press); 100 W wired, 40 W wireless | [F] [1][2] |
| Cooling | 8,500 mm² vapour chamber | [F] [2] |
| USB | USB 3.2 Gen 1 | [F] [1] |
| Video out (DP Alt Mode) | **Not listed for iQOO 16.** iQOO India's FAQ says the iQOO 15's "USB-C 3.2 Gen 1 port supports 100W charging and display output" | [F] [6]. iQOO 16 unconfirmed |
| Wi-Fi / BT | 2.4/5/6 GHz, 802.11be (Wi-Fi 7) per Notebookcheck; BT 6.0. The chip's FastConnect 8800 is marketed with Wi-Fi 8 / 802.11bn | [F] [1][7][4] |
| OS | Android 17, OriginOS 7 | [F] [1][2] |
| Display | 6.85" 3168×1440, 165 Hz LTPO, 2,800 nits HBM | [F] [1][2] |
| Ruggedness | IP68/IP69 | [F] [2] |
| Weight | 222.5–229.8 g | [F] [1] |
| Launch | China 29–30 Sep 2026 [F][2]. India launch reported for **7 Jan 2027** [S][8] | |
| Benchmarks | 3DMark Steel Nomad Light 3076. **No stress-test stability % or battery-life result found** | [F] [3] |
| Thermal reviews | No controlled throttling test found. A Chinese review says 30 min of Genshin Impact stayed smooth (qualitative) | [S] |

**Implications**
- Plan for 1080p at 240 fps. Do not assume 4K at 240 fps.
- CameraX high-speed support depends on the OEM populating `QUALITY_HIGH_SPEED_1080P` CamcorderProfiles. If they are missing, `getHighSpeedVideoCapabilities()` returns null (R03). Check this on day 1 of hands-on time.
- Video out is unconfirmed. Keep the "review on a phone or tablet over Wi-Fi" path as the primary one.

### 1.2 iQOO Builders Cup and HackTracker

**Builders Cup – India Edition** (Reskilll) [F][9]:
- Registration closes 15 Dec 2026. Shortlist 16 Dec. Prototype window 16–20 Dec. Top 15 announced 22 Dec.
- **Finale 26–27 Dec 2026, Bengaluru, in person.**
- The iQOO 16 is the central device at the finale.
- Tracks: Productivity, FinTech & Commerce, Smart Living, Smart Education, HealthTech, Open Innovation. **There is no sports track**, so DSS fits under Open Innovation (or arguably Smart Living).
- Judging weights are not published. Prize pool is about ₹30 lakh.
- The page **does not mention HackTracker**.

**HackTracker** (from the earlier *iQOO Hackathon 2026* city battles, not confirmed for Builders Cup):
- It is "HackTracker buildScore", which tracks **iQOO Office Kit usage**, the phone-to-laptop bridge (mirroring, file transfer, remote control). "More phone-bridge time = more points."
- Weight: **25%** of judging [F][10].
- Other criteria there: phone-first execution 25% (demo runs natively on the iQOO phone), AI-native build 20% (model choice, mobile latency), problem fit 20%, craft and pitch 10% [F][10].
- Other Reskilll posts split it as 15% phone usage plus 10% Office Kit [S].
- Treat all of this as indicative only for the Builders Cup.

---

## 2. Clock sync across phones

| Method | Reported accuracy | Conditions / limits | Tag |
|---|---|---|---|
| **libsoftwaresync** (Google Research, ICCP 2019) | Under 250 µs with 5 phones. "In practice the timing error is an order of magnitude smaller" than the bound | Leader runs a hotspot. Tested Pixel 2/3/4 ("other phones may work with minor changes"). Network latency "~100 ms or less". Only exposure and ISO are synced. Ring-buffer ZSL not implemented. **Repo archived 19 Apr 2026 (read-only)**. Apache-2.0 | [F][11] |
| **RecSync-android** (Skoltech, IEEE Sensors 2021) | "Sub-millisecond"; under 300 µs in a lights test | Timestamp model tested on **47 devices**. Drift under 1.2 ms/min for most devices, so periodic resync is needed. Requires real-time timestamping support (OpenCamera Sensors docs). Forks exist (DFKI) | [F][12] abstract; [S] for 300 µs and repo [13] |
| **UDP ping protocol, offline Wi-Fi** (Gobannos app, arXiv 2501.04886) | **About 60 µs** (mechanical validation 59.5 ± 8 µs). Raw RTT about 2 ms; 500 µs error per request before averaging | 66 Redmi 10A phones. Laptop AP, offline. **Outdoors, −25 to 30 °C.** About 95% start/stop success outdoors versus 100% when started indoors. 100 pings per phone, keep the fastest half | [F][14] |
| ADB/NTP-style resync | Under 10 ms drift between two phones over 10 h | Same paper | [F][14] |
| Ultrasonic / audio-clock sync (CMU RTAS 2015) | Under 100 µs. Audio clock skew 7–40 ppm, corrected to under 2 ppm | Needs beacons or chirps. Not tried with cameras | [S][15] |
| Audio clap (badminton 2-phone rig, 240 fps) | Clap offsets across 3 recordings within about 1 ms. One session had an unexplained 11.6 ms discrepancy (189.5 vs 177.9 ms) | Post-hoc only | [F][16] |
| Twist-n-Sync (gyroscope) | Not read | Shake the phones together to align IMU clocks | [S][13] |
| Wi-Fi RTT (802.11mc) | Gives **range**, not time. 90th-percentile range KPIs: 2 m @80 MHz, 4 m @40 MHz, 8 m @20 MHz (AP ranging) | Usable for rough phone placement, not sync | [S][17] |

**Camera frame timestamps**
- `SENSOR_INFO_TIMESTAMP_SOURCE_REALTIME` means `android.sensor.timestamp` shares a timebase with `SystemClock.elapsedRealtimeNanos()`, so frames can be mapped onto a network-synced clock.
- `UNKNOWN` guarantees only monotonic nanoseconds, not comparable with other subsystems [F][18].
- Phones reporting `UNKNOWN` need an offset found by audio, flash or visual events (inference).

**What accuracy is needed [CALC]**
- At 30 m/s (108 km/h, fast tennis-ball delivery), the ball moves 3 cm per ms.
- At 240 fps the frame period is 4.17 ms, so the ball moves 12.5 cm per frame. At 60 fps it moves 50 cm per frame.
- 1 ms of sync error is therefore small compared with detection and calibration error (Section 4).
- 10 ms (naive NTP) gives about 30 cm, which is not acceptable.
- Sub-ms phase alignment of the shutters (libsoftwaresync) is a bonus, not a requirement. Instead, timestamp every frame and **interpolate** the 2D track to a common time.
  - Miyata (CVPR-W 2017) reconstructs with unsynchronised cameras [S][19].
  - The asynchronous factor-graph method in arXiv 2401.17185 fuses detections as they arrive [F][20].

**Recommendation**
- Run your own UDP ping-pong (leader = hotspot phone): 100 samples, keep the fastest 50%, resync every 1–2 min (drift up to 1.2 ms/min [F]).
- Record `REALTIME` frame timestamps.
- Do not depend on the archived libsoftwaresync. Its phase-alignment code can still be borrowed under Apache-2.0.

---

## 3. Offline networking

| Option | Evidence | Topology / limits | Tag |
|---|---|---|---|
| **LocalOnlyHotspot** (one phone is the AP) | No internet. Multiple apps share it. Needs `NEARBY_WIFI_DEVICES` (API 33+) | Star; all traffic goes through the host phone. Client count not documented | [F][21] |
| **Phone hotspot / Wi-Fi AP + UDP** | About 2 ms typical RTT on offline local Wi-Fi. About 95% start/stop reliability outdoors, versus 100% when connected indoors first | Laptop AP with at least 70 connections in that study | [F][14] |
| | libsoftwaresync: latency "~100 ms or less" | | [F][11] |
| | An earlier Wi-Fi multi-camera tennis system: about 110 ms latency (versus about 1 ms Ethernet) | | [F][20] |
| **Wi-Fi Direct** | 2 peers: **54.4 Mbps** TCP average over 180 min. 3 peers: client-to-client about half. 4 peers, worst case: owner-to-client about 37 Mbps, **client-to-client about 3 Mbps** | Clients relay through the group owner | [F][22] |
| | Group owner DHCP capped at **4 clients** on Nexus 5/6; up to 10 on Nexus 5X / Mi5. "Cannot be changed by the applications on not-rooted devices." Discovery plus owner negotiation take "several seconds" | Old devices (Android 6–7) | [F][23] |
| **Wi-Fi Aware (NAN)** | Qualitative only: "higher throughput rates across longer distances than Bluetooth". Discovery messages limited to about 255 bytes, unreliable, can arrive out of order or duplicated. Instant communication mode (API 33+) lasts only 30 s. `getAvailableAwareResources()` reports data-path limits | **"Some devices might not support Wi-Fi Aware if Wi-Fi Direct, SoftAP, or tethering is in use"**. Needs `FEATURE_WIFI_AWARE`. Support on iQOO 16 not found | [F][24] |
| **Nearby Connections** | P2P_STAR: hub with N spokes, "higher bandwidth" (video to a group). P2P_CLUSTER: M:N mesh, "lower bandwidth", small payloads. About 100 m range. **No latency, throughput or N numbers published** | Uses BT/BLE/Wi-Fi with bandwidth upgrade; mediums not specified on the page | [F][25]; [S] for radios |
| | A HAL (Sorbonne) paper reportedly finds STAR "performs poorly in throughput… link instability" | Fetch blocked | [S][26] |

**Low-latency socket tips**
- `WifiManager.WIFI_MODE_FULL_LOW_LATENCY` reduces packet latency but works only when connected to an AP, with the screen on and the app in the foreground [F][27].
- It does not apply on the hotspot host itself, because that phone is not "connected to an AP" (inference).

**Events versus clips [CALC]**
- An event message (timestamp, 3D point, call, confidence) is under 200 bytes. That is trivial on any link; use UDP with sequence numbers and redundancy.
- A 5 s clip at 1080p240 at an assumed 50–100 Mbps encode (not verified for iQOO) is about 31–62 MB. Over a 37–54 Mbps star link that takes about 5–13 s; over 3 Mbps client-to-client Wi-Fi Direct it takes more than 80 s.
- Therefore send **events live** and **clips on demand**: a review screen pulls only the trimmed decisive window (for example ±0.5 s, about 120 frames), or a downscaled proxy first.

**Recommendation**
- One leader phone runs a LocalOnlyHotspot and every other phone joins it. Use UDP for clock sync and events, and TCP/HTTP for clip pulls.
- Avoid Wi-Fi Direct groups above 3 to 4 phones.
- Treat Nearby Connections as a fallback for discovery or pairing only.
- Better still: a ₹1–2k pocket travel router as the AP. Then no phone is a hotspot, and every phone gets the `LOW_LATENCY` lock (inference).

---

## 4. Shared coordinate frame and multi-phone calibration

**Known geometry available**
- Cricket:
  - Wicket width 22.86 cm [S][28].
  - Stump height 28 in / 71.1 cm (only a non-authoritative source) [S].
  - Distance between middle stumps 20.12 m [S][28].
  - **Street pitches are not regulation length**, so the user must measure one distance or rely on stumps alone.
- Volleyball:
  - Court 18 × 9 m [S][29].
  - Net top 2.43 m (men) / 2.24 m (women) [S][29].
  - Antennae extend 80 cm above the net [S].
  - Street or beach nets vary.

**Methods**

| Method | Evidence | Fit for DSS |
|---|---|---|
| Field-line homography (taps or detected lines) | Mature for broadcast soccer (PnLCalib; sports-field-registration literature). Rules allow dimension tolerances [S][30]. Homography covers only the ground plane; 3D needs full pose | Good for ground-plane calls (bounce in/out). Volleyball court lines help; street cricket has none |
| Court-corner calibration, 2 phones | Stanford tennis project: 2 iPhone 6 phones at 60 fps 1080p, checkerboard intrinsics plus court-corner extrinsics, elevated in stands. **Static ball test: mean about 0.5 m 3D error, max 0.87 m, Z (height) worst; X/Y within 0.28 m.** Manual sync | [F][31]. Student project, but the only phone-stereo accuracy figure found. Shows calibration and geometry dominate |
| Court-line calibration, 2 phones at 240 fps | Badminton (arXiv 2611.00031): iPhone 16 Pro (720p) plus iPhone 17 Pro (1080p) at 240 fps. Reprojection residuals **1.2–4.7 px** (session 1), **4–9 px** (session 2). Stereo speed references differ by a median of 9.9%. No 3D position RMSE reported | [F][16]. Closest analogue to DSS. Shows mixed phones at 240 fps work post hoc |
| ChArUco / checkerboard | Standard (R03/A03). Not measured for this setting | Use a printed A2/A1 ChArUco on the ground near the stumps, seen by all phones, for a one-shot shared frame (inference) |
| ARCore Cloud Anchors | **Require internet** ("ARCore connects to the ARCore API cloud endpoint") [F][32] | Ruled out offline. Local ARCore poses plus a shared physical marker (Augmented Images works on device) is possible; not verified |
| Multi-view SfM / bundle adjustment | Not researched further (search budget) | Can refine with the ball itself as a calibration target over many deliveries (inference) |
| OIS effect | OIS shifts the intrinsics when it activates, so pre-calibrate while stationary [S][33] | Lock to a non-OIS lens or keep phones static; re-check with an IMU (A03) |

**Triangulation error [CALC]**

Assumptions:
- 1080p frame, horizontal FOV about 80° (iQOO main-lens FOV not found), so focal length is about 1,140 px.
- Ball 15–20 m away.

Results:
- 1 px corresponds to about 1.3–1.75 cm laterally.
- With 3 px detection error (blur centroid) and 2 views about 60–90° apart, 3D error is about **5–10 cm**. A narrow baseline (views under 20° apart) grows depth error by roughly 1/sin(θ), to 15–30 cm or more.
- Calibration error (5–9 px residuals [F][16]) is the same size as detection error or larger.
- Realistic DSS target: **10–30 cm 3D** for ball-in-air. That suits "did it bounce before the line", "over or under the net" and "did it hit the stumps zone" only when the ball is clearly in or out.
- Edge calls within about 10 cm should return **UNSURE**.

---

## 5. Live detection while recording at high speed

| Question | Finding | Tag |
|---|---|---|
| Surfaces allowed in a high-speed session | "Up to 2 output Surfaces… must be either video encoder surfaces… or preview surfaces (SurfaceView, SurfaceTexture)… When multiple Surfaces are configured, their size must be same" | [F][34] |
| Manual exposure at 240 fps? | **No.** The session overrides control, AE, AWB and AF to AUTO and post-processing to FAST: "no manual control of capture and post-processing parameters is possible" | [F][34] |
| CameraX high-speed use cases | `HighSpeedVideoSessionConfig` groups **VideoCapture + Preview only**. Preview "typically limited to… at least 30 FPS". Experimental API. **ImageAnalysis not included** | [F][35] |
| Normal session: Preview + VideoCapture + ImageAnalysis | CameraX allows one each of Preview, VideoCapture, ImageAnalysis and ImageCapture together. On lower hardware levels it uses "stream sharing" (higher latency, battery). Samsung bug with VideoCapture + ImageAnalysis frozen video (fixed) | [S][36] |
| 60 fps with all three | CameraX 1.5 Feature Group API can request FPS_60 with fallbacks. **No source confirms 60 fps with ImageAnalysis bound** | [S][36] |
| 240 fps record plus 30–60 fps analysis on one phone | Not supported through ImageReader [F][34]. Possible hack: render the preview SurfaceTexture through OpenGL and read back at preview rate (≥30 fps). **Unverified**; preview must match the video size | inference |
| Ring buffer ("last N seconds") | libsoftwaresync: ZSL ring buffer "possible but not implemented" [F][11]. No CameraX ring-buffer API found | Not found. Options: MediaCodec encoder into a circular buffer of encoded packets plus MediaMuxer on trigger, or continuous recording in short segments that are trimmed |
| MediaCodec decode speed for 240 fps clips | No 1080p240 decode benchmark found. CDD media performance class requires 6 concurrent 1080p30 hardware decodes (≥180 fps aggregate) [S][37]. Pixel 4a about 6× realtime on 1080p (FFmpeg MediaCodec) [S] | Not found for iQOO 16. [CALC]: a 2 s window at 240 fps is 480 frames. At about 10 ms/frame detection that is about 5 s, plus decode, so review analysis takes seconds, not instant |
| Sensor-to-app latency | About 24 ms sensor to `onImageAvailable`. Full glass-to-glass 57–106 ms (inovex; device not named) | [S][38] |

**Design consequence**
- Each phone takes one of two **roles**:
  - **Caller**: normal session, 60 fps, ImageAnalysis plus low-bitrate VideoCapture, live detection, emits events.
  - **Slow-mo**: constrained high-speed at 240 fps, preview only, writes segments, no live inference.
- With 4 or more phones, use 2 callers (needed for live triangulation) and 2 or more slow-mo phones.
- With 2 phones, both run as callers at 60 fps. Slow-mo then comes from 60 fps playback, or from a mode switch after the call, which risks missing the next ball.
- Switching modes means a new session (several hundred ms per Camera2 docs; R03).

---

## 6. On-device model speed

| Model | Device / chip | Runtime | Latency | Tag |
|---|---|---|---|---|
| YOLO26n detect, 640 px | Xiaomi 17 (Snapdragon 8 Elite Gen 5) | LiteRT | **CPU 36.9 ms · GPU 10.6 ms · NPU 10.1 ms** (total incl. pre/post; mean of 15 runs) | [F][39] |
| YOLO26n-pose | same | LiteRT | CPU 39.9 · GPU 10.0 · NPU 11.5 ms | [F][39] |
| YOLO26n detect | Galaxy S26 (Exynos 2600) | LiteRT | CPU 30.2 · GPU 15.9 · NPU 12.2 ms | [F][39] |
| YOLO26n detect | Pixel 10 (Tensor G5) | LiteRT | CPU 36.6 · GPU 36.5 ms | [F][39] |
| YOLO26n detect | Dimensity 9500 | LiteRT | CPU 31.4 · GPU 25.6 · NPU 11.0 ms | [F][39] |
| YOLOv11 det quantized | S23/S24/8 Elite | QNN | 1.83 / 1.20 / 0.92 ms (model call only) | R03 (HF page now returns 401) |
| MediaPipe pose (detector stage) | Galaxy S25 / S23 | QNN/TFLite NPU | 0.47 ms / 0.78 ms | [S][40] |
| MediaPipe Pose Landmarker (lite/full/heavy) | any modern phone | — | **No official latency figures found** | — |
| TrackNet (any version) on a phone | — | — | **Not found.** TrackNet input 640×360 (R03); a December 2025 variant claims "real-time" (hardware not seen) | [S] |

**Takeaways**
- About 10 ms per frame at 640 px on a recent Snapdragon NPU or GPU is supported for an iQOO 16-class chip (Gen 6 should be at least this fast; not measured).
- Live caller budget at 60 fps is 16.7 ms per frame. About 10 ms detection leaves room for an ROI crop plus a light tracker, but not for pose as well on every frame [CALC].
- Run pose only on trigger windows.
- The gap between vendor model-call times (about 1 ms) and end-to-end times (about 10 ms) is pre/post-processing. Do resizing on the GPU.

---

## 7. Thermal and battery

| Evidence | Tag |
|---|---|
| Snapdragon 8 Elite, VLM inference, **15 min** continuous: CPU path reached 82 °C and throttled; **NPU path stabilised at 66 °C, below the 85 °C trip**. Over a 100-run suite the NPU averaged 10.47 °C cooler. Lab conditions: 23 °C ambient, on mains power, NPU "Sustained Performance" mode | [F][41] |
| Apple: rated for 0–35 °C ambient; lists "extended camera use in direct sunlight" as a risk | [S][42] |
| Samsung: Camera app exits with "Battery temperature too high"; Honor/Huawei: camera closes automatically when overheated | [S][42] |
| libsoftwaresync: Pixel 1 viewfinder frame rate dropped from probable thermal throttling, which hurt sync | [F][11] |
| Android thermal API: `getThermalHeadroom(forecastSeconds)` (API 30+) returns 0–1 (1 = SEVERE). Poll at most every 10 s or it returns NaN. Status listener available | [F][43] |
| Sustained camera plus NPU for 30–90 min on any phone | **Not found** |
| iQOO 16 sustained / stress-test results | **Not found** |

**Mitigations**
- Run inference on the NPU, not the CPU [F].
- Shade the phone (umbrella or hood) and keep it off hot ground.
- Keep the screen dim; non-leader phones can turn their screens off, although callers need the screen on for the Wi-Fi low-latency lock.
- Record in segments and do not keep 240 fps running between balls. Arm on "bowler run-up" or "serve" if possible.
- Drop the caller to 30 fps when headroom exceeds 0.85.
- Power banks on tripods.

**Battery [CALC]**
- 8,300 mAh × 3.87 V nominal (voltage assumed) ≈ 32 Wh.
- If camera plus NPU plus Wi-Fi draws 4–6 W (assumed, not measured), runtime is about 5–8 h. That is ample for 90 min.
- **Heat, not battery, is the binding constraint.**

---

## 8. Multi-camera handoff and prediction-triggered capture

- **Overlapping views:** match tracks by spatial proximity in the overlap region; the object appears in camera B before it leaves camera A [S][44].
- **Non-overlapping views:** appearance plus spatio-temporal cues, multi-hypothesis tracking, Bayesian path linking [S][44].
- **Ball-specific handoff:** a patent uses the 3D velocity to predict the ball's position in the next camera pair when it is about to leave the current pair [S][45] (Maiden AI family, 12154284; also cited in R03).
- **Asynchronous multi-camera ball fusion** (arXiv 2401.17185):
  - Setup: 6 Blackfly cameras on Jetson Xaviers at about 140 Hz, indoor tennis.
  - An incremental factor graph (GTSAM/iSAM2) with drag, lift, bounce and spin factors; human-pose TCN spin priors.
  - **No frame sync needed.** Landing-point RMSE 63.6% lower than an adaptive EKF.
  - Network: Ethernet about 1 ms versus an earlier Wi-Fi system at about 110 ms.
  - [F][20]
  - This is the best template for DSS fusion: each phone sends timestamped 2D detections, and the leader fuses them into a physics track.
- **Prediction-triggered capture:** patents describe sound-triggered and signal-triggered capture [S][45]. **No paper found** on triggering high-speed capture from predicted ball arrival.
  - Practical option: "caller" phones predict, and "slow-mo" phones keep a rolling buffer and save on event. This turns the trigger into a timestamp-indexed save, not a start command, which avoids the several-hundred-ms session start latency (inference).

---

## 9. Outdoor issues

| Issue | Evidence | Mitigation |
|---|---|---|
| Light at 240 fps | Exposure is at most 4.17 ms, 8× (3 stops) less than 30 fps [CALC]. Samsung: high-fps slow-mo "needs sufficient light… noise may occur" in dark areas [S][46] | Stop 240 fps capture at dusk and fall back to 120/60 fps with lower confidence. AE is auto-only in high-speed sessions [F][34] |
| Flicker under streetlights or tube lights | 50 Hz mains (India) beats with 120/240 fps, giving alternating bright and dark frames (Realme, Huawei). Samsung advice conflicts [S][46] | Prefer daylight. Normalise brightness per frame before detection |
| Motion blur | At 30 m/s with 4.17 ms exposure, blur is up to 12.5 cm (about 7 px at 15 m) [CALC]. Cannot force a shorter shutter in high-speed mode [F][34] | Treat the streak as a signal (BlurBall, R03). Callers in a normal session *can* set a short exposure manually (Camera2 manual sensor, if supported) |
| Sun glare and backlight | No quantified study found | Place phones with the sun behind them; use a lens hood; set exposure on the ROI |
| Wind and tripod shake | OIS changes intrinsics when active [S][33]. No wind study found | Heavy or weighted tripod or brick clamp. Check stability with the gyro (A03). Re-check calibration against a static marker (ChArUco or stumps) each over or set |
| Mixed phones and fps | The badminton rig used iPhone 16 Pro at 720p plus iPhone 17 Pro at 1080p, both at 240 fps, and fused them post hoc [F][16]. RecSync model covers 47 devices [F][12]. CameraX high-speed is null on many OEMs (R03) | Capability probe per phone, and assign roles from it: best fps goes to slow-mo, best NPU to caller. Fuse by timestamps, not frame indices |
| Wi-Fi outdoors | About 95% start/stop success outdoors versus 100% when connected indoors first [F][14] | Connect all phones before play. Send events with redundancy and ACKs. Heartbeat with UI warnings |
| Heat | See Section 7 | — |

---

## 10. Privacy and legal (India)

- **DPDP Act 2023, s.3(c):** the Act does not apply to (i) "personal data processed by an individual for any personal or domestic purpose", or (ii) data made publicly available by the data principal, or under a legal duty [F][47].
  - Players filming their own street game on their own phones plausibly fall under (i).
  - **Whether filming bystanders in a public street counts as "publicly available" data is not settled.** No guidance found.
  - Commentators call limb (ii) broad but unclear [S][48].
- **DPDP Rules 2025:**
  - Notified **14 Nov 2025** [F][49].
  - Phased: Rules 1, 2 and 17–21 immediate; consent manager rule (Rule 4) about Nov 2026; **core obligations (notice, consent, security, breach, children) about 13 May 2027** [S][50].
  - Penalties up to ₹250 crore (security safeguards), ₹200 crore (breach notification, children's obligations), ₹50 crore (other) [F][49].
  - **Children:** verifiable parental or guardian consent is required for a child's data [F][49]. This matters because street players are often minors.
- **Mitigation by design (inference, not legal advice):**
  - All processing on the devices, with no upload and no cloud account. The app maker never receives the data, so it arguably does not act as a Data Fiduciary for that footage.
  - Clips are deleted automatically after the match unless a user saves them.
  - Optional face blur on export or share.
  - A visible "recording" indicator or banner.
  - No biometric ID or face recognition.
  - Sharing to social media is the user's own act.
- Not researched (budget): IT Act s.66E (voyeurism; private areas), local police rules for public filming, and DPDP treatment of incidental bystanders. Get a lawyer's read before any commercial launch.

---

## Feasibility table

| Component | Approach | Evidence | Feasibility |
|---|---|---|---|
| Target phone (iQOO 16) | Snapdragon 8 Elite Extreme Gen 6, 1080p240, Android 17 | [F] specs; [S] 1080p240; third-party high-speed access not found | **Amber** (verify CameraX high-speed on day 1) |
| Clock sync | UDP ping on local Wi-Fi plus REALTIME frame timestamps; resync every 1–2 min | 60 µs outdoors on 66 phones [F]; under 250 µs [F]; under 1 ms on 47 devices [F] | **Green** |
| Shutter phase alignment | libsoftwaresync phase control | Pixel-only, archived repo [F] | **Amber** (not needed if you interpolate) |
| Event networking | Leader LocalOnlyHotspot or travel router; UDP events | About 2 ms RTT typical; ~100 ms spikes [F] | **Green** |
| Clip transfer | Pull trimmed window on demand over TCP | 37–54 Mbps star; 3 Mbps client-to-client Wi-Fi Direct [F] | **Amber** (seconds, not instant) |
| Wi-Fi Aware / Nearby | Discovery or pairing fallback | No numbers; support varies; conflicts with hotspot [F] | **Amber/Red** for core transport |
| Shared frame, volleyball | Court-line or tap homography plus net height | Line calibration residuals 1.2–9 px [F] | **Amber** |
| Shared frame, street cricket | Stumps plus placed ChArUco mat or measured taps | No painted lines; 0.5 m error in a 2-phone static test [F] | **Amber/Red** |
| ARCore Cloud Anchors | — | Needs internet [F] | **Red** (offline) |
| 3D ball triangulation | 2+ caller views, asynchronous factor-graph or physics fit | 10–30 cm [CALC]; 0.5 m student result [F]; async FG [F] | **Amber** |
| Live detection | YOLO26n-class on NPU/GPU at 60 fps, ROI crop | About 10 ms/frame on Snapdragon 8 Elite Gen 5 [F] | **Green** |
| Live detection during 240 fps | — | High-speed sessions allow no ImageReader; AE auto only [F] | **Red** (split roles instead) |
| Instant audible call under 0.5 s | Caller detects, leader fuses, UDP broadcast, low-latency audio on all phones | 24 + 10 + 2–100 + ≤45 ms [S/F]; sum about 80–200 ms [CALC] | **Amber/Green** (unmeasured end to end) |
| Slow-mo multi-angle review | Segmented 240 fps recording plus timestamp-aligned playback | CameraX high-speed [F]; mixed-phone 240 fps fused post hoc [F] | **Green/Amber** |
| Ring buffer | MediaCodec circular encoded buffer or short segments | No ready API [F] | **Amber** (custom code) |
| Review-time analysis of 240 fps clips | Decode plus detect on window | No decode benchmark; about 5 s per 480 frames [CALC] | **Amber** |
| TrackNet on phone | — | No mobile benchmark found | **Amber** (untested) |
| Pose (feet / no-ball) | MediaPipe or YOLO26n-pose on trigger windows | YOLO26n-pose about 10–11.5 ms [F]; no MediaPipe figures | **Amber** |
| Thermal, 60–90 min outdoors | NPU-only, shading, thermal-headroom adaptation | NPU cool over 15 min in lab [F]; 35 °C ambient rating [S]; no long study | **Amber/Red** |
| Battery | 8,300 mAh | Assumed 4–6 W draw, about 5–8 h [CALC] | **Green** |
| Low light / dusk | Fall back to 60–120 fps; UNSURE | Manufacturer guidance [S] | **Amber/Red** |
| Video out to TV | USB-C DP Alt or Wi-Fi to tablet | iQOO 15 "display output" [F]; iQOO 16 not listed | **Amber** |
| Privacy (DPDP) | On-device, no upload, auto-delete, blur on share | s.3(c)(i) [F]; Rules phased to May 2027 [S] | **Green/Amber** |

---

## Open gaps (to measure or research)

1. **iQOO 16 high-speed access:** does `Recorder.getHighSpeedVideoCapabilities()` return 1080p240 (or 4K240)? Does Camera2 list `CONSTRAINED_HIGH_SPEED_VIDEO`? Is `SENSOR_INFO_TIMESTAMP_SOURCE` REALTIME? Search budget ran out before checking vivo/iQOO third-party camera API behaviour.
2. iQOO 16 USB-C DisplayPort Alt Mode (only the iQOO 15 is confirmed via FAQ).
3. iQOO 16 Wi-Fi Aware support, and how many hotspot clients it allows.
4. End-to-end "ball event to sound on all phones" latency: no published measurement. Build a test harness (LED or clap, recorded by an external camera).
5. Whether Preview + VideoCapture + ImageAnalysis runs at 60 fps on iQOO 16.
6. Preview-SurfaceTexture GPU readback during a high-speed session: works or not.
7. 1080p240 encode bitrate and MediaCodec decode throughput on iQOO 16.
8. Sustained 60–90 min outdoor camera plus NPU thermal behaviour (none published). Run your own test at 35 °C or higher in shade and in sun.
9. No published phone-stereo ball accuracy in centimetres beyond the 0.5 m student test. The 10–30 cm figure is my calculation. Validate with a ball at known positions.
10. Nearby Connections measured latency and throughput (the Sorbonne HAL paper was blocked).
11. MediaPipe Pose Landmarker modern latency; TrackNet on mobile.
12. Legal: bystanders in public footage under DPDP; IT Act s.66E; Builders Cup judging weights and whether HackTracker applies.
13. iQOO main-camera field of view (needed for the triangulation and resolution budget).

---

## Sources

1. iQOO Malaysia, iQOO 16 parameters: https://www.iqoo.com/my/products/param/iqoo-16 [F]
2. Android Central, "The iQOO 16 raises the bar…": https://www.androidcentral.com/phones/vivo/the-iqoo-16-raises-the-bar-with-a-165hz-display-and-8-400mah-cell [F]
3. UL Benchmarks, Vivo iQOO 16: https://benchmarks.ul.com/hardware/phone/Vivo+iQOO+16+review [F]
4. Qualcomm, Snapdragon 8 Elite Extreme Gen 6: https://www.qualcomm.com/smartphones/products/8-series/snapdragon-8-elite-extreme-gen-6-mobile-platform.md [F]. Also the product brief PDF https://www.qualcomm.com/content/dam/qcomm-martech/dm-assets/documents/Snapdragon-8-Elite-Extreme-Gen-6-Product-Brief.pdf [S]; ServeTheHome https://www.servethehome.com/qualcomm-unveils-snapdragon-8-elite-gen-6-and-elite-extreme-gen-6-next-gen-flagship-mobile-chips/ [S]; PetaPixel https://petapixel.com/2026/09/22/snapdragon-8-elite-extreme-gen-6-finally-brings-8kp60-video-to-smartphones/ [S]
5. nanoreview iQOO 16 (403 on fetch): https://nanoreview.net/en/phone/vivo-iqoo-16 [S]; tilifony https://www.tilifony.com/mobiles/vivo/iqoo-16/camera [S]; gizmochina (403) https://www.gizmochina.com/product/iQOO-16 [S]
6. iQOO India community FAQ, iQOO 15 connectivity: https://community.iqoo.com/in/thread/129956 [F]
7. Notebookcheck iQOO 16: https://www.notebookcheck.net/Vivo-iQOO-16-Reviews-and-Specs.1476528.0.html [F]
8. Smartprix, iQOO 16/16s India launch 7 Jan: https://www.smartprix.com/bytes/iqoo-16-and-16s-launch-in-india-on-january-7/ [S]; 91mobiles https://www.91mobiles.com/hub/iqoo-16-snapdragon-8-elite-gen-6-india-launch-soon-specs/ [S]
9. Internshala, iQOO Builders Cup – India Edition: https://internshala.com/competitions/iqoo-builders-cup-india-edition/ [F]
10. Reskilll blog, How to prepare for iQOO Hackathon 2026: https://blogs.reskilll.com/how-to-prepare-for-iqoo-hackathon-2026-a-complete-guide-for-participants/ [F]; other Reskilll posts https://blogs.reskilll.com/how-to-win-iqoo-city-battles-strategy-guide-phone-first-ai-hackathon/ [S]
11. libsoftwaresync: https://github.com/google-research/libsoftwaresync [F]
12. Sub-millisecond Video Synchronization of Multiple Android Smartphones: https://arxiv.org/abs/2107.00987 [F]
13. RecSync-android: https://github.com/MobileRoboticsSkoltech/RecSync-android [S]; DFKI fork https://github.com/DFKI-SignLanguage/RecSync-android [S]; OpenCamera Sensors https://github.com/MobileRoboticsSkoltech/OpenCamera-Sensors [S]; Twist-n-Sync https://github.com/MobileRoboticsSkoltech/twist-n-sync [S]
14. Distributed network of smartphone sensors (arXiv 2501.04886): https://arxiv.org/html/2501.04886v5 [F]
15. Ultrasonic Time Synchronization and Ranging on Smartphones (CMU, RTAS 2015): https://users.ece.cmu.edu/~agr/resources/publications/rtas15.pdf [S]
16. Monocular Badminton Speed Estimation with Air Drag and Court Geometry (arXiv 2611.00031): https://arxiv.org/html/2611.00031 [F]
17. AOSP Wi-Fi RTT: https://source.android.com/docs/core/connect/wifi-rtt [S]
18. Android CameraCharacteristics SENSOR_INFO_TIMESTAMP_SOURCE: https://developer.android.com/reference/android/hardware/camera2/CameraCharacteristics#SENSOR_INFO_TIMESTAMP_SOURCE [F]
19. Miyata et al., Ball 3D Trajectory (CVPR-W 2017): https://openaccess.thecvf.com/content_cvpr_2017_workshops/w2/papers/Miyata_Ball_3D_Trajectory_CVPR_2017_paper.pdf [S]
20. Multi-Camera Asynchronous Ball Localization and Trajectory Prediction with Factor Graphs and Human Poses: https://ar5iv.labs.arxiv.org/html/2401.17185 [F]
21. Android LocalOnlyHotspot: https://developer.android.com/develop/connectivity/wifi/localonlyhotspot [F]
22. People-centric computing and communications in Smart Cities (CAMEO; Wi-Fi Direct throughput table), arXiv 2201.05005: https://arxiv.org/pdf/2201.05005 [F]
23. Context-Aware Configuration and Management of WiFi Direct Groups, arXiv 2307.03126: https://arxiv.org/pdf/2307.03126 [F]
24. Android Wi-Fi Aware overview: https://developer.android.com/develop/connectivity/wifi/wifi-aware [F]
25. Nearby Connections strategies: https://developers.google.com/nearby/connections/strategies [F]; Nearby Connections 2.0 blog https://android-developers.googleblog.com/2017/07/announcing-nearby-connections-20-fully.html [S]
26. HAL Sorbonne paper on Nearby Connections throughput (blocked): https://hal.sorbonne-universite.fr/hal-04225102/document [S]
27. WifiManager.WIFI_MODE_FULL_LOW_LATENCY: https://developer.android.com/reference/android/net/wifi/WifiManager#WIFI_MODE_FULL_LOW_LATENCY [F]
28. MCC Law 8, The Wickets: https://www.lords.org/MCC/Laws/The-wickets [S]; MCC Laws 2017 Code 4th Ed. (2026) https://www.lords.org/getmedia/1d908298-5c44-468d-b6a7-e1414a1296e0/Laws-of-Cricket-2017-Code-4th-Edition-(2026)_3.pdf [S]
29. Volleyball dimensions, WA sports dimensions guide: https://dlgsc.wa.gov.au/sport-and-recreation/sports-dimensions-guide/volleyball [S]
30. PnLCalib / No Bells, Just Whistles, sports field registration: https://arxiv.org/html/2404.08401 [S]; ProCC calibration benchmark https://arxiv.org/html/2404.09807v1 [S]
31. Fazio, Fisher, Fujinami, Tennis Ball Tracking: 3D Trajectory Estimation using Smartphone Videos (Stanford EE367, 2018): https://web.stanford.edu/class/ee367/Winter2018/fazio_fisher_fujinami_ee367_win18_report.pdf [F]
32. ARCore Cloud Anchors: https://developers.google.com/ar/develop/cloud-anchors [F]
33. OIS changes intrinsics (NSF PAR): https://par.nsf.gov/servlets/purl/10386373 [S]
34. Android CameraDevice, constrained high-speed recording section: https://developer.android.com/reference/android/hardware/camera2/CameraDevice [F]
35. CameraX 1.5 high-speed blog: https://developer.android.com/blog/posts/high-speed-capture-and-slow-motion-video-with-camera-x-1-5 [F]
36. CameraX architecture (concurrent use cases, stream sharing): https://developer.android.com/media/camera/camerax/architecture [S]; Introducing CameraX 1.5 https://android-developers.googleblog.com/2025/11/introducing-camerax-15-powerful-video.html [S]; Issue 395822788 https://issuetracker.google.com/issues/395822788 [S]
37. Android 17 media performance class: https://source.android.com/docs/compatibility/17/mpc [S]; FFmpeg ticket 10666 https://trac.ffmpeg.org/ticket/10666 [S]
38. inovex, glass-to-glass latency in Android: https://inovex.de/wp-content/uploads/2024-03-12MeetupGlass-to-glasslatencyinAndroid.pdf [S]
39. Ultralytics LiteRT integration benchmarks: https://docs.ultralytics.com/integrations/litert/ [F]
40. Qualcomm AI Hub MediaPipe Pose: https://huggingface.co/qualcomm/MediaPipe-Pose-Estimation [S]; https://aihub.qualcomm.com/jobs/j57x172vg [S]
41. Phase Matters: Characterizing Heterogeneous Vision-Language Inference on a Mobile SoC, arXiv 2606.27906: https://arxiv.org/pdf/2606.27906 [F]
42. Apple, If your iPhone gets too hot: https://support.apple.com/en-in/HT201678 [S]; Samsung camera overheating https://www.samsung.com/ph/support/mobile-devices/exit-camera-battery-temperature-too-high-popup-appears-on-galaxy-phone/ [S]
43. Android ADPF Thermal API: https://developer.android.com/games/optimize/adpf/thermal [F]
44. Graph-theoretic clustering for multi-camera tracking, arXiv 1802.02181: https://arxiv.org/pdf/1802.02181 [S]; camera handoff patent US7242423 https://patents.google.com/patent/US7242423 [S]
45. Multi-camera 3D sports object tracking patent 12154284: https://patents.justia.com/patent/12154284 [S]; sports simulator trigger patent https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/5768151 [S]
46. Samsung Super Slow-mo FAQ: https://www.samsung.com/hk_en/support/mobile-devices/super-slow-motion-faq-of-camera-app-on-galaxy-s9-and-s9-plus/ [S]; Realme https://www.realme.com/in/support/kw/doc/2051786 [S]; Huawei https://consumer.huawei.com/en/support/content/en-us00415417 [S]
47. DPDP Act 2023, Section 3: https://dpdpa.com/dpdpa2023/chapter-1/section3.html [F]
48. Law School Policy Review, publicly available data under DPDP: https://lawschoolpolicyreview.com/2026/01/13/publicly-available-data-under-the-dpdp-act-the-limits-of-exemptions-in-ai-driven-processing/ [S]; India Briefing https://www.india-briefing.com/news/india-dpdp-act-publicly-available-personal-data-46899.html/ [S]
49. PIB, DPDP Rules 2025 notified (explainer PDF): https://static.pib.gov.in/WriteReadData/specificdocs/documents/2025/nov/doc20251117695301.pdf [F]
50. Delhi IT dept annexure (phased dates): https://it.delhi.gov.in/sites/default/files/IT/generic_multiple_files/annexure-i.pdf [S]; Taxmann timeline https://www.taxmann.com/post/blog/analysis-indias-dpdp-act-and-rules/ [S]; YourStory https://yourstory.com/2025/11/digital-personal-data-protection-dpdp-rules-2025-rollout-over-18-months [S]
51. Android audio latency (low_latency ≤ 45 ms output; pro ≤ 20 ms round trip): https://developer.android.com/ndk/guides/audio/audio-latency [F]

**Corrections to R03 / A03**
- libsoftwaresync was tested on Pixel 2/3/4 per its README (R03 says 1/2/3). It is **archived since 19 Apr 2026**.
- High-speed sessions **force auto exposure**. A03's "short exposure in daylight" mitigation is impossible at 240 fps; it applies only to normal-session caller phones.
- A03's "~10 ms YOLO26n on recent Android GPU" is confirmed: 10.6 ms GPU / 10.1 ms NPU on Snapdragon 8 Elite Gen 5, including pre and post-processing [F][39].
- The QNN YOLOv11 Hugging Face page cited in R03 now returns 401.
- iQOO 16: the slow-motion ceiling is likely 1080p240 (not 4K). The India launch is after the finale.
